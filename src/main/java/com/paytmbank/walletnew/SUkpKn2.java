package com.paytmbank.walletnew;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.passbook.spendanalytics.activities.SpendsByCategoryActivity;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SUkpKn2 extends RecyclerView.GU39Hcg {
    public final String gmzPK;
    public Context njNibPNp;
    public final ArrayList vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.GMtmhHQ {
        public WalletRoboTextView gmzPK;
        public ConstraintLayout njNibPNp;
        public WalletRoboTextView vo5p9AUA;
        public ImageView xINpNt2d;
        public WalletRoboTextView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(IN53Wicu.clRoot);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (ConstraintLayout) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(IN53Wicu.tvCategoryName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (WalletRoboTextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(IN53Wicu.tvCategoryTotalPayments);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (WalletRoboTextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(IN53Wicu.tvAmount);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.zYD7SXW6 = (WalletRoboTextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(IN53Wicu.ivSpendsByCateogry);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.xINpNt2d = (ImageView) viewFindViewById5;
        }

        public final ImageView bsO5Vo() {
            return this.xINpNt2d;
        }

        public final WalletRoboTextView c1pvtY() {
            return this.vo5p9AUA;
        }

        public final WalletRoboTextView eImdmIyv() {
            return this.gmzPK;
        }

        public final ConstraintLayout n84TFkA9() {
            return this.njNibPNp;
        }

        public final WalletRoboTextView sMxPLer() {
            return this.zYD7SXW6;
        }
    }

    public SUkpKn2(Context context, ArrayList spendsByCategoryList, String selectedMonth) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(spendsByCategoryList, "spendsByCategoryList");
        Intrinsics.checkNotNullParameter(selectedMonth, "selectedMonth");
        this.njNibPNp = context;
        this.vo5p9AUA = spendsByCategoryList;
        this.gmzPK = selectedMonth;
    }

    public static final void rjljd6i(DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
    }

    public static final void zPJpxWz(SUkpKn2 sUkpKn2, int i10, View view) {
        Object obj = sUkpKn2.vo5p9AUA.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        sUkpKn2.qLLw0g((Response) obj);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, final int i10) {
        SpendAnalyticsDistribution distribution;
        SpendAnalyticsDistribution distribution2;
        SpendAnalyticsDistribution distribution3;
        SpendAnalyticsDistribution distribution4;
        SpendAnalyticsDistribution distribution5;
        String cnt;
        SpendAnalyticsDistribution distribution6;
        SpendAnalyticsDistribution distribution7;
        Intrinsics.checkNotNullParameter(holder, "holder");
        WalletRoboTextView walletRoboTextViewC1pvtY = holder.c1pvtY();
        Response response = (Response) this.vo5p9AUA.get(i10);
        walletRoboTextViewC1pvtY.setText((response == null || (distribution7 = response.getDistribution()) == null) ? null : distribution7.getKey());
        Response response2 = (Response) this.vo5p9AUA.get(i10);
        if (response2 == null || (distribution5 = response2.getDistribution()) == null || (cnt = distribution5.getCnt()) == null || !cnt.contentEquals("1")) {
            WalletRoboTextView walletRoboTextViewEImdmIyv = holder.eImdmIyv();
            Response response3 = (Response) this.vo5p9AUA.get(i10);
            walletRoboTextViewEImdmIyv.setText(((response3 == null || (distribution = response3.getDistribution()) == null) ? null : distribution.getCnt()) + " Payments");
        } else {
            WalletRoboTextView walletRoboTextViewEImdmIyv2 = holder.eImdmIyv();
            Response response4 = (Response) this.vo5p9AUA.get(i10);
            walletRoboTextViewEImdmIyv2.setText(((response4 == null || (distribution6 = response4.getDistribution()) == null) ? null : distribution6.getCnt()) + " Payment");
        }
        WalletRoboTextView walletRoboTextViewSMxPLer = holder.sMxPLer();
        Response response5 = (Response) this.vo5p9AUA.get(i10);
        String strOsx7Pl0E = NUIvmoc.osx7Pl0E((response5 == null || (distribution4 = response5.getDistribution()) == null) ? null : distribution4.getSum());
        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "getFormattedAmount(...)");
        walletRoboTextViewSMxPLer.setText("₹" + StringsKt.replace$default(strOsx7Pl0E, ".00", "", false, 4, (Object) null));
        Response response6 = (Response) this.vo5p9AUA.get(i10);
        if (((response6 == null || (distribution3 = response6.getDistribution()) == null) ? null : distribution3.getLogo()) != null) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.njNibPNp);
            Response response7 = (Response) this.vo5p9AUA.get(i10);
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, (response7 == null || (distribution2 = response7.getDistribution()) == null) ? null : distribution2.getLogo(), null, 2, null), holder.bsO5Vo(), null, 2, null);
        }
        holder.n84TFkA9().setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.EmRtIy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SUkpKn2.zPJpxWz(this.njNibPNp, i10, view);
            }
        });
    }

    public final void qLLw0g(Response response) {
        if (response.getSubDistrubution() != null) {
            Intent intent = new Intent(this.njNibPNp, (Class<?>) SpendsByCategoryActivity.class);
            intent.putExtra("spends_by_category_item", response);
            intent.putExtra("view_pager_selected_month", this.gmzPK);
            this.njNibPNp.startActivity(intent);
            return;
        }
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this.njNibPNp);
        mY3jR.osx7Pl0E("Uh-oh, we were unable to fetch details. We are looking into it.").aXYSYCVY(false).qLLw0g("OK, I understand.", new DialogInterface.OnClickListener() { // from class: com.paytmbank.walletnew.LoLNhIF
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                SUkpKn2.rjljd6i(dialogInterface, i10);
            }
        });
        androidx.appcompat.app.AAnYcst aAnYcstCreate = mY3jR.create();
        Intrinsics.checkNotNullExpressionValue(aAnYcstCreate, "create(...)");
        aAnYcstCreate.show();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(UpCEL.wallet_pass_item_row_spends_by_category, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(viewInflate);
    }
}
