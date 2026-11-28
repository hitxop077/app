package net.one97.paytm;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.coreModel.PBRechargeCart;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.CJRAddMoneyHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.addmoney.AddMoneyDataProvider;
import net.one97.paytm.common.entity.wallet.FeeDetails;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.CreateOrderResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.RiskConvFeeModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AJRAddMoneyPaymentActivity extends AJRRechargePaymentActivity implements PaytmSDKRequestClient {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements PBNetworkCommonApiListener {
        public final /* synthetic */ CJRAddMoneyHelper njNibPNp;
        public final /* synthetic */ PaytmSDKRequestClient.OnCheckoutResponse vo5p9AUA;

        public AAnYcst(CJRAddMoneyHelper cJRAddMoneyHelper, PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse) {
            this.njNibPNp = cJRAddMoneyHelper;
            this.vo5p9AUA = onCheckoutResponse;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            PBNetworkResponse pBNetworkResponse;
            byte[] bArr;
            this.njNibPNp.onRequestComplete();
            PaytmSDKRequestClient.ApiResponseError apiResponseError = null;
            if (pBNetworkCustomError != null && (pBNetworkResponse = pBNetworkCustomError.networkResponse) != null && (bArr = pBNetworkResponse.data) != null) {
                try {
                    String str = new String(bArr);
                    JSONObject jSONObject = new JSONObject(str);
                    PaytmSDKRequestClient.ApiResponseError apiResponseError2 = (PaytmSDKRequestClient.ApiResponseError) new Gson().fromJson(str, PaytmSDKRequestClient.ApiResponseError.class);
                    if (apiResponseError2 != null) {
                        try {
                            if (TextUtils.isEmpty(apiResponseError2.getErrorTitle())) {
                                apiResponseError2.setErrorTitle(jSONObject.optString("error_title"));
                            }
                            if (TextUtils.isEmpty(apiResponseError2.getErrorMsg())) {
                                apiResponseError2.setErrorMsg(jSONObject.optString(AddMoneyConstants.THIRD_PARTY_ERROR));
                            }
                        } catch (Exception unused) {
                        }
                    }
                    apiResponseError = apiResponseError2;
                } catch (Exception unused2) {
                }
            }
            if (apiResponseError == null) {
                apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
                apiResponseError.setShouldClosePG(true);
            }
            apiResponseError.setStatusCode(pBNetworkCustomError.getStatusCode());
            if (TextUtils.isEmpty(apiResponseError.getErrorTitle())) {
                apiResponseError.setErrorTitle(pBNetworkCustomError.getAlertTitle());
            }
            if (TextUtils.isEmpty(apiResponseError.getErrorMsg())) {
                apiResponseError.setErrorMsg(pBNetworkCustomError.getAlertMessage());
            }
            this.vo5p9AUA.onCheckoutError(apiResponseError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            this.njNibPNp.onRequestComplete();
            if (pBNetworkDataModel instanceof PBRechargePayment) {
                PBRechargePayment pBRechargePayment = (PBRechargePayment) pBNetworkDataModel;
                PaytmSDKRequestClient.CheckoutResponseData checkoutResponseData = new PaytmSDKRequestClient.CheckoutResponseData();
                CreateOrderResponse createOrderResponse = new CreateOrderResponse();
                createOrderResponse.setMessage(pBRechargePayment.getMessage());
                createOrderResponse.setMID(pBRechargePayment.getMID());
                createOrderResponse.setNative_withdraw(pBRechargePayment.isNativeEnabled());
                createOrderResponse.setORDER_ID(pBRechargePayment.getOrderId());
                CreateOrderResponse.NativeWithdrawDetails nativeWithdrawDetails = new CreateOrderResponse.NativeWithdrawDetails();
                nativeWithdrawDetails.setTxnToken(pBRechargePayment.getmTxnToken());
                createOrderResponse.setNative_withdraw_details(nativeWithdrawDetails);
                createOrderResponse.setStatus(pBRechargePayment.getStatus());
                createOrderResponse.setTOKEN_TYPE(pBRechargePayment.getmTxnToken());
                createOrderResponse.setTXN_AMOUNT(pBRechargePayment.getTxnAmount());
                checkoutResponseData.setCreateOrderResponse(createOrderResponse);
                this.vo5p9AUA.onCheckoutSuccess(checkoutResponseData);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements PBNetworkCommonApiListener {
        public final /* synthetic */ PaytmSDKRequestClient.OtherPayOptionsListener njNibPNp;
        public final /* synthetic */ CJRAddMoneyHelper vo5p9AUA;

        public LNd998w(PaytmSDKRequestClient.OtherPayOptionsListener otherPayOptionsListener, CJRAddMoneyHelper cJRAddMoneyHelper) {
            this.njNibPNp = otherPayOptionsListener;
            this.vo5p9AUA = cJRAddMoneyHelper;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (pBNetworkCustomError != null) {
                PaytmSDKRequestClient.ApiResponseError apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
                apiResponseError.setStatusCode(pBNetworkCustomError.getStatusCode());
                apiResponseError.setErrorTitle(pBNetworkCustomError.getAlertTitle());
                apiResponseError.setErrorMsg(pBNetworkCustomError.getAlertMessage());
                this.njNibPNp.onError(apiResponseError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel instanceof PBRechargeCart) {
                this.njNibPNp.setFetchPayOptionsResponse((CJPayMethodResponse) new Gson().fromJson((JsonElement) ((PBRechargeCart) pBNetworkDataModel).getCart().getPaymentInstruments(), CJPayMethodResponse.class), Double.parseDouble(this.vo5p9AUA.getMAddMoneyAmount()));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PBNetworkCommonApiListener {
        public final /* synthetic */ PaytmSDKRequestClient.OnVerifyResponse njNibPNp;
        public final /* synthetic */ CJRAddMoneyHelper vo5p9AUA;

        public MY3jR(PaytmSDKRequestClient.OnVerifyResponse onVerifyResponse, CJRAddMoneyHelper cJRAddMoneyHelper) {
            this.njNibPNp = onVerifyResponse;
            this.vo5p9AUA = cJRAddMoneyHelper;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            PaytmSDKRequestClient.ApiResponseError apiResponseError;
            PBNetworkResponse pBNetworkResponse;
            this.vo5p9AUA.onRequestComplete();
            if (i10 != 424 || pBNetworkCustomError == null || (pBNetworkResponse = pBNetworkCustomError.networkResponse) == null || pBNetworkResponse.data == null) {
                apiResponseError = null;
            } else {
                try {
                    apiResponseError = (PaytmSDKRequestClient.ApiResponseError) new Gson().fromJson(new String(pBNetworkCustomError.networkResponse.data), PaytmSDKRequestClient.ApiResponseError.class);
                } catch (Exception unused) {
                    apiResponseError = null;
                }
            }
            if (apiResponseError == null) {
                apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
                apiResponseError.setShouldClosePG(true);
            }
            apiResponseError.setStatusCode(pBNetworkCustomError.getStatusCode());
            apiResponseError.setErrorTitle(pBNetworkCustomError.getAlertTitle());
            apiResponseError.setErrorMsg(pBNetworkCustomError.getAlertMessage());
            this.njNibPNp.onVerifyError(apiResponseError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel instanceof PBRechargeCart) {
                PBRechargeCart pBRechargeCart = (PBRechargeCart) pBNetworkDataModel;
                if (pBRechargeCart == null || pBRechargeCart.getCart() == null || pBRechargeCart.getCart().getFee_details() == null || pBRechargeCart.getCart().getFee_details().get(0) == null) {
                    this.njNibPNp.onVerifySuccess(AJRAddMoneyPaymentActivity.this.loOdI(null, this.vo5p9AUA));
                } else {
                    this.njNibPNp.onVerifySuccess(AJRAddMoneyPaymentActivity.this.loOdI(pBRechargeCart.getCart().getFee_details().get(0), this.vo5p9AUA));
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements PBNetworkCommonApiListener {
        public final /* synthetic */ PaytmSDKRequestClient.ApplyAnotherOfferListener njNibPNp;
        public final /* synthetic */ CJRAddMoneyHelper vo5p9AUA;

        public RFQ3AA8(PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener, CJRAddMoneyHelper cJRAddMoneyHelper) {
            this.njNibPNp = applyAnotherOfferListener;
            this.vo5p9AUA = cJRAddMoneyHelper;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (pBNetworkCustomError != null) {
                PaytmSDKRequestClient.ApiResponseError apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
                apiResponseError.setStatusCode(pBNetworkCustomError.getStatusCode());
                apiResponseError.setErrorTitle(pBNetworkCustomError.getAlertTitle());
                apiResponseError.setErrorMsg(pBNetworkCustomError.getAlertMessage());
                this.njNibPNp.onError(apiResponseError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel instanceof PBRechargeCart) {
                this.njNibPNp.onSuccess();
                CJRAddMoneyHelper cJRAddMoneyHelper = this.vo5p9AUA;
                if (cJRAddMoneyHelper != null) {
                    cJRAddMoneyHelper.applyAnotherOffer("applyoffer");
                }
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void applyAnotherOffer(PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener) {
        CJRAddMoneyHelper cJRAddMoneyHelper;
        WeakReference<CJRAddMoneyHelper> addMoneyHelperRef = AddMoneyDataProvider.INSTANCE.eszJ2B0a().getAddMoneyHelperRef();
        if (addMoneyHelperRef == null || (cJRAddMoneyHelper = addMoneyHelperRef.get()) == null) {
            return;
        }
        cJRAddMoneyHelper.removePromocode();
        cJRAddMoneyHelper.updateUiFroAppliedPromo();
        cJRAddMoneyHelper.verifyCart(new RFQ3AA8(applyAnotherOfferListener, cJRAddMoneyHelper));
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void doCheckout(PaytmSDKRequestClient.CallbackData callbackData, PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse) {
        CJRAddMoneyHelper cJRAddMoneyHelper;
        WeakReference<CJRAddMoneyHelper> addMoneyHelperRef = AddMoneyDataProvider.INSTANCE.eszJ2B0a().getAddMoneyHelperRef();
        if (addMoneyHelperRef == null || (cJRAddMoneyHelper = addMoneyHelperRef.get()) == null) {
            return;
        }
        if (callbackData != null) {
            if (callbackData.getPaymentIntents() != null) {
                if (callbackData.getPaymentIntents().get(0) != null) {
                    cJRAddMoneyHelper.setWalletConvFee(callbackData.getPaymentIntents().get(0).getConvFee());
                }
                cJRAddMoneyHelper.setmPaymentIntents(new Gson().toJson(callbackData.getPaymentIntents()));
            }
            cJRAddMoneyHelper.setAddMoneyRcf(callbackData.getRcf());
            if (callbackData.getOfferBody() != null) {
                cJRAddMoneyHelper.setOfferBody(callbackData.getOfferBody());
            }
        }
        cJRAddMoneyHelper.postCheckout("", new AAnYcst(cJRAddMoneyHelper, onCheckoutResponse));
    }

    public final PaytmSDKRequestClient.VerifyResponseData fqMRXWn(String str, PBRechargeCart pBRechargeCart, CJRAddMoneyHelper cJRAddMoneyHelper) {
        if (TextUtils.isEmpty(str) || pBRechargeCart == null || pBRechargeCart.getCart() == null || pBRechargeCart.getCart().getFee_details() == null) {
            return null;
        }
        for (FeeDetails feeDetails : pBRechargeCart.getCart().getFee_details()) {
            if (str.equalsIgnoreCase(feeDetails.getCardHash())) {
                return loOdI(feeDetails, cJRAddMoneyHelper);
            }
        }
        return null;
    }

    public final List hb3ZhO() {
        CJRAddMoneyHelper cJRAddMoneyHelper;
        PBRechargeCart mCart;
        ArrayList arrayList = new ArrayList();
        WeakReference<CJRAddMoneyHelper> addMoneyHelperRef = AddMoneyDataProvider.INSTANCE.eszJ2B0a().getAddMoneyHelperRef();
        if (addMoneyHelperRef != null && (cJRAddMoneyHelper = addMoneyHelperRef.get()) != null && (mCart = cJRAddMoneyHelper.getMCart()) != null && mCart.getCart() != null && mCart.getCart().getFee_details() != null) {
            for (FeeDetails feeDetails : mCart.getCart().getFee_details()) {
                arrayList.add(new RiskConvFeeModel(feeDetails.getCardHash(), feeDetails.getFeeAmount(), feeDetails.getPayMethod()));
            }
        }
        return arrayList;
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public boolean isConvFeeEnabled() {
        return GTMLoader.pGHyP().mK94T("addMoneyIsConvFeeEnabled", true);
    }

    public final PaytmSDKRequestClient.VerifyResponseData loOdI(FeeDetails feeDetails, CJRAddMoneyHelper cJRAddMoneyHelper) {
        PaytmSDKRequestClient.VerifyResponseData verifyResponseData = new PaytmSDKRequestClient.VerifyResponseData();
        PaytmSDKRequestClient.ConvFeeResponse convFeeResponse = new PaytmSDKRequestClient.ConvFeeResponse();
        if (feeDetails != null && cJRAddMoneyHelper != null) {
            convFeeResponse.setConvFeeLabel(feeDetails.getMsg());
            convFeeResponse.setTotalAmtIncConvFee(feeDetails.getPayableAmount());
            convFeeResponse.setFeePercent(feeDetails.getFeePercent());
            convFeeResponse.setAggregatePGConvFee(feeDetails.getFeeAmount());
            convFeeResponse.setTotalAmtExConvFee(feeDetails.getOrderAmount());
            convFeeResponse.setOfferMsg(feeDetails.getOfferMsg());
            convFeeResponse.setSpannableConvFeeText(cJRAddMoneyHelper.getPgutils().getConvFeeMessage(feeDetails, UpiUtils.isToShowUpiOnboardingView()));
            if (!TextUtils.isEmpty(feeDetails.getDisplayMsg())) {
                convFeeResponse.setPayText(new SpannableString(feeDetails.getDisplayMsg()));
            }
        } else if (cJRAddMoneyHelper != null) {
            convFeeResponse.setTotalAmtIncConvFee(cJRAddMoneyHelper.getMAddMoneyAmount());
            convFeeResponse.setAggregatePGConvFee("0");
            convFeeResponse.setTotalAmtExConvFee(cJRAddMoneyHelper.getMAddMoneyAmount());
        }
        verifyResponseData.setConvFeeResponse(convFeeResponse);
        return verifyResponseData;
    }

    public final boolean mfomz4e(PaymentIntent paymentIntent) {
        return GTMLoader.pGHyP().kHUok5hr("addMoneyConvFeeSupportedMode", "CREDIT_CARD,NET_BANKING").contains(paymentIntent.getMode());
    }

    @Override // net.one97.paytm.AJRRechargePaymentActivity, net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (AddMoneyDataProvider.INSTANCE.eszJ2B0a() == null) {
            finish();
        } else {
            DirectPaymentBL.getInstance().setRiskConvFeeData(hb3ZhO());
        }
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void onOtherPayModeSelected(boolean z10, PaytmSDKRequestClient.OtherPayOptionsListener otherPayOptionsListener) {
        CJRAddMoneyHelper cJRAddMoneyHelper;
        WeakReference<CJRAddMoneyHelper> addMoneyHelperRef = AddMoneyDataProvider.INSTANCE.eszJ2B0a().getAddMoneyHelperRef();
        if (addMoneyHelperRef == null || (cJRAddMoneyHelper = addMoneyHelperRef.get()) == null) {
            return;
        }
        cJRAddMoneyHelper.removePromocode();
        cJRAddMoneyHelper.updateUiFroAppliedPromo();
        cJRAddMoneyHelper.verifyCart(new LNd998w(otherPayOptionsListener, cJRAddMoneyHelper));
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void verifyCart(PaytmSDKRequestClient.CallbackData callbackData, PaytmSDKRequestClient.OnVerifyResponse onVerifyResponse) {
        CJRAddMoneyHelper cJRAddMoneyHelper;
        WeakReference<CJRAddMoneyHelper> addMoneyHelperRef = AddMoneyDataProvider.INSTANCE.eszJ2B0a().getAddMoneyHelperRef();
        if (addMoneyHelperRef == null || (cJRAddMoneyHelper = addMoneyHelperRef.get()) == null) {
            return;
        }
        if (!mfomz4e(callbackData.getPaymentIntents().get(0))) {
            onVerifyResponse.onVerifySuccess(loOdI(null, cJRAddMoneyHelper));
            return;
        }
        PaytmSDKRequestClient.VerifyResponseData verifyResponseDataFqMRXWn = fqMRXWn(callbackData.getPaymentIntents().get(0).getCardHash(), cJRAddMoneyHelper.getMCart(), cJRAddMoneyHelper);
        if (verifyResponseDataFqMRXWn != null) {
            onVerifyResponse.onVerifySuccess(verifyResponseDataFqMRXWn);
        } else {
            cJRAddMoneyHelper.setmPaymentIntents(new Gson().toJson(callbackData.getPaymentIntents()));
            cJRAddMoneyHelper.verifyCart(new MY3jR(onVerifyResponse, cJRAddMoneyHelper));
        }
    }

    @Override // net.one97.paytm.AJRRechargePaymentActivity
    public void yx4qN1St(boolean z10, String str, PaytmSDKRequestClient paytmSDKRequestClient) {
        if (paytmSDKRequestClient == null) {
            net.one97.paytm.utils.UvR31Td.rjljd6i("AJRAddMoneyPaymentActivity", "creating deferred client:null");
            super.yx4qN1St(z10, str, this);
        } else {
            net.one97.paytm.utils.UvR31Td.rjljd6i("AJRAddMoneyPaymentActivity", "creating deferred client:not-null");
            super.yx4qN1St(z10, str, paytmSDKRequestClient);
        }
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
    public void createOrderInfoFragment(PaytmSDKRequestClient.ShowOrderInfoFragment showOrderInfoFragment, Object obj) {
    }
}
