package com.paytm.android.chat.viewmodels;

import B2.GroupsCoverImage;
import com.paytm.android.chat.base.BaseViewModel;
import com.paytm.android.chat.base.VPCBaseViewModel;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.models.QrScanSessionLogger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JD\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00110\u0019j\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0011`\u001b2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0016j\b\u0012\u0004\u0012\u00020\u0011`\u0017H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\"\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001a2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001aH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J-\u0010.\u001a\u00020!2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010*H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u00132\b\u00100\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b1\u00102J'\u00103\u001a\u00020\u00132\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0016j\b\u0012\u0004\u0012\u00020\u0011`\u0017H\u0000¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00132\b\u00105\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b6\u0010%J\u001f\u00108\u001a\u00020\u00132\b\u00100\u001a\u0004\u0018\u00010\u001a2\u0006\u00107\u001a\u00020\u0011¢\u0006\u0004\b8\u00102J\r\u00109\u001a\u00020\u0013¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0013¢\u0006\u0004\b;\u0010:J\u001d\u0010=\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020\u001a¢\u0006\u0004\b=\u0010>J)\u0010A\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u001a2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ)\u0010E\u001a\u00020\u00132\u0006\u0010C\u001a\u00020+2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010D\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\u0013¢\u0006\u0004\bG\u0010:J\r\u0010I\u001a\u00020H¢\u0006\u0004\bI\u0010JJ\u001d\u0010M\u001a\u00020\u00132\u0006\u0010K\u001a\u00020!2\u0006\u0010L\u001a\u00020!¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020\u0013¢\u0006\u0004\bO\u0010:J\u000f\u0010P\u001a\u00020\u0013H\u0014¢\u0006\u0004\bP\u0010:J#\u0010R\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020!2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110*¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020\u0013¢\u0006\u0004\bT\u0010:J\u0015\u0010W\u001a\u00020\u00132\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bW\u0010XJ\u0015\u0010Z\u001a\u00020\u00132\u0006\u0010Y\u001a\u00020\u001a¢\u0006\u0004\bZ\u0010%J\u0015\u0010\\\u001a\u00020\u00132\u0006\u0010[\u001a\u00020!¢\u0006\u0004\b\\\u0010]R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR$\u0010m\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010%R2\u0010p\u001a\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00110\u0019j\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0011`\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u001e\u0010s\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR2\u0010-\u001a\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00110\u0019j\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0011`\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010oR\u001c\u0010v\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010rR\u0014\u0010z\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010}\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R,\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\u0091\u0001\u001a\u00030\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0092\u0001"}, d2 = {"Lcom/paytm/android/chat/viewmodels/VPCContactSelectionVM;", "Lcom/paytm/android/chat/base/VPCBaseViewModel;", "LY2/JQAVH;", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "repository", "Lcom/paytm/android/chat/contact/GU39Hcg;", "contactsManager", "Lcom/paytm/android/chat/data/MY3jR;", "configStore", "Lcom/paytm/android/chat/AAnYcst;", "chatCommunicator", "Lkotlinx/coroutines/UjGBKKw;", "ioDispatcher", "LR2/N1vNRFSd;", "analyticsManager", "<init>", "(Lcom/paytm/android/chat/data/repository/RFQ3AA8;Lcom/paytm/android/chat/contact/GU39Hcg;Lcom/paytm/android/chat/data/MY3jR;Lcom/paytm/android/chat/AAnYcst;Lkotlinx/coroutines/UjGBKKw;LR2/N1vNRFSd;)V", "Lcom/paytm/android/chat/contact/XbU7b;", "contactItemModel", "", "gUh8W", "(Lcom/paytm/android/chat/contact/XbU7b;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "contacts", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "rJZoEBN", "(Ljava/util/ArrayList;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "groupName", "", "amount", "", "nTsRtF9", "(Ljava/lang/String;Ljava/lang/Double;)Z", "mpAwBV", "(Ljava/lang/String;)V", "LW2/MY3jR$MY3jR;", "data", "ygu2r", "(LW2/MY3jR$MY3jR;)V", "", "LB2/AAnYcst;", "groupList", "contactList", "rOicYIrx", "(Ljava/util/List;Ljava/util/List;)Z", "searchQuery", "eGN7m5", "(Ljava/lang/String;Lcom/paytm/android/chat/contact/XbU7b;)V", "kwniG", "(Ljava/util/ArrayList;)V", p497q7.SFMiYa.INTENT_QUERY, "zqwV0", "chatContactItemModel", "eeGvX4e", "cS1hSU", "()V", "o8XBpFs", "coverImage", "rGuJugJ", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/paytm/android/chat/activity/groups/B7egvu;", "mode", "vtWRdB6", "(Ljava/lang/String;Ljava/lang/Double;Lcom/paytm/android/chat/activity/groups/B7egvu;)V", "group", "note", "uGNMI", "(LB2/AAnYcst;Ljava/lang/Double;Ljava/lang/String;)V", "aaT6EaG", "", "lJEvO", "()I", "shouldShowExistingGroup", "shouldClearExistingGroup", "dQccS3", "(ZZ)V", "ahxwvx7", "onCleared", "scrollToTop", "mbqfW", "(ZLjava/util/List;)V", "lRish", "Lcom/paytm/android/chat/contact/LNd998w;", "model", "kYt7w", "(Lcom/paytm/android/chat/contact/LNd998w;)V", "name", "m8rcW6", "show", "aJzbOa5L", "(Z)V", "fdmP9GD", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "vskcqLTQ", "Lcom/paytm/android/chat/contact/GU39Hcg;", "pz7TsV", "Lcom/paytm/android/chat/data/MY3jR;", "dNE3s", "Lkotlinx/coroutines/UjGBKKw;", "i2VlO", "LR2/N1vNRFSd;", "zigsCJW", "Ljava/lang/String;", "hOufK", "()Ljava/lang/String;", "jcL6PiUV", "channelUrl", "ca3iT", "Ljava/util/LinkedHashMap;", "selectedContactsList", "bBHqyf", "Ljava/util/List;", "filteredContactsList", "xnFvJEz", "cOkM2", "existingGroupList", "LRa/AAnYcst;", "sRtu3PUY", "LRa/AAnYcst;", "compositeDisposable", "ytgMq", "Z", "isFetchContactInProgress", "Lkotlinx/coroutines/IDClkQ0;", "lw3QOa", "Lkotlinx/coroutines/IDClkQ0;", "searchJob", "Lcom/paytm/android/chat/activity/groups/Db8eU7XV;", "qLTwSRg", "Lcom/paytm/android/chat/activity/groups/Db8eU7XV;", "getLaunchParam", "()Lcom/paytm/android/chat/activity/groups/Db8eU7XV;", "mnnFu", "(Lcom/paytm/android/chat/activity/groups/Db8eU7XV;)V", "launchParam", "Lcom/paytm/android/chat/usecase/groups/MY3jR;", "kEFka3", "Lcom/paytm/android/chat/usecase/groups/MY3jR;", "addMemberUseCase", "Lcom/paytm/android/chat/usecase/groups/N1vNRFSd;", "nhkrxQ", "Lcom/paytm/android/chat/usecase/groups/N1vNRFSd;", "callAddMemberAPI", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPCContactSelectionVM extends VPCBaseViewModel<Y2.JQAVH> {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public List filteredContactsList;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public List existingGroupList;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public LinkedHashMap selectedContactsList;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final kotlinx.coroutines.UjGBKKw ioDispatcher;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.repository.RFQ3AA8 repository;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final R2.N1vNRFSd analyticsManager;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.groups.MY3jR addMemberUseCase;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 searchJob;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.groups.N1vNRFSd callAddMemberAPI;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.MY3jR configStore;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public com.paytm.android.chat.activity.groups.Db8eU7XV launchParam;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Ra.AAnYcst compositeDisposable;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final com.paytm.android.chat.contact.GU39Hcg contactsManager;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public LinkedHashMap contactList;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public boolean isFetchContactInProgress;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String channelUrl;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ p309k2.MY3jR $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(p309k2.MY3jR mY3jR, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$request = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCContactSelectionVM.this.new AAnYcst(this.$request, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
        
            if (r7 == r0) goto L28;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L12
                goto L69
            L12:
                r7 = move-exception
                goto L82
            L14:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1c:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L12
                goto L38
            L20:
                kotlin.ResultKt.throwOnFailure(r7)
                com.paytm.android.chat.viewmodels.VPCContactSelectionVM r7 = com.paytm.android.chat.viewmodels.VPCContactSelectionVM.this     // Catch: java.lang.Exception -> L12
                com.paytm.android.chat.data.repository.RFQ3AA8 r7 = com.paytm.android.chat.viewmodels.VPCContactSelectionVM.znIff(r7)     // Catch: java.lang.Exception -> L12
                k2.MY3jR r1 = r6.$request     // Catch: java.lang.Exception -> L12
                com.paytm.network.CJRCommonNetworkCall$UserFacing r4 = com.paytm.network.CJRCommonNetworkCall.UserFacing.USER_FACING     // Catch: java.lang.Exception -> L12
                java.lang.String r5 = "ContactSelection"
                r6.label = r3     // Catch: java.lang.Exception -> L12
                java.lang.Object r7 = r7.rJCQt16(r1, r4, r5, r6)     // Catch: java.lang.Exception -> L12
                if (r7 != r0) goto L38
                goto L68
            L38:
                V2.AAnYcst r7 = (V2.AAnYcst) r7     // Catch: java.lang.Exception -> L12
                V2.AAnYcst$AAnYcst r1 = r7.eszJ2B0a()     // Catch: java.lang.Exception -> L12
                if (r1 != 0) goto L52
                java.lang.Exception r0 = new java.lang.Exception     // Catch: java.lang.Exception -> L12
                V2.AAnYcst$RFQ3AA8 r7 = r7.aXYSYCVY()     // Catch: java.lang.Exception -> L12
                if (r7 == 0) goto L4d
                java.lang.String r7 = r7.eLbhX59K()     // Catch: java.lang.Exception -> L12
                goto L4e
            L4d:
                r7 = 0
            L4e:
                r0.<init>(r7)     // Catch: java.lang.Exception -> L12
                throw r0     // Catch: java.lang.Exception -> L12
            L52:
                java.util.Map r7 = r1.zDWsfFRp()     // Catch: java.lang.Exception -> L12
                com.paytm.android.chat.viewmodels.VPCContactSelectionVM r3 = com.paytm.android.chat.viewmodels.VPCContactSelectionVM.this     // Catch: java.lang.Exception -> L12
                com.paytm.android.chat.data.repository.RFQ3AA8 r3 = com.paytm.android.chat.viewmodels.VPCContactSelectionVM.znIff(r3)     // Catch: java.lang.Exception -> L12
                w2.U080F r1 = r1.eLbhX59K()     // Catch: java.lang.Exception -> L12
                r6.label = r2     // Catch: java.lang.Exception -> L12
                java.lang.Object r7 = r3.u4hrVG5i(r1, r7, r6)     // Catch: java.lang.Exception -> L12
                if (r7 != r0) goto L69
            L68:
                return r0
            L69:
                w2.U080F r7 = (p672w2.U080F) r7     // Catch: java.lang.Exception -> L12
                com.paytm.android.chat.viewmodels.VPCContactSelectionVM r0 = com.paytm.android.chat.viewmodels.VPCContactSelectionVM.this     // Catch: java.lang.Exception -> L12
                Y2.JQAVH$RFQ3AA8 r1 = new Y2.JQAVH$RFQ3AA8     // Catch: java.lang.Exception -> L12
                r1.<init>(r7)     // Catch: java.lang.Exception -> L12
                com.paytm.android.chat.viewmodels.VPCContactSelectionVM.ueK9oLv(r0, r1)     // Catch: java.lang.Exception -> L12
                com.paytm.android.chat.viewmodels.VPCContactSelectionVM r7 = com.paytm.android.chat.viewmodels.VPCContactSelectionVM.this     // Catch: java.lang.Exception -> L12
                Y2.JQAVH$VVpVRy r0 = new Y2.JQAVH$VVpVRy     // Catch: java.lang.Exception -> L12
                Y2.MY3jR r1 = Y2.MY3jR.ACTION_COMPLETED     // Catch: java.lang.Exception -> L12
                r0.<init>(r1)     // Catch: java.lang.Exception -> L12
                com.paytm.android.chat.viewmodels.VPCContactSelectionVM.ueK9oLv(r7, r0)     // Catch: java.lang.Exception -> L12
                goto Lc1
            L82:
                com.paytm.android.chat.viewmodels.VPCContactSelectionVM r0 = com.paytm.android.chat.viewmodels.VPCContactSelectionVM.this
                Y2.JQAVH$AAnYcst r1 = new Y2.JQAVH$AAnYcst
                java.lang.String r2 = r7.getMessage()
                r1.<init>(r2)
                com.paytm.android.chat.viewmodels.VPCContactSelectionVM.ueK9oLv(r0, r1)
                com.paytm.android.chat.viewmodels.VPCContactSelectionVM r0 = com.paytm.android.chat.viewmodels.VPCContactSelectionVM.this
                Y2.JQAVH$VVpVRy r1 = new Y2.JQAVH$VVpVRy
                Y2.MY3jR r2 = Y2.MY3jR.ACTION_START
                r1.<init>(r2)
                com.paytm.android.chat.viewmodels.VPCContactSelectionVM.ueK9oLv(r0, r1)
                U2.MY3jR r7 = com.paytm.android.chat.utils.AppUtilKt.dUI84(r7)
                if (r7 == 0) goto Lc1
                int r0 = r7.getErrorCode()
                r1 = 410(0x19a, float:5.75E-43)
                if (r0 == r1) goto Lba
                int r0 = r7.getErrorCode()
                r1 = 401(0x191, float:5.62E-43)
                if (r0 == r1) goto Lba
                int r7 = r7.getErrorCode()
                r0 = 403(0x193, float:5.65E-43)
                if (r7 != r0) goto Lc1
            Lba:
                com.paytm.android.chat.viewmodels.VPCContactSelectionVM r7 = com.paytm.android.chat.viewmodels.VPCContactSelectionVM.this
                Y2.JQAVH$Bv3FS r0 = Y2.JQAVH.Bv3FS.eszJ2B0a
                com.paytm.android.chat.viewmodels.VPCContactSelectionVM.ueK9oLv(r7, r0)
            Lc1:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCContactSelectionVM.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ VPCContactSelectionVM this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCContactSelectionVM vPCContactSelectionVM, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCContactSelectionVM;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.this$0.configStore.pv6OM();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super GroupsCoverImage> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCContactSelectionVM.this.new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.UjGBKKw ujGBKKw = VPCContactSelectionVM.this.ioDispatcher;
                MY3jR mY3jR = new MY3jR(VPCContactSelectionVM.this, null);
                this.label = 1;
                obj = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, mY3jR, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            VPCContactSelectionVM.this.mdZSo(new Y2.JQAVH.U080F(p279j3.MY3jR.eszJ2B0a.aXYSYCVY((GroupsCoverImage) obj)));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ List<com.paytm.android.chat.contact.XbU7b> $contacts;
        final /* synthetic */ boolean $scrollToTop;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public HicDZW(List<? extends com.paytm.android.chat.contact.XbU7b> list, boolean z10, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$contacts = list;
            this.$scrollToTop = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCContactSelectionVM.this.new HicDZW(this.$contacts, this.$scrollToTop, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    String channelUrl = VPCContactSelectionVM.this.getChannelUrl();
                    if (channelUrl == null) {
                        return Unit.INSTANCE;
                    }
                    com.paytm.android.chat.usecase.groups.MY3jR mY3jR = VPCContactSelectionVM.this.addMemberUseCase;
                    List<com.paytm.android.chat.contact.XbU7b> list = this.$contacts;
                    this.label = 1;
                    obj = mY3jR.jAM6dcNA(channelUrl, list, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                VPCContactSelectionVM.this.mdZSo(new Y2.Jg4Z0Io9(this.$scrollToTop, (List) obj));
            } catch (Throwable unused) {
                VPCContactSelectionVM.this.mdZSo(Y2.Bv3FS.eszJ2B0a);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ String $groupName;
        final /* synthetic */ List<p309k2.LNd998w> $selectedContacts;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public JQAVH(List<? extends p309k2.LNd998w> list, String str, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$selectedContacts = list;
            this.$groupName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCContactSelectionVM.this.new JQAVH(this.$selectedContacts, this.$groupName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    VPCContactSelectionVM.this.mdZSo(new Y2.JQAVH.VVpVRy(Y2.MY3jR.LOADING));
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = VPCContactSelectionVM.this.repository;
                    p309k2.RFQ3AA8 rfq3aa9 = new p309k2.RFQ3AA8(this.$selectedContacts);
                    CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
                    this.label = 1;
                    obj = rfq3aa8.qLLw0g(rfq3aa9, userFacing, "ContactSelection", this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                W2.MY3jR mY3jR = (W2.MY3jR) obj;
                if (Intrinsics.areEqual(mY3jR.getMSuccess(), Boxing.boxBoolean(true))) {
                    B2.N1vNRFSd n1vNRFSd = B2.N1vNRFSd.eszJ2B0a;
                    Collection collectionValues = VPCContactSelectionVM.this.selectedContactsList.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    Collection<com.paytm.android.chat.contact.XbU7b> collection = collectionValues;
                    VPCContactSelectionVM vPCContactSelectionVM = VPCContactSelectionVM.this;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
                    for (com.paytm.android.chat.contact.XbU7b xbU7b : collection) {
                        xbU7b.setmPhotoUri(vPCContactSelectionVM.contactsManager.eLbhX59K(xbU7b.getFeatureJson()));
                        Intrinsics.checkNotNullExpressionValue(xbU7b, "apply(...)");
                        arrayList.add(xbU7b);
                    }
                    n1vNRFSd.aXYSYCVY(arrayList);
                    VPCContactSelectionVM.this.mdZSo(new Y2.JQAVH.VVpVRy(Y2.MY3jR.LOADING));
                    VPCContactSelectionVM.this.mdZSo(new Y2.JQAVH.N1vNRFSd(this.$groupName));
                } else {
                    W2.MY3jR.C0216MY3jR data = mY3jR.getData();
                    if (data != null) {
                        VPCContactSelectionVM.this.ygu2r(data);
                    }
                    VPCContactSelectionVM.this.mdZSo(new Y2.JQAVH.VVpVRy(Y2.MY3jR.ACTION_START));
                    VPCContactSelectionVM.this.mdZSo(new Y2.JQAVH.LNd998w(mY3jR.getMResultMessage(), QrScanSessionLogger.ACTION_OTHERS));
                }
            } catch (Throwable th2) {
                VPCContactSelectionVM.this.mdZSo(new Y2.JQAVH.VVpVRy(Y2.MY3jR.ACTION_START));
                VPCContactSelectionVM.this.mdZSo(new Y2.JQAVH.LNd998w(th2.getMessage(), "Internet issue"));
                U2.MY3jR mY3jRDUI84 = AppUtilKt.dUI84(th2);
                if (mY3jRDUI84 != null && (mY3jRDUI84.getErrorCode() == 410 || mY3jRDUI84.getErrorCode() == 401 || mY3jRDUI84.getErrorCode() == 403)) {
                    VPCContactSelectionVM.this.mdZSo(Y2.JQAVH.Bv3FS.eszJ2B0a);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCContactSelectionVM.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VPCContactSelectionVM vPCContactSelectionVM;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    VPCContactSelectionVM vPCContactSelectionVM2 = VPCContactSelectionVM.this;
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = vPCContactSelectionVM2.repository;
                    this.L$0 = vPCContactSelectionVM2;
                    this.label = 1;
                    Object objAsrpyB = rfq3aa8.asrpyB(this);
                    if (objAsrpyB == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    vPCContactSelectionVM = vPCContactSelectionVM2;
                    obj = objAsrpyB;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    vPCContactSelectionVM = (VPCContactSelectionVM) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                Iterable<p672w2.U080F> iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                for (p672w2.U080F u080f : iterable) {
                    arrayList.add(new B2.AAnYcst("", u080f.aB0u11(), u080f.myMyVU(), u080f.e13FQ6(), false, 0.0f, u080f.wZvYQ(), 48, null));
                }
                vPCContactSelectionVM.existingGroupList = arrayList;
                VPCContactSelectionVM.this.mdZSo(new Y2.JQAVH.XbU7b(true, VPCContactSelectionVM.this.existingGroupList, false, 4, null));
                VPCContactSelectionVM vPCContactSelectionVM3 = VPCContactSelectionVM.this;
                List list = vPCContactSelectionVM3.existingGroupList;
                Collection collectionValues = VPCContactSelectionVM.this.contactList.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                VPCContactSelectionVM.this.mdZSo(new Y2.JQAVH.NUIvmoc(VPCContactSelectionVM.this.contactList.isEmpty(), vPCContactSelectionVM3.rOicYIrx(list, CollectionsKt.toList(collectionValues)) ? com.paytm.android.chat.LksRT6.chat_search_results : com.paytm.android.chat.LksRT6.chat_search_results_from_contacts));
            } catch (Exception e10) {
                U2.MY3jR mY3jRDUI84 = AppUtilKt.dUI84(e10);
                if (mY3jRDUI84 != null && (mY3jRDUI84.getErrorCode() == 410 || mY3jRDUI84.getErrorCode() == 401 || mY3jRDUI84.getErrorCode() == 403)) {
                    VPCContactSelectionVM.this.mdZSo(Y2.JQAVH.Bv3FS.eszJ2B0a);
                }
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
        final /* synthetic */ String $channelUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$channelUrl = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCContactSelectionVM.this.new MY3jR(this.$channelUrl, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
        
            if (r1.pIeOLUO0((p672w2.U080F) r7, r6) == r0) goto L27;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                Method dump skipped, instruction units count: 247
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCContactSelectionVM.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCContactSelectionVM.this.new N1vNRFSd(this.$name, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Collection collectionValues = VPCContactSelectionVM.this.contactList.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            String str = this.$name;
            Iterator it2 = collectionValues.iterator();
            int i10 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i10 = -1;
                    break;
                }
                Object next = it2.next();
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String name = ((com.paytm.android.chat.contact.XbU7b) next).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.startsWith$default(name, str, false, 2, (Object) null)) {
                    break;
                }
                i10++;
            }
            if (i10 != -1) {
                VPCContactSelectionVM.this.mdZSo(new Y2.AXWzg4r(i10));
            }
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

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VPCContactSelectionVM this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCContactSelectionVM vPCContactSelectionVM, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCContactSelectionVM;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(com.paytm.android.chat.contact.W7Cnq5 w7Cnq5, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(w7Cnq5, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.contact.W7Cnq5 w7Cnq5 = (com.paytm.android.chat.contact.W7Cnq5) this.L$0;
                if (w7Cnq5.eszJ2B0a()) {
                    this.this$0.isFetchContactInProgress = false;
                }
                ArrayList arrayListAXYSYCVY = w7Cnq5.aXYSYCVY();
                if (arrayListAXYSYCVY != null && !arrayListAXYSYCVY.isEmpty()) {
                    VPCContactSelectionVM vPCContactSelectionVM = this.this$0;
                    ArrayList arrayListAXYSYCVY2 = w7Cnq5.aXYSYCVY();
                    Intrinsics.checkNotNullExpressionValue(arrayListAXYSYCVY2, "getContactItemModels(...)");
                    vPCContactSelectionVM.kwniG(arrayListAXYSYCVY2);
                }
                return Unit.INSTANCE;
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCContactSelectionVM.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWAXYSYCVY = VPCContactSelectionVM.this.contactsManager.aXYSYCVY(com.paytm.android.chat.contact.HicDZW.FETCH_PAYTM_CONTACTS);
                MY3jR mY3jR = new MY3jR(VPCContactSelectionVM.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(hicDZWAXYSYCVY, mY3jR, this) == coroutine_suspended) {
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
        final /* synthetic */ String $query;
        int label;
        final /* synthetic */ VPCContactSelectionVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, VPCContactSelectionVM vPCContactSelectionVM, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$query = str;
            this.this$0 = vPCContactSelectionVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$query, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CloneNotSupportedException {
            List list;
            String phnNo;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$query;
            boolean z10 = false;
            if (str == null || StringsKt.isBlank(str)) {
                VPCContactSelectionVM vPCContactSelectionVM = this.this$0;
                Collection collectionValues = this.this$0.contactList.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                vPCContactSelectionVM.mdZSo(new Y2.JQAVH.SFMiYa(CollectionsKt.toList(collectionValues), false, true));
                this.this$0.mdZSo(new Y2.JQAVH.XbU7b(this.this$0.selectedContactsList.isEmpty(), this.this$0.existingGroupList, false, 4, null));
                this.this$0.mdZSo(new Y2.JQAVH.NUIvmoc(false, -1));
                return Unit.INSTANCE;
            }
            VPCContactSelectionVM vPCContactSelectionVM2 = this.this$0;
            Collection collectionValues2 = vPCContactSelectionVM2.contactList.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
            String str2 = this.$query;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : collectionValues2) {
                com.paytm.android.chat.contact.XbU7b xbU7b = (com.paytm.android.chat.contact.XbU7b) obj2;
                String name = xbU7b.getName();
                if (name != null && !StringsKt.isBlank(name) && (phnNo = xbU7b.getPhnNo()) != null && !StringsKt.isBlank(phnNo)) {
                    String name2 = xbU7b.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (!StringsKt.contains((CharSequence) name2, (CharSequence) str2, true)) {
                        String phnNo2 = xbU7b.getPhnNo();
                        Intrinsics.checkNotNullExpressionValue(phnNo2, "getPhnNo(...)");
                        if (StringsKt.contains((CharSequence) phnNo2, (CharSequence) str2, true)) {
                        }
                    }
                    arrayList.add(obj2);
                }
            }
            vPCContactSelectionVM2.filteredContactsList = arrayList;
            List list2 = this.this$0.existingGroupList;
            String str3 = this.$query;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : list2) {
                if (StringsKt.contains((CharSequence) ((B2.AAnYcst) obj3).zDWsfFRp(), (CharSequence) str3, true)) {
                    arrayList2.add(obj3);
                }
            }
            List list3 = this.this$0.filteredContactsList;
            ArrayList arrayList3 = null;
            Integer numBoxInt = list3 != null ? Boxing.boxInt(CollectionsKt.getLastIndex(list3)) : null;
            VPCContactSelectionVM vPCContactSelectionVM3 = this.this$0;
            List list4 = vPCContactSelectionVM3.filteredContactsList;
            if (list4 != null) {
                List list5 = list4;
                VPCContactSelectionVM vPCContactSelectionVM4 = this.this$0;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                int i10 = 0;
                for (Object obj4 : list5) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    com.paytm.android.chat.contact.XbU7b xbU7b2 = (com.paytm.android.chat.contact.XbU7b) obj4;
                    if ((numBoxInt != null && i10 == numBoxInt.intValue()) || !xbU7b2.isDividerVisible()) {
                        Object objClone = xbU7b2.clone();
                        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.paytm.android.chat.contact.ChatContactItemModel");
                        xbU7b2 = (com.paytm.android.chat.contact.XbU7b) objClone;
                        List list6 = vPCContactSelectionVM4.filteredContactsList;
                        xbU7b2.setDividerVisible(!(list6 != null && i10 == CollectionsKt.getLastIndex(list6)));
                    }
                    arrayList4.add(xbU7b2);
                    i10 = i11;
                }
                arrayList3 = arrayList4;
            }
            vPCContactSelectionVM3.filteredContactsList = arrayList3;
            List list7 = this.this$0.filteredContactsList;
            if (list7 == null || list7.isEmpty()) {
                this.this$0.mdZSo(new Y2.JQAVH.SFMiYa(CollectionsKt.emptyList(), true, false, 4, null));
            } else {
                VPCContactSelectionVM vPCContactSelectionVM5 = this.this$0;
                List listEmptyList = this.this$0.filteredContactsList;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                vPCContactSelectionVM5.mdZSo(new Y2.JQAVH.SFMiYa(listEmptyList, true, false, 4, null));
            }
            this.this$0.mdZSo(new Y2.JQAVH.XbU7b(this.this$0.selectedContactsList.isEmpty(), arrayList2, true));
            VPCContactSelectionVM vPCContactSelectionVM6 = this.this$0;
            int i12 = vPCContactSelectionVM6.rOicYIrx(arrayList2, vPCContactSelectionVM6.filteredContactsList) ? com.paytm.android.chat.LksRT6.chat_search_results : com.paytm.android.chat.LksRT6.chat_search_results_from_contacts;
            VPCContactSelectionVM vPCContactSelectionVM7 = this.this$0;
            if (!this.this$0.contactList.isEmpty() && ((list = this.this$0.filteredContactsList) == null || list.isEmpty())) {
                z10 = true;
            }
            vPCContactSelectionVM7.mdZSo(new Y2.JQAVH.NUIvmoc(z10, i12));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ ArrayList<com.paytm.android.chat.contact.XbU7b> $contacts;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(ArrayList<com.paytm.android.chat.contact.XbU7b> arrayList, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$contacts = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCContactSelectionVM.this.new XbU7b(this.$contacts, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VPCContactSelectionVM vPCContactSelectionVM;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPCContactSelectionVM vPCContactSelectionVM2 = VPCContactSelectionVM.this;
                ArrayList<com.paytm.android.chat.contact.XbU7b> arrayList = this.$contacts;
                this.L$0 = vPCContactSelectionVM2;
                this.label = 1;
                Object objRJZoEBN = vPCContactSelectionVM2.rJZoEBN(arrayList, this);
                if (objRJZoEBN == coroutine_suspended) {
                    return coroutine_suspended;
                }
                vPCContactSelectionVM = vPCContactSelectionVM2;
                obj = objRJZoEBN;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vPCContactSelectionVM = (VPCContactSelectionVM) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            vPCContactSelectionVM.contactList = (LinkedHashMap) obj;
            VPCContactSelectionVM vPCContactSelectionVM3 = VPCContactSelectionVM.this;
            Collection collectionValues = VPCContactSelectionVM.this.contactList.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            vPCContactSelectionVM3.mdZSo(new Y2.JQAVH.SFMiYa(CollectionsKt.toList(collectionValues), false, false, 4, null));
            VPCContactSelectionVM vPCContactSelectionVM4 = VPCContactSelectionVM.this;
            List list = vPCContactSelectionVM4.existingGroupList;
            Collection collectionValues2 = VPCContactSelectionVM.this.contactList.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
            VPCContactSelectionVM.this.mdZSo(new Y2.JQAVH.NUIvmoc(VPCContactSelectionVM.this.contactList.values().isEmpty(), vPCContactSelectionVM4.rOicYIrx(list, CollectionsKt.toList(collectionValues2)) ? com.paytm.android.chat.LksRT6.chat_search_results : com.paytm.android.chat.LksRT6.chat_search_results_from_contacts));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPCContactSelectionVM(com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.contact.GU39Hcg contactsManager, com.paytm.android.chat.data.MY3jR configStore, com.paytm.android.chat.AAnYcst chatCommunicator, kotlinx.coroutines.UjGBKKw ioDispatcher, R2.N1vNRFSd analyticsManager) {
        super(chatCommunicator);
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(contactsManager, "contactsManager");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        this.repository = repository;
        this.contactsManager = contactsManager;
        this.configStore = configStore;
        this.ioDispatcher = ioDispatcher;
        this.analyticsManager = analyticsManager;
        this.selectedContactsList = new LinkedHashMap();
        this.contactList = new LinkedHashMap();
        this.existingGroupList = CollectionsKt.emptyList();
        this.compositeDisposable = new Ra.AAnYcst();
        this.addMemberUseCase = com.paytm.android.chat.usecase.groups.RFQ3AA8.eszJ2B0a(repository);
        this.callAddMemberAPI = com.paytm.android.chat.usecase.groups.XbU7b.eszJ2B0a(repository);
    }

    public final void aJzbOa5L(boolean show) {
        mdZSo(new Y2.JQAVH.Gyx10a(show));
    }

    public final void aaT6EaG() {
        if (this.isFetchContactInProgress) {
            return;
        }
        this.isFetchContactInProgress = true;
        BaseViewModel.wsnPLH(this, null, new RFQ3AA8(null), 1, null);
    }

    public final void ahxwvx7() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new GU39Hcg(null), 3, null);
    }

    public final void cS1hSU() {
        BaseViewModel.wsnPLH(this, null, new LNd998w(null), 1, null);
    }

    public final void dQccS3(boolean shouldShowExistingGroup, boolean shouldClearExistingGroup) {
        if (shouldClearExistingGroup) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = this.existingGroupList.iterator();
            while (it2.hasNext()) {
                arrayList.add(B2.AAnYcst.aXYSYCVY((B2.AAnYcst) it2.next(), null, null, null, null, false, 1.0f, 0, 79, null));
            }
            this.existingGroupList = arrayList;
        }
        mdZSo(new Y2.JQAVH.XbU7b(shouldShowExistingGroup, this.existingGroupList, false, 4, null));
    }

    public final void eGN7m5(String searchQuery, com.paytm.android.chat.contact.XbU7b contactItemModel) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(contactItemModel, "contactItemModel");
        boolean zIsEmpty = this.selectedContactsList.isEmpty();
        gUh8W(contactItemModel);
        if (searchQuery == null || StringsKt.isBlank(searchQuery)) {
            Collection collectionValues = this.contactList.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            mdZSo(new Y2.JQAVH.SFMiYa(CollectionsKt.toList(collectionValues), false, false, 4, null));
        } else {
            List list = this.filteredContactsList;
            if (list != null && !list.isEmpty()) {
                List list2 = this.filteredContactsList;
                if (list2 == null || (listEmptyList = CollectionsKt.toMutableList((Collection) list2)) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                mdZSo(new Y2.JQAVH.SFMiYa(listEmptyList, true, false, 4, null));
                this.analyticsManager.rjljd6i("split-EA-screen", R2.W7Cnq5.SEARCH_RESULT_CLICK, searchQuery, String.valueOf(searchQuery.length()));
            }
        }
        Collection collectionValues2 = this.selectedContactsList.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        mdZSo(new Y2.JQAVH.VI3TfJlk(zIsEmpty, CollectionsKt.toList(collectionValues2)));
    }

    public final void eeGvX4e(String searchQuery, com.paytm.android.chat.contact.XbU7b chatContactItemModel) {
        Intrinsics.checkNotNullParameter(chatContactItemModel, "chatContactItemModel");
        chatContactItemModel.setSelected(false);
        Unit unit = Unit.INSTANCE;
        eGN7m5(searchQuery, chatContactItemModel);
    }

    public final void gUh8W(com.paytm.android.chat.contact.XbU7b contactItemModel) {
        if (contactItemModel.isSelected()) {
            this.selectedContactsList.put(contactItemModel.getPhnNo(), contactItemModel);
        } else {
            this.selectedContactsList.remove(contactItemModel.getPhnNo());
        }
        this.contactList.put(contactItemModel.getPhnNo(), contactItemModel);
    }

    /* JADX INFO: renamed from: hOufK, reason: from getter */
    public final String getChannelUrl() {
        return this.channelUrl;
    }

    public final void jcL6PiUV(String str) {
        this.channelUrl = str;
    }

    public final void kYt7w(com.paytm.android.chat.contact.LNd998w model) {
        Intrinsics.checkNotNullParameter(model, "model");
        com.paytm.android.chat.contact.XbU7b xbU7b = (com.paytm.android.chat.contact.XbU7b) this.contactList.get(model.osx7Pl0E());
        if (xbU7b != null) {
            xbU7b.setSelected(!xbU7b.isSelected());
            gUh8W(xbU7b);
        }
        Collection collectionValues = this.selectedContactsList.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        mdZSo(new Y2.JQAVH.VI3TfJlk(false, CollectionsKt.toList(collectionValues)));
        mdZSo(new Y2.Jg4Z0Io9(false, this.addMemberUseCase.rJCQt16(model)));
    }

    public final void kwniG(ArrayList contacts) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        q621agW(p310k3.MY3jR.eszJ2B0a(), new XbU7b(contacts, null));
    }

    public final int lJEvO() {
        return this.selectedContactsList.size();
    }

    public final void lRish() {
        String str = this.channelUrl;
        if (str == null) {
            return;
        }
        BaseViewModel.wsnPLH(this, null, new MY3jR(str, null), 1, null);
    }

    public final void m8rcW6(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        q621agW(p310k3.MY3jR.eszJ2B0a(), new N1vNRFSd(name, null));
    }

    public final void mbqfW(boolean scrollToTop, List contacts) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        BaseViewModel.wsnPLH(this, null, new HicDZW(contacts, scrollToTop, null), 1, null);
    }

    public final void mnnFu(com.paytm.android.chat.activity.groups.Db8eU7XV db8eU7XV) {
        this.launchParam = db8eU7XV;
    }

    public final void mpAwBV(String groupName) {
        LinkedHashMap linkedHashMap = this.selectedContactsList;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            com.paytm.android.chat.contact.XbU7b xbU7b = (com.paytm.android.chat.contact.XbU7b) ((Map.Entry) it2.next()).getValue();
            p309k2.LNd998w lNd998w = new p309k2.LNd998w();
            lNd998w.setName(xbU7b.getName());
            lNd998w.setIdentifier(xbU7b.getPhnNo());
            lNd998w.setType("MOBILE_NUMBER");
            arrayList.add(lNd998w);
        }
        BaseViewModel.wsnPLH(this, null, new JQAVH(arrayList, groupName, null), 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    public final boolean nTsRtF9(String groupName, Double amount) {
        boolean z10;
        boolean z11;
        if (amount == null) {
            z10 = false;
            z11 = z10;
        } else {
            if (amount.doubleValue() > 9999999.99d) {
                if ((groupName != null ? groupName.length() : 0) > 25) {
                    mdZSo(new Y2.JQAVH.VVpVRy(Y2.MY3jR.ACTION_START));
                    mdZSo(new Y2.JQAVH.GU39Hcg(true, true));
                    z10 = true;
                    z11 = z10;
                }
            }
            if (amount.doubleValue() > 9999999.99d) {
                mdZSo(new Y2.JQAVH.VVpVRy(Y2.MY3jR.ACTION_START));
                mdZSo(new Y2.JQAVH.GU39Hcg(true, false));
                z10 = true;
                z11 = false;
            } else {
                if ((groupName != null ? groupName.length() : 0) > 25) {
                    mdZSo(new Y2.JQAVH.VVpVRy(Y2.MY3jR.ACTION_START));
                    mdZSo(new Y2.JQAVH.GU39Hcg(false, true));
                    z11 = true;
                    z10 = false;
                } else {
                    z10 = false;
                    z11 = z10;
                }
            }
        }
        return z10 || z11;
    }

    public final void o8XBpFs() {
        Iterator it2 = this.selectedContactsList.entrySet().iterator();
        while (it2.hasNext()) {
            Object objClone = ((com.paytm.android.chat.contact.XbU7b) ((Map.Entry) it2.next()).getValue()).clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.paytm.android.chat.contact.ChatContactItemModel");
            com.paytm.android.chat.contact.XbU7b xbU7b = (com.paytm.android.chat.contact.XbU7b) objClone;
            xbU7b.setSelected(false);
            this.contactList.put(xbU7b.getPhnNo(), xbU7b);
        }
        this.selectedContactsList.clear();
        mdZSo(new Y2.JQAVH.VI3TfJlk(false, CollectionsKt.emptyList()));
        Collection collectionValues = this.contactList.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        mdZSo(new Y2.JQAVH.SFMiYa(CollectionsKt.toList(collectionValues), false, false, 4, null));
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        com.paytm.android.chat.Bv3FS.zDWsfFRp(this.compositeDisposable);
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.searchJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        super.onCleared();
    }

    public final void rGuJugJ(String groupName, String coverImage) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(coverImage, "coverImage");
        p309k2.MY3jR mY3jR = new p309k2.MY3jR();
        Collection collectionValues = this.selectedContactsList.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List list = CollectionsKt.toList(collectionValues);
        mY3jR.setCoverImage(coverImage);
        mY3jR.setName(groupName);
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            p309k2.LNd998w lNd998w = new p309k2.LNd998w();
            com.paytm.android.chat.contact.XbU7b xbU7b = (com.paytm.android.chat.contact.XbU7b) list.get(i10);
            lNd998w.setName(xbU7b.getName());
            lNd998w.setIdentifier(xbU7b.getPhnNo());
            lNd998w.setType("MOBILE_NUMBER");
            arrayList.add(lNd998w);
        }
        mY3jR.setParticipants(arrayList);
        BaseViewModel.wsnPLH(this, null, new AAnYcst(mY3jR, null), 1, null);
    }

    public final Object rJZoEBN(ArrayList arrayList, Continuation continuation) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i10 = 0;
        for (Object obj : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            com.paytm.android.chat.contact.XbU7b xbU7b = (com.paytm.android.chat.contact.XbU7b) obj;
            String phnNo = xbU7b.getPhnNo();
            if (phnNo != null && !StringsKt.isBlank(phnNo)) {
                com.paytm.android.chat.contact.XbU7b xbU7b2 = (com.paytm.android.chat.contact.XbU7b) this.contactList.get(xbU7b.getPhnNo());
                xbU7b.setSelected(xbU7b2 != null ? xbU7b2.isSelected() : false);
                xbU7b.setDividerVisible(i10 != CollectionsKt.getLastIndex(arrayList));
                linkedHashMap.put(xbU7b.getPhnNo(), xbU7b);
            }
            i10 = i11;
        }
        return linkedHashMap;
    }

    public final boolean rOicYIrx(List groupList, List contactList) {
        if (!groupList.isEmpty()) {
            return false;
        }
        List list = contactList;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        com.paytm.android.chat.activity.groups.Db8eU7XV db8eU7XV = this.launchParam;
        return (db8eU7XV != null ? db8eU7XV.getMode() : null) != com.paytm.android.chat.activity.groups.B7egvu.ON_CREATE_GROUP_CLICK;
    }

    public final void uGNMI(B2.AAnYcst group, Double amount, String note) {
        Intrinsics.checkNotNullParameter(group, "group");
        if (nTsRtF9(note, amount)) {
            return;
        }
        mdZSo(new Y2.JQAVH.Lx1jI(group, amount, note));
    }

    public final void vtWRdB6(String groupName, Double amount, com.paytm.android.chat.activity.groups.B7egvu mode) {
        Object next;
        Intrinsics.checkNotNullParameter(mode, "mode");
        mdZSo(new Y2.JQAVH.VVpVRy(Y2.MY3jR.LOADING));
        if (mode != com.paytm.android.chat.activity.groups.B7egvu.ON_CREATE_GROUP_CLICK) {
            if (amount == null) {
                mdZSo(new Y2.JQAVH.VVpVRy(Y2.MY3jR.ACTION_START));
                mdZSo(Y2.JQAVH.MY3jR.eszJ2B0a);
                return;
            } else if (Intrinsics.areEqual(amount, 0.0d)) {
                mdZSo(new Y2.JQAVH.VVpVRy(Y2.MY3jR.ACTION_START));
                mdZSo(Y2.JQAVH.W7Cnq5.eszJ2B0a);
                return;
            }
        }
        if (nTsRtF9(groupName, amount)) {
            return;
        }
        Iterator it2 = this.existingGroupList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((B2.AAnYcst) next).dUI84());
        B2.AAnYcst aAnYcst = (B2.AAnYcst) next;
        if (aAnYcst != null && this.selectedContactsList.isEmpty()) {
            mdZSo(new Y2.JQAVH.VVpVRy(Y2.MY3jR.ACTION_START));
            mdZSo(new Y2.JQAVH.HicDZW(aAnYcst));
            return;
        }
        if (!this.selectedContactsList.isEmpty()) {
            mdZSo(new Y2.JQAVH.VVpVRy(Y2.MY3jR.LOADING));
            if (groupName == null) {
                groupName = "";
            }
            mpAwBV(groupName);
            return;
        }
        if (this.existingGroupList.isEmpty()) {
            mdZSo(new Y2.JQAVH.VVpVRy(Y2.MY3jR.ACTION_START));
            mdZSo(new Y2.JQAVH.C0239JQAVH(false));
        } else {
            mdZSo(new Y2.JQAVH.VVpVRy(Y2.MY3jR.ACTION_START));
            mdZSo(new Y2.JQAVH.C0239JQAVH(true));
        }
    }

    public final void ygu2r(W2.MY3jR.C0216MY3jR data) {
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) data.getUsersNotOnPaytm(), (Iterable) data.getUsersBlockedByOperator()), (Iterable) data.getCurrentUserBlockedByUsers());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
        Iterator it2 = listPlus.iterator();
        while (it2.hasNext()) {
            arrayList.add(((p309k2.LNd998w) it2.next()).getIdentifier());
        }
        Iterator it3 = this.selectedContactsList.entrySet().iterator();
        while (it3.hasNext()) {
            com.paytm.android.chat.contact.XbU7b xbU7b = (com.paytm.android.chat.contact.XbU7b) ((Map.Entry) it3.next()).getValue();
            xbU7b.setValidUser(!arrayList.contains(xbU7b.getPhnNo()));
        }
        boolean zIsEmpty = this.selectedContactsList.isEmpty();
        Collection collectionValues = this.selectedContactsList.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        mdZSo(new Y2.JQAVH.VI3TfJlk(zIsEmpty, CollectionsKt.toList(collectionValues)));
    }

    public final void zqwV0(String query) {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.searchJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.searchJob = q621agW(p310k3.MY3jR.eszJ2B0a(), new W7Cnq5(query, this, null));
    }
}
