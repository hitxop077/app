package Po;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upi.databinding.ItemViewKnowMoreBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class JQAVH extends RecyclerView.GU39Hcg {
    public ArrayList njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends MY3jR {
        public ItemViewKnowMoreBinding gmzPK;
        public final /* synthetic */ JQAVH zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(JQAVH jqavh, ItemViewKnowMoreBinding itemView) {
            super(jqavh, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zYD7SXW6 = jqavh;
            this.gmzPK = itemView;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RecyclerView.GMtmhHQ {
        public VI3TfJlk njNibPNp;
        public final /* synthetic */ JQAVH vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(JQAVH jqavh, VI3TfJlk baseItemViewBinding) {
            super(baseItemViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(baseItemViewBinding, "baseItemViewBinding");
            this.vo5p9AUA = jqavh;
            this.njNibPNp = baseItemViewBinding;
        }

        public void n84TFkA9(So.XbU7b itemData) {
            Intrinsics.checkNotNullParameter(itemData, "itemData");
            this.njNibPNp.setVariable(net.one97.paytm.upi.AAnYcst.rjljd6i, itemData);
            this.njNibPNp.executePendingBindings();
        }
    }

    public /* synthetic */ JQAVH(ArrayList arrayList, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new ArrayList() : arrayList);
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
            ((MY3jR) holder).n84TFkA9((So.XbU7b) obj);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemViewKnowMoreBinding itemViewKnowMoreBindingInflate = ItemViewKnowMoreBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemViewKnowMoreBindingInflate, "inflate(...)");
        return new AAnYcst(this, itemViewKnowMoreBindingInflate);
    }

    public final void rjljd6i(ArrayList itemsList) {
        Intrinsics.checkNotNullParameter(itemsList, "itemsList");
        this.njNibPNp.clear();
        this.njNibPNp.addAll(itemsList);
        notifyItemRangeInserted(0, itemsList.size());
    }

    public JQAVH(ArrayList listOfKnowMoreItemsModel) {
        Intrinsics.checkNotNullParameter(listOfKnowMoreItemsModel, "listOfKnowMoreItemsModel");
        this.njNibPNp = listOfKnowMoreItemsModel;
    }
}
