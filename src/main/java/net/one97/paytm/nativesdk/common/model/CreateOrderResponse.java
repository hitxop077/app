package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CreateOrderResponse extends IJRPaytmDataModel {

    @SerializedName("MID")
    private String MID;

    @SerializedName("ORDER_ID")
    private String ORDER_ID;

    @SerializedName(CJRPGTransactionRequestUtils.TOKEN_TYPE)
    private String TOKEN_TYPE;

    @SerializedName("TXN_AMOUNT")
    private String TXN_AMOUNT;

    @SerializedName("message")
    private String message;

    @SerializedName(SFMiYa.URL_NATIVE_WITHDRAW_KEY)
    private String native_withdraw;

    @SerializedName("native_withdraw_details")
    private NativeWithdrawDetails native_withdraw_details;

    @SerializedName("risk_verification_method")
    private String riskVerificationMethod;

    @SerializedName("status")
    private String status;

    /* JADX INFO: compiled from: Obfuscated */
    public static class NativeWithdrawDetails extends BaseDataModel {

        @SerializedName(SFMiYa.WX_AUTHENTICATE_KEY)
        private boolean authenticated;

        @SerializedName(SFMiYa.SUBSCRIPTION_ID)
        private String subscriptionId;

        @SerializedName("txnToken")
        private String txnToken;

        public NativeWithdrawDetails() {
        }

        public String getSubscriptionId() {
            return this.subscriptionId;
        }

        public String getTxnToken() {
            return this.txnToken;
        }

        public boolean isAuthenticated() {
            return this.authenticated;
        }

        public void setAuthenticated(boolean z10) {
            this.authenticated = z10;
        }

        public void setTxnToken(String str) {
            this.txnToken = str;
        }

        public NativeWithdrawDetails(JSONObject jSONObject) {
            this.authenticated = jSONObject.optBoolean(SFMiYa.WX_AUTHENTICATE_KEY);
            this.txnToken = jSONObject.optString("txnToken");
            this.subscriptionId = jSONObject.optString(SFMiYa.SUBSCRIPTION_ID);
        }
    }

    public CreateOrderResponse() {
    }

    public String getMID() {
        return this.MID;
    }

    public String getMessage() {
        return this.message;
    }

    public String getNative_withdraw() {
        return this.native_withdraw;
    }

    public NativeWithdrawDetails getNative_withdraw_details() {
        return this.native_withdraw_details;
    }

    public String getORDER_ID() {
        return this.ORDER_ID;
    }

    public String getRiskVerificationMethod() {
        return this.riskVerificationMethod;
    }

    public String getStatus() {
        return this.status;
    }

    public String getTOKEN_TYPE() {
        return this.TOKEN_TYPE;
    }

    public String getTXN_AMOUNT() {
        return this.TXN_AMOUNT;
    }

    public void setMID(String str) {
        this.MID = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setNative_withdraw(String str) {
        this.native_withdraw = str;
    }

    public void setNative_withdraw_details(NativeWithdrawDetails nativeWithdrawDetails) {
        this.native_withdraw_details = nativeWithdrawDetails;
    }

    public void setORDER_ID(String str) {
        this.ORDER_ID = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setTOKEN_TYPE(String str) {
        this.TOKEN_TYPE = str;
    }

    public void setTXN_AMOUNT(String str) {
        this.TXN_AMOUNT = str;
    }

    public CreateOrderResponse(JSONObject jSONObject) {
        this.message = jSONObject.optString("message");
        this.MID = jSONObject.optString("MID");
        this.native_withdraw = jSONObject.optString(SFMiYa.URL_NATIVE_WITHDRAW_KEY);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("native_withdraw_details");
        if (jSONObjectOptJSONObject != null) {
            this.native_withdraw_details = new NativeWithdrawDetails(jSONObjectOptJSONObject);
            this.TOKEN_TYPE = jSONObjectOptJSONObject.optString("txnToken");
        }
        this.status = jSONObject.optString("status");
        this.TXN_AMOUNT = jSONObject.optString("TXN_AMOUNT");
        this.ORDER_ID = jSONObject.optString("ORDER_ID");
        this.riskVerificationMethod = jSONObject.optString("risk_verification_method");
    }
}
