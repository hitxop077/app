package com.paytm.android.chat;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.IGmZk;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Arrays;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ItX6BnZf {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Object[] $formatArgs;
        final /* synthetic */ int $id;
        final /* synthetic */ Resources $res;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Object[] $formatArgs;
            final /* synthetic */ int $id;
            final /* synthetic */ Resources $res;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Resources resources, int i10, Object[] objArr, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$res = resources;
                this.$id = i10;
                this.$formatArgs = objArr;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$res, this.$id, this.$formatArgs, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String strZDWsfFRp = N2.MY3jR.eszJ2B0a().eTQUrp().zDWsfFRp(this.$res.getResourceEntryName(this.$id));
                if (StringsKt.isBlank(strZDWsfFRp)) {
                    strZDWsfFRp = this.$res.getString(this.$id);
                    Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "getString(...)");
                }
                Object[] objArr = this.$formatArgs;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                String str = String.format(strZDWsfFRp, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Resources resources, int i10, Object[] objArr, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$res = resources;
            this.$id = i10;
            this.$formatArgs = objArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$res, this.$id, this.$formatArgs, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(IGmZk iGmZk, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(iGmZk, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IGmZk iGmZk;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IGmZk iGmZk2 = (IGmZk) this.L$0;
                UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
                MY3jR mY3jR = new MY3jR(this.$res, this.$id, this.$formatArgs, null);
                this.L$0 = iGmZk2;
                this.label = 1;
                Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, mY3jR, this);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iGmZk = iGmZk2;
                obj = objDUI84;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iGmZk = (IGmZk) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            iGmZk.setValue(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Resources $res;
        final /* synthetic */ GMtmhHQ $this_getString;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.paytm.android.chat.ItX6BnZf$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0908MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Resources $res;
            final /* synthetic */ GMtmhHQ $this_getString;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0908MY3jR(GMtmhHQ gMtmhHQ, Resources resources, Continuation<? super C0908MY3jR> continuation) {
                super(2, continuation);
                this.$this_getString = gMtmhHQ;
                this.$res = resources;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0908MY3jR(this.$this_getString, this.$res, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                GMtmhHQ gMtmhHQ = this.$this_getString;
                if (!(gMtmhHQ instanceof GMtmhHQ.MY3jR)) {
                    if (gMtmhHQ instanceof GMtmhHQ.AAnYcst) {
                        return ((GMtmhHQ.AAnYcst) gMtmhHQ).eszJ2B0a();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                int iAXYSYCVY = ((GMtmhHQ.MY3jR) gMtmhHQ).aXYSYCVY();
                String strZDWsfFRp = N2.MY3jR.eszJ2B0a().eTQUrp().zDWsfFRp(this.$res.getResourceEntryName(iAXYSYCVY));
                if (StringsKt.isBlank(strZDWsfFRp)) {
                    strZDWsfFRp = this.$res.getString(iAXYSYCVY);
                    Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "getString(...)");
                }
                Object[] array = ((GMtmhHQ.MY3jR) this.$this_getString).eszJ2B0a().toArray(new Object[0]);
                Object[] objArrCopyOf = Arrays.copyOf(array, array.length);
                String str = String.format(strZDWsfFRp, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
                return ((C0908MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(GMtmhHQ gMtmhHQ, Resources resources, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$this_getString = gMtmhHQ;
            this.$res = resources;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$this_getString, this.$res, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(IGmZk iGmZk, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(iGmZk, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IGmZk iGmZk;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IGmZk iGmZk2 = (IGmZk) this.L$0;
                UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
                C0908MY3jR c0908MY3jR = new C0908MY3jR(this.$this_getString, this.$res, null);
                this.L$0 = iGmZk2;
                this.label = 1;
                Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, c0908MY3jR, this);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iGmZk = iGmZk2;
                obj = objDUI84;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iGmZk = (IGmZk) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            iGmZk.setValue(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $id;
        final /* synthetic */ Resources $res;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ int $id;
            final /* synthetic */ Resources $res;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Resources resources, int i10, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$res = resources;
                this.$id = i10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$res, this.$id, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String strZDWsfFRp = N2.MY3jR.eszJ2B0a().eTQUrp().zDWsfFRp(this.$res.getResourceEntryName(this.$id));
                if (!StringsKt.isBlank(strZDWsfFRp)) {
                    return strZDWsfFRp;
                }
                String string = this.$res.getString(this.$id);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Resources resources, int i10, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$res = resources;
            this.$id = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$res, this.$id, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(IGmZk iGmZk, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(iGmZk, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IGmZk iGmZk;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IGmZk iGmZk2 = (IGmZk) this.L$0;
                UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
                MY3jR mY3jR = new MY3jR(this.$res, this.$id, null);
                this.L$0 = iGmZk2;
                this.label = 1;
                Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, mY3jR, this);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iGmZk = iGmZk2;
                obj = objDUI84;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iGmZk = (IGmZk) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            iGmZk.setValue(obj);
            return Unit.INSTANCE;
        }
    }

    public static final QwG7ExJ dUI84(int i10, Object[] formatArgs, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        sFMiYa.rJCQt16(-355217522);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-355217522, i11, -1, "com.paytm.android.chat.localizedString (TextExtension.kt:68)");
        }
        Resources resources = ((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84())).getResources();
        Integer numValueOf = Integer.valueOf(i10);
        sFMiYa.rJCQt16(1849434622);
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = new Function1() { // from class: com.paytm.android.chat.AliKj1I
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ItX6BnZf.oZ7qYn(obj);
                }
            };
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        String strJoinToString$default = ArraysKt.joinToString$default(formatArgs, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) objSgXstV, 31, (Object) null);
        sFMiYa.rJCQt16(-1746271574);
        boolean zANB31q = sFMiYa.aNB31q(resources) | ((((i11 & 14) ^ 6) > 4 && sFMiYa.n84TFkA9(i10)) || (i11 & 6) == 4) | sFMiYa.aNB31q(formatArgs);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = new AAnYcst(resources, i10, formatArgs, null);
            sFMiYa.z3luKc(objSgXstV2);
        }
        sFMiYa.uYRSwDm();
        QwG7ExJ qwG7ExJUTIfLNK0 = SvaBAkIt.uTIfLNK0("", numValueOf, strJoinToString$default, (Function2) objSgXstV2, sFMiYa, ((i11 << 3) & 112) | 6);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return qwG7ExJUTIfLNK0;
    }

    public static final QwG7ExJ eLbhX59K(GMtmhHQ gMtmhHQ, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        String strEszJ2B0a;
        Intrinsics.checkNotNullParameter(gMtmhHQ, "<this>");
        sFMiYa.rJCQt16(849523968);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(849523968, i10, -1, "com.paytm.android.chat.getString (TextExtension.kt:44)");
        }
        Resources resources = ((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84())).getResources();
        sFMiYa.rJCQt16(348750693);
        if (gMtmhHQ instanceof GMtmhHQ.MY3jR) {
            GMtmhHQ.MY3jR mY3jR = (GMtmhHQ.MY3jR) gMtmhHQ;
            int iAXYSYCVY = mY3jR.aXYSYCVY();
            List listEszJ2B0a = mY3jR.eszJ2B0a();
            sFMiYa.rJCQt16(1849434622);
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.PGzD6265
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ItX6BnZf.ivfTYNl(obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            strEszJ2B0a = iAXYSYCVY + CollectionsKt.joinToString$default(listEszJ2B0a, null, null, null, 0, null, (Function1) objSgXstV, 31, null);
        } else {
            if (!(gMtmhHQ instanceof GMtmhHQ.AAnYcst)) {
                throw new NoWhenBranchMatchedException();
            }
            strEszJ2B0a = ((GMtmhHQ.AAnYcst) gMtmhHQ).eszJ2B0a();
        }
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-1633490746);
        boolean zANB31q = ((((i10 & 14) ^ 6) > 4 && sFMiYa.mTWLV(gMtmhHQ)) || (i10 & 6) == 4) | sFMiYa.aNB31q(resources);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV2 = new MY3jR(gMtmhHQ, resources, null);
            sFMiYa.z3luKc(objSgXstV2);
        }
        sFMiYa.uYRSwDm();
        QwG7ExJ qwG7ExJUYRSwDm = SvaBAkIt.uYRSwDm("", strEszJ2B0a, (Function2) objSgXstV2, sFMiYa, 6);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return qwG7ExJUYRSwDm;
    }

    public static final CharSequence ivfTYNl(Object it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return String.valueOf(it2.hashCode());
    }

    public static final CharSequence oZ7qYn(Object it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return String.valueOf(it2.hashCode());
    }

    public static final QwG7ExJ osx7Pl0E(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(-1051924485);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1051924485, i11, -1, "com.paytm.android.chat.localizedString (TextExtension.kt:82)");
        }
        Resources resources = ((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84())).getResources();
        Integer numValueOf = Integer.valueOf(i10);
        sFMiYa.rJCQt16(-1633490746);
        boolean zANB31q = sFMiYa.aNB31q(resources) | ((((i11 & 14) ^ 6) > 4 && sFMiYa.n84TFkA9(i10)) || (i11 & 6) == 4);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new RFQ3AA8(resources, i10, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        QwG7ExJ qwG7ExJUYRSwDm = SvaBAkIt.uYRSwDm("", numValueOf, (Function2) objSgXstV, sFMiYa, ((i11 << 3) & 112) | 6);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return qwG7ExJUYRSwDm;
    }

    public static final String zDWsfFRp(GMtmhHQ gMtmhHQ, Context context) {
        Intrinsics.checkNotNullParameter(gMtmhHQ, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (gMtmhHQ instanceof GMtmhHQ.AAnYcst) {
            return ((GMtmhHQ.AAnYcst) gMtmhHQ).eszJ2B0a();
        }
        if (!(gMtmhHQ instanceof GMtmhHQ.MY3jR)) {
            throw new NoWhenBranchMatchedException();
        }
        GMtmhHQ.MY3jR mY3jR = (GMtmhHQ.MY3jR) gMtmhHQ;
        int iAXYSYCVY = mY3jR.aXYSYCVY();
        Object[] array = mY3jR.eszJ2B0a().toArray(new Object[0]);
        String string = context.getString(iAXYSYCVY, Arrays.copyOf(array, array.length));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
