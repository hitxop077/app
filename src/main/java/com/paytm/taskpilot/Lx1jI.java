package com.paytm.taskpilot;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Lx1jI {
    public final String aXYSYCVY;
    public long eLbhX59K;
    public final String eszJ2B0a;
    public final Long ivfTYNl;
    public final Long osx7Pl0E;
    public final Long zDWsfFRp;

    public Lx1jI(String jobUniqueName, String verticalName, long j10, Long l10, Long l11, Long l12) {
        Intrinsics.checkNotNullParameter(jobUniqueName, "jobUniqueName");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        this.eszJ2B0a = jobUniqueName;
        this.aXYSYCVY = verticalName;
        this.eLbhX59K = j10;
        this.zDWsfFRp = l10;
        this.ivfTYNl = l11;
        this.osx7Pl0E = l12;
    }

    public final long aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final Long eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lx1jI.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lx1jI.aXYSYCVY) && this.eLbhX59K == lx1jI.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, lx1jI.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lx1jI.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, lx1jI.osx7Pl0E);
    }

    public final Long eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Long.hashCode(this.eLbhX59K)) * 31;
        Long l10 = this.zDWsfFRp;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.ivfTYNl;
        int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.osx7Pl0E;
        return iHashCode3 + (l12 != null ? l12.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final String osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "TaskSpec(jobUniqueName='" + this.eszJ2B0a + "', verticalName='" + this.aXYSYCVY + "', executionLimit=" + this.eLbhX59K + ", jobEnqueueTime=" + this.zDWsfFRp + ", jobExecutionTime=" + this.ivfTYNl + ", executionDelay=" + this.osx7Pl0E + ")";
    }

    public final Long zDWsfFRp() {
        return this.ivfTYNl;
    }
}
