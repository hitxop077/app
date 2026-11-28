package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentBankFlowEmiSavedCardListBinding extends VI3TfJlk {
    public final LinearLayout savedCardContainer;
    public final RecyclerView savedCardList;

    public FragmentBankFlowEmiSavedCardListBinding(Object obj, View view, int i10, LinearLayout linearLayout, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.savedCardContainer = linearLayout;
        this.savedCardList = recyclerView;
    }

    public static FragmentBankFlowEmiSavedCardListBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentBankFlowEmiSavedCardListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentBankFlowEmiSavedCardListBinding bind(View view, Object obj) {
        return (FragmentBankFlowEmiSavedCardListBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_bank_flow_emi_saved_card_list);
    }

    @Deprecated
    public static FragmentBankFlowEmiSavedCardListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentBankFlowEmiSavedCardListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_bank_flow_emi_saved_card_list, viewGroup, z10, obj);
    }

    public static FragmentBankFlowEmiSavedCardListBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentBankFlowEmiSavedCardListBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentBankFlowEmiSavedCardListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_bank_flow_emi_saved_card_list, null, false, obj);
    }
}
