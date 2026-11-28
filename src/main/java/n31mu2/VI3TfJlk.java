package n31mu2;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VI3TfJlk {
    public final RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RFQ3AA8 {
        public final CameraCaptureSession.StateCallback aXYSYCVY;
        public final Executor eLbhX59K;
        public final List eszJ2B0a;
        public HicDZW ivfTYNl = null;
        public CaptureRequest osx7Pl0E = null;
        public final int zDWsfFRp;

        public AAnYcst(int i10, List list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this.zDWsfFRp = i10;
            this.eszJ2B0a = Collections.unmodifiableList(new ArrayList(list));
            this.aXYSYCVY = stateCallback;
            this.eLbhX59K = executor;
        }

        @Override // n31mu2.VI3TfJlk.RFQ3AA8
        public HicDZW aXYSYCVY() {
            return this.ivfTYNl;
        }

        @Override // n31mu2.VI3TfJlk.RFQ3AA8
        public int dUI84() {
            return this.zDWsfFRp;
        }

        @Override // n31mu2.VI3TfJlk.RFQ3AA8
        public CameraCaptureSession.StateCallback eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AAnYcst) {
                AAnYcst aAnYcst = (AAnYcst) obj;
                if (Objects.equals(this.ivfTYNl, aAnYcst.ivfTYNl) && this.zDWsfFRp == aAnYcst.zDWsfFRp && this.eszJ2B0a.size() == aAnYcst.eszJ2B0a.size()) {
                    for (int i10 = 0; i10 < this.eszJ2B0a.size(); i10++) {
                        if (!((JQAVH) this.eszJ2B0a.get(i10)).equals(aAnYcst.eszJ2B0a.get(i10))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // n31mu2.VI3TfJlk.RFQ3AA8
        public Executor eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() ^ 31;
            int i10 = (iHashCode << 5) - iHashCode;
            HicDZW hicDZW = this.ivfTYNl;
            int iHashCode2 = (hicDZW == null ? 0 : hicDZW.hashCode()) ^ i10;
            return this.zDWsfFRp ^ ((iHashCode2 << 5) - iHashCode2);
        }

        @Override // n31mu2.VI3TfJlk.RFQ3AA8
        public void ivfTYNl(HicDZW hicDZW) {
            if (this.zDWsfFRp == 1) {
                throw new UnsupportedOperationException("Method not supported for high speed session types");
            }
            this.ivfTYNl = hicDZW;
        }

        @Override // n31mu2.VI3TfJlk.RFQ3AA8
        public void oZ7qYn(CaptureRequest captureRequest) {
            this.osx7Pl0E = captureRequest;
        }

        @Override // n31mu2.VI3TfJlk.RFQ3AA8
        public Object osx7Pl0E() {
            return null;
        }

        @Override // n31mu2.VI3TfJlk.RFQ3AA8
        public List zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        HicDZW aXYSYCVY();

        int dUI84();

        CameraCaptureSession.StateCallback eLbhX59K();

        Executor eszJ2B0a();

        void ivfTYNl(HicDZW hicDZW);

        void oZ7qYn(CaptureRequest captureRequest);

        Object osx7Pl0E();

        List zDWsfFRp();
    }

    public VI3TfJlk(int i10, List list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
        if (Build.VERSION.SDK_INT < 28) {
            this.eszJ2B0a = new AAnYcst(i10, list, executor, stateCallback);
        } else {
            this.eszJ2B0a = new MY3jR(i10, list, executor, stateCallback);
        }
    }

    public static List oZ7qYn(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add((OutputConfiguration) ((JQAVH) it2.next()).rjljd6i());
        }
        return arrayList;
    }

    public static List rjljd6i(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(JQAVH.zPJpxWz((OutputConfiguration) it2.next()));
        }
        return arrayList;
    }

    public HicDZW aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public void dUI84(CaptureRequest captureRequest) {
        this.eszJ2B0a.oZ7qYn(captureRequest);
    }

    public List eLbhX59K() {
        return this.eszJ2B0a.zDWsfFRp();
    }

    public boolean equals(Object obj) {
        if (obj instanceof VI3TfJlk) {
            return this.eszJ2B0a.equals(((VI3TfJlk) obj).eszJ2B0a);
        }
        return false;
    }

    public Executor eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public CameraCaptureSession.StateCallback ivfTYNl() {
        return this.eszJ2B0a.eLbhX59K();
    }

    public void osx7Pl0E(HicDZW hicDZW) {
        this.eszJ2B0a.ivfTYNl(hicDZW);
    }

    public int zDWsfFRp() {
        return this.eszJ2B0a.dUI84();
    }

    public Object zPJpxWz() {
        return this.eszJ2B0a.osx7Pl0E();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RFQ3AA8 {
        public final List aXYSYCVY;
        public final SessionConfiguration eszJ2B0a;

        public MY3jR(Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.eszJ2B0a = sessionConfiguration;
            this.aXYSYCVY = Collections.unmodifiableList(VI3TfJlk.rjljd6i(sessionConfiguration.getOutputConfigurations()));
        }

        @Override // n31mu2.VI3TfJlk.RFQ3AA8
        public HicDZW aXYSYCVY() {
            return HicDZW.aXYSYCVY(this.eszJ2B0a.getInputConfiguration());
        }

        @Override // n31mu2.VI3TfJlk.RFQ3AA8
        public int dUI84() {
            return this.eszJ2B0a.getSessionType();
        }

        @Override // n31mu2.VI3TfJlk.RFQ3AA8
        public CameraCaptureSession.StateCallback eLbhX59K() {
            return this.eszJ2B0a.getStateCallback();
        }

        public boolean equals(Object obj) {
            if (obj instanceof MY3jR) {
                return Objects.equals(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
            }
            return false;
        }

        @Override // n31mu2.VI3TfJlk.RFQ3AA8
        public Executor eszJ2B0a() {
            return this.eszJ2B0a.getExecutor();
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        @Override // n31mu2.VI3TfJlk.RFQ3AA8
        public void ivfTYNl(HicDZW hicDZW) {
            this.eszJ2B0a.setInputConfiguration((InputConfiguration) hicDZW.eszJ2B0a());
        }

        @Override // n31mu2.VI3TfJlk.RFQ3AA8
        public void oZ7qYn(CaptureRequest captureRequest) {
            this.eszJ2B0a.setSessionParameters(captureRequest);
        }

        @Override // n31mu2.VI3TfJlk.RFQ3AA8
        public Object osx7Pl0E() {
            return this.eszJ2B0a;
        }

        @Override // n31mu2.VI3TfJlk.RFQ3AA8
        public List zDWsfFRp() {
            return this.aXYSYCVY;
        }

        public MY3jR(int i10, List list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i10, VI3TfJlk.oZ7qYn(list), executor, stateCallback));
        }
    }
}
