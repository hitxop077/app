package Aa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg extends Aa.AAnYcst {
    public static final boolean ivfTYNl;
    public static final p269io.netty.util.internal.logging.LNd998w zDWsfFRp;
    public final AAnYcst aXYSYCVY;
    public final AAnYcst eLbhX59K;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        Bv3FS eszJ2B0a(int i10, int i11);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements HicDZW.W7Cnq5 {
        public final VVpVRy eszJ2B0a;

        @Override // Aa.HicDZW.W7Cnq5
        public Aa.MY3jR eszJ2B0a(int i10, int i11) {
            return p269io.netty.util.internal.U080F.sVizei() ? new ZTkvew3(this.eszJ2B0a, i10, i11) : new FsJiNjAN(this.eszJ2B0a, i10, i11);
        }

        public LNd998w(VVpVRy vVpVRy) {
            this.eszJ2B0a = vVpVRy;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements HicDZW.W7Cnq5 {
        public final VVpVRy eszJ2B0a;

        @Override // Aa.HicDZW.W7Cnq5
        public Aa.MY3jR eszJ2B0a(int i10, int i11) {
            return p269io.netty.util.internal.U080F.sVizei() ? AL02fFI.rtsRj(this.eszJ2B0a, i10, i11, false) : new CWlPQz9u(this.eszJ2B0a, i10, i11, false);
        }

        public RFQ3AA8(VVpVRy vVpVRy) {
            this.eszJ2B0a = vVpVRy;
        }
    }

    static {
        p269io.netty.util.internal.logging.LNd998w lNd998wAXYSYCVY = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(GU39Hcg.class);
        zDWsfFRp = lNd998wAXYSYCVY;
        boolean zZDWsfFRp = p269io.netty.util.internal.LksRT6.zDWsfFRp("io.netty.allocator.useCachedMagazinesForNonEventLoopThreads", false);
        ivfTYNl = zZDWsfFRp;
        lNd998wAXYSYCVY.debug("-Dio.netty.allocator.useCachedMagazinesForNonEventLoopThreads: {}", Boolean.valueOf(zZDWsfFRp));
    }

    public GU39Hcg() {
        this(!p269io.netty.util.internal.U080F.gOqrBax());
    }

    @Override // Aa.VVpVRy
    public boolean eszJ2B0a() {
        return true;
    }

    @Override // Aa.AAnYcst
    public Bv3FS newDirectBuffer(int i10, int i11) {
        return Aa.AAnYcst.toLeakAwareBuffer(this.aXYSYCVY.eszJ2B0a(i10, i11));
    }

    @Override // Aa.AAnYcst
    public Bv3FS newHeapBuffer(int i10, int i11) {
        return Aa.AAnYcst.toLeakAwareBuffer(this.eLbhX59K.eszJ2B0a(i10, i11));
    }

    public GU39Hcg(boolean z10) {
        this(z10, ivfTYNl);
    }

    public GU39Hcg(boolean z10, boolean z11) {
        super(z10);
        if (p269io.netty.util.internal.U080F.gbFHS2() >= 8) {
            this.aXYSYCVY = new HicDZW(new RFQ3AA8(this), z11);
            this.eLbhX59K = new HicDZW(new LNd998w(this), z11);
            return;
        }
        throw new IllegalStateException("This allocator require Java 8 or newer.");
    }
}
