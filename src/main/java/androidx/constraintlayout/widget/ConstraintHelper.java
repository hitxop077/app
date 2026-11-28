package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Arrays;
import java.util.HashMap;
import nxhfvpq.HicDZW;
import nxhfvpq.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ConstraintHelper extends View {
    public HashMap dNE3s;
    public String fdmP9GD;
    public Context gmzPK;
    public int[] njNibPNp;
    public View[] pz7TsV;
    public int vo5p9AUA;
    public String vskcqLTQ;
    public boolean xINpNt2d;
    public HicDZW zYD7SXW6;

    public ConstraintHelper(Context context) {
        super(context);
        this.njNibPNp = new int[32];
        this.xINpNt2d = false;
        this.pz7TsV = null;
        this.dNE3s = new HashMap();
        this.gmzPK = context;
        uYRSwDm(null);
    }

    public void bsO5Vo() {
        if (this.zYD7SXW6 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).k1RnCK1W = (nxhfvpq.N1vNRFSd) this.zYD7SXW6;
        }
    }

    public void dUI84() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        oZ7qYn((ConstraintLayout) parent);
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.njNibPNp, this.vo5p9AUA);
    }

    public final void ivfTYNl(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.vo5p9AUA + 1;
        int[] iArr = this.njNibPNp;
        if (i11 > iArr.length) {
            this.njNibPNp = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.njNibPNp;
        int i12 = this.vo5p9AUA;
        iArr2[i12] = i10;
        this.vo5p9AUA = i12 + 1;
    }

    public void n84TFkA9(nxhfvpq.XbU7b xbU7b, HicDZW hicDZW, SparseArray sparseArray) {
        hicDZW.aXYSYCVY();
        for (int i10 = 0; i10 < this.vo5p9AUA; i10++) {
            hicDZW.eLbhX59K((nxhfvpq.N1vNRFSd) sparseArray.get(this.njNibPNp[i10]));
        }
    }

    public void oZ7qYn(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.vo5p9AUA; i10++) {
            View viewById = constraintLayout.getViewById(this.njNibPNp[i10]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.fdmP9GD;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.vskcqLTQ;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.xINpNt2d) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public final void osx7Pl0E(String str) {
        if (str == null || str.length() == 0 || this.gmzPK == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && strTrim.equals(((ConstraintLayout.LayoutParams) layoutParams).htsFy) && childAt.getId() != -1) {
                ivfTYNl(childAt.getId());
            }
        }
    }

    public void oyaOvpOs(ConstraintLayout constraintLayout) {
        String str;
        int iQLLw0g;
        if (isInEditMode()) {
            setIds(this.fdmP9GD);
        }
        HicDZW hicDZW = this.zYD7SXW6;
        if (hicDZW == null) {
            return;
        }
        hicDZW.aXYSYCVY();
        for (int i10 = 0; i10 < this.vo5p9AUA; i10++) {
            int i11 = this.njNibPNp[i10];
            View viewById = constraintLayout.getViewById(i11);
            if (viewById == null && (iQLLw0g = qLLw0g(constraintLayout, (str = (String) this.dNE3s.get(Integer.valueOf(i11))))) != 0) {
                this.njNibPNp[i10] = iQLLw0g;
                this.dNE3s.put(Integer.valueOf(iQLLw0g), str);
                viewById = constraintLayout.getViewById(iQLLw0g);
            }
            if (viewById != null) {
                this.zYD7SXW6.eLbhX59K(constraintLayout.getViewWidget(viewById));
            }
        }
        this.zYD7SXW6.eszJ2B0a(constraintLayout.mLayoutWidget);
    }

    public final int q1ORKN(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iQLLw0g = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object designInformation = constraintLayout.getDesignInformation(0, str);
            if (designInformation instanceof Integer) {
                iQLLw0g = ((Integer) designInformation).intValue();
            }
        }
        if (iQLLw0g == 0 && constraintLayout != null) {
            iQLLw0g = qLLw0g(constraintLayout, str);
        }
        if (iQLLw0g == 0) {
            try {
                iQLLw0g = N1vNRFSd.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iQLLw0g == 0 ? this.gmzPK.getResources().getIdentifier(str, "id", this.gmzPK.getPackageName()) : iQLLw0g;
    }

    public final int qLLw0g(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.gmzPK.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    public void setIds(String str) {
        this.fdmP9GD = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.vo5p9AUA = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                zDWsfFRp(str.substring(i10));
                return;
            } else {
                zDWsfFRp(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.vskcqLTQ = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.vo5p9AUA = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                osx7Pl0E(str.substring(i10));
                return;
            } else {
                osx7Pl0E(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.fdmP9GD = null;
        this.vo5p9AUA = 0;
        for (int i10 : iArr) {
            ivfTYNl(i10);
        }
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        super.setTag(i10, obj);
        if (obj == null && this.fdmP9GD == null) {
            ivfTYNl(i10);
        }
    }

    public View[] uTIfLNK0(ConstraintLayout constraintLayout) {
        View[] viewArr = this.pz7TsV;
        if (viewArr == null || viewArr.length != this.vo5p9AUA) {
            this.pz7TsV = new View[this.vo5p9AUA];
        }
        for (int i10 = 0; i10 < this.vo5p9AUA; i10++) {
            this.pz7TsV[i10] = constraintLayout.getViewById(this.njNibPNp[i10]);
        }
        return this.pz7TsV;
    }

    public void uYRSwDm(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, XbU7b.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.ConstraintLayout_Layout_constraint_referenced_ids) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.fdmP9GD = string;
                    setIds(string);
                } else if (index == XbU7b.ConstraintLayout_Layout_constraint_referenced_tags) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.vskcqLTQ = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void yxejkub(RFQ3AA8.MY3jR mY3jR, JQAVH jqavh, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        RFQ3AA8.AAnYcst aAnYcst = mY3jR.ivfTYNl;
        int[] iArr = aAnYcst.cn2fu;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = aAnYcst.qCP0O;
            if (str != null) {
                if (str.length() > 0) {
                    RFQ3AA8.AAnYcst aAnYcst2 = mY3jR.ivfTYNl;
                    aAnYcst2.cn2fu = zPJpxWz(this, aAnYcst2.qCP0O);
                } else {
                    mY3jR.ivfTYNl.cn2fu = null;
                }
            }
        }
        if (jqavh == null) {
            return;
        }
        jqavh.aXYSYCVY();
        if (mY3jR.ivfTYNl.cn2fu == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            int[] iArr2 = mY3jR.ivfTYNl.cn2fu;
            if (i10 >= iArr2.length) {
                return;
            }
            nxhfvpq.N1vNRFSd n1vNRFSd = (nxhfvpq.N1vNRFSd) sparseArray.get(iArr2[i10]);
            if (n1vNRFSd != null) {
                jqavh.eLbhX59K(n1vNRFSd);
            }
            i10++;
        }
    }

    public final void zDWsfFRp(String str) {
        if (str == null || str.length() == 0 || this.gmzPK == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iQ1ORKN = q1ORKN(strTrim);
        if (iQ1ORKN != 0) {
            this.dNE3s.put(Integer.valueOf(iQ1ORKN), strTrim);
            ivfTYNl(iQ1ORKN);
        }
    }

    public final int[] zPJpxWz(View view, String str) {
        String[] strArrSplit = str.split(",");
        view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        for (String str2 : strArrSplit) {
            int iQ1ORKN = q1ORKN(str2.trim());
            if (iQ1ORKN != 0) {
                iArr[i10] = iQ1ORKN;
                i10++;
            }
        }
        return i10 != strArrSplit.length ? Arrays.copyOf(iArr, i10) : iArr;
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new int[32];
        this.xINpNt2d = false;
        this.pz7TsV = null;
        this.dNE3s = new HashMap();
        this.gmzPK = context;
        uYRSwDm(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = new int[32];
        this.xINpNt2d = false;
        this.pz7TsV = null;
        this.dNE3s = new HashMap();
        this.gmzPK = context;
        uYRSwDm(attributeSet);
    }

    public void jAM6dcNA(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public void rJCQt16(ConstraintLayout constraintLayout) {
    }

    public void rjljd6i(ConstraintLayout constraintLayout) {
    }

    public void rtsRj(ConstraintLayout constraintLayout) {
    }

    public void mTWLV(nxhfvpq.N1vNRFSd n1vNRFSd, boolean z10) {
    }
}
