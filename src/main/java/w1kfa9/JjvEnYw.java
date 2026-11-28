package w1kfa9;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class JjvEnYw extends SSStvurU {
    public final pahtxf.Jg4Z0Io9 bsO5Vo;
    public kh5243.N1vNRFSd jAM6dcNA;
    public final Object mTWLV;
    public final pahtxf.AXWzg4r n84TFkA9;
    public final pahtxf.GU39Hcg oyaOvpOs;
    public List rJCQt16;
    public final pahtxf.HicDZW rtsRj;
    public final AtomicBoolean sMxPLer;
    public final ScheduledExecutorService yxejkub;

    public JjvEnYw(androidx.camera.core.impl.DuA2vx duA2vx, androidx.camera.core.impl.DuA2vx duA2vx2, JnxaAci jnxaAci, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(jnxaAci, executor, scheduledExecutorService, handler);
        this.mTWLV = new Object();
        this.sMxPLer = new AtomicBoolean(false);
        this.rtsRj = new pahtxf.HicDZW(duA2vx, duA2vx2);
        this.n84TFkA9 = new pahtxf.AXWzg4r(duA2vx.eszJ2B0a(CaptureSessionStuckQuirk.class) || duA2vx.eszJ2B0a(IncorrectCaptureStateQuirk.class));
        this.oyaOvpOs = new pahtxf.GU39Hcg(duA2vx2);
        this.bsO5Vo = new pahtxf.Jg4Z0Io9(duA2vx2);
        this.yxejkub = scheduledExecutorService;
    }

    public static /* synthetic */ kh5243.N1vNRFSd ceTXybVl(JjvEnYw jjvEnYw, CameraDevice cameraDevice, n31mu2.VI3TfJlk vI3TfJlk, List list, List list2) {
        if (jjvEnYw.bsO5Vo.eszJ2B0a()) {
            jjvEnYw.f4bPf();
        }
        jjvEnYw.myMyVU("start openCaptureSession");
        return super.mTWLV(cameraDevice, vI3TfJlk, list);
    }

    public static /* synthetic */ void d3penA(JjvEnYw jjvEnYw) {
        jjvEnYw.myMyVU("Session call super.close()");
        super.close();
    }

    @Override // w1kfa9.SSStvurU, w1kfa9.NkLCk
    public void close() {
        if (!this.sMxPLer.compareAndSet(false, true)) {
            myMyVU("close() has been called. Skip this invocation.");
            return;
        }
        if (this.bsO5Vo.eszJ2B0a()) {
            try {
                myMyVU("Call abortCaptures() before closing session.");
                ivfTYNl();
            } catch (Exception e10) {
                myMyVU("Exception when calling abortCaptures()" + e10);
            }
        }
        myMyVU("Session call close()");
        this.n84TFkA9.ivfTYNl().yxejkub(new Runnable() { // from class: w1kfa9.Sg6cNNJ
            @Override // java.lang.Runnable
            public final void run() {
                JjvEnYw.d3penA(this.njNibPNp);
            }
        }, eszJ2B0a());
    }

    public final void f4bPf() {
        Iterator it2 = this.aXYSYCVY.zDWsfFRp().iterator();
        while (it2.hasNext()) {
            ((NkLCk) it2.next()).close();
        }
    }

    @Override // w1kfa9.SSStvurU, w1kfa9.NkLCk.MY3jR
    public kh5243.N1vNRFSd mTWLV(final CameraDevice cameraDevice, final n31mu2.VI3TfJlk vI3TfJlk, final List list) {
        kh5243.N1vNRFSd n1vNRFSdRtsRj;
        synchronized (this.mTWLV) {
            try {
                List listZDWsfFRp = this.aXYSYCVY.zDWsfFRp();
                ArrayList arrayList = new ArrayList();
                Iterator it2 = listZDWsfFRp.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((NkLCk) it2.next()).qLLw0g());
                }
                kh5243.N1vNRFSd n1vNRFSdSMxPLer = z4yzqcs.SFMiYa.sMxPLer(arrayList);
                this.jAM6dcNA = n1vNRFSdSMxPLer;
                n1vNRFSdRtsRj = z4yzqcs.SFMiYa.rtsRj(z4yzqcs.LNd998w.aXYSYCVY(n1vNRFSdSMxPLer).mTWLV(new z4yzqcs.MY3jR() { // from class: w1kfa9.H2DWl
                    @Override // z4yzqcs.MY3jR
                    public final kh5243.N1vNRFSd apply(Object obj) {
                        return JjvEnYw.ceTXybVl(this.eszJ2B0a, cameraDevice, vI3TfJlk, list, (List) obj);
                    }
                }, eszJ2B0a()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return n1vNRFSdRtsRj;
    }

    public void myMyVU(String str) {
        nuw20tz.BcXKTU.eszJ2B0a("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    @Override // w1kfa9.SSStvurU, w1kfa9.NkLCk.RFQ3AA8
    public void n84TFkA9(NkLCk nkLCk) {
        myMyVU("Session onConfigured()");
        this.oyaOvpOs.eLbhX59K(nkLCk, this.aXYSYCVY.ivfTYNl(), this.aXYSYCVY.zDWsfFRp(), new pahtxf.GU39Hcg.MY3jR() { // from class: w1kfa9.IY86dI
            @Override // pahtxf.GU39Hcg.MY3jR
            public final void eszJ2B0a(NkLCk nkLCk2) {
                super/*w1kfa9.SSStvurU*/.n84TFkA9(nkLCk2);
            }
        });
    }

    @Override // w1kfa9.SSStvurU, w1kfa9.NkLCk
    public int oZ7qYn(List list, CameraCaptureSession.CaptureCallback captureCallback) {
        return super.oZ7qYn(list, this.n84TFkA9.zDWsfFRp(captureCallback));
    }

    @Override // w1kfa9.SSStvurU, w1kfa9.NkLCk
    public void q1ORKN() {
        super.q1ORKN();
        this.n84TFkA9.dUI84();
    }

    @Override // w1kfa9.NkLCk
    public kh5243.N1vNRFSd qLLw0g() {
        return z4yzqcs.SFMiYa.jAM6dcNA(SFConstants.SF_INFO_BAR_SWITCHING_DELAY, this.yxejkub, this.n84TFkA9.ivfTYNl());
    }

    @Override // w1kfa9.SSStvurU, w1kfa9.NkLCk.RFQ3AA8
    public void rtsRj(NkLCk nkLCk) {
        synchronized (this.mTWLV) {
            this.rtsRj.eszJ2B0a(this.rJCQt16);
        }
        myMyVU("onClosed()");
        super.rtsRj(nkLCk);
    }

    @Override // w1kfa9.SSStvurU, w1kfa9.NkLCk.MY3jR
    public boolean stop() {
        boolean zStop;
        synchronized (this.mTWLV) {
            try {
                if (fk0tr()) {
                    this.rtsRj.eszJ2B0a(this.rJCQt16);
                } else {
                    kh5243.N1vNRFSd n1vNRFSd = this.jAM6dcNA;
                    if (n1vNRFSd != null) {
                        n1vNRFSd.cancel(true);
                    }
                }
                zStop = super.stop();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zStop;
    }

    @Override // w1kfa9.SSStvurU, w1kfa9.NkLCk
    public int uTIfLNK0(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        return super.uTIfLNK0(captureRequest, this.n84TFkA9.zDWsfFRp(captureCallback));
    }

    @Override // w1kfa9.SSStvurU, w1kfa9.NkLCk.MY3jR
    public kh5243.N1vNRFSd yxejkub(List list, long j10) {
        kh5243.N1vNRFSd n1vNRFSdYxejkub;
        synchronized (this.mTWLV) {
            this.rJCQt16 = list;
            n1vNRFSdYxejkub = super.yxejkub(list, j10);
        }
        return n1vNRFSdYxejkub;
    }

    @Override // w1kfa9.SSStvurU, w1kfa9.NkLCk
    public void zDWsfFRp(int i10) {
        super.zDWsfFRp(i10);
        if (i10 == 5) {
            synchronized (this.mTWLV) {
                try {
                    if (fk0tr() && this.rJCQt16 != null) {
                        myMyVU("Close DeferrableSurfaces for CameraDevice error.");
                        Iterator it2 = this.rJCQt16.iterator();
                        while (it2.hasNext()) {
                            ((androidx.camera.core.impl.BcXKTU) it2.next()).zDWsfFRp();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
