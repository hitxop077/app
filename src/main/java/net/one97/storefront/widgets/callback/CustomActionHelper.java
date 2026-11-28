package net.one97.storefront.widgets.callback;

import android.app.Activity;
import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.internal.SFRVObserver;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFPreInflateLayoutManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u001c\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\b\u001a\u0004\u0018\u00010\tJ2\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u0019\u001a\u00020\u00142\b\u0010\b\u001a\u0004\u0018\u00010\tJ\f\u0010\u001a\u001a\u00020\u0016*\u0004\u0018\u00010\tJ\f\u0010\u001b\u001a\u00020\u0016*\u0004\u0018\u00010\tJ\u000e\u0010\u001c\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\u001d\u001a\u00020\u00162\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\u001e"}, d2 = {"Lnet/one97/storefront/widgets/callback/CustomActionHelper;", "", "<init>", "()V", "getHostActivity", "Landroid/app/Activity;", "context", "Landroid/content/Context;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getContext", "getPreLayoutManager", "Lnet/one97/storefront/utils/SFPreInflateLayoutManager;", "configurePooling", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "mgr", "Landroidx/recyclerview/widget/LinearLayoutManager;", "type", "", "releaseFlag", "", "getHostRVObserver", "Lnet/one97/storefront/client/internal/SFRVObserver;", "getFlavour", "isHomeExpEnabled", "isPaytmColorSupported", "getPaytmColorSupport", "isDarkModeEnabled", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomActionHelper {
    public static final int $stable = 0;
    public static final CustomActionHelper INSTANCE = new CustomActionHelper();

    private CustomActionHelper() {
    }

    public static /* synthetic */ void configurePooling$default(CustomActionHelper customActionHelper, RecyclerView recyclerView, LinearLayoutManager linearLayoutManager, CustomAction customAction, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        customActionHelper.configurePooling(recyclerView, linearLayoutManager, customAction, str, z10);
    }

    public final void configurePooling(RecyclerView recyclerView, LinearLayoutManager mgr, CustomAction customAction, String type, boolean releaseFlag) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(mgr, "mgr");
        Intrinsics.checkNotNullParameter(type, "type");
        SFPreInflateLayoutManager preLayoutManager = getPreLayoutManager(customAction);
        if (preLayoutManager == null || !preLayoutManager.getPoolMap().containsKey(type)) {
            return;
        }
        recyclerView.setRecycledViewPool(preLayoutManager.getPoolMap().get(type));
        SFPreInflateLayoutManager.INSTANCE.logD("Pooling detected for child RV " + type);
        if (releaseFlag) {
            mgr.setRecycleChildrenOnDetach(false);
        }
    }

    public final Context getContext(Context context, CustomAction customAction) {
        ActivityListener activityListener;
        if (context instanceof Activity) {
            return context;
        }
        if (customAction == null || (activityListener = customAction.getActivityListener()) == null) {
            return null;
        }
        return activityListener.getHostActivity();
    }

    public final String getFlavour(CustomAction customAction) {
        ISFContainerDataProvider isfContainerDataProvider;
        String sFFlavour;
        return (customAction == null || (isfContainerDataProvider = customAction.getIsfContainerDataProvider()) == null || (sFFlavour = isfContainerDataProvider.getSfFlavour()) == null) ? SFConstants.FLAVOUR_TYPE_LEGACY : sFFlavour;
    }

    public final Activity getHostActivity(Context context, CustomAction customAction) {
        ActivityListener activityListener;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (customAction == null || (activityListener = customAction.getActivityListener()) == null) {
            return null;
        }
        return activityListener.getHostActivity();
    }

    public final SFRVObserver getHostRVObserver(CustomAction customAction) {
        ISFRVObsProvider sfRVProvider;
        if (customAction == null || (sfRVProvider = customAction.getSfRVProvider()) == null) {
            return null;
        }
        return sfRVProvider.getRVObserver();
    }

    public final boolean getPaytmColorSupport(CustomAction customAction) {
        Intrinsics.checkNotNullParameter(customAction, "customAction");
        return isPaytmColorSupported(customAction);
    }

    public final SFPreInflateLayoutManager getPreLayoutManager(CustomAction customAction) {
        PerfCustomizationListener perfCustomListener;
        if (customAction == null || (perfCustomListener = customAction.getPerfCustomListener()) == null) {
            return null;
        }
        return perfCustomListener.getPerformanceManager();
    }

    public final boolean isDarkModeEnabled(CustomAction customAction) {
        ISFContainerDataProvider isfContainerDataProvider;
        if (customAction == null || (isfContainerDataProvider = customAction.getIsfContainerDataProvider()) == null) {
            return false;
        }
        return isfContainerDataProvider.isPaytmDarkEnabled();
    }

    public final boolean isHomeExpEnabled(CustomAction customAction) {
        ISFContainerDataProvider isfContainerDataProvider;
        String storefrontUIType;
        if (customAction == null || (isfContainerDataProvider = customAction.getIsfContainerDataProvider()) == null || (storefrontUIType = isfContainerDataProvider.getStorefrontUIType()) == null) {
            return false;
        }
        return storefrontUIType.equals("v1");
    }

    public final boolean isPaytmColorSupported(CustomAction customAction) {
        ISFContainerDataProvider isfContainerDataProvider;
        return ((customAction == null || (isfContainerDataProvider = customAction.getIsfContainerDataProvider()) == null) ? false : isfContainerDataProvider.get$isDarkMode()) && isHomeExpEnabled(customAction);
    }
}
