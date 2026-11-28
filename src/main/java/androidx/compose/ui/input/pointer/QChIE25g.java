package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class QChIE25g {
    public static final void aXYSYCVY(U080F u080f, long j10, Function1 function1) {
        zDWsfFRp(u080f, j10, function1, true);
    }

    public static final void eLbhX59K(U080F u080f, long j10, Function1 function1) {
        zDWsfFRp(u080f, j10, function1, false);
    }

    public static final void eszJ2B0a(long j10, Function1 function1) {
        MotionEvent motionEventObtain = MotionEvent.obtain(j10, j10, 3, 0.0f, 0.0f, 0);
        motionEventObtain.setSource(0);
        function1.invoke(motionEventObtain);
        motionEventObtain.recycle();
    }

    public static final void zDWsfFRp(U080F u080f, long j10, Function1 function1, boolean z10) {
        MotionEvent motionEventIvfTYNl = u080f.ivfTYNl();
        if (motionEventIvfTYNl == null) {
            throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
        }
        int action = motionEventIvfTYNl.getAction();
        if (z10) {
            motionEventIvfTYNl.setAction(3);
        }
        motionEventIvfTYNl.offsetLocation(-fu36n3.W7Cnq5.uTIfLNK0(j10), -fu36n3.W7Cnq5.uYRSwDm(j10));
        function1.invoke(motionEventIvfTYNl);
        motionEventIvfTYNl.offsetLocation(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10));
        motionEventIvfTYNl.setAction(action);
    }
}
