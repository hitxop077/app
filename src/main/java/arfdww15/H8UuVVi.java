package arfdww15;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class H8UuVVi implements U080F {
    public static void eLbhX59K(ClassLoader classLoader, Set set, XR9Xco xR9Xco) {
        if (set.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            hashSet.add(((File) it2.next()).getParentFile());
        }
        Object objELbhX59K = AXWzg4r.eLbhX59K(classLoader);
        RNKsLmd rNKsLmdAXYSYCVY = I1KGSb0S.aXYSYCVY(objELbhX59K, "nativeLibraryDirectories", List.class);
        synchronized (fe6rs.Kuh1mAB7.class) {
            ArrayList arrayList = new ArrayList((Collection) rNKsLmdAXYSYCVY.eszJ2B0a());
            hashSet.removeAll(arrayList);
            arrayList.addAll(hashSet);
            rNKsLmdAXYSYCVY.eLbhX59K(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Object[] objArrEszJ2B0a = xR9Xco.eszJ2B0a(objELbhX59K, new ArrayList(hashSet), null, arrayList2);
        if (arrayList2.isEmpty()) {
            synchronized (fe6rs.Kuh1mAB7.class) {
                I1KGSb0S.eszJ2B0a(objELbhX59K, "nativeLibraryPathElements", Object.class).ivfTYNl(Arrays.asList(objArrEszJ2B0a));
            }
            return;
        }
        Qq2TyU2J qq2TyU2J = new Qq2TyU2J("Error in makePathElements");
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(qq2TyU2J, (IOException) arrayList2.get(i10));
            } catch (Exception unused) {
            }
        }
        throw qq2TyU2J;
    }

    public static boolean zDWsfFRp(ClassLoader classLoader, File file, File file2, boolean z10, String str) {
        return AXWzg4r.zDWsfFRp(classLoader, file, file2, z10, new JmXmcSi(), "zip", new Gyx10a());
    }
}
