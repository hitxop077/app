package bcbyb2;

import com.google.android.gms.measurement.internal.zzbc;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GMtmhHQ implements Iterator {
    public Iterator njNibPNp;
    public final /* synthetic */ zzbc vo5p9AUA;

    public GMtmhHQ(zzbc zzbcVar) {
        this.vo5p9AUA = zzbcVar;
        this.njNibPNp = zzbcVar.njNibPNp.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.njNibPNp.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return (String) this.njNibPNp.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
