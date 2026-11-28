package net.one97.storefront.view.viewholder;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.cashback.offers.GenericOfferAdapter;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.GenericOffersLayoutBinding;
import net.one97.storefront.databinding.WidgetHeaderLayoutBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.Utils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0014J\u0012\u0010.\u001a\u00020+2\b\b\u0002\u0010/\u001a\u000200H\u0002J\u0006\u00101\u001a\u00020+J\u0010\u00102\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0016J\u0010\u00103\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0016J\u0010\u00104\u001a\u00020+2\u0006\u0010/\u001a\u000200H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lnet/one97/storefront/view/viewholder/GenericOfferViewHolder;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "Lnet/one97/storefront/view/viewholder/ViewAllClickListener;", "viewBinding", "Lnet/one97/storefront/databinding/GenericOffersLayoutBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/GenericOffersLayoutBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getViewBinding", "()Lnet/one97/storefront/databinding/GenericOffersLayoutBinding;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "setGaListener", "(Lnet/one97/storefront/listeners/IGAHandlerListener;)V", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "VERTICAL_NAME", "", "COLOR_WHITE_STR", "COLOR_DARK_STR", "NONE", "VIEW_ALL_CLICKED", "adapter", "Lnet/one97/storefront/cashback/offers/GenericOfferAdapter;", "getAdapter", "()Lnet/one97/storefront/cashback/offers/GenericOfferAdapter;", "setAdapter", "(Lnet/one97/storefront/cashback/offers/GenericOfferAdapter;)V", "deeplink", "eventLabel", "getEventLabel", "()Ljava/lang/String;", "setEventLabel", "(Ljava/lang/String;)V", "eventLabel2", "getEventLabel2", "setEventLabel2", "widgetHeaderLayoutBinding", "Lnet/one97/storefront/databinding/WidgetHeaderLayoutBinding;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "onItemClicked", "fromChild", "", "sendEvent", "startShimmer", "stopShimmer", "onClick", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GenericOfferViewHolder extends SFItemRVViewHolder implements ViewAllClickListener {
    public static final int $stable = 8;
    private final String COLOR_DARK_STR;
    private final String COLOR_WHITE_STR;
    private final String NONE;
    private final String VERTICAL_NAME;
    private final String VIEW_ALL_CLICKED;
    private GenericOfferAdapter adapter;
    private final CustomAction customAction;
    private String deeplink;
    private String eventLabel;
    private String eventLabel2;
    private IGAHandlerListener gaListener;
    private final GenericOffersLayoutBinding viewBinding;
    private WidgetHeaderLayoutBinding widgetHeaderLayoutBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericOfferViewHolder(GenericOffersLayoutBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        ViewStub viewStubRjljd6i;
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.VERTICAL_NAME = "vertical_name";
        this.COLOR_WHITE_STR = "#FFFFFF";
        this.COLOR_DARK_STR = "#202020";
        this.NONE = "\\/";
        this.VIEW_ALL_CLICKED = "View All_clicked";
        this.adapter = new GenericOfferAdapter(this.gaListener, customAction, this);
        String storefrontUIType = getStorefrontUIType();
        if (storefrontUIType == null || !StringsKt.equals(storefrontUIType, "v2", true)) {
            return;
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        ConstraintLayout parentLayout = viewBinding.parentLayout;
        Intrinsics.checkNotNullExpressionValue(parentLayout, "parentLayout");
        WidgetUtil.setWidgetContainerPadding$default(widgetUtil, parentLayout, 0.0f, p497q7.LNd998w.osx7Pl0E(0), 0.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2(), 10, null);
        RecyclerView recyclerView = viewBinding.recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        WidgetUtil.setWidgetContainerPadding$default(widgetUtil, recyclerView, widgetUtil.getWLeftRightMarginV2(), 0.0f, 0.0f, 0.0f, 28, null);
        ViewGroup.LayoutParams layoutParams = viewBinding.recyclerView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
        viewBinding.headerViewStub.q1ORKN(new ViewStub.OnInflateListener() { // from class: net.one97.storefront.view.viewholder.RNKsLmd
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                GenericOfferViewHolder._init_$lambda$1(this.eszJ2B0a, viewStub, view);
            }
        });
        androidx.databinding.Gyx10a headerViewStub = viewBinding.headerViewStub;
        Intrinsics.checkNotNullExpressionValue(headerViewStub, "headerViewStub");
        if (headerViewStub.rjljd6i() == null || headerViewStub.zPJpxWz() || (viewStubRjljd6i = headerViewStub.rjljd6i()) == null) {
            return;
        }
        viewStubRjljd6i.inflate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(GenericOfferViewHolder genericOfferViewHolder, ViewStub viewStub, View view) {
        androidx.databinding.VI3TfJlk vI3TfJlkDUI84 = genericOfferViewHolder.viewBinding.headerViewStub.dUI84();
        Intrinsics.checkNotNull(vI3TfJlkDUI84, "null cannot be cast to non-null type net.one97.storefront.databinding.WidgetHeaderLayoutBinding");
        WidgetHeaderLayoutBinding widgetHeaderLayoutBinding = (WidgetHeaderLayoutBinding) vI3TfJlkDUI84;
        genericOfferViewHolder.widgetHeaderLayoutBinding = widgetHeaderLayoutBinding;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        WidgetHeaderLayoutBinding widgetHeaderLayoutBinding2 = null;
        if (widgetHeaderLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetHeaderLayoutBinding");
            widgetHeaderLayoutBinding = null;
        }
        ConstraintLayout accClParent = widgetHeaderLayoutBinding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
        WidgetUtil.setWidgetContainerPadding$default(widgetUtil, accClParent, 0.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2(), 0.0f, p497q7.LNd998w.osx7Pl0E(0), 10, null);
        ViewGroup.LayoutParams layoutParams = genericOfferViewHolder.viewBinding.recyclerView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        WidgetHeaderLayoutBinding widgetHeaderLayoutBinding3 = genericOfferViewHolder.widgetHeaderLayoutBinding;
        if (widgetHeaderLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetHeaderLayoutBinding");
        } else {
            widgetHeaderLayoutBinding2 = widgetHeaderLayoutBinding3;
        }
        layoutParams2.zPJpxWz = widgetHeaderLayoutBinding2.getRoot().getId();
    }

    private final void onItemClicked(boolean fromChild) {
        if (this.deeplink != null) {
            Item item = new Item();
            item.setmUrl(this.deeplink);
            SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(this.viewBinding.getRoot().getContext(), this.customAction), item);
            if (fromChild) {
                return;
            }
            sendEvent();
        }
    }

    public static /* synthetic */ void onItemClicked$default(GenericOfferViewHolder genericOfferViewHolder, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        genericOfferViewHolder.onItemClicked(z10);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        String bgColor;
        String bgColor2;
        Integer parsedColor;
        String str;
        Integer parsedColor2;
        String titleTextColor;
        Integer parsedColor3;
        super.doBinding(view);
        if (view != null) {
            view.getItems().size();
        }
        this.viewBinding.setView(view);
        this.viewBinding.setHandler(this);
        this.viewBinding.viewTitle.setVisibility(0);
        this.viewBinding.recyclerView.setVisibility(0);
        this.viewBinding.viewAll.setVisibility(8);
        if (view != null) {
            String seourl = view.getmSeeAllSeoUrl();
            if (seourl == null) {
                seourl = view.getSeourl();
            }
            this.deeplink = seourl;
            Properties properties = view.getProperties();
            this.viewBinding.viewAll.setVisibility((properties == null || !properties.isShowViewAll()) ? 8 : 0);
            this.eventLabel = view.getId().toString();
            this.eventLabel2 = view.getTitle();
            List<Item> items = view.getItems();
            if (items != null) {
                if (items.size() > 0) {
                    this.viewBinding.viewTitle.setText(view.getTitle());
                    String str2 = this.deeplink;
                    if (str2 != null && str2.length() != 0 && items.size() > 7) {
                        List<Item> listSubList = items.subList(0, 7);
                        int itemListSize = items.get(0).getItemListSize();
                        Item.LayoutData layout = items.get(0).getLayout();
                        Item item = new Item();
                        item.setmTitle(this.viewBinding.getRoot().getContext().getString(R.string.more_offers));
                        item.setmName(this.viewBinding.getRoot().getContext().getString(R.string.view_all));
                        item.setEventLabelGA(view.getId().toString());
                        item.setEventLabel2GA(view.getTitle());
                        item.setGaData(view.getGaData());
                        item.setItemListSize(itemListSize);
                        item.setLayout(layout);
                        SFUtils sFUtils = SFUtils.INSTANCE;
                        Long id2 = view.getId();
                        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                        item.setmId(String.valueOf(sFUtils.getViewId(id2.longValue(), 8, view.getTitle())));
                        listSubList.add(item);
                        items = listSubList;
                    }
                    this.viewBinding.viewAll.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.AfGFIA
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            GenericOfferViewHolder.onItemClicked$default(this.njNibPNp, false, 1, null);
                        }
                    });
                    int i10 = R.color.home_text_color;
                    TextView textView = this.viewBinding.viewTitle;
                    MetaLayout metaLayout = view.getmMetaLayout();
                    textView.setTextColor((metaLayout == null || (titleTextColor = metaLayout.getTitleTextColor()) == null || (parsedColor3 = ExtensionUtils.INSTANCE.toParsedColor(titleTextColor)) == null) ? fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), i10) : parsedColor3.intValue());
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    MetaLayout metaLayout2 = view.getmMetaLayout();
                    if (metaLayout2 != null && (str = metaLayout2.getmBoundaryColor()) != null && (parsedColor2 = ExtensionUtils.INSTANCE.toParsedColor(str)) != null) {
                        gradientDrawable.setStroke((int) Utils.dp2px(1.0f), parsedColor2.intValue());
                    }
                    int i11 = R.color.color_fafafa;
                    MetaLayout metaLayout3 = view.getmMetaLayout();
                    gradientDrawable.setColor((metaLayout3 == null || (bgColor2 = metaLayout3.getBgColor()) == null || (parsedColor = ExtensionUtils.INSTANCE.toParsedColor(bgColor2)) == null) ? fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), i11) : parsedColor.intValue());
                    this.viewBinding.parentLayout.setBackground(gradientDrawable);
                    this.viewBinding.shimmerLayout.setBackground(gradientDrawable);
                    String str3 = this.COLOR_WHITE_STR;
                    MetaLayout metaLayout4 = view.getmMetaLayout();
                    if (metaLayout4 != null && (bgColor = metaLayout4.getBgColor()) != null) {
                        str3 = bgColor;
                    }
                    this.adapter.updateItems(items, str3, getAdapterPosition());
                    RecyclerView recyclerView = this.viewBinding.recyclerView;
                    Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
                    recyclerView.setLayoutManager(new LinearLayoutManager(this.viewBinding.getRoot().getContext(), 0, false));
                    recyclerView.setAdapter(this.adapter);
                } else {
                    this.viewBinding.viewTitle.setVisibility(8);
                    this.viewBinding.viewAll.setVisibility(8);
                    this.viewBinding.recyclerView.setVisibility(8);
                }
            }
        }
        SFUtils sFUtils2 = SFUtils.INSTANCE;
        CustomAction customAction = this.customAction;
        RecyclerView recyclerView2 = this.viewBinding.recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView2, "recyclerView");
        SFUtils.setScrollObserverForImpression$default(sFUtils2, customAction, recyclerView2, null, null, 12, null);
    }

    public final GenericOfferAdapter getAdapter() {
        return this.adapter;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final String getEventLabel() {
        return this.eventLabel;
    }

    public final String getEventLabel2() {
        return this.eventLabel2;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final GenericOffersLayoutBinding getViewBinding() {
        return this.viewBinding;
    }

    @Override // net.one97.storefront.view.viewholder.ViewAllClickListener
    public void onClick(boolean fromChild) {
        onItemClicked(fromChild);
    }

    public final void sendEvent() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", ViewHolderFactory.TYPE_CASHBACK_OFFER_WIDGET);
        map.put("event_action", this.VIEW_ALL_CLICKED);
        map.put("user_id", SFArtifact.getInstance().getCommunicationListener().getUserId(this.viewBinding.getRoot().getContext()));
        map.put(this.VERTICAL_NAME, this.NONE);
        map.put("screenName", this.NONE);
        String str = this.eventLabel;
        if (str != null) {
            map.put("event_label", str);
        }
        String str2 = this.eventLabel2;
        if (str2 != null) {
            map.put("event_label2", str2);
        }
        map.put("storefront_ui_type", getStorefrontUIType());
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, this.viewBinding.getRoot().getContext());
    }

    public final void setAdapter(GenericOfferAdapter genericOfferAdapter) {
        Intrinsics.checkNotNullParameter(genericOfferAdapter, "<set-?>");
        this.adapter = genericOfferAdapter;
    }

    public final void setEventLabel(String str) {
        this.eventLabel = str;
    }

    public final void setEventLabel2(String str) {
        this.eventLabel2 = str;
    }

    public final void setGaListener(IGAHandlerListener iGAHandlerListener) {
        this.gaListener = iGAHandlerListener;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.startShimmer(view);
        this.viewBinding.shimmerView.setVisibility(0);
        this.viewBinding.shimmerLayout.yxejkub();
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.stopShimmer(view);
        this.viewBinding.shimmerView.setVisibility(8);
        this.viewBinding.shimmerLayout.mTWLV();
    }
}
