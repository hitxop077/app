package p432o1;

import com.google.zxing.AXWzg4r;
import com.google.zxing.MY3jR;
import java.util.Map;
import p095d1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi implements AXWzg4r {
    public final JQAVH eszJ2B0a = new JQAVH();

    @Override // com.google.zxing.AXWzg4r
    public AAnYcst eszJ2B0a(String str, MY3jR mY3jR, int i10, int i11, Map map) {
        if (mY3jR == MY3jR.UPC_A) {
            return this.eszJ2B0a.eszJ2B0a("0".concat(String.valueOf(str)), MY3jR.EAN_13, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(String.valueOf(mY3jR)));
    }
}
