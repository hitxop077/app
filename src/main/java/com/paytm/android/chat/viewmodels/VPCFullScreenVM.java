package com.paytm.android.chat.viewmodels;

import android.app.DownloadManager;
import com.paytm.android.chat.base.BaseViewModel;
import com.paytm.android.chat.base.VPCBaseViewModel;
import com.paytm.android.chat.data.models.messages.ChatMessageDataModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ+\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u000bJ\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u000bJ\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u000bJ\u0018\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010.\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/paytm/android/chat/viewmodels/VPCFullScreenVM;", "Lcom/paytm/android/chat/base/VPCBaseViewModel;", "LY2/H8UuVVi;", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "repository", "Lcom/paytm/android/chat/AAnYcst;", "chatCommunicator", "<init>", "(Lcom/paytm/android/chat/data/repository/RFQ3AA8;Lcom/paytm/android/chat/AAnYcst;)V", "", "pYrsb", "()V", "zY0gbzI", "Landroid/app/DownloadManager;", "dm", "", "Lcom/paytm/android/chat/data/models/messages/ChatMessageDataModel;", "messages", "", "downloadIfNeeded", "kHUok5hr", "(Landroid/app/DownloadManager;Ljava/util/List;Z)V", "lAA5v0F", "xaBTL6e", "fxjjp3L", "Lz2/MY3jR;", "status", "t6NhO2", "(Lz2/MY3jR;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fdmP9GD", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "", "vskcqLTQ", "Ljava/lang/String;", "getChannelUrl", "()Ljava/lang/String;", "lLajV96G", "(Ljava/lang/String;)V", "channelUrl", "Lw2/U080F;", "pz7TsV", "Lw2/U080F;", "getMChannel", "()Lw2/U080F;", "lRish", "(Lw2/U080F;)V", "mChannel", "", "Lcom/paytm/android/chat/utils/AXWzg4r;", "dNE3s", "Ljava/util/Set;", "downloadQueue", "LRa/AAnYcst;", "i2VlO", "LRa/AAnYcst;", "downloadCompositeDisposable", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPCFullScreenVM extends VPCBaseViewModel<Y2.H8UuVVi> {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Set downloadQueue;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.repository.RFQ3AA8 repository;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public Ra.AAnYcst downloadCompositeDisposable;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public p672w2.U080F mChannel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String channelUrl;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPCFullScreenVM.this.t6NhO2(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $url;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPCFullScreenVM njNibPNp;

            public AAnYcst(VPCFullScreenVM vPCFullScreenVM) {
                this.njNibPNp = vPCFullScreenVM;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List list, Continuation continuation) {
                List list2 = list;
                if (list2 != null && !list2.isEmpty()) {
                    this.njNibPNp.mdZSo(new Y2.H8UuVVi.LNd998w(list));
                    this.njNibPNp.mdZSo(new Y2.H8UuVVi.MY3jR(false, list));
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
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
                MY3jR mY3jR = new MY3jR(continuation);
                mY3jR.L$0 = th2;
                return mY3jR.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCFullScreenVM.this.new LNd998w(this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWDUI84 = kotlinx.coroutines.flow.Lx1jI.dUI84(VPCFullScreenVM.this.repository.rCZ0V(this.$url, -1), new MY3jR(null));
                AAnYcst aAnYcst = new AAnYcst(VPCFullScreenVM.this);
                this.label = 1;
                if (hicDZWDUI84.collect(aAnYcst, this) == coroutine_suspended) {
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
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $url;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCFullScreenVM.this.new MY3jR(this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VPCFullScreenVM vPCFullScreenVM;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    VPCFullScreenVM vPCFullScreenVM2 = VPCFullScreenVM.this;
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = vPCFullScreenVM2.repository;
                    String str = this.$url;
                    this.L$0 = vPCFullScreenVM2;
                    this.label = 1;
                    Object objR5PETn = rfq3aa8.r5PETn(str, this);
                    if (objR5PETn == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    vPCFullScreenVM = vPCFullScreenVM2;
                    obj = objR5PETn;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    vPCFullScreenVM = (VPCFullScreenVM) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                vPCFullScreenVM.lRish((p672w2.U080F) obj);
            } catch (Exception unused) {
                VPCFullScreenVM.this.mdZSo(Y2.H8UuVVi.RFQ3AA8.eszJ2B0a);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ DownloadManager $dm;
        final /* synthetic */ boolean $downloadIfNeeded;
        final /* synthetic */ List<ChatMessageDataModel> $messages;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        final /* synthetic */ VPCFullScreenVM this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPCFullScreenVM njNibPNp;

            public AAnYcst(VPCFullScreenVM vPCFullScreenVM) {
                this.njNibPNp = vPCFullScreenVM;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(p759z2.MY3jR mY3jR, Continuation continuation) {
                Object objT6NhO2 = this.njNibPNp.t6NhO2(mY3jR, continuation);
                return objT6NhO2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objT6NhO2 : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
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
                MY3jR mY3jR = new MY3jR(continuation);
                mY3jR.L$0 = th2;
                return mY3jR.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(List<? extends ChatMessageDataModel> list, VPCFullScreenVM vPCFullScreenVM, boolean z10, DownloadManager downloadManager, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$messages = list;
            this.this$0 = vPCFullScreenVM;
            this.$downloadIfNeeded = z10;
            this.$dm = downloadManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$messages, this.this$0, this.$downloadIfNeeded, this.$dm, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VPCFullScreenVM vPCFullScreenVM;
            DownloadManager downloadManager;
            Iterator it2;
            boolean z10;
            String str;
            com.paytm.android.chat.utils.AXWzg4r.MY3jR mY3jR;
            com.paytm.android.chat.utils.AXWzg4r aXWzg4r;
            kotlinx.coroutines.flow.HicDZW hicDZWDUI84;
            com.paytm.android.chat.utils.AXWzg4r.MY3jR mY3jR2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!this.$messages.isEmpty()) {
                        List<ChatMessageDataModel> list = this.$messages;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            ChatMessageDataModel chatMessageDataModel = (ChatMessageDataModel) obj2;
                            if (StringsKt.equals("file", chatMessageDataModel.messageType, true) && chatMessageDataModel.localFileUri == null && (str = chatMessageDataModel.fileUrl) != null && !StringsKt.isBlank(str)) {
                                arrayList.add(obj2);
                            }
                        }
                        boolean z11 = this.$downloadIfNeeded;
                        DownloadManager downloadManager2 = this.$dm;
                        vPCFullScreenVM = this.this$0;
                        downloadManager = downloadManager2;
                        it2 = arrayList.iterator();
                        z10 = z11;
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = this.Z$0;
                it2 = (Iterator) this.L$2;
                vPCFullScreenVM = (VPCFullScreenVM) this.L$1;
                downloadManager = (DownloadManager) this.L$0;
                ResultKt.throwOnFailure(obj);
                loop0: while (true) {
                    VPCFullScreenVM vPCFullScreenVM2 = vPCFullScreenVM;
                    while (true) {
                        if (!it2.hasNext()) {
                            this.this$0.downloadQueue.size();
                            break loop0;
                        }
                        ChatMessageDataModel chatMessageDataModel2 = (ChatMessageDataModel) it2.next();
                        if (z10 || chatMessageDataModel2.fileDownloadManagerId != null) {
                            String str2 = chatMessageDataModel2.customType;
                            if (str2 == null) {
                                mY3jR = null;
                            } else {
                                int iHashCode = str2.hashCode();
                                if (iHashCode != 2189724) {
                                    if (iHashCode != 63613878) {
                                        if (iHashCode == 70760763 && str2.equals(SFConstants.IMAGE)) {
                                            mY3jR2 = com.paytm.android.chat.utils.AXWzg4r.MY3jR.IMAGE;
                                            mY3jR = mY3jR2;
                                        } else {
                                            mY3jR = null;
                                        }
                                    } else if (str2.equals("Audio")) {
                                        mY3jR2 = com.paytm.android.chat.utils.AXWzg4r.MY3jR.AUDIO;
                                        mY3jR = mY3jR2;
                                    } else {
                                        mY3jR = null;
                                    }
                                } else if (str2.equals("File")) {
                                    mY3jR2 = com.paytm.android.chat.utils.AXWzg4r.MY3jR.FILE;
                                    mY3jR = mY3jR2;
                                } else {
                                    mY3jR = null;
                                }
                            }
                            if (mY3jR != null) {
                                String messageId = chatMessageDataModel2.messageId;
                                Intrinsics.checkNotNullExpressionValue(messageId, "messageId");
                                String fileUrl = chatMessageDataModel2.fileUrl;
                                Intrinsics.checkNotNullExpressionValue(fileUrl, "fileUrl");
                                String fileName = chatMessageDataModel2.fileName;
                                Intrinsics.checkNotNullExpressionValue(fileName, "fileName");
                                aXWzg4r = new com.paytm.android.chat.utils.AXWzg4r(downloadManager, messageId, fileUrl, fileName, mY3jR);
                                Long l10 = chatMessageDataModel2.fileDownloadManagerId;
                                hicDZWDUI84 = l10 != null ? aXWzg4r.dUI84(l10.longValue()) : z10 ? aXWzg4r.eLbhX59K() : null;
                                if (hicDZWDUI84 == null || !vPCFullScreenVM2.downloadQueue.add(aXWzg4r)) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    aXWzg4r.ivfTYNl();
                    kotlinx.coroutines.flow.HicDZW hicDZWDUI85 = kotlinx.coroutines.flow.Lx1jI.dUI84(hicDZWDUI84, new MY3jR(null));
                    AAnYcst aAnYcst = new AAnYcst(vPCFullScreenVM2);
                    this.L$0 = downloadManager;
                    this.L$1 = vPCFullScreenVM2;
                    this.L$2 = it2;
                    this.Z$0 = z10;
                    this.label = 1;
                    if (hicDZWDUI85.collect(aAnYcst, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    vPCFullScreenVM = vPCFullScreenVM2;
                }
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPCFullScreenVM(com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.AAnYcst chatCommunicator) {
        super(chatCommunicator);
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        this.repository = repository;
        this.downloadQueue = new LinkedHashSet();
    }

    public static final boolean bbHLTg0(p759z2.MY3jR mY3jR, com.paytm.android.chat.utils.AXWzg4r it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(it2.ivfTYNl(), ((z2.MY3jR.AAnYcst) mY3jR).eszJ2B0a());
    }

    public static final boolean mO2eijT(p759z2.MY3jR mY3jR, com.paytm.android.chat.utils.AXWzg4r it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(it2.ivfTYNl(), ((p759z2.MY3jR.C2390MY3jR) mY3jR).eszJ2B0a());
    }

    private final void pYrsb() {
        String str = this.channelUrl;
        if (str == null || StringsKt.isBlank(str)) {
            mdZSo(Y2.H8UuVVi.RFQ3AA8.eszJ2B0a);
        } else {
            BaseViewModel.wsnPLH(this, null, new MY3jR(str, null), 1, null);
        }
    }

    public static final boolean znIff(p759z2.MY3jR mY3jR, com.paytm.android.chat.utils.AXWzg4r it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(it2.ivfTYNl(), ((z2.MY3jR.W7Cnq5) mY3jR).eszJ2B0a());
    }

    public final void fxjjp3L() {
        String str = this.channelUrl;
        if (str != null) {
            BaseViewModel.wsnPLH(this, null, new LNd998w(str, null), 1, null);
        }
    }

    public final void kHUok5hr(DownloadManager dm2, List messages, boolean downloadIfNeeded) {
        Intrinsics.checkNotNullParameter(dm2, "dm");
        Intrinsics.checkNotNullParameter(messages, "messages");
        BaseViewModel.wsnPLH(this, null, new RFQ3AA8(messages, this, downloadIfNeeded, dm2, null), 1, null);
    }

    public final void lAA5v0F() {
        this.downloadCompositeDisposable = new Ra.AAnYcst();
    }

    public final void lLajV96G(String str) {
        this.channelUrl = str;
    }

    public final void lRish(p672w2.U080F u080f) {
        this.mChannel = u080f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008d, code lost:
    
        if (r3.sVizei(r4, r12, r0) == r1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bb, code lost:
    
        if (r3.sVizei(r4, null, r0) == r1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fc, code lost:
    
        if (r3.yiLiUsMh(r6, r12, r0) == r1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0130, code lost:
    
        if (r2.ceTXybVl(r5, r11, r0) == r1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0152, code lost:
    
        if (r4.sVizei(r5, null, r0) == r1) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object t6NhO2(final p759z2.MY3jR r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCFullScreenVM.t6NhO2(z2.MY3jR, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void xaBTL6e() {
        Ra.AAnYcst aAnYcst = this.downloadCompositeDisposable;
        if (aAnYcst != null) {
            aAnYcst.dispose();
        }
        this.downloadQueue.clear();
    }

    public final void zY0gbzI() {
        pYrsb();
        fxjjp3L();
    }
}
