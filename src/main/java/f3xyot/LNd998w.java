package f3xyot;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.QChIE25g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w implements N1vNRFSd, VVpVRy, bdf11f7.MY3jR.AAnYcst, h7sblt.XbU7b {
    public final RectF aXYSYCVY;
    public final boolean dUI84;
    public final Matrix eLbhX59K;
    public final Paint eszJ2B0a;
    public final RectF ivfTYNl;
    public final List oZ7qYn;
    public final String osx7Pl0E;
    public bdf11f7.VI3TfJlk qLLw0g;
    public final QChIE25g rjljd6i;
    public final Path zDWsfFRp;
    public List zPJpxWz;

    public LNd998w(QChIE25g qChIE25g, qj7xas.AAnYcst aAnYcst, gvghbx0k.Gyx10a gyx10a, com.airbnb.lottie.HicDZW hicDZW) {
        this(qChIE25g, aAnYcst, gyx10a.eLbhX59K(), gyx10a.zDWsfFRp(), zDWsfFRp(qChIE25g, hicDZW, aAnYcst, gyx10a.aXYSYCVY()), rjljd6i(gyx10a.aXYSYCVY()));
    }

    public static ue0wz.SFMiYa rjljd6i(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            gvghbx0k.RFQ3AA8 rfq3aa8 = (gvghbx0k.RFQ3AA8) list.get(i10);
            if (rfq3aa8 instanceof ue0wz.SFMiYa) {
                return (ue0wz.SFMiYa) rfq3aa8;
            }
        }
        return null;
    }

    public static List zDWsfFRp(QChIE25g qChIE25g, com.airbnb.lottie.HicDZW hicDZW, qj7xas.AAnYcst aAnYcst, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            RFQ3AA8 rfq3aa8EszJ2B0a = ((gvghbx0k.RFQ3AA8) list.get(i10)).eszJ2B0a(qChIE25g, hicDZW, aAnYcst);
            if (rfq3aa8EszJ2B0a != null) {
                arrayList.add(rfq3aa8EszJ2B0a);
            }
        }
        return arrayList;
    }

    @Override // f3xyot.N1vNRFSd
    public void aXYSYCVY(RectF rectF, Matrix matrix, boolean z10) {
        this.eLbhX59K.set(matrix);
        bdf11f7.VI3TfJlk vI3TfJlk = this.qLLw0g;
        if (vI3TfJlk != null) {
            this.eLbhX59K.preConcat(vI3TfJlk.osx7Pl0E());
        }
        this.ivfTYNl.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.oZ7qYn.size() - 1; size >= 0; size--) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.oZ7qYn.get(size);
            if (rfq3aa8 instanceof N1vNRFSd) {
                ((N1vNRFSd) rfq3aa8).aXYSYCVY(this.ivfTYNl, this.eLbhX59K, z10);
                rectF.union(this.ivfTYNl);
            }
        }
    }

    @Override // f3xyot.RFQ3AA8
    public void dUI84(List list, List list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.oZ7qYn.size());
        arrayList.addAll(list);
        for (int size = this.oZ7qYn.size() - 1; size >= 0; size--) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.oZ7qYn.get(size);
            rfq3aa8.dUI84(arrayList, this.oZ7qYn.subList(0, size));
            arrayList.add(rfq3aa8);
        }
    }

    @Override // h7sblt.XbU7b
    public void eLbhX59K(h7sblt.N1vNRFSd n1vNRFSd, int i10, List list, h7sblt.N1vNRFSd n1vNRFSd2) {
        if (n1vNRFSd.dUI84(getName(), i10) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                n1vNRFSd2 = n1vNRFSd2.eszJ2B0a(getName());
                if (n1vNRFSd.eLbhX59K(getName(), i10)) {
                    list.add(n1vNRFSd2.rjljd6i(this));
                }
            }
            if (n1vNRFSd.oZ7qYn(getName(), i10)) {
                int iIvfTYNl = i10 + n1vNRFSd.ivfTYNl(getName(), i10);
                for (int i11 = 0; i11 < this.oZ7qYn.size(); i11++) {
                    RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.oZ7qYn.get(i11);
                    if (rfq3aa8 instanceof h7sblt.XbU7b) {
                        ((h7sblt.XbU7b) rfq3aa8).eLbhX59K(n1vNRFSd, iIvfTYNl, list, n1vNRFSd2);
                    }
                }
            }
        }
    }

    @Override // h7sblt.XbU7b
    public void eszJ2B0a(Object obj, j87p84j.RFQ3AA8 rfq3aa8) {
        bdf11f7.VI3TfJlk vI3TfJlk = this.qLLw0g;
        if (vI3TfJlk != null) {
            vI3TfJlk.eLbhX59K(obj, rfq3aa8);
        }
    }

    @Override // f3xyot.RFQ3AA8
    public String getName() {
        return this.osx7Pl0E;
    }

    @Override // f3xyot.VVpVRy
    public Path getPath() {
        this.eLbhX59K.reset();
        bdf11f7.VI3TfJlk vI3TfJlk = this.qLLw0g;
        if (vI3TfJlk != null) {
            this.eLbhX59K.set(vI3TfJlk.osx7Pl0E());
        }
        this.zDWsfFRp.reset();
        if (this.dUI84) {
            return this.zDWsfFRp;
        }
        for (int size = this.oZ7qYn.size() - 1; size >= 0; size--) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.oZ7qYn.get(size);
            if (rfq3aa8 instanceof VVpVRy) {
                this.zDWsfFRp.addPath(((VVpVRy) rfq3aa8).getPath(), this.eLbhX59K);
            }
        }
        return this.zDWsfFRp;
    }

    @Override // f3xyot.N1vNRFSd
    public void ivfTYNl(Canvas canvas, Matrix matrix, int i10) {
        if (this.dUI84) {
            return;
        }
        this.eLbhX59K.set(matrix);
        bdf11f7.VI3TfJlk vI3TfJlk = this.qLLw0g;
        if (vI3TfJlk != null) {
            this.eLbhX59K.preConcat(vI3TfJlk.osx7Pl0E());
            i10 = (int) (((((this.qLLw0g.oZ7qYn() == null ? 100 : ((Integer) this.qLLw0g.oZ7qYn().oZ7qYn()).intValue()) / 100.0f) * i10) / 255.0f) * 255.0f);
        }
        boolean z10 = this.rjljd6i.ajI4U() && uTIfLNK0() && i10 != 255;
        if (z10) {
            this.aXYSYCVY.set(0.0f, 0.0f, 0.0f, 0.0f);
            aXYSYCVY(this.aXYSYCVY, this.eLbhX59K, true);
            this.eszJ2B0a.setAlpha(i10);
            j05nfv3.Bv3FS.uYRSwDm(canvas, this.aXYSYCVY, this.eszJ2B0a);
        }
        if (z10) {
            i10 = 255;
        }
        for (int size = this.oZ7qYn.size() - 1; size >= 0; size--) {
            Object obj = this.oZ7qYn.get(size);
            if (obj instanceof N1vNRFSd) {
                ((N1vNRFSd) obj).ivfTYNl(canvas, this.eLbhX59K, i10);
            }
        }
        if (z10) {
            canvas.restore();
        }
    }

    @Override // bdf11f7.MY3jR.AAnYcst
    public void osx7Pl0E() {
        this.rjljd6i.invalidateSelf();
    }

    public Matrix q1ORKN() {
        bdf11f7.VI3TfJlk vI3TfJlk = this.qLLw0g;
        if (vI3TfJlk != null) {
            return vI3TfJlk.osx7Pl0E();
        }
        this.eLbhX59K.reset();
        return this.eLbhX59K;
    }

    public List qLLw0g() {
        if (this.zPJpxWz == null) {
            this.zPJpxWz = new ArrayList();
            for (int i10 = 0; i10 < this.oZ7qYn.size(); i10++) {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.oZ7qYn.get(i10);
                if (rfq3aa8 instanceof VVpVRy) {
                    this.zPJpxWz.add((VVpVRy) rfq3aa8);
                }
            }
        }
        return this.zPJpxWz;
    }

    public final boolean uTIfLNK0() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.oZ7qYn.size(); i11++) {
            if ((this.oZ7qYn.get(i11) instanceof N1vNRFSd) && (i10 = i10 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public List zPJpxWz() {
        return this.oZ7qYn;
    }

    public LNd998w(QChIE25g qChIE25g, qj7xas.AAnYcst aAnYcst, String str, boolean z10, List list, ue0wz.SFMiYa sFMiYa) {
        this.eszJ2B0a = new w7alo.MY3jR();
        this.aXYSYCVY = new RectF();
        this.eLbhX59K = new Matrix();
        this.zDWsfFRp = new Path();
        this.ivfTYNl = new RectF();
        this.osx7Pl0E = str;
        this.rjljd6i = qChIE25g;
        this.dUI84 = z10;
        this.oZ7qYn = list;
        if (sFMiYa != null) {
            bdf11f7.VI3TfJlk vI3TfJlkAXYSYCVY = sFMiYa.aXYSYCVY();
            this.qLLw0g = vI3TfJlkAXYSYCVY;
            vI3TfJlkAXYSYCVY.eszJ2B0a(aAnYcst);
            this.qLLw0g.aXYSYCVY(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) list.get(size);
            if (rfq3aa8 instanceof JQAVH) {
                arrayList.add((JQAVH) rfq3aa8);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((JQAVH) arrayList.get(size2)).zDWsfFRp(list.listIterator(list.size()));
        }
    }
}
