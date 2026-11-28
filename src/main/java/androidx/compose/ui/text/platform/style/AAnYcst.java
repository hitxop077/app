package androidx.compose.ui.text.platform.style;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.graphics.O4dWSEah;
import androidx.compose.ui.text.platform.GU39Hcg;
import fu36n3.VVpVRy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst extends CharacterStyle implements UpdateAppearance {
    public final O4dWSEah njNibPNp;
    public final float vo5p9AUA;
    public final FjjWA4N gmzPK = AWBQ0Hz.ivfTYNl(VVpVRy.eLbhX59K(VVpVRy.aXYSYCVY.eszJ2B0a()), null, 2, null);
    public final QwG7ExJ zYD7SXW6 = SvaBAkIt.ivfTYNl(new MY3jR());

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Shader invoke() {
            if (AAnYcst.this.aXYSYCVY() == 9205357640488583168L || VVpVRy.qLLw0g(AAnYcst.this.aXYSYCVY())) {
                return null;
            }
            return AAnYcst.this.eszJ2B0a().mo200createShaderuvyYCjk(AAnYcst.this.aXYSYCVY());
        }
    }

    public AAnYcst(O4dWSEah o4dWSEah, float f10) {
        this.njNibPNp = o4dWSEah;
        this.vo5p9AUA = f10;
    }

    public final long aXYSYCVY() {
        return ((VVpVRy) this.gmzPK.getValue()).uTIfLNK0();
    }

    public final void eLbhX59K(long j10) {
        this.gmzPK.setValue(VVpVRy.eLbhX59K(j10));
    }

    public final O4dWSEah eszJ2B0a() {
        return this.njNibPNp;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        GU39Hcg.eszJ2B0a(textPaint, this.vo5p9AUA);
        textPaint.setShader((Shader) this.zYD7SXW6.getValue());
    }
}
