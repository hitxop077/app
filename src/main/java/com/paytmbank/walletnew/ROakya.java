package com.paytmbank.walletnew;

import android.content.Context;
import com.google.gson.Gson;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.caching.db.PassbookCacheDB;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ROakya {
    public long aXYSYCVY;
    public PassbookCacheDB dUI84;
    public int eLbhX59K;
    public Context eszJ2B0a;
    public boolean ivfTYNl;
    public boolean osx7Pl0E;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
        public AAnYcst(kotlinx.coroutines.QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            Ac.HicDZW.zDWsfFRp(th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
        public GU39Hcg(kotlinx.coroutines.QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            Ac.HicDZW.zDWsfFRp(th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PBNetworkCommonApiListener f2880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f2881c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ PBNetworkDataModel f2882d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ PBNetworkCustomError f2883e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(PBNetworkCommonApiListener pBNetworkCommonApiListener, int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError, Continuation continuation) {
            super(2, continuation);
            this.f2880b = pBNetworkCommonApiListener;
            this.f2881c = i10;
            this.f2882d = pBNetworkDataModel;
            this.f2883e = pBNetworkCustomError;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new HicDZW(this.f2880b, this.f2881c, this.f2882d, this.f2883e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f2879a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f2880b.handleErrorCode(this.f2881c, this.f2882d, this.f2883e);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f2885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Class f2886c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ROakya f2887d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ PBNetworkCommonApiListener f2888e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(String str, Class cls, ROakya rOakya, PBNetworkCommonApiListener pBNetworkCommonApiListener, Continuation continuation) {
            super(2, continuation);
            this.f2885b = str;
            this.f2886c = cls;
            this.f2887d = rOakya;
            this.f2888e = pBNetworkCommonApiListener;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new JQAVH(this.f2885b, this.f2886c, this.f2887d, this.f2888e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f2884a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PBNetworkDataModel pBNetworkDataModel = (PBNetworkDataModel) new Gson().fromJson(this.f2885b, this.f2886c);
                ROakya rOakya = this.f2887d;
                PBNetworkCommonApiListener pBNetworkCommonApiListener = this.f2888e;
                this.f2884a = 1;
                if (rOakya.eLbhX59K(pBNetworkCommonApiListener, pBNetworkDataModel, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f2889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f2890b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f2891c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f2892d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2894f;

        public LNd998w(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f2892d = obj;
            this.f2894f |= Integer.MIN_VALUE;
            return ROakya.this.mTWLV(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2895a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ GNtmR f2897c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(GNtmR gNtmR, Continuation continuation) {
            super(2, continuation);
            this.f2897c = gNtmR;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ROakya.this.new MY3jR(this.f2897c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CpZ3BeBD cpZ3BeBDN84TFkA9;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f2895a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PassbookCacheDB passbookCacheDB = ROakya.this.dUI84;
            if (passbookCacheDB == null || (cpZ3BeBDN84TFkA9 = passbookCacheDB.n84TFkA9()) == null) {
                return null;
            }
            String string = this.f2897c.getType().toString();
            String url = this.f2897c.getUrl();
            Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
            String requestBody = this.f2897c.getRequestBody();
            Intrinsics.checkNotNullExpressionValue(requestBody, "getRequestBody(...)");
            cpZ3BeBDN84TFkA9.eszJ2B0a(string, url, requestBody);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements PBNetworkCommonApiListener {
        public final /* synthetic */ GNtmR gmzPK;
        public final /* synthetic */ Ref.ObjectRef njNibPNp;
        public final /* synthetic */ ROakya vo5p9AUA;
        public final /* synthetic */ PBNetworkCommonApiListener zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f2898a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Ref.ObjectRef f2899b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ ROakya f2900c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ GNtmR f2901d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ PBNetworkCommonApiListener f2902e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ PBNetworkDataModel f2903f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(Ref.ObjectRef objectRef, ROakya rOakya, GNtmR gNtmR, PBNetworkCommonApiListener pBNetworkCommonApiListener, PBNetworkDataModel pBNetworkDataModel, Continuation continuation) {
                super(2, continuation);
                this.f2899b = objectRef;
                this.f2900c = rOakya;
                this.f2901d = gNtmR;
                this.f2902e = pBNetworkCommonApiListener;
                this.f2903f = pBNetworkDataModel;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AAnYcst(this.f2899b, this.f2900c, this.f2901d, this.f2902e, this.f2903f, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:27:0x0078, code lost:
            
                if (r6.oZ7qYn(r1, r3, r5) == r0) goto L28;
             */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r5.f2898a
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L25
                    if (r1 == r4) goto L21
                    if (r1 == r3) goto L1d
                    if (r1 != r2) goto L15
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L7b
                L15:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L1d:
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L6c
                L21:
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L5d
                L25:
                    kotlin.ResultKt.throwOnFailure(r6)
                    kotlin.jvm.internal.Ref$ObjectRef r6 = r5.f2899b
                    T r6 = r6.element
                    if (r6 == 0) goto L5d
                    java.lang.Number r6 = (java.lang.Number) r6
                    int r6 = r6.intValue()
                    if (r6 < 0) goto L5d
                    com.paytmbank.walletnew.ROakya r6 = r5.f2900c
                    int r6 = r6.rJCQt16()
                    if (r6 < 0) goto L5d
                    kotlin.jvm.internal.Ref$ObjectRef r6 = r5.f2899b
                    T r6 = r6.element
                    java.lang.Number r6 = (java.lang.Number) r6
                    int r6 = r6.intValue()
                    com.paytmbank.walletnew.ROakya r1 = r5.f2900c
                    int r1 = r1.rJCQt16()
                    if (r6 < r1) goto L5d
                    com.paytmbank.walletnew.ROakya r6 = r5.f2900c
                    com.paytmbank.walletnew.GNtmR r1 = r5.f2901d
                    r5.f2898a = r4
                    java.lang.Object r6 = com.paytmbank.walletnew.ROakya.dUI84(r6, r1, r5)
                    if (r6 != r0) goto L5d
                    goto L7a
                L5d:
                    com.paytmbank.walletnew.ROakya r6 = r5.f2900c
                    com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener r1 = r5.f2902e
                    com.paytmbank.networkmodule.model.PBNetworkDataModel r4 = r5.f2903f
                    r5.f2898a = r3
                    java.lang.Object r6 = com.paytmbank.walletnew.ROakya.ivfTYNl(r6, r1, r4, r5)
                    if (r6 != r0) goto L6c
                    goto L7a
                L6c:
                    com.paytmbank.walletnew.ROakya r6 = r5.f2900c
                    com.paytmbank.walletnew.GNtmR r1 = r5.f2901d
                    com.paytmbank.networkmodule.model.PBNetworkDataModel r3 = r5.f2903f
                    r5.f2898a = r2
                    java.lang.Object r6 = com.paytmbank.walletnew.ROakya.osx7Pl0E(r6, r1, r3, r5)
                    if (r6 != r0) goto L7b
                L7a:
                    return r0
                L7b:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.walletnew.ROakya.N1vNRFSd.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
            public MY3jR(kotlinx.coroutines.QChIE25g.MY3jR mY3jR) {
                super(mY3jR);
            }

            @Override // kotlinx.coroutines.QChIE25g
            public void handleException(CoroutineContext coroutineContext, Throwable th2) {
                Ac.HicDZW.zDWsfFRp(th2);
            }
        }

        public N1vNRFSd(Ref.ObjectRef objectRef, ROakya rOakya, GNtmR gNtmR, PBNetworkCommonApiListener pBNetworkCommonApiListener) {
            this.njNibPNp = objectRef;
            this.vo5p9AUA = rOakya;
            this.gmzPK = gNtmR;
            this.zYD7SXW6 = pBNetworkCommonApiListener;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel ijrPaytmDataModel, PBNetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            this.vo5p9AUA.zPJpxWz(this.zYD7SXW6, i10, ijrPaytmDataModel, networkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel ijrPaytmDataModel) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            try {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), new MY3jR(kotlinx.coroutines.QChIE25g.mK94T), null, new AAnYcst(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, ijrPaytmDataModel, null), 2, null);
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2904a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ GNtmR f2906c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(GNtmR gNtmR, Continuation continuation) {
            super(2, continuation);
            this.f2906c = gNtmR;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ROakya.this.new RFQ3AA8(this.f2906c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f2904a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ROakya rOakya = ROakya.this;
                GNtmR gNtmR = this.f2906c;
                this.f2904a = 1;
                if (rOakya.mTWLV(gNtmR, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PBNetworkCommonApiListener f2908b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PBNetworkDataModel f2909c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(PBNetworkCommonApiListener pBNetworkCommonApiListener, PBNetworkDataModel pBNetworkDataModel, Continuation continuation) {
            super(2, continuation);
            this.f2908b = pBNetworkCommonApiListener;
            this.f2909c = pBNetworkDataModel;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new W7Cnq5(this.f2908b, this.f2909c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f2907a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f2908b.onApiSuccess(this.f2909c);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ GNtmR f2911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PBNetworkDataModel f2912c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ROakya f2913d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(GNtmR gNtmR, PBNetworkDataModel pBNetworkDataModel, ROakya rOakya, Continuation continuation) {
            super(2, continuation);
            this.f2911b = gNtmR;
            this.f2912c = pBNetworkDataModel;
            this.f2913d = rOakya;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new XbU7b(this.f2911b, this.f2912c, this.f2913d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CpZ3BeBD cpZ3BeBDN84TFkA9;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f2910a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String url = this.f2911b.getUrl();
            String string = this.f2911b.getType().toString();
            String requestBody = this.f2911b.getRequestBody();
            String string2 = this.f2911b.getRequestHeaders().toString();
            String json = new Gson().toJson(this.f2912c);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Intrinsics.checkNotNull(url);
            Intrinsics.checkNotNull(json);
            SGWnGZ sGWnGZ = new SGWnGZ(null, string, url, null, string2, requestBody, json, jCurrentTimeMillis, this.f2913d.uYRSwDm() + System.currentTimeMillis(), this.f2913d.eszJ2B0a());
            PassbookCacheDB passbookCacheDB = this.f2913d.dUI84;
            if (passbookCacheDB == null || (cpZ3BeBDN84TFkA9 = passbookCacheDB.n84TFkA9()) == null) {
                return null;
            }
            cpZ3BeBDN84TFkA9.aXYSYCVY(sGWnGZ);
            return Unit.INSTANCE;
        }
    }

    public ROakya(Context context, long j10, int i10, int i11, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = j10;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.ivfTYNl = z10;
        this.osx7Pl0E = z11;
        this.dUI84 = PassbookCacheDB.INSTANCE.eLbhX59K(context);
    }

    public final Object eLbhX59K(PBNetworkCommonApiListener pBNetworkCommonApiListener, PBNetworkDataModel pBNetworkDataModel, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.eLbhX59K(), new W7Cnq5(pBNetworkCommonApiListener, pBNetworkDataModel, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final int eszJ2B0a() {
        return this.eLbhX59K;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0126, code lost:
    
        if (zDWsfFRp(r14, r6, r2, r0) == r1) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mTWLV(com.paytmbank.walletnew.GNtmR r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.walletnew.ROakya.mTWLV(com.paytmbank.walletnew.GNtmR, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object oZ7qYn(GNtmR gNtmR, PBNetworkDataModel pBNetworkDataModel, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new XbU7b(gNtmR, pBNetworkDataModel, this, null), continuation);
    }

    public final void q1ORKN(GNtmR mNetworkCallBuilder) {
        Intrinsics.checkNotNullParameter(mNetworkCallBuilder, "mNetworkCallBuilder");
        if (!this.ivfTYNl) {
            mNetworkCallBuilder.build().performNetworkRequest();
            return;
        }
        try {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), new AAnYcst(kotlinx.coroutines.QChIE25g.mK94T), null, new RFQ3AA8(mNetworkCallBuilder, null), 2, null);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final int rJCQt16() {
        return this.zDWsfFRp;
    }

    public final Object rjljd6i(GNtmR gNtmR, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new MY3jR(gNtmR, null), continuation);
    }

    public final void uTIfLNK0(GNtmR gNtmR, Integer num) {
        SGWnGZ sGWnGZOsx7Pl0E;
        PassbookCacheDB passbookCacheDB;
        CpZ3BeBD cpZ3BeBDN84TFkA9;
        PassbookCacheDB passbookCacheDB2;
        CpZ3BeBD cpZ3BeBDN84TFkA10;
        CpZ3BeBD cpZ3BeBDN84TFkA11;
        PassbookCacheDB passbookCacheDB3 = this.dUI84;
        SGWnGZ sGWnGZ = null;
        if (passbookCacheDB3 == null || (cpZ3BeBDN84TFkA11 = passbookCacheDB3.n84TFkA9()) == null) {
            sGWnGZOsx7Pl0E = null;
        } else {
            String string = gNtmR.getType().toString();
            String url = gNtmR.getUrl();
            Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
            String requestBody = gNtmR.getRequestBody();
            Intrinsics.checkNotNullExpressionValue(requestBody, "getRequestBody(...)");
            sGWnGZOsx7Pl0E = cpZ3BeBDN84TFkA11.osx7Pl0E(string, url, requestBody);
        }
        String strZPJpxWz = sGWnGZOsx7Pl0E != null ? sGWnGZOsx7Pl0E.zPJpxWz() : null;
        if (strZPJpxWz == null || StringsKt.isBlank(strZPJpxWz)) {
            if (sGWnGZOsx7Pl0E != null) {
                long jOsx7Pl0E = sGWnGZOsx7Pl0E.osx7Pl0E();
                String string2 = gNtmR.getType().toString();
                String url2 = gNtmR.getUrl();
                Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
                sGWnGZ = new SGWnGZ(null, string2, url2, null, gNtmR.getRequestHeaders().toString(), gNtmR.getRequestBody(), String.valueOf(strZPJpxWz), System.currentTimeMillis(), jOsx7Pl0E, 1);
            }
            if (sGWnGZ == null || (passbookCacheDB = this.dUI84) == null || (cpZ3BeBDN84TFkA9 = passbookCacheDB.n84TFkA9()) == null) {
                return;
            }
            cpZ3BeBDN84TFkA9.aXYSYCVY(sGWnGZ);
            return;
        }
        Integer numValueOf = num != null ? Integer.valueOf(num.intValue() + 1) : null;
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (sGWnGZOsx7Pl0E != null) {
                long jOsx7Pl0E2 = sGWnGZOsx7Pl0E.osx7Pl0E();
                String string3 = gNtmR.getType().toString();
                String url3 = gNtmR.getUrl();
                Intrinsics.checkNotNullExpressionValue(url3, "getUrl(...)");
                sGWnGZ = new SGWnGZ(null, string3, url3, null, gNtmR.getRequestHeaders().toString(), gNtmR.getRequestBody(), strZPJpxWz.toString(), System.currentTimeMillis(), jOsx7Pl0E2, iIntValue);
            }
        }
        if (sGWnGZ == null || (passbookCacheDB2 = this.dUI84) == null || (cpZ3BeBDN84TFkA10 = passbookCacheDB2.n84TFkA9()) == null) {
            return;
        }
        cpZ3BeBDN84TFkA10.aXYSYCVY(sGWnGZ);
    }

    public final long uYRSwDm() {
        return this.aXYSYCVY;
    }

    public final Object zDWsfFRp(PBNetworkCommonApiListener pBNetworkCommonApiListener, String str, Class cls, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new JQAVH(str, cls, this, pBNetworkCommonApiListener, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void zPJpxWz(PBNetworkCommonApiListener pBNetworkCommonApiListener, int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
        try {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), new GU39Hcg(kotlinx.coroutines.QChIE25g.mK94T), null, new HicDZW(pBNetworkCommonApiListener, i10, pBNetworkDataModel, pBNetworkCustomError, null), 2, null);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public /* synthetic */ ROakya(Context context, long j10, int i10, int i11, boolean z10, boolean z11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? TimeUnit.DAYS.toMillis(365L) : j10, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? -1 : i11, (i12 & 16) != 0 ? true : z10, (i12 & 32) != 0 ? true : z11);
    }
}
