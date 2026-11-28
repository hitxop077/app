package com.paytm.android.pd.tomobilenew.viewmodels;

import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDContactStore;", "Landroidx/lifecycle/Q5YIo;", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "utility", "Lcom/paytm/android/pd/tomobile/managers/contacts/AAnYcst;", "contactManager", "Lkotlinx/coroutines/UjGBKKw;", "ioDispatcher", "<init>", "(Lcom/paytm/android/pd/common/manager/utility/MY3jR;Lcom/paytm/android/pd/tomobile/managers/contacts/AAnYcst;Lkotlinx/coroutines/UjGBKKw;)V", "", "pRC4y", "()V", "mdZSo", "njNibPNp", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "vo5p9AUA", "Lcom/paytm/android/pd/tomobile/managers/contacts/AAnYcst;", "gmzPK", "Lkotlinx/coroutines/UjGBKKw;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lcom/paytm/android/pd/tomobilenew/viewmodels/AAnYcst;", "zYD7SXW6", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_stateFlow", "Lkotlinx/coroutines/flow/CWlPQz9u;", "xINpNt2d", "Lkotlinx/coroutines/flow/CWlPQz9u;", "wsnPLH", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "contactFlow", "Lkotlinx/coroutines/IDClkQ0;", "fdmP9GD", "Lkotlinx/coroutines/IDClkQ0;", "job", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPDContactStore extends Q5YIo {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public IDClkQ0 job;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final UjGBKKw ioDispatcher;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final com.paytm.android.pd.common.manager.utility.MY3jR utility;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final com.paytm.android.pd.tomobile.managers.contacts.AAnYcst contactManager;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final CWlPQz9u contactFlow;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final ItX6BnZf _stateFlow;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.viewmodels.VPDContactStore$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1150MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VPDContactStore this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1150MY3jR(VPDContactStore vPDContactStore, Continuation<? super C1150MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPDContactStore;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1150MY3jR c1150MY3jR = new C1150MY3jR(this.this$0, continuation);
                c1150MY3jR.L$0 = obj;
                return c1150MY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object value;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                List list = (List) this.L$0;
                ItX6BnZf itX6BnZf = this.this$0._stateFlow;
                do {
                    value = itX6BnZf.getValue();
                } while (!itX6BnZf.compareAndSet(value, ((AAnYcst) value).eszJ2B0a(list)));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(List<? extends IJRDataModel> list, Continuation<? super Unit> continuation) {
                return ((C1150MY3jR) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDContactStore.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a = com.paytm.android.pd.tomobile.managers.contacts.AAnYcst.MY3jR.eszJ2B0a(VPDContactStore.this.contactManager, null, 1, null);
                C1150MY3jR c1150MY3jR = new C1150MY3jR(VPDContactStore.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(hicDZWEszJ2B0a, c1150MY3jR, this) == coroutine_suspended) {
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

    public VPDContactStore(com.paytm.android.pd.common.manager.utility.MY3jR utility, com.paytm.android.pd.tomobile.managers.contacts.AAnYcst contactManager, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(contactManager, "contactManager");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.utility = utility;
        this.contactManager = contactManager;
        this.ioDispatcher = ioDispatcher;
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(new AAnYcst(CollectionsKt.emptyList()));
        this._stateFlow = itX6BnZfEszJ2B0a;
        this.contactFlow = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        if (utility.rjljd6i()) {
            mdZSo();
        }
    }

    public final void mdZSo() {
        IDClkQ0 iDClkQ0 = this.job;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.job = kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), this.ioDispatcher, null, new MY3jR(null), 2, null);
    }

    public final void pRC4y() {
        if (((AAnYcst) this._stateFlow.getValue()).aXYSYCVY().isEmpty()) {
            mdZSo();
        }
    }

    /* JADX INFO: renamed from: wsnPLH, reason: from getter */
    public final CWlPQz9u getContactFlow() {
        return this.contactFlow;
    }
}
