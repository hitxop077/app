package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentAddMoneyFeesBinding extends VI3TfJlk {
    public final View divider;
    public final ImageView ivClose;
    public final LinearLayout lytBottomLines;
    public final RelativeLayout rlAmtCard;
    public final TextView tvBaseAmt;
    public final TextView tvBaseAmtText;
    public final TextView tvChargesAmt;
    public final TextView tvChargesText;
    public final TextView tvDesc;
    public final TextView tvDisclaimer;
    public final TextView tvNetPayableAmt;
    public final RelativeLayout tvProceed;
    public final TextView tvTitle;

    public FragmentAddMoneyFeesBinding(Object obj, View view, int i10, View view2, ImageView imageView, LinearLayout linearLayout, RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, RelativeLayout relativeLayout2, TextView textView8) {
        super(obj, view, i10);
        this.divider = view2;
        this.ivClose = imageView;
        this.lytBottomLines = linearLayout;
        this.rlAmtCard = relativeLayout;
        this.tvBaseAmt = textView;
        this.tvBaseAmtText = textView2;
        this.tvChargesAmt = textView3;
        this.tvChargesText = textView4;
        this.tvDesc = textView5;
        this.tvDisclaimer = textView6;
        this.tvNetPayableAmt = textView7;
        this.tvProceed = relativeLayout2;
        this.tvTitle = textView8;
    }

    public static FragmentAddMoneyFeesBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentAddMoneyFeesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentAddMoneyFeesBinding bind(View view, Object obj) {
        return (FragmentAddMoneyFeesBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_add_money_fees);
    }

    @Deprecated
    public static FragmentAddMoneyFeesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentAddMoneyFeesBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_add_money_fees, viewGroup, z10, obj);
    }

    public static FragmentAddMoneyFeesBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentAddMoneyFeesBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentAddMoneyFeesBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_add_money_fees, null, false, obj);
    }
}
