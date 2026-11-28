package androidx.compose.ui.text.input;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class FsJiNjAN {
    public final AtomicReference aXYSYCVY = new AtomicReference(null);
    public final QChIE25g eszJ2B0a;

    public FsJiNjAN(QChIE25g qChIE25g) {
        this.eszJ2B0a = qChIE25g;
    }

    public final void aXYSYCVY() {
        this.eszJ2B0a.zDWsfFRp();
    }

    public void dUI84(VX4rr vX4rr) {
        if (androidx.camera.view.H8UuVVi.eszJ2B0a(this.aXYSYCVY, vX4rr, null)) {
            this.eszJ2B0a.eszJ2B0a();
        }
    }

    public final void eLbhX59K() {
        if (eszJ2B0a() != null) {
            this.eszJ2B0a.osx7Pl0E();
        }
    }

    public final VX4rr eszJ2B0a() {
        return (VX4rr) this.aXYSYCVY.get();
    }

    public final void ivfTYNl() {
        this.eszJ2B0a.eLbhX59K();
        this.aXYSYCVY.set(new VX4rr(this, this.eszJ2B0a));
    }

    public final void osx7Pl0E() {
        this.eszJ2B0a.eszJ2B0a();
    }

    public VX4rr zDWsfFRp(CWlPQz9u cWlPQz9u, O5Z56VT6 o5z56vt6, Function1 function1, Function1 function2) {
        this.eszJ2B0a.oZ7qYn(cWlPQz9u, o5z56vt6, function1, function2);
        VX4rr vX4rr = new VX4rr(this, this.eszJ2B0a);
        this.aXYSYCVY.set(vX4rr);
        return vX4rr;
    }
}
