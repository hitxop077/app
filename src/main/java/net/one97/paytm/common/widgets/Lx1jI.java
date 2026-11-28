package net.one97.paytm.common.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.SectionIndexer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class Lx1jI extends RecyclerView.JQAVH {
    public float aXYSYCVY;
    public String c1pvtY;
    public int dUI84;
    public String eImdmIyv;
    public float eLbhX59K;
    public float eszJ2B0a;
    public float ivfTYNl;
    public int mK94T;
    public float mTWLV;
    public int osx7Pl0E;
    public int rJCQt16;
    public int rtsRj;
    public String sMxPLer;
    public RectF uTIfLNK0;
    public int uYRSwDm;
    public float yxejkub;
    public float zDWsfFRp;
    public RecyclerView zPJpxWz;
    public int oZ7qYn = -1;
    public boolean rjljd6i = false;
    public SectionIndexer qLLw0g = null;
    public String[] q1ORKN = null;
    public boolean jAM6dcNA = true;
    public Typeface oyaOvpOs = null;
    public Boolean n84TFkA9 = Boolean.TRUE;
    public Boolean bsO5Vo = Boolean.FALSE;
    public int eTQUrp = -1;
    public Handler nyeBEo = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Handler {
        public MY3jR() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                Lx1jI.this.zPJpxWz.invalidate();
            }
        }
    }

    public Lx1jI(Context context, IndexFastScrollRecyclerView indexFastScrollRecyclerView) {
        this.zPJpxWz = null;
        this.uYRSwDm = indexFastScrollRecyclerView.zYD7SXW6;
        this.yxejkub = indexFastScrollRecyclerView.xINpNt2d;
        this.mTWLV = indexFastScrollRecyclerView.fdmP9GD;
        this.rJCQt16 = indexFastScrollRecyclerView.vskcqLTQ;
        this.rtsRj = indexFastScrollRecyclerView.pz7TsV;
        this.sMxPLer = indexFastScrollRecyclerView.i2VlO;
        this.c1pvtY = indexFastScrollRecyclerView.zigsCJW;
        this.eImdmIyv = indexFastScrollRecyclerView.ca3iT;
        this.mK94T = convertTransparentValueToBackgroundAlpha(indexFastScrollRecyclerView.dNE3s);
        this.zDWsfFRp = context.getResources().getDisplayMetrics().density;
        this.ivfTYNl = context.getResources().getDisplayMetrics().scaledDensity;
        this.zPJpxWz = indexFastScrollRecyclerView;
        setAdapter(indexFastScrollRecyclerView.getAdapter());
        float f10 = this.yxejkub;
        float f11 = this.zDWsfFRp;
        this.eszJ2B0a = f10 * f11;
        this.aXYSYCVY = this.mTWLV * f11;
        this.eLbhX59K = this.rJCQt16 * f11;
    }

    public boolean contains(float f10, float f11) {
        RectF rectF = this.uTIfLNK0;
        if (f10 < rectF.left) {
            return false;
        }
        float f12 = rectF.top;
        return f11 >= f12 && f11 <= f12 + rectF.height();
    }

    public final int convertTransparentValueToBackgroundAlpha(float f10) {
        return (int) (f10 * 255.0f);
    }

    public void draw(Canvas canvas) {
        int i10;
        if (this.n84TFkA9.booleanValue()) {
            Paint paint = new Paint();
            paint.setColor(Color.parseColor(this.sMxPLer));
            paint.setAlpha(this.mK94T);
            paint.setAntiAlias(true);
            RectF rectF = this.uTIfLNK0;
            int i11 = this.rtsRj;
            float f10 = this.zDWsfFRp;
            canvas.drawRoundRect(rectF, i11 * f10, i11 * f10, paint);
            String[] strArr = this.q1ORKN;
            if (strArr == null || strArr.length <= 0) {
                return;
            }
            if (this.jAM6dcNA && (i10 = this.oZ7qYn) >= 0 && strArr[i10] != "") {
                Paint paint2 = new Paint();
                paint2.setColor(p497q7.SFMiYa.QR_KEY_BLACK);
                paint2.setAlpha(96);
                paint2.setAntiAlias(true);
                paint2.setShadowLayer(3.0f, 0.0f, 0.0f, Color.argb(64, 0, 0, 0));
                Paint paint3 = new Paint();
                paint3.setColor(-1);
                paint3.setAntiAlias(true);
                paint3.setTextSize(this.ivfTYNl * 50.0f);
                paint3.setTypeface(this.oyaOvpOs);
                float fMeasureText = paint3.measureText(this.q1ORKN[this.oZ7qYn]);
                float fDescent = ((this.eLbhX59K * 2.0f) + paint3.descent()) - paint3.ascent();
                int i12 = this.osx7Pl0E;
                int i13 = this.dUI84;
                RectF rectF2 = new RectF((i12 - fDescent) / 2.0f, (i13 - fDescent) / 2.0f, ((i12 - fDescent) / 2.0f) + fDescent, ((i13 - fDescent) / 2.0f) + fDescent);
                float f11 = this.zDWsfFRp;
                canvas.drawRoundRect(rectF2, f11 * 5.0f, f11 * 5.0f, paint2);
                canvas.drawText(this.q1ORKN[this.oZ7qYn], (rectF2.left + ((fDescent - fMeasureText) / 2.0f)) - 1.0f, ((rectF2.top + this.eLbhX59K) - paint3.ascent()) + 1.0f, paint3);
                fade(300L);
            }
            Paint paint4 = new Paint();
            paint4.setColor(Color.parseColor(this.c1pvtY));
            paint4.setAntiAlias(true);
            paint4.setTextSize(this.uYRSwDm * this.ivfTYNl);
            paint4.setTypeface(this.oyaOvpOs);
            float fHeight = (this.uTIfLNK0.height() - (this.aXYSYCVY * 2.0f)) / 26.0f;
            float fDescent2 = (fHeight - (paint4.descent() - paint4.ascent())) / 2.0f;
            for (int i14 = 0; i14 < this.q1ORKN.length; i14++) {
                if (this.bsO5Vo.booleanValue()) {
                    int i15 = this.oZ7qYn;
                    if (i15 <= -1 || i14 != i15) {
                        paint4.setTypeface(this.oyaOvpOs);
                        paint4.setTextSize(this.uYRSwDm * this.ivfTYNl);
                        paint4.setColor(Color.parseColor(this.c1pvtY));
                    } else {
                        paint4.setTypeface(Typeface.create(this.oyaOvpOs, 1));
                        paint4.setTextSize((this.uYRSwDm + 3) * this.ivfTYNl);
                        paint4.setColor(Color.parseColor(this.eImdmIyv));
                    }
                    float fMeasureText2 = (this.eszJ2B0a - paint4.measureText(this.q1ORKN[i14])) / 2.0f;
                    String str = this.q1ORKN[i14];
                    RectF rectF3 = this.uTIfLNK0;
                    canvas.drawText(str, rectF3.left + fMeasureText2, (((rectF3.top + this.aXYSYCVY) + (i14 * fHeight)) + fDescent2) - paint4.ascent(), paint4);
                } else {
                    float fMeasureText3 = (this.eszJ2B0a - paint4.measureText(this.q1ORKN[i14])) / 2.0f;
                    String str2 = this.q1ORKN[i14];
                    RectF rectF4 = this.uTIfLNK0;
                    canvas.drawText(str2, rectF4.left + fMeasureText3, (((rectF4.top + this.aXYSYCVY) + (i14 * fHeight)) + fDescent2) - paint4.ascent(), paint4);
                }
            }
        }
    }

    public final void fade(long j10) {
        this.nyeBEo.removeMessages(0);
        this.nyeBEo.sendEmptyMessageAtTime(1, SystemClock.uptimeMillis() + j10);
    }

    public final int getSectionByPoint(float f10) {
        String[] strArr = this.q1ORKN;
        if (strArr == null || strArr.length == 0) {
            return 0;
        }
        RectF rectF = this.uTIfLNK0;
        float f11 = rectF.top;
        if (f10 < this.aXYSYCVY + f11) {
            return 0;
        }
        float fHeight = f11 + rectF.height();
        float f12 = this.aXYSYCVY;
        if (f10 >= fHeight - f12) {
            return this.q1ORKN.length - 1;
        }
        RectF rectF2 = this.uTIfLNK0;
        return (int) (((f10 - rectF2.top) - f12) / ((rectF2.height() - (this.aXYSYCVY * 2.0f)) / 26.0f));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
    public void onChanged() {
        super.onChanged();
        this.q1ORKN = (String[]) this.qLLw0g.getSections();
    }

    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        this.osx7Pl0E = i10;
        this.dUI84 = i11;
        float f10 = i10;
        float f11 = this.aXYSYCVY;
        this.uTIfLNK0 = new RectF((f10 - f11) - this.eszJ2B0a, 150.0f, f10 - f11, i11 - f11);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && this.rjljd6i) {
                    if (contains(motionEvent.getX(), motionEvent.getY())) {
                        int sectionByPoint = getSectionByPoint(motionEvent.getY());
                        this.oZ7qYn = sectionByPoint;
                        String[] strArr = this.q1ORKN;
                        if (strArr != null && sectionByPoint > strArr.length - 1) {
                            this.oZ7qYn = strArr.length - 1;
                        }
                        scrollToPosition();
                    }
                    return true;
                }
            } else if (this.rjljd6i) {
                this.rjljd6i = false;
                this.oZ7qYn = -1;
            }
        } else if (contains(motionEvent.getX(), motionEvent.getY())) {
            this.rjljd6i = true;
            int sectionByPoint2 = getSectionByPoint(motionEvent.getY());
            this.oZ7qYn = sectionByPoint2;
            String[] strArr2 = this.q1ORKN;
            if (strArr2 != null && sectionByPoint2 > strArr2.length - 1) {
                this.oZ7qYn = strArr2.length - 1;
            }
            scrollToPosition();
            return true;
        }
        return false;
    }

    public final void scrollToPosition() {
        try {
            int positionForSection = this.qLLw0g.getPositionForSection(this.oZ7qYn);
            RecyclerView.VI3TfJlk layoutManager = this.zPJpxWz.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(positionForSection, 0);
            } else {
                layoutManager.scrollToPosition(positionForSection);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdapter(RecyclerView.GU39Hcg gU39Hcg) {
        if (gU39Hcg instanceof SectionIndexer) {
            gU39Hcg.registerAdapterDataObserver(this);
            SectionIndexer sectionIndexer = (SectionIndexer) gU39Hcg;
            this.qLLw0g = sectionIndexer;
            this.q1ORKN = (String[]) sectionIndexer.getSections();
        }
    }

    public void setIndexBarColor(String str) {
        this.sMxPLer = str;
    }

    public void setIndexBarCornerRadius(int i10) {
        this.rtsRj = i10;
    }

    public void setIndexBarHighLateTextColor(String str) {
        this.eImdmIyv = str;
    }

    public void setIndexBarHighLateTextVisibility(boolean z10) {
        this.bsO5Vo = Boolean.valueOf(z10);
    }

    public void setIndexBarTextColor(String str) {
        this.c1pvtY = str;
    }

    public void setIndexBarTransparentValue(float f10) {
        this.mK94T = convertTransparentValueToBackgroundAlpha(f10);
    }

    public void setIndexBarVisibility(boolean z10) {
        this.n84TFkA9 = Boolean.valueOf(z10);
    }

    public void setIndexTextSize(int i10) {
        this.uYRSwDm = i10;
    }

    public void setIndexbarMargin(float f10) {
        this.aXYSYCVY = f10;
    }

    public void setIndexbarWidth(float f10) {
        this.eszJ2B0a = f10;
    }

    public void setPreviewPadding(int i10) {
        this.rJCQt16 = i10;
    }

    public void setPreviewVisibility(boolean z10) {
        this.jAM6dcNA = z10;
    }

    public void setTypeface(Typeface typeface) {
        this.oyaOvpOs = typeface;
    }
}
