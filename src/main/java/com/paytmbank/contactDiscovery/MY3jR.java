package com.paytmbank.contactDiscovery;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p072c8.CWlPQz9u;
import p072c8.PxxW8Q1;
import p072c8.QLaNltKD;
import p072c8.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR extends RecyclerView.GU39Hcg {
    public boolean fdmP9GD;
    public Context gmzPK;
    public List njNibPNp;
    public View pz7TsV;
    public boolean vo5p9AUA;
    public JQAVH vskcqLTQ;
    public boolean xINpNt2d;
    public JQAVH.MY3jR zYD7SXW6;

    /* JADX INFO: renamed from: com.paytmbank.contactDiscovery.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C1265MY3jR extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ MY3jR gmzPK;
        public final RecyclerView njNibPNp;
        public final TextView vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1265MY3jR(MY3jR mY3jR, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.gmzPK = mY3jR;
            View viewFindViewById = itemView.findViewById(QLaNltKD.rvPayAgainInner);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (RecyclerView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(QLaNltKD.tvPayAgainTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById2;
        }

        public final TextView bsO5Vo() {
            return this.vo5p9AUA;
        }

        public final RecyclerView n84TFkA9() {
            return this.njNibPNp;
        }
    }

    public MY3jR(List payAgainItems, boolean z10, Context context, JQAVH.MY3jR mY3jR, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(payAgainItems, "payAgainItems");
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = payAgainItems;
        this.vo5p9AUA = z10;
        this.gmzPK = context;
        this.zYD7SXW6 = mY3jR;
        this.xINpNt2d = z11;
        this.fdmP9GD = z12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return 1;
    }

    public final void jAM6dcNA(boolean z10) {
        this.xINpNt2d = z10;
    }

    public final void mTWLV(boolean z10, boolean z11) {
        TextView textView;
        TextView textView2;
        if (z11) {
            this.vo5p9AUA = false;
        } else {
            this.vo5p9AUA = true;
        }
        this.fdmP9GD = z10;
        if (z10 || this.njNibPNp.isEmpty()) {
            View view = this.pz7TsV;
            if (view != null && (textView = (TextView) view.findViewById(QLaNltKD.tvPayAgainTitle)) != null) {
                textView.setVisibility(8);
            }
        } else {
            View view2 = this.pz7TsV;
            if (view2 != null && (textView2 = (TextView) view2.findViewById(QLaNltKD.tvPayAgainTitle)) != null) {
                textView2.setVisibility(0);
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: oyaOvpOs, reason: merged with bridge method [inline-methods] */
    public C1265MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.pz7TsV = LayoutInflater.from(parent.getContext()).inflate(YcaGN.item_pay_again_header, parent, false);
        View view = this.pz7TsV;
        Intrinsics.checkNotNull(view);
        return new C1265MY3jR(this, view);
    }

    public final void q1ORKN(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.njNibPNp = list;
    }

    public final void qLLw0g(JQAVH.MY3jR mY3jR) {
        this.zYD7SXW6 = mY3jR;
    }

    public final void rJCQt16(boolean z10) {
        this.vo5p9AUA = z10;
    }

    public final JQAVH rjljd6i() {
        return this.vskcqLTQ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C1265MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List listAXYSYCVY = HicDZW.eszJ2B0a.aXYSYCVY(this.njNibPNp);
        if (this.vo5p9AUA) {
            holder.n84TFkA9().setLayoutManager(new GridLayoutManager(holder.itemView.getContext(), 4));
            if (this.fdmP9GD || listAXYSYCVY.isEmpty()) {
                PxxW8Q1.osx7Pl0E(holder.bsO5Vo());
            } else {
                holder.bsO5Vo().setText(this.gmzPK.getString(CWlPQz9u.bank_contact_pay_again));
                PxxW8Q1.oZ7qYn(holder.bsO5Vo(), false, 1, null);
            }
        } else {
            holder.n84TFkA9().setLayoutManager(new LinearLayoutManager(holder.itemView.getContext(), 1, false));
            if (listAXYSYCVY.isEmpty() || this.fdmP9GD) {
                PxxW8Q1.osx7Pl0E(holder.bsO5Vo());
            } else {
                holder.bsO5Vo().setText(this.gmzPK.getString(CWlPQz9u.bank_contact_recents));
                PxxW8Q1.oZ7qYn(holder.bsO5Vo(), false, 1, null);
            }
        }
        this.vskcqLTQ = new JQAVH(this.gmzPK, CollectionsKt.toMutableList((Collection) listAXYSYCVY), this.zYD7SXW6, this.xINpNt2d);
        holder.n84TFkA9().setAdapter(this.vskcqLTQ);
    }

    public final void uTIfLNK0(boolean z10) {
        this.fdmP9GD = z10;
    }

    public final void zPJpxWz(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.gmzPK = context;
    }
}
