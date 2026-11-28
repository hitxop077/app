package w1kfa9;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class SSStvurU extends NkLCk.RFQ3AA8 implements NkLCk, NkLCk.MY3jR {
    public final JnxaAci aXYSYCVY;
    public androidx.camera.camera2.internal.compat.HicDZW dUI84;
    public final Handler eLbhX59K;
    public final ScheduledExecutorService ivfTYNl;
    public kh5243.N1vNRFSd oZ7qYn;
    public NkLCk.RFQ3AA8 osx7Pl0E;
    public androidx.concurrent.futures.RFQ3AA8.MY3jR rjljd6i;
    public final Executor zDWsfFRp;
    public kh5243.N1vNRFSd zPJpxWz;
    public final Object eszJ2B0a = new Object();
    public List qLLw0g = null;
    public boolean q1ORKN = false;
    public boolean uTIfLNK0 = false;
    public boolean uYRSwDm = false;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends CameraCaptureSession.StateCallback {
        public AAnYcst() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(CameraCaptureSession cameraCaptureSession) {
            SSStvurU.this.jdF33N(cameraCaptureSession);
            SSStvurU sSStvurU = SSStvurU.this;
            sSStvurU.rJCQt16(sSStvurU);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
            SSStvurU.this.jdF33N(cameraCaptureSession);
            SSStvurU sSStvurU = SSStvurU.this;
            sSStvurU.jAM6dcNA(sSStvurU);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            SSStvurU.this.jdF33N(cameraCaptureSession);
            SSStvurU sSStvurU = SSStvurU.this;
            sSStvurU.rtsRj(sSStvurU);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR;
            try {
                SSStvurU.this.jdF33N(cameraCaptureSession);
                SSStvurU sSStvurU = SSStvurU.this;
                sSStvurU.oyaOvpOs(sSStvurU);
                synchronized (SSStvurU.this.eszJ2B0a) {
                    wodoxfe.HicDZW.oZ7qYn(SSStvurU.this.rjljd6i, "OpenCaptureSession completer should not null");
                    SSStvurU sSStvurU2 = SSStvurU.this;
                    mY3jR = sSStvurU2.rjljd6i;
                    sSStvurU2.rjljd6i = null;
                }
            } finally {
                synchronized (SSStvurU.this.eszJ2B0a) {
                    wodoxfe.HicDZW.oZ7qYn(SSStvurU.this.rjljd6i, "OpenCaptureSession completer should not null");
                    SSStvurU sSStvurU3 = SSStvurU.this;
                    mY3jR = sSStvurU3.rjljd6i;
                    sSStvurU3.rjljd6i = null;
                    mY3jR.osx7Pl0E(new IllegalStateException("onConfigureFailed"));
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR;
            try {
                SSStvurU.this.jdF33N(cameraCaptureSession);
                SSStvurU sSStvurU = SSStvurU.this;
                sSStvurU.n84TFkA9(sSStvurU);
                synchronized (SSStvurU.this.eszJ2B0a) {
                    wodoxfe.HicDZW.oZ7qYn(SSStvurU.this.rjljd6i, "OpenCaptureSession completer should not null");
                    SSStvurU sSStvurU2 = SSStvurU.this;
                    mY3jR = sSStvurU2.rjljd6i;
                    sSStvurU2.rjljd6i = null;
                }
            } finally {
                synchronized (SSStvurU.this.eszJ2B0a) {
                    wodoxfe.HicDZW.oZ7qYn(SSStvurU.this.rjljd6i, "OpenCaptureSession completer should not null");
                    SSStvurU sSStvurU3 = SSStvurU.this;
                    mY3jR = sSStvurU3.rjljd6i;
                    sSStvurU3.rjljd6i = null;
                    mY3jR.eLbhX59K(null);
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(CameraCaptureSession cameraCaptureSession) {
            SSStvurU.this.jdF33N(cameraCaptureSession);
            SSStvurU sSStvurU = SSStvurU.this;
            sSStvurU.bsO5Vo(sSStvurU);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
            SSStvurU.this.jdF33N(cameraCaptureSession);
            SSStvurU sSStvurU = SSStvurU.this;
            sSStvurU.c1pvtY(sSStvurU, surface);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public static List eszJ2B0a(CameraConstrainedHighSpeedCaptureSession cameraConstrainedHighSpeedCaptureSession, CaptureRequest captureRequest) {
            return cameraConstrainedHighSpeedCaptureSession.createHighSpeedRequestList(captureRequest);
        }
    }

    public SSStvurU(JnxaAci jnxaAci, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.aXYSYCVY = jnxaAci;
        this.eLbhX59K = handler;
        this.zDWsfFRp = executor;
        this.ivfTYNl = scheduledExecutorService;
    }

    public static /* synthetic */ void eImdmIyv(SSStvurU sSStvurU, NkLCk nkLCk) {
        sSStvurU.aXYSYCVY.dUI84(sSStvurU);
        sSStvurU.wtGiK9b(nkLCk);
        if (sSStvurU.dUI84 != null) {
            Objects.requireNonNull(sSStvurU.osx7Pl0E);
            sSStvurU.osx7Pl0E.rtsRj(nkLCk);
            return;
        }
        nuw20tz.BcXKTU.q1ORKN("SyncCaptureSessionBase", "[" + sSStvurU + "] Cannot call onClosed() when the CameraCaptureSession is not correctly configured.");
    }

    public static /* synthetic */ void eTQUrp(SSStvurU sSStvurU, NkLCk nkLCk) {
        Objects.requireNonNull(sSStvurU.osx7Pl0E);
        sSStvurU.osx7Pl0E.wtGiK9b(nkLCk);
    }

    public static /* synthetic */ Object mK94T(SSStvurU sSStvurU, List list, androidx.camera.camera2.internal.compat.ZKBAd zKBAd, n31mu2.VI3TfJlk vI3TfJlk, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        String str;
        synchronized (sSStvurU.eszJ2B0a) {
            sSStvurU.gA0EO(list);
            wodoxfe.HicDZW.zPJpxWz(sSStvurU.rjljd6i == null, "The openCaptureSessionCompleter can only set once!");
            sSStvurU.rjljd6i = mY3jR;
            zKBAd.eszJ2B0a(vI3TfJlk);
            str = "openCaptureSession[session=" + sSStvurU + "]";
        }
        return str;
    }

    public static /* synthetic */ kh5243.N1vNRFSd nyeBEo(SSStvurU sSStvurU, List list, List list2) {
        sSStvurU.getClass();
        nuw20tz.BcXKTU.eszJ2B0a("SyncCaptureSessionBase", "[" + sSStvurU + "] getSurface done with results: " + list2);
        if (list2.isEmpty()) {
            return z4yzqcs.SFMiYa.uYRSwDm(new IllegalArgumentException("Unable to open capture session without surfaces"));
        }
        return list2.contains(null) ? z4yzqcs.SFMiYa.uYRSwDm(new androidx.camera.core.impl.BcXKTU.MY3jR("Surface closed", (androidx.camera.core.impl.BcXKTU) list.get(list2.indexOf(null)))) : z4yzqcs.SFMiYa.mTWLV(list2);
    }

    @Override // w1kfa9.NkLCk.MY3jR
    public n31mu2.VI3TfJlk aXYSYCVY(int i10, List list, NkLCk.RFQ3AA8 rfq3aa8) {
        this.osx7Pl0E = rfq3aa8;
        return new n31mu2.VI3TfJlk(i10, list, eszJ2B0a(), new AAnYcst());
    }

    @Override // w1kfa9.NkLCk.RFQ3AA8
    public void bsO5Vo(NkLCk nkLCk) {
        Objects.requireNonNull(this.osx7Pl0E);
        this.osx7Pl0E.bsO5Vo(nkLCk);
    }

    @Override // w1kfa9.NkLCk.RFQ3AA8
    public void c1pvtY(NkLCk nkLCk, Surface surface) {
        Objects.requireNonNull(this.osx7Pl0E);
        this.osx7Pl0E.c1pvtY(nkLCk, surface);
    }

    public void close() {
        wodoxfe.HicDZW.oZ7qYn(this.dUI84, "Need to call openCaptureSession before using this API.");
        this.aXYSYCVY.oZ7qYn(this);
        this.dUI84.zDWsfFRp().close();
        eszJ2B0a().execute(new Runnable() { // from class: w1kfa9.Xz7dCg
            @Override // java.lang.Runnable
            public final void run() {
                SSStvurU sSStvurU = this.njNibPNp;
                sSStvurU.wtGiK9b(sSStvurU);
            }
        });
    }

    @Override // w1kfa9.NkLCk
    public int dUI84(List list, CameraCaptureSession.CaptureCallback captureCallback) {
        wodoxfe.HicDZW.oZ7qYn(this.dUI84, "Need to call openCaptureSession before using this API.");
        return this.dUI84.aXYSYCVY(list, eszJ2B0a(), captureCallback);
    }

    @Override // w1kfa9.NkLCk.MY3jR
    public Executor eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public boolean fk0tr() {
        boolean z10;
        synchronized (this.eszJ2B0a) {
            z10 = this.oZ7qYn != null;
        }
        return z10;
    }

    public void gA0EO(List list) {
        synchronized (this.eszJ2B0a) {
            z3luKc();
            androidx.camera.core.impl.ZIAa4n.zDWsfFRp(list);
            this.qLLw0g = list;
        }
    }

    @Override // w1kfa9.NkLCk
    public void ivfTYNl() {
        wodoxfe.HicDZW.oZ7qYn(this.dUI84, "Need to call openCaptureSession before using this API.");
        this.dUI84.zDWsfFRp().abortCaptures();
    }

    @Override // w1kfa9.NkLCk.RFQ3AA8
    public void jAM6dcNA(NkLCk nkLCk) {
        Objects.requireNonNull(this.osx7Pl0E);
        this.osx7Pl0E.jAM6dcNA(nkLCk);
    }

    public void jdF33N(CameraCaptureSession cameraCaptureSession) {
        if (this.dUI84 == null) {
            this.dUI84 = androidx.camera.camera2.internal.compat.HicDZW.ivfTYNl(cameraCaptureSession, this.eLbhX59K);
        }
    }

    public kh5243.N1vNRFSd mTWLV(CameraDevice cameraDevice, final n31mu2.VI3TfJlk vI3TfJlk, final List list) {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.uTIfLNK0) {
                    return z4yzqcs.SFMiYa.uYRSwDm(new CancellationException("Opener is disabled"));
                }
                this.aXYSYCVY.qLLw0g(this);
                final androidx.camera.camera2.internal.compat.ZKBAd zKBAdAXYSYCVY = androidx.camera.camera2.internal.compat.ZKBAd.aXYSYCVY(cameraDevice, this.eLbhX59K);
                kh5243.N1vNRFSd n1vNRFSdEszJ2B0a = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.O4dWSEah
                    @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                    public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                        return SSStvurU.mK94T(this.eszJ2B0a, list, zKBAdAXYSYCVY, vI3TfJlk, mY3jR);
                    }
                });
                this.oZ7qYn = n1vNRFSdEszJ2B0a;
                z4yzqcs.SFMiYa.zPJpxWz(n1vNRFSdEszJ2B0a, new MY3jR(), dqrdahh.MY3jR.eszJ2B0a());
                return z4yzqcs.SFMiYa.rtsRj(this.oZ7qYn);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // w1kfa9.NkLCk.RFQ3AA8
    public void n84TFkA9(NkLCk nkLCk) {
        Objects.requireNonNull(this.osx7Pl0E);
        this.aXYSYCVY.zPJpxWz(this);
        this.osx7Pl0E.n84TFkA9(nkLCk);
    }

    public int oZ7qYn(List list, CameraCaptureSession.CaptureCallback captureCallback) {
        wodoxfe.HicDZW.oZ7qYn(this.dUI84, "Need to call openCaptureSession before using this API.");
        return this.dUI84.eszJ2B0a(list, eszJ2B0a(), captureCallback);
    }

    @Override // w1kfa9.NkLCk
    public CameraDevice osx7Pl0E() {
        wodoxfe.HicDZW.dUI84(this.dUI84);
        return this.dUI84.zDWsfFRp().getDevice();
    }

    @Override // w1kfa9.NkLCk.RFQ3AA8
    public void oyaOvpOs(NkLCk nkLCk) {
        Objects.requireNonNull(this.osx7Pl0E);
        q1ORKN();
        this.aXYSYCVY.rjljd6i(this);
        this.osx7Pl0E.oyaOvpOs(nkLCk);
    }

    public void q1ORKN() {
        z3luKc();
    }

    @Override // w1kfa9.NkLCk.RFQ3AA8
    public void rJCQt16(NkLCk nkLCk) {
        Objects.requireNonNull(this.osx7Pl0E);
        this.osx7Pl0E.rJCQt16(nkLCk);
    }

    @Override // w1kfa9.NkLCk
    public androidx.camera.camera2.internal.compat.HicDZW rjljd6i() {
        wodoxfe.HicDZW.dUI84(this.dUI84);
        return this.dUI84;
    }

    @Override // w1kfa9.NkLCk.RFQ3AA8
    public void rtsRj(final NkLCk nkLCk) {
        kh5243.N1vNRFSd n1vNRFSd;
        synchronized (this.eszJ2B0a) {
            try {
                if (this.q1ORKN) {
                    n1vNRFSd = null;
                } else {
                    this.q1ORKN = true;
                    wodoxfe.HicDZW.oZ7qYn(this.oZ7qYn, "Need to call openCaptureSession before using this API.");
                    n1vNRFSd = this.oZ7qYn;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        q1ORKN();
        if (n1vNRFSd != null) {
            n1vNRFSd.yxejkub(new Runnable() { // from class: w1kfa9.T7aDR
                @Override // java.lang.Runnable
                public final void run() {
                    SSStvurU.eImdmIyv(this.njNibPNp, nkLCk);
                }
            }, dqrdahh.MY3jR.eszJ2B0a());
        }
    }

    @Override // w1kfa9.NkLCk.RFQ3AA8
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public void wtGiK9b(final NkLCk nkLCk) {
        kh5243.N1vNRFSd n1vNRFSd;
        synchronized (this.eszJ2B0a) {
            try {
                if (this.uYRSwDm) {
                    n1vNRFSd = null;
                } else {
                    this.uYRSwDm = true;
                    wodoxfe.HicDZW.oZ7qYn(this.oZ7qYn, "Need to call openCaptureSession before using this API.");
                    n1vNRFSd = this.oZ7qYn;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (n1vNRFSd != null) {
            n1vNRFSd.yxejkub(new Runnable() { // from class: w1kfa9.XlD7V
                @Override // java.lang.Runnable
                public final void run() {
                    SSStvurU.eTQUrp(this.njNibPNp, nkLCk);
                }
            }, dqrdahh.MY3jR.eszJ2B0a());
        }
    }

    public boolean stop() {
        boolean z10;
        kh5243.N1vNRFSd n1vNRFSd = null;
        try {
            synchronized (this.eszJ2B0a) {
                try {
                    if (!this.uTIfLNK0) {
                        kh5243.N1vNRFSd n1vNRFSd2 = this.zPJpxWz;
                        n1vNRFSd = n1vNRFSd2 != null ? n1vNRFSd2 : null;
                        this.uTIfLNK0 = true;
                    }
                    z10 = !fk0tr();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (n1vNRFSd != null) {
                n1vNRFSd.cancel(true);
            }
            return z10;
        } catch (Throwable th3) {
            if (n1vNRFSd != null) {
                n1vNRFSd.cancel(true);
            }
            throw th3;
        }
    }

    public int uTIfLNK0(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        wodoxfe.HicDZW.oZ7qYn(this.dUI84, "Need to call openCaptureSession before using this API.");
        return this.dUI84.eLbhX59K(captureRequest, eszJ2B0a(), captureCallback);
    }

    @Override // w1kfa9.NkLCk
    public List uYRSwDm(CaptureRequest captureRequest) {
        CameraCaptureSession cameraCaptureSessionZDWsfFRp = ((androidx.camera.camera2.internal.compat.HicDZW) wodoxfe.HicDZW.dUI84(this.dUI84)).zDWsfFRp();
        return cameraCaptureSessionZDWsfFRp instanceof CameraConstrainedHighSpeedCaptureSession ? RFQ3AA8.eszJ2B0a((CameraConstrainedHighSpeedCaptureSession) cameraCaptureSessionZDWsfFRp, captureRequest) : Collections.EMPTY_LIST;
    }

    public kh5243.N1vNRFSd yxejkub(final List list, long j10) {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.uTIfLNK0) {
                    return z4yzqcs.SFMiYa.uYRSwDm(new CancellationException("Opener is disabled"));
                }
                z4yzqcs.LNd998w lNd998wMTWLV = z4yzqcs.LNd998w.aXYSYCVY(androidx.camera.core.impl.ZIAa4n.ivfTYNl(list, false, j10, eszJ2B0a(), this.ivfTYNl)).mTWLV(new z4yzqcs.MY3jR() { // from class: w1kfa9.Acgsei
                    @Override // z4yzqcs.MY3jR
                    public final kh5243.N1vNRFSd apply(Object obj) {
                        return SSStvurU.nyeBEo(this.eszJ2B0a, list, (List) obj);
                    }
                }, eszJ2B0a());
                this.zPJpxWz = lNd998wMTWLV;
                return z4yzqcs.SFMiYa.rtsRj(lNd998wMTWLV);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void z3luKc() {
        synchronized (this.eszJ2B0a) {
            try {
                List list = this.qLLw0g;
                if (list != null) {
                    androidx.camera.core.impl.ZIAa4n.eLbhX59K(list);
                    this.qLLw0g = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // w1kfa9.NkLCk
    public void zPJpxWz() throws CameraAccessException {
        wodoxfe.HicDZW.oZ7qYn(this.dUI84, "Need to call openCaptureSession before using this API.");
        this.dUI84.zDWsfFRp().stopRepeating();
    }

    @Override // w1kfa9.NkLCk
    public NkLCk.RFQ3AA8 eLbhX59K() {
        return this;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements z4yzqcs.RFQ3AA8 {
        public MY3jR() {
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            SSStvurU.this.q1ORKN();
            SSStvurU sSStvurU = SSStvurU.this;
            sSStvurU.aXYSYCVY.rjljd6i(sSStvurU);
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }

    public void zDWsfFRp(int i10) {
    }
}
