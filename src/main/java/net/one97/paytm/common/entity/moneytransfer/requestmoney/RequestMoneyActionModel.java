package net.one97.paytm.common.entity.moneytransfer.requestmoney;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/requestmoney/RequestMoneyActionModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "payerVA", "", "amount", "payeeName", "payeeVa", "txnId", "note", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPayerVA", "()Ljava/lang/String;", "getAmount", "getPayeeName", "getPayeeVa", "getTxnId", "getNote", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RequestMoneyActionModel implements IJRDataModel {

    @SerializedName("amount")
    private final String amount;

    @SerializedName("note")
    private final String note;

    @SerializedName("payeeName")
    private final String payeeName;

    @SerializedName("payeeVa")
    private final String payeeVa;

    @SerializedName("payerVA")
    private final String payerVA;

    @SerializedName("txnId")
    private final String txnId;

    public RequestMoneyActionModel(String payerVA, String amount, String payeeName, String payeeVa, String txnId, String note) {
        Intrinsics.checkNotNullParameter(payerVA, "payerVA");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        Intrinsics.checkNotNullParameter(payeeVa, "payeeVa");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(note, "note");
        this.payerVA = payerVA;
        this.amount = amount;
        this.payeeName = payeeName;
        this.payeeVa = payeeVa;
        this.txnId = txnId;
        this.note = note;
    }

    public static /* synthetic */ RequestMoneyActionModel copy$default(RequestMoneyActionModel requestMoneyActionModel, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = requestMoneyActionModel.payerVA;
        }
        if ((i10 & 2) != 0) {
            str2 = requestMoneyActionModel.amount;
        }
        if ((i10 & 4) != 0) {
            str3 = requestMoneyActionModel.payeeName;
        }
        if ((i10 & 8) != 0) {
            str4 = requestMoneyActionModel.payeeVa;
        }
        if ((i10 & 16) != 0) {
            str5 = requestMoneyActionModel.txnId;
        }
        if ((i10 & 32) != 0) {
            str6 = requestMoneyActionModel.note;
        }
        String str7 = str5;
        String str8 = str6;
        return requestMoneyActionModel.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayerVA() {
        return this.payerVA;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPayeeName() {
        return this.payeeName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPayeeVa() {
        return this.payeeVa;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    public final RequestMoneyActionModel copy(String payerVA, String amount, String payeeName, String payeeVa, String txnId, String note) {
        Intrinsics.checkNotNullParameter(payerVA, "payerVA");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        Intrinsics.checkNotNullParameter(payeeVa, "payeeVa");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(note, "note");
        return new RequestMoneyActionModel(payerVA, amount, payeeName, payeeVa, txnId, note);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestMoneyActionModel)) {
            return false;
        }
        RequestMoneyActionModel requestMoneyActionModel = (RequestMoneyActionModel) other;
        return Intrinsics.areEqual(this.payerVA, requestMoneyActionModel.payerVA) && Intrinsics.areEqual(this.amount, requestMoneyActionModel.amount) && Intrinsics.areEqual(this.payeeName, requestMoneyActionModel.payeeName) && Intrinsics.areEqual(this.payeeVa, requestMoneyActionModel.payeeVa) && Intrinsics.areEqual(this.txnId, requestMoneyActionModel.txnId) && Intrinsics.areEqual(this.note, requestMoneyActionModel.note);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getPayeeName() {
        return this.payeeName;
    }

    public final String getPayeeVa() {
        return this.payeeVa;
    }

    public final String getPayerVA() {
        return this.payerVA;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public int hashCode() {
        return (((((((((this.payerVA.hashCode() * 31) + this.amount.hashCode()) * 31) + this.payeeName.hashCode()) * 31) + this.payeeVa.hashCode()) * 31) + this.txnId.hashCode()) * 31) + this.note.hashCode();
    }

    public String toString() {
        return "RequestMoneyActionModel(payerVA=" + this.payerVA + ", amount=" + this.amount + ", payeeName=" + this.payeeName + ", payeeVa=" + this.payeeVa + ", txnId=" + this.txnId + ", note=" + this.note + ")";
    }
}
