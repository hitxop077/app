package net.one97.paytm.upi.common.util;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class SFMiYa implements View.OnTouchListener {
    public final GestureDetector gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends GestureDetector.SimpleOnGestureListener {
        public MY3jR() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e10) {
            Intrinsics.checkNotNullParameter(e10, "e");
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent e10, float f10, float f11) {
            Intrinsics.checkNotNullParameter(e10, "e2");
            if (motionEvent == null) {
                return false;
            }
            try {
                float y10 = e10.getY() - motionEvent.getY();
                float x10 = e10.getX() - motionEvent.getX();
                if (Math.abs(x10) > Math.abs(y10)) {
                    if (Math.abs(x10) > SFMiYa.this.njNibPNp && Math.abs(f10) > SFMiYa.this.vo5p9AUA) {
                        if (x10 > 0.0f) {
                            SFMiYa.this.ivfTYNl();
                            return false;
                        }
                        SFMiYa.this.zDWsfFRp();
                        return false;
                    }
                } else if (Math.abs(y10) > SFMiYa.this.njNibPNp && Math.abs(f11) > SFMiYa.this.vo5p9AUA) {
                    if (y10 > 0.0f) {
                        SFMiYa.this.eLbhX59K();
                        return false;
                    }
                    SFMiYa.this.osx7Pl0E();
                    return false;
                }
            } catch (Exception e11) {
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e11);
            }
            return false;
        }
    }

    public SFMiYa(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.gmzPK = new GestureDetector(context, new MY3jR());
        this.njNibPNp = p497q7.Lx1jI.mTWLV(180.0f, context);
        this.vo5p9AUA = p497q7.Lx1jI.mTWLV(1600.0f, context);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        return this.gmzPK.onTouchEvent(motionEvent);
    }

    public void eLbhX59K() {
    }

    public final void ivfTYNl() {
    }

    public final void osx7Pl0E() {
    }

    public final void zDWsfFRp() {
    }
}
