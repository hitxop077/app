package net.one97.paytm.nativesdk.instruments.netbanking.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class IndexFastScrollRecyclerView extends RecyclerView {
    private boolean mEnabled;
    private GestureDetector mGestureDetector;
    public int mIndexBarCornerRadius;
    public float mIndexBarTransparentValue;
    public String mIndexbarBackgroudColor;
    public String mIndexbarHighLateTextColor;
    public float mIndexbarMargin;
    public String mIndexbarTextColor;
    public float mIndexbarWidth;
    public int mPreviewPadding;
    private IndexFastScrollRecyclerSection mScroller;
    public int setIndexTextSize;

    public IndexFastScrollRecyclerView(Context context) {
        super(context);
        this.mScroller = null;
        this.mGestureDetector = null;
        this.mEnabled = true;
        this.setIndexTextSize = 12;
        this.mIndexbarWidth = 20.0f;
        this.mIndexbarMargin = 5.0f;
        this.mPreviewPadding = 5;
        this.mIndexBarCornerRadius = 5;
        this.mIndexBarTransparentValue = 0.6f;
        this.mIndexbarBackgroudColor = "?attr/textNeutralStrong";
        this.mIndexbarTextColor = "?attr/textUniversalLight";
        this.mIndexbarHighLateTextColor = "?attr/textNeutralStrong";
    }

    private void init(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        this.mScroller = new IndexFastScrollRecyclerSection(context, this);
        if (attributeSet == null || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IndexFastScrollRecyclerView, 0, 0)) == null) {
            return;
        }
        try {
            this.setIndexTextSize = typedArrayObtainStyledAttributes.getInt(R.styleable.IndexFastScrollRecyclerView_setIndexTextSize, this.setIndexTextSize);
            this.mIndexbarWidth = typedArrayObtainStyledAttributes.getFloat(R.styleable.IndexFastScrollRecyclerView_setIndexbarWidth, this.mIndexbarWidth);
            this.mIndexbarMargin = typedArrayObtainStyledAttributes.getFloat(R.styleable.IndexFastScrollRecyclerView_setIndexbarMargin, this.mIndexbarMargin);
            this.mPreviewPadding = typedArrayObtainStyledAttributes.getInt(R.styleable.IndexFastScrollRecyclerView_setPreviewPadding, this.mPreviewPadding);
            this.mIndexBarCornerRadius = typedArrayObtainStyledAttributes.getInt(R.styleable.IndexFastScrollRecyclerView_setIndexBarCornerRadius, this.mIndexBarCornerRadius);
            this.mIndexBarTransparentValue = typedArrayObtainStyledAttributes.getFloat(R.styleable.IndexFastScrollRecyclerView_setIndexBarTransparentValue, this.mIndexBarTransparentValue);
            int i10 = R.styleable.IndexFastScrollRecyclerView_setIndexBarColor;
            if (typedArrayObtainStyledAttributes.getString(i10) != null) {
                this.mIndexbarBackgroudColor = typedArrayObtainStyledAttributes.getString(i10);
            }
            int i11 = R.styleable.IndexFastScrollRecyclerView_setIndexBarTextColor;
            if (typedArrayObtainStyledAttributes.getString(i11) != null) {
                this.mIndexbarTextColor = typedArrayObtainStyledAttributes.getString(i11);
            }
            int i12 = R.styleable.IndexFastScrollRecyclerView_setIndexBarHighlightTextColor;
            if (typedArrayObtainStyledAttributes.getString(i12) != null) {
                this.mIndexbarHighLateTextColor = typedArrayObtainStyledAttributes.getString(i12);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        IndexFastScrollRecyclerSection indexFastScrollRecyclerSection = this.mScroller;
        if (indexFastScrollRecyclerSection != null) {
            indexFastScrollRecyclerSection.draw(canvas);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        IndexFastScrollRecyclerSection indexFastScrollRecyclerSection;
        if (this.mEnabled && (indexFastScrollRecyclerSection = this.mScroller) != null && indexFastScrollRecyclerSection.contains(motionEvent.getX(), motionEvent.getY())) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        IndexFastScrollRecyclerSection indexFastScrollRecyclerSection = this.mScroller;
        if (indexFastScrollRecyclerSection != null) {
            indexFastScrollRecyclerSection.onSizeChanged(i10, i11, i12, i13);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mEnabled) {
            IndexFastScrollRecyclerSection indexFastScrollRecyclerSection = this.mScroller;
            if (indexFastScrollRecyclerSection != null && indexFastScrollRecyclerSection.onTouchEvent(motionEvent)) {
                return true;
            }
            if (this.mGestureDetector == null) {
                this.mGestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.IndexFastScrollRecyclerView.1
                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                    public boolean onFling(MotionEvent motionEvent2, MotionEvent motionEvent3, float f10, float f11) {
                        return super.onFling(motionEvent2, motionEvent3, f10, f11);
                    }
                });
            }
            this.mGestureDetector.onTouchEvent(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.GU39Hcg gU39Hcg) {
        super.setAdapter(gU39Hcg);
        IndexFastScrollRecyclerSection indexFastScrollRecyclerSection = this.mScroller;
        if (indexFastScrollRecyclerSection != null) {
            indexFastScrollRecyclerSection.setAdapter(gU39Hcg);
        }
    }

    public void setCustomIndexbarHeight(float f10) {
        this.mScroller.setCustomIndexbarHeight(f10);
    }

    public void setIndexBarColor(String str) {
        this.mScroller.setIndexBarColor(str);
    }

    public void setIndexBarCornerRadius(int i10) {
        this.mScroller.setIndexBarCornerRadius(i10);
    }

    public void setIndexBarHighLateTextVisibility(boolean z10) {
        this.mScroller.setIndexBarHighLateTextVisibility(z10);
    }

    public void setIndexBarTextColor(String str) {
        this.mScroller.setIndexBarTextColor(str);
    }

    public void setIndexBarTransparentValue(float f10) {
        this.mScroller.setIndexBarTransparentValue(f10);
    }

    public void setIndexBarVisibility(boolean z10) {
        this.mScroller.setIndexBarVisibility(z10);
        this.mEnabled = z10;
    }

    public void setIndexTextSize(int i10) {
        this.mScroller.setIndexTextSize(i10);
    }

    public void setIndexbarHighLateTextColor(String str) {
        this.mScroller.setIndexBarHighLateTextColor(str);
    }

    public void setIndexbarMargin(float f10) {
        this.mScroller.setIndexbarMargin(f10);
    }

    public void setIndexbarTopMargin(float f10) {
        this.mScroller.setIndexbarTopMargin(f10);
    }

    public void setIndexbarWidth(float f10) {
        this.mScroller.setIndexbarWidth(f10);
    }

    public void setPreviewPadding(int i10) {
        this.mScroller.setPreviewPadding(i10);
    }

    public void setPreviewVisibility(boolean z10) {
        this.mScroller.setPreviewVisibility(z10);
    }

    public void setTypeface(Typeface typeface) {
        this.mScroller.setTypeface(typeface);
    }

    public IndexFastScrollRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mScroller = null;
        this.mGestureDetector = null;
        this.mEnabled = true;
        this.setIndexTextSize = 12;
        this.mIndexbarWidth = 20.0f;
        this.mIndexbarMargin = 5.0f;
        this.mPreviewPadding = 5;
        this.mIndexBarCornerRadius = 5;
        this.mIndexBarTransparentValue = 0.6f;
        this.mIndexbarBackgroudColor = "?attr/textNeutralStrong";
        this.mIndexbarTextColor = "?attr/textUniversalLight";
        this.mIndexbarHighLateTextColor = "?attr/textNeutralStrong";
        init(context, attributeSet);
    }

    public IndexFastScrollRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mScroller = null;
        this.mGestureDetector = null;
        this.mEnabled = true;
        this.setIndexTextSize = 12;
        this.mIndexbarWidth = 20.0f;
        this.mIndexbarMargin = 5.0f;
        this.mPreviewPadding = 5;
        this.mIndexBarCornerRadius = 5;
        this.mIndexBarTransparentValue = 0.6f;
        this.mIndexbarBackgroudColor = "?attr/textNeutralStrong";
        this.mIndexbarTextColor = "?attr/textUniversalLight";
        this.mIndexbarHighLateTextColor = "?attr/textNeutralStrong";
        init(context, attributeSet);
    }
}
