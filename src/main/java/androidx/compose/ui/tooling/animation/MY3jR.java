package androidx.compose.ui.tooling.animation;

import androidx.compose.animation.tooling.ComposeAnimation;
import androidx.compose.animation.tooling.ComposeAnimationType;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements ComposeAnimation {
    public static final C0553MY3jR dUI84 = new C0553MY3jR(null);
    public static final int oZ7qYn = 8;
    public static boolean rjljd6i;
    public final androidx.compose.animation.core.HicDZW aXYSYCVY;
    public final androidx.compose.animation.core.MY3jR eLbhX59K;
    public final HicDZW eszJ2B0a;
    public final Set ivfTYNl;
    public final String osx7Pl0E;
    public final ComposeAnimationType zDWsfFRp;

    /* JADX INFO: renamed from: androidx.compose.ui.tooling.animation.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0553MY3jR {
        public /* synthetic */ C0553MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR aXYSYCVY(N1vNRFSd.RFQ3AA8 rfq3aa8) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (eszJ2B0a() && rfq3aa8.eszJ2B0a().uYRSwDm() != null) {
                return new MY3jR(rfq3aa8.eLbhX59K(), rfq3aa8.aXYSYCVY(), rfq3aa8.eszJ2B0a(), defaultConstructorMarker);
            }
            return null;
        }

        public final boolean eszJ2B0a() {
            return MY3jR.rjljd6i;
        }

        public C0553MY3jR() {
        }
    }

    static {
        boolean z10 = false;
        for (ComposeAnimationType composeAnimationType : ComposeAnimationType.values()) {
            if (Intrinsics.areEqual(composeAnimationType.name(), "ANIMATE_X_AS_STATE")) {
                z10 = true;
                break;
            }
        }
        rjljd6i = z10;
    }

    public /* synthetic */ MY3jR(HicDZW hicDZW, androidx.compose.animation.core.HicDZW hicDZW2, androidx.compose.animation.core.MY3jR mY3jR, DefaultConstructorMarker defaultConstructorMarker) {
        this(hicDZW, hicDZW2, mY3jR);
    }

    public androidx.compose.animation.core.MY3jR aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final androidx.compose.animation.core.HicDZW eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final HicDZW zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public MY3jR(HicDZW hicDZW, androidx.compose.animation.core.HicDZW hicDZW2, androidx.compose.animation.core.MY3jR mY3jR) {
        Set set;
        this.eszJ2B0a = hicDZW;
        this.aXYSYCVY = hicDZW2;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = ComposeAnimationType.ANIMATE_X_AS_STATE;
        Object objUYRSwDm = aXYSYCVY().uYRSwDm();
        Intrinsics.checkNotNull(objUYRSwDm, "null cannot be cast to non-null type kotlin.Any");
        Object[] enumConstants = objUYRSwDm.getClass().getEnumConstants();
        this.ivfTYNl = (enumConstants == null || (set = ArraysKt.toSet(enumConstants)) == null) ? SetsKt.setOf(objUYRSwDm) : set;
        this.osx7Pl0E = aXYSYCVY().qLLw0g();
    }
}
