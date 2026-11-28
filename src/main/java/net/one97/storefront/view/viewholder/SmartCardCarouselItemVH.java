package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.BR;
import net.one97.storefront.databinding.ItemSmartCardCarouselBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartCardCarouselItemVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "binding", "Lnet/one97/storefront/databinding/ItemSmartCardCarouselBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/ItemSmartCardCarouselBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "drawable", "Landroid/graphics/drawable/GradientDrawable;", "getDrawable", "()Landroid/graphics/drawable/GradientDrawable;", "bindItem", "", "data", "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", "getChildVHImageView", "Landroid/widget/ImageView;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartCardCarouselItemVH extends SFItemRVViewHolder {
    public static final int $stable = 8;
    private final ItemSmartCardCarouselBinding binding;
    private final CustomAction customAction;
    private final GradientDrawable drawable;
    private final IGAHandlerListener gaListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartCardCarouselItemVH(ItemSmartCardCarouselBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.drawable = new GradientDrawable();
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(Item data, int position) {
        ItemCTA cta;
        ItemCTA cta2;
        ItemCTA cta3;
        super.bindItem(data, position);
        GradientDrawable gradientDrawable = this.drawable;
        gradientDrawable.setCornerRadius(SFConstants.DIMEN_36_F.floatValue());
        gradientDrawable.setStroke(SFConstants.DIMEN_1, SFSColorUtils.getParsedColor((data == null || (cta3 = data.getCta()) == null) ? null : cta3.getTextColor(), getContext()));
        gradientDrawable.setColor(SFSColorUtils.getParsedColor((data == null || (cta2 = data.getCta()) == null) ? null : cta2.getBgColor(), getContext()));
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LinearLayout clReferOfferItem = this.binding.clReferOfferItem;
        Intrinsics.checkNotNullExpressionValue(clReferOfferItem, "clReferOfferItem");
        WidgetUtil.setItemBgAndRadiusV2$default(widgetUtil, data, context, clReferOfferItem, SFConstants.DIMEN_16_F, 0, 16, null);
        this.binding.tvOfferCta.setTextColor(SFSColorUtils.getParsedColor((data == null || (cta = data.getCta()) == null) ? null : cta.getTextColor(), getContext()));
        this.binding.tvOfferCta.setBackground(this.drawable);
        this.binding.setVariable(BR.item, data);
        this.binding.setVariable(BR.position, Integer.valueOf(position));
        if ((data != null ? data.getCta() : null) == null) {
            this.binding.tvOfferCta.setVisibility(4);
        }
        this.binding.setHandler(this);
        this.binding.executePendingBindings();
        handleGAImpression(data, position);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        return this.binding.ivOfferIcon;
    }

    public final GradientDrawable getDrawable() {
        return this.drawable;
    }
}
