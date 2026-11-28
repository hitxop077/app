package p269io.ktor.utils.io;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AliKj1I implements SFMiYa {
    public final IDClkQ0 aXYSYCVY;
    public final LNd998w eszJ2B0a;

    public AliKj1I(LNd998w channel, IDClkQ0 job) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(job, "job");
        this.eszJ2B0a = channel;
        this.aXYSYCVY = job;
    }

    public final LNd998w aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // p269io.ktor.utils.io.SFMiYa
    public IDClkQ0 eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
