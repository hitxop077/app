package Mh;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;

/* JADX INFO: renamed from: Mh.N1vNRFSd, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"LMh/N1vNRFSd;", "", "", "categoryId", TxnTagBottomSheetV3.STREAM_SOURCE, "txnDate", "txnId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "getCategoryId", "aXYSYCVY", "getStreamSource", "eLbhX59K", "getTxnDate", "zDWsfFRp", "getTxnId", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TransactionGetTagRequest {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName(TxnTagBottomSheetV3.STREAM_SOURCE)
    private final String streamSource;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("txnDate")
    private final String txnDate;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("categoryId")
    private final String categoryId;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("txnId")
    private final String txnId;

    public TransactionGetTagRequest(String str, String streamSource, String txnDate, String str2) {
        Intrinsics.checkNotNullParameter(streamSource, "streamSource");
        Intrinsics.checkNotNullParameter(txnDate, "txnDate");
        this.categoryId = str;
        this.streamSource = streamSource;
        this.txnDate = txnDate;
        this.txnId = str2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionGetTagRequest)) {
            return false;
        }
        TransactionGetTagRequest transactionGetTagRequest = (TransactionGetTagRequest) other;
        return Intrinsics.areEqual(this.categoryId, transactionGetTagRequest.categoryId) && Intrinsics.areEqual(this.streamSource, transactionGetTagRequest.streamSource) && Intrinsics.areEqual(this.txnDate, transactionGetTagRequest.txnDate) && Intrinsics.areEqual(this.txnId, transactionGetTagRequest.txnId);
    }

    public int hashCode() {
        String str = this.categoryId;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.streamSource.hashCode()) * 31) + this.txnDate.hashCode()) * 31;
        String str2 = this.txnId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "TransactionGetTagRequest(categoryId=" + this.categoryId + ", streamSource=" + this.streamSource + ", txnDate=" + this.txnDate + ", txnId=" + this.txnId + ")";
    }
}
