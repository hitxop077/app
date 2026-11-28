package androidx.compose.runtime;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XaeRKn {
    public static final Object eszJ2B0a = new Object();
    public static final Object aXYSYCVY = new Object();

    public static final Object eszJ2B0a(Map map, Object obj) {
        List list = (List) map.get(obj);
        if (list == null) {
            return null;
        }
        Object objRemoveFirst = CollectionsKt.removeFirst(list);
        if (list.isEmpty()) {
            map.remove(obj);
        }
        return objRemoveFirst;
    }
}
