package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemViewIpoNotificationBinding extends androidx.databinding.VI3TfJlk {
    public final MaterialCardView cvRoot;
    public final ImageView ivClose;
    protected Qo.RFQ3AA8 mCallback;
    protected So.LNd998w mUiData;
    public final TextView tvNotificationDetail;
    public final TextView tvNotificationTitle;

    public ItemViewIpoNotificationBinding(Object obj, View view, int i10, MaterialCardView materialCardView, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.cvRoot = materialCardView;
        this.ivClose = imageView;
        this.tvNotificationDetail = textView;
        this.tvNotificationTitle = textView2;
    }

    public static ItemViewIpoNotificationBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemViewIpoNotificationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Qo.RFQ3AA8 getCallback() {
        return this.mCallback;
    }

    public So.LNd998w getUiData() {
        return this.mUiData;
    }

    public abstract void setCallback(Qo.RFQ3AA8 rfq3aa8);

    public abstract void setUiData(So.LNd998w lNd998w);

    @Deprecated
    public static ItemViewIpoNotificationBinding bind(View view, Object obj) {
        return (ItemViewIpoNotificationBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.item_view_ipo_notification);
    }

    @Deprecated
    public static ItemViewIpoNotificationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemViewIpoNotificationBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_ipo_notification, viewGroup, z10, obj);
    }

    public static ItemViewIpoNotificationBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemViewIpoNotificationBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemViewIpoNotificationBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_ipo_notification, null, false, obj);
    }
}
