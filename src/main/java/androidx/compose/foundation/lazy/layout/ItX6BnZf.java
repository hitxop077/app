package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ItX6BnZf implements QwG7ExJ {
    public static final MY3jR xINpNt2d = new MY3jR(null);
    public final FjjWA4N gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IntRange aXYSYCVY(int i10, int i11, int i12) {
            int i13 = (i10 / i11) * i11;
            return RangesKt.until(Math.max(i13 - i12, 0), i13 + i11 + i12);
        }

        public MY3jR() {
        }
    }

    public ItX6BnZf(int i10, int i11, int i12) {
        this.njNibPNp = i11;
        this.vo5p9AUA = i12;
        this.gmzPK = SvaBAkIt.rjljd6i(xINpNt2d.aXYSYCVY(i10, i11, i12), SvaBAkIt.oyaOvpOs());
        this.zYD7SXW6 = i10;
    }

    @Override // androidx.compose.runtime.QwG7ExJ
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public IntRange getValue() {
        return (IntRange) this.gmzPK.getValue();
    }

    public final void sMxPLer(int i10) {
        if (i10 != this.zYD7SXW6) {
            this.zYD7SXW6 = i10;
            yxejkub(xINpNt2d.aXYSYCVY(i10, this.njNibPNp, this.vo5p9AUA));
        }
    }

    public final void yxejkub(IntRange intRange) {
        this.gmzPK.setValue(intRange);
    }
}
