package kotlinx.datetime.internal.format;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class VI3TfJlk {
    public static final List aXYSYCVY(U080F u080f) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        eLbhX59K(listCreateListBuilder, u080f);
        return CollectionsKt.build(listCreateListBuilder);
    }

    public static final void eLbhX59K(List list, U080F u080f) {
        if (u080f instanceof N1vNRFSd) {
            list.add(((N1vNRFSd) u080f).eLbhX59K());
            return;
        }
        if (u080f instanceof GU39Hcg) {
            Iterator it2 = ((GU39Hcg) u080f).eLbhX59K().iterator();
            while (it2.hasNext()) {
                eLbhX59K(list, (O5Z56VT6) it2.next());
            }
            return;
        }
        if (u080f instanceof JQAVH) {
            return;
        }
        if (u080f instanceof LksRT6) {
            eLbhX59K(list, ((LksRT6) u080f).osx7Pl0E());
            return;
        }
        if (!(u080f instanceof RFQ3AA8)) {
            if (u080f instanceof AXWzg4r) {
                eLbhX59K(list, ((AXWzg4r) u080f).zDWsfFRp());
            }
        } else {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) u080f;
            eLbhX59K(list, rfq3aa8.zDWsfFRp());
            Iterator it3 = rfq3aa8.eLbhX59K().iterator();
            while (it3.hasNext()) {
                eLbhX59K(list, (U080F) it3.next());
            }
        }
    }
}
