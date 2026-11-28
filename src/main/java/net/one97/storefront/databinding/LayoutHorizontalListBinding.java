package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.FlashSaleCarouselWidgetVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutHorizontalListBinding extends VI3TfJlk {
    public final ConstraintLayout accFscClParent;
    public final RecyclerView accFscRvThinBanner;
    public final Barrier barrier1;
    public final Guideline glEnd;
    public final Guideline glStart;
    public final Gyx10a headerViewStub;
    public final SFBaseImageView ivFlashImage;
    protected CustomAction mCustomAction;
    protected FlashSaleCarouselWidgetVH mHandler;
    protected View mView;
    public final TextView viewAll;
    public final SFRobotoTextView viewName;
    public final android.view.View viewTopLayout;

    public LayoutHorizontalListBinding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, RecyclerView recyclerView, Barrier barrier, Guideline guideline, Guideline guideline2, Gyx10a gyx10a, SFBaseImageView sFBaseImageView, TextView textView, SFRobotoTextView sFRobotoTextView, android.view.View view2) {
        super(obj, view, i10);
        this.accFscClParent = constraintLayout;
        this.accFscRvThinBanner = recyclerView;
        this.barrier1 = barrier;
        this.glEnd = guideline;
        this.glStart = guideline2;
        this.headerViewStub = gyx10a;
        this.ivFlashImage = sFBaseImageView;
        this.viewAll = textView;
        this.viewName = sFRobotoTextView;
        this.viewTopLayout = view2;
    }

    public static LayoutHorizontalListBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutHorizontalListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public FlashSaleCarouselWidgetVH getHandler() {
        return this.mHandler;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(FlashSaleCarouselWidgetVH flashSaleCarouselWidgetVH);

    public abstract void setView(View view);

    @Deprecated
    public static LayoutHorizontalListBinding bind(android.view.View view, Object obj) {
        return (LayoutHorizontalListBinding) VI3TfJlk.bind(obj, view, R.layout.layout_horizontal_list);
    }

    @Deprecated
    public static LayoutHorizontalListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutHorizontalListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_horizontal_list, viewGroup, z10, obj);
    }

    public static LayoutHorizontalListBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutHorizontalListBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutHorizontalListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_horizontal_list, null, false, obj);
    }
}
