package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O0DWnU implements UvR31Td {
    public static int rjljd6i(int i10, Object obj, Object obj2) {
        QChIE25g qChIE25g = (QChIE25g) obj;
        UjGBKKw ujGBKKw = (UjGBKKw) obj2;
        int iEszJ2B0a = 0;
        if (qChIE25g.isEmpty()) {
            return 0;
        }
        for (Map.Entry<Object, Object> entry : qChIE25g.entrySet()) {
            iEszJ2B0a += ujGBKKw.eszJ2B0a(i10, entry.getKey(), entry.getValue());
        }
        return iEszJ2B0a;
    }

    public static QChIE25g zPJpxWz(Object obj, Object obj2) {
        QChIE25g qChIE25gMutableCopy = (QChIE25g) obj;
        QChIE25g qChIE25g = (QChIE25g) obj2;
        if (!qChIE25g.isEmpty()) {
            if (!qChIE25gMutableCopy.isMutable()) {
                qChIE25gMutableCopy = qChIE25gMutableCopy.mutableCopy();
            }
            qChIE25gMutableCopy.mergeFrom(qChIE25g);
        }
        return qChIE25gMutableCopy;
    }

    @Override // androidx.datastore.preferences.protobuf.UvR31Td
    public UjGBKKw.MY3jR aXYSYCVY(Object obj) {
        return ((UjGBKKw) obj).eLbhX59K();
    }

    @Override // androidx.datastore.preferences.protobuf.UvR31Td
    public Map dUI84(Object obj) {
        return (QChIE25g) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.UvR31Td
    public Object eLbhX59K(Object obj) {
        ((QChIE25g) obj).makeImmutable();
        return obj;
    }

    @Override // androidx.datastore.preferences.protobuf.UvR31Td
    public Object eszJ2B0a(Object obj, Object obj2) {
        return zPJpxWz(obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.UvR31Td
    public Map ivfTYNl(Object obj) {
        return (QChIE25g) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.UvR31Td
    public boolean oZ7qYn(Object obj) {
        return !((QChIE25g) obj).isMutable();
    }

    @Override // androidx.datastore.preferences.protobuf.UvR31Td
    public Object osx7Pl0E(Object obj) {
        return QChIE25g.emptyMapField().mutableCopy();
    }

    @Override // androidx.datastore.preferences.protobuf.UvR31Td
    public int zDWsfFRp(int i10, Object obj, Object obj2) {
        return rjljd6i(i10, obj, obj2);
    }
}
