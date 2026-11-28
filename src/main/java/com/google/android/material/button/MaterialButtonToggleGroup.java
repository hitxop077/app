package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.core.view.B7egvu;
import androidx.core.view.XR9Xco;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.ZKBAd;
import g13xi.Bv3FS;
import g13xi.VVpVRy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import n61oxo9k.LksRT6;
import q2br1ibc.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MaterialButtonToggleGroup extends LinearLayout {
    public static final int zigsCJW = Bv3FS.Widget_MaterialComponents_MaterialButtonToggleGroup;
    public final int dNE3s;
    public boolean fdmP9GD;
    public final LinkedHashSet gmzPK;
    public Set i2VlO;
    public final List njNibPNp;
    public boolean pz7TsV;
    public final N1vNRFSd vo5p9AUA;
    public boolean vskcqLTQ;
    public Integer[] xINpNt2d;
    public final Comparator zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends androidx.core.view.MY3jR {
        public AAnYcst() {
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
            super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            lksRT6.sgCXktTD(LksRT6.W7Cnq5.osx7Pl0E(0, 1, MaterialButtonToggleGroup.this.rjljd6i(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void eszJ2B0a(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Comparator {
        public MY3jR() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements MaterialButton.MY3jR {
        public N1vNRFSd() {
        }

        @Override // com.google.android.material.button.MaterialButton.MY3jR
        public void eszJ2B0a(MaterialButton materialButton, boolean z10) {
            MaterialButtonToggleGroup.this.invalidate();
        }

        public /* synthetic */ N1vNRFSd(MaterialButtonToggleGroup materialButtonToggleGroup, MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public static final q2br1ibc.LNd998w ivfTYNl = new q2br1ibc.MY3jR(0.0f);
        public q2br1ibc.LNd998w aXYSYCVY;
        public q2br1ibc.LNd998w eLbhX59K;
        public q2br1ibc.LNd998w eszJ2B0a;
        public q2br1ibc.LNd998w zDWsfFRp;

        public RFQ3AA8(q2br1ibc.LNd998w lNd998w, q2br1ibc.LNd998w lNd998w2, q2br1ibc.LNd998w lNd998w3, q2br1ibc.LNd998w lNd998w4) {
            this.eszJ2B0a = lNd998w;
            this.aXYSYCVY = lNd998w3;
            this.eLbhX59K = lNd998w4;
            this.zDWsfFRp = lNd998w2;
        }

        public static RFQ3AA8 aXYSYCVY(RFQ3AA8 rfq3aa8, View view) {
            return ZKBAd.yxejkub(view) ? eLbhX59K(rfq3aa8) : zDWsfFRp(rfq3aa8);
        }

        public static RFQ3AA8 eLbhX59K(RFQ3AA8 rfq3aa8) {
            q2br1ibc.LNd998w lNd998w = rfq3aa8.eszJ2B0a;
            q2br1ibc.LNd998w lNd998w2 = rfq3aa8.zDWsfFRp;
            q2br1ibc.LNd998w lNd998w3 = ivfTYNl;
            return new RFQ3AA8(lNd998w, lNd998w2, lNd998w3, lNd998w3);
        }

        public static RFQ3AA8 eszJ2B0a(RFQ3AA8 rfq3aa8) {
            q2br1ibc.LNd998w lNd998w = ivfTYNl;
            return new RFQ3AA8(lNd998w, rfq3aa8.zDWsfFRp, lNd998w, rfq3aa8.eLbhX59K);
        }

        public static RFQ3AA8 ivfTYNl(RFQ3AA8 rfq3aa8, View view) {
            return ZKBAd.yxejkub(view) ? zDWsfFRp(rfq3aa8) : eLbhX59K(rfq3aa8);
        }

        public static RFQ3AA8 osx7Pl0E(RFQ3AA8 rfq3aa8) {
            q2br1ibc.LNd998w lNd998w = rfq3aa8.eszJ2B0a;
            q2br1ibc.LNd998w lNd998w2 = ivfTYNl;
            return new RFQ3AA8(lNd998w, lNd998w2, rfq3aa8.aXYSYCVY, lNd998w2);
        }

        public static RFQ3AA8 zDWsfFRp(RFQ3AA8 rfq3aa8) {
            q2br1ibc.LNd998w lNd998w = ivfTYNl;
            return new RFQ3AA8(lNd998w, lNd998w, rfq3aa8.aXYSYCVY, rfq3aa8.eLbhX59K);
        }
    }

    public MaterialButtonToggleGroup(Context context) {
        this(context, null);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (qLLw0g(i10)) {
                return i10;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (qLLw0g(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if ((getChildAt(i11) instanceof MaterialButton) && qLLw0g(i11)) {
                i10++;
            }
        }
        return i10;
    }

    public static void mTWLV(SFMiYa.AAnYcst aAnYcst, RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 == null) {
            aAnYcst.yxejkub(0.0f);
        } else {
            aAnYcst.ceTXybVl(rfq3aa8.eszJ2B0a).c1pvtY(rfq3aa8.zDWsfFRp).ydGaB1bU(rfq3aa8.aXYSYCVY).wtGiK9b(rfq3aa8.eLbhX59K);
        }
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(B7egvu.qLLw0g());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.vo5p9AUA);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    public void aXYSYCVY(LNd998w lNd998w) {
        this.gmzPK.add(lNd998w);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof MaterialButton) {
            super.addView(view, i10, layoutParams);
            MaterialButton materialButton = (MaterialButton) view;
            setGeneratedIdIfNeeded(materialButton);
            setupButtonChild(materialButton);
            ivfTYNl(materialButton.getId(), materialButton.isChecked());
            SFMiYa shapeAppearanceModel = materialButton.getShapeAppearanceModel();
            this.njNibPNp.add(new RFQ3AA8(shapeAppearanceModel.jAM6dcNA(), shapeAppearanceModel.zPJpxWz(), shapeAppearanceModel.oyaOvpOs(), shapeAppearanceModel.q1ORKN()));
            materialButton.setEnabled(isEnabled());
            B7egvu.iQPti(materialButton, new AAnYcst());
        }
    }

    public final void dUI84(int i10, boolean z10) {
        Iterator it2 = this.gmzPK.iterator();
        while (it2.hasNext()) {
            ((LNd998w) it2.next()).eszJ2B0a(this, i10, z10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        jAM6dcNA();
        super.dispatchDraw(canvas);
    }

    public final void eLbhX59K() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i10 = firstVisibleChildIndex + 1; i10 < getChildCount(); i10++) {
            MaterialButton materialButtonOZ7qYn = oZ7qYn(i10);
            int iMin = Math.min(materialButtonOZ7qYn.getStrokeWidth(), oZ7qYn(i10 - 1).getStrokeWidth());
            LinearLayout.LayoutParams layoutParamsZDWsfFRp = zDWsfFRp(materialButtonOZ7qYn);
            if (getOrientation() == 0) {
                XR9Xco.eLbhX59K(layoutParamsZDWsfFRp, 0);
                XR9Xco.zDWsfFRp(layoutParamsZDWsfFRp, -iMin);
                layoutParamsZDWsfFRp.topMargin = 0;
            } else {
                layoutParamsZDWsfFRp.bottomMargin = 0;
                layoutParamsZDWsfFRp.topMargin = -iMin;
                XR9Xco.zDWsfFRp(layoutParamsZDWsfFRp, 0);
            }
            materialButtonOZ7qYn.setLayoutParams(layoutParamsZDWsfFRp);
        }
        uYRSwDm(firstVisibleChildIndex);
    }

    public int getCheckedButtonId() {
        if (!this.vskcqLTQ || this.i2VlO.isEmpty()) {
            return -1;
        }
        return ((Integer) this.i2VlO.iterator().next()).intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id2 = oZ7qYn(i10).getId();
            if (this.i2VlO.contains(Integer.valueOf(id2))) {
                arrayList.add(Integer.valueOf(id2));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i10, int i11) {
        Integer[] numArr = this.xINpNt2d;
        return (numArr == null || i11 >= numArr.length) ? i11 : numArr[i11].intValue();
    }

    public final void ivfTYNl(int i10, boolean z10) {
        if (i10 == -1) {
            return;
        }
        HashSet hashSet = new HashSet(this.i2VlO);
        if (z10 && !hashSet.contains(Integer.valueOf(i10))) {
            if (this.vskcqLTQ && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i10));
        } else {
            if (z10 || !hashSet.contains(Integer.valueOf(i10))) {
                return;
            }
            if (!this.pz7TsV || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i10));
            }
        }
        rJCQt16(hashSet);
    }

    public final void jAM6dcNA() {
        TreeMap treeMap = new TreeMap(this.zYD7SXW6);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            treeMap.put(oZ7qYn(i10), Integer.valueOf(i10));
        }
        this.xINpNt2d = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    public final MaterialButton oZ7qYn(int i10) {
        return (MaterialButton) getChildAt(i10);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.dNE3s;
        if (i10 != -1) {
            rJCQt16(Collections.singleton(Integer.valueOf(i10)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        LksRT6.iqeJCB(accessibilityNodeInfo).aB0u11(LksRT6.XbU7b.zDWsfFRp(1, getVisibleButtonCount(), false, q1ORKN() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        rtsRj();
        eLbhX59K();
        super.onMeasure(i10, i11);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.njNibPNp.remove(iIndexOfChild);
        }
        rtsRj();
        eLbhX59K();
    }

    public void osx7Pl0E() {
        rJCQt16(new HashSet());
    }

    public final void oyaOvpOs() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            oZ7qYn(i10).setA11yClassName((this.vskcqLTQ ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    public boolean q1ORKN() {
        return this.vskcqLTQ;
    }

    public final boolean qLLw0g(int i10) {
        return getChildAt(i10).getVisibility() != 8;
    }

    public final void rJCQt16(Set set) {
        Set set2 = this.i2VlO;
        this.i2VlO = new HashSet(set);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id2 = oZ7qYn(i10).getId();
            yxejkub(id2, set.contains(Integer.valueOf(id2)));
            if (set2.contains(Integer.valueOf(id2)) != set.contains(Integer.valueOf(id2))) {
                dUI84(id2, set.contains(Integer.valueOf(id2)));
            }
        }
        invalidate();
    }

    public final int rjljd6i(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if (getChildAt(i11) == view) {
                return i10;
            }
            if ((getChildAt(i11) instanceof MaterialButton) && qLLw0g(i11)) {
                i10++;
            }
        }
        return -1;
    }

    public void rtsRj() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i10 = 0; i10 < childCount; i10++) {
            MaterialButton materialButtonOZ7qYn = oZ7qYn(i10);
            if (materialButtonOZ7qYn.getVisibility() != 8) {
                SFMiYa.AAnYcst aAnYcstBsO5Vo = materialButtonOZ7qYn.getShapeAppearanceModel().bsO5Vo();
                mTWLV(aAnYcstBsO5Vo, zPJpxWz(i10, firstVisibleChildIndex, lastVisibleChildIndex));
                materialButtonOZ7qYn.setShapeAppearanceModel(aAnYcstBsO5Vo.uTIfLNK0());
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            oZ7qYn(i10).setEnabled(z10);
        }
    }

    public void setSelectionRequired(boolean z10) {
        this.pz7TsV = z10;
    }

    public void setSingleSelection(boolean z10) {
        if (this.vskcqLTQ != z10) {
            this.vskcqLTQ = z10;
            osx7Pl0E();
        }
        oyaOvpOs();
    }

    public void uTIfLNK0(MaterialButton materialButton, boolean z10) {
        if (this.fdmP9GD) {
            return;
        }
        ivfTYNl(materialButton.getId(), z10);
    }

    public final void uYRSwDm(int i10) {
        if (getChildCount() == 0 || i10 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) oZ7qYn(i10).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            XR9Xco.eLbhX59K(layoutParams, 0);
            XR9Xco.zDWsfFRp(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    public final void yxejkub(int i10, boolean z10) {
        View viewFindViewById = findViewById(i10);
        if (viewFindViewById instanceof MaterialButton) {
            this.fdmP9GD = true;
            ((MaterialButton) viewFindViewById).setChecked(z10);
            this.fdmP9GD = false;
        }
    }

    public final LinearLayout.LayoutParams zDWsfFRp(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    public final RFQ3AA8 zPJpxWz(int i10, int i11, int i12) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.njNibPNp.get(i10);
        if (i11 == i12) {
            return rfq3aa8;
        }
        boolean z10 = getOrientation() == 0;
        if (i10 == i11) {
            return z10 ? RFQ3AA8.ivfTYNl(rfq3aa8, this) : RFQ3AA8.osx7Pl0E(rfq3aa8);
        }
        if (i10 == i12) {
            return z10 ? RFQ3AA8.aXYSYCVY(rfq3aa8, this) : RFQ3AA8.eszJ2B0a(rfq3aa8);
        }
        return null;
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.materialButtonToggleGroupStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i10) {
        int i11 = zigsCJW;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        this.njNibPNp = new ArrayList();
        this.vo5p9AUA = new N1vNRFSd(this, null);
        this.gmzPK = new LinkedHashSet();
        this.zYD7SXW6 = new MY3jR();
        this.fdmP9GD = false;
        this.i2VlO = new HashSet();
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(getContext(), attributeSet, VVpVRy.MaterialButtonToggleGroup, i10, i11, new int[0]);
        setSingleSelection(typedArrayRjljd6i.getBoolean(VVpVRy.MaterialButtonToggleGroup_singleSelection, false));
        this.dNE3s = typedArrayRjljd6i.getResourceId(VVpVRy.MaterialButtonToggleGroup_checkedButton, -1);
        this.pz7TsV = typedArrayRjljd6i.getBoolean(VVpVRy.MaterialButtonToggleGroup_selectionRequired, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayRjljd6i.getBoolean(VVpVRy.MaterialButtonToggleGroup_android_enabled, true));
        typedArrayRjljd6i.recycle();
        B7egvu.aB0u11(this, 1);
    }

    public void setSingleSelection(int i10) {
        setSingleSelection(getResources().getBoolean(i10));
    }
}
