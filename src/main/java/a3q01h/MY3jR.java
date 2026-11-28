package a3q01h;

import java.util.Arrays;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class MY3jR extends XbU7b {
    public final byte[] aXYSYCVY;
    public final Iterable eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class AAnYcst extends XbU7b.MY3jR {
        public byte[] aXYSYCVY;
        public Iterable eszJ2B0a;

        @Override // a3q01h.XbU7b.MY3jR
        public XbU7b.MY3jR aXYSYCVY(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.eszJ2B0a = iterable;
            return this;
        }

        @Override // a3q01h.XbU7b.MY3jR
        public XbU7b.MY3jR eLbhX59K(byte[] bArr) {
            this.aXYSYCVY = bArr;
            return this;
        }

        @Override // a3q01h.XbU7b.MY3jR
        public XbU7b eszJ2B0a() {
            String str = "";
            if (this.eszJ2B0a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new MY3jR(this.eszJ2B0a, this.aXYSYCVY);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    @Override // a3q01h.XbU7b
    public Iterable aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // a3q01h.XbU7b
    public byte[] eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof XbU7b) {
            XbU7b xbU7b = (XbU7b) obj;
            if (this.eszJ2B0a.equals(xbU7b.aXYSYCVY())) {
                if (Arrays.equals(this.aXYSYCVY, xbU7b instanceof MY3jR ? ((MY3jR) xbU7b).aXYSYCVY : xbU7b.eLbhX59K())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.aXYSYCVY);
    }

    public MY3jR(Iterable iterable, byte[] bArr) {
        this.eszJ2B0a = iterable;
        this.aXYSYCVY = bArr;
    }

    public String toString() {
        return qYkcJkCHDCbfS.HrELIEb + this.eszJ2B0a + ", extras=" + Arrays.toString(this.aXYSYCVY) + "}";
    }
}
