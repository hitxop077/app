package Yo;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upi.databinding.ItemViewMandateStatusDetailBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR extends RecyclerView.GU39Hcg {
    public final ArrayList njNibPNp;
    public final AAnYcst vo5p9AUA;

    /* JADX INFO: renamed from: Yo.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C0247MY3jR extends RecyclerView.GMtmhHQ {
        public final ItemViewMandateStatusDetailBinding njNibPNp;
        public final /* synthetic */ MY3jR vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0247MY3jR(MY3jR mY3jR, ItemViewMandateStatusDetailBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = mY3jR;
            this.njNibPNp = binding;
        }

        public final void n84TFkA9(Zo.AAnYcst mandateStatusItemViewUiModel) {
            Intrinsics.checkNotNullParameter(mandateStatusItemViewUiModel, "mandateStatusItemViewUiModel");
            this.njNibPNp.setUiData(mandateStatusItemViewUiModel);
            this.njNibPNp.setCallback(this.vo5p9AUA.vo5p9AUA);
            this.njNibPNp.executePendingBindings();
        }
    }

    public MY3jR(ArrayList list, AAnYcst callback) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.njNibPNp = list;
        this.vo5p9AUA = callback;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    public final void q1ORKN(ArrayList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.njNibPNp.clear();
        this.njNibPNp.addAll(list);
        notifyItemRangeInserted(0, list.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public C0247MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemViewMandateStatusDetailBinding itemViewMandateStatusDetailBindingInflate = ItemViewMandateStatusDetailBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemViewMandateStatusDetailBindingInflate, "inflate(...)");
        return new C0247MY3jR(this, itemViewMandateStatusDetailBindingInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0247MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.njNibPNp.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        holder.n84TFkA9((Zo.AAnYcst) obj);
    }
}
