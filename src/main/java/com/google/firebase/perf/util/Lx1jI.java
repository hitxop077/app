package com.google.firebase.perf.util;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Lx1jI {
    long numBytes;
    public static final Lx1jI TERABYTES = new MY3jR("TERABYTES", 0, 1099511627776L);
    public static final Lx1jI GIGABYTES = new Lx1jI("GIGABYTES", 1, 1073741824) { // from class: com.google.firebase.perf.util.Lx1jI.AAnYcst
        {
            MY3jR mY3jR = null;
        }

        @Override // com.google.firebase.perf.util.Lx1jI
        public long convert(long j10, Lx1jI lx1jI) {
            return lx1jI.toGigabytes(j10);
        }
    };
    public static final Lx1jI MEGABYTES = new Lx1jI("MEGABYTES", 2, 1048576) { // from class: com.google.firebase.perf.util.Lx1jI.RFQ3AA8
        {
            MY3jR mY3jR = null;
        }

        @Override // com.google.firebase.perf.util.Lx1jI
        public long convert(long j10, Lx1jI lx1jI) {
            return lx1jI.toMegabytes(j10);
        }
    };
    public static final Lx1jI KILOBYTES = new Lx1jI("KILOBYTES", 3, 1024) { // from class: com.google.firebase.perf.util.Lx1jI.LNd998w
        {
            MY3jR mY3jR = null;
        }

        @Override // com.google.firebase.perf.util.Lx1jI
        public long convert(long j10, Lx1jI lx1jI) {
            return lx1jI.toKilobytes(j10);
        }
    };
    public static final Lx1jI BYTES = new Lx1jI("BYTES", 4, 1) { // from class: com.google.firebase.perf.util.Lx1jI.N1vNRFSd
        {
            MY3jR mY3jR = null;
        }

        @Override // com.google.firebase.perf.util.Lx1jI
        public long convert(long j10, Lx1jI lx1jI) {
            return lx1jI.toBytes(j10);
        }
    };
    private static final /* synthetic */ Lx1jI[] $VALUES = $values();

    /* JADX INFO: compiled from: Obfuscated */
    public final enum MY3jR extends Lx1jI {
        public MY3jR(String str, int i10, long j10) {
            super(str, i10, j10, null);
        }

        @Override // com.google.firebase.perf.util.Lx1jI
        public long convert(long j10, Lx1jI lx1jI) {
            return lx1jI.toTerabytes(j10);
        }
    }

    private static /* synthetic */ Lx1jI[] $values() {
        return new Lx1jI[]{TERABYTES, GIGABYTES, MEGABYTES, KILOBYTES, BYTES};
    }

    public /* synthetic */ Lx1jI(String str, int i10, long j10, MY3jR mY3jR) {
        this(str, i10, j10);
    }

    public static Lx1jI valueOf(String str) {
        return (Lx1jI) Enum.valueOf(Lx1jI.class, str);
    }

    public static Lx1jI[] values() {
        return (Lx1jI[]) $VALUES.clone();
    }

    public abstract long convert(long j10, Lx1jI lx1jI);

    public long toBytes(long j10) {
        return j10 * this.numBytes;
    }

    public long toGigabytes(long j10) {
        return (j10 * this.numBytes) / GIGABYTES.numBytes;
    }

    public long toKilobytes(long j10) {
        return (j10 * this.numBytes) / KILOBYTES.numBytes;
    }

    public long toMegabytes(long j10) {
        return (j10 * this.numBytes) / MEGABYTES.numBytes;
    }

    public long toTerabytes(long j10) {
        return (j10 * this.numBytes) / TERABYTES.numBytes;
    }

    private Lx1jI(String str, int i10, long j10) {
        super(str, i10);
        this.numBytes = j10;
    }
}
