package p032at;

/* JADX INFO: loaded from: classes5.dex */
public final class SFMiYa {
    public final byte[][] eszJ2B0a;

    public SFMiYa(VVpVRy vVpVRy, byte[][] bArr) {
        if (vVpVRy == null) {
            throw new NullPointerException("params == null");
        }
        if (bArr == null) {
            throw new NullPointerException("publicKey == null");
        }
        if (IMpOqqn.qLLw0g(bArr)) {
            throw new NullPointerException("publicKey byte array == null");
        }
        if (bArr.length != vVpVRy.eszJ2B0a()) {
            throw new IllegalArgumentException("wrong publicKey size");
        }
        for (byte[] bArr2 : bArr) {
            if (bArr2.length != vVpVRy.eLbhX59K()) {
                throw new IllegalArgumentException("wrong publicKey format");
            }
        }
        this.eszJ2B0a = IMpOqqn.zDWsfFRp(bArr);
    }

    public byte[][] eszJ2B0a() {
        return IMpOqqn.zDWsfFRp(this.eszJ2B0a);
    }
}
