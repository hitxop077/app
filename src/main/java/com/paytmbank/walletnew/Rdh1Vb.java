package com.paytmbank.walletnew;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.transactionDetail.RecentTransactionsActivity;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Rdh1Vb extends RecyclerView.GU39Hcg {
    public final RecentTransactionsActivity.MY3jR njNibPNp;
    public ArrayList vo5p9AUA = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final TextView gmzPK;
        public final TextView njNibPNp;
        public final TextView vo5p9AUA;
        public final /* synthetic */ Rdh1Vb xINpNt2d;
        public final View zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Rdh1Vb rdh1Vb, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.xINpNt2d = rdh1Vb;
            View viewFindViewById = itemView.findViewById(IN53Wicu.amountTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(IN53Wicu.dateTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(IN53Wicu.title_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(IN53Wicu.timelineView2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.zYD7SXW6 = viewFindViewById4;
        }

        public static final void sMxPLer(Rdh1Vb rdh1Vb, PBCJRTransaction pBCJRTransaction, View view) {
            RecentTransactionsActivity.MY3jR mY3jR = rdh1Vb.njNibPNp;
            if (mY3jR != null) {
                mY3jR.eszJ2B0a(pBCJRTransaction);
            }
        }

        public final String bsO5Vo(String time, String formatFrom, String formatTo) {
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(formatFrom, "formatFrom");
            Intrinsics.checkNotNullParameter(formatTo, "formatTo");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(formatFrom, Locale.ENGLISH);
            try {
                String str = new SimpleDateFormat(formatTo).format(simpleDateFormat.parse(time));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            } catch (ParseException unused) {
                return "";
            }
        }

        public final void c1pvtY(final PBCJRTransaction transaction) {
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            String strELbhX59K = NUIvmoc.eLbhX59K(transaction.getMTxnAmount());
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = this.itemView.getContext().getString(KOcix7AQ.wallet_passbook_simple_amount);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{strELbhX59K}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            if (StringsKt.equals("dr", transaction.getMTxnType(), true)) {
                this.njNibPNp.setText("- " + str);
                this.njNibPNp.setTextColor(Color.parseColor("#222222"));
            } else {
                this.njNibPNp.setText("+ " + str);
                this.njNibPNp.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), GOEop.wallet_passbook_row_status_refundsuccess_color));
            }
            String mTxnDate = transaction.getMTxnDate();
            if (mTxnDate == null) {
                mTxnDate = "";
            }
            this.vo5p9AUA.setText(bsO5Vo(mTxnDate, p497q7.SFMiYa.POSTCARD_CREATE_DATE_FORMAT_SRC, "dd MMM, hh:mm a"));
            if (TextUtils.isEmpty(transaction.getRecentListingName())) {
                this.gmzPK.setText(transaction.getMNarration());
            } else {
                this.gmzPK.setText(transaction.getMNarration() + transaction.getRecentListingName());
            }
            View view = this.itemView;
            final Rdh1Vb rdh1Vb = this.xINpNt2d;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.IeqQhX
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    Rdh1Vb.MY3jR.sMxPLer(rdh1Vb, transaction, view2);
                }
            });
        }

        public final View n84TFkA9() {
            return this.zYD7SXW6;
        }
    }

    public Rdh1Vb(RecentTransactionsActivity.MY3jR mY3jR) {
        this.njNibPNp = mY3jR;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        ArrayList arrayList = this.vo5p9AUA;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.vo5p9AUA.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        holder.c1pvtY((PBCJRTransaction) obj);
        if (this.vo5p9AUA.size() == i10 + 1) {
            holder.n84TFkA9().setVisibility(8);
        } else {
            holder.n84TFkA9().setVisibility(0);
        }
    }

    public final void qLLw0g(ArrayList transactionList) {
        Intrinsics.checkNotNullParameter(transactionList, "transactionList");
        this.vo5p9AUA.addAll(transactionList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(UpCEL.wallet_pass_recent_transaction_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(this, viewInflate);
    }

    public final void zPJpxWz() {
        this.vo5p9AUA = new ArrayList();
        notifyDataSetChanged();
    }
}
