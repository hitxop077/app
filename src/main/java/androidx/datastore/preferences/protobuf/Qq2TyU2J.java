package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Qq2TyU2J implements EY5bX {
    public static RkdvoZ.AAnYcst zDWsfFRp(Object obj, long j10) {
        return (RkdvoZ.AAnYcst) ZIAa4n.z3luKc(obj, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.EY5bX
    public void aXYSYCVY(Object obj, long j10) {
        zDWsfFRp(obj, j10).uTIfLNK0();
    }

    @Override // androidx.datastore.preferences.protobuf.EY5bX
    public List eLbhX59K(Object obj, long j10) {
        RkdvoZ.AAnYcst aAnYcstZDWsfFRp = zDWsfFRp(obj, j10);
        if (aAnYcstZDWsfFRp.rJCQt16()) {
            return aAnYcstZDWsfFRp;
        }
        int size = aAnYcstZDWsfFRp.size();
        RkdvoZ.AAnYcst aAnYcstZPJpxWz = aAnYcstZDWsfFRp.zPJpxWz(size == 0 ? 10 : size * 2);
        ZIAa4n.bzHsCEa(obj, j10, aAnYcstZPJpxWz);
        return aAnYcstZPJpxWz;
    }

    @Override // androidx.datastore.preferences.protobuf.EY5bX
    public void eszJ2B0a(Object obj, Object obj2, long j10) {
        RkdvoZ.AAnYcst aAnYcstZDWsfFRp = zDWsfFRp(obj, j10);
        RkdvoZ.AAnYcst aAnYcstZDWsfFRp2 = zDWsfFRp(obj2, j10);
        int size = aAnYcstZDWsfFRp.size();
        int size2 = aAnYcstZDWsfFRp2.size();
        if (size > 0 && size2 > 0) {
            if (!aAnYcstZDWsfFRp.rJCQt16()) {
                aAnYcstZDWsfFRp = aAnYcstZDWsfFRp.zPJpxWz(size2 + size);
            }
            aAnYcstZDWsfFRp.addAll(aAnYcstZDWsfFRp2);
        }
        if (size > 0) {
            aAnYcstZDWsfFRp2 = aAnYcstZDWsfFRp;
        }
        ZIAa4n.bzHsCEa(obj, j10, aAnYcstZDWsfFRp2);
    }
}
