package com.paytm.android.chat.viewmodels;

import com.paytm.android.chat.base.BaseViewModel;
import com.paytm.android.chat.base.VPCBaseViewModel;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import net.one97.paytm.scanner.models.QrScanSessionLogger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002§\u0001B3\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0015\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010 \u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0014H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020$¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020$¢\u0006\u0004\b)\u0010(J%\u0010.\u001a\u00020$2\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u001f¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020$¢\u0006\u0004\b0\u0010(J\r\u00101\u001a\u00020$¢\u0006\u0004\b1\u0010(J%\u00104\u001a\u00020$2\u0006\u00102\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020+2\u0006\u00103\u001a\u00020+¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020$¢\u0006\u0004\b6\u0010(J\r\u00107\u001a\u00020$¢\u0006\u0004\b7\u0010(J\u0015\u0010:\u001a\u00020$2\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020$¢\u0006\u0004\b<\u0010(J\r\u0010=\u001a\u00020$¢\u0006\u0004\b=\u0010(J\u0015\u0010?\u001a\u00020$2\u0006\u0010>\u001a\u00020\u000f¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020$¢\u0006\u0004\bA\u0010(J\r\u0010B\u001a\u00020$¢\u0006\u0004\bB\u0010(J\r\u0010C\u001a\u00020\u001b¢\u0006\u0004\bC\u0010#R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\"\u0010N\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010#\"\u0004\bO\u0010PR\"\u0010T\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010M\u001a\u0004\bR\u0010#\"\u0004\bS\u0010PR\"\u0010[\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010_\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010V\u001a\u0004\b]\u0010X\"\u0004\b^\u0010ZR\"\u0010e\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010@R\"\u0010i\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010a\u001a\u0004\bg\u0010c\"\u0004\bh\u0010@R\"\u0010m\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010a\u001a\u0004\bk\u0010c\"\u0004\bl\u0010@R\"\u0010q\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010a\u001a\u0004\bo\u0010c\"\u0004\bp\u0010@R\"\u0010y\u001a\u00020r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR$\u0010\u0081\u0001\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R&\u0010\u0085\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010a\u001a\u0005\b\u0083\u0001\u0010c\"\u0005\b\u0084\u0001\u0010@R*\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0005\b\u008a\u0001\u0010&R&\u0010\u008f\u0001\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010V\u001a\u0005\b\u008d\u0001\u0010X\"\u0005\b\u008e\u0001\u0010ZR/\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001a\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001a\u0010\u009e\u0001\u001a\u00030\u009b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001c\u0010¢\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R(\u0010¦\u0001\u001a\u00020\u001b2\u0007\u0010£\u0001\u001a\u00020\u001b8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b¤\u0001\u0010M\u001a\u0005\b¥\u0001\u0010#¨\u0006¨\u0001"}, d2 = {"Lcom/paytm/android/chat/viewmodels/VPCSplitPaymentVM;", "Lcom/paytm/android/chat/base/VPCBaseViewModel;", "LY2/ItX6BnZf;", "Lcom/paytm/android/chat/viewmodels/ANdw3bYe;", "splitDetail", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "repository", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "sharedPrefUtil", "Le3/LNd998w;", "utilityUseCase", "Lcom/paytm/android/chat/AAnYcst;", "chatCommunicator", "<init>", "(Lcom/paytm/android/chat/viewmodels/ANdw3bYe;Lcom/paytm/android/chat/data/repository/RFQ3AA8;Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;Le3/LNd998w;Lcom/paytm/android/chat/AAnYcst;)V", "", "memberSBId", "creatorUserId", "", "adminSBIds", "Lcom/paytm/android/chat/viewmodels/RFQ3AA8;", "hOufK", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/paytm/android/chat/viewmodels/RFQ3AA8;", "Lw2/U080F;", "channel", "LG2/VI3TfJlk;", "member", "", "isCreator", "isMe", "memberType", "LB2/XbU7b;", "xaBTL6e", "(Lw2/U080F;LG2/VI3TfJlk;ZZLcom/paytm/android/chat/viewmodels/RFQ3AA8;)LB2/XbU7b;", "jG8vLKI", "()Z", "", "zqwV0", "(Lw2/U080F;)V", "lLajV96G", "()V", "xh7Miikf", "isAutoSplitEnabled", "", "strSplitAmount", "splitModel", "nuVNgEgU", "(ZDLB2/XbU7b;)V", "jcL6PiUV", "lAA5v0F", "uniqueId", "previousSplitAmount", "kHUok5hr", "(Ljava/lang/String;DD)V", "fxjjp3L", "zY0gbzI", "Lh2/TPlO3;", PaytmDbTables$ContactLogColumns.USER, "o8XBpFs", "(Lh2/TPlO3;)V", "uGNMI", "eeGvX4e", p497q7.SFMiYa.INTENT_QUERY, "mnnFu", "(Ljava/lang/String;)V", "nTsRtF9", "ahxwvx7", "eGN7m5", "fdmP9GD", "Lcom/paytm/android/chat/viewmodels/ANdw3bYe;", "vskcqLTQ", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "pz7TsV", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "dNE3s", "Le3/LNd998w;", "i2VlO", "Z", "isMathError", "xtQACAHT", "(Z)V", "zigsCJW", "kwniG", "j7Fl83", "isMemberSelectionShown", "ca3iT", p497q7.SFMiYa.DEBIT_BANK, "kYt7w", "()D", "lfkSI", "(D)V", CJRQRScanResultModel.KEY_TOTAL_AMOUNT, "bBHqyf", "getEditedAmount", "setEditedAmount", "editedAmount", "xnFvJEz", "Ljava/lang/String;", "aaT6EaG", "()Ljava/lang/String;", "ytuWpJ", "groupName", "cOkM2", "gUh8W", "rFPiQv6", "splitName", "sRtu3PUY", "getGroupImage", "ygu2r", "groupImage", "ytgMq", "rOicYIrx", "mbqfW", "channelUrl", "Lcom/paytm/android/chat/activity/groups/TPlO3;", "lw3QOa", "Lcom/paytm/android/chat/activity/groups/TPlO3;", "m8rcW6", "()Lcom/paytm/android/chat/activity/groups/TPlO3;", "ywA25jds", "(Lcom/paytm/android/chat/activity/groups/TPlO3;)V", "mode", "Lcom/paytm/android/chat/activity/groups/Q5YIo;", "qLTwSRg", "Lcom/paytm/android/chat/activity/groups/Q5YIo;", "rJZoEBN", "()Lcom/paytm/android/chat/activity/groups/Q5YIo;", "setSource", "(Lcom/paytm/android/chat/activity/groups/Q5YIo;)V", "source", "kEFka3", "dQccS3", "aJzbOa5L", "externalSource", "nhkrxQ", "Lw2/U080F;", "cS1hSU", "()Lw2/U080F;", "mtvoSHYx", "mChannel", "gzG2nSGx", "lJEvO", "setRemainingAmount", "remainingAmount", "aunfN", "Ljava/util/List;", "rGuJugJ", "()Ljava/util/List;", "mpAwBV", "(Ljava/util/List;)V", "groupMemberList", "Lcom/paytm/android/chat/viewmodels/HicDZW;", "lxTJQA", "Lcom/paytm/android/chat/viewmodels/HicDZW;", "splitUseCase", "Lcom/paytm/android/chat/usecase/HicDZW;", "c7YX1WU9", "Lcom/paytm/android/chat/usecase/HicDZW;", "memberSelectionUseCase", "Lkotlinx/coroutines/IDClkQ0;", "unpHX", "Lkotlinx/coroutines/IDClkQ0;", "splitObservationJob", "value", "jac3rpKK", "vtWRdB6", "canContinue", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPCSplitPaymentVM extends VPCBaseViewModel<Y2.ItX6BnZf> {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public List groupMemberList;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public double editedAmount;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public com.paytm.android.chat.usecase.HicDZW memberSelectionUseCase;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String splitName;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public double totalAmount;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final p126e3.LNd998w utilityUseCase;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final ANdw3bYe splitDetail;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public double remainingAmount;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean isMathError;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public boolean canContinue;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public String externalSource;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public com.paytm.android.chat.activity.groups.TPlO3 mode;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public com.paytm.android.chat.viewmodels.HicDZW splitUseCase;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public p672w2.U080F mChannel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefUtil;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public com.paytm.android.chat.activity.groups.Q5YIo source;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public String groupImage;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 splitObservationJob;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.repository.RFQ3AA8 repository;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String groupName;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public String channelUrl;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean isMemberSelectionShown;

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
            return VPCSplitPaymentVM.this.new AAnYcst(this.$request, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
        
            if (r7 == r0) goto L28;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                Method dump skipped, instruction units count: 215
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCSplitPaymentVM.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isAutoSplitEnabled;
        final /* synthetic */ B2.XbU7b $splitModel;
        final /* synthetic */ double $strSplitAmount;
        int label;
        final /* synthetic */ VPCSplitPaymentVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(double d10, VPCSplitPaymentVM vPCSplitPaymentVM, boolean z10, B2.XbU7b xbU7b, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$strSplitAmount = d10;
            this.this$0 = vPCSplitPaymentVM;
            this.$isAutoSplitEnabled = z10;
            this.$splitModel = xbU7b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GU39Hcg(this.$strSplitAmount, this.this$0, this.$isAutoSplitEnabled, this.$splitModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.paytm.android.chat.viewmodels.HicDZW hicDZW;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                double dIvfTYNl = com.paytm.android.chat.utils.ItX6BnZf.ivfTYNl(Boxing.boxDouble(this.$strSplitAmount), 0, null, 3, null);
                com.paytm.android.chat.viewmodels.HicDZW hicDZW2 = this.this$0.splitUseCase;
                if (hicDZW2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("splitUseCase");
                    hicDZW = null;
                } else {
                    hicDZW = hicDZW2;
                }
                boolean z10 = this.$isAutoSplitEnabled;
                B2.XbU7b xbU7b = this.$splitModel;
                this.label = 1;
                if (hicDZW.eLbhX59K(z10, dIvfTYNl, xbU7b, this) == coroutine_suspended) {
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
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPCSplitPaymentVM njNibPNp;

            public AAnYcst(VPCSplitPaymentVM vPCSplitPaymentVM) {
                this.njNibPNp = vPCSplitPaymentVM;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(com.paytm.android.chat.viewmodels.GU39Hcg gU39Hcg, Continuation continuation) {
                this.njNibPNp.mdZSo(new Y2.ItX6BnZf.Bv3FS(gU39Hcg));
                this.njNibPNp.xtQACAHT(gU39Hcg.ivfTYNl());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(com.paytm.android.chat.viewmodels.GU39Hcg gU39Hcg, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(gU39Hcg, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (kotlinx.coroutines.VX4rr.aXYSYCVY(50L, this) == coroutine_suspended) {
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
        }

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCSplitPaymentVM.this.new HicDZW(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
        
            if (r7.collect(r1, r6) == r0) goto L21;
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
                java.lang.String r2 = "splitUseCase"
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L21
                if (r1 == r4) goto L1d
                if (r1 != r3) goto L15
                kotlin.ResultKt.throwOnFailure(r7)
                goto L62
            L15:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1d:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L39
            L21:
                kotlin.ResultKt.throwOnFailure(r7)
                com.paytm.android.chat.viewmodels.VPCSplitPaymentVM r7 = com.paytm.android.chat.viewmodels.VPCSplitPaymentVM.this
                com.paytm.android.chat.viewmodels.HicDZW r7 = com.paytm.android.chat.viewmodels.VPCSplitPaymentVM.t6NhO2(r7)
                if (r7 != 0) goto L30
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r7 = r5
            L30:
                r6.label = r4
                java.lang.Object r7 = r7.oZ7qYn(r6)
                if (r7 != r0) goto L39
                goto L61
            L39:
                com.paytm.android.chat.viewmodels.VPCSplitPaymentVM r7 = com.paytm.android.chat.viewmodels.VPCSplitPaymentVM.this
                com.paytm.android.chat.viewmodels.HicDZW r7 = com.paytm.android.chat.viewmodels.VPCSplitPaymentVM.t6NhO2(r7)
                if (r7 != 0) goto L45
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r7 = r5
            L45:
                kotlinx.coroutines.flow.HicDZW r7 = r7.zDWsfFRp()
                com.paytm.android.chat.viewmodels.VPCSplitPaymentVM$HicDZW$MY3jR r1 = new com.paytm.android.chat.viewmodels.VPCSplitPaymentVM$HicDZW$MY3jR
                r1.<init>(r5)
                kotlinx.coroutines.flow.HicDZW r7 = kotlinx.coroutines.flow.Lx1jI.rrOpSI(r7, r1)
                com.paytm.android.chat.viewmodels.VPCSplitPaymentVM$HicDZW$AAnYcst r1 = new com.paytm.android.chat.viewmodels.VPCSplitPaymentVM$HicDZW$AAnYcst
                com.paytm.android.chat.viewmodels.VPCSplitPaymentVM r2 = com.paytm.android.chat.viewmodels.VPCSplitPaymentVM.this
                r1.<init>(r2)
                r6.label = r3
                java.lang.Object r7 = r7.collect(r1, r6)
                if (r7 != r0) goto L62
            L61:
                return r0
            L62:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCSplitPaymentVM.HicDZW.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return VPCSplitPaymentVM.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.viewmodels.HicDZW hicDZW = VPCSplitPaymentVM.this.splitUseCase;
                if (hicDZW == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("splitUseCase");
                    hicDZW = null;
                }
                this.label = 1;
                if (hicDZW.rjljd6i(this) == coroutine_suspended) {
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
    public static final class MY3jR {
        public final G2.VI3TfJlk aXYSYCVY;
        public final boolean eLbhX59K;
        public final p672w2.U080F eszJ2B0a;
        public final com.paytm.android.chat.viewmodels.RFQ3AA8 ivfTYNl;
        public final boolean zDWsfFRp;

        public MY3jR(p672w2.U080F channel, G2.VI3TfJlk member, boolean z10, boolean z11, com.paytm.android.chat.viewmodels.RFQ3AA8 memberType) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(member, "member");
            Intrinsics.checkNotNullParameter(memberType, "memberType");
            this.eszJ2B0a = channel;
            this.aXYSYCVY = member;
            this.eLbhX59K = z10;
            this.zDWsfFRp = z11;
            this.ivfTYNl = memberType;
        }

        public final G2.VI3TfJlk aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final com.paytm.android.chat.viewmodels.RFQ3AA8 eLbhX59K() {
            return this.ivfTYNl;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && this.eLbhX59K == mY3jR.eLbhX59K && this.zDWsfFRp == mY3jR.zDWsfFRp && this.ivfTYNl == mY3jR.ivfTYNl;
        }

        public final p672w2.U080F eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + this.ivfTYNl.hashCode();
        }

        public final boolean ivfTYNl() {
            return this.zDWsfFRp;
        }

        public String toString() {
            return "SplitMemberModel(channel=" + this.eszJ2B0a + ", member=" + this.aXYSYCVY + ", isCreator=" + this.eLbhX59K + ", isMe=" + this.zDWsfFRp + ", memberType=" + this.ivfTYNl + ")";
        }

        public final boolean zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ p672w2.U080F $channel;
            int label;
            final /* synthetic */ VPCSplitPaymentVM this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(VPCSplitPaymentVM vPCSplitPaymentVM, p672w2.U080F u080f, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = vPCSplitPaymentVM;
                this.$channel = u080f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, this.$channel, continuation);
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
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.this$0.repository;
                String strMyMyVU = this.$channel.myMyVU();
                this.label = 1;
                Object objEImdmIyv = rfq3aa8.eImdmIyv(strMyMyVU, this);
                return objEImdmIyv == coroutine_suspended ? coroutine_suspended : objEImdmIyv;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<p552s2.XbU7b>> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ p672w2.U080F $channel;
            int label;
            final /* synthetic */ VPCSplitPaymentVM this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCSplitPaymentVM vPCSplitPaymentVM, p672w2.U080F u080f, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCSplitPaymentVM;
                this.$channel = u080f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$channel, continuation);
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
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.this$0.repository;
                String strMyMyVU = this.$channel.myMyVU();
                this.label = 1;
                Object objZDWsfFRp = rfq3aa8.zDWsfFRp(strMyMyVU, this);
                return objZDWsfFRp == coroutine_suspended ? coroutine_suspended : objZDWsfFRp;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<p552s2.LNd998w>> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$2(List list, G2.VI3TfJlk vI3TfJlk) {
            return !CollectionsKt.contains(list, vI3TfJlk.aXYSYCVY());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$3(Function1 function1, Object obj) {
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$4(List list, p552s2.XbU7b xbU7b) {
            return !list.contains(xbU7b.eLbhX59K());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$5(Function1 function1, Object obj) {
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCSplitPaymentVM.this.new N1vNRFSd(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x009a  */
        /* JADX WARN: Code duplicated, block: B:22:0x0118 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:23:0x011a  */
        /* JADX WARN: Code duplicated, block: B:26:0x0164  */
        /* JADX WARN: Code duplicated, block: B:30:0x017a  */
        /* JADX WARN: Code duplicated, block: B:36:0x01a0 A[LOOP:5: B:34:0x019a->B:36:0x01a0, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:40:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:44:0x01fe A[LOOP:0: B:42:0x01f8->B:44:0x01fe, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:48:0x022d A[LOOP:1: B:46:0x0227->B:48:0x022d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:52:0x0270 A[LOOP:2: B:50:0x026a->B:52:0x0270, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:55:0x029f  */
        /* JADX WARN: Code duplicated, block: B:58:0x02ba  */
        /* JADX WARN: Code duplicated, block: B:64:0x02df  */
        /* JADX WARN: Code duplicated, block: B:66:0x0310  */
        /* JADX WARN: Code duplicated, block: B:70:0x0329  */
        /* JADX WARN: Code duplicated, block: B:75:0x034f  */
        /* JADX WARN: Code duplicated, block: B:78:0x0363  */
        /* JADX WARN: Code duplicated, block: B:82:0x037d  */
        /* JADX WARN: Code duplicated, block: B:85:0x038c  */
        /* JADX WARN: Code duplicated, block: B:91:0x033f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:93:0x0323 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:96:0x0189 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:98:0x0174 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0089, code lost:
        
            if (r8 == r1) goto L39;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r37) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 916
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCSplitPaymentVM.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ p340l2.AAnYcst $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(p340l2.AAnYcst aAnYcst, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$request = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCSplitPaymentVM.this.new RFQ3AA8(this.$request, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = VPCSplitPaymentVM.this.repository;
                    p340l2.AAnYcst aAnYcst = this.$request;
                    CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
                    this.label = 1;
                    obj = rfq3aa8.rjljd6i(aAnYcst, userFacing, "SplitCreationPage", this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                X2.LNd998w lNd998w = (X2.LNd998w) obj;
                if (Intrinsics.areEqual(lNd998w.getMSuccess(), Boxing.boxBoolean(true))) {
                    VPCSplitPaymentVM.this.mdZSo(Y2.ItX6BnZf.RFQ3AA8.eszJ2B0a);
                    VPCSplitPaymentVM.this.mdZSo(new Y2.ItX6BnZf.JQAVH(Y2.MY3jR.ACTION_COMPLETED));
                } else {
                    VPCSplitPaymentVM.this.mdZSo(new Y2.ItX6BnZf.Lx1jI(false, lNd998w.getMResultMessage(), QrScanSessionLogger.ACTION_OTHERS, 1, null));
                    VPCSplitPaymentVM.this.mdZSo(new Y2.ItX6BnZf.JQAVH(Y2.MY3jR.ACTION_START));
                }
            } catch (Throwable th2) {
                VPCSplitPaymentVM.this.mdZSo(new Y2.ItX6BnZf.JQAVH(Y2.MY3jR.ACTION_START));
                VPCSplitPaymentVM.this.mdZSo(new Y2.ItX6BnZf.Lx1jI(false, th2.getMessage(), "internet issues", 1, null));
                U2.MY3jR mY3jRDUI84 = AppUtilKt.dUI84(th2);
                if (mY3jRDUI84 != null && (mY3jRDUI84.getErrorCode() == 410 || mY3jRDUI84.getErrorCode() == 401 || mY3jRDUI84.getErrorCode() == 403)) {
                    VPCSplitPaymentVM.this.mdZSo(Y2.ItX6BnZf.HicDZW.eszJ2B0a);
                }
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$query = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCSplitPaymentVM.this.new W7Cnq5(this.$query, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (VPCSplitPaymentVM.this.memberSelectionUseCase != null) {
                    com.paytm.android.chat.usecase.HicDZW hicDZW = VPCSplitPaymentVM.this.memberSelectionUseCase;
                    if (hicDZW == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("memberSelectionUseCase");
                        hicDZW = null;
                    }
                    String str = this.$query;
                    this.label = 1;
                    obj = hicDZW.ivfTYNl(str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.paytm.android.chat.usecase.GU39Hcg gU39Hcg = (com.paytm.android.chat.usecase.GU39Hcg) obj;
            VPCSplitPaymentVM.this.mdZSo(new Y2.ItX6BnZf.N1vNRFSd(gU39Hcg.zDWsfFRp(), gU39Hcg.eszJ2B0a(), gU39Hcg.aXYSYCVY(), gU39Hcg.eLbhX59K()));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return VPCSplitPaymentVM.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.viewmodels.HicDZW hicDZW = VPCSplitPaymentVM.this.splitUseCase;
                if (hicDZW == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("splitUseCase");
                    hicDZW = null;
                }
                this.label = 1;
                if (hicDZW.ivfTYNl(this) == coroutine_suspended) {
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
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPCSplitPaymentVM(ANdw3bYe splitDetail, com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefUtil, p126e3.LNd998w utilityUseCase, com.paytm.android.chat.AAnYcst chatCommunicator) {
        super(chatCommunicator);
        Intrinsics.checkNotNullParameter(splitDetail, "splitDetail");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(sharedPrefUtil, "sharedPrefUtil");
        Intrinsics.checkNotNullParameter(utilityUseCase, "utilityUseCase");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        this.splitDetail = splitDetail;
        this.repository = repository;
        this.sharedPrefUtil = sharedPrefUtil;
        this.utilityUseCase = utilityUseCase;
        this.groupName = "";
        this.splitName = "";
        this.groupImage = "";
        this.channelUrl = "";
        this.mode = splitDetail.ivfTYNl();
        this.source = splitDetail.dUI84();
        this.externalSource = "";
        this.groupMemberList = CollectionsKt.emptyList();
    }

    public static final Unit lRish(VPCSplitPaymentVM vPCSplitPaymentVM, Throwable th2) {
        vPCSplitPaymentVM.canContinue = true;
        return Unit.INSTANCE;
    }

    public final void aJzbOa5L(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.externalSource = str;
    }

    /* JADX INFO: renamed from: aaT6EaG, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    public final void ahxwvx7() {
        this.isMemberSelectionShown = false;
        this.remainingAmount = 0.0d;
        this.editedAmount = 0.0d;
    }

    /* JADX INFO: renamed from: cS1hSU, reason: from getter */
    public final p672w2.U080F getMChannel() {
        return this.mChannel;
    }

    /* JADX INFO: renamed from: dQccS3, reason: from getter */
    public final String getExternalSource() {
        return this.externalSource;
    }

    public final boolean eGN7m5() {
        com.paytm.android.chat.activity.groups.TPlO3 tPlO3 = this.mode;
        return tPlO3 == com.paytm.android.chat.activity.groups.TPlO3.VIA_CHAT_WINDOW_SPLIT_BUTTON || tPlO3 == com.paytm.android.chat.activity.groups.TPlO3.VIA_EXISTING_GROUP;
    }

    public final void eeGvX4e() {
        com.paytm.android.chat.usecase.HicDZW hicDZW = this.memberSelectionUseCase;
        if (hicDZW != null) {
            if (hicDZW == null) {
                Intrinsics.throwUninitializedPropertyAccessException("memberSelectionUseCase");
                hicDZW = null;
            }
            com.paytm.android.chat.usecase.GU39Hcg gU39HcgZDWsfFRp = hicDZW.zDWsfFRp(this.sharedPrefUtil.getUserId());
            mdZSo(new Y2.ItX6BnZf.N1vNRFSd(gU39HcgZDWsfFRp.zDWsfFRp(), gU39HcgZDWsfFRp.eszJ2B0a(), gU39HcgZDWsfFRp.aXYSYCVY(), gU39HcgZDWsfFRp.eLbhX59K()));
        }
    }

    public final void fxjjp3L() {
        p340l2.AAnYcst aAnYcst;
        if (jG8vLKI()) {
            if (this.splitName.length() == 0) {
                String str = this.channelUrl;
                String strValueOf = String.valueOf(this.totalAmount);
                com.paytm.android.chat.viewmodels.HicDZW hicDZW = this.splitUseCase;
                if (hicDZW == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("splitUseCase");
                    hicDZW = null;
                }
                aAnYcst = new p340l2.AAnYcst(str, strValueOf, hicDZW.dUI84(this.sharedPrefUtil.getUserId()));
            } else {
                String str2 = this.channelUrl;
                String strValueOf2 = String.valueOf(this.totalAmount);
                String str3 = this.splitName;
                com.paytm.android.chat.viewmodels.HicDZW hicDZW2 = this.splitUseCase;
                if (hicDZW2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("splitUseCase");
                    hicDZW2 = null;
                }
                aAnYcst = new p340l2.AAnYcst(str2, strValueOf2, str3, hicDZW2.dUI84(this.sharedPrefUtil.getUserId()));
            }
            mdZSo(new Y2.ItX6BnZf.JQAVH(Y2.MY3jR.LOADING));
            BaseViewModel.wsnPLH(this, null, new RFQ3AA8(aAnYcst, null), 1, null);
        }
    }

    /* JADX INFO: renamed from: gUh8W, reason: from getter */
    public final String getSplitName() {
        return this.splitName;
    }

    public final com.paytm.android.chat.viewmodels.RFQ3AA8 hOufK(String memberSBId, String creatorUserId, List adminSBIds) {
        if (memberSBId == null) {
            return com.paytm.android.chat.viewmodels.RFQ3AA8.Member;
        }
        if (adminSBIds.contains(memberSBId)) {
            return (creatorUserId == null || !Intrinsics.areEqual(creatorUserId, memberSBId)) ? com.paytm.android.chat.viewmodels.RFQ3AA8.Admin : com.paytm.android.chat.viewmodels.RFQ3AA8.SuperAdmin;
        }
        return com.paytm.android.chat.viewmodels.RFQ3AA8.Member;
    }

    public final void j7Fl83(boolean z10) {
        this.isMemberSelectionShown = z10;
    }

    public final boolean jG8vLKI() {
        com.paytm.android.chat.viewmodels.HicDZW hicDZW = this.splitUseCase;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splitUseCase");
            hicDZW = null;
        }
        if (!hicDZW.eszJ2B0a()) {
            mdZSo(Y2.ItX6BnZf.W7Cnq5.eszJ2B0a);
            return false;
        }
        if (!this.isMathError) {
            return true;
        }
        mdZSo(new Y2.ItX6BnZf.Lx1jI(true, null, "Uneven Amount", 2, null));
        mdZSo(new Y2.ItX6BnZf.JQAVH(Y2.MY3jR.ACTION_START));
        return false;
    }

    public final void jcL6PiUV() {
        BaseViewModel.wsnPLH(this, null, new XbU7b(null), 1, null);
    }

    public final void kHUok5hr(String uniqueId, double strSplitAmount, double previousSplitAmount) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        com.paytm.android.chat.viewmodels.HicDZW hicDZW = null;
        double dIvfTYNl = com.paytm.android.chat.utils.ItX6BnZf.ivfTYNl(Double.valueOf(strSplitAmount), 0, null, 3, null);
        com.paytm.android.chat.viewmodels.HicDZW hicDZW2 = this.splitUseCase;
        if (hicDZW2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splitUseCase");
        } else {
            hicDZW = hicDZW2;
        }
        mdZSo(new Y2.ItX6BnZf.GU39Hcg(hicDZW.osx7Pl0E(uniqueId, dIvfTYNl)));
    }

    /* JADX INFO: renamed from: kYt7w, reason: from getter */
    public final double getTotalAmount() {
        return this.totalAmount;
    }

    /* JADX INFO: renamed from: kwniG, reason: from getter */
    public final boolean getIsMemberSelectionShown() {
        return this.isMemberSelectionShown;
    }

    public final void lAA5v0F() {
        BaseViewModel.wsnPLH(this, null, new LNd998w(null), 1, null);
    }

    /* JADX INFO: renamed from: lJEvO, reason: from getter */
    public final double getRemainingAmount() {
        return this.remainingAmount;
    }

    public final void lLajV96G() {
        mdZSo(new Y2.ItX6BnZf.JQAVH(Y2.MY3jR.LOADING));
        q621agW(p310k3.MY3jR.eszJ2B0a(), new N1vNRFSd(null)).q1ORKN(new Function1() { // from class: com.paytm.android.chat.viewmodels.SiyNFU
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCSplitPaymentVM.lRish(this.njNibPNp, (Throwable) obj);
            }
        });
    }

    public final void lfkSI(double d10) {
        this.totalAmount = d10;
    }

    /* JADX INFO: renamed from: m8rcW6, reason: from getter */
    public final com.paytm.android.chat.activity.groups.TPlO3 getMode() {
        return this.mode;
    }

    public final void mbqfW(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channelUrl = str;
    }

    public final void mnnFu(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        BaseViewModel.wsnPLH(this, null, new W7Cnq5(query, null), 1, null);
    }

    public final void mpAwBV(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.groupMemberList = list;
    }

    public final void mtvoSHYx(p672w2.U080F u080f) {
        this.mChannel = u080f;
    }

    public final void nTsRtF9() {
        com.paytm.android.chat.usecase.HicDZW hicDZW = this.memberSelectionUseCase;
        if (hicDZW != null) {
            if (hicDZW == null) {
                Intrinsics.throwUninitializedPropertyAccessException("memberSelectionUseCase");
                hicDZW = null;
            }
            String userId = this.sharedPrefUtil.getUserId();
            p672w2.U080F u080f = this.mChannel;
            this.groupMemberList = hicDZW.eszJ2B0a(userId, u080f != null ? u080f.oG3PNj() : null);
        }
    }

    public final void nuVNgEgU(boolean isAutoSplitEnabled, double strSplitAmount, B2.XbU7b splitModel) {
        Intrinsics.checkNotNullParameter(splitModel, "splitModel");
        BaseViewModel.wsnPLH(this, null, new GU39Hcg(strSplitAmount, this, isAutoSplitEnabled, splitModel, null), 1, null);
    }

    public final void o8XBpFs(p217h2.TPlO3 user) {
        Intrinsics.checkNotNullParameter(user, "user");
        com.paytm.android.chat.usecase.HicDZW hicDZW = this.memberSelectionUseCase;
        if (hicDZW != null) {
            if (hicDZW == null) {
                Intrinsics.throwUninitializedPropertyAccessException("memberSelectionUseCase");
                hicDZW = null;
            }
            com.paytm.android.chat.usecase.GU39Hcg gU39HcgAXYSYCVY = hicDZW.aXYSYCVY(user);
            mdZSo(new Y2.ItX6BnZf.N1vNRFSd(gU39HcgAXYSYCVY.zDWsfFRp(), gU39HcgAXYSYCVY.eszJ2B0a(), gU39HcgAXYSYCVY.aXYSYCVY(), gU39HcgAXYSYCVY.eLbhX59K()));
        }
    }

    public final void rFPiQv6(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.splitName = str;
    }

    /* JADX INFO: renamed from: rGuJugJ, reason: from getter */
    public final List getGroupMemberList() {
        return this.groupMemberList;
    }

    /* JADX INFO: renamed from: rJZoEBN, reason: from getter */
    public final com.paytm.android.chat.activity.groups.Q5YIo getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: rOicYIrx, reason: from getter */
    public final String getChannelUrl() {
        return this.channelUrl;
    }

    public final void uGNMI() {
        com.paytm.android.chat.usecase.HicDZW hicDZW = this.memberSelectionUseCase;
        if (hicDZW != null) {
            if (hicDZW == null) {
                Intrinsics.throwUninitializedPropertyAccessException("memberSelectionUseCase");
                hicDZW = null;
            }
            com.paytm.android.chat.usecase.GU39Hcg gU39HcgELbhX59K = hicDZW.eLbhX59K();
            mdZSo(new Y2.ItX6BnZf.N1vNRFSd(gU39HcgELbhX59K.zDWsfFRp(), gU39HcgELbhX59K.eszJ2B0a(), gU39HcgELbhX59K.aXYSYCVY(), gU39HcgELbhX59K.eLbhX59K()));
        }
    }

    /* JADX INFO: renamed from: vtWRdB6, reason: from getter */
    public final boolean getCanContinue() {
        return this.canContinue;
    }

    public final B2.XbU7b xaBTL6e(p672w2.U080F channel, G2.VI3TfJlk member, boolean isCreator, boolean isMe, com.paytm.android.chat.viewmodels.RFQ3AA8 memberType) {
        String strELbhX59K;
        G2.VI3TfJlk vI3TfJlk;
        String strJAM6dcNA;
        p701x2.LNd998w lNd998wOG3PNj = channel.oG3PNj();
        if (isMe) {
            strELbhX59K = this.sharedPrefUtil.getMobileNumber();
            if (StringsKt.isBlank(strELbhX59K)) {
                strELbhX59K = member.e13FQ6();
            }
        } else {
            strELbhX59K = lNd998wOG3PNj.eLbhX59K(member.aXYSYCVY());
        }
        String strOsx7Pl0E = isMe ? com.paytm.android.chat.utils.GU39Hcg.osx7Pl0E(this.utilityUseCase.dUI84(), this.sharedPrefUtil.getMobileNumber()) : channel.oG3PNj().zPJpxWz(member.aXYSYCVY());
        if (isMe) {
            vI3TfJlk = member;
            strJAM6dcNA = vI3TfJlk.ajI4U(channel.fIz14cTt(), member.ydGaB1bU());
            if (strJAM6dcNA == null) {
                strJAM6dcNA = this.utilityUseCase.yxejkub();
            }
        } else {
            vI3TfJlk = member;
            strJAM6dcNA = lNd998wOG3PNj.jAM6dcNA(vI3TfJlk.aXYSYCVY());
        }
        String strOZ7qYn = isMe ? "You" : lNd998wOG3PNj.oZ7qYn(vI3TfJlk.aXYSYCVY());
        String strAXYSYCVY = vI3TfJlk.aXYSYCVY();
        String str = strAXYSYCVY == null ? "" : strAXYSYCVY;
        String strAXYSYCVY2 = vI3TfJlk.aXYSYCVY();
        return new B2.XbU7b(str, strAXYSYCVY2 == null ? "" : strAXYSYCVY2, strOZ7qYn == null ? "" : strOZ7qYn, String.valueOf(strELbhX59K), strOsx7Pl0E == null ? "" : strOsx7Pl0E, strJAM6dcNA == null ? "" : strJAM6dcNA, 0.0d, null, false, false, false, false, isCreator, isMe, false, null, lNd998wOG3PNj.osx7Pl0E(vI3TfJlk.aXYSYCVY()), false, null, vI3TfJlk.rE2D9ww(), memberType, 446400, null);
    }

    public final void xh7Miikf() {
        this.splitUseCase = Lx1jI.eszJ2B0a(this.totalAmount, CollectionsKt.sorted(this.groupMemberList), p310k3.MY3jR.eszJ2B0a());
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.splitObservationJob;
        if (iDClkQ0 == null && iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.splitObservationJob = BaseViewModel.wsnPLH(this, null, new HicDZW(null), 1, null);
    }

    public final void xtQACAHT(boolean z10) {
        this.isMathError = z10;
    }

    public final void ygu2r(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupImage = str;
    }

    public final void ytuWpJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupName = str;
    }

    public final void ywA25jds(com.paytm.android.chat.activity.groups.TPlO3 tPlO3) {
        Intrinsics.checkNotNullParameter(tPlO3, "<set-?>");
        this.mode = tPlO3;
    }

    public final void zY0gbzI() {
        if (jG8vLKI()) {
            List list = this.groupMemberList;
            ArrayList<B2.XbU7b> arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((B2.XbU7b) obj).eTQUrp()) {
                    arrayList.add(obj);
                }
            }
            p309k2.MY3jR mY3jR = new p309k2.MY3jR();
            mY3jR.setCoverImage(this.groupImage);
            mY3jR.setName(this.groupName);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            for (B2.XbU7b xbU7b : arrayList) {
                p309k2.LNd998w lNd998w = new p309k2.LNd998w();
                lNd998w.setName(xbU7b.qLLw0g());
                lNd998w.setIdentifier(xbU7b.uYRSwDm());
                lNd998w.setType("MOBILE_NUMBER");
                arrayList2.add(lNd998w);
            }
            mY3jR.setParticipants(arrayList2);
            mdZSo(new Y2.ItX6BnZf.JQAVH(Y2.MY3jR.LOADING));
            BaseViewModel.wsnPLH(this, null, new AAnYcst(mY3jR, null), 1, null);
        }
    }

    public final void zqwV0(p672w2.U080F channel) {
        com.paytm.android.chat.viewmodels.HicDZW hicDZW;
        List listOqgjooY = channel.oqgjooY();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listOqgjooY, 10)), 16));
        for (Object obj : listOqgjooY) {
            linkedHashMap.put(((G2.VI3TfJlk) obj).e13FQ6(), obj);
        }
        List list = this.groupMemberList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (true) {
            hicDZW = null;
            if (!it2.hasNext()) {
                break;
            }
            B2.XbU7b xbU7bDUI84 = (B2.XbU7b) it2.next();
            if (!xbU7bDUI84.eTQUrp()) {
                G2.VI3TfJlk vI3TfJlk = (G2.VI3TfJlk) linkedHashMap.get(xbU7bDUI84.uYRSwDm());
                String strAXYSYCVY = vI3TfJlk != null ? vI3TfJlk.aXYSYCVY() : null;
                String strUYRSwDm = xbU7bDUI84.uYRSwDm();
                if (strAXYSYCVY == null) {
                    strAXYSYCVY = "";
                }
                xbU7bDUI84 = B2.XbU7b.dUI84(xbU7bDUI84, strUYRSwDm, strAXYSYCVY, null, null, null, null, 0.0d, null, false, false, false, false, false, false, false, null, false, false, null, false, null, 2097148, null);
            }
            arrayList.add(xbU7bDUI84);
        }
        this.groupMemberList = arrayList;
        com.paytm.android.chat.viewmodels.HicDZW hicDZW2 = this.splitUseCase;
        if (hicDZW2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splitUseCase");
        } else {
            hicDZW = hicDZW2;
        }
        hicDZW.aXYSYCVY(linkedHashMap);
    }
}
