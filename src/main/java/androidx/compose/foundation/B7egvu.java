package androidx.compose.foundation;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class B7egvu {
    public final androidx.compose.foundation.layout.Q5YIo aXYSYCVY;
    public final long eszJ2B0a;

    public /* synthetic */ B7egvu(long j10, androidx.compose.foundation.layout.Q5YIo q5YIo, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, q5YIo);
    }

    public final long aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(B7egvu.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        B7egvu b7egvu = (B7egvu) obj;
        return ANa7XE.yxejkub(this.eszJ2B0a, b7egvu.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, b7egvu.aXYSYCVY);
    }

    public final androidx.compose.foundation.layout.Q5YIo eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (ANa7XE.n84TFkA9(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "OverscrollConfiguration(glowColor=" + ((Object) ANa7XE.bsO5Vo(this.eszJ2B0a)) + ", drawPadding=" + this.aXYSYCVY + ')';
    }

    public B7egvu(long j10, androidx.compose.foundation.layout.Q5YIo q5YIo) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = q5YIo;
    }

    public /* synthetic */ B7egvu(long j10, androidx.compose.foundation.layout.Q5YIo q5YIo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? IvVqPzQ.zDWsfFRp(4284900966L) : j10, (i10 & 2) != 0 ? androidx.compose.foundation.layout.Db8eU7XV.eLbhX59K(0.0f, 0.0f, 3, null) : q5YIo, null);
    }
}
