package B7;

import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.IMpOqqn;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class HicDZW {
    public static final HicDZW eszJ2B0a = new HicDZW();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: B7.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HicDZW.rjljd6i();
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: B7.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HicDZW.zDWsfFRp();
        }
    });
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: B7.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HicDZW.oZ7qYn();
        }
    });
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class MY3jR extends AbstractCoroutineContextElement implements QChIE25g {
        public MY3jR(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            Objects.toString(th2);
            Ac.HicDZW.eLbhX59K("Exception inside ImageLibUtils.ioScope: " + th2);
        }
    }

    public static final QLaNltKD oZ7qYn() {
        UjGBKKw ujGBKKwGbFHS2 = UjGBKKw.gbFHS2(Q5YIo.aXYSYCVY(), 1, null, 2, null);
        HicDZW hicDZW = eszJ2B0a;
        return YcaGN.eszJ2B0a(ujGBKKwGbFHS2.plus(hicDZW.dUI84()).plus(hicDZW.ivfTYNl()));
    }

    public static final IMpOqqn rjljd6i() {
        return S104V.aXYSYCVY(null, 1, null);
    }

    public static final QChIE25g zDWsfFRp() {
        return new MY3jR(QChIE25g.mK94T);
    }

    public final IMpOqqn dUI84() {
        return (IMpOqqn) aXYSYCVY.getValue();
    }

    public final QChIE25g ivfTYNl() {
        return (QChIE25g) eLbhX59K.getValue();
    }

    public final QLaNltKD osx7Pl0E() {
        return (QLaNltKD) zDWsfFRp.getValue();
    }
}
