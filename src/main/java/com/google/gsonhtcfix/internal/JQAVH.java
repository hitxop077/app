package com.google.gsonhtcfix.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends JQAVH {
        public final /* synthetic */ Method eszJ2B0a;

        public AAnYcst(Method method) {
            this.eszJ2B0a = method;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends JQAVH {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends JQAVH {
        public final /* synthetic */ Object aXYSYCVY;
        public final /* synthetic */ Method eszJ2B0a;

        public MY3jR(Method method, Object obj) {
            this.eszJ2B0a = method;
            this.aXYSYCVY = obj;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends JQAVH {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ Method eszJ2B0a;

        public RFQ3AA8(Method method, int i10) {
            this.eszJ2B0a = method;
            this.aXYSYCVY = i10;
        }
    }

    public static JQAVH eszJ2B0a() {
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    return new MY3jR(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
                } catch (Exception unused) {
                    Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod.setAccessible(true);
                    return new AAnYcst(declaredMethod);
                }
            } catch (Exception unused2) {
                Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                declaredMethod2.setAccessible(true);
                int iIntValue = ((Integer) declaredMethod2.invoke(null, Object.class)).intValue();
                Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                declaredMethod3.setAccessible(true);
                return new RFQ3AA8(declaredMethod3, iIntValue);
            }
        } catch (Exception unused3) {
            return new LNd998w();
        }
    }
}
