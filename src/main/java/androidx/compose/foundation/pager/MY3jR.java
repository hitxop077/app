package androidx.compose.foundation.pager;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements androidx.compose.ui.input.nestedscroll.MY3jR {
    public final AliKj1I njNibPNp;
    public final androidx.compose.foundation.gestures.AliKj1I vo5p9AUA;

    public MY3jR(AliKj1I aliKj1I, androidx.compose.foundation.gestures.AliKj1I aliKj1I2) {
        this.njNibPNp = aliKj1I;
        this.vo5p9AUA = aliKj1I2;
    }

    public final float aXYSYCVY(long j10) {
        return this.vo5p9AUA == androidx.compose.foundation.gestures.AliKj1I.Horizontal ? fu36n3.W7Cnq5.uTIfLNK0(j10) : fu36n3.W7Cnq5.uYRSwDm(j10);
    }

    public final long eszJ2B0a(long j10, androidx.compose.foundation.gestures.AliKj1I aliKj1I) {
        return aliKj1I == androidx.compose.foundation.gestures.AliKj1I.Vertical ? fxz8mb.LksRT6.ivfTYNl(j10, 0.0f, 0.0f, 2, null) : fxz8mb.LksRT6.ivfTYNl(j10, 0.0f, 0.0f, 1, null);
    }

    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public Object mo76onPostFlingRZ2iAVY(long j10, long j11, Continuation continuation) {
        return fxz8mb.LksRT6.aXYSYCVY(eszJ2B0a(j11, this.vo5p9AUA));
    }

    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo77onPostScrollDzOQY0M(long j10, long j11, int i10) {
        if (!androidx.compose.ui.input.nestedscroll.XbU7b.zDWsfFRp(i10, androidx.compose.ui.input.nestedscroll.XbU7b.eszJ2B0a.eszJ2B0a()) || aXYSYCVY(j11) == 0.0f) {
            return fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        }
        throw new CancellationException("Scroll cancelled");
    }

    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
    public long mo96onPreScrollOzD1aCk(long j10, int i10) {
        if (!androidx.compose.ui.input.nestedscroll.XbU7b.zDWsfFRp(i10, androidx.compose.ui.input.nestedscroll.XbU7b.eszJ2B0a.aXYSYCVY()) || Math.abs(this.njNibPNp.sMxPLer()) <= 1.0E-6d) {
            return fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        }
        float fSMxPLer = this.njNibPNp.sMxPLer() * this.njNibPNp.z3luKc();
        float fRjljd6i = ((this.njNibPNp.wtGiK9b().rjljd6i() + this.njNibPNp.wtGiK9b().qLLw0g()) * (-Math.signum(this.njNibPNp.sMxPLer()))) + fSMxPLer;
        if (this.njNibPNp.sMxPLer() > 0.0f) {
            fRjljd6i = fSMxPLer;
            fSMxPLer = fRjljd6i;
        }
        androidx.compose.foundation.gestures.AliKj1I aliKj1I = this.vo5p9AUA;
        androidx.compose.foundation.gestures.AliKj1I aliKj1I2 = androidx.compose.foundation.gestures.AliKj1I.Horizontal;
        float fUYRSwDm = -this.njNibPNp.eLbhX59K(-RangesKt.coerceIn(aliKj1I == aliKj1I2 ? fu36n3.W7Cnq5.uTIfLNK0(j10) : fu36n3.W7Cnq5.uYRSwDm(j10), fSMxPLer, fRjljd6i));
        float fUTIfLNK0 = this.vo5p9AUA == aliKj1I2 ? fUYRSwDm : fu36n3.W7Cnq5.uTIfLNK0(j10);
        if (this.vo5p9AUA != androidx.compose.foundation.gestures.AliKj1I.Vertical) {
            fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(j10);
        }
        return fu36n3.W7Cnq5.osx7Pl0E(j10, fUTIfLNK0, fUYRSwDm);
    }
}
