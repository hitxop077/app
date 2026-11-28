package com.paytmbank.walletnew;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.ExtendedTxnInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Q8PMSc extends RecyclerView.GU39Hcg {
    public ArrayList njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ Q8PMSc gmzPK;
        public final TextView njNibPNp;
        public final TextView vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Q8PMSc q8PMSc, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.gmzPK = q8PMSc;
            this.njNibPNp = (TextView) itemView.findViewById(IN53Wicu.gvIdTV);
            this.vo5p9AUA = (TextView) itemView.findViewById(IN53Wicu.amountTV);
        }

        public final void bsO5Vo(ExtendedTxnInfo extendedTxnInfo) {
            Intrinsics.checkNotNullParameter(extendedTxnInfo, "extendedTxnInfo");
            String str = this.itemView.getContext().getString(KOcix7AQ.wallet_passbook_rs) + n84TFkA9(extendedTxnInfo.getAmount());
            this.njNibPNp.setText(extendedTxnInfo.getWalletId());
            this.vo5p9AUA.setText(str);
        }

        public final String n84TFkA9(double d10) {
            String strJdF33N = p497q7.Lx1jI.jdF33N(d10, d10 % ((double) 1) == 0.0d ? "##,##,##,##,###.##" : "##,##,##,##,###.00");
            Intrinsics.checkNotNullExpressionValue(strJdF33N, "formatNumber(...)");
            return strJdF33N;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        ArrayList arrayList = this.njNibPNp;
        if (arrayList == null) {
            return 0;
        }
        Intrinsics.checkNotNull(arrayList);
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(UpCEL.wallet_pass_gv_list_item, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(this, viewInflate);
    }

    public final void rjljd6i(ArrayList arrayList) {
        this.njNibPNp = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ArrayList arrayList = this.njNibPNp;
        Intrinsics.checkNotNull(arrayList);
        Object obj = arrayList.get(i10);
        Intrinsics.checkNotNull(obj);
        holder.bsO5Vo((ExtendedTxnInfo) obj);
    }
}
