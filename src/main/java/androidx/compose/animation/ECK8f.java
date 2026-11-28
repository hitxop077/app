package androidx.compose.animation;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ECK8f implements Kuh1mAB7 {
    public final Function2 aXYSYCVY;
    public final boolean eszJ2B0a;

    public ECK8f(boolean z10, Function2 function2) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = function2;
    }

    @Override // androidx.compose.animation.Kuh1mAB7
    public androidx.compose.animation.core.EY5bX aXYSYCVY(long j10, long j11) {
        return (androidx.compose.animation.core.EY5bX) this.aXYSYCVY.invoke(fxz8mb.NUIvmoc.aXYSYCVY(j10), fxz8mb.NUIvmoc.aXYSYCVY(j11));
    }

    @Override // androidx.compose.animation.Kuh1mAB7
    public boolean eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
