package p409na;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Q5YIo implements EY5bX {
    public final boolean aXYSYCVY;
    public final EY5bX eszJ2B0a;

    public Q5YIo(EY5bX encodedParametersBuilder) {
        Intrinsics.checkNotNullParameter(encodedParametersBuilder, "encodedParametersBuilder");
        this.eszJ2B0a = encodedParametersBuilder;
        this.aXYSYCVY = encodedParametersBuilder.aXYSYCVY();
    }

    @Override // p499qa.LksRT6
    public boolean aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // p409na.EY5bX
    public ZKBAd build() {
        return CuakH3s9.eLbhX59K(this.eszJ2B0a);
    }

    @Override // p499qa.LksRT6
    public void clear() {
        this.eszJ2B0a.clear();
    }

    @Override // p499qa.LksRT6
    public void eLbhX59K(String name, Iterable values) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        EY5bX eY5bX = this.eszJ2B0a;
        String strUTIfLNK0 = XbU7b.uTIfLNK0(name, false, 1, null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(values, 10));
        Iterator it2 = values.iterator();
        while (it2.hasNext()) {
            arrayList.add(XbU7b.yxejkub((String) it2.next()));
        }
        eY5bX.eLbhX59K(strUTIfLNK0, arrayList);
    }

    @Override // p499qa.LksRT6
    public Set entries() {
        return CuakH3s9.eLbhX59K(this.eszJ2B0a).entries();
    }

    @Override // p499qa.LksRT6
    public List eszJ2B0a(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List listEszJ2B0a = this.eszJ2B0a.eszJ2B0a(XbU7b.uTIfLNK0(name, false, 1, null));
        if (listEszJ2B0a == null) {
            return null;
        }
        List list = listEszJ2B0a;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(XbU7b.qLLw0g((String) it2.next(), 0, 0, true, null, 11, null));
        }
        return arrayList;
    }

    @Override // p499qa.LksRT6
    public boolean isEmpty() {
        return this.eszJ2B0a.isEmpty();
    }

    @Override // p499qa.LksRT6
    public Set names() {
        Set setNames = this.eszJ2B0a.names();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setNames, 10));
        Iterator it2 = setNames.iterator();
        while (it2.hasNext()) {
            arrayList.add(XbU7b.qLLw0g((String) it2.next(), 0, 0, false, null, 15, null));
        }
        return CollectionsKt.toSet(arrayList);
    }

    @Override // p499qa.LksRT6
    public void zDWsfFRp(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.eszJ2B0a.zDWsfFRp(XbU7b.uTIfLNK0(name, false, 1, null), XbU7b.yxejkub(value));
    }
}
