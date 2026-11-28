package androidx.compose.ui.node;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Bv3FS {
    public static final View eszJ2B0a(JQAVH jqavh) {
        if (!jqavh.wtGiK9b().aaT6EaG()) {
            hery3p.MY3jR.aXYSYCVY("Cannot get View because the Modifier node is not currently attached.");
        }
        Object objAXYSYCVY = I1KGSb0S.aXYSYCVY(Lx1jI.uTIfLNK0(jqavh));
        Intrinsics.checkNotNull(objAXYSYCVY, "null cannot be cast to non-null type android.view.View");
        return (View) objAXYSYCVY;
    }
}
