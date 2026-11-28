package p499qa;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH implements Map, KMutableMap {
    public final Map njNibPNp = new LinkedHashMap();

    public static final Lx1jI q1ORKN(String DelegatingMutableSet) {
        Intrinsics.checkNotNullParameter(DelegatingMutableSet, "$this$DelegatingMutableSet");
        return ItX6BnZf.eszJ2B0a(DelegatingMutableSet);
    }

    public static final String qLLw0g(Lx1jI DelegatingMutableSet) {
        Intrinsics.checkNotNullParameter(DelegatingMutableSet, "$this$DelegatingMutableSet");
        return DelegatingMutableSet.eszJ2B0a();
    }

    public static final Map.Entry rjljd6i(Map.Entry DelegatingMutableSet) {
        Intrinsics.checkNotNullParameter(DelegatingMutableSet, "$this$DelegatingMutableSet");
        return new NUIvmoc(((Lx1jI) DelegatingMutableSet.getKey()).eszJ2B0a(), DelegatingMutableSet.getValue());
    }

    public static final Map.Entry zPJpxWz(Map.Entry DelegatingMutableSet) {
        Intrinsics.checkNotNullParameter(DelegatingMutableSet, "$this$DelegatingMutableSet");
        return new NUIvmoc(ItX6BnZf.eszJ2B0a((String) DelegatingMutableSet.getKey()), DelegatingMutableSet.getValue());
    }

    @Override // java.util.Map
    public void clear() {
        this.njNibPNp.clear();
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof String) {
            return uTIfLNK0((String) obj);
        }
        return false;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.njNibPNp.containsValue(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return yxejkub();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof JQAVH)) {
            return false;
        }
        return Intrinsics.areEqual(((JQAVH) obj).njNibPNp, this.njNibPNp);
    }

    @Override // java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof String) {
            return uYRSwDm((String) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.njNibPNp.isEmpty();
    }

    public int jAM6dcNA() {
        return this.njNibPNp.size();
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return rJCQt16();
    }

    public Object n84TFkA9(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.njNibPNp.remove(ItX6BnZf.eszJ2B0a(key));
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: oyaOvpOs, reason: merged with bridge method [inline-methods] */
    public Object put(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.njNibPNp.put(ItX6BnZf.eszJ2B0a(key), value);
    }

    @Override // java.util.Map
    public void putAll(Map from) {
        Intrinsics.checkNotNullParameter(from, "from");
        for (Map.Entry entry : from.entrySet()) {
            put((String) entry.getKey(), entry.getValue());
        }
    }

    public Set rJCQt16() {
        return new Gyx10a(this.njNibPNp.keySet(), new Function1() { // from class: qa.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.qLLw0g((Lx1jI) obj);
            }
        }, new Function1() { // from class: qa.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.q1ORKN((String) obj);
            }
        });
    }

    @Override // java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof String) {
            return n84TFkA9((String) obj);
        }
        return null;
    }

    public Collection rtsRj() {
        return this.njNibPNp.values();
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return jAM6dcNA();
    }

    public boolean uTIfLNK0(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.njNibPNp.containsKey(new Lx1jI(key));
    }

    public Object uYRSwDm(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.njNibPNp.get(ItX6BnZf.eszJ2B0a(key));
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return rtsRj();
    }

    public Set yxejkub() {
        return new Gyx10a(this.njNibPNp.entrySet(), new Function1() { // from class: qa.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.rjljd6i((Map.Entry) obj);
            }
        }, new Function1() { // from class: qa.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.zPJpxWz((Map.Entry) obj);
            }
        });
    }
}
