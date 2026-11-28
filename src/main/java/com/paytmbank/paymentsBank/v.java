package com.paytmbank.paymentsBank;

import G8.JmXmcSi;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class v extends Q5YIo {
    public String fdmP9GD;
    public AfGFIA gmzPK;
    public Bv3FS njNibPNp;
    public AfGFIA vo5p9AUA;
    public JmXmcSi vskcqLTQ;
    public boolean xINpNt2d;
    public AfGFIA zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f2099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2100b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f2102d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f2103e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.f2102d = str;
            this.f2103e = str2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return v.this.new AAnYcst(this.f2102d, this.f2103e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AfGFIA afGFIA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f2100b;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AfGFIA afGFIAUeK9oLv = v.this.ueK9oLv();
                Bv3FS bv3FS = v.this.njNibPNp;
                String str = this.f2102d;
                String str2 = this.f2103e;
                this.f2099a = afGFIAUeK9oLv;
                this.f2100b = 1;
                Object objOsx7Pl0E = bv3FS.osx7Pl0E(str, str2, this);
                if (objOsx7Pl0E == coroutine_suspended) {
                    return coroutine_suspended;
                }
                afGFIA = afGFIAUeK9oLv;
                obj = objOsx7Pl0E;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                afGFIA = (AfGFIA) this.f2099a;
                ResultKt.throwOnFailure(obj);
            }
            afGFIA.setValue(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f2104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2105b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f2107d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, Continuation continuation) {
            super(2, continuation);
            this.f2107d = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return v.this.new MY3jR(this.f2107d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AfGFIA afGFIA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f2105b;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AfGFIA afGFIAHdY4U1I = v.this.hdY4U1I();
                Bv3FS bv3FS = v.this.njNibPNp;
                String str = this.f2107d;
                this.f2104a = afGFIAHdY4U1I;
                this.f2105b = 1;
                Object objEszJ2B0a = bv3FS.eszJ2B0a(str, this);
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
                afGFIA = afGFIAHdY4U1I;
                obj = objEszJ2B0a;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                afGFIA = (AfGFIA) this.f2104a;
                ResultKt.throwOnFailure(obj);
            }
            afGFIA.setValue(obj);
            return Unit.INSTANCE;
        }
    }

    public v(Bv3FS bankScopeTokenRepository) {
        Intrinsics.checkNotNullParameter(bankScopeTokenRepository, "bankScopeTokenRepository");
        this.njNibPNp = bankScopeTokenRepository;
        this.vo5p9AUA = new AfGFIA();
        this.gmzPK = new AfGFIA();
        this.zYD7SXW6 = new AfGFIA();
        this.fdmP9GD = "";
    }

    public final AfGFIA hdY4U1I() {
        return this.zYD7SXW6;
    }

    public final boolean hk3cm() {
        return this.xINpNt2d;
    }

    public final void i8UtiT(String enteredToken, String screenName) {
        Intrinsics.checkNotNullParameter(enteredToken, "enteredToken");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        try {
            if (p497q7.Lx1jI.eGN7m5(PaymentsBankHelper.getImplListener().getApplicationContext())) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new AAnYcst(enteredToken, screenName, null), 3, null);
                return;
            }
            JmXmcSi jmXmcSi = this.vskcqLTQ;
            if (jmXmcSi != null) {
                jmXmcSi.a();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void mdZSo(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new MY3jR(screenName, null), 3, null);
    }

    public final void n40GqHTQ(boolean z10) {
        this.xINpNt2d = z10;
    }

    public final void pRC4y(String tag, String s10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(s10, "s");
    }

    public final AfGFIA ueK9oLv() {
        return this.vo5p9AUA;
    }

    public final void vY04b(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fdmP9GD = str;
    }

    public final String vZ7b2() {
        return this.fdmP9GD;
    }

    public final void wsnPLH(JmXmcSi jmXmcSi) {
        this.vskcqLTQ = jmXmcSi;
    }
}
