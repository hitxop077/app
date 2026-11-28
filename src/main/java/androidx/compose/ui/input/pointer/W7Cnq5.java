package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 {
    public final AliKj1I aXYSYCVY;
    public boolean eLbhX59K;
    public final androidx.collection.Jg4Z0Io9 eszJ2B0a;

    public W7Cnq5(androidx.collection.Jg4Z0Io9 jg4Z0Io9, AliKj1I aliKj1I) {
        this.eszJ2B0a = jg4Z0Io9;
        this.aXYSYCVY = aliKj1I;
    }

    public final androidx.collection.Jg4Z0Io9 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final MotionEvent eLbhX59K() {
        return this.aXYSYCVY.eszJ2B0a();
    }

    public final boolean eszJ2B0a(long j10) {
        Object obj;
        List listAXYSYCVY = this.aXYSYCVY.aXYSYCVY();
        int size = listAXYSYCVY.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = listAXYSYCVY.get(i10);
            if (RkdvoZ.zDWsfFRp(((ItX6BnZf) obj).zDWsfFRp(), j10)) {
                break;
            }
            i10++;
        }
        ItX6BnZf itX6BnZf = (ItX6BnZf) obj;
        if (itX6BnZf != null) {
            return itX6BnZf.eszJ2B0a();
        }
        return false;
    }

    public final void ivfTYNl(boolean z10) {
        this.eLbhX59K = z10;
    }

    public final boolean zDWsfFRp() {
        return this.eLbhX59K;
    }
}
