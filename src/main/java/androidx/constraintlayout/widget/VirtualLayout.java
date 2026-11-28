package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import nxhfvpq.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VirtualLayout extends ConstraintHelper {
    public boolean i2VlO;
    public boolean zigsCJW;

    public VirtualLayout(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.i2VlO || this.zigsCJW) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i10 = 0; i10 < this.vo5p9AUA; i10++) {
                    View viewById = constraintLayout.getViewById(this.njNibPNp[i10]);
                    if (viewById != null) {
                        if (this.i2VlO) {
                            viewById.setVisibility(visibility);
                        }
                        if (this.zigsCJW && elevation > 0.0f) {
                            viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void rjljd6i(ConstraintLayout constraintLayout) {
        oZ7qYn(constraintLayout);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        dUI84();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        dUI84();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void uYRSwDm(AttributeSet attributeSet) {
        super.uYRSwDm(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, XbU7b.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.ConstraintLayout_Layout_android_visibility) {
                    this.i2VlO = true;
                } else if (index == XbU7b.ConstraintLayout_Layout_android_elevation) {
                    this.zigsCJW = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public VirtualLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VirtualLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public void sMxPLer(VVpVRy vVpVRy, int i10, int i11) {
    }
}
