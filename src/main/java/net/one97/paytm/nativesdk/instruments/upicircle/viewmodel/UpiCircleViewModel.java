package net.one97.paytm.nativesdk.instruments.upicircle.viewmodel;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.Pair;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.databinding.JQAVH;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.CardPaymentIntentData;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.dataSource.utils.PaymentUtility;
import net.one97.paytm.nativesdk.instruments.upicircle.UpiCircleInstrumentRules;
import net.one97.paytm.nativesdk.instruments.upicircle.callbacks.SetOnUpiCircleListener;
import net.one97.paytm.nativesdk.instruments.upipush.model.SourceDetails;
import net.one97.paytm.nativesdk.instruments.upipush.model.SourceInfoMessage;
import net.one97.paytm.nativesdk.instruments.upipush.model.SubHeader2;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u000e¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u000eH\u0014¢\u0006\u0004\b&\u0010$J\u000f\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0017¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\fH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\fH\u0016¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020\u0017H\u0014¢\u0006\u0004\b/\u0010+J\u0011\u00101\u001a\u0004\u0018\u000100H\u0014¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\fH\u0014¢\u0006\u0004\b3\u0010-J\u000f\u00104\u001a\u00020\u000eH\u0016¢\u0006\u0004\b4\u0010$J\u0015\u00107\u001a\u00020\u000e2\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\u000e2\u0006\u00106\u001a\u000205¢\u0006\u0004\b9\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010:R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010;R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010<R\u0016\u0010=\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\"\u0010A\u001a\u0010\u0012\f\u0012\n @*\u0004\u0018\u00010\u00170\u00170?8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\"\u0010C\u001a\u0010\u0012\f\u0012\n @*\u0004\u0018\u00010\u00170\u00170?8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bC\u0010BR$\u0010D\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010+\"\u0004\bG\u0010HR\u0016\u0010I\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\f0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006N"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleViewModel;", "Lnet/one97/paytm/nativesdk/common/viewmodel/BaseViewModel;", "Landroid/content/Context;", "context", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "detail", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "paymentModes", "Lnet/one97/paytm/nativesdk/instruments/upicircle/callbacks/SetOnUpiCircleListener;", "upiCircleListener", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Lnet/one97/paytm/nativesdk/instruments/upicircle/callbacks/SetOnUpiCircleListener;)V", "", SDKConstants.SELECTED, "", "setInstrumentComposeRowSelected$nativesdk_release", "(Z)V", "setInstrumentComposeRowSelected", "setVpaDetail", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;)V", "getVpaDetail", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "Landroid/util/Pair;", "", "isLimitExhaust", "()Landroid/util/Pair;", "Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleInstrumentBlockingUi;", "getInstrumentBlockingUi", "()Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleInstrumentBlockingUi;", "Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleInstrumentUiState;", "getInstrumentComposeUiState", "()Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleInstrumentUiState;", "Landroidx/appcompat/app/AppCompatActivity;", "completeTransaction", "(Landroidx/appcompat/app/AppCompatActivity;)V", "deselectView", "()V", "onRowSelected", "buildPaymentIntent", "", "getVerifyResponseModel", "()Ljava/lang/Object;", "getNetPayableAmount", "()Ljava/lang/String;", "isHybridDisabled", "()Z", "isEmiHybridDisabled", "getPayMethod", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoRequest$PaymentOption;", "buildPaymentOption", "()Lnet/one97/paytm/nativesdk/common/model/ApplyPromoRequest$PaymentOption;", "useP3PostPaymentCheckStatus", "onChargesAndOfferFetched", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", "transactionProcessor", "onProceedClicked", "(Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;)V", "startUpiCirclePtcAndMtCommonPay", "Landroid/content/Context;", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "Lnet/one97/paytm/nativesdk/instruments/upicircle/callbacks/SetOnUpiCircleListener;", SDKConstants.UPI_LITE_VPA_DETAIL, "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "Landroidx/databinding/JQAVH;", "kotlin.jvm.PlatformType", "titleText", "Landroidx/databinding/JQAVH;", "availableLimitText", SDKConstants.SEQUENCE_NUMBER, "Ljava/lang/String;", "getSeqNo", "setSeqNo", "(Ljava/lang/String;)V", "isChargesAndOfferFetched", "Z", "Landroidx/compose/runtime/FjjWA4N;", "instrumentComposeRowSelected", "Landroidx/compose/runtime/FjjWA4N;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiCircleViewModel extends BaseViewModel {
    public static final int $stable = 8;
    public final JQAVH availableLimitText;
    private final Context context;
    private final FjjWA4N instrumentComposeRowSelected;
    public boolean isChargesAndOfferFetched;
    private final PaymentModes paymentModes;
    private String seqNo;
    public final JQAVH titleText;
    private final SetOnUpiCircleListener upiCircleListener;
    private VpaBankAccountDetail vpaDetail;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpiCircleViewModel(Context context, VpaBankAccountDetail vpaBankAccountDetail, PaymentModes paymentModes, SetOnUpiCircleListener upiCircleListener) {
        super(context, upiCircleListener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(upiCircleListener, "upiCircleListener");
        this.context = context;
        this.paymentModes = paymentModes;
        this.upiCircleListener = upiCircleListener;
        this.vpaDetail = vpaBankAccountDetail == null ? new VpaBankAccountDetail(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, IntCompanionObject.MAX_VALUE, null) : vpaBankAccountDetail;
        this.titleText = new JQAVH("");
        this.availableLimitText = new JQAVH("");
        this.instrumentComposeRowSelected = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
        setPaySecurelyText();
        this.isBioAuthApplicable = false;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void buildPaymentIntent() {
        CardPaymentIntentData cardPaymentIntentData = new CardPaymentIntentData();
        cardPaymentIntentData.setAccountType(this.vpaDetail.getAccountType());
        cardPaymentIntentData.setUpiCreditLine(this.vpaDetail.isUpiCreditLine());
        this.paymentIntents = ConvenienceFeeController.INSTANCE.getInstance().buildPaymentIntent("UPI", null, null, cardPaymentIntentData, null, Double.valueOf(getTotalInstantDiscount()), null);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public ApplyPromoRequest.PaymentOption buildPaymentOption() {
        return UpiUtils.buildUpiPaymentOption(this.vpaDetail);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
        this.upiCircleListener.clearAllSelection();
    }

    public final UpiCircleInstrumentBlockingUi getInstrumentBlockingUi() {
        SourceDetails sourceDetails = this.vpaDetail.getSourceDetails();
        SubHeader2 subheader2 = sourceDetails != null ? sourceDetails.getSubheader2() : null;
        String type = subheader2 != null ? subheader2.getType() : null;
        String str = "";
        if (type != null && !StringsKt.isBlank(type)) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String upperCase = type.toUpperCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (Intrinsics.areEqual(upperCase, SDKConstants.UPI_SUBHEADER_TYPE_WARNING) || Intrinsics.areEqual(upperCase, "ERROR")) {
                String subHeaderText = subheader2.getSubHeaderText();
                return new UpiCircleInstrumentBlockingUi(true, subHeaderText != null ? subHeaderText : "", upperCase);
            }
        }
        if (!UpiCircleInstrumentRules.INSTANCE.isTotalBalanceInsufficientForTxn(this.vpaDetail, getTotalInstantDiscount(), getInstrumentConvenienceFee())) {
            return new UpiCircleInstrumentBlockingUi(false, null, null);
        }
        SourceInfoMessage sourceInfoMessage = this.vpaDetail.getSourceInfoMessage();
        if (Intrinsics.areEqual(sourceInfoMessage != null ? sourceInfoMessage.getMsgId() : null, "ED005")) {
            SourceInfoMessage sourceInfoMessage2 = this.vpaDetail.getSourceInfoMessage();
            String message = sourceInfoMessage2 != null ? sourceInfoMessage2.getMessage() : null;
            if (message != null) {
                str = message;
            }
        }
        return new UpiCircleInstrumentBlockingUi(true, this.context.getString(R.string.pg_upi_circle_balance_insufficient) + " " + str, SDKConstants.UPI_SUBHEADER_TYPE_WARNING);
    }

    public final UpiCircleInstrumentUiState getInstrumentComposeUiState() {
        return UpiCircleViewModelKt.mapToUpiCircleInstrumentUiState(this.vpaDetail, getInstrumentBlockingUi(), ((Boolean) this.instrumentComposeRowSelected.getValue()).booleanValue());
    }

    public final String getNetPayableAmount() {
        return PaymentCalcUtils.getNetPayableAmount(getTotalInstantDiscount(), getInstrumentConvenienceFee());
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public String getPayMethod() {
        return "UPI";
    }

    public final String getSeqNo() {
        return this.seqNo;
    }

    public final Object getVerifyResponseModel() {
        return ConvenienceFeeController.INSTANCE.getInstance().getVerifyResponseModel(getUpdatedPaymentIntent());
    }

    public final VpaBankAccountDetail getVpaDetail() {
        return this.vpaDetail;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isEmiHybridDisabled() {
        PaymentModes paymentModes = this.paymentModes;
        return paymentModes != null && paymentModes.isEmiHybridDisabled();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isHybridDisabled() {
        PaymentModes paymentModes = this.paymentModes;
        return paymentModes != null && paymentModes.isHybridDisabled();
    }

    public final Pair<Boolean, String> isLimitExhaust() {
        return new Pair<>(Boolean.FALSE, null);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void onChargesAndOfferFetched() {
        this.isChargesAndOfferFetched = true;
        super.onChargesAndOfferFetched();
        this.upiCircleListener.hasSufficientBalance();
    }

    public final void onProceedClicked(final TransactionProcessor transactionProcessor) {
        Intrinsics.checkNotNullParameter(transactionProcessor, "transactionProcessor");
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_UPI_CIRCLE, PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS);
        UpiPushCallbackListener upiCallBackListener = PaytmSDK.getUpiCallBackListener();
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        upiCallBackListener.authenticateDeBAndShield((Activity) context, this.vpaDetail.getPspName(), new UpiPushCallbackListener.authenticateDeBAndShieldListener() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.viewmodel.UpiCircleViewModel.onProceedClicked.1
            @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.authenticateDeBAndShieldListener
            public void onResponse(String seqno) {
                Intrinsics.checkNotNullParameter(seqno, "seqno");
                UpiCircleViewModel.this.setSeqNo(seqno);
                UpiCircleViewModel.this.startUpiCirclePtcAndMtCommonPay(transactionProcessor);
            }

            @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.authenticateDeBAndShieldListener
            public void onError(String errorCode, String errorMessage) {
            }
        });
    }

    public final void onRowSelected() {
        setSelected(true);
    }

    public final void setInstrumentComposeRowSelected$nativesdk_release(boolean selected) {
        this.instrumentComposeRowSelected.setValue(Boolean.valueOf(selected));
    }

    public final void setSeqNo(String str) {
        this.seqNo = str;
    }

    public final void setVpaDetail(VpaBankAccountDetail detail) {
        this.vpaDetail = detail == null ? new VpaBankAccountDetail(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, IntCompanionObject.MAX_VALUE, null) : detail;
    }

    public final void startUpiCirclePtcAndMtCommonPay(TransactionProcessor transactionProcessor) {
        Intrinsics.checkNotNullParameter(transactionProcessor, "transactionProcessor");
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), null, null);
        paymentInstrument.setRequestBody(PaymentUtility.INSTANCE.getUpiIntentRequestBody(null));
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI_CIRCLE);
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
        transactionProcessor.setTransactionProcessorListener(new TransactionProcessorListener() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.viewmodel.UpiCircleViewModel.startUpiCirclePtcAndMtCommonPay.1
            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
            public void onProcessTransactionResponse(Object response) {
                ((BaseViewModel) UpiCircleViewModel.this).deeplinkInfo = UpiUtils.getDeeplinkInfo(response);
                if (((BaseViewModel) UpiCircleViewModel.this).deeplinkInfo == null || ((BaseViewModel) UpiCircleViewModel.this).deeplinkInfo.getDeepLink() == null) {
                    return;
                }
                String queryParameter = Uri.parse(((BaseViewModel) UpiCircleViewModel.this).deeplinkInfo.getDeepLink()).getQueryParameter(SFMiYa.EDC_TID);
                if (queryParameter == null) {
                    queryParameter = UpiCircleViewModel.this.getSeqNo();
                }
                UpiCircleViewModel upiCircleViewModel = UpiCircleViewModel.this;
                upiCircleViewModel.callMtCommonPayApi(upiCircleViewModel.vpaDetail, null, null, queryParameter, false);
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
            public void onIntentFlowComplete() {
            }
        });
        transactionProcessor.setOfferBody(getPaymentOffer());
        transactionProcessor.setPaymentIntent(getUpiPaymentIntent());
        transactionProcessor.startTransaction(null);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean useP3PostPaymentCheckStatus() {
        return true;
    }
}
