package dkax3h0;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HicDZW {
    public long aXYSYCVY;
    public TimeInterpolator eLbhX59K;
    public long eszJ2B0a;
    public int ivfTYNl;
    public int zDWsfFRp;

    public HicDZW(long j10, long j11) {
        this.eLbhX59K = null;
        this.zDWsfFRp = 0;
        this.ivfTYNl = 1;
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
    }

    public static HicDZW aXYSYCVY(ValueAnimator valueAnimator) {
        HicDZW hicDZW = new HicDZW(valueAnimator.getStartDelay(), valueAnimator.getDuration(), osx7Pl0E(valueAnimator));
        hicDZW.zDWsfFRp = valueAnimator.getRepeatCount();
        hicDZW.ivfTYNl = valueAnimator.getRepeatMode();
        return hicDZW;
    }

    public static TimeInterpolator osx7Pl0E(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
            return MY3jR.aXYSYCVY;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            return MY3jR.eLbhX59K;
        }
        return interpolator instanceof DecelerateInterpolator ? MY3jR.zDWsfFRp : interpolator;
    }

    public int dUI84() {
        return this.zDWsfFRp;
    }

    public long eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        if (eLbhX59K() == hicDZW.eLbhX59K() && zDWsfFRp() == hicDZW.zDWsfFRp() && dUI84() == hicDZW.dUI84() && oZ7qYn() == hicDZW.oZ7qYn()) {
            return ivfTYNl().getClass().equals(hicDZW.ivfTYNl().getClass());
        }
        return false;
    }

    public void eszJ2B0a(Animator animator) {
        animator.setStartDelay(eLbhX59K());
        animator.setDuration(zDWsfFRp());
        animator.setInterpolator(ivfTYNl());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(dUI84());
            valueAnimator.setRepeatMode(oZ7qYn());
        }
    }

    public int hashCode() {
        return (((((((((int) (eLbhX59K() ^ (eLbhX59K() >>> 32))) * 31) + ((int) (zDWsfFRp() ^ (zDWsfFRp() >>> 32)))) * 31) + ivfTYNl().getClass().hashCode()) * 31) + dUI84()) * 31) + oZ7qYn();
    }

    public TimeInterpolator ivfTYNl() {
        TimeInterpolator timeInterpolator = this.eLbhX59K;
        return timeInterpolator != null ? timeInterpolator : MY3jR.aXYSYCVY;
    }

    public int oZ7qYn() {
        return this.ivfTYNl;
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + eLbhX59K() + " duration: " + zDWsfFRp() + " interpolator: " + ivfTYNl().getClass() + " repeatCount: " + dUI84() + " repeatMode: " + oZ7qYn() + "}\n";
    }

    public long zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public HicDZW(long j10, long j11, TimeInterpolator timeInterpolator) {
        this.zDWsfFRp = 0;
        this.ivfTYNl = 1;
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = timeInterpolator;
    }
}
