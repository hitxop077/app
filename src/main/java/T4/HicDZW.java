package T4;

import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW implements e7.MY3jR.AAnYcst {
    public final /* synthetic */ VI3TfJlk eszJ2B0a;

    public HicDZW(VI3TfJlk vI3TfJlk) {
        this.eszJ2B0a = vI3TfJlk;
    }

    @Override // e7.MY3jR.AAnYcst
    public final void aXYSYCVY() {
        VI3TfJlk vI3TfJlk = this.eszJ2B0a;
        Result.Companion companion = Result.INSTANCE;
        vI3TfJlk.resumeWith(Result.m429constructorimpl(Boolean.FALSE));
    }

    @Override // e7.MY3jR.AAnYcst
    public final void eszJ2B0a(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        VI3TfJlk vI3TfJlk = this.eszJ2B0a;
        Result.Companion companion = Result.INSTANCE;
        vI3TfJlk.resumeWith(Result.m429constructorimpl(Boolean.TRUE));
    }
}
