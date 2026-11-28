package p432o1;

import com.google.zxing.Bv3FS;
import com.google.zxing.MY3jR;
import com.google.zxing.N1vNRFSd;
import com.google.zxing.U080F;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p491q1.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk extends NUIvmoc {
    public final NUIvmoc[] eszJ2B0a;

    public VI3TfJlk(Map map) {
        Collection collection = map == null ? null : (Collection) map.get(N1vNRFSd.POSSIBLE_FORMATS);
        boolean z10 = (map == null || map.get(N1vNRFSd.ASSUME_CODE_39_CHECK_DIGIT) == null) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(MY3jR.EAN_13) || collection.contains(MY3jR.UPC_A) || collection.contains(MY3jR.EAN_8) || collection.contains(MY3jR.UPC_E)) {
                arrayList.add(new Gyx10a(map));
            }
            if (collection.contains(MY3jR.CODE_39)) {
                arrayList.add(new N1vNRFSd(z10));
            }
            if (collection.contains(MY3jR.CODE_93)) {
                arrayList.add(new W7Cnq5());
            }
            if (collection.contains(MY3jR.CODE_128)) {
                arrayList.add(new RFQ3AA8());
            }
            if (collection.contains(MY3jR.ITF)) {
                arrayList.add(new SFMiYa());
            }
            if (collection.contains(MY3jR.CODABAR)) {
                arrayList.add(new MY3jR());
            }
            if (collection.contains(MY3jR.RSS_14)) {
                arrayList.add(new p461p1.N1vNRFSd());
            }
            if (collection.contains(MY3jR.RSS_EXPANDED)) {
                arrayList.add(new LNd998w());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new Gyx10a(map));
            arrayList.add(new N1vNRFSd());
            arrayList.add(new MY3jR());
            arrayList.add(new W7Cnq5());
            arrayList.add(new RFQ3AA8());
            arrayList.add(new SFMiYa());
            arrayList.add(new p461p1.N1vNRFSd());
            arrayList.add(new LNd998w());
        }
        this.eszJ2B0a = (NUIvmoc[]) arrayList.toArray(new NUIvmoc[arrayList.size()]);
    }

    @Override // p432o1.NUIvmoc
    public com.google.zxing.VI3TfJlk aXYSYCVY(int i10, p095d1.MY3jR mY3jR, Map map) throws Bv3FS {
        for (NUIvmoc nUIvmoc : this.eszJ2B0a) {
            try {
                return nUIvmoc.aXYSYCVY(i10, mY3jR, map);
            } catch (U080F unused) {
            }
        }
        throw Bv3FS.getNotFoundInstance();
    }

    @Override // p432o1.NUIvmoc, com.google.zxing.SFMiYa
    public void reset() {
        for (NUIvmoc nUIvmoc : this.eszJ2B0a) {
            nUIvmoc.reset();
        }
    }
}
