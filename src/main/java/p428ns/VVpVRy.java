package p428ns;

import java.security.spec.EncodedKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy extends EncodedKeySpec {
    public VVpVRy(byte[] bArr) {
        super(bArr);
    }

    @Override // java.security.spec.EncodedKeySpec
    public String getFormat() {
        return "RAW";
    }
}
