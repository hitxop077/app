package com.google.common.reflect;

import com.google.common.base.JmXmcSi;
import com.google.common.base.O5Z56VT6;
import com.google.common.base.VVpVRy;
import com.google.common.collect.Acgsei;
import com.google.common.collect.JnxaAci;
import com.google.common.collect.QeEV5ji;
import com.google.common.collect.UhFXwfhx;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.AccessControlException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.text.Typography;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class HicDZW {
    public static final com.google.common.base.JQAVH eszJ2B0a = com.google.common.base.JQAVH.dUI84(", ").rjljd6i(SFMiYa.ORDER_SUMMARY_STATUS_NULL);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public static final AAnYcst OWNED_BY_ENCLOSING_CLASS = new MY3jR("OWNED_BY_ENCLOSING_CLASS", 0);
        public static final AAnYcst LOCAL_CLASS_HAS_NO_OWNER = new RFQ3AA8("LOCAL_CLASS_HAS_NO_OWNER", 1);
        private static final /* synthetic */ AAnYcst[] $VALUES = $values();
        static final AAnYcst JVM_BEHAVIOR = detectJvmBehavior();

        /* JADX INFO: renamed from: com.google.common.reflect.HicDZW$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0876AAnYcst {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class LNd998w extends C0876AAnYcst {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final enum MY3jR extends AAnYcst {
            public MY3jR(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.HicDZW.AAnYcst
            public Class<?> getOwnerType(Class<?> cls) {
                return cls.getEnclosingClass();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final enum RFQ3AA8 extends AAnYcst {
            public RFQ3AA8(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.HicDZW.AAnYcst
            public Class<?> getOwnerType(Class<?> cls) {
                if (cls.isLocalClass()) {
                    return null;
                }
                return cls.getEnclosingClass();
            }
        }

        private static /* synthetic */ AAnYcst[] $values() {
            return new AAnYcst[]{OWNED_BY_ENCLOSING_CLASS, LOCAL_CLASS_HAS_NO_OWNER};
        }

        private AAnYcst(String str, int i10) {
            super(str, i10);
        }

        private static AAnYcst detectJvmBehavior() {
            new LNd998w();
            ParameterizedType parameterizedType = (ParameterizedType) LNd998w.class.getGenericSuperclass();
            Objects.requireNonNull(parameterizedType);
            ParameterizedType parameterizedType2 = parameterizedType;
            for (AAnYcst aAnYcst : values()) {
                if (aAnYcst.getOwnerType(C0876AAnYcst.class) == parameterizedType2.getOwnerType()) {
                    return aAnYcst;
                }
            }
            throw new AssertionError();
        }

        public static AAnYcst valueOf(String str) {
            return (AAnYcst) Enum.valueOf(AAnYcst.class, str);
        }

        public static AAnYcst[] values() {
            return (AAnYcst[]) $VALUES.clone();
        }

        public abstract Class<?> getOwnerType(Class<?> cls);

        public /* synthetic */ AAnYcst(String str, int i10, MY3jR mY3jR) {
            this(str, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements InvocationHandler {
        public static final QeEV5ji aXYSYCVY;
        public final W7Cnq5 eszJ2B0a;

        static {
            QeEV5ji.AAnYcst aAnYcstBuilder = QeEV5ji.builder();
            for (Method method : W7Cnq5.class.getMethods()) {
                if (method.getDeclaringClass().equals(W7Cnq5.class)) {
                    try {
                        method.setAccessible(true);
                    } catch (AccessControlException unused) {
                    }
                    aAnYcstBuilder.oZ7qYn(method.getName(), method);
                }
            }
            aXYSYCVY = aAnYcstBuilder.eLbhX59K();
        }

        public GU39Hcg(W7Cnq5 w7Cnq5) {
            this.eszJ2B0a = w7Cnq5;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Method method2 = (Method) aXYSYCVY.get(name);
            if (method2 == null) {
                throw new UnsupportedOperationException(name);
            }
            try {
                return method2.invoke(this.eszJ2B0a, objArr);
            } catch (InvocationTargetException e10) {
                throw e10.getCause();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.HicDZW$HicDZW, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0877HicDZW implements WildcardType, Serializable {
        private static final long serialVersionUID = 0;
        private final UhFXwfhx lowerBounds;
        private final UhFXwfhx upperBounds;

        public C0877HicDZW(Type[] typeArr, Type[] typeArr2) {
            HicDZW.osx7Pl0E(typeArr, "lower bound for wildcard");
            HicDZW.osx7Pl0E(typeArr2, "upper bound for wildcard");
            LNd998w lNd998w = LNd998w.CURRENT;
            this.lowerBounds = lNd998w.usedInGenericType(typeArr);
            this.upperBounds = lNd998w.usedInGenericType(typeArr2);
        }

        public boolean equals(Object obj) {
            if (obj instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) obj;
                if (this.lowerBounds.equals(Arrays.asList(wildcardType.getLowerBounds())) && this.upperBounds.equals(Arrays.asList(wildcardType.getUpperBounds()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            return HicDZW.jAM6dcNA(this.lowerBounds);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return HicDZW.jAM6dcNA(this.upperBounds);
        }

        public int hashCode() {
            return this.lowerBounds.hashCode() ^ this.upperBounds.hashCode();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("?");
            Acgsei it2 = this.lowerBounds.iterator();
            while (it2.hasNext()) {
                Type type = (Type) it2.next();
                sb2.append(" super ");
                sb2.append(LNd998w.CURRENT.typeName(type));
            }
            for (Type type2 : HicDZW.dUI84(this.upperBounds)) {
                sb2.append(" extends ");
                sb2.append(LNd998w.CURRENT.typeName(type2));
            }
            return sb2.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class LNd998w {
        private static final /* synthetic */ LNd998w[] $VALUES;
        static final LNd998w CURRENT;
        public static final LNd998w JAVA6;
        public static final LNd998w JAVA7;
        public static final LNd998w JAVA8;
        public static final LNd998w JAVA9;

        /* JADX INFO: compiled from: Obfuscated */
        public final enum AAnYcst extends LNd998w {
            public AAnYcst(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.HicDZW.LNd998w
            public Type newArrayType(Type type) {
                return type instanceof Class ? HicDZW.oZ7qYn((Class) type) : new RFQ3AA8(type);
            }

            @Override // com.google.common.reflect.HicDZW.LNd998w
            public Type usedInGenericType(Type type) {
                return (Type) O5Z56VT6.uYRSwDm(type);
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.HicDZW$LNd998w$LNd998w, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public final enum C0878LNd998w extends LNd998w {
            public C0878LNd998w(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.HicDZW.LNd998w
            public boolean jdkTypeDuplicatesOwnerName() {
                return false;
            }

            @Override // com.google.common.reflect.HicDZW.LNd998w
            public Type newArrayType(Type type) {
                return LNd998w.JAVA8.newArrayType(type);
            }

            @Override // com.google.common.reflect.HicDZW.LNd998w
            public String typeName(Type type) {
                return LNd998w.JAVA8.typeName(type);
            }

            @Override // com.google.common.reflect.HicDZW.LNd998w
            public Type usedInGenericType(Type type) {
                return LNd998w.JAVA8.usedInGenericType(type);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final enum MY3jR extends LNd998w {
            public MY3jR(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.HicDZW.LNd998w
            public Type usedInGenericType(Type type) {
                O5Z56VT6.uYRSwDm(type);
                if (!(type instanceof Class)) {
                    return type;
                }
                Class cls = (Class) type;
                return cls.isArray() ? new RFQ3AA8(cls.getComponentType()) : type;
            }

            @Override // com.google.common.reflect.HicDZW.LNd998w
            public GenericArrayType newArrayType(Type type) {
                return new RFQ3AA8(type);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class N1vNRFSd extends com.google.common.reflect.RFQ3AA8 {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final enum RFQ3AA8 extends LNd998w {
            public RFQ3AA8(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.HicDZW.LNd998w
            public Type newArrayType(Type type) {
                return LNd998w.JAVA7.newArrayType(type);
            }

            @Override // com.google.common.reflect.HicDZW.LNd998w
            public String typeName(Type type) {
                try {
                    return (String) Type.class.getMethod("getTypeName", null).invoke(type, null);
                } catch (IllegalAccessException e10) {
                    e = e10;
                    throw new RuntimeException(e);
                } catch (NoSuchMethodException unused) {
                    throw new AssertionError("Type.getTypeName should be available in Java 8");
                } catch (InvocationTargetException e11) {
                    e = e11;
                    throw new RuntimeException(e);
                }
            }

            @Override // com.google.common.reflect.HicDZW.LNd998w
            public Type usedInGenericType(Type type) {
                return LNd998w.JAVA7.usedInGenericType(type);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class XbU7b extends com.google.common.reflect.RFQ3AA8 {
        }

        private static /* synthetic */ LNd998w[] $values() {
            return new LNd998w[]{JAVA6, JAVA7, JAVA8, JAVA9};
        }

        static {
            MY3jR mY3jR = new MY3jR("JAVA6", 0);
            JAVA6 = mY3jR;
            AAnYcst aAnYcst = new AAnYcst("JAVA7", 1);
            JAVA7 = aAnYcst;
            RFQ3AA8 rfq3aa8 = new RFQ3AA8("JAVA8", 2);
            JAVA8 = rfq3aa8;
            C0878LNd998w c0878LNd998w = new C0878LNd998w("JAVA9", 3);
            JAVA9 = c0878LNd998w;
            $VALUES = $values();
            if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
                if (new N1vNRFSd().capture().toString().contains("java.util.Map.java.util.Map")) {
                    CURRENT = rfq3aa8;
                    return;
                } else {
                    CURRENT = c0878LNd998w;
                    return;
                }
            }
            if (new XbU7b().capture() instanceof Class) {
                CURRENT = aAnYcst;
            } else {
                CURRENT = mY3jR;
            }
        }

        private LNd998w(String str, int i10) {
            super(str, i10);
        }

        public static LNd998w valueOf(String str) {
            return (LNd998w) Enum.valueOf(LNd998w.class, str);
        }

        public static LNd998w[] values() {
            return (LNd998w[]) $VALUES.clone();
        }

        public boolean jdkTypeDuplicatesOwnerName() {
            return true;
        }

        public abstract Type newArrayType(Type type);

        public String typeName(Type type) {
            return HicDZW.rtsRj(type);
        }

        public final UhFXwfhx usedInGenericType(Type[] typeArr) {
            UhFXwfhx.MY3jR mY3jRBuilder = UhFXwfhx.builder();
            for (Type type : typeArr) {
                mY3jRBuilder.eszJ2B0a(usedInGenericType(type));
            }
            return mY3jRBuilder.ivfTYNl();
        }

        public abstract Type usedInGenericType(Type type);

        public /* synthetic */ LNd998w(String str, int i10, MY3jR mY3jR) {
            this(str, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends com.google.common.reflect.GU39Hcg {
        public final /* synthetic */ AtomicReference aXYSYCVY;

        public MY3jR(AtomicReference atomicReference) {
            this.aXYSYCVY = atomicReference;
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void aXYSYCVY(Class cls) {
            this.aXYSYCVY.set(cls.getComponentType());
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void eLbhX59K(GenericArrayType genericArrayType) {
            this.aXYSYCVY.set(genericArrayType.getGenericComponentType());
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void ivfTYNl(TypeVariable typeVariable) {
            this.aXYSYCVY.set(HicDZW.mTWLV(typeVariable.getBounds()));
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void osx7Pl0E(WildcardType wildcardType) {
            this.aXYSYCVY.set(HicDZW.mTWLV(wildcardType.getUpperBounds()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public static final boolean eszJ2B0a = !N1vNRFSd.class.getTypeParameters()[0].equals(HicDZW.qLLw0g(N1vNRFSd.class, "X", new Type[0]));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements GenericArrayType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type componentType;

        public RFQ3AA8(Type type) {
            this.componentType = LNd998w.CURRENT.usedInGenericType(type);
        }

        public boolean equals(Object obj) {
            if (obj instanceof GenericArrayType) {
                return VVpVRy.eszJ2B0a(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
            }
            return false;
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.componentType;
        }

        public int hashCode() {
            return this.componentType.hashCode();
        }

        public String toString() {
            return HicDZW.rtsRj(this.componentType) + SFMiYa.SMS_CONSENT_LIST_V2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 {
        public final String aXYSYCVY;
        public final UhFXwfhx eLbhX59K;
        public final GenericDeclaration eszJ2B0a;

        public W7Cnq5(GenericDeclaration genericDeclaration, String str, Type[] typeArr) {
            HicDZW.osx7Pl0E(typeArr, "bound for type variable");
            this.eszJ2B0a = (GenericDeclaration) O5Z56VT6.uYRSwDm(genericDeclaration);
            this.aXYSYCVY = (String) O5Z56VT6.uYRSwDm(str);
            this.eLbhX59K = UhFXwfhx.copyOf(typeArr);
        }

        public String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (!N1vNRFSd.eszJ2B0a) {
                if (obj instanceof TypeVariable) {
                    TypeVariable typeVariable = (TypeVariable) obj;
                    if (this.aXYSYCVY.equals(typeVariable.getName()) && this.eszJ2B0a.equals(typeVariable.getGenericDeclaration())) {
                        return true;
                    }
                }
                return false;
            }
            if (obj != null && Proxy.isProxyClass(obj.getClass()) && (Proxy.getInvocationHandler(obj) instanceof GU39Hcg)) {
                W7Cnq5 w7Cnq5 = ((GU39Hcg) Proxy.getInvocationHandler(obj)).eszJ2B0a;
                if (this.aXYSYCVY.equals(w7Cnq5.aXYSYCVY()) && this.eszJ2B0a.equals(w7Cnq5.eszJ2B0a()) && this.eLbhX59K.equals(w7Cnq5.eLbhX59K)) {
                    return true;
                }
            }
            return false;
        }

        public GenericDeclaration eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode() ^ this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements ParameterizedType, Serializable {
        private static final long serialVersionUID = 0;
        private final UhFXwfhx argumentsList;
        private final Type ownerType;
        private final Class<?> rawType;

        public XbU7b(Type type, Class<?> cls, Type[] typeArr) {
            O5Z56VT6.uYRSwDm(cls);
            O5Z56VT6.zDWsfFRp(typeArr.length == cls.getTypeParameters().length);
            HicDZW.osx7Pl0E(typeArr, "type parameter");
            this.ownerType = type;
            this.rawType = cls;
            this.argumentsList = LNd998w.CURRENT.usedInGenericType(typeArr);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            return getRawType().equals(parameterizedType.getRawType()) && VVpVRy.eszJ2B0a(getOwnerType(), parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return HicDZW.jAM6dcNA(this.argumentsList);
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
            Type type = this.ownerType;
            return ((type == null ? 0 : type.hashCode()) ^ this.argumentsList.hashCode()) ^ this.rawType.hashCode();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            if (this.ownerType != null) {
                LNd998w lNd998w = LNd998w.CURRENT;
                if (lNd998w.jdkTypeDuplicatesOwnerName()) {
                    sb2.append(lNd998w.typeName(this.ownerType));
                    sb2.append('.');
                }
            }
            sb2.append(this.rawType.getName());
            sb2.append(Typography.less);
            com.google.common.base.JQAVH jqavh = HicDZW.eszJ2B0a;
            UhFXwfhx uhFXwfhx = this.argumentsList;
            final LNd998w lNd998w2 = LNd998w.CURRENT;
            Objects.requireNonNull(lNd998w2);
            sb2.append(jqavh.eLbhX59K(JnxaAci.rJCQt16(uhFXwfhx, new com.google.common.base.GU39Hcg() { // from class: com.google.common.reflect.JQAVH
                @Override // com.google.common.base.GU39Hcg
                public final Object apply(Object obj) {
                    return lNd998w2.typeName((Type) obj);
                }
            })));
            sb2.append(Typography.greater);
            return sb2.toString();
        }
    }

    public static Iterable dUI84(Iterable iterable) {
        return JnxaAci.ivfTYNl(iterable, JmXmcSi.osx7Pl0E(JmXmcSi.zDWsfFRp(Object.class)));
    }

    public static Type[] jAM6dcNA(Collection collection) {
        return (Type[]) collection.toArray(new Type[0]);
    }

    public static Type mTWLV(Type[] typeArr) {
        for (Type type : typeArr) {
            Type typeRjljd6i = rjljd6i(type);
            if (typeRjljd6i != null) {
                if (typeRjljd6i instanceof Class) {
                    Class cls = (Class) typeRjljd6i;
                    if (cls.isPrimitive()) {
                        return cls;
                    }
                }
                return yxejkub(typeRjljd6i);
            }
        }
        return null;
    }

    public static Class oZ7qYn(Class cls) {
        return Array.newInstance((Class<?>) cls, 0).getClass();
    }

    public static void osx7Pl0E(Type[] typeArr, String str) {
        for (Type type : typeArr) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                O5Z56VT6.qLLw0g(!cls.isPrimitive(), "Primitive type '%s' used as %s", cls, str);
            }
        }
    }

    public static ParameterizedType q1ORKN(Class cls, Type... typeArr) {
        return new XbU7b(AAnYcst.JVM_BEHAVIOR.getOwnerType(cls), cls, typeArr);
    }

    public static TypeVariable qLLw0g(GenericDeclaration genericDeclaration, String str, Type... typeArr) {
        if (typeArr.length == 0) {
            typeArr = new Type[]{Object.class};
        }
        return uYRSwDm(genericDeclaration, str, typeArr);
    }

    public static WildcardType rJCQt16(Type type) {
        return new C0877HicDZW(new Type[]{type}, new Type[]{Object.class});
    }

    public static Type rjljd6i(Type type) {
        O5Z56VT6.uYRSwDm(type);
        AtomicReference atomicReference = new AtomicReference();
        new MY3jR(atomicReference).eszJ2B0a(type);
        return (Type) atomicReference.get();
    }

    public static String rtsRj(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static ParameterizedType uTIfLNK0(Type type, Class cls, Type... typeArr) {
        if (type == null) {
            return q1ORKN(cls, typeArr);
        }
        O5Z56VT6.uYRSwDm(typeArr);
        O5Z56VT6.zPJpxWz(cls.getEnclosingClass() != null, "Owner type for unenclosed %s", cls);
        return new XbU7b(type, cls, typeArr);
    }

    public static TypeVariable uYRSwDm(GenericDeclaration genericDeclaration, String str, Type[] typeArr) {
        return (TypeVariable) com.google.common.reflect.AAnYcst.eszJ2B0a(TypeVariable.class, new GU39Hcg(new W7Cnq5(genericDeclaration, str, typeArr)));
    }

    public static WildcardType yxejkub(Type type) {
        return new C0877HicDZW(new Type[0], new Type[]{type});
    }

    public static Type zPJpxWz(Type type) {
        if (!(type instanceof WildcardType)) {
            return LNd998w.CURRENT.newArrayType(type);
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        O5Z56VT6.ivfTYNl(lowerBounds.length <= 1, "Wildcard cannot have more than one lower bounds.");
        if (lowerBounds.length == 1) {
            return rJCQt16(zPJpxWz(lowerBounds[0]));
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        O5Z56VT6.ivfTYNl(upperBounds.length == 1, "Wildcard should have only one upper bound.");
        return yxejkub(zPJpxWz(upperBounds[0]));
    }
}
