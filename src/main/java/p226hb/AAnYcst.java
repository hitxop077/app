package p226hb;

import java.util.concurrent.ExecutionException;
import kh5243.N1vNRFSd;
import kh5243.W7Cnq5;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst implements Runnable {
    public final N1vNRFSd njNibPNp;
    public final SFMiYa vo5p9AUA;

    public AAnYcst(N1vNRFSd n1vNRFSd, SFMiYa sFMiYa) {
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
            sFMiYa.resumeWith(Result.m429constructorimpl(W7Cnq5.eszJ2B0a(this.njNibPNp)));
        } catch (ExecutionException e10) {
            SFMiYa sFMiYa2 = this.vo5p9AUA;
            Result.Companion companion2 = Result.INSTANCE;
            sFMiYa2.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(MY3jR.eLbhX59K(e10))));
        }
    }
}
