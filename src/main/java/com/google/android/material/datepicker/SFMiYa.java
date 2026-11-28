package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SFMiYa extends BaseAdapter {
    public final DayViewDecorator fdmP9GD;
    public Collection gmzPK;
    public final Month njNibPNp;
    public final DateSelector vo5p9AUA;
    public final CalendarConstraints xINpNt2d;
    public AAnYcst zYD7SXW6;
    public static final int vskcqLTQ = AXWzg4r.uTIfLNK0().getMaximum(4);
    public static final int pz7TsV = (AXWzg4r.uTIfLNK0().getMaximum(5) + AXWzg4r.uTIfLNK0().getMaximum(7)) - 1;

    public SFMiYa(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.njNibPNp = month;
        this.vo5p9AUA = dateSelector;
        this.xINpNt2d = calendarConstraints;
        this.fdmP9GD = dayViewDecorator;
        this.gmzPK = dateSelector.e0iijGfH();
    }

    public int aXYSYCVY() {
        return this.njNibPNp.rjljd6i(this.xINpNt2d.rjljd6i());
    }

    public boolean dUI84(long j10) {
        Iterator it2 = this.vo5p9AUA.hOufK().iterator();
        while (it2.hasNext()) {
            Object obj = ((wodoxfe.N1vNRFSd) it2.next()).aXYSYCVY;
            if (obj != null && ((Long) obj).longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    public final String eLbhX59K(Context context, long j10) {
        return GU39Hcg.ivfTYNl(context, j10, q1ORKN(j10), qLLw0g(j10), dUI84(j10));
    }

    public int eszJ2B0a(int i10) {
        return aXYSYCVY() + (i10 - 1);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return pz7TsV;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10 / this.njNibPNp.zYD7SXW6;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i10, View view, ViewGroup viewGroup) {
        int i11;
        osx7Pl0E(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(g13xi.HicDZW.mtrl_calendar_day, viewGroup, false);
        }
        int iAXYSYCVY = i10 - aXYSYCVY();
        if (iAXYSYCVY >= 0) {
            Month month = this.njNibPNp;
            if (iAXYSYCVY >= month.xINpNt2d) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i11 = -1;
            } else {
                i11 = iAXYSYCVY + 1;
                textView.setTag(month);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i11)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i11 = -1;
        }
        Long item = getItem(i10);
        if (item == null) {
            return textView;
        }
        yxejkub(textView, item.longValue(), i11);
        return textView;
    }

    public boolean jAM6dcNA(int i10) {
        return i10 >= aXYSYCVY() && i10 <= uTIfLNK0();
    }

    public final void mTWLV(MaterialCalendarGridView materialCalendarGridView, long j10) {
        if (Month.dUI84(j10).equals(this.njNibPNp)) {
            int iQLLw0g = this.njNibPNp.qLLw0g(j10);
            yxejkub((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().eszJ2B0a(iQLLw0g) - materialCalendarGridView.getFirstVisiblePosition()), j10, iQLLw0g);
        }
    }

    public boolean oZ7qYn(int i10) {
        return i10 % this.njNibPNp.zYD7SXW6 == 0;
    }

    public final void osx7Pl0E(Context context) {
        if (this.zYD7SXW6 == null) {
            this.zYD7SXW6 = new AAnYcst(context);
        }
    }

    public final boolean q1ORKN(long j10) {
        return AXWzg4r.qLLw0g().getTimeInMillis() == j10;
    }

    public boolean qLLw0g(long j10) {
        Iterator it2 = this.vo5p9AUA.hOufK().iterator();
        while (it2.hasNext()) {
            Object obj = ((wodoxfe.N1vNRFSd) it2.next()).eszJ2B0a;
            if (obj != null && ((Long) obj).longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    public void rJCQt16(MaterialCalendarGridView materialCalendarGridView) {
        Iterator it2 = this.gmzPK.iterator();
        while (it2.hasNext()) {
            mTWLV(materialCalendarGridView, ((Long) it2.next()).longValue());
        }
        DateSelector dateSelector = this.vo5p9AUA;
        if (dateSelector != null) {
            Iterator it3 = dateSelector.e0iijGfH().iterator();
            while (it3.hasNext()) {
                mTWLV(materialCalendarGridView, ((Long) it3.next()).longValue());
            }
            this.gmzPK = this.vo5p9AUA.e0iijGfH();
        }
    }

    public boolean rjljd6i(int i10) {
        return (i10 + 1) % this.njNibPNp.zYD7SXW6 == 0;
    }

    public int uTIfLNK0() {
        return (aXYSYCVY() + this.njNibPNp.xINpNt2d) - 1;
    }

    public int uYRSwDm(int i10) {
        return (i10 - aXYSYCVY()) + 1;
    }

    public final void yxejkub(TextView textView, long j10, int i10) {
        boolean zZPJpxWz;
        MY3jR mY3jR;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String strELbhX59K = eLbhX59K(context, j10);
        textView.setContentDescription(strELbhX59K);
        boolean zQCP0O = this.xINpNt2d.dUI84().qCP0O(j10);
        if (zQCP0O) {
            textView.setEnabled(true);
            zZPJpxWz = zPJpxWz(j10);
            textView.setSelected(zZPJpxWz);
            if (zZPJpxWz) {
                mY3jR = this.zYD7SXW6.aXYSYCVY;
            } else {
                mY3jR = q1ORKN(j10) ? this.zYD7SXW6.eLbhX59K : this.zYD7SXW6.eszJ2B0a;
            }
        } else {
            zZPJpxWz = false;
            textView.setEnabled(false);
            mY3jR = this.zYD7SXW6.dUI84;
        }
        boolean z10 = zZPJpxWz;
        DayViewDecorator dayViewDecorator = this.fdmP9GD;
        if (dayViewDecorator == null || i10 == -1) {
            mY3jR.zDWsfFRp(textView);
            return;
        }
        Month month = this.njNibPNp;
        int i11 = month.gmzPK;
        int i12 = month.vo5p9AUA;
        mY3jR.ivfTYNl(textView, dayViewDecorator.eszJ2B0a(context, i11, i12, i10, zQCP0O, z10), this.fdmP9GD.dUI84(context, i11, i12, i10, zQCP0O, z10));
        textView.setCompoundDrawables(this.fdmP9GD.eLbhX59K(context, i11, i12, i10, zQCP0O, z10), this.fdmP9GD.ivfTYNl(context, i11, i12, i10, zQCP0O, z10), this.fdmP9GD.zDWsfFRp(context, i11, i12, i10, zQCP0O, z10), this.fdmP9GD.aXYSYCVY(context, i11, i12, i10, zQCP0O, z10));
        textView.setContentDescription(this.fdmP9GD.osx7Pl0E(context, i11, i12, i10, zQCP0O, z10, strELbhX59K));
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i10) {
        if (i10 < aXYSYCVY() || i10 > uTIfLNK0()) {
            return null;
        }
        return Long.valueOf(this.njNibPNp.zPJpxWz(uYRSwDm(i10)));
    }

    public final boolean zPJpxWz(long j10) {
        Iterator it2 = this.vo5p9AUA.e0iijGfH().iterator();
        while (it2.hasNext()) {
            if (AXWzg4r.eszJ2B0a(j10) == AXWzg4r.eszJ2B0a(((Long) it2.next()).longValue())) {
                return true;
            }
        }
        return false;
    }
}
