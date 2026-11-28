package com.paytm.android.chat.usecase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VVpVRy {
    public final long aXYSYCVY;
    public final long eLbhX59K;
    public final boolean eszJ2B0a;

    public VVpVRy(boolean z10, long j10, long j11) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = j10;
        this.eLbhX59K = j11;
    }

    public final long aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VVpVRy)) {
            return false;
        }
        VVpVRy vVpVRy = (VVpVRy) obj;
        return this.eszJ2B0a == vVpVRy.eszJ2B0a && this.aXYSYCVY == vVpVRy.aXYSYCVY && this.eLbhX59K == vVpVRy.eLbhX59K;
    }

    public final long eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.eszJ2B0a) * 31) + Long.hashCode(this.aXYSYCVY)) * 31) + Long.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "ReminderState(showTooltip=" + this.eszJ2B0a + ", showAfterMillis=" + this.aXYSYCVY + ", autoDismissMills=" + this.eLbhX59K + ")";
    }
}
