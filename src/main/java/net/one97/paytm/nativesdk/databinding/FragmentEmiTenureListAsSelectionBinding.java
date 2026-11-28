package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FragmentEmiTenureListAsSelectionBinding extends VI3TfJlk {
    public final EmiDetailsBottomSheet emiTenureDetailsBankSelection;
    public final TextView tvSubHeaderTitle;

    public FragmentEmiTenureListAsSelectionBinding(Object obj, View view, int i10, EmiDetailsBottomSheet emiDetailsBottomSheet, TextView textView) {
        super(obj, view, i10);
        this.emiTenureDetailsBankSelection = emiDetailsBottomSheet;
        this.tvSubHeaderTitle = textView;
    }

    public static FragmentEmiTenureListAsSelectionBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentEmiTenureListAsSelectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentEmiTenureListAsSelectionBinding bind(View view, Object obj) {
        return (FragmentEmiTenureListAsSelectionBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_emi_tenure_list_as_selection);
    }

    @Deprecated
    public static FragmentEmiTenureListAsSelectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentEmiTenureListAsSelectionBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_emi_tenure_list_as_selection, viewGroup, z10, obj);
    }

    public static FragmentEmiTenureListAsSelectionBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentEmiTenureListAsSelectionBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentEmiTenureListAsSelectionBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_emi_tenure_list_as_selection, null, false, obj);
    }
}
