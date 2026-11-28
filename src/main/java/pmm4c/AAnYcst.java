package pmm4c;

import androidx.compose.runtime.B7jyquGm;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.Kb9URZ;
import androidx.compose.runtime.NUIvmoc;
import androidx.compose.runtime.O5Z56VT6;
import androidx.compose.runtime.ROakya;
import androidx.compose.runtime.S104V;
import androidx.compose.runtime.U080F;
import androidx.compose.runtime.VaiTyLF;
import androidx.compose.runtime.Xad7syi;
import androidx.compose.runtime.ZQB7k;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public static final MY3jR uTIfLNK0 = new MY3jR(null);
    public static final int uYRSwDm = 8;
    public pmm4c.MY3jR aXYSYCVY;
    public int dUI84;
    public boolean eLbhX59K;
    public final U080F eszJ2B0a;
    public int osx7Pl0E;
    public int q1ORKN;
    public final ZQB7k zDWsfFRp = new ZQB7k();
    public boolean ivfTYNl = true;
    public Kb9URZ oZ7qYn = new Kb9URZ();
    public int rjljd6i = -1;
    public int zPJpxWz = -1;
    public int qLLw0g = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(U080F u080f, pmm4c.MY3jR mY3jR) {
        this.eszJ2B0a = u080f;
        this.aXYSYCVY = mY3jR;
    }

    public static /* synthetic */ void ceTXybVl(AAnYcst aAnYcst, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        aAnYcst.egsKh(z10);
    }

    public static /* synthetic */ void gA0EO(AAnYcst aAnYcst, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        aAnYcst.jdF33N(z10);
    }

    public final void aNB31q(int i10, int i11) {
        if (i11 > 0) {
            if (!(i10 >= 0)) {
                Gyx10a.rtsRj("Invalid remove index " + i10);
            }
            if (this.rjljd6i == i10) {
                this.q1ORKN += i11;
                return;
            }
            z3luKc();
            this.rjljd6i = i10;
            this.q1ORKN = i11;
        }
    }

    public final void aXYSYCVY(List list, androidx.compose.runtime.internal.LNd998w lNd998w) {
        this.aXYSYCVY.dUI84(list, lNd998w);
    }

    public final void akPTh9t(Object obj) {
        eTQUrp();
        this.aXYSYCVY.egsKh(obj);
    }

    public final void bsO5Vo(Object obj) {
        z3luKc();
        this.oZ7qYn.oZ7qYn(obj);
    }

    public final void bzHsCEa(Object obj, androidx.compose.runtime.LNd998w lNd998w, int i10) {
        this.aXYSYCVY.wtGiK9b(obj, lNd998w, i10);
    }

    public final void c1pvtY(int i10) {
        this.osx7Pl0E += i10 - rJCQt16().qLLw0g();
    }

    public final void d3penA(int i10, int i11) {
        eTQUrp();
        this.aXYSYCVY.c1pvtY(i10, i11);
    }

    public final void dUI84() {
        int iN84TFkA9 = rJCQt16().n84TFkA9();
        if (!(this.zDWsfFRp.oZ7qYn(-1) <= iN84TFkA9)) {
            Gyx10a.rtsRj("Missed recording an endGroup");
        }
        if (this.zDWsfFRp.oZ7qYn(-1) == iN84TFkA9) {
            gA0EO(this, false, 1, null);
            this.zDWsfFRp.rjljd6i();
            this.aXYSYCVY.uTIfLNK0();
        }
    }

    public final void eImdmIyv(int i10) {
        this.osx7Pl0E = i10;
    }

    public final void eLbhX59K(VaiTyLF vaiTyLF, O5Z56VT6 o5z56vt6, ROakya rOakya, ROakya rOakya2) {
        this.aXYSYCVY.oZ7qYn(vaiTyLF, o5z56vt6, rOakya, rOakya2);
    }

    public final void eTQUrp() {
        nyeBEo();
    }

    public final void egsKh(boolean z10) {
        int iN84TFkA9 = z10 ? rJCQt16().n84TFkA9() : rJCQt16().qLLw0g();
        int i10 = iN84TFkA9 - this.osx7Pl0E;
        if (!(i10 >= 0)) {
            Gyx10a.rtsRj("Tried to seek backward");
        }
        if (i10 > 0) {
            this.aXYSYCVY.ivfTYNl(i10);
            this.osx7Pl0E = iN84TFkA9;
        }
    }

    public final void eszJ2B0a(androidx.compose.runtime.LNd998w lNd998w, Object obj) {
        this.aXYSYCVY.osx7Pl0E(lNd998w, obj);
    }

    public final void f4bPf() {
        S104V s104vRJCQt16;
        int iN84TFkA9;
        if (rJCQt16().c1pvtY() <= 0 || this.zDWsfFRp.oZ7qYn(-2) == (iN84TFkA9 = (s104vRJCQt16 = rJCQt16()).n84TFkA9())) {
            return;
        }
        q1ORKN();
        if (iN84TFkA9 > 0) {
            androidx.compose.runtime.LNd998w lNd998wEszJ2B0a = s104vRJCQt16.eszJ2B0a(iN84TFkA9);
            this.zDWsfFRp.zPJpxWz(iN84TFkA9);
            qLLw0g(lNd998wEszJ2B0a);
        }
    }

    public final void fIz14cTt() {
        this.aXYSYCVY.eImdmIyv();
    }

    public final void fk0tr(int i10, int i11, int i12) {
        eTQUrp();
        this.aXYSYCVY.n84TFkA9(i10, i11, i12);
    }

    public final void gOqrBax(int i10) {
        if (i10 > 0) {
            wtGiK9b();
            this.aXYSYCVY.nyeBEo(i10);
        }
    }

    public final void hOK23P5(Function0 function0) {
        this.aXYSYCVY.mK94T(function0);
    }

    public final void ivfTYNl(androidx.compose.runtime.internal.LNd998w lNd998w, androidx.compose.runtime.LNd998w lNd998w2) {
        nyeBEo();
        this.aXYSYCVY.zPJpxWz(lNd998w, lNd998w2);
    }

    public final void jAM6dcNA(pmm4c.MY3jR mY3jR, androidx.compose.runtime.internal.LNd998w lNd998w) {
        this.aXYSYCVY.rJCQt16(mY3jR, lNd998w);
    }

    public final void jNLC3lHE(Object obj) {
        gA0EO(this, false, 1, null);
        this.aXYSYCVY.jdF33N(obj);
    }

    public final void jdF33N(boolean z10) {
        egsKh(z10);
    }

    public final void kOOHmYh(Object obj, Function2 function2) {
        eTQUrp();
        this.aXYSYCVY.gA0EO(obj, function2);
    }

    public final void m7KrVcu(pmm4c.MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR;
    }

    public final void mK94T() {
        z3luKc();
        if (this.oZ7qYn.zDWsfFRp()) {
            this.oZ7qYn.dUI84();
        } else {
            this.dUI84++;
        }
    }

    public final boolean mTWLV() {
        return rJCQt16().n84TFkA9() - this.osx7Pl0E < 0;
    }

    public final void myMyVU() {
        nyeBEo();
        if (this.eLbhX59K) {
            yiLiUsMh();
            zPJpxWz();
        }
    }

    public final void n84TFkA9(int i10) {
        wtGiK9b();
        this.aXYSYCVY.oyaOvpOs(i10);
    }

    public final void nyeBEo() {
        int i10 = this.dUI84;
        if (i10 > 0) {
            this.aXYSYCVY.z3luKc(i10);
            this.dUI84 = 0;
        }
        if (this.oZ7qYn.zDWsfFRp()) {
            this.aXYSYCVY.qLLw0g(this.oZ7qYn.rjljd6i());
            this.oZ7qYn.eszJ2B0a();
        }
    }

    public final void oZ7qYn() {
        this.aXYSYCVY.uYRSwDm();
        this.osx7Pl0E = 0;
    }

    public final void osx7Pl0E(Function1 function1, NUIvmoc nUIvmoc) {
        this.aXYSYCVY.q1ORKN(function1, nUIvmoc);
    }

    public final void oyaOvpOs(androidx.compose.runtime.LNd998w lNd998w, Xad7syi xad7syi, RFQ3AA8 rfq3aa8) {
        nyeBEo();
        wtGiK9b();
        z3luKc();
        this.aXYSYCVY.rtsRj(lNd998w, xad7syi, rfq3aa8);
    }

    public final void q1ORKN() {
        if (this.eLbhX59K || !this.ivfTYNl) {
            return;
        }
        gA0EO(this, false, 1, null);
        this.aXYSYCVY.mTWLV();
        this.eLbhX59K = true;
    }

    public final void qLLw0g(androidx.compose.runtime.LNd998w lNd998w) {
        gA0EO(this, false, 1, null);
        this.aXYSYCVY.yxejkub(lNd998w);
        this.eLbhX59K = true;
    }

    public final S104V rJCQt16() {
        return this.eszJ2B0a.o2Yc6s8();
    }

    public final void rjljd6i() {
        z3luKc();
    }

    public final void rrOpSI(boolean z10) {
        this.ivfTYNl = z10;
    }

    public final void rtsRj(androidx.compose.runtime.LNd998w lNd998w, Xad7syi xad7syi) {
        nyeBEo();
        wtGiK9b();
        z3luKc();
        this.aXYSYCVY.jAM6dcNA(lNd998w, xad7syi);
    }

    public final void sMxPLer(int i10, int i11, int i12) {
        if (i12 > 0) {
            int i13 = this.q1ORKN;
            if (i13 > 0 && this.zPJpxWz == i10 - i13 && this.qLLw0g == i11 - i13) {
                this.q1ORKN = i13 + i12;
                return;
            }
            z3luKc();
            this.zPJpxWz = i10;
            this.qLLw0g = i11;
            this.q1ORKN = i12;
        }
    }

    public final void sVizei() {
        this.eLbhX59K = false;
        this.zDWsfFRp.eszJ2B0a();
        this.osx7Pl0E = 0;
    }

    public final void sgXstV(B7jyquGm b7jyquGm) {
        this.aXYSYCVY.bsO5Vo(b7jyquGm);
    }

    public final void uTIfLNK0() {
        nyeBEo();
        if (this.zDWsfFRp.zDWsfFRp()) {
            return;
        }
        Gyx10a.rtsRj("Missed recording an endGroup()");
    }

    public final pmm4c.MY3jR uYRSwDm() {
        return this.aXYSYCVY;
    }

    public final void wZvYQ(Object obj, int i10) {
        jdF33N(true);
        this.aXYSYCVY.fk0tr(obj, i10);
    }

    public final void wtGiK9b() {
        ceTXybVl(this, false, 1, null);
        f4bPf();
    }

    public final void ydGaB1bU() {
        wtGiK9b();
        this.aXYSYCVY.sMxPLer();
        this.osx7Pl0E += rJCQt16().mTWLV();
    }

    public final void yiLiUsMh() {
        this.aXYSYCVY.eTQUrp();
    }

    public final boolean yxejkub() {
        return this.ivfTYNl;
    }

    public final void z3luKc() {
        int i10 = this.q1ORKN;
        if (i10 > 0) {
            int i11 = this.rjljd6i;
            if (i11 >= 0) {
                d3penA(i11, i10);
                this.rjljd6i = -1;
            } else {
                fk0tr(this.qLLw0g, this.zPJpxWz, i10);
                this.zPJpxWz = -1;
                this.qLLw0g = -1;
            }
            this.q1ORKN = 0;
        }
    }

    public final void zDWsfFRp() {
        gA0EO(this, false, 1, null);
        this.aXYSYCVY.rjljd6i();
    }

    public final void zPJpxWz() {
        if (this.eLbhX59K) {
            gA0EO(this, false, 1, null);
            gA0EO(this, false, 1, null);
            this.aXYSYCVY.uTIfLNK0();
            this.eLbhX59K = false;
        }
    }
}
