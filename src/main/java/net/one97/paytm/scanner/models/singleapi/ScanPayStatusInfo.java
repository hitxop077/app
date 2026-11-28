package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/ScanPayStatusInfo;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "userWalletReactivation", "", "<init>", "(Ljava/lang/Boolean;)V", "getUserWalletReactivation", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "copy", "(Ljava/lang/Boolean;)Lnet/one97/paytm/scanner/models/singleapi/ScanPayStatusInfo;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScanPayStatusInfo extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("userWalletReactivation")
    private final Boolean userWalletReactivation;

    public ScanPayStatusInfo() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ScanPayStatusInfo copy$default(ScanPayStatusInfo scanPayStatusInfo, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = scanPayStatusInfo.userWalletReactivation;
        }
        return scanPayStatusInfo.copy(bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getUserWalletReactivation() {
        return this.userWalletReactivation;
    }

    public final ScanPayStatusInfo copy(Boolean userWalletReactivation) {
        return new ScanPayStatusInfo(userWalletReactivation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ScanPayStatusInfo) && Intrinsics.areEqual(this.userWalletReactivation, ((ScanPayStatusInfo) other).userWalletReactivation);
    }

    public final Boolean getUserWalletReactivation() {
        return this.userWalletReactivation;
    }

    public int hashCode() {
        Boolean bool = this.userWalletReactivation;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        return "ScanPayStatusInfo(userWalletReactivation=" + this.userWalletReactivation + ")";
    }

    public /* synthetic */ ScanPayStatusInfo(Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Boolean.FALSE : bool);
    }

    public ScanPayStatusInfo(Boolean bool) {
        this.userWalletReactivation = bool;
    }
}
