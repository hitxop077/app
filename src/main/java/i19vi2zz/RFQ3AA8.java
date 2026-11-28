package i19vi2zz;

import android.os.IBinder;
import f5zilcb.VVpVRy;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 extends AAnYcst.MY3jR {
    public final Object njNibPNp;

    public RFQ3AA8(Object obj) {
        this.njNibPNp = obj;
    }

    public static AAnYcst ahxwvx7(Object obj) {
        return new RFQ3AA8(obj);
    }

    public static Object jcL6PiUV(AAnYcst aAnYcst) {
        if (aAnYcst instanceof RFQ3AA8) {
            return ((RFQ3AA8) aAnYcst).njNibPNp;
        }
        IBinder iBinderAsBinder = aAnYcst.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i10 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i10++;
                field = field2;
            }
        }
        if (i10 != 1) {
            int length = declaredFields.length;
            StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 53);
            sb2.append("Unexpected number of IObjectWrapper declared fields: ");
            sb2.append(length);
            throw new IllegalArgumentException(sb2.toString());
        }
        VVpVRy.uTIfLNK0(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e10) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e10);
        } catch (NullPointerException e11) {
            throw new IllegalArgumentException("Binder object is null.", e11);
        }
    }
}
