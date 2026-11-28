package androidx.compose.material;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class HUx1xD {
    public static final MY3jR rJCQt16 = new MY3jR(null);
    public final Function1 aXYSYCVY;
    public final androidx.compose.runtime.FjjWA4N eLbhX59K;
    public final androidx.compose.animation.core.HicDZW eszJ2B0a;
    public final androidx.compose.runtime.FjjWA4N zDWsfFRp = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
    public final androidx.compose.runtime.BcXKTU ivfTYNl = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
    public final androidx.compose.runtime.BcXKTU osx7Pl0E = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
    public final androidx.compose.runtime.BcXKTU dUI84 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
    public final androidx.compose.runtime.FjjWA4N oZ7qYn = AWBQ0Hz.ivfTYNl(null, null, 2, null);
    public final androidx.compose.runtime.FjjWA4N rjljd6i = AWBQ0Hz.ivfTYNl(MapsKt.emptyMap(), null, 2, null);
    public final kotlinx.coroutines.flow.HicDZW zPJpxWz = kotlinx.coroutines.flow.Lx1jI.oqgjooY(new HicDZW(SvaBAkIt.rtsRj(new N1vNRFSd())), 1);
    public float qLLw0g = Float.NEGATIVE_INFINITY;
    public float q1ORKN = Float.POSITIVE_INFINITY;
    public final androidx.compose.runtime.FjjWA4N uTIfLNK0 = AWBQ0Hz.ivfTYNl(JQAVH.INSTANCE, null, 2, null);
    public final androidx.compose.runtime.BcXKTU uYRSwDm = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
    public final androidx.compose.runtime.FjjWA4N yxejkub = AWBQ0Hz.ivfTYNl(null, null, 2, null);
    public final androidx.compose.foundation.gestures.XR9Xco mTWLV = androidx.compose.foundation.gestures.JmXmcSi.eszJ2B0a(new LNd998w());

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.HicDZW $spec;
        final /* synthetic */ float $target;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.foundation.gestures.NUIvmoc $$this$drag;
            final /* synthetic */ Ref.FloatRef $prevValue;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.foundation.gestures.NUIvmoc nUIvmoc, Ref.FloatRef floatRef) {
                super(1);
                this.$$this$drag = nUIvmoc;
                this.$prevValue = floatRef;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.animation.core.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.animation.core.MY3jR mY3jR) {
                this.$$this$drag.eszJ2B0a(((Number) mY3jR.uYRSwDm()).floatValue() - this.$prevValue.element);
                this.$prevValue.element = ((Number) mY3jR.uYRSwDm()).floatValue();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(float f10, androidx.compose.animation.core.HicDZW hicDZW, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$target = f10;
            this.$spec = hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = HUx1xD.this.new AAnYcst(this.$target, this.$spec, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.foundation.gestures.NUIvmoc nUIvmoc, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(nUIvmoc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.foundation.gestures.NUIvmoc nUIvmoc = (androidx.compose.foundation.gestures.NUIvmoc) this.L$0;
                    Ref.FloatRef floatRef = new Ref.FloatRef();
                    floatRef.element = HUx1xD.this.dUI84.eszJ2B0a();
                    HUx1xD.this.oZ7qYn.setValue(Boxing.boxFloat(this.$target));
                    HUx1xD.this.wtGiK9b(true);
                    androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY = androidx.compose.animation.core.AAnYcst.aXYSYCVY(floatRef.element, 0.0f, 2, null);
                    Float fBoxFloat = Boxing.boxFloat(this.$target);
                    androidx.compose.animation.core.HicDZW hicDZW = this.$spec;
                    MY3jR mY3jR = new MY3jR(nUIvmoc, floatRef);
                    this.label = 1;
                    if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jRAXYSYCVY, fBoxFloat, hicDZW, null, mY3jR, this, 4, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                HUx1xD.this.oZ7qYn.setValue(null);
                HUx1xD.this.wtGiK9b(false);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                HUx1xD.this.oZ7qYn.setValue(null);
                HUx1xD.this.wtGiK9b(false);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ float $target;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HUx1xD this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(float f10, HUx1xD hUx1xD, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$target = f10;
            this.this$0 = hUx1xD;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            GU39Hcg gU39Hcg = new GU39Hcg(this.$target, this.this$0, continuation);
            gU39Hcg.L$0 = obj;
            return gU39Hcg;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.foundation.gestures.NUIvmoc nUIvmoc, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(nUIvmoc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((androidx.compose.foundation.gestures.NUIvmoc) this.L$0).eszJ2B0a(this.$target - this.this$0.dUI84.eszJ2B0a());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: androidx.compose.material.HUx1xD$HicDZW$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0438MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C0438MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C0438MY3jR c0438MY3jR;
                if (continuation instanceof C0438MY3jR) {
                    c0438MY3jR = (C0438MY3jR) continuation;
                    int i10 = c0438MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0438MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0438MY3jR = new C0438MY3jR(continuation);
                    }
                } else {
                    c0438MY3jR = new C0438MY3jR(continuation);
                }
                Object obj2 = c0438MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0438MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    if (!((Map) obj).isEmpty()) {
                        c0438MY3jR.label = 1;
                        if (jqavh.emit(obj, c0438MY3jR) == coroutine_suspended) {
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

        public HicDZW(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function2 {
        public static final JQAVH INSTANCE = new JQAVH();

        public JQAVH() {
            super(2);
        }

        public final Float invoke(float f10, float f11) {
            return Float.valueOf(0.0f);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        public LNd998w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f10) {
            float fEszJ2B0a = HUx1xD.this.dUI84.eszJ2B0a() + f10;
            float fCoerceIn = RangesKt.coerceIn(fEszJ2B0a, HUx1xD.this.rtsRj(), HUx1xD.this.jAM6dcNA());
            float f11 = fEszJ2B0a - fCoerceIn;
            Q5YIo q5YIoBsO5Vo = HUx1xD.this.bsO5Vo();
            HUx1xD.this.ivfTYNl.mTWLV(fCoerceIn + (q5YIoBsO5Vo != null ? q5YIoBsO5Vo.eszJ2B0a(f11) : 0.0f));
            HUx1xD.this.osx7Pl0E.mTWLV(f11);
            HUx1xD.this.dUI84.mTWLV(fEszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.animation.core.HicDZW $animationSpec;
            final /* synthetic */ Function1<Object, Boolean> $confirmStateChange;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(androidx.compose.animation.core.HicDZW hicDZW, Function1<Object, Boolean> function1) {
                super(1);
                this.$animationSpec = hicDZW;
                this.$confirmStateChange = function1;
            }

            @Override // kotlin.jvm.functions.Function1
            public final HUx1xD invoke(Object obj) {
                return new HUx1xD(obj, this.$animationSpec, this.$confirmStateChange);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.material.HUx1xD$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0439MY3jR extends Lambda implements Function2 {
            public static final C0439MY3jR INSTANCE = new C0439MY3jR();

            public C0439MY3jR() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.runtime.saveable.Bv3FS bv3FS, HUx1xD hUx1xD) {
                return hUx1xD.yxejkub();
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.compose.runtime.saveable.JQAVH eszJ2B0a(androidx.compose.animation.core.HicDZW hicDZW, Function1 function1) {
            return androidx.compose.runtime.saveable.Lx1jI.eszJ2B0a(C0439MY3jR.INSTANCE, new AAnYcst(hicDZW, function1));
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        public N1vNRFSd() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<Float, Object> invoke() {
            return HUx1xD.this.q1ORKN();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements kotlinx.coroutines.flow.JQAVH {
        public final /* synthetic */ androidx.compose.animation.core.HicDZW gmzPK;
        public final /* synthetic */ Object njNibPNp;
        public final /* synthetic */ HUx1xD vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends ContinuationImpl {
            Object L$0;
            Object L$1;
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return RFQ3AA8.this.emit(null, this);
            }
        }

        public RFQ3AA8(Object obj, HUx1xD hUx1xD, androidx.compose.animation.core.HicDZW hicDZW) {
            this.njNibPNp = obj;
            this.vo5p9AUA = hUx1xD;
            this.gmzPK = hicDZW;
        }

        /* JADX WARN: Code duplicated, block: B:28:0x007c  */
        /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:48:0x0114  */
        /* JADX WARN: Code duplicated, block: B:55:0x0095 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x0076 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:60:0x00fc A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:62:0x00dd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Object emit(Map map, Continuation continuation) throws Throwable {
            MY3jR mY3jR;
            RFQ3AA8 rfq3aa8;
            float fEszJ2B0a;
            LinkedHashMap linkedHashMap;
            Object objFirstOrNull;
            float fEszJ2B0a2;
            LinkedHashMap linkedHashMap2;
            Object objFirstOrNull2;
            if (continuation instanceof MY3jR) {
                mY3jR = (MY3jR) continuation;
                int i10 = mY3jR.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    mY3jR.label = i10 - Integer.MIN_VALUE;
                } else {
                    mY3jR = new MY3jR(continuation);
                }
            } else {
                mY3jR = new MY3jR(continuation);
            }
            Object obj = mY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = mY3jR.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = (Map) mY3jR.L$1;
                rfq3aa8 = (RFQ3AA8) mY3jR.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    fEszJ2B0a2 = rfq3aa8.vo5p9AUA.dUI84.eszJ2B0a();
                    linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        if (Math.abs(((Number) entry.getKey()).floatValue() - fEszJ2B0a2) < 0.5f) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    objFirstOrNull2 = CollectionsKt.firstOrNull(linkedHashMap2.values());
                    if (objFirstOrNull2 == null) {
                        objFirstOrNull2 = rfq3aa8.vo5p9AUA.yxejkub();
                    }
                    rfq3aa8.vo5p9AUA.jdF33N(objFirstOrNull2);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    fEszJ2B0a = rfq3aa8.vo5p9AUA.dUI84.eszJ2B0a();
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry2 : map.entrySet()) {
                        if (Math.abs(((Number) entry2.getKey()).floatValue() - fEszJ2B0a) < 0.5f) {
                            linkedHashMap.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    objFirstOrNull = CollectionsKt.firstOrNull(linkedHashMap.values());
                    if (objFirstOrNull == null) {
                        objFirstOrNull = rfq3aa8.vo5p9AUA.yxejkub();
                    }
                    rfq3aa8.vo5p9AUA.jdF33N(objFirstOrNull);
                    throw th;
                }
            }
            ResultKt.throwOnFailure(obj);
            try {
                Float fOsx7Pl0E = FtzTzIH2.osx7Pl0E(map, this.njNibPNp);
                if (fOsx7Pl0E == null) {
                    throw new IllegalArgumentException("The target value must have an associated anchor.");
                }
                HUx1xD hUx1xD = this.vo5p9AUA;
                float fFloatValue = fOsx7Pl0E.floatValue();
                androidx.compose.animation.core.HicDZW hicDZW = this.gmzPK;
                mY3jR.L$0 = this;
                mY3jR.L$1 = map;
                mY3jR.label = 1;
                if (hUx1xD.oZ7qYn(fFloatValue, hicDZW, mY3jR) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                rfq3aa8 = this;
                fEszJ2B0a2 = rfq3aa8.vo5p9AUA.dUI84.eszJ2B0a();
                linkedHashMap2 = new LinkedHashMap();
                while (r7.hasNext()) {
                    if (Math.abs(((Number) entry.getKey()).floatValue() - fEszJ2B0a2) < 0.5f) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                objFirstOrNull2 = CollectionsKt.firstOrNull(linkedHashMap2.values());
                if (objFirstOrNull2 == null) {
                    objFirstOrNull2 = rfq3aa8.vo5p9AUA.yxejkub();
                }
                rfq3aa8.vo5p9AUA.jdF33N(objFirstOrNull2);
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
                rfq3aa8 = this;
                fEszJ2B0a = rfq3aa8.vo5p9AUA.dUI84.eszJ2B0a();
                linkedHashMap = new LinkedHashMap();
                while (r7.hasNext()) {
                    if (Math.abs(((Number) entry2.getKey()).floatValue() - fEszJ2B0a) < 0.5f) {
                        linkedHashMap.put(entry2.getKey(), entry2.getValue());
                    }
                }
                objFirstOrNull = CollectionsKt.firstOrNull(linkedHashMap.values());
                if (objFirstOrNull == null) {
                    objFirstOrNull = rfq3aa8.vo5p9AUA.yxejkub();
                }
                rfq3aa8.vo5p9AUA.jdF33N(objFirstOrNull);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        float F$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HUx1xD.this.eTQUrp(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements kotlinx.coroutines.flow.JQAVH {
        public final /* synthetic */ float vo5p9AUA;

        public XbU7b(float f10) {
            this.vo5p9AUA = f10;
        }

        @Override // kotlinx.coroutines.flow.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Object emit(Map map, Continuation continuation) {
            Float fOsx7Pl0E = FtzTzIH2.osx7Pl0E(map, HUx1xD.this.yxejkub());
            Intrinsics.checkNotNull(fOsx7Pl0E);
            float fFloatValue = fOsx7Pl0E.floatValue();
            Object obj = map.get(Boxing.boxFloat(FtzTzIH2.zDWsfFRp(((Number) HUx1xD.this.oyaOvpOs().getValue()).floatValue(), fFloatValue, map.keySet(), HUx1xD.this.sMxPLer(), this.vo5p9AUA, HUx1xD.this.c1pvtY())));
            if (obj != null && ((Boolean) HUx1xD.this.uYRSwDm().invoke(obj)).booleanValue()) {
                Object objZPJpxWz = HUx1xD.zPJpxWz(HUx1xD.this, obj, null, continuation, 2, null);
                return objZPJpxWz == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZPJpxWz : Unit.INSTANCE;
            }
            HUx1xD hUx1xD = HUx1xD.this;
            Object objOZ7qYn = hUx1xD.oZ7qYn(fFloatValue, hUx1xD.uTIfLNK0(), continuation);
            return objOZ7qYn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOZ7qYn : Unit.INSTANCE;
        }
    }

    public HUx1xD(Object obj, androidx.compose.animation.core.HicDZW hicDZW, Function1 function1) {
        this.eszJ2B0a = hicDZW;
        this.aXYSYCVY = function1;
        this.eLbhX59K = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
    }

    public static /* synthetic */ Object zPJpxWz(HUx1xD hUx1xD, Object obj, androidx.compose.animation.core.HicDZW hicDZW, Continuation continuation, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateTo");
        }
        if ((i10 & 2) != 0) {
            hicDZW = hUx1xD.eszJ2B0a;
        }
        return hUx1xD.rjljd6i(obj, hicDZW, continuation);
    }

    public final Q5YIo bsO5Vo() {
        return (Q5YIo) this.yxejkub.getValue();
    }

    public final float c1pvtY() {
        return this.uYRSwDm.eszJ2B0a();
    }

    public final boolean eImdmIyv() {
        return ((Boolean) this.zDWsfFRp.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:87:0x0218  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009f, code lost:
    
        if (egsKh(r10, r0) == r1) goto L86;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21, types: [float] */
    /* JADX WARN: Type inference failed for: r10v76, types: [float] */
    /* JADX WARN: Type inference failed for: r10v78, types: [float] */
    /* JADX WARN: Type inference failed for: r10v83 */
    /* JADX WARN: Type inference failed for: r10v84 */
    /* JADX WARN: Type inference failed for: r10v85 */
    /* JADX WARN: Type inference failed for: r10v86 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object eTQUrp(java.util.Map r10, java.util.Map r11, kotlin.coroutines.Continuation r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.HUx1xD.eTQUrp(java.util.Map, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object egsKh(float f10, Continuation continuation) {
        Object objEszJ2B0a = androidx.compose.foundation.gestures.XR9Xco.eszJ2B0a(this.mTWLV, null, new GU39Hcg(f10, this, null), continuation, 1, null);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }

    public final void fk0tr(Function2 function2) {
        this.uTIfLNK0.setValue(function2);
    }

    public final void gA0EO(Q5YIo q5YIo) {
        this.yxejkub.setValue(q5YIo);
    }

    public final float jAM6dcNA() {
        return this.q1ORKN;
    }

    public final void jdF33N(Object obj) {
        this.eLbhX59K.setValue(obj);
    }

    public final Object mK94T(float f10, Continuation continuation) {
        Object objCollect = this.zPJpxWz.collect(new XbU7b(f10), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final float mTWLV() {
        Float fOsx7Pl0E = FtzTzIH2.osx7Pl0E(q1ORKN(), yxejkub());
        if (fOsx7Pl0E == null) {
            return 0.0f;
        }
        return Math.signum(((Number) oyaOvpOs().getValue()).floatValue() - fOsx7Pl0E.floatValue());
    }

    public final PI2oT3rO n84TFkA9() {
        Object objYxejkub;
        Object value;
        float fFloatValue;
        List listIvfTYNl = FtzTzIH2.ivfTYNl(((Number) oyaOvpOs().getValue()).floatValue(), q1ORKN().keySet());
        int size = listIvfTYNl.size();
        if (size == 0) {
            Object objYxejkub2 = yxejkub();
            objYxejkub = yxejkub();
            value = objYxejkub2;
            fFloatValue = 1.0f;
        } else if (size != 1) {
            Pair pair = mTWLV() > 0.0f ? TuplesKt.to(listIvfTYNl.get(0), listIvfTYNl.get(1)) : TuplesKt.to(listIvfTYNl.get(1), listIvfTYNl.get(0));
            float fFloatValue2 = ((Number) pair.component1()).floatValue();
            float fFloatValue3 = ((Number) pair.component2()).floatValue();
            value = MapsKt.getValue(q1ORKN(), Float.valueOf(fFloatValue2));
            objYxejkub = MapsKt.getValue(q1ORKN(), Float.valueOf(fFloatValue3));
            fFloatValue = (((Number) oyaOvpOs().getValue()).floatValue() - fFloatValue2) / (fFloatValue3 - fFloatValue2);
        } else {
            Object value2 = MapsKt.getValue(q1ORKN(), listIvfTYNl.get(0));
            objYxejkub = MapsKt.getValue(q1ORKN(), listIvfTYNl.get(0));
            fFloatValue = 1.0f;
            value = value2;
        }
        return new PI2oT3rO(value, objYxejkub, fFloatValue);
    }

    public final void nyeBEo(Map map) {
        this.rjljd6i.setValue(map);
    }

    public final Object oZ7qYn(float f10, androidx.compose.animation.core.HicDZW hicDZW, Continuation continuation) {
        Object objEszJ2B0a = androidx.compose.foundation.gestures.XR9Xco.eszJ2B0a(this.mTWLV, null, new AAnYcst(f10, hicDZW, null), continuation, 1, null);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }

    public final QwG7ExJ oyaOvpOs() {
        return this.ivfTYNl;
    }

    public final Map q1ORKN() {
        return (Map) this.rjljd6i.getValue();
    }

    public final void qLLw0g(Map map) {
        if (q1ORKN().isEmpty()) {
            Float fOsx7Pl0E = FtzTzIH2.osx7Pl0E(map, yxejkub());
            if (fOsx7Pl0E == null) {
                throw new IllegalArgumentException("The initial value must have an associated anchor.");
            }
            this.ivfTYNl.mTWLV(fOsx7Pl0E.floatValue());
            this.dUI84.mTWLV(fOsx7Pl0E.floatValue());
        }
    }

    public final androidx.compose.foundation.gestures.XR9Xco rJCQt16() {
        return this.mTWLV;
    }

    public final Object rjljd6i(Object obj, androidx.compose.animation.core.HicDZW hicDZW, Continuation continuation) {
        Object objCollect = this.zPJpxWz.collect(new RFQ3AA8(obj, this, hicDZW), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final float rtsRj() {
        return this.qLLw0g;
    }

    public final Function2 sMxPLer() {
        return (Function2) this.uTIfLNK0.getValue();
    }

    public final androidx.compose.animation.core.HicDZW uTIfLNK0() {
        return this.eszJ2B0a;
    }

    public final Function1 uYRSwDm() {
        return this.aXYSYCVY;
    }

    public final void wtGiK9b(boolean z10) {
        this.zDWsfFRp.setValue(Boolean.valueOf(z10));
    }

    public final Object yxejkub() {
        return this.eLbhX59K.getValue();
    }

    public final void z3luKc(float f10) {
        this.uYRSwDm.mTWLV(f10);
    }
}
