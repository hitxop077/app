package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import android.text.TextUtils;
import com.android.volley.VolleyError;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.Requester.APIReqtGenerator;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.network.GenericApiContinuationHandlingCallback;
import net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class FetchOptionsRequest {
    private JSONObject additionalPostParams;
    private double amount;
    private Context context;
    private FetchPayOptionsListener fetchPayOptionsListener;
    private boolean isOrderFlow;
    private String mId;
    private String orderID;
    private String ssoToken;
    private String txnToken;
    private boolean applyPaymentOffer = true;
    private boolean fetchAllPaymentOffers = true;
    private boolean paytmEmiAdvanceFlow = false;

    public FetchOptionsRequest(Context context, String str, String str2, String str3, FetchPayOptionsListener fetchPayOptionsListener) {
        this.context = context;
        this.mId = str;
        this.orderID = str2;
        this.fetchPayOptionsListener = fetchPayOptionsListener;
        this.txnToken = str3;
    }

    private void fetchPaymentOptionInstrumentRequest() {
        String strAddAuthDefaultParams;
        String strCreateJsonForFetchAPI;
        String fetchPay;
        HashMap map = new HashMap();
        map.put(SDKConstants.Accept_Compression, "gzip");
        map.put("SSO_TOKEN", this.ssoToken);
        NetworkUrlUtils.setLangCodeHeader(map);
        if (this.isOrderFlow) {
            if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                fetchPay = MerchantBL.getMerchantInstance().getRefId() != null ? NetworkUrlUtils.setRefIdInQueryParam(NativeSdkGtmLoader.getFetchPay(this.mId)) : NativeSdkGtmLoader.getFetchPay(this.mId, MerchantBL.getMerchantInstance().getOrderId());
            } else {
                fetchPay = NativeSdkGtmLoader.getFetchPay(this.mId);
            }
            strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(this.context, fetchPay);
            JSONObject jSONObject = this.additionalPostParams;
            if (jSONObject != null) {
                strCreateJsonForFetchAPI = APIReqtGenerator.createJsonForFetchAPI("ALL", this.ssoToken, jSONObject, true, this.fetchAllPaymentOffers, this.applyPaymentOffer, this.paytmEmiAdvanceFlow, this.isOrderFlow);
            } else {
                strCreateJsonForFetchAPI = APIReqtGenerator.createJsonForFetchAPI("ALL", this.mId, String.valueOf(this.amount), MerchantBL.getMerchantInstance().getToken() != null ? MerchantBL.getMerchantInstance().getToken() : this.ssoToken, this.fetchAllPaymentOffers, this.applyPaymentOffer, this.paytmEmiAdvanceFlow, this.isOrderFlow);
            }
        } else {
            strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getFetchPay(this.mId, this.orderID));
            strCreateJsonForFetchAPI = APIReqtGenerator.createJsonForFetchAPI("ALL", this.txnToken, this.fetchAllPaymentOffers, this.applyPaymentOffer, this.paytmEmiAdvanceFlow);
        }
        NativeSDKRepository.INSTANCE.getInstance().fetchPaymentOptions(strAddAuthDefaultParams, strCreateJsonForFetchAPI, map, new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.Utils.FetchOptionsRequest.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError volleyError, IJRPaytmDataModel iJRPaytmDataModel) {
                if (FetchOptionsRequest.this.fetchPayOptionsListener instanceof NewFetchPayOptionsListener) {
                    ((NewFetchPayOptionsListener) FetchOptionsRequest.this.fetchPayOptionsListener).onPaymentOptionsError((CustomVolleyError) volleyError);
                }
                FetchOptionsRequest.this.fetchPayOptionsListener.onPaymentOptionsError();
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel iJRPaytmDataModel) {
                if (iJRPaytmDataModel instanceof CJPayMethodResponse) {
                    CJPayMethodResponse cJPayMethodResponse = (CJPayMethodResponse) iJRPaytmDataModel;
                    FetchOptionsRequest.this.fetchPayOptionsListener.onPaymentOptionsReceived(cJPayMethodResponse);
                    FetchOptionsRequest.this.fetchPayOptionsListener.onRequestEnd(cJPayMethodResponse, null);
                }
            }
        }, NativeSdkGtmLoader.getFetchPay(this.mId)));
    }

    public void executeRequest() {
        if (NetworkUrlUtils.isNetworkAvailable(this.context)) {
            fetchPaymentOptionInstrumentRequest();
        }
        this.fetchPayOptionsListener.onRequestStart();
    }

    public boolean isPaytmEmiAdvanceFlow() {
        return this.paytmEmiAdvanceFlow;
    }

    public void setApplyPaymentOffer(boolean z10) {
        this.applyPaymentOffer = z10;
    }

    public void setFetchAllPaymentOffers(boolean z10) {
        this.fetchAllPaymentOffers = z10;
    }

    public void setPaytmEmiAdvanceFlow(boolean z10) {
        this.paytmEmiAdvanceFlow = z10;
    }

    public FetchOptionsRequest(Context context, String str, String str2, double d10, FetchPayOptionsListener fetchPayOptionsListener) {
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(str2)) {
                    throw new IllegalArgumentException(context.getResources().getString(R.string.pg_native_sso_null));
                }
                if (d10 > 0.0d) {
                    this.context = context;
                    this.mId = str;
                    this.fetchPayOptionsListener = fetchPayOptionsListener;
                    this.ssoToken = str2;
                    this.isOrderFlow = true;
                    this.amount = d10;
                    return;
                }
                throw new IllegalArgumentException(context.getResources().getString(R.string.pg_native_amount_zero_error));
            }
            throw new IllegalArgumentException(context.getResources().getString(R.string.pg_native_mid_null));
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public FetchOptionsRequest(Context context, String str, String str2, JSONObject jSONObject, FetchPayOptionsListener fetchPayOptionsListener) {
        if (context == null) {
            throw new IllegalArgumentException("Context cannot be null");
        }
        if (jSONObject != null) {
            try {
                if (jSONObject.has("mid") && !TextUtils.isEmpty(jSONObject.getString("mid"))) {
                    try {
                        if (jSONObject.has("txnAmount") && jSONObject.getJSONObject("txnAmount") != null && jSONObject.getJSONObject("txnAmount").getInt("value") >= 0) {
                            this.context = context;
                            this.mId = str;
                            this.additionalPostParams = jSONObject;
                            this.fetchPayOptionsListener = fetchPayOptionsListener;
                            this.ssoToken = str2;
                            this.isOrderFlow = true;
                            return;
                        }
                        throw new IllegalArgumentException(context.getResources().getString(R.string.pg_native_txn_amount_null));
                    } catch (JSONException unused) {
                        throw new IllegalArgumentException(context.getResources().getString(R.string.pg_native_txn_amount_null));
                    }
                }
                throw new IllegalArgumentException(context.getResources().getString(R.string.pg_native_mid_null));
            } catch (JSONException unused2) {
                throw new IllegalArgumentException(context.getResources().getString(R.string.pg_native_mid_null));
            }
        }
        throw new IllegalArgumentException(context.getResources().getString(R.string.pg_native_additionalPostParams_null));
    }
}
