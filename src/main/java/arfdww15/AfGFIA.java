package arfdww15;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AfGFIA extends RNKsLmd {
    public AfGFIA(Object obj, Field field, Class cls) {
        super(obj, field, Array.newInstance((Class<?>) cls, 0).getClass());
    }

    public final void ivfTYNl(Collection collection) {
        Object[] objArr = (Object[]) eszJ2B0a();
        int i10 = 0;
        Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) osx7Pl0E(), (objArr == null ? 0 : objArr.length) + collection.size());
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, collection.size(), objArr.length);
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            objArr2[i10] = it2.next();
            i10++;
        }
        eLbhX59K(objArr2);
    }

    public final Class osx7Pl0E() {
        return aXYSYCVY().getType().getComponentType();
    }

    public final void zDWsfFRp(Collection collection) {
        Object[] objArr = (Object[]) eszJ2B0a();
        int length = objArr == null ? 0 : objArr.length;
        Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) osx7Pl0E(), collection.size() + length);
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            objArr2[length] = it2.next();
            length++;
        }
        eLbhX59K(objArr2);
    }
}
