package weea2;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface PGzD6265 {
    default void aXYSYCVY(String id2, Set tags) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Iterator it2 = tags.iterator();
        while (it2.hasNext()) {
            zDWsfFRp(new IMpOqqn((String) it2.next(), id2));
        }
    }

    List eLbhX59K(String str);

    void eszJ2B0a(String str);

    void zDWsfFRp(IMpOqqn iMpOqqn);
}
