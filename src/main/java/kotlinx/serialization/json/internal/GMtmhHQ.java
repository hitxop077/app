package kotlinx.serialization.json.internal;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class GMtmhHQ {
    public static final Jg4Z0Io9.MY3jR eszJ2B0a = new Jg4Z0Io9.MY3jR();
    public static final Jg4Z0Io9.MY3jR aXYSYCVY = new Jg4Z0Io9.MY3jR();

    public static final Map aXYSYCVY(Ab.XbU7b xbU7b, Db.AAnYcst aAnYcst) {
        String lowerCase;
        String[] strArrNames;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zZDWsfFRp = zDWsfFRp(aAnYcst, xbU7b);
        uYRSwDm(xbU7b, aAnYcst);
        int iIvfTYNl = xbU7b.ivfTYNl();
        for (int i10 = 0; i10 < iIvfTYNl; i10++) {
            List listDUI84 = xbU7b.dUI84(i10);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDUI84) {
                if (obj instanceof Db.LksRT6) {
                    arrayList.add(obj);
                }
            }
            Db.LksRT6 lksRT6 = (Db.LksRT6) CollectionsKt.singleOrNull((List) arrayList);
            if (lksRT6 != null && (strArrNames = lksRT6.names()) != null) {
                for (String lowerCase2 : strArrNames) {
                    if (zZDWsfFRp) {
                        lowerCase2 = lowerCase2.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    }
                    eLbhX59K(linkedHashMap, xbU7b, lowerCase2, i10);
                }
            }
            if (zZDWsfFRp) {
                lowerCase = xbU7b.osx7Pl0E(i10).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                eLbhX59K(linkedHashMap, xbU7b, lowerCase, i10);
            }
        }
        return linkedHashMap.isEmpty() ? MapsKt.emptyMap() : linkedHashMap;
    }

    public static final Jg4Z0Io9.MY3jR dUI84() {
        return eszJ2B0a;
    }

    public static final void eLbhX59K(Map map, Ab.XbU7b xbU7b, String str, int i10) {
        String str2 = Intrinsics.areEqual(xbU7b.getKind(), Ab.VVpVRy.AAnYcst.eszJ2B0a) ? "enum value" : "property";
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i10));
            return;
        }
        throw new PGzD6265("The suggested name '" + str + "' for " + str2 + ' ' + xbU7b.osx7Pl0E(i10) + " is already one of the names for " + str2 + ' ' + xbU7b.osx7Pl0E(((Number) MapsKt.getValue(map, str)).intValue()) + " in " + xbU7b);
    }

    public static final Map ivfTYNl(final Db.AAnYcst aAnYcst, final Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return (Map) Db.ZKBAd.eszJ2B0a(aAnYcst).aXYSYCVY(descriptor, eszJ2B0a, new Function0() { // from class: kotlinx.serialization.json.internal.ItX6BnZf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GMtmhHQ.osx7Pl0E(descriptor, aAnYcst);
            }
        });
    }

    public static final String oZ7qYn(Ab.XbU7b xbU7b, Db.AAnYcst json, int i10) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        uYRSwDm(xbU7b, json);
        return xbU7b.osx7Pl0E(i10);
    }

    public static final Map osx7Pl0E(Ab.XbU7b xbU7b, Db.AAnYcst aAnYcst) {
        return aXYSYCVY(xbU7b, aAnYcst);
    }

    public static final int q1ORKN(Ab.XbU7b xbU7b, Db.AAnYcst aAnYcst, String str) {
        Integer num = (Integer) ivfTYNl(aAnYcst, xbU7b).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static /* synthetic */ int qLLw0g(Ab.XbU7b xbU7b, Db.AAnYcst aAnYcst, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        return zPJpxWz(xbU7b, aAnYcst, str, str2);
    }

    public static final int rjljd6i(Ab.XbU7b xbU7b, Db.AAnYcst json, String name) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(name, "name");
        if (zDWsfFRp(json, xbU7b)) {
            String lowerCase = name.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return q1ORKN(xbU7b, json, lowerCase);
        }
        uYRSwDm(xbU7b, json);
        int iELbhX59K = xbU7b.eLbhX59K(name);
        return (iELbhX59K == -3 && json.osx7Pl0E().yxejkub()) ? q1ORKN(xbU7b, json, name) : iELbhX59K;
    }

    public static final boolean uTIfLNK0(Ab.XbU7b xbU7b, Db.AAnYcst json) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        if (json.osx7Pl0E().qLLw0g()) {
            return true;
        }
        List annotations = xbU7b.getAnnotations();
        if ((annotations instanceof Collection) && annotations.isEmpty()) {
            return false;
        }
        Iterator it2 = annotations.iterator();
        while (it2.hasNext()) {
            if (((Annotation) it2.next()) instanceof Db.AXWzg4r) {
                return true;
            }
        }
        return false;
    }

    public static final Db.RkdvoZ uYRSwDm(Ab.XbU7b xbU7b, Db.AAnYcst json) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        if (Intrinsics.areEqual(xbU7b.getKind(), Ab.SFMiYa.MY3jR.eszJ2B0a)) {
            json.osx7Pl0E().q1ORKN();
        }
        return null;
    }

    public static final boolean zDWsfFRp(Db.AAnYcst aAnYcst, Ab.XbU7b xbU7b) {
        return aAnYcst.osx7Pl0E().oZ7qYn() && Intrinsics.areEqual(xbU7b.getKind(), Ab.VVpVRy.AAnYcst.eszJ2B0a);
    }

    public static final int zPJpxWz(Ab.XbU7b xbU7b, Db.AAnYcst json, String name, String suffix) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        int iRjljd6i = rjljd6i(xbU7b, json, name);
        if (iRjljd6i != -3) {
            return iRjljd6i;
        }
        throw new p739yb.U080F(xbU7b.oZ7qYn() + " does not contain element with name '" + name + '\'' + suffix);
    }
}
