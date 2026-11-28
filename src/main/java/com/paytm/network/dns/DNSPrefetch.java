package com.paytm.network.dns;

import com.google.gson.Gson;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\u001bJ\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0007J\u001a\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R2\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0018\u00010\u00128\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006 "}, d2 = {"Lcom/paytm/network/dns/DNSPrefetch;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "dnsPrefetchStatus", "getDnsPrefetchStatus", "()Ljava/lang/String;", "setDnsPrefetchStatus", "(Ljava/lang/String;)V", "domainsList", "", "getDomainsList", "()Ljava/util/List;", "setDomainsList", "(Ljava/util/List;)V", "dnsLookupForTests", "Lkotlin/Function1;", "", "Ljava/net/InetAddress;", "getDnsLookupForTests$networkmodule_release", "()Lkotlin/jvm/functions/Function1;", "setDnsLookupForTests$networkmodule_release", "(Lkotlin/jvm/functions/Function1;)V", "resolveHost", CJRConstants.KEY_DOMAIN, "(Ljava/lang/String;)[Ljava/net/InetAddress;", "preFetchDNSDomains", "", "domains", "convertDomainsToList", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DNSPrefetch {
    public static final String TAG = "DNSPrefetch";
    private static Function1<? super String, InetAddress[]> dnsLookupForTests;
    public static List<String> domainsList;
    public static final DNSPrefetch INSTANCE = new DNSPrefetch();
    private static String dnsPrefetchStatus = "";

    private DNSPrefetch() {
    }

    private final List<String> convertDomainsToList(String domains) {
        if (domains != null) {
            try {
                if (!StringsKt.isBlank(domains)) {
                    String[] strArr = (String[]) new Gson().fromJson(domains, String[].class);
                    List<String> listAsList = Arrays.asList(Arrays.copyOf(strArr, strArr.length));
                    Intrinsics.checkNotNull(listAsList);
                    return listAsList;
                }
            } catch (Exception unused) {
                return new ArrayList(0);
            }
        }
        return new ArrayList(0);
    }

    private final InetAddress[] resolveHost(String domain) throws UnknownHostException {
        Function1<? super String, InetAddress[]> function1 = dnsLookupForTests;
        if (function1 != null) {
            if (domain == null) {
                domain = "";
            }
            return function1.invoke(domain);
        }
        InetAddress[] allByName = InetAddress.getAllByName(domain);
        Intrinsics.checkNotNullExpressionValue(allByName, "getAllByName(...)");
        return allByName;
    }

    public final Function1<String, InetAddress[]> getDnsLookupForTests$networkmodule_release() {
        return dnsLookupForTests;
    }

    public final String getDnsPrefetchStatus() {
        return dnsPrefetchStatus;
    }

    public final List<String> getDomainsList() {
        List<String> list = domainsList;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("domainsList");
        return null;
    }

    public final void preFetchDNSDomains(String domains) {
        DNSPrefetch dNSPrefetch = INSTANCE;
        dNSPrefetch.setDomainsList(dNSPrefetch.convertDomainsToList(domains));
        Objects.toString(dNSPrefetch.getDomainsList());
        if (domainsList == null || dNSPrefetch.getDomainsList().isEmpty()) {
            return;
        }
        Iterator<String> it2 = dNSPrefetch.getDomainsList().iterator();
        while (it2.hasNext()) {
            try {
                INSTANCE.resolveHost(it2.next());
                dnsPrefetchStatus = dnsPrefetchStatus + "1";
            } catch (UnknownHostException e10) {
                dnsPrefetchStatus = dnsPrefetchStatus + "0";
                e10.getMessage();
            }
        }
    }

    public final void setDnsLookupForTests$networkmodule_release(Function1<? super String, InetAddress[]> function1) {
        dnsLookupForTests = function1;
    }

    public final void setDnsPrefetchStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        dnsPrefetchStatus = str;
    }

    public final void setDomainsList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        domainsList = list;
    }
}
