package gr61j;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 {
    public long aXYSYCVY;
    public long eLbhX59K;
    public final List eszJ2B0a;
    public boolean zDWsfFRp;

    public RFQ3AA8(long j10, long j11, boolean z10, List states) {
        Intrinsics.checkNotNullParameter(states, "states");
        this.eszJ2B0a = states;
        this.aXYSYCVY = j10;
        this.eLbhX59K = j11;
        this.zDWsfFRp = z10;
    }

    public final long aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final long eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.metrics.performance.FrameData");
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return this.aXYSYCVY == rfq3aa8.aXYSYCVY && this.eLbhX59K == rfq3aa8.eLbhX59K && this.zDWsfFRp == rfq3aa8.zDWsfFRp && Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a);
    }

    public RFQ3AA8 eszJ2B0a() {
        return new RFQ3AA8(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, new ArrayList(this.eszJ2B0a));
    }

    public int hashCode() {
        return (((((Long.hashCode(this.aXYSYCVY) * 31) + Long.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + this.eszJ2B0a.hashCode();
    }

    public final boolean ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final void osx7Pl0E(long j10, long j11, boolean z10) {
        this.aXYSYCVY = j10;
        this.eLbhX59K = j11;
        this.zDWsfFRp = z10;
    }

    public String toString() {
        return "FrameData(frameStartNanos=" + this.aXYSYCVY + ", frameDurationUiNanos=" + this.eLbhX59K + ", isJank=" + this.zDWsfFRp + ", states=" + this.eszJ2B0a + ')';
    }

    public final List zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
