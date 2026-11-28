package hkpzcs0s;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Qq2TyU2J implements UvR31Td {
    public static final Qq2TyU2J eszJ2B0a = new Qq2TyU2J();
    public static final vl88n6.RFQ3AA8.MY3jR aXYSYCVY = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("c", "v", "i", "o");

    @Override // hkpzcs0s.UvR31Td
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public gvghbx0k.U080F eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, float f10) {
        if (rfq3aa8.rJCQt16() == vl88n6.RFQ3AA8.AAnYcst.BEGIN_ARRAY) {
            rfq3aa8.ivfTYNl();
        }
        rfq3aa8.osx7Pl0E();
        List listOsx7Pl0E = null;
        List listOsx7Pl0E2 = null;
        List listOsx7Pl0E3 = null;
        boolean zZPJpxWz = false;
        while (rfq3aa8.rjljd6i()) {
            int iRtsRj = rfq3aa8.rtsRj(aXYSYCVY);
            if (iRtsRj == 0) {
                zZPJpxWz = rfq3aa8.zPJpxWz();
            } else if (iRtsRj == 1) {
                listOsx7Pl0E = O5Z56VT6.osx7Pl0E(rfq3aa8, f10);
            } else if (iRtsRj == 2) {
                listOsx7Pl0E2 = O5Z56VT6.osx7Pl0E(rfq3aa8, f10);
            } else if (iRtsRj != 3) {
                rfq3aa8.oyaOvpOs();
                rfq3aa8.n84TFkA9();
            } else {
                listOsx7Pl0E3 = O5Z56VT6.osx7Pl0E(rfq3aa8, f10);
            }
        }
        rfq3aa8.oZ7qYn();
        if (rfq3aa8.rJCQt16() == vl88n6.RFQ3AA8.AAnYcst.END_ARRAY) {
            rfq3aa8.dUI84();
        }
        if (listOsx7Pl0E == null || listOsx7Pl0E2 == null || listOsx7Pl0E3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listOsx7Pl0E.isEmpty()) {
            return new gvghbx0k.U080F(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listOsx7Pl0E.size();
        PointF pointF = (PointF) listOsx7Pl0E.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 1; i10 < size; i10++) {
            PointF pointF2 = (PointF) listOsx7Pl0E.get(i10);
            int i11 = i10 - 1;
            arrayList.add(new h7sblt.MY3jR(j05nfv3.Lx1jI.eszJ2B0a((PointF) listOsx7Pl0E.get(i11), (PointF) listOsx7Pl0E3.get(i11)), j05nfv3.Lx1jI.eszJ2B0a(pointF2, (PointF) listOsx7Pl0E2.get(i10)), pointF2));
        }
        if (zZPJpxWz) {
            PointF pointF3 = (PointF) listOsx7Pl0E.get(0);
            int i12 = size - 1;
            arrayList.add(new h7sblt.MY3jR(j05nfv3.Lx1jI.eszJ2B0a((PointF) listOsx7Pl0E.get(i12), (PointF) listOsx7Pl0E3.get(i12)), j05nfv3.Lx1jI.eszJ2B0a(pointF3, (PointF) listOsx7Pl0E2.get(0)), pointF3));
        }
        return new gvghbx0k.U080F(pointF, zZPJpxWz, arrayList);
    }
}
