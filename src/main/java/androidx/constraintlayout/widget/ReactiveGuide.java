package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ReactiveGuide extends View implements W7Cnq5.MY3jR {
    public int gmzPK;
    public int njNibPNp;
    public boolean vo5p9AUA;
    public boolean zYD7SXW6;

    public ReactiveGuide(Context context) {
        super(context);
        this.njNibPNp = -1;
        this.vo5p9AUA = false;
        this.gmzPK = 0;
        this.zYD7SXW6 = true;
        super.setVisibility(8);
        eszJ2B0a(null);
    }

    public final void eszJ2B0a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, XbU7b.ConstraintLayout_ReactiveGuide);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.ConstraintLayout_ReactiveGuide_reactiveGuide_valueId) {
                    this.njNibPNp = typedArrayObtainStyledAttributes.getResourceId(index, this.njNibPNp);
                } else if (index == XbU7b.ConstraintLayout_ReactiveGuide_reactiveGuide_animateChange) {
                    this.vo5p9AUA = typedArrayObtainStyledAttributes.getBoolean(index, this.vo5p9AUA);
                } else if (index == XbU7b.ConstraintLayout_ReactiveGuide_reactiveGuide_applyToConstraintSet) {
                    this.gmzPK = typedArrayObtainStyledAttributes.getResourceId(index, this.gmzPK);
                } else if (index == XbU7b.ConstraintLayout_ReactiveGuide_reactiveGuide_applyToAllConstraintSets) {
                    this.zYD7SXW6 = typedArrayObtainStyledAttributes.getBoolean(index, this.zYD7SXW6);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.njNibPNp != -1) {
            ConstraintLayout.getSharedValues().eszJ2B0a(this.njNibPNp, this);
        }
    }

    public int getApplyToConstraintSetId() {
        return this.gmzPK;
    }

    public int getAttributeId() {
        return this.njNibPNp;
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    public void setAnimateChange(boolean z10) {
        this.vo5p9AUA = z10;
    }

    public void setApplyToConstraintSetId(int i10) {
        this.gmzPK = i10;
    }

    public void setAttributeId(int i10) {
        W7Cnq5 sharedValues = ConstraintLayout.getSharedValues();
        int i11 = this.njNibPNp;
        if (i11 != -1) {
            sharedValues.aXYSYCVY(i11, this);
        }
        this.njNibPNp = i10;
        if (i10 != -1) {
            sharedValues.eszJ2B0a(i10, this);
        }
    }

    public void setGuidelineBegin(int i10) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.eszJ2B0a = i10;
        setLayoutParams(layoutParams);
    }

    public void setGuidelineEnd(int i10) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.aXYSYCVY = i10;
        setLayoutParams(layoutParams);
    }

    public void setGuidelinePercent(float f10) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.eLbhX59K = f10;
        setLayoutParams(layoutParams);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = -1;
        this.vo5p9AUA = false;
        this.gmzPK = 0;
        this.zYD7SXW6 = true;
        super.setVisibility(8);
        eszJ2B0a(attributeSet);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = -1;
        this.vo5p9AUA = false;
        this.gmzPK = 0;
        this.zYD7SXW6 = true;
        super.setVisibility(8);
        eszJ2B0a(attributeSet);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
    }
}
