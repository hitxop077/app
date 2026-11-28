package androidx.work.impl.constraints;

import android.os.Build;
import androidx.work.H8UuVVi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.internal.VVpVRy;
import weea2.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW {
    public final List eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW[] njNibPNp;

        /* JADX INFO: renamed from: androidx.work.impl.constraints.HicDZW$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0734AAnYcst extends SuspendLambda implements Function3 {
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            public C0734AAnYcst(Continuation continuation) {
                super(3, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                androidx.work.impl.constraints.AAnYcst aAnYcst;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.JQAVH jqavh = (kotlinx.coroutines.flow.JQAVH) this.L$0;
                    androidx.work.impl.constraints.AAnYcst[] aAnYcstArr = (androidx.work.impl.constraints.AAnYcst[]) ((Object[]) this.L$1);
                    int length = aAnYcstArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            aAnYcst = null;
                            break;
                        }
                        aAnYcst = aAnYcstArr[i11];
                        if (!Intrinsics.areEqual(aAnYcst, androidx.work.impl.constraints.AAnYcst.MY3jR.eszJ2B0a)) {
                            break;
                        }
                        i11++;
                    }
                    if (aAnYcst == null) {
                        aAnYcst = androidx.work.impl.constraints.AAnYcst.MY3jR.eszJ2B0a;
                    }
                    this.label = 1;
                    if (jqavh.emit(aAnYcst, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, androidx.work.impl.constraints.AAnYcst[] aAnYcstArr, Continuation<? super Unit> continuation) {
                C0734AAnYcst c0734AAnYcst = new C0734AAnYcst(continuation);
                c0734AAnYcst.L$0 = jqavh;
                c0734AAnYcst.L$1 = aAnYcstArr;
                return c0734AAnYcst.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ kotlinx.coroutines.flow.HicDZW[] $flowArray;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(kotlinx.coroutines.flow.HicDZW[] hicDZWArr) {
                super(0);
                this.$flowArray = hicDZWArr;
            }

            @Override // kotlin.jvm.functions.Function0
            public final androidx.work.impl.constraints.AAnYcst[] invoke() {
                return new androidx.work.impl.constraints.AAnYcst[this.$flowArray.length];
            }
        }

        public AAnYcst(kotlinx.coroutines.flow.HicDZW[] hicDZWArr) {
            this.njNibPNp = hicDZWArr;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            kotlinx.coroutines.flow.HicDZW[] hicDZWArr = this.njNibPNp;
            Object objEszJ2B0a = VVpVRy.eszJ2B0a(jqavh, hicDZWArr, new MY3jR(hicDZWArr), new C0734AAnYcst(null), continuation);
            return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(androidx.work.impl.constraints.controllers.LNd998w it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            String simpleName = it2.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "it.javaClass.simpleName");
            return simpleName;
        }
    }

    public HicDZW(List controllers) {
        Intrinsics.checkNotNullParameter(controllers, "controllers");
        this.eszJ2B0a = controllers;
    }

    public final kotlinx.coroutines.flow.HicDZW aXYSYCVY(JmXmcSi spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        List list = this.eszJ2B0a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((androidx.work.impl.constraints.controllers.LNd998w) obj).eLbhX59K(spec)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((androidx.work.impl.constraints.controllers.LNd998w) it2.next()).eszJ2B0a(spec.zPJpxWz));
        }
        return Lx1jI.rJCQt16(new AAnYcst((kotlinx.coroutines.flow.HicDZW[]) CollectionsKt.toList(arrayList2).toArray(new kotlinx.coroutines.flow.HicDZW[0])));
    }

    public final boolean eszJ2B0a(JmXmcSi workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        List list = this.eszJ2B0a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((androidx.work.impl.constraints.controllers.LNd998w) obj).aXYSYCVY(workSpec)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            H8UuVVi.ivfTYNl().eszJ2B0a(JQAVH.eszJ2B0a, "Work " + workSpec.eszJ2B0a + " constrained by " + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, MY3jR.INSTANCE, 31, null));
        }
        return arrayList.isEmpty();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HicDZW(v1rhqhyl.VVpVRy trackers) {
        this(CollectionsKt.listOfNotNull((Object[]) new androidx.work.impl.constraints.controllers.LNd998w[]{new androidx.work.impl.constraints.controllers.AAnYcst(trackers.eszJ2B0a()), new androidx.work.impl.constraints.controllers.RFQ3AA8(trackers.aXYSYCVY()), new androidx.work.impl.constraints.controllers.HicDZW(trackers.ivfTYNl()), new androidx.work.impl.constraints.controllers.N1vNRFSd(trackers.zDWsfFRp()), new androidx.work.impl.constraints.controllers.GU39Hcg(trackers.zDWsfFRp()), new androidx.work.impl.constraints.controllers.W7Cnq5(trackers.zDWsfFRp()), new androidx.work.impl.constraints.controllers.XbU7b(trackers.zDWsfFRp()), Build.VERSION.SDK_INT >= 28 ? JQAVH.eszJ2B0a(trackers.eLbhX59K()) : null}));
        Intrinsics.checkNotNullParameter(trackers, "trackers");
    }
}
