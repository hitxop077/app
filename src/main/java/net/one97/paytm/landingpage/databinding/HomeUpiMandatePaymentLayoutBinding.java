package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.homepage.fragment.HomeUpiMendateActivity;
import net.one97.storefront.modal.sfcommon.Item;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class HomeUpiMandatePaymentLayoutBinding extends VI3TfJlk {
    public final View dummyScanView;
    public final Guideline glStart;
    public final ImageView iconIv;
    public final TextView iconTv;
    public final TextView infoTv;
    public final ImageView logoIcon;
    protected HomeUpiMendateActivity mActivity;
    protected Item mItem;
    public final ImageView moreOptions;
    public final TextView nameTv;
    public final ConstraintLayout popUpActivityLayout;
    public final ImageView popupCardClose;
    public final TextView receivedPaymentButton;
    public final TextView subTitleTv;
    public final TextView titleTv;
    public final LinearLayout upiPopupActivityContainer;

    public HomeUpiMandatePaymentLayoutBinding(Object obj, View view, int i10, View view2, Guideline guideline, ImageView imageView, TextView textView, TextView textView2, ImageView imageView2, ImageView imageView3, TextView textView3, ConstraintLayout constraintLayout, ImageView imageView4, TextView textView4, TextView textView5, TextView textView6, LinearLayout linearLayout) {
        super(obj, view, i10);
        this.dummyScanView = view2;
        this.glStart = guideline;
        this.iconIv = imageView;
        this.iconTv = textView;
        this.infoTv = textView2;
        this.logoIcon = imageView2;
        this.moreOptions = imageView3;
        this.nameTv = textView3;
        this.popUpActivityLayout = constraintLayout;
        this.popupCardClose = imageView4;
        this.receivedPaymentButton = textView4;
        this.subTitleTv = textView5;
        this.titleTv = textView6;
        this.upiPopupActivityContainer = linearLayout;
    }

    public static HomeUpiMandatePaymentLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static HomeUpiMandatePaymentLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static HomeUpiMandatePaymentLayoutBinding bind(View view, Object obj) {
        return (HomeUpiMandatePaymentLayoutBinding) VI3TfJlk.bind(obj, view, GU39Hcg.home_upi_mandate_payment_layout);
    }

    @Deprecated
    public static HomeUpiMandatePaymentLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (HomeUpiMandatePaymentLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.home_upi_mandate_payment_layout, viewGroup, z10, obj);
    }

    public static HomeUpiMandatePaymentLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static HomeUpiMandatePaymentLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (HomeUpiMandatePaymentLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.home_upi_mandate_payment_layout, null, false, obj);
    }
}
