package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.common.view.FeesAndDiscountBottomView;
import net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton;
import net.one97.paytm.nativesdk.instruments.netbanking.viewmodel.AllNetBankingListViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class NativeSdkNetbankingBankListBinding extends VI3TfJlk {
    public final InstrumentProceedButton ProceedPayButton;
    public final View bg2;
    public final FeesAndDiscountBottomView cfAndOfferDetail;
    public final ImageView edtCancel;
    public final ImageView imgCancel;
    public final ImageView imgSearch;
    public final LayoutResultNotFoundBinding listEmptyLayoutContainer;
    public final ChargesAndOfferDetailView llChangesAndOfferDetail;
    public final ConstraintLayout llDebitCreditOptionContainer;
    protected AllNetBankingListViewModel mAllNetBankingViewModel;
    public final ProgressBar pbProgress;
    public final RecyclerView rvBankList;
    public final Group searchGp;
    public final EditText searchView;
    public final TextView tnc;
    public final TextView tvSelectBank;
    public final TextView tvSelectCreditCard;
    public final TextView tvSelectDebitCard;
    public final TextView tvSelectNBFC;
    public final View vSearchBarBackground;

    public NativeSdkNetbankingBankListBinding(Object obj, View view, int i10, InstrumentProceedButton instrumentProceedButton, View view2, FeesAndDiscountBottomView feesAndDiscountBottomView, ImageView imageView, ImageView imageView2, ImageView imageView3, LayoutResultNotFoundBinding layoutResultNotFoundBinding, ChargesAndOfferDetailView chargesAndOfferDetailView, ConstraintLayout constraintLayout, ProgressBar progressBar, RecyclerView recyclerView, Group group, EditText editText, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view3) {
        super(obj, view, i10);
        this.ProceedPayButton = instrumentProceedButton;
        this.bg2 = view2;
        this.cfAndOfferDetail = feesAndDiscountBottomView;
        this.edtCancel = imageView;
        this.imgCancel = imageView2;
        this.imgSearch = imageView3;
        this.listEmptyLayoutContainer = layoutResultNotFoundBinding;
        this.llChangesAndOfferDetail = chargesAndOfferDetailView;
        this.llDebitCreditOptionContainer = constraintLayout;
        this.pbProgress = progressBar;
        this.rvBankList = recyclerView;
        this.searchGp = group;
        this.searchView = editText;
        this.tnc = textView;
        this.tvSelectBank = textView2;
        this.tvSelectCreditCard = textView3;
        this.tvSelectDebitCard = textView4;
        this.tvSelectNBFC = textView5;
        this.vSearchBarBackground = view3;
    }

    public static NativeSdkNetbankingBankListBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static NativeSdkNetbankingBankListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public AllNetBankingListViewModel getAllNetBankingViewModel() {
        return this.mAllNetBankingViewModel;
    }

    public abstract void setAllNetBankingViewModel(AllNetBankingListViewModel allNetBankingListViewModel);

    @Deprecated
    public static NativeSdkNetbankingBankListBinding bind(View view, Object obj) {
        return (NativeSdkNetbankingBankListBinding) VI3TfJlk.bind(obj, view, R.layout.native_sdk_netbanking_bank_list);
    }

    @Deprecated
    public static NativeSdkNetbankingBankListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (NativeSdkNetbankingBankListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.native_sdk_netbanking_bank_list, viewGroup, z10, obj);
    }

    public static NativeSdkNetbankingBankListBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static NativeSdkNetbankingBankListBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (NativeSdkNetbankingBankListBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.native_sdk_netbanking_bank_list, null, false, obj);
    }
}
