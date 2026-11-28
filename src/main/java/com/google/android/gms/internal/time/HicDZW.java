package com.google.android.gms.internal.time;

import android.content.Context;
import com.google.android.gms.common.api.ApiMetadata;
import com.google.android.gms.common.api.ComplianceOptions;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW extends com.google.android.gms.common.api.LNd998w implements VI3TfJlk {
    public static final com.google.android.gms.common.api.MY3jR mTWLV;
    public static final com.google.android.gms.common.api.MY3jR.W7Cnq5 uYRSwDm;
    public static final com.google.android.gms.common.api.MY3jR.AbstractC0848MY3jR yxejkub;
    public Task q1ORKN;
    public final Object qLLw0g;
    public boolean uTIfLNK0;

    static {
        com.google.android.gms.common.api.MY3jR.W7Cnq5 w7Cnq5 = new com.google.android.gms.common.api.MY3jR.W7Cnq5();
        uYRSwDm = w7Cnq5;
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        yxejkub = n1vNRFSd;
        mTWLV = new com.google.android.gms.common.api.MY3jR("TrustedTime.API", n1vNRFSd, w7Cnq5);
    }

    public HicDZW(Context context, com.google.android.gms.common.api.MY3jR mY3jR) {
        super(context, mY3jR, com.google.android.gms.common.api.MY3jR.LNd998w.yxejkub, com.google.android.gms.common.api.LNd998w.MY3jR.eLbhX59K);
        this.qLLw0g = new Object();
    }

    public static /* synthetic */ Task z3luKc(final HicDZW hicDZW, Executor executor, Task task) {
        if (!task.jAM6dcNA()) {
            return B7egvu.eszJ2B0a(task);
        }
        final GU39Hcg gU39Hcg = (GU39Hcg) task.uYRSwDm();
        synchronized (hicDZW.qLLw0g) {
            try {
                if (!hicDZW.uTIfLNK0) {
                    return hicDZW.mTWLV(jcwfs78.JmXmcSi.eLbhX59K().zDWsfFRp(cfjx7a8d.XbU7b.eszJ2B0a).ivfTYNl(29822).aXYSYCVY(new jcwfs78.Gyx10a() { // from class: com.google.android.gms.internal.time.LNd998w
                        @Override // jcwfs78.Gyx10a
                        public final void accept(Object obj, Object obj2) {
                            ECK8f eCK8f = (ECK8f) obj;
                            ((JmXmcSi) eCK8f.ceTXybVl()).jcL6PiUV(new W7Cnq5(this.eszJ2B0a, (a4dh7ol.HicDZW) obj2), ApiMetadata.qLLw0g(ComplianceOptions.q1ORKN(eCK8f.jdF33N()).eszJ2B0a()));
                        }
                    }).eszJ2B0a()).q1ORKN(executor, new a4dh7ol.RFQ3AA8() { // from class: com.google.android.gms.internal.time.B56B0
                        @Override // a4dh7ol.RFQ3AA8
                        public final Object eszJ2B0a(Task task2) {
                            com.google.android.gms.common.api.MY3jR.W7Cnq5 w7Cnq5 = HicDZW.uYRSwDm;
                            GU39Hcg gU39Hcg2 = gU39Hcg;
                            if (!task2.jAM6dcNA()) {
                                gU39Hcg2.eszJ2B0a();
                                return B7egvu.eszJ2B0a(task2);
                            }
                            IxACKa ixACKa = gU39Hcg2.aXYSYCVY;
                            if (ixACKa == null) {
                                gU39Hcg2.eszJ2B0a();
                                return a4dh7ol.Lx1jI.ivfTYNl(new IllegalStateException("taskChainState.timeSignalSupplier unexpectedly null"));
                            }
                            zzq zzqVar = (zzq) task2.uYRSwDm();
                            if (zzqVar != null) {
                                ixACKa.eLbhX59K(zzqVar);
                            }
                            return a4dh7ol.Lx1jI.osx7Pl0E(gU39Hcg2);
                        }
                    });
                }
                gU39Hcg.eszJ2B0a();
                return a4dh7ol.Lx1jI.ivfTYNl(new IllegalStateException("dispose() called"));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Task ceTXybVl(Task task) {
        if (!task.jAM6dcNA()) {
            return B7egvu.eszJ2B0a(task);
        }
        GU39Hcg gU39Hcg = (GU39Hcg) task.uYRSwDm();
        synchronized (this.qLLw0g) {
            try {
                if (this.uTIfLNK0) {
                    gU39Hcg.eszJ2B0a();
                    return a4dh7ol.Lx1jI.ivfTYNl(new IllegalStateException("dispose() called"));
                }
                IxACKa ixACKa = gU39Hcg.aXYSYCVY;
                if (ixACKa == null) {
                    gU39Hcg.eszJ2B0a();
                    return a4dh7ol.Lx1jI.ivfTYNl(new IllegalStateException("taskChainState.timeSignalSupplier unexpectedly null"));
                }
                ixACKa.zDWsfFRp();
                return a4dh7ol.Lx1jI.osx7Pl0E(gU39Hcg);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Task egsKh(Task task) {
        if (!task.jAM6dcNA()) {
            return B7egvu.eszJ2B0a(task);
        }
        GU39Hcg gU39Hcg = (GU39Hcg) task.uYRSwDm();
        synchronized (this.qLLw0g) {
            try {
                IxACKa ixACKa = gU39Hcg.aXYSYCVY;
                if (ixACKa == null) {
                    gU39Hcg.eszJ2B0a();
                    return a4dh7ol.Lx1jI.ivfTYNl(new IllegalStateException("taskChainState.timeSignalSupplier unexpectedly null"));
                }
                if (!this.uTIfLNK0) {
                    return a4dh7ol.Lx1jI.osx7Pl0E(ixACKa);
                }
                gU39Hcg.eszJ2B0a();
                return a4dh7ol.Lx1jI.ivfTYNl(new IllegalStateException("dispose() called"));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.time.RkdvoZ
    public final Task eszJ2B0a() {
        Task task;
        synchronized (this.qLLw0g) {
            try {
                if (this.uTIfLNK0) {
                    throw new IllegalStateException("dispose() has been called");
                }
                if (this.q1ORKN == null) {
                    Task taskMTWLV = mTWLV(jcwfs78.JmXmcSi.eLbhX59K().zDWsfFRp(cfjx7a8d.XbU7b.eszJ2B0a).ivfTYNl(29801).aXYSYCVY(new jcwfs78.Gyx10a() { // from class: com.google.android.gms.internal.time.RFQ3AA8
                        @Override // jcwfs78.Gyx10a
                        public final void accept(Object obj, Object obj2) {
                            ECK8f eCK8f = (ECK8f) obj;
                            ((JmXmcSi) eCK8f.ceTXybVl()).ahxwvx7(new XbU7b(this.eszJ2B0a, (a4dh7ol.HicDZW) obj2), ApiMetadata.qLLw0g(ComplianceOptions.q1ORKN(eCK8f.jdF33N()).eszJ2B0a()));
                        }
                    }).eszJ2B0a());
                    final GU39Hcg gU39Hcg = new GU39Hcg();
                    final Executor executorEszJ2B0a = OQ2mkx.eszJ2B0a();
                    this.q1ORKN = taskMTWLV.q1ORKN(executorEszJ2B0a, new a4dh7ol.RFQ3AA8(this) { // from class: com.google.android.gms.internal.time.W8ZYB
                        @Override // a4dh7ol.RFQ3AA8
                        public final Object eszJ2B0a(Task task2) {
                            com.google.android.gms.common.api.MY3jR.W7Cnq5 w7Cnq5 = HicDZW.uYRSwDm;
                            GU39Hcg gU39Hcg2 = gU39Hcg;
                            if (task2.jAM6dcNA()) {
                                gU39Hcg2.eszJ2B0a = (zzk) task2.uYRSwDm();
                                return a4dh7ol.Lx1jI.osx7Pl0E(gU39Hcg2);
                            }
                            gU39Hcg2.eszJ2B0a();
                            return B7egvu.eszJ2B0a(task2);
                        }
                    }).q1ORKN(executorEszJ2B0a, new a4dh7ol.RFQ3AA8() { // from class: com.google.android.gms.internal.time.RwTuuqnz
                        @Override // a4dh7ol.RFQ3AA8
                        public final Object eszJ2B0a(Task task2) {
                            if (!task2.jAM6dcNA()) {
                                return B7egvu.eszJ2B0a(task2);
                            }
                            GU39Hcg gU39Hcg2 = (GU39Hcg) task2.uYRSwDm();
                            zzk zzkVar = gU39Hcg2.eszJ2B0a;
                            if (zzkVar == null) {
                                gU39Hcg2.eszJ2B0a();
                                return a4dh7ol.Lx1jI.ivfTYNl(new IllegalStateException("taskChainState.globalState unexpectedly null"));
                            }
                            HicDZW hicDZW = this.eszJ2B0a;
                            Context contextC1pvtY = hicDZW.c1pvtY();
                            gU39Hcg2.aXYSYCVY = new IxACKa(contextC1pvtY, hicDZW, zzkVar, fc6oya3h.RFQ3AA8.rjljd6i(contextC1pvtY));
                            return a4dh7ol.Lx1jI.osx7Pl0E(gU39Hcg2);
                        }
                    }).q1ORKN(executorEszJ2B0a, new a4dh7ol.RFQ3AA8() { // from class: com.google.android.gms.internal.time.IulfvIP
                        @Override // a4dh7ol.RFQ3AA8
                        public final Object eszJ2B0a(Task task2) {
                            return this.eszJ2B0a.ceTXybVl(task2);
                        }
                    }).q1ORKN(executorEszJ2B0a, new a4dh7ol.RFQ3AA8() { // from class: com.google.android.gms.internal.time.AJaMBK
                        @Override // a4dh7ol.RFQ3AA8
                        public final Object eszJ2B0a(Task task2) {
                            return HicDZW.z3luKc(this.eszJ2B0a, executorEszJ2B0a, task2);
                        }
                    }).q1ORKN(executorEszJ2B0a, new a4dh7ol.RFQ3AA8() { // from class: com.google.android.gms.internal.time.AAnYcst
                        @Override // a4dh7ol.RFQ3AA8
                        public final Object eszJ2B0a(Task task2) {
                            return this.eszJ2B0a.egsKh(task2);
                        }
                    });
                }
                task = this.q1ORKN;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return task;
    }

    public final String toString() {
        String str;
        synchronized (this.qLLw0g) {
            str = "BasicInternalTimeSignalSupplierInitializer{task=" + String.valueOf(this.q1ORKN) + ", disposed=" + this.uTIfLNK0 + "}";
        }
        return str;
    }

    @Override // com.google.android.gms.internal.time.VI3TfJlk
    public final Task zzb() {
        synchronized (this.qLLw0g) {
            try {
                if (this.uTIfLNK0) {
                    return a4dh7ol.Lx1jI.osx7Pl0E(null);
                }
                this.uTIfLNK0 = true;
                this.q1ORKN = null;
                return a4dh7ol.Lx1jI.osx7Pl0E(null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
