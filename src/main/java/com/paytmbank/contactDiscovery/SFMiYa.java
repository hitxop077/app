package com.paytmbank.contactDiscovery;

import android.content.Context;
import com.paytmbank.contactDiscovery.contacts.db.PBContactDatabase;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import p072c8.TPlO3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class SFMiYa {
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
        public int f1805a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O5Z56VT6.HicDZW f1807c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Context f1808d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(O5Z56VT6.HicDZW hicDZW, Context context, Continuation continuation) {
            super(2, continuation);
            this.f1807c = hicDZW;
            this.f1808d = context;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SFMiYa.this.new AAnYcst(this.f1807c, this.f1808d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1805a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SFMiYa.this.eszJ2B0a.zDWsfFRp(this.f1807c, this.f1808d, SFMiYa.this.dUI84);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1809a;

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
            return SFMiYa.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1809a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List listA = PBContactDatabase.INSTANCE.eLbhX59K(SFMiYa.this.aXYSYCVY).bsO5Vo().a(O5Z56VT6.AAnYcst.PHONEBOOK.b());
            if (listA == null || listA.isEmpty()) {
                SFMiYa sFMiYa = SFMiYa.this;
                sFMiYa.zDWsfFRp(O5Z56VT6.HicDZW.CONTACT_DELETE_CALL_DONE, sFMiYa.aXYSYCVY);
                return Unit.INSTANCE;
            }
            Iterator it2 = listA.iterator();
            while (it2.hasNext()) {
                String strC = ((TPlO3) it2.next()).c();
                if (strC != null && strC.length() != 0 && PBContactDatabase.INSTANCE.eLbhX59K(SFMiYa.this.aXYSYCVY).c1pvtY().a(strC) == 0) {
                    SFMiYa.this.ivfTYNl.add(strC);
                }
            }
            SFMiYa sFMiYa2 = SFMiYa.this;
            sFMiYa2.eLbhX59K = sFMiYa2.ivfTYNl.size();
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

    public SFMiYa(Context context, HicDZW.AAnYcst listener, int i10, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a = listener;
        this.aXYSYCVY = context;
        this.zDWsfFRp = i10;
        this.ivfTYNl = new LinkedHashSet();
        this.osx7Pl0E = 20;
        this.dUI84 = i11;
        this.oZ7qYn = new RFQ3AA8(QChIE25g.mK94T);
    }

    public final void aXYSYCVY() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(null), 3, null);
    }

    public final void zDWsfFRp(O5Z56VT6.HicDZW sycing, Context context) {
        Intrinsics.checkNotNullParameter(sycing, "sycing");
        Intrinsics.checkNotNullParameter(context, "context");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new AAnYcst(sycing, context, null), 3, null);
    }
}
