package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class BankEMandateAuthUsingViewBinding extends VI3TfJlk {
    public final ConstraintLayout clBankEMandateAuth;
    public final RecyclerView rvBankEMandateAuthList;
    public final RoboTextView tvAuthenticateUsing;

    public BankEMandateAuthUsingViewBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, RecyclerView recyclerView, RoboTextView roboTextView) {
        super(obj, view, i10);
        this.clBankEMandateAuth = constraintLayout;
        this.rvBankEMandateAuthList = recyclerView;
        this.tvAuthenticateUsing = roboTextView;
    }

    public static BankEMandateAuthUsingViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static BankEMandateAuthUsingViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static BankEMandateAuthUsingViewBinding bind(View view, Object obj) {
        return (BankEMandateAuthUsingViewBinding) VI3TfJlk.bind(obj, view, R.layout.bank_e_mandate_auth_using_view);
    }

    @Deprecated
    public static BankEMandateAuthUsingViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (BankEMandateAuthUsingViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bank_e_mandate_auth_using_view, viewGroup, z10, obj);
    }

    public static BankEMandateAuthUsingViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static BankEMandateAuthUsingViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (BankEMandateAuthUsingViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bank_e_mandate_auth_using_view, null, false, obj);
    }
}
