package androidx.compose.ui.tooling.animation;

import androidx.compose.animation.core.UvR31Td;
import androidx.compose.animation.tooling.ComposeAnimation;
import androidx.compose.animation.tooling.ComposeAnimationType;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 implements ComposeAnimation {
    public static boolean oZ7qYn;
    public final UvR31Td aXYSYCVY;
    public final ComposeAnimationType eLbhX59K;
    public final HicDZW eszJ2B0a;
    public final String ivfTYNl;
    public final Set zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W7Cnq5 aXYSYCVY(N1vNRFSd.GU39Hcg gU39Hcg) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (eszJ2B0a()) {
                return new W7Cnq5(gU39Hcg.aXYSYCVY(), gU39Hcg.eszJ2B0a(), defaultConstructorMarker);
            }
            return null;
        }

        public final boolean eszJ2B0a() {
            return W7Cnq5.oZ7qYn;
        }

        public MY3jR() {
        }
    }

    static {
        boolean z10 = false;
        for (ComposeAnimationType composeAnimationType : ComposeAnimationType.values()) {
            if (Intrinsics.areEqual(composeAnimationType.name(), "INFINITE_TRANSITION")) {
                z10 = true;
                break;
            }
        }
        oZ7qYn = z10;
    }

    public /* synthetic */ W7Cnq5(HicDZW hicDZW, UvR31Td uvR31Td, DefaultConstructorMarker defaultConstructorMarker) {
        this(hicDZW, uvR31Td);
    }

    public UvR31Td aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public W7Cnq5(HicDZW hicDZW, UvR31Td uvR31Td) {
        this.eszJ2B0a = hicDZW;
        this.aXYSYCVY = uvR31Td;
        this.eLbhX59K = ComposeAnimationType.INFINITE_TRANSITION;
        this.zDWsfFRp = SetsKt.setOf(0);
        this.ivfTYNl = aXYSYCVY().oZ7qYn();
    }
}
