package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.ads.SfAdsManager;
import net.one97.storefront.client.SFRVAdapter;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.databinding.ItemComboReminderBinding;
import net.one97.storefront.databinding.ItemComboReminderChildBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.DeeplLinkHandler;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\u0012\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u001aH\u0016J,\u0010\"\u001a\u00020\u001c2\u001a\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u001a\u0018\u00010$j\n\u0012\u0004\u0012\u00020\u001a\u0018\u0001`%2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001a\u0010&\u001a\u00020\u001c2\b\u0010'\u001a\u0004\u0018\u00010\u001a2\u0006\u0010(\u001a\u00020\rH\u0002J\b\u0010)\u001a\u00020\rH\u0002J\u0010\u0010*\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010+\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J,\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020\r2\b\b\u0002\u00101\u001a\u00020\u0013H\u0002J(\u00102\u001a\u00020\u001c2\u0016\u00103\u001a\u0012\u0012\u0004\u0012\u00020\u001a0$j\b\u0012\u0004\u0012\u00020\u001a`%2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u00104\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u000e\u00105\u001a\u00020\u001c2\u0006\u00106\u001a\u00020\u001eJ\u0010\u00107\u001a\u00020\u001c2\u0006\u00106\u001a\u00020\u001eH\u0004J\u0010\u00108\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\rH\u0002J\u001a\u0010:\u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010\u001a2\u0006\u0010;\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboReminderVH;", "Lnet/one97/storefront/view/viewholder/SFReminderBaseVH;", "binding", "Lnet/one97/storefront/databinding/ItemComboReminderBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "parent", "Landroid/view/ViewGroup;", "adapter", "Lnet/one97/storefront/client/SFRVAdapter;", "noOfSubViews", "", "<init>", "(Lnet/one97/storefront/databinding/ItemComboReminderBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Landroid/view/ViewGroup;Lnet/one97/storefront/client/SFRVAdapter;I)V", "itemWidth", "itemHeight", "loadFallbackBanner", "", "fallBackBannerPresent", "heightPerPixelsPercentage", "", "parentPos", "", "bannerItem", "Lnet/one97/storefront/modal/sfcommon/Item;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "getWidgetView", "Landroid/view/View;", TooltipItemAddressModel.TYPE_ITEM, "renderReminderUI", "reminderList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "renderFallbackBannerUI", "data", "pos", "getReminderSectionHeight", "updateUiIfRequired", "setReminderBG", "loadImage", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "imageView", "Landroid/widget/ImageView;", "cornerRadius", "changeScale", "updateItemsAfterRefreshReminder", "filteredList", "updateWidgetNoReminderItemLeft", "handleReminderViewAllClick", "mView", "sendReminderViewAllClickEvent", "setReminderViewHeight", "height", "fireOmAdsPromotionImpression", "position", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StaticComboReminderVH extends SFReminderBaseVH {
    private final SFRVAdapter adapter;
    private Item bannerItem;
    private final ItemComboReminderBinding binding;
    private final CustomAction customAction;
    private boolean fallBackBannerPresent;
    private final IGAHandlerListener gaListener;
    private double heightPerPixelsPercentage;
    private int itemHeight;
    private int itemWidth;
    private boolean loadFallbackBanner;
    private String parentPos;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<String> MAP = CollectionsKt.listOf((Object[]) new String[]{SFConstants.RECCO_TYPE, SFConstants.BANNER_TYPE});

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnet/one97/storefront/view/viewholder/StaticComboReminderVH$Companion;", "", "<init>", "()V", "MAP", "", "", "getMAP", "()Ljava/util/List;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<String> getMAP() {
            return StaticComboReminderVH.MAP;
        }

        private Companion() {
        }
    }

    public /* synthetic */ StaticComboReminderVH(ItemComboReminderBinding itemComboReminderBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, ViewGroup viewGroup, SFRVAdapter sFRVAdapter, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(itemComboReminderBinding, iGAHandlerListener, customAction, viewGroup, sFRVAdapter, (i11 & 32) != 0 ? 2 : i10);
    }

    private final int getReminderSectionHeight() {
        return MathKt.roundToInt(this.heightPerPixelsPercentage * ((double) 68));
    }

    private final void loadImage(String imageUrl, ImageView imageView, int cornerRadius, boolean changeScale) {
        ClickableRVChildViewHolder.setImageUrl(imageView, imageUrl, cornerRadius, changeScale, true, R.drawable.picasso_default_placeholder, getContext(), false, this.customAction, true);
    }

    public static /* synthetic */ void loadImage$default(StaticComboReminderVH staticComboReminderVH, String str, ImageView imageView, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        staticComboReminderVH.loadImage(str, imageView, i10, z10);
    }

    private final void renderFallbackBannerUI(final Item data, int pos) {
        Objects.toString(data);
        this.binding.clFirst.setVisibility(0);
        if (this.binding == null || data == null) {
            return;
        }
        data.setGparentPos(this.parentPos);
        String str = data.getmImageUrl();
        Intrinsics.checkNotNullExpressionValue(str, "getmImageUrl(...)");
        SFBaseImageView ivBanner = this.binding.ivBanner;
        Intrinsics.checkNotNullExpressionValue(ivBanner, "ivBanner");
        loadImage(str, ivBanner, 12, true);
        this.binding.ivBanner.setContentDescription(data.getDescription());
        this.binding.ivBanner.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.ZNtCTIY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StaticComboReminderVH.renderFallbackBannerUI$lambda$5$lambda$4(data, this, view);
            }
        });
        handleGAImpression(data, pos);
        this.binding.ivBanner.setVisibility(0);
        setReminderViewHeight(getReminderSectionHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderFallbackBannerUI$lambda$5$lambda$4(Item item, StaticComboReminderVH staticComboReminderVH, View view) {
        DeeplLinkHandler.Companion.handleDeepLink$default(DeeplLinkHandler.INSTANCE, item, 0, staticComboReminderVH.gaListener, item.getGaData(), CustomActionHelper.INSTANCE.getHostActivity(staticComboReminderVH.itemView.getContext(), staticComboReminderVH.customAction), null, 32, null);
    }

    private final void renderReminderUI(ArrayList<Item> reminderList, net.one97.storefront.modal.sfcommon.View view) {
        if (reminderList != null) {
            reminderList.size();
        }
        this.binding.setItem1Model(null);
        this.binding.setItem2Model(null);
        ArrayList filteredItemList$default = RecoUtils.getFilteredItemList$default(new RecoUtils(), reminderList, false, 2, null);
        if (filteredItemList$default != null) {
            filteredItemList$default.size();
            if (this.binding == null || filteredItemList$default.isEmpty()) {
                this.loadFallbackBanner = true;
            } else {
                Iterator it2 = filteredItemList$default.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Item item = (Item) it2.next();
                    this.loadFallbackBanner = false;
                    Item item1Model = this.binding.getItem1Model();
                    Item item2Model = this.binding.getItem2Model();
                    Objects.toString(item1Model);
                    Objects.toString(item2Model);
                    if (this.binding.getItem1Model() == null) {
                        item.setGparentPos(this.parentPos);
                        this.binding.setItem1Model(item);
                        this.binding.setActualPos1(0);
                        handleGAImpression(item, 0);
                    } else if (this.binding.getItem2Model() == null) {
                        item.setGparentPos(this.parentPos);
                        this.binding.setItem2Model(item);
                        this.binding.setActualPos2(1);
                        handleGAImpression(item, 1);
                    }
                }
                this.binding.ivBanner.setVisibility(8);
            }
        }
        updateUiIfRequired(view);
    }

    private final void setReminderBG(net.one97.storefront.modal.sfcommon.View view) {
        MetaLayout metaLayout;
        MetaLayout metaLayout2;
        if (this.binding != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int[] gradientColorArray = WidgetUtil.getGradientColorArray(view, context);
            if (gradientColorArray != null) {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, gradientColorArray);
                gradientDrawable.setCornerRadius(ViewUtils.convertDpToPixel(12.0f, getContext()));
                this.binding.clFirst.setBackground(gradientDrawable);
                return;
            }
            LinearLayout linearLayout = this.binding.clFirst;
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String bgColor = null;
            int parsedColor = SFSColorUtils.getParsedColor((view == null || (metaLayout2 = view.getmMetaLayout()) == null) ? null : metaLayout2.getmBoundaryColor(), getContext(), R.color.transparent);
            if (view != null && (metaLayout = view.getmMetaLayout()) != null) {
                bgColor = metaLayout.getBgColor();
            }
            linearLayout.setBackground(widgetUtil.getWidgetBackground(context2, parsedColor, SFSColorUtils.getParsedColor(bgColor, getContext(), R.color.sf_white), 2));
        }
    }

    private final void setReminderViewHeight(int height) {
        this.binding.clFirst.getLayoutParams().height = height;
        int i10 = height / 2;
        this.binding.accItem1.getRoot().getLayoutParams().height = i10;
        this.binding.accItem2.getRoot().getLayoutParams().height = i10;
    }

    private final void updateUiIfRequired(net.one97.storefront.modal.sfcommon.View view) {
        boolean z10 = this.binding.getItem1Model() != null;
        boolean z11 = this.binding.getItem2Model() != null;
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        if (!items.isEmpty() && z10 && !z11) {
            this.binding.clFirst.getLayoutParams().height = getReminderSectionHeight() / 2;
            return;
        }
        List<Item> items2 = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items2, "getItems(...)");
        if (!items2.isEmpty() && z10 && z11) {
            setReminderViewHeight(getReminderSectionHeight());
        } else {
            setReminderViewHeight(getReminderSectionHeight());
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFReminderBaseVH, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        super.doBinding(view);
        this.loadFallbackBanner = false;
        this.fallBackBannerPresent = false;
        if (view != null) {
            setView(view);
            this.parentPos = view.getParentPos();
            getReminderItemList().clear();
            List<Item> items = view.getItems();
            if (items != null) {
                for (Item item : items) {
                    if (StringsKt.equals(SFConstants.RECCO_TYPE, item.getItemType(), true)) {
                        getReminderItemList().add(item);
                    } else if (StringsKt.equals(SFConstants.BANNER_TYPE, item.getItemType(), true)) {
                        this.fallBackBannerPresent = true;
                        this.bannerItem = item;
                    }
                }
            }
            renderReminderUI(getReminderItemList(), view);
            boolean z10 = this.fallBackBannerPresent;
            if (!z10 && this.loadFallbackBanner) {
                this.binding.clFirst.setVisibility(8);
            } else if (z10 && this.loadFallbackBanner) {
                renderFallbackBannerUI(this.bannerItem, 0);
            } else if (this.loadFallbackBanner) {
                this.binding.ivBanner.setVisibility(8);
            } else {
                setReminderBG(view);
            }
            this.binding.setHandler(this);
            this.binding.setView(view);
            this.binding.executePendingBindings();
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void fireOmAdsPromotionImpression(Item item, int position) {
        Intrinsics.checkNotNull(item);
        item.getParentType();
        if (this.fallBackBannerPresent && this.loadFallbackBanner) {
            SfAdsManager sfAdsManager = SfAdsManager.INSTANCE;
            SFBaseImageView ivBanner = this.binding.ivBanner;
            Intrinsics.checkNotNullExpressionValue(ivBanner, "ivBanner");
            sfAdsManager.submitItemForSfOmSDK(ivBanner, item, getmCustomAction());
            return;
        }
        if (this.loadFallbackBanner) {
            return;
        }
        if (position == 0) {
            SfAdsManager sfAdsManager2 = SfAdsManager.INSTANCE;
            SFBaseImageView imageViewTop = this.binding.accItem1.imageViewTop;
            Intrinsics.checkNotNullExpressionValue(imageViewTop, "imageViewTop");
            sfAdsManager2.submitItemForSfOmSDK(imageViewTop, item, getmCustomAction());
            return;
        }
        if (position != 1) {
            return;
        }
        SfAdsManager sfAdsManager3 = SfAdsManager.INSTANCE;
        SFBaseImageView imageViewTop2 = this.binding.accItem2.imageViewTop;
        Intrinsics.checkNotNullExpressionValue(imageViewTop2, "imageViewTop");
        sfAdsManager3.submitItemForSfOmSDK(imageViewTop2, item, getmCustomAction());
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public View getWidgetView(Item item) {
        ItemComboReminderChildBinding itemComboReminderChildBinding;
        ItemComboReminderChildBinding itemComboReminderChildBinding2;
        List<Item> items;
        Intrinsics.checkNotNullParameter(item, "item");
        ItemComboReminderBinding itemComboReminderBinding = this.binding;
        if (itemComboReminderBinding == null) {
            itemComboReminderBinding = null;
        }
        net.one97.storefront.modal.sfcommon.View view = getView();
        Integer numValueOf = (view == null || (items = view.getItems()) == null) ? null : Integer.valueOf(items.indexOf(item));
        LogUtils.d("StaticComboReminderVH", item.getmName() + " " + numValueOf);
        if (numValueOf == null) {
            return super.getWidgetView(item);
        }
        if (numValueOf.intValue() == -1) {
            LogUtils.d("StaticComboReminderVH", item.getmName() + " index NA for " + this);
            return null;
        }
        if (numValueOf.intValue() == 0) {
            if (itemComboReminderBinding == null || (itemComboReminderChildBinding2 = itemComboReminderBinding.accItem1) == null) {
                return null;
            }
            return itemComboReminderChildBinding2.getRoot();
        }
        if (itemComboReminderBinding == null || (itemComboReminderChildBinding = itemComboReminderBinding.accItem2) == null) {
            return null;
        }
        return itemComboReminderChildBinding.getRoot();
    }

    public final void handleReminderViewAllClick(net.one97.storefront.modal.sfcommon.View mView) {
        Intrinsics.checkNotNullParameter(mView, "mView");
        if (mView.isValidVewAllData()) {
            viewAllRedirection(mView);
            sendReminderViewAllClickEvent(mView);
        }
    }

    public final void sendReminderViewAllClickEvent(net.one97.storefront.modal.sfcommon.View mView) {
        ViewTab viewTab;
        Intrinsics.checkNotNullParameter(mView, "mView");
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        net.one97.storefront.modal.sfcommon.View view = getView();
        communicationListener.sendCustomEventWithMap("custom_event", ClickableRVChildViewHolder.getEventMap(mView, SFConstants.COMBO_REMINDER_VIEWTAB_CLICKED, SFConstants.CATEGORY_COMBO_REMINDER_VIEWTAB_CLICKED, (view == null || (viewTab = view.getViewTab()) == null) ? null : viewTab.getLabel()), getContext());
    }

    @Override // net.one97.storefront.view.viewholder.SFReminderBaseVH
    public void updateItemsAfterRefreshReminder(ArrayList<Item> filteredList, net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(filteredList, "filteredList");
        Intrinsics.checkNotNullParameter(view, "view");
        setReminderItemList(filteredList);
        renderReminderUI(getReminderItemList(), view);
        Unit unit = Unit.INSTANCE;
        this.binding.executePendingBindings();
    }

    @Override // net.one97.storefront.view.viewholder.SFReminderBaseVH
    public void updateWidgetNoReminderItemLeft(net.one97.storefront.modal.sfcommon.View view) {
        Item item;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!this.fallBackBannerPresent || (item = this.bannerItem) == null) {
            this.adapter.notifyModelRemovedWithModel(getAbsoluteAdapterPosition(), view);
        } else {
            this.loadFallbackBanner = true;
            renderFallbackBannerUI(item, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticComboReminderVH(ItemComboReminderBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, ViewGroup parent, SFRVAdapter adapter, int i10) {
        float f10;
        float itemRightMargin;
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.binding = binding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.adapter = adapter;
        this.itemWidth = -1;
        this.itemHeight = -1;
        Pair<Integer, Integer> pair = StaticComboVH.Companion.getMAP().get(ViewHolderFactory.TYPE_COMBO_REMINDER);
        int iIntValue = pair != null ? pair.getSecond().intValue() : 50;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        double ratioForComboStatic = widgetUtil.getRatioForComboStatic(iIntValue);
        String storefrontUIType = getStorefrontUIType();
        Intrinsics.checkNotNullExpressionValue(storefrontUIType, "getStorefrontUIType(...)");
        int iCalculateItemWidth = widgetUtil.calculateItemWidth(parent, parent, iIntValue, storefrontUIType, i10);
        this.itemWidth = iCalculateItemWidth;
        this.itemHeight = (int) (((double) iCalculateItemWidth) * ratioForComboStatic);
        binding.getRoot().getLayoutParams().width = this.itemWidth;
        binding.getRoot().getLayoutParams().height = this.itemHeight;
        if ("v2".equals(getStorefrontUIType())) {
            f10 = this.itemHeight;
            itemRightMargin = parent.getContext().getResources().getDimension(R.dimen.dimen_12dp);
        } else {
            f10 = this.itemHeight;
            itemRightMargin = widgetUtil.getItemRightMargin();
        }
        this.heightPerPixelsPercentage = ((double) (f10 - itemRightMargin)) / ((double) 100);
        setReminderViewHeight(getReminderSectionHeight());
        binding.ivBanner.getLayoutParams().height = getReminderSectionHeight();
        binding.llTabChild.getLayoutParams().height = MathKt.roundToInt(this.heightPerPixelsPercentage * ((double) 32));
    }
}
