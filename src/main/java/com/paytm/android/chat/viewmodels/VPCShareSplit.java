package com.paytm.android.chat.viewmodels;

import com.paytm.android.chat.base.BaseViewModel;
import com.paytm.android.chat.base.VPCBaseViewModelV2;
import com.paytm.android.chat.data.models.messages.SplitDataBean;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 N2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002OPBO\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u001fH\u0002¢\u0006\u0004\b(\u0010#J-\u0010.\u001a\u00020\u001f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020$H\u0002¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010,\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u001c\u0010G\u001a\b\u0012\u0004\u0012\u00020D0C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020D0H8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L¨\u0006Q"}, d2 = {"Lcom/paytm/android/chat/viewmodels/VPCShareSplit;", "Lcom/paytm/android/chat/base/VPCBaseViewModelV2;", "LY2/XR9Xco;", "Lcom/paytm/android/chat/viewmodels/ANdw3bYe;", "splitDetail", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "repository", "Lkotlinx/coroutines/UjGBKKw;", "ioDispatcher", "defaultDispatcher", "Lcom/paytm/android/chat/usecase/splits/RFQ3AA8;", "getSplits", "Le3/LNd998w;", "utilityUseCase", "LR2/N1vNRFSd;", "analyticsManager", "Lcom/paytm/android/chat/AAnYcst;", "chatCommunicator", "<init>", "(Lcom/paytm/android/chat/viewmodels/ANdw3bYe;Lcom/paytm/android/chat/data/repository/RFQ3AA8;Lkotlinx/coroutines/UjGBKKw;Lkotlinx/coroutines/UjGBKKw;Lcom/paytm/android/chat/usecase/splits/RFQ3AA8;Le3/LNd998w;LR2/N1vNRFSd;Lcom/paytm/android/chat/AAnYcst;)V", "", "channelUrl", "Lkotlinx/coroutines/flow/HicDZW;", "Lw2/U080F;", "znIff", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/HicDZW;", "Lcom/paytm/android/chat/data/models/messages/Jg4Z0Io9;", "lLajV96G", "()Lkotlinx/coroutines/flow/HicDZW;", "Lb3/MY3jR$RFQ3AA8;", "result", "", "lAA5v0F", "(Lb3/MY3jR$RFQ3AA8;)V", "mO2eijT", "()V", "", "canClick", "fxjjp3L", "(Z)V", "zY0gbzI", "", "LB2/XbU7b;", "data", "splitData", "shouldLog", "xaBTL6e", "(Ljava/util/List;Lcom/paytm/android/chat/data/models/messages/Jg4Z0Io9;Z)V", "zYD7SXW6", "Lcom/paytm/android/chat/viewmodels/ANdw3bYe;", "xINpNt2d", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "fdmP9GD", "Lkotlinx/coroutines/UjGBKKw;", "vskcqLTQ", "pz7TsV", "Lcom/paytm/android/chat/usecase/splits/RFQ3AA8;", "dNE3s", "Le3/LNd998w;", "i2VlO", "LR2/N1vNRFSd;", "Lkotlinx/coroutines/IDClkQ0;", "zigsCJW", "Lkotlinx/coroutines/IDClkQ0;", "observeSplitJob", "ca3iT", "Lcom/paytm/android/chat/data/models/messages/Jg4Z0Io9;", "Lkotlinx/coroutines/flow/AliKj1I;", "Lcom/paytm/android/chat/viewmodels/VPCShareSplit$AAnYcst;", "bBHqyf", "Lkotlinx/coroutines/flow/AliKj1I;", "_shareSplitEvents", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "xnFvJEz", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "kHUok5hr", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "shareSplitEvents", "cOkM2", "MY3jR", "AAnYcst", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPCShareSplit extends VPCBaseViewModelV2<Y2.XR9Xco> {
    public static final int sRtu3PUY = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public kotlinx.coroutines.flow.AliKj1I _shareSplitEvents;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public com.paytm.android.chat.data.models.messages.Jg4Z0Io9 splitData;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final p126e3.LNd998w utilityUseCase;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final kotlinx.coroutines.UjGBKKw ioDispatcher;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final R2.N1vNRFSd analyticsManager;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.splits.RFQ3AA8 getSplits;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final kotlinx.coroutines.UjGBKKw defaultDispatcher;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.repository.RFQ3AA8 repository;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.Qq2TyU2J shareSplitEvents;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final ANdw3bYe splitDetail;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 observeSplitJob;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {

        /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCShareSplit$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1062AAnYcst extends AAnYcst {
            public final Pair eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1062AAnYcst(Pair data) {
                super(null);
                Intrinsics.checkNotNullParameter(data, "data");
                this.eszJ2B0a = data;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1062AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((C1062AAnYcst) obj).eszJ2B0a);
            }

            public final Pair eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "ShareScreenShot(data=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AAnYcst {
            public static final MY3jR eszJ2B0a = new MY3jR();

            public MY3jR() {
                super(null);
            }
        }

        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ VPCShareSplit this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(VPCShareSplit vPCShareSplit, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = vPCShareSplit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(com.paytm.android.chat.data.models.messages.Jg4Z0Io9 jg4Z0Io9, Continuation<? super kotlinx.coroutines.flow.HicDZW> continuation) {
                return ((AAnYcst) create(jg4Z0Io9, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                VPCShareSplit vPCShareSplit = this.this$0;
                return vPCShareSplit.znIff(vPCShareSplit.splitDetail.eszJ2B0a());
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCShareSplit$LNd998w$LNd998w, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1063LNd998w implements kotlinx.coroutines.flow.JQAVH {
            public int njNibPNp;
            public final /* synthetic */ VPCShareSplit vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCShareSplit$LNd998w$LNd998w$MY3jR */
            public static final class MY3jR extends ContinuationImpl {
                int I$0;
                int label;
                /* synthetic */ Object result;

                public MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C1063LNd998w.this.emit(null, this);
                }
            }

            public C1063LNd998w(VPCShareSplit vPCShareSplit) {
                this.vo5p9AUA = vPCShareSplit;
            }

            /* JADX WARN: Code duplicated, block: B:8:0x0014  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public Object emit(Object obj, Continuation continuation) {
                MY3jR mY3jR;
                com.paytm.android.chat.data.models.messages.Jg4Z0Io9 jg4Z0Io9;
                int i10;
                if (continuation instanceof MY3jR) {
                    mY3jR = (MY3jR) continuation;
                    int i11 = mY3jR.label;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        mY3jR.label = i11 - Integer.MIN_VALUE;
                    } else {
                        mY3jR = new MY3jR(continuation);
                    }
                } else {
                    mY3jR = new MY3jR(continuation);
                }
                MY3jR mY3jR2 = mY3jR;
                Object obj2 = mY3jR2.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i12 = mY3jR2.label;
                com.paytm.android.chat.data.models.messages.Jg4Z0Io9 jg4Z0Io10 = null;
                if (i12 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    int i13 = this.njNibPNp;
                    this.njNibPNp = i13 + 1;
                    if (i13 < 0) {
                        throw new ArithmeticException("Index overflow has happened");
                    }
                    p672w2.U080F u080f = (p672w2.U080F) obj;
                    com.paytm.android.chat.usecase.splits.RFQ3AA8 rfq3aa8 = this.vo5p9AUA.getSplits;
                    com.paytm.android.chat.data.models.messages.Jg4Z0Io9 jg4Z0Io11 = this.vo5p9AUA.splitData;
                    if (jg4Z0Io11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("splitData");
                        jg4Z0Io9 = null;
                    } else {
                        jg4Z0Io9 = jg4Z0Io11;
                    }
                    mY3jR2.I$0 = i13;
                    mY3jR2.label = 1;
                    Object objEszJ2B0a = com.paytm.android.chat.usecase.splits.RFQ3AA8.MY3jR.eszJ2B0a(rfq3aa8, u080f, jg4Z0Io9, false, null, mY3jR2, 12, null);
                    if (objEszJ2B0a == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj2 = objEszJ2B0a;
                    i10 = i13;
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = mY3jR2.I$0;
                    ResultKt.throwOnFailure(obj2);
                }
                List list = (List) obj2;
                VPCShareSplit vPCShareSplit = this.vo5p9AUA;
                com.paytm.android.chat.data.models.messages.Jg4Z0Io9 jg4Z0Io12 = vPCShareSplit.splitData;
                if (jg4Z0Io12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("splitData");
                } else {
                    jg4Z0Io10 = jg4Z0Io12;
                }
                vPCShareSplit.xaBTL6e(list, jg4Z0Io10, i10 == 0);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VPCShareSplit this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCShareSplit vPCShareSplit, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCShareSplit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(com.paytm.android.chat.data.models.messages.Jg4Z0Io9 jg4Z0Io9, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(jg4Z0Io9, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.splitData = (com.paytm.android.chat.data.models.messages.Jg4Z0Io9) this.L$0;
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(continuation);
                rfq3aa8.L$0 = th2;
                return rfq3aa8.invokeSuspend(Unit.INSTANCE);
            }
        }

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCShareSplit.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWDUI84 = kotlinx.coroutines.flow.Lx1jI.dUI84(kotlinx.coroutines.flow.H8UuVVi.aXYSYCVY(kotlinx.coroutines.flow.Lx1jI.rrOpSI(VPCShareSplit.this.lLajV96G(), new MY3jR(VPCShareSplit.this, null)), 0, new AAnYcst(VPCShareSplit.this, null), 1, null), new RFQ3AA8(null));
                C1063LNd998w c1063LNd998w = new C1063LNd998w(VPCShareSplit.this);
                this.label = 1;
                if (hicDZWDUI84.collect(c1063LNd998w, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $canClick;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(boolean z10, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$canClick = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.XR9Xco invokeSuspend$lambda$0(boolean z10, Y2.XR9Xco xR9Xco) {
            return Y2.XR9Xco.aXYSYCVY(xR9Xco, false, null, null, null, 0, 0, null, false, null, false, z10, 1023, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCShareSplit.this.new N1vNRFSd(this.$canClick, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VPCShareSplit vPCShareSplit = VPCShareSplit.this;
            final boolean z10 = this.$canClick;
            vPCShareSplit.pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.S104V
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VPCShareSplit.N1vNRFSd.invokeSuspend$lambda$0(z10, (Y2.XR9Xco) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCShareSplit.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = VPCShareSplit.this._shareSplitEvents;
                AAnYcst.MY3jR mY3jR = AAnYcst.MY3jR.eszJ2B0a;
                this.label = 1;
                if (aliKj1I.emit(mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ b3.MY3jR.RFQ3AA8 $result;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $deeplink;
            final /* synthetic */ b3.MY3jR.RFQ3AA8 $result;
            int label;
            final /* synthetic */ VPCShareSplit this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCShareSplit vPCShareSplit, String str, b3.MY3jR.RFQ3AA8 rfq3aa8, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCShareSplit;
                this.$deeplink = str;
                this.$result = rfq3aa8;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$deeplink, this.$result, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.AliKj1I aliKj1I = this.this$0._shareSplitEvents;
                    AAnYcst.C1062AAnYcst c1062AAnYcst = new AAnYcst.C1062AAnYcst(new Pair(this.$deeplink, this.$result));
                    this.label = 1;
                    if (aliKj1I.emit(c1062AAnYcst, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(b3.MY3jR.RFQ3AA8 rfq3aa8, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$result = rfq3aa8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(VPCShareSplit vPCShareSplit, b3.MY3jR.RFQ3AA8 rfq3aa8, String str, int i10) {
            BaseViewModel.wsnPLH(vPCShareSplit, null, new MY3jR(vPCShareSplit, str, rfq3aa8, null), 1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCShareSplit.this.new W7Cnq5(this.$result, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("featuretype", "split_detail");
                jSONObject.put(p524r4.HicDZW.KEY_CHANNEL_URL, VPCShareSplit.this.splitDetail.eszJ2B0a());
                jSONObject.put("messageID", VPCShareSplit.this.splitDetail.zDWsfFRp());
                jSONObject.put("source", Intrinsics.areEqual(VPCShareSplit.this.splitDetail.osx7Pl0E(), "main-chat-screen") ? "SplitCard" : "SplitDetail");
                HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("af_scheme", "paytmmp://chat"), TuplesKt.to("af_scheme_parameter", jSONObject.toString()));
                p126e3.LNd998w lNd998w = VPCShareSplit.this.utilityUseCase;
                final VPCShareSplit vPCShareSplit = VPCShareSplit.this;
                final b3.MY3jR.RFQ3AA8 rfq3aa8 = this.$result;
                Function2 function2 = new Function2() { // from class: com.paytm.android.chat.viewmodels.MHwrO
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return VPCShareSplit.W7Cnq5.invokeSuspend$lambda$0(vPCShareSplit, rfq3aa8, (String) obj2, ((Integer) obj3).intValue());
                    }
                };
                this.label = 1;
                if (lNd998w.uYRSwDm(null, mapHashMapOf, function2, 0, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ List<B2.XbU7b> $data;
        final /* synthetic */ boolean $shouldLog;
        final /* synthetic */ com.paytm.android.chat.data.models.messages.Jg4Z0Io9 $splitData;
        int label;
        final /* synthetic */ VPCShareSplit this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(List<B2.XbU7b> list, com.paytm.android.chat.data.models.messages.Jg4Z0Io9 jg4Z0Io9, VPCShareSplit vPCShareSplit, boolean z10, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$data = list;
            this.$splitData = jg4Z0Io9;
            this.this$0 = vPCShareSplit;
            this.$shouldLog = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.XR9Xco invokeSuspend$lambda$3(String str, String str2, int i10, int i11, List list, boolean z10, String str3, boolean z11, Y2.XR9Xco xR9Xco) {
            return Y2.XR9Xco.aXYSYCVY(xR9Xco, false, null, str, str2, i10, i11, list, z10, str3, z11, false, p497q7.SFMiYa.REQUEST_CODE_CONVERSATION_SETTING, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$data, this.$splitData, this.this$0, this.$shouldLog, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            final int i10;
            String strOsx7Pl0E;
            String strRJCQt16;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Iterator<T> it2 = this.$data.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((B2.XbU7b) next).oyaOvpOs());
            B2.XbU7b xbU7b = (B2.XbU7b) next;
            final String strRJCQt17 = xbU7b != null ? xbU7b.rJCQt16() : null;
            SplitDataBean splitDataBeanOZ7qYn = this.$splitData.oZ7qYn();
            final String display_amount = splitDataBeanOZ7qYn != null ? splitDataBeanOZ7qYn.getDisplay_amount() : null;
            SplitDataBean splitDataBeanOZ7qYn2 = this.$splitData.oZ7qYn();
            final String s_n = splitDataBeanOZ7qYn2 != null ? splitDataBeanOZ7qYn2.getS_n() : null;
            List<B2.XbU7b> list = this.$data;
            final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (B2.XbU7b xbU7b2 : list) {
                arrayList.add(new Pair(xbU7b2.rJCQt16(), xbU7b2.yxejkub()));
            }
            final int size = this.$data.size();
            List<B2.XbU7b> list2 = this.$data;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i10 = 0;
            } else {
                Iterator<T> it3 = list2.iterator();
                int i11 = 0;
                while (it3.hasNext()) {
                    if (((B2.XbU7b) it3.next()).nyeBEo() && (i11 = i11 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                i10 = i11;
            }
            final boolean z10 = xbU7b != null && xbU7b.eTQUrp();
            final boolean z11 = (xbU7b == null || (strRJCQt16 = xbU7b.rJCQt16()) == null || !com.paytm.android.chat.Bv3FS.mTWLV(strRJCQt16)) ? false : true;
            this.this$0.pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.Xad7syi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VPCShareSplit.XbU7b.invokeSuspend$lambda$3(display_amount, s_n, size, i10, arrayList, z10, strRJCQt17, z11, (Y2.XR9Xco) obj2);
                }
            });
            if (this.$shouldLog && (strOsx7Pl0E = this.this$0.splitDetail.osx7Pl0E()) != null) {
                this.this$0.analyticsManager.rjljd6i(strOsx7Pl0E, R2.W7Cnq5.SHARE_SPLIT_BILL_CLICK, String.valueOf(z10), String.valueOf(size), String.valueOf(i10));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPCShareSplit(ANdw3bYe splitDetail, com.paytm.android.chat.data.repository.RFQ3AA8 repository, kotlinx.coroutines.UjGBKKw ioDispatcher, kotlinx.coroutines.UjGBKKw defaultDispatcher, com.paytm.android.chat.usecase.splits.RFQ3AA8 getSplits, p126e3.LNd998w utilityUseCase, R2.N1vNRFSd analyticsManager, com.paytm.android.chat.AAnYcst chatCommunicator) {
        super(Y2.XR9Xco.q1ORKN.eszJ2B0a(), chatCommunicator);
        Intrinsics.checkNotNullParameter(splitDetail, "splitDetail");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(getSplits, "getSplits");
        Intrinsics.checkNotNullParameter(utilityUseCase, "utilityUseCase");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        this.splitDetail = splitDetail;
        this.repository = repository;
        this.ioDispatcher = ioDispatcher;
        this.defaultDispatcher = defaultDispatcher;
        this.getSplits = getSplits;
        this.utilityUseCase = utilityUseCase;
        this.analyticsManager = analyticsManager;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._shareSplitEvents = aliKj1IAXYSYCVY;
        this.shareSplitEvents = kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
        zY0gbzI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kotlinx.coroutines.flow.HicDZW lLajV96G() {
        return kotlinx.coroutines.flow.Lx1jI.eImdmIyv(kotlinx.coroutines.flow.Lx1jI.sVizei(kotlinx.coroutines.flow.Lx1jI.f4bPf(this.splitDetail.eLbhX59K()), this.repository.gGesuy64(this.splitDetail.zDWsfFRp())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kotlinx.coroutines.flow.HicDZW znIff(String channelUrl) {
        kotlinx.coroutines.flow.HicDZW hicDZWSVizei;
        kotlinx.coroutines.flow.HicDZW hicDZWF4bPf = kotlinx.coroutines.flow.Lx1jI.f4bPf(this.splitDetail.aXYSYCVY());
        if (channelUrl != null && (hicDZWSVizei = kotlinx.coroutines.flow.Lx1jI.sVizei(hicDZWF4bPf, this.repository.oFBLnx7(channelUrl))) != null) {
            hicDZWF4bPf = hicDZWSVizei;
        }
        return kotlinx.coroutines.flow.Lx1jI.eImdmIyv(hicDZWF4bPf);
    }

    public final void fxjjp3L(boolean canClick) {
        BaseViewModel.wsnPLH(this, null, new N1vNRFSd(canClick, null), 1, null);
    }

    /* JADX INFO: renamed from: kHUok5hr, reason: from getter */
    public final kotlinx.coroutines.flow.Qq2TyU2J getShareSplitEvents() {
        return this.shareSplitEvents;
    }

    public final void lAA5v0F(b3.MY3jR.RFQ3AA8 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        q621agW(this.defaultDispatcher, new W7Cnq5(result, null));
    }

    public final void mO2eijT() {
        BaseViewModel.wsnPLH(this, null, new RFQ3AA8(null), 1, null);
    }

    public final void xaBTL6e(List data, com.paytm.android.chat.data.models.messages.Jg4Z0Io9 splitData, boolean shouldLog) {
        q621agW(this.defaultDispatcher, new XbU7b(data, splitData, this, shouldLog, null));
    }

    public final void zY0gbzI() {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.observeSplitJob;
        if (iDClkQ0 == null || (iDClkQ0 != null && iDClkQ0.yxejkub())) {
            this.observeSplitJob = q621agW(this.ioDispatcher, new LNd998w(null));
        }
    }
}
