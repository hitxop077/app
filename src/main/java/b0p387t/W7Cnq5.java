package b0p387t;

import coil3.SFMiYa;
import coil3.util.AXWzg4r;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 implements HicDZW {
    public final AAnYcst aXYSYCVY;
    public final JQAVH eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AXWzg4r {
        public final /* synthetic */ W7Cnq5 zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(long j10, W7Cnq5 w7Cnq5) {
            super(j10);
            this.zDWsfFRp = w7Cnq5;
        }

        @Override // coil3.util.AXWzg4r
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(LNd998w.AAnYcst aAnYcst, MY3jR mY3jR, MY3jR mY3jR2) {
            this.zDWsfFRp.eszJ2B0a.eLbhX59K(aAnYcst, mY3jR.aXYSYCVY(), mY3jR.eszJ2B0a(), mY3jR.eLbhX59K());
        }

        @Override // coil3.util.AXWzg4r
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public long zPJpxWz(LNd998w.AAnYcst aAnYcst, MY3jR mY3jR) {
            return mY3jR.eLbhX59K();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Map aXYSYCVY;
        public final long eLbhX59K;
        public final SFMiYa eszJ2B0a;

        public MY3jR(SFMiYa sFMiYa, Map map, long j10) {
            this.eszJ2B0a = sFMiYa;
            this.aXYSYCVY = map;
            this.eLbhX59K = j10;
        }

        public final SFMiYa aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final long eLbhX59K() {
            return this.eLbhX59K;
        }

        public final Map eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    public W7Cnq5(long j10, JQAVH jqavh) {
        this.eszJ2B0a = jqavh;
        this.aXYSYCVY = new AAnYcst(j10, this);
    }

    @Override // b0p387t.HicDZW
    public long aXYSYCVY() {
        return this.aXYSYCVY.ivfTYNl();
    }

    @Override // b0p387t.HicDZW
    public void clear() {
        this.aXYSYCVY.eszJ2B0a();
    }

    public long dUI84() {
        return this.aXYSYCVY.zDWsfFRp();
    }

    @Override // b0p387t.HicDZW
    public void eLbhX59K(LNd998w.AAnYcst aAnYcst, SFMiYa sFMiYa, Map map, long j10) {
        if (j10 <= dUI84()) {
            this.aXYSYCVY.osx7Pl0E(aAnYcst, new MY3jR(sFMiYa, map, j10));
        } else {
            this.aXYSYCVY.oZ7qYn(aAnYcst);
            this.eszJ2B0a.eLbhX59K(aAnYcst, sFMiYa, map, j10);
        }
    }

    @Override // b0p387t.HicDZW
    public LNd998w.RFQ3AA8 eszJ2B0a(LNd998w.AAnYcst aAnYcst) {
        MY3jR mY3jR = (MY3jR) this.aXYSYCVY.eLbhX59K(aAnYcst);
        if (mY3jR != null) {
            return new LNd998w.RFQ3AA8(mY3jR.aXYSYCVY(), mY3jR.eszJ2B0a());
        }
        return null;
    }

    @Override // b0p387t.HicDZW
    public boolean ivfTYNl(LNd998w.AAnYcst aAnYcst) {
        return this.aXYSYCVY.oZ7qYn(aAnYcst) != null;
    }

    @Override // b0p387t.HicDZW
    public void zDWsfFRp(long j10) {
        this.aXYSYCVY.qLLw0g(j10);
    }
}
