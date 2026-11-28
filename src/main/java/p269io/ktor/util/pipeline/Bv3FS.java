package p269io.ktor.util.pipeline;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Bv3FS {
    public static final Throwable eszJ2B0a(Throwable exception, Continuation continuation) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        try {
            return Lx1jI.eszJ2B0a(exception, exception.getCause());
        } catch (Throwable unused) {
            return exception;
        }
    }
}
