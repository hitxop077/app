package net.one97.paytm.common.entity.upgradeKyc;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/common/entity/upgradeKyc/Address;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "permanentAddress", "Lnet/one97/paytm/common/entity/upgradeKyc/PermanentAddress;", "coresspondenceAddress", "Lnet/one97/paytm/common/entity/upgradeKyc/CorrespondenceAddress;", "<init>", "(Lnet/one97/paytm/common/entity/upgradeKyc/PermanentAddress;Lnet/one97/paytm/common/entity/upgradeKyc/CorrespondenceAddress;)V", "getPermanentAddress", "()Lnet/one97/paytm/common/entity/upgradeKyc/PermanentAddress;", "setPermanentAddress", "(Lnet/one97/paytm/common/entity/upgradeKyc/PermanentAddress;)V", "getCoresspondenceAddress", "()Lnet/one97/paytm/common/entity/upgradeKyc/CorrespondenceAddress;", "setCoresspondenceAddress", "(Lnet/one97/paytm/common/entity/upgradeKyc/CorrespondenceAddress;)V", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Address implements IJRDataModel {

    @SerializedName("correspondenceAddress")
    private CorrespondenceAddress coresspondenceAddress;

    @SerializedName("permanentAddress")
    private PermanentAddress permanentAddress;

    public Address(PermanentAddress permanentAddress, CorrespondenceAddress coresspondenceAddress) {
        Intrinsics.checkNotNullParameter(coresspondenceAddress, "coresspondenceAddress");
        this.permanentAddress = permanentAddress;
        this.coresspondenceAddress = coresspondenceAddress;
    }

    public static /* synthetic */ Address copy$default(Address address, PermanentAddress permanentAddress, CorrespondenceAddress correspondenceAddress, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            permanentAddress = address.permanentAddress;
        }
        if ((i10 & 2) != 0) {
            correspondenceAddress = address.coresspondenceAddress;
        }
        return address.copy(permanentAddress, correspondenceAddress);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PermanentAddress getPermanentAddress() {
        return this.permanentAddress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CorrespondenceAddress getCoresspondenceAddress() {
        return this.coresspondenceAddress;
    }

    public final Address copy(PermanentAddress permanentAddress, CorrespondenceAddress coresspondenceAddress) {
        Intrinsics.checkNotNullParameter(coresspondenceAddress, "coresspondenceAddress");
        return new Address(permanentAddress, coresspondenceAddress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Address)) {
            return false;
        }
        Address address = (Address) other;
        return Intrinsics.areEqual(this.permanentAddress, address.permanentAddress) && Intrinsics.areEqual(this.coresspondenceAddress, address.coresspondenceAddress);
    }

    public final CorrespondenceAddress getCoresspondenceAddress() {
        return this.coresspondenceAddress;
    }

    public final PermanentAddress getPermanentAddress() {
        return this.permanentAddress;
    }

    public int hashCode() {
        PermanentAddress permanentAddress = this.permanentAddress;
        return ((permanentAddress == null ? 0 : permanentAddress.hashCode()) * 31) + this.coresspondenceAddress.hashCode();
    }

    public final void setCoresspondenceAddress(CorrespondenceAddress correspondenceAddress) {
        Intrinsics.checkNotNullParameter(correspondenceAddress, "<set-?>");
        this.coresspondenceAddress = correspondenceAddress;
    }

    public final void setPermanentAddress(PermanentAddress permanentAddress) {
        this.permanentAddress = permanentAddress;
    }

    public String toString() {
        return "Address(permanentAddress=" + this.permanentAddress + ", coresspondenceAddress=" + this.coresspondenceAddress + ")";
    }

    public /* synthetic */ Address(PermanentAddress permanentAddress, CorrespondenceAddress correspondenceAddress, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : permanentAddress, correspondenceAddress);
    }
}
