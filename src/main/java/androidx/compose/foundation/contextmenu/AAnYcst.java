package androidx.compose.foundation.contextmenu;

import androidx.compose.ui.graphics.ANa7XE;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public final long aXYSYCVY;
    public final long eLbhX59K;
    public final long eszJ2B0a;
    public final long ivfTYNl;
    public final long zDWsfFRp;

    public /* synthetic */ AAnYcst(long j10, long j11, long j12, long j13, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14);
    }

    public final long aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final long eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return ANa7XE.yxejkub(this.eszJ2B0a, aAnYcst.eszJ2B0a) && ANa7XE.yxejkub(this.aXYSYCVY, aAnYcst.aXYSYCVY) && ANa7XE.yxejkub(this.eLbhX59K, aAnYcst.eLbhX59K) && ANa7XE.yxejkub(this.zDWsfFRp, aAnYcst.zDWsfFRp) && ANa7XE.yxejkub(this.ivfTYNl, aAnYcst.ivfTYNl);
    }

    public final long eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((((((ANa7XE.n84TFkA9(this.eszJ2B0a) * 31) + ANa7XE.n84TFkA9(this.aXYSYCVY)) * 31) + ANa7XE.n84TFkA9(this.eLbhX59K)) * 31) + ANa7XE.n84TFkA9(this.zDWsfFRp)) * 31) + ANa7XE.n84TFkA9(this.ivfTYNl);
    }

    public final long ivfTYNl() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "ContextMenuColors(backgroundColor=" + ((Object) ANa7XE.bsO5Vo(this.eszJ2B0a)) + ", textColor=" + ((Object) ANa7XE.bsO5Vo(this.aXYSYCVY)) + ", iconColor=" + ((Object) ANa7XE.bsO5Vo(this.eLbhX59K)) + ", disabledTextColor=" + ((Object) ANa7XE.bsO5Vo(this.zDWsfFRp)) + ", disabledIconColor=" + ((Object) ANa7XE.bsO5Vo(this.ivfTYNl)) + ')';
    }

    public final long zDWsfFRp() {
        return this.eLbhX59K;
    }

    public AAnYcst(long j10, long j11, long j12, long j13, long j14) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = j12;
        this.zDWsfFRp = j13;
        this.ivfTYNl = j14;
    }
}
