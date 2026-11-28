package coil3.network;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy {
    public static final AAnYcst aXYSYCVY = new AAnYcst(null);
    public static final VVpVRy eLbhX59K = new MY3jR().aXYSYCVY();
    public final Map eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    public /* synthetic */ VVpVRy(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    public final Map aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K(String str) {
        Map map = this.eszJ2B0a;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List list = (List) map.get(lowerCase);
        if (list != null) {
            return (String) CollectionsKt.lastOrNull(list);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VVpVRy) && Intrinsics.areEqual(this.eszJ2B0a, ((VVpVRy) obj).eszJ2B0a);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "NetworkHeaders(data=" + this.eszJ2B0a + ')';
    }

    public final MY3jR zDWsfFRp() {
        return new MY3jR(this);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Map eszJ2B0a;

        public MY3jR() {
            this.eszJ2B0a = new LinkedHashMap();
        }

        public final VVpVRy aXYSYCVY() {
            return new VVpVRy(MapsKt.toMap(this.eszJ2B0a), null);
        }

        public final MY3jR eLbhX59K(String str, String str2) {
            Map map = this.eszJ2B0a;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            map.put(lowerCase, CollectionsKt.mutableListOf(str2));
            return this;
        }

        public final MY3jR eszJ2B0a(String str, String str2) {
            Map map = this.eszJ2B0a;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Object arrayList = map.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(lowerCase, arrayList);
            }
            ((List) arrayList).add(str2);
            return this;
        }

        public final MY3jR zDWsfFRp(String str, List list) {
            Map map = this.eszJ2B0a;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            map.put(lowerCase, CollectionsKt.toMutableList((Collection) list));
            return this;
        }

        public MY3jR(VVpVRy vVpVRy) {
            Map map = vVpVRy.eszJ2B0a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), CollectionsKt.toMutableList((Collection) entry.getValue()));
            }
            this.eszJ2B0a = linkedHashMap;
        }
    }

    public VVpVRy(Map map) {
        this.eszJ2B0a = map;
    }
}
