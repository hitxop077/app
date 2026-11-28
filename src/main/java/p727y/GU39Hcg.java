package p727y;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import p497q7.SFMiYa;
import p579t.W7Cnq5;
import p669w.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GU39Hcg implements RFQ3AA8 {
    public static final Charset zDWsfFRp = Charset.forName("UTF-8");
    public final int aXYSYCVY;
    public W7Cnq5 eLbhX59K;
    public final File eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final int aXYSYCVY;
        public final byte[] eszJ2B0a;

        public AAnYcst(byte[] bArr, int i10) {
            this.eszJ2B0a = bArr;
            this.aXYSYCVY = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements W7Cnq5.LNd998w {
        public final /* synthetic */ int[] aXYSYCVY;
        public final /* synthetic */ byte[] eszJ2B0a;

        public MY3jR(byte[] bArr, int[] iArr) {
            this.eszJ2B0a = bArr;
            this.aXYSYCVY = iArr;
        }

        @Override // y.W7Cnq5.LNd998w
        public void eszJ2B0a(InputStream inputStream, int i10) throws IOException {
            try {
                inputStream.read(this.eszJ2B0a, this.aXYSYCVY[0], i10);
                int[] iArr = this.aXYSYCVY;
                iArr[0] = iArr[0] + i10;
            } finally {
                inputStream.close();
            }
        }
    }

    public GU39Hcg(File file, int i10) {
        this.eszJ2B0a = file;
        this.aXYSYCVY = i10;
    }

    @Override // p727y.RFQ3AA8
    public void aXYSYCVY() {
        zDWsfFRp();
        this.eszJ2B0a.delete();
    }

    public final AAnYcst dUI84() {
        if (!this.eszJ2B0a.exists()) {
            return null;
        }
        oZ7qYn();
        W7Cnq5 w7Cnq5 = this.eLbhX59K;
        if (w7Cnq5 == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[w7Cnq5.gA0EO()];
        try {
            this.eLbhX59K.q1ORKN(new MY3jR(bArr, iArr));
        } catch (IOException e10) {
            W7Cnq5.osx7Pl0E().ivfTYNl("A problem occurred while reading the Crashlytics log file.", e10);
        }
        return new AAnYcst(bArr, iArr[0]);
    }

    @Override // p727y.RFQ3AA8
    public void eLbhX59K(long j10, String str) {
        oZ7qYn();
        osx7Pl0E(j10, str);
    }

    @Override // p727y.RFQ3AA8
    public byte[] eszJ2B0a() {
        AAnYcst aAnYcstDUI84 = dUI84();
        if (aAnYcstDUI84 == null) {
            return null;
        }
        int i10 = aAnYcstDUI84.aXYSYCVY;
        byte[] bArr = new byte[i10];
        System.arraycopy(aAnYcstDUI84.eszJ2B0a, 0, bArr, 0, i10);
        return bArr;
    }

    @Override // p727y.RFQ3AA8
    public String ivfTYNl() {
        byte[] bArrEszJ2B0a = eszJ2B0a();
        if (bArrEszJ2B0a != null) {
            return new String(bArrEszJ2B0a, zDWsfFRp);
        }
        return null;
    }

    public final void oZ7qYn() {
        if (this.eLbhX59K == null) {
            try {
                this.eLbhX59K = new W7Cnq5(this.eszJ2B0a);
            } catch (IOException e10) {
                W7Cnq5.osx7Pl0E().ivfTYNl("Could not open log file: " + this.eszJ2B0a, e10);
            }
        }
    }

    public final void osx7Pl0E(long j10, String str) {
        if (this.eLbhX59K == null) {
            return;
        }
        if (str == null) {
            str = SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        try {
            int i10 = this.aXYSYCVY / 4;
            if (str.length() > i10) {
                str = SFMiYa.ELLIPSIZE + str.substring(str.length() - i10);
            }
            this.eLbhX59K.oZ7qYn(String.format(Locale.US, "%d %s%n", Long.valueOf(j10), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(zDWsfFRp));
            while (!this.eLbhX59K.uYRSwDm() && this.eLbhX59K.gA0EO() > this.aXYSYCVY) {
                this.eLbhX59K.bsO5Vo();
            }
        } catch (IOException e10) {
            W7Cnq5.osx7Pl0E().ivfTYNl("There was a problem writing to the Crashlytics log.", e10);
        }
    }

    @Override // p727y.RFQ3AA8
    public void zDWsfFRp() {
        HicDZW.osx7Pl0E(this.eLbhX59K, "There was a problem closing the Crashlytics log file.");
        this.eLbhX59K = null;
    }
}
