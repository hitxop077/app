package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class UjGBKKw implements I1KGSb0S {
    public static int rjljd6i(int i10, Object obj, Object obj2) {
        RNKsLmd rNKsLmd = (RNKsLmd) obj;
        android.support.v4.media.MY3jR.eszJ2B0a(obj2);
        if (rNKsLmd.isEmpty()) {
            return 0;
        }
        Iterator<Map.Entry<Object, Object>> it2 = rNKsLmd.entrySet().iterator();
        if (!it2.hasNext()) {
            return 0;
        }
        Map.Entry<Object, Object> next = it2.next();
        next.getKey();
        next.getValue();
        throw null;
    }

    public static RNKsLmd zPJpxWz(Object obj, Object obj2) {
        RNKsLmd rNKsLmdMutableCopy = (RNKsLmd) obj;
        RNKsLmd rNKsLmd = (RNKsLmd) obj2;
        if (!rNKsLmd.isEmpty()) {
            if (!rNKsLmdMutableCopy.isMutable()) {
                rNKsLmdMutableCopy = rNKsLmdMutableCopy.mutableCopy();
            }
            rNKsLmdMutableCopy.mergeFrom(rNKsLmd);
        }
        return rNKsLmdMutableCopy;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I1KGSb0S
    public AfGFIA.MY3jR aXYSYCVY(Object obj) {
        android.support.v4.media.MY3jR.eszJ2B0a(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I1KGSb0S
    public Map dUI84(Object obj) {
        return (RNKsLmd) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I1KGSb0S
    public Object eLbhX59K(Object obj) {
        ((RNKsLmd) obj).makeImmutable();
        return obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I1KGSb0S
    public Object eszJ2B0a(Object obj, Object obj2) {
        return zPJpxWz(obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I1KGSb0S
    public Map ivfTYNl(Object obj) {
        return (RNKsLmd) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I1KGSb0S
    public boolean oZ7qYn(Object obj) {
        return !((RNKsLmd) obj).isMutable();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I1KGSb0S
    public Object osx7Pl0E(Object obj) {
        return RNKsLmd.emptyMapField().mutableCopy();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I1KGSb0S
    public int zDWsfFRp(int i10, Object obj, Object obj2) {
        return rjljd6i(i10, obj, obj2);
    }
}
