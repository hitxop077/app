package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class BsSubscriptionDetailsBinding extends VI3TfJlk {
    public final TextView btnPaySubsDetails;
    public final ConstraintLayout clSubsDetailCard;
    public final ConstraintLayout clSubsDetailSheet;
    public final ImageView imgCancel;
    public final ImageView ivBankSubLogo;
    public final LinearLayout lnrPaySubsDetails;
    public final Group subsUpiPushGroup;
    public final TextView tvActualAmountVary;
    public final TextView tvBankAcDetails;
    public final TextView tvBankAcType;
    public final TextView tvBankIfscCode;
    public final TextView tvBankNameAcNum;
    public final TextView tvBsTitle;
    public final TextView tvFrequencyValue;
    public final TextView tvNextPaymentTitle;
    public final TextView tvNextPaymentValue;
    public final TextView tvRenewalAmountTitle;
    public final TextView tvRenewalAmountValue;
    public final TextView tvSubsFrequencyTitle;
    public final TextView tvSubsHeading;
    public final TextView tvSubsValidityTitle;
    public final TextView tvSubsValidityValue;
    public final TextView tvTxnAmountTitle;
    public final TextView tvTxnAmountValue;
    public final View viewDividerSubDetails;
    public final View viewIvBankSubLogo;

    public BsSubscriptionDetailsBinding(Object obj, View view, int i10, TextView textView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, Group group, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, View view2, View view3) {
        super(obj, view, i10);
        this.btnPaySubsDetails = textView;
        this.clSubsDetailCard = constraintLayout;
        this.clSubsDetailSheet = constraintLayout2;
        this.imgCancel = imageView;
        this.ivBankSubLogo = imageView2;
        this.lnrPaySubsDetails = linearLayout;
        this.subsUpiPushGroup = group;
        this.tvActualAmountVary = textView2;
        this.tvBankAcDetails = textView3;
        this.tvBankAcType = textView4;
        this.tvBankIfscCode = textView5;
        this.tvBankNameAcNum = textView6;
        this.tvBsTitle = textView7;
        this.tvFrequencyValue = textView8;
        this.tvNextPaymentTitle = textView9;
        this.tvNextPaymentValue = textView10;
        this.tvRenewalAmountTitle = textView11;
        this.tvRenewalAmountValue = textView12;
        this.tvSubsFrequencyTitle = textView13;
        this.tvSubsHeading = textView14;
        this.tvSubsValidityTitle = textView15;
        this.tvSubsValidityValue = textView16;
        this.tvTxnAmountTitle = textView17;
        this.tvTxnAmountValue = textView18;
        this.viewDividerSubDetails = view2;
        this.viewIvBankSubLogo = view3;
    }

    public static BsSubscriptionDetailsBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static BsSubscriptionDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static BsSubscriptionDetailsBinding bind(View view, Object obj) {
        return (BsSubscriptionDetailsBinding) VI3TfJlk.bind(obj, view, R.layout.bs_subscription_details);
    }

    @Deprecated
    public static BsSubscriptionDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (BsSubscriptionDetailsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bs_subscription_details, viewGroup, z10, obj);
    }

    public static BsSubscriptionDetailsBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static BsSubscriptionDetailsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (BsSubscriptionDetailsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bs_subscription_details, null, false, obj);
    }
}
