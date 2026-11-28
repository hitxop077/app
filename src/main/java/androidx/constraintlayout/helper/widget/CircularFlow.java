package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.XbU7b;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class CircularFlow extends VirtualLayout {
    public static float aunfN;
    public static int gzG2nSGx;
    public int bBHqyf;
    public int[] cOkM2;
    public ConstraintLayout ca3iT;
    public Float kEFka3;
    public String lw3QOa;
    public Integer nhkrxQ;
    public String qLTwSRg;
    public int sRtu3PUY;
    public float[] xnFvJEz;
    public int ytgMq;

    public CircularFlow(Context context) {
        super(context);
    }

    private void setAngles(String str) {
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.ytgMq = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                c1pvtY(str.substring(i10).trim());
                return;
            } else {
                c1pvtY(str.substring(i10, iIndexOf).trim());
                i10 = iIndexOf + 1;
            }
        }
    }

    private void setRadius(String str) {
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.sRtu3PUY = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                eImdmIyv(str.substring(i10).trim());
                return;
            } else {
                eImdmIyv(str.substring(i10, iIndexOf).trim());
                i10 = iIndexOf + 1;
            }
        }
    }

    public final void c1pvtY(String str) {
        float[] fArr;
        if (str == null || str.length() == 0 || this.gmzPK == null || (fArr = this.xnFvJEz) == null) {
            return;
        }
        if (this.ytgMq + 1 > fArr.length) {
            this.xnFvJEz = Arrays.copyOf(fArr, fArr.length + 1);
        }
        this.xnFvJEz[this.ytgMq] = Integer.parseInt(str);
        this.ytgMq++;
    }

    public final void eImdmIyv(String str) {
        int[] iArr;
        if (str == null || str.length() == 0 || this.gmzPK == null || (iArr = this.cOkM2) == null) {
            return;
        }
        if (this.sRtu3PUY + 1 > iArr.length) {
            this.cOkM2 = Arrays.copyOf(iArr, iArr.length + 1);
        }
        this.cOkM2[this.sRtu3PUY] = (int) (Integer.parseInt(str) * this.gmzPK.getResources().getDisplayMetrics().density);
        this.sRtu3PUY++;
    }

    public float[] getAngles() {
        return Arrays.copyOf(this.xnFvJEz, this.ytgMq);
    }

    public int[] getRadius() {
        return Arrays.copyOf(this.cOkM2, this.sRtu3PUY);
    }

    public final void mK94T() {
        this.ca3iT = (ConstraintLayout) getParent();
        for (int i10 = 0; i10 < this.vo5p9AUA; i10++) {
            View viewById = this.ca3iT.getViewById(this.njNibPNp[i10]);
            if (viewById != null) {
                int i11 = gzG2nSGx;
                float f10 = aunfN;
                int[] iArr = this.cOkM2;
                if (iArr == null || i10 >= iArr.length) {
                    Integer num = this.nhkrxQ;
                    if (num == null || num.intValue() == -1) {
                    } else {
                        this.sRtu3PUY++;
                        if (this.cOkM2 == null) {
                            this.cOkM2 = new int[1];
                        }
                        int[] radius = getRadius();
                        this.cOkM2 = radius;
                        radius[this.sRtu3PUY - 1] = i11;
                    }
                } else {
                    i11 = iArr[i10];
                }
                float[] fArr = this.xnFvJEz;
                if (fArr == null || i10 >= fArr.length) {
                    Float f11 = this.kEFka3;
                    if (f11 == null || f11.floatValue() == -1.0f) {
                    } else {
                        this.ytgMq++;
                        if (this.xnFvJEz == null) {
                            this.xnFvJEz = new float[1];
                        }
                        float[] angles = getAngles();
                        this.xnFvJEz = angles;
                        angles[this.ytgMq - 1] = f10;
                    }
                } else {
                    f10 = fArr[i10];
                }
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewById.getLayoutParams();
                layoutParams.jAM6dcNA = f10;
                layoutParams.mTWLV = this.bBHqyf;
                layoutParams.rJCQt16 = i11;
                viewById.setLayoutParams(layoutParams);
            }
        }
        dUI84();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.lw3QOa;
        if (str != null) {
            this.xnFvJEz = new float[1];
            setAngles(str);
        }
        String str2 = this.qLTwSRg;
        if (str2 != null) {
            this.cOkM2 = new int[1];
            setRadius(str2);
        }
        Float f10 = this.kEFka3;
        if (f10 != null) {
            setDefaultAngle(f10.floatValue());
        }
        Integer num = this.nhkrxQ;
        if (num != null) {
            setDefaultRadius(num.intValue());
        }
        mK94T();
    }

    public void setDefaultAngle(float f10) {
        aunfN = f10;
    }

    public void setDefaultRadius(int i10) {
        gzG2nSGx = i10;
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public void uYRSwDm(AttributeSet attributeSet) {
        super.uYRSwDm(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, XbU7b.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.ConstraintLayout_Layout_circularflow_viewCenter) {
                    this.bBHqyf = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == XbU7b.ConstraintLayout_Layout_circularflow_angles) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.lw3QOa = string;
                    setAngles(string);
                } else if (index == XbU7b.ConstraintLayout_Layout_circularflow_radiusInDP) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.qLTwSRg = string2;
                    setRadius(string2);
                } else if (index == XbU7b.ConstraintLayout_Layout_circularflow_defaultAngle) {
                    Float fValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, aunfN));
                    this.kEFka3 = fValueOf;
                    setDefaultAngle(fValueOf.floatValue());
                } else if (index == XbU7b.ConstraintLayout_Layout_circularflow_defaultRadius) {
                    Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, gzG2nSGx));
                    this.nhkrxQ = numValueOf;
                    setDefaultRadius(numValueOf.intValue());
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public CircularFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CircularFlow(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
