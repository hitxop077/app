package net.one97.storefront.view.viewholder;

import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.BR;
import net.one97.storefront.databinding.StackedBannerItemBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lnet/one97/storefront/view/viewholder/StackedBannerItemVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "viewBinding", "Lnet/one97/storefront/databinding/StackedBannerItemBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/StackedBannerItemBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getViewBinding", "()Lnet/one97/storefront/databinding/StackedBannerItemBinding;", "setViewBinding", "(Lnet/one97/storefront/databinding/StackedBannerItemBinding;)V", "dataBinding", "bindItem", "", "data", "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", "getChildVHImageView", "Landroid/widget/ImageView;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StackedBannerItemVH extends SFItemRVViewHolder {
    public static final int $stable = 8;
    private StackedBannerItemBinding dataBinding;
    private StackedBannerItemBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedBannerItemVH(StackedBannerItemBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.dataBinding = viewBinding;
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(Item data, int position) {
        super.bindItem(data, position);
        StackedBannerItemBinding stackedBannerItemBinding = this.dataBinding;
        if (stackedBannerItemBinding != null) {
            stackedBannerItemBinding.setVariable(BR.item, data);
        }
        StackedBannerItemBinding stackedBannerItemBinding2 = this.dataBinding;
        if (stackedBannerItemBinding2 != null) {
            stackedBannerItemBinding2.setVariable(BR.position, Integer.valueOf(getAdapterPosition()));
        }
        StackedBannerItemBinding stackedBannerItemBinding3 = this.dataBinding;
        if (stackedBannerItemBinding3 != null) {
            stackedBannerItemBinding3.executePendingBindings();
        }
        StackedBannerItemBinding stackedBannerItemBinding4 = this.dataBinding;
        if (stackedBannerItemBinding4 != null) {
            stackedBannerItemBinding4.setHandler(this);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        StackedBannerItemBinding stackedBannerItemBinding = this.dataBinding;
        if (stackedBannerItemBinding != null) {
            return stackedBannerItemBinding.ivStackedBannerItem;
        }
        return null;
    }

    public final StackedBannerItemBinding getViewBinding() {
        return this.viewBinding;
    }

    public final void setViewBinding(StackedBannerItemBinding stackedBannerItemBinding) {
        Intrinsics.checkNotNullParameter(stackedBannerItemBinding, "<set-?>");
        this.viewBinding = stackedBannerItemBinding;
    }
}
