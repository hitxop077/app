package com.aa.beans;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/aa/beans/FetchData;", "", "encryptedFI", "", "linkRefNumber", "maskedAccNumber", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEncryptedFI", "()Ljava/lang/String;", "setEncryptedFI", "(Ljava/lang/String;)V", "getLinkRefNumber", "getMaskedAccNumber", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class FetchData {
    private String encryptedFI;
    private final String linkRefNumber;
    private final String maskedAccNumber;

    public FetchData(String encryptedFI, String linkRefNumber, String maskedAccNumber) {
        Intrinsics.checkNotNullParameter(encryptedFI, "encryptedFI");
        Intrinsics.checkNotNullParameter(linkRefNumber, "linkRefNumber");
        Intrinsics.checkNotNullParameter(maskedAccNumber, "maskedAccNumber");
        this.encryptedFI = encryptedFI;
        this.linkRefNumber = linkRefNumber;
        this.maskedAccNumber = maskedAccNumber;
    }

    public static /* synthetic */ FetchData copy$default(FetchData fetchData, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = fetchData.encryptedFI;
        }
        if ((i10 & 2) != 0) {
            str2 = fetchData.linkRefNumber;
        }
        if ((i10 & 4) != 0) {
            str3 = fetchData.maskedAccNumber;
        }
        return fetchData.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEncryptedFI() {
        return this.encryptedFI;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLinkRefNumber() {
        return this.linkRefNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMaskedAccNumber() {
        return this.maskedAccNumber;
    }

    public final FetchData copy(String encryptedFI, String linkRefNumber, String maskedAccNumber) {
        Intrinsics.checkNotNullParameter(encryptedFI, "encryptedFI");
        Intrinsics.checkNotNullParameter(linkRefNumber, "linkRefNumber");
        Intrinsics.checkNotNullParameter(maskedAccNumber, "maskedAccNumber");
        return new FetchData(encryptedFI, linkRefNumber, maskedAccNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchData)) {
            return false;
        }
        FetchData fetchData = (FetchData) other;
        return Intrinsics.areEqual(this.encryptedFI, fetchData.encryptedFI) && Intrinsics.areEqual(this.linkRefNumber, fetchData.linkRefNumber) && Intrinsics.areEqual(this.maskedAccNumber, fetchData.maskedAccNumber);
    }

    public final String getEncryptedFI() {
        return this.encryptedFI;
    }

    public final String getLinkRefNumber() {
        return this.linkRefNumber;
    }

    public final String getMaskedAccNumber() {
        return this.maskedAccNumber;
    }

    public int hashCode() {
        return (((this.encryptedFI.hashCode() * 31) + this.linkRefNumber.hashCode()) * 31) + this.maskedAccNumber.hashCode();
    }

    public final void setEncryptedFI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.encryptedFI = str;
    }

    public String toString() {
        return "FetchData(encryptedFI=" + this.encryptedFI + ", linkRefNumber=" + this.linkRefNumber + ", maskedAccNumber=" + this.maskedAccNumber + ')';
    }
}
