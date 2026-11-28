package p211gr;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class MkXy0K3 extends AliKj1I {
    public byte[] gmzPK;

    public MkXy0K3(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'encoded' cannot be null");
        }
        this.gmzPK = bArr;
    }

    @Override // p211gr.AliKj1I
    public ItX6BnZf aNB31q() {
        return ((AliKj1I) eImdmIyv()).aNB31q();
    }

    @Override // p211gr.AliKj1I, p211gr.RkdvoZ
    public RkdvoZ c1pvtY() {
        sVizei();
        return super.c1pvtY();
    }

    @Override // p211gr.AliKj1I
    public XbU7b ceTXybVl(int i10) {
        sVizei();
        return super.ceTXybVl(i10);
    }

    @Override // p211gr.AliKj1I
    public Enumeration d3penA() {
        byte[] bArrHOK23P5 = hOK23P5();
        return bArrHOK23P5 != null ? new CadWAic(bArrHOK23P5) : super.d3penA();
    }

    @Override // p211gr.AliKj1I, p211gr.RkdvoZ
    public RkdvoZ eImdmIyv() {
        sVizei();
        return super.eImdmIyv();
    }

    public final synchronized byte[] hOK23P5() {
        return this.gmzPK;
    }

    @Override // p211gr.AliKj1I, p211gr.RkdvoZ, p211gr.O5Z56VT6
    public int hashCode() {
        sVizei();
        return super.hashCode();
    }

    @Override // p211gr.AliKj1I, java.lang.Iterable
    public Iterator iterator() {
        sVizei();
        return super.iterator();
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) {
        byte[] bArrHOK23P5 = hOK23P5();
        if (bArrHOK23P5 != null) {
            h8UuVVi.yxejkub(z10, 48, bArrHOK23P5);
        } else {
            super.eImdmIyv().ivfTYNl(h8UuVVi, z10);
        }
    }

    @Override // p211gr.AliKj1I
    public AAnYcst myMyVU() {
        return ((AliKj1I) eImdmIyv()).myMyVU();
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        byte[] bArrHOK23P5 = hOK23P5();
        return bArrHOK23P5 != null ? H8UuVVi.dUI84(z10, bArrHOK23P5.length) : super.eImdmIyv().q1ORKN(z10);
    }

    public final synchronized void sVizei() {
        if (this.gmzPK != null) {
            U080F u080f = new U080F(this.gmzPK, true);
            try {
                W7Cnq5 w7Cnq5RJCQt16 = u080f.rJCQt16();
                u080f.close();
                this.njNibPNp = w7Cnq5RJCQt16.dUI84();
                this.gmzPK = null;
            } catch (IOException e10) {
                throw new LksRT6("malformed ASN.1: " + e10, e10);
            }
        }
    }

    @Override // p211gr.AliKj1I
    public JQAVH sgXstV() {
        return ((AliKj1I) eImdmIyv()).sgXstV();
    }

    @Override // p211gr.AliKj1I
    public int size() {
        sVizei();
        return super.size();
    }

    @Override // p211gr.AliKj1I
    public Jg4Z0Io9 ydGaB1bU() {
        return ((AliKj1I) eImdmIyv()).ydGaB1bU();
    }
}
