package Hg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Hg.Jg4Z0Io9, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JD\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\fJ\u001a\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b\"\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0012¨\u0006%"}, d2 = {"LHg/Jg4Z0Io9;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "dataBasePendingTxnCount", "dataBaseTxnCount", "", "txnCountMatch", "invalidateStoredData", "invalidateVersion", "<init>", "(IIZZLjava/lang/Integer;)V", "component1", "()I", "component2", "component3", "()Z", "component4", "component5", "()Ljava/lang/Integer;", "copy", "(IIZZLjava/lang/Integer;)LHg/Jg4Z0Io9;", "", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "I", "getDataBasePendingTxnCount", "getDataBaseTxnCount", "Z", "getTxnCountMatch", "getInvalidateStoredData", "Ljava/lang/Integer;", "getInvalidateVersion", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReconApiModel extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("dataBasePendingTxnCount")
    private final int dataBasePendingTxnCount;

    @SerializedName("dataBaseTxnCount")
    private final int dataBaseTxnCount;

    @SerializedName("invalidateStoredData")
    private final boolean invalidateStoredData;

    @SerializedName("invalidateVersion")
    private final Integer invalidateVersion;

    @SerializedName("txnCountMatch")
    private final boolean txnCountMatch;

    public ReconApiModel() {
        this(0, 0, false, false, null, 31, null);
    }

    public static /* synthetic */ ReconApiModel copy$default(ReconApiModel reconApiModel, int i10, int i11, boolean z10, boolean z11, Integer num, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = reconApiModel.dataBasePendingTxnCount;
        }
        if ((i12 & 2) != 0) {
            i11 = reconApiModel.dataBaseTxnCount;
        }
        if ((i12 & 4) != 0) {
            z10 = reconApiModel.txnCountMatch;
        }
        if ((i12 & 8) != 0) {
            z11 = reconApiModel.invalidateStoredData;
        }
        if ((i12 & 16) != 0) {
            num = reconApiModel.invalidateVersion;
        }
        Integer num2 = num;
        boolean z12 = z10;
        return reconApiModel.copy(i10, i11, z12, z11, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDataBasePendingTxnCount() {
        return this.dataBasePendingTxnCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDataBaseTxnCount() {
        return this.dataBaseTxnCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getTxnCountMatch() {
        return this.txnCountMatch;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getInvalidateStoredData() {
        return this.invalidateStoredData;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getInvalidateVersion() {
        return this.invalidateVersion;
    }

    public final ReconApiModel copy(int dataBasePendingTxnCount, int dataBaseTxnCount, boolean txnCountMatch, boolean invalidateStoredData, Integer invalidateVersion) {
        return new ReconApiModel(dataBasePendingTxnCount, dataBaseTxnCount, txnCountMatch, invalidateStoredData, invalidateVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReconApiModel)) {
            return false;
        }
        ReconApiModel reconApiModel = (ReconApiModel) other;
        return this.dataBasePendingTxnCount == reconApiModel.dataBasePendingTxnCount && this.dataBaseTxnCount == reconApiModel.dataBaseTxnCount && this.txnCountMatch == reconApiModel.txnCountMatch && this.invalidateStoredData == reconApiModel.invalidateStoredData && Intrinsics.areEqual(this.invalidateVersion, reconApiModel.invalidateVersion);
    }

    public final int getDataBasePendingTxnCount() {
        return this.dataBasePendingTxnCount;
    }

    public final int getDataBaseTxnCount() {
        return this.dataBaseTxnCount;
    }

    public final boolean getInvalidateStoredData() {
        return this.invalidateStoredData;
    }

    public final Integer getInvalidateVersion() {
        return this.invalidateVersion;
    }

    public final boolean getTxnCountMatch() {
        return this.txnCountMatch;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.dataBasePendingTxnCount) * 31) + Integer.hashCode(this.dataBaseTxnCount)) * 31) + Boolean.hashCode(this.txnCountMatch)) * 31) + Boolean.hashCode(this.invalidateStoredData)) * 31;
        Integer num = this.invalidateVersion;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "ReconApiModel(dataBasePendingTxnCount=" + this.dataBasePendingTxnCount + ", dataBaseTxnCount=" + this.dataBaseTxnCount + ", txnCountMatch=" + this.txnCountMatch + ", invalidateStoredData=" + this.invalidateStoredData + ", invalidateVersion=" + this.invalidateVersion + ")";
    }

    public /* synthetic */ ReconApiModel(int i10, int i11, boolean z10, boolean z11, Integer num, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? true : z10, (i12 & 8) != 0 ? false : z11, (i12 & 16) != 0 ? null : num);
    }

    public ReconApiModel(int i10, int i11, boolean z10, boolean z11, Integer num) {
        this.dataBasePendingTxnCount = i10;
        this.dataBaseTxnCount = i11;
        this.txnCountMatch = z10;
        this.invalidateStoredData = z11;
        this.invalidateVersion = num;
    }
}
