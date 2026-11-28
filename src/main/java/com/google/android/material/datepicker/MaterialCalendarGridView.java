package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.B7egvu;
import com.google.android.material.internal.ZKBAd;
import java.util.Calendar;
import n61oxo9k.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
final class MaterialCalendarGridView extends GridView {
    public final Calendar njNibPNp;
    public final boolean vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.core.view.MY3jR {
        public MY3jR() {
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
            super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            lksRT6.aB0u11(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean ivfTYNl(Long l10, Long l11, Long l12, Long l13) {
        return l10 == null || l11 == null || l12 == null || l13 == null || l12.longValue() > l11.longValue() || l13.longValue() < l10.longValue();
    }

    public static int zDWsfFRp(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public SFMiYa getAdapter() {
        return (SFMiYa) super.getAdapter();
    }

    public final View eLbhX59K(int i10) {
        return getChildAt(i10 - getFirstVisiblePosition());
    }

    public final void eszJ2B0a(int i10, Rect rect) {
        if (i10 == 33) {
            setSelection(getAdapter().uTIfLNK0());
        } else if (i10 == 130) {
            setSelection(getAdapter().aXYSYCVY());
        } else {
            super.onFocusChanged(true, i10, rect);
        }
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iEszJ2B0a;
        int iZDWsfFRp;
        int iEszJ2B0a2;
        int iZDWsfFRp2;
        int width;
        int i10;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        SFMiYa adapter = materialCalendarGridView.getAdapter();
        DateSelector dateSelector = adapter.vo5p9AUA;
        AAnYcst aAnYcst = adapter.zYD7SXW6;
        int iMax = Math.max(adapter.aXYSYCVY(), materialCalendarGridView.getFirstVisiblePosition());
        int iMin = Math.min(adapter.uTIfLNK0(), materialCalendarGridView.getLastVisiblePosition());
        Long item = adapter.getItem(iMax);
        Long item2 = adapter.getItem(iMin);
        for (wodoxfe.N1vNRFSd n1vNRFSd : dateSelector.hOufK()) {
            Object obj = n1vNRFSd.eszJ2B0a;
            if (obj == null) {
                materialCalendarGridView = this;
            } else if (n1vNRFSd.aXYSYCVY != null) {
                Long l10 = (Long) obj;
                long jLongValue = l10.longValue();
                Long l11 = (Long) n1vNRFSd.aXYSYCVY;
                long jLongValue2 = l11.longValue();
                if (!ivfTYNl(item, item2, l10, l11)) {
                    boolean zYxejkub = ZKBAd.yxejkub(materialCalendarGridView);
                    if (jLongValue < item.longValue()) {
                        iZDWsfFRp = adapter.oZ7qYn(iMax) ? 0 : !zYxejkub ? materialCalendarGridView.eLbhX59K(iMax - 1).getRight() : materialCalendarGridView.eLbhX59K(iMax - 1).getLeft();
                        iEszJ2B0a = iMax;
                    } else {
                        materialCalendarGridView.njNibPNp.setTimeInMillis(jLongValue);
                        iEszJ2B0a = adapter.eszJ2B0a(materialCalendarGridView.njNibPNp.get(5));
                        iZDWsfFRp = zDWsfFRp(materialCalendarGridView.eLbhX59K(iEszJ2B0a));
                    }
                    if (jLongValue2 > item2.longValue()) {
                        iZDWsfFRp2 = adapter.rjljd6i(iMin) ? materialCalendarGridView.getWidth() : !zYxejkub ? materialCalendarGridView.eLbhX59K(iMin).getRight() : materialCalendarGridView.eLbhX59K(iMin).getLeft();
                        iEszJ2B0a2 = iMin;
                    } else {
                        materialCalendarGridView.njNibPNp.setTimeInMillis(jLongValue2);
                        iEszJ2B0a2 = adapter.eszJ2B0a(materialCalendarGridView.njNibPNp.get(5));
                        iZDWsfFRp2 = zDWsfFRp(materialCalendarGridView.eLbhX59K(iEszJ2B0a2));
                    }
                    int itemId = (int) adapter.getItemId(iEszJ2B0a);
                    int i11 = iMax;
                    int i12 = iMin;
                    int itemId2 = (int) adapter.getItemId(iEszJ2B0a2);
                    while (itemId <= itemId2) {
                        int numColumns = materialCalendarGridView.getNumColumns() * itemId;
                        int numColumns2 = (numColumns + materialCalendarGridView.getNumColumns()) - 1;
                        View viewELbhX59K = materialCalendarGridView.eLbhX59K(numColumns);
                        int top = viewELbhX59K.getTop() + aAnYcst.eszJ2B0a.eLbhX59K();
                        SFMiYa sFMiYa = adapter;
                        int bottom = viewELbhX59K.getBottom() - aAnYcst.eszJ2B0a.aXYSYCVY();
                        if (zYxejkub) {
                            int i13 = iEszJ2B0a2 > numColumns2 ? 0 : iZDWsfFRp2;
                            width = numColumns > iEszJ2B0a ? getWidth() : iZDWsfFRp;
                            i10 = i13;
                        } else {
                            i10 = numColumns > iEszJ2B0a ? 0 : iZDWsfFRp;
                            width = iEszJ2B0a2 > numColumns2 ? getWidth() : iZDWsfFRp2;
                        }
                        canvas.drawRect(i10, top, width, bottom, aAnYcst.oZ7qYn);
                        itemId++;
                        materialCalendarGridView = this;
                        adapter = sFMiYa;
                    }
                    materialCalendarGridView = this;
                    iMax = i11;
                    iMin = i12;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        if (z10) {
            eszJ2B0a(i10, rect);
        } else {
            super.onFocusChanged(false, i10, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!super.onKeyDown(i10, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().aXYSYCVY()) {
            return true;
        }
        if (19 != i10) {
            return false;
        }
        setSelection(getAdapter().aXYSYCVY());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i10, int i11) {
        if (!this.vo5p9AUA) {
            super.onMeasure(i10, i11);
            return;
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i10) {
        if (i10 < getAdapter().aXYSYCVY()) {
            super.setSelection(getAdapter().aXYSYCVY());
        } else {
            super.setSelection(i10);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = AXWzg4r.uTIfLNK0();
        if (Bv3FS.nZA6mbkU(getContext())) {
            setNextFocusLeftId(g13xi.W7Cnq5.cancel_button);
            setNextFocusRightId(g13xi.W7Cnq5.confirm_button);
        }
        this.vo5p9AUA = Bv3FS.sxFvHXY(getContext());
        B7egvu.iQPti(this, new MY3jR());
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof SFMiYa)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), SFMiYa.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
