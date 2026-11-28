package sctyryv;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import wodoxfe.HicDZW;
import xg1i86h.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final Uri eszJ2B0a;
        public final String ivfTYNl;
        public final int osx7Pl0E;
        public final boolean zDWsfFRp;

        public AAnYcst(Uri uri, int i10, int i11, boolean z10, int i12) {
            this(uri, i10, i11, z10, null, i12);
        }

        public static AAnYcst eszJ2B0a(Uri uri, int i10, int i11, boolean z10, int i12) {
            return new AAnYcst(uri, i10, i11, z10, i12);
        }

        public int aXYSYCVY() {
            return this.osx7Pl0E;
        }

        public int dUI84() {
            return this.eLbhX59K;
        }

        public String eLbhX59K() {
            if (rjljd6i()) {
                return this.eszJ2B0a.getAuthority();
            }
            return null;
        }

        public Uri ivfTYNl() {
            return this.eszJ2B0a;
        }

        public boolean oZ7qYn() {
            return this.zDWsfFRp;
        }

        public String osx7Pl0E() {
            return this.ivfTYNl;
        }

        public boolean rjljd6i() {
            return Objects.equals(this.eszJ2B0a.getScheme(), "systemfont");
        }

        public int zDWsfFRp() {
            return this.aXYSYCVY;
        }

        public AAnYcst(Uri uri, int i10, int i11, boolean z10, String str, int i12) {
            this.eszJ2B0a = (Uri) HicDZW.dUI84(uri);
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = z10;
            this.ivfTYNl = str;
            this.osx7Pl0E = i12;
        }

        public AAnYcst(String str, String str2) {
            this.eszJ2B0a = new Uri.Builder().scheme("systemfont").authority(str).build();
            this.aXYSYCVY = 0;
            this.eLbhX59K = 400;
            this.zDWsfFRp = false;
            this.ivfTYNl = str2;
            this.osx7Pl0E = 0;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 {
        public abstract void aXYSYCVY(Typeface typeface);

        public abstract void eszJ2B0a(int i10);
    }

    public static MY3jR aXYSYCVY(Context context, CancellationSignal cancellationSignal, N1vNRFSd n1vNRFSd) {
        return LNd998w.ivfTYNl(context, vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{n1vNRFSd}), cancellationSignal);
    }

    public static Typeface eLbhX59K(Context context, List list, int i10, boolean z10, int i11, Handler handler, RFQ3AA8 rfq3aa8) {
        sctyryv.MY3jR mY3jR = new sctyryv.MY3jR(rfq3aa8, GU39Hcg.aXYSYCVY(handler));
        if (!z10) {
            return XbU7b.zDWsfFRp(context, list, i10, null, mY3jR);
        }
        if (list.size() <= 1) {
            return XbU7b.ivfTYNl(context, (N1vNRFSd) list.get(0), mY3jR, i10, i11);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    public static Typeface eszJ2B0a(Context context, CancellationSignal cancellationSignal, AAnYcst[] aAnYcstArr) {
        return Jg4Z0Io9.aXYSYCVY(context, cancellationSignal, aAnYcstArr, 0);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final List aXYSYCVY;
        public final int eszJ2B0a;

        public MY3jR(int i10, AAnYcst[] aAnYcstArr) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = Collections.singletonList(aAnYcstArr);
        }

        public static MY3jR aXYSYCVY(int i10, AAnYcst[] aAnYcstArr) {
            return new MY3jR(i10, aAnYcstArr);
        }

        public static MY3jR eszJ2B0a(int i10, List list) {
            return new MY3jR(i10, list);
        }

        public AAnYcst[] eLbhX59K() {
            return (AAnYcst[]) this.aXYSYCVY.get(0);
        }

        public int ivfTYNl() {
            return this.eszJ2B0a;
        }

        public boolean osx7Pl0E() {
            return this.aXYSYCVY.size() > 1;
        }

        public List zDWsfFRp() {
            return this.aXYSYCVY;
        }

        public MY3jR(int i10, List list) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = list;
        }
    }
}
