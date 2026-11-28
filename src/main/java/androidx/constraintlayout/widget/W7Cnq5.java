package androidx.constraintlayout.widget;

import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class W7Cnq5 {
    public SparseIntArray eszJ2B0a = new SparseIntArray();
    public HashMap aXYSYCVY = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
    }

    public void aXYSYCVY(int i10, MY3jR mY3jR) {
        HashSet<WeakReference> hashSet = (HashSet) this.aXYSYCVY.get(Integer.valueOf(i10));
        if (hashSet == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (WeakReference weakReference : hashSet) {
            MY3jR mY3jR2 = (MY3jR) weakReference.get();
            if (mY3jR2 == null || mY3jR2 == mY3jR) {
                arrayList.add(weakReference);
            }
        }
        hashSet.removeAll(arrayList);
    }

    public void eszJ2B0a(int i10, MY3jR mY3jR) {
        HashSet hashSet = (HashSet) this.aXYSYCVY.get(Integer.valueOf(i10));
        if (hashSet == null) {
            hashSet = new HashSet();
            this.aXYSYCVY.put(Integer.valueOf(i10), hashSet);
        }
        hashSet.add(new WeakReference(mY3jR));
    }
}
