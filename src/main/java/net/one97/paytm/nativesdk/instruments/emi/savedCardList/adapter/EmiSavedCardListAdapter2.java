package net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.utility.imagelib.VVpVRy;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.WebViewActivity;
import net.one97.paytm.nativesdk.common.Requester.APIReqtGenerator;
import net.one97.paytm.nativesdk.common.listeners.OnKfsClickListener;
import net.one97.paytm.nativesdk.common.model.CardDetails;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.databinding.LayoutAddNewCardBinding;
import net.one97.paytm.nativesdk.databinding.LayoutEmiSavedCardList2Binding;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.instruments.emi.view.EmiProceedButton;
import net.one97.paytm.nativesdk.instruments.emi.view.LoanBreakupView;
import net.one97.paytm.nativesdk.instruments.savedCard.view.CvvLessKnowMoreView;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.paytm.nativesdk.widget.RoboTextView;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\b\u0007\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,-.+B+\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010!\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010*¨\u0006/"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem;", "items", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2$OnItemClickListener;", "itemClickListener", "Ljava/util/function/Consumer;", "", "onEffectivePriceClick", "<init>", "(Ljava/util/List;Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2$OnItemClickListener;Ljava/util/function/Consumer;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;I)V", "getItemViewType", "(I)I", BaseViewModel.PaymentType.CARD, "startConvFeeLoader", "(Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem;)V", "stopConvFeeLoader", "", "convenienceFee", "setConvenienceFee", "(Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem;D)V", "", "errorFetchingConvFee", "(Ljava/lang/Object;)V", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2$OnItemClickListener;", "Ljava/util/function/Consumer;", "Companion", "EmiSavedCardListViewHolder2", "EmiAddNewCardViewHolder", "OnItemClickListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmiSavedCardListAdapter2 extends RecyclerView.GU39Hcg {
    private static final String TAG = "EmiSavedCardListAdapter2";
    private final OnItemClickListener itemClickListener;
    private final List<BankFlowCardListItem> items;
    private final Consumer<Integer> onEffectivePriceClick;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2$EmiAddNewCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/paytm/nativesdk/databinding/LayoutAddNewCardBinding;", "binding", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2$OnItemClickListener;", "itemClickListener", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2;Lnet/one97/paytm/nativesdk/databinding/LayoutAddNewCardBinding;Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2$OnItemClickListener;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class EmiAddNewCardViewHolder extends RecyclerView.GMtmhHQ {
        final /* synthetic */ EmiSavedCardListAdapter2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmiAddNewCardViewHolder(EmiSavedCardListAdapter2 emiSavedCardListAdapter2, LayoutAddNewCardBinding binding, final OnItemClickListener itemClickListener) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
            this.this$0 = emiSavedCardListAdapter2;
            binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EmiSavedCardListAdapter2.EmiAddNewCardViewHolder._init_$lambda$0(itemClickListener, this, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(OnItemClickListener onItemClickListener, EmiAddNewCardViewHolder emiAddNewCardViewHolder, View view) {
            onItemClickListener.onItemClicked(emiAddNewCardViewHolder.getAdapterPosition());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0004\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001e¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2$EmiSavedCardListViewHolder2;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/paytm/nativesdk/databinding/LayoutEmiSavedCardList2Binding;", "viewBinding", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2$OnItemClickListener;", "itemClickListener", "Ljava/util/function/Consumer;", "", "onEffectivePriceClickListener", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2;Lnet/one97/paytm/nativesdk/databinding/LayoutEmiSavedCardList2Binding;Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2$OnItemClickListener;Ljava/util/function/Consumer;)V", "Landroid/content/Context;", "context", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem$EmiSavedCardListItem;", TooltipItemAddressModel.TYPE_ITEM, "", "setShowKfs", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem$EmiSavedCardListItem;)V", "", "bankLogo", "channelCode", "issuingBank", "loadImages", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seedData", "(Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem$EmiSavedCardListItem;)V", "Lnet/one97/paytm/nativesdk/databinding/LayoutEmiSavedCardList2Binding;", "getViewBinding", "()Lnet/one97/paytm/nativesdk/databinding/LayoutEmiSavedCardList2Binding;", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2$OnItemClickListener;", "Ljava/util/function/Consumer;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class EmiSavedCardListViewHolder2 extends RecyclerView.GMtmhHQ {
        private final OnItemClickListener itemClickListener;
        private final Consumer<Integer> onEffectivePriceClickListener;
        final /* synthetic */ EmiSavedCardListAdapter2 this$0;
        private final LayoutEmiSavedCardList2Binding viewBinding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmiSavedCardListViewHolder2(EmiSavedCardListAdapter2 emiSavedCardListAdapter2, LayoutEmiSavedCardList2Binding viewBinding, OnItemClickListener itemClickListener, Consumer<Integer> onEffectivePriceClickListener) {
            super(viewBinding.getRoot());
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
            Intrinsics.checkNotNullParameter(onEffectivePriceClickListener, "onEffectivePriceClickListener");
            this.this$0 = emiSavedCardListAdapter2;
            this.viewBinding = viewBinding;
            this.itemClickListener = itemClickListener;
            this.onEffectivePriceClickListener = onEffectivePriceClickListener;
            ConstraintLayout clSavedCardDetail = viewBinding.clSavedCardDetail;
            Intrinsics.checkNotNullExpressionValue(clSavedCardDetail, "clSavedCardDetail");
            ExtensionsKt.setSafeOnClickListener(clSavedCardDetail, new Function1() { // from class: net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EmiSavedCardListAdapter2.EmiSavedCardListViewHolder2._init_$lambda$0(this.njNibPNp, (View) obj);
                }
            });
            viewBinding.emiProceedButton.setEmiProceedOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EmiSavedCardListAdapter2.EmiSavedCardListViewHolder2._init_$lambda$1(this.njNibPNp, view);
                }
            });
            viewBinding.loanBreakupView.setLoanBreakupViewInfoOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.N1vNRFSd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EmiSavedCardListAdapter2.EmiSavedCardListViewHolder2._init_$lambda$2(this.njNibPNp, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$0(EmiSavedCardListViewHolder2 emiSavedCardListViewHolder2, View it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            emiSavedCardListViewHolder2.itemClickListener.onItemClicked(emiSavedCardListViewHolder2.getAdapterPosition());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(EmiSavedCardListViewHolder2 emiSavedCardListViewHolder2, View view) {
            emiSavedCardListViewHolder2.itemClickListener.onProceedButtonClicked(emiSavedCardListViewHolder2.getAdapterPosition());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$2(EmiSavedCardListViewHolder2 emiSavedCardListViewHolder2, View view) {
            emiSavedCardListViewHolder2.onEffectivePriceClickListener.accept(Integer.valueOf(emiSavedCardListViewHolder2.getAdapterPosition()));
        }

        private final void loadImages(Context context, String bankLogo, String channelCode, String issuingBank) {
            if (channelCode != null) {
                VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), Integer.valueOf(CardEmiUtils.getCardImage(channelCode)), null, 2, null).ivfTYNl(B7.AAnYcst.ALL).ivfTYNl(B7.AAnYcst.AUTOMATIC), this.viewBinding.ivSavedCardLogo, null, 2, null);
            }
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), bankLogo, null, 2, null), issuingBank != null ? NetworkUrlUtils.generateUrlForSavedInstruments(issuingBank) : bankLogo, null, 2, null);
            int i10 = R.drawable.ic_bank_default_icon;
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.zPJpxWz(Integer.valueOf(i10)).aB0u11(Integer.valueOf(i10)).ivfTYNl(B7.AAnYcst.AUTOMATIC), this.viewBinding.ivBankLogo, null, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void seedData$lambda$3(EmiSavedCardListViewHolder2 emiSavedCardListViewHolder2, BankFlowCardListItem.EmiSavedCardListItem emiSavedCardListItem) {
            OnItemClickListener onItemClickListener = emiSavedCardListViewHolder2.itemClickListener;
            EmiDetailsModel emiDetailsModel = emiSavedCardListItem.getEmiDetailsModel();
            Intrinsics.checkNotNull(emiDetailsModel);
            double payableAmount = emiDetailsModel.getPayableAmount();
            EmiDetailsModel emiDetailsModel2 = emiSavedCardListItem.getEmiDetailsModel();
            Intrinsics.checkNotNull(emiDetailsModel2);
            onItemClickListener.fetchConvFee(emiSavedCardListItem, payableAmount, emiDetailsModel2.getUnifiedOffersBody());
        }

        private final void setShowKfs(final Context context, final BankFlowCardListItem.EmiSavedCardListItem item) {
            final EmiDetailsModel emiDetailsModel = item.getEmiDetailsModel();
            Intrinsics.checkNotNull(emiDetailsModel);
            if (!emiDetailsModel.getShowKfsLink()) {
                this.viewBinding.tvKfsText2.setVisibility(8);
                return;
            }
            final boolean showLendingConsent = emiDetailsModel.getShowLendingConsent();
            if (!item.getIsKfsShown()) {
                this.viewBinding.emiProceedButton.disableButton();
            }
            this.viewBinding.tvKfsText2.setVisibility(0);
            final String strValueOf = String.valueOf(emiDetailsModel.getLoanAmount());
            this.viewBinding.tvKfsText2.setText(ViewKeyboardUtils.getKfsSpannableString(showLendingConsent, context, new OnKfsClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.EmiSavedCardListAdapter2$EmiSavedCardListViewHolder2$setShowKfs$kfsCharSequence$1
                @Override // net.one97.paytm.nativesdk.common.listeners.OnKfsClickListener
                public void onKfsClicked() {
                    try {
                        String mid = MerchantBL.getMerchantInstance().getMid();
                        SavedInstruments savedInstruments = item.getSavedInstruments();
                        String issuingBank = null;
                        if ((savedInstruments != null ? savedInstruments.getIssuingBank() : null) != null) {
                            SavedInstruments savedInstruments2 = item.getSavedInstruments();
                            if (savedInstruments2 != null) {
                                issuingBank = savedInstruments2.getIssuingBank();
                            }
                        } else {
                            issuingBank = "";
                        }
                        String strCreateKfsRequestBody = APIReqtGenerator.createKfsRequestBody(mid, issuingBank, String.valueOf(emiDetailsModel.getInterval()), strValueOf, SDKUtils.getCurrentTokenType(), SDKUtils.getCurrentToken(), AmountFormatUtils.priceWithDecimal(emiDetailsModel.getTotalInterest()), showLendingConsent);
                        Intent intent = new Intent(context, (Class<?>) WebViewActivity.class);
                        intent.putExtra(Constants.WEB_URL, NativeSdkGtmLoader.getKfsUrl());
                        intent.putExtra(WebViewActivity.POST_DATA, strCreateKfsRequestBody);
                        intent.putExtra("show_cross_button", true);
                        context.startActivity(intent);
                        item.setKfsShown(true);
                        this.getViewBinding().emiProceedButton.enableButton();
                    } catch (UnsupportedEncodingException e10) {
                        LogUtility.printStackTrace("EmiSavedCardListAdapter2", e10);
                        item.setKfsShown(true);
                        this.getViewBinding().emiProceedButton.enableButton();
                    }
                }
            }));
            this.viewBinding.tvKfsText2.setMovementMethod(LinkMovementMethod.getInstance());
        }

        public final LayoutEmiSavedCardList2Binding getViewBinding() {
            return this.viewBinding;
        }

        public final void seedData(final BankFlowCardListItem.EmiSavedCardListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.viewBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            RoboTextView tvCvvLessText = this.viewBinding.tvCvvLessText;
            Intrinsics.checkNotNullExpressionValue(tvCvvLessText, "tvCvvLessText");
            ExtensionsKt.gone(tvCvvLessText);
            CvvLessKnowMoreView cvvLessKnowMore = this.viewBinding.cvvLessKnowMore;
            Intrinsics.checkNotNullExpressionValue(cvvLessKnowMore, "cvvLessKnowMore");
            ExtensionsKt.gone(cvvLessKnowMore);
            String string = context.getString(R.string.pg_emi_saved_card_list_card_number, item.getCardType(), item.getCardNumber());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.viewBinding.cardNumber.setText(string);
            this.viewBinding.tvBankName.setText(item.getBankName());
            this.viewBinding.tvKfsText2.setVisibility(8);
            String bankLogoUrl = item.getBankLogoUrl();
            SavedInstruments savedInstruments = item.getSavedInstruments();
            String channelCode = savedInstruments != null ? savedInstruments.getChannelCode() : null;
            SavedInstruments savedInstruments2 = item.getSavedInstruments();
            loadImages(context, bankLogoUrl, channelCode, savedInstruments2 != null ? savedInstruments2.getIssuingBank() : null);
            TextView tvConvFeeApplyLabel = this.viewBinding.tvConvFeeApplyLabel;
            Intrinsics.checkNotNullExpressionValue(tvConvFeeApplyLabel, "tvConvFeeApplyLabel");
            ExtensionsKt.gone(tvConvFeeApplyLabel);
            if (!item.getExpanded() || item.getEmiDetailsModel() == null) {
                LoanBreakupView loanBreakupView = this.viewBinding.loanBreakupView;
                Intrinsics.checkNotNullExpressionValue(loanBreakupView, "loanBreakupView");
                ExtensionsKt.gone(loanBreakupView);
                EmiProceedButton emiProceedButton = this.viewBinding.emiProceedButton;
                Intrinsics.checkNotNullExpressionValue(emiProceedButton, "emiProceedButton");
                ExtensionsKt.gone(emiProceedButton);
                TextView tvTnc = this.viewBinding.tvTnc;
                Intrinsics.checkNotNullExpressionValue(tvTnc, "tvTnc");
                ExtensionsKt.gone(tvTnc);
                if (!item.isCvvRequired()) {
                    RoboTextView tvCvvLessText2 = this.viewBinding.tvCvvLessText;
                    Intrinsics.checkNotNullExpressionValue(tvCvvLessText2, "tvCvvLessText");
                    ExtensionsKt.visible(tvCvvLessText2);
                }
                float rotation = this.viewBinding.ivArrowIcon.getRotation();
                this.viewBinding.ivArrowIcon.setContentDescription(SDKUtility.wordInAString(context.getString(R.string.pg_emi_accordian_arrow_down), "EMI"));
                if (rotation == 180.0f) {
                    this.viewBinding.ivArrowIcon.setRotation(0.0f);
                }
            } else {
                LoanBreakupView loanBreakupView2 = this.viewBinding.loanBreakupView;
                Intrinsics.checkNotNullExpressionValue(loanBreakupView2, "loanBreakupView");
                ExtensionsKt.visible(loanBreakupView2);
                EmiProceedButton emiProceedButton2 = this.viewBinding.emiProceedButton;
                Intrinsics.checkNotNullExpressionValue(emiProceedButton2, "emiProceedButton");
                ExtensionsKt.visible(emiProceedButton2);
                TextView tvTnc2 = this.viewBinding.tvTnc;
                Intrinsics.checkNotNullExpressionValue(tvTnc2, "tvTnc");
                ExtensionsKt.visible(tvTnc2);
                LoanBreakupView loanBreakupView3 = this.viewBinding.loanBreakupView;
                EmiDetailsModel emiDetailsModel = item.getEmiDetailsModel();
                Intrinsics.checkNotNull(emiDetailsModel);
                boolean z10 = !item.isCvvRequired();
                EmiDetailsModel emiDetailsModel2 = item.getEmiDetailsModel();
                Intrinsics.checkNotNull(emiDetailsModel2);
                LoanBreakupView.setData$default(loanBreakupView3, emiDetailsModel, z10, emiDetailsModel2.getConvFee(), 0.0d, 8, null);
                if (ConvenienceFeeController.INSTANCE.getInstance().isConvenienceFeeEnabled()) {
                    TextView tvConvFeeApplyLabel2 = this.viewBinding.tvConvFeeApplyLabel;
                    Intrinsics.checkNotNullExpressionValue(tvConvFeeApplyLabel2, "tvConvFeeApplyLabel");
                    ExtensionsKt.visible(tvConvFeeApplyLabel2);
                }
                if (!item.isCvvRequired()) {
                    CvvLessKnowMoreView cvvLessKnowMore2 = this.viewBinding.cvvLessKnowMore;
                    Intrinsics.checkNotNullExpressionValue(cvvLessKnowMore2, "cvvLessKnowMore");
                    ExtensionsKt.visible(cvvLessKnowMore2);
                }
                this.viewBinding.ivArrowIcon.setRotation(180.0f);
                this.viewBinding.ivArrowIcon.setContentDescription(SDKUtility.wordInAString(context.getString(R.string.pg_emi_accordian_arrow_up), "EMI"));
            }
            if (item.getShowProgress()) {
                FrameLayout loaderContainer = this.viewBinding.loaderContainer;
                Intrinsics.checkNotNullExpressionValue(loaderContainer, "loaderContainer");
                ExtensionsKt.visible(loaderContainer);
                LottieAnimationView lesclProgress = this.viewBinding.lesclProgress;
                Intrinsics.checkNotNullExpressionValue(lesclProgress, "lesclProgress");
                ExtensionsKt.startAnimation(lesclProgress);
            } else {
                FrameLayout loaderContainer2 = this.viewBinding.loaderContainer;
                Intrinsics.checkNotNullExpressionValue(loaderContainer2, "loaderContainer");
                ExtensionsKt.gone(loaderContainer2);
                LottieAnimationView lesclProgress2 = this.viewBinding.lesclProgress;
                Intrinsics.checkNotNullExpressionValue(lesclProgress2, "lesclProgress");
                ExtensionsKt.stopAnimation(lesclProgress2);
            }
            EmiDetailsModel emiDetailsModel3 = item.getEmiDetailsModel();
            Intrinsics.checkNotNull(emiDetailsModel3);
            if (emiDetailsModel3.isConvFeeFetching()) {
                this.viewBinding.emiProceedButton.startLoading();
            } else {
                this.viewBinding.emiProceedButton.stopLoading();
            }
            EmiDetailsModel emiDetailsModel4 = item.getEmiDetailsModel();
            Intrinsics.checkNotNull(emiDetailsModel4);
            if (emiDetailsModel4.isConvFeeError()) {
                this.viewBinding.emiProceedButton.disableButton();
            }
            if (item.getSavedInstruments() != null) {
                SavedInstruments savedInstruments3 = item.getSavedInstruments();
                Intrinsics.checkNotNull(savedInstruments3);
                CardDetails cardDetails = savedInstruments3.getCardDetails();
                Intrinsics.checkNotNull(cardDetails);
                if (!cardDetails.isCvvRequired()) {
                    if (item.getExpanded() && ConvenienceFeeController.INSTANCE.getInstance().isConvenienceFeeEnabled()) {
                        EmiDetailsModel emiDetailsModel5 = item.getEmiDetailsModel();
                        Intrinsics.checkNotNull(emiDetailsModel5);
                        if (!emiDetailsModel5.isConvFeeFetched()) {
                            EmiDetailsModel emiDetailsModel6 = item.getEmiDetailsModel();
                            Intrinsics.checkNotNull(emiDetailsModel6);
                            if (!emiDetailsModel6.isConvFeeFetching()) {
                                EmiDetailsModel emiDetailsModel7 = item.getEmiDetailsModel();
                                Intrinsics.checkNotNull(emiDetailsModel7);
                                if (!emiDetailsModel7.isConvFeeError()) {
                                    new Handler().post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.AAnYcst
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            EmiSavedCardListAdapter2.EmiSavedCardListViewHolder2.seedData$lambda$3(this.njNibPNp, item);
                                        }
                                    });
                                }
                            }
                        }
                    }
                    EmiDetailsModel emiDetailsModel8 = item.getEmiDetailsModel();
                    if (emiDetailsModel8 != null) {
                        this.viewBinding.emiProceedButton.setPayableAmount(emiDetailsModel8.getPayableAmount() + emiDetailsModel8.getConvFee() + VerticalFeeUtility.INSTANCE.getPlatformFee());
                    }
                    if (item.getExpanded() && item.getEmiDetailsModel() != null) {
                        setShowKfs(context, item);
                    }
                    EmiDetailsModel emiDetailsModel9 = item.getEmiDetailsModel();
                    Intrinsics.checkNotNull(emiDetailsModel9);
                    if (emiDetailsModel9.isConvFeeError()) {
                        EmiDetailsModel emiDetailsModel10 = item.getEmiDetailsModel();
                        Intrinsics.checkNotNull(emiDetailsModel10);
                        emiDetailsModel10.setConvFeeError(false);
                        return;
                    }
                    return;
                }
            }
            this.viewBinding.emiProceedButton.enableButton();
            EmiProceedButton emiProceedButton3 = this.viewBinding.emiProceedButton;
            String string2 = context.getString(R.string.pg_proceed_to_convert_to_emi);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            emiProceedButton3.setText(string2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2$OnItemClickListener;", "", "onItemClicked", "", "position", "", "fetchConvFee", BaseViewModel.PaymentType.CARD, "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem;", "finalTxnAmount", "", "unifiedOfferBody", "Lnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;", "onProceedButtonClicked", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnItemClickListener {
        void fetchConvFee(BankFlowCardListItem card, double finalTxnAmount, UnifiedOfferBody unifiedOfferBody);

        void onItemClicked(int position);

        void onProceedButtonClicked(int position);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EmiSavedCardListAdapter2(List<? extends BankFlowCardListItem> items, OnItemClickListener itemClickListener, Consumer<Integer> onEffectivePriceClick) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        Intrinsics.checkNotNullParameter(onEffectivePriceClick, "onEffectivePriceClick");
        this.items = items;
        this.itemClickListener = itemClickListener;
        this.onEffectivePriceClick = onEffectivePriceClick;
    }

    public final void errorFetchingConvFee(Object card) {
        int iIndexOf;
        if (card == null || (iIndexOf = CollectionsKt.indexOf((List<? extends Object>) this.items, card)) == -1) {
            return;
        }
        if (this.items.get(iIndexOf) instanceof BankFlowCardListItem.EmiSavedCardListItem) {
            BankFlowCardListItem bankFlowCardListItem = this.items.get(iIndexOf);
            Intrinsics.checkNotNull(bankFlowCardListItem, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem.EmiSavedCardListItem");
            EmiDetailsModel emiDetailsModel = ((BankFlowCardListItem.EmiSavedCardListItem) bankFlowCardListItem).getEmiDetailsModel();
            if (emiDetailsModel != null) {
                emiDetailsModel.setConvFeeError(true);
            }
        }
        notifyItemChanged(iIndexOf);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int position) {
        return this.items.get(position) instanceof BankFlowCardListItem.EmiSavedCardListItem ? 1 : 2;
    }

    public final List<BankFlowCardListItem> getItems() {
        return this.items;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof EmiSavedCardListViewHolder2) {
            BankFlowCardListItem bankFlowCardListItem = this.items.get(position);
            Intrinsics.checkNotNull(bankFlowCardListItem, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem.EmiSavedCardListItem");
            ((EmiSavedCardListViewHolder2) holder).seedData((BankFlowCardListItem.EmiSavedCardListItem) bankFlowCardListItem);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            VI3TfJlk vI3TfJlkOZ7qYn = W7Cnq5.oZ7qYn(LayoutInflater.from(parent.getContext()), R.layout.layout_emi_saved_card_list_2, parent, false);
            Intrinsics.checkNotNullExpressionValue(vI3TfJlkOZ7qYn, "inflate(...)");
            return new EmiSavedCardListViewHolder2(this, (LayoutEmiSavedCardList2Binding) vI3TfJlkOZ7qYn, this.itemClickListener, this.onEffectivePriceClick);
        }
        VI3TfJlk vI3TfJlkOZ7qYn2 = W7Cnq5.oZ7qYn(LayoutInflater.from(parent.getContext()), R.layout.layout_add_new_card, parent, false);
        Intrinsics.checkNotNullExpressionValue(vI3TfJlkOZ7qYn2, "inflate(...)");
        return new EmiAddNewCardViewHolder(this, (LayoutAddNewCardBinding) vI3TfJlkOZ7qYn2, this.itemClickListener);
    }

    public final void setConvenienceFee(BankFlowCardListItem card, double convenienceFee) {
        int iIndexOf;
        if (card == null || (iIndexOf = this.items.indexOf(card)) == -1 || !(this.items.get(iIndexOf) instanceof BankFlowCardListItem.EmiSavedCardListItem)) {
            return;
        }
        BankFlowCardListItem bankFlowCardListItem = this.items.get(iIndexOf);
        Intrinsics.checkNotNull(bankFlowCardListItem, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem.EmiSavedCardListItem");
        EmiDetailsModel emiDetailsModel = ((BankFlowCardListItem.EmiSavedCardListItem) bankFlowCardListItem).getEmiDetailsModel();
        if (emiDetailsModel != null) {
            emiDetailsModel.setConvFee(convenienceFee);
        }
        if (emiDetailsModel != null) {
            emiDetailsModel.setConvFeeFetched(true);
        }
        notifyItemChanged(iIndexOf);
    }

    public final void startConvFeeLoader(BankFlowCardListItem card) {
        int iIndexOf;
        if (card == null || (iIndexOf = this.items.indexOf(card)) == -1 || !(this.items.get(iIndexOf) instanceof BankFlowCardListItem.EmiSavedCardListItem)) {
            return;
        }
        BankFlowCardListItem bankFlowCardListItem = this.items.get(iIndexOf);
        Intrinsics.checkNotNull(bankFlowCardListItem, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem.EmiSavedCardListItem");
        EmiDetailsModel emiDetailsModel = ((BankFlowCardListItem.EmiSavedCardListItem) bankFlowCardListItem).getEmiDetailsModel();
        if (emiDetailsModel != null) {
            emiDetailsModel.setConvFeeFetching(true);
        }
        notifyItemChanged(iIndexOf);
    }

    public final void stopConvFeeLoader(BankFlowCardListItem card) {
        int iIndexOf;
        if (card == null || (iIndexOf = this.items.indexOf(card)) == -1 || !(this.items.get(iIndexOf) instanceof BankFlowCardListItem.EmiSavedCardListItem)) {
            return;
        }
        BankFlowCardListItem bankFlowCardListItem = this.items.get(iIndexOf);
        Intrinsics.checkNotNull(bankFlowCardListItem, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem.EmiSavedCardListItem");
        EmiDetailsModel emiDetailsModel = ((BankFlowCardListItem.EmiSavedCardListItem) bankFlowCardListItem).getEmiDetailsModel();
        if (emiDetailsModel != null) {
            emiDetailsModel.setConvFeeFetching(false);
        }
        notifyItemChanged(iIndexOf);
    }
}
