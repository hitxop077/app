package Eo;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upi.SFMiYa;
import net.one97.paytm.upi.databinding.AddBankItemUpiMandateProfileAccountBinding;
import net.one97.paytm.upi.databinding.ItemUpiMandateProfileAccountBinding;
import net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.MandateConfirmationViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR extends RecyclerView.GU39Hcg {
    public final ArrayList njNibPNp;
    public MandateConfirmationViewModel vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RFQ3AA8 {
        public final ItemUpiMandateProfileAccountBinding gmzPK;
        public final /* synthetic */ MY3jR zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(MY3jR mY3jR, ItemUpiMandateProfileAccountBinding binding) {
            super(mY3jR, binding);
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.zYD7SXW6 = mY3jR;
            this.gmzPK = binding;
        }

        @Override // Eo.MY3jR.RFQ3AA8
        public void n84TFkA9(Go.RFQ3AA8 bankAccountItemViewModel) {
            Intrinsics.checkNotNullParameter(bankAccountItemViewModel, "bankAccountItemViewModel");
            this.gmzPK.setUiData((Go.AAnYcst) bankAccountItemViewModel);
            this.gmzPK.setViewModel(this.zYD7SXW6.vo5p9AUA);
            super.n84TFkA9(bankAccountItemViewModel);
        }
    }

    /* JADX INFO: renamed from: Eo.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C0037MY3jR extends RFQ3AA8 {
        public final AddBankItemUpiMandateProfileAccountBinding gmzPK;
        public final /* synthetic */ MY3jR zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0037MY3jR(MY3jR mY3jR, AddBankItemUpiMandateProfileAccountBinding binding) {
            super(mY3jR, binding);
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.zYD7SXW6 = mY3jR;
            this.gmzPK = binding;
        }

        @Override // Eo.MY3jR.RFQ3AA8
        public void n84TFkA9(Go.RFQ3AA8 bankAccountItemViewModel) {
            Intrinsics.checkNotNullParameter(bankAccountItemViewModel, "bankAccountItemViewModel");
            this.gmzPK.setUiData((Go.MY3jR) bankAccountItemViewModel);
            this.gmzPK.setViewModel(this.zYD7SXW6.vo5p9AUA);
            super.n84TFkA9(bankAccountItemViewModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final VI3TfJlk njNibPNp;
        public final /* synthetic */ MY3jR vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(MY3jR mY3jR, VI3TfJlk binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = mY3jR;
            this.njNibPNp = binding;
        }

        public void n84TFkA9(Go.RFQ3AA8 bankAccountItemViewModel) {
            Intrinsics.checkNotNullParameter(bankAccountItemViewModel, "bankAccountItemViewModel");
            this.njNibPNp.executePendingBindings();
        }
    }

    public MY3jR(ArrayList banksList, MandateConfirmationViewModel viewModel) {
        Intrinsics.checkNotNullParameter(banksList, "banksList");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.njNibPNp = banksList;
        this.vo5p9AUA = viewModel;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        Go.RFQ3AA8 rfq3aa8 = (Go.RFQ3AA8) this.njNibPNp.get(i10);
        if (rfq3aa8 instanceof Go.AAnYcst) {
            return SFMiYa.item_upi_mandate_profile_account;
        }
        return rfq3aa8 instanceof Go.MY3jR ? SFMiYa.add_bank_item_upi_mandate_profile_account : SFMiYa.add_bank_item_upi_mandate_profile_account;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof AAnYcst) {
            Object obj = this.njNibPNp.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((AAnYcst) holder).n84TFkA9((Go.RFQ3AA8) obj);
        } else if (holder instanceof C0037MY3jR) {
            Object obj2 = this.njNibPNp.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            ((C0037MY3jR) holder).n84TFkA9((Go.RFQ3AA8) obj2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == SFMiYa.item_upi_mandate_profile_account) {
            ItemUpiMandateProfileAccountBinding itemUpiMandateProfileAccountBindingInflate = ItemUpiMandateProfileAccountBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(itemUpiMandateProfileAccountBindingInflate, "inflate(...)");
            return new AAnYcst(this, itemUpiMandateProfileAccountBindingInflate);
        }
        if (i10 == SFMiYa.add_bank_item_upi_mandate_profile_account) {
            AddBankItemUpiMandateProfileAccountBinding addBankItemUpiMandateProfileAccountBindingInflate = AddBankItemUpiMandateProfileAccountBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(addBankItemUpiMandateProfileAccountBindingInflate, "inflate(...)");
            return new C0037MY3jR(this, addBankItemUpiMandateProfileAccountBindingInflate);
        }
        ItemUpiMandateProfileAccountBinding itemUpiMandateProfileAccountBindingInflate2 = ItemUpiMandateProfileAccountBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemUpiMandateProfileAccountBindingInflate2, "inflate(...)");
        return new AAnYcst(this, itemUpiMandateProfileAccountBindingInflate2);
    }

    public final void q1ORKN(Go.AAnYcst bankAccountItemViewUIModel, boolean z10) {
        Intrinsics.checkNotNullParameter(bankAccountItemViewUIModel, "bankAccountItemViewUIModel");
    }

    public final void qLLw0g(Go.RFQ3AA8 bankAccountItemViewModel) {
        Intrinsics.checkNotNullParameter(bankAccountItemViewModel, "bankAccountItemViewModel");
        int iIndexOf = this.njNibPNp.indexOf(bankAccountItemViewModel);
        ArrayList arrayList = this.njNibPNp;
        ArrayList<Go.RFQ3AA8> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Go.RFQ3AA8) obj).eszJ2B0a()) {
                arrayList2.add(obj);
            }
        }
        for (Go.RFQ3AA8 rfq3aa8 : arrayList2) {
            rfq3aa8.aXYSYCVY(false);
            notifyItemChanged(this.njNibPNp.indexOf(rfq3aa8));
        }
        if (iIndexOf != -1) {
            ((Go.RFQ3AA8) this.njNibPNp.get(iIndexOf)).aXYSYCVY(true);
            notifyItemChanged(iIndexOf);
        }
    }

    public final void uTIfLNK0(Go.AAnYcst bankAccountItemViewUIModel) {
        Intrinsics.checkNotNullParameter(bankAccountItemViewUIModel, "bankAccountItemViewUIModel");
    }

    public final void zPJpxWz(List list) {
        List list2 = list;
        if (list2 == null || list2.isEmpty() || list == null) {
            return;
        }
        this.njNibPNp.clear();
        this.njNibPNp.addAll(list);
        notifyDataSetChanged();
    }
}
