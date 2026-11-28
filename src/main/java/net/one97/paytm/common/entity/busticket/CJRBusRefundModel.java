package net.one97.paytm.common.entity.busticket;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B=\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eR\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012¨\u0006!"}, d2 = {"Lnet/one97/paytm/common/entity/busticket/CJRBusRefundModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "statusText", "", "transactionDetails", "", "Lnet/one97/paytm/common/entity/busticket/CJRBusTransactionModel;", "status", "refundInitiated", "", "total", "userCreditInitiateTimeStamp", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getStatusText", "()Ljava/lang/String;", "setStatusText", "(Ljava/lang/String;)V", "getTransactionDetails", "()Ljava/util/List;", "setTransactionDetails", "(Ljava/util/List;)V", "getStatus", "setStatus", "getRefundInitiated", "()Z", "setRefundInitiated", "(Z)V", "getTotal", "setTotal", "getUserCreditInitiateTimeStamp", "setUserCreditInitiateTimeStamp", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRBusRefundModel extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("refund_initiated")
    private boolean refundInitiated;

    @SerializedName("status")
    private String status;

    @SerializedName("status_text")
    private String statusText;

    @SerializedName("total")
    private String total;

    @SerializedName("transaction_details")
    private List<CJRBusTransactionModel> transactionDetails;

    @SerializedName("userCreditInitiateTimestamp")
    private String userCreditInitiateTimeStamp;

    public CJRBusRefundModel(String statusText, List<CJRBusTransactionModel> transactionDetails, String status, boolean z10, String total, String userCreditInitiateTimeStamp) {
        Intrinsics.checkNotNullParameter(statusText, "statusText");
        Intrinsics.checkNotNullParameter(transactionDetails, "transactionDetails");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(total, "total");
        Intrinsics.checkNotNullParameter(userCreditInitiateTimeStamp, "userCreditInitiateTimeStamp");
        this.statusText = statusText;
        this.transactionDetails = transactionDetails;
        this.status = status;
        this.refundInitiated = z10;
        this.total = total;
        this.userCreditInitiateTimeStamp = userCreditInitiateTimeStamp;
    }

    public final boolean getRefundInitiated() {
        return this.refundInitiated;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStatusText() {
        return this.statusText;
    }

    public final String getTotal() {
        return this.total;
    }

    public final List<CJRBusTransactionModel> getTransactionDetails() {
        return this.transactionDetails;
    }

    public final String getUserCreditInitiateTimeStamp() {
        return this.userCreditInitiateTimeStamp;
    }

    public final void setRefundInitiated(boolean z10) {
        this.refundInitiated = z10;
    }

    public final void setStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.status = str;
    }

    public final void setStatusText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.statusText = str;
    }

    public final void setTotal(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.total = str;
    }

    public final void setTransactionDetails(List<CJRBusTransactionModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.transactionDetails = list;
    }

    public final void setUserCreditInitiateTimeStamp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userCreditInitiateTimeStamp = str;
    }
}
