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
public abstract class LayoutEmiTenureListViewBinding extends VI3TfJlk {
    public final RecyclerView rvEmiDetails;
    public final TextView tvTotalCashback;
    public final TextView tvTotalEmiAmount;

    public LayoutEmiTenureListViewBinding(Object obj, View view, int i10, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.rvEmiDetails = recyclerView;
        this.tvTotalCashback = textView;
        this.tvTotalEmiAmount = textView2;
    }

    public static LayoutEmiTenureListViewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutEmiTenureListViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutEmiTenureListViewBinding bind(View view, Object obj) {
        return (LayoutEmiTenureListViewBinding) VI3TfJlk.bind(obj, view, R.layout.layout_emi_tenure_list_view);
    }

    @Deprecated
    public static LayoutEmiTenureListViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutEmiTenureListViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_emi_tenure_list_view, viewGroup, z10, obj);
    }

    public static LayoutEmiTenureListViewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutEmiTenureListViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutEmiTenureListViewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_emi_tenure_list_view, null, false, obj);
    }
}
