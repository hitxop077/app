package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class NativeThirdPartyWalletLayoutBinding extends VI3TfJlk {
    public final ChargesAndOfferDetailView inlineChargesAndOfferView;
    public final ImageView ivOptionItemLogo;
    public final ImageView ivRightArrow;
    public final ImageView ivTpBannerLogo;
    public final LinearLayout llSublogo;
    public final RecyclerView rvWalletsList;
    public final TextView tvMore;
    public final TextView tvOptionItemPrimaryInfo;
    public final ConstraintLayout viewInnerLayout;
    public final TextView viewMoreOptionText;
    public final ConstraintLayout viewOuterLayout;

    public NativeThirdPartyWalletLayoutBinding(Object obj, View view, int i10, ChargesAndOfferDetailView chargesAndOfferDetailView, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, RecyclerView recyclerView, TextView textView, TextView textView2, ConstraintLayout constraintLayout, TextView textView3, ConstraintLayout constraintLayout2) {
        super(obj, view, i10);
        this.inlineChargesAndOfferView = chargesAndOfferDetailView;
        this.ivOptionItemLogo = imageView;
        this.ivRightArrow = imageView2;
        this.ivTpBannerLogo = imageView3;
        this.llSublogo = linearLayout;
        this.rvWalletsList = recyclerView;
        this.tvMore = textView;
        this.tvOptionItemPrimaryInfo = textView2;
        this.viewInnerLayout = constraintLayout;
        this.viewMoreOptionText = textView3;
        this.viewOuterLayout = constraintLayout2;
    }

    public static NativeThirdPartyWalletLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static NativeThirdPartyWalletLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static NativeThirdPartyWalletLayoutBinding bind(View view, Object obj) {
        return (NativeThirdPartyWalletLayoutBinding) VI3TfJlk.bind(obj, view, R.layout.native_third_party_wallet_layout);
    }

    @Deprecated
    public static NativeThirdPartyWalletLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (NativeThirdPartyWalletLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.native_third_party_wallet_layout, viewGroup, z10, obj);
    }

    public static NativeThirdPartyWalletLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static NativeThirdPartyWalletLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (NativeThirdPartyWalletLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.native_third_party_wallet_layout, null, false, obj);
    }
}
