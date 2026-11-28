package com.paytm.network;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/paytm/network/E2EWire;", "", "kid", "", "ek", "iv", "ct", "at", "sessionId", "", "debugAesKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getKid", "()Ljava/lang/String;", "getEk", "getIv", "getCt", "getAt", "getSessionId", "()J", "getDebugAesKey", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class E2EWire {
    private final String at;
    private final String ct;
    private final String debugAesKey;
    private final String ek;
    private final String iv;
    private final String kid;
    private final long sessionId;

    public E2EWire(String kid, String ek2, String iv, String ct2, String at2, long j10, String str) {
        Intrinsics.checkNotNullParameter(kid, "kid");
        Intrinsics.checkNotNullParameter(ek2, "ek");
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(ct2, "ct");
        Intrinsics.checkNotNullParameter(at2, "at");
        this.kid = kid;
        this.ek = ek2;
        this.iv = iv;
        this.ct = ct2;
        this.at = at2;
        this.sessionId = j10;
        this.debugAesKey = str;
    }

    public static /* synthetic */ E2EWire copy$default(E2EWire e2EWire, String str, String str2, String str3, String str4, String str5, long j10, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = e2EWire.kid;
        }
        if ((i10 & 2) != 0) {
            str2 = e2EWire.ek;
        }
        if ((i10 & 4) != 0) {
            str3 = e2EWire.iv;
        }
        if ((i10 & 8) != 0) {
            str4 = e2EWire.ct;
        }
        if ((i10 & 16) != 0) {
            str5 = e2EWire.at;
        }
        if ((i10 & 32) != 0) {
            j10 = e2EWire.sessionId;
        }
        if ((i10 & 64) != 0) {
            str6 = e2EWire.debugAesKey;
        }
        String str7 = str6;
        long j11 = j10;
        String str8 = str5;
        String str9 = str3;
        return e2EWire.copy(str, str2, str9, str4, str8, j11, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKid() {
        return this.kid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEk() {
        return this.ek;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIv() {
        return this.iv;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCt() {
        return this.ct;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAt() {
        return this.at;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDebugAesKey() {
        return this.debugAesKey;
    }

    public final E2EWire copy(String kid, String ek2, String iv, String ct2, String at2, long sessionId, String debugAesKey) {
        Intrinsics.checkNotNullParameter(kid, "kid");
        Intrinsics.checkNotNullParameter(ek2, "ek");
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(ct2, "ct");
        Intrinsics.checkNotNullParameter(at2, "at");
        return new E2EWire(kid, ek2, iv, ct2, at2, sessionId, debugAesKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof E2EWire)) {
            return false;
        }
        E2EWire e2EWire = (E2EWire) other;
        return Intrinsics.areEqual(this.kid, e2EWire.kid) && Intrinsics.areEqual(this.ek, e2EWire.ek) && Intrinsics.areEqual(this.iv, e2EWire.iv) && Intrinsics.areEqual(this.ct, e2EWire.ct) && Intrinsics.areEqual(this.at, e2EWire.at) && this.sessionId == e2EWire.sessionId && Intrinsics.areEqual(this.debugAesKey, e2EWire.debugAesKey);
    }

    public final String getAt() {
        return this.at;
    }

    public final String getCt() {
        return this.ct;
    }

    public final String getDebugAesKey() {
        return this.debugAesKey;
    }

    public final String getEk() {
        return this.ek;
    }

    public final String getIv() {
        return this.iv;
    }

    public final String getKid() {
        return this.kid;
    }

    public final long getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        int iHashCode = (Long.hashCode(this.sessionId) + ((this.at.hashCode() + ((this.ct.hashCode() + ((this.iv.hashCode() + ((this.ek.hashCode() + (this.kid.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.debugAesKey;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "E2EWire(kid=" + this.kid + ", ek=" + this.ek + ", iv=" + this.iv + ", ct=" + this.ct + ", at=" + this.at + ", sessionId=" + this.sessionId + ", debugAesKey=" + this.debugAesKey + ")";
    }

    public /* synthetic */ E2EWire(String str, String str2, String str3, String str4, String str5, long j10, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, j10, (i10 & 64) != 0 ? null : str6);
    }
}
