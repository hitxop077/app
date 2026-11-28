package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.homepage.fragment.HomeUpiMendateActivity;
import net.one97.storefront.modal.sfcommon.Item;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class HomeUpiMandateChatPushLayoutBinding extends VI3TfJlk {
    public final ConstraintLayout actionButtonContainer;
    public final View dummyScanView;
    public final ImageView iconIv;
    public final TextView iconTv;
    protected HomeUpiMendateActivity mActivity;
    protected Item mItem;
    public final TextView markPaid;
    public final TextView nameTv;
    public final ConstraintLayout popUpActivityLayout;
    public final ImageView popupCardClose;
    public final TextView receivedPaymentButton;
    public final TextView subtitleTv;
    public final TextView titleTv;
    public final TextView titleTv2;
    public final LinearLayout upiPopupActivityContainer;

    public HomeUpiMandateChatPushLayoutBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, View view2, ImageView imageView, TextView textView, TextView textView2, TextView textView3, ConstraintLayout constraintLayout2, ImageView imageView2, TextView textView4, TextView textView5, TextView textView6, TextView textView7, LinearLayout linearLayout) {
        super(obj, view, i10);
        this.actionButtonContainer = constraintLayout;
        this.dummyScanView = view2;
        this.iconIv = imageView;
        this.iconTv = textView;
        this.markPaid = textView2;
        this.nameTv = textView3;
        this.popUpActivityLayout = constraintLayout2;
        this.popupCardClose = imageView2;
        this.receivedPaymentButton = textView4;
        this.subtitleTv = textView5;
        this.titleTv = textView6;
        this.titleTv2 = textView7;
        this.upiPopupActivityContainer = linearLayout;
    }

    public static HomeUpiMandateChatPushLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static HomeUpiMandateChatPushLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public HomeUpiMendateActivity getActivity() {
        return this.mActivity;
    }

    public Item getItem() {
        return this.mItem;
    }

    public abstract void setActivity(HomeUpiMendateActivity homeUpiMendateActivity);

    public abstract void setItem(Item item);

    @Deprecated
    public static HomeUpiMandateChatPushLayoutBinding bind(View view, Object obj) {
        return (HomeUpiMandateChatPushLayoutBinding) VI3TfJlk.bind(obj, view, GU39Hcg.home_upi_mandate_chat_push_layout);
    }

    @Deprecated
    public static HomeUpiMandateChatPushLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (HomeUpiMandateChatPushLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.home_upi_mandate_chat_push_layout, viewGroup, z10, obj);
    }

    public static HomeUpiMandateChatPushLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static HomeUpiMandateChatPushLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (HomeUpiMandateChatPushLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.home_upi_mandate_chat_push_layout, null, false, obj);
    }
}
