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
/* JADX INFO: loaded from: classes5.dex */
public abstract class ItemRvWithHeaderFooterBinding extends VI3TfJlk {
    public final View StartMarginView;
    public final ConstraintLayout accClParent;
    public final RecyclerView accRvThinBanner;
    public final Guideline glBottom;
    public final Guideline glEnd;
    public final Guideline glStart;
    public final Guideline glTop;
    public final SFRobotoTextView headerTitle;
    public final SFBaseImageView icon;
    public final View iconEndView;
    public final SFBaseImageView iconStart;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected net.one97.storefront.modal.sfcommon.View mView;
    public final View overlay;
    public final TextView title;
    public final View view;
    public final View view2;
    public final SFBaseImageView viewBg;
    public final Gyx10a viewstubFooter;

    public ItemRvWithHeaderFooterBinding(Object obj, View view, int i10, View view2, ConstraintLayout constraintLayout, RecyclerView recyclerView, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, SFRobotoTextView sFRobotoTextView, SFBaseImageView sFBaseImageView, View view3, SFBaseImageView sFBaseImageView2, View view4, TextView textView, View view5, View view6, SFBaseImageView sFBaseImageView3, Gyx10a gyx10a) {
        super(obj, view, i10);
        this.StartMarginView = view2;
        this.accClParent = constraintLayout;
        this.accRvThinBanner = recyclerView;
        this.glBottom = guideline;
        this.glEnd = guideline2;
        this.glStart = guideline3;
        this.glTop = guideline4;
        this.headerTitle = sFRobotoTextView;
        this.icon = sFBaseImageView;
        this.iconEndView = view3;
        this.iconStart = sFBaseImageView2;
        this.overlay = view4;
        this.title = textView;
        this.view = view5;
        this.view2 = view6;
        this.viewBg = sFBaseImageView3;
        this.viewstubFooter = gyx10a;
    }

    public static ItemRvWithHeaderFooterBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemRvWithHeaderFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemRvWithHeaderFooterBinding bind(View view, Object obj) {
        return (ItemRvWithHeaderFooterBinding) VI3TfJlk.bind(obj, view, R.layout.item_rv_with_header_footer);
    }

    @Deprecated
    public static ItemRvWithHeaderFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemRvWithHeaderFooterBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_rv_with_header_footer, viewGroup, z10, obj);
    }

    public static ItemRvWithHeaderFooterBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemRvWithHeaderFooterBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemRvWithHeaderFooterBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_rv_with_header_footer, null, false, obj);
    }
}
