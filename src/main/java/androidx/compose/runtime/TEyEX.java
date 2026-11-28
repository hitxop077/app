package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class TEyEX implements Iterator, KMappedMarker {
    public int fdmP9GD;
    public final ZTkvew3 gmzPK;
    public final Xad7syi njNibPNp;
    public final int vo5p9AUA;
    public final int xINpNt2d;
    public final IWF8xU2q zYD7SXW6;

    public TEyEX(Xad7syi xad7syi, int i10, ZTkvew3 zTkvew3, IWF8xU2q iWF8xU2q) {
        this.njNibPNp = xad7syi;
        this.vo5p9AUA = i10;
        this.gmzPK = zTkvew3;
        this.zYD7SXW6 = iWF8xU2q;
        this.xINpNt2d = xad7syi.ydGaB1bU();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public ejcerpj.AAnYcst next() {
        Object obj;
        ArrayList arrayListZDWsfFRp = this.gmzPK.zDWsfFRp();
        if (arrayListZDWsfFRp != null) {
            int i10 = this.fdmP9GD;
            this.fdmP9GD = i10 + 1;
            obj = arrayListZDWsfFRp.get(i10);
        } else {
            obj = null;
        }
        if (obj instanceof LNd998w) {
            return new MHwrO(this.njNibPNp, ((LNd998w) obj).eszJ2B0a(), this.xINpNt2d);
        }
        if (obj instanceof ZTkvew3) {
            return new Ncz6mJ(this.njNibPNp, this.vo5p9AUA, (ZTkvew3) obj, new CadWAic(this.zYD7SXW6, this.fdmP9GD - 1));
        }
        Gyx10a.oyaOvpOs("Unexpected group information structure");
        throw new KotlinNothingValueException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        ArrayList arrayListZDWsfFRp = this.gmzPK.zDWsfFRp();
        return arrayListZDWsfFRp != null && this.fdmP9GD < arrayListZDWsfFRp.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
