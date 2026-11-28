package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class U080F {
    public final VI3TfJlk aXYSYCVY;
    public int dUI84;
    public final AAnYcst eLbhX59K;
    public final Context eszJ2B0a;
    public VelocityTracker ivfTYNl;
    public int oZ7qYn;
    public float osx7Pl0E;
    public int rjljd6i;
    public final MY3jR zDWsfFRp;
    public final int[] zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst {
        void eszJ2B0a(Context context, int[] iArr, MotionEvent motionEvent, int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface MY3jR {
        float eszJ2B0a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10);
    }

    public U080F(Context context, VI3TfJlk vI3TfJlk) {
        this(context, vI3TfJlk, new AAnYcst() { // from class: androidx.core.view.VVpVRy
            @Override // androidx.core.view.U080F.AAnYcst
            public final void eszJ2B0a(Context context2, int[] iArr, MotionEvent motionEvent, int i10) {
                U080F.eLbhX59K(context2, iArr, motionEvent, i10);
            }
        }, new MY3jR() { // from class: androidx.core.view.SFMiYa
            @Override // androidx.core.view.U080F.MY3jR
            public final float eszJ2B0a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
                return U080F.osx7Pl0E(velocityTracker, motionEvent, i10);
            }
        });
    }

    public static void eLbhX59K(Context context, int[] iArr, MotionEvent motionEvent, int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = Q5YIo.rjljd6i(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
        iArr[1] = Q5YIo.oZ7qYn(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
    }

    public static float osx7Pl0E(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
        VX4rr.eszJ2B0a(velocityTracker, motionEvent);
        VX4rr.aXYSYCVY(velocityTracker, 1000);
        return VX4rr.zDWsfFRp(velocityTracker, i10);
    }

    public void dUI84(MotionEvent motionEvent, int i10) {
        boolean zZDWsfFRp = zDWsfFRp(motionEvent, i10);
        if (this.zPJpxWz[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.ivfTYNl;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.ivfTYNl = null;
                return;
            }
            return;
        }
        float fIvfTYNl = ivfTYNl(motionEvent, i10) * this.aXYSYCVY.eszJ2B0a();
        float fSignum = Math.signum(fIvfTYNl);
        if (zZDWsfFRp || (fSignum != Math.signum(this.osx7Pl0E) && fSignum != 0.0f)) {
            this.aXYSYCVY.eLbhX59K();
        }
        float fAbs = Math.abs(fIvfTYNl);
        int[] iArr = this.zPJpxWz;
        if (fAbs < iArr[0]) {
            return;
        }
        int i11 = iArr[1];
        float fMax = Math.max(-i11, Math.min(fIvfTYNl, i11));
        this.osx7Pl0E = this.aXYSYCVY.aXYSYCVY(fMax) ? fMax : 0.0f;
    }

    public final float ivfTYNl(MotionEvent motionEvent, int i10) {
        if (this.ivfTYNl == null) {
            this.ivfTYNl = VelocityTracker.obtain();
        }
        return this.zDWsfFRp.eszJ2B0a(this.ivfTYNl, motionEvent, i10);
    }

    public final boolean zDWsfFRp(MotionEvent motionEvent, int i10) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.oZ7qYn == source && this.rjljd6i == deviceId && this.dUI84 == i10) {
            return false;
        }
        this.eLbhX59K.eszJ2B0a(this.eszJ2B0a, this.zPJpxWz, motionEvent, i10);
        this.oZ7qYn = source;
        this.rjljd6i = deviceId;
        this.dUI84 = i10;
        return true;
    }

    public U080F(Context context, VI3TfJlk vI3TfJlk, AAnYcst aAnYcst, MY3jR mY3jR) {
        this.dUI84 = -1;
        this.oZ7qYn = -1;
        this.rjljd6i = -1;
        this.zPJpxWz = new int[]{IntCompanionObject.MAX_VALUE, 0};
        this.eszJ2B0a = context;
        this.aXYSYCVY = vI3TfJlk;
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = mY3jR;
    }
}
