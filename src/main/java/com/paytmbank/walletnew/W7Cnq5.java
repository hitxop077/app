package com.paytmbank.walletnew;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SectionIndexer;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class W7Cnq5 extends RecyclerView.GU39Hcg implements SectionIndexer, Filterable {
    public final int fdmP9GD;
    public final Context gmzPK;
    public List njNibPNp = new ArrayList();
    public final List vo5p9AUA;
    public final int vskcqLTQ;
    public final JmXmcSi xINpNt2d;
    public ArrayList zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public final /* synthetic */ OeX8efFe njNibPNp;

        public AAnYcst(OeX8efFe oeX8efFe) {
            this.njNibPNp = oeX8efFe;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            W7Cnq5.this.xINpNt2d.z3luKc(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends RecyclerView.GMtmhHQ {
        public final TextView gmzPK;
        public final ImageView njNibPNp;
        public final TextView vo5p9AUA;
        public final LinearLayout xINpNt2d;
        public final RelativeLayout zYD7SXW6;

        public LNd998w(View view) {
            super(view);
            this.njNibPNp = (ImageView) view.findViewById(IN53Wicu.iv_bank_icon);
            this.vo5p9AUA = (TextView) view.findViewById(IN53Wicu.txt_successrate);
            this.zYD7SXW6 = (RelativeLayout) view.findViewById(IN53Wicu.rl_low_success_bank);
            this.xINpNt2d = (LinearLayout) view.findViewById(IN53Wicu.ll_proceed);
            this.gmzPK = (TextView) view.findViewById(IN53Wicu.tv_bank_name);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public final /* synthetic */ OeX8efFe njNibPNp;
        public final /* synthetic */ LNd998w vo5p9AUA;

        public MY3jR(OeX8efFe oeX8efFe, LNd998w lNd998w) {
            this.njNibPNp = oeX8efFe;
            this.vo5p9AUA = lNd998w;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.uTIfLNK0();
            this.njNibPNp.uYRSwDm();
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends RecyclerView.GMtmhHQ {
        public final TextView njNibPNp;

        public N1vNRFSd(View view) {
            super(view);
            this.njNibPNp = (TextView) view.findViewById(IN53Wicu.tv_section_label);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends Filter {
        public RFQ3AA8() {
        }

        @Override // android.widget.Filter
        public Filter.FilterResults performFiltering(CharSequence charSequence) {
            String string = charSequence.toString();
            if (string.isEmpty()) {
                W7Cnq5 w7Cnq5 = W7Cnq5.this;
                w7Cnq5.njNibPNp = w7Cnq5.vo5p9AUA;
            } else {
                ArrayList arrayList = new ArrayList();
                for (YMR2Hx yMR2Hx : W7Cnq5.this.vo5p9AUA) {
                    if (!yMR2Hx.eLbhX59K() && yMR2Hx.eszJ2B0a().dUI84().toLowerCase().contains(string)) {
                        arrayList.add(yMR2Hx);
                    }
                }
                W7Cnq5.this.njNibPNp = arrayList;
            }
            Filter.FilterResults filterResults = new Filter.FilterResults();
            filterResults.values = W7Cnq5.this.njNibPNp;
            return filterResults;
        }

        @Override // android.widget.Filter
        public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            W7Cnq5 w7Cnq5 = W7Cnq5.this;
            ArrayList arrayList = (ArrayList) filterResults.values;
            w7Cnq5.njNibPNp = arrayList;
            if (arrayList.size() <= 0) {
                W7Cnq5.this.xINpNt2d.b();
            } else {
                W7Cnq5.this.xINpNt2d.a();
            }
            W7Cnq5.this.notifyDataSetChanged();
        }
    }

    public W7Cnq5(Context context, List list, JmXmcSi jmXmcSi) {
        ArrayList arrayList = new ArrayList();
        this.vo5p9AUA = arrayList;
        this.zYD7SXW6 = new ArrayList();
        this.fdmP9GD = 1;
        this.vskcqLTQ = 2;
        this.njNibPNp.addAll(list);
        arrayList.addAll(list);
        this.gmzPK = context;
        this.xINpNt2d = jmXmcSi;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        return new RFQ3AA8();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List list = this.njNibPNp;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return ((YMR2Hx) this.njNibPNp.get(i10)).eLbhX59K() ? 1 : 2;
    }

    @Override // android.widget.SectionIndexer
    public int getPositionForSection(int i10) {
        return ((Integer) this.zYD7SXW6.get(i10)).intValue();
    }

    @Override // android.widget.SectionIndexer
    public int getSectionForPosition(int i10) {
        return 0;
    }

    @Override // android.widget.SectionIndexer
    public Object[] getSections() {
        ArrayList arrayList = new ArrayList(26);
        this.zYD7SXW6 = new ArrayList(26);
        int size = this.njNibPNp.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!((YMR2Hx) this.njNibPNp.get(i10)).eLbhX59K()) {
                String upperCase = String.valueOf(((YMR2Hx) this.njNibPNp.get(i10)).eszJ2B0a().dUI84().charAt(0)).toUpperCase();
                if (!arrayList.contains(upperCase)) {
                    arrayList.add(upperCase);
                    this.zYD7SXW6.add(Integer.valueOf(i10));
                }
            }
        }
        return arrayList.toArray(new String[0]);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        if (!(gMtmhHQ instanceof LNd998w)) {
            if (gMtmhHQ instanceof N1vNRFSd) {
                ((N1vNRFSd) gMtmhHQ).njNibPNp.setText(((YMR2Hx) this.njNibPNp.get(i10)).aXYSYCVY());
                return;
            }
            return;
        }
        LNd998w lNd998w = (LNd998w) gMtmhHQ;
        OeX8efFe oeX8efFeEszJ2B0a = ((YMR2Hx) this.njNibPNp.get(i10)).eszJ2B0a();
        lNd998w.gmzPK.setText(oeX8efFeEszJ2B0a.dUI84());
        String strRjljd6i = oeX8efFeEszJ2B0a.rjljd6i();
        if (TextUtils.isEmpty(strRjljd6i)) {
            lNd998w.njNibPNp.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this.gmzPK, VxC6IxVA.net_banking_icon_addmoney));
        } else {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO0 = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this.gmzPK).pIeOLUO0(strRjljd6i);
            int i11 = VxC6IxVA.net_banking_icon_addmoney;
            c1237MY3jRPIeOLUO0.aB0u11(Integer.valueOf(i11)).zPJpxWz(Integer.valueOf(i11)).oFBLnx7(lNd998w.njNibPNp);
        }
        lNd998w.itemView.setOnClickListener(new MY3jR(oeX8efFeEszJ2B0a, lNd998w));
        lNd998w.xINpNt2d.setOnClickListener(new AAnYcst(oeX8efFeEszJ2B0a));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return i10 == 1 ? new N1vNRFSd(LayoutInflater.from(viewGroup.getContext()).inflate(UpCEL.uam_item_bank_section, viewGroup, false)) : new LNd998w(LayoutInflater.from(viewGroup.getContext()).inflate(UpCEL.uam_item_bank_provider_list, viewGroup, false));
    }
}
