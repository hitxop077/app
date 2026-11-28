package p269io.ktor.client.call;

import kotlin.jvm.internal.Intrinsics;
import p409na.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class GU39Hcg {
    public static final void eszJ2B0a(Long l10, long j10, RkdvoZ method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (l10 == null || l10.longValue() < 0 || Intrinsics.areEqual(method, RkdvoZ.aXYSYCVY.zDWsfFRp()) || l10.longValue() == j10) {
            return;
        }
        throw new IllegalStateException("Content-Length mismatch: expected " + l10 + " bytes, but received " + j10 + " bytes");
    }
}
