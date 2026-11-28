package Hg;

import Mg.PaymentHistoryTransactionItems;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: renamed from: Hg.JmXmcSi, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001B»\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u001c\b\u0002\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0018J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0018J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0018J\u0012\u0010\"\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b\"\u0010#J$\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0006HÆ\u0003¢\u0006\u0004\b$\u0010\u001aJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b'\u0010&JÄ\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u001c\b\u0002\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\u0018J\u0010\u0010+\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020\u00122\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b/\u00100R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u0018\"\u0004\b3\u00104R6\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u00105\u001a\u0004\b6\u0010\u001a\"\u0004\b7\u00108R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u00109\u001a\u0004\b:\u0010\u001c\"\u0004\b;\u0010<R$\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u00109\u001a\u0004\b=\u0010\u001c\"\u0004\b>\u0010<R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\b?\u0010\u001cR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u00101\u001a\u0004\b@\u0010\u0018\"\u0004\bA\u00104R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00101\u001a\u0004\bB\u0010\u0018\"\u0004\bC\u00104R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u00101\u001a\u0004\bD\u0010\u0018\"\u0004\bE\u00104R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010F\u001a\u0004\bG\u0010#\"\u0004\bH\u0010IR6\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u00105\u001a\u0004\bJ\u0010\u001a\"\u0004\bK\u00108R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010L\u001a\u0004\bM\u0010&\"\u0004\bN\u0010OR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010L\u001a\u0004\b\u0014\u0010&¨\u0006P"}, d2 = {"LHg/JmXmcSi;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "entityId", "Ljava/util/ArrayList;", "LMg/GU39Hcg;", "Lkotlin/collections/ArrayList;", "txns", "Lcom/google/gson/JsonElement;", "paginationParams", "updatesPaginationParams", "extendedInfo", "message", "responseCode", "status", "", "httpCode", "removedIds", "", "invalidateStoredData", "isRetryAble", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;Lcom/google/gson/JsonElement;Lcom/google/gson/JsonElement;Lcom/google/gson/JsonElement;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/ArrayList;", "component3", "()Lcom/google/gson/JsonElement;", "component4", "component5", "component6", "component7", "component8", "component9", "()Ljava/lang/Integer;", "component10", "component11", "()Ljava/lang/Boolean;", "component12", "copy", "(Ljava/lang/String;Ljava/util/ArrayList;Lcom/google/gson/JsonElement;Lcom/google/gson/JsonElement;Lcom/google/gson/JsonElement;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/Boolean;)LHg/JmXmcSi;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEntityId", "setEntityId", "(Ljava/lang/String;)V", "Ljava/util/ArrayList;", "getTxns", "setTxns", "(Ljava/util/ArrayList;)V", "Lcom/google/gson/JsonElement;", "getPaginationParams", "setPaginationParams", "(Lcom/google/gson/JsonElement;)V", "getUpdatesPaginationParams", "setUpdatesPaginationParams", "getExtendedInfo", "getMessage", "setMessage", "getResponseCode", "setResponseCode", "getStatus", "setStatus", "Ljava/lang/Integer;", "getHttpCode", "setHttpCode", "(Ljava/lang/Integer;)V", "getRemovedIds", "setRemovedIds", "Ljava/lang/Boolean;", "getInvalidateStoredData", "setInvalidateStoredData", "(Ljava/lang/Boolean;)V", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaymentHistoryResponse extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("entityId")
    private String entityId;

    @SerializedName("extendedInfo")
    private final JsonElement extendedInfo;

    @SerializedName("httpCode")
    private Integer httpCode;

    @SerializedName("invalidateStoredData")
    private Boolean invalidateStoredData;

    @SerializedName("isRetryAble")
    private final Boolean isRetryAble;

    @SerializedName("message")
    private String message;

    @SerializedName("paginationParams")
    private JsonElement paginationParams;

    @SerializedName("removedIds")
    private ArrayList<String> removedIds;

    @SerializedName("responseCode")
    private String responseCode;

    @SerializedName("status")
    private String status;

    @SerializedName("txns")
    private ArrayList<PaymentHistoryTransactionItems> txns;

    @SerializedName("updatesPaginationParams")
    private JsonElement updatesPaginationParams;

    public PaymentHistoryResponse() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentHistoryResponse copy$default(PaymentHistoryResponse paymentHistoryResponse, String str, ArrayList arrayList, JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3, String str2, String str3, String str4, Integer num, ArrayList arrayList2, Boolean bool, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = paymentHistoryResponse.entityId;
        }
        if ((i10 & 2) != 0) {
            arrayList = paymentHistoryResponse.txns;
        }
        if ((i10 & 4) != 0) {
            jsonElement = paymentHistoryResponse.paginationParams;
        }
        if ((i10 & 8) != 0) {
            jsonElement2 = paymentHistoryResponse.updatesPaginationParams;
        }
        if ((i10 & 16) != 0) {
            jsonElement3 = paymentHistoryResponse.extendedInfo;
        }
        if ((i10 & 32) != 0) {
            str2 = paymentHistoryResponse.message;
        }
        if ((i10 & 64) != 0) {
            str3 = paymentHistoryResponse.responseCode;
        }
        if ((i10 & 128) != 0) {
            str4 = paymentHistoryResponse.status;
        }
        if ((i10 & 256) != 0) {
            num = paymentHistoryResponse.httpCode;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            arrayList2 = paymentHistoryResponse.removedIds;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            bool = paymentHistoryResponse.invalidateStoredData;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            bool2 = paymentHistoryResponse.isRetryAble;
        }
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        Integer num2 = num;
        ArrayList arrayList3 = arrayList2;
        String str5 = str3;
        String str6 = str4;
        JsonElement jsonElement4 = jsonElement3;
        String str7 = str2;
        return paymentHistoryResponse.copy(str, arrayList, jsonElement, jsonElement2, jsonElement4, str7, str5, str6, num2, arrayList3, bool3, bool4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    public final ArrayList<String> component10() {
        return this.removedIds;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getInvalidateStoredData() {
        return this.invalidateStoredData;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getIsRetryAble() {
        return this.isRetryAble;
    }

    public final ArrayList<PaymentHistoryTransactionItems> component2() {
        return this.txns;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonElement getPaginationParams() {
        return this.paginationParams;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final JsonElement getUpdatesPaginationParams() {
        return this.updatesPaginationParams;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final JsonElement getExtendedInfo() {
        return this.extendedInfo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getResponseCode() {
        return this.responseCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getHttpCode() {
        return this.httpCode;
    }

    public final PaymentHistoryResponse copy(String entityId, ArrayList<PaymentHistoryTransactionItems> txns, JsonElement paginationParams, JsonElement updatesPaginationParams, JsonElement extendedInfo, String message, String responseCode, String status, Integer httpCode, ArrayList<String> removedIds, Boolean invalidateStoredData, Boolean isRetryAble) {
        return new PaymentHistoryResponse(entityId, txns, paginationParams, updatesPaginationParams, extendedInfo, message, responseCode, status, httpCode, removedIds, invalidateStoredData, isRetryAble);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentHistoryResponse)) {
            return false;
        }
        PaymentHistoryResponse paymentHistoryResponse = (PaymentHistoryResponse) other;
        return Intrinsics.areEqual(this.entityId, paymentHistoryResponse.entityId) && Intrinsics.areEqual(this.txns, paymentHistoryResponse.txns) && Intrinsics.areEqual(this.paginationParams, paymentHistoryResponse.paginationParams) && Intrinsics.areEqual(this.updatesPaginationParams, paymentHistoryResponse.updatesPaginationParams) && Intrinsics.areEqual(this.extendedInfo, paymentHistoryResponse.extendedInfo) && Intrinsics.areEqual(this.message, paymentHistoryResponse.message) && Intrinsics.areEqual(this.responseCode, paymentHistoryResponse.responseCode) && Intrinsics.areEqual(this.status, paymentHistoryResponse.status) && Intrinsics.areEqual(this.httpCode, paymentHistoryResponse.httpCode) && Intrinsics.areEqual(this.removedIds, paymentHistoryResponse.removedIds) && Intrinsics.areEqual(this.invalidateStoredData, paymentHistoryResponse.invalidateStoredData) && Intrinsics.areEqual(this.isRetryAble, paymentHistoryResponse.isRetryAble);
    }

    public final String getEntityId() {
        return this.entityId;
    }

    public final JsonElement getExtendedInfo() {
        return this.extendedInfo;
    }

    public final Integer getHttpCode() {
        return this.httpCode;
    }

    public final Boolean getInvalidateStoredData() {
        return this.invalidateStoredData;
    }

    public final String getMessage() {
        return this.message;
    }

    public final JsonElement getPaginationParams() {
        return this.paginationParams;
    }

    public final ArrayList<String> getRemovedIds() {
        return this.removedIds;
    }

    public final String getResponseCode() {
        return this.responseCode;
    }

    public final String getStatus() {
        return this.status;
    }

    public final ArrayList<PaymentHistoryTransactionItems> getTxns() {
        return this.txns;
    }

    public final JsonElement getUpdatesPaginationParams() {
        return this.updatesPaginationParams;
    }

    public int hashCode() {
        String str = this.entityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ArrayList<PaymentHistoryTransactionItems> arrayList = this.txns;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        JsonElement jsonElement = this.paginationParams;
        int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        JsonElement jsonElement2 = this.updatesPaginationParams;
        int iHashCode4 = (iHashCode3 + (jsonElement2 == null ? 0 : jsonElement2.hashCode())) * 31;
        JsonElement jsonElement3 = this.extendedInfo;
        int iHashCode5 = (iHashCode4 + (jsonElement3 == null ? 0 : jsonElement3.hashCode())) * 31;
        String str2 = this.message;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.responseCode;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.status;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.httpCode;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.removedIds;
        int iHashCode10 = (iHashCode9 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        Boolean bool = this.invalidateStoredData;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isRetryAble;
        return iHashCode11 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final Boolean isRetryAble() {
        return this.isRetryAble;
    }

    public final void setEntityId(String str) {
        this.entityId = str;
    }

    public final void setHttpCode(Integer num) {
        this.httpCode = num;
    }

    public final void setInvalidateStoredData(Boolean bool) {
        this.invalidateStoredData = bool;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setPaginationParams(JsonElement jsonElement) {
        this.paginationParams = jsonElement;
    }

    public final void setRemovedIds(ArrayList<String> arrayList) {
        this.removedIds = arrayList;
    }

    public final void setResponseCode(String str) {
        this.responseCode = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setTxns(ArrayList<PaymentHistoryTransactionItems> arrayList) {
        this.txns = arrayList;
    }

    public final void setUpdatesPaginationParams(JsonElement jsonElement) {
        this.updatesPaginationParams = jsonElement;
    }

    public String toString() {
        return "PaymentHistoryResponse(entityId=" + this.entityId + ", txns=" + this.txns + ", paginationParams=" + this.paginationParams + ", updatesPaginationParams=" + this.updatesPaginationParams + ", extendedInfo=" + this.extendedInfo + ", message=" + this.message + ", responseCode=" + this.responseCode + ", status=" + this.status + ", httpCode=" + this.httpCode + ", removedIds=" + this.removedIds + ", invalidateStoredData=" + this.invalidateStoredData + ", isRetryAble=" + this.isRetryAble + ")";
    }

    public /* synthetic */ PaymentHistoryResponse(String str, ArrayList arrayList, JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3, String str2, String str3, String str4, Integer num, ArrayList arrayList2, Boolean bool, Boolean bool2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : arrayList, (i10 & 4) != 0 ? JsonNull.INSTANCE : jsonElement, (i10 & 8) != 0 ? null : jsonElement2, (i10 & 16) != 0 ? null : jsonElement3, (i10 & 32) != 0 ? null : str2, (i10 & 64) != 0 ? null : str3, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? null : num, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : arrayList2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : bool, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : bool2);
    }

    public PaymentHistoryResponse(String str, ArrayList<PaymentHistoryTransactionItems> arrayList, JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3, String str2, String str3, String str4, Integer num, ArrayList<String> arrayList2, Boolean bool, Boolean bool2) {
        this.entityId = str;
        this.txns = arrayList;
        this.paginationParams = jsonElement;
        this.updatesPaginationParams = jsonElement2;
        this.extendedInfo = jsonElement3;
        this.message = str2;
        this.responseCode = str3;
        this.status = str4;
        this.httpCode = num;
        this.removedIds = arrayList2;
        this.invalidateStoredData = bool;
        this.isRetryAble = bool2;
    }
}
