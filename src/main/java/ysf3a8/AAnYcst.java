package ysf3a8;

import java.util.Objects;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst {
    public final String aXYSYCVY;
    public final byte[] eLbhX59K;
    public final RFQ3AA8[] eszJ2B0a;
    public final int zDWsfFRp;

    public AAnYcst(String str, RFQ3AA8[] rfq3aa8Arr) {
        this.aXYSYCVY = str;
        this.eLbhX59K = null;
        this.eszJ2B0a = rfq3aa8Arr;
        this.zDWsfFRp = 0;
    }

    public String aXYSYCVY() {
        eszJ2B0a(0);
        return this.aXYSYCVY;
    }

    public final String eLbhX59K(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN : "ArrayBuffer";
        }
        return "String";
    }

    public final void eszJ2B0a(int i10) {
        if (i10 == this.zDWsfFRp) {
            return;
        }
        throw new IllegalStateException("Wrong data accessor type detected. " + eLbhX59K(this.zDWsfFRp) + " expected, but got " + eLbhX59K(i10));
    }

    public AAnYcst(byte[] bArr, RFQ3AA8[] rfq3aa8Arr) {
        Objects.requireNonNull(bArr);
        this.eLbhX59K = bArr;
        this.aXYSYCVY = null;
        this.eszJ2B0a = rfq3aa8Arr;
        this.zDWsfFRp = 1;
    }
}
