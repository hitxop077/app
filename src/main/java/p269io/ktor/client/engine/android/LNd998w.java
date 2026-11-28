package p269io.ktor.client.engine.android;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p269io.ktor.client.engine.GU39Hcg;
import p269io.ktor.client.engine.NUIvmoc;
import p269io.ktor.client.engine.XbU7b;
import p269io.ktor.client.plugins.ZKBAd;
import p317ka.N1vNRFSd;
import p409na.Gyx10a;
import p409na.IMpOqqn;
import p409na.JmXmcSi;
import p409na.PGzD6265;
import p409na.U080F;
import p469pa.RFQ3AA8;
import p590ta.GMTDate;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w extends XbU7b {
    public final Set fdmP9GD;
    public final GU39Hcg xINpNt2d;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.fuOP47Cb(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(GU39Hcg config) {
        super("ktor-android");
        Intrinsics.checkNotNullParameter(config, "config");
        this.xINpNt2d = config;
        this.fdmP9GD = SetsKt.setOf((Object[]) new GU39Hcg[]{ZKBAd.eszJ2B0a, p286ja.MY3jR.eszJ2B0a});
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0069  */
    public static final p317ka.GU39Hcg q1ORKN(CoroutineContext coroutineContext, N1vNRFSd n1vNRFSd, RFQ3AA8 rfq3aa8, GMTDate gMTDate, HttpURLConnection current) throws IOException {
        String lowerCase;
        Intrinsics.checkNotNullParameter(current, "current");
        int responseCode = current.getResponseCode();
        String responseMessage = current.getResponseMessage();
        PGzD6265 pGzD6265 = responseMessage != null ? new PGzD6265(responseCode, responseMessage) : PGzD6265.gmzPK.eszJ2B0a(responseCode);
        p269io.ktor.utils.io.LNd998w lNd998wEszJ2B0a = HicDZW.eszJ2B0a(current, responseCode, coroutineContext);
        Map<String, List<String>> headerFields = current.getHeaderFields();
        Intrinsics.checkNotNullExpressionValue(headerFields, "getHeaderFields(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(headerFields.size()));
        Iterator<T> it2 = headerFields.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String str = (String) entry.getKey();
            if (str != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                lowerCase = str.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null) {
                    lowerCase = "";
                }
            } else {
                lowerCase = "";
            }
            linkedHashMap.put(lowerCase, entry.getValue());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (!StringsKt.isBlank((CharSequence) entry2.getKey())) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        IMpOqqn iMpOqqnEszJ2B0a = IMpOqqn.zDWsfFRp.eszJ2B0a();
        Gyx10a gyx10a = new Gyx10a(linkedHashMap2);
        android.support.v4.media.MY3jR.eszJ2B0a(n1vNRFSd.eszJ2B0a().osx7Pl0E(p317ka.XbU7b.eszJ2B0a()));
        return new p317ka.GU39Hcg(pGzD6265, gMTDate, gyx10a, iMpOqqnEszJ2B0a, lNd998wEszJ2B0a, coroutineContext);
    }

    public static final Unit qLLw0g(HttpURLConnection httpURLConnection, String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        httpURLConnection.addRequestProperty(key, value);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0194 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // p269io.ktor.client.engine.AAnYcst
    public Object fuOP47Cb(N1vNRFSd n1vNRFSd, Continuation continuation) throws IOException {
        MY3jR mY3jR;
        final N1vNRFSd n1vNRFSd2;
        Object objELbhX59K;
        final CoroutineContext coroutineContext;
        final GMTDate gMTDateAXYSYCVY;
        final RFQ3AA8 rfq3aa8AXYSYCVY;
        final HttpURLConnection httpURLConnectionUYRSwDm;
        GMTDate gMTDate;
        HttpURLConnection httpURLConnection;
        RFQ3AA8 rfq3aa8;
        N1vNRFSd n1vNRFSd3;
        Object objIvfTYNl;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            n1vNRFSd2 = n1vNRFSd;
            mY3jR.L$0 = n1vNRFSd2;
            mY3jR.label = 1;
            objELbhX59K = NUIvmoc.eLbhX59K(mY3jR);
            if (objELbhX59K != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            N1vNRFSd n1vNRFSd4 = (N1vNRFSd) mY3jR.L$0;
            ResultKt.throwOnFailure(obj);
            objELbhX59K = obj;
            n1vNRFSd2 = n1vNRFSd4;
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            httpURLConnection = (HttpURLConnection) mY3jR.L$4;
            rfq3aa8 = (RFQ3AA8) mY3jR.L$3;
            gMTDate = (GMTDate) mY3jR.L$2;
            coroutineContext = (CoroutineContext) mY3jR.L$1;
            n1vNRFSd3 = (N1vNRFSd) mY3jR.L$0;
            ResultKt.throwOnFailure(obj);
        }
        rfq3aa8AXYSYCVY = rfq3aa8;
        n1vNRFSd2 = n1vNRFSd3;
        httpURLConnectionUYRSwDm = httpURLConnection;
        gMTDateAXYSYCVY = gMTDate;
        Function1 function1 = new Function1() { // from class: io.ktor.client.engine.android.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return LNd998w.q1ORKN(coroutineContext, n1vNRFSd2, rfq3aa8AXYSYCVY, gMTDateAXYSYCVY, (HttpURLConnection) obj2);
            }
        };
        mY3jR.L$0 = null;
        mY3jR.L$1 = null;
        mY3jR.L$2 = null;
        mY3jR.L$3 = null;
        mY3jR.L$4 = null;
        mY3jR.label = 3;
        objIvfTYNl = HicDZW.ivfTYNl(httpURLConnectionUYRSwDm, n1vNRFSd2, function1, mY3jR);
        if (objIvfTYNl == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objIvfTYNl;
        coroutineContext = (CoroutineContext) objELbhX59K;
        gMTDateAXYSYCVY = p590ta.MY3jR.aXYSYCVY(null, 1, null);
        String urlString = n1vNRFSd2.oZ7qYn().getUrlString();
        rfq3aa8AXYSYCVY = n1vNRFSd2.aXYSYCVY();
        U080F u080fIvfTYNl = n1vNRFSd2.ivfTYNl();
        JmXmcSi jmXmcSi = JmXmcSi.eszJ2B0a;
        String str = u080fIvfTYNl.get(jmXmcSi.osx7Pl0E());
        Long lBoxLong = str != null ? Boxing.boxLong(Long.parseLong(str)) : rfq3aa8AXYSYCVY.eszJ2B0a();
        httpURLConnectionUYRSwDm = uYRSwDm(urlString);
        httpURLConnectionUYRSwDm.setConnectTimeout(getConfig().ivfTYNl());
        httpURLConnectionUYRSwDm.setReadTimeout(getConfig().dUI84());
        HicDZW.zDWsfFRp(httpURLConnectionUYRSwDm, n1vNRFSd2);
        if (httpURLConnectionUYRSwDm instanceof HttpsURLConnection) {
            getConfig().oZ7qYn().invoke(httpURLConnectionUYRSwDm);
        }
        httpURLConnectionUYRSwDm.setRequestMethod(n1vNRFSd2.osx7Pl0E().rjljd6i());
        httpURLConnectionUYRSwDm.setUseCaches(false);
        httpURLConnectionUYRSwDm.setInstanceFollowRedirects(false);
        NUIvmoc.zDWsfFRp(n1vNRFSd2.ivfTYNl(), rfq3aa8AXYSYCVY, new Function2() { // from class: io.ktor.client.engine.android.AAnYcst
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return LNd998w.qLLw0g(httpURLConnectionUYRSwDm, (String) obj2, (String) obj3);
            }
        });
        getConfig().osx7Pl0E().invoke(httpURLConnectionUYRSwDm);
        if (N1vNRFSd.eszJ2B0a.contains(n1vNRFSd2.osx7Pl0E())) {
            if (!p469pa.LNd998w.eszJ2B0a(rfq3aa8AXYSYCVY)) {
                throw new IllegalStateException(("Request of type " + n1vNRFSd2.osx7Pl0E() + " couldn't send a body with the [Android] engine.").toString());
            }
            Function1 function2 = new Function1() { // from class: io.ktor.client.engine.android.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LNd998w.q1ORKN(coroutineContext, n1vNRFSd2, rfq3aa8AXYSYCVY, gMTDateAXYSYCVY, (HttpURLConnection) obj2);
                }
            };
            mY3jR.L$0 = null;
            mY3jR.L$1 = null;
            mY3jR.L$2 = null;
            mY3jR.L$3 = null;
            mY3jR.L$4 = null;
            mY3jR.label = 3;
            objIvfTYNl = HicDZW.ivfTYNl(httpURLConnectionUYRSwDm, n1vNRFSd2, function2, mY3jR);
            if (objIvfTYNl == coroutine_suspended) {
                return objIvfTYNl;
            }
        } else {
            if (lBoxLong == null && httpURLConnectionUYRSwDm.getRequestProperty(jmXmcSi.mTWLV()) == null) {
                httpURLConnectionUYRSwDm.addRequestProperty(jmXmcSi.mTWLV(), "chunked");
            }
            if (lBoxLong != null) {
                httpURLConnectionUYRSwDm.setFixedLengthStreamingMode(lBoxLong.longValue());
            } else {
                httpURLConnectionUYRSwDm.setChunkedStreamingMode(0);
            }
            httpURLConnectionUYRSwDm.setDoOutput(true);
            OutputStream outputStream = httpURLConnectionUYRSwDm.getOutputStream();
            Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
            mY3jR.L$0 = n1vNRFSd2;
            mY3jR.L$1 = coroutineContext;
            mY3jR.L$2 = gMTDateAXYSYCVY;
            mY3jR.L$3 = rfq3aa8AXYSYCVY;
            mY3jR.L$4 = httpURLConnectionUYRSwDm;
            mY3jR.label = 2;
            if (N1vNRFSd.aXYSYCVY(rfq3aa8AXYSYCVY, outputStream, coroutineContext, mY3jR) != coroutine_suspended) {
                gMTDate = gMTDateAXYSYCVY;
                httpURLConnection = httpURLConnectionUYRSwDm;
                rfq3aa8 = rfq3aa8AXYSYCVY;
                n1vNRFSd3 = n1vNRFSd2;
                rfq3aa8AXYSYCVY = rfq3aa8;
                n1vNRFSd2 = n1vNRFSd3;
                httpURLConnectionUYRSwDm = httpURLConnection;
                gMTDateAXYSYCVY = gMTDate;
                Function1 function3 = new Function1() { // from class: io.ktor.client.engine.android.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LNd998w.q1ORKN(coroutineContext, n1vNRFSd2, rfq3aa8AXYSYCVY, gMTDateAXYSYCVY, (HttpURLConnection) obj2);
                    }
                };
                mY3jR.L$0 = null;
                mY3jR.L$1 = null;
                mY3jR.L$2 = null;
                mY3jR.L$3 = null;
                mY3jR.L$4 = null;
                mY3jR.label = 3;
                objIvfTYNl = HicDZW.ivfTYNl(httpURLConnectionUYRSwDm, n1vNRFSd2, function3, mY3jR);
                if (objIvfTYNl == coroutine_suspended) {
                    return objIvfTYNl;
                }
            }
        }
        return coroutine_suspended;
    }

    @Override // p269io.ktor.client.engine.XbU7b, p269io.ktor.client.engine.AAnYcst
    public Set kwniG() {
        return this.fdmP9GD;
    }

    @Override // p269io.ktor.client.engine.AAnYcst
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public GU39Hcg getConfig() {
        return this.xINpNt2d;
    }

    public final HttpURLConnection uYRSwDm(String str) {
        URLConnection uRLConnection;
        URL url = new URL(str);
        Proxy proxyAXYSYCVY = getConfig().aXYSYCVY();
        if (proxyAXYSYCVY == null || (uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection(proxyAXYSYCVY))) == null) {
            uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
            Intrinsics.checkNotNullExpressionValue(uRLConnection, "openConnection(...)");
        }
        return (HttpURLConnection) uRLConnection;
    }
}
