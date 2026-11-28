package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.widgets.component.customviews.SFNotificationPopup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SfNotificationPopupBinding extends VI3TfJlk {
    public final Group grpLayout;
    public final Guideline guidelineBottom;
    public final Guideline guidelineEnd;
    public final Guideline guidelineStart;
    public final Guideline guidelineTop;
    public final SFBaseImageView imgDismiss;
    protected SFNotificationPopup mClickhandler;
    protected Item mItem;
    public final SFBaseImageView viewImg;
    public final TextView viewSubtitle;
    public final TextView viewTitle;

    public SfNotificationPopupBinding(Object obj, View view, int i10, Group group, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.grpLayout = group;
        this.guidelineBottom = guideline;
        this.guidelineEnd = guideline2;
        this.guidelineStart = guideline3;
        this.guidelineTop = guideline4;
        this.imgDismiss = sFBaseImageView;
        this.viewImg = sFBaseImageView2;
        this.viewSubtitle = textView;
        this.viewTitle = textView2;
    }

    public static SfNotificationPopupBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfNotificationPopupBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SFNotificationPopup getClickhandler() {
        return this.mClickhandler;
    }

    public Item getItem() {
        return this.mItem;
    }

    public abstract void setClickhandler(SFNotificationPopup sFNotificationPopup);

    public abstract void setItem(Item item);

    @Deprecated
    public static SfNotificationPopupBinding bind(View view, Object obj) {
        return (SfNotificationPopupBinding) VI3TfJlk.bind(obj, view, R.layout.sf_notification_popup);
    }

    @Deprecated
    public static SfNotificationPopupBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfNotificationPopupBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_notification_popup, viewGroup, z10, obj);
    }

    public static SfNotificationPopupBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfNotificationPopupBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfNotificationPopupBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_notification_popup, null, false, obj);
    }
}
