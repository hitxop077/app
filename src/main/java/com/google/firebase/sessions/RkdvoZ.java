package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RkdvoZ {
    public final String aXYSYCVY;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final long zDWsfFRp;

    public RkdvoZ(String sessionId, String firstSessionId, int i10, long j10) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        this.eszJ2B0a = sessionId;
        this.aXYSYCVY = firstSessionId;
        this.eLbhX59K = i10;
        this.zDWsfFRp = j10;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final int eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RkdvoZ)) {
            return false;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rkdvoZ.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rkdvoZ.aXYSYCVY) && this.eLbhX59K == rkdvoZ.eLbhX59K && this.zDWsfFRp == rkdvoZ.zDWsfFRp;
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + Long.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "SessionDetails(sessionId=" + this.eszJ2B0a + ", firstSessionId=" + this.aXYSYCVY + ", sessionIndex=" + this.eLbhX59K + ", sessionStartTimestampUs=" + this.zDWsfFRp + ')';
    }

    public final long zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
