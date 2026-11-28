package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class CommonAnimationLayoutBinding extends VI3TfJlk {
    public final LinearLayout commonHeaderAnimationLayout;
    public final TextView leftLabelOne;
    public final TextView leftLabelTwo;
    public final LinearLayout llChildOne;
    public final LinearLayout llChildTwo;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected View mView;
    public final SFBaseImageView viewSwitcherImage;
    public final ViewSwitcher viewSwitcherLeft;

    public CommonAnimationLayoutBinding(Object obj, android.view.View view, int i10, LinearLayout linearLayout, TextView textView, TextView textView2, LinearLayout linearLayout2, LinearLayout linearLayout3, SFBaseImageView sFBaseImageView, ViewSwitcher viewSwitcher) {
        super(obj, view, i10);
        this.commonHeaderAnimationLayout = linearLayout;
        this.leftLabelOne = textView;
        this.leftLabelTwo = textView2;
        this.llChildOne = linearLayout2;
        this.llChildTwo = linearLayout3;
        this.viewSwitcherImage = sFBaseImageView;
        this.viewSwitcherLeft = viewSwitcher;
    }

    public static CommonAnimationLayoutBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static CommonAnimationLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setView(View view);

    @Deprecated
    public static CommonAnimationLayoutBinding bind(android.view.View view, Object obj) {
        return (CommonAnimationLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.common_animation_layout);
    }

    @Deprecated
    public static CommonAnimationLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (CommonAnimationLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.common_animation_layout, viewGroup, z10, obj);
    }

    public static CommonAnimationLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static CommonAnimationLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (CommonAnimationLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.common_animation_layout, null, false, obj);
    }
}
