package net.one97.paytm.dynamic.module.creditcard;

import Jk.lHPv.dmEsJK;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Calendar;
import java.util.HashMap;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import net.one97.paytm.AJRRechargePaymentActivity;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.deeplink.W7Cnq5;
import net.one97.paytm.dynamic.module.creditcard.helper.CCtoH5Response;
import net.one97.paytm.dynamic.module.creditcard.helper.PassbookAuthResponseModel;
import net.one97.paytm.dynamic.module.creditcard.helper.TokenModel;
import net.one97.paytm.dynamic.module.creditcard.helper.TokenizationApiResponse;
import net.one97.paytm.dynamic.module.creditcard.helper.UserInfo;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.VpaFetch;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.utils.O0DWnU;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.LNd998w;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p524r4.HicDZW;
import p624ud.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CreditImplProvider {
    private static final String BIN_NUMBER = "438106";
    private static final String BIN_NUMBER_STAGING = "438106";
    private static final String CATEGORY_ID = "156705";
    private static final String CATEGORY_ID_STAGING = "131655";
    private static String CC_AUTH_BASE_URL = "";
    public static final String CC_AUTH_URL_PROD = "https://accounts.paytm.com/";
    public static final String CC_AUTH_URL_STAGING = "https://accounts-staging.paytm.in/";
    private static final String PRODUCT_ID = "238990225";
    private static final String PRODUCT_ID_STAGING = "1200168078";
    private static final String TAG = "CreditImplProvider";
    private static String UTF_8 = "UTF-8";
    private static String errorDescription = "error_description";
    private static boolean isCancelClicked = false;
    private static CreditImplProvider mInstance = null;
    private static String networkUnavailable = "Network Unavailable";
    private static String productId = "product_id";
    private static String stagingText = "staging";
    public static final String tokenzationCardCardIdUrlStaging = "https://pgp-staging.paytm.in/billproxy/api/v2/creditCardId/cc/cardTokenize/request";
    public static final String tokenzationCardIdUrl = "https://securegw.paytm.in/billproxy/api/v2/creditCardId/cc/cardTokenize/request";
    public static final String tokenzationCardNumberUrl = "https://securegw.paytm.in/billproxy/api/v2/cardNumber/cc/cardTokenize/request";
    public static final String tokenzationCardNumberUrlStaging = "https://pgp-staging.paytm.in/billproxy/api/v2/cardNumber/cc/cardTokenize/request";
    public static final String tokenzationSavedCardUrl = "https://securegw.paytm.in/billproxy/api/v2/savedCardId/cc/cardTokenize/request";
    public static final String tokenzationSavedCardUrlStaging = "https://pgp-staging.paytm.in/billproxy/api/v2/savedCardId/cc/cardTokenize/request";
    private String panNumber = "";

    /* JADX INFO: Access modifiers changed from: private */
    public static void enablenativeSdk(final CJRRechargePayment cJRRechargePayment, final CJRRechargeCart cJRRechargeCart, final Context context, final RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
        if ("1".equals(cJRRechargePayment.isNativeEnabled())) {
            O0DWnU.aXYSYCVY(context.getApplicationContext(), cJRRechargePayment, new FetchPayOptionsListener() { // from class: net.one97.paytm.dynamic.module.creditcard.CreditImplProvider.5
                @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
                public void onPaymentOptionsError() {
                    CreditImplProvider.openPG(context, cJRRechargePayment, cJRRechargeCart, interfaceC2281RFQ3AA8);
                }

                @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
                public void onRequestEnd(CJPayMethodResponse cJPayMethodResponse, VpaFetch vpaFetch) {
                    PaytmSDK.setResponse(cJPayMethodResponse, vpaFetch);
                    CreditImplProvider.openPG(context, cJRRechargePayment, cJRRechargeCart, interfaceC2281RFQ3AA8);
                }

                @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
                public void onRequestStart() {
                }

                @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
                public void onPaymentOptionsReceived(CJPayMethodResponse cJPayMethodResponse) {
                }

                @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
                public void onVpaReceived(VpaFetch vpaFetch) {
                }
            });
        } else {
            openPG(context, cJRRechargePayment, cJRRechargeCart, interfaceC2281RFQ3AA8);
        }
    }

    public static /* synthetic */ void eszJ2B0a(Context context, UserInfo userInfo, String str, RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
        if (interfaceC2281RFQ3AA8 == null) {
        }
        if (str.startsWith("authantication_")) {
            getPasswordAuth(context, str.substring(15), interfaceC2281RFQ3AA8);
            return;
        }
        if (str.startsWith("checkout_")) {
            isCancelClicked = false;
            performTokenization(context, str.substring(9), interfaceC2281RFQ3AA8);
            return;
        }
        switch (str) {
            case "GTM_firstCardPassbookFlow":
                String strMO2eijT = GTMLoader.pGHyP().mO2eijT("firstCardPassbookFlow");
                if (TextUtils.isEmpty(strMO2eijT)) {
                    strMO2eijT = "https://webappsstatic.paytm.com/firstcard/v1/index.html?login";
                }
                interfaceC2281RFQ3AA8.onResult(Lx1jI.zDWsfFRp(context, strMO2eijT));
                break;
            case "GTM_getSavedCard":
                String strMO2eijT2 = GTMLoader.pGHyP().mO2eijT("get_saved_credit_card");
                if (TextUtils.isEmpty(strMO2eijT2)) {
                    strMO2eijT2 = "https://securegw.paytm.in/savedcardservice/savedcardOpenAPIService/savedcardsBycardTypeSsoToken";
                }
                interfaceC2281RFQ3AA8.onResult(Lx1jI.zDWsfFRp(context, strMO2eijT2));
                break;
            case "GTM_getLocation":
                interfaceC2281RFQ3AA8.onResult(GTMLoader.pGHyP().mO2eijT("getLocation") + Lx1jI.zDWsfFRp(context, ""));
                break;
            case "bankInfo":
                TokenModel tokenModel = new TokenModel();
                tokenModel.setProductId(CreditCardConstant.getProductId(context));
                interfaceC2281RFQ3AA8.onResult(tokenModel);
                break;
            case "GTM_creditCardPaymentDeepLink":
                String strMO2eijT3 = GTMLoader.pGHyP().mO2eijT("creditCardPaymentDeepLink");
                if (TextUtils.isEmpty(strMO2eijT3)) {
                    strMO2eijT3 = "paytmmp://utility_creditcard?url=https://catalog.paytm.com/v2/mobile/getproductlist/156705";
                }
                interfaceC2281RFQ3AA8.onResult(Lx1jI.zDWsfFRp(context, strMO2eijT3));
                break;
            case "GTM_firstCardFormFlow":
                String strMO2eijT4 = GTMLoader.pGHyP().mO2eijT("firstCardFormFlow");
                if (TextUtils.isEmpty(strMO2eijT4)) {
                    strMO2eijT4 = CreditCardInitActivity.PROD_URL;
                }
                interfaceC2281RFQ3AA8.onResult(Lx1jI.zDWsfFRp(context, strMO2eijT4));
                break;
            case "cancelCheckout":
                isCancelClicked = true;
                break;
            case "GTM_creditCardFetchBillPayment":
                String strMO2eijT5 = GTMLoader.pGHyP().mO2eijT("creditCardFetchBillPayment");
                if (TextUtils.isEmpty(strMO2eijT5)) {
                    strMO2eijT5 = "https://credit-card.paytm.com/creditCard/billing/v1/fetchDetails";
                }
                interfaceC2281RFQ3AA8.onResult(Lx1jI.zDWsfFRp(context, strMO2eijT5));
                break;
            case "GTM_creditCardCstVerticalId":
                String strMO2eijT6 = GTMLoader.pGHyP().mO2eijT("creditCardCstVerticalId");
                if (TextUtils.isEmpty(strMO2eijT6)) {
                    strMO2eijT6 = "750001";
                }
                interfaceC2281RFQ3AA8.onResult(strMO2eijT6);
                break;
            case "userInfo":
                interfaceC2281RFQ3AA8.onResult(userInfo);
                break;
            case "GTM_creditCardcaChachTime":
                String strMO2eijT7 = GTMLoader.pGHyP().mO2eijT("creditCardcaChachTime");
                if (TextUtils.isEmpty(strMO2eijT7)) {
                    strMO2eijT7 = "172800";
                }
                interfaceC2281RFQ3AA8.onResult(strMO2eijT7);
                break;
            case "firstName":
                interfaceC2281RFQ3AA8.onResult(Lx1jI.ax4dV(context));
                break;
            case "GTM_creditCardApplicationStatus":
                interfaceC2281RFQ3AA8.onResult(GTMLoader.pGHyP().mO2eijT("creditCardApplicationStatus") + Lx1jI.zDWsfFRp(context, ""));
                break;
            case "GTM_creditCardSubmitApplication":
                interfaceC2281RFQ3AA8.onResult(GTMLoader.pGHyP().mO2eijT("creditCardSubmitApplication") + Lx1jI.zDWsfFRp(context, ""));
                break;
            case "GTM_creditCardPassbookReadStatus":
                interfaceC2281RFQ3AA8.onResult(GTMLoader.pGHyP().mO2eijT("creditCardPassbookReadStatus") + Lx1jI.zDWsfFRp(context, ""));
                break;
            case "GTM_applicationFormFC":
                interfaceC2281RFQ3AA8.onResult(GTMLoader.pGHyP().mO2eijT("applicationFormFC") + Lx1jI.zDWsfFRp(context, ""));
                break;
            case "GTM_creditCardPassbookDetail":
                interfaceC2281RFQ3AA8.onResult(GTMLoader.pGHyP().mO2eijT("creditCardPassbookDetail") + Lx1jI.zDWsfFRp(context, ""));
                break;
            case "GTM_creditCardProductList":
                String strMO2eijT8 = GTMLoader.pGHyP().mO2eijT("creditCardProductList");
                if (TextUtils.isEmpty(strMO2eijT8)) {
                    strMO2eijT8 = "https://credit-card.paytm.com/creditCard/product/v1/fetchDetails";
                }
                interfaceC2281RFQ3AA8.onResult(Lx1jI.zDWsfFRp(context, strMO2eijT8));
                break;
            case "GTM_creditCardPassbookInfo":
                String strMO2eijT9 = GTMLoader.pGHyP().mO2eijT("creditCardPassbookInfo");
                if (TextUtils.isEmpty(strMO2eijT9)) {
                    strMO2eijT9 = "https://credit-card.paytm.com/creditCard/passbook/v1/show";
                }
                interfaceC2281RFQ3AA8.onResult(Lx1jI.zDWsfFRp(context, strMO2eijT9));
                break;
            case "GTM_paytmCCNameFor":
                String strMO2eijT10 = GTMLoader.pGHyP().mO2eijT("paytmCCNameFor");
                if (TextUtils.isEmpty(strMO2eijT10)) {
                    strMO2eijT10 = "For Paytm First Card";
                }
                interfaceC2281RFQ3AA8.onResult(strMO2eijT10);
                break;
            case "GTM_creditCardSubmitTnc":
                interfaceC2281RFQ3AA8.onResult(GTMLoader.pGHyP().mO2eijT("creditCardSubmitTnc") + Lx1jI.zDWsfFRp(context, ""));
                break;
            case "GTM_addressesV3":
                interfaceC2281RFQ3AA8.onResult(GTMLoader.pGHyP().mO2eijT("addressesV3") + Lx1jI.zDWsfFRp(context, ""));
                break;
            case "GTM_creditCardAuth2FA":
                interfaceC2281RFQ3AA8.onResult(GTMLoader.pGHyP().mO2eijT(CreditCardConstant.CREDIT_CARD_2FA) + Lx1jI.zDWsfFRp(context, ""));
                break;
            case "GTM_creditCardPincodeService":
                interfaceC2281RFQ3AA8.onResult(GTMLoader.pGHyP().mO2eijT("creditCardPincodeService") + Lx1jI.zDWsfFRp(context, ""));
                break;
            case "GTM_creditCardPollingtime":
                String strMO2eijT11 = GTMLoader.pGHyP().mO2eijT("creditCardPollingtime");
                if (TextUtils.isEmpty(strMO2eijT11)) {
                    strMO2eijT11 = "6";
                }
                interfaceC2281RFQ3AA8.onResult(strMO2eijT11);
                break;
            case "GTM_frequentOrders":
                String strMO2eijT12 = GTMLoader.pGHyP().mO2eijT("frequentOrders");
                if (TextUtils.isEmpty(strMO2eijT12)) {
                    strMO2eijT12 = "https://digitalproxy.paytm.com/v1/frequentorders";
                }
                interfaceC2281RFQ3AA8.onResult(Lx1jI.zDWsfFRp(context, strMO2eijT12));
                break;
            case "GTM_creditCardFaqURL":
                String strMO2eijT13 = GTMLoader.pGHyP().mO2eijT("creditCardFaqURL");
                if (TextUtils.isEmpty(strMO2eijT13)) {
                    strMO2eijT13 = "https://paytm.com/offer/paytm-credit-card-faqs/";
                }
                interfaceC2281RFQ3AA8.onResult(Lx1jI.zDWsfFRp(context, strMO2eijT13));
                break;
            case "GTM_creditCardProductListv2":
                interfaceC2281RFQ3AA8.onResult(GTMLoader.pGHyP().mO2eijT(dmEsJK.KKGRHWmyXnK) + Lx1jI.zDWsfFRp(context, ""));
                break;
            case "GTM_creditCardtnc":
                interfaceC2281RFQ3AA8.onResult(GTMLoader.pGHyP().mO2eijT("creditCardtnc") + Lx1jI.zDWsfFRp(context, ""));
                break;
            case "GTM_paytmCCName":
                String strMO2eijT14 = GTMLoader.pGHyP().mO2eijT("paytmCCName");
                if (TextUtils.isEmpty(strMO2eijT14)) {
                    strMO2eijT14 = CreditCardConstant.CREDIT_CARD_VERTICAL_NAME;
                }
                interfaceC2281RFQ3AA8.onResult(strMO2eijT14);
                break;
            default:
                interfaceC2281RFQ3AA8.onResult("");
                break;
        }
    }

    private static String getAuthPassBookBody(String str, Context context) {
        try {
            return "grant_type=" + URLEncoder.encode("password", UTF_8) + "&login_id=" + URLEncoder.encode(LNd998w.fk0tr(context), UTF_8) + "&login_secret=" + URLEncoder.encode(R7.MY3jR.aXYSYCVY(getBankKey(), str), UTF_8) + "&scope=" + URLEncoder.encode("BASIC", UTF_8) + "&login_id_type=" + URLEncoder.encode(HicDZW.KEY_PHONE, UTF_8) + "&login_secret_type=" + URLEncoder.encode("password", UTF_8);
        } catch (UnsupportedEncodingException e10) {
            e10.getMessage();
            return "";
        } catch (InvalidKeyException e11) {
            e11.getMessage();
            return "";
        } catch (NoSuchAlgorithmException e12) {
            e12.getMessage();
            return "";
        } catch (InvalidKeySpecException e13) {
            e13.getMessage();
            return "";
        } catch (BadPaddingException e14) {
            e14.getMessage();
            return "";
        } catch (IllegalBlockSizeException e15) {
            e15.getMessage();
            return "";
        } catch (NoSuchPaddingException e16) {
            e16.getMessage();
            return "";
        }
    }

    private static String getAuthorization() {
        return "Basic bWFya2V0LWFwcDo5YTA3MTc2Mi1hNDk5LTRiZDktOTE0YS00MzYxZTdjM2Y0YmM=";
    }

    public static String getBankKey() {
        return p480pl.MY3jR.mTWLV() ? "VVR" : "63uxcxggq6kqjjsgwagub2k877w562v0qnqgkzrki7203cjfr2fwnwuofewsnq5wjv4603cnhwz8dj14mujzmirehg6ysfjuyoua6qjlvnivcxhjk5xes68umpp4mmprs369wb7i4ifp212hvl";
    }

    private static String getBodyForVerifyAndCheckoutCall(TokenizationApiResponse tokenizationApiResponse, JSONObject jSONObject, Context context) {
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        try {
            jSONObject3.put("vertical_id", "");
            jSONObject3.put("qty", 1);
            if (jSONObject.has(SFMiYa.FAV_PRODUCT_ID)) {
                jSONObject3.put("product_id", jSONObject.getString(SFMiYa.FAV_PRODUCT_ID));
            } else if (p480pl.MY3jR.mTWLV()) {
                jSONObject3.put("product_id", PRODUCT_ID_STAGING);
            } else {
                jSONObject3.put(productId, PRODUCT_ID);
            }
            if (p480pl.MY3jR.mTWLV()) {
                jSONObject2.put("category_id", CATEGORY_ID_STAGING);
                jSONObject4.put("bin_number", "438106");
            } else {
                jSONObject2.put("category_id", CATEGORY_ID);
                jSONObject4.put("bin_number", "438106");
            }
            jSONObject2.put("recharge_number", tokenizationApiResponse.getBody().getMaskedCardNumber());
            jSONObject2.put(SFMiYa.CREDIT_CARD_CONFIG_2, tokenizationApiResponse.getBody().getCardToken());
            jSONObject2.put("token_id", tokenizationApiResponse.getBody().getCardToken());
            jSONObject2.put("price", jSONObject.getString("amount"));
            jSONObject2.put("totalamount", jSONObject.getString("amount"));
            jSONObject4.put("enable_visa_direct", "1");
            jSONObject4.put("customer_mobile", LNd998w.fk0tr(context));
            jSONObject4.put("id", LNd998w.gOqrBax(context));
            jSONObject4.put("enable_bill_payment", "1");
            jSONObject3.put("configuration", jSONObject2);
            jSONObject3.put("meta_data", jSONObject4);
            jSONArray.put(jSONObject3);
            jSONObject5.put("cart_items", jSONArray);
            jSONObject5.put("payment_request_type", SFMiYa.CART_VERIFY_TYPE);
        } catch (Exception e10) {
            e10.getMessage();
        }
        return jSONObject5.toString();
    }

    public static void getPasswordAuth(Context context, String str, final RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
        if (p480pl.MY3jR.mTWLV()) {
            CC_AUTH_BASE_URL = CC_AUTH_URL_STAGING;
        } else {
            CC_AUTH_BASE_URL = CC_AUTH_URL_PROD;
        }
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT(CreditCardConstant.CREDIT_CARD_2FA);
        if (TextUtils.isEmpty(strMO2eijT)) {
            strMO2eijT = CC_AUTH_BASE_URL + CreditCardConstant.CREDIT_CARD_2FA_URL;
        }
        HashMap map = new HashMap();
        map.put("Authorization", Lx1jI.m7KrVcu());
        map.put("Content-Type", "application/x-www-form-urlencoded");
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(context).setRequestHeaders(map).setVerticalId(CJRCommonNetworkCall.VerticalId.CST).setType(CJRCommonNetworkCall.MethodType.POST).setScreenName("CreditCardAuth").setRequestBody(getAuthPassBookBody(str, context)).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setUrl(strMO2eijT).setModel(new PassbookAuthResponseModel()).setPaytmCommonApiListener(new PaytmCommonApiListener() { // from class: net.one97.paytm.dynamic.module.creditcard.CreditImplProvider.1
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                NetworkResponse networkResponse = networkCustomError.networkResponse;
                String str2 = new String();
                try {
                    JSONObject jSONObject = new JSONObject(new String(networkResponse.data));
                    if (jSONObject.has(CreditImplProvider.errorDescription)) {
                        str2 = jSONObject.getString(CreditImplProvider.errorDescription);
                    } else if (!TextUtils.isEmpty(networkCustomError.getAlertMessage())) {
                        str2 = networkCustomError.getAlertMessage();
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
                TokenModel tokenModel = new TokenModel();
                if (TextUtils.isEmpty(str2)) {
                    tokenModel.setError("Something Went Wrong");
                } else {
                    tokenModel.setError(str2);
                }
                tokenModel.setErrorCode(i10);
                interfaceC2281RFQ3AA8.onResult(tokenModel);
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                TokenModel tokenModel = new TokenModel();
                tokenModel.setAccess_token(((PassbookAuthResponseModel) iJRPaytmDataModel).getAccessToken());
                interfaceC2281RFQ3AA8.onResult(tokenModel);
            }
        }).build();
        if (LNd998w.dhljW(context)) {
            cJRCommonNetworkCallBuild.performNetworkRequest();
            return;
        }
        TokenModel tokenModel = new TokenModel();
        tokenModel.setError(networkUnavailable);
        tokenModel.setErrorCode(10);
        interfaceC2281RFQ3AA8.onResult(tokenModel);
    }

    private static String getPaytmCardTokenizerBody(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put(jSONObject.getString("cardKeyInformation"), jSONObject.get("cardInfomation"));
        } catch (JSONException e10) {
            e10.getMessage();
        }
        try {
            jSONObject3.put("clientId", SDKConstants.APP);
            jSONObject3.put("signature", "");
            jSONObject3.put("requestTimeStamp", Calendar.getInstance().getTimeInMillis());
            jSONObject3.put("channelId", SDKConstants.APP);
            jSONObject3.put("version", "v2");
        } catch (JSONException e11) {
            e11.getMessage();
        }
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put(ScanNPayPaymentsConstants.BODY, jSONObject2);
            jSONObject4.put(ScanNPayPaymentsConstants.HEAD, jSONObject3);
        } catch (JSONException e12) {
            e12.getMessage();
        }
        return jSONObject4.toString();
    }

    public static void init(final Context context) {
        if (mInstance == null) {
            mInstance = new CreditImplProvider();
        }
        final UserInfo userInfo = new UserInfo();
        userInfo.setSso_token(O0DWnU.oZ7qYn(context));
        userInfo.setFirstName(Lx1jI.ax4dV(context));
        userInfo.setLastName(Lx1jI.pwNLHN6(context));
        userInfo.setDob(Lx1jI.cn2fu(context));
        userInfo.setMobileNo(LNd998w.fk0tr(context));
        userInfo.setUserId(LNd998w.gOqrBax(context));
        userInfo.setEmail(LNd998w.bsO5Vo(context));
        userInfo.setAuthorization(getAuthorization());
        RFQ3AA8.eszJ2B0a.eszJ2B0a(CreditCardConstant.CREDIT_CARD_VERTICAL_NAME, new RFQ3AA8.AAnYcst() { // from class: net.one97.paytm.dynamic.module.creditcard.MY3jR
            @Override // ud.RFQ3AA8.AAnYcst
            public final void eszJ2B0a(String str, RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
                CreditImplProvider.eszJ2B0a(context, userInfo, str, interfaceC2281RFQ3AA8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void openPG(Context context, CJRRechargePayment cJRRechargePayment, CJRRechargeCart cJRRechargeCart, RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
        Intent intent = new Intent(context, (Class<?>) AJRRechargePaymentActivity.class);
        intent.putExtra("Recharge_Payment_info", cJRRechargePayment);
        intent.setFlags(268435456);
        intent.putExtra(SFMiYa.INTENT_CART, cJRRechargeCart);
        W7Cnq5.eLbhX59K(intent, cJRRechargePayment);
        context.startActivity(intent);
        interfaceC2281RFQ3AA8.onResult(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void performCheckoutCall(final Context context, TokenizationApiResponse tokenizationApiResponse, JSONObject jSONObject, final CJRRechargeCart cJRRechargeCart, final RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
        String strFk0tr = GTMLoader.pGHyP().fk0tr();
        if (TextUtils.isEmpty(strFk0tr)) {
            sendError(10, "", interfaceC2281RFQ3AA8);
        }
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        HashMap mapAXYSYCVY = LNd998w.aXYSYCVY(map, context);
        mapAXYSYCVY.put(SFMiYa.KEY_WALLET_TOKEN, O0DWnU.rjljd6i(context));
        HashMap map2 = new HashMap();
        map2.put("client_id", Lx1jI.bzHsCEa());
        map2.put(SFMiYa.URL_NATIVE_WITHDRAW_KEY, "1");
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(context).setVerticalId(CJRCommonNetworkCall.VerticalId.EDUCATION).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(strFk0tr).setPath(null).setRequestBody(getBodyForVerifyAndCheckoutCall(tokenizationApiResponse, jSONObject, context)).setRequestHeaders(mapAXYSYCVY).setRequestQueryParamsMap(map2).setModel(new CJRRechargePayment()).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setCartUrlSigningNeeded(true).setDefaultParamsNeeded(true).setScreenName("PaytmFirstCreditCardBillPayment").setPaytmCommonApiListener(new PaytmCommonApiListener() { // from class: net.one97.paytm.dynamic.module.creditcard.CreditImplProvider.4
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                NetworkResponse networkResponse = networkCustomError.networkResponse;
                String str = new String();
                try {
                    JSONObject jSONObject2 = new JSONObject(new String(networkResponse.data));
                    if (jSONObject2.has(CreditImplProvider.errorDescription)) {
                        str = jSONObject2.getString(CreditImplProvider.errorDescription);
                    } else if (!TextUtils.isEmpty(networkCustomError.getAlertMessage())) {
                        str = networkCustomError.getAlertMessage();
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
                CreditImplProvider.sendError(i10, str, interfaceC2281RFQ3AA8);
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                if (CreditImplProvider.isCancelClicked) {
                    CreditImplProvider.isCancelClicked = false;
                } else {
                    CreditImplProvider.enablenativeSdk((CJRRechargePayment) iJRPaytmDataModel, cJRRechargeCart, context, interfaceC2281RFQ3AA8);
                }
            }
        }).setShouldSkipCache(true).setDefaultParamsNeeded(true).build();
        if (LNd998w.dhljW(context)) {
            cJRCommonNetworkCallBuild.performNetworkRequest();
        } else {
            sendError(10, networkUnavailable, interfaceC2281RFQ3AA8);
        }
    }

    public static void performTokenization(final Context context, String str, final RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
        String strMO2eijT;
        try {
            final JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("cardKeyInformation");
            string.getClass();
            switch (string) {
                case "creditCardId":
                    strMO2eijT = GTMLoader.pGHyP().mO2eijT("credit_card_tokenization_api_recentV2");
                    if (TextUtils.isEmpty(strMO2eijT)) {
                        strMO2eijT = !p480pl.MY3jR.mTWLV() ? tokenzationCardIdUrl : tokenzationCardCardIdUrlStaging;
                        break;
                    }
                    break;
                case "savedCardId":
                    strMO2eijT = GTMLoader.pGHyP().mO2eijT("credit_card_tokenization_api_savedV2");
                    if (TextUtils.isEmpty(strMO2eijT)) {
                        strMO2eijT = !p480pl.MY3jR.mTWLV() ? tokenzationSavedCardUrl : tokenzationSavedCardUrlStaging;
                        break;
                    }
                    break;
                case "cardNumber":
                    strMO2eijT = GTMLoader.pGHyP().mO2eijT("credit_card_tokenization_api_cardEntryV2");
                    if (TextUtils.isEmpty(strMO2eijT)) {
                        strMO2eijT = !p480pl.MY3jR.mTWLV() ? tokenzationCardNumberUrl : tokenzationCardNumberUrlStaging;
                        break;
                    }
                    break;
                default:
                    sendError(10, "Unknown CardInformation Key", interfaceC2281RFQ3AA8);
                    return;
            }
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put(SDKConstants.KEY_SSO_TOKEN, O0DWnU.oZ7qYn(context));
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(context).setRequestHeaders(map).setVerticalId(CJRCommonNetworkCall.VerticalId.CST).setType(CJRCommonNetworkCall.MethodType.POST).setScreenName("CreditCardBillPayment").setRequestBody(getPaytmCardTokenizerBody(jSONObject)).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setUrl(strMO2eijT).setModel(new TokenizationApiResponse()).setPaytmCommonApiListener(new PaytmCommonApiListener() { // from class: net.one97.paytm.dynamic.module.creditcard.CreditImplProvider.2
                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                    NetworkResponse networkResponse = networkCustomError.networkResponse;
                    String str2 = new String();
                    try {
                        JSONObject jSONObject2 = new JSONObject(new String(networkResponse.data));
                        if (jSONObject2.has(CreditImplProvider.errorDescription)) {
                            str2 = jSONObject2.getString(CreditImplProvider.errorDescription);
                        } else if (!TextUtils.isEmpty(networkCustomError.getAlertMessage())) {
                            str2 = networkCustomError.getAlertMessage();
                        }
                    } catch (Exception e10) {
                        e10.getMessage();
                    }
                    CreditImplProvider.sendError(i10, str2, interfaceC2281RFQ3AA8);
                }

                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                    if (CreditImplProvider.isCancelClicked) {
                        CreditImplProvider.isCancelClicked = false;
                        return;
                    }
                    CreditImplProvider.performVerify(context, jSONObject, (TokenizationApiResponse) iJRPaytmDataModel, interfaceC2281RFQ3AA8);
                }
            }).build();
            if (LNd998w.dhljW(context)) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                sendError(10, networkUnavailable, interfaceC2281RFQ3AA8);
            }
        } catch (Exception e10) {
            e10.getMessage();
            sendError(10, "", interfaceC2281RFQ3AA8);
        }
    }

    public static void performVerify(final Context context, final JSONObject jSONObject, final TokenizationApiResponse tokenizationApiResponse, final RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
        String strEgsKh = GTMLoader.pGHyP().egsKh();
        if (TextUtils.isEmpty(strEgsKh)) {
            sendError(10, "", interfaceC2281RFQ3AA8);
            return;
        }
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        HashMap mapAXYSYCVY = LNd998w.aXYSYCVY(map, context);
        mapAXYSYCVY.put(SFMiYa.KEY_WALLET_TOKEN, O0DWnU.rjljd6i(context));
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(context).setVerticalId(CJRCommonNetworkCall.VerticalId.EDUCATION).setType(CJRCommonNetworkCall.MethodType.POST).setUrl(strEgsKh).setPath(null).setRequestBody(getBodyForVerifyAndCheckoutCall(tokenizationApiResponse, jSONObject, context)).setRequestHeaders(mapAXYSYCVY).setModel(new CJRRechargeCart()).setDefaultParamsNeeded(true).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setScreenName("PaytmFirstCreditCardBillPayment").setPaytmCommonApiListener(new PaytmCommonApiListener() { // from class: net.one97.paytm.dynamic.module.creditcard.CreditImplProvider.3
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                NetworkResponse networkResponse = networkCustomError.networkResponse;
                String str = new String();
                try {
                    JSONObject jSONObject2 = new JSONObject(new String(networkResponse.data));
                    if (jSONObject2.has(CreditImplProvider.errorDescription)) {
                        str = jSONObject2.getString(CreditImplProvider.errorDescription);
                    } else if (!TextUtils.isEmpty(networkCustomError.getAlertMessage())) {
                        str = networkCustomError.getAlertMessage();
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
                CreditImplProvider.sendError(i10, str, interfaceC2281RFQ3AA8);
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                if (CreditImplProvider.isCancelClicked) {
                    CreditImplProvider.isCancelClicked = false;
                    return;
                }
                CreditImplProvider.performCheckoutCall(context, tokenizationApiResponse, jSONObject, (CJRRechargeCart) iJRPaytmDataModel, interfaceC2281RFQ3AA8);
            }
        }).setShouldSkipCache(true).setDefaultParamsNeeded(true).build();
        if (LNd998w.dhljW(context)) {
            cJRCommonNetworkCallBuild.performNetworkRequest();
        } else {
            sendError(10, networkUnavailable, interfaceC2281RFQ3AA8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendError(int i10, String str, RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
        TokenModel tokenModel = new TokenModel();
        if (TextUtils.isEmpty(str)) {
            tokenModel.setError("Something Went Wrong");
        } else {
            tokenModel.setError(str);
        }
        tokenModel.setErrorCode(i10);
        CCtoH5Response cCtoH5Response = new CCtoH5Response();
        cCtoH5Response.setData(tokenModel);
        interfaceC2281RFQ3AA8.onResult(new Gson().toJson(cCtoH5Response));
    }

    public void checkDeepLinking(Context context, String str) {
        p745yi.MY3jR.aXYSYCVY(context, str);
    }

    public static void cancelNetworkCalls(RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
    }
}
