package f5zilcb;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd extends RFQ3AA8 implements com.google.android.gms.common.api.MY3jR.XbU7b, AliKj1I {
    public final Account gWHlGdCk;
    public final Set rNBr2J6;
    public final LNd998w tsE7SX;

    public N1vNRFSd(Context context, Looper looper, int i10, LNd998w lNd998w, com.google.android.gms.common.api.N1vNRFSd.AAnYcst aAnYcst, com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 rfq3aa8) {
        this(context, looper, i10, lNd998w, (jcwfs78.N1vNRFSd) aAnYcst, (jcwfs78.SFMiYa) rfq3aa8);
    }

    @Override // f5zilcb.RFQ3AA8
    public final Set egsKh() {
        return this.rNBr2J6;
    }

    @Override // f5zilcb.RFQ3AA8
    public final Account mK94T() {
        return this.gWHlGdCk;
    }

    @Override // f5zilcb.RFQ3AA8
    public Executor nyeBEo() {
        return null;
    }

    public final Set rCZ0V(Set set) {
        Set setIQPti = iQPti(set);
        Iterator it2 = setIQPti.iterator();
        while (it2.hasNext()) {
            if (!set.contains((Scope) it2.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setIQPti;
    }

    @Override // com.google.android.gms.common.api.MY3jR.XbU7b
    public Set rjljd6i() {
        return dUI84() ? this.rNBr2J6 : Collections.EMPTY_SET;
    }

    public final LNd998w yRhi0ouT() {
        return this.tsE7SX;
    }

    public N1vNRFSd(Context context, Looper looper, int i10, LNd998w lNd998w, jcwfs78.N1vNRFSd n1vNRFSd, jcwfs78.SFMiYa sFMiYa) {
        this(context, looper, XbU7b.eszJ2B0a(context), uchv3v.N1vNRFSd.jAM6dcNA(), i10, lNd998w, (jcwfs78.N1vNRFSd) VVpVRy.uTIfLNK0(n1vNRFSd), (jcwfs78.SFMiYa) VVpVRy.uTIfLNK0(sFMiYa));
    }

    public N1vNRFSd(Context context, Looper looper, XbU7b xbU7b, uchv3v.N1vNRFSd n1vNRFSd, int i10, LNd998w lNd998w, jcwfs78.N1vNRFSd n1vNRFSd2, jcwfs78.SFMiYa sFMiYa) {
        super(context, looper, xbU7b, n1vNRFSd, i10, n1vNRFSd2 == null ? null : new IMpOqqn(n1vNRFSd2), sFMiYa != null ? new PGzD6265(sFMiYa) : null, lNd998w.zPJpxWz());
        this.tsE7SX = lNd998w;
        this.gWHlGdCk = lNd998w.eszJ2B0a();
        this.rNBr2J6 = rCZ0V(lNd998w.zDWsfFRp());
    }

    public Set iQPti(Set set) {
        return set;
    }
}
