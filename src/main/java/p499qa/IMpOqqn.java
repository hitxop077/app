package p499qa;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class IMpOqqn implements LksRT6 {
    public final Map aXYSYCVY;
    public final boolean eszJ2B0a;

    public IMpOqqn(boolean z10, int i10) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z10 ? SFMiYa.eszJ2B0a() : new LinkedHashMap(i10);
    }

    public static final Unit dUI84(IMpOqqn iMpOqqn, String name, List values) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        iMpOqqn.eLbhX59K(name, values);
        return Unit.INSTANCE;
    }

    @Override // p499qa.LksRT6
    public final boolean aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // p499qa.LksRT6
    public void clear() {
        this.aXYSYCVY.clear();
    }

    @Override // p499qa.LksRT6
    public void eLbhX59K(String name, Iterable values) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        List listOZ7qYn = oZ7qYn(name);
        Iterator it2 = values.iterator();
        while (it2.hasNext()) {
            uYRSwDm((String) it2.next());
        }
        CollectionsKt.addAll(listOZ7qYn, values);
    }

    @Override // p499qa.LksRT6
    public Set entries() {
        return VVpVRy.eszJ2B0a(this.aXYSYCVY.entrySet());
    }

    @Override // p499qa.LksRT6
    public List eszJ2B0a(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (List) this.aXYSYCVY.get(name);
    }

    @Override // p499qa.LksRT6
    public boolean isEmpty() {
        return this.aXYSYCVY.isEmpty();
    }

    @Override // p499qa.LksRT6
    public Set names() {
        return this.aXYSYCVY.keySet();
    }

    public final List oZ7qYn(String str) {
        List list = (List) this.aXYSYCVY.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        uTIfLNK0(str);
        this.aXYSYCVY.put(str, arrayList);
        return arrayList;
    }

    public void osx7Pl0E(H8UuVVi stringValues) {
        Intrinsics.checkNotNullParameter(stringValues, "stringValues");
        stringValues.eLbhX59K(new Function2() { // from class: qa.RkdvoZ
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return IMpOqqn.dUI84(this.njNibPNp, (String) obj, (List) obj2);
            }
        });
    }

    public void q1ORKN(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        uYRSwDm(value);
        List listOZ7qYn = oZ7qYn(name);
        listOZ7qYn.clear();
        listOZ7qYn.add(value);
    }

    public void qLLw0g(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.aXYSYCVY.remove(name);
    }

    public String rjljd6i(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List listEszJ2B0a = eszJ2B0a(name);
        if (listEszJ2B0a != null) {
            return (String) CollectionsKt.firstOrNull(listEszJ2B0a);
        }
        return null;
    }

    public void uTIfLNK0(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public void uYRSwDm(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // p499qa.LksRT6
    public void zDWsfFRp(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        uYRSwDm(value);
        oZ7qYn(name).add(value);
    }

    public final Map zPJpxWz() {
        return this.aXYSYCVY;
    }
}
