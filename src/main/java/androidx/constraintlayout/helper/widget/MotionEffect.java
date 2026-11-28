package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.widget.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MotionEffect extends MotionHelper {
    public int cOkM2;
    public int kEFka3;
    public int lw3QOa;
    public int nhkrxQ;
    public boolean qLTwSRg;
    public int sRtu3PUY;
    public float xnFvJEz;
    public int ytgMq;

    public MotionEffect(Context context) {
        super(context);
        this.xnFvJEz = 0.1f;
        this.cOkM2 = 49;
        this.sRtu3PUY = 50;
        this.ytgMq = 0;
        this.lw3QOa = 0;
        this.qLTwSRg = true;
        this.kEFka3 = -1;
        this.nhkrxQ = -1;
    }

    private void jdF33N(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XbU7b.MotionEffect);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.MotionEffect_motionEffect_start) {
                    int i11 = typedArrayObtainStyledAttributes.getInt(index, this.cOkM2);
                    this.cOkM2 = i11;
                    this.cOkM2 = Math.max(Math.min(i11, 99), 0);
                } else if (index == XbU7b.MotionEffect_motionEffect_end) {
                    int i12 = typedArrayObtainStyledAttributes.getInt(index, this.sRtu3PUY);
                    this.sRtu3PUY = i12;
                    this.sRtu3PUY = Math.max(Math.min(i12, 99), 0);
                } else if (index == XbU7b.MotionEffect_motionEffect_translationX) {
                    this.ytgMq = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.ytgMq);
                } else if (index == XbU7b.MotionEffect_motionEffect_translationY) {
                    this.lw3QOa = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.lw3QOa);
                } else if (index == XbU7b.MotionEffect_motionEffect_alpha) {
                    this.xnFvJEz = typedArrayObtainStyledAttributes.getFloat(index, this.xnFvJEz);
                } else if (index == XbU7b.MotionEffect_motionEffect_move) {
                    this.nhkrxQ = typedArrayObtainStyledAttributes.getInt(index, this.nhkrxQ);
                } else if (index == XbU7b.MotionEffect_motionEffect_strict) {
                    this.qLTwSRg = typedArrayObtainStyledAttributes.getBoolean(index, this.qLTwSRg);
                } else if (index == XbU7b.MotionEffect_motionEffect_viewTransition) {
                    this.kEFka3 = typedArrayObtainStyledAttributes.getResourceId(index, this.kEFka3);
                }
            }
            int i13 = this.cOkM2;
            int i14 = this.sRtu3PUY;
            if (i13 == i14) {
                if (i13 > 0) {
                    this.cOkM2 = i13 - 1;
                } else {
                    this.sRtu3PUY = i14 + 1;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper
    public boolean sMxPLer() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0155  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:96:0x01dc  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0179, code lost:
    
        if (r14 == 0.0f) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x018f, code lost:
    
        if (r14 == 0.0f) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a0, code lost:
    
        if (r15 == 0.0f) goto L59;
     */
    @Override // androidx.constraintlayout.motion.widget.MotionHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void wtGiK9b(androidx.constraintlayout.motion.widget.MotionLayout r23, java.util.HashMap r24) {
        /*
            Method dump skipped, instruction units count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.MotionEffect.wtGiK9b(androidx.constraintlayout.motion.widget.MotionLayout, java.util.HashMap):void");
    }

    public MotionEffect(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.xnFvJEz = 0.1f;
        this.cOkM2 = 49;
        this.sRtu3PUY = 50;
        this.ytgMq = 0;
        this.lw3QOa = 0;
        this.qLTwSRg = true;
        this.kEFka3 = -1;
        this.nhkrxQ = -1;
        jdF33N(context, attributeSet);
    }

    public MotionEffect(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.xnFvJEz = 0.1f;
        this.cOkM2 = 49;
        this.sRtu3PUY = 50;
        this.ytgMq = 0;
        this.lw3QOa = 0;
        this.qLTwSRg = true;
        this.kEFka3 = -1;
        this.nhkrxQ = -1;
        jdF33N(context, attributeSet);
    }
}
