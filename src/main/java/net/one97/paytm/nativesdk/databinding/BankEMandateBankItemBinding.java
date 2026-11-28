package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class BankEMandateBankItemBinding extends VI3TfJlk {
    public final ImageView ivBankMandateBankItem;
    public final ImageView ivBgBankMandateBankItem;
    public final ImageView ivSelectedBankIcon;
    public final RoboTextView tvBankMandateBankItem;

    public BankEMandateBankItemBinding(Object obj, View view, int i10, ImageView imageView, ImageView imageView2, ImageView imageView3, RoboTextView roboTextView) {
        super(obj, view, i10);
        this.ivBankMandateBankItem = imageView;
        this.ivBgBankMandateBankItem = imageView2;
        this.ivSelectedBankIcon = imageView3;
        this.tvBankMandateBankItem = roboTextView;
    }

    public static BankEMandateBankItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static BankEMandateBankItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static BankEMandateBankItemBinding bind(View view, Object obj) {
        return (BankEMandateBankItemBinding) VI3TfJlk.bind(obj, view, R.layout.bank_e_mandate_bank_item);
    }

    @Deprecated
    public static BankEMandateBankItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (BankEMandateBankItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bank_e_mandate_bank_item, viewGroup, z10, obj);
    }

    public static BankEMandateBankItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static BankEMandateBankItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (BankEMandateBankItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bank_e_mandate_bank_item, null, false, obj);
    }
}
