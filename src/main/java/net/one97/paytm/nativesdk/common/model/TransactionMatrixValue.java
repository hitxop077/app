package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/TransactionMatrixValue;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "limits", "Lnet/one97/paytm/nativesdk/common/model/Limits;", "extendedInfo", "Lnet/one97/paytm/nativesdk/common/model/ExtendedInfo;", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/Limits;Lnet/one97/paytm/nativesdk/common/model/ExtendedInfo;)V", "getLimits", "()Lnet/one97/paytm/nativesdk/common/model/Limits;", "getExtendedInfo", "()Lnet/one97/paytm/nativesdk/common/model/ExtendedInfo;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TransactionMatrixValue extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("extendedInfo")
    private final ExtendedInfo extendedInfo;

    @SerializedName("limits")
    private final Limits limits;

    public TransactionMatrixValue() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TransactionMatrixValue copy$default(TransactionMatrixValue transactionMatrixValue, Limits limits, ExtendedInfo extendedInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            limits = transactionMatrixValue.limits;
        }
        if ((i10 & 2) != 0) {
            extendedInfo = transactionMatrixValue.extendedInfo;
        }
        return transactionMatrixValue.copy(limits, extendedInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Limits getLimits() {
        return this.limits;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ExtendedInfo getExtendedInfo() {
        return this.extendedInfo;
    }

    public final TransactionMatrixValue copy(Limits limits, ExtendedInfo extendedInfo) {
        return new TransactionMatrixValue(limits, extendedInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionMatrixValue)) {
            return false;
        }
        TransactionMatrixValue transactionMatrixValue = (TransactionMatrixValue) other;
        return Intrinsics.areEqual(this.limits, transactionMatrixValue.limits) && Intrinsics.areEqual(this.extendedInfo, transactionMatrixValue.extendedInfo);
    }

    public final ExtendedInfo getExtendedInfo() {
        return this.extendedInfo;
    }

    public final Limits getLimits() {
        return this.limits;
    }

    public int hashCode() {
        Limits limits = this.limits;
        int iHashCode = (limits == null ? 0 : limits.hashCode()) * 31;
        ExtendedInfo extendedInfo = this.extendedInfo;
        return iHashCode + (extendedInfo != null ? extendedInfo.hashCode() : 0);
    }

    public String toString() {
        return "TransactionMatrixValue(limits=" + this.limits + ", extendedInfo=" + this.extendedInfo + ")";
    }

    public /* synthetic */ TransactionMatrixValue(Limits limits, ExtendedInfo extendedInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : limits, (i10 & 2) != 0 ? null : extendedInfo);
    }

    public TransactionMatrixValue(Limits limits, ExtendedInfo extendedInfo) {
        this.limits = limits;
        this.extendedInfo = extendedInfo;
    }
}
