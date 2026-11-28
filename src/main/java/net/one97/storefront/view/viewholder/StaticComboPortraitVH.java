package net.one97.storefront.view.viewholder;

import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.BR;
import net.one97.storefront.databinding.ItemImageBannerComboBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.RoundedImageViewUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboPortraitVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/ItemImageBannerComboBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "subViewType", "", "parent", "Landroid/view/ViewGroup;", "parentType", "noOfSubViews", "", "<init>", "(Lnet/one97/storefront/databinding/ItemImageBannerComboBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;Landroid/view/ViewGroup;Ljava/lang/String;I)V", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "getChildVHImageView", "Landroid/widget/ImageView;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StaticComboPortraitVH extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private final ItemImageBannerComboBinding binding;

    public /* synthetic */ StaticComboPortraitVH(ItemImageBannerComboBinding itemImageBannerComboBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String str, ViewGroup viewGroup, String str2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(itemImageBannerComboBinding, iGAHandlerListener, customAction, str, viewGroup, (i11 & 32) != 0 ? ViewHolderFactory.TYPE_COMBO_STATIC : str2, (i11 & 64) != 0 ? 2 : i10);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        List<Item> items;
        List<Item> items2;
        List<Item> items3;
        Item item;
        super.doBinding(view);
        if (view != null && (items3 = view.getItems()) != null && (item = items3.get(0)) != null) {
            item.setGparentPos(view.getParentPos());
        }
        Item item2 = null;
        this.binding.setVariable(BR.item, (view == null || (items2 = view.getItems()) == null) ? null : items2.get(0));
        this.binding.setVariable(BR.position, 0);
        this.binding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.aXYSYCVY, this);
        this.binding.executePendingBindings();
        if (view != null && (items = view.getItems()) != null) {
            item2 = items.get(0);
        }
        handleGAImpression(item2, 0);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        RoundedImageViewUtility accImage = this.binding.accImage;
        Intrinsics.checkNotNullExpressionValue(accImage, "accImage");
        return accImage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticComboPortraitVH(ItemImageBannerComboBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String subViewType, ViewGroup parent, String parentType, int i10) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(subViewType, "subViewType");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(parentType, "parentType");
        this.binding = binding;
        int iIntValue = 50;
        if (ViewHolderFactory.TYPE_COMBO_STATIC_V2.equals(parentType)) {
            Pair<Integer, Integer> pair = StaticComboVHV2.INSTANCE.getMAP().get(subViewType);
            if (pair != null) {
                iIntValue = pair.getSecond().intValue();
            }
        } else {
            Pair<Integer, Integer> pair2 = StaticComboVH.INSTANCE.getMAP().get(subViewType);
            if (pair2 != null) {
                iIntValue = pair2.getSecond().intValue();
            }
        }
        int i11 = iIntValue;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        double ratioForComboStatic = widgetUtil.getRatioForComboStatic(i11);
        String storefrontUIType = getStorefrontUIType();
        Intrinsics.checkNotNullExpressionValue(storefrontUIType, "getStorefrontUIType(...)");
        int iCalculateItemWidth = widgetUtil.calculateItemWidth(parent, parent, i11, storefrontUIType, i10);
        binding.getRoot().getLayoutParams().width = iCalculateItemWidth;
        binding.getRoot().getLayoutParams().height = (int) (((double) iCalculateItemWidth) * ratioForComboStatic);
    }
}
