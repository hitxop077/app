package net.one97.paytm.vipcashback.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.TransactionsItem;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class VVpVRy extends AAnYcst {
    public final Context i2VlO;
    public final ArrayList zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final TextView gmzPK;
        public final TextView njNibPNp;
        public final TextView vo5p9AUA;
        public final /* synthetic */ VVpVRy xINpNt2d;
        public final TextView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(VVpVRy vVpVRy, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.xINpNt2d = vVpVRy;
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.tv_amount);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.njNibPNp = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(Mp.W7Cnq5.tv_date);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(Mp.W7Cnq5.tv_mobile_no);
            Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            this.gmzPK = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(Mp.W7Cnq5.tv_status);
            Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
            this.zYD7SXW6 = (TextView) viewFindViewById4;
        }

        public final TextView bsO5Vo() {
            return this.vo5p9AUA;
        }

        public final TextView c1pvtY() {
            return this.zYD7SXW6;
        }

        public final TextView n84TFkA9() {
            return this.njNibPNp;
        }

        public final TextView sMxPLer() {
            return this.gmzPK;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VVpVRy(Context context, RecyclerView recyclerView, ArrayList mArrayList) {
        super(recyclerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(mArrayList, "mArrayList");
        this.i2VlO = context;
        this.zigsCJW = mArrayList;
    }

    @Override // net.one97.paytm.vipcashback.adapter.AAnYcst
    public RecyclerView.GMtmhHQ c1pvtY(ViewGroup viewGroup, int i10) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(Mp.GU39Hcg.merchant_transaction_item, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(this, viewInflate);
    }

    @Override // net.one97.paytm.vipcashback.adapter.AAnYcst
    public int mTWLV() {
        return this.zigsCJW.size();
    }

    @Override // net.one97.paytm.vipcashback.adapter.AAnYcst
    public int rJCQt16(int i10) {
        return 0;
    }

    @Override // net.one97.paytm.vipcashback.adapter.AAnYcst
    public void sMxPLer(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        MY3jR mY3jR = (MY3jR) holder;
        Object obj = this.zigsCJW.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        TransactionsItem transactionsItem = (TransactionsItem) obj;
        mY3jR.n84TFkA9().setText("₹" + transactionsItem.getTransactionAmount());
        mY3jR.bsO5Vo().setText(StringsKt.replace$default(StringsKt.replace$default(CommonMethods.eszJ2B0a.myMyVU(transactionsItem.getTransactionTime(), p497q7.SFMiYa.METRO_MUMBAI_ORDER_STATUS_DATE_FORMAT), "am", "AM", false, 4, (Object) null), "pm", "PM", false, 4, (Object) null));
        mY3jR.sMxPLer().setText(transactionsItem.getUserMobileNo());
        if (!StringsKt.equals(Zp.RFQ3AA8.Bv3FS.eszJ2B0a.eszJ2B0a(), transactionsItem.getStatus(), true)) {
            mY3jR.c1pvtY().setVisibility(8);
        } else {
            mY3jR.c1pvtY().setText(transactionsItem.getStatus());
            mY3jR.c1pvtY().setVisibility(0);
        }
    }

    public final void wtGiK9b(ArrayList newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        this.zigsCJW.addAll(newData);
        notifyDataSetChanged();
    }
}
