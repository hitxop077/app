package com.paytmbank.walletnew.passbook.beans;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.WalletNetworkDataEncryption;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010+\u001a\u0004\u0018\u00010\u00012\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0006\u0010,\u001a\u00020-H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR \u0010\u0018\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR6\u0010\u001b\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u001cj\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u0001`\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\rR \u0010%\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u000fR \u0010(\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u000f¨\u0006."}, d2 = {"Lcom/paytmbank/walletnew/passbook/beans/PBCJRLedgerV2;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "<init>", "()V", "lastUpdateTime", "", "getLastUpdateTime", "()J", "setLastUpdateTime", "(J)V", "ledgerTag", "", "getLedgerTag", "()Ljava/lang/String;", "setLedgerTag", "(Ljava/lang/String;)V", "requestFGuid", "getRequestFGuid", "orderId", "getOrderId", "statusCode", "getStatusCode", "statusMessage", "getStatusMessage", "response", "getResponse", "setResponse", "transactionList", "Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "Lkotlin/collections/ArrayList;", "getTransactionList", "()Ljava/util/ArrayList;", "setTransactionList", "(Ljava/util/ArrayList;)V", "metadata", "getMetadata", "key", "getKey", "setKey", "iv", "getIv", "setIv", "parseResponse", "gson", "Lcom/google/gson/Gson;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBCJRLedgerV2 extends PBNetworkDataModel {

    @SerializedName("iv")
    private String iv;

    @SerializedName("key")
    private String key;

    @SerializedName("mLastUpdateTime")
    private long lastUpdateTime;

    @SerializedName("ledgerTag")
    private String ledgerTag = "";

    @SerializedName("mMetadata")
    private final String metadata;

    @SerializedName("orderId")
    private final String orderId;

    @SerializedName("requestGuid")
    private final String requestFGuid;

    @SerializedName("response")
    private String response;

    @SerializedName("statusCode")
    private final String statusCode;

    @SerializedName("statusMessage")
    private final String statusMessage;

    @SerializedName("transactionList")
    private ArrayList<PBCJRTransaction> transactionList;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/paytmbank/walletnew/passbook/beans/PBCJRLedgerV2$a", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends TypeToken<List<? extends PBCJRTransaction>> {
    }

    public final String getIv() {
        return this.iv;
    }

    public final String getKey() {
        return this.key;
    }

    public final long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public final String getLedgerTag() {
        return this.ledgerTag;
    }

    public final String getMetadata() {
        return this.metadata;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getRequestFGuid() {
        return this.requestFGuid;
    }

    public final String getResponse() {
        return this.response;
    }

    public final String getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public final ArrayList<PBCJRTransaction> getTransactionList() {
        return this.transactionList;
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
            objFromJson = gson.fromJson(response, (Class<Object>) PBCJRLedgerV2.class);
            try {
                PBCJRLedgerV2 pBCJRLedgerV2 = (PBCJRLedgerV2) objFromJson;
                String str2 = pBCJRLedgerV2 != null ? pBCJRLedgerV2.response : null;
                if (str2 != null && (str = this.key) != null && this.iv != null) {
                    WalletNetworkDataEncryption walletNetworkDataEncryption = WalletNetworkDataEncryption.INSTANCE;
                    Intrinsics.checkNotNull(str);
                    String str3 = this.iv;
                    Intrinsics.checkNotNull(str3);
                    Object objFromJson2 = gson.fromJson(walletNetworkDataEncryption.aesDecrypt(str2, str, str3), new a().getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                    List list = (List) objFromJson2;
                    PBCJRLedgerV2 pBCJRLedgerV3 = (PBCJRLedgerV2) objFromJson;
                    if (pBCJRLedgerV3 != null) {
                        pBCJRLedgerV3.transactionList = (ArrayList) list;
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

    public final void setLastUpdateTime(long j10) {
        this.lastUpdateTime = j10;
    }

    public final void setLedgerTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ledgerTag = str;
    }

    public final void setResponse(String str) {
        this.response = str;
    }

    public final void setTransactionList(ArrayList<PBCJRTransaction> arrayList) {
        this.transactionList = arrayList;
    }
}
