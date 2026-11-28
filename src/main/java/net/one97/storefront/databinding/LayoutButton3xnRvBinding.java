package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.legacy.widget.Space;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutButton3xnRvBinding extends VI3TfJlk {
    public final ConstraintLayout accClRoot;
    public final RecyclerView accRvThinBanner;
    public final Guideline glEnd;
    public final Guideline glStart;
    public final LinearLayout headerContainer;
    protected View mView;
    public final SFRobotoTextView title;
    public final Space verticalSpaceBetweenTitleAndRv;

    public LayoutButton3xnRvBinding(Object obj, android.view.View view, int i10, ConstraintLayout constraintLayout, RecyclerView recyclerView, Guideline guideline, Guideline guideline2, LinearLayout linearLayout, SFRobotoTextView sFRobotoTextView, Space space) {
        super(obj, view, i10);
        this.accClRoot = constraintLayout;
        this.accRvThinBanner = recyclerView;
        this.glEnd = guideline;
        this.glStart = guideline2;
        this.headerContainer = linearLayout;
        this.title = sFRobotoTextView;
        this.verticalSpaceBetweenTitleAndRv = space;
    }

    public static LayoutButton3xnRvBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutButton3xnRvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setView(View view);

    @Deprecated
    public static LayoutButton3xnRvBinding bind(android.view.View view, Object obj) {
        return (LayoutButton3xnRvBinding) VI3TfJlk.bind(obj, view, R.layout.layout_button_3xn_rv);
    }

    @Deprecated
    public static LayoutButton3xnRvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutButton3xnRvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_button_3xn_rv, viewGroup, z10, obj);
    }

    public static LayoutButton3xnRvBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutButton3xnRvBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutButton3xnRvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_button_3xn_rv, null, false, obj);
    }
}
