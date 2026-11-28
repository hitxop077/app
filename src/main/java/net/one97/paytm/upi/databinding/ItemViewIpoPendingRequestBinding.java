package net.one97.paytm.upi.databinding;

import Io.MandateItem;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.card.MaterialCardView;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemViewIpoPendingRequestBinding extends androidx.databinding.VI3TfJlk {
    public final Button btDecline;
    public final Button btPay;
    public final MaterialCardView cvRoot;
    public final View divider;
    public final Guideline glHorizontal;
    public final Guideline glvertical;
    public final Guideline glverticalRight;
    public final Group groupCTA;
    public final TextView initialsTv;
    protected Qo.RFQ3AA8 mCallback;
    protected MandateItem mUiData;
    public final UpiCircularImageView receiverIv;
    public final TextView tvAmount;
    public final TextView tvExpireTime;
    public final TextView tvRequestTime;
    public final TextView tvUsername;
    public final TextView tvVpa;
    public final LottieAnimationView upiProgressBar;

    public ItemViewIpoPendingRequestBinding(Object obj, View view, int i10, Button button, Button button2, MaterialCardView materialCardView, View view2, Guideline guideline, Guideline guideline2, Guideline guideline3, Group group, TextView textView, UpiCircularImageView upiCircularImageView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, LottieAnimationView lottieAnimationView) {
        super(obj, view, i10);
        this.btDecline = button;
        this.btPay = button2;
        this.cvRoot = materialCardView;
        this.divider = view2;
        this.glHorizontal = guideline;
        this.glvertical = guideline2;
        this.glverticalRight = guideline3;
        this.groupCTA = group;
        this.initialsTv = textView;
        this.receiverIv = upiCircularImageView;
        this.tvAmount = textView2;
        this.tvExpireTime = textView3;
        this.tvRequestTime = textView4;
        this.tvUsername = textView5;
        this.tvVpa = textView6;
        this.upiProgressBar = lottieAnimationView;
    }

    public static ItemViewIpoPendingRequestBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemViewIpoPendingRequestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static ItemViewIpoPendingRequestBinding bind(View view, Object obj) {
        return (ItemViewIpoPendingRequestBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.item_view_ipo_pending_request);
    }

    @Deprecated
    public static ItemViewIpoPendingRequestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemViewIpoPendingRequestBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_ipo_pending_request, viewGroup, z10, obj);
    }

    public static ItemViewIpoPendingRequestBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemViewIpoPendingRequestBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemViewIpoPendingRequestBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_ipo_pending_request, null, false, obj);
    }
}
