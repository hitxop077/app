package p428ns;

import Gr.Jg4Z0Io9;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import p211gr.JmXmcSi;
import p334kr.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w implements AlgorithmParameterSpec {
    public static Map gmzPK;
    public byte[] njNibPNp;
    public byte[] vo5p9AUA;

    static {
        HashMap map = new HashMap();
        gmzPK = map;
        map.put(MY3jR.oZ7qYn, "E-A");
        gmzPK.put(MY3jR.rjljd6i, "E-B");
        gmzPK.put(MY3jR.zPJpxWz, "E-C");
        gmzPK.put(MY3jR.qLLw0g, "E-D");
        gmzPK.put(p304js.MY3jR.sMxPLer, "Param-Z");
    }

    public LNd998w(JmXmcSi jmXmcSi, byte[] bArr) {
        this(aXYSYCVY(jmXmcSi));
        this.njNibPNp = wt.MY3jR.oZ7qYn(bArr);
    }

    public static String aXYSYCVY(JmXmcSi jmXmcSi) {
        String str = (String) gmzPK.get(jmXmcSi);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("unknown OID: " + jmXmcSi);
    }

    public byte[] eLbhX59K() {
        return wt.MY3jR.oZ7qYn(this.vo5p9AUA);
    }

    public byte[] eszJ2B0a() {
        return wt.MY3jR.oZ7qYn(this.njNibPNp);
    }

    public LNd998w(String str) {
        this.njNibPNp = null;
        this.vo5p9AUA = null;
        this.vo5p9AUA = Jg4Z0Io9.zPJpxWz(str);
    }

    public LNd998w(byte[] bArr) {
        this.njNibPNp = null;
        this.vo5p9AUA = null;
        byte[] bArr2 = new byte[bArr.length];
        this.vo5p9AUA = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
    }

    public LNd998w(byte[] bArr, byte[] bArr2) {
        this(bArr);
        byte[] bArr3 = new byte[bArr2.length];
        this.njNibPNp = bArr3;
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
    }
}
