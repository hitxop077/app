package coil3.disk;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p090cr.Bv3FS;
import p090cr.GU39Hcg;
import p090cr.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd implements coil3.disk.MY3jR {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public final UjGBKKw aXYSYCVY;
    public final Bv3FS eLbhX59K;
    public final long eszJ2B0a;
    public final coil3.disk.RFQ3AA8 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements coil3.disk.MY3jR.AAnYcst {
        public final coil3.disk.RFQ3AA8.AAnYcst eszJ2B0a;

        public AAnYcst(coil3.disk.RFQ3AA8.AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
        }

        @Override // coil3.disk.MY3jR.AAnYcst
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public RFQ3AA8 eszJ2B0a() {
            coil3.disk.RFQ3AA8.LNd998w lNd998wELbhX59K = this.eszJ2B0a.eLbhX59K();
            if (lNd998wELbhX59K != null) {
                return new RFQ3AA8(lNd998wELbhX59K);
            }
            return null;
        }

        @Override // coil3.disk.MY3jR.AAnYcst
        public void abort() {
            this.eszJ2B0a.eszJ2B0a();
        }

        @Override // coil3.disk.MY3jR.AAnYcst
        public UjGBKKw eLbhX59K() {
            return this.eszJ2B0a.osx7Pl0E(0);
        }

        @Override // coil3.disk.MY3jR.AAnYcst
        public UjGBKKw getData() {
            return this.eszJ2B0a.osx7Pl0E(1);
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
    public static final class RFQ3AA8 implements coil3.disk.MY3jR.RFQ3AA8 {
        public final coil3.disk.RFQ3AA8.LNd998w njNibPNp;

        public RFQ3AA8(coil3.disk.RFQ3AA8.LNd998w lNd998w) {
            this.njNibPNp = lNd998w;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            this.njNibPNp.close();
        }

        @Override // coil3.disk.MY3jR.RFQ3AA8
        public UjGBKKw eLbhX59K() {
            return this.njNibPNp.ivfTYNl(0);
        }

        @Override // coil3.disk.MY3jR.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public AAnYcst myMyVU() {
            coil3.disk.RFQ3AA8.AAnYcst aAnYcstEszJ2B0a = this.njNibPNp.eszJ2B0a();
            if (aAnYcstEszJ2B0a != null) {
                return new AAnYcst(aAnYcstEszJ2B0a);
            }
            return null;
        }

        @Override // coil3.disk.MY3jR.RFQ3AA8
        public UjGBKKw getData() {
            return this.njNibPNp.ivfTYNl(1);
        }
    }

    public N1vNRFSd(long j10, UjGBKKw ujGBKKw, Bv3FS bv3FS, CoroutineContext coroutineContext) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = ujGBKKw;
        this.eLbhX59K = bv3FS;
        this.zDWsfFRp = new coil3.disk.RFQ3AA8(mTWLV(), eszJ2B0a(), coroutineContext, aXYSYCVY(), 3, 2);
    }

    public long aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K(String str) {
        return GU39Hcg.Companion.zDWsfFRp(str).sha256().hex();
    }

    public UjGBKKw eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // coil3.disk.MY3jR
    public coil3.disk.MY3jR.RFQ3AA8 jAM6dcNA(String str) {
        coil3.disk.RFQ3AA8.LNd998w lNd998wETQUrp = this.zDWsfFRp.eTQUrp(eLbhX59K(str));
        if (lNd998wETQUrp != null) {
            return new RFQ3AA8(lNd998wETQUrp);
        }
        return null;
    }

    @Override // coil3.disk.MY3jR
    public Bv3FS mTWLV() {
        return this.eLbhX59K;
    }

    @Override // coil3.disk.MY3jR
    public coil3.disk.MY3jR.AAnYcst rJCQt16(String str) {
        coil3.disk.RFQ3AA8.AAnYcst aAnYcstMK94T = this.zDWsfFRp.mK94T(eLbhX59K(str));
        if (aAnYcstMK94T != null) {
            return new AAnYcst(aAnYcstMK94T);
        }
        return null;
    }
}
