package nuw20tz;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FtzTzIH2 extends androidx.camera.core.AAnYcst {
    public Rect fdmP9GD;
    public final int pz7TsV;
    public final int vskcqLTQ;
    public final Q5YIo xINpNt2d;
    public final Object zYD7SXW6;

    public FtzTzIH2(androidx.camera.core.LNd998w lNd998w, Q5YIo q5YIo) {
        this(lNd998w, null, q5YIo);
    }

    @Override // androidx.camera.core.AAnYcst, androidx.camera.core.LNd998w
    public int getHeight() {
        return this.pz7TsV;
    }

    @Override // androidx.camera.core.AAnYcst, androidx.camera.core.LNd998w
    public int getWidth() {
        return this.vskcqLTQ;
    }

    @Override // androidx.camera.core.AAnYcst, androidx.camera.core.LNd998w
    public void mO2eijT(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, getWidth(), getHeight())) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.zYD7SXW6) {
            this.fdmP9GD = rect;
        }
    }

    @Override // androidx.camera.core.AAnYcst, androidx.camera.core.LNd998w
    public Q5YIo nCkWf() {
        return this.xINpNt2d;
    }

    @Override // androidx.camera.core.AAnYcst, androidx.camera.core.LNd998w
    public Rect rJZoEBN() {
        synchronized (this.zYD7SXW6) {
            try {
                if (this.fdmP9GD == null) {
                    return new Rect(0, 0, getWidth(), getHeight());
                }
                return new Rect(this.fdmP9GD);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public FtzTzIH2(androidx.camera.core.LNd998w lNd998w, Size size, Q5YIo q5YIo) {
        super(lNd998w);
        this.zYD7SXW6 = new Object();
        if (size == null) {
            this.vskcqLTQ = super.getWidth();
            this.pz7TsV = super.getHeight();
        } else {
            this.vskcqLTQ = size.getWidth();
            this.pz7TsV = size.getHeight();
        }
        this.xINpNt2d = q5YIo;
    }
}
