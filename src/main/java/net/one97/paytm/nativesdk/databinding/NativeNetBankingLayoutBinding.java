package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.common.view.FeesAndDiscountBottomView;
import net.one97.paytm.nativesdk.instruments.netbanking.viewmodel.NetBankingViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class NativeNetBankingLayoutBinding extends VI3TfJlk {
    public final CheckBox cbUpiCheckbox;
    public final FeesAndDiscountBottomView cfAndOfferDetail;
    public final FrameLayout flAllListNbContainer;
    public final ConstraintLayout gridParent;
    public final ImageView ivOptionItemLogo;
    public final ImageView ivRightArrow;
    public final ImageView ivSearchIcon;
    public final ChargesAndOfferDetailView llChangesAndOfferDetail;
    public final LinearLayout llUpiCheckbox;
    protected NetBankingViewModel mNetBankingViewModel;
    protected View mView;
    public final ConstraintLayout netBankingChildContainer;
    public final Barrier netbankingHeaderBottomBarrier;
    public final RelativeLayout rlViewAllBanks;
    public final RecyclerView rvBankList;
    public final TextView tvDowntimeMessage;
    public final TextView tvGeneralPayModeInfo;
    public final TextView tvOptionItemPrimaryInfo;
    public final TextView tvSubtext;
    public final TextView tvUpiCheckbox;
    public final UpiEncouragementStripBinding upiPayOption;

    public NativeNetBankingLayoutBinding(Object obj, View view, int i10, CheckBox checkBox, FeesAndDiscountBottomView feesAndDiscountBottomView, FrameLayout frameLayout, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ChargesAndOfferDetailView chargesAndOfferDetailView, LinearLayout linearLayout, ConstraintLayout constraintLayout2, Barrier barrier, RelativeLayout relativeLayout, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, UpiEncouragementStripBinding upiEncouragementStripBinding) {
        super(obj, view, i10);
        this.cbUpiCheckbox = checkBox;
        this.cfAndOfferDetail = feesAndDiscountBottomView;
        this.flAllListNbContainer = frameLayout;
        this.gridParent = constraintLayout;
        this.ivOptionItemLogo = imageView;
        this.ivRightArrow = imageView2;
        this.ivSearchIcon = imageView3;
        this.llChangesAndOfferDetail = chargesAndOfferDetailView;
        this.llUpiCheckbox = linearLayout;
        this.netBankingChildContainer = constraintLayout2;
        this.netbankingHeaderBottomBarrier = barrier;
        this.rlViewAllBanks = relativeLayout;
        this.rvBankList = recyclerView;
        this.tvDowntimeMessage = textView;
        this.tvGeneralPayModeInfo = textView2;
        this.tvOptionItemPrimaryInfo = textView3;
        this.tvSubtext = textView4;
        this.tvUpiCheckbox = textView5;
        this.upiPayOption = upiEncouragementStripBinding;
    }

    public static NativeNetBankingLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static NativeNetBankingLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public NetBankingViewModel getNetBankingViewModel() {
        return this.mNetBankingViewModel;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setNetBankingViewModel(NetBankingViewModel netBankingViewModel);

    public abstract void setView(View view);

    @Deprecated
    public static NativeNetBankingLayoutBinding bind(View view, Object obj) {
        return (NativeNetBankingLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.native_net_banking_layout);
    }

    @Deprecated
    public static NativeNetBankingLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (NativeNetBankingLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.native_net_banking_layout, viewGroup, z10, obj);
    }

    public static NativeNetBankingLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static NativeNetBankingLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (NativeNetBankingLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.native_net_banking_layout, null, false, obj);
    }
}
