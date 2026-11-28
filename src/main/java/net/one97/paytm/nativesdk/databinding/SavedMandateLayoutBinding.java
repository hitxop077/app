package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.bank_mandate.viewModel.SavedMandateViewModel;
import net.one97.paytm.nativesdk.widget.CustomMultipleLineTextView;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class SavedMandateLayoutBinding extends VI3TfJlk {
    public final ConstraintLayout clMainSavedMandate;
    public final BankEMandateAuthUsingViewBinding includeAuthUsingViewSaved;
    public final ImageView ivSavedMandateBank;
    public final LinearLayout llCheckBalanceContainer;
    public final LottieAnimationView ltvLoadingCheckbalance;
    protected SavedMandateViewModel mModel;
    protected View mView;
    public final CustomMultipleLineTextView rbBankName;
    public final RadioButton rbCheck;
    public final ButtonPayContainerBinding svdMandatePayButton;
    public final RoboTextView tvCheckBalance;
    public final TextView tvFetchingBalance;
    public final TextView tvInsufficientBalance;
    public final RoboTextView txtAccount;

    public SavedMandateLayoutBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, BankEMandateAuthUsingViewBinding bankEMandateAuthUsingViewBinding, ImageView imageView, LinearLayout linearLayout, LottieAnimationView lottieAnimationView, CustomMultipleLineTextView customMultipleLineTextView, RadioButton radioButton, ButtonPayContainerBinding buttonPayContainerBinding, RoboTextView roboTextView, TextView textView, TextView textView2, RoboTextView roboTextView2) {
        super(obj, view, i10);
        this.clMainSavedMandate = constraintLayout;
        this.includeAuthUsingViewSaved = bankEMandateAuthUsingViewBinding;
        this.ivSavedMandateBank = imageView;
        this.llCheckBalanceContainer = linearLayout;
        this.ltvLoadingCheckbalance = lottieAnimationView;
        this.rbBankName = customMultipleLineTextView;
        this.rbCheck = radioButton;
        this.svdMandatePayButton = buttonPayContainerBinding;
        this.tvCheckBalance = roboTextView;
        this.tvFetchingBalance = textView;
        this.tvInsufficientBalance = textView2;
        this.txtAccount = roboTextView2;
    }

    public static SavedMandateLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SavedMandateLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SavedMandateViewModel getModel() {
        return this.mModel;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setModel(SavedMandateViewModel savedMandateViewModel);

    public abstract void setView(View view);

    @Deprecated
    public static SavedMandateLayoutBinding bind(View view, Object obj) {
        return (SavedMandateLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.saved_mandate_layout);
    }

    @Deprecated
    public static SavedMandateLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SavedMandateLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.saved_mandate_layout, viewGroup, z10, obj);
    }

    public static SavedMandateLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SavedMandateLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SavedMandateLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.saved_mandate_layout, null, false, obj);
    }
}
