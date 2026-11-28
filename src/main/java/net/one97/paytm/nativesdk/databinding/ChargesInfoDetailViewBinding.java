package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class ChargesInfoDetailViewBinding extends VI3TfJlk {
    public final ScrollView chargesMessage;
    public final AppCompatImageView close;
    public final View separatorLine;
    public final TextView tvCfOnUPIPPITtl;
    public final TextView tvCfUPIonAccAmt;
    public final TextView tvCfUPIonAccTtl;
    public final TextView tvCfUPIonAccTtl2;
    public final TextView tvCfUPIonCCTtl;
    public final TextView tvCfUPIonCCTtlAmt;
    public final TextView tvCfUPIonCreditLineAmt;
    public final TextView tvCfUPIonCreditLineTtl;
    public final TextView tvCfUPIonPPIAmt;
    public final TextView tvConvenienceFeeAmount;
    public final TextView tvConvenienceFeeInfo;
    public final TextView tvConvenienceFeeTitle;
    public final TextView tvPlatformFeeAmount;
    public final TextView tvPlatformFeeInfo;
    public final TextView tvPlatformFeeTitle;
    public final TextView tvTitle;

    public ChargesInfoDetailViewBinding(Object obj, View view, int i10, ScrollView scrollView, AppCompatImageView appCompatImageView, View view2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16) {
        super(obj, view, i10);
        this.chargesMessage = scrollView;
        this.close = appCompatImageView;
        this.separatorLine = view2;
        this.tvCfOnUPIPPITtl = textView;
        this.tvCfUPIonAccAmt = textView2;
        this.tvCfUPIonAccTtl = textView3;
        this.tvCfUPIonAccTtl2 = textView4;
        this.tvCfUPIonCCTtl = textView5;
        this.tvCfUPIonCCTtlAmt = textView6;
        this.tvCfUPIonCreditLineAmt = textView7;
        this.tvCfUPIonCreditLineTtl = textView8;
        this.tvCfUPIonPPIAmt = textView9;
        this.tvConvenienceFeeAmount = textView10;
        this.tvConvenienceFeeInfo = textView11;
        this.tvConvenienceFeeTitle = textView12;
        this.tvPlatformFeeAmount = textView13;
        this.tvPlatformFeeInfo = textView14;
        this.tvPlatformFeeTitle = textView15;
        this.tvTitle = textView16;
    }

    public static ChargesInfoDetailViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ChargesInfoDetailViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ChargesInfoDetailViewBinding bind(View view, Object obj) {
        return (ChargesInfoDetailViewBinding) VI3TfJlk.bind(obj, view, R.layout.charges_info_detail_view);
    }

    @Deprecated
    public static ChargesInfoDetailViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ChargesInfoDetailViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.charges_info_detail_view, viewGroup, z10, obj);
    }

    public static ChargesInfoDetailViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ChargesInfoDetailViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ChargesInfoDetailViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.charges_info_detail_view, null, false, obj);
    }
}
