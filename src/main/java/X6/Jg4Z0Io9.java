package X6;

import android.content.Context;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ArqY6z;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.ZIAa4n;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface Jg4Z0Io9 {
    public static final AAnYcst eszJ2B0a = AAnYcst.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final /* synthetic */ AAnYcst eszJ2B0a = new AAnYcst();

        public final Jg4Z0Io9 eszJ2B0a(Context context, p011a7.AAnYcst aAnYcst, p011a7.MY3jR cameraSpecification) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(aAnYcst, LwAUqfUpxBRxY.jrnQEXKzsVH);
            Intrinsics.checkNotNullParameter(cameraSpecification, "cameraSpecification");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return new MY3jR(applicationContext, aAnYcst, cameraSpecification);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Jg4Z0Io9 {
        public final Context aXYSYCVY;
        public final Lazy dUI84;
        public final p011a7.AAnYcst eLbhX59K;
        public final Lazy ivfTYNl;
        public final Lazy jAM6dcNA;
        public final Lazy mTWLV;
        public final ZIAa4n n84TFkA9;
        public final Lazy oZ7qYn;
        public final Lazy osx7Pl0E;
        public final Lazy oyaOvpOs;
        public final Lazy q1ORKN;
        public final Lazy qLLw0g;
        public final Lazy rJCQt16;
        public final Lazy rjljd6i;
        public final ExecutorService rtsRj;
        public final Lazy uTIfLNK0;
        public final Lazy uYRSwDm;
        public final Lazy yxejkub;
        public final p011a7.MY3jR zDWsfFRp;
        public final Lazy zPJpxWz;

        public MY3jR(Context context, p011a7.AAnYcst scannerSpecification, p011a7.MY3jR cameraSpecification) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(scannerSpecification, "scannerSpecification");
            Intrinsics.checkNotNullParameter(cameraSpecification, "cameraSpecification");
            this.aXYSYCVY = context;
            this.eLbhX59K = scannerSpecification;
            this.zDWsfFRp = cameraSpecification;
            this.ivfTYNl = LazyKt.lazy(new Function0() { // from class: X6.MY3jR
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.yiLiUsMh(this.njNibPNp);
                }
            });
            this.osx7Pl0E = LazyKt.lazy(new Function0() { // from class: X6.NUIvmoc
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.gOqrBax(this.njNibPNp);
                }
            });
            this.dUI84 = LazyKt.lazy(new Function0() { // from class: X6.O5Z56VT6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.eImdmIyv(this.njNibPNp);
                }
            });
            this.oZ7qYn = LazyKt.lazy(new Function0() { // from class: X6.AXWzg4r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.baBvqf(this.njNibPNp);
                }
            });
            this.rjljd6i = LazyKt.lazy(new Function0() { // from class: X6.JmXmcSi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.wtGiK9b(this.njNibPNp);
                }
            });
            this.zPJpxWz = LazyKt.lazy(new Function0() { // from class: X6.AAnYcst
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.nyeBEo(this.njNibPNp);
                }
            });
            this.qLLw0g = LazyKt.lazy(new Function0() { // from class: X6.RFQ3AA8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.gA0EO(this.njNibPNp);
                }
            });
            this.q1ORKN = LazyKt.lazy(new Function0() { // from class: X6.LNd998w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.jdF33N(this.njNibPNp);
                }
            });
            this.uTIfLNK0 = LazyKt.lazy(new Function0() { // from class: X6.N1vNRFSd
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.eTQUrp(this.njNibPNp);
                }
            });
            this.uYRSwDm = LazyKt.lazy(new Function0() { // from class: X6.XbU7b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.mK94T(this.njNibPNp);
                }
            });
            this.yxejkub = LazyKt.lazy(new Function0() { // from class: X6.Bv3FS
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.wZvYQ(this.njNibPNp);
                }
            });
            this.mTWLV = LazyKt.lazy(new Function0() { // from class: X6.SFMiYa
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.bzHsCEa(this.njNibPNp);
                }
            });
            this.rJCQt16 = LazyKt.lazy(new Function0() { // from class: X6.U080F
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.oFBLnx7(this.njNibPNp);
                }
            });
            this.jAM6dcNA = LazyKt.lazy(new Function0() { // from class: X6.VI3TfJlk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.htsFy(this.njNibPNp);
                }
            });
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(4, Q6.GU39Hcg.aXYSYCVY("MBarcodeScanner"));
            Intrinsics.checkNotNullExpressionValue(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
            this.rtsRj = executorServiceNewFixedThreadPool;
            this.oyaOvpOs = LazyKt.lazy(new Function0() { // from class: X6.Gyx10a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.zlPyDfl();
                }
            });
            this.n84TFkA9 = ArqY6z.eszJ2B0a(4, "SIAnalyzer");
        }

        public static final D0.LNd998w.AAnYcst akPTh9t(MY3jR mY3jR) {
            return new p041b7.AAnYcst(mY3jR.myMyVU().eszJ2B0a(), mY3jR.eszJ2B0a(), mY3jR.jNLC3lHE());
        }

        public static final com.paytm.scanosaur.analyzer.AAnYcst baBvqf(MY3jR mY3jR) {
            return new com.paytm.scanosaur.analyzer.AAnYcst(mY3jR.z3luKc(), mY3jR.n84TFkA9);
        }

        public static final com.paytm.scanosaur.scanner.barcode.mlkit.MY3jR bzHsCEa(MY3jR mY3jR) {
            return new com.paytm.scanosaur.scanner.barcode.mlkit.MY3jR(mY3jR.sVizei());
        }

        public static final com.paytm.scanosaur.scanner.barcode.MY3jR dhljW(MY3jR mY3jR) {
            return mY3jR.eLbhX59K();
        }

        public static final Set eImdmIyv(MY3jR mY3jR) {
            return SetsKt.setOf((Object[]) new com.paytm.scanosaur.analyzer.MY3jR[]{mY3jR.ydGaB1bU(), mY3jR.aNB31q()});
        }

        public static final W6.MY3jR.C0218MY3jR eTQUrp(MY3jR mY3jR) {
            return new W6.MY3jR.C0218MY3jR(mY3jR.myMyVU(), mY3jR.f4bPf());
        }

        public static final com.paytm.scannerx.usecase.N1vNRFSd fk0tr(MY3jR mY3jR) {
            return com.paytm.scannerx.usecase.HicDZW.eszJ2B0a(mY3jR.sgXstV());
        }

        public static final com.paytm.scanosaur.scanner.MY3jR gA0EO(final MY3jR mY3jR) {
            return new com.paytm.scanosaur.scanner.MY3jR(mY3jR.d3penA(), mY3jR.eszJ2B0a(), new p134eb.MY3jR() { // from class: X6.HicDZW
                @Override // p134eb.MY3jR
                public final Object get() {
                    return Jg4Z0Io9.MY3jR.fk0tr(this.aXYSYCVY);
                }
            }, mY3jR.rrOpSI(), mY3jR.sVizei(), mY3jR.fIz14cTt(), mY3jR.egsKh(), mY3jR.ydGaB1bU(), UjGBKKw.gbFHS2(Q5YIo.aXYSYCVY(), 16, null, 2, null));
        }

        public static final com.paytm.scanosaur.analyzer.light.MY3jR gOqrBax(MY3jR mY3jR) {
            return new com.paytm.scanosaur.analyzer.light.MY3jR(mY3jR.fIz14cTt().zDWsfFRp().eLbhX59K(), mY3jR.fIz14cTt().zDWsfFRp().zDWsfFRp());
        }

        public static final com.paytm.scanosaur.scanner.barcode.AAnYcst htsFy(final MY3jR mY3jR) {
            return new com.paytm.scanosaur.scanner.barcode.AAnYcst(mY3jR.fIz14cTt().eLbhX59K(), new p134eb.MY3jR() { // from class: X6.W7Cnq5
                @Override // p134eb.MY3jR
                public final Object get() {
                    return Jg4Z0Io9.MY3jR.dhljW(this.aXYSYCVY);
                }
            }, new p134eb.MY3jR() { // from class: X6.GU39Hcg
                @Override // p134eb.MY3jR
                public final Object get() {
                    return Jg4Z0Io9.MY3jR.pXVfQS(this.aXYSYCVY);
                }
            }, Q5YIo.eszJ2B0a());
        }

        public static final c7.AAnYcst.MY3jR jdF33N(MY3jR mY3jR) {
            return new c7.AAnYcst.MY3jR(mY3jR.sgXstV());
        }

        public static final R6.MY3jR kOOHmYh(MY3jR mY3jR) {
            return mY3jR.aXYSYCVY().q1ORKN();
        }

        public static final com.paytm.scannerx.usecase.MY3jR mK94T(MY3jR mY3jR) {
            return com.paytm.scannerx.usecase.LNd998w.eszJ2B0a(mY3jR.fIz14cTt().zDWsfFRp(), new com.paytm.scannerx.analyzer.sensor.MY3jR(mY3jR.sgXstV()), mY3jR.aNB31q());
        }

        public static final com.paytm.scanosaur.camera.core.LNd998w nyeBEo(MY3jR mY3jR) {
            return new com.paytm.scanosaur.camera.core.LNd998w(mY3jR.eszJ2B0a());
        }

        public static final com.paytm.scanosaur.scanner.barcode.zxing.MY3jR oFBLnx7(MY3jR mY3jR) {
            return new com.paytm.scanosaur.scanner.barcode.zxing.MY3jR((UjGBKKw) mY3jR.oyaOvpOs.getValue(), null, 2, 0 == true ? 1 : 0);
        }

        public static final com.paytm.scannerx.usecase.JQAVH oqgjooY(MY3jR mY3jR) {
            return com.paytm.scannerx.usecase.VVpVRy.eszJ2B0a(mY3jR.sgXstV());
        }

        public static final com.paytm.scanosaur.scanner.barcode.MY3jR pXVfQS(MY3jR mY3jR) {
            return mY3jR.hOK23P5();
        }

        public static final com.paytm.scannerx.scan.barcode.MY3jR wZvYQ(final MY3jR mY3jR) {
            return new com.paytm.scannerx.scan.barcode.MY3jR(new K6.AAnYcst(mY3jR.rtsRj, mY3jR.fIz14cTt().aXYSYCVY(), new Function0() { // from class: X6.JQAVH
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.akPTh9t(this.njNibPNp);
                }
            }, new Function0() { // from class: X6.Lx1jI
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Jg4Z0Io9.MY3jR.oqgjooY(this.njNibPNp);
                }
            }));
        }

        public static final com.paytm.scanosaur.camera.core.RFQ3AA8 wtGiK9b(MY3jR mY3jR) {
            return new com.paytm.scanosaur.camera.core.RFQ3AA8(mY3jR.sgXstV(), mY3jR.ceTXybVl(), com.paytm.scanosaur.camera.core.RFQ3AA8.sMxPLer.eszJ2B0a());
        }

        public static final com.paytm.scanosaur.analyzer.barcode.MY3jR yiLiUsMh(MY3jR mY3jR) {
            return new com.paytm.scanosaur.analyzer.barcode.MY3jR(mY3jR.m7KrVcu());
        }

        public static final ZIAa4n zlPyDfl() {
            return ArqY6z.eszJ2B0a(4, "ZBarcodeScanner");
        }

        public final com.paytm.scanosaur.analyzer.light.MY3jR aNB31q() {
            return (com.paytm.scanosaur.analyzer.light.MY3jR) this.osx7Pl0E.getValue();
        }

        @Override // X6.Jg4Z0Io9
        public com.paytm.scanosaur.scanner.MY3jR aXYSYCVY() {
            return (com.paytm.scanosaur.scanner.MY3jR) this.qLLw0g.getValue();
        }

        public final W6.MY3jR.C0218MY3jR ceTXybVl() {
            return (W6.MY3jR.C0218MY3jR) this.uTIfLNK0.getValue();
        }

        public final com.paytm.scanosaur.camera.core.LNd998w d3penA() {
            return (com.paytm.scanosaur.camera.core.LNd998w) this.zPJpxWz.getValue();
        }

        @Override // X6.Jg4Z0Io9
        public com.paytm.scanosaur.scanner.barcode.mlkit.MY3jR eLbhX59K() {
            return (com.paytm.scanosaur.scanner.barcode.mlkit.MY3jR) this.mTWLV.getValue();
        }

        public final com.paytm.scannerx.usecase.MY3jR egsKh() {
            return (com.paytm.scannerx.usecase.MY3jR) this.uYRSwDm.getValue();
        }

        @Override // X6.Jg4Z0Io9
        public com.paytm.scanosaur.camera.core.RFQ3AA8 eszJ2B0a() {
            return (com.paytm.scanosaur.camera.core.RFQ3AA8) this.rjljd6i.getValue();
        }

        public final c7.AAnYcst.MY3jR f4bPf() {
            return (c7.AAnYcst.MY3jR) this.q1ORKN.getValue();
        }

        public p011a7.AAnYcst fIz14cTt() {
            return this.eLbhX59K;
        }

        public final com.paytm.scanosaur.scanner.barcode.zxing.MY3jR hOK23P5() {
            return (com.paytm.scanosaur.scanner.barcode.zxing.MY3jR) this.rJCQt16.getValue();
        }

        public final p134eb.MY3jR jNLC3lHE() {
            return new p134eb.MY3jR() { // from class: X6.VVpVRy
                @Override // p134eb.MY3jR
                public final Object get() {
                    return Jg4Z0Io9.MY3jR.kOOHmYh(this.aXYSYCVY);
                }
            };
        }

        public final com.paytm.scanosaur.scanner.barcode.AAnYcst m7KrVcu() {
            return (com.paytm.scanosaur.scanner.barcode.AAnYcst) this.jAM6dcNA.getValue();
        }

        public p011a7.MY3jR myMyVU() {
            return this.zDWsfFRp;
        }

        public final com.paytm.scanosaur.analyzer.AAnYcst rrOpSI() {
            return (com.paytm.scanosaur.analyzer.AAnYcst) this.oZ7qYn.getValue();
        }

        public final com.paytm.scannerx.scan.barcode.MY3jR sVizei() {
            return (com.paytm.scannerx.scan.barcode.MY3jR) this.yxejkub.getValue();
        }

        public Context sgXstV() {
            return this.aXYSYCVY;
        }

        public final com.paytm.scanosaur.analyzer.barcode.MY3jR ydGaB1bU() {
            return (com.paytm.scanosaur.analyzer.barcode.MY3jR) this.ivfTYNl.getValue();
        }

        public final Set z3luKc() {
            return (Set) this.dUI84.getValue();
        }
    }

    com.paytm.scanosaur.scanner.MY3jR aXYSYCVY();

    com.paytm.scanosaur.scanner.barcode.mlkit.MY3jR eLbhX59K();

    com.paytm.scanosaur.camera.core.RFQ3AA8 eszJ2B0a();
}
