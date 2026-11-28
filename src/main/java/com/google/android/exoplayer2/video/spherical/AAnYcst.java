package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, com.google.android.exoplayer2.video.spherical.MY3jR.InterfaceC0844MY3jR {
    public final MY3jR gmzPK;
    public final GestureDetector xINpNt2d;
    public final float zYD7SXW6;
    public final PointF njNibPNp = new PointF();
    public final PointF vo5p9AUA = new PointF();
    public volatile float fdmP9GD = 3.1415927f;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(PointF pointF);

        boolean onSingleTapUp(MotionEvent motionEvent);
    }

    public AAnYcst(Context context, MY3jR mY3jR, float f10) {
        this.gmzPK = mY3jR;
        this.zYD7SXW6 = f10;
        this.xINpNt2d = new GestureDetector(context, this);
    }

    @Override // com.google.android.exoplayer2.video.spherical.MY3jR.InterfaceC0844MY3jR
    public void eszJ2B0a(float[] fArr, float f10) {
        this.fdmP9GD = -f10;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.njNibPNp.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x10 = (motionEvent2.getX() - this.njNibPNp.x) / this.zYD7SXW6;
        float y10 = motionEvent2.getY();
        PointF pointF = this.njNibPNp;
        float f12 = (y10 - pointF.y) / this.zYD7SXW6;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d10 = this.fdmP9GD;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        PointF pointF2 = this.vo5p9AUA;
        pointF2.x -= (fCos * x10) - (fSin * f12);
        float f13 = pointF2.y + (fSin * x10) + (fCos * f12);
        pointF2.y = f13;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f13));
        this.gmzPK.aXYSYCVY(this.vo5p9AUA);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.gmzPK.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.xINpNt2d.onTouchEvent(motionEvent);
    }
}
