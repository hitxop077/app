package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.customviews.FlashSaleView;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.viewholder.SFItemVHWithRV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemRootRvNewBinding extends VI3TfJlk {
    public final ConstraintLayout accClParent;
    public final RecyclerView accRvThinBanner;
    public final View background;
    public final Barrier barrier1;
    public final View colorBackground;
    public final SFBaseImageView imgBg;
    public final SFBaseImageView ivFlashImage;
    public final View layoutBackground;
    protected SFItemRVAdapter mAdapter;
    protected SFItemVHWithRV mHandler;
    protected RecyclerView.VI3TfJlk mLayoutManager;
    protected Boolean mTitle;
    protected net.one97.storefront.modal.sfcommon.View mView;
    public final View marginView1;
    public final View marginView2;
    public final View superLayout;
    public final FlashSaleView timerView;
    public final TextView tvEndsIn;
    public final SFRobotoTextView viewAll;
    public final SFRobotoTextView viewName;
    public final View viewTopLayout;

    public ItemRootRvNewBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, RecyclerView recyclerView, View view2, Barrier barrier, View view3, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, View view4, View view5, View view6, View view7, FlashSaleView flashSaleView, TextView textView, SFRobotoTextView sFRobotoTextView, SFRobotoTextView sFRobotoTextView2, View view8) {
        super(obj, view, i10);
        this.accClParent = constraintLayout;
        this.accRvThinBanner = recyclerView;
        this.background = view2;
        this.barrier1 = barrier;
        this.colorBackground = view3;
        this.imgBg = sFBaseImageView;
        this.ivFlashImage = sFBaseImageView2;
        this.layoutBackground = view4;
        this.marginView1 = view5;
        this.marginView2 = view6;
        this.superLayout = view7;
        this.timerView = flashSaleView;
        this.tvEndsIn = textView;
        this.viewAll = sFRobotoTextView;
        this.viewName = sFRobotoTextView2;
        this.viewTopLayout = view8;
    }

    public static ItemRootRvNewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemRootRvNewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SFItemRVAdapter getAdapter() {
        return this.mAdapter;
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

    public net.one97.storefront.modal.sfcommon.View getView() {
        return this.mView;
    }

    public abstract void setAdapter(SFItemRVAdapter sFItemRVAdapter);

    public abstract void setHandler(SFItemVHWithRV sFItemVHWithRV);

    public abstract void setLayoutManager(RecyclerView.VI3TfJlk vI3TfJlk);

    public abstract void setTitle(Boolean bool);

    public abstract void setView(net.one97.storefront.modal.sfcommon.View view);

    @Deprecated
    public static ItemRootRvNewBinding bind(View view, Object obj) {
        return (ItemRootRvNewBinding) VI3TfJlk.bind(obj, view, R.layout.item_root_rv_new);
    }

    @Deprecated
    public static ItemRootRvNewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemRootRvNewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_root_rv_new, viewGroup, z10, obj);
    }

    public static ItemRootRvNewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemRootRvNewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemRootRvNewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_root_rv_new, null, false, obj);
    }
}
