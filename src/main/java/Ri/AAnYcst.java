package Ri;

import Fi.JQAVH;
import Fi.XbU7b;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.provider.FetchValuesForKeysProvider;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static Map aXYSYCVY = new LinkedHashMap();
    public static Map eLbhX59K = new LinkedHashMap();
    public static final int zDWsfFRp = 8;

    public final void aXYSYCVY(List listOfAdditionalPlugins, String uniqueId) {
        List list;
        Intrinsics.checkNotNullParameter(listOfAdditionalPlugins, "listOfAdditionalPlugins");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        if (listOfAdditionalPlugins.isEmpty()) {
            return;
        }
        if (aXYSYCVY.get(uniqueId) == null) {
            aXYSYCVY.put(uniqueId, new ArrayList());
        }
        Iterator it2 = listOfAdditionalPlugins.iterator();
        while (it2.hasNext()) {
            XbU7b xbU7b = (XbU7b) it2.next();
            List list2 = (List) aXYSYCVY.get(uniqueId);
            if (list2 != null && !list2.contains(xbU7b) && (list = (List) aXYSYCVY.get(uniqueId)) != null) {
                list.add(xbU7b);
            }
        }
    }

    public final Map dUI84() {
        return aXYSYCVY;
    }

    public final void eLbhX59K(List listOfAdditionalProviders, String uniqueId) {
        List list;
        Intrinsics.checkNotNullParameter(listOfAdditionalProviders, "listOfAdditionalProviders");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        if (listOfAdditionalProviders.isEmpty()) {
            return;
        }
        if (eLbhX59K.get(uniqueId) == null) {
            eLbhX59K.put(uniqueId, new ArrayList());
        }
        for (Object obj : listOfAdditionalProviders) {
            List list2 = (List) eLbhX59K.get(uniqueId);
            if (list2 != null && !list2.contains(obj) && (list = (List) eLbhX59K.get(uniqueId)) != null) {
                list.add(obj);
            }
        }
    }

    public final void ivfTYNl(String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        osx7Pl0E(uniqueId);
        zDWsfFRp(uniqueId);
    }

    public final Map oZ7qYn() {
        return eLbhX59K;
    }

    public final void osx7Pl0E(String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        eLbhX59K.remove(uniqueId);
    }

    public final void q1ORKN(List pluginList) {
        Intrinsics.checkNotNullParameter(pluginList, "pluginList");
        YcaGN.eszJ2B0a.eszJ2B0a(RFQ3AA8.eszJ2B0a(), "unregisterTempPlugins" + pluginList);
        net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.eszJ2B0a().zDWsfFRp(pluginList);
    }

    public final void qLLw0g(String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        List list = (List) aXYSYCVY.get(uniqueId);
        if (list != null) {
            eszJ2B0a.q1ORKN(list);
        }
    }

    public final void rjljd6i(List pluginList) {
        Intrinsics.checkNotNullParameter(pluginList, "pluginList");
        YcaGN.eszJ2B0a.eszJ2B0a(RFQ3AA8.eszJ2B0a(), "registerTempPlugins" + pluginList);
        net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.eszJ2B0a().ivfTYNl(pluginList);
    }

    public final void uTIfLNK0(String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        List list = (List) eLbhX59K.get(uniqueId);
        if (list != null) {
            eszJ2B0a.uYRSwDm(CollectionsKt.toList(list));
        }
    }

    public final void uYRSwDm(List providerList) {
        Intrinsics.checkNotNullParameter(providerList, "providerList");
        YcaGN.eszJ2B0a.eszJ2B0a(RFQ3AA8.eszJ2B0a(), "unregisterTempProviders" + providerList);
        for (Object obj : providerList) {
            if (obj instanceof FetchValuesForKeysProvider) {
                JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                String name = FetchValuesForKeysProvider.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                jqavhAXYSYCVY.eLbhX59K(name);
            } else {
                JQAVH jqavhAXYSYCVY2 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                String name2 = obj.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                jqavhAXYSYCVY2.eLbhX59K(name2);
            }
        }
    }

    public final void zDWsfFRp(String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        aXYSYCVY.remove(uniqueId);
    }

    public final void zPJpxWz(List providerList) {
        Intrinsics.checkNotNullParameter(providerList, "providerList");
        YcaGN.eszJ2B0a.eszJ2B0a(RFQ3AA8.eszJ2B0a(), "registerTempPlugins" + providerList);
        JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        for (Object obj : providerList) {
            String name = obj instanceof FetchValuesForKeysProvider ? FetchValuesForKeysProvider.class.getName() : obj.getClass().getName();
            Intrinsics.checkNotNull(name);
            if (jqavhAXYSYCVY.eszJ2B0a(name) == null) {
                jqavhAXYSYCVY.aXYSYCVY(name, obj);
            }
        }
    }

    public final String eszJ2B0a(String str, List list, List list2) {
        Intrinsics.checkNotNullParameter(str, tqdchUKWAvwgVj.QaKBvSQZfH);
        String str2 = str + System.currentTimeMillis();
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                aXYSYCVY.put(str2, CollectionsKt.toMutableList((Collection) list));
            }
        }
        if (list2 != null) {
            if (list2.isEmpty()) {
                list2 = null;
            }
            if (list2 != null) {
                eLbhX59K.put(str2, CollectionsKt.toMutableList((Collection) list2));
            }
        }
        return str2;
    }
}
