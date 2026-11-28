package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.databinding.ItemPortrait3xnBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lnet/one97/storefront/view/viewholder/ItemGridPortrait3xnVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "binding", "Lnet/one97/storefront/databinding/ItemPortrait3xnBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/ItemPortrait3xnBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "bindItem", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", "applyPortrait3xnImageRounding", "imageCornerDp", "getChildVHImageView", "Landroid/widget/ImageView;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ItemGridPortrait3xnVH extends SFItemRVViewHolder {
    public static final int $stable = 8;
    private final ItemPortrait3xnBinding binding;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemGridPortrait3xnVH(ItemPortrait3xnBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
    }

    private final void applyPortrait3xnImageRounding(final int imageCornerDp) {
        this.binding.one.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.CuakH3s9
            @Override // java.lang.Runnable
            public final void run() {
                ItemGridPortrait3xnVH.applyPortrait3xnImageRounding$lambda$0(imageCornerDp, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyPortrait3xnImageRounding$lambda$0(int i10, ItemGridPortrait3xnVH itemGridPortrait3xnVH) {
        if (i10 <= 0 || itemGridPortrait3xnVH.binding.one.getWidth() <= 0 || itemGridPortrait3xnVH.binding.one.getHeight() <= 0) {
            itemGridPortrait3xnVH.binding.one.setClipToOutline(false);
            itemGridPortrait3xnVH.binding.one.setOutlineProvider(null);
        } else {
            final float fOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(i10);
            itemGridPortrait3xnVH.binding.one.setOutlineProvider(new ViewOutlineProvider() { // from class: net.one97.storefront.view.viewholder.ItemGridPortrait3xnVH$applyPortrait3xnImageRounding$1$1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), fOsx7Pl0E);
                }
            });
            itemGridPortrait3xnVH.binding.one.setClipToOutline(true);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(Item item, int position) {
        super.bindItem(item, position);
        this.binding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.eLbhX59K, item);
        this.binding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.zDWsfFRp, Integer.valueOf(position));
        this.binding.setHandler(this);
        this.binding.executePendingBindings();
        String str = item != null ? item.getmImageUrl() : null;
        if (str == null || str.length() == 0) {
            this.binding.one.setImageDrawable(ClickableRVChildViewHolder.getCustomPlaceHolder(item, getContext()));
        } else {
            ClickableRVChildViewHolder.setImagePostMeasure(this.binding.one, item, 18, false, getContext());
        }
        handleTooltipForItem(item, position);
        applyPortrait3xnImageRounding(18);
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        AppCompatTextView tvName = this.binding.tvName;
        Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
        homeRevampV3.setItemTextStyleCustom1(tvName, this.customAction);
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(18);
        SFImageView sFImageView = this.binding.one;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        sFImageView.setForeground(widgetUtil.setCustomForeground(context, Integer.valueOf(iOsx7Pl0E), getmCustomAction()));
        String str2 = item != null ? item.getmName() : null;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        this.binding.one.setFocusable(false);
        this.binding.one.setImportantForAccessibility(2);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        SFImageView one = this.binding.one;
        Intrinsics.checkNotNullExpressionValue(one, "one");
        return one;
    }
}
