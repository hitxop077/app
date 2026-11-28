package net.one97.storefront.view.viewholder.interfaces;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a9\u0010\n\u001a\u00020\t\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\f\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "T", "Lnet/one97/storefront/view/viewholder/interfaces/IToolTipViewHolder;", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "position", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "", "notifyItemRender", "(Lnet/one97/storefront/view/viewholder/interfaces/IToolTipViewHolder;Lnet/one97/storefront/modal/sfcommon/Item;ILnet/one97/storefront/widgets/callback/CustomAction;)V", "getVHPositionInAdapter", "(Lnet/one97/storefront/view/viewholder/interfaces/IToolTipViewHolder;)I", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IToolTipViewHolderKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends RecyclerView.GMtmhHQ> int getVHPositionInAdapter(IToolTipViewHolder<T> iToolTipViewHolder) {
        Intrinsics.checkNotNullParameter(iToolTipViewHolder, "<this>");
        RecyclerView.GMtmhHQ gMtmhHQ = iToolTipViewHolder instanceof RecyclerView.GMtmhHQ ? (RecyclerView.GMtmhHQ) iToolTipViewHolder : null;
        if (gMtmhHQ != null) {
            return gMtmhHQ.getAdapterPosition();
        }
        return -1;
    }

    public static final <T extends RecyclerView.GMtmhHQ> void notifyItemRender(IToolTipViewHolder<T> iToolTipViewHolder, Item item, int i10, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(iToolTipViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(customAction, "customAction");
        SFBaseViewHolder.handleTooltipForItem(item, i10, iToolTipViewHolder, customAction);
    }
}
