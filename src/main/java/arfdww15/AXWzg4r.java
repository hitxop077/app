package arfdww15;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AXWzg4r implements U080F {
    public static Object eLbhX59K(ClassLoader classLoader) {
        return I1KGSb0S.aXYSYCVY(classLoader, "pathList", Object.class).eszJ2B0a();
    }

    public static boolean zDWsfFRp(ClassLoader classLoader, File file, File file2, boolean z10, O5Z56VT6 o5z56vt6, String str, NUIvmoc nUIvmoc) {
        ArrayList arrayList = new ArrayList();
        Object objELbhX59K = eLbhX59K(classLoader);
        AfGFIA afGFIAEszJ2B0a = I1KGSb0S.eszJ2B0a(objELbhX59K, "dexElements", Object.class);
        List listAsList = Arrays.asList((Object[]) afGFIAEszJ2B0a.eszJ2B0a());
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listAsList.iterator();
        while (it2.hasNext()) {
            arrayList2.add((File) I1KGSb0S.aXYSYCVY(it2.next(), str, File.class).eszJ2B0a());
        }
        if (arrayList2.contains(file2)) {
            return true;
        }
        if (!z10 && !nUIvmoc.eszJ2B0a(objELbhX59K, file2, file)) {
            "Should be optimized ".concat(String.valueOf(file2.getPath()));
            return false;
        }
        afGFIAEszJ2B0a.zDWsfFRp(Arrays.asList(o5z56vt6.eszJ2B0a(objELbhX59K, new ArrayList(Collections.singleton(file2)), file, arrayList)));
        if (arrayList.isEmpty()) {
            return true;
        }
        Qq2TyU2J qq2TyU2J = new Qq2TyU2J("DexPathList.makeDexElement failed");
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(qq2TyU2J, (IOException) arrayList.get(i10));
            } catch (Exception unused) {
            }
        }
        I1KGSb0S.eszJ2B0a(objELbhX59K, "dexElementsSuppressedExceptions", IOException.class).zDWsfFRp(arrayList);
        throw qq2TyU2J;
    }
}
