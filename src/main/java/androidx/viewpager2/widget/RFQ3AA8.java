package androidx.viewpager2.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 {
    public final XbU7b aXYSYCVY;
    public int dUI84;
    public final RecyclerView eLbhX59K;
    public final ViewPager2 eszJ2B0a;
    public int ivfTYNl;
    public long oZ7qYn;
    public float osx7Pl0E;
    public VelocityTracker zDWsfFRp;

    public RFQ3AA8(ViewPager2 viewPager2, XbU7b xbU7b, RecyclerView recyclerView) {
        this.eszJ2B0a = viewPager2;
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = recyclerView;
    }

    public boolean aXYSYCVY() {
        if (this.aXYSYCVY.dUI84()) {
            return false;
        }
        this.dUI84 = 0;
        this.osx7Pl0E = 0;
        this.oZ7qYn = SystemClock.uptimeMillis();
        eLbhX59K();
        this.aXYSYCVY.qLLw0g();
        if (!this.aXYSYCVY.rjljd6i()) {
            this.eLbhX59K.stopScroll();
        }
        eszJ2B0a(this.oZ7qYn, 0, 0.0f, 0.0f);
        return true;
    }

    public final void eLbhX59K() {
        VelocityTracker velocityTracker = this.zDWsfFRp;
        if (velocityTracker != null) {
            velocityTracker.clear();
        } else {
            this.zDWsfFRp = VelocityTracker.obtain();
            this.ivfTYNl = ViewConfiguration.get(this.eszJ2B0a.getContext()).getScaledMaximumFlingVelocity();
        }
    }

    public final void eszJ2B0a(long j10, int i10, float f10, float f11) {
        MotionEvent motionEventObtain = MotionEvent.obtain(this.oZ7qYn, j10, i10, f10, f11, 0);
        this.zDWsfFRp.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }

    public boolean ivfTYNl(float f10) {
        if (!this.aXYSYCVY.oZ7qYn()) {
            return false;
        }
        float f11 = this.osx7Pl0E - f10;
        this.osx7Pl0E = f11;
        int iRound = Math.round(f11 - this.dUI84);
        this.dUI84 += iRound;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z10 = this.eszJ2B0a.getOrientation() == 0;
        int i10 = z10 ? iRound : 0;
        int i11 = z10 ? 0 : iRound;
        float f12 = z10 ? this.osx7Pl0E : 0.0f;
        float f13 = z10 ? 0.0f : this.osx7Pl0E;
        this.eLbhX59K.scrollBy(i10, i11);
        eszJ2B0a(jUptimeMillis, 2, f12, f13);
        return true;
    }

    public boolean osx7Pl0E() {
        return this.aXYSYCVY.oZ7qYn();
    }

    public boolean zDWsfFRp() {
        if (!this.aXYSYCVY.oZ7qYn()) {
            return false;
        }
        this.aXYSYCVY.uTIfLNK0();
        VelocityTracker velocityTracker = this.zDWsfFRp;
        velocityTracker.computeCurrentVelocity(1000, this.ivfTYNl);
        if (this.eLbhX59K.fling((int) velocityTracker.getXVelocity(), (int) velocityTracker.getYVelocity())) {
            return true;
        }
        this.eszJ2B0a.yxejkub();
        return true;
    }
}
