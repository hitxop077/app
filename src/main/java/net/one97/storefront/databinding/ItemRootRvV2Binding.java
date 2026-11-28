package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.viewholder.SFItemVHWithRV;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemRootRvV2Binding extends VI3TfJlk {
    public final ConstraintLayout accClParent;
    public final RecyclerView accRvThinBanner;
    public final WidgetHeaderLayoutBinding headerLayout;
    protected SFItemRVAdapter mAdapter;
    protected CustomAction mCustomAction;
    protected SFItemVHWithRV mHandler;
    protected RecyclerView.VI3TfJlk mLayoutManager;
    protected Boolean mTitle;
    protected View mView;

    public ItemRootRvV2Binding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, RecyclerView recyclerView, WidgetHeaderLayoutBinding widgetHeaderLayoutBinding) {
        super(obj, view, i10);
        this.accClParent = constraintLayout;
        this.accRvThinBanner = recyclerView;
        this.headerLayout = widgetHeaderLayoutBinding;
    }

    public static ItemRootRvV2Binding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemRootRvV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SFItemRVAdapter getAdapter() {
        return this.mAdapter;
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public SFItemVHWithRV getHandler() {
        return this.mHandler;
    }

    public RecyclerView.VI3TfJlk getLayoutManager() {
        return this.mLayoutManager;
    }

    public Boolean getTitle() {
        return this.mTitle;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setAdapter(SFItemRVAdapter sFItemRVAdapter);

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(SFItemVHWithRV sFItemVHWithRV);

    public abstract void setLayoutManager(RecyclerView.VI3TfJlk vI3TfJlk);

    public abstract void setTitle(Boolean bool);

    public abstract void setView(View view);

    @Deprecated
    public static ItemRootRvV2Binding bind(android.view.View view, Object obj) {
        return (ItemRootRvV2Binding) VI3TfJlk.bind(obj, view, R.layout.item_root_rv_v2);
    }

    @Deprecated
    public static ItemRootRvV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemRootRvV2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_root_rv_v2, viewGroup, z10, obj);
    }

    public static ItemRootRvV2Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemRootRvV2Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemRootRvV2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_root_rv_v2, null, false, obj);
    }
}
