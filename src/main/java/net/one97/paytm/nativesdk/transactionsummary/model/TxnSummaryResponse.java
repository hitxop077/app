package net.one97.paytm.nativesdk.transactionsummary.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/transactionsummary/model/TxnSummaryResponse;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", ScanNPayPaymentsConstants.BODY, "Lnet/one97/paytm/nativesdk/transactionsummary/model/Body;", ScanNPayPaymentsConstants.HEAD, "Lnet/one97/paytm/nativesdk/transactionsummary/model/Head;", "<init>", "(Lnet/one97/paytm/nativesdk/transactionsummary/model/Body;Lnet/one97/paytm/nativesdk/transactionsummary/model/Head;)V", "getBody", "()Lnet/one97/paytm/nativesdk/transactionsummary/model/Body;", "getHead", "()Lnet/one97/paytm/nativesdk/transactionsummary/model/Head;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TxnSummaryResponse extends BaseDataModel {
    public static final int $stable = 0;

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private final Body body;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private final Head head;

    public TxnSummaryResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TxnSummaryResponse copy$default(TxnSummaryResponse txnSummaryResponse, Body body, Head head, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            body = txnSummaryResponse.body;
        }
        if ((i10 & 2) != 0) {
            head = txnSummaryResponse.head;
        }
        return txnSummaryResponse.copy(body, head);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Body getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Head getHead() {
        return this.head;
    }

    public final TxnSummaryResponse copy(Body body, Head head) {
        return new TxnSummaryResponse(body, head);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TxnSummaryResponse)) {
            return false;
        }
        TxnSummaryResponse txnSummaryResponse = (TxnSummaryResponse) other;
        return Intrinsics.areEqual(this.body, txnSummaryResponse.body) && Intrinsics.areEqual(this.head, txnSummaryResponse.head);
    }

    public final Body getBody() {
        return this.body;
    }

    public final Head getHead() {
        return this.head;
    }

    public int hashCode() {
        Body body = this.body;
        int iHashCode = (body == null ? 0 : body.hashCode()) * 31;
        Head head = this.head;
        return iHashCode + (head != null ? head.hashCode() : 0);
    }

    public String toString() {
        return "TxnSummaryResponse(body=" + this.body + ", head=" + this.head + ")";
    }

    public /* synthetic */ TxnSummaryResponse(Body body, Head head, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : body, (i10 & 2) != 0 ? null : head);
    }

    public TxnSummaryResponse(Body body, Head head) {
        this.body = body;
        this.head = head;
    }
}
