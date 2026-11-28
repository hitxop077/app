package Oe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.common.util.UpiCircularImageView;
import net.one97.paytm.upi.transaction.common.models.BlockedUserItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w extends RecyclerView.GU39Hcg {
    public ArrayList njNibPNp;
    public Le.AAnYcst vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final net.one97.paytm.moneytransfer.databinding.RFQ3AA8 njNibPNp;
        public final /* synthetic */ LNd998w vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(final LNd998w lNd998w, net.one97.paytm.moneytransfer.databinding.RFQ3AA8 binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = lNd998w;
            this.njNibPNp = binding;
            binding.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: Oe.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LNd998w.MY3jR.bsO5Vo(this.njNibPNp, lNd998w, view);
                }
            });
        }

        public static final void bsO5Vo(MY3jR mY3jR, LNd998w lNd998w, View view) {
            if (mY3jR.getLayoutPosition() == -1 || mY3jR.getLayoutPosition() >= lNd998w.rjljd6i().size()) {
                return;
            }
            Le.AAnYcst aAnYcstZPJpxWz = lNd998w.zPJpxWz();
            Object obj = lNd998w.rjljd6i().get(mY3jR.getLayoutPosition());
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            aAnYcstZPJpxWz.oG3PNj((BlockedUserItem) obj);
        }

        public final void sMxPLer(BlockedUserItem blockedUserItem, int i10) {
            Intrinsics.checkNotNullParameter(blockedUserItem, "blockedUserItem");
            this.njNibPNp.zigsCJW.setText(ZKBAd.dUI84(blockedUserItem.getPayeeName()));
            this.njNibPNp.ca3iT.setText(blockedUserItem.getPayeeVPA());
            if (blockedUserItem.getDate() != null) {
                this.njNibPNp.i2VlO.setText(this.itemView.getContext().getResources().getString(XR9Xco.format_blocked_on, blockedUserItem.getDate()));
            }
            int i11 = i10 % 10;
            int i12 = Je.GU39Hcg.rjljd6i()[0];
            if (i11 < Je.GU39Hcg.rjljd6i().length) {
                i12 = Je.GU39Hcg.rjljd6i()[i11];
            }
            UpiCircularImageView receiverIv = this.njNibPNp.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(receiverIv, "receiverIv");
            Je.AAnYcst.eszJ2B0a(receiverIv, null, blockedUserItem.getPayeeName(), this.njNibPNp.vskcqLTQ, Integer.valueOf(i12));
        }
    }

    public LNd998w(ArrayList blockedUsersList, Le.AAnYcst unBlockCommonListeners) {
        Intrinsics.checkNotNullParameter(blockedUsersList, "blockedUsersList");
        Intrinsics.checkNotNullParameter(unBlockCommonListeners, "unBlockCommonListeners");
        this.njNibPNp = blockedUsersList;
        this.vo5p9AUA = unBlockCommonListeners;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof MY3jR) {
            Object obj = this.njNibPNp.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((MY3jR) holder).sMxPLer((BlockedUserItem) obj, i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        net.one97.paytm.moneytransfer.databinding.RFQ3AA8 rfq3aa8ELbhX59K = net.one97.paytm.moneytransfer.databinding.RFQ3AA8.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(rfq3aa8ELbhX59K, "inflate(...)");
        return new MY3jR(this, rfq3aa8ELbhX59K);
    }

    public final void q1ORKN(ArrayList blockRequest) {
        Intrinsics.checkNotNullParameter(blockRequest, "blockRequest");
        int size = this.njNibPNp.size();
        this.njNibPNp.clear();
        if (size != 0) {
            notifyItemRangeRemoved(0, size);
        }
        this.njNibPNp.addAll(blockRequest);
        notifyItemRangeInserted(0, blockRequest.size());
    }

    public final void qLLw0g(BlockedUserItem blockedUserItem) {
        ArrayList arrayList = this.njNibPNp;
        if (arrayList == null || arrayList.isEmpty() || blockedUserItem == null) {
            return;
        }
        ArrayList arrayList2 = this.njNibPNp;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (Intrinsics.areEqual(((BlockedUserItem) obj).getPayeeVPA(), blockedUserItem.getPayeeVPA())) {
                arrayList3.add(obj);
            }
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            int iIndexOf = this.njNibPNp.indexOf((BlockedUserItem) it2.next());
            if (iIndexOf != -1) {
                this.njNibPNp.remove(iIndexOf);
                notifyItemRemoved(iIndexOf);
            }
        }
    }

    public final ArrayList rjljd6i() {
        return this.njNibPNp;
    }

    public final Le.AAnYcst zPJpxWz() {
        return this.vo5p9AUA;
    }
}
