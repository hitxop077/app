package w1kfa9;

import Oa.zP.COsHXoE;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.media.CamcorderProfile;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class Kuh1mAB7 implements androidx.camera.core.impl.QChIE25g {
    public final nuw20tz.ZKBAd aunfN;
    public S9Hj6Bxi bBHqyf;
    public final boolean c7YX1WU9;
    public kh5243.N1vNRFSd cOkM2;
    public int ca3iT;
    public final JQAVH dNE3s;
    public boolean egwiL;
    public final androidx.camera.core.impl.CadWAic fdmP9GD;
    public final Object gWHlGdCk;
    public final Executor gmzPK;
    public final androidx.camera.core.impl.DrXCNOo9 gzG2nSGx;
    public ZzUok5 hPPIn;
    public final VX4rr i2VlO;
    public final O4Wup9pT iAc5tE;
    public boolean jac3rpKK;
    public final androidx.camera.camera2.internal.compat.GMtmhHQ jjhZYMmG;
    public final XbU7b kEFka3;
    public final JYfojWs kTQyJgB;
    public int lw3QOa;
    public final boolean lxTJQA;
    public boolean mmRtg;
    public final ctc37xy.MY3jR nhkrxQ;
    public final androidx.camera.core.impl.IWF8xU2q njNibPNp;
    public final LksRT6 pz7TsV;
    public final N1vNRFSd qLTwSRg;
    public final GU39Hcg qfNLGfG;
    public androidx.camera.core.impl.GMtmhHQ rNBr2J6;
    public androidx.concurrent.futures.RFQ3AA8.MY3jR sRtu3PUY;
    public final JnxaAci tEbMphw;
    public final Set tsE7SX;
    public boolean unpHX;
    public final androidx.camera.camera2.internal.compat.CWlPQz9u vo5p9AUA;
    public final QeEV5ji vskcqLTQ;
    public final NkLCk.AAnYcst vzUOf;
    public final n31mu2.XbU7b xDFeab8G;
    public volatile HicDZW xINpNt2d = HicDZW.INITIALIZED;
    public final AtomicInteger xnFvJEz;
    public final Map ytgMq;
    public final ScheduledExecutorService zYD7SXW6;
    public CameraDevice zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class AAnYcst extends CameraDevice.StateCallback {
        public final /* synthetic */ androidx.concurrent.futures.RFQ3AA8.MY3jR eszJ2B0a;

        public AAnYcst(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            Kuh1mAB7.this.wZvYQ("openCameraConfigAndClose camera closed");
            this.eszJ2B0a.eLbhX59K(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            Kuh1mAB7.this.wZvYQ("openCameraConfigAndClose camera disconnected");
            this.eszJ2B0a.eLbhX59K(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            Kuh1mAB7.this.wZvYQ("openCameraConfigAndClose camera error " + i10);
            this.eszJ2B0a.eLbhX59K(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice cameraDevice) {
            Kuh1mAB7.this.wZvYQ("openCameraConfigAndClose camera opened");
            kh5243.N1vNRFSd n1vNRFSdBzHsCEa = Kuh1mAB7.this.bzHsCEa(cameraDevice);
            Objects.requireNonNull(cameraDevice);
            n1vNRFSdBzHsCEa.yxejkub(new Runnable() { // from class: w1kfa9.ECK8f
                @Override // java.lang.Runnable
                public final void run() {
                    cameraDevice.close();
                }
            }, Kuh1mAB7.this.gmzPK);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public enum HicDZW {
        RELEASED,
        RELEASING,
        INITIALIZED,
        PENDING_OPEN,
        OPENING_WITH_ERROR,
        CLOSING,
        REOPENING_QUIRK,
        REOPENING,
        OPENING,
        OPENED,
        CONFIGURED
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public final class JQAVH extends CameraDevice.StateCallback {
        public final ScheduledExecutorService aXYSYCVY;
        public AAnYcst eLbhX59K;
        public final Executor eszJ2B0a;
        public final MY3jR ivfTYNl;
        public ScheduledFuture zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes7.dex */
        public class AAnYcst implements Runnable {
            public Executor njNibPNp;
            public boolean vo5p9AUA = false;

            public AAnYcst(Executor executor) {
                this.njNibPNp = executor;
            }

            public static /* synthetic */ void eszJ2B0a(AAnYcst aAnYcst) {
                if (aAnYcst.vo5p9AUA) {
                    return;
                }
                wodoxfe.HicDZW.rjljd6i(Kuh1mAB7.this.xINpNt2d == HicDZW.REOPENING || Kuh1mAB7.this.xINpNt2d == HicDZW.REOPENING_QUIRK);
                if (JQAVH.this.osx7Pl0E()) {
                    Kuh1mAB7.this.cSo0B(true);
                } else {
                    Kuh1mAB7.this.bJd1xA(true);
                }
            }

            public void aXYSYCVY() {
                this.vo5p9AUA = true;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.njNibPNp.execute(new Runnable() { // from class: w1kfa9.AL02fFI
                    @Override // java.lang.Runnable
                    public final void run() {
                        Kuh1mAB7.JQAVH.AAnYcst.eszJ2B0a(this.njNibPNp);
                    }
                });
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR {
            public long aXYSYCVY = -1;
            public final long eszJ2B0a;

            public MY3jR(long j10) {
                this.eszJ2B0a = j10;
            }

            public long aXYSYCVY() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (this.aXYSYCVY == -1) {
                    this.aXYSYCVY = jUptimeMillis;
                }
                return jUptimeMillis - this.aXYSYCVY;
            }

            public int eLbhX59K() {
                if (!JQAVH.this.osx7Pl0E()) {
                    return 700;
                }
                long jAXYSYCVY = aXYSYCVY();
                if (jAXYSYCVY <= 120000) {
                    return 1000;
                }
                return jAXYSYCVY <= 300000 ? 2000 : 4000;
            }

            public boolean eszJ2B0a() {
                if (aXYSYCVY() < zDWsfFRp()) {
                    return true;
                }
                ivfTYNl();
                return false;
            }

            public void ivfTYNl() {
                this.aXYSYCVY = -1L;
            }

            public int zDWsfFRp() {
                if (!JQAVH.this.osx7Pl0E()) {
                    long j10 = this.eszJ2B0a;
                    return j10 > 0 ? Math.min((int) j10, ModuleDescriptor.MODULE_VERSION) : ModuleDescriptor.MODULE_VERSION;
                }
                long j11 = this.eszJ2B0a;
                if (j11 > 0) {
                    return Math.min((int) j11, 1800000);
                }
                return 1800000;
            }
        }

        public JQAVH(Executor executor, ScheduledExecutorService scheduledExecutorService, long j10) {
            this.eszJ2B0a = executor;
            this.aXYSYCVY = scheduledExecutorService;
            this.ivfTYNl = new MY3jR(j10);
        }

        public final void aXYSYCVY(CameraDevice cameraDevice, int i10) {
            wodoxfe.HicDZW.zPJpxWz(Kuh1mAB7.this.xINpNt2d == HicDZW.OPENING || Kuh1mAB7.this.xINpNt2d == HicDZW.OPENED || Kuh1mAB7.this.xINpNt2d == HicDZW.CONFIGURED || Kuh1mAB7.this.xINpNt2d == HicDZW.REOPENING || Kuh1mAB7.this.xINpNt2d == HicDZW.REOPENING_QUIRK, "Attempt to handle open error from non open state: " + Kuh1mAB7.this.xINpNt2d);
            if (i10 == 1 || i10 == 2 || i10 == 4) {
                nuw20tz.BcXKTU.eszJ2B0a("Camera2CameraImpl", String.format("Attempt to reopen camera[%s] after error[%s]", cameraDevice.getId(), Kuh1mAB7.baBvqf(i10)));
                eLbhX59K(i10);
                return;
            }
            nuw20tz.BcXKTU.eLbhX59K("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + Kuh1mAB7.baBvqf(i10) + " closing camera.");
            Kuh1mAB7.this.rE2D9ww(HicDZW.CLOSING, nuw20tz.Jg4Z0Io9.MY3jR.eszJ2B0a(i10 == 3 ? 5 : 6));
            Kuh1mAB7.this.yiLiUsMh(false);
        }

        public final void eLbhX59K(int i10) {
            int i11 = 1;
            wodoxfe.HicDZW.zPJpxWz(Kuh1mAB7.this.ca3iT != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
            if (i10 == 1) {
                i11 = 2;
            } else if (i10 != 2) {
                i11 = 3;
            }
            Kuh1mAB7.this.rE2D9ww(HicDZW.REOPENING, nuw20tz.Jg4Z0Io9.MY3jR.eszJ2B0a(i11));
            Kuh1mAB7.this.yiLiUsMh(false);
        }

        public boolean eszJ2B0a() {
            if (this.zDWsfFRp == null) {
                return false;
            }
            Kuh1mAB7.this.wZvYQ("Cancelling scheduled re-open: " + this.eLbhX59K);
            this.eLbhX59K.aXYSYCVY();
            this.eLbhX59K = null;
            this.zDWsfFRp.cancel(false);
            this.zDWsfFRp = null;
            return true;
        }

        public void ivfTYNl() {
            wodoxfe.HicDZW.rjljd6i(this.eLbhX59K == null);
            wodoxfe.HicDZW.rjljd6i(this.zDWsfFRp == null);
            if (!this.ivfTYNl.eszJ2B0a()) {
                nuw20tz.BcXKTU.eLbhX59K("Camera2CameraImpl", "Camera reopening attempted for " + this.ivfTYNl.zDWsfFRp() + "ms without success.");
                Kuh1mAB7.this.oG3PNj(HicDZW.PENDING_OPEN, null, false);
                return;
            }
            this.eLbhX59K = new AAnYcst(this.eszJ2B0a);
            Kuh1mAB7.this.wZvYQ("Attempting camera re-open in " + this.ivfTYNl.eLbhX59K() + "ms: " + this.eLbhX59K + " activeResuming = " + Kuh1mAB7.this.mmRtg);
            this.zDWsfFRp = this.aXYSYCVY.schedule(this.eLbhX59K, (long) this.ivfTYNl.eLbhX59K(), TimeUnit.MILLISECONDS);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            Kuh1mAB7.this.wZvYQ("CameraDevice.onClosed()");
            wodoxfe.HicDZW.zPJpxWz(Kuh1mAB7.this.zigsCJW == null, "Unexpected onClose callback on camera device: " + cameraDevice);
            int iOrdinal = Kuh1mAB7.this.xINpNt2d.ordinal();
            if (iOrdinal == 1 || iOrdinal == 5) {
                wodoxfe.HicDZW.rjljd6i(Kuh1mAB7.this.ajI4U());
                Kuh1mAB7.this.jNLC3lHE();
                return;
            }
            if (iOrdinal != 6 && iOrdinal != 7) {
                throw new IllegalStateException("Camera closed while in state: " + Kuh1mAB7.this.xINpNt2d);
            }
            Kuh1mAB7 kuh1mAB7 = Kuh1mAB7.this;
            if (kuh1mAB7.ca3iT == 0) {
                kuh1mAB7.bJd1xA(false);
                return;
            }
            kuh1mAB7.wZvYQ("Camera closed due to error: " + Kuh1mAB7.baBvqf(Kuh1mAB7.this.ca3iT));
            ivfTYNl();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            Kuh1mAB7.this.wZvYQ("CameraDevice.onDisconnected()");
            onError(cameraDevice, 1);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            Kuh1mAB7 kuh1mAB7 = Kuh1mAB7.this;
            kuh1mAB7.zigsCJW = cameraDevice;
            kuh1mAB7.ca3iT = i10;
            kuh1mAB7.qfNLGfG.aXYSYCVY();
            int iOrdinal = Kuh1mAB7.this.xINpNt2d.ordinal();
            if (iOrdinal != 1) {
                switch (iOrdinal) {
                    case 5:
                        break;
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        nuw20tz.BcXKTU.eszJ2B0a("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will attempt recovering from error.", cameraDevice.getId(), Kuh1mAB7.baBvqf(i10), Kuh1mAB7.this.xINpNt2d.name()));
                        aXYSYCVY(cameraDevice, i10);
                        return;
                    default:
                        throw new IllegalStateException("onError() should not be possible from state: " + Kuh1mAB7.this.xINpNt2d);
                }
            }
            nuw20tz.BcXKTU.eLbhX59K("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will finish closing camera.", cameraDevice.getId(), Kuh1mAB7.baBvqf(i10), Kuh1mAB7.this.xINpNt2d.name()));
            Kuh1mAB7.this.yiLiUsMh(false);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            Kuh1mAB7.this.wZvYQ("CameraDevice.onOpened()");
            Kuh1mAB7 kuh1mAB7 = Kuh1mAB7.this;
            kuh1mAB7.zigsCJW = cameraDevice;
            kuh1mAB7.ca3iT = 0;
            zDWsfFRp();
            int iOrdinal = Kuh1mAB7.this.xINpNt2d.ordinal();
            if (iOrdinal == 1 || iOrdinal == 5) {
                wodoxfe.HicDZW.rjljd6i(Kuh1mAB7.this.ajI4U());
                Kuh1mAB7.this.zigsCJW.close();
                Kuh1mAB7.this.zigsCJW = null;
            } else {
                if (iOrdinal != 6 && iOrdinal != 7 && iOrdinal != 8) {
                    throw new IllegalStateException("onOpened() should not be possible from state: " + Kuh1mAB7.this.xINpNt2d);
                }
                Kuh1mAB7.this.nZaGFW(HicDZW.OPENED);
                androidx.camera.core.impl.DrXCNOo9 drXCNOo9 = Kuh1mAB7.this.gzG2nSGx;
                String id2 = cameraDevice.getId();
                Kuh1mAB7 kuh1mAB8 = Kuh1mAB7.this;
                if (drXCNOo9.zPJpxWz(id2, kuh1mAB8.nhkrxQ.osx7Pl0E(kuh1mAB8.zigsCJW.getId()))) {
                    Kuh1mAB7.this.asrpyB();
                }
            }
        }

        public boolean osx7Pl0E() {
            Kuh1mAB7 kuh1mAB7 = Kuh1mAB7.this;
            if (!kuh1mAB7.mmRtg) {
                return false;
            }
            int i10 = kuh1mAB7.ca3iT;
            return i10 == 1 || i10 == 2;
        }

        public void zDWsfFRp() {
            this.ivfTYNl.ivfTYNl();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class LNd998w implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ S9Hj6Bxi eszJ2B0a;

        public LNd998w(S9Hj6Bxi s9Hj6Bxi) {
            this.eszJ2B0a = s9Hj6Bxi;
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            if (Kuh1mAB7.this.nhkrxQ.dUI84() == 2 && Kuh1mAB7.this.xINpNt2d == HicDZW.OPENED) {
                Kuh1mAB7.this.nZaGFW(HicDZW.CONFIGURED);
            }
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            if (th2 instanceof androidx.camera.core.impl.BcXKTU.MY3jR) {
                androidx.camera.core.impl.EzDLb ezDLbOqgjooY = Kuh1mAB7.this.oqgjooY(((androidx.camera.core.impl.BcXKTU.MY3jR) th2).getDeferrableSurface());
                if (ezDLbOqgjooY != null) {
                    Kuh1mAB7.this.pIeOLUO0(ezDLbOqgjooY);
                    return;
                }
                return;
            }
            if (th2 instanceof CancellationException) {
                Kuh1mAB7.this.wZvYQ("Unable to configure camera cancelled");
                return;
            }
            HicDZW hicDZW = Kuh1mAB7.this.xINpNt2d;
            HicDZW hicDZW2 = HicDZW.OPENED;
            if (hicDZW == hicDZW2) {
                Kuh1mAB7.this.rE2D9ww(hicDZW2, nuw20tz.Jg4Z0Io9.MY3jR.aXYSYCVY(4, th2));
            }
            nuw20tz.BcXKTU.zDWsfFRp("Camera2CameraImpl", "Unable to configure camera " + Kuh1mAB7.this, th2);
            Kuh1mAB7 kuh1mAB7 = Kuh1mAB7.this;
            if (kuh1mAB7.bBHqyf == this.eszJ2B0a) {
                kuh1mAB7.sgCXktTD(false);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class Lx1jI {
        public static Lx1jI aXYSYCVY(nuw20tz.Sk4GIh sk4GIh, boolean z10) {
            return eszJ2B0a(Kuh1mAB7.gbFHS2(sk4GIh), sk4GIh.getClass(), z10 ? sk4GIh.mK94T() : sk4GIh.c1pvtY(), sk4GIh.q1ORKN(), sk4GIh.oZ7qYn(), sk4GIh.dUI84(), Kuh1mAB7.pXVfQS(sk4GIh));
        }

        public static Lx1jI eszJ2B0a(String str, Class cls, androidx.camera.core.impl.EzDLb ezDLb, androidx.camera.core.impl.Ncz6mJ ncz6mJ, Size size, androidx.camera.core.impl.GAJbYy gAJbYy, List list) {
            return new w1kfa9.LNd998w(str, cls, ezDLb, ncz6mJ, size, gAJbYy, list);
        }

        public abstract androidx.camera.core.impl.Ncz6mJ dUI84();

        public abstract List eLbhX59K();

        public abstract androidx.camera.core.impl.GAJbYy ivfTYNl();

        public abstract String oZ7qYn();

        public abstract Size osx7Pl0E();

        public abstract Class rjljd6i();

        public abstract androidx.camera.core.impl.EzDLb zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class MY3jR implements w1kfa9.W7Cnq5 {
        public MY3jR() {
        }

        @Override // w1kfa9.W7Cnq5
        public boolean aXYSYCVY(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }

        @Override // w1kfa9.W7Cnq5
        public CamcorderProfile eszJ2B0a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public final class N1vNRFSd extends CameraManager.AvailabilityCallback implements androidx.camera.core.impl.DrXCNOo9.RFQ3AA8 {
        public boolean aXYSYCVY = true;
        public final String eszJ2B0a;

        public N1vNRFSd(String str) {
            this.eszJ2B0a = str;
        }

        public boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }

        @Override // androidx.camera.core.impl.DrXCNOo9.RFQ3AA8
        public void eszJ2B0a() {
            if (Kuh1mAB7.this.xINpNt2d == HicDZW.PENDING_OPEN || Kuh1mAB7.this.xINpNt2d == HicDZW.OPENING_WITH_ERROR) {
                Kuh1mAB7.this.bJd1xA(false);
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String str) {
            if (this.eszJ2B0a.equals(str)) {
                this.aXYSYCVY = true;
                if (Kuh1mAB7.this.xINpNt2d == HicDZW.PENDING_OPEN || Kuh1mAB7.this.xINpNt2d == HicDZW.OPENING_WITH_ERROR) {
                    Kuh1mAB7.this.bJd1xA(false);
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String str) {
            if (this.eszJ2B0a.equals(str)) {
                this.aXYSYCVY = false;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public final class W7Cnq5 implements androidx.camera.core.impl.AfGFIA.LNd998w {
        public W7Cnq5() {
        }

        @Override // androidx.camera.core.impl.AfGFIA.LNd998w
        public void aXYSYCVY() {
            Kuh1mAB7.this.oZuW0();
        }

        @Override // androidx.camera.core.impl.AfGFIA.LNd998w
        public void eszJ2B0a(List list) {
            Kuh1mAB7.this.gGesuy64((List) wodoxfe.HicDZW.dUI84(list));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public final class XbU7b implements androidx.camera.core.impl.DrXCNOo9.AAnYcst {
        public XbU7b() {
        }

        @Override // androidx.camera.core.impl.DrXCNOo9.AAnYcst
        public void eszJ2B0a() {
            if (Kuh1mAB7.this.xINpNt2d == HicDZW.OPENED) {
                Kuh1mAB7.this.asrpyB();
            }
        }
    }

    public Kuh1mAB7(Context context, androidx.camera.camera2.internal.compat.CWlPQz9u cWlPQz9u, String str, VX4rr vX4rr, ctc37xy.MY3jR mY3jR, androidx.camera.core.impl.DrXCNOo9 drXCNOo9, Executor executor, Handler handler, O4Wup9pT o4Wup9pT, long j10, nuw20tz.ZKBAd zKBAd) throws nuw20tz.XR9Xco {
        androidx.camera.core.impl.CadWAic cadWAic = new androidx.camera.core.impl.CadWAic();
        this.fdmP9GD = cadWAic;
        this.ca3iT = 0;
        this.xnFvJEz = new AtomicInteger(0);
        this.ytgMq = new LinkedHashMap();
        this.lw3QOa = 0;
        this.unpHX = false;
        this.jac3rpKK = false;
        this.egwiL = true;
        this.tsE7SX = new HashSet();
        this.rNBr2J6 = androidx.camera.core.impl.Qq2TyU2J.eszJ2B0a();
        this.gWHlGdCk = new Object();
        this.mmRtg = false;
        this.qfNLGfG = new GU39Hcg(this, null);
        this.vo5p9AUA = cWlPQz9u;
        this.nhkrxQ = mY3jR;
        this.gzG2nSGx = drXCNOo9;
        ScheduledExecutorService scheduledExecutorServiceIvfTYNl = dqrdahh.MY3jR.ivfTYNl(handler);
        this.zYD7SXW6 = scheduledExecutorServiceIvfTYNl;
        Executor executorOsx7Pl0E = dqrdahh.MY3jR.osx7Pl0E(executor);
        this.gmzPK = executorOsx7Pl0E;
        this.dNE3s = new JQAVH(executorOsx7Pl0E, scheduledExecutorServiceIvfTYNl, j10);
        this.njNibPNp = new androidx.camera.core.impl.IWF8xU2q(str);
        cadWAic.uTIfLNK0(androidx.camera.core.impl.QChIE25g.MY3jR.CLOSED);
        QeEV5ji qeEV5ji = new QeEV5ji(drXCNOo9);
        this.vskcqLTQ = qeEV5ji;
        JnxaAci jnxaAci = new JnxaAci(executorOsx7Pl0E);
        this.tEbMphw = jnxaAci;
        this.iAc5tE = o4Wup9pT;
        this.aunfN = zKBAd;
        try {
            androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQELbhX59K = cWlPQz9u.eLbhX59K(str);
            this.jjhZYMmG = gMtmhHQELbhX59K;
            LksRT6 lksRT6 = new LksRT6(gMtmhHQELbhX59K, scheduledExecutorServiceIvfTYNl, executorOsx7Pl0E, new W7Cnq5(), vX4rr.rtsRj());
            this.pz7TsV = lksRT6;
            this.i2VlO = vX4rr;
            vX4rr.egsKh(lksRT6);
            vX4rr.f4bPf(qeEV5ji.eszJ2B0a());
            this.xDFeab8G = n31mu2.XbU7b.eszJ2B0a(gMtmhHQELbhX59K);
            this.bBHqyf = iQPti();
            this.vzUOf = new NkLCk.AAnYcst(executorOsx7Pl0E, scheduledExecutorServiceIvfTYNl, handler, jnxaAci, vX4rr.rtsRj(), h0lz8lnm.N1vNRFSd.eLbhX59K());
            this.lxTJQA = pahtxf.RFQ3AA8.eszJ2B0a(vX4rr.rtsRj());
            this.c7YX1WU9 = vX4rr.rtsRj().eszJ2B0a(LegacyCameraSurfaceCleanupQuirk.class);
            N1vNRFSd n1vNRFSd = new N1vNRFSd(str);
            this.qLTwSRg = n1vNRFSd;
            XbU7b xbU7b = new XbU7b();
            this.kEFka3 = xbU7b;
            drXCNOo9.dUI84(this, executorOsx7Pl0E, xbU7b, n1vNRFSd);
            cWlPQz9u.dUI84(executorOsx7Pl0E, n1vNRFSd);
            this.kTQyJgB = new JYfojWs(context, str, cWlPQz9u, new MY3jR(), knkelhif.MY3jR.aXYSYCVY);
        } catch (androidx.camera.camera2.internal.compat.GU39Hcg e10) {
            throw S104V.eszJ2B0a(e10);
        }
    }

    public static String baBvqf(int i10) {
        if (i10 == 0) {
            return "ERROR_NONE";
        }
        if (i10 == 1) {
            return "ERROR_CAMERA_IN_USE";
        }
        if (i10 == 2) {
            return "ERROR_MAX_CAMERAS_IN_USE";
        }
        if (i10 == 3) {
            return "ERROR_CAMERA_DISABLED";
        }
        if (i10 != 4) {
            return i10 != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE";
        }
        return "ERROR_CAMERA_DEVICE";
    }

    public static /* synthetic */ void bsO5Vo(Kuh1mAB7 kuh1mAB7) {
        kuh1mAB7.jac3rpKK = false;
        kuh1mAB7.unpHX = false;
        kuh1mAB7.wZvYQ("OpenCameraConfigAndClose is done, state: " + kuh1mAB7.xINpNt2d);
        int iOrdinal = kuh1mAB7.xINpNt2d.ordinal();
        if (iOrdinal == 1 || iOrdinal == 5) {
            wodoxfe.HicDZW.rjljd6i(kuh1mAB7.ajI4U());
            kuh1mAB7.htsFy();
            return;
        }
        if (iOrdinal != 7) {
            kuh1mAB7.wZvYQ("OpenCameraConfigAndClose finished while in state: " + kuh1mAB7.xINpNt2d);
            return;
        }
        if (kuh1mAB7.ca3iT == 0) {
            kuh1mAB7.bJd1xA(false);
            return;
        }
        kuh1mAB7.wZvYQ("OpenCameraConfigAndClose in error: " + baBvqf(kuh1mAB7.ca3iT));
        kuh1mAB7.dNE3s.ivfTYNl();
    }

    public static /* synthetic */ void c1pvtY(Kuh1mAB7 kuh1mAB7, String str) {
        kuh1mAB7.getClass();
        kuh1mAB7.wZvYQ("Use case " + str + " INACTIVE");
        kuh1mAB7.njNibPNp.oyaOvpOs(str);
        kuh1mAB7.oZuW0();
    }

    public static /* synthetic */ void d3penA(Kuh1mAB7 kuh1mAB7, List list) {
        kuh1mAB7.getClass();
        try {
            kuh1mAB7.pfHToxF(list);
        } finally {
            kuh1mAB7.pz7TsV.gA0EO();
        }
    }

    public static /* synthetic */ void eImdmIyv(Kuh1mAB7 kuh1mAB7, String str, androidx.camera.core.impl.EzDLb ezDLb, androidx.camera.core.impl.Ncz6mJ ncz6mJ, androidx.camera.core.impl.GAJbYy gAJbYy, List list) {
        kuh1mAB7.getClass();
        kuh1mAB7.wZvYQ("Use case " + str + " UPDATED");
        kuh1mAB7.njNibPNp.n84TFkA9(str, ezDLb, ncz6mJ, gAJbYy, list);
        kuh1mAB7.oZuW0();
    }

    public static /* synthetic */ void eTQUrp(Kuh1mAB7 kuh1mAB7, boolean z10) {
        kuh1mAB7.mmRtg = z10;
        if (z10) {
            if (kuh1mAB7.xINpNt2d == HicDZW.PENDING_OPEN || kuh1mAB7.xINpNt2d == HicDZW.OPENING_WITH_ERROR) {
                kuh1mAB7.cSo0B(false);
            }
        }
    }

    public static /* synthetic */ void egsKh(Kuh1mAB7 kuh1mAB7) {
        kuh1mAB7.wZvYQ("Camera is removed. Updating state and cleaning up.");
        HicDZW hicDZW = kuh1mAB7.xINpNt2d;
        HicDZW hicDZW2 = HicDZW.RELEASING;
        if (hicDZW == hicDZW2 || kuh1mAB7.xINpNt2d == HicDZW.RELEASED) {
            return;
        }
        nuw20tz.Jg4Z0Io9.MY3jR mY3jREszJ2B0a = nuw20tz.Jg4Z0Io9.MY3jR.eszJ2B0a(8);
        kuh1mAB7.vskcqLTQ.eLbhX59K(androidx.camera.core.impl.QChIE25g.MY3jR.CLOSED, mY3jREszJ2B0a);
        kuh1mAB7.rE2D9ww(hicDZW2, mY3jREszJ2B0a);
        kuh1mAB7.dNE3s.eszJ2B0a();
        kuh1mAB7.qfNLGfG.eszJ2B0a();
        if (kuh1mAB7.zigsCJW != null) {
            kuh1mAB7.yiLiUsMh(false);
        } else {
            kuh1mAB7.htsFy();
        }
    }

    public static /* synthetic */ Object f4bPf(Kuh1mAB7 kuh1mAB7, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        wodoxfe.HicDZW.zPJpxWz(kuh1mAB7.sRtu3PUY == null, "Camera can only be released once, so release completer should be null on creation.");
        kuh1mAB7.sRtu3PUY = mY3jR;
        return "Release[camera=" + kuh1mAB7 + "]";
    }

    public static /* synthetic */ Object fk0tr(final Kuh1mAB7 kuh1mAB7, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        kuh1mAB7.gmzPK.execute(new Runnable() { // from class: w1kfa9.QChIE25g
            @Override // java.lang.Runnable
            public final void run() {
                z4yzqcs.SFMiYa.oyaOvpOs(this.njNibPNp.cNOKsX(), mY3jR);
            }
        });
        return "Release[request=" + kuh1mAB7.xnFvJEz.getAndIncrement() + "]";
    }

    public static /* synthetic */ void gA0EO(Kuh1mAB7 kuh1mAB7, String str, androidx.camera.core.impl.EzDLb ezDLb, androidx.camera.core.impl.Ncz6mJ ncz6mJ, androidx.camera.core.impl.GAJbYy gAJbYy, List list) {
        kuh1mAB7.getClass();
        kuh1mAB7.wZvYQ("Use case " + str + " RESET");
        kuh1mAB7.njNibPNp.n84TFkA9(str, ezDLb, ncz6mJ, gAJbYy, list);
        kuh1mAB7.rrOpSI();
        kuh1mAB7.sgCXktTD(false);
        kuh1mAB7.oZuW0();
        if (kuh1mAB7.xINpNt2d == HicDZW.OPENED) {
            kuh1mAB7.asrpyB();
        }
    }

    public static String gbFHS2(nuw20tz.Sk4GIh sk4GIh) {
        return sk4GIh.jAM6dcNA() + sk4GIh.hashCode();
    }

    public static /* synthetic */ void jdF33N(Kuh1mAB7 kuh1mAB7, String str, androidx.camera.core.impl.EzDLb ezDLb, androidx.camera.core.impl.Ncz6mJ ncz6mJ, androidx.camera.core.impl.GAJbYy gAJbYy, List list) {
        kuh1mAB7.getClass();
        kuh1mAB7.wZvYQ("Use case " + str + " ACTIVE");
        kuh1mAB7.njNibPNp.rJCQt16(str, ezDLb, ncz6mJ, gAJbYy, list);
        kuh1mAB7.njNibPNp.n84TFkA9(str, ezDLb, ncz6mJ, gAJbYy, list);
        kuh1mAB7.oZuW0();
    }

    public static /* synthetic */ kh5243.N1vNRFSd mK94T(KPH7ZX6 kph7zx6, androidx.camera.core.impl.BcXKTU bcXKTU, Void r10) {
        kph7zx6.close();
        bcXKTU.zDWsfFRp();
        return kph7zx6.aXYSYCVY(false);
    }

    public static /* synthetic */ void n84TFkA9(Kuh1mAB7 kuh1mAB7) {
        if (kuh1mAB7.supclA()) {
            kuh1mAB7.pv6OM(zlPyDfl(kuh1mAB7.hPPIn), kuh1mAB7.hPPIn.oZ7qYn(), kuh1mAB7.hPPIn.rjljd6i(), null, Collections.singletonList(androidx.camera.core.impl.CkUmZ9.AAnYcst.METERING_REPEATING));
        }
    }

    public static /* synthetic */ Object oyaOvpOs(final Kuh1mAB7 kuh1mAB7, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        kuh1mAB7.getClass();
        try {
            kuh1mAB7.gmzPK.execute(new Runnable() { // from class: w1kfa9.CWlPQz9u
                @Override // java.lang.Runnable
                public final void run() {
                    mY3jR.eLbhX59K(Boolean.valueOf(this.njNibPNp.cn2fu()));
                }
            });
            return "isMeteringRepeatingAttached";
        } catch (RejectedExecutionException unused) {
            mY3jR.osx7Pl0E(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
            return "isMeteringRepeatingAttached";
        }
    }

    public static List pXVfQS(nuw20tz.Sk4GIh sk4GIh) {
        if (sk4GIh.rjljd6i() == null) {
            return null;
        }
        return n71byuu.W7Cnq5.rCZ0V(sk4GIh);
    }

    public static /* synthetic */ Object rtsRj(Kuh1mAB7 kuh1mAB7, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        kuh1mAB7.getClass();
        try {
            ArrayList arrayList = new ArrayList(kuh1mAB7.njNibPNp.dUI84().eLbhX59K().eLbhX59K());
            arrayList.add(kuh1mAB7.tEbMphw.eLbhX59K());
            arrayList.add(kuh1mAB7.new AAnYcst(mY3jR));
            kuh1mAB7.vo5p9AUA.osx7Pl0E(kuh1mAB7.i2VlO.ivfTYNl(), kuh1mAB7.gmzPK, Sk4GIh.eszJ2B0a(arrayList));
            return "configAndCloseTask";
        } catch (androidx.camera.camera2.internal.compat.GU39Hcg | RuntimeException e10) {
            kuh1mAB7.akPTh9t("Unable to open camera for configAndClose: " + e10.getMessage(), e10);
            mY3jR.osx7Pl0E(e10);
            return "configAndCloseTask";
        }
    }

    public static /* synthetic */ void sMxPLer(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    public static String zlPyDfl(ZzUok5 zzUok5) {
        return zzUok5.osx7Pl0E() + zzUok5.hashCode();
    }

    public final void aB0u11() {
        if (this.hPPIn != null) {
            this.njNibPNp.rtsRj(this.hPPIn.osx7Pl0E() + this.hPPIn.hashCode());
            this.njNibPNp.oyaOvpOs(this.hPPIn.osx7Pl0E() + this.hPPIn.hashCode());
            this.hPPIn.eLbhX59K();
            this.hPPIn = null;
        }
    }

    public boolean ajI4U() {
        return this.ytgMq.isEmpty();
    }

    public final void akPTh9t(String str, Throwable th2) {
        nuw20tz.BcXKTU.aXYSYCVY("Camera2CameraImpl", String.format("{%s} %s", toString(), str), th2);
    }

    public void asrpyB() {
        wodoxfe.HicDZW.rjljd6i(this.xINpNt2d == HicDZW.OPENED);
        androidx.camera.core.impl.EzDLb.GU39Hcg gU39HcgDUI84 = this.njNibPNp.dUI84();
        if (!gU39HcgDUI84.osx7Pl0E()) {
            wZvYQ("Unable to create capture session due to conflicting configurations");
            return;
        }
        if (!this.gzG2nSGx.zPJpxWz(this.zigsCJW.getId(), this.nhkrxQ.osx7Pl0E(this.zigsCJW.getId()))) {
            wZvYQ("Unable to create capture session in camera operating mode = " + this.nhkrxQ.dUI84());
            return;
        }
        HashMap map = new HashMap();
        TeLT1.uTIfLNK0(this.njNibPNp.oZ7qYn(), this.njNibPNp.rjljd6i(), map);
        this.bBHqyf.rjljd6i(map);
        S9Hj6Bxi s9Hj6Bxi = this.bBHqyf;
        z4yzqcs.SFMiYa.zPJpxWz(s9Hj6Bxi.eszJ2B0a(gU39HcgDUI84.eLbhX59K(), (CameraDevice) wodoxfe.HicDZW.dUI84(this.zigsCJW), this.vzUOf.eszJ2B0a()), new LNd998w(s9Hj6Bxi), this.gmzPK);
    }

    public void bJd1xA(boolean z10) {
        wZvYQ("Attempting to open the camera.");
        if (this.qLTwSRg.aXYSYCVY() && this.gzG2nSGx.rjljd6i(this)) {
            ax4dV(z10);
        } else {
            wZvYQ("No cameras available. Waiting for available camera before opening camera.");
            nZaGFW(HicDZW.PENDING_OPEN);
        }
    }

    public final kh5243.N1vNRFSd bzHsCEa(CameraDevice cameraDevice) {
        final KPH7ZX6 kph7zx6 = new KPH7ZX6(this.xDFeab8G);
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        final Surface surface = new Surface(surfaceTexture);
        final androidx.camera.core.impl.FtzTzIH2 ftzTzIH2 = new androidx.camera.core.impl.FtzTzIH2(surface);
        ftzTzIH2.qLLw0g().yxejkub(new Runnable() { // from class: w1kfa9.QLaNltKD
            @Override // java.lang.Runnable
            public final void run() {
                Kuh1mAB7.sMxPLer(surface, surfaceTexture);
            }
        }, dqrdahh.MY3jR.eszJ2B0a());
        androidx.camera.core.impl.EzDLb.AAnYcst aAnYcst = new androidx.camera.core.impl.EzDLb.AAnYcst();
        aAnYcst.oZ7qYn(ftzTzIH2);
        aAnYcst.nyeBEo(1);
        wZvYQ("Start configAndClose.");
        return z4yzqcs.LNd998w.aXYSYCVY(z4yzqcs.SFMiYa.mK94T(kph7zx6.eszJ2B0a(aAnYcst.mTWLV(), cameraDevice, this.vzUOf.eszJ2B0a()))).mTWLV(new z4yzqcs.MY3jR() { // from class: w1kfa9.YcaGN
            @Override // z4yzqcs.MY3jR
            public final kh5243.N1vNRFSd apply(Object obj) {
                return Kuh1mAB7.mK94T(kph7zx6, ftzTzIH2, (Void) obj);
            }
        }, this.gmzPK);
    }

    public final kh5243.N1vNRFSd cNOKsX() {
        kh5243.N1vNRFSd n1vNRFSdOFBLnx7 = oFBLnx7();
        boolean z10 = true;
        switch (this.xINpNt2d.ordinal()) {
            case 1:
            case 5:
            case 6:
            case 7:
            case 8:
                if (!this.dNE3s.eszJ2B0a() && !this.qfNLGfG.eLbhX59K()) {
                    z10 = false;
                }
                this.qfNLGfG.eszJ2B0a();
                nZaGFW(HicDZW.RELEASING);
                if (z10) {
                    wodoxfe.HicDZW.rjljd6i(ajI4U());
                    jNLC3lHE();
                }
                break;
            case 2:
            case 3:
            case 4:
                wodoxfe.HicDZW.rjljd6i(this.zigsCJW == null);
                nZaGFW(HicDZW.RELEASING);
                wodoxfe.HicDZW.rjljd6i(ajI4U());
                jNLC3lHE();
                break;
            case 9:
            case 10:
                nZaGFW(HicDZW.RELEASING);
                yiLiUsMh(false);
                break;
            default:
                wZvYQ("release() ignored due to being in state: " + this.xINpNt2d);
                break;
        }
        return n1vNRFSdOFBLnx7;
    }

    public void cSo0B(boolean z10) {
        wZvYQ("Attempting to force open the camera.");
        if (this.gzG2nSGx.rjljd6i(this)) {
            ax4dV(z10);
        } else {
            wZvYQ("No cameras available. Waiting for available camera before opening camera.");
            nZaGFW(HicDZW.PENDING_OPEN);
        }
    }

    public final boolean cn2fu() {
        ZzUok5 zzUok5 = this.hPPIn;
        if (zzUok5 == null) {
            return false;
        }
        return this.njNibPNp.yxejkub(zlPyDfl(zzUok5));
    }

    public final int dhljW() {
        synchronized (this.gWHlGdCk) {
            try {
                return this.nhkrxQ.dUI84() == 2 ? 1 : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean e13FQ6(ZzUok5 zzUok5) {
        wodoxfe.HicDZW.dUI84(zzUok5);
        return !yRhi0ouT(zzUok5) || qCP0O();
    }

    @Override // androidx.camera.core.impl.QChIE25g
    public androidx.camera.core.impl.Sk4GIh eLbhX59K() {
        return this.fdmP9GD;
    }

    public void gGesuy64(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            androidx.camera.core.impl.CuakH3s9 cuakH3s9 = (androidx.camera.core.impl.CuakH3s9) it2.next();
            androidx.camera.core.impl.CuakH3s9.MY3jR mY3jRQLLw0g = androidx.camera.core.impl.CuakH3s9.MY3jR.qLLw0g(cuakH3s9);
            if (cuakH3s9.qLLw0g() == 5 && cuakH3s9.zDWsfFRp() != null) {
                mY3jRQLLw0g.mTWLV(cuakH3s9.zDWsfFRp());
            }
            if (!cuakH3s9.rjljd6i().isEmpty() || !cuakH3s9.uTIfLNK0() || hOK23P5(mY3jRQLLw0g)) {
                arrayList.add(mY3jRQLLw0g.oZ7qYn());
            }
        }
        wZvYQ("Issue capture request");
        this.bBHqyf.ivfTYNl(arrayList);
    }

    public final void gOqrBax() {
        wZvYQ("Closing camera.");
        boolean z10 = true;
        switch (this.xINpNt2d.ordinal()) {
            case 3:
            case 4:
                wodoxfe.HicDZW.rjljd6i(this.zigsCJW == null);
                nZaGFW(HicDZW.INITIALIZED);
                break;
            case 5:
            default:
                wZvYQ("close() ignored due to being in state: " + this.xINpNt2d);
                break;
            case 6:
            case 7:
            case 8:
                if (!this.dNE3s.eszJ2B0a() && !this.qfNLGfG.eLbhX59K()) {
                    z10 = false;
                }
                this.qfNLGfG.eszJ2B0a();
                nZaGFW(HicDZW.CLOSING);
                if (z10) {
                    wodoxfe.HicDZW.rjljd6i(ajI4U());
                    jNLC3lHE();
                }
                break;
            case 9:
            case 10:
                nZaGFW(HicDZW.CLOSING);
                yiLiUsMh(false);
                break;
        }
    }

    public final boolean hOK23P5(androidx.camera.core.impl.CuakH3s9.MY3jR mY3jR) {
        if (!mY3jR.uTIfLNK0().isEmpty()) {
            nuw20tz.BcXKTU.q1ORKN("Camera2CameraImpl", "The capture config builder already has surface inside.");
            return false;
        }
        Iterator it2 = this.njNibPNp.osx7Pl0E().iterator();
        while (it2.hasNext()) {
            androidx.camera.core.impl.CuakH3s9 cuakH3s9QLLw0g = ((androidx.camera.core.impl.EzDLb) it2.next()).qLLw0g();
            List listRjljd6i = cuakH3s9QLLw0g.rjljd6i();
            if (!listRjljd6i.isEmpty()) {
                if (cuakH3s9QLLw0g.oZ7qYn() != 0) {
                    mY3jR.n84TFkA9(cuakH3s9QLLw0g.oZ7qYn());
                }
                if (cuakH3s9QLLw0g.q1ORKN() != 0) {
                    mY3jR.c1pvtY(cuakH3s9QLLw0g.q1ORKN());
                }
                Iterator it3 = listRjljd6i.iterator();
                while (it3.hasNext()) {
                    mY3jR.osx7Pl0E((androidx.camera.core.impl.BcXKTU) it3.next());
                }
            }
        }
        if (!mY3jR.uTIfLNK0().isEmpty()) {
            return true;
        }
        nuw20tz.BcXKTU.q1ORKN("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
        return false;
    }

    public void htsFy() {
        wodoxfe.HicDZW.rjljd6i(this.xINpNt2d == HicDZW.RELEASING || this.xINpNt2d == HicDZW.CLOSING);
        wodoxfe.HicDZW.rjljd6i(this.ytgMq.isEmpty());
        this.zigsCJW = null;
        if (this.xINpNt2d == HicDZW.CLOSING) {
            nZaGFW(HicDZW.INITIALIZED);
            return;
        }
        this.vo5p9AUA.oZ7qYn(this.qLTwSRg);
        nZaGFW(HicDZW.RELEASED);
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.sRtu3PUY;
        if (mY3jR != null) {
            mY3jR.eLbhX59K(null);
            this.sRtu3PUY = null;
        }
    }

    public final S9Hj6Bxi iQPti() {
        KPH7ZX6 kph7zx6;
        synchronized (this.gWHlGdCk) {
            nuw20tz.ZKBAd zKBAd = this.aunfN;
            if (zKBAd != null) {
                oyh4h.JQAVH.eszJ2B0a(zKBAd);
            }
            kph7zx6 = new KPH7ZX6(this.xDFeab8G, this.i2VlO.rtsRj(), null);
        }
        return kph7zx6;
    }

    @Override // nuw20tz.Sk4GIh.RFQ3AA8
    public void ivfTYNl(nuw20tz.Sk4GIh sk4GIh) {
        wodoxfe.HicDZW.dUI84(sk4GIh);
        final String strGbFHS2 = gbFHS2(sk4GIh);
        final androidx.camera.core.impl.EzDLb ezDLbMK94T = this.egwiL ? sk4GIh.mK94T() : sk4GIh.c1pvtY();
        final androidx.camera.core.impl.Ncz6mJ ncz6mJQ1ORKN = sk4GIh.q1ORKN();
        final androidx.camera.core.impl.GAJbYy gAJbYyDUI84 = sk4GIh.dUI84();
        final List listPXVfQS = pXVfQS(sk4GIh);
        this.gmzPK.execute(new Runnable() { // from class: w1kfa9.GMtmhHQ
            @Override // java.lang.Runnable
            public final void run() {
                Kuh1mAB7.jdF33N(this.njNibPNp, strGbFHS2, ezDLbMK94T, ncz6mJQ1ORKN, gAJbYyDUI84, listPXVfQS);
            }
        });
    }

    public final void jNLC3lHE() {
        wodoxfe.HicDZW.rjljd6i(this.xINpNt2d == HicDZW.RELEASING || this.xINpNt2d == HicDZW.CLOSING);
        wodoxfe.HicDZW.rjljd6i(this.ytgMq.isEmpty());
        if (!this.unpHX) {
            htsFy();
            return;
        }
        if (this.jac3rpKK) {
            wZvYQ("Ignored since configAndClose is processing");
            return;
        }
        if (!this.qLTwSRg.aXYSYCVY()) {
            this.unpHX = false;
            htsFy();
            wZvYQ("Ignore configAndClose and finish the close flow directly since camera is unavailable.");
        } else {
            wZvYQ("Open camera to configAndClose");
            kh5243.N1vNRFSd n1vNRFSdZgyCN88q = zgyCN88q();
            this.jac3rpKK = true;
            n1vNRFSdZgyCN88q.yxejkub(new Runnable() { // from class: w1kfa9.BgOcqi
                @Override // java.lang.Runnable
                public final void run() {
                    Kuh1mAB7.bsO5Vo(this.njNibPNp);
                }
            }, this.gmzPK);
        }
    }

    public final Collection jwHWK(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            arrayList.add(Lx1jI.aXYSYCVY((nuw20tz.Sk4GIh) it2.next(), this.egwiL));
        }
        return arrayList;
    }

    public final void k1RnCK1W() {
        int iOrdinal = this.xINpNt2d.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
            cSo0B(false);
            return;
        }
        if (iOrdinal != 5) {
            wZvYQ("open() ignored due to being in state: " + this.xINpNt2d);
            return;
        }
        nZaGFW(HicDZW.REOPENING);
        if (ajI4U() || this.jac3rpKK || this.ca3iT != 0) {
            return;
        }
        wodoxfe.HicDZW.zPJpxWz(this.zigsCJW != null, "Camera Device should be open if session close is not complete");
        nZaGFW(HicDZW.OPENED);
        asrpyB();
    }

    public final CameraDevice.StateCallback kOOHmYh() {
        ArrayList arrayList = new ArrayList(this.njNibPNp.dUI84().eLbhX59K().eLbhX59K());
        arrayList.add(this.tEbMphw.eLbhX59K());
        arrayList.add(this.dNE3s);
        return Sk4GIh.eszJ2B0a(arrayList);
    }

    public final void m7KrVcu() {
        ZzUok5 zzUok5 = this.hPPIn;
        if (zzUok5 != null) {
            String strZlPyDfl = zlPyDfl(zzUok5);
            androidx.camera.core.impl.IWF8xU2q iWF8xU2q = this.njNibPNp;
            androidx.camera.core.impl.EzDLb ezDLbOZ7qYn = this.hPPIn.oZ7qYn();
            androidx.camera.core.impl.Ncz6mJ ncz6mJRjljd6i = this.hPPIn.rjljd6i();
            androidx.camera.core.impl.CkUmZ9.AAnYcst aAnYcst = androidx.camera.core.impl.CkUmZ9.AAnYcst.METERING_REPEATING;
            iWF8xU2q.jAM6dcNA(strZlPyDfl, ezDLbOZ7qYn, ncz6mJRjljd6i, null, Collections.singletonList(aAnYcst));
            this.njNibPNp.rJCQt16(strZlPyDfl, this.hPPIn.oZ7qYn(), this.hPPIn.rjljd6i(), null, Collections.singletonList(aAnYcst));
        }
    }

    @Override // nuw20tz.Sk4GIh.RFQ3AA8
    public void mTWLV(nuw20tz.Sk4GIh sk4GIh) {
        wodoxfe.HicDZW.dUI84(sk4GIh);
        final String strGbFHS2 = gbFHS2(sk4GIh);
        this.gmzPK.execute(new Runnable() { // from class: w1kfa9.ItX6BnZf
            @Override // java.lang.Runnable
            public final void run() {
                Kuh1mAB7.c1pvtY(this.njNibPNp, strGbFHS2);
            }
        });
    }

    public void nZaGFW(HicDZW hicDZW) {
        rE2D9ww(hicDZW, null);
    }

    public final void o2Yc6s8(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = collection.iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            Lx1jI lx1jI = (Lx1jI) it2.next();
            if (this.njNibPNp.yxejkub(lx1jI.oZ7qYn())) {
                this.njNibPNp.mTWLV(lx1jI.oZ7qYn());
                arrayList.add(lx1jI.oZ7qYn());
                if (lx1jI.rjljd6i() == nuw20tz.HUwff.class) {
                    z10 = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        wZvYQ("Use cases [" + TextUtils.join(", ", arrayList) + "] now DETACHED for camera");
        if (z10) {
            this.pz7TsV.iQPti(null);
        }
        rrOpSI();
        if (this.njNibPNp.rjljd6i().isEmpty()) {
            this.pz7TsV.pGHyP(false);
            this.pz7TsV.yRhi0ouT(false);
        } else {
            pwNLHN6();
            rD35B();
        }
        if (this.njNibPNp.oZ7qYn().isEmpty()) {
            this.pz7TsV.gA0EO();
            sgCXktTD(false);
            this.pz7TsV.e13FQ6(false);
            this.bBHqyf = iQPti();
            gOqrBax();
            return;
        }
        oZuW0();
        sgCXktTD(false);
        if (this.xINpNt2d == HicDZW.OPENED) {
            asrpyB();
        }
    }

    public final kh5243.N1vNRFSd oFBLnx7() {
        if (this.cOkM2 == null) {
            if (this.xINpNt2d != HicDZW.RELEASED) {
                this.cOkM2 = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.UvR31Td
                    @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                    public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                        return Kuh1mAB7.f4bPf(this.eszJ2B0a, mY3jR);
                    }
                });
            } else {
                this.cOkM2 = z4yzqcs.SFMiYa.mTWLV(null);
            }
        }
        return this.cOkM2;
    }

    public void oG3PNj(HicDZW hicDZW, nuw20tz.Jg4Z0Io9.MY3jR mY3jR, boolean z10) {
        androidx.camera.core.impl.QChIE25g.MY3jR mY3jR2;
        wZvYQ("Transitioning camera internal state: " + this.xINpNt2d + " --> " + hicDZW);
        r5PETn(hicDZW, mY3jR);
        this.xINpNt2d = hicDZW;
        switch (hicDZW) {
            case RELEASED:
                mY3jR2 = androidx.camera.core.impl.QChIE25g.MY3jR.RELEASED;
                break;
            case RELEASING:
                mY3jR2 = androidx.camera.core.impl.QChIE25g.MY3jR.RELEASING;
                break;
            case INITIALIZED:
                mY3jR2 = androidx.camera.core.impl.QChIE25g.MY3jR.CLOSED;
                break;
            case PENDING_OPEN:
                mY3jR2 = androidx.camera.core.impl.QChIE25g.MY3jR.PENDING_OPEN;
                break;
            case OPENING_WITH_ERROR:
            case CLOSING:
            case REOPENING_QUIRK:
                mY3jR2 = androidx.camera.core.impl.QChIE25g.MY3jR.CLOSING;
                break;
            case REOPENING:
            case OPENING:
                mY3jR2 = androidx.camera.core.impl.QChIE25g.MY3jR.OPENING;
                break;
            case OPENED:
                mY3jR2 = androidx.camera.core.impl.QChIE25g.MY3jR.OPEN;
                break;
            case CONFIGURED:
                mY3jR2 = androidx.camera.core.impl.QChIE25g.MY3jR.CONFIGURED;
                break;
            default:
                throw new IllegalStateException("Unknown state: " + hicDZW);
        }
        this.gzG2nSGx.ivfTYNl(this, mY3jR2, z10);
        this.fdmP9GD.uTIfLNK0(mY3jR2);
        this.vskcqLTQ.eLbhX59K(mY3jR2, mY3jR);
    }

    @Override // androidx.camera.core.impl.QChIE25g
    public void oZ7qYn(androidx.camera.core.impl.GMtmhHQ gMtmhHQ) {
        if (gMtmhHQ == null) {
            gMtmhHQ = androidx.camera.core.impl.Qq2TyU2J.eszJ2B0a();
        }
        gMtmhHQ.ceTXybVl(null);
        this.rNBr2J6 = gMtmhHQ;
        synchronized (this.gWHlGdCk) {
        }
    }

    public void oZuW0() {
        androidx.camera.core.impl.EzDLb.GU39Hcg gU39HcgIvfTYNl = this.njNibPNp.ivfTYNl();
        if (!gU39HcgIvfTYNl.osx7Pl0E()) {
            this.pz7TsV.qCP0O();
            this.bBHqyf.zDWsfFRp(this.pz7TsV.sVizei());
            return;
        }
        this.pz7TsV.rCZ0V(gU39HcgIvfTYNl.eLbhX59K().mTWLV());
        gU39HcgIvfTYNl.aXYSYCVY(this.pz7TsV.sVizei());
        this.bBHqyf.zDWsfFRp(gU39HcgIvfTYNl.eLbhX59K());
    }

    public androidx.camera.core.impl.EzDLb oqgjooY(androidx.camera.core.impl.BcXKTU bcXKTU) {
        for (androidx.camera.core.impl.EzDLb ezDLb : this.njNibPNp.oZ7qYn()) {
            if (ezDLb.yxejkub().contains(bcXKTU)) {
                return ezDLb;
            }
        }
        return null;
    }

    @Override // androidx.camera.core.impl.QChIE25g
    public androidx.camera.core.impl.UjGBKKw osx7Pl0E() {
        return this.i2VlO;
    }

    public final void pGHyP(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            nuw20tz.Sk4GIh sk4GIh = (nuw20tz.Sk4GIh) it2.next();
            String strGbFHS2 = gbFHS2(sk4GIh);
            if (this.tsE7SX.contains(strGbFHS2)) {
                sk4GIh.rrOpSI();
                this.tsE7SX.remove(strGbFHS2);
            }
        }
    }

    public void pIeOLUO0(final androidx.camera.core.impl.EzDLb ezDLb) {
        ScheduledExecutorService scheduledExecutorServiceZDWsfFRp = dqrdahh.MY3jR.zDWsfFRp();
        final androidx.camera.core.impl.EzDLb.LNd998w lNd998wZDWsfFRp = ezDLb.zDWsfFRp();
        if (lNd998wZDWsfFRp != null) {
            akPTh9t("Posting surface closed", new Throwable());
            scheduledExecutorServiceZDWsfFRp.execute(new Runnable() { // from class: w1kfa9.EY5bX
                @Override // java.lang.Runnable
                public final void run() {
                    lNd998wZDWsfFRp.eszJ2B0a(ezDLb, androidx.camera.core.impl.EzDLb.W7Cnq5.SESSION_ERROR_SURFACE_NEEDS_RESET);
                }
            });
        }
    }

    public final void pfHToxF(Collection collection) {
        Size sizeOsx7Pl0E;
        boolean zIsEmpty = this.njNibPNp.oZ7qYn().isEmpty();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = collection.iterator();
        Rational rational = null;
        while (it2.hasNext()) {
            Lx1jI lx1jI = (Lx1jI) it2.next();
            if (!this.njNibPNp.yxejkub(lx1jI.oZ7qYn())) {
                this.njNibPNp.jAM6dcNA(lx1jI.oZ7qYn(), lx1jI.zDWsfFRp(), lx1jI.dUI84(), lx1jI.ivfTYNl(), lx1jI.eLbhX59K());
                arrayList.add(lx1jI.oZ7qYn());
                if (lx1jI.rjljd6i() == nuw20tz.HUwff.class && (sizeOsx7Pl0E = lx1jI.osx7Pl0E()) != null) {
                    rational = new Rational(sizeOsx7Pl0E.getWidth(), sizeOsx7Pl0E.getHeight());
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        wZvYQ("Use cases [" + TextUtils.join(", ", arrayList) + "] now ATTACHED");
        if (zIsEmpty) {
            this.pz7TsV.e13FQ6(true);
            this.pz7TsV.akPTh9t();
        }
        rrOpSI();
        pwNLHN6();
        rD35B();
        oZuW0();
        sgCXktTD(false);
        if (this.xINpNt2d == HicDZW.OPENED) {
            asrpyB();
        } else {
            k1RnCK1W();
        }
        if (rational != null) {
            this.pz7TsV.iQPti(rational);
        }
    }

    public final void pv6OM(final String str, final androidx.camera.core.impl.EzDLb ezDLb, final androidx.camera.core.impl.Ncz6mJ ncz6mJ, final androidx.camera.core.impl.GAJbYy gAJbYy, final List list) {
        this.gmzPK.execute(new Runnable() { // from class: w1kfa9.AfGFIA
            @Override // java.lang.Runnable
            public final void run() {
                Kuh1mAB7.gA0EO(this.njNibPNp, str, ezDLb, ncz6mJ, gAJbYy, list);
            }
        });
    }

    public final void pwNLHN6() {
        Iterator it2 = this.njNibPNp.rjljd6i().iterator();
        boolean zGOqrBax = false;
        while (it2.hasNext()) {
            zGOqrBax |= ((androidx.camera.core.impl.Ncz6mJ) it2.next()).gOqrBax(false);
        }
        this.pz7TsV.pGHyP(zGOqrBax);
    }

    @Override // androidx.camera.core.impl.QChIE25g
    public androidx.camera.core.impl.GMtmhHQ q1ORKN() {
        return this.rNBr2J6;
    }

    public final boolean qCP0O() {
        nuw20tz.ZKBAd zKBAd = this.aunfN;
        return (zKBAd == null || zKBAd.ajI4U()) ? false : true;
    }

    @Override // androidx.camera.core.impl.QChIE25g
    public androidx.camera.core.impl.AfGFIA qLLw0g() {
        return this.pz7TsV;
    }

    public void r5PETn(HicDZW hicDZW, nuw20tz.Jg4Z0Io9.MY3jR mY3jR) {
        if (zsspz4.MY3jR.oZ7qYn()) {
            zsspz4.MY3jR.zPJpxWz("CX:C2State[" + this + "]", hicDZW.ordinal());
            if (mY3jR != null) {
                this.lw3QOa++;
            }
            if (this.lw3QOa > 0) {
                zsspz4.MY3jR.zPJpxWz("CX:C2StateErrorCode[" + this + "]", mY3jR != null ? mY3jR.zDWsfFRp() : 0);
            }
        }
    }

    public final void rCZ0V(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            nuw20tz.Sk4GIh sk4GIh = (nuw20tz.Sk4GIh) it2.next();
            String strGbFHS2 = gbFHS2(sk4GIh);
            if (!this.tsE7SX.contains(strGbFHS2)) {
                this.tsE7SX.add(strGbFHS2);
                sk4GIh.m7KrVcu();
                sk4GIh.fIz14cTt();
            }
        }
    }

    public final void rD35B() {
        if (this.i2VlO.z3luKc()) {
            androidx.camera.core.impl.EzDLb.GU39Hcg gU39HcgIvfTYNl = this.njNibPNp.ivfTYNl();
            if (gU39HcgIvfTYNl.osx7Pl0E()) {
                if (((Integer) gU39HcgIvfTYNl.eLbhX59K().ivfTYNl().getUpper()).intValue() > 30) {
                    this.pz7TsV.yRhi0ouT(true);
                } else {
                    this.pz7TsV.yRhi0ouT(false);
                }
            }
        }
    }

    public void rE2D9ww(HicDZW hicDZW, nuw20tz.Jg4Z0Io9.MY3jR mY3jR) {
        oG3PNj(hicDZW, mY3jR, true);
    }

    @Override // nuw20tz.Sk4GIh.RFQ3AA8
    public void rJCQt16(nuw20tz.Sk4GIh sk4GIh) {
        wodoxfe.HicDZW.dUI84(sk4GIh);
        final String strGbFHS2 = gbFHS2(sk4GIh);
        final androidx.camera.core.impl.EzDLb ezDLbMK94T = this.egwiL ? sk4GIh.mK94T() : sk4GIh.c1pvtY();
        final androidx.camera.core.impl.Ncz6mJ ncz6mJQ1ORKN = sk4GIh.q1ORKN();
        final androidx.camera.core.impl.GAJbYy gAJbYyDUI84 = sk4GIh.dUI84();
        final List listPXVfQS = pXVfQS(sk4GIh);
        this.gmzPK.execute(new Runnable() { // from class: w1kfa9.AliKj1I
            @Override // java.lang.Runnable
            public final void run() {
                Kuh1mAB7.eImdmIyv(this.njNibPNp, strGbFHS2, ezDLbMK94T, ncz6mJQ1ORKN, gAJbYyDUI84, listPXVfQS);
            }
        });
    }

    @Override // androidx.camera.core.impl.QChIE25g
    public kh5243.N1vNRFSd release() {
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.ZKBAd
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return Kuh1mAB7.fk0tr(this.eszJ2B0a, mY3jR);
            }
        });
    }

    @Override // androidx.camera.core.impl.QChIE25g
    public void rjljd6i() {
        this.gmzPK.execute(new Runnable() { // from class: w1kfa9.I1KGSb0S
            @Override // java.lang.Runnable
            public final void run() {
                Kuh1mAB7.egsKh(this.njNibPNp);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    public final void rrOpSI() {
        androidx.camera.core.impl.EzDLb ezDLbELbhX59K = this.njNibPNp.dUI84().eLbhX59K();
        int size = ezDLbELbhX59K.qLLw0g().rjljd6i().size();
        int size2 = ezDLbELbhX59K.yxejkub().size();
        boolean z10 = false;
        if (cn2fu()) {
            boolean z11 = size != 1 || size2 == 1;
            if (z11 || e13FQ6(this.hPPIn)) {
                aB0u11();
                if (z11) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
        } else if (size != 0 || size2 <= 0) {
            z10 = true;
        } else {
            if (this.hPPIn == null) {
                this.hPPIn = new ZzUok5(this.i2VlO.jdF33N(), this.iAc5tE, new ZzUok5.RFQ3AA8() { // from class: w1kfa9.UjGBKKw
                    @Override // w1kfa9.ZzUok5.RFQ3AA8
                    public final void eszJ2B0a() {
                        Kuh1mAB7.n84TFkA9(this.eszJ2B0a);
                    }
                });
            }
            if (!e13FQ6(this.hPPIn)) {
                m7KrVcu();
                z10 = true;
            }
        }
        this.pz7TsV.ajI4U(z10);
        if (z10) {
            return;
        }
        nuw20tz.BcXKTU.eLbhX59K("Camera2CameraImpl", "The repeating surface is missing, CameraControl and ImageCapture may encounter issues due to the absence of repeating surface. Please add a UseCase (Preview or ImageAnalysis) that can provide a repeating surface for CameraControl and ImageCapture to function properly.");
    }

    public void sgCXktTD(boolean z10) {
        wodoxfe.HicDZW.rjljd6i(this.bBHqyf != null);
        wZvYQ("Resetting Capture Session");
        S9Hj6Bxi s9Hj6Bxi = this.bBHqyf;
        androidx.camera.core.impl.EzDLb ezDLbELbhX59K = s9Hj6Bxi.eLbhX59K();
        List listOZ7qYn = s9Hj6Bxi.oZ7qYn();
        S9Hj6Bxi s9Hj6BxiIQPti = iQPti();
        this.bBHqyf = s9Hj6BxiIQPti;
        s9Hj6BxiIQPti.zDWsfFRp(ezDLbELbhX59K);
        this.bBHqyf.ivfTYNl(listOZ7qYn);
        if (this.xINpNt2d.ordinal() != 9) {
            wZvYQ("Skipping Capture Session state check due to current camera state: " + this.xINpNt2d + " and previous session status: " + s9Hj6Bxi.osx7Pl0E());
        } else if (this.lxTJQA && s9Hj6Bxi.osx7Pl0E()) {
            wZvYQ("Close camera before creating new session");
            nZaGFW(HicDZW.REOPENING_QUIRK);
        }
        if (this.c7YX1WU9 && s9Hj6Bxi.osx7Pl0E()) {
            wZvYQ("ConfigAndClose is required when close the camera.");
            this.unpHX = true;
        }
        u4hrVG5i(s9Hj6Bxi, z10);
    }

    public boolean supclA() {
        try {
            return ((Boolean) androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.O0DWnU
                @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                    return Kuh1mAB7.oyaOvpOs(this.eszJ2B0a, mY3jR);
                }
            }).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e10) {
            throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e10);
        }
    }

    public String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.i2VlO.ivfTYNl());
    }

    public kh5243.N1vNRFSd u4hrVG5i(S9Hj6Bxi s9Hj6Bxi, boolean z10) {
        s9Hj6Bxi.close();
        kh5243.N1vNRFSd n1vNRFSdAXYSYCVY = s9Hj6Bxi.aXYSYCVY(z10);
        wZvYQ("Releasing session in state " + this.xINpNt2d.name());
        this.ytgMq.put(s9Hj6Bxi, n1vNRFSdAXYSYCVY);
        z4yzqcs.SFMiYa.zPJpxWz(n1vNRFSdAXYSYCVY, new RFQ3AA8(s9Hj6Bxi), dqrdahh.MY3jR.eszJ2B0a());
        return n1vNRFSdAXYSYCVY;
    }

    @Override // androidx.camera.core.impl.QChIE25g
    public void uTIfLNK0(final boolean z10) {
        this.gmzPK.execute(new Runnable() { // from class: w1kfa9.RNKsLmd
            @Override // java.lang.Runnable
            public final void run() {
                Kuh1mAB7.eTQUrp(this.njNibPNp, z10);
            }
        });
    }

    @Override // androidx.camera.core.impl.QChIE25g
    public void uYRSwDm(Collection collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        this.pz7TsV.akPTh9t();
        rCZ0V(new ArrayList(arrayList));
        final ArrayList arrayList2 = new ArrayList(jwHWK(arrayList));
        try {
            this.gmzPK.execute(new Runnable() { // from class: w1kfa9.FsJiNjAN
                @Override // java.lang.Runnable
                public final void run() {
                    Kuh1mAB7.d3penA(this.njNibPNp, arrayList2);
                }
            });
        } catch (RejectedExecutionException e10) {
            akPTh9t("Unable to attach use cases.", e10);
            this.pz7TsV.gA0EO();
        }
    }

    public void wZvYQ(String str) {
        akPTh9t(str, null);
    }

    public final boolean yRhi0ouT(ZzUok5 zzUok5) {
        ArrayList arrayList = new ArrayList();
        int iDhljW = dhljW();
        for (androidx.camera.core.impl.IWF8xU2q.AAnYcst aAnYcst : this.njNibPNp.zPJpxWz()) {
            if (aAnYcst.eLbhX59K() == null || aAnYcst.eLbhX59K().get(0) != androidx.camera.core.impl.CkUmZ9.AAnYcst.METERING_REPEATING) {
                if (aAnYcst.ivfTYNl() == null || aAnYcst.eLbhX59K() == null) {
                    nuw20tz.BcXKTU.q1ORKN("Camera2CameraImpl", "Invalid stream spec or capture types in " + aAnYcst);
                    return false;
                }
                androidx.camera.core.impl.EzDLb ezDLbZDWsfFRp = aAnYcst.zDWsfFRp();
                androidx.camera.core.impl.Ncz6mJ ncz6mJOsx7Pl0E = aAnYcst.osx7Pl0E();
                for (androidx.camera.core.impl.BcXKTU bcXKTU : ezDLbZDWsfFRp.yxejkub()) {
                    arrayList.add(androidx.camera.core.impl.XbU7b.eszJ2B0a(this.kTQyJgB.akPTh9t(iDhljW, ncz6mJOsx7Pl0E.getInputFormat(), bcXKTU.oZ7qYn(), ncz6mJOsx7Pl0E.bzHsCEa()), ncz6mJOsx7Pl0E.getInputFormat(), bcXKTU.oZ7qYn(), aAnYcst.ivfTYNl().aXYSYCVY(), aAnYcst.eLbhX59K(), aAnYcst.ivfTYNl().zDWsfFRp(), aAnYcst.ivfTYNl().dUI84(), aAnYcst.ivfTYNl().eLbhX59K(), ncz6mJOsx7Pl0E.hOK23P5()));
                }
            }
        }
        wodoxfe.HicDZW.dUI84(zzUok5);
        HashMap map = new HashMap();
        map.put(zzUok5.rjljd6i(), Collections.singletonList(zzUok5.ivfTYNl()));
        try {
            this.kTQyJgB.f4bPf(iDhljW, arrayList, map, false, false, false, false);
            wZvYQ("Surface combination with metering repeating supported!");
            return true;
        } catch (IllegalArgumentException e10) {
            akPTh9t("Surface combination with metering repeating  not supported!", e10);
            return false;
        }
    }

    public void yiLiUsMh(boolean z10) {
        wodoxfe.HicDZW.zPJpxWz(this.xINpNt2d == HicDZW.CLOSING || this.xINpNt2d == HicDZW.RELEASING || (this.xINpNt2d == HicDZW.REOPENING && this.ca3iT != 0), "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.xINpNt2d + " (error: " + baBvqf(this.ca3iT) + ")");
        sgCXktTD(z10);
        this.bBHqyf.dUI84();
    }

    @Override // androidx.camera.core.impl.QChIE25g
    public void yxejkub(Collection collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        final ArrayList arrayList2 = new ArrayList(jwHWK(arrayList));
        pGHyP(new ArrayList(arrayList));
        this.gmzPK.execute(new Runnable() { // from class: w1kfa9.Qq2TyU2J
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.o2Yc6s8(arrayList2);
            }
        });
    }

    @Override // nuw20tz.Sk4GIh.RFQ3AA8
    public void zDWsfFRp(nuw20tz.Sk4GIh sk4GIh) {
        wodoxfe.HicDZW.dUI84(sk4GIh);
        pv6OM(gbFHS2(sk4GIh), this.egwiL ? sk4GIh.mK94T() : sk4GIh.c1pvtY(), sk4GIh.q1ORKN(), sk4GIh.dUI84(), pXVfQS(sk4GIh));
    }

    @Override // androidx.camera.core.impl.QChIE25g
    public void zPJpxWz(boolean z10) {
        this.egwiL = z10;
    }

    public final kh5243.N1vNRFSd zgyCN88q() {
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.PGzD6265
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return Kuh1mAB7.rtsRj(this.eszJ2B0a, mY3jR);
            }
        });
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class GU39Hcg {
        public MY3jR eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes7.dex */
        public class MY3jR {
            public final AtomicBoolean aXYSYCVY = new AtomicBoolean(false);
            public final ScheduledFuture eszJ2B0a;

            public MY3jR() {
                this.eszJ2B0a = Kuh1mAB7.this.zYD7SXW6.schedule(new Runnable() { // from class: w1kfa9.ZQB7k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.zDWsfFRp();
                    }
                }, 2000L, TimeUnit.MILLISECONDS);
            }

            public void eLbhX59K() {
                this.aXYSYCVY.set(true);
                this.eszJ2B0a.cancel(true);
            }

            public final void ivfTYNl() {
                if (Kuh1mAB7.this.xINpNt2d == HicDZW.OPENING) {
                    Kuh1mAB7.this.wZvYQ("Camera onError timeout, reopen it.");
                    Kuh1mAB7.this.nZaGFW(HicDZW.REOPENING);
                    Kuh1mAB7.this.dNE3s.ivfTYNl();
                } else {
                    Kuh1mAB7.this.wZvYQ("Camera skip reopen at state: " + Kuh1mAB7.this.xINpNt2d);
                }
            }

            public boolean osx7Pl0E() {
                return this.aXYSYCVY.get();
            }

            public final void zDWsfFRp() {
                if (this.aXYSYCVY.getAndSet(true)) {
                    return;
                }
                Kuh1mAB7.this.gmzPK.execute(new Runnable() { // from class: w1kfa9.ZTkvew3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.ivfTYNl();
                    }
                });
            }
        }

        public GU39Hcg() {
            this.eszJ2B0a = null;
        }

        public void aXYSYCVY() {
            Kuh1mAB7.this.wZvYQ("Camera receive onErrorCallback");
            eszJ2B0a();
        }

        public boolean eLbhX59K() {
            MY3jR mY3jR = this.eszJ2B0a;
            return (mY3jR == null || mY3jR.osx7Pl0E()) ? false : true;
        }

        public void eszJ2B0a() {
            MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.eLbhX59K();
            }
            this.eszJ2B0a = null;
        }

        public void zDWsfFRp() {
            if (Kuh1mAB7.this.xINpNt2d != HicDZW.OPENING) {
                Kuh1mAB7.this.wZvYQ("Don't need the onError timeout handler.");
                return;
            }
            Kuh1mAB7.this.wZvYQ("Camera waiting for onError.");
            eszJ2B0a();
            this.eszJ2B0a = new MY3jR();
        }

        public /* synthetic */ GU39Hcg(Kuh1mAB7 kuh1mAB7, MY3jR mY3jR) {
            this();
        }
    }

    public final void ax4dV(boolean z10) {
        String str = COsHXoE.zSyGkPeIdg;
        if (!z10) {
            this.dNE3s.zDWsfFRp();
        }
        this.dNE3s.eszJ2B0a();
        this.qfNLGfG.eszJ2B0a();
        wZvYQ("Opening camera.");
        nZaGFW(HicDZW.OPENING);
        try {
            this.vo5p9AUA.osx7Pl0E(this.i2VlO.ivfTYNl(), this.gmzPK, kOOHmYh());
        } catch (androidx.camera.camera2.internal.compat.GU39Hcg e10) {
            wZvYQ(str + e10.getMessage());
            if (e10.getReason() != 10001) {
                this.qfNLGfG.zDWsfFRp();
            } else {
                rE2D9ww(HicDZW.INITIALIZED, nuw20tz.Jg4Z0Io9.MY3jR.aXYSYCVY(7, e10));
            }
        } catch (SecurityException e11) {
            wZvYQ(str + e11.getMessage());
            nZaGFW(HicDZW.REOPENING);
            this.dNE3s.ivfTYNl();
        } catch (RuntimeException e12) {
            akPTh9t("Unexpected error occurred when opening camera.", e12);
            rE2D9ww(HicDZW.OPENING_WITH_ERROR, nuw20tz.Jg4Z0Io9.MY3jR.eszJ2B0a(6));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class RFQ3AA8 implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ S9Hj6Bxi eszJ2B0a;

        public RFQ3AA8(S9Hj6Bxi s9Hj6Bxi) {
            this.eszJ2B0a = s9Hj6Bxi;
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            Kuh1mAB7.this.ytgMq.remove(this.eszJ2B0a);
            int iOrdinal = Kuh1mAB7.this.xINpNt2d.ordinal();
            if (iOrdinal != 1 && iOrdinal != 5) {
                if (iOrdinal != 6 && (iOrdinal != 7 || Kuh1mAB7.this.ca3iT == 0)) {
                    return;
                } else {
                    Kuh1mAB7.this.wZvYQ("Camera reopen required. Checking if the current camera can be closed safely.");
                }
            }
            if (Kuh1mAB7.this.ajI4U()) {
                Kuh1mAB7 kuh1mAB7 = Kuh1mAB7.this;
                if (kuh1mAB7.zigsCJW != null) {
                    kuh1mAB7.wZvYQ("closing camera");
                    androidx.camera.camera2.internal.compat.MY3jR.eszJ2B0a(Kuh1mAB7.this.zigsCJW);
                    Kuh1mAB7.this.zigsCJW = null;
                }
            }
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
        }
    }
}
