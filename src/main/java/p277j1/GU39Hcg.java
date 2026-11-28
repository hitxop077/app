package p277j1;

import com.google.zxing.XbU7b;
import java.nio.charset.StandardCharsets;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg {
    public Bv3FS aXYSYCVY;
    public int dUI84;
    public final StringBuilder eLbhX59K;
    public final String eszJ2B0a;
    public int ivfTYNl;
    public Lx1jI osx7Pl0E;
    public int zDWsfFRp;

    public GU39Hcg(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb2 = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i10 = 0; i10 < length; i10++) {
            char c10 = (char) (bytes[i10] & UByte.MAX_VALUE);
            if (c10 == '?' && str.charAt(i10) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb2.append(c10);
        }
        this.eszJ2B0a = sb2.toString();
        this.aXYSYCVY = Bv3FS.FORCE_NONE;
        this.eLbhX59K = new StringBuilder(str.length());
        this.ivfTYNl = -1;
    }

    public StringBuilder aXYSYCVY() {
        return this.eLbhX59K;
    }

    public Lx1jI dUI84() {
        return this.osx7Pl0E;
    }

    public char eLbhX59K() {
        return this.eszJ2B0a.charAt(this.zDWsfFRp);
    }

    public int eszJ2B0a() {
        return this.eLbhX59K.length();
    }

    public int ivfTYNl() {
        return this.ivfTYNl;
    }

    public void jAM6dcNA(char c10) {
        this.eLbhX59K.append(c10);
    }

    public void mTWLV() {
        rJCQt16(eszJ2B0a());
    }

    public final int oZ7qYn() {
        return this.eszJ2B0a.length() - this.dUI84;
    }

    public int osx7Pl0E() {
        return oZ7qYn() - this.zDWsfFRp;
    }

    public void qLLw0g() {
        this.osx7Pl0E = null;
    }

    public void rJCQt16(int i10) {
        Lx1jI lx1jI = this.osx7Pl0E;
        if (lx1jI == null || i10 > lx1jI.eszJ2B0a()) {
            this.osx7Pl0E = Lx1jI.q1ORKN(i10, this.aXYSYCVY, null, null, true);
        }
    }

    public boolean rjljd6i() {
        return this.zDWsfFRp < oZ7qYn();
    }

    public void rtsRj(String str) {
        this.eLbhX59K.append(str);
    }

    public void uTIfLNK0(int i10) {
        this.dUI84 = i10;
    }

    public void uYRSwDm(Bv3FS bv3FS) {
        this.aXYSYCVY = bv3FS;
    }

    public void yxejkub(int i10) {
        this.ivfTYNl = i10;
    }

    public String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public void zPJpxWz() {
        this.ivfTYNl = -1;
    }

    public void q1ORKN(XbU7b xbU7b, XbU7b xbU7b2) {
    }
}
