package org.bouncycastle.openpgp;

import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements EY5bX {
    public int aXYSYCVY;
    public OutputStream eLbhX59K;
    public int eszJ2B0a;
    public p754yr.XbU7b zDWsfFRp;

    /* JADX INFO: renamed from: org.bouncycastle.openpgp.AAnYcst$AAnYcst, reason: collision with other inner class name */
    public class C2147AAnYcst extends DeflaterOutputStream implements AutoCloseable {
        public C2147AAnYcst(OutputStream outputStream, int i10, boolean z10) {
            super(outputStream, new Deflater(i10, z10));
        }

        @Override // java.util.zip.DeflaterOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            finish();
            ((DeflaterOutputStream) this).def.end();
        }
    }

    public static class MY3jR extends p180fr.RFQ3AA8 {
        public MY3jR(OutputStream outputStream) {
            super(outputStream);
        }

        @Override // p180fr.RFQ3AA8, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            uYRSwDm();
        }
    }

    public AAnYcst(int i10) {
        this(i10, -1);
    }

    public OutputStream aXYSYCVY(OutputStream outputStream) {
        if (this.eLbhX59K != null) {
            throw new IllegalStateException("generator already in open state");
        }
        this.zDWsfFRp = new p754yr.XbU7b(outputStream, 8);
        eszJ2B0a();
        return new Qq2TyU2J(this.eLbhX59K, this);
    }

    @Override // org.bouncycastle.openpgp.EY5bX
    public void close() throws IOException {
        OutputStream outputStream = this.eLbhX59K;
        if (outputStream != null) {
            if (outputStream != this.zDWsfFRp) {
                outputStream.close();
            }
            this.eLbhX59K = null;
            this.zDWsfFRp.eszJ2B0a();
            this.zDWsfFRp.flush();
            this.zDWsfFRp = null;
        }
    }

    public final void eszJ2B0a() {
        OutputStream c2147AAnYcst;
        this.zDWsfFRp.write(this.eszJ2B0a);
        int i10 = this.eszJ2B0a;
        if (i10 == 0) {
            c2147AAnYcst = this.zDWsfFRp;
        } else if (i10 == 1) {
            c2147AAnYcst = new C2147AAnYcst(this.zDWsfFRp, this.aXYSYCVY, true);
        } else if (i10 == 2) {
            c2147AAnYcst = new C2147AAnYcst(this.zDWsfFRp, this.aXYSYCVY, false);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException();
            }
            c2147AAnYcst = new MY3jR(this.zDWsfFRp);
        }
        this.eLbhX59K = c2147AAnYcst;
    }

    public AAnYcst(int i10, int i11) {
        if (i10 != 0 && i10 != 1 && i10 != 2 && i10 != 3) {
            throw new IllegalArgumentException("unknown compression algorithm");
        }
        if (i11 == -1 || (i11 >= 0 && i11 <= 9)) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        } else {
            throw new IllegalArgumentException("unknown compression level: " + i11);
        }
    }
}
