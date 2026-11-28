package Aa;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst implements VVpVRy {
    private final boolean directByDefault;
    private final Bv3FS emptyBuf;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[io.netty.util.Jg4Z0Io9.RFQ3AA8.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[io.netty.util.Jg4Z0Io9.RFQ3AA8.SIMPLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[io.netty.util.Jg4Z0Io9.RFQ3AA8.ADVANCED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[io.netty.util.Jg4Z0Io9.RFQ3AA8.PARANOID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        p269io.netty.util.Jg4Z0Io9.zDWsfFRp(AAnYcst.class, "toLeakAwareBuffer");
    }

    public AAnYcst(boolean z10) {
        this.directByDefault = z10 && p269io.netty.util.internal.U080F.sVizei();
        this.emptyBuf = new NUIvmoc(this);
    }

    public static Bv3FS toLeakAwareBuffer(Bv3FS bv3FS) {
        p269io.netty.util.LksRT6 lksRT6UTIfLNK0;
        int i10 = MY3jR.eszJ2B0a[p269io.netty.util.Jg4Z0Io9.dUI84().ordinal()];
        if (i10 == 1) {
            p269io.netty.util.LksRT6 lksRT6UTIfLNK1 = Aa.MY3jR.dNE3s.uTIfLNK0(bv3FS);
            if (lksRT6UTIfLNK1 != null) {
                return new UjGBKKw(bv3FS, lksRT6UTIfLNK1);
            }
        } else if ((i10 == 2 || i10 == 3) && (lksRT6UTIfLNK0 = Aa.MY3jR.dNE3s.uTIfLNK0(bv3FS)) != null) {
            return new JQAVH(bv3FS, lksRT6UTIfLNK0);
        }
        return bv3FS;
    }

    private static void validate(int i10, int i11) {
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i10, "initialCapacity");
        if (i10 > i11) {
            throw new IllegalArgumentException(String.format("initialCapacity: %d (expected: not greater than maxCapacity(%d)", Integer.valueOf(i10), Integer.valueOf(i11)));
        }
    }

    @Override // Aa.VVpVRy
    public Bv3FS buffer(int i10) {
        return this.directByDefault ? directBuffer(i10) : heapBuffer(i10);
    }

    @Override // Aa.VVpVRy
    public int calculateNewCapacity(int i10, int i11) {
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i10, "minNewCapacity");
        if (i10 > i11) {
            throw new IllegalArgumentException(String.format("minNewCapacity: %d (expected: not greater than maxCapacity(%d)", Integer.valueOf(i10), Integer.valueOf(i11)));
        }
        if (i10 == 4194304) {
            return 4194304;
        }
        if (i10 <= 4194304) {
            return Math.min(p269io.netty.util.internal.Lx1jI.eszJ2B0a(Math.max(i10, 64)), i11);
        }
        int i12 = (i10 / 4194304) * 4194304;
        return i12 > i11 - 4194304 ? i11 : i12 + 4194304;
    }

    @Override // Aa.VVpVRy
    public VI3TfJlk compositeBuffer(int i10) {
        return this.directByDefault ? compositeDirectBuffer(i10) : compositeHeapBuffer(i10);
    }

    public VI3TfJlk compositeDirectBuffer(int i10) {
        return toLeakAwareBuffer(new VI3TfJlk(this, true, i10));
    }

    public VI3TfJlk compositeHeapBuffer(int i10) {
        return toLeakAwareBuffer(new VI3TfJlk(this, false, i10));
    }

    @Override // Aa.VVpVRy
    public Bv3FS directBuffer(int i10) {
        return directBuffer(i10, IntCompanionObject.MAX_VALUE);
    }

    @Override // Aa.VVpVRy
    public Bv3FS heapBuffer(int i10) {
        return heapBuffer(i10, IntCompanionObject.MAX_VALUE);
    }

    @Override // Aa.VVpVRy
    public Bv3FS ioBuffer(int i10) {
        return (p269io.netty.util.internal.U080F.sVizei() || eszJ2B0a()) ? directBuffer(i10) : heapBuffer(i10);
    }

    public abstract Bv3FS newDirectBuffer(int i10, int i11);

    public abstract Bv3FS newHeapBuffer(int i10, int i11);

    public String toString() {
        return p269io.netty.util.internal.H8UuVVi.rjljd6i(this) + "(directByDefault: " + this.directByDefault + ')';
    }

    @Override // Aa.VVpVRy
    public Bv3FS directBuffer(int i10, int i11) {
        if (i10 == 0 && i11 == 0) {
            return this.emptyBuf;
        }
        validate(i10, i11);
        return newDirectBuffer(i10, i11);
    }

    @Override // Aa.VVpVRy
    public Bv3FS heapBuffer(int i10, int i11) {
        if (i10 == 0 && i11 == 0) {
            return this.emptyBuf;
        }
        validate(i10, i11);
        return newHeapBuffer(i10, i11);
    }

    @Override // Aa.VVpVRy
    public Bv3FS buffer(int i10, int i11) {
        if (this.directByDefault) {
            return directBuffer(i10, i11);
        }
        return heapBuffer(i10, i11);
    }

    public static VI3TfJlk toLeakAwareBuffer(VI3TfJlk vI3TfJlk) {
        p269io.netty.util.LksRT6 lksRT6UTIfLNK0;
        int i10 = MY3jR.eszJ2B0a[p269io.netty.util.Jg4Z0Io9.dUI84().ordinal()];
        if (i10 == 1) {
            p269io.netty.util.LksRT6 lksRT6UTIfLNK1 = Aa.MY3jR.dNE3s.uTIfLNK0(vI3TfJlk);
            if (lksRT6UTIfLNK1 != null) {
                return new QChIE25g(vI3TfJlk, lksRT6UTIfLNK1);
            }
        } else if ((i10 == 2 || i10 == 3) && (lksRT6UTIfLNK0 = Aa.MY3jR.dNE3s.uTIfLNK0(vI3TfJlk)) != null) {
            return new Lx1jI(vI3TfJlk, lksRT6UTIfLNK0);
        }
        return vI3TfJlk;
    }
}
