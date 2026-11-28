package Uo;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.upi.databinding.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Lx1jI extends RecyclerView.GU39Hcg {
    public final int njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final RNKsLmd njNibPNp;
        public final /* synthetic */ Lx1jI vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Lx1jI lx1jI, RNKsLmd binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = lx1jI;
            this.njNibPNp = binding;
        }

        public final void bind() {
            if (getAdapterPosition() == this.vo5p9AUA.njNibPNp || (getAdapterPosition() == 14 && this.vo5p9AUA.njNibPNp == 15)) {
                this.njNibPNp.gmzPK.setCardBackgroundColor(ExtensionsKt.ceTXybVl("#00aced"));
                this.njNibPNp.vo5p9AUA.setTextColor(-1);
            } else {
                this.njNibPNp.vo5p9AUA.setTextColor(ExtensionsKt.ceTXybVl("#1d252d"));
                this.njNibPNp.gmzPK.setCardBackgroundColor(-1);
            }
            this.njNibPNp.vo5p9AUA.setText(String.valueOf(getAdapterPosition() + 1));
        }
    }

    public Lx1jI(int i10) {
        this.njNibPNp = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return 15;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        RNKsLmd rNKsLmdELbhX59K = RNKsLmd.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(rNKsLmdELbhX59K, "inflate(...)");
        return new MY3jR(this, rNKsLmdELbhX59K);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind();
    }
}
