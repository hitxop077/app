package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.walletOtp.view.OtpView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class WltOtpBottomSheetBinding extends VI3TfJlk {
    public final OtpView bsOtpView;
    public final ConstraintLayout clParentContainer;
    public final Guideline guidelineLeft;
    public final Guideline guidelineRight;
    public final TextView imgCancel;
    public final TextView tvEnterOtpLabel;
    public final TextView tvNotificationRibbon;
    public final TextView verifyOtp;

    public WltOtpBottomSheetBinding(Object obj, View view, int i10, OtpView otpView, ConstraintLayout constraintLayout, Guideline guideline, Guideline guideline2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.bsOtpView = otpView;
        this.clParentContainer = constraintLayout;
        this.guidelineLeft = guideline;
        this.guidelineRight = guideline2;
        this.imgCancel = textView;
        this.tvEnterOtpLabel = textView2;
        this.tvNotificationRibbon = textView3;
        this.verifyOtp = textView4;
    }

    public static WltOtpBottomSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static WltOtpBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static WltOtpBottomSheetBinding bind(View view, Object obj) {
        return (WltOtpBottomSheetBinding) VI3TfJlk.bind(obj, view, R.layout.wlt_otp_bottom_sheet);
    }

    @Deprecated
    public static WltOtpBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (WltOtpBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.wlt_otp_bottom_sheet, viewGroup, z10, obj);
    }

    public static WltOtpBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static WltOtpBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WltOtpBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.wlt_otp_bottom_sheet, null, false, obj);
    }
}
