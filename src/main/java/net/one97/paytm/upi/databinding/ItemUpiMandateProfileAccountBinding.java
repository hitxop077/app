package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.imageview.ShapeableImageView;
import net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.MandateConfirmationViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemUpiMandateProfileAccountBinding extends androidx.databinding.VI3TfJlk {
    public final CheckBox cbBankIcon;
    public final ShapeableImageView ivBank;
    protected Go.AAnYcst mUiData;
    protected MandateConfirmationViewModel mViewModel;
    public final ConstraintLayout relativeLayout;
    public final TextView tvBankName;
    public final TextView tvCheckBalance;
    public final TextView tvError;
    public final LottieAnimationView upiProgressBar;

    public ItemUpiMandateProfileAccountBinding(Object obj, View view, int i10, CheckBox checkBox, ShapeableImageView shapeableImageView, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, LottieAnimationView lottieAnimationView) {
        super(obj, view, i10);
        this.cbBankIcon = checkBox;
        this.ivBank = shapeableImageView;
        this.relativeLayout = constraintLayout;
        this.tvBankName = textView;
        this.tvCheckBalance = textView2;
        this.tvError = textView3;
        this.upiProgressBar = lottieAnimationView;
    }

    public static ItemUpiMandateProfileAccountBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemUpiMandateProfileAccountBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Go.AAnYcst getUiData() {
        return this.mUiData;
    }

    public MandateConfirmationViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setUiData(Go.AAnYcst aAnYcst);

    public abstract void setViewModel(MandateConfirmationViewModel mandateConfirmationViewModel);

    @Deprecated
    public static ItemUpiMandateProfileAccountBinding bind(View view, Object obj) {
        return (ItemUpiMandateProfileAccountBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.item_upi_mandate_profile_account);
    }

    @Deprecated
    public static ItemUpiMandateProfileAccountBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemUpiMandateProfileAccountBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_upi_mandate_profile_account, viewGroup, z10, obj);
    }

    public static ItemUpiMandateProfileAccountBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemUpiMandateProfileAccountBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemUpiMandateProfileAccountBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_upi_mandate_profile_account, null, false, obj);
    }
}
