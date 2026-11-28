package M5;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements p675w5.MY3jR {
    public final /* synthetic */ kotlinx.coroutines.VI3TfJlk aXYSYCVY;
    public final /* synthetic */ AtomicBoolean eszJ2B0a;

    public N1vNRFSd(AtomicBoolean atomicBoolean, kotlinx.coroutines.VI3TfJlk vI3TfJlk) {
        this.eszJ2B0a = atomicBoolean;
        this.aXYSYCVY = vI3TfJlk;
    }

    @Override // p675w5.MY3jR
    public final void eszJ2B0a(boolean z10, Map details) {
        Intrinsics.checkNotNullParameter(details, "details");
        if (this.eszJ2B0a.compareAndSet(false, true) && this.aXYSYCVY.isActive()) {
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = this.aXYSYCVY;
            Result.Companion companion = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(TuplesKt.to(Boolean.valueOf(z10), JmXmcSi.eszJ2B0a(details))));
        }
    }
}
