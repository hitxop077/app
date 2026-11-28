package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class ZKBAd {
    public final String aXYSYCVY;
    public final String dUI84;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final N1vNRFSd ivfTYNl;
    public final String osx7Pl0E;
    public final long zDWsfFRp;

    public ZKBAd(String sessionId, String firstSessionId, int i10, long j10, N1vNRFSd dataCollectionStatus, String firebaseInstallationId, String firebaseAuthenticationToken) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        Intrinsics.checkNotNullParameter(dataCollectionStatus, "dataCollectionStatus");
        Intrinsics.checkNotNullParameter(firebaseInstallationId, "firebaseInstallationId");
        Intrinsics.checkNotNullParameter(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        this.eszJ2B0a = sessionId;
        this.aXYSYCVY = firstSessionId;
        this.eLbhX59K = i10;
        this.zDWsfFRp = j10;
        this.ivfTYNl = dataCollectionStatus;
        this.osx7Pl0E = firebaseInstallationId;
        this.dUI84 = firebaseAuthenticationToken;
    }

    public final long aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final int dUI84() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.dUI84;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZKBAd)) {
            return false;
        }
        ZKBAd zKBAd = (ZKBAd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, zKBAd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, zKBAd.aXYSYCVY) && this.eLbhX59K == zKBAd.eLbhX59K && this.zDWsfFRp == zKBAd.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, zKBAd.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, zKBAd.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, zKBAd.dUI84);
    }

    public final N1vNRFSd eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        return (((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + Long.hashCode(this.zDWsfFRp)) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode();
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final String osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final String zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "SessionInfo(sessionId=" + this.eszJ2B0a + ", firstSessionId=" + this.aXYSYCVY + ", sessionIndex=" + this.eLbhX59K + ", eventTimestampUs=" + this.zDWsfFRp + ", dataCollectionStatus=" + this.ivfTYNl + ", firebaseInstallationId=" + this.osx7Pl0E + LwAUqfUpxBRxY.VoVoR + this.dUI84 + ')';
    }
}
