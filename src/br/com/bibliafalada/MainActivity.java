package br.com.bibliafalada;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.speech.tts.Voice;
import android.view.KeyEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import java.util.Locale;
import java.util.Set;

public class MainActivity extends Activity {
    private WebView web;
    private TextToSpeech tts;
    private boolean ttsReady = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setAllowFileAccess(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        web.setWebViewClient(new WebViewClient());
        web.addJavascriptInterface(new Bridge(), "AndroidTTS");
        setContentView(web);

        tts = new TextToSpeech(this, new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int status) {
                if (status == TextToSpeech.SUCCESS) {
                    ttsReady = true;
                    tts.setLanguage(new Locale("pt", "BR"));
                    tts.setOnUtteranceProgressListener(new UtteranceProgressListener() {
                        @Override public void onStart(String id) { }
                        @Override public void onDone(String id) { notifyJs(id); }
                        @Override public void onError(String id) { notifyJs(id); }
                    });
                }
            }
        });

        web.loadUrl("file:///android_asset/index.html");
    }

    /** Gênero provável da voz pelo nome (padrões do Google TTS e outros). */
    private String voiceGender(Voice v) {
        String n = v.getName() == null ? "" : v.getName().toLowerCase(Locale.US);
        if (n.contains("female") || n.contains("feminina")
                || n.matches(".*[-_]af[a-z]#.*")
                || n.contains("maria") || n.contains("luciana") || n.contains("fernanda")
                || n.contains("camila") || n.contains("vitoria") || n.contains("francisca")) {
            return "feminina";
        }
        if (n.contains("male") || n.contains("masculina")
                || n.matches(".*[-_]pm[a-z]#.*")
                || n.contains("daniel") || n.contains("felipe") || n.contains("ricardo")
                || n.contains("antonio") || n.contains("joao") || n.contains("paulo")) {
            return "masculina";
        }
        return "";
    }

    /** Escolhe a melhor voz pt-BR instalada para o gênero pedido. */
    private Voice pickBestVoice(String genero) {
        try {
            Set<Voice> voices = tts.getVoices();
            if (voices == null) return null;
            Voice best = null;
            int bestScore = -1;
            for (Voice v : voices) {
                Locale loc = v.getLocale();
                if (loc == null || !"pt".equals(loc.getLanguage())) continue;
                Set<String> features = v.getFeatures();
                if (features != null && features.contains(TextToSpeech.Engine.KEY_FEATURE_NOT_INSTALLED)) continue;
                int score = v.getQuality() * 10;
                if ("BR".equals(loc.getCountry())) score += 50;
                if (v.isNetworkConnectionRequired()) score += 30; // vozes de rede costumam ser mais naturais
                String g = voiceGender(v);
                if (genero != null && genero.equals(g)) score += 200;
                else if (!g.isEmpty()) score -= 100; // gênero oposto só se não houver outra
                if (score > bestScore) { bestScore = score; best = v; }
            }
            return best;
        } catch (Exception ignored) {
            return null;
        }
    }

    private int countPtVoices() {
        try {
            Set<Voice> voices = tts.getVoices();
            if (voices == null) return 0;
            int total = 0;
            for (Voice v : voices) {
                Locale loc = v.getLocale();
                if (loc == null || !"pt".equals(loc.getLanguage())) continue;
                Set<String> features = v.getFeatures();
                if (features != null && features.contains(TextToSpeech.Engine.KEY_FEATURE_NOT_INSTALLED)) continue;
                total++;
            }
            return total;
        } catch (Exception ignored) {
            return 0;
        }
    }

    private void notifyJs(final String id) {
        runOnUiThread(new Runnable() {
            @Override public void run() {
                web.evaluateJavascript("window.onSpeakDone && window.onSpeakDone('" + id + "')", null);
            }
        });
    }

    public class Bridge {
        @JavascriptInterface
        public void speak(String text, String id, float rate, String genero) {
            if (!ttsReady || text == null) { notifyJs(id); return; }
            Voice voice = pickBestVoice(genero);
            float pitch = 1.0f;
            if (voice != null) {
                tts.setVoice(voice);
                // Se a voz do aparelho não é do gênero pedido, ajusta o tom.
                String g = voiceGender(voice);
                if ("masculina".equals(genero) && !"masculina".equals(g)) pitch = 0.8f;
                else if ("feminina".equals(genero) && "masculina".equals(g)) pitch = 1.15f;
            } else if ("masculina".equals(genero)) {
                pitch = 0.8f;
            }
            tts.setSpeechRate(rate <= 0 ? 0.95f : rate);
            tts.setPitch(pitch);
            Bundle params = new Bundle();
            params.putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, id);
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, params, id);
        }

        @JavascriptInterface
        public void stop() {
            if (ttsReady) tts.stop();
        }

        @JavascriptInterface
        public boolean ready() { return ttsReady; }

        /** Nome da voz que será usada para o gênero e total de vozes pt. */
        @JavascriptInterface
        public String voiceInfo(String genero) {
            if (!ttsReady) return "{\"nome\":\"\",\"total\":0}";
            Voice voice = pickBestVoice(genero);
            String nome = voice == null ? "" : voice.getName().replace("\"", "");
            return "{\"nome\":\"" + nome + "\",\"total\":" + countPtVoices() + "}";
        }

        /** Abre as configurações de texto para fala do aparelho. */
        @JavascriptInterface
        public void openTtsSettings() {
            runOnUiThread(new Runnable() {
                @Override public void run() {
                    try {
                        startActivity(new Intent("com.android.settings.TTS_SETTINGS"));
                    } catch (Exception e) {
                        try {
                            startActivity(new Intent(android.provider.Settings.ACTION_SETTINGS));
                        } catch (Exception ignored) { }
                    }
                }
            });
        }
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK && web.canGoBack()) {
            web.goBack();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override
    protected void onDestroy() {
        if (tts != null) { tts.stop(); tts.shutdown(); }
        super.onDestroy();
    }
}
