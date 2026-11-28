package net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.common.entity.weex.WXNetworkResponse;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRCart;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRCartProduct;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRCategoryMap;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRShoppingCart;
import net.one97.paytm.dynamic.module.mall.communicator.entity.ItemBreakup;
import net.one97.paytm.dynamic.module.mall.communicator.entity.StringModel;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MPH5EventManager;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MallNetworkManager;
import net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRAppUtility;
import net.one97.paytm.dynamic.module.mall.communicator.util.CommonUtil;
import net.one97.paytm.dynamic.module.mall.communicator.util.NativeCallback;
import net.one97.paytm.dynamic.module.mall.communicator.util.WeexSerializer;
import net.one97.paytm.dynamic.module.mall.emiSubvention.fragment.EMIOrderReviewFragment;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.NativeSdkPromoHelper;
import net.one97.paytm.nativesdk.Utils.GzipUtils;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener;
import net.one97.paytm.nativesdk.app.VerifyPromoResultListener;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.CreateOrderResponse;
import net.one97.paytm.nativesdk.common.model.GroupedMerchantPayOption;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.emiSubvention.EmiPojoCreater;
import net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.CJRPromoData;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.utils.O0DWnU;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MallPGHelper {
    private static final String EVENT_PAYMENT_INSTRUMENT_MISSING = "PAYMENT_INSTRUMENT_MISSING";
    private static final String TAG = "MallPGHelper";
    private static String bankOfferTag = "PAYTM_PAYMENT_OFFER";
    private static String bankPromoCode;
    private static VerifyPromoResultListener verifyPromoCodeResultListener;
    private final String EVENT_PROGRESS_DIALOG = "PROGRESS_DIALOG";
    private final String EVENT_PROMO_FETCH_ERROR = "PROMO_ERROR";
    private final String EVENT_PROMO_APPLY_SUCCESS = "APPLY_PROMO_SUCCESS";
    private final String EVENT_APPLY_PROMO_ERROR = "APPLY_PROMO_ERROR";
    private final String EVENT_CHECKOUT_ERROR = "CHECKOUT_ERROR";
    private final String EVENT_REMOVE_INTENT = "REMOVE_INTENT";
    private final int CUSTOM_MANUAL_ERROR_STATUS_CODE = -101;
    private final String MALL_PG_ERROR = "Error";
    private final String MALL_PG_MESSAGE = "message";
    private final String MALL_PG_PAYMENT_INTENT = "payment_intent";
    private final String MALL_PG_PAYMENT_OFFER = "payment_offers_applied";
    private final String MALL_PG_EMI_PLAN = "emi_plans";
    private final String MALL_PG_OBJECT = SFMiYa.PARAM_TYPE_OBJECT;
    private final String MALL_PG_ADDITIONAL_INFO = "additional_info";
    private final String MALL_PG_CLOSE_KEY = "closePgWithoutError";
    private final String itemKey = TooltipItemAddressModel.TYPE_ITEM;
    private final String promoKey = SFMiYa.PUSH_RECHARGE_PROMO;
    private final String offerApplyUrlKey = "offerApplyUrl";
    private final String productIdKey = "product_id";
    private final String promoCodeKey = "code";
    private final String paymentFiltersKey = "paymentFilters";
    private final String campaignTypeKey = "campaignType";

    /* JADX INFO: Access modifiers changed from: private */
    public void applyItemPromoWithBankApi(Activity activity, String str, NativeCallback nativeCallback, String str2, String str3, JSONObject jSONObject, NetworkResponse networkResponse, String str4) {
        if (isSuccessResponse(str) && getPaymentInstruments(str) != null && isBankOfferType(jSONObject)) {
            handleBankOffer(activity, nativeCallback, getSsoToken(activity), str, str2, str3, networkResponse, str4, false);
        } else {
            provideCallbackForPromoApply(nativeCallback, str);
        }
        invokeCallback(nativeCallback, showProgress(false));
    }

    private JSONObject convertToJson(String str) {
        try {
            return new JSONObject(str);
        } catch (JSONException e10) {
            e10.getMessage();
            return null;
        }
    }

    private HashMap<String, Object> errorPromoResponse(String str, NetworkCustomError networkCustomError) {
        WXNetworkResponse wXNetworkResponse;
        byte[] bArr;
        String alertMessage = (networkCustomError == null || networkCustomError.getStatusCode() != -101 || TextUtils.isEmpty(networkCustomError.getAlertMessage())) ? "Please try again after sometime" : networkCustomError.getAlertMessage();
        if (networkCustomError == null || networkCustomError.getStatusCode() == 0 || networkCustomError.getStatusCode() == -101) {
            wXNetworkResponse = new WXNetworkResponse(0, Collections.singletonMap("Error".toLowerCase(), alertMessage));
        } else {
            int statusCode = networkCustomError.getStatusCode();
            NetworkResponse networkResponse = networkCustomError.networkResponse;
            wXNetworkResponse = new WXNetworkResponse(statusCode, parseData((networkResponse == null || (bArr = networkResponse.data) == null || bArr.length <= 0) ? networkCustomError.getAlertMessage() : new String(bArr)), null);
        }
        return new HashMap<String, Object>(str, new Gson().toJson(wXNetworkResponse)) { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.6
            final /* synthetic */ String val$event;
            final /* synthetic */ String val$json;

            {
                this.val$event = str;
                this.val$json = str;
                put(str, str);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void errorPromoVerify(NetworkCustomError networkCustomError, VerifyPromoResultListener verifyPromoResultListener) {
        NetworkResponse networkResponse;
        if (networkCustomError == null || (networkResponse = networkCustomError.networkResponse) == null || networkResponse.data == null) {
            handleApplyPromoErrorResponse(verifyPromoResultListener, networkCustomError);
            return;
        }
        String errorResponse = CommonUtil.parseErrorResponse(networkCustomError);
        if (TextUtils.isEmpty(errorResponse)) {
            handleApplyPromoErrorResponse(verifyPromoResultListener, networkCustomError);
        } else {
            verifyPromoResultListener.onVerifyPromoError(errorResponse);
        }
    }

    private String errorResponse(NetworkCustomError networkCustomError) {
        if (networkCustomError != null) {
            try {
                if (networkCustomError.getNetworkResponse() != null && networkCustomError.getNetworkResponse().data != null) {
                    String str = networkCustomError.getNetworkResponse().headers.get("Content-Encoding");
                    return (TextUtils.isEmpty(str) || !"gzip".equalsIgnoreCase(str)) ? new String(networkCustomError.getNetworkResponse().data) : GzipUtils.convertString(GzipUtils.convertReader(networkCustomError.getNetworkResponse().data));
                }
            } catch (Exception unused) {
            }
        }
        return "";
    }

    private double getAmount(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectConvertToJson = convertToJson(str);
        if (jSONObjectConvertToJson == null || (jSONObjectOptJSONObject = jSONObjectConvertToJson.optJSONObject("paymentInfo")) == null) {
            return 0.0d;
        }
        return jSONObjectOptJSONObject.optJSONObject("txnAmount").optDouble("value");
    }

    private PaytmSDKRequestClient.ApiResponseError getApiError(NetworkCustomError networkCustomError, boolean z10) {
        String strOptString;
        String strOptString2;
        JSONObject jSONObjectConvertToJson = convertToJson(getErrorResponse(networkCustomError));
        if (jSONObjectConvertToJson != null) {
            strOptString = jSONObjectConvertToJson.optString("Error".toLowerCase());
            strOptString2 = jSONObjectConvertToJson.optString("error_title");
        } else {
            strOptString = "";
            strOptString2 = "";
        }
        PaytmSDKRequestClient.ApiResponseError apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
        apiResponseError.setShouldClosePG(z10);
        apiResponseError.setStatusCode(networkCustomError.getStatusCode());
        apiResponseError.setErrorTitle(strOptString2);
        apiResponseError.setErrorMsg(strOptString);
        try {
            String strErrorResponse = errorResponse(networkCustomError);
            if (!TextUtils.isEmpty(strErrorResponse)) {
                JSONObject jSONObject = new JSONObject(strErrorResponse);
                if (jSONObject.has("additional_info")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("additional_info");
                    if (jSONObject2.has("closePgWithoutError")) {
                        apiResponseError.setClosePgWithoutError(jSONObject2.getBoolean("closePgWithoutError"));
                        return apiResponseError;
                    }
                }
            }
        } catch (JSONException e10) {
            e10.getMessage();
        }
        return apiResponseError;
    }

    private String getBanksUrl(String str) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter(EmiPojoCreater.EMI_BANK_DETAILS, String.valueOf(1)).build().toString();
        } catch (Exception e10) {
            e10.getMessage();
            return str;
        }
    }

    private double getCartData(String str, String str2) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e10) {
            e10.getMessage();
            jSONObject = null;
        }
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("cart")) == null) {
            return 0.0d;
        }
        return Double.parseDouble(String.valueOf(jSONObjectOptJSONObject.optInt(str2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getCartError(String str) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e10) {
            e10.getMessage();
            jSONObject = null;
        }
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("cart")) == null) {
            return "";
        }
        try {
            return jSONObjectOptJSONObject.getString("Error".toLowerCase());
        } catch (NumberFormatException e11) {
            e11.getMessage();
            return "";
        } catch (JSONException e12) {
            e12.getMessage();
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getCategoryMapData(CJRCartProduct cJRCartProduct) {
        CJRCategoryMap cJRCategoryMap;
        ArrayList<CJRCategoryMap> categoryMap = cJRCartProduct.getCategoryMap();
        return (categoryMap == null || categoryMap.size() <= 0 || (cJRCategoryMap = categoryMap.get(categoryMap.size() + (-1))) == null) ? "" : cJRCategoryMap.getUrlKey();
    }

    private String getCheckoutBody(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObjectConvertToJson = convertToJson(str);
        if (jSONObjectConvertToJson == null) {
            return "";
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectConvertToJson.optJSONObject(ScanNPayPaymentsConstants.BODY);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObjectOptJSONObject.put("payment_intent", new JSONArray(str2));
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
        if (jSONObject != null) {
            try {
                jSONObjectOptJSONObject.put("payment_offers_applied", jSONObject);
            } catch (JSONException e11) {
                e11.getMessage();
            }
        }
        if (jSONObject2 != null) {
            try {
                jSONObjectOptJSONObject.put("emi_plans", jSONObject2);
            } catch (JSONException e12) {
                e12.getMessage();
            }
        }
        return jSONObjectOptJSONObject.toString();
    }

    private HashMap<String, String> getCheckoutHeaders(JSONObject jSONObject) {
        HashMap<String, Object> jSONObject2;
        HashMap<String, String> map = new HashMap<>();
        if (jSONObject != null && (jSONObject2 = getJSONObject(jSONObject.optString("headers"))) != null) {
            for (String str : jSONObject2.keySet()) {
                map.put(str, String.valueOf(jSONObject2.get(str)));
            }
        }
        return map;
    }

    private PaytmSDKRequestClient.ApiResponseError getCustomApiError(boolean z10) {
        PaytmSDKRequestClient.ApiResponseError apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
        apiResponseError.setShouldClosePG(z10);
        apiResponseError.setStatusCode(200);
        apiResponseError.setErrorTitle("Error");
        apiResponseError.setErrorMsg("Unable to fetchPaymentInstruments");
        return apiResponseError;
    }

    private NetworkCustomError getCustomError(String str, NetworkResponse networkResponse) {
        return new NetworkCustomError(networkResponse);
    }

    private HashMap<String, Object> getDataMap(CJRCartProduct cJRCartProduct, String str) {
        return new HashMap<String, Object>(cJRCartProduct, str) { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.4
            final /* synthetic */ CJRCartProduct val$product;
            final /* synthetic */ String val$promoApplyUrl;

            {
                this.val$product = cJRCartProduct;
                this.val$promoApplyUrl = str;
                put("NAME", cJRCartProduct.getName());
                put("PRODUCT_ID", cJRCartProduct.getProductId());
                put(Constants.KEY_CATEGORY_MAP, MallPGHelper.this.getCategoryMapData(cJRCartProduct));
                put(Constants.KEY_DISCOVERABILITY, MallPGHelper.this.isOnlineCart(str));
            }
        };
    }

    public static String getEMIApplyPromoUrl(String str) {
        Uri uri;
        try {
            uri = Uri.parse(str);
        } catch (Exception e10) {
            e10.getMessage();
            uri = null;
        }
        if (uri != null) {
            try {
                return uri.buildUpon().appendQueryParameter("fetch_emi_details", String.valueOf(1)).build().toString();
            } catch (Exception e11) {
                e11.getMessage();
            }
        }
        return str;
    }

    private PaytmSDKRequestClient.ApiResponseError getEmiApiError(NetworkCustomError networkCustomError) {
        PaytmSDKRequestClient.ApiResponseError apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
        apiResponseError.setShouldClosePG(true);
        apiResponseError.setStatusCode(networkCustomError.getStatusCode());
        apiResponseError.setErrorTitle(getErrorTitle(getErrorResponse(networkCustomError)));
        apiResponseError.setErrorMsg(getErrorText(getErrorResponse(networkCustomError)));
        return apiResponseError;
    }

    private String getEmiCheckoutBody(String str) throws JSONException {
        JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(SFMiYa.PARAM_TYPE_OBJECT);
        JSONObject jSONObject = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.getJSONObject("emi_plans") : null;
        return jSONObject != null ? jSONObject.toString() : "";
    }

    private String getErrorResponse(NetworkCustomError networkCustomError) {
        NetworkResponse networkResponse;
        byte[] bArr;
        return (networkCustomError == null || (networkResponse = networkCustomError.networkResponse) == null || (bArr = networkResponse.data) == null) ? "" : new String(bArr);
    }

    private String getErrorText(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject responseObject = getResponseObject(str);
        String strOptString = (responseObject == null || (jSONObjectOptJSONObject = responseObject.optJSONObject("message")) == null) ? "" : jSONObjectOptJSONObject.optString("message");
        return TextUtils.isEmpty(strOptString) ? "Something went wrong" : strOptString;
    }

    private String getErrorTitle(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject responseObject = getResponseObject(str);
        String strOptString = (responseObject == null || (jSONObjectOptJSONObject = responseObject.optJSONObject("message")) == null) ? "" : jSONObjectOptJSONObject.optString("title");
        return TextUtils.isEmpty(strOptString) ? "Error" : strOptString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getFinalPrice(String str) {
        CJRCart cart;
        CJRShoppingCart cJRShoppingCart = (CJRShoppingCart) WeexSerializer.convertToPojo(str, CJRShoppingCart.class);
        if (cJRShoppingCart == null || (cart = cJRShoppingCart.getCart()) == null) {
            return "";
        }
        String finalPrice = cart.getFinalPrice();
        return TextUtils.isEmpty(finalPrice) ? "" : finalPrice;
    }

    private Map<String, String> getHeaders() {
        return new HashMap<String, String>() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.18
            {
                put("sso_token", MallPGHelper.this.getSsoToken(CJRJarvisApplication.getAppContext()));
                put("Content-Type", "application/json");
            }
        };
    }

    private HashMap<String, Object> getJSONObject(String str) {
        return (HashMap) new Gson().fromJson(str, new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.11
        }.getType());
    }

    private String getMId(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectConvertToJson = convertToJson(str);
        return (jSONObjectConvertToJson == null || (jSONObjectOptJSONObject = jSONObjectConvertToJson.optJSONObject("paymentInfo")) == null) ? "" : jSONObjectOptJSONObject.optString("mid");
    }

    private String getManualPromoUrl(String str) {
        return Uri.parse(str).buildUpon().appendQueryParameter("manual_promocode", String.valueOf(1)).build().toString();
    }

    private CJPayMethodResponse getPaymentInstruments(String str) {
        return RequestHelper.getPaymentInstruments(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getPaymentIntent(ArrayList<PaymentIntent> arrayList) {
        return new Gson().toJson(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<CJRPromoData> getPromoDataArray(String str, String str2, boolean z10) {
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = new ArrayList();
        try {
            jSONArray = new JSONArray(str);
        } catch (JSONException e10) {
            e10.getMessage();
        }
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                CJRPromoData promoDataObject = RequestHelper.getPromoDataObject(jSONArray.getJSONObject(i10));
                if (z10) {
                    arrayList.add(promoDataObject);
                } else if (promoDataObject != null && str2 != null && str2.equalsIgnoreCase(promoDataObject.getPromocode())) {
                    arrayList.add(promoDataObject);
                }
            } catch (JSONException e11) {
                e11.getMessage();
            }
        }
        return arrayList;
    }

    private JSONObject getResponseObject(String str) {
        JSONObject jSONObjectConvertToJson = convertToJson(str);
        return jSONObjectConvertToJson != null ? jSONObjectConvertToJson.optJSONObject("status") : new JSONObject();
    }

    private PaytmSDKRequestClient.VerifyResponseData getResponseParams(String str, String str2) {
        PaytmSDKRequestClient.VerifyResponseData verifyResponseData = new PaytmSDKRequestClient.VerifyResponseData();
        verifyResponseData.setPaytmCashBack(getCartData(str, "paytm_cashback"));
        verifyResponseData.setPaytmDiscount(getCartData(str, "paytm_discount"));
        verifyResponseData.setMid(getMId(str));
        verifyResponseData.setFreebieItems(RequestHelper.getPromoDataArray(str, str2));
        verifyResponseData.setIs8DigitBin(is8DigitBin(str));
        return verifyResponseData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getSsoToken(Context context) {
        String strOZ7qYn = O0DWnU.oZ7qYn(context);
        return strOZ7qYn == null ? "" : strOZ7qYn;
    }

    private String getStringFromJson(String str, String str2) {
        JSONObject jSONObjectConvertToJson = convertToJson(str);
        return jSONObjectConvertToJson != null ? jSONObjectConvertToJson.optString(str2) : "";
    }

    private String getTenureRequestBody(BankData bankData, ArrayList<PaymentIntent> arrayList, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.putOpt("action", "setemifilter");
        } catch (JSONException e10) {
            e10.getMessage();
        }
        if (jSONObject != null) {
            try {
                jSONObject2.putOpt("payment_offers_applied", jSONObject);
            } catch (JSONException e11) {
                e11.getMessage();
            }
        }
        if (bankData != null) {
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.putOpt(SDKConstants.KEY_BANK_CODE, bankData.getBankCode());
                jSONObject4.putOpt("cardType", bankData.getCardType());
                jSONObject2.putOpt("emi_filters", jSONObject4);
            } catch (JSONException e12) {
                e12.getMessage();
            }
        }
        if (arrayList != null) {
            try {
                jSONObject2.put("payment_intent", new JSONArray(new Gson().toJson(arrayList)));
            } catch (JSONException e13) {
                e13.getMessage();
            }
        }
        try {
            jSONObject3.putOpt(SFMiYa.PARAM_TYPE_OBJECT, jSONObject2);
        } catch (JSONException e14) {
            e14.getMessage();
        }
        return jSONObject3.toString();
    }

    private String getValidateTenureRequestBody(String str, String str2, ArrayList<PaymentIntent> arrayList, JSONObject jSONObject) {
        HashMap<String, ItemBreakup> emiOffers;
        ItemBreakup itemBreakup;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (str2 != null) {
            try {
                jSONObject2.put(SFMiYa.EMI_PLAN_ID, str2);
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
        CJRShoppingCart cJRShoppingCart = (CJRShoppingCart) WeexSerializer.convertToPojo(str, CJRShoppingCart.class);
        ArrayList<CJRCartProduct> cartItems = (cJRShoppingCart == null || cJRShoppingCart.getCart() == null || cJRShoppingCart.getCart().getCartItems() == null) ? null : cJRShoppingCart.getCart().getCartItems();
        if (cartItems != null && cartItems.size() > 0) {
            for (int i10 = 0; i10 < cartItems.size(); i10++) {
                if (cartItems.get(i10) != null && cartItems.get(i10).getEmiOffers() != null && (emiOffers = cartItems.get(i10).getEmiOffers()) != null && (itemBreakup = emiOffers.get(str2)) != null) {
                    JSONObject jSONObject4 = new JSONObject();
                    try {
                        if (itemBreakup.getOfferId() != null) {
                            jSONObject4.putOpt("offer_id", itemBreakup.getOfferId());
                        }
                        jSONObject3.putOpt(cartItems.get(i10).getItemID(), jSONObject4);
                    } catch (JSONException e11) {
                        e11.getMessage();
                    }
                }
            }
        }
        try {
            jSONObject2.putOpt("item_map", jSONObject3);
        } catch (JSONException e12) {
            e12.getMessage();
        }
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        try {
            jSONObject5.putOpt("action", "setemiplan");
        } catch (JSONException e13) {
            e13.getMessage();
        }
        try {
            jSONObject6.put("emi_plans", jSONObject2);
        } catch (JSONException e14) {
            e14.getMessage();
        }
        if (jSONObject != null) {
            try {
                jSONObject6.putOpt("payment_offers_applied", jSONObject);
            } catch (JSONException e15) {
                e15.getMessage();
            }
        }
        if (arrayList != null) {
            try {
                jSONObject6.put("payment_intent", new JSONArray(new Gson().toJson(arrayList)));
            } catch (JSONException e16) {
                e16.getMessage();
            }
        }
        try {
            jSONObject5.put(SFMiYa.PARAM_TYPE_OBJECT, jSONObject6);
        } catch (JSONException e17) {
            e17.getMessage();
        }
        return jSONObject5.toString();
    }

    private void handleApplyPromoErrorResponse(VerifyPromoResultListener verifyPromoResultListener, NetworkCustomError networkCustomError) {
        if (verifyPromoResultListener != null) {
            verifyPromoResultListener.onVerifyPromoError(getErrorText(getErrorResponse(networkCustomError)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleApplyPromoSuccessResponse(String str, NativeCallback nativeCallback, VerifyPromoResultListener verifyPromoResultListener, String str2) {
        provideCallbackForPromoApply(nativeCallback, str);
        if (isEmiSuccessResponse(str)) {
            verifyPromoResultListener.onVerifyPromoSuccess(getPaymentInstruments(str), true, getResponseParams(str, str2));
        } else {
            verifyPromoResultListener.onVerifyPromoError(getCartError(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleApplyPromowithIntentResponse(String str, NativeCallback nativeCallback, VerifyPromoResultListener verifyPromoResultListener, String str2, String str3) {
        if (isEmiSuccessResponse(str)) {
            setPayIntent(str, nativeCallback, verifyPromoResultListener, str2, str3);
        } else if (verifyPromoResultListener != null) {
            verifyPromoResultListener.onVerifyPromoError(getCartError(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAuthError(NativeCallback nativeCallback, NetworkCustomError networkCustomError, VerifyPromoResultListener verifyPromoResultListener) {
        handlePromoAPIErrorResponse("APPLY_PROMO_ERROR", nativeCallback, networkCustomError);
        verifyPromoResultListener.onVerifyPromoError(Constants.AUTH_ERROR);
    }

    private void handleBankOffer(Activity activity, final NativeCallback nativeCallback, String str, String str2, final String str3, final String str4, NetworkResponse networkResponse, final String str5, final boolean z10) {
        CJPayMethodResponse paymentInstruments = getPaymentInstruments(str2);
        if (paymentInstruments == null || paymentInstruments.getBody() == null || paymentInstruments.getBody().getMerchantPayOption() == null) {
            showPromoError(nativeCallback, activity.getResources().getString(R.string.error_message_manual_promo), networkResponse);
            return;
        }
        GroupedMerchantPayOption merchantPayOption = paymentInstruments.getBody().getMerchantPayOption();
        if ((merchantPayOption.getPaymentModes() != null && !merchantPayOption.getPaymentModes().isEmpty()) || ((merchantPayOption.getSavedInstruments() != null && !merchantPayOption.getSavedInstruments().isEmpty()) || (merchantPayOption.getUpiProfile() != null && merchantPayOption.getUpiProfile().getRespDetails() != null && merchantPayOption.getUpiProfile().getRespDetails().getProfileDetail() != null && merchantPayOption.getUpiProfile().getRespDetails().getProfileDetail().getBankAccounts() != null))) {
            new NativeSdkPromoHelper(getMId(str2), str, "mall").openPromoPayOptionsBottomSheet(((FragmentActivity) FragmentActivity.class.cast(activity)).getSupportFragmentManager(), getAmount(str2), paymentInstruments, getResponseParams(str2, ""), new VerifyPromoCallbackListener() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.13
                @Override // net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener
                public void clearPromoCode(String str6, final PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener) {
                    MallPGHelper.this.removePaymentIntent(str3, nativeCallback, new PaytmSDKRequestClient.OtherPayOptionsListener() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.13.1
                        @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.OtherPayOptionsListener
                        public void onError(PaytmSDKRequestClient.ApiResponseError apiResponseError) {
                            MallPGHelper.this.refreshPromoIntent();
                            PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener2 = applyAnotherOfferListener;
                            if (applyAnotherOfferListener2 != null) {
                                applyAnotherOfferListener2.onError(apiResponseError);
                            }
                        }

                        @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.OtherPayOptionsListener
                        public void setFetchPayOptionsResponse(CJPayMethodResponse cJPayMethodResponse, double d10) {
                            MallPGHelper.this.refreshPromoIntent();
                            PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener2 = applyAnotherOfferListener;
                            if (applyAnotherOfferListener2 != null) {
                                applyAnotherOfferListener2.onSuccess();
                            }
                        }
                    }, false);
                }

                @Override // net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener
                public void onPaymentIntentSelected(String str6, ArrayList<PaymentIntent> arrayList, String str7, VerifyPromoResultListener verifyPromoResultListener) {
                    PromoHelper.INSTANCE.getInstance().setPaymentIntent(arrayList);
                    MallPGHelper.bankPromoCode = str4;
                    MallPGHelper.verifyPromoCodeResultListener = verifyPromoResultListener;
                    MallPGHelper mallPGHelper = MallPGHelper.this;
                    mallPGHelper.requestPromoApplywithPayIntent(str5, str4, nativeCallback, mallPGHelper.getPaymentIntent(arrayList), verifyPromoResultListener, str3, z10);
                }

                @Override // net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener
                public void onPromoSelected(String str6, int i10, String str7, VerifyPromoResultListener verifyPromoResultListener) {
                }
            });
        } else {
            Toast.makeText(activity, activity.getResources().getString(R.string.error_message_manual_promo), 0).show();
            invokeCallback(nativeCallback, showProgress(false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCheckoutErrorResponse(NetworkCustomError networkCustomError, PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse, NativeCallback nativeCallback) {
        onCheckoutResponse.onCheckoutError(getApiError(networkCustomError, true));
        nativeCallback.invokeAndKeepAlive(errorPromoResponse("CHECKOUT_ERROR", networkCustomError));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCheckoutSuccessResponse(String str, PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse) {
        PaytmSDKRequestClient.CheckoutResponseData checkoutResponseData = new PaytmSDKRequestClient.CheckoutResponseData();
        checkoutResponseData.setCreateOrderResponse((CreateOrderResponse) new Gson().fromJson(str, CreateOrderResponse.class));
        onCheckoutResponse.onCheckoutSuccess(checkoutResponseData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleEmiError(ISubventionProvider.IBankErrorListener iBankErrorListener, NetworkCustomError networkCustomError, NativeCallback nativeCallback) {
        nativeCallback.invokeAndKeepAlive(errorPromoResponse("CHECKOUT_ERROR", networkCustomError));
        iBankErrorListener.onBankNetworkError(getEmiApiError(networkCustomError));
    }

    public static void handleInvalidInstrument(NativeCallback nativeCallback) {
        if (nativeCallback != null) {
            nativeCallback.invoke(new HashMap<String, Object>() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.1
                {
                    put(MallPGHelper.EVENT_PAYMENT_INSTRUMENT_MISSING, new HashMap());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleManualPromoError(NativeCallback nativeCallback, NetworkCustomError networkCustomError) {
        handlePromoAPIErrorResponse("APPLY_PROMO_ERROR", nativeCallback, networkCustomError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePromoAPIErrorResponse(String str, NativeCallback nativeCallback, NetworkCustomError networkCustomError) {
        HashMap<String, Object> mapShowProgress = showProgress(false);
        mapShowProgress.putAll(errorPromoResponse(str, networkCustomError));
        invokeCallback(nativeCallback, mapShowProgress);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePromoListResponse(Activity activity, String str, String str2, double d10, String str3, HashMap<String, Object> map, NativeCallback nativeCallback, String str4) {
        getSsoToken(CJRJarvisApplication.getAppContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleRemoveIntentErrorResponse(NetworkCustomError networkCustomError, PaytmSDKRequestClient.OtherPayOptionsListener otherPayOptionsListener, NativeCallback nativeCallback) {
        if (otherPayOptionsListener != null) {
            otherPayOptionsListener.onError(getApiError(networkCustomError, false));
            if (nativeCallback != null) {
                nativeCallback.invokeAndKeepAlive(errorPromoResponse("REMOVE_INTENT", networkCustomError));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleRemoveIntentResponse(String str, PaytmSDKRequestClient.OtherPayOptionsListener otherPayOptionsListener, NativeCallback nativeCallback, boolean z10) {
        CJPayMethodResponse paymentInstruments = getPaymentInstruments(str);
        boolean z11 = paymentInstruments != null;
        if (!z10 || z11) {
            if (otherPayOptionsListener != null) {
                otherPayOptionsListener.setFetchPayOptionsResponse(paymentInstruments, getAmount(str));
            }
            if (nativeCallback != null) {
                nativeCallback.invokeAndKeepAlive(Collections.singletonMap("REMOVE_INTENT", getJSONObject(str)));
            }
        } else {
            otherPayOptionsListener.onError(getCustomApiError(true));
            handleInvalidInstrument(nativeCallback);
        }
        resetPaymentIntent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSetIntentResponse(String str, String str2, NativeCallback nativeCallback, VerifyPromoResultListener verifyPromoResultListener) {
        if (isEmiSuccessResponse(str2)) {
            provideCallbackForPromoApply(nativeCallback, str2);
        } else {
            provideCallbackForPromoApply(nativeCallback, str);
        }
        if (verifyPromoResultListener != null) {
            verifyPromoResultListener.onVerifyPromoSuccess(null, true, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invokeCallback(NativeCallback nativeCallback, HashMap<String, Object> map) {
        if (nativeCallback != null) {
            nativeCallback.invokeAndKeepAlive(map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAuthError(int i10) {
        return i10 == 401 || i10 == 403 || i10 == 410;
    }

    private boolean isBankOffer(String str) {
        return !TextUtils.isEmpty(str);
    }

    private boolean isBankOfferType(JSONObject jSONObject) {
        try {
            return bankOfferTag.equalsIgnoreCase(jSONObject.has("campaignType") ? jSONObject.getString("campaignType") : "") && (jSONObject.has("paymentFilters") ? jSONObject.getJSONObject("paymentFilters") : null) != null;
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isEmiSuccessResponse(String str) {
        return TextUtils.isEmpty(getCartError(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String isOnlineCart(String str) {
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                return (SFMiYa.STORE_DISCOVERABILITY_OFFLINE.equalsIgnoreCase(uri.getQueryParameter("discoverability")) || uri.getQueryParameter("storewid") != null) ? "offline_cart" : "cart";
            }
            return "cart";
        } catch (Exception e10) {
            e10.getMessage();
            return "cart";
        }
    }

    public static boolean isPaymentIntentPresent() {
        return new NativeSdkPromoHelper("", "", "mall").isPaymentIntentPresent();
    }

    private boolean isSuccessResponse(String str) {
        JSONObject responseObject = getResponseObject(str);
        return responseObject != null && "success".equalsIgnoreCase(responseObject.optString("result"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isTenurePresent(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectConvertToJson = convertToJson(str);
        return (jSONObjectConvertToJson == null || (jSONObjectOptJSONObject = jSONObjectConvertToJson.optJSONObject("emi_plans")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(SFMiYa.KEY_DETAILS)) == null || jSONArrayOptJSONArray.length() <= 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onManualPromoSuccess(Activity activity, String str, NativeCallback nativeCallback, String str2, String str3, String str4, NetworkResponse networkResponse) {
        if (isSuccessResponse(str) && getPaymentInstruments(str) != null && isBankOffer(str, str4)) {
            handleBankOffer(activity, nativeCallback, str2, str, str3, str4, networkResponse, "", true);
        } else {
            provideCallbackForPromoApply(nativeCallback, str);
        }
        invokeCallback(nativeCallback, showProgress(false));
    }

    private Object parseData(String str) {
        try {
            Gson gson = new Gson();
            return (str == null || !str.startsWith("[")) ? gson.fromJson(str, LinkedHashMap.class) : gson.fromJson(str, new TypeToken<ArrayList<LinkedHashMap>>() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.7
            }.getType());
        } catch (Exception e10) {
            e10.getMessage();
            return "";
        }
    }

    private void provideCallbackForPromoApply(NativeCallback nativeCallback, String str) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("APPLY_PROMO_SUCCESS", getJSONObject(str));
        invokeCallback(nativeCallback, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshPromoIntent() {
        JarvisHelper.getInstance();
        Context applicationContext = JarvisHelper.getApplicationContext();
        if (applicationContext != null) {
            MPH5EventManager.INSTANCE.dispatchCartRefreshEvent(applicationContext);
        }
    }

    private void requestPromoApplyApi(String str, final String str2, int i10, String str3, final VerifyPromoResultListener verifyPromoResultListener, final NativeCallback nativeCallback, String str4) {
        JSONObject applyPromoRequestBody;
        CJRJarvisApplication appContext = CJRJarvisApplication.getAppContext();
        String ssoToken = getSsoToken(appContext);
        boolean zIsBankOffer = isBankOffer(str3);
        boolean z10 = i10 == 1;
        if (zIsBankOffer && z10) {
            str4 = getEMIApplyPromoUrl(str4);
            applyPromoRequestBody = RequestHelper.getPaymentFilterRequestBody(str3);
        } else {
            applyPromoRequestBody = RequestHelper.getApplyPromoRequestBody(z10, str, str2, "");
        }
        HashMap map = new HashMap();
        map.put("sso_token", ssoToken);
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        MallNetworkManager.performNetworkCall(appContext, MallNetworkManager.MethodType.POST, str4, applyPromoRequestBody.toString(), map, new StringModel(), new NetworkCallback() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.10
            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void handleErrorCode(int i11, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                if (MallPGHelper.this.isAuthError(i11)) {
                    MallPGHelper.this.handleAuthError(nativeCallback, networkCustomError, verifyPromoResultListener);
                } else {
                    MallPGHelper.this.errorPromoVerify(networkCustomError, verifyPromoResultListener);
                }
            }

            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                MallPGHelper.this.handleApplyPromoSuccessResponse(((StringModel) iJRPaytmDataModel).getData(), nativeCallback, verifyPromoResultListener, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestPromoApplywithPayIntent(String str, final String str2, final NativeCallback nativeCallback, final String str3, final VerifyPromoResultListener verifyPromoResultListener, final String str4, boolean z10) {
        CJRJarvisApplication appContext = CJRJarvisApplication.getAppContext();
        String ssoToken = getSsoToken(appContext);
        JSONObject applyPromoRequestBody = RequestHelper.getApplyPromoRequestBody(true, str, str2, str3, z10);
        HashMap map = new HashMap();
        map.put("sso_token", ssoToken);
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        MallNetworkManager.performNetworkCall(appContext, MallNetworkManager.MethodType.POST, str4, applyPromoRequestBody.toString(), map, new StringModel(), new NetworkCallback() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.8
            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                if (str2 != null) {
                    PromoHelper.Companion companion = PromoHelper.INSTANCE;
                    if ("mall".equalsIgnoreCase(companion.getInstance().getVerticalName()) && str2.equalsIgnoreCase(companion.getInstance().getBankOfferPromoCode()) && companion.getInstance().getSelectedPaymentInstrument() != null && verifyPromoResultListener != null && companion.getInstance().getPaymentIntent() != null && companion.getInstance().getPaymentIntent().size() > 0) {
                        MallPGHelper.this.handlePromoAPIErrorResponse("APPLY_PROMO_ERROR", nativeCallback, networkCustomError);
                        return;
                    }
                }
                MallPGHelper.this.errorPromoVerify(networkCustomError, verifyPromoResultListener);
            }

            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                MallPGHelper.this.handleApplyPromowithIntentResponse(((StringModel) iJRPaytmDataModel).getData(), nativeCallback, verifyPromoResultListener, str3, str4);
            }
        });
    }

    public static void resetPaymentIntent() {
        new NativeSdkPromoHelper("", "", "mall").resetPaymentIntent();
    }

    private void sendErrorObject(NativeCallback nativeCallback, String str) {
        HashMap<String, Object> mapShowProgress = showProgress(false);
        mapShowProgress.put("APPLY_PROMO_ERROR", str);
        invokeCallback(nativeCallback, mapShowProgress);
    }

    private void setPayIntent(final String str, final NativeCallback nativeCallback, final VerifyPromoResultListener verifyPromoResultListener, String str2, String str3) {
        CJRJarvisApplication appContext = CJRJarvisApplication.getAppContext();
        String ssoToken = getSsoToken(appContext);
        JSONObject payIntentRequestBody = RequestHelper.getPayIntentRequestBody(str2);
        HashMap map = new HashMap();
        map.put("sso_token", ssoToken);
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        MallNetworkManager.performNetworkCall(appContext, MallNetworkManager.MethodType.POST, str3, payIntentRequestBody.toString(), map, new StringModel(), new NetworkCallback() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.9
            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                MallPGHelper.this.errorPromoVerify(networkCustomError, verifyPromoResultListener);
            }

            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                MallPGHelper.this.handleSetIntentResponse(str, ((StringModel) iJRPaytmDataModel).getData(), nativeCallback, verifyPromoResultListener);
                PromoHelper.INSTANCE.getInstance().setBankOfferPromoCode(MallPGHelper.bankPromoCode);
                MallPGHelper mallPGHelper = MallPGHelper.this;
                mallPGHelper.invokeCallback(nativeCallback, mallPGHelper.showProgress(false));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, Object> showProgress(boolean z10) {
        return new HashMap<String, Object>(z10) { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.5
            final /* synthetic */ boolean val$isShow;

            {
                this.val$isShow = z10;
                put("PROGRESS_DIALOG", Boolean.valueOf(z10));
            }
        };
    }

    private void showPromoError(NativeCallback nativeCallback, String str, NetworkResponse networkResponse) {
        handlePromoAPIErrorResponse("APPLY_PROMO_ERROR", nativeCallback, getCustomError(str, networkResponse));
    }

    public void applyItemPromoApi(final Activity activity, final NativeCallback nativeCallback, HashMap<String, Object> map) {
        JSONObject applyPromoRequestBody;
        try {
            JSONObject jSONObject = new JSONObject(String.valueOf(map.get(TooltipItemAddressModel.TYPE_ITEM)));
            final JSONObject jSONObject2 = new JSONObject(String.valueOf(map.get(SFMiYa.PUSH_RECHARGE_PROMO)));
            String strValueOf = String.valueOf(map.get("offerApplyUrl"));
            final String string = jSONObject.has("product_id") ? jSONObject.getString("product_id") : "";
            final String string2 = jSONObject2.has("code") ? jSONObject2.getString("code") : "";
            String string3 = jSONObject2.has("paymentFilters") ? jSONObject2.getString("paymentFilters") : "";
            JarvisHelper.getInstance();
            Context applicationContext = JarvisHelper.getApplicationContext();
            String ssoToken = getSsoToken(applicationContext);
            if (isBankOffer(string3)) {
                if (string2 != null) {
                    PromoHelper.Companion companion = PromoHelper.INSTANCE;
                    if ("mall".equalsIgnoreCase(companion.getInstance().getVerticalName()) && string2.equalsIgnoreCase(companion.getInstance().getBankOfferPromoCode()) && companion.getInstance().getSelectedPaymentInstrument() != null && verifyPromoCodeResultListener != null && companion.getInstance().getPaymentIntent() != null && companion.getInstance().getPaymentIntent().size() > 0) {
                        requestPromoApplywithPayIntent(string, string2, nativeCallback, getPaymentIntent(companion.getInstance().getPaymentIntent()), verifyPromoCodeResultListener, strValueOf, false);
                        return;
                    }
                }
                strValueOf = getEMIApplyPromoUrl(strValueOf);
                applyPromoRequestBody = RequestHelper.getPaymentFilterRequestBody(string3);
            } else {
                applyPromoRequestBody = RequestHelper.getApplyPromoRequestBody(true, string, string2, "");
            }
            final String str = strValueOf;
            HashMap map2 = new HashMap();
            map2.put("sso_token", ssoToken);
            map2.put("Content-Type", "application/json");
            map2.put("Accept-Encoding", "gzip");
            MallNetworkManager.performNetworkCall(applicationContext, MallNetworkManager.MethodType.POST, str, applyPromoRequestBody.toString(), map2, new StringModel(), new NetworkCallback() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.20
                @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
                public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                    MallPGHelper.this.handleManualPromoError(nativeCallback, networkCustomError);
                }

                @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
                public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                    MallPGHelper.this.applyItemPromoWithBankApi(activity, ((StringModel) iJRPaytmDataModel).getData(), nativeCallback, str, string2, jSONObject2, iJRPaytmDataModel.getNetworkResponse(), string);
                }
            });
        } catch (Exception unused) {
        }
    }

    public void applyManualPromo(final Activity activity, final String str, final String str2, final NativeCallback nativeCallback, boolean z10) {
        final String ssoToken = getSsoToken(activity);
        JSONObject applyPromoRequestBody = RequestHelper.getApplyPromoRequestBody(true, "", str2, "", true);
        invokeCallback(nativeCallback, showProgress(true));
        if (!CJRAppUtility.isNetworkAvailable(activity)) {
            handlePromoAPIErrorResponse("PROMO_ERROR", nativeCallback, null);
            return;
        }
        if (z10) {
            PromoHelper.Companion companion = PromoHelper.INSTANCE;
            ArrayList<PaymentIntent> paymentIntent = companion.getInstance().getPaymentIntent();
            String bankOfferPromoCode = companion.getInstance().getBankOfferPromoCode();
            if (paymentIntent != null && paymentIntent.size() > 0 && str2 != null && str2.equalsIgnoreCase(bankOfferPromoCode)) {
                requestPromoApplywithPayIntent("", str2, nativeCallback, getPaymentIntent(paymentIntent), null, str, true);
                return;
            }
        }
        HashMap map = new HashMap();
        map.put("sso_token", ssoToken);
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        MallNetworkManager.performNetworkCall(activity, MallNetworkManager.MethodType.POST, getEMIApplyPromoUrl(getManualPromoUrl(str)), applyPromoRequestBody.toString(), map, new StringModel(), new NetworkCallback() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.12
            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                MallPGHelper.this.handleManualPromoError(nativeCallback, networkCustomError);
            }

            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                MallPGHelper.this.onManualPromoSuccess(activity, ((StringModel) iJRPaytmDataModel).getData(), nativeCallback, ssoToken, str, str2, iJRPaytmDataModel.getNetworkResponse());
            }
        });
    }

    public void doCheckout(Context context, PaytmSDKRequestClient.CallbackData callbackData, PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse, CJRRechargePayment cJRRechargePayment, NativeCallback nativeCallback) {
        String str = cJRRechargePayment != null ? cJRRechargePayment.getmDelayedOrderPayload() : "";
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String checkoutBody = getCheckoutBody(str, getPaymentIntent(callbackData.getPaymentIntents()), callbackData.getOfferBody(), callbackData.getEmiOffers());
        String stringFromJson = getStringFromJson(str, "url");
        String stringFromJson2 = getStringFromJson(str, "methods");
        HashMap<String, String> checkoutHeaders = getCheckoutHeaders(convertToJson(str));
        if ("POST".equalsIgnoreCase(stringFromJson2)) {
            doCheckout(context, MallNetworkManager.MethodType.POST, stringFromJson, checkoutBody, checkoutHeaders, onCheckoutResponse, nativeCallback);
        } else {
            doCheckout(context, MallNetworkManager.MethodType.GET, stringFromJson, null, checkoutHeaders, onCheckoutResponse, nativeCallback);
        }
    }

    public void fetchTenures(BankData bankData, ArrayList<PaymentIntent> arrayList, JSONObject jSONObject, final ISubventionProvider.IBankTenureListener iBankTenureListener, String str, final Context context, final NativeCallback nativeCallback) {
        MallNetworkManager.performNetworkCall(context, MallNetworkManager.MethodType.POST, str, getTenureRequestBody(bankData, arrayList, jSONObject), getHeaders(), new StringModel(), new NetworkCallback() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.16
            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                MallPGHelper.this.handleEmiError(iBankTenureListener, networkCustomError, nativeCallback);
            }

            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                String data = ((StringModel) iJRPaytmDataModel).getData();
                if (!MallPGHelper.this.isEmiSuccessResponse(data)) {
                    iBankTenureListener.onBankError("Error", MallPGHelper.this.getCartError(data));
                    return;
                }
                if (MallPGHelper.this.isTenurePresent(data)) {
                    ISubventionProvider.IBankTenureListener iBankTenureListener2 = iBankTenureListener;
                    if (iBankTenureListener2 != null) {
                        iBankTenureListener2.onBankSuccessResponse(data);
                        return;
                    }
                    return;
                }
                ISubventionProvider.IBankTenureListener iBankTenureListener3 = iBankTenureListener;
                if (iBankTenureListener3 != null) {
                    iBankTenureListener3.onBankError(context.getString(R.string.no_tenure_heading), context.getString(R.string.no_tenure_content));
                }
            }
        });
    }

    public void getBanks(final ISubventionProvider.IBankListener iBankListener, String str, final NativeCallback nativeCallback) {
        MallNetworkManager.performNetworkCall(CJRJarvisApplication.getAppContext(), MallNetworkManager.MethodType.GET, getBanksUrl(str), null, getHeaders(), new StringModel(), new NetworkCallback() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.17
            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                MallPGHelper.this.handleEmiError(iBankListener, networkCustomError, nativeCallback);
            }

            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                String data = ((StringModel) iJRPaytmDataModel).getData();
                if (!MallPGHelper.this.isEmiSuccessResponse(data)) {
                    iBankListener.onBankError("Error", MallPGHelper.this.getCartError(data));
                    return;
                }
                ISubventionProvider.IBankListener iBankListener2 = iBankListener;
                if (iBankListener2 != null) {
                    iBankListener2.onBankSuccessResponse(data);
                }
            }
        });
    }

    public void openPromoListActivity(final Activity activity, String str, final String str2, final double d10, final String str3, final NativeCallback nativeCallback, CJRCartProduct cJRCartProduct, boolean z10, final String str4, final String str5, final int i10, final CJRCartProduct cJRCartProduct2) {
        CJRJarvisApplication appContext = CJRJarvisApplication.getAppContext();
        String ssoToken = getSsoToken(appContext);
        final String promoCode = cJRCartProduct.getPromoCode() != null ? cJRCartProduct.getPromoCode() : "";
        if (z10) {
            return;
        }
        HashMap<String, String> map = new HashMap<String, String>(ssoToken) { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.2
            final /* synthetic */ String val$ssoToken;

            {
                this.val$ssoToken = ssoToken;
                if (TextUtils.isEmpty(ssoToken)) {
                    return;
                }
                put("sso_token", ssoToken);
            }
        };
        invokeCallback(nativeCallback, showProgress(true));
        if (CJRAppUtility.isNetworkAvailable(activity)) {
            MallNetworkManager.performNetworkCall(appContext, MallNetworkManager.MethodType.GET, str, null, map, new StringModel(), new NetworkCallback() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.3
                @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
                public void handleErrorCode(int i11, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                    MallPGHelper.this.handlePromoAPIErrorResponse("PROMO_ERROR", nativeCallback, networkCustomError);
                }

                @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
                public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                    String data = ((StringModel) iJRPaytmDataModel).getData();
                    MallPGHelper mallPGHelper = MallPGHelper.this;
                    mallPGHelper.invokeCallback(nativeCallback, mallPGHelper.showProgress(false));
                    MallPGHelper.this.handlePromoListResponse(activity, data, str2, d10, str3, new HashMap<String, Object>(iJRPaytmDataModel) { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.3.1
                        final /* synthetic */ IJRPaytmDataModel val$model;

                        {
                            this.val$model = iJRPaytmDataModel;
                            put(Constants.KEY_CURRENT_PROMO, promoCode);
                            if (iJRPaytmDataModel.getNetworkResponse() != null && iJRPaytmDataModel.getNetworkResponse().headers != null) {
                                put(Constants.KEY_CURRENT_TIME, iJRPaytmDataModel.getNetworkResponse().headers.get(Constants.RESPONSE_TIME_KEY));
                            }
                            put("PROMO_DATA", MallPGHelper.this.getPromoDataArray(str4, promoCode, false));
                            put(Constants.KEY_PROMO_COUNT, Integer.valueOf(i10));
                            put("NAME", cJRCartProduct2.getName());
                            put("PRODUCT_ID", cJRCartProduct2.getProductId());
                            put(Constants.KEY_CATEGORY_MAP, MallPGHelper.this.getCategoryMapData(cJRCartProduct2));
                            put(Constants.KEY_DISCOVERABILITY, MallPGHelper.this.isOnlineCart(str5));
                        }
                    }, nativeCallback, str5);
                }
            });
        } else {
            handlePromoAPIErrorResponse("PROMO_ERROR", nativeCallback, null);
        }
    }

    public void removePaymentIntent(String str, final NativeCallback nativeCallback, final PaytmSDKRequestClient.OtherPayOptionsListener otherPayOptionsListener, final boolean z10) {
        CJRJarvisApplication appContext = CJRJarvisApplication.getAppContext();
        String ssoToken = getSsoToken(appContext);
        JSONObject removePayIntentBody = RequestHelper.getRemovePayIntentBody();
        if (TextUtils.isEmpty(str) || removePayIntentBody == null || SFMiYa.ORDER_SUMMARY_STATUS_NULL.equalsIgnoreCase(str)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("sso_token", ssoToken);
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        MallNetworkManager.performNetworkCall(appContext, MallNetworkManager.MethodType.POST, str, removePayIntentBody.toString(), map, new StringModel(), new NetworkCallback() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.15
            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                MallPGHelper.this.refreshPromoIntent();
                MallPGHelper.this.handleRemoveIntentErrorResponse(networkCustomError, otherPayOptionsListener, nativeCallback);
            }

            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                MallPGHelper.this.refreshPromoIntent();
                MallPGHelper.this.handleRemoveIntentResponse(((StringModel) iJRPaytmDataModel).getData(), otherPayOptionsListener, nativeCallback, z10);
            }
        });
    }

    public void showBottomSheet(Context context, String str, Double d10, String str2) {
        EMIOrderReviewFragment eMIOrderReviewFragment = new EMIOrderReviewFragment();
        eMIOrderReviewFragment.setArguments(EMIOrderReviewFragment.getDataBundle(str, str2, d10));
        eMIOrderReviewFragment.show(((FragmentActivity) context).getSupportFragmentManager(), eMIOrderReviewFragment.getTag());
    }

    public void validateTenurePlan(String str, String str2, final ISubventionProvider.IBankValidator iBankValidator, ArrayList<PaymentIntent> arrayList, JSONObject jSONObject, String str3, final NativeCallback nativeCallback) {
        String emiCheckoutBody;
        String validateTenureRequestBody = getValidateTenureRequestBody(str, str2, arrayList, jSONObject);
        try {
            emiCheckoutBody = getEmiCheckoutBody(validateTenureRequestBody);
        } catch (JSONException e10) {
            e10.getMessage();
            emiCheckoutBody = null;
        }
        final String str4 = emiCheckoutBody;
        MallNetworkManager.performNetworkCall(CJRJarvisApplication.getAppContext(), MallNetworkManager.MethodType.POST, str3, validateTenureRequestBody, getHeaders(), new StringModel(), new NetworkCallback() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.19
            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                MallPGHelper.this.handleEmiError(iBankValidator, networkCustomError, nativeCallback);
            }

            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                String data = ((StringModel) iJRPaytmDataModel).getData();
                if (!MallPGHelper.this.isEmiSuccessResponse(data)) {
                    iBankValidator.onBankError("Error", MallPGHelper.this.getCartError(data));
                    return;
                }
                ISubventionProvider.IBankValidator iBankValidator2 = iBankValidator;
                if (iBankValidator2 != null) {
                    iBankValidator2.onBankSuccessResponse(str4, data, MallPGHelper.this.getFinalPrice(data));
                }
            }
        });
    }

    private Boolean is8DigitBin(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e10) {
            e10.getMessage();
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("cart");
        return (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("promoMetaData")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("paymentData")) == null) ? Boolean.FALSE : Boolean.valueOf(jSONObjectOptJSONObject2.optBoolean(tqdchUKWAvwgVj.zITLtTcr));
    }

    private boolean isBankOffer(String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e10) {
            e10.getMessage();
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("cart");
        if (jSONObjectOptJSONObject4 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("promoMetaData")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("campData")) == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(str2.toUpperCase())) == null) {
            return false;
        }
        return bankOfferTag.equalsIgnoreCase(jSONObjectOptJSONObject3.optString("campaignType"));
    }

    private void doCheckout(Context context, MallNetworkManager.MethodType methodType, String str, String str2, Map<String, String> map, final PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse, final NativeCallback nativeCallback) {
        MallNetworkManager.performNetworkCall(context, methodType, str, str2, map, new StringModel(), new NetworkCallback() { // from class: net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper.14
            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                MallPGHelper.this.handleCheckoutErrorResponse(networkCustomError, onCheckoutResponse, nativeCallback);
            }

            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                MallPGHelper.this.handleCheckoutSuccessResponse(((StringModel) iJRPaytmDataModel).getData(), onCheckoutResponse);
            }
        });
    }
}
