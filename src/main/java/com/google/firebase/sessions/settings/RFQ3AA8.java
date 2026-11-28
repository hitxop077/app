package com.google.firebase.sessions.settings;

import android.os.Build;
import androidx.datastore.core.HicDZW;
import com.google.firebase.sessions.O5Z56VT6;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements GU39Hcg {
    public static final MY3jR dUI84 = new MY3jR(null);
    public final R.GU39Hcg aXYSYCVY;
    public final com.google.firebase.sessions.AAnYcst eLbhX59K;
    public final CoroutineContext eszJ2B0a;
    public final Lazy ivfTYNl;
    public final p349lb.MY3jR osx7Pl0E;
    public final com.google.firebase.sessions.settings.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ HicDZW $dataStore;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(HicDZW hicDZW) {
            super(0);
            this.$dataStore = hicDZW;
        }

        @Override // kotlin.jvm.functions.Function0
        public final W7Cnq5 invoke() {
            return new W7Cnq5(this.$dataStore);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = RFQ3AA8.this.new LNd998w(continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:43:0x00f8 A[PHI: r0 r1
  0x00f8: PHI (r0v8 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r0v4 kotlin.jvm.internal.Ref$ObjectRef)
  (r0v4 kotlin.jvm.internal.Ref$ObjectRef)
  (r0v10 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:39:0x00db, B:41:0x00f4, B:10:0x0032] A[DONT_GENERATE, DONT_INLINE]
  0x00f8: PHI (r1v11 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r1v6 kotlin.jvm.internal.Ref$ObjectRef)
  (r1v6 kotlin.jvm.internal.Ref$ObjectRef)
  (r1v15 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:39:0x00db, B:41:0x00f4, B:10:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:45:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:48:0x0118 A[PHI: r0
  0x0118: PHI (r0v11 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r0v8 kotlin.jvm.internal.Ref$ObjectRef)
  (r0v8 kotlin.jvm.internal.Ref$ObjectRef)
  (r0v15 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:44:0x00fc, B:46:0x0115, B:9:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:50:0x011e  */
        /* JADX WARN: Code duplicated, block: B:54:0x013b  */
        /* JADX WARN: Code duplicated, block: B:56:0x013e  */
        /* JADX WARN: Code duplicated, block: B:59:0x015b  */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x0135, code lost:
        
            if (r12.zPJpxWz(r0, r11) == r4) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x0176, code lost:
        
            if (r12.qLLw0g(r0, r11) == r4) goto L61;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v9, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Double] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) throws org.json.JSONException {
            /*
                Method dump skipped, instruction units count: 398
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.RFQ3AA8.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JSONObject jSONObject, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(jSONObject, continuation)).invokeSuspend(Unit.INSTANCE);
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
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.sessions.settings.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0896RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C0896RFQ3AA8(Continuation<? super C0896RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.aXYSYCVY(this);
        }
    }

    public RFQ3AA8(CoroutineContext backgroundDispatcher, R.GU39Hcg firebaseInstallationsApi, com.google.firebase.sessions.AAnYcst appInfo, com.google.firebase.sessions.settings.MY3jR configsFetcher, HicDZW dataStore) {
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(firebaseInstallationsApi, "firebaseInstallationsApi");
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(configsFetcher, "configsFetcher");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.eszJ2B0a = backgroundDispatcher;
        this.aXYSYCVY = firebaseInstallationsApi;
        this.eLbhX59K = appInfo;
        this.zDWsfFRp = configsFetcher;
        this.ivfTYNl = LazyKt.lazy(new AAnYcst(dataStore));
        this.osx7Pl0E = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c0 A[Catch: all -> 0x004d, TRY_LEAVE, TryCatch #2 {all -> 0x004d, blocks: (B:21:0x0048, B:47:0x00b2, B:49:0x00c0, B:52:0x00c6), top: B:64:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c6 A[Catch: all -> 0x004d, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x004d, blocks: (B:21:0x0048, B:47:0x00b2, B:49:0x00c0, B:52:0x00c6), top: B:64:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x013e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.firebase.sessions.settings.GU39Hcg
    public Object aXYSYCVY(Continuation continuation) throws Throwable {
        C0896RFQ3AA8 c0896rfq3aa8;
        p349lb.MY3jR mY3jR;
        RFQ3AA8 rfq3aa8;
        p349lb.MY3jR mY3jR2;
        Throwable th2;
        p349lb.MY3jR mY3jR3;
        String strAXYSYCVY;
        Map mapMapOf;
        com.google.firebase.sessions.settings.MY3jR mY3jR4;
        LNd998w lNd998w;
        N1vNRFSd n1vNRFSd;
        if (continuation instanceof C0896RFQ3AA8) {
            c0896rfq3aa8 = (C0896RFQ3AA8) continuation;
            int i10 = c0896rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0896rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                c0896rfq3aa8 = new C0896RFQ3AA8(continuation);
            }
        } else {
            c0896rfq3aa8 = new C0896RFQ3AA8(continuation);
        }
        Object obj = c0896rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c0896rfq3aa8.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.osx7Pl0E.ivfTYNl() && !osx7Pl0E().zDWsfFRp()) {
                    return Unit.INSTANCE;
                }
                mY3jR = this.osx7Pl0E;
                c0896rfq3aa8.L$0 = this;
                c0896rfq3aa8.L$1 = mY3jR;
                c0896rfq3aa8.label = 1;
                if (mY3jR.osx7Pl0E(null, c0896rfq3aa8) != coroutine_suspended) {
                    rfq3aa8 = this;
                }
                return coroutine_suspended;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mY3jR2 = (p349lb.MY3jR) c0896rfq3aa8.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Unit unit = Unit.INSTANCE;
                        mY3jR2.dUI84(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th2 = th3;
                        mY3jR2.dUI84(null);
                        throw th2;
                    }
                }
                mY3jR3 = (p349lb.MY3jR) c0896rfq3aa8.L$1;
                rfq3aa8 = (RFQ3AA8) c0896rfq3aa8.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    strAXYSYCVY = ((O5Z56VT6) obj).aXYSYCVY();
                    if (Intrinsics.areEqual(strAXYSYCVY, "")) {
                        Unit unit2 = Unit.INSTANCE;
                        mY3jR3.dUI84(null);
                        return unit2;
                    }
                    Pair pair = TuplesKt.to("X-Crashlytics-Installation-ID", strAXYSYCVY);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format("%s/%s", Arrays.copyOf(new Object[]{Build.MANUFACTURER, Build.MODEL}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                    Pair pair2 = TuplesKt.to("X-Crashlytics-Device-Model", rfq3aa8.dUI84(str));
                    String INCREMENTAL = Build.VERSION.INCREMENTAL;
                    Intrinsics.checkNotNullExpressionValue(INCREMENTAL, "INCREMENTAL");
                    Pair pair3 = TuplesKt.to("X-Crashlytics-OS-Build-Version", rfq3aa8.dUI84(INCREMENTAL));
                    String RELEASE = Build.VERSION.RELEASE;
                    Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
                    mapMapOf = MapsKt.mapOf(pair, pair2, pair3, TuplesKt.to("X-Crashlytics-OS-Display-Version", rfq3aa8.dUI84(RELEASE)), TuplesKt.to("X-Crashlytics-API-Client-Version", rfq3aa8.eLbhX59K.osx7Pl0E()));
                    mY3jR4 = rfq3aa8.zDWsfFRp;
                    lNd998w = rfq3aa8.new LNd998w(null);
                    n1vNRFSd = new N1vNRFSd(null);
                    c0896rfq3aa8.L$0 = mY3jR3;
                    c0896rfq3aa8.L$1 = null;
                    c0896rfq3aa8.label = 3;
                    if (mY3jR4.eszJ2B0a(mapMapOf, lNd998w, n1vNRFSd, c0896rfq3aa8) != coroutine_suspended) {
                        mY3jR2 = mY3jR3;
                        Unit unit3 = Unit.INSTANCE;
                        mY3jR2.dUI84(null);
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                } catch (Throwable th4) {
                    th2 = th4;
                    mY3jR2 = mY3jR3;
                    mY3jR2.dUI84(null);
                    throw th2;
                }
            }
            p349lb.MY3jR mY3jR5 = (p349lb.MY3jR) c0896rfq3aa8.L$1;
            rfq3aa8 = (RFQ3AA8) c0896rfq3aa8.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR = mY3jR5;
            if (!rfq3aa8.osx7Pl0E().zDWsfFRp()) {
                Unit unit4 = Unit.INSTANCE;
                mY3jR.dUI84(null);
                return unit4;
            }
            O5Z56VT6.MY3jR mY3jR6 = O5Z56VT6.eLbhX59K;
            R.GU39Hcg gU39Hcg = rfq3aa8.aXYSYCVY;
            c0896rfq3aa8.L$0 = rfq3aa8;
            c0896rfq3aa8.L$1 = mY3jR;
            c0896rfq3aa8.label = 2;
            Object objEszJ2B0a = mY3jR6.eszJ2B0a(gU39Hcg, c0896rfq3aa8);
            if (objEszJ2B0a != coroutine_suspended) {
                mY3jR3 = mY3jR;
                obj = objEszJ2B0a;
                strAXYSYCVY = ((O5Z56VT6) obj).aXYSYCVY();
                if (Intrinsics.areEqual(strAXYSYCVY, "")) {
                    Unit unit5 = Unit.INSTANCE;
                    mY3jR3.dUI84(null);
                    return unit5;
                }
                Pair pair4 = TuplesKt.to("X-Crashlytics-Installation-ID", strAXYSYCVY);
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{Build.MANUFACTURER, Build.MODEL}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                Pair pair5 = TuplesKt.to("X-Crashlytics-Device-Model", rfq3aa8.dUI84(str2));
                String INCREMENTAL2 = Build.VERSION.INCREMENTAL;
                Intrinsics.checkNotNullExpressionValue(INCREMENTAL2, "INCREMENTAL");
                Pair pair6 = TuplesKt.to("X-Crashlytics-OS-Build-Version", rfq3aa8.dUI84(INCREMENTAL2));
                String RELEASE2 = Build.VERSION.RELEASE;
                Intrinsics.checkNotNullExpressionValue(RELEASE2, "RELEASE");
                mapMapOf = MapsKt.mapOf(pair4, pair5, pair6, TuplesKt.to("X-Crashlytics-OS-Display-Version", rfq3aa8.dUI84(RELEASE2)), TuplesKt.to("X-Crashlytics-API-Client-Version", rfq3aa8.eLbhX59K.osx7Pl0E()));
                mY3jR4 = rfq3aa8.zDWsfFRp;
                lNd998w = rfq3aa8.new LNd998w(null);
                n1vNRFSd = new N1vNRFSd(null);
                c0896rfq3aa8.L$0 = mY3jR3;
                c0896rfq3aa8.L$1 = null;
                c0896rfq3aa8.label = 3;
                if (mY3jR4.eszJ2B0a(mapMapOf, lNd998w, n1vNRFSd, c0896rfq3aa8) != coroutine_suspended) {
                    mY3jR2 = mY3jR3;
                    Unit unit6 = Unit.INSTANCE;
                    mY3jR2.dUI84(null);
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        } catch (Throwable th5) {
            mY3jR2 = mY3jR;
            th2 = th5;
            mY3jR2.dUI84(null);
            throw th2;
        }
    }

    public final String dUI84(String str) {
        return new Regex("/").replace(str, "");
    }

    @Override // com.google.firebase.sessions.settings.GU39Hcg
    public Boolean eLbhX59K() {
        return osx7Pl0E().dUI84();
    }

    @Override // com.google.firebase.sessions.settings.GU39Hcg
    public Double eszJ2B0a() {
        return osx7Pl0E().osx7Pl0E();
    }

    public final W7Cnq5 osx7Pl0E() {
        return (W7Cnq5) this.ivfTYNl.getValue();
    }

    @Override // com.google.firebase.sessions.settings.GU39Hcg
    public Duration zDWsfFRp() {
        Integer numIvfTYNl = osx7Pl0E().ivfTYNl();
        if (numIvfTYNl == null) {
            return null;
        }
        Duration.Companion companion = Duration.INSTANCE;
        return Duration.m1807boximpl(DurationKt.toDuration(numIvfTYNl.intValue(), DurationUnit.SECONDS));
    }
}
