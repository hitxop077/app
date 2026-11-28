package Uo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.upi.databinding.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst extends RecyclerView.GU39Hcg {
    public int njNibPNp;
    public final Function1 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final RNKsLmd njNibPNp;
        public final /* synthetic */ AAnYcst vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(AAnYcst aAnYcst, RNKsLmd binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = aAnYcst;
            this.njNibPNp = binding;
        }

        public static final void bsO5Vo(MY3jR mY3jR, AAnYcst aAnYcst, View view) {
            if (mY3jR.getAdapterPosition() == aAnYcst.njNibPNp) {
                return;
            }
            int i10 = aAnYcst.njNibPNp;
            aAnYcst.njNibPNp = mY3jR.getAdapterPosition();
            aAnYcst.notifyItemChanged(i10);
            aAnYcst.notifyItemChanged(aAnYcst.njNibPNp);
            aAnYcst.vo5p9AUA.invoke(Integer.valueOf(aAnYcst.njNibPNp));
        }

        public final void bind() {
            if (getAdapterPosition() == this.vo5p9AUA.njNibPNp) {
                this.njNibPNp.gmzPK.setCardBackgroundColor(ExtensionsKt.ceTXybVl("#00aced"));
                this.njNibPNp.vo5p9AUA.setTextColor(-1);
            } else {
                this.njNibPNp.vo5p9AUA.setTextColor(ExtensionsKt.ceTXybVl("#1d252d"));
                this.njNibPNp.gmzPK.setCardBackgroundColor(-1);
            }
            this.njNibPNp.vo5p9AUA.setText(String.valueOf(getAdapterPosition() + 1));
            ConstraintLayout root = this.njNibPNp.getRoot();
            final AAnYcst aAnYcst = this.vo5p9AUA;
            root.setOnClickListener(new View.OnClickListener() { // from class: Uo.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AAnYcst.MY3jR.bsO5Vo(this.njNibPNp, aAnYcst, view);
                }
            });
        }
    }

    public AAnYcst(int i10, Function1 dayClickListener) {
        Intrinsics.checkNotNullParameter(dayClickListener, "dayClickListener");
        this.njNibPNp = i10;
        this.vo5p9AUA = dayClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return 16;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        RNKsLmd rNKsLmdELbhX59K = RNKsLmd.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(rNKsLmdELbhX59K, "inflate(...)");
        return new MY3jR(this, rNKsLmdELbhX59K);
    }
}
