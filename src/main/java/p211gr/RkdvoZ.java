package p211gr;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RkdvoZ extends O5Z56VT6 {
    public static RkdvoZ sMxPLer(byte[] bArr) throws IOException {
        U080F u080f = new U080F(bArr);
        try {
            RkdvoZ rkdvoZUTIfLNK0 = u080f.uTIfLNK0();
            if (u080f.available() == 0) {
                return rkdvoZUTIfLNK0;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    @Override // p211gr.O5Z56VT6
    public void aXYSYCVY(OutputStream outputStream, String str) {
        H8UuVVi h8UuVViAXYSYCVY = H8UuVVi.aXYSYCVY(outputStream, str);
        h8UuVViAXYSYCVY.sMxPLer(this, true);
        h8UuVViAXYSYCVY.eLbhX59K();
    }

    public abstract boolean dUI84();

    @Override // p211gr.O5Z56VT6
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XbU7b) && zDWsfFRp(((XbU7b) obj).toASN1Primitive());
    }

    @Override // p211gr.O5Z56VT6
    public abstract int hashCode();

    public abstract void ivfTYNl(H8UuVVi h8UuVVi, boolean z10);

    public final boolean mTWLV(RkdvoZ rkdvoZ) {
        return this == rkdvoZ || zDWsfFRp(rkdvoZ);
    }

    public abstract int q1ORKN(boolean z10);

    public void qLLw0g(OutputStream outputStream) {
        H8UuVVi h8UuVViEszJ2B0a = H8UuVVi.eszJ2B0a(outputStream);
        h8UuVViEszJ2B0a.sMxPLer(this, true);
        h8UuVViEszJ2B0a.eLbhX59K();
    }

    public final boolean yxejkub(XbU7b xbU7b) {
        if (this != xbU7b) {
            return xbU7b != null && zDWsfFRp(xbU7b.toASN1Primitive());
        }
        return true;
    }

    public abstract boolean zDWsfFRp(RkdvoZ rkdvoZ);

    public RkdvoZ c1pvtY() {
        return this;
    }

    public RkdvoZ eImdmIyv() {
        return this;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public final RkdvoZ toASN1Primitive() {
        return this;
    }
}
