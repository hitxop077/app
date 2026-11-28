package net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel;

import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import p170fh.PaginationParams;
import p170fh.UserTagAmountSummary;
import p170fh.UserTagSummary;
import p170fh.UserTagSummaryResponse;
import p170fh.UserTagsSummaryData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\"J#\u0010%\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b)\u0010 J\u000f\u0010*\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010(J\u0017\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0014H\u0002¢\u0006\u0004\b,\u0010-J9\u00102\u001a\u00020\f2\u0006\u0010.\u001a\u00020\n2 \b\u0002\u00101\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010/j\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u0001`0H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u0004\u0018\u00010\u00142\u0006\u00107\u001a\u000204H\u0002¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020?0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020?0C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020I0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010AR\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020I0C8\u0006¢\u0006\f\n\u0004\bL\u0010E\u001a\u0004\bM\u0010GR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020O0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010AR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020O0C8\u0006¢\u0006\f\n\u0004\bR\u0010E\u001a\u0004\bS\u0010GR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00100>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010AR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00100C8\u0006¢\u0006\f\n\u0004\bW\u0010E\u001a\u0004\bX\u0010GR@\u0010\\\u001a.\u0012*\u0012(\u0012\u0004\u0012\u00020\n\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010/j\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u0001`0\u0018\u00010Z0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010ARC\u0010_\u001a.\u0012*\u0012(\u0012\u0004\u0012\u00020\n\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010/j\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u0001`0\u0018\u00010Z0C8\u0006¢\u0006\f\n\u0004\b]\u0010E\u001a\u0004\b^\u0010GR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010aR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010f¨\u0006h"}, d2 = {"Lnet/one97/paytm/passbook/consolidatedtags/presentation/viewmodel/UserTagSummaryViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/passbook/consolidatedtags/domain/usecase/MY3jR;", "monthListUseCase", "Lhh/MY3jR;", "tagSummaryRepository", "<init>", "(Lnet/one97/paytm/passbook/consolidatedtags/domain/usecase/MY3jR;Lhh/MY3jR;)V", "", "monthTime", "", "source", "", "hOufK", "(JLjava/lang/String;)V", "monthString", "", "isTagUpdated", "lJEvO", "(Ljava/lang/String;Z)V", "Lah/AAnYcst$MY3jR;", "selectedMonth", "Lfh/MY3jR;", "paginationParams", "lAA5v0F", "(Lah/AAnYcst$MY3jR;Lfh/MY3jR;)V", "Lfh/N1vNRFSd;", "data", "Lah/LNd998w$LNd998w;", "m8rcW6", "(Lfh/N1vNRFSd;)Lah/LNd998w$LNd998w;", "xaBTL6e", "(Lfh/MY3jR;)V", "lLajV96G", "(J)V", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "kYt7w", "(Lfh/MY3jR;Lcom/paytm/network/model/NetworkCustomError;)V", "gUh8W", "()V", "eGN7m5", "rJZoEBN", "month", "nTsRtF9", "(Lah/AAnYcst$MY3jR;)V", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "kwniG", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "", "dQccS3", "()I", "index", "vtWRdB6", "(I)Lah/AAnYcst$MY3jR;", "njNibPNp", "Lnet/one97/paytm/passbook/consolidatedtags/domain/usecase/MY3jR;", "vo5p9AUA", "Lhh/MY3jR;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lah/MY3jR;", "gmzPK", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_monthListState", "Lkotlinx/coroutines/flow/CWlPQz9u;", "zYD7SXW6", "Lkotlinx/coroutines/flow/CWlPQz9u;", "lRish", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "monthListState", "Lah/LNd998w;", "xINpNt2d", "_tagSummaryState", "fdmP9GD", "cS1hSU", "tagSummaryState", "Lnet/one97/paytm/passbook/consolidatedtags/presentation/viewmodel/LNd998w;", "vskcqLTQ", "_tagsListState", "pz7TsV", "aaT6EaG", "tagListState", "dNE3s", "_ssoTokenError", "i2VlO", "rGuJugJ", "ssoTokenError", "Lkotlin/Pair;", "zigsCJW", "_pulseEvents", "ca3iT", "rOicYIrx", "pulseEvents", "bBHqyf", "Ljava/lang/String;", "xnFvJEz", "labelTagLoaded", "Lkotlinx/coroutines/IDClkQ0;", "cOkM2", "Lkotlinx/coroutines/IDClkQ0;", "userTagSummaryJob", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserTagSummaryViewModel extends Q5YIo {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String source;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public IDClkQ0 userTagSummaryJob;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final CWlPQz9u pulseEvents;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final ItX6BnZf _ssoTokenError;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final CWlPQz9u tagSummaryState;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final ItX6BnZf _monthListState;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final CWlPQz9u ssoTokenError;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.consolidatedtags.domain.usecase.MY3jR monthListUseCase;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final CWlPQz9u tagListState;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final p232hh.MY3jR tagSummaryRepository;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final ItX6BnZf _tagsListState;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final ItX6BnZf _tagSummaryState;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String labelTagLoaded;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final CWlPQz9u monthListState;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final ItX6BnZf _pulseEvents;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserTagSummaryViewModel.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = UserTagSummaryViewModel.this._tagSummaryState;
                ah.LNd998w.AAnYcst aAnYcst = ah.LNd998w.AAnYcst.eszJ2B0a;
                this.label = 1;
                if (itX6BnZf.emit(aAnYcst, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ NetworkCustomError $error;
        final /* synthetic */ PaginationParams $paginationParams;
        int label;
        final /* synthetic */ UserTagSummaryViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(NetworkCustomError networkCustomError, UserTagSummaryViewModel userTagSummaryViewModel, PaginationParams paginationParams, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$error = networkCustomError;
            this.this$0 = userTagSummaryViewModel;
            this.$paginationParams = paginationParams;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(UserTagSummaryViewModel userTagSummaryViewModel, PaginationParams paginationParams) {
            userTagSummaryViewModel.eGN7m5(paginationParams);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GU39Hcg(this.$error, this.this$0, this.$paginationParams, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
        
            if (r12.emit(r1, r11) == r0) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x0108, code lost:
        
            if (r12.emit(r9, r11) == r0) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x0139, code lost:
        
            if (r1.emit(r12, r11) == r0) goto L75;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 319
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel.GU39Hcg.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ PaginationParams $paginationParams;
        int label;
        final /* synthetic */ UserTagSummaryViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(PaginationParams paginationParams, UserTagSummaryViewModel userTagSummaryViewModel, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$paginationParams = paginationParams;
            this.this$0 = userTagSummaryViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new HicDZW(this.$paginationParams, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PaginationParams paginationParams = this.$paginationParams;
                if (paginationParams == null || Intrinsics.areEqual(paginationParams.getPageNo(), "1")) {
                    ItX6BnZf itX6BnZf = this.this$0._tagsListState;
                    net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.AAnYcst aAnYcst = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.AAnYcst.eszJ2B0a;
                    this.label = 1;
                    if (itX6BnZf.emit(aAnYcst, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    this.this$0.xaBTL6e(this.$paginationParams);
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserTagSummaryViewModel userTagSummaryViewModel = this.this$0;
            Object value = userTagSummaryViewModel.getMonthListState().getValue();
            ah.MY3jR.AAnYcst aAnYcst2 = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
            ah.AAnYcst.MY3jR mY3jRIvfTYNl = aAnYcst2 != null ? aAnYcst2.ivfTYNl() : null;
            PaginationParams paginationParams2 = this.$paginationParams;
            if (paginationParams2 == null) {
                paginationParams2 = new PaginationParams("1", "100");
            }
            userTagSummaryViewModel.lAA5v0F(mY3jRIvfTYNl, paginationParams2);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ String $action;
        final /* synthetic */ ArrayList<String> $labels;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(String str, ArrayList<String> arrayList, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$action = str;
            this.$labels = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserTagSummaryViewModel.this.new JQAVH(this.$action, this.$labels, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = UserTagSummaryViewModel.this._pulseEvents;
                Pair pair = new Pair(this.$action, this.$labels);
                this.label = 1;
                if (itX6BnZf.emit(pair, this) == coroutine_suspended) {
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
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ long $monthTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(long j10, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$monthTime = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(UserTagSummaryViewModel userTagSummaryViewModel, ah.AAnYcst.MY3jR mY3jR) {
            userTagSummaryViewModel.nTsRtF9(mY3jR);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserTagSummaryViewModel.this.new LNd998w(this.$monthTime, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:44:0x00d2, code lost:
        
            if (r2.emit(r3, r10) == r0) goto L45;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 224
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ PaginationParams $paginationParams;
        final /* synthetic */ net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.C1744LNd998w $tagList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.C1744LNd998w c1744LNd998w, PaginationParams paginationParams, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$tagList = c1744LNd998w;
            this.$paginationParams = paginationParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserTagSummaryViewModel.this.new MY3jR(this.$tagList, this.$paginationParams, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = UserTagSummaryViewModel.this._tagsListState;
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.C1744LNd998w c1744LNd998wAXYSYCVY = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.C1744LNd998w.aXYSYCVY(this.$tagList, null, true, null, 5, null);
                this.label = 1;
                if (itX6BnZf.emit(c1744LNd998wAXYSYCVY, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            UserTagSummaryViewModel userTagSummaryViewModel = UserTagSummaryViewModel.this;
            Object value = userTagSummaryViewModel.getMonthListState().getValue();
            ah.MY3jR.AAnYcst aAnYcst = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
            userTagSummaryViewModel.lAA5v0F(aAnYcst != null ? aAnYcst.ivfTYNl() : null, this.$paginationParams);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ ah.AAnYcst.MY3jR $month;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(ah.AAnYcst.MY3jR mY3jR, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$month = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserTagSummaryViewModel.this.new N1vNRFSd(this.$month, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
        
            if (r11.emit(r1, r10) == r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r11)
                goto L61
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1a:
                kotlin.ResultKt.throwOnFailure(r11)
                goto L50
            L1e:
                kotlin.ResultKt.throwOnFailure(r11)
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel r11 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel.this
                kotlinx.coroutines.flow.CWlPQz9u r11 = r11.getMonthListState()
                java.lang.Object r11 = r11.getValue()
                boolean r1 = r11 instanceof ah.MY3jR.AAnYcst
                if (r1 == 0) goto L33
                ah.MY3jR$AAnYcst r11 = (ah.MY3jR.AAnYcst) r11
            L31:
                r4 = r11
                goto L35
            L33:
                r11 = 0
                goto L31
            L35:
                if (r4 == 0) goto L50
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel r11 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel.this
                ah.AAnYcst$MY3jR r6 = r10.$month
                kotlinx.coroutines.flow.ItX6BnZf r11 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel.i8UtiT(r11)
                r8 = 5
                r9 = 0
                r5 = 0
                r7 = 0
                ah.MY3jR$AAnYcst r1 = ah.MY3jR.AAnYcst.aXYSYCVY(r4, r5, r6, r7, r8, r9)
                r10.label = r3
                java.lang.Object r11 = r11.emit(r1, r10)
                if (r11 != r0) goto L50
                goto L60
            L50:
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel r11 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel.this
                kotlinx.coroutines.flow.ItX6BnZf r11 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel.pYrsb(r11)
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w$AAnYcst r1 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.AAnYcst.eszJ2B0a
                r10.label = r2
                java.lang.Object r11 = r11.emit(r1, r10)
                if (r11 != r0) goto L61
            L60:
                return r0
            L61:
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel r11 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel.this
                bh.MY3jR r0 = p050bh.MY3jR.eszJ2B0a
                java.lang.String r0 = r0.rjljd6i()
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel.fxjjp3L(r11, r0)
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel r11 = net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel.this
                ah.AAnYcst$MY3jR r0 = r10.$month
                fh.MY3jR r1 = new fh.MY3jR
                java.lang.String r2 = "1"
                java.lang.String r3 = "100"
                r1.<init>(r2, r3)
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel.q621agW(r11, r0, r1)
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.UserTagSummaryViewModel.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isFirstPage;
        final /* synthetic */ PaginationParams $paginationParams;
        final /* synthetic */ ah.AAnYcst.MY3jR $selectedMonth;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[p597th.XbU7b.values().length];
                try {
                    iArr[p597th.XbU7b.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ah.AAnYcst.MY3jR mY3jR, PaginationParams paginationParams, boolean z10, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$selectedMonth = mY3jR;
            this.$paginationParams = paginationParams;
            this.$isFirstPage = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(UserTagSummaryViewModel userTagSummaryViewModel, UserTagsSummaryData userTagsSummaryData) {
            userTagSummaryViewModel.xaBTL6e(userTagsSummaryData != null ? userTagsSummaryData.getPaginationParams() : null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = UserTagSummaryViewModel.this.new RFQ3AA8(this.$selectedMonth, this.$paginationParams, this.$isFirstPage, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        /* JADX WARN: Code duplicated, block: B:111:0x026f A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:9:0x001f, B:109:0x0267, B:111:0x026f, B:112:0x0293, B:114:0x02a2, B:115:0x02a6, B:16:0x0033, B:85:0x01a5, B:87:0x01ad, B:89:0x01bd, B:90:0x01c6, B:92:0x01d6, B:94:0x01de, B:95:0x0206, B:19:0x0040, B:79:0x0186, B:81:0x018a, B:22:0x0049, B:28:0x008a, B:30:0x0092, B:32:0x00a0, B:34:0x00a8, B:36:0x00af, B:38:0x00bd, B:41:0x00c3, B:44:0x00cb, B:45:0x00cf, B:47:0x00d4, B:49:0x00da, B:50:0x00eb, B:52:0x00f1, B:54:0x00ff, B:56:0x0105, B:58:0x010c, B:60:0x0112, B:62:0x0118, B:72:0x0130, B:75:0x0156, B:76:0x015a, B:96:0x020d, B:98:0x0211, B:100:0x0219, B:102:0x022d, B:103:0x0236, B:104:0x0245, B:25:0x0056), top: B:120:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:114:0x02a2 A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:9:0x001f, B:109:0x0267, B:111:0x026f, B:112:0x0293, B:114:0x02a2, B:115:0x02a6, B:16:0x0033, B:85:0x01a5, B:87:0x01ad, B:89:0x01bd, B:90:0x01c6, B:92:0x01d6, B:94:0x01de, B:95:0x0206, B:19:0x0040, B:79:0x0186, B:81:0x018a, B:22:0x0049, B:28:0x008a, B:30:0x0092, B:32:0x00a0, B:34:0x00a8, B:36:0x00af, B:38:0x00bd, B:41:0x00c3, B:44:0x00cb, B:45:0x00cf, B:47:0x00d4, B:49:0x00da, B:50:0x00eb, B:52:0x00f1, B:54:0x00ff, B:56:0x0105, B:58:0x010c, B:60:0x0112, B:62:0x0118, B:72:0x0130, B:75:0x0156, B:76:0x015a, B:96:0x020d, B:98:0x0211, B:100:0x0219, B:102:0x022d, B:103:0x0236, B:104:0x0245, B:25:0x0056), top: B:120:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:81:0x018a A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:9:0x001f, B:109:0x0267, B:111:0x026f, B:112:0x0293, B:114:0x02a2, B:115:0x02a6, B:16:0x0033, B:85:0x01a5, B:87:0x01ad, B:89:0x01bd, B:90:0x01c6, B:92:0x01d6, B:94:0x01de, B:95:0x0206, B:19:0x0040, B:79:0x0186, B:81:0x018a, B:22:0x0049, B:28:0x008a, B:30:0x0092, B:32:0x00a0, B:34:0x00a8, B:36:0x00af, B:38:0x00bd, B:41:0x00c3, B:44:0x00cb, B:45:0x00cf, B:47:0x00d4, B:49:0x00da, B:50:0x00eb, B:52:0x00f1, B:54:0x00ff, B:56:0x0105, B:58:0x010c, B:60:0x0112, B:62:0x0118, B:72:0x0130, B:75:0x0156, B:76:0x015a, B:96:0x020d, B:98:0x0211, B:100:0x0219, B:102:0x022d, B:103:0x0236, B:104:0x0245, B:25:0x0056), top: B:120:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:83:0x01a2  */
        /* JADX WARN: Code duplicated, block: B:84:0x01a4  */
        /* JADX WARN: Code duplicated, block: B:87:0x01ad A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:9:0x001f, B:109:0x0267, B:111:0x026f, B:112:0x0293, B:114:0x02a2, B:115:0x02a6, B:16:0x0033, B:85:0x01a5, B:87:0x01ad, B:89:0x01bd, B:90:0x01c6, B:92:0x01d6, B:94:0x01de, B:95:0x0206, B:19:0x0040, B:79:0x0186, B:81:0x018a, B:22:0x0049, B:28:0x008a, B:30:0x0092, B:32:0x00a0, B:34:0x00a8, B:36:0x00af, B:38:0x00bd, B:41:0x00c3, B:44:0x00cb, B:45:0x00cf, B:47:0x00d4, B:49:0x00da, B:50:0x00eb, B:52:0x00f1, B:54:0x00ff, B:56:0x0105, B:58:0x010c, B:60:0x0112, B:62:0x0118, B:72:0x0130, B:75:0x0156, B:76:0x015a, B:96:0x020d, B:98:0x0211, B:100:0x0219, B:102:0x022d, B:103:0x0236, B:104:0x0245, B:25:0x0056), top: B:120:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:89:0x01bd A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:9:0x001f, B:109:0x0267, B:111:0x026f, B:112:0x0293, B:114:0x02a2, B:115:0x02a6, B:16:0x0033, B:85:0x01a5, B:87:0x01ad, B:89:0x01bd, B:90:0x01c6, B:92:0x01d6, B:94:0x01de, B:95:0x0206, B:19:0x0040, B:79:0x0186, B:81:0x018a, B:22:0x0049, B:28:0x008a, B:30:0x0092, B:32:0x00a0, B:34:0x00a8, B:36:0x00af, B:38:0x00bd, B:41:0x00c3, B:44:0x00cb, B:45:0x00cf, B:47:0x00d4, B:49:0x00da, B:50:0x00eb, B:52:0x00f1, B:54:0x00ff, B:56:0x0105, B:58:0x010c, B:60:0x0112, B:62:0x0118, B:72:0x0130, B:75:0x0156, B:76:0x015a, B:96:0x020d, B:98:0x0211, B:100:0x0219, B:102:0x022d, B:103:0x0236, B:104:0x0245, B:25:0x0056), top: B:120:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:94:0x01de A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:9:0x001f, B:109:0x0267, B:111:0x026f, B:112:0x0293, B:114:0x02a2, B:115:0x02a6, B:16:0x0033, B:85:0x01a5, B:87:0x01ad, B:89:0x01bd, B:90:0x01c6, B:92:0x01d6, B:94:0x01de, B:95:0x0206, B:19:0x0040, B:79:0x0186, B:81:0x018a, B:22:0x0049, B:28:0x008a, B:30:0x0092, B:32:0x00a0, B:34:0x00a8, B:36:0x00af, B:38:0x00bd, B:41:0x00c3, B:44:0x00cb, B:45:0x00cf, B:47:0x00d4, B:49:0x00da, B:50:0x00eb, B:52:0x00f1, B:54:0x00ff, B:56:0x0105, B:58:0x010c, B:60:0x0112, B:62:0x0118, B:72:0x0130, B:75:0x0156, B:76:0x015a, B:96:0x020d, B:98:0x0211, B:100:0x0219, B:102:0x022d, B:103:0x0236, B:104:0x0245, B:25:0x0056), top: B:120:0x0011 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            QLaNltKD qLaNltKD;
            Object objEszJ2B0a;
            p597th.AAnYcst aAnYcst;
            p597th.AAnYcst aAnYcst2;
            final UserTagsSummaryData response;
            List listEmptyList;
            List listPlus;
            List<UserTagSummary> userTagsSummary;
            Double doubleOrNull;
            Double doubleOrNull2;
            ItX6BnZf itX6BnZf;
            p020ah.LNd998w.C0274LNd998w c0274LNd998wM8rcW6;
            List list;
            String str;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    qLaNltKD = (QLaNltKD) this.L$0;
                    p232hh.MY3jR mY3jR = UserTagSummaryViewModel.this.tagSummaryRepository;
                    String str3 = this.$selectedMonth.zDWsfFRp() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + this.$selectedMonth.osx7Pl0E();
                    PaginationParams paginationParams = this.$paginationParams;
                    this.L$0 = qLaNltKD;
                    this.label = 1;
                    objEszJ2B0a = mY3jR.eszJ2B0a(str3, paginationParams, this);
                    if (objEszJ2B0a == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i10 != 1) {
                    if (i10 == 2) {
                        listPlus = (List) this.L$1;
                        response = (UserTagsSummaryData) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        if (this.$isFirstPage) {
                            itX6BnZf = UserTagSummaryViewModel.this._tagSummaryState;
                            c0274LNd998wM8rcW6 = UserTagSummaryViewModel.this.m8rcW6(response);
                            this.L$0 = listPlus;
                            this.L$1 = null;
                            this.label = 3;
                            if (itX6BnZf.emit(c0274LNd998wM8rcW6, this) != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            list = listPlus;
                        }
                        str = UserTagSummaryViewModel.this.labelTagLoaded;
                        if (str != null) {
                            UserTagSummaryViewModel userTagSummaryViewModel = UserTagSummaryViewModel.this;
                            userTagSummaryViewModel.kwniG(p050bh.MY3jR.eszJ2B0a.aXYSYCVY(), CollectionsKt.arrayListOf(str, String.valueOf(listPlus.size()), String.valueOf(userTagSummaryViewModel.dQccS3() + 1), userTagSummaryViewModel.source));
                        }
                        UserTagSummaryViewModel.this.labelTagLoaded = null;
                        return Unit.INSTANCE;
                    }
                    if (i10 != 3) {
                        if (i10 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        aAnYcst2 = (p597th.AAnYcst) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        aAnYcst = aAnYcst2;
                        if (UserTagSummaryViewModel.this.labelTagLoaded != null) {
                            UserTagSummaryViewModel userTagSummaryViewModel2 = UserTagSummaryViewModel.this;
                            p050bh.MY3jR mY3jR2 = p050bh.MY3jR.eszJ2B0a;
                            userTagSummaryViewModel2.kwniG(mY3jR2.aXYSYCVY(), CollectionsKt.arrayListOf(mY3jR2.osx7Pl0E(), "", String.valueOf(userTagSummaryViewModel2.dQccS3() + 1), userTagSummaryViewModel2.source));
                        }
                        UserTagSummaryViewModel.this.labelTagLoaded = null;
                        UserTagSummaryViewModel userTagSummaryViewModel3 = UserTagSummaryViewModel.this;
                        PaginationParams paginationParams2 = this.$paginationParams;
                        p597th.MY3jR mY3jRAXYSYCVY = aAnYcst.aXYSYCVY();
                        userTagSummaryViewModel3.kYt7w(paginationParams2, mY3jRAXYSYCVY != null ? mY3jRAXYSYCVY.aXYSYCVY() : null);
                        return Unit.INSTANCE;
                    }
                    list = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    str2 = UserTagSummaryViewModel.this.labelTagLoaded;
                    if (str2 != null) {
                        UserTagSummaryViewModel userTagSummaryViewModel4 = UserTagSummaryViewModel.this;
                        userTagSummaryViewModel4.kwniG(p050bh.MY3jR.eszJ2B0a.uYRSwDm(), CollectionsKt.arrayListOf(str2, "", this.$selectedMonth.eszJ2B0a() ? String.valueOf(userTagSummaryViewModel4.dQccS3() + 1) : "old", userTagSummaryViewModel4.source));
                    }
                    listPlus = list;
                    str = UserTagSummaryViewModel.this.labelTagLoaded;
                    if (str != null) {
                        UserTagSummaryViewModel userTagSummaryViewModel5 = UserTagSummaryViewModel.this;
                        userTagSummaryViewModel5.kwniG(p050bh.MY3jR.eszJ2B0a.aXYSYCVY(), CollectionsKt.arrayListOf(str, String.valueOf(listPlus.size()), String.valueOf(userTagSummaryViewModel5.dQccS3() + 1), userTagSummaryViewModel5.source));
                    }
                    UserTagSummaryViewModel.this.labelTagLoaded = null;
                    return Unit.INSTANCE;
                }
                qLaNltKD = (QLaNltKD) this.L$0;
                ResultKt.throwOnFailure(obj);
                objEszJ2B0a = obj;
                aAnYcst = (p597th.AAnYcst) objEszJ2B0a;
                if (YcaGN.rjljd6i(qLaNltKD)) {
                    if (MY3jR.eszJ2B0a[aAnYcst.eLbhX59K().ordinal()] == 1) {
                        UserTagSummaryResponse userTagSummaryResponse = (UserTagSummaryResponse) aAnYcst.eszJ2B0a();
                        response = userTagSummaryResponse != null ? userTagSummaryResponse.getResponse() : null;
                        Object value = UserTagSummaryViewModel.this._tagsListState.getValue();
                        net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.C1744LNd998w c1744LNd998w = value instanceof net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.C1744LNd998w ? (net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.C1744LNd998w) value : null;
                        List listZDWsfFRp = c1744LNd998w != null ? c1744LNd998w.zDWsfFRp() : null;
                        if (listZDWsfFRp == null) {
                            listZDWsfFRp = CollectionsKt.emptyList();
                        }
                        List list2 = listZDWsfFRp;
                        if (response == null || (userTagsSummary = response.getUserTagsSummary()) == null) {
                            listEmptyList = null;
                        } else {
                            List<UserTagSummary> list3 = userTagsSummary;
                            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                            for (UserTagSummary userTagSummary : list3) {
                                String spentAmt = userTagSummary.getSpentAmt();
                                double dDoubleValue = (spentAmt == null || (doubleOrNull2 = StringsKt.toDoubleOrNull(spentAmt)) == null) ? 0.0d : doubleOrNull2.doubleValue();
                                String receivedAmt = userTagSummary.getReceivedAmt();
                                double dDoubleValue2 = (receivedAmt == null || (doubleOrNull = StringsKt.toDoubleOrNull(receivedAmt)) == null) ? 0.0d : doubleOrNull.doubleValue();
                                boolean z10 = dDoubleValue <= 0.0d && dDoubleValue2 > 0.0d;
                                if (z10) {
                                    dDoubleValue = dDoubleValue2;
                                }
                                listEmptyList.add(new net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.RFQ3AA8(userTagSummary.getTag(), userTagSummary.getSpentTxnCount() + userTagSummary.getReceivedTxnCount(), Boxing.boxDouble(dDoubleValue), z10, null, 16, null));
                            }
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        listPlus = CollectionsKt.plus((Collection) list2, (Iterable) listEmptyList);
                        ItX6BnZf itX6BnZf2 = UserTagSummaryViewModel.this._tagsListState;
                        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstEszJ2B0a = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(listPlus);
                        final UserTagSummaryViewModel userTagSummaryViewModel6 = UserTagSummaryViewModel.this;
                        net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.C1744LNd998w c1744LNd998w2 = new net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.C1744LNd998w(aAnYcstEszJ2B0a, false, new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UserTagSummaryViewModel.RFQ3AA8.invokeSuspend$lambda$1(userTagSummaryViewModel6, response);
                            }
                        });
                        this.L$0 = response;
                        this.L$1 = listPlus;
                        this.label = 2;
                        if (itX6BnZf2.emit(c1744LNd998w2, this) != coroutine_suspended) {
                            if (this.$isFirstPage) {
                                itX6BnZf = UserTagSummaryViewModel.this._tagSummaryState;
                                c0274LNd998wM8rcW6 = UserTagSummaryViewModel.this.m8rcW6(response);
                                this.L$0 = listPlus;
                                this.L$1 = null;
                                this.label = 3;
                                if (itX6BnZf.emit(c0274LNd998wM8rcW6, this) != coroutine_suspended) {
                                    list = listPlus;
                                    str2 = UserTagSummaryViewModel.this.labelTagLoaded;
                                    if (str2 != null) {
                                        UserTagSummaryViewModel userTagSummaryViewModel7 = UserTagSummaryViewModel.this;
                                        userTagSummaryViewModel7.kwniG(p050bh.MY3jR.eszJ2B0a.uYRSwDm(), CollectionsKt.arrayListOf(str2, "", this.$selectedMonth.eszJ2B0a() ? String.valueOf(userTagSummaryViewModel7.dQccS3() + 1) : "old", userTagSummaryViewModel7.source));
                                    }
                                    listPlus = list;
                                }
                            }
                            str = UserTagSummaryViewModel.this.labelTagLoaded;
                            if (str != null) {
                                UserTagSummaryViewModel userTagSummaryViewModel8 = UserTagSummaryViewModel.this;
                                userTagSummaryViewModel8.kwniG(p050bh.MY3jR.eszJ2B0a.aXYSYCVY(), CollectionsKt.arrayListOf(str, String.valueOf(listPlus.size()), String.valueOf(userTagSummaryViewModel8.dQccS3() + 1), userTagSummaryViewModel8.source));
                            }
                            UserTagSummaryViewModel.this.labelTagLoaded = null;
                        }
                    } else {
                        if (this.$isFirstPage) {
                            if (UserTagSummaryViewModel.this.labelTagLoaded != null) {
                                UserTagSummaryViewModel userTagSummaryViewModel9 = UserTagSummaryViewModel.this;
                                ah.AAnYcst.MY3jR mY3jR3 = this.$selectedMonth;
                                p050bh.MY3jR mY3jR4 = p050bh.MY3jR.eszJ2B0a;
                                userTagSummaryViewModel9.kwniG(mY3jR4.uYRSwDm(), CollectionsKt.arrayListOf(mY3jR4.osx7Pl0E(), "", mY3jR3.eszJ2B0a() ? String.valueOf(userTagSummaryViewModel9.dQccS3() + 1) : "old", userTagSummaryViewModel9.source));
                            }
                            ItX6BnZf itX6BnZf3 = UserTagSummaryViewModel.this._tagSummaryState;
                            p020ah.LNd998w.C0274LNd998w c0274LNd998w = new p020ah.LNd998w.C0274LNd998w(net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(CollectionsKt.emptyList()), null, 2, null);
                            this.L$0 = aAnYcst;
                            this.label = 4;
                            if (itX6BnZf3.emit(c0274LNd998w, this) != coroutine_suspended) {
                                aAnYcst2 = aAnYcst;
                                aAnYcst = aAnYcst2;
                            }
                        }
                        if (UserTagSummaryViewModel.this.labelTagLoaded != null) {
                            UserTagSummaryViewModel userTagSummaryViewModel10 = UserTagSummaryViewModel.this;
                            p050bh.MY3jR mY3jR5 = p050bh.MY3jR.eszJ2B0a;
                            userTagSummaryViewModel10.kwniG(mY3jR5.aXYSYCVY(), CollectionsKt.arrayListOf(mY3jR5.osx7Pl0E(), "", String.valueOf(userTagSummaryViewModel10.dQccS3() + 1), userTagSummaryViewModel10.source));
                        }
                        UserTagSummaryViewModel.this.labelTagLoaded = null;
                        UserTagSummaryViewModel userTagSummaryViewModel11 = UserTagSummaryViewModel.this;
                        PaginationParams paginationParams3 = this.$paginationParams;
                        p597th.MY3jR mY3jRAXYSYCVY2 = aAnYcst.aXYSYCVY();
                        userTagSummaryViewModel11.kYt7w(paginationParams3, mY3jRAXYSYCVY2 != null ? mY3jRAXYSYCVY2.aXYSYCVY() : null);
                    }
                    return coroutine_suspended;
                }
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        int label;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(UserTagSummaryViewModel userTagSummaryViewModel) {
            ah.AAnYcst.MY3jR mY3jRVtWRdB6 = userTagSummaryViewModel.vtWRdB6(0);
            if (mY3jRVtWRdB6 != null) {
                userTagSummaryViewModel.nTsRtF9(mY3jRVtWRdB6);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserTagSummaryViewModel.this.new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = UserTagSummaryViewModel.this._tagsListState;
                final UserTagSummaryViewModel userTagSummaryViewModel = UserTagSummaryViewModel.this;
                net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.RFQ3AA8 rfq3aa8 = new net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.RFQ3AA8(new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.GU39Hcg
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UserTagSummaryViewModel.W7Cnq5.invokeSuspend$lambda$1(userTagSummaryViewModel);
                    }
                });
                this.label = 1;
                if (itX6BnZf.emit(rfq3aa8, this) == coroutine_suspended) {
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
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(ah.AAnYcst.MY3jR mY3jR) {
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserTagSummaryViewModel.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = UserTagSummaryViewModel.this._monthListState;
                ah.MY3jR.AAnYcst aAnYcst = new ah.MY3jR.AAnYcst(net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(CollectionsKt.emptyList()), null, new Function1() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UserTagSummaryViewModel.XbU7b.invokeSuspend$lambda$0((ah.AAnYcst.MY3jR) obj2);
                    }
                });
                this.label = 1;
                if (itX6BnZf.emit(aAnYcst, this) == coroutine_suspended) {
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

    public UserTagSummaryViewModel(net.one97.paytm.passbook.consolidatedtags.domain.usecase.MY3jR monthListUseCase, p232hh.MY3jR tagSummaryRepository) {
        Intrinsics.checkNotNullParameter(monthListUseCase, "monthListUseCase");
        Intrinsics.checkNotNullParameter(tagSummaryRepository, "tagSummaryRepository");
        this.monthListUseCase = monthListUseCase;
        this.tagSummaryRepository = tagSummaryRepository;
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(p020ah.MY3jR.C0275MY3jR.eszJ2B0a);
        this._monthListState = itX6BnZfEszJ2B0a;
        this.monthListState = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(ah.LNd998w.AAnYcst.eszJ2B0a);
        this._tagSummaryState = itX6BnZfEszJ2B0a2;
        this.tagSummaryState = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a2);
        ItX6BnZf itX6BnZfEszJ2B0a3 = FsJiNjAN.eszJ2B0a(net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.AAnYcst.eszJ2B0a);
        this._tagsListState = itX6BnZfEszJ2B0a3;
        this.tagListState = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a3);
        ItX6BnZf itX6BnZfEszJ2B0a4 = FsJiNjAN.eszJ2B0a(Boolean.FALSE);
        this._ssoTokenError = itX6BnZfEszJ2B0a4;
        this.ssoTokenError = itX6BnZfEszJ2B0a4;
        ItX6BnZf itX6BnZfEszJ2B0a5 = FsJiNjAN.eszJ2B0a(null);
        this._pulseEvents = itX6BnZfEszJ2B0a5;
        this.pulseEvents = itX6BnZfEszJ2B0a5;
        this.source = "";
    }

    /* JADX INFO: renamed from: aaT6EaG, reason: from getter */
    public final CWlPQz9u getTagListState() {
        return this.tagListState;
    }

    /* JADX INFO: renamed from: cS1hSU, reason: from getter */
    public final CWlPQz9u getTagSummaryState() {
        return this.tagSummaryState;
    }

    public final int dQccS3() {
        Object value = this._monthListState.getValue();
        ah.MY3jR.AAnYcst aAnYcst = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
        if (aAnYcst == null) {
            return -1;
        }
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstELbhX59K = aAnYcst.eLbhX59K();
        ArrayList arrayList = new ArrayList();
        for (Object obj : aAnYcstELbhX59K) {
            if (obj instanceof ah.AAnYcst.MY3jR) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.indexOf((List<? extends ah.AAnYcst.MY3jR>) arrayList, aAnYcst.ivfTYNl());
    }

    public final void eGN7m5(PaginationParams paginationParams) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new HicDZW(paginationParams, this, null), 3, null);
    }

    public final void gUh8W() {
        String str = this.labelTagLoaded;
        if (str != null) {
            kwniG(p050bh.MY3jR.eszJ2B0a.aXYSYCVY(), CollectionsKt.arrayListOf(str, "0", "old", this.source));
        }
        this.labelTagLoaded = null;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new W7Cnq5(null), 3, null);
    }

    public final void hOufK(long monthTime, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        lLajV96G(monthTime);
    }

    public final void kYt7w(PaginationParams paginationParams, NetworkCustomError error) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new GU39Hcg(error, this, paginationParams, null), 3, null);
    }

    public final void kwniG(String action, ArrayList labels) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new JQAVH(action, labels, null), 3, null);
    }

    public final void lAA5v0F(ah.AAnYcst.MY3jR selectedMonth, PaginationParams paginationParams) {
        if (selectedMonth == null) {
            kYt7w(paginationParams, new NetworkCustomError());
            return;
        }
        if (!selectedMonth.eszJ2B0a()) {
            gUh8W();
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(paginationParams.getPageNo(), "1");
        if (zAreEqual) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new AAnYcst(null), 3, null);
        }
        IDClkQ0 iDClkQ0 = this.userTagSummaryJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.userTagSummaryJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new RFQ3AA8(selectedMonth, paginationParams, zAreEqual, null), 3, null);
    }

    public final void lJEvO(String monthString, boolean isTagUpdated) {
        Object value = this.monthListState.getValue();
        Object obj = null;
        ah.MY3jR.AAnYcst aAnYcst = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
        if (aAnYcst != null) {
            net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstELbhX59K = aAnYcst.eLbhX59K();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : aAnYcstELbhX59K) {
                if (obj2 instanceof ah.AAnYcst.MY3jR) {
                    arrayList.add(obj2);
                }
            }
            for (Object obj3 : arrayList) {
                ah.AAnYcst.MY3jR mY3jR = (ah.AAnYcst.MY3jR) obj3;
                if (Intrinsics.areEqual(mY3jR.zDWsfFRp() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + mY3jR.osx7Pl0E(), monthString)) {
                    obj = obj3;
                    break;
                }
            }
            ah.AAnYcst.MY3jR mY3jRIvfTYNl = (ah.AAnYcst.MY3jR) obj;
            if (mY3jRIvfTYNl == null) {
                mY3jRIvfTYNl = aAnYcst.ivfTYNl();
            }
            if (mY3jRIvfTYNl != null) {
                if (!Intrinsics.areEqual(mY3jRIvfTYNl, aAnYcst.ivfTYNl()) || isTagUpdated) {
                    nTsRtF9(mY3jRIvfTYNl);
                }
            }
        }
    }

    public final void lLajV96G(long monthTime) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new LNd998w(monthTime, null), 3, null);
    }

    /* JADX INFO: renamed from: lRish, reason: from getter */
    public final CWlPQz9u getMonthListState() {
        return this.monthListState;
    }

    public final p020ah.LNd998w.C0274LNd998w m8rcW6(UserTagsSummaryData data) {
        UserTagAmountSummary userTagAmountSummary;
        if (data == null || (userTagAmountSummary = data.getUserTagAmountSummary()) == null) {
            return new p020ah.LNd998w.C0274LNd998w(net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(CollectionsKt.emptyList()), null, 2, null);
        }
        Double totalSpentAmt = userTagAmountSummary.getTotalSpentAmt();
        double dDoubleValue = totalSpentAmt != null ? totalSpentAmt.doubleValue() : 0.0d;
        Double totalReceivedAmt = userTagAmountSummary.getTotalReceivedAmt();
        double dDoubleValue2 = totalReceivedAmt != null ? totalReceivedAmt.doubleValue() : 0.0d;
        Integer totalSpentCount = userTagAmountSummary.getTotalSpentCount();
        int iIntValue = totalSpentCount != null ? totalSpentCount.intValue() : 0;
        Integer totalReceivedCount = userTagAmountSummary.getTotalReceivedCount();
        int iIntValue2 = totalReceivedCount != null ? totalReceivedCount.intValue() : 0;
        net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
        int i10 = net.one97.paytm.passbook.Gyx10a.pb_money_spent_summary;
        int i11 = net.one97.paytm.passbook.Bv3FS.textNeutralStrong;
        Mg.VVpVRy vVpVRy = new Mg.VVpVRy(null, i10, i11, dDoubleValue, iIntValue, null, 33, null);
        int i12 = net.one97.paytm.passbook.Gyx10a.pb_money_received_summary;
        if (dDoubleValue2 > 0.0d) {
            i11 = net.one97.paytm.passbook.Bv3FS.textPositiveStrong;
        }
        return new p020ah.LNd998w.C0274LNd998w(mY3jR.eszJ2B0a(CollectionsKt.listOf((Object[]) new Mg.VVpVRy[]{vVpVRy, new Mg.VVpVRy(null, i12, i11, dDoubleValue2, iIntValue2, null, 33, null)})), Integer.valueOf(net.one97.paytm.passbook.Gyx10a.pb_spend_summary_note));
    }

    public final void nTsRtF9(ah.AAnYcst.MY3jR month) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new N1vNRFSd(month, null), 3, null);
    }

    /* JADX INFO: renamed from: rGuJugJ, reason: from getter */
    public final CWlPQz9u getSsoTokenError() {
        return this.ssoTokenError;
    }

    public final void rJZoEBN() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new XbU7b(null), 3, null);
    }

    /* JADX INFO: renamed from: rOicYIrx, reason: from getter */
    public final CWlPQz9u getPulseEvents() {
        return this.pulseEvents;
    }

    public final ah.AAnYcst.MY3jR vtWRdB6(int index) {
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstELbhX59K;
        Object value = this._monthListState.getValue();
        ah.MY3jR.AAnYcst aAnYcst = value instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) value : null;
        if (aAnYcst == null || (aAnYcstELbhX59K = aAnYcst.eLbhX59K()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : aAnYcstELbhX59K) {
            if (obj instanceof ah.AAnYcst.MY3jR) {
                arrayList.add(obj);
            }
        }
        return (ah.AAnYcst.MY3jR) CollectionsKt.getOrNull(arrayList, index);
    }

    public final void xaBTL6e(PaginationParams paginationParams) {
        if (paginationParams == null) {
            return;
        }
        Object value = this.tagListState.getValue();
        net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.C1744LNd998w c1744LNd998w = value instanceof net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.C1744LNd998w ? (net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w.C1744LNd998w) value : null;
        if (c1744LNd998w == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new MY3jR(c1744LNd998w, paginationParams, null), 3, null);
    }
}
