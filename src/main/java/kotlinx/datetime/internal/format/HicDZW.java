package kotlinx.datetime.internal.format;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HicDZW implements Jg4Z0Io9 {
    public final List eszJ2B0a;

    public HicDZW(List predicates) {
        Intrinsics.checkNotNullParameter(predicates, "predicates");
        this.eszJ2B0a = predicates;
    }

    @Override // kotlinx.datetime.internal.format.Jg4Z0Io9
    public boolean test(Object obj) {
        List list = this.eszJ2B0a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (!((Jg4Z0Io9) it2.next()).test(obj)) {
                return false;
            }
        }
        return true;
    }
}
