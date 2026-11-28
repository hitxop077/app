package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class WrongMpinBottomSheetBinding extends VI3TfJlk {
    public final TextView checkBalanceErrorTv;
    public final ConstraintLayout clBankDetail;
    public final ImageView imvBankLogo;
    public final ImageView ivAlert;
    public final AppCompatImageView ivClose;
    public final LottieAnimationView ltvLoading;
    public final RelativeLayout payButton;
    public final TextView tvPaySecurely;
    public final TextView tvUpiErrorAction;
    public final TextView tvUpiErrorSubtext;
    public final TextView tvUpiErrorTitle;
    public final TextView txvBankName;
    public final TextView txvUpiPinIncorrectNote;

    public WrongMpinBottomSheetBinding(Object obj, View view, int i10, TextView textView, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, AppCompatImageView appCompatImageView, LottieAnimationView lottieAnimationView, RelativeLayout relativeLayout, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        super(obj, view, i10);
        this.checkBalanceErrorTv = textView;
        this.clBankDetail = constraintLayout;
        this.imvBankLogo = imageView;
        this.ivAlert = imageView2;
        this.ivClose = appCompatImageView;
        this.ltvLoading = lottieAnimationView;
        this.payButton = relativeLayout;
        this.tvPaySecurely = textView2;
        this.tvUpiErrorAction = textView3;
        this.tvUpiErrorSubtext = textView4;
        this.tvUpiErrorTitle = textView5;
        this.txvBankName = textView6;
        this.txvUpiPinIncorrectNote = textView7;
    }

    public static WrongMpinBottomSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static WrongMpinBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static WrongMpinBottomSheetBinding bind(View view, Object obj) {
        return (WrongMpinBottomSheetBinding) VI3TfJlk.bind(obj, view, R.layout.wrong_mpin_bottom_sheet);
    }

    @Deprecated
    public static WrongMpinBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (WrongMpinBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.wrong_mpin_bottom_sheet, viewGroup, z10, obj);
    }

    public static WrongMpinBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static WrongMpinBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WrongMpinBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.wrong_mpin_bottom_sheet, null, false, obj);
    }
}
