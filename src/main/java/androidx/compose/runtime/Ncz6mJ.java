package androidx.compose.runtime;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Ncz6mJ implements ejcerpj.AAnYcst, Iterable, KMappedMarker {
    public final Iterable fdmP9GD = this;
    public final ZTkvew3 gmzPK;
    public final Xad7syi njNibPNp;
    public final int vo5p9AUA;
    public final Object xINpNt2d;
    public final IWF8xU2q zYD7SXW6;

    public Ncz6mJ(Xad7syi xad7syi, int i10, ZTkvew3 zTkvew3, IWF8xU2q iWF8xU2q) {
        this.njNibPNp = xad7syi;
        this.vo5p9AUA = i10;
        this.gmzPK = zTkvew3;
        this.zYD7SXW6 = iWF8xU2q;
        this.xINpNt2d = Integer.valueOf(zTkvew3.ivfTYNl());
    }

    @Override // ejcerpj.MY3jR
    public Iterable dUI84() {
        return this.fdmP9GD;
    }

    @Override // ejcerpj.AAnYcst
    public String eLbhX59K() {
        return this.gmzPK.osx7Pl0E();
    }

    @Override // ejcerpj.AAnYcst
    public Iterable getData() {
        return new FgkUs1(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
    }

    @Override // ejcerpj.AAnYcst
    public Object getKey() {
        return this.xINpNt2d;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new TEyEX(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
    }

    @Override // ejcerpj.AAnYcst
    public Object ivfTYNl() {
        return this.zYD7SXW6.eszJ2B0a(this.njNibPNp);
    }

    @Override // ejcerpj.AAnYcst
    public Object wtGiK9b() {
        return null;
    }
}
