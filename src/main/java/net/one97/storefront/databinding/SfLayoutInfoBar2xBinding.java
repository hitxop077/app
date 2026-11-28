package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import android.widget.ViewSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SfLayoutInfoBar2xBinding extends VI3TfJlk {
    public final LinearLayout accLlParent;
    public final View divider;
    public final SFBaseImageView flipChevronTwo;
    public final SFBaseImageView flipIconTwo;
    public final TextView flipLabelTwo;
    public final ConstraintLayout flipLlChildTwo;
    public final ViewSwitcher flipTwo;
    public final SFBaseImageView icon;
    public final SFBaseImageView iconTwo;
    public final SFBaseImageView iconTwoRight;
    public final TextView label;
    public final TextView labelTwo;
    public final LinearLayout llChildOne;
    public final LinearLayout llChildTwo;
    public final LinearLayout llRoot;
    protected CustomAction mCustomAction;
    public final ViewFlipper viewFlipperLeft;

    public SfLayoutInfoBar2xBinding(Object obj, View view, int i10, LinearLayout linearLayout, View view2, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, TextView textView, ConstraintLayout constraintLayout, ViewSwitcher viewSwitcher, SFBaseImageView sFBaseImageView3, SFBaseImageView sFBaseImageView4, SFBaseImageView sFBaseImageView5, TextView textView2, TextView textView3, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, ViewFlipper viewFlipper) {
        super(obj, view, i10);
        this.accLlParent = linearLayout;
        this.divider = view2;
        this.flipChevronTwo = sFBaseImageView;
        this.flipIconTwo = sFBaseImageView2;
        this.flipLabelTwo = textView;
        this.flipLlChildTwo = constraintLayout;
        this.flipTwo = viewSwitcher;
        this.icon = sFBaseImageView3;
        this.iconTwo = sFBaseImageView4;
        this.iconTwoRight = sFBaseImageView5;
        this.label = textView2;
        this.labelTwo = textView3;
        this.llChildOne = linearLayout2;
        this.llChildTwo = linearLayout3;
        this.llRoot = linearLayout4;
        this.viewFlipperLeft = viewFlipper;
    }

    public static SfLayoutInfoBar2xBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfLayoutInfoBar2xBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public abstract void setCustomAction(CustomAction customAction);

    @Deprecated
    public static SfLayoutInfoBar2xBinding bind(View view, Object obj) {
        return (SfLayoutInfoBar2xBinding) VI3TfJlk.bind(obj, view, R.layout.sf_layout_info_bar_2x);
    }

    @Deprecated
    public static SfLayoutInfoBar2xBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfLayoutInfoBar2xBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_layout_info_bar_2x, viewGroup, z10, obj);
    }

    public static SfLayoutInfoBar2xBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfLayoutInfoBar2xBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfLayoutInfoBar2xBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_layout_info_bar_2x, null, false, obj);
    }
}
