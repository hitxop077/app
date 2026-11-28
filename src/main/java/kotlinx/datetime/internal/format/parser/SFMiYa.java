package kotlinx.datetime.internal.format.parser;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class SFMiYa {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(HicDZW it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return "position " + it2.aXYSYCVY() + ": '" + ((String) it2.eszJ2B0a().invoke()) + '\'';
        }
    }

    public static final Gyx10a aXYSYCVY(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Gyx10a gyx10a = new Gyx10a(CollectionsKt.emptyList(), CollectionsKt.emptyList());
        if (!list.isEmpty()) {
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                gyx10a = eLbhX59K((Gyx10a) listIterator.previous(), gyx10a);
            }
        }
        return zDWsfFRp(gyx10a, CollectionsKt.emptyList());
    }

    public static final Gyx10a eLbhX59K(Gyx10a gyx10a, Gyx10a gyx10a2) {
        if (gyx10a.eszJ2B0a().isEmpty()) {
            return new Gyx10a(CollectionsKt.plus((Collection) gyx10a.aXYSYCVY(), (Iterable) gyx10a2.aXYSYCVY()), gyx10a2.eszJ2B0a());
        }
        List listAXYSYCVY = gyx10a.aXYSYCVY();
        List listEszJ2B0a = gyx10a.eszJ2B0a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listEszJ2B0a, 10));
        Iterator it2 = listEszJ2B0a.iterator();
        while (it2.hasNext()) {
            arrayList.add(eLbhX59K((Gyx10a) it2.next(), gyx10a2));
        }
        return new Gyx10a(listAXYSYCVY, arrayList);
    }

    public static final String ivfTYNl(List list) {
        if (list.size() != 1) {
            String string = ((StringBuilder) CollectionsKt___CollectionsKt.joinTo(list, new StringBuilder(list.size() * 33), (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "Errors: ", (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? p497q7.SFMiYa.ELLIPSIZE : null, (124 & 64) != 0 ? null : MY3jR.INSTANCE)).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "Position " + ((HicDZW) list.get(0)).aXYSYCVY() + ": " + ((String) ((HicDZW) list.get(0)).eszJ2B0a().invoke());
    }

    public static final Gyx10a zDWsfFRp(Gyx10a gyx10a, List list) {
        List listListOf;
        ArrayList arrayList = new ArrayList();
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        List mutableList2 = null;
        for (U080F u080f : gyx10a.aXYSYCVY()) {
            if (u080f instanceof GU39Hcg) {
                if (mutableList2 != null) {
                    mutableList2.addAll(((GU39Hcg) u080f).eLbhX59K());
                } else {
                    mutableList2 = CollectionsKt.toMutableList((Collection) ((GU39Hcg) u080f).eLbhX59K());
                }
            } else if (u080f instanceof JmXmcSi) {
                mutableList.add(u080f);
            } else {
                if (mutableList2 != null) {
                    arrayList.add(new GU39Hcg(mutableList2));
                    mutableList2 = null;
                }
                arrayList.add(u080f);
            }
        }
        List listEszJ2B0a = gyx10a.eszJ2B0a();
        List arrayList2 = new ArrayList();
        Iterator it2 = listEszJ2B0a.iterator();
        while (it2.hasNext()) {
            Gyx10a gyx10aZDWsfFRp = zDWsfFRp((Gyx10a) it2.next(), mutableList);
            if (gyx10aZDWsfFRp.aXYSYCVY().isEmpty()) {
                List listEszJ2B0a2 = gyx10aZDWsfFRp.eszJ2B0a();
                if (listEszJ2B0a2.isEmpty()) {
                    listEszJ2B0a2 = CollectionsKt.listOf(gyx10aZDWsfFRp);
                }
                listListOf = listEszJ2B0a2;
            } else {
                listListOf = CollectionsKt.listOf(gyx10aZDWsfFRp);
            }
            CollectionsKt.addAll(arrayList2, listListOf);
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = CollectionsKt.listOf(new Gyx10a(mutableList, CollectionsKt.emptyList()));
        }
        List list2 = arrayList2;
        if (mutableList2 == null) {
            return new Gyx10a(arrayList, list2);
        }
        List<Gyx10a> list3 = list2;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                U080F u080f2 = (U080F) CollectionsKt.firstOrNull(((Gyx10a) it3.next()).aXYSYCVY());
                if (u080f2 != null && (u080f2 instanceof GU39Hcg)) {
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    for (Gyx10a gyx10a2 : list3) {
                        U080F u080f3 = (U080F) CollectionsKt.firstOrNull(gyx10a2.aXYSYCVY());
                        arrayList3.add(u080f3 instanceof GU39Hcg ? new Gyx10a(CollectionsKt.plus((Collection) CollectionsKt.listOf(new GU39Hcg(CollectionsKt.plus((Collection) mutableList2, (Iterable) ((GU39Hcg) u080f3).eLbhX59K()))), (Iterable) CollectionsKt.drop(gyx10a2.aXYSYCVY(), 1)), gyx10a2.eszJ2B0a()) : u080f3 == null ? new Gyx10a(CollectionsKt.listOf(new GU39Hcg(mutableList2)), gyx10a2.eszJ2B0a()) : new Gyx10a(CollectionsKt.plus((Collection) CollectionsKt.listOf(new GU39Hcg(mutableList2)), (Iterable) gyx10a2.aXYSYCVY()), gyx10a2.eszJ2B0a()));
                    }
                    return new Gyx10a(arrayList, arrayList3);
                }
            }
        }
        arrayList.add(new GU39Hcg(mutableList2));
        return new Gyx10a(arrayList, list2);
    }
}
