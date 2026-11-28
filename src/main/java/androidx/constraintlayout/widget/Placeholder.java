package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Placeholder extends View {
    public int gmzPK;
    public int njNibPNp;
    public View vo5p9AUA;

    public Placeholder(Context context) {
        super(context);
        this.njNibPNp = -1;
        this.vo5p9AUA = null;
        this.gmzPK = 4;
        eszJ2B0a(null);
    }

    public void aXYSYCVY(ConstraintLayout constraintLayout) {
        if (this.vo5p9AUA == null) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.vo5p9AUA.getLayoutParams();
        layoutParams2.k1RnCK1W.yRR2N(0);
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcstWtGiK9b = layoutParams.k1RnCK1W.wtGiK9b();
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
        if (aAnYcstWtGiK9b != aAnYcst) {
            layoutParams.k1RnCK1W.tF6en9aP(layoutParams2.k1RnCK1W.akPTh9t());
        }
        if (layoutParams.k1RnCK1W.jNLC3lHE() != aAnYcst) {
            layoutParams.k1RnCK1W.tV9jQB5(layoutParams2.k1RnCK1W.mK94T());
        }
        layoutParams2.k1RnCK1W.yRR2N(8);
    }

    public void eLbhX59K(ConstraintLayout constraintLayout) {
        if (this.njNibPNp == -1 && !isInEditMode()) {
            setVisibility(this.gmzPK);
        }
        View viewFindViewById = constraintLayout.findViewById(this.njNibPNp);
        this.vo5p9AUA = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.LayoutParams) viewFindViewById.getLayoutParams()).supclA = true;
            this.vo5p9AUA.setVisibility(0);
            setVisibility(0);
        }
    }

    public final void eszJ2B0a(AttributeSet attributeSet) {
        super.setVisibility(this.gmzPK);
        this.njNibPNp = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, XbU7b.ConstraintLayout_placeholder);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.ConstraintLayout_placeholder_content) {
                    this.njNibPNp = typedArrayObtainStyledAttributes.getResourceId(index, this.njNibPNp);
                } else if (index == XbU7b.ConstraintLayout_placeholder_placeholder_emptyVisibility) {
                    this.gmzPK = typedArrayObtainStyledAttributes.getInt(index, this.gmzPK);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public View getContent() {
        return this.vo5p9AUA;
    }

    public int getEmptyVisibility() {
        return this.gmzPK;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i10) {
        View viewFindViewById;
        if (this.njNibPNp == i10) {
            return;
        }
        View view = this.vo5p9AUA;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.LayoutParams) this.vo5p9AUA.getLayoutParams()).supclA = false;
            this.vo5p9AUA = null;
        }
        this.njNibPNp = i10;
        if (i10 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i10)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i10) {
        this.gmzPK = i10;
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = -1;
        this.vo5p9AUA = null;
        this.gmzPK = 4;
        eszJ2B0a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = -1;
        this.vo5p9AUA = null;
        this.gmzPK = 4;
        eszJ2B0a(attributeSet);
    }
}
