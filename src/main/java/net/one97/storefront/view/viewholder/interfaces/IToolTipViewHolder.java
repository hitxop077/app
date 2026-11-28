package net.one97.storefront.view.viewholder.interfaces;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.GMtmhHQ;
import kotlin.Metadata;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J#\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\t\u0010\r¨\u0006\u000e"}, d2 = {"Lnet/one97/storefront/view/viewholder/interfaces/IToolTipViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "T", "", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "tooltipType", "Landroid/view/View;", "getWidgetViewForTooltip", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/String;)Landroid/view/View;", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "(Lnet/one97/storefront/modal/sfcommon/Item;)Landroid/view/View;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IToolTipViewHolder<T extends RecyclerView.GMtmhHQ> {
    View getWidgetViewForTooltip(Item item);

    View getWidgetViewForTooltip(net.one97.storefront.modal.sfcommon.View view, String tooltipType);
}
