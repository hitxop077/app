package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.LytTravelWidgetItemBinding;
import net.one97.storefront.databinding.LytTravelWidgetItemHotelBinding;
import net.one97.storefront.databinding.LytTravelWidgetItemSdBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\u001c\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u001a\u0010 \u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u0019R\u001a\u0010\"\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010\u0019¨\u0006$"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFTravelWidgetItemVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "Landroidx/databinding/VI3TfJlk;", "binding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "eventLabel3", "", "fireCustomClickEvent", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;)V", "", "position", "bindItem", "(Lnet/one97/storefront/modal/sfcommon/Item;I)V", "Landroidx/databinding/VI3TfJlk;", "TRAVEL_EVENT_ACTION", "Ljava/lang/String;", "getTRAVEL_EVENT_ACTION", "()Ljava/lang/String;", "TRAVEL_EVENT_CATEGORY", "getTRAVEL_EVENT_CATEGORY", Ac.RFQ3AA8.GTM_KEY_TO, "getTO", "FROM", "getFROM", "RECENT_SEARCH", "getRECENT_SEARCH", "NEW_SEARCH", "getNEW_SEARCH", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFTravelWidgetItemVH extends SFItemRVViewHolder {
    public static final int $stable = 8;
    private final String FROM;
    private final String NEW_SEARCH;
    private final String RECENT_SEARCH;
    private final String TO;
    private final String TRAVEL_EVENT_ACTION;
    private final String TRAVEL_EVENT_CATEGORY;
    private final androidx.databinding.VI3TfJlk binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFTravelWidgetItemVH(androidx.databinding.VI3TfJlk binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.TRAVEL_EVENT_ACTION = "travel-widget-item-cta-click";
        this.TRAVEL_EVENT_CATEGORY = "travel-widget-home";
        this.TO = "to";
        this.FROM = "from";
        this.RECENT_SEARCH = "recent_search";
        this.NEW_SEARCH = "new_search";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindItem$lambda$0(Item item, SFTravelWidgetItemVH sFTravelWidgetItemVH, int i10, View view) {
        String str;
        Item item2 = new Item();
        if (TextUtils.isEmpty(item.getMUrl())) {
            str = "";
        } else {
            str = item.getMUrl() + "from";
        }
        item2.setmUrl(str);
        sFTravelWidgetItemVH.handleDeeplinkWithOutPromotionClick(item2, i10);
        sFTravelWidgetItemVH.fireCustomClickEvent(item, sFTravelWidgetItemVH.FROM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindItem$lambda$1(Item item, SFTravelWidgetItemVH sFTravelWidgetItemVH, int i10, View view) {
        String str;
        Item item2 = new Item();
        if (TextUtils.isEmpty(item.getMUrl())) {
            str = "";
        } else {
            str = item.getMUrl() + "to";
        }
        item2.setmUrl(str);
        sFTravelWidgetItemVH.handleDeeplinkWithOutPromotionClick(item2, i10);
        sFTravelWidgetItemVH.fireCustomClickEvent(item, sFTravelWidgetItemVH.TO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindItem$lambda$2(SFTravelWidgetItemVH sFTravelWidgetItemVH, Item item, int i10, View view) {
        sFTravelWidgetItemVH.handleDeeplinkWithOutPromotionClick(item, i10);
        sFTravelWidgetItemVH.fireCustomClickEvent(item, sFTravelWidgetItemVH.RECENT_SEARCH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindItem$lambda$3(Item item, SFTravelWidgetItemVH sFTravelWidgetItemVH, int i10, View view) {
        Item item2 = new Item();
        item2.setmUrl(item.getCta().getUrl());
        sFTravelWidgetItemVH.handleDeeplinkWithOutPromotionClick(item2, i10);
        sFTravelWidgetItemVH.fireCustomClickEvent(item, sFTravelWidgetItemVH.NEW_SEARCH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindItem$lambda$4(SFTravelWidgetItemVH sFTravelWidgetItemVH, Item item, int i10, View view) {
        sFTravelWidgetItemVH.handleDeeplinkWithOutPromotionClick(item, i10);
        sFTravelWidgetItemVH.fireCustomClickEvent(item, SFConstants.ITEM_TYPE_HOTEL);
    }

    private final void fireCustomClickEvent(Item item, String eventLabel3) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_action", this.TRAVEL_EVENT_ACTION);
        map.put("vertical_name", item.getVerticalName());
        map.put("item_id", item.getmId());
        map.put("screenName", item.getScreenName());
        map.put("event_category", this.TRAVEL_EVENT_CATEGORY);
        map.put("item_type", item.getParentType());
        map.put("event_label2", item.getmName());
        map.put("event_label3", eventLabel3);
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, getContext());
    }

    public static /* synthetic */ void fireCustomClickEvent$default(SFTravelWidgetItemVH sFTravelWidgetItemVH, Item item, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        sFTravelWidgetItemVH.fireCustomClickEvent(item, str);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(final Item item, final int position) {
        Intrinsics.checkNotNullParameter(item, "item");
        item.getmName();
        super.bindItem(item, position);
        androidx.databinding.VI3TfJlk vI3TfJlk = this.binding;
        if (vI3TfJlk instanceof LytTravelWidgetItemBinding) {
            ((LytTravelWidgetItemBinding) vI3TfJlk).setItem(item);
            ((LytTravelWidgetItemBinding) this.binding).setHandler(this);
            this.binding.executePendingBindings();
            ((LytTravelWidgetItemBinding) this.binding).fromClickableView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.LoLNhIF
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SFTravelWidgetItemVH.bindItem$lambda$0(item, this, position, view);
                }
            });
            ((LytTravelWidgetItemBinding) this.binding).toClickableView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.SUkpKn2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SFTravelWidgetItemVH.bindItem$lambda$1(item, this, position, view);
                }
            });
            return;
        }
        if (!(vI3TfJlk instanceof LytTravelWidgetItemSdBinding)) {
            if (vI3TfJlk instanceof LytTravelWidgetItemHotelBinding) {
                View root = ((LytTravelWidgetItemHotelBinding) vI3TfJlk).getRoot();
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                root.setBackground(widgetUtil.getWidgetBackground(context, fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.color_21101010), fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.white), p497q7.LNd998w.osx7Pl0E(1)));
                ((LytTravelWidgetItemHotelBinding) this.binding).setItem(item);
                ((LytTravelWidgetItemHotelBinding) this.binding).setHandler(this);
                this.binding.executePendingBindings();
                ((LytTravelWidgetItemHotelBinding) this.binding).getRoot().setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.OKFkKs
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SFTravelWidgetItemVH.bindItem$lambda$4(this.njNibPNp, item, position, view);
                    }
                });
                return;
            }
            return;
        }
        View view = ((LytTravelWidgetItemSdBinding) vI3TfJlk).srpClickableView;
        WidgetUtil widgetUtil2 = WidgetUtil.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Context context3 = getContext();
        int i10 = R.color.color_21101010;
        int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context3, i10);
        Context context4 = getContext();
        int i11 = R.color.white;
        view.setBackground(widgetUtil2.getWidgetBackground(context2, iELbhX59K, fc6oya3h.RFQ3AA8.eLbhX59K(context4, i11), p497q7.LNd998w.osx7Pl0E(1)));
        View view2 = ((LytTravelWidgetItemSdBinding) this.binding).newClickableView;
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        view2.setBackground(widgetUtil2.getWidgetBackground(context5, fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), i10), fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), i11), p497q7.LNd998w.osx7Pl0E(1)));
        ((LytTravelWidgetItemSdBinding) this.binding).setItem(item);
        ((LytTravelWidgetItemSdBinding) this.binding).setHandler(this);
        this.binding.executePendingBindings();
        Drawable drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(getContext(), R.drawable.chevron_right);
        if (drawableAXYSYCVY != null) {
            drawableAXYSYCVY.setBounds(0, 0, p497q7.LNd998w.osx7Pl0E(16), p497q7.LNd998w.osx7Pl0E(16));
        }
        ((LytTravelWidgetItemSdBinding) this.binding).tvInfo.setCompoundDrawables(null, null, drawableAXYSYCVY, null);
        ((LytTravelWidgetItemSdBinding) this.binding).srpClickableView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.EcP69
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                SFTravelWidgetItemVH.bindItem$lambda$2(this.njNibPNp, item, position, view3);
            }
        });
        ((LytTravelWidgetItemSdBinding) this.binding).newClickableView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.AM305
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                SFTravelWidgetItemVH.bindItem$lambda$3(item, this, position, view3);
            }
        });
    }

    public final String getFROM() {
        return this.FROM;
    }

    public final String getNEW_SEARCH() {
        return this.NEW_SEARCH;
    }

    public final String getRECENT_SEARCH() {
        return this.RECENT_SEARCH;
    }

    public final String getTO() {
        return this.TO;
    }

    public final String getTRAVEL_EVENT_ACTION() {
        return this.TRAVEL_EVENT_ACTION;
    }

    public final String getTRAVEL_EVENT_CATEGORY() {
        return this.TRAVEL_EVENT_CATEGORY;
    }
}
