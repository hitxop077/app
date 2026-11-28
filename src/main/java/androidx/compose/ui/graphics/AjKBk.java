package androidx.compose.ui.graphics;

import android.graphics.Shader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AjKBk {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends O4dWSEah {
        public final /* synthetic */ Shader eszJ2B0a;

        public MY3jR(Shader shader) {
            this.eszJ2B0a = shader;
        }

        @Override // androidx.compose.ui.graphics.O4dWSEah
        /* JADX INFO: renamed from: createShader-uvyYCjk, reason: not valid java name */
        public Shader mo200createShaderuvyYCjk(long j10) {
            return this.eszJ2B0a;
        }
    }

    public static final O4dWSEah eszJ2B0a(Shader shader) {
        return new MY3jR(shader);
    }
}
