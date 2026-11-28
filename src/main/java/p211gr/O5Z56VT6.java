package p211gr;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import wt.N1vNRFSd;

/* JADX INFO: loaded from: classes5.dex */
public abstract class O5Z56VT6 implements XbU7b, N1vNRFSd {
    public void aXYSYCVY(OutputStream outputStream, String str) {
        toASN1Primitive().aXYSYCVY(outputStream, str);
    }

    public byte[] eLbhX59K(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        toASN1Primitive().aXYSYCVY(byteArrayOutputStream, str);
        return byteArrayOutputStream.toByteArray();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof XbU7b) {
            return toASN1Primitive().mTWLV(((XbU7b) obj).toASN1Primitive());
        }
        return false;
    }

    @Override // wt.N1vNRFSd
    public byte[] getEncoded() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        toASN1Primitive().qLLw0g(byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public int hashCode() {
        return toASN1Primitive().hashCode();
    }

    @Override // p211gr.XbU7b
    public abstract RkdvoZ toASN1Primitive();
}
