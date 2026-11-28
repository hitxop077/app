package p264ij;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR implements LNd998w {
    public float aXYSYCVY;
    public boolean dUI84;
    public float eLbhX59K;
    public N1vNRFSd eszJ2B0a;
    public final float ivfTYNl;
    public VelocityTracker osx7Pl0E;
    public final float zDWsfFRp;

    public MY3jR(Context context) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.ivfTYNl = viewConfiguration.getScaledMinimumFlingVelocity();
        this.zDWsfFRp = viewConfiguration.getScaledTouchSlop();
    }

    @Override // p264ij.LNd998w
    public boolean aXYSYCVY(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int action = motionEvent.getAction();
        if (action == 0) {
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.osx7Pl0E = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            this.aXYSYCVY = zDWsfFRp(motionEvent);
            this.eLbhX59K = ivfTYNl(motionEvent);
            this.dUI84 = false;
        } else if (action == 1) {
            if (this.dUI84 && this.osx7Pl0E != null) {
                this.aXYSYCVY = zDWsfFRp(motionEvent);
                this.eLbhX59K = ivfTYNl(motionEvent);
                this.osx7Pl0E.addMovement(motionEvent);
                this.osx7Pl0E.computeCurrentVelocity(1000);
                float xVelocity = this.osx7Pl0E.getXVelocity();
                float yVelocity = this.osx7Pl0E.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.ivfTYNl) {
                    this.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, this.eLbhX59K, -xVelocity, -yVelocity);
                }
            }
            VelocityTracker velocityTracker2 = this.osx7Pl0E;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.osx7Pl0E = null;
            }
        } else if (action == 2) {
            float fZDWsfFRp = zDWsfFRp(motionEvent);
            float fIvfTYNl = ivfTYNl(motionEvent);
            float f10 = fZDWsfFRp - this.aXYSYCVY;
            float f11 = fIvfTYNl - this.eLbhX59K;
            if (!this.dUI84) {
                this.dUI84 = Math.sqrt((double) ((f10 * f10) + (f11 * f11))) >= ((double) this.zDWsfFRp);
            }
            if (this.dUI84) {
                this.eszJ2B0a.aXYSYCVY(f10, f11);
                this.aXYSYCVY = fZDWsfFRp;
                this.eLbhX59K = fIvfTYNl;
                VelocityTracker velocityTracker3 = this.osx7Pl0E;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
            }
        } else if (action == 3 && (velocityTracker = this.osx7Pl0E) != null) {
            velocityTracker.recycle();
            this.osx7Pl0E = null;
        }
        return true;
    }

    @Override // p264ij.LNd998w
    public void eszJ2B0a(N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = n1vNRFSd;
    }

    public abstract float ivfTYNl(MotionEvent motionEvent);

    public abstract float zDWsfFRp(MotionEvent motionEvent);
}
