package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentBankOffersWithApplyCtaBinding extends VI3TfJlk {
    public final Button btnProceedOfferList;
    public final RecyclerView rvBankOffers;
    public final TextView tvBankOffer;

    public FragmentBankOffersWithApplyCtaBinding(Object obj, View view, int i10, Button button, RecyclerView recyclerView, TextView textView) {
        super(obj, view, i10);
        this.btnProceedOfferList = button;
        this.rvBankOffers = recyclerView;
        this.tvBankOffer = textView;
    }

    public static FragmentBankOffersWithApplyCtaBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentBankOffersWithApplyCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentBankOffersWithApplyCtaBinding bind(View view, Object obj) {
        return (FragmentBankOffersWithApplyCtaBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_bank_offers_with_apply_cta);
    }

    @Deprecated
    public static FragmentBankOffersWithApplyCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentBankOffersWithApplyCtaBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_bank_offers_with_apply_cta, viewGroup, z10, obj);
    }

    public static FragmentBankOffersWithApplyCtaBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentBankOffersWithApplyCtaBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentBankOffersWithApplyCtaBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_bank_offers_with_apply_cta, null, false, obj);
    }
}
