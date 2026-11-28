package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SmartStatus4xnVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytParentSmartStatus4xnBinding extends VI3TfJlk {
    public final SFBaseImageView closeImage;
    public final Gyx10a congratsViewStub;
    public final SFBaseImageView itemIconUrl;
    public final TextView levelUpDescriptionSubtitle;
    public final TextView levelUpDescriptionTitle;
    public final ConstraintLayout levelUpDescriptionView;
    public final TextView levelUpItemCta;
    public final ConstraintLayout levelUpRoot;
    public final RecyclerView levelUpRv;
    public final TextView levelUpTitle;
    public final SFBaseImageView levelUpTitleImage;
    protected SmartStatus4xnVH mHandler;
    protected Boolean mIsCompleted;
    protected Item mItem;
    protected View mMainView;
    protected View mSubview;
    public final android.view.View pointerTriangle;
    public final android.view.View shimmer;
    public final ShimmerFrameLayout shimmerLayout;
    public final Guideline topGuidelineSs;

    public LytParentSmartStatus4xnBinding(Object obj, android.view.View view, int i10, SFBaseImageView sFBaseImageView, Gyx10a gyx10a, SFBaseImageView sFBaseImageView2, TextView textView, TextView textView2, ConstraintLayout constraintLayout, TextView textView3, ConstraintLayout constraintLayout2, RecyclerView recyclerView, TextView textView4, SFBaseImageView sFBaseImageView3, android.view.View view2, android.view.View view3, ShimmerFrameLayout shimmerFrameLayout, Guideline guideline) {
        super(obj, view, i10);
        this.closeImage = sFBaseImageView;
        this.congratsViewStub = gyx10a;
        this.itemIconUrl = sFBaseImageView2;
        this.levelUpDescriptionSubtitle = textView;
        this.levelUpDescriptionTitle = textView2;
        this.levelUpDescriptionView = constraintLayout;
        this.levelUpItemCta = textView3;
        this.levelUpRoot = constraintLayout2;
        this.levelUpRv = recyclerView;
        this.levelUpTitle = textView4;
        this.levelUpTitleImage = sFBaseImageView3;
        this.pointerTriangle = view2;
        this.shimmer = view3;
        this.shimmerLayout = shimmerFrameLayout;
        this.topGuidelineSs = guideline;
    }

    public static LytParentSmartStatus4xnBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytParentSmartStatus4xnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SmartStatus4xnVH getHandler() {
        return this.mHandler;
    }

    public Boolean getIsCompleted() {
        return this.mIsCompleted;
    }

    public Item getItem() {
        return this.mItem;
    }

    public View getMainView() {
        return this.mMainView;
    }

    public View getSubview() {
        return this.mSubview;
    }

    public abstract void setHandler(SmartStatus4xnVH smartStatus4xnVH);

    public abstract void setIsCompleted(Boolean bool);

    public abstract void setItem(Item item);

    public abstract void setMainView(View view);

    public abstract void setSubview(View view);

    @Deprecated
    public static LytParentSmartStatus4xnBinding bind(android.view.View view, Object obj) {
        return (LytParentSmartStatus4xnBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_parent_smart_status_4xn);
    }

    @Deprecated
    public static LytParentSmartStatus4xnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytParentSmartStatus4xnBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_parent_smart_status_4xn, viewGroup, z10, obj);
    }

    public static LytParentSmartStatus4xnBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytParentSmartStatus4xnBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytParentSmartStatus4xnBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_parent_smart_status_4xn, null, false, obj);
    }
}
