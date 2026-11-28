package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.widgets.component.tooltip.CustomTooltipRecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class TooltipPopupWindowBinding extends VI3TfJlk {
    public final SFBaseImageView bottomArrow;
    public final ConstraintLayout content;
    public final TextView ctaTv;
    public final TextView next;
    public final SFBaseImageView nextArrow;
    public final FrameLayout parent;
    public final SFBaseImageView prevArrow;
    public final TextView skip;
    public final CustomTooltipRecyclerView tooltipRv;
    public final SFBaseImageView topArrow;
    public final TextView walkthroughCount;

    public TooltipPopupWindowBinding(Object obj, View view, int i10, SFBaseImageView sFBaseImageView, ConstraintLayout constraintLayout, TextView textView, TextView textView2, SFBaseImageView sFBaseImageView2, FrameLayout frameLayout, SFBaseImageView sFBaseImageView3, TextView textView3, CustomTooltipRecyclerView customTooltipRecyclerView, SFBaseImageView sFBaseImageView4, TextView textView4) {
        super(obj, view, i10);
        this.bottomArrow = sFBaseImageView;
        this.content = constraintLayout;
        this.ctaTv = textView;
        this.next = textView2;
        this.nextArrow = sFBaseImageView2;
        this.parent = frameLayout;
        this.prevArrow = sFBaseImageView3;
        this.skip = textView3;
        this.tooltipRv = customTooltipRecyclerView;
        this.topArrow = sFBaseImageView4;
        this.walkthroughCount = textView4;
    }

    public static TooltipPopupWindowBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static TooltipPopupWindowBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static TooltipPopupWindowBinding bind(View view, Object obj) {
        return (TooltipPopupWindowBinding) VI3TfJlk.bind(obj, view, R.layout.tooltip_popup_window);
    }

    @Deprecated
    public static TooltipPopupWindowBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (TooltipPopupWindowBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.tooltip_popup_window, viewGroup, z10, obj);
    }

    public static TooltipPopupWindowBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static TooltipPopupWindowBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (TooltipPopupWindowBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.tooltip_popup_window, null, false, obj);
    }
}
