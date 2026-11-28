package w1kfa9;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CuakH3s9 {
    public final pahtxf.AliKj1I aXYSYCVY;
    public final boolean dUI84;
    public final boolean eLbhX59K;
    public final LksRT6 eszJ2B0a;
    public final Executor ivfTYNl;
    public int oZ7qYn = 1;
    public final ScheduledExecutorService osx7Pl0E;
    public final androidx.camera.core.impl.DuA2vx zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst implements N1vNRFSd {
        public boolean aXYSYCVY = false;
        public final LksRT6 eszJ2B0a;

        public AAnYcst(LksRT6 lksRT6) {
            this.eszJ2B0a = lksRT6;
        }

        @Override // w1kfa9.CuakH3s9.N1vNRFSd
        public boolean aXYSYCVY() {
            return true;
        }

        @Override // w1kfa9.CuakH3s9.N1vNRFSd
        public void eLbhX59K() {
            if (this.aXYSYCVY) {
                nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "cancel TriggerAF");
                this.eszJ2B0a.f4bPf().yxejkub(true, false);
            }
        }

        @Override // w1kfa9.CuakH3s9.N1vNRFSd
        public kh5243.N1vNRFSd eszJ2B0a(TotalCaptureResult totalCaptureResult) {
            Integer num;
            int iIntValue;
            kh5243.N1vNRFSd n1vNRFSdMTWLV = z4yzqcs.SFMiYa.mTWLV(Boolean.TRUE);
            if (totalCaptureResult != null && (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) != null && ((iIntValue = num.intValue()) == 1 || iIntValue == 2)) {
                nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "TriggerAf? AF mode auto");
                Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num2 != null && num2.intValue() == 0) {
                    nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "Trigger AF");
                    this.aXYSYCVY = true;
                    this.eszJ2B0a.f4bPf().rrOpSI(null, false);
                }
            }
            return n1vNRFSdMTWLV;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class GU39Hcg implements N1vNRFSd {
        public static final long dUI84 = TimeUnit.SECONDS.toNanos(2);
        public final int aXYSYCVY;
        public boolean eLbhX59K = false;
        public final LksRT6 eszJ2B0a;
        public final ScheduledExecutorService ivfTYNl;
        public final boolean osx7Pl0E;
        public final Executor zDWsfFRp;

        public GU39Hcg(LksRT6 lksRT6, int i10, Executor executor, ScheduledExecutorService scheduledExecutorService, boolean z10) {
            this.eszJ2B0a = lksRT6;
            this.aXYSYCVY = i10;
            this.zDWsfFRp = executor;
            this.ivfTYNl = scheduledExecutorService;
            this.osx7Pl0E = z10;
        }

        public static /* synthetic */ Object ivfTYNl(GU39Hcg gU39Hcg, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            gU39Hcg.eszJ2B0a.bzHsCEa().ivfTYNl(mY3jR, 2);
            return "TorchOn";
        }

        public static /* synthetic */ kh5243.N1vNRFSd zDWsfFRp(GU39Hcg gU39Hcg, Void r10) {
            return gU39Hcg.osx7Pl0E ? gU39Hcg.eszJ2B0a.f4bPf().sVizei() : z4yzqcs.SFMiYa.mTWLV(null);
        }

        @Override // w1kfa9.CuakH3s9.N1vNRFSd
        public boolean aXYSYCVY() {
            return this.aXYSYCVY == 0;
        }

        @Override // w1kfa9.CuakH3s9.N1vNRFSd
        public void eLbhX59K() {
            if (this.eLbhX59K) {
                this.eszJ2B0a.bzHsCEa().ivfTYNl(null, 0);
                nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "Turning off torch");
                if (this.osx7Pl0E) {
                    this.eszJ2B0a.f4bPf().yxejkub(false, true);
                }
            }
        }

        @Override // w1kfa9.CuakH3s9.N1vNRFSd
        public kh5243.N1vNRFSd eszJ2B0a(TotalCaptureResult totalCaptureResult) {
            nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "TorchTask#preCapture: isFlashRequired = " + CuakH3s9.ivfTYNl(this.aXYSYCVY, totalCaptureResult));
            if (CuakH3s9.ivfTYNl(this.aXYSYCVY, totalCaptureResult)) {
                if (this.eszJ2B0a.dhljW()) {
                    nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "Low-light boost already on, not turn on");
                } else {
                    if (!this.eszJ2B0a.oFBLnx7()) {
                        nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "Turn on torch");
                        this.eLbhX59K = true;
                        return z4yzqcs.LNd998w.aXYSYCVY(androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.FtzTzIH2
                            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                                return CuakH3s9.GU39Hcg.ivfTYNl(this.eszJ2B0a, mY3jR);
                            }
                        })).mTWLV(new z4yzqcs.MY3jR() { // from class: w1kfa9.HUx1xD
                            @Override // z4yzqcs.MY3jR
                            public final kh5243.N1vNRFSd apply(Object obj) {
                                return CuakH3s9.GU39Hcg.zDWsfFRp(this.eszJ2B0a, (Void) obj);
                            }
                        }, this.zDWsfFRp).mTWLV(new z4yzqcs.MY3jR() { // from class: w1kfa9.HTDmd
                            @Override // z4yzqcs.MY3jR
                            public final kh5243.N1vNRFSd apply(Object obj) {
                                CuakH3s9.GU39Hcg gU39Hcg = this.eszJ2B0a;
                                return CuakH3s9.rjljd6i(CuakH3s9.GU39Hcg.dUI84, gU39Hcg.ivfTYNl, gU39Hcg.eszJ2B0a, new CuakH3s9.XbU7b.MY3jR() { // from class: w1kfa9.EfnyevO
                                    @Override // w1kfa9.CuakH3s9.XbU7b.MY3jR
                                    public final boolean eszJ2B0a(TotalCaptureResult totalCaptureResult2) {
                                        return CuakH3s9.zDWsfFRp(totalCaptureResult2, true);
                                    }
                                });
                            }
                        }, this.zDWsfFRp).ivfTYNl(new cep38wc.MY3jR() { // from class: w1kfa9.GJpNs6
                            @Override // cep38wc.MY3jR
                            public final Object apply(Object obj) {
                                return Boolean.FALSE;
                            }
                        }, dqrdahh.MY3jR.eszJ2B0a());
                    }
                    nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "Torch already on, not turn on");
                }
            }
            return z4yzqcs.SFMiYa.mTWLV(Boolean.FALSE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class LNd998w {
        public static final long qLLw0g;
        public static final long zPJpxWz;
        public final Executor aXYSYCVY;
        public final ScheduledExecutorService eLbhX59K;
        public final int eszJ2B0a;
        public final pahtxf.U080F ivfTYNl;
        public final boolean osx7Pl0E;
        public final LksRT6 zDWsfFRp;
        public long dUI84 = zPJpxWz;
        public final List oZ7qYn = new ArrayList();
        public final N1vNRFSd rjljd6i = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst extends androidx.camera.core.impl.NUIvmoc {
            public final /* synthetic */ androidx.concurrent.futures.RFQ3AA8.MY3jR eszJ2B0a;

            public AAnYcst(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                this.eszJ2B0a = mY3jR;
            }

            @Override // androidx.camera.core.impl.NUIvmoc
            public void aXYSYCVY(int i10, androidx.camera.core.impl.PGzD6265 pGzD6265) {
                this.eszJ2B0a.eLbhX59K(null);
            }

            @Override // androidx.camera.core.impl.NUIvmoc
            public void eLbhX59K(int i10, androidx.camera.core.impl.AXWzg4r aXWzg4r) {
                this.eszJ2B0a.osx7Pl0E(new nuw20tz.TPlO3(2, "Capture request failed with reason " + aXWzg4r.eszJ2B0a(), null));
            }

            @Override // androidx.camera.core.impl.NUIvmoc
            public void eszJ2B0a(int i10) {
                this.eszJ2B0a.osx7Pl0E(new nuw20tz.TPlO3(3, "Capture request is cancelled because camera is closed", null));
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements N1vNRFSd {
            public MY3jR() {
            }

            @Override // w1kfa9.CuakH3s9.N1vNRFSd
            public boolean aXYSYCVY() {
                Iterator it2 = LNd998w.this.oZ7qYn.iterator();
                while (it2.hasNext()) {
                    if (((N1vNRFSd) it2.next()).aXYSYCVY()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // w1kfa9.CuakH3s9.N1vNRFSd
            public void eLbhX59K() {
                Iterator it2 = LNd998w.this.oZ7qYn.iterator();
                while (it2.hasNext()) {
                    ((N1vNRFSd) it2.next()).eLbhX59K();
                }
            }

            @Override // w1kfa9.CuakH3s9.N1vNRFSd
            public kh5243.N1vNRFSd eszJ2B0a(TotalCaptureResult totalCaptureResult) {
                ArrayList arrayList = new ArrayList();
                Iterator it2 = LNd998w.this.oZ7qYn.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((N1vNRFSd) it2.next()).eszJ2B0a(totalCaptureResult));
                }
                return z4yzqcs.SFMiYa.c1pvtY(z4yzqcs.SFMiYa.qLLw0g(arrayList), new cep38wc.MY3jR() { // from class: w1kfa9.BcXKTU
                    @Override // cep38wc.MY3jR
                    public final Object apply(Object obj) {
                        return Boolean.valueOf(((List) obj).contains(Boolean.TRUE));
                    }
                }, dqrdahh.MY3jR.eszJ2B0a());
            }
        }

        static {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            zPJpxWz = timeUnit.toNanos(1L);
            qLLw0g = timeUnit.toNanos(5L);
        }

        public LNd998w(int i10, Executor executor, ScheduledExecutorService scheduledExecutorService, LksRT6 lksRT6, boolean z10, pahtxf.U080F u080f) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = executor;
            this.eLbhX59K = scheduledExecutorService;
            this.zDWsfFRp = lksRT6;
            this.osx7Pl0E = z10;
            this.ivfTYNl = u080f;
        }

        public static /* synthetic */ kh5243.N1vNRFSd eszJ2B0a(LNd998w lNd998w, int i10, TotalCaptureResult totalCaptureResult) {
            if (!lNd998w.zDWsfFRp.dhljW() && CuakH3s9.ivfTYNl(i10, totalCaptureResult)) {
                lNd998w.q1ORKN(qLLw0g);
            }
            return lNd998w.rjljd6i.eszJ2B0a(totalCaptureResult);
        }

        public static /* synthetic */ Object ivfTYNl(LNd998w lNd998w, androidx.camera.core.impl.CuakH3s9.MY3jR mY3jR, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2) {
            lNd998w.getClass();
            mY3jR.eLbhX59K(lNd998w.new AAnYcst(mY3jR2));
            return "submitStillCapture";
        }

        public static /* synthetic */ kh5243.N1vNRFSd zDWsfFRp(LNd998w lNd998w, Boolean bool) {
            lNd998w.getClass();
            return Boolean.TRUE.equals(bool) ? CuakH3s9.rjljd6i(lNd998w.dUI84, lNd998w.eLbhX59K, lNd998w.zDWsfFRp, new XbU7b.MY3jR() { // from class: w1kfa9.CPitRVD
                @Override // w1kfa9.CuakH3s9.XbU7b.MY3jR
                public final boolean eszJ2B0a(TotalCaptureResult totalCaptureResult) {
                    return CuakH3s9.zDWsfFRp(totalCaptureResult, false);
                }
            }) : z4yzqcs.SFMiYa.mTWLV(null);
        }

        public final void dUI84(androidx.camera.core.impl.CuakH3s9.MY3jR mY3jR) {
            n0wir8t.MY3jR.C1570MY3jR c1570MY3jR = new n0wir8t.MY3jR.C1570MY3jR();
            c1570MY3jR.osx7Pl0E(CaptureRequest.CONTROL_AE_MODE, 3);
            mY3jR.ivfTYNl(c1570MY3jR.eszJ2B0a());
        }

        public final void oZ7qYn(androidx.camera.core.impl.CuakH3s9.MY3jR mY3jR, androidx.camera.core.impl.CuakH3s9 cuakH3s9) {
            int i10;
            if (this.eszJ2B0a != 3 || this.osx7Pl0E) {
                i10 = (cuakH3s9.qLLw0g() == -1 || cuakH3s9.qLLw0g() == 5) ? 2 : -1;
            } else {
                i10 = 4;
            }
            if (i10 != -1) {
                mY3jR.bsO5Vo(i10);
            }
            nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "applyStillCaptureTemplate: templateToModify = " + i10);
        }

        public void osx7Pl0E(N1vNRFSd n1vNRFSd) {
            this.oZ7qYn.add(n1vNRFSd);
        }

        public final void q1ORKN(long j10) {
            this.dUI84 = j10;
        }

        public kh5243.N1vNRFSd qLLw0g(final int i10) {
            kh5243.N1vNRFSd n1vNRFSdMTWLV = z4yzqcs.SFMiYa.mTWLV(null);
            if (this.oZ7qYn.isEmpty()) {
                return n1vNRFSdMTWLV;
            }
            return z4yzqcs.LNd998w.aXYSYCVY(this.rjljd6i.aXYSYCVY() ? CuakH3s9.zPJpxWz(this.zDWsfFRp, null) : z4yzqcs.SFMiYa.mTWLV(null)).mTWLV(new z4yzqcs.MY3jR() { // from class: w1kfa9.VaiTyLF
                @Override // z4yzqcs.MY3jR
                public final kh5243.N1vNRFSd apply(Object obj) {
                    return CuakH3s9.LNd998w.eszJ2B0a(this.eszJ2B0a, i10, (TotalCaptureResult) obj);
                }
            }, this.aXYSYCVY).mTWLV(new z4yzqcs.MY3jR() { // from class: w1kfa9.ROakya
                @Override // z4yzqcs.MY3jR
                public final kh5243.N1vNRFSd apply(Object obj) {
                    return CuakH3s9.LNd998w.zDWsfFRp(this.eszJ2B0a, (Boolean) obj);
                }
            }, this.aXYSYCVY);
        }

        public kh5243.N1vNRFSd rjljd6i(final List list, final int i10) {
            z4yzqcs.LNd998w lNd998wMTWLV = z4yzqcs.LNd998w.aXYSYCVY(qLLw0g(i10)).mTWLV(new z4yzqcs.MY3jR() { // from class: w1kfa9.KpPYc30
                @Override // z4yzqcs.MY3jR
                public final kh5243.N1vNRFSd apply(Object obj) {
                    return this.eszJ2B0a.uTIfLNK0(list, i10);
                }
            }, this.aXYSYCVY);
            lNd998wMTWLV.yxejkub(new Runnable() { // from class: w1kfa9.FtRxP0tp
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.zPJpxWz();
                }
            }, this.aXYSYCVY);
            return lNd998wMTWLV;
        }

        public kh5243.N1vNRFSd uTIfLNK0(List list, int i10) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                androidx.camera.core.impl.CuakH3s9 cuakH3s9 = (androidx.camera.core.impl.CuakH3s9) it2.next();
                final androidx.camera.core.impl.CuakH3s9.MY3jR mY3jRQLLw0g = androidx.camera.core.impl.CuakH3s9.MY3jR.qLLw0g(cuakH3s9);
                androidx.camera.core.impl.PGzD6265 pGzD6265EszJ2B0a = null;
                if (cuakH3s9.qLLw0g() == 5 && !this.zDWsfFRp.wZvYQ().oZ7qYn() && !this.zDWsfFRp.wZvYQ().eLbhX59K()) {
                    androidx.camera.core.LNd998w lNd998wOsx7Pl0E = this.zDWsfFRp.wZvYQ().osx7Pl0E();
                    if (lNd998wOsx7Pl0E != null) {
                        if (this.zDWsfFRp.wZvYQ().dUI84(lNd998wOsx7Pl0E)) {
                            pGzD6265EszJ2B0a = androidx.camera.core.impl.AliKj1I.eszJ2B0a(lNd998wOsx7Pl0E.nCkWf());
                        } else {
                            nuw20tz.BcXKTU.eLbhX59K("Camera2CapturePipeline", "Failed to enqueue image to image writer");
                        }
                        if (pGzD6265EszJ2B0a == null) {
                            lNd998wOsx7Pl0E.close();
                        }
                    } else {
                        nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "ZSL capture skipped due to no valid buffer image");
                    }
                }
                if (pGzD6265EszJ2B0a != null) {
                    mY3jRQLLw0g.mTWLV(pGzD6265EszJ2B0a);
                } else {
                    oZ7qYn(mY3jRQLLw0g, cuakH3s9);
                }
                if (this.ivfTYNl.eLbhX59K(i10)) {
                    dUI84(mY3jRQLLw0g);
                }
                arrayList.add(androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.PNhZ1c
                    @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                    public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                        return CuakH3s9.LNd998w.ivfTYNl(this.eszJ2B0a, mY3jRQLLw0g, mY3jR);
                    }
                }));
                arrayList2.add(mY3jRQLLw0g.oZ7qYn());
            }
            this.zDWsfFRp.zgyCN88q(arrayList2);
            return z4yzqcs.SFMiYa.qLLw0g(arrayList);
        }

        public void zPJpxWz() {
            this.rjljd6i.eLbhX59K();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR implements N1vNRFSd {
        public final pahtxf.U080F aXYSYCVY;
        public final int eLbhX59K;
        public final LksRT6 eszJ2B0a;
        public boolean zDWsfFRp = false;

        public MY3jR(LksRT6 lksRT6, int i10, pahtxf.U080F u080f) {
            this.eszJ2B0a = lksRT6;
            this.eLbhX59K = i10;
            this.aXYSYCVY = u080f;
        }

        public static /* synthetic */ Object ivfTYNl(MY3jR mY3jR, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2) {
            mY3jR.eszJ2B0a.f4bPf().m7KrVcu(mY3jR2);
            mY3jR.aXYSYCVY.aXYSYCVY();
            return "AePreCapture";
        }

        @Override // w1kfa9.CuakH3s9.N1vNRFSd
        public boolean aXYSYCVY() {
            return this.eLbhX59K == 0;
        }

        @Override // w1kfa9.CuakH3s9.N1vNRFSd
        public void eLbhX59K() {
            if (this.zDWsfFRp) {
                nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "cancel TriggerAePreCapture");
                this.eszJ2B0a.f4bPf().yxejkub(false, true);
                this.aXYSYCVY.eszJ2B0a();
            }
        }

        @Override // w1kfa9.CuakH3s9.N1vNRFSd
        public kh5243.N1vNRFSd eszJ2B0a(TotalCaptureResult totalCaptureResult) {
            if (this.eszJ2B0a.dhljW() || !CuakH3s9.ivfTYNl(this.eLbhX59K, totalCaptureResult)) {
                return z4yzqcs.SFMiYa.mTWLV(Boolean.FALSE);
            }
            nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "Trigger AE");
            this.zDWsfFRp = true;
            return z4yzqcs.LNd998w.aXYSYCVY(androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.TPlO3
                @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                    return CuakH3s9.MY3jR.ivfTYNl(this.eszJ2B0a, mY3jR);
                }
            })).ivfTYNl(new cep38wc.MY3jR() { // from class: w1kfa9.Q5YIo
                @Override // cep38wc.MY3jR
                public final Object apply(Object obj) {
                    return Boolean.TRUE;
                }
            }, dqrdahh.MY3jR.eszJ2B0a());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface N1vNRFSd {
        boolean aXYSYCVY();

        void eLbhX59K();

        kh5243.N1vNRFSd eszJ2B0a(TotalCaptureResult totalCaptureResult);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 implements l0cqwz.Bv3FS {
        public final LNd998w aXYSYCVY;
        public int eLbhX59K;
        public final Executor eszJ2B0a;

        public RFQ3AA8(LNd998w lNd998w, Executor executor, int i10) {
            this.aXYSYCVY = lNd998w;
            this.eszJ2B0a = executor;
            this.eLbhX59K = i10;
        }

        public static /* synthetic */ Object eLbhX59K(RFQ3AA8 rfq3aa8, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            rfq3aa8.aXYSYCVY.zPJpxWz();
            mY3jR.eLbhX59K(null);
            return "invokePostCaptureFuture";
        }

        public static /* synthetic */ Void zDWsfFRp(TotalCaptureResult totalCaptureResult) {
            return null;
        }

        @Override // l0cqwz.Bv3FS
        public kh5243.N1vNRFSd aXYSYCVY() {
            return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.IJQvNt
                @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                    return CuakH3s9.RFQ3AA8.eLbhX59K(this.eszJ2B0a, mY3jR);
                }
            });
        }

        @Override // l0cqwz.Bv3FS
        public kh5243.N1vNRFSd eszJ2B0a() {
            nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "invokePreCapture");
            return z4yzqcs.LNd998w.aXYSYCVY(this.aXYSYCVY.qLLw0g(this.eLbhX59K)).ivfTYNl(new cep38wc.MY3jR() { // from class: w1kfa9.D4KLUvX
                @Override // cep38wc.MY3jR
                public final Object apply(Object obj) {
                    return CuakH3s9.RFQ3AA8.zDWsfFRp((TotalCaptureResult) obj);
                }
            }, this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class XbU7b implements LksRT6.RFQ3AA8 {
        public final kh5243.N1vNRFSd aXYSYCVY = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.AjKBk
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return CuakH3s9.XbU7b.aXYSYCVY(this.eszJ2B0a, mY3jR);
            }
        });
        public final MY3jR eLbhX59K;
        public androidx.concurrent.futures.RFQ3AA8.MY3jR eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public interface MY3jR {
            boolean eszJ2B0a(TotalCaptureResult totalCaptureResult);
        }

        public XbU7b(MY3jR mY3jR) {
            this.eLbhX59K = mY3jR;
        }

        public static /* synthetic */ Object aXYSYCVY(XbU7b xbU7b, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            xbU7b.eszJ2B0a = mY3jR;
            return "waitFor3AResult";
        }

        public kh5243.N1vNRFSd eLbhX59K() {
            return this.aXYSYCVY;
        }

        @Override // w1kfa9.LksRT6.RFQ3AA8
        public boolean eszJ2B0a(TotalCaptureResult totalCaptureResult) {
            MY3jR mY3jR = this.eLbhX59K;
            if (mY3jR != null && !mY3jR.eszJ2B0a(totalCaptureResult)) {
                return false;
            }
            this.eszJ2B0a.eLbhX59K(totalCaptureResult);
            return true;
        }
    }

    public CuakH3s9(LksRT6 lksRT6, androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ, androidx.camera.core.impl.DuA2vx duA2vx, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.eszJ2B0a = lksRT6;
        Integer num = (Integer) gMtmhHQ.eszJ2B0a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.dUI84 = num != null && num.intValue() == 2;
        this.ivfTYNl = executor;
        this.osx7Pl0E = scheduledExecutorService;
        this.zDWsfFRp = duA2vx;
        this.aXYSYCVY = new pahtxf.AliKj1I(duA2vx);
        this.eLbhX59K = pahtxf.W7Cnq5.eszJ2B0a(new Db8eU7XV(gMtmhHQ));
    }

    public static boolean ivfTYNl(int i10, TotalCaptureResult totalCaptureResult) {
        nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "isFlashRequired: flashMode = " + i10);
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return false;
                }
                if (i10 != 3) {
                    throw new AssertionError(i10);
                }
            }
            return true;
        }
        Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
        nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "isFlashRequired: aeState = " + num);
        return num != null && num.intValue() == 4;
    }

    public static kh5243.N1vNRFSd rjljd6i(long j10, ScheduledExecutorService scheduledExecutorService, LksRT6 lksRT6, XbU7b.MY3jR mY3jR) {
        return z4yzqcs.SFMiYa.rJCQt16(TimeUnit.NANOSECONDS.toMillis(j10), scheduledExecutorService, null, true, zPJpxWz(lksRT6, mY3jR));
    }

    public static boolean zDWsfFRp(TotalCaptureResult totalCaptureResult, boolean z10) {
        if (totalCaptureResult == null) {
            return false;
        }
        return androidx.camera.core.impl.PNhZ1c.eszJ2B0a(new w1kfa9.GU39Hcg(totalCaptureResult), z10);
    }

    public static kh5243.N1vNRFSd zPJpxWz(final LksRT6 lksRT6, XbU7b.MY3jR mY3jR) {
        final XbU7b xbU7b = new XbU7b(mY3jR);
        lksRT6.wtGiK9b(xbU7b);
        kh5243.N1vNRFSd n1vNRFSdELbhX59K = xbU7b.eLbhX59K();
        n1vNRFSdELbhX59K.yxejkub(new Runnable() { // from class: w1kfa9.B7egvu
            @Override // java.lang.Runnable
            public final void run() {
                lksRT6.gbFHS2(xbU7b);
            }
        }, lksRT6.eLbhX59K);
        return n1vNRFSdELbhX59K;
    }

    public LNd998w aXYSYCVY(int i10, int i11, int i12) {
        int i13;
        pahtxf.U080F u080f = new pahtxf.U080F(this.zDWsfFRp);
        LNd998w lNd998w = new LNd998w(this.oZ7qYn, this.ivfTYNl, this.osx7Pl0E, this.eszJ2B0a, this.dUI84, u080f);
        if (i10 == 0) {
            lNd998w.osx7Pl0E(new AAnYcst(this.eszJ2B0a));
        }
        if (i11 != 3) {
            if (this.eLbhX59K) {
                if (osx7Pl0E(i12)) {
                    i13 = i11;
                    lNd998w.osx7Pl0E(new GU39Hcg(this.eszJ2B0a, i13, this.ivfTYNl, this.osx7Pl0E, (this.aXYSYCVY.eszJ2B0a() || this.eszJ2B0a.htsFy()) ? false : true));
                } else {
                    i13 = i11;
                    lNd998w.osx7Pl0E(new MY3jR(this.eszJ2B0a, i13, u080f));
                }
            }
            nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "createPipeline: captureMode = " + i10 + ", flashMode = " + i13 + ", flashType = " + i12 + ", pipeline tasks = " + lNd998w.oZ7qYn);
            return lNd998w;
        }
        lNd998w.osx7Pl0E(new W7Cnq5(this.eszJ2B0a, this.ivfTYNl, this.osx7Pl0E, new pahtxf.PGzD6265(this.zDWsfFRp)));
        i13 = i11;
        nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "createPipeline: captureMode = " + i10 + ", flashMode = " + i13 + ", flashType = " + i12 + ", pipeline tasks = " + lNd998w.oZ7qYn);
        return lNd998w;
    }

    public void dUI84(int i10) {
        this.oZ7qYn = i10;
    }

    public l0cqwz.Bv3FS eLbhX59K(int i10, int i11, int i12) {
        return new RFQ3AA8(aXYSYCVY(i10, i11, i12), this.ivfTYNl, i11);
    }

    public kh5243.N1vNRFSd oZ7qYn(List list, int i10, int i11, int i12) {
        return z4yzqcs.SFMiYa.rtsRj(aXYSYCVY(i10, i11, i12).rjljd6i(list, i11));
    }

    public final boolean osx7Pl0E(int i10) {
        return this.aXYSYCVY.eszJ2B0a() || this.oZ7qYn == 3 || i10 == 1;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class W7Cnq5 implements N1vNRFSd {
        public static final long osx7Pl0E = TimeUnit.SECONDS.toNanos(2);
        public final Executor aXYSYCVY;
        public final ScheduledExecutorService eLbhX59K;
        public final LksRT6 eszJ2B0a;
        public final pahtxf.PGzD6265 ivfTYNl;
        public final nuw20tz.B7egvu.JQAVH zDWsfFRp;

        public W7Cnq5(LksRT6 lksRT6, Executor executor, ScheduledExecutorService scheduledExecutorService, pahtxf.PGzD6265 pGzD6265) {
            this.eszJ2B0a = lksRT6;
            this.aXYSYCVY = executor;
            this.eLbhX59K = scheduledExecutorService;
            this.ivfTYNl = pGzD6265;
            nuw20tz.B7egvu.JQAVH jqavhFIz14cTt = lksRT6.fIz14cTt();
            Objects.requireNonNull(jqavhFIz14cTt);
            this.zDWsfFRp = jqavhFIz14cTt;
        }

        public static /* synthetic */ kh5243.N1vNRFSd mTWLV(W7Cnq5 w7Cnq5, kh5243.N1vNRFSd n1vNRFSd, Object obj) {
            w7Cnq5.getClass();
            return z4yzqcs.SFMiYa.rJCQt16(TimeUnit.SECONDS.toMillis(3L), w7Cnq5.eLbhX59K, null, true, n1vNRFSd);
        }

        public static /* synthetic */ kh5243.N1vNRFSd oZ7qYn(final W7Cnq5 w7Cnq5, Void r10) {
            w7Cnq5.getClass();
            return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.ZIAa4n
                @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                    return CuakH3s9.W7Cnq5.q1ORKN(this.eszJ2B0a, mY3jR);
                }
            });
        }

        public static /* synthetic */ Object q1ORKN(W7Cnq5 w7Cnq5, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            if (!w7Cnq5.ivfTYNl.eszJ2B0a()) {
                mY3jR.eLbhX59K(null);
                return "EnableTorchInternal";
            }
            nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: enable torch");
            w7Cnq5.eszJ2B0a.z3luKc(2);
            mY3jR.eLbhX59K(null);
            return "EnableTorchInternal";
        }

        public static /* synthetic */ void qLLw0g(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: UI change applied");
            mY3jR.eLbhX59K(null);
        }

        public static /* synthetic */ Object uYRSwDm(AtomicReference atomicReference, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            atomicReference.set(new nuw20tz.B7egvu.Lx1jI() { // from class: w1kfa9.OhhnIqrf
                @Override // nuw20tz.B7egvu.Lx1jI
                public final void onCompleted() {
                    CuakH3s9.W7Cnq5.qLLw0g(mY3jR);
                }
            });
            return "OnScreenFlashUiApplied";
        }

        public static /* synthetic */ void zDWsfFRp(W7Cnq5 w7Cnq5, AtomicReference atomicReference, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            w7Cnq5.getClass();
            nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: invoking applyScreenFlashUi");
            w7Cnq5.zDWsfFRp.eszJ2B0a(System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(3L), (nuw20tz.B7egvu.Lx1jI) atomicReference.get());
            mY3jR.eLbhX59K(null);
        }

        public static /* synthetic */ Object zPJpxWz(final W7Cnq5 w7Cnq5, final AtomicReference atomicReference, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            w7Cnq5.getClass();
            dqrdahh.MY3jR.zDWsfFRp().execute(new Runnable() { // from class: w1kfa9.FjjWA4N
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.W7Cnq5.zDWsfFRp(this.njNibPNp, atomicReference, mY3jR);
                }
            });
            return "OnScreenFlashStart";
        }

        @Override // w1kfa9.CuakH3s9.N1vNRFSd
        public boolean aXYSYCVY() {
            return false;
        }

        @Override // w1kfa9.CuakH3s9.N1vNRFSd
        public void eLbhX59K() {
            nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "ScreenFlashTask#postCapture");
            if (this.ivfTYNl.eszJ2B0a()) {
                this.eszJ2B0a.z3luKc(0);
            }
            this.eszJ2B0a.f4bPf().bsO5Vo(false).yxejkub(new Runnable() { // from class: w1kfa9.Wg91SLQ
                @Override // java.lang.Runnable
                public final void run() {
                    CuakH3s9.W7Cnq5.rjljd6i();
                }
            }, this.aXYSYCVY);
            this.eszJ2B0a.f4bPf().yxejkub(false, true);
            ScheduledExecutorService scheduledExecutorServiceZDWsfFRp = dqrdahh.MY3jR.zDWsfFRp();
            final nuw20tz.B7egvu.JQAVH jqavh = this.zDWsfFRp;
            Objects.requireNonNull(jqavh);
            scheduledExecutorServiceZDWsfFRp.execute(new Runnable() { // from class: w1kfa9.MCUSO
                @Override // java.lang.Runnable
                public final void run() {
                    jqavh.clear();
                }
            });
        }

        @Override // w1kfa9.CuakH3s9.N1vNRFSd
        public kh5243.N1vNRFSd eszJ2B0a(TotalCaptureResult totalCaptureResult) {
            nuw20tz.BcXKTU.eszJ2B0a("Camera2CapturePipeline", "ScreenFlashTask#preCapture");
            final AtomicReference atomicReference = new AtomicReference();
            final kh5243.N1vNRFSd n1vNRFSdEszJ2B0a = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.HUwff
                @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                    return CuakH3s9.W7Cnq5.uYRSwDm(atomicReference, mY3jR);
                }
            });
            return z4yzqcs.LNd998w.aXYSYCVY(androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.LzHtV
                @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                    return CuakH3s9.W7Cnq5.zPJpxWz(this.eszJ2B0a, atomicReference, mY3jR);
                }
            })).mTWLV(new z4yzqcs.MY3jR() { // from class: w1kfa9.ANa7XE
                @Override // z4yzqcs.MY3jR
                public final kh5243.N1vNRFSd apply(Object obj) {
                    return this.eszJ2B0a.eszJ2B0a.f4bPf().bsO5Vo(true);
                }
            }, this.aXYSYCVY).mTWLV(new z4yzqcs.MY3jR() { // from class: w1kfa9.CpUzy
                @Override // z4yzqcs.MY3jR
                public final kh5243.N1vNRFSd apply(Object obj) {
                    return CuakH3s9.W7Cnq5.oZ7qYn(this.eszJ2B0a, (Void) obj);
                }
            }, this.aXYSYCVY).mTWLV(new z4yzqcs.MY3jR() { // from class: w1kfa9.IvVqPzQ
                @Override // z4yzqcs.MY3jR
                public final kh5243.N1vNRFSd apply(Object obj) {
                    return CuakH3s9.W7Cnq5.mTWLV(this.eszJ2B0a, n1vNRFSdEszJ2B0a, obj);
                }
            }, this.aXYSYCVY).mTWLV(new z4yzqcs.MY3jR() { // from class: w1kfa9.IDClkQ0
                @Override // z4yzqcs.MY3jR
                public final kh5243.N1vNRFSd apply(Object obj) {
                    return this.eszJ2B0a.eszJ2B0a.f4bPf().sVizei();
                }
            }, this.aXYSYCVY).mTWLV(new z4yzqcs.MY3jR() { // from class: w1kfa9.PI2oT3rO
                @Override // z4yzqcs.MY3jR
                public final kh5243.N1vNRFSd apply(Object obj) {
                    CuakH3s9.W7Cnq5 w7Cnq5 = this.eszJ2B0a;
                    return CuakH3s9.rjljd6i(CuakH3s9.W7Cnq5.osx7Pl0E, w7Cnq5.eLbhX59K, w7Cnq5.eszJ2B0a, new CuakH3s9.XbU7b.MY3jR() { // from class: w1kfa9.Ctz0A
                        @Override // w1kfa9.CuakH3s9.XbU7b.MY3jR
                        public final boolean eszJ2B0a(TotalCaptureResult totalCaptureResult2) {
                            return CuakH3s9.zDWsfFRp(totalCaptureResult2, false);
                        }
                    });
                }
            }, this.aXYSYCVY).ivfTYNl(new cep38wc.MY3jR() { // from class: w1kfa9.IGmZk
                @Override // cep38wc.MY3jR
                public final Object apply(Object obj) {
                    return Boolean.FALSE;
                }
            }, dqrdahh.MY3jR.eszJ2B0a());
        }

        public static /* synthetic */ void rjljd6i() {
        }
    }
}
