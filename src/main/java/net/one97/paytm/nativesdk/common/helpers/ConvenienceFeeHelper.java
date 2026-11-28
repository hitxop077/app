package net.one97.paytm.nativesdk.common.helpers;

import android.content.DialogInterface;
import com.google.gson.Gson;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001!B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001J3\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00012\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0002\u0010\u0015J1\u0010\r\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0002\u0010\u0019JC\u0010\u001a\u001a\u00020\u000e2\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\""}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/ConvenienceFeeHelper;", "", "listener", "Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView$ChargesAndOfferDataListener;", "convFeeCallback", "Lnet/one97/paytm/nativesdk/common/helpers/ConvenienceFeeHelper$OnConvenienceFeeCallback;", "<init>", "(Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView$ChargesAndOfferDataListener;Lnet/one97/paytm/nativesdk/common/helpers/ConvenienceFeeHelper$OnConvenienceFeeCallback;)V", "isApiCallInProgress", "", "()Z", "setApiCallInProgress", "(Z)V", "fetchConvenienceFee", "", "offer", "finalTxnAmount", "", "skipCache", "convFeeCachingKey", "", "(Ljava/lang/Object;Ljava/lang/Double;ZLjava/lang/String;)V", "finalTxnAmoun", "unifiedOfferBody", "Lnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;", "(Ljava/lang/Double;ZLjava/lang/String;Lnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;)V", "callConvenienceFeeApi", "paymentIntents", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "Lkotlin/collections/ArrayList;", "finalTxnAmountExcludingOffer", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Double;)V", "OnConvenienceFeeCallback", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConvenienceFeeHelper {
    public static final int $stable = 8;
    private OnConvenienceFeeCallback convFeeCallback;
    private boolean isApiCallInProgress;
    private ChargesAndOfferDetailView.ChargesAndOfferDataListener listener;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001H&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/ConvenienceFeeHelper$OnConvenienceFeeCallback;", "", "onSuccess", "", "paymentIntents", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "Lkotlin/collections/ArrayList;", "offer", "onError", "convFeeError", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApiResponseError;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnConvenienceFeeCallback {
        void onError(PaytmSDKRequestClient.ApiResponseError convFeeError);

        void onSuccess(ArrayList<PaymentIntent> paymentIntents, Object offer);
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.common.helpers.ConvenienceFeeHelper$callConvenienceFeeApi$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"net/one97/paytm/nativesdk/common/helpers/ConvenienceFeeHelper$callConvenienceFeeApi$2", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$OnVerifyResponse;", "onVerifySuccess", "", "verifyResponseData", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$VerifyResponseData;", "onVerifyError", "convFeeError", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApiResponseError;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements PaytmSDKRequestClient.OnVerifyResponse {
        final /* synthetic */ String $convFeeCachingKey;
        final /* synthetic */ Object $offer;
        final /* synthetic */ ArrayList<PaymentIntent> $paymentIntents;
        final /* synthetic */ ConvenienceFeeHelper this$0;

        public AnonymousClass2(ArrayList<PaymentIntent> arrayList, String str, ConvenienceFeeHelper convenienceFeeHelper, Object obj) {
            this.$paymentIntents = arrayList;
            this.$convFeeCachingKey = str;
            this.this$0 = convenienceFeeHelper;
            this.$offer = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onVerifySuccess$lambda$0(PaytmSDKRequestClient.VerifyResponseData verifyResponseData, String it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            ConvenienceFeeController.INSTANCE.getInstance().cacheVerifyResponseModelForEmiPlansOnly(it2, verifyResponseData);
            return Unit.INSTANCE;
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.OnVerifyResponse
        public void onVerifyError(PaytmSDKRequestClient.ApiResponseError convFeeError) {
            Intrinsics.checkNotNullParameter(convFeeError, "convFeeError");
            this.this$0.convFeeCallback.onError(convFeeError);
            this.this$0.setApiCallInProgress(false);
        }

        @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.OnVerifyResponse
        public void onVerifySuccess(final PaytmSDKRequestClient.VerifyResponseData verifyResponseData) {
            if (verifyResponseData == null || verifyResponseData.getConvFeeResponse() == null) {
                this.this$0.convFeeCallback.onError(null);
            } else {
                PaytmSDKRequestClient.ConvFeeResponse convFeeResponse = verifyResponseData.getConvFeeResponse();
                ConvenienceFeeController companion = ConvenienceFeeController.INSTANCE.getInstance();
                Intrinsics.checkNotNull(convFeeResponse);
                ArrayList<PaymentIntent> convFeeResponse2 = companion.setConvFeeResponse(convFeeResponse, this.$paymentIntents, verifyResponseData.getVerifyModel());
                String str = this.$convFeeCachingKey;
                if (str != null) {
                    ExtensionsKt.isNotNullNotBlank(str, new Function1() { // from class: net.one97.paytm.nativesdk.common.helpers.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ConvenienceFeeHelper.AnonymousClass2.onVerifySuccess$lambda$0(verifyResponseData, (String) obj);
                        }
                    });
                }
                this.this$0.convFeeCallback.onSuccess(convFeeResponse2, this.$offer);
                HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, "0", 200, SDKConstants.VERIFY_API_SUCCESS_PAYMENT_INTENT + new Gson().toJson(convFeeResponse2), SDKConstants.EventType.LocalLog);
                LogUtility.e("PaymentIntent -- updated api", new Gson().toJson(convFeeResponse2));
            }
            this.this$0.setApiCallInProgress(false);
        }
    }

    public ConvenienceFeeHelper(ChargesAndOfferDetailView.ChargesAndOfferDataListener listener, OnConvenienceFeeCallback convFeeCallback) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(convFeeCallback, "convFeeCallback");
        this.listener = listener;
        this.convFeeCallback = convFeeCallback;
    }

    private final void callConvenienceFeeApi(ArrayList<PaymentIntent> paymentIntents, String convFeeCachingKey, Object offer, Double finalTxnAmountExcludingOffer) {
        if (this.isApiCallInProgress) {
            return;
        }
        if (!NetworkUrlUtils.isNetworkAvailable(this.listener.getContext())) {
            DialogUtility.showNoInternetDialog(this.listener.getContext(), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.common.helpers.AAnYcst
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    ConvenienceFeeHelper.callConvenienceFeeApi$lambda$0(dialogInterface, i10);
                }
            });
            this.listener.enableDisableProceedButton(false);
            return;
        }
        this.isApiCallInProgress = true;
        PaytmSDKRequestClient.CallbackData callbackData = new PaytmSDKRequestClient.CallbackData();
        if (finalTxnAmountExcludingOffer != null && finalTxnAmountExcludingOffer.doubleValue() > 0.0d) {
            callbackData.setFta(finalTxnAmountExcludingOffer);
        }
        callbackData.setPaymentIntents(paymentIntents);
        if (offer instanceof ApplyPromoResponse.PaymentOffer) {
            OfferPromoUtils.addOfferInCallBackData(callbackData, ((ApplyPromoResponse.PaymentOffer) offer).getUnifiedOfferObject());
        } else if (offer instanceof UnifiedOfferBody) {
            OfferPromoUtils.addOfferInCallBackData(callbackData, (UnifiedOfferBody) offer);
        }
        SDKUtility.addAccessAndRefID(callbackData);
        HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, "0", 200, SDKConstants.VERIFY_API_REQUEST_PAYMENT_INTENT + new Gson().toJson(paymentIntents), SDKConstants.EventType.LocalLog);
        LogUtility.e("PaymentIntent-- old api", new Gson().toJson(paymentIntents));
        (SDKUtility.isOnusAndPcfDisabledAndAddMoneyEnabled() ? PCFHelperAIO.INSTANCE.getInstance() : DirectPaymentBL.getInstance().getRequestClient()).verifyCart(callbackData, new AnonymousClass2(paymentIntents, convFeeCachingKey, this, offer));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void callConvenienceFeeApi$lambda$0(DialogInterface dialogInterface, int i10) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public final void fetchConvenienceFee(Object offer) {
        if (offer instanceof ApplyPromoResponse.PaymentOffer) {
            ApplyPromoResponse.PaymentOffer paymentOffer = (ApplyPromoResponse.PaymentOffer) offer;
            if (OfferPromoUtils.isOfferValid(paymentOffer)) {
                double d10 = AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount());
                Double effectivePromoDeduction = paymentOffer.getEffectivePromoDeduction();
                Intrinsics.checkNotNullExpressionValue(effectivePromoDeduction, "getEffectivePromoDeduction(...)");
                fetchConvenienceFee(offer, Double.valueOf(d10 - effectivePromoDeduction.doubleValue()), false, (String) null);
                return;
            }
        }
        fetchConvenienceFee(offer, (Double) null, false, (String) null);
    }

    /* JADX INFO: renamed from: isApiCallInProgress, reason: from getter */
    public final boolean getIsApiCallInProgress() {
        return this.isApiCallInProgress;
    }

    public final void setApiCallInProgress(boolean z10) {
        this.isApiCallInProgress = z10;
    }

    private final void fetchConvenienceFee(Object offer, Double finalTxnAmount, boolean skipCache, String convFeeCachingKey) {
        ArrayList<PaymentIntent> cachedConvenienceFeeIntent$default;
        ArrayList<PaymentIntent> paymentIntent = this.listener.getPaymentIntent();
        if (paymentIntent == null) {
            return;
        }
        if (ExtensionsKt.isNotNullNotEmpty(paymentIntent)) {
            paymentIntent.get(0).setPlatformFee(0.0d);
        }
        if (!skipCache && (cachedConvenienceFeeIntent$default = ConvenienceFeeController.getCachedConvenienceFeeIntent$default(ConvenienceFeeController.INSTANCE.getInstance(), paymentIntent, false, 2, null)) != null) {
            this.convFeeCallback.onSuccess(cachedConvenienceFeeIntent$default, offer);
        } else {
            callConvenienceFeeApi(paymentIntent, convFeeCachingKey, offer, finalTxnAmount);
        }
    }

    public final void fetchConvenienceFee(Double finalTxnAmoun, boolean skipCache, String convFeeCachingKey, UnifiedOfferBody unifiedOfferBody) {
        fetchConvenienceFee(unifiedOfferBody, finalTxnAmoun, skipCache, convFeeCachingKey);
    }
}
