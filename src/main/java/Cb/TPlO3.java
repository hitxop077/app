package Cb;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class TPlO3 {
    public static final Ab.XbU7b[] eszJ2B0a = new Ab.XbU7b[0];

    public static final Ab.XbU7b[] aXYSYCVY(List list) {
        Ab.XbU7b[] xbU7bArr;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (xbU7bArr = (Ab.XbU7b[]) list.toArray(new Ab.XbU7b[0])) == null) ? eszJ2B0a : xbU7bArr;
    }

    public static final String eLbhX59K(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        return "Serializer for class '" + className + "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n";
    }

    public static final Set eszJ2B0a(Ab.XbU7b xbU7b) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        if (xbU7b instanceof Bv3FS) {
            return ((Bv3FS) xbU7b).eszJ2B0a();
        }
        HashSet hashSet = new HashSet(xbU7b.ivfTYNl());
        int iIvfTYNl = xbU7b.ivfTYNl();
        for (int i10 = 0; i10 < iIvfTYNl; i10++) {
            hashSet.add(xbU7b.osx7Pl0E(i10));
        }
        return hashSet;
    }

    public static final Void ivfTYNl(KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        throw new p739yb.U080F(zDWsfFRp(kClass));
    }

    public static final String zDWsfFRp(KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        String simpleName = kClass.getSimpleName();
        if (simpleName == null) {
            simpleName = "<local class name not available>";
        }
        return eLbhX59K(simpleName);
    }
}
