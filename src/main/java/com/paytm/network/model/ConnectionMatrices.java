package com.paytm.network.model;

import com.paytm.network.utils.RedirectTrail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ConnectionMatrices {
    int beTm;
    CacheMatrices cacheMatrices;
    int cdTm;
    String cipherSuite;
    int connectionState;
    int connectionTimerCount;
    private boolean customDNSUsed;
    String grn;
    String ipa;
    double metricConnectionTime;
    double metricDomainLookupTime;
    double metricRequestTime;
    double metricResponseTime;
    double metricSecureConnectionTime;
    double metricTotalTime;
    long requestWaitTime;
    int threadCount;
    String tlsVersion;
    long totalRoundTripTime;
    String url;
    int volleyApiPriority;
    int serverResponseTime = -1;
    double elapsedTimeFromAppStart = -1.0d;
    private String customDnsResolver = null;
    private int customDnsAttemptIndex = -1;
    private long customDnsLatencyMs = 0;
    private RedirectTrail redirectTrail = null;
    boolean noNetworkCacheServed = false;
    String dnsPrefetchStatus = "-1";
    boolean isXAkaDataReceived = false;

    public int getBeTm() {
        return this.beTm;
    }

    public CacheMatrices getCacheMatrices() {
        return this.cacheMatrices;
    }

    public int getCdTm() {
        return this.cdTm;
    }

    public String getCipherSuite() {
        return this.cipherSuite;
    }

    public int getConnectionState() {
        return this.connectionState;
    }

    public int getConnectionTimerCount() {
        return this.connectionTimerCount;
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

    public String getDnsPrefetchStatus() {
        return this.dnsPrefetchStatus;
    }

    public double getElapsedTimeFromAppStart() {
        return this.elapsedTimeFromAppStart;
    }

    public String getGrn() {
        return this.grn;
    }

    public String getIpa() {
        return this.ipa;
    }

    public double getMetricConnectionTime() {
        return this.metricConnectionTime;
    }

    public double getMetricDomainLookupTime() {
        return this.metricDomainLookupTime;
    }

    public double getMetricRequestTime() {
        return this.metricRequestTime;
    }

    public double getMetricResponseTime() {
        return this.metricResponseTime;
    }

    public double getMetricSecureConnectionTime() {
        return this.metricSecureConnectionTime;
    }

    public double getMetricTotalTime() {
        return this.metricTotalTime;
    }

    public RedirectTrail getRedirectTrail() {
        return this.redirectTrail;
    }

    public long getRequestWaitTime() {
        return this.requestWaitTime;
    }

    public int getServerResponseTime() {
        return this.serverResponseTime;
    }

    public int getThreadCount() {
        return this.threadCount;
    }

    public String getTlsVersion() {
        return this.tlsVersion;
    }

    public long getTotalRoundTripTime() {
        return this.totalRoundTripTime;
    }

    public String getUrl() {
        return this.url;
    }

    public int getVolleyApiPriority() {
        return this.volleyApiPriority;
    }

    public boolean isCustomDNSUsed() {
        return this.customDNSUsed;
    }

    public boolean isNoNetworkCacheServed() {
        return this.noNetworkCacheServed;
    }

    public boolean isXAkaDataReceived() {
        return this.isXAkaDataReceived;
    }

    public void setBeTm(int i10) {
        this.beTm = i10;
    }

    public void setCacheMatrices(CacheMatrices cacheMatrices) {
        this.cacheMatrices = cacheMatrices;
    }

    public void setCdTm(int i10) {
        this.cdTm = i10;
    }

    public void setCipherSuite(String str) {
        this.cipherSuite = str;
    }

    public void setConnectionState(int i10) {
        this.connectionState = i10;
    }

    public void setConnectionTimerCount(int i10) {
        this.connectionTimerCount = i10;
    }

    public void setCustomDNSUsed(boolean z10) {
        this.customDNSUsed = z10;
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

    public void setDnsPrefetchStatus(String str) {
        this.dnsPrefetchStatus = str;
    }

    public void setElapsedTimeFromAppStart(double d10) {
        this.elapsedTimeFromAppStart = d10;
    }

    public void setGrn(String str) {
        this.grn = str;
    }

    public void setIpa(String str) {
        this.ipa = str;
    }

    public void setMetricConnectionTime(double d10) {
        this.metricConnectionTime = d10;
    }

    public void setMetricDomainLookupTime(double d10) {
        this.metricDomainLookupTime = d10;
    }

    public void setMetricRequestTime(double d10) {
        this.metricRequestTime = d10;
    }

    public void setMetricResponseTime(double d10) {
        this.metricResponseTime = d10;
    }

    public void setMetricSecureConnectionTime(double d10) {
        this.metricSecureConnectionTime = d10;
    }

    public void setMetricTotalTime(double d10) {
        this.metricTotalTime = d10;
    }

    public void setNoNetworkCacheServed(boolean z10) {
        this.noNetworkCacheServed = z10;
    }

    public void setRedirectTrail(RedirectTrail redirectTrail) {
        this.redirectTrail = redirectTrail;
    }

    public void setRequestWaitTime(long j10) {
        this.requestWaitTime = j10;
    }

    public void setServerResponseTime(int i10) {
        this.serverResponseTime = i10;
    }

    public void setThreadCount(int i10) {
        this.threadCount = i10;
    }

    public void setTlsVersion(String str) {
        this.tlsVersion = str;
    }

    public void setTotalRoundTripTime(long j10) {
        this.totalRoundTripTime = j10;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVolleyApiPriority(int i10) {
        this.volleyApiPriority = i10;
    }

    public void setXAkaDataReceived(boolean z10) {
        this.isXAkaDataReceived = z10;
    }
}
