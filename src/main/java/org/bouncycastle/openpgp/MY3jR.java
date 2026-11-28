package org.bouncycastle.openpgp;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR {
    public p754yr.GU39Hcg eszJ2B0a;

    public class AAnYcst extends InflaterInputStream {
        public boolean njNibPNp;

        public AAnYcst(InputStream inputStream) {
            super(inputStream);
            this.njNibPNp = false;
        }

        @Override // java.util.zip.InflaterInputStream
        public void fill() throws IOException {
            if (this.njNibPNp) {
                throw new EOFException("Unexpected end of ZIP input stream");
            }
            InputStream inputStream = ((InflaterInputStream) this).in;
            byte[] bArr = ((InflaterInputStream) this).buf;
            int i10 = inputStream.read(bArr, 0, bArr.length);
            ((InflaterInputStream) this).len = i10;
            if (i10 == -1) {
                ((InflaterInputStream) this).buf[0] = 0;
                ((InflaterInputStream) this).len = 1;
                this.njNibPNp = true;
            }
            ((InflaterInputStream) this).inf.setInput(((InflaterInputStream) this).buf, 0, ((InflaterInputStream) this).len);
        }
    }

    /* JADX INFO: renamed from: org.bouncycastle.openpgp.MY3jR$MY3jR, reason: collision with other inner class name */
    public class C2148MY3jR extends InflaterInputStream {
        public boolean njNibPNp;

        public C2148MY3jR(InputStream inputStream, Inflater inflater) {
            super(inputStream, inflater);
            this.njNibPNp = false;
        }

        @Override // java.util.zip.InflaterInputStream
        public void fill() throws IOException {
            if (this.njNibPNp) {
                throw new EOFException("Unexpected end of ZIP input stream");
            }
            InputStream inputStream = ((InflaterInputStream) this).in;
            byte[] bArr = ((InflaterInputStream) this).buf;
            int i10 = inputStream.read(bArr, 0, bArr.length);
            ((InflaterInputStream) this).len = i10;
            if (i10 == -1) {
                ((InflaterInputStream) this).buf[0] = 0;
                ((InflaterInputStream) this).len = 1;
                this.njNibPNp = true;
            }
            ((InflaterInputStream) this).inf.setInput(((InflaterInputStream) this).buf, 0, ((InflaterInputStream) this).len);
        }
    }

    public MY3jR(p754yr.RFQ3AA8 rfq3aa8) throws IOException {
        p754yr.IMpOqqn iMpOqqnDUI84 = rfq3aa8.dUI84();
        if (iMpOqqnDUI84 instanceof p754yr.GU39Hcg) {
            this.eszJ2B0a = (p754yr.GU39Hcg) iMpOqqnDUI84;
            return;
        }
        throw new IOException("unexpected packet in stream: " + iMpOqqnDUI84);
    }

    public InputStream aXYSYCVY() throws XbU7b {
        if (eszJ2B0a() == 0) {
            return eLbhX59K();
        }
        if (eszJ2B0a() == 1) {
            return new C2148MY3jR(eLbhX59K(), new Inflater(true));
        }
        if (eszJ2B0a() == 2) {
            return new AAnYcst(eLbhX59K());
        }
        if (eszJ2B0a() != 3) {
            throw new XbU7b("can't recognise compression algorithm: " + eszJ2B0a());
        }
        try {
            return new p180fr.AAnYcst(eLbhX59K());
        } catch (IOException e10) {
            throw new XbU7b("I/O problem with stream: " + e10, e10);
        }
    }

    public InputStream eLbhX59K() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public int eszJ2B0a() {
        return this.eszJ2B0a.aXYSYCVY();
    }
}
