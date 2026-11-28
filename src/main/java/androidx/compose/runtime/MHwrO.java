package androidx.compose.runtime;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MHwrO implements ejcerpj.AAnYcst, Iterable, KMappedMarker {
    public final int gmzPK;
    public final Xad7syi njNibPNp;
    public final int vo5p9AUA;

    public MHwrO(Xad7syi xad7syi, int i10, int i11) {
        this.njNibPNp = xad7syi;
        this.vo5p9AUA = i10;
        this.gmzPK = i11;
    }

    private final void qLLw0g() {
        if (this.njNibPNp.ydGaB1bU() != this.gmzPK) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // ejcerpj.AAnYcst
    public String eLbhX59K() {
        if (!DuA2vx.d3penA(this.njNibPNp.egsKh(), this.vo5p9AUA)) {
            this.njNibPNp.kOOHmYh(this.vo5p9AUA);
            return null;
        }
        Object obj = this.njNibPNp.d3penA()[DuA2vx.nyeBEo(this.njNibPNp.egsKh(), this.vo5p9AUA)];
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Override // ejcerpj.AAnYcst
    public Iterable getData() {
        this.njNibPNp.kOOHmYh(this.vo5p9AUA);
        return new Qq2TyU2J(this.njNibPNp, this.vo5p9AUA);
    }

    @Override // ejcerpj.AAnYcst
    public Object getKey() {
        if (!DuA2vx.myMyVU(this.njNibPNp.egsKh(), this.vo5p9AUA)) {
            return Integer.valueOf(DuA2vx.aNB31q(this.njNibPNp.egsKh(), this.vo5p9AUA));
        }
        Object obj = this.njNibPNp.d3penA()[DuA2vx.rrOpSI(this.njNibPNp.egsKh(), this.vo5p9AUA)];
        Intrinsics.checkNotNull(obj);
        return obj;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        qLLw0g();
        this.njNibPNp.kOOHmYh(this.vo5p9AUA);
        Xad7syi xad7syi = this.njNibPNp;
        int i10 = this.vo5p9AUA;
        return new Kuh1mAB7(xad7syi, i10 + 1, i10 + DuA2vx.ceTXybVl(xad7syi.egsKh(), this.vo5p9AUA));
    }

    @Override // ejcerpj.AAnYcst
    public Object ivfTYNl() {
        qLLw0g();
        S104V s104vSVizei = this.njNibPNp.sVizei();
        try {
            return s104vSVizei.eszJ2B0a(this.vo5p9AUA);
        } finally {
            s104vSVizei.zDWsfFRp();
        }
    }

    @Override // ejcerpj.AAnYcst
    public Object wtGiK9b() {
        if (DuA2vx.ydGaB1bU(this.njNibPNp.egsKh(), this.vo5p9AUA)) {
            return this.njNibPNp.d3penA()[DuA2vx.m7KrVcu(this.njNibPNp.egsKh(), this.vo5p9AUA)];
        }
        return null;
    }

    @Override // ejcerpj.MY3jR
    public Iterable dUI84() {
        return this;
    }
}
