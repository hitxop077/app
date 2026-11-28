package androidx.compose.ui.input.nestedscroll;

import fu36n3.W7Cnq5;
import fxz8mb.LksRT6;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface MY3jR {
    static /* synthetic */ Object n40GqHTQ(MY3jR mY3jR, long j10, Continuation continuation) {
        return LksRT6.aXYSYCVY(LksRT6.aXYSYCVY.eszJ2B0a());
    }

    static /* synthetic */ Object rxiMtKDl(MY3jR mY3jR, long j10, long j11, Continuation continuation) {
        return LksRT6.aXYSYCVY(LksRT6.aXYSYCVY.eszJ2B0a());
    }

    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    default Object mo76onPostFlingRZ2iAVY(long j10, long j11, Continuation continuation) {
        return rxiMtKDl(this, j10, j11, continuation);
    }

    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    default long mo77onPostScrollDzOQY0M(long j10, long j11, int i10) {
        return W7Cnq5.aXYSYCVY.eLbhX59K();
    }

    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    default Object mo164onPreFlingQWom1Mo(long j10, Continuation continuation) {
        return n40GqHTQ(this, j10, continuation);
    }

    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    default long mo96onPreScrollOzD1aCk(long j10, int i10) {
        return W7Cnq5.aXYSYCVY.eLbhX59K();
    }
}
