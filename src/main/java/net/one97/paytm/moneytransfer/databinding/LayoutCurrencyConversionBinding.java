package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class LayoutCurrencyConversionBinding extends androidx.databinding.VI3TfJlk {
    public final Guideline guideline1;
    protected int mBgColor;
    public final TextView tvConversionFee;
    public final TextView tvConversionFeeDesc;
    public final TextView tvConversionFeeLabel;
    public final TextView tvConversionRate;
    public final TextView tvConvertedAmount;
    public final TextView tvConvertedAmountLabel;

    public LayoutCurrencyConversionBinding(Object obj, View view, int i10, Guideline guideline, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i10);
        this.guideline1 = guideline;
        this.tvConversionFee = textView;
        this.tvConversionFeeDesc = textView2;
        this.tvConversionFeeLabel = textView3;
        this.tvConversionRate = textView4;
        this.tvConvertedAmount = textView5;
        this.tvConvertedAmountLabel = textView6;
    }

    public static LayoutCurrencyConversionBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutCurrencyConversionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public int getBgColor() {
        return this.mBgColor;
    }

    public abstract void setBgColor(int i10);

    @Deprecated
    public static LayoutCurrencyConversionBinding bind(View view, Object obj) {
        return (LayoutCurrencyConversionBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.moneytransfer.AXWzg4r.layout_currency_conversion);
    }

    @Deprecated
    public static LayoutCurrencyConversionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutCurrencyConversionBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.layout_currency_conversion, viewGroup, z10, obj);
    }

    public static LayoutCurrencyConversionBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutCurrencyConversionBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutCurrencyConversionBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.moneytransfer.AXWzg4r.layout_currency_conversion, null, false, obj);
    }
}
