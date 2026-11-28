package com.paytmmoney.lite.mod.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import com.paytmmoney.lite.mod.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PmPaymentWebivewBinding implements MY3jR {
    public final WebView paymentWebView;
    public final FrameLayout paymentWebViewContainer;
    public final ProgressBar progressBar;
    private final RelativeLayout rootView;
    public final Toolbar toolbar;

    private PmPaymentWebivewBinding(RelativeLayout relativeLayout, WebView webView, FrameLayout frameLayout, ProgressBar progressBar, Toolbar toolbar) {
        this.rootView = relativeLayout;
        this.paymentWebView = webView;
        this.paymentWebViewContainer = frameLayout;
        this.progressBar = progressBar;
        this.toolbar = toolbar;
    }

    public static PmPaymentWebivewBinding bind(View view) {
        int i10 = R.id.payment_web_view;
        WebView webView = (WebView) AAnYcst.eszJ2B0a(view, i10);
        if (webView != null) {
            i10 = R.id.payment_web_view_container;
            FrameLayout frameLayout = (FrameLayout) AAnYcst.eszJ2B0a(view, i10);
            if (frameLayout != null) {
                i10 = R.id.progress_bar;
                ProgressBar progressBar = (ProgressBar) AAnYcst.eszJ2B0a(view, i10);
                if (progressBar != null) {
                    i10 = R.id.toolbar;
                    Toolbar toolbar = (Toolbar) AAnYcst.eszJ2B0a(view, i10);
                    if (toolbar != null) {
                        return new PmPaymentWebivewBinding((RelativeLayout) view, webView, frameLayout, progressBar, toolbar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static PmPaymentWebivewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PmPaymentWebivewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.pm_payment_webivew, viewGroup, false);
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
