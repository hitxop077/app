package l0cqwz;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.impl.JnxaAci;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AL02fFI implements androidx.camera.core.LNd998w {
    public final nuw20tz.Q5YIo fdmP9GD;
    public final int gmzPK;
    public final Object njNibPNp;
    public final int vo5p9AUA;
    public androidx.camera.core.LNd998w.MY3jR[] xINpNt2d;
    public final Rect zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements nuw20tz.Q5YIo {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ Matrix eLbhX59K;
        public final /* synthetic */ long eszJ2B0a;

        public AAnYcst(long j10, int i10, Matrix matrix) {
            this.eszJ2B0a = j10;
            this.aXYSYCVY = i10;
            this.eLbhX59K = matrix;
        }

        @Override // nuw20tz.Q5YIo
        public JnxaAci aXYSYCVY() {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain TagBundle");
        }

        @Override // nuw20tz.Q5YIo
        public long eszJ2B0a() {
            return this.eszJ2B0a;
        }

        @Override // nuw20tz.Q5YIo
        public int ivfTYNl() {
            return this.aXYSYCVY;
        }

        @Override // nuw20tz.Q5YIo
        public void zDWsfFRp(irvr1b.GU39Hcg.AAnYcst aAnYcst) {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain Exif data.");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements androidx.camera.core.LNd998w.MY3jR {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ ByteBuffer eLbhX59K;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, int i11, ByteBuffer byteBuffer) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = byteBuffer;
        }

        @Override // androidx.camera.core.LNd998w.MY3jR
        public int ivfTYNl() {
            return this.eszJ2B0a;
        }

        @Override // androidx.camera.core.LNd998w.MY3jR
        public int osx7Pl0E() {
            return this.aXYSYCVY;
        }

        @Override // androidx.camera.core.LNd998w.MY3jR
        public ByteBuffer zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    public AL02fFI(nhyo99.RkdvoZ rkdvoZ) {
        this((Bitmap) rkdvoZ.eLbhX59K(), rkdvoZ.aXYSYCVY(), rkdvoZ.osx7Pl0E(), rkdvoZ.dUI84(), rkdvoZ.eszJ2B0a().eszJ2B0a());
    }

    public static nuw20tz.Q5YIo ivfTYNl(long j10, int i10, Matrix matrix) {
        return new AAnYcst(j10, i10, matrix);
    }

    public static androidx.camera.core.LNd998w.MY3jR osx7Pl0E(ByteBuffer byteBuffer, int i10, int i11) {
        return new MY3jR(i10, i11, byteBuffer);
    }

    @Override // androidx.camera.core.LNd998w, java.lang.AutoCloseable
    public void close() {
        synchronized (this.njNibPNp) {
            eszJ2B0a();
            this.xINpNt2d = null;
        }
    }

    public final void eszJ2B0a() {
        synchronized (this.njNibPNp) {
            wodoxfe.HicDZW.zPJpxWz(this.xINpNt2d != null, "The image is closed.");
        }
    }

    @Override // androidx.camera.core.LNd998w
    public int getFormat() {
        synchronized (this.njNibPNp) {
            eszJ2B0a();
        }
        return 1;
    }

    @Override // androidx.camera.core.LNd998w
    public int getHeight() {
        int i10;
        synchronized (this.njNibPNp) {
            eszJ2B0a();
            i10 = this.gmzPK;
        }
        return i10;
    }

    @Override // androidx.camera.core.LNd998w
    public int getWidth() {
        int i10;
        synchronized (this.njNibPNp) {
            eszJ2B0a();
            i10 = this.vo5p9AUA;
        }
        return i10;
    }

    @Override // androidx.camera.core.LNd998w
    public void mO2eijT(Rect rect) {
        synchronized (this.njNibPNp) {
            try {
                eszJ2B0a();
                if (rect != null) {
                    this.zYD7SXW6.set(rect);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.LNd998w
    public nuw20tz.Q5YIo nCkWf() {
        nuw20tz.Q5YIo q5YIo;
        synchronized (this.njNibPNp) {
            eszJ2B0a();
            q5YIo = this.fdmP9GD;
        }
        return q5YIo;
    }

    @Override // androidx.camera.core.LNd998w
    public androidx.camera.core.LNd998w.MY3jR[] pv6OM() {
        androidx.camera.core.LNd998w.MY3jR[] mY3jRArr;
        synchronized (this.njNibPNp) {
            eszJ2B0a();
            androidx.camera.core.LNd998w.MY3jR[] mY3jRArr2 = this.xINpNt2d;
            Objects.requireNonNull(mY3jRArr2);
            mY3jRArr = mY3jRArr2;
        }
        return mY3jRArr;
    }

    @Override // androidx.camera.core.LNd998w
    public Rect rJZoEBN() {
        Rect rect;
        synchronized (this.njNibPNp) {
            eszJ2B0a();
            rect = this.zYD7SXW6;
        }
        return rect;
    }

    @Override // androidx.camera.core.LNd998w
    public Image sgXstV() {
        synchronized (this.njNibPNp) {
            eszJ2B0a();
        }
        return null;
    }

    public AL02fFI(Bitmap bitmap, Rect rect, int i10, Matrix matrix, long j10) {
        this(jo3h9.AAnYcst.ivfTYNl(bitmap), 4, bitmap.getWidth(), bitmap.getHeight(), rect, i10, matrix, j10);
    }

    public AL02fFI(ByteBuffer byteBuffer, int i10, int i11, int i12, Rect rect, int i13, Matrix matrix, long j10) {
        this.njNibPNp = new Object();
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = rect;
        this.fdmP9GD = ivfTYNl(j10, i13, matrix);
        byteBuffer.rewind();
        this.xINpNt2d = new androidx.camera.core.LNd998w.MY3jR[]{osx7Pl0E(byteBuffer, i11 * i10, i10)};
    }
}
