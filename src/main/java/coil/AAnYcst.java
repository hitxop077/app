package coil;

import azd8af.Lx1jI;
import coil.decode.HicDZW;
import coil.fetch.VVpVRy;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public final List aXYSYCVY;
    public final List eLbhX59K;
    public final List eszJ2B0a;
    public final List ivfTYNl;
    public final List zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final List aXYSYCVY;
        public final List eLbhX59K;
        public final List eszJ2B0a;
        public final List ivfTYNl;
        public final List zDWsfFRp;

        public MY3jR(AAnYcst aAnYcst) {
            this.eszJ2B0a = CollectionsKt.toMutableList((Collection) aAnYcst.eLbhX59K());
            this.aXYSYCVY = CollectionsKt.toMutableList((Collection) aAnYcst.ivfTYNl());
            this.eLbhX59K = CollectionsKt.toMutableList((Collection) aAnYcst.zDWsfFRp());
            this.zDWsfFRp = CollectionsKt.toMutableList((Collection) aAnYcst.aXYSYCVY());
            this.ivfTYNl = CollectionsKt.toMutableList((Collection) aAnYcst.eszJ2B0a());
        }

        public final MY3jR aXYSYCVY(HicDZW.MY3jR mY3jR) {
            this.ivfTYNl.add(mY3jR);
            return this;
        }

        public final List dUI84() {
            return this.zDWsfFRp;
        }

        public final MY3jR eLbhX59K(coil.fetch.HicDZW.MY3jR mY3jR, Class cls) {
            this.zDWsfFRp.add(TuplesKt.to(mY3jR, cls));
            return this;
        }

        public final MY3jR eszJ2B0a(bwq1zg.AAnYcst aAnYcst, Class cls) {
            this.eLbhX59K.add(TuplesKt.to(aAnYcst, cls));
            return this;
        }

        public final AAnYcst ivfTYNl() {
            return new AAnYcst(coil.util.RFQ3AA8.eszJ2B0a(this.eszJ2B0a), coil.util.RFQ3AA8.eszJ2B0a(this.aXYSYCVY), coil.util.RFQ3AA8.eszJ2B0a(this.eLbhX59K), coil.util.RFQ3AA8.eszJ2B0a(this.zDWsfFRp), coil.util.RFQ3AA8.eszJ2B0a(this.ivfTYNl), null);
        }

        public final List osx7Pl0E() {
            return this.ivfTYNl;
        }

        public final MY3jR zDWsfFRp(q1m97za7.LNd998w lNd998w, Class cls) {
            this.aXYSYCVY.add(TuplesKt.to(lNd998w, cls));
            return this;
        }
    }

    public /* synthetic */ AAnYcst(List list, List list2, List list3, List list4, List list5, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, list4, list5);
    }

    public final List aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final Object dUI84(Object obj, Lx1jI lx1jI) {
        List list = this.aXYSYCVY;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Pair pair = (Pair) list.get(i10);
            q1m97za7.LNd998w lNd998w = (q1m97za7.LNd998w) pair.component1();
            if (((Class) pair.component2()).isAssignableFrom(obj.getClass())) {
                Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type coil.map.Mapper<kotlin.Any, *>");
                Object objEszJ2B0a = lNd998w.eszJ2B0a(obj, lx1jI);
                if (objEszJ2B0a != null) {
                    obj = objEszJ2B0a;
                }
            }
        }
        return obj;
    }

    public final List eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final List eszJ2B0a() {
        return this.ivfTYNl;
    }

    public final List ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final MY3jR oZ7qYn() {
        return new MY3jR(this);
    }

    public final String osx7Pl0E(Object obj, Lx1jI lx1jI) {
        List list = this.eLbhX59K;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Pair pair = (Pair) list.get(i10);
            bwq1zg.AAnYcst aAnYcst = (bwq1zg.AAnYcst) pair.component1();
            if (((Class) pair.component2()).isAssignableFrom(obj.getClass())) {
                Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>");
                String strEszJ2B0a = aAnYcst.eszJ2B0a(obj, lx1jI);
                if (strEszJ2B0a != null) {
                    return strEszJ2B0a;
                }
            }
        }
        return null;
    }

    public final Pair rjljd6i(VVpVRy vVpVRy, Lx1jI lx1jI, N1vNRFSd n1vNRFSd, int i10) {
        int size = this.ivfTYNl.size();
        while (i10 < size) {
            HicDZW hicDZWEszJ2B0a = ((HicDZW.MY3jR) this.ivfTYNl.get(i10)).eszJ2B0a(vVpVRy, lx1jI, n1vNRFSd);
            if (hicDZWEszJ2B0a != null) {
                return TuplesKt.to(hicDZWEszJ2B0a, Integer.valueOf(i10));
            }
            i10++;
        }
        return null;
    }

    public final List zDWsfFRp() {
        return this.eLbhX59K;
    }

    public final Pair zPJpxWz(Object obj, Lx1jI lx1jI, N1vNRFSd n1vNRFSd, int i10) {
        int size = this.zDWsfFRp.size();
        while (i10 < size) {
            Pair pair = (Pair) this.zDWsfFRp.get(i10);
            coil.fetch.HicDZW.MY3jR mY3jR = (coil.fetch.HicDZW.MY3jR) pair.component1();
            if (((Class) pair.component2()).isAssignableFrom(obj.getClass())) {
                Intrinsics.checkNotNull(mY3jR, "null cannot be cast to non-null type coil.fetch.Fetcher.Factory<kotlin.Any>");
                coil.fetch.HicDZW hicDZWEszJ2B0a = mY3jR.eszJ2B0a(obj, lx1jI, n1vNRFSd);
                if (hicDZWEszJ2B0a != null) {
                    return TuplesKt.to(hicDZWEszJ2B0a, Integer.valueOf(i10));
                }
            }
            i10++;
        }
        return null;
    }

    public AAnYcst(List list, List list2, List list3, List list4, List list5) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = list2;
        this.eLbhX59K = list3;
        this.zDWsfFRp = list4;
        this.ivfTYNl = list5;
    }

    public AAnYcst() {
        this(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
    }
}
