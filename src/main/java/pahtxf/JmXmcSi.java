package pahtxf;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.core.impl.S9Hj6Bxi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JmXmcSi {
    public final ExtraCroppingQuirk eszJ2B0a;

    public JmXmcSi() {
        this((ExtraCroppingQuirk) h0lz8lnm.N1vNRFSd.aXYSYCVY(ExtraCroppingQuirk.class));
    }

    public List eszJ2B0a(S9Hj6Bxi.LNd998w lNd998w, List list) {
        Size sizeDUI84;
        ExtraCroppingQuirk extraCroppingQuirk = this.eszJ2B0a;
        if (extraCroppingQuirk == null || (sizeDUI84 = extraCroppingQuirk.dUI84(lNd998w)) == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(sizeDUI84);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            if (!size.equals(sizeDUI84)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    public JmXmcSi(ExtraCroppingQuirk extraCroppingQuirk) {
        this.eszJ2B0a = extraCroppingQuirk;
    }
}
