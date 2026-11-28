package w1kfa9;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.core.impl.utils.SurfaceUtil;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class KPH7ZX6 implements S9Hj6Bxi {
    public final List aXYSYCVY;
    public final Map dUI84;
    public final LNd998w eLbhX59K;
    public final Object eszJ2B0a;
    public NkLCk ivfTYNl;
    public final pahtxf.RkdvoZ jAM6dcNA;
    public final pahtxf.AXWzg4r mTWLV;
    public List oZ7qYn;
    public androidx.camera.core.impl.EzDLb osx7Pl0E;
    public androidx.concurrent.futures.RFQ3AA8.MY3jR q1ORKN;
    public kh5243.N1vNRFSd qLLw0g;
    public final n31mu2.XbU7b rJCQt16;
    public RFQ3AA8 rjljd6i;
    public final boolean rtsRj;
    public Map uTIfLNK0;
    public final pahtxf.XR9Xco uYRSwDm;
    public final pahtxf.IMpOqqn yxejkub;
    public NkLCk.MY3jR zDWsfFRp;
    public RFQ3AA8 zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class AAnYcst extends CameraCaptureSession.CaptureCallback {
        public AAnYcst() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            synchronized (KPH7ZX6.this.eszJ2B0a) {
                try {
                    androidx.camera.core.impl.EzDLb ezDLb = KPH7ZX6.this.osx7Pl0E;
                    if (ezDLb == null) {
                        return;
                    }
                    androidx.camera.core.impl.CuakH3s9 cuakH3s9QLLw0g = ezDLb.qLLw0g();
                    nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "Submit FLASH_MODE_OFF request");
                    KPH7ZX6 kph7zx6 = KPH7ZX6.this;
                    kph7zx6.ivfTYNl(Collections.singletonList(kph7zx6.yxejkub.eszJ2B0a(cuakH3s9QLLw0g)));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public final class LNd998w extends NkLCk.RFQ3AA8 {
        public LNd998w() {
        }

        @Override // w1kfa9.NkLCk.RFQ3AA8
        public void bsO5Vo(NkLCk nkLCk) {
            synchronized (KPH7ZX6.this.eszJ2B0a) {
                try {
                    if (KPH7ZX6.this.zPJpxWz.ordinal() == 0) {
                        throw new IllegalStateException("onReady() should not be possible in state: " + KPH7ZX6.this.zPJpxWz);
                    }
                    nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "CameraCaptureSession.onReady() " + KPH7ZX6.this.zPJpxWz);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // w1kfa9.NkLCk.RFQ3AA8
        public void n84TFkA9(NkLCk nkLCk) {
            synchronized (KPH7ZX6.this.eszJ2B0a) {
                try {
                    switch (KPH7ZX6.this.zPJpxWz) {
                        case UNINITIALIZED:
                        case RELEASED:
                        case INITIALIZED:
                        case GET_SURFACE:
                        case OPENED:
                            throw new IllegalStateException("onConfigured() should not be possible in state: " + KPH7ZX6.this.zPJpxWz);
                        case RELEASING:
                            nkLCk.close();
                            break;
                        case CLOSED:
                            KPH7ZX6.this.ivfTYNl = nkLCk;
                            break;
                        case OPENING:
                            KPH7ZX6.this.eTQUrp(RFQ3AA8.OPENED);
                            KPH7ZX6.this.ivfTYNl = nkLCk;
                            nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "Attempting to send capture request onConfigured");
                            KPH7ZX6 kph7zx6 = KPH7ZX6.this;
                            kph7zx6.eImdmIyv(kph7zx6.osx7Pl0E);
                            KPH7ZX6.this.c1pvtY();
                            break;
                    }
                    nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + KPH7ZX6.this.zPJpxWz);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // w1kfa9.NkLCk.RFQ3AA8
        /* JADX INFO: renamed from: sMxPLer */
        public void wtGiK9b(NkLCk nkLCk) {
            synchronized (KPH7ZX6.this.eszJ2B0a) {
                try {
                    if (KPH7ZX6.this.zPJpxWz == RFQ3AA8.UNINITIALIZED) {
                        throw new IllegalStateException("onSessionFinished() should not be possible in state: " + KPH7ZX6.this.zPJpxWz);
                    }
                    nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "onSessionFinished()");
                    KPH7ZX6.this.rtsRj();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // w1kfa9.NkLCk.RFQ3AA8
        public void oyaOvpOs(NkLCk nkLCk) {
            synchronized (KPH7ZX6.this.eszJ2B0a) {
                try {
                    switch (KPH7ZX6.this.zPJpxWz) {
                        case UNINITIALIZED:
                        case INITIALIZED:
                        case GET_SURFACE:
                        case OPENED:
                            throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + KPH7ZX6.this.zPJpxWz);
                        case RELEASED:
                            nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", jGfEYZZVjlBl.eZQzXbOmuBgQqt);
                            break;
                        case RELEASING:
                        case CLOSED:
                        case OPENING:
                            KPH7ZX6.this.rtsRj();
                            break;
                    }
                    nuw20tz.BcXKTU.eLbhX59K("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + KPH7ZX6.this.zPJpxWz);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        UNINITIALIZED,
        RELEASED,
        INITIALIZED,
        GET_SURFACE,
        RELEASING,
        CLOSED,
        OPENING,
        OPENED
    }

    public KPH7ZX6(n31mu2.XbU7b xbU7b) {
        this(xbU7b, false);
    }

    public static Map bsO5Vo(Collection collection) {
        HashMap map = new HashMap();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            androidx.camera.core.impl.EzDLb.XbU7b xbU7b = (androidx.camera.core.impl.EzDLb.XbU7b) it2.next();
            if (xbU7b.dUI84() > 0 && xbU7b.ivfTYNl().isEmpty()) {
                List arrayList = (List) map.get(Integer.valueOf(xbU7b.dUI84()));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(Integer.valueOf(xbU7b.dUI84()), arrayList);
                }
                arrayList.add(xbU7b);
            }
        }
        HashMap map2 = new HashMap();
        for (Integer num : map.keySet()) {
            num.intValue();
            if (((List) map.get(num)).size() >= 2) {
                map2.put(num, (List) map.get(num));
            }
        }
        return map2;
    }

    public static Map jAM6dcNA(Map map, Map map2) {
        HashMap map3 = new HashMap();
        for (Integer num : map.keySet()) {
            num.intValue();
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (androidx.camera.core.impl.EzDLb.XbU7b xbU7b : (List) map.get(num)) {
                SurfaceUtil.MY3jR mY3jREszJ2B0a = SurfaceUtil.eszJ2B0a((Surface) map2.get(xbU7b.osx7Pl0E()));
                if (i10 == 0) {
                    i10 = mY3jREszJ2B0a.eszJ2B0a;
                }
                I8loLBkM.eszJ2B0a();
                int i11 = mY3jREszJ2B0a.aXYSYCVY;
                int i12 = mY3jREszJ2B0a.eLbhX59K;
                String strZDWsfFRp = xbU7b.zDWsfFRp();
                Objects.requireNonNull(strZDWsfFRp);
                arrayList.add(EzDLb.eszJ2B0a(i11, i12, strZDWsfFRp));
            }
            if (i10 == 0 || arrayList.isEmpty()) {
                nuw20tz.BcXKTU.eLbhX59K("CaptureSession", "Skips to create instances for multi-resolution output. imageFormat: " + i10 + ", streamInfos size: " + arrayList.size());
            } else {
                List listCreateInstancesForMultiResolutionOutput = OutputConfiguration.createInstancesForMultiResolutionOutput(arrayList, i10);
                if (listCreateInstancesForMultiResolutionOutput != null) {
                    for (androidx.camera.core.impl.EzDLb.XbU7b xbU7b2 : (List) map.get(num)) {
                        OutputConfiguration outputConfiguration = (OutputConfiguration) listCreateInstancesForMultiResolutionOutput.remove(0);
                        outputConfiguration.addSurface((Surface) map2.get(xbU7b2.osx7Pl0E()));
                        map3.put(xbU7b2, new n31mu2.JQAVH(outputConfiguration));
                    }
                }
            }
        }
        return map3;
    }

    public static /* synthetic */ Object qLLw0g(KPH7ZX6 kph7zx6, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        String str;
        synchronized (kph7zx6.eszJ2B0a) {
            wodoxfe.HicDZW.zPJpxWz(kph7zx6.q1ORKN == null, "Release completer expected to be null");
            kph7zx6.q1ORKN = mY3jR;
            str = "Release[session=" + kph7zx6 + "]";
        }
        return str;
    }

    public static /* synthetic */ void uTIfLNK0(KPH7ZX6 kph7zx6, CameraCaptureSession cameraCaptureSession, int i10, boolean z10) {
        synchronized (kph7zx6.eszJ2B0a) {
            try {
                if (kph7zx6.zPJpxWz == RFQ3AA8.OPENED) {
                    kph7zx6.eImdmIyv(kph7zx6.osx7Pl0E);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ void zPJpxWz(KPH7ZX6 kph7zx6) {
        synchronized (kph7zx6.eszJ2B0a) {
            if (kph7zx6.aXYSYCVY.isEmpty()) {
                return;
            }
            try {
                kph7zx6.sMxPLer(kph7zx6.aXYSYCVY);
                kph7zx6.aXYSYCVY.clear();
            } catch (Throwable th2) {
                kph7zx6.aXYSYCVY.clear();
                throw th2;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[Catch: all -> 0x001a, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:29:0x008d, B:8:0x0010, B:11:0x0016, B:17:0x0025, B:16:0x001e, B:18:0x002a, B:20:0x0054, B:21:0x0058, B:23:0x005c, B:24:0x0067, B:25:0x0069, B:27:0x006b, B:28:0x0088, B:32:0x0094, B:33:0x00ac), top: B:38:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x005c A[Catch: all -> 0x001a, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:29:0x008d, B:8:0x0010, B:11:0x0016, B:17:0x0025, B:16:0x001e, B:18:0x002a, B:20:0x0054, B:21:0x0058, B:23:0x005c, B:24:0x0067, B:25:0x0069, B:27:0x006b, B:28:0x0088, B:32:0x0094, B:33:0x00ac), top: B:38:0x0003, inners: #0 }] */
    @Override // w1kfa9.S9Hj6Bxi
    public kh5243.N1vNRFSd aXYSYCVY(boolean z10) {
        synchronized (this.eszJ2B0a) {
            int iOrdinal = this.zPJpxWz.ordinal();
            if (iOrdinal == 0) {
                throw new IllegalStateException("release() should not be possible in state: " + this.zPJpxWz);
            }
            switch (iOrdinal) {
                case 2:
                    eTQUrp(RFQ3AA8.RELEASED);
                    return z4yzqcs.SFMiYa.mTWLV(null);
                case 3:
                    wodoxfe.HicDZW.oZ7qYn(this.zDWsfFRp, "The Opener shouldn't null in state:" + this.zPJpxWz);
                    this.zDWsfFRp.stop();
                    eTQUrp(RFQ3AA8.RELEASED);
                    return z4yzqcs.SFMiYa.mTWLV(null);
                case 4:
                    if (this.qLLw0g == null) {
                        this.qLLw0g = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.LV4CzgpJ
                            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                                return KPH7ZX6.qLLw0g(this.eszJ2B0a, mY3jR);
                            }
                        });
                    }
                    return this.qLLw0g;
                case 5:
                case 7:
                    NkLCk nkLCk = this.ivfTYNl;
                    if (nkLCk != null) {
                        if (z10) {
                            try {
                                nkLCk.ivfTYNl();
                            } catch (CameraAccessException e10) {
                                nuw20tz.BcXKTU.zDWsfFRp("CaptureSession", "Unable to abort captures.", e10);
                            }
                        }
                        this.ivfTYNl.close();
                        break;
                    }
                    eTQUrp(RFQ3AA8.RELEASING);
                    this.mTWLV.dUI84();
                    wodoxfe.HicDZW.oZ7qYn(this.zDWsfFRp, "The Opener shouldn't null in state:" + this.zPJpxWz);
                    if (this.zDWsfFRp.stop()) {
                        rtsRj();
                        return z4yzqcs.SFMiYa.mTWLV(null);
                    }
                    if (this.qLLw0g == null) {
                        this.qLLw0g = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.LV4CzgpJ
                            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                                return KPH7ZX6.qLLw0g(this.eszJ2B0a, mY3jR);
                            }
                        });
                    }
                    return this.qLLw0g;
                case 6:
                    eTQUrp(RFQ3AA8.RELEASING);
                    this.mTWLV.dUI84();
                    wodoxfe.HicDZW.oZ7qYn(this.zDWsfFRp, "The Opener shouldn't null in state:" + this.zPJpxWz);
                    if (this.zDWsfFRp.stop()) {
                        rtsRj();
                        return z4yzqcs.SFMiYa.mTWLV(null);
                    }
                    if (this.qLLw0g == null) {
                        this.qLLw0g = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.LV4CzgpJ
                            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                                return KPH7ZX6.qLLw0g(this.eszJ2B0a, mY3jR);
                            }
                        });
                    }
                    return this.qLLw0g;
                default:
                    return z4yzqcs.SFMiYa.mTWLV(null);
            }
        }
    }

    public void c1pvtY() {
        this.mTWLV.ivfTYNl().yxejkub(new Runnable() { // from class: w1kfa9.PxxW8Q1
            @Override // java.lang.Runnable
            public final void run() {
                KPH7ZX6.zPJpxWz(this.njNibPNp);
            }
        }, dqrdahh.MY3jR.eszJ2B0a());
    }

    @Override // w1kfa9.S9Hj6Bxi
    public void close() {
        synchronized (this.eszJ2B0a) {
            try {
                int iOrdinal = this.zPJpxWz.ordinal();
                if (iOrdinal == 0) {
                    throw new IllegalStateException("close() should not be possible in state: " + this.zPJpxWz);
                }
                if (iOrdinal == 2) {
                    eTQUrp(RFQ3AA8.RELEASED);
                } else if (iOrdinal == 3) {
                    wodoxfe.HicDZW.oZ7qYn(this.zDWsfFRp, "The Opener shouldn't null in state:" + this.zPJpxWz);
                    this.zDWsfFRp.stop();
                    eTQUrp(RFQ3AA8.RELEASED);
                } else if (iOrdinal == 6 || iOrdinal == 7) {
                    wodoxfe.HicDZW.oZ7qYn(this.zDWsfFRp, "The Opener shouldn't null in state:" + this.zPJpxWz);
                    this.zDWsfFRp.stop();
                    eTQUrp(RFQ3AA8.CLOSED);
                    this.mTWLV.dUI84();
                    this.osx7Pl0E = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // w1kfa9.S9Hj6Bxi
    public void dUI84() {
        ArrayList<androidx.camera.core.impl.CuakH3s9> arrayList;
        synchronized (this.eszJ2B0a) {
            try {
                if (this.aXYSYCVY.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(this.aXYSYCVY);
                    this.aXYSYCVY.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (arrayList != null) {
            for (androidx.camera.core.impl.CuakH3s9 cuakH3s9 : arrayList) {
                Iterator it2 = cuakH3s9.eLbhX59K().iterator();
                while (it2.hasNext()) {
                    ((androidx.camera.core.impl.NUIvmoc) it2.next()).eszJ2B0a(cuakH3s9.osx7Pl0E());
                }
            }
        }
    }

    public int eImdmIyv(androidx.camera.core.impl.EzDLb ezDLb) {
        synchronized (this.eszJ2B0a) {
            try {
                if (ezDLb == null) {
                    nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                    return -1;
                }
                if (this.zPJpxWz != RFQ3AA8.OPENED) {
                    nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                    return -1;
                }
                androidx.camera.core.impl.CuakH3s9 cuakH3s9QLLw0g = ezDLb.qLLw0g();
                if (cuakH3s9QLLw0g.rjljd6i().isEmpty()) {
                    nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                    try {
                        this.ivfTYNl.zPJpxWz();
                    } catch (CameraAccessException e10) {
                        nuw20tz.BcXKTU.eLbhX59K("CaptureSession", "Unable to access camera: " + e10.getMessage());
                        Thread.dumpStack();
                    }
                    return -1;
                }
                try {
                    nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "Issuing request for session.");
                    CaptureRequest captureRequestIvfTYNl = FOuNY.ivfTYNl(cuakH3s9QLLw0g, this.ivfTYNl.osx7Pl0E(), this.dUI84, true, this.jAM6dcNA);
                    if (captureRequestIvfTYNl == null) {
                        nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "Skipping issuing empty request for session.");
                        return -1;
                    }
                    CameraCaptureSession.CaptureCallback captureCallbackZDWsfFRp = this.mTWLV.zDWsfFRp(rJCQt16(cuakH3s9QLLw0g.eLbhX59K(), new CameraCaptureSession.CaptureCallback[0]));
                    if (ezDLb.uTIfLNK0() != 1) {
                        return this.ivfTYNl.uTIfLNK0(captureRequestIvfTYNl, captureCallbackZDWsfFRp);
                    }
                    return this.ivfTYNl.dUI84(this.ivfTYNl.uYRSwDm(captureRequestIvfTYNl), captureCallbackZDWsfFRp);
                } catch (CameraAccessException e11) {
                    nuw20tz.BcXKTU.eLbhX59K("CaptureSession", "Unable to access camera: " + e11.getMessage());
                    Thread.dumpStack();
                    return -1;
                }
                throw th;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // w1kfa9.S9Hj6Bxi
    public androidx.camera.core.impl.EzDLb eLbhX59K() {
        androidx.camera.core.impl.EzDLb ezDLb;
        synchronized (this.eszJ2B0a) {
            ezDLb = this.osx7Pl0E;
        }
        return ezDLb;
    }

    public final void eTQUrp(RFQ3AA8 rfq3aa8) {
        if (rfq3aa8.ordinal() > this.rjljd6i.ordinal()) {
            this.rjljd6i = rfq3aa8;
        }
        this.zPJpxWz = rfq3aa8;
        if (!zsspz4.MY3jR.oZ7qYn() || this.rjljd6i.ordinal() < RFQ3AA8.GET_SURFACE.ordinal()) {
            return;
        }
        zsspz4.MY3jR.zPJpxWz("CX:C2State[" + String.format("CaptureSession@%x", Integer.valueOf(hashCode())) + "]", rfq3aa8.ordinal());
    }

    @Override // w1kfa9.S9Hj6Bxi
    public kh5243.N1vNRFSd eszJ2B0a(final androidx.camera.core.impl.EzDLb ezDLb, final CameraDevice cameraDevice, NkLCk.MY3jR mY3jR) {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.zPJpxWz.ordinal() == 2) {
                    eTQUrp(RFQ3AA8.GET_SURFACE);
                    ArrayList arrayList = new ArrayList(ezDLb.yxejkub());
                    this.oZ7qYn = arrayList;
                    this.zDWsfFRp = mY3jR;
                    z4yzqcs.LNd998w lNd998wMTWLV = z4yzqcs.LNd998w.aXYSYCVY(mY3jR.yxejkub(arrayList, SprintConfig.DEFAULT_CACHE_TIMEOUT)).mTWLV(new z4yzqcs.MY3jR() { // from class: w1kfa9.GAJbYy
                        @Override // z4yzqcs.MY3jR
                        public final kh5243.N1vNRFSd apply(Object obj) {
                            return this.eszJ2B0a.mK94T((List) obj, ezDLb, cameraDevice);
                        }
                    }, this.zDWsfFRp.eszJ2B0a());
                    z4yzqcs.SFMiYa.zPJpxWz(lNd998wMTWLV, new MY3jR(), this.zDWsfFRp.eszJ2B0a());
                    return z4yzqcs.SFMiYa.rtsRj(lNd998wMTWLV);
                }
                nuw20tz.BcXKTU.eLbhX59K("CaptureSession", "Open not allowed in state: " + this.zPJpxWz);
                return z4yzqcs.SFMiYa.uYRSwDm(new IllegalStateException("open() should not allow the state: " + this.zPJpxWz));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // w1kfa9.S9Hj6Bxi
    public void ivfTYNl(List list) {
        synchronized (this.eszJ2B0a) {
            try {
                switch (this.zPJpxWz) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.zPJpxWz);
                    case RELEASED:
                    case RELEASING:
                    case CLOSED:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENING:
                        this.aXYSYCVY.addAll(list);
                        break;
                    case OPENED:
                        this.aXYSYCVY.addAll(list);
                        c1pvtY();
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final kh5243.N1vNRFSd mK94T(List list, androidx.camera.core.impl.EzDLb ezDLb, CameraDevice cameraDevice) {
        synchronized (this.eszJ2B0a) {
            try {
                int iOrdinal = this.zPJpxWz.ordinal();
                if (iOrdinal == 0 || iOrdinal == 7 || iOrdinal == 2) {
                    return z4yzqcs.SFMiYa.uYRSwDm(new IllegalStateException("openCaptureSession() should not be possible in state: " + this.zPJpxWz));
                }
                if (iOrdinal != 3) {
                    return z4yzqcs.SFMiYa.uYRSwDm(new CancellationException("openCaptureSession() not execute in state: " + this.zPJpxWz));
                }
                this.dUI84.clear();
                for (int i10 = 0; i10 < list.size(); i10++) {
                    this.dUI84.put((androidx.camera.core.impl.BcXKTU) this.oZ7qYn.get(i10), (Surface) list.get(i10));
                }
                eTQUrp(RFQ3AA8.OPENING);
                nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "Opening capture session.");
                NkLCk.RFQ3AA8 rfq3aa8EImdmIyv = BB13E1gA.eImdmIyv(this.eLbhX59K, new BB13E1gA.MY3jR(ezDLb.q1ORKN()));
                n0wir8t.MY3jR mY3jR = new n0wir8t.MY3jR(ezDLb.dUI84());
                androidx.camera.core.impl.CuakH3s9.MY3jR mY3jRQLLw0g = androidx.camera.core.impl.CuakH3s9.MY3jR.qLLw0g(ezDLb.qLLw0g());
                Map map = new HashMap();
                if (this.rtsRj && Build.VERSION.SDK_INT >= 35) {
                    map = jAM6dcNA(bsO5Vo(ezDLb.rjljd6i()), this.dUI84);
                }
                ArrayList arrayList = new ArrayList();
                String strOFBLnx7 = mY3jR.oFBLnx7(null);
                for (androidx.camera.core.impl.EzDLb.XbU7b xbU7b : ezDLb.rjljd6i()) {
                    n31mu2.JQAVH jqavhOyaOvpOs = (!this.rtsRj || Build.VERSION.SDK_INT < 35) ? null : (n31mu2.JQAVH) map.get(xbU7b);
                    if (jqavhOyaOvpOs == null) {
                        jqavhOyaOvpOs = oyaOvpOs(xbU7b, this.dUI84, strOFBLnx7);
                        if (this.uTIfLNK0.containsKey(xbU7b.osx7Pl0E())) {
                            jqavhOyaOvpOs.oZ7qYn(((Long) this.uTIfLNK0.get(xbU7b.osx7Pl0E())).longValue());
                        }
                    }
                    arrayList.add(jqavhOyaOvpOs);
                }
                n31mu2.VI3TfJlk vI3TfJlkAXYSYCVY = this.zDWsfFRp.aXYSYCVY(ezDLb.uTIfLNK0(), n84TFkA9(arrayList), rfq3aa8EImdmIyv);
                if (ezDLb.mTWLV() == 5 && ezDLb.oZ7qYn() != null) {
                    vI3TfJlkAXYSYCVY.osx7Pl0E(n31mu2.HicDZW.aXYSYCVY(ezDLb.oZ7qYn()));
                }
                try {
                    CaptureRequest captureRequestOsx7Pl0E = FOuNY.osx7Pl0E(mY3jRQLLw0g.oZ7qYn(), cameraDevice, this.jAM6dcNA);
                    if (captureRequestOsx7Pl0E != null) {
                        vI3TfJlkAXYSYCVY.dUI84(captureRequestOsx7Pl0E);
                    }
                    return this.zDWsfFRp.mTWLV(cameraDevice, vI3TfJlkAXYSYCVY, this.oZ7qYn);
                } catch (CameraAccessException e10) {
                    return z4yzqcs.SFMiYa.uYRSwDm(e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final int mTWLV(List list, IGWlX iGWlX) {
        IGWlX iGWlX2 = new IGWlX();
        Iterator it2 = list.iterator();
        int iOZ7qYn = -1;
        while (it2.hasNext()) {
            CaptureRequest captureRequest = (CaptureRequest) it2.next();
            NkLCk nkLCk = this.ivfTYNl;
            Objects.requireNonNull(nkLCk);
            List listUYRSwDm = nkLCk.uYRSwDm(captureRequest);
            Iterator it3 = listUYRSwDm.iterator();
            while (it3.hasNext()) {
                iGWlX2.eszJ2B0a((CaptureRequest) it3.next(), Collections.singletonList(new NrgHOGN(captureRequest, iGWlX)));
            }
            iOZ7qYn = this.ivfTYNl.oZ7qYn(listUYRSwDm, iGWlX2);
        }
        return iOZ7qYn;
    }

    public final List n84TFkA9(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            n31mu2.JQAVH jqavh = (n31mu2.JQAVH) it2.next();
            if (!arrayList.contains(jqavh.zDWsfFRp())) {
                arrayList.add(jqavh.zDWsfFRp());
                arrayList2.add(jqavh);
            }
        }
        return arrayList2;
    }

    @Override // w1kfa9.S9Hj6Bxi
    public List oZ7qYn() {
        List listUnmodifiableList;
        synchronized (this.eszJ2B0a) {
            listUnmodifiableList = Collections.unmodifiableList(this.aXYSYCVY);
        }
        return listUnmodifiableList;
    }

    @Override // w1kfa9.S9Hj6Bxi
    public boolean osx7Pl0E() {
        boolean z10;
        synchronized (this.eszJ2B0a) {
            try {
                RFQ3AA8 rfq3aa8 = this.zPJpxWz;
                z10 = rfq3aa8 == RFQ3AA8.OPENED || rfq3aa8 == RFQ3AA8.OPENING;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    public final n31mu2.JQAVH oyaOvpOs(androidx.camera.core.impl.EzDLb.XbU7b xbU7b, Map map, String str) {
        long jLongValue;
        DynamicRangeProfiles dynamicRangeProfilesZDWsfFRp;
        Surface surface = (Surface) map.get(xbU7b.osx7Pl0E());
        wodoxfe.HicDZW.oZ7qYn(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        n31mu2.JQAVH jqavh = new n31mu2.JQAVH(xbU7b.dUI84(), surface);
        if (str != null) {
            jqavh.dUI84(str);
        } else {
            jqavh.dUI84(xbU7b.zDWsfFRp());
        }
        if (xbU7b.eLbhX59K() == 0) {
            jqavh.osx7Pl0E(1);
        } else if (xbU7b.eLbhX59K() == 1) {
            jqavh.osx7Pl0E(2);
        }
        if (!xbU7b.ivfTYNl().isEmpty()) {
            jqavh.aXYSYCVY();
            Iterator it2 = xbU7b.ivfTYNl().iterator();
            while (it2.hasNext()) {
                Surface surface2 = (Surface) map.get((androidx.camera.core.impl.BcXKTU) it2.next());
                wodoxfe.HicDZW.oZ7qYn(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                jqavh.eszJ2B0a(surface2);
            }
        }
        if (Build.VERSION.SDK_INT < 33 || (dynamicRangeProfilesZDWsfFRp = this.rJCQt16.zDWsfFRp()) == null) {
            jLongValue = 1;
        } else {
            nuw20tz.AfGFIA afGFIAAXYSYCVY = xbU7b.aXYSYCVY();
            Long lEszJ2B0a = n31mu2.LNd998w.eszJ2B0a(afGFIAAXYSYCVY, dynamicRangeProfilesZDWsfFRp);
            if (lEszJ2B0a == null) {
                nuw20tz.BcXKTU.eLbhX59K("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + afGFIAAXYSYCVY);
                jLongValue = 1;
            } else {
                jLongValue = lEszJ2B0a.longValue();
            }
        }
        jqavh.ivfTYNl(jLongValue);
        return jqavh;
    }

    public final CameraCaptureSession.CaptureCallback rJCQt16(List list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(DuA2vx.eszJ2B0a((androidx.camera.core.impl.NUIvmoc) it2.next()));
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return ZnYtB8l.eszJ2B0a(arrayList);
    }

    @Override // w1kfa9.S9Hj6Bxi
    public void rjljd6i(Map map) {
        synchronized (this.eszJ2B0a) {
            this.uTIfLNK0 = map;
        }
    }

    public void rtsRj() {
        RFQ3AA8 rfq3aa8 = this.zPJpxWz;
        RFQ3AA8 rfq3aa9 = RFQ3AA8.RELEASED;
        if (rfq3aa8 == rfq3aa9) {
            nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        eTQUrp(rfq3aa9);
        this.ivfTYNl = null;
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.q1ORKN;
        if (mY3jR != null) {
            mY3jR.eLbhX59K(null);
            this.q1ORKN = null;
        }
    }

    public int sMxPLer(List list) {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.zPJpxWz != RFQ3AA8.OPENED) {
                    nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                    return -1;
                }
                if (list.isEmpty()) {
                    return -1;
                }
                try {
                    IGWlX iGWlX = new IGWlX();
                    ArrayList arrayList = new ArrayList();
                    nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "Issuing capture request.");
                    Iterator it2 = list.iterator();
                    boolean z10 = false;
                    while (it2.hasNext()) {
                        androidx.camera.core.impl.CuakH3s9 cuakH3s9 = (androidx.camera.core.impl.CuakH3s9) it2.next();
                        if (!cuakH3s9.rjljd6i().isEmpty()) {
                            Iterator it3 = cuakH3s9.rjljd6i().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    if (cuakH3s9.qLLw0g() == 2) {
                                        z10 = true;
                                    }
                                    androidx.camera.core.impl.CuakH3s9.MY3jR mY3jRQLLw0g = androidx.camera.core.impl.CuakH3s9.MY3jR.qLLw0g(cuakH3s9);
                                    if (cuakH3s9.qLLw0g() == 5 && cuakH3s9.zDWsfFRp() != null) {
                                        mY3jRQLLw0g.mTWLV(cuakH3s9.zDWsfFRp());
                                    }
                                    androidx.camera.core.impl.EzDLb ezDLb = this.osx7Pl0E;
                                    if (ezDLb != null) {
                                        mY3jRQLLw0g.ivfTYNl(ezDLb.qLLw0g().dUI84());
                                    }
                                    mY3jRQLLw0g.ivfTYNl(cuakH3s9.dUI84());
                                    CaptureRequest captureRequestIvfTYNl = FOuNY.ivfTYNl(mY3jRQLLw0g.oZ7qYn(), this.ivfTYNl.osx7Pl0E(), this.dUI84, false, this.jAM6dcNA);
                                    if (captureRequestIvfTYNl != null) {
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator it4 = cuakH3s9.eLbhX59K().iterator();
                                        while (it4.hasNext()) {
                                            DuA2vx.aXYSYCVY((androidx.camera.core.impl.NUIvmoc) it4.next(), arrayList2);
                                        }
                                        iGWlX.eszJ2B0a(captureRequestIvfTYNl, arrayList2);
                                        arrayList.add(captureRequestIvfTYNl);
                                        break;
                                    }
                                    nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "Skipping issuing request without surface.");
                                    return -1;
                                }
                                androidx.camera.core.impl.BcXKTU bcXKTU = (androidx.camera.core.impl.BcXKTU) it3.next();
                                if (!this.dUI84.containsKey(bcXKTU)) {
                                    nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "Skipping capture request with invalid surface: " + bcXKTU);
                                    break;
                                }
                            }
                        } else {
                            nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "Skipping issuing empty capture request.");
                        }
                    }
                    if (arrayList.isEmpty()) {
                        nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "Skipping issuing burst request due to no valid request elements");
                        return -1;
                    }
                    if (this.uYRSwDm.eszJ2B0a(arrayList, z10)) {
                        this.ivfTYNl.zPJpxWz();
                        iGWlX.eLbhX59K(new IGWlX.MY3jR() { // from class: w1kfa9.SiyNFU
                            @Override // w1kfa9.IGWlX.MY3jR
                            public final void eszJ2B0a(CameraCaptureSession cameraCaptureSession, int i10, boolean z11) {
                                KPH7ZX6.uTIfLNK0(this.eszJ2B0a, cameraCaptureSession, i10, z11);
                            }
                        });
                    }
                    if (this.yxejkub.aXYSYCVY(arrayList, z10)) {
                        iGWlX.eszJ2B0a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new AAnYcst()));
                    }
                    androidx.camera.core.impl.EzDLb ezDLb2 = this.osx7Pl0E;
                    if (ezDLb2 == null || ezDLb2.uTIfLNK0() != 1) {
                        return this.ivfTYNl.oZ7qYn(arrayList, iGWlX);
                    }
                    return mTWLV(arrayList, iGWlX);
                } catch (CameraAccessException e10) {
                    nuw20tz.BcXKTU.eLbhX59K("CaptureSession", "Unable to access camera: " + e10.getMessage());
                    Thread.dumpStack();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // w1kfa9.S9Hj6Bxi
    public void zDWsfFRp(androidx.camera.core.impl.EzDLb ezDLb) {
        synchronized (this.eszJ2B0a) {
            try {
                switch (this.zPJpxWz) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: " + this.zPJpxWz);
                    case RELEASED:
                    case RELEASING:
                    case CLOSED:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENING:
                        this.osx7Pl0E = ezDLb;
                        break;
                    case OPENED:
                        this.osx7Pl0E = ezDLb;
                        if (ezDLb == null) {
                            return;
                        }
                        if (!this.dUI84.keySet().containsAll(ezDLb.yxejkub())) {
                            nuw20tz.BcXKTU.eLbhX59K("CaptureSession", "Does not have the proper configured lists");
                            return;
                        } else {
                            nuw20tz.BcXKTU.eszJ2B0a("CaptureSession", "Attempting to submit CaptureRequest after setting");
                            eImdmIyv(this.osx7Pl0E);
                        }
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public KPH7ZX6(n31mu2.XbU7b xbU7b, boolean z10) {
        this(xbU7b, new androidx.camera.core.impl.DuA2vx(Collections.EMPTY_LIST), z10, null);
    }

    public KPH7ZX6(n31mu2.XbU7b xbU7b, androidx.camera.core.impl.DuA2vx duA2vx, oyh4h.HicDZW hicDZW) {
        this(xbU7b, duA2vx, false, hicDZW);
    }

    public KPH7ZX6(n31mu2.XbU7b xbU7b, androidx.camera.core.impl.DuA2vx duA2vx, boolean z10, oyh4h.HicDZW hicDZW) {
        this.eszJ2B0a = new Object();
        this.aXYSYCVY = new ArrayList();
        this.dUI84 = new HashMap();
        this.oZ7qYn = Collections.EMPTY_LIST;
        RFQ3AA8 rfq3aa8 = RFQ3AA8.UNINITIALIZED;
        this.rjljd6i = rfq3aa8;
        this.zPJpxWz = rfq3aa8;
        this.uTIfLNK0 = new HashMap();
        this.uYRSwDm = new pahtxf.XR9Xco();
        this.yxejkub = new pahtxf.IMpOqqn();
        eTQUrp(RFQ3AA8.INITIALIZED);
        this.rJCQt16 = xbU7b;
        this.eLbhX59K = new LNd998w();
        this.mTWLV = new pahtxf.AXWzg4r(duA2vx.eszJ2B0a(CaptureNoResponseQuirk.class));
        this.jAM6dcNA = new pahtxf.RkdvoZ(duA2vx);
        this.rtsRj = z10;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR implements z4yzqcs.RFQ3AA8 {
        public MY3jR() {
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            synchronized (KPH7ZX6.this.eszJ2B0a) {
                try {
                    KPH7ZX6.this.zDWsfFRp.stop();
                    int iOrdinal = KPH7ZX6.this.zPJpxWz.ordinal();
                    if ((iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 6) && !(th2 instanceof CancellationException)) {
                        nuw20tz.BcXKTU.uTIfLNK0("CaptureSession", "Opening session with fail " + KPH7ZX6.this.zPJpxWz, th2);
                        KPH7ZX6.this.rtsRj();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }
}
