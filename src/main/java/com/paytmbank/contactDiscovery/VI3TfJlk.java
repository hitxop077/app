package com.paytmbank.contactDiscovery;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import p072c8.QeEV5ji;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class VI3TfJlk {
    public HicDZW.AAnYcst aXYSYCVY;
    public int eLbhX59K;
    public Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1811a;

        /* JADX INFO: renamed from: com.paytmbank.contactDiscovery.VI3TfJlk$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1267MY3jR implements HicDZW.RFQ3AA8 {
            public final /* synthetic */ VI3TfJlk eszJ2B0a;

            public C1267MY3jR(VI3TfJlk vI3TfJlk) {
                this.eszJ2B0a = vI3TfJlk;
            }

            @Override // com.paytmbank.contactDiscovery.HicDZW.RFQ3AA8
            public void ivfTYNl(boolean z10, boolean z11) {
                if (Intrinsics.areEqual(QeEV5ji.eszJ2B0a.aXYSYCVY(), Boolean.TRUE) && p497q7.Lx1jI.ywA25jds(this.eszJ2B0a.eszJ2B0a)) {
                    this.eszJ2B0a.aXYSYCVY.eszJ2B0a(O5Z56VT6.HicDZW.LOCAL_DB_SYNC_DONE, this.eszJ2B0a.eszJ2B0a, this.eszJ2B0a.eLbhX59K, z11);
                }
            }
        }

        public MY3jR(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VI3TfJlk.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1811a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VVpVRy.eszJ2B0a.rtsRj(VI3TfJlk.this.eszJ2B0a, new C1267MY3jR(VI3TfJlk.this));
            return Unit.INSTANCE;
        }
    }

    public VI3TfJlk(Context context, HicDZW.AAnYcst listener, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a = context;
        this.aXYSYCVY = listener;
        this.eLbhX59K = i10;
    }

    public final void aXYSYCVY() {
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(this.eszJ2B0a, "android.permission.READ_CONTACTS") == 0) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY().plus(VVpVRy.eszJ2B0a.jAM6dcNA())), null, null, new MY3jR(null), 3, null);
        } else if (Intrinsics.areEqual(QeEV5ji.eszJ2B0a.aXYSYCVY(), Boolean.TRUE) && p497q7.Lx1jI.ywA25jds(this.eszJ2B0a)) {
            this.aXYSYCVY.eszJ2B0a(O5Z56VT6.HicDZW.LOCAL_DB_SYNC_DONE, this.eszJ2B0a, this.eLbhX59K, false);
        }
    }
}
