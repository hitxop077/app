package com.paytm.android.chat.viewmodels;

import com.paytm.android.chat.base.VPCBaseViewModelV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u000fJ\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0013J\u001f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0019*\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010)¨\u0006/"}, d2 = {"Lcom/paytm/android/chat/viewmodels/VPCContactsSearchVM;", "Lcom/paytm/android/chat/base/VPCBaseViewModelV2;", "LY2/HicDZW;", "Lcom/paytm/android/chat/contact/GU39Hcg;", "contactsManager", "Lcom/paytm/android/chat/AAnYcst;", "communicator", "Lkotlinx/coroutines/UjGBKKw;", "defaultDispatcher", "<init>", "(Lcom/paytm/android/chat/contact/GU39Hcg;Lcom/paytm/android/chat/AAnYcst;Lkotlinx/coroutines/UjGBKKw;)V", "", ViewHolderFactory.TYPE_TEXT_HEADER, "", "bbHLTg0", "(Ljava/lang/String;)V", p497q7.SFMiYa.INTENT_QUERY, "xaBTL6e", "mO2eijT", "()V", "", "show", "lRish", "(Z)V", "fxjjp3L", "", "Lcom/paytm/android/chat/contact/XbU7b;", "Lcom/paytm/android/chat/contact/N1vNRFSd;", "t6NhO2", "(Ljava/util/List;)Ljava/util/List;", "zYD7SXW6", "Lcom/paytm/android/chat/contact/GU39Hcg;", "znIff", "()Lcom/paytm/android/chat/contact/GU39Hcg;", "xINpNt2d", "Lkotlinx/coroutines/UjGBKKw;", "fdmP9GD", "Ljava/util/List;", "allContacts", "Lkotlinx/coroutines/IDClkQ0;", "vskcqLTQ", "Lkotlinx/coroutines/IDClkQ0;", "searchJob", "pz7TsV", "findPositionJob", "dNE3s", "loadContactsJob", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPCContactsSearchVM extends VPCBaseViewModelV2<Y2.HicDZW> {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 loadContactsJob;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public List allContacts;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 findPositionJob;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 searchJob;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final kotlinx.coroutines.UjGBKKw defaultDispatcher;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final com.paytm.android.chat.contact.GU39Hcg contactsManager;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCContactsSearchVM$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1057AAnYcst implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
            public final /* synthetic */ VPCContactsSearchVM vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCContactsSearchVM$AAnYcst$AAnYcst$MY3jR */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
                public final /* synthetic */ VPCContactsSearchVM vo5p9AUA;

                /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCContactsSearchVM$AAnYcst$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1058MY3jR extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public C1058MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, VPCContactsSearchVM vPCContactsSearchVM) {
                    this.njNibPNp = jqavh;
                    this.vo5p9AUA = vPCContactsSearchVM;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1058MY3jR c1058MY3jR;
                    if (continuation instanceof C1058MY3jR) {
                        c1058MY3jR = (C1058MY3jR) continuation;
                        int i10 = c1058MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1058MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1058MY3jR = new C1058MY3jR(continuation);
                        }
                    } else {
                        c1058MY3jR = new C1058MY3jR(continuation);
                    }
                    Object obj2 = c1058MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1058MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        VPCContactsSearchVM vPCContactsSearchVM = this.vo5p9AUA;
                        ArrayList arrayListAXYSYCVY = ((com.paytm.android.chat.contact.W7Cnq5) obj).aXYSYCVY();
                        Intrinsics.checkNotNullExpressionValue(arrayListAXYSYCVY, "getContactItemModels(...)");
                        List listT6NhO2 = vPCContactsSearchVM.t6NhO2(arrayListAXYSYCVY);
                        c1058MY3jR.label = 1;
                        if (jqavh.emit(listT6NhO2, c1058MY3jR) == coroutine_suspended) {
                            return coroutine_suspended;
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

            public C1057AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW, VPCContactsSearchVM vPCContactsSearchVM) {
                this.njNibPNp = hicDZW;
                this.vo5p9AUA = vPCContactsSearchVM;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPCContactsSearchVM njNibPNp;

            public MY3jR(VPCContactsSearchVM vPCContactsSearchVM) {
                this.njNibPNp = vPCContactsSearchVM;
            }

            public static final Y2.HicDZW osx7Pl0E(List list, Y2.HicDZW it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return Y2.HicDZW.aXYSYCVY(it2, false, 0, list, null, false, 26, null);
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
            public final Object emit(final List list, Continuation continuation) {
                this.njNibPNp.allContacts = list;
                this.njNibPNp.pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.ANa7XE
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VPCContactsSearchVM.AAnYcst.MY3jR.osx7Pl0E(list, (Y2.HicDZW) obj);
                    }
                });
                return Unit.INSTANCE;
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCContactsSearchVM.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                C1057AAnYcst c1057AAnYcst = new C1057AAnYcst(VPCContactsSearchVM.this.getContactsManager().aXYSYCVY(com.paytm.android.chat.contact.HicDZW.GET_DATA_WITH_HEADER), VPCContactsSearchVM.this);
                MY3jR mY3jR = new MY3jR(VPCContactsSearchVM.this);
                this.label = 1;
                if (c1057AAnYcst.collect(mY3jR, this) == coroutine_suspended) {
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $query;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$query = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.HicDZW invokeSuspend$lambda$1(List list, Y2.HicDZW hicDZW) {
            return Y2.HicDZW.aXYSYCVY(hicDZW, false, 0, list, null, false, 27, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCContactsSearchVM.this.new LNd998w(this.$query, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = VPCContactsSearchVM.this.allContacts;
            String str = this.$query;
            final ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                com.paytm.android.chat.contact.N1vNRFSd n1vNRFSd = (com.paytm.android.chat.contact.N1vNRFSd) obj2;
                if (n1vNRFSd instanceof com.paytm.android.chat.contact.N1vNRFSd.AAnYcst) {
                    String strEszJ2B0a = n1vNRFSd.eszJ2B0a();
                    String strELbhX59K = ((com.paytm.android.chat.contact.N1vNRFSd.AAnYcst) n1vNRFSd).eLbhX59K();
                    if (!StringsKt.isBlank(strEszJ2B0a) && !StringsKt.isBlank(strELbhX59K) && (StringsKt.contains((CharSequence) strEszJ2B0a, (CharSequence) str, true) || StringsKt.contains((CharSequence) strELbhX59K, (CharSequence) str, true))) {
                        arrayList.add(obj2);
                    }
                }
            }
            VPCContactsSearchVM.this.pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.CpUzy
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return VPCContactsSearchVM.LNd998w.invokeSuspend$lambda$1(arrayList, (Y2.HicDZW) obj3);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $heading;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$heading = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.HicDZW invokeSuspend$lambda$1(int i10, Y2.HicDZW hicDZW) {
            return Y2.HicDZW.aXYSYCVY(hicDZW, false, i10, null, null, false, 29, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCContactsSearchVM.this.new MY3jR(this.$heading, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = VPCContactsSearchVM.this.allContacts;
            String str = this.$heading;
            Iterator it2 = list.iterator();
            final int i10 = 0;
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((com.paytm.android.chat.contact.N1vNRFSd) it2.next()).eszJ2B0a(), str)) {
                    VPCContactsSearchVM.this.pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.LzHtV
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VPCContactsSearchVM.MY3jR.invokeSuspend$lambda$1(i10, (Y2.HicDZW) obj2);
                        }
                    });
                    return Unit.INSTANCE;
                }
                i10++;
            }
            i10 = -1;
            VPCContactsSearchVM.this.pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.LzHtV
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VPCContactsSearchVM.MY3jR.invokeSuspend$lambda$1(i10, (Y2.HicDZW) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $query;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$query = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCContactsSearchVM.this.new RFQ3AA8(this.$query, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            VPCContactsSearchVM.this.xaBTL6e(this.$query);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPCContactsSearchVM(com.paytm.android.chat.contact.GU39Hcg contactsManager, com.paytm.android.chat.AAnYcst communicator, kotlinx.coroutines.UjGBKKw defaultDispatcher) {
        super(Y2.HicDZW.osx7Pl0E.eszJ2B0a(), communicator);
        Intrinsics.checkNotNullParameter(contactsManager, "contactsManager");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        this.contactsManager = contactsManager;
        this.defaultDispatcher = defaultDispatcher;
        this.allContacts = CollectionsKt.emptyList();
    }

    public static final Y2.HicDZW kHUok5hr(Y2.HicDZW it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.HicDZW.aXYSYCVY(it2, true, 0, null, null, false, 30, null);
    }

    public static final Y2.HicDZW lAA5v0F(String str, Y2.HicDZW it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.HicDZW.aXYSYCVY(it2, false, 0, null, str, false, 23, null);
    }

    public static final Y2.HicDZW lLajV96G(VPCContactsSearchVM vPCContactsSearchVM, Y2.HicDZW it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.HicDZW.aXYSYCVY(it2, false, 0, vPCContactsSearchVM.allContacts, null, false, 27, null);
    }

    public static final Y2.HicDZW vtWRdB6(boolean z10, Y2.HicDZW it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.HicDZW.aXYSYCVY(it2, false, 0, null, null, z10, 15, null);
    }

    public static final Y2.HicDZW zY0gbzI(VPCContactsSearchVM vPCContactsSearchVM, Y2.HicDZW it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.HicDZW.aXYSYCVY(it2, false, 0, vPCContactsSearchVM.allContacts, null, false, 26, null);
    }

    public final void bbHLTg0(String heading) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.findPositionJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.findPositionJob = q621agW(this.defaultDispatcher, new MY3jR(heading, null));
    }

    public final void fxjjp3L() {
        lRish(false);
        mO2eijT();
        String strZDWsfFRp = ((Y2.HicDZW) getState().getValue()).zDWsfFRp();
        if (StringsKt.isBlank(strZDWsfFRp)) {
            return;
        }
        q621agW(this.defaultDispatcher, new RFQ3AA8(strZDWsfFRp, null));
    }

    public final void lRish(final boolean show) {
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.FjjWA4N
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCContactsSearchVM.vtWRdB6(show, (Y2.HicDZW) obj);
            }
        });
    }

    public final void mO2eijT() {
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.Ctz0A
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCContactsSearchVM.kHUok5hr((Y2.HicDZW) obj);
            }
        });
        com.paytm.android.chat.contact.W7Cnq5 w7Cnq5EszJ2B0a = this.contactsManager.eszJ2B0a();
        ArrayList arrayListAXYSYCVY = w7Cnq5EszJ2B0a != null ? w7Cnq5EszJ2B0a.aXYSYCVY() : null;
        if (this.contactsManager.oZ7qYn() && arrayListAXYSYCVY != null && !arrayListAXYSYCVY.isEmpty()) {
            this.allContacts = t6NhO2(arrayListAXYSYCVY);
            pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.OhhnIqrf
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VPCContactsSearchVM.zY0gbzI(this.njNibPNp, (Y2.HicDZW) obj);
                }
            });
        } else {
            kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.loadContactsJob;
            if (iDClkQ0 != null) {
                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            this.loadContactsJob = q621agW(this.defaultDispatcher, new AAnYcst(null));
        }
    }

    public final List t6NhO2(List list) {
        com.paytm.android.chat.contact.N1vNRFSd aAnYcst;
        List<com.paytm.android.chat.contact.XbU7b> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (com.paytm.android.chat.contact.XbU7b xbU7b : list2) {
            if (xbU7b.ismIsHeading()) {
                String name = xbU7b.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                aAnYcst = new com.paytm.android.chat.contact.N1vNRFSd.MY3jR(name);
            } else {
                String name2 = xbU7b.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                String phnNo = xbU7b.getPhnNo();
                Intrinsics.checkNotNullExpressionValue(phnNo, "getPhnNo(...)");
                String photoUri = xbU7b.getPhotoUri();
                if (photoUri == null) {
                    photoUri = this.contactsManager.eLbhX59K(xbU7b.getFeatureJson());
                }
                aAnYcst = new com.paytm.android.chat.contact.N1vNRFSd.AAnYcst(name2, phnNo, photoUri);
            }
            arrayList.add(aAnYcst);
        }
        return arrayList;
    }

    public final void xaBTL6e(final String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.MCUSO
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCContactsSearchVM.lAA5v0F(query, (Y2.HicDZW) obj);
            }
        });
        if (query.length() == 0) {
            pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.HUwff
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VPCContactsSearchVM.lLajV96G(this.njNibPNp, (Y2.HicDZW) obj);
                }
            });
            return;
        }
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.searchJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.searchJob = q621agW(this.defaultDispatcher, new LNd998w(query, null));
    }

    /* JADX INFO: renamed from: znIff, reason: from getter */
    public final com.paytm.android.chat.contact.GU39Hcg getContactsManager() {
        return this.contactsManager;
    }
}
