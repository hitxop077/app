package net.one97.storefront.view.adapter;

import android.content.Context;
import android.view.ViewGroup;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.ItemPortraitCarouselBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.Utils;
import net.one97.storefront.view.viewholder.PortraitCardCarouselItemVH;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001aH\u0016J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001aH\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001aX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006&"}, d2 = {"Lnet/one97/storefront/view/adapter/SimpleCarouselWidgetAdapter;", "Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "items", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "gaHandler", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "id", "", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "storefrontUiType", "", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;Lnet/one97/storefront/listeners/IGAHandlerListener;Ljava/lang/Long;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;)V", "getGaHandler", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "getStorefrontUiType", "()Ljava/lang/String;", "setStorefrontUiType", "(Ljava/lang/String;)V", "CORNER_RADIUS", "", "getCORNER_RADIUS", "()I", "onCreateViewHolder", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "viewGroup", "Landroid/view/ViewGroup;", "type", "onBindViewHolder", "", "holder", "position", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SimpleCarouselWidgetAdapter extends SFItemRVAdapter {
    public static final int $stable = 8;
    private final int CORNER_RADIUS;
    private final CustomAction customAction;
    private final IGAHandlerListener gaHandler;
    private String storefrontUiType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleCarouselWidgetAdapter(View view, List<? extends Item> items, IGAHandlerListener iGAHandlerListener, Long l10, CustomAction customAction, String storefrontUiType) {
        super(view, items, iGAHandlerListener, l10, customAction);
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        this.gaHandler = iGAHandlerListener;
        this.customAction = customAction;
        this.storefrontUiType = storefrontUiType;
        this.CORNER_RADIUS = 10;
    }

    public final int getCORNER_RADIUS() {
        return this.CORNER_RADIUS;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaHandler() {
        return this.gaHandler;
    }

    public final String getStorefrontUiType() {
        return this.storefrontUiType;
    }

    public final void setStorefrontUiType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.storefrontUiType = str;
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(SFItemRVViewHolder holder, int position) {
        List<Item> list;
        Item item;
        String imageUrlWithScalingParameter;
        ViewGroup.LayoutParams layoutParams;
        int i10;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder(holder, position);
        if (position < this.mItemList.size() && (holder.getmChildBinding() instanceof ItemPortraitCarouselBinding)) {
            androidx.databinding.VI3TfJlk vI3TfJlk = holder.getmChildBinding();
            Intrinsics.checkNotNull(vI3TfJlk, "null cannot be cast to non-null type net.one97.storefront.databinding.ItemPortraitCarouselBinding");
            SFBaseImageView sFBaseImageView = ((ItemPortraitCarouselBinding) vI3TfJlk).imgItem;
            if (sFBaseImageView == null || (list = this.mItemList) == null || (item = list.get(position)) == null || (imageUrlWithScalingParameter = item.getmImageUrl()) == null) {
                return;
            }
            int iDp2px = (int) Utils.dp2px(this.CORNER_RADIUS);
            if (!SFArtifact.getInstance().getSfRemoteDataManager().isAkamaiParamsEnabled() && (layoutParams = sFBaseImageView.getLayoutParams()) != null && (i10 = layoutParams.width) > 0) {
                imageUrlWithScalingParameter = Utils.getImageUrlWithScalingParameter(imageUrlWithScalingParameter, i10);
            }
            LogUtils.d("SFRefresh", "url : " + ((Object) imageUrlWithScalingParameter) + " Corner raidus : " + this.CORNER_RADIUS + " :  " + iDp2px);
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = holder.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.jwHWK(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), imageUrlWithScalingParameter, null, 2, null).osx7Pl0E().eszJ2B0a(), iDp2px, 0, null, 6, null), sFBaseImageView, null, 2, null);
        }
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SFItemRVViewHolder onCreateViewHolder(ViewGroup viewGroup, int type) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(viewGroup, R.layout.item_portrait_carousel);
        Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
        return new PortraitCardCarouselItemVH((ItemPortraitCarouselBinding) viewBinding, this.gaHandler, this.customAction, this.storefrontUiType);
    }
}
