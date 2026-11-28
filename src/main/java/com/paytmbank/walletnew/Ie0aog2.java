package com.paytmbank.walletnew;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Ie0aog2 extends RecyclerView.GU39Hcg {
    public Context njNibPNp;
    public ArrayList vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RecyclerView.GMtmhHQ {
        public View fdmP9GD;
        public View gmzPK;
        public TextView njNibPNp;
        public TextView vo5p9AUA;
        public ConstraintLayout vskcqLTQ;
        public View xINpNt2d;
        public View zYD7SXW6;

        public MY3jR(View view) {
            super(view);
            this.vskcqLTQ = (ConstraintLayout) view.findViewById(IN53Wicu.clRoot);
            this.njNibPNp = (TextView) view.findViewById(IN53Wicu.dateTime);
            this.vo5p9AUA = (TextView) view.findViewById(IN53Wicu.amount);
            this.gmzPK = view.findViewById(IN53Wicu.separator);
            this.zYD7SXW6 = view.findViewById(IN53Wicu.timelineView2);
            this.xINpNt2d = view.findViewById(IN53Wicu.circleView);
            this.fdmP9GD = view.findViewById(IN53Wicu.timelineView3);
        }
    }

    public Ie0aog2(Context context, ArrayList arrayList) {
        new ArrayList();
        this.njNibPNp = context;
        this.vo5p9AUA = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        ArrayList arrayList = this.vo5p9AUA;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new MY3jR(LayoutInflater.from(viewGroup.getContext()).inflate(UpCEL.wallet_pass_item_row_category_history_l3, viewGroup, false));
    }

    public final /* synthetic */ void rjljd6i(int i10, View view) {
        Intent intent = new Intent(this.njNibPNp, (Class<?>) PassbookTransactionDetailsActivity.class);
        intent.putExtra("passbook_detail_data", (Serializable) this.vo5p9AUA.get(i10));
        this.njNibPNp.startActivity(intent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR mY3jR, final int i10) {
        String str;
        PBCJRTransaction pBCJRTransaction = (PBCJRTransaction) this.vo5p9AUA.get(i10);
        try {
            str = new SimpleDateFormat("dd MMM, hh:mm a").format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(pBCJRTransaction.getMTxnDate()));
        } catch (ParseException unused) {
            str = null;
        }
        if (i10 == 0) {
            mY3jR.vskcqLTQ.setPadding(0, p497q7.Lx1jI.bsO5Vo(19), 0, 0);
        } else if (i10 == this.vo5p9AUA.size() - 1) {
            mY3jR.vskcqLTQ.setPadding(0, 0, 0, p497q7.Lx1jI.bsO5Vo(19));
        } else {
            mY3jR.vskcqLTQ.setPadding(0, 0, 0, 0);
        }
        mY3jR.njNibPNp.setText(str);
        mY3jR.vo5p9AUA.setText(this.njNibPNp.getString(KOcix7AQ.wallet_passbook_rs_symbol) + pBCJRTransaction.getMTxnAmount().replace(".00", ""));
        mY3jR.xINpNt2d.setVisibility(0);
        mY3jR.zYD7SXW6.setVisibility(this.vo5p9AUA.size() + (-1) == i10 ? 8 : 0);
        mY3jR.gmzPK.setVisibility(getItemCount() + (-1) == i10 ? 4 : 0);
        mY3jR.fdmP9GD.setVisibility(i10 == 0 ? 8 : 0);
        mY3jR.vskcqLTQ.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.DXwFO6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.rjljd6i(i10, view);
            }
        });
    }
}
