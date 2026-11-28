package androidx.compose.ui.focus;

import androidx.compose.ui.node.DrXCNOo9;
import androidx.compose.ui.node.PNhZ1c;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Qq2TyU2J {
    public static final AfGFIA aXYSYCVY(FocusTargetNode focusTargetNode) {
        androidx.compose.ui.node.EY5bX eY5bXJwHWK;
        PNhZ1c pNhZ1cIQPti;
        VI3TfJlk focusOwner;
        DrXCNOo9 drXCNOo9XaBTL6e = focusTargetNode.wtGiK9b().xaBTL6e();
        if (drXCNOo9XaBTL6e == null || (eY5bXJwHWK = drXCNOo9XaBTL6e.jwHWK()) == null || (pNhZ1cIQPti = eY5bXJwHWK.iQPti()) == null || (focusOwner = pNhZ1cIQPti.getFocusOwner()) == null) {
            return null;
        }
        return focusOwner.aXYSYCVY();
    }

    public static final void eLbhX59K(FocusTargetNode focusTargetNode) {
        androidx.compose.ui.node.Lx1jI.uYRSwDm(focusTargetNode).getFocusOwner().zPJpxWz(focusTargetNode);
    }

    public static final AfGFIA zDWsfFRp(FocusTargetNode focusTargetNode) {
        return androidx.compose.ui.node.Lx1jI.uYRSwDm(focusTargetNode).getFocusOwner().aXYSYCVY();
    }
}
