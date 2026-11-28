package net.one97.storefront.widgets.component.tooltip;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnet/one97/storefront/widgets/component/tooltip/SFTooltipItemTaskModel;", "Lnet/one97/storefront/widgets/component/tooltip/SFTooltipTaskModel;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "id", "", "vh", "Lnet/one97/storefront/view/viewholder/interfaces/IToolTipViewHolder;", "position", "", "<init>", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;Lnet/one97/storefront/view/viewholder/interfaces/IToolTipViewHolder;I)V", "getItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFTooltipItemTaskModel extends SFTooltipTaskModel {
    public static final int $stable = 8;
    private final Item item;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFTooltipItemTaskModel(Item item, String id2, IToolTipViewHolder<?> vh2, int i10) {
        super(id2, vh2, item.getParentBindPosition(), i10);
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(vh2, "vh");
        this.item = item;
    }

    public final Item getItem() {
        return this.item;
    }
}
