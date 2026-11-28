package com.paytm.android.pd.tobank.viewmodel;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.CuakH3s9;
import androidx.paging.CWlPQz9u;
import androidx.paging.Kuh1mAB7;
import com.paytm.android.pd.base.viewmodel.VPDBaseComposeViewModel;
import com.paytm.android.pd.base.viewmodel.VPDBaseViewModel;
import com.paytm.android.pd.tobank.states.ComposeList;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.common.entity.chat.content.ChatChannelQuery;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.LastMessage;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.storefront.client.menusheet.model.SFMenuModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFInterface;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\t\b\u0007\u0018\u0000 ´\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0004µ\u0001¶\u0001BU\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010 \u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0086@¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J%\u0010)\u001a\u00020\u00192\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\"¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u001e¢\u0006\u0004\b+\u0010,J\u0010\u0010.\u001a\u00020-H\u0086@¢\u0006\u0004\b.\u0010/J-\u00105\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u001e2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J+\u0010:\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00104\u001a\u0002032\f\u00109\u001a\b\u0012\u0004\u0012\u00020807¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0019H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0019H\u0016¢\u0006\u0004\b>\u0010=J\u0017\u0010?\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020\u0019H\u0082@¢\u0006\u0004\bA\u0010/J\u001d\u0010D\u001a\u00020\u00192\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\"0BH\u0002¢\u0006\u0004\bD\u0010EJ\u0010\u0010F\u001a\u00020\u0019H\u0082@¢\u0006\u0004\bF\u0010/J\u000f\u0010G\u001a\u00020\u0019H\u0002¢\u0006\u0004\bG\u0010=J \u0010K\u001a\u00020\u00192\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020-H\u0082@¢\u0006\u0004\bK\u0010LJ%\u0010O\u001a\u00020\u00192\f\u0010N\u001a\b\u0012\u0004\u0012\u00020M0B2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\bO\u0010PJ;\u0010T\u001a\u001e\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"\u0018\u00010R\u0012\u0006\u0012\u0004\u0018\u00010S0R2\u0006\u0010&\u001a\u00020%2\u0006\u0010Q\u001a\u00020-H\u0002¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020\u00192\u0006\u0010V\u001a\u00020\"H\u0002¢\u0006\u0004\bW\u0010XJ%\u0010[\u001a\u0004\u0018\u00010\"2\b\u0010Y\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010Z\u001a\u00020\"H\u0002¢\u0006\u0004\b[\u0010\\J\u001f\u0010^\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u001e2\u0006\u0010]\u001a\u00020-H\u0002¢\u0006\u0004\b^\u0010_R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bj\u0010i\u001a\u0004\bk\u0010lR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR$\u0010u\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010$\"\u0004\bt\u0010XR\u0018\u0010w\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010rR\u001b\u0010{\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010$R\u001c\u0010\u0080\u0001\u001a\u00020|8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010y\u001a\u0004\b~\u0010\u007fR%\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\"0B8FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0081\u0001\u0010y\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R'\u0010\u008a\u0001\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0087\u0001\u0010y\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0019\u0010\u008d\u0001\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0019\u0010\u008f\u0001\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008c\u0001R)\u0010\u0095\u0001\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u008c\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R \u0010\u009a\u0001\u001a\u00030\u0096\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0097\u0001\u0010y\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R&\u0010 \u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u009d\u00010\u009c\u00010\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R&\u0010¤\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u009d\u00010\u009c\u00010¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001f\u0010§\u0001\u001a\n\u0012\u0005\u0012\u00030¥\u00010\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010\u009f\u0001R$\u0010\u00ad\u0001\u001a\n\u0012\u0005\u0012\u00030¥\u00010¨\u00018\u0006¢\u0006\u0010\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R&\u0010±\u0001\u001a\u0011\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010\"0®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0014\u0010³\u0001\u001a\u00020-8F¢\u0006\b\u001a\u0006\b²\u0001\u0010\u0092\u0001¨\u0006·\u0001"}, d2 = {"Lcom/paytm/android/pd/tobank/viewmodel/VPDToBankLanding;", "Lcom/paytm/android/pd/base/viewmodel/VPDBaseComposeViewModel;", "Lcom/paytm/android/pd/tobank/states/MY3jR;", "LO3/AAnYcst;", "Lcom/paytm/android/pd/common/repo/MY3jR;", "repo", "LH3/MY3jR;", "configStore", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "utility", "Lcom/paytm/android/pd/common/usecases/GU39Hcg;", "previewTextAndDateUseCase", "Lkotlinx/coroutines/UjGBKKw;", "defaultDispatcher", "ioDispatcher", "LO3/RFQ3AA8;", "communicator", "Lnet/one97/storefront/utils/SFInterface;", "sfInterface", "Lcom/paytm/android/pd/tomobilenew/usecase/LNd998w;", "downloadPinAudioUseCase", "<init>", "(Lcom/paytm/android/pd/common/repo/MY3jR;LH3/MY3jR;Lcom/paytm/android/pd/common/manager/utility/MY3jR;Lcom/paytm/android/pd/common/usecases/GU39Hcg;Lkotlinx/coroutines/UjGBKKw;Lkotlinx/coroutines/UjGBKKw;LO3/RFQ3AA8;Lnet/one97/storefront/utils/SFInterface;Lcom/paytm/android/pd/tomobilenew/usecase/LNd998w;)V", "Lf4/RFQ3AA8;", "tab", "", "roOlr", "(Lf4/RFQ3AA8;)V", "Landroid/app/Activity;", "activity", "", "maxCollapseItemCount", "mnnFu", "(Landroid/app/Activity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "mtvoSHYx", "()Ljava/lang/String;", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "channel", "source", "tabName", "pOWyalWZ", "(Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;Ljava/lang/String;Ljava/lang/String;)V", "nuVNgEgU", "()I", "", "rJf1uA1G", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "index", "Lf4/AAnYcst;", "data", "yFlnvGrD", "(Landroid/app/Activity;Landroidx/fragment/app/FragmentManager;ILf4/AAnYcst;)V", "Lby9d0b1/AAnYcst;", "Landroid/content/Intent;", "launchForResult", "nMgzJAb", "(Landroid/app/Activity;Lf4/AAnYcst;Lby9d0b1/AAnYcst;)V", "aXYSYCVY", "()V", "eLbhX59K", "xh7Miikf", "(LO3/RFQ3AA8;)V", "jG8vLKI", "", "customTypes", "uGNMI", "(Ljava/util/List;)V", "aJzbOa5L", "hLnhOuCL", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "response", "isFromLocal", "wbdsoq", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Le4/RFQ3AA8;", "list", "m9CVKvQy", "(Ljava/util/List;I)V", "subtitleShown", "Lkotlin/Pair;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/TintedDrawable;", "ygu2r", "(Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;Z)Lkotlin/Pair;", "toastMessage", "b1ka9", "(Ljava/lang/String;)V", PayUtility.AVAILABLE_BALANCE, "prefix", "zqwV0", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "isLoading", "sgsBv", "(IZ)V", "fdmP9GD", "Lcom/paytm/android/pd/common/repo/MY3jR;", "vskcqLTQ", "LH3/MY3jR;", "pz7TsV", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "dNE3s", "Lcom/paytm/android/pd/common/usecases/GU39Hcg;", "i2VlO", "Lkotlinx/coroutines/UjGBKKw;", "zigsCJW", "mbqfW", "()Lkotlinx/coroutines/UjGBKKw;", "ca3iT", "Lnet/one97/storefront/utils/SFInterface;", "bBHqyf", "Lcom/paytm/android/pd/tomobilenew/usecase/LNd998w;", "xnFvJEz", "Ljava/lang/String;", "rFPiQv6", "mam7B", p497q7.SFMiYa.INSURANCE_VARIENT, "cOkM2", "performBankOperationOnAccRefId", "sRtu3PUY", "Lkotlin/Lazy;", "ywA25jds", "toBankLandingUrl", "LI3/GU39Hcg;", "ytgMq", "getPinSoundConfig", "()LI3/GU39Hcg;", "pinSoundConfig", "lw3QOa", "xtQACAHT", "()Ljava/util/List;", "toBankAccCustomTypes", "", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$Custom;", "qLTwSRg", "j7Fl83", "()Ljava/util/Set;", "toBankAccCustomTypesSet", "kEFka3", "Z", "shouldShowIndianCountryCode", "nhkrxQ", "bankAccountsOnly", "gzG2nSGx", "ytuWpJ", "()Z", "c8t6q", "(Z)V", "shouldRefreshBankList", "LC3/LNd998w;", "aunfN", "mpAwBV", "()LC3/LNd998w;", "recentChatAdapter", "Lkotlinx/coroutines/flow/AliKj1I;", "Landroidx/paging/CWlPQz9u;", "Ld4/AAnYcst;", "lxTJQA", "Lkotlinx/coroutines/flow/AliKj1I;", "recentSharedFlow", "Lkotlinx/coroutines/flow/HicDZW;", "c7YX1WU9", "Lkotlinx/coroutines/flow/HicDZW;", "recentFlow", "Lcom/paytm/android/pd/tobank/viewmodel/VPDToBankLanding$XbU7b;", "unpHX", "_event", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "jac3rpKK", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "ahxwvx7", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", GAUtil.EVENT, "", "egwiL", "Ljava/util/Map;", "availableBalanceMap", "lfkSI", "isBankAccountsOnly", "hPPIn", "XbU7b", "N1vNRFSd", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPDToBankLanding extends VPDBaseComposeViewModel<com.paytm.android.pd.tobank.states.MY3jR> implements O3.AAnYcst {

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int tEbMphw = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final Lazy recentChatAdapter;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final com.paytm.android.pd.tomobilenew.usecase.LNd998w downloadPinAudioUseCase;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.HicDZW recentFlow;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String performBankOperationOnAccRefId;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final SFInterface sfInterface;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final com.paytm.android.pd.common.usecases.GU39Hcg previewTextAndDateUseCase;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final Map availableBalanceMap;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final com.paytm.android.pd.common.repo.MY3jR repo;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public boolean shouldRefreshBankList;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final UjGBKKw defaultDispatcher;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final Qq2TyU2J event;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public boolean shouldShowIndianCountryCode;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final Lazy toBankAccCustomTypes;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final AliKj1I recentSharedFlow;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public volatile boolean bankAccountsOnly;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final com.paytm.android.pd.common.manager.utility.MY3jR utility;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Lazy toBankAccCustomTypesSet;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Lazy toBankLandingUrl;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final AliKj1I _event;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final H3.MY3jR configStore;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String variant;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final Lazy pinSoundConfig;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final UjGBKKw ioDispatcher;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDToBankLanding.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPDToBankLanding vPDToBankLanding = VPDToBankLanding.this;
                this.label = 1;
                if (vPDToBankLanding.aJzbOa5L(this) == coroutine_suspended) {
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
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ p158f4.AAnYcst $data;
        final /* synthetic */ FragmentManager $fragmentManager;
        final /* synthetic */ int $index;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ FragmentManager gmzPK;
            public final /* synthetic */ VPDToBankLanding njNibPNp;
            public final /* synthetic */ int vo5p9AUA;
            public final /* synthetic */ p158f4.AAnYcst xINpNt2d;
            public final /* synthetic */ QLaNltKD zYD7SXW6;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends SuspendLambda implements Function2 {
                final /* synthetic */ p158f4.AAnYcst $data;
                final /* synthetic */ int $index;
                int label;
                final /* synthetic */ VPDToBankLanding this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AAnYcst(VPDToBankLanding vPDToBankLanding, p158f4.AAnYcst aAnYcst, int i10, Continuation<? super AAnYcst> continuation) {
                    super(2, continuation);
                    this.this$0 = vPDToBankLanding;
                    this.$data = aAnYcst;
                    this.$index = i10;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AAnYcst(this.this$0, this.$data, this.$index, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        AliKj1I aliKj1I = this.this$0._event;
                        XbU7b.MY3jR mY3jR = new XbU7b.MY3jR(this.$data.eLbhX59K(), this.$index);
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
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding$Bv3FS$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1104MY3jR extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ VPDToBankLanding this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1104MY3jR(VPDToBankLanding vPDToBankLanding, Continuation<? super C1104MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = vPDToBankLanding;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1104MY3jR(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        AliKj1I aliKj1I = this.this$0._event;
                        XbU7b.W7Cnq5 w7Cnq5 = XbU7b.W7Cnq5.eszJ2B0a;
                        this.label = 1;
                        if (aliKj1I.emit(w7Cnq5, this) == coroutine_suspended) {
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
                    return ((C1104MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public MY3jR(VPDToBankLanding vPDToBankLanding, int i10, FragmentManager fragmentManager, QLaNltKD qLaNltKD, p158f4.AAnYcst aAnYcst) {
                this.njNibPNp = vPDToBankLanding;
                this.vo5p9AUA = i10;
                this.gmzPK = fragmentManager;
                this.zYD7SXW6 = qLaNltKD;
                this.xINpNt2d = aAnYcst;
            }

            public static final com.paytm.android.pd.tobank.states.MY3jR osx7Pl0E(VPDToBankLanding vPDToBankLanding, int i10, String str, p158f4.AAnYcst aAnYcst, com.paytm.android.pd.tobank.states.MY3jR setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                List mutableList = CollectionsKt.toMutableList((Collection) ((com.paytm.android.pd.tobank.states.MY3jR) vPDToBankLanding.getState().getValue()).uTIfLNK0());
                if (i10 >= 0 && i10 < mutableList.size()) {
                    String strJcL6PiUV = VPDToBankLanding.jcL6PiUV(vPDToBankLanding, str, null, 2, null);
                    vPDToBankLanding.availableBalanceMap.put(aAnYcst.eLbhX59K(), strJcL6PiUV);
                    mutableList.set(i10, p158f4.AAnYcst.aXYSYCVY((p158f4.AAnYcst) mutableList.get(i10), null, null, null, false, false, null, null, null, null, null, strJcL6PiUV, false, 3055, null));
                }
                return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(setState, null, null, null, null, false, null, null, null, null, null, null, null, null, ComposeList.INSTANCE.eszJ2B0a(mutableList), false, false, 0, false, false, 516095, null);
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
            public final Object emit(p127e4.MY3jR mY3jR, Continuation continuation) {
                Objects.toString(mY3jR);
                if (mY3jR instanceof p127e4.MY3jR.AbstractC1340MY3jR.C1341MY3jR) {
                    this.njNibPNp.sgsBv(this.vo5p9AUA, false);
                } else if (mY3jR instanceof p127e4.MY3jR.AbstractC1340MY3jR.AAnYcst) {
                    this.njNibPNp.sgsBv(this.vo5p9AUA, false);
                    this.njNibPNp.b1ka9(((p127e4.MY3jR.AbstractC1340MY3jR.AAnYcst) mY3jR).eszJ2B0a());
                } else if (mY3jR instanceof p127e4.MY3jR.AbstractC1340MY3jR.RFQ3AA8) {
                    this.njNibPNp.sgsBv(this.vo5p9AUA, false);
                    this.njNibPNp.getCommunicator().gOqrBax(this.gmzPK, false, this.njNibPNp);
                } else if (mY3jR instanceof p127e4.MY3jR.AbstractC1340MY3jR.LNd998w) {
                    this.njNibPNp.sgsBv(this.vo5p9AUA, false);
                    this.njNibPNp.getCommunicator().gOqrBax(this.gmzPK, true, this.njNibPNp);
                } else if (mY3jR instanceof p127e4.MY3jR.AbstractC1340MY3jR.N1vNRFSd) {
                    this.njNibPNp.sgsBv(this.vo5p9AUA, false);
                    this.njNibPNp.b1ka9(((p127e4.MY3jR.AbstractC1340MY3jR.N1vNRFSd) mY3jR).eszJ2B0a());
                } else if (mY3jR instanceof p127e4.MY3jR.AbstractC1340MY3jR.XbU7b) {
                    this.njNibPNp.sgsBv(this.vo5p9AUA, false);
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(this.zYD7SXW6, null, null, new C1104MY3jR(this.njNibPNp, null), 3, null);
                } else if (mY3jR instanceof p127e4.MY3jR.AbstractC1340MY3jR.W7Cnq5) {
                    this.njNibPNp.sgsBv(this.vo5p9AUA, false);
                    this.njNibPNp.b1ka9(((p127e4.MY3jR.AbstractC1340MY3jR.W7Cnq5) mY3jR).eszJ2B0a());
                } else if (Intrinsics.areEqual(mY3jR, e4.MY3jR.AAnYcst.eszJ2B0a)) {
                    this.njNibPNp.sgsBv(this.vo5p9AUA, false);
                } else if (Intrinsics.areEqual(mY3jR, e4.MY3jR.RFQ3AA8.eszJ2B0a)) {
                    this.njNibPNp.sgsBv(this.vo5p9AUA, true);
                } else {
                    if (!(mY3jR instanceof e4.MY3jR.LNd998w)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    final String strEszJ2B0a = ((e4.MY3jR.LNd998w) mY3jR).eszJ2B0a();
                    final VPDToBankLanding vPDToBankLanding = this.njNibPNp;
                    final int i10 = this.vo5p9AUA;
                    final p158f4.AAnYcst aAnYcst = this.xINpNt2d;
                    VPDToBankLanding.eGN7m5(vPDToBankLanding, new Function1() { // from class: com.paytm.android.pd.tobank.viewmodel.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VPDToBankLanding.Bv3FS.MY3jR.osx7Pl0E(vPDToBankLanding, i10, strEszJ2B0a, aAnYcst, (com.paytm.android.pd.tobank.states.MY3jR) obj);
                        }
                    });
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(this.zYD7SXW6, null, null, new AAnYcst(this.njNibPNp, this.xINpNt2d, this.vo5p9AUA, null), 3, null);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(Activity activity, p158f4.AAnYcst aAnYcst, int i10, FragmentManager fragmentManager, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$data = aAnYcst;
            this.$index = i10;
            this.$fragmentManager = fragmentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Bv3FS bv3FS = VPDToBankLanding.this.new Bv3FS(this.$activity, this.$data, this.$index, this.$fragmentManager, continuation);
            bv3FS.L$0 = obj;
            return bv3FS;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                kotlinx.coroutines.flow.HicDZW hicDZWZ3luKc = VPDToBankLanding.this.getCommunicator().z3luKc(this.$activity, this.$data.eLbhX59K());
                MY3jR mY3jR = new MY3jR(VPDToBankLanding.this, this.$index, this.$fragmentManager, qLaNltKD, this.$data);
                this.label = 1;
                if (hicDZWZ3luKc.collect(mY3jR, this) == coroutine_suspended) {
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
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ p127e4.RFQ3AA8 $ppblAccount;
        final /* synthetic */ p127e4.AAnYcst $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(p127e4.AAnYcst aAnYcst, p127e4.RFQ3AA8 rfq3aa8, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$result = aAnYcst;
            this.$ppblAccount = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDToBankLanding.this.new GU39Hcg(this.$result, this.$ppblAccount, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = VPDToBankLanding.this._event;
                XbU7b.C1107XbU7b c1107XbU7b = new XbU7b.C1107XbU7b(((p127e4.AAnYcst.C1339AAnYcst) this.$result).eszJ2B0a().size(), this.$ppblAccount != null);
                this.label = 1;
                if (aliKj1I.emit(c1107XbU7b, this) == coroutine_suspended) {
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
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.channels.JmXmcSi $$this$channelFlow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$$this$channelFlow = jmXmcSi;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$$this$channelFlow, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CWlPQz9u cWlPQz9u, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(cWlPQz9u, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CWlPQz9u cWlPQz9u = (CWlPQz9u) this.L$0;
                    kotlinx.coroutines.channels.JmXmcSi jmXmcSi = this.$$this$channelFlow;
                    this.label = 1;
                    if (jmXmcSi.nyeBEo(cWlPQz9u, this) == coroutine_suspended) {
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

        public Gyx10a(Continuation<? super Gyx10a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Gyx10a gyx10a = VPDToBankLanding.this.new Gyx10a(continuation);
            gyx10a.L$0 = obj;
            return gyx10a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.channels.JmXmcSi jmXmcSi = (kotlinx.coroutines.channels.JmXmcSi) this.L$0;
                AliKj1I aliKj1I = VPDToBankLanding.this.recentSharedFlow;
                MY3jR mY3jR = new MY3jR(jmXmcSi, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(aliKj1I, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((Gyx10a) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ String $cacheKey;
            int label;
            final /* synthetic */ VPDToBankLanding this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(VPDToBankLanding vPDToBankLanding, String str, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = vPDToBankLanding;
                this.$cacheKey = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, this.$cacheKey, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objZPJpxWz;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.paytm.android.pd.common.repo.MY3jR mY3jR = this.this$0.repo;
                    String str = this.$cacheKey;
                    this.label = 1;
                    objZPJpxWz = mY3jR.zPJpxWz(str, this);
                    if (objZPJpxWz == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objZPJpxWz = ((Result) obj).getValue();
                }
                return Result.m428boximpl(objZPJpxWz);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Result<? extends HomeResponse>> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $url;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VPDToBankLanding this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPDToBankLanding vPDToBankLanding, String str, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPDToBankLanding;
                this.$url = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, this.$url, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM429constructorimpl;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        VPDToBankLanding vPDToBankLanding = this.this$0;
                        String str = this.$url;
                        Result.Companion companion = Result.INSTANCE;
                        com.paytm.android.pd.common.repo.MY3jR mY3jR = vPDToBankLanding.repo;
                        CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
                        String variant = vPDToBankLanding.getVariant();
                        if (variant == null) {
                            variant = AddMoneyDeepLinkConstant.DESTINATION_TO_BANK;
                        }
                        this.label = 1;
                        obj = mY3jR.rtsRj(str, userFacing, variant, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    objM429constructorimpl = Result.m429constructorimpl((HomeResponse) obj);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                Result.m432exceptionOrNullimpl(objM429constructorimpl);
                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                    return null;
                }
                return objM429constructorimpl;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super HomeResponse> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            HicDZW hicDZW = VPDToBankLanding.this.new HicDZW(continuation);
            hicDZW.L$0 = obj;
            return hicDZW;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x012a A[PHI: r2 r9
  0x012a: PHI (r2v16 java.lang.Object) = (r2v14 java.lang.Object), (r2v26 java.lang.Object) binds: [B:36:0x0127, B:13:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x012a: PHI (r9v7 java.lang.String) = (r9v5 java.lang.String), (r9v10 java.lang.String) binds: [B:36:0x0127, B:13:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:40:0x0133  */
        /* JADX WARN: Code duplicated, block: B:43:0x0143  */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0154, code lost:
        
            if (r5.uTIfLNK0(r4, r2, r17) == r1) goto L46;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 346
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding.HicDZW.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ O3.RFQ3AA8 $communicator;
        int label;
        final /* synthetic */ VPDToBankLanding this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPDToBankLanding njNibPNp;

            public MY3jR(VPDToBankLanding vPDToBankLanding) {
                this.njNibPNp = vPDToBankLanding;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(O3.MY3jR mY3jR, Continuation continuation) {
                if (!(mY3jR instanceof O3.MY3jR.AbstractC0136MY3jR)) {
                    return Unit.INSTANCE;
                }
                Objects.toString(mY3jR);
                this.njNibPNp.c8t6q(true);
                Object objEmit = this.njNibPNp._event.emit(new XbU7b.RFQ3AA8(((com.paytm.android.pd.tobank.states.MY3jR) this.njNibPNp.pRC4y()).dUI84()), continuation);
                return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(O3.RFQ3AA8 rfq3aa8, VPDToBankLanding vPDToBankLanding, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$communicator = rfq3aa8;
            this.this$0 = vPDToBankLanding;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new JQAVH(this.$communicator, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWZgyCN88q = this.$communicator.zgyCN88q();
                MY3jR mY3jR = new MY3jR(this.this$0);
                this.label = 1;
                if (hicDZWZgyCN88q.collect(mY3jR, this) == coroutine_suspended) {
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
        final /* synthetic */ O3.RFQ3AA8 $communicator;
        int label;
        final /* synthetic */ VPDToBankLanding this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(O3.RFQ3AA8 rfq3aa8, VPDToBankLanding vPDToBankLanding, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$communicator = rfq3aa8;
            this.this$0 = vPDToBankLanding;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$communicator, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (VX4rr.aXYSYCVY(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$communicator.uYRSwDm(this.this$0.mtvoSHYx());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VPDToBankLanding this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(VPDToBankLanding vPDToBankLanding, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = vPDToBankLanding;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.this$0, continuation);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CWlPQz9u cWlPQz9u, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(cWlPQz9u, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CWlPQz9u cWlPQz9u = (CWlPQz9u) this.L$0;
                    AliKj1I aliKj1I = this.this$0.recentSharedFlow;
                    this.label = 1;
                    if (aliKj1I.emit(cWlPQz9u, this) == coroutine_suspended) {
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

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ List<String> $businessTagCustomType;
            final /* synthetic */ boolean $enableVNTick;
            final /* synthetic */ List<String> $filterCustomTypeForVerifiedName;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VPDToBankLanding this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(boolean z10, List<String> list, VPDToBankLanding vPDToBankLanding, List<String> list2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$enableVNTick = z10;
                this.$filterCustomTypeForVerifiedName = list;
                this.this$0 = vPDToBankLanding;
                this.$businessTagCustomType = list2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$enableVNTick, this.$filterCustomTypeForVerifiedName, this.this$0, this.$businessTagCustomType, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                MPCChatChannel mPCChatChannel = (MPCChatChannel) this.L$0;
                boolean z10 = this.$enableVNTick && mPCChatChannel.contactName == null && Intrinsics.areEqual(mPCChatChannel.verifiedName, mPCChatChannel.channelName) && !this.$filterCustomTypeForVerifiedName.contains(mPCChatChannel.customType);
                VPDToBankLanding vPDToBankLanding = this.this$0;
                Pair pairYgu2r = vPDToBankLanding.ygu2r(mPCChatChannel, vPDToBankLanding.bankAccountsOnly);
                Pair pair = (Pair) pairYgu2r.component1();
                TintedDrawable tintedDrawable = (TintedDrawable) pairYgu2r.component2();
                LastMessage lastMessage = mPCChatChannel.lastMessage;
                LastMessage.PaymentMessage paymentMessage = lastMessage instanceof LastMessage.PaymentMessage ? (LastMessage.PaymentMessage) lastMessage : null;
                boolean z11 = (paymentMessage == null || paymentMessage.isSender()) ? false : true;
                boolean z12 = z11 && Intrinsics.areEqual(this.this$0.configStore.sxIF4R1().getEnabled(), Boxing.boxBoolean(true));
                String str = mPCChatChannel.channelUrl;
                String str2 = null;
                String str3 = mPCChatChannel.channelImageUrl;
                String initials = mPCChatChannel.getInitials();
                String str4 = mPCChatChannel.channelName;
                String str5 = this.this$0.bankAccountsOnly ? mPCChatChannel.subtitle : null;
                String str6 = pair != null ? (String) pair.getFirst() : null;
                if (pair != null) {
                    str2 = (String) pair.getSecond();
                }
                String str7 = mPCChatChannel.customType;
                return new p098d4.AAnYcst(str, str7, mPCChatChannel, null, str3, initials, str4, tintedDrawable, str5, str6, str2, z10, this.$businessTagCustomType.contains(str7), z11, z12);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(MPCChatChannel mPCChatChannel, Continuation<? super p098d4.AAnYcst> continuation) {
                return ((MY3jR) create(mPCChatChannel, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ List gmzPK;
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
            public final /* synthetic */ boolean vo5p9AUA;
            public final /* synthetic */ List xINpNt2d;
            public final /* synthetic */ VPDToBankLanding zYD7SXW6;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ List gmzPK;
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
                public final /* synthetic */ boolean vo5p9AUA;
                public final /* synthetic */ List xINpNt2d;
                public final /* synthetic */ VPDToBankLanding zYD7SXW6;

                /* JADX INFO: renamed from: com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding$Lx1jI$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1105MY3jR extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public C1105MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, boolean z10, List list, VPDToBankLanding vPDToBankLanding, List list2) {
                    this.njNibPNp = jqavh;
                    this.vo5p9AUA = z10;
                    this.gmzPK = list;
                    this.zYD7SXW6 = vPDToBankLanding;
                    this.xINpNt2d = list2;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1105MY3jR c1105MY3jR;
                    if (continuation instanceof C1105MY3jR) {
                        c1105MY3jR = (C1105MY3jR) continuation;
                        int i10 = c1105MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1105MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1105MY3jR = new C1105MY3jR(continuation);
                        }
                    } else {
                        c1105MY3jR = new C1105MY3jR(continuation);
                    }
                    Object obj2 = c1105MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1105MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        CWlPQz9u cWlPQz9uZDWsfFRp = Kuh1mAB7.zDWsfFRp((CWlPQz9u) obj, new MY3jR(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, null));
                        c1105MY3jR.label = 1;
                        if (jqavh.emit(cWlPQz9uZDWsfFRp, c1105MY3jR) == coroutine_suspended) {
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

            public RFQ3AA8(kotlinx.coroutines.flow.HicDZW hicDZW, boolean z10, List list, VPDToBankLanding vPDToBankLanding, List list2) {
                this.njNibPNp = hicDZW;
                this.vo5p9AUA = z10;
                this.gmzPK = list;
                this.zYD7SXW6 = vPDToBankLanding;
                this.xINpNt2d = list2;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDToBankLanding.this.new Lx1jI(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                I3.Lx1jI lx1jIOG3PNj = VPDToBankLanding.this.configStore.oG3PNj();
                Boolean enableVNTick = lx1jIOG3PNj.getEnableVNTick();
                boolean zBooleanValue = enableVNTick != null ? enableVNTick.booleanValue() : false;
                List<String> filterVNCustomType = lx1jIOG3PNj.getFilterVNCustomType();
                if (filterVNCustomType == null) {
                    filterVNCustomType = CollectionsKt.emptyList();
                }
                List<String> list = filterVNCustomType;
                List<String> businessTagCustomType = lx1jIOG3PNj.getBusinessTagCustomType();
                if (businessTagCustomType == null) {
                    businessTagCustomType = CollectionsKt.emptyList();
                }
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(androidx.paging.XbU7b.eszJ2B0a(VPDToBankLanding.this.mpAwBV().eLbhX59K(), CuakH3s9.eszJ2B0a(VPDToBankLanding.this)), zBooleanValue, list, VPDToBankLanding.this, businessTagCustomType);
                AAnYcst aAnYcst = new AAnYcst(VPDToBankLanding.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(rfq3aa8, aAnYcst, this) == coroutine_suspended) {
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
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1106MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ VPDToBankLanding this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1106MY3jR(VPDToBankLanding vPDToBankLanding, Continuation<? super C1106MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPDToBankLanding;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1106MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                VPDToBankLanding vPDToBankLanding = this.this$0;
                vPDToBankLanding.shouldShowIndianCountryCode = vPDToBankLanding.configStore.sVizei();
                return this.this$0.configStore.rjljd6i();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
                return ((C1106MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.android.pd.tobank.states.MY3jR invokeSuspend$lambda$0(VPDToBankLanding vPDToBankLanding, com.paytm.android.pd.tobank.states.MY3jR mY3jR) {
            String string = vPDToBankLanding.utility.getString(p760z3.VI3TfJlk.pd_help);
            String string2 = vPDToBankLanding.utility.getString(p760z3.VI3TfJlk.pd_settings);
            boolean zELbhX59K = vPDToBankLanding.configStore.eLbhX59K();
            Boolean enableLongPress = vPDToBankLanding.configStore.bJd1xA().getEnableLongPress();
            return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(mY3jR, null, null, null, null, false, null, null, null, null, string, string2, null, null, null, false, false, 0, zELbhX59K, enableLongPress != null ? enableLongPress.booleanValue() : true, 129535, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.android.pd.tobank.states.MY3jR invokeSuspend$lambda$1(VPDToBankLanding vPDToBankLanding, com.paytm.android.pd.tobank.states.MY3jR mY3jR) {
            return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(mY3jR, null, null, null, null, false, null, null, null, vPDToBankLanding.recentFlow, null, null, null, null, null, false, false, 0, false, false, 524031, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDToBankLanding.this.new MY3jR(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
        
            if (r7.jG8vLKI(r6) == r0) goto L15;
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
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L4d
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L42
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding r7 = com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding.this
                com.paytm.android.pd.tobank.viewmodel.Lx1jI r1 = new com.paytm.android.pd.tobank.viewmodel.Lx1jI
                r1.<init>()
                com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding.eGN7m5(r7, r1)
                com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding r7 = com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding.this
                kotlinx.coroutines.UjGBKKw r7 = r7.getIoDispatcher()
                com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding$MY3jR$MY3jR r1 = new com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding$MY3jR$MY3jR
                com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding r4 = com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding.this
                r5 = 0
                r1.<init>(r4, r5)
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.HicDZW.dUI84(r7, r1, r6)
                if (r7 != r0) goto L42
                goto L4c
            L42:
                com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding r7 = com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding.this
                r6.label = r2
                java.lang.Object r7 = com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding.nTsRtF9(r7, r6)
                if (r7 != r0) goto L4d
            L4c:
                return r0
            L4d:
                com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding r7 = com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding.this
                com.paytm.android.pd.tobank.viewmodel.Bv3FS r0 = new com.paytm.android.pd.tobank.viewmodel.Bv3FS
                r0.<init>()
                com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding.eGN7m5(r7, r0)
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding$N1vNRFSd, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p098d4.RFQ3AA8 eszJ2B0a(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return Intrinsics.areEqual("upi_method", Uri.parse(url).getAuthority()) ? p098d4.RFQ3AA8.METHOD : p098d4.RFQ3AA8.EMBED;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends SuspendLambda implements Function2 {
        int label;

        public NUIvmoc(Continuation<? super NUIvmoc> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDToBankLanding.this.new NUIvmoc(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<I3.MY3jR> devicesBlacklisted = VPDToBankLanding.this.configStore.baBvqf().getDevicesBlacklisted();
            if (devicesBlacklisted != null) {
                for (I3.MY3jR mY3jR : devicesBlacklisted) {
                    if (StringsKt.equals(Build.BRAND, mY3jR.getBrand(), true) && StringsKt.equals(Build.MODEL, mY3jR.getModel(), true)) {
                        return Boxing.boxBoolean(true);
                    }
                }
            }
            return Boxing.boxBoolean(false);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((NUIvmoc) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $toastMessage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(String str, Continuation<? super O5Z56VT6> continuation) {
            super(2, continuation);
            this.$toastMessage = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDToBankLanding.this.new O5Z56VT6(this.$toastMessage, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = VPDToBankLanding.this._event;
                XbU7b.HicDZW hicDZW = new XbU7b.HicDZW(this.$toastMessage);
                this.label = 1;
                if (aliKj1I.emit(hicDZW, this) == coroutine_suspended) {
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
            return ((O5Z56VT6) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return VPDToBankLanding.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.pd.tomobilenew.usecase.LNd998w lNd998w = VPDToBankLanding.this.downloadPinAudioUseCase;
                this.label = 1;
                if (lNd998w.eszJ2B0a(this) == coroutine_suspended) {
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
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        final /* synthetic */ p158f4.AAnYcst $data;
        final /* synthetic */ int $index;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(int i10, p158f4.AAnYcst aAnYcst, Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
            this.$index = i10;
            this.$data = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDToBankLanding.this.new SFMiYa(this.$index, this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = VPDToBankLanding.this._event;
                XbU7b.N1vNRFSd n1vNRFSd = new XbU7b.N1vNRFSd(this.$index, this.$data);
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
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isFromLocal;
        final /* synthetic */ HomeResponse $response;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class AAnYcst {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[p098d4.RFQ3AA8.values().length];
                try {
                    iArr[p098d4.RFQ3AA8.EMBED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p098d4.RFQ3AA8.METHOD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Ref.IntRef $maxCollapseItemCount;
            int label;
            final /* synthetic */ VPDToBankLanding this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPDToBankLanding vPDToBankLanding, Ref.IntRef intRef, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPDToBankLanding;
                this.$maxCollapseItemCount = intRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$maxCollapseItemCount, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AliKj1I aliKj1I = this.this$0._event;
                    XbU7b.RFQ3AA8 rfq3aa8 = new XbU7b.RFQ3AA8(this.$maxCollapseItemCount.element);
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(HomeResponse homeResponse, boolean z10, Continuation<? super U080F> continuation) {
            super(2, continuation);
            this.$response = homeResponse;
            this.$isFromLocal = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.android.pd.tobank.states.MY3jR invokeSuspend$lambda$0(com.paytm.android.pd.tobank.states.MY3jR mY3jR) {
            return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(mY3jR, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, false, 524271, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.android.pd.tobank.states.MY3jR invokeSuspend$lambda$24$lambda$13(List list, com.paytm.android.pd.tobank.states.MY3jR mY3jR) {
            return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(mY3jR, null, null, null, null, false, ComposeList.INSTANCE.eszJ2B0a(list), null, null, null, null, null, null, null, null, false, true, 0, false, false, 491487, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.android.pd.tobank.states.MY3jR invokeSuspend$lambda$24$lambda$14(Item item, com.paytm.android.pd.tobank.states.MY3jR mY3jR) {
            String str;
            if (item == null || (str = item.getmTitle()) == null) {
                str = "";
            }
            return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(mY3jR, null, null, null, null, false, null, str, null, null, null, null, null, null, null, false, false, 0, false, false, 524223, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.android.pd.tobank.states.MY3jR invokeSuspend$lambda$24$lambda$15(Item item, com.paytm.android.pd.tobank.states.MY3jR mY3jR) {
            String str;
            if (item == null || (str = item.getmTitle()) == null) {
                str = "";
            }
            return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(mY3jR, null, null, null, null, false, null, null, str, null, null, null, null, null, null, false, false, 0, false, false, 524159, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.android.pd.tobank.states.MY3jR invokeSuspend$lambda$24$lambda$21(List list, com.paytm.android.pd.tobank.states.MY3jR mY3jR) {
            return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(mY3jR, null, null, null, null, false, null, null, null, null, null, null, null, ComposeList.INSTANCE.eszJ2B0a(list), null, false, false, 0, false, false, 520191, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.android.pd.tobank.states.MY3jR invokeSuspend$lambda$24$lambda$22(com.paytm.android.pd.tobank.states.MY3jR mY3jR) {
            return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(mY3jR, null, null, null, null, false, null, null, null, null, null, null, null, ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList()), null, false, false, 0, false, false, 520191, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.android.pd.tobank.states.MY3jR invokeSuspend$lambda$24$lambda$23(com.paytm.android.pd.tobank.states.MY3jR mY3jR) {
            return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(mY3jR, null, null, null, null, false, null, null, null, null, null, null, null, ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList()), null, false, false, 0, false, false, 520191, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.android.pd.tobank.states.MY3jR invokeSuspend$lambda$24$lambda$4(View view, com.paytm.android.pd.tobank.states.MY3jR mY3jR) {
            return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(mY3jR, null, view.getImageUrl(), null, null, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, false, 524285, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.android.pd.tobank.states.MY3jR invokeSuspend$lambda$24$lambda$5(View view, com.paytm.android.pd.tobank.states.MY3jR mY3jR) {
            return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(mY3jR, view.getTitle(), null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, false, 524286, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.android.pd.tobank.states.MY3jR invokeSuspend$lambda$24$lambda$6(View view, com.paytm.android.pd.tobank.states.MY3jR mY3jR) {
            return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(mY3jR, null, null, null, view.getImageUrl(), false, null, null, null, null, null, null, null, null, null, false, false, 0, false, false, 524279, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.android.pd.tobank.states.MY3jR invokeSuspend$lambda$24$lambda$7(View view, com.paytm.android.pd.tobank.states.MY3jR mY3jR) {
            return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(mY3jR, null, null, view.getTitle(), null, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, false, 524283, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.android.pd.tobank.states.MY3jR invokeSuspend$lambda$24$lambda$9(List list, com.paytm.android.pd.tobank.states.MY3jR mY3jR) {
            return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(mY3jR, null, null, null, null, false, ComposeList.INSTANCE.eszJ2B0a(list), null, null, null, null, null, null, null, null, false, false, 0, false, false, 524255, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.paytm.android.pd.tobank.states.MY3jR invokeSuspend$lambda$3$lambda$2(SFMenuModel sFMenuModel, com.paytm.android.pd.tobank.states.MY3jR mY3jR) {
            return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(mY3jR, null, null, null, null, false, null, null, null, null, null, null, sFMenuModel != null ? new p158f4.MY3jR(sFMenuModel) : null, null, null, false, false, 0, false, false, 522239, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            U080F u080f = VPDToBankLanding.this.new U080F(this.$response, this.$isFromLocal, continuation);
            u080f.L$0 = obj;
            return u080f;
        }

        /* JADX WARN: Code duplicated, block: B:263:0x0538  */
        /* JADX WARN: Code duplicated, block: B:266:0x0560  */
        /* JADX WARN: Code duplicated, block: B:269:0x056b  */
        /* JADX WARN: Code duplicated, block: B:270:0x056d  */
        /* JADX WARN: Code duplicated, block: B:272:0x0570  */
        /* JADX WARN: Code duplicated, block: B:273:0x0573  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:289:0x05f2 -> B:290:0x05f5). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:300:0x0647 -> B:301:0x0649). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r42) {
            /*
                Method dump skipped, instruction units count: 1664
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding.U080F.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((U080F) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends SuspendLambda implements Function2 {
        final /* synthetic */ MPCChatChannel $channel;
        final /* synthetic */ G3.LNd998w $eventAction;
        final /* synthetic */ String $source;
        final /* synthetic */ String $tabName;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(MPCChatChannel mPCChatChannel, String str, G3.LNd998w lNd998w, String str2, Continuation<? super VI3TfJlk> continuation) {
            super(2, continuation);
            this.$channel = mPCChatChannel;
            this.$source = str;
            this.$eventAction = lNd998w;
            this.$tabName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDToBankLanding.this.new VI3TfJlk(this.$channel, this.$source, this.$eventAction, this.$tabName, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00b2 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:32:0x00b4  */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00cb, code lost:
        
            if (r13.emit(r1, r12) == r0) goto L34;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 209
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding.VI3TfJlk.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VI3TfJlk) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ p158f4.AAnYcst $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(p158f4.AAnYcst aAnYcst, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$data = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDToBankLanding.this.new VVpVRy(this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = VPDToBankLanding.this._event;
                XbU7b.AAnYcst aAnYcst = new XbU7b.AAnYcst(this.$data);
                this.label = 1;
                if (aliKj1I.emit(aAnYcst, this) == coroutine_suspended) {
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
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPDToBankLanding.this.mnnFu(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements XbU7b {
            public final p158f4.AAnYcst eszJ2B0a;

            public AAnYcst(p158f4.AAnYcst data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.eszJ2B0a = data;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
            }

            public final p158f4.AAnYcst eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "CreateNewPin(data=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class GU39Hcg implements XbU7b {
            public final String aXYSYCVY;
            public final String eszJ2B0a;

            public GU39Hcg(String customType, String tabName) {
                Intrinsics.checkNotNullParameter(customType, "customType");
                Intrinsics.checkNotNullParameter(tabName, "tabName");
                this.eszJ2B0a = customType;
                this.aXYSYCVY = tabName;
            }

            public final String aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof GU39Hcg)) {
                    return false;
                }
                GU39Hcg gU39Hcg = (GU39Hcg) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "ShowPinError(customType=" + this.eszJ2B0a + ", tabName=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class HicDZW implements XbU7b {
            public final String eszJ2B0a;

            public HicDZW(String toastMessage) {
                Intrinsics.checkNotNullParameter(toastMessage, "toastMessage");
                this.eszJ2B0a = toastMessage;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof HicDZW) && Intrinsics.areEqual(this.eszJ2B0a, ((HicDZW) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "ShowToastEvent(toastMessage=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class JQAVH implements XbU7b {
            public final String aXYSYCVY;
            public final String eLbhX59K;
            public final G3.LNd998w eszJ2B0a;

            public JQAVH(G3.LNd998w eventAction, String firstTabName, String secondTabName) {
                Intrinsics.checkNotNullParameter(eventAction, "eventAction");
                Intrinsics.checkNotNullParameter(firstTabName, "firstTabName");
                Intrinsics.checkNotNullParameter(secondTabName, "secondTabName");
                this.eszJ2B0a = eventAction;
                this.aXYSYCVY = firstTabName;
                this.eLbhX59K = secondTabName;
            }

            public final String aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public final String eLbhX59K() {
                return this.eLbhX59K;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof JQAVH)) {
                    return false;
                }
                JQAVH jqavh = (JQAVH) obj;
                return this.eszJ2B0a == jqavh.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, jqavh.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, jqavh.eLbhX59K);
            }

            public final G3.LNd998w eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
            }

            public String toString() {
                return "TabNamePulseEvent(eventAction=" + this.eszJ2B0a + ", firstTabName=" + this.aXYSYCVY + ", secondTabName=" + this.eLbhX59K + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements XbU7b {
            public final String[] aXYSYCVY;
            public final G3.LNd998w eszJ2B0a;

            public LNd998w(G3.LNd998w eventAction, String[] labels) {
                Intrinsics.checkNotNullParameter(eventAction, "eventAction");
                Intrinsics.checkNotNullParameter(labels, "labels");
                this.eszJ2B0a = eventAction;
                this.aXYSYCVY = labels;
            }

            public final String[] aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LNd998w)) {
                    return false;
                }
                LNd998w lNd998w = (LNd998w) obj;
                return this.eszJ2B0a == lNd998w.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY);
            }

            public final G3.LNd998w eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + Arrays.hashCode(this.aXYSYCVY);
            }

            public String toString() {
                return "PinUnpinPulseEvent(eventAction=" + this.eszJ2B0a + ", labels=" + Arrays.toString(this.aXYSYCVY) + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements XbU7b {
            public final int aXYSYCVY;
            public final String eszJ2B0a;

            public MY3jR(String accRefId, int i10) {
                Intrinsics.checkNotNullParameter(accRefId, "accRefId");
                this.eszJ2B0a = accRefId;
                this.aXYSYCVY = i10;
            }

            public final int aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd implements XbU7b {
            public final p158f4.AAnYcst aXYSYCVY;
            public final int eszJ2B0a;

            public N1vNRFSd(int i10, p158f4.AAnYcst data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.eszJ2B0a = i10;
                this.aXYSYCVY = data;
            }

            public final int aXYSYCVY() {
                return this.eszJ2B0a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof N1vNRFSd)) {
                    return false;
                }
                N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
                return this.eszJ2B0a == n1vNRFSd.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY);
            }

            public final p158f4.AAnYcst eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                return (Integer.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "ReEnterPin(index=" + this.eszJ2B0a + ", data=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements XbU7b {
            public final int eszJ2B0a;

            public RFQ3AA8(int i10) {
                this.eszJ2B0a = i10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof RFQ3AA8) && this.eszJ2B0a == ((RFQ3AA8) obj).eszJ2B0a;
            }

            public final int eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Integer.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "GetInstruments(maxCollapseItemCount=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 implements XbU7b {
            public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
        }

        /* JADX INFO: renamed from: com.paytm.android.pd.tobank.viewmodel.VPDToBankLanding$XbU7b$XbU7b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1107XbU7b implements XbU7b {
            public final boolean aXYSYCVY;
            public final int eszJ2B0a;

            public C1107XbU7b(int i10, boolean z10) {
                this.eszJ2B0a = i10;
                this.aXYSYCVY = z10;
            }

            public final boolean aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public final int eszJ2B0a() {
                return this.eszJ2B0a;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPDToBankLanding(com.paytm.android.pd.common.repo.MY3jR repo, H3.MY3jR configStore, com.paytm.android.pd.common.manager.utility.MY3jR utility, com.paytm.android.pd.common.usecases.GU39Hcg previewTextAndDateUseCase, UjGBKKw defaultDispatcher, UjGBKKw ioDispatcher, final O3.RFQ3AA8 communicator, SFInterface sfInterface, com.paytm.android.pd.tomobilenew.usecase.LNd998w downloadPinAudioUseCase) {
        super(com.paytm.android.pd.tobank.states.MY3jR.oyaOvpOs.eszJ2B0a(), communicator);
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(previewTextAndDateUseCase, "previewTextAndDateUseCase");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(sfInterface, "sfInterface");
        Intrinsics.checkNotNullParameter(downloadPinAudioUseCase, "downloadPinAudioUseCase");
        this.repo = repo;
        this.configStore = configStore;
        this.utility = utility;
        this.previewTextAndDateUseCase = previewTextAndDateUseCase;
        this.defaultDispatcher = defaultDispatcher;
        this.ioDispatcher = ioDispatcher;
        this.sfInterface = sfInterface;
        this.downloadPinAudioUseCase = downloadPinAudioUseCase;
        this.toBankLandingUrl = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tobank.viewmodel.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPDToBankLanding.ewis9(this.njNibPNp);
            }
        });
        this.pinSoundConfig = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tobank.viewmodel.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPDToBankLanding.rjEcYLh(this.njNibPNp);
            }
        });
        this.toBankAccCustomTypes = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tobank.viewmodel.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPDToBankLanding.mVdmkF(this.njNibPNp);
            }
        });
        this.toBankAccCustomTypesSet = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tobank.viewmodel.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPDToBankLanding.smw6jwGK(this.njNibPNp);
            }
        });
        this.shouldShowIndianCountryCode = true;
        this.recentChatAdapter = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tobank.viewmodel.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPDToBankLanding.cSLNcU(communicator, this);
            }
        });
        this.recentSharedFlow = RNKsLmd.aXYSYCVY(1, 0, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST, 2, null);
        this.recentFlow = kotlinx.coroutines.flow.Lx1jI.rjljd6i(new Gyx10a(null));
        AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._event = aliKj1IAXYSYCVY;
        this.event = kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
        this.availableBalanceMap = new LinkedHashMap();
        VPDBaseViewModel.mdZSo(this, null, new MY3jR(null), 1, null);
        VPDBaseViewModel.mdZSo(this, null, new AAnYcst(null), 1, null);
        VPDBaseViewModel.mdZSo(this, null, new RFQ3AA8(null), 1, null);
        xh7Miikf(communicator);
        VPDBaseViewModel.mdZSo(this, null, new LNd998w(communicator, this, null), 1, null);
    }

    public static final C3.LNd998w cSLNcU(O3.RFQ3AA8 rfq3aa8, VPDToBankLanding vPDToBankLanding) {
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY;
        ChatChannelQuery.Builder builder = new ChatChannelQuery.Builder();
        builder.customTypes = vPDToBankLanding.j7Fl83();
        builder.pageSize = 20;
        builder.enablePlaceholder = true;
        builder.limit = IntCompanionObject.MAX_VALUE;
        builder.shouldFetchLastMessage = true;
        builder.shouldShowIndianCountryCode = vPDToBankLanding.shouldShowIndianCountryCode;
        builder.isFromChat = false;
        Unit unit = Unit.INSTANCE;
        return rfq3aa8.asrpyB(verticalId, builder.build());
    }

    public static final com.paytm.android.pd.tobank.states.MY3jR e6rmnLZn(List list, com.paytm.android.pd.tobank.states.MY3jR setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(setState, null, null, null, null, false, null, null, null, null, null, null, null, ComposeList.INSTANCE.eszJ2B0a(list), null, false, false, 0, false, false, 520191, null);
    }

    public static final /* synthetic */ com.paytm.android.pd.tobank.states.MY3jR eGN7m5(VPDToBankLanding vPDToBankLanding, Function1 function1) {
        return (com.paytm.android.pd.tobank.states.MY3jR) vPDToBankLanding.ueK9oLv(function1);
    }

    public static final String ewis9(VPDToBankLanding vPDToBankLanding) {
        return vPDToBankLanding.configStore.cNOKsX().eszJ2B0a(vPDToBankLanding.variant);
    }

    public static /* synthetic */ String jcL6PiUV(VPDToBankLanding vPDToBankLanding, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "₹";
        }
        return vPDToBankLanding.zqwV0(str, str2);
    }

    public static final com.paytm.android.pd.tobank.states.MY3jR kD6QDVn(VPDToBankLanding vPDToBankLanding, com.paytm.android.pd.tobank.states.MY3jR setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String string = vPDToBankLanding.utility.getString(p760z3.VI3TfJlk.pd_tobank_header_title);
        String string2 = vPDToBankLanding.utility.getString(p760z3.VI3TfJlk.pd_tobank_recent_text);
        String string3 = vPDToBankLanding.utility.getString(p760z3.VI3TfJlk.pd_tobank_search_hint);
        ComposeList.Companion companion = ComposeList.INSTANCE;
        String string4 = vPDToBankLanding.utility.getString(p760z3.VI3TfJlk.pd_tobank_cta_enter_bank);
        String string5 = vPDToBankLanding.utility.getString(p760z3.VI3TfJlk.pd_tobank_cta_enter_bank_subtitle);
        String str = vPDToBankLanding.utility.isDarkModeEnabled() ? "https://assetscdn1.paytm.com/images/catalog/view_item/1706190462755.png" : "https://assetscdn1.paytm.com/images/catalog/view_item/1240157/1674208998230.png";
        vPDToBankLanding.utility.isDarkModeEnabled();
        p098d4.RFQ3AA8 rfq3aa8 = p098d4.RFQ3AA8.EMBED;
        p098d4.LNd998w lNd998w = new p098d4.LNd998w(str, string4, string5, "paytmmp://cash_wallet?featuretype=money_transfer_enter_bankaccount", "https://assetscdn1.paytm.com/images/catalog/view_item/3084485/15812091280134540.png", null, rfq3aa8, "enter_bank_details_clicked", false, 256, null);
        String string6 = vPDToBankLanding.utility.getString(p760z3.VI3TfJlk.pd_tobank_cta_self_transfer);
        String string7 = vPDToBankLanding.utility.getString(p760z3.VI3TfJlk.pd_tobank_cta_self_transfer_subtitle);
        String str2 = vPDToBankLanding.utility.isDarkModeEnabled() ? "https://assetscdn1.paytm.com/images/catalog/view_item/1706190496102.png" : "https://assetscdn1.paytm.com/images/catalog/view_item/1250700/1674209017145.png";
        vPDToBankLanding.utility.isDarkModeEnabled();
        p098d4.LNd998w lNd998w2 = new p098d4.LNd998w(str2, string6, string7, "paytmmp://cash_wallet?featuretype=money_transfer_self&popToRoot=false", "https://assetscdn1.paytm.com/images/catalog/view_item/3084485/15812091280134540.png", null, rfq3aa8, "self_account_clicked", false, 256, null);
        String string8 = vPDToBankLanding.utility.getString(p760z3.VI3TfJlk.pd_tobank_cta_enter_upi);
        String string9 = vPDToBankLanding.utility.getString(p760z3.VI3TfJlk.pd_tobank_cta_enter_upi_subtitle);
        String str3 = vPDToBankLanding.utility.isDarkModeEnabled() ? "https://assetscdn1.paytm.com/images/catalog/view_item/1706190507900.png" : "https://assetscdn1.paytm.com/images/catalog/view_item/1250699/1674208985862.png";
        vPDToBankLanding.utility.isDarkModeEnabled();
        return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(setState, string, null, null, null, false, companion.eszJ2B0a(CollectionsKt.listOf((Object[]) new p098d4.LNd998w[]{lNd998w, lNd998w2, new p098d4.LNd998w(str3, string8, string9, "paytmmp://discovery?featuretype=standalone_tomobile&keyboard_state=1&keyboard_type=0&url=https://storefront.paytm.com/v2/h/mt-to-mobile-fullscreen&source=to_bank_upi", "https://assetscdn1.paytm.com/images/catalog/view_item/3084485/15812091280134540.png", null, rfq3aa8, "new_mobile_number_cta_clicked", false, 256, null)})), string2, string3, null, null, null, null, null, null, false, true, 0, false, false, 491264, null);
    }

    public static final com.paytm.android.pd.tobank.states.MY3jR l7N8t(VPDToBankLanding vPDToBankLanding, int i10, boolean z10, com.paytm.android.pd.tobank.states.MY3jR setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List mutableList = CollectionsKt.toMutableList((Collection) ((com.paytm.android.pd.tobank.states.MY3jR) vPDToBankLanding.getState().getValue()).uTIfLNK0());
        if (i10 >= 0 && i10 < mutableList.size()) {
            mutableList.set(i10, p158f4.AAnYcst.aXYSYCVY((p158f4.AAnYcst) mutableList.get(i10), null, null, null, false, z10, null, null, null, null, null, null, false, 4079, null));
        }
        return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(setState, null, null, null, null, false, null, null, null, null, null, null, null, null, ComposeList.INSTANCE.eszJ2B0a(mutableList), false, false, 0, false, false, 516095, null);
    }

    public static final List mVdmkF(VPDToBankLanding vPDToBankLanding) {
        return vPDToBankLanding.configStore.mTWLV();
    }

    public static final Unit o8XBpFs(List list, ChatChannelQuery.Builder updateQuery) {
        Intrinsics.checkNotNullParameter(updateQuery, "$this$updateQuery");
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(ChannelCustomType.INSTANCE.custom((String) it2.next()));
        }
        updateQuery.customTypes = CollectionsKt.toSet(arrayList);
        return Unit.INSTANCE;
    }

    public static final I3.GU39Hcg rjEcYLh(VPDToBankLanding vPDToBankLanding) {
        return vPDToBankLanding.configStore.yxejkub();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    public static final com.paytm.android.pd.tobank.states.MY3jR sjlceay(List list, int i10, VPDToBankLanding vPDToBankLanding, com.paytm.android.pd.tobank.states.MY3jR setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        ComposeList.Companion companion = ComposeList.INSTANCE;
        List<p127e4.RFQ3AA8> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (p127e4.RFQ3AA8 rfq3aa8 : list2) {
            String strOsx7Pl0E = rfq3aa8.osx7Pl0E();
            if (strOsx7Pl0E == null) {
                strOsx7Pl0E = rfq3aa8.aXYSYCVY();
            } else {
                if (strOsx7Pl0E.length() <= 0) {
                    strOsx7Pl0E = null;
                }
                if (strOsx7Pl0E == null) {
                    strOsx7Pl0E = rfq3aa8.aXYSYCVY();
                }
            }
            String str = strOsx7Pl0E + rfq3aa8.ivfTYNl();
            String strOZ7qYn = rfq3aa8.oZ7qYn();
            boolean zQLLw0g = rfq3aa8.qLLw0g();
            String strZDWsfFRp = rfq3aa8.zDWsfFRp();
            String strEszJ2B0a = rfq3aa8.eszJ2B0a();
            String strELbhX59K = rfq3aa8.eLbhX59K();
            String strRjljd6i = rfq3aa8.rjljd6i();
            String strDUI84 = rfq3aa8.dUI84();
            String strZPJpxWz = rfq3aa8.zPJpxWz();
            String str2 = (String) vPDToBankLanding.availableBalanceMap.getOrDefault(rfq3aa8.zDWsfFRp(), null);
            String strDUI85 = rfq3aa8.dUI84();
            boolean zContains$default = false;
            if (strDUI85 != null) {
                zContains$default = StringsKt.contains$default((CharSequence) strDUI85, (CharSequence) p497q7.SFMiYa.PAYTM_IFSC, false, 2, (Object) null);
            }
            arrayList.add(new p158f4.AAnYcst(str, strZDWsfFRp, strOZ7qYn, zQLLw0g, false, strEszJ2B0a, strELbhX59K, strRjljd6i, strDUI84, strZPJpxWz, str2, zContains$default));
        }
        return com.paytm.android.pd.tobank.states.MY3jR.aXYSYCVY(setState, null, null, null, null, false, null, null, null, null, null, null, null, null, companion.eszJ2B0a(arrayList), true, false, i10, false, false, 434175, null);
    }

    public static final Set smw6jwGK(VPDToBankLanding vPDToBankLanding) {
        List listXtQACAHT = vPDToBankLanding.xtQACAHT();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listXtQACAHT, 10));
        Iterator it2 = listXtQACAHT.iterator();
        while (it2.hasNext()) {
            arrayList.add(ChannelCustomType.INSTANCE.custom((String) it2.next()));
        }
        return CollectionsKt.toSet(arrayList);
    }

    public final Object aJzbOa5L(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.ioDispatcher, new HicDZW(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    @Override // O3.AAnYcst
    public void aXYSYCVY() {
        Object next;
        String str = this.performBankOperationOnAccRefId;
        if (str != null) {
            Iterator<T> it2 = ((com.paytm.android.pd.tobank.states.MY3jR) getState().getValue()).uTIfLNK0().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((p158f4.AAnYcst) next).eLbhX59K(), str));
            p158f4.AAnYcst aAnYcst = (p158f4.AAnYcst) next;
            if (aAnYcst != null) {
                VPDBaseViewModel.mdZSo(this, null, new VVpVRy(aAnYcst, null), 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: ahxwvx7, reason: from getter */
    public final Qq2TyU2J getEvent() {
        return this.event;
    }

    public final void b1ka9(String toastMessage) {
        VPDBaseViewModel.mdZSo(this, null, new O5Z56VT6(toastMessage, null), 1, null);
    }

    public final void c8t6q(boolean z10) {
        this.shouldRefreshBankList = z10;
    }

    @Override // O3.AAnYcst
    public void eLbhX59K() {
        String str = this.performBankOperationOnAccRefId;
        if (str != null) {
            Iterator<T> it2 = ((com.paytm.android.pd.tobank.states.MY3jR) getState().getValue()).uTIfLNK0().iterator();
            int i10 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i10 = -1;
                    break;
                } else if (Intrinsics.areEqual(((p158f4.AAnYcst) it2.next()).eLbhX59K(), str)) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 != -1) {
                VPDBaseViewModel.mdZSo(this, null, new SFMiYa(i10, (p158f4.AAnYcst) ((com.paytm.android.pd.tobank.states.MY3jR) getState().getValue()).uTIfLNK0().get(i10), null), 1, null);
            }
        }
    }

    public final void hLnhOuCL() {
        ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tobank.viewmodel.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPDToBankLanding.kD6QDVn(this.njNibPNp, (com.paytm.android.pd.tobank.states.MY3jR) obj);
            }
        });
    }

    public final Set j7Fl83() {
        return (Set) this.toBankAccCustomTypesSet.getValue();
    }

    public final Object jG8vLKI(Continuation continuation) {
        wsnPLH(this.defaultDispatcher, new Lx1jI(null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: lfkSI, reason: from getter */
    public final boolean getBankAccountsOnly() {
        return this.bankAccountsOnly;
    }

    public final void m9CVKvQy(final List list, final int maxCollapseItemCount) {
        ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tobank.viewmodel.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPDToBankLanding.sjlceay(list, maxCollapseItemCount, this, (com.paytm.android.pd.tobank.states.MY3jR) obj);
            }
        });
    }

    public final void mam7B(String str) {
        this.variant = str;
    }

    /* JADX INFO: renamed from: mbqfW, reason: from getter */
    public final UjGBKKw getIoDispatcher() {
        return this.ioDispatcher;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object mnnFu(Activity activity, int i10, Continuation continuation) {
        W7Cnq5 w7Cnq5;
        VPDToBankLanding vPDToBankLanding;
        Object objM429constructorimpl;
        Object next;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i11 = w7Cnq5.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i11 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object objAkPTh9t = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = w7Cnq5.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(objAkPTh9t);
            try {
                Result.Companion companion = Result.INSTANCE;
                O3.RFQ3AA8 communicator = getCommunicator();
                w7Cnq5.L$0 = this;
                w7Cnq5.I$0 = i10;
                w7Cnq5.label = 1;
                objAkPTh9t = communicator.akPTh9t(activity, w7Cnq5);
                if (objAkPTh9t == coroutine_suspended) {
                    return coroutine_suspended;
                }
                vPDToBankLanding = this;
            } catch (Throwable th2) {
                th = th2;
                vPDToBankLanding = this;
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = w7Cnq5.I$0;
            vPDToBankLanding = (VPDToBankLanding) w7Cnq5.L$0;
            try {
                ResultKt.throwOnFailure(objAkPTh9t);
            } catch (Throwable th3) {
                th = th3;
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th));
            }
        }
        objM429constructorimpl = Result.m429constructorimpl((p127e4.AAnYcst) objAkPTh9t);
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        p127e4.AAnYcst aAnYcst = (p127e4.AAnYcst) objM429constructorimpl;
        if (aAnYcst instanceof p127e4.AAnYcst.C1339AAnYcst) {
            p127e4.AAnYcst.C1339AAnYcst c1339AAnYcst = (p127e4.AAnYcst.C1339AAnYcst) aAnYcst;
            vPDToBankLanding.m9CVKvQy(c1339AAnYcst.eszJ2B0a(), i10);
            Iterator it2 = c1339AAnYcst.eszJ2B0a().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                String strDUI84 = ((p127e4.RFQ3AA8) next).dUI84();
                if (strDUI84 != null && StringsKt.contains$default((CharSequence) strDUI84, (CharSequence) p497q7.SFMiYa.PAYTM_IFSC, false, 2, (Object) null)) {
                    break;
                }
            }
            VPDBaseViewModel.mdZSo(vPDToBankLanding, null, vPDToBankLanding.new GU39Hcg(aAnYcst, (p127e4.RFQ3AA8) next, null), 1, null);
        } else {
            vPDToBankLanding.m9CVKvQy(CollectionsKt.emptyList(), i10);
        }
        return Unit.INSTANCE;
    }

    public final C3.LNd998w mpAwBV() {
        return (C3.LNd998w) this.recentChatAdapter.getValue();
    }

    public final String mtvoSHYx() {
        return Intrinsics.areEqual(this.variant, "toUpi") ? "mt_toUPIApps" : "mt_toBank";
    }

    public final void nMgzJAb(Activity activity, p158f4.AAnYcst data, by9d0b1.AAnYcst launchForResult) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(launchForResult, "launchForResult");
        if (data.eLbhX59K() == null) {
            return;
        }
        getCommunicator().bzHsCEa(activity, data.eLbhX59K(), launchForResult);
    }

    public final int nuVNgEgU() {
        return this.configStore.oZ7qYn();
    }

    public final void pOWyalWZ(MPCChatChannel channel, String source, String tabName) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        wsnPLH(this.defaultDispatcher, new VI3TfJlk(channel, source, !channel.isPinned ? G3.LNd998w.TO_BANK_BENEFICIARY_PINNED : G3.LNd998w.TO_BANK_BENEFICIARY_UNPINNED, tabName, null));
    }

    /* JADX INFO: renamed from: rFPiQv6, reason: from getter */
    public final String getVariant() {
        return this.variant;
    }

    public final Object rJf1uA1G(Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.ioDispatcher, new NUIvmoc(null), continuation);
    }

    public final void roOlr(p158f4.RFQ3AA8 tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        uGNMI(tab.eLbhX59K());
        ComposeList<p158f4.RFQ3AA8> composeListIvfTYNl = ((com.paytm.android.pd.tobank.states.MY3jR) pRC4y()).ivfTYNl();
        final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(composeListIvfTYNl, 10));
        for (p158f4.RFQ3AA8 rfq3aa8 : composeListIvfTYNl) {
            arrayList.add(Intrinsics.areEqual(rfq3aa8.ivfTYNl(), tab.ivfTYNl()) ? p158f4.RFQ3AA8.aXYSYCVY(rfq3aa8, true, null, null, null, 14, null) : p158f4.RFQ3AA8.aXYSYCVY(rfq3aa8, false, null, null, null, 14, null));
        }
        ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tobank.viewmodel.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPDToBankLanding.e6rmnLZn(arrayList, (com.paytm.android.pd.tobank.states.MY3jR) obj);
            }
        });
    }

    public final void sgsBv(final int index, final boolean isLoading) {
        ueK9oLv(new Function1() { // from class: com.paytm.android.pd.tobank.viewmodel.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPDToBankLanding.l7N8t(this.njNibPNp, index, isLoading, (com.paytm.android.pd.tobank.states.MY3jR) obj);
            }
        });
    }

    public final void uGNMI(final List customTypes) {
        boolean z10;
        if (customTypes.isEmpty()) {
            z10 = false;
        } else {
            List list = customTypes;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!Intrinsics.areEqual((String) it2.next(), ChannelCustomType.Types.P2BK.BANK)) {
                            z10 = false;
                        }
                    }
                }
            }
            z10 = true;
        }
        this.bankAccountsOnly = z10;
        C3.LNd998w.MY3jR.eszJ2B0a(mpAwBV(), 0L, new Function1() { // from class: com.paytm.android.pd.tobank.viewmodel.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPDToBankLanding.o8XBpFs(customTypes, (ChatChannelQuery.Builder) obj);
            }
        }, 1, null);
    }

    public final Object wbdsoq(HomeResponse homeResponse, boolean z10, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.defaultDispatcher, new U080F(homeResponse, z10, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void xh7Miikf(O3.RFQ3AA8 communicator) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new JQAVH(communicator, this, null), 3, null);
    }

    public final List xtQACAHT() {
        return (List) this.toBankAccCustomTypes.getValue();
    }

    public final void yFlnvGrD(Activity activity, FragmentManager fragmentManager, int index, p158f4.AAnYcst data) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(data, "data");
        this.performBankOperationOnAccRefId = data.eLbhX59K();
        if (data.eLbhX59K() == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), this.ioDispatcher, null, new Bv3FS(activity, data, index, fragmentManager, null), 2, null);
    }

    public final Pair ygu2r(MPCChatChannel channel, boolean subtitleShown) {
        LastMessage lastMessage = channel.lastMessage;
        Pair pairEszJ2B0a = this.previewTextAndDateUseCase.eszJ2B0a(lastMessage, true);
        TintedDrawable tintedDrawableSgCXktTD = null;
        if (com.paytm.android.pd.common.usecases.Lx1jI.dUI84(!StringsKt.isBlank((CharSequence) pairEszJ2B0a.getFirst()), com.paytm.android.pd.common.usecases.Lx1jI.ivfTYNl(lastMessage), this.configStore.eszJ2B0a(), subtitleShown, 0L, 16, null)) {
            String str = channel.subtitle;
            if (str == null) {
                str = "";
            }
            return new Pair(new Pair(str, str), null);
        }
        if (lastMessage instanceof LastMessage.PaymentMessage) {
            tintedDrawableSgCXktTD = com.paytm.android.pd.common.usecases.Lx1jI.oZ7qYn((LastMessage.PaymentMessage) lastMessage, getCommunicator());
        } else if (lastMessage instanceof LastMessage.OtherMessage) {
            tintedDrawableSgCXktTD = getCommunicator().sgCXktTD(((LastMessage.OtherMessage) lastMessage).getPrefixIcon());
        }
        return new Pair(pairEszJ2B0a, tintedDrawableSgCXktTD);
    }

    /* JADX INFO: renamed from: ytuWpJ, reason: from getter */
    public final boolean getShouldRefreshBankList() {
        return this.shouldRefreshBankList;
    }

    public final String ywA25jds() {
        return (String) this.toBankLandingUrl.getValue();
    }

    public final String zqwV0(String availableBalance, String prefix) {
        if (availableBalance == null) {
            return null;
        }
        return prefix + this.utility.osx7Pl0E(availableBalance);
    }
}
