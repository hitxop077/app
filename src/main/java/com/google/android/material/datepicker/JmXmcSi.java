package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class JmXmcSi extends RecyclerView.GU39Hcg {
    public final JQAVH njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends RecyclerView.GMtmhHQ {
        public final TextView njNibPNp;

        public AAnYcst(TextView textView) {
            super(textView);
            this.njNibPNp = textView;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public final /* synthetic */ int njNibPNp;

        public MY3jR(int i10) {
            this.njNibPNp = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            JmXmcSi.this.njNibPNp.eYV4OT(JmXmcSi.this.njNibPNp.tGEOvI2().osx7Pl0E(Month.osx7Pl0E(this.njNibPNp, JmXmcSi.this.njNibPNp.yhZm6().vo5p9AUA)));
            JmXmcSi.this.njNibPNp.xdu68(JQAVH.Bv3FS.DAY);
        }
    }

    public JmXmcSi(JQAVH jqavh) {
        this.njNibPNp = jqavh;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.tGEOvI2().uTIfLNK0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new AAnYcst((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(g13xi.HicDZW.mtrl_calendar_year, viewGroup, false));
    }

    public int q1ORKN(int i10) {
        return this.njNibPNp.tGEOvI2().q1ORKN().gmzPK + i10;
    }

    public int qLLw0g(int i10) {
        return i10 - this.njNibPNp.tGEOvI2().q1ORKN().gmzPK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst aAnYcst, int i10) {
        int iQ1ORKN = q1ORKN(i10);
        aAnYcst.njNibPNp.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iQ1ORKN)));
        TextView textView = aAnYcst.njNibPNp;
        textView.setContentDescription(GU39Hcg.qLLw0g(textView.getContext(), iQ1ORKN));
        com.google.android.material.datepicker.AAnYcst aAnYcstZQo6G = this.njNibPNp.zQo6G();
        Calendar calendarQLLw0g = AXWzg4r.qLLw0g();
        com.google.android.material.datepicker.MY3jR mY3jR = calendarQLLw0g.get(1) == iQ1ORKN ? aAnYcstZQo6G.osx7Pl0E : aAnYcstZQo6G.zDWsfFRp;
        Iterator it2 = this.njNibPNp.ncaY0ovd().e0iijGfH().iterator();
        while (it2.hasNext()) {
            calendarQLLw0g.setTimeInMillis(((Long) it2.next()).longValue());
            if (calendarQLLw0g.get(1) == iQ1ORKN) {
                mY3jR = aAnYcstZQo6G.ivfTYNl;
            }
        }
        mY3jR.zDWsfFRp(aAnYcst.njNibPNp);
        aAnYcst.njNibPNp.setOnClickListener(zPJpxWz(iQ1ORKN));
    }

    public final View.OnClickListener zPJpxWz(int i10) {
        return new MY3jR(i10);
    }
}
