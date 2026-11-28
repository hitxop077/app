package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class WidgetHeaderLayoutBinding extends VI3TfJlk {
    public final ConstraintLayout accClParent;
    public final Gyx10a animatingViews;
    public final View background;
    public final Barrier endBarrier;
    public final Guideline glEnd;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected net.one97.storefront.modal.sfcommon.View mView;
    public final View pillBg;
    public final AppCompatTextView subtitle;
    public final TextView title;
    public final AppCompatTextView viewAll;
    public final View viewLeftPadding;
    public final SFBaseImageView viewTabImage;
    public final SFBaseImageView viewTabPillImage;

    public WidgetHeaderLayoutBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, Gyx10a gyx10a, View view2, Barrier barrier, Guideline guideline, View view3, AppCompatTextView appCompatTextView, TextView textView, AppCompatTextView appCompatTextView2, View view4, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2) {
        super(obj, view, i10);
        this.accClParent = constraintLayout;
        this.animatingViews = gyx10a;
        this.background = view2;
        this.endBarrier = barrier;
        this.glEnd = guideline;
        this.pillBg = view3;
        this.subtitle = appCompatTextView;
        this.title = textView;
        this.viewAll = appCompatTextView2;
        this.viewLeftPadding = view4;
        this.viewTabImage = sFBaseImageView;
        this.viewTabPillImage = sFBaseImageView2;
    }

    public static WidgetHeaderLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static WidgetHeaderLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static WidgetHeaderLayoutBinding bind(View view, Object obj) {
        return (WidgetHeaderLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.widget_header_layout);
    }

    @Deprecated
    public static WidgetHeaderLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (WidgetHeaderLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.widget_header_layout, viewGroup, z10, obj);
    }

    public static WidgetHeaderLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static WidgetHeaderLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WidgetHeaderLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.widget_header_layout, null, false, obj);
    }
}
