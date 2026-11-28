package d0jit6e;

import android.hardware.camera2.params.SessionConfiguration;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements N1vNRFSd {
    public final List eszJ2B0a;

    public MY3jR(List list) {
        this.eszJ2B0a = list;
    }

    @Override // d0jit6e.N1vNRFSd
    public N1vNRFSd.MY3jR eszJ2B0a(SessionConfiguration sessionConfiguration) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            N1vNRFSd.MY3jR mY3jREszJ2B0a = ((N1vNRFSd) it2.next()).eszJ2B0a(sessionConfiguration);
            if (mY3jREszJ2B0a.eszJ2B0a() != 0) {
                return mY3jREszJ2B0a;
            }
        }
        return new N1vNRFSd.MY3jR(0, 0, 0L);
    }
}
