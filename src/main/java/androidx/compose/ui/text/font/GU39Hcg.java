package androidx.compose.ui.text.font;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.QwG7ExJ;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.PxxW8Q1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg implements QwG7ExJ {
    public final FjjWA4N fdmP9GD;
    public final HicDZW gmzPK;
    public final List njNibPNp;
    public final ZnYtB8l vo5p9AUA;
    public boolean vskcqLTQ = true;
    public final UvR31Td xINpNt2d;
    public final Function1 zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function1 {
        final /* synthetic */ U080F $font;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(U080F u080f, Continuation<? super AAnYcst> continuation) {
            super(1, continuation);
            this.$font = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return GU39Hcg.this.new AAnYcst(this.$font, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            GU39Hcg gU39Hcg = GU39Hcg.this;
            U080F u080f = this.$font;
            this.label = 1;
            Object objJdF33N = gU39Hcg.jdF33N(u080f, this);
            return objJdF33N == coroutine_suspended ? coroutine_suspended : objJdF33N;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<Object> continuation) {
            return ((AAnYcst) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ U080F $this_loadWithTimeoutOrNull;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(U080F u080f, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$this_loadWithTimeoutOrNull = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new LNd998w(this.$this_loadWithTimeoutOrNull, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            UvR31Td uvR31Td = GU39Hcg.this.xINpNt2d;
            U080F u080f = this.$this_loadWithTimeoutOrNull;
            this.label = 1;
            Object objAXYSYCVY = uvR31Td.aXYSYCVY(u080f, this);
            return objAXYSYCVY == coroutine_suspended ? coroutine_suspended : objAXYSYCVY;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GU39Hcg.this.sMxPLer(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GU39Hcg.this.jdF33N(null, this);
        }
    }

    public GU39Hcg(List list, Object obj, ZnYtB8l znYtB8l, HicDZW hicDZW, Function1 function1, UvR31Td uvR31Td) {
        this.njNibPNp = list;
        this.vo5p9AUA = znYtB8l;
        this.gmzPK = hicDZW;
        this.zYD7SXW6 = function1;
        this.xINpNt2d = uvR31Td;
        this.fdmP9GD = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
    }

    private void setValue(Object obj) {
        this.fdmP9GD.setValue(obj);
    }

    @Override // androidx.compose.runtime.QwG7ExJ
    public Object getValue() {
        return this.fdmP9GD.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object jdF33N(U080F u080f, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object obj = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            LNd998w lNd998w = new LNd998w(u080f, null);
            rfq3aa8.L$0 = u080f;
            rfq3aa8.label = 1;
            Object objIvfTYNl = PxxW8Q1.ivfTYNl(15000L, lNd998w, rfq3aa8);
            return objIvfTYNl == coroutine_suspended ? coroutine_suspended : objIvfTYNl;
        } catch (CancellationException e10) {
            if (!FtzTzIH2.jAM6dcNA(rfq3aa8.getContext())) {
                throw e10;
            }
            return null;
        } catch (Exception e11) {
            kotlinx.coroutines.QChIE25g qChIE25g = (kotlinx.coroutines.QChIE25g) rfq3aa8.getContext().get(kotlinx.coroutines.QChIE25g.mK94T);
            if (qChIE25g != null) {
                qChIE25g.handleException(rfq3aa8.getContext(), new IllegalStateException("Unable to load font " + u080f, e11));
            }
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008c A[Catch: all -> 0x00fe, TRY_LEAVE, TryCatch #2 {all -> 0x00fe, blocks: (B:28:0x0075, B:30:0x008c), top: B:56:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1 A[Catch: all -> 0x0063, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0063, blocks: (B:35:0x00b1, B:38:0x00e5, B:20:0x005a), top: B:54:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e5 A[Catch: all -> 0x0063, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0063, blocks: (B:35:0x00b1, B:38:0x00e5, B:20:0x005a), top: B:54:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:56:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x008a -> B:45:0x0102). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00f8 -> B:42:0x00f9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object sMxPLer(kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.GU39Hcg.sMxPLer(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean yxejkub() {
        return this.vskcqLTQ;
    }
}
