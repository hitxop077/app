package M5;

import kotlin.Result;
import kotlin.TuplesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements p675w5.AAnYcst {
    public final /* synthetic */ kotlinx.coroutines.VI3TfJlk eszJ2B0a;

    public XbU7b(kotlinx.coroutines.VI3TfJlk vI3TfJlk) {
        this.eszJ2B0a = vI3TfJlk;
    }

    @Override // p675w5.AAnYcst
    public final void aXYSYCVY() {
        if (this.eszJ2B0a.isActive()) {
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(TuplesKt.to(Boolean.FALSE, null)));
        }
    }

    @Override // p675w5.AAnYcst
    public final void eszJ2B0a() {
        if (this.eszJ2B0a.isActive()) {
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(TuplesKt.to(Boolean.TRUE, "FridaDetected")));
        }
    }
}
