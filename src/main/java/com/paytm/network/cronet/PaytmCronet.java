package com.paytm.network.cronet;

import android.content.Context;
import android.os.Looper;
import com.paytm.network.CJRVolley;
import com.paytm.network.CustomDnsResolver;
import com.paytm.network.IPv6OnlyDns;
import com.paytm.network.NetworkModuleProvider;
import com.paytm.network.download.FileDownloadManager;
import com.paytm.network.utils.BrotliUtils;
import com.paytm.network.utils.CronetUtils;
import com.paytm.network.utils.DeviceUtils;
import com.paytm.network.utils.NetworkModule;
import com.paytm.network.utils.SSLPinningUtils;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.File;
import java.net.Inet6Address;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.chromium.net.CronetEngine;
import org.chromium.net.ExperimentalCronetEngine;
import org.chromium.net.RequestFinishedInfo;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002VWB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020#H\u0000¢\u0006\u0002\b$J\u001f\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b$J\u0017\u0010&\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b(J\u0015\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0005H\u0000¢\u0006\u0002\b,J\n\u0010-\u001a\u0004\u0018\u00010\u0007H\u0016J\u001b\u00102\u001a\b\u0012\u0004\u0012\u000204032\u0006\u00105\u001a\u00020\u0005H\u0000¢\u0006\u0002\b6J\u0012\u00109\u001a\u0004\u0018\u00010\u00072\u0006\u00105\u001a\u00020\u0005H\u0007J#\u0010:\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00052\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000503H\u0001¢\u0006\u0002\b<J(\u0010@\u001a\u0004\u0018\u00010\u00072\u0006\u00105\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00052\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000503H\u0007J\r\u0010C\u001a\u00020DH\u0001¢\u0006\u0002\bEJ\r\u0010F\u001a\u00020DH\u0001¢\u0006\u0002\bGJ#\u0010H\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00052\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000503H\u0001¢\u0006\u0002\bJJ\u000e\u0010K\u001a\u00020\u00142\u0006\u0010L\u001a\u00020MJ\r\u0010N\u001a\u00020\u0014H\u0000¢\u0006\u0002\bOJ\u0006\u0010P\u001a\u00020\u0014J\b\u0010Q\u001a\u00020\u0014H\u0016J\r\u0010R\u001a\u00020\u0014H\u0000¢\u0006\u0002\bSJ\u000e\u0010T\u001a\u00020\u00052\u0006\u0010L\u001a\u00020MJ\u0006\u0010U\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001b\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010.\u001a\u00020/X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082T¢\u0006\u0002\n\u0000R\u001a\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000708X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020/X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010>\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020\u000708X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/paytm/network/cronet/PaytmCronet;", "Lcom/paytm/network/cronet/CronetEngineProvider;", "<init>", "()V", RkpDetection.RKP_TAG, "", "cronetEngine", "Lorg/chromium/net/CronetEngine;", "requestCallbackExecutor", "Lkotlin/Lazy;", "Ljava/util/concurrent/ExecutorService;", "getRequestCallbackExecutor", "()Lkotlin/Lazy;", "customDnsFallbackExecutor", "getCustomDnsFallbackExecutor", "cronetEnqueueExecutor", "getCronetEnqueueExecutor", "requestDataUploadExecutor", "getRequestDataUploadExecutor", "isCronetAvailable", "", "Ljava/lang/Boolean;", "cronetInitialisationFailureMsg", "getCronetInitialisationFailureMsg", "()Ljava/lang/String;", "setCronetInitialisationFailureMsg", "(Ljava/lang/String;)V", "cronetRequestHandler", "Lcom/paytm/network/cronet/CronetRequestHandler;", "getCronetRequestHandler", "()Lcom/paytm/network/cronet/CronetRequestHandler;", "cronetRequestHandler$delegate", "Lkotlin/Lazy;", "createCronetEngine", "cronetEngineType", "Lcom/paytm/network/cronet/PaytmCronet$CronetEngineType;", "createCronetEngine$networkmodule_release", "experimentalOptionsJson", "previewExperimentalOptionsForLog", "json", "previewExperimentalOptionsForLog$networkmodule_release", "createCacheDir", "Ljava/io/File;", "cacheDirChildName", "createCacheDir$networkmodule_release", "getCronetEngine", "MAX_IPV6_ENGINES", "", "IPV6_DNS_OFFLOAD_TIMEOUT_SEC", "", "lookupIpv6ForCronetEngine", "", "Ljava/net/Inet6Address;", "host", "lookupIpv6ForCronetEngine$networkmodule_release", "ipv6Engines", "", "getIpv6CronetEngine", "buildIpv6HostResolverRulesJson", "v6Addresses", "buildIpv6HostResolverRulesJson$networkmodule_release", "MAX_CUSTOM_DNS_ENGINES", "customDnsEngines", "Lcom/paytm/network/cronet/PaytmCronet$CustomDnsEngineKey;", "getCustomDnsCronetEngine", "dnsServer", "resolvedIps", "shutdownCustomDnsEnginesAndClearSticky", "", "shutdownCustomDnsEnginesAndClearSticky$networkmodule_release", "clearCustomDnsEnginesForTest", "clearCustomDnsEnginesForTest$networkmodule_release", "buildHostResolverRulesJson", "ips", "buildHostResolverRulesJson$networkmodule_release", "isCronetProviderAvailable", "context", "Landroid/content/Context;", "isCronetProviderAvailable_2", "isCronetProviderAvailable_2$networkmodule_release", "shouldUseCronet", "reinitializeCronet", "shutDownCronetEngine", "shutDownCronetEngine$networkmodule_release", "getCronetProviders", "isCronetProviderInstalled", "CronetEngineType", "CustomDnsEngineKey", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmCronet implements CronetEngineProvider {
    private static final long IPV6_DNS_OFFLOAD_TIMEOUT_SEC = 30;
    private static final int MAX_CUSTOM_DNS_ENGINES = 8;
    private static final int MAX_IPV6_ENGINES = 8;
    private static final String TAG = "PaytmCronet";
    private static CronetEngine cronetEngine;
    private static final Map<CustomDnsEngineKey, CronetEngine> customDnsEngines;
    private static final Map<String, CronetEngine> ipv6Engines;
    private static Boolean isCronetAvailable;
    public static final PaytmCronet INSTANCE = new PaytmCronet();
    private static final Lazy<ExecutorService> requestCallbackExecutor = LazyKt.lazy(new Function0() { // from class: com.paytm.network.cronet.Lx1jI
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PaytmCronet.requestCallbackExecutor$lambda$0();
        }
    });
    private static final Lazy<ExecutorService> customDnsFallbackExecutor = LazyKt.lazy(new Function0() { // from class: com.paytm.network.cronet.Bv3FS
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PaytmCronet.customDnsFallbackExecutor$lambda$3();
        }
    });
    private static final Lazy<ExecutorService> cronetEnqueueExecutor = LazyKt.lazy(new Function0() { // from class: com.paytm.network.cronet.VVpVRy
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Executors.newSingleThreadExecutor();
        }
    });
    private static final Lazy<ExecutorService> requestDataUploadExecutor = LazyKt.lazy(new Function0() { // from class: com.paytm.network.cronet.SFMiYa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PaytmCronet.requestDataUploadExecutor$lambda$5();
        }
    });
    private static String cronetInitialisationFailureMsg = "";

    /* JADX INFO: renamed from: cronetRequestHandler$delegate, reason: from kotlin metadata */
    private static final Lazy cronetRequestHandler = LazyKt.lazy(new Function0() { // from class: com.paytm.network.cronet.U080F
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PaytmCronet.cronetRequestHandler_delegate$lambda$6();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/network/cronet/PaytmCronet$CronetEngineType;", "", "<init>", "(Ljava/lang/String;I)V", "FILE_DOWNLOAD_MANAGER", "API_CALLS", "API_CALLS_IPV6", "API_CALLS_CUSTOM_DNS", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum CronetEngineType {
        FILE_DOWNLOAD_MANAGER,
        API_CALLS,
        API_CALLS_IPV6,
        API_CALLS_CUSTOM_DNS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<CronetEngineType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/paytm/network/cronet/PaytmCronet$CustomDnsEngineKey;", "", "host", "", "dnsServer", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHost", "()Ljava/lang/String;", "getDnsServer", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CustomDnsEngineKey {
        private final String dnsServer;
        private final String host;

        public CustomDnsEngineKey(String host, String dnsServer) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(dnsServer, "dnsServer");
            this.host = host;
            this.dnsServer = dnsServer;
        }

        public static /* synthetic */ CustomDnsEngineKey copy$default(CustomDnsEngineKey customDnsEngineKey, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = customDnsEngineKey.host;
            }
            if ((i10 & 2) != 0) {
                str2 = customDnsEngineKey.dnsServer;
            }
            return customDnsEngineKey.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHost() {
            return this.host;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDnsServer() {
            return this.dnsServer;
        }

        public final CustomDnsEngineKey copy(String host, String dnsServer) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(dnsServer, "dnsServer");
            return new CustomDnsEngineKey(host, dnsServer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomDnsEngineKey)) {
                return false;
            }
            CustomDnsEngineKey customDnsEngineKey = (CustomDnsEngineKey) other;
            return Intrinsics.areEqual(this.host, customDnsEngineKey.host) && Intrinsics.areEqual(this.dnsServer, customDnsEngineKey.dnsServer);
        }

        public final String getDnsServer() {
            return this.dnsServer;
        }

        public final String getHost() {
            return this.host;
        }

        public int hashCode() {
            return this.dnsServer.hashCode() + (this.host.hashCode() * 31);
        }

        public String toString() {
            return "CustomDnsEngineKey(host=" + this.host + ", dnsServer=" + this.dnsServer + ")";
        }
    }

    static {
        Map<String, CronetEngine> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap<String, CronetEngine>() { // from class: com.paytm.network.cronet.PaytmCronet$ipv6Engines$1
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof String) {
                    return containsKey((String) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof CronetEngine) {
                    return containsValue((CronetEngine) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, CronetEngine>> entrySet() {
                return getEntries();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (obj instanceof String) {
                    return get((String) obj);
                }
                return null;
            }

            public /* bridge */ Set<Map.Entry<String, CronetEngine>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                return !(obj instanceof String) ? obj2 : getOrDefault((String) obj, (CronetEngine) obj2);
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<CronetEngine> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (obj instanceof String) {
                    return remove((String) obj);
                }
                return null;
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, CronetEngine> eldest) {
                Intrinsics.checkNotNullParameter(eldest, "eldest");
                int activeRequestCount = 0;
                if (size() <= 8) {
                    return false;
                }
                CronetEngine value = eldest.getValue();
                try {
                    activeRequestCount = value.getActiveRequestCount();
                } catch (Throwable unused) {
                }
                if (activeRequestCount != 0) {
                    System.identityHashCode(value);
                    Objects.toString(eldest.getKey());
                    return true;
                }
                try {
                    System.identityHashCode(value);
                    value.shutdown();
                    Objects.toString(eldest.getKey());
                    return true;
                } catch (Throwable unused2) {
                    Objects.toString(eldest.getKey());
                    return true;
                }
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<CronetEngine> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(CronetEngine cronetEngine2) {
                return super.containsValue((Object) cronetEngine2);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ CronetEngine get(Object obj) {
                if (obj instanceof String) {
                    return get((String) obj);
                }
                return null;
            }

            public final /* bridge */ CronetEngine getOrDefault(Object obj, CronetEngine cronetEngine2) {
                return !(obj instanceof String) ? cronetEngine2 : getOrDefault((String) obj, cronetEngine2);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ CronetEngine remove(Object obj) {
                if (obj instanceof String) {
                    return remove((String) obj);
                }
                return null;
            }

            public /* bridge */ CronetEngine get(String str) {
                return (CronetEngine) super.get((Object) str);
            }

            public /* bridge */ CronetEngine getOrDefault(String str, CronetEngine cronetEngine2) {
                return (CronetEngine) super.getOrDefault((Object) str, cronetEngine2);
            }

            public /* bridge */ CronetEngine remove(String str) {
                return (CronetEngine) super.remove((Object) str);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof String) && (obj2 instanceof CronetEngine)) {
                    return remove((String) obj, (CronetEngine) obj2);
                }
                return false;
            }

            public /* bridge */ boolean remove(String str, CronetEngine cronetEngine2) {
                return super.remove((Object) str, (Object) cronetEngine2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        ipv6Engines = mapSynchronizedMap;
        Map<CustomDnsEngineKey, CronetEngine> mapSynchronizedMap2 = Collections.synchronizedMap(new LinkedHashMap<CustomDnsEngineKey, CronetEngine>() { // from class: com.paytm.network.cronet.PaytmCronet$customDnsEngines$1
            public /* bridge */ boolean containsKey(PaytmCronet.CustomDnsEngineKey customDnsEngineKey) {
                return super.containsKey((Object) customDnsEngineKey);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof CronetEngine) {
                    return containsValue((CronetEngine) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<PaytmCronet.CustomDnsEngineKey, CronetEngine>> entrySet() {
                return getEntries();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (obj instanceof PaytmCronet.CustomDnsEngineKey) {
                    return get((PaytmCronet.CustomDnsEngineKey) obj);
                }
                return null;
            }

            public /* bridge */ Set<Map.Entry<PaytmCronet.CustomDnsEngineKey, CronetEngine>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<PaytmCronet.CustomDnsEngineKey> getKeys() {
                return super.keySet();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                return !(obj instanceof PaytmCronet.CustomDnsEngineKey) ? obj2 : getOrDefault((PaytmCronet.CustomDnsEngineKey) obj, (CronetEngine) obj2);
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<CronetEngine> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<PaytmCronet.CustomDnsEngineKey> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (obj instanceof PaytmCronet.CustomDnsEngineKey) {
                    return remove((PaytmCronet.CustomDnsEngineKey) obj);
                }
                return null;
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<PaytmCronet.CustomDnsEngineKey, CronetEngine> eldest) {
                Intrinsics.checkNotNullParameter(eldest, "eldest");
                int activeRequestCount = 0;
                if (size() <= 8) {
                    return false;
                }
                CronetEngine value = eldest.getValue();
                try {
                    activeRequestCount = value.getActiveRequestCount();
                } catch (Throwable unused) {
                }
                if (activeRequestCount != 0) {
                    System.identityHashCode(value);
                    Objects.toString(eldest.getKey());
                    return true;
                }
                try {
                    System.identityHashCode(value);
                    value.shutdown();
                    Objects.toString(eldest.getKey());
                    return true;
                } catch (Throwable unused2) {
                    Objects.toString(eldest.getKey());
                    return true;
                }
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<CronetEngine> values() {
                return getValues();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof PaytmCronet.CustomDnsEngineKey) {
                    return containsKey((PaytmCronet.CustomDnsEngineKey) obj);
                }
                return false;
            }

            public /* bridge */ boolean containsValue(CronetEngine cronetEngine2) {
                return super.containsValue((Object) cronetEngine2);
            }

            public /* bridge */ CronetEngine get(PaytmCronet.CustomDnsEngineKey customDnsEngineKey) {
                return (CronetEngine) super.get((Object) customDnsEngineKey);
            }

            public /* bridge */ CronetEngine getOrDefault(PaytmCronet.CustomDnsEngineKey customDnsEngineKey, CronetEngine cronetEngine2) {
                return (CronetEngine) super.getOrDefault((Object) customDnsEngineKey, cronetEngine2);
            }

            public /* bridge */ CronetEngine remove(PaytmCronet.CustomDnsEngineKey customDnsEngineKey) {
                return (CronetEngine) super.remove((Object) customDnsEngineKey);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ CronetEngine get(Object obj) {
                if (obj instanceof PaytmCronet.CustomDnsEngineKey) {
                    return get((PaytmCronet.CustomDnsEngineKey) obj);
                }
                return null;
            }

            public final /* bridge */ CronetEngine getOrDefault(Object obj, CronetEngine cronetEngine2) {
                return !(obj instanceof PaytmCronet.CustomDnsEngineKey) ? cronetEngine2 : getOrDefault((PaytmCronet.CustomDnsEngineKey) obj, cronetEngine2);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ CronetEngine remove(Object obj) {
                if (obj instanceof PaytmCronet.CustomDnsEngineKey) {
                    return remove((PaytmCronet.CustomDnsEngineKey) obj);
                }
                return null;
            }

            public /* bridge */ boolean remove(PaytmCronet.CustomDnsEngineKey customDnsEngineKey, CronetEngine cronetEngine2) {
                return super.remove((Object) customDnsEngineKey, (Object) cronetEngine2);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof PaytmCronet.CustomDnsEngineKey) && (obj2 instanceof CronetEngine)) {
                    return remove((PaytmCronet.CustomDnsEngineKey) obj, (CronetEngine) obj2);
                }
                return false;
            }
        });
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap2, "synchronizedMap(...)");
        customDnsEngines = mapSynchronizedMap2;
    }

    private PaytmCronet() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildHostResolverRulesJson$lambda$18(String str, String addr) {
        StringBuilder sb2;
        String str2;
        Intrinsics.checkNotNullParameter(addr, "addr");
        if (StringsKt.contains$default((CharSequence) addr, (CharSequence) p497q7.SFMiYa.COLON, false, 2, (Object) null)) {
            sb2 = new StringBuilder();
            sb2.append("MAP ");
            sb2.append(str);
            sb2.append(" [");
            sb2.append(addr);
            str2 = "]:443";
        } else {
            sb2 = new StringBuilder();
            sb2.append("MAP ");
            sb2.append(str);
            sb2.append(" ");
            sb2.append(addr);
            str2 = ":443";
        }
        sb2.append(str2);
        return sb2.toString();
    }

    @JvmStatic
    public static final String buildHostResolverRulesJson$networkmodule_release(final String host, List<String> ips) throws JSONException {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(ips, "ips");
        ArrayList arrayList = new ArrayList();
        for (Object obj : ips) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, new Function1() { // from class: com.paytm.network.cronet.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return PaytmCronet.buildHostResolverRulesJson$lambda$18(host, (String) obj2);
            }
        }, 30, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("HostResolverRules", new JSONObject().put("host_resolver_rules", strJoinToString$default));
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final String buildIpv6HostResolverRulesJson$networkmodule_release(String host, List<String> v6Addresses) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(v6Addresses, "v6Addresses");
        return buildHostResolverRulesJson$networkmodule_release(host, v6Addresses);
    }

    @JvmStatic
    public static final void clearCustomDnsEnginesForTest$networkmodule_release() {
        Map<CustomDnsEngineKey, CronetEngine> map = customDnsEngines;
        synchronized (map) {
            map.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CronetRequestHandler cronetRequestHandler_delegate$lambda$6() {
        return new CronetRequestHandler(INSTANCE, false, null, null, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExecutorService customDnsFallbackExecutor$lambda$3() {
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        return Executors.newFixedThreadPool(8, new ThreadFactory() { // from class: com.paytm.network.cronet.Gyx10a
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return PaytmCronet.customDnsFallbackExecutor$lambda$3$lambda$2(atomicInteger, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread customDnsFallbackExecutor$lambda$3$lambda$2(AtomicInteger atomicInteger, Runnable runnable) {
        Thread thread = new Thread(runnable, "CustomDnsFallback-" + atomicInteger.incrementAndGet());
        thread.setDaemon(true);
        return thread;
    }

    @JvmStatic
    public static final synchronized CronetEngine getCustomDnsCronetEngine(String host, String dnsServer, List<String> resolvedIps) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(dnsServer, "dnsServer");
        Intrinsics.checkNotNullParameter(resolvedIps, "resolvedIps");
        if (!StringsKt.isBlank(host) && !StringsKt.isBlank(dnsServer)) {
            CustomDnsEngineKey customDnsEngineKey = new CustomDnsEngineKey(host, dnsServer);
            Map<CustomDnsEngineKey, CronetEngine> map = customDnsEngines;
            CronetEngine cronetEngine2 = map.get(customDnsEngineKey);
            if (cronetEngine2 != null) {
                System.identityHashCode(cronetEngine2);
                map.size();
                customDnsEngineKey.toString();
                return cronetEngine2;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : resolvedIps) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                customDnsEngineKey.toString();
                return null;
            }
            String strBuildHostResolverRulesJson$networkmodule_release = buildHostResolverRulesJson$networkmodule_release(host, arrayList);
            try {
                PaytmCronet paytmCronet = INSTANCE;
                CronetEngine cronetEngineCreateCronetEngine$networkmodule_release = paytmCronet.createCronetEngine$networkmodule_release(CronetEngineType.API_CALLS_CUSTOM_DNS, strBuildHostResolverRulesJson$networkmodule_release);
                Map<CustomDnsEngineKey, CronetEngine> map2 = customDnsEngines;
                map2.put(customDnsEngineKey, cronetEngineCreateCronetEngine$networkmodule_release);
                System.identityHashCode(cronetEngineCreateCronetEngine$networkmodule_release);
                map2.size();
                paytmCronet.previewExperimentalOptionsForLog$networkmodule_release(strBuildHostResolverRulesJson$networkmodule_release);
                customDnsEngineKey.toString();
                return cronetEngineCreateCronetEngine$networkmodule_release;
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }

    @JvmStatic
    public static final synchronized CronetEngine getIpv6CronetEngine(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (StringsKt.isBlank(host)) {
            return null;
        }
        Map<String, CronetEngine> map = ipv6Engines;
        CronetEngine cronetEngine2 = map.get(host);
        if (cronetEngine2 != null) {
            System.identityHashCode(cronetEngine2);
            map.size();
            cronetEngine2.getActiveRequestCount();
            return cronetEngine2;
        }
        List<Inet6Address> listLookupIpv6ForCronetEngine$networkmodule_release = INSTANCE.lookupIpv6ForCronetEngine$networkmodule_release(host);
        if (listLookupIpv6ForCronetEngine$networkmodule_release.isEmpty()) {
            return null;
        }
        CollectionsKt.joinToString$default(listLookupIpv6ForCronetEngine$networkmodule_release, ",", null, null, 0, null, new Function1() { // from class: com.paytm.network.cronet.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PaytmCronet.getIpv6CronetEngine$lambda$10((Inet6Address) obj);
            }
        }, 30, null);
        listLookupIpv6ForCronetEngine$networkmodule_release.size();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLookupIpv6ForCronetEngine$networkmodule_release, 10));
        Iterator<T> it2 = listLookupIpv6ForCronetEngine$networkmodule_release.iterator();
        while (it2.hasNext()) {
            String hostAddress = ((Inet6Address) it2.next()).getHostAddress();
            if (hostAddress == null) {
                hostAddress = "";
            }
            arrayList.add(hostAddress);
        }
        String strBuildIpv6HostResolverRulesJson$networkmodule_release = buildIpv6HostResolverRulesJson$networkmodule_release(host, arrayList);
        try {
            PaytmCronet paytmCronet = INSTANCE;
            CronetEngine cronetEngineCreateCronetEngine$networkmodule_release = paytmCronet.createCronetEngine$networkmodule_release(CronetEngineType.API_CALLS_IPV6, strBuildIpv6HostResolverRulesJson$networkmodule_release);
            Map<String, CronetEngine> map2 = ipv6Engines;
            map2.put(host, cronetEngineCreateCronetEngine$networkmodule_release);
            System.identityHashCode(cronetEngineCreateCronetEngine$networkmodule_release);
            map2.size();
            paytmCronet.previewExperimentalOptionsForLog$networkmodule_release(strBuildIpv6HostResolverRulesJson$networkmodule_release);
            return cronetEngineCreateCronetEngine$networkmodule_release;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getIpv6CronetEngine$lambda$10(Inet6Address it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String hostAddress = it2.getHostAddress();
        return hostAddress != null ? hostAddress : "?";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lookupIpv6ForCronetEngine$lambda$8(AtomicReference atomicReference, String str, CountDownLatch countDownLatch) {
        try {
            atomicReference.set(IPv6OnlyDns.lookupIpv6OrEmpty$default(str, null, 2, null));
        } finally {
            countDownLatch.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExecutorService requestCallbackExecutor$lambda$0() {
        return Executors.newFixedThreadPool(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExecutorService requestDataUploadExecutor$lambda$5() {
        return Executors.newFixedThreadPool(8);
    }

    @JvmStatic
    public static final void shutdownCustomDnsEnginesAndClearSticky$networkmodule_release() {
        int activeRequestCount;
        Map<CustomDnsEngineKey, CronetEngine> map = customDnsEngines;
        synchronized (map) {
            for (CronetEngine cronetEngine2 : map.values()) {
                try {
                    activeRequestCount = cronetEngine2.getActiveRequestCount();
                } catch (Throwable unused) {
                    activeRequestCount = 0;
                }
                if (activeRequestCount == 0) {
                    cronetEngine2.shutdown();
                }
            }
            customDnsEngines.clear();
            Unit unit = Unit.INSTANCE;
        }
        CustomDnsResolver.clearStickyHosts();
    }

    public final File createCacheDir$networkmodule_release(String cacheDirChildName) {
        Intrinsics.checkNotNullParameter(cacheDirChildName, "cacheDirChildName");
        File file = new File(NetworkModule.getContext().getCacheDir(), cacheDirChildName);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final CronetEngine createCronetEngine$networkmodule_release(CronetEngineType cronetEngineType) {
        Intrinsics.checkNotNullParameter(cronetEngineType, "cronetEngineType");
        return createCronetEngine$networkmodule_release(cronetEngineType, null);
    }

    @Override // com.paytm.network.cronet.CronetEngineProvider
    public CronetEngine getCronetEngine() {
        if (cronetEngine == null) {
            CronetEngineType cronetEngineType = CronetEngineType.API_CALLS;
            CJRVolley.getTimeDiffFromStart();
            Objects.toString(cronetEngineType);
            CronetEngine cronetEngineCreateCronetEngine$networkmodule_release = createCronetEngine$networkmodule_release(cronetEngineType);
            cronetEngine = cronetEngineCreateCronetEngine$networkmodule_release;
            if (cronetEngineCreateCronetEngine$networkmodule_release != null) {
                System.identityHashCode(cronetEngineCreateCronetEngine$networkmodule_release);
            }
            CronetEngine cronetEngine2 = cronetEngine;
            if (cronetEngine2 != null) {
                cronetEngine2.getActiveRequestCount();
            }
            CJRVolley.getTimeDiffFromStart();
            getCronetRequestHandler();
            CronetEngine cronetEngine3 = cronetEngine;
            if (cronetEngine3 != null) {
                cronetEngine3.addRequestFinishedListener(new RequestFinishedInfo.Listener(Executors.newSingleThreadExecutor()) { // from class: com.paytm.network.cronet.PaytmCronet.getCronetEngine.1
                    @Override // org.chromium.net.RequestFinishedInfo.Listener
                    public void onRequestFinished(RequestFinishedInfo requestInfo) {
                        PaytmCronet.INSTANCE.getCronetRequestHandler().finishRequest$networkmodule_release();
                    }
                });
            }
            CJRVolley.getTimeDiffFromStart();
        }
        return cronetEngine;
    }

    public final Lazy<ExecutorService> getCronetEnqueueExecutor() {
        return cronetEnqueueExecutor;
    }

    public final String getCronetInitialisationFailureMsg() {
        return cronetInitialisationFailureMsg;
    }

    public final String getCronetProviders(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CronetUtils.INSTANCE.getAvailableCronetProviders$networkmodule_release(context);
    }

    public final CronetRequestHandler getCronetRequestHandler() {
        return (CronetRequestHandler) cronetRequestHandler.getValue();
    }

    public final Lazy<ExecutorService> getCustomDnsFallbackExecutor() {
        return customDnsFallbackExecutor;
    }

    public final Lazy<ExecutorService> getRequestCallbackExecutor() {
        return requestCallbackExecutor;
    }

    public final Lazy<ExecutorService> getRequestDataUploadExecutor() {
        return requestDataUploadExecutor;
    }

    public final boolean isCronetProviderAvailable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (isCronetAvailable == null) {
                CronetUtils.INSTANCE.isCronetProviderAvailable$networkmodule_release(context);
                CJRVolley.getTimeDiffFromStart();
                Boolean bool = Boolean.TRUE;
                isCronetAvailable = bool;
                CJRVolley.getTimeDiffFromStart();
                if (Intrinsics.areEqual(isCronetAvailable, bool)) {
                    CJRVolley.getTimeDiffFromStart();
                    getCronetEngine();
                    CJRVolley.getTimeDiffFromStart();
                }
                CJRVolley.getTimeDiffFromStart();
            }
            Boolean bool2 = isCronetAvailable;
            Intrinsics.checkNotNull(bool2, "null cannot be cast to non-null type kotlin.Boolean");
            return bool2.booleanValue();
        } catch (Exception e10) {
            e10.getMessage();
            cronetInitialisationFailureMsg = String.valueOf(e10.getMessage());
            isCronetAvailable = Boolean.FALSE;
            return false;
        }
    }

    public final boolean isCronetProviderAvailable_2$networkmodule_release() {
        try {
            if (isCronetAvailable == null) {
                getCronetEngine();
                isCronetAvailable = Boolean.TRUE;
                CJRVolley.getTimeDiffFromStart();
            }
            Boolean bool = isCronetAvailable;
            Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
            return bool.booleanValue();
        } catch (Throwable th2) {
            th2.getMessage();
            cronetInitialisationFailureMsg = String.valueOf(th2.getMessage());
            isCronetAvailable = Boolean.FALSE;
            return false;
        }
    }

    public final boolean isCronetProviderInstalled() {
        return com.google.android.gms.net.MY3jR.eszJ2B0a();
    }

    public final List<Inet6Address> lookupIpv6ForCronetEngine$networkmodule_release(final String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (!Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return IPv6OnlyDns.lookupIpv6OrEmpty$default(host, null, 2, null);
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final AtomicReference atomicReference = new AtomicReference(CollectionsKt.emptyList());
        requestCallbackExecutor.getValue().execute(new Runnable() { // from class: com.paytm.network.cronet.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                PaytmCronet.lookupIpv6ForCronetEngine$lambda$8(atomicReference, host, countDownLatch);
            }
        });
        if (!countDownLatch.await(30L, TimeUnit.SECONDS)) {
            return CollectionsKt.emptyList();
        }
        Object obj = atomicReference.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (List) obj;
    }

    public final String previewExperimentalOptionsForLog$networkmodule_release(String json) {
        if (json == null || StringsKt.isBlank(json)) {
            return "none";
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(json).optJSONObject("HostResolverRules");
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("host_resolver_rules") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            if (strOptString.length() <= 400) {
                return strOptString;
            }
            return StringsKt.take(strOptString, 400) + "…";
        } catch (Exception unused) {
            if (json.length() <= 200) {
                return json;
            }
            return StringsKt.take(json, 200) + "…";
        }
    }

    @Override // com.paytm.network.cronet.CronetEngineProvider
    public boolean reinitializeCronet() {
        shutdownCustomDnsEnginesAndClearSticky$networkmodule_release();
        if (!shutDownCronetEngine$networkmodule_release()) {
            return false;
        }
        shouldUseCronet();
        return true;
    }

    public final void setCronetInitialisationFailureMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        cronetInitialisationFailureMsg = str;
    }

    public final synchronized boolean shouldUseCronet() {
        return NetworkModule.isCronetEnabled() && isCronetProviderAvailable_2$networkmodule_release();
    }

    public final boolean shutDownCronetEngine$networkmodule_release() {
        CronetEngine cronetEngine2 = cronetEngine;
        if (cronetEngine2 == null) {
            return true;
        }
        if (cronetEngine2.getActiveRequestCount() > 0) {
            System.identityHashCode(cronetEngine2);
            return false;
        }
        try {
            System.identityHashCode(cronetEngine2);
            cronetEngine2.shutdown();
            cronetEngine = null;
            isCronetAvailable = null;
            return true;
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    public final CronetEngine createCronetEngine$networkmodule_release(CronetEngineType cronetEngineType, String experimentalOptionsJson) {
        File fileCreateCacheDir$networkmodule_release;
        long jDiskCacheSizeBytes;
        File fileCreateCacheDir$networkmodule_release2;
        CronetEngine.Builder builder;
        Intrinsics.checkNotNullParameter(cronetEngineType, "cronetEngineType");
        if (cronetEngineType == CronetEngineType.FILE_DOWNLOAD_MANAGER) {
            fileCreateCacheDir$networkmodule_release2 = createCacheDir$networkmodule_release("cronet-download");
            jDiskCacheSizeBytes = FileDownloadManager.INSTANCE.getFileDownloadFolderSize();
        } else {
            if (cronetEngineType == CronetEngineType.API_CALLS_IPV6) {
                String str = "cronet-cache-ipv6-" + System.nanoTime();
                fileCreateCacheDir$networkmodule_release = createCacheDir$networkmodule_release(str);
                jDiskCacheSizeBytes = DeviceUtils.diskCacheSizeBytes(new File(NetworkModule.getContext().getCacheDir(), str), 10485760L);
            } else if (cronetEngineType == CronetEngineType.API_CALLS_CUSTOM_DNS) {
                String str2 = "cronet-cache-customdns-" + System.nanoTime();
                fileCreateCacheDir$networkmodule_release = createCacheDir$networkmodule_release(str2);
                jDiskCacheSizeBytes = DeviceUtils.diskCacheSizeBytes(new File(NetworkModule.getContext().getCacheDir(), str2), 10485760L);
            } else {
                fileCreateCacheDir$networkmodule_release = createCacheDir$networkmodule_release("cronet-cache");
                jDiskCacheSizeBytes = DeviceUtils.diskCacheSizeBytes(new File(NetworkModule.getContext().getCacheDir(), "cronet-cache"), 10485760L);
            }
            fileCreateCacheDir$networkmodule_release2 = fileCreateCacheDir$networkmodule_release;
        }
        boolean z10 = experimentalOptionsJson == null || StringsKt.isBlank(experimentalOptionsJson);
        previewExperimentalOptionsForLog$networkmodule_release(experimentalOptionsJson);
        if (fileCreateCacheDir$networkmodule_release2 != null) {
            fileCreateCacheDir$networkmodule_release2.getAbsolutePath();
        }
        Objects.toString(cronetEngineType);
        if (z10) {
            builder = new CronetEngine.Builder(NetworkModule.getContext());
        } else {
            builder = new ExperimentalCronetEngine.Builder(NetworkModule.getContext()).setExperimentalOptions(experimentalOptionsJson);
            Intrinsics.checkNotNull(builder);
        }
        CronetEngine.Builder builder2 = builder;
        builder2.enableHttp2(true).enableBrotli(BrotliUtils.INSTANCE.isBrotliEnabledForClient()).enableQuic(NetworkModule.isHttp3Enabled()).setStoragePath(fileCreateCacheDir$networkmodule_release2 != null ? fileCreateCacheDir$networkmodule_release2.getAbsolutePath() : null).enableHttpCache(3, jDiskCacheSizeBytes).addQuicHint("www.google.com", 443, 443).addQuicHint("api.paytm.com", 443, 443).setUserAgent(NetworkModule.getUserAgent()).setThreadPriority(NetworkModule.getCronetThreadPriority());
        Map<String, Set<byte[]>> pinsForCronetEngine = SSLPinningUtils.INSTANCE.getPinsForCronetEngine(NetworkModule.getContext());
        Date date = new Date();
        date.setTime(253402108200000L);
        for (Map.Entry<String, Set<byte[]>> entry : pinsForCronetEngine.entrySet()) {
            String key = entry.getKey();
            try {
                builder2.addPublicKeyPins(key, entry.getValue(), true, date);
            } catch (Throwable th2) {
                th2.getMessage();
                NetworkModuleProvider provider = NetworkModule.getProvider();
                if (provider != null) {
                    NetworkModuleProvider.DefaultImpls.logHawkEyeEvent$default(provider, "SSL_Pinning_Error", null, null, key, "Issue while adding in cronet library", null, null, null, null, th2.getMessage(), null, null, 3558, null);
                }
            }
        }
        if (!pinsForCronetEngine.isEmpty()) {
            builder2.enablePublicKeyPinningBypassForLocalTrustAnchors(false);
        }
        CronetEngine cronetEngineBuild = builder2.build();
        System.identityHashCode(cronetEngineBuild);
        try {
            cronetEngineBuild.getVersionString();
        } catch (Throwable unused) {
        }
        if (fileCreateCacheDir$networkmodule_release2 != null) {
            fileCreateCacheDir$networkmodule_release2.getAbsolutePath();
        }
        pinsForCronetEngine.size();
        Objects.toString(cronetEngineType);
        Intrinsics.checkNotNull(cronetEngineBuild);
        return cronetEngineBuild;
    }
}
