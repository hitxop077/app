package com.google.android.material.divider;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.ZKBAd;
import g13xi.Bv3FS;
import g13xi.N1vNRFSd;
import g13xi.RFQ3AA8;
import g13xi.VVpVRy;
import kvnq9ju.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MaterialDividerItemDecoration extends RecyclerView.U080F {
    public static final int dNE3s = Bv3FS.Widget_MaterialComponents_MaterialDivider;
    public int fdmP9GD;
    public int gmzPK;
    public Drawable njNibPNp;
    public final Rect pz7TsV;
    public int vo5p9AUA;
    public boolean vskcqLTQ;
    public int xINpNt2d;
    public int zYD7SXW6;

    public MaterialDividerItemDecoration(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, RFQ3AA8.materialDividerStyle, i10);
    }

    public final void aXYSYCVY(Canvas canvas, RecyclerView recyclerView) {
        int width;
        int paddingLeft;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingLeft = 0;
        }
        boolean zYxejkub = ZKBAd.yxejkub(recyclerView);
        int i10 = paddingLeft + (zYxejkub ? this.fdmP9GD : this.xINpNt2d);
        int i11 = width - (zYxejkub ? this.xINpNt2d : this.fdmP9GD);
        int childCount = recyclerView.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = recyclerView.getChildAt(i12);
            if (osx7Pl0E(recyclerView, childAt)) {
                recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.pz7TsV);
                int iRound = this.pz7TsV.bottom + Math.round(childAt.getTranslationY());
                this.njNibPNp.setBounds(i10, iRound - this.vo5p9AUA, i11, iRound);
                this.njNibPNp.setAlpha(Math.round(childAt.getAlpha() * 255.0f));
                this.njNibPNp.draw(canvas);
            }
        }
        canvas.restore();
    }

    public void eLbhX59K(int i10) {
        this.gmzPK = i10;
        Drawable drawableJAM6dcNA = MY3jR.jAM6dcNA(this.njNibPNp);
        this.njNibPNp = drawableJAM6dcNA;
        MY3jR.uYRSwDm(drawableJAM6dcNA, i10);
    }

    public final void eszJ2B0a(Canvas canvas, RecyclerView recyclerView) {
        int height;
        int paddingTop;
        int i10;
        int i11;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }
        int i12 = paddingTop + this.xINpNt2d;
        int i13 = height - this.fdmP9GD;
        boolean zYxejkub = ZKBAd.yxejkub(recyclerView);
        int childCount = recyclerView.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = recyclerView.getChildAt(i14);
            if (osx7Pl0E(recyclerView, childAt)) {
                recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.pz7TsV);
                int iRound = Math.round(childAt.getTranslationX());
                if (zYxejkub) {
                    i11 = this.pz7TsV.left + iRound;
                    i10 = this.vo5p9AUA + i11;
                } else {
                    i10 = iRound + this.pz7TsV.right;
                    i11 = i10 - this.vo5p9AUA;
                }
                this.njNibPNp.setBounds(i11, i12, i10, i13);
                this.njNibPNp.setAlpha(Math.round(childAt.getAlpha() * 255.0f));
                this.njNibPNp.draw(canvas);
            }
        }
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
        rect.set(0, 0, 0, 0);
        if (osx7Pl0E(recyclerView, view)) {
            if (this.zYD7SXW6 == 1) {
                rect.bottom = this.vo5p9AUA;
            } else if (ZKBAd.yxejkub(recyclerView)) {
                rect.left = this.vo5p9AUA;
            } else {
                rect.right = this.vo5p9AUA;
            }
        }
    }

    public boolean ivfTYNl(int i10, RecyclerView.GU39Hcg gU39Hcg) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        if (this.zYD7SXW6 == 1) {
            aXYSYCVY(canvas, recyclerView);
        } else {
            eszJ2B0a(canvas, recyclerView);
        }
    }

    public final boolean osx7Pl0E(RecyclerView recyclerView, View view) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.GU39Hcg adapter = recyclerView.getAdapter();
        return childAdapterPosition != -1 && (!(adapter != null && childAdapterPosition == adapter.getItemCount() - 1) || this.vskcqLTQ) && ivfTYNl(childAdapterPosition, adapter);
    }

    public void zDWsfFRp(int i10) {
        if (i10 == 0 || i10 == 1) {
            this.zYD7SXW6 = i10;
            return;
        }
        throw new IllegalArgumentException("Invalid orientation: " + i10 + ". It should be either HORIZONTAL or VERTICAL");
    }

    public MaterialDividerItemDecoration(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.pz7TsV = new Rect();
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context, attributeSet, VVpVRy.MaterialDivider, i10, dNE3s, new int[0]);
        this.gmzPK = qphrm.RFQ3AA8.eszJ2B0a(context, typedArrayRjljd6i, VVpVRy.MaterialDivider_dividerColor).getDefaultColor();
        this.vo5p9AUA = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.MaterialDivider_dividerThickness, context.getResources().getDimensionPixelSize(N1vNRFSd.material_divider_thickness));
        this.xINpNt2d = typedArrayRjljd6i.getDimensionPixelOffset(VVpVRy.MaterialDivider_dividerInsetStart, 0);
        this.fdmP9GD = typedArrayRjljd6i.getDimensionPixelOffset(VVpVRy.MaterialDivider_dividerInsetEnd, 0);
        this.vskcqLTQ = typedArrayRjljd6i.getBoolean(VVpVRy.MaterialDivider_lastItemDecorated, true);
        typedArrayRjljd6i.recycle();
        this.njNibPNp = new ShapeDrawable();
        eLbhX59K(this.gmzPK);
        zDWsfFRp(i11);
    }
}
