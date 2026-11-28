package p264ij;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class RFQ3AA8 extends AAnYcst {
    public final ScaleGestureDetector zPJpxWz;

    public RFQ3AA8(Context context) {
        super(context);
        this.zPJpxWz = new ScaleGestureDetector(context, new MY3jR());
    }

    @Override // p264ij.AAnYcst, p264ij.MY3jR, p264ij.LNd998w
    public boolean aXYSYCVY(MotionEvent motionEvent) {
        this.zPJpxWz.onTouchEvent(motionEvent);
        return super.aXYSYCVY(motionEvent);
    }

    @Override // p264ij.LNd998w
    public boolean eLbhX59K() {
        return this.zPJpxWz.isInProgress();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ScaleGestureDetector.OnScaleGestureListener {
        public MY3jR() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            RFQ3AA8.this.eszJ2B0a.eLbhX59K(scaleGestureDetector.getScaleFactor(), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        }
    }
}
