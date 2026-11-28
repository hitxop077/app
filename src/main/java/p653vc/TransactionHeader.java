package p653vc;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: vc.Bv3FS, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\u0005¨\u0006\u0016"}, d2 = {"Lvc/Bv3FS;", "Lvc/N1vNRFSd;", "", "txnDate", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lvc/Bv3FS;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTxnDate", "setTxnDate", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TransactionHeader extends N1vNRFSd {
    public static final int $stable = 8;

    @SerializedName("txnDate")
    private String txnDate;

    public TransactionHeader() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TransactionHeader copy$default(TransactionHeader transactionHeader, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = transactionHeader.txnDate;
        }
        return transactionHeader.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTxnDate() {
        return this.txnDate;
    }

    public final TransactionHeader copy(String txnDate) {
        return new TransactionHeader(txnDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TransactionHeader) && Intrinsics.areEqual(this.txnDate, ((TransactionHeader) other).txnDate);
    }

    @Override // p653vc.N1vNRFSd
    public String getTxnDate() {
        return this.txnDate;
    }

    public int hashCode() {
        String str = this.txnDate;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @Override // p653vc.N1vNRFSd
    public void setTxnDate(String str) {
        this.txnDate = str;
    }

    public String toString() {
        return "TransactionHeader(txnDate=" + this.txnDate + ")";
    }

    public TransactionHeader(String str) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.txnDate = str;
    }

    public /* synthetic */ TransactionHeader(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str);
    }
}
