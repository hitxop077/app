package net.one97.storefront.widgets.callback;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J \u0010\r\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¨\u0006\u000f"}, d2 = {"Lnet/one97/storefront/widgets/callback/VerticalVHClickListener;", "", "onLocalVerticalViewAllClick", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "url", "", "onItemClick", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", "onToggleClick", "toggleValue", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VerticalVHClickListener {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean onToggleClick(VerticalVHClickListener verticalVHClickListener, Item item, int i10, boolean z10) {
            Intrinsics.checkNotNullParameter(item, "item");
            return false;
        }
    }

    boolean onItemClick(Item item, int position);

    boolean onLocalVerticalViewAllClick(View view, String url);

    boolean onToggleClick(Item item, int position, boolean toggleValue);
}
