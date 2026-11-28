package com.paytmbank.walletnew.utilitycommon.common.model;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.WalletNetworkDataEncryption;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\"\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010#\u001a\u00020$H\u0016J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003JQ\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR \u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0017R \u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0017R\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00062"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/common/model/ContactRecentResponse;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "orderId", "", "response", "", "statusMessage", "requestGuid", "status", "statusCode", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/Object;", "getResponse", "()Ljava/lang/String;", "getStatusMessage", "getRequestGuid", "getStatus", "getStatusCode", "key", "getKey", "setKey", "(Ljava/lang/String;)V", "iv", "getIv", "setIv", "responseItems", "", "Lcom/paytmbank/walletnew/utilitycommon/common/model/ResponseItem;", "getResponseItems", "()Ljava/util/List;", "setResponseItems", "(Ljava/util/List;)V", "parseResponse", "gson", "Lcom/google/gson/Gson;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ContactRecentResponse extends PBNetworkDataModel {

    @SerializedName("iv")
    private String iv;

    @SerializedName("key")
    private String key;

    @SerializedName("orderId")
    private final Object orderId;

    @SerializedName("requestGuid")
    private final Object requestGuid;

    @SerializedName("response")
    private final String response;
    private List<ResponseItem> responseItems;

    @SerializedName("status")
    private final String status;

    @SerializedName("statusCode")
    private final String statusCode;

    @SerializedName("statusMessage")
    private final String statusMessage;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/paytmbank/walletnew/utilitycommon/common/model/ContactRecentResponse$a", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/paytmbank/walletnew/utilitycommon/common/model/ResponseItem;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends TypeToken<List<? extends ResponseItem>> {
    }

    public ContactRecentResponse() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ ContactRecentResponse copy$default(ContactRecentResponse contactRecentResponse, Object obj, String str, String str2, Object obj2, String str3, String str4, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = contactRecentResponse.orderId;
        }
        if ((i10 & 2) != 0) {
            str = contactRecentResponse.response;
        }
        if ((i10 & 4) != 0) {
            str2 = contactRecentResponse.statusMessage;
        }
        if ((i10 & 8) != 0) {
            obj2 = contactRecentResponse.requestGuid;
        }
        if ((i10 & 16) != 0) {
            str3 = contactRecentResponse.status;
        }
        if ((i10 & 32) != 0) {
            str4 = contactRecentResponse.statusCode;
        }
        String str5 = str3;
        String str6 = str4;
        return contactRecentResponse.copy(obj, str, str2, obj2, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getRequestGuid() {
        return this.requestGuid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStatusCode() {
        return this.statusCode;
    }

    public final ContactRecentResponse copy(Object orderId, String response, String statusMessage, Object requestGuid, String status, String statusCode) {
        return new ContactRecentResponse(orderId, response, statusMessage, requestGuid, status, statusCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactRecentResponse)) {
            return false;
        }
        ContactRecentResponse contactRecentResponse = (ContactRecentResponse) other;
        return Intrinsics.areEqual(this.orderId, contactRecentResponse.orderId) && Intrinsics.areEqual(this.response, contactRecentResponse.response) && Intrinsics.areEqual(this.statusMessage, contactRecentResponse.statusMessage) && Intrinsics.areEqual(this.requestGuid, contactRecentResponse.requestGuid) && Intrinsics.areEqual(this.status, contactRecentResponse.status) && Intrinsics.areEqual(this.statusCode, contactRecentResponse.statusCode);
    }

    public final String getIv() {
        return this.iv;
    }

    public final String getKey() {
        return this.key;
    }

    public final Object getOrderId() {
        return this.orderId;
    }

    public final Object getRequestGuid() {
        return this.requestGuid;
    }

    public final String getResponse() {
        return this.response;
    }

    public final List<ResponseItem> getResponseItems() {
        return this.responseItems;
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

    public int hashCode() {
        Object obj = this.orderId;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        String str = this.response;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.statusMessage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj2 = this.requestGuid;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        String str3 = this.status;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.statusCode;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.paytmbank.networkmodule.model.PBNetworkDataModel
    public PBNetworkDataModel parseResponse(String response, Gson gson) {
        Object objFromJson;
        String str;
        Intrinsics.checkNotNullParameter(gson, "gson");
        Object obj = null;
        try {
            objFromJson = gson.fromJson(response, (Class<Object>) ContactRecentResponse.class);
            try {
                ContactRecentResponse contactRecentResponse = (ContactRecentResponse) objFromJson;
                String str2 = contactRecentResponse != null ? contactRecentResponse.response : null;
                if (str2 != null && (str = this.key) != null && this.iv != null) {
                    WalletNetworkDataEncryption walletNetworkDataEncryption = WalletNetworkDataEncryption.INSTANCE;
                    Intrinsics.checkNotNull(str);
                    String str3 = this.iv;
                    Intrinsics.checkNotNull(str3);
                    Object objFromJson2 = gson.fromJson(walletNetworkDataEncryption.aesDecrypt(str2, str, str3), new a().getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                    List<ResponseItem> list = (List) objFromJson2;
                    ContactRecentResponse contactRecentResponse2 = (ContactRecentResponse) objFromJson;
                    if (contactRecentResponse2 != null) {
                        contactRecentResponse2.responseItems = list;
                    }
                }
            } catch (Exception e10) {
                e = e10;
                obj = objFromJson;
                e.getMessage();
                objFromJson = obj;
            }
        } catch (Exception e11) {
            e = e11;
        }
        return (PBNetworkDataModel) objFromJson;
    }

    public final void setIv(String str) {
        this.iv = str;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setResponseItems(List<ResponseItem> list) {
        this.responseItems = list;
    }

    public String toString() {
        return "ContactRecentResponse(orderId=" + this.orderId + ", response=" + this.response + ", statusMessage=" + this.statusMessage + ", requestGuid=" + this.requestGuid + ", status=" + this.status + ", statusCode=" + this.statusCode + ")";
    }

    public /* synthetic */ ContactRecentResponse(Object obj, String str, String str2, Object obj2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4);
    }

    public ContactRecentResponse(Object obj, String str, String str2, Object obj2, String str3, String str4) {
        this.orderId = obj;
        this.response = str;
        this.statusMessage = str2;
        this.requestGuid = obj2;
        this.status = str3;
        this.statusCode = str4;
    }
}
