package Z6;

import android.graphics.Point;
import com.google.zxing.VI3TfJlk;
import com.paytm.network.utils.RedirectTrail;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public static final C0258MY3jR ivfTYNl = new C0258MY3jR(null);
    public final int aXYSYCVY;
    public final RFQ3AA8 eLbhX59K;
    public final String eszJ2B0a;
    public final Point[] zDWsfFRp;

    /* JADX INFO: renamed from: Z6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0258MY3jR {

        /* JADX INFO: renamed from: Z6.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C0259MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[com.google.zxing.MY3jR.values().length];
                try {
                    iArr[com.google.zxing.MY3jR.AZTEC.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[com.google.zxing.MY3jR.CODABAR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[com.google.zxing.MY3jR.CODE_39.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[com.google.zxing.MY3jR.CODE_93.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[com.google.zxing.MY3jR.CODE_128.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[com.google.zxing.MY3jR.DATA_MATRIX.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[com.google.zxing.MY3jR.EAN_8.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[com.google.zxing.MY3jR.EAN_13.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[com.google.zxing.MY3jR.ITF.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[com.google.zxing.MY3jR.PDF_417.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[com.google.zxing.MY3jR.QR_CODE.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[com.google.zxing.MY3jR.UPC_A.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[com.google.zxing.MY3jR.UPC_E.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                eszJ2B0a = iArr;
            }
        }

        public /* synthetic */ C0258MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ MY3jR eLbhX59K(C0258MY3jR c0258MY3jR, F0.MY3jR mY3jR, Point[] pointArr, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                pointArr = null;
            }
            return c0258MY3jR.eszJ2B0a(mY3jR, pointArr);
        }

        public final MY3jR aXYSYCVY(VI3TfJlk result) {
            Intrinsics.checkNotNullParameter(result, "result");
            String strOsx7Pl0E = result.osx7Pl0E();
            if (strOsx7Pl0E == null) {
                return null;
            }
            com.google.zxing.MY3jR mY3jRAXYSYCVY = result.aXYSYCVY();
            Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY, "getBarcodeFormat(...)");
            return new MY3jR(strOsx7Pl0E, zDWsfFRp(mY3jRAXYSYCVY), RFQ3AA8.ZXING, null, 8, null);
        }

        public final MY3jR eszJ2B0a(F0.MY3jR barcode, Point[] pointArr) {
            Intrinsics.checkNotNullParameter(barcode, "barcode");
            String strELbhX59K = barcode.eLbhX59K();
            if (strELbhX59K == null) {
                return null;
            }
            return new MY3jR(strELbhX59K, barcode.aXYSYCVY(), RFQ3AA8.MLKIT, pointArr);
        }

        public final int zDWsfFRp(com.google.zxing.MY3jR mY3jR) {
            switch (C0259MY3jR.eszJ2B0a[mY3jR.ordinal()]) {
                case 1:
                    return 4096;
                case 2:
                    return 8;
                case 3:
                    return 2;
                case 4:
                    return 4;
                case 5:
                    return 1;
                case 6:
                    return 16;
                case 7:
                    return 64;
                case 8:
                    return 32;
                case 9:
                    return 128;
                case 10:
                    return EmiUtil.EMI_PLAN_REQUEST_CODE;
                case 11:
                    return 256;
                case 12:
                    return SFMiYa.GET_ADDRESS_REQUEST;
                case 13:
                    return RedirectTrail.MAX_SERIALIZED_LEN;
                default:
                    return 0;
            }
        }

        public C0258MY3jR() {
        }
    }

    public MY3jR(String value, int i10, RFQ3AA8 scannedBy, Point[] pointArr) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(scannedBy, "scannedBy");
        this.eszJ2B0a = value;
        this.aXYSYCVY = i10;
        this.eLbhX59K = scannedBy;
        this.zDWsfFRp = pointArr;
    }

    public final RFQ3AA8 aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(MY3jR.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.paytm.scanosaur.model.Barcode");
        MY3jR mY3jR = (MY3jR) obj;
        if (!Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) || this.aXYSYCVY != mY3jR.aXYSYCVY || this.eLbhX59K != mY3jR.eLbhX59K) {
            return false;
        }
        Point[] pointArr = this.zDWsfFRp;
        if (pointArr != null) {
            Point[] pointArr2 = mY3jR.zDWsfFRp;
            if (pointArr2 == null || !Arrays.equals(pointArr, pointArr2)) {
                return false;
            }
        } else if (mY3jR.zDWsfFRp != null) {
            return false;
        }
        return true;
    }

    public final Point[] eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY) * 31) + this.eLbhX59K.hashCode()) * 31;
        Point[] pointArr = this.zDWsfFRp;
        return iHashCode + (pointArr != null ? Arrays.hashCode(pointArr) : 0);
    }

    public String toString() {
        return "Barcode(value=" + this.eszJ2B0a + ", format=" + this.aXYSYCVY + ", scannedBy=" + this.eLbhX59K + ", cornerPoints=" + Arrays.toString(this.zDWsfFRp) + ")";
    }

    public /* synthetic */ MY3jR(String str, int i10, RFQ3AA8 rfq3aa8, Point[] pointArr, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, rfq3aa8, (i11 & 8) != 0 ? null : pointArr);
    }
}
