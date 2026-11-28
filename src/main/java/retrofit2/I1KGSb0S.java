package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.Unit;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class I1KGSb0S {
    public static boolean aXYSYCVY = true;
    public static final Type[] eszJ2B0a = new Type[0];

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements ParameterizedType {
        public final Type[] gmzPK;
        public final Type njNibPNp;
        public final Type vo5p9AUA;

        public AAnYcst(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                if ((type == null) != (((Class) type2).getEnclosingClass() == null)) {
                    throw new IllegalArgumentException();
                }
            }
            for (Type type3 : typeArr) {
                Objects.requireNonNull(type3, "typeArgument == null");
                I1KGSb0S.aXYSYCVY(type3);
            }
            this.njNibPNp = type;
            this.vo5p9AUA = type2;
            this.gmzPK = (Type[]) typeArr.clone();
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && I1KGSb0S.zDWsfFRp(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.gmzPK.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.njNibPNp;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.vo5p9AUA;
        }

        public int hashCode() {
            int iHashCode = Arrays.hashCode(this.gmzPK) ^ this.vo5p9AUA.hashCode();
            Type type = this.njNibPNp;
            return iHashCode ^ (type != null ? type.hashCode() : 0);
        }

        public String toString() {
            Type[] typeArr = this.gmzPK;
            if (typeArr.length == 0) {
                return I1KGSb0S.n84TFkA9(this.vo5p9AUA);
            }
            StringBuilder sb2 = new StringBuilder((typeArr.length + 1) * 30);
            sb2.append(I1KGSb0S.n84TFkA9(this.vo5p9AUA));
            sb2.append("<");
            sb2.append(I1KGSb0S.n84TFkA9(this.gmzPK[0]));
            for (int i10 = 1; i10 < this.gmzPK.length; i10++) {
                sb2.append(", ");
                sb2.append(I1KGSb0S.n84TFkA9(this.gmzPK[i10]));
            }
            sb2.append(">");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements GenericArrayType {
        public final Type njNibPNp;

        public MY3jR(Type type) {
            this.njNibPNp = type;
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && I1KGSb0S.zDWsfFRp(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.njNibPNp;
        }

        public int hashCode() {
            return this.njNibPNp.hashCode();
        }

        public String toString() {
            return I1KGSb0S.n84TFkA9(this.njNibPNp) + p497q7.SFMiYa.SMS_CONSENT_LIST_V2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements WildcardType {
        public final Type njNibPNp;
        public final Type vo5p9AUA;

        public RFQ3AA8(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length > 1) {
                throw new IllegalArgumentException();
            }
            if (typeArr.length != 1) {
                throw new IllegalArgumentException();
            }
            if (typeArr2.length != 1) {
                typeArr[0].getClass();
                I1KGSb0S.aXYSYCVY(typeArr[0]);
                this.vo5p9AUA = null;
                this.njNibPNp = typeArr[0];
                return;
            }
            typeArr2[0].getClass();
            I1KGSb0S.aXYSYCVY(typeArr2[0]);
            if (typeArr[0] != Object.class) {
                throw new IllegalArgumentException();
            }
            this.vo5p9AUA = typeArr2[0];
            this.njNibPNp = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && I1KGSb0S.zDWsfFRp(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.vo5p9AUA;
            return type != null ? new Type[]{type} : I1KGSb0S.eszJ2B0a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.njNibPNp};
        }

        public int hashCode() {
            Type type = this.vo5p9AUA;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.njNibPNp.hashCode() + 31);
        }

        public String toString() {
            if (this.vo5p9AUA != null) {
                return "? super " + I1KGSb0S.n84TFkA9(this.vo5p9AUA);
            }
            if (this.njNibPNp == Object.class) {
                return "?";
            }
            return "? extends " + I1KGSb0S.n84TFkA9(this.njNibPNp);
        }
    }

    public static void aXYSYCVY(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException();
        }
    }

    public static Type dUI84(int i10, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i10 >= 0 && i10 < actualTypeArguments.length) {
            Type type = actualTypeArguments[i10];
            return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
        }
        throw new IllegalArgumentException("Index " + i10 + " not in range [0," + actualTypeArguments.length + ") for " + parameterizedType);
    }

    public static Class eLbhX59K(TypeVariable typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    public static ResponseBody eszJ2B0a(ResponseBody responseBody) {
        p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
        responseBody.source().lfkSI(n1vNRFSd);
        return ResponseBody.create(responseBody.contentType(), responseBody.contentLength(), n1vNRFSd);
    }

    public static Type ivfTYNl(Type type, Class cls, Class cls2) {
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
                    return ivfTYNl(cls.getGenericInterfaces()[i10], interfaces[i10], cls2);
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
                    return ivfTYNl(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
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
                return componentType == typeJAM6dcNA ? cls2 : new MY3jR(typeJAM6dcNA);
            }
        }
        if (type3 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type3;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeJAM6dcNA2 = jAM6dcNA(type, cls, genericComponentType);
            return genericComponentType == typeJAM6dcNA2 ? genericArrayType : new MY3jR(typeJAM6dcNA2);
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
            return z10 ? new AAnYcst(typeJAM6dcNA3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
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
                    return new RFQ3AA8(new Type[]{Object.class}, new Type[]{typeJAM6dcNA5});
                }
            } else {
                type4 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeJAM6dcNA6 = jAM6dcNA(type, cls, upperBounds[0]);
                    type4 = wildcardType;
                    if (typeJAM6dcNA6 != upperBounds[0]) {
                        return new RFQ3AA8(new Type[]{typeJAM6dcNA6}, eszJ2B0a);
                    }
                }
            }
        }
        return type4;
    }

    public static RuntimeException mTWLV(Method method, int i10, String str, Object... objArr) {
        return uYRSwDm(method, str + " (" + LksRT6.aXYSYCVY.eszJ2B0a(method, i10) + ")", objArr);
    }

    public static String n84TFkA9(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static Class oZ7qYn(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            throw new IllegalArgumentException();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) oZ7qYn(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return oZ7qYn(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
    }

    public static Type osx7Pl0E(int i10, ParameterizedType parameterizedType) {
        Type type = parameterizedType.getActualTypeArguments()[i10];
        return type instanceof WildcardType ? ((WildcardType) type).getLowerBounds()[0] : type;
    }

    public static void oyaOvpOs(Throwable th2) {
        if (th2 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th2);
        }
        if (th2 instanceof ThreadDeath) {
            throw ((ThreadDeath) th2);
        }
        if (th2 instanceof LinkageError) {
            throw ((LinkageError) th2);
        }
    }

    public static boolean q1ORKN(Annotation[] annotationArr, Class cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    public static int qLLw0g(Object[] objArr, Object obj) {
        for (int i10 = 0; i10 < objArr.length; i10++) {
            if (obj.equals(objArr[i10])) {
                return i10;
            }
        }
        throw new NoSuchElementException();
    }

    public static RuntimeException rJCQt16(Method method, Throwable th2, int i10, String str, Object... objArr) {
        return yxejkub(method, th2, str + " (" + LksRT6.aXYSYCVY.eszJ2B0a(method, i10) + ")", objArr);
    }

    public static Type rjljd6i(Type type, Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return jAM6dcNA(type, cls, ivfTYNl(type, cls, cls2));
        }
        throw new IllegalArgumentException();
    }

    public static Type rtsRj(Type type, Class cls, TypeVariable typeVariable) {
        Class clsELbhX59K = eLbhX59K(typeVariable);
        if (clsELbhX59K != null) {
            Type typeIvfTYNl = ivfTYNl(type, cls, clsELbhX59K);
            if (typeIvfTYNl instanceof ParameterizedType) {
                return ((ParameterizedType) typeIvfTYNl).getActualTypeArguments()[qLLw0g(clsELbhX59K.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    public static boolean uTIfLNK0(Type type) {
        return aXYSYCVY && type == Unit.class;
    }

    public static RuntimeException uYRSwDm(Method method, String str, Object... objArr) {
        return yxejkub(method, null, str, objArr);
    }

    public static RuntimeException yxejkub(Method method, Throwable th2, String str, Object... objArr) {
        return new IllegalArgumentException(String.format(str, objArr) + "\n    for method " + method.getDeclaringClass().getSimpleName() + "." + method.getName(), th2);
    }

    public static boolean zDWsfFRp(Type type, Type type2) {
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
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return zDWsfFRp(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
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

    public static boolean zPJpxWz(Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
                if (zPJpxWz(type2)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            return zPJpxWz(((GenericArrayType) type).getGenericComponentType());
        }
        if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
            return true;
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : type.getClass().getName()));
    }
}
