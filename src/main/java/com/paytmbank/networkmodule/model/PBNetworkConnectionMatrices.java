package com.paytmbank.networkmodule.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PBNetworkConnectionMatrices implements Parcelable {
    public static final Parcelable.Creator<PBNetworkConnectionMatrices> CREATOR = new AAnYcst();
    PBNetworkCacheMatrices cacheMatrices;
    String cipherSuite;
    int connectionState;
    int connectionTimerCount;
    private boolean customDNSUsed;
    String dnsPrefetchStatus;
    double elapsedTimeFromAppStart;
    String grn;
    String ipa;
    double metricConnectionTime;
    double metricDomainLookupTime;
    double metricRequestTime;
    double metricResponseTime;
    double metricSecureConnectionTime;
    double metricTotalTime;
    boolean noNetworkCacheServed;
    long requestWaitTime;
    int serverResponseTime;
    int threadCount;
    String tlsVersion;
    long totalRoundTripTime;
    String url;
    int volleyApiPriority;

    public PBNetworkConnectionMatrices(Parcel parcel) {
        this.serverResponseTime = -1;
        this.elapsedTimeFromAppStart = -1.0d;
        this.noNetworkCacheServed = false;
        this.dnsPrefetchStatus = "-1";
        this.metricConnectionTime = parcel.readDouble();
        this.metricDomainLookupTime = parcel.readDouble();
        this.metricRequestTime = parcel.readDouble();
        this.metricResponseTime = parcel.readDouble();
        this.metricSecureConnectionTime = parcel.readDouble();
        this.metricTotalTime = parcel.readDouble();
        this.threadCount = parcel.readInt();
        this.connectionState = parcel.readInt();
        this.volleyApiPriority = parcel.readInt();
        this.cacheMatrices = (PBNetworkCacheMatrices) parcel.readParcelable(PBNetworkCacheMatrices.class.getClassLoader());
        this.url = parcel.readString();
        this.tlsVersion = parcel.readString();
        this.cipherSuite = parcel.readString();
        this.connectionTimerCount = parcel.readInt();
        this.serverResponseTime = parcel.readInt();
        this.elapsedTimeFromAppStart = parcel.readDouble();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PBNetworkCacheMatrices getCacheMatrices() {
        return this.cacheMatrices;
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

    public void setCacheMatrices(PBNetworkCacheMatrices pBNetworkCacheMatrices) {
        this.cacheMatrices = pBNetworkCacheMatrices;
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeDouble(this.metricConnectionTime);
        parcel.writeDouble(this.metricDomainLookupTime);
        parcel.writeDouble(this.metricRequestTime);
        parcel.writeDouble(this.metricResponseTime);
        parcel.writeDouble(this.metricSecureConnectionTime);
        parcel.writeDouble(this.metricTotalTime);
        parcel.writeInt(this.threadCount);
        parcel.writeInt(this.connectionState);
        parcel.writeInt(this.volleyApiPriority);
        parcel.writeParcelable(this.cacheMatrices, i10);
        parcel.writeString(this.url);
        parcel.writeString(this.tlsVersion);
        parcel.writeString(this.cipherSuite);
        parcel.writeInt(this.connectionTimerCount);
        parcel.writeInt(this.serverResponseTime);
        parcel.writeDouble(this.elapsedTimeFromAppStart);
    }

    public PBNetworkConnectionMatrices() {
        this.serverResponseTime = -1;
        this.elapsedTimeFromAppStart = -1.0d;
        this.noNetworkCacheServed = false;
        this.dnsPrefetchStatus = "-1";
    }
}
