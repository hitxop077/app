package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.MultiLineCorouselWidgetVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutMultilineCarouselRvBinding extends VI3TfJlk {
    public final ConstraintLayout accMultilineListParent;
    public final RecyclerView accRvMultilineList;
    public final Guideline glBottom;
    public final Guideline glEnd;
    public final Guideline glStart;
    public final Guideline glTop;
    public final Group group;
    public final Gyx10a headerViewStub;
    public final Gyx10a headerViewStubV1;
    protected CustomAction mCustomAction;
    protected MultiLineCorouselWidgetVH mHandler;
    protected View mView;
    public final TextView subtitle;
    public final SFRobotoTextView viewName;

    public LayoutMultilineCarouselRvBinding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, RecyclerView recyclerView, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, Group group, Gyx10a gyx10a, Gyx10a gyx10a2, TextView textView, SFRobotoTextView sFRobotoTextView) {
        super(obj, view, i10);
        this.accMultilineListParent = constraintLayout;
        this.accRvMultilineList = recyclerView;
        this.glBottom = guideline;
        this.glEnd = guideline2;
        this.glStart = guideline3;
        this.glTop = guideline4;
        this.group = group;
        this.headerViewStub = gyx10a;
        this.headerViewStubV1 = gyx10a2;
        this.subtitle = textView;
        this.viewName = sFRobotoTextView;
    }

    public static LayoutMultilineCarouselRvBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutMultilineCarouselRvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public MultiLineCorouselWidgetVH getHandler() {
        return this.mHandler;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(MultiLineCorouselWidgetVH multiLineCorouselWidgetVH);

    public abstract void setView(View view);

    @Deprecated
    public static LayoutMultilineCarouselRvBinding bind(android.view.View view, Object obj) {
        return (LayoutMultilineCarouselRvBinding) VI3TfJlk.bind(obj, view, R.layout.layout_multiline_carousel_rv);
    }

    @Deprecated
    public static LayoutMultilineCarouselRvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutMultilineCarouselRvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_multiline_carousel_rv, viewGroup, z10, obj);
    }

    public static LayoutMultilineCarouselRvBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutMultilineCarouselRvBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutMultilineCarouselRvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_multiline_carousel_rv, null, false, obj);
    }
}
