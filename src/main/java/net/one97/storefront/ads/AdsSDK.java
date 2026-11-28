package net.one97.storefront.ads;

import android.content.Context;
import android.os.AsyncTask;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.ads.utils.OmSessionUtil;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, d2 = {"Lnet/one97/storefront/ads/AdsSDK;", "", "versionName", "", "<init>", "(Ljava/lang/String;)V", "value", "version", "getVersion", "()Ljava/lang/String;", "partnerName", "getPartnerName", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdsSDK {
    private static AdsSDK instance;
    private static OmSessionUtil instanceSfOMHandler;
    private static SfAdsSDKSignalEventListener listener;
    private String partnerName;
    private String version;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u001c\u0010\u001d\u001a\u00020\u00152\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u001fH\u0007J\u001c\u0010 \u001a\u00020\u00152\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u001fH\u0007R&\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR&\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lnet/one97/storefront/ads/AdsSDK$Companion;", "", "<init>", "()V", "instance", "Lnet/one97/storefront/ads/AdsSDK;", "getInstance$annotations", "getInstance", "()Lnet/one97/storefront/ads/AdsSDK;", "setInstance", "(Lnet/one97/storefront/ads/AdsSDK;)V", "instanceSfOMHandler", "Lnet/one97/storefront/ads/utils/OmSessionUtil;", "getInstanceSfOMHandler$annotations", "getInstanceSfOMHandler", "()Lnet/one97/storefront/ads/utils/OmSessionUtil;", "setInstanceSfOMHandler", "(Lnet/one97/storefront/ads/utils/OmSessionUtil;)V", "listener", "Lnet/one97/storefront/ads/SfAdsSDKSignalEventListener;", "init", "", "context", "Landroid/content/Context;", "versionName", "", "isFromAppLaunch", "", "setAdsSDKSignalEventListener", "receiveSignalEventData", Item.CTA_URL_TYPE_MAP, "", "receiveSignalEventDataForWorkManager", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void init$lambda$0(String str, Context context) {
            try {
                Companion companion = AdsSDK.INSTANCE;
                companion.setInstance(new AdsSDK(str, null));
                companion.setInstanceSfOMHandler(new OmSessionUtil(context));
                OmSessionUtil instanceSfOMHandler = companion.getInstanceSfOMHandler();
                if (instanceSfOMHandler != null) {
                    instanceSfOMHandler.init();
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }

        public final AdsSDK getInstance() {
            return AdsSDK.instance;
        }

        public final OmSessionUtil getInstanceSfOMHandler() {
            return AdsSDK.instanceSfOMHandler;
        }

        @JvmStatic
        public final void init(final Context context, final String versionName, boolean isFromAppLaunch) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            if (isFromAppLaunch) {
                try {
                    SfAdsManager.INSTANCE.init();
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: net.one97.storefront.ads.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    AdsSDK.Companion.init$lambda$0(versionName, context);
                }
            });
        }

        @JvmStatic
        public final void receiveSignalEventData(Map<String, Object> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            Objects.toString(map);
            SfAdsSDKSignalEventListener sfAdsSDKSignalEventListener = AdsSDK.listener;
            if (sfAdsSDKSignalEventListener != null) {
                sfAdsSDKSignalEventListener.onSignalEventsReceived(map);
            }
        }

        @JvmStatic
        public final void receiveSignalEventDataForWorkManager(Map<String, Object> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            Objects.toString(map);
            SfAdsSDKSignalEventListener sfAdsSDKSignalEventListener = AdsSDK.listener;
            if (sfAdsSDKSignalEventListener != null) {
                sfAdsSDKSignalEventListener.onSignalEventsReceivedForWorkManager(map);
            }
        }

        @JvmStatic
        public final void setAdsSDKSignalEventListener(SfAdsSDKSignalEventListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            AdsSDK.listener = listener;
        }

        public final void setInstance(AdsSDK adsSDK) {
            AdsSDK.instance = adsSDK;
        }

        public final void setInstanceSfOMHandler(OmSessionUtil omSessionUtil) {
            AdsSDK.instanceSfOMHandler = omSessionUtil;
        }

        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getInstanceSfOMHandler$annotations() {
        }
    }

    public /* synthetic */ AdsSDK(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public static final AdsSDK getInstance() {
        return INSTANCE.getInstance();
    }

    public static final OmSessionUtil getInstanceSfOMHandler() {
        return INSTANCE.getInstanceSfOMHandler();
    }

    @JvmStatic
    public static final void init(Context context, String str, boolean z10) {
        INSTANCE.init(context, str, z10);
    }

    @JvmStatic
    public static final void receiveSignalEventData(Map<String, Object> map) {
        INSTANCE.receiveSignalEventData(map);
    }

    @JvmStatic
    public static final void receiveSignalEventDataForWorkManager(Map<String, Object> map) {
        INSTANCE.receiveSignalEventDataForWorkManager(map);
    }

    @JvmStatic
    public static final void setAdsSDKSignalEventListener(SfAdsSDKSignalEventListener sfAdsSDKSignalEventListener) {
        INSTANCE.setAdsSDKSignalEventListener(sfAdsSDKSignalEventListener);
    }

    public static final void setInstance(AdsSDK adsSDK) {
        INSTANCE.setInstance(adsSDK);
    }

    public static final void setInstanceSfOMHandler(OmSessionUtil omSessionUtil) {
        INSTANCE.setInstanceSfOMHandler(omSessionUtil);
    }

    public final String getPartnerName() {
        return this.partnerName;
    }

    public final String getVersion() {
        return this.version;
    }

    private AdsSDK(String str) {
        this.version = str;
        this.partnerName = "PAYTM";
    }
}
