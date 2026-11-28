package com.paytm.network.cronet;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0018\u0010\t\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\b\"\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0005R\u0012\u0010\u000f\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0005\"\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/paytm/network/cronet/CustomDnsRetryController;", "", "customDnsHost", "", "getCustomDnsHost", "()Ljava/lang/String;", "isCustomDnsEligible", "", "()Z", "customDnsRetryDone", "getCustomDnsRetryDone", "setCustomDnsRetryDone", "(Z)V", "activeCustomDnsResolver", "getActiveCustomDnsResolver", "activeCustomDnsWasSticky", "getActiveCustomDnsWasSticky", "demotedStickyResolver", "getDemotedStickyResolver", "setDemotedStickyResolver", "(Ljava/lang/String;)V", "markCustomDnsRetry", "", p497q7.SFMiYa.KEY_SEATS_INFO, "Lcom/paytm/network/cronet/CustomDnsRetryInfo;", "retryThroughCustomDns", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CustomDnsRetryController {
    String getActiveCustomDnsResolver();

    boolean getActiveCustomDnsWasSticky();

    String getCustomDnsHost();

    boolean getCustomDnsRetryDone();

    String getDemotedStickyResolver();

    boolean isCustomDnsEligible();

    void markCustomDnsRetry(CustomDnsRetryInfo info);

    void retryThroughCustomDns(CustomDnsRetryInfo info);

    void setCustomDnsRetryDone(boolean z10);

    void setDemotedStickyResolver(String str);
}
