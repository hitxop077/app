package p269io.ktor.http.cio;

import java.io.IOException;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import p439oa.HicDZW;
import p439oa.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    public int aXYSYCVY;
    public int eLbhX59K;
    public final LNd998w eszJ2B0a;
    public AAnYcst zDWsfFRp;

    public RFQ3AA8(LNd998w builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.eszJ2B0a = builder;
        this.zDWsfFRp = (AAnYcst) LNd998w.aXYSYCVY.nTsRtF9();
    }

    public final boolean aXYSYCVY(CharSequence charSequence, int i10) {
        return HicDZW.ivfTYNl(this.eszJ2B0a, this.zDWsfFRp.eLbhX59K(i10 + 1), this.zDWsfFRp.eLbhX59K(i10 + 2), charSequence);
    }

    public final void dUI84() {
        int i10 = this.aXYSYCVY;
        AAnYcst aAnYcst = this.zDWsfFRp;
        this.aXYSYCVY = 0;
        this.eLbhX59K = (this.eLbhX59K * 2) | 128;
        AAnYcst aAnYcst2 = (AAnYcst) LNd998w.aXYSYCVY.nTsRtF9();
        aAnYcst2.ivfTYNl((aAnYcst.aXYSYCVY() * 2) | 1);
        this.zDWsfFRp = aAnYcst2;
        Iterator it2 = aAnYcst.zDWsfFRp().iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Number) it2.next()).intValue();
            ivfTYNl(aAnYcst.eLbhX59K(iIntValue + 1), aAnYcst.eLbhX59K(iIntValue + 2), aAnYcst.eLbhX59K(iIntValue + 3), aAnYcst.eLbhX59K(iIntValue + 4));
        }
        LNd998w.aXYSYCVY.nyeBEo(aAnYcst);
        if (i10 != this.aXYSYCVY) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final CharSequence eLbhX59K(int i10) {
        return this.eszJ2B0a.subSequence(this.zDWsfFRp.eLbhX59K(i10 + 1), this.zDWsfFRp.eLbhX59K(i10 + 2));
    }

    public final CharSequence eszJ2B0a(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.aXYSYCVY == 0) {
            return null;
        }
        int iAbs = Math.abs(HicDZW.dUI84(name, 0, 0, 3, null));
        int i10 = this.eLbhX59K;
        while (true) {
            int i11 = iAbs % i10;
            int i12 = i11 * 6;
            if (this.zDWsfFRp.eLbhX59K(i12) == -1) {
                return null;
            }
            if (aXYSYCVY(name, i12)) {
                return rjljd6i(i12);
            }
            iAbs = i11 + 1;
            i10 = this.eLbhX59K;
        }
    }

    public final void ivfTYNl(int i10, int i11, int i12, int i13) {
        int i14;
        if (oZ7qYn()) {
            dUI84();
        }
        int iAbs = Math.abs(HicDZW.osx7Pl0E(this.eszJ2B0a, i10, i11));
        CharSequence charSequenceSubSequence = this.eszJ2B0a.subSequence(i10, i11);
        int i15 = iAbs % this.eLbhX59K;
        int i16 = -1;
        while (true) {
            i14 = i15 * 6;
            if (this.zDWsfFRp.eLbhX59K(i14) == -1) {
                break;
            }
            if (aXYSYCVY(charSequenceSubSequence, i14)) {
                i16 = i15;
            }
            i15 = (i15 + 1) % this.eLbhX59K;
        }
        this.zDWsfFRp.dUI84(i14, iAbs);
        this.zDWsfFRp.dUI84(i14 + 1, i10);
        this.zDWsfFRp.dUI84(i14 + 2, i11);
        this.zDWsfFRp.dUI84(i14 + 3, i12);
        this.zDWsfFRp.dUI84(i14 + 4, i13);
        this.zDWsfFRp.dUI84(i14 + 5, -1);
        if (i16 != -1) {
            this.zDWsfFRp.dUI84((i16 * 6) + 5, i15);
        }
        this.aXYSYCVY++;
    }

    public final boolean oZ7qYn() {
        return ((double) this.aXYSYCVY) >= ((double) this.eLbhX59K) * 0.75d;
    }

    public final void osx7Pl0E() {
        this.aXYSYCVY = 0;
        this.eLbhX59K = 0;
        LNd998w.aXYSYCVY.nyeBEo(this.zDWsfFRp);
        this.zDWsfFRp = (AAnYcst) LNd998w.aXYSYCVY.nTsRtF9();
    }

    public final CharSequence rjljd6i(int i10) {
        return this.eszJ2B0a.subSequence(this.zDWsfFRp.eLbhX59K(i10 + 3), this.zDWsfFRp.eLbhX59K(i10 + 4));
    }

    public String toString() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        LNd998w.eLbhX59K(this, "", sb2);
        return sb2.toString();
    }

    public final Sequence zDWsfFRp() {
        return this.zDWsfFRp.zDWsfFRp();
    }
}
