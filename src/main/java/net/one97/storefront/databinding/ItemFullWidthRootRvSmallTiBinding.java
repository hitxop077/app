package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ItemFullWidthRootRvSmallTiBinding extends VI3TfJlk {
    public final ConstraintLayout accClRoot;
    public final RecyclerView accRvThinBanner;
    public final View dividerBottom;
    public final View dividerTop;
    public final Guideline glBottom;
    public final Guideline glEnd;
    public final Guideline glStart;
    public final Guideline glTop;
    public final Gyx10a headerViewStubV1;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected net.one97.storefront.modal.sfcommon.View mView;
    public final TextView subTitle;
    public final View subtitleItemSpacing;
    public final SFRobotoTextView viewName;
    public final SFBaseImageView viewTabImage;

    public ItemFullWidthRootRvSmallTiBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, RecyclerView recyclerView, View view2, View view3, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, Gyx10a gyx10a, TextView textView, View view4, SFRobotoTextView sFRobotoTextView, SFBaseImageView sFBaseImageView) {
        super(obj, view, i10);
        this.accClRoot = constraintLayout;
        this.accRvThinBanner = recyclerView;
        this.dividerBottom = view2;
        this.dividerTop = view3;
        this.glBottom = guideline;
        this.glEnd = guideline2;
        this.glStart = guideline3;
        this.glTop = guideline4;
        this.headerViewStubV1 = gyx10a;
        this.subTitle = textView;
        this.subtitleItemSpacing = view4;
        this.viewName = sFRobotoTextView;
        this.viewTabImage = sFBaseImageView;
    }

    public static ItemFullWidthRootRvSmallTiBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemFullWidthRootRvSmallTiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public net.one97.storefront.modal.sfcommon.View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setView(net.one97.storefront.modal.sfcommon.View view);

    @Deprecated
    public static ItemFullWidthRootRvSmallTiBinding bind(View view, Object obj) {
        return (ItemFullWidthRootRvSmallTiBinding) VI3TfJlk.bind(obj, view, R.layout.item_full_width_root_rv_small_ti);
    }

    @Deprecated
    public static ItemFullWidthRootRvSmallTiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemFullWidthRootRvSmallTiBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_full_width_root_rv_small_ti, viewGroup, z10, obj);
    }

    public static ItemFullWidthRootRvSmallTiBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemFullWidthRootRvSmallTiBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemFullWidthRootRvSmallTiBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_full_width_root_rv_small_ti, null, false, obj);
    }
}
