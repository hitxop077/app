package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class U080F extends RecyclerView.GU39Hcg {
    public final DayViewDecorator gmzPK;
    public final CalendarConstraints njNibPNp;
    public final DateSelector vo5p9AUA;
    public final int xINpNt2d;
    public final JQAVH.VVpVRy zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends RecyclerView.GMtmhHQ {
        public final TextView njNibPNp;
        public final MaterialCalendarGridView vo5p9AUA;

        public AAnYcst(LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(g13xi.W7Cnq5.month_title);
            this.njNibPNp = textView;
            B7egvu.rCZ0V(textView, true);
            this.vo5p9AUA = (MaterialCalendarGridView) linearLayout.findViewById(g13xi.W7Cnq5.month_grid);
            if (z10) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements AdapterView.OnItemClickListener {
        public final /* synthetic */ MaterialCalendarGridView njNibPNp;

        public MY3jR(MaterialCalendarGridView materialCalendarGridView) {
            this.njNibPNp = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            if (this.njNibPNp.getAdapter().jAM6dcNA(i10)) {
                U080F.this.zYD7SXW6.eszJ2B0a(this.njNibPNp.getAdapter().getItem(i10).longValue());
            }
        }
    }

    public U080F(Context context, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator, JQAVH.VVpVRy vVpVRy) {
        Month monthQ1ORKN = calendarConstraints.q1ORKN();
        Month monthOZ7qYn = calendarConstraints.oZ7qYn();
        Month monthQLLw0g = calendarConstraints.qLLw0g();
        if (monthQ1ORKN.compareTo(monthQLLw0g) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (monthQLLw0g.compareTo(monthOZ7qYn) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.xINpNt2d = (SFMiYa.vskcqLTQ * JQAVH.kizXFy(context)) + (Bv3FS.nZA6mbkU(context) ? JQAVH.kizXFy(context) : 0);
        this.njNibPNp = calendarConstraints;
        this.vo5p9AUA = dateSelector;
        this.gmzPK = dayViewDecorator;
        this.zYD7SXW6 = vVpVRy;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.zPJpxWz();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public long getItemId(int i10) {
        return this.njNibPNp.q1ORKN().uYRSwDm(i10).uTIfLNK0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(g13xi.HicDZW.mtrl_calendar_month_labeled, viewGroup, false);
        if (!Bv3FS.nZA6mbkU(viewGroup.getContext())) {
            return new AAnYcst(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, this.xINpNt2d));
        return new AAnYcst(linearLayout, true);
    }

    public int q1ORKN(Month month) {
        return this.njNibPNp.q1ORKN().yxejkub(month);
    }

    public CharSequence qLLw0g(int i10) {
        return zPJpxWz(i10).q1ORKN();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst aAnYcst, int i10) {
        Month monthUYRSwDm = this.njNibPNp.q1ORKN().uYRSwDm(i10);
        aAnYcst.njNibPNp.setText(monthUYRSwDm.q1ORKN());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aAnYcst.vo5p9AUA.findViewById(g13xi.W7Cnq5.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !monthUYRSwDm.equals(materialCalendarGridView.getAdapter().njNibPNp)) {
            SFMiYa sFMiYa = new SFMiYa(monthUYRSwDm, this.vo5p9AUA, this.njNibPNp, this.gmzPK);
            materialCalendarGridView.setNumColumns(monthUYRSwDm.zYD7SXW6);
            materialCalendarGridView.setAdapter((ListAdapter) sFMiYa);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().rJCQt16(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new MY3jR(materialCalendarGridView));
    }

    public Month zPJpxWz(int i10) {
        return this.njNibPNp.q1ORKN().uYRSwDm(i10);
    }
}
