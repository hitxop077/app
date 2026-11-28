package net.one97.paytm.nativesdk.orflow.transaction.savedvpa;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.common.model.MerchantDetails;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.dataSource.utils.PaymentUtility;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.nativesdk.orflow.promo.view.ViewType;
import net.one97.paytm.nativesdk.paymethods.model.PaytmAssistParams;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.DeeplinkInfo;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J5\u0010\u0018\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001a\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b)\u0010%R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060*8\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R\u0017\u00102\u001a\u0002018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R%\u00107\u001a\u0010\u0012\f\u0012\n 6*\u0004\u0018\u00010\u00040\u00040*8\u0006¢\u0006\f\n\u0004\b7\u0010,\u001a\u0004\b8\u0010.R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/transaction/savedvpa/BankOfferCommonPaymodeViewModel;", "Lnet/one97/paytm/nativesdk/common/viewmodel/BaseViewModel;", "Landroid/content/Context;", "context", "", "viewType", "", "title", "iconVisibility", "Lnet/one97/paytm/nativesdk/orflow/transaction/savedvpa/CommonBottomsheetViewListener;", "uiListener", "<init>", "(Landroid/content/Context;ILjava/lang/String;ILnet/one97/paytm/nativesdk/orflow/transaction/savedvpa/CommonBottomsheetViewListener;)V", "", "initViewModel", "()V", "Landroid/view/View;", "payButton", "Lnet/one97/paytm/nativesdk/common/listeners/TransactionListener;", "transactionListener", "goForTransactionNewVpa", "(Landroid/view/View;Lnet/one97/paytm/nativesdk/common/listeners/TransactionListener;)V", "vpaAddress", "proceedView", "makeUpiCollectRequest", "(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Lnet/one97/paytm/nativesdk/common/listeners/TransactionListener;)V", "goForNetBankingTransaction", "(Landroid/content/Context;Landroid/view/View;Lnet/one97/paytm/nativesdk/common/listeners/TransactionListener;)V", "Landroidx/appcompat/app/AppCompatActivity;", "completeTransaction", "(Landroidx/appcompat/app/AppCompatActivity;)V", "deselectView", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "I", "getViewType", "()I", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getIconVisibility", "Landroidx/databinding/JQAVH;", "savedVpaTitle", "Landroidx/databinding/JQAVH;", "getSavedVpaTitle", "()Landroidx/databinding/JQAVH;", "savedVpaAccountBalance", "getSavedVpaAccountBalance", "Landroidx/databinding/ObservableBoolean;", "savedVpaBalanceVisibility", "Landroidx/databinding/ObservableBoolean;", "getSavedVpaBalanceVisibility", "()Landroidx/databinding/ObservableBoolean;", "kotlin.jvm.PlatformType", "upiVisibility", "getUpiVisibility", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/DeeplinkInfo;", "deeplinkInfo", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/DeeplinkInfo;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankOfferCommonPaymodeViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final Context context;
    private DeeplinkInfo deeplinkInfo;
    private final int iconVisibility;
    private final JQAVH savedVpaAccountBalance;
    private final ObservableBoolean savedVpaBalanceVisibility;
    private final JQAVH savedVpaTitle;
    private final String title;
    private final JQAVH upiVisibility;
    private final int viewType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankOfferCommonPaymodeViewModel(Context context, @ViewType int i10, String title, int i11, CommonBottomsheetViewListener uiListener) {
        super(context, uiListener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(uiListener, "uiListener");
        this.context = context;
        this.viewType = i10;
        this.title = title;
        this.iconVisibility = i11;
        this.savedVpaTitle = new JQAVH("");
        this.savedVpaAccountBalance = new JQAVH("");
        this.savedVpaBalanceVisibility = new ObservableBoolean(false);
        this.upiVisibility = new JQAVH((Object) 8);
    }

    public final Context getContext() {
        return this.context;
    }

    public final int getIconVisibility() {
        return this.iconVisibility;
    }

    public final JQAVH getSavedVpaAccountBalance() {
        return this.savedVpaAccountBalance;
    }

    public final ObservableBoolean getSavedVpaBalanceVisibility() {
        return this.savedVpaBalanceVisibility;
    }

    public final JQAVH getSavedVpaTitle() {
        return this.savedVpaTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final JQAVH getUpiVisibility() {
        return this.upiVisibility;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public final void goForNetBankingTransaction(Context context, View proceedView, TransactionListener transactionListener) {
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_NETBANKING, SDKConstants.GA_KEY_NEW);
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        PromoPayOptionAdapterParam selectedPaymentInstrument = companion.getInstance().getSelectedPaymentInstrument();
        BaseDataModel data = selectedPaymentInstrument != null ? selectedPaymentInstrument.getData() : null;
        PayChannelOptions payChannelOptions = data instanceof PayChannelOptions ? (PayChannelOptions) data : null;
        String channelCode = payChannelOptions != null ? payChannelOptions.getChannelCode() : "";
        PromoPayOptionAdapterParam selectedPaymentInstrument2 = companion.getInstance().getSelectedPaymentInstrument();
        BaseDataModel data2 = selectedPaymentInstrument2 != null ? selectedPaymentInstrument2.getData() : null;
        PayChannelOptions payChannelOptions2 = data2 instanceof PayChannelOptions ? (PayChannelOptions) data2 : null;
        if (payChannelOptions2 != null) {
            channelCode = payChannelOptions2.getChannelCode();
        }
        HashMap<String, String> nBTranscationParam = PayUtility.getNBTranscationParam("NET_BANKING", channelCode);
        PaytmAssistParams paytmAssistParams = new PaytmAssistParams();
        if (!TextUtils.isEmpty(channelCode)) {
            paytmAssistParams.setBankCode(channelCode);
        }
        paytmAssistParams.setPayType("NB");
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), nBTranscationParam);
        paymentInstrument.setPayType("NB");
        paymentInstrument.setBankCode(channelCode);
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_NETBANKING);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
        paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS_REDIRECTION);
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS_REDIRECTION);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        TransactionProcessor transactionProcessor = new TransactionProcessor(context, "Net banking", paymentInstrument);
        transactionProcessor.setAssistParams(paytmAssistParams);
        transactionProcessor.setPaymentIntent(companion.getInstance().getPaymentIntent());
        if (transactionListener != null) {
            transactionProcessor.setTransactionListener(transactionListener);
        }
        DirectPaymentBL.getInstance().setCurrentTransactionProcessor(transactionProcessor);
        transactionProcessor.startTransaction(proceedView);
    }

    public final void goForTransactionNewVpa(View payButton, TransactionListener transactionListener) {
        final VpaBankAccountDetail registeredVpa;
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        PromoPayOptionAdapterParam selectedPaymentInstrument = companion.getInstance().getSelectedPaymentInstrument();
        if (selectedPaymentInstrument == null || (registeredVpa = UpiUtils.getRegisteredVpa(selectedPaymentInstrument.getUpiAddress())) == null || !DeviceInfoUtils.isPaytmApp(this.context) || !PaymentModeUtils.isUpiPushEnabled()) {
            return;
        }
        PromoPayOptionAdapterParam selectedPaymentInstrument2 = companion.getInstance().getSelectedPaymentInstrument();
        if (selectedPaymentInstrument2 != null) {
            selectedPaymentInstrument2.setData(registeredVpa);
        }
        TransactionProcessor transactionProcessor = new TransactionProcessor(this.context, transactionListener);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), null, null);
        paymentInstrument.setRequestBody(PaymentUtility.INSTANCE.getUpiIntentRequestBody(null));
        paymentInstrument.setGaPaymentMethod(UpiUtils.isCCUpi(registeredVpa) ? SDKConstants.GA_KEY_UPI_CC : SDKConstants.GA_KEY_UPI);
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode("Default");
        } else {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setPaymentType(BaseViewModel.PaymentType.UPI_INTENT);
        transactionProcessor.setTransactionProcessorListener(new TransactionProcessorListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.savedvpa.BankOfferCommonPaymodeViewModel$goForTransactionNewVpa$1$1
            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
            public void onProcessTransactionResponse(Object response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.this$0.deeplinkInfo = UpiUtils.getDeeplinkInfo(response);
                if (this.this$0.deeplinkInfo != null) {
                    DeeplinkInfo deeplinkInfo = this.this$0.deeplinkInfo;
                    if ((deeplinkInfo != null ? deeplinkInfo.getDeepLink() : null) == null) {
                        return;
                    }
                }
                DeeplinkInfo deeplinkInfo2 = this.this$0.deeplinkInfo;
                Uri uri = Uri.parse(deeplinkInfo2 != null ? deeplinkInfo2.getDeepLink() : null);
                String queryParameter = uri.getQueryParameter(SFMiYa.EDC_TID);
                String queryParameter2 = uri.getQueryParameter("am");
                MerchantDetails merchantDetail = UpiUtils.getMerchantDetail(uri, false);
                String strCheckForBioAuth = UpiUtils.checkForBioAuth(registeredVpa, queryParameter2);
                Context context = this.this$0.getContext();
                Intrinsics.checkNotNull(uri);
                String mandatePayNote = UpiUtils.getMandatePayNote(context, uri);
                MerchantBL.getMerchantInstance().setTpapUpiFlow(true);
                UpiUtils.startUpiPush(this.this$0.getContext(), registeredVpa, "push", queryParameter2, merchantDetail, queryParameter, mandatePayNote, strCheckForBioAuth);
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
            public void onIntentFlowComplete() {
            }
        });
        transactionProcessor.setOfferBody(getPaymentOffer());
        transactionProcessor.setPaymentIntent(companion.getInstance().getPaymentIntent());
        transactionProcessor.startTransaction(null);
    }

    public final void initViewModel() {
        this.savedVpaTitle.set(this.title);
        this.upiVisibility.set(Integer.valueOf(this.iconVisibility));
    }

    public final void makeUpiCollectRequest(Context context, String vpaAddress, View proceedView, TransactionListener transactionListener) {
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_UPI_COllECT, "Default");
        HashMap<String, String> upiCollectParam = PayUtility.getUpiCollectParam(vpaAddress);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), upiCollectParam);
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI_COllECT);
        paymentInstrument.setGaPaymentMode("Default");
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        TransactionProcessor transactionProcessor = new TransactionProcessor(context, "upi_collect", paymentInstrument);
        transactionProcessor.setPaymentIntent(PromoHelper.INSTANCE.getInstance().getPaymentIntent());
        if (transactionListener != null) {
            transactionProcessor.setTransactionListener(transactionListener);
        }
        DirectPaymentBL.getInstance().setCurrentTransactionProcessor(transactionProcessor);
        transactionProcessor.startTransaction(proceedView);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity context) {
    }
}
