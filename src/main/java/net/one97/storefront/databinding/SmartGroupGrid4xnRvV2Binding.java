package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SmartGroupGrid4xnRvV2Binding extends VI3TfJlk {
    public final Gyx10a accExpandGroup;
    public final ShimmerFrameLayout accHeaderShimmer;
    public final ConstraintLayout accLlParent;
    public final LinearLayout accTextRightContainer;
    public final ConstraintLayout clColorSupport;
    public final Guideline glBottom;
    public final Guideline glEnd;
    public final Guideline glStart;
    public final Guideline glTop;
    public final Gyx10a inputCta;
    public final Barrier itemBarrier;
    public final TextView leftLabelOne;
    public final TextView leftLabelTwo;
    public final LinearLayout llChildOne;
    public final LinearLayout llChildTwo;
    public final LinearLayout llTitle;
    protected CustomAction mCustomAction;
    protected SmartGroupGrid4XNVH mHandler;
    protected View mView;
    public final TextView quickMoney;
    public final SFBaseImageView recentImage;
    public final android.view.View textShimmer2;
    public final TextView tvLeftTabV2;
    public final TextView tvTabV2;
    public final TextView tvrecent;
    public final SFBaseImageView viewSwitcherImage;
    public final ViewSwitcher viewSwitcherLeft;
    public final SFBaseImageView viewTabImage;

    public SmartGroupGrid4xnRvV2Binding(Object obj, android.view.View view, int i10, Gyx10a gyx10a, ShimmerFrameLayout shimmerFrameLayout, ConstraintLayout constraintLayout, LinearLayout linearLayout, ConstraintLayout constraintLayout2, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, Gyx10a gyx10a2, Barrier barrier, TextView textView, TextView textView2, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, TextView textView3, SFBaseImageView sFBaseImageView, android.view.View view2, TextView textView4, TextView textView5, TextView textView6, SFBaseImageView sFBaseImageView2, ViewSwitcher viewSwitcher, SFBaseImageView sFBaseImageView3) {
        super(obj, view, i10);
        this.accExpandGroup = gyx10a;
        this.accHeaderShimmer = shimmerFrameLayout;
        this.accLlParent = constraintLayout;
        this.accTextRightContainer = linearLayout;
        this.clColorSupport = constraintLayout2;
        this.glBottom = guideline;
        this.glEnd = guideline2;
        this.glStart = guideline3;
        this.glTop = guideline4;
        this.inputCta = gyx10a2;
        this.itemBarrier = barrier;
        this.leftLabelOne = textView;
        this.leftLabelTwo = textView2;
        this.llChildOne = linearLayout2;
        this.llChildTwo = linearLayout3;
        this.llTitle = linearLayout4;
        this.quickMoney = textView3;
        this.recentImage = sFBaseImageView;
        this.textShimmer2 = view2;
        this.tvLeftTabV2 = textView4;
        this.tvTabV2 = textView5;
        this.tvrecent = textView6;
        this.viewSwitcherImage = sFBaseImageView2;
        this.viewSwitcherLeft = viewSwitcher;
        this.viewTabImage = sFBaseImageView3;
    }

    public static SmartGroupGrid4xnRvV2Binding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SmartGroupGrid4xnRvV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public SmartGroupGrid4XNVH getHandler() {
        return this.mHandler;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(SmartGroupGrid4XNVH smartGroupGrid4XNVH);

    public abstract void setView(View view);

    @Deprecated
    public static SmartGroupGrid4xnRvV2Binding bind(android.view.View view, Object obj) {
        return (SmartGroupGrid4xnRvV2Binding) VI3TfJlk.bind(obj, view, R.layout.smart_group_grid_4xn_rv_v2);
    }

    @Deprecated
    public static SmartGroupGrid4xnRvV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SmartGroupGrid4xnRvV2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.smart_group_grid_4xn_rv_v2, viewGroup, z10, obj);
    }

    public static SmartGroupGrid4xnRvV2Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SmartGroupGrid4xnRvV2Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SmartGroupGrid4xnRvV2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.smart_group_grid_4xn_rv_v2, null, false, obj);
    }
}
