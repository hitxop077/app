package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class SmartGroupGrid4xnRvBinding extends VI3TfJlk {
    public final Gyx10a accExpandGroup;
    public final ShimmerFrameLayout accFooterShimmer;
    public final RecyclerView accFooterViewChipRV;
    public final ConstraintLayout accLlParent;
    public final LinearLayout accTextRightContainer;
    public final Gyx10a accViewAllBottomContainer;
    public final Gyx10a configShimmerStub;
    public final Gyx10a footer2ViewStub;
    public final Gyx10a footerViewStub;
    public final Guideline glBottom;
    public final Guideline glEnd;
    public final Guideline glStart;
    public final Guideline glTop;
    protected SmartGroupGrid4XNVH mHandler;
    protected View mView;
    public final TextView quickMoney;
    public final SFBaseImageView rightIcon;
    public final TextView rightTextView;
    public final android.view.View textShimmer1;
    public final SFBaseImageView viewTabImage;

    public SmartGroupGrid4xnRvBinding(Object obj, android.view.View view, int i10, Gyx10a gyx10a, ShimmerFrameLayout shimmerFrameLayout, RecyclerView recyclerView, ConstraintLayout constraintLayout, LinearLayout linearLayout, Gyx10a gyx10a2, Gyx10a gyx10a3, Gyx10a gyx10a4, Gyx10a gyx10a5, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, TextView textView, SFBaseImageView sFBaseImageView, TextView textView2, android.view.View view2, SFBaseImageView sFBaseImageView2) {
        super(obj, view, i10);
        this.accExpandGroup = gyx10a;
        this.accFooterShimmer = shimmerFrameLayout;
        this.accFooterViewChipRV = recyclerView;
        this.accLlParent = constraintLayout;
        this.accTextRightContainer = linearLayout;
        this.accViewAllBottomContainer = gyx10a2;
        this.configShimmerStub = gyx10a3;
        this.footer2ViewStub = gyx10a4;
        this.footerViewStub = gyx10a5;
        this.glBottom = guideline;
        this.glEnd = guideline2;
        this.glStart = guideline3;
        this.glTop = guideline4;
        this.quickMoney = textView;
        this.rightIcon = sFBaseImageView;
        this.rightTextView = textView2;
        this.textShimmer1 = view2;
        this.viewTabImage = sFBaseImageView2;
    }

    public static SmartGroupGrid4xnRvBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SmartGroupGrid4xnRvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SmartGroupGrid4XNVH getHandler() {
        return this.mHandler;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setHandler(SmartGroupGrid4XNVH smartGroupGrid4XNVH);

    public abstract void setView(View view);

    @Deprecated
    public static SmartGroupGrid4xnRvBinding bind(android.view.View view, Object obj) {
        return (SmartGroupGrid4xnRvBinding) VI3TfJlk.bind(obj, view, R.layout.smart_group_grid_4xn_rv);
    }

    @Deprecated
    public static SmartGroupGrid4xnRvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SmartGroupGrid4xnRvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.smart_group_grid_4xn_rv, viewGroup, z10, obj);
    }

    public static SmartGroupGrid4xnRvBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SmartGroupGrid4xnRvBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SmartGroupGrid4xnRvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.smart_group_grid_4xn_rv, null, false, obj);
    }
}
