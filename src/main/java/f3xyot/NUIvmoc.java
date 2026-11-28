package f3xyot;

import android.graphics.Path;
import com.airbnb.lottie.FsJiNjAN;
import com.airbnb.lottie.QChIE25g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class NUIvmoc implements VVpVRy, bdf11f7.MY3jR.AAnYcst, Lx1jI {
    public final String aXYSYCVY;
    public final boolean eLbhX59K;
    public final bdf11f7.VVpVRy ivfTYNl;
    public boolean osx7Pl0E;
    public final QChIE25g zDWsfFRp;
    public final Path eszJ2B0a = new Path();
    public final AAnYcst dUI84 = new AAnYcst();

    public NUIvmoc(QChIE25g qChIE25g, qj7xas.AAnYcst aAnYcst, gvghbx0k.NUIvmoc nUIvmoc) {
        this.aXYSYCVY = nUIvmoc.aXYSYCVY();
        this.eLbhX59K = nUIvmoc.zDWsfFRp();
        this.zDWsfFRp = qChIE25g;
        bdf11f7.VVpVRy vVpVRyEszJ2B0a = nUIvmoc.eLbhX59K().eszJ2B0a();
        this.ivfTYNl = vVpVRyEszJ2B0a;
        aAnYcst.rjljd6i(vVpVRyEszJ2B0a);
        vVpVRyEszJ2B0a.eszJ2B0a(this);
    }

    private void zDWsfFRp() {
        this.osx7Pl0E = false;
        this.zDWsfFRp.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036 A[SYNTHETIC] */
    @Override // f3xyot.RFQ3AA8
    public void dUI84(List list, List list2) {
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) list.get(i10);
            if (rfq3aa8 instanceof JmXmcSi) {
                JmXmcSi jmXmcSi = (JmXmcSi) rfq3aa8;
                if (jmXmcSi.zPJpxWz() == gvghbx0k.AXWzg4r.MY3jR.SIMULTANEOUSLY) {
                    this.dUI84.eszJ2B0a(jmXmcSi);
                    jmXmcSi.eszJ2B0a(this);
                } else if (!(rfq3aa8 instanceof O5Z56VT6)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((O5Z56VT6) rfq3aa8);
                }
            } else if (!(rfq3aa8 instanceof O5Z56VT6)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((O5Z56VT6) rfq3aa8);
            }
        }
        this.ivfTYNl.jAM6dcNA(arrayList);
    }

    @Override // h7sblt.XbU7b
    public void eLbhX59K(h7sblt.N1vNRFSd n1vNRFSd, int i10, List list, h7sblt.N1vNRFSd n1vNRFSd2) {
        j05nfv3.Lx1jI.qLLw0g(n1vNRFSd, i10, list, n1vNRFSd2, this);
    }

    @Override // h7sblt.XbU7b
    public void eszJ2B0a(Object obj, j87p84j.RFQ3AA8 rfq3aa8) {
        if (obj == FsJiNjAN.fIz14cTt) {
            this.ivfTYNl.yxejkub(rfq3aa8);
        }
    }

    @Override // f3xyot.RFQ3AA8
    public String getName() {
        return this.aXYSYCVY;
    }

    @Override // f3xyot.VVpVRy
    public Path getPath() {
        if (this.osx7Pl0E && !this.ivfTYNl.qLLw0g()) {
            return this.eszJ2B0a;
        }
        this.eszJ2B0a.reset();
        if (this.eLbhX59K) {
            this.osx7Pl0E = true;
            return this.eszJ2B0a;
        }
        Path path = (Path) this.ivfTYNl.oZ7qYn();
        if (path == null) {
            return this.eszJ2B0a;
        }
        this.eszJ2B0a.set(path);
        this.eszJ2B0a.setFillType(Path.FillType.EVEN_ODD);
        this.dUI84.aXYSYCVY(this.eszJ2B0a);
        this.osx7Pl0E = true;
        return this.eszJ2B0a;
    }

    @Override // bdf11f7.MY3jR.AAnYcst
    public void osx7Pl0E() {
        zDWsfFRp();
    }
}
