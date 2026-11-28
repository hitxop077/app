package androidx.room.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VI3TfJlk {
    public static final String[] eszJ2B0a = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
        }
    }

    public static final Map aXYSYCVY(subv8.AAnYcst aAnYcst, String str) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("PRAGMA table_info(`" + str + "`)");
        try {
            if (!lNd998wIqeJCB.iQJlO()) {
                Map mapEmptyMap = MapsKt.emptyMap();
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
                return mapEmptyMap;
            }
            int iEszJ2B0a = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "name");
            int iEszJ2B0a2 = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "type");
            int iEszJ2B0a3 = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "notnull");
            int iEszJ2B0a4 = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "pk");
            int iEszJ2B0a5 = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "dflt_value");
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            do {
                String strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iEszJ2B0a);
                mapCreateMapBuilder.put(strXtQACAHT, new NUIvmoc.MY3jR(strXtQACAHT, lNd998wIqeJCB.xtQACAHT(iEszJ2B0a2), lNd998wIqeJCB.getLong(iEszJ2B0a3) != 0, (int) lNd998wIqeJCB.getLong(iEszJ2B0a4), lNd998wIqeJCB.isNull(iEszJ2B0a5) ? null : lNd998wIqeJCB.xtQACAHT(iEszJ2B0a5), 2));
            } while (lNd998wIqeJCB.iQJlO());
            Map mapBuild = MapsKt.build(mapCreateMapBuilder);
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return mapBuild;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public static final NUIvmoc dUI84(subv8.AAnYcst connection, String tableName) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        return new NUIvmoc(tableName, aXYSYCVY(connection, tableName), zDWsfFRp(connection, tableName), osx7Pl0E(connection, tableName));
    }

    public static final List eLbhX59K(subv8.LNd998w lNd998w) {
        int iEszJ2B0a = VVpVRy.eszJ2B0a(lNd998w, "id");
        int iEszJ2B0a2 = VVpVRy.eszJ2B0a(lNd998w, "seq");
        int iEszJ2B0a3 = VVpVRy.eszJ2B0a(lNd998w, "from");
        int iEszJ2B0a4 = VVpVRy.eszJ2B0a(lNd998w, "to");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        while (lNd998w.iQJlO()) {
            listCreateListBuilder.add(new XbU7b((int) lNd998w.getLong(iEszJ2B0a), (int) lNd998w.getLong(iEszJ2B0a2), lNd998w.xtQACAHT(iEszJ2B0a3), lNd998w.xtQACAHT(iEszJ2B0a4)));
        }
        return CollectionsKt.sorted(CollectionsKt.build(listCreateListBuilder));
    }

    public static final int eszJ2B0a(String str) {
        if (str == null) {
            return 5;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "INT", false, 2, (Object) null)) {
            return 3;
        }
        if (StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "CHAR", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "CLOB", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) upperCase, (CharSequence) SFConstants.TEXT_FORMAT, false, 2, (Object) null)) {
            return 2;
        }
        if (StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "BLOB", false, 2, (Object) null)) {
            return 5;
        }
        return (StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "REAL", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "FLOA", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "DOUB", false, 2, (Object) null)) ? 4 : 1;
    }

    public static final NUIvmoc.LNd998w ivfTYNl(subv8.AAnYcst aAnYcst, String str, boolean z10) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iEszJ2B0a = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "seqno");
            int iEszJ2B0a2 = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "cid");
            int iEszJ2B0a3 = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "name");
            int iEszJ2B0a4 = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "desc");
            if (iEszJ2B0a != -1 && iEszJ2B0a2 != -1 && iEszJ2B0a3 != -1 && iEszJ2B0a4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (lNd998wIqeJCB.iQJlO()) {
                    if (((int) lNd998wIqeJCB.getLong(iEszJ2B0a2)) >= 0) {
                        int i10 = (int) lNd998wIqeJCB.getLong(iEszJ2B0a);
                        String strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iEszJ2B0a3);
                        String str2 = lNd998wIqeJCB.getLong(iEszJ2B0a4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i10), strXtQACAHT);
                        linkedHashMap2.put(Integer.valueOf(i10), str2);
                    }
                }
                List listSortedWith = CollectionsKt.sortedWith(linkedHashMap.entrySet(), new MY3jR());
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
                Iterator it2 = listSortedWith.iterator();
                while (it2.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it2.next()).getValue());
                }
                List list = CollectionsKt.toList(arrayList);
                List listSortedWith2 = CollectionsKt.sortedWith(linkedHashMap2.entrySet(), new AAnYcst());
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith2, 10));
                Iterator it3 = listSortedWith2.iterator();
                while (it3.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it3.next()).getValue());
                }
                NUIvmoc.LNd998w lNd998w = new NUIvmoc.LNd998w(str, z10, list, CollectionsKt.toList(arrayList2));
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
                return lNd998w;
            }
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public static final Set osx7Pl0E(subv8.AAnYcst aAnYcst, String str) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("PRAGMA index_list(`" + str + "`)");
        try {
            int iEszJ2B0a = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "name");
            int iEszJ2B0a2 = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "origin");
            int iEszJ2B0a3 = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "unique");
            if (iEszJ2B0a != -1 && iEszJ2B0a2 != -1 && iEszJ2B0a3 != -1) {
                Set setCreateSetBuilder = SetsKt.createSetBuilder();
                while (lNd998wIqeJCB.iQJlO()) {
                    if (Intrinsics.areEqual("c", lNd998wIqeJCB.xtQACAHT(iEszJ2B0a2))) {
                        NUIvmoc.LNd998w lNd998wIvfTYNl = ivfTYNl(aAnYcst, lNd998wIqeJCB.xtQACAHT(iEszJ2B0a), lNd998wIqeJCB.getLong(iEszJ2B0a3) == 1);
                        if (lNd998wIvfTYNl == null) {
                            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
                            return null;
                        }
                        setCreateSetBuilder.add(lNd998wIvfTYNl);
                    }
                }
                Set setBuild = SetsKt.build(setCreateSetBuilder);
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
                return setBuild;
            }
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }

    public static final Set zDWsfFRp(subv8.AAnYcst aAnYcst, String str) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int iEszJ2B0a = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "id");
            int iEszJ2B0a2 = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "seq");
            int iEszJ2B0a3 = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "table");
            int iEszJ2B0a4 = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "on_delete");
            int iEszJ2B0a5 = VVpVRy.eszJ2B0a(lNd998wIqeJCB, "on_update");
            List listELbhX59K = eLbhX59K(lNd998wIqeJCB);
            lNd998wIqeJCB.reset();
            Set setCreateSetBuilder = SetsKt.createSetBuilder();
            while (lNd998wIqeJCB.iQJlO()) {
                if (lNd998wIqeJCB.getLong(iEszJ2B0a2) == 0) {
                    int i10 = (int) lNd998wIqeJCB.getLong(iEszJ2B0a);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<XbU7b> arrayList3 = new ArrayList();
                    for (Object obj : listELbhX59K) {
                        if (((XbU7b) obj).dUI84() == i10) {
                            arrayList3.add(obj);
                        }
                    }
                    for (XbU7b xbU7b : arrayList3) {
                        arrayList.add(xbU7b.osx7Pl0E());
                        arrayList2.add(xbU7b.oZ7qYn());
                    }
                    setCreateSetBuilder.add(new NUIvmoc.RFQ3AA8(lNd998wIqeJCB.xtQACAHT(iEszJ2B0a3), lNd998wIqeJCB.xtQACAHT(iEszJ2B0a4), lNd998wIqeJCB.xtQACAHT(iEszJ2B0a5), arrayList, arrayList2));
                }
            }
            Set setBuild = SetsKt.build(setCreateSetBuilder);
            AutoCloseableKt.closeFinally(lNd998wIqeJCB, null);
            return setBuild;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(lNd998wIqeJCB, th2);
                throw th3;
            }
        }
    }
}
