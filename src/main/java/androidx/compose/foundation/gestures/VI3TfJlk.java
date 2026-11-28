package androidx.compose.foundation.gestures;

import androidx.compose.ui.platform.TEyEX;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VI3TfJlk {
    public static final float aXYSYCVY;
    public static final float eLbhX59K;
    public static final float eszJ2B0a;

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
            return VI3TfJlk.eLbhX59K(null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function1 {
        final /* synthetic */ Function0<Unit> $onDragEnd;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(Function0<Unit> function0) {
            super(1);
            this.$onDragEnd = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.input.pointer.IMpOqqn) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn) {
            this.$onDragEnd.invoke();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function0 {
        public static final HicDZW INSTANCE = new HicDZW();

        public HicDZW() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Function2<androidx.compose.ui.input.pointer.IMpOqqn, fu36n3.W7Cnq5, Unit> $onDrag;
        final /* synthetic */ Function0<Unit> $onDragCancel;
        final /* synthetic */ Function1<androidx.compose.ui.input.pointer.IMpOqqn, Unit> $onDragEnd;
        final /* synthetic */ Function3<androidx.compose.ui.input.pointer.IMpOqqn, androidx.compose.ui.input.pointer.IMpOqqn, fu36n3.W7Cnq5, Unit> $onDragStart;
        final /* synthetic */ AliKj1I $orientationLock;
        final /* synthetic */ Ref.LongRef $overSlop;
        final /* synthetic */ Function0<Boolean> $shouldAwaitTouchSlop;
        float F$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public JQAVH(Function0<Boolean> function0, Ref.LongRef longRef, AliKj1I aliKj1I, Function3<? super androidx.compose.ui.input.pointer.IMpOqqn, ? super androidx.compose.ui.input.pointer.IMpOqqn, ? super fu36n3.W7Cnq5, Unit> function3, Function2<? super androidx.compose.ui.input.pointer.IMpOqqn, ? super fu36n3.W7Cnq5, Unit> function2, Function0<Unit> function1, Function1<? super androidx.compose.ui.input.pointer.IMpOqqn, Unit> function4, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$shouldAwaitTouchSlop = function0;
            this.$overSlop = longRef;
            this.$orientationLock = aliKj1I;
            this.$onDragStart = function3;
            this.$onDrag = function2;
            this.$onDragCancel = function1;
            this.$onDragEnd = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            JQAVH jqavh = new JQAVH(this.$shouldAwaitTouchSlop, this.$overSlop, this.$orientationLock, this.$onDragStart, this.$onDrag, this.$onDragCancel, this.$onDragEnd, continuation);
            jqavh.L$0 = obj;
            return jqavh;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:145:0x0175 A[EDGE_INSN: B:145:0x0175->B:42:0x0175 BREAK  A[LOOP:2: B:36:0x0150->B:40:0x0169], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:37:0x0152  */
        /* JADX WARN: Code duplicated, block: B:40:0x0169 A[LOOP:2: B:36:0x0150->B:40:0x0169, LOOP_END] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0111 -> B:76:0x0207). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x017b -> B:45:0x017d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01cb -> B:76:0x0207). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x01f7 -> B:73:0x01fd). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0275 -> B:90:0x0278). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 826
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.VI3TfJlk.JQAVH.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VI3TfJlk.dUI84(null, 0L, null, this);
        }
    }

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
            return VI3TfJlk.aXYSYCVY(null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m79invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m79invoke() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Ref.ObjectRef<androidx.compose.ui.input.pointer.IMpOqqn> $currentDown;
        final /* synthetic */ Ref.ObjectRef<androidx.compose.ui.input.pointer.IMpOqqn> $longPress;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Ref.ObjectRef<androidx.compose.ui.input.pointer.IMpOqqn> objectRef, Ref.ObjectRef<androidx.compose.ui.input.pointer.IMpOqqn> objectRef2, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$currentDown = objectRef;
            this.$longPress = objectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$currentDown, this.$longPress, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x005f  */
        /* JADX WARN: Code duplicated, block: B:20:0x006c A[LOOP:2: B:16:0x005d->B:20:0x006c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:69:0x006f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:70:0x0070 A[EDGE_INSN: B:70:0x0070->B:22:0x0070 BREAK  A[LOOP:2: B:16:0x005d->B:20:0x006c], SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v6 */
        /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v7, types: [T, androidx.compose.ui.input.pointer.IMpOqqn] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ac -> B:35:0x00af). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 328
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.VI3TfJlk.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function3 {
        final /* synthetic */ Function1<fu36n3.W7Cnq5, Unit> $onDragStart;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public W7Cnq5(Function1<? super fu36n3.W7Cnq5, Unit> function1) {
            super(3);
            this.$onDragStart = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m80invoke0AR0LA0((androidx.compose.ui.input.pointer.IMpOqqn) obj, (androidx.compose.ui.input.pointer.IMpOqqn) obj2, ((fu36n3.W7Cnq5) obj3).bsO5Vo());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-0AR0LA0, reason: not valid java name */
        public final void m80invoke0AR0LA0(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn, androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn2, long j10) {
            this.$onDragStart.invoke(fu36n3.W7Cnq5.zDWsfFRp(iMpOqqn2.oZ7qYn()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        public static final XbU7b INSTANCE = new XbU7b();

        public XbU7b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m81invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m81invoke() {
        }
    }

    static {
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g((float) 0.125d);
        eszJ2B0a = fQLLw0g;
        float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(18);
        aXYSYCVY = fQLLw0g2;
        eLbhX59K = fQLLw0g / fQLLw0g2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x008e A[LOOP:0: B:23:0x0078->B:27:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0092 A[EDGE_INSN: B:54:0x0092->B:29:0x0092 BREAK  A[LOOP:0: B:23:0x0078->B:27:0x008e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0067 -> B:22:0x006c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object aXYSYCVY(androidx.compose.ui.input.pointer.AAnYcst r17, long r18, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.VI3TfJlk.aXYSYCVY(androidx.compose.ui.input.pointer.AAnYcst, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0048 -> B:18:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object dUI84(androidx.compose.ui.input.pointer.AAnYcst r4, long r5, kotlin.jvm.functions.Function1 r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.VI3TfJlk.Lx1jI
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.gestures.VI3TfJlk$Lx1jI r0 = (androidx.compose.foundation.gestures.VI3TfJlk.Lx1jI) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.VI3TfJlk$Lx1jI r0 = new androidx.compose.foundation.gestures.VI3TfJlk$Lx1jI
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.L$1
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            java.lang.Object r5 = r0.L$0
            androidx.compose.ui.input.pointer.AAnYcst r5 = (androidx.compose.ui.input.pointer.AAnYcst) r5
            kotlin.ResultKt.throwOnFailure(r8)
            r7 = r4
            r4 = r5
            goto L4b
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            kotlin.ResultKt.throwOnFailure(r8)
        L3e:
            r0.L$0 = r4
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r8 = aXYSYCVY(r4, r5, r0)
            if (r8 != r1) goto L4b
            return r1
        L4b:
            androidx.compose.ui.input.pointer.IMpOqqn r8 = (androidx.compose.ui.input.pointer.IMpOqqn) r8
            if (r8 != 0) goto L55
            r4 = 0
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r4
        L55:
            boolean r5 = androidx.compose.ui.input.pointer.VI3TfJlk.zDWsfFRp(r8)
            if (r5 == 0) goto L60
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r4
        L60:
            r7.invoke(r8)
            long r5 = r8.osx7Pl0E()
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.VI3TfJlk.dUI84(androidx.compose.ui.input.pointer.AAnYcst, long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [T, androidx.compose.ui.input.pointer.IMpOqqn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7, types: [androidx.compose.ui.input.pointer.IMpOqqn] */
    public static final Object eLbhX59K(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, long j10, Continuation continuation) {
        AAnYcst aAnYcst2;
        Object obj;
        Object obj2;
        Ref.ObjectRef objectRef;
        androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn;
        if (continuation instanceof AAnYcst) {
            aAnYcst2 = (AAnYcst) continuation;
            int i10 = aAnYcst2.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst2.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst2 = new AAnYcst(continuation);
            }
        } else {
            aAnYcst2 = new AAnYcst(continuation);
        }
        Object obj3 = aAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst2.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) aAnYcst2.L$1;
            obj2 = (androidx.compose.ui.input.pointer.IMpOqqn) aAnYcst2.L$0;
            try {
                ResultKt.throwOnFailure(obj3);
                return null;
            } catch (androidx.compose.ui.input.pointer.NUIvmoc unused) {
                iMpOqqn = (androidx.compose.ui.input.pointer.IMpOqqn) objectRef.element;
                if (iMpOqqn == null) {
                    return obj2;
                }
                return iMpOqqn;
            }
        }
        ResultKt.throwOnFailure(obj3);
        if (oZ7qYn(aAnYcst.yRR2N(), j10)) {
            return null;
        }
        List listELbhX59K = aAnYcst.yRR2N().eLbhX59K();
        int size = listELbhX59K.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                obj = null;
                break;
            }
            obj = listELbhX59K.get(i12);
            if (androidx.compose.ui.input.pointer.RkdvoZ.zDWsfFRp(((androidx.compose.ui.input.pointer.IMpOqqn) obj).osx7Pl0E(), j10)) {
                break;
            }
            i12++;
        }
        obj2 = (androidx.compose.ui.input.pointer.IMpOqqn) obj;
        if (obj2 == 0) {
            return null;
        }
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = obj2;
        long jOsx7Pl0E = aAnYcst.getViewConfiguration().osx7Pl0E();
        try {
            Function2 rfq3aa8 = new RFQ3AA8(objectRef3, objectRef2, null);
            aAnYcst2.L$0 = obj2;
            aAnYcst2.L$1 = objectRef2;
            aAnYcst2.label = 1;
            if (aAnYcst.htsFy(jOsx7Pl0E, rfq3aa8, aAnYcst2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return null;
        } catch (androidx.compose.ui.input.pointer.NUIvmoc unused2) {
            objectRef = objectRef2;
            iMpOqqn = (androidx.compose.ui.input.pointer.IMpOqqn) objectRef.element;
            if (iMpOqqn == null) {
                return obj2;
            }
            return iMpOqqn;
        }
    }

    public static final Object ivfTYNl(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Function3 function3, Function1 function1, Function0 function0, Function0 function2, AliKj1I aliKj1I, Function2 function4, Continuation continuation) {
        Object objZDWsfFRp = LksRT6.zDWsfFRp(rNKsLmd, new JQAVH(function2, new Ref.LongRef(), aliKj1I, function3, function4, function0, function1, null), continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    public static final boolean oZ7qYn(androidx.compose.ui.input.pointer.U080F u080f, long j10) {
        Object obj;
        List listELbhX59K = u080f.eLbhX59K();
        int size = listELbhX59K.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = listELbhX59K.get(i10);
            if (androidx.compose.ui.input.pointer.RkdvoZ.zDWsfFRp(((androidx.compose.ui.input.pointer.IMpOqqn) obj).osx7Pl0E(), j10)) {
                break;
            }
            i10++;
        }
        androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn = (androidx.compose.ui.input.pointer.IMpOqqn) obj;
        if (iMpOqqn != null && iMpOqqn.rjljd6i()) {
            z10 = true;
        }
        return true ^ z10;
    }

    public static /* synthetic */ Object osx7Pl0E(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Function1 function1, Function0 function0, Function0 function2, Function2 function3, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = LNd998w.INSTANCE;
        }
        if ((i10 & 2) != 0) {
            function0 = N1vNRFSd.INSTANCE;
        }
        if ((i10 & 4) != 0) {
            function2 = XbU7b.INSTANCE;
        }
        Function0 function4 = function2;
        return zDWsfFRp(rNKsLmd, function1, function0, function4, function3, continuation);
    }

    public static final float rjljd6i(TEyEX tEyEX, int i10) {
        return androidx.compose.ui.input.pointer.O0DWnU.dUI84(i10, androidx.compose.ui.input.pointer.O0DWnU.eszJ2B0a.aXYSYCVY()) ? tEyEX.eLbhX59K() * eLbhX59K : tEyEX.eLbhX59K();
    }

    public static final Object zDWsfFRp(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Function1 function1, Function0 function0, Function0 function2, Function2 function3, Continuation continuation) {
        Object objIvfTYNl = ivfTYNl(rNKsLmd, new W7Cnq5(function1), new GU39Hcg(function0), function2, HicDZW.INSTANCE, null, function3, continuation);
        return objIvfTYNl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIvfTYNl : Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        public static final LNd998w INSTANCE = new LNd998w();

        public LNd998w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m78invokek4lQ0M(((fu36n3.W7Cnq5) obj).bsO5Vo());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m78invokek4lQ0M(long j10) {
        }
    }
}
