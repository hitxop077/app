package bwv65fs;

import kotlin.NotImplementedError;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.S104V;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public static final AAnYcst eszJ2B0a() {
        CoroutineContext coroutineContextCn2fu;
        try {
            coroutineContextCn2fu = Q5YIo.eLbhX59K().cn2fu();
        } catch (IllegalStateException unused) {
            coroutineContextCn2fu = EmptyCoroutineContext.INSTANCE;
        } catch (NotImplementedError unused2) {
            coroutineContextCn2fu = EmptyCoroutineContext.INSTANCE;
        }
        return new AAnYcst(coroutineContextCn2fu.plus(S104V.aXYSYCVY(null, 1, null)));
    }
}
