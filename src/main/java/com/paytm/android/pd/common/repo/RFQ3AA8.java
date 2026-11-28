package com.paytm.android.pd.common.repo;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import org.json.JSONArray;
import p554s4.ReminderPaginationData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements com.paytm.android.pd.common.repo.MY3jR {
    public final com.paytm.android.pd.common.network.MY3jR aXYSYCVY;
    public final P3.MY3jR eLbhX59K;
    public final Context eszJ2B0a;
    public final O3.RFQ3AA8 ivfTYNl;
    public final Lazy osx7Pl0E;
    public final UjGBKKw zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objZPJpxWz = RFQ3AA8.this.zPJpxWz(null, this);
            return objZPJpxWz == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZPJpxWz : Result.m428boximpl(objZPJpxWz);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class GU39Hcg extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objBsO5Vo = RFQ3AA8.this.bsO5Vo(null, null, this);
            return objBsO5Vo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBsO5Vo : Result.m428boximpl(objBsO5Vo);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ byte[] $byteArray;
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(String str, byte[] bArr, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$name = str;
            this.$byteArray = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new HicDZW(this.$name, this.$byteArray, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                File file = new File(RFQ3AA8.this.eTQUrp());
                if (!file.exists()) {
                    file.mkdirs();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(new File(RFQ3AA8.this.eTQUrp(), this.$name));
                fileOutputStream.write(this.$byteArray);
                fileOutputStream.close();
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(this.$byteArray);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return Result.m428boximpl(objM429constructorimpl);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Result<byte[]>> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ List<String> $phoneNumbers;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(List<String> list, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$phoneNumbers = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new LNd998w(this.$phoneNumbers, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    O3.RFQ3AA8 rfq3aa8 = RFQ3AA8.this.ivfTYNl;
                    List<String> list = this.$phoneNumbers;
                    this.label = 1;
                    obj = rfq3aa8.qLLw0g(list, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (List) obj;
            } catch (Exception unused) {
                return CollectionsKt.emptyList();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<p554s4.LNd998w>> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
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
            return RFQ3AA8.this.uYRSwDm(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class N1vNRFSd extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.rjljd6i(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.common.repo.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1086RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1086RFQ3AA8(String str, Continuation<? super C1086RFQ3AA8> continuation) {
            super(2, continuation);
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new C1086RFQ3AA8(this.$name, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(new File(RFQ3AA8.this.eTQUrp(), this.$name)));
                Object object = objectInputStream.readObject();
                objectInputStream.close();
                objM429constructorimpl = Result.m429constructorimpl(object);
            } catch (Throwable th2) {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return Result.m428boximpl(objM429constructorimpl);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Result<Object>> continuation) {
            return ((C1086RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ Object $obj;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, Object obj, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$name = str;
            this.$obj = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new W7Cnq5(this.$name, this.$obj, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                new File(RFQ3AA8.this.eTQUrp()).mkdirs();
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(new File(RFQ3AA8.this.eTQUrp(), this.$name)));
                objectOutputStream.writeObject(this.$obj);
                objectOutputStream.close();
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(this.$obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return Result.m428boximpl(objM429constructorimpl);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Result<Object>> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objUTIfLNK0 = RFQ3AA8.this.uTIfLNK0(null, null, this);
            return objUTIfLNK0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUTIfLNK0 : Result.m428boximpl(objUTIfLNK0);
        }
    }

    public RFQ3AA8(Context context, com.paytm.android.pd.common.network.MY3jR api, P3.MY3jR localDS, UjGBKKw ioDispatcher, O3.RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(localDS, "localDS");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = context;
        this.aXYSYCVY = api;
        this.eLbhX59K = localDS;
        this.zDWsfFRp = ioDispatcher;
        this.ivfTYNl = communicator;
        this.osx7Pl0E = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.common.repo.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RFQ3AA8.mK94T(this.njNibPNp);
            }
        });
    }

    public static final String mK94T(RFQ3AA8 rfq3aa8) {
        return rfq3aa8.eszJ2B0a.getCacheDir().getAbsolutePath() + "/chat_cache";
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object aXYSYCVY(String str, String str2, Continuation continuation) {
        return this.aXYSYCVY.aXYSYCVY(str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object bsO5Vo(String str, byte[] bArr, Continuation continuation) {
        GU39Hcg gU39Hcg;
        if (continuation instanceof GU39Hcg) {
            gU39Hcg = (GU39Hcg) continuation;
            int i10 = gU39Hcg.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gU39Hcg.label = i10 - Integer.MIN_VALUE;
            } else {
                gU39Hcg = new GU39Hcg(continuation);
            }
        } else {
            gU39Hcg = new GU39Hcg(continuation);
        }
        Object objDUI84 = gU39Hcg.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gU39Hcg.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKw = this.zDWsfFRp;
            HicDZW hicDZW = new HicDZW(str, bArr, null);
            gU39Hcg.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, hicDZW, gU39Hcg);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return ((Result) objDUI84).getValue();
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object dUI84(String str, Continuation continuation) {
        return this.aXYSYCVY.dUI84(str, continuation);
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public kotlinx.coroutines.flow.HicDZW eLbhX59K() {
        return this.eLbhX59K.eLbhX59K();
    }

    public final String eTQUrp() {
        return (String) this.osx7Pl0E.getValue();
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object eszJ2B0a(String str, String str2, Continuation continuation) {
        return this.eLbhX59K.eszJ2B0a(str, str2, continuation);
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object ivfTYNl(String str, String str2, Continuation continuation) {
        return this.aXYSYCVY.ivfTYNl(str, str2, continuation);
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object jAM6dcNA(ReminderPaginationData reminderPaginationData, String str, JSONArray jSONArray, Continuation continuation) {
        return this.aXYSYCVY.rJCQt16(reminderPaginationData, jSONArray, str, continuation);
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public kotlinx.coroutines.flow.HicDZW mTWLV() {
        return this.eLbhX59K.mTWLV();
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object n84TFkA9(ReminderPaginationData reminderPaginationData, String str, JSONArray jSONArray, Continuation continuation) {
        return this.aXYSYCVY.yxejkub(reminderPaginationData, jSONArray, str, continuation);
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object oZ7qYn(Continuation continuation) {
        Object objOZ7qYn = this.eLbhX59K.oZ7qYn(continuation);
        return objOZ7qYn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOZ7qYn : Unit.INSTANCE;
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object osx7Pl0E(String str, String str2, Continuation continuation) {
        return this.aXYSYCVY.osx7Pl0E(str, str2, continuation);
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object oyaOvpOs(Continuation continuation) {
        return this.eLbhX59K.jAM6dcNA(continuation);
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object q1ORKN(Continuation continuation) {
        Object objQ1ORKN = this.eLbhX59K.q1ORKN(continuation);
        return objQ1ORKN == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQ1ORKN : Unit.INSTANCE;
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object qLLw0g(List list, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.zDWsfFRp, new LNd998w(list, null), continuation);
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object rJCQt16(Continuation continuation) {
        return this.eLbhX59K.rJCQt16(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object rjljd6i(String str, String str2, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object objRjljd6i = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objRjljd6i);
            com.paytm.android.pd.common.network.MY3jR mY3jR = this.aXYSYCVY;
            n1vNRFSd.label = 1;
            objRjljd6i = mY3jR.rjljd6i(str, str2, n1vNRFSd);
            if (objRjljd6i == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRjljd6i);
        }
        com.paytm.android.pd.common.network.N1vNRFSd n1vNRFSd2 = (com.paytm.android.pd.common.network.N1vNRFSd) objRjljd6i;
        if ((n1vNRFSd2 instanceof com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) || (n1vNRFSd2 instanceof com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst)) {
            return n1vNRFSd2;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object rtsRj(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation) {
        return this.aXYSYCVY.jAM6dcNA(str, userFacing, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object uTIfLNK0(String str, Object obj, Continuation continuation) {
        XbU7b xbU7b;
        if (continuation instanceof XbU7b) {
            xbU7b = (XbU7b) continuation;
            int i10 = xbU7b.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xbU7b.label = i10 - Integer.MIN_VALUE;
            } else {
                xbU7b = new XbU7b(continuation);
            }
        } else {
            xbU7b = new XbU7b(continuation);
        }
        Object objDUI84 = xbU7b.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKw = this.zDWsfFRp;
            W7Cnq5 w7Cnq5 = new W7Cnq5(str, obj, null);
            xbU7b.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, w7Cnq5, xbU7b);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return ((Result) objDUI84).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object uYRSwDm(String str, String str2, Continuation continuation) {
        MY3jR mY3jR;
        RFQ3AA8 rfq3aa8;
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
        Object objUYRSwDm = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objUYRSwDm);
            com.paytm.android.pd.common.network.MY3jR mY3jR2 = this.aXYSYCVY;
            mY3jR.L$0 = this;
            mY3jR.L$1 = str;
            mY3jR.label = 1;
            objUYRSwDm = mY3jR2.uYRSwDm(str, str2, mY3jR);
            if (objUYRSwDm != coroutine_suspended) {
                rfq3aa8 = this;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.paytm.android.pd.common.network.N1vNRFSd n1vNRFSd = (com.paytm.android.pd.common.network.N1vNRFSd) mY3jR.L$0;
            ResultKt.throwOnFailure(objUYRSwDm);
            return n1vNRFSd;
        }
        str = (String) mY3jR.L$1;
        rfq3aa8 = (RFQ3AA8) mY3jR.L$0;
        ResultKt.throwOnFailure(objUYRSwDm);
        com.paytm.android.pd.common.network.N1vNRFSd n1vNRFSd2 = (com.paytm.android.pd.common.network.N1vNRFSd) objUYRSwDm;
        if (n1vNRFSd2 instanceof com.paytm.android.pd.common.network.N1vNRFSd.MY3jR) {
            return n1vNRFSd2;
        }
        if (!(n1vNRFSd2 instanceof com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst)) {
            throw new NoWhenBranchMatchedException();
        }
        P3.MY3jR mY3jR3 = rfq3aa8.eLbhX59K;
        mY3jR.L$0 = n1vNRFSd2;
        mY3jR.L$1 = null;
        mY3jR.label = 2;
        return mY3jR3.rtsRj(str, mY3jR) == coroutine_suspended ? coroutine_suspended : n1vNRFSd2;
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object yxejkub(List list, Continuation continuation) {
        Object objYxejkub = this.eLbhX59K.yxejkub(list, continuation);
        return objYxejkub == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objYxejkub : Unit.INSTANCE;
    }

    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object zDWsfFRp(Continuation continuation) {
        return this.aXYSYCVY.zDWsfFRp(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.pd.common.repo.MY3jR
    public Object zPJpxWz(String str, Continuation continuation) {
        AAnYcst aAnYcst;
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
        Object objDUI84 = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKw = this.zDWsfFRp;
            C1086RFQ3AA8 c1086rfq3aa8 = new C1086RFQ3AA8(str, null);
            aAnYcst.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, c1086rfq3aa8, aAnYcst);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return ((Result) objDUI84).getValue();
    }
}
