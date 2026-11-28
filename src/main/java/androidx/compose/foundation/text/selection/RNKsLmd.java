package androidx.compose.foundation.text.selection;

import androidx.compose.ui.graphics.ANa7XE;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RNKsLmd {
    public final long aXYSYCVY;
    public final long eszJ2B0a;

    public /* synthetic */ RNKsLmd(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    public final long aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RNKsLmd)) {
            return false;
        }
        RNKsLmd rNKsLmd = (RNKsLmd) obj;
        return ANa7XE.yxejkub(this.eszJ2B0a, rNKsLmd.eszJ2B0a) && ANa7XE.yxejkub(this.aXYSYCVY, rNKsLmd.aXYSYCVY);
    }

    public final long eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (ANa7XE.n84TFkA9(this.eszJ2B0a) * 31) + ANa7XE.n84TFkA9(this.aXYSYCVY);
    }

    public String toString() {
        return "SelectionColors(selectionHandleColor=" + ((Object) ANa7XE.bsO5Vo(this.eszJ2B0a)) + ", selectionBackgroundColor=" + ((Object) ANa7XE.bsO5Vo(this.aXYSYCVY)) + ')';
    }

    public RNKsLmd(long j10, long j11) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
    }
}
