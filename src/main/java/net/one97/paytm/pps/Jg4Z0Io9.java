package net.one97.paytm.pps;

import Z1.RXa.UMYqOM;
import android.app.Application;
import android.telephony.TelephonyManager;
import com.paytm.network.E2EEnvelopeEncryptor;
import com.paytm.sprint.sdk.SprintConfig;
import fe722t.PxxW8Q1;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CWlPQz9u;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.LV4CzgpJ;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZTkvew3;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.contactsdk.ContactSDKInterfaceImpl;
import net.one97.paytm.gtm.GTMLoader;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Jg4Z0Io9 {
    public static volatile QLaNltKD aXYSYCVY;
    public static final Function0 dUI84;
    public static final p349lb.MY3jR eLbhX59K;
    public static final Jg4Z0Io9 eszJ2B0a;
    public static final AtomicLong ivfTYNl;
    public static final Function4 oZ7qYn;
    public static final ItX6BnZf osx7Pl0E;
    public static Function0 q1ORKN;
    public static Function4 qLLw0g;
    public static final Function0 rjljd6i;
    public static final int uTIfLNK0;
    public static final AtomicReference zDWsfFRp;
    public static Function0 zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {

        /* JADX INFO: renamed from: net.one97.paytm.pps.Jg4Z0Io9$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1939AAnYcst extends AAnYcst {
            public static final C1939AAnYcst eszJ2B0a = new C1939AAnYcst();

            public C1939AAnYcst() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C1939AAnYcst);
            }

            public int hashCode() {
                return -590754127;
            }

            public String toString() {
                return "Ready";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes3.dex */
        public static final class LNd998w extends AAnYcst {
            public static final LNd998w eszJ2B0a = new LNd998w();

            public LNd998w() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof LNd998w);
            }

            public int hashCode() {
                return 1121597167;
            }

            public String toString() {
                return "Timeout";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes3.dex */
        public static final class MY3jR extends AAnYcst {
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.eszJ2B0a = message;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "Failed(message=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes3.dex */
        public static final class RFQ3AA8 extends AAnYcst {
            public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

            public RFQ3AA8() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof RFQ3AA8);
            }

            public int hashCode() {
                return 1887093624;
            }

            public String toString() {
                return "SdkNotReady";
            }
        }

        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AXWzg4r extends SuspendLambda implements Function2 {
        int label;

        public AXWzg4r(Continuation<? super AXWzg4r> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AXWzg4r(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.pps.RFQ3AA8 rfq3aa8 = net.one97.paytm.pps.RFQ3AA8.eszJ2B0a;
                this.label = 1;
                if (rfq3aa8.eLbhX59K(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AXWzg4r) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AliKj1I extends SuspendLambda implements Function2 {
        final /* synthetic */ ZTkvew3 $init;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AliKj1I(ZTkvew3 zTkvew3, Continuation<? super AliKj1I> continuation) {
            super(2, continuation);
            this.$init = zTkvew3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AliKj1I(this.$init, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ZTkvew3 zTkvew3 = this.$init;
                this.label = 1;
                if (zTkvew3.rrOpSI(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AliKj1I) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        int label;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Bv3FS(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.pps.RFQ3AA8 rfq3aa8 = net.one97.paytm.pps.RFQ3AA8.eszJ2B0a;
                this.label = 1;
                if (rfq3aa8.eLbhX59K(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public /* synthetic */ class GU39Hcg {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LNd998w.values().length];
            try {
                iArr[LNd998w.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LNd998w.TIMEOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LNd998w.VERIFY_SIGN_TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LNd998w.VERIFY_SIGN_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LNd998w.SDK_NOT_READY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LNd998w.INIT_FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[LNd998w.ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends ContinuationImpl {
        long J$0;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public Gyx10a(Continuation<? super Gyx10a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Jg4Z0Io9.this.eImdmIyv(0L, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class H8UuVVi extends SuspendLambda implements Function2 {
        final /* synthetic */ N1vNRFSd $input;
        final /* synthetic */ long $timeoutMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public H8UuVVi(N1vNRFSd n1vNRFSd, long j10, Continuation<? super H8UuVVi> continuation) {
            super(2, continuation);
            this.$input = n1vNRFSd;
            this.$timeoutMs = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new H8UuVVi(this.$input, this.$timeoutMs, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.pps.RFQ3AA8.MY3jR mY3jRGOqrBax = Jg4Z0Io9.eszJ2B0a.gOqrBax(this.$input);
                net.one97.paytm.pps.XR9Xco.eLbhX59K("calling FDSigner.verifySign timeoutMs=" + this.$timeoutMs);
                net.one97.paytm.pps.RFQ3AA8 rfq3aa8 = net.one97.paytm.pps.RFQ3AA8.eszJ2B0a;
                this.label = 1;
                obj = rfq3aa8.oZ7qYn(mY3jRGOqrBax, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PxxW8Q1 pxxW8Q1 = (PxxW8Q1) obj;
            net.one97.paytm.pps.XR9Xco.zDWsfFRp("verifySign success " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("x-ptm-sign", pxxW8Q1.eLbhX59K()) + " " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("x-ptm-hmac", pxxW8Q1.eszJ2B0a()) + " " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("x-ptm-idt", pxxW8Q1.aXYSYCVY()));
            return new XbU7b(LNd998w.SUCCESS, new W7Cnq5(pxxW8Q1.eLbhX59K(), pxxW8Q1.eszJ2B0a(), pxxW8Q1.aXYSYCVY()), null, 4, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super XbU7b> continuation) {
            return ((H8UuVVi) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class HicDZW extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Jg4Z0Io9.this.mTWLV(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class IMpOqqn extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $fromAppLaunch;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IMpOqqn(boolean z10, Continuation<? super IMpOqqn> continuation) {
            super(2, continuation);
            this.$fromAppLaunch = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new IMpOqqn(this.$fromAppLaunch, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            boolean z10 = this.$fromAppLaunch;
            this.label = 1;
            Object objANB31q = jg4Z0Io9.aNB31q(z10, this);
            return objANB31q == coroutine_suspended ? coroutine_suspended : objANB31q;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super AAnYcst> continuation) {
            return ((IMpOqqn) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Jg4Z0Io9.this.rJCQt16(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pps.Jg4Z0Io9$Jg4Z0Io9, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1940Jg4Z0Io9 extends ContinuationImpl {
        long J$0;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C1940Jg4Z0Io9(Continuation<? super C1940Jg4Z0Io9> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Jg4Z0Io9.this.aNB31q(false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class JmXmcSi extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public JmXmcSi(Continuation<? super JmXmcSi> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Jg4Z0Io9.this.ydGaB1bU(false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public enum LNd998w {
        SUCCESS,
        INIT_FAILED,
        TIMEOUT,
        VERIFY_SIGN_TIMEOUT,
        VERIFY_SIGN_ERROR,
        SDK_NOT_READY,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<LNd998w> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class LksRT6 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<XbU7b, Unit> $callback;
        final /* synthetic */ N1vNRFSd $input;
        final /* synthetic */ long $timeoutMs;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LksRT6(Function1<? super XbU7b, Unit> function1, N1vNRFSd n1vNRFSd, long j10, Continuation<? super LksRT6> continuation) {
            super(2, continuation);
            this.$callback = function1;
            this.$input = n1vNRFSd;
            this.$timeoutMs = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LksRT6(this.$callback, this.$input, this.$timeoutMs, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<XbU7b, Unit> function2 = this.$callback;
                Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
                N1vNRFSd n1vNRFSd = this.$input;
                long j10 = this.$timeoutMs;
                this.L$0 = function2;
                this.label = 1;
                Object objSVizei = jg4Z0Io9.sVizei(n1vNRFSd, j10, this);
                if (objSVizei == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function1 = function2;
                obj = objSVizei;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function1 = (Function1) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            function1.invoke(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LksRT6) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Lx1jI extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Jg4Z0Io9.this.jAM6dcNA(0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class N1vNRFSd {
        public final Map aXYSYCVY;
        public final String dUI84;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final String oZ7qYn;
        public final String osx7Pl0E;
        public final String rjljd6i;
        public final String zDWsfFRp;

        public N1vNRFSd(String payload, Map headers, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.eszJ2B0a = payload;
            this.aXYSYCVY = headers;
            this.eLbhX59K = str;
            this.zDWsfFRp = str2;
            this.ivfTYNl = str3;
            this.osx7Pl0E = str4;
            this.dUI84 = str5;
            this.oZ7qYn = str6;
            this.rjljd6i = str7;
        }

        public final String aXYSYCVY() {
            return this.rjljd6i;
        }

        public final String dUI84() {
            return this.eszJ2B0a;
        }

        public final String eLbhX59K() {
            return this.oZ7qYn;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof N1vNRFSd)) {
                return false;
            }
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, n1vNRFSd.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, n1vNRFSd.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, n1vNRFSd.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, n1vNRFSd.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, n1vNRFSd.dUI84) && Intrinsics.areEqual(this.oZ7qYn, n1vNRFSd.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, n1vNRFSd.rjljd6i);
        }

        public final String eszJ2B0a() {
            return this.dUI84;
        }

        public int hashCode() {
            int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
            String str = this.eLbhX59K;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.zDWsfFRp;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.ivfTYNl;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.osx7Pl0E;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.dUI84;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.oZ7qYn;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.rjljd6i;
            return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
        }

        public final String ivfTYNl() {
            return this.zDWsfFRp;
        }

        public final String oZ7qYn() {
            return this.osx7Pl0E;
        }

        public final String osx7Pl0E() {
            return this.ivfTYNl;
        }

        public final String rjljd6i() {
            return this.eLbhX59K;
        }

        public final Map zDWsfFRp() {
            return this.aXYSYCVY;
        }

        public String toString() {
            return "SignInput(payload=" + this.eszJ2B0a + ", headers=" + this.aXYSYCVY + UMYqOM.HIQVYOwLNkYvFW + this.eLbhX59K + ", method=" + this.zDWsfFRp + ", nonce=" + this.ivfTYNl + ", timestamp=" + this.osx7Pl0E + ", atsToken=" + this.dUI84 + ", clientSessionId=" + this.oZ7qYn + ", clientDeviceId=" + this.rjljd6i + ")";
        }

        public /* synthetic */ N1vNRFSd(String str, Map map, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? MapsKt.emptyMap() : map, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : str8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class NUIvmoc extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $fromAppLaunch;
        final /* synthetic */ Ref.BooleanRef $sdkReadyInTime;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(continuation);
                mY3jR.Z$0 = ((Boolean) obj).booleanValue();
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Boolean>) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.Z$0);
            }

            public final Object invoke(boolean z10, Continuation<? super Boolean> continuation) {
                return ((MY3jR) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NUIvmoc(Ref.BooleanRef booleanRef, boolean z10, Continuation<? super NUIvmoc> continuation) {
            super(2, continuation);
            this.$sdkReadyInTime = booleanRef;
            this.$fromAppLaunch = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new NUIvmoc(this.$sdkReadyInTime, this.$fromAppLaunch, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0057 A[PHI: r7
  0x0057: PHI (r7v9 java.lang.Object) = (r7v7 java.lang.Object), (r7v0 java.lang.Object) binds: [B:19:0x0054, B:10:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:23:0x005d  */
        /* JADX WARN: Code duplicated, block: B:28:0x0071  */
        /* JADX WARN: Code duplicated, block: B:30:0x0075  */
        /* JADX WARN: Code duplicated, block: B:32:0x007c  */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
        
            if (kotlinx.coroutines.flow.Lx1jI.eTQUrp(r7, r1, r6) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
        
            if (r7 == r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6e
            L15:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1d:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L57
            L21:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L46
            L25:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlin.jvm.internal.Ref$BooleanRef r7 = r6.$sdkReadyInTime
                boolean r7 = r7.element
                if (r7 != 0) goto L4a
                java.lang.String r7 = "ensureSignerReady — waiting for the Protectt ready callback"
                net.one97.paytm.pps.XR9Xco.eLbhX59K(r7)
                kotlinx.coroutines.flow.ItX6BnZf r7 = net.one97.paytm.pps.Jg4Z0Io9.rjljd6i()
                net.one97.paytm.pps.Jg4Z0Io9$NUIvmoc$MY3jR r1 = new net.one97.paytm.pps.Jg4Z0Io9$NUIvmoc$MY3jR
                r5 = 0
                r1.<init>(r5)
                r6.label = r4
                java.lang.Object r7 = kotlinx.coroutines.flow.Lx1jI.eTQUrp(r7, r1, r6)
                if (r7 != r0) goto L46
                goto L6d
            L46:
                kotlin.jvm.internal.Ref$BooleanRef r7 = r6.$sdkReadyInTime
                r7.element = r4
            L4a:
                net.one97.paytm.pps.Jg4Z0Io9 r7 = net.one97.paytm.pps.Jg4Z0Io9.eszJ2B0a
                boolean r1 = r6.$fromAppLaunch
                r6.label = r3
                java.lang.Object r7 = net.one97.paytm.pps.Jg4Z0Io9.uTIfLNK0(r7, r1, r6)
                if (r7 != r0) goto L57
                goto L6d
            L57:
                net.one97.paytm.pps.Jg4Z0Io9$RFQ3AA8 r7 = (net.one97.paytm.pps.Jg4Z0Io9.RFQ3AA8) r7
                boolean r1 = r7 instanceof net.one97.paytm.pps.Jg4Z0Io9.RFQ3AA8.AAnYcst
                if (r1 == 0) goto L71
                net.one97.paytm.pps.Jg4Z0Io9 r1 = net.one97.paytm.pps.Jg4Z0Io9.eszJ2B0a
                net.one97.paytm.pps.Jg4Z0Io9$RFQ3AA8$AAnYcst r7 = (net.one97.paytm.pps.Jg4Z0Io9.RFQ3AA8.AAnYcst) r7
                kotlinx.coroutines.ZTkvew3 r7 = r7.eszJ2B0a()
                r6.label = r2
                java.lang.Object r7 = net.one97.paytm.pps.Jg4Z0Io9.zDWsfFRp(r1, r7, r6)
                if (r7 != r0) goto L6e
            L6d:
                return r0
            L6e:
                net.one97.paytm.pps.Jg4Z0Io9$AAnYcst r7 = (net.one97.paytm.pps.Jg4Z0Io9.AAnYcst) r7
                return r7
            L71:
                boolean r0 = r7 instanceof net.one97.paytm.pps.Jg4Z0Io9.RFQ3AA8.MY3jR
                if (r0 == 0) goto L7c
                net.one97.paytm.pps.Jg4Z0Io9$RFQ3AA8$MY3jR r7 = (net.one97.paytm.pps.Jg4Z0Io9.RFQ3AA8.MY3jR) r7
                net.one97.paytm.pps.Jg4Z0Io9$AAnYcst r7 = r7.eszJ2B0a()
                return r7
            L7c:
                kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
                r7.<init>()
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.pps.Jg4Z0Io9.NUIvmoc.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super AAnYcst> continuation) {
            return ((NUIvmoc) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class O5Z56VT6 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public O5Z56VT6(Continuation<? super O5Z56VT6> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Jg4Z0Io9.this.mK94T(0, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class PGzD6265 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        public PGzD6265(Continuation<? super PGzD6265> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Jg4Z0Io9.this.yiLiUsMh(0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static abstract class RFQ3AA8 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends RFQ3AA8 {
            public final ZTkvew3 eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(ZTkvew3 init) {
                super(null);
                Intrinsics.checkNotNullParameter(init, "init");
                this.eszJ2B0a = init;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
            }

            public final ZTkvew3 eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "Running(init=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends RFQ3AA8 {
            public final AAnYcst eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(AAnYcst outcome) {
                super(null);
                Intrinsics.checkNotNullParameter(outcome, "outcome");
                this.eszJ2B0a = outcome;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
            }

            public final AAnYcst eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "Finished(outcome=" + this.eszJ2B0a + ")";
            }
        }

        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class RkdvoZ extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public RkdvoZ(Continuation<? super RkdvoZ> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Jg4Z0Io9.this.rrOpSI(false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public SFMiYa(Continuation<? super SFMiYa> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Jg4Z0Io9.this.n84TFkA9(null, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class U080F extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        public U080F(Continuation<? super U080F> continuation) {
            super(4, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            String str2 = (String) this.L$1;
            String str3 = (String) this.L$2;
            fe722t.MY3jR mY3jRAXYSYCVY = fe722t.MY3jR.C1369MY3jR.aXYSYCVY(fe722t.MY3jR.eszJ2B0a, null, null, true, 3, null);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            Object objEszJ2B0a = fe722t.MY3jR.AAnYcst.eszJ2B0a(mY3jRAXYSYCVY, str, str2, str3, null, this, 8, null);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(String str, String str2, String str3, Continuation<? super String> continuation) {
            U080F u080f = new U080F(continuation);
            u080f.L$0 = str;
            u080f.L$1 = str2;
            u080f.L$2 = str3;
            return u080f.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends SuspendLambda implements Function2 {
        int label;

        public VI3TfJlk(Continuation<? super VI3TfJlk> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new VI3TfJlk(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x005a  */
        /* JADX WARN: Code duplicated, block: B:24:0x0061  */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
        
            if (r8 == r0) goto L26;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.throwOnFailure(r8)
                goto L70
            L15:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1d:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L52
            L21:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L38
            L25:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.String r8 = "WARM-UP INIT START (ensureInitializedOnLaunch)"
                net.one97.paytm.pps.XR9Xco.eszJ2B0a(r8)
                net.one97.paytm.pps.RFQ3AA8 r8 = net.one97.paytm.pps.RFQ3AA8.eszJ2B0a
                r7.label = r4
                java.lang.Object r8 = r8.osx7Pl0E(r7)
                if (r8 != r0) goto L38
                goto L6f
            L38:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 == 0) goto L47
                java.lang.String r8 = "warm-up skipped — signer already ready (handshake complete)"
                net.one97.paytm.pps.XR9Xco.zDWsfFRp(r8)
                goto L79
            L47:
                net.one97.paytm.pps.RFQ3AA8 r8 = net.one97.paytm.pps.RFQ3AA8.eszJ2B0a
                r7.label = r3
                java.lang.Object r8 = r8.dUI84(r7)
                if (r8 != r0) goto L52
                goto L6f
            L52:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 == 0) goto L61
                java.lang.String r8 = "warm-up skipped — SDK reports handshake in progress"
                net.one97.paytm.pps.XR9Xco.eLbhX59K(r8)
                goto L79
            L61:
                net.one97.paytm.pps.Jg4Z0Io9 r8 = net.one97.paytm.pps.Jg4Z0Io9.eszJ2B0a
                long r5 = net.one97.paytm.pps.Jg4Z0Io9.egsKh()
                r7.label = r2
                java.lang.Object r8 = net.one97.paytm.pps.Jg4Z0Io9.dUI84(r8, r5, r4, r7)
                if (r8 != r0) goto L70
            L6f:
                return r0
            L70:
                net.one97.paytm.pps.Jg4Z0Io9$AAnYcst r8 = (net.one97.paytm.pps.Jg4Z0Io9.AAnYcst) r8
                net.one97.paytm.pps.Jg4Z0Io9 r0 = net.one97.paytm.pps.Jg4Z0Io9.eszJ2B0a
                java.lang.String r1 = "ensureInitializedOnLaunch"
                net.one97.paytm.pps.Jg4Z0Io9.zPJpxWz(r0, r1, r8)
            L79:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.pps.Jg4Z0Io9.VI3TfJlk.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VI3TfJlk) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<MY3jR, Unit> $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public VVpVRy(Function1<? super MY3jR, Unit> function1, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new VVpVRy(this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VVpVRy vVpVRy;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
                this.label = 1;
                vVpVRy = this;
                obj = Jg4Z0Io9.rtsRj(jg4Z0Io9, 0L, vVpVRy, 1, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                vVpVRy = this;
            }
            MY3jR mY3jR = (MY3jR) obj;
            Function1<MY3jR, Unit> function1 = vVpVRy.$callback;
            if (function1 != null) {
                function1.invoke(mY3jR);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class W7Cnq5 {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;

        public W7Cnq5(String signedHash, String hmac, String identityToken) {
            Intrinsics.checkNotNullParameter(signedHash, "signedHash");
            Intrinsics.checkNotNullParameter(hmac, "hmac");
            Intrinsics.checkNotNullParameter(identityToken, "identityToken");
            this.eszJ2B0a = signedHash;
            this.aXYSYCVY = hmac;
            this.eLbhX59K = identityToken;
        }

        public final String aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final String eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof W7Cnq5)) {
                return false;
            }
            W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, w7Cnq5.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "SignedPayload(signedHash=" + this.eszJ2B0a + ", hmac=" + this.aXYSYCVY + ", identityToken=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class XR9Xco extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public XR9Xco(Continuation<? super XR9Xco> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Jg4Z0Io9.this.sVizei(null, 0L, this);
        }
    }

    static {
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9();
        eszJ2B0a = jg4Z0Io9;
        aXYSYCVY = jg4Z0Io9.z3luKc();
        eLbhX59K = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
        zDWsfFRp = new AtomicReference(null);
        ivfTYNl = new AtomicLong(Long.MIN_VALUE);
        osx7Pl0E = FsJiNjAN.eszJ2B0a(Boolean.FALSE);
        Function0 function0 = new Function0() { // from class: net.one97.paytm.pps.O5Z56VT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Jg4Z0Io9.bsO5Vo();
            }
        };
        dUI84 = function0;
        U080F u080f = new U080F(null);
        oZ7qYn = u080f;
        Function0 function1 = new Function0() { // from class: net.one97.paytm.pps.AXWzg4r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(Jg4Z0Io9.sMxPLer());
            }
        };
        rjljd6i = function1;
        zPJpxWz = function0;
        qLLw0g = u080f;
        q1ORKN = function1;
        uTIfLNK0 = 8;
    }

    public static final String bsO5Vo() {
        return eszJ2B0a.d3penA();
    }

    public static final Map bzHsCEa(XbU7b response) {
        Intrinsics.checkNotNullParameter(response, "response");
        String str = "-1";
        switch (GU39Hcg.eszJ2B0a[response.eLbhX59K().ordinal()]) {
            case 1:
                W7Cnq5 w7Cnq5AXYSYCVY = response.aXYSYCVY();
                if (w7Cnq5AXYSYCVY == null) {
                    net.one97.paytm.pps.XR9Xco.aXYSYCVY("toSigningHeaders error — SUCCESS but signedPayload is null headers=-1");
                    return eszJ2B0a.fIz14cTt("-1");
                }
                Map mapMapOf = MapsKt.mapOf(TuplesKt.to("x-ptm-sign", w7Cnq5AXYSYCVY.eLbhX59K()), TuplesKt.to("x-ptm-hmac", w7Cnq5AXYSYCVY.eszJ2B0a()), TuplesKt.to("x-ptm-idt", w7Cnq5AXYSYCVY.aXYSYCVY()));
                net.one97.paytm.pps.XR9Xco.zDWsfFRp("toSigningHeaders mapped: " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("x-ptm-sign", w7Cnq5AXYSYCVY.eLbhX59K()) + " " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("x-ptm-hmac", w7Cnq5AXYSYCVY.eszJ2B0a()) + " " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("x-ptm-idt", w7Cnq5AXYSYCVY.aXYSYCVY()));
                return mapMapOf;
            case 2:
                str = "-2";
                break;
            case 3:
                str = "-3";
                break;
            case 4:
                str = "-4";
                break;
            case 5:
                str = "-5";
                break;
            case 6:
            case 7:
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        LNd998w lNd998wELbhX59K = response.eLbhX59K();
        String strEszJ2B0a = response.eszJ2B0a();
        if (strEszJ2B0a == null) {
            strEszJ2B0a = "none";
        }
        net.one97.paytm.pps.XR9Xco.aXYSYCVY("toSigningHeaders — status=" + lNd998wELbhX59K + " error=" + strEszJ2B0a + " headers=" + str);
        return eszJ2B0a.fIz14cTt(str);
    }

    public static final void c1pvtY() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(aXYSYCVY, null, null, new VI3TfJlk(null), 3, null);
    }

    public static final long ceTXybVl() {
        return eszJ2B0a.f4bPf("ppsSignerClearTimeoutMs", 2000L);
    }

    public static final long egsKh() {
        return eszJ2B0a.f4bPf("ppsAPIWaitTimeoutMs", 20000L);
    }

    public static final Unit hOK23P5(ZTkvew3 zTkvew3, Throwable th2) {
        androidx.camera.view.H8UuVVi.eszJ2B0a(zDWsfFRp, zTkvew3, null);
        return Unit.INSTANCE;
    }

    public static final void m7KrVcu(N1vNRFSd input, long j10, Function1 callback) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(callback, "callback");
        net.one97.paytm.pps.XR9Xco.eLbhX59K("signRequestAsync queued url=" + input.rjljd6i() + " method=" + input.ivfTYNl());
        kotlinx.coroutines.Lx1jI.zDWsfFRp(aXYSYCVY, null, null, new LksRT6(callback, input, j10, null), 3, null);
    }

    public static final long myMyVU() {
        return eszJ2B0a.f4bPf("ppsSignerInitRetryBackoffMs", SprintConfig.DEFAULT_CACHE_TIMEOUT);
    }

    public static final void oyaOvpOs(Function1 function1) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(aXYSYCVY, null, null, new VVpVRy(function1, null), 3, null);
    }

    public static /* synthetic */ Object rtsRj(Jg4Z0Io9 jg4Z0Io9, long j10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = ceTXybVl();
        }
        return jg4Z0Io9.jAM6dcNA(j10, continuation);
    }

    public static final long sMxPLer() {
        return TimeUnit.NANOSECONDS.toMillis(System.nanoTime());
    }

    public static final long sgXstV() {
        return eszJ2B0a.f4bPf("ppsSignerSignTimeoutMs", 10000L);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:48:0x013a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x00f9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x013a, please report this as an issue */
    public final Object aNB31q(boolean z10, Continuation continuation) {
        C1940Jg4Z0Io9 c1940Jg4Z0Io9;
        Jg4Z0Io9 jg4Z0Io9;
        Exception exc;
        String str;
        long j10;
        CancellationException cancellationException;
        String str2;
        String message;
        AAnYcst mY3jR;
        String str3;
        long jLongValue;
        if (continuation instanceof C1940Jg4Z0Io9) {
            c1940Jg4Z0Io9 = (C1940Jg4Z0Io9) continuation;
            int i10 = c1940Jg4Z0Io9.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1940Jg4Z0Io9.label = i10 - Integer.MIN_VALUE;
            } else {
                c1940Jg4Z0Io9 = new C1940Jg4Z0Io9(continuation);
            }
        } else {
            c1940Jg4Z0Io9 = new C1940Jg4Z0Io9(continuation);
        }
        Object objOsx7Pl0E = c1940Jg4Z0Io9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1940Jg4Z0Io9.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objOsx7Pl0E);
            net.one97.paytm.pps.RFQ3AA8 rfq3aa8 = net.one97.paytm.pps.RFQ3AA8.eszJ2B0a;
            c1940Jg4Z0Io9.L$0 = this;
            c1940Jg4Z0Io9.Z$0 = z10;
            c1940Jg4Z0Io9.label = 1;
            objOsx7Pl0E = rfq3aa8.osx7Pl0E(c1940Jg4Z0Io9);
            if (objOsx7Pl0E != coroutine_suspended) {
                jg4Z0Io9 = this;
            }
            return coroutine_suspended;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = c1940Jg4Z0Io9.J$0;
            str = (String) c1940Jg4Z0Io9.L$0;
            try {
                ResultKt.throwOnFailure(objOsx7Pl0E);
                mY3jR = (AAnYcst) objOsx7Pl0E;
            } catch (CancellationException e10) {
                cancellationException = e10;
                str2 = str;
                net.one97.paytm.pps.XR9Xco.aXYSYCVY("INIT FLOW CANCELLED");
                net.one97.paytm.pps.LksRT6.eszJ2B0a.yxejkub("cancelled", "cancelled", str2, ((Number) q1ORKN.invoke()).longValue() - j10);
                throw cancellationException;
            } catch (Exception e11) {
                exc = e11;
                net.one97.paytm.pps.XR9Xco.aXYSYCVY("INIT FLOW EXCEPTION: " + exc.getMessage());
                message = exc.getMessage();
                if (message == null) {
                    message = exc.getClass().getSimpleName();
                }
                mY3jR = new AAnYcst.MY3jR("exception:" + message);
            }
            str3 = str;
            jLongValue = ((Number) q1ORKN.invoke()).longValue() - j10;
            if (mY3jR instanceof AAnYcst.MY3jR) {
                ivfTYNl.set(((Number) q1ORKN.invoke()).longValue());
                AAnYcst.MY3jR mY3jR2 = (AAnYcst.MY3jR) mY3jR;
                net.one97.paytm.pps.XR9Xco.eszJ2B0a("INIT FLOW FAILED (" + jLongValue + "ms): " + mY3jR2.eszJ2B0a());
                net.one97.paytm.pps.LksRT6.eszJ2B0a.yxejkub("failed", mY3jR2.eszJ2B0a(), str3, jLongValue);
            } else {
                ivfTYNl.set(Long.MIN_VALUE);
                net.one97.paytm.pps.XR9Xco.eszJ2B0a("INIT FLOW SUCCESS (" + jLongValue + "ms)");
                net.one97.paytm.pps.LksRT6.eszJ2B0a.yxejkub("ready", "0", str3, jLongValue);
            }
            return mY3jR;
        }
        z10 = c1940Jg4Z0Io9.Z$0;
        jg4Z0Io9 = (Jg4Z0Io9) c1940Jg4Z0Io9.L$0;
        ResultKt.throwOnFailure(objOsx7Pl0E);
        if (((Boolean) objOsx7Pl0E).booleanValue()) {
            net.one97.paytm.pps.XR9Xco.zDWsfFRp("runInitialization skipped — already complete");
            return AAnYcst.C1939AAnYcst.eszJ2B0a;
        }
        net.one97.paytm.pps.XR9Xco.eszJ2B0a("INIT FLOW START (no time limit)");
        net.one97.paytm.pps.LksRT6 lksRT6 = net.one97.paytm.pps.LksRT6.eszJ2B0a;
        String strZDWsfFRp = lksRT6.zDWsfFRp(z10);
        lksRT6.uYRSwDm(strZDWsfFRp);
        long jLongValue2 = ((Number) q1ORKN.invoke()).longValue();
        try {
            c1940Jg4Z0Io9.L$0 = strZDWsfFRp;
            c1940Jg4Z0Io9.J$0 = jLongValue2;
            c1940Jg4Z0Io9.label = 2;
            objOsx7Pl0E = jg4Z0Io9.ydGaB1bU(z10, c1940Jg4Z0Io9);
            if (objOsx7Pl0E != coroutine_suspended) {
                str = strZDWsfFRp;
                j10 = jLongValue2;
                mY3jR = (AAnYcst) objOsx7Pl0E;
                str3 = str;
                jLongValue = ((Number) q1ORKN.invoke()).longValue() - j10;
                if (mY3jR instanceof AAnYcst.MY3jR) {
                    ivfTYNl.set(((Number) q1ORKN.invoke()).longValue());
                    AAnYcst.MY3jR mY3jR3 = (AAnYcst.MY3jR) mY3jR;
                    net.one97.paytm.pps.XR9Xco.eszJ2B0a("INIT FLOW FAILED (" + jLongValue + "ms): " + mY3jR3.eszJ2B0a());
                    net.one97.paytm.pps.LksRT6.eszJ2B0a.yxejkub("failed", mY3jR3.eszJ2B0a(), str3, jLongValue);
                } else {
                    ivfTYNl.set(Long.MIN_VALUE);
                    net.one97.paytm.pps.XR9Xco.eszJ2B0a("INIT FLOW SUCCESS (" + jLongValue + "ms)");
                    net.one97.paytm.pps.LksRT6.eszJ2B0a.yxejkub("ready", "0", str3, jLongValue);
                }
                return mY3jR;
            }
            return coroutine_suspended;
        } catch (CancellationException e12) {
            cancellationException = e12;
            str2 = strZDWsfFRp;
            j10 = jLongValue2;
            net.one97.paytm.pps.XR9Xco.aXYSYCVY("INIT FLOW CANCELLED");
            net.one97.paytm.pps.LksRT6.eszJ2B0a.yxejkub("cancelled", "cancelled", str2, ((Number) q1ORKN.invoke()).longValue() - j10);
            throw cancellationException;
        } catch (Exception e13) {
            exc = e13;
            str = strZDWsfFRp;
            j10 = jLongValue2;
            net.one97.paytm.pps.XR9Xco.aXYSYCVY("INIT FLOW EXCEPTION: " + exc.getMessage());
            message = exc.getMessage();
            if (message == null) {
                message = exc.getClass().getSimpleName();
            }
            mY3jR = new AAnYcst.MY3jR("exception:" + message);
        }
    }

    public final String d3penA() {
        Application applicationContext = ContactSDKInterfaceImpl.INSTANCE.getApplicationContext();
        String strMTWLV = p497q7.LNd998w.mTWLV(applicationContext, (TelephonyManager) applicationContext.getSystemService(p524r4.HicDZW.KEY_PHONE));
        Intrinsics.checkNotNullExpressionValue(strMTWLV, "getDeviceIdentifier(...)");
        return strMTWLV;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    /* JADX WARN: Code duplicated, block: B:32:0x0096  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x0096, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00b3, please report this as an issue */
    public final Object eImdmIyv(long j10, boolean z10, Continuation continuation) {
        Gyx10a gyx10a;
        Ref.BooleanRef booleanRef;
        AAnYcst aAnYcst;
        if (continuation instanceof Gyx10a) {
            gyx10a = (Gyx10a) continuation;
            int i10 = gyx10a.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gyx10a.label = i10 - Integer.MIN_VALUE;
            } else {
                gyx10a = new Gyx10a(continuation);
            }
        } else {
            gyx10a = new Gyx10a(continuation);
        }
        Object objOsx7Pl0E = gyx10a.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gyx10a.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objOsx7Pl0E);
            net.one97.paytm.pps.RFQ3AA8 rfq3aa8 = net.one97.paytm.pps.RFQ3AA8.eszJ2B0a;
            gyx10a.J$0 = j10;
            gyx10a.Z$0 = z10;
            gyx10a.label = 1;
            objOsx7Pl0E = rfq3aa8.osx7Pl0E(gyx10a);
            if (objOsx7Pl0E != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            z10 = gyx10a.Z$0;
            j10 = gyx10a.J$0;
            ResultKt.throwOnFailure(objOsx7Pl0E);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = gyx10a.J$0;
            booleanRef = (Ref.BooleanRef) gyx10a.L$0;
            ResultKt.throwOnFailure(objOsx7Pl0E);
        }
        aAnYcst = (AAnYcst) objOsx7Pl0E;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        if (booleanRef.element) {
            net.one97.paytm.pps.XR9Xco.aXYSYCVY("ensureSignerReady — not ready within " + j10 + "ms, init keeps running");
            return AAnYcst.LNd998w.eszJ2B0a;
        }
        net.one97.paytm.pps.XR9Xco.aXYSYCVY("ensureSignerReady — Protectt ready callback not received within " + j10 + "ms");
        return AAnYcst.RFQ3AA8.eszJ2B0a;
        if (((Boolean) objOsx7Pl0E).booleanValue()) {
            net.one97.paytm.pps.XR9Xco.eLbhX59K("ensureSignerReady — already complete");
            return AAnYcst.C1939AAnYcst.eszJ2B0a;
        }
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        booleanRef2.element = ((Boolean) osx7Pl0E.getValue()).booleanValue();
        NUIvmoc nUIvmoc = new NUIvmoc(booleanRef2, z10, null);
        gyx10a.L$0 = booleanRef2;
        gyx10a.J$0 = j10;
        gyx10a.label = 2;
        Object objIvfTYNl = kotlinx.coroutines.PxxW8Q1.ivfTYNl(j10, nUIvmoc, gyx10a);
        if (objIvfTYNl != coroutine_suspended) {
            objOsx7Pl0E = objIvfTYNl;
            booleanRef = booleanRef2;
            aAnYcst = (AAnYcst) objOsx7Pl0E;
            if (aAnYcst != null) {
                return aAnYcst;
            }
            if (booleanRef.element) {
                net.one97.paytm.pps.XR9Xco.aXYSYCVY("ensureSignerReady — Protectt ready callback not received within " + j10 + "ms");
                return AAnYcst.RFQ3AA8.eszJ2B0a;
            }
            net.one97.paytm.pps.XR9Xco.aXYSYCVY("ensureSignerReady — not ready within " + j10 + "ms, init keeps running");
            return AAnYcst.LNd998w.eszJ2B0a;
        }
        return coroutine_suspended;
    }

    public final String eTQUrp(String str) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("message");
            if (StringsKt.isBlank(strOptString)) {
                strOptString = jSONObject.optString("status");
            }
            objM429constructorimpl = Result.m429constructorimpl(strOptString);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = "";
        }
        CharSequence charSequence = (CharSequence) objM429constructorimpl;
        if (StringsKt.isBlank(charSequence)) {
            charSequence = "-1";
        }
        return (String) charSequence;
    }

    public final long f4bPf(String str, long j10) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            long jR5PETn = GTMLoader.pGHyP().r5PETn(str, j10);
            if (jR5PETn <= 0) {
                jR5PETn = j10;
            }
            objM429constructorimpl = Result.m429constructorimpl(Long.valueOf(jR5PETn));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Long lValueOf = Long.valueOf(j10);
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = lValueOf;
        }
        return ((Number) objM429constructorimpl).longValue();
    }

    public final Map fIz14cTt(String str) {
        return MapsKt.mapOf(TuplesKt.to("x-ptm-sign", str), TuplesKt.to("x-ptm-hmac", str), TuplesKt.to("x-ptm-idt", str));
    }

    public final void fk0tr() {
        if (osx7Pl0E.compareAndSet(Boolean.FALSE, Boolean.TRUE)) {
            net.one97.paytm.pps.XR9Xco.eLbhX59K("Protectt ready — signer init is now allowed");
        }
    }

    public final void gA0EO(String str, AAnYcst aAnYcst) {
        if (Intrinsics.areEqual(aAnYcst, AAnYcst.C1939AAnYcst.eszJ2B0a)) {
            net.one97.paytm.pps.XR9Xco.eszJ2B0a(str + " FINISHED — SIGNER READY");
            return;
        }
        if (Intrinsics.areEqual(aAnYcst, AAnYcst.LNd998w.eszJ2B0a)) {
            net.one97.paytm.pps.XR9Xco.eszJ2B0a(str + " FINISHED — WAIT ENDED, INIT STILL RUNNING");
            return;
        }
        if (Intrinsics.areEqual(aAnYcst, AAnYcst.RFQ3AA8.eszJ2B0a)) {
            net.one97.paytm.pps.XR9Xco.eszJ2B0a(str + " FINISHED — PROTECTT NOT READY");
            return;
        }
        if (!(aAnYcst instanceof AAnYcst.MY3jR)) {
            throw new NoWhenBranchMatchedException();
        }
        net.one97.paytm.pps.XR9Xco.eszJ2B0a(str + " FINISHED — FAILED: " + ((AAnYcst.MY3jR) aAnYcst).eszJ2B0a());
    }

    public final net.one97.paytm.pps.RFQ3AA8.MY3jR gOqrBax(N1vNRFSd n1vNRFSd) {
        return new net.one97.paytm.pps.RFQ3AA8.MY3jR(n1vNRFSd.dUI84(), n1vNRFSd.zDWsfFRp(), n1vNRFSd.rjljd6i(), n1vNRFSd.ivfTYNl(), n1vNRFSd.osx7Pl0E(), n1vNRFSd.oZ7qYn(), n1vNRFSd.eszJ2B0a(), n1vNRFSd.eLbhX59K(), n1vNRFSd.aXYSYCVY());
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0097  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object jAM6dcNA(long j10, Continuation continuation) throws Throwable {
        Lx1jI lx1jI;
        p349lb.MY3jR mY3jR;
        p349lb.MY3jR mY3jR2;
        Bv3FS bv3FS;
        if (continuation instanceof Lx1jI) {
            lx1jI = (Lx1jI) continuation;
            int i10 = lx1jI.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lx1jI.label = i10 - Integer.MIN_VALUE;
            } else {
                lx1jI = new Lx1jI(continuation);
            }
        } else {
            lx1jI = new Lx1jI(continuation);
        }
        Object obj = lx1jI.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lx1jI.label;
        int i12 = 2;
        String str = null;
        byte b10 = 0;
        try {
            try {
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    mY3jR = eLbhX59K;
                    lx1jI.L$0 = mY3jR;
                    lx1jI.J$0 = j10;
                    lx1jI.label = 1;
                    if (mY3jR.osx7Pl0E(null, lx1jI) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mY3jR2 = (p349lb.MY3jR) lx1jI.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            Unit unit = Unit.INSTANCE;
                            mY3jR2.dUI84(null);
                            return new MY3jR(LNd998w.SUCCESS, str, i12, b10 == true ? 1 : 0);
                        } catch (Throwable th2) {
                            th = th2;
                            mY3jR2.dUI84(null);
                            throw th;
                        }
                    }
                    j10 = lx1jI.J$0;
                    p349lb.MY3jR mY3jR3 = (p349lb.MY3jR) lx1jI.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        mY3jR = mY3jR3;
                        ivfTYNl.set(Long.MIN_VALUE);
                        bv3FS = new Bv3FS(null);
                        lx1jI.L$0 = mY3jR;
                        lx1jI.J$0 = j10;
                        lx1jI.label = 3;
                        if (kotlinx.coroutines.PxxW8Q1.eLbhX59K(j10, bv3FS, lx1jI) != coroutine_suspended) {
                            mY3jR2 = mY3jR;
                            Unit unit2 = Unit.INSTANCE;
                            mY3jR2.dUI84(null);
                            return new MY3jR(LNd998w.SUCCESS, str, i12, b10 == true ? 1 : 0);
                        }
                        return coroutine_suspended;
                    } catch (Throwable th3) {
                        th = th3;
                        mY3jR2 = mY3jR3;
                        mY3jR2.dUI84(null);
                        throw th;
                    }
                }
                j10 = lx1jI.J$0;
                p349lb.MY3jR mY3jR4 = (p349lb.MY3jR) lx1jI.L$0;
                ResultKt.throwOnFailure(obj);
                mY3jR = mY3jR4;
                Jg4Z0Io9 jg4Z0Io9 = eszJ2B0a;
                lx1jI.L$0 = mY3jR;
                lx1jI.J$0 = j10;
                lx1jI.label = 2;
                if (jg4Z0Io9.yiLiUsMh(j10, lx1jI) != coroutine_suspended) {
                    ivfTYNl.set(Long.MIN_VALUE);
                    bv3FS = new Bv3FS(null);
                    lx1jI.L$0 = mY3jR;
                    lx1jI.J$0 = j10;
                    lx1jI.label = 3;
                    if (kotlinx.coroutines.PxxW8Q1.eLbhX59K(j10, bv3FS, lx1jI) != coroutine_suspended) {
                        mY3jR2 = mY3jR;
                        Unit unit3 = Unit.INSTANCE;
                        mY3jR2.dUI84(null);
                        return new MY3jR(LNd998w.SUCCESS, str, i12, b10 == true ? 1 : 0);
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th4) {
                th = th4;
                mY3jR2 = mY3jR;
                mY3jR2.dUI84(null);
                throw th;
            }
        } catch (LV4CzgpJ unused) {
            return new MY3jR(LNd998w.TIMEOUT, "ClearAll timed out");
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            LNd998w lNd998w = LNd998w.ERROR;
            String message = e11.getMessage();
            if (message == null) {
                message = "ClearAll failed";
            }
            return new MY3jR(lNd998w, message);
        }
    }

    public final boolean jdF33N() {
        long j10 = ivfTYNl.get();
        return j10 != Long.MIN_VALUE && ((Number) q1ORKN.invoke()).longValue() - j10 < myMyVU();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object mK94T(int i10, String str, Continuation continuation) {
        O5Z56VT6 o5z56vt6;
        Jg4Z0Io9 jg4Z0Io9;
        if (continuation instanceof O5Z56VT6) {
            o5z56vt6 = (O5Z56VT6) continuation;
            int i11 = o5z56vt6.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                o5z56vt6.label = i11 - Integer.MIN_VALUE;
            } else {
                o5z56vt6 = new O5Z56VT6(continuation);
            }
        } else {
            o5z56vt6 = new O5Z56VT6(continuation);
        }
        Object objIvfTYNl = o5z56vt6.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = o5z56vt6.label;
        String str2 = null;
        try {
            if (i12 == 0) {
                ResultKt.throwOnFailure(objIvfTYNl);
                net.one97.paytm.pps.XR9Xco.eLbhX59K("step " + i10 + "/6 failed — FDSigner.clearAll so the SDK leaves in progress");
                long jCeTXybVl = ceTXybVl();
                try {
                    AXWzg4r aXWzg4r = new AXWzg4r(null);
                    o5z56vt6.L$0 = this;
                    o5z56vt6.L$1 = str;
                    o5z56vt6.I$0 = i10;
                    o5z56vt6.label = 1;
                    objIvfTYNl = kotlinx.coroutines.PxxW8Q1.ivfTYNl(jCeTXybVl, aXWzg4r, o5z56vt6);
                    if (objIvfTYNl == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    jg4Z0Io9 = this;
                    if (objIvfTYNl == null) {
                        str2 = "clearAll_timeout";
                    }
                } catch (Exception unused) {
                    jg4Z0Io9 = this;
                    str2 = "clearAll_failed";
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = o5z56vt6.I$0;
                str = (String) o5z56vt6.L$1;
                jg4Z0Io9 = (Jg4Z0Io9) o5z56vt6.L$0;
                try {
                    ResultKt.throwOnFailure(objIvfTYNl);
                    if (objIvfTYNl == null) {
                        str2 = "clearAll_timeout";
                    }
                } catch (Exception unused2) {
                    str2 = "clearAll_failed";
                }
            }
            if (str2 != null) {
                String str3 = str + "|" + str2;
                if (str3 != null) {
                    str = str3;
                }
            }
            return jg4Z0Io9.nyeBEo(i10, str);
        } catch (CancellationException e10) {
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object mTWLV(ZTkvew3 zTkvew3, Continuation continuation) {
        HicDZW hicDZW;
        if (continuation instanceof HicDZW) {
            hicDZW = (HicDZW) continuation;
            int i10 = hicDZW.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hicDZW.label = i10 - Integer.MIN_VALUE;
            } else {
                hicDZW = new HicDZW(continuation);
            }
        } else {
            hicDZW = new HicDZW(continuation);
        }
        Object objRjljd6i = hicDZW.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = hicDZW.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objRjljd6i);
                hicDZW.label = 1;
                objRjljd6i = zTkvew3.rjljd6i(hicDZW);
                if (objRjljd6i == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objRjljd6i);
            }
            return (AAnYcst) objRjljd6i;
        } catch (CancellationException unused) {
            FtzTzIH2.uTIfLNK0(hicDZW.get$context());
            net.one97.paytm.pps.XR9Xco.aXYSYCVY("signer init was cancelled (clearAll)");
            return new AAnYcst.MY3jR("Signer initialization cancelled");
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [T] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T] */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [T] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public final Object n84TFkA9(String str, boolean z10, Continuation continuation) {
        SFMiYa sFMiYa;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        String str2;
        long j10;
        Ref.ObjectRef objectRef4;
        ?? Take;
        ?? r10;
        if (continuation instanceof SFMiYa) {
            sFMiYa = (SFMiYa) continuation;
            int i10 = sFMiYa.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                sFMiYa.label = i10 - Integer.MIN_VALUE;
            } else {
                sFMiYa = new SFMiYa(continuation);
            }
        } else {
            sFMiYa = new SFMiYa(continuation);
        }
        Object obj = sFMiYa.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = sFMiYa.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                String strZDWsfFRp = net.one97.paytm.pps.LksRT6.eszJ2B0a.zDWsfFRp(z10);
                objectRef = new Ref.ObjectRef();
                objectRef2 = new Ref.ObjectRef();
                objectRef2.element = "success";
                objectRef3 = new Ref.ObjectRef();
                objectRef3.element = "0";
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    net.one97.paytm.pps.RFQ3AA8 rfq3aa8 = net.one97.paytm.pps.RFQ3AA8.eszJ2B0a;
                    sFMiYa.L$0 = strZDWsfFRp;
                    sFMiYa.L$1 = objectRef;
                    sFMiYa.L$2 = objectRef2;
                    sFMiYa.L$3 = objectRef3;
                    sFMiYa.L$4 = objectRef;
                    sFMiYa.J$0 = jCurrentTimeMillis;
                    sFMiYa.label = 1;
                    Object objRjljd6i = rfq3aa8.rjljd6i(str, sFMiYa);
                    if (objRjljd6i == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = strZDWsfFRp;
                    j10 = jCurrentTimeMillis;
                    objectRef4 = objectRef;
                    r10 = objRjljd6i;
                } catch (Exception e10) {
                    e = e10;
                    str2 = strZDWsfFRp;
                    j10 = jCurrentTimeMillis;
                    objectRef4 = objectRef;
                    objectRef2.element = "-2";
                    String message = e.getMessage();
                    if (message != null) {
                    }
                    if (Take == 0) {
                        Take = "";
                    }
                    objectRef3.element = Take;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = sFMiYa.J$0;
                objectRef = (Ref.ObjectRef) sFMiYa.L$4;
                objectRef3 = (Ref.ObjectRef) sFMiYa.L$3;
                objectRef2 = (Ref.ObjectRef) sFMiYa.L$2;
                objectRef4 = (Ref.ObjectRef) sFMiYa.L$1;
                str2 = (String) sFMiYa.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    r10 = obj;
                } catch (Exception e11) {
                    e = e11;
                    objectRef2.element = "-2";
                    String message2 = e.getMessage();
                    Take = message2 != null ? StringsKt.take(message2, 90) : 0;
                    if (Take == 0) {
                        Take = "";
                    }
                    objectRef3.element = Take;
                }
            }
            objectRef.element = r10;
            fe722t.XbU7b xbU7b = (fe722t.XbU7b) objectRef4.element;
            if (xbU7b == null || !xbU7b.aXYSYCVY()) {
                objectRef2.element = "failed";
                fe722t.XbU7b xbU7b2 = (fe722t.XbU7b) objectRef4.element;
                String strEszJ2B0a = xbU7b2 != null ? xbU7b2.eszJ2B0a() : null;
                if (strEszJ2B0a == null) {
                    strEszJ2B0a = "";
                }
                boolean zIsBlank = StringsKt.isBlank(strEszJ2B0a);
                ?? r11 = strEszJ2B0a;
                if (zIsBlank) {
                    r11 = "-1";
                }
                objectRef3.element = r11;
            }
            net.one97.paytm.pps.LksRT6.eszJ2B0a.q1ORKN((String) objectRef2.element, (String) objectRef3.element, str2, System.currentTimeMillis() - j10);
            fe722t.XbU7b xbU7b3 = (fe722t.XbU7b) objectRef4.element;
            return xbU7b3 == null ? new fe722t.XbU7b(false, (String) objectRef3.element, "", "") : xbU7b3;
        } catch (CancellationException e12) {
            throw e12;
        }
    }

    public final AAnYcst.MY3jR nyeBEo(int i10, String str) {
        net.one97.paytm.pps.XR9Xco.aXYSYCVY("step " + i10 + "/6 " + str);
        return new AAnYcst.MY3jR(str);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0119  */
    /* JADX WARN: Code duplicated, block: B:52:0x0198  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ad A[Catch: CancellationException -> 0x005a, Exception -> 0x01b2, TRY_LEAVE, TryCatch #7 {CancellationException -> 0x005a, blocks: (B:14:0x004e, B:53:0x01a1, B:55:0x01ad, B:45:0x0164, B:47:0x017f, B:49:0x0191), top: B:91:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:70:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01df  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object rJCQt16(net.one97.paytm.pps.RkdvoZ.MY3jR mY3jR, String str, boolean z10, Continuation continuation) {
        JQAVH jqavh;
        String strZDWsfFRp;
        String strValueOf;
        net.one97.paytm.pps.RkdvoZ.MY3jR mY3jR2;
        long j10;
        Ref.ObjectRef objectRef;
        String str2;
        Ref.ObjectRef objectRef2;
        T t10;
        String str3;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        Object obj;
        long jCurrentTimeMillis;
        String str4;
        Ref.ObjectRef objectRef6;
        String str5;
        Ref.ObjectRef objectRef7;
        Ref.ObjectRef objectRef8;
        Object objZPJpxWz;
        T t11;
        Ref.ObjectRef objectRef9;
        String message;
        String strTake;
        T t12;
        String str6 = str;
        if (continuation instanceof JQAVH) {
            jqavh = (JQAVH) continuation;
            int i10 = jqavh.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jqavh.label = i10 - Integer.MIN_VALUE;
            } else {
                jqavh = new JQAVH(continuation);
            }
        } else {
            jqavh = new JQAVH(continuation);
        }
        JQAVH jqavh2 = jqavh;
        Object obj2 = jqavh2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = jqavh2.label;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                if (i11 == 0) {
                                    ResultKt.throwOnFailure(obj2);
                                    strZDWsfFRp = net.one97.paytm.pps.LksRT6.eszJ2B0a.zDWsfFRp(z10);
                                    strValueOf = String.valueOf(mY3jR.aXYSYCVY());
                                    net.one97.paytm.pps.XR9Xco.eLbhX59K("getSignal " + net.one97.paytm.pps.XR9Xco.osx7Pl0E(E2EEnvelopeEncryptor.INNER_NONCE_KEY, mY3jR.eszJ2B0a()) + " deviceIdLen=" + str6.length());
                                    Ref.ObjectRef objectRef10 = new Ref.ObjectRef();
                                    objectRef10.element = "-1";
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    try {
                                        Function4 function4 = qLLw0g;
                                        String strEszJ2B0a = mY3jR.eszJ2B0a();
                                        mY3jR2 = mY3jR;
                                        try {
                                            jqavh2.L$0 = mY3jR2;
                                            jqavh2.L$1 = str6;
                                            jqavh2.L$2 = strZDWsfFRp;
                                            jqavh2.L$3 = strValueOf;
                                            jqavh2.L$4 = objectRef10;
                                            jqavh2.L$5 = objectRef10;
                                            jqavh2.J$0 = jCurrentTimeMillis2;
                                            jqavh2.label = 1;
                                            Object objInvoke = function4.invoke(strEszJ2B0a, str6, strValueOf, jqavh2);
                                            if (objInvoke != coroutine_suspended) {
                                                str2 = str6;
                                                objectRef2 = objectRef10;
                                                t10 = objInvoke;
                                                j10 = jCurrentTimeMillis2;
                                                objectRef = objectRef2;
                                            }
                                        } catch (Exception unused) {
                                            j10 = jCurrentTimeMillis2;
                                            objectRef = objectRef10;
                                            objectRef.element = "-2";
                                            str2 = str6;
                                        }
                                    } catch (Exception unused2) {
                                        mY3jR2 = mY3jR;
                                    }
                                    return coroutine_suspended;
                                }
                                if (i11 != 1) {
                                    if (i11 != 2) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    jCurrentTimeMillis = jqavh2.J$0;
                                    objectRef9 = (Ref.ObjectRef) jqavh2.L$4;
                                    objectRef8 = (Ref.ObjectRef) jqavh2.L$3;
                                    objectRef4 = (Ref.ObjectRef) jqavh2.L$2;
                                    objectRef7 = (Ref.ObjectRef) jqavh2.L$1;
                                    str5 = (String) jqavh2.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj2);
                                        obj = "";
                                        t11 = obj2;
                                        try {
                                            objectRef9.element = t11;
                                            if (StringsKt.isBlank((CharSequence) objectRef8.element)) {
                                                objectRef7.element = "-1";
                                                objectRef4.element = "-1";
                                            }
                                        } catch (Exception e10) {
                                            e = e10;
                                            objectRef7.element = "-2";
                                            message = e.getMessage();
                                            if (message != null) {
                                                strTake = StringsKt.take(message, 90);
                                            } else {
                                                strTake = null;
                                            }
                                            if (strTake == null) {
                                                t12 = obj;
                                            } else {
                                                t12 = strTake;
                                            }
                                            objectRef4.element = t12;
                                        }
                                    } catch (Exception e11) {
                                        e = e11;
                                        obj = "";
                                        objectRef7.element = "-2";
                                        message = e.getMessage();
                                        if (message != null) {
                                            strTake = StringsKt.take(message, 90);
                                        } else {
                                            strTake = null;
                                        }
                                        if (strTake == null) {
                                            t12 = obj;
                                        } else {
                                            t12 = strTake;
                                        }
                                        objectRef4.element = t12;
                                        net.one97.paytm.pps.LksRT6.eszJ2B0a.uTIfLNK0((String) objectRef7.element, (String) objectRef4.element, str5, System.currentTimeMillis() - jCurrentTimeMillis);
                                        return objectRef8.element;
                                    }
                                    net.one97.paytm.pps.LksRT6.eszJ2B0a.uTIfLNK0((String) objectRef7.element, (String) objectRef4.element, str5, System.currentTimeMillis() - jCurrentTimeMillis);
                                    return objectRef8.element;
                                }
                                j10 = jqavh2.J$0;
                                objectRef2 = (Ref.ObjectRef) jqavh2.L$5;
                                objectRef = (Ref.ObjectRef) jqavh2.L$4;
                                strValueOf = (String) jqavh2.L$3;
                                strZDWsfFRp = (String) jqavh2.L$2;
                                str2 = (String) jqavh2.L$1;
                                net.one97.paytm.pps.RkdvoZ.MY3jR mY3jR3 = (net.one97.paytm.pps.RkdvoZ.MY3jR) jqavh2.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj2);
                                    mY3jR2 = mY3jR3;
                                    t10 = obj2;
                                } catch (Exception unused3) {
                                    mY3jR2 = mY3jR3;
                                    str6 = str2;
                                    objectRef.element = "-2";
                                    str2 = str6;
                                    str3 = strZDWsfFRp;
                                    String str7 = strValueOf;
                                    long jCurrentTimeMillis3 = System.currentTimeMillis() - j10;
                                    if (StringsKt.isBlank((CharSequence) objectRef.element)) {
                                        objectRef.element = "-1";
                                    }
                                    net.one97.paytm.pps.LksRT6.eszJ2B0a.rjljd6i((String) objectRef.element, str3, jCurrentTimeMillis3);
                                    net.one97.paytm.pps.XR9Xco.zDWsfFRp("getSignal done " + net.one97.paytm.pps.XR9Xco.osx7Pl0E(E2EEnvelopeEncryptor.INNER_ATS_TOKEN_KEY, (String) objectRef.element));
                                    objectRef3 = new Ref.ObjectRef();
                                    objectRef3.element = "success";
                                    objectRef4 = new Ref.ObjectRef();
                                    objectRef4.element = "0";
                                    objectRef5 = new Ref.ObjectRef();
                                    objectRef5.element = "";
                                    net.one97.paytm.pps.RkdvoZ.MY3jR mY3jR4 = mY3jR2;
                                    obj = "";
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    net.one97.paytm.pps.RFQ3AA8 rfq3aa8 = net.one97.paytm.pps.RFQ3AA8.eszJ2B0a;
                                    String str8 = (String) objectRef.element;
                                    String strEszJ2B0a2 = mY3jR4.eszJ2B0a();
                                    String strEszJ2B0a3 = mY3jR4.eszJ2B0a();
                                    jqavh2.L$0 = str3;
                                    jqavh2.L$1 = objectRef3;
                                    jqavh2.L$2 = objectRef4;
                                    jqavh2.L$3 = objectRef5;
                                    jqavh2.L$4 = objectRef5;
                                    str4 = str3;
                                    jqavh2.L$5 = null;
                                    jqavh2.J$0 = jCurrentTimeMillis;
                                    jqavh2.label = 2;
                                    objectRef6 = objectRef5;
                                    objZPJpxWz = rfq3aa8.zPJpxWz(str8, strEszJ2B0a2, str2, strEszJ2B0a3, str7, jqavh2);
                                    if (objZPJpxWz != coroutine_suspended) {
                                        str5 = str4;
                                        objectRef7 = objectRef3;
                                        jCurrentTimeMillis = jCurrentTimeMillis;
                                        objectRef4 = objectRef4;
                                        objectRef8 = objectRef6;
                                        t11 = objZPJpxWz;
                                        objectRef9 = objectRef8;
                                        objectRef9.element = t11;
                                        if (StringsKt.isBlank((CharSequence) objectRef8.element)) {
                                            objectRef7.element = "-1";
                                            objectRef4.element = "-1";
                                        }
                                        net.one97.paytm.pps.LksRT6.eszJ2B0a.uTIfLNK0((String) objectRef7.element, (String) objectRef4.element, str5, System.currentTimeMillis() - jCurrentTimeMillis);
                                        return objectRef8.element;
                                    }
                                    return coroutine_suspended;
                                }
                                objZPJpxWz = rfq3aa8.zPJpxWz(str8, strEszJ2B0a2, str2, strEszJ2B0a3, str7, jqavh2);
                                if (objZPJpxWz != coroutine_suspended) {
                                    str5 = str4;
                                    objectRef7 = objectRef3;
                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                    objectRef4 = objectRef4;
                                    objectRef8 = objectRef6;
                                    t11 = objZPJpxWz;
                                    objectRef9 = objectRef8;
                                    objectRef9.element = t11;
                                    if (StringsKt.isBlank((CharSequence) objectRef8.element)) {
                                        objectRef7.element = "-1";
                                        objectRef4.element = "-1";
                                    }
                                    net.one97.paytm.pps.LksRT6.eszJ2B0a.uTIfLNK0((String) objectRef7.element, (String) objectRef4.element, str5, System.currentTimeMillis() - jCurrentTimeMillis);
                                    return objectRef8.element;
                                }
                                return coroutine_suspended;
                            } catch (Exception e12) {
                                e = e12;
                                str5 = str4;
                                objectRef7 = objectRef3;
                                objectRef4 = objectRef4;
                                objectRef8 = objectRef6;
                                objectRef7.element = "-2";
                                message = e.getMessage();
                                if (message != null) {
                                    strTake = StringsKt.take(message, 90);
                                } else {
                                    strTake = null;
                                }
                                if (strTake == null) {
                                    t12 = obj;
                                } else {
                                    t12 = strTake;
                                }
                                objectRef4.element = t12;
                                net.one97.paytm.pps.LksRT6.eszJ2B0a.uTIfLNK0((String) objectRef7.element, (String) objectRef4.element, str5, System.currentTimeMillis() - jCurrentTimeMillis);
                                return objectRef8.element;
                            }
                            jqavh2.L$5 = null;
                            jqavh2.J$0 = jCurrentTimeMillis;
                            jqavh2.label = 2;
                            objectRef6 = objectRef5;
                        } catch (Exception e13) {
                            e = e13;
                            objectRef6 = objectRef5;
                            str5 = str4;
                            objectRef7 = objectRef3;
                            objectRef8 = objectRef6;
                            objectRef7.element = "-2";
                            message = e.getMessage();
                            if (message != null) {
                                strTake = StringsKt.take(message, 90);
                            } else {
                                strTake = null;
                            }
                            if (strTake == null) {
                                t12 = obj;
                            } else {
                                t12 = strTake;
                            }
                            objectRef4.element = t12;
                            net.one97.paytm.pps.LksRT6.eszJ2B0a.uTIfLNK0((String) objectRef7.element, (String) objectRef4.element, str5, System.currentTimeMillis() - jCurrentTimeMillis);
                            return objectRef8.element;
                        }
                        net.one97.paytm.pps.RFQ3AA8 rfq3aa9 = net.one97.paytm.pps.RFQ3AA8.eszJ2B0a;
                        String str9 = (String) objectRef.element;
                        String strEszJ2B0a4 = mY3jR4.eszJ2B0a();
                        String strEszJ2B0a5 = mY3jR4.eszJ2B0a();
                        jqavh2.L$0 = str3;
                        jqavh2.L$1 = objectRef3;
                        jqavh2.L$2 = objectRef4;
                        jqavh2.L$3 = objectRef5;
                        jqavh2.L$4 = objectRef5;
                        str4 = str3;
                    } catch (Exception e14) {
                        e = e14;
                        str4 = str3;
                    }
                    objectRef2.element = t10;
                } catch (Exception unused4) {
                    str6 = str2;
                    objectRef.element = "-2";
                    str2 = str6;
                }
                str3 = strZDWsfFRp;
                String str10 = strValueOf;
                long jCurrentTimeMillis4 = System.currentTimeMillis() - j10;
                if (StringsKt.isBlank((CharSequence) objectRef.element)) {
                    objectRef.element = "-1";
                }
                net.one97.paytm.pps.LksRT6.eszJ2B0a.rjljd6i((String) objectRef.element, str3, jCurrentTimeMillis4);
                net.one97.paytm.pps.XR9Xco.zDWsfFRp("getSignal done " + net.one97.paytm.pps.XR9Xco.osx7Pl0E(E2EEnvelopeEncryptor.INNER_ATS_TOKEN_KEY, (String) objectRef.element));
                objectRef3 = new Ref.ObjectRef();
                objectRef3.element = "success";
                objectRef4 = new Ref.ObjectRef();
                objectRef4.element = "0";
                objectRef5 = new Ref.ObjectRef();
                objectRef5.element = "";
                net.one97.paytm.pps.RkdvoZ.MY3jR mY3jR5 = mY3jR2;
                obj = "";
                jCurrentTimeMillis = System.currentTimeMillis();
            } catch (CancellationException e15) {
                throw e15;
            }
        } catch (CancellationException e16) {
            throw e16;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009b A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x0030, B:37:0x0093, B:39:0x009b, B:41:0x00a4, B:43:0x00ac, B:44:0x00be), top: B:50:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a4 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x0030, B:37:0x0093, B:39:0x009b, B:41:0x00a4, B:43:0x00ac, B:44:0x00be), top: B:50:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ac A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x0030, B:37:0x0093, B:39:0x009b, B:41:0x00a4, B:43:0x00ac, B:44:0x00be), top: B:50:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00be A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x0030, B:37:0x0093, B:39:0x009b, B:41:0x00a4, B:43:0x00ac, B:44:0x00be), top: B:50:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rrOpSI(boolean z10, Continuation continuation) throws Throwable {
        RkdvoZ rkdvoZ;
        p349lb.MY3jR mY3jR;
        Throwable th2;
        p349lb.MY3jR mY3jR2;
        Object aAnYcst;
        if (continuation instanceof RkdvoZ) {
            rkdvoZ = (RkdvoZ) continuation;
            int i10 = rkdvoZ.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rkdvoZ.label = i10 - Integer.MIN_VALUE;
            } else {
                rkdvoZ = new RkdvoZ(continuation);
            }
        } else {
            rkdvoZ = new RkdvoZ(continuation);
        }
        Object obj = rkdvoZ.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rkdvoZ.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                mY3jR = eLbhX59K;
                rkdvoZ.L$0 = mY3jR;
                rkdvoZ.Z$0 = z10;
                rkdvoZ.label = 1;
                if (mY3jR.osx7Pl0E(null, rkdvoZ) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = rkdvoZ.Z$0;
                mY3jR2 = (p349lb.MY3jR) rkdvoZ.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        aAnYcst = new RFQ3AA8.MY3jR(AAnYcst.C1939AAnYcst.eszJ2B0a);
                    } else if (eszJ2B0a.jdF33N()) {
                        net.one97.paytm.pps.XR9Xco.aXYSYCVY("ensureSignerReady — last init failed recently, inside retry backoff");
                        aAnYcst = new RFQ3AA8.MY3jR(new AAnYcst.MY3jR("Signer init failed recently; retrying after backoff"));
                    } else {
                        net.one97.paytm.pps.XR9Xco.eLbhX59K("ensureSignerReady — starting new signer init");
                        final ZTkvew3 zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(aXYSYCVY, null, CWlPQz9u.LAZY, new IMpOqqn(z10, null), 1, null);
                        zDWsfFRp.set(zTkvew3AXYSYCVY);
                        zTkvew3AXYSYCVY.q1ORKN(new Function1() { // from class: net.one97.paytm.pps.JmXmcSi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Jg4Z0Io9.hOK23P5(zTkvew3AXYSYCVY, (Throwable) obj2);
                            }
                        });
                        zTkvew3AXYSYCVY.start();
                        aAnYcst = new RFQ3AA8.AAnYcst(zTkvew3AXYSYCVY);
                    }
                    mY3jR = mY3jR2;
                    mY3jR.dUI84(null);
                    return aAnYcst;
                } catch (Throwable th3) {
                    th2 = th3;
                    mY3jR2.dUI84(null);
                    throw th2;
                }
            }
            z10 = rkdvoZ.Z$0;
            p349lb.MY3jR mY3jR3 = (p349lb.MY3jR) rkdvoZ.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR = mY3jR3;
            ZTkvew3 zTkvew3 = (ZTkvew3) zDWsfFRp.get();
            if (zTkvew3 != null) {
                if (!zTkvew3.isActive()) {
                    zTkvew3 = null;
                }
                if (zTkvew3 != null) {
                    net.one97.paytm.pps.XR9Xco.eLbhX59K("ensureSignerReady — joining running signer init");
                    aAnYcst = new RFQ3AA8.AAnYcst(zTkvew3);
                }
                mY3jR.dUI84(null);
                return aAnYcst;
            }
            net.one97.paytm.pps.RFQ3AA8 rfq3aa8 = net.one97.paytm.pps.RFQ3AA8.eszJ2B0a;
            rkdvoZ.L$0 = mY3jR;
            rkdvoZ.Z$0 = z10;
            rkdvoZ.label = 2;
            Object objOsx7Pl0E = rfq3aa8.osx7Pl0E(rkdvoZ);
            if (objOsx7Pl0E != coroutine_suspended) {
                mY3jR2 = mY3jR;
                obj = objOsx7Pl0E;
                if (((Boolean) obj).booleanValue()) {
                    aAnYcst = new RFQ3AA8.MY3jR(AAnYcst.C1939AAnYcst.eszJ2B0a);
                } else if (eszJ2B0a.jdF33N()) {
                    net.one97.paytm.pps.XR9Xco.aXYSYCVY("ensureSignerReady — last init failed recently, inside retry backoff");
                    aAnYcst = new RFQ3AA8.MY3jR(new AAnYcst.MY3jR("Signer init failed recently; retrying after backoff"));
                } else {
                    net.one97.paytm.pps.XR9Xco.eLbhX59K("ensureSignerReady — starting new signer init");
                    final ZTkvew3 zTkvew3AXYSYCVY2 = kotlinx.coroutines.Lx1jI.aXYSYCVY(aXYSYCVY, null, CWlPQz9u.LAZY, new IMpOqqn(z10, null), 1, null);
                    zDWsfFRp.set(zTkvew3AXYSYCVY2);
                    zTkvew3AXYSYCVY2.q1ORKN(new Function1() { // from class: net.one97.paytm.pps.JmXmcSi
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Jg4Z0Io9.hOK23P5(zTkvew3AXYSYCVY2, (Throwable) obj2);
                        }
                    });
                    zTkvew3AXYSYCVY2.start();
                    aAnYcst = new RFQ3AA8.AAnYcst(zTkvew3AXYSYCVY2);
                }
                mY3jR = mY3jR2;
                mY3jR.dUI84(null);
                return aAnYcst;
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            th2 = th4;
            mY3jR2 = mY3jR;
            mY3jR2.dUI84(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object sVizei(N1vNRFSd n1vNRFSd, long j10, Continuation continuation) {
        XR9Xco xR9Xco;
        long j11;
        Object objEImdmIyv;
        N1vNRFSd n1vNRFSd2;
        long j12;
        long j13;
        if (continuation instanceof XR9Xco) {
            xR9Xco = (XR9Xco) continuation;
            int i10 = xR9Xco.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xR9Xco.label = i10 - Integer.MIN_VALUE;
            } else {
                xR9Xco = new XR9Xco(continuation);
            }
        } else {
            xR9Xco = new XR9Xco(continuation);
        }
        Object objELbhX59K = xR9Xco.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xR9Xco.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objELbhX59K);
                net.one97.paytm.pps.XR9Xco.eszJ2B0a("SIGN REQUEST START");
                net.one97.paytm.pps.XR9Xco.eLbhX59K("sign input url=" + n1vNRFSd.rjljd6i() + " method=" + n1vNRFSd.ivfTYNl() + " " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("payload", n1vNRFSd.dUI84()) + " " + net.one97.paytm.pps.XR9Xco.osx7Pl0E(E2EEnvelopeEncryptor.INNER_NONCE_KEY, n1vNRFSd.osx7Pl0E()) + " timestamp=" + n1vNRFSd.oZ7qYn() + " headerCount=" + n1vNRFSd.zDWsfFRp().size());
                long jLongValue = ((Number) q1ORKN.invoke()).longValue();
                long jEgsKh = egsKh();
                xR9Xco.L$0 = n1vNRFSd;
                j11 = j10;
                xR9Xco.J$0 = j11;
                xR9Xco.J$1 = jLongValue;
                xR9Xco.label = 1;
                objEImdmIyv = eImdmIyv(jEgsKh, false, xR9Xco);
                if (objEImdmIyv != coroutine_suspended) {
                    n1vNRFSd2 = n1vNRFSd;
                    j12 = jLongValue;
                }
                return coroutine_suspended;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j13 = xR9Xco.J$0;
                try {
                    ResultKt.throwOnFailure(objELbhX59K);
                    return (XbU7b) objELbhX59K;
                } catch (LV4CzgpJ unused) {
                    net.one97.paytm.pps.XR9Xco.aXYSYCVY("verifySign timed out after " + j13 + "ms");
                    return new XbU7b(LNd998w.VERIFY_SIGN_TIMEOUT, null, "Signing timed out", 2, null);
                }
            }
            j12 = xR9Xco.J$1;
            long j14 = xR9Xco.J$0;
            N1vNRFSd n1vNRFSd3 = (N1vNRFSd) xR9Xco.L$0;
            ResultKt.throwOnFailure(objELbhX59K);
            objEImdmIyv = objELbhX59K;
            n1vNRFSd2 = n1vNRFSd3;
            j11 = j14;
            AAnYcst aAnYcst = (AAnYcst) objEImdmIyv;
            if (Intrinsics.areEqual(aAnYcst, AAnYcst.C1939AAnYcst.eszJ2B0a)) {
                net.one97.paytm.pps.XR9Xco.zDWsfFRp("signer ready before verifySign");
                try {
                    H8UuVVi h8UuVVi = new H8UuVVi(n1vNRFSd2, j11, null);
                    xR9Xco.L$0 = null;
                    xR9Xco.J$0 = j11;
                    xR9Xco.label = 2;
                    objELbhX59K = kotlinx.coroutines.PxxW8Q1.eLbhX59K(j11, h8UuVVi, xR9Xco);
                    if (objELbhX59K != coroutine_suspended) {
                        j13 = j11;
                        return (XbU7b) objELbhX59K;
                    }
                    return coroutine_suspended;
                } catch (LV4CzgpJ unused2) {
                    j13 = j11;
                    net.one97.paytm.pps.XR9Xco.aXYSYCVY("verifySign timed out after " + j13 + "ms");
                    return new XbU7b(LNd998w.VERIFY_SIGN_TIMEOUT, null, "Signing timed out", 2, null);
                }
            }
            if (Intrinsics.areEqual(aAnYcst, AAnYcst.RFQ3AA8.eszJ2B0a)) {
                long jLongValue2 = ((Number) q1ORKN.invoke()).longValue() - j12;
                net.one97.paytm.pps.XR9Xco.aXYSYCVY("Protectt ready callback not received within " + jLongValue2 + "ms — no init, headers=-5");
                net.one97.paytm.pps.LksRT6.eszJ2B0a.qLLw0g(n1vNRFSd2.rjljd6i(), jLongValue2);
                return new XbU7b(LNd998w.SDK_NOT_READY, null, "Protectt SDK not ready", 2, null);
            }
            if (Intrinsics.areEqual(aAnYcst, AAnYcst.LNd998w.eszJ2B0a)) {
                net.one97.paytm.pps.XR9Xco.aXYSYCVY("signer not ready within API wait before verifySign");
                return new XbU7b(LNd998w.TIMEOUT, null, "Signer not ready within API wait", 2, null);
            }
            if (!(aAnYcst instanceof AAnYcst.MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            AAnYcst.MY3jR mY3jR = (AAnYcst.MY3jR) aAnYcst;
            net.one97.paytm.pps.XR9Xco.aXYSYCVY("signer init failed before verifySign: " + mY3jR.eszJ2B0a());
            return new XbU7b(LNd998w.INIT_FAILED, null, mY3jR.eszJ2B0a(), 2, null);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            net.one97.paytm.pps.XR9Xco.aXYSYCVY("verifySign exception: " + e11.getMessage());
            LNd998w lNd998w = LNd998w.VERIFY_SIGN_ERROR;
            String message = e11.getMessage();
            if (message == null) {
                message = "Signing failed";
            }
            return new XbU7b(lNd998w, null, message, 2, null);
        }
    }

    public final boolean wtGiK9b(String str) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(Intrinsics.areEqual(new JSONObject(str).optString("status"), "success")));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        return ((Boolean) objM429constructorimpl).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:34:0x0115  */
    /* JADX WARN: Code duplicated, block: B:37:0x0142  */
    /* JADX WARN: Code duplicated, block: B:40:0x0153 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0154  */
    /* JADX WARN: Code duplicated, block: B:44:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:47:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:50:0x01bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x01be  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:56:0x020f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0210  */
    /* JADX WARN: Code duplicated, block: B:60:0x0227  */
    /* JADX WARN: Code duplicated, block: B:64:0x023b  */
    /* JADX WARN: Code duplicated, block: B:67:0x024a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x026e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x00d3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x0154, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x01be, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x01ee, please report this as an issue */
    public final Object ydGaB1bU(boolean z10, Continuation continuation) {
        JmXmcSi jmXmcSi;
        String str;
        boolean z11;
        Jg4Z0Io9 jg4Z0Io9;
        net.one97.paytm.pps.RkdvoZ.MY3jR mY3jR;
        String str2;
        Jg4Z0Io9 jg4Z0Io10;
        net.one97.paytm.pps.RkdvoZ rkdvoZ;
        JSONObject jSONObjectEszJ2B0a;
        Jg4Z0Io9 jg4Z0Io11;
        Object objMK94T;
        String str3;
        Jg4Z0Io9 jg4Z0Io12;
        Object objMK94T2;
        Object objMK94T3;
        fe722t.XbU7b xbU7b;
        Object objOsx7Pl0E;
        fe722t.XbU7b xbU7b2;
        Jg4Z0Io9 jg4Z0Io13;
        String strEszJ2B0a;
        if (continuation instanceof JmXmcSi) {
            jmXmcSi = (JmXmcSi) continuation;
            int i10 = jmXmcSi.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jmXmcSi.label = i10 - Integer.MIN_VALUE;
            } else {
                jmXmcSi = new JmXmcSi(continuation);
            }
        } else {
            jmXmcSi = new JmXmcSi(continuation);
        }
        Object objRJCQt16 = jmXmcSi.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (jmXmcSi.label) {
            case 0:
                ResultKt.throwOnFailure(objRJCQt16);
                String str4 = (String) zPJpxWz.invoke();
                net.one97.paytm.pps.RkdvoZ rkdvoZ2 = net.one97.paytm.pps.RkdvoZ.eszJ2B0a;
                net.one97.paytm.pps.XR9Xco.ivfTYNl(1, "GET nonce → " + rkdvoZ2.ivfTYNl() + " deviceIdLen=" + str4.length());
                jmXmcSi.L$0 = this;
                jmXmcSi.L$1 = str4;
                jmXmcSi.Z$0 = z10;
                jmXmcSi.label = 1;
                Object objELbhX59K = rkdvoZ2.eLbhX59K(str4, jmXmcSi);
                if (objELbhX59K != coroutine_suspended) {
                    str = str4;
                    objRJCQt16 = objELbhX59K;
                    z11 = z10;
                    jg4Z0Io9 = this;
                    mY3jR = (net.one97.paytm.pps.RkdvoZ.MY3jR) objRJCQt16;
                    if (mY3jR == null) {
                        return jg4Z0Io9.nyeBEo(1, "step1_nonce:no response");
                    }
                    net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 1/6 nonce received " + net.one97.paytm.pps.XR9Xco.osx7Pl0E(E2EEnvelopeEncryptor.INNER_NONCE_KEY, mY3jR.eszJ2B0a()) + " timestampSec=" + mY3jR.aXYSYCVY());
                    net.one97.paytm.pps.XR9Xco.ivfTYNl(2, "FDAnalytics.getSignal + FDSigner.signerInit");
                    jmXmcSi.L$0 = jg4Z0Io9;
                    jmXmcSi.L$1 = str;
                    jmXmcSi.Z$0 = z11;
                    jmXmcSi.label = 2;
                    objRJCQt16 = jg4Z0Io9.rJCQt16(mY3jR, str, z11, jmXmcSi);
                    if (objRJCQt16 != coroutine_suspended) {
                        str2 = str;
                        jg4Z0Io10 = jg4Z0Io9;
                        String str5 = (String) objRJCQt16;
                        net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 2/6 signerInit envelope ready " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("envelope", str5));
                        net.one97.paytm.pps.XR9Xco.ivfTYNl(3, "build handshake POST body (channelId, key, encryptedRequest)");
                        rkdvoZ = net.one97.paytm.pps.RkdvoZ.eszJ2B0a;
                        jSONObjectEszJ2B0a = rkdvoZ.eszJ2B0a(str5);
                        if (jSONObjectEszJ2B0a == null) {
                            jmXmcSi.L$0 = null;
                            jmXmcSi.L$1 = null;
                            jmXmcSi.label = 3;
                            objMK94T = jg4Z0Io10.mK94T(3, "step3_envelope:invalid signerInit envelope", jmXmcSi);
                            if (objMK94T != coroutine_suspended) {
                                return objMK94T;
                            }
                        } else {
                            net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 3/6 handshake body ready channelId=" + jSONObjectEszJ2B0a.optString("channelId") + " " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("key", jSONObjectEszJ2B0a.optString("key")));
                            String strZDWsfFRp = rkdvoZ.zDWsfFRp();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("POST handshake → ");
                            sb2.append(strZDWsfFRp);
                            net.one97.paytm.pps.XR9Xco.ivfTYNl(4, sb2.toString());
                            jmXmcSi.L$0 = jg4Z0Io10;
                            jmXmcSi.L$1 = null;
                            jmXmcSi.Z$0 = z11;
                            jmXmcSi.label = 4;
                            objRJCQt16 = rkdvoZ.dUI84(str2, jSONObjectEszJ2B0a, jmXmcSi);
                            if (objRJCQt16 != coroutine_suspended) {
                                jg4Z0Io11 = jg4Z0Io10;
                                str3 = (String) objRJCQt16;
                                if (str3 == null) {
                                    jmXmcSi.L$0 = null;
                                    jmXmcSi.label = 5;
                                    objMK94T3 = jg4Z0Io11.mK94T(4, "step4_handshake:no response", jmXmcSi);
                                    if (objMK94T3 == coroutine_suspended) {
                                        return objMK94T3;
                                    }
                                } else {
                                    net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 4/6 handshake response len=" + str3.length() + " " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("handshake server response", str3));
                                    net.one97.paytm.pps.XR9Xco.ivfTYNl(5, "check handshake JSON status (only success goes to the SDK)");
                                    if (jg4Z0Io11.wtGiK9b(str3)) {
                                        net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 5/6 Bouncer handshake status success");
                                        net.one97.paytm.pps.XR9Xco.ivfTYNl(6, "FDSigner.signerHandshakeComplete + verify isHandshakeComplete");
                                        jmXmcSi.L$0 = jg4Z0Io11;
                                        jmXmcSi.label = 7;
                                        objRJCQt16 = jg4Z0Io11.n84TFkA9(str3, z11, jmXmcSi);
                                        if (objRJCQt16 != coroutine_suspended) {
                                            jg4Z0Io12 = jg4Z0Io11;
                                            xbU7b = (fe722t.XbU7b) objRJCQt16;
                                            net.one97.paytm.pps.RFQ3AA8 rfq3aa8 = net.one97.paytm.pps.RFQ3AA8.eszJ2B0a;
                                            jmXmcSi.L$0 = jg4Z0Io12;
                                            jmXmcSi.L$1 = xbU7b;
                                            jmXmcSi.label = 8;
                                            objOsx7Pl0E = rfq3aa8.osx7Pl0E(jmXmcSi);
                                            if (objOsx7Pl0E != coroutine_suspended) {
                                                xbU7b2 = xbU7b;
                                                objRJCQt16 = objOsx7Pl0E;
                                                jg4Z0Io13 = jg4Z0Io12;
                                                boolean zBooleanValue = ((Boolean) objRJCQt16).booleanValue();
                                                if (!xbU7b2.aXYSYCVY() && zBooleanValue) {
                                                    net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 6/6 handshake complete — signer READY result=" + xbU7b2);
                                                    return AAnYcst.C1939AAnYcst.eszJ2B0a;
                                                }
                                                strEszJ2B0a = xbU7b2.eszJ2B0a();
                                                if (StringsKt.isBlank(strEszJ2B0a)) {
                                                    strEszJ2B0a = "-1";
                                                }
                                                return jg4Z0Io13.nyeBEo(6, "step6_sdk:" + ((Object) strEszJ2B0a));
                                            }
                                        }
                                    } else {
                                        String str6 = "step5_bouncer_failed:" + jg4Z0Io11.eTQUrp(str3);
                                        jmXmcSi.L$0 = null;
                                        jmXmcSi.label = 6;
                                        objMK94T2 = jg4Z0Io11.mK94T(5, str6, jmXmcSi);
                                        if (objMK94T2 == coroutine_suspended) {
                                            return objMK94T2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                z11 = jmXmcSi.Z$0;
                str = (String) jmXmcSi.L$1;
                jg4Z0Io9 = (Jg4Z0Io9) jmXmcSi.L$0;
                ResultKt.throwOnFailure(objRJCQt16);
                mY3jR = (net.one97.paytm.pps.RkdvoZ.MY3jR) objRJCQt16;
                if (mY3jR == null) {
                    return jg4Z0Io9.nyeBEo(1, "step1_nonce:no response");
                }
                net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 1/6 nonce received " + net.one97.paytm.pps.XR9Xco.osx7Pl0E(E2EEnvelopeEncryptor.INNER_NONCE_KEY, mY3jR.eszJ2B0a()) + " timestampSec=" + mY3jR.aXYSYCVY());
                net.one97.paytm.pps.XR9Xco.ivfTYNl(2, "FDAnalytics.getSignal + FDSigner.signerInit");
                jmXmcSi.L$0 = jg4Z0Io9;
                jmXmcSi.L$1 = str;
                jmXmcSi.Z$0 = z11;
                jmXmcSi.label = 2;
                objRJCQt16 = jg4Z0Io9.rJCQt16(mY3jR, str, z11, jmXmcSi);
                if (objRJCQt16 != coroutine_suspended) {
                    str2 = str;
                    jg4Z0Io10 = jg4Z0Io9;
                    String str7 = (String) objRJCQt16;
                    net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 2/6 signerInit envelope ready " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("envelope", str7));
                    net.one97.paytm.pps.XR9Xco.ivfTYNl(3, "build handshake POST body (channelId, key, encryptedRequest)");
                    rkdvoZ = net.one97.paytm.pps.RkdvoZ.eszJ2B0a;
                    jSONObjectEszJ2B0a = rkdvoZ.eszJ2B0a(str7);
                    if (jSONObjectEszJ2B0a == null) {
                        jmXmcSi.L$0 = null;
                        jmXmcSi.L$1 = null;
                        jmXmcSi.label = 3;
                        objMK94T = jg4Z0Io10.mK94T(3, "step3_envelope:invalid signerInit envelope", jmXmcSi);
                        if (objMK94T != coroutine_suspended) {
                            return objMK94T;
                        }
                    } else {
                        net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 3/6 handshake body ready channelId=" + jSONObjectEszJ2B0a.optString("channelId") + " " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("key", jSONObjectEszJ2B0a.optString("key")));
                        String strZDWsfFRp2 = rkdvoZ.zDWsfFRp();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("POST handshake → ");
                        sb3.append(strZDWsfFRp2);
                        net.one97.paytm.pps.XR9Xco.ivfTYNl(4, sb3.toString());
                        jmXmcSi.L$0 = jg4Z0Io10;
                        jmXmcSi.L$1 = null;
                        jmXmcSi.Z$0 = z11;
                        jmXmcSi.label = 4;
                        objRJCQt16 = rkdvoZ.dUI84(str2, jSONObjectEszJ2B0a, jmXmcSi);
                        if (objRJCQt16 != coroutine_suspended) {
                            jg4Z0Io11 = jg4Z0Io10;
                            str3 = (String) objRJCQt16;
                            if (str3 == null) {
                                jmXmcSi.L$0 = null;
                                jmXmcSi.label = 5;
                                objMK94T3 = jg4Z0Io11.mK94T(4, "step4_handshake:no response", jmXmcSi);
                                if (objMK94T3 == coroutine_suspended) {
                                    return objMK94T3;
                                }
                            } else {
                                net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 4/6 handshake response len=" + str3.length() + " " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("handshake server response", str3));
                                net.one97.paytm.pps.XR9Xco.ivfTYNl(5, "check handshake JSON status (only success goes to the SDK)");
                                if (jg4Z0Io11.wtGiK9b(str3)) {
                                    String str8 = "step5_bouncer_failed:" + jg4Z0Io11.eTQUrp(str3);
                                    jmXmcSi.L$0 = null;
                                    jmXmcSi.label = 6;
                                    objMK94T2 = jg4Z0Io11.mK94T(5, str8, jmXmcSi);
                                    if (objMK94T2 == coroutine_suspended) {
                                        return objMK94T2;
                                    }
                                } else {
                                    net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 5/6 Bouncer handshake status success");
                                    net.one97.paytm.pps.XR9Xco.ivfTYNl(6, "FDSigner.signerHandshakeComplete + verify isHandshakeComplete");
                                    jmXmcSi.L$0 = jg4Z0Io11;
                                    jmXmcSi.label = 7;
                                    objRJCQt16 = jg4Z0Io11.n84TFkA9(str3, z11, jmXmcSi);
                                    if (objRJCQt16 != coroutine_suspended) {
                                        jg4Z0Io12 = jg4Z0Io11;
                                        xbU7b = (fe722t.XbU7b) objRJCQt16;
                                        net.one97.paytm.pps.RFQ3AA8 rfq3aa9 = net.one97.paytm.pps.RFQ3AA8.eszJ2B0a;
                                        jmXmcSi.L$0 = jg4Z0Io12;
                                        jmXmcSi.L$1 = xbU7b;
                                        jmXmcSi.label = 8;
                                        objOsx7Pl0E = rfq3aa9.osx7Pl0E(jmXmcSi);
                                        if (objOsx7Pl0E != coroutine_suspended) {
                                            xbU7b2 = xbU7b;
                                            objRJCQt16 = objOsx7Pl0E;
                                            jg4Z0Io13 = jg4Z0Io12;
                                            boolean zBooleanValue2 = ((Boolean) objRJCQt16).booleanValue();
                                            if (!xbU7b2.aXYSYCVY()) {
                                            }
                                            strEszJ2B0a = xbU7b2.eszJ2B0a();
                                            if (StringsKt.isBlank(strEszJ2B0a)) {
                                                strEszJ2B0a = "-1";
                                            }
                                            return jg4Z0Io13.nyeBEo(6, "step6_sdk:" + ((Object) strEszJ2B0a));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 2:
                z11 = jmXmcSi.Z$0;
                str2 = (String) jmXmcSi.L$1;
                jg4Z0Io10 = (Jg4Z0Io9) jmXmcSi.L$0;
                ResultKt.throwOnFailure(objRJCQt16);
                String str9 = (String) objRJCQt16;
                net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 2/6 signerInit envelope ready " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("envelope", str9));
                net.one97.paytm.pps.XR9Xco.ivfTYNl(3, "build handshake POST body (channelId, key, encryptedRequest)");
                rkdvoZ = net.one97.paytm.pps.RkdvoZ.eszJ2B0a;
                jSONObjectEszJ2B0a = rkdvoZ.eszJ2B0a(str9);
                if (jSONObjectEszJ2B0a == null) {
                    jmXmcSi.L$0 = null;
                    jmXmcSi.L$1 = null;
                    jmXmcSi.label = 3;
                    objMK94T = jg4Z0Io10.mK94T(3, "step3_envelope:invalid signerInit envelope", jmXmcSi);
                    if (objMK94T != coroutine_suspended) {
                        return objMK94T;
                    }
                } else {
                    net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 3/6 handshake body ready channelId=" + jSONObjectEszJ2B0a.optString("channelId") + " " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("key", jSONObjectEszJ2B0a.optString("key")));
                    String strZDWsfFRp3 = rkdvoZ.zDWsfFRp();
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("POST handshake → ");
                    sb4.append(strZDWsfFRp3);
                    net.one97.paytm.pps.XR9Xco.ivfTYNl(4, sb4.toString());
                    jmXmcSi.L$0 = jg4Z0Io10;
                    jmXmcSi.L$1 = null;
                    jmXmcSi.Z$0 = z11;
                    jmXmcSi.label = 4;
                    objRJCQt16 = rkdvoZ.dUI84(str2, jSONObjectEszJ2B0a, jmXmcSi);
                    if (objRJCQt16 != coroutine_suspended) {
                        jg4Z0Io11 = jg4Z0Io10;
                        str3 = (String) objRJCQt16;
                        if (str3 == null) {
                            jmXmcSi.L$0 = null;
                            jmXmcSi.label = 5;
                            objMK94T3 = jg4Z0Io11.mK94T(4, "step4_handshake:no response", jmXmcSi);
                            if (objMK94T3 == coroutine_suspended) {
                                return objMK94T3;
                            }
                        } else {
                            net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 4/6 handshake response len=" + str3.length() + " " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("handshake server response", str3));
                            net.one97.paytm.pps.XR9Xco.ivfTYNl(5, "check handshake JSON status (only success goes to the SDK)");
                            if (jg4Z0Io11.wtGiK9b(str3)) {
                                String str10 = "step5_bouncer_failed:" + jg4Z0Io11.eTQUrp(str3);
                                jmXmcSi.L$0 = null;
                                jmXmcSi.label = 6;
                                objMK94T2 = jg4Z0Io11.mK94T(5, str10, jmXmcSi);
                                if (objMK94T2 == coroutine_suspended) {
                                    return objMK94T2;
                                }
                            } else {
                                net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 5/6 Bouncer handshake status success");
                                net.one97.paytm.pps.XR9Xco.ivfTYNl(6, "FDSigner.signerHandshakeComplete + verify isHandshakeComplete");
                                jmXmcSi.L$0 = jg4Z0Io11;
                                jmXmcSi.label = 7;
                                objRJCQt16 = jg4Z0Io11.n84TFkA9(str3, z11, jmXmcSi);
                                if (objRJCQt16 != coroutine_suspended) {
                                    jg4Z0Io12 = jg4Z0Io11;
                                    xbU7b = (fe722t.XbU7b) objRJCQt16;
                                    net.one97.paytm.pps.RFQ3AA8 rfq3aa10 = net.one97.paytm.pps.RFQ3AA8.eszJ2B0a;
                                    jmXmcSi.L$0 = jg4Z0Io12;
                                    jmXmcSi.L$1 = xbU7b;
                                    jmXmcSi.label = 8;
                                    objOsx7Pl0E = rfq3aa10.osx7Pl0E(jmXmcSi);
                                    if (objOsx7Pl0E != coroutine_suspended) {
                                        xbU7b2 = xbU7b;
                                        objRJCQt16 = objOsx7Pl0E;
                                        jg4Z0Io13 = jg4Z0Io12;
                                        boolean zBooleanValue3 = ((Boolean) objRJCQt16).booleanValue();
                                        if (!xbU7b2.aXYSYCVY()) {
                                        }
                                        strEszJ2B0a = xbU7b2.eszJ2B0a();
                                        if (StringsKt.isBlank(strEszJ2B0a)) {
                                            strEszJ2B0a = "-1";
                                        }
                                        return jg4Z0Io13.nyeBEo(6, "step6_sdk:" + ((Object) strEszJ2B0a));
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 3:
                ResultKt.throwOnFailure(objRJCQt16);
                return objRJCQt16;
            case 4:
                z11 = jmXmcSi.Z$0;
                jg4Z0Io11 = (Jg4Z0Io9) jmXmcSi.L$0;
                ResultKt.throwOnFailure(objRJCQt16);
                str3 = (String) objRJCQt16;
                if (str3 == null) {
                    jmXmcSi.L$0 = null;
                    jmXmcSi.label = 5;
                    objMK94T3 = jg4Z0Io11.mK94T(4, "step4_handshake:no response", jmXmcSi);
                    if (objMK94T3 == coroutine_suspended) {
                        return objMK94T3;
                    }
                } else {
                    net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 4/6 handshake response len=" + str3.length() + " " + net.one97.paytm.pps.XR9Xco.osx7Pl0E("handshake server response", str3));
                    net.one97.paytm.pps.XR9Xco.ivfTYNl(5, "check handshake JSON status (only success goes to the SDK)");
                    if (jg4Z0Io11.wtGiK9b(str3)) {
                        String str11 = "step5_bouncer_failed:" + jg4Z0Io11.eTQUrp(str3);
                        jmXmcSi.L$0 = null;
                        jmXmcSi.label = 6;
                        objMK94T2 = jg4Z0Io11.mK94T(5, str11, jmXmcSi);
                        if (objMK94T2 == coroutine_suspended) {
                            return objMK94T2;
                        }
                    } else {
                        net.one97.paytm.pps.XR9Xco.zDWsfFRp("step 5/6 Bouncer handshake status success");
                        net.one97.paytm.pps.XR9Xco.ivfTYNl(6, "FDSigner.signerHandshakeComplete + verify isHandshakeComplete");
                        jmXmcSi.L$0 = jg4Z0Io11;
                        jmXmcSi.label = 7;
                        objRJCQt16 = jg4Z0Io11.n84TFkA9(str3, z11, jmXmcSi);
                        if (objRJCQt16 != coroutine_suspended) {
                            jg4Z0Io12 = jg4Z0Io11;
                            xbU7b = (fe722t.XbU7b) objRJCQt16;
                            net.one97.paytm.pps.RFQ3AA8 rfq3aa11 = net.one97.paytm.pps.RFQ3AA8.eszJ2B0a;
                            jmXmcSi.L$0 = jg4Z0Io12;
                            jmXmcSi.L$1 = xbU7b;
                            jmXmcSi.label = 8;
                            objOsx7Pl0E = rfq3aa11.osx7Pl0E(jmXmcSi);
                            if (objOsx7Pl0E != coroutine_suspended) {
                                xbU7b2 = xbU7b;
                                objRJCQt16 = objOsx7Pl0E;
                                jg4Z0Io13 = jg4Z0Io12;
                                boolean zBooleanValue4 = ((Boolean) objRJCQt16).booleanValue();
                                if (!xbU7b2.aXYSYCVY()) {
                                }
                                strEszJ2B0a = xbU7b2.eszJ2B0a();
                                if (StringsKt.isBlank(strEszJ2B0a)) {
                                    strEszJ2B0a = "-1";
                                }
                                return jg4Z0Io13.nyeBEo(6, "step6_sdk:" + ((Object) strEszJ2B0a));
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 5:
                ResultKt.throwOnFailure(objRJCQt16);
                return objRJCQt16;
            case 6:
                ResultKt.throwOnFailure(objRJCQt16);
                return objRJCQt16;
            case 7:
                jg4Z0Io12 = (Jg4Z0Io9) jmXmcSi.L$0;
                ResultKt.throwOnFailure(objRJCQt16);
                xbU7b = (fe722t.XbU7b) objRJCQt16;
                net.one97.paytm.pps.RFQ3AA8 rfq3aa12 = net.one97.paytm.pps.RFQ3AA8.eszJ2B0a;
                jmXmcSi.L$0 = jg4Z0Io12;
                jmXmcSi.L$1 = xbU7b;
                jmXmcSi.label = 8;
                objOsx7Pl0E = rfq3aa12.osx7Pl0E(jmXmcSi);
                if (objOsx7Pl0E != coroutine_suspended) {
                    xbU7b2 = xbU7b;
                    objRJCQt16 = objOsx7Pl0E;
                    jg4Z0Io13 = jg4Z0Io12;
                    boolean zBooleanValue5 = ((Boolean) objRJCQt16).booleanValue();
                    if (!xbU7b2.aXYSYCVY()) {
                    }
                    strEszJ2B0a = xbU7b2.eszJ2B0a();
                    if (StringsKt.isBlank(strEszJ2B0a)) {
                        strEszJ2B0a = "-1";
                    }
                    return jg4Z0Io13.nyeBEo(6, "step6_sdk:" + ((Object) strEszJ2B0a));
                }
                return coroutine_suspended;
            case 8:
                xbU7b2 = (fe722t.XbU7b) jmXmcSi.L$1;
                jg4Z0Io13 = (Jg4Z0Io9) jmXmcSi.L$0;
                ResultKt.throwOnFailure(objRJCQt16);
                boolean zBooleanValue6 = ((Boolean) objRJCQt16).booleanValue();
                if (!xbU7b2.aXYSYCVY()) {
                }
                strEszJ2B0a = xbU7b2.eszJ2B0a();
                if (StringsKt.isBlank(strEszJ2B0a)) {
                    strEszJ2B0a = "-1";
                }
                return jg4Z0Io13.nyeBEo(6, "step6_sdk:" + ((Object) strEszJ2B0a));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object yiLiUsMh(long j10, Continuation continuation) {
        PGzD6265 pGzD6265;
        if (continuation instanceof PGzD6265) {
            pGzD6265 = (PGzD6265) continuation;
            int i10 = pGzD6265.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pGzD6265.label = i10 - Integer.MIN_VALUE;
            } else {
                pGzD6265 = new PGzD6265(continuation);
            }
        } else {
            pGzD6265 = new PGzD6265(continuation);
        }
        Object objIvfTYNl = pGzD6265.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = pGzD6265.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objIvfTYNl);
            ZTkvew3 zTkvew3 = (ZTkvew3) zDWsfFRp.getAndSet(null);
            if (zTkvew3 == null) {
                return Unit.INSTANCE;
            }
            if (!zTkvew3.isActive()) {
                return Unit.INSTANCE;
            }
            net.one97.paytm.pps.XR9Xco.eLbhX59K("clearAll — cancelling running signer init");
            IDClkQ0.MY3jR.eszJ2B0a(zTkvew3, null, 1, null);
            AliKj1I aliKj1I = new AliKj1I(zTkvew3, null);
            pGzD6265.J$0 = j10;
            pGzD6265.label = 1;
            objIvfTYNl = kotlinx.coroutines.PxxW8Q1.ivfTYNl(j10, aliKj1I, pGzD6265);
            if (objIvfTYNl == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = pGzD6265.J$0;
            ResultKt.throwOnFailure(objIvfTYNl);
        }
        if (objIvfTYNl == null) {
            net.one97.paytm.pps.XR9Xco.aXYSYCVY("clearAll — running signer init did not stop within " + j10 + "ms");
        }
        return Unit.INSTANCE;
    }

    public final QLaNltKD z3luKc() {
        return YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.aXYSYCVY()));
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final LNd998w eszJ2B0a;

        public MY3jR(LNd998w status, String str) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.eszJ2B0a = status;
            this.aXYSYCVY = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ClearResponse(status=" + this.eszJ2B0a + ", errorMessage=" + this.aXYSYCVY + ")";
        }

        public /* synthetic */ MY3jR(LNd998w lNd998w, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(lNd998w, (i10 & 2) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class XbU7b {
        public final W7Cnq5 aXYSYCVY;
        public final String eLbhX59K;
        public final LNd998w eszJ2B0a;

        public XbU7b(LNd998w status, W7Cnq5 w7Cnq5, String str) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.eszJ2B0a = status;
            this.aXYSYCVY = w7Cnq5;
            this.eLbhX59K = str;
        }

        public final W7Cnq5 aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final LNd998w eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof XbU7b)) {
                return false;
            }
            XbU7b xbU7b = (XbU7b) obj;
            return this.eszJ2B0a == xbU7b.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xbU7b.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            W7Cnq5 w7Cnq5 = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (w7Cnq5 == null ? 0 : w7Cnq5.hashCode())) * 31;
            String str = this.eLbhX59K;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "SignResponse(status=" + this.eszJ2B0a + ", signedPayload=" + this.aXYSYCVY + ", errorMessage=" + this.eLbhX59K + ")";
        }

        public /* synthetic */ XbU7b(LNd998w lNd998w, W7Cnq5 w7Cnq5, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(lNd998w, (i10 & 2) != 0 ? null : w7Cnq5, (i10 & 4) != 0 ? null : str);
        }
    }
}
