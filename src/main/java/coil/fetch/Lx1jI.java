package coil.fetch;

import android.net.Uri;
import android.os.NetworkOnMainThreadException;
import android.webkit.MimeTypeMap;
import coil.decode.Gyx10a;
import coil.decode.VI3TfJlk;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI implements HicDZW {
    public final azd8af.Lx1jI aXYSYCVY;
    public final Lazy eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final Lazy zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final CacheControl dUI84 = new CacheControl.Builder().noCache().noStore().build();
    public static final CacheControl oZ7qYn = new CacheControl.Builder().noCache().onlyIfCached().build();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements HicDZW.MY3jR {
        public final Lazy aXYSYCVY;
        public final boolean eLbhX59K;
        public final Lazy eszJ2B0a;

        public AAnYcst(Lazy lazy, Lazy lazy2, boolean z10) {
            this.eszJ2B0a = lazy;
            this.aXYSYCVY = lazy2;
            this.eLbhX59K = z10;
        }

        private final boolean eLbhX59K(Uri uri) {
            return Intrinsics.areEqual(uri.getScheme(), "http") || Intrinsics.areEqual(uri.getScheme(), "https");
        }

        @Override // coil.fetch.HicDZW.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public HicDZW eszJ2B0a(Uri uri, azd8af.Lx1jI lx1jI, coil.N1vNRFSd n1vNRFSd) {
            if (eLbhX59K(uri)) {
                return new Lx1jI(uri.toString(), lx1jI, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.this.eszJ2B0a(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.this.eLbhX59K(null, this);
        }
    }

    public Lx1jI(String str, azd8af.Lx1jI lx1jI, Lazy lazy, Lazy lazy2, boolean z10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = lx1jI;
        this.eLbhX59K = lazy;
        this.zDWsfFRp = lazy2;
        this.ivfTYNl = z10;
    }

    public final boolean dUI84(Request request, Response response) {
        if (this.aXYSYCVY.rjljd6i().getWriteEnabled()) {
            return !this.ivfTYNl || coil.network.AAnYcst.eLbhX59K.eLbhX59K(request, response);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(Request request, Continuation continuation) throws IOException {
        RFQ3AA8 rfq3aa8;
        Response responseExecute;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objEszJ2B0a = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            if (!coil.util.Lx1jI.rJCQt16()) {
                Call callNewCall = ((Call.Factory) this.eLbhX59K.getValue()).newCall(request);
                rfq3aa8.label = 1;
                objEszJ2B0a = coil.util.AAnYcst.eszJ2B0a(callNewCall, rfq3aa8);
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (this.aXYSYCVY.qLLw0g().getReadEnabled()) {
                    throw new NetworkOnMainThreadException();
                }
                responseExecute = FirebasePerfOkHttpClient.execute(((Call.Factory) this.eLbhX59K.getValue()).newCall(request));
            }
            if (!responseExecute.getIsSuccessful() || responseExecute.code() == 304) {
                return responseExecute;
            }
            ResponseBody responseBodyBody = responseExecute.body();
            if (responseBodyBody != null) {
                coil.util.Lx1jI.zDWsfFRp(responseBodyBody);
            }
            throw new coil.network.LNd998w(responseExecute);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objEszJ2B0a);
        responseExecute = (Response) objEszJ2B0a;
        if (responseExecute.getIsSuccessful()) {
        }
        return responseExecute;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x012d A[Catch: Exception -> 0x0140, TryCatch #0 {Exception -> 0x0140, blocks: (B:72:0x0189, B:54:0x011f, B:56:0x012d, B:58:0x013b, B:61:0x0144, B:63:0x014e, B:65:0x0156, B:67:0x016e), top: B:81:0x011f }] */
    /* JADX WARN: Code duplicated, block: B:58:0x013b A[Catch: Exception -> 0x0140, TryCatch #0 {Exception -> 0x0140, blocks: (B:72:0x0189, B:54:0x011f, B:56:0x012d, B:58:0x013b, B:61:0x0144, B:63:0x014e, B:65:0x0156, B:67:0x016e), top: B:81:0x011f }] */
    /* JADX WARN: Code duplicated, block: B:63:0x014e A[Catch: Exception -> 0x0140, TryCatch #0 {Exception -> 0x0140, blocks: (B:72:0x0189, B:54:0x011f, B:56:0x012d, B:58:0x013b, B:61:0x0144, B:63:0x014e, B:65:0x0156, B:67:0x016e), top: B:81:0x011f }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0156 A[Catch: Exception -> 0x0140, TryCatch #0 {Exception -> 0x0140, blocks: (B:72:0x0189, B:54:0x011f, B:56:0x012d, B:58:0x013b, B:61:0x0144, B:63:0x014e, B:65:0x0156, B:67:0x016e), top: B:81:0x011f }] */
    /* JADX WARN: Code duplicated, block: B:67:0x016e A[Catch: Exception -> 0x0140, TRY_LEAVE, TryCatch #0 {Exception -> 0x0140, blocks: (B:72:0x0189, B:54:0x011f, B:56:0x012d, B:58:0x013b, B:61:0x0144, B:63:0x014e, B:65:0x0156, B:67:0x016e), top: B:81:0x011f }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0184  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // coil.fetch.HicDZW
    public Object eszJ2B0a(Continuation continuation) throws Exception {
        LNd998w lNd998w;
        coil.disk.MY3jR.RFQ3AA8 rfq3aa8;
        Exception e10;
        coil.network.AAnYcst aAnYcstAXYSYCVY;
        coil.disk.MY3jR.RFQ3AA8 rfq3aa8UYRSwDm;
        coil.network.AAnYcst aAnYcst;
        Lx1jI lx1jI;
        Response response;
        ResponseBody responseBodyC1pvtY;
        Response response2;
        Exception e11;
        Object objELbhX59K;
        Lx1jI lx1jI2;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object obj = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                response2 = (Response) lNd998w.L$2;
                rfq3aa8UYRSwDm = (coil.disk.MY3jR.RFQ3AA8) lNd998w.L$1;
                lx1jI2 = (Lx1jI) lNd998w.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    Response response3 = (Response) obj;
                    ResponseBody responseBodyC1pvtY2 = coil.util.Lx1jI.c1pvtY(response3);
                    return new VVpVRy(lx1jI2.uTIfLNK0(responseBodyC1pvtY2), lx1jI2.osx7Pl0E(lx1jI2.eszJ2B0a, responseBodyC1pvtY2.get$contentType()), lx1jI2.qLLw0g(response3));
                } catch (Exception e12) {
                    e11 = e12;
                    coil.util.Lx1jI.zDWsfFRp(response2);
                    throw e11;
                }
            }
            coil.network.AAnYcst aAnYcst2 = (coil.network.AAnYcst) lNd998w.L$2;
            rfq3aa8 = (coil.disk.MY3jR.RFQ3AA8) lNd998w.L$1;
            lx1jI = (Lx1jI) lNd998w.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                aAnYcst = aAnYcst2;
                rfq3aa8UYRSwDm = rfq3aa8;
                try {
                    response = (Response) obj;
                    responseBodyC1pvtY = coil.util.Lx1jI.c1pvtY(response);
                    try {
                        rfq3aa8UYRSwDm = lx1jI.uYRSwDm(rfq3aa8UYRSwDm, aAnYcst.aXYSYCVY(), response, aAnYcst.eszJ2B0a());
                        if (rfq3aa8UYRSwDm != null) {
                            VI3TfJlk vI3TfJlkQ1ORKN = lx1jI.q1ORKN(rfq3aa8UYRSwDm);
                            String str = lx1jI.eszJ2B0a;
                            coil.network.MY3jR mY3jRZPJpxWz = lx1jI.zPJpxWz(rfq3aa8UYRSwDm);
                            return new VVpVRy(vI3TfJlkQ1ORKN, lx1jI.osx7Pl0E(str, mY3jRZPJpxWz != null ? mY3jRZPJpxWz.aXYSYCVY() : null), coil.decode.XbU7b.NETWORK);
                        }
                        if (responseBodyC1pvtY.get$contentLength() > 0) {
                            return new VVpVRy(lx1jI.uTIfLNK0(responseBodyC1pvtY), lx1jI.osx7Pl0E(lx1jI.eszJ2B0a, responseBodyC1pvtY.get$contentType()), lx1jI.qLLw0g(response));
                        }
                        coil.util.Lx1jI.zDWsfFRp(response);
                        Request requestOZ7qYn = lx1jI.oZ7qYn();
                        lNd998w.L$0 = lx1jI;
                        lNd998w.L$1 = rfq3aa8UYRSwDm;
                        lNd998w.L$2 = response;
                        lNd998w.label = 2;
                        objELbhX59K = lx1jI.eLbhX59K(requestOZ7qYn, lNd998w);
                        if (objELbhX59K != coroutine_suspended) {
                            response2 = response;
                            obj = objELbhX59K;
                            lx1jI2 = lx1jI;
                            Response response4 = (Response) obj;
                            ResponseBody responseBodyC1pvtY3 = coil.util.Lx1jI.c1pvtY(response4);
                            return new VVpVRy(lx1jI2.uTIfLNK0(responseBodyC1pvtY3), lx1jI2.osx7Pl0E(lx1jI2.eszJ2B0a, responseBodyC1pvtY3.get$contentType()), lx1jI2.qLLw0g(response4));
                        }
                        return coroutine_suspended;
                    } catch (Exception e13) {
                        response2 = response;
                        e11 = e13;
                        coil.util.Lx1jI.zDWsfFRp(response2);
                        throw e11;
                    }
                } catch (Exception e14) {
                    e10 = e14;
                    rfq3aa8 = rfq3aa8UYRSwDm;
                    if (rfq3aa8 != null) {
                        coil.util.Lx1jI.zDWsfFRp(rfq3aa8);
                    }
                    throw e10;
                }
            } catch (Exception e15) {
                e10 = e15;
                if (rfq3aa8 != null) {
                    coil.util.Lx1jI.zDWsfFRp(rfq3aa8);
                }
                throw e10;
            }
        }
        ResultKt.throwOnFailure(obj);
        coil.disk.MY3jR.RFQ3AA8 rfq3aa8Rjljd6i = rjljd6i();
        try {
            if (rfq3aa8Rjljd6i != null) {
                Long lZDWsfFRp = ivfTYNl().yxejkub(rfq3aa8Rjljd6i.eLbhX59K()).zDWsfFRp();
                if (lZDWsfFRp != null && lZDWsfFRp.longValue() == 0) {
                    return new VVpVRy(q1ORKN(rfq3aa8Rjljd6i), osx7Pl0E(this.eszJ2B0a, null), coil.decode.XbU7b.DISK);
                }
                if (!this.ivfTYNl) {
                    VI3TfJlk vI3TfJlkQ1ORKN2 = q1ORKN(rfq3aa8Rjljd6i);
                    String str2 = this.eszJ2B0a;
                    coil.network.MY3jR mY3jRZPJpxWz2 = zPJpxWz(rfq3aa8Rjljd6i);
                    return new VVpVRy(vI3TfJlkQ1ORKN2, osx7Pl0E(str2, mY3jRZPJpxWz2 != null ? mY3jRZPJpxWz2.aXYSYCVY() : null), coil.decode.XbU7b.DISK);
                }
                aAnYcstAXYSYCVY = new coil.network.AAnYcst.C0808AAnYcst(oZ7qYn(), zPJpxWz(rfq3aa8Rjljd6i)).aXYSYCVY();
                if (aAnYcstAXYSYCVY.aXYSYCVY() == null && aAnYcstAXYSYCVY.eszJ2B0a() != null) {
                    return new VVpVRy(q1ORKN(rfq3aa8Rjljd6i), osx7Pl0E(this.eszJ2B0a, aAnYcstAXYSYCVY.eszJ2B0a().aXYSYCVY()), coil.decode.XbU7b.DISK);
                }
            } else {
                aAnYcstAXYSYCVY = new coil.network.AAnYcst.C0808AAnYcst(oZ7qYn(), null).aXYSYCVY();
            }
            Request requestAXYSYCVY = aAnYcstAXYSYCVY.aXYSYCVY();
            Intrinsics.checkNotNull(requestAXYSYCVY);
            lNd998w.L$0 = this;
            lNd998w.L$1 = rfq3aa8Rjljd6i;
            lNd998w.L$2 = aAnYcstAXYSYCVY;
            lNd998w.label = 1;
            Object objELbhX59K2 = eLbhX59K(requestAXYSYCVY, lNd998w);
            if (objELbhX59K2 != coroutine_suspended) {
                coil.network.AAnYcst aAnYcst3 = aAnYcstAXYSYCVY;
                rfq3aa8UYRSwDm = rfq3aa8Rjljd6i;
                obj = objELbhX59K2;
                aAnYcst = aAnYcst3;
                lx1jI = this;
                response = (Response) obj;
                responseBodyC1pvtY = coil.util.Lx1jI.c1pvtY(response);
                rfq3aa8UYRSwDm = lx1jI.uYRSwDm(rfq3aa8UYRSwDm, aAnYcst.aXYSYCVY(), response, aAnYcst.eszJ2B0a());
                if (rfq3aa8UYRSwDm != null) {
                    VI3TfJlk vI3TfJlkQ1ORKN3 = lx1jI.q1ORKN(rfq3aa8UYRSwDm);
                    String str3 = lx1jI.eszJ2B0a;
                    coil.network.MY3jR mY3jRZPJpxWz3 = lx1jI.zPJpxWz(rfq3aa8UYRSwDm);
                    return new VVpVRy(vI3TfJlkQ1ORKN3, lx1jI.osx7Pl0E(str3, mY3jRZPJpxWz3 != null ? mY3jRZPJpxWz3.aXYSYCVY() : null), coil.decode.XbU7b.NETWORK);
                }
                if (responseBodyC1pvtY.get$contentLength() > 0) {
                    return new VVpVRy(lx1jI.uTIfLNK0(responseBodyC1pvtY), lx1jI.osx7Pl0E(lx1jI.eszJ2B0a, responseBodyC1pvtY.get$contentType()), lx1jI.qLLw0g(response));
                }
                coil.util.Lx1jI.zDWsfFRp(response);
                Request requestOZ7qYn2 = lx1jI.oZ7qYn();
                lNd998w.L$0 = lx1jI;
                lNd998w.L$1 = rfq3aa8UYRSwDm;
                lNd998w.L$2 = response;
                lNd998w.label = 2;
                objELbhX59K = lx1jI.eLbhX59K(requestOZ7qYn2, lNd998w);
                if (objELbhX59K != coroutine_suspended) {
                    response2 = response;
                    obj = objELbhX59K;
                    lx1jI2 = lx1jI;
                    Response response5 = (Response) obj;
                    ResponseBody responseBodyC1pvtY4 = coil.util.Lx1jI.c1pvtY(response5);
                    return new VVpVRy(lx1jI2.uTIfLNK0(responseBodyC1pvtY4), lx1jI2.osx7Pl0E(lx1jI2.eszJ2B0a, responseBodyC1pvtY4.get$contentType()), lx1jI2.qLLw0g(response5));
                }
            }
            return coroutine_suspended;
        } catch (Exception e16) {
            rfq3aa8 = rfq3aa8Rjljd6i;
            e10 = e16;
            if (rfq3aa8 != null) {
                coil.util.Lx1jI.zDWsfFRp(rfq3aa8);
            }
            throw e10;
        }
    }

    public final p090cr.Bv3FS ivfTYNl() {
        Object value = this.zDWsfFRp.getValue();
        Intrinsics.checkNotNull(value);
        return ((coil.disk.MY3jR) value).mTWLV();
    }

    public final Request oZ7qYn() {
        Request.Builder builderHeaders = new Request.Builder().url(this.eszJ2B0a).headers(this.aXYSYCVY.zPJpxWz());
        for (Map.Entry entry : this.aXYSYCVY.mTWLV().eszJ2B0a().entrySet()) {
            Object key = entry.getKey();
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            builderHeaders.tag((Class<? super Object>) key, entry.getValue());
        }
        boolean readEnabled = this.aXYSYCVY.rjljd6i().getReadEnabled();
        boolean readEnabled2 = this.aXYSYCVY.qLLw0g().getReadEnabled();
        if (!readEnabled2 && readEnabled) {
            builderHeaders.cacheControl(CacheControl.FORCE_CACHE);
        } else if (!readEnabled2 || readEnabled) {
            if (!readEnabled2 && !readEnabled) {
                builderHeaders.cacheControl(oZ7qYn);
            }
        } else if (this.aXYSYCVY.rjljd6i().getWriteEnabled()) {
            builderHeaders.cacheControl(CacheControl.FORCE_NETWORK);
        } else {
            builderHeaders.cacheControl(dUI84);
        }
        return builderHeaders.build();
    }

    public final String osx7Pl0E(String str, MediaType mediaType) {
        String strZPJpxWz;
        String string = mediaType != null ? mediaType.toString() : null;
        if ((string == null || StringsKt.startsWith$default(string, "text/plain", false, 2, (Object) null)) && (strZPJpxWz = coil.util.Lx1jI.zPJpxWz(MimeTypeMap.getSingleton(), str)) != null) {
            return strZPJpxWz;
        }
        if (string != null) {
            return StringsKt.substringBefore$default(string, ';', (String) null, 2, (Object) null);
        }
        return null;
    }

    public final VI3TfJlk q1ORKN(coil.disk.MY3jR.RFQ3AA8 rfq3aa8) {
        return Gyx10a.eLbhX59K(rfq3aa8.getData(), ivfTYNl(), zDWsfFRp(), rfq3aa8);
    }

    public final coil.decode.XbU7b qLLw0g(Response response) {
        return response.networkResponse() != null ? coil.decode.XbU7b.NETWORK : coil.decode.XbU7b.DISK;
    }

    public final coil.disk.MY3jR.RFQ3AA8 rjljd6i() {
        coil.disk.MY3jR mY3jR;
        if (!this.aXYSYCVY.rjljd6i().getReadEnabled() || (mY3jR = (coil.disk.MY3jR) this.zDWsfFRp.getValue()) == null) {
            return null;
        }
        return mY3jR.jAM6dcNA(zDWsfFRp());
    }

    public final VI3TfJlk uTIfLNK0(ResponseBody responseBody) {
        return Gyx10a.eszJ2B0a(responseBody.getBodySource(), this.aXYSYCVY.dUI84());
    }

    public final coil.disk.MY3jR.RFQ3AA8 uYRSwDm(coil.disk.MY3jR.RFQ3AA8 rfq3aa8, Request request, Response response, coil.network.MY3jR mY3jR) {
        coil.disk.MY3jR.AAnYcst aAnYcstRJCQt16;
        Throwable th2;
        Unit unit;
        Long lValueOf;
        Unit unit2;
        Throwable th3 = null;
        if (!dUI84(request, response)) {
            if (rfq3aa8 != null) {
                coil.util.Lx1jI.zDWsfFRp(rfq3aa8);
            }
            return null;
        }
        if (rfq3aa8 != null) {
            aAnYcstRJCQt16 = rfq3aa8.myMyVU();
        } else {
            coil.disk.MY3jR mY3jR2 = (coil.disk.MY3jR) this.zDWsfFRp.getValue();
            aAnYcstRJCQt16 = mY3jR2 != null ? mY3jR2.rJCQt16(zDWsfFRp()) : null;
        }
        try {
            if (aAnYcstRJCQt16 == null) {
                return null;
            }
            try {
                if (response.code() != 304 || mY3jR == null) {
                    p090cr.XbU7b xbU7bAXYSYCVY = ZKBAd.aXYSYCVY(ivfTYNl().oyaOvpOs(aAnYcstRJCQt16.eLbhX59K(), false));
                    try {
                        new coil.network.MY3jR(response).dUI84(xbU7bAXYSYCVY);
                        unit = Unit.INSTANCE;
                        if (xbU7bAXYSYCVY != null) {
                            try {
                                xbU7bAXYSYCVY.close();
                            } catch (Throwable th4) {
                                th2 = th4;
                            }
                        }
                        th2 = null;
                    } catch (Throwable th5) {
                        if (xbU7bAXYSYCVY != null) {
                            try {
                                xbU7bAXYSYCVY.close();
                            } catch (Throwable th6) {
                                ExceptionsKt.addSuppressed(th5, th6);
                            }
                        }
                        th2 = th5;
                        unit = null;
                    }
                    if (th2 != null) {
                        throw th2;
                    }
                    Intrinsics.checkNotNull(unit);
                    p090cr.XbU7b xbU7bAXYSYCVY2 = ZKBAd.aXYSYCVY(ivfTYNl().oyaOvpOs(aAnYcstRJCQt16.getData(), false));
                    try {
                        ResponseBody responseBodyBody = response.body();
                        Intrinsics.checkNotNull(responseBodyBody);
                        lValueOf = Long.valueOf(responseBodyBody.getBodySource().lfkSI(xbU7bAXYSYCVY2));
                        if (xbU7bAXYSYCVY2 != null) {
                            try {
                                xbU7bAXYSYCVY2.close();
                            } catch (Throwable th7) {
                                th3 = th7;
                            }
                        }
                    } catch (Throwable th8) {
                        if (xbU7bAXYSYCVY2 != null) {
                            try {
                                xbU7bAXYSYCVY2.close();
                            } catch (Throwable th9) {
                                ExceptionsKt.addSuppressed(th8, th9);
                            }
                        }
                        th3 = th8;
                        lValueOf = null;
                    }
                    if (th3 != null) {
                        throw th3;
                    }
                    Intrinsics.checkNotNull(lValueOf);
                } else {
                    Response responseBuild = response.newBuilder().headers(coil.network.AAnYcst.eLbhX59K.eszJ2B0a(mY3jR.zDWsfFRp(), response.headers())).build();
                    p090cr.XbU7b xbU7bAXYSYCVY3 = ZKBAd.aXYSYCVY(ivfTYNl().oyaOvpOs(aAnYcstRJCQt16.eLbhX59K(), false));
                    try {
                        new coil.network.MY3jR(responseBuild).dUI84(xbU7bAXYSYCVY3);
                        unit2 = Unit.INSTANCE;
                        if (xbU7bAXYSYCVY3 != null) {
                            try {
                                xbU7bAXYSYCVY3.close();
                            } catch (Throwable th10) {
                                th3 = th10;
                            }
                        }
                    } catch (Throwable th11) {
                        if (xbU7bAXYSYCVY3 != null) {
                            try {
                                xbU7bAXYSYCVY3.close();
                            } catch (Throwable th12) {
                                ExceptionsKt.addSuppressed(th11, th12);
                            }
                        }
                        th3 = th11;
                        unit2 = null;
                    }
                    if (th3 != null) {
                        throw th3;
                    }
                    Intrinsics.checkNotNull(unit2);
                }
                coil.disk.MY3jR.RFQ3AA8 rfq3aa8EszJ2B0a = aAnYcstRJCQt16.eszJ2B0a();
                coil.util.Lx1jI.zDWsfFRp(response);
                return rfq3aa8EszJ2B0a;
            } catch (Exception e10) {
                coil.util.Lx1jI.eszJ2B0a(aAnYcstRJCQt16);
                throw e10;
            }
        } catch (Throwable th13) {
            coil.util.Lx1jI.zDWsfFRp(response);
            throw th13;
        }
    }

    public final String zDWsfFRp() {
        String strOZ7qYn = this.aXYSYCVY.oZ7qYn();
        return strOZ7qYn == null ? this.eszJ2B0a : strOZ7qYn;
    }

    public final coil.network.MY3jR zPJpxWz(coil.disk.MY3jR.RFQ3AA8 rfq3aa8) throws Throwable {
        Throwable th2;
        coil.network.MY3jR mY3jR;
        try {
            p090cr.W7Cnq5 w7Cnq5ELbhX59K = ZKBAd.eLbhX59K(ivfTYNl().n84TFkA9(rfq3aa8.eLbhX59K()));
            try {
                mY3jR = new coil.network.MY3jR(w7Cnq5ELbhX59K);
                if (w7Cnq5ELbhX59K != null) {
                    try {
                        w7Cnq5ELbhX59K.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
                th2 = null;
            } catch (Throwable th4) {
                if (w7Cnq5ELbhX59K != null) {
                    try {
                        w7Cnq5ELbhX59K.close();
                    } catch (Throwable th5) {
                        ExceptionsKt.addSuppressed(th4, th5);
                    }
                }
                th2 = th4;
                mY3jR = null;
            }
            if (th2 != null) {
                throw th2;
            }
            Intrinsics.checkNotNull(mY3jR);
            return mY3jR;
        } catch (IOException unused) {
            return null;
        }
    }
}
