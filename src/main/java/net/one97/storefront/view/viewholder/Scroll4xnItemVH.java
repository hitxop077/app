package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.ads.SfAdsManager;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.customviews.SmartTextView;
import net.one97.storefront.databinding.ItemSmartGrpGridBinding;
import net.one97.storefront.databinding.LytScroll4xnItemBinding;
import net.one97.storefront.databinding.LytScroll4xnV2ItemBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.IOnVisibilityCallback;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.ProgrammaticIconAdsHelper;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SmartGroupGridUtil;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0014\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001:B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010!\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\"J/\u0010%\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010&J%\u0010)\u001a\u00020\u00112\f\u0010(\u001a\b\u0012\u0004\u0012\u00020#0'2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b)\u0010*J'\u0010,\u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010+\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b,\u0010-J!\u0010.\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u00100\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u0004\u0018\u00010\u00142\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u0004\u0018\u00010\u00142\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b5\u00104J!\u00106\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b6\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00108R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00109¨\u0006;"}, d2 = {"Lnet/one97/storefront/view/viewholder/Scroll4xnItemVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Landroidx/databinding/VI3TfJlk;", "binding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "", "CHUNK_SIZE", "", "isScroll4xnV2", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;IZ)V", "Lnet/one97/storefront/databinding/ItemSmartGrpGridBinding;", "Landroid/content/Context;", "context", "", "setItemLevelData", "(Lnet/one97/storefront/databinding/ItemSmartGrpGridBinding;Landroid/content/Context;Z)V", "Landroid/view/View;", "viewToResize", "containerSize", "setIconSize", "(Landroid/view/View;I)V", "chunkPosition", "chunkSize", "localPosition", "getActualPosition", "(III)I", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "itemPos", "doImageWork", "(Lnet/one97/storefront/databinding/ItemSmartGrpGridBinding;Lnet/one97/storefront/modal/sfcommon/View;IZ)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "setContentDescription", "(Lnet/one97/storefront/databinding/ItemSmartGrpGridBinding;Lnet/one97/storefront/modal/sfcommon/Item;IZ)V", "", "items", "handleTooltipForItems", "(Ljava/util/List;Lnet/one97/storefront/modal/sfcommon/View;)V", "position", "bindItem", "(Lnet/one97/storefront/modal/sfcommon/View;IZ)V", "handleGAImpression", "(Lnet/one97/storefront/modal/sfcommon/Item;I)V", "isSuccessful", "imageLoadedSuccessfully", "(Lnet/one97/storefront/modal/sfcommon/Item;Z)V", "getWidgetView", "(Lnet/one97/storefront/modal/sfcommon/Item;)Landroid/view/View;", "getWidgetViewForTooltip", "fireOmAdsPromotionImpression", "Landroidx/databinding/VI3TfJlk;", "I", "Z", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Scroll4xnItemVH extends ClickableRVChildViewHolder {
    private static final String TAG = "Scroll4xnItemVH";
    private final int CHUNK_SIZE;
    private final androidx.databinding.VI3TfJlk binding;
    private final boolean isScroll4xnV2;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lnet/one97/storefront/view/viewholder/Scroll4xnItemVH$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Scroll4xnItemVH(androidx.databinding.VI3TfJlk binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, boolean z10) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.CHUNK_SIZE = i10;
        this.isScroll4xnV2 = z10;
        Context context = binding.getRoot().getContext();
        if (!z10 || !(binding instanceof LytScroll4xnV2ItemBinding)) {
            if (binding instanceof LytScroll4xnItemBinding) {
                if ("v2".equals(getStorefrontUIType())) {
                    WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                    LinearLayout accLlParent = ((LytScroll4xnItemBinding) binding).accLlParent;
                    Intrinsics.checkNotNullExpressionValue(accLlParent, "accLlParent");
                    widgetUtil.setWidgetContainerPadding(accLlParent, widgetUtil.getWLeftRightMarginV2(), -1.0f, widgetUtil.getWLeftRightMarginV2(), 0.0f);
                    ViewGroup.LayoutParams layoutParams = ((LytScroll4xnItemBinding) binding).accLlParent.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.bottomMargin = (int) widgetUtil.getWTopBottomMarginV2();
                    marginLayoutParams.topMargin = 0;
                }
                ItemSmartGrpGridBinding accItem1 = ((LytScroll4xnItemBinding) binding).accItem1;
                Intrinsics.checkNotNullExpressionValue(accItem1, "accItem1");
                Intrinsics.checkNotNull(context);
                setItemLevelData(accItem1, context, z10);
                ItemSmartGrpGridBinding accItem2 = ((LytScroll4xnItemBinding) binding).accItem2;
                Intrinsics.checkNotNullExpressionValue(accItem2, "accItem2");
                setItemLevelData(accItem2, context, z10);
                ItemSmartGrpGridBinding accItem3 = ((LytScroll4xnItemBinding) binding).accItem3;
                Intrinsics.checkNotNullExpressionValue(accItem3, "accItem3");
                setItemLevelData(accItem3, context, z10);
                ItemSmartGrpGridBinding accItem4 = ((LytScroll4xnItemBinding) binding).accItem4;
                Intrinsics.checkNotNullExpressionValue(accItem4, "accItem4");
                setItemLevelData(accItem4, context, z10);
                return;
            }
            return;
        }
        if ("v2".equals(getStorefrontUIType())) {
            WidgetUtil widgetUtil2 = WidgetUtil.INSTANCE;
            LinearLayout accClParent = ((LytScroll4xnV2ItemBinding) binding).accClParent;
            Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
            widgetUtil2.setWidgetContainerPadding(accClParent, widgetUtil2.getWLeftRightMarginV2(), -1.0f, widgetUtil2.getWLeftRightMarginV2(), 0.0f);
            ViewGroup.LayoutParams layoutParams2 = ((LytScroll4xnV2ItemBinding) binding).accClParent.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.topMargin = (int) widgetUtil2.getWTopBottomMarginV2();
            marginLayoutParams2.bottomMargin = (int) widgetUtil2.getWTopBottomMarginV2();
        } else {
            ViewGroup.LayoutParams layoutParams3 = ((LytScroll4xnV2ItemBinding) binding).accClParent.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = (int) context.getResources().getDimension(R.dimen.dimen_4dp);
        }
        ItemSmartGrpGridBinding accItem5 = ((LytScroll4xnV2ItemBinding) binding).accItem1;
        Intrinsics.checkNotNullExpressionValue(accItem5, "accItem1");
        Intrinsics.checkNotNull(context);
        setItemLevelData(accItem5, context, z10);
        ItemSmartGrpGridBinding accItem6 = ((LytScroll4xnV2ItemBinding) binding).accItem2;
        Intrinsics.checkNotNullExpressionValue(accItem6, "accItem2");
        setItemLevelData(accItem6, context, z10);
        ItemSmartGrpGridBinding accItem7 = ((LytScroll4xnV2ItemBinding) binding).accItem3;
        Intrinsics.checkNotNullExpressionValue(accItem7, "accItem3");
        setItemLevelData(accItem7, context, z10);
        ItemSmartGrpGridBinding accItem8 = ((LytScroll4xnV2ItemBinding) binding).accItem4;
        Intrinsics.checkNotNullExpressionValue(accItem8, "accItem4");
        setItemLevelData(accItem8, context, z10);
        ItemSmartGrpGridBinding accItem9 = ((LytScroll4xnV2ItemBinding) binding).accItem5;
        Intrinsics.checkNotNullExpressionValue(accItem9, "accItem5");
        setItemLevelData(accItem9, context, z10);
        ItemSmartGrpGridBinding accItem10 = ((LytScroll4xnV2ItemBinding) binding).accItem6;
        Intrinsics.checkNotNullExpressionValue(accItem10, "accItem6");
        setItemLevelData(accItem10, context, z10);
        ItemSmartGrpGridBinding accItem11 = ((LytScroll4xnV2ItemBinding) binding).accItem7;
        Intrinsics.checkNotNullExpressionValue(accItem11, "accItem7");
        setItemLevelData(accItem11, context, z10);
        ItemSmartGrpGridBinding accItem12 = ((LytScroll4xnV2ItemBinding) binding).accItem8;
        Intrinsics.checkNotNullExpressionValue(accItem12, "accItem8");
        setItemLevelData(accItem12, context, z10);
    }

    private final void doImageWork(ItemSmartGrpGridBinding binding, View view, int itemPos, boolean isScroll4xnV2) {
        Item item = binding.getItem();
        if (item != null) {
            SFImageView groupImageView = binding.groupImageView;
            Intrinsics.checkNotNullExpressionValue(groupImageView, "groupImageView");
            ProgrammaticIconAdsHelper.wireScrollIconCellForProgrammaticAds(this, groupImageView, item, itemPos);
            SmartGroupItemVH.doImageWork(binding.groupImageView, binding.textView, binding.tvLabel, item, view, itemPos, getmCustomAction());
            Context context = binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ProgrammaticIconAdsHelper.applyProgrammaticImageAdBinding(context, item, binding.categoryTitle, itemPos);
            setContentDescription(binding, item, itemPos, isScroll4xnV2);
        }
    }

    private final int getActualPosition(int chunkPosition, int chunkSize, int localPosition) {
        return (chunkPosition * chunkSize) + localPosition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGAImpression$lambda$6(Scroll4xnItemVH scroll4xnItemVH, Item resolved, int i10) {
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        super.handleGAImpression(resolved, i10);
    }

    private final void handleTooltipForItems(List<? extends Item> items, View view) {
        int i10 = this.CHUNK_SIZE;
        for (int i11 = 0; i11 < i10; i11++) {
            Item item = (Item) CollectionsKt.getOrNull(items, i11);
            if (item != null) {
                item.setParentPosition(view.getGaData());
            }
            handleTooltipForItem((Item) CollectionsKt.getOrNull(items, i11), getActualPosition(getPosition(), this.CHUNK_SIZE, i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void imageLoadedSuccessfully$lambda$8(Scroll4xnItemVH scroll4xnItemVH, Item resolved, int i10) {
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        super.handleGAImpression(resolved, i10);
    }

    private final void setContentDescription(ItemSmartGrpGridBinding binding, Item item, int itemPos, boolean isScroll4xnV2) {
        int i10;
        int i11 = 1;
        if (isScroll4xnV2) {
            int i12 = (itemPos % 2) + 1;
            i10 = (itemPos / 2) + 1;
            i11 = i12;
        } else {
            i10 = itemPos + 1;
        }
        LogUtils.d(TAG, "name -> " + item.getmName() + " || row -> " + i11 + " || column -> " + i10);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("in grid row ");
        sb2.append(i11);
        sb2.append(", column ");
        sb2.append(i10);
        String string = sb2.toString();
        CommonViewBindings.setAccessibilityItemContentDescription(binding.accClParent, item, item.getmName() + " " + string, string);
    }

    private final void setIconSize(android.view.View viewToResize, int containerSize) {
        ViewGroup.LayoutParams layoutParams = viewToResize.getLayoutParams();
        if (layoutParams.width == containerSize || layoutParams.height == containerSize) {
            return;
        }
        layoutParams.width = containerSize;
        layoutParams.height = containerSize;
    }

    private final void setItemLevelData(final ItemSmartGrpGridBinding binding, final Context context, boolean isScroll4xnV2) {
        binding.categoryTitle.setMinLines(2);
        binding.textView.setOnVisibilityCallback(new IOnVisibilityCallback() { // from class: net.one97.storefront.view.viewholder.NrgHOGN
            @Override // net.one97.storefront.listeners.IOnVisibilityCallback
            public final void onVisibilityVisible() {
                Scroll4xnItemVH.setItemLevelData$lambda$3(binding, context);
            }
        });
        if (isScroll4xnV2) {
            int iConvertDpToPixel = ViewUtils.convertDpToPixel(48.0f, getContext());
            SmartTextView textView = binding.textView;
            Intrinsics.checkNotNullExpressionValue(textView, "textView");
            setIconSize(textView, iConvertDpToPixel);
            SFImageView groupImageView = binding.groupImageView;
            Intrinsics.checkNotNullExpressionValue(groupImageView, "groupImageView");
            setIconSize(groupImageView, iConvertDpToPixel);
        }
        if (!"v2".equals(getStorefrontUIType())) {
            if (Intrinsics.areEqual("v1", getStorefrontUIType())) {
                binding.categoryTitle.setTextSize(0, context.getResources().getDimension(R.dimen.dimen_12dp));
            }
        } else {
            binding.categoryTitle.setTextSize(1, WidgetUtil.INSTANCE.getTitleSizeV2());
            ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
            SFRobotoTextView categoryTitle = binding.categoryTitle;
            Intrinsics.checkNotNullExpressionValue(categoryTitle, "categoryTitle");
            companion.setCustomFont(categoryTitle, getContext(), SFConstants.INTER_MEDIUM);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItemLevelData$lambda$3(ItemSmartGrpGridBinding itemSmartGrpGridBinding, Context context) {
        itemSmartGrpGridBinding.textView.setBackground(SmartGroupGridUtil.setDrawableColor(context.getResources().getColor(R.color.transparent), context));
        itemSmartGrpGridBinding.tvLabel.setBackground(CommonViewBindings.getRoundedDrawable(SFSColorUtils.getParsedColor("ffffff", context), context));
    }

    public final void bindItem(View view, int position, boolean isScroll4xnV2) {
        if (view != null) {
            List<Item> items = view.getItems();
            Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
            List listChunked = CollectionsKt.chunked(items, this.CHUNK_SIZE);
            if (position < listChunked.size()) {
                List<? extends Item> list = (List) listChunked.get(position);
                if (isScroll4xnV2) {
                    androidx.databinding.VI3TfJlk vI3TfJlk = this.binding;
                    if (vI3TfJlk instanceof LytScroll4xnV2ItemBinding) {
                        ((LytScroll4xnV2ItemBinding) vI3TfJlk).setItem1Model((Item) CollectionsKt.getOrNull(list, 0));
                        ((LytScroll4xnV2ItemBinding) this.binding).setItem2Model((Item) CollectionsKt.getOrNull(list, 1));
                        ((LytScroll4xnV2ItemBinding) this.binding).setItem3Model((Item) CollectionsKt.getOrNull(list, 2));
                        ((LytScroll4xnV2ItemBinding) this.binding).setItem4Model((Item) CollectionsKt.getOrNull(list, 3));
                        ((LytScroll4xnV2ItemBinding) this.binding).setItem5Model((Item) CollectionsKt.getOrNull(list, 4));
                        ((LytScroll4xnV2ItemBinding) this.binding).setItem6Model((Item) CollectionsKt.getOrNull(list, 5));
                        ((LytScroll4xnV2ItemBinding) this.binding).setItem7Model((Item) CollectionsKt.getOrNull(list, 6));
                        ((LytScroll4xnV2ItemBinding) this.binding).setItem8Model((Item) CollectionsKt.getOrNull(list, 7));
                        ((LytScroll4xnV2ItemBinding) this.binding).setActualPos1(Integer.valueOf(getActualPosition(position, this.CHUNK_SIZE, 0)));
                        ((LytScroll4xnV2ItemBinding) this.binding).setActualPos2(Integer.valueOf(getActualPosition(position, this.CHUNK_SIZE, 1)));
                        ((LytScroll4xnV2ItemBinding) this.binding).setActualPos3(Integer.valueOf(getActualPosition(position, this.CHUNK_SIZE, 2)));
                        ((LytScroll4xnV2ItemBinding) this.binding).setActualPos4(Integer.valueOf(getActualPosition(position, this.CHUNK_SIZE, 3)));
                        ((LytScroll4xnV2ItemBinding) this.binding).setActualPos5(Integer.valueOf(getActualPosition(position, this.CHUNK_SIZE, 4)));
                        ((LytScroll4xnV2ItemBinding) this.binding).setActualPos6(Integer.valueOf(getActualPosition(position, this.CHUNK_SIZE, 5)));
                        ((LytScroll4xnV2ItemBinding) this.binding).setActualPos7(Integer.valueOf(getActualPosition(position, this.CHUNK_SIZE, 6)));
                        ((LytScroll4xnV2ItemBinding) this.binding).setActualPos8(Integer.valueOf(getActualPosition(position, this.CHUNK_SIZE, 7)));
                        ((LytScroll4xnV2ItemBinding) this.binding).setHandler(this);
                        ((LytScroll4xnV2ItemBinding) this.binding).setView(view);
                        this.binding.executePendingBindings();
                        Objects.toString(view.getGaData());
                        handleTooltipForItems(list, view);
                        ItemSmartGrpGridBinding accItem1 = ((LytScroll4xnV2ItemBinding) this.binding).accItem1;
                        Intrinsics.checkNotNullExpressionValue(accItem1, "accItem1");
                        doImageWork(accItem1, view, getActualPosition(position, this.CHUNK_SIZE, 0), isScroll4xnV2);
                        ItemSmartGrpGridBinding accItem2 = ((LytScroll4xnV2ItemBinding) this.binding).accItem2;
                        Intrinsics.checkNotNullExpressionValue(accItem2, "accItem2");
                        doImageWork(accItem2, view, getActualPosition(position, this.CHUNK_SIZE, 1), isScroll4xnV2);
                        ItemSmartGrpGridBinding accItem3 = ((LytScroll4xnV2ItemBinding) this.binding).accItem3;
                        Intrinsics.checkNotNullExpressionValue(accItem3, "accItem3");
                        doImageWork(accItem3, view, getActualPosition(position, this.CHUNK_SIZE, 2), isScroll4xnV2);
                        ItemSmartGrpGridBinding accItem4 = ((LytScroll4xnV2ItemBinding) this.binding).accItem4;
                        Intrinsics.checkNotNullExpressionValue(accItem4, "accItem4");
                        doImageWork(accItem4, view, getActualPosition(position, this.CHUNK_SIZE, 3), isScroll4xnV2);
                        ItemSmartGrpGridBinding accItem5 = ((LytScroll4xnV2ItemBinding) this.binding).accItem5;
                        Intrinsics.checkNotNullExpressionValue(accItem5, "accItem5");
                        doImageWork(accItem5, view, getActualPosition(position, this.CHUNK_SIZE, 4), isScroll4xnV2);
                        ItemSmartGrpGridBinding accItem6 = ((LytScroll4xnV2ItemBinding) this.binding).accItem6;
                        Intrinsics.checkNotNullExpressionValue(accItem6, "accItem6");
                        doImageWork(accItem6, view, getActualPosition(position, this.CHUNK_SIZE, 5), isScroll4xnV2);
                        ItemSmartGrpGridBinding accItem7 = ((LytScroll4xnV2ItemBinding) this.binding).accItem7;
                        Intrinsics.checkNotNullExpressionValue(accItem7, "accItem7");
                        doImageWork(accItem7, view, getActualPosition(position, this.CHUNK_SIZE, 6), isScroll4xnV2);
                        ItemSmartGrpGridBinding accItem8 = ((LytScroll4xnV2ItemBinding) this.binding).accItem8;
                        Intrinsics.checkNotNullExpressionValue(accItem8, "accItem8");
                        doImageWork(accItem8, view, getActualPosition(position, this.CHUNK_SIZE, 7), isScroll4xnV2);
                        return;
                    }
                }
                androidx.databinding.VI3TfJlk vI3TfJlk2 = this.binding;
                if (vI3TfJlk2 instanceof LytScroll4xnItemBinding) {
                    ((LytScroll4xnItemBinding) vI3TfJlk2).setItem1Model((Item) CollectionsKt.getOrNull(list, 0));
                    ((LytScroll4xnItemBinding) this.binding).setItem2Model((Item) CollectionsKt.getOrNull(list, 1));
                    ((LytScroll4xnItemBinding) this.binding).setItem3Model((Item) CollectionsKt.getOrNull(list, 2));
                    ((LytScroll4xnItemBinding) this.binding).setItem4Model((Item) CollectionsKt.getOrNull(list, 3));
                    ((LytScroll4xnItemBinding) this.binding).setActualPos1(Integer.valueOf(getActualPosition(position, this.CHUNK_SIZE, 0)));
                    ((LytScroll4xnItemBinding) this.binding).setActualPos2(Integer.valueOf(getActualPosition(position, this.CHUNK_SIZE, 1)));
                    ((LytScroll4xnItemBinding) this.binding).setActualPos3(Integer.valueOf(getActualPosition(position, this.CHUNK_SIZE, 2)));
                    ((LytScroll4xnItemBinding) this.binding).setActualPos4(Integer.valueOf(getActualPosition(position, this.CHUNK_SIZE, 3)));
                    ((LytScroll4xnItemBinding) this.binding).setHandler(this);
                    ((LytScroll4xnItemBinding) this.binding).setView(view);
                    this.binding.executePendingBindings();
                    Objects.toString(view.getGaData());
                    handleTooltipForItems(list, view);
                    ItemSmartGrpGridBinding accItem9 = ((LytScroll4xnItemBinding) this.binding).accItem1;
                    Intrinsics.checkNotNullExpressionValue(accItem9, "accItem1");
                    doImageWork(accItem9, view, getActualPosition(position, this.CHUNK_SIZE, 0), isScroll4xnV2);
                    ItemSmartGrpGridBinding accItem10 = ((LytScroll4xnItemBinding) this.binding).accItem2;
                    Intrinsics.checkNotNullExpressionValue(accItem10, "accItem2");
                    doImageWork(accItem10, view, getActualPosition(position, this.CHUNK_SIZE, 1), isScroll4xnV2);
                    ItemSmartGrpGridBinding accItem11 = ((LytScroll4xnItemBinding) this.binding).accItem3;
                    Intrinsics.checkNotNullExpressionValue(accItem11, "accItem3");
                    doImageWork(accItem11, view, getActualPosition(position, this.CHUNK_SIZE, 2), isScroll4xnV2);
                    ItemSmartGrpGridBinding accItem12 = ((LytScroll4xnItemBinding) this.binding).accItem4;
                    Intrinsics.checkNotNullExpressionValue(accItem12, "accItem4");
                    doImageWork(accItem12, view, getActualPosition(position, this.CHUNK_SIZE, 3), isScroll4xnV2);
                }
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void fireOmAdsPromotionImpression(Item item, int position) {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.binding;
        SFImageView sFImageView = null;
        if (!(vI3TfJlk instanceof LytScroll4xnItemBinding)) {
            if (vI3TfJlk instanceof LytScroll4xnV2ItemBinding) {
                switch (position % this.CHUNK_SIZE) {
                    case 0:
                        sFImageView = ((LytScroll4xnV2ItemBinding) vI3TfJlk).accItem1.groupImageView;
                        break;
                    case 1:
                        sFImageView = ((LytScroll4xnV2ItemBinding) vI3TfJlk).accItem2.groupImageView;
                        break;
                    case 2:
                        sFImageView = ((LytScroll4xnV2ItemBinding) vI3TfJlk).accItem3.groupImageView;
                        break;
                    case 3:
                        sFImageView = ((LytScroll4xnV2ItemBinding) vI3TfJlk).accItem4.groupImageView;
                        break;
                    case 4:
                        sFImageView = ((LytScroll4xnV2ItemBinding) vI3TfJlk).accItem5.groupImageView;
                        break;
                    case 5:
                        sFImageView = ((LytScroll4xnV2ItemBinding) vI3TfJlk).accItem6.groupImageView;
                        break;
                    case 6:
                        sFImageView = ((LytScroll4xnV2ItemBinding) vI3TfJlk).accItem7.groupImageView;
                        break;
                    case 7:
                        sFImageView = ((LytScroll4xnV2ItemBinding) vI3TfJlk).accItem8.groupImageView;
                        break;
                }
            }
        } else {
            int i10 = position % this.CHUNK_SIZE;
            if (i10 == 0) {
                sFImageView = ((LytScroll4xnItemBinding) vI3TfJlk).accItem1.groupImageView;
            } else if (i10 == 1) {
                sFImageView = ((LytScroll4xnItemBinding) vI3TfJlk).accItem2.groupImageView;
            } else if (i10 == 2) {
                sFImageView = ((LytScroll4xnItemBinding) vI3TfJlk).accItem3.groupImageView;
            } else if (i10 == 3) {
                sFImageView = ((LytScroll4xnItemBinding) vI3TfJlk).accItem4.groupImageView;
            }
        }
        if (sFImageView != null) {
            sFImageView.toString();
            SfAdsManager.INSTANCE.submitItemForSfOmSDK(sFImageView, item, getmCustomAction());
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public android.view.View getWidgetView(Item item) {
        List<Item> items;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!this.isScroll4xnV2) {
            return super.getWidgetView(item);
        }
        androidx.databinding.VI3TfJlk vI3TfJlk = this.binding;
        LytScroll4xnV2ItemBinding lytScroll4xnV2ItemBinding = vI3TfJlk instanceof LytScroll4xnV2ItemBinding ? (LytScroll4xnV2ItemBinding) vI3TfJlk : null;
        View view = lytScroll4xnV2ItemBinding != null ? lytScroll4xnV2ItemBinding.getView() : null;
        Integer numValueOf = (view == null || (items = view.getItems()) == null) ? null : Integer.valueOf(items.indexOf(item));
        if (numValueOf == null) {
            return null;
        }
        if (numValueOf.intValue() != -1) {
            return numValueOf.intValue() % 2 == 0 ? lytScroll4xnV2ItemBinding.llTop : lytScroll4xnV2ItemBinding.llBottom;
        }
        LogUtils.d(TAG, item.getmName() + " index NA for " + this);
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder
    public android.view.View getWidgetViewForTooltip(Item item) {
        List<Item> items;
        List<Item> items2;
        Intrinsics.checkNotNullParameter(item, "item");
        boolean z10 = this.isScroll4xnV2;
        Integer numValueOf = null;
        if (!z10) {
            androidx.databinding.VI3TfJlk vI3TfJlk = this.binding;
            if (vI3TfJlk instanceof LytScroll4xnItemBinding) {
                View view = ((LytScroll4xnItemBinding) vI3TfJlk).getView();
                if (view != null && (items2 = view.getItems()) != null) {
                    numValueOf = Integer.valueOf(items2.indexOf(item));
                }
                LogUtils.d(TAG, item.getmName() + numValueOf);
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    androidx.databinding.VI3TfJlk vI3TfJlk2 = this.binding;
                    List listListOf = CollectionsKt.listOf((Object[]) new ItemSmartGrpGridBinding[]{((LytScroll4xnItemBinding) vI3TfJlk2).accItem1, ((LytScroll4xnItemBinding) vI3TfJlk2).accItem2, ((LytScroll4xnItemBinding) vI3TfJlk2).accItem3, ((LytScroll4xnItemBinding) vI3TfJlk2).accItem4});
                    int i10 = iIntValue % this.CHUNK_SIZE;
                    if (i10 < listListOf.size()) {
                        return ((ItemSmartGrpGridBinding) listListOf.get(i10)).getRoot();
                    }
                }
            }
        } else if (z10) {
            androidx.databinding.VI3TfJlk vI3TfJlk3 = this.binding;
            if (vI3TfJlk3 instanceof LytScroll4xnV2ItemBinding) {
                View view2 = ((LytScroll4xnV2ItemBinding) vI3TfJlk3).getView();
                if (view2 != null && (items = view2.getItems()) != null) {
                    numValueOf = Integer.valueOf(items.indexOf(item));
                }
                LogUtils.d(TAG, item.getmName() + numValueOf);
                if (numValueOf != null) {
                    int iIntValue2 = numValueOf.intValue();
                    androidx.databinding.VI3TfJlk vI3TfJlk4 = this.binding;
                    List listListOf2 = CollectionsKt.listOf((Object[]) new ItemSmartGrpGridBinding[]{((LytScroll4xnV2ItemBinding) vI3TfJlk4).accItem1, ((LytScroll4xnV2ItemBinding) vI3TfJlk4).accItem2, ((LytScroll4xnV2ItemBinding) vI3TfJlk4).accItem3, ((LytScroll4xnV2ItemBinding) vI3TfJlk4).accItem4, ((LytScroll4xnV2ItemBinding) vI3TfJlk4).accItem5, ((LytScroll4xnV2ItemBinding) vI3TfJlk4).accItem6, ((LytScroll4xnV2ItemBinding) vI3TfJlk4).accItem7, ((LytScroll4xnV2ItemBinding) vI3TfJlk4).accItem8});
                    int i11 = iIntValue2 % this.CHUNK_SIZE;
                    if (i11 < listListOf2.size()) {
                        return ((ItemSmartGrpGridBinding) listListOf2.get(i11)).getRoot();
                    }
                }
            }
        }
        return super.getWidgetView(item);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void handleGAImpression(Item item, int position) {
        if (item == null || !ProgrammaticIconAdsHelper.shouldDeferStandardImpression(item)) {
            super.handleGAImpression(item, position);
        } else {
            item.getmId();
            ProgrammaticIconAdsHelper.fireDeferredImpressionIfImageAlreadyLoaded(item, position, new ProgrammaticIconAdsHelper.ProgrammaticIconImpressionHandler() { // from class: net.one97.storefront.view.viewholder.IWl30kg
                @Override // net.one97.storefront.utils.ProgrammaticIconAdsHelper.ProgrammaticIconImpressionHandler
                public final void fireImpression(Item item2, int i10) {
                    Scroll4xnItemVH.handleGAImpression$lambda$6(this.eszJ2B0a, item2, i10);
                }
            });
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void imageLoadedSuccessfully(Item item, boolean isSuccessful) {
        super.imageLoadedSuccessfully(item, isSuccessful);
        Context context = getContext();
        if (context == null) {
            return;
        }
        ProgrammaticIconAdsHelper.handleProgrammaticIconImageLoadResult(context, item, item != null ? item.getViewPortPosition() : -1, isSuccessful, new ProgrammaticIconAdsHelper.ProgrammaticIconImpressionHandler() { // from class: net.one97.storefront.view.viewholder.TeLT1
            @Override // net.one97.storefront.utils.ProgrammaticIconAdsHelper.ProgrammaticIconImpressionHandler
            public final void fireImpression(Item item2, int i10) {
                Scroll4xnItemVH.imageLoadedSuccessfully$lambda$8(this.eszJ2B0a, item2, i10);
            }
        });
    }
}
