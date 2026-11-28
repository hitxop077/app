package androidx.compose.ui.tooling.animation;

import androidx.compose.animation.core.LksRT6;
import androidx.compose.animation.core.ROakya;
import androidx.compose.animation.core.UvR31Td;
import androidx.compose.animation.core.VaiTyLF;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.layout.BgOcqi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KClasses;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd {
    public final Function0 aXYSYCVY;
    public final Set dUI84;
    public final Bv3FS eLbhX59K = new Bv3FS(new O5Z56VT6());
    public final Function0 eszJ2B0a;
    public final C0555N1vNRFSd ivfTYNl;
    public final Set oZ7qYn;
    public final Set osx7Pl0E;
    public final LNd998w zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends JQAVH {
        public AAnYcst(Function1 function1) {
            super(function1);
        }

        public final androidx.compose.animation.core.HicDZW dUI84(tmwql.MY3jR mY3jR) {
            Collection collectionAXYSYCVY = mY3jR.aXYSYCVY();
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionAXYSYCVY) {
                if (Intrinsics.areEqual(((tmwql.RFQ3AA8) obj).osx7Pl0E(), "rememberUpdatedState")) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                CollectionsKt.addAll(arrayList2, ((tmwql.RFQ3AA8) it2.next()).aXYSYCVY());
            }
            List listPlus = CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2);
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = listPlus.iterator();
            while (it3.hasNext()) {
                CollectionsKt.addAll(arrayList3, ((tmwql.RFQ3AA8) it3.next()).eLbhX59K());
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (obj2 instanceof QwG7ExJ) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                arrayList5.add(((QwG7ExJ) it4.next()).getValue());
            }
            ArrayList arrayList6 = new ArrayList();
            for (Object obj3 : arrayList5) {
                if (obj3 instanceof androidx.compose.animation.core.HicDZW) {
                    arrayList6.add(obj3);
                }
            }
            return (androidx.compose.animation.core.HicDZW) CollectionsKt.firstOrNull((List) arrayList6);
        }

        @Override // androidx.compose.ui.tooling.animation.N1vNRFSd.JQAVH
        public boolean eLbhX59K(tmwql.RFQ3AA8 rfq3aa8) {
            tmwql.MY3jR mY3jRZPJpxWz = zPJpxWz(rfq3aa8);
            return (mY3jRZPJpxWz == null || osx7Pl0E(mY3jRZPJpxWz) == null || dUI84(mY3jRZPJpxWz) == null || rjljd6i(mY3jRZPJpxWz) == null) ? false : true;
        }

        @Override // androidx.compose.ui.tooling.animation.N1vNRFSd.JQAVH
        public void eszJ2B0a(Collection collection) {
            aXYSYCVY().addAll(oZ7qYn(collection));
        }

        public final List oZ7qYn(Collection collection) {
            ArrayList<tmwql.MY3jR> arrayList = new ArrayList();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                tmwql.MY3jR mY3jRZPJpxWz = zPJpxWz((tmwql.RFQ3AA8) it2.next());
                if (mY3jRZPJpxWz != null) {
                    arrayList.add(mY3jRZPJpxWz);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (tmwql.MY3jR mY3jR : arrayList) {
                androidx.compose.animation.core.MY3jR mY3jROsx7Pl0E = osx7Pl0E(mY3jR);
                androidx.compose.animation.core.HicDZW hicDZWDUI84 = dUI84(mY3jR);
                FjjWA4N fjjWA4NRjljd6i = rjljd6i(mY3jR);
                RFQ3AA8 rfq3aa8 = null;
                rfq3aa8 = null;
                rfq3aa8 = null;
                if (mY3jROsx7Pl0E != null && hicDZWDUI84 != null && fjjWA4NRjljd6i != null) {
                    if (fjjWA4NRjljd6i.getValue() == null) {
                        fjjWA4NRjljd6i.setValue(new androidx.compose.ui.tooling.animation.HicDZW(mY3jROsx7Pl0E.uYRSwDm()));
                    }
                    Object value = fjjWA4NRjljd6i.getValue();
                    androidx.compose.ui.tooling.animation.HicDZW hicDZW = value instanceof androidx.compose.ui.tooling.animation.HicDZW ? (androidx.compose.ui.tooling.animation.HicDZW) value : null;
                    if (hicDZW == null) {
                        hicDZW = new androidx.compose.ui.tooling.animation.HicDZW(mY3jROsx7Pl0E.uYRSwDm());
                    }
                    rfq3aa8 = new RFQ3AA8(mY3jROsx7Pl0E, hicDZWDUI84, hicDZW);
                }
                if (rfq3aa8 != null) {
                    arrayList2.add(rfq3aa8);
                }
            }
            return arrayList2;
        }

        public final androidx.compose.animation.core.MY3jR osx7Pl0E(tmwql.MY3jR mY3jR) {
            Object next;
            List listEmptyList;
            Object next2;
            Object next3;
            Iterator it2 = mY3jR.eLbhX59K().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!(next instanceof androidx.compose.animation.core.MY3jR));
            if (!(next instanceof androidx.compose.animation.core.MY3jR)) {
                next = null;
            }
            androidx.compose.animation.core.MY3jR mY3jR2 = (androidx.compose.animation.core.MY3jR) next;
            if (mY3jR2 == null || (listEmptyList = CollectionsKt.listOf(mY3jR2)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list = listEmptyList;
            Collection collectionAXYSYCVY = mY3jR.aXYSYCVY();
            ArrayList arrayList = new ArrayList();
            Iterator it3 = collectionAXYSYCVY.iterator();
            while (it3.hasNext()) {
                Iterator it4 = ((tmwql.RFQ3AA8) it3.next()).eLbhX59K().iterator();
                do {
                    if (!it4.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it4.next();
                } while (!(next3 instanceof androidx.compose.animation.core.MY3jR));
                if (!(next3 instanceof androidx.compose.animation.core.MY3jR)) {
                    next3 = null;
                }
                androidx.compose.animation.core.MY3jR mY3jR3 = (androidx.compose.animation.core.MY3jR) next3;
                if (mY3jR3 != null) {
                    arrayList.add(mY3jR3);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it5 = collectionAXYSYCVY.iterator();
            while (it5.hasNext()) {
                tmwql.RFQ3AA8 rfq3aa8IvfTYNl = androidx.compose.ui.tooling.JQAVH.ivfTYNl((tmwql.RFQ3AA8) it5.next(), androidx.compose.ui.tooling.animation.XbU7b.INSTANCE);
                if (rfq3aa8IvfTYNl != null) {
                    arrayList2.add(rfq3aa8IvfTYNl);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                Iterator it7 = ((tmwql.RFQ3AA8) it6.next()).eLbhX59K().iterator();
                do {
                    if (!it7.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it7.next();
                } while (!(next2 instanceof androidx.compose.animation.core.MY3jR));
                if (!(next2 instanceof androidx.compose.animation.core.MY3jR)) {
                    next2 = null;
                }
                androidx.compose.animation.core.MY3jR mY3jR4 = (androidx.compose.animation.core.MY3jR) next2;
                if (mY3jR4 != null) {
                    arrayList3.add(mY3jR4);
                }
            }
            return (androidx.compose.animation.core.MY3jR) CollectionsKt.firstOrNull(CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList3)));
        }

        public final FjjWA4N rjljd6i(tmwql.RFQ3AA8 rfq3aa8) {
            Object next;
            List listEmptyList;
            Object next2;
            Object next3;
            Iterator it2 = rfq3aa8.eLbhX59K().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!(next instanceof FjjWA4N));
            if (!(next instanceof FjjWA4N)) {
                next = null;
            }
            FjjWA4N fjjWA4N = (FjjWA4N) next;
            if (fjjWA4N == null || (listEmptyList = CollectionsKt.listOf(fjjWA4N)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list = listEmptyList;
            Collection collectionAXYSYCVY = rfq3aa8.aXYSYCVY();
            ArrayList arrayList = new ArrayList();
            Iterator it3 = collectionAXYSYCVY.iterator();
            while (it3.hasNext()) {
                Iterator it4 = ((tmwql.RFQ3AA8) it3.next()).eLbhX59K().iterator();
                do {
                    if (!it4.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it4.next();
                } while (!(next3 instanceof FjjWA4N));
                if (!(next3 instanceof FjjWA4N)) {
                    next3 = null;
                }
                FjjWA4N fjjWA4N2 = (FjjWA4N) next3;
                if (fjjWA4N2 != null) {
                    arrayList.add(fjjWA4N2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it5 = collectionAXYSYCVY.iterator();
            while (it5.hasNext()) {
                tmwql.RFQ3AA8 rfq3aa8IvfTYNl = androidx.compose.ui.tooling.JQAVH.ivfTYNl((tmwql.RFQ3AA8) it5.next(), androidx.compose.ui.tooling.animation.XbU7b.INSTANCE);
                if (rfq3aa8IvfTYNl != null) {
                    arrayList2.add(rfq3aa8IvfTYNl);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                Iterator it7 = ((tmwql.RFQ3AA8) it6.next()).eLbhX59K().iterator();
                do {
                    if (!it7.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it7.next();
                } while (!(next2 instanceof FjjWA4N));
                if (!(next2 instanceof FjjWA4N)) {
                    next2 = null;
                }
                FjjWA4N fjjWA4N3 = (FjjWA4N) next2;
                if (fjjWA4N3 != null) {
                    arrayList3.add(fjjWA4N3);
                }
            }
            return (FjjWA4N) CollectionsKt.firstOrNull(CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList3)));
        }

        public final tmwql.MY3jR zPJpxWz(tmwql.RFQ3AA8 rfq3aa8) {
            if (rfq3aa8.zDWsfFRp() == null || !Intrinsics.areEqual(rfq3aa8.osx7Pl0E(), "animateValueAsState")) {
                rfq3aa8 = null;
            }
            if (rfq3aa8 == null || !(rfq3aa8 instanceof tmwql.MY3jR)) {
                return null;
            }
            return (tmwql.MY3jR) rfq3aa8;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends Lambda implements Function1 {
        public AXWzg4r() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m272invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m272invoke(Object obj) {
            ((androidx.compose.ui.tooling.animation.GU39Hcg) N1vNRFSd.this.eszJ2B0a.invoke()).qLLw0g(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends JQAVH {
        public Bv3FS(Function1 function1) {
            super(function1);
        }

        private final tmwql.RFQ3AA8 osx7Pl0E(tmwql.RFQ3AA8 rfq3aa8) {
            if (rfq3aa8.zDWsfFRp() == null || !Intrinsics.areEqual(rfq3aa8.osx7Pl0E(), "updateTransition")) {
                return null;
            }
            return rfq3aa8;
        }

        @Override // androidx.compose.ui.tooling.animation.N1vNRFSd.JQAVH
        public boolean eLbhX59K(tmwql.RFQ3AA8 rfq3aa8) {
            return osx7Pl0E(rfq3aa8) != null;
        }

        @Override // androidx.compose.ui.tooling.animation.N1vNRFSd.JQAVH
        public void eszJ2B0a(Collection collection) {
            Object next;
            Object next2;
            Set setAXYSYCVY = aXYSYCVY();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                tmwql.RFQ3AA8 rfq3aa8Osx7Pl0E = osx7Pl0E((tmwql.RFQ3AA8) it2.next());
                if (rfq3aa8Osx7Pl0E != null) {
                    arrayList.add(rfq3aa8Osx7Pl0E);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Iterator it4 = ((tmwql.RFQ3AA8) it3.next()).eLbhX59K().iterator();
                do {
                    if (!it4.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it4.next();
                } while (!(next2 instanceof ROakya));
                ROakya rOakya = (ROakya) (next2 instanceof ROakya ? next2 : null);
                if (rOakya != null) {
                    arrayList2.add(rOakya);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                tmwql.RFQ3AA8 rfq3aa8IvfTYNl = androidx.compose.ui.tooling.JQAVH.ivfTYNl((tmwql.RFQ3AA8) it5.next(), androidx.compose.ui.tooling.animation.XbU7b.INSTANCE);
                if (rfq3aa8IvfTYNl != null) {
                    arrayList3.add(rfq3aa8IvfTYNl);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                Iterator it7 = ((tmwql.RFQ3AA8) it6.next()).eLbhX59K().iterator();
                do {
                    if (!it7.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it7.next();
                } while (!(next instanceof ROakya));
                if (!(next instanceof ROakya)) {
                    next = null;
                }
                ROakya rOakya2 = (ROakya) next;
                if (rOakya2 != null) {
                    arrayList4.add(rOakya2);
                }
            }
            setAXYSYCVY.addAll(CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList4));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg {
        public static final int eLbhX59K = UvR31Td.osx7Pl0E;
        public final androidx.compose.ui.tooling.animation.HicDZW aXYSYCVY;
        public final UvR31Td eszJ2B0a;

        public GU39Hcg(UvR31Td uvR31Td, androidx.compose.ui.tooling.animation.HicDZW hicDZW) {
            this.eszJ2B0a = uvR31Td;
            this.aXYSYCVY = hicDZW;
        }

        public final androidx.compose.ui.tooling.animation.HicDZW aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GU39Hcg)) {
                return false;
            }
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY);
        }

        public final UvR31Td eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "InfiniteTransitionSearchInfo(infiniteTransition=" + this.eszJ2B0a + ", toolingState=" + this.aXYSYCVY + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends Lambda implements Function1 {
        public Gyx10a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((GU39Hcg) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(GU39Hcg gU39Hcg) {
            ((androidx.compose.ui.tooling.animation.GU39Hcg) N1vNRFSd.this.eszJ2B0a.invoke()).rJCQt16(gU39Hcg);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW extends JQAVH {
        public final KClass eLbhX59K;

        public HicDZW(KClass kClass, Function1 function1) {
            super(function1);
            this.eLbhX59K = kClass;
        }

        public final List dUI84(Collection collection, KClass kClass) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                Object objOsx7Pl0E = osx7Pl0E((tmwql.RFQ3AA8) it2.next(), kClass);
                if (objOsx7Pl0E != null) {
                    arrayList.add(objOsx7Pl0E);
                }
            }
            return arrayList;
        }

        @Override // androidx.compose.ui.tooling.animation.N1vNRFSd.JQAVH
        public boolean eLbhX59K(tmwql.RFQ3AA8 rfq3aa8) {
            return (rfq3aa8.zDWsfFRp() == null || osx7Pl0E(rfq3aa8, this.eLbhX59K) == null) ? false : true;
        }

        @Override // androidx.compose.ui.tooling.animation.N1vNRFSd.JQAVH
        public void eszJ2B0a(Collection collection) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : collection) {
                if (((tmwql.RFQ3AA8) obj).zDWsfFRp() != null) {
                    arrayList.add(obj);
                }
            }
            aXYSYCVY().addAll(CollectionsKt.toSet(dUI84(arrayList, this.eLbhX59K)));
        }

        public final Object osx7Pl0E(tmwql.RFQ3AA8 rfq3aa8, KClass kClass) {
            Object obj;
            Object next;
            Iterator it2 = rfq3aa8.eLbhX59K().iterator();
            do {
                obj = null;
                if (it2.hasNext()) {
                    next = it2.next();
                }
                return KClasses.safeCast(kClass, obj);
            } while (!Intrinsics.areEqual(next != null ? JvmClassMappingKt.getKotlinClass(next.getClass()) : null, kClass));
            obj = next;
            return KClasses.safeCast(kClass, obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class JQAVH {
        public final Set aXYSYCVY = new LinkedHashSet();
        public final Function1 eszJ2B0a;

        public JQAVH(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        public final Set aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public abstract boolean eLbhX59K(tmwql.RFQ3AA8 rfq3aa8);

        public abstract void eszJ2B0a(Collection collection);

        public final void ivfTYNl() {
            List listReversed = CollectionsKt.reversed(this.aXYSYCVY);
            Function1 function1 = this.eszJ2B0a;
            Iterator it2 = listReversed.iterator();
            while (it2.hasNext()) {
                function1.invoke(it2.next());
            }
        }

        public final boolean zDWsfFRp(Collection collection) {
            Collection collection2 = collection;
            if ((collection2 instanceof Collection) && collection2.isEmpty()) {
                return false;
            }
            Iterator it2 = collection2.iterator();
            while (it2.hasNext()) {
                if (eLbhX59K((tmwql.RFQ3AA8) it2.next())) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 extends Lambda implements Function1 {
        public Jg4Z0Io9() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LksRT6) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(LksRT6 lksRT6) {
            ((androidx.compose.ui.tooling.animation.GU39Hcg) N1vNRFSd.this.eszJ2B0a.invoke()).mTWLV(lksRT6);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends Lambda implements Function1 {
        public JmXmcSi() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((VaiTyLF) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(VaiTyLF vaiTyLF) {
            ((androidx.compose.ui.tooling.animation.GU39Hcg) N1vNRFSd.this.eszJ2B0a.invoke()).jAM6dcNA(vaiTyLF);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends JQAVH {
        public LNd998w(Function1 function1) {
            super(function1);
        }

        @Override // androidx.compose.ui.tooling.animation.N1vNRFSd.JQAVH
        public boolean eLbhX59K(tmwql.RFQ3AA8 rfq3aa8) {
            return osx7Pl0E(rfq3aa8) != null;
        }

        @Override // androidx.compose.ui.tooling.animation.N1vNRFSd.JQAVH
        public void eszJ2B0a(Collection collection) {
            Object next;
            Object next2;
            Set setAXYSYCVY = aXYSYCVY();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                tmwql.RFQ3AA8 rfq3aa8Osx7Pl0E = osx7Pl0E((tmwql.RFQ3AA8) it2.next());
                if (rfq3aa8Osx7Pl0E != null) {
                    arrayList.add(rfq3aa8Osx7Pl0E);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Iterator it4 = ((tmwql.RFQ3AA8) it3.next()).eLbhX59K().iterator();
                do {
                    if (!it4.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it4.next();
                } while (!(next2 instanceof ROakya));
                ROakya rOakya = (ROakya) (next2 instanceof ROakya ? next2 : null);
                if (rOakya != null) {
                    arrayList2.add(rOakya);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                tmwql.RFQ3AA8 rfq3aa8IvfTYNl = androidx.compose.ui.tooling.JQAVH.ivfTYNl((tmwql.RFQ3AA8) it5.next(), androidx.compose.ui.tooling.animation.XbU7b.INSTANCE);
                if (rfq3aa8IvfTYNl != null) {
                    arrayList3.add(rfq3aa8IvfTYNl);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                Iterator it7 = ((tmwql.RFQ3AA8) it6.next()).eLbhX59K().iterator();
                do {
                    if (!it7.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it7.next();
                } while (!(next instanceof ROakya));
                if (!(next instanceof ROakya)) {
                    next = null;
                }
                ROakya rOakya2 = (ROakya) next;
                if (rOakya2 != null) {
                    arrayList4.add(rOakya2);
                }
            }
            setAXYSYCVY.addAll(CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList4));
        }

        public final tmwql.RFQ3AA8 osx7Pl0E(tmwql.RFQ3AA8 rfq3aa8) {
            Object obj = null;
            if (rfq3aa8.zDWsfFRp() == null || !Intrinsics.areEqual(rfq3aa8.osx7Pl0E(), "AnimatedContent")) {
                rfq3aa8 = null;
            }
            if (rfq3aa8 == null) {
                return null;
            }
            for (Object obj2 : rfq3aa8.aXYSYCVY()) {
                if (Intrinsics.areEqual(((tmwql.RFQ3AA8) obj2).osx7Pl0E(), "updateTransition")) {
                    obj = obj2;
                    break;
                }
            }
            return (tmwql.RFQ3AA8) obj;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends HicDZW {
        public Lx1jI(Function1 function1) {
            super(Reflection.getOrCreateKotlinClass(VaiTyLF.class), function1);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JQAVH {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            public static final AAnYcst INSTANCE = new AAnYcst();

            public AAnYcst() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(androidx.compose.ui.JQAVH.AAnYcst aAnYcst) {
                return Boolean.valueOf(Intrinsics.areEqual(aAnYcst.getClass().getName(), "androidx.compose.animation.SizeAnimationModifierElement"));
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.tooling.animation.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0554MY3jR extends Lambda implements Function1 {
            public C0554MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(androidx.compose.ui.JQAVH.AAnYcst aAnYcst) {
                boolean z10;
                if (Intrinsics.areEqual(aAnYcst.getClass().getName(), "androidx.compose.animation.SizeAnimationModifierElement")) {
                    MY3jR.this.aXYSYCVY().add(aAnYcst);
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            }
        }

        public MY3jR(Function1 function1) {
            super(function1);
        }

        @Override // androidx.compose.ui.tooling.animation.N1vNRFSd.JQAVH
        public boolean eLbhX59K(tmwql.RFQ3AA8 rfq3aa8) {
            if (rfq3aa8.ivfTYNl().isEmpty()) {
                return false;
            }
            List listIvfTYNl = rfq3aa8.ivfTYNl();
            if ((listIvfTYNl instanceof Collection) && listIvfTYNl.isEmpty()) {
                return false;
            }
            Iterator it2 = listIvfTYNl.iterator();
            while (it2.hasNext()) {
                if (((BgOcqi) it2.next()).eszJ2B0a().eLbhX59K(AAnYcst.INSTANCE)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.compose.ui.tooling.animation.N1vNRFSd.JQAVH
        public void eszJ2B0a(Collection collection) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : collection) {
                if (!((tmwql.RFQ3AA8) obj).ivfTYNl().isEmpty()) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Iterator it3 = ((tmwql.RFQ3AA8) it2.next()).ivfTYNl().iterator();
                while (it3.hasNext()) {
                    ((BgOcqi) it3.next()).eszJ2B0a().eLbhX59K(new C0554MY3jR());
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.tooling.animation.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0555N1vNRFSd extends JQAVH {
        public C0555N1vNRFSd(Function1 function1) {
            super(function1);
        }

        private final tmwql.RFQ3AA8 osx7Pl0E(tmwql.RFQ3AA8 rfq3aa8) {
            Object obj = null;
            if (rfq3aa8.zDWsfFRp() == null || !Intrinsics.areEqual(rfq3aa8.osx7Pl0E(), "AnimatedVisibility")) {
                rfq3aa8 = null;
            }
            if (rfq3aa8 == null) {
                return null;
            }
            for (Object obj2 : rfq3aa8.aXYSYCVY()) {
                if (Intrinsics.areEqual(((tmwql.RFQ3AA8) obj2).osx7Pl0E(), "updateTransition")) {
                    obj = obj2;
                    break;
                }
            }
            return (tmwql.RFQ3AA8) obj;
        }

        @Override // androidx.compose.ui.tooling.animation.N1vNRFSd.JQAVH
        public boolean eLbhX59K(tmwql.RFQ3AA8 rfq3aa8) {
            return osx7Pl0E(rfq3aa8) != null;
        }

        @Override // androidx.compose.ui.tooling.animation.N1vNRFSd.JQAVH
        public void eszJ2B0a(Collection collection) {
            Object next;
            Object next2;
            Set setAXYSYCVY = aXYSYCVY();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                tmwql.RFQ3AA8 rfq3aa8Osx7Pl0E = osx7Pl0E((tmwql.RFQ3AA8) it2.next());
                if (rfq3aa8Osx7Pl0E != null) {
                    arrayList.add(rfq3aa8Osx7Pl0E);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Iterator it4 = ((tmwql.RFQ3AA8) it3.next()).eLbhX59K().iterator();
                do {
                    if (!it4.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it4.next();
                } while (!(next2 instanceof ROakya));
                ROakya rOakya = (ROakya) (next2 instanceof ROakya ? next2 : null);
                if (rOakya != null) {
                    arrayList2.add(rOakya);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                tmwql.RFQ3AA8 rfq3aa8IvfTYNl = androidx.compose.ui.tooling.JQAVH.ivfTYNl((tmwql.RFQ3AA8) it5.next(), androidx.compose.ui.tooling.animation.XbU7b.INSTANCE);
                if (rfq3aa8IvfTYNl != null) {
                    arrayList3.add(rfq3aa8IvfTYNl);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                Iterator it7 = ((tmwql.RFQ3AA8) it6.next()).eLbhX59K().iterator();
                do {
                    if (!it7.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it7.next();
                } while (!(next instanceof ROakya));
                if (!(next instanceof ROakya)) {
                    next = null;
                }
                ROakya rOakya2 = (ROakya) next;
                if (rOakya2 != null) {
                    arrayList4.add(rOakya2);
                }
            }
            setAXYSYCVY.addAll(CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList4));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends Lambda implements Function1 {
        public static final NUIvmoc INSTANCE = new NUIvmoc();

        public NUIvmoc() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(tmwql.RFQ3AA8 rfq3aa8) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends Lambda implements Function1 {
        public O5Z56VT6() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ROakya) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(ROakya rOakya) {
            ((androidx.compose.ui.tooling.animation.GU39Hcg) N1vNRFSd.this.eszJ2B0a.invoke()).rtsRj(rOakya);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final androidx.compose.animation.core.HicDZW aXYSYCVY;
        public final androidx.compose.ui.tooling.animation.HicDZW eLbhX59K;
        public final androidx.compose.animation.core.MY3jR eszJ2B0a;

        public RFQ3AA8(androidx.compose.animation.core.MY3jR mY3jR, androidx.compose.animation.core.HicDZW hicDZW, androidx.compose.ui.tooling.animation.HicDZW hicDZW2) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = hicDZW;
            this.eLbhX59K = hicDZW2;
        }

        public final androidx.compose.animation.core.HicDZW aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final androidx.compose.ui.tooling.animation.HicDZW eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K);
        }

        public final androidx.compose.animation.core.MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "AnimateXAsStateSearchInfo(animatable=" + this.eszJ2B0a + ", animationSpec=" + this.aXYSYCVY + ", toolingState=" + this.eLbhX59K + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends Lambda implements Function1 {
        public SFMiYa() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ROakya) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(ROakya rOakya) {
            ((androidx.compose.ui.tooling.animation.GU39Hcg) N1vNRFSd.this.eszJ2B0a.invoke()).uTIfLNK0(rOakya);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends Lambda implements Function1 {
        public U080F() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ROakya) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(ROakya rOakya) {
            ((androidx.compose.ui.tooling.animation.GU39Hcg) N1vNRFSd.this.eszJ2B0a.invoke()).uYRSwDm(rOakya, N1vNRFSd.this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends Lambda implements Function1 {
        public static final VI3TfJlk INSTANCE = new VI3TfJlk();

        public VI3TfJlk() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(tmwql.RFQ3AA8 rfq3aa8) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends Lambda implements Function1 {
        public VVpVRy() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((RFQ3AA8) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(RFQ3AA8 rfq3aa8) {
            ((androidx.compose.ui.tooling.animation.GU39Hcg) N1vNRFSd.this.eszJ2B0a.invoke()).q1ORKN(rfq3aa8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends JQAVH {
        public W7Cnq5(Function1 function1) {
            super(function1);
        }

        private final FjjWA4N dUI84(tmwql.RFQ3AA8 rfq3aa8) {
            Object next;
            Collection collectionELbhX59K = rfq3aa8.eLbhX59K();
            Collection collectionAXYSYCVY = rfq3aa8.aXYSYCVY();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = collectionAXYSYCVY.iterator();
            while (it2.hasNext()) {
                CollectionsKt.addAll(arrayList, ((tmwql.RFQ3AA8) it2.next()).aXYSYCVY());
            }
            List listPlus = CollectionsKt.plus(collectionAXYSYCVY, (Iterable) arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = listPlus.iterator();
            while (it3.hasNext()) {
                CollectionsKt.addAll(arrayList2, ((tmwql.RFQ3AA8) it3.next()).eLbhX59K());
            }
            Iterator it4 = CollectionsKt.plus(collectionELbhX59K, (Iterable) arrayList2).iterator();
            do {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
            } while (!(next instanceof FjjWA4N));
            return (FjjWA4N) (next instanceof FjjWA4N ? next : null);
        }

        private final tmwql.MY3jR oZ7qYn(tmwql.RFQ3AA8 rfq3aa8) {
            if (rfq3aa8.zDWsfFRp() == null || !Intrinsics.areEqual(rfq3aa8.osx7Pl0E(), "rememberInfiniteTransition")) {
                rfq3aa8 = null;
            }
            if (rfq3aa8 == null || !(rfq3aa8 instanceof tmwql.MY3jR)) {
                return null;
            }
            return (tmwql.MY3jR) rfq3aa8;
        }

        private final List osx7Pl0E(Collection collection) {
            GU39Hcg gU39Hcg;
            Object next;
            ArrayList<tmwql.MY3jR> arrayList = new ArrayList();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                tmwql.MY3jR mY3jROZ7qYn = oZ7qYn((tmwql.RFQ3AA8) it2.next());
                if (mY3jROZ7qYn != null) {
                    arrayList.add(mY3jROZ7qYn);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (tmwql.MY3jR mY3jR : arrayList) {
                Collection collectionELbhX59K = mY3jR.eLbhX59K();
                Collection collectionAXYSYCVY = mY3jR.aXYSYCVY();
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = collectionAXYSYCVY.iterator();
                while (it3.hasNext()) {
                    CollectionsKt.addAll(arrayList3, ((tmwql.RFQ3AA8) it3.next()).eLbhX59K());
                }
                Iterator it4 = CollectionsKt.plus(collectionELbhX59K, (Iterable) arrayList3).iterator();
                do {
                    gU39Hcg = null;
                    gU39Hcg = null;
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                } while (!(next instanceof UvR31Td));
                if (!(next instanceof UvR31Td)) {
                    next = null;
                }
                UvR31Td uvR31Td = (UvR31Td) next;
                FjjWA4N fjjWA4NDUI84 = dUI84(mY3jR);
                if (uvR31Td != null && fjjWA4NDUI84 != null) {
                    if (fjjWA4NDUI84.getValue() == null) {
                        fjjWA4NDUI84.setValue(new androidx.compose.ui.tooling.animation.HicDZW(0L));
                    }
                    Object value = fjjWA4NDUI84.getValue();
                    androidx.compose.ui.tooling.animation.HicDZW hicDZW = value instanceof androidx.compose.ui.tooling.animation.HicDZW ? (androidx.compose.ui.tooling.animation.HicDZW) value : null;
                    if (hicDZW == null) {
                        hicDZW = new androidx.compose.ui.tooling.animation.HicDZW(0L);
                    }
                    gU39Hcg = new GU39Hcg(uvR31Td, hicDZW);
                }
                if (gU39Hcg != null) {
                    arrayList2.add(gU39Hcg);
                }
            }
            return arrayList2;
        }

        @Override // androidx.compose.ui.tooling.animation.N1vNRFSd.JQAVH
        public boolean eLbhX59K(tmwql.RFQ3AA8 rfq3aa8) {
            Object next;
            if (oZ7qYn(rfq3aa8) != null) {
                Collection collectionELbhX59K = rfq3aa8.eLbhX59K();
                Collection collectionAXYSYCVY = rfq3aa8.aXYSYCVY();
                ArrayList arrayList = new ArrayList();
                Iterator it2 = collectionAXYSYCVY.iterator();
                while (it2.hasNext()) {
                    CollectionsKt.addAll(arrayList, ((tmwql.RFQ3AA8) it2.next()).eLbhX59K());
                }
                Iterator it3 = CollectionsKt.plus(collectionELbhX59K, (Iterable) arrayList).iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!(next instanceof UvR31Td));
                if (((UvR31Td) (next instanceof UvR31Td ? next : null)) != null && dUI84(rfq3aa8) != null) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.compose.ui.tooling.animation.N1vNRFSd.JQAVH
        public void eszJ2B0a(Collection collection) {
            aXYSYCVY().addAll(osx7Pl0E(collection));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends HicDZW {
        public XbU7b(Function1 function1) {
            super(Reflection.getOrCreateKotlinClass(LksRT6.class), function1);
        }
    }

    public N1vNRFSd(Function0 function0, Function0 function1) {
        this.eszJ2B0a = function0;
        this.aXYSYCVY = function1;
        LNd998w lNd998w = new LNd998w(new SFMiYa());
        this.zDWsfFRp = lNd998w;
        this.ivfTYNl = new C0555N1vNRFSd(new U080F());
        Set setDUI84 = dUI84();
        this.osx7Pl0E = setDUI84;
        Set setPlus = SetsKt.plus(setDUI84, (Iterable) oZ7qYn());
        this.dUI84 = setPlus;
        this.oZ7qYn = SetsKt.plus(setPlus, (Iterable) SetsKt.setOf(lNd998w));
    }

    public final Set dUI84() {
        return SetsKt.plus(SetsKt.plus(SetsKt.plus(SetsKt.setOf((Object[]) new JQAVH[]{this.eLbhX59K, this.ivfTYNl}), (Iterable) eLbhX59K()), (Iterable) ivfTYNl()), (Iterable) (androidx.compose.ui.tooling.animation.AAnYcst.ivfTYNl.eszJ2B0a() ? SetsKt.setOf(this.zDWsfFRp) : SetsKt.emptySet()));
    }

    public final Collection eLbhX59K() {
        return androidx.compose.ui.tooling.animation.MY3jR.dUI84.eszJ2B0a() ? SetsKt.setOf(new AAnYcst(new VVpVRy())) : CollectionsKt.emptyList();
    }

    public final Set ivfTYNl() {
        return androidx.compose.ui.tooling.animation.W7Cnq5.osx7Pl0E.eszJ2B0a() ? SetsKt.setOf(new W7Cnq5(new Gyx10a())) : SetsKt.emptySet();
    }

    public final Collection oZ7qYn() {
        return androidx.compose.ui.tooling.animation.VVpVRy.ivfTYNl.aXYSYCVY() ? SetsKt.setOf((Object[]) new JQAVH[]{new MY3jR(new AXWzg4r()), new Lx1jI(new JmXmcSi()), new XbU7b(new Jg4Z0Io9())}) : CollectionsKt.emptyList();
    }

    public final boolean osx7Pl0E(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return false;
        }
        Iterator it2 = collection2.iterator();
        while (it2.hasNext()) {
            List listAXYSYCVY = androidx.compose.ui.tooling.JQAVH.aXYSYCVY((tmwql.RFQ3AA8) it2.next(), NUIvmoc.INSTANCE);
            Set set = this.osx7Pl0E;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    if (((JQAVH) it3.next()).zDWsfFRp(listAXYSYCVY)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void zDWsfFRp(Collection collection) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            List listAXYSYCVY = androidx.compose.ui.tooling.JQAVH.aXYSYCVY((tmwql.RFQ3AA8) it2.next(), VI3TfJlk.INSTANCE);
            Iterator it3 = this.oZ7qYn.iterator();
            while (it3.hasNext()) {
                ((JQAVH) it3.next()).eszJ2B0a(listAXYSYCVY);
            }
            this.eLbhX59K.aXYSYCVY().removeAll(this.ivfTYNl.aXYSYCVY());
            this.eLbhX59K.aXYSYCVY().removeAll(this.zDWsfFRp.aXYSYCVY());
        }
        Iterator it4 = this.dUI84.iterator();
        while (it4.hasNext()) {
            ((JQAVH) it4.next()).ivfTYNl();
        }
    }
}
