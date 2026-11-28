package gr61j;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LNd998w extends RFQ3AA8 {
    public long ivfTYNl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(long j10, long j11, long j12, boolean z10, List states) {
        super(j10, j11, z10, states);
        Intrinsics.checkNotNullParameter(states, "states");
        this.ivfTYNl = j12;
    }

    public final long dUI84() {
        return this.ivfTYNl;
    }

    @Override // gr61j.RFQ3AA8
    public boolean equals(Object obj) {
        return (obj instanceof LNd998w) && super.equals(obj) && this.ivfTYNl == ((LNd998w) obj).ivfTYNl;
    }

    @Override // gr61j.RFQ3AA8
    public RFQ3AA8 eszJ2B0a() {
        return new LNd998w(eLbhX59K(), aXYSYCVY(), this.ivfTYNl, ivfTYNl(), new ArrayList(zDWsfFRp()));
    }

    @Override // gr61j.RFQ3AA8
    public int hashCode() {
        return (super.hashCode() * 31) + Long.hashCode(this.ivfTYNl);
    }

    public final void oZ7qYn(long j10, long j11, long j12, boolean z10) {
        super.osx7Pl0E(j10, j11, z10);
        this.ivfTYNl = j12;
    }

    @Override // gr61j.RFQ3AA8
    public String toString() {
        return "FrameData(frameStartNanos=" + eLbhX59K() + ", frameDurationUiNanos=" + aXYSYCVY() + ", frameDurationCpuNanos=" + this.ivfTYNl + ", isJank=" + ivfTYNl() + ", states=" + zDWsfFRp() + ')';
    }
}
