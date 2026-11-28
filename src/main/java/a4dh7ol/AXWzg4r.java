package a4dh7ol;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AXWzg4r implements EY5bX {
    public final RFQ3AA8 aXYSYCVY;
    public final QChIE25g eLbhX59K;
    public final Executor eszJ2B0a;

    public AXWzg4r(Executor executor, RFQ3AA8 rfq3aa8, QChIE25g qChIE25g) {
        this.eszJ2B0a = executor;
        this.aXYSYCVY = rfq3aa8;
        this.eLbhX59K = qChIE25g;
    }

    @Override // a4dh7ol.EY5bX
    public final void eLbhX59K(Task task) {
        this.eszJ2B0a.execute(new O5Z56VT6(this, task));
    }

    @Override // a4dh7ol.EY5bX
    public final void eszJ2B0a() {
        throw new UnsupportedOperationException();
    }
}
