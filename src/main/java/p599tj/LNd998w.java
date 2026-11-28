package p599tj;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p363lp.GU39Hcg;
import p363lp.RFQ3AA8;
import p394mp.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w extends RecyclerView.GU39Hcg {
    public List njNibPNp;
    public final MY3jR vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final Bv3FS njNibPNp;
        public final /* synthetic */ LNd998w vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(final LNd998w lNd998w, Bv3FS binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = lNd998w;
            this.njNibPNp = binding;
            binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: tj.N1vNRFSd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LNd998w.AAnYcst.bsO5Vo(lNd998w, this, view);
                }
            });
        }

        public static final void bsO5Vo(LNd998w lNd998w, AAnYcst aAnYcst, View view) {
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) lNd998w.njNibPNp.get(aAnYcst.getLayoutPosition());
            if (StringsKt.equals$default(c1889MY3jR.accountProvider, aAnYcst.njNibPNp.vo5p9AUA.getContext().getString(GU39Hcg.upi_others), false, 2, null)) {
                lNd998w.vo5p9AUA.cOkM2();
            } else if (StringsKt.equals$default(c1889MY3jR.accountProvider, aAnYcst.njNibPNp.getRoot().getContext().getString(GU39Hcg.upi_view_all_banks), false, 2, null)) {
                lNd998w.vo5p9AUA.rjEcYLh();
            } else {
                lNd998w.vo5p9AUA.zJbzlQN(aAnYcst.getLayoutPosition(), c1889MY3jR);
            }
        }

        public final void sMxPLer(int i10, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR bankProvider) {
            Intrinsics.checkNotNullParameter(bankProvider, "bankProvider");
            if (StringsKt.equals$default(bankProvider.accountProvider, this.njNibPNp.vo5p9AUA.getContext().getString(GU39Hcg.upi_others), false, 2, null)) {
                this.njNibPNp.vo5p9AUA.setImageResource(p363lp.LNd998w.upi_other_bank);
                this.njNibPNp.vo5p9AUA.setPadding(24, 0, 24, 0);
            } else if (StringsKt.equals$default(bankProvider.accountProvider, this.njNibPNp.getRoot().getContext().getString(GU39Hcg.upi_view_all_banks), false, 2, null)) {
                int dimensionPixelOffset = this.njNibPNp.vo5p9AUA.getContext().getResources().getDimensionPixelOffset(RFQ3AA8.dimen_16dp);
                this.njNibPNp.vo5p9AUA.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
                this.njNibPNp.vo5p9AUA.setImageResource(p363lp.LNd998w.ic_search_viewall);
            } else if (TextUtils.isEmpty(bankProvider.bankLogoUrl)) {
                this.njNibPNp.vo5p9AUA.setImageResource(p363lp.LNd998w.ic_mt_default_bank);
            } else {
                VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                Context context = this.njNibPNp.vo5p9AUA.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).bJd1xA("TPAP_UPI", "/mt_p2p_bank_ac_transfer"), bankProvider.bankLogoUrl, null, 2, null);
                int i11 = p363lp.LNd998w.ic_mt_default_bank;
                VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i11)).zPJpxWz(Integer.valueOf(i11)), this.njNibPNp.vo5p9AUA, null, 2, null);
            }
            this.njNibPNp.gmzPK.setText(bankProvider.accountProvider);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void cOkM2();

        void rjEcYLh();

        void zJbzlQN(int i10, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR);
    }

    public LNd998w(List list, MY3jR listener) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = list;
        this.vo5p9AUA = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Bv3FS bv3FSELbhX59K = Bv3FS.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(bv3FSELbhX59K, "inflate(...)");
        return new AAnYcst(this, bv3FSELbhX59K);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i10 == -1 || i10 >= this.njNibPNp.size()) {
            return;
        }
        holder.sMxPLer(i10, (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) this.njNibPNp.get(i10));
    }
}
