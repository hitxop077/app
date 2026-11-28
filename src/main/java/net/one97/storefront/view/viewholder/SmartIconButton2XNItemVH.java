package net.one97.storefront.view.viewholder;

import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.databinding.ItemSmartIconButton2xnBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartIconButton2XNItemVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "viewBinding", "Lnet/one97/storefront/databinding/ItemSmartIconButton2xnBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/ItemSmartIconButton2xnBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getViewBinding", "()Lnet/one97/storefront/databinding/ItemSmartIconButton2xnBinding;", "SINGLE_SPAN_MAX_WIDTH", "Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;", "MULTI_SPAN_MAX_WIDTH", "bindItem", "", "data", "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", "getChildVHImageView", "Landroid/widget/ImageView;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartIconButton2XNItemVH extends SFItemRVViewHolder {
    public static final int $stable = 8;
    private final ConstraintLayout.LayoutParams MULTI_SPAN_MAX_WIDTH;
    private final ConstraintLayout.LayoutParams SINGLE_SPAN_MAX_WIDTH;
    private final ItemSmartIconButton2xnBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartIconButton2XNItemVH(ItemSmartIconButton2xnBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.SINGLE_SPAN_MAX_WIDTH = new ConstraintLayout.LayoutParams(-1, -2);
        this.MULTI_SPAN_MAX_WIDTH = new ConstraintLayout.LayoutParams(-1, -2);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(Item data, int position) {
        ConstraintLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getSpanCount() != 2) {
            layoutParams = this.MULTI_SPAN_MAX_WIDTH;
        } else {
            String str = data.getmName();
            if ((str != null ? str.length() : 0) > 20) {
                layoutParams = this.SINGLE_SPAN_MAX_WIDTH;
            } else {
                layoutParams = this.MULTI_SPAN_MAX_WIDTH;
            }
        }
        this.viewBinding.cashbackView2XN.setLayoutParams(layoutParams);
        super.bindItem(data, position);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        return this.viewBinding.buttonIcon;
    }

    public final ItemSmartIconButton2xnBinding getViewBinding() {
        return this.viewBinding;
    }
}
