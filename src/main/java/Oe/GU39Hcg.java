package Oe;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.common.widgets.CircularImageView;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.databinding.JmXmcSi;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class GU39Hcg extends RecyclerView.GU39Hcg {
    public ArrayList njNibPNp;
    public Le.AAnYcst vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final JmXmcSi njNibPNp;
        public final /* synthetic */ GU39Hcg vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(final GU39Hcg gU39Hcg, JmXmcSi binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = gU39Hcg;
            this.njNibPNp = binding;
            binding.zigsCJW.setOnClickListener(new View.OnClickListener() { // from class: Oe.N1vNRFSd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GU39Hcg.MY3jR.c1pvtY(gU39Hcg, this, view);
                }
            });
            binding.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: Oe.XbU7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GU39Hcg.MY3jR.eImdmIyv(this.njNibPNp, gU39Hcg, view);
                }
            });
            binding.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: Oe.W7Cnq5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GU39Hcg.MY3jR.mK94T(this.njNibPNp, gU39Hcg, view);
                }
            });
        }

        public static final void c1pvtY(GU39Hcg gU39Hcg, MY3jR mY3jR, View view) {
            Le.AAnYcst aAnYcstRjljd6i = gU39Hcg.rjljd6i();
            Object obj = gU39Hcg.zPJpxWz().get(mY3jR.getLayoutPosition());
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            aAnYcstRjljd6i.zY0gbzI((QChIE25g) obj);
        }

        public static final void eImdmIyv(MY3jR mY3jR, GU39Hcg gU39Hcg, View view) {
            if (mY3jR.getLayoutPosition() == -1 || mY3jR.getLayoutPosition() >= gU39Hcg.zPJpxWz().size()) {
                return;
            }
            Le.AAnYcst aAnYcstRjljd6i = gU39Hcg.rjljd6i();
            Object obj = gU39Hcg.zPJpxWz().get(mY3jR.getLayoutPosition());
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            aAnYcstRjljd6i.lfkSI((QChIE25g) obj);
        }

        public static final void mK94T(MY3jR mY3jR, GU39Hcg gU39Hcg, View view) {
            if (mY3jR.getLayoutPosition() == -1 || mY3jR.getLayoutPosition() >= gU39Hcg.zPJpxWz().size()) {
                return;
            }
            Le.AAnYcst aAnYcstRjljd6i = gU39Hcg.rjljd6i();
            Object obj = gU39Hcg.zPJpxWz().get(mY3jR.getLayoutPosition());
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            aAnYcstRjljd6i.pWVfDNv((QChIE25g) obj);
        }

        public final void eTQUrp(QChIE25g upiPendingRequestModel, int i10) {
            String strDUI84;
            Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
            TextView textView = this.njNibPNp.ytgMq;
            String payeeName = upiPendingRequestModel.getPayeeName();
            if (payeeName == null || (strDUI84 = ZKBAd.dUI84(payeeName)) == null) {
                strDUI84 = "";
            }
            textView.setText(strDUI84);
            TextView tvUsername = this.njNibPNp.ytgMq;
            Intrinsics.checkNotNullExpressionValue(tvUsername, "tvUsername");
            ExtensionsKt.mTWLV(tvUsername, this.itemView.getContext().getResources().getString(XR9Xco.mt_accessibility_payee_name), upiPendingRequestModel.getPayeeName());
            TextView textView2 = this.njNibPNp.lw3QOa;
            String payeeVa = upiPendingRequestModel.getPayeeVa();
            textView2.setText(payeeVa != null ? payeeVa : "");
            String date = upiPendingRequestModel.getDate();
            if (date != null && !StringsKt.isBlank(date)) {
                this.njNibPNp.sRtu3PUY.setText(ZTkvew3.q1ORKN(upiPendingRequestModel.getDate()));
            }
            String expireAfter = upiPendingRequestModel.getExpireAfter();
            if (expireAfter != null && !StringsKt.isBlank(expireAfter)) {
                TextView textView3 = this.njNibPNp.cOkM2;
                Resources resources = this.itemView.getContext().getResources();
                int i11 = XR9Xco.upi_request_expires;
                textView3.setText(resources.getString(i11, ZTkvew3.qLLw0g(upiPendingRequestModel.getExpireAfter())));
                TextView tvExpireTime = this.njNibPNp.cOkM2;
                Intrinsics.checkNotNullExpressionValue(tvExpireTime, "tvExpireTime");
                ExtensionsKt.rJCQt16(tvExpireTime, null, this.itemView.getContext().getResources().getString(i11, ZTkvew3.qLLw0g(upiPendingRequestModel.getExpireAfter())), 1, null);
            }
            this.njNibPNp.xnFvJEz.setText(this.itemView.getContext().getResources().getString(XR9Xco.rupee_string, VVpVRy.ceTXybVl(upiPendingRequestModel.getAmount())));
            TextView tvAmount = this.njNibPNp.xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(tvAmount, "tvAmount");
            ExtensionsKt.rJCQt16(tvAmount, null, this.itemView.getContext().getResources().getString(XR9Xco.mt_accessibility_amount, VVpVRy.ceTXybVl(upiPendingRequestModel.getAmount())), 1, null);
            int i12 = i10 % 10;
            int i13 = Je.GU39Hcg.rjljd6i()[0];
            if (i12 < Je.GU39Hcg.rjljd6i().length) {
                i13 = Je.GU39Hcg.rjljd6i()[i12];
            }
            if (upiPendingRequestModel.getMandateDetails() == null) {
                ImageView ivMoreIcon = this.njNibPNp.zigsCJW;
                Intrinsics.checkNotNullExpressionValue(ivMoreIcon, "ivMoreIcon");
                ZKBAd.osx7Pl0E(ivMoreIcon);
            } else {
                ImageView ivMoreIcon2 = this.njNibPNp.zigsCJW;
                Intrinsics.checkNotNullExpressionValue(ivMoreIcon2, "ivMoreIcon");
                ZKBAd.eszJ2B0a(ivMoreIcon2);
            }
            CircularImageView receiverIv = this.njNibPNp.ca3iT;
            Intrinsics.checkNotNullExpressionValue(receiverIv, "receiverIv");
            net.one97.paytm.upi.common.util.N1vNRFSd.ivfTYNl(receiverIv, upiPendingRequestModel.getLogoUrl(), upiPendingRequestModel.getPayeeName(), this.njNibPNp.i2VlO, Integer.valueOf(i13));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    public final void mTWLV(ArrayList pendingRequests) {
        Intrinsics.checkNotNullParameter(pendingRequests, "pendingRequests");
        int size = this.njNibPNp.size();
        this.njNibPNp.clear();
        if (size != 0) {
            notifyItemRangeRemoved(0, size);
        }
        this.njNibPNp.addAll(pendingRequests);
        notifyItemRangeInserted(0, pendingRequests.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof MY3jR) {
            Object obj = this.njNibPNp.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((MY3jR) holder).eTQUrp((QChIE25g) obj, i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        JmXmcSi jmXmcSiELbhX59K = JmXmcSi.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(jmXmcSiELbhX59K, "inflate(...)");
        return new MY3jR(this, jmXmcSiELbhX59K);
    }

    public final void q1ORKN(QChIE25g qChIE25g) {
        int iIndexOf;
        ArrayList arrayList = this.njNibPNp;
        if (arrayList == null || arrayList.isEmpty() || qChIE25g == null || (iIndexOf = this.njNibPNp.indexOf(qChIE25g)) == -1) {
            return;
        }
        this.njNibPNp.remove(iIndexOf);
        notifyItemRemoved(iIndexOf);
    }

    public final void qLLw0g(QChIE25g qChIE25g) {
        ArrayList arrayList = this.njNibPNp;
        if (arrayList == null || arrayList.isEmpty() || qChIE25g == null) {
            return;
        }
        ArrayList arrayList2 = this.njNibPNp;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (Intrinsics.areEqual(((QChIE25g) obj).getPayeeVa(), qChIE25g.getPayeeVa())) {
                arrayList3.add(obj);
            }
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            int iIndexOf = this.njNibPNp.indexOf((QChIE25g) it2.next());
            if (iIndexOf != -1) {
                this.njNibPNp.remove(iIndexOf);
                notifyItemRemoved(iIndexOf);
            }
        }
    }

    public final Le.AAnYcst rjljd6i() {
        return this.vo5p9AUA;
    }

    public final void uTIfLNK0(String str) {
        ArrayList arrayList = this.njNibPNp;
        if (arrayList == null || arrayList.isEmpty() || str == null || StringsKt.isBlank(str)) {
            return;
        }
        ArrayList arrayList2 = this.njNibPNp;
        ArrayList<QChIE25g> arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            String txnId = ((QChIE25g) obj).getTxnId();
            Intrinsics.checkNotNull(str);
            if (txnId.equals(str)) {
                arrayList3.add(obj);
            }
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        for (QChIE25g qChIE25g : arrayList3) {
            int iIndexOf = this.njNibPNp.indexOf(qChIE25g);
            if (iIndexOf != -1) {
                this.njNibPNp.remove(qChIE25g);
                notifyItemRemoved(iIndexOf);
            }
        }
    }

    public final ArrayList zPJpxWz() {
        return this.njNibPNp;
    }

    public GU39Hcg(ArrayList arrayList, Le.AAnYcst paymentRequestCommonListeners) {
        Intrinsics.checkNotNullParameter(arrayList, vCeOCsg.OUeWbFyTtumNLx);
        Intrinsics.checkNotNullParameter(paymentRequestCommonListeners, "paymentRequestCommonListeners");
        this.njNibPNp = arrayList;
        this.vo5p9AUA = paymentRequestCommonListeners;
    }
}
