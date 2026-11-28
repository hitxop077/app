package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class FsJiNjAN {
    public static final p257ib.EY5bX eszJ2B0a = new p257ib.EY5bX("NONE");
    public static final p257ib.EY5bX aXYSYCVY = new p257ib.EY5bX("PENDING");

    public static final ItX6BnZf eszJ2B0a(Object obj) {
        if (obj == null) {
            obj = kotlinx.coroutines.flow.internal.JmXmcSi.eszJ2B0a;
        }
        return new BgOcqi(obj);
    }

    public static final HicDZW zDWsfFRp(CWlPQz9u cWlPQz9u, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || mY3jR != kotlinx.coroutines.channels.MY3jR.DROP_OLDEST) ? RNKsLmd.ivfTYNl(cWlPQz9u, coroutineContext, i10, mY3jR) : cWlPQz9u;
    }
}
