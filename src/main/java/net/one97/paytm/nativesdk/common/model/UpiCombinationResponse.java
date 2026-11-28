package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u00124\b\u0002\u0010\t\u001a.\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0007\u0018\u00010\nj\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0007\u0018\u0001`\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J5\u0010\u001f\u001a.\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0007\u0018\u00010\nj\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0007\u0018\u0001`\fHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0081\u0001\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000724\b\u0002\u0010\t\u001a.\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0007\u0018\u00010\nj\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0007\u0018\u0001`\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016RB\u0010\t\u001a.\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0007\u0018\u00010\nj\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0007\u0018\u0001`\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/UpiCombinationResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "status", "", "respCode", "respMsg", "sourcePaymentInstrumentList", "", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "transactionMatrix", "Ljava/util/HashMap;", "Lnet/one97/paytm/nativesdk/common/model/TransactionMatrixValue;", "Lkotlin/collections/HashMap;", Constants.EXTRA_SENDER_INFO, "Lnet/one97/paytm/nativesdk/common/model/SenderInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/HashMap;Lnet/one97/paytm/nativesdk/common/model/SenderInfo;)V", "getStatus", "()Ljava/lang/String;", "getRespCode", "getRespMsg", "getSourcePaymentInstrumentList", "()Ljava/util/List;", "getTransactionMatrix", "()Ljava/util/HashMap;", "getSenderInfo", "()Lnet/one97/paytm/nativesdk/common/model/SenderInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiCombinationResponse extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("respCode")
    private final String respCode;

    @SerializedName("respMsg")
    private final String respMsg;

    @SerializedName(Constants.EXTRA_SENDER_INFO)
    private final SenderInfo senderInfo;

    @SerializedName("sourcePaymentInstrumentList")
    private final List<VpaBankAccountDetail> sourcePaymentInstrumentList;

    @SerializedName("status")
    private final String status;

    @SerializedName("transactionMatrix")
    private final HashMap<String, List<TransactionMatrixValue>> transactionMatrix;

    public UpiCombinationResponse() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiCombinationResponse copy$default(UpiCombinationResponse upiCombinationResponse, String str, String str2, String str3, List list, HashMap map, SenderInfo senderInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiCombinationResponse.status;
        }
        if ((i10 & 2) != 0) {
            str2 = upiCombinationResponse.respCode;
        }
        if ((i10 & 4) != 0) {
            str3 = upiCombinationResponse.respMsg;
        }
        if ((i10 & 8) != 0) {
            list = upiCombinationResponse.sourcePaymentInstrumentList;
        }
        if ((i10 & 16) != 0) {
            map = upiCombinationResponse.transactionMatrix;
        }
        if ((i10 & 32) != 0) {
            senderInfo = upiCombinationResponse.senderInfo;
        }
        HashMap map2 = map;
        SenderInfo senderInfo2 = senderInfo;
        return upiCombinationResponse.copy(str, str2, str3, list, map2, senderInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRespMsg() {
        return this.respMsg;
    }

    public final List<VpaBankAccountDetail> component4() {
        return this.sourcePaymentInstrumentList;
    }

    public final HashMap<String, List<TransactionMatrixValue>> component5() {
        return this.transactionMatrix;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SenderInfo getSenderInfo() {
        return this.senderInfo;
    }

    public final UpiCombinationResponse copy(String status, String respCode, String respMsg, List<VpaBankAccountDetail> sourcePaymentInstrumentList, HashMap<String, List<TransactionMatrixValue>> transactionMatrix, SenderInfo senderInfo) {
        return new UpiCombinationResponse(status, respCode, respMsg, sourcePaymentInstrumentList, transactionMatrix, senderInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiCombinationResponse)) {
            return false;
        }
        UpiCombinationResponse upiCombinationResponse = (UpiCombinationResponse) other;
        return Intrinsics.areEqual(this.status, upiCombinationResponse.status) && Intrinsics.areEqual(this.respCode, upiCombinationResponse.respCode) && Intrinsics.areEqual(this.respMsg, upiCombinationResponse.respMsg) && Intrinsics.areEqual(this.sourcePaymentInstrumentList, upiCombinationResponse.sourcePaymentInstrumentList) && Intrinsics.areEqual(this.transactionMatrix, upiCombinationResponse.transactionMatrix) && Intrinsics.areEqual(this.senderInfo, upiCombinationResponse.senderInfo);
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final String getRespMsg() {
        return this.respMsg;
    }

    public final SenderInfo getSenderInfo() {
        return this.senderInfo;
    }

    public final List<VpaBankAccountDetail> getSourcePaymentInstrumentList() {
        return this.sourcePaymentInstrumentList;
    }

    public final String getStatus() {
        return this.status;
    }

    public final HashMap<String, List<TransactionMatrixValue>> getTransactionMatrix() {
        return this.transactionMatrix;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.respCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.respMsg;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<VpaBankAccountDetail> list = this.sourcePaymentInstrumentList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        HashMap<String, List<TransactionMatrixValue>> map = this.transactionMatrix;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        SenderInfo senderInfo = this.senderInfo;
        return iHashCode5 + (senderInfo != null ? senderInfo.hashCode() : 0);
    }

    public String toString() {
        return "UpiCombinationResponse(status=" + this.status + ", respCode=" + this.respCode + ", respMsg=" + this.respMsg + ", sourcePaymentInstrumentList=" + this.sourcePaymentInstrumentList + ", transactionMatrix=" + this.transactionMatrix + ", senderInfo=" + this.senderInfo + ")";
    }

    public /* synthetic */ UpiCombinationResponse(String str, String str2, String str3, List list, HashMap map, SenderInfo senderInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : list, (i10 & 16) != 0 ? null : map, (i10 & 32) != 0 ? null : senderInfo);
    }

    public UpiCombinationResponse(String str, String str2, String str3, List<VpaBankAccountDetail> list, HashMap<String, List<TransactionMatrixValue>> map, SenderInfo senderInfo) {
        this.status = str;
        this.respCode = str2;
        this.respMsg = str3;
        this.sourcePaymentInstrumentList = list;
        this.transactionMatrix = map;
        this.senderInfo = senderInfo;
    }
}
