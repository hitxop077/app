package androidx.compose.foundation.text.selection;

import androidx.compose.ui.platform.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w {
    public int aXYSYCVY;
    public androidx.compose.ui.input.pointer.IMpOqqn eLbhX59K;
    public final TEyEX eszJ2B0a;

    public LNd998w(TEyEX tEyEX) {
        this.eszJ2B0a = tEyEX;
    }

    public final boolean aXYSYCVY(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn, androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn2) {
        return O5Z56VT6.osx7Pl0E(this.eszJ2B0a, iMpOqqn, iMpOqqn2);
    }

    public final boolean eLbhX59K(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn, androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn2) {
        return iMpOqqn2.yxejkub() - iMpOqqn.yxejkub() < this.eszJ2B0a.ivfTYNl();
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final void zDWsfFRp(androidx.compose.ui.input.pointer.U080F u080f) {
        androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn = this.eLbhX59K;
        androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn2 = (androidx.compose.ui.input.pointer.IMpOqqn) u080f.eLbhX59K().get(0);
        if (iMpOqqn != null && eLbhX59K(iMpOqqn, iMpOqqn2) && aXYSYCVY(iMpOqqn, iMpOqqn2)) {
            this.aXYSYCVY++;
        } else {
            this.aXYSYCVY = 1;
        }
        this.eLbhX59K = iMpOqqn2;
    }
}
