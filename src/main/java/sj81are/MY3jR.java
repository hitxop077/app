package sj81are;

import android.graphics.Bitmap;
import ce98vs.W7Cnq5;
import ce98vs.XbU7b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends XbU7b {
    public Inflater jAM6dcNA;
    public final ZKBAd mTWLV;
    public final C2246MY3jR rJCQt16;
    public final ZKBAd yxejkub;

    /* JADX INFO: renamed from: sj81are.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2246MY3jR {
        public int dUI84;
        public boolean eLbhX59K;
        public int ivfTYNl;
        public int oZ7qYn;
        public int osx7Pl0E;
        public int rjljd6i;
        public int zDWsfFRp;
        public final ZKBAd eszJ2B0a = new ZKBAd();
        public final int[] aXYSYCVY = new int[256];

        public final void dUI84(ZKBAd zKBAd, int i10) {
            if (i10 % 5 != 2) {
                return;
            }
            zKBAd.sVizei(2);
            Arrays.fill(this.aXYSYCVY, 0);
            int i11 = i10 / 5;
            for (int i12 = 0; i12 < i11; i12++) {
                int iJdF33N = zKBAd.jdF33N();
                int iJdF33N2 = zKBAd.jdF33N();
                int iJdF33N3 = zKBAd.jdF33N();
                int iJdF33N4 = zKBAd.jdF33N();
                double d10 = iJdF33N2;
                double d11 = iJdF33N3 - 128;
                double d12 = iJdF33N4 - 128;
                this.aXYSYCVY[iJdF33N] = (YcaGN.mTWLV((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255) << 8) | (zKBAd.jdF33N() << 24) | (YcaGN.mTWLV((int) ((1.402d * d11) + d10), 0, 255) << 16) | YcaGN.mTWLV((int) (d10 + (d12 * 1.772d)), 0, 255);
            }
            this.eLbhX59K = true;
        }

        public final void ivfTYNl(ZKBAd zKBAd, int i10) {
            int iZ3luKc;
            if (i10 < 4) {
                return;
            }
            zKBAd.sVizei(3);
            int i11 = i10 - 4;
            if ((zKBAd.jdF33N() & 128) != 0) {
                if (i11 < 7 || (iZ3luKc = zKBAd.z3luKc()) < 4) {
                    return;
                }
                this.oZ7qYn = zKBAd.d3penA();
                this.rjljd6i = zKBAd.d3penA();
                this.eszJ2B0a.myMyVU(iZ3luKc - 4);
                i11 = i10 - 11;
            }
            int iIvfTYNl = this.eszJ2B0a.ivfTYNl();
            int iOsx7Pl0E = this.eszJ2B0a.osx7Pl0E();
            if (iIvfTYNl >= iOsx7Pl0E || i11 <= 0) {
                return;
            }
            int iMin = Math.min(i11, iOsx7Pl0E - iIvfTYNl);
            zKBAd.zPJpxWz(this.eszJ2B0a.zDWsfFRp(), iIvfTYNl, iMin);
            this.eszJ2B0a.fIz14cTt(iIvfTYNl + iMin);
        }

        public void oZ7qYn() {
            this.zDWsfFRp = 0;
            this.ivfTYNl = 0;
            this.osx7Pl0E = 0;
            this.dUI84 = 0;
            this.oZ7qYn = 0;
            this.rjljd6i = 0;
            this.eszJ2B0a.myMyVU(0);
            this.eLbhX59K = false;
        }

        public final void osx7Pl0E(ZKBAd zKBAd, int i10) {
            if (i10 < 19) {
                return;
            }
            this.zDWsfFRp = zKBAd.d3penA();
            this.ivfTYNl = zKBAd.d3penA();
            zKBAd.sVizei(11);
            this.osx7Pl0E = zKBAd.d3penA();
            this.dUI84 = zKBAd.d3penA();
        }

        public ce98vs.AAnYcst zDWsfFRp() {
            int iJdF33N;
            if (this.zDWsfFRp == 0 || this.ivfTYNl == 0 || this.oZ7qYn == 0 || this.rjljd6i == 0 || this.eszJ2B0a.osx7Pl0E() == 0 || this.eszJ2B0a.ivfTYNl() != this.eszJ2B0a.osx7Pl0E() || !this.eLbhX59K) {
                return null;
            }
            this.eszJ2B0a.fIz14cTt(0);
            int i10 = this.oZ7qYn * this.rjljd6i;
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int iJdF33N2 = this.eszJ2B0a.jdF33N();
                if (iJdF33N2 != 0) {
                    iJdF33N = i11 + 1;
                    iArr[i11] = this.aXYSYCVY[iJdF33N2];
                } else {
                    int iJdF33N3 = this.eszJ2B0a.jdF33N();
                    if (iJdF33N3 != 0) {
                        iJdF33N = ((iJdF33N3 & 64) == 0 ? iJdF33N3 & 63 : ((iJdF33N3 & 63) << 8) | this.eszJ2B0a.jdF33N()) + i11;
                        Arrays.fill(iArr, i11, iJdF33N, (iJdF33N3 & 128) == 0 ? 0 : this.aXYSYCVY[this.eszJ2B0a.jdF33N()]);
                    }
                }
                i11 = iJdF33N;
            }
            return new ce98vs.AAnYcst.C0786AAnYcst().osx7Pl0E(Bitmap.createBitmap(iArr, this.oZ7qYn, this.rjljd6i, Bitmap.Config.ARGB_8888)).qLLw0g(this.osx7Pl0E / this.zDWsfFRp).q1ORKN(0).oZ7qYn(this.dUI84 / this.ivfTYNl, 0).rjljd6i(0).uYRSwDm(this.oZ7qYn / this.zDWsfFRp).dUI84(this.rjljd6i / this.ivfTYNl).eszJ2B0a();
        }
    }

    public MY3jR() {
        super("PgsDecoder");
        this.yxejkub = new ZKBAd();
        this.mTWLV = new ZKBAd();
        this.rJCQt16 = new C2246MY3jR();
    }

    public static ce98vs.AAnYcst wtGiK9b(ZKBAd zKBAd, C2246MY3jR c2246MY3jR) {
        int iOsx7Pl0E = zKBAd.osx7Pl0E();
        int iJdF33N = zKBAd.jdF33N();
        int iD3penA = zKBAd.d3penA();
        int iIvfTYNl = zKBAd.ivfTYNl() + iD3penA;
        ce98vs.AAnYcst aAnYcstZDWsfFRp = null;
        if (iIvfTYNl > iOsx7Pl0E) {
            zKBAd.fIz14cTt(iOsx7Pl0E);
            return null;
        }
        if (iJdF33N != 128) {
            switch (iJdF33N) {
                case 20:
                    c2246MY3jR.dUI84(zKBAd, iD3penA);
                    break;
                case 21:
                    c2246MY3jR.ivfTYNl(zKBAd, iD3penA);
                    break;
                case 22:
                    c2246MY3jR.osx7Pl0E(zKBAd, iD3penA);
                    break;
            }
        } else {
            aAnYcstZDWsfFRp = c2246MY3jR.zDWsfFRp();
            c2246MY3jR.oZ7qYn();
        }
        zKBAd.fIz14cTt(iIvfTYNl);
        return aAnYcstZDWsfFRp;
    }

    @Override // ce98vs.XbU7b
    public W7Cnq5 mK94T(byte[] bArr, int i10, boolean z10) {
        this.yxejkub.ydGaB1bU(bArr, i10);
        nyeBEo(this.yxejkub);
        this.rJCQt16.oZ7qYn();
        ArrayList arrayList = new ArrayList();
        while (this.yxejkub.eszJ2B0a() >= 3) {
            ce98vs.AAnYcst aAnYcstWtGiK9b = wtGiK9b(this.yxejkub, this.rJCQt16);
            if (aAnYcstWtGiK9b != null) {
                arrayList.add(aAnYcstWtGiK9b);
            }
        }
        return new AAnYcst(Collections.unmodifiableList(arrayList));
    }

    public final void nyeBEo(ZKBAd zKBAd) {
        if (zKBAd.eszJ2B0a() <= 0 || zKBAd.oZ7qYn() != 120) {
            return;
        }
        if (this.jAM6dcNA == null) {
            this.jAM6dcNA = new Inflater();
        }
        if (YcaGN.qCP0O(zKBAd, this.mTWLV, this.jAM6dcNA)) {
            zKBAd.ydGaB1bU(this.mTWLV.zDWsfFRp(), this.mTWLV.osx7Pl0E());
        }
    }
}
