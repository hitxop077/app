package nuw20tz;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg extends HTDmd.MY3jR {
    public final Rect aXYSYCVY;
    public final androidx.camera.core.impl.QChIE25g eLbhX59K;
    public final Size eszJ2B0a;
    public final boolean ivfTYNl;
    public final int zDWsfFRp;

    public GU39Hcg(Size size, Rect rect, androidx.camera.core.impl.QChIE25g qChIE25g, int i10, boolean z10) {
        if (size == null) {
            throw new NullPointerException("Null inputSize");
        }
        this.eszJ2B0a = size;
        if (rect == null) {
            throw new NullPointerException("Null inputCropRect");
        }
        this.aXYSYCVY = rect;
        this.eLbhX59K = qChIE25g;
        this.zDWsfFRp = i10;
        this.ivfTYNl = z10;
    }

    @Override // nuw20tz.HTDmd.MY3jR
    public Rect aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // nuw20tz.HTDmd.MY3jR
    public Size eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        androidx.camera.core.impl.QChIE25g qChIE25g;
        if (obj == this) {
            return true;
        }
        if (obj instanceof HTDmd.MY3jR) {
            HTDmd.MY3jR mY3jR = (HTDmd.MY3jR) obj;
            if (this.eszJ2B0a.equals(mY3jR.eLbhX59K()) && this.aXYSYCVY.equals(mY3jR.aXYSYCVY()) && ((qChIE25g = this.eLbhX59K) != null ? qChIE25g.equals(mY3jR.eszJ2B0a()) : mY3jR.eszJ2B0a() == null) && this.zDWsfFRp == mY3jR.ivfTYNl() && this.ivfTYNl == mY3jR.zDWsfFRp()) {
                return true;
            }
        }
        return false;
    }

    @Override // nuw20tz.HTDmd.MY3jR
    public androidx.camera.core.impl.QChIE25g eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = (((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003;
        androidx.camera.core.impl.QChIE25g qChIE25g = this.eLbhX59K;
        return ((((iHashCode ^ (qChIE25g == null ? 0 : qChIE25g.hashCode())) * 1000003) ^ this.zDWsfFRp) * 1000003) ^ (this.ivfTYNl ? 1231 : 1237);
    }

    @Override // nuw20tz.HTDmd.MY3jR
    public int ivfTYNl() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "CameraInputInfo{inputSize=" + this.eszJ2B0a + ", inputCropRect=" + this.aXYSYCVY + ", cameraInternal=" + this.eLbhX59K + ", rotationDegrees=" + this.zDWsfFRp + ", mirroring=" + this.ivfTYNl + "}";
    }

    @Override // nuw20tz.HTDmd.MY3jR
    public boolean zDWsfFRp() {
        return this.ivfTYNl;
    }
}
