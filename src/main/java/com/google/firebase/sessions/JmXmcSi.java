package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JmXmcSi {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final boolean zDWsfFRp;

    public JmXmcSi(String processName, int i10, int i11, boolean z10) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        this.eszJ2B0a = processName;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = z10;
    }

    public final int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JmXmcSi)) {
            return false;
        }
        JmXmcSi jmXmcSi = (JmXmcSi) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, jmXmcSi.eszJ2B0a) && this.aXYSYCVY == jmXmcSi.aXYSYCVY && this.eLbhX59K == jmXmcSi.eLbhX59K && this.zDWsfFRp == jmXmcSi.zDWsfFRp;
    }

    public final int eszJ2B0a() {
        return this.eLbhX59K;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31;
        boolean z10 = this.zDWsfFRp;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iHashCode + r10;
    }

    public String toString() {
        return "ProcessDetails(processName=" + this.eszJ2B0a + ", pid=" + this.aXYSYCVY + ", importance=" + this.eLbhX59K + ", isDefaultProcess=" + this.zDWsfFRp + ')';
    }

    public final boolean zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
