package w1kfa9;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VX4rr implements androidx.camera.core.impl.UjGBKKw {
    public final androidx.camera.camera2.internal.compat.GMtmhHQ aXYSYCVY;
    public final oyh4h.GU39Hcg eLbhX59K;
    public final String eszJ2B0a;
    public LksRT6 ivfTYNl;
    public final androidx.camera.core.impl.DuA2vx q1ORKN;
    public final androidx.camera.core.impl.Ctz0A uTIfLNK0;
    public final androidx.camera.camera2.internal.compat.CWlPQz9u uYRSwDm;
    public final o6e1e5.VVpVRy yxejkub;
    public final irvr1b.JmXmcSi zPJpxWz;
    public final Object zDWsfFRp = new Object();
    public irvr1b.JmXmcSi osx7Pl0E = null;
    public irvr1b.JmXmcSi dUI84 = null;
    public irvr1b.JmXmcSi oZ7qYn = null;
    public irvr1b.JmXmcSi rjljd6i = null;
    public List qLLw0g = null;

    public VX4rr(String str, androidx.camera.camera2.internal.compat.CWlPQz9u cWlPQz9u, o6e1e5.VVpVRy vVpVRy) {
        String str2 = (String) wodoxfe.HicDZW.dUI84(str);
        this.eszJ2B0a = str2;
        this.uYRSwDm = cWlPQz9u;
        androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQELbhX59K = cWlPQz9u.eLbhX59K(str2);
        this.aXYSYCVY = gMtmhHQELbhX59K;
        this.eLbhX59K = new oyh4h.GU39Hcg(this);
        androidx.camera.core.impl.DuA2vx duA2vxEszJ2B0a = h0lz8lnm.MY3jR.eszJ2B0a(str, gMtmhHQELbhX59K);
        this.q1ORKN = duA2vxEszJ2B0a;
        this.uTIfLNK0 = new MNBnd(str, duA2vxEszJ2B0a);
        this.zPJpxWz = new irvr1b.JmXmcSi(nuw20tz.Jg4Z0Io9.eszJ2B0a(nuw20tz.Jg4Z0Io9.AAnYcst.CLOSED));
        this.yxejkub = vVpVRy;
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public Set aXYSYCVY() {
        return n31mu2.XbU7b.eszJ2B0a(this.aXYSYCVY).eLbhX59K();
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public boolean bsO5Vo() {
        int[] iArr = (int[]) this.aXYSYCVY.eszJ2B0a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void ceTXybVl() {
        d3penA();
    }

    public final void d3penA() {
        String str;
        int iFk0tr = fk0tr();
        if (iFk0tr == 0) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (iFk0tr == 1) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (iFk0tr == 2) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (iFk0tr == 3) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        } else if (iFk0tr != 4) {
            str = "Unknown value: " + iFk0tr;
        } else {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        }
        nuw20tz.BcXKTU.ivfTYNl("Camera2CameraInfo", "Device Level: " + str);
    }

    @Override // nuw20tz.AXWzg4r
    public nuw20tz.RNKsLmd eImdmIyv() {
        synchronized (this.zDWsfFRp) {
            try {
                LksRT6 lksRT6 = this.ivfTYNl;
                if (lksRT6 == null) {
                    return TEyEX.ivfTYNl(this.aXYSYCVY);
                }
                return lksRT6.ceTXybVl().osx7Pl0E();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // nuw20tz.AXWzg4r
    public androidx.lifecycle.ZKBAd eLbhX59K() {
        return this.zPJpxWz;
    }

    @Override // nuw20tz.AXWzg4r
    public String eTQUrp() {
        return fk0tr() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    public void egsKh(LksRT6 lksRT6) {
        synchronized (this.zDWsfFRp) {
            try {
                this.ivfTYNl = lksRT6;
                irvr1b.JmXmcSi jmXmcSi = this.rjljd6i;
                if (jmXmcSi != null) {
                    jmXmcSi.osx7Pl0E(lksRT6.kOOHmYh().zPJpxWz());
                }
                irvr1b.JmXmcSi jmXmcSi2 = this.osx7Pl0E;
                if (jmXmcSi2 != null) {
                    jmXmcSi2.osx7Pl0E(this.ivfTYNl.bzHsCEa().dUI84());
                }
                irvr1b.JmXmcSi jmXmcSi3 = this.dUI84;
                if (jmXmcSi3 != null) {
                    jmXmcSi3.osx7Pl0E(this.ivfTYNl.bzHsCEa().oZ7qYn());
                }
                irvr1b.JmXmcSi jmXmcSi4 = this.oZ7qYn;
                if (jmXmcSi4 != null) {
                    jmXmcSi4.osx7Pl0E(this.ivfTYNl.myMyVU().eLbhX59K());
                }
                List<Pair> list = this.qLLw0g;
                if (list != null) {
                    for (Pair pair : list) {
                        this.ivfTYNl.jdF33N((Executor) pair.second, (androidx.camera.core.impl.NUIvmoc) pair.first);
                    }
                    this.qLLw0g = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ceTXybVl();
    }

    @Override // nuw20tz.AXWzg4r
    public int eszJ2B0a() {
        Integer num = (Integer) this.aXYSYCVY.eszJ2B0a(CameraCharacteristics.LENS_FACING);
        wodoxfe.HicDZW.aXYSYCVY(num != null, "Unable to get the lens facing of the camera.");
        return PEHS84h.eszJ2B0a(num.intValue());
    }

    public void f4bPf(androidx.lifecycle.ZKBAd zKBAd) {
        this.zPJpxWz.osx7Pl0E(zKBAd);
    }

    public int fk0tr() {
        Integer num = (Integer) this.aXYSYCVY.eszJ2B0a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        wodoxfe.HicDZW.dUI84(num);
        return num.intValue();
    }

    public int gA0EO() {
        Integer num = (Integer) this.aXYSYCVY.eszJ2B0a(CameraCharacteristics.SENSOR_ORIENTATION);
        wodoxfe.HicDZW.dUI84(num);
        return num.intValue();
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public String ivfTYNl() {
        return this.eszJ2B0a;
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public Object jAM6dcNA() {
        return this.aXYSYCVY.zPJpxWz();
    }

    public androidx.camera.camera2.internal.compat.GMtmhHQ jdF33N() {
        return this.aXYSYCVY;
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public androidx.camera.core.impl.DfHk7 mK94T() {
        Integer num = (Integer) this.aXYSYCVY.eszJ2B0a(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE);
        wodoxfe.HicDZW.dUI84(num);
        return num.intValue() != 1 ? androidx.camera.core.impl.DfHk7.UPTIME : androidx.camera.core.impl.DfHk7.REALTIME;
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public Rect mTWLV() {
        Rect rect = (Rect) this.aXYSYCVY.eszJ2B0a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        return ("robolectric".equals(Build.FINGERPRINT) && rect == null) ? new Rect(0, 0, 4000, 3000) : (Rect) wodoxfe.HicDZW.dUI84(rect);
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public Set n84TFkA9() {
        HashSet hashSet = new HashSet();
        int[] iArr = (int[]) this.aXYSYCVY.eszJ2B0a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i10 : iArr) {
                hashSet.add(Integer.valueOf(i10));
            }
        }
        return hashSet;
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public List nyeBEo() {
        Size[] sizeArrELbhX59K = this.aXYSYCVY.ivfTYNl().eLbhX59K();
        return sizeArrELbhX59K != null ? Arrays.asList(sizeArrELbhX59K) : Collections.EMPTY_LIST;
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public void oZ7qYn(androidx.camera.core.impl.NUIvmoc nUIvmoc) {
        synchronized (this.zDWsfFRp) {
            try {
                LksRT6 lksRT6 = this.ivfTYNl;
                if (lksRT6 != null) {
                    lksRT6.supclA(nUIvmoc);
                    return;
                }
                List list = this.qLLw0g;
                if (list == null) {
                    return;
                }
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((Pair) it2.next()).first == nUIvmoc) {
                        it2.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public void osx7Pl0E(Executor executor, androidx.camera.core.impl.NUIvmoc nUIvmoc) {
        synchronized (this.zDWsfFRp) {
            try {
                LksRT6 lksRT6 = this.ivfTYNl;
                if (lksRT6 != null) {
                    lksRT6.jdF33N(executor, nUIvmoc);
                    return;
                }
                if (this.qLLw0g == null) {
                    this.qLLw0g = new ArrayList();
                }
                this.qLLw0g.add(new Pair(nUIvmoc, executor));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public List oyaOvpOs(int i10) {
        Size[] sizeArrDUI84 = this.aXYSYCVY.ivfTYNl().dUI84(i10);
        return sizeArrDUI84 != null ? Arrays.asList(sizeArrDUI84) : Collections.EMPTY_LIST;
    }

    @Override // nuw20tz.AXWzg4r
    public int q1ORKN(int i10) {
        return irvr1b.RFQ3AA8.eszJ2B0a(irvr1b.RFQ3AA8.aXYSYCVY(i10), gA0EO(), 1 == eszJ2B0a());
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public boolean qLLw0g() {
        return OQ2mkx.eszJ2B0a(this.aXYSYCVY, 9);
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public List rJCQt16(int i10) {
        Size[] sizeArrEszJ2B0a = this.aXYSYCVY.ivfTYNl().eszJ2B0a(i10);
        return sizeArrEszJ2B0a != null ? Arrays.asList(sizeArrEszJ2B0a) : Collections.EMPTY_LIST;
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public androidx.camera.core.impl.DuA2vx rtsRj() {
        return this.q1ORKN;
    }

    @Override // nuw20tz.AXWzg4r
    public androidx.lifecycle.ZKBAd sMxPLer() {
        synchronized (this.zDWsfFRp) {
            try {
                LksRT6 lksRT6 = this.ivfTYNl;
                if (lksRT6 == null) {
                    if (this.osx7Pl0E == null) {
                        this.osx7Pl0E = new irvr1b.JmXmcSi(0);
                    }
                    return this.osx7Pl0E;
                }
                irvr1b.JmXmcSi jmXmcSi = this.osx7Pl0E;
                if (jmXmcSi != null) {
                    return jmXmcSi;
                }
                return lksRT6.bzHsCEa().dUI84();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public androidx.camera.core.impl.Ctz0A uTIfLNK0() {
        return this.uTIfLNK0;
    }

    @Override // nuw20tz.AXWzg4r
    public androidx.lifecycle.ZKBAd uYRSwDm() {
        synchronized (this.zDWsfFRp) {
            try {
                LksRT6 lksRT6 = this.ivfTYNl;
                if (lksRT6 == null) {
                    if (this.rjljd6i == null) {
                        this.rjljd6i = new irvr1b.JmXmcSi(TL9Sj.oZ7qYn(this.aXYSYCVY));
                    }
                    return this.rjljd6i;
                }
                irvr1b.JmXmcSi jmXmcSi = this.rjljd6i;
                if (jmXmcSi != null) {
                    return jmXmcSi;
                }
                return lksRT6.kOOHmYh().zPJpxWz();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public oyh4h.GU39Hcg wtGiK9b() {
        return this.eLbhX59K;
    }

    @Override // nuw20tz.AXWzg4r
    public int yxejkub() {
        return q1ORKN(0);
    }

    public boolean z3luKc() {
        return C0PPI.aXYSYCVY(this.aXYSYCVY);
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public Set zDWsfFRp() {
        int[] iArrIvfTYNl = this.aXYSYCVY.ivfTYNl().ivfTYNl();
        if (iArrIvfTYNl == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        for (int i10 : iArrIvfTYNl) {
            hashSet.add(Integer.valueOf(i10));
        }
        return hashSet;
    }

    @Override // androidx.camera.core.impl.UjGBKKw
    public List zPJpxWz(Range range) {
        Size[] sizeArrZDWsfFRp;
        try {
            sizeArrZDWsfFRp = this.aXYSYCVY.ivfTYNl().zDWsfFRp(range);
        } catch (IllegalArgumentException e10) {
            nuw20tz.BcXKTU.uTIfLNK0("Camera2CameraInfo", "Can't get high speed resolutions for " + range, e10);
            sizeArrZDWsfFRp = null;
        }
        return sizeArrZDWsfFRp != null ? Arrays.asList(sizeArrZDWsfFRp) : Collections.EMPTY_LIST;
    }
}
