package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.HomePortraitVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutWidgetWithBorderBinding extends VI3TfJlk {
    public final ConstraintLayout accLlParent;
    public final RecyclerView accRv;
    public final Guideline glBottom;
    public final Guideline glEnd;
    public final Guideline glStart;
    public final Guideline glTop;
    public final Gyx10a headerViewStub;
    public final Gyx10a headerViewStubV1;
    protected CustomAction mCustomAction;
    protected HomePortraitVH mHandler;
    protected View mView;

    public LayoutWidgetWithBorderBinding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, RecyclerView recyclerView, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, Gyx10a gyx10a, Gyx10a gyx10a2) {
        super(obj, view, i10);
        this.accLlParent = constraintLayout;
        this.accRv = recyclerView;
        this.glBottom = guideline;
        this.glEnd = guideline2;
        this.glStart = guideline3;
        this.glTop = guideline4;
        this.headerViewStub = gyx10a;
        this.headerViewStubV1 = gyx10a2;
    }

    public static LayoutWidgetWithBorderBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutWidgetWithBorderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public HomePortraitVH getHandler() {
        return this.mHandler;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(HomePortraitVH homePortraitVH);

    public abstract void setView(View view);

    @Deprecated
    public static LayoutWidgetWithBorderBinding bind(android.view.View view, Object obj) {
        return (LayoutWidgetWithBorderBinding) VI3TfJlk.bind(obj, view, R.layout.layout_widget_with_border);
    }

    @Deprecated
    public static LayoutWidgetWithBorderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutWidgetWithBorderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_widget_with_border, viewGroup, z10, obj);
    }

    public static LayoutWidgetWithBorderBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutWidgetWithBorderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutWidgetWithBorderBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_widget_with_border, null, false, obj);
    }
}
