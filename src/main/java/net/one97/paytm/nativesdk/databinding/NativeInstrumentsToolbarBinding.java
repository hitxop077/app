package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.legacy.widget.Space;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.util.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class NativeInstrumentsToolbarBinding extends VI3TfJlk {
    public final Flow amountInfo;
    public final ImageView back;
    public final ImageView backOffus;
    public final ConstraintLayout clHeaderNativeInsToolbar;
    public final ConstraintLayout clHeaderNativeInsToolbarOffus;
    public final ConstraintLayout clHeaderNativeInsToolbarOnus;
    public final ConstraintLayout clHeaderSubsInfo;
    public final View dummyLogo;
    public final View dummySelection;
    public final View dummyTitle;
    public final TextView linkDescription;
    public final TextView linkDescriptionOffus;
    public final FrameLayout merchantLogoBgOffus;
    public final View merchantLogoCenter;
    public final ImageView merchantLogoOffus;
    public final TextView merchantName;
    public final TextView merchantNameOffus;
    public final Barrier paymentTitleBottomBarrier;
    public final ShimmerFrameLayout shimmerLogoView;
    public final ShimmerFrameLayout shimmerView;
    public final TextView titleToolbar;
    public final TextView titleToolbarOffus;
    public final Space toolbarBottomSpace;
    public final Barrier topLayoutBarrier;
    public final TextView totalAmount;
    public final TextView tvRecurringAmount;
    public final TextView tvRecurringAmountValue;
    public final TextView tvRecurringFrequency;
    public final TextView tvRecurringFrequencyValue;
    public final TextView tvSelectPayOptionSubs;
    public final TextView tvToBePaid;
    public final ImageView tvToBePaidAmount;
    public final WebView webLayout;

    public NativeInstrumentsToolbarBinding(Object obj, View view, int i10, Flow flow, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, View view2, View view3, View view4, TextView textView, TextView textView2, FrameLayout frameLayout, View view5, ImageView imageView3, TextView textView3, TextView textView4, Barrier barrier, ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, TextView textView5, TextView textView6, Space space, Barrier barrier2, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, ImageView imageView4, WebView webView) {
        super(obj, view, i10);
        this.amountInfo = flow;
        this.back = imageView;
        this.backOffus = imageView2;
        this.clHeaderNativeInsToolbar = constraintLayout;
        this.clHeaderNativeInsToolbarOffus = constraintLayout2;
        this.clHeaderNativeInsToolbarOnus = constraintLayout3;
        this.clHeaderSubsInfo = constraintLayout4;
        this.dummyLogo = view2;
        this.dummySelection = view3;
        this.dummyTitle = view4;
        this.linkDescription = textView;
        this.linkDescriptionOffus = textView2;
        this.merchantLogoBgOffus = frameLayout;
        this.merchantLogoCenter = view5;
        this.merchantLogoOffus = imageView3;
        this.merchantName = textView3;
        this.merchantNameOffus = textView4;
        this.paymentTitleBottomBarrier = barrier;
        this.shimmerLogoView = shimmerFrameLayout;
        this.shimmerView = shimmerFrameLayout2;
        this.titleToolbar = textView5;
        this.titleToolbarOffus = textView6;
        this.toolbarBottomSpace = space;
        this.topLayoutBarrier = barrier2;
        this.totalAmount = textView7;
        this.tvRecurringAmount = textView8;
        this.tvRecurringAmountValue = textView9;
        this.tvRecurringFrequency = textView10;
        this.tvRecurringFrequencyValue = textView11;
        this.tvSelectPayOptionSubs = textView12;
        this.tvToBePaid = textView13;
        this.tvToBePaidAmount = imageView4;
        this.webLayout = webView;
    }

    public static NativeInstrumentsToolbarBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static NativeInstrumentsToolbarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static NativeInstrumentsToolbarBinding bind(View view, Object obj) {
        return (NativeInstrumentsToolbarBinding) VI3TfJlk.bind(obj, view, R.layout.native_instruments_toolbar);
    }

    @Deprecated
    public static NativeInstrumentsToolbarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (NativeInstrumentsToolbarBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.native_instruments_toolbar, viewGroup, z10, obj);
    }

    public static NativeInstrumentsToolbarBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static NativeInstrumentsToolbarBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (NativeInstrumentsToolbarBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.native_instruments_toolbar, null, false, obj);
    }
}
