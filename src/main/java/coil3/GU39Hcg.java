package coil3;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg {
    public final List aXYSYCVY;
    public final Lazy dUI84;
    public final List eLbhX59K;
    public final List eszJ2B0a;
    public List ivfTYNl;
    public final Lazy osx7Pl0E;
    public List zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final List aXYSYCVY;
        public final List eLbhX59K;
        public final List eszJ2B0a;
        public final List ivfTYNl;
        public final List zDWsfFRp;

        public MY3jR(GU39Hcg gU39Hcg) {
            this.eszJ2B0a = CollectionsKt.toMutableList((Collection) gU39Hcg.dUI84());
            this.aXYSYCVY = CollectionsKt.toMutableList((Collection) gU39Hcg.rjljd6i());
            this.eLbhX59K = CollectionsKt.toMutableList((Collection) gU39Hcg.oZ7qYn());
            List<Pair> listOsx7Pl0E = gU39Hcg.osx7Pl0E();
            ArrayList arrayList = new ArrayList();
            for (final Pair pair : listOsx7Pl0E) {
                arrayList.add(new Function0() { // from class: coil3.LNd998w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GU39Hcg.MY3jR.ivfTYNl(pair);
                    }
                });
            }
            this.zDWsfFRp = arrayList;
            List<coil3.decode.HicDZW.MY3jR> listIvfTYNl = gU39Hcg.ivfTYNl();
            ArrayList arrayList2 = new ArrayList();
            for (final coil3.decode.HicDZW.MY3jR mY3jR : listIvfTYNl) {
                arrayList2.add(new Function0() { // from class: coil3.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GU39Hcg.MY3jR.osx7Pl0E(mY3jR);
                    }
                });
            }
            this.ivfTYNl = arrayList2;
        }

        public static final List ivfTYNl(Pair pair) {
            return CollectionsKt.listOf(pair);
        }

        public static final List osx7Pl0E(coil3.decode.HicDZW.MY3jR mY3jR) {
            return CollectionsKt.listOf(mY3jR);
        }

        public static final List q1ORKN(coil3.decode.HicDZW.MY3jR mY3jR) {
            return CollectionsKt.listOf(mY3jR);
        }

        public static final List uTIfLNK0(giabc.JQAVH.MY3jR mY3jR, KClass kClass) {
            return CollectionsKt.listOf(TuplesKt.to(mY3jR, kClass));
        }

        public final MY3jR dUI84(final coil3.decode.HicDZW.MY3jR mY3jR) {
            this.ivfTYNl.add(new Function0() { // from class: coil3.W7Cnq5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GU39Hcg.MY3jR.q1ORKN(mY3jR);
                }
            });
            return this;
        }

        public final List jAM6dcNA() {
            return this.zDWsfFRp;
        }

        public final GU39Hcg mTWLV() {
            return new GU39Hcg(coil3.util.RFQ3AA8.eLbhX59K(this.eszJ2B0a), coil3.util.RFQ3AA8.eLbhX59K(this.aXYSYCVY), coil3.util.RFQ3AA8.eLbhX59K(this.eLbhX59K), coil3.util.RFQ3AA8.eLbhX59K(this.zDWsfFRp), coil3.util.RFQ3AA8.eLbhX59K(this.ivfTYNl), null);
        }

        public final MY3jR oZ7qYn(coil3.intercept.LNd998w lNd998w) {
            this.eszJ2B0a.add(lNd998w);
            return this;
        }

        public final MY3jR qLLw0g(wr6ejf8.RFQ3AA8 rfq3aa8, KClass kClass) {
            this.eLbhX59K.add(TuplesKt.to(rfq3aa8, kClass));
            return this;
        }

        public final List rJCQt16() {
            return this.ivfTYNl;
        }

        public final MY3jR rjljd6i(final giabc.JQAVH.MY3jR mY3jR, final KClass kClass) {
            this.zDWsfFRp.add(new Function0() { // from class: coil3.XbU7b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GU39Hcg.MY3jR.uTIfLNK0(mY3jR, kClass);
                }
            });
            return this;
        }

        public final MY3jR uYRSwDm(Function0 function0) {
            this.ivfTYNl.add(function0);
            return this;
        }

        public final MY3jR yxejkub(Function0 function0) {
            this.zDWsfFRp.add(function0);
            return this;
        }

        public final MY3jR zPJpxWz(kk6cju.RFQ3AA8 rfq3aa8, KClass kClass) {
            this.aXYSYCVY.add(TuplesKt.to(rfq3aa8, kClass));
            return this;
        }
    }

    public /* synthetic */ GU39Hcg(List list, List list2, List list3, List list4, List list5, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, list4, list5);
    }

    public static final List eLbhX59K(GU39Hcg gU39Hcg) {
        List list = gU39Hcg.ivfTYNl;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            CollectionsKt.addAll(arrayList, (List) ((Function0) list.get(i10)).invoke());
        }
        gU39Hcg.ivfTYNl = CollectionsKt.emptyList();
        return arrayList;
    }

    public static final List zDWsfFRp(GU39Hcg gU39Hcg) {
        List list = gU39Hcg.zDWsfFRp;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            CollectionsKt.addAll(arrayList, (List) ((Function0) list.get(i10)).invoke());
        }
        gU39Hcg.zDWsfFRp = CollectionsKt.emptyList();
        return arrayList;
    }

    public final List dUI84() {
        return this.eszJ2B0a;
    }

    public final List ivfTYNl() {
        return (List) this.dUI84.getValue();
    }

    public final List oZ7qYn() {
        return this.eLbhX59K;
    }

    public final List osx7Pl0E() {
        return (List) this.osx7Pl0E.getValue();
    }

    public final Pair q1ORKN(giabc.U080F u080f, aa9a0.SFMiYa sFMiYa, NUIvmoc nUIvmoc, int i10) {
        int size = ivfTYNl().size();
        while (i10 < size) {
            coil3.decode.HicDZW hicDZWEszJ2B0a = ((coil3.decode.HicDZW.MY3jR) ivfTYNl().get(i10)).eszJ2B0a(u080f, sFMiYa, nUIvmoc);
            if (hicDZWEszJ2B0a != null) {
                return TuplesKt.to(hicDZWEszJ2B0a, Integer.valueOf(i10));
            }
            i10++;
        }
        return null;
    }

    public final MY3jR qLLw0g() {
        return new MY3jR(this);
    }

    public final List rjljd6i() {
        return this.aXYSYCVY;
    }

    public final Pair uTIfLNK0(Object obj, aa9a0.SFMiYa sFMiYa, NUIvmoc nUIvmoc, int i10) {
        int size = osx7Pl0E().size();
        while (i10 < size) {
            Pair pair = (Pair) osx7Pl0E().get(i10);
            giabc.JQAVH.MY3jR mY3jR = (giabc.JQAVH.MY3jR) pair.component1();
            if (((KClass) pair.component2()).isInstance(obj)) {
                Intrinsics.checkNotNull(mY3jR, "null cannot be cast to non-null type coil3.fetch.Fetcher.Factory<kotlin.Any>");
                giabc.JQAVH jqavhEszJ2B0a = mY3jR.eszJ2B0a(obj, sFMiYa, nUIvmoc);
                if (jqavhEszJ2B0a != null) {
                    return TuplesKt.to(jqavhEszJ2B0a, Integer.valueOf(i10));
                }
            }
            i10++;
        }
        return null;
    }

    public final Object zPJpxWz(Object obj, aa9a0.SFMiYa sFMiYa) {
        List list = this.aXYSYCVY;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Pair pair = (Pair) list.get(i10);
            kk6cju.RFQ3AA8 rfq3aa8 = (kk6cju.RFQ3AA8) pair.component1();
            if (((KClass) pair.component2()).isInstance(obj)) {
                Intrinsics.checkNotNull(rfq3aa8, "null cannot be cast to non-null type coil3.map.Mapper<kotlin.Any, *>");
                Object objEszJ2B0a = rfq3aa8.eszJ2B0a(obj, sFMiYa);
                if (objEszJ2B0a != null) {
                    obj = objEszJ2B0a;
                }
            }
        }
        return obj;
    }

    public GU39Hcg(List list, List list2, List list3, List list4, List list5) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = list2;
        this.eLbhX59K = list3;
        this.zDWsfFRp = list4;
        this.ivfTYNl = list5;
        this.osx7Pl0E = LazyKt.lazy(new Function0() { // from class: coil3.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GU39Hcg.zDWsfFRp(this.njNibPNp);
            }
        });
        this.dUI84 = LazyKt.lazy(new Function0() { // from class: coil3.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GU39Hcg.eLbhX59K(this.njNibPNp);
            }
        });
    }

    public GU39Hcg() {
        this(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
    }
}
