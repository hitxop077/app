package com.google.android.gms.cast.framework.internal.featurehighlight;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ zzh njNibPNp;

    public MY3jR(zzh zzhVar) {
        this.njNibPNp = zzhVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (this.njNibPNp.gmzPK.contains(Math.round(x10), Math.round(y10)) && this.njNibPNp.zYD7SXW6.zDWsfFRp(x10, y10)) {
            return true;
        }
        zzh.aXYSYCVY(this.njNibPNp);
        throw null;
    }
}
