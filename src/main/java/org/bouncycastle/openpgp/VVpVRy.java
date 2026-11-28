package org.bouncycastle.openpgp;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy implements Iterable {
    public p754yr.RFQ3AA8 njNibPNp;
    public Es.MY3jR vo5p9AUA;

    public class MY3jR implements Iterator {
        public boolean njNibPNp = false;
        public Object vo5p9AUA = null;

        public MY3jR() {
        }

        public final Object eszJ2B0a() {
            try {
                return VVpVRy.this.aXYSYCVY();
            } catch (IOException e10) {
                throw new Jg4Z0Io9("Iterator failed to get next object: " + e10.getMessage(), e10);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (!this.njNibPNp) {
                this.njNibPNp = true;
                this.vo5p9AUA = eszJ2B0a();
            }
            return this.vo5p9AUA != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.njNibPNp = false;
            return this.vo5p9AUA;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Cannot remove element from factory.");
        }
    }

    public VVpVRy(InputStream inputStream, Es.MY3jR mY3jR) {
        this.njNibPNp = new p754yr.RFQ3AA8(inputStream);
        this.vo5p9AUA = mY3jR;
    }

    public Object aXYSYCVY() throws IOException {
        int iEszJ2B0a = this.njNibPNp.eszJ2B0a();
        if (iEszJ2B0a == -1) {
            return null;
        }
        if (iEszJ2B0a == 8) {
            return new org.bouncycastle.openpgp.MY3jR(this.njNibPNp);
        }
        if (iEszJ2B0a == 14) {
            try {
                return AXWzg4r.mTWLV(this.njNibPNp, this.vo5p9AUA);
            } catch (XbU7b e10) {
                throw new IOException("processing error: " + e10.getMessage());
            }
        }
        if (iEszJ2B0a == 10) {
            return new Bv3FS(this.njNibPNp);
        }
        if (iEszJ2B0a == 11) {
            return new JQAVH(this.njNibPNp);
        }
        switch (iEszJ2B0a) {
            case 1:
            case 3:
                return new N1vNRFSd(this.njNibPNp);
            case 2:
                ArrayList arrayList = new ArrayList();
                while (this.njNibPNp.eszJ2B0a() == 2) {
                    try {
                        arrayList.add(new RkdvoZ(this.njNibPNp));
                    } catch (XbU7b e11) {
                        throw new IOException("can't create signature object: " + e11);
                    }
                }
                return new PGzD6265((RkdvoZ[]) arrayList.toArray(new RkdvoZ[arrayList.size()]));
            case 4:
                ArrayList arrayList2 = new ArrayList();
                while (this.njNibPNp.eszJ2B0a() == 4) {
                    try {
                        arrayList2.add(new SFMiYa(this.njNibPNp));
                    } catch (XbU7b e12) {
                        throw new IOException("can't create one pass signature object: " + e12);
                    }
                }
                return new U080F((SFMiYa[]) arrayList2.toArray(new SFMiYa[arrayList2.size()]));
            case 5:
                try {
                    return new H8UuVVi(this.njNibPNp, this.vo5p9AUA);
                } catch (XbU7b e13) {
                    throw new IOException("can't create secret key object: " + e13);
                }
            case 6:
                return new AXWzg4r(this.njNibPNp, this.vo5p9AUA);
            default:
                switch (iEszJ2B0a) {
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                        return this.njNibPNp.dUI84();
                    default:
                        throw new IOException("unknown object in stream: " + this.njNibPNp.eszJ2B0a());
                }
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new MY3jR();
    }

    public VVpVRy(byte[] bArr, Es.MY3jR mY3jR) {
        this(new ByteArrayInputStream(bArr), mY3jR);
    }
}
