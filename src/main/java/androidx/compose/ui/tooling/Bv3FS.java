package androidx.compose.ui.tooling;

import androidx.compose.ui.layout.IMpOqqn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Bv3FS {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ Lx1jI $rootToAttach;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Lx1jI lx1jI) {
            super(1);
            this.$rootToAttach = lx1jI;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Pair<? extends IMpOqqn, Lx1jI> pair) {
            return Boolean.valueOf(!Intrinsics.areEqual(pair.getSecond().eszJ2B0a(), this.$rootToAttach));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Map<IMpOqqn, List<Pair<IMpOqqn, Lx1jI>>> $shadowNodesWithLayoutInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Map<IMpOqqn, ? extends List<? extends Pair<? extends IMpOqqn, Lx1jI>>> map) {
            super(1);
            this.$shadowNodesWithLayoutInfo = map;
        }

        @Override // kotlin.jvm.functions.Function1
        public final List<Pair<IMpOqqn, Lx1jI>> invoke(Lx1jI lx1jI) {
            Map<IMpOqqn, List<Pair<IMpOqqn, Lx1jI>>> map = this.$shadowNodesWithLayoutInfo;
            IMpOqqn iMpOqqnZDWsfFRp = lx1jI.zDWsfFRp();
            List<Pair<IMpOqqn, Lx1jI>> list = map.get(iMpOqqnZDWsfFRp != null ? iMpOqqnZDWsfFRp.c1pvtY() : null);
            return list == null ? CollectionsKt.emptyList() : list;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Lx1jI invoke(Pair<? extends IMpOqqn, Lx1jI> pair) {
            return pair.component2();
        }
    }

    public static final List eszJ2B0a(List list) {
        if (list.size() < 2) {
            return list;
        }
        List list2 = list;
        ArrayList<Lx1jI> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(new Lx1jI((SFMiYa) it2.next()));
        }
        ArrayList<Lx1jI> arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            CollectionsKt.addAll(arrayList2, ((Lx1jI) it3.next()).aXYSYCVY());
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (Lx1jI lx1jI : arrayList2) {
            arrayList3.add(TuplesKt.to(lx1jI.zDWsfFRp(), lx1jI));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            if (((Pair) obj).getFirst() != null) {
                arrayList4.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList4) {
            IMpOqqn iMpOqqn = (IMpOqqn) ((Pair) obj2).getFirst();
            Object arrayList5 = linkedHashMap.get(iMpOqqn);
            if (arrayList5 == null) {
                arrayList5 = new ArrayList();
                linkedHashMap.put(iMpOqqn, arrayList5);
            }
            ((List) arrayList5).add(obj2);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(arrayList);
        for (Lx1jI lx1jI2 : arrayList) {
            Lx1jI lx1jI3 = (Lx1jI) SequencesKt.firstOrNull(SequencesKt.map(SequencesKt.filter(SequencesKt.flatMapIterable(lx1jI2.aXYSYCVY(), new MY3jR(linkedHashMap)), new AAnYcst(lx1jI2)), RFQ3AA8.INSTANCE));
            if (lx1jI3 != null) {
                lx1jI2.ivfTYNl(lx1jI3);
                linkedHashSet.remove(lx1jI2);
            }
        }
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(linkedHashSet, 10));
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((Lx1jI) it4.next()).osx7Pl0E());
        }
        return arrayList6;
    }
}
