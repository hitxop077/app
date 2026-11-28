package net.one97.storefront.view.viewholder;

import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.databinding.ItemPortraitCarouselBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/view/viewholder/PortraitCardCarouselItemVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "viewBinding", "Lnet/one97/storefront/databinding/ItemPortraitCarouselBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "storefrontUiType", "", "<init>", "(Lnet/one97/storefront/databinding/ItemPortraitCarouselBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;)V", "getViewBinding", "()Lnet/one97/storefront/databinding/ItemPortraitCarouselBinding;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "CORNER_RADIUS", "", "getChildVHImageView", "Landroid/widget/ImageView;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PortraitCardCarouselItemVH extends SFItemRVViewHolder {
    public static final int $stable = 8;
    private final int CORNER_RADIUS;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private final ItemPortraitCarouselBinding viewBinding;

    public /* synthetic */ PortraitCardCarouselItemVH(ItemPortraitCarouselBinding itemPortraitCarouselBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(itemPortraitCarouselBinding, iGAHandlerListener, customAction, (i10 & 8) != 0 ? "v1" : str);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        return this.viewBinding.imgItem;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final ItemPortraitCarouselBinding getViewBinding() {
        return this.viewBinding;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortraitCardCarouselItemVH(ItemPortraitCarouselBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String storefrontUiType) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        if (StringsKt.equals("v2", storefrontUiType, true)) {
            ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
            AppCompatTextView tvTitle = viewBinding.tvTitle;
            Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
            companion.setCustomFont(tvTitle, viewBinding.tvTitle.getContext(), SFConstants.INTER_SEMIBOLD);
            AppCompatTextView tvSubTitle = viewBinding.tvSubTitle;
            Intrinsics.checkNotNullExpressionValue(tvSubTitle, "tvSubTitle");
            companion.setCustomFont(tvSubTitle, viewBinding.tvSubTitle.getContext(), SFConstants.INTER_REGULAR);
            AppCompatTextView btnCtaPc = viewBinding.btnCtaPc;
            Intrinsics.checkNotNullExpressionValue(btnCtaPc, "btnCtaPc");
            companion.setCustomFont(btnCtaPc, viewBinding.btnCtaPc.getContext(), SFConstants.INTER_SEMIBOLD);
        }
        this.CORNER_RADIUS = 10;
    }
}
