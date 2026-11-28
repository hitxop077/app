package com.google.common.reflect;

import com.google.common.base.O5Z56VT6;
import com.google.common.base.VVpVRy;
import com.google.common.collect.IWF8xU2q;
import com.google.common.collect.QeEV5ji;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public final RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends GU39Hcg {
        public final Map aXYSYCVY = IWF8xU2q.zPJpxWz();

        public static QeEV5ji dUI84(Type type) {
            O5Z56VT6.uYRSwDm(type);
            AAnYcst aAnYcst = new AAnYcst();
            aAnYcst.eszJ2B0a(type);
            return QeEV5ji.copyOf(aAnYcst.aXYSYCVY);
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void aXYSYCVY(Class cls) {
            eszJ2B0a(cls.getGenericSuperclass());
            eszJ2B0a(cls.getGenericInterfaces());
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void ivfTYNl(TypeVariable typeVariable) {
            eszJ2B0a(typeVariable.getBounds());
        }

        public final void oZ7qYn(LNd998w lNd998w, Type type) {
            if (this.aXYSYCVY.containsKey(lNd998w)) {
                return;
            }
            Type type2 = type;
            while (type2 != null) {
                if (lNd998w.eszJ2B0a(type2)) {
                    while (type != null) {
                        type = (Type) this.aXYSYCVY.remove(LNd998w.eLbhX59K(type));
                    }
                    return;
                }
                type2 = (Type) this.aXYSYCVY.get(LNd998w.eLbhX59K(type2));
            }
            this.aXYSYCVY.put(lNd998w, type);
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void osx7Pl0E(WildcardType wildcardType) {
            eszJ2B0a(wildcardType.getUpperBounds());
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void zDWsfFRp(ParameterizedType parameterizedType) {
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            O5Z56VT6.rtsRj(typeParameters.length == actualTypeArguments.length);
            for (int i10 = 0; i10 < typeParameters.length; i10++) {
                oZ7qYn(new LNd998w(typeParameters[i10]), actualTypeArguments[i10]);
            }
            eszJ2B0a(cls);
            eszJ2B0a(parameterizedType.getOwnerType());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final TypeVariable eszJ2B0a;

        public LNd998w(TypeVariable typeVariable) {
            this.eszJ2B0a = (TypeVariable) O5Z56VT6.uYRSwDm(typeVariable);
        }

        public static LNd998w eLbhX59K(Type type) {
            if (type instanceof TypeVariable) {
                return new LNd998w((TypeVariable) type);
            }
            return null;
        }

        public final boolean aXYSYCVY(TypeVariable typeVariable) {
            return this.eszJ2B0a.getGenericDeclaration().equals(typeVariable.getGenericDeclaration()) && this.eszJ2B0a.getName().equals(typeVariable.getName());
        }

        public boolean equals(Object obj) {
            if (obj instanceof LNd998w) {
                return aXYSYCVY(((LNd998w) obj).eszJ2B0a);
            }
            return false;
        }

        public boolean eszJ2B0a(Type type) {
            if (type instanceof TypeVariable) {
                return aXYSYCVY((TypeVariable) type);
            }
            return false;
        }

        public int hashCode() {
            return VVpVRy.aXYSYCVY(this.eszJ2B0a.getGenericDeclaration(), this.eszJ2B0a.getName());
        }

        public String toString() {
            return this.eszJ2B0a.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends GU39Hcg {
        public final /* synthetic */ Map aXYSYCVY;
        public final /* synthetic */ Type eLbhX59K;

        public MY3jR(Map map, Type type) {
            this.aXYSYCVY = map;
            this.eLbhX59K = type;
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void aXYSYCVY(Class cls) {
            if (this.eLbhX59K instanceof WildcardType) {
                return;
            }
            throw new IllegalArgumentException("No type mapping from " + cls + " to " + this.eLbhX59K);
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void eLbhX59K(GenericArrayType genericArrayType) {
            Type type = this.eLbhX59K;
            if (type instanceof WildcardType) {
                return;
            }
            Type typeRjljd6i = HicDZW.rjljd6i(type);
            O5Z56VT6.zPJpxWz(typeRjljd6i != null, "%s is not an array type.", this.eLbhX59K);
            N1vNRFSd.dUI84(this.aXYSYCVY, genericArrayType.getGenericComponentType(), typeRjljd6i);
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void ivfTYNl(TypeVariable typeVariable) {
            this.aXYSYCVY.put(new LNd998w(typeVariable), this.eLbhX59K);
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void osx7Pl0E(WildcardType wildcardType) {
            Type type = this.eLbhX59K;
            if (type instanceof WildcardType) {
                WildcardType wildcardType2 = (WildcardType) type;
                Type[] upperBounds = wildcardType.getUpperBounds();
                Type[] upperBounds2 = wildcardType2.getUpperBounds();
                Type[] lowerBounds = wildcardType.getLowerBounds();
                Type[] lowerBounds2 = wildcardType2.getLowerBounds();
                O5Z56VT6.qLLw0g(upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length, "Incompatible type: %s vs. %s", wildcardType, this.eLbhX59K);
                for (int i10 = 0; i10 < upperBounds.length; i10++) {
                    N1vNRFSd.dUI84(this.aXYSYCVY, upperBounds[i10], upperBounds2[i10]);
                }
                for (int i11 = 0; i11 < lowerBounds.length; i11++) {
                    N1vNRFSd.dUI84(this.aXYSYCVY, lowerBounds[i11], lowerBounds2[i11]);
                }
            }
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void zDWsfFRp(ParameterizedType parameterizedType) {
            Type type = this.eLbhX59K;
            if (type instanceof WildcardType) {
                return;
            }
            ParameterizedType parameterizedType2 = (ParameterizedType) N1vNRFSd.ivfTYNl(ParameterizedType.class, type);
            if (parameterizedType.getOwnerType() != null && parameterizedType2.getOwnerType() != null) {
                N1vNRFSd.dUI84(this.aXYSYCVY, parameterizedType.getOwnerType(), parameterizedType2.getOwnerType());
            }
            O5Z56VT6.qLLw0g(parameterizedType.getRawType().equals(parameterizedType2.getRawType()), "Inconsistent raw type: %s vs. %s", parameterizedType, this.eLbhX59K);
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
            O5Z56VT6.qLLw0g(actualTypeArguments.length == actualTypeArguments2.length, "%s not compatible with %s", parameterizedType, parameterizedType2);
            for (int i10 = 0; i10 < actualTypeArguments.length; i10++) {
                N1vNRFSd.dUI84(this.aXYSYCVY, actualTypeArguments[i10], actualTypeArguments2[i10]);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0880N1vNRFSd {
        public static final C0880N1vNRFSd aXYSYCVY = new C0880N1vNRFSd();
        public final AtomicInteger eszJ2B0a;

        /* JADX INFO: renamed from: com.google.common.reflect.N1vNRFSd$N1vNRFSd$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends C0880N1vNRFSd {
            public final /* synthetic */ TypeVariable eLbhX59K;
            public final /* synthetic */ C0880N1vNRFSd zDWsfFRp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(C0880N1vNRFSd c0880N1vNRFSd, AtomicInteger atomicInteger, TypeVariable typeVariable) {
                super(atomicInteger, null);
                this.eLbhX59K = typeVariable;
                this.zDWsfFRp = c0880N1vNRFSd;
            }

            @Override // com.google.common.reflect.N1vNRFSd.C0880N1vNRFSd
            public TypeVariable aXYSYCVY(Type[] typeArr) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(typeArr));
                linkedHashSet.addAll(Arrays.asList(this.eLbhX59K.getBounds()));
                if (linkedHashSet.size() > 1) {
                    linkedHashSet.remove(Object.class);
                }
                return super.aXYSYCVY((Type[]) linkedHashSet.toArray(new Type[0]));
            }
        }

        public /* synthetic */ C0880N1vNRFSd(AtomicInteger atomicInteger, MY3jR mY3jR) {
            this(atomicInteger);
        }

        public TypeVariable aXYSYCVY(Type[] typeArr) {
            return HicDZW.qLLw0g(C0880N1vNRFSd.class, "capture#" + this.eszJ2B0a.incrementAndGet() + "-of ? extends " + com.google.common.base.JQAVH.osx7Pl0E(Typography.amp).ivfTYNl(typeArr), typeArr);
        }

        public final Type eLbhX59K(Type type) {
            if (type == null) {
                return null;
            }
            return eszJ2B0a(type);
        }

        public final Type eszJ2B0a(Type type) {
            O5Z56VT6.uYRSwDm(type);
            if ((type instanceof Class) || (type instanceof TypeVariable)) {
                return type;
            }
            if (type instanceof GenericArrayType) {
                return HicDZW.zPJpxWz(ivfTYNl().eszJ2B0a(((GenericArrayType) type).getGenericComponentType()));
            }
            if (!(type instanceof ParameterizedType)) {
                if (!(type instanceof WildcardType)) {
                    throw new AssertionError("must have been one of the known types");
                }
                WildcardType wildcardType = (WildcardType) type;
                return wildcardType.getLowerBounds().length == 0 ? aXYSYCVY(wildcardType.getUpperBounds()) : type;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            for (int i10 = 0; i10 < actualTypeArguments.length; i10++) {
                actualTypeArguments[i10] = zDWsfFRp(typeParameters[i10]).eszJ2B0a(actualTypeArguments[i10]);
            }
            return HicDZW.uTIfLNK0(ivfTYNl().eLbhX59K(parameterizedType.getOwnerType()), cls, actualTypeArguments);
        }

        public final C0880N1vNRFSd ivfTYNl() {
            return new C0880N1vNRFSd(this.eszJ2B0a);
        }

        public final C0880N1vNRFSd zDWsfFRp(TypeVariable typeVariable) {
            return new MY3jR(this, this.eszJ2B0a, typeVariable);
        }

        public C0880N1vNRFSd() {
            this(new AtomicInteger());
        }

        public C0880N1vNRFSd(AtomicInteger atomicInteger) {
            this.eszJ2B0a = atomicInteger;
        }
    }

    public /* synthetic */ N1vNRFSd(RFQ3AA8 rfq3aa8, MY3jR mY3jR) {
        this(rfq3aa8);
    }

    public static void dUI84(Map map, Type type, Type type2) {
        if (type.equals(type2)) {
            return;
        }
        new MY3jR(map, type2).eszJ2B0a(type);
    }

    public static Object ivfTYNl(Class cls, Object obj) {
        try {
            return cls.cast(obj);
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException(obj + " is not a " + cls.getSimpleName());
        }
    }

    public static N1vNRFSd osx7Pl0E(Type type) {
        return new N1vNRFSd().yxejkub(AAnYcst.dUI84(C0880N1vNRFSd.aXYSYCVY.eszJ2B0a(type)));
    }

    public static N1vNRFSd zDWsfFRp(Type type) {
        return new N1vNRFSd().yxejkub(AAnYcst.dUI84(type));
    }

    public final Type oZ7qYn(GenericArrayType genericArrayType) {
        return HicDZW.zPJpxWz(zPJpxWz(genericArrayType.getGenericComponentType()));
    }

    public Type[] q1ORKN(Type[] typeArr) {
        for (int i10 = 0; i10 < typeArr.length; i10++) {
            typeArr[i10] = zPJpxWz(typeArr[i10]);
        }
        return typeArr;
    }

    public final Type[] qLLw0g(Type[] typeArr) {
        Type[] typeArr2 = new Type[typeArr.length];
        for (int i10 = 0; i10 < typeArr.length; i10++) {
            typeArr2[i10] = zPJpxWz(typeArr[i10]);
        }
        return typeArr2;
    }

    public final ParameterizedType rjljd6i(ParameterizedType parameterizedType) {
        Type ownerType = parameterizedType.getOwnerType();
        return HicDZW.uTIfLNK0(ownerType == null ? null : zPJpxWz(ownerType), (Class) zPJpxWz(parameterizedType.getRawType()), qLLw0g(parameterizedType.getActualTypeArguments()));
    }

    public final WildcardType uTIfLNK0(WildcardType wildcardType) {
        return new HicDZW.C0877HicDZW(qLLw0g(wildcardType.getLowerBounds()), qLLw0g(wildcardType.getUpperBounds()));
    }

    public N1vNRFSd uYRSwDm(Type type, Type type2) {
        HashMap mapZPJpxWz = IWF8xU2q.zPJpxWz();
        dUI84(mapZPJpxWz, (Type) O5Z56VT6.uYRSwDm(type), (Type) O5Z56VT6.uYRSwDm(type2));
        return yxejkub(mapZPJpxWz);
    }

    public N1vNRFSd yxejkub(Map map) {
        return new N1vNRFSd(this.eszJ2B0a.eLbhX59K(map));
    }

    public Type zPJpxWz(Type type) {
        O5Z56VT6.uYRSwDm(type);
        if (type instanceof TypeVariable) {
            return this.eszJ2B0a.eszJ2B0a((TypeVariable) type);
        }
        if (type instanceof ParameterizedType) {
            return rjljd6i((ParameterizedType) type);
        }
        if (type instanceof GenericArrayType) {
            return oZ7qYn((GenericArrayType) type);
        }
        return type instanceof WildcardType ? uTIfLNK0((WildcardType) type) : type;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public final QeEV5ji eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends RFQ3AA8 {
            public final /* synthetic */ TypeVariable aXYSYCVY;
            public final /* synthetic */ RFQ3AA8 eLbhX59K;
            public final /* synthetic */ RFQ3AA8 zDWsfFRp;

            public MY3jR(RFQ3AA8 rfq3aa8, TypeVariable typeVariable, RFQ3AA8 rfq3aa9) {
                this.aXYSYCVY = typeVariable;
                this.eLbhX59K = rfq3aa9;
                this.zDWsfFRp = rfq3aa8;
            }

            @Override // com.google.common.reflect.N1vNRFSd.RFQ3AA8
            public Type aXYSYCVY(TypeVariable typeVariable, RFQ3AA8 rfq3aa8) {
                return typeVariable.getGenericDeclaration().equals(this.aXYSYCVY.getGenericDeclaration()) ? typeVariable : this.eLbhX59K.aXYSYCVY(typeVariable, rfq3aa8);
            }
        }

        public RFQ3AA8() {
            this.eszJ2B0a = QeEV5ji.of();
        }

        public Type aXYSYCVY(TypeVariable typeVariable, RFQ3AA8 rfq3aa8) {
            Type type = (Type) this.eszJ2B0a.get(new LNd998w(typeVariable));
            MY3jR mY3jR = null;
            if (type != null) {
                return new N1vNRFSd(rfq3aa8, mY3jR).zPJpxWz(type);
            }
            Type[] bounds = typeVariable.getBounds();
            if (bounds.length != 0) {
                Type[] typeArrQLLw0g = new N1vNRFSd(rfq3aa8, mY3jR).qLLw0g(bounds);
                if (!HicDZW.N1vNRFSd.eszJ2B0a || !Arrays.equals(bounds, typeArrQLLw0g)) {
                    return HicDZW.qLLw0g(typeVariable.getGenericDeclaration(), typeVariable.getName(), typeArrQLLw0g);
                }
            }
            return typeVariable;
        }

        public final RFQ3AA8 eLbhX59K(Map map) {
            QeEV5ji.AAnYcst aAnYcstBuilder = QeEV5ji.builder();
            aAnYcstBuilder.qLLw0g(this.eszJ2B0a);
            for (Map.Entry entry : map.entrySet()) {
                LNd998w lNd998w = (LNd998w) entry.getKey();
                Type type = (Type) entry.getValue();
                O5Z56VT6.zPJpxWz(!lNd998w.eszJ2B0a(type), "Type variable %s bound to itself", lNd998w);
                aAnYcstBuilder.oZ7qYn(lNd998w, type);
            }
            return new RFQ3AA8(aAnYcstBuilder.zDWsfFRp());
        }

        public final Type eszJ2B0a(TypeVariable typeVariable) {
            return aXYSYCVY(typeVariable, new MY3jR(this, typeVariable, this));
        }

        public RFQ3AA8(QeEV5ji qeEV5ji) {
            this.eszJ2B0a = qeEV5ji;
        }
    }

    public N1vNRFSd() {
        this.eszJ2B0a = new RFQ3AA8();
    }

    public N1vNRFSd(RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = rfq3aa8;
    }
}
