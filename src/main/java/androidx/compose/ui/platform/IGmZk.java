package androidx.compose.ui.platform;

import android.view.View;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IGmZk implements androidx.compose.ui.input.nestedscroll.MY3jR {
    public final int[] gmzPK;
    public final View njNibPNp;
    public final androidx.core.view.ZKBAd vo5p9AUA;

    public IGmZk(View view) {
        this.njNibPNp = view;
        androidx.core.view.ZKBAd zKBAd = new androidx.core.view.ZKBAd(view);
        zKBAd.uYRSwDm(true);
        this.vo5p9AUA = zKBAd;
        this.gmzPK = new int[2];
        androidx.core.view.B7egvu.rE2D9ww(view, true);
    }

    public final void eszJ2B0a() {
        if (this.vo5p9AUA.q1ORKN(0)) {
            this.vo5p9AUA.rtsRj(0);
        }
        if (this.vo5p9AUA.q1ORKN(1)) {
            this.vo5p9AUA.rtsRj(1);
        }
    }

    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public Object mo76onPostFlingRZ2iAVY(long j10, long j11, Continuation continuation) {
        if (!this.vo5p9AUA.eszJ2B0a(FtzTzIH2.q1ORKN(fxz8mb.LksRT6.oZ7qYn(j11)), FtzTzIH2.q1ORKN(fxz8mb.LksRT6.rjljd6i(j11)), true)) {
            j11 = fxz8mb.LksRT6.aXYSYCVY.eszJ2B0a();
        }
        eszJ2B0a();
        return fxz8mb.LksRT6.aXYSYCVY(j11);
    }

    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo77onPostScrollDzOQY0M(long j10, long j11, int i10) {
        if (!this.vo5p9AUA.rJCQt16(FtzTzIH2.dUI84(j11), FtzTzIH2.qLLw0g(i10))) {
            return fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        }
        ArraysKt.fill$default(this.gmzPK, 0, 0, 0, 6, (Object) null);
        this.vo5p9AUA.ivfTYNl(FtzTzIH2.osx7Pl0E(fu36n3.W7Cnq5.uTIfLNK0(j10)), FtzTzIH2.osx7Pl0E(fu36n3.W7Cnq5.uYRSwDm(j10)), FtzTzIH2.osx7Pl0E(fu36n3.W7Cnq5.uTIfLNK0(j11)), FtzTzIH2.osx7Pl0E(fu36n3.W7Cnq5.uYRSwDm(j11)), null, FtzTzIH2.qLLw0g(i10), this.gmzPK);
        return FtzTzIH2.zPJpxWz(this.gmzPK, j11);
    }

    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    public Object mo164onPreFlingQWom1Mo(long j10, Continuation continuation) {
        if (!this.vo5p9AUA.aXYSYCVY(FtzTzIH2.q1ORKN(fxz8mb.LksRT6.oZ7qYn(j10)), FtzTzIH2.q1ORKN(fxz8mb.LksRT6.rjljd6i(j10)))) {
            j10 = fxz8mb.LksRT6.aXYSYCVY.eszJ2B0a();
        }
        eszJ2B0a();
        return fxz8mb.LksRT6.aXYSYCVY(j10);
    }

    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public long mo96onPreScrollOzD1aCk(long j10, int i10) {
        if (!this.vo5p9AUA.rJCQt16(FtzTzIH2.dUI84(j10), FtzTzIH2.qLLw0g(i10))) {
            return fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        }
        ArraysKt.fill$default(this.gmzPK, 0, 0, 0, 6, (Object) null);
        this.vo5p9AUA.zDWsfFRp(FtzTzIH2.osx7Pl0E(fu36n3.W7Cnq5.uTIfLNK0(j10)), FtzTzIH2.osx7Pl0E(fu36n3.W7Cnq5.uYRSwDm(j10)), this.gmzPK, null, FtzTzIH2.qLLw0g(i10));
        return FtzTzIH2.zPJpxWz(this.gmzPK, j10);
    }
}
