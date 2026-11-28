package com.aa.fifetch;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/aa/fifetch/FI;", "", "KeyMaterial", "Lcom/aa/fifetch/KeyMaterial;", "data", "", "Lcom/aa/fifetch/Data;", "fipID", "", "(Lcom/aa/fifetch/KeyMaterial;Ljava/util/List;Ljava/lang/String;)V", "getKeyMaterial", "()Lcom/aa/fifetch/KeyMaterial;", "getData", "()Ljava/util/List;", "getFipID", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class FI {
    private final KeyMaterial KeyMaterial;
    private final List<Data> data;
    private final String fipID;

    public FI(KeyMaterial KeyMaterial, List<Data> list, String fipID) {
        Intrinsics.checkNotNullParameter(KeyMaterial, "KeyMaterial");
        Intrinsics.checkNotNullParameter(fipID, "fipID");
        this.KeyMaterial = KeyMaterial;
        this.data = list;
        this.fipID = fipID;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FI copy$default(FI fi2, KeyMaterial keyMaterial, List list, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            keyMaterial = fi2.KeyMaterial;
        }
        if ((i10 & 2) != 0) {
            list = fi2.data;
        }
        if ((i10 & 4) != 0) {
            str = fi2.fipID;
        }
        return fi2.copy(keyMaterial, list, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final KeyMaterial getKeyMaterial() {
        return this.KeyMaterial;
    }

    public final List<Data> component2() {
        return this.data;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFipID() {
        return this.fipID;
    }

    public final FI copy(KeyMaterial KeyMaterial, List<Data> data, String fipID) {
        Intrinsics.checkNotNullParameter(KeyMaterial, "KeyMaterial");
        Intrinsics.checkNotNullParameter(fipID, "fipID");
        return new FI(KeyMaterial, data, fipID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FI)) {
            return false;
        }
        FI fi2 = (FI) other;
        return Intrinsics.areEqual(this.KeyMaterial, fi2.KeyMaterial) && Intrinsics.areEqual(this.data, fi2.data) && Intrinsics.areEqual(this.fipID, fi2.fipID);
    }

    public final List<Data> getData() {
        return this.data;
    }

    public final String getFipID() {
        return this.fipID;
    }

    public final KeyMaterial getKeyMaterial() {
        return this.KeyMaterial;
    }

    public int hashCode() {
        int iHashCode = this.KeyMaterial.hashCode() * 31;
        List<Data> list = this.data;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.fipID.hashCode();
    }

    public String toString() {
        return "FI(KeyMaterial=" + this.KeyMaterial + ", data=" + this.data + ", fipID=" + this.fipID + ')';
    }
}
