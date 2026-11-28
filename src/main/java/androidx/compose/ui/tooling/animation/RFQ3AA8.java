package androidx.compose.ui.tooling.animation;

import androidx.compose.animation.core.ROakya;
import androidx.compose.animation.tooling.ComposeAnimation;
import androidx.compose.animation.tooling.ComposeAnimationType;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements ComposeAnimation {
    public final String aXYSYCVY;
    public final ComposeAnimationType eLbhX59K = ComposeAnimationType.ANIMATED_VISIBILITY;
    public final ROakya eszJ2B0a;
    public final Set zDWsfFRp;

    public RFQ3AA8(ROakya rOakya, String str) {
        this.eszJ2B0a = rOakya;
        this.aXYSYCVY = str;
        yadzbrf.MY3jR.C2359MY3jR c2359MY3jR = yadzbrf.MY3jR.aXYSYCVY;
        this.zDWsfFRp = SetsKt.setOf((Object[]) new yadzbrf.MY3jR[]{yadzbrf.MY3jR.eLbhX59K(c2359MY3jR.eszJ2B0a()), yadzbrf.MY3jR.eLbhX59K(c2359MY3jR.aXYSYCVY())});
    }

    public final ROakya aXYSYCVY() {
        Object orNull = CollectionsKt.getOrNull(eszJ2B0a().jAM6dcNA(), 0);
        if (orNull instanceof ROakya) {
            return (ROakya) orNull;
        }
        return null;
    }

    public ROakya eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
