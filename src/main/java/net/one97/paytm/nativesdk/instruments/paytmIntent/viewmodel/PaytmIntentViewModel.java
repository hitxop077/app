package net.one97.paytm.nativesdk.instruments.paytmIntent.viewmodel;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import com.paytm.eventflux.sdk.GU39Hcg;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.CardPaymentIntentData;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.dataSource.utils.PaymentUtility;
import net.one97.paytm.nativesdk.flux.PGUpiEventFluxSubscriberImpl;
import net.one97.paytm.nativesdk.instruments.paytmIntent.listeners.PaytmIntentViewListener;
import net.one97.paytm.nativesdk.instruments.upicollect.models.UpiDeeplinkResponse;
import net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew;
import net.one97.paytm.nativesdk.paymethods.listeners.PGUpiEventListener;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.DeeplinkInfo;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0002\u001a\u0004\u0018\u00010\u001dH\u0016J\u000e\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010\"\u001a\u00020\u001c2\b\u0010#\u001a\u0004\u0018\u00010$J\b\u0010%\u001a\u00020\u001cH\u0002J\b\u0010&\u001a\u00020\u001cH\u0002J\b\u0010'\u001a\u00020\u001cH\u0016J\b\u0010(\u001a\u00020\u0019H\u0014J\b\u0010)\u001a\u00020\u001cH\u0014J\b\u0010*\u001a\u00020+H\u0014J\u000e\u0010,\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010-\u001a\u00020\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/paytmIntent/viewmodel/PaytmIntentViewModel;", "Lnet/one97/paytm/nativesdk/common/viewmodel/BaseViewModel;", "context", "Landroid/content/Context;", "listener", "Lnet/one97/paytm/nativesdk/instruments/paytmIntent/listeners/PaytmIntentViewListener;", "resolveInfoPaytm", "Landroid/content/pm/ResolveInfo;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/instruments/paytmIntent/listeners/PaytmIntentViewListener;Landroid/content/pm/ResolveInfo;)V", "radioChecked", "Landroidx/databinding/ObservableBoolean;", "getRadioChecked", "()Landroidx/databinding/ObservableBoolean;", "setRadioChecked", "(Landroidx/databinding/ObservableBoolean;)V", "newVisibility", "Landroidx/databinding/ObservableInt;", "getNewVisibility", "()Landroidx/databinding/ObservableInt;", "setNewVisibility", "(Landroidx/databinding/ObservableInt;)V", "upiDeepLink", "Landroid/net/Uri$Builder;", SDKConstants.KEY_TRANS_ID, "", SDKConstants.KEY_CASHIER_REQUEST_ID, "completeTransaction", "", "Landroidx/appcompat/app/AppCompatActivity;", "makePaytmIntentPayment", "transactionProcessor", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", "proceedToPayUpi", "onResponse", "response", "", "openUpiApplication", "registerPGUpiIntentEventFlux", "deselectView", "getPayMethod", "buildPaymentIntent", "buildPaymentOption", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoRequest$PaymentOption;", "makeTxnStatusRequest", "refreshLayout", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmIntentViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private String cashierRequestId;
    private final Context context;
    private final PaytmIntentViewListener listener;
    private ObservableInt newVisibility;
    private ObservableBoolean radioChecked;
    private final ResolveInfo resolveInfoPaytm;
    private String transId;
    private Uri.Builder upiDeepLink;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmIntentViewModel(Context context, PaytmIntentViewListener listener, ResolveInfo resolveInfo) {
        super(listener.getContext(), listener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.context = context;
        this.listener = listener;
        this.resolveInfoPaytm = resolveInfo;
        this.radioChecked = new ObservableBoolean(false);
        this.newVisibility = new ObservableInt(8);
    }

    private final void openUpiApplication() {
        try {
            if (this.resolveInfoPaytm == null || !MerchantBL.getMerchantInstance().isOffusAndNotDeeplink() || !DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                String str = DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.KEY_UTM_SOURCE_MANDATE : SDKConstants.KEY_UTM_SOURCE;
                String str2 = MerchantBL.getMerchantInstance().getAOAMerchant() ? SDKConstants.UTM_VALUE_AOAONUS : SDKConstants.UTM_VALUE_PG_ONLINE;
                Uri.Builder builder = this.upiDeepLink;
                Intrinsics.checkNotNull(builder);
                Uri.Builder builderAppendQueryParameter = builder.scheme("paytmmp").appendQueryParameter(str, str2);
                if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                    registerPGUpiIntentEventFlux();
                }
                UpiUtils.startMTIntentFlow(this.context, builderAppendQueryParameter.toString());
                return;
            }
            ActivityInfo activityInfo = this.resolveInfoPaytm.activityInfo;
            Intrinsics.checkNotNullExpressionValue(activityInfo, "activityInfo");
            ComponentName componentName = new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(String.valueOf(this.upiDeepLink)));
            intent.setComponent(componentName);
            Context context = this.context;
            if (!(context instanceof Activity)) {
                context.startActivity(intent);
            } else {
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                ((AppCompatActivity) context).startActivityForResult(intent, UpiCollectViewNew.REQUEST_CODE_UPI_APP);
            }
        } catch (Exception e10) {
            this.listener.hideLoaderOnPayButton();
            LogUtility.e("PaytmIntentViewModel", "Something went wrong when opening application" + e10);
        }
    }

    private final void registerPGUpiIntentEventFlux() {
        new PGUpiEventFluxSubscriberImpl(new PGUpiEventListener() { // from class: net.one97.paytm.nativesdk.instruments.paytmIntent.viewmodel.PaytmIntentViewModel.registerPGUpiIntentEventFlux.1
            @Override // net.one97.paytm.nativesdk.paymethods.listeners.PGUpiEventListener
            public void onStatusReceived(GU39Hcg eventData) {
                PaytmIntentViewModel paytmIntentViewModel = PaytmIntentViewModel.this;
                paytmIntentViewModel.makeTxnStatusRequest(paytmIntentViewModel.listener.getTransactionProcessor());
            }
        }).subscribe();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void buildPaymentIntent() {
        CardPaymentIntentData cardPaymentIntentData = new CardPaymentIntentData();
        cardPaymentIntentData.setAccountType(SDKConstants.UPI_INTENT);
        this.paymentIntents = ConvenienceFeeController.INSTANCE.getInstance().buildPaymentIntent("UPI", null, null, cardPaymentIntentData, null, Double.valueOf(getTotalInstantDiscount()), SDKConstants.UPI_INTENT);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public ApplyPromoRequest.PaymentOption buildPaymentOption() {
        ApplyPromoRequest.PaymentOption paymentOption = new ApplyPromoRequest.PaymentOption();
        double diffAmount = PaymentCalcUtils.getDiffAmount();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(diffAmount);
        paymentOption.setTransactionAmount(sb2.toString());
        paymentOption.setPayMethod("UPI");
        paymentOption.setApplySubvention(false);
        paymentOption.setApplyBankOffer(OfferPromoUtils.applyBankOffer());
        return paymentOption;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
        this.listener.deselectView();
    }

    public final ObservableInt getNewVisibility() {
        return this.newVisibility;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public String getPayMethod() {
        return PayMethodType.UPI.toString();
    }

    public final ObservableBoolean getRadioChecked() {
        return this.radioChecked;
    }

    public final void makePaytmIntentPayment(TransactionProcessor transactionProcessor) {
        Intrinsics.checkNotNullParameter(transactionProcessor, "transactionProcessor");
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_UPI_INTENT, PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS);
        proceedToPayUpi(transactionProcessor);
    }

    public final void makeTxnStatusRequest(TransactionProcessor transactionProcessor) {
        Intrinsics.checkNotNullParameter(transactionProcessor, "transactionProcessor");
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NativeSdkGtmLoader.getUpiTransactionStatus(), PayUtility.getUpiCollectWithAppParam(this.transId, this.cashierRequestId));
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI_INTENT);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setPaymentType(BaseViewModel.PaymentType.UPI_INTENT);
        transactionProcessor.makeTransactionStatusRequest(this.transId, null);
    }

    public final void onResponse(Object response) {
        String deeplink;
        if (response instanceof DeeplinkInfo) {
            DeeplinkInfo deeplinkInfo = (DeeplinkInfo) response;
            deeplink = deeplinkInfo.getDeepLink();
            this.transId = deeplinkInfo.getTransId();
            this.cashierRequestId = deeplinkInfo.getCashierRequestId();
        } else if (response instanceof UpiDeeplinkResponse) {
            UpiDeeplinkResponse upiDeeplinkResponse = (UpiDeeplinkResponse) response;
            deeplink = upiDeeplinkResponse.getBody().getDeeplink();
            this.transId = upiDeeplinkResponse.getBody().getTransId();
            this.cashierRequestId = upiDeeplinkResponse.getBody().getCashierRequestId();
        } else {
            deeplink = "";
        }
        if (!TextUtils.isEmpty(deeplink)) {
            this.upiDeepLink = Uri.parse(deeplink).buildUpon();
            openUpiApplication();
        } else {
            this.listener.hideLoaderOnPayButton();
            Context context = this.context;
            Toast.makeText(context, context.getString(R.string.pg_native_some_went_wrong), 0).show();
        }
    }

    public final void proceedToPayUpi(TransactionProcessor transactionProcessor) {
        Intrinsics.checkNotNullParameter(transactionProcessor, "transactionProcessor");
        if (checkValidatePromoText()) {
            return;
        }
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.paytmIntent.viewmodel.MY3jR
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_UPI_INTENT, SDKConstants.GA_KEY_SAVED_CARDS);
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), null, null);
        paymentInstrument.setRequestBody(PaymentUtility.INSTANCE.getUpiIntentRequestBody(null));
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_UPI_INTENT);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        if (isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setPaymentType(BaseViewModel.PaymentType.UPI_INTENT);
        transactionProcessor.setTransactionProcessorListener(new TransactionProcessorListener() { // from class: net.one97.paytm.nativesdk.instruments.paytmIntent.viewmodel.PaytmIntentViewModel.proceedToPayUpi.2
            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
            public void onIntentFlowComplete() {
                PaytmIntentViewModel.this.listener.hideLoaderOnPayButton();
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionProcessorListener
            public void onProcessTransactionResponse(Object response) {
                Intrinsics.checkNotNullParameter(response, "response");
                PaytmIntentViewModel.this.onResponse(response);
            }
        });
        DirectPaymentBL.getInstance().setPromoCodeBankOfferAI("");
        transactionProcessor.setPaymentIntent(getUpdatedPaymentIntent(true));
        transactionProcessor.startTransaction(null);
    }

    public final void refreshLayout() {
        clearChargesAndOffer();
    }

    public final void setNewVisibility(ObservableInt observableInt) {
        Intrinsics.checkNotNullParameter(observableInt, "<set-?>");
        this.newVisibility = observableInt;
    }

    public final void setRadioChecked(ObservableBoolean observableBoolean) {
        Intrinsics.checkNotNullParameter(observableBoolean, "<set-?>");
        this.radioChecked = observableBoolean;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity context) {
    }
}
