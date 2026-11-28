package androidx.datastore.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GU39Hcg {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends ContinuationImpl {
            Object L$0;
            Object L$1;
            int label;
            /* synthetic */ Object result;

            public AAnYcst(Continuation<? super AAnYcst> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return MY3jR.this.eLbhX59K(null, null, this);
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.core.GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0584MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ List<W7Cnq5> $migrations;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0584MY3jR(List<? extends W7Cnq5> list, Continuation<? super C0584MY3jR> continuation) {
                super(2, continuation);
                this.$migrations = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0584MY3jR c0584MY3jR = new C0584MY3jR(this.$migrations, continuation);
                c0584MY3jR.L$0 = obj;
                return c0584MY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(O5Z56VT6 o5z56vt6, Continuation<? super Unit> continuation) {
                return ((C0584MY3jR) create(o5z56vt6, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    O5Z56VT6 o5z56vt6 = (O5Z56VT6) this.L$0;
                    MY3jR mY3jR = GU39Hcg.eszJ2B0a;
                    List<W7Cnq5> list = this.$migrations;
                    this.label = 1;
                    if (mY3jR.eLbhX59K(list, o5z56vt6, this) == coroutine_suspended) {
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
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            final /* synthetic */ List<Function1<Continuation<? super Unit>, Object>> $cleanUps;
            final /* synthetic */ List<W7Cnq5> $migrations;
            /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            /* JADX INFO: renamed from: androidx.datastore.core.GU39Hcg$MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            /* JADX INFO: loaded from: classes7.dex */
            public static final class C0585MY3jR extends SuspendLambda implements Function1 {
                final /* synthetic */ W7Cnq5 $migration;
                int label;

                public C0585MY3jR(W7Cnq5 w7Cnq5, Continuation<? super C0585MY3jR> continuation) {
                    super(1, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Continuation<?> continuation) {
                    return new C0585MY3jR(null, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        throw null;
                    }
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Continuation<? super Unit> continuation) {
                    return ((C0585MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public RFQ3AA8(List<? extends W7Cnq5> list, List<Function1<Continuation<? super Unit>, Object>> list2, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.$migrations = list;
                this.$cleanUps = list2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$migrations, this.$cleanUps, continuation);
                rfq3aa8.L$0 = obj;
                return rfq3aa8;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                List<Function1<Continuation<? super Unit>, Object>> list;
                Iterator it2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    obj = this.L$0;
                    List<W7Cnq5> list2 = this.$migrations;
                    list = this.$cleanUps;
                    it2 = list2.iterator();
                } else if (i10 == 1) {
                    Object obj2 = this.L$3;
                    android.support.v4.media.MY3jR.eszJ2B0a(this.L$2);
                    Iterator it3 = (Iterator) this.L$1;
                    List<Function1<Continuation<? super Unit>, Object>> list3 = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        list3.add(new C0585MY3jR(null, null));
                        this.L$0 = list3;
                        this.L$1 = it3;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 2;
                        throw null;
                    }
                    obj = obj2;
                    it2 = it3;
                    list = list3;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it2 = (Iterator) this.L$1;
                    list = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (!it2.hasNext()) {
                    return obj;
                }
                android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                this.L$0 = list;
                this.L$1 = it2;
                this.L$2 = null;
                this.L$3 = obj;
                this.label = 1;
                throw null;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Continuation<Object> continuation) {
                return ((RFQ3AA8) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Function2 aXYSYCVY(List migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            return new C0584MY3jR(migrations, null);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0071  */
        /* JADX WARN: Code duplicated, block: B:37:0x009a  */
        /* JADX WARN: Code duplicated, block: B:39:0x009d  */
        /* JADX WARN: Code duplicated, block: B:43:0x0083 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x006b->B:45:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v3, types: [T, java.lang.Throwable] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0088 -> B:25:0x006b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x008b -> B:25:0x006b). Please report as a decompilation issue!!! */
        public final Object eLbhX59K(List list, O5Z56VT6 o5z56vt6, Continuation continuation) throws Throwable {
            AAnYcst aAnYcst;
            List list2;
            Ref.ObjectRef objectRef;
            Iterator it2;
            Throwable th2;
            Function1 function1;
            if (continuation instanceof AAnYcst) {
                aAnYcst = (AAnYcst) continuation;
                int i10 = aAnYcst.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aAnYcst.label = i10 - Integer.MIN_VALUE;
                } else {
                    aAnYcst = new AAnYcst(continuation);
                }
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
            Object obj = aAnYcst.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = aAnYcst.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList();
                Function2 rfq3aa8 = new RFQ3AA8(list, arrayList, null);
                aAnYcst.L$0 = arrayList;
                aAnYcst.label = 1;
                if (o5z56vt6.eszJ2B0a(rfq3aa8, aAnYcst) != coroutine_suspended) {
                    list2 = arrayList;
                }
                return coroutine_suspended;
            }
            if (i11 == 1) {
                list2 = (List) aAnYcst.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it2 = (Iterator) aAnYcst.L$1;
                objectRef = (Ref.ObjectRef) aAnYcst.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th3) {
                    T t10 = objectRef.element;
                    if (t10 == 0) {
                        objectRef.element = th3;
                    } else {
                        Intrinsics.checkNotNull(t10);
                        ExceptionsKt.addSuppressed((Throwable) t10, th3);
                    }
                }
            }
            while (it2.hasNext()) {
                function1 = (Function1) it2.next();
                aAnYcst.L$0 = objectRef;
                aAnYcst.L$1 = it2;
                aAnYcst.label = 2;
                if (function1.invoke(aAnYcst) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            th2 = (Throwable) objectRef.element;
            if (th2 == null) {
                return Unit.INSTANCE;
            }
            throw th2;
            objectRef = new Ref.ObjectRef();
            it2 = list2.iterator();
            while (it2.hasNext()) {
                function1 = (Function1) it2.next();
                aAnYcst.L$0 = objectRef;
                aAnYcst.L$1 = it2;
                aAnYcst.label = 2;
                if (function1.invoke(aAnYcst) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            th2 = (Throwable) objectRef.element;
            if (th2 == null) {
                return Unit.INSTANCE;
            }
            throw th2;
        }

        public MY3jR() {
        }
    }
}
