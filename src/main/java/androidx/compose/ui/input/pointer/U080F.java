package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F {
    public final W7Cnq5 aXYSYCVY;
    public final int eLbhX59K;
    public final List eszJ2B0a;
    public int ivfTYNl;
    public final int zDWsfFRp;

    public U080F(List list, W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = w7Cnq5;
        MotionEvent motionEventIvfTYNl = ivfTYNl();
        this.eLbhX59K = SFMiYa.eszJ2B0a(motionEventIvfTYNl != null ? motionEventIvfTYNl.getButtonState() : 0);
        MotionEvent motionEventIvfTYNl2 = ivfTYNl();
        this.zDWsfFRp = UvR31Td.aXYSYCVY(motionEventIvfTYNl2 != null ? motionEventIvfTYNl2.getMetaState() : 0);
        this.ivfTYNl = eszJ2B0a();
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final void dUI84(int i10) {
        this.ivfTYNl = i10;
    }

    public final List eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final int eszJ2B0a() {
        MotionEvent motionEventIvfTYNl = ivfTYNl();
        if (motionEventIvfTYNl == null) {
            List list = this.eszJ2B0a;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                IMpOqqn iMpOqqn = (IMpOqqn) list.get(i10);
                if (VI3TfJlk.zDWsfFRp(iMpOqqn)) {
                    return O5Z56VT6.eszJ2B0a.ivfTYNl();
                }
                if (VI3TfJlk.aXYSYCVY(iMpOqqn)) {
                    return O5Z56VT6.eszJ2B0a.zDWsfFRp();
                }
            }
            return O5Z56VT6.eszJ2B0a.eLbhX59K();
        }
        int actionMasked = motionEventIvfTYNl.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    switch (actionMasked) {
                        case 5:
                            break;
                        case 6:
                            break;
                        case 7:
                            break;
                        case 8:
                            return O5Z56VT6.eszJ2B0a.osx7Pl0E();
                        case 9:
                            return O5Z56VT6.eszJ2B0a.eszJ2B0a();
                        case 10:
                            return O5Z56VT6.eszJ2B0a.aXYSYCVY();
                        default:
                            return O5Z56VT6.eszJ2B0a.dUI84();
                    }
                }
                return O5Z56VT6.eszJ2B0a.eLbhX59K();
            }
            return O5Z56VT6.eszJ2B0a.ivfTYNl();
        }
        return O5Z56VT6.eszJ2B0a.zDWsfFRp();
    }

    public final MotionEvent ivfTYNl() {
        W7Cnq5 w7Cnq5 = this.aXYSYCVY;
        if (w7Cnq5 != null) {
            return w7Cnq5.eLbhX59K();
        }
        return null;
    }

    public final int osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final W7Cnq5 zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public U080F(List list) {
        this(list, null);
    }
}
