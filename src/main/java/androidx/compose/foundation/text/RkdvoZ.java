package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RkdvoZ {
    public static final MY3jR dUI84 = new MY3jR(null);
    public static final RkdvoZ oZ7qYn = new RkdvoZ(null, null, null, null, null, null, 63, null);
    public final Function1 aXYSYCVY;
    public final Function1 eLbhX59K;
    public final Function1 eszJ2B0a;
    public final Function1 ivfTYNl;
    public final Function1 osx7Pl0E;
    public final Function1 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RkdvoZ eszJ2B0a() {
            return RkdvoZ.oZ7qYn;
        }

        public MY3jR() {
        }
    }

    public RkdvoZ(Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6) {
        this.eszJ2B0a = function1;
        this.aXYSYCVY = function2;
        this.eLbhX59K = function3;
        this.zDWsfFRp = function4;
        this.ivfTYNl = function5;
        this.osx7Pl0E = function6;
    }

    public final Function1 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final Function1 dUI84() {
        return this.osx7Pl0E;
    }

    public final Function1 eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RkdvoZ)) {
            return false;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) obj;
        return this.eszJ2B0a == rkdvoZ.eszJ2B0a && this.aXYSYCVY == rkdvoZ.aXYSYCVY && this.eLbhX59K == rkdvoZ.eLbhX59K && this.zDWsfFRp == rkdvoZ.zDWsfFRp && this.ivfTYNl == rkdvoZ.ivfTYNl && this.osx7Pl0E == rkdvoZ.osx7Pl0E;
    }

    public int hashCode() {
        Function1 function1 = this.eszJ2B0a;
        int iHashCode = (function1 != null ? function1.hashCode() : 0) * 31;
        Function1 function2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (function2 != null ? function2.hashCode() : 0)) * 31;
        Function1 function3 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (function3 != null ? function3.hashCode() : 0)) * 31;
        Function1 function4 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (function4 != null ? function4.hashCode() : 0)) * 31;
        Function1 function5 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (function5 != null ? function5.hashCode() : 0)) * 31;
        Function1 function6 = this.osx7Pl0E;
        return iHashCode5 + (function6 != null ? function6.hashCode() : 0);
    }

    public final Function1 ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final Function1 osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final Function1 zDWsfFRp() {
        return this.eLbhX59K;
    }

    public /* synthetic */ RkdvoZ(Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : function1, (i10 & 2) != 0 ? null : function2, (i10 & 4) != 0 ? null : function3, (i10 & 8) != 0 ? null : function4, (i10 & 16) != 0 ? null : function5, (i10 & 32) != 0 ? null : function6);
    }
}
