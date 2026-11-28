package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.homepage.fragment.HomeUpiMendateActivity;
import net.one97.storefront.modal.sfcommon.Item;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class HomeUpiMandateCollectMiniLayoutBinding extends VI3TfJlk {
    protected HomeUpiMendateActivity mActivity;
    protected Item mItem;
    public final TextView miniCtaText;
    public final ImageView miniIconIv;
    public final TextView miniNameTv;
    public final ConstraintLayout miniPopupLayout;
    public final TextView miniTitleTv;

    public HomeUpiMandateCollectMiniLayoutBinding(Object obj, View view, int i10, TextView textView, ImageView imageView, TextView textView2, ConstraintLayout constraintLayout, TextView textView3) {
        super(obj, view, i10);
        this.miniCtaText = textView;
        this.miniIconIv = imageView;
        this.miniNameTv = textView2;
        this.miniPopupLayout = constraintLayout;
        this.miniTitleTv = textView3;
    }

    public static HomeUpiMandateCollectMiniLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static HomeUpiMandateCollectMiniLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static HomeUpiMandateCollectMiniLayoutBinding bind(View view, Object obj) {
        return (HomeUpiMandateCollectMiniLayoutBinding) VI3TfJlk.bind(obj, view, GU39Hcg.home_upi_mandate_collect_mini_layout);
    }

    @Deprecated
    public static HomeUpiMandateCollectMiniLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (HomeUpiMandateCollectMiniLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.home_upi_mandate_collect_mini_layout, viewGroup, z10, obj);
    }

    public static HomeUpiMandateCollectMiniLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static HomeUpiMandateCollectMiniLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (HomeUpiMandateCollectMiniLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.home_upi_mandate_collect_mini_layout, null, false, obj);
    }
}
