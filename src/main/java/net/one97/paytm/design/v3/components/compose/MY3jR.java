package net.one97.paytm.design.v3.components.compose;

import androidx.compose.ui.graphics.ANa7XE;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final long aXYSYCVY;
    public final long eszJ2B0a;

    public /* synthetic */ MY3jR(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    public final long aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return ANa7XE.yxejkub(this.eszJ2B0a, mY3jR.eszJ2B0a) && ANa7XE.yxejkub(this.aXYSYCVY, mY3jR.aXYSYCVY);
    }

    public final long eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (ANa7XE.n84TFkA9(this.eszJ2B0a) * 31) + ANa7XE.n84TFkA9(this.aXYSYCVY);
    }

    public String toString() {
        return "BadgeColors(backgroundColor=" + ANa7XE.bsO5Vo(this.eszJ2B0a) + ", textColor=" + ANa7XE.bsO5Vo(this.aXYSYCVY) + ")";
    }

    public MY3jR(long j10, long j11) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
    }
}
