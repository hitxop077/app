package net.one97.paytm.nativesdk.savedCardProfile.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.databinding.SavedcardDeleteRvItemListBinding;
import net.one97.paytm.nativesdk.savedCardProfile.IMentionReasonToDeleteSaveCard;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0017\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u00017B)\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u00020\u00152\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R2\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R2\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0018\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001cR\"\u0010,\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0012\"\u0004\b/\u00100R\"\u00101\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010-\u001a\u0004\b2\u0010\u0012\"\u0004\b3\u00100R$\u00104\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001d\u001a\u0004\b5\u0010\u001f\"\u0004\b6\u0010!¨\u00068"}, d2 = {"Lnet/one97/paytm/nativesdk/savedCardProfile/adapter/DeleteSavedCardsReasonsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/paytm/nativesdk/savedCardProfile/adapter/DeleteSavedCardsReasonsAdapter$DeleteSavedCardsReasonsViewHolder;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "list", "Lnet/one97/paytm/nativesdk/savedCardProfile/IMentionReasonToDeleteSaveCard;", "iMentionReasonToDeleteSaveCard", "<init>", "(Ljava/util/ArrayList;Lnet/one97/paytm/nativesdk/savedCardProfile/IMentionReasonToDeleteSaveCard;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/paytm/nativesdk/savedCardProfile/adapter/DeleteSavedCardsReasonsAdapter$DeleteSavedCardsReasonsViewHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lnet/one97/paytm/nativesdk/savedCardProfile/adapter/DeleteSavedCardsReasonsAdapter$DeleteSavedCardsReasonsViewHolder;I)V", "Ljava/util/ArrayList;", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "Lnet/one97/paytm/nativesdk/savedCardProfile/IMentionReasonToDeleteSaveCard;", "getIMentionReasonToDeleteSaveCard", "()Lnet/one97/paytm/nativesdk/savedCardProfile/IMentionReasonToDeleteSaveCard;", "setIMentionReasonToDeleteSaveCard", "(Lnet/one97/paytm/nativesdk/savedCardProfile/IMentionReasonToDeleteSaveCard;)V", "Lnet/one97/paytm/nativesdk/databinding/SavedcardDeleteRvItemListBinding;", "binding", "Lnet/one97/paytm/nativesdk/databinding/SavedcardDeleteRvItemListBinding;", "getBinding", "()Lnet/one97/paytm/nativesdk/databinding/SavedcardDeleteRvItemListBinding;", "setBinding", "(Lnet/one97/paytm/nativesdk/databinding/SavedcardDeleteRvItemListBinding;)V", "reasonlist", "getReasonlist", "setReasonlist", "selectedIndex", "I", "getSelectedIndex", "setSelectedIndex", "(I)V", "lastIndex", "getLastIndex", "setLastIndex", "listener1", "getListener1", "setListener1", "DeleteSavedCardsReasonsViewHolder", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class DeleteSavedCardsReasonsAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    public SavedcardDeleteRvItemListBinding binding;
    private IMentionReasonToDeleteSaveCard iMentionReasonToDeleteSaveCard;
    private int lastIndex;
    private ArrayList<String> list;
    private IMentionReasonToDeleteSaveCard listener1;
    private ArrayList<String> reasonlist;
    private int selectedIndex;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/nativesdk/savedCardProfile/adapter/DeleteSavedCardsReasonsAdapter$DeleteSavedCardsReasonsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/paytm/nativesdk/databinding/SavedcardDeleteRvItemListBinding;", "binding", "<init>", "(Lnet/one97/paytm/nativesdk/savedCardProfile/adapter/DeleteSavedCardsReasonsAdapter;Lnet/one97/paytm/nativesdk/databinding/SavedcardDeleteRvItemListBinding;)V", "Landroid/widget/RadioButton;", "radioButton", "Landroid/widget/RadioButton;", "getRadioButton", "()Landroid/widget/RadioButton;", "setRadioButton", "(Landroid/widget/RadioButton;)V", "Landroid/view/View;", "belowItemView", "Landroid/view/View;", "getBelowItemView", "()Landroid/view/View;", "setBelowItemView", "(Landroid/view/View;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class DeleteSavedCardsReasonsViewHolder extends RecyclerView.GMtmhHQ {
        private View belowItemView;
        private RadioButton radioButton;
        final /* synthetic */ DeleteSavedCardsReasonsAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeleteSavedCardsReasonsViewHolder(DeleteSavedCardsReasonsAdapter deleteSavedCardsReasonsAdapter, SavedcardDeleteRvItemListBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = deleteSavedCardsReasonsAdapter;
            this.radioButton = binding.rbSavecardDeleteFeedback;
            this.belowItemView = binding.vBelowItem;
        }

        public final View getBelowItemView() {
            return this.belowItemView;
        }

        public final RadioButton getRadioButton() {
            return this.radioButton;
        }

        public final void setBelowItemView(View view) {
            Intrinsics.checkNotNullParameter(view, "<set-?>");
            this.belowItemView = view;
        }

        public final void setRadioButton(RadioButton radioButton) {
            Intrinsics.checkNotNullParameter(radioButton, "<set-?>");
            this.radioButton = radioButton;
        }
    }

    public DeleteSavedCardsReasonsAdapter(ArrayList<String> list, IMentionReasonToDeleteSaveCard iMentionReasonToDeleteSaveCard) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
        this.iMentionReasonToDeleteSaveCard = iMentionReasonToDeleteSaveCard;
        this.reasonlist = list;
        this.selectedIndex = -1;
        this.lastIndex = -1;
        this.listener1 = iMentionReasonToDeleteSaveCard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(DeleteSavedCardsReasonsAdapter deleteSavedCardsReasonsAdapter, int i10, View view) {
        deleteSavedCardsReasonsAdapter.lastIndex = deleteSavedCardsReasonsAdapter.selectedIndex;
        deleteSavedCardsReasonsAdapter.selectedIndex = i10;
        IMentionReasonToDeleteSaveCard iMentionReasonToDeleteSaveCard = deleteSavedCardsReasonsAdapter.listener1;
        if (iMentionReasonToDeleteSaveCard != null) {
            String str = deleteSavedCardsReasonsAdapter.reasonlist.get(i10);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            iMentionReasonToDeleteSaveCard.mentionReason(i10, str);
        }
        int i11 = deleteSavedCardsReasonsAdapter.lastIndex;
        if (i11 != -1) {
            deleteSavedCardsReasonsAdapter.notifyItemChanged(i11);
        }
        deleteSavedCardsReasonsAdapter.notifyItemChanged(deleteSavedCardsReasonsAdapter.selectedIndex);
    }

    public final SavedcardDeleteRvItemListBinding getBinding() {
        SavedcardDeleteRvItemListBinding savedcardDeleteRvItemListBinding = this.binding;
        if (savedcardDeleteRvItemListBinding != null) {
            return savedcardDeleteRvItemListBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final IMentionReasonToDeleteSaveCard getIMentionReasonToDeleteSaveCard() {
        return this.iMentionReasonToDeleteSaveCard;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.reasonlist.size();
    }

    public final int getLastIndex() {
        return this.lastIndex;
    }

    public final ArrayList<String> getList() {
        return this.list;
    }

    public final IMentionReasonToDeleteSaveCard getListener1() {
        return this.listener1;
    }

    public final ArrayList<String> getReasonlist() {
        return this.reasonlist;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public final void setBinding(SavedcardDeleteRvItemListBinding savedcardDeleteRvItemListBinding) {
        Intrinsics.checkNotNullParameter(savedcardDeleteRvItemListBinding, "<set-?>");
        this.binding = savedcardDeleteRvItemListBinding;
    }

    public final void setIMentionReasonToDeleteSaveCard(IMentionReasonToDeleteSaveCard iMentionReasonToDeleteSaveCard) {
        this.iMentionReasonToDeleteSaveCard = iMentionReasonToDeleteSaveCard;
    }

    public final void setLastIndex(int i10) {
        this.lastIndex = i10;
    }

    public final void setList(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.list = arrayList;
    }

    public final void setListener1(IMentionReasonToDeleteSaveCard iMentionReasonToDeleteSaveCard) {
        this.listener1 = iMentionReasonToDeleteSaveCard;
    }

    public final void setReasonlist(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.reasonlist = arrayList;
    }

    public final void setSelectedIndex(int i10) {
        this.selectedIndex = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(DeleteSavedCardsReasonsViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getRadioButton().setText(this.reasonlist.get(position));
        holder.getRadioButton().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.savedCardProfile.adapter.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeleteSavedCardsReasonsAdapter.onBindViewHolder$lambda$0(this.njNibPNp, position, view);
            }
        });
        if (this.lastIndex == position) {
            holder.getRadioButton().setChecked(false);
            holder.getRadioButton().setTypeface(null, 0);
        }
        if (this.selectedIndex == position) {
            holder.getRadioButton().setChecked(true);
            holder.getRadioButton().setTypeface(null, 1);
        }
        if (position == getItemCount() - 1) {
            ExtensionsKt.gone(holder.getBelowItemView());
        } else {
            ExtensionsKt.visible(holder.getBelowItemView());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public DeleteSavedCardsReasonsViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        setBinding(SavedcardDeleteRvItemListBinding.inflate(LayoutInflater.from(parent.getContext())));
        return new DeleteSavedCardsReasonsViewHolder(this, getBinding());
    }
}
