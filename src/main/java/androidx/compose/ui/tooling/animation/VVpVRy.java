package androidx.compose.ui.tooling.animation;

import androidx.compose.animation.tooling.ComposeAnimation;
import androidx.compose.animation.tooling.ComposeAnimationType;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy implements ComposeAnimation {
    public static boolean dUI84;
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public final ComposeAnimationType aXYSYCVY;
    public final Object eLbhX59K;
    public final String eszJ2B0a;
    public final Set zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY() {
            return VVpVRy.dUI84;
        }

        public final VVpVRy eszJ2B0a(String str) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (aXYSYCVY()) {
                return new VVpVRy(str, defaultConstructorMarker);
            }
            return null;
        }

        public MY3jR() {
        }
    }

    static {
        boolean z10 = false;
        for (ComposeAnimationType composeAnimationType : ComposeAnimationType.values()) {
            if (Intrinsics.areEqual(composeAnimationType.name(), "UNSUPPORTED")) {
                z10 = true;
                break;
            }
        }
        dUI84 = z10;
    }

    public /* synthetic */ VVpVRy(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public VVpVRy(String str) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = ComposeAnimationType.UNSUPPORTED;
        this.eLbhX59K = 0;
        this.zDWsfFRp = SetsKt.emptySet();
    }
}
