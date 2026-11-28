package l0cqwz;

import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst extends XR9Xco.RFQ3AA8 {
    public final int dUI84;
    public final List oZ7qYn;
    public final Size osx7Pl0E;
    public final nhyo99.JmXmcSi q1ORKN;
    public final nhyo99.JmXmcSi qLLw0g;
    public final boolean rjljd6i;
    public final RNKsLmd zPJpxWz;

    public AAnYcst(Size size, int i10, List list, boolean z10, nuw20tz.FtRxP0tp ftRxP0tp, RNKsLmd rNKsLmd, nhyo99.JmXmcSi jmXmcSi, nhyo99.JmXmcSi jmXmcSi2) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.osx7Pl0E = size;
        this.dUI84 = i10;
        if (list == null) {
            throw new NullPointerException("Null outputFormats");
        }
        this.oZ7qYn = list;
        this.rjljd6i = z10;
        this.zPJpxWz = rNKsLmd;
        if (jmXmcSi == null) {
            throw new NullPointerException("Null requestEdge");
        }
        this.qLLw0g = jmXmcSi;
        if (jmXmcSi2 == null) {
            throw new NullPointerException("Null errorEdge");
        }
        this.q1ORKN = jmXmcSi2;
    }

    @Override // l0cqwz.XR9Xco.RFQ3AA8
    public nhyo99.JmXmcSi aXYSYCVY() {
        return this.q1ORKN;
    }

    @Override // l0cqwz.XR9Xco.RFQ3AA8
    public nuw20tz.FtRxP0tp eLbhX59K() {
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof XR9Xco.RFQ3AA8) {
            XR9Xco.RFQ3AA8 rfq3aa8 = (XR9Xco.RFQ3AA8) obj;
            if (this.osx7Pl0E.equals(rfq3aa8.qLLw0g()) && this.dUI84 == rfq3aa8.zDWsfFRp() && this.oZ7qYn.equals(rfq3aa8.ivfTYNl()) && this.rjljd6i == rfq3aa8.uTIfLNK0()) {
                rfq3aa8.eLbhX59K();
                rfq3aa8.osx7Pl0E();
                if (this.qLLw0g.equals(rfq3aa8.oZ7qYn()) && this.q1ORKN.equals(rfq3aa8.aXYSYCVY())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((this.osx7Pl0E.hashCode() ^ 1000003) * 1000003) ^ this.dUI84) * 1000003) ^ this.oZ7qYn.hashCode()) * 1000003) ^ (this.rjljd6i ? 1231 : 1237)) * (-721379959)) ^ 0) * 1000003) ^ this.qLLw0g.hashCode()) * 1000003) ^ this.q1ORKN.hashCode();
    }

    @Override // l0cqwz.XR9Xco.RFQ3AA8
    public List ivfTYNl() {
        return this.oZ7qYn;
    }

    @Override // l0cqwz.XR9Xco.RFQ3AA8
    public nhyo99.JmXmcSi oZ7qYn() {
        return this.qLLw0g;
    }

    @Override // l0cqwz.XR9Xco.RFQ3AA8
    public RNKsLmd osx7Pl0E() {
        return this.zPJpxWz;
    }

    @Override // l0cqwz.XR9Xco.RFQ3AA8
    public Size qLLw0g() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "In{size=" + this.osx7Pl0E + ", inputFormat=" + this.dUI84 + ", outputFormats=" + this.oZ7qYn + ", virtualCamera=" + this.rjljd6i + ", imageReaderProxyProvider=" + ((Object) null) + ", postviewSettings=" + this.zPJpxWz + ", requestEdge=" + this.qLLw0g + ", errorEdge=" + this.q1ORKN + "}";
    }

    @Override // l0cqwz.XR9Xco.RFQ3AA8
    public boolean uTIfLNK0() {
        return this.rjljd6i;
    }

    @Override // l0cqwz.XR9Xco.RFQ3AA8
    public int zDWsfFRp() {
        return this.dUI84;
    }
}
