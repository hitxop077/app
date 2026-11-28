package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.impl.JnxaAci;
import java.nio.ByteBuffer;
import nuw20tz.Q5YIo;
import nuw20tz.VaiTyLF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements LNd998w {
    public final Q5YIo gmzPK;
    public final Image njNibPNp;
    public final C0297MY3jR[] vo5p9AUA;

    /* JADX INFO: renamed from: androidx.camera.core.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0297MY3jR implements LNd998w.MY3jR {
        public final Image.Plane eszJ2B0a;

        public C0297MY3jR(Image.Plane plane) {
            this.eszJ2B0a = plane;
        }

        @Override // androidx.camera.core.LNd998w.MY3jR
        public int ivfTYNl() {
            return this.eszJ2B0a.getRowStride();
        }

        @Override // androidx.camera.core.LNd998w.MY3jR
        public int osx7Pl0E() {
            return this.eszJ2B0a.getPixelStride();
        }

        @Override // androidx.camera.core.LNd998w.MY3jR
        public ByteBuffer zDWsfFRp() {
            return this.eszJ2B0a.getBuffer();
        }
    }

    public MY3jR(Image image) {
        this.njNibPNp = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.vo5p9AUA = new C0297MY3jR[planes.length];
            for (int i10 = 0; i10 < planes.length; i10++) {
                this.vo5p9AUA[i10] = new C0297MY3jR(planes[i10]);
            }
        } else {
            this.vo5p9AUA = new C0297MY3jR[0];
        }
        this.gmzPK = VaiTyLF.osx7Pl0E(JnxaAci.aXYSYCVY(), image.getTimestamp(), 0, new Matrix(), 0);
    }

    @Override // androidx.camera.core.LNd998w, java.lang.AutoCloseable
    public void close() {
        this.njNibPNp.close();
    }

    @Override // androidx.camera.core.LNd998w
    public int getFormat() {
        return this.njNibPNp.getFormat();
    }

    @Override // androidx.camera.core.LNd998w
    public int getHeight() {
        return this.njNibPNp.getHeight();
    }

    @Override // androidx.camera.core.LNd998w
    public int getWidth() {
        return this.njNibPNp.getWidth();
    }

    @Override // androidx.camera.core.LNd998w
    public void mO2eijT(Rect rect) {
        this.njNibPNp.setCropRect(rect);
    }

    @Override // androidx.camera.core.LNd998w
    public Q5YIo nCkWf() {
        return this.gmzPK;
    }

    @Override // androidx.camera.core.LNd998w
    public LNd998w.MY3jR[] pv6OM() {
        return this.vo5p9AUA;
    }

    @Override // androidx.camera.core.LNd998w
    public Rect rJZoEBN() {
        return this.njNibPNp.getCropRect();
    }

    @Override // androidx.camera.core.LNd998w
    public Image sgXstV() {
        return this.njNibPNp;
    }
}
