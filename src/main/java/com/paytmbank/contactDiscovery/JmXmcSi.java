package com.paytmbank.contactDiscovery;

import android.content.Context;
import com.paytmbank.contactDiscovery.contacts.db.PBContactDatabase;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JmXmcSi {
    public Context aXYSYCVY;
    public int dUI84;
    public int eLbhX59K;
    public HicDZW.AAnYcst eszJ2B0a;
    public LinkedHashSet ivfTYNl;
    public final QChIE25g oZ7qYn;
    public final int osx7Pl0E;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1721a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O5Z56VT6.HicDZW f1723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Context f1724d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(O5Z56VT6.HicDZW hicDZW, Context context, Continuation continuation) {
            super(2, continuation);
            this.f1723c = hicDZW;
            this.f1724d = context;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return JmXmcSi.this.new AAnYcst(this.f1723c, this.f1724d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1721a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            JmXmcSi.this.eszJ2B0a.zDWsfFRp(this.f1723c, this.f1724d, JmXmcSi.this.dUI84);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1725a;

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
            return JmXmcSi.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1725a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PBContactDatabase.Companion companion = PBContactDatabase.INSTANCE;
            List listHtsFy = companion.eLbhX59K(JmXmcSi.this.aXYSYCVY).sMxPLer().htsFy(JmXmcSi.this.zDWsfFRp, 1);
            if (listHtsFy == null || listHtsFy.isEmpty()) {
                JmXmcSi jmXmcSi = JmXmcSi.this;
                jmXmcSi.eLbhX59K(O5Z56VT6.HicDZW.CONTACT_UPLOAD_CALL_DONE, jmXmcSi.aXYSYCVY);
                return Unit.INSTANCE;
            }
            JmXmcSi.this.ivfTYNl = new LinkedHashSet(listHtsFy);
            JmXmcSi jmXmcSi2 = JmXmcSi.this;
            jmXmcSi2.eLbhX59K = companion.eLbhX59K(jmXmcSi2.aXYSYCVY).sMxPLer().eszJ2B0a(CollectionsKt.arrayListOf(Boxing.boxInt(JmXmcSi.this.zDWsfFRp)));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AbstractCoroutineContextElement implements QChIE25g {
        public RFQ3AA8(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            Objects.toString(th2);
        }
    }

    public JmXmcSi(Context context, HicDZW.AAnYcst listener, int i10, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a = listener;
        this.aXYSYCVY = context;
        this.zDWsfFRp = i10;
        this.ivfTYNl = new LinkedHashSet();
        this.osx7Pl0E = 30;
        this.dUI84 = i11;
        this.oZ7qYn = new RFQ3AA8(QChIE25g.mK94T);
    }

    public final void aXYSYCVY() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY().plus(this.oZ7qYn)), null, null, new MY3jR(null), 3, null);
    }

    public final void eLbhX59K(O5Z56VT6.HicDZW sycing, Context context) {
        Intrinsics.checkNotNullParameter(sycing, "sycing");
        Intrinsics.checkNotNullParameter(context, "context");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new AAnYcst(sycing, context, null), 3, null);
    }
}
