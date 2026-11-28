package cfd8oos;

import nuw20tz.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends GU39Hcg.MY3jR {
    public final O5Z56VT6 aXYSYCVY;
    public final int eszJ2B0a;

    public MY3jR(int i10, O5Z56VT6 o5z56vt6) {
        this.eszJ2B0a = i10;
        if (o5z56vt6 == null) {
            throw new NullPointerException("Null cameraIdentifier");
        }
        this.aXYSYCVY = o5z56vt6;
    }

    @Override // cfd8oos.GU39Hcg.MY3jR
    public O5Z56VT6 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // cfd8oos.GU39Hcg.MY3jR
    public int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof GU39Hcg.MY3jR) {
            GU39Hcg.MY3jR mY3jR = (GU39Hcg.MY3jR) obj;
            if (this.eszJ2B0a == mY3jR.eLbhX59K() && this.aXYSYCVY.equals(mY3jR.aXYSYCVY())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.eszJ2B0a ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "Key{lifecycleOwnerHash=" + this.eszJ2B0a + ", cameraIdentifier=" + this.aXYSYCVY + "}";
    }
}
