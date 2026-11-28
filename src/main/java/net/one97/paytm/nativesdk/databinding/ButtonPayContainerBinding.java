package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class ButtonPayContainerBinding extends VI3TfJlk {
    public final InstrumentProceedButton proceedButton;

    public ButtonPayContainerBinding(Object obj, View view, int i10, InstrumentProceedButton instrumentProceedButton) {
        super(obj, view, i10);
        this.proceedButton = instrumentProceedButton;
    }

    public static ButtonPayContainerBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ButtonPayContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ButtonPayContainerBinding bind(View view, Object obj) {
        return (ButtonPayContainerBinding) VI3TfJlk.bind(obj, view, R.layout.button_pay_container);
    }

    @Deprecated
    public static ButtonPayContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ButtonPayContainerBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.button_pay_container, viewGroup, z10, obj);
    }

    public static ButtonPayContainerBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ButtonPayContainerBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ButtonPayContainerBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.button_pay_container, null, false, obj);
    }
}
