package M5;

import kotlin.Result;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg {
    public final /* synthetic */ kotlinx.coroutines.VI3TfJlk eszJ2B0a;

    public GU39Hcg(kotlinx.coroutines.VI3TfJlk vI3TfJlk) {
        this.eszJ2B0a = vI3TfJlk;
    }

    public final void eszJ2B0a(Boolean bool) {
        if (this.eszJ2B0a.isActive()) {
            this.eszJ2B0a.resumeWith(Result.m429constructorimpl(bool));
        }
    }
}
