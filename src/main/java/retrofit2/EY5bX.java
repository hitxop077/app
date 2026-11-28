package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class EY5bX {
    public final Call.Factory aXYSYCVY;
    public final int dUI84;
    public final HttpUrl eLbhX59K;
    public final ConcurrentHashMap eszJ2B0a = new ConcurrentHashMap();
    public final int ivfTYNl;
    public final Executor oZ7qYn;
    public final List osx7Pl0E;
    public final boolean rjljd6i;
    public final List zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public HttpUrl aXYSYCVY;
        public Call.Factory eszJ2B0a;
        public Executor ivfTYNl;
        public boolean osx7Pl0E;
        public final List eLbhX59K = new ArrayList();
        public final List zDWsfFRp = new ArrayList();

        public AAnYcst aXYSYCVY(GU39Hcg.MY3jR mY3jR) {
            List list = this.eLbhX59K;
            Objects.requireNonNull(mY3jR, "factory == null");
            list.add(mY3jR);
            return this;
        }

        public AAnYcst dUI84(OkHttpClient okHttpClient) {
            Objects.requireNonNull(okHttpClient, "client == null");
            return osx7Pl0E(okHttpClient);
        }

        public AAnYcst eLbhX59K(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            return zDWsfFRp(HttpUrl.get(str));
        }

        public AAnYcst eszJ2B0a(N1vNRFSd.MY3jR mY3jR) {
            List list = this.zDWsfFRp;
            Objects.requireNonNull(mY3jR, "factory == null");
            list.add(mY3jR);
            return this;
        }

        public EY5bX ivfTYNl() {
            if (this.aXYSYCVY == null) {
                throw new IllegalStateException("Base URL required.");
            }
            Call.Factory okHttpClient = this.eszJ2B0a;
            if (okHttpClient == null) {
                okHttpClient = new OkHttpClient();
            }
            Call.Factory factory = okHttpClient;
            Executor executor = this.ivfTYNl;
            if (executor == null) {
                executor = LksRT6.eszJ2B0a;
            }
            Executor executor2 = executor;
            RFQ3AA8 rfq3aa8 = LksRT6.eLbhX59K;
            ArrayList arrayList = new ArrayList(this.zDWsfFRp);
            List listEszJ2B0a = rfq3aa8.eszJ2B0a(executor2);
            arrayList.addAll(listEszJ2B0a);
            List listAXYSYCVY = rfq3aa8.aXYSYCVY();
            int size = listAXYSYCVY.size();
            ArrayList arrayList2 = new ArrayList(this.eLbhX59K.size() + 1 + size);
            arrayList2.add(new retrofit2.AAnYcst());
            arrayList2.addAll(this.eLbhX59K);
            arrayList2.addAll(listAXYSYCVY);
            return new EY5bX(factory, this.aXYSYCVY, Collections.unmodifiableList(arrayList2), size, Collections.unmodifiableList(arrayList), listEszJ2B0a.size(), executor2, this.osx7Pl0E);
        }

        public AAnYcst osx7Pl0E(Call.Factory factory) {
            Objects.requireNonNull(factory, "factory == null");
            this.eszJ2B0a = factory;
            return this;
        }

        public AAnYcst zDWsfFRp(HttpUrl httpUrl) {
            Objects.requireNonNull(httpUrl, "baseUrl == null");
            List<String> listPathSegments = httpUrl.pathSegments();
            if ("".equals(listPathSegments.get(listPathSegments.size() - 1))) {
                this.aXYSYCVY = httpUrl;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + httpUrl);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements InvocationHandler {
        public final /* synthetic */ Class aXYSYCVY;
        public final Object[] eszJ2B0a = new Object[0];

        public MY3jR(Class cls) {
            this.aXYSYCVY = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.eszJ2B0a;
            }
            RkdvoZ rkdvoZ = LksRT6.aXYSYCVY;
            return rkdvoZ.eLbhX59K(method) ? rkdvoZ.aXYSYCVY(method, this.aXYSYCVY, obj, objArr) : EY5bX.this.eLbhX59K(this.aXYSYCVY, method).eszJ2B0a(obj, objArr);
        }
    }

    public EY5bX(Call.Factory factory, HttpUrl httpUrl, List list, int i10, List list2, int i11, Executor executor, boolean z10) {
        this.aXYSYCVY = factory;
        this.eLbhX59K = httpUrl;
        this.zDWsfFRp = list;
        this.ivfTYNl = i10;
        this.osx7Pl0E = list2;
        this.dUI84 = i11;
        this.oZ7qYn = executor;
        this.rjljd6i = z10;
    }

    public Object aXYSYCVY(Class cls) {
        zPJpxWz(cls);
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new MY3jR(cls));
    }

    public GU39Hcg dUI84(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return ivfTYNl(null, type, annotationArr, annotationArr2);
    }

    public Qq2TyU2J eLbhX59K(Class cls, Method method) {
        while (true) {
            Object objPutIfAbsent = this.eszJ2B0a.get(method);
            if (objPutIfAbsent instanceof Qq2TyU2J) {
                return (Qq2TyU2J) objPutIfAbsent;
            }
            if (objPutIfAbsent == null) {
                Object obj = new Object();
                synchronized (obj) {
                    try {
                        objPutIfAbsent = this.eszJ2B0a.putIfAbsent(method, obj);
                        if (objPutIfAbsent == null) {
                            try {
                                Qq2TyU2J qq2TyU2JAXYSYCVY = Qq2TyU2J.aXYSYCVY(this, cls, method);
                                this.eszJ2B0a.put(method, qq2TyU2JAXYSYCVY);
                                return qq2TyU2JAXYSYCVY;
                            } catch (Throwable th2) {
                                this.eszJ2B0a.remove(method);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
            synchronized (objPutIfAbsent) {
                try {
                    Object obj2 = this.eszJ2B0a.get(method);
                    if (obj2 != null) {
                        return (Qq2TyU2J) obj2;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public N1vNRFSd eszJ2B0a(Type type, Annotation[] annotationArr) {
        return zDWsfFRp(null, type, annotationArr);
    }

    public GU39Hcg ivfTYNl(GU39Hcg.MY3jR mY3jR, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.zDWsfFRp.indexOf(mY3jR) + 1;
        int size = this.zDWsfFRp.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            GU39Hcg gU39HcgELbhX59K = ((GU39Hcg.MY3jR) this.zDWsfFRp.get(i10)).eLbhX59K(type, annotationArr, annotationArr2, this);
            if (gU39HcgELbhX59K != null) {
                return gU39HcgELbhX59K;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate RequestBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (mY3jR != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < iIndexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(((GU39Hcg.MY3jR) this.zDWsfFRp.get(i11)).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.zDWsfFRp.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(((GU39Hcg.MY3jR) this.zDWsfFRp.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public GU39Hcg oZ7qYn(Type type, Annotation[] annotationArr) {
        return osx7Pl0E(null, type, annotationArr);
    }

    public GU39Hcg osx7Pl0E(GU39Hcg.MY3jR mY3jR, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.zDWsfFRp.indexOf(mY3jR) + 1;
        int size = this.zDWsfFRp.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            GU39Hcg gU39HcgZDWsfFRp = ((GU39Hcg.MY3jR) this.zDWsfFRp.get(i10)).zDWsfFRp(type, annotationArr, this);
            if (gU39HcgZDWsfFRp != null) {
                return gU39HcgZDWsfFRp;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate ResponseBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (mY3jR != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < iIndexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(((GU39Hcg.MY3jR) this.zDWsfFRp.get(i11)).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.zDWsfFRp.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(((GU39Hcg.MY3jR) this.zDWsfFRp.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public GU39Hcg rjljd6i(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.zDWsfFRp.size();
        for (int i10 = 0; i10 < size; i10++) {
            GU39Hcg gU39HcgIvfTYNl = ((GU39Hcg.MY3jR) this.zDWsfFRp.get(i10)).ivfTYNl(type, annotationArr, this);
            if (gU39HcgIvfTYNl != null) {
                return gU39HcgIvfTYNl;
            }
        }
        return retrofit2.AAnYcst.LNd998w.eszJ2B0a;
    }

    public N1vNRFSd zDWsfFRp(N1vNRFSd.MY3jR mY3jR, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.osx7Pl0E.indexOf(mY3jR) + 1;
        int size = this.osx7Pl0E.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            N1vNRFSd n1vNRFSdEszJ2B0a = ((N1vNRFSd.MY3jR) this.osx7Pl0E.get(i10)).eszJ2B0a(type, annotationArr, this);
            if (n1vNRFSdEszJ2B0a != null) {
                return n1vNRFSdEszJ2B0a;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate call adapter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (mY3jR != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < iIndexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(((N1vNRFSd.MY3jR) this.osx7Pl0E.get(i11)).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.osx7Pl0E.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(((N1vNRFSd.MY3jR) this.osx7Pl0E.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public final void zPJpxWz(Class cls) {
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(cls);
        while (!arrayDeque.isEmpty()) {
            Class cls2 = (Class) arrayDeque.removeFirst();
            if (cls2.getTypeParameters().length != 0) {
                StringBuilder sb2 = new StringBuilder("Type parameters are unsupported on ");
                sb2.append(cls2.getName());
                if (cls2 != cls) {
                    sb2.append(" which is an interface of ");
                    sb2.append(cls.getName());
                }
                throw new IllegalArgumentException(sb2.toString());
            }
            Collections.addAll(arrayDeque, cls2.getInterfaces());
        }
        if (this.rjljd6i) {
            RkdvoZ rkdvoZ = LksRT6.aXYSYCVY;
            for (Method method : cls.getDeclaredMethods()) {
                if (!rkdvoZ.eLbhX59K(method) && !Modifier.isStatic(method.getModifiers()) && !method.isSynthetic()) {
                    eLbhX59K(cls, method);
                }
            }
        }
    }
}
