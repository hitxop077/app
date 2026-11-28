package Co;

import Mj.UpiSinglePspBankAccount;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.databinding.H8UuVVi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR extends RecyclerView.GU39Hcg {
    public final List njNibPNp;

    /* JADX INFO: renamed from: Co.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C0025MY3jR extends RecyclerView.GMtmhHQ {
        public final H8UuVVi njNibPNp;
        public final /* synthetic */ MY3jR vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0025MY3jR(MY3jR mY3jR, H8UuVVi binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = mY3jR;
            this.njNibPNp = binding;
        }

        public final void n84TFkA9(UpiSinglePspBankAccount upiPluginBankAccount) {
            Intrinsics.checkNotNullParameter(upiPluginBankAccount, "upiPluginBankAccount");
            this.njNibPNp.gmzPK.setText(upiPluginBankAccount.getBank() + ZTkvew3.eTQUrp(upiPluginBankAccount.getMaskedAccountNumber()));
            H8UuVVi h8UuVVi = this.njNibPNp;
            ZTkvew3.pXVfQS(h8UuVVi.vo5p9AUA, upiPluginBankAccount, h8UuVVi.getRoot().getContext(), "TPAP_UPI", "/Automatic_Payment_create_bottomsheet");
        }
    }

    public MY3jR(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.njNibPNp = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0025MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.n84TFkA9((UpiSinglePspBankAccount) this.njNibPNp.get(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public C0025MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        H8UuVVi h8UuVViELbhX59K = H8UuVVi.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(h8UuVViELbhX59K, "inflate(...)");
        return new C0025MY3jR(this, h8UuVViELbhX59K);
    }
}
