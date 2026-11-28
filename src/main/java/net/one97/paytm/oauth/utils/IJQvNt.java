package net.one97.paytm.oauth.utils;

import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class IJQvNt {
    public boolean aXYSYCVY;
    public final kotlinx.coroutines.SFMiYa eszJ2B0a;

    public IJQvNt(kotlinx.coroutines.SFMiYa continuation) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        this.eszJ2B0a = continuation;
    }

    public final void eszJ2B0a(androidx.work.XR9Xco.MY3jR result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.aXYSYCVY) {
            return;
        }
        this.aXYSYCVY = true;
        this.eszJ2B0a.resumeWith(Result.m429constructorimpl(result));
    }
}
