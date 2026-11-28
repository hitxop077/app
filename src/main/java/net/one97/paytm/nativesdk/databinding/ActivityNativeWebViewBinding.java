package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class ActivityNativeWebViewBinding extends VI3TfJlk {
    public final AppCompatImageView crossButton;
    public final WebView webView;
    public final ProgressBar webviewLoadIndicator;

    public ActivityNativeWebViewBinding(Object obj, View view, int i10, AppCompatImageView appCompatImageView, WebView webView, ProgressBar progressBar) {
        super(obj, view, i10);
        this.crossButton = appCompatImageView;
        this.webView = webView;
        this.webviewLoadIndicator = progressBar;
    }

    public static ActivityNativeWebViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ActivityNativeWebViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ActivityNativeWebViewBinding bind(View view, Object obj) {
        return (ActivityNativeWebViewBinding) VI3TfJlk.bind(obj, view, R.layout.activity_native_web_view);
    }

    @Deprecated
    public static ActivityNativeWebViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ActivityNativeWebViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_native_web_view, viewGroup, z10, obj);
    }

    public static ActivityNativeWebViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ActivityNativeWebViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityNativeWebViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_native_web_view, null, false, obj);
    }
}
