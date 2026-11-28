package nuw20tz;

import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import java.io.Closeable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface HTDmd extends Closeable, AutoCloseable {

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public static AAnYcst eLbhX59K(int i10, HTDmd hTDmd) {
            return new HicDZW(i10, hTDmd);
        }

        public abstract HTDmd aXYSYCVY();

        public abstract int eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public static MY3jR osx7Pl0E(Size size, Rect rect, androidx.camera.core.impl.QChIE25g qChIE25g, int i10, boolean z10) {
            return new GU39Hcg(size, rect, qChIE25g, i10, z10);
        }

        public abstract Rect aXYSYCVY();

        public abstract Size eLbhX59K();

        public abstract androidx.camera.core.impl.QChIE25g eszJ2B0a();

        public abstract int ivfTYNl();

        public abstract boolean zDWsfFRp();
    }

    Size aXYSYCVY();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void eS7gMnr(float[] fArr, float[] fArr2, boolean z10);

    void gGesuy64(float[] fArr, float[] fArr2);

    int getFormat();

    Surface wzitIAJ8(Executor executor, wodoxfe.MY3jR mY3jR);
}
