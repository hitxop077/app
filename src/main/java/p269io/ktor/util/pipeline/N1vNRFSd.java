package p269io.ktor.util.pipeline;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class N1vNRFSd implements QLaNltKD {
    public final Object njNibPNp;

    public N1vNRFSd(Object context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = context;
    }

    public final Object aXYSYCVY() {
        return this.njNibPNp;
    }

    public abstract Object eLbhX59K();

    public abstract Object eszJ2B0a(Object obj, Continuation continuation);

    public abstract Object ivfTYNl(Object obj, Continuation continuation);

    public abstract Object zDWsfFRp(Continuation continuation);
}
