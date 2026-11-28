package p253i7;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 {
    public final int aXYSYCVY;
    public final boolean dUI84;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final Long ivfTYNl;
    public Long mTWLV;
    public final String oZ7qYn;
    public final Long osx7Pl0E;
    public int q1ORKN;
    public String qLLw0g;
    public Long rJCQt16;
    public final Long rjljd6i;
    public int uTIfLNK0;
    public long uYRSwDm;
    public Long yxejkub;
    public final Long zDWsfFRp;
    public String zPJpxWz;

    public RFQ3AA8(String initialExecutionState, int i10, int i11, Long l10, Long l11, Long l12, boolean z10, String workerClassName, Long l13) {
        Intrinsics.checkNotNullParameter(initialExecutionState, "initialExecutionState");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        this.eszJ2B0a = initialExecutionState;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = l10;
        this.ivfTYNl = l11;
        this.osx7Pl0E = l12;
        this.dUI84 = z10;
        this.oZ7qYn = workerClassName;
        this.rjljd6i = l13;
        this.zPJpxWz = "";
        this.qLLw0g = "";
    }

    public final int aXYSYCVY() {
        return this.uTIfLNK0;
    }

    public final void bsO5Vo(Long l10) {
        this.mTWLV = l10;
    }

    public final void c1pvtY(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zPJpxWz = str;
    }

    public final Long dUI84() {
        return this.osx7Pl0E;
    }

    public final void eImdmIyv(long j10) {
        this.uYRSwDm = j10;
    }

    public final int eLbhX59K() {
        return this.q1ORKN;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && this.aXYSYCVY == rfq3aa8.aXYSYCVY && this.eLbhX59K == rfq3aa8.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, rfq3aa8.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, rfq3aa8.osx7Pl0E) && this.dUI84 == rfq3aa8.dUI84 && Intrinsics.areEqual(this.oZ7qYn, rfq3aa8.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, rfq3aa8.rjljd6i);
    }

    public final Long eszJ2B0a() {
        return this.yxejkub;
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31;
        Long l10 = this.zDWsfFRp;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.ivfTYNl;
        int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.osx7Pl0E;
        int iHashCode4 = (((((iHashCode3 + (l12 == null ? 0 : l12.hashCode())) * 31) + Boolean.hashCode(this.dUI84)) * 31) + this.oZ7qYn.hashCode()) * 31;
        Long l13 = this.rjljd6i;
        return iHashCode4 + (l13 != null ? l13.hashCode() : 0);
    }

    public final Long ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final void jAM6dcNA(Long l10) {
        this.yxejkub = l10;
    }

    public final String mTWLV() {
        return this.oZ7qYn;
    }

    public final void n84TFkA9(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.qLLw0g = str;
    }

    public final Long oZ7qYn() {
        return this.mTWLV;
    }

    public final Long osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final void oyaOvpOs(int i10) {
        this.q1ORKN = i10;
    }

    public final Long q1ORKN() {
        return this.rJCQt16;
    }

    public final Long qLLw0g() {
        return this.rjljd6i;
    }

    public final boolean rJCQt16() {
        return this.dUI84;
    }

    public final int rjljd6i() {
        return this.aXYSYCVY;
    }

    public final void rtsRj(int i10) {
        this.uTIfLNK0 = i10;
    }

    public final void sMxPLer(Long l10) {
        this.rJCQt16 = l10;
    }

    public String toString() {
        return "TaskMetrics(initialExecutionState='" + this.eszJ2B0a + "', initialBatteryPercentage=" + this.aXYSYCVY + ", signalStrength=" + this.eLbhX59K + ", enqueuedJobTime=" + this.zDWsfFRp + ", executedJobTime=" + this.ivfTYNl + ", executionDelay=" + this.osx7Pl0E + ", isDeviceCharging=" + this.dUI84 + ", workerClassName='" + this.oZ7qYn + "', processExecutionState='" + this.zPJpxWz + "', endExecutionState='" + this.qLLw0g + "', endBatteryPercentage=" + this.q1ORKN + ", batteryConsumed=" + this.uTIfLNK0 + ", timeConsumed=" + this.uYRSwDm + ", avgCpuUsagePercent=" + this.yxejkub + ",initialMemoryUsage=" + this.rjljd6i + ", finalMemoryUsage=" + this.mTWLV + ", memoryUsageDiff=" + this.rJCQt16 + ")";
    }

    public final String uTIfLNK0() {
        return this.zPJpxWz;
    }

    public final int uYRSwDm() {
        return this.eLbhX59K;
    }

    public final long yxejkub() {
        return this.uYRSwDm;
    }

    public final String zDWsfFRp() {
        return this.qLLw0g;
    }

    public final String zPJpxWz() {
        return this.eszJ2B0a;
    }
}
