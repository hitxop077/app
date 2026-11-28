package androidx.room.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface AAnYcst extends AutoCloseable {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Throwable {
        private final Object result;

        public MY3jR(Object obj) {
            this.result = obj;
        }

        public final Object getResult() {
            return this.result;
        }
    }

    @Override // java.lang.AutoCloseable
    void close();

    Object iH2Sq1o7(boolean z10, Function2 function2, Continuation continuation);
}
