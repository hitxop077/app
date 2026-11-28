package com.paytmbank.walletnew;

import android.text.TextUtils;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import com.paytmbank.walletnew.utilitycommon.d;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class PwmNtje {
    public String[] dUI84;
    public Long ivfTYNl;
    public String[] osx7Pl0E;
    public Map eszJ2B0a = new HashMap();
    public Integer zDWsfFRp = 12;
    public Integer aXYSYCVY = 2;
    public Integer eLbhX59K = 4;

    public PwmNtje(TtSjNo ttSjNo) {
        String[] strArr;
        UtilsConstants utilsConstants = UtilsConstants.INSTANCE;
        this.ivfTYNl = Long.valueOf(new BigInteger(String.valueOf(utilsConstants.getAM_DEFAULT_PGP_KEY()), 16).longValue());
        String[] strArrAXYSYCVY = aXYSYCVY(utilsConstants.getAM_PGP_KEY());
        String[] strArrAXYSYCVY2 = aXYSYCVY(utilsConstants.getAM_PGP_PASSPHRASE());
        if (strArrAXYSYCVY != null && strArrAXYSYCVY.length > 0) {
            this.osx7Pl0E = strArrAXYSYCVY;
        }
        if (strArrAXYSYCVY2 != null && strArrAXYSYCVY2.length > 0) {
            this.dUI84 = strArrAXYSYCVY2;
        }
        String[] strArr2 = this.osx7Pl0E;
        if (strArr2 == null || strArr2.length <= 0 || (strArr = this.dUI84) == null || strArr.length <= 0) {
            return;
        }
        for (int i10 = 0; i10 < this.osx7Pl0E.length; i10++) {
            this.eszJ2B0a.put(Long.valueOf(new BigInteger(this.osx7Pl0E[i10], 16).longValue()), this.dUI84[i10]);
        }
    }

    public String[] aXYSYCVY(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return d.uTIfLNK0(str);
    }

    public Map eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "PGPClientInfo{keyPassphraseMap=" + this.eszJ2B0a + ", signatureLimit=" + this.aXYSYCVY + ", encryptionLimit=" + this.eLbhX59K + ", passwordNum=" + this.zDWsfFRp + '}';
    }
}
