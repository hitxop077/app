package t3jmd7k;

import android.os.Bundle;
import android.util.SparseArray;
import com.google.common.collect.UhFXwfhx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 {
    public static UhFXwfhx aXYSYCVY(com.google.android.exoplayer2.NUIvmoc.MY3jR mY3jR, List list) {
        UhFXwfhx.MY3jR mY3jRBuilder = UhFXwfhx.builder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            mY3jRBuilder.eszJ2B0a(mY3jR.eszJ2B0a((Bundle) MY3jR.ivfTYNl((Bundle) list.get(i10))));
        }
        return mY3jRBuilder.ivfTYNl();
    }

    public static ArrayList dUI84(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            arrayList.add(((com.google.android.exoplayer2.NUIvmoc) it2.next()).toBundle());
        }
        return arrayList;
    }

    public static List eLbhX59K(com.google.android.exoplayer2.NUIvmoc.MY3jR mY3jR, List list, List list2) {
        return list == null ? list2 : aXYSYCVY(mY3jR, list);
    }

    public static void eszJ2B0a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader((ClassLoader) YcaGN.zPJpxWz(RFQ3AA8.class.getClassLoader()));
        }
    }

    public static com.google.android.exoplayer2.NUIvmoc ivfTYNl(com.google.android.exoplayer2.NUIvmoc.MY3jR mY3jR, Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return mY3jR.eszJ2B0a(bundle);
    }

    public static SparseArray oZ7qYn(SparseArray sparseArray) {
        SparseArray sparseArray2 = new SparseArray(sparseArray.size());
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            sparseArray2.put(sparseArray.keyAt(i10), ((com.google.android.exoplayer2.NUIvmoc) sparseArray.valueAt(i10)).toBundle());
        }
        return sparseArray2;
    }

    public static com.google.android.exoplayer2.NUIvmoc osx7Pl0E(com.google.android.exoplayer2.NUIvmoc.MY3jR mY3jR, Bundle bundle, com.google.android.exoplayer2.NUIvmoc nUIvmoc) {
        return bundle == null ? nUIvmoc : mY3jR.eszJ2B0a(bundle);
    }

    public static Bundle rjljd6i(com.google.android.exoplayer2.NUIvmoc nUIvmoc) {
        if (nUIvmoc == null) {
            return null;
        }
        return nUIvmoc.toBundle();
    }

    public static SparseArray zDWsfFRp(com.google.android.exoplayer2.NUIvmoc.MY3jR mY3jR, SparseArray sparseArray, SparseArray sparseArray2) {
        if (sparseArray == null) {
            return sparseArray2;
        }
        SparseArray sparseArray3 = new SparseArray(sparseArray.size());
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            sparseArray3.put(sparseArray.keyAt(i10), mY3jR.eszJ2B0a((Bundle) sparseArray.valueAt(i10)));
        }
        return sparseArray3;
    }
}
