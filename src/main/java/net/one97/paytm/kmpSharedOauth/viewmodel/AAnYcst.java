package net.one97.paytm.kmpSharedOauth.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final QLaNltKD aXYSYCVY;
    public final ItX6BnZf eLbhX59K;
    public final p198ge.MY3jR eszJ2B0a;
    public final CWlPQz9u zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $authCode;
        final /* synthetic */ String $email;
        final /* synthetic */ p107de.MY3jR $listener;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1641MY3jR implements p107de.MY3jR {
            public final /* synthetic */ p107de.MY3jR aXYSYCVY;
            public final /* synthetic */ AAnYcst eszJ2B0a;

            public C1641MY3jR(AAnYcst aAnYcst, p107de.MY3jR mY3jR) {
                this.eszJ2B0a = aAnYcst;
                this.aXYSYCVY = mY3jR;
            }

            @Override // p107de.MY3jR
            public void eszJ2B0a(String rawResponse, String headers) {
                Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
                Intrinsics.checkNotNullParameter(headers, "headers");
                this.eszJ2B0a.eLbhX59K.setValue(((net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR) this.eszJ2B0a.eLbhX59K.getValue()).eszJ2B0a(false, null, rawResponse));
                this.aXYSYCVY.eszJ2B0a(rawResponse, headers);
            }

            @Override // p107de.MY3jR
            public void onFailure(String rawResponse) {
                Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
                this.eszJ2B0a.eLbhX59K.setValue(net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR.aXYSYCVY((net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR) this.eszJ2B0a.eLbhX59K.getValue(), false, rawResponse.length() == 0 ? "Request failed" : rawResponse, null, 4, null));
                this.aXYSYCVY.onFailure(rawResponse);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, String str2, p107de.MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$authCode = str;
            this.$email = str2;
            this.$listener = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new MY3jR(this.$authCode, this.$email, this.$listener, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                AAnYcst.this.eszJ2B0a.aXYSYCVY(this.$authCode, this.$email, new C1641MY3jR(AAnYcst.this, this.$listener));
            } catch (Throwable th2) {
                ItX6BnZf itX6BnZf = AAnYcst.this.eLbhX59K;
                net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR mY3jR = (net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR) AAnYcst.this.eLbhX59K.getValue();
                String message = th2.getMessage();
                if (message == null) {
                    message = "Something went wrong";
                }
                itX6BnZf.setValue(net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR.aXYSYCVY(mY3jR, false, message, null, 4, null));
                p107de.MY3jR mY3jR2 = this.$listener;
                String message2 = th2.getMessage();
                if (message2 == null) {
                    message2 = "";
                }
                mY3jR2.onFailure(message2);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(p198ge.MY3jR repository, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = scope;
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(new net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR(false, null, null, 7, null));
        this.eLbhX59K = itX6BnZfEszJ2B0a;
        this.zDWsfFRp = itX6BnZfEszJ2B0a;
    }

    public final CWlPQz9u eLbhX59K() {
        return this.zDWsfFRp;
    }

    public final void zDWsfFRp(String authCode, String email, p107de.MY3jR listener) {
        Intrinsics.checkNotNullParameter(authCode, "authCode");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR) this.eLbhX59K.getValue()).zDWsfFRp()) {
            return;
        }
        ItX6BnZf itX6BnZf = this.eLbhX59K;
        itX6BnZf.setValue(net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR.aXYSYCVY((net.one97.paytm.kmpSharedOauth.viewmodel.MY3jR) itX6BnZf.getValue(), true, null, null, 4, null));
        Lx1jI.zDWsfFRp(this.aXYSYCVY, Q5YIo.eszJ2B0a().plus(HUx1xD.aXYSYCVY(null, 1, null)), null, new MY3jR(authCode, email, listener, null), 2, null);
    }
}
