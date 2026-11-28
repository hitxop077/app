package f3xyot;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.FsJiNjAN;
import com.airbnb.lottie.QChIE25g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class VI3TfJlk implements N1vNRFSd, VVpVRy, JQAVH, bdf11f7.MY3jR.AAnYcst, Lx1jI {
    public final bdf11f7.MY3jR dUI84;
    public final QChIE25g eLbhX59K;
    public final String ivfTYNl;
    public final bdf11f7.MY3jR oZ7qYn;
    public final boolean osx7Pl0E;
    public final bdf11f7.VI3TfJlk rjljd6i;
    public final qj7xas.AAnYcst zDWsfFRp;
    public LNd998w zPJpxWz;
    public final Matrix eszJ2B0a = new Matrix();
    public final Path aXYSYCVY = new Path();

    public VI3TfJlk(QChIE25g qChIE25g, qj7xas.AAnYcst aAnYcst, gvghbx0k.VVpVRy vVpVRy) {
        this.eLbhX59K = qChIE25g;
        this.zDWsfFRp = aAnYcst;
        this.ivfTYNl = vVpVRy.eLbhX59K();
        this.osx7Pl0E = vVpVRy.osx7Pl0E();
        bdf11f7.LNd998w lNd998wEszJ2B0a = vVpVRy.aXYSYCVY().eszJ2B0a();
        this.dUI84 = lNd998wEszJ2B0a;
        aAnYcst.rjljd6i(lNd998wEszJ2B0a);
        lNd998wEszJ2B0a.eszJ2B0a(this);
        bdf11f7.LNd998w lNd998wEszJ2B0a2 = vVpVRy.zDWsfFRp().eszJ2B0a();
        this.oZ7qYn = lNd998wEszJ2B0a2;
        aAnYcst.rjljd6i(lNd998wEszJ2B0a2);
        lNd998wEszJ2B0a2.eszJ2B0a(this);
        bdf11f7.VI3TfJlk vI3TfJlkAXYSYCVY = vVpVRy.ivfTYNl().aXYSYCVY();
        this.rjljd6i = vI3TfJlkAXYSYCVY;
        vI3TfJlkAXYSYCVY.eszJ2B0a(aAnYcst);
        vI3TfJlkAXYSYCVY.aXYSYCVY(this);
    }

    @Override // f3xyot.N1vNRFSd
    public void aXYSYCVY(RectF rectF, Matrix matrix, boolean z10) {
        this.zPJpxWz.aXYSYCVY(rectF, matrix, z10);
    }

    @Override // f3xyot.RFQ3AA8
    public void dUI84(List list, List list2) {
        this.zPJpxWz.dUI84(list, list2);
    }

    @Override // h7sblt.XbU7b
    public void eLbhX59K(h7sblt.N1vNRFSd n1vNRFSd, int i10, List list, h7sblt.N1vNRFSd n1vNRFSd2) {
        j05nfv3.Lx1jI.qLLw0g(n1vNRFSd, i10, list, n1vNRFSd2, this);
        for (int i11 = 0; i11 < this.zPJpxWz.zPJpxWz().size(); i11++) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.zPJpxWz.zPJpxWz().get(i11);
            if (rfq3aa8 instanceof Lx1jI) {
                j05nfv3.Lx1jI.qLLw0g(n1vNRFSd, i10, list, n1vNRFSd2, (Lx1jI) rfq3aa8);
            }
        }
    }

    @Override // h7sblt.XbU7b
    public void eszJ2B0a(Object obj, j87p84j.RFQ3AA8 rfq3aa8) {
        if (this.rjljd6i.eLbhX59K(obj, rfq3aa8)) {
            return;
        }
        if (obj == FsJiNjAN.n84TFkA9) {
            this.dUI84.yxejkub(rfq3aa8);
        } else if (obj == FsJiNjAN.bsO5Vo) {
            this.oZ7qYn.yxejkub(rfq3aa8);
        }
    }

    @Override // f3xyot.RFQ3AA8
    public String getName() {
        return this.ivfTYNl;
    }

    @Override // f3xyot.VVpVRy
    public Path getPath() {
        Path path = this.zPJpxWz.getPath();
        this.aXYSYCVY.reset();
        float fFloatValue = ((Float) this.dUI84.oZ7qYn()).floatValue();
        float fFloatValue2 = ((Float) this.oZ7qYn.oZ7qYn()).floatValue();
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            this.eszJ2B0a.set(this.rjljd6i.dUI84(i10 + fFloatValue2));
            this.aXYSYCVY.addPath(path, this.eszJ2B0a);
        }
        return this.aXYSYCVY;
    }

    @Override // f3xyot.N1vNRFSd
    public void ivfTYNl(Canvas canvas, Matrix matrix, int i10) {
        float fFloatValue = ((Float) this.dUI84.oZ7qYn()).floatValue();
        float fFloatValue2 = ((Float) this.oZ7qYn.oZ7qYn()).floatValue();
        float fFloatValue3 = ((Float) this.rjljd6i.rjljd6i().oZ7qYn()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) this.rjljd6i.ivfTYNl().oZ7qYn()).floatValue() / 100.0f;
        for (int i11 = ((int) fFloatValue) - 1; i11 >= 0; i11--) {
            this.eszJ2B0a.set(matrix);
            float f10 = i11;
            this.eszJ2B0a.preConcat(this.rjljd6i.dUI84(f10 + fFloatValue2));
            this.zPJpxWz.ivfTYNl(canvas, this.eszJ2B0a, (int) (i10 * j05nfv3.Lx1jI.rjljd6i(fFloatValue3, fFloatValue4, f10 / fFloatValue)));
        }
    }

    @Override // bdf11f7.MY3jR.AAnYcst
    public void osx7Pl0E() {
        this.eLbhX59K.invalidateSelf();
    }

    @Override // f3xyot.JQAVH
    public void zDWsfFRp(ListIterator listIterator) {
        if (this.zPJpxWz != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((RFQ3AA8) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.zPJpxWz = new LNd998w(this.eLbhX59K, this.zDWsfFRp, "Repeater", this.osx7Pl0E, arrayList, null);
    }
}
