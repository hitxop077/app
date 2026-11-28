package net.one97.paytm.oauth.sdk.trustlogin.provider;

import android.text.TextUtils;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.ErrorUtility;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.CuakH3s9;
import net.one97.paytm.oauth.utils.QLaNltKD;
import p475pg.Qq2TyU2J;
import p475pg.TrustLoginAuthCodeModel;
import p497q7.N1vNRFSd;
import p497q7.U080F;
import p497q7.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<TrustLoginAuthCodeModel, Unit> $callback;
        final /* synthetic */ String $deviceId;
        final /* synthetic */ String $publicKey;
        final /* synthetic */ String $requestorClientId;
        final /* synthetic */ String $ssoToken;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ TrustLoginAuthCodeModel[] njNibPNp;
            public final /* synthetic */ Function1 vo5p9AUA;

            public MY3jR(TrustLoginAuthCodeModel[] trustLoginAuthCodeModelArr, Function1 function1, String str) {
                this.njNibPNp = trustLoginAuthCodeModelArr;
                this.vo5p9AUA = function1;
                this.gmzPK = str;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                if (i10 == 410) {
                    this.njNibPNp[0] = new TrustLoginAuthCodeModel(null, true);
                }
                this.vo5p9AUA.invoke(this.njNibPNp[0]);
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.oauth.models.TrustLoginResModel");
                Qq2TyU2J qq2TyU2J = (Qq2TyU2J) iJRPaytmDataModel;
                if (Intrinsics.areEqual(WebLogin.RESPONSE_CODE_SUCCESS, qq2TyU2J.getResponseCode()) && !TextUtils.isEmpty(qq2TyU2J.getData())) {
                    this.njNibPNp[0] = new TrustLoginAuthCodeModel(qq2TyU2J.getData(), false);
                    QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
                    mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), U080F.LAUNCH).wtGiK9b(p497q7.LNd998w.gOqrBax(OauthModule.uTIfLNK0().getApplicationContext()) + this.gmzPK + "-AuthCode", qq2TyU2J.getData(), true);
                }
                this.vo5p9AUA.invoke(this.njNibPNp[0]);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(String str, String str2, String str3, String str4, Function1<? super TrustLoginAuthCodeModel, Unit> function1, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$requestorClientId = str;
            this.$ssoToken = str2;
            this.$deviceId = str3;
            this.$publicKey = str4;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$requestorClientId, this.$ssoToken, this.$deviceId, this.$publicKey, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p323kg.RFQ3AA8.q1ORKN(new MY3jR(new TrustLoginAuthCodeModel[]{null}, this.$callback, this.$requestorClientId), this.$requestorClientId, this.$ssoToken, this.$deviceId, this.$publicKey);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<String, Unit> $callback;
        final /* synthetic */ String $deviceId;
        final /* synthetic */ String $publicKey;
        final /* synthetic */ String $requestorClientId;
        final /* synthetic */ String $ssoToken;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sdk.trustlogin.provider.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1703MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function1<String, Unit> $callback;
            final /* synthetic */ String $deviceId;
            final /* synthetic */ String $publicKey;
            final /* synthetic */ String $requestorClientId;
            int label;

            /* JADX INFO: renamed from: net.one97.paytm.oauth.sdk.trustlogin.provider.LNd998w$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1704MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ Function1<String, Unit> $callback;
                final /* synthetic */ String $deviceId;
                final /* synthetic */ String $publicKey;
                final /* synthetic */ String $requestorClientId;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C1704MY3jR(String str, String str2, String str3, Function1<? super String, Unit> function1, Continuation<? super C1704MY3jR> continuation) {
                    super(2, continuation);
                    this.$requestorClientId = str;
                    this.$deviceId = str2;
                    this.$publicKey = str3;
                    this.$callback = function1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$1(Function1 function1, TrustLoginAuthCodeModel trustLoginAuthCodeModel) {
                    if (trustLoginAuthCodeModel != null) {
                        String authCode = trustLoginAuthCodeModel.getAuthCode();
                        if (authCode == null) {
                            authCode = "";
                        }
                        function1.invoke(authCode);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1704MY3jR(this.$requestorClientId, this.$deviceId, this.$publicKey, this.$callback, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        LNd998w lNd998w = LNd998w.eszJ2B0a;
                        String str = this.$requestorClientId;
                        String str2 = this.$deviceId;
                        String str3 = this.$publicKey;
                        String sSOToken = OauthModule.uTIfLNK0().getSSOToken();
                        if (sSOToken == null) {
                            sSOToken = "";
                        }
                        final Function1<String, Unit> function1 = this.$callback;
                        Function1 function2 = new Function1() { // from class: net.one97.paytm.oauth.sdk.trustlogin.provider.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return LNd998w.MY3jR.C1703MY3jR.C1704MY3jR.invokeSuspend$lambda$1(function1, (TrustLoginAuthCodeModel) obj2);
                            }
                        };
                        this.label = 1;
                        if (lNd998w.zDWsfFRp(str, str2, str3, sSOToken, function2, this) == coroutine_suspended) {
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
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1704MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C1703MY3jR(Function1<? super String, Unit> function1, String str, String str2, String str3, Continuation<? super C1703MY3jR> continuation) {
                super(2, continuation);
                this.$callback = function1;
                this.$requestorClientId = str;
                this.$deviceId = str2;
                this.$publicKey = str3;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(Function1 function1, String str, String str2, String str3, Boolean bool) {
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.eLbhX59K(), null, new C1704MY3jR(str, str2, str3, function1, null), 2, null);
                } else {
                    function1.invoke("");
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1703MY3jR(this.$callback, this.$requestorClientId, this.$deviceId, this.$publicKey, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    LNd998w lNd998w = LNd998w.eszJ2B0a;
                    final Function1<String, Unit> function1 = this.$callback;
                    final String str = this.$requestorClientId;
                    final String str2 = this.$deviceId;
                    final String str3 = this.$publicKey;
                    Function1 function2 = new Function1() { // from class: net.one97.paytm.oauth.sdk.trustlogin.provider.AAnYcst
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LNd998w.MY3jR.C1703MY3jR.invokeSuspend$lambda$0(function1, str, str2, str3, (Boolean) obj2);
                        }
                    };
                    this.label = 1;
                    if (lNd998w.ivfTYNl(function2, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1703MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(String str, String str2, String str3, String str4, Function1<? super String, Unit> function1, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$requestorClientId = str;
            this.$deviceId = str2;
            this.$publicKey = str3;
            this.$ssoToken = str4;
            this.$callback = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(Function1 function1, String str, String str2, String str3, TrustLoginAuthCodeModel trustLoginAuthCodeModel) {
            if (trustLoginAuthCodeModel == null) {
                function1.invoke("");
            } else if (!TextUtils.isEmpty(trustLoginAuthCodeModel.getAuthCode())) {
                String authCode = trustLoginAuthCodeModel.getAuthCode();
                function1.invoke(authCode != null ? authCode : "");
            } else if (trustLoginAuthCodeModel.getIsTokenExpired()) {
                Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.eLbhX59K(), null, new C1703MY3jR(function1, str, str2, str3, null), 2, null);
            } else {
                function1.invoke("");
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$requestorClientId, this.$deviceId, this.$publicKey, this.$ssoToken, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                LNd998w lNd998w = LNd998w.eszJ2B0a;
                final String str = this.$requestorClientId;
                final String str2 = this.$deviceId;
                final String str3 = this.$publicKey;
                String str4 = this.$ssoToken;
                final Function1<String, Unit> function1 = this.$callback;
                Function1 function2 = new Function1() { // from class: net.one97.paytm.oauth.sdk.trustlogin.provider.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LNd998w.MY3jR.invokeSuspend$lambda$1(function1, str, str2, str3, (TrustLoginAuthCodeModel) obj2);
                    }
                };
                this.label = 1;
                if (lNd998w.zDWsfFRp(str, str2, str3, str4, function2, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Boolean, Unit> $callback;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements XbU7b {
            public final /* synthetic */ Function1 aXYSYCVY;
            public final /* synthetic */ boolean[] eszJ2B0a;

            public MY3jR(boolean[] zArr, Function1 function1) {
                this.eszJ2B0a = zArr;
                this.aXYSYCVY = function1;
            }

            @Override // p497q7.XbU7b
            public void onFailure(N1vNRFSd data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.aXYSYCVY.invoke(Boolean.valueOf(this.eszJ2B0a[0]));
            }

            @Override // p497q7.XbU7b
            public void onSuccess(boolean z10) {
                this.eszJ2B0a[0] = true;
                this.aXYSYCVY.invoke(true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function1<? super Boolean, Unit> function1, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                CuakH3s9.zPJpxWz(CuakH3s9.eszJ2B0a, new MY3jR(new boolean[]{false}, this.$callback), ErrorUtility.AUTH, null, false, 12, null);
            } catch (InterruptedException e10) {
                e10.getMessage();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void eLbhX59K(String str, String str2, String str3, String ssoToken, Function1 callback) {
        Intrinsics.checkNotNullParameter(ssoToken, "ssoToken");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.eLbhX59K(), null, new MY3jR(str, str2, str3, ssoToken, callback, null), 2, null);
    }

    public final Object ivfTYNl(Function1 function1, Continuation continuation) {
        Object objDUI84 = HicDZW.dUI84(Q5YIo.aXYSYCVY(), new RFQ3AA8(function1, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final Object zDWsfFRp(String str, String str2, String str3, String str4, Function1 function1, Continuation continuation) {
        Object objDUI84 = HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AAnYcst(str, str4, str2, str3, function1, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }
}
