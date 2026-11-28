package androidx.compose.runtime.saveable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg implements W7Cnq5 {
    public final Map aXYSYCVY;
    public final Map eLbhX59K;
    public final Function1 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements W7Cnq5.MY3jR {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ Function0 eLbhX59K;

        public MY3jR(String str, Function0 function0) {
            this.aXYSYCVY = str;
            this.eLbhX59K = function0;
        }

        @Override // androidx.compose.runtime.saveable.W7Cnq5.MY3jR
        public void eszJ2B0a() {
            List list = (List) GU39Hcg.this.eLbhX59K.remove(this.aXYSYCVY);
            if (list != null) {
                list.remove(this.eLbhX59K);
            }
            if (list == null || list.isEmpty()) {
                return;
            }
            GU39Hcg.this.eLbhX59K.put(this.aXYSYCVY, list);
        }
    }

    public GU39Hcg(Map map, Function1 function1) {
        Map mutableMap;
        this.eszJ2B0a = function1;
        this.aXYSYCVY = (map == null || (mutableMap = MapsKt.toMutableMap(map)) == null) ? new LinkedHashMap() : mutableMap;
        this.eLbhX59K = new LinkedHashMap();
    }

    @Override // androidx.compose.runtime.saveable.W7Cnq5
    public W7Cnq5.MY3jR aXYSYCVY(String str, Function0 function0) {
        if (HicDZW.eLbhX59K(str)) {
            throw new IllegalArgumentException("Registered key is empty or blank");
        }
        Map map = this.eLbhX59K;
        Object arrayList = map.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(str, arrayList);
        }
        ((List) arrayList).add(function0);
        return new MY3jR(str, function0);
    }

    @Override // androidx.compose.runtime.saveable.W7Cnq5
    public Map eLbhX59K() {
        Map mutableMap = MapsKt.toMutableMap(this.aXYSYCVY);
        for (Map.Entry entry : this.eLbhX59K.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object objInvoke = ((Function0) list.get(0)).invoke();
                if (objInvoke == null) {
                    continue;
                } else {
                    if (!eszJ2B0a(objInvoke)) {
                        throw new IllegalStateException(AAnYcst.aXYSYCVY(objInvoke).toString());
                    }
                    mutableMap.put(str, CollectionsKt.arrayListOf(objInvoke));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    Object objInvoke2 = ((Function0) list.get(i10)).invoke();
                    if (objInvoke2 != null && !eszJ2B0a(objInvoke2)) {
                        throw new IllegalStateException(AAnYcst.aXYSYCVY(objInvoke2).toString());
                    }
                    arrayList.add(objInvoke2);
                }
                mutableMap.put(str, arrayList);
            }
        }
        return mutableMap;
    }

    @Override // androidx.compose.runtime.saveable.W7Cnq5
    public boolean eszJ2B0a(Object obj) {
        return ((Boolean) this.eszJ2B0a.invoke(obj)).booleanValue();
    }

    @Override // androidx.compose.runtime.saveable.W7Cnq5
    public Object osx7Pl0E(String str) {
        List list = (List) this.aXYSYCVY.remove(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1) {
            this.aXYSYCVY.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }
}
