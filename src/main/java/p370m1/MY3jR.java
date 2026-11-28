package p370m1;

import com.google.zxing.Bv3FS;
import com.google.zxing.Gyx10a;
import com.google.zxing.NUIvmoc;
import com.google.zxing.RFQ3AA8;
import com.google.zxing.U080F;
import com.google.zxing.VI3TfJlk;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p095d1.N1vNRFSd;
import p095d1.W7Cnq5;
import p729y1.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends p700x1.MY3jR {
    public static final VI3TfJlk[] eLbhX59K = new VI3TfJlk[0];
    public static final NUIvmoc[] zDWsfFRp = new NUIvmoc[0];

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Serializable, Comparator {
        private AAnYcst() {
        }

        @Override // java.util.Comparator
        public int compare(VI3TfJlk vI3TfJlk, VI3TfJlk vI3TfJlk2) {
            Map mapZDWsfFRp = vI3TfJlk.zDWsfFRp();
            Gyx10a gyx10a = Gyx10a.STRUCTURED_APPEND_SEQUENCE;
            return Integer.compare(((Integer) mapZDWsfFRp.get(gyx10a)).intValue(), ((Integer) vI3TfJlk2.zDWsfFRp().get(gyx10a)).intValue());
        }
    }

    public static List osx7Pl0E(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (((VI3TfJlk) it2.next()).zDWsfFRp().containsKey(Gyx10a.STRUCTURED_APPEND_SEQUENCE)) {
                ArrayList arrayList = new ArrayList();
                ArrayList<VI3TfJlk> arrayList2 = new ArrayList();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    VI3TfJlk vI3TfJlk = (VI3TfJlk) it3.next();
                    arrayList.add(vI3TfJlk);
                    if (vI3TfJlk.zDWsfFRp().containsKey(Gyx10a.STRUCTURED_APPEND_SEQUENCE)) {
                        arrayList2.add(vI3TfJlk);
                    }
                }
                Collections.sort(arrayList2, new AAnYcst());
                StringBuilder sb2 = new StringBuilder();
                int length = 0;
                int length2 = 0;
                for (VI3TfJlk vI3TfJlk2 : arrayList2) {
                    sb2.append(vI3TfJlk2.osx7Pl0E());
                    length += vI3TfJlk2.eLbhX59K().length;
                    Map mapZDWsfFRp = vI3TfJlk2.zDWsfFRp();
                    Gyx10a gyx10a = Gyx10a.BYTE_SEGMENTS;
                    if (mapZDWsfFRp.containsKey(gyx10a)) {
                        Iterator it4 = ((Iterable) vI3TfJlk2.zDWsfFRp().get(gyx10a)).iterator();
                        while (it4.hasNext()) {
                            length2 += ((byte[]) it4.next()).length;
                        }
                    }
                }
                byte[] bArr = new byte[length];
                byte[] bArr2 = new byte[length2];
                int length3 = 0;
                int length4 = 0;
                for (VI3TfJlk vI3TfJlk3 : arrayList2) {
                    System.arraycopy(vI3TfJlk3.eLbhX59K(), 0, bArr, length3, vI3TfJlk3.eLbhX59K().length);
                    length3 += vI3TfJlk3.eLbhX59K().length;
                    Map mapZDWsfFRp2 = vI3TfJlk3.zDWsfFRp();
                    Gyx10a gyx10a2 = Gyx10a.BYTE_SEGMENTS;
                    if (mapZDWsfFRp2.containsKey(gyx10a2)) {
                        for (byte[] bArr3 : (Iterable) vI3TfJlk3.zDWsfFRp().get(gyx10a2)) {
                            System.arraycopy(bArr3, 0, bArr2, length4, bArr3.length);
                            length4 += bArr3.length;
                        }
                    }
                }
                VI3TfJlk vI3TfJlk4 = new VI3TfJlk(sb2.toString(), bArr, zDWsfFRp, com.google.zxing.MY3jR.QR_CODE);
                if (length2 > 0) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(bArr2);
                    vI3TfJlk4.oZ7qYn(Gyx10a.BYTE_SEGMENTS, arrayList3);
                }
                arrayList.add(vI3TfJlk4);
                return arrayList;
            }
        }
        return list;
    }

    public VI3TfJlk[] ivfTYNl(RFQ3AA8 rfq3aa8, Map map) throws Bv3FS {
        ArrayList arrayList = new ArrayList();
        for (W7Cnq5 w7Cnq5 : new p401n1.MY3jR(rfq3aa8.eszJ2B0a()).q1ORKN(map)) {
            try {
                N1vNRFSd n1vNRFSdAXYSYCVY = eLbhX59K().aXYSYCVY(w7Cnq5.eszJ2B0a(), map);
                NUIvmoc[] nUIvmocArrAXYSYCVY = w7Cnq5.aXYSYCVY();
                if (n1vNRFSdAXYSYCVY.zDWsfFRp() instanceof HicDZW) {
                    ((HicDZW) n1vNRFSdAXYSYCVY.zDWsfFRp()).eszJ2B0a(nUIvmocArrAXYSYCVY);
                }
                VI3TfJlk vI3TfJlk = new VI3TfJlk(n1vNRFSdAXYSYCVY.oZ7qYn(), n1vNRFSdAXYSYCVY.ivfTYNl(), nUIvmocArrAXYSYCVY, com.google.zxing.MY3jR.QR_CODE);
                List listEszJ2B0a = n1vNRFSdAXYSYCVY.eszJ2B0a();
                if (listEszJ2B0a != null) {
                    vI3TfJlk.oZ7qYn(Gyx10a.BYTE_SEGMENTS, listEszJ2B0a);
                }
                String strAXYSYCVY = n1vNRFSdAXYSYCVY.aXYSYCVY();
                if (strAXYSYCVY != null) {
                    vI3TfJlk.oZ7qYn(Gyx10a.ERROR_CORRECTION_LEVEL, strAXYSYCVY);
                }
                if (n1vNRFSdAXYSYCVY.rjljd6i()) {
                    vI3TfJlk.oZ7qYn(Gyx10a.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(n1vNRFSdAXYSYCVY.dUI84()));
                    vI3TfJlk.oZ7qYn(Gyx10a.STRUCTURED_APPEND_PARITY, Integer.valueOf(n1vNRFSdAXYSYCVY.osx7Pl0E()));
                }
                arrayList.add(vI3TfJlk);
            } catch (U080F unused) {
            }
        }
        if (arrayList.isEmpty()) {
            return eLbhX59K;
        }
        List listOsx7Pl0E = osx7Pl0E(arrayList);
        return (VI3TfJlk[]) listOsx7Pl0E.toArray(new VI3TfJlk[listOsx7Pl0E.size()]);
    }
}
