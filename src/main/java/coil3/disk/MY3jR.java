package coil3.disk;

import coil3.util.Lx1jI;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.ranges.RangesKt;
import p090cr.Bv3FS;
import p090cr.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void abort();

        UjGBKKw eLbhX59K();

        RFQ3AA8 eszJ2B0a();

        UjGBKKw getData();
    }

    /* JADX INFO: renamed from: coil3.disk.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0815MY3jR {
        public UjGBKKw eszJ2B0a;
        public long osx7Pl0E;
        public Bv3FS aXYSYCVY = coil3.util.Bv3FS.eszJ2B0a();
        public double eLbhX59K = 0.02d;
        public long zDWsfFRp = 10485760;
        public long ivfTYNl = 262144000;
        public CoroutineContext dUI84 = EmptyCoroutineContext.INSTANCE;

        public final C0815MY3jR aXYSYCVY(UjGBKKw ujGBKKw) {
            this.eszJ2B0a = ujGBKKw;
            return this;
        }

        public final MY3jR eszJ2B0a() {
            long jCoerceIn;
            UjGBKKw ujGBKKw = this.eszJ2B0a;
            if (ujGBKKw == null) {
                throw new IllegalStateException("directory == null");
            }
            double d10 = this.eLbhX59K;
            if (d10 > 0.0d) {
                try {
                    jCoerceIn = RangesKt.coerceIn((long) (d10 * Lx1jI.eszJ2B0a(this.aXYSYCVY, ujGBKKw)), this.zDWsfFRp, this.ivfTYNl);
                } catch (Exception unused) {
                    jCoerceIn = this.zDWsfFRp;
                }
            } else {
                jCoerceIn = this.osx7Pl0E;
            }
            return new N1vNRFSd(jCoerceIn, ujGBKKw, this.aXYSYCVY, this.dUI84);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 extends AutoCloseable {
        UjGBKKw eLbhX59K();

        UjGBKKw getData();

        AAnYcst myMyVU();
    }

    RFQ3AA8 jAM6dcNA(String str);

    Bv3FS mTWLV();

    AAnYcst rJCQt16(String str);
}
