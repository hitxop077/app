package androidx.compose.ui.text.platform;

import android.graphics.Matrix;
import android.graphics.Shader;
import androidx.compose.ui.graphics.AjKBk;
import androidx.compose.ui.graphics.BB13E1gA;
import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.graphics.O4dWSEah;
import androidx.compose.ui.graphics.Wg91SLQ;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public static final void aXYSYCVY(androidx.compose.ui.text.SFMiYa sFMiYa, Wg91SLQ wg91SLQ, BcXKTU bcXKTU, float f10, IY86dI iY86dI, androidx.compose.ui.text.style.Lx1jI lx1jI, androidx.compose.ui.graphics.drawscope.W7Cnq5 w7Cnq5, int i10) {
        List listSMxPLer = sFMiYa.sMxPLer();
        int size = listSMxPLer.size();
        for (int i11 = 0; i11 < size; i11++) {
            androidx.compose.ui.text.AXWzg4r aXWzg4r = (androidx.compose.ui.text.AXWzg4r) listSMxPLer.get(i11);
            aXWzg4r.ivfTYNl().eImdmIyv(wg91SLQ, bcXKTU, f10, iY86dI, lx1jI, w7Cnq5, i10);
            wg91SLQ.eLbhX59K(0.0f, aXWzg4r.ivfTYNl().getHeight());
        }
    }

    public static final void eszJ2B0a(androidx.compose.ui.text.SFMiYa sFMiYa, Wg91SLQ wg91SLQ, BcXKTU bcXKTU, float f10, IY86dI iY86dI, androidx.compose.ui.text.style.Lx1jI lx1jI, androidx.compose.ui.graphics.drawscope.W7Cnq5 w7Cnq5, int i10) {
        wg91SLQ.c1pvtY();
        if (sFMiYa.sMxPLer().size() <= 1 || (bcXKTU instanceof BB13E1gA)) {
            aXYSYCVY(sFMiYa, wg91SLQ, bcXKTU, f10, iY86dI, lx1jI, w7Cnq5, i10);
        } else if (bcXKTU instanceof O4dWSEah) {
            List listSMxPLer = sFMiYa.sMxPLer();
            int size = listSMxPLer.size();
            float fMax = 0.0f;
            float height = 0.0f;
            for (int i11 = 0; i11 < size; i11++) {
                androidx.compose.ui.text.AXWzg4r aXWzg4r = (androidx.compose.ui.text.AXWzg4r) listSMxPLer.get(i11);
                height += aXWzg4r.ivfTYNl().getHeight();
                fMax = Math.max(fMax, aXWzg4r.ivfTYNl().getWidth());
            }
            Shader shaderMo200createShaderuvyYCjk = ((O4dWSEah) bcXKTU).mo200createShaderuvyYCjk(fu36n3.SFMiYa.eszJ2B0a(fMax, height));
            Matrix matrix = new Matrix();
            shaderMo200createShaderuvyYCjk.getLocalMatrix(matrix);
            List listSMxPLer2 = sFMiYa.sMxPLer();
            int size2 = listSMxPLer2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                androidx.compose.ui.text.AXWzg4r aXWzg4r2 = (androidx.compose.ui.text.AXWzg4r) listSMxPLer2.get(i12);
                aXWzg4r2.ivfTYNl().eImdmIyv(wg91SLQ, AjKBk.eszJ2B0a(shaderMo200createShaderuvyYCjk), f10, iY86dI, lx1jI, w7Cnq5, i10);
                wg91SLQ.eLbhX59K(0.0f, aXWzg4r2.ivfTYNl().getHeight());
                matrix.setTranslate(0.0f, -aXWzg4r2.ivfTYNl().getHeight());
                shaderMo200createShaderuvyYCjk.setLocalMatrix(matrix);
            }
        }
        wg91SLQ.rJCQt16();
    }
}
