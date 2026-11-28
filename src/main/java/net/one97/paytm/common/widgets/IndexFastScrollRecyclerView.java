package net.one97.paytm.common.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class IndexFastScrollRecyclerView extends RecyclerView {
    public String ca3iT;
    public float dNE3s;
    public float fdmP9GD;
    public boolean gmzPK;
    public String i2VlO;
    public Lx1jI njNibPNp;
    public int pz7TsV;
    public GestureDetector vo5p9AUA;
    public int vskcqLTQ;
    public float xINpNt2d;
    public int zYD7SXW6;
    public String zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends GestureDetector.SimpleOnGestureListener {
        public MY3jR() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            return super.onFling(motionEvent, motionEvent2, f10, f11);
        }
    }

    public IndexFastScrollRecyclerView(Context context) {
        super(context);
        this.njNibPNp = null;
        this.vo5p9AUA = null;
        this.gmzPK = true;
        this.zYD7SXW6 = 12;
        this.xINpNt2d = 20.0f;
        this.fdmP9GD = 5.0f;
        this.vskcqLTQ = 5;
        this.pz7TsV = 5;
        this.dNE3s = 0.6f;
        this.i2VlO = "#000000";
        this.zigsCJW = "#FFFFFF";
        this.ca3iT = "#000000";
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Lx1jI lx1jI = this.njNibPNp;
        if (lx1jI != null) {
            lx1jI.draw(canvas);
        }
    }

    public final void init(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        this.njNibPNp = new Lx1jI(context, this);
        if (attributeSet == null || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Jg4Z0Io9.IndexFastScrollRecyclerView, 0, 0)) == null) {
            return;
        }
        try {
            this.zYD7SXW6 = typedArrayObtainStyledAttributes.getInt(Jg4Z0Io9.IndexFastScrollRecyclerView_setIndexTextSize, this.zYD7SXW6);
            this.xINpNt2d = typedArrayObtainStyledAttributes.getFloat(Jg4Z0Io9.IndexFastScrollRecyclerView_setIndexbarWidth, this.xINpNt2d);
            this.fdmP9GD = typedArrayObtainStyledAttributes.getFloat(Jg4Z0Io9.IndexFastScrollRecyclerView_setIndexbarMargin, this.fdmP9GD);
            this.vskcqLTQ = typedArrayObtainStyledAttributes.getInt(Jg4Z0Io9.IndexFastScrollRecyclerView_setPreviewPadding, this.vskcqLTQ);
            this.pz7TsV = typedArrayObtainStyledAttributes.getInt(Jg4Z0Io9.IndexFastScrollRecyclerView_setIndexBarCornerRadius, this.pz7TsV);
            this.dNE3s = typedArrayObtainStyledAttributes.getFloat(Jg4Z0Io9.IndexFastScrollRecyclerView_setIndexBarTransparentValue, this.dNE3s);
            int i10 = Jg4Z0Io9.IndexFastScrollRecyclerView_setIndexBarColor;
            if (typedArrayObtainStyledAttributes.getString(i10) != null) {
                this.i2VlO = typedArrayObtainStyledAttributes.getString(i10);
            }
            int i11 = Jg4Z0Io9.IndexFastScrollRecyclerView_setIndexBarTextColor;
            if (typedArrayObtainStyledAttributes.getString(i11) != null) {
                this.zigsCJW = typedArrayObtainStyledAttributes.getString(i11);
            }
            int i12 = Jg4Z0Io9.IndexFastScrollRecyclerView_setIndexBarHighlightTextColor;
            if (typedArrayObtainStyledAttributes.getString(i12) != null) {
                this.ca3iT = typedArrayObtainStyledAttributes.getString(i12);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Lx1jI lx1jI;
        if (this.gmzPK && (lx1jI = this.njNibPNp) != null && lx1jI.contains(motionEvent.getX(), motionEvent.getY())) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        Lx1jI lx1jI = this.njNibPNp;
        if (lx1jI != null) {
            lx1jI.onSizeChanged(i10, i11, i12, i13);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.gmzPK) {
            Lx1jI lx1jI = this.njNibPNp;
            if (lx1jI != null && lx1jI.onTouchEvent(motionEvent)) {
                return true;
            }
            if (this.vo5p9AUA == null) {
                this.vo5p9AUA = new GestureDetector(getContext(), new MY3jR());
            }
            this.vo5p9AUA.onTouchEvent(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.GU39Hcg gU39Hcg) {
        super.setAdapter(gU39Hcg);
        Lx1jI lx1jI = this.njNibPNp;
        if (lx1jI != null) {
            lx1jI.setAdapter(gU39Hcg);
        }
    }

    public void setIndexBarColor(String str) {
        this.njNibPNp.setIndexBarColor(str);
    }

    public void setIndexBarCornerRadius(int i10) {
        this.njNibPNp.setIndexBarCornerRadius(i10);
    }

    public void setIndexBarHighLateTextVisibility(boolean z10) {
        this.njNibPNp.setIndexBarHighLateTextVisibility(z10);
    }

    public void setIndexBarTextColor(String str) {
        this.njNibPNp.setIndexBarTextColor(str);
    }

    public void setIndexBarTransparentValue(float f10) {
        this.njNibPNp.setIndexBarTransparentValue(f10);
    }

    public void setIndexBarVisibility(boolean z10) {
        this.njNibPNp.setIndexBarVisibility(z10);
        this.gmzPK = z10;
    }

    public void setIndexTextSize(int i10) {
        this.njNibPNp.setIndexTextSize(i10);
    }

    public void setIndexbarHighLateTextColor(String str) {
        this.njNibPNp.setIndexBarHighLateTextColor(str);
    }

    public void setIndexbarMargin(float f10) {
        this.njNibPNp.setIndexbarMargin(f10);
    }

    public void setIndexbarWidth(float f10) {
        this.njNibPNp.setIndexbarWidth(f10);
    }

    public void setPreviewPadding(int i10) {
        this.njNibPNp.setPreviewPadding(i10);
    }

    public void setPreviewVisibility(boolean z10) {
        this.njNibPNp.setPreviewVisibility(z10);
    }

    public void setTypeface(Typeface typeface) {
        this.njNibPNp.setTypeface(typeface);
    }

    public IndexFastScrollRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = null;
        this.vo5p9AUA = null;
        this.gmzPK = true;
        this.zYD7SXW6 = 12;
        this.xINpNt2d = 20.0f;
        this.fdmP9GD = 5.0f;
        this.vskcqLTQ = 5;
        this.pz7TsV = 5;
        this.dNE3s = 0.6f;
        this.i2VlO = "#000000";
        this.zigsCJW = "#FFFFFF";
        this.ca3iT = "#000000";
        init(context, attributeSet);
    }

    public IndexFastScrollRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = null;
        this.vo5p9AUA = null;
        this.gmzPK = true;
        this.zYD7SXW6 = 12;
        this.xINpNt2d = 20.0f;
        this.fdmP9GD = 5.0f;
        this.vskcqLTQ = 5;
        this.pz7TsV = 5;
        this.dNE3s = 0.6f;
        this.i2VlO = "#000000";
        this.zigsCJW = "#FFFFFF";
        this.ca3iT = "#000000";
        init(context, attributeSet);
    }
}
