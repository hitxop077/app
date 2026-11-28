package net.one97.paytm.passbook.tags.v3.domain;

import Mh.TransactionSaveTagRequest;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0015\u001a\u00020\u00122\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000e¢\u0006\u0004\b \u0010\u001cJ\u0015\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J5\u0010*\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0012008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u0012048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001c\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001f\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010M\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010P\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0013\u0010S\u001a\u0004\u0018\u0001098F¢\u0006\u0006\u001a\u0004\bQ\u0010R¨\u0006T"}, d2 = {"Lnet/one97/paytm/passbook/tags/v3/domain/AddOrEditTagViewModel;", "Landroidx/lifecycle/Q5YIo;", "LOh/AAnYcst;", "transactionTagRepository", "LQh/MY3jR;", "tagSaveConfirmationProcessSession", "<init>", "(LOh/AAnYcst;LQh/MY3jR;)V", "", "action", "label4", "label5", "", "labelsNeeded", "", "vtWRdB6", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Lkotlin/Function1;", "Lnet/one97/paytm/passbook/tags/v3/N1vNRFSd;", "Lkotlin/ExtensionFunctionType;", p497q7.SFMiYa.PARAM_TYPE_UPDATE, "j7Fl83", "(Lkotlin/jvm/functions/Function1;)Lnet/one97/paytm/passbook/tags/v3/N1vNRFSd;", "Lnet/one97/paytm/passbook/tags/v3/domain/IMpOqqn;", "uiEvent", "hOufK", "(Lnet/one97/paytm/passbook/tags/v3/domain/IMpOqqn;)V", "aJzbOa5L", "()V", "state", "mtvoSHYx", "(Lnet/one97/paytm/passbook/tags/v3/N1vNRFSd;)V", "mpAwBV", "LMh/W7Cnq5;", "data", "ywA25jds", "(LMh/W7Cnq5;)V", "userToken", "categoryId", TxnTagBottomSheetV3.STREAM_SOURCE, "txnDate", "transactionId", "dQccS3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "njNibPNp", "LOh/AAnYcst;", "vo5p9AUA", "LQh/MY3jR;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "gmzPK", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_state", "Lkotlinx/coroutines/flow/CWlPQz9u;", "zYD7SXW6", "Lkotlinx/coroutines/flow/CWlPQz9u;", "aaT6EaG", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "Lnet/one97/paytm/passbook/tags/v3/AAnYcst;", "xINpNt2d", "Lnet/one97/paytm/passbook/tags/v3/AAnYcst;", "_selectedTag", "Lkotlinx/coroutines/flow/AliKj1I;", "Lnet/one97/paytm/passbook/tags/v3/domain/RkdvoZ;", "fdmP9GD", "Lkotlinx/coroutines/flow/AliKj1I;", "_tagUiEvent", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "vskcqLTQ", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "cS1hSU", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "tagUiEvent", "pz7TsV", "LMh/W7Cnq5;", "transactionSaveTagRequest", "dNE3s", "Ljava/lang/String;", "previousSearchQueryForPulse", "i2VlO", "Z", "hasSentEditTagSearchInitiatedPulse", "rGuJugJ", "()Lnet/one97/paytm/passbook/tags/v3/AAnYcst;", "selectedTag", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddOrEditTagViewModel extends Q5YIo {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String previousSearchQueryForPulse;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final AliKj1I _tagUiEvent;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final ItX6BnZf _state;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean hasSentEditTagSearchInitiatedPulse;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Oh.AAnYcst transactionTagRepository;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TransactionSaveTagRequest transactionSaveTagRequest;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Qh.MY3jR tagSaveConfirmationProcessSession;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Qq2TyU2J tagUiEvent;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public net.one97.paytm.passbook.tags.v3.AAnYcst _selectedTag;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final CWlPQz9u state;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $categoryId;
        final /* synthetic */ String $streamSource;
        final /* synthetic */ String $transactionId;
        final /* synthetic */ String $txnDate;
        final /* synthetic */ String $userToken;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[p597th.XbU7b.values().length];
                try {
                    iArr[p597th.XbU7b.ERROR.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p597th.XbU7b.SUCCESS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, String str2, String str3, String str4, String str5, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$userToken = str;
            this.$categoryId = str2;
            this.$streamSource = str3;
            this.$txnDate = str4;
            this.$transactionId = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddOrEditTagViewModel.this.new AAnYcst(this.$userToken, this.$categoryId, this.$streamSource, this.$txnDate, this.$transactionId, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0078 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:24:0x007a  */
        /* JADX WARN: Code duplicated, block: B:26:0x0083  */
        /* JADX WARN: Code duplicated, block: B:27:0x0088  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:49:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:61:0x0103  */
        /* JADX WARN: Code duplicated, block: B:65:0x011a  */
        /* JADX WARN: Code duplicated, block: B:67:0x0120  */
        /* JADX WARN: Code duplicated, block: B:75:0x013f  */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00cb, code lost:
        
            if (r4.isEmpty() == false) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00e4, code lost:
        
            if (r15.emit(r2, r14) == r0) goto L78;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x0117, code lost:
        
            if (r1.emit(r3, r14) == r0) goto L78;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x0150, code lost:
        
            if (r1.emit(r2, r14) == r0) goto L78;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 342
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddOrEditTagViewModel.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = AddOrEditTagViewModel.this._tagUiEvent;
                RkdvoZ.RFQ3AA8 rfq3aa8 = RkdvoZ.RFQ3AA8.eszJ2B0a;
                this.label = 1;
                if (aliKj1I.emit(rfq3aa8, this) == coroutine_suspended) {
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
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $action;
        final /* synthetic */ String $label4;
        final /* synthetic */ String $label5;
        final /* synthetic */ boolean $labelsNeeded;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, String str2, String str3, boolean z10, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$action = str;
            this.$label4 = str2;
            this.$label5 = str3;
            this.$labelsNeeded = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddOrEditTagViewModel.this.new MY3jR(this.$action, this.$label4, this.$label5, this.$labelsNeeded, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = AddOrEditTagViewModel.this._tagUiEvent;
                RkdvoZ.LNd998w lNd998w = new RkdvoZ.LNd998w(this.$action, this.$label4, this.$label5, this.$labelsNeeded);
                this.label = 1;
                if (aliKj1I.emit(lNd998w, this) == coroutine_suspended) {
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
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ TransactionSaveTagRequest $request;
        final /* synthetic */ net.one97.paytm.passbook.tags.v3.AAnYcst $selected;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(TransactionSaveTagRequest transactionSaveTagRequest, net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$request = transactionSaveTagRequest;
            this.$selected = aAnYcst;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd invokeSuspend$lambda$0(net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd) {
            return net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(n1vNRFSd, null, null, false, null, null, null, false, null, null, false, false, null, false, false, false, null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -4097, 63, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd invokeSuspend$lambda$1(boolean z10, net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst, net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd) {
            return net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(n1vNRFSd, null, null, false, null, null, null, false, null, null, false, false, null, false, false, z10, z10 ? aAnYcst : null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -49153, 63, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddOrEditTagViewModel.this.new N1vNRFSd(this.$request, this.$selected, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0099  */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00a7, code lost:
        
            if (r8.emit(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00bb, code lost:
        
            if (r1.emit(r3, r7) == r0) goto L28;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2c
                if (r1 == r5) goto L28
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                goto L1d
            L15:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1d:
                kotlin.ResultKt.throwOnFailure(r8)
                goto Lbe
            L22:
                boolean r1 = r7.Z$0
                kotlin.ResultKt.throwOnFailure(r8)
                goto L97
            L28:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L41
            L2c:
                kotlin.ResultKt.throwOnFailure(r8)
                net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel r8 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.this
                Oh.AAnYcst r8 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.xaBTL6e(r8)
                Mh.W7Cnq5 r1 = r7.$request
                r7.label = r5
                java.lang.Object r8 = r8.eszJ2B0a(r1, r7)
                if (r8 != r0) goto L41
                goto Lbd
            L41:
                th.AAnYcst r8 = (p597th.AAnYcst) r8
                net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel r1 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.this
                kotlinx.coroutines.flow.ItX6BnZf r1 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.lAA5v0F(r1)
                net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel r5 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.this
                net.one97.paytm.passbook.tags.v3.domain.AXWzg4r r6 = new net.one97.paytm.passbook.tags.v3.domain.AXWzg4r
                r6.<init>()
                net.one97.paytm.passbook.tags.v3.N1vNRFSd r5 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.lRish(r5, r6)
                r1.setValue(r5)
                th.XbU7b r1 = r8.eLbhX59K()
                th.XbU7b r5 = p597th.XbU7b.SUCCESS
                if (r1 != r5) goto Laa
                net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel r8 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.this
                Qh.MY3jR r8 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.fxjjp3L(r8)
                boolean r1 = r8.eszJ2B0a()
                net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel r8 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.this
                kotlinx.coroutines.flow.ItX6BnZf r8 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.lAA5v0F(r8)
                net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel r2 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.this
                net.one97.paytm.passbook.tags.v3.AAnYcst r5 = r7.$selected
                net.one97.paytm.passbook.tags.v3.domain.JmXmcSi r6 = new net.one97.paytm.passbook.tags.v3.domain.JmXmcSi
                r6.<init>()
                net.one97.paytm.passbook.tags.v3.N1vNRFSd r2 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.lRish(r2, r6)
                r8.setValue(r2)
                net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel r8 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.this
                kotlinx.coroutines.flow.AliKj1I r8 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.lLajV96G(r8)
                net.one97.paytm.passbook.tags.v3.domain.RkdvoZ$XbU7b r2 = new net.one97.paytm.passbook.tags.v3.domain.RkdvoZ$XbU7b
                net.one97.paytm.passbook.tags.v3.AAnYcst r5 = r7.$selected
                r2.<init>(r5)
                r7.Z$0 = r1
                r7.label = r4
                java.lang.Object r8 = r8.emit(r2, r7)
                if (r8 != r0) goto L97
                goto Lbd
            L97:
                if (r1 != 0) goto Lbe
                net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel r8 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.this
                kotlinx.coroutines.flow.AliKj1I r8 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.lLajV96G(r8)
                net.one97.paytm.passbook.tags.v3.domain.RkdvoZ$RFQ3AA8 r1 = net.one97.paytm.passbook.tags.v3.domain.RkdvoZ.RFQ3AA8.eszJ2B0a
                r7.label = r3
                java.lang.Object r8 = r8.emit(r1, r7)
                if (r8 != r0) goto Lbe
                goto Lbd
            Laa:
                net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel r1 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.this
                kotlinx.coroutines.flow.AliKj1I r1 = net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.lLajV96G(r1)
                net.one97.paytm.passbook.tags.v3.domain.RkdvoZ$AAnYcst r3 = new net.one97.paytm.passbook.tags.v3.domain.RkdvoZ$AAnYcst
                r3.<init>(r8)
                r7.label = r2
                java.lang.Object r8 = r1.emit(r3, r7)
                if (r8 != r0) goto Lbe
            Lbd:
                return r0
            Lbe:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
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
            return AddOrEditTagViewModel.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = AddOrEditTagViewModel.this._tagUiEvent;
                RkdvoZ.LNd998w lNd998w = new RkdvoZ.LNd998w("edit_tag_search_initiated", null, null, false, 14, null);
                this.label = 1;
                if (aliKj1I.emit(lNd998w, this) == coroutine_suspended) {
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
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddOrEditTagViewModel.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = AddOrEditTagViewModel.this._tagUiEvent;
                RkdvoZ.N1vNRFSd n1vNRFSd = RkdvoZ.N1vNRFSd.eszJ2B0a;
                this.label = 1;
                if (aliKj1I.emit(n1vNRFSd, this) == coroutine_suspended) {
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
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AddOrEditTagViewModel(Oh.AAnYcst transactionTagRepository, Qh.MY3jR tagSaveConfirmationProcessSession) {
        Intrinsics.checkNotNullParameter(transactionTagRepository, "transactionTagRepository");
        Intrinsics.checkNotNullParameter(tagSaveConfirmationProcessSession, "tagSaveConfirmationProcessSession");
        this.transactionTagRepository = transactionTagRepository;
        this.tagSaveConfirmationProcessSession = tagSaveConfirmationProcessSession;
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(new net.one97.paytm.passbook.tags.v3.N1vNRFSd(null, null, false, null, null, null, false, null, null, false, false, null, false, false, false, null, true, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -65537, 63, null));
        this._state = itX6BnZfEszJ2B0a;
        this.state = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(0, 8, null, 5, null);
        this._tagUiEvent = aliKj1IAXYSYCVY;
        this.tagUiEvent = kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
        this.previousSearchQueryForPulse = "";
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd ahxwvx7(boolean z10, net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst, net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstOyaOvpOs = setState.oyaOvpOs();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(aAnYcstOyaOvpOs, 10));
        Iterator<E> it2 = aAnYcstOyaOvpOs.iterator();
        while (it2.hasNext()) {
            arrayList.add(Jg4Z0Io9.rjljd6i((net.one97.paytm.passbook.tags.v3.AAnYcst) it2.next(), aAnYcst.zDWsfFRp()));
        }
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(arrayList);
        net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR2 = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstELbhX59K = setState.eLbhX59K();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(aAnYcstELbhX59K, 10));
        Iterator<E> it3 = aAnYcstELbhX59K.iterator();
        while (it3.hasNext()) {
            arrayList2.add(Jg4Z0Io9.rjljd6i((net.one97.paytm.passbook.tags.v3.AAnYcst) it3.next(), aAnYcst.zDWsfFRp()));
        }
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstEszJ2B0a2 = mY3jR2.eszJ2B0a(arrayList2);
        net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR3 = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstOsx7Pl0E = setState.osx7Pl0E();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(aAnYcstOsx7Pl0E, 10));
        Iterator<E> it4 = aAnYcstOsx7Pl0E.iterator();
        while (it4.hasNext()) {
            arrayList3.add(Jg4Z0Io9.rjljd6i((net.one97.paytm.passbook.tags.v3.AAnYcst) it4.next(), aAnYcst.zDWsfFRp()));
        }
        return Jg4Z0Io9.qLLw0g(net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, aAnYcstEszJ2B0a, aAnYcstEszJ2B0a2, mY3jR3.eszJ2B0a(arrayList3), false, z10 ? "" : setState.n84TFkA9(), z10 ? net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(CollectionsKt.emptyList()) : setState.bsO5Vo(), z10 ? false : setState.jdF33N(), z10 ? false : setState.wtGiK9b(), null, false, false, false, null, false, null, null, null, false, false, false, z10 && !Jg4Z0Io9.dUI84(aAnYcst), z10 && Jg4Z0Io9.dUI84(aAnYcst), null, true, 0, 0, null, null, 0, 0, false, false, false, z10, false, -92276669, 47, null));
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd eGN7m5(net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, null, null, null, false, null, null, false, true, null, false, false, false, null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -1025, 63, null);
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd eeGvX4e(net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, null, null, null, false, null, null, false, true, null, false, false, false, null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -1025, 63, null);
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd gUh8W(net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, null, null, null, true, null, null, false, false, null, false, false, false, null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, true, false, false, -1089, 7, null);
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd jcL6PiUV(net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, true, null, null, null, false, null, null, false, false, null, false, false, false, null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -5, 63, null);
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd kYt7w(net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return Jg4Z0Io9.qLLw0g(net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, null, null, null, false, "", net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(CollectionsKt.emptyList()), false, false, null, false, false, false, null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -1985, 7, null));
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd kwniG(IMpOqqn iMpOqqn, net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        List arrayList;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String strTake = StringsKt.take(StringsKt.trimStart((CharSequence) ((IMpOqqn.HicDZW) iMpOqqn).eszJ2B0a()).toString(), setState.fk0tr().eszJ2B0a());
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) setState.osx7Pl0E(), (Iterable) setState.eLbhX59K()), (Iterable) setState.oyaOvpOs());
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listPlus) {
            String lowerCase = ((net.one97.paytm.passbook.tags.v3.AAnYcst) obj).zDWsfFRp().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (hashSet.add(lowerCase)) {
                arrayList2.add(obj);
            }
        }
        if (strTake.length() < setState.fk0tr().eLbhX59K()) {
            arrayList = CollectionsKt.emptyList();
        } else {
            arrayList = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (StringsKt.startsWith(Sh.AAnYcst.eszJ2B0a(((net.one97.paytm.passbook.tags.v3.AAnYcst) obj2).zDWsfFRp()), Sh.AAnYcst.eszJ2B0a(strTake), true)) {
                    arrayList.add(obj2);
                }
            }
        }
        return Jg4Z0Io9.qLLw0g(net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, null, null, null, false, strTake, net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(arrayList), strTake.length() >= setState.fk0tr().eLbhX59K() && arrayList.isEmpty(), false, null, false, false, false, null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -1921, 63, null));
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd lJEvO(net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, null, null, null, false, null, null, false, false, null, false, false, false, null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -1, 55, null);
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd m8rcW6(net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, null, null, null, false, null, null, false, false, null, false, false, false, null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, false, true, true, -1, 15, null);
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd mbqfW(net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, null, null, null, false, null, null, false, true, null, false, false, false, null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, true, false, false, -1025, 55, null);
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd mnnFu(net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, null, null, null, false, null, null, false, true, null, false, false, false, null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, true, false, false, -1025, 55, null);
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd nTsRtF9(net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, null, null, null, false, null, null, false, false, null, false, false, false, null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -1, 47, null);
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd o8XBpFs(net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, null, null, null, false, null, null, false, false, null, true, false, false, null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -4097, 63, null);
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd rJZoEBN(net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, null, null, null, false, null, null, false, false, null, false, false, false, null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -1, 31, null);
    }

    public static /* synthetic */ void rOicYIrx(AddOrEditTagViewModel addOrEditTagViewModel, String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        addOrEditTagViewModel.vtWRdB6(str, str2, str3, z10);
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd uGNMI(net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst, boolean z10, net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf(aAnYcst), (Iterable) setState.osx7Pl0E());
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPlus) {
            String lowerCase = ((net.one97.paytm.passbook.tags.v3.AAnYcst) obj).zDWsfFRp().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (hashSet.add(lowerCase)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Jg4Z0Io9.rjljd6i((net.one97.paytm.passbook.tags.v3.AAnYcst) it2.next(), aAnYcst.zDWsfFRp()));
        }
        net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(arrayList2);
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstOyaOvpOs = setState.oyaOvpOs();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(aAnYcstOyaOvpOs, 10));
        Iterator<E> it3 = aAnYcstOyaOvpOs.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Jg4Z0Io9.rjljd6i((net.one97.paytm.passbook.tags.v3.AAnYcst) it3.next(), aAnYcst.zDWsfFRp()));
        }
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstEszJ2B0a2 = mY3jR.eszJ2B0a(arrayList3);
        net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR2 = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstELbhX59K = setState.eLbhX59K();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(aAnYcstELbhX59K, 10));
        Iterator<E> it4 = aAnYcstELbhX59K.iterator();
        while (it4.hasNext()) {
            arrayList4.add(Jg4Z0Io9.rjljd6i((net.one97.paytm.passbook.tags.v3.AAnYcst) it4.next(), aAnYcst.zDWsfFRp()));
        }
        return Jg4Z0Io9.qLLw0g(net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, aAnYcstEszJ2B0a2, mY3jR2.eszJ2B0a(arrayList4), aAnYcstEszJ2B0a, false, "", net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(CollectionsKt.emptyList()), false, false, null, false, false, false, null, false, null, null, null, false, false, false, false, false, null, true, 0, 0, null, null, 0, 0, false, false, false, true, true, -67110909, 15, null), null, null, false, null, null, null, false, null, null, false, false, null, false, false, false, null, false, null, null, null, false, false, false, z10, false, null, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -25165825, 63, null));
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd xtQACAHT(String str, net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd, net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        List listOyaOvpOs;
        List listELbhX59K;
        List listOsx7Pl0E;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcstJAM6dcNA = n1vNRFSd.jAM6dcNA();
        String strRtsRj = n1vNRFSd.rtsRj();
        net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
        if (str == null || StringsKt.isBlank(str)) {
            listOyaOvpOs = n1vNRFSd.oyaOvpOs();
        } else {
            net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstOyaOvpOs = n1vNRFSd.oyaOvpOs();
            listOyaOvpOs = new ArrayList(CollectionsKt.collectionSizeOrDefault(aAnYcstOyaOvpOs, 10));
            Iterator<E> it2 = aAnYcstOyaOvpOs.iterator();
            while (it2.hasNext()) {
                listOyaOvpOs.add(Jg4Z0Io9.rjljd6i((net.one97.paytm.passbook.tags.v3.AAnYcst) it2.next(), str));
            }
        }
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(listOyaOvpOs);
        net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR2 = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
        if (str == null || StringsKt.isBlank(str)) {
            listELbhX59K = n1vNRFSd.eLbhX59K();
        } else {
            net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstELbhX59K = n1vNRFSd.eLbhX59K();
            listELbhX59K = new ArrayList(CollectionsKt.collectionSizeOrDefault(aAnYcstELbhX59K, 10));
            Iterator<E> it3 = aAnYcstELbhX59K.iterator();
            while (it3.hasNext()) {
                listELbhX59K.add(Jg4Z0Io9.rjljd6i((net.one97.paytm.passbook.tags.v3.AAnYcst) it3.next(), str));
            }
        }
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstEszJ2B0a2 = mY3jR2.eszJ2B0a(listELbhX59K);
        net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR3 = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
        if (str == null || StringsKt.isBlank(str)) {
            listOsx7Pl0E = n1vNRFSd.osx7Pl0E();
        } else {
            net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstOsx7Pl0E = n1vNRFSd.osx7Pl0E();
            listOsx7Pl0E = new ArrayList(CollectionsKt.collectionSizeOrDefault(aAnYcstOsx7Pl0E, 10));
            Iterator<E> it4 = aAnYcstOsx7Pl0E.iterator();
            while (it4.hasNext()) {
                listOsx7Pl0E.add(Jg4Z0Io9.rjljd6i((net.one97.paytm.passbook.tags.v3.AAnYcst) it4.next(), str));
            }
        }
        return Jg4Z0Io9.qLLw0g(net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, aAnYcstJAM6dcNA, strRtsRj, false, aAnYcstEszJ2B0a, aAnYcstEszJ2B0a2, mY3jR3.eszJ2B0a(listOsx7Pl0E), false, "", net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(CollectionsKt.emptyList()), false, false, n1vNRFSd.fk0tr(), false, n1vNRFSd.zDWsfFRp(), false, null, false, null, null, null, false, false, false, false, false, n1vNRFSd.zPJpxWz(), false, 0, 0, null, null, 0, 0, false, false, false, false, false, -33681404, 63, null));
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd ygu2r(net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, null, null, null, false, null, null, false, false, null, false, false, false, null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -49153, 63, null);
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd ytuWpJ(net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, null, null, null, false, null, null, false, false, null, false, false, false, null, true, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -65537, 63, null);
    }

    public static final net.one97.paytm.passbook.tags.v3.N1vNRFSd zqwV0(boolean z10, net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst, net.one97.paytm.passbook.tags.v3.N1vNRFSd setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstOyaOvpOs = setState.oyaOvpOs();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(aAnYcstOyaOvpOs, 10));
        Iterator<E> it2 = aAnYcstOyaOvpOs.iterator();
        while (it2.hasNext()) {
            arrayList.add(Jg4Z0Io9.rjljd6i((net.one97.paytm.passbook.tags.v3.AAnYcst) it2.next(), aAnYcst.zDWsfFRp()));
        }
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(arrayList);
        net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR2 = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstELbhX59K = setState.eLbhX59K();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(aAnYcstELbhX59K, 10));
        Iterator<E> it3 = aAnYcstELbhX59K.iterator();
        while (it3.hasNext()) {
            arrayList2.add(Jg4Z0Io9.rjljd6i((net.one97.paytm.passbook.tags.v3.AAnYcst) it3.next(), aAnYcst.zDWsfFRp()));
        }
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstEszJ2B0a2 = mY3jR2.eszJ2B0a(arrayList2);
        net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR3 = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstOsx7Pl0E = setState.osx7Pl0E();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(aAnYcstOsx7Pl0E, 10));
        Iterator<E> it4 = aAnYcstOsx7Pl0E.iterator();
        while (it4.hasNext()) {
            arrayList3.add(Jg4Z0Io9.rjljd6i((net.one97.paytm.passbook.tags.v3.AAnYcst) it4.next(), aAnYcst.zDWsfFRp()));
        }
        return Jg4Z0Io9.qLLw0g(net.one97.paytm.passbook.tags.v3.N1vNRFSd.aXYSYCVY(setState, null, null, false, aAnYcstEszJ2B0a, aAnYcstEszJ2B0a2, mY3jR3.eszJ2B0a(arrayList3), false, z10 ? "" : setState.n84TFkA9(), z10 ? net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(CollectionsKt.emptyList()) : setState.bsO5Vo(), z10 ? false : setState.jdF33N(), z10 ? false : setState.wtGiK9b(), null, false, false, false, null, false, null, null, null, false, false, false, z10 && !Jg4Z0Io9.dUI84(aAnYcst), z10 && Jg4Z0Io9.dUI84(aAnYcst), null, true, 0, 0, null, null, 0, 0, false, false, false, z10, false, -92276669, 47, null));
    }

    public final void aJzbOa5L() {
        this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddOrEditTagViewModel.ygu2r((net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
            }
        }));
    }

    /* JADX INFO: renamed from: aaT6EaG, reason: from getter */
    public final CWlPQz9u getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: cS1hSU, reason: from getter */
    public final Qq2TyU2J getTagUiEvent() {
        return this.tagUiEvent;
    }

    public final void dQccS3(String userToken, String categoryId, String streamSource, String txnDate, String transactionId) {
        Intrinsics.checkNotNullParameter(userToken, "userToken");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(streamSource, "streamSource");
        Intrinsics.checkNotNullParameter(txnDate, "txnDate");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new AAnYcst(userToken, categoryId, streamSource, txnDate, transactionId, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:137:0x03e4 A[RETURN] */
    public final void hOufK(final IMpOqqn uiEvent) {
        String str;
        String strOsx7Pl0E;
        TransactionSaveTagRequest transactionSaveTagRequest;
        TransactionSaveTagRequest transactionSaveTagRequestAXYSYCVY;
        String strZDWsfFRp;
        String strZDWsfFRp2;
        String strZDWsfFRp3;
        Intrinsics.checkNotNullParameter(uiEvent, "uiEvent");
        String.valueOf(uiEvent);
        if (uiEvent instanceof IMpOqqn.JQAVH) {
            final net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcstZPJpxWz = Jg4Z0Io9.zPJpxWz(((IMpOqqn.JQAVH) uiEvent).eszJ2B0a(), net.one97.paytm.passbook.tags.v3.RFQ3AA8.SUGGESTED);
            net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst = this._selectedTag;
            if (aAnYcst == null || (strZDWsfFRp3 = aAnYcst.zDWsfFRp()) == null || !StringsKt.equals(strZDWsfFRp3, aAnYcstZPJpxWz.zDWsfFRp(), true)) {
                final boolean z10 = StringsKt.trim((CharSequence) ((net.one97.paytm.passbook.tags.v3.N1vNRFSd) this._state.getValue()).n84TFkA9()).toString().length() > 0;
                this._selectedTag = aAnYcstZPJpxWz;
                this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.Bv3FS
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AddOrEditTagViewModel.zqwV0(z10, aAnYcstZPJpxWz, (net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
                    }
                }));
                Unit unit = Unit.INSTANCE;
                return;
            }
            return;
        }
        if (uiEvent instanceof IMpOqqn.Lx1jI) {
            final net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcstZPJpxWz2 = Jg4Z0Io9.zPJpxWz(((IMpOqqn.Lx1jI) uiEvent).eszJ2B0a(), net.one97.paytm.passbook.tags.v3.RFQ3AA8.SEARCHED);
            net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst2 = this._selectedTag;
            if (aAnYcst2 == null || (strZDWsfFRp2 = aAnYcst2.zDWsfFRp()) == null || !StringsKt.equals(strZDWsfFRp2, aAnYcstZPJpxWz2.zDWsfFRp(), true)) {
                final boolean z11 = StringsKt.trim((CharSequence) ((net.one97.paytm.passbook.tags.v3.N1vNRFSd) this._state.getValue()).n84TFkA9()).toString().length() > 0;
                rOicYIrx(this, "add_tag_create_own_added", Jg4Z0Io9.osx7Pl0E(aAnYcstZPJpxWz2.ivfTYNl()), aAnYcstZPJpxWz2.zDWsfFRp(), false, 8, null);
                this._selectedTag = aAnYcstZPJpxWz2;
                this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.O5Z56VT6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AddOrEditTagViewModel.ahxwvx7(z11, aAnYcstZPJpxWz2, (net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
                    }
                }));
                Unit unit2 = Unit.INSTANCE;
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(uiEvent, IMpOqqn.N1vNRFSd.eszJ2B0a)) {
            rOicYIrx(this, "edit_tag_search_box_clicked", null, null, false, 14, null);
            Unit unit3 = Unit.INSTANCE;
            return;
        }
        if (Intrinsics.areEqual(uiEvent, IMpOqqn.W7Cnq5.eszJ2B0a)) {
            String string = StringsKt.trim((CharSequence) ((net.one97.paytm.passbook.tags.v3.N1vNRFSd) this._state.getValue()).n84TFkA9()).toString();
            if (StringsKt.isBlank(string)) {
                this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.AAnYcst
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AddOrEditTagViewModel.mnnFu((net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
                    }
                }));
                return;
            }
            if (string.length() >= 3) {
                rOicYIrx(this, "edit_tag_search_keyboard_enter", null, null, false, 14, null);
            }
            if (string.length() < ((net.one97.paytm.passbook.tags.v3.N1vNRFSd) this._state.getValue()).fk0tr().aXYSYCVY()) {
                this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AddOrEditTagViewModel.mbqfW((net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
                    }
                }));
                return;
            }
            hOufK(new IMpOqqn.MY3jR(string));
            this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AddOrEditTagViewModel.m8rcW6((net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
                }
            }));
            Unit unit4 = Unit.INSTANCE;
            return;
        }
        if (Intrinsics.areEqual(uiEvent, IMpOqqn.LNd998w.eszJ2B0a)) {
            rOicYIrx(this, "add_tag_create_own_clicked", null, null, false, 14, null);
            Unit unit5 = Unit.INSTANCE;
            return;
        }
        IDClkQ0 iDClkQ0ZDWsfFRp = null;
        if (uiEvent instanceof IMpOqqn.U080F) {
            if (!((IMpOqqn.U080F) uiEvent).eszJ2B0a()) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new XbU7b(null), 3, null);
                return;
            } else {
                hOufK(IMpOqqn.SFMiYa.eszJ2B0a);
                Unit unit6 = Unit.INSTANCE;
                return;
            }
        }
        if (Intrinsics.areEqual(uiEvent, IMpOqqn.XbU7b.eszJ2B0a)) {
            this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.N1vNRFSd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AddOrEditTagViewModel.lJEvO((net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
                }
            }));
            Unit unit7 = Unit.INSTANCE;
            return;
        }
        if (Intrinsics.areEqual(uiEvent, IMpOqqn.RFQ3AA8.eszJ2B0a)) {
            this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.XbU7b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AddOrEditTagViewModel.nTsRtF9((net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
                }
            }));
            Unit unit8 = Unit.INSTANCE;
            return;
        }
        if (Intrinsics.areEqual(uiEvent, IMpOqqn.AAnYcst.eszJ2B0a)) {
            this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.W7Cnq5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AddOrEditTagViewModel.rJZoEBN((net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
                }
            }));
            Unit unit9 = Unit.INSTANCE;
            return;
        }
        if (Intrinsics.areEqual(uiEvent, IMpOqqn.VVpVRy.eszJ2B0a)) {
            this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.GU39Hcg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AddOrEditTagViewModel.gUh8W((net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
                }
            }));
            Unit unit10 = Unit.INSTANCE;
            return;
        }
        if (Intrinsics.areEqual(uiEvent, IMpOqqn.GU39Hcg.eszJ2B0a)) {
            this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.HicDZW
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AddOrEditTagViewModel.kYt7w((net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
                }
            }));
            Unit unit11 = Unit.INSTANCE;
            return;
        }
        if (Intrinsics.areEqual(uiEvent, IMpOqqn.Bv3FS.eszJ2B0a)) {
            this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.VVpVRy
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AddOrEditTagViewModel.eGN7m5((net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
                }
            }));
            Unit unit12 = Unit.INSTANCE;
            return;
        }
        if (uiEvent instanceof IMpOqqn.HicDZW) {
            String str2 = this.previousSearchQueryForPulse;
            String strEszJ2B0a = ((IMpOqqn.HicDZW) uiEvent).eszJ2B0a();
            int iAXYSYCVY = ((net.one97.paytm.passbook.tags.v3.N1vNRFSd) this.state.getValue()).fk0tr().aXYSYCVY();
            int length = StringsKt.trim((CharSequence) str2).toString().length();
            int length2 = StringsKt.trim((CharSequence) strEszJ2B0a).toString().length();
            if (!this.hasSentEditTagSearchInitiatedPulse && length < iAXYSYCVY && length2 >= iAXYSYCVY) {
                this.hasSentEditTagSearchInitiatedPulse = true;
                kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new RFQ3AA8(null), 3, null);
            }
            this.previousSearchQueryForPulse = strEszJ2B0a;
            this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.SFMiYa
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AddOrEditTagViewModel.kwniG(uiEvent, (net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
                }
            }));
            Unit unit13 = Unit.INSTANCE;
            return;
        }
        if (uiEvent instanceof IMpOqqn.MY3jR) {
            String strTake = StringsKt.take(StringsKt.trim((CharSequence) ((IMpOqqn.MY3jR) uiEvent).eszJ2B0a()).toString(), ((net.one97.paytm.passbook.tags.v3.N1vNRFSd) this.state.getValue()).fk0tr().eszJ2B0a());
            if (strTake.length() == 0) {
                return;
            }
            final boolean z12 = StringsKt.trim((CharSequence) ((net.one97.paytm.passbook.tags.v3.N1vNRFSd) this._state.getValue()).n84TFkA9()).toString().length() > 0;
            if (strTake.length() < ((net.one97.paytm.passbook.tags.v3.N1vNRFSd) this.state.getValue()).fk0tr().aXYSYCVY()) {
                this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.U080F
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AddOrEditTagViewModel.eeGvX4e((net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
                    }
                }));
                return;
            }
            net.one97.paytm.passbook.tags.v3.RFQ3AA8 rfq3aa8 = net.one97.paytm.passbook.tags.v3.RFQ3AA8.CREATED;
            rOicYIrx(this, "add_tag_create_own_added", Jg4Z0Io9.osx7Pl0E(rfq3aa8), strTake, false, 8, null);
            final net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst3 = new net.one97.paytm.passbook.tags.v3.AAnYcst(strTake, true, null, "USER_TAG", rfq3aa8, 4, null);
            this._selectedTag = aAnYcst3;
            this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.VI3TfJlk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AddOrEditTagViewModel.uGNMI(aAnYcst3, z12, (net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
                }
            }));
            Unit unit14 = Unit.INSTANCE;
            return;
        }
        if (!Intrinsics.areEqual(uiEvent, IMpOqqn.SFMiYa.eszJ2B0a)) {
            throw new NoWhenBranchMatchedException();
        }
        String.valueOf(this._selectedTag);
        net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst4 = this._selectedTag;
        if (aAnYcst4 != null) {
            net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcstJAM6dcNA = ((net.one97.paytm.passbook.tags.v3.N1vNRFSd) this.state.getValue()).jAM6dcNA();
            if (aAnYcstJAM6dcNA != null && (strZDWsfFRp = aAnYcstJAM6dcNA.zDWsfFRp()) != null && StringsKt.equals(strZDWsfFRp, aAnYcst4.zDWsfFRp(), true)) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new LNd998w(null), 3, null);
                return;
            }
            if (aAnYcst4.ivfTYNl() == net.one97.paytm.passbook.tags.v3.RFQ3AA8.CREATED) {
                strOsx7Pl0E = "USER_TAG";
            } else {
                if (StringsKt.isBlank(aAnYcst4.osx7Pl0E())) {
                    str = null;
                } else {
                    strOsx7Pl0E = aAnYcst4.osx7Pl0E();
                }
                transactionSaveTagRequest = this.transactionSaveTagRequest;
                if (transactionSaveTagRequest != null && (transactionSaveTagRequestAXYSYCVY = TransactionSaveTagRequest.aXYSYCVY(transactionSaveTagRequest, null, CollectionsKt.listOf(aAnYcst4.zDWsfFRp()), null, null, null, null, str, 61, null)) != null) {
                    rOicYIrx(this, "add_tag_saved", Jg4Z0Io9.osx7Pl0E(aAnYcst4.ivfTYNl()), aAnYcst4.zDWsfFRp(), false, 8, null);
                    this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.Gyx10a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AddOrEditTagViewModel.o8XBpFs((net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
                        }
                    }));
                    iDClkQ0ZDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new N1vNRFSd(transactionSaveTagRequestAXYSYCVY, aAnYcst4, null), 3, null);
                }
                if (iDClkQ0ZDWsfFRp != null) {
                    return;
                }
            }
            str = strOsx7Pl0E;
            transactionSaveTagRequest = this.transactionSaveTagRequest;
            if (transactionSaveTagRequest != null) {
                rOicYIrx(this, "add_tag_saved", Jg4Z0Io9.osx7Pl0E(aAnYcst4.ivfTYNl()), aAnYcst4.zDWsfFRp(), false, 8, null);
                this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.Gyx10a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AddOrEditTagViewModel.o8XBpFs((net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
                    }
                }));
                iDClkQ0ZDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new N1vNRFSd(transactionSaveTagRequestAXYSYCVY, aAnYcst4, null), 3, null);
            }
            if (iDClkQ0ZDWsfFRp != null) {
                return;
            }
        }
        this._state.setValue(j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.NUIvmoc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddOrEditTagViewModel.jcL6PiUV((net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
            }
        }));
        Unit unit15 = Unit.INSTANCE;
    }

    public final net.one97.paytm.passbook.tags.v3.N1vNRFSd j7Fl83(Function1 update) {
        Object value;
        Object objInvoke;
        ItX6BnZf itX6BnZf = this._state;
        do {
            value = itX6BnZf.getValue();
            objInvoke = update.invoke(value);
        } while (!itX6BnZf.compareAndSet(value, objInvoke));
        return (net.one97.paytm.passbook.tags.v3.N1vNRFSd) objInvoke;
    }

    public final void mpAwBV() {
        j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddOrEditTagViewModel.ytuWpJ((net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
            }
        });
    }

    public final void mtvoSHYx(final net.one97.paytm.passbook.tags.v3.N1vNRFSd state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this._selectedTag = state.jAM6dcNA();
        net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcstJAM6dcNA = state.jAM6dcNA();
        final String strZDWsfFRp = aAnYcstJAM6dcNA != null ? aAnYcstJAM6dcNA.zDWsfFRp() : null;
        j7Fl83(new Function1() { // from class: net.one97.paytm.passbook.tags.v3.domain.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddOrEditTagViewModel.xtQACAHT(strZDWsfFRp, state, (net.one97.paytm.passbook.tags.v3.N1vNRFSd) obj);
            }
        });
    }

    /* JADX INFO: renamed from: rGuJugJ, reason: from getter */
    public final net.one97.paytm.passbook.tags.v3.AAnYcst get_selectedTag() {
        return this._selectedTag;
    }

    public final void vtWRdB6(String action, String label4, String label5, boolean labelsNeeded) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new MY3jR(action, label4, label5, labelsNeeded, null), 3, null);
    }

    public final void ywA25jds(TransactionSaveTagRequest data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.transactionSaveTagRequest = data;
    }
}
