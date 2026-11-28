package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.homepage.fragment.HomeUpiMendateActivity;
import net.one97.storefront.modal.sfcommon.Item;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class HomeUpiMandateContainerLayoutBinding extends VI3TfJlk {
    public final View emptyView;
    public final HomeUpiMandateCollectLayoutBinding firstPopup;
    public final LinearLayout firstPopupLl;
    protected HomeUpiMendateActivity mActivity;
    protected Item mItem1;
    protected Item mItem2;
    public final ConstraintLayout popupContainer;
    public final HomeUpiMandateCollectLayoutBinding secondPopup;
    public final LinearLayout secondPopupLl;

    public HomeUpiMandateContainerLayoutBinding(Object obj, View view, int i10, View view2, HomeUpiMandateCollectLayoutBinding homeUpiMandateCollectLayoutBinding, LinearLayout linearLayout, ConstraintLayout constraintLayout, HomeUpiMandateCollectLayoutBinding homeUpiMandateCollectLayoutBinding2, LinearLayout linearLayout2) {
        super(obj, view, i10);
        this.emptyView = view2;
        this.firstPopup = homeUpiMandateCollectLayoutBinding;
        this.firstPopupLl = linearLayout;
        this.popupContainer = constraintLayout;
        this.secondPopup = homeUpiMandateCollectLayoutBinding2;
        this.secondPopupLl = linearLayout2;
    }

    public static HomeUpiMandateContainerLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static HomeUpiMandateContainerLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public HomeUpiMendateActivity getActivity() {
        return this.mActivity;
    }

    public Item getItem1() {
        return this.mItem1;
    }

    public Item getItem2() {
        return this.mItem2;
    }

    public abstract void setActivity(HomeUpiMendateActivity homeUpiMendateActivity);

    public abstract void setItem1(Item item);

    public abstract void setItem2(Item item);

    @Deprecated
    public static HomeUpiMandateContainerLayoutBinding bind(View view, Object obj) {
        return (HomeUpiMandateContainerLayoutBinding) VI3TfJlk.bind(obj, view, GU39Hcg.home_upi_mandate_container_layout);
    }

    @Deprecated
    public static HomeUpiMandateContainerLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (HomeUpiMandateContainerLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.home_upi_mandate_container_layout, viewGroup, z10, obj);
    }

    public static HomeUpiMandateContainerLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static HomeUpiMandateContainerLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (HomeUpiMandateContainerLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.home_upi_mandate_container_layout, null, false, obj);
    }
}
