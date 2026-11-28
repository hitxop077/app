package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.viewholder.SFItemVHWithRV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemSmartIconButton2xnRootBinding extends VI3TfJlk {
    public final ConstraintLayout accClParent;
    public final RecyclerView accRvThinBanner;
    protected SFItemRVAdapter mAdapter;
    protected SFItemVHWithRV mHandler;
    protected Item mItem;
    protected RecyclerView.VI3TfJlk mLayoutManager;
    protected Boolean mTitle;
    protected View mView;
    public final SFRobotoTextView viewAll;
    public final SFRobotoTextView viewName;

    public ItemSmartIconButton2xnRootBinding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, RecyclerView recyclerView, SFRobotoTextView sFRobotoTextView, SFRobotoTextView sFRobotoTextView2) {
        super(obj, view, i10);
        this.accClParent = constraintLayout;
        this.accRvThinBanner = recyclerView;
        this.viewAll = sFRobotoTextView;
        this.viewName = sFRobotoTextView2;
    }

    public static ItemSmartIconButton2xnRootBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemSmartIconButton2xnRootBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemSmartIconButton2xnRootBinding bind(android.view.View view, Object obj) {
        return (ItemSmartIconButton2xnRootBinding) VI3TfJlk.bind(obj, view, R.layout.item_smart_icon_button_2xn_root);
    }

    @Deprecated
    public static ItemSmartIconButton2xnRootBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemSmartIconButton2xnRootBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_icon_button_2xn_root, viewGroup, z10, obj);
    }

    public static ItemSmartIconButton2xnRootBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemSmartIconButton2xnRootBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSmartIconButton2xnRootBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_icon_button_2xn_root, null, false, obj);
    }
}
