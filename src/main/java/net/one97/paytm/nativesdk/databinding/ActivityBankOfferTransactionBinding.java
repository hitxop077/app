package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class ActivityBankOfferTransactionBinding extends VI3TfJlk {
    public final FrameLayout easypayBrowserFragment;
    public final FrameLayout fragmentContainer;

    public ActivityBankOfferTransactionBinding(Object obj, View view, int i10, FrameLayout frameLayout, FrameLayout frameLayout2) {
        super(obj, view, i10);
        this.easypayBrowserFragment = frameLayout;
        this.fragmentContainer = frameLayout2;
    }

    public static ActivityBankOfferTransactionBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ActivityBankOfferTransactionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ActivityBankOfferTransactionBinding bind(View view, Object obj) {
        return (ActivityBankOfferTransactionBinding) VI3TfJlk.bind(obj, view, R.layout.activity_bank_offer_transaction);
    }

    @Deprecated
    public static ActivityBankOfferTransactionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ActivityBankOfferTransactionBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_bank_offer_transaction, viewGroup, z10, obj);
    }

    public static ActivityBankOfferTransactionBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ActivityBankOfferTransactionBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityBankOfferTransactionBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_bank_offer_transaction, null, false, obj);
    }
}
