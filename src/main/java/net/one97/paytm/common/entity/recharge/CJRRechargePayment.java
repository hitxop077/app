package net.one97.paytm.common.entity.recharge;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.CJRError;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.HashMap;
import java.util.Iterator;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRRechargePayment extends IJRPaytmDataModel implements IJRDataModel {
    public static final String NATIVE_PG_ENABLE = "1";
    private static final long serialVersionUID = 1;

    @SerializedName("mCode")
    private int mCode;

    @SerializedName("mDelayedOrderPayload")
    private String mDelayedOrderPayload;

    @SerializedName("mError")
    private CJRError mError;

    @SerializedName("mMID")
    private String mMID;

    @SerializedName("mMessage")
    private String mMessage;

    @SerializedName("mNativeWithdrawl")
    private String mNativeWithdrawl;

    @SerializedName("mOrderId")
    private String mOrderId;

    @SerializedName("mPGUrlToHit")
    private String mPGUrlToHit;

    @SerializedName("mResult")
    private String mResult;

    @SerializedName("mStatus")
    private String mStatus;

    @SerializedName("mTxnAmount")
    private String mTxnAmount;

    @SerializedName("mTxnToken")
    private String mTxnToken;

    @SerializedName("paymentDetails")
    private String paymentDetails;

    @SerializedName("KEY_PG_URL_TO_HIT")
    private final String KEY_PG_URL_TO_HIT = CJRPGTransactionRequestUtils.PG_PAGE_URL;

    @SerializedName("KEY_STATUS")
    private final String KEY_STATUS = "status";

    @SerializedName("KEY_ERROR")
    private final String KEY_ERROR = AddMoneyConstants.THIRD_PARTY_ERROR;

    @SerializedName("KEY_TITLE")
    private final String KEY_TITLE = "title";

    @SerializedName("KEY_MESSAGE")
    private final String KEY_MESSAGE = "message";

    @SerializedName("KEY_RESULT")
    private final String KEY_RESULT = "result";

    @SerializedName("KEY_CODE")
    private final String KEY_CODE = "code";

    @SerializedName("KEY_ORDER_ID")
    private final String KEY_ORDER_ID = "ORDER_ID";

    @SerializedName("KEY_MID")
    private final String KEY_MID = "MID";

    @SerializedName("KEY_BODY")
    private final String KEY_BODY = ScanNPayPaymentsConstants.BODY;

    @SerializedName("KEY_TXN_TOKEN")
    private final String KEY_TXN_TOKEN = "txnToken";

    @SerializedName("KEY_TXN_AMOUNT")
    private final String KEY_TXN_AMOUNT = "TXN_AMOUNT";

    @SerializedName("NATIVE_WITHDRAWL_DETAILS")
    private final String NATIVE_WITHDRAWL_DETAILS = "native_withdraw_details";

    @SerializedName("KEY_NATIVE_WITHDRAWL")
    private final String KEY_NATIVE_WITHDRAWL = SFMiYa.URL_NATIVE_WITHDRAW_KEY;

    @SerializedName("mPGParams")
    private HashMap<String, String> mPGParams = new HashMap<>();

    public int getCode() {
        return this.mCode;
    }

    public CJRError getError() {
        return this.mError;
    }

    public String getMID() {
        return this.mMID;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public String getOrderId() {
        return this.mOrderId;
    }

    public HashMap<String, String> getPGParams() {
        return this.mPGParams;
    }

    public String getPGUrlToHit() {
        return this.mPGUrlToHit;
    }

    public String getPaymentDetails() {
        return this.paymentDetails;
    }

    public String getStatus() {
        return this.mStatus;
    }

    public String getTxnAmount() {
        return this.mTxnAmount;
    }

    public int getmCode() {
        return this.mCode;
    }

    public String getmDelayedOrderPayload() {
        return this.mDelayedOrderPayload;
    }

    public CJRError getmError() {
        return this.mError;
    }

    public String getmMID() {
        return this.mMID;
    }

    public String getmOrderId() {
        return this.mOrderId;
    }

    public HashMap<String, String> getmPGParams() {
        return this.mPGParams;
    }

    public String getmPGUrlToHit() {
        return this.mPGUrlToHit;
    }

    public String getmResult() {
        return this.mResult;
    }

    public String getmStatus() {
        return this.mStatus;
    }

    public String getmTxnToken() {
        return this.mTxnToken;
    }

    public String isNativeEnabled() {
        return this.mNativeWithdrawl;
    }

    public void parseJSONObject(String str) {
        String str2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String str3 = "native_withdraw_details";
        String str4 = AddMoneyConstants.THIRD_PARTY_ERROR;
        try {
            JSONObject jSONObject4 = new JSONObject(str);
            if (jSONObject4.has("code")) {
                this.mCode = jSONObject4.getInt("code");
            }
            try {
                if (jSONObject4.has("status")) {
                    Object obj = jSONObject4.get("status");
                    if ((obj instanceof JSONObject) && obj != null) {
                        JSONObject jSONObject5 = (JSONObject) obj;
                        if (jSONObject5.has("result")) {
                            this.mResult = jSONObject5.getString("result");
                        }
                        if (!TextUtils.isEmpty(this.mResult) && this.mResult.equalsIgnoreCase("failure") && (jSONObject3 = jSONObject5.getJSONObject("message")) != null) {
                            this.mError = new CJRError();
                            if (jSONObject3.has("message")) {
                                this.mError.setMessage(jSONObject3.getString("message"));
                            }
                            if (jSONObject3.has("title")) {
                                this.mError.setTitle(jSONObject3.getString("title"));
                                return;
                            }
                            return;
                        }
                    }
                }
            } catch (JSONException unused) {
            }
            Iterator<String> itKeys = jSONObject4.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next.equalsIgnoreCase(CJRPGTransactionRequestUtils.PG_PAGE_URL)) {
                    this.mPGUrlToHit = jSONObject4.getString(CJRPGTransactionRequestUtils.PG_PAGE_URL);
                } else {
                    if (next.equalsIgnoreCase("status")) {
                        this.mStatus = jSONObject4.getString("status");
                    } else if (next.equalsIgnoreCase(str4)) {
                        Object obj2 = jSONObject4.get(next);
                        if (obj2 instanceof JSONObject) {
                            jSONObject2 = jSONObject4.getJSONObject(str4);
                        } else if (obj2 instanceof String) {
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("message", obj2);
                            jSONObject2 = jSONObject6;
                        } else {
                            jSONObject2 = null;
                        }
                        if (jSONObject2 != null) {
                            this.mError = new CJRError();
                            if (jSONObject2.has("message")) {
                                this.mError.setMessage(jSONObject2.getString("message"));
                            }
                            if (jSONObject2.has("title")) {
                                this.mError.setTitle(jSONObject2.getString("title"));
                            }
                        } else {
                            str4 = str4;
                        }
                        str2 = str3;
                    } else {
                        str4 = str4;
                        if (next.equalsIgnoreCase("ORDER_ID")) {
                            this.mOrderId = jSONObject4.getString("ORDER_ID");
                        }
                        if (next.equalsIgnoreCase("MID")) {
                            this.mMID = jSONObject4.getString(next);
                        }
                        if (next.equalsIgnoreCase("TXN_AMOUNT")) {
                            this.mTxnAmount = jSONObject4.getString("TXN_AMOUNT");
                        }
                        if (next.equalsIgnoreCase("message")) {
                            this.mMessage = jSONObject4.getString(next);
                        }
                        if (TextUtils.isEmpty(this.mTxnAmount) && next.equalsIgnoreCase("txnAmount") && (jSONObject = jSONObject4.getJSONObject("txnAmount")) != null) {
                            this.mTxnAmount = jSONObject.optString("value");
                        }
                        if (next.equalsIgnoreCase(SFMiYa.URL_NATIVE_WITHDRAW_KEY)) {
                            this.mNativeWithdrawl = jSONObject4.getString(SFMiYa.URL_NATIVE_WITHDRAW_KEY);
                        }
                        if (next.equalsIgnoreCase(str3)) {
                            JSONObject jSONObject7 = jSONObject4.getJSONObject(str3);
                            Iterator<String> itKeys2 = jSONObject7.keys();
                            while (itKeys2.hasNext()) {
                                String str5 = str3;
                                if (itKeys2.next().equalsIgnoreCase("txnToken")) {
                                    this.mTxnToken = jSONObject7.getString("txnToken");
                                }
                                str3 = str5;
                            }
                        }
                        str2 = str3;
                        this.mPGParams.put(next, jSONObject4.getString(next));
                    }
                    str4 = str4;
                    str3 = str2;
                }
                str2 = str3;
                str4 = str4;
                str4 = str4;
                str3 = str2;
            }
        } catch (JSONException unused2) {
        }
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        parseJSONObject(str);
        return this;
    }

    public void setDelayedOrderPayload(String str) {
        this.mDelayedOrderPayload = str;
    }

    public void setMessage(String str) {
        this.mMessage = str;
    }

    public void setPaymentDetails(String str) {
        this.paymentDetails = str;
    }

    public void setTxnAmount(String str) {
        this.mTxnAmount = str;
    }

    public void setmCode(int i10) {
        this.mCode = i10;
    }

    public void setmError(CJRError cJRError) {
        this.mError = cJRError;
    }

    public void setmMID(String str) {
        this.mMID = str;
    }

    public void setmNativeEnabled(String str) {
        this.mNativeWithdrawl = str;
    }

    public void setmOrderId(String str) {
        this.mOrderId = str;
    }

    public void setmPGParams(HashMap<String, String> map) {
        this.mPGParams = map;
    }

    public void setmPGUrlToHit(String str) {
        this.mPGUrlToHit = str;
    }

    public void setmResult(String str) {
        this.mResult = str;
    }

    public void setmStatus(String str) {
        this.mStatus = str;
    }

    public void setmTxnToken(String str) {
        this.mTxnToken = str;
    }

    public String toString() {
        return new Gson().toJson(this);
    }
}
