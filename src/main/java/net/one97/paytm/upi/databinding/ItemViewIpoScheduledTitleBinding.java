package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemViewIpoScheduledTitleBinding extends androidx.databinding.VI3TfJlk {
    protected Qo.RFQ3AA8 mCallback;
    protected So.N1vNRFSd mUiData;
    public final TextView tvTitle;

    public ItemViewIpoScheduledTitleBinding(Object obj, View view, int i10, TextView textView) {
        super(obj, view, i10);
        this.tvTitle = textView;
    }

    public static ItemViewIpoScheduledTitleBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemViewIpoScheduledTitleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Qo.RFQ3AA8 getCallback() {
        return this.mCallback;
    }

    public So.N1vNRFSd getUiData() {
        return this.mUiData;
    }

    public abstract void setCallback(Qo.RFQ3AA8 rfq3aa8);

    public abstract void setUiData(So.N1vNRFSd n1vNRFSd);

    @Deprecated
    public static ItemViewIpoScheduledTitleBinding bind(View view, Object obj) {
        return (ItemViewIpoScheduledTitleBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.item_view_ipo_scheduled_title);
    }

    @Deprecated
    public static ItemViewIpoScheduledTitleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemViewIpoScheduledTitleBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_ipo_scheduled_title, viewGroup, z10, obj);
    }

    public static ItemViewIpoScheduledTitleBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemViewIpoScheduledTitleBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemViewIpoScheduledTitleBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_ipo_scheduled_title, null, false, obj);
    }
}
