package com.paytmbank.walletnew;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QwG7ExJ extends RecyclerView.GU39Hcg {
    public Context fdmP9GD;
    public final MY3jR gmzPK;
    public final ArrayList njNibPNp;
    public final ArrayList vo5p9AUA;
    public final boolean xINpNt2d;
    public final String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final ConstraintLayout gmzPK;
        public final TextView njNibPNp;
        public final WalletRoboTextView vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(IN53Wicu.tvItemColor);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(IN53Wicu.tvChartCategoryName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (WalletRoboTextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(IN53Wicu.clChartItem);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (ConstraintLayout) viewFindViewById3;
        }

        public final WalletRoboTextView bsO5Vo() {
            return this.vo5p9AUA;
        }

        public final ConstraintLayout n84TFkA9() {
            return this.gmzPK;
        }

        public final TextView sMxPLer() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void onChartItemClicked(int i10, String str);
    }

    public QwG7ExJ(ArrayList moneySpentList, ArrayList percentList, MY3jR listener, String chartType, boolean z10, Context mContext) {
        Intrinsics.checkNotNullParameter(moneySpentList, "moneySpentList");
        Intrinsics.checkNotNullParameter(percentList, "percentList");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(chartType, "chartType");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.njNibPNp = moneySpentList;
        this.vo5p9AUA = percentList;
        this.gmzPK = listener;
        this.zYD7SXW6 = chartType;
        this.xINpNt2d = z10;
        this.fdmP9GD = mContext;
    }

    public static final void rjljd6i(QwG7ExJ qwG7ExJ, int i10, View view) {
        qwG7ExJ.gmzPK.onChartItemClicked(i10, qwG7ExJ.zYD7SXW6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(UpCEL.wallet_pass_item_row_money_spent_received, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new AAnYcst(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst holder, final int i10) {
        SpendAnalyticsDistribution distribution;
        SpendAnalyticsDistribution distribution2;
        SpendAnalyticsDistribution distribution3;
        SpendAnalyticsDistribution distribution4;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i10 >= this.njNibPNp.size() || i10 >= this.vo5p9AUA.size()) {
            return;
        }
        String key = null;
        if (this.zYD7SXW6.contentEquals("money_spent_chart")) {
            WalletRoboTextView walletRoboTextViewBsO5Vo = holder.bsO5Vo();
            C1os3 c1os3 = C1os3.eszJ2B0a;
            Response response = (Response) this.njNibPNp.get(i10);
            String key2 = (response == null || (distribution4 = response.getDistribution()) == null) ? null : distribution4.getKey();
            walletRoboTextViewBsO5Vo.setText(c1os3.eszJ2B0a(key2 + " <b>" + this.vo5p9AUA.get(i10) + "%</b>"));
            Response response2 = (Response) this.njNibPNp.get(i10);
            if (response2 != null && (distribution3 = response2.getDistribution()) != null) {
                key = distribution3.getKey();
            }
            Integer numELbhX59K = c1os3.eLbhX59K(key);
            if (numELbhX59K != null) {
                holder.sMxPLer().setTextColor(numELbhX59K.intValue());
            }
        } else if (this.zYD7SXW6.contentEquals("money_received_chart")) {
            WalletRoboTextView walletRoboTextViewBsO5Vo2 = holder.bsO5Vo();
            C1os3 c1os4 = C1os3.eszJ2B0a;
            Context context = this.fdmP9GD;
            Response response3 = (Response) this.njNibPNp.get(i10);
            walletRoboTextViewBsO5Vo2.setText(c1os4.eszJ2B0a(c1os4.aXYSYCVY(context, (response3 == null || (distribution2 = response3.getDistribution()) == null) ? null : distribution2.getKey()) + " <b>" + this.vo5p9AUA.get(i10) + "%</b>"));
            Response response4 = (Response) this.njNibPNp.get(i10);
            if (response4 != null && (distribution = response4.getDistribution()) != null) {
                key = distribution.getKey();
            }
            Integer numZDWsfFRp = c1os4.zDWsfFRp(key);
            if (numZDWsfFRp != null) {
                holder.sMxPLer().setTextColor(numZDWsfFRp.intValue());
            }
        }
        if (this.xINpNt2d) {
            return;
        }
        holder.n84TFkA9().setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.Kb9URZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QwG7ExJ.rjljd6i(this.njNibPNp, i10, view);
            }
        });
    }
}
