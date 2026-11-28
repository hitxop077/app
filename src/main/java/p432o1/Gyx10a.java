package p432o1;

import com.google.zxing.Bv3FS;
import com.google.zxing.MY3jR;
import com.google.zxing.N1vNRFSd;
import com.google.zxing.U080F;
import com.google.zxing.VI3TfJlk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Gyx10a extends NUIvmoc {
    public final LksRT6[] eszJ2B0a;

    public Gyx10a(Map map) {
        Collection collection = map == null ? null : (Collection) map.get(N1vNRFSd.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(MY3jR.EAN_13)) {
                arrayList.add(new HicDZW());
            } else if (collection.contains(MY3jR.UPC_A)) {
                arrayList.add(new AXWzg4r());
            }
            if (collection.contains(MY3jR.EAN_8)) {
                arrayList.add(new Lx1jI());
            }
            if (collection.contains(MY3jR.UPC_E)) {
                arrayList.add(new IMpOqqn());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new HicDZW());
            arrayList.add(new Lx1jI());
            arrayList.add(new IMpOqqn());
        }
        this.eszJ2B0a = (LksRT6[]) arrayList.toArray(new LksRT6[arrayList.size()]);
    }

    @Override // p432o1.NUIvmoc
    public VI3TfJlk aXYSYCVY(int i10, p095d1.MY3jR mY3jR, Map map) throws Bv3FS {
        int[] iArrYxejkub = LksRT6.yxejkub(mY3jR);
        for (LksRT6 lksRT6 : this.eszJ2B0a) {
            try {
                VI3TfJlk vI3TfJlkQ1ORKN = lksRT6.q1ORKN(i10, mY3jR, iArrYxejkub, map);
                boolean z10 = vI3TfJlkQ1ORKN.aXYSYCVY() == MY3jR.EAN_13 && vI3TfJlkQ1ORKN.osx7Pl0E().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(N1vNRFSd.POSSIBLE_FORMATS);
                boolean z11 = collection == null || collection.contains(MY3jR.UPC_A);
                if (!z10 || !z11) {
                    return vI3TfJlkQ1ORKN;
                }
                VI3TfJlk vI3TfJlk = new VI3TfJlk(vI3TfJlkQ1ORKN.osx7Pl0E().substring(1), vI3TfJlkQ1ORKN.eLbhX59K(), vI3TfJlkQ1ORKN.ivfTYNl(), MY3jR.UPC_A);
                vI3TfJlk.dUI84(vI3TfJlkQ1ORKN.zDWsfFRp());
                return vI3TfJlk;
            } catch (U080F unused) {
            }
        }
        throw Bv3FS.getNotFoundInstance();
    }

    @Override // p432o1.NUIvmoc, com.google.zxing.SFMiYa
    public void reset() {
        for (LksRT6 lksRT6 : this.eszJ2B0a) {
            lksRT6.reset();
        }
    }
}
