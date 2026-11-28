package l2hxr7s;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b implements HicDZW {
    public final GU39Hcg zDWsfFRp;

    public XbU7b(GU39Hcg gU39Hcg) {
        this.zDWsfFRp = gU39Hcg;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XbU7b) && Intrinsics.areEqual(this.zDWsfFRp, ((XbU7b) obj).zDWsfFRp);
    }

    public int hashCode() {
        return this.zDWsfFRp.hashCode();
    }

    @Override // l2hxr7s.HicDZW
    public Object zDWsfFRp(Continuation continuation) {
        return this.zDWsfFRp;
    }
}
