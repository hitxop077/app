package androidx.compose.ui.text.input;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS {
    public int aXYSYCVY;
    public int eLbhX59K;
    public final RNKsLmd eszJ2B0a;
    public int ivfTYNl;
    public int zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ Bv3FS(androidx.compose.ui.text.LNd998w lNd998w, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(lNd998w, j10);
    }

    public final void aXYSYCVY(int i10, int i11) {
        long jAXYSYCVY = androidx.compose.ui.text.ECK8f.aXYSYCVY(i10, i11);
        this.eszJ2B0a.eLbhX59K(i10, i11, "");
        long jEszJ2B0a = VVpVRy.eszJ2B0a(androidx.compose.ui.text.ECK8f.aXYSYCVY(this.aXYSYCVY, this.eLbhX59K), jAXYSYCVY);
        jAM6dcNA(androidx.compose.ui.text.Kuh1mAB7.q1ORKN(jEszJ2B0a));
        rJCQt16(androidx.compose.ui.text.Kuh1mAB7.qLLw0g(jEszJ2B0a));
        if (q1ORKN()) {
            long jEszJ2B0a2 = VVpVRy.eszJ2B0a(androidx.compose.ui.text.ECK8f.aXYSYCVY(this.zDWsfFRp, this.ivfTYNl), jAXYSYCVY);
            if (androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(jEszJ2B0a2)) {
                eszJ2B0a();
            } else {
                this.zDWsfFRp = androidx.compose.ui.text.Kuh1mAB7.q1ORKN(jEszJ2B0a2);
                this.ivfTYNl = androidx.compose.ui.text.Kuh1mAB7.qLLw0g(jEszJ2B0a2);
            }
        }
    }

    public final int dUI84() {
        int i10 = this.aXYSYCVY;
        int i11 = this.eLbhX59K;
        if (i10 == i11) {
            return i11;
        }
        return -1;
    }

    public final char eLbhX59K(int i10) {
        return this.eszJ2B0a.eszJ2B0a(i10);
    }

    public final void eszJ2B0a() {
        this.zDWsfFRp = -1;
        this.ivfTYNl = -1;
    }

    public final int ivfTYNl() {
        return this.ivfTYNl;
    }

    public final void jAM6dcNA(int i10) {
        if (i10 >= 0) {
            this.aXYSYCVY = i10;
            return;
        }
        throw new IllegalArgumentException(("Cannot set selectionStart to a negative value: " + i10).toString());
    }

    public final void mTWLV(int i10, int i11) {
        if (i10 < 0 || i10 > this.eszJ2B0a.aXYSYCVY()) {
            throw new IndexOutOfBoundsException("start (" + i10 + ") offset is outside of text region " + this.eszJ2B0a.aXYSYCVY());
        }
        if (i11 < 0 || i11 > this.eszJ2B0a.aXYSYCVY()) {
            throw new IndexOutOfBoundsException("end (" + i11 + ") offset is outside of text region " + this.eszJ2B0a.aXYSYCVY());
        }
        if (i10 <= i11) {
            jAM6dcNA(i10);
            rJCQt16(i11);
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + i10 + " > " + i11);
    }

    public final int oZ7qYn() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public final int osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public final boolean q1ORKN() {
        return this.zDWsfFRp != -1;
    }

    public final int qLLw0g() {
        return this.aXYSYCVY;
    }

    public final void rJCQt16(int i10) {
        if (i10 >= 0) {
            this.eLbhX59K = i10;
            return;
        }
        throw new IllegalArgumentException(("Cannot set selectionEnd to a negative value: " + i10).toString());
    }

    public final long rjljd6i() {
        return androidx.compose.ui.text.ECK8f.aXYSYCVY(this.aXYSYCVY, this.eLbhX59K);
    }

    public final androidx.compose.ui.text.LNd998w rtsRj() {
        return new androidx.compose.ui.text.LNd998w(toString(), null, null, 6, null);
    }

    public String toString() {
        return this.eszJ2B0a.toString();
    }

    public final void uTIfLNK0(int i10, int i11, String str) {
        if (i10 < 0 || i10 > this.eszJ2B0a.aXYSYCVY()) {
            throw new IndexOutOfBoundsException("start (" + i10 + ") offset is outside of text region " + this.eszJ2B0a.aXYSYCVY());
        }
        if (i11 < 0 || i11 > this.eszJ2B0a.aXYSYCVY()) {
            throw new IndexOutOfBoundsException("end (" + i11 + ") offset is outside of text region " + this.eszJ2B0a.aXYSYCVY());
        }
        if (i10 <= i11) {
            this.eszJ2B0a.eLbhX59K(i10, i11, str);
            jAM6dcNA(str.length() + i10);
            rJCQt16(i10 + str.length());
            this.zDWsfFRp = -1;
            this.ivfTYNl = -1;
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + i10 + " > " + i11);
    }

    public final void uYRSwDm(int i10, int i11) {
        if (i10 < 0 || i10 > this.eszJ2B0a.aXYSYCVY()) {
            throw new IndexOutOfBoundsException("start (" + i10 + ") offset is outside of text region " + this.eszJ2B0a.aXYSYCVY());
        }
        if (i11 < 0 || i11 > this.eszJ2B0a.aXYSYCVY()) {
            throw new IndexOutOfBoundsException("end (" + i11 + ") offset is outside of text region " + this.eszJ2B0a.aXYSYCVY());
        }
        if (i10 < i11) {
            this.zDWsfFRp = i10;
            this.ivfTYNl = i11;
            return;
        }
        throw new IllegalArgumentException("Do not set reversed or empty range: " + i10 + " > " + i11);
    }

    public final void yxejkub(int i10) {
        mTWLV(i10, i10);
    }

    public final androidx.compose.ui.text.Kuh1mAB7 zDWsfFRp() {
        if (q1ORKN()) {
            return androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY(androidx.compose.ui.text.ECK8f.aXYSYCVY(this.zDWsfFRp, this.ivfTYNl));
        }
        return null;
    }

    public final int zPJpxWz() {
        return this.eLbhX59K;
    }

    public Bv3FS(androidx.compose.ui.text.LNd998w lNd998w, long j10) {
        this.eszJ2B0a = new RNKsLmd(lNd998w.qLLw0g());
        this.aXYSYCVY = androidx.compose.ui.text.Kuh1mAB7.q1ORKN(j10);
        this.eLbhX59K = androidx.compose.ui.text.Kuh1mAB7.qLLw0g(j10);
        this.zDWsfFRp = -1;
        this.ivfTYNl = -1;
        int iQ1ORKN = androidx.compose.ui.text.Kuh1mAB7.q1ORKN(j10);
        int iQLLw0g = androidx.compose.ui.text.Kuh1mAB7.qLLw0g(j10);
        if (iQ1ORKN < 0 || iQ1ORKN > lNd998w.length()) {
            throw new IndexOutOfBoundsException("start (" + iQ1ORKN + ") offset is outside of text region " + lNd998w.length());
        }
        if (iQLLw0g < 0 || iQLLw0g > lNd998w.length()) {
            throw new IndexOutOfBoundsException("end (" + iQLLw0g + ") offset is outside of text region " + lNd998w.length());
        }
        if (iQ1ORKN <= iQLLw0g) {
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + iQ1ORKN + " > " + iQLLw0g);
    }
}
