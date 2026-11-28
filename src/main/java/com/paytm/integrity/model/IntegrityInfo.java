package com.paytm.integrity.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/paytm/integrity/model/IntegrityInfo;", "", "integrityCode", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getIntegrityCode", "()Ljava/lang/String;", "setIntegrityCode", "(Ljava/lang/String;)V", "getMessage", "setMessage", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IntegrityInfo {

    @SerializedName("integrityCode")
    private String integrityCode;

    @SerializedName("message")
    private String message;

    public IntegrityInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ IntegrityInfo copy$default(IntegrityInfo integrityInfo, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = integrityInfo.integrityCode;
        }
        if ((i10 & 2) != 0) {
            str2 = integrityInfo.message;
        }
        return integrityInfo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIntegrityCode() {
        return this.integrityCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final IntegrityInfo copy(String integrityCode, String message) {
        return new IntegrityInfo(integrityCode, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IntegrityInfo)) {
            return false;
        }
        IntegrityInfo integrityInfo = (IntegrityInfo) other;
        return Intrinsics.areEqual(this.integrityCode, integrityInfo.integrityCode) && Intrinsics.areEqual(this.message, integrityInfo.message);
    }

    public final String getIntegrityCode() {
        return this.integrityCode;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        String str = this.integrityCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setIntegrityCode(String str) {
        this.integrityCode = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public String toString() {
        return "IntegrityInfo(integrityCode=" + this.integrityCode + ", message=" + this.message + ")";
    }

    public IntegrityInfo(String str, String str2) {
        this.integrityCode = str;
        this.message = str2;
    }

    public /* synthetic */ IntegrityInfo(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }
}
