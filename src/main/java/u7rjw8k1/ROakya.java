package u7rjw8k1;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ROakya {
    public final String aXYSYCVY = "nav_type";
    public final boolean eszJ2B0a;
    public static final AAnYcst eLbhX59K = new AAnYcst(null);
    public static final ROakya zDWsfFRp = new SFMiYa();
    public static final ROakya ivfTYNl = new MY3jR();
    public static final ROakya osx7Pl0E = new Bv3FS();
    public static final ROakya dUI84 = new VVpVRy();
    public static final ROakya oZ7qYn = new Gyx10a();
    public static final ROakya rjljd6i = new U080F();
    public static final ROakya zPJpxWz = new VI3TfJlk();
    public static final ROakya qLLw0g = new JQAVH();
    public static final ROakya q1ORKN = new GU39Hcg();
    public static final ROakya uTIfLNK0 = new HicDZW();
    public static final ROakya uYRSwDm = new u7rjw8k1.XbU7b();
    public static final ROakya yxejkub = new u7rjw8k1.LNd998w();
    public static final ROakya mTWLV = new u7rjw8k1.N1vNRFSd();
    public static final ROakya rJCQt16 = new FtzTzIH2();
    public static final ROakya jAM6dcNA = new PI2oT3rO();
    public static final ROakya rtsRj = new IGmZk();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ROakya eLbhX59K(Object obj) {
            ROakya rOakyaELbhX59K = CPitRVD.eLbhX59K(obj);
            if (rOakyaELbhX59K != null) {
                return rOakyaELbhX59K;
            }
            if ((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) {
                ROakya rOakya = ROakya.jAM6dcNA;
                Intrinsics.checkNotNull(rOakya, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return rOakya;
            }
            Intrinsics.checkNotNull(obj);
            if (obj.getClass().isArray()) {
                Class<?> componentType = obj.getClass().getComponentType();
                Intrinsics.checkNotNull(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    Class<?> componentType2 = obj.getClass().getComponentType();
                    Intrinsics.checkNotNull(componentType2, "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                    return new LNd998w(componentType2);
                }
            }
            if (obj.getClass().isArray()) {
                Class<?> componentType3 = obj.getClass().getComponentType();
                Intrinsics.checkNotNull(componentType3);
                if (Serializable.class.isAssignableFrom(componentType3)) {
                    Class<?> componentType4 = obj.getClass().getComponentType();
                    Intrinsics.checkNotNull(componentType4, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                    return new XbU7b(componentType4);
                }
            }
            if (obj instanceof Parcelable) {
                return new N1vNRFSd(obj.getClass());
            }
            if (obj instanceof Enum) {
                return new RFQ3AA8(obj.getClass());
            }
            if (obj instanceof Serializable) {
                return new W7Cnq5(obj.getClass());
            }
            throw new IllegalArgumentException("Object of type " + obj.getClass().getName() + " is not supported for navigation arguments.");
        }

        public ROakya eszJ2B0a(String str, String str2) {
            String strSubstring;
            ROakya rOakyaEszJ2B0a = CPitRVD.eszJ2B0a(str);
            if (rOakyaEszJ2B0a != null) {
                return rOakyaEszJ2B0a;
            }
            ROakya rOakya = ROakya.ivfTYNl;
            if (Intrinsics.areEqual(rOakya.aXYSYCVY(), str)) {
                return rOakya;
            }
            if (str == null || str.length() == 0) {
                return ROakya.rJCQt16;
            }
            try {
                if (!StringsKt.startsWith$default(str, ".", false, 2, (Object) null) || str2 == null) {
                    strSubstring = str;
                } else {
                    strSubstring = str2 + str;
                }
                boolean zEndsWith$default = StringsKt.endsWith$default(str, p497q7.SFMiYa.SMS_CONSENT_LIST_V2, false, 2, (Object) null);
                if (zEndsWith$default) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                Class<?> cls = Class.forName(strSubstring);
                Intrinsics.checkNotNull(cls);
                ROakya rOakyaZDWsfFRp = zDWsfFRp(cls, zEndsWith$default);
                if (rOakyaZDWsfFRp != null) {
                    return rOakyaZDWsfFRp;
                }
                throw new IllegalArgumentException((strSubstring + " is not Serializable or Parcelable.").toString());
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }

        public final ROakya zDWsfFRp(Class clazz, boolean z10) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            if (Parcelable.class.isAssignableFrom(clazz)) {
                return z10 ? new LNd998w(clazz) : new N1vNRFSd(clazz);
            }
            if (Enum.class.isAssignableFrom(clazz) && !z10) {
                return new RFQ3AA8(clazz);
            }
            if (Serializable.class.isAssignableFrom(clazz)) {
                return z10 ? new XbU7b(clazz) : new W7Cnq5(clazz);
            }
            return null;
        }

        public AAnYcst() {
        }

        public final ROakya aXYSYCVY(String str) {
            Intrinsics.checkNotNullParameter(str, lqJkkIVotwJU.xKgaPkjDxPh);
            return CPitRVD.aXYSYCVY(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ROakya {
        public final Class oyaOvpOs;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Class type) {
            super(true);
            Intrinsics.checkNotNullParameter(type, "type");
            if (!Parcelable.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException((type + " does not implement Parcelable.").toString());
            }
            try {
                Class<?> cls = Class.forName("[L" + type.getName() + ';');
                Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.Array<D of androidx.navigation.NavType.ParcelableArrayType>>");
                this.oyaOvpOs = cls;
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // u7rjw8k1.ROakya
        public String aXYSYCVY() {
            String name = this.oyaOvpOs.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Intrinsics.areEqual(LNd998w.class, obj.getClass())) {
                return false;
            }
            return Intrinsics.areEqual(this.oyaOvpOs, ((LNd998w) obj).oyaOvpOs);
        }

        public int hashCode() {
            return this.oyaOvpOs.hashCode();
        }

        @Override // u7rjw8k1.ROakya
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public Parcelable[] q1ORKN(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // u7rjw8k1.ROakya
        /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
        public Parcelable[] eszJ2B0a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            return (Parcelable[]) bundle.get(key);
        }

        @Override // u7rjw8k1.ROakya
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public void oZ7qYn(Bundle bundle, String key, Parcelable[] parcelableArr) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            this.oyaOvpOs.cast(parcelableArr);
            bundle.putParcelableArray(key, parcelableArr);
        }

        @Override // u7rjw8k1.ROakya
        /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
        public boolean zPJpxWz(Parcelable[] parcelableArr, Parcelable[] parcelableArr2) {
            return ArraysKt.contentDeepEquals(parcelableArr, parcelableArr2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ROakya {
        public MY3jR() {
            super(false);
        }

        @Override // u7rjw8k1.ROakya
        public String aXYSYCVY() {
            return "reference";
        }

        @Override // u7rjw8k1.ROakya
        public /* bridge */ /* synthetic */ void oZ7qYn(Bundle bundle, String str, Object obj) {
            uTIfLNK0(bundle, str, ((Number) obj).intValue());
        }

        @Override // u7rjw8k1.ROakya
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public Integer q1ORKN(String value) {
            int i10;
            Intrinsics.checkNotNullParameter(value, "value");
            if (StringsKt.startsWith$default(value, "0x", false, 2, (Object) null)) {
                String strSubstring = value.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                i10 = Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
            } else {
                i10 = Integer.parseInt(value);
            }
            return Integer.valueOf(i10);
        }

        @Override // u7rjw8k1.ROakya
        /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
        public Integer eszJ2B0a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            return Integer.valueOf(sw8h7mi.RFQ3AA8.zPJpxWz(sw8h7mi.RFQ3AA8.eszJ2B0a(bundle), key));
        }

        public void uTIfLNK0(Bundle bundle, String key, int i10) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            sw8h7mi.Lx1jI.dUI84(sw8h7mi.Lx1jI.eszJ2B0a(bundle), key, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ROakya {
        public final Class oyaOvpOs;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Class type) {
            super(true);
            Intrinsics.checkNotNullParameter(type, "type");
            if (Parcelable.class.isAssignableFrom(type) || Serializable.class.isAssignableFrom(type)) {
                this.oyaOvpOs = type;
                return;
            }
            throw new IllegalArgumentException((type + " does not implement Parcelable or Serializable.").toString());
        }

        @Override // u7rjw8k1.ROakya
        public String aXYSYCVY() {
            String name = this.oyaOvpOs.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Intrinsics.areEqual(N1vNRFSd.class, obj.getClass())) {
                return false;
            }
            return Intrinsics.areEqual(this.oyaOvpOs, ((N1vNRFSd) obj).oyaOvpOs);
        }

        @Override // u7rjw8k1.ROakya
        public Object eszJ2B0a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            return bundle.get(key);
        }

        public int hashCode() {
            return this.oyaOvpOs.hashCode();
        }

        @Override // u7rjw8k1.ROakya
        public void oZ7qYn(Bundle bundle, String key, Object obj) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            this.oyaOvpOs.cast(obj);
            if (obj == null || (obj instanceof Parcelable)) {
                bundle.putParcelable(key, (Parcelable) obj);
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(key, (Serializable) obj);
            }
        }

        @Override // u7rjw8k1.ROakya
        /* JADX INFO: renamed from: osx7Pl0E */
        public Object q1ORKN(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends W7Cnq5 {
        public final Class n84TFkA9;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Class type) {
            super(false, type);
            Intrinsics.checkNotNullParameter(type, "type");
            if (type.isEnum()) {
                this.n84TFkA9 = type;
                return;
            }
            throw new IllegalArgumentException((type + " is not an Enum type.").toString());
        }

        @Override // u7rjw8k1.ROakya.W7Cnq5, u7rjw8k1.ROakya
        public String aXYSYCVY() {
            String name = this.n84TFkA9.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return name;
        }

        @Override // u7rjw8k1.ROakya.W7Cnq5
        /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Enum q1ORKN(String value) {
            Object obj;
            Intrinsics.checkNotNullParameter(value, "value");
            Object[] enumConstants = this.n84TFkA9.getEnumConstants();
            Intrinsics.checkNotNullExpressionValue(enumConstants, "getEnumConstants(...)");
            int length = enumConstants.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    obj = null;
                    break;
                }
                obj = enumConstants[i10];
                if (StringsKt.equals(((Enum) obj).name(), value, true)) {
                    break;
                }
                i10++;
            }
            Enum r10 = (Enum) obj;
            if (r10 != null) {
                return r10;
            }
            throw new IllegalArgumentException("Enum value " + value + " not found for type " + this.n84TFkA9.getName() + '.');
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ROakya {
        public final Class oyaOvpOs;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Class type) {
            super(true);
            Intrinsics.checkNotNullParameter(type, "type");
            if (!Serializable.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException((type + " does not implement Serializable.").toString());
            }
            try {
                Class<?> cls = Class.forName("[L" + type.getName() + ';');
                Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.Array<D of androidx.navigation.NavType.SerializableArrayType>>");
                this.oyaOvpOs = cls;
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // u7rjw8k1.ROakya
        public String aXYSYCVY() {
            String name = this.oyaOvpOs.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Intrinsics.areEqual(XbU7b.class, obj.getClass())) {
                return false;
            }
            return Intrinsics.areEqual(this.oyaOvpOs, ((XbU7b) obj).oyaOvpOs);
        }

        public int hashCode() {
            return this.oyaOvpOs.hashCode();
        }

        @Override // u7rjw8k1.ROakya
        public Serializable[] q1ORKN(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // u7rjw8k1.ROakya
        /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
        public Serializable[] eszJ2B0a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            return (Serializable[]) bundle.get(key);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // u7rjw8k1.ROakya
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public void oZ7qYn(Bundle bundle, String key, Serializable[] serializableArr) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            this.oyaOvpOs.cast(serializableArr);
            bundle.putSerializable(key, serializableArr);
        }

        @Override // u7rjw8k1.ROakya
        /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
        public boolean zPJpxWz(Serializable[] serializableArr, Serializable[] serializableArr2) {
            return ArraysKt.contentDeepEquals(serializableArr, serializableArr2);
        }
    }

    public ROakya(boolean z10) {
        this.eszJ2B0a = z10;
    }

    public abstract String aXYSYCVY();

    public Object dUI84(String value, Object obj) {
        Intrinsics.checkNotNullParameter(value, "value");
        return q1ORKN(value);
    }

    public boolean eLbhX59K() {
        return this.eszJ2B0a;
    }

    public abstract Object eszJ2B0a(Bundle bundle, String str);

    public final Object ivfTYNl(Bundle bundle, String key, String str, Object obj) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        return CPitRVD.ivfTYNl(this, bundle, key, str, obj);
    }

    public abstract void oZ7qYn(Bundle bundle, String str, Object obj);

    /* JADX INFO: renamed from: osx7Pl0E */
    public abstract Object q1ORKN(String str);

    public String rjljd6i(Object obj) {
        return String.valueOf(obj);
    }

    public String toString() {
        return aXYSYCVY();
    }

    public final Object zDWsfFRp(Bundle bundle, String key, String value) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return CPitRVD.zDWsfFRp(this, bundle, key, value);
    }

    public boolean zPJpxWz(Object obj, Object obj2) {
        return Intrinsics.areEqual(obj, obj2);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 extends ROakya {
        public final Class oyaOvpOs;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Class type) {
            super(true);
            Intrinsics.checkNotNullParameter(type, "type");
            if (!Serializable.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException((type + " does not implement Serializable.").toString());
            }
            if (!type.isEnum()) {
                this.oyaOvpOs = type;
                return;
            }
            throw new IllegalArgumentException((type + " is an Enum. You should use EnumType instead.").toString());
        }

        @Override // u7rjw8k1.ROakya
        public String aXYSYCVY() {
            String name = this.oyaOvpOs.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof W7Cnq5) {
                return Intrinsics.areEqual(this.oyaOvpOs, ((W7Cnq5) obj).oyaOvpOs);
            }
            return false;
        }

        public int hashCode() {
            return this.oyaOvpOs.hashCode();
        }

        @Override // u7rjw8k1.ROakya
        public Serializable q1ORKN(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        @Override // u7rjw8k1.ROakya
        /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
        public Serializable eszJ2B0a(Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            return (Serializable) bundle.get(key);
        }

        @Override // u7rjw8k1.ROakya
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public void oZ7qYn(Bundle bundle, String key, Serializable value) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.oyaOvpOs.cast(value);
            bundle.putSerializable(key, value);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(boolean z10, Class type) {
            super(z10);
            Intrinsics.checkNotNullParameter(type, "type");
            if (Serializable.class.isAssignableFrom(type)) {
                this.oyaOvpOs = type;
                return;
            }
            throw new IllegalArgumentException((type + " does not implement Serializable.").toString());
        }
    }
}
