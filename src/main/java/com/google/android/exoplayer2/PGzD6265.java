package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Looper;
import com.paytm.sprint.sdk.SprintConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface PGzD6265 extends MHwrO {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public t3jmd7k.LNd998w aXYSYCVY;
        public PI2oT3rO bsO5Vo;
        public long c1pvtY;
        public com.google.common.base.RkdvoZ dUI84;
        public boolean eImdmIyv;
        public long eLbhX59K;
        public final Context eszJ2B0a;
        public com.google.common.base.RkdvoZ ivfTYNl;
        public boolean jAM6dcNA;
        public boolean mK94T;
        public int mTWLV;
        public long n84TFkA9;
        public com.google.common.base.RkdvoZ oZ7qYn;
        public com.google.common.base.RkdvoZ osx7Pl0E;
        public long oyaOvpOs;
        public boolean q1ORKN;
        public q57uv07c.N1vNRFSd qLLw0g;
        public int rJCQt16;
        public com.google.common.base.GU39Hcg rjljd6i;
        public S9Hj6Bxi rtsRj;
        public long sMxPLer;
        public int uTIfLNK0;
        public boolean uYRSwDm;
        public boolean yxejkub;
        public com.google.common.base.RkdvoZ zDWsfFRp;
        public Looper zPJpxWz;

        public AAnYcst(final Context context) {
            this(context, new com.google.common.base.RkdvoZ() { // from class: com.google.android.exoplayer2.AliKj1I
                @Override // com.google.common.base.RkdvoZ
                public final Object get() {
                    return PGzD6265.AAnYcst.eszJ2B0a(context);
                }
            }, new com.google.common.base.RkdvoZ() { // from class: com.google.android.exoplayer2.ItX6BnZf
                @Override // com.google.common.base.RkdvoZ
                public final Object get() {
                    return PGzD6265.AAnYcst.aXYSYCVY(context);
                }
            });
        }

        public static /* synthetic */ muq3905x.IMpOqqn.MY3jR aXYSYCVY(Context context) {
            return new muq3905x.Gyx10a(context, new l1vhbl.XbU7b());
        }

        public static /* synthetic */ KPH7ZX6 eszJ2B0a(Context context) {
            return new XR9Xco(context);
        }

        public static /* synthetic */ nr8mxeqi.IMpOqqn zDWsfFRp(Context context) {
            return new nr8mxeqi.Bv3FS(context);
        }

        public PGzD6265 ivfTYNl() {
            t3jmd7k.MY3jR.osx7Pl0E(!this.mK94T);
            this.mK94T = true;
            return new D4KLUvX(this, null);
        }

        public AAnYcst(final Context context, com.google.common.base.RkdvoZ rkdvoZ, com.google.common.base.RkdvoZ rkdvoZ2) {
            this(context, rkdvoZ, rkdvoZ2, new com.google.common.base.RkdvoZ() { // from class: com.google.android.exoplayer2.GMtmhHQ
                @Override // com.google.common.base.RkdvoZ
                public final Object get() {
                    return PGzD6265.AAnYcst.zDWsfFRp(context);
                }
            }, new com.google.common.base.RkdvoZ() { // from class: com.google.android.exoplayer2.ZKBAd
                @Override // com.google.common.base.RkdvoZ
                public final Object get() {
                    return new JmXmcSi();
                }
            }, new com.google.common.base.RkdvoZ() { // from class: com.google.android.exoplayer2.EY5bX
                @Override // com.google.common.base.RkdvoZ
                public final Object get() {
                    return ay2txtgj.JmXmcSi.q1ORKN(context);
                }
            }, new com.google.common.base.GU39Hcg() { // from class: com.google.android.exoplayer2.Qq2TyU2J
                @Override // com.google.common.base.GU39Hcg
                public final Object apply(Object obj) {
                    return new w071tq0.ROakya((t3jmd7k.LNd998w) obj);
                }
            });
        }

        public AAnYcst(Context context, com.google.common.base.RkdvoZ rkdvoZ, com.google.common.base.RkdvoZ rkdvoZ2, com.google.common.base.RkdvoZ rkdvoZ3, com.google.common.base.RkdvoZ rkdvoZ4, com.google.common.base.RkdvoZ rkdvoZ5, com.google.common.base.GU39Hcg gU39Hcg) {
            this.eszJ2B0a = context;
            this.zDWsfFRp = rkdvoZ;
            this.ivfTYNl = rkdvoZ2;
            this.osx7Pl0E = rkdvoZ3;
            this.dUI84 = rkdvoZ4;
            this.oZ7qYn = rkdvoZ5;
            this.rjljd6i = gU39Hcg;
            this.zPJpxWz = t3jmd7k.YcaGN.f4bPf();
            this.qLLw0g = q57uv07c.N1vNRFSd.vskcqLTQ;
            this.uTIfLNK0 = 0;
            this.mTWLV = 1;
            this.rJCQt16 = 0;
            this.jAM6dcNA = true;
            this.rtsRj = S9Hj6Bxi.dUI84;
            this.oyaOvpOs = SprintConfig.DEFAULT_CACHE_TIMEOUT;
            this.n84TFkA9 = 15000L;
            this.bsO5Vo = new AXWzg4r.AAnYcst().eszJ2B0a();
            this.aXYSYCVY = t3jmd7k.LNd998w.eszJ2B0a;
            this.sMxPLer = 500L;
            this.c1pvtY = 2000L;
        }
    }

    void eLbhX59K(w071tq0.AAnYcst aAnYcst);

    ANdw3bYe gbFHS2(ANdw3bYe.AAnYcst aAnYcst);

    void pXVfQS(w071tq0.AAnYcst aAnYcst);

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void oyaOvpOs(boolean z10);

        default void wtGiK9b(boolean z10) {
        }
    }
}
