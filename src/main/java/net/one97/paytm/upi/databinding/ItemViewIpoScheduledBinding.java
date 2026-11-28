package net.one97.paytm.upi.databinding;

import Io.MandateItem;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.card.MaterialCardView;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemViewIpoScheduledBinding extends androidx.databinding.VI3TfJlk {
    public final MaterialCardView cvRoot;
    public final Guideline glHorizontal;
    public final Guideline glvertical;
    public final Guideline glverticalRight;
    public final TextView initialsTv;
    protected Qo.RFQ3AA8 mCallback;
    protected MandateItem mUiData;
    public final UpiCircularImageView receiverIv;
    public final TextView tvAmount;
    public final TextView tvStatus;
    public final TextView tvUsername;
    public final TextView tvValidity;
    public final TextView tvViewDetail;
    public final TextView tvVpa;

    public ItemViewIpoScheduledBinding(Object obj, View view, int i10, MaterialCardView materialCardView, Guideline guideline, Guideline guideline2, Guideline guideline3, TextView textView, UpiCircularImageView upiCircularImageView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        super(obj, view, i10);
        this.cvRoot = materialCardView;
        this.glHorizontal = guideline;
        this.glvertical = guideline2;
        this.glverticalRight = guideline3;
        this.initialsTv = textView;
        this.receiverIv = upiCircularImageView;
        this.tvAmount = textView2;
        this.tvStatus = textView3;
        this.tvUsername = textView4;
        this.tvValidity = textView5;
        this.tvViewDetail = textView6;
        this.tvVpa = textView7;
    }

    public static ItemViewIpoScheduledBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemViewIpoScheduledBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Qo.RFQ3AA8 getCallback() {
        return this.mCallback;
    }

    public MandateItem getUiData() {
        return this.mUiData;
    }

    public abstract void setCallback(Qo.RFQ3AA8 rfq3aa8);

    public abstract void setUiData(MandateItem mandateItem);

    @Deprecated
    public static ItemViewIpoScheduledBinding bind(View view, Object obj) {
        return (ItemViewIpoScheduledBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.item_view_ipo_scheduled);
    }

    @Deprecated
    public static ItemViewIpoScheduledBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemViewIpoScheduledBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_ipo_scheduled, viewGroup, z10, obj);
    }

    public static ItemViewIpoScheduledBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemViewIpoScheduledBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemViewIpoScheduledBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_ipo_scheduled, null, false, obj);
    }
}
