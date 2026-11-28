package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ZzUok5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final Field eszJ2B0a;

        public void aXYSYCVY(Object obj, Object obj2) {
            try {
                this.eszJ2B0a.set(obj, obj2);
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        public void eszJ2B0a(Object obj, int i10) {
            try {
                this.eszJ2B0a.set(obj, Integer.valueOf(i10));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        public AAnYcst(Field field) {
            this.eszJ2B0a = field;
            field.setAccessible(true);
        }
    }

    public static void aXYSYCVY(QwG7ExJ qwG7ExJ, ObjectInputStream objectInputStream, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            qwG7ExJ.add(objectInputStream.readObject(), objectInputStream.readInt());
        }
    }

    public static int eLbhX59K(ObjectInputStream objectInputStream) {
        return objectInputStream.readInt();
    }

    public static AAnYcst eszJ2B0a(Class cls, String str) {
        try {
            return new AAnYcst(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e10) {
            throw new AssertionError(e10);
        }
    }

    public static void ivfTYNl(QwG7ExJ qwG7ExJ, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(qwG7ExJ.entrySet().size());
        for (QwG7ExJ.MY3jR mY3jR : qwG7ExJ.entrySet()) {
            objectOutputStream.writeObject(mY3jR.getElement());
            objectOutputStream.writeInt(mY3jR.getCount());
        }
    }

    public static void zDWsfFRp(Ncz6mJ ncz6mJ, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(ncz6mJ.asMap().size());
        for (Map.Entry entry : ncz6mJ.asMap().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            Iterator it2 = ((Collection) entry.getValue()).iterator();
            while (it2.hasNext()) {
                objectOutputStream.writeObject(it2.next());
            }
        }
    }
}
