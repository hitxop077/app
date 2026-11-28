package p269io.netty.util.internal;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AliKj1I {
    public static final AliKj1I eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AliKj1I {
        public final Class aXYSYCVY;

        public AAnYcst(Class cls) {
            this.aXYSYCVY = cls;
        }

        @Override // p269io.netty.util.internal.AliKj1I
        public boolean ivfTYNl(Object obj) {
            return this.aXYSYCVY.isInstance(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends AliKj1I {
        @Override // p269io.netty.util.internal.AliKj1I
        public boolean ivfTYNl(Object obj) {
            return true;
        }
    }

    public static AliKj1I aXYSYCVY(Object obj, Class cls, String str) {
        Map mapJAM6dcNA = W7Cnq5.ivfTYNl().jAM6dcNA();
        Class<?> cls2 = obj.getClass();
        Map map = (Map) mapJAM6dcNA.get(cls2);
        if (map == null) {
            map = new HashMap();
            mapJAM6dcNA.put(cls2, map);
        }
        AliKj1I aliKj1I = (AliKj1I) map.get(str);
        if (aliKj1I != null) {
            return aliKj1I;
        }
        AliKj1I aliKj1IZDWsfFRp = zDWsfFRp(eLbhX59K(obj, cls, str));
        map.put(str, aliKj1IZDWsfFRp);
        return aliKj1IZDWsfFRp;
    }

    public static Class eLbhX59K(Object obj, Class cls, String str) {
        Class<?> cls2 = obj.getClass();
        while (true) {
            Class<?> superclass = cls2;
            while (superclass.getSuperclass() != cls) {
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    return eszJ2B0a(cls2, str);
                }
            }
            TypeVariable<Class<? super Object>>[] typeParameters = superclass.getSuperclass().getTypeParameters();
            int i10 = 0;
            while (true) {
                if (i10 >= typeParameters.length) {
                    i10 = -1;
                    break;
                }
                if (str.equals(typeParameters[i10].getName())) {
                    break;
                }
                i10++;
            }
            if (i10 < 0) {
                throw new IllegalStateException("unknown type parameter '" + str + "': " + cls);
            }
            Type genericSuperclass = superclass.getGenericSuperclass();
            if (!(genericSuperclass instanceof ParameterizedType)) {
                return Object.class;
            }
            Type rawType = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[i10];
            if (rawType instanceof ParameterizedType) {
                rawType = ((ParameterizedType) rawType).getRawType();
            }
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            if (rawType instanceof GenericArrayType) {
                Type genericComponentType = ((GenericArrayType) rawType).getGenericComponentType();
                if (genericComponentType instanceof ParameterizedType) {
                    genericComponentType = ((ParameterizedType) genericComponentType).getRawType();
                }
                if (genericComponentType instanceof Class) {
                    return Array.newInstance((Class<?>) genericComponentType, 0).getClass();
                }
            }
            if (!(rawType instanceof TypeVariable)) {
                return eszJ2B0a(cls2, str);
            }
            TypeVariable typeVariable = (TypeVariable) rawType;
            if (!(typeVariable.getGenericDeclaration() instanceof Class)) {
                return Object.class;
            }
            Class cls3 = (Class) typeVariable.getGenericDeclaration();
            String name = typeVariable.getName();
            if (!cls3.isAssignableFrom(cls2)) {
                return Object.class;
            }
            str = name;
            cls = cls3;
        }
    }

    public static Class eszJ2B0a(Class cls, String str) {
        throw new IllegalStateException("cannot determine the type of the type parameter '" + str + "': " + cls);
    }

    public static AliKj1I zDWsfFRp(Class cls) {
        Map mapRtsRj = W7Cnq5.ivfTYNl().rtsRj();
        AliKj1I aAnYcst = (AliKj1I) mapRtsRj.get(cls);
        if (aAnYcst == null) {
            aAnYcst = cls == Object.class ? eszJ2B0a : new AAnYcst(cls);
            mapRtsRj.put(cls, aAnYcst);
        }
        return aAnYcst;
    }

    public abstract boolean ivfTYNl(Object obj);
}
