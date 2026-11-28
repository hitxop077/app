package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutBankOfferCorousalBinding extends VI3TfJlk {
    public final RecyclerView rvBankOffers;
    public final TextView tvOffersOnCards;
    public final TextView tvShowAllBankOffers;

    public LayoutBankOfferCorousalBinding(Object obj, View view, int i10, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.rvBankOffers = recyclerView;
        this.tvOffersOnCards = textView;
        this.tvShowAllBankOffers = textView2;
    }

    public static LayoutBankOfferCorousalBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutBankOfferCorousalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutBankOfferCorousalBinding bind(View view, Object obj) {
        return (LayoutBankOfferCorousalBinding) VI3TfJlk.bind(obj, view, R.layout.layout_bank_offer_corousal);
    }

    @Deprecated
    public static LayoutBankOfferCorousalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutBankOfferCorousalBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_bank_offer_corousal, viewGroup, z10, obj);
    }

    public static LayoutBankOfferCorousalBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutBankOfferCorousalBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutBankOfferCorousalBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_bank_offer_corousal, null, false, obj);
    }
}
