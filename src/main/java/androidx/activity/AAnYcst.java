package androidx.activity;

import android.window.BackEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final float eszJ2B0a;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(float f10, float f11, float f12, int i10) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = i10;
    }

    public final int aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final float eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final float eszJ2B0a() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "BackEventCompat{touchX=" + this.eszJ2B0a + ", touchY=" + this.aXYSYCVY + ", progress=" + this.eLbhX59K + ", swipeEdge=" + this.zDWsfFRp + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AAnYcst(BackEvent backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        androidx.activity.MY3jR mY3jR = androidx.activity.MY3jR.eszJ2B0a;
        this(mY3jR.eLbhX59K(backEvent), mY3jR.zDWsfFRp(backEvent), mY3jR.eszJ2B0a(backEvent), mY3jR.aXYSYCVY(backEvent));
    }
}
