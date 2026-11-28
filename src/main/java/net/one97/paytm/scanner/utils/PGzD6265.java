package net.one97.paytm.scanner.utils;

import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.ROakya;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DfHk7;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class PGzD6265 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Continuation<? super String>, Object> $getText;
        final /* synthetic */ TextView $this_setTextAsync;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $text;
            final /* synthetic */ TextView $this_setTextAsync;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(TextView textView, String str, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$this_setTextAsync = textView;
                this.$text = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$this_setTextAsync, this.$text, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DfHk7.eszJ2B0a(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                try {
                    this.$this_setTextAsync.setText(this.$text);
                } catch (Throwable th2) {
                    th2.getMessage();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function1<? super Continuation<? super String>, ? extends Object> function1, TextView textView, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$getText = function1;
            this.$this_setTextAsync = textView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$getText, this.$this_setTextAsync, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r1, r3, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L47
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L2c
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> r7 = r6.$getText
                r6.label = r3
                java.lang.Object r7 = r7.invoke(r6)
                if (r7 != r0) goto L2c
                goto L46
            L2c:
                java.lang.String r7 = (java.lang.String) r7
                kotlinx.coroutines.MNBnd r1 = kotlinx.coroutines.Q5YIo.eLbhX59K()
                kotlinx.coroutines.MNBnd r1 = r1.cn2fu()
                net.one97.paytm.scanner.utils.PGzD6265$AAnYcst$MY3jR r3 = new net.one97.paytm.scanner.utils.PGzD6265$AAnYcst$MY3jR
                android.widget.TextView r4 = r6.$this_setTextAsync
                r5 = 0
                r3.<init>(r4, r7, r5)
                r6.label = r2
                java.lang.Object r7 = kotlinx.coroutines.HicDZW.dUI84(r1, r3, r6)
                if (r7 != r0) goto L47
            L46:
                return r0
            L47:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.scanner.utils.PGzD6265.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Continuation<? super String>, Object> $getText;
        final /* synthetic */ View $this_setContentDescriptionAsync;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.scanner.utils.PGzD6265$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1992MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $text;
            final /* synthetic */ View $this_setContentDescriptionAsync;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1992MY3jR(View view, String str, Continuation<? super C1992MY3jR> continuation) {
                super(2, continuation);
                this.$this_setContentDescriptionAsync = view;
                this.$text = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1992MY3jR(this.$this_setContentDescriptionAsync, this.$text, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DfHk7.eszJ2B0a(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                try {
                    this.$this_setContentDescriptionAsync.setContentDescription(this.$text);
                } catch (Throwable th2) {
                    th2.getMessage();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1992MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function1<? super Continuation<? super String>, ? extends Object> function1, View view, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$getText = function1;
            this.$this_setContentDescriptionAsync = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$getText, this.$this_setContentDescriptionAsync, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r1, r3, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L47
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L2c
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> r7 = r6.$getText
                r6.label = r3
                java.lang.Object r7 = r7.invoke(r6)
                if (r7 != r0) goto L2c
                goto L46
            L2c:
                java.lang.String r7 = (java.lang.String) r7
                kotlinx.coroutines.MNBnd r1 = kotlinx.coroutines.Q5YIo.eLbhX59K()
                kotlinx.coroutines.MNBnd r1 = r1.cn2fu()
                net.one97.paytm.scanner.utils.PGzD6265$MY3jR$MY3jR r3 = new net.one97.paytm.scanner.utils.PGzD6265$MY3jR$MY3jR
                android.view.View r4 = r6.$this_setContentDescriptionAsync
                r5 = 0
                r3.<init>(r4, r7, r5)
                r6.label = r2
                java.lang.Object r7 = kotlinx.coroutines.HicDZW.dUI84(r1, r3, r6)
                if (r7 != r0) goto L47
            L46:
                return r0
            L47:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.scanner.utils.PGzD6265.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void aXYSYCVY(TextView textView, Function1 getText) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(getText, "getText");
        androidx.lifecycle.RkdvoZ rkdvoZEszJ2B0a = ROakya.eszJ2B0a(textView);
        QLaNltKD qLaNltKDEszJ2B0a = rkdvoZEszJ2B0a != null ? androidx.lifecycle.IMpOqqn.eszJ2B0a(rkdvoZEszJ2B0a) : null;
        if (qLaNltKDEszJ2B0a == null) {
            qLaNltKDEszJ2B0a = OhhnIqrf.njNibPNp;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, Q5YIo.aXYSYCVY(), null, new AAnYcst(getText, textView, null), 2, null);
    }

    public static final void eszJ2B0a(View view, Function1 getText) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(getText, "getText");
        androidx.lifecycle.RkdvoZ rkdvoZEszJ2B0a = ROakya.eszJ2B0a(view);
        QLaNltKD qLaNltKDEszJ2B0a = rkdvoZEszJ2B0a != null ? androidx.lifecycle.IMpOqqn.eszJ2B0a(rkdvoZEszJ2B0a) : null;
        if (qLaNltKDEszJ2B0a == null) {
            qLaNltKDEszJ2B0a = OhhnIqrf.njNibPNp;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, Q5YIo.aXYSYCVY(), null, new MY3jR(getText, view, null), 2, null);
    }
}
