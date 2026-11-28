package net.one97.storefront.cashback.offers;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.databinding.GenericOffersListItemBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewholder.ViewAllClickListener;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0013\u001a\u00020\u00122\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\"R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*R\"\u0010+\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001f\"\u0004\b.\u0010/R6\u00102\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u000100j\n\u0012\u0004\u0012\u00020\f\u0018\u0001`18\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00108\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lnet/one97/storefront/cashback/offers/GenericOfferAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaHandler", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lnet/one97/storefront/view/viewholder/ViewAllClickListener;", "viewAllClickListener", "<init>", "(Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/view/viewholder/ViewAllClickListener;)V", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "itemList", "", "color", "", "pos", "", "updateItems", "(Ljava/util/List;Ljava/lang/String;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "holder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;I)V", "getItemCount", "()I", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getGaHandler", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/view/viewholder/ViewAllClickListener;", "getViewAllClickListener", "()Lnet/one97/storefront/view/viewholder/ViewAllClickListener;", "parentPosition", "I", "getParentPosition", "setParentPosition", "(I)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "items", "Ljava/util/ArrayList;", "getItems", "()Ljava/util/ArrayList;", "setItems", "(Ljava/util/ArrayList;)V", "bgColor", "Ljava/lang/String;", "getBgColor", "()Ljava/lang/String;", "setBgColor", "(Ljava/lang/String;)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GenericOfferAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private CustomAction customAction;
    private final IGAHandlerListener gaHandler;
    private ArrayList<Item> items;
    private final ViewAllClickListener viewAllClickListener;
    private int parentPosition = -1;
    private String bgColor = "";

    public GenericOfferAdapter(IGAHandlerListener iGAHandlerListener, CustomAction customAction, ViewAllClickListener viewAllClickListener) {
        this.gaHandler = iGAHandlerListener;
        this.customAction = customAction;
        this.viewAllClickListener = viewAllClickListener;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaHandler() {
        return this.gaHandler;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        ArrayList<Item> arrayList = this.items;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final ArrayList<Item> getItems() {
        return this.items;
    }

    public final int getParentPosition() {
        return this.parentPosition;
    }

    public final ViewAllClickListener getViewAllClickListener() {
        return this.viewAllClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ArrayList<Item> arrayList = this.items;
        if (arrayList != null) {
            HashMap map = new HashMap();
            map.put(SFConstants.WIDGET_BIND_POSITION, Integer.valueOf(this.parentPosition));
            GenericOfferItemViewHolder genericOfferItemViewHolder = (GenericOfferItemViewHolder) holder;
            genericOfferItemViewHolder.setGAData(map);
            Item item = arrayList.get(position);
            Intrinsics.checkNotNullExpressionValue(item, "get(...)");
            genericOfferItemViewHolder.bindData(item, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        GenericOffersListItemBinding genericOffersListItemBinding = (GenericOffersListItemBinding) DataBindingUtils.getViewBinding(parent, R.layout.generic_offers_list_item);
        Intrinsics.checkNotNull(genericOffersListItemBinding);
        return new GenericOfferItemViewHolder(genericOffersListItemBinding, this.gaHandler, this.customAction, this.viewAllClickListener, this.bgColor);
    }

    public final void setBgColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bgColor = str;
    }

    public final void setCustomAction(CustomAction customAction) {
        this.customAction = customAction;
    }

    public final void setItems(ArrayList<Item> arrayList) {
        this.items = arrayList;
    }

    public final void setParentPosition(int i10) {
        this.parentPosition = i10;
    }

    public final void updateItems(List<? extends Item> itemList, String color, int pos) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(color, "color");
        this.bgColor = color;
        ArrayList<Item> arrayList = this.items;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList<Item> arrayList2 = this.items;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList<>();
        }
        this.items = arrayList2;
        arrayList2.addAll(itemList);
        this.parentPosition = pos;
        notifyDataSetChanged();
    }
}
