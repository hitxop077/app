package coil3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import p090cr.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LksRT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((coil3.util.GU39Hcg) obj2).aXYSYCVY()), Integer.valueOf(((coil3.util.GU39Hcg) obj).aXYSYCVY()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj2);
            throw null;
        }
    }

    public static final List dUI84() {
        KClass kClassEszJ2B0a;
        List listSortedWith = CollectionsKt.sortedWith(coil3.util.RkdvoZ.eszJ2B0a.osx7Pl0E(), new AAnYcst());
        ArrayList arrayList = new ArrayList();
        int size = listSortedWith.size();
        for (int i10 = 0; i10 < size; i10++) {
            coil3.util.GU39Hcg gU39Hcg = (coil3.util.GU39Hcg) listSortedWith.get(i10);
            Intrinsics.checkNotNull(gU39Hcg, "null cannot be cast to non-null type coil3.util.FetcherServiceLoaderTarget<kotlin.Any>");
            giabc.JQAVH.MY3jR mY3jRELbhX59K = gU39Hcg.eLbhX59K();
            Pair pair = null;
            if (mY3jRELbhX59K != null && (kClassEszJ2B0a = gU39Hcg.eszJ2B0a()) != null) {
                pair = TuplesKt.to(mY3jRELbhX59K, kClassEszJ2B0a);
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return arrayList;
    }

    public static final QLaNltKD eLbhX59K(coil3.util.O5Z56VT6 o5z56vt6) {
        return YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(new MY3jR(QChIE25g.mK94T, o5z56vt6)));
    }

    public static final GU39Hcg.MY3jR ivfTYNl(GU39Hcg.MY3jR mY3jR) {
        return mY3jR.zPJpxWz(new kk6cju.XbU7b(), Reflection.getOrCreateKotlinClass(String.class)).zPJpxWz(new kk6cju.LNd998w(), Reflection.getOrCreateKotlinClass(UjGBKKw.class)).qLLw0g(new wr6ejf8.AAnYcst(), Reflection.getOrCreateKotlinClass(EY5bX.class)).qLLw0g(new wr6ejf8.LNd998w(), Reflection.getOrCreateKotlinClass(EY5bX.class)).rjljd6i(new giabc.Lx1jI.MY3jR(), Reflection.getOrCreateKotlinClass(EY5bX.class)).rjljd6i(new giabc.RFQ3AA8.MY3jR(), Reflection.getOrCreateKotlinClass(byte[].class)).rjljd6i(new giabc.W7Cnq5.AAnYcst(), Reflection.getOrCreateKotlinClass(EY5bX.class));
    }

    public static final List oZ7qYn() {
        List listSortedWith = CollectionsKt.sortedWith(coil3.util.RkdvoZ.eszJ2B0a.ivfTYNl(), new RFQ3AA8());
        ArrayList arrayList = new ArrayList();
        if (listSortedWith.size() <= 0) {
            return arrayList;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(listSortedWith.get(0));
        throw null;
    }

    public static final GU39Hcg.MY3jR osx7Pl0E(GU39Hcg.MY3jR mY3jR, Jg4Z0Io9.MY3jR mY3jR2) {
        if (O5Z56VT6.eszJ2B0a(mY3jR2)) {
            mY3jR.yxejkub(new Function0() { // from class: coil3.XR9Xco
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LksRT6.dUI84();
                }
            });
            mY3jR.uYRSwDm(new Function0() { // from class: coil3.H8UuVVi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LksRT6.oZ7qYn();
                }
            });
        }
        return mY3jR;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AbstractCoroutineContextElement implements QChIE25g {
        public MY3jR(QChIE25g.MY3jR mY3jR, coil3.util.O5Z56VT6 o5z56vt6) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
        }
    }
}
