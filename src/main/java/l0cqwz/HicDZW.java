package l0cqwz;

import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW extends FtRxP0tp {
    public final Rect dUI84;
    public final Executor eLbhX59K;
    public final nuw20tz.B7egvu.GU39Hcg ivfTYNl;
    public final Matrix oZ7qYn;
    public final nuw20tz.B7egvu.GU39Hcg osx7Pl0E;
    public final boolean q1ORKN;
    public final int qLLw0g;
    public final int rjljd6i;
    public final List uTIfLNK0;
    public final nuw20tz.B7egvu.W7Cnq5 zDWsfFRp;
    public final int zPJpxWz;

    public HicDZW(Executor executor, nuw20tz.B7egvu.XbU7b xbU7b, nuw20tz.B7egvu.W7Cnq5 w7Cnq5, nuw20tz.B7egvu.GU39Hcg gU39Hcg, nuw20tz.B7egvu.GU39Hcg gU39Hcg2, Rect rect, Matrix matrix, int i10, int i11, int i12, boolean z10, List list) {
        if (executor == null) {
            throw new NullPointerException("Null appExecutor");
        }
        this.eLbhX59K = executor;
        this.zDWsfFRp = w7Cnq5;
        this.ivfTYNl = gU39Hcg;
        this.osx7Pl0E = gU39Hcg2;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.dUI84 = rect;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.oZ7qYn = matrix;
        this.rjljd6i = i10;
        this.zPJpxWz = i11;
        this.qLLw0g = i12;
        this.q1ORKN = z10;
        if (list == null) {
            throw new NullPointerException("Null sessionConfigCameraCaptureCallbacks");
        }
        this.uTIfLNK0 = list;
    }

    @Override // l0cqwz.FtRxP0tp
    public Executor dUI84() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FtRxP0tp) {
            FtRxP0tp ftRxP0tp = (FtRxP0tp) obj;
            if (this.eLbhX59K.equals(ftRxP0tp.dUI84())) {
                ftRxP0tp.zPJpxWz();
                nuw20tz.B7egvu.W7Cnq5 w7Cnq5 = this.zDWsfFRp;
                if (w7Cnq5 != null ? w7Cnq5.equals(ftRxP0tp.q1ORKN()) : ftRxP0tp.q1ORKN() == null) {
                    nuw20tz.B7egvu.GU39Hcg gU39Hcg = this.ivfTYNl;
                    if (gU39Hcg != null ? gU39Hcg.equals(ftRxP0tp.uTIfLNK0()) : ftRxP0tp.uTIfLNK0() == null) {
                        nuw20tz.B7egvu.GU39Hcg gU39Hcg2 = this.osx7Pl0E;
                        if (gU39Hcg2 != null ? gU39Hcg2.equals(ftRxP0tp.yxejkub()) : ftRxP0tp.yxejkub() == null) {
                            if (this.dUI84.equals(ftRxP0tp.rjljd6i()) && this.oZ7qYn.equals(ftRxP0tp.mTWLV()) && this.rjljd6i == ftRxP0tp.uYRSwDm() && this.zPJpxWz == ftRxP0tp.qLLw0g() && this.qLLw0g == ftRxP0tp.oZ7qYn() && this.q1ORKN == ftRxP0tp.oyaOvpOs() && this.uTIfLNK0.equals(ftRxP0tp.rJCQt16())) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.eLbhX59K.hashCode() ^ 1000003) * (-721379959);
        nuw20tz.B7egvu.W7Cnq5 w7Cnq5 = this.zDWsfFRp;
        int iHashCode2 = (iHashCode ^ (w7Cnq5 == null ? 0 : w7Cnq5.hashCode())) * 1000003;
        nuw20tz.B7egvu.GU39Hcg gU39Hcg = this.ivfTYNl;
        int iHashCode3 = (iHashCode2 ^ (gU39Hcg == null ? 0 : gU39Hcg.hashCode())) * 1000003;
        nuw20tz.B7egvu.GU39Hcg gU39Hcg2 = this.osx7Pl0E;
        return ((((((((((((((iHashCode3 ^ (gU39Hcg2 != null ? gU39Hcg2.hashCode() : 0)) * 1000003) ^ this.dUI84.hashCode()) * 1000003) ^ this.oZ7qYn.hashCode()) * 1000003) ^ this.rjljd6i) * 1000003) ^ this.zPJpxWz) * 1000003) ^ this.qLLw0g) * 1000003) ^ (this.q1ORKN ? 1231 : 1237)) * 1000003) ^ this.uTIfLNK0.hashCode();
    }

    @Override // l0cqwz.FtRxP0tp
    public Matrix mTWLV() {
        return this.oZ7qYn;
    }

    @Override // l0cqwz.FtRxP0tp
    public int oZ7qYn() {
        return this.qLLw0g;
    }

    @Override // l0cqwz.FtRxP0tp
    public boolean oyaOvpOs() {
        return this.q1ORKN;
    }

    @Override // l0cqwz.FtRxP0tp
    public nuw20tz.B7egvu.W7Cnq5 q1ORKN() {
        return this.zDWsfFRp;
    }

    @Override // l0cqwz.FtRxP0tp
    public int qLLw0g() {
        return this.zPJpxWz;
    }

    @Override // l0cqwz.FtRxP0tp
    public List rJCQt16() {
        return this.uTIfLNK0;
    }

    @Override // l0cqwz.FtRxP0tp
    public Rect rjljd6i() {
        return this.dUI84;
    }

    public String toString() {
        return "TakePictureRequest{appExecutor=" + this.eLbhX59K + ", inMemoryCallback=" + ((Object) null) + ", onDiskCallback=" + this.zDWsfFRp + ", outputFileOptions=" + this.ivfTYNl + ", secondaryOutputFileOptions=" + this.osx7Pl0E + ", cropRect=" + this.dUI84 + ", sensorToBufferTransform=" + this.oZ7qYn + ", rotationDegrees=" + this.rjljd6i + ", jpegQuality=" + this.zPJpxWz + ", captureMode=" + this.qLLw0g + ", simultaneousCapture=" + this.q1ORKN + ", sessionConfigCameraCaptureCallbacks=" + this.uTIfLNK0 + "}";
    }

    @Override // l0cqwz.FtRxP0tp
    public nuw20tz.B7egvu.GU39Hcg uTIfLNK0() {
        return this.ivfTYNl;
    }

    @Override // l0cqwz.FtRxP0tp
    public int uYRSwDm() {
        return this.rjljd6i;
    }

    @Override // l0cqwz.FtRxP0tp
    public nuw20tz.B7egvu.GU39Hcg yxejkub() {
        return this.osx7Pl0E;
    }

    @Override // l0cqwz.FtRxP0tp
    public nuw20tz.B7egvu.XbU7b zPJpxWz() {
        return null;
    }
}
