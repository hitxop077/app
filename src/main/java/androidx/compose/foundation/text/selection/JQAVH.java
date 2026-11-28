package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH {
    public static final int dUI84 = QLaNltKD.dUI84;
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final long eszJ2B0a;
    public final int ivfTYNl;
    public final QLaNltKD osx7Pl0E;
    public final int zDWsfFRp;

    public JQAVH(long j10, int i10, int i11, int i12, int i13, QLaNltKD qLaNltKD) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
        this.ivfTYNl = i13;
        this.osx7Pl0E = qLaNltKD;
    }

    public final androidx.compose.ui.text.style.HicDZW aXYSYCVY() {
        return H8UuVVi.aXYSYCVY(this.osx7Pl0E, this.zDWsfFRp);
    }

    public final int dUI84() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.osx7Pl0E.q1ORKN().zPJpxWz().qLLw0g();
    }

    public final Lx1jI.MY3jR eszJ2B0a(int i10) {
        return new Lx1jI.MY3jR(H8UuVVi.aXYSYCVY(this.osx7Pl0E, i10), i10, this.eszJ2B0a);
    }

    public final int ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final long oZ7qYn() {
        return this.eszJ2B0a;
    }

    public final int osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final int q1ORKN() {
        return eLbhX59K().length();
    }

    public final QLaNltKD qLLw0g() {
        return this.osx7Pl0E;
    }

    public final int rjljd6i() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "SelectionInfo(id=" + this.eszJ2B0a + ", range=(" + this.eLbhX59K + '-' + zPJpxWz() + ',' + this.zDWsfFRp + '-' + aXYSYCVY() + "), prevOffset=" + this.ivfTYNl + ')';
    }

    public final boolean uTIfLNK0(JQAVH jqavh) {
        return (this.eszJ2B0a == jqavh.eszJ2B0a && this.eLbhX59K == jqavh.eLbhX59K && this.zDWsfFRp == jqavh.zDWsfFRp) ? false : true;
    }

    public final N1vNRFSd zDWsfFRp() {
        int i10 = this.eLbhX59K;
        int i11 = this.zDWsfFRp;
        if (i10 < i11) {
            return N1vNRFSd.NOT_CROSSED;
        }
        return i10 > i11 ? N1vNRFSd.CROSSED : N1vNRFSd.COLLAPSED;
    }

    public final androidx.compose.ui.text.style.HicDZW zPJpxWz() {
        return H8UuVVi.aXYSYCVY(this.osx7Pl0E, this.eLbhX59K);
    }
}
