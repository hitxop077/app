package retrofit2;

import com.android.volley.toolbox.HttpClientStack;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.coroutines.Continuation;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class GMtmhHQ {
    public final Method aXYSYCVY;
    public final MediaType dUI84;
    public final HttpUrl eLbhX59K;
    public final Class eszJ2B0a;
    public final String ivfTYNl;
    public final boolean oZ7qYn;
    public final Headers osx7Pl0E;
    public final boolean q1ORKN;
    public final H8UuVVi[] qLLw0g;
    public final boolean rjljd6i;
    public final String zDWsfFRp;
    public final boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final Pattern eImdmIyv = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
        public static final Pattern mK94T = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");
        public final Class aXYSYCVY;
        public Set bsO5Vo;
        public boolean c1pvtY;
        public boolean dUI84;
        public final Method eLbhX59K;
        public final EY5bX eszJ2B0a;
        public final Annotation[][] ivfTYNl;
        public boolean jAM6dcNA;
        public boolean mTWLV;
        public MediaType n84TFkA9;
        public boolean oZ7qYn;
        public final Type[] osx7Pl0E;
        public Headers oyaOvpOs;
        public boolean q1ORKN;
        public boolean qLLw0g;
        public boolean rJCQt16;
        public boolean rjljd6i;
        public String rtsRj;
        public H8UuVVi[] sMxPLer;
        public boolean uTIfLNK0;
        public boolean uYRSwDm;
        public String yxejkub;
        public final Annotation[] zDWsfFRp;
        public boolean zPJpxWz;

        public MY3jR(EY5bX eY5bX, Class cls, Method method) {
            this.eszJ2B0a = eY5bX;
            this.aXYSYCVY = cls;
            this.eLbhX59K = method;
            this.zDWsfFRp = method.getAnnotations();
            this.osx7Pl0E = method.getGenericParameterTypes();
            this.ivfTYNl = method.getParameterAnnotations();
        }

        public static Class eszJ2B0a(Class cls) {
            if (Boolean.TYPE == cls) {
                return Boolean.class;
            }
            if (Byte.TYPE == cls) {
                return Byte.class;
            }
            if (Character.TYPE == cls) {
                return Character.class;
            }
            if (Double.TYPE == cls) {
                return Double.class;
            }
            if (Float.TYPE == cls) {
                return Float.class;
            }
            if (Integer.TYPE == cls) {
                return Integer.class;
            }
            if (Long.TYPE == cls) {
                return Long.class;
            }
            return Short.TYPE == cls ? Short.class : cls;
        }

        public static Set oZ7qYn(String str) {
            Matcher matcher = eImdmIyv.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        public GMtmhHQ aXYSYCVY() {
            for (Annotation annotation : this.zDWsfFRp) {
                ivfTYNl(annotation);
            }
            if (this.yxejkub == null) {
                throw I1KGSb0S.uYRSwDm(this.eLbhX59K, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.mTWLV) {
                if (this.jAM6dcNA) {
                    throw I1KGSb0S.uYRSwDm(this.eLbhX59K, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.rJCQt16) {
                    throw I1KGSb0S.uYRSwDm(this.eLbhX59K, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.ivfTYNl.length;
            this.sMxPLer = new H8UuVVi[length];
            int i10 = length - 1;
            int i11 = 0;
            while (i11 < length) {
                this.sMxPLer[i11] = osx7Pl0E(i11, this.osx7Pl0E[i11], this.ivfTYNl[i11], i11 == i10);
                i11++;
            }
            if (this.rtsRj == null && !this.uYRSwDm) {
                throw I1KGSb0S.uYRSwDm(this.eLbhX59K, "Missing either @%s URL or @Url parameter.", this.yxejkub);
            }
            boolean z10 = this.rJCQt16;
            if (!z10 && !this.jAM6dcNA && !this.mTWLV && this.rjljd6i) {
                throw I1KGSb0S.uYRSwDm(this.eLbhX59K, "Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z10 && !this.dUI84) {
                throw I1KGSb0S.uYRSwDm(this.eLbhX59K, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.jAM6dcNA || this.oZ7qYn) {
                return new GMtmhHQ(this);
            }
            throw I1KGSb0S.uYRSwDm(this.eLbhX59K, "Multipart method must contain at least one @Part.", new Object[0]);
        }

        public final H8UuVVi dUI84(int i10, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof uu.LksRT6) {
                zPJpxWz(i10, type);
                if (this.uYRSwDm) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.zPJpxWz) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.qLLw0g) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.q1ORKN) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.uTIfLNK0) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.rtsRj != null) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@Url cannot be used with @%s URL", this.yxejkub);
                }
                this.uYRSwDm = true;
                if (type == HttpUrl.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new H8UuVVi.VI3TfJlk(this.eLbhX59K, i10);
                }
                throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof uu.O5Z56VT6) {
                zPJpxWz(i10, type);
                if (this.qLLw0g) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.q1ORKN) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.uTIfLNK0) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.uYRSwDm) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.rtsRj == null) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@Path can only be used with relative url on @%s", this.yxejkub);
                }
                this.zPJpxWz = true;
                uu.O5Z56VT6 o5z56vt6 = (uu.O5Z56VT6) annotation;
                String strValue = o5z56vt6.value();
                rjljd6i(i10, strValue);
                return new H8UuVVi.Lx1jI(this.eLbhX59K, i10, strValue, this.eszJ2B0a.rjljd6i(type, annotationArr), o5z56vt6.encoded());
            }
            if (annotation instanceof uu.AXWzg4r) {
                zPJpxWz(i10, type);
                uu.AXWzg4r aXWzg4r = (uu.AXWzg4r) annotation;
                String strValue2 = aXWzg4r.value();
                boolean zEncoded = aXWzg4r.encoded();
                Class clsOZ7qYn = I1KGSb0S.oZ7qYn(type);
                this.qLLw0g = true;
                if (!Iterable.class.isAssignableFrom(clsOZ7qYn)) {
                    if (!clsOZ7qYn.isArray()) {
                        return new H8UuVVi.Bv3FS(strValue2, this.eszJ2B0a.rjljd6i(type, annotationArr), zEncoded);
                    }
                    return new H8UuVVi.Bv3FS(strValue2, this.eszJ2B0a.rjljd6i(eszJ2B0a(clsOZ7qYn.getComponentType()), annotationArr), zEncoded).aXYSYCVY();
                }
                if (type instanceof ParameterizedType) {
                    return new H8UuVVi.Bv3FS(strValue2, this.eszJ2B0a.rjljd6i(I1KGSb0S.dUI84(0, (ParameterizedType) type), annotationArr), zEncoded).eLbhX59K();
                }
                throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, clsOZ7qYn.getSimpleName() + " must include generic type (e.g., " + clsOZ7qYn.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof uu.Jg4Z0Io9) {
                zPJpxWz(i10, type);
                boolean zEncoded2 = ((uu.Jg4Z0Io9) annotation).encoded();
                Class clsOZ7qYn2 = I1KGSb0S.oZ7qYn(type);
                this.q1ORKN = true;
                if (!Iterable.class.isAssignableFrom(clsOZ7qYn2)) {
                    if (!clsOZ7qYn2.isArray()) {
                        return new H8UuVVi.SFMiYa(this.eszJ2B0a.rjljd6i(type, annotationArr), zEncoded2);
                    }
                    return new H8UuVVi.SFMiYa(this.eszJ2B0a.rjljd6i(eszJ2B0a(clsOZ7qYn2.getComponentType()), annotationArr), zEncoded2).aXYSYCVY();
                }
                if (type instanceof ParameterizedType) {
                    return new H8UuVVi.SFMiYa(this.eszJ2B0a.rjljd6i(I1KGSb0S.dUI84(0, (ParameterizedType) type), annotationArr), zEncoded2).eLbhX59K();
                }
                throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, clsOZ7qYn2.getSimpleName() + " must include generic type (e.g., " + clsOZ7qYn2.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof uu.JmXmcSi) {
                zPJpxWz(i10, type);
                Class clsOZ7qYn3 = I1KGSb0S.oZ7qYn(type);
                this.uTIfLNK0 = true;
                if (!Map.class.isAssignableFrom(clsOZ7qYn3)) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeRjljd6i = I1KGSb0S.rjljd6i(type, clsOZ7qYn3, Map.class);
                if (!(typeRjljd6i instanceof ParameterizedType)) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeRjljd6i;
                Type typeDUI84 = I1KGSb0S.dUI84(0, parameterizedType);
                if (String.class == typeDUI84) {
                    return new H8UuVVi.VVpVRy(this.eLbhX59K, i10, this.eszJ2B0a.rjljd6i(I1KGSb0S.dUI84(1, parameterizedType), annotationArr), ((uu.JmXmcSi) annotation).encoded());
                }
                throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@QueryMap keys must be of type String: " + typeDUI84, new Object[0]);
            }
            if (annotation instanceof uu.HicDZW) {
                zPJpxWz(i10, type);
                uu.HicDZW hicDZW = (uu.HicDZW) annotation;
                String strValue3 = hicDZW.value();
                Class clsOZ7qYn4 = I1KGSb0S.oZ7qYn(type);
                if (!Iterable.class.isAssignableFrom(clsOZ7qYn4)) {
                    if (!clsOZ7qYn4.isArray()) {
                        return new H8UuVVi.XbU7b(strValue3, this.eszJ2B0a.rjljd6i(type, annotationArr), hicDZW.allowUnsafeNonAsciiValues());
                    }
                    return new H8UuVVi.XbU7b(strValue3, this.eszJ2B0a.rjljd6i(eszJ2B0a(clsOZ7qYn4.getComponentType()), annotationArr), hicDZW.allowUnsafeNonAsciiValues()).aXYSYCVY();
                }
                if (type instanceof ParameterizedType) {
                    return new H8UuVVi.XbU7b(strValue3, this.eszJ2B0a.rjljd6i(I1KGSb0S.dUI84(0, (ParameterizedType) type), annotationArr), hicDZW.allowUnsafeNonAsciiValues()).eLbhX59K();
                }
                throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, clsOZ7qYn4.getSimpleName() + " must include generic type (e.g., " + clsOZ7qYn4.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof uu.JQAVH) {
                if (type == Headers.class) {
                    return new H8UuVVi.GU39Hcg(this.eLbhX59K, i10);
                }
                zPJpxWz(i10, type);
                Class clsOZ7qYn5 = I1KGSb0S.oZ7qYn(type);
                if (!Map.class.isAssignableFrom(clsOZ7qYn5)) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@HeaderMap parameter type must be Map or Headers.", new Object[0]);
                }
                Type typeRjljd6i2 = I1KGSb0S.rjljd6i(type, clsOZ7qYn5, Map.class);
                if (!(typeRjljd6i2 instanceof ParameterizedType)) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeRjljd6i2;
                Type typeDUI85 = I1KGSb0S.dUI84(0, parameterizedType2);
                if (String.class == typeDUI85) {
                    return new H8UuVVi.W7Cnq5(this.eLbhX59K, i10, this.eszJ2B0a.rjljd6i(I1KGSb0S.dUI84(1, parameterizedType2), annotationArr), ((uu.JQAVH) annotation).allowUnsafeNonAsciiValues());
                }
                throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@HeaderMap keys must be of type String: " + typeDUI85, new Object[0]);
            }
            if (annotation instanceof uu.RFQ3AA8) {
                zPJpxWz(i10, type);
                if (!this.rJCQt16) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                uu.RFQ3AA8 rfq3aa8 = (uu.RFQ3AA8) annotation;
                String strValue4 = rfq3aa8.value();
                boolean zEncoded3 = rfq3aa8.encoded();
                this.dUI84 = true;
                Class clsOZ7qYn6 = I1KGSb0S.oZ7qYn(type);
                if (!Iterable.class.isAssignableFrom(clsOZ7qYn6)) {
                    if (!clsOZ7qYn6.isArray()) {
                        return new H8UuVVi.LNd998w(strValue4, this.eszJ2B0a.rjljd6i(type, annotationArr), zEncoded3);
                    }
                    return new H8UuVVi.LNd998w(strValue4, this.eszJ2B0a.rjljd6i(eszJ2B0a(clsOZ7qYn6.getComponentType()), annotationArr), zEncoded3).aXYSYCVY();
                }
                if (type instanceof ParameterizedType) {
                    return new H8UuVVi.LNd998w(strValue4, this.eszJ2B0a.rjljd6i(I1KGSb0S.dUI84(0, (ParameterizedType) type), annotationArr), zEncoded3).eLbhX59K();
                }
                throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, clsOZ7qYn6.getSimpleName() + " must include generic type (e.g., " + clsOZ7qYn6.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof uu.LNd998w) {
                zPJpxWz(i10, type);
                if (!this.rJCQt16) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class clsOZ7qYn7 = I1KGSb0S.oZ7qYn(type);
                if (!Map.class.isAssignableFrom(clsOZ7qYn7)) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeRjljd6i3 = I1KGSb0S.rjljd6i(type, clsOZ7qYn7, Map.class);
                if (!(typeRjljd6i3 instanceof ParameterizedType)) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeRjljd6i3;
                Type typeDUI86 = I1KGSb0S.dUI84(0, parameterizedType3);
                if (String.class == typeDUI86) {
                    GU39Hcg gU39HcgRjljd6i = this.eszJ2B0a.rjljd6i(I1KGSb0S.dUI84(1, parameterizedType3), annotationArr);
                    this.dUI84 = true;
                    return new H8UuVVi.N1vNRFSd(this.eLbhX59K, i10, gU39HcgRjljd6i, ((uu.LNd998w) annotation).encoded());
                }
                throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@FieldMap keys must be of type String: " + typeDUI86, new Object[0]);
            }
            if (!(annotation instanceof uu.Gyx10a)) {
                if (annotation instanceof uu.NUIvmoc) {
                    zPJpxWz(i10, type);
                    if (!this.jAM6dcNA) {
                        throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                    }
                    this.oZ7qYn = true;
                    Class clsOZ7qYn8 = I1KGSb0S.oZ7qYn(type);
                    if (!Map.class.isAssignableFrom(clsOZ7qYn8)) {
                        throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@PartMap parameter type must be Map.", new Object[0]);
                    }
                    Type typeRjljd6i4 = I1KGSb0S.rjljd6i(type, clsOZ7qYn8, Map.class);
                    if (!(typeRjljd6i4 instanceof ParameterizedType)) {
                        throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    ParameterizedType parameterizedType4 = (ParameterizedType) typeRjljd6i4;
                    Type typeDUI87 = I1KGSb0S.dUI84(0, parameterizedType4);
                    if (String.class == typeDUI87) {
                        Type typeDUI88 = I1KGSb0S.dUI84(1, parameterizedType4);
                        if (MultipartBody.Part.class.isAssignableFrom(I1KGSb0S.oZ7qYn(typeDUI88))) {
                            throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                        }
                        return new H8UuVVi.JQAVH(this.eLbhX59K, i10, this.eszJ2B0a.dUI84(typeDUI88, annotationArr, this.zDWsfFRp), ((uu.NUIvmoc) annotation).encoding());
                    }
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@PartMap keys must be of type String: " + typeDUI87, new Object[0]);
                }
                if (annotation instanceof uu.MY3jR) {
                    zPJpxWz(i10, type);
                    if (this.rJCQt16 || this.jAM6dcNA) {
                        throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                    }
                    if (this.rjljd6i) {
                        throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "Multiple @Body method annotations found.", new Object[0]);
                    }
                    try {
                        GU39Hcg gU39HcgDUI84 = this.eszJ2B0a.dUI84(type, annotationArr, this.zDWsfFRp);
                        this.rjljd6i = true;
                        return new H8UuVVi.RFQ3AA8(this.eLbhX59K, i10, gU39HcgDUI84);
                    } catch (RuntimeException e10) {
                        throw I1KGSb0S.rJCQt16(this.eLbhX59K, e10, i10, "Unable to create @Body converter for %s", type);
                    }
                }
                if (!(annotation instanceof uu.H8UuVVi)) {
                    return null;
                }
                zPJpxWz(i10, type);
                Class clsEszJ2B0a = eszJ2B0a(I1KGSb0S.oZ7qYn(type));
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    H8UuVVi h8UuVVi = this.sMxPLer[i11];
                    if ((h8UuVVi instanceof H8UuVVi.Gyx10a) && ((H8UuVVi.Gyx10a) h8UuVVi).eszJ2B0a.equals(clsEszJ2B0a)) {
                        throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@Tag type " + clsEszJ2B0a.getName() + " is duplicate of " + LksRT6.aXYSYCVY.eszJ2B0a(this.eLbhX59K, i11) + " and would always overwrite its value.", new Object[0]);
                    }
                }
                return new H8UuVVi.Gyx10a(clsEszJ2B0a);
            }
            zPJpxWz(i10, type);
            if (!this.jAM6dcNA) {
                throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@Part parameters can only be used with multipart encoding.", new Object[0]);
            }
            uu.Gyx10a gyx10a = (uu.Gyx10a) annotation;
            this.oZ7qYn = true;
            String strValue5 = gyx10a.value();
            Class clsOZ7qYn9 = I1KGSb0S.oZ7qYn(type);
            if (strValue5.isEmpty()) {
                if (!Iterable.class.isAssignableFrom(clsOZ7qYn9)) {
                    if (clsOZ7qYn9.isArray()) {
                        if (MultipartBody.Part.class.isAssignableFrom(clsOZ7qYn9.getComponentType())) {
                            return H8UuVVi.U080F.eszJ2B0a.aXYSYCVY();
                        }
                        throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    if (MultipartBody.Part.class.isAssignableFrom(clsOZ7qYn9)) {
                        return H8UuVVi.U080F.eszJ2B0a;
                    }
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                }
                if (type instanceof ParameterizedType) {
                    if (MultipartBody.Part.class.isAssignableFrom(I1KGSb0S.oZ7qYn(I1KGSb0S.dUI84(0, (ParameterizedType) type)))) {
                        return H8UuVVi.U080F.eszJ2B0a.eLbhX59K();
                    }
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                }
                throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, clsOZ7qYn9.getSimpleName() + " must include generic type (e.g., " + clsOZ7qYn9.getSimpleName() + "<String>)", new Object[0]);
            }
            Headers headersOf = Headers.of("Content-Disposition", "form-data; name=\"" + strValue5 + "\"", "Content-Transfer-Encoding", gyx10a.encoding());
            if (!Iterable.class.isAssignableFrom(clsOZ7qYn9)) {
                if (!clsOZ7qYn9.isArray()) {
                    if (MultipartBody.Part.class.isAssignableFrom(clsOZ7qYn9)) {
                        throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new H8UuVVi.HicDZW(this.eLbhX59K, i10, headersOf, this.eszJ2B0a.dUI84(type, annotationArr, this.zDWsfFRp));
                }
                Class clsEszJ2B0a2 = eszJ2B0a(clsOZ7qYn9.getComponentType());
                if (MultipartBody.Part.class.isAssignableFrom(clsEszJ2B0a2)) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new H8UuVVi.HicDZW(this.eLbhX59K, i10, headersOf, this.eszJ2B0a.dUI84(clsEszJ2B0a2, annotationArr, this.zDWsfFRp)).aXYSYCVY();
            }
            if (type instanceof ParameterizedType) {
                Type typeDUI89 = I1KGSb0S.dUI84(0, (ParameterizedType) type);
                if (MultipartBody.Part.class.isAssignableFrom(I1KGSb0S.oZ7qYn(typeDUI89))) {
                    throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new H8UuVVi.HicDZW(this.eLbhX59K, i10, headersOf, this.eszJ2B0a.dUI84(typeDUI89, annotationArr, this.zDWsfFRp)).eLbhX59K();
            }
            throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, clsOZ7qYn9.getSimpleName() + " must include generic type (e.g., " + clsOZ7qYn9.getSimpleName() + "<String>)", new Object[0]);
        }

        public final Headers eLbhX59K(String[] strArr, boolean z10) {
            Headers.Builder builder = new Headers.Builder();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw I1KGSb0S.uYRSwDm(this.eLbhX59K, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    try {
                        this.n84TFkA9 = MediaType.get(strTrim);
                    } catch (IllegalArgumentException e10) {
                        throw I1KGSb0S.yxejkub(this.eLbhX59K, e10, "Malformed content type: %s", strTrim);
                    }
                } else if (z10) {
                    builder.addUnsafeNonAscii(strSubstring, strTrim);
                } else {
                    builder.add(strSubstring, strTrim);
                }
            }
            return builder.build();
        }

        public final void ivfTYNl(Annotation annotation) {
            if (annotation instanceof uu.AAnYcst) {
                zDWsfFRp("DELETE", ((uu.AAnYcst) annotation).value(), false);
                return;
            }
            if (annotation instanceof uu.XbU7b) {
                zDWsfFRp("GET", ((uu.XbU7b) annotation).value(), false);
                return;
            }
            if (annotation instanceof uu.W7Cnq5) {
                zDWsfFRp("HEAD", ((uu.W7Cnq5) annotation).value(), false);
                return;
            }
            if (annotation instanceof uu.SFMiYa) {
                zDWsfFRp(HttpClientStack.HttpPatch.METHOD_NAME, ((uu.SFMiYa) annotation).value(), true);
                return;
            }
            if (annotation instanceof uu.U080F) {
                zDWsfFRp("POST", ((uu.U080F) annotation).value(), true);
                return;
            }
            if (annotation instanceof uu.VI3TfJlk) {
                zDWsfFRp("PUT", ((uu.VI3TfJlk) annotation).value(), true);
                return;
            }
            if (annotation instanceof uu.VVpVRy) {
                zDWsfFRp("OPTIONS", ((uu.VVpVRy) annotation).value(), false);
                return;
            }
            if (annotation instanceof uu.GU39Hcg) {
                uu.GU39Hcg gU39Hcg = (uu.GU39Hcg) annotation;
                zDWsfFRp(gU39Hcg.method(), gU39Hcg.path(), gU39Hcg.hasBody());
                return;
            }
            if (annotation instanceof uu.Lx1jI) {
                uu.Lx1jI lx1jI = (uu.Lx1jI) annotation;
                String[] strArrValue = lx1jI.value();
                if (strArrValue.length == 0) {
                    throw I1KGSb0S.uYRSwDm(this.eLbhX59K, "@Headers annotation is empty.", new Object[0]);
                }
                this.oyaOvpOs = eLbhX59K(strArrValue, lx1jI.allowUnsafeNonAsciiValues());
                return;
            }
            if (annotation instanceof uu.Bv3FS) {
                if (this.rJCQt16) {
                    throw I1KGSb0S.uYRSwDm(this.eLbhX59K, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.jAM6dcNA = true;
            } else if (annotation instanceof uu.N1vNRFSd) {
                if (this.jAM6dcNA) {
                    throw I1KGSb0S.uYRSwDm(this.eLbhX59K, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.rJCQt16 = true;
            }
        }

        public final H8UuVVi osx7Pl0E(int i10, Type type, Annotation[] annotationArr, boolean z10) {
            H8UuVVi h8UuVVi;
            if (annotationArr != null) {
                h8UuVVi = null;
                for (Annotation annotation : annotationArr) {
                    H8UuVVi h8UuVViDUI84 = dUI84(i10, type, annotationArr, annotation);
                    if (h8UuVViDUI84 != null) {
                        if (h8UuVVi != null) {
                            throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        h8UuVVi = h8UuVViDUI84;
                    }
                }
            } else {
                h8UuVVi = null;
            }
            if (h8UuVVi != null) {
                return h8UuVVi;
            }
            if (z10) {
                try {
                    if (I1KGSb0S.oZ7qYn(type) == Continuation.class) {
                        this.c1pvtY = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "No Retrofit annotation found.", new Object[0]);
        }

        public final void rjljd6i(int i10, String str) {
            if (!mK94T.matcher(str).matches()) {
                throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "@Path parameter name must match %s. Found: %s", eImdmIyv.pattern(), str);
            }
            if (!this.bsO5Vo.contains(str)) {
                throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "URL \"%s\" does not contain \"{%s}\".", this.rtsRj, str);
            }
        }

        public final void zDWsfFRp(String str, String str2, boolean z10) {
            String str3 = this.yxejkub;
            if (str3 != null) {
                throw I1KGSb0S.uYRSwDm(this.eLbhX59K, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.yxejkub = str;
            this.mTWLV = z10;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (eImdmIyv.matcher(strSubstring).find()) {
                    throw I1KGSb0S.uYRSwDm(this.eLbhX59K, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.rtsRj = str2;
            this.bsO5Vo = oZ7qYn(str2);
        }

        public final void zPJpxWz(int i10, Type type) {
            if (I1KGSb0S.zPJpxWz(type)) {
                throw I1KGSb0S.mTWLV(this.eLbhX59K, i10, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    public GMtmhHQ(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR.aXYSYCVY;
        this.aXYSYCVY = mY3jR.eLbhX59K;
        this.eLbhX59K = mY3jR.eszJ2B0a.eLbhX59K;
        this.zDWsfFRp = mY3jR.yxejkub;
        this.ivfTYNl = mY3jR.rtsRj;
        this.osx7Pl0E = mY3jR.oyaOvpOs;
        this.dUI84 = mY3jR.n84TFkA9;
        this.oZ7qYn = mY3jR.mTWLV;
        this.rjljd6i = mY3jR.rJCQt16;
        this.zPJpxWz = mY3jR.jAM6dcNA;
        this.qLLw0g = mY3jR.sMxPLer;
        this.q1ORKN = mY3jR.c1pvtY;
    }

    public static GMtmhHQ aXYSYCVY(EY5bX eY5bX, Class cls, Method method) {
        return new MY3jR(eY5bX, cls, method).aXYSYCVY();
    }

    public Request eszJ2B0a(Object obj, Object[] objArr) {
        H8UuVVi[] h8UuVViArr = this.qLLw0g;
        int length = objArr.length;
        if (length != h8UuVViArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + h8UuVViArr.length + ")");
        }
        ItX6BnZf itX6BnZf = new ItX6BnZf(this.zDWsfFRp, this.eLbhX59K, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz);
        if (this.q1ORKN) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(objArr[i10]);
            h8UuVViArr[i10].eszJ2B0a(itX6BnZf, objArr[i10]);
        }
        return itX6BnZf.qLLw0g().tag((Class<? super AXWzg4r>) AXWzg4r.class, new AXWzg4r(this.eszJ2B0a, obj, this.aXYSYCVY, arrayList)).build();
    }
}
