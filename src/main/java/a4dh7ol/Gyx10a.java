package a4dh7ol;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Gyx10a implements VI3TfJlk {
    public final int aXYSYCVY;
    public Exception dUI84;
    public final QChIE25g eLbhX59K;
    public final Object eszJ2B0a = new Object();
    public int ivfTYNl;
    public boolean oZ7qYn;
    public int osx7Pl0E;
    public int zDWsfFRp;

    public Gyx10a(int i10, QChIE25g qChIE25g) {
        this.aXYSYCVY = i10;
        this.eLbhX59K = qChIE25g;
    }

    private final void eszJ2B0a() {
        if (this.zDWsfFRp + this.ivfTYNl + this.osx7Pl0E == this.aXYSYCVY) {
            if (this.dUI84 == null) {
                if (this.oZ7qYn) {
                    this.eLbhX59K.sMxPLer();
                    return;
                } else {
                    this.eLbhX59K.bsO5Vo(null);
                    return;
                }
            }
            this.eLbhX59K.n84TFkA9(new ExecutionException(this.ivfTYNl + " out of " + this.aXYSYCVY + " underlying tasks failed", this.dUI84));
        }
    }

    @Override // a4dh7ol.N1vNRFSd
    public final void aXYSYCVY() {
        synchronized (this.eszJ2B0a) {
            this.osx7Pl0E++;
            this.oZ7qYn = true;
            eszJ2B0a();
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        synchronized (this.eszJ2B0a) {
            this.ivfTYNl++;
            this.dUI84 = exc;
            eszJ2B0a();
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        synchronized (this.eszJ2B0a) {
            this.zDWsfFRp++;
            eszJ2B0a();
        }
    }
}
