package Z0;

import com.google.zxing.VI3TfJlk;
import com.google.zxing.client.android.CaptureActivity;
import p065c1.Gyx10a;
import p065c1.JmXmcSi;
import p065c1.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[NUIvmoc.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[NUIvmoc.ADDRESSBOOK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[NUIvmoc.EMAIL_ADDRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[NUIvmoc.PRODUCT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[NUIvmoc.URI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[NUIvmoc.WIFI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[NUIvmoc.GEO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[NUIvmoc.TEL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[NUIvmoc.SMS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[NUIvmoc.CALENDAR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                eszJ2B0a[NUIvmoc.ISBN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static Gyx10a aXYSYCVY(VI3TfJlk vI3TfJlk) {
        return JmXmcSi.q1ORKN(vI3TfJlk);
    }

    public static W7Cnq5 eszJ2B0a(CaptureActivity captureActivity, VI3TfJlk vI3TfJlk) {
        Gyx10a gyx10aAXYSYCVY = aXYSYCVY(vI3TfJlk);
        switch (MY3jR.eszJ2B0a[gyx10aAXYSYCVY.aXYSYCVY().ordinal()]) {
            case 1:
                return new Z0.MY3jR(captureActivity, gyx10aAXYSYCVY);
            case 2:
                return new RFQ3AA8(captureActivity, gyx10aAXYSYCVY);
            case 3:
                return new XbU7b(captureActivity, gyx10aAXYSYCVY, vI3TfJlk);
            case 4:
                return new Bv3FS(captureActivity, gyx10aAXYSYCVY);
            case 5:
                return new VVpVRy(captureActivity, gyx10aAXYSYCVY);
            case 6:
                return new LNd998w(captureActivity, gyx10aAXYSYCVY);
            case 7:
                return new JQAVH(captureActivity, gyx10aAXYSYCVY);
            case 8:
                return new HicDZW(captureActivity, gyx10aAXYSYCVY);
            case 9:
                return new AAnYcst(captureActivity, gyx10aAXYSYCVY);
            case 10:
                return new N1vNRFSd(captureActivity, gyx10aAXYSYCVY, vI3TfJlk);
            default:
                return new Lx1jI(captureActivity, gyx10aAXYSYCVY, vI3TfJlk);
        }
    }
}
