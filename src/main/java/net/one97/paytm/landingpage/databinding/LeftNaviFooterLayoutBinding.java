package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.callback.CustomAction;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class LeftNaviFooterLayoutBinding extends VI3TfJlk {
    public final LinearLayout accFlyoutFooter;
    public final TextView appVersion;
    public final TextView itemText;
    public final ImageView ivFooterBottom;
    public final ImageView ivFooterMiddle;
    public final ImageView ivFooterTop;
    protected CustomAction mCustomAction;
    protected Item mItem;

    public LeftNaviFooterLayoutBinding(Object obj, View view, int i10, LinearLayout linearLayout, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, ImageView imageView3) {
        super(obj, view, i10);
        this.accFlyoutFooter = linearLayout;
        this.appVersion = textView;
        this.itemText = textView2;
        this.ivFooterBottom = imageView;
        this.ivFooterMiddle = imageView2;
        this.ivFooterTop = imageView3;
    }

    public static LeftNaviFooterLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LeftNaviFooterLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static LeftNaviFooterLayoutBinding bind(View view, Object obj) {
        return (LeftNaviFooterLayoutBinding) VI3TfJlk.bind(obj, view, GU39Hcg.left_navi_footer_layout);
    }

    @Deprecated
    public static LeftNaviFooterLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LeftNaviFooterLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.left_navi_footer_layout, viewGroup, z10, obj);
    }

    public static LeftNaviFooterLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LeftNaviFooterLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LeftNaviFooterLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.left_navi_footer_layout, null, false, obj);
    }
}
