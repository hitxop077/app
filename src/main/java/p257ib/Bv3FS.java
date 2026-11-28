package p257ib;

import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Bv3FS {
    public static /* synthetic */ Object aXYSYCVY(Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            obj = null;
        }
        return eszJ2B0a(obj);
    }

    public static final Object eLbhX59K(Object obj, Object obj2) {
        if (obj == null) {
            return eszJ2B0a(obj2);
        }
        if (obj instanceof ArrayList) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ((ArrayList) obj).add(obj2);
            return eszJ2B0a(obj);
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return eszJ2B0a(arrayList);
    }

    public static Object eszJ2B0a(Object obj) {
        return obj;
    }
}
