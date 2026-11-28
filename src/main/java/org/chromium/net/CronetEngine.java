package org.chromium.net;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandlerFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class CronetEngine {
    public static final int ACTIVE_REQUEST_COUNT_UNKNOWN = -1;
    public static final int CONNECTION_METRIC_UNKNOWN = -1;
    public static final int EFFECTIVE_CONNECTION_TYPE_2G = 3;
    public static final int EFFECTIVE_CONNECTION_TYPE_3G = 4;
    public static final int EFFECTIVE_CONNECTION_TYPE_4G = 5;
    public static final int EFFECTIVE_CONNECTION_TYPE_OFFLINE = 1;
    public static final int EFFECTIVE_CONNECTION_TYPE_SLOW_2G = 2;
    public static final int EFFECTIVE_CONNECTION_TYPE_UNKNOWN = 0;
    private static final String TAG = "CronetEngine";
    public static final long UNBIND_NETWORK_HANDLE = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public static class Builder {
        public static final int HTTP_CACHE_DISABLED = 0;
        public static final int HTTP_CACHE_DISK = 3;
        public static final int HTTP_CACHE_DISK_NO_HTTP = 2;
        public static final int HTTP_CACHE_IN_MEMORY = 1;
        private static final String TAG = "CronetEngine.Builder";
        protected final ICronetEngineBuilder mBuilderDelegate;
        private final List<N1vNRFSd.MY3jR> mExperimentalOptionsPatches;
        protected JSONObject mParsedExperimentalOptions;

        /* JADX INFO: compiled from: Obfuscated */
        public static abstract class LibraryLoader {
            public abstract void loadLibrary(String str);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Comparator {
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public int compare(CronetProvider.MY3jR mY3jR, CronetProvider.MY3jR mY3jR2) {
                if (CronetProvider.PROVIDER_NAME_FALLBACK.equals(mY3jR.eszJ2B0a.getName())) {
                    return 1;
                }
                if (CronetProvider.PROVIDER_NAME_FALLBACK.equals(mY3jR2.eszJ2B0a.getName())) {
                    return -1;
                }
                return -Builder.compareVersions(mY3jR.eszJ2B0a.getVersion(), mY3jR2.eszJ2B0a.getVersion());
            }
        }

        public Builder(Context context) {
            this(createBuilderDelegate(context));
        }

        public static int compareVersions(String str, String str2) {
            if (str == null || str2 == null) {
                throw new IllegalArgumentException("The input values cannot be null");
            }
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            for (int i10 = 0; i10 < strArrSplit.length && i10 < strArrSplit2.length; i10++) {
                try {
                    int i11 = Integer.parseInt(strArrSplit[i10]);
                    int i12 = Integer.parseInt(strArrSplit2[i10]);
                    if (i11 != i12) {
                        return Integer.signum(i11 - i12);
                    }
                } catch (NumberFormatException e10) {
                    throw new IllegalArgumentException("Unable to convert version segments into integers: " + strArrSplit[i10] + " & " + strArrSplit2[i10], e10);
                }
            }
            return Integer.signum(strArrSplit.length - strArrSplit2.length);
        }

        private static ICronetEngineBuilder createBuilderDelegate(Context context) {
            Ct.MY3jR mY3jREszJ2B0a = Ct.MY3jR.eszJ2B0a("CronetEngine#createBuilderDelegate");
            try {
                long jUptimeMillis = SystemClock.uptimeMillis();
                CronetProvider.MY3jR mY3jR = getEnabledCronetProviders(context, new ArrayList(CronetProvider.getAllProviderInfos(context))).get(0);
                Ft.MY3jR mY3jREszJ2B0a2 = Ft.LNd998w.eszJ2B0a(context, mY3jR.aXYSYCVY);
                Ft.MY3jR.C0050MY3jR c0050MY3jR = new Ft.MY3jR.C0050MY3jR();
                try {
                    c0050MY3jR.ivfTYNl = Boolean.FALSE;
                    c0050MY3jR.aXYSYCVY = Ft.MY3jR.C0050MY3jR.EnumC0051MY3jR.API;
                    c0050MY3jR.zDWsfFRp = mY3jR.aXYSYCVY;
                    c0050MY3jR.oZ7qYn = Process.myUid();
                    c0050MY3jR.osx7Pl0E = new Ft.MY3jR.RFQ3AA8(ApiVersion.getCronetVersion());
                    if (Log.isLoggable(TAG, 3)) {
                        String.format("Using '%s' provider for creating CronetEngine.Builder.", mY3jR.eszJ2B0a);
                    }
                    ICronetEngineBuilder iCronetEngineBuilder = mY3jR.eszJ2B0a.createBuilder().mBuilderDelegate;
                    String implCronetVersion = getImplCronetVersion(iCronetEngineBuilder);
                    if (implCronetVersion != null) {
                        c0050MY3jR.dUI84 = new Ft.MY3jR.RFQ3AA8(implCronetVersion);
                    }
                    c0050MY3jR.eszJ2B0a = iCronetEngineBuilder.getLogCronetInitializationRef();
                    c0050MY3jR.ivfTYNl = Boolean.TRUE;
                    c0050MY3jR.eLbhX59K = (int) (SystemClock.uptimeMillis() - jUptimeMillis);
                    mY3jREszJ2B0a2.eszJ2B0a(c0050MY3jR);
                    if (mY3jREszJ2B0a != null) {
                        mY3jREszJ2B0a.close();
                    }
                    return iCronetEngineBuilder;
                } catch (Throwable th2) {
                    c0050MY3jR.eLbhX59K = (int) (SystemClock.uptimeMillis() - jUptimeMillis);
                    mY3jREszJ2B0a2.eszJ2B0a(c0050MY3jR);
                    throw th2;
                }
            } catch (Throwable th3) {
                if (mY3jREszJ2B0a != null) {
                    try {
                        mY3jREszJ2B0a.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        }

        public static List<CronetProvider.MY3jR> getEnabledCronetProviders(Context context, List<CronetProvider.MY3jR> list) {
            if (list.isEmpty()) {
                throw new RuntimeException("Unable to find any Cronet provider. Have you included all necessary jars?");
            }
            Iterator<CronetProvider.MY3jR> it2 = list.iterator();
            while (it2.hasNext()) {
                if (!it2.next().eszJ2B0a.isEnabled()) {
                    it2.remove();
                }
            }
            if (list.isEmpty()) {
                throw new RuntimeException("All available Cronet providers are disabled. A provider should be enabled before it can be used.");
            }
            Collections.sort(list, new MY3jR());
            return list;
        }

        private static int getImplApiLevel(ICronetEngineBuilder iCronetEngineBuilder) {
            try {
                Method implVersionMethod = getImplVersionMethod(iCronetEngineBuilder, "getApiLevel");
                if (implVersionMethod == null) {
                    return -1;
                }
                return ((Integer) implVersionMethod.invoke(null, null)).intValue();
            } catch (ReflectiveOperationException e10) {
                throw new RuntimeException("Failed to retrieve Cronet impl API level", e10);
            }
        }

        private static String getImplCronetVersion(ICronetEngineBuilder iCronetEngineBuilder) {
            try {
                Method implVersionMethod = getImplVersionMethod(iCronetEngineBuilder, "getCronetVersion");
                if (implVersionMethod == null) {
                    return null;
                }
                return (String) implVersionMethod.invoke(null, null);
            } catch (ReflectiveOperationException e10) {
                throw new RuntimeException("Failed to retrieve Cronet impl version", e10);
            }
        }

        private static Method getImplVersionMethod(ICronetEngineBuilder iCronetEngineBuilder, String str) {
            try {
                return iCronetEngineBuilder.getClass().getClassLoader().loadClass("org.chromium.net.impl.ImplVersion").getMethod(str, null);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
                return null;
            }
        }

        private int getMaximumApiLevel() {
            return ApiVersion.getMaximumAvailableApiLevel();
        }

        private void maybeSetExperimentalOptions() {
            JSONObject jSONObjectEszJ2B0a = N1vNRFSd.eszJ2B0a(this.mParsedExperimentalOptions, this.mExperimentalOptionsPatches);
            if (jSONObjectEszJ2B0a != null) {
                this.mBuilderDelegate.setExperimentalOptions(jSONObjectEszJ2B0a.toString());
            }
        }

        public Builder addPublicKeyPins(String str, Set<byte[]> set, boolean z10, Date date) {
            this.mBuilderDelegate.addPublicKeyPins(str, set, z10, date);
            return this;
        }

        public Builder addQuicHint(String str, int i10, int i11) {
            this.mBuilderDelegate.addQuicHint(str, i10, i11);
            return this;
        }

        public CronetEngine build() {
            return buildExperimental();
        }

        public ExperimentalCronetEngine buildExperimental() {
            if (getImplApiLevel(this.mBuilderDelegate) != -1) {
                getMaximumApiLevel();
            }
            maybeSetExperimentalOptions();
            return this.mBuilderDelegate.build();
        }

        public Builder enableBrotli(boolean z10) {
            this.mBuilderDelegate.enableBrotli(z10);
            return this;
        }

        public Builder enableHttp2(boolean z10) {
            this.mBuilderDelegate.enableHttp2(z10);
            return this;
        }

        public Builder enableHttpCache(int i10, long j10) {
            this.mBuilderDelegate.enableHttpCache(i10, j10);
            return this;
        }

        public Builder enableNetworkQualityEstimator(boolean z10) {
            this.mBuilderDelegate.enableNetworkQualityEstimator(z10);
            return this;
        }

        public Builder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean z10) {
            this.mBuilderDelegate.enablePublicKeyPinningBypassForLocalTrustAnchors(z10);
            return this;
        }

        public Builder enableQuic(boolean z10) {
            this.mBuilderDelegate.enableQuic(z10);
            return this;
        }

        public String getDefaultUserAgent() {
            return this.mBuilderDelegate.getDefaultUserAgent();
        }

        public Builder setConnectionMigrationOptions(final ConnectionMigrationOptions connectionMigrationOptions) {
            if (this.mBuilderDelegate.getSupportedConfigOptions().contains(1)) {
                this.mBuilderDelegate.setConnectionMigrationOptions(connectionMigrationOptions);
                return this;
            }
            this.mExperimentalOptionsPatches.add(new N1vNRFSd.MY3jR() { // from class: org.chromium.net.RFQ3AA8
                @Override // org.chromium.net.N1vNRFSd.MY3jR
                public final void eszJ2B0a(JSONObject jSONObject) throws JSONException {
                    N1vNRFSd.aXYSYCVY(jSONObject, connectionMigrationOptions);
                }
            });
            return this;
        }

        public Builder setDnsOptions(final DnsOptions dnsOptions) {
            if (this.mBuilderDelegate.getSupportedConfigOptions().contains(2)) {
                this.mBuilderDelegate.setDnsOptions(dnsOptions);
                return this;
            }
            this.mExperimentalOptionsPatches.add(new N1vNRFSd.MY3jR() { // from class: org.chromium.net.LNd998w
                @Override // org.chromium.net.N1vNRFSd.MY3jR
                public final void eszJ2B0a(JSONObject jSONObject) throws JSONException {
                    N1vNRFSd.zDWsfFRp(jSONObject, dnsOptions);
                }
            });
            return this;
        }

        public Builder setLibraryLoader(LibraryLoader libraryLoader) {
            this.mBuilderDelegate.setLibraryLoader(libraryLoader);
            return this;
        }

        public Builder setProxyOptions(ProxyOptions proxyOptions) {
            if (!this.mBuilderDelegate.getSupportedConfigOptions().contains(4)) {
                throw new UnsupportedOperationException("This Cronet implementation does not support ProxyOptions");
            }
            this.mBuilderDelegate.setProxyOptions(proxyOptions);
            return this;
        }

        public Builder setQuicOptions(final QuicOptions quicOptions) {
            if (this.mBuilderDelegate.getSupportedConfigOptions().contains(3)) {
                this.mBuilderDelegate.setQuicOptions(quicOptions);
                return this;
            }
            this.mExperimentalOptionsPatches.add(new N1vNRFSd.MY3jR() { // from class: org.chromium.net.AAnYcst
                @Override // org.chromium.net.N1vNRFSd.MY3jR
                public final void eszJ2B0a(JSONObject jSONObject) throws JSONException {
                    N1vNRFSd.ivfTYNl(jSONObject, quicOptions);
                }
            });
            return this;
        }

        public Builder setStoragePath(String str) {
            this.mBuilderDelegate.setStoragePath(str);
            return this;
        }

        @Deprecated
        public Builder setThreadPriority(int i10) {
            this.mBuilderDelegate.setThreadPriority(i10);
            return this;
        }

        public Builder setUserAgent(String str) {
            this.mBuilderDelegate.setUserAgent(str);
            return this;
        }

        public Builder(ICronetEngineBuilder iCronetEngineBuilder) {
            this.mExperimentalOptionsPatches = new ArrayList();
            this.mBuilderDelegate = iCronetEngineBuilder;
        }

        public Builder setConnectionMigrationOptions(ConnectionMigrationOptions.Builder builder) {
            return setConnectionMigrationOptions(builder.build());
        }

        public Builder setDnsOptions(DnsOptions.Builder builder) {
            return setDnsOptions(builder.build());
        }

        public Builder setQuicOptions(QuicOptions.Builder builder) {
            return setQuicOptions(builder.build());
        }

        @Deprecated
        public Builder enableSdch(boolean z10) {
            return this;
        }
    }

    public abstract URLStreamHandlerFactory createURLStreamHandlerFactory();

    public int getActiveRequestCount() {
        return -1;
    }

    public int getDownstreamThroughputKbps() {
        return -1;
    }

    public int getEffectiveConnectionType() {
        return 0;
    }

    @Deprecated
    public abstract byte[] getGlobalMetricsDeltas();

    public int getHttpRttMs() {
        return -1;
    }

    public int getTransportRttMs() {
        return -1;
    }

    public abstract String getVersionString();

    public BidirectionalStream.Builder newBidirectionalStreamBuilder(String str, BidirectionalStream.Callback callback, Executor executor) {
        throw new UnsupportedOperationException("Not implemented.");
    }

    public abstract UrlRequest.Builder newUrlRequestBuilder(String str, UrlRequest.Callback callback, Executor executor);

    public abstract URLConnection openConnection(URL url) throws IOException;

    public abstract void shutdown();

    public abstract void startNetLogToFile(String str, boolean z10);

    public abstract void stopNetLog();

    public void addRequestFinishedListener(RequestFinishedInfo.Listener listener) {
    }

    public void addRttListener(NetworkQualityRttListener networkQualityRttListener) {
    }

    public void addThroughputListener(NetworkQualityThroughputListener networkQualityThroughputListener) {
    }

    public void bindToNetwork(long j10) {
    }

    public void removeRequestFinishedListener(RequestFinishedInfo.Listener listener) {
    }

    public void removeRttListener(NetworkQualityRttListener networkQualityRttListener) {
    }

    public void removeThroughputListener(NetworkQualityThroughputListener networkQualityThroughputListener) {
    }

    public void configureNetworkQualityEstimatorForTesting(boolean z10, boolean z11, boolean z12) {
    }

    public void startNetLogToDisk(String str, boolean z10, int i10) {
    }
}
