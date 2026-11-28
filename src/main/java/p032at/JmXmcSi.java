package p032at;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public final class JmXmcSi implements Serializable {
    private static final long serialVersionUID = 1;
    private final int height;
    private final byte[] value;

    public JmXmcSi(int i10, byte[] bArr) {
        this.height = i10;
        this.value = bArr;
    }

    public int getHeight() {
        return this.height;
    }

    public byte[] getValue() {
        return IMpOqqn.eLbhX59K(this.value);
    }
}
