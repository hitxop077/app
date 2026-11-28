package com.paytmmoney.lite.mod.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import com.paytmmoney.lite.mod.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PmGenericWebviewBinding implements MY3jR {
    public final WebView genericWebView;
    public final ProgressBar genericWebViewProgress;
    private final RelativeLayout rootView;
    public final Toolbar toolbar;

    private PmGenericWebviewBinding(RelativeLayout relativeLayout, WebView webView, ProgressBar progressBar, Toolbar toolbar) {
        this.rootView = relativeLayout;
        this.genericWebView = webView;
        this.genericWebViewProgress = progressBar;
        this.toolbar = toolbar;
    }

    public static PmGenericWebviewBinding bind(View view) {
        int i10 = R.id.generic_web_view;
        WebView webView = (WebView) AAnYcst.eszJ2B0a(view, i10);
        if (webView != null) {
            i10 = R.id.generic_web_view_progress;
            ProgressBar progressBar = (ProgressBar) AAnYcst.eszJ2B0a(view, i10);
            if (progressBar != null) {
                i10 = R.id.toolbar;
                Toolbar toolbar = (Toolbar) AAnYcst.eszJ2B0a(view, i10);
                if (toolbar != null) {
                    return new PmGenericWebviewBinding((RelativeLayout) view, webView, progressBar, toolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static PmGenericWebviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PmGenericWebviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.pm_generic_webview, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // qxqs40.MY3jR
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
