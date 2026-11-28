package androidx.camera.core;

import androidx.camera.core.impl.IGmZk;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import nuw20tz.Kuh1mAB7;
import z4yzqcs.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends Kuh1mAB7 {
    public final Executor bsO5Vo;
    public LNd998w c1pvtY;
    public AAnYcst eImdmIyv;
    public final Object sMxPLer = new Object();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends androidx.camera.core.AAnYcst {
        public final WeakReference zYD7SXW6;

        public AAnYcst(LNd998w lNd998w, RFQ3AA8 rfq3aa8) {
            super(lNd998w);
            this.zYD7SXW6 = new WeakReference(rfq3aa8);
            eszJ2B0a(new androidx.camera.core.AAnYcst.MY3jR() { // from class: nuw20tz.ZTkvew3
                @Override // androidx.camera.core.AAnYcst.MY3jR
                public final void osx7Pl0E(androidx.camera.core.LNd998w lNd998w2) {
                    androidx.camera.core.RFQ3AA8.AAnYcst.osx7Pl0E(this.eszJ2B0a, lNd998w2);
                }
            });
        }

        public static /* synthetic */ void osx7Pl0E(AAnYcst aAnYcst, LNd998w lNd998w) {
            final RFQ3AA8 rfq3aa8 = (RFQ3AA8) aAnYcst.zYD7SXW6.get();
            if (rfq3aa8 != null) {
                rfq3aa8.bsO5Vo.execute(new Runnable() { // from class: nuw20tz.ZQB7k
                    @Override // java.lang.Runnable
                    public final void run() {
                        rfq3aa8.sMxPLer();
                    }
                });
            }
        }
    }

    public RFQ3AA8(Executor executor) {
        this.bsO5Vo = executor;
    }

    @Override // nuw20tz.Kuh1mAB7
    public void osx7Pl0E() {
        synchronized (this.sMxPLer) {
            try {
                LNd998w lNd998w = this.c1pvtY;
                if (lNd998w != null) {
                    lNd998w.close();
                    this.c1pvtY = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // nuw20tz.Kuh1mAB7
    public void q1ORKN(LNd998w lNd998w) {
        synchronized (this.sMxPLer) {
            try {
                if (!this.n84TFkA9) {
                    lNd998w.close();
                    return;
                }
                if (this.eImdmIyv == null) {
                    AAnYcst aAnYcst = new AAnYcst(lNd998w, this);
                    this.eImdmIyv = aAnYcst;
                    SFMiYa.zPJpxWz(ivfTYNl(aAnYcst), new MY3jR(aAnYcst), dqrdahh.MY3jR.eszJ2B0a());
                } else {
                    if (lNd998w.nCkWf().eszJ2B0a() <= this.eImdmIyv.nCkWf().eszJ2B0a()) {
                        lNd998w.close();
                    } else {
                        LNd998w lNd998w2 = this.c1pvtY;
                        if (lNd998w2 != null) {
                            lNd998w2.close();
                        }
                        this.c1pvtY = lNd998w;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void sMxPLer() {
        synchronized (this.sMxPLer) {
            try {
                this.eImdmIyv = null;
                LNd998w lNd998w = this.c1pvtY;
                if (lNd998w != null) {
                    this.c1pvtY = null;
                    q1ORKN(lNd998w);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // nuw20tz.Kuh1mAB7
    public LNd998w zDWsfFRp(IGmZk iGmZk) {
        return iGmZk.zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ AAnYcst eszJ2B0a;

        public MY3jR(AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            this.eszJ2B0a.close();
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }
}
