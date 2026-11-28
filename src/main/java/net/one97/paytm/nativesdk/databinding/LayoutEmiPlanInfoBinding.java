package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutEmiPlanInfoBinding extends VI3TfJlk {
    public final ImageView imgEmiCross;
    public final TextView tvAdditionalCashback;
    public final TextView tvChangePlan2;
    public final TextView tvEffectivePrice;
    public final TextView tvEmiGratification;
    public final TextView tvEmiInterestRate;
    public final TextView tvLabelEffectivePrice;
    public final TextView tvLabelTotalLoanAmount;
    public final ConstraintLayout tvSelectedEmiPlanDetailsContainer;
    public final TextView tvTitleAdditionalCashback;
    public final TextView tvTitleEmiGratification;
    public final TextView tvTitleTotalAmount;
    public final TextView tvTotalEmiPayableAmount;
    public final TextView tvTotalLoanAmount;

    public LayoutEmiPlanInfoBinding(Object obj, View view, int i10, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, ConstraintLayout constraintLayout, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12) {
        super(obj, view, i10);
        this.imgEmiCross = imageView;
        this.tvAdditionalCashback = textView;
        this.tvChangePlan2 = textView2;
        this.tvEffectivePrice = textView3;
        this.tvEmiGratification = textView4;
        this.tvEmiInterestRate = textView5;
        this.tvLabelEffectivePrice = textView6;
        this.tvLabelTotalLoanAmount = textView7;
        this.tvSelectedEmiPlanDetailsContainer = constraintLayout;
        this.tvTitleAdditionalCashback = textView8;
        this.tvTitleEmiGratification = textView9;
        this.tvTitleTotalAmount = textView10;
        this.tvTotalEmiPayableAmount = textView11;
        this.tvTotalLoanAmount = textView12;
    }

    public static LayoutEmiPlanInfoBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutEmiPlanInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutEmiPlanInfoBinding bind(View view, Object obj) {
        return (LayoutEmiPlanInfoBinding) VI3TfJlk.bind(obj, view, R.layout.layout_emi_plan_info);
    }

    @Deprecated
    public static LayoutEmiPlanInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutEmiPlanInfoBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_emi_plan_info, viewGroup, z10, obj);
    }

    public static LayoutEmiPlanInfoBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutEmiPlanInfoBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutEmiPlanInfoBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_emi_plan_info, null, false, obj);
    }
}
