package com.paytmbank.walletnew.walletlanding.model;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.Latkr;
import com.paytmbank.walletnew.utilitycommon.CJRWWalletKYCDetailsKeys;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\r\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0013\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u0006J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0015\u001a\u00020\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\u0006J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0017\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u0006J\b\u0010\u0018\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u0019\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00012\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u0004\u0018\u00010\u0006J\u000e\u0010$\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u0006J.\u0010%\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u001bj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u0001`\u001dJ\u0010\u0010'\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010\u0006J\f\u0010)\u001a\u00020**\u00020\u0000H\u0002J\u000e\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R6\u0010\u001a\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u001bj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u0001`\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/paytmbank/walletnew/walletlanding/model/CJRUserDetailsForExtCallResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "statusCode", "", "requestGuid", "orderId", "status", "statusMessage", "response", "Lcom/paytmbank/walletnew/walletlanding/model/CJRUserDetailsForExtCallResponse$Response;", "getStatusCode", "setStatusCode", "", "getRequestGuid", "setRequestGuid", "getOrderId", "setOrderId", "getStatus", "setStatus", "getStatusMessage", "setStatusMessage", "getResponse", "setResponse", "rawResponseMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "responseRaw", "parseResponse", "s", "gson", "Lcom/google/gson/Gson;", "getResponseRaw", "setResponseRaw", "getRawResponseMap", "rawMapString", "setRawResponseMap", "rawResponse", "toCJRUserDetailsResponse", "Lcom/paytmbank/walletnew/walletlanding/model/CJRUserDetailsResponse;", "mapToCJRUserDetailsResponse", "cjrUserDetailsForExtCallResponse", "Response", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CJRUserDetailsForExtCallResponse extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("orderId")
    private String orderId;
    private String rawMapString;
    private HashMap<String, Object> rawResponseMap;

    @SerializedName("requestGuid")
    private String requestGuid;

    @SerializedName("response")
    private Response response;

    @SerializedName("responseRaw")
    private String responseRaw = "";

    @SerializedName("status")
    private String status;

    @SerializedName("statusCode")
    private String statusCode;

    @SerializedName("statusMessage")
    private String statusMessage;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR \u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\"\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0007\"\u0004\b\u001f\u0010\tR \u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\tR \u0010#\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R \u0010)\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0007\"\u0004\b+\u0010\tR \u0010,\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(¨\u0006/"}, d2 = {"Lcom/paytmbank/walletnew/walletlanding/model/CJRUserDetailsForExtCallResponse$Response;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", CJRWWalletKYCDetailsKeys.SSO_ID, "", "getSsoId", "()Ljava/lang/String;", "setSsoId", "(Ljava/lang/String;)V", CJRWWalletKYCDetailsKeys.HIGHEST_PRIORITY_FREEZE_CODE, "getHighestPriorityFreezeCode", "setHighestPriorityFreezeCode", CJRWWalletKYCDetailsKeys.FREEZE_DESCRIPTION, "getFreezeDescription", "setFreezeDescription", CJRWWalletKYCDetailsKeys.FREEZE_CODE, "getFreezeCode", "setFreezeCode", CJRWWalletKYCDetailsKeys.USER_STATE, "getUserState", "setUserState", CJRWWalletKYCDetailsKeys.FREEZE_STATUS, "", "getFreezeStatus", "()Ljava/lang/Integer;", "setFreezeStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", CJRWWalletKYCDetailsKeys.FREEZE_REASON, "getFreezeReason", "setFreezeReason", CJRWWalletKYCDetailsKeys.KYC_STATUS, "getKycStatus", "setKycStatus", CJRWWalletKYCDetailsKeys.SHOW_BLOCKER, "", "getShowBlocker", "()Ljava/lang/Object;", "setShowBlocker", "(Ljava/lang/Object;)V", CJRWWalletKYCDetailsKeys.WALLET_TYPE_CATEGORY, "getWalletTypeCategory", "setWalletTypeCategory", "showWalletOfflineP2M", "getShowWalletOfflineP2M", "setShowWalletOfflineP2M", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Response extends IJRPaytmDataModel {

        @SerializedName(CJRWWalletKYCDetailsKeys.FREEZE_CODE)
        private String freezeCode;

        @SerializedName(CJRWWalletKYCDetailsKeys.FREEZE_DESCRIPTION)
        private String freezeDescription;

        @SerializedName(CJRWWalletKYCDetailsKeys.FREEZE_REASON)
        private String freezeReason;

        @SerializedName(CJRWWalletKYCDetailsKeys.FREEZE_STATUS)
        private Integer freezeStatus;

        @SerializedName(CJRWWalletKYCDetailsKeys.HIGHEST_PRIORITY_FREEZE_CODE)
        private String highestPriorityFreezeCode;

        @SerializedName(CJRWWalletKYCDetailsKeys.KYC_STATUS)
        private String kycStatus;

        @SerializedName(CJRWWalletKYCDetailsKeys.SHOW_BLOCKER)
        private Object showBlocker;

        @SerializedName("showWalletOfflineP2M")
        private Object showWalletOfflineP2M;

        @SerializedName(alternate = {"ssoid"}, value = CJRWWalletKYCDetailsKeys.SSO_ID)
        private String ssoId;

        @SerializedName(CJRWWalletKYCDetailsKeys.USER_STATE)
        private String userState;

        @SerializedName(CJRWWalletKYCDetailsKeys.WALLET_TYPE_CATEGORY)
        private String walletTypeCategory;

        public final String getFreezeCode() {
            return this.freezeCode;
        }

        public final String getFreezeDescription() {
            return this.freezeDescription;
        }

        public final String getFreezeReason() {
            return this.freezeReason;
        }

        public final Integer getFreezeStatus() {
            return this.freezeStatus;
        }

        public final String getHighestPriorityFreezeCode() {
            return this.highestPriorityFreezeCode;
        }

        public final String getKycStatus() {
            return this.kycStatus;
        }

        public final Object getShowBlocker() {
            return this.showBlocker;
        }

        public final Object getShowWalletOfflineP2M() {
            return this.showWalletOfflineP2M;
        }

        public final String getSsoId() {
            return this.ssoId;
        }

        public final String getUserState() {
            return this.userState;
        }

        public final String getWalletTypeCategory() {
            return this.walletTypeCategory;
        }

        public final void setFreezeCode(String str) {
            this.freezeCode = str;
        }

        public final void setFreezeDescription(String str) {
            this.freezeDescription = str;
        }

        public final void setFreezeReason(String str) {
            this.freezeReason = str;
        }

        public final void setFreezeStatus(Integer num) {
            this.freezeStatus = num;
        }

        public final void setHighestPriorityFreezeCode(String str) {
            this.highestPriorityFreezeCode = str;
        }

        public final void setKycStatus(String str) {
            this.kycStatus = str;
        }

        public final void setShowBlocker(Object obj) {
            this.showBlocker = obj;
        }

        public final void setShowWalletOfflineP2M(Object obj) {
            this.showWalletOfflineP2M = obj;
        }

        public final void setSsoId(String str) {
            this.ssoId = str;
        }

        public final void setUserState(String str) {
            this.userState = str;
        }

        public final void setWalletTypeCategory(String str) {
            this.walletTypeCategory = str;
        }
    }

    private final CJRUserDetailsResponse toCJRUserDetailsResponse(CJRUserDetailsForExtCallResponse cJRUserDetailsForExtCallResponse) {
        CJRUserDetailsResponse.Response response = new CJRUserDetailsResponse.Response();
        Response response2 = cJRUserDetailsForExtCallResponse.response;
        response.setSsoId(response2 != null ? response2.getSsoId() : null);
        response.setHighestPriorityFreezeCode(response2 != null ? response2.getHighestPriorityFreezeCode() : null);
        response.setFreezeDescription(response2 != null ? response2.getFreezeDescription() : null);
        response.setFreezeCode(response2 != null ? response2.getFreezeCode() : null);
        response.setUserState(response2 != null ? response2.getUserState() : null);
        response.setFreezeStatus(response2 != null ? response2.getFreezeStatus() : null);
        response.setFreezeReason(response2 != null ? response2.getFreezeReason() : null);
        response.setKycStatus(response2 != null ? response2.getKycStatus() : null);
        response.setShowBlocker(response2 != null ? response2.getShowBlocker() : null);
        response.setWalletTypeCategory(response2 != null ? response2.getWalletTypeCategory() : null);
        response.setShowWalletOfflineP2M(response2 != null ? response2.getShowWalletOfflineP2M() : null);
        CJRUserDetailsResponse cJRUserDetailsResponse = new CJRUserDetailsResponse();
        cJRUserDetailsResponse.setStatusCode(cJRUserDetailsForExtCallResponse.statusCode);
        cJRUserDetailsResponse.setRequestGuid(cJRUserDetailsForExtCallResponse.requestGuid);
        cJRUserDetailsResponse.setOrderId(cJRUserDetailsForExtCallResponse.orderId);
        cJRUserDetailsResponse.setStatus(cJRUserDetailsForExtCallResponse.status);
        cJRUserDetailsResponse.setStatusMessage(cJRUserDetailsForExtCallResponse.statusMessage);
        cJRUserDetailsResponse.setResponseRaw(cJRUserDetailsForExtCallResponse.responseRaw);
        cJRUserDetailsResponse.setRawResponseMap(cJRUserDetailsForExtCallResponse.rawMapString);
        cJRUserDetailsResponse.setResponse(response);
        return cJRUserDetailsResponse;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final HashMap<String, Object> getRawResponseMap() {
        return this.rawResponseMap;
    }

    public final String getRequestGuid() {
        return this.requestGuid;
    }

    public final Response getResponse() {
        return this.response;
    }

    public final String getResponseRaw() {
        return this.responseRaw;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public final CJRUserDetailsResponse mapToCJRUserDetailsResponse(CJRUserDetailsForExtCallResponse cjrUserDetailsForExtCallResponse) {
        Intrinsics.checkNotNullParameter(cjrUserDetailsForExtCallResponse, "cjrUserDetailsForExtCallResponse");
        return toCJRUserDetailsResponse(cjrUserDetailsForExtCallResponse);
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String s10, Gson gson) {
        Intrinsics.checkNotNullParameter(s10, "s");
        Intrinsics.checkNotNullParameter(gson, "gson");
        CJRUserDetailsForExtCallResponse cJRUserDetailsForExtCallResponse = null;
        try {
            CJRUserDetailsForExtCallResponse cJRUserDetailsForExtCallResponse2 = (CJRUserDetailsForExtCallResponse) gson.fromJson(s10, CJRUserDetailsForExtCallResponse.class);
            try {
                cJRUserDetailsForExtCallResponse2.setResponseRaw(s10);
                cJRUserDetailsForExtCallResponse2.setRawResponseMap(s10);
                return cJRUserDetailsForExtCallResponse2;
            } catch (Exception e10) {
                e = e10;
                cJRUserDetailsForExtCallResponse = cJRUserDetailsForExtCallResponse2;
                e.getMessage();
                return cJRUserDetailsForExtCallResponse;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public final void setRawResponseMap(String rawResponse) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(rawResponse).optJSONObject("response");
            if (jSONObjectOptJSONObject != null) {
                this.rawResponseMap = Latkr.eszJ2B0a(jSONObjectOptJSONObject);
            }
            this.rawMapString = rawResponse;
        } catch (Exception unused) {
        }
    }

    public final void setRequestGuid(String requestGuid) {
        this.requestGuid = requestGuid;
    }

    public final void setResponse(Response response) {
        this.response = response;
    }

    public final void setResponseRaw(String responseRaw) {
        Intrinsics.checkNotNullParameter(responseRaw, "responseRaw");
        this.responseRaw = responseRaw;
    }

    public final void setStatus(String status) {
        this.status = status;
    }

    public final void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public final void setStatusMessage(String statusMessage) {
        this.statusMessage = statusMessage;
    }
}
