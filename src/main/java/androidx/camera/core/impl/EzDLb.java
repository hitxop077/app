package androidx.camera.core.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class EzDLb {
    public static final List zPJpxWz = Arrays.asList(1, 5, 3);
    public final XbU7b aXYSYCVY;
    public final CuakH3s9 dUI84;
    public final List eLbhX59K;
    public final List eszJ2B0a;
    public final List ivfTYNl;
    public final int oZ7qYn;
    public final LNd998w osx7Pl0E;
    public InputConfiguration rjljd6i;
    public final List zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends MY3jR {
        public static AAnYcst jAM6dcNA(Ncz6mJ ncz6mJ, Size size) {
            N1vNRFSd n1vNRFSdHtsFy = ncz6mJ.htsFy(null);
            if (n1vNRFSdHtsFy != null) {
                AAnYcst aAnYcst = new AAnYcst();
                n1vNRFSdHtsFy.eszJ2B0a(size, ncz6mJ, aAnYcst);
                return aAnYcst;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + ncz6mJ.jAM6dcNA(ncz6mJ.toString()));
        }

        public AAnYcst aXYSYCVY(Collection collection) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                osx7Pl0E((CameraDevice.StateCallback) it2.next());
            }
            return this;
        }

        public AAnYcst bsO5Vo(Range range) {
            this.aXYSYCVY.rJCQt16(range);
            return this;
        }

        public AAnYcst c1pvtY(InputConfiguration inputConfiguration) {
            this.dUI84 = inputConfiguration;
            return this;
        }

        public AAnYcst dUI84(D4KLUvX d4KLUvX) {
            this.aXYSYCVY.ivfTYNl(d4KLUvX);
            return this;
        }

        public AAnYcst eImdmIyv(BcXKTU bcXKTU) {
            this.rjljd6i = XbU7b.eszJ2B0a(bcXKTU).eszJ2B0a();
            return this;
        }

        public AAnYcst eLbhX59K(Collection collection) {
            this.aXYSYCVY.eszJ2B0a(collection);
            return this;
        }

        public AAnYcst eTQUrp(int i10) {
            this.oZ7qYn = i10;
            return this;
        }

        public AAnYcst eszJ2B0a(Collection collection) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                NUIvmoc nUIvmoc = (NUIvmoc) it2.next();
                this.aXYSYCVY.eLbhX59K(nUIvmoc);
                if (!this.ivfTYNl.contains(nUIvmoc)) {
                    this.ivfTYNl.add(nUIvmoc);
                }
            }
            return this;
        }

        public AAnYcst ivfTYNl(NUIvmoc nUIvmoc) {
            this.aXYSYCVY.eLbhX59K(nUIvmoc);
            if (!this.ivfTYNl.contains(nUIvmoc)) {
                this.ivfTYNl.add(nUIvmoc);
            }
            return this;
        }

        public AAnYcst mK94T(int i10) {
            if (i10 != 0) {
                this.aXYSYCVY.n84TFkA9(i10);
            }
            return this;
        }

        public EzDLb mTWLV() {
            return new EzDLb(new ArrayList(this.eszJ2B0a), new ArrayList(this.eLbhX59K), new ArrayList(this.zDWsfFRp), new ArrayList(this.ivfTYNl), this.aXYSYCVY.oZ7qYn(), this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i);
        }

        public AAnYcst n84TFkA9(LNd998w lNd998w) {
            this.osx7Pl0E = lNd998w;
            return this;
        }

        public AAnYcst nyeBEo(int i10) {
            this.aXYSYCVY.bsO5Vo(i10);
            return this;
        }

        public AAnYcst oZ7qYn(BcXKTU bcXKTU) {
            return rjljd6i(bcXKTU, nuw20tz.AfGFIA.zDWsfFRp);
        }

        public AAnYcst osx7Pl0E(CameraDevice.StateCallback stateCallback) {
            if (this.eLbhX59K.contains(stateCallback)) {
                return this;
            }
            this.eLbhX59K.add(stateCallback);
            return this;
        }

        public boolean oyaOvpOs(NUIvmoc nUIvmoc) {
            return this.aXYSYCVY.yxejkub(nUIvmoc) || this.ivfTYNl.remove(nUIvmoc);
        }

        public AAnYcst q1ORKN(BcXKTU bcXKTU) {
            return uTIfLNK0(bcXKTU, nuw20tz.AfGFIA.zDWsfFRp);
        }

        public AAnYcst qLLw0g(CameraCaptureSession.StateCallback stateCallback) {
            if (this.zDWsfFRp.contains(stateCallback)) {
                return this;
            }
            this.zDWsfFRp.add(stateCallback);
            return this;
        }

        public AAnYcst rJCQt16() {
            this.eszJ2B0a.clear();
            this.aXYSYCVY.rjljd6i();
            return this;
        }

        public AAnYcst rjljd6i(BcXKTU bcXKTU, nuw20tz.AfGFIA afGFIA) {
            this.eszJ2B0a.add(XbU7b.eszJ2B0a(bcXKTU).aXYSYCVY(afGFIA).eszJ2B0a());
            return this;
        }

        public List rtsRj() {
            return Collections.unmodifiableList(this.ivfTYNl);
        }

        public AAnYcst sMxPLer(D4KLUvX d4KLUvX) {
            this.aXYSYCVY.rtsRj(d4KLUvX);
            return this;
        }

        public AAnYcst uTIfLNK0(BcXKTU bcXKTU, nuw20tz.AfGFIA afGFIA) {
            return uYRSwDm(bcXKTU, afGFIA, null, -1);
        }

        public AAnYcst uYRSwDm(BcXKTU bcXKTU, nuw20tz.AfGFIA afGFIA, String str, int i10) {
            this.eszJ2B0a.add(XbU7b.eszJ2B0a(bcXKTU).zDWsfFRp(str).aXYSYCVY(afGFIA).eLbhX59K(i10).eszJ2B0a());
            this.aXYSYCVY.osx7Pl0E(bcXKTU);
            return this;
        }

        public AAnYcst wtGiK9b(int i10) {
            if (i10 != 0) {
                this.aXYSYCVY.c1pvtY(i10);
            }
            return this;
        }

        public AAnYcst yxejkub(String str, Object obj) {
            this.aXYSYCVY.dUI84(str, obj);
            return this;
        }

        public AAnYcst zDWsfFRp(List list) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                qLLw0g((CameraCaptureSession.StateCallback) it2.next());
            }
            return this;
        }

        public AAnYcst zPJpxWz(NUIvmoc nUIvmoc) {
            this.aXYSYCVY.eLbhX59K(nUIvmoc);
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class GU39Hcg extends MY3jR {
        public final fshvj5bu.W7Cnq5 zPJpxWz = new fshvj5bu.W7Cnq5();
        public boolean qLLw0g = true;
        public StringBuilder q1ORKN = new StringBuilder();
        public boolean uTIfLNK0 = false;
        public List uYRSwDm = new ArrayList();

        public static /* synthetic */ void eszJ2B0a(GU39Hcg gU39Hcg, EzDLb ezDLb, W7Cnq5 w7Cnq5) {
            Iterator it2 = gU39Hcg.uYRSwDm.iterator();
            while (it2.hasNext()) {
                ((LNd998w) it2.next()).eszJ2B0a(ezDLb, w7Cnq5);
            }
        }

        public void aXYSYCVY(EzDLb ezDLb) {
            CuakH3s9 cuakH3s9QLLw0g = ezDLb.qLLw0g();
            if (cuakH3s9QLLw0g.qLLw0g() != -1) {
                this.uTIfLNK0 = true;
                this.aXYSYCVY.bsO5Vo(EzDLb.osx7Pl0E(cuakH3s9QLLw0g.qLLw0g(), this.aXYSYCVY.uYRSwDm()));
            }
            dUI84(cuakH3s9QLLw0g.ivfTYNl());
            oZ7qYn(cuakH3s9QLLw0g.oZ7qYn());
            rjljd6i(cuakH3s9QLLw0g.q1ORKN());
            this.aXYSYCVY.aXYSYCVY(ezDLb.qLLw0g().zPJpxWz());
            this.eLbhX59K.addAll(ezDLb.eLbhX59K());
            this.zDWsfFRp.addAll(ezDLb.q1ORKN());
            this.aXYSYCVY.eszJ2B0a(ezDLb.zPJpxWz());
            this.ivfTYNl.addAll(ezDLb.uYRSwDm());
            if (ezDLb.zDWsfFRp() != null) {
                this.uYRSwDm.add(ezDLb.zDWsfFRp());
            }
            if (ezDLb.oZ7qYn() != null) {
                this.dUI84 = ezDLb.oZ7qYn();
            }
            this.eszJ2B0a.addAll(ezDLb.rjljd6i());
            this.aXYSYCVY.uTIfLNK0().addAll(cuakH3s9QLLw0g.rjljd6i());
            if (!ivfTYNl().containsAll(this.aXYSYCVY.uTIfLNK0())) {
                nuw20tz.BcXKTU.eszJ2B0a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
                this.qLLw0g = false;
                this.q1ORKN.append("Invalid configuration due to capture request surfaces are not a subset of surfaces");
            }
            if (ezDLb.uTIfLNK0() != this.oZ7qYn && ezDLb.uTIfLNK0() != 0 && this.oZ7qYn != 0) {
                nuw20tz.BcXKTU.eszJ2B0a("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
                this.qLLw0g = false;
                this.q1ORKN.append("Invalid configuration due to that two non-default session types are set");
            } else if (ezDLb.uTIfLNK0() != 0) {
                this.oZ7qYn = ezDLb.uTIfLNK0();
            }
            if (ezDLb.aXYSYCVY != null) {
                if (this.rjljd6i == ezDLb.aXYSYCVY || this.rjljd6i == null) {
                    this.rjljd6i = ezDLb.aXYSYCVY;
                } else {
                    nuw20tz.BcXKTU.eszJ2B0a("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                    this.qLLw0g = false;
                    this.q1ORKN.append("Invalid configuration due to that two different postview output configs are set");
                }
            }
            this.aXYSYCVY.ivfTYNl(cuakH3s9QLLw0g.dUI84());
        }

        public final void dUI84(Range range) {
            Range range2 = GAJbYy.eszJ2B0a;
            if (range.equals(range2)) {
                return;
            }
            if (this.aXYSYCVY.q1ORKN().equals(range2)) {
                this.aXYSYCVY.rJCQt16(range);
                return;
            }
            if (this.aXYSYCVY.q1ORKN().equals(range)) {
                return;
            }
            this.qLLw0g = false;
            String str = "Different ExpectedFrameRateRange values; current = " + this.aXYSYCVY.q1ORKN() + ", new = " + range;
            nuw20tz.BcXKTU.eLbhX59K("ValidatingBuilder", str);
            this.q1ORKN.append(str);
        }

        public EzDLb eLbhX59K() {
            if (!this.qLLw0g) {
                throw new IllegalArgumentException("Unsupported session configuration combination");
            }
            ArrayList arrayList = new ArrayList(this.eszJ2B0a);
            this.zPJpxWz.eLbhX59K(arrayList);
            if (this.oZ7qYn == 1) {
                new o6e1e5.W7Cnq5().ivfTYNl(arrayList, this.aXYSYCVY);
            }
            return new EzDLb(arrayList, new ArrayList(this.eLbhX59K), new ArrayList(this.zDWsfFRp), new ArrayList(this.ivfTYNl), this.aXYSYCVY.oZ7qYn(), !this.uYRSwDm.isEmpty() ? new LNd998w() { // from class: androidx.camera.core.impl.I8loLBkM
                @Override // androidx.camera.core.impl.EzDLb.LNd998w
                public final void eszJ2B0a(EzDLb ezDLb, EzDLb.W7Cnq5 w7Cnq5) {
                    EzDLb.GU39Hcg.eszJ2B0a(this.eszJ2B0a, ezDLb, w7Cnq5);
                }
            } : null, this.dUI84, this.oZ7qYn, this.rjljd6i);
        }

        public final List ivfTYNl() {
            ArrayList arrayList = new ArrayList();
            for (XbU7b xbU7b : this.eszJ2B0a) {
                arrayList.add(xbU7b.osx7Pl0E());
                Iterator it2 = xbU7b.ivfTYNl().iterator();
                while (it2.hasNext()) {
                    arrayList.add((BcXKTU) it2.next());
                }
            }
            return arrayList;
        }

        public final void oZ7qYn(int i10) {
            if (i10 != 0) {
                this.aXYSYCVY.n84TFkA9(i10);
            }
        }

        public boolean osx7Pl0E() {
            return this.uTIfLNK0 && this.qLLw0g;
        }

        public final void rjljd6i(int i10) {
            if (i10 != 0) {
                this.aXYSYCVY.c1pvtY(i10);
            }
        }

        public String zDWsfFRp() {
            return !this.uTIfLNK0 ? "Template is not set" : this.q1ORKN.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface LNd998w {
        void eszJ2B0a(EzDLb ezDLb, W7Cnq5 w7Cnq5);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public InputConfiguration dUI84;
        public LNd998w osx7Pl0E;
        public XbU7b rjljd6i;
        public final Set eszJ2B0a = new LinkedHashSet();
        public final CuakH3s9.MY3jR aXYSYCVY = new CuakH3s9.MY3jR();
        public final List eLbhX59K = new ArrayList();
        public final List zDWsfFRp = new ArrayList();
        public final List ivfTYNl = new ArrayList();
        public int oZ7qYn = 0;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface N1vNRFSd {
        void eszJ2B0a(Size size, Ncz6mJ ncz6mJ, AAnYcst aAnYcst);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class RFQ3AA8 implements LNd998w {
        public final LNd998w aXYSYCVY;
        public final AtomicBoolean eszJ2B0a = new AtomicBoolean(false);

        public RFQ3AA8(LNd998w lNd998w) {
            this.aXYSYCVY = lNd998w;
        }

        public void aXYSYCVY() {
            this.eszJ2B0a.set(true);
        }

        @Override // androidx.camera.core.impl.EzDLb.LNd998w
        public void eszJ2B0a(EzDLb ezDLb, W7Cnq5 w7Cnq5) {
            if (this.eszJ2B0a.get()) {
                return;
            }
            this.aXYSYCVY.eszJ2B0a(ezDLb, w7Cnq5);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public enum W7Cnq5 {
        SESSION_ERROR_SURFACE_NEEDS_RESET,
        SESSION_ERROR_UNKNOWN
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class XbU7b {

        /* JADX INFO: compiled from: Obfuscated */
        public static abstract class MY3jR {
            public abstract MY3jR aXYSYCVY(nuw20tz.AfGFIA afGFIA);

            public abstract MY3jR eLbhX59K(int i10);

            public abstract XbU7b eszJ2B0a();

            public abstract MY3jR ivfTYNl(List list);

            public abstract MY3jR osx7Pl0E(int i10);

            public abstract MY3jR zDWsfFRp(String str);
        }

        public static MY3jR eszJ2B0a(BcXKTU bcXKTU) {
            return new SFMiYa.AAnYcst().dUI84(bcXKTU).ivfTYNl(Collections.EMPTY_LIST).zDWsfFRp(null).eLbhX59K(-1).osx7Pl0E(-1).aXYSYCVY(nuw20tz.AfGFIA.zDWsfFRp);
        }

        public abstract nuw20tz.AfGFIA aXYSYCVY();

        public abstract int dUI84();

        public abstract int eLbhX59K();

        public abstract List ivfTYNl();

        public abstract BcXKTU osx7Pl0E();

        public abstract String zDWsfFRp();
    }

    public EzDLb(List list, List list2, List list3, List list4, CuakH3s9 cuakH3s9, LNd998w lNd998w, InputConfiguration inputConfiguration, int i10, XbU7b xbU7b) {
        this.eszJ2B0a = list;
        this.eLbhX59K = Collections.unmodifiableList(list2);
        this.zDWsfFRp = Collections.unmodifiableList(list3);
        this.ivfTYNl = Collections.unmodifiableList(list4);
        this.osx7Pl0E = lNd998w;
        this.dUI84 = cuakH3s9;
        this.rjljd6i = inputConfiguration;
        this.oZ7qYn = i10;
        this.aXYSYCVY = xbU7b;
    }

    public static EzDLb aXYSYCVY() {
        return new EzDLb(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new CuakH3s9.MY3jR().oZ7qYn(), null, null, 0, null);
    }

    public static int osx7Pl0E(int i10, int i11) {
        List list = zPJpxWz;
        return list.indexOf(Integer.valueOf(i10)) >= list.indexOf(Integer.valueOf(i11)) ? i10 : i11;
    }

    public D4KLUvX dUI84() {
        return this.dUI84.dUI84();
    }

    public List eLbhX59K() {
        return this.eLbhX59K;
    }

    public Range ivfTYNl() {
        return this.dUI84.ivfTYNl();
    }

    public int mTWLV() {
        return this.dUI84.qLLw0g();
    }

    public InputConfiguration oZ7qYn() {
        return this.rjljd6i;
    }

    public List q1ORKN() {
        return this.zDWsfFRp;
    }

    public CuakH3s9 qLLw0g() {
        return this.dUI84;
    }

    public List rjljd6i() {
        return this.eszJ2B0a;
    }

    public int uTIfLNK0() {
        return this.oZ7qYn;
    }

    public List uYRSwDm() {
        return this.ivfTYNl;
    }

    public List yxejkub() {
        ArrayList arrayList = new ArrayList();
        for (XbU7b xbU7b : this.eszJ2B0a) {
            arrayList.add(xbU7b.osx7Pl0E());
            Iterator it2 = xbU7b.ivfTYNl().iterator();
            while (it2.hasNext()) {
                arrayList.add((BcXKTU) it2.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public LNd998w zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public List zPJpxWz() {
        return this.dUI84.eLbhX59K();
    }
}
