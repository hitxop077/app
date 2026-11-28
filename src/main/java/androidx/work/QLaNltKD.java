package androidx.work;

import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class QLaNltKD {
    public static final MY3jR uTIfLNK0 = new MY3jR(null);
    public final RFQ3AA8 aXYSYCVY;
    public final int dUI84;
    public final Set eLbhX59K;
    public final UUID eszJ2B0a;
    public final XbU7b ivfTYNl;
    public final N1vNRFSd oZ7qYn;
    public final int osx7Pl0E;
    public final int q1ORKN;
    public final long qLLw0g;
    public final long rjljd6i;
    public final XbU7b zDWsfFRp;
    public final AAnYcst zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class AAnYcst {
        public final long aXYSYCVY;
        public final long eszJ2B0a;

        public AAnYcst(long j10, long j11) {
            this.eszJ2B0a = j10;
            this.aXYSYCVY = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && Intrinsics.areEqual(AAnYcst.class, obj.getClass())) {
                AAnYcst aAnYcst = (AAnYcst) obj;
                if (aAnYcst.eszJ2B0a == this.eszJ2B0a && aAnYcst.aXYSYCVY == this.aXYSYCVY) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (Long.hashCode(this.eszJ2B0a) * 31) + Long.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "PeriodicityInfo{repeatIntervalMillis=" + this.eszJ2B0a + ", flexIntervalMillis=" + this.aXYSYCVY + '}';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public enum RFQ3AA8 {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;

        public final boolean isFinished() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    public QLaNltKD(UUID id2, RFQ3AA8 state, Set tags, XbU7b outputData, XbU7b progress, int i10, int i11, N1vNRFSd constraints, long j10, AAnYcst aAnYcst, long j11, int i12) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(outputData, "outputData");
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        this.eszJ2B0a = id2;
        this.aXYSYCVY = state;
        this.eLbhX59K = tags;
        this.zDWsfFRp = outputData;
        this.ivfTYNl = progress;
        this.osx7Pl0E = i10;
        this.dUI84 = i11;
        this.oZ7qYn = constraints;
        this.rjljd6i = j10;
        this.zPJpxWz = aAnYcst;
        this.qLLw0g = j11;
        this.q1ORKN = i12;
    }

    public final XbU7b aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final RFQ3AA8 eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(QLaNltKD.class, obj.getClass())) {
            return false;
        }
        QLaNltKD qLaNltKD = (QLaNltKD) obj;
        if (this.osx7Pl0E == qLaNltKD.osx7Pl0E && this.dUI84 == qLaNltKD.dUI84 && Intrinsics.areEqual(this.eszJ2B0a, qLaNltKD.eszJ2B0a) && this.aXYSYCVY == qLaNltKD.aXYSYCVY && Intrinsics.areEqual(this.zDWsfFRp, qLaNltKD.zDWsfFRp) && Intrinsics.areEqual(this.oZ7qYn, qLaNltKD.oZ7qYn) && this.rjljd6i == qLaNltKD.rjljd6i && Intrinsics.areEqual(this.zPJpxWz, qLaNltKD.zPJpxWz) && this.qLLw0g == qLaNltKD.qLLw0g && this.q1ORKN == qLaNltKD.q1ORKN && Intrinsics.areEqual(this.eLbhX59K, qLaNltKD.eLbhX59K)) {
            return Intrinsics.areEqual(this.ivfTYNl, qLaNltKD.ivfTYNl);
        }
        return false;
    }

    public final UUID eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E) * 31) + this.dUI84) * 31) + this.oZ7qYn.hashCode()) * 31) + Long.hashCode(this.rjljd6i)) * 31;
        AAnYcst aAnYcst = this.zPJpxWz;
        return ((((iHashCode + (aAnYcst != null ? aAnYcst.hashCode() : 0)) * 31) + Long.hashCode(this.qLLw0g)) * 31) + Integer.hashCode(this.q1ORKN);
    }

    public String toString() {
        return "WorkInfo{id='" + this.eszJ2B0a + "', state=" + this.aXYSYCVY + ", outputData=" + this.zDWsfFRp + ", tags=" + this.eLbhX59K + ", progress=" + this.ivfTYNl + ", runAttemptCount=" + this.osx7Pl0E + ", generation=" + this.dUI84 + ", constraints=" + this.oZ7qYn + ", initialDelayMillis=" + this.rjljd6i + ", periodicityInfo=" + this.zPJpxWz + ", nextScheduleTimeMillis=" + this.qLLw0g + "}, stopReason=" + this.q1ORKN;
    }

    public final Set zDWsfFRp() {
        return this.eLbhX59K;
    }
}
