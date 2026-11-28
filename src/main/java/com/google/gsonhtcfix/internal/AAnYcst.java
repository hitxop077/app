package com.google.gsonhtcfix.internal;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static final Type[] eszJ2B0a = new Type[0];

    /* JADX INFO: renamed from: com.google.gsonhtcfix.internal.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0899AAnYcst implements ParameterizedType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type ownerType;
        private final Type rawType;
        private final Type[] typeArguments;

        public C0899AAnYcst(Type type, Type type2, Type... typeArr) {
            int i10 = 0;
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z10 = true;
                com.google.gsonhtcfix.internal.MY3jR.eszJ2B0a(type != null || cls.getEnclosingClass() == null);
                if (type != null && cls.getEnclosingClass() == null) {
                    z10 = false;
                }
                com.google.gsonhtcfix.internal.MY3jR.eszJ2B0a(z10);
            }
            this.ownerType = type == null ? null : AAnYcst.zDWsfFRp(type);
            this.rawType = AAnYcst.zDWsfFRp(type2);
            this.typeArguments = (Type[]) typeArr.clone();
            while (true) {
                Type[] typeArr2 = this.typeArguments;
                if (i10 >= typeArr2.length) {
                    return;
                }
                com.google.gsonhtcfix.internal.MY3jR.aXYSYCVY(typeArr2[i10]);
                AAnYcst.ivfTYNl(this.typeArguments[i10]);
                Type[] typeArr3 = this.typeArguments;
                typeArr3[i10] = AAnYcst.zDWsfFRp(typeArr3[i10]);
                i10++;
            }
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && AAnYcst.oZ7qYn(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.typeArguments.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.ownerType;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.rawType;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode()) ^ AAnYcst.yxejkub(this.ownerType);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder((this.typeArguments.length + 1) * 30);
            sb2.append(AAnYcst.bsO5Vo(this.rawType));
            if (this.typeArguments.length == 0) {
                return sb2.toString();
            }
            sb2.append("<");
            sb2.append(AAnYcst.bsO5Vo(this.typeArguments[0]));
            for (int i10 = 1; i10 < this.typeArguments.length; i10++) {
                sb2.append(", ");
                sb2.append(AAnYcst.bsO5Vo(this.typeArguments[i10]));
            }
            sb2.append(">");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements GenericArrayType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type componentType;

        public MY3jR(Type type) {
            this.componentType = AAnYcst.zDWsfFRp(type);
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && AAnYcst.oZ7qYn(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.componentType;
        }

        public int hashCode() {
            return this.componentType.hashCode();
        }

        public String toString() {
            return AAnYcst.bsO5Vo(this.componentType) + SFMiYa.SMS_CONSENT_LIST_V2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements WildcardType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type lowerBound;
        private final Type upperBound;

        public RFQ3AA8(Type[] typeArr, Type[] typeArr2) {
            com.google.gsonhtcfix.internal.MY3jR.eszJ2B0a(typeArr2.length <= 1);
            com.google.gsonhtcfix.internal.MY3jR.eszJ2B0a(typeArr.length == 1);
            if (typeArr2.length != 1) {
                com.google.gsonhtcfix.internal.MY3jR.aXYSYCVY(typeArr[0]);
                AAnYcst.ivfTYNl(typeArr[0]);
                this.lowerBound = null;
                this.upperBound = AAnYcst.zDWsfFRp(typeArr[0]);
                return;
            }
            com.google.gsonhtcfix.internal.MY3jR.aXYSYCVY(typeArr2[0]);
            AAnYcst.ivfTYNl(typeArr2[0]);
            com.google.gsonhtcfix.internal.MY3jR.eszJ2B0a(typeArr[0] == Object.class);
            this.lowerBound = AAnYcst.zDWsfFRp(typeArr2[0]);
            this.upperBound = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && AAnYcst.oZ7qYn(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.lowerBound;
            return type != null ? new Type[]{type} : AAnYcst.eszJ2B0a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.upperBound};
        }

        public int hashCode() {
            Type type = this.lowerBound;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.upperBound.hashCode() + 31);
        }

        public String toString() {
            if (this.lowerBound != null) {
                return "? super " + AAnYcst.bsO5Vo(this.lowerBound);
            }
            if (this.upperBound == Object.class) {
                return "?";
            }
            return "? extends " + AAnYcst.bsO5Vo(this.upperBound);
        }
    }

    public static String bsO5Vo(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static boolean dUI84(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static GenericArrayType eLbhX59K(Type type) {
        return new MY3jR(type);
    }

    public static void ivfTYNl(Type type) {
        com.google.gsonhtcfix.internal.MY3jR.eszJ2B0a(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    public static Type jAM6dcNA(Type type, Class cls, Type type2) {
        Type type3 = type2;
        while (type3 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type3;
            Type typeRtsRj = rtsRj(type, cls, typeVariable);
            if (typeRtsRj == typeVariable) {
                return typeRtsRj;
            }
            type3 = typeRtsRj;
        }
        if (type3 instanceof Class) {
            Class cls2 = (Class) type3;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Type typeJAM6dcNA = jAM6dcNA(type, cls, componentType);
                return componentType == typeJAM6dcNA ? cls2 : eLbhX59K(typeJAM6dcNA);
            }
        }
        if (type3 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type3;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeJAM6dcNA2 = jAM6dcNA(type, cls, genericComponentType);
            return genericComponentType == typeJAM6dcNA2 ? genericArrayType : eLbhX59K(typeJAM6dcNA2);
        }
        if (type3 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type3;
            Type ownerType = parameterizedType.getOwnerType();
            Type typeJAM6dcNA3 = jAM6dcNA(type, cls, ownerType);
            boolean z10 = typeJAM6dcNA3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i10 = 0; i10 < length; i10++) {
                Type typeJAM6dcNA4 = jAM6dcNA(type, cls, actualTypeArguments[i10]);
                if (typeJAM6dcNA4 != actualTypeArguments[i10]) {
                    if (!z10) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z10 = true;
                    }
                    actualTypeArguments[i10] = typeJAM6dcNA4;
                }
            }
            return z10 ? rJCQt16(typeJAM6dcNA3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z11 = type3 instanceof WildcardType;
        Type type4 = type3;
        if (z11) {
            WildcardType wildcardType = (WildcardType) type3;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type typeJAM6dcNA5 = jAM6dcNA(type, cls, lowerBounds[0]);
                type4 = wildcardType;
                if (typeJAM6dcNA5 != lowerBounds[0]) {
                    return n84TFkA9(typeJAM6dcNA5);
                }
            } else {
                type4 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeJAM6dcNA6 = jAM6dcNA(type, cls, upperBounds[0]);
                    type4 = wildcardType;
                    if (typeJAM6dcNA6 != upperBounds[0]) {
                        return oyaOvpOs(typeJAM6dcNA6);
                    }
                }
            }
        }
        return type4;
    }

    public static int mTWLV(Object[] objArr, Object obj) {
        for (int i10 = 0; i10 < objArr.length; i10++) {
            if (obj.equals(objArr[i10])) {
                return i10;
            }
        }
        throw new NoSuchElementException();
    }

    public static WildcardType n84TFkA9(Type type) {
        return new RFQ3AA8(new Type[]{Object.class}, new Type[]{type});
    }

    public static boolean oZ7qYn(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return dUI84(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return oZ7qYn(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static Class osx7Pl0E(TypeVariable typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    public static WildcardType oyaOvpOs(Type type) {
        return new RFQ3AA8(new Type[]{type}, eszJ2B0a);
    }

    public static Type[] q1ORKN(Type type, Class cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type typeUYRSwDm = uYRSwDm(type, cls, Map.class);
        return typeUYRSwDm instanceof ParameterizedType ? ((ParameterizedType) typeUYRSwDm).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    public static Type qLLw0g(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i10 = 0; i10 < length; i10++) {
                Class<?> cls3 = interfaces[i10];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i10];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return qLLw0g(cls.getGenericInterfaces()[i10], interfaces[i10], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return qLLw0g(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static ParameterizedType rJCQt16(Type type, Type type2, Type... typeArr) {
        return new C0899AAnYcst(type, type2, typeArr);
    }

    public static Type rjljd6i(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    public static Type rtsRj(Type type, Class cls, TypeVariable typeVariable) {
        Class clsOsx7Pl0E = osx7Pl0E(typeVariable);
        if (clsOsx7Pl0E != null) {
            Type typeQLLw0g = qLLw0g(type, cls, clsOsx7Pl0E);
            if (typeQLLw0g instanceof ParameterizedType) {
                return ((ParameterizedType) typeQLLw0g).getActualTypeArguments()[mTWLV(clsOsx7Pl0E.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    public static Class uTIfLNK0(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            com.google.gsonhtcfix.internal.MY3jR.eszJ2B0a(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) uTIfLNK0(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return uTIfLNK0(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? SFMiYa.ORDER_SUMMARY_STATUS_NULL : type.getClass().getName()));
    }

    public static Type uYRSwDm(Type type, Class cls, Class cls2) {
        com.google.gsonhtcfix.internal.MY3jR.eszJ2B0a(cls2.isAssignableFrom(cls));
        return jAM6dcNA(type, cls, qLLw0g(type, cls, cls2));
    }

    public static int yxejkub(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public static Type zDWsfFRp(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new MY3jR(zDWsfFRp(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new C0899AAnYcst(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new MY3jR(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new RFQ3AA8(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static Type zPJpxWz(Type type, Class cls) {
        Type typeUYRSwDm = uYRSwDm(type, cls, Collection.class);
        if (typeUYRSwDm instanceof WildcardType) {
            typeUYRSwDm = ((WildcardType) typeUYRSwDm).getUpperBounds()[0];
        }
        return typeUYRSwDm instanceof ParameterizedType ? ((ParameterizedType) typeUYRSwDm).getActualTypeArguments()[0] : Object.class;
    }
}
