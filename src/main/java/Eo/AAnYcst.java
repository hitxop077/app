package Eo;

import Go.N1vNRFSd;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upi.databinding.ItemViewMandateDetailBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst extends RecyclerView.GU39Hcg {
    public final ArrayList njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final ItemViewMandateDetailBinding njNibPNp;
        public final /* synthetic */ AAnYcst vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(AAnYcst aAnYcst, ItemViewMandateDetailBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = aAnYcst;
            this.njNibPNp = binding;
        }

        public final void n84TFkA9(N1vNRFSd mandateViewDetailUiModel) {
            Intrinsics.checkNotNullParameter(mandateViewDetailUiModel, "mandateViewDetailUiModel");
            this.njNibPNp.setUiData(mandateViewDetailUiModel);
            this.njNibPNp.executePendingBindings();
        }
    }

    public AAnYcst(ArrayList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.njNibPNp = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    public final void qLLw0g(ArrayList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.njNibPNp.clear();
        this.njNibPNp.addAll(list);
        notifyItemRangeInserted(0, list.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.njNibPNp.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        holder.n84TFkA9((N1vNRFSd) obj);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemViewMandateDetailBinding itemViewMandateDetailBindingInflate = ItemViewMandateDetailBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemViewMandateDetailBindingInflate, "inflate(...)");
        return new MY3jR(this, itemViewMandateDetailBindingInflate);
    }
}
