package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class BankEMandateAuthItemBinding extends VI3TfJlk {
    public final RadioButton rbAuthUsing;

    public BankEMandateAuthItemBinding(Object obj, View view, int i10, RadioButton radioButton) {
        super(obj, view, i10);
        this.rbAuthUsing = radioButton;
    }

    public static BankEMandateAuthItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static BankEMandateAuthItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static BankEMandateAuthItemBinding bind(View view, Object obj) {
        return (BankEMandateAuthItemBinding) VI3TfJlk.bind(obj, view, R.layout.bank_e_mandate_auth_item);
    }

    @Deprecated
    public static BankEMandateAuthItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (BankEMandateAuthItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bank_e_mandate_auth_item, viewGroup, z10, obj);
    }

    public static BankEMandateAuthItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static BankEMandateAuthItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (BankEMandateAuthItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bank_e_mandate_auth_item, null, false, obj);
    }
}
