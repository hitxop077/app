package p397ms;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;
import wt.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w extends OutputStream {
    public Signature njNibPNp;

    public LNd998w(Signature signature) {
        this.njNibPNp = signature;
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        try {
            this.njNibPNp.update((byte) i10);
        } catch (SignatureException e10) {
            throw XbU7b.aXYSYCVY(e10.getMessage(), e10);
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        try {
            this.njNibPNp.update(bArr);
        } catch (SignatureException e10) {
            throw XbU7b.aXYSYCVY(e10.getMessage(), e10);
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        try {
            this.njNibPNp.update(bArr, i10, i11);
        } catch (SignatureException e10) {
            throw XbU7b.aXYSYCVY(e10.getMessage(), e10);
        }
    }
}
