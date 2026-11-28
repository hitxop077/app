package p746yj;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class ItX6BnZf {
    public static final ItX6BnZf eszJ2B0a = new ItX6BnZf();
    public static final String aXYSYCVY = "mpin_set_true";
    public static final String eLbhX59K = "mpin_set_false";
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: yj.RkdvoZ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ItX6BnZf.ivfTYNl();
        }
    });
    public static final Lazy ivfTYNl = LazyKt.lazy(new Function0() { // from class: yj.IMpOqqn
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ItX6BnZf.osx7Pl0E();
        }
    });
    public static final Lazy osx7Pl0E = LazyKt.lazy(new Function0() { // from class: yj.PGzD6265
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ItX6BnZf.dUI84();
        }
    });
    public static final Lazy dUI84 = LazyKt.lazy(new Function0() { // from class: yj.AliKj1I
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ItX6BnZf.oZ7qYn();
        }
    });
    public static final int oZ7qYn = 8;

    public static final String dUI84() {
        return "bio_auth";
    }

    public static final String ivfTYNl() {
        return "bio_auth_eligible";
    }

    public static final String oZ7qYn() {
        return "mpin";
    }

    public static final String osx7Pl0E() {
        return "bio_auth_not_eligible";
    }

    public final String q1ORKN() {
        return (String) dUI84.getValue();
    }

    public final String qLLw0g() {
        return (String) ivfTYNl.getValue();
    }

    public final String rjljd6i() {
        return (String) osx7Pl0E.getValue();
    }

    public final String uTIfLNK0() {
        return eLbhX59K;
    }

    public final String uYRSwDm() {
        return aXYSYCVY;
    }

    public final String zPJpxWz() {
        return (String) zDWsfFRp.getValue();
    }
}
