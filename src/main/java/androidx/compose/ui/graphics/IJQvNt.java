package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IJQvNt extends CpUzy {
    public final long eLbhX59K;
    public final int zDWsfFRp;

    public /* synthetic */ IJQvNt(long j10, int i10, ColorFilter colorFilter, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, i10, colorFilter);
    }

    public final int aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IJQvNt)) {
            return false;
        }
        IJQvNt iJQvNt = (IJQvNt) obj;
        return ANa7XE.yxejkub(this.eLbhX59K, iJQvNt.eLbhX59K) && CuakH3s9.gA0EO(this.zDWsfFRp, iJQvNt.zDWsfFRp);
    }

    public int hashCode() {
        return (ANa7XE.n84TFkA9(this.eLbhX59K) * 31) + CuakH3s9.fk0tr(this.zDWsfFRp);
    }

    public String toString() {
        return "BlendModeColorFilter(color=" + ((Object) ANa7XE.bsO5Vo(this.eLbhX59K)) + ", blendMode=" + ((Object) CuakH3s9.z3luKc(this.zDWsfFRp)) + ')';
    }

    public /* synthetic */ IJQvNt(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, i10);
    }

    public IJQvNt(long j10, int i10, ColorFilter colorFilter) {
        super(colorFilter);
        this.eLbhX59K = j10;
        this.zDWsfFRp = i10;
    }

    public IJQvNt(long j10, int i10) {
        this(j10, i10, AfGFIA.eszJ2B0a(j10, i10), null);
    }
}
