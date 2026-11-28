package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class PYjlD implements Si68Zh {
    protected int zza = 0;

    public static void osx7Pl0E(Iterable iterable, List list) {
        X7A0Z9c.ivfTYNl(iterable);
        if (iterable instanceof UqxrpY) {
            List listZza = ((UqxrpY) iterable).zza();
            UqxrpY uqxrpY = (UqxrpY) list;
            int size = list.size();
            for (Object obj : listZza) {
                if (obj == null) {
                    String str = "Element at index " + (uqxrpY.size() - size) + " is null.";
                    for (int size2 = uqxrpY.size() - 1; size2 >= size; size2--) {
                        uqxrpY.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof QYn9P) {
                    uqxrpY.hFmLjv((QYn9P) obj);
                } else if (obj instanceof byte[]) {
                    uqxrpY.hFmLjv(QYn9P.zza((byte[]) obj));
                } else {
                    uqxrpY.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof NDCqtK) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
        }
        int size3 = list.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String str2 = "Element at index " + (list.size() - size3) + " is null.";
                for (int size4 = list.size() - 1; size4 >= size3; size4--) {
                    list.remove(size4);
                }
                throw new NullPointerException(str2);
            }
            list.add(obj2);
        }
    }

    public abstract int dUI84();

    public abstract int ivfTYNl(GJMKnq gJMKnq);

    public abstract void oZ7qYn(int i10);

    public final byte[] rjljd6i() {
        try {
            byte[] bArr = new byte[aXYSYCVY()];
            EknO3 eknO3JdF33N = EknO3.jdF33N(bArr);
            eszJ2B0a(eknO3JdF33N);
            eknO3JdF33N.gA0EO();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e10);
        }
    }
}
