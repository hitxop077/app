package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ItemBorderCardRootRvV1Binding extends VI3TfJlk {
    public final ConstraintLayout accClParent;
    public final RecyclerView accRvThinBanner;
    public final LinearLayout accTextRightContainer;
    public final Gyx10a customSeekbarStub;
    public final Gyx10a footer2ViewStub;
    public final TextView footerTv;
    public final Gyx10a footerViewStubCompose;
    public final Gyx10a footerViewStubRv;
    public final Guideline glBottom;
    public final Guideline glEnd;
    public final Guideline glStart;
    public final Guideline glTop;
    public final Group group;
    public final Gyx10a headerViewStub;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected View mView;
    public final SFBaseImageView rightIcon;
    public final TextView rightTextView;
    public final android.view.View shimmerImageview;
    public final ShimmerFrameLayout shimmerParent;
    public final TextView subtitle;
    public final android.view.View view;
    public final SFRobotoTextView viewName;
    public final SFBaseImageView viewTabImage;

    public ItemBorderCardRootRvV1Binding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, RecyclerView recyclerView, LinearLayout linearLayout, Gyx10a gyx10a, Gyx10a gyx10a2, TextView textView, Gyx10a gyx10a3, Gyx10a gyx10a4, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, Group group, Gyx10a gyx10a5, SFBaseImageView sFBaseImageView, TextView textView2, android.view.View view2, ShimmerFrameLayout shimmerFrameLayout, TextView textView3, android.view.View view3, SFRobotoTextView sFRobotoTextView, SFBaseImageView sFBaseImageView2) {
        super(obj, view, i10);
        this.accClParent = constraintLayout;
        this.accRvThinBanner = recyclerView;
        this.accTextRightContainer = linearLayout;
        this.customSeekbarStub = gyx10a;
        this.footer2ViewStub = gyx10a2;
        this.footerTv = textView;
        this.footerViewStubCompose = gyx10a3;
        this.footerViewStubRv = gyx10a4;
        this.glBottom = guideline;
        this.glEnd = guideline2;
        this.glStart = guideline3;
        this.glTop = guideline4;
        this.group = group;
        this.headerViewStub = gyx10a5;
        this.rightIcon = sFBaseImageView;
        this.rightTextView = textView2;
        this.shimmerImageview = view2;
        this.shimmerParent = shimmerFrameLayout;
        this.subtitle = textView3;
        this.view = view3;
        this.viewName = sFRobotoTextView;
        this.viewTabImage = sFBaseImageView2;
    }

    public static ItemBorderCardRootRvV1Binding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemBorderCardRootRvV1Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemBorderCardRootRvV1Binding bind(android.view.View view, Object obj) {
        return (ItemBorderCardRootRvV1Binding) VI3TfJlk.bind(obj, view, R.layout.item_border_card_root_rv_v1);
    }

    @Deprecated
    public static ItemBorderCardRootRvV1Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemBorderCardRootRvV1Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_border_card_root_rv_v1, viewGroup, z10, obj);
    }

    public static ItemBorderCardRootRvV1Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemBorderCardRootRvV1Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemBorderCardRootRvV1Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.item_border_card_root_rv_v1, null, false, obj);
    }
}
