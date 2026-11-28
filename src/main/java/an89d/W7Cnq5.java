package an89d;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class W7Cnq5 {
    public static List aXYSYCVY(Object obj) {
        return Collections.singletonList(obj);
    }

    public static List eLbhX59K(Object... objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? Collections.unmodifiableList(Arrays.asList(objArr)) : Collections.singletonList(objArr[0]);
        }
        return Collections.EMPTY_LIST;
    }

    public static boolean eszJ2B0a(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    public static Set ivfTYNl(int i10, boolean z10) {
        if (i10 <= (true != z10 ? 256 : 128)) {
            return new androidx.collection.AAnYcst(i10);
        }
        return new HashSet(i10, true != z10 ? 1.0f : 0.75f);
    }

    public static Set zDWsfFRp(Object obj, Object obj2, Object obj3) {
        Set setIvfTYNl = ivfTYNl(3, false);
        setIvfTYNl.add(obj);
        setIvfTYNl.add(obj2);
        setIvfTYNl.add(obj3);
        return Collections.unmodifiableSet(setIvfTYNl);
    }
}
