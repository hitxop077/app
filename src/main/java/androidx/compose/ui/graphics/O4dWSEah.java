package androidx.compose.ui.graphics;

import android.graphics.Shader;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class O4dWSEah extends BcXKTU {
    private long createdSize;
    private Shader internalShader;

    public O4dWSEah() {
        super(null);
        this.createdSize = fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a();
    }

    @Override // androidx.compose.ui.graphics.BcXKTU
    /* JADX INFO: renamed from: applyTo-Pq9zytI */
    public final void mo201applyToPq9zytI(long j10, PEHS84h pEHS84h, float f10) {
        Shader shaderMo200createShaderuvyYCjk = this.internalShader;
        if (shaderMo200createShaderuvyYCjk == null || !fu36n3.VVpVRy.osx7Pl0E(this.createdSize, j10)) {
            if (fu36n3.VVpVRy.qLLw0g(j10)) {
                shaderMo200createShaderuvyYCjk = null;
                this.internalShader = null;
                this.createdSize = fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a();
            } else {
                shaderMo200createShaderuvyYCjk = mo200createShaderuvyYCjk(j10);
                this.internalShader = shaderMo200createShaderuvyYCjk;
                this.createdSize = j10;
            }
        }
        long jZDWsfFRp = pEHS84h.zDWsfFRp();
        ANa7XE.MY3jR mY3jR = ANa7XE.aXYSYCVY;
        if (!ANa7XE.yxejkub(jZDWsfFRp, mY3jR.eszJ2B0a())) {
            pEHS84h.rtsRj(mY3jR.eszJ2B0a());
        }
        if (!Intrinsics.areEqual(pEHS84h.sMxPLer(), shaderMo200createShaderuvyYCjk)) {
            pEHS84h.gA0EO(shaderMo200createShaderuvyYCjk);
        }
        if (pEHS84h.eszJ2B0a() == f10) {
            return;
        }
        pEHS84h.eLbhX59K(f10);
    }

    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public abstract Shader mo200createShaderuvyYCjk(long j10);
}
