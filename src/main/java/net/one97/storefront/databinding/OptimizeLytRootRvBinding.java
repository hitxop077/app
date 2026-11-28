package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class OptimizeLytRootRvBinding extends VI3TfJlk {
    public final LinearLayout accLlParent;
    public final RecyclerView accRvThinBanner;
    public final LinearLayout headerRow;
    public final Gyx10a headerViewStub;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected View mView;
    public final TextView viewAll;
    public final SFRobotoTextView viewName;

    public OptimizeLytRootRvBinding(Object obj, android.view.View view, int i10, LinearLayout linearLayout, RecyclerView recyclerView, LinearLayout linearLayout2, Gyx10a gyx10a, TextView textView, SFRobotoTextView sFRobotoTextView) {
        super(obj, view, i10);
        this.accLlParent = linearLayout;
        this.accRvThinBanner = recyclerView;
        this.headerRow = linearLayout2;
        this.headerViewStub = gyx10a;
        this.viewAll = textView;
        this.viewName = sFRobotoTextView;
    }

    public static OptimizeLytRootRvBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static OptimizeLytRootRvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setView(View view);

    @Deprecated
    public static OptimizeLytRootRvBinding bind(android.view.View view, Object obj) {
        return (OptimizeLytRootRvBinding) VI3TfJlk.bind(obj, view, R.layout.optimize_lyt_root_rv);
    }

    @Deprecated
    public static OptimizeLytRootRvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (OptimizeLytRootRvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.optimize_lyt_root_rv, viewGroup, z10, obj);
    }

    public static OptimizeLytRootRvBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static OptimizeLytRootRvBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (OptimizeLytRootRvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.optimize_lyt_root_rv, null, false, obj);
    }
}
