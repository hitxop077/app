package U4;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    public static final AtomicReference eszJ2B0a = new AtomicReference(Collections.EMPTY_SET);
    public static volatile Function0 aXYSYCVY = new Function0() { // from class: U4.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LNd998w.eLbhX59K();
        }
    };
    public static volatile Function0 eLbhX59K = new Function0() { // from class: U4.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LNd998w.eszJ2B0a();
        }
    };

    public static final void aXYSYCVY(String str, String str2) {
        Integer numEszJ2B0a;
        if ((Intrinsics.areEqual(str2, "check_error") || (numEszJ2B0a = MY3jR.eszJ2B0a(str)) == null) ? false : ((Set) eszJ2B0a.get()).contains(numEszJ2B0a)) {
            try {
                MY3jR.eszJ2B0a(str);
            } catch (Throwable unused) {
            }
            try {
                aXYSYCVY.invoke();
            } catch (Throwable unused2) {
            }
            try {
                eLbhX59K.invoke();
            } catch (Throwable th2) {
                try {
                    th2.toString();
                } catch (Throwable unused3) {
                }
            }
        }
    }

    public static final Unit eLbhX59K() {
        return Unit.INSTANCE;
    }

    public static final Unit eszJ2B0a() {
        System.exit(0);
        return Unit.INSTANCE;
    }
}
