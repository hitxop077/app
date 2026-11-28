package net.one97.paytm.nativesdk.orflow.transaction.fragment;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeOrController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.UILoggerUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener;
import net.one97.paytm.nativesdk.app.UpiWalletCallbackListener;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.TwoFAConfig;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.nativesdk.paymethods.model.PaytmAssistParams;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J$\u0010\u0012\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J&\u0010\u0015\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u001c\u0010\u0017\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J4\u0010\u0018\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0014J\n\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/transaction/fragment/BankOfferTransactionViewModel;", "Lnet/one97/paytm/nativesdk/orflow/transaction/fragment/BankOfferTransactionBaseViewModel;", "_applicationContext", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "vpaDetailSelectedItem", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "getVpaDetailSelectedItem", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "setVpaDetailSelectedItem", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;)V", "makeProcessTransactionRequest", "", "context", "Landroid/content/Context;", "proceedView", "Landroid/view/View;", "makePostpaidRequest", "paymentMode", "", "makeUpiCollectRequest", "vpaAddress", "makeNetBankingRequest", "makeWalletPaymentRequest", "mode", "isTwoFaRequired", "", SDKConstants.PASSCODE_TOKEN, "getVpaAccountDetails", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankOfferTransactionViewModel extends BankOfferTransactionBaseViewModel {
    public static final int $stable = 8;
    private final Application _applicationContext;
    private VpaBankAccountDetail vpaDetailSelectedItem;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankOfferTransactionViewModel(Application _applicationContext) {
        super(_applicationContext);
        Intrinsics.checkNotNullParameter(_applicationContext, "_applicationContext");
        this._applicationContext = _applicationContext;
    }

    private final void makeNetBankingRequest(Context context, View proceedView) {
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
        transactionProcessor.startTransaction(proceedView);
    }

    private final void makeUpiCollectRequest(Context context, String vpaAddress, View proceedView) {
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
        transactionProcessor.startTransaction(proceedView);
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.fragment.BankOfferTransactionBaseViewModel
    /* JADX INFO: renamed from: getVpaAccountDetails, reason: from getter */
    public VpaBankAccountDetail getVpaDetailSelectedItem() {
        return this.vpaDetailSelectedItem;
    }

    public final VpaBankAccountDetail getVpaDetailSelectedItem() {
        return this.vpaDetailSelectedItem;
    }

    public final void makePostpaidRequest(Context context, String paymentMode, View proceedView) {
        String str;
        boolean zEquals = StringsKt.equals("PPBL", paymentMode, true);
        String str2 = SDKConstants.GA_KEY_POSTPAID;
        PayUtility.sendPayClickedGAEvent(zEquals ? "Payments Bank" : SDKConstants.GA_KEY_POSTPAID, SDKConstants.GA_KEY_SAVED_CARDS);
        String strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId()));
        HashMap<String, String> paymentsBankParam = PayUtility.getPaymentsBankParam(paymentMode, null);
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            str = StringsKt.equals("PPBL", paymentMode, true) ? BaseViewModel.PaymentType.PPB : "postpaid";
        } else {
            str = "";
        }
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), strAddAuthDefaultParams, paymentsBankParam);
        if (StringsKt.equals("PPBL", paymentMode, true)) {
            str2 = "Payments Bank";
        }
        paymentInstrument.setGaPaymentMethod(str2);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        TransactionProcessor transactionProcessor = new TransactionProcessor(context, str, paymentInstrument);
        transactionProcessor.setPaymentIntent(PromoHelper.INSTANCE.getInstance().getPaymentIntent());
        transactionProcessor.startTransaction(proceedView);
    }

    public final void makeProcessTransactionRequest(final Context context, final View proceedView) {
        VpaBankAccountDetail vpaBankAccountDetail;
        ConvenienceFeeOrController.Companion companion = ConvenienceFeeOrController.INSTANCE;
        final String totalAmount = companion.getInstance().isConvenienceFeeEnabled() ? companion.getInstance().getTotalAmount() : MerchantBL.getMerchantInstance().getAmount();
        PromoHelper.Companion companion2 = PromoHelper.INSTANCE;
        PromoPayOptionAdapterParam selectedPaymentInstrument = companion2.getInstance().getSelectedPaymentInstrument();
        Integer numValueOf = selectedPaymentInstrument != null ? Integer.valueOf(selectedPaymentInstrument.getVIEWTYPE()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            makeNetBankingRequest(context, proceedView);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 3) {
            PromoPayOptionAdapterParam selectedPaymentInstrument2 = companion2.getInstance().getSelectedPaymentInstrument();
            BaseDataModel data = selectedPaymentInstrument2 != null ? selectedPaymentInstrument2.getData() : null;
            VpaBankAccountDetail vpaBankAccountDetail2 = data instanceof VpaBankAccountDetail ? (VpaBankAccountDetail) data : null;
            if (vpaBankAccountDetail2 != null) {
                this.vpaDetailSelectedItem = vpaBankAccountDetail2;
                if (context == null || !DeviceInfoUtils.isPaytmApp(context) || (vpaBankAccountDetail = this.vpaDetailSelectedItem) == null) {
                    VpaBankAccountDetail vpaBankAccountDetail3 = this.vpaDetailSelectedItem;
                    makeUpiCollectRequest(context, vpaBankAccountDetail3 != null ? vpaBankAccountDetail3.getName() : null, proceedView);
                    return;
                } else {
                    if (Intrinsics.areEqual(vpaBankAccountDetail != null ? vpaBankAccountDetail.getMpinSet() : null, "Y")) {
                        startUpiPush(context, vpaBankAccountDetail2, "push", totalAmount, false, new TransactionProcessor(context, null));
                        return;
                    } else {
                        UpiUtils.setUpiMPin(context, vpaBankAccountDetail2);
                        return;
                    }
                }
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 4) {
            PromoPayOptionAdapterParam selectedPaymentInstrument3 = companion2.getInstance().getSelectedPaymentInstrument();
            if (selectedPaymentInstrument3 != null) {
                makeUpiCollectRequest(context, selectedPaymentInstrument3.getUpiAddress(), proceedView);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 6) {
            PromoPayOptionAdapterParam selectedPaymentInstrument4 = companion2.getInstance().getSelectedPaymentInstrument();
            if (selectedPaymentInstrument4 != null) {
                makePostpaidRequest(context, selectedPaymentInstrument4.getMode(), proceedView);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 5) {
            PromoPayOptionAdapterParam selectedPaymentInstrument5 = companion2.getInstance().getSelectedPaymentInstrument();
            if (selectedPaymentInstrument5 != null) {
                makePostpaidRequest(context, selectedPaymentInstrument5.getMode(), proceedView);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 11) {
            final PromoPayOptionAdapterParam selectedPaymentInstrument6 = companion2.getInstance().getSelectedPaymentInstrument();
            if (selectedPaymentInstrument6 != null) {
                if (!PaymentModeUtils.isTwoFaRequired(selectedPaymentInstrument6.getWalletTwoFAConfig(), Double.valueOf(AmountFormatUtils.parseDouble(totalAmount)))) {
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    PayUtility.checkIfDeviceBindingExist((Activity) context, new BankAuthFlowCallbackListener.DeviceBindingListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.fragment.BankOfferTransactionViewModel$makeProcessTransactionRequest$5$1
                        @Override // net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener.DeviceBindingListener
                        public void deviceBindingFailure(boolean doesUserInterrupt) {
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_INITIATE));
                            if (doesUserInterrupt) {
                                UILoggerUtils.sendDeviceBindingUILoggerEvent(context, 3, PayMethodType.BALANCE.toString());
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_BACK_BUTTON));
                            } else {
                                UILoggerUtils.sendDeviceBindingUILoggerEvent(context, 2, PayMethodType.BALANCE.toString());
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_FAILURE));
                            }
                        }

                        @Override // net.one97.paytm.nativesdk.app.BankAuthFlowCallbackListener.DeviceBindingListener
                        public void deviceBindingSuccess(boolean isDeviceBindingInitiated) {
                            if (isDeviceBindingInitiated) {
                                UILoggerUtils.sendDeviceBindingUILoggerEvent(context, 1, PayMethodType.BALANCE.toString());
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_INITIATE));
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.WALLET_DEVICE_BINDING_SUCCESS));
                                DirectPaymentBL.getInstance().setDeviceBindingInitiated(true);
                            } else {
                                UILoggerUtils.sendDeviceBindingUILoggerEvent(context, 0, PayMethodType.BALANCE.toString());
                            }
                            BankOfferTransactionViewModel bankOfferTransactionViewModel = this;
                            Context context2 = context;
                            String mode = selectedPaymentInstrument6.getMode();
                            Intrinsics.checkNotNullExpressionValue(mode, "getMode(...)");
                            bankOfferTransactionViewModel.makeWalletPaymentRequest(context2, mode, proceedView, false, null);
                        }
                    });
                    return;
                } else {
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    Activity activity = (Activity) context;
                    TwoFAConfig walletTwoFAConfig = selectedPaymentInstrument6.getWalletTwoFAConfig();
                    PayUtility.open2FAScreen(activity, SDKConstants.WALLET_SCOPE_BANK_AUTH, SDKConstants.WALLET_FLOW_TYPE_BANK_AUTH, walletTwoFAConfig != null ? walletTwoFAConfig.getPassCodeExist() : null, totalAmount);
                    return;
                }
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 12) {
            PromoPayOptionAdapterParam selectedPaymentInstrument7 = companion2.getInstance().getSelectedPaymentInstrument();
            BaseDataModel data2 = selectedPaymentInstrument7 != null ? selectedPaymentInstrument7.getData() : null;
            PaymentModes paymentModes = data2 instanceof PaymentModes ? (PaymentModes) data2 : null;
            if (paymentModes != null) {
                Intrinsics.checkNotNull(context);
                final UpiWalletHelper upiWalletHelper = new UpiWalletHelper(context, paymentModes, PaytmSDK.getUpiWalletCallBackListener());
                UpiWalletCallbackListener upiWalletCallBackListener = PaytmSDK.getUpiWalletCallBackListener();
                String accRefId = paymentModes.getLrnDetails().getAccRefId();
                if (accRefId == null) {
                    accRefId = "";
                }
                if (!upiWalletCallBackListener.isUpiWalletBinded(accRefId)) {
                    upiWalletHelper.fetchUpiWalletSyncStatus(new UpiWalletCallbackListener.UpiWalletSyncListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.fragment.BankOfferTransactionViewModel$makeProcessTransactionRequest$6$1
                        @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.UpiWalletSyncListener
                        public void failure(CustomVolleyError volleyError) {
                            upiWalletHelper.handleUpiWalletSyncErrorOrFlow();
                        }

                        @Override // net.one97.paytm.nativesdk.app.UpiWalletCallbackListener.UpiWalletSyncListener
                        public void success(boolean isSynced) {
                            if (!isSynced) {
                                upiWalletHelper.handleUpiWalletSyncErrorOrFlow();
                                return;
                            }
                            UpiWalletHelper upiWalletHelper2 = upiWalletHelper;
                            String str = totalAmount;
                            Intrinsics.checkNotNull(str);
                            upiWalletHelper2.makeUpiWalletPayment((TransactionProcessor) null, str, PromoHelper.INSTANCE.getInstance().getPaymentIntent(), (ApplyPromoResponse.PaymentOffer) null);
                        }
                    });
                } else {
                    Intrinsics.checkNotNull(totalAmount);
                    upiWalletHelper.makeUpiWalletPayment((TransactionProcessor) null, totalAmount, companion2.getInstance().getPaymentIntent(), (ApplyPromoResponse.PaymentOffer) null);
                }
            }
        }
    }

    public final void makeWalletPaymentRequest(Context context, String mode, View proceedView, boolean isTwoFaRequired, String passCodeToken) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (!NetworkUrlUtils.isNetworkAvailable(context)) {
            DialogUtility.showNoInternetDialog(context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.fragment.MY3jR
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_BALANCE, SDKConstants.GA_KEY_SAVED_CARDS);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), PayUtility.getBalanceParam(mode));
        paymentInstrument.setTwoFaRequired(isTwoFaRequired);
        paymentInstrument.setPassCodeToken(passCodeToken);
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_BALANCE);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        DirectPaymentBL.getInstance().setPromoCodeBankOfferAI("");
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        TransactionProcessor transactionProcessor = new TransactionProcessor(context, "wallet", paymentInstrument);
        transactionProcessor.setPaymentIntent(PromoHelper.INSTANCE.getInstance().getPaymentIntent());
        transactionProcessor.startTransaction(proceedView);
    }

    public final void setVpaDetailSelectedItem(VpaBankAccountDetail vpaBankAccountDetail) {
        this.vpaDetailSelectedItem = vpaBankAccountDetail;
    }
}
