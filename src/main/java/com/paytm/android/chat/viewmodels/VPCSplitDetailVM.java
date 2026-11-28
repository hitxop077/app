package com.paytm.android.chat.viewmodels;

import android.app.Activity;
import com.paytm.android.chat.base.BaseViewModel;
import com.paytm.android.chat.base.VPCBaseViewModel;
import com.paytm.android.chat.data.models.messages.MessagePaymentStatus;
import com.paytm.android.chat.data.models.messages.SplitDataBean;
import com.paytm.android.chat.data.models.messages.SplitStatus;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.CJRNetworkConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail;
import p340l2.UpdateSplitRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bu\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0001\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\b\u0010(\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\b\u0012\u0004\u0012\u00020-0)H\u0002¢\u0006\u0004\b.\u0010/J \u00103\u001a\u00020!2\u0006\u00100\u001a\u00020*2\u0006\u00102\u001a\u000201H\u0082@¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0002¢\u0006\u0004\b6\u00107J\u0015\u0010:\u001a\b\u0012\u0004\u0012\u00020908H\u0002¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020908H\u0002¢\u0006\u0004\b<\u0010;J\u000f\u0010=\u001a\u000201H\u0002¢\u0006\u0004\b=\u0010>J7\u0010F\u001a\u00020!2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020$2\b\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010%\u001a\u00020$2\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020!¢\u0006\u0004\bH\u0010IJ\u0015\u0010K\u001a\u00020!2\u0006\u0010A\u001a\u00020J¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020!¢\u0006\u0004\bM\u0010IJ\u0015\u0010O\u001a\u00020!2\u0006\u0010N\u001a\u000205¢\u0006\u0004\bO\u0010PJ\u0015\u0010R\u001a\u00020!2\u0006\u0010Q\u001a\u000201¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020!¢\u0006\u0004\bT\u0010IJ\r\u0010U\u001a\u00020!¢\u0006\u0004\bU\u0010IJ\u0015\u0010W\u001a\u00020!2\u0006\u0010V\u001a\u00020$¢\u0006\u0004\bW\u0010XJ\u0015\u0010Y\u001a\u00020!2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\bY\u0010XJ\u0015\u0010\\\u001a\u00020!2\u0006\u0010[\u001a\u00020Z¢\u0006\u0004\b\\\u0010]J\u001b\u0010_\u001a\u0002012\f\u0010^\u001a\b\u0012\u0004\u0012\u00020908¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020!H\u0014¢\u0006\u0004\ba\u0010IR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u001c\u0010|\u001a\b\u0012\u0004\u0012\u000209088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R%\u00100\u001a\u00020*8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0019\u0010\u0085\u0001\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R*\u0010\u008b\u0001\u001a\u00020$2\u0007\u0010\u0086\u0001\u001a\u00020$8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R*\u0010\u008e\u0001\u001a\u00020$2\u0007\u0010\u0086\u0001\u001a\u00020$8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u0088\u0001\u001a\u0006\b\u008d\u0001\u0010\u008a\u0001R,\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R,\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0091\u0001\u001a\u0006\b\u0098\u0001\u0010\u0093\u0001\"\u0006\b\u0099\u0001\u0010\u0095\u0001R'\u0010\u009f\u0001\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0005\b\u009d\u0001\u0010>\"\u0005\b\u009e\u0001\u0010SR'\u0010£\u0001\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b \u0001\u0010\u009c\u0001\u001a\u0005\b¡\u0001\u0010>\"\u0005\b¢\u0001\u0010SR?\u0010¬\u0001\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010$0¤\u0001j\u000b\u0012\u0006\u0012\u0004\u0018\u00010$`¥\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R\u001b\u0010®\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010\u0088\u0001R\u001c\u0010°\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010\u0091\u0001R'\u0010´\u0001\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b±\u0001\u0010\u009c\u0001\u001a\u0005\b²\u0001\u0010>\"\u0005\b³\u0001\u0010SR)\u0010·\u0001\u001a\u0002012\u0007\u0010\u0086\u0001\u001a\u0002018\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bµ\u0001\u0010\u009c\u0001\u001a\u0005\b¶\u0001\u0010>R\u0013\u0010¹\u0001\u001a\u0002058F¢\u0006\u0007\u001a\u0005\b¸\u0001\u00107R\u0013\u0010»\u0001\u001a\u0002058F¢\u0006\u0007\u001a\u0005\bº\u0001\u00107R\u0014\u0010½\u0001\u001a\u00020$8F¢\u0006\b\u001a\u0006\b¼\u0001\u0010\u008a\u0001¨\u0006¾\u0001"}, d2 = {"Lcom/paytm/android/chat/viewmodels/VPCSplitDetailVM;", "Lcom/paytm/android/chat/base/VPCBaseViewModel;", "LY2/AliKj1I;", "Lcom/paytm/android/chat/viewmodels/ANdw3bYe;", "splitDetail", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "repository", "Ld3/LNd998w;", "preloadMtAnalytics", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "syncManager", "Lcom/paytm/android/chat/usecase/Gyx10a;", "resolvePaymentTransferDetail", "Lcom/paytm/android/chat/usecase/moneytransfer/W7Cnq5;", "preLoadMoneyTransfer", "Lcom/paytm/android/chat/usecase/moneytransfer/VVpVRy;", "updateBankName", "LR2/N1vNRFSd;", "analyticsManager", "Lcom/paytm/android/chat/usecase/splits/RFQ3AA8;", "getSplits", "Lcom/paytm/android/chat/managers/connectivity/LNd998w;", "nexusManager", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "sharedPrefUtil", "Lkotlinx/coroutines/UjGBKKw;", "defaultDispatcher", "Lcom/paytm/android/chat/AAnYcst;", "chatCommunicator", "<init>", "(Lcom/paytm/android/chat/viewmodels/ANdw3bYe;Lcom/paytm/android/chat/data/repository/RFQ3AA8;Ld3/LNd998w;Lcom/paytm/android/chat/managers/syncing/MY3jR;Lcom/paytm/android/chat/usecase/Gyx10a;Lcom/paytm/android/chat/usecase/moneytransfer/W7Cnq5;Lcom/paytm/android/chat/usecase/moneytransfer/VVpVRy;LR2/N1vNRFSd;Lcom/paytm/android/chat/usecase/splits/RFQ3AA8;Lcom/paytm/android/chat/managers/connectivity/LNd998w;Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;Lkotlinx/coroutines/UjGBKKw;Lcom/paytm/android/chat/AAnYcst;)V", "LY2/Gyx10a;", "state", "", "mpAwBV", "(LY2/Gyx10a;)V", "", "source", "ygu2r", "(LY2/Gyx10a;Ljava/lang/String;)V", "channelUrl", "Lkotlinx/coroutines/flow/HicDZW;", "Lw2/U080F;", "rGuJugJ", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/HicDZW;", "Lcom/paytm/android/chat/data/models/messages/Jg4Z0Io9;", "lfkSI", "()Lkotlinx/coroutines/flow/HicDZW;", "channel", "", "logEvent", "ywA25jds", "(Lw2/U080F;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "gUh8W", "()I", "", "LB2/XbU7b;", "hOufK", "()Ljava/util/List;", "nTsRtF9", "lJEvO", "()Z", "Landroid/app/Activity;", "activity", "id", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;", "receiverDetail", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "sourceTracker", "mbqfW", "(Landroid/app/Activity;Ljava/lang/String;Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;)V", "ytuWpJ", "()V", "", "aaT6EaG", "(J)V", "mnnFu", "position", "xh7Miikf", "(I)V", "selectAll", "mtvoSHYx", "(Z)V", "cS1hSU", "ahxwvx7", "splitName", "jG8vLKI", "(Ljava/lang/String;)V", "aJzbOa5L", "Lcom/paytm/android/chat/data/models/messages/MessagePaymentStatus;", "status", "nuVNgEgU", "(Lcom/paytm/android/chat/data/models/messages/MessagePaymentStatus;)V", "split", "o8XBpFs", "(Ljava/util/List;)Z", "onCleared", "fdmP9GD", "Lcom/paytm/android/chat/viewmodels/ANdw3bYe;", "vskcqLTQ", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "pz7TsV", "Ld3/LNd998w;", "dNE3s", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "i2VlO", "Lcom/paytm/android/chat/usecase/Gyx10a;", "zigsCJW", "Lcom/paytm/android/chat/usecase/moneytransfer/W7Cnq5;", "ca3iT", "Lcom/paytm/android/chat/usecase/moneytransfer/VVpVRy;", "bBHqyf", "LR2/N1vNRFSd;", "xnFvJEz", "Lcom/paytm/android/chat/usecase/splits/RFQ3AA8;", "cOkM2", "Lcom/paytm/android/chat/managers/connectivity/LNd998w;", "sRtu3PUY", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "ytgMq", "Lkotlinx/coroutines/UjGBKKw;", "lw3QOa", "Ljava/util/List;", "groupMembers", "qLTwSRg", "Lw2/U080F;", "m8rcW6", "()Lw2/U080F;", "xtQACAHT", "(Lw2/U080F;)V", "kEFka3", "Lcom/paytm/android/chat/data/models/messages/Jg4Z0Io9;", "splitData", "value", "nhkrxQ", "Ljava/lang/String;", "getSplitId", "()Ljava/lang/String;", "splitId", "gzG2nSGx", "getSplitDescription", "splitDescription", "Lkotlinx/coroutines/IDClkQ0;", "aunfN", "Lkotlinx/coroutines/IDClkQ0;", "getObserveSplitJob", "()Lkotlinx/coroutines/IDClkQ0;", "setObserveSplitJob", "(Lkotlinx/coroutines/IDClkQ0;)V", "observeSplitJob", "lxTJQA", "getResolveSplitDetailsJob", "setResolveSplitDetailsJob", "resolveSplitDetailsJob", "c7YX1WU9", "Z", "eeGvX4e", "j7Fl83", "isCreator", "unpHX", "zqwV0", "setMarkAsPaidEnabled", "isMarkAsPaidEnabled", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "jac3rpKK", "Ljava/util/HashSet;", "eGN7m5", "()Ljava/util/HashSet;", "setSelectedMembersForMarkingAsPaid", "(Ljava/util/HashSet;)V", "selectedMembersForMarkingAsPaid", "egwiL", "payeeId", "hPPIn", "paymentJob", "tEbMphw", "jcL6PiUV", "rFPiQv6", "isSplitDetailMessageFetchFromRemote", "vzUOf", "uGNMI", "isCreatorDeactivated", "rJZoEBN", "membersYetToPay", "kwniG", "totalActiveUser", "kYt7w", "paymentComment", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPCSplitDetailVM extends VPCBaseViewModel<Y2.AliKj1I> {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 observeSplitJob;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final R2.N1vNRFSd analyticsManager;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public boolean isCreator;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final com.paytm.android.chat.managers.connectivity.LNd998w nexusManager;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.moneytransfer.VVpVRy updateBankName;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final com.paytm.android.chat.managers.syncing.MY3jR syncManager;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public String payeeId;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final ANdw3bYe splitDetail;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public String splitDescription;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 paymentJob;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.Gyx10a resolvePaymentTransferDetail;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public HashSet selectedMembersForMarkingAsPaid;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public com.paytm.android.chat.data.models.messages.Jg4Z0Io9 splitData;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public List groupMembers;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 resolveSplitDetailsJob;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public String splitId;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final p097d3.LNd998w preloadMtAnalytics;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public p672w2.U080F channel;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefUtil;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public boolean isSplitDetailMessageFetchFromRemote;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public boolean isMarkAsPaidEnabled;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.repository.RFQ3AA8 repository;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public boolean isCreatorDeactivated;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.splits.RFQ3AA8 getSplits;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final kotlinx.coroutines.UjGBKKw defaultDispatcher;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.moneytransfer.W7Cnq5 preLoadMoneyTransfer;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $splitId;
        final /* synthetic */ UpdateSplitRequest $updateRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, UpdateSplitRequest updateSplitRequest, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$splitId = str;
            this.$updateRequest = updateSplitRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCSplitDetailVM.this.new AAnYcst(this.$splitId, this.$updateRequest, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0089  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AAnYcst aAnYcst;
            Throwable th2;
            U2.MY3jR mY3jRDUI84;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = VPCSplitDetailVM.this.repository;
                    String str = this.$splitId;
                    UpdateSplitRequest updateSplitRequest = this.$updateRequest;
                    CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
                    this.label = 1;
                    aAnYcst = this;
                    try {
                        if (rfq3aa8.zPJpxWz(str, updateSplitRequest, userFacing, "SplitDetailPage", aAnYcst) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th2 = th;
                        VPCSplitDetailVM.this.mdZSo(new Y2.AliKj1I.AAnYcst(Y2.MY3jR.ACTION_START));
                        VPCSplitDetailVM.this.mdZSo(new Y2.AliKj1I.GU39Hcg(String.valueOf(th2.getMessage())));
                        mY3jRDUI84 = AppUtilKt.dUI84(th2);
                        if (mY3jRDUI84 != null) {
                            VPCSplitDetailVM.this.mdZSo(Y2.AliKj1I.Lx1jI.eszJ2B0a);
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    aAnYcst = this;
                    th2 = th;
                    VPCSplitDetailVM.this.mdZSo(new Y2.AliKj1I.AAnYcst(Y2.MY3jR.ACTION_START));
                    VPCSplitDetailVM.this.mdZSo(new Y2.AliKj1I.GU39Hcg(String.valueOf(th2.getMessage())));
                    mY3jRDUI84 = AppUtilKt.dUI84(th2);
                    if (mY3jRDUI84 != null) {
                        VPCSplitDetailVM.this.mdZSo(Y2.AliKj1I.Lx1jI.eszJ2B0a);
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    ResultKt.throwOnFailure(obj);
                    aAnYcst = this;
                } catch (Throwable th5) {
                    th2 = th5;
                    aAnYcst = this;
                    VPCSplitDetailVM.this.mdZSo(new Y2.AliKj1I.AAnYcst(Y2.MY3jR.ACTION_START));
                    VPCSplitDetailVM.this.mdZSo(new Y2.AliKj1I.GU39Hcg(String.valueOf(th2.getMessage())));
                    mY3jRDUI84 = AppUtilKt.dUI84(th2);
                    if (mY3jRDUI84 != null && (mY3jRDUI84.getErrorCode() == 410 || mY3jRDUI84.getErrorCode() == 401 || mY3jRDUI84.getErrorCode() == 403)) {
                        VPCSplitDetailVM.this.mdZSo(Y2.AliKj1I.Lx1jI.eszJ2B0a);
                    }
                }
            }
            VPCSplitDetailVM.this.mdZSo(new Y2.AliKj1I.RFQ3AA8(false, false));
            VPCSplitDetailVM.this.getSelectedMembersForMarkingAsPaid().clear();
            VPCSplitDetailVM.this.mdZSo(new Y2.AliKj1I.AAnYcst(Y2.MY3jR.ACTION_COMPLETED));
            VPCSplitDetailVM.this.mdZSo(Y2.AliKj1I.LNd998w.eszJ2B0a);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            GU39Hcg gU39Hcg = VPCSplitDetailVM.this.new GU39Hcg(continuation);
            gU39Hcg.L$0 = obj;
            return gU39Hcg;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:28:0x00b0 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:39:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:42:0x0106  */
        /* JADX WARN: Code duplicated, block: B:45:0x010e  */
        /* JADX WARN: Code duplicated, block: B:48:0x0123 A[PHI: r11
  0x0123: PHI (r11v42 java.lang.Object) = (r11v41 java.lang.Object), (r11v0 java.lang.Object) binds: [B:46:0x011f, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:50:0x012a  */
        /* JADX WARN: Code duplicated, block: B:51:0x0136  */
        /* JADX WARN: Code duplicated, block: B:53:0x013a  */
        /* JADX WARN: Code duplicated, block: B:56:0x0162  */
        /* JADX WARN: Code duplicated, block: B:57:0x0163 A[Catch: all -> 0x0022, PHI: r1 r11
  0x0163: PHI (r1v28 ??) = (r1v31 ??), (r1v32 ??) binds: [B:55:0x0160, B:8:0x001d] A[DONT_GENERATE, DONT_INLINE]
  0x0163: PHI (r11v52 java.lang.Object) = (r11v50 java.lang.Object), (r11v0 java.lang.Object) binds: [B:55:0x0160, B:8:0x001d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0022, blocks: (B:8:0x001d, B:57:0x0163, B:59:0x0167, B:61:0x016b, B:54:0x013c), top: B:80:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x0167 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:8:0x001d, B:57:0x0163, B:59:0x0167, B:61:0x016b, B:54:0x013c), top: B:80:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x016a  */
        /* JADX WARN: Code duplicated, block: B:66:0x0180  */
        /* JADX WARN: Code duplicated, block: B:69:0x0185  */
        /* JADX WARN: Code duplicated, block: B:73:0x01ab  */
        /* JADX WARN: Code duplicated, block: B:74:0x01c2  */
        /* JADX WARN: Code duplicated, block: B:76:0x01c8  */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00e2, code lost:
        
            if (r11.ywA25jds(r1, false, r10) == r0) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x01a2, code lost:
        
            if (r11.ywA25jds(r1, false, r10) == r0) goto L71;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v28 */
        /* JADX WARN: Type inference failed for: r1v31 */
        /* JADX WARN: Type inference failed for: r1v32 */
        /* JADX WARN: Type inference failed for: r1v33 */
        /* JADX WARN: Type inference failed for: r1v34 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 500
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCSplitDetailVM.GU39Hcg.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $channel;
        final /* synthetic */ boolean $logEvent;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(p672w2.U080F u080f, boolean z10, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$channel = u080f;
            this.$logEvent = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCSplitDetailVM.this.new HicDZW(this.$channel, this.$logEvent, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String s_id;
            String s_n;
            String display_amount;
            HicDZW hicDZW;
            String str;
            String str2;
            boolean z10;
            VPCSplitDetailVM vPCSplitDetailVM;
            String s_n2;
            Object next;
            String strOsx7Pl0E;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            Object obj2 = null;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPCSplitDetailVM.this.xtQACAHT(this.$channel);
                com.paytm.android.chat.data.models.messages.Jg4Z0Io9 jg4Z0Io9 = VPCSplitDetailVM.this.splitData;
                if (jg4Z0Io9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("splitData");
                    jg4Z0Io9 = null;
                }
                SplitDataBean splitDataBeanOZ7qYn = jg4Z0Io9.oZ7qYn();
                VPCSplitDetailVM vPCSplitDetailVM2 = VPCSplitDetailVM.this;
                String str3 = "";
                if (splitDataBeanOZ7qYn == null || (s_id = splitDataBeanOZ7qYn.getS_id()) == null) {
                    s_id = "";
                }
                vPCSplitDetailVM2.splitId = s_id;
                VPCSplitDetailVM vPCSplitDetailVM3 = VPCSplitDetailVM.this;
                if (splitDataBeanOZ7qYn == null || (s_n = splitDataBeanOZ7qYn.getS_n()) == null) {
                    s_n = "";
                }
                vPCSplitDetailVM3.splitDescription = s_n;
                if (splitDataBeanOZ7qYn == null || (display_amount = splitDataBeanOZ7qYn.getDisplay_amount()) == null) {
                    display_amount = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
                }
                if (splitDataBeanOZ7qYn != null && (s_n2 = splitDataBeanOZ7qYn.getS_n()) != null) {
                    str3 = s_n2;
                }
                boolean zAreEqual = Intrinsics.areEqual(splitDataBeanOZ7qYn != null ? splitDataBeanOZ7qYn.getI_s_n_e() : null, "1");
                VPCSplitDetailVM vPCSplitDetailVM4 = VPCSplitDetailVM.this;
                com.paytm.android.chat.usecase.splits.RFQ3AA8 rfq3aa8 = vPCSplitDetailVM4.getSplits;
                p672w2.U080F u080f = this.$channel;
                com.paytm.android.chat.data.models.messages.Jg4Z0Io9 jg4Z0Io10 = VPCSplitDetailVM.this.splitData;
                if (jg4Z0Io10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("splitData");
                    jg4Z0Io10 = null;
                }
                boolean z11 = VPCSplitDetailVM.this.rJZoEBN() > 0;
                HashSet selectedMembersForMarkingAsPaid = VPCSplitDetailVM.this.getSelectedMembersForMarkingAsPaid();
                this.L$0 = display_amount;
                this.L$1 = str3;
                this.L$2 = vPCSplitDetailVM4;
                this.Z$0 = zAreEqual;
                this.label = 1;
                hicDZW = this;
                Object objEszJ2B0a = rfq3aa8.eszJ2B0a(u080f, jg4Z0Io10, z11, selectedMembersForMarkingAsPaid, hicDZW);
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String str4 = str3;
                str = display_amount;
                str2 = str4;
                z10 = zAreEqual;
                obj = objEszJ2B0a;
                vPCSplitDetailVM = vPCSplitDetailVM4;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = this.Z$0;
                vPCSplitDetailVM = (VPCSplitDetailVM) this.L$2;
                str2 = (String) this.L$1;
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                hicDZW = this;
            }
            vPCSplitDetailVM.groupMembers = (List) obj;
            VPCSplitDetailVM vPCSplitDetailVM5 = VPCSplitDetailVM.this;
            List list = vPCSplitDetailVM5.groupMembers;
            VPCSplitDetailVM vPCSplitDetailVM6 = VPCSplitDetailVM.this;
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                B2.XbU7b xbU7b = (B2.XbU7b) next;
                if (xbU7b.oyaOvpOs() && Intrinsics.areEqual(xbU7b.zPJpxWz(), vPCSplitDetailVM6.sharedPrefUtil.getUserId())) {
                    break;
                }
            }
            vPCSplitDetailVM5.j7Fl83(next != null);
            VPCSplitDetailVM vPCSplitDetailVM7 = VPCSplitDetailVM.this;
            for (Object obj3 : vPCSplitDetailVM7.groupMembers) {
                B2.XbU7b xbU7b2 = (B2.XbU7b) obj3;
                if (xbU7b2.oyaOvpOs() && xbU7b2.jdF33N()) {
                    obj2 = obj3;
                    break;
                }
            }
            vPCSplitDetailVM7.isCreatorDeactivated = obj2 != null;
            if (hicDZW.$logEvent) {
                if (VPCSplitDetailVM.this.splitDetail.dUI84() == com.paytm.android.chat.activity.groups.Q5YIo.CHAT) {
                    strOsx7Pl0E = "SplitCardClickOnChannel";
                } else {
                    strOsx7Pl0E = VPCSplitDetailVM.this.splitDetail.osx7Pl0E();
                    if (strOsx7Pl0E == null) {
                        strOsx7Pl0E = "N/A";
                    }
                }
                VPCSplitDetailVM.this.analyticsManager.rjljd6i("split-detail-screen", R2.W7Cnq5.SPLIT_DETAIL_LOAD, strOsx7Pl0E, VPCSplitDetailVM.this.getIsCreator() ? "Sender" : "Receiver");
            }
            boolean zLJEvO = VPCSplitDetailVM.this.lJEvO();
            VPCSplitDetailVM.this.mdZSo(new Y2.AliKj1I.U080F(VPCSplitDetailVM.this.getIsCreator() && !zLJEvO));
            VPCSplitDetailVM.this.mdZSo(new Y2.AliKj1I.MY3jR(VPCSplitDetailVM.this.getIsCreator() && zLJEvO));
            VPCSplitDetailVM.this.mdZSo(new Y2.AliKj1I.RFQ3AA8(VPCSplitDetailVM.this.getIsCreator() && VPCSplitDetailVM.this.rJZoEBN() > 0, false));
            VPCSplitDetailVM.this.mdZSo(new Y2.AliKj1I.W7Cnq5(str2, str, z10, VPCSplitDetailVM.this.getIsCreator()));
            VPCSplitDetailVM.this.mdZSo(new Y2.AliKj1I.Bv3FS(VPCSplitDetailVM.this.getSelectedMembersForMarkingAsPaid().size(), VPCSplitDetailVM.this.groupMembers));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ String $splitName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(String str, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$splitName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCSplitDetailVM.this.new JQAVH(this.$splitName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th2;
            U2.MY3jR mY3jRDUI84;
            String s_id;
            JQAVH jqavh;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        try {
                            com.paytm.android.chat.data.models.messages.Jg4Z0Io9 jg4Z0Io9 = VPCSplitDetailVM.this.splitData;
                            if (jg4Z0Io9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("splitData");
                                jg4Z0Io9 = null;
                            }
                            SplitDataBean splitDataBeanOZ7qYn = jg4Z0Io9.oZ7qYn();
                            if (splitDataBeanOZ7qYn == null || (s_id = splitDataBeanOZ7qYn.getS_id()) == null) {
                                throw new IllegalStateException("Could not get current split status");
                            }
                            com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = VPCSplitDetailVM.this.repository;
                            UpdateSplitRequest updateSplitRequest = new UpdateSplitRequest(UpdateSplitRequest.MY3jR.RENAME, null, this.$splitName, 2, null);
                            CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
                            this.label = 1;
                            jqavh = this;
                            obj = rfq3aa8.zPJpxWz(s_id, updateSplitRequest, userFacing, "ChatSingleChat", jqavh);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            th2 = th;
                            VPCSplitDetailVM.this.mdZSo(Y2.AliKj1I.VVpVRy.eszJ2B0a);
                            mY3jRDUI84 = AppUtilKt.dUI84(th2);
                            if (mY3jRDUI84 != null) {
                                VPCSplitDetailVM.this.mdZSo(Y2.AliKj1I.Lx1jI.eszJ2B0a);
                            }
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        jqavh = this;
                    }
                    if (Intrinsics.areEqual(((X2.LNd998w) obj).getMSuccess(), Boxing.boxBoolean(true))) {
                        VPCSplitDetailVM.this.mdZSo(new Y2.AliKj1I.SFMiYa(jqavh.$splitName));
                    } else {
                        VPCSplitDetailVM.this.mdZSo(Y2.AliKj1I.VVpVRy.eszJ2B0a);
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th2 = th5;
                VPCSplitDetailVM.this.mdZSo(Y2.AliKj1I.VVpVRy.eszJ2B0a);
                mY3jRDUI84 = AppUtilKt.dUI84(th2);
                if (mY3jRDUI84 != null && (mY3jRDUI84.getErrorCode() == 410 || mY3jRDUI84.getErrorCode() == 401 || mY3jRDUI84.getErrorCode() == 403)) {
                    VPCSplitDetailVM.this.mdZSo(Y2.AliKj1I.Lx1jI.eszJ2B0a);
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
        final /* synthetic */ Activity $activity;
        final /* synthetic */ String $id;
        final /* synthetic */ MTSDKReceiverDetail $receiverDetail;
        final /* synthetic */ String $source;
        final /* synthetic */ MPCChatSourceTracker $sourceTracker;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPCSplitDetailVM njNibPNp;
            public final /* synthetic */ String vo5p9AUA;

            public MY3jR(VPCSplitDetailVM vPCSplitDetailVM, String str) {
                this.njNibPNp = vPCSplitDetailVM;
                this.vo5p9AUA = str;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Y2.Gyx10a gyx10a, Continuation continuation) {
                this.njNibPNp.ygu2r(gyx10a, this.vo5p9AUA);
                this.njNibPNp.mpAwBV(gyx10a);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Activity activity, String str, MTSDKReceiverDetail mTSDKReceiverDetail, MPCChatSourceTracker mPCChatSourceTracker, String str2, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$id = str;
            this.$receiverDetail = mTSDKReceiverDetail;
            this.$sourceTracker = mPCChatSourceTracker;
            this.$source = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCSplitDetailVM.this.new LNd998w(this.$activity, this.$id, this.$receiverDetail, this.$sourceTracker, this.$source, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWAXYSYCVY = VPCSplitDetailVM.this.preLoadMoneyTransfer.aXYSYCVY(this.$activity, androidx.lifecycle.CuakH3s9.eszJ2B0a(VPCSplitDetailVM.this), this.$id, this.$receiverDetail, this.$sourceTracker);
                MY3jR mY3jR = new MY3jR(VPCSplitDetailVM.this, this.$source);
                this.label = 1;
                if (hicDZWAXYSYCVY.collect(mY3jR, this) == coroutine_suspended) {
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
        final /* synthetic */ long $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(long j10, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$id = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCSplitDetailVM.this.new MY3jR(this.$id, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = VPCSplitDetailVM.this.repository;
                long j10 = this.$id;
                this.label = 1;
                if (rfq3aa8.fk0tr(j10, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ kotlinx.coroutines.flow.HicDZW $this_transform;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ VPCSplitDetailVM this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ VPCSplitDetailVM vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCSplitDetailVM$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1064MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C1064MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, VPCSplitDetailVM vPCSplitDetailVM) {
                this.vo5p9AUA = vPCSplitDetailVM;
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:38:0x00ac  */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
            
                if (r9.emit(r8, r0) == r1) goto L40;
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
            
                if (r8.emit(r9, r0) == r1) goto L40;
             */
            @Override // kotlinx.coroutines.flow.JQAVH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof com.paytm.android.chat.viewmodels.VPCSplitDetailVM.N1vNRFSd.MY3jR.C1064MY3jR
                    if (r0 == 0) goto L13
                    r0 = r9
                    com.paytm.android.chat.viewmodels.VPCSplitDetailVM$N1vNRFSd$MY3jR$MY3jR r0 = (com.paytm.android.chat.viewmodels.VPCSplitDetailVM.N1vNRFSd.MY3jR.C1064MY3jR) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.paytm.android.chat.viewmodels.VPCSplitDetailVM$N1vNRFSd$MY3jR$MY3jR r0 = new com.paytm.android.chat.viewmodels.VPCSplitDetailVM$N1vNRFSd$MY3jR$MY3jR
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 3
                    r4 = 2
                    r5 = 1
                    if (r2 == 0) goto L45
                    if (r2 == r5) goto L40
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    goto L40
                L2c:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L34:
                    java.lang.Object r8 = r0.L$1
                    kotlinx.coroutines.flow.JQAVH r8 = (kotlinx.coroutines.flow.JQAVH) r8
                    java.lang.Object r2 = r0.L$0
                    com.paytm.android.chat.usecase.VI3TfJlk r2 = (com.paytm.android.chat.usecase.VI3TfJlk) r2
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto La2
                L40:
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto Lbc
                L45:
                    kotlin.ResultKt.throwOnFailure(r9)
                    kotlinx.coroutines.flow.JQAVH r9 = r7.njNibPNp
                    r2 = r8
                    com.paytm.android.chat.usecase.VI3TfJlk r2 = (com.paytm.android.chat.usecase.VI3TfJlk) r2
                    boolean r8 = r2 instanceof com.paytm.android.chat.usecase.VI3TfJlk.RFQ3AA8
                    if (r8 == 0) goto L64
                    com.paytm.android.chat.usecase.VI3TfJlk$RFQ3AA8 r2 = (com.paytm.android.chat.usecase.VI3TfJlk.RFQ3AA8) r2
                    boolean r8 = r2.aXYSYCVY()
                    if (r8 == 0) goto L5c
                    com.paytm.android.chat.data.models.messages.MessagePaymentStatus r8 = com.paytm.android.chat.data.models.messages.MessagePaymentStatus.PRE_PROCESSING_IN_PROGRESS
                    goto L5e
                L5c:
                    com.paytm.android.chat.data.models.messages.MessagePaymentStatus r8 = com.paytm.android.chat.data.models.messages.MessagePaymentStatus.IDLE
                L5e:
                    com.paytm.android.chat.viewmodels.VPCSplitDetailVM r9 = r7.vo5p9AUA
                    r9.nuVNgEgU(r8)
                    goto Lbc
                L64:
                    boolean r8 = r2 instanceof com.paytm.android.chat.usecase.VI3TfJlk.AAnYcst
                    if (r8 == 0) goto L80
                    Y2.AliKj1I$JQAVH r8 = new Y2.AliKj1I$JQAVH
                    java.lang.String r3 = r2.eszJ2B0a()
                    com.paytm.android.chat.usecase.VI3TfJlk$AAnYcst r2 = (com.paytm.android.chat.usecase.VI3TfJlk.AAnYcst) r2
                    net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail r2 = r2.aXYSYCVY()
                    r8.<init>(r3, r2)
                    r0.label = r5
                    java.lang.Object r8 = r9.emit(r8, r0)
                    if (r8 != r1) goto Lbc
                    goto Lbb
                L80:
                    boolean r8 = r2 instanceof com.paytm.android.chat.usecase.VI3TfJlk.MY3jR
                    if (r8 == 0) goto Lbf
                    Y2.AliKj1I$HicDZW r8 = new Y2.AliKj1I$HicDZW
                    java.lang.String r5 = r2.eszJ2B0a()
                    r6 = r2
                    com.paytm.android.chat.usecase.VI3TfJlk$MY3jR r6 = (com.paytm.android.chat.usecase.VI3TfJlk.MY3jR) r6
                    java.lang.String r6 = r6.zDWsfFRp()
                    r8.<init>(r5, r6)
                    r0.L$0 = r2
                    r0.L$1 = r9
                    r0.label = r4
                    java.lang.Object r8 = r9.emit(r8, r0)
                    if (r8 != r1) goto La1
                    goto Lbb
                La1:
                    r8 = r9
                La2:
                    com.paytm.android.chat.usecase.VI3TfJlk$MY3jR r2 = (com.paytm.android.chat.usecase.VI3TfJlk.MY3jR) r2
                    com.paytm.android.chat.usecase.VI3TfJlk$MY3jR$MY3jR r9 = r2.aXYSYCVY()
                    com.paytm.android.chat.usecase.VI3TfJlk$MY3jR$MY3jR r2 = com.paytm.android.chat.usecase.VI3TfJlk.MY3jR.EnumC1014MY3jR.TIMEOUT
                    if (r9 != r2) goto Lbc
                    Y2.AliKj1I$Lx1jI r9 = Y2.AliKj1I.Lx1jI.eszJ2B0a
                    r2 = 0
                    r0.L$0 = r2
                    r0.L$1 = r2
                    r0.label = r3
                    java.lang.Object r8 = r8.emit(r9, r0)
                    if (r8 != r1) goto Lbc
                Lbb:
                    return r1
                Lbc:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                Lbf:
                    kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
                    r8.<init>()
                    throw r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCSplitDetailVM.N1vNRFSd.MY3jR.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(kotlinx.coroutines.flow.HicDZW hicDZW, Continuation continuation, VPCSplitDetailVM vPCSplitDetailVM) {
            super(2, continuation);
            this.$this_transform = hicDZW;
            this.this$0 = vPCSplitDetailVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.$this_transform, continuation, this.this$0);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.JQAVH jqavh = (kotlinx.coroutines.flow.JQAVH) this.L$0;
                kotlinx.coroutines.flow.HicDZW hicDZW = this.$this_transform;
                MY3jR mY3jR = new MY3jR(jqavh, this.this$0);
                this.label = 1;
                if (hicDZW.collect(mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VPCSplitDetailVM this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(VPCSplitDetailVM vPCSplitDetailVM, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = vPCSplitDetailVM;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.this$0, continuation);
                aAnYcst.L$0 = obj;
                return aAnYcst;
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
                return this.this$0.rGuJugJ(((com.paytm.android.chat.data.models.messages.Jg4Z0Io9) this.L$0).channelUrl);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements kotlinx.coroutines.flow.JQAVH {
            public int njNibPNp;
            public final /* synthetic */ VPCSplitDetailVM vo5p9AUA;

            public LNd998w(VPCSplitDetailVM vPCSplitDetailVM) {
                this.vo5p9AUA = vPCSplitDetailVM;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public Object emit(Object obj, Continuation continuation) {
                int i10 = this.njNibPNp;
                this.njNibPNp = i10 + 1;
                if (i10 < 0) {
                    throw new ArithmeticException("Index overflow has happened");
                }
                Object objYwA25jds = this.vo5p9AUA.ywA25jds((p672w2.U080F) obj, i10 == 0, continuation);
                return objYwA25jds == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objYwA25jds : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VPCSplitDetailVM this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCSplitDetailVM vPCSplitDetailVM, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCSplitDetailVM;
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

        /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCSplitDetailVM$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1065RFQ3AA8 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VPCSplitDetailVM this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1065RFQ3AA8(VPCSplitDetailVM vPCSplitDetailVM, Continuation<? super C1065RFQ3AA8> continuation) {
                super(3, continuation);
                this.this$0 = vPCSplitDetailVM;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.mdZSo(new Y2.AliKj1I.GU39Hcg(String.valueOf(((Throwable) this.L$0).getCause())));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                C1065RFQ3AA8 c1065rfq3aa8 = new C1065RFQ3AA8(this.this$0, continuation);
                c1065rfq3aa8.L$0 = th2;
                return c1065rfq3aa8.invokeSuspend(Unit.INSTANCE);
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCSplitDetailVM.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWDUI84 = kotlinx.coroutines.flow.Lx1jI.dUI84(kotlinx.coroutines.flow.H8UuVVi.aXYSYCVY(kotlinx.coroutines.flow.Lx1jI.rrOpSI(VPCSplitDetailVM.this.lfkSI(), new MY3jR(VPCSplitDetailVM.this, null)), 0, new AAnYcst(VPCSplitDetailVM.this, null), 1, null), new C1065RFQ3AA8(VPCSplitDetailVM.this, null));
                LNd998w lNd998w = new LNd998w(VPCSplitDetailVM.this);
                this.label = 1;
                if (hicDZWDUI84.collect(lNd998w, this) == coroutine_suspended) {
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
        final /* synthetic */ Y2.Gyx10a $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Y2.Gyx10a gyx10a, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$state = gyx10a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCSplitDetailVM.this.new W7Cnq5(this.$state, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPCSplitDetailVM vPCSplitDetailVM = VPCSplitDetailVM.this;
                if (vPCSplitDetailVM.channel != null) {
                    com.paytm.android.chat.usecase.moneytransfer.VVpVRy vVpVRy = vPCSplitDetailVM.updateBankName;
                    p672w2.U080F u080fM8rcW6 = VPCSplitDetailVM.this.m8rcW6();
                    String strQLLw0g = ((Y2.Gyx10a.AAnYcst) this.$state).qLLw0g();
                    String strDUI84 = ((Y2.Gyx10a.AAnYcst) this.$state).dUI84();
                    ChatUserType chatUserTypeZPJpxWz = ((Y2.Gyx10a.AAnYcst) this.$state).zPJpxWz();
                    String strZDWsfFRp = ((Y2.Gyx10a.AAnYcst) this.$state).zDWsfFRp();
                    this.label = 1;
                    if (vVpVRy.eszJ2B0a(u080fM8rcW6, strQLLw0g, strDUI84, chatUserTypeZPJpxWz, strZDWsfFRp, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
        /* synthetic */ Object L$0;
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = VPCSplitDetailVM.this.new XbU7b(continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Y2.AliKj1I aliKj1I, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(aliKj1I, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VPCSplitDetailVM.this.getStates().onNext((Y2.AliKj1I) this.L$0);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPCSplitDetailVM(ANdw3bYe splitDetail, com.paytm.android.chat.data.repository.RFQ3AA8 repository, p097d3.LNd998w preloadMtAnalytics, com.paytm.android.chat.managers.syncing.MY3jR syncManager, com.paytm.android.chat.usecase.Gyx10a resolvePaymentTransferDetail, com.paytm.android.chat.usecase.moneytransfer.W7Cnq5 preLoadMoneyTransfer, com.paytm.android.chat.usecase.moneytransfer.VVpVRy updateBankName, R2.N1vNRFSd analyticsManager, com.paytm.android.chat.usecase.splits.RFQ3AA8 getSplits, com.paytm.android.chat.managers.connectivity.LNd998w nexusManager, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefUtil, kotlinx.coroutines.UjGBKKw defaultDispatcher, com.paytm.android.chat.AAnYcst chatCommunicator) {
        super(chatCommunicator);
        Intrinsics.checkNotNullParameter(splitDetail, "splitDetail");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(preloadMtAnalytics, "preloadMtAnalytics");
        Intrinsics.checkNotNullParameter(syncManager, "syncManager");
        Intrinsics.checkNotNullParameter(resolvePaymentTransferDetail, "resolvePaymentTransferDetail");
        Intrinsics.checkNotNullParameter(preLoadMoneyTransfer, "preLoadMoneyTransfer");
        Intrinsics.checkNotNullParameter(updateBankName, "updateBankName");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(getSplits, "getSplits");
        Intrinsics.checkNotNullParameter(nexusManager, "nexusManager");
        Intrinsics.checkNotNullParameter(sharedPrefUtil, "sharedPrefUtil");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        this.splitDetail = splitDetail;
        this.repository = repository;
        this.preloadMtAnalytics = preloadMtAnalytics;
        this.syncManager = syncManager;
        this.resolvePaymentTransferDetail = resolvePaymentTransferDetail;
        this.preLoadMoneyTransfer = preLoadMoneyTransfer;
        this.updateBankName = updateBankName;
        this.analyticsManager = analyticsManager;
        this.getSplits = getSplits;
        this.nexusManager = nexusManager;
        this.sharedPrefUtil = sharedPrefUtil;
        this.defaultDispatcher = defaultDispatcher;
        this.groupMembers = CollectionsKt.emptyList();
        p672w2.U080F u080fAXYSYCVY = splitDetail.aXYSYCVY();
        if (u080fAXYSYCVY != null) {
            xtQACAHT(u080fAXYSYCVY);
        }
        this.splitId = "";
        this.splitDescription = "";
        this.selectedMembersForMarkingAsPaid = new HashSet();
    }

    public final void aJzbOa5L(String source) {
        Object next;
        String strAXYSYCVY;
        Object next2;
        Intrinsics.checkNotNullParameter(source, "source");
        Iterator it2 = this.groupMembers.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((B2.XbU7b) next).eTQUrp());
        B2.XbU7b xbU7b = (B2.XbU7b) next;
        if (xbU7b == null || (strAXYSYCVY = com.paytm.android.chat.utils.ItX6BnZf.aXYSYCVY(xbU7b.jAM6dcNA(), 0, null, 3, null)) == null) {
            strAXYSYCVY = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        }
        String str = strAXYSYCVY;
        Iterator it3 = this.groupMembers.iterator();
        do {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
        } while (!((B2.XbU7b) next2).oyaOvpOs());
        B2.XbU7b xbU7b2 = (B2.XbU7b) next2;
        this.payeeId = xbU7b2 != null ? xbU7b2.zPJpxWz() : null;
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.egsKh(new N1vNRFSd(com.paytm.android.chat.usecase.Gyx10a.MY3jR.eszJ2B0a(this.resolvePaymentTransferDetail, source, m8rcW6(), null, xbU7b2 != null ? xbU7b2.zPJpxWz() : null, null, str, false, kYt7w(), null, null, false, 1812, null), null, this)), new XbU7b(null)), androidx.lifecycle.CuakH3s9.eszJ2B0a(this));
    }

    public final void aaT6EaG(long id2) {
        q621agW(kotlinx.coroutines.F2eIDhA8.njNibPNp, new MY3jR(id2, null));
    }

    public final void ahxwvx7() {
        UpdateSplitRequest updateSplitRequest;
        String s_id;
        List list = this.groupMembers;
        ArrayList<B2.XbU7b> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((B2.XbU7b) obj).wtGiK9b()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            cS1hSU();
            return;
        }
        if (arrayList.size() == kwniG()) {
            updateSplitRequest = new UpdateSplitRequest(UpdateSplitRequest.MY3jR.FULFILLED, null, null, 6, null);
        } else {
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            for (B2.XbU7b xbU7b : arrayList) {
                arrayList2.add(new p340l2.MY3jR(xbU7b.zPJpxWz(), String.valueOf(xbU7b.jAM6dcNA()), Integer.valueOf(SplitStatus.PAID.getValue())));
            }
            updateSplitRequest = new UpdateSplitRequest(UpdateSplitRequest.MY3jR.PAY, arrayList2, null, 4, null);
        }
        com.paytm.android.chat.data.models.messages.Jg4Z0Io9 jg4Z0Io9 = this.splitData;
        if (jg4Z0Io9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splitData");
            jg4Z0Io9 = null;
        }
        SplitDataBean splitDataBeanOZ7qYn = jg4Z0Io9.oZ7qYn();
        if (splitDataBeanOZ7qYn == null || (s_id = splitDataBeanOZ7qYn.getS_id()) == null) {
            throw new IllegalStateException("Could not get current split status");
        }
        mdZSo(new Y2.AliKj1I.Gyx10a(arrayList.size()));
        mdZSo(new Y2.AliKj1I.AAnYcst(Y2.MY3jR.LOADING));
        BaseViewModel.wsnPLH(this, null, new AAnYcst(s_id, updateSplitRequest, null), 1, null);
    }

    public final void cS1hSU() {
        List list = this.groupMembers;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(B2.XbU7b.dUI84((B2.XbU7b) it2.next(), null, null, null, null, null, null, 0.0d, null, false, true, false, false, false, false, false, null, false, false, null, false, null, 2080255, null));
        }
        this.groupMembers = arrayList;
        this.isMarkAsPaidEnabled = false;
        this.selectedMembersForMarkingAsPaid.clear();
        mdZSo(new Y2.AliKj1I.RFQ3AA8(true, false));
        mdZSo(new Y2.AliKj1I.Bv3FS(0, this.groupMembers));
        mdZSo(new Y2.AliKj1I.MY3jR(false));
        mdZSo(new Y2.AliKj1I.U080F(true));
    }

    /* JADX INFO: renamed from: eGN7m5, reason: from getter */
    public final HashSet getSelectedMembersForMarkingAsPaid() {
        return this.selectedMembersForMarkingAsPaid;
    }

    /* JADX INFO: renamed from: eeGvX4e, reason: from getter */
    public final boolean getIsCreator() {
        return this.isCreator;
    }

    public final int gUh8W() {
        List<B2.XbU7b> list = this.groupMembers;
        int i10 = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        for (B2.XbU7b xbU7b : list) {
            if (xbU7b.jdF33N() && xbU7b.nyeBEo() && (i10 = i10 + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i10;
    }

    public final List hOufK() {
        List list = this.groupMembers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((B2.XbU7b) obj).jdF33N()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void j7Fl83(boolean z10) {
        this.isCreator = z10;
    }

    public final void jG8vLKI(String splitName) {
        Intrinsics.checkNotNullParameter(splitName, "splitName");
        BaseViewModel.wsnPLH(this, null, new JQAVH(splitName, null), 1, null);
    }

    /* JADX INFO: renamed from: jcL6PiUV, reason: from getter */
    public final boolean getIsSplitDetailMessageFetchFromRemote() {
        return this.isSplitDetailMessageFetchFromRemote;
    }

    public final String kYt7w() {
        return com.paytm.android.chat.utils.Bv3FS.eszJ2B0a(this.splitId, this.splitDescription);
    }

    public final int kwniG() {
        return this.groupMembers.size();
    }

    public final boolean lJEvO() {
        return this.selectedMembersForMarkingAsPaid.size() > 0 && this.selectedMembersForMarkingAsPaid.size() == (hOufK().size() - nTsRtF9().size()) + gUh8W();
    }

    public final kotlinx.coroutines.flow.HicDZW lfkSI() {
        return kotlinx.coroutines.flow.Lx1jI.eImdmIyv(kotlinx.coroutines.flow.Lx1jI.sVizei(kotlinx.coroutines.flow.Lx1jI.f4bPf(this.splitDetail.eLbhX59K()), this.repository.gGesuy64(this.splitDetail.zDWsfFRp())));
    }

    public final p672w2.U080F m8rcW6() {
        p672w2.U080F u080f = this.channel;
        if (u080f != null) {
            return u080f;
        }
        Intrinsics.throwUninitializedPropertyAccessException("channel");
        return null;
    }

    public final void mbqfW(Activity activity, String id2, MTSDKReceiverDetail receiverDetail, String source, MPCChatSourceTracker sourceTracker) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        if (receiverDetail == null) {
            return;
        }
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.paymentJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.paymentJob = q621agW(p310k3.MY3jR.aXYSYCVY(), new LNd998w(activity, id2, receiverDetail, sourceTracker, source, null));
    }

    public final void mnnFu() {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.observeSplitJob;
        if (iDClkQ0 == null || (iDClkQ0 != null && iDClkQ0.yxejkub())) {
            this.observeSplitJob = BaseViewModel.wsnPLH(this, null, new RFQ3AA8(null), 1, null);
        }
    }

    public final void mpAwBV(Y2.Gyx10a state) {
        if (state instanceof Y2.Gyx10a.AAnYcst) {
            BaseViewModel.wsnPLH(this, null, new W7Cnq5(state, null), 1, null);
            nuVNgEgU(MessagePaymentStatus.IDLE);
        } else {
            if (state instanceof Y2.Gyx10a.RFQ3AA8) {
                nuVNgEgU(MessagePaymentStatus.IN_PROGRESS);
                return;
            }
            if (state instanceof Y2.Gyx10a.MY3jR) {
                nuVNgEgU(MessagePaymentStatus.IDLE);
                Y2.Gyx10a.MY3jR mY3jR = (Y2.Gyx10a.MY3jR) state;
                if (mY3jR.aXYSYCVY() != Y2.Lx1jI.UNKNOWN) {
                    mdZSo(new Y2.AliKj1I.AXWzg4r(mY3jR.eszJ2B0a()));
                }
            }
        }
    }

    public final void mtvoSHYx(boolean selectAll) {
        ArrayList arrayList;
        VPCSplitDetailVM vPCSplitDetailVM = this;
        List<B2.XbU7b> list = vPCSplitDetailVM.groupMembers;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (B2.XbU7b xbU7bDUI84 : list) {
            if (xbU7bDUI84.nyeBEo()) {
                arrayList = arrayList2;
            } else {
                vPCSplitDetailVM.selectedMembersForMarkingAsPaid.add(xbU7bDUI84.zPJpxWz());
                arrayList = arrayList2;
                xbU7bDUI84 = B2.XbU7b.dUI84(xbU7bDUI84, null, null, null, null, null, null, 0.0d, null, false, false, false, false, false, false, selectAll, null, false, false, null, false, null, 2080767, null);
            }
            arrayList.add(xbU7bDUI84);
            arrayList2 = arrayList;
            vPCSplitDetailVM = this;
        }
        VPCSplitDetailVM vPCSplitDetailVM2 = vPCSplitDetailVM;
        vPCSplitDetailVM2.groupMembers = arrayList2;
        vPCSplitDetailVM2.isMarkAsPaidEnabled = selectAll;
        if (selectAll) {
            vPCSplitDetailVM2.mdZSo(new Y2.AliKj1I.NUIvmoc(vPCSplitDetailVM2.selectedMembersForMarkingAsPaid.size()));
        } else {
            vPCSplitDetailVM2.selectedMembersForMarkingAsPaid.clear();
            vPCSplitDetailVM2.mdZSo(Y2.AliKj1I.VI3TfJlk.eszJ2B0a);
        }
        vPCSplitDetailVM2.mdZSo(new Y2.AliKj1I.RFQ3AA8(true, selectAll));
        vPCSplitDetailVM2.mdZSo(new Y2.AliKj1I.U080F(!selectAll));
        vPCSplitDetailVM2.mdZSo(new Y2.AliKj1I.MY3jR(selectAll));
        vPCSplitDetailVM2.mdZSo(new Y2.AliKj1I.Bv3FS(vPCSplitDetailVM2.selectedMembersForMarkingAsPaid.size(), vPCSplitDetailVM2.groupMembers));
    }

    public final List nTsRtF9() {
        List list = this.groupMembers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((B2.XbU7b) obj).nyeBEo()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void nuVNgEgU(MessagePaymentStatus status) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(status, "status");
        List list = this.groupMembers;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Iterator it2 = list.iterator(); it2.hasNext(); it2 = it2) {
            B2.XbU7b xbU7bDUI84 = (B2.XbU7b) it2.next();
            if (xbU7bDUI84.eTQUrp()) {
                arrayList = arrayList2;
                xbU7bDUI84 = B2.XbU7b.dUI84(xbU7bDUI84, null, null, null, null, null, null, 0.0d, null, false, false, false, false, false, false, false, status, false, false, null, false, null, 2064383, null);
            } else {
                arrayList = arrayList2;
            }
            arrayList.add(xbU7bDUI84);
            arrayList2 = arrayList;
        }
        mdZSo(new Y2.AliKj1I.Bv3FS(0, arrayList2));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x002a A[RETURN] */
    public final boolean o8XBpFs(List split) {
        Intrinsics.checkNotNullParameter(split, "split");
        for (Object obj : split) {
            B2.XbU7b xbU7b = (B2.XbU7b) obj;
            if (xbU7b.oyaOvpOs() && xbU7b.rjljd6i()) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        this.selectedMembersForMarkingAsPaid.clear();
    }

    public final void rFPiQv6(boolean z10) {
        this.isSplitDetailMessageFetchFromRemote = z10;
    }

    public final kotlinx.coroutines.flow.HicDZW rGuJugJ(String channelUrl) {
        kotlinx.coroutines.flow.HicDZW hicDZWSVizei;
        kotlinx.coroutines.flow.HicDZW hicDZWF4bPf = kotlinx.coroutines.flow.Lx1jI.f4bPf(this.splitDetail.aXYSYCVY());
        if (channelUrl != null && (hicDZWSVizei = kotlinx.coroutines.flow.Lx1jI.sVizei(hicDZWF4bPf, this.repository.oFBLnx7(channelUrl))) != null) {
            hicDZWF4bPf = hicDZWSVizei;
        }
        return kotlinx.coroutines.flow.Lx1jI.eImdmIyv(hicDZWF4bPf);
    }

    public final int rJZoEBN() {
        List list = this.groupMembers;
        int i10 = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (!((B2.XbU7b) it2.next()).nyeBEo() && (i10 = i10 + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: uGNMI, reason: from getter */
    public final boolean getIsCreatorDeactivated() {
        return this.isCreatorDeactivated;
    }

    public final void xh7Miikf(int position) {
        B2.XbU7b xbU7bDUI84;
        if (position <= this.groupMembers.size() && !((B2.XbU7b) this.groupMembers.get(position)).nyeBEo()) {
            List list = this.groupMembers;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                B2.XbU7b xbU7b = (B2.XbU7b) obj;
                if (i10 == position) {
                    if (xbU7b.wtGiK9b()) {
                        this.selectedMembersForMarkingAsPaid.remove(xbU7b.zPJpxWz());
                    } else {
                        this.selectedMembersForMarkingAsPaid.add(xbU7b.zPJpxWz());
                        mdZSo(new Y2.AliKj1I.O5Z56VT6(this.selectedMembersForMarkingAsPaid.size()));
                    }
                    xbU7bDUI84 = B2.XbU7b.dUI84(xbU7b, null, null, null, null, null, null, 0.0d, null, false, false, false, false, false, false, !xbU7b.wtGiK9b(), null, false, false, null, false, null, 2080767, null);
                } else {
                    xbU7bDUI84 = B2.XbU7b.dUI84(xbU7b, null, null, null, null, null, null, 0.0d, null, false, false, false, false, false, false, false, null, false, false, null, false, null, 2097151, null);
                }
                arrayList.add(xbU7bDUI84);
                i10 = i11;
            }
            this.groupMembers = arrayList;
            this.isMarkAsPaidEnabled = this.selectedMembersForMarkingAsPaid.size() > 0;
            boolean zLJEvO = lJEvO();
            mdZSo(new Y2.AliKj1I.Bv3FS(this.selectedMembersForMarkingAsPaid.size(), this.groupMembers));
            mdZSo(new Y2.AliKj1I.U080F(!zLJEvO));
            mdZSo(new Y2.AliKj1I.MY3jR(zLJEvO));
        }
    }

    public final void xtQACAHT(p672w2.U080F u080f) {
        Intrinsics.checkNotNullParameter(u080f, "<set-?>");
        this.channel = u080f;
    }

    public final void ygu2r(Y2.Gyx10a state, String source) {
        p097d3.LNd998w lNd998w = this.preloadMtAnalytics;
        String strFIz14cTt = m8rcW6().fIz14cTt();
        if (strFIz14cTt == null) {
            strFIz14cTt = "N/A";
        }
        d3.LNd998w.MY3jR.eszJ2B0a(lNd998w, state, "split-detail-screen", strFIz14cTt, "Chat", this.syncManager.yxejkub(), source, (String) this.analyticsManager.jAM6dcNA(m8rcW6(), null).getFirst(), null, 128, null);
    }

    public final void ytuWpJ() {
        this.isSplitDetailMessageFetchFromRemote = false;
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.resolveSplitDetailsJob;
        if (iDClkQ0 == null || (iDClkQ0 != null && iDClkQ0.yxejkub())) {
            this.resolveSplitDetailsJob = q621agW(this.defaultDispatcher, new GU39Hcg(null));
        }
    }

    public final Object ywA25jds(p672w2.U080F u080f, boolean z10, Continuation continuation) {
        q621agW(this.defaultDispatcher, new HicDZW(u080f, z10, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: zqwV0, reason: from getter */
    public final boolean getIsMarkAsPaidEnabled() {
        return this.isMarkAsPaidEnabled;
    }
}
