package com.paytmbank.networkmodule;

import android.text.TextUtils;
import com.paytmbank.networkmodule.model.PBNetworkCacheMatrices;
import com.paytmbank.networkmodule.model.PBNetworkConnectionMatrices;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ItX6BnZf extends EventListener {
    public long bsO5Vo;
    public String c1pvtY;
    public boolean eImdmIyv;
    public PBNetworkConnectionMatrices eszJ2B0a;
    public long gA0EO;
    public int jAM6dcNA;
    public long mTWLV;
    public long n84TFkA9;
    public long q1ORKN;
    public long qLLw0g;
    public Runnable rJCQt16;
    public long rjljd6i;
    public int rtsRj;
    public String sMxPLer;
    public final String uTIfLNK0;
    public String uYRSwDm;
    public long yxejkub;
    public long zPJpxWz;
    public final Stack aXYSYCVY = new Stack();
    public final Stack eLbhX59K = new Stack();
    public final Stack zDWsfFRp = new Stack();
    public final Stack ivfTYNl = new Stack();
    public final Stack osx7Pl0E = new Stack();
    public final Stack dUI84 = new Stack();
    public final Stack oZ7qYn = new Stack();
    public String oyaOvpOs = "cache-miss";
    public boolean mK94T = false;
    public int eTQUrp = 0;
    public boolean nyeBEo = false;
    public Db8eU7XV wtGiK9b = Db8eU7XV.UNDEFINED;
    public String jdF33N = "-1";

    public ItX6BnZf(String str) {
        this.uTIfLNK0 = str;
    }

    public static void eLbhX59K(long j10, Stack stack) {
        if (stack.isEmpty()) {
            return;
        }
        ((AliKj1I) stack.lastElement()).aXYSYCVY = j10;
    }

    public static double eszJ2B0a(Stack stack) {
        double d10 = 0.0d;
        try {
            Iterator it2 = stack.iterator();
            while (it2.hasNext()) {
                AliKj1I aliKj1I = (AliKj1I) it2.next();
                long j10 = aliKj1I.aXYSYCVY;
                if (j10 != 0) {
                    long j11 = aliKj1I.eszJ2B0a;
                    if (j11 != 0) {
                        d10 += (j10 - j11) / 1000000.0d;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return d10;
    }

    public final PBNetworkConnectionMatrices aXYSYCVY() {
        if (this.eszJ2B0a == null) {
            PBNetworkConnectionMatrices pBNetworkConnectionMatrices = new PBNetworkConnectionMatrices();
            this.eszJ2B0a = pBNetworkConnectionMatrices;
            pBNetworkConnectionMatrices.setUrl(this.uTIfLNK0);
            this.eszJ2B0a.setMetricDomainLookupTime(eszJ2B0a(this.aXYSYCVY));
            this.eszJ2B0a.setMetricSecureConnectionTime(eszJ2B0a(this.zDWsfFRp));
            this.eszJ2B0a.setMetricRequestTime(eszJ2B0a(this.osx7Pl0E) + eszJ2B0a(this.ivfTYNl));
            this.eszJ2B0a.setMetricResponseTime(eszJ2B0a(this.oZ7qYn) + eszJ2B0a(this.dUI84));
            this.eszJ2B0a.setMetricConnectionTime(eszJ2B0a(this.eLbhX59K));
            this.eszJ2B0a.setIpa(this.uYRSwDm);
            double d10 = (this.zPJpxWz - this.rjljd6i) / 1000000.0d;
            if (d10 > 0.0d) {
                this.eszJ2B0a.setMetricTotalTime(d10);
            } else {
                PBNetworkConnectionMatrices pBNetworkConnectionMatrices2 = this.eszJ2B0a;
                pBNetworkConnectionMatrices2.setMetricTotalTime(this.eszJ2B0a.getMetricRequestTime() + this.eszJ2B0a.getMetricResponseTime() + this.eszJ2B0a.getMetricConnectionTime() + pBNetworkConnectionMatrices2.getMetricDomainLookupTime());
            }
            this.eszJ2B0a.setRequestWaitTime(this.mTWLV - this.yxejkub);
            this.eszJ2B0a.setThreadCount(this.jAM6dcNA);
            PBNetworkConnectionMatrices pBNetworkConnectionMatrices3 = this.eszJ2B0a;
            pBNetworkConnectionMatrices3.setTotalRoundTripTime(pBNetworkConnectionMatrices3.getRequestWaitTime() + this.q1ORKN);
            this.eszJ2B0a.setConnectionState(this.wtGiK9b.ordinal());
            this.eszJ2B0a.setVolleyApiPriority(this.rtsRj);
            this.eszJ2B0a.setCacheMatrices(new PBNetworkCacheMatrices(this.oyaOvpOs, this.bsO5Vo - this.n84TFkA9));
            this.eszJ2B0a.setTlsVersion(this.sMxPLer);
            this.eszJ2B0a.setCipherSuite(this.c1pvtY);
            this.eszJ2B0a.setConnectionTimerCount(this.eTQUrp);
            this.eszJ2B0a.setCustomDNSUsed(this.mK94T);
            this.eszJ2B0a.setDnsPrefetchStatus(this.jdF33N);
        }
        return this.eszJ2B0a;
    }

    @Override // okhttp3.EventListener
    public final void callEnd(Call call) {
        this.zPJpxWz = System.nanoTime();
        zDWsfFRp("callEnd");
    }

    @Override // okhttp3.EventListener
    public final void callFailed(Call call, IOException iOException) {
        this.zPJpxWz = System.nanoTime();
        zDWsfFRp("callFailed");
        KpPYc30.osx7Pl0E(this);
    }

    @Override // okhttp3.EventListener
    public final void callStart(Call call) {
        this.eImdmIyv = false;
        this.rjljd6i = System.nanoTime();
        this.jdF33N = TextUtils.isEmpty("") ? "-1" : "";
        zDWsfFRp("callStart");
    }

    @Override // okhttp3.EventListener
    public final void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        eLbhX59K(System.nanoTime(), this.eLbhX59K);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.qLLw0g;
        inetSocketAddress.getHostName();
        this.nyeBEo = true;
        KpPYc30 kpPYc30 = KpPYc30.eszJ2B0a;
        Intrinsics.checkNotNullParameter(this, "matrix");
        synchronized (KpPYc30.eszJ2B0a) {
            try {
                if (jCurrentTimeMillis < PBNetworkModule.getConnectionThreshold()) {
                    KpPYc30.osx7Pl0E(this);
                    Db8eU7XV db8eU7XV = Db8eU7XV.GOOD;
                    KpPYc30.eLbhX59K(db8eU7XV);
                    this.wtGiK9b = db8eU7XV;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // okhttp3.EventListener
    public final void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        this.zPJpxWz = System.nanoTime();
        iOException.getLocalizedMessage();
        iOException.toString();
        KpPYc30.osx7Pl0E(this);
    }

    @Override // okhttp3.EventListener
    public final void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        long jNanoTime = System.nanoTime();
        Stack stack = this.eLbhX59K;
        AliKj1I aliKj1I = new AliKj1I();
        aliKj1I.eszJ2B0a = jNanoTime;
        stack.add(aliKj1I);
        System.currentTimeMillis();
        String url = this.uTIfLNK0;
        KpPYc30 kpPYc30 = KpPYc30.eszJ2B0a;
        Intrinsics.checkNotNullParameter(this, "matrix");
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.rJCQt16 == null) {
            KpPYc30.zDWsfFRp(url, this);
        }
    }

    @Override // okhttp3.EventListener
    public final void connectionAcquired(Call call, Connection connection) {
        this.nyeBEo = true;
        KpPYc30.osx7Pl0E(this);
        zDWsfFRp("connectionAcquired");
    }

    @Override // okhttp3.EventListener
    public final void connectionReleased(Call call, Connection connection) {
        this.zPJpxWz = System.nanoTime();
        this.nyeBEo = false;
    }

    @Override // okhttp3.EventListener
    public final void dnsEnd(Call call, String str, List list) {
        eLbhX59K(System.nanoTime(), this.aXYSYCVY);
        if (list != null && !list.isEmpty()) {
            this.uYRSwDm = ((InetAddress) list.get(0)).getHostAddress();
            ((InetAddress) list.get(0)).getHostAddress();
        }
        System.currentTimeMillis();
    }

    @Override // okhttp3.EventListener
    public final void dnsStart(Call call, String str) {
        long jNanoTime = System.nanoTime();
        Stack stack = this.aXYSYCVY;
        AliKj1I aliKj1I = new AliKj1I();
        aliKj1I.eszJ2B0a = jNanoTime;
        stack.add(aliKj1I);
        this.qLLw0g = System.currentTimeMillis();
        KpPYc30.zDWsfFRp(str, this);
    }

    @Override // okhttp3.EventListener
    public final void requestBodyEnd(Call call, long j10) {
        this.eImdmIyv = true;
        eLbhX59K(System.nanoTime(), this.osx7Pl0E);
    }

    @Override // okhttp3.EventListener
    public final void requestBodyStart(Call call) {
        long jNanoTime = System.nanoTime();
        Stack stack = this.osx7Pl0E;
        AliKj1I aliKj1I = new AliKj1I();
        aliKj1I.eszJ2B0a = jNanoTime;
        stack.add(aliKj1I);
    }

    @Override // okhttp3.EventListener
    public final void requestHeadersEnd(Call call, Request request) {
        if (request.method().equals(PBCommonNetworkCall.MethodType.GET.name()) || request.method().equals(PBCommonNetworkCall.MethodType.HEAD.name()) || request.method().equals(PBCommonNetworkCall.MethodType.OPTIONS.name()) || request.method().equals(PBCommonNetworkCall.MethodType.TRACE.name())) {
            this.eImdmIyv = true;
        }
        eLbhX59K(System.nanoTime(), this.ivfTYNl);
    }

    @Override // okhttp3.EventListener
    public final void requestHeadersStart(Call call) {
        long jNanoTime = System.nanoTime();
        Stack stack = this.ivfTYNl;
        AliKj1I aliKj1I = new AliKj1I();
        aliKj1I.eszJ2B0a = jNanoTime;
        stack.add(aliKj1I);
    }

    @Override // okhttp3.EventListener
    public final void responseBodyEnd(Call call, long j10) {
        eLbhX59K(System.nanoTime(), this.oZ7qYn);
        this.zPJpxWz = System.nanoTime();
    }

    @Override // okhttp3.EventListener
    public final void responseBodyStart(Call call) {
        long jNanoTime = System.nanoTime();
        Stack stack = this.oZ7qYn;
        AliKj1I aliKj1I = new AliKj1I();
        aliKj1I.eszJ2B0a = jNanoTime;
        stack.add(aliKj1I);
    }

    @Override // okhttp3.EventListener
    public final void responseHeadersEnd(Call call, Response response) {
        eLbhX59K(System.nanoTime(), this.dUI84);
    }

    @Override // okhttp3.EventListener
    public final void responseHeadersStart(Call call) {
        long jNanoTime = System.nanoTime();
        Stack stack = this.dUI84;
        AliKj1I aliKj1I = new AliKj1I();
        aliKj1I.eszJ2B0a = jNanoTime;
        stack.add(aliKj1I);
    }

    @Override // okhttp3.EventListener
    public final void secureConnectEnd(Call call, Handshake handshake) {
        eLbhX59K(System.nanoTime(), this.zDWsfFRp);
    }

    @Override // okhttp3.EventListener
    public final void secureConnectStart(Call call) {
        long jNanoTime = System.nanoTime();
        Stack stack = this.zDWsfFRp;
        AliKj1I aliKj1I = new AliKj1I();
        aliKj1I.eszJ2B0a = jNanoTime;
        stack.add(aliKj1I);
    }

    public final void zDWsfFRp(String str) {
        long jNanoTime = System.nanoTime();
        if (str.equals("callStart")) {
            this.gA0EO = jNanoTime;
        }
        String.format("%.3f %s%n", Double.valueOf((jNanoTime - this.gA0EO) / 1000000.0d), str);
    }
}
