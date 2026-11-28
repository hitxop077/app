package androidx.work.impl;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class PGzD6265 implements IMpOqqn {
    public final Map aXYSYCVY = new LinkedHashMap();

    @Override // androidx.work.impl.IMpOqqn
    public RkdvoZ eLbhX59K(weea2.VVpVRy id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Map map = this.aXYSYCVY;
        Object rkdvoZ = map.get(id2);
        if (rkdvoZ == null) {
            rkdvoZ = new RkdvoZ(id2);
            map.put(id2, rkdvoZ);
        }
        return (RkdvoZ) rkdvoZ;
    }

    @Override // androidx.work.impl.IMpOqqn
    public boolean eszJ2B0a(weea2.VVpVRy id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return this.aXYSYCVY.containsKey(id2);
    }

    @Override // androidx.work.impl.IMpOqqn
    public List remove(String workSpecId) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        Map map = this.aXYSYCVY;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (Intrinsics.areEqual(((weea2.VVpVRy) entry.getKey()).aXYSYCVY(), workSpecId)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it2 = linkedHashMap.keySet().iterator();
        while (it2.hasNext()) {
            this.aXYSYCVY.remove((weea2.VVpVRy) it2.next());
        }
        return CollectionsKt.toList(linkedHashMap.values());
    }

    @Override // androidx.work.impl.IMpOqqn
    public RkdvoZ zDWsfFRp(weea2.VVpVRy id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return (RkdvoZ) this.aXYSYCVY.remove(id2);
    }
}
