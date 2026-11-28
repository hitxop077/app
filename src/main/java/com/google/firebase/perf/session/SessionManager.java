package com.google.firebase.perf.session;

import Z.AAnYcst;
import Z.MY3jR;
import android.content.Context;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import p307k0.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class SessionManager extends AAnYcst {
    private static final SessionManager instance = new SessionManager();
    private final MY3jR appStateMonitor;
    private final Set<WeakReference<p215h0.MY3jR>> clients;
    private final GaugeManager gaugeManager;
    private PerfSession perfSession;
    private Future syncInitFuture;

    private SessionManager() {
        this(GaugeManager.getInstance(), PerfSession.eLbhX59K(UUID.randomUUID().toString()), MY3jR.ivfTYNl());
    }

    public static /* synthetic */ void aXYSYCVY(SessionManager sessionManager, Context context, PerfSession perfSession) {
        sessionManager.gaugeManager.initializeGaugeMetadataManager(context);
        if (perfSession.ivfTYNl()) {
            sessionManager.gaugeManager.logGaugeMetadata(perfSession.oZ7qYn(), LNd998w.FOREGROUND);
        }
    }

    public static SessionManager getInstance() {
        return instance;
    }

    private void logGaugeMetadataIfCollectionEnabled(LNd998w lNd998w) {
        if (this.perfSession.ivfTYNl()) {
            this.gaugeManager.logGaugeMetadata(this.perfSession.oZ7qYn(), lNd998w);
        }
    }

    private void startOrStopCollectingGauges(LNd998w lNd998w) {
        if (this.perfSession.ivfTYNl()) {
            this.gaugeManager.startCollectingGauges(this.perfSession, lNd998w);
        } else {
            this.gaugeManager.stopCollectingGauges();
        }
    }

    public Future getSyncInitFuture() {
        return this.syncInitFuture;
    }

    public void initializeGaugeCollection() {
        LNd998w lNd998w = LNd998w.FOREGROUND;
        logGaugeMetadataIfCollectionEnabled(lNd998w);
        startOrStopCollectingGauges(lNd998w);
    }

    @Override // Z.AAnYcst, Z.MY3jR.AAnYcst
    public void onUpdateAppState(LNd998w lNd998w) {
        super.onUpdateAppState(lNd998w);
        if (this.appStateMonitor.rjljd6i()) {
            return;
        }
        if (lNd998w == LNd998w.FOREGROUND) {
            updatePerfSession(PerfSession.eLbhX59K(UUID.randomUUID().toString()));
        } else if (this.perfSession.osx7Pl0E()) {
            updatePerfSession(PerfSession.eLbhX59K(UUID.randomUUID().toString()));
        } else {
            startOrStopCollectingGauges(lNd998w);
        }
    }

    public final PerfSession perfSession() {
        return this.perfSession;
    }

    public void registerForSessionUpdates(WeakReference<p215h0.MY3jR> weakReference) {
        synchronized (this.clients) {
            this.clients.add(weakReference);
        }
    }

    public void setApplicationContext(final Context context) {
        final PerfSession perfSession = this.perfSession;
        this.syncInitFuture = Executors.newSingleThreadExecutor().submit(new Runnable() { // from class: h0.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                SessionManager.aXYSYCVY(this.njNibPNp, context, perfSession);
            }
        });
    }

    public void setPerfSession(PerfSession perfSession) {
        this.perfSession = perfSession;
    }

    public void stopGaugeCollectionIfSessionRunningTooLong() {
        if (this.perfSession.osx7Pl0E()) {
            this.gaugeManager.stopCollectingGauges();
        }
    }

    public void unregisterForSessionUpdates(WeakReference<p215h0.MY3jR> weakReference) {
        synchronized (this.clients) {
            this.clients.remove(weakReference);
        }
    }

    public void updatePerfSession(PerfSession perfSession) {
        if (perfSession.oZ7qYn() == this.perfSession.oZ7qYn()) {
            return;
        }
        this.perfSession = perfSession;
        synchronized (this.clients) {
            try {
                Iterator<WeakReference<p215h0.MY3jR>> it2 = this.clients.iterator();
                while (it2.hasNext()) {
                    p215h0.MY3jR mY3jR = it2.next().get();
                    if (mY3jR != null) {
                        mY3jR.eszJ2B0a(perfSession);
                    } else {
                        it2.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        logGaugeMetadataIfCollectionEnabled(this.appStateMonitor.zDWsfFRp());
        startOrStopCollectingGauges(this.appStateMonitor.zDWsfFRp());
    }

    public SessionManager(GaugeManager gaugeManager, PerfSession perfSession, MY3jR mY3jR) {
        this.clients = new HashSet();
        this.gaugeManager = gaugeManager;
        this.perfSession = perfSession;
        this.appStateMonitor = mY3jR;
        registerForAppState();
    }
}
