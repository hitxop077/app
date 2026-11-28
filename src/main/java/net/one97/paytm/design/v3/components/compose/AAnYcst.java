package net.one97.paytm.design.v3.components.compose;

import androidx.compose.ui.graphics.ANa7XE;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final long aXYSYCVY;
    public final long eLbhX59K;
    public final long eszJ2B0a;
    public final long zDWsfFRp;

    public /* synthetic */ AAnYcst(long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13);
    }

    public final long aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final long eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return ANa7XE.yxejkub(this.eszJ2B0a, aAnYcst.eszJ2B0a) && ANa7XE.yxejkub(this.aXYSYCVY, aAnYcst.aXYSYCVY) && ANa7XE.yxejkub(this.eLbhX59K, aAnYcst.eLbhX59K) && ANa7XE.yxejkub(this.zDWsfFRp, aAnYcst.zDWsfFRp);
    }

    public final long eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((((ANa7XE.n84TFkA9(this.eszJ2B0a) * 31) + ANa7XE.n84TFkA9(this.aXYSYCVY)) * 31) + ANa7XE.n84TFkA9(this.eLbhX59K)) * 31) + ANa7XE.n84TFkA9(this.zDWsfFRp);
    }

    public String toString() {
        return "ButtonColors(background=" + ANa7XE.bsO5Vo(this.eszJ2B0a) + ", text=" + ANa7XE.bsO5Vo(this.aXYSYCVY) + ", icon=" + ANa7XE.bsO5Vo(this.eLbhX59K) + ", ripple=" + ANa7XE.bsO5Vo(this.zDWsfFRp) + ")";
    }

    public AAnYcst(long j10, long j11, long j12, long j13) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = j12;
        this.zDWsfFRp = j13;
    }
}
