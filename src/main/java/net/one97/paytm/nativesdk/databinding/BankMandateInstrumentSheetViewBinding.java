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
public abstract class BankMandateInstrumentSheetViewBinding extends VI3TfJlk {
    public final ConstraintLayout bankMandateInstrumentSheet;
    public final ImageView ivOptionItemLogo;
    public final ImageView ivRightArrow;
    public final TextView tvGeneralPayModeInfo;
    public final TextView tvLimitExhaust;
    public final TextView tvOptionItemPrimaryInfo;
    public final TextView tvSubtext;

    public BankMandateInstrumentSheetViewBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i10);
        this.bankMandateInstrumentSheet = constraintLayout;
        this.ivOptionItemLogo = imageView;
        this.ivRightArrow = imageView2;
        this.tvGeneralPayModeInfo = textView;
        this.tvLimitExhaust = textView2;
        this.tvOptionItemPrimaryInfo = textView3;
        this.tvSubtext = textView4;
    }

    public static BankMandateInstrumentSheetViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static BankMandateInstrumentSheetViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static BankMandateInstrumentSheetViewBinding bind(View view, Object obj) {
        return (BankMandateInstrumentSheetViewBinding) VI3TfJlk.bind(obj, view, R.layout.bank_mandate_instrument_sheet_view);
    }

    @Deprecated
    public static BankMandateInstrumentSheetViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (BankMandateInstrumentSheetViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bank_mandate_instrument_sheet_view, viewGroup, z10, obj);
    }

    public static BankMandateInstrumentSheetViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static BankMandateInstrumentSheetViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (BankMandateInstrumentSheetViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bank_mandate_instrument_sheet_view, null, false, obj);
    }
}
