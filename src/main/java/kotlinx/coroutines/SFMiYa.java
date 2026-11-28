package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface SFMiYa extends Continuation {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ boolean eszJ2B0a(SFMiYa sFMiYa, Throwable th2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                th2 = null;
            }
            return sFMiYa.osx7Pl0E(th2);
        }
    }

    void eImdmIyv(Object obj);

    Object egsKh(Object obj, Object obj2, Function3 function3);

    void fk0tr(UjGBKKw ujGBKKw, Object obj);

    Object gA0EO(Throwable th2);

    boolean isActive();

    void jAM6dcNA(Object obj, Function1 function1);

    boolean osx7Pl0E(Throwable th2);

    void oyaOvpOs(Object obj, Function3 function3);

    void wtGiK9b(Function1 function1);

    boolean yxejkub();
}
