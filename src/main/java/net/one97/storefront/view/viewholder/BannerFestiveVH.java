package net.one97.storefront.view.viewholder;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.BR;
import net.one97.storefront.databinding.BannerFestiveBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lnet/one97/storefront/view/viewholder/BannerFestiveVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/BannerFestiveBinding;", "listener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/BannerFestiveBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "getClickListener", "Landroid/view/View$OnClickListener;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BannerFestiveVH extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private final BannerFestiveBinding binding;
    private final CustomAction customAction;
    private final IGAHandlerListener listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerFestiveVH(BannerFestiveBinding binding, IGAHandlerListener listener, CustomAction customAction) {
        super(binding, listener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.binding = binding;
        this.listener = listener;
        this.customAction = customAction;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        List<Item> items;
        List<Item> items2;
        super.doBinding(view);
        this.binding.setVariable(BR.handler, this);
        this.binding.setVariable(BR.view, view);
        Item item = null;
        this.binding.setVariable(BR.item, (view == null || (items2 = view.getItems()) == null) ? null : items2.get(0));
        this.binding.executePendingBindings();
        if (view != null && (items = view.getItems()) != null) {
            item = items.get(0);
        }
        handleGAImpression(item, 0);
    }

    public final android.view.View.OnClickListener getClickListener(final Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                this.njNibPNp.handleDeepLink(item, 0);
            }
        };
    }
}
