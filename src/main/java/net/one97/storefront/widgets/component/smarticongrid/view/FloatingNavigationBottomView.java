package net.one97.storefront.widgets.component.smarticongrid.view;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.core.view.B7egvu;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n61oxo9k.LksRT6;
import net.one97.storefront.R;
import net.one97.storefront.ads.SfAdsManager;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DeeplLinkHandler;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.GaHandler;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.LifeCycleModelListener;
import net.one97.storefront.widgets.component.adapter.FloatingNavigationBottomAdapter;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.component.viewholder.FabBaseVH;
import p346l8.IjfY.LwAUqfUpxBRxY;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 W2\u00020\u00012\u00020\u0002:\u0001WB-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020\r2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u001eH\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\r2\u0006\u00101\u001a\u00020\u0005H\u0002¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u0002042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b5\u00106J7\u0010;\u001a\u00020\r2&\u0010:\u001a\"\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u000208\u0018\u000107j\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u000208\u0018\u0001`9H\u0016¢\u0006\u0004\b;\u0010<J\u0019\u0010?\u001a\u00020\r2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\rH\u0016¢\u0006\u0004\bA\u0010\u000fJ\u000f\u0010B\u001a\u00020\u0010H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u0014H\u0016¢\u0006\u0004\b#\u0010DJ\u0017\u0010E\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u0014H\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\r2\u0006\u0010G\u001a\u00020%H\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\r2\u0006\u0010J\u001a\u00020\u0001H\u0016¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020%¢\u0006\u0004\bM\u0010'J\u000f\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bO\u0010PR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010QR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010RR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010SR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010TR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010UR\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010V¨\u0006X"}, d2 = {"Lnet/one97/storefront/widgets/component/smarticongrid/view/FloatingNavigationBottomView;", "Lnet/one97/storefront/widgets/blueprints/IStaticWidget;", "Lnet/one97/storefront/widgets/callback/LifeCycleModelListener;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lnet/one97/storefront/modal/sfcommon/View;", "mView", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "listener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "sfCustomAction", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "", "getNavView", "()V", "Landroid/view/View;", "navView", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "storefrontUiType", "setDataForSingleItem", "(Landroid/view/View;Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "Landroid/graphics/drawable/Drawable;", "getSingleItemDrawable", "(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;", "key", "", "findAnimationView", "(Ljava/lang/String;)I", "animationView", "Landroid/graphics/Point;", "getViewPoint", "(Landroid/view/View;)Landroid/graphics/Point;", "", "isSingleItem", "()Z", "Landroidx/cardview/widget/CardView;", "cardView", "applyConfigurableBgColor", "(Landroidx/cardview/widget/CardView;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "animatedViewPosition", "showDot", "(Landroidx/recyclerview/widget/RecyclerView;I)V", SFConstants.VIEW, "setGaImpression", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Landroid/view/View$OnClickListener;", "getClickListenerFloatingNavSingleItem", "(Lnet/one97/storefront/modal/sfcommon/Item;)Landroid/view/View$OnClickListener;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "queryMap", "showWidget", "(Ljava/util/HashMap;)V", "Lnet/one97/storefront/widgets/blueprints/SFWidget$DismissListener;", "dismissListener", "setOnDismissListener", "(Lnet/one97/storefront/widgets/blueprints/SFWidget$DismissListener;)V", "dismissWidget", "getView", "()Landroid/view/View;", "(Ljava/lang/String;)Landroid/graphics/Point;", "animateView", "(Ljava/lang/String;)V", "flag", "setLabelVisibility", "(Z)V", SFMiYa.CST_WIDGET, "updateWidget", "(Lnet/one97/storefront/widgets/blueprints/IStaticWidget;)V", "isScrollingEnabled", "Landroidx/lifecycle/RkdvoZ;", "getLifeCycleOwner", "()Landroidx/lifecycle/RkdvoZ;", "Landroidx/fragment/app/FragmentActivity;", "Lnet/one97/storefront/modal/sfcommon/View;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Landroid/view/View;", "Z", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FloatingNavigationBottomView implements IStaticWidget, LifeCycleModelListener {
    private static final String KEY_FLOATING_NAV_HIDE = "hide_on_scroll";
    private static final int MAX_SIZE = 5;
    private static final int POSITION_NOT_FOUND = -1;
    private final FragmentActivity activity;
    private boolean isSingleItem;
    private final IGAHandlerListener listener;
    private View mView;
    private android.view.View navView;
    private final CustomAction sfCustomAction;
    public static final int $stable = 8;

    public FloatingNavigationBottomView(FragmentActivity activity, View view, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.mView = view;
        this.listener = iGAHandlerListener;
        this.sfCustomAction = customAction;
        if (view != null) {
            List<Item> items = view.getItems();
            items = items.size() <= 5 ? null : items;
            if (items != null) {
                view.setItems(items.subList(0, 5));
            }
        }
        getNavView();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    private final void applyConfigurableBgColor(CardView cardView) {
        View view;
        String bgColor;
        int[] gradientColorArray;
        if (cardView == null || (view = this.mView) == null || view == null) {
            return;
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        if (widgetUtil.isBgGradientPresent(view) && (gradientColorArray = WidgetUtil.getGradientColorArray(view, this.activity)) != null && gradientColorArray.length >= 2) {
            GradientDrawable gradientDrawable = new GradientDrawable(widgetUtil.getGradientOrientation(view.getmMetaLayout()), gradientColorArray);
            gradientDrawable.setCornerRadius(cardView.getRadius());
            cardView.setCardBackgroundColor(0);
            cardView.setBackground(gradientDrawable);
            return;
        }
        MetaLayout metaLayout = view.getmMetaLayout();
        if (metaLayout == null) {
            bgColor = null;
        } else {
            if (TextUtils.isEmpty(metaLayout.getBgColor())) {
                metaLayout = null;
            }
            if (metaLayout != null) {
                bgColor = metaLayout.getBgColor();
            } else {
                bgColor = null;
            }
        }
        cardView.setCardBackgroundColor(SFPaletteUtility.resolveColor$default(this.activity, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, R.color.sf_white, bgColor, this.sfCustomAction), false, 4, null));
    }

    private final int findAnimationView(String key) {
        View view;
        if (key == null || (view = this.mView) == null) {
            return -1;
        }
        List<Item> items = view.getItems();
        int size = items.size();
        for (int i10 = 0; i10 < size; i10++) {
            Intrinsics.checkNotNull(items);
            Item item = (Item) CollectionsKt.getOrNull(items, i10);
            if (item != null && (StringsKt.equals(key, item.getTag(), true) || StringsKt.equals(key, item.getmName(), true))) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getClickListenerFloatingNavSingleItem$lambda$5(Item item, FloatingNavigationBottomView floatingNavigationBottomView, android.view.View view) {
        List<Item> items;
        item.getParentType();
        View view2 = floatingNavigationBottomView.mView;
        if (view2 == null || (items = view2.getItems()) == null) {
            return;
        }
        if (items.isEmpty()) {
            items = null;
        }
        if (items != null) {
            DeeplLinkHandler.Companion companion = DeeplLinkHandler.INSTANCE;
            Item item2 = items.get(0);
            Intrinsics.checkNotNullExpressionValue(item2, "get(...)");
            Item item3 = item2;
            IGAHandlerListener iGAHandlerListener = floatingNavigationBottomView.listener;
            View view3 = floatingNavigationBottomView.mView;
            DeeplLinkHandler.Companion.handleDeepLink$default(companion, item3, 0, iGAHandlerListener, view3 != null ? view3.getGaData() : null, CustomActionHelper.INSTANCE.getHostActivity(floatingNavigationBottomView.activity, null), null, 32, null);
        }
    }

    private final void getNavView() {
        Object systemService = this.activity.getSystemService("layout_inflater");
        LayoutInflater layoutInflater = systemService instanceof LayoutInflater ? (LayoutInflater) systemService : null;
        if (layoutInflater == null) {
            return;
        }
        View view = this.mView;
        List<Item> items = view != null ? view.getItems() : null;
        if (items != null && items.size() == 1) {
            this.isSingleItem = true;
            android.view.View viewInflate = layoutInflater.inflate(R.layout.item_floating_nav_single, (ViewGroup) null);
            FrameLayout frameLayout = new FrameLayout(this.activity);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(this.activity.getResources().getDisplayMetrics().widthPixels, -2));
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            frameLayout.setElevation(this.activity.getResources().getDimension(R.dimen.dimen_8dp));
            frameLayout.setPadding(0, this.activity.getResources().getDimensionPixelSize(R.dimen.dimen_12dp), 0, 0);
            frameLayout.addView(viewInflate, -1, -2);
            this.navView = frameLayout;
            final Item item = items.get(0);
            android.view.View view2 = this.navView;
            if (view2 != null) {
                Intrinsics.checkNotNull(item);
                setDataForSingleItem(view2, item, view.getStorefrontUiType());
                final AppCompatImageView appCompatImageView = (AppCompatImageView) view2.findViewById(R.id.groupImageView);
                if (appCompatImageView != null) {
                    appCompatImageView.setOnClickListener(getClickListenerFloatingNavSingleItem(item));
                }
                view2.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.widgets.component.smarticongrid.view.MY3jR
                    @Override // android.view.View.OnClickListener
                    public final void onClick(android.view.View view3) {
                        FloatingNavigationBottomView.getNavView$lambda$8$lambda$7(item, appCompatImageView, view3);
                    }
                });
                setGaImpression(view);
                SfAdsManager sfAdsManager = SfAdsManager.INSTANCE;
                Intrinsics.checkNotNull(appCompatImageView);
                sfAdsManager.submitItemForSfOmSDK(appCompatImageView, item, this.sfCustomAction);
                return;
            }
            return;
        }
        this.isSingleItem = false;
        android.view.View viewInflate2 = layoutInflater.inflate(R.layout.floating_nav_bottom_rv, (ViewGroup) null);
        FrameLayout frameLayout2 = new FrameLayout(this.activity);
        frameLayout2.setLayoutParams(new ViewGroup.LayoutParams(this.activity.getResources().getDisplayMetrics().widthPixels, -2));
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setElevation(this.activity.getResources().getDimension(R.dimen.dimen_8dp));
        frameLayout2.setPadding(0, this.activity.getResources().getDimensionPixelSize(R.dimen.dimen_12dp), 0, 0);
        frameLayout2.addView(viewInflate2, -1, -2);
        this.navView = frameLayout2;
        CardView cardView = (CardView) frameLayout2.findViewById(R.id.floatingNavBottomContainer);
        applyConfigurableBgColor(cardView);
        cardView.setTranslationZ(this.activity.getResources().getDimension(R.dimen.dimen_6dp));
        RecyclerView recyclerView = (RecyclerView) frameLayout2.findViewById(R.id.nav_bottom_rv);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this.activity, 0, false));
            B7egvu.iQPti(recyclerView, new androidx.core.view.MY3jR() { // from class: net.one97.storefront.widgets.component.smarticongrid.view.FloatingNavigationBottomView$getNavView$4$1$1
                @Override // androidx.core.view.MY3jR
                public void onInitializeAccessibilityNodeInfo(android.view.View host, LksRT6 info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, LwAUqfUpxBRxY.xPkOK);
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.k85yoboL("");
                }
            });
            View view3 = this.mView;
            IGAHandlerListener iGAHandlerListener = this.listener;
            CustomAction customAction = this.sfCustomAction;
            if (view3 == null || iGAHandlerListener == null || customAction == null) {
                return;
            }
            List<Item> listEmptyList = view3.mItems;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            recyclerView.setAdapter(new FloatingNavigationBottomAdapter(view3, iGAHandlerListener, listEmptyList, customAction, frameLayout2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getNavView$lambda$8$lambda$7(Item item, AppCompatImageView appCompatImageView, android.view.View view) {
        item.getParentType();
        if (appCompatImageView != null) {
            try {
                appCompatImageView.performClick();
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    private final Drawable getSingleItemDrawable(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, android.R.color.white));
        gradientDrawable.setCornerRadius(p497q7.LNd998w.osx7Pl0E(50));
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: isSingleItem, reason: from getter */
    private final boolean getIsSingleItem() {
        return this.isSingleItem;
    }

    private final void setDataForSingleItem(android.view.View navView, Item item, String storefrontUiType) {
        Context context;
        String verticalName;
        ImageView imageView = (ImageView) navView.findViewById(R.id.groupImageView);
        android.view.View viewFindViewById = navView.findViewById(R.id.dot);
        TextView textView = (TextView) navView.findViewById(R.id.tvLabel);
        if (textView != null) {
            ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_MEDIUM);
            String str = item.getmTitle();
            if (str == null || str.length() == 0) {
                textView.setVisibility(8);
            } else {
                textView.setText(item.getmTitle());
                textView.setVisibility(0);
            }
        }
        String str2 = item.getmImageUrl();
        if (str2 != null) {
            String str3 = !StringsKt.isBlank(str2) ? str2 : null;
            if (str3 != null) {
                HashMap<Object, Object> stateMap = item.getStateMap();
                Object orDefault = stateMap != null ? stateMap.getOrDefault(SFConstants.SF_META_DETAILS, null) : null;
                MetaDetails metaDetails = orDefault instanceof MetaDetails ? (MetaDetails) orDefault : null;
                if (imageView != null) {
                    ImageUtility imageUtility = ImageUtility.getInstance();
                    FragmentActivity fragmentActivity = this.activity;
                    View view = this.mView;
                    if (view == null || (verticalName = view.getVerticalName()) == null) {
                        verticalName = "";
                    }
                    imageUtility.loadImageWithOutPlaceHolder(imageView, str3, false, fragmentActivity, verticalName, metaDetails);
                }
            }
        }
        if (!item.isNotificationActive()) {
            if (textView != null) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(p497q7.LNd998w.osx7Pl0E(6), 0, 0, 0);
                textView.setLayoutParams(layoutParams);
            }
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
        } else if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        if (textView == null || (context = textView.getContext()) == null) {
            context = navView.getContext();
        }
        Intrinsics.checkNotNull(context);
        navView.setBackground(getSingleItemDrawable(context));
    }

    private final void setGaImpression(View view) {
        Item item;
        List<Item> list = view.mItems;
        if (list == null || (item = (Item) CollectionsKt.getOrNull(list, 0)) == null) {
            return;
        }
        if (this.listener != null) {
            item.setParentPosition(view.getGaData());
            item.setGaData(view.getGaData());
            this.listener.fireImpression(item, 0);
        } else {
            SFArtifact sFArtifact = SFArtifact.getInstance();
            if (sFArtifact == null || sFArtifact.getCommunicationListener() == null) {
                return;
            }
            GaHandler.getInstance().fireImpression(item, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDot(RecyclerView recyclerView, int animatedViewPosition) {
        List<Item> items;
        Item item = null;
        item = null;
        if (this.isSingleItem) {
            android.view.View view = this.navView;
            android.view.View viewFindViewById = view != null ? view.findViewById(R.id.dot) : null;
            android.view.View view2 = this.navView;
            TextView textView = view2 != null ? (TextView) view2.findViewById(R.id.tvLabel) : null;
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            if (textView != null) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(0, 0, 0, 0);
                textView.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        View view3 = this.mView;
        if (view3 != null && (items = view3.getItems()) != null) {
            item = (Item) CollectionsKt.getOrNull(items, animatedViewPosition);
        }
        if (item != null) {
            item.setNotificationActive(true);
            RecyclerView.GU39Hcg adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyItemChanged(animatedViewPosition);
            }
        }
    }

    @Override // net.one97.storefront.widgets.blueprints.IStaticWidget
    public void animateView(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        final int iFindAnimationView = findAnimationView(key);
        if (iFindAnimationView == -1 || this.isSingleItem) {
            return;
        }
        android.view.View view = this.navView;
        final RecyclerView recyclerView = view != null ? (RecyclerView) view.findViewById(R.id.nav_bottom_rv) : null;
        RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(iFindAnimationView) : null;
        if (gMtmhHQFindViewHolderForAdapterPosition instanceof FabBaseVH) {
            ((FabBaseVH) gMtmhHQFindViewHolderForAdapterPosition).playAnimation(new Animation.AnimationListener() { // from class: net.one97.storefront.widgets.component.smarticongrid.view.FloatingNavigationBottomView.animateView.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    RecyclerView recyclerView2 = recyclerView;
                    if (recyclerView2 != null) {
                        this.showDot(recyclerView2, iFindAnimationView);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
        }
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void dismissWidget() {
        android.view.View view = this.navView;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final android.view.View.OnClickListener getClickListenerFloatingNavSingleItem(final Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return new android.view.View.OnClickListener() { // from class: net.one97.storefront.widgets.component.smarticongrid.view.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                FloatingNavigationBottomView.getClickListenerFloatingNavSingleItem$lambda$5(item, this, view);
            }
        };
    }

    @Override // net.one97.storefront.widgets.callback.LifeCycleModelListener
    public RkdvoZ getLifeCycleOwner() {
        FragmentActivity fragmentActivity = this.activity;
        Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        return fragmentActivity;
    }

    @Override // net.one97.storefront.widgets.blueprints.IStaticWidget
    public android.view.View getView() {
        android.view.View view = this.navView;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("navView not initialized");
    }

    @Override // net.one97.storefront.widgets.blueprints.IStaticWidget
    public Point getViewPoint(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int iFindAnimationView = findAnimationView(key);
        if (iFindAnimationView != -1) {
            android.view.View view = this.navView;
            if (view == null) {
                return new Point(-1, -1);
            }
            if (this.isSingleItem) {
                return getViewPoint(view);
            }
            RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.nav_bottom_rv);
            RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(iFindAnimationView) : null;
            if (gMtmhHQFindViewHolderForAdapterPosition instanceof FabBaseVH) {
                android.view.View imageView = ((FabBaseVH) gMtmhHQFindViewHolderForAdapterPosition).getImageView();
                Intrinsics.checkNotNullExpressionValue(imageView, "getImageView(...)");
                return getViewPoint(imageView);
            }
        }
        return new Point(-1, -1);
    }

    public final boolean isScrollingEnabled() {
        Properties properties;
        String position;
        View view = this.mView;
        return (view == null || (properties = view.getProperties()) == null || (position = properties.getPosition()) == null || !StringsKt.equals(position, KEY_FLOATING_NAV_HIDE, true)) ? false : true;
    }

    @Override // net.one97.storefront.widgets.blueprints.IStaticWidget
    public void setLabelVisibility(boolean flag) {
        if (this.isSingleItem) {
            android.view.View view = this.navView;
            TextView textView = view != null ? (TextView) view.findViewById(R.id.tvLabel) : null;
            if (textView != null) {
                textView.setVisibility(flag ? 0 : 8);
            }
        }
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void showWidget(HashMap<String, Object> queryMap) {
        android.view.View view = this.navView;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // net.one97.storefront.widgets.blueprints.IStaticWidget
    public void updateWidget(IStaticWidget widget) {
        View view;
        CardView cardView;
        List<Item> items;
        Item item;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (widget instanceof FloatingNavigationBottomView) {
            FloatingNavigationBottomView floatingNavigationBottomView = (FloatingNavigationBottomView) widget;
            this.mView = floatingNavigationBottomView.mView;
            if (getIsSingleItem() != floatingNavigationBottomView.getIsSingleItem()) {
                ViewParent parent = getView().getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup == null) {
                    getNavView();
                    return;
                }
                int iIndexOfChild = viewGroup.indexOfChild(getView());
                getNavView();
                android.view.View view2 = this.navView;
                if (view2 != null) {
                    viewGroup.addView(view2);
                }
                viewGroup.removeViewAt(iIndexOfChild);
                return;
            }
            if (getIsSingleItem()) {
                View view3 = this.mView;
                if (view3 == null || (items = view3.getItems()) == null || (item = (Item) CollectionsKt.getOrNull(items, 0)) == null) {
                    return;
                }
                android.view.View view4 = getView();
                View view5 = this.mView;
                setDataForSingleItem(view4, item, view5 != null ? view5.getStorefrontUiType() : null);
                return;
            }
            android.view.View view6 = this.navView;
            if (view6 != null && (cardView = (CardView) view6.findViewById(R.id.floatingNavBottomContainer)) != null) {
                applyConfigurableBgColor(cardView);
            }
            android.view.View view7 = this.navView;
            RecyclerView recyclerView = view7 != null ? (RecyclerView) view7.findViewById(R.id.nav_bottom_rv) : null;
            RecyclerView.GU39Hcg adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (!(adapter instanceof FloatingNavigationBottomAdapter) || (view = this.mView) == null) {
                return;
            }
            FloatingNavigationBottomAdapter floatingNavigationBottomAdapter = (FloatingNavigationBottomAdapter) adapter;
            List<Item> listEmptyList = view.mItems;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            floatingNavigationBottomAdapter.updateItems(view, listEmptyList);
        }
    }

    private final Point getViewPoint(android.view.View animationView) {
        int[] iArr = new int[2];
        animationView.getLocationOnScreen(iArr);
        return new Point(iArr[0], iArr[1]);
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void setOnDismissListener(SFWidget.DismissListener dismissListener) {
    }
}
