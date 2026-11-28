package ay2txtgj;

import android.net.Uri;
import com.google.android.exoplayer2.OhhnIqrf;
import hby71.NwCF.cGjUweLtXwkulA;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NUIvmoc {
    public final long aXYSYCVY;
    public final long dUI84;
    public final int eLbhX59K;
    public final Uri eszJ2B0a;
    public final Map ivfTYNl;
    public final long oZ7qYn;
    public final long osx7Pl0E;
    public final Object qLLw0g;
    public final String rjljd6i;
    public final byte[] zDWsfFRp;
    public final int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public long aXYSYCVY;
        public long dUI84;
        public int eLbhX59K;
        public Uri eszJ2B0a;
        public Map ivfTYNl;
        public String oZ7qYn;
        public long osx7Pl0E;
        public int rjljd6i;
        public byte[] zDWsfFRp;
        public Object zPJpxWz;

        public AAnYcst aXYSYCVY(int i10) {
            this.rjljd6i = i10;
            return this;
        }

        public AAnYcst dUI84(long j10) {
            this.osx7Pl0E = j10;
            return this;
        }

        public AAnYcst eLbhX59K(byte[] bArr) {
            this.zDWsfFRp = bArr;
            return this;
        }

        public NUIvmoc eszJ2B0a() {
            t3jmd7k.MY3jR.rjljd6i(this.eszJ2B0a, "The uri must be set.");
            return new NUIvmoc(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz);
        }

        public AAnYcst ivfTYNl(Map map) {
            this.ivfTYNl = map;
            return this;
        }

        public AAnYcst oZ7qYn(Uri uri) {
            this.eszJ2B0a = uri;
            return this;
        }

        public AAnYcst osx7Pl0E(String str) {
            this.oZ7qYn = str;
            return this;
        }

        public AAnYcst rjljd6i(String str) {
            this.eszJ2B0a = Uri.parse(str);
            return this;
        }

        public AAnYcst zDWsfFRp(int i10) {
            this.eLbhX59K = i10;
            return this;
        }

        public AAnYcst() {
            this.eLbhX59K = 1;
            this.ivfTYNl = Collections.EMPTY_MAP;
            this.dUI84 = -1L;
        }

        public AAnYcst(NUIvmoc nUIvmoc) {
            this.eszJ2B0a = nUIvmoc.eszJ2B0a;
            this.aXYSYCVY = nUIvmoc.aXYSYCVY;
            this.eLbhX59K = nUIvmoc.eLbhX59K;
            this.zDWsfFRp = nUIvmoc.zDWsfFRp;
            this.ivfTYNl = nUIvmoc.ivfTYNl;
            this.osx7Pl0E = nUIvmoc.dUI84;
            this.dUI84 = nUIvmoc.oZ7qYn;
            this.oZ7qYn = nUIvmoc.rjljd6i;
            this.rjljd6i = nUIvmoc.zPJpxWz;
            this.zPJpxWz = nUIvmoc.qLLw0g;
        }
    }

    static {
        OhhnIqrf.eszJ2B0a("goog.exo.datasource");
    }

    public static String eLbhX59K(int i10) {
        if (i10 == 1) {
            return cGjUweLtXwkulA.yRvDMXRffJ;
        }
        if (i10 == 2) {
            return "POST";
        }
        if (i10 == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    public final String aXYSYCVY() {
        return eLbhX59K(this.eLbhX59K);
    }

    public AAnYcst eszJ2B0a() {
        return new AAnYcst();
    }

    public String toString() {
        String strAXYSYCVY = aXYSYCVY();
        String strValueOf = String.valueOf(this.eszJ2B0a);
        long j10 = this.dUI84;
        long j11 = this.oZ7qYn;
        String str = this.rjljd6i;
        int i10 = this.zPJpxWz;
        StringBuilder sb2 = new StringBuilder(String.valueOf(strAXYSYCVY).length() + 70 + strValueOf.length() + String.valueOf(str).length());
        sb2.append("DataSpec[");
        sb2.append(strAXYSYCVY);
        sb2.append(" ");
        sb2.append(strValueOf);
        sb2.append(", ");
        sb2.append(j10);
        sb2.append(", ");
        sb2.append(j11);
        sb2.append(", ");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(i10);
        sb2.append("]");
        return sb2.toString();
    }

    public boolean zDWsfFRp(int i10) {
        return (this.zPJpxWz & i10) == i10;
    }

    public NUIvmoc(Uri uri, long j10, int i10, byte[] bArr, Map map, long j11, long j12, String str, int i11, Object obj) {
        byte[] bArr2 = bArr;
        long j13 = j10 + j11;
        t3jmd7k.MY3jR.eszJ2B0a(j13 >= 0);
        t3jmd7k.MY3jR.eszJ2B0a(j11 >= 0);
        t3jmd7k.MY3jR.eszJ2B0a(j12 > 0 || j12 == -1);
        this.eszJ2B0a = uri;
        this.aXYSYCVY = j10;
        this.eLbhX59K = i10;
        this.zDWsfFRp = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.ivfTYNl = Collections.unmodifiableMap(new HashMap(map));
        this.dUI84 = j11;
        this.osx7Pl0E = j13;
        this.oZ7qYn = j12;
        this.rjljd6i = str;
        this.zPJpxWz = i11;
        this.qLLw0g = obj;
    }
}
