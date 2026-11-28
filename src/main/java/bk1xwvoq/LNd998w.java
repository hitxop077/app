package bk1xwvoq;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements GU39Hcg {
    public final XbU7b zDWsfFRp;

    public LNd998w(XbU7b xbU7b) {
        this.zDWsfFRp = xbU7b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LNd998w) && Intrinsics.areEqual(this.zDWsfFRp, ((LNd998w) obj).zDWsfFRp);
    }

    public int hashCode() {
        return this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "RealSizeResolver(size=" + this.zDWsfFRp + ')';
    }

    @Override // bk1xwvoq.GU39Hcg
    public Object zDWsfFRp(Continuation continuation) {
        return this.zDWsfFRp;
    }
}
