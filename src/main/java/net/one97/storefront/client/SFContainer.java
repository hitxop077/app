package net.one97.storefront.client;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import kotlin.Metadata;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0011\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0011\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0011\u0010\u0014JA\u0010\u0019\u001a\u00020\t2$\b\u0002\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015j\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016`\u00172\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0019\u0010\u001aJU\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00162$\b\u0002\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015j\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016`\u00172\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJU\u0010#\u001a\u00020\t2$\b\u0002\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015j\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016`\u00172\b\u0010 \u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0004H&¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(H&¢\u0006\u0004\b*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b,\u0010-J\u0011\u0010/\u001a\u0004\u0018\u00010.H&¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0004H&¢\u0006\u0004\b4\u0010'J\u0017\u00106\u001a\u00020\t2\u0006\u00105\u001a\u00020\u0004H&¢\u0006\u0004\b6\u0010'J%\u0010:\u001a\u0004\u0018\u00010\f2\b\u00108\u001a\u0004\u0018\u0001072\b\u00109\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b:\u0010;J-\u0010<\u001a\u00020\t2\b\u00108\u001a\u0004\u0018\u0001072\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u00109\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b<\u0010=J\u001b\u0010@\u001a\u00020\u00042\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>H&¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH&¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020\u00042\u0006\u0010F\u001a\u00020EH&¢\u0006\u0004\bG\u0010H¨\u0006I"}, d2 = {"Lnet/one97/storefront/client/SFContainer;", "", "Lnet/one97/storefront/client/SFDataObserver;", "verticalDataObserver", "", "withLifeCycle", "attachObserver", "(Lnet/one97/storefront/client/SFDataObserver;Z)Lnet/one97/storefront/client/SFContainer;", "resetSFManager", "", "deAttachObserver", "(Lnet/one97/storefront/client/SFDataObserver;Z)V", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "response", "isCacheResponse", "Lkotlinx/coroutines/QLaNltKD;", "coroutineScope", "getSanitizedResponse", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;ZLkotlinx/coroutines/QLaNltKD;)V", "overideNetworkWithCache", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;ZZLkotlinx/coroutines/QLaNltKD;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", SFAsyncDataSourceManager.DESTINATION_HEADER, "getStoreFrontReponse", "(Ljava/util/HashMap;Lkotlinx/coroutines/QLaNltKD;)V", "verticalUrl", "Lnet/one97/storefront/client/SFInitEventModel;", "sfInitEventModel", "getStoreFrontReponseFromUrl", "(Ljava/lang/String;Ljava/util/HashMap;Lkotlinx/coroutines/QLaNltKD;Lnet/one97/storefront/client/SFInitEventModel;)V", Item.KEY_TAG, "Lnet/one97/storefront/utils/RecoUtils;", "recoUtils", "refreshStorefront", "(Ljava/util/HashMap;Ljava/lang/String;Lnet/one97/storefront/utils/RecoUtils;Lkotlinx/coroutines/QLaNltKD;)V", "enable", "enableRefreshableApi", "(Z)V", "Lnet/one97/storefront/client/SFLifeCycleDataModel;", "sfLifeCycleDataModel", "setLifecycleComponents", "(Lnet/one97/storefront/client/SFLifeCycleDataModel;)Lnet/one97/storefront/client/SFContainer;", "getLastSFResponse", "()Lnet/one97/storefront/view/viewmodel/HomeResponse;", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "getLastSanitizedResponse", "()Lnet/one97/storefront/modal/SanitizedResponseModel;", "storefrontUiType", "setForcedStorefrontUIType", "(Ljava/lang/String;)V", "enableCache", "strictCacheModeEnabled", "strictCacheMode", "Landroid/content/Context;", "context", "sfUrl", "getStoreFrontCacheResponse", "(Landroid/content/Context;Ljava/lang/String;)Lnet/one97/storefront/view/viewmodel/HomeResponse;", "writeStoreFrontCacheResponse", "(Landroid/content/Context;Lnet/one97/storefront/view/viewmodel/HomeResponse;Ljava/lang/String;)V", "Landroidx/fragment/app/FragmentActivity;", "hostActivity", "showRatingPopup", "(Landroidx/fragment/app/FragmentActivity;)Z", "Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "getTooltipManager", "()Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "Lnet/one97/storefront/client/SFContainerModel;", "sfContainerModel", "updateInitModel", "(Lnet/one97/storefront/client/SFContainerModel;)Z", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SFContainer {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ SFContainer attachObserver$default(SFContainer sFContainer, SFDataObserver sFDataObserver, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attachObserver");
            }
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            return sFContainer.attachObserver(sFDataObserver, z10);
        }

        public static /* synthetic */ void deAttachObserver$default(SFContainer sFContainer, SFDataObserver sFDataObserver, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deAttachObserver");
            }
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            sFContainer.deAttachObserver(sFDataObserver, z10);
        }

        public static /* synthetic */ void getSanitizedResponse$default(SFContainer sFContainer, HomeResponse homeResponse, boolean z10, QLaNltKD qLaNltKD, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSanitizedResponse");
            }
            if ((i10 & 4) != 0) {
                qLaNltKD = null;
            }
            sFContainer.getSanitizedResponse(homeResponse, z10, qLaNltKD);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void getStoreFrontReponse$default(SFContainer sFContainer, HashMap map, QLaNltKD qLaNltKD, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStoreFrontReponse");
            }
            if ((i10 & 1) != 0) {
                map = new HashMap();
            }
            if ((i10 & 2) != 0) {
                qLaNltKD = null;
            }
            sFContainer.getStoreFrontReponse(map, qLaNltKD);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void getStoreFrontReponseFromUrl$default(SFContainer sFContainer, String str, HashMap map, QLaNltKD qLaNltKD, SFInitEventModel sFInitEventModel, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStoreFrontReponseFromUrl");
            }
            if ((i10 & 2) != 0) {
                map = new HashMap();
            }
            if ((i10 & 4) != 0) {
                qLaNltKD = null;
            }
            if ((i10 & 8) != 0) {
                sFInitEventModel = null;
            }
            sFContainer.getStoreFrontReponseFromUrl(str, map, qLaNltKD, sFInitEventModel);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void refreshStorefront$default(SFContainer sFContainer, HashMap map, String str, RecoUtils recoUtils, QLaNltKD qLaNltKD, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshStorefront");
            }
            if ((i10 & 1) != 0) {
                map = new HashMap();
            }
            if ((i10 & 4) != 0) {
                recoUtils = new RecoUtils();
            }
            if ((i10 & 8) != 0) {
                qLaNltKD = null;
            }
            sFContainer.refreshStorefront(map, str, recoUtils, qLaNltKD);
        }

        public static /* synthetic */ boolean showRatingPopup$default(SFContainer sFContainer, FragmentActivity fragmentActivity, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showRatingPopup");
            }
            if ((i10 & 1) != 0) {
                fragmentActivity = null;
            }
            return sFContainer.showRatingPopup(fragmentActivity);
        }

        public static /* synthetic */ void getSanitizedResponse$default(SFContainer sFContainer, HomeResponse homeResponse, boolean z10, boolean z11, QLaNltKD qLaNltKD, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSanitizedResponse");
            }
            if ((i10 & 8) != 0) {
                qLaNltKD = null;
            }
            sFContainer.getSanitizedResponse(homeResponse, z10, z11, qLaNltKD);
        }
    }

    SFContainer attachObserver(SFDataObserver verticalDataObserver, boolean withLifeCycle);

    void deAttachObserver(SFDataObserver verticalDataObserver, boolean resetSFManager);

    void enableCache(boolean enable);

    void enableRefreshableApi(boolean enable);

    /* JADX INFO: renamed from: getLastSFResponse */
    HomeResponse getPreviousHomeResponse();

    /* JADX INFO: renamed from: getLastSanitizedResponse */
    SanitizedResponseModel getPreviousSanitizeModel();

    void getSanitizedResponse(HomeResponse response, boolean isCacheResponse, QLaNltKD coroutineScope);

    void getSanitizedResponse(HomeResponse response, boolean isCacheResponse, boolean overideNetworkWithCache, QLaNltKD coroutineScope);

    HomeResponse getStoreFrontCacheResponse(Context context, String sfUrl);

    void getStoreFrontReponse(HashMap<String, String> header, QLaNltKD coroutineScope);

    void getStoreFrontReponseFromUrl(String verticalUrl, HashMap<String, String> header, QLaNltKD coroutineScope, SFInitEventModel sfInitEventModel);

    ITooltipManager getTooltipManager();

    void refreshStorefront(HashMap<String, String> header, String tag, RecoUtils recoUtils, QLaNltKD coroutineScope);

    void setForcedStorefrontUIType(String storefrontUiType);

    SFContainer setLifecycleComponents(SFLifeCycleDataModel sfLifeCycleDataModel);

    boolean showRatingPopup(FragmentActivity hostActivity);

    void strictCacheMode(boolean strictCacheModeEnabled);

    boolean updateInitModel(SFContainerModel sfContainerModel);

    void writeStoreFrontCacheResponse(Context context, HomeResponse response, String sfUrl);
}
