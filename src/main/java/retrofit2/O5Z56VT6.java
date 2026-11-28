package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.coroutines.Continuation;
import okhttp3.Call;
import okhttp3.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class O5Z56VT6 extends Qq2TyU2J {
    public final Call.Factory aXYSYCVY;
    public final GU39Hcg eLbhX59K;
    public final GMtmhHQ eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends O5Z56VT6 {
        public final boolean ivfTYNl;
        public final boolean osx7Pl0E;
        public final N1vNRFSd zDWsfFRp;

        public AAnYcst(GMtmhHQ gMtmhHQ, Call.Factory factory, GU39Hcg gU39Hcg, N1vNRFSd n1vNRFSd, boolean z10, boolean z11) {
            super(gMtmhHQ, factory, gU39Hcg);
            this.zDWsfFRp = n1vNRFSd;
            this.ivfTYNl = z10;
            this.osx7Pl0E = z11;
        }

        @Override // retrofit2.O5Z56VT6
        public Object eLbhX59K(LNd998w lNd998w, Object[] objArr) {
            LNd998w lNd998w2 = (LNd998w) this.zDWsfFRp.aXYSYCVY(lNd998w);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                if (this.osx7Pl0E) {
                    return JmXmcSi.zDWsfFRp(lNd998w2, continuation);
                }
                return this.ivfTYNl ? JmXmcSi.aXYSYCVY(lNd998w2, continuation) : JmXmcSi.eszJ2B0a(lNd998w2, continuation);
            } catch (LinkageError e10) {
                throw e10;
            } catch (ThreadDeath e11) {
                throw e11;
            } catch (VirtualMachineError e12) {
                throw e12;
            } catch (Throwable th2) {
                return JmXmcSi.ivfTYNl(th2, continuation);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends O5Z56VT6 {
        public final N1vNRFSd zDWsfFRp;

        public MY3jR(GMtmhHQ gMtmhHQ, Call.Factory factory, GU39Hcg gU39Hcg, N1vNRFSd n1vNRFSd) {
            super(gMtmhHQ, factory, gU39Hcg);
            this.zDWsfFRp = n1vNRFSd;
        }

        @Override // retrofit2.O5Z56VT6
        public Object eLbhX59K(LNd998w lNd998w, Object[] objArr) {
            return this.zDWsfFRp.aXYSYCVY(lNd998w);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends O5Z56VT6 {
        public final N1vNRFSd zDWsfFRp;

        public RFQ3AA8(GMtmhHQ gMtmhHQ, Call.Factory factory, GU39Hcg gU39Hcg, N1vNRFSd n1vNRFSd) {
            super(gMtmhHQ, factory, gU39Hcg);
            this.zDWsfFRp = n1vNRFSd;
        }

        @Override // retrofit2.O5Z56VT6
        public Object eLbhX59K(LNd998w lNd998w, Object[] objArr) {
            LNd998w lNd998w2 = (LNd998w) this.zDWsfFRp.aXYSYCVY(lNd998w);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                return JmXmcSi.eLbhX59K(lNd998w2, continuation);
            } catch (Exception e10) {
                return JmXmcSi.ivfTYNl(e10, continuation);
            }
        }
    }

    public O5Z56VT6(GMtmhHQ gMtmhHQ, Call.Factory factory, GU39Hcg gU39Hcg) {
        this.eszJ2B0a = gMtmhHQ;
        this.aXYSYCVY = factory;
        this.eLbhX59K = gU39Hcg;
    }

    public static GU39Hcg ivfTYNl(EY5bX eY5bX, Method method, Type type) {
        try {
            return eY5bX.oZ7qYn(type, method.getAnnotations());
        } catch (RuntimeException e10) {
            throw I1KGSb0S.yxejkub(method, e10, "Unable to create converter for %s", type);
        }
    }

    public static O5Z56VT6 osx7Pl0E(EY5bX eY5bX, Method method, GMtmhHQ gMtmhHQ) {
        Type genericReturnType;
        boolean z10;
        boolean z11;
        boolean zUTIfLNK0;
        boolean z12 = gMtmhHQ.q1ORKN;
        Annotation[] annotations = method.getAnnotations();
        if (z12) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type typeOsx7Pl0E = I1KGSb0S.osx7Pl0E(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (I1KGSb0S.oZ7qYn(typeOsx7Pl0E) == ZKBAd.class && (typeOsx7Pl0E instanceof ParameterizedType)) {
                typeOsx7Pl0E = I1KGSb0S.dUI84(0, (ParameterizedType) typeOsx7Pl0E);
                z10 = true;
                zUTIfLNK0 = false;
            } else {
                if (I1KGSb0S.oZ7qYn(typeOsx7Pl0E) == LNd998w.class) {
                    throw I1KGSb0S.uYRSwDm(method, "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s", I1KGSb0S.dUI84(0, (ParameterizedType) typeOsx7Pl0E));
                }
                zUTIfLNK0 = I1KGSb0S.uTIfLNK0(typeOsx7Pl0E);
                z10 = false;
            }
            genericReturnType = new I1KGSb0S.AAnYcst(null, LNd998w.class, typeOsx7Pl0E);
            annotations = RNKsLmd.eszJ2B0a(annotations);
            z11 = zUTIfLNK0;
        } else {
            genericReturnType = method.getGenericReturnType();
            z10 = false;
            z11 = false;
        }
        N1vNRFSd n1vNRFSdZDWsfFRp = zDWsfFRp(eY5bX, method, genericReturnType, annotations);
        Type typeEszJ2B0a = n1vNRFSdZDWsfFRp.eszJ2B0a();
        if (typeEszJ2B0a == Response.class) {
            throw I1KGSb0S.uYRSwDm(method, "'" + I1KGSb0S.oZ7qYn(typeEszJ2B0a).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
        if (typeEszJ2B0a == ZKBAd.class) {
            throw I1KGSb0S.uYRSwDm(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if (gMtmhHQ.zDWsfFRp.equals("HEAD") && !Void.class.equals(typeEszJ2B0a) && !I1KGSb0S.uTIfLNK0(typeEszJ2B0a)) {
            throw I1KGSb0S.uYRSwDm(method, "HEAD method must use Void or Unit as response type.", new Object[0]);
        }
        boolean z13 = z10;
        GU39Hcg gU39HcgIvfTYNl = ivfTYNl(eY5bX, method, typeEszJ2B0a);
        Call.Factory factory = eY5bX.aXYSYCVY;
        if (z12) {
            return z13 ? new RFQ3AA8(gMtmhHQ, factory, gU39HcgIvfTYNl, n1vNRFSdZDWsfFRp) : new AAnYcst(gMtmhHQ, factory, gU39HcgIvfTYNl, n1vNRFSdZDWsfFRp, false, z11);
        }
        return new MY3jR(gMtmhHQ, factory, gU39HcgIvfTYNl, n1vNRFSdZDWsfFRp);
    }

    public static N1vNRFSd zDWsfFRp(EY5bX eY5bX, Method method, Type type, Annotation[] annotationArr) {
        try {
            return eY5bX.eszJ2B0a(type, annotationArr);
        } catch (RuntimeException e10) {
            throw I1KGSb0S.yxejkub(method, e10, "Unable to create call adapter for %s", type);
        }
    }

    public abstract Object eLbhX59K(LNd998w lNd998w, Object[] objArr);

    @Override // retrofit2.Qq2TyU2J
    public final Object eszJ2B0a(Object obj, Object[] objArr) {
        return eLbhX59K(new Jg4Z0Io9(this.eszJ2B0a, obj, objArr, this.aXYSYCVY, this.eLbhX59K), objArr);
    }
}
