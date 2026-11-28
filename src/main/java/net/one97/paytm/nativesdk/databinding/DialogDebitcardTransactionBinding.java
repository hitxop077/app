package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.orflow.customviews.OrFeesAndOfferView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class DialogDebitcardTransactionBinding extends VI3TfJlk {
    public final View bottomSeparator1;
    public final FrameLayout disableClickView;
    public final ImageView ivClose;
    public final ImageView ivRightArrow;
    public final RelativeLayout llPaySecurely;
    public final LottieAnimationView ltvLoading;
    public final LottieAnimationView ltvLoading1;
    public final ConstraintLayout otherPayModes;
    public final LinearLayout paySecurelyHolder;
    public final TextView paysecurely;
    public final OrFeesAndOfferView platformFeeView;
    public final LinearLayout savedCardAndOtherContainer;
    public final LinearLayout savedCardContainer;
    public final View separator;
    public final TextView tvPayOtherModeSubText;
    public final TextView tvPayOtherModeText;
    public final TextView tvPromoCode;
    public final TextView tvTitle;

    public DialogDebitcardTransactionBinding(Object obj, View view, int i10, View view2, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout, LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2, ConstraintLayout constraintLayout, LinearLayout linearLayout, TextView textView, OrFeesAndOfferView orFeesAndOfferView, LinearLayout linearLayout2, LinearLayout linearLayout3, View view3, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.bottomSeparator1 = view2;
        this.disableClickView = frameLayout;
        this.ivClose = imageView;
        this.ivRightArrow = imageView2;
        this.llPaySecurely = relativeLayout;
        this.ltvLoading = lottieAnimationView;
        this.ltvLoading1 = lottieAnimationView2;
        this.otherPayModes = constraintLayout;
        this.paySecurelyHolder = linearLayout;
        this.paysecurely = textView;
        this.platformFeeView = orFeesAndOfferView;
        this.savedCardAndOtherContainer = linearLayout2;
        this.savedCardContainer = linearLayout3;
        this.separator = view3;
        this.tvPayOtherModeSubText = textView2;
        this.tvPayOtherModeText = textView3;
        this.tvPromoCode = textView4;
        this.tvTitle = textView5;
    }

    public static DialogDebitcardTransactionBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static DialogDebitcardTransactionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static DialogDebitcardTransactionBinding bind(View view, Object obj) {
        return (DialogDebitcardTransactionBinding) VI3TfJlk.bind(obj, view, R.layout.dialog_debitcard_transaction);
    }

    @Deprecated
    public static DialogDebitcardTransactionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (DialogDebitcardTransactionBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.dialog_debitcard_transaction, viewGroup, z10, obj);
    }

    public static DialogDebitcardTransactionBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static DialogDebitcardTransactionBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (DialogDebitcardTransactionBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.dialog_debitcard_transaction, null, false, obj);
    }
}
