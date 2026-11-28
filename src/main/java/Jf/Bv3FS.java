package Jf;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.network.sse.PaytmSseClient;
import com.paytm.network.sse.PaytmSseConnection;
import com.paytm.network.sse.PaytmSseConnectionListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Bv3FS {
    public static String dUI84;
    public static final Executor ivfTYNl;
    public static final int jAM6dcNA;
    public static Context mTWLV;
    public static String oZ7qYn;
    public static final Object osx7Pl0E;
    public static boolean q1ORKN;
    public static int qLLw0g;
    public static Function3 rJCQt16;
    public static Jg4Z0Io9 rjljd6i;
    public static Jf.AAnYcst uTIfLNK0;
    public static final List uYRSwDm;
    public static AXWzg4r yxejkub;
    public static final Executor zDWsfFRp;
    public static PaytmSseConnection zPJpxWz;
    public static final Bv3FS eszJ2B0a = new Bv3FS();
    public static final Handler aXYSYCVY = new Handler(Looper.getMainLooper());
    public static Function1 eLbhX59K = new Function1() { // from class: Jf.LNd998w
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Bv3FS.nyeBEo((Function0) obj);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmSseConnectionListener {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ String eszJ2B0a;

        public AAnYcst(String str, int i10) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = i10;
        }

        @Override // com.paytm.network.sse.PaytmSseConnectionListener
        public void onClosed() {
            Gyx10a.aXYSYCVY(this.eszJ2B0a, "SSE socket closed by server.");
            Object obj = Bv3FS.osx7Pl0E;
            int i10 = this.aXYSYCVY;
            synchronized (obj) {
                try {
                    if (Bv3FS.qLLw0g == i10) {
                        Bv3FS.zPJpxWz = null;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.paytm.network.sse.PaytmSseConnectionListener
        public void onEvent(String str, String str2, byte[] data) {
            Intrinsics.checkNotNullParameter(data, "data");
            String str3 = new String(data, Charsets.UTF_8);
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            String strF4bPf = bv3FS.f4bPf(str2, str3);
            if (strF4bPf != null) {
                int iHashCode = strF4bPf.hashCode();
                if (iHashCode != -1857640538) {
                    if (iHashCode != -808719903) {
                        if (iHashCode == 3154575 && strF4bPf.equals("full")) {
                            Gyx10a.aXYSYCVY(this.eszJ2B0a, "Server sent SSE full payment screen (" + data.length + " bytes).");
                            bv3FS.egsKh(this.aXYSYCVY, this.eszJ2B0a, new MY3jR.C0094MY3jR(str3));
                            return;
                        }
                    } else if (strF4bPf.equals("received")) {
                        Gyx10a.aXYSYCVY(this.eszJ2B0a, "Server sent SSE transport-ready (received).");
                        bv3FS.ceTXybVl(this.aXYSYCVY, this.eszJ2B0a);
                        return;
                    }
                } else if (strF4bPf.equals("summary")) {
                    Gyx10a.aXYSYCVY(this.eszJ2B0a, "Server sent SSE summary (" + data.length + " bytes).");
                    bv3FS.egsKh(this.aXYSYCVY, this.eszJ2B0a, new MY3jR.RFQ3AA8(str3));
                    return;
                }
            }
            String str4 = this.eszJ2B0a;
            if (str2 == null) {
                str2 = SDKConstants.UNKNOWN;
            }
            Gyx10a.aXYSYCVY(str4, "Ignoring SSE event \"" + str2 + "\" (" + data.length + " bytes).");
        }

        @Override // com.paytm.network.sse.PaytmSseConnectionListener
        public void onOpen() {
            Gyx10a.aXYSYCVY(this.eszJ2B0a, "SSE socket opened.");
            UjGBKKw.sMxPLer(this.eszJ2B0a);
        }

        @Override // com.paytm.network.sse.PaytmSseConnectionListener
        public void onError(boolean z10, Throwable cause, Integer num) {
            String str;
            String str2;
            Intrinsics.checkNotNullParameter(cause, "cause");
            if (num != null) {
                str = " HTTP " + num.intValue();
            } else {
                str = null;
            }
            if (str == null) {
                str = pdEt.JXLAWnrOPDoM;
            }
            String str3 = this.eszJ2B0a;
            if (z10) {
                String message = cause.getMessage();
                if (message == null) {
                    message = SDKConstants.UNKNOWN;
                }
                str2 = "SSE had a temporary error" + str + " (" + message + ") — may retry.";
            } else {
                String message2 = cause.getMessage();
                if (message2 == null) {
                    message2 = SDKConstants.UNKNOWN;
                }
                str2 = "SSE failed" + str + " (" + message2 + ").";
            }
            Gyx10a.aXYSYCVY(str3, str2);
            if (num != null && Je.GU39Hcg.n84TFkA9(num.intValue())) {
                Bv3FS.eszJ2B0a.eTQUrp(this.eszJ2B0a, num.intValue());
                Object obj = Bv3FS.osx7Pl0E;
                int i10 = this.aXYSYCVY;
                synchronized (obj) {
                    try {
                        if (Bv3FS.qLLw0g == i10) {
                            Bv3FS.zPJpxWz = null;
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            }
            if (z10) {
                return;
            }
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            String str4 = this.eszJ2B0a;
            String message3 = cause.getMessage();
            if (message3 == null) {
                message3 = "sse_error";
            }
            bv3FS.fk0tr(str4, message3, false);
            Object obj2 = Bv3FS.osx7Pl0E;
            int i11 = this.aXYSYCVY;
            synchronized (obj2) {
                try {
                    if (Bv3FS.qLLw0g == i11) {
                        Bv3FS.zPJpxWz = null;
                    }
                    Unit unit2 = Unit.INSTANCE;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements MY3jR {
            public static final AAnYcst eszJ2B0a = new AAnYcst();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof AAnYcst);
            }

            public int hashCode() {
                return 458840923;
            }

            public String toString() {
                return "Received";
            }
        }

        /* JADX INFO: renamed from: Jf.Bv3FS$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0094MY3jR implements MY3jR {
            public final String eszJ2B0a;

            public C0094MY3jR(String rawJson) {
                Intrinsics.checkNotNullParameter(rawJson, "rawJson");
                this.eszJ2B0a = rawJson;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0094MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((C0094MY3jR) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "Full(rawJson=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements MY3jR {
            public final String eszJ2B0a;

            public RFQ3AA8(String rawJson) {
                Intrinsics.checkNotNullParameter(rawJson, "rawJson");
                this.eszJ2B0a = rawJson;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "Summary(rawJson=" + this.eszJ2B0a + ")";
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements O0DWnU {
        public final /* synthetic */ Context eszJ2B0a;

        public RFQ3AA8(Context context) {
            this.eszJ2B0a = context;
        }

        @Override // Jf.O0DWnU
        public void aXYSYCVY(String str) {
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            Context applicationContext = this.eszJ2B0a.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            bv3FS.aNB31q(applicationContext, str);
        }

        @Override // Jf.O0DWnU
        public void eszJ2B0a(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Bv3FS.eszJ2B0a.sVizei(reason);
        }
    }

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: Jf.N1vNRFSd
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return Bv3FS.mK94T(runnable);
            }
        });
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        zDWsfFRp = executorServiceNewSingleThreadExecutor;
        ExecutorService executorServiceNewSingleThreadExecutor2 = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: Jf.XbU7b
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return Bv3FS.m7KrVcu(runnable);
            }
        });
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor2, "newSingleThreadExecutor(...)");
        ivfTYNl = executorServiceNewSingleThreadExecutor2;
        osx7Pl0E = new Object();
        uYRSwDm = new ArrayList();
        rJCQt16 = new Function3() { // from class: Jf.W7Cnq5
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Bv3FS.sMxPLer((String) obj, (Map) obj2, ((Integer) obj3).intValue());
            }
        };
        jAM6dcNA = 8;
    }

    public static final void fIz14cTt(Ref.ObjectRef objectRef, Ref.IntRef intRef, String str, Map map, String str2) {
        Object objM429constructorimpl;
        Bv3FS bv3FS = eszJ2B0a;
        bv3FS.bsO5Vo((PaytmSseConnection) objectRef.element);
        Object obj = osx7Pl0E;
        synchronized (obj) {
            if (qLLw0g != intRef.element) {
                return;
            }
            Unit unit = Unit.INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                Object objInvoke = rJCQt16.invoke(str, map, Integer.valueOf(VI3TfJlk.zPJpxWz()));
                PaytmSseConnection paytmSseConnection = (PaytmSseConnection) objInvoke;
                paytmSseConnection.setDeliveryExecutor(zDWsfFRp);
                paytmSseConnection.setConnectionListener(bv3FS.c1pvtY(intRef.element, str2));
                paytmSseConnection.openConnection();
                synchronized (obj) {
                    try {
                        if (qLLw0g == intRef.element) {
                            zPJpxWz = paytmSseConnection;
                        } else {
                            bv3FS.bsO5Vo(paytmSseConnection);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                objM429constructorimpl = Result.m429constructorimpl((PaytmSseConnection) objInvoke);
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m436isSuccessimpl(objM429constructorimpl)) {
                Gyx10a.aXYSYCVY(str2, "SSE stream connected to server.");
            }
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                String message = thM432exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "unknown error";
                }
                Gyx10a.aXYSYCVY(str2, "SSE stream failed to connect: " + message + ".");
                Bv3FS bv3FS2 = eszJ2B0a;
                String message2 = thM432exceptionOrNullimpl.getMessage();
                if (message2 == null) {
                    message2 = "connect_failed";
                }
                bv3FS2.fk0tr(str2, message2, false);
                synchronized (osx7Pl0E) {
                    try {
                        if (qLLw0g == intRef.element) {
                            zPJpxWz = null;
                        }
                        Unit unit2 = Unit.INSTANCE;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
    }

    public static final Unit gA0EO(MY3jR mY3jR, Jg4Z0Io9 jg4Z0Io9) {
        if (Intrinsics.areEqual(mY3jR, MY3jR.AAnYcst.eszJ2B0a)) {
            jg4Z0Io9.m9CVKvQy();
        } else if (mY3jR instanceof MY3jR.RFQ3AA8) {
            jg4Z0Io9.iSYsk6K(((MY3jR.RFQ3AA8) mY3jR).eszJ2B0a());
        } else {
            if (!(mY3jR instanceof MY3jR.C0094MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            jg4Z0Io9.fJF5ikJ(((MY3jR.C0094MY3jR) mY3jR).eszJ2B0a());
        }
        return Unit.INSTANCE;
    }

    public static final Thread m7KrVcu(Runnable runnable) {
        Thread thread = new Thread(runnable, "pps-sse-transport");
        thread.setDaemon(true);
        return thread;
    }

    public static final Thread mK94T(Runnable runnable) {
        Thread thread = new Thread(runnable, "pps-sse-delivery");
        thread.setDaemon(true);
        return thread;
    }

    public static final Unit nyeBEo(final Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        aXYSYCVY.post(new Runnable() { // from class: Jf.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                Bv3FS.wtGiK9b(action);
            }
        });
        return Unit.INSTANCE;
    }

    public static final PaytmSseConnection sMxPLer(String url, Map headers, int i10) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return PaytmSseClient.create$default(url, headers, i10, null, false, false, null, 120, null);
    }

    public static final void sgXstV(PaytmSseConnection paytmSseConnection) {
        eszJ2B0a.bsO5Vo(paytmSseConnection);
    }

    public static final void wtGiK9b(Function0 function0) {
        function0.invoke();
    }

    /* JADX WARN: Type inference failed for: r8v5, types: [T, com.paytm.network.sse.PaytmSseConnection] */
    public final void aNB31q(Context context, String str) {
        if (!VI3TfJlk.ivfTYNl()) {
            Gyx10a.eszJ2B0a("SSE is turned off by feature flag — not connecting.");
            return;
        }
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        if (string == null) {
            string = "";
        }
        final String str2 = string;
        if (str2.length() == 0) {
            Gyx10a.eszJ2B0a("Cannot open SSE — transaction id is missing.");
            return;
        }
        String strD3penA = p497q7.LNd998w.d3penA(context);
        if (strD3penA == null) {
            strD3penA = "";
        }
        if (StringsKt.isBlank(strD3penA)) {
            UjGBKKw.bsO5Vo(str2, "token_missing", null, 4, null);
            Gyx10a.aXYSYCVY(str2, "Cannot open SSE — user login token is missing.");
            return;
        }
        final String strN84TFkA9 = n84TFkA9(context, str2);
        final Map mapOyaOvpOs = oyaOvpOs(strD3penA);
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (osx7Pl0E) {
            int i10 = qLLw0g + 1;
            qLLw0g = i10;
            intRef.element = i10;
            dUI84 = str2;
            mTWLV = context.getApplicationContext();
            q1ORKN = false;
            uYRSwDm.clear();
            objectRef.element = zPJpxWz;
            zPJpxWz = null;
            Unit unit = Unit.INSTANCE;
        }
        ivfTYNl.execute(new Runnable() { // from class: Jf.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                Bv3FS.fIz14cTt(objectRef, intRef, strN84TFkA9, mapOyaOvpOs, str2);
            }
        });
    }

    public final void bsO5Vo(PaytmSseConnection paytmSseConnection) {
        Object objM429constructorimpl;
        if (paytmSseConnection == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            paytmSseConnection.closeConnection();
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.getMessage();
        }
    }

    public final PaytmSseConnectionListener c1pvtY(int i10, String str) {
        return new AAnYcst(str, i10);
    }

    public final void ceTXybVl(int i10, String str) {
        synchronized (osx7Pl0E) {
            if (qLLw0g == i10 && Intrinsics.areEqual(dUI84, str)) {
                if (q1ORKN) {
                    return;
                }
                q1ORKN = true;
                Unit unit = Unit.INSTANCE;
                egsKh(i10, str, MY3jR.AAnYcst.eszJ2B0a);
            }
        }
    }

    public final void d3penA(Jf.AAnYcst bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        synchronized (osx7Pl0E) {
            uTIfLNK0 = bridge;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final O0DWnU eImdmIyv(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new RFQ3AA8(appContext);
    }

    public final void eTQUrp(String str, int i10) {
        Jf.AAnYcst aAnYcst;
        synchronized (osx7Pl0E) {
            aAnYcst = uTIfLNK0;
        }
        if (aAnYcst != null) {
            aAnYcst.fk0tr(i10);
            return;
        }
        Gyx10a.aXYSYCVY(str, "SSE auth failure (HTTP " + i10 + ") with no orchestration bridge registered.");
    }

    public final void egsKh(int i10, String str, MY3jR mY3jR) {
        synchronized (osx7Pl0E) {
            try {
                if (qLLw0g == i10 && Intrinsics.areEqual(dUI84, str)) {
                    Bv3FS bv3FS = eszJ2B0a;
                    bv3FS.yiLiUsMh(mY3jR);
                    Jg4Z0Io9 jg4Z0Io9 = bv3FS.ydGaB1bU(str) ? rjljd6i : null;
                    Unit unit = Unit.INSTANCE;
                    if (jg4Z0Io9 != null) {
                        bv3FS.jdF33N(jg4Z0Io9, mY3jR);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String f4bPf(String str, String str2) {
        String lowerCase;
        int iHashCode;
        String string;
        if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase != null && ((iHashCode = lowerCase.hashCode()) == -1857640538 ? lowerCase.equals("summary") : iHashCode == -808719903 ? lowerCase.equals("received") : iHashCode == 3154575 && lowerCase.equals("full"))) {
            return lowerCase;
        }
        if (StringsKt.contains((CharSequence) str2, (CharSequence) "\"appCheckStatusResponse\"", true) || StringsKt.contains((CharSequence) str2, (CharSequence) "\"apiResponse\"", true)) {
            return "full";
        }
        if (StringsKt.contains((CharSequence) str2, (CharSequence) "\"responseCode\"", true) && StringsKt.contains((CharSequence) str2, (CharSequence) "\"status\"", true)) {
            return "summary";
        }
        return null;
    }

    public final void fk0tr(String str, String str2, boolean z10) {
        Jf.AAnYcst aAnYcst;
        synchronized (osx7Pl0E) {
            aAnYcst = uTIfLNK0;
        }
        if (aAnYcst != null) {
            aAnYcst.egsKh(str2, z10);
        }
    }

    public final void hOK23P5(Jf.AAnYcst bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        synchronized (osx7Pl0E) {
            try {
                if (uTIfLNK0 == bridge) {
                    uTIfLNK0 = null;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void jdF33N(final Jg4Z0Io9 jg4Z0Io9, final MY3jR mY3jR) {
        eLbhX59K.invoke(new Function0() { // from class: Jf.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Bv3FS.gA0EO(mY3jR, jg4Z0Io9);
            }
        });
    }

    public final void myMyVU(final PaytmSseConnection paytmSseConnection) {
        if (paytmSseConnection == null) {
            return;
        }
        ivfTYNl.execute(new Runnable() { // from class: Jf.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                Bv3FS.sgXstV(paytmSseConnection);
            }
        });
    }

    public final String n84TFkA9(Context context, String str) {
        AXWzg4r aXWzg4r;
        synchronized (osx7Pl0E) {
            aXWzg4r = yxejkub;
        }
        JmXmcSi jmXmcSi = JmXmcSi.eszJ2B0a;
        String strRGuJugJ = UpiGTMLoader.pv6OM().rGuJugJ();
        Intrinsics.checkNotNullExpressionValue(strRGuJugJ, "getSSEDebitUrl(...)");
        return jmXmcSi.aXYSYCVY(strRGuJugJ, context, str, aXWzg4r);
    }

    public final void rrOpSI(Jg4Z0Io9 surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        synchronized (osx7Pl0E) {
            try {
                if (rjljd6i == surface) {
                    Gyx10a.eszJ2B0a("Post-payment screen stopped listening to SSE.");
                    rjljd6i = null;
                    oZ7qYn = null;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void rtsRj(String str, Jg4Z0Io9 surface) {
        List list;
        String str2;
        Intrinsics.checkNotNullParameter(surface, "surface");
        synchronized (osx7Pl0E) {
            String str3 = null;
            if (str != null) {
                try {
                    String string = StringsKt.trim((CharSequence) str).toString();
                    if (string != null && string.length() > 0) {
                        str3 = string;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            oZ7qYn = str3;
            rjljd6i = surface;
            list = eszJ2B0a.ydGaB1bU(dUI84) ? CollectionsKt.toList(uYRSwDm) : CollectionsKt.emptyList();
            Unit unit = Unit.INSTANCE;
        }
        if (list.isEmpty()) {
            str2 = "Post-payment screen listening to SSE.";
        } else {
            str2 = "Post-payment screen listening to SSE — replaying " + list.size() + " earlier event(s).";
        }
        Gyx10a.aXYSYCVY(str, str2);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            eszJ2B0a.jdF33N(surface, (MY3jR) it2.next());
        }
    }

    public final void sVizei(String str) {
        String str2;
        PaytmSseConnection paytmSseConnection;
        synchronized (osx7Pl0E) {
            qLLw0g++;
            str2 = dUI84;
            dUI84 = null;
            mTWLV = null;
            yxejkub = null;
            q1ORKN = false;
            uYRSwDm.clear();
            paytmSseConnection = zPJpxWz;
            zPJpxWz = null;
            Unit unit = Unit.INSTANCE;
        }
        Gyx10a.aXYSYCVY(str2, "SSE stream closed (" + str + ").");
        myMyVU(paytmSseConnection);
    }

    public final boolean ydGaB1bU(String str) {
        if (rjljd6i == null) {
            return false;
        }
        String str2 = oZ7qYn;
        return str2 == null || StringsKt.isBlank(str2) || Intrinsics.areEqual(str2, str);
    }

    public final void yiLiUsMh(MY3jR mY3jR) {
        Iterator it2 = uYRSwDm.iterator();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i10 = -1;
                break;
            } else if (((MY3jR) it2.next()).getClass() == mY3jR.getClass()) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            uYRSwDm.set(i10, mY3jR);
        } else {
            uYRSwDm.add(mY3jR);
        }
    }

    public final void z3luKc(Context context, String txnId, AXWzg4r params) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(params, "params");
        String string = StringsKt.trim((CharSequence) txnId).toString();
        if (string.length() == 0) {
            Gyx10a.eszJ2B0a("Cannot enrich SSE subscribe — transaction id is missing.");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        synchronized (osx7Pl0E) {
            yxejkub = params;
            mTWLV = applicationContext;
            zAreEqual = Intrinsics.areEqual(dUI84, string);
            Unit unit = Unit.INSTANCE;
        }
        Gyx10a.aXYSYCVY(string, "SSE subscribe enriched with check_status-aligned params (txnAmount, multiLanguage, modifyCtaPlacement, isShareReceipt, paymentSummaryCard).");
        if (zAreEqual) {
            Intrinsics.checkNotNull(applicationContext);
            aNB31q(applicationContext, string);
        }
    }

    public final Map oyaOvpOs(String str) {
        Pair pair = TuplesKt.to("Content-Type", "application/json");
        Pair pair2 = TuplesKt.to("channel-token", str);
        String strZPJpxWz = net.one97.paytm.pluginupi.common.network.LNd998w.eszJ2B0a.zPJpxWz();
        if (strZPJpxWz == null) {
            strZPJpxWz = fsCaRAQgJwKsm.rKBSqdRcHB;
        }
        return MapsKt.mapOf(pair, pair2, TuplesKt.to("channel", strZPJpxWz));
    }
}
