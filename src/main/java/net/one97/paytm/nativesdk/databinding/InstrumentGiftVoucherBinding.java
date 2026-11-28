package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class InstrumentGiftVoucherBinding extends VI3TfJlk {
    public final RoboTextView amount;
    public final ButtonPayContainerBinding giftVoucherPayButton;
    public final TextView gvName;
    public final ConstraintLayout instrumentContainer;
    public final RadioButton radioButton;
    public final TextView tvBankOfferError;

    public InstrumentGiftVoucherBinding(Object obj, View view, int i10, RoboTextView roboTextView, ButtonPayContainerBinding buttonPayContainerBinding, TextView textView, ConstraintLayout constraintLayout, RadioButton radioButton, TextView textView2) {
        super(obj, view, i10);
        this.amount = roboTextView;
        this.giftVoucherPayButton = buttonPayContainerBinding;
        this.gvName = textView;
        this.instrumentContainer = constraintLayout;
        this.radioButton = radioButton;
        this.tvBankOfferError = textView2;
    }

    public static InstrumentGiftVoucherBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static InstrumentGiftVoucherBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static InstrumentGiftVoucherBinding bind(View view, Object obj) {
        return (InstrumentGiftVoucherBinding) VI3TfJlk.bind(obj, view, R.layout.instrument_gift_voucher);
    }

    @Deprecated
    public static InstrumentGiftVoucherBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (InstrumentGiftVoucherBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.instrument_gift_voucher, viewGroup, z10, obj);
    }

    public static InstrumentGiftVoucherBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static InstrumentGiftVoucherBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (InstrumentGiftVoucherBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.instrument_gift_voucher, null, false, obj);
    }
}
