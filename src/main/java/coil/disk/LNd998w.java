package coil.disk;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p090cr.Bv3FS;
import p090cr.GU39Hcg;
import p090cr.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements coil.disk.MY3jR {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public final UjGBKKw aXYSYCVY;
    public final Bv3FS eLbhX59K;
    public final long eszJ2B0a;
    public final coil.disk.AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements coil.disk.MY3jR.AAnYcst {
        public final coil.disk.AAnYcst.C0804AAnYcst eszJ2B0a;

        public AAnYcst(coil.disk.AAnYcst.C0804AAnYcst c0804AAnYcst) {
            this.eszJ2B0a = c0804AAnYcst;
        }

        @Override // coil.disk.MY3jR.AAnYcst
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public RFQ3AA8 eszJ2B0a() {
            coil.disk.AAnYcst.LNd998w lNd998wELbhX59K = this.eszJ2B0a.eLbhX59K();
            if (lNd998wELbhX59K != null) {
                return new RFQ3AA8(lNd998wELbhX59K);
            }
            return null;
        }

        @Override // coil.disk.MY3jR.AAnYcst
        public void abort() {
            this.eszJ2B0a.eszJ2B0a();
        }

        @Override // coil.disk.MY3jR.AAnYcst
        public UjGBKKw eLbhX59K() {
            return this.eszJ2B0a.osx7Pl0E(0);
        }

        @Override // coil.disk.MY3jR.AAnYcst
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
    public static final class RFQ3AA8 implements coil.disk.MY3jR.RFQ3AA8 {
        public final coil.disk.AAnYcst.LNd998w njNibPNp;

        public RFQ3AA8(coil.disk.AAnYcst.LNd998w lNd998w) {
            this.njNibPNp = lNd998w;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.njNibPNp.close();
        }

        @Override // coil.disk.MY3jR.RFQ3AA8
        public UjGBKKw eLbhX59K() {
            return this.njNibPNp.ivfTYNl(0);
        }

        @Override // coil.disk.MY3jR.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public AAnYcst myMyVU() {
            coil.disk.AAnYcst.C0804AAnYcst c0804AAnYcstEszJ2B0a = this.njNibPNp.eszJ2B0a();
            if (c0804AAnYcstEszJ2B0a != null) {
                return new AAnYcst(c0804AAnYcstEszJ2B0a);
            }
            return null;
        }

        @Override // coil.disk.MY3jR.RFQ3AA8
        public UjGBKKw getData() {
            return this.njNibPNp.ivfTYNl(1);
        }
    }

    public LNd998w(long j10, UjGBKKw ujGBKKw, Bv3FS bv3FS, kotlinx.coroutines.UjGBKKw ujGBKKw2) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = ujGBKKw;
        this.eLbhX59K = bv3FS;
        this.zDWsfFRp = new coil.disk.AAnYcst(mTWLV(), eszJ2B0a(), ujGBKKw2, aXYSYCVY(), 1, 2);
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

    @Override // coil.disk.MY3jR
    public coil.disk.MY3jR.RFQ3AA8 jAM6dcNA(String str) {
        coil.disk.AAnYcst.LNd998w lNd998wMK94T = this.zDWsfFRp.mK94T(eLbhX59K(str));
        if (lNd998wMK94T != null) {
            return new RFQ3AA8(lNd998wMK94T);
        }
        return null;
    }

    @Override // coil.disk.MY3jR
    public Bv3FS mTWLV() {
        return this.eLbhX59K;
    }

    @Override // coil.disk.MY3jR
    public coil.disk.MY3jR.AAnYcst rJCQt16(String str) {
        coil.disk.AAnYcst.C0804AAnYcst c0804AAnYcstBsO5Vo = this.zDWsfFRp.bsO5Vo(eLbhX59K(str));
        if (c0804AAnYcstBsO5Vo != null) {
            return new AAnYcst(c0804AAnYcstBsO5Vo);
        }
        return null;
    }
}
