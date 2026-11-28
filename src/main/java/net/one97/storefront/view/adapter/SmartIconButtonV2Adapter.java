package net.one97.storefront.view.adapter;

import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.databinding.ItemSmartIconButtonBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.view.viewholder.SmartIconButtonItemV2VH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lnet/one97/storefront/view/adapter/SmartIconButtonV2Adapter;", "Lnet/one97/storefront/view/adapter/SmartIconButtonAdapter;", "handlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "action", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getHandlerListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "onCreateViewHolder", "Lnet/one97/storefront/view/viewholder/SmartIconButtonItemV2VH;", "viewGroup", "Landroid/view/ViewGroup;", "type", "", "getItemCount", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartIconButtonV2Adapter extends SmartIconButtonAdapter {
    public static final int MAX_ITEMS_TO_SHOW = 2;
    private final CustomAction action;
    private final IGAHandlerListener handlerListener;
    public static final int $stable = 8;

    public SmartIconButtonV2Adapter(IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(iGAHandlerListener, customAction);
        this.handlerListener = iGAHandlerListener;
        this.action = customAction;
    }

    public final CustomAction getAction() {
        return this.action;
    }

    public final IGAHandlerListener getHandlerListener() {
        return this.handlerListener;
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return Math.min(this.mItemList.size(), 2);
    }

    @Override // net.one97.storefront.view.adapter.SmartIconButtonAdapter, net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SmartIconButtonItemV2VH onCreateViewHolder(ViewGroup viewGroup, int type) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(viewGroup, R.layout.item_smart_icon_button);
        Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
        return new SmartIconButtonItemV2VH((ItemSmartIconButtonBinding) viewBinding, this.handlerListener, this.action);
    }
}
