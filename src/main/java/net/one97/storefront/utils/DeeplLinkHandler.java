package net.one97.storefront.utils;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.ga.GaBuilder;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.callback.VerticalVHClickListener;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.component.smarticongrid.constant.SmartIconGridConstants;
import net.one97.storefront.widgets.component.smarticongrid.view.SFSmartIconFragment;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.SfTooltipManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/one97/storefront/utils/DeeplLinkHandler;", "", "<init>", "()V", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeeplLinkHandler {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tH\u0003J(\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0003JN\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0007J*\u0010\u001f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010 \u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0002J\b\u0010!\u001a\u00020\u000bH\u0002J\"\u0010\"\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007J\u001a\u0010#\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'H\u0003¨\u0006("}, d2 = {"Lnet/one97/storefront/utils/DeeplLinkHandler$Companion;", "", "<init>", "()V", "handleDeepLink", "", "activity", "Landroid/app/Activity;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "isHomeItem", "", "isGroupIDArrayPresent", "openPopup", "Landroidx/fragment/app/FragmentActivity;", "showPopup", "groupViewIds", "Lnet/one97/storefront/modal/sfcommon/Item$GroupViewId;", "listner", "Lnet/one97/storefront/widgets/component/smarticongrid/view/SFSmartIconFragment$OnItemClickListner;", "parentType", "", "position", "", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaDataMap", "", "hostActivity", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "firePromotionCLick", "addToRecents", "isSfImplementationAvailable", "fireDeeplinkWithoutGA", "copyTextToClipboard", "uri", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addToRecents(Item item) {
            if (item.getmRecentServices()) {
                RecentsManager recentsManager = RecentsManager.INSTANCE;
                String str = item.getmName();
                Intrinsics.checkNotNullExpressionValue(str, "getmName(...)");
                recentsManager.addItemInRecents(str);
            }
        }

        @ExcludeFromJacocoGeneratedReport
        private final void copyTextToClipboard(Uri uri, Context context) {
            Object systemService = context.getSystemService("clipboard");
            ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
            ClipData clipDataNewPlainText = ClipData.newPlainText("otp", uri != null ? uri.getQueryParameter("data") : null);
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(clipDataNewPlainText);
            }
        }

        public static /* synthetic */ void handleDeepLink$default(Companion companion, Item item, int i10, IGAHandlerListener iGAHandlerListener, Map map, Activity activity, CustomAction customAction, int i11, Object obj) {
            if ((i11 & 32) != 0) {
                customAction = null;
            }
            companion.handleDeepLink(item, i10, iGAHandlerListener, map, activity, customAction);
        }

        private final boolean isGroupIDArrayPresent(Item item) {
            return (item == null || item.getmGroupViewId() == null || item.getmGroupViewId().getIconViewId() == null || item.getmGroupViewId().getIconViewId().isEmpty()) ? false : true;
        }

        private final boolean isHomeItem(Item item) {
            return isGroupIDArrayPresent(item);
        }

        private final boolean isSfImplementationAvailable() {
            return (SFArtifact.getInstance() == null || SFArtifact.getInstance().getCommunicationListener() == null) ? false : true;
        }

        @ExcludeFromJacocoGeneratedReport
        private final void openPopup(final FragmentActivity activity, final Item item) {
            if (item.getmGroupViewId() != null) {
                Item.GroupViewId groupViewId = item.getmGroupViewId();
                Intrinsics.checkNotNullExpressionValue(groupViewId, "getmGroupViewId(...)");
                SFSmartIconFragment.OnItemClickListner onItemClickListner = new SFSmartIconFragment.OnItemClickListner() { // from class: net.one97.storefront.utils.DeeplLinkHandler$Companion$openPopup$1
                    @Override // net.one97.storefront.widgets.component.smarticongrid.view.SFSmartIconFragment.OnItemClickListner
                    public void onItemClick(int pos, Item childItem, int size) {
                        Intrinsics.checkNotNullParameter(childItem, "childItem");
                        childItem.setParentBindPosition(-1);
                        childItem.setListType(item.getParentType() + SFConstants.DRAWER_POSTFIX);
                        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
                        Context context = SFArtifact.getInstance().getContext();
                        String str = "slot_" + (pos + 1) + "_" + (childItem.getParentBindPosition() + 1) + "_" + size + " ";
                        String str2 = childItem.getmName();
                        if (str2 == null) {
                            str2 = "";
                        }
                        communicationListener.sendPromotionClickForSmartIconClick(context, childItem, "/", str, str2, SFConstants.SMART_ICON_GRID_4XN_DRAWER);
                        ISFCommunicationListener communicationListener2 = SFArtifact.getInstance().getCommunicationListener();
                        FragmentActivity fragmentActivity = activity;
                        Item item2 = item;
                        communicationListener2.handleDeepLinkopenpop(fragmentActivity, childItem, item2, item2.getGaData());
                        DeeplLinkHandler.INSTANCE.addToRecents(item);
                    }

                    @Override // net.one97.storefront.widgets.component.smarticongrid.view.SFSmartIconFragment.OnItemClickListner
                    public void onTickerItemClick(int pos, Item item2) {
                        Intrinsics.checkNotNullParameter(item2, "item");
                    }
                };
                String parentType = item.getParentType();
                if (parentType == null) {
                    parentType = "";
                }
                showPopup(activity, groupViewId, onItemClickListner, parentType);
            }
        }

        @ExcludeFromJacocoGeneratedReport
        private final void showPopup(FragmentActivity activity, Item.GroupViewId groupViewIds, SFSmartIconFragment.OnItemClickListner listner, String parentType) {
            if (activity.isFinishing() && activity.isDestroyed()) {
                return;
            }
            androidx.fragment.app.UvR31Td uvR31TdRtsRj = activity.getSupportFragmentManager().rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            SFSmartIconFragment sFSmartIconFragment = new SFSmartIconFragment();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList(SmartIconGridConstants.KEY_HOME_ICON_VIEW_ID, (ArrayList) groupViewIds.getIconViewId());
            bundle.putStringArrayList(SmartIconGridConstants.KEY_HOME_TICKER_ID, (ArrayList) groupViewIds.getTickerViewId());
            bundle.putString(SmartIconGridConstants.VIEW_TYPE, parentType);
            sFSmartIconFragment.setArguments(bundle);
            Fragment fragmentIQPti = activity.getSupportFragmentManager().iQPti(DeeplLinkHandlerKt.KEY_HOME_POP_UP_TAG);
            if (fragmentIQPti != null) {
                uvR31TdRtsRj.rtsRj(fragmentIQPti);
                if (fragmentIQPti instanceof SFSmartIconFragment) {
                    ((SFSmartIconFragment) fragmentIQPti).dismissAllowingStateLoss();
                }
            }
            sFSmartIconFragment.setItemClickListner(listner);
            uvR31TdRtsRj.ivfTYNl(sFSmartIconFragment, DeeplLinkHandlerKt.KEY_HOME_POP_UP_TAG).qLLw0g();
        }

        public final void fireDeeplinkWithoutGA(Item item, int position, Activity hostActivity) {
            if (item != null) {
                Companion companion = DeeplLinkHandler.INSTANCE;
                if (!companion.isSfImplementationAvailable() || hostActivity == null) {
                    return;
                }
                companion.handleDeepLink(hostActivity, item);
            }
        }

        public final void firePromotionCLick(Item item, int position, IGAHandlerListener gaListener, CustomAction customAction) {
            Intrinsics.checkNotNullParameter(item, "item");
            item.setDeepLinkfired(true);
            item.setPosition(position);
            if (gaListener != null && gaListener.isClickEnable()) {
                ExtensionUtils.INSTANCE.setPromotionCLickData(item, customAction);
                gaListener.onItemClick(item, position);
            } else if (isSfImplementationAvailable()) {
                GaHandler.getInstance().fireClickEvent(item, position);
            }
        }

        @ExcludeFromJacocoGeneratedReport
        public final void handleDeepLink(Item item, int i10, IGAHandlerListener iGAHandlerListener, Map<String, Object> map, Activity activity) {
            Intrinsics.checkNotNullParameter(item, "item");
            handleDeepLink$default(this, item, i10, iGAHandlerListener, map, activity, null, 32, null);
        }

        private Companion() {
        }

        @ExcludeFromJacocoGeneratedReport
        public final void handleDeepLink(Activity activity, Item item) {
            Uri uri;
            String host;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(item, "item");
            String mUrl = item.getMUrl();
            if (mUrl == null || mUrl.length() == 0) {
                uri = null;
                host = null;
            } else {
                String mUrl2 = item.getMUrl();
                Intrinsics.checkNotNullExpressionValue(mUrl2, "getMUrl(...)");
                uri = Uri.parse(mUrl2);
                host = uri.getHost();
            }
            if (isHomeItem(item)) {
                if (isGroupIDArrayPresent(item) && (activity instanceof FragmentActivity)) {
                    openPopup((FragmentActivity) activity, item);
                    return;
                }
                return;
            }
            if (!StringsKt.equals("clipboard", host, true)) {
                SFArtifact.getInstance().getCommunicationListener().handleDeepLink(activity, item);
                return;
            }
            copyTextToClipboard(uri, activity);
            String string = activity.getString(R.string.jr_otp_copied);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = item.getmTitle();
            if (str != null && str.length() != 0) {
                string = item.getmTitle();
            }
            Toast.makeText(activity, string, 0).show();
        }

        @ExcludeFromJacocoGeneratedReport
        public final void handleDeepLink(Item item, int position, IGAHandlerListener gaListener, Map<String, Object> gaDataMap, Activity hostActivity, CustomAction customAction) {
            ISFContainerDataProvider isfContainerDataProvider;
            ISFContainerDataProvider isfContainerDataProvider2;
            Intrinsics.checkNotNullParameter(item, "item");
            if (!SFUtils.INSTANCE.parseObject(item.getStateMap().getOrDefault(SFConstants.DUMMY_ITEM, Boolean.FALSE))) {
                firePromotionCLick(item, position, gaListener, customAction);
            }
            if (gaDataMap == null) {
                gaDataMap = item.getGaData();
            }
            GAUtil.setPrevListName(GaBuilder.getPromotionName(gaDataMap));
            if (gaDataMap != null) {
                gaDataMap.put(GAUtil.KEY_PREV_GA_KEY, GaBuilder.getDimension24ForInfiniteGrid(gaDataMap));
            }
            item.setGaData(gaDataMap);
            addToRecents(item);
            if ((customAction != null ? customAction.getVerticalClickListener() : null) != null) {
                VerticalVHClickListener verticalClickListener = customAction.getVerticalClickListener();
                if (!(verticalClickListener != null ? verticalClickListener.onItemClick(item, position) : false)) {
                    if (!isSfImplementationAvailable() || hostActivity == null) {
                        return;
                    }
                    DeeplLinkHandler.INSTANCE.handleDeepLink(hostActivity, item);
                    ISFContainerDataProvider isfContainerDataProvider3 = customAction.getIsfContainerDataProvider();
                    ITooltipManager tooltipManager = isfContainerDataProvider3 != null ? isfContainerDataProvider3.getTooltipManager() : null;
                    SfTooltipManager sfTooltipManager = tooltipManager instanceof SfTooltipManager ? (SfTooltipManager) tooltipManager : null;
                    if (sfTooltipManager != null) {
                        sfTooltipManager.resetWalkthroughFromVertical();
                    }
                    ISFContainerDataProvider isfContainerDataProvider4 = customAction.getIsfContainerDataProvider();
                    ITooltipManager tooltipManager2 = isfContainerDataProvider4 != null ? isfContainerDataProvider4.getTooltipManager() : null;
                    SfTooltipManager sfTooltipManager2 = tooltipManager2 instanceof SfTooltipManager ? (SfTooltipManager) tooltipManager2 : null;
                    if (sfTooltipManager2 != null) {
                        SfTooltipManager.dismissCurrentTooltipPopup$default(sfTooltipManager2, false, 1, null);
                        return;
                    }
                    return;
                }
                ISFContainerDataProvider isfContainerDataProvider5 = customAction.getIsfContainerDataProvider();
                ITooltipManager tooltipManager3 = isfContainerDataProvider5 != null ? isfContainerDataProvider5.getTooltipManager() : null;
                SfTooltipManager sfTooltipManager3 = tooltipManager3 instanceof SfTooltipManager ? (SfTooltipManager) tooltipManager3 : null;
                if (sfTooltipManager3 != null) {
                    sfTooltipManager3.resetWalkthroughFromVertical();
                }
                ISFContainerDataProvider isfContainerDataProvider6 = customAction.getIsfContainerDataProvider();
                ITooltipManager tooltipManager4 = isfContainerDataProvider6 != null ? isfContainerDataProvider6.getTooltipManager() : null;
                SfTooltipManager sfTooltipManager4 = tooltipManager4 instanceof SfTooltipManager ? (SfTooltipManager) tooltipManager4 : null;
                if (sfTooltipManager4 != null) {
                    SfTooltipManager.dismissCurrentTooltipPopup$default(sfTooltipManager4, false, 1, null);
                    return;
                }
                return;
            }
            if (!isSfImplementationAvailable() || hostActivity == null) {
                return;
            }
            DeeplLinkHandler.INSTANCE.handleDeepLink(hostActivity, item);
            ITooltipManager tooltipManager5 = (customAction == null || (isfContainerDataProvider2 = customAction.getIsfContainerDataProvider()) == null) ? null : isfContainerDataProvider2.getTooltipManager();
            SfTooltipManager sfTooltipManager5 = tooltipManager5 instanceof SfTooltipManager ? (SfTooltipManager) tooltipManager5 : null;
            if (sfTooltipManager5 != null) {
                sfTooltipManager5.resetWalkthroughFromVertical();
            }
            ITooltipManager tooltipManager6 = (customAction == null || (isfContainerDataProvider = customAction.getIsfContainerDataProvider()) == null) ? null : isfContainerDataProvider.getTooltipManager();
            SfTooltipManager sfTooltipManager6 = tooltipManager6 instanceof SfTooltipManager ? (SfTooltipManager) tooltipManager6 : null;
            if (sfTooltipManager6 != null) {
                SfTooltipManager.dismissCurrentTooltipPopup$default(sfTooltipManager6, false, 1, null);
            }
        }
    }
}
