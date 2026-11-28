package M8;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class U080F {
    public static final Lazy aXYSYCVY;
    public static final Lazy eLbhX59K;
    public static final Lazy eszJ2B0a;
    public static final Lazy ivfTYNl;
    public static final Lazy zDWsfFRp;

    static {
        LazyKt.lazy(new Function0() { // from class: M8.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.aXYSYCVY();
            }
        });
        LazyKt.lazy(new Function0() { // from class: M8.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.eszJ2B0a();
            }
        });
        LazyKt.lazy(new Function0() { // from class: M8.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.eLbhX59K();
            }
        });
        LazyKt.lazy(new Function0() { // from class: M8.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.oZ7qYn();
            }
        });
        LazyKt.lazy(new Function0() { // from class: M8.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.osx7Pl0E();
            }
        });
        eszJ2B0a = LazyKt.lazy(new Function0() { // from class: M8.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.zPJpxWz();
            }
        });
        aXYSYCVY = LazyKt.lazy(new Function0() { // from class: M8.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.ivfTYNl();
            }
        });
        eLbhX59K = LazyKt.lazy(new Function0() { // from class: M8.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.zDWsfFRp();
            }
        });
        zDWsfFRp = LazyKt.lazy(new Function0() { // from class: M8.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.dUI84();
            }
        });
        ivfTYNl = LazyKt.lazy(new Function0() { // from class: M8.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.rjljd6i();
            }
        });
    }

    public static final String aXYSYCVY() {
        return "check_balance_success";
    }

    public static final String dUI84() {
        return "pending";
    }

    public static final String eLbhX59K() {
        return "create_pin_success";
    }

    public static final String eszJ2B0a() {
        return "check_balance_fail";
    }

    public static final String ivfTYNl() {
        return "failure";
    }

    public static final String oZ7qYn() {
        return "ppbl";
    }

    public static final String osx7Pl0E() {
        return "non_ppbl";
    }

    public static final String rjljd6i() {
        return "processing";
    }

    public static final String zDWsfFRp() {
        return "deemed";
    }

    public static final String zPJpxWz() {
        return "bank_pps_success";
    }
}
