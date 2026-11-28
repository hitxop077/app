package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface NUIvmoc extends kotlinx.coroutines.flow.HicDZW {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ kotlinx.coroutines.flow.HicDZW eszJ2B0a(NUIvmoc nUIvmoc, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i11 & 1) != 0) {
                coroutineContext = EmptyCoroutineContext.INSTANCE;
            }
            if ((i11 & 2) != 0) {
                i10 = -3;
            }
            if ((i11 & 4) != 0) {
                mY3jR = kotlinx.coroutines.channels.MY3jR.SUSPEND;
            }
            return nUIvmoc.ivfTYNl(coroutineContext, i10, mY3jR);
        }
    }

    kotlinx.coroutines.flow.HicDZW ivfTYNl(CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR);
}
