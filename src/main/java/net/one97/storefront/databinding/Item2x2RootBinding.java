package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.viewholder.SFItemVHWithRV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class Item2x2RootBinding extends VI3TfJlk {
    public final ConstraintLayout accClParent;
    public final RecyclerView accRvThinBanner;
    protected SFItemRVAdapter mAdapter;
    protected SFItemVHWithRV mHandler;
    protected Item mItem;
    protected RecyclerView.VI3TfJlk mLayoutManager;
    protected Boolean mTitle;
    protected View mView;

    public Item2x2RootBinding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.accClParent = constraintLayout;
        this.accRvThinBanner = recyclerView;
    }

    public static Item2x2RootBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static Item2x2RootBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SFItemRVAdapter getAdapter() {
        return this.mAdapter;
    }

    public SFItemVHWithRV getHandler() {
        return this.mHandler;
    }

    public Item getItem() {
        return this.mItem;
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

    public abstract void setHandler(SFItemVHWithRV sFItemVHWithRV);

    public abstract void setItem(Item item);

    public abstract void setLayoutManager(RecyclerView.VI3TfJlk vI3TfJlk);

    public abstract void setTitle(Boolean bool);

    public abstract void setView(View view);

    @Deprecated
    public static Item2x2RootBinding bind(android.view.View view, Object obj) {
        return (Item2x2RootBinding) VI3TfJlk.bind(obj, view, R.layout.item_2x2_root);
    }

    @Deprecated
    public static Item2x2RootBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (Item2x2RootBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_2x2_root, viewGroup, z10, obj);
    }

    public static Item2x2RootBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static Item2x2RootBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (Item2x2RootBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_2x2_root, null, false, obj);
    }
}
