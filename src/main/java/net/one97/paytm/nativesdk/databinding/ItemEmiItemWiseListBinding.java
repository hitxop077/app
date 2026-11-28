package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class ItemEmiItemWiseListBinding extends VI3TfJlk {
    public final ConstraintLayout loanBreakupCollapsibleView;
    public final View separator2;
    public final TextView tvAdditionalCashback;
    public final TextView tvAdditionalDiscount;
    public final TextView tvEmiCashback;
    public final TextView tvEmiDiscount;
    public final AppCompatTextView tvItemName;
    public final TextView tvLabelAdditionalCashback;
    public final TextView tvLabelAdditionalDiscount;
    public final TextView tvLabelEffectivePriceNew;
    public final TextView tvLabelEmiCashback;
    public final TextView tvLabelEmiDiscount;
    public final TextView tvLabelPrice;
    public final TextView tvPayableAmountNew;
    public final TextView tvPrice;
    public final AppCompatTextView tvStandardEmiLabel;
    public final AppCompatTextView tvSubventionEmiLabel;

    public ItemEmiItemWiseListBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, View view2, TextView textView, TextView textView2, TextView textView3, TextView textView4, AppCompatTextView appCompatTextView, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3) {
        super(obj, view, i10);
        this.loanBreakupCollapsibleView = constraintLayout;
        this.separator2 = view2;
        this.tvAdditionalCashback = textView;
        this.tvAdditionalDiscount = textView2;
        this.tvEmiCashback = textView3;
        this.tvEmiDiscount = textView4;
        this.tvItemName = appCompatTextView;
        this.tvLabelAdditionalCashback = textView5;
        this.tvLabelAdditionalDiscount = textView6;
        this.tvLabelEffectivePriceNew = textView7;
        this.tvLabelEmiCashback = textView8;
        this.tvLabelEmiDiscount = textView9;
        this.tvLabelPrice = textView10;
        this.tvPayableAmountNew = textView11;
        this.tvPrice = textView12;
        this.tvStandardEmiLabel = appCompatTextView2;
        this.tvSubventionEmiLabel = appCompatTextView3;
    }

    public static ItemEmiItemWiseListBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemEmiItemWiseListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ItemEmiItemWiseListBinding bind(View view, Object obj) {
        return (ItemEmiItemWiseListBinding) VI3TfJlk.bind(obj, view, R.layout.item_emi_item_wise_list);
    }

    @Deprecated
    public static ItemEmiItemWiseListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemEmiItemWiseListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_emi_item_wise_list, viewGroup, z10, obj);
    }

    public static ItemEmiItemWiseListBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemEmiItemWiseListBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemEmiItemWiseListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_emi_item_wise_list, null, false, obj);
    }
}
