package p269io.ktor.http.cio;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.channels.XR9Xco;
import p269io.ktor.utils.io.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR implements p469pa.MY3jR, QLaNltKD {
    public final CoroutineContext njNibPNp;
    public final XR9Xco vo5p9AUA;

    public MY3jR(CoroutineContext coroutineContext, LNd998w channel, CharSequence contentType, Long l10, long j10) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.njNibPNp = coroutineContext;
        this.vo5p9AUA = W7Cnq5.zPJpxWz(this, channel, contentType, l10, j10);
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.njNibPNp;
    }

    public /* synthetic */ MY3jR(CoroutineContext coroutineContext, LNd998w lNd998w, CharSequence charSequence, Long l10, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineContext, lNd998w, charSequence, l10, (i10 & 16) != 0 ? 65536L : j10);
    }
}
