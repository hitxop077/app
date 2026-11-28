package com.aa.beans;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J-\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/aa/beans/FinancialInformation;", "", "data", "", "Lcom/aa/beans/FetchData;", "fipID", "", "KeyMaterial", "Lcom/aa/beans/KeyMaterial;", "(Ljava/util/List;Ljava/lang/String;Lcom/aa/beans/KeyMaterial;)V", "getKeyMaterial", "()Lcom/aa/beans/KeyMaterial;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "getFipID", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class FinancialInformation {
    private final KeyMaterial KeyMaterial;
    private List<FetchData> data;
    private final String fipID;

    public FinancialInformation(List<FetchData> data, String fipID, KeyMaterial KeyMaterial) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(fipID, "fipID");
        Intrinsics.checkNotNullParameter(KeyMaterial, "KeyMaterial");
        this.data = data;
        this.fipID = fipID;
        this.KeyMaterial = KeyMaterial;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FinancialInformation copy$default(FinancialInformation financialInformation, List list, String str, KeyMaterial keyMaterial, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = financialInformation.data;
        }
        if ((i10 & 2) != 0) {
            str = financialInformation.fipID;
        }
        if ((i10 & 4) != 0) {
            keyMaterial = financialInformation.KeyMaterial;
        }
        return financialInformation.copy(list, str, keyMaterial);
    }

    public final List<FetchData> component1() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFipID() {
        return this.fipID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final KeyMaterial getKeyMaterial() {
        return this.KeyMaterial;
    }

    public final FinancialInformation copy(List<FetchData> data, String fipID, KeyMaterial KeyMaterial) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(fipID, "fipID");
        Intrinsics.checkNotNullParameter(KeyMaterial, "KeyMaterial");
        return new FinancialInformation(data, fipID, KeyMaterial);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinancialInformation)) {
            return false;
        }
        FinancialInformation financialInformation = (FinancialInformation) other;
        return Intrinsics.areEqual(this.data, financialInformation.data) && Intrinsics.areEqual(this.fipID, financialInformation.fipID) && Intrinsics.areEqual(this.KeyMaterial, financialInformation.KeyMaterial);
    }

    public final List<FetchData> getData() {
        return this.data;
    }

    public final String getFipID() {
        return this.fipID;
    }

    public final KeyMaterial getKeyMaterial() {
        return this.KeyMaterial;
    }

    public int hashCode() {
        return (((this.data.hashCode() * 31) + this.fipID.hashCode()) * 31) + this.KeyMaterial.hashCode();
    }

    public final void setData(List<FetchData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.data = list;
    }

    public String toString() {
        return "FinancialInformation(data=" + this.data + ", fipID=" + this.fipID + ", KeyMaterial=" + this.KeyMaterial + ')';
    }
}
