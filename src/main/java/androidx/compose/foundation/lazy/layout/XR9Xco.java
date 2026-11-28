package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.ZIAa4n;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XR9Xco implements ZIAa4n {
    public final Map aXYSYCVY = new LinkedHashMap();
    public final O5Z56VT6 eszJ2B0a;

    public XR9Xco(O5Z56VT6 o5z56vt6) {
        this.eszJ2B0a = o5z56vt6;
    }

    @Override // androidx.compose.ui.layout.ZIAa4n
    public boolean aXYSYCVY(Object obj, Object obj2) {
        return Intrinsics.areEqual(this.eszJ2B0a.eLbhX59K(obj), this.eszJ2B0a.eLbhX59K(obj2));
    }

    @Override // androidx.compose.ui.layout.ZIAa4n
    public void eszJ2B0a(ZIAa4n.MY3jR mY3jR) {
        this.aXYSYCVY.clear();
        Iterator it2 = mY3jR.iterator();
        while (it2.hasNext()) {
            Object objELbhX59K = this.eszJ2B0a.eLbhX59K(it2.next());
            Integer num = (Integer) this.aXYSYCVY.get(objELbhX59K);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue == 7) {
                it2.remove();
            } else {
                this.aXYSYCVY.put(objELbhX59K, Integer.valueOf(iIntValue + 1));
            }
        }
    }
}
