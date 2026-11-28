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
public abstract class HomeUpiMandateP2pReminderBinding extends VI3TfJlk {
    public final ConstraintLayout actionButtonContainer;
    public final View dummyScanView;
    public final TextView headerTv;
    public final ImageView iconIv;
    public final TextView iconTv;
    protected HomeUpiMendateActivity mActivity;
    protected Item mItem;
    public final TextView markPaid;
    public final TextView nameTv;
    public final ConstraintLayout popUpActivityLayout;
    public final ImageView popupCardClose;
    public final TextView receivedPaymentButton;
    public final TextView titleTv;
    public final LinearLayout upiPopupActivityContainer;

    public HomeUpiMandateP2pReminderBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, View view2, TextView textView, ImageView imageView, TextView textView2, TextView textView3, TextView textView4, ConstraintLayout constraintLayout2, ImageView imageView2, TextView textView5, TextView textView6, LinearLayout linearLayout) {
        super(obj, view, i10);
        this.actionButtonContainer = constraintLayout;
        this.dummyScanView = view2;
        this.headerTv = textView;
        this.iconIv = imageView;
        this.iconTv = textView2;
        this.markPaid = textView3;
        this.nameTv = textView4;
        this.popUpActivityLayout = constraintLayout2;
        this.popupCardClose = imageView2;
        this.receivedPaymentButton = textView5;
        this.titleTv = textView6;
        this.upiPopupActivityContainer = linearLayout;
    }

    public static HomeUpiMandateP2pReminderBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static HomeUpiMandateP2pReminderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static HomeUpiMandateP2pReminderBinding bind(View view, Object obj) {
        return (HomeUpiMandateP2pReminderBinding) VI3TfJlk.bind(obj, view, GU39Hcg.home_upi_mandate_p2p_reminder);
    }

    @Deprecated
    public static HomeUpiMandateP2pReminderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (HomeUpiMandateP2pReminderBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.home_upi_mandate_p2p_reminder, viewGroup, z10, obj);
    }

    public static HomeUpiMandateP2pReminderBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static HomeUpiMandateP2pReminderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (HomeUpiMandateP2pReminderBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.home_upi_mandate_p2p_reminder, null, false, obj);
    }
}
