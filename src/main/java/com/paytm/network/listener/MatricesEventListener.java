package com.paytm.network.listener;

import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.NetworkState;
import com.paytm.network.dns.DNSPrefetch;
import com.paytm.network.model.CacheMatrices;
import com.paytm.network.model.ConnectionMatrices;
import com.paytm.network.utils.RedirectTrail;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.Objects;
import java.util.Stack;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MatricesEventListener extends EventListener {
    private static final String TAG = "NetworkState : MatricesEventListener :";
    private int apiPriority;
    private long cacheEndTime;
    private long cacheStartTime;
    private long callEndTime;
    private long callStartNanos;
    private long callStartTime;
    private String cipherSuite;
    private ConnectionMatrices connectionMatrices;
    public Runnable connectionMonitorTimer;
    private long connectionStartTime;
    private long dnsStartTime;
    private long executeRequestTime;
    private String ipa;
    private boolean isRequestSent;
    private long queueRequestTime;
    private long requestStartTime;
    private long roundTripTime;
    private int threadCount;
    private String tlsVersion;
    private String url;
    private Stack<StartEndTime> dnsArray = new Stack<>();
    private Stack<StartEndTime> connectArray = new Stack<>();
    private Stack<StartEndTime> tlsArray = new Stack<>();
    private Stack<StartEndTime> requestHeaderArray = new Stack<>();
    private Stack<StartEndTime> requestBodyArray = new Stack<>();
    private Stack<StartEndTime> responseHeaderArray = new Stack<>();
    private Stack<StartEndTime> responseBodyArray = new Stack<>();
    private long connectionEndTime = 0;
    private String cacheHit = "cache-miss";
    private boolean isCustomDNSUsed = false;
    private String customDnsResolver = null;
    private int customDnsAttemptIndex = -1;
    private long customDnsLatencyMs = 0;
    private int connectionMonitorTimerCount = 0;
    private boolean isConnected = false;
    private NetworkState networkState = NetworkState.UNDEFINED;
    private String dnsPrefetchStatus = "-1";
    private int legCount = 0;
    private final RedirectTrail redirectTrail = new RedirectTrail();

    /* JADX INFO: compiled from: Obfuscated */
    public class StartEndTime {
        long end;
        long start;

        public StartEndTime() {
        }
    }

    public MatricesEventListener(ConnectionMatrices connectionMatrices) {
        this.connectionMatrices = connectionMatrices;
    }

    private void addEndValue(long j10, Stack<StartEndTime> stack) {
        if (stack.isEmpty()) {
            return;
        }
        stack.lastElement().end = j10;
    }

    private void addStartValue(long j10, Stack<StartEndTime> stack) {
        StartEndTime startEndTime = new StartEndTime();
        startEndTime.start = j10;
        stack.add(startEndTime);
    }

    private static String describeFamily(InetSocketAddress inetSocketAddress) {
        if (inetSocketAddress == null) {
            return "?";
        }
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName() + " (unresolved)";
        }
        if (!(address instanceof Inet6Address)) {
            return "IPv4 " + address.getHostAddress();
        }
        return "IPv6 [" + address.getHostAddress() + "]";
    }

    private double getDelta(Stack<StartEndTime> stack) {
        double timeDiffUp = 0.0d;
        try {
            for (StartEndTime startEndTime : stack) {
                long j10 = startEndTime.end;
                if (j10 != 0) {
                    long j11 = startEndTime.start;
                    if (j11 != 0) {
                        timeDiffUp += getTimeDiffUp(j10, j11);
                    } else {
                        continue;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return timeDiffUp;
    }

    private double getTimeDiffUp(long j10, long j11) {
        return (j10 - j11) / 1000000.0d;
    }

    private void logDnsResolutionForIpv6(String str, List<InetAddress> list, long j10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            InetAddress inetAddress = list.get(i10);
            boolean z10 = inetAddress instanceof Inet6Address;
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(inetAddress.getHostAddress());
        }
    }

    private void printMatrices(String str) {
        long jNanoTime = System.nanoTime();
        if (str.equals("callStart")) {
            this.callStartNanos = jNanoTime;
        }
        String.format("%.3f %s%n", Double.valueOf((jNanoTime - this.callStartNanos) / 1000000.0d), str);
    }

    @Override // okhttp3.EventListener
    public void callEnd(Call call) {
        this.callEndTime = System.nanoTime();
        printMatrices("callEnd");
    }

    @Override // okhttp3.EventListener
    public void callFailed(Call call, IOException iOException) {
        this.callEndTime = System.nanoTime();
        printMatrices("callFailed");
    }

    @Override // okhttp3.EventListener
    public void callStart(Call call) {
        setRequestSent(false);
        this.callStartTime = System.nanoTime();
        this.legCount = 0;
        DNSPrefetch dNSPrefetch = DNSPrefetch.INSTANCE;
        this.dnsPrefetchStatus = TextUtils.isEmpty(dNSPrefetch.getDnsPrefetchStatus()) ? "-1" : dNSPrefetch.getDnsPrefetchStatus();
        printMatrices("callStart");
        Objects.toString(call != null ? call.request().url() : "?");
    }

    @Override // okhttp3.EventListener
    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        addEndValue(System.nanoTime(), this.connectArray);
        this.connectionEndTime = System.currentTimeMillis();
        inetSocketAddress.getHostName();
        describeFamily(inetSocketAddress);
        Objects.toString(protocol);
        this.isConnected = true;
    }

    @Override // okhttp3.EventListener
    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        this.callEndTime = System.nanoTime();
        iOException.getLocalizedMessage();
        iOException.toString();
        describeFamily(inetSocketAddress);
        iOException.getLocalizedMessage();
    }

    @Override // okhttp3.EventListener
    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        addStartValue(System.nanoTime(), this.connectArray);
        this.connectionStartTime = System.currentTimeMillis();
        describeFamily(inetSocketAddress);
        inetSocketAddress.getPort();
        if (proxy == null || proxy.type() == Proxy.Type.DIRECT) {
            return;
        }
        new StringBuilder(" via proxy=").append(proxy);
    }

    @Override // okhttp3.EventListener
    public void connectionAcquired(Call call, Connection connection) {
        this.isConnected = true;
        printMatrices("connectionAcquired");
    }

    @Override // okhttp3.EventListener
    public void connectionReleased(Call call, Connection connection) {
        this.callEndTime = System.nanoTime();
        this.isConnected = false;
    }

    @Override // okhttp3.EventListener
    public void dnsEnd(Call call, String str, List<InetAddress> list) {
        addEndValue(System.nanoTime(), this.dnsArray);
        if (list != null && !list.isEmpty()) {
            this.ipa = list.get(0).getHostAddress();
            list.get(0).getHostAddress();
        }
        logDnsResolutionForIpv6(str, list, System.currentTimeMillis() - this.dnsStartTime);
    }

    @Override // okhttp3.EventListener
    public void dnsStart(Call call, String str) {
        addStartValue(System.nanoTime(), this.dnsArray);
        this.dnsStartTime = System.currentTimeMillis();
    }

    public long getCacheEndTime() {
        return this.cacheEndTime;
    }

    public String getCacheHit() {
        return this.cacheHit;
    }

    public long getCacheStartTime() {
        return this.cacheStartTime;
    }

    public int getCustomDnsAttemptIndex() {
        return this.customDnsAttemptIndex;
    }

    public long getCustomDnsLatencyMs() {
        return this.customDnsLatencyMs;
    }

    public String getCustomDnsResolver() {
        return this.customDnsResolver;
    }

    public ConnectionMatrices getMatricesObject() {
        if (this.connectionMatrices == null) {
            ConnectionMatrices connectionMatrices = new ConnectionMatrices();
            this.connectionMatrices = connectionMatrices;
            connectionMatrices.setUrl(this.url);
            this.connectionMatrices.setMetricDomainLookupTime(getDelta(this.dnsArray));
            this.connectionMatrices.setMetricSecureConnectionTime(getDelta(this.tlsArray));
            this.connectionMatrices.setMetricRequestTime(getDelta(this.requestHeaderArray) + getDelta(this.requestBodyArray));
            this.connectionMatrices.setMetricResponseTime(getDelta(this.responseHeaderArray) + getDelta(this.responseBodyArray));
            this.connectionMatrices.setMetricConnectionTime(getDelta(this.connectArray));
            this.connectionMatrices.setIpa(this.ipa);
            double timeDiffUp = getTimeDiffUp(this.callEndTime, this.callStartTime);
            if (timeDiffUp > 0.0d) {
                this.connectionMatrices.setMetricTotalTime(timeDiffUp);
            } else {
                ConnectionMatrices connectionMatrices2 = this.connectionMatrices;
                connectionMatrices2.setMetricTotalTime(this.connectionMatrices.getMetricRequestTime() + this.connectionMatrices.getMetricResponseTime() + this.connectionMatrices.getMetricConnectionTime() + connectionMatrices2.getMetricDomainLookupTime());
            }
            this.connectionMatrices.setRequestWaitTime(this.executeRequestTime - this.queueRequestTime);
            this.connectionMatrices.setThreadCount(this.threadCount);
            ConnectionMatrices connectionMatrices3 = this.connectionMatrices;
            connectionMatrices3.setTotalRoundTripTime(connectionMatrices3.getRequestWaitTime() + this.roundTripTime);
            this.connectionMatrices.setConnectionState(this.networkState.ordinal());
            this.connectionMatrices.setVolleyApiPriority(this.apiPriority);
            this.connectionMatrices.setCacheMatrices(new CacheMatrices(this.cacheHit, this.cacheEndTime - this.cacheStartTime));
            this.connectionMatrices.setTlsVersion(this.tlsVersion);
            this.connectionMatrices.setCipherSuite(this.cipherSuite);
            this.connectionMatrices.setConnectionTimerCount(this.connectionMonitorTimerCount);
            this.connectionMatrices.setCustomDNSUsed(isCustomDNSUsed());
            this.connectionMatrices.setCustomDnsResolver(this.customDnsResolver);
            this.connectionMatrices.setCustomDnsAttemptIndex(this.customDnsAttemptIndex);
            this.connectionMatrices.setCustomDnsLatencyMs(this.customDnsLatencyMs);
            this.connectionMatrices.setDnsPrefetchStatus(this.dnsPrefetchStatus);
            this.connectionMatrices.setRedirectTrail(this.redirectTrail);
        }
        return this.connectionMatrices;
    }

    public NetworkState getNetworkState() {
        return this.networkState;
    }

    public RedirectTrail getRedirectTrail() {
        return this.redirectTrail;
    }

    public void incConnectionMonitorCount() {
        this.connectionMonitorTimerCount++;
    }

    public boolean isConnected() {
        return this.isConnected;
    }

    public boolean isCustomDNSUsed() {
        return this.isCustomDNSUsed;
    }

    public boolean isRequestSent() {
        return this.isRequestSent;
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(Call call, long j10) {
        setRequestSent(true);
        addEndValue(System.nanoTime(), this.requestBodyArray);
    }

    @Override // okhttp3.EventListener
    public void requestBodyStart(Call call) {
        addStartValue(System.nanoTime(), this.requestBodyArray);
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(Call call, Request request) {
        if (request.method().equals(CJRCommonNetworkCall.MethodType.GET.name()) || request.method().equals(CJRCommonNetworkCall.MethodType.HEAD.name()) || request.method().equals(CJRCommonNetworkCall.MethodType.OPTIONS.name()) || request.method().equals(CJRCommonNetworkCall.MethodType.TRACE.name())) {
            setRequestSent(true);
        }
        addEndValue(System.nanoTime(), this.requestHeaderArray);
    }

    @Override // okhttp3.EventListener
    public void requestHeadersStart(Call call) {
        addStartValue(System.nanoTime(), this.requestHeaderArray);
        int i10 = this.legCount + 1;
        this.legCount = i10;
        if (i10 > 1) {
            Objects.toString(call.request().url());
        }
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(Call call, long j10) {
        addEndValue(System.nanoTime(), this.responseBodyArray);
        this.callEndTime = System.nanoTime();
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(Call call) {
        addStartValue(System.nanoTime(), this.responseBodyArray);
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(Call call, Response response) {
        int iCode;
        addEndValue(System.nanoTime(), this.responseHeaderArray);
        if (response == null || (iCode = response.code()) < 300 || iCode >= 400) {
            return;
        }
        String strHeader = response.header("Location");
        Objects.toString(response.request().url());
        this.redirectTrail.record(iCode, response.request().url().getUrl());
        if (strHeader != null) {
            this.redirectTrail.setLastTarget(strHeader);
        }
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(Call call) {
        addStartValue(System.nanoTime(), this.responseHeaderArray);
    }

    @Override // okhttp3.EventListener
    public void secureConnectEnd(Call call, Handshake handshake) {
        addEndValue(System.nanoTime(), this.tlsArray);
    }

    @Override // okhttp3.EventListener
    public void secureConnectStart(Call call) {
        addStartValue(System.nanoTime(), this.tlsArray);
    }

    public void setApiPriority(int i10) {
        this.apiPriority = i10;
    }

    public void setCacheEndTime(long j10) {
        this.cacheEndTime = j10;
    }

    public void setCacheHit(String str) {
        this.cacheHit = str;
    }

    public void setCacheStartTime(long j10) {
        this.cacheStartTime = j10;
    }

    public void setCipherSuite(String str) {
        this.cipherSuite = str;
    }

    public void setCustomDNSUsed(boolean z10) {
        this.isCustomDNSUsed = z10;
    }

    public void setCustomDnsAttemptIndex(int i10) {
        this.customDnsAttemptIndex = i10;
    }

    public void setCustomDnsLatencyMs(long j10) {
        this.customDnsLatencyMs = j10;
    }

    public void setCustomDnsResolver(String str) {
        this.customDnsResolver = str;
    }

    public void setExecuteRequestTime(long j10) {
        this.executeRequestTime = j10;
    }

    public void setNetworkState(NetworkState networkState) {
        this.networkState = networkState;
    }

    public void setQueueRequestTime(long j10) {
        this.queueRequestTime = j10;
    }

    public void setRequestSent(boolean z10) {
        this.isRequestSent = z10;
    }

    public void setRoundTripTime(long j10) {
        this.roundTripTime = j10;
    }

    public void setThreadCount(int i10) {
        this.threadCount = i10;
    }

    public void setTlsVersion(String str) {
        this.tlsVersion = str;
    }

    public MatricesEventListener(String str) {
        this.url = str;
    }
}
