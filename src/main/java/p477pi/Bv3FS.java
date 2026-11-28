package p477pi;

import Mg.Lx1jI;
import Mg.U080F;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Bv3FS {
    public static final Bv3FS eszJ2B0a = new Bv3FS();

    public final void eszJ2B0a(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((U080F) it2.next()).zDWsfFRp() == 2) {
                    return;
                }
            }
        }
        for (int i10 = 0; i10 < 6; i10++) {
            list.add(new U080F(2, new Lx1jI(true)));
        }
    }
}
