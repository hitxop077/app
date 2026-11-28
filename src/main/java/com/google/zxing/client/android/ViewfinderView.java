package com.google.zxing.client.android;

import S0.Gyx10a;
import U0.N1vNRFSd;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.google.zxing.NUIvmoc;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ViewfinderView extends View {
    public static final int[] ca3iT = {0, 64, 128, 192, 255, 192, 128, 64};
    public List dNE3s;
    public final int fdmP9GD;
    public Bitmap gmzPK;
    public List i2VlO;
    public N1vNRFSd njNibPNp;
    public int pz7TsV;
    public final Paint vo5p9AUA;
    public final int vskcqLTQ;
    public final int xINpNt2d;
    public final int zYD7SXW6;
    public boolean zigsCJW;

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.vo5p9AUA = new Paint(1);
        Resources resources = getResources();
        this.zYD7SXW6 = resources.getColor(Gyx10a.viewfinder_mask);
        this.xINpNt2d = resources.getColor(Gyx10a.result_view);
        this.fdmP9GD = resources.getColor(Gyx10a.viewfinder_laser);
        this.vskcqLTQ = resources.getColor(Gyx10a.possible_result_points);
        this.pz7TsV = 0;
        this.dNE3s = new ArrayList(5);
        this.i2VlO = null;
    }

    public void aXYSYCVY() {
        Bitmap bitmap = this.gmzPK;
        this.gmzPK = null;
        if (bitmap != null) {
            bitmap.recycle();
        }
        invalidate();
    }

    public void eszJ2B0a(NUIvmoc nUIvmoc) {
        List list = this.dNE3s;
        synchronized (list) {
            try {
                list.add(nUIvmoc);
                int size = list.size();
                if (size > 20) {
                    list.subList(0, size - 10).clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        N1vNRFSd n1vNRFSd = this.njNibPNp;
        if (n1vNRFSd == null) {
            return;
        }
        Rect rectDUI84 = this.zigsCJW ? n1vNRFSd.dUI84() : n1vNRFSd.ivfTYNl();
        Rect rectOsx7Pl0E = this.njNibPNp.osx7Pl0E();
        if (rectDUI84 == null || rectOsx7Pl0E == null) {
            return;
        }
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        this.vo5p9AUA.setColor(this.gmzPK != null ? this.xINpNt2d : this.zYD7SXW6);
        float f10 = width;
        canvas.drawRect(0.0f, 0.0f, f10, rectDUI84.top, this.vo5p9AUA);
        canvas.drawRect(0.0f, rectDUI84.top, rectDUI84.left, rectDUI84.bottom + 1, this.vo5p9AUA);
        canvas.drawRect(rectDUI84.right + 1, rectDUI84.top, f10, rectDUI84.bottom + 1, this.vo5p9AUA);
        canvas.drawRect(0.0f, rectDUI84.bottom + 1, f10, height, this.vo5p9AUA);
        NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) getResources().getDrawable(S0.NUIvmoc.frame);
        ninePatchDrawable.setBounds(rectDUI84.left, rectDUI84.top, rectDUI84.right, rectDUI84.bottom);
        ninePatchDrawable.draw(canvas);
        if (this.gmzPK != null) {
            this.vo5p9AUA.setAlpha(Constants.ACTION_NB_PREVIOUS_BTN_CLICKED);
            canvas.drawBitmap(this.gmzPK, (Rect) null, rectDUI84, this.vo5p9AUA);
            return;
        }
        this.vo5p9AUA.setColor(this.fdmP9GD);
        Paint paint = this.vo5p9AUA;
        int[] iArr = ca3iT;
        paint.setAlpha(iArr[this.pz7TsV]);
        this.pz7TsV = (this.pz7TsV + 1) % iArr.length;
        float fWidth = rectDUI84.width() / rectOsx7Pl0E.width();
        float fHeight = rectDUI84.height() / rectOsx7Pl0E.height();
        List<NUIvmoc> list = this.dNE3s;
        List<NUIvmoc> list2 = this.i2VlO;
        int i10 = rectDUI84.left;
        int i11 = rectDUI84.top;
        if (list.isEmpty()) {
            this.i2VlO = null;
        } else {
            this.dNE3s = new ArrayList(5);
            this.i2VlO = list;
            this.vo5p9AUA.setAlpha(Constants.ACTION_NB_PREVIOUS_BTN_CLICKED);
            this.vo5p9AUA.setColor(this.vskcqLTQ);
            synchronized (list) {
                try {
                    for (NUIvmoc nUIvmoc : list) {
                        canvas.drawCircle(((int) (nUIvmoc.eLbhX59K() * fWidth)) + i10, ((int) (nUIvmoc.zDWsfFRp() * fHeight)) + i11, 6.0f, this.vo5p9AUA);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (list2 != null) {
            this.vo5p9AUA.setAlpha(80);
            this.vo5p9AUA.setColor(this.vskcqLTQ);
            synchronized (list2) {
                try {
                    for (NUIvmoc nUIvmoc2 : list2) {
                        canvas.drawCircle(((int) (nUIvmoc2.eLbhX59K() * fWidth)) + i10, ((int) (nUIvmoc2.zDWsfFRp() * fHeight)) + i11, 3.0f, this.vo5p9AUA);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        postInvalidateDelayed(80L, rectDUI84.left - 6, rectDUI84.top - 6, rectDUI84.right + 6, rectDUI84.bottom + 6);
    }

    public void setCameraManager(N1vNRFSd n1vNRFSd) {
        this.njNibPNp = n1vNRFSd;
    }

    public void setScanOnly(boolean z10) {
        this.zigsCJW = z10;
    }
}
