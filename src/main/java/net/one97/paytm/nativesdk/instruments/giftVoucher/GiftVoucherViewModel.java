package net.one97.paytm.nativesdk.instruments.giftVoucher;

import android.app.Application;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.viewmodel.BaseNativeViewModel;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/giftVoucher/GiftVoucherViewModel;", "Lnet/one97/paytm/nativesdk/common/viewmodel/BaseNativeViewModel;", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "context", "Landroid/app/Application;", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Landroid/app/Application;)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "getContext", "()Landroid/app/Application;", "goForTransaction", "", "transactionProcessor", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GiftVoucherViewModel extends BaseNativeViewModel {
    public static final int $stable = 8;
    private final Application context;
    private final PaymentModes paymentModes;

    public GiftVoucherViewModel(PaymentModes paymentModes, Application context) {
        Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
        Intrinsics.checkNotNullParameter(context, "context");
        this.paymentModes = paymentModes;
        this.context = context;
    }

    public final Application getContext() {
        return this.context;
    }

    public final PaymentModes getPaymentModes() {
        return this.paymentModes;
    }

    public final void goForTransaction(TransactionProcessor transactionProcessor) {
        Intrinsics.checkNotNullParameter(transactionProcessor, "transactionProcessor");
        PayUtility.sendPayClickedGAEvent("Gift Voucher", SDKConstants.GA_KEY_SAVED_CARDS);
        String paymentMode = this.paymentModes.getPaymentMode();
        ArrayList<PayChannelOptions> payChannelOptions = this.paymentModes.getPayChannelOptions();
        Intrinsics.checkNotNullExpressionValue(payChannelOptions, "getPayChannelOptions(...)");
        PayChannelOptions payChannelOptions2 = (PayChannelOptions) CollectionsKt.firstOrNull((List) payChannelOptions);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), PayUtility.getGiftVoucherParam(paymentMode, payChannelOptions2 != null ? payChannelOptions2.getTemplateId() : null));
        paymentInstrument.setGaPaymentMethod("Gift Voucher");
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("pay_button_clicked", SDKConstants.AI_KEY_GV));
        }
        transactionProcessor.setPaymentType("Gift Voucher");
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        if (PaymentCalcUtils.isHybridCase() && this.paymentModes.getHybridPaymentOffer() != null) {
            transactionProcessor.setOfferBody(this.paymentModes.getHybridPaymentOffer());
        } else if (!PaymentCalcUtils.isHybridCase() && this.paymentModes.getPaymentOffer() != null) {
            transactionProcessor.setOfferBody(this.paymentModes.getPaymentOffer());
        }
        DirectPaymentBL.getInstance().setPromoCodeBankOfferAI("");
        transactionProcessor.startTransaction(null);
    }
}
