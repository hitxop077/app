package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.B7egvu;
import g13xi.VVpVRy;
import g13xi.W7Cnq5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import q2br1ibc.Bv3FS;
import q2br1ibc.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
class RadialViewGroup extends ConstraintLayout {
    public HicDZW gmzPK;
    public final Runnable njNibPNp;
    public int vo5p9AUA;

    public RadialViewGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean yxejkub(View view) {
        return "skip".equals(view.getTag());
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (view.getId() == -1) {
            view.setId(B7egvu.qLLw0g());
        }
        rJCQt16();
    }

    public void mTWLV() {
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa8.mTWLV(this);
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getId() != W7Cnq5.circle_center && !yxejkub(childAt)) {
                int i11 = (Integer) childAt.getTag(W7Cnq5.material_clock_level);
                if (i11 == null) {
                    i11 = 1;
                }
                if (!map.containsKey(i11)) {
                    map.put(i11, new ArrayList());
                }
                ((List) map.get(i11)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            zPJpxWz((List) entry.getValue(), rfq3aa8, q1ORKN(((Integer) entry.getKey()).intValue()));
        }
        rfq3aa8.rjljd6i(this);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        mTWLV();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        rJCQt16();
    }

    public int q1ORKN(int i10) {
        return i10 == 2 ? Math.round(this.vo5p9AUA * 0.66f) : this.vo5p9AUA;
    }

    public final Drawable qLLw0g() {
        HicDZW hicDZW = new HicDZW();
        this.gmzPK = hicDZW;
        hicDZW.wZvYQ(new Bv3FS(0.5f));
        this.gmzPK.oqgjooY(ColorStateList.valueOf(-1));
        return this.gmzPK;
    }

    public final void rJCQt16() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.njNibPNp);
            handler.post(this.njNibPNp);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.gmzPK.oqgjooY(ColorStateList.valueOf(i10));
    }

    public int uTIfLNK0() {
        return this.vo5p9AUA;
    }

    public void uYRSwDm(int i10) {
        this.vo5p9AUA = i10;
        mTWLV();
    }

    public final void zPJpxWz(List list, androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8, int i10) {
        Iterator it2 = list.iterator();
        float size = 0.0f;
        while (it2.hasNext()) {
            rfq3aa8.n84TFkA9(((View) it2.next()).getId(), W7Cnq5.circle_center, i10, size);
            size += 360.0f / list.size();
        }
    }

    public RadialViewGroup(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(g13xi.HicDZW.material_radial_view_group, this);
        B7egvu.ax4dV(this, qLLw0g());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VVpVRy.RadialViewGroup, i10, 0);
        this.vo5p9AUA = typedArrayObtainStyledAttributes.getDimensionPixelSize(VVpVRy.RadialViewGroup_materialCircleRadius, 0);
        this.njNibPNp = new Runnable() { // from class: com.google.android.material.timepicker.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.mTWLV();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }
}
