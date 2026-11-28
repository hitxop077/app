package com.paytmbank.walletnew;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.passbook.spendanalytics.activities.SpendAnalyticsTransactionDetailActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class WaSyW2F extends RecyclerView.GU39Hcg {
    public final String gmzPK;
    public final Context njNibPNp;
    public Response vo5p9AUA;
    public final ArrayList zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public ConstraintLayout fdmP9GD;
        public TextView gmzPK;
        public final View njNibPNp;
        public ImageView vo5p9AUA;
        public final /* synthetic */ WaSyW2F vskcqLTQ;
        public TextView xINpNt2d;
        public TextView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(WaSyW2F waSyW2F, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.vskcqLTQ = waSyW2F;
            this.fdmP9GD = (ConstraintLayout) itemView.findViewById(IN53Wicu.clRoot);
            View viewFindViewById = itemView.findViewById(IN53Wicu.categoryIcon);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            this.vo5p9AUA = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(IN53Wicu.categoryName);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.gmzPK = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(IN53Wicu.noOfPayments);
            Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            this.zYD7SXW6 = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(IN53Wicu.amount);
            Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
            this.xINpNt2d = (TextView) viewFindViewById4;
            this.njNibPNp = itemView.findViewById(IN53Wicu.separator);
        }

        public final ImageView bsO5Vo() {
            return this.vo5p9AUA;
        }

        public final ConstraintLayout c1pvtY() {
            return this.fdmP9GD;
        }

        public final TextView eImdmIyv() {
            return this.zYD7SXW6;
        }

        public final View mK94T() {
            return this.njNibPNp;
        }

        public final TextView n84TFkA9() {
            return this.xINpNt2d;
        }

        public final TextView sMxPLer() {
            return this.gmzPK;
        }
    }

    public WaSyW2F(Context context, Response categoryItem, String selectedMonth) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(categoryItem, "categoryItem");
        Intrinsics.checkNotNullParameter(selectedMonth, "selectedMonth");
        this.njNibPNp = context;
        this.vo5p9AUA = categoryItem;
        this.gmzPK = selectedMonth;
        this.zYD7SXW6 = new ArrayList();
    }

    public static final void rjljd6i(WaSyW2F waSyW2F, int i10, View view) {
        S973Qs5 s973Qs5 = new S973Qs5(((Subdistribution) waSyW2F.vo5p9AUA.getSubDistrubution().get(i10)).getDistribution().getCnt(), ((Subdistribution) waSyW2F.vo5p9AUA.getSubDistrubution().get(i10)).getDistribution().getKey(), ((Subdistribution) waSyW2F.vo5p9AUA.getSubDistrubution().get(i10)).getDistribution().getLogo(), ((Subdistribution) waSyW2F.vo5p9AUA.getSubDistrubution().get(i10)).getDistribution().getMdn(), ((Subdistribution) waSyW2F.vo5p9AUA.getSubDistrubution().get(i10)).getDistribution().getSum(), waSyW2F.gmzPK);
        Intent intent = new Intent(waSyW2F.njNibPNp, (Class<?>) SpendAnalyticsTransactionDetailActivity.class);
        intent.putExtra("request_store_history", s973Qs5);
        waSyW2F.njNibPNp.startActivity(intent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        if (this.vo5p9AUA.getSubDistrubution() == null) {
            return 0;
        }
        return this.vo5p9AUA.getSubDistrubution().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        View viewInflate = layoutInflaterFrom.inflate(UpCEL.wallet_pass_item_row_spends_by_category_l2, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new MY3jR(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, final int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.vo5p9AUA.getSubDistrubution().get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        Subdistribution subdistribution = (Subdistribution) obj;
        holder.sMxPLer().setText(subdistribution.getDistribution().getMdn());
        if (Intrinsics.areEqual(subdistribution.getDistribution().getCnt(), "1")) {
            holder.eImdmIyv().setText(subdistribution.getDistribution().getCnt() + " " + this.njNibPNp.getString(KOcix7AQ.wallet_passbook_pb_payment));
        } else {
            holder.eImdmIyv().setText(subdistribution.getDistribution().getCnt() + " " + this.njNibPNp.getString(KOcix7AQ.wallet_passbook_pb_payments));
        }
        TextView textViewN84TFkA9 = holder.n84TFkA9();
        String string = this.njNibPNp.getString(KOcix7AQ.wallet_passbook_rs_symbol);
        String strOsx7Pl0E = NUIvmoc.osx7Pl0E(subdistribution.getDistribution().getSum());
        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "getFormattedAmount(...)");
        textViewN84TFkA9.setText(string + StringsKt.replace$default(strOsx7Pl0E, ".00", "", false, 4, (Object) null));
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(this.njNibPNp), subdistribution.getDistribution().getLogo(), null, 2, null).oZ7qYn(), holder.bsO5Vo(), null, 2, null);
        if (StringsKt.equals(subdistribution.getDistribution().getKey(), "others", true)) {
            holder.sMxPLer().setText(this.njNibPNp.getString(KOcix7AQ.wallet_passbook_pb_others));
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(mY3jR.eszJ2B0a(this.njNibPNp), holder.bsO5Vo(), null, 2, null);
        }
        holder.mK94T().setVisibility(getItemCount() - 1 == i10 ? 8 : 0);
        holder.c1pvtY().setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.HTS2B1Po
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WaSyW2F.rjljd6i(this.njNibPNp, i10, view);
            }
        });
    }
}
