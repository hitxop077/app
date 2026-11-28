package kotlinx.coroutines.channels;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface H8UuVVi {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ boolean eszJ2B0a(H8UuVVi h8UuVVi, Throwable th2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i10 & 1) != 0) {
                th2 = null;
            }
            return h8UuVVi.c1pvtY(th2);
        }
    }

    void aXYSYCVY(Function1 function1);

    boolean c1pvtY(Throwable th2);

    Object eLbhX59K(Object obj);

    boolean n84TFkA9();

    Object nyeBEo(Object obj, Continuation continuation);
}
