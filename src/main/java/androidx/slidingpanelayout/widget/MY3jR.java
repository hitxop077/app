package androidx.slidingpanelayout.widget;

import android.app.Activity;
import androidx.window.layout.RFQ3AA8;
import androidx.window.layout.XbU7b;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Ctz0A;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public final Executor aXYSYCVY;
    public IDClkQ0 eLbhX59K;
    public final XbU7b eszJ2B0a;
    public InterfaceC0714MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        int label;

        /* JADX INFO: renamed from: androidx.slidingpanelayout.widget.MY3jR$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0710AAnYcst implements HicDZW {
            public final /* synthetic */ HicDZW njNibPNp;
            public final /* synthetic */ MY3jR vo5p9AUA;

            /* JADX INFO: renamed from: androidx.slidingpanelayout.widget.MY3jR$AAnYcst$AAnYcst$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0711MY3jR implements JQAVH {
                public final /* synthetic */ JQAVH njNibPNp;
                public final /* synthetic */ MY3jR vo5p9AUA;

                /* JADX INFO: renamed from: androidx.slidingpanelayout.widget.MY3jR$AAnYcst$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C0712MY3jR extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public C0712MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C0711MY3jR.this.emit(null, this);
                    }
                }

                public C0711MY3jR(JQAVH jqavh, MY3jR mY3jR) {
                    this.njNibPNp = jqavh;
                    this.vo5p9AUA = mY3jR;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public Object emit(Object obj, Continuation continuation) {
                    C0712MY3jR c0712MY3jR;
                    if (continuation instanceof C0712MY3jR) {
                        c0712MY3jR = (C0712MY3jR) continuation;
                        int i10 = c0712MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0712MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c0712MY3jR = new C0712MY3jR(continuation);
                        }
                    } else {
                        c0712MY3jR = new C0712MY3jR(continuation);
                    }
                    Object obj2 = c0712MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c0712MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        JQAVH jqavh = this.njNibPNp;
                        RFQ3AA8 rfq3aa8ZDWsfFRp = this.vo5p9AUA.zDWsfFRp((androidx.window.layout.JQAVH) obj);
                        if (rfq3aa8ZDWsfFRp != null) {
                            c0712MY3jR.label = 1;
                            if (jqavh.emit(rfq3aa8ZDWsfFRp, c0712MY3jR) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public C0710AAnYcst(HicDZW hicDZW, MY3jR mY3jR) {
                this.njNibPNp = hicDZW;
                this.vo5p9AUA = mY3jR;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new C0711MY3jR(jqavh, this.vo5p9AUA), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: androidx.slidingpanelayout.widget.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0713MY3jR implements JQAVH {
            public final /* synthetic */ MY3jR njNibPNp;

            public C0713MY3jR(MY3jR mY3jR) {
                this.njNibPNp = mY3jR;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public Object emit(Object obj, Continuation continuation) {
                Unit unit;
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                InterfaceC0714MY3jR interfaceC0714MY3jR = this.njNibPNp.zDWsfFRp;
                if (interfaceC0714MY3jR == null) {
                    unit = null;
                } else {
                    interfaceC0714MY3jR.eszJ2B0a(rfq3aa8);
                    unit = Unit.INSTANCE;
                }
                return unit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? unit : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Activity activity, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new AAnYcst(this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                HicDZW hicDZWRJCQt16 = Lx1jI.rJCQt16(new C0710AAnYcst(MY3jR.this.eszJ2B0a.aXYSYCVY(this.$activity), MY3jR.this));
                C0713MY3jR c0713MY3jR = new C0713MY3jR(MY3jR.this);
                this.label = 1;
                if (hicDZWRJCQt16.collect(c0713MY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: androidx.slidingpanelayout.widget.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0714MY3jR {
        void eszJ2B0a(RFQ3AA8 rfq3aa8);
    }

    public MY3jR(XbU7b windowInfoTracker, Executor executor) {
        Intrinsics.checkNotNullParameter(windowInfoTracker, "windowInfoTracker");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.eszJ2B0a = windowInfoTracker;
        this.aXYSYCVY = executor;
    }

    public final void dUI84() {
        IDClkQ0 iDClkQ0 = this.eLbhX59K;
        if (iDClkQ0 == null) {
            return;
        }
        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
    }

    public final void ivfTYNl(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IDClkQ0 iDClkQ0 = this.eLbhX59K;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.eLbhX59K = kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Ctz0A.aXYSYCVY(this.aXYSYCVY)), null, null, new AAnYcst(activity, null), 3, null);
    }

    public final void osx7Pl0E(InterfaceC0714MY3jR onFoldingFeatureChangeListener) {
        Intrinsics.checkNotNullParameter(onFoldingFeatureChangeListener, "onFoldingFeatureChangeListener");
        this.zDWsfFRp = onFoldingFeatureChangeListener;
    }

    public final RFQ3AA8 zDWsfFRp(androidx.window.layout.JQAVH jqavh) {
        Object next;
        Iterator it2 = jqavh.eszJ2B0a().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!(((androidx.window.layout.MY3jR) next) instanceof RFQ3AA8));
        if (next instanceof RFQ3AA8) {
            return (RFQ3AA8) next;
        }
        return null;
    }
}
