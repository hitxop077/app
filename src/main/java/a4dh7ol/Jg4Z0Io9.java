package a4dh7ol;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Jg4Z0Io9 implements OnSuccessListener, OnFailureListener, N1vNRFSd, EY5bX {
    public final RFQ3AA8 aXYSYCVY;
    public final QChIE25g eLbhX59K;
    public final Executor eszJ2B0a;

    public Jg4Z0Io9(Executor executor, RFQ3AA8 rfq3aa8, QChIE25g qChIE25g) {
        this.eszJ2B0a = executor;
        this.aXYSYCVY = rfq3aa8;
        this.eLbhX59K = qChIE25g;
    }

    @Override // a4dh7ol.N1vNRFSd
    public final void aXYSYCVY() {
        this.eLbhX59K.sMxPLer();
    }

    @Override // a4dh7ol.EY5bX
    public final void eLbhX59K(Task task) {
        this.eszJ2B0a.execute(new JmXmcSi(this, task));
    }

    @Override // a4dh7ol.EY5bX
    public final void eszJ2B0a() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        this.eLbhX59K.n84TFkA9(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        this.eLbhX59K.bsO5Vo(obj);
    }
}
