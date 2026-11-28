package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.ItemCarouselFourBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ProgrammaticIconAdsHelper;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0017\u0018\u0000 <2\u00020\u0001:\u0001<B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b \u0010\u001cJ\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010\u0015J!\u0010'\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\u00112\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u00101R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006="}, d2 = {"Lnet/one97/storefront/view/viewholder/CarouselFourItemVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "Landroidx/databinding/VI3TfJlk;", "viewBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "", "storefrontUiType", "", "widgetType", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;I)V", "", "setColor", "()V", "Lnet/one97/storefront/modal/sfcommon/Item;", "data", "position", "bindItem", "(Lnet/one97/storefront/modal/sfcommon/Item;I)V", "Landroid/os/Bundle;", "payload", "rebindItem", "(Lnet/one97/storefront/modal/sfcommon/Item;ILandroid/os/Bundle;)V", "Lnet/one97/storefront/customviews/SFImageView;", "getChildVHImageView", "()Lnet/one97/storefront/customviews/SFImageView;", "Lnet/one97/storefront/customviews/SFRobotoTextView;", "getTextField", "()Lnet/one97/storefront/customviews/SFRobotoTextView;", "getImageField", TooltipItemAddressModel.TYPE_ITEM, "applyProgrammaticImageAdBinding", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "handleGAImpression", "", "isSuccessful", "imageLoadedSuccessfully", "(Lnet/one97/storefront/modal/sfcommon/Item;Z)V", "Landroidx/databinding/VI3TfJlk;", "getViewBinding", "()Landroidx/databinding/VI3TfJlk;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "Ljava/lang/String;", "getStorefrontUiType", "()Ljava/lang/String;", "setStorefrontUiType", "(Ljava/lang/String;)V", "I", "getWidgetType", "()I", "setWidgetType", "(I)V", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class CarouselFourItemVH extends SFItemRVViewHolder {
    private static final String TAG = "CarouselFourItemVH";
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private String storefrontUiType;
    private final androidx.databinding.VI3TfJlk viewBinding;
    private int widgetType;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lnet/one97/storefront/view/viewholder/CarouselFourItemVH$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ CarouselFourItemVH(androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String str, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(vI3TfJlk, iGAHandlerListener, customAction, (i11 & 8) != 0 ? "v1" : str, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGAImpression$lambda$4(CarouselFourItemVH carouselFourItemVH, Item resolved, int i10) {
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        super.handleGAImpression(resolved, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void imageLoadedSuccessfully$lambda$6(CarouselFourItemVH carouselFourItemVH, Item resolved, int i10) {
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        super.handleGAImpression(resolved, i10);
    }

    private final void setColor() {
        if (StringsKt.equals("v2", this.storefrontUiType, true)) {
            ExtensionUtils.INSTANCE.setCustomFont(getTextField(), getContext(), SFConstants.INTER_MEDIUM);
        }
    }

    public void applyProgrammaticImageAdBinding(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (ProgrammaticIconAdsHelper.shouldApplyProgrammaticImageBinding(item)) {
            getBindingAdapterPosition();
            item.getmId();
            item.getFetchProgrammatic();
            item.getAdType();
            item.getmImageUrl();
            String strResolveAdvertiserDisplayName = ProgrammaticIconAdsHelper.resolveAdvertiserDisplayName(item);
            if (strResolveAdvertiserDisplayName != null) {
                item.getmId();
                getTextField().setText(strResolveAdvertiserDisplayName);
                getTextField().setVisibility(0);
            } else {
                item.getmId();
            }
            if (ProgrammaticIconAdsHelper.hasEmptyImageUrl(item)) {
                item.getmId();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ProgrammaticIconAdsHelper.fireRenderingFailedEvent(context, item, GAUtil.IMAGE_EMPTY, getBindingAdapterPosition());
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(Item data, int position) {
        super.bindItem(data, position);
        if (data != null) {
            applyProgrammaticImageAdBinding(data);
        }
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public SFImageView getImageField() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBinding;
        Intrinsics.checkNotNull(vI3TfJlk, "null cannot be cast to non-null type net.one97.storefront.databinding.ItemCarouselFourBinding");
        SFImageView image1 = ((ItemCarouselFourBinding) vI3TfJlk).image1;
        Intrinsics.checkNotNullExpressionValue(image1, "image1");
        return image1;
    }

    public final String getStorefrontUiType() {
        return this.storefrontUiType;
    }

    public SFRobotoTextView getTextField() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBinding;
        Intrinsics.checkNotNull(vI3TfJlk, "null cannot be cast to non-null type net.one97.storefront.databinding.ItemCarouselFourBinding");
        SFRobotoTextView tvName = ((ItemCarouselFourBinding) vI3TfJlk).tvName;
        Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
        return tvName;
    }

    public final androidx.databinding.VI3TfJlk getViewBinding() {
        return this.viewBinding;
    }

    public final int getWidgetType() {
        return this.widgetType;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void handleGAImpression(Item data, int position) {
        if (data == null) {
            return;
        }
        if (ProgrammaticIconAdsHelper.shouldDeferStandardImpression(data)) {
            data.getmId();
            ProgrammaticIconAdsHelper.fireDeferredImpressionIfImageAlreadyLoaded(data, position, new ProgrammaticIconAdsHelper.ProgrammaticIconImpressionHandler() { // from class: net.one97.storefront.view.viewholder.NUIvmoc
                @Override // net.one97.storefront.utils.ProgrammaticIconAdsHelper.ProgrammaticIconImpressionHandler
                public final void fireImpression(Item item, int i10) {
                    CarouselFourItemVH.handleGAImpression$lambda$4(this.eszJ2B0a, item, i10);
                }
            });
        } else {
            data.getmId();
            super.handleGAImpression(data, position);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void imageLoadedSuccessfully(Item item, boolean isSuccessful) {
        super.imageLoadedSuccessfully(item, isSuccessful);
        Context context = getContext();
        if (context == null) {
            return;
        }
        ProgrammaticIconAdsHelper.handleProgrammaticIconImageLoadResult(context, item, getBindingAdapterPosition(), isSuccessful, new ProgrammaticIconAdsHelper.ProgrammaticIconImpressionHandler() { // from class: net.one97.storefront.view.viewholder.O5Z56VT6
            @Override // net.one97.storefront.utils.ProgrammaticIconAdsHelper.ProgrammaticIconImpressionHandler
            public final void fireImpression(Item item2, int i10) {
                CarouselFourItemVH.imageLoadedSuccessfully$lambda$6(this.eszJ2B0a, item2, i10);
            }
        });
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void rebindItem(Item data, int position, Bundle payload) {
        super.rebindItem(data, position, payload);
    }

    public final void setStorefrontUiType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.storefrontUiType = str;
    }

    public final void setWidgetType(int i10) {
        this.widgetType = i10;
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public SFImageView getChildVHImageView() {
        return getImageField();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselFourItemVH(androidx.databinding.VI3TfJlk viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String storefrontUiType, int i10) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.storefrontUiType = storefrontUiType;
        this.widgetType = i10;
        if ((viewBinding instanceof ItemCarouselFourBinding) && StringsKt.equals("v1", storefrontUiType, true)) {
            SFImageView sFImageView = ((ItemCarouselFourBinding) viewBinding).image1;
            ViewGroup.LayoutParams layoutParams = ((ItemCarouselFourBinding) viewBinding).image1.getLayoutParams();
            layoutParams.width = p497q7.LNd998w.osx7Pl0E(44);
            layoutParams.height = p497q7.LNd998w.osx7Pl0E(44);
            sFImageView.setLayoutParams(layoutParams);
            SFRobotoTextView sFRobotoTextView = ((ItemCarouselFourBinding) viewBinding).tvName;
            ViewGroup.LayoutParams layoutParams2 = ((ItemCarouselFourBinding) viewBinding).tvName.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(8);
            sFRobotoTextView.setLayoutParams(marginLayoutParams);
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            SFRobotoTextView tvName = ((ItemCarouselFourBinding) viewBinding).tvName;
            Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
            homeRevampV3.setItemTextStyle(tvName, customAction);
        }
        setColor();
    }
}
