package com.google.common.reflect;

import com.google.common.base.AXWzg4r;
import com.google.common.base.O5Z56VT6;
import com.google.common.collect.Acgsei;
import com.google.common.collect.EfnyevO;
import com.google.common.collect.F2eIDhA8;
import com.google.common.collect.GAJbYy;
import com.google.common.collect.IWF8xU2q;
import com.google.common.collect.TYys0Y;
import com.google.common.collect.UhFXwfhx;
import com.google.common.reflect.XbU7b.Lx1jI;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XbU7b extends com.google.common.reflect.RFQ3AA8 implements Serializable {
    private static final long serialVersionUID = 3637540370352322684L;
    private transient com.google.common.reflect.N1vNRFSd covariantTypeResolver;
    private transient com.google.common.reflect.N1vNRFSd invariantTypeResolver;
    private final Type runtimeType;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class AAnYcst extends com.google.common.reflect.MY3jR.C0879MY3jR {
        public AAnYcst(Constructor constructor) {
            super(constructor);
        }

        @Override // com.google.common.reflect.MY3jR.C0879MY3jR
        public Type[] eLbhX59K() {
            return XbU7b.this.getInvariantTypeResolver().q1ORKN(super.eLbhX59K());
        }

        @Override // com.google.common.reflect.MY3jR
        public XbU7b eszJ2B0a() {
            return XbU7b.this;
        }

        @Override // com.google.common.reflect.MY3jR
        public String toString() {
            return eszJ2B0a() + "(" + com.google.common.base.JQAVH.dUI84(", ").ivfTYNl(eLbhX59K()) + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class GU39Hcg extends XbU7b {
        private static final long serialVersionUID = 0;

        public GU39Hcg(Type type) {
            super(type, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static abstract class HicDZW {
        public static final HicDZW eszJ2B0a = new MY3jR();
        public static final HicDZW aXYSYCVY = new AAnYcst();

        /* JADX INFO: compiled from: Obfuscated */
        public class LNd998w extends TYys0Y {
            public final /* synthetic */ Comparator njNibPNp;
            public final /* synthetic */ Map vo5p9AUA;

            public LNd998w(Comparator comparator, Map map) {
                this.njNibPNp = comparator;
                this.vo5p9AUA = map;
            }

            @Override // com.google.common.collect.TYys0Y, java.util.Comparator
            public int compare(Object obj, Object obj2) {
                Comparator comparator = this.njNibPNp;
                Object obj3 = this.vo5p9AUA.get(obj);
                Objects.requireNonNull(obj3);
                Object obj4 = this.vo5p9AUA.get(obj2);
                Objects.requireNonNull(obj4);
                return comparator.compare(obj3, obj4);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends HicDZW {
            public MY3jR() {
                super(null);
            }

            @Override // com.google.common.reflect.XbU7b.HicDZW
            /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
            public XbU7b dUI84(XbU7b xbU7b) {
                return xbU7b.getGenericSuperclass();
            }

            @Override // com.google.common.reflect.XbU7b.HicDZW
            /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
            public Iterable ivfTYNl(XbU7b xbU7b) {
                return xbU7b.getGenericInterfaces();
            }

            @Override // com.google.common.reflect.XbU7b.HicDZW
            /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
            public Class osx7Pl0E(XbU7b xbU7b) {
                return xbU7b.getRawType();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class N1vNRFSd extends HicDZW {
            public final HicDZW eLbhX59K;

            public N1vNRFSd(HicDZW hicDZW) {
                super(null);
                this.eLbhX59K = hicDZW;
            }

            @Override // com.google.common.reflect.XbU7b.HicDZW
            public Object dUI84(Object obj) {
                return this.eLbhX59K.dUI84(obj);
            }

            @Override // com.google.common.reflect.XbU7b.HicDZW
            public Class osx7Pl0E(Object obj) {
                return this.eLbhX59K.osx7Pl0E(obj);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 extends N1vNRFSd {
            public RFQ3AA8(HicDZW hicDZW) {
                super(hicDZW);
            }

            @Override // com.google.common.reflect.XbU7b.HicDZW
            public UhFXwfhx eLbhX59K(Iterable iterable) {
                UhFXwfhx.MY3jR mY3jRBuilder = UhFXwfhx.builder();
                for (Object obj : iterable) {
                    if (!osx7Pl0E(obj).isInterface()) {
                        mY3jRBuilder.eszJ2B0a(obj);
                    }
                }
                return super.eLbhX59K(mY3jRBuilder.ivfTYNl());
            }

            @Override // com.google.common.reflect.XbU7b.HicDZW
            public Iterable ivfTYNl(Object obj) {
                return GAJbYy.of();
            }
        }

        public HicDZW() {
        }

        public static UhFXwfhx oZ7qYn(Map map, Comparator comparator) {
            return new LNd998w(comparator, map).immutableSortedCopy(map.keySet());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final int aXYSYCVY(Object obj, Map map) {
            Integer num = (Integer) map.get(obj);
            if (num != null) {
                return num.intValue();
            }
            boolean zIsInterface = osx7Pl0E(obj).isInterface();
            Iterator it2 = ivfTYNl(obj).iterator();
            int iMax = zIsInterface;
            while (it2.hasNext()) {
                iMax = Math.max(iMax, aXYSYCVY(it2.next(), map));
            }
            Object objDUI84 = dUI84(obj);
            int iMax2 = iMax;
            if (objDUI84 != null) {
                iMax2 = Math.max(iMax, aXYSYCVY(objDUI84, map));
            }
            int i10 = iMax2 + 1;
            map.put(obj, Integer.valueOf(i10));
            return i10;
        }

        public abstract Object dUI84(Object obj);

        public UhFXwfhx eLbhX59K(Iterable iterable) {
            HashMap mapZPJpxWz = IWF8xU2q.zPJpxWz();
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                aXYSYCVY(it2.next(), mapZPJpxWz);
            }
            return oZ7qYn(mapZPJpxWz, TYys0Y.natural().reverse());
        }

        public final HicDZW eszJ2B0a() {
            return new RFQ3AA8(this);
        }

        public abstract Iterable ivfTYNl(Object obj);

        public abstract Class osx7Pl0E(Object obj);

        public final UhFXwfhx zDWsfFRp(Object obj) {
            return eLbhX59K(UhFXwfhx.of(obj));
        }

        public /* synthetic */ HicDZW(MY3jR mY3jR) {
            this();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst extends HicDZW {
            public AAnYcst() {
                super(null);
            }

            @Override // com.google.common.reflect.XbU7b.HicDZW
            /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
            public Class dUI84(Class cls) {
                return cls.getSuperclass();
            }

            @Override // com.google.common.reflect.XbU7b.HicDZW
            /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
            public Iterable ivfTYNl(Class cls) {
                return Arrays.asList(cls.getInterfaces());
            }

            @Override // com.google.common.reflect.XbU7b.HicDZW
            /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
            public Class osx7Pl0E(Class cls) {
                return cls;
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static abstract class JQAVH implements AXWzg4r {
        public static final JQAVH IGNORE_TYPE_VARIABLE_OR_WILDCARD = new MY3jR("IGNORE_TYPE_VARIABLE_OR_WILDCARD", 0);
        public static final JQAVH INTERFACE_ONLY = new AAnYcst("INTERFACE_ONLY", 1);
        private static final /* synthetic */ JQAVH[] $VALUES = $values();

        /* JADX INFO: compiled from: Obfuscated */
        public final enum AAnYcst extends JQAVH {
            public AAnYcst(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.XbU7b.JQAVH, com.google.common.base.AXWzg4r
            public boolean apply(XbU7b xbU7b) {
                return xbU7b.getRawType().isInterface();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final enum MY3jR extends JQAVH {
            public MY3jR(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.reflect.XbU7b.JQAVH, com.google.common.base.AXWzg4r
            public boolean apply(XbU7b xbU7b) {
                return ((xbU7b.runtimeType instanceof TypeVariable) || (xbU7b.runtimeType instanceof WildcardType)) ? false : true;
            }
        }

        private static /* synthetic */ JQAVH[] $values() {
            return new JQAVH[]{IGNORE_TYPE_VARIABLE_OR_WILDCARD, INTERFACE_ONLY};
        }

        private JQAVH(String str, int i10) {
            super(str, i10);
        }

        public static JQAVH valueOf(String str) {
            return (JQAVH) Enum.valueOf(JQAVH.class, str);
        }

        public static JQAVH[] values() {
            return (JQAVH[]) $VALUES.clone();
        }

        @Override // com.google.common.base.AXWzg4r
        public abstract /* synthetic */ boolean apply(Object obj);

        public /* synthetic */ JQAVH(String str, int i10, MY3jR mY3jR) {
            this(str, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class LNd998w extends com.google.common.reflect.GU39Hcg {
        public final /* synthetic */ GAJbYy.MY3jR aXYSYCVY;
        public final /* synthetic */ XbU7b eLbhX59K;

        public LNd998w(XbU7b xbU7b, GAJbYy.MY3jR mY3jR) {
            this.aXYSYCVY = mY3jR;
            this.eLbhX59K = xbU7b;
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void aXYSYCVY(Class cls) {
            this.aXYSYCVY.eszJ2B0a(cls);
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void eLbhX59K(GenericArrayType genericArrayType) {
            this.aXYSYCVY.eszJ2B0a(com.google.common.reflect.HicDZW.oZ7qYn(XbU7b.of(genericArrayType.getGenericComponentType()).getRawType()));
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void ivfTYNl(TypeVariable typeVariable) {
            eszJ2B0a(typeVariable.getBounds());
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void osx7Pl0E(WildcardType wildcardType) {
            eszJ2B0a(wildcardType.getUpperBounds());
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void zDWsfFRp(ParameterizedType parameterizedType) {
            this.aXYSYCVY.eszJ2B0a((Class) parameterizedType.getRawType());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class MY3jR extends com.google.common.reflect.MY3jR.AAnYcst {
        public MY3jR(Method method) {
            super(method);
        }

        @Override // com.google.common.reflect.MY3jR
        public XbU7b eszJ2B0a() {
            return XbU7b.this;
        }

        @Override // com.google.common.reflect.MY3jR
        public String toString() {
            return eszJ2B0a() + "." + super.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class N1vNRFSd {
        public final boolean aXYSYCVY;
        public final Type[] eszJ2B0a;

        public N1vNRFSd(Type[] typeArr, boolean z10) {
            this.eszJ2B0a = typeArr;
            this.aXYSYCVY = z10;
        }

        public boolean aXYSYCVY(Type type) {
            XbU7b xbU7bOf = XbU7b.of(type);
            for (Type type2 : this.eszJ2B0a) {
                boolean zIsSubtypeOf = xbU7bOf.isSubtypeOf(type2);
                boolean z10 = this.aXYSYCVY;
                if (zIsSubtypeOf == z10) {
                    return z10;
                }
            }
            return !this.aXYSYCVY;
        }

        public boolean eszJ2B0a(Type type) {
            for (Type type2 : this.eszJ2B0a) {
                boolean zIsSubtypeOf = XbU7b.of(type2).isSubtypeOf(type);
                boolean z10 = this.aXYSYCVY;
                if (zIsSubtypeOf == z10) {
                    return z10;
                }
            }
            return !this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class RFQ3AA8 extends com.google.common.reflect.GU39Hcg {
        public RFQ3AA8() {
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void eLbhX59K(GenericArrayType genericArrayType) {
            eszJ2B0a(genericArrayType.getGenericComponentType());
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void ivfTYNl(TypeVariable typeVariable) {
            throw new IllegalArgumentException(XbU7b.this.runtimeType + "contains a type variable and is not safe for the operation");
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void osx7Pl0E(WildcardType wildcardType) {
            eszJ2B0a(wildcardType.getLowerBounds());
            eszJ2B0a(wildcardType.getUpperBounds());
        }

        @Override // com.google.common.reflect.GU39Hcg
        public void zDWsfFRp(ParameterizedType parameterizedType) {
            eszJ2B0a(parameterizedType.getActualTypeArguments());
            eszJ2B0a(parameterizedType.getOwnerType());
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.XbU7b$XbU7b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public final class C0881XbU7b extends Lx1jI {
        private static final long serialVersionUID = 0;
        private transient GAJbYy classes;

        private C0881XbU7b() {
            super();
        }

        private Object readResolve() {
            return XbU7b.this.getTypes().classes();
        }

        @Override // com.google.common.reflect.XbU7b.Lx1jI
        public Lx1jI interfaces() {
            throw new UnsupportedOperationException("classes().interfaces() not supported.");
        }

        @Override // com.google.common.reflect.XbU7b.Lx1jI
        public Set<Class<Object>> rawTypes() {
            return GAJbYy.copyOf((Collection) HicDZW.aXYSYCVY.eszJ2B0a().eLbhX59K(XbU7b.this.getRawTypes()));
        }

        public /* synthetic */ C0881XbU7b(XbU7b xbU7b, MY3jR mY3jR) {
            this();
        }

        @Override // com.google.common.reflect.XbU7b.Lx1jI, com.google.common.collect.FOuNY, com.google.common.collect.XaeRKn
        public Set<XbU7b> delegate() {
            GAJbYy gAJbYy = this.classes;
            if (gAJbYy != null) {
                return gAJbYy;
            }
            GAJbYy gAJbYyQLLw0g = EfnyevO.ivfTYNl(HicDZW.eszJ2B0a.eszJ2B0a().zDWsfFRp(XbU7b.this)).zDWsfFRp(JQAVH.IGNORE_TYPE_VARIABLE_OR_WILDCARD).qLLw0g();
            this.classes = gAJbYyQLLw0g;
            return gAJbYyQLLw0g;
        }

        @Override // com.google.common.reflect.XbU7b.Lx1jI
        public Lx1jI classes() {
            return this;
        }
    }

    public /* synthetic */ XbU7b(Type type, MY3jR mY3jR) {
        this(type);
    }

    private static N1vNRFSd any(Type[] typeArr) {
        return new N1vNRFSd(typeArr, true);
    }

    private XbU7b boundAsSuperclass(Type type) {
        XbU7b xbU7bOf = of(type);
        if (xbU7bOf.getRawType().isInterface()) {
            return null;
        }
        return xbU7bOf;
    }

    private UhFXwfhx boundsAsInterfaces(Type[] typeArr) {
        UhFXwfhx.MY3jR mY3jRBuilder = UhFXwfhx.builder();
        for (Type type : typeArr) {
            XbU7b xbU7bOf = of(type);
            if (xbU7bOf.getRawType().isInterface()) {
                mY3jRBuilder.eszJ2B0a(xbU7bOf);
            }
        }
        return mY3jRBuilder.ivfTYNl();
    }

    private static Type canonicalizeTypeArg(TypeVariable<?> typeVariable, Type type) {
        return type instanceof WildcardType ? canonicalizeWildcardType(typeVariable, (WildcardType) type) : canonicalizeWildcardsInType(type);
    }

    private static WildcardType canonicalizeWildcardType(TypeVariable<?> typeVariable, WildcardType wildcardType) {
        Type[] bounds = typeVariable.getBounds();
        ArrayList arrayList = new ArrayList();
        for (Type type : wildcardType.getUpperBounds()) {
            if (!any(bounds).eszJ2B0a(type)) {
                arrayList.add(canonicalizeWildcardsInType(type));
            }
        }
        return new com.google.common.reflect.HicDZW.C0877HicDZW(wildcardType.getLowerBounds(), (Type[]) arrayList.toArray(new Type[0]));
    }

    private static ParameterizedType canonicalizeWildcardsInParameterizedType(ParameterizedType parameterizedType) {
        Class cls = (Class) parameterizedType.getRawType();
        TypeVariable[] typeParameters = cls.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i10 = 0; i10 < actualTypeArguments.length; i10++) {
            actualTypeArguments[i10] = canonicalizeTypeArg(typeParameters[i10], actualTypeArguments[i10]);
        }
        return com.google.common.reflect.HicDZW.uTIfLNK0(parameterizedType.getOwnerType(), cls, actualTypeArguments);
    }

    private static Type canonicalizeWildcardsInType(Type type) {
        if (type instanceof ParameterizedType) {
            return canonicalizeWildcardsInParameterizedType((ParameterizedType) type);
        }
        return type instanceof GenericArrayType ? com.google.common.reflect.HicDZW.zPJpxWz(canonicalizeWildcardsInType(((GenericArrayType) type).getGenericComponentType())) : type;
    }

    private static N1vNRFSd every(Type[] typeArr) {
        return new N1vNRFSd(typeArr, false);
    }

    private XbU7b getArraySubtype(Class<?> cls) {
        Class<?> componentType = cls.getComponentType();
        if (componentType != null) {
            XbU7b componentType2 = getComponentType();
            Objects.requireNonNull(componentType2);
            return of(newArrayClassOrGenericArrayType(componentType2.getSubtype(componentType).runtimeType));
        }
        throw new IllegalArgumentException(cls + " does not appear to be a subtype of " + this);
    }

    private XbU7b getArraySupertype(Class<Object> cls) {
        XbU7b componentType = getComponentType();
        if (componentType != null) {
            Class<?> componentType2 = cls.getComponentType();
            Objects.requireNonNull(componentType2);
            return of(newArrayClassOrGenericArrayType(componentType.getSupertype(componentType2).runtimeType));
        }
        throw new IllegalArgumentException(cls + " isn't a super type of " + this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.common.reflect.N1vNRFSd getCovariantTypeResolver() {
        com.google.common.reflect.N1vNRFSd n1vNRFSd = this.covariantTypeResolver;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        com.google.common.reflect.N1vNRFSd n1vNRFSdZDWsfFRp = com.google.common.reflect.N1vNRFSd.zDWsfFRp(this.runtimeType);
        this.covariantTypeResolver = n1vNRFSdZDWsfFRp;
        return n1vNRFSdZDWsfFRp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.common.reflect.N1vNRFSd getInvariantTypeResolver() {
        com.google.common.reflect.N1vNRFSd n1vNRFSd = this.invariantTypeResolver;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        com.google.common.reflect.N1vNRFSd n1vNRFSdOsx7Pl0E = com.google.common.reflect.N1vNRFSd.osx7Pl0E(this.runtimeType);
        this.invariantTypeResolver = n1vNRFSdOsx7Pl0E;
        return n1vNRFSdOsx7Pl0E;
    }

    private Type getOwnerTypeIfPresent() {
        Type type = this.runtimeType;
        if (type instanceof ParameterizedType) {
            return ((ParameterizedType) type).getOwnerType();
        }
        if (type instanceof Class) {
            return ((Class) type).getEnclosingClass();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public GAJbYy getRawTypes() {
        GAJbYy.MY3jR mY3jRBuilder = GAJbYy.builder();
        new LNd998w(this, mY3jRBuilder).eszJ2B0a(this.runtimeType);
        return mY3jRBuilder.ivfTYNl();
    }

    private XbU7b getSubtypeFromLowerBounds(Class<?> cls, Type[] typeArr) {
        if (typeArr.length > 0) {
            return of(typeArr[0]).getSubtype(cls);
        }
        throw new IllegalArgumentException(cls + " isn't a subclass of " + this);
    }

    private XbU7b getSupertypeFromUpperBounds(Class<Object> cls, Type[] typeArr) {
        for (Type type : typeArr) {
            XbU7b xbU7bOf = of(type);
            if (xbU7bOf.isSubtypeOf(cls)) {
                return xbU7bOf.getSupertype(cls);
            }
        }
        throw new IllegalArgumentException(cls + " isn't a super type of " + this);
    }

    private boolean is(Type type, TypeVariable<?> typeVariable) {
        if (this.runtimeType.equals(type)) {
            return true;
        }
        if (!(type instanceof WildcardType)) {
            return canonicalizeWildcardsInType(this.runtimeType).equals(canonicalizeWildcardsInType(type));
        }
        WildcardType wildcardTypeCanonicalizeWildcardType = canonicalizeWildcardType(typeVariable, (WildcardType) type);
        return every(wildcardTypeCanonicalizeWildcardType.getUpperBounds()).aXYSYCVY(this.runtimeType) && every(wildcardTypeCanonicalizeWildcardType.getLowerBounds()).eszJ2B0a(this.runtimeType);
    }

    private boolean isOwnedBySubtypeOf(Type type) {
        Iterator<Object> it2 = getTypes().iterator();
        while (it2.hasNext()) {
            Type ownerTypeIfPresent = ((XbU7b) it2.next()).getOwnerTypeIfPresent();
            if (ownerTypeIfPresent != null && of(ownerTypeIfPresent).isSubtypeOf(type)) {
                return true;
            }
        }
        return false;
    }

    private boolean isSubtypeOfArrayType(GenericArrayType genericArrayType) {
        Type type = this.runtimeType;
        if (!(type instanceof Class)) {
            if (type instanceof GenericArrayType) {
                return of(((GenericArrayType) type).getGenericComponentType()).isSubtypeOf(genericArrayType.getGenericComponentType());
            }
            return false;
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            return of((Class) cls.getComponentType()).isSubtypeOf(genericArrayType.getGenericComponentType());
        }
        return false;
    }

    private boolean isSubtypeOfParameterizedType(ParameterizedType parameterizedType) {
        Class<Object> rawType = of(parameterizedType).getRawType();
        if (!someRawTypeIsSubclassOf(rawType)) {
            return false;
        }
        TypeVariable<Class<Object>>[] typeParameters = rawType.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i10 = 0; i10 < typeParameters.length; i10++) {
            if (!of(getCovariantTypeResolver().zPJpxWz(typeParameters[i10])).is(actualTypeArguments[i10], typeParameters[i10])) {
                return false;
            }
        }
        return Modifier.isStatic(((Class) parameterizedType.getRawType()).getModifiers()) || parameterizedType.getOwnerType() == null || isOwnedBySubtypeOf(parameterizedType.getOwnerType());
    }

    private boolean isSupertypeOfArray(GenericArrayType genericArrayType) {
        Type type = this.runtimeType;
        if (type instanceof Class) {
            Class cls = (Class) type;
            return !cls.isArray() ? cls.isAssignableFrom(Object[].class) : of(genericArrayType.getGenericComponentType()).isSubtypeOf(cls.getComponentType());
        }
        if (type instanceof GenericArrayType) {
            return of(genericArrayType.getGenericComponentType()).isSubtypeOf(((GenericArrayType) this.runtimeType).getGenericComponentType());
        }
        return false;
    }

    private boolean isWrapper() {
        return com.google.common.primitives.W7Cnq5.aXYSYCVY().contains(this.runtimeType);
    }

    private static Type newArrayClassOrGenericArrayType(Type type) {
        return com.google.common.reflect.HicDZW.LNd998w.JAVA7.newArrayType(type);
    }

    public static <T> XbU7b of(Class<T> cls) {
        return new GU39Hcg(cls);
    }

    private XbU7b resolveSupertype(Type type) {
        XbU7b xbU7bOf = of(getCovariantTypeResolver().zPJpxWz(type));
        xbU7bOf.covariantTypeResolver = this.covariantTypeResolver;
        xbU7bOf.invariantTypeResolver = this.invariantTypeResolver;
        return xbU7bOf;
    }

    private Type resolveTypeArgsForSubclass(Class<?> cls) {
        if ((this.runtimeType instanceof Class) && (cls.getTypeParameters().length == 0 || getRawType().getTypeParameters().length != 0)) {
            return cls;
        }
        XbU7b genericType = toGenericType(cls);
        return new com.google.common.reflect.N1vNRFSd().uYRSwDm(genericType.getSupertype(getRawType()).runtimeType, this.runtimeType).zPJpxWz(genericType.runtimeType);
    }

    private boolean someRawTypeIsSubclassOf(Class<?> cls) {
        Acgsei it2 = getRawTypes().iterator();
        while (it2.hasNext()) {
            if (cls.isAssignableFrom((Class) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static <T> XbU7b toGenericType(Class<T> cls) {
        if (cls.isArray()) {
            return of(com.google.common.reflect.HicDZW.zPJpxWz(toGenericType(cls.getComponentType()).runtimeType));
        }
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        Type type = (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) ? null : toGenericType(cls.getEnclosingClass()).runtimeType;
        return (typeParameters.length > 0 || !(type == null || type == cls.getEnclosingClass())) ? of(com.google.common.reflect.HicDZW.uTIfLNK0(type, cls, typeParameters)) : of((Class) cls);
    }

    public final com.google.common.reflect.MY3jR constructor(Constructor<?> constructor) {
        O5Z56VT6.qLLw0g(constructor.getDeclaringClass() == getRawType(), "%s not declared by %s", constructor, getRawType());
        return new AAnYcst(constructor);
    }

    public boolean equals(Object obj) {
        if (obj instanceof XbU7b) {
            return this.runtimeType.equals(((XbU7b) obj).runtimeType);
        }
        return false;
    }

    public final XbU7b getComponentType() {
        Type typeRjljd6i = com.google.common.reflect.HicDZW.rjljd6i(this.runtimeType);
        if (typeRjljd6i == null) {
            return null;
        }
        return of(typeRjljd6i);
    }

    public final UhFXwfhx getGenericInterfaces() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return boundsAsInterfaces(((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return boundsAsInterfaces(((WildcardType) type).getUpperBounds());
        }
        UhFXwfhx.MY3jR mY3jRBuilder = UhFXwfhx.builder();
        for (Type type2 : getRawType().getGenericInterfaces()) {
            mY3jRBuilder.eszJ2B0a(resolveSupertype(type2));
        }
        return mY3jRBuilder.ivfTYNl();
    }

    public final XbU7b getGenericSuperclass() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return boundAsSuperclass(((TypeVariable) type).getBounds()[0]);
        }
        if (type instanceof WildcardType) {
            return boundAsSuperclass(((WildcardType) type).getUpperBounds()[0]);
        }
        Type genericSuperclass = getRawType().getGenericSuperclass();
        if (genericSuperclass == null) {
            return null;
        }
        return resolveSupertype(genericSuperclass);
    }

    public final Class<Object> getRawType() {
        return (Class) getRawTypes().iterator().next();
    }

    public final XbU7b getSubtype(Class<?> cls) {
        O5Z56VT6.zPJpxWz(!(this.runtimeType instanceof TypeVariable), "Cannot get subtype of type variable <%s>", this);
        Type type = this.runtimeType;
        if (type instanceof WildcardType) {
            return getSubtypeFromLowerBounds(cls, ((WildcardType) type).getLowerBounds());
        }
        if (isArray()) {
            return getArraySubtype(cls);
        }
        O5Z56VT6.qLLw0g(getRawType().isAssignableFrom(cls), "%s isn't a subclass of %s", cls, this);
        XbU7b xbU7bOf = of(resolveTypeArgsForSubclass(cls));
        O5Z56VT6.qLLw0g(xbU7bOf.isSubtypeOf(this), "%s does not appear to be a subtype of %s", xbU7bOf, this);
        return xbU7bOf;
    }

    public final XbU7b getSupertype(Class<Object> cls) {
        O5Z56VT6.qLLw0g(someRawTypeIsSubclassOf(cls), "%s is not a super class of %s", cls, this);
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return getSupertypeFromUpperBounds(cls, ((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return getSupertypeFromUpperBounds(cls, ((WildcardType) type).getUpperBounds());
        }
        return cls.isArray() ? getArraySupertype(cls) : resolveSupertype(toGenericType(cls).runtimeType);
    }

    public final Type getType() {
        return this.runtimeType;
    }

    public final Lx1jI getTypes() {
        return new Lx1jI();
    }

    public int hashCode() {
        return this.runtimeType.hashCode();
    }

    public final boolean isArray() {
        return getComponentType() != null;
    }

    public final boolean isPrimitive() {
        Type type = this.runtimeType;
        return (type instanceof Class) && ((Class) type).isPrimitive();
    }

    public final boolean isSubtypeOf(XbU7b xbU7b) {
        return isSubtypeOf(xbU7b.getType());
    }

    public final boolean isSupertypeOf(XbU7b xbU7b) {
        return xbU7b.isSubtypeOf(getType());
    }

    public final com.google.common.reflect.MY3jR method(Method method) {
        O5Z56VT6.qLLw0g(someRawTypeIsSubclassOf(method.getDeclaringClass()), "%s not declared by %s", method, this);
        return new MY3jR(method);
    }

    public final XbU7b rejectTypeVariables() {
        new RFQ3AA8().eszJ2B0a(this.runtimeType);
        return this;
    }

    public final XbU7b resolveType(Type type) {
        O5Z56VT6.uYRSwDm(type);
        return of(getInvariantTypeResolver().zPJpxWz(type));
    }

    public String toString() {
        return com.google.common.reflect.HicDZW.rtsRj(this.runtimeType);
    }

    public final XbU7b unwrap() {
        return isWrapper() ? of(com.google.common.primitives.W7Cnq5.eLbhX59K((Class) this.runtimeType)) : this;
    }

    public final <X> XbU7b where(com.google.common.reflect.LNd998w lNd998w, XbU7b xbU7b) {
        new com.google.common.reflect.N1vNRFSd();
        throw null;
    }

    public final XbU7b wrap() {
        return isPrimitive() ? of(com.google.common.primitives.W7Cnq5.zDWsfFRp((Class) this.runtimeType)) : this;
    }

    public Object writeReplace() {
        return of(new com.google.common.reflect.N1vNRFSd().zPJpxWz(this.runtimeType));
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class Lx1jI extends F2eIDhA8 implements Serializable {
        private static final long serialVersionUID = 0;
        private transient GAJbYy types;

        public Lx1jI() {
        }

        public com.google.common.reflect.XbU7b.Lx1jI classes() {
            return new C0881XbU7b(XbU7b.this, null);
        }

        public com.google.common.reflect.XbU7b.Lx1jI interfaces() {
            return XbU7b.this.new W7Cnq5(this);
        }

        public Set<Class<Object>> rawTypes() {
            return GAJbYy.copyOf((Collection) HicDZW.aXYSYCVY.eLbhX59K(XbU7b.this.getRawTypes()));
        }

        @Override // com.google.common.collect.FOuNY, com.google.common.collect.XaeRKn
        public Set<XbU7b> delegate() {
            GAJbYy gAJbYy = this.types;
            if (gAJbYy != null) {
                return gAJbYy;
            }
            GAJbYy gAJbYyQLLw0g = EfnyevO.ivfTYNl(HicDZW.eszJ2B0a.zDWsfFRp(XbU7b.this)).zDWsfFRp(JQAVH.IGNORE_TYPE_VARIABLE_OR_WILDCARD).qLLw0g();
            this.types = gAJbYyQLLw0g;
            return gAJbYyQLLw0g;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public final class W7Cnq5 extends Lx1jI {
        private static final long serialVersionUID = 0;
        private final transient Lx1jI allTypes;
        private transient GAJbYy interfaces;

        public W7Cnq5(Lx1jI lx1jI) {
            super();
            this.allTypes = lx1jI;
        }

        private Object readResolve() {
            return XbU7b.this.getTypes().interfaces();
        }

        @Override // com.google.common.reflect.XbU7b.Lx1jI
        public Lx1jI classes() {
            throw new UnsupportedOperationException("interfaces().classes() not supported.");
        }

        @Override // com.google.common.reflect.XbU7b.Lx1jI
        public Set<Class<Object>> rawTypes() {
            return EfnyevO.ivfTYNl(HicDZW.aXYSYCVY.eLbhX59K(XbU7b.this.getRawTypes())).zDWsfFRp(new AXWzg4r() { // from class: com.google.common.reflect.W7Cnq5
                @Override // com.google.common.base.AXWzg4r
                public final boolean apply(Object obj) {
                    return ((Class) obj).isInterface();
                }
            }).qLLw0g();
        }

        @Override // com.google.common.reflect.XbU7b.Lx1jI, com.google.common.collect.FOuNY, com.google.common.collect.XaeRKn
        public Set<XbU7b> delegate() {
            GAJbYy gAJbYy = this.interfaces;
            if (gAJbYy != null) {
                return gAJbYy;
            }
            GAJbYy gAJbYyQLLw0g = EfnyevO.ivfTYNl(this.allTypes).zDWsfFRp(JQAVH.INTERFACE_ONLY).qLLw0g();
            this.interfaces = gAJbYyQLLw0g;
            return gAJbYyQLLw0g;
        }

        @Override // com.google.common.reflect.XbU7b.Lx1jI
        public Lx1jI interfaces() {
            return this;
        }
    }

    public XbU7b() {
        Type typeCapture = capture();
        this.runtimeType = typeCapture;
        O5Z56VT6.bsO5Vo(!(typeCapture instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", typeCapture);
    }

    public static XbU7b of(Type type) {
        return new GU39Hcg(type);
    }

    public final boolean isSubtypeOf(Type type) {
        O5Z56VT6.uYRSwDm(type);
        if (type instanceof WildcardType) {
            return any(((WildcardType) type).getLowerBounds()).aXYSYCVY(this.runtimeType);
        }
        Type type2 = this.runtimeType;
        if (type2 instanceof WildcardType) {
            return any(((WildcardType) type2).getUpperBounds()).eszJ2B0a(type);
        }
        if (type2 instanceof TypeVariable) {
            return type2.equals(type) || any(((TypeVariable) this.runtimeType).getBounds()).eszJ2B0a(type);
        }
        if (type2 instanceof GenericArrayType) {
            return of(type).isSupertypeOfArray((GenericArrayType) this.runtimeType);
        }
        if (type instanceof Class) {
            return someRawTypeIsSubclassOf((Class) type);
        }
        if (type instanceof ParameterizedType) {
            return isSubtypeOfParameterizedType((ParameterizedType) type);
        }
        if (type instanceof GenericArrayType) {
            return isSubtypeOfArrayType((GenericArrayType) type);
        }
        return false;
    }

    public final boolean isSupertypeOf(Type type) {
        return of(type).isSubtypeOf(getType());
    }

    public final <X> XbU7b where(com.google.common.reflect.LNd998w lNd998w, Class<X> cls) {
        return where(lNd998w, of((Class) cls));
    }

    public XbU7b(Class<?> cls) {
        Type typeCapture = super.capture();
        if (typeCapture instanceof Class) {
            this.runtimeType = typeCapture;
        } else {
            this.runtimeType = com.google.common.reflect.N1vNRFSd.zDWsfFRp(cls).zPJpxWz(typeCapture);
        }
    }

    private XbU7b(Type type) {
        this.runtimeType = (Type) O5Z56VT6.uYRSwDm(type);
    }
}
