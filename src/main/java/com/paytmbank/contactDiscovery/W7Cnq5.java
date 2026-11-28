package com.paytmbank.contactDiscovery;

import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import p072c8.PxxW8Q1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class W7Cnq5 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static long aXYSYCVY = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: com.paytmbank.contactDiscovery.W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1268MY3jR extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1818a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f1819b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1268MY3jR(int i10, Continuation continuation) {
                super(2, continuation);
                this.f1819b = i10;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
                return ((C1268MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C1268MY3jR(this.f1819b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ContactInterface contactInterfaceAXYSYCVY;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f1818a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.f1819b >= 10 && (contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY()) != null && contactInterfaceAXYSYCVY.getBooleanFromGTM("pbIsWalletGcEnabled", true)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long minutes = TimeUnit.MILLISECONDS.toMinutes(jCurrentTimeMillis - W7Cnq5.aXYSYCVY);
                    if (W7Cnq5.aXYSYCVY == -1 || minutes >= 10) {
                        W7Cnq5.aXYSYCVY = jCurrentTimeMillis;
                        System.gc();
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(int i10, QLaNltKD coroutineScope) {
            Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(coroutineScope, Q5YIo.aXYSYCVY(), null, new C1268MY3jR(i10, null), 2, null);
        }

        public MY3jR() {
        }
    }
}
