package Ff;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: Ff.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"LFf/AAnYcst;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "LFf/MY3jR;", SFMiYa.ORDER_SUMMARY_IS_FROM_API, "Lnet/one97/paytm/pluginupi/common/model/transaction/CWlPQz9u$MY3jR;", "transactionStatus", "<init>", "(LFf/MY3jR;Lnet/one97/paytm/pluginupi/common/model/transaction/CWlPQz9u$MY3jR;)V", "component1", "()LFf/MY3jR;", "component2", "()Lnet/one97/paytm/pluginupi/common/model/transaction/CWlPQz9u$MY3jR;", "copy", "(LFf/MY3jR;Lnet/one97/paytm/pluginupi/common/model/transaction/CWlPQz9u$MY3jR;)LFf/AAnYcst;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LFf/MY3jR;", "getApiResponse", "Lnet/one97/paytm/pluginupi/common/model/transaction/CWlPQz9u$MY3jR;", "getTransactionStatus", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BFFTxnModel extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName(SFMiYa.ORDER_SUMMARY_IS_FROM_API)
    private final BFFApiResponse apiResponse;

    @SerializedName("appCheckStatusResponse")
    private final CWlPQz9u.MY3jR transactionStatus;

    public BFFTxnModel(BFFApiResponse bFFApiResponse, CWlPQz9u.MY3jR mY3jR) {
        this.apiResponse = bFFApiResponse;
        this.transactionStatus = mY3jR;
    }

    public static /* synthetic */ BFFTxnModel copy$default(BFFTxnModel bFFTxnModel, BFFApiResponse bFFApiResponse, CWlPQz9u.MY3jR mY3jR, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bFFApiResponse = bFFTxnModel.apiResponse;
        }
        if ((i10 & 2) != 0) {
            mY3jR = bFFTxnModel.transactionStatus;
        }
        return bFFTxnModel.copy(bFFApiResponse, mY3jR);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BFFApiResponse getApiResponse() {
        return this.apiResponse;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CWlPQz9u.MY3jR getTransactionStatus() {
        return this.transactionStatus;
    }

    public final BFFTxnModel copy(BFFApiResponse apiResponse, CWlPQz9u.MY3jR transactionStatus) {
        return new BFFTxnModel(apiResponse, transactionStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BFFTxnModel)) {
            return false;
        }
        BFFTxnModel bFFTxnModel = (BFFTxnModel) other;
        return Intrinsics.areEqual(this.apiResponse, bFFTxnModel.apiResponse) && Intrinsics.areEqual(this.transactionStatus, bFFTxnModel.transactionStatus);
    }

    public final BFFApiResponse getApiResponse() {
        return this.apiResponse;
    }

    public final CWlPQz9u.MY3jR getTransactionStatus() {
        return this.transactionStatus;
    }

    public int hashCode() {
        BFFApiResponse bFFApiResponse = this.apiResponse;
        int iHashCode = (bFFApiResponse == null ? 0 : bFFApiResponse.hashCode()) * 31;
        CWlPQz9u.MY3jR mY3jR = this.transactionStatus;
        return iHashCode + (mY3jR != null ? mY3jR.hashCode() : 0);
    }

    public String toString() {
        return "BFFTxnModel(apiResponse=" + this.apiResponse + ", transactionStatus=" + this.transactionStatus + ")";
    }
}
