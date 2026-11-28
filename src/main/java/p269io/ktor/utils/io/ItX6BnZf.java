package p269io.ktor.utils.io;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ItX6BnZf implements QLaNltKD {
    public final HicDZW njNibPNp;
    public final CoroutineContext vo5p9AUA;

    public ItX6BnZf(HicDZW channel, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.njNibPNp = channel;
        this.vo5p9AUA = coroutineContext;
    }

    public final HicDZW eszJ2B0a() {
        return this.njNibPNp;
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.vo5p9AUA;
    }
}
