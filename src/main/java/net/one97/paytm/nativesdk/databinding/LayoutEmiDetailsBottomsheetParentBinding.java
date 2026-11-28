package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LayoutEmiDetailsBottomsheetParentBinding extends VI3TfJlk {
    public final ConstraintLayout clRootView;
    public final EmiDetailsBottomSheet emiDetailsView;
    public final ImageView imgCancel;
    public final NestedScrollView nsscr;
    public final TextView tvTitle;

    public LayoutEmiDetailsBottomsheetParentBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, EmiDetailsBottomSheet emiDetailsBottomSheet, ImageView imageView, NestedScrollView nestedScrollView, TextView textView) {
        super(obj, view, i10);
        this.clRootView = constraintLayout;
        this.emiDetailsView = emiDetailsBottomSheet;
        this.imgCancel = imageView;
        this.nsscr = nestedScrollView;
        this.tvTitle = textView;
    }

    public static LayoutEmiDetailsBottomsheetParentBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutEmiDetailsBottomsheetParentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutEmiDetailsBottomsheetParentBinding bind(View view, Object obj) {
        return (LayoutEmiDetailsBottomsheetParentBinding) VI3TfJlk.bind(obj, view, R.layout.layout_emi_details_bottomsheet_parent);
    }

    @Deprecated
    public static LayoutEmiDetailsBottomsheetParentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutEmiDetailsBottomsheetParentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_emi_details_bottomsheet_parent, viewGroup, z10, obj);
    }

    public static LayoutEmiDetailsBottomsheetParentBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutEmiDetailsBottomsheetParentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutEmiDetailsBottomsheetParentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_emi_details_bottomsheet_parent, null, false, obj);
    }
}
