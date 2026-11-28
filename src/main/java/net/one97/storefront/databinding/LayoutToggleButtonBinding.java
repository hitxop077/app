package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutToggleButtonBinding extends VI3TfJlk {
    public final RelativeLayout accLlParent;
    public final LinearLayout accRoot;
    public final Switch darkSwitch;
    public final SFBaseImageView iconIv;
    protected CustomAction mCustomAction;
    protected Item mItem;
    public final View separatorBottom;
    public final View separatorTop;
    public final SFRobotoTextView tvTitle;

    public LayoutToggleButtonBinding(Object obj, View view, int i10, RelativeLayout relativeLayout, LinearLayout linearLayout, Switch r10, SFBaseImageView sFBaseImageView, View view2, View view3, SFRobotoTextView sFRobotoTextView) {
        super(obj, view, i10);
        this.accLlParent = relativeLayout;
        this.accRoot = linearLayout;
        this.darkSwitch = r10;
        this.iconIv = sFBaseImageView;
        this.separatorBottom = view2;
        this.separatorTop = view3;
        this.tvTitle = sFRobotoTextView;
    }

    public static LayoutToggleButtonBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutToggleButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public Item getItem() {
        return this.mItem;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setItem(Item item);

    @Deprecated
    public static LayoutToggleButtonBinding bind(View view, Object obj) {
        return (LayoutToggleButtonBinding) VI3TfJlk.bind(obj, view, R.layout.layout_toggle_button);
    }

    @Deprecated
    public static LayoutToggleButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutToggleButtonBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_toggle_button, viewGroup, z10, obj);
    }

    public static LayoutToggleButtonBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutToggleButtonBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutToggleButtonBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_toggle_button, null, false, obj);
    }
}
