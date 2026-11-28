package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.viewholder.SFItemVHWithRV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemSmartHeaderRootBinding extends VI3TfJlk {
    public final ConstraintLayout accClParent;
    public final RecyclerView accRvThinBanner;
    public final SFBaseImageView backgroundImage;
    public final Guideline guideLineTop;
    public final Guideline guidelineBegin;
    public final Guideline guidelineBottom;
    public final Guideline guidelineEnd;
    public final SFBaseImageView imgBg;
    protected SFItemRVAdapter mAdapter;
    protected SFItemVHWithRV mHandler;
    protected RecyclerView.VI3TfJlk mLayoutManager;
    protected Boolean mTitle;
    protected View mView;

    public ItemSmartHeaderRootBinding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, RecyclerView recyclerView, SFBaseImageView sFBaseImageView, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, SFBaseImageView sFBaseImageView2) {
        super(obj, view, i10);
        this.accClParent = constraintLayout;
        this.accRvThinBanner = recyclerView;
        this.backgroundImage = sFBaseImageView;
        this.guideLineTop = guideline;
        this.guidelineBegin = guideline2;
        this.guidelineBottom = guideline3;
        this.guidelineEnd = guideline4;
        this.imgBg = sFBaseImageView2;
    }

    public static ItemSmartHeaderRootBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemSmartHeaderRootBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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

    public View getView() {
        return this.mView;
    }

    public abstract void setAdapter(SFItemRVAdapter sFItemRVAdapter);

    public abstract void setHandler(SFItemVHWithRV sFItemVHWithRV);

    public abstract void setLayoutManager(RecyclerView.VI3TfJlk vI3TfJlk);

    public abstract void setTitle(Boolean bool);

    public abstract void setView(View view);

    @Deprecated
    public static ItemSmartHeaderRootBinding bind(android.view.View view, Object obj) {
        return (ItemSmartHeaderRootBinding) VI3TfJlk.bind(obj, view, R.layout.item_smart_header_root);
    }

    @Deprecated
    public static ItemSmartHeaderRootBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemSmartHeaderRootBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_header_root, viewGroup, z10, obj);
    }

    public static ItemSmartHeaderRootBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemSmartHeaderRootBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSmartHeaderRootBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_smart_header_root, null, false, obj);
    }
}
