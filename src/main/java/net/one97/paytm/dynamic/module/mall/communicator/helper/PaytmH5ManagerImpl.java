package net.one97.paytm.dynamic.module.mall.communicator.helper;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5BroadcastPlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5CartBridgePlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5CommonKeyValuePairPlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5DeeplinkPlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5FetchValuesForKeysProvider;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5FireGAEventPlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5GetImagePlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5LocationPlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5ScanActivityPlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5SharePlugin;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5WhitelistAppDataProvider;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.provider.H5ActivityResultProvider;
import net.one97.paytm.phoenix.provider.H5AuthDataProvider;
import net.one97.paytm.phoenix.provider.H5NavigationClassProvider;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ_\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0012¢\u0006\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010%\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00060)j\b\u0012\u0004\u0012\u00020\u0006`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lnet/one97/paytm/dynamic/module/mall/communicator/helper/PaytmH5ManagerImpl;", "", "<init>", "()V", "Landroid/app/Application;", "application", "", "appPublicKey", "", "init", "(Landroid/app/Application;Ljava/lang/String;)V", "", "Lnet/one97/paytm/phoenix/core/AAnYcst;", "getAvailablePlugins", "()Ljava/util/List;", "getAvailableListOfProviders", "appUniqueId", "urlOrAssetPath", "Landroid/os/Bundle;", "bundleParam", KYCConstants.EXTRA_DEEPLINK_DATA, "", "isTransparent", "tempPlugins", "Ljava/io/Serializable;", "tempProviders", "loadPage", "(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V", "Landroid/content/Context;", "context", "getDefaultBundleData", "(Landroid/content/Context;)Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "putExtraBundleData", "(Landroid/os/Bundle;)V", "gaClientId", "Ljava/lang/String;", "defaultBundle", "Landroid/os/Bundle;", "isH5Init", "Z", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "appListingData", "Ljava/util/HashSet;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmH5ManagerImpl {
    private static Bundle defaultBundle;
    private static boolean isH5Init;
    public static final PaytmH5ManagerImpl INSTANCE = new PaytmH5ManagerImpl();
    private static String gaClientId = "";
    private static final HashSet<String> appListingData = new HashSet<>();
    public static final int $stable = 8;

    private PaytmH5ManagerImpl() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadPage$default(PaytmH5ManagerImpl paytmH5ManagerImpl, String str, String str2, Bundle bundle, String str3, boolean z10, List list, List list2, int i10, Object obj) throws JSONException {
        if ((i10 & 32) != 0) {
            list = null;
        }
        if ((i10 & 64) != 0) {
            list2 = null;
        }
        paytmH5ManagerImpl.loadPage(str, str2, bundle, str3, z10, list, list2);
    }

    public final List<Object> getAvailableListOfProviders() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new H5NavigationClassProvider());
        arrayList.add(new H5WhitelistAppDataProvider());
        arrayList.add(new H5AuthDataProvider());
        arrayList.add(new H5ActivityResultProvider());
        arrayList.add(new H5FetchValuesForKeysProvider());
        return arrayList;
    }

    public final List<net.one97.paytm.phoenix.core.AAnYcst> getAvailablePlugins() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new H5CommonKeyValuePairPlugin());
        arrayList.add(new H5BroadcastPlugin());
        arrayList.add(new H5CartBridgePlugin());
        arrayList.add(new H5FireGAEventPlugin());
        arrayList.add(new H5DeeplinkPlugin());
        arrayList.add(new H5GetImagePlugin());
        arrayList.add(new H5SharePlugin(new String[0]));
        arrayList.add(new H5ScanActivityPlugin(new String[0]));
        arrayList.add(new H5LocationPlugin());
        arrayList.add(new Nn.MY3jR());
        return arrayList;
    }

    public final Bundle getDefaultBundleData(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundle = new Bundle();
        try {
            bundle.putString("pullRefresh", "NO");
            bundle.putString("canPullDown", "NO");
            bundle.putString(PayUtility.DEVICE_NAME, Lx1jI.oFBLnx7());
            bundle.putString("appVersion", Lx1jI.aNB31q(context));
            bundle.putString("osVersion", String.valueOf(Lx1jI.wzitIAJ8()));
            bundle.putString("deviceId", Lx1jI.dhljW(context));
            bundle.putString("applicationName", "Paytm");
            bundle.putString("applicationId", CJRConstants.LIBRARY_PACKAGE_NAME);
        } catch (Exception unused) {
        }
        return bundle;
    }

    public final void init(Application application, String appPublicKey) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(appPublicKey, "appPublicKey");
        if (isH5Init) {
            return;
        }
        defaultBundle = getDefaultBundleData(application);
        PhoenixManager.init$default(PhoenixManager.INSTANCE, application, getAvailablePlugins(), getAvailableListOfProviders(), true, false, null, 48, null);
        isH5Init = true;
    }

    public final void loadPage(String appUniqueId, String urlOrAssetPath, Bundle bundle, String str, boolean z10) throws JSONException {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        loadPage$default(this, appUniqueId, urlOrAssetPath, bundle, str, z10, null, null, 96, null);
    }

    public final void putExtraBundleData(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putString("gaClientId", gaClientId);
    }

    public final void loadPage(String appUniqueId, String urlOrAssetPath, Bundle bundle, String str, boolean z10, List<? extends net.one97.paytm.phoenix.core.AAnYcst> list) throws JSONException {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        loadPage$default(this, appUniqueId, urlOrAssetPath, bundle, str, z10, list, null, 64, null);
    }

    public final void loadPage(String appUniqueId, String urlOrAssetPath, Bundle bundleParam, String deeplinkData, boolean isTransparent, List<? extends net.one97.paytm.phoenix.core.AAnYcst> tempPlugins, List<? extends Serializable> tempProviders) throws JSONException {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        if (TextUtils.isEmpty(appUniqueId) || TextUtils.isEmpty(urlOrAssetPath)) {
            return;
        }
        Bundle bundle = new Bundle();
        Bundle bundle2 = defaultBundle;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleParam != null) {
            bundle.putAll(bundleParam);
        }
        putExtraBundleData(bundle);
        PhoenixManager.loadPage$default(appUniqueId, urlOrAssetPath, null, bundle, deeplinkData, isTransparent, tempPlugins, tempProviders, null, 256, null);
    }
}
