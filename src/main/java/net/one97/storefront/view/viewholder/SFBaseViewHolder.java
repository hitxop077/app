package net.one97.storefront.view.viewholder;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.gson.internal.LinkedTreeMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.ads.SfAdsManager;
import net.one97.storefront.ads.utils.AdsEntityValidationHelper;
import net.one97.storefront.client.internal.SFRVObserver;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.IConfigWidget;
import net.one97.storefront.common.ISFOnScrollListener;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.VHLifecycle;
import net.one97.storefront.common.VHLifecycleOwner;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.SFPulseTaskModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Page;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.SFPreInflateLayoutManager;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.SFViewUtils;
import net.one97.storefront.utils.Utils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewholder.interfaces.ISFVHMetaCallbackListener;
import net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.SFListener;
import net.one97.storefront.widgets.component.tooltip.SFTooltipItemTaskModel;
import net.one97.storefront.widgets.component.tooltip.SFTooltipViewTaskModel;
import net.one97.storefront.widgets.component.tooltip.SfTooltipManager;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class SFBaseViewHolder extends RecyclerView.GMtmhHQ implements VHLifecycleOwner, IToolTipViewHolder, IConfigWidget, ISFOnScrollListener, ISFVHMetaCallbackListener {
    private static final int VERTICAL_TIMEOUT = 10000;
    private static HashSet<String> WHITELISTED_METHOD_MAP = new HashSet<String>() { // from class: net.one97.storefront.view.viewholder.SFBaseViewHolder.1
        {
            add(SFConstants.MT_PILLS_METHOD);
            add("upi_lite");
            add(SFConstants.SECURITY_SHIELDS);
            add(SFConstants.CASHBACK_INFO);
            add(SFConstants.PML_INDICES);
            add(SFConstants.UPI_TICKER);
            add(SFConstants.STATUS_TRACKER);
            add(SFConstants.CB_POINT);
            add(SFConstants.TRAVEL_HOME);
            add(SFConstants.SF_LOCAL_CACHE);
            add(SFConstants.CASHBACK_ACTIVE_OFFER);
            add(SFConstants.PROGRAMMATIC_ADS);
            add(SFConstants.SF_CACHE_ITEM);
            add(SFConstants.CASHBACK_SCRATCH_CARD_SUPPORT);
            add(SFConstants.CASHBACK_GMV_STREAK_WIDGET);
        }
    };
    private androidx.databinding.VI3TfJlk dataBinding;
    private boolean homeRevampV3BorderApplied;
    private IGAHandlerListener igaHandlerListener;
    private VHLifecycle lifecycleModel;
    private CustomAction mCustomAction;
    private Map<String, Object> mGAData;
    private View mView;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public interface IParentListProvider {
        List<Page> getParentList();
    }

    public SFBaseViewHolder(androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(vI3TfJlk.getRoot());
        this.homeRevampV3BorderApplied = false;
        this.dataBinding = vI3TfJlk;
        this.igaHandlerListener = iGAHandlerListener;
        this.mCustomAction = customAction;
        this.lifecycleModel = new VHLifecycle(this);
        vI3TfJlk.setVariable(BR.customAction, this.mCustomAction);
    }

    private boolean computeArrayResult(SFJsonObject sFJsonObject, ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        boolean zDoesKeyExist = doesKeyExist(sFJsonObject, arrayList.get(0).split(Pattern.quote(".")));
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            zDoesKeyExist = zDoesKeyExist && doesKeyExist(sFJsonObject, arrayList.get(i10).split(Pattern.quote(".")));
        }
        return zDoesKeyExist;
    }

    private boolean customDataAvailable(View view) {
        return view.getStateMap().containsKey(SFConstants.KEY_CUSTOM_DATA);
    }

    private boolean doesKeyExist(SFJsonObject sFJsonObject, String[] strArr) {
        int i10 = 1;
        Map map = sFJsonObject;
        while (i10 < strArr.length) {
            try {
                String str = strArr[i10];
                if (i10 != strArr.length - 1) {
                    i10++;
                    map = (Map) map.get(str);
                } else if (map.get(str) != null) {
                    return true;
                }
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
                return false;
            }
        }
        return false;
    }

    private void fetch(final View view, final androidx.lifecycle.RkdvoZ rkdvoZ, final IParentListProvider iParentListProvider) {
        logD("SFBaseViewHolder", "fetch, owner " + rkdvoZ);
        final androidx.lifecycle.ZKBAd configData = getConfigData(view);
        final androidx.lifecycle.RNKsLmd rNKsLmd = new androidx.lifecycle.RNKsLmd() { // from class: net.one97.storefront.view.viewholder.SFBaseViewHolder.2
            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(List<View> list) {
                SFBaseViewHolder.logD("SFBaseViewHolder", "observer callback, owner is: " + rkdvoZ + " livedata: " + configData);
                SFBaseViewHolder.this.bindViewOnExternalConfigResponse(list, view, configData, this, iParentListProvider, null);
            }
        };
        view.setExternalState(View.ExternalProcessingState.STARTED);
        if (rkdvoZ == null) {
            configData.observeForever(rNKsLmd);
        } else {
            configData.observe(rkdvoZ, rNKsLmd);
        }
        new Handler().postDelayed(new Runnable() { // from class: net.one97.storefront.view.viewholder.PI2oT3rO
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$fetch$0(configData, rNKsLmd, iParentListProvider);
            }
        }, 10000L);
    }

    private androidx.lifecycle.ZKBAd getConfigData(View view) {
        androidx.lifecycle.AfGFIA afGFIA = new androidx.lifecycle.AfGFIA();
        if (view.getExternalConfig() != null) {
            try {
                SFAsyncDataSourceManager.INSTANCE.handleExternalDataSource(view, CustomActionHelper.INSTANCE.getContext(this.itemView.getContext(), this.mCustomAction), new JSONObject((Map) view.getExternalConfig()), afGFIA);
                return afGFIA;
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
            }
        }
        return afGFIA;
    }

    public static void handleTooltipForView(View view, int i10, IToolTipViewHolder iToolTipViewHolder, CustomAction customAction) {
        Map<String, ArrayList<Item>> tooltipMap = view.getTooltipMap();
        if (tooltipMap == null || tooltipMap.isEmpty()) {
            return;
        }
        if (customAction == null || customAction.getIsfContainerDataProvider() == null) {
            Objects.toString(customAction);
            return;
        }
        view.getType();
        view.getId();
        ((SfTooltipManager) customAction.getIsfContainerDataProvider().getTooltipManager()).handleTooltip(new SFTooltipViewTaskModel(view, view.getId().toString(), iToolTipViewHolder, i10));
    }

    private boolean isExternalSourceApi(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return (obj instanceof LinkedTreeMap) && ((LinkedTreeMap) obj).containsKey(SFConstants.EXTERNAL_DATA_SOURCE_TYPE) && ((String) ((LinkedTreeMap) obj).get(SFConstants.EXTERNAL_DATA_SOURCE_TYPE)).equalsIgnoreCase("api_config");
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return false;
        }
    }

    private boolean isFallbackConfigCase(View view) {
        try {
            return view.getExternalConfig() != null && (view.getExternalConfig() instanceof Map) && ((String) ((Map) view.getExternalConfig()).get(SFConstants.DESTINATION_FIELD)).equalsIgnoreCase("items") && ((Map) view.getExternalConfig()).containsKey(SFConstants.FALLBACK_WIDGET) && ((String) ((Map) view.getExternalConfig()).get(SFConstants.FALLBACK_WIDGET)).equalsIgnoreCase(SFAsyncDataSourceManager.DESTINATION_VIEWS) && !view.getSubViews().isEmpty() && view.getStateMap().get(SFConstants.CONFIG_RESPONSE_STATUS) == SFAsyncDataSourceManager.Status.FAILURE;
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return false;
        }
    }

    private boolean isLoginRequired(SFJsonObject sFJsonObject, Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return true;
        }
        return sFJsonObject != null && Boolean.parseBoolean(String.valueOf(sFJsonObject.getOrDefault("login_state", (Object) Boolean.FALSE)));
    }

    public static boolean isSfImplementationAvailable() {
        return (SFArtifact.getInstance() == null || SFArtifact.getInstance().getCommunicationListener() == null) ? false : true;
    }

    private boolean isSourceCountValid(SFJsonObject sFJsonObject, String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return true;
        }
        int i10 = 1;
        Map map = sFJsonObject;
        while (i10 < strArr.length) {
            try {
                String str = strArr[i10];
                if (i10 == strArr.length - 1) {
                    return ((int) Math.round(((Double) map.get(str)).doubleValue())) == 0;
                }
                i10++;
                map = (Map) map.get(str);
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
            }
        }
        return false;
    }

    private boolean isValidConfig(Object obj, SFJsonObject sFJsonObject) {
        if (obj instanceof Map) {
            Map map = (Map) obj;
            String str = (String) map.get(SFConstants.EXTERNAL_DATA_SOURCE_TYPE);
            if ("api_config".equalsIgnoreCase(str)) {
                return true;
            }
            if ("vertical_data_formatting".equalsIgnoreCase(str)) {
                return Utils.checkForNonEmptyKey(map, "method") && isWhiteListedMethod(map.get("method")) && Utils.checkForNonEmptyKey(map, "type") && Utils.checkForNonEmptyKey(map, "source_field") && Utils.checkForNonEmptyKey(map, SFConstants.DESTINATION_FIELD) && shouldCallVertical(sFJsonObject, (String) map.get("source_count"), (Boolean) map.get("login_required"), map.get("source_validation")) && sourceValidation(sFJsonObject, map.get("source_validation"));
            }
            if (SFAsyncDataSourceManager.CONFIG_VERTICAL_FETCHING.equalsIgnoreCase(str)) {
                return Utils.checkForNonEmptyKey(map, "method") && Utils.checkForNonEmptyKey(map, SFConstants.DESTINATION_FIELD) && isLoginRequired(sFJsonObject, Boolean.valueOf(Boolean.parseBoolean(String.valueOf(map.get("login_required")))));
            }
            if (SFAsyncDataSourceManager.SF_CACHE_MANAGER.equalsIgnoreCase(str)) {
                return Utils.isValidConfigOfSfCacheManager(map);
            }
        }
        return false;
    }

    private boolean isWhiteListedMethod(Object obj) {
        return WHITELISTED_METHOD_MAP.contains(String.valueOf(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetch$0(androidx.lifecycle.ZKBAd zKBAd, androidx.lifecycle.RNKsLmd rNKsLmd, IParentListProvider iParentListProvider) {
        ArrayList arrayList = new ArrayList();
        if (!isExternalSourceApi(this.mView.getExternalConfig())) {
            arrayList.add(this.mView);
        }
        if (zKBAd.getValue() == null) {
            this.mView.getStateMap().put(SFConstants.SHOW_SHIMMER, Boolean.FALSE);
            logD("SFBaseViewHolder", "handler callback");
            bindViewOnExternalConfigResponse(arrayList, this.mView, zKBAd, rNKsLmd, iParentListProvider, SFAsyncDataSourceManager.Status.FAILURE);
        } else {
            logD("SFBaseViewHolder", "handler callback, liveData value is not null " + zKBAd.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$replaceWidgetWithFallback$1(Parcelable parcelable) {
        if (parcelable != null) {
            this.mCustomAction.getSfListener().getRecyclerView().getLayoutManager().onRestoreInstanceState(parcelable);
        }
    }

    public static /* synthetic */ void n84TFkA9(View view) {
        if (view != null) {
            SFUtils sFUtils = SFUtils.INSTANCE;
            if (sFUtils.isWidgetWhitelistedForPulseCompliance(view.getType())) {
                sFUtils.updateDeattachChildren(view);
            }
        }
    }

    private void replaceWidgetWithFallback(int i10, View view) {
        if (i10 != 0 || this.mCustomAction.getSfListener().getRecyclerView() == null) {
            this.mCustomAction.getSfListener().performModelReplaceWithList(view, view.getSubViews());
            return;
        }
        try {
            final Parcelable parcelableOnSaveInstanceState = this.mCustomAction.getSfListener().getRecyclerView().getLayoutManager().onSaveInstanceState();
            this.mCustomAction.getSfListener().performModelReplaceWithList(view, view.getSubViews(), new Runnable() { // from class: net.one97.storefront.view.viewholder.IDClkQ0
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$replaceWidgetWithFallback$1(parcelableOnSaveInstanceState);
                }
            });
        } catch (NullPointerException unused) {
            this.mCustomAction.getSfListener().performModelReplaceWithList(view, view.getSubViews());
        }
    }

    private boolean shouldCallVertical(SFJsonObject sFJsonObject, String str, Boolean bool, Object obj) {
        if (obj == null || sFJsonObject != null) {
            return (TextUtils.isEmpty(str) || !isSourceCountValid(sFJsonObject, str.split(Pattern.quote(".")))) && isLoginRequired(sFJsonObject, bool);
        }
        return false;
    }

    private boolean sourceValidation(SFJsonObject sFJsonObject, Object obj) {
        if (obj == null) {
            return true;
        }
        if (sFJsonObject == null || !(obj instanceof ArrayList)) {
            return false;
        }
        ArrayList arrayList = (ArrayList) obj;
        if (arrayList.size() == 0) {
            return true;
        }
        boolean z10 = false;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            z10 = z10 || computeArrayResult(sFJsonObject, (ArrayList) arrayList.get(i10));
        }
        return z10;
    }

    private void trackConfigWidgetDeleted(View view, SFAsyncDataSourceManager.Status status) {
        SFUtils.fireConfigWidgetDeletedTracking(view, status == SFAsyncDataSourceManager.Status.FAILURE ? "fallback" : SFConstants.VERTICAL_CALLBACK);
    }

    public void bind(String str) {
        View view = (View) SFGsonUtils.INSTANCE.getPojo(str, View.class, false);
        this.mGAData = view.getGaData();
        doBinding(view);
    }

    public void bindViewOnExternalConfigResponse(List<View> list, View view, androidx.lifecycle.ZKBAd zKBAd, androidx.lifecycle.RNKsLmd rNKsLmd, IParentListProvider iParentListProvider, SFAsyncDataSourceManager.Status status) {
        logD("SFBaseViewHolder", "bindViewOnExternalConfigResponse " + view.getExternalState() + " item " + list + " config-status = " + status);
        if (view.getExternalState() != View.ExternalProcessingState.STARTED) {
            logD("SFBaseViewHolder", "bindViewOnExternalConfigResponse returning config status = " + status);
            return;
        }
        CustomAction customAction = this.mCustomAction;
        if (customAction == null || customAction.getSfListener() == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("sfListener not implemented ");
            sb2.append(this.mCustomAction);
            CustomAction customAction2 = this.mCustomAction;
            sb2.append(customAction2 != null ? customAction2.getSfListener() : null);
            logD("SFBaseViewHolder", sb2.toString());
            return;
        }
        int iIndexOf = this.mCustomAction.getSfListener().getModelList().indexOf(view);
        logD("SFBaseViewHolderConfig", "start currPos : " + iIndexOf + " tag:PublishReminderData tag:SFCacheManager tag:system.out  tag:SFBaseViewHolderConfig tag:REMOVE-REMINDER : " + view.getType());
        if (iIndexOf == -1) {
            logD("SFBaseViewHolder", "currentPos = -1");
            return;
        }
        view.setExternalState(View.ExternalProcessingState.PROCESSED);
        if (list != null && list.size() > 0) {
            Iterator<View> it2 = list.iterator();
            while (it2.hasNext()) {
                it2.next().setExternalState(view.getExternalState());
            }
        }
        if (isFallbackConfigCase(view)) {
            replaceWidgetWithFallback(iIndexOf, view);
        } else if (isExternalSourceApi(view.getExternalConfig())) {
            this.mCustomAction.getSfListener().performModelReplaceWithList(view, list);
        } else if (an89d.W7Cnq5.eszJ2B0a(view.mItems) && an89d.W7Cnq5.eszJ2B0a(view.getmViewItems()) && !customDataAvailable(view) && an89d.W7Cnq5.eszJ2B0a(view.getSubViews())) {
            logD("SFBaseViewHolderConfig", "Removed currPos : " + iIndexOf + " view.type : " + view.getType());
            view.getStateMap().put(SFConstants.CONFIG_RESPONSE_STATUS, SFAsyncDataSourceManager.Status.FAILURE);
            trackConfigWidgetDeleted(view, status);
            this.mCustomAction.getSfListener().notifyModelRemovedWithModel(iIndexOf, view);
        } else {
            logD("SFBaseViewHolderConfig", "Changed currPos : " + iIndexOf + " view.type : " + view.getType() + "config_status = " + status);
            if (status != null || ViewHolderFactory.JOURNEY_WIDGET.equalsIgnoreCase(view.getType())) {
                HashMap<Object, Object> stateMap = view.getStateMap();
                if (status == null) {
                    status = SFAsyncDataSourceManager.Status.SUCCESS;
                }
                stateMap.put(SFConstants.CONFIG_RESPONSE_STATUS, status);
            }
            this.mCustomAction.getSfListener().notifyModelChanged(iIndexOf);
        }
        zKBAd.removeObserver(rNKsLmd);
    }

    public void checkForExternalConfigurations(View view, IParentListProvider iParentListProvider) {
        if (SFUtils.INSTANCE.parseObject(view.getStateMap().get(SFConstants.VERTICAL_OWNED_CONFIG_ENABLED)) || SFViewUtils.INSTANCE.shouldIgnoreCacheResponse(view)) {
            return;
        }
        if (!isValidConfig(view.getExternalConfig(), view.getPageMeta())) {
            if (view.getExternalConfig() instanceof Map) {
                Map map = (Map) view.getExternalConfig();
                if (!an89d.W7Cnq5.eszJ2B0a(view.getmViewItems()) && view.isRequireExternalItems() && SFAsyncDataSourceManager.DESTINATION_VIEW_ITEMS.equalsIgnoreCase(String.valueOf(map.get(SFConstants.DESTINATION_FIELD)))) {
                    LogUtils.e("SFBaseViewHolder", "Invalid Config, clearing viewitems");
                    view.getmViewItems().clear();
                }
                if (!an89d.W7Cnq5.eszJ2B0a(view.getItems()) && view.isRequireExternalItems() && "items".equalsIgnoreCase(String.valueOf(map.get(SFConstants.DESTINATION_FIELD)))) {
                    LogUtils.e("SFBaseViewHolder", "Invalid Config, clearing items");
                    view.getItems().clear();
                }
            }
            view.setRequireExternalItems(false);
            view.resetmExternalConfig();
            HashMap<Object, Object> stateMap = view.getStateMap();
            Boolean bool = Boolean.FALSE;
            stateMap.put(SFConstants.SHOW_SHIMMER, bool);
            view.getStateMap().put(SFConstants.VALID_CONFIG, bool);
            inValidConfig(view);
        }
        if (view.isRequireExternalItems()) {
            view.getStateMap().put(SFConstants.VALID_CONFIG, Boolean.TRUE);
            view.setRequireExternalItems(false);
            Activity hostActivity = CustomActionHelper.INSTANCE.getHostActivity(this.itemView.getContext(), this.mCustomAction);
            fetch(view, hostActivity instanceof FragmentActivity ? (FragmentActivity) hostActivity : null, iParentListProvider);
        }
        if (view.getExternalState() == View.ExternalProcessingState.STARTED) {
            view.getType();
            startShimmer(view);
        } else {
            Objects.toString(view.getExternalState());
            view.getType();
            stopShimmer(view);
        }
    }

    public abstract void doBinding(View view);

    public void doRebinding(Bundle bundle, View view, IParentListProvider iParentListProvider) {
        doBinding(view);
    }

    public void fireOmAdsPromotionImpression(Item item, int i10) {
        if (getChildVHImageView() == null) {
            item.getParentType();
        } else {
            item.getParentType();
            SfAdsManager.INSTANCE.submitItemForSfOmSDK(getChildVHImageView(), item, getmCustomAction());
        }
    }

    public int getBundleIconByTag(SFJsonObject sFJsonObject) {
        if (this.mCustomAction != null && !sFJsonObject.isEmpty()) {
            HashMap<String, Integer> bundledIconMap = this.mCustomAction.getIsfContainerDataProvider().getBundledIconMap();
            sFJsonObject.toString();
            Objects.toString(bundledIconMap);
            if (CustomActionHelper.INSTANCE.isDarkModeEnabled(getmCustomAction())) {
                if (sFJsonObject.containsKey(SFConstants.BUNDLE_ICON_URL_DARK)) {
                    String string = sFJsonObject.getString(SFConstants.BUNDLE_ICON_URL_DARK);
                    if (bundledIconMap.containsKey(string)) {
                        return bundledIconMap.get(string).intValue();
                    }
                    return 0;
                }
            } else if (sFJsonObject.containsKey(SFConstants.BUNDLE_ICON_URL)) {
                String string2 = sFJsonObject.getString(SFConstants.BUNDLE_ICON_URL);
                if (bundledIconMap.containsKey(string2)) {
                    return bundledIconMap.get(string2).intValue();
                }
            }
        }
        return 0;
    }

    public ImageView getChildVHImageView() {
        return null;
    }

    public Map<String, Object> getGAData() {
        return this.mGAData;
    }

    public IGAHandlerListener getIgaHandlerListener() {
        return this.igaHandlerListener;
    }

    public Handler getMainThreadHandler() {
        return new Handler(Looper.getMainLooper());
    }

    public final int getSfWidgetDefaultBgColor() {
        return R.color.sf_transparent;
    }

    public final String getStorefrontUIType() {
        return SFUtils.getStorefrontUIType(this.mCustomAction);
    }

    @Override // net.one97.storefront.common.VHLifecycleOwner
    public final VHLifecycle getVHLifecycle() {
        return this.lifecycleModel;
    }

    public android.view.View getWidgetView(Item item) {
        return getmChildBinding().getRoot();
    }

    @Override // net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder
    public android.view.View getWidgetViewForTooltip(View view, String str) {
        return getmChildBinding().getRoot();
    }

    public androidx.databinding.VI3TfJlk getmChildBinding() {
        return this.dataBinding;
    }

    public CustomAction getmCustomAction() {
        return this.mCustomAction;
    }

    public void handleGAImpression(final Item item, final int i10) {
        item.setParentPosition(this.mGAData);
        item.setGaData(this.mGAData);
        SFRVObserver hostRVObserver = CustomActionHelper.INSTANCE.getHostRVObserver(this.mCustomAction);
        if (hostRVObserver != null) {
            hostRVObserver.setScreenName(item.getScreenName() != null ? item.getScreenName() : "");
        }
        SFUtils sFUtils = SFUtils.INSTANCE;
        if (!sFUtils.isPulseNonOptimizedWidget(item) && !sFUtils.isPulseOptimizationNotRequired(item)) {
            if (hostRVObserver != null) {
                hostRVObserver.handleImpression(new SFPulseTaskModel(this, item, new Function0<Unit>() { // from class: net.one97.storefront.view.viewholder.SFBaseViewHolder.3
                    @Override // kotlin.jvm.functions.Function0
                    public Unit invoke() {
                        SFUtils.handleGAImpression(item, i10, SFBaseViewHolder.this.igaHandlerListener, "ViewHolder");
                        SFBaseViewHolder.this.fireOmAdsPromotionImpression(item, i10);
                        return Unit.INSTANCE;
                    }
                }));
                return;
            } else {
                SFUtils.handleGAImpression(item, i10, this.igaHandlerListener, "ViewHolder");
                fireOmAdsPromotionImpression(item, i10);
                return;
            }
        }
        SFConstants.logMsg("handleGAImpression called for " + item.getParentType() + "item id = " + item.getmId() + " position = " + i10 + "cache = " + item.isCacheResponse());
        item.getParentType();
        SFUtils.handleGAImpression(item, i10, this.igaHandlerListener, "ViewHolder");
        fireOmAdsPromotionImpression(item, i10);
    }

    public void handleTooltipForItem(Item item, int i10) {
        handleTooltipForItem(item, i10, this, this.mCustomAction);
    }

    public void imageLoadedSuccessfully(Item item, boolean z10) {
        String strCreateAdsId = AdsEntityValidationHelper.INSTANCE.createAdsId(item.getAdRequestId(), item.getmId());
        SfAdsManager sfAdsManager = SfAdsManager.INSTANCE;
        if (!sfAdsManager.isValidAdsDataPresent(item) || strCreateAdsId == null) {
            return;
        }
        logD("SFBaseViewHolder", "Image loaded successfully " + strCreateAdsId + " || " + item.getScreenName());
        sfAdsManager.updateImageLoadedFlagInViewabilityTaskList(strCreateAdsId, item.getImageDownloadedState() == 1003, item.getScreenName());
    }

    public boolean isHomeRevampV3BorderApplied() {
        return this.homeRevampV3BorderApplied;
    }

    @Override // net.one97.storefront.common.ISFOnScrollListener
    public boolean observeParentRV() {
        return false;
    }

    @Override // net.one97.storefront.view.viewholder.interfaces.ISFVHMetaCallbackListener
    public void onAttach(RecyclerView.GMtmhHQ gMtmhHQ, Object obj) {
        if ((gMtmhHQ instanceof SFBaseViewHolder) && (obj instanceof View)) {
            onViewAttachedToWindow((SFBaseViewHolder) gMtmhHQ, (View) obj);
        }
    }

    @Override // net.one97.storefront.view.viewholder.interfaces.ISFVHMetaCallbackListener
    public void onDetach(RecyclerView.GMtmhHQ gMtmhHQ, Object obj) {
        if ((gMtmhHQ instanceof SFBaseViewHolder) && (obj instanceof View)) {
            onViewDetachedFromWindow((SFBaseViewHolder) gMtmhHQ, (View) obj);
        }
    }

    public void onViewAttachedToWindow(SFBaseViewHolder sFBaseViewHolder, View view) {
        if (view != null && view.getStateMap().get(SFConstants.IS_RESET_STATE) != null && ((Boolean) view.getStateMap().get(SFConstants.IS_RESET_STATE)).booleanValue()) {
            view.getStateMap().put(SFConstants.IS_RESET_STATE, null);
            resetWidgetState();
        }
        VHLifecycle vHLifecycle = this.lifecycleModel;
        if (vHLifecycle != null) {
            vHLifecycle.setVHAttached(true);
        }
        if (observeParentRV()) {
            CustomActionHelper.INSTANCE.getHostRVObserver(this.mCustomAction).attachISFOnScrollListener(this);
        }
    }

    public void onViewDetachedFromWindow(SFBaseViewHolder sFBaseViewHolder, final View view) {
        VHLifecycle vHLifecycle = this.lifecycleModel;
        if (vHLifecycle != null) {
            vHLifecycle.setVHAttached(false);
        }
        Utils.runBGTask(new Runnable() { // from class: net.one97.storefront.view.viewholder.IGmZk
            @Override // java.lang.Runnable
            public final void run() {
                SFBaseViewHolder.n84TFkA9(view);
            }
        });
        if (observeParentRV()) {
            CustomActionHelper.INSTANCE.getHostRVObserver(this.mCustomAction).deattachISFOnScrollListener(this);
        }
    }

    public void prepareChildPool(ViewGroup viewGroup, String str, SFPreInflateLayoutManager.ItemVHListener itemVHListener) {
        CustomAction customAction = this.mCustomAction;
        if (customAction != null) {
            CustomActionHelper.INSTANCE.getPreLayoutManager(customAction).prepareChildPool(viewGroup, ViewHolderFactory.getViewType(str), str, itemVHListener, null);
        }
    }

    public final void rebind(Bundle bundle, View view, IParentListProvider iParentListProvider) {
        view.getType();
        Objects.toString(view.getExternalState());
        Objects.toString(view.getStateMap().get(SFConstants.SHOW_SHIMMER));
        if (view.getItems() != null) {
            view.getItems().size();
        }
        Map<String, Object> gaData = view.getGaData();
        if (gaData == null) {
            gaData = new HashMap<>();
        }
        if (!gaData.containsKey(SFConstants.WIDGET_BIND_POSITION)) {
            gaData.put(SFConstants.WIDGET_BIND_POSITION, Integer.valueOf(getAdapterPosition()));
        }
        this.mGAData = gaData;
        this.mView = view;
        checkForExternalConfigurations(view, iParentListProvider);
        doRebinding(bundle, view, iParentListProvider);
        if (view.getExternalState() == View.ExternalProcessingState.NONE) {
            stopShimmer(view);
        }
        handleTooltipForView(view, getAdapterPosition(), this, this.mCustomAction);
        HomeRevampV3.applyRevampBorders(this, view);
    }

    public void refreshWidget(View view, Item item) {
        if (view == null || view.getExternalConfig() == null) {
            return;
        }
        view.setRequireExternalItems(true);
        HashMap<Object, Object> stateMap = view.getStateMap();
        Boolean bool = Boolean.TRUE;
        stateMap.put(SFConstants.SHOW_SHIMMER, bool);
        view.getStateMap().put(SFConstants.IS_REFRESH, bool);
        checkForExternalConfigurations(view, null);
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_action", GAUtil.NUDGE_CTA_CLICKED);
        map.put("vertical_name", view.getVerticalName());
        map.put("screenName", view.getGaKey());
        map.put("event_category", view.getType());
        map.put("view_id", view.getId());
        map.put("item_id", item.getmId());
        map.put("event_label", item.getmTag());
        map.put("event_label2", item.getCta().getLabel());
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, this.itemView.getContext());
    }

    public void removeViewHolder(View view) {
        SFListener sfListener = getmCustomAction().getSfListener();
        int adapterPosition = getAdapterPosition();
        if (sfListener == null || adapterPosition == -1) {
            return;
        }
        sfListener.notifyModelRemovedWithModel(adapterPosition, view);
    }

    public void removeWidgetIfCountIsZero(int i10, int i11, View view) {
        if (i10 == 0) {
            removeViewHolder(view);
        }
    }

    public void resetRecyclerViewState(RecyclerView recyclerView) {
        LogUtils.e("SFBaseViewHolder", "resetRecyclerViewState");
        if (recyclerView != null) {
            LogUtils.e("SFBaseViewHolder", "resetRecyclerViewState to 0");
            recyclerView.scrollToPosition(0);
        }
    }

    public void resetViewPagerState(ViewPager2 viewPager2) {
        LogUtils.e("SFBaseViewHolder", "resetViewPagerState");
        if (viewPager2 != null) {
            LogUtils.e("SFBaseViewHolder", "resetViewPagerState to 0");
            viewPager2.setCurrentItem(0, false);
        }
    }

    public int resolveColorInVH(SFPalette.TEXT text, String str, int i10) {
        SFPaletteUtility sFPaletteUtility = SFPaletteUtility.INSTANCE;
        return SFPaletteUtility.resolveColor(this.itemView.getContext(), SFPaletteUtility.createSfTextColor(text, i10, str, getmCustomAction()));
    }

    public void setBackground(android.view.View view, SFPalette.BG bg2, String str, int i10, SFPalette.BORDER border, String str2, int i11) {
        WidgetUtil.INSTANCE.updateContainerBackground(view, SFPaletteUtility.createSfBgColor(bg2, i10, str, getmCustomAction()), SFPaletteUtility.createSfBorderColor(border, i11, str2, getmCustomAction()), (Integer) null);
    }

    public void setCustomForeground(android.view.View view, int i10) {
        view.setForeground(WidgetUtil.INSTANCE.setCustomForeground(view.getContext(), Integer.valueOf(i10), getmCustomAction()));
    }

    public void setGAData(Map<String, Object> map) {
        this.mGAData = map;
    }

    public void setHomeRevampV3BorderApplied(boolean z10) {
        this.homeRevampV3BorderApplied = z10;
    }

    public void setIgaHandlerListener(IGAHandlerListener iGAHandlerListener) {
        this.igaHandlerListener = iGAHandlerListener;
    }

    public void setTextColor(TextView textView, SFPalette.TEXT text, String str, int i10) {
        SFPaletteUtility.setSfTextColor(textView, SFPaletteUtility.createSfTextColor(text, i10, str, getmCustomAction()));
    }

    public void setVHToImageView() {
        logD("SFBaseViewHolder", "bind setting parentVH : " + getChildVHImageView());
        if (getChildVHImageView() == null || !(getChildVHImageView() instanceof SFImageView)) {
            logD("SFBaseViewHolder", "bind setting parentVH failed");
        } else {
            logD("SFBaseViewHolder", "bind setting parentVH");
            ((SFImageView) getChildVHImageView()).parentVH = this;
        }
    }

    public void setmCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
    }

    public static void handleTooltipForItem(Item item, int i10, IToolTipViewHolder iToolTipViewHolder, CustomAction customAction) {
        if (item == null) {
            logD("SfTooltipPopupManager", "Item is null so returning from handleTooltipForItem()");
            return;
        }
        HashMap<String, ArrayList<Item>> tooltipMap = item.getTooltipMap();
        logD("SfTooltipPopupManager", "handleTooltipForItem called for item =  " + item.getmName() + " : with tooltipMap " + tooltipMap + " viewPos :" + item.getParentBindPosition());
        if (tooltipMap == null || tooltipMap.isEmpty()) {
            return;
        }
        if (customAction == null || customAction.getIsfContainerDataProvider() == null) {
            Objects.toString(customAction);
            return;
        }
        logD("SfTooltipPopupManager", "handleTooltipForItem called for item " + item.getmName());
        ((SfTooltipManager) customAction.getIsfContainerDataProvider().getTooltipManager()).handleTooltip(new SFTooltipItemTaskModel(item, item.getmId(), iToolTipViewHolder, i10));
    }

    public android.view.View getWidgetViewForTooltip(Item item) {
        return getmChildBinding().getRoot();
    }

    public int resolveColorInVH(SFPalette.BG bg2, String str, int i10) {
        SFPaletteUtility sFPaletteUtility = SFPaletteUtility.INSTANCE;
        return SFPaletteUtility.resolveColor(this.itemView.getContext(), SFPaletteUtility.createSfBgColor(bg2, i10, str, getmCustomAction()));
    }

    public int resolveColorInVH(SFPalette.BORDER border, String str, int i10) {
        SFPaletteUtility sFPaletteUtility = SFPaletteUtility.INSTANCE;
        return SFPaletteUtility.resolveColor(this.itemView.getContext(), SFPaletteUtility.createSfBorderColor(border, i10, str, getmCustomAction()));
    }

    public void bind(View view, IParentListProvider iParentListProvider) {
        LogUtils.e("HomeRevamp2023", "type -> " + view.getType() + " || versionUI -> " + view.getStorefrontUiType());
        view.getType();
        Objects.toString(view.getExternalState());
        Objects.toString(view.getStateMap().get(SFConstants.SHOW_SHIMMER));
        if (view.getItems() != null) {
            view.getItems().size();
        }
        Map<String, Object> gaData = view.getGaData();
        if (gaData == null) {
            gaData = new HashMap<>();
        }
        view.getStateMap().put(SFConstants.WIDGET_BIND_POSITION, Integer.valueOf(getAdapterPosition()));
        if (!gaData.containsKey(SFConstants.WIDGET_BIND_POSITION)) {
            gaData.put(SFConstants.WIDGET_BIND_POSITION, Integer.valueOf(getAdapterPosition()));
            view.setGaData(gaData);
        }
        this.mGAData = gaData;
        this.mView = view;
        checkForExternalConfigurations(view, iParentListProvider);
        if (view.getExternalState() == View.ExternalProcessingState.NONE) {
            stopShimmer(view);
        }
        doBinding(view);
        handleTooltipForView(view, getAdapterPosition(), this, this.mCustomAction);
        HomeRevampV3.applyRevampBorders(this, view);
    }

    public SFBaseViewHolder(android.view.View view) {
        super(view);
        this.homeRevampV3BorderApplied = false;
    }

    public void resetWidgetState() {
    }

    public void setupVHForHomeRevampV3() {
    }

    public void inValidConfig(View view) {
    }

    public void initiateChildPreInflation(String str) {
    }

    public void startShimmer(View view) {
    }

    public void stopShimmer(View view) {
    }

    public static void logD(String str, String str2) {
    }

    public void onRecycled(RecyclerView.GMtmhHQ gMtmhHQ, Object obj) {
    }

    @Override // net.one97.storefront.common.ISFOnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
    }

    @Override // net.one97.storefront.common.ISFOnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
    }
}
