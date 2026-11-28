package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.common.view.FeesAndDiscountBottomView;
import net.one97.paytm.nativesdk.instruments.upicollect.viewmodel.UpiCollectViewModelNew;
import net.one97.paytm.nativesdk.upiaddnpay.AddnPayConsentView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class UpiIntentBankListBinding extends VI3TfJlk {
    public final FeesAndDiscountBottomView cfAndOfferDetailUpiApp;
    public final ImageView ivCross;
    public final ChargesAndOfferDetailView llChangesAndOfferDetailUpiApp;
    protected UpiCollectViewModelNew mUpiCollectModel;
    protected View mView;
    public final ButtonPayContainerBinding payButtonForPayUsingApp;
    public final RecyclerView rvUpiApps;
    public final TextView tvDisableErrorMessageIntent;
    public final TextView tvSelectUpiApp;
    public final TextView tvUserErrorMessageIntent;
    public final AddnPayConsentView upiAddNPayConsentBoxUpiCollect;
    public final LinearLayout upiAppsHiddenElementsLayout;

    public UpiIntentBankListBinding(Object obj, View view, int i10, FeesAndDiscountBottomView feesAndDiscountBottomView, ImageView imageView, ChargesAndOfferDetailView chargesAndOfferDetailView, ButtonPayContainerBinding buttonPayContainerBinding, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, AddnPayConsentView addnPayConsentView, LinearLayout linearLayout) {
        super(obj, view, i10);
        this.cfAndOfferDetailUpiApp = feesAndDiscountBottomView;
        this.ivCross = imageView;
        this.llChangesAndOfferDetailUpiApp = chargesAndOfferDetailView;
        this.payButtonForPayUsingApp = buttonPayContainerBinding;
        this.rvUpiApps = recyclerView;
        this.tvDisableErrorMessageIntent = textView;
        this.tvSelectUpiApp = textView2;
        this.tvUserErrorMessageIntent = textView3;
        this.upiAddNPayConsentBoxUpiCollect = addnPayConsentView;
        this.upiAppsHiddenElementsLayout = linearLayout;
    }

    public static UpiIntentBankListBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static UpiIntentBankListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public UpiCollectViewModelNew getUpiCollectModel() {
        return this.mUpiCollectModel;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setUpiCollectModel(UpiCollectViewModelNew upiCollectViewModelNew);

    public abstract void setView(View view);

    @Deprecated
    public static UpiIntentBankListBinding bind(View view, Object obj) {
        return (UpiIntentBankListBinding) VI3TfJlk.bind(obj, view, R.layout.upi_intent_bank_list);
    }

    @Deprecated
    public static UpiIntentBankListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (UpiIntentBankListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_intent_bank_list, viewGroup, z10, obj);
    }

    public static UpiIntentBankListBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static UpiIntentBankListBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UpiIntentBankListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.upi_intent_bank_list, null, false, obj);
    }
}
