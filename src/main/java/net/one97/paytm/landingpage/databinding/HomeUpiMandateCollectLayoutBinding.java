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
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.homepage.fragment.HomeUpiMendateActivity;
import net.one97.storefront.modal.sfcommon.Item;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class HomeUpiMandateCollectLayoutBinding extends VI3TfJlk {
    public final ConstraintLayout actionButtonContainer;
    public final TextView bigAmountTv;
    public final View bottomPaddingView;
    public final LottieAnimationView buttonLoader;
    public final TextView dismissButton;
    public final ImageView iconIv;
    public final TextView iconTv;
    public final TextView invisibleTv;
    public final TextView knowMoreBtn;
    protected HomeUpiMendateActivity mActivity;
    protected Boolean mFirst;
    protected Item mItem;
    public final View mergedTextDividerView;
    public final TextView mergedTextView;
    public final TextView nameTv;
    public final TextView newLabel;
    public final TextView paymentButton;
    public final View paymentButtonView;
    public final ConstraintLayout popUpActivityLayout;
    public final ImageView popupCardClose;
    public final View popupCardCloseClickView;
    public final TextView titleTv;
    public final View upiIdView;
    public final LinearLayout upiPopupActivityContainer;

    public HomeUpiMandateCollectLayoutBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, TextView textView, View view2, LottieAnimationView lottieAnimationView, TextView textView2, ImageView imageView, TextView textView3, TextView textView4, TextView textView5, View view3, TextView textView6, TextView textView7, TextView textView8, TextView textView9, View view4, ConstraintLayout constraintLayout2, ImageView imageView2, View view5, TextView textView10, View view6, LinearLayout linearLayout) {
        super(obj, view, i10);
        this.actionButtonContainer = constraintLayout;
        this.bigAmountTv = textView;
        this.bottomPaddingView = view2;
        this.buttonLoader = lottieAnimationView;
        this.dismissButton = textView2;
        this.iconIv = imageView;
        this.iconTv = textView3;
        this.invisibleTv = textView4;
        this.knowMoreBtn = textView5;
        this.mergedTextDividerView = view3;
        this.mergedTextView = textView6;
        this.nameTv = textView7;
        this.newLabel = textView8;
        this.paymentButton = textView9;
        this.paymentButtonView = view4;
        this.popUpActivityLayout = constraintLayout2;
        this.popupCardClose = imageView2;
        this.popupCardCloseClickView = view5;
        this.titleTv = textView10;
        this.upiIdView = view6;
        this.upiPopupActivityContainer = linearLayout;
    }

    public static HomeUpiMandateCollectLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static HomeUpiMandateCollectLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public HomeUpiMendateActivity getActivity() {
        return this.mActivity;
    }

    public Boolean getFirst() {
        return this.mFirst;
    }

    public Item getItem() {
        return this.mItem;
    }

    public abstract void setActivity(HomeUpiMendateActivity homeUpiMendateActivity);

    public abstract void setFirst(Boolean bool);

    public abstract void setItem(Item item);

    @Deprecated
    public static HomeUpiMandateCollectLayoutBinding bind(View view, Object obj) {
        return (HomeUpiMandateCollectLayoutBinding) VI3TfJlk.bind(obj, view, GU39Hcg.home_upi_mandate_collect_layout);
    }

    @Deprecated
    public static HomeUpiMandateCollectLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (HomeUpiMandateCollectLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.home_upi_mandate_collect_layout, viewGroup, z10, obj);
    }

    public static HomeUpiMandateCollectLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static HomeUpiMandateCollectLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (HomeUpiMandateCollectLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.home_upi_mandate_collect_layout, null, false, obj);
    }
}
