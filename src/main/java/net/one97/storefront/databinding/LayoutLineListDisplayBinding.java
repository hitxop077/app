package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.view.viewholder.VerticalListWidgetVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutLineListDisplayBinding extends VI3TfJlk {
    public final Gyx10a accViewAllBottomContainer;
    public final Group dataViewGroup;
    public final View dividerBottom;
    public final View dividerTop;
    public final Guideline glBottom;
    public final Guideline glEnd;
    public final Guideline glStart;
    public final Guideline glTop;
    public final Gyx10a headerViewStub;
    public final Gyx10a headerViewStubV1;
    protected CustomAction mCustomAction;
    protected VerticalListWidgetVH mHandler;
    protected net.one97.storefront.modal.sfcommon.View mView;
    public final RecyclerView popularSearchRv;
    public final ConstraintLayout rootView;
    public final ShimmerFrameLayout shimmerLayout;
    public final LinearLayout shimmerLl;

    public LayoutLineListDisplayBinding(Object obj, View view, int i10, Gyx10a gyx10a, Group group, View view2, View view3, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, Gyx10a gyx10a2, Gyx10a gyx10a3, RecyclerView recyclerView, ConstraintLayout constraintLayout, ShimmerFrameLayout shimmerFrameLayout, LinearLayout linearLayout) {
        super(obj, view, i10);
        this.accViewAllBottomContainer = gyx10a;
        this.dataViewGroup = group;
        this.dividerBottom = view2;
        this.dividerTop = view3;
        this.glBottom = guideline;
        this.glEnd = guideline2;
        this.glStart = guideline3;
        this.glTop = guideline4;
        this.headerViewStub = gyx10a2;
        this.headerViewStubV1 = gyx10a3;
        this.popularSearchRv = recyclerView;
        this.rootView = constraintLayout;
        this.shimmerLayout = shimmerFrameLayout;
        this.shimmerLl = linearLayout;
    }

    public static LayoutLineListDisplayBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutLineListDisplayBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public VerticalListWidgetVH getHandler() {
        return this.mHandler;
    }

    public net.one97.storefront.modal.sfcommon.View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(VerticalListWidgetVH verticalListWidgetVH);

    public abstract void setView(net.one97.storefront.modal.sfcommon.View view);

    @Deprecated
    public static LayoutLineListDisplayBinding bind(View view, Object obj) {
        return (LayoutLineListDisplayBinding) VI3TfJlk.bind(obj, view, R.layout.layout_line_list_display);
    }

    @Deprecated
    public static LayoutLineListDisplayBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutLineListDisplayBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_line_list_display, viewGroup, z10, obj);
    }

    public static LayoutLineListDisplayBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutLineListDisplayBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutLineListDisplayBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_line_list_display, null, false, obj);
    }
}
