package org.slf4j.event;

import java.util.Queue;
import ku.XbU7b;
import org.slf4j.helpers.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends org.slf4j.helpers.LNd998w {
    static final boolean RECORD_ALL_EVENTS = true;
    private static final long serialVersionUID = -176083308134819629L;
    Queue<N1vNRFSd> eventQueue;
    VVpVRy logger;
    String name;

    public AAnYcst(VVpVRy vVpVRy, Queue<N1vNRFSd> queue) {
        this.logger = vVpVRy;
        this.name = vVpVRy.getName();
        this.eventQueue = queue;
    }

    @Override // org.slf4j.helpers.LNd998w, org.slf4j.helpers.MY3jR, ku.RFQ3AA8
    public /* bridge */ /* synthetic */ lu.AAnYcst atDebug() {
        return super.atDebug();
    }

    @Override // org.slf4j.helpers.LNd998w, org.slf4j.helpers.MY3jR, ku.RFQ3AA8
    public /* bridge */ /* synthetic */ lu.AAnYcst atError() {
        return super.atError();
    }

    @Override // org.slf4j.helpers.LNd998w, org.slf4j.helpers.MY3jR, ku.RFQ3AA8
    public /* bridge */ /* synthetic */ lu.AAnYcst atInfo() {
        return super.atInfo();
    }

    @Override // org.slf4j.helpers.LNd998w, org.slf4j.helpers.MY3jR, ku.RFQ3AA8
    public /* bridge */ /* synthetic */ lu.AAnYcst atLevel(RFQ3AA8 rfq3aa8) {
        return super.atLevel(rfq3aa8);
    }

    @Override // org.slf4j.helpers.LNd998w, org.slf4j.helpers.MY3jR, ku.RFQ3AA8
    public /* bridge */ /* synthetic */ lu.AAnYcst atTrace() {
        return super.atTrace();
    }

    @Override // org.slf4j.helpers.LNd998w, org.slf4j.helpers.MY3jR, ku.RFQ3AA8
    public /* bridge */ /* synthetic */ lu.AAnYcst atWarn() {
        return super.atWarn();
    }

    @Override // org.slf4j.helpers.MY3jR
    public String getFullyQualifiedCallerName() {
        return null;
    }

    @Override // org.slf4j.helpers.MY3jR, ku.RFQ3AA8
    public String getName() {
        return this.name;
    }

    @Override // org.slf4j.helpers.MY3jR
    public void handleNormalizedLoggingCall(RFQ3AA8 rfq3aa8, XbU7b xbU7b, String str, Object[] objArr, Throwable th2) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.qLLw0g(System.currentTimeMillis());
        n1vNRFSd.ivfTYNl(rfq3aa8);
        n1vNRFSd.osx7Pl0E(this.logger);
        n1vNRFSd.dUI84(this.name);
        if (xbU7b != null) {
            n1vNRFSd.eszJ2B0a(xbU7b);
        }
        n1vNRFSd.oZ7qYn(str);
        n1vNRFSd.rjljd6i(Thread.currentThread().getName());
        n1vNRFSd.zDWsfFRp(objArr);
        n1vNRFSd.zPJpxWz(th2);
        this.eventQueue.add(n1vNRFSd);
    }

    @Override // org.slf4j.helpers.LNd998w, org.slf4j.helpers.MY3jR, ku.RFQ3AA8
    public boolean isDebugEnabled() {
        return true;
    }

    @Override // org.slf4j.helpers.LNd998w, org.slf4j.helpers.MY3jR, ku.RFQ3AA8
    public /* bridge */ /* synthetic */ boolean isEnabledForLevel(RFQ3AA8 rfq3aa8) {
        return super.isEnabledForLevel(rfq3aa8);
    }

    @Override // org.slf4j.helpers.LNd998w, org.slf4j.helpers.MY3jR, ku.RFQ3AA8
    public boolean isErrorEnabled() {
        return true;
    }

    @Override // org.slf4j.helpers.LNd998w, org.slf4j.helpers.MY3jR, ku.RFQ3AA8
    public boolean isInfoEnabled() {
        return true;
    }

    @Override // org.slf4j.helpers.LNd998w, org.slf4j.helpers.MY3jR, ku.RFQ3AA8
    public boolean isTraceEnabled() {
        return true;
    }

    @Override // org.slf4j.helpers.LNd998w, org.slf4j.helpers.MY3jR, ku.RFQ3AA8
    public boolean isWarnEnabled() {
        return true;
    }

    @Override // org.slf4j.helpers.LNd998w, org.slf4j.helpers.MY3jR, ku.RFQ3AA8
    public /* bridge */ /* synthetic */ lu.AAnYcst makeLoggingEventBuilder(RFQ3AA8 rfq3aa8) {
        return super.makeLoggingEventBuilder(rfq3aa8);
    }
}
