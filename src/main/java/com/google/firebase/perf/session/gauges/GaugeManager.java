package com.google.firebase.perf.session.gauges;

import Q.AAnYcst;
import android.content.Context;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.util.Timer;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p246i0.Bv3FS;
import p246i0.HicDZW;
import p246i0.RFQ3AA8;
import p276j0.Lx1jI;
import p307k0.LNd998w;
import p307k0.N1vNRFSd;
import p307k0.W7Cnq5;
import p307k0.XbU7b;
import p489q.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GaugeManager {
    private static final long APPROX_NUMBER_OF_DATA_POINTS_PER_GAUGE_METRIC = 20;
    private static final long INVALID_GAUGE_COLLECTION_FREQUENCY = -1;
    private static final long TIME_TO_WAIT_BEFORE_FLUSHING_GAUGES_QUEUE_MS = 20;
    private LNd998w applicationProcessState;
    private final p004a0.MY3jR configResolver;
    private final XR9Xco cpuGaugeCollector;
    private ScheduledFuture gaugeManagerDataCollectionJob;
    private final XR9Xco gaugeManagerExecutor;
    private HicDZW gaugeMetadataManager;
    private final XR9Xco memoryGaugeCollector;
    private String sessionId;
    private final Lx1jI transportManager;
    private static final p094d0.MY3jR logger = p094d0.MY3jR.ivfTYNl();
    private static final GaugeManager instance = new GaugeManager();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LNd998w.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[LNd998w.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[LNd998w.FOREGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private GaugeManager() {
        this(new XR9Xco(new AAnYcst() { // from class: i0.XbU7b
            @Override // Q.AAnYcst
            public final Object get() {
                return Executors.newSingleThreadScheduledExecutor();
            }
        }), Lx1jI.qLLw0g(), p004a0.MY3jR.dUI84(), null, new XR9Xco(new AAnYcst() { // from class: i0.W7Cnq5
            @Override // Q.AAnYcst
            public final Object get() {
                return GaugeManager.eLbhX59K();
            }
        }), new XR9Xco(new AAnYcst() { // from class: i0.GU39Hcg
            @Override // Q.AAnYcst
            public final Object get() {
                return GaugeManager.aXYSYCVY();
            }
        }));
    }

    public static /* synthetic */ Bv3FS aXYSYCVY() {
        return new Bv3FS();
    }

    public static /* synthetic */ RFQ3AA8 eLbhX59K() {
        return new RFQ3AA8();
    }

    private long getCpuGaugeCollectionFrequencyMs(LNd998w lNd998w) {
        long jEImdmIyv;
        int i10 = MY3jR.eszJ2B0a[lNd998w.ordinal()];
        if (i10 != 1) {
            jEImdmIyv = i10 != 2 ? -1L : this.configResolver.mK94T();
        } else {
            jEImdmIyv = this.configResolver.eImdmIyv();
        }
        if (RFQ3AA8.osx7Pl0E(jEImdmIyv)) {
            return -1L;
        }
        return jEImdmIyv;
    }

    private XbU7b getGaugeMetadata() {
        return (XbU7b) XbU7b.pXVfQS().mK94T(this.gaugeMetadataManager.eszJ2B0a()).eTQUrp(this.gaugeMetadataManager.aXYSYCVY()).nyeBEo(this.gaugeMetadataManager.eLbhX59K()).jAM6dcNA();
    }

    public static synchronized GaugeManager getInstance() {
        return instance;
    }

    private long getMemoryGaugeCollectionFrequencyMs(LNd998w lNd998w) {
        long jNyeBEo;
        int i10 = MY3jR.eszJ2B0a[lNd998w.ordinal()];
        if (i10 != 1) {
            jNyeBEo = i10 != 2 ? -1L : this.configResolver.wtGiK9b();
        } else {
            jNyeBEo = this.configResolver.nyeBEo();
        }
        if (Bv3FS.ivfTYNl(jNyeBEo)) {
            return -1L;
        }
        return jNyeBEo;
    }

    private boolean startCollectingCpuMetrics(long j10, Timer timer) {
        if (j10 == -1) {
            logger.eszJ2B0a("Invalid Cpu Metrics collection frequency. Did not collect Cpu Metrics.");
            return false;
        }
        ((RFQ3AA8) this.cpuGaugeCollector.get()).rjljd6i(j10, timer);
        return true;
    }

    private boolean startCollectingMemoryMetrics(long j10, Timer timer) {
        if (j10 == -1) {
            logger.eszJ2B0a("Invalid Memory Metrics collection frequency. Did not collect Memory Metrics.");
            return false;
        }
        ((Bv3FS) this.memoryGaugeCollector.get()).oZ7qYn(j10, timer);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncFlush(String str, LNd998w lNd998w) {
        W7Cnq5.AAnYcst aAnYcstAjI4U = W7Cnq5.ajI4U();
        while (!((RFQ3AA8) this.cpuGaugeCollector.get()).eszJ2B0a.isEmpty()) {
            aAnYcstAjI4U.eTQUrp((N1vNRFSd) ((RFQ3AA8) this.cpuGaugeCollector.get()).eszJ2B0a.poll());
        }
        while (!((Bv3FS) this.memoryGaugeCollector.get()).aXYSYCVY.isEmpty()) {
            aAnYcstAjI4U.mK94T((p307k0.AAnYcst) ((Bv3FS) this.memoryGaugeCollector.get()).aXYSYCVY.poll());
        }
        aAnYcstAjI4U.wtGiK9b(str);
        this.transportManager.bsO5Vo((W7Cnq5) aAnYcstAjI4U.jAM6dcNA(), lNd998w);
    }

    public void collectGaugeMetricOnce(Timer timer) {
        collectGaugeMetricOnce((RFQ3AA8) this.cpuGaugeCollector.get(), (Bv3FS) this.memoryGaugeCollector.get(), timer);
    }

    public void initializeGaugeMetadataManager(Context context) {
        this.gaugeMetadataManager = new HicDZW(context);
    }

    public boolean logGaugeMetadata(String str, LNd998w lNd998w) {
        if (this.gaugeMetadataManager == null) {
            return false;
        }
        this.transportManager.bsO5Vo((W7Cnq5) W7Cnq5.ajI4U().wtGiK9b(str).nyeBEo(getGaugeMetadata()).jAM6dcNA(), lNd998w);
        return true;
    }

    public void startCollectingGauges(PerfSession perfSession, final LNd998w lNd998w) {
        if (this.sessionId != null) {
            stopCollectingGauges();
        }
        long jStartCollectingGauges = startCollectingGauges(lNd998w, perfSession.zDWsfFRp());
        if (jStartCollectingGauges == -1) {
            logger.zPJpxWz("Invalid gauge collection frequency. Unable to start collecting Gauges.");
            return;
        }
        final String strOZ7qYn = perfSession.oZ7qYn();
        this.sessionId = strOZ7qYn;
        this.applicationProcessState = lNd998w;
        try {
            long j10 = jStartCollectingGauges * 20;
            this.gaugeManagerDataCollectionJob = ((ScheduledExecutorService) this.gaugeManagerExecutor.get()).scheduleAtFixedRate(new Runnable() { // from class: i0.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.syncFlush(strOZ7qYn, lNd998w);
                }
            }, j10, j10, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            logger.zPJpxWz("Unable to start collecting Gauges: " + e10.getMessage());
        }
    }

    public void stopCollectingGauges() {
        final String str = this.sessionId;
        if (str == null) {
            return;
        }
        final LNd998w lNd998w = this.applicationProcessState;
        ((RFQ3AA8) this.cpuGaugeCollector.get()).zPJpxWz();
        ((Bv3FS) this.memoryGaugeCollector.get()).rjljd6i();
        ScheduledFuture scheduledFuture = this.gaugeManagerDataCollectionJob;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        ((ScheduledExecutorService) this.gaugeManagerExecutor.get()).schedule(new Runnable() { // from class: i0.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.syncFlush(str, lNd998w);
            }
        }, 20L, TimeUnit.MILLISECONDS);
        this.sessionId = null;
        this.applicationProcessState = LNd998w.APPLICATION_PROCESS_STATE_UNKNOWN;
    }

    private static void collectGaugeMetricOnce(RFQ3AA8 rfq3aa8, Bv3FS bv3FS, Timer timer) {
        rfq3aa8.eLbhX59K(timer);
        bv3FS.eLbhX59K(timer);
    }

    public GaugeManager(XR9Xco xR9Xco, Lx1jI lx1jI, p004a0.MY3jR mY3jR, HicDZW hicDZW, XR9Xco xR9Xco2, XR9Xco xR9Xco3) {
        this.gaugeManagerDataCollectionJob = null;
        this.sessionId = null;
        this.applicationProcessState = LNd998w.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.gaugeManagerExecutor = xR9Xco;
        this.transportManager = lx1jI;
        this.configResolver = mY3jR;
        this.gaugeMetadataManager = hicDZW;
        this.cpuGaugeCollector = xR9Xco2;
        this.memoryGaugeCollector = xR9Xco3;
    }

    private long startCollectingGauges(LNd998w lNd998w, Timer timer) {
        long cpuGaugeCollectionFrequencyMs = getCpuGaugeCollectionFrequencyMs(lNd998w);
        if (!startCollectingCpuMetrics(cpuGaugeCollectionFrequencyMs, timer)) {
            cpuGaugeCollectionFrequencyMs = -1;
        }
        long memoryGaugeCollectionFrequencyMs = getMemoryGaugeCollectionFrequencyMs(lNd998w);
        if (startCollectingMemoryMetrics(memoryGaugeCollectionFrequencyMs, timer)) {
            return cpuGaugeCollectionFrequencyMs == -1 ? memoryGaugeCollectionFrequencyMs : Math.min(cpuGaugeCollectionFrequencyMs, memoryGaugeCollectionFrequencyMs);
        }
        return cpuGaugeCollectionFrequencyMs;
    }
}
