package net.one97.paytm.moneytransfer.eas_revamp.autoclick;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class VVpVRy {
    public final U080F aXYSYCVY;
    public final int eLbhX59K;
    public final boolean eszJ2B0a;

    public VVpVRy(boolean z10, U080F u080f, int i10) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = u080f;
        this.eLbhX59K = i10;
    }

    public final boolean aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final int eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VVpVRy)) {
            return false;
        }
        VVpVRy vVpVRy = (VVpVRy) obj;
        return this.eszJ2B0a == vVpVRy.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, vVpVRy.aXYSYCVY) && this.eLbhX59K == vVpVRy.eLbhX59K;
    }

    public final String eszJ2B0a() {
        String strEszJ2B0a;
        U080F u080f = this.aXYSYCVY;
        return (u080f == null || (strEszJ2B0a = u080f.eszJ2B0a()) == null) ? "eligible" : strEszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
        U080F u080f = this.aXYSYCVY;
        return ((iHashCode + (u080f == null ? 0 : u080f.hashCode())) * 31) + Integer.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "AutoClickEligibilityResult(eligible=" + this.eszJ2B0a + ", reason=" + this.aXYSYCVY + ", enabledInstrumentCount=" + this.eLbhX59K + ")";
    }
}
