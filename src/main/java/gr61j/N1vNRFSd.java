package gr61j;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends LNd998w {
    public long dUI84;
    public long osx7Pl0E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(long j10, long j11, long j12, long j13, long j14, boolean z10, List states) {
        super(j10, j11, j12, z10, states);
        Intrinsics.checkNotNullParameter(states, "states");
        this.osx7Pl0E = j13;
        this.dUI84 = j14;
    }

    @Override // gr61j.LNd998w, gr61j.RFQ3AA8
    public boolean equals(Object obj) {
        if (!(obj instanceof N1vNRFSd) || !super.equals(obj)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return this.osx7Pl0E == n1vNRFSd.osx7Pl0E && this.dUI84 == n1vNRFSd.dUI84;
    }

    @Override // gr61j.LNd998w, gr61j.RFQ3AA8
    public RFQ3AA8 eszJ2B0a() {
        return new N1vNRFSd(eLbhX59K(), aXYSYCVY(), dUI84(), this.osx7Pl0E, this.dUI84, ivfTYNl(), new ArrayList(zDWsfFRp()));
    }

    @Override // gr61j.LNd998w, gr61j.RFQ3AA8
    public int hashCode() {
        return (super.hashCode() * 31) + (Long.hashCode(this.osx7Pl0E) * 31) + Long.hashCode(this.dUI84);
    }

    public final void rjljd6i(long j10, long j11, long j12, long j13, long j14, boolean z10) {
        super.oZ7qYn(j10, j11, j12, z10);
        this.osx7Pl0E = j13;
        this.dUI84 = j14;
    }

    @Override // gr61j.LNd998w, gr61j.RFQ3AA8
    public String toString() {
        return "FrameData(frameStartNanos=" + eLbhX59K() + ", frameDurationUiNanos=" + aXYSYCVY() + ", frameDurationCpuNanos=" + dUI84() + ", frameDurationTotalNanos=" + this.osx7Pl0E + ", frameOverrunNanos=" + this.dUI84 + ", isJank=" + ivfTYNl() + ", states=" + zDWsfFRp() + ')';
    }
}
