package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class S104V {
    public final int[] aXYSYCVY;
    public boolean dUI84;
    public final int eLbhX59K;
    public final Xad7syi eszJ2B0a;
    public final int ivfTYNl;
    public int oZ7qYn;
    public HashMap osx7Pl0E;
    public int q1ORKN;
    public final ZQB7k qLLw0g;
    public int rjljd6i;
    public int uTIfLNK0;
    public int uYRSwDm;
    public boolean yxejkub;
    public final Object[] zDWsfFRp;
    public int zPJpxWz;

    public S104V(Xad7syi xad7syi) {
        this.eszJ2B0a = xad7syi;
        this.aXYSYCVY = xad7syi.egsKh();
        int iCeTXybVl = xad7syi.ceTXybVl();
        this.eLbhX59K = iCeTXybVl;
        this.zDWsfFRp = xad7syi.d3penA();
        this.ivfTYNl = xad7syi.myMyVU();
        this.rjljd6i = iCeTXybVl;
        this.zPJpxWz = -1;
        this.qLLw0g = new ZQB7k();
    }

    public final Object aNB31q(int[] iArr, int i10) {
        if (DuA2vx.myMyVU(iArr, i10)) {
            return this.zDWsfFRp[DuA2vx.rrOpSI(iArr, i10)];
        }
        return null;
    }

    public final Object aXYSYCVY(int[] iArr, int i10) {
        return DuA2vx.d3penA(iArr, i10) ? this.zDWsfFRp[DuA2vx.nyeBEo(iArr, i10)] : SFMiYa.eszJ2B0a.eszJ2B0a();
    }

    public final int bsO5Vo() {
        int i10 = this.zPJpxWz;
        if (i10 >= 0) {
            return DuA2vx.sVizei(this.aXYSYCVY, i10);
        }
        return 0;
    }

    public final int c1pvtY() {
        return this.eLbhX59K;
    }

    public final boolean ceTXybVl() {
        return DuA2vx.ydGaB1bU(this.aXYSYCVY, this.oZ7qYn);
    }

    public final boolean d3penA(int i10) {
        return DuA2vx.ydGaB1bU(this.aXYSYCVY, i10);
    }

    public final void dUI84() {
        if (this.q1ORKN == 0) {
            if (!(this.oZ7qYn == this.rjljd6i)) {
                Gyx10a.rtsRj("endGroup() not called at the end of a group");
            }
            int iHOK23P5 = DuA2vx.hOK23P5(this.aXYSYCVY, this.zPJpxWz);
            this.zPJpxWz = iHOK23P5;
            this.rjljd6i = iHOK23P5 < 0 ? this.eLbhX59K : DuA2vx.ceTXybVl(this.aXYSYCVY, iHOK23P5) + iHOK23P5;
            int iRjljd6i = this.qLLw0g.rjljd6i();
            if (iRjljd6i < 0) {
                this.uTIfLNK0 = 0;
                this.uYRSwDm = 0;
            } else {
                this.uTIfLNK0 = iRjljd6i;
                this.uYRSwDm = iHOK23P5 >= this.eLbhX59K - 1 ? this.ivfTYNl : DuA2vx.fk0tr(this.aXYSYCVY, iHOK23P5 + 1);
            }
        }
    }

    public final Xad7syi eImdmIyv() {
        return this.eszJ2B0a;
    }

    public final void eLbhX59K() {
        this.q1ORKN++;
    }

    public final Object eTQUrp(int i10) {
        return nyeBEo(this.oZ7qYn, i10);
    }

    public final boolean egsKh() {
        return oyaOvpOs() || this.oZ7qYn == this.rjljd6i;
    }

    public final LNd998w eszJ2B0a(int i10) {
        ArrayList arrayListNyeBEo = this.eszJ2B0a.nyeBEo();
        int iYiLiUsMh = DuA2vx.yiLiUsMh(arrayListNyeBEo, i10, this.eLbhX59K);
        if (iYiLiUsMh >= 0) {
            return (LNd998w) arrayListNyeBEo.get(iYiLiUsMh);
        }
        LNd998w lNd998w = new LNd998w(i10);
        arrayListNyeBEo.add(-(iYiLiUsMh + 1), lNd998w);
        return lNd998w;
    }

    public final Object f4bPf() {
        int i10;
        if (this.q1ORKN > 0 || (i10 = this.uTIfLNK0) >= this.uYRSwDm) {
            this.yxejkub = false;
            return SFMiYa.eszJ2B0a.eszJ2B0a();
        }
        this.yxejkub = true;
        Object[] objArr = this.zDWsfFRp;
        this.uTIfLNK0 = i10 + 1;
        return objArr[i10];
    }

    public final int fIz14cTt(int i10) {
        return DuA2vx.hOK23P5(this.aXYSYCVY, i10);
    }

    public final boolean fk0tr(int i10) {
        return DuA2vx.f4bPf(this.aXYSYCVY, i10);
    }

    public final int gA0EO(int i10) {
        return DuA2vx.ceTXybVl(this.aXYSYCVY, i10);
    }

    public final void gOqrBax() {
        if (this.q1ORKN <= 0) {
            if (!DuA2vx.ydGaB1bU(this.aXYSYCVY, this.oZ7qYn)) {
                CpUzy.eszJ2B0a("Expected a node group");
            }
            yiLiUsMh();
        }
    }

    public final void hOK23P5() {
        if (!(this.q1ORKN == 0)) {
            Gyx10a.rtsRj("Cannot skip the enclosing group while in an empty region");
        }
        this.oZ7qYn = this.rjljd6i;
        this.uTIfLNK0 = 0;
        this.uYRSwDm = 0;
    }

    public final boolean ivfTYNl(int i10) {
        return DuA2vx.jdF33N(this.aXYSYCVY, i10);
    }

    public final boolean jAM6dcNA() {
        return this.yxejkub;
    }

    public final Object jdF33N(int i10) {
        return aNB31q(this.aXYSYCVY, i10);
    }

    public final void m7KrVcu(int i10) {
        int iCeTXybVl = DuA2vx.ceTXybVl(this.aXYSYCVY, i10) + i10;
        int i11 = this.oZ7qYn;
        if (!(i11 >= i10 && i11 <= iCeTXybVl)) {
            Gyx10a.rtsRj("Index " + i10 + " is not a parent of " + i11);
        }
        this.zPJpxWz = i10;
        this.rjljd6i = iCeTXybVl;
        this.uTIfLNK0 = 0;
        this.uYRSwDm = 0;
    }

    public final Object mK94T(int i10) {
        return aXYSYCVY(this.aXYSYCVY, i10);
    }

    public final int mTWLV() {
        return DuA2vx.ceTXybVl(this.aXYSYCVY, this.oZ7qYn);
    }

    public final Object myMyVU(int i10) {
        if (DuA2vx.ydGaB1bU(this.aXYSYCVY, i10)) {
            return sgXstV(this.aXYSYCVY, i10);
        }
        return null;
    }

    public final int n84TFkA9() {
        return this.zPJpxWz;
    }

    public final Object nyeBEo(int i10, int i11) {
        int iGOqrBax = DuA2vx.gOqrBax(this.aXYSYCVY, i10);
        int i12 = i10 + 1;
        int i13 = iGOqrBax + i11;
        return i13 < (i12 < this.eLbhX59K ? DuA2vx.fk0tr(this.aXYSYCVY, i12) : this.ivfTYNl) ? this.zDWsfFRp[i13] : SFMiYa.eszJ2B0a.eszJ2B0a();
    }

    public final List oZ7qYn() {
        ArrayList arrayList = new ArrayList();
        if (this.q1ORKN <= 0) {
            int i10 = 0;
            int iCeTXybVl = this.oZ7qYn;
            while (true) {
                int i11 = i10;
                if (iCeTXybVl >= this.rjljd6i) {
                    break;
                }
                i10 = i11 + 1;
                arrayList.add(new B7egvu(DuA2vx.aNB31q(this.aXYSYCVY, iCeTXybVl), aNB31q(this.aXYSYCVY, iCeTXybVl), iCeTXybVl, DuA2vx.ydGaB1bU(this.aXYSYCVY, iCeTXybVl) ? 1 : DuA2vx.sVizei(this.aXYSYCVY, iCeTXybVl), i11));
                iCeTXybVl += DuA2vx.ceTXybVl(this.aXYSYCVY, iCeTXybVl);
            }
        }
        return arrayList;
    }

    public final void osx7Pl0E() {
        if (!(this.q1ORKN > 0)) {
            CpUzy.eszJ2B0a("Unbalanced begin/end empty");
        }
        this.q1ORKN--;
    }

    public final boolean oyaOvpOs() {
        return this.q1ORKN > 0;
    }

    public final Object q1ORKN() {
        int i10 = this.oZ7qYn;
        if (i10 < this.rjljd6i) {
            return aXYSYCVY(this.aXYSYCVY, i10);
        }
        return 0;
    }

    public final int qLLw0g() {
        return this.oZ7qYn;
    }

    public final int rJCQt16() {
        return this.uTIfLNK0 - DuA2vx.gOqrBax(this.aXYSYCVY, this.zPJpxWz);
    }

    public final boolean rjljd6i() {
        return this.dUI84;
    }

    public final int rrOpSI() {
        if (!(this.q1ORKN == 0)) {
            Gyx10a.rtsRj("Cannot skip while in an empty region");
        }
        int iSVizei = DuA2vx.ydGaB1bU(this.aXYSYCVY, this.oZ7qYn) ? 1 : DuA2vx.sVizei(this.aXYSYCVY, this.oZ7qYn);
        int i10 = this.oZ7qYn;
        this.oZ7qYn = i10 + DuA2vx.ceTXybVl(this.aXYSYCVY, i10);
        return iSVizei;
    }

    public final boolean rtsRj() {
        int i10 = this.oZ7qYn;
        return i10 < this.rjljd6i && DuA2vx.myMyVU(this.aXYSYCVY, i10);
    }

    public final int sMxPLer() {
        return this.uYRSwDm - this.uTIfLNK0;
    }

    public final void sVizei(int i10) {
        if (!(this.q1ORKN == 0)) {
            Gyx10a.rtsRj("Cannot reposition while in an empty region");
        }
        this.oZ7qYn = i10;
        int iHOK23P5 = i10 < this.eLbhX59K ? DuA2vx.hOK23P5(this.aXYSYCVY, i10) : -1;
        this.zPJpxWz = iHOK23P5;
        if (iHOK23P5 < 0) {
            this.rjljd6i = this.eLbhX59K;
        } else {
            this.rjljd6i = iHOK23P5 + DuA2vx.ceTXybVl(this.aXYSYCVY, iHOK23P5);
        }
        this.uTIfLNK0 = 0;
        this.uYRSwDm = 0;
    }

    public final Object sgXstV(int[] iArr, int i10) {
        return DuA2vx.ydGaB1bU(iArr, i10) ? this.zDWsfFRp[DuA2vx.m7KrVcu(iArr, i10)] : SFMiYa.eszJ2B0a.eszJ2B0a();
    }

    public String toString() {
        return "SlotReader(current=" + this.oZ7qYn + ", key=" + uYRSwDm() + ", parent=" + this.zPJpxWz + ", end=" + this.rjljd6i + ')';
    }

    public final int uTIfLNK0() {
        return this.rjljd6i;
    }

    public final int uYRSwDm() {
        int i10 = this.oZ7qYn;
        if (i10 < this.rjljd6i) {
            return DuA2vx.aNB31q(this.aXYSYCVY, i10);
        }
        return 0;
    }

    public final int wtGiK9b(int i10) {
        return DuA2vx.aNB31q(this.aXYSYCVY, i10);
    }

    public final int ydGaB1bU(int i10) {
        return DuA2vx.sVizei(this.aXYSYCVY, i10);
    }

    public final void yiLiUsMh() {
        if (this.q1ORKN <= 0) {
            int i10 = this.zPJpxWz;
            int i11 = this.oZ7qYn;
            if (!(DuA2vx.hOK23P5(this.aXYSYCVY, i11) == i10)) {
                CpUzy.eszJ2B0a("Invalid slot table detected");
            }
            HashMap map = this.osx7Pl0E;
            if (map != null) {
            }
            ZQB7k zQB7k = this.qLLw0g;
            int i12 = this.uTIfLNK0;
            int i13 = this.uYRSwDm;
            if (i12 == 0 && i13 == 0) {
                zQB7k.zPJpxWz(-1);
            } else {
                zQB7k.zPJpxWz(i12);
            }
            this.zPJpxWz = i11;
            this.rjljd6i = DuA2vx.ceTXybVl(this.aXYSYCVY, i11) + i11;
            int i14 = i11 + 1;
            this.oZ7qYn = i14;
            this.uTIfLNK0 = DuA2vx.gOqrBax(this.aXYSYCVY, i11);
            this.uYRSwDm = i11 >= this.eLbhX59K - 1 ? this.ivfTYNl : DuA2vx.fk0tr(this.aXYSYCVY, i14);
        }
    }

    public final Object yxejkub() {
        int i10 = this.oZ7qYn;
        if (i10 < this.rjljd6i) {
            return aNB31q(this.aXYSYCVY, i10);
        }
        return null;
    }

    public final boolean z3luKc(int i10) {
        return DuA2vx.myMyVU(this.aXYSYCVY, i10);
    }

    public final void zDWsfFRp() {
        this.dUI84 = true;
        this.eszJ2B0a.yxejkub(this, this.osx7Pl0E);
    }

    public final int zPJpxWz() {
        return this.rjljd6i;
    }
}
