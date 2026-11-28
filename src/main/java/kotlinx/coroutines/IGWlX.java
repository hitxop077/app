package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class IGWlX extends HTDmd {
    public final VI3TfJlk xINpNt2d;

    public IGWlX(VI3TfJlk vI3TfJlk) {
        this.xINpNt2d = vI3TfJlk;
    }

    @Override // kotlinx.coroutines.HTDmd
    public void bsO5Vo(Throwable th2) {
        Object objYRhi0ouT = oyaOvpOs().yRhi0ouT();
        if (objYRhi0ouT instanceof AliKj1I) {
            VI3TfJlk vI3TfJlk = this.xINpNt2d;
            Result.Companion companion = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(((AliKj1I) objYRhi0ouT).eszJ2B0a)));
        } else {
            VI3TfJlk vI3TfJlk2 = this.xINpNt2d;
            Result.Companion companion2 = Result.INSTANCE;
            vI3TfJlk2.resumeWith(Result.m429constructorimpl(EfnyevO.oZ7qYn(objYRhi0ouT)));
        }
    }

    @Override // kotlinx.coroutines.HTDmd
    public boolean n84TFkA9() {
        return false;
    }
}
