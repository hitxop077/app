package androidx.work.impl;

import java.util.concurrent.ExecutionException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ItX6BnZf implements Runnable {
    public final kh5243.N1vNRFSd njNibPNp;
    public final kotlinx.coroutines.SFMiYa vo5p9AUA;

    public ItX6BnZf(kh5243.N1vNRFSd futureToObserve, kotlinx.coroutines.SFMiYa continuation) {
        Intrinsics.checkNotNullParameter(futureToObserve, "futureToObserve");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        this.njNibPNp = futureToObserve;
        this.vo5p9AUA = continuation;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.njNibPNp.isCancelled()) {
            kotlinx.coroutines.SFMiYa.MY3jR.eszJ2B0a(this.vo5p9AUA, null, 1, null);
            return;
        }
        try {
            kotlinx.coroutines.SFMiYa sFMiYa = this.vo5p9AUA;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(IJQvNt.ivfTYNl(this.njNibPNp)));
        } catch (ExecutionException e10) {
            kotlinx.coroutines.SFMiYa sFMiYa2 = this.vo5p9AUA;
            Result.Companion companion2 = Result.INSTANCE;
            sFMiYa2.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(IJQvNt.osx7Pl0E(e10))));
        }
    }
}
