package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentLinkBasedPaymentWarningBottomSheetBinding extends VI3TfJlk {
    public final RelativeLayout clRootView;
    public final TextView header;
    public final ImageView imgCancel;
    public final ImageView imgWarning;
    public final TextView llProceed;
    public final TextView tvSubTitle;
    public final TextView tvTitle;
    public final RelativeLayout webviewContainer;
    public final WebView wvTermsNCondition;

    public FragmentLinkBasedPaymentWarningBottomSheetBinding(Object obj, View view, int i10, RelativeLayout relativeLayout, TextView textView, ImageView imageView, ImageView imageView2, TextView textView2, TextView textView3, TextView textView4, RelativeLayout relativeLayout2, WebView webView) {
        super(obj, view, i10);
        this.clRootView = relativeLayout;
        this.header = textView;
        this.imgCancel = imageView;
        this.imgWarning = imageView2;
        this.llProceed = textView2;
        this.tvSubTitle = textView3;
        this.tvTitle = textView4;
        this.webviewContainer = relativeLayout2;
        this.wvTermsNCondition = webView;
    }

    public static FragmentLinkBasedPaymentWarningBottomSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentLinkBasedPaymentWarningBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentLinkBasedPaymentWarningBottomSheetBinding bind(View view, Object obj) {
        return (FragmentLinkBasedPaymentWarningBottomSheetBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_link_based_payment_warning_bottom_sheet);
    }

    @Deprecated
    public static FragmentLinkBasedPaymentWarningBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentLinkBasedPaymentWarningBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_link_based_payment_warning_bottom_sheet, viewGroup, z10, obj);
    }

    public static FragmentLinkBasedPaymentWarningBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentLinkBasedPaymentWarningBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentLinkBasedPaymentWarningBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_link_based_payment_warning_bottom_sheet, null, false, obj);
    }
}
