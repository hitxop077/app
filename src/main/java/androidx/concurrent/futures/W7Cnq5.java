package androidx.concurrent.futures;

import java.util.concurrent.ExecutionException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 implements Runnable {
    public final kh5243.N1vNRFSd njNibPNp;
    public final SFMiYa vo5p9AUA;

    public W7Cnq5(kh5243.N1vNRFSd n1vNRFSd, SFMiYa sFMiYa) {
        this.njNibPNp = n1vNRFSd;
        this.vo5p9AUA = sFMiYa;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.njNibPNp.isCancelled()) {
            SFMiYa.MY3jR.eszJ2B0a(this.vo5p9AUA, null, 1, null);
            return;
        }
        try {
            SFMiYa sFMiYa = this.vo5p9AUA;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(MY3jR.fk0tr(this.njNibPNp)));
        } catch (ExecutionException e10) {
            SFMiYa sFMiYa2 = this.vo5p9AUA;
            Result.Companion companion2 = Result.INSTANCE;
            sFMiYa2.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(N1vNRFSd.aXYSYCVY(e10))));
        }
    }
}
