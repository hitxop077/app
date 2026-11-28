package net.one97.paytm.phoenix.error;

import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.IMpOqqn;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.PhoenixConfigUtils;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AXWzg4r {
    public final Lazy aXYSYCVY;
    public final ItX6BnZf eLbhX59K;
    public final Pi.MY3jR eszJ2B0a;
    public final ItX6BnZf ivfTYNl;
    public final CWlPQz9u osx7Pl0E;
    public final CWlPQz9u zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ SslError $error;
        final /* synthetic */ SslErrorHandler $handler;
        final /* synthetic */ Function0<Unit> $showLegacyError;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(SslError sslError, SslErrorHandler sslErrorHandler, Function0<Unit> function0, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$error = sslError;
            this.$handler = sslErrorHandler;
            this.$showLegacyError = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AXWzg4r.this.new MY3jR(this.$error, this.$handler, this.$showLegacyError, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x009e, code lost:
        
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(100, r7) == r0) goto L27;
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
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r8)
                goto La1
            L13:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1b:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L3d
            L1f:
                kotlin.ResultKt.throwOnFailure(r8)
                net.one97.paytm.phoenix.error.AXWzg4r r8 = net.one97.paytm.phoenix.error.AXWzg4r.this
                Pi.MY3jR r8 = r8.zDWsfFRp()
                net.one97.paytm.phoenix.domainLayer.MY3jR r8 = r8.dUI84()
                kotlinx.coroutines.flow.CWlPQz9u r8 = r8.jdF33N()
                kotlinx.coroutines.flow.HicDZW r8 = kotlinx.coroutines.flow.Lx1jI.eImdmIyv(r8)
                r7.label = r3
                java.lang.Object r8 = kotlinx.coroutines.flow.Lx1jI.mK94T(r8, r7)
                if (r8 != r0) goto L3d
                goto La0
            L3d:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                net.one97.paytm.phoenix.util.YcaGN r1 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a
                android.net.http.SslError r4 = r7.$error
                if (r4 == 0) goto L4e
                java.lang.String r4 = r4.getUrl()
                goto L4f
            L4e:
                r4 = 0
            L4f:
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r6 = "proceedToErrorFlag is "
                r5.append(r6)
                r5.append(r8)
                java.lang.String r6 = " for url: "
                r5.append(r6)
                r5.append(r4)
                java.lang.String r4 = r5.toString()
                java.lang.String r5 = "WebViewErrorHandler"
                r1.eszJ2B0a(r5, r4)
                if (r8 == 0) goto L77
                android.webkit.SslErrorHandler r8 = r7.$handler
                if (r8 == 0) goto L96
                r8.proceed()
                goto L96
            L77:
                kotlin.jvm.functions.Function0<kotlin.Unit> r8 = r7.$showLegacyError
                r8.invoke()
                net.one97.paytm.phoenix.error.AXWzg4r r8 = net.one97.paytm.phoenix.error.AXWzg4r.this
                kotlinx.coroutines.flow.ItX6BnZf r8 = net.one97.paytm.phoenix.error.AXWzg4r.eLbhX59K(r8)
            L82:
                java.lang.Object r1 = r8.getValue()
                r4 = r1
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                r4.getClass()
                java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
                boolean r1 = r8.compareAndSet(r1, r4)
                if (r1 == 0) goto L82
            L96:
                r7.label = r2
                r1 = 100
                java.lang.Object r8 = kotlinx.coroutines.VX4rr.aXYSYCVY(r1, r7)
                if (r8 != r0) goto La1
            La0:
                return r0
            La1:
                net.one97.paytm.phoenix.error.AXWzg4r r8 = net.one97.paytm.phoenix.error.AXWzg4r.this
                kotlinx.coroutines.flow.ItX6BnZf r1 = net.one97.paytm.phoenix.error.AXWzg4r.aXYSYCVY(r8)
            La7:
                java.lang.Object r8 = r1.getValue()
                r0 = r8
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                r0.getClass()
                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
                boolean r8 = r1.compareAndSet(r8, r0)
                if (r8 == 0) goto La7
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.error.AXWzg4r.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AXWzg4r(Pi.MY3jR archServiceProviderImpl) {
        Intrinsics.checkNotNullParameter(archServiceProviderImpl, "archServiceProviderImpl");
        this.eszJ2B0a = archServiceProviderImpl;
        this.aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.error.O5Z56VT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.zPJpxWz(this.njNibPNp);
            }
        });
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(Boolean.TRUE);
        this.eLbhX59K = itX6BnZfEszJ2B0a;
        this.zDWsfFRp = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(Boolean.FALSE);
        this.ivfTYNl = itX6BnZfEszJ2B0a2;
        this.osx7Pl0E = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a2);
    }

    public static final Yi.O5Z56VT6.MY3jR zPJpxWz(AXWzg4r aXWzg4r) {
        return aXWzg4r.eszJ2B0a.dUI84().q1ORKN();
    }

    public final Yi.O5Z56VT6.MY3jR dUI84() {
        return (Yi.O5Z56VT6.MY3jR) this.aXYSYCVY.getValue();
    }

    public final CWlPQz9u ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final void oZ7qYn(SslErrorHandler sslErrorHandler, SslError sslError, Function0 showLegacyError) {
        AXWzg4r aXWzg4r;
        androidx.lifecycle.O5Z56VT6 o5z56vt6EszJ2B0a;
        Intrinsics.checkNotNullParameter(showLegacyError, "showLegacyError");
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("WebViewErrorHandler", "handleError for url: " + (sslError != null ? sslError.getUrl() : null));
        if (Intrinsics.areEqual(this.eszJ2B0a.dUI84().jdF33N().getValue(), Boolean.TRUE)) {
            ycaGN.eszJ2B0a("WebViewErrorHandler", "proceedToErrorFlag is true for url: " + (sslError != null ? sslError.getUrl() : null));
            if (sslErrorHandler != null) {
                sslErrorHandler.proceed();
                return;
            }
            return;
        }
        if (rjljd6i(sslError != null ? sslError.getUrl() : null)) {
            ycaGN.eszJ2B0a("WebViewErrorHandler", "isDomainAllowedToProceed is true for url: " + (sslError != null ? sslError.getUrl() : null));
            if (sslErrorHandler != null) {
                sslErrorHandler.proceed();
                return;
            }
            return;
        }
        ItX6BnZf itX6BnZf = this.eLbhX59K;
        while (true) {
            Object value = itX6BnZf.getValue();
            ((Boolean) value).getClass();
            if (itX6BnZf.compareAndSet(value, Boolean.FALSE)) {
                break;
            } else {
                sslErrorHandler = sslErrorHandler;
            }
        }
        FragmentActivity containerActivity = this.eszJ2B0a.q1ORKN().getContainerActivity();
        if (containerActivity == null || (o5z56vt6EszJ2B0a = IMpOqqn.eszJ2B0a(containerActivity)) == null) {
            aXWzg4r = this;
        } else {
            MY3jR mY3jR = new MY3jR(sslError, sslErrorHandler, showLegacyError, null);
            aXWzg4r = this;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a, null, null, mY3jR, 3, null);
        }
        YcaGN.eszJ2B0a.eszJ2B0a("WebViewErrorHandler", "Proceed to launch the bottom sheet");
        aXWzg4r.eszJ2B0a.dUI84().zPJpxWz(new net.one97.paytm.phoenix.error.MY3jR(8, sslError != null ? Integer.valueOf(sslError.getPrimaryError()) : null, (String) dUI84().rE2D9ww().get(sslError != null ? Integer.valueOf(sslError.getPrimaryError()) : null), sslError != null ? sslError.getUrl() : null));
    }

    public final CWlPQz9u osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final boolean rjljd6i(String str) {
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        if (str == null) {
            str = "";
        }
        String strSMxPLer = phoenixCommonUtils.sMxPLer(str);
        if (strSMxPLer != null && !StringsKt.isBlank(strSMxPLer)) {
            PhoenixConfigUtils phoenixConfigUtils = PhoenixConfigUtils.eszJ2B0a;
            if (!phoenixConfigUtils.rjljd6i().contains(strSMxPLer) && !phoenixConfigUtils.osx7Pl0E().contains(strSMxPLer)) {
                return false;
            }
        }
        return true;
    }

    public final Pi.MY3jR zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
