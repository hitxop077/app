package coil3.util;

import coil3.EY5bX;
import java.io.Closeable;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GMtmhHQ {
    public static final Function1 eszJ2B0a = MY3jR.njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function1 {
        public static final MY3jR njNibPNp = new MY3jR();

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(aa9a0.XbU7b xbU7b) {
            return null;
        }
    }

    public static final List dUI84(coil3.decode.HicDZW.MY3jR mY3jR) {
        return CollectionsKt.listOf(mY3jR);
    }

    public static final aa9a0.N1vNRFSd eLbhX59K(aa9a0.XbU7b xbU7b, Throwable th2) {
        coil3.SFMiYa sFMiYaEszJ2B0a;
        if (!(th2 instanceof aa9a0.Bv3FS) || (sFMiYaEszJ2B0a = xbU7b.aXYSYCVY()) == null) {
            sFMiYaEszJ2B0a = xbU7b.eszJ2B0a();
        }
        return new aa9a0.N1vNRFSd(sFMiYaEszJ2B0a, xbU7b, th2);
    }

    public static final coil3.GU39Hcg.MY3jR ivfTYNl(coil3.GU39Hcg.MY3jR mY3jR, final Pair pair) {
        if (pair != null) {
            mY3jR.jAM6dcNA().add(0, new Function0() { // from class: coil3.util.AliKj1I
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GMtmhHQ.osx7Pl0E(pair);
                }
            });
        }
        return mY3jR;
    }

    public static final String mTWLV(coil3.GU39Hcg gU39Hcg, Object obj, aa9a0.SFMiYa sFMiYa, O5Z56VT6 o5z56vt6, String str) {
        List listOZ7qYn = gU39Hcg.oZ7qYn();
        int size = listOZ7qYn.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            Pair pair = (Pair) listOZ7qYn.get(i10);
            wr6ejf8.RFQ3AA8 rfq3aa8 = (wr6ejf8.RFQ3AA8) pair.component1();
            if (((KClass) pair.component2()).isInstance(obj)) {
                Intrinsics.checkNotNull(rfq3aa8, "null cannot be cast to non-null type coil3.key.Keyer<kotlin.Any>");
                String strEszJ2B0a = rfq3aa8.eszJ2B0a(obj, sFMiYa);
                if (strEszJ2B0a != null) {
                    return strEszJ2B0a;
                }
                z10 = true;
            }
        }
        if (!z10 && o5z56vt6 != null) {
            O5Z56VT6.MY3jR mY3jR = O5Z56VT6.MY3jR.Warn;
            if (o5z56vt6.eszJ2B0a().compareTo(mY3jR) <= 0) {
                o5z56vt6.aXYSYCVY(str, mY3jR, "No keyer is registered for data with type '" + Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName() + "'. Register Keyer<" + Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName() + "> in the component registry to cache the output image in the memory cache.", null);
            }
        }
        return null;
    }

    public static final void oZ7qYn(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final List osx7Pl0E(Pair pair) {
        return CollectionsKt.listOf(pair);
    }

    public static final coil3.JQAVH q1ORKN(coil3.intercept.LNd998w.MY3jR mY3jR) {
        return mY3jR instanceof coil3.intercept.N1vNRFSd ? ((coil3.intercept.N1vNRFSd) mY3jR).ivfTYNl() : coil3.JQAVH.aXYSYCVY;
    }

    public static final Function1 qLLw0g() {
        return eszJ2B0a;
    }

    public static final void rjljd6i(AutoCloseable autoCloseable) {
        try {
            n0wir8t.U080F.eszJ2B0a(autoCloseable);
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final boolean uTIfLNK0(EY5bX eY5bX) {
        return ((eY5bX.eLbhX59K() != null && !Intrinsics.areEqual(eY5bX.eLbhX59K(), "file")) || eY5bX.aXYSYCVY() == null || ZKBAd.dUI84(eY5bX)) ? false : true;
    }

    public static final boolean uYRSwDm(int i10) {
        return i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE;
    }

    public static final boolean yxejkub(coil3.intercept.LNd998w.MY3jR mY3jR) {
        return (mY3jR instanceof coil3.intercept.N1vNRFSd) && ((coil3.intercept.N1vNRFSd) mY3jR).osx7Pl0E();
    }

    public static final coil3.GU39Hcg.MY3jR zDWsfFRp(coil3.GU39Hcg.MY3jR mY3jR, final coil3.decode.HicDZW.MY3jR mY3jR2) {
        if (mY3jR2 != null) {
            mY3jR.rJCQt16().add(0, new Function0() { // from class: coil3.util.ItX6BnZf
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GMtmhHQ.dUI84(mY3jR2);
                }
            });
        }
        return mY3jR;
    }

    public static final UjGBKKw zPJpxWz(CoroutineContext coroutineContext) {
        return (UjGBKKw) coroutineContext.get(UjGBKKw.njNibPNp);
    }
}
