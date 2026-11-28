package net.one97.paytm.nativesdk.orflow.promo.view.nb;

import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.Request;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeOrController;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.GroupedMerchantPayOption;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.databinding.PromoNbOnlyBottomsheetBinding;
import net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingProviderListner;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.Body;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.NBResponse;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.NbPayOption;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.SectionWrapper;
import net.one97.paytm.nativesdk.instruments.netbanking.view.IndexFastScrollRecyclerView;
import net.one97.paytm.nativesdk.orflow.Utility;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.nativesdk.orflow.promo.view.BasePromoPayOptionSheet;
import net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 G2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002GHB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0014\u001a\u00020\u0002H\u0016J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0016J&\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010 \u001a\u00020\u0016H\u0016J\u0012\u0010!\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010#\u001a\u00020\u0016H\u0002J\b\u0010$\u001a\u00020\u0016H\u0002J$\u0010%\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0012\u0010,\u001a\u00020\u00162\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0012\u0010/\u001a\u00020\u00162\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0012\u00100\u001a\u00020\u00162\b\u00101\u001a\u0004\u0018\u000102H\u0016J\u001a\u0010,\u001a\u00020\u00162\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u00103\u001a\u00020)H\u0002J\u0006\u00104\u001a\u00020\u0016J\u0006\u00105\u001a\u00020\u0016J\b\u00106\u001a\u00020\u0016H\u0002J\b\u00107\u001a\u00020\u0016H\u0016J\b\u00108\u001a\u00020\u0016H\u0016J\b\u00109\u001a\u00020\u0016H\u0002J\u0010\u0010:\u001a\u00020\u00162\u0006\u0010;\u001a\u00020)H\u0016J\b\u0010<\u001a\u00020\u0016H\u0016J\u0012\u0010=\u001a\u00020\u00162\b\u0010>\u001a\u0004\u0018\u00010?H\u0016J\u0016\u0010@\u001a\u00020\u00162\f\u0010A\u001a\b\u0012\u0004\u0012\u00020C0BH\u0016J\u0016\u0010D\u001a\u00020\u00162\f\u0010E\u001a\b\u0012\u0002\b\u0003\u0018\u00010FH\u0016R\"\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoNetBankingSheet;", "Lnet/one97/paytm/nativesdk/orflow/promo/view/BasePromoPayOptionSheet;", "Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoPayOptionViewModel;", "Lnet/one97/paytm/nativesdk/instruments/netbanking/listeners/NetBankingProviderListner;", "<init>", "()V", "mAllBanksList", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "Lkotlin/collections/ArrayList;", "mTopBanksList", "selectedBank", "mAllNetBankingAdapter", "Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoAllNetBankingAdapter;", "selectedPosition", "", "selectedItem", "prevSelectedItem", "binding", "Lnet/one97/paytm/nativesdk/databinding/PromoNbOnlyBottomsheetBinding;", "getViewModel", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getLayoutId", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "initView", "onClick", "v", "getAllBankList", "setAllBankListObserver", "onVerifyPromoSuccess", "cjPayMethodResponse", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "isOfferApplied", "", "data", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$VerifyResponseData;", "onVerifyPromoError", "errorMessage", "", "onNonPromoError", "onVerifyPromoNetworkError", AddMoneyConstants.THIRD_PARTY_ERROR, "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApiResponseError;", "closePGWithoutError", "showLoadingState", "hideLoadingState", "notifyItemChanged", SDKConstants.INTENT_ACTION_ENABLE_UI_INTERATION, SDKConstants.INTENT_ACTION_DISABLE_UI_INTERATION, "scrollRecyclerView", "onEmptyList", "isFromFilter", "onNonEmptyList", "onNetBankingListReceived", "merchantPayMethod", "Lnet/one97/paytm/nativesdk/instruments/netbanking/modal/NbPayOption;", "onListUpdate", "filteredIndexList", "", "Lnet/one97/paytm/nativesdk/instruments/netbanking/modal/SectionWrapper;", "onNetworkUnavailable", "request", "Lcom/android/volley/Request;", "Companion", "ItemDecorator", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromoNetBankingSheet extends BasePromoPayOptionSheet<PromoPayOptionViewModel> implements NetBankingProviderListner {
    private PromoNbOnlyBottomsheetBinding binding;
    private PromoAllNetBankingAdapter mAllNetBankingAdapter;
    private PromoPayOptionAdapterParam prevSelectedItem;
    private PromoPayOptionAdapterParam selectedBank;
    private PromoPayOptionAdapterParam selectedItem;
    private int selectedPosition;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private ArrayList<PromoPayOptionAdapterParam> mAllBanksList = new ArrayList<>();
    private ArrayList<PromoPayOptionAdapterParam> mTopBanksList = new ArrayList<>();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoNetBankingSheet$Companion;", "", "<init>", "()V", "getInstance", "Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoNetBankingSheet;", "cjPayMethodResponse", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PromoNetBankingSheet getInstance(CJPayMethodResponse cjPayMethodResponse) {
            Intrinsics.checkNotNullParameter(cjPayMethodResponse, "cjPayMethodResponse");
            PromoHelper.INSTANCE.getInstance().setCjPayMethodResponse(cjPayMethodResponse);
            return new PromoNetBankingSheet();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoNetBankingSheet$ItemDecorator;", "Landroidx/recyclerview/widget/RecyclerView$U080F;", "<init>", "(Lnet/one97/paytm/nativesdk/orflow/promo/view/nb/PromoNetBankingSheet;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", SFConstants.VIEW, "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ItemDecorator extends RecyclerView.U080F {
        public ItemDecorator() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.U080F
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            super.getItemOffsets(outRect, view, parent, state);
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            PromoAllNetBankingAdapter promoAllNetBankingAdapter = PromoNetBankingSheet.this.mAllNetBankingAdapter;
            ArrayList<PromoPayOptionAdapterParam> filteredList = promoAllNetBankingAdapter != null ? promoAllNetBankingAdapter.getFilteredList() : null;
            Intrinsics.checkNotNull(filteredList);
            if (childAdapterPosition == filteredList.size() - 1) {
                PromoAllNetBankingAdapter promoAllNetBankingAdapter2 = PromoNetBankingSheet.this.mAllNetBankingAdapter;
                ArrayList<PromoPayOptionAdapterParam> filteredList2 = promoAllNetBankingAdapter2 != null ? promoAllNetBankingAdapter2.getFilteredList() : null;
                Intrinsics.checkNotNull(filteredList2);
                if (filteredList2.size() > 1) {
                    Utility utility = Utility.INSTANCE;
                    FragmentActivity activity = PromoNetBankingSheet.this.getActivity();
                    Intrinsics.checkNotNull(activity);
                    outRect.bottom = (int) (270 * utility.getDensity(activity));
                    return;
                }
                Utility utility2 = Utility.INSTANCE;
                FragmentActivity activity2 = PromoNetBankingSheet.this.getActivity();
                Intrinsics.checkNotNull(activity2);
                outRect.bottom = (int) (130 * utility2.getDensity(activity2));
            }
        }
    }

    private final void getAllBankList() {
        getMViewModel().getAllBanksList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(PromoNetBankingSheet promoNetBankingSheet, View view) {
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding = promoNetBankingSheet.binding;
        if (promoNbOnlyBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBinding = null;
        }
        promoNbOnlyBottomsheetBinding.searchView.setText("");
    }

    private final void notifyItemChanged() {
        PromoAllNetBankingAdapter promoAllNetBankingAdapter = this.mAllNetBankingAdapter;
        if (promoAllNetBankingAdapter != null) {
            promoAllNetBankingAdapter.notifyDataSetChanged();
        }
    }

    private final void scrollRecyclerView() {
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding = this.binding;
        if (promoNbOnlyBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBinding = null;
        }
        promoNbOnlyBottomsheetBinding.rvBankList.scrollToPosition(this.selectedPosition);
    }

    private final void setAllBankListObserver() {
        getMViewModel().getNetBankingResponseObserver().observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.nb.PromoNetBankingSheet.setAllBankListObserver.1
            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(NBResponse response) {
                NbPayOption nbPayOption;
                ArrayList<PayChannelOptions> payChannelOptions;
                PromoPayOptionAdapterParam promoPayOptionAdapterParam;
                NbPayOption nbPayOption2;
                ArrayList<PayChannelOptions> payChannelOptions2;
                PromoPayOptionAdapterParam promoPayOptionAdapterParam2;
                ArrayList<PromoPayOptionAdapterParam> masterList;
                ArrayList<PromoPayOptionAdapterParam> filteredList;
                PromoPayOptionAdapterParam promoPayOptionAdapterParam3;
                Body body;
                NbPayOption nbPayOption3;
                PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding = null;
                if (((response == null || (body = response.getBody()) == null || (nbPayOption3 = body.getNbPayOption()) == null) ? null : nbPayOption3.getPayChannelOptions()) == null) {
                    ArrayList arrayList = PromoNetBankingSheet.this.mAllBanksList;
                    if (arrayList != null && (promoPayOptionAdapterParam3 = (PromoPayOptionAdapterParam) arrayList.get(0)) != null) {
                        promoPayOptionAdapterParam3.setNetworkCallState(PromoPayOptionAdapterParam.NetworkCallState.Failed);
                    }
                    PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding2 = PromoNetBankingSheet.this.binding;
                    if (promoNbOnlyBottomsheetBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        promoNbOnlyBottomsheetBinding2 = null;
                    }
                    promoNbOnlyBottomsheetBinding2.pbProgress.setVisibility(8);
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam4 = new PromoPayOptionAdapterParam(10, null);
                    PromoNetBankingSheet promoNetBankingSheet = PromoNetBankingSheet.this;
                    PromoAllNetBankingAdapter promoAllNetBankingAdapter = promoNetBankingSheet.mAllNetBankingAdapter;
                    if (promoAllNetBankingAdapter != null && (filteredList = promoAllNetBankingAdapter.getFilteredList()) != null) {
                        filteredList.add(promoPayOptionAdapterParam4);
                    }
                    PromoAllNetBankingAdapter promoAllNetBankingAdapter2 = promoNetBankingSheet.mAllNetBankingAdapter;
                    if (promoAllNetBankingAdapter2 != null && (masterList = promoAllNetBankingAdapter2.getMasterList()) != null) {
                        masterList.add(promoPayOptionAdapterParam4);
                    }
                } else {
                    Body body2 = response.getBody();
                    if (body2 == null || (nbPayOption2 = body2.getNbPayOption()) == null || (payChannelOptions2 = nbPayOption2.getPayChannelOptions()) == null || payChannelOptions2.size() != 0) {
                        Body body3 = response.getBody();
                        if (body3 != null && (nbPayOption = body3.getNbPayOption()) != null && (payChannelOptions = nbPayOption.getPayChannelOptions()) != null) {
                            PromoNetBankingSheet promoNetBankingSheet2 = PromoNetBankingSheet.this;
                            ArrayList arrayList2 = promoNetBankingSheet2.mAllBanksList;
                            if (arrayList2 != null && (promoPayOptionAdapterParam = (PromoPayOptionAdapterParam) arrayList2.get(0)) != null) {
                                promoPayOptionAdapterParam.setNetworkCallState(PromoPayOptionAdapterParam.NetworkCallState.Success);
                            }
                            PromoPayOptionViewModel mViewModel = promoNetBankingSheet2.getMViewModel();
                            PromoAllNetBankingAdapter promoAllNetBankingAdapter3 = promoNetBankingSheet2.mAllNetBankingAdapter;
                            ArrayList<PromoPayOptionAdapterParam> filteredList2 = promoAllNetBankingAdapter3 != null ? promoAllNetBankingAdapter3.getFilteredList() : null;
                            PromoAllNetBankingAdapter promoAllNetBankingAdapter4 = promoNetBankingSheet2.mAllNetBankingAdapter;
                            mViewModel.prepareAllNBListData(payChannelOptions, filteredList2, promoAllNetBankingAdapter4 != null ? promoAllNetBankingAdapter4.getMasterList() : null);
                            PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding3 = promoNetBankingSheet2.binding;
                            if (promoNbOnlyBottomsheetBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                promoNbOnlyBottomsheetBinding = promoNbOnlyBottomsheetBinding3;
                            }
                            promoNbOnlyBottomsheetBinding.nbLoadingView.setVisibility(4);
                        }
                    } else {
                        ArrayList arrayList3 = PromoNetBankingSheet.this.mAllBanksList;
                        if (arrayList3 != null && (promoPayOptionAdapterParam2 = (PromoPayOptionAdapterParam) arrayList3.get(0)) != null) {
                            promoPayOptionAdapterParam2.setNetworkCallState(PromoPayOptionAdapterParam.NetworkCallState.Failed);
                        }
                        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding4 = PromoNetBankingSheet.this.binding;
                        if (promoNbOnlyBottomsheetBinding4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            promoNbOnlyBottomsheetBinding4 = null;
                        }
                        promoNbOnlyBottomsheetBinding4.pbProgress.setVisibility(8);
                        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding5 = PromoNetBankingSheet.this.binding;
                        if (promoNbOnlyBottomsheetBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            promoNbOnlyBottomsheetBinding = promoNbOnlyBottomsheetBinding5;
                        }
                        promoNbOnlyBottomsheetBinding.listEmptyLayoutContainer.getRoot().setVisibility(0);
                    }
                }
                PromoAllNetBankingAdapter promoAllNetBankingAdapter5 = PromoNetBankingSheet.this.mAllNetBankingAdapter;
                if (promoAllNetBankingAdapter5 != null) {
                    promoAllNetBankingAdapter5.notifyDataSetChanged();
                }
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void disableUiInteraction() {
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding = this.binding;
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding2 = null;
        if (promoNbOnlyBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBinding = null;
        }
        promoNbOnlyBottomsheetBinding.disableClickView.setVisibility(0);
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding3 = this.binding;
        if (promoNbOnlyBottomsheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            promoNbOnlyBottomsheetBinding2 = promoNbOnlyBottomsheetBinding3;
        }
        promoNbOnlyBottomsheetBinding2.disableClickView.setClickable(true);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void enableUiInteraction() {
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding = this.binding;
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding2 = null;
        if (promoNbOnlyBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBinding = null;
        }
        promoNbOnlyBottomsheetBinding.disableClickView.setVisibility(8);
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding3 = this.binding;
        if (promoNbOnlyBottomsheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            promoNbOnlyBottomsheetBinding2 = promoNbOnlyBottomsheetBinding3;
        }
        promoNbOnlyBottomsheetBinding2.disableClickView.setClickable(false);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.promo_nb_only_bottomsheet;
    }

    public final void hideLoadingState() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) getMView().findViewById(R.id.ltv_loading);
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding = this.binding;
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding2 = null;
        if (promoNbOnlyBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBinding = null;
        }
        promoNbOnlyBottomsheetBinding.llApplyOffer.setBackgroundResource(R.drawable.promo_pay_button_click);
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.cancelAnimation();
        }
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding3 = this.binding;
        if (promoNbOnlyBottomsheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBinding3 = null;
        }
        promoNbOnlyBottomsheetBinding3.ltvLoading.setVisibility(8);
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding4 = this.binding;
        if (promoNbOnlyBottomsheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            promoNbOnlyBottomsheetBinding2 = promoNbOnlyBottomsheetBinding4;
        }
        promoNbOnlyBottomsheetBinding2.tvApplyOffer.setVisibility(0);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        PromoPayOptionAdapterParam.NetworkCallState networkCallState;
        PromoPayOptionAdapterParam promoPayOptionAdapterParam;
        GroupedMerchantPayOption merchantPayOption;
        ArrayList<PaymentModes> paymentModes;
        ArrayList<PromoPayOptionAdapterParam> arrayList;
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding = this.binding;
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding2 = null;
        if (promoNbOnlyBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBinding = null;
        }
        promoNbOnlyBottomsheetBinding.ivClose.setOnClickListener(this);
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding3 = this.binding;
        if (promoNbOnlyBottomsheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBinding3 = null;
        }
        promoNbOnlyBottomsheetBinding3.llApplyOffer.setOnClickListener(this);
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        CJPayMethodResponse cjPayMethodResponse = companion.getInstance().getCjPayMethodResponse();
        if ((cjPayMethodResponse != null ? cjPayMethodResponse.getBody() : null) == null) {
            dismiss();
            return;
        }
        CJPayMethodResponse cjPayMethodResponse2 = companion.getInstance().getCjPayMethodResponse();
        Intrinsics.checkNotNull(cjPayMethodResponse2);
        this.mAllBanksList = new ArrayList<>();
        this.mTopBanksList = new ArrayList<>();
        setAllBankListObserver();
        net.one97.paytm.nativesdk.common.model.Body body = cjPayMethodResponse2.getBody();
        if (body != null && (merchantPayOption = body.getMerchantPayOption()) != null && (paymentModes = merchantPayOption.getPaymentModes()) != null) {
            Iterator<PaymentModes> it2 = paymentModes.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                PaymentModes next = it2.next();
                if (StringsKt.equals("NET_BANKING", next.getPaymentMode(), true)) {
                    for (int i10 = 0; i10 < 5; i10++) {
                        if (i10 < next.getPayChannelOptions().size() && (arrayList = this.mTopBanksList) != null) {
                            PromoPayOptionAdapterParam promoPayOptionAdapterParam2 = new PromoPayOptionAdapterParam(1, next.getPayChannelOptions().get(i10));
                            promoPayOptionAdapterParam2.setMode(next.getPaymentMode());
                            arrayList.add(promoPayOptionAdapterParam2);
                        }
                    }
                    break;
                }
            }
        }
        ArrayList<PromoPayOptionAdapterParam> arrayList2 = this.mTopBanksList;
        if (arrayList2 != null && (promoPayOptionAdapterParam = arrayList2.get(0)) != null) {
            promoPayOptionAdapterParam.setSelected(true);
        }
        ArrayList<PromoPayOptionAdapterParam> arrayList3 = this.mTopBanksList;
        this.selectedBank = arrayList3 != null ? arrayList3.get(0) : null;
        ArrayList<PromoPayOptionAdapterParam> arrayList4 = this.mTopBanksList;
        if (arrayList4 == null || arrayList4.size() != 5) {
            TextView textView = (TextView) getMView().findViewById(R.id.tvSelectOtherBank);
            if (textView != null) {
                textView.setVisibility(8);
            }
            networkCallState = PromoPayOptionAdapterParam.NetworkCallState.Success;
        } else {
            TextView textView2 = (TextView) getMView().findViewById(R.id.tvSelectOtherBank);
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            networkCallState = PromoPayOptionAdapterParam.NetworkCallState.Default;
        }
        ArrayList<PromoPayOptionAdapterParam> arrayList5 = this.mAllBanksList;
        if (arrayList5 != null) {
            PromoPayOptionAdapterParam promoPayOptionAdapterParam3 = new PromoPayOptionAdapterParam(7, null);
            promoPayOptionAdapterParam3.setNbTopBankList(this.mTopBanksList);
            promoPayOptionAdapterParam3.setMode("NET_BANKING");
            promoPayOptionAdapterParam3.setSelected(true);
            promoPayOptionAdapterParam3.setNetworkCallState(networkCallState);
            arrayList5.add(promoPayOptionAdapterParam3);
        }
        ArrayList<PromoPayOptionAdapterParam> arrayList6 = this.mAllBanksList;
        this.selectedItem = arrayList6 != null ? arrayList6.get(0) : null;
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        ArrayList<PromoPayOptionAdapterParam> arrayList7 = this.mAllBanksList;
        Intrinsics.checkNotNull(arrayList7);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingProviderListner");
        this.mAllNetBankingAdapter = new PromoAllNetBankingAdapter(context, arrayList7, this, this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding4 = this.binding;
        if (promoNbOnlyBottomsheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBinding4 = null;
        }
        IndexFastScrollRecyclerView indexFastScrollRecyclerView = promoNbOnlyBottomsheetBinding4.rvBankList;
        if (indexFastScrollRecyclerView != null) {
            indexFastScrollRecyclerView.setLayoutManager(linearLayoutManager);
            indexFastScrollRecyclerView.setIndexTextSize(10);
            indexFastScrollRecyclerView.setIndexBarColor("?attr/surface1");
            indexFastScrollRecyclerView.setIndexBarCornerRadius(0);
            indexFastScrollRecyclerView.setTypeface(Typeface.SANS_SERIF);
            indexFastScrollRecyclerView.setIndexbarMargin(5.0f);
            indexFastScrollRecyclerView.setIndexbarWidth(40.0f);
            indexFastScrollRecyclerView.setIndexbarTopMargin(50.0f);
            indexFastScrollRecyclerView.setCustomIndexbarHeight(20.0f);
            indexFastScrollRecyclerView.setPreviewPadding(0);
            indexFastScrollRecyclerView.setIndexBarTextColor("?attr/textNeutralStrong");
            indexFastScrollRecyclerView.setIndexBarVisibility(true);
            indexFastScrollRecyclerView.setIndexBarHighLateTextVisibility(true);
            indexFastScrollRecyclerView.setAdapter(this.mAllNetBankingAdapter);
            indexFastScrollRecyclerView.addItemDecoration(new ItemDecorator());
        }
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding5 = this.binding;
        if (promoNbOnlyBottomsheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBinding5 = null;
        }
        promoNbOnlyBottomsheetBinding5.searchView.addTextChangedListener(new TextWatcher() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.nb.PromoNetBankingSheet.initView.4
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s10) {
                Intrinsics.checkNotNullParameter(s10, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s10, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence newText, int start, int before, int count) {
                PromoAllNetBankingAdapter promoAllNetBankingAdapter;
                Filter filter;
                Intrinsics.checkNotNullParameter(newText, "newText");
                PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding6 = null;
                if (TextUtils.isEmpty(newText)) {
                    PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding7 = PromoNetBankingSheet.this.binding;
                    if (promoNbOnlyBottomsheetBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        promoNbOnlyBottomsheetBinding6 = promoNbOnlyBottomsheetBinding7;
                    }
                    promoNbOnlyBottomsheetBinding6.imgEdtCross.setVisibility(8);
                } else {
                    PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding8 = PromoNetBankingSheet.this.binding;
                    if (promoNbOnlyBottomsheetBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        promoNbOnlyBottomsheetBinding6 = promoNbOnlyBottomsheetBinding8;
                    }
                    promoNbOnlyBottomsheetBinding6.imgEdtCross.setVisibility(0);
                }
                if (PromoNetBankingSheet.this.mAllNetBankingAdapter == null || (promoAllNetBankingAdapter = PromoNetBankingSheet.this.mAllNetBankingAdapter) == null || (filter = promoAllNetBankingAdapter.getFilter()) == null) {
                    return;
                }
                filter.filter(newText);
            }
        });
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding6 = this.binding;
        if (promoNbOnlyBottomsheetBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            promoNbOnlyBottomsheetBinding2 = promoNbOnlyBottomsheetBinding6;
        }
        promoNbOnlyBottomsheetBinding2.imgEdtCross.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.nb.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PromoNetBankingSheet.initView$lambda$4(this.njNibPNp, view);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        ArrayList<PromoPayOptionAdapterParam> masterList;
        ArrayList<PromoPayOptionAdapterParam> filteredList;
        ArrayList<PromoPayOptionAdapterParam> masterList2;
        ArrayList<PromoPayOptionAdapterParam> filteredList2;
        PromoPayOptionAdapterParam promoPayOptionAdapterParam;
        PromoPayOptionAdapterParam promoPayOptionAdapterParam2;
        String channelCode;
        ArrayList<PromoPayOptionAdapterParam> filteredList3;
        PromoPayOptionAdapterParam promoPayOptionAdapterParam3;
        PromoPayOptionAdapterParam promoPayOptionAdapterParam4;
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding = null;
        promoPayOptionAdapterParam = null;
        PromoPayOptionAdapterParam promoPayOptionAdapterParam5 = null;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = R.id.ivClose;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            dismiss();
            return;
        }
        int i11 = R.id.topBanksContainer;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            Object tag = v10.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) tag).intValue();
            ArrayList<PromoPayOptionAdapterParam> arrayList = this.mTopBanksList;
            if (((arrayList == null || (promoPayOptionAdapterParam4 = arrayList.get(iIntValue)) == null) ? null : promoPayOptionAdapterParam4.getData()) != null) {
                ArrayList<PromoPayOptionAdapterParam> arrayList2 = this.mTopBanksList;
                Integer numValueOf2 = arrayList2 != null ? Integer.valueOf(arrayList2.size()) : null;
                Intrinsics.checkNotNull(numValueOf2);
                int iIntValue2 = numValueOf2.intValue();
                int i12 = 0;
                while (i12 < iIntValue2) {
                    ArrayList<PromoPayOptionAdapterParam> arrayList3 = this.mTopBanksList;
                    if (arrayList3 != null && (promoPayOptionAdapterParam3 = arrayList3.get(i12)) != null) {
                        promoPayOptionAdapterParam3.setSelected(i12 == iIntValue);
                    }
                    i12++;
                }
                ArrayList<PromoPayOptionAdapterParam> arrayList4 = this.mTopBanksList;
                this.selectedBank = arrayList4 != null ? arrayList4.get(iIntValue) : null;
            }
            this.selectedPosition = 0;
            this.prevSelectedItem = this.selectedItem;
            ArrayList<PromoPayOptionAdapterParam> arrayList5 = this.mAllBanksList;
            this.selectedItem = arrayList5 != null ? arrayList5.get(0) : null;
            PromoPayOptionAdapterParam promoPayOptionAdapterParam6 = this.prevSelectedItem;
            if (promoPayOptionAdapterParam6 != null) {
                promoPayOptionAdapterParam6.setPromoErrorMessage(null);
            }
            PromoPayOptionAdapterParam promoPayOptionAdapterParam7 = this.prevSelectedItem;
            if (promoPayOptionAdapterParam7 != null) {
                promoPayOptionAdapterParam7.setSelected(false);
            }
            PromoPayOptionAdapterParam promoPayOptionAdapterParam8 = this.selectedItem;
            if (promoPayOptionAdapterParam8 != null) {
                promoPayOptionAdapterParam8.setSelected(true);
            }
            notifyItemChanged();
            return;
        }
        int i13 = R.id.nbItemParent;
        if (numValueOf != null && numValueOf.intValue() == i13) {
            Object tag2 = v10.getTag();
            Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type kotlin.Int");
            this.selectedPosition = ((Integer) tag2).intValue();
            PromoPayOptionAdapterParam promoPayOptionAdapterParam9 = this.selectedItem;
            this.prevSelectedItem = promoPayOptionAdapterParam9;
            if (promoPayOptionAdapterParam9 != null) {
                promoPayOptionAdapterParam9.setSelected(false);
            }
            PromoPayOptionAdapterParam promoPayOptionAdapterParam10 = this.prevSelectedItem;
            if (promoPayOptionAdapterParam10 != null) {
                promoPayOptionAdapterParam10.setPromoErrorMessage(null);
            }
            PromoAllNetBankingAdapter promoAllNetBankingAdapter = this.mAllNetBankingAdapter;
            if (promoAllNetBankingAdapter != null && (filteredList3 = promoAllNetBankingAdapter.getFilteredList()) != null) {
                promoPayOptionAdapterParam5 = filteredList3.get(this.selectedPosition);
            }
            this.selectedItem = promoPayOptionAdapterParam5;
            if (promoPayOptionAdapterParam5 != null) {
                promoPayOptionAdapterParam5.setSelected(true);
            }
            this.selectedBank = this.selectedItem;
            notifyItemChanged();
            scrollRecyclerView();
            return;
        }
        int i14 = R.id.llApplyOffer;
        if (numValueOf != null && numValueOf.intValue() == i14) {
            if (!NetworkUrlUtils.isNetworkAvailable(getContext())) {
                Toast.makeText(getContext(), getString(R.string.pg_no_internet), 0).show();
                return;
            }
            PromoPayOptionAdapterParam promoPayOptionAdapterParam11 = this.selectedBank;
            if ((promoPayOptionAdapterParam11 != null ? promoPayOptionAdapterParam11.getData() : null) instanceof PayChannelOptions) {
                PromoPayOptionAdapterParam promoPayOptionAdapterParam12 = this.selectedBank;
                BaseDataModel data = promoPayOptionAdapterParam12 != null ? promoPayOptionAdapterParam12.getData() : null;
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.PayChannelOptions");
                channelCode = ((PayChannelOptions) data).getChannelCode();
            } else {
                PromoPayOptionAdapterParam promoPayOptionAdapterParam13 = this.selectedBank;
                if ((promoPayOptionAdapterParam13 != null ? promoPayOptionAdapterParam13.getData() : null) instanceof PayChannelOptions) {
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam14 = this.selectedBank;
                    BaseDataModel data2 = promoPayOptionAdapterParam14 != null ? promoPayOptionAdapterParam14.getData() : null;
                    Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.PayChannelOptions");
                    channelCode = ((PayChannelOptions) data2).getChannelCode();
                } else {
                    channelCode = null;
                }
            }
            ArrayList<PaymentIntent> arrayList6 = new ArrayList<>();
            PaymentIntent paymentIntent = new PaymentIntent();
            PromoHelper.Companion companion = PromoHelper.INSTANCE;
            paymentIntent.setTxnAmount(companion.getInstance().getAmount());
            PromoPayOptionAdapterParam promoPayOptionAdapterParam15 = this.selectedBank;
            paymentIntent.setMode(promoPayOptionAdapterParam15 != null ? promoPayOptionAdapterParam15.getMode() : null);
            paymentIntent.setBanks(new ArrayList<>());
            paymentIntent.getBanks().add(channelCode);
            arrayList6.add(paymentIntent);
            scrollRecyclerView();
            showLoadingState();
            disableUiInteraction();
            PromoHelper companion2 = companion.getInstance();
            PromoPayOptionAdapterParam promoPayOptionAdapterParam16 = this.selectedBank;
            Intrinsics.checkNotNull(promoPayOptionAdapterParam16);
            companion2.onPaymentModeSelected(arrayList6, promoPayOptionAdapterParam16);
            return;
        }
        int i15 = R.id.tvSelectOtherBank;
        if (numValueOf != null && numValueOf.intValue() == i15) {
            if (!NetworkUrlUtils.isNetworkAvailable(getContext())) {
                Toast.makeText(getContext(), getString(R.string.pg_no_internet), 0).show();
                return;
            }
            PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding2 = this.binding;
            if (promoNbOnlyBottomsheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                promoNbOnlyBottomsheetBinding2 = null;
            }
            promoNbOnlyBottomsheetBinding2.nbLoadingView.setVisibility(0);
            PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding3 = this.binding;
            if (promoNbOnlyBottomsheetBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                promoNbOnlyBottomsheetBinding3 = null;
            }
            promoNbOnlyBottomsheetBinding3.searchBar.setVisibility(0);
            getAllBankList();
            v10.setVisibility(8);
            ArrayList<PromoPayOptionAdapterParam> arrayList7 = this.mAllBanksList;
            if (arrayList7 != null && (promoPayOptionAdapterParam2 = arrayList7.get(0)) != null) {
                promoPayOptionAdapterParam2.setPromoErrorMessage(null);
            }
            ArrayList<PromoPayOptionAdapterParam> arrayList8 = this.mAllBanksList;
            if (arrayList8 != null && (promoPayOptionAdapterParam = arrayList8.get(0)) != null) {
                promoPayOptionAdapterParam.setNetworkCallState(PromoPayOptionAdapterParam.NetworkCallState.Processing);
            }
            PromoPayOptionAdapterParam promoPayOptionAdapterParam17 = new PromoPayOptionAdapterParam(9, null);
            PromoAllNetBankingAdapter promoAllNetBankingAdapter2 = this.mAllNetBankingAdapter;
            if (promoAllNetBankingAdapter2 != null && (filteredList2 = promoAllNetBankingAdapter2.getFilteredList()) != null) {
                filteredList2.add(promoPayOptionAdapterParam17);
            }
            PromoAllNetBankingAdapter promoAllNetBankingAdapter3 = this.mAllNetBankingAdapter;
            if (promoAllNetBankingAdapter3 != null && (masterList2 = promoAllNetBankingAdapter3.getMasterList()) != null) {
                masterList2.add(promoPayOptionAdapterParam17);
            }
            PromoAllNetBankingAdapter promoAllNetBankingAdapter4 = this.mAllNetBankingAdapter;
            if (promoAllNetBankingAdapter4 != null) {
                promoAllNetBankingAdapter4.notifyItemChanged(0);
                return;
            }
            return;
        }
        int i16 = R.id.llRetryOptions;
        if (numValueOf != null && numValueOf.intValue() == i16) {
            if (!NetworkUrlUtils.isNetworkAvailable(getContext())) {
                Toast.makeText(getContext(), getString(R.string.pg_no_internet), 0).show();
                return;
            }
            PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding4 = this.binding;
            if (promoNbOnlyBottomsheetBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                promoNbOnlyBottomsheetBinding4 = null;
            }
            promoNbOnlyBottomsheetBinding4.listEmptyLayoutContainer.getRoot().setVisibility(8);
            PromoAllNetBankingAdapter promoAllNetBankingAdapter5 = this.mAllNetBankingAdapter;
            if (promoAllNetBankingAdapter5 != null && (filteredList = promoAllNetBankingAdapter5.getFilteredList()) != null) {
                PromoAllNetBankingAdapter promoAllNetBankingAdapter6 = this.mAllNetBankingAdapter;
                ArrayList<PromoPayOptionAdapterParam> filteredList4 = promoAllNetBankingAdapter6 != null ? promoAllNetBankingAdapter6.getFilteredList() : null;
                Intrinsics.checkNotNull(filteredList4);
                filteredList.remove(filteredList4.size() - 1);
            }
            PromoAllNetBankingAdapter promoAllNetBankingAdapter7 = this.mAllNetBankingAdapter;
            if (promoAllNetBankingAdapter7 != null && (masterList = promoAllNetBankingAdapter7.getMasterList()) != null) {
                PromoAllNetBankingAdapter promoAllNetBankingAdapter8 = this.mAllNetBankingAdapter;
                ArrayList<PromoPayOptionAdapterParam> masterList3 = promoAllNetBankingAdapter8 != null ? promoAllNetBankingAdapter8.getMasterList() : null;
                Intrinsics.checkNotNull(masterList3);
                masterList.remove(masterList3.size() - 1);
            }
            PromoAllNetBankingAdapter promoAllNetBankingAdapter9 = this.mAllNetBankingAdapter;
            if (promoAllNetBankingAdapter9 != null) {
                promoAllNetBankingAdapter9.notifyDataSetChanged();
            }
            PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding5 = this.binding;
            if (promoNbOnlyBottomsheetBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                promoNbOnlyBottomsheetBinding5 = null;
            }
            promoNbOnlyBottomsheetBinding5.pbProgress.setVisibility(0);
            PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding6 = this.binding;
            if (promoNbOnlyBottomsheetBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                promoNbOnlyBottomsheetBinding = promoNbOnlyBottomsheetBinding6;
            }
            promoNbOnlyBottomsheetBinding.nbLoadingView.setVisibility(0);
            getAllBankList();
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.view.BasePromoPayOptionSheet, net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        NativeSDKRepository.INSTANCE.init(getContext(), true);
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        companion.getInstance().addVerifyPromoObserver(this);
        MerchantBL.getMerchantInstance().setSsoToken(companion.getInstance().getSsoToken());
        MerchantBL.getMerchantInstance().setMid(companion.getInstance().getMid());
        Utility utility = Utility.INSTANCE;
        utility.sendBankOffersEvent(getContext(), utility.getBankOfferEventParams(Utility.EVENT_CATEGORY_BANKOFFER, Utility.ACTION_SAVEDINSTRUMENT_LOADED, "netbanking", companion.getInstance().getVerticalName()));
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBindingBind = PromoNbOnlyBottomsheetBinding.bind(SdkThemeUtils.inflateSafely(contextRequireContext, R.layout.promo_nb_only_bottomsheet, container, false));
        this.binding = promoNbOnlyBottomsheetBindingBind;
        if (promoNbOnlyBottomsheetBindingBind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBindingBind = null;
        }
        setMView(promoNbOnlyBottomsheetBindingBind.getRoot());
        return getMView();
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingProviderListner
    public void onEmptyList(boolean isFromFilter) {
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding = this.binding;
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding2 = null;
        if (promoNbOnlyBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBinding = null;
        }
        promoNbOnlyBottomsheetBinding.nbLoadingView.setVisibility(0);
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding3 = this.binding;
        if (promoNbOnlyBottomsheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBinding3 = null;
        }
        promoNbOnlyBottomsheetBinding3.pbProgress.setVisibility(8);
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding4 = this.binding;
        if (promoNbOnlyBottomsheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            promoNbOnlyBottomsheetBinding2 = promoNbOnlyBottomsheetBinding4;
        }
        promoNbOnlyBottomsheetBinding2.listEmptyLayoutContainer.getRoot().setVisibility(0);
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingProviderListner
    public void onListUpdate(List<? extends SectionWrapper> filteredIndexList) {
        Intrinsics.checkNotNullParameter(filteredIndexList, "filteredIndexList");
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingProviderListner
    public void onNonEmptyList() {
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding = this.binding;
        if (promoNbOnlyBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBinding = null;
        }
        promoNbOnlyBottomsheetBinding.nbLoadingView.setVisibility(4);
    }

    @Override // net.one97.paytm.nativesdk.app.VerifyPromoResultListener
    public void onNonPromoError(String errorMessage) {
        onVerifyPromoError(errorMessage);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001b  */
    @Override // net.one97.paytm.nativesdk.app.VerifyPromoResultListener
    public void onVerifyPromoError(String errorMessage) {
        hideLoadingState();
        enableUiInteraction();
        PromoPayOptionAdapterParam promoPayOptionAdapterParam = this.selectedItem;
        if (promoPayOptionAdapterParam != null) {
            if (errorMessage == null) {
                errorMessage = getString(R.string.pg_default_promo_payoption_error_msg);
                Intrinsics.checkNotNullExpressionValue(errorMessage, "getString(...)");
            } else {
                if (errorMessage.length() == 0) {
                    errorMessage = null;
                }
                if (errorMessage == null) {
                    errorMessage = getString(R.string.pg_default_promo_payoption_error_msg);
                    Intrinsics.checkNotNullExpressionValue(errorMessage, "getString(...)");
                }
            }
            promoPayOptionAdapterParam.setPromoErrorMessage(errorMessage);
        }
        PromoAllNetBankingAdapter promoAllNetBankingAdapter = this.mAllNetBankingAdapter;
        if (promoAllNetBankingAdapter != null) {
            promoAllNetBankingAdapter.notifyItemChanged(this.selectedPosition);
        }
        scrollRecyclerView();
    }

    @Override // net.one97.paytm.nativesdk.app.VerifyPromoResultListener
    public void onVerifyPromoNetworkError(PaytmSDKRequestClient.ApiResponseError error) {
        onVerifyPromoError(error != null ? error.getErrorMsg() : null, error != null ? error.isClosePgWithoutError() : false);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003b  */
    @Override // net.one97.paytm.nativesdk.app.VerifyPromoResultListener
    public void onVerifyPromoSuccess(CJPayMethodResponse cjPayMethodResponse, boolean isOfferApplied, PaytmSDKRequestClient.VerifyResponseData data) {
        applyOffer();
        if ((data != null ? data.getConvFeeResponse() : null) != null) {
            PromoHelper.Companion companion = PromoHelper.INSTANCE;
            if (companion.getInstance().getPaymentIntent() != null) {
                ConvenienceFeeOrController companion2 = ConvenienceFeeOrController.INSTANCE.getInstance();
                PaytmSDKRequestClient.ConvFeeResponse convFeeResponse = data.getConvFeeResponse();
                Intrinsics.checkNotNullExpressionValue(convFeeResponse, "getConvFeeResponse(...)");
                ArrayList<PaymentIntent> paymentIntent = companion.getInstance().getPaymentIntent();
                Intrinsics.checkNotNull(paymentIntent);
                companion2.setConvFeeResponse(convFeeResponse, paymentIntent, data.getVerifyModel());
            } else {
                ConvenienceFeeOrController.INSTANCE.getInstance().resetConvenienceFee();
            }
        } else {
            ConvenienceFeeOrController.INSTANCE.getInstance().resetConvenienceFee();
        }
        Utility utility = Utility.INSTANCE;
        utility.sendBankOffersEvent(getContext(), utility.getBankOfferEventParams(Utility.EVENT_CATEGORY_BANKOFFER, Utility.ACTION_APPLY_OFFER_CLICK, "NET_BANKING", "", "successful", ""));
    }

    public final void showLoadingState() {
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding = this.binding;
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding2 = null;
        if (promoNbOnlyBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBinding = null;
        }
        LottieAnimationView ltvLoading = promoNbOnlyBottomsheetBinding.ltvLoading;
        Intrinsics.checkNotNullExpressionValue(ltvLoading, "ltvLoading");
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding3 = this.binding;
        if (promoNbOnlyBottomsheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBinding3 = null;
        }
        promoNbOnlyBottomsheetBinding3.llApplyOffer.setBackgroundResource(R.drawable.promo_pay_button_loading);
        ltvLoading.setVisibility(0);
        ltvLoading.setAnimation("Payments-Loader.json");
        ltvLoading.loop(true);
        ltvLoading.playAnimation();
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding4 = this.binding;
        if (promoNbOnlyBottomsheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoNbOnlyBottomsheetBinding4 = null;
        }
        promoNbOnlyBottomsheetBinding4.ltvLoading.setVisibility(0);
        PromoNbOnlyBottomsheetBinding promoNbOnlyBottomsheetBinding5 = this.binding;
        if (promoNbOnlyBottomsheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            promoNbOnlyBottomsheetBinding2 = promoNbOnlyBottomsheetBinding5;
        }
        promoNbOnlyBottomsheetBinding2.tvApplyOffer.setVisibility(8);
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.view.BasePromoPayOptionSheet
    public PromoPayOptionViewModel getViewModel() {
        FragmentActivity activity = getActivity();
        Application application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application);
        return new PromoPayOptionViewModel(application);
    }

    private final void onVerifyPromoError(String errorMessage, boolean closePGWithoutError) {
        if (closePGWithoutError) {
            hideLoadingState();
            enableUiInteraction();
            dismissAllowingStateLoss();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        onVerifyPromoError(errorMessage);
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingProviderListner
    public void onNetBankingListReceived(NbPayOption merchantPayMethod) {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.NetworkUnavailable
    public void onNetworkUnavailable(Request<?> request) {
    }
}
