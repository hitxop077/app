package coil.disk;

import android.os.StatFs;
import java.io.Closeable;
import java.io.File;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.Q5YIo;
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

    /* JADX INFO: renamed from: coil.disk.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0805MY3jR {
        public UjGBKKw eszJ2B0a;
        public long osx7Pl0E;
        public Bv3FS aXYSYCVY = Bv3FS.vo5p9AUA;
        public double eLbhX59K = 0.02d;
        public long zDWsfFRp = 10485760;
        public long ivfTYNl = 262144000;
        public kotlinx.coroutines.UjGBKKw dUI84 = Q5YIo.aXYSYCVY();

        public final C0805MY3jR aXYSYCVY(UjGBKKw ujGBKKw) {
            this.eszJ2B0a = ujGBKKw;
            return this;
        }

        public final C0805MY3jR eLbhX59K(File file) {
            return aXYSYCVY(UjGBKKw.MY3jR.zDWsfFRp(UjGBKKw.vo5p9AUA, file, false, 1, null));
        }

        public final MY3jR eszJ2B0a() {
            long jCoerceIn;
            UjGBKKw ujGBKKw = this.eszJ2B0a;
            if (ujGBKKw == null) {
                throw new IllegalStateException("directory == null");
            }
            if (this.eLbhX59K > 0.0d) {
                try {
                    File fileJAM6dcNA = ujGBKKw.jAM6dcNA();
                    fileJAM6dcNA.mkdir();
                    StatFs statFs = new StatFs(fileJAM6dcNA.getAbsolutePath());
                    jCoerceIn = RangesKt.coerceIn((long) (this.eLbhX59K * statFs.getBlockCountLong() * statFs.getBlockSizeLong()), this.zDWsfFRp, this.ivfTYNl);
                } catch (Exception unused) {
                    jCoerceIn = this.zDWsfFRp;
                }
            } else {
                jCoerceIn = this.osx7Pl0E;
            }
            return new LNd998w(jCoerceIn, ujGBKKw, this.aXYSYCVY, this.dUI84);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 extends Closeable, AutoCloseable {
        UjGBKKw eLbhX59K();

        UjGBKKw getData();

        AAnYcst myMyVU();
    }

    RFQ3AA8 jAM6dcNA(String str);

    Bv3FS mTWLV();

    AAnYcst rJCQt16(String str);
}
