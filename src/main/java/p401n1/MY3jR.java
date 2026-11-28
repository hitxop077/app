package p401n1;

import com.google.zxing.Bv3FS;
import com.google.zxing.N1vNRFSd;
import com.google.zxing.O5Z56VT6;
import com.google.zxing.U080F;
import java.util.ArrayList;
import java.util.Map;
import p095d1.AAnYcst;
import p095d1.W7Cnq5;
import p758z1.RFQ3AA8;
import p758z1.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends RFQ3AA8 {
    public static final W7Cnq5[] eLbhX59K = new W7Cnq5[0];

    public MY3jR(AAnYcst aAnYcst) {
        super(aAnYcst);
    }

    public W7Cnq5[] q1ORKN(Map map) throws Bv3FS {
        XbU7b[] xbU7bArrRJCQt16 = new AAnYcst(dUI84(), map == null ? null : (O5Z56VT6) map.get(N1vNRFSd.NEED_RESULT_POINT_CALLBACK)).rJCQt16(map);
        if (xbU7bArrRJCQt16.length == 0) {
            throw Bv3FS.getNotFoundInstance();
        }
        ArrayList arrayList = new ArrayList();
        for (XbU7b xbU7b : xbU7bArrRJCQt16) {
            try {
                arrayList.add(oZ7qYn(xbU7b));
            } catch (U080F unused) {
            }
        }
        return arrayList.isEmpty() ? eLbhX59K : (W7Cnq5[]) arrayList.toArray(new W7Cnq5[arrayList.size()]);
    }
}
