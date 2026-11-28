package p264ij;

import android.content.Context;
import android.view.MotionEvent;
import p234hj.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst extends MY3jR {
    public int oZ7qYn;
    public int rjljd6i;

    public AAnYcst(Context context) {
        super(context);
        this.oZ7qYn = -1;
        this.rjljd6i = 0;
    }

    @Override // p264ij.MY3jR, p264ij.LNd998w
    public boolean aXYSYCVY(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action == 1 || action == 3) {
                this.oZ7qYn = -1;
            } else if (action == 6) {
                int iEszJ2B0a = MY3jR.eszJ2B0a(motionEvent.getAction());
                if (motionEvent.getPointerId(iEszJ2B0a) == this.oZ7qYn) {
                    int i10 = iEszJ2B0a != 0 ? 0 : 1;
                    this.oZ7qYn = motionEvent.getPointerId(i10);
                    this.aXYSYCVY = motionEvent.getX(i10);
                    this.eLbhX59K = motionEvent.getY(i10);
                }
            }
        } else {
            this.oZ7qYn = motionEvent.getPointerId(0);
        }
        int i11 = this.oZ7qYn;
        this.rjljd6i = motionEvent.findPointerIndex(i11 != -1 ? i11 : 0);
        return super.aXYSYCVY(motionEvent);
    }

    @Override // p264ij.MY3jR
    public float ivfTYNl(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.rjljd6i);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    @Override // p264ij.MY3jR
    public float zDWsfFRp(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.rjljd6i);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }
}
