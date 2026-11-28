package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW {
    public final FjjWA4N eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends MY3jR {
            public final long eszJ2B0a;

            public /* synthetic */ AAnYcst(long j10, DefaultConstructorMarker defaultConstructorMarker) {
                this(j10);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof AAnYcst) {
                    return fu36n3.W7Cnq5.zPJpxWz(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
                }
                return false;
            }

            public final long eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return fu36n3.W7Cnq5.yxejkub(this.eszJ2B0a);
            }

            public String toString() {
                return "Open(offset=" + ((Object) fu36n3.W7Cnq5.oyaOvpOs(this.eszJ2B0a)) + ')';
            }

            public AAnYcst(long j10) {
                super(null);
                this.eszJ2B0a = j10;
                if (!fu36n3.GU39Hcg.eLbhX59K(j10)) {
                    throw new IllegalStateException("ContextMenuState.Status should never be open with an unspecified offset. Use ContextMenuState.Status.Closed instead.");
                }
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.contextmenu.HicDZW$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0329MY3jR extends MY3jR {
            public static final C0329MY3jR eszJ2B0a = new C0329MY3jR();

            public C0329MY3jR() {
                super(null);
            }

            public String toString() {
                return "Closed";
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public HicDZW(MY3jR mY3jR) {
        this.eszJ2B0a = AWBQ0Hz.ivfTYNl(mY3jR, null, 2, null);
    }

    public final void aXYSYCVY(MY3jR mY3jR) {
        this.eszJ2B0a.setValue(mY3jR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof HicDZW) {
            return Intrinsics.areEqual(((HicDZW) obj).eszJ2B0a(), eszJ2B0a());
        }
        return false;
    }

    public final MY3jR eszJ2B0a() {
        return (MY3jR) this.eszJ2B0a.getValue();
    }

    public int hashCode() {
        return eszJ2B0a().hashCode();
    }

    public String toString() {
        return "ContextMenuState(status=" + eszJ2B0a() + ')';
    }

    public /* synthetic */ HicDZW(MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? MY3jR.C0329MY3jR.eszJ2B0a : mY3jR);
    }
}
