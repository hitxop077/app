package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutPostpaidTermsBinding extends VI3TfJlk {
    public final ImageView crossIcon;
    public final ProgressBar pbProgress;
    public final RelativeLayout rlMainView;
    public final RoboTextView tvUpiHelpTitle;
    public final WebView wvTermsNCondition;

    public LayoutPostpaidTermsBinding(Object obj, View view, int i10, ImageView imageView, ProgressBar progressBar, RelativeLayout relativeLayout, RoboTextView roboTextView, WebView webView) {
        super(obj, view, i10);
        this.crossIcon = imageView;
        this.pbProgress = progressBar;
        this.rlMainView = relativeLayout;
        this.tvUpiHelpTitle = roboTextView;
        this.wvTermsNCondition = webView;
    }

    public static LayoutPostpaidTermsBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutPostpaidTermsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutPostpaidTermsBinding bind(View view, Object obj) {
        return (LayoutPostpaidTermsBinding) VI3TfJlk.bind(obj, view, R.layout.layout_postpaid_terms);
    }

    @Deprecated
    public static LayoutPostpaidTermsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutPostpaidTermsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_postpaid_terms, viewGroup, z10, obj);
    }

    public static LayoutPostpaidTermsBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutPostpaidTermsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutPostpaidTermsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_postpaid_terms, null, false, obj);
    }
}
