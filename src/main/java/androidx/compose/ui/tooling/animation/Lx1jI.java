package androidx.compose.ui.tooling.animation;

import androidx.compose.animation.core.ROakya;
import androidx.compose.animation.tooling.ComposeAnimation;
import androidx.compose.animation.tooling.ComposeAnimationType;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI implements ComposeAnimation, JQAVH {
    public final Set aXYSYCVY;
    public final String eLbhX59K;
    public final ROakya eszJ2B0a;
    public final ComposeAnimationType zDWsfFRp = ComposeAnimationType.TRANSITION_ANIMATION;

    public Lx1jI(ROakya rOakya, Set set, String str) {
        this.eszJ2B0a = rOakya;
        this.aXYSYCVY = set;
        this.eLbhX59K = str;
    }

    @Override // androidx.compose.ui.tooling.animation.JQAVH
    public ROakya eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
