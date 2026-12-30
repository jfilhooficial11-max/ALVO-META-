package br.com.alvo;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import java.io.InputStream;
import java.util.Scanner;

public class MainActivity extends Activity {
    private ValueCallback<Uri[]> escolha;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        WebView w = new WebView(this);
        w.setBackgroundColor(0xFF03090D);
        w.getSettings().setJavaScriptEnabled(true);
        w.getSettings().setDomStorageEnabled(true);
        w.setWebChromeClient(new WebChromeClient() {
            @Override public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> retorno, FileChooserParams p) {
                if (escolha != null) escolha.onReceiveValue(null);
                escolha = retorno;
                try { startActivityForResult(p.createIntent(), 1); }
                catch (Exception e) { escolha = null; return false; }
                return true;
            }
        });
        setContentView(w);
        try (InputStream in = getAssets().open("index.html")) {
            String html = new Scanner(in, "UTF-8").useDelimiter("\\A").next();
            w.loadDataWithBaseURL("https://jfilhooficial11-max.github.io/ALVO-META-/", html, "text/html", "UTF-8", null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override protected void onActivityResult(int pedido, int resultado, Intent dados) {
        if (escolha == null) return;
        escolha.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(resultado, dados));
        escolha = null;
    }
}
