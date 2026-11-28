package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class Tabbed1ItemSortBottomsheetBinding extends VI3TfJlk {
    public final ConstraintLayout bottomSheet;
    public final SFBaseImageView closeButton;
    protected CustomAction mCustomAction;
    public final RecyclerView sortRecyclerview;
    public final TextView sorttv;

    public Tabbed1ItemSortBottomsheetBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView, RecyclerView recyclerView, TextView textView) {
        super(obj, view, i10);
        this.bottomSheet = constraintLayout;
        this.closeButton = sFBaseImageView;
        this.sortRecyclerview = recyclerView;
        this.sorttv = textView;
    }

    public static Tabbed1ItemSortBottomsheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static Tabbed1ItemSortBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public abstract void setCustomAction(CustomAction customAction);

    @Deprecated
    public static Tabbed1ItemSortBottomsheetBinding bind(View view, Object obj) {
        return (Tabbed1ItemSortBottomsheetBinding) VI3TfJlk.bind(obj, view, R.layout.tabbed1_item_sort_bottomsheet);
    }

    @Deprecated
    public static Tabbed1ItemSortBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (Tabbed1ItemSortBottomsheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.tabbed1_item_sort_bottomsheet, viewGroup, z10, obj);
    }

    public static Tabbed1ItemSortBottomsheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static Tabbed1ItemSortBottomsheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (Tabbed1ItemSortBottomsheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.tabbed1_item_sort_bottomsheet, null, false, obj);
    }
}
