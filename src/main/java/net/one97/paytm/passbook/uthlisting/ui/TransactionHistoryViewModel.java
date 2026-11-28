package net.one97.paytm.passbook.uthlisting.ui;

import Hg.PaymentHistoryResponse;
import Jg.UthFilterValue;
import Jg.UthSearchFilterMetaDataModel;
import Mg.PaymentHistoryTransactionItems;
import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.beans.searchFilterV2.UthFilter;
import net.one97.paytm.passbook.caching.db.PassbookCacheDB;
import net.one97.paytm.passbook.caching.db.uthListing.ROakya;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.Db8eU7XV;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.RNKsLmd;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JX\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u000e2\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010 \u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H\u0002¢\u0006\u0004\b \u0010\u001fJ#\u0010!\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H\u0002¢\u0006\u0004\b!\u0010\u001fJ#\u0010\"\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H\u0002¢\u0006\u0004\b\"\u0010\u001fJ,\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H\u0082@¢\u0006\u0004\b%\u0010&J,\u0010(\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020'2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H\u0082@¢\u0006\u0004\b(\u0010)J3\u0010-\u001a\u00020\u001a2\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H\u0002¢\u0006\u0004\b-\u0010.J#\u0010/\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H\u0002¢\u0006\u0004\b/\u0010\u001fJ\u0017\u00102\u001a\u0002002\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103JD\u00105\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010*2\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b5\u00106JI\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013082\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`\u00142\b\u00107\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b9\u0010:J9\u0010?\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020\u00132 \b\u0002\u0010>\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010<j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u0001`=H\u0002¢\u0006\u0004\b?\u0010@JU\u0010B\u001a\u00020\u001a2\u0006\u0010A\u001a\u00020\u000e2\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u001aH\u0014¢\u0006\u0004\bD\u0010EJ+\u0010I\u001a\u00020\u001a2\b\b\u0002\u0010F\u001a\u00020\u000e2\b\b\u0002\u0010G\u001a\u00020\u000e2\b\b\u0002\u0010H\u001a\u00020\u000e¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u0004\u0018\u00010+2\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u0004\u0018\u00010+2\u0006\u0010O\u001a\u00020\u0016¢\u0006\u0004\bP\u0010QR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001c\u0010_\u001a\b\u0012\u0004\u0012\u00020+0\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\"\u0010e\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010\u0010\"\u0004\bc\u0010dR\"\u0010l\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010p\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010g\u001a\u0004\bn\u0010i\"\u0004\bo\u0010kR2\u0010s\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010v\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010aR\u0018\u0010{\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR$\u0010\u0081\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b|\u0010u\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R'\u0010\u0085\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0082\u0001\u0010u\u001a\u0005\b\u0083\u0001\u0010~\"\u0006\b\u0084\u0001\u0010\u0080\u0001R\"\u0010\u0089\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001000\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001f\u0010\u0095\u0001\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0005\b\u0094\u0001\u0010\u0010R\u001d\u0010\u0099\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001000\u0096\u00018F¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001¨\u0006\u009a\u0001"}, d2 = {"Lnet/one97/paytm/passbook/uthlisting/ui/TransactionHistoryViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lki/MY3jR;", "repository", "Lnet/one97/paytm/passbook/uthlisting/domain/usercase/JQAVH;", "fetchUTHMetadataUseCase", "Lnet/one97/paytm/passbook/uthlisting/domain/usercase/N1vNRFSd;", "fetchDeltaApiUseCase", "Lkotlinx/coroutines/UjGBKKw;", "dispatcherDefault", "Landroid/content/Context;", "context", "<init>", "(Lki/MY3jR;Lnet/one97/paytm/passbook/uthlisting/domain/usercase/JQAVH;Lnet/one97/paytm/passbook/uthlisting/domain/usercase/N1vNRFSd;Lkotlinx/coroutines/UjGBKKw;Landroid/content/Context;)V", "", "rJZoEBN", "()Z", "hasNetworkConnection", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "finalParam", "", "numEntries", "Lkotlin/Function1;", "Lyh/AAnYcst;", "", "updateComposeUI", "fxjjp3L", "(ZLjava/util/HashMap;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lAA5v0F", "(Lkotlin/jvm/functions/Function1;)V", "lLajV96G", "gUh8W", "xaBTL6e", "Lnet/one97/paytm/passbook/uthlisting/data/repo/Lx1jI;", "deltaResponse", "nTsRtF9", "(Lnet/one97/paytm/passbook/uthlisting/data/repo/Lx1jI;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnet/one97/paytm/passbook/uthlisting/data/repo/Lx1jI$AAnYcst;", "zY0gbzI", "(Lnet/one97/paytm/passbook/uthlisting/data/repo/Lx1jI$AAnYcst;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "LMg/GU39Hcg;", "txns", "jcL6PiUV", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "kYt7w", "LJg/Bv3FS;", "data", "cS1hSU", "(LJg/Bv3FS;)LJg/Bv3FS;", "Lnet/one97/paytm/passbook/caching/db/uthListing/ROakya;", "eGN7m5", "(Ljava/util/HashMap;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "metaData", "", "kwniG", "(Ljava/util/HashMap;LJg/Bv3FS;)Ljava/util/Map;", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "eeGvX4e", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "networkChk", "lRish", "(ZLjava/util/HashMap;ILkotlin/jvm/functions/Function1;)V", "onCleared", "()V", "isSearch", "isFilter", "isFilterDeeplinkTriggered", "rOicYIrx", "(ZZZ)V", "Lyh/RFQ3AA8;", "transaction", "rGuJugJ", "(Lyh/RFQ3AA8;)LMg/GU39Hcg;", "index", "aaT6EaG", "(I)LMg/GU39Hcg;", "njNibPNp", "Lki/MY3jR;", "vo5p9AUA", "Lnet/one97/paytm/passbook/uthlisting/domain/usercase/JQAVH;", "gmzPK", "Lnet/one97/paytm/passbook/uthlisting/domain/usercase/N1vNRFSd;", "zYD7SXW6", "Lkotlinx/coroutines/UjGBKKw;", "xINpNt2d", "Landroid/content/Context;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "fdmP9GD", "Ljava/util/concurrent/CopyOnWriteArrayList;", "paymentHistoryTransactionItems", "vskcqLTQ", "Z", "getPaymentHistorySearchTriggered", "setPaymentHistorySearchTriggered", "(Z)V", "paymentHistorySearchTriggered", "pz7TsV", "Ljava/lang/String;", "hOufK", "()Ljava/lang/String;", "o8XBpFs", "(Ljava/lang/String;)V", SDKConstants.KEY_SSO_TOKEN, "dNE3s", "vtWRdB6", "uGNMI", "customerID", "i2VlO", "Ljava/util/HashMap;", "filterParams", "zigsCJW", "I", "listingSize", "ca3iT", "Lkotlinx/coroutines/IDClkQ0;", "bBHqyf", "Lkotlinx/coroutines/IDClkQ0;", "job", "xnFvJEz", "getCount", "()I", "setCount", "(I)V", "count", "cOkM2", "getOffset", "setOffset", "offset", "Landroidx/lifecycle/AfGFIA;", "sRtu3PUY", "Landroidx/lifecycle/AfGFIA;", "_uthSearchFilterMetaDataResponse", "Llb/MY3jR;", "ytgMq", "Llb/MY3jR;", "mutex", "Lnet/one97/paytm/passbook/caching/db/uthListing/AAnYcst;", "lw3QOa", "Lnet/one97/paytm/passbook/caching/db/uthListing/AAnYcst;", "uthCacheRules", "qLTwSRg", "Lkotlin/Lazy;", "m8rcW6", "transformUpiIdsEnabled", "Landroidx/lifecycle/ZKBAd;", "lJEvO", "()Landroidx/lifecycle/ZKBAd;", "uthSearchFilterMetaDataResponse", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TransactionHistoryViewModel extends Q5YIo {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public IDClkQ0 job;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public volatile int offset;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean hasNetworkConnection;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String customerID;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public CopyOnWriteArrayList paymentHistoryTransactionItems;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.uthlisting.domain.usercase.N1vNRFSd fetchDeltaApiUseCase;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public HashMap filterParams;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public net.one97.paytm.passbook.caching.db.uthListing.AAnYcst uthCacheRules;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final p325ki.MY3jR repository;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String ssoToken;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Lazy transformUpiIdsEnabled;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public AfGFIA _uthSearchFilterMetaDataResponse;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.uthlisting.domain.usercase.JQAVH fetchUTHMetadataUseCase;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public volatile boolean paymentHistorySearchTriggered;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public volatile int count;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final p349lb.MY3jR mutex;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final UjGBKKw dispatcherDefault;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public int listingSize;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[net.one97.paytm.passbook.uthlisting.data.repo.N1vNRFSd.values().length];
            try {
                iArr[net.one97.paytm.passbook.uthlisting.data.repo.N1vNRFSd.EMPTY_SSO_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[net.one97.paytm.passbook.uthlisting.data.repo.N1vNRFSd.EMPTY_DELTA_PARAMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isFilter;
        final /* synthetic */ boolean $isFilterDeeplinkTriggered;
        final /* synthetic */ boolean $isSearch;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(boolean z10, boolean z11, boolean z12, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$isSearch = z10;
            this.$isFilter = z11;
            this.$isFilterDeeplinkTriggered = z12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(boolean z10, TransactionHistoryViewModel transactionHistoryViewModel, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel) {
            if (z10 || net.one97.paytm.passbook.metadata.RFQ3AA8.eszJ2B0a.rtsRj()) {
                transactionHistoryViewModel._uthSearchFilterMetaDataResponse.postValue(uthSearchFilterMetaDataModel);
            } else {
                transactionHistoryViewModel._uthSearchFilterMetaDataResponse.postValue(transactionHistoryViewModel.cS1hSU(uthSearchFilterMetaDataModel));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransactionHistoryViewModel.this.new GU39Hcg(this.$isSearch, this.$isFilter, this.$isFilterDeeplinkTriggered, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.metadata.RFQ3AA8 rfq3aa8 = net.one97.paytm.passbook.metadata.RFQ3AA8.eszJ2B0a;
                final boolean z10 = this.$isFilterDeeplinkTriggered;
                final TransactionHistoryViewModel transactionHistoryViewModel = TransactionHistoryViewModel.this;
                Function1 function1 = new Function1() { // from class: net.one97.paytm.passbook.uthlisting.ui.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return TransactionHistoryViewModel.GU39Hcg.invokeSuspend$lambda$0(z10, transactionHistoryViewModel, (UthSearchFilterMetaDataModel) obj2);
                    }
                };
                Function0 function0 = new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                UjGBKKw ujGBKKwAXYSYCVY = kotlinx.coroutines.Q5YIo.aXYSYCVY();
                net.one97.paytm.passbook.uthlisting.domain.usercase.JQAVH jqavh = TransactionHistoryViewModel.this.fetchUTHMetadataUseCase;
                boolean z11 = this.$isSearch;
                boolean z12 = this.$isFilter;
                String ssoToken = TransactionHistoryViewModel.this.getSsoToken();
                String customerID = TransactionHistoryViewModel.this.getCustomerID();
                boolean z13 = !this.$isFilterDeeplinkTriggered;
                this.label = 1;
                if (net.one97.paytm.passbook.metadata.RFQ3AA8.qLLw0g(rfq3aa8, function1, function0, ujGBKKwAXYSYCVY, jqavh, z11, z12, ssoToken, customerID, z13, false, this, ConstantsKt.MINIMUM_BLOCK_SIZE, null) == coroutine_suspended) {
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
    public static final class HicDZW implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((UthFilter) obj).getDisplayOrder(), ((UthFilter) obj2).getDisplayOrder());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((PaymentHistoryTransactionItems) obj2).getTxnDate(), ((PaymentHistoryTransactionItems) obj).getTxnDate());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ HashMap<String, String> $finalParam;
        final /* synthetic */ int $numEntries;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(HashMap<String, String> map, int i10, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$finalParam = map;
            this.$numEntries = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransactionHistoryViewModel.this.new LNd998w(this.$finalParam, this.$numEntries, continuation);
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
            TransactionHistoryViewModel transactionHistoryViewModel = TransactionHistoryViewModel.this;
            HashMap<String, String> map = this.$finalParam;
            int i11 = this.$numEntries;
            this.label = 1;
            Object objEGN7m5 = transactionHistoryViewModel.eGN7m5(map, i11, this);
            return objEGN7m5 == coroutine_suspended ? coroutine_suspended : objEGN7m5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<ROakya>> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return TransactionHistoryViewModel.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TransactionHistoryViewModel transactionHistoryViewModel = TransactionHistoryViewModel.this;
            transactionHistoryViewModel.uthCacheRules = net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.aXYSYCVY.eszJ2B0a(PassbookCacheDB.INSTANCE.eLbhX59K(transactionHistoryViewModel.context));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<p744yh.AAnYcst, Unit> $updateComposeUI;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(Function1<? super p744yh.AAnYcst, Unit> function1, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$updateComposeUI = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransactionHistoryViewModel.this.new N1vNRFSd(this.$updateComposeUI, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
        
            if (r1.nTsRtF9((net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI) r12, r3, r11) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r12)
                r8 = r11
                goto L4c
            L13:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1b:
                kotlin.ResultKt.throwOnFailure(r12)
                r8 = r11
                goto L3d
            L20:
                kotlin.ResultKt.throwOnFailure(r12)
                net.one97.paytm.passbook.uthlisting.ui.TransactionHistoryViewModel r12 = net.one97.paytm.passbook.uthlisting.ui.TransactionHistoryViewModel.this
                net.one97.paytm.passbook.uthlisting.domain.usercase.N1vNRFSd r4 = net.one97.paytm.passbook.uthlisting.ui.TransactionHistoryViewModel.n40GqHTQ(r12)
                pi.LNd998w r12 = p477pi.LNd998w.UTH_WIDGET
                java.lang.String r5 = r12.getSource()
                r11.label = r3
                r6 = 0
                r7 = 0
                r9 = 6
                r10 = 0
                r8 = r11
                java.lang.Object r12 = net.one97.paytm.passbook.uthlisting.domain.usercase.N1vNRFSd.aXYSYCVY(r4, r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L3d
                goto L4b
            L3d:
                net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI r12 = (net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI) r12
                net.one97.paytm.passbook.uthlisting.ui.TransactionHistoryViewModel r1 = net.one97.paytm.passbook.uthlisting.ui.TransactionHistoryViewModel.this
                kotlin.jvm.functions.Function1<yh.AAnYcst, kotlin.Unit> r3 = r8.$updateComposeUI
                r8.label = r2
                java.lang.Object r12 = net.one97.paytm.passbook.uthlisting.ui.TransactionHistoryViewModel.pYrsb(r1, r12, r3, r11)
                if (r12 != r0) goto L4c
            L4b:
                return r0
            L4c:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.ui.TransactionHistoryViewModel.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TransactionHistoryViewModel.this.fxjjp3L(false, null, 0, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<p744yh.AAnYcst, Unit> $updateComposeUI;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public W7Cnq5(Function1<? super p744yh.AAnYcst, Unit> function1, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$updateComposeUI = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransactionHistoryViewModel.this.new W7Cnq5(this.$updateComposeUI, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TransactionHistoryViewModel transactionHistoryViewModel;
            p349lb.MY3jR mY3jR;
            Function1<p744yh.AAnYcst, Unit> function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                p349lb.MY3jR mY3jR2 = TransactionHistoryViewModel.this.mutex;
                transactionHistoryViewModel = TransactionHistoryViewModel.this;
                Function1<p744yh.AAnYcst, Unit> function2 = this.$updateComposeUI;
                this.L$0 = mY3jR2;
                this.L$1 = transactionHistoryViewModel;
                this.L$2 = function2;
                this.label = 1;
                if (mY3jR2.osx7Pl0E(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mY3jR = mY3jR2;
                function1 = function2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function1 = (Function1) this.L$2;
                transactionHistoryViewModel = (TransactionHistoryViewModel) this.L$1;
                mY3jR = (p349lb.MY3jR) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                transactionHistoryViewModel.gUh8W(function1);
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                mY3jR.dUI84(null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<p744yh.AAnYcst, Unit> $updateComposeUI;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public XbU7b(Function1<? super p744yh.AAnYcst, Unit> function1, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$updateComposeUI = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = TransactionHistoryViewModel.this.new XbU7b(this.$updateComposeUI, continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            QLaNltKD qLaNltKD;
            HashMap map;
            Object objEszJ2B0a;
            Boolean boolIsRetryAble;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            boolean zBooleanValue = false;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                qLaNltKD = (QLaNltKD) this.L$0;
                p477pi.XbU7b xbU7b = p477pi.XbU7b.eszJ2B0a;
                UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) TransactionHistoryViewModel.this.lJEvO().getValue();
                String strIvfTYNl = xbU7b.ivfTYNl(uthSearchFilterMetaDataModel != null ? uthSearchFilterMetaDataModel.getRoutingInfo() : null, CJRConstants.PASS_UTH_SOURCE_SCREEN_PASSBOOK_LANDING, false);
                p325ki.MY3jR mY3jR = TransactionHistoryViewModel.this.repository;
                HashMap map2 = TransactionHistoryViewModel.this.filterParams;
                if (map2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterParams");
                    map = null;
                } else {
                    map = map2;
                }
                String ssoToken = TransactionHistoryViewModel.this.getSsoToken();
                String customerID = TransactionHistoryViewModel.this.getCustomerID();
                this.L$0 = qLaNltKD;
                this.label = 1;
                objEszJ2B0a = p325ki.MY3jR.C1496MY3jR.eszJ2B0a(mY3jR, null, null, map, ssoToken, customerID, strIvfTYNl, null, this, 2, null);
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                QLaNltKD qLaNltKD2 = (QLaNltKD) this.L$0;
                ResultKt.throwOnFailure(obj);
                qLaNltKD = qLaNltKD2;
                objEszJ2B0a = obj;
            }
            p597th.AAnYcst aAnYcst = (p597th.AAnYcst) objEszJ2B0a;
            if (YcaGN.rjljd6i(qLaNltKD)) {
                PaymentHistoryResponse paymentHistoryResponse = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
                ArrayList<PaymentHistoryTransactionItems> txns = paymentHistoryResponse != null ? paymentHistoryResponse.getTxns() : null;
                if (txns == null || txns.isEmpty()) {
                    PaymentHistoryResponse paymentHistoryResponse2 = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
                    String message = paymentHistoryResponse2 != null ? paymentHistoryResponse2.getMessage() : null;
                    PaymentHistoryResponse paymentHistoryResponse3 = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
                    if (paymentHistoryResponse3 != null && (boolIsRetryAble = paymentHistoryResponse3.isRetryAble()) != null) {
                        zBooleanValue = boolIsRetryAble.booleanValue();
                    }
                    boolean z10 = zBooleanValue;
                    PaymentHistoryResponse paymentHistoryResponse4 = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
                    if (Intrinsics.areEqual(paymentHistoryResponse4 != null ? paymentHistoryResponse4.getResponseCode() : null, "4010")) {
                        message = TransactionHistoryViewModel.this.context.getString(Gyx10a.pb_no_data_response);
                    }
                    this.$updateComposeUI.invoke(new p744yh.AAnYcst(false, new p744yh.MY3jR(message, z10, null, null, null, false, 0, 0, 252, null), null, null, 12, null));
                    TransactionHistoryViewModel.this.eeGvX4e("passbook_section_loading_failed", CollectionsKt.arrayListOf("api_error"));
                } else {
                    TransactionHistoryViewModel transactionHistoryViewModel = TransactionHistoryViewModel.this;
                    PaymentHistoryResponse paymentHistoryResponse5 = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
                    transactionHistoryViewModel.jcL6PiUV(paymentHistoryResponse5 != null ? paymentHistoryResponse5.getTxns() : null, this.$updateComposeUI);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public TransactionHistoryViewModel(p325ki.MY3jR repository, net.one97.paytm.passbook.uthlisting.domain.usercase.JQAVH fetchUTHMetadataUseCase, net.one97.paytm.passbook.uthlisting.domain.usercase.N1vNRFSd n1vNRFSd, UjGBKKw dispatcherDefault, @ApplicationContext Context context) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(fetchUTHMetadataUseCase, "fetchUTHMetadataUseCase");
        Intrinsics.checkNotNullParameter(dispatcherDefault, "dispatcherDefault");
        Intrinsics.checkNotNullParameter(context, "context");
        this.repository = repository;
        this.fetchUTHMetadataUseCase = fetchUTHMetadataUseCase;
        this.fetchDeltaApiUseCase = n1vNRFSd;
        this.dispatcherDefault = dispatcherDefault;
        this.context = context;
        this.paymentHistoryTransactionItems = new CopyOnWriteArrayList();
        this.ssoToken = "";
        this.customerID = "";
        this._uthSearchFilterMetaDataResponse = new AfGFIA();
        this.mutex = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
        this.transformUpiIdsEnabled = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TransactionHistoryViewModel.zqwV0());
            }
        });
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), null, new MY3jR(null), 2, null);
    }

    public static final Unit ahxwvx7() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UthSearchFilterMetaDataModel cS1hSU(UthSearchFilterMetaDataModel data) {
        List<UthFilterValue> values;
        Object next;
        List<UthFilter> filters = data.getFilters();
        if (filters != null) {
            Iterator<T> it2 = filters.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!StringsKt.equals(((UthFilter) next).getRequestParam(), "paymentSystem", true));
            UthFilter uthFilter = (UthFilter) next;
            if (uthFilter != null) {
                uthFilter.setActive(Boolean.FALSE);
            }
        }
        List<UthFilter> filters2 = data.getFilters();
        if (filters2 != null && !filters2.isEmpty()) {
            List<UthFilter> filters3 = data.getFilters();
            Intrinsics.checkNotNull(filters3, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.passbook.beans.searchFilterV2.UthFilter>");
            ArrayList arrayList = new ArrayList();
            for (Object obj : (ArrayList) filters3) {
                UthFilter uthFilter2 = (UthFilter) obj;
                if (Intrinsics.areEqual(uthFilter2.isActive(), Boolean.TRUE) && (values = uthFilter2.getValues()) != null && !values.isEmpty()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() > 1) {
                CollectionsKt.sortWith(arrayList, new HicDZW());
            }
            data.setFilters(arrayList);
        }
        return data;
    }

    public static /* synthetic */ void dQccS3(TransactionHistoryViewModel transactionHistoryViewModel, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        transactionHistoryViewModel.rOicYIrx(z10, z11, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void eeGvX4e(String action, ArrayList labels) {
        net.one97.paytm.passbook.utility.CuakH3s9.eszJ2B0a.eszJ2B0a(this.context, "receive_money", action, labels, null, "mt_p2p_receive_money", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0056  */
    private final Map kwniG(HashMap finalParam, UthSearchFilterMetaDataModel metaData) {
        List listSplit$default;
        List listSplit$default2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Object objRemove;
        Map mutableMap = MapsKt.toMutableMap(finalParam);
        if (metaData != null) {
            HashMap<String, String> txnCategoryMapping = metaData.getTxnCategoryMapping();
            HashMap<String, String> statusKeyMapping = metaData.getStatusKeyMapping();
            String str = (String) mutableMap.get(p524r4.HicDZW.KEY_TXN_CATEGORY);
            if (str == null) {
                listSplit$default = null;
            } else {
                String str2 = str.length() > 0 ? str : null;
                if (str2 != null) {
                    listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{","}, false, 0, 6, (Object) null);
                } else {
                    listSplit$default = null;
                }
            }
            String str3 = (String) mutableMap.get("status");
            if (str3 == null) {
                listSplit$default2 = null;
            } else {
                String str4 = str3.length() > 0 ? str3 : null;
                if (str4 != null) {
                    listSplit$default2 = StringsKt.split$default((CharSequence) str4, new String[]{","}, false, 0, 6, (Object) null);
                } else {
                    listSplit$default2 = null;
                }
            }
            if (listSplit$default != null) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    String str5 = txnCategoryMapping != null ? txnCategoryMapping.get((String) it2.next()) : null;
                    if (str5 != null) {
                        arrayList3.add(str5);
                    }
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            if (arrayList == null || arrayList.isEmpty()) {
                mutableMap.remove(p524r4.HicDZW.KEY_TXN_CATEGORY);
            } else {
                mutableMap.put(p524r4.HicDZW.KEY_TXN_CATEGORY, CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null));
            }
            if (listSplit$default2 != null) {
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = listSplit$default2.iterator();
                while (it3.hasNext()) {
                    String str6 = statusKeyMapping != null ? statusKeyMapping.get((String) it3.next()) : null;
                    if (str6 != null) {
                        arrayList4.add(str6);
                    }
                }
                arrayList2 = arrayList4;
            } else {
                arrayList2 = null;
            }
            if (arrayList2 == null || arrayList2.isEmpty()) {
                objRemove = mutableMap.remove("status");
            } else {
                mutableMap.put("status", CollectionsKt.joinToString$default(arrayList2, ",", null, null, 0, null, null, 62, null));
                objRemove = Unit.INSTANCE;
            }
            if (objRemove != null) {
                return mutableMap;
            }
        }
        mutableMap.put(p524r4.HicDZW.KEY_TXN_CATEGORY, "2");
        Unit unit = Unit.INSTANCE;
        return mutableMap;
    }

    private final boolean m8rcW6() {
        return ((Boolean) this.transformUpiIdsEnabled.getValue()).booleanValue();
    }

    public static final Unit mnnFu(TransactionHistoryViewModel transactionHistoryViewModel, Ref.BooleanRef booleanRef, Function1 function1) {
        transactionHistoryViewModel.count++;
        boolean z10 = booleanRef.element;
        transactionHistoryViewModel.paymentHistoryTransactionItems.size();
        System.out.getClass();
        if (booleanRef.element && transactionHistoryViewModel.paymentHistoryTransactionItems.size() == transactionHistoryViewModel.count) {
            transactionHistoryViewModel.kYt7w(function1);
        }
        return Unit.INSTANCE;
    }

    private final boolean rJZoEBN() {
        return RNKsLmd.eszJ2B0a.sMxPLer(this.context);
    }

    public static final boolean zqwV0() {
        return GTMLoader.eszJ2B0a.dSqtT();
    }

    public final PaymentHistoryTransactionItems aaT6EaG(int index) {
        return (PaymentHistoryTransactionItems) CollectionsKt.getOrNull(this.paymentHistoryTransactionItems, index);
    }

    public final Object eGN7m5(HashMap map, int i10, Continuation continuation) {
        Long longOrNull;
        Map mapKwniG = kwniG(map, (UthSearchFilterMetaDataModel) lJEvO().getValue());
        String str = (String) map.get("paymentSystem");
        long jLongValue = 0;
        if (str != null && StringsKt.contains$default((CharSequence) str, (CharSequence) "upi_credit_card", false, 2, (Object) null) && (longOrNull = StringsKt.toLongOrNull(GTMLoader.eszJ2B0a.m7KrVcu())) != null) {
            jLongValue = longOrNull.longValue();
        }
        net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = this.uthCacheRules;
        if (aAnYcst == null) {
            return null;
        }
        int i11 = 1 + i10;
        return aAnYcst.wtGiK9b(mapKwniG, i11, i11 * this.offset, 1000 * jLongValue, 1, m8rcW6(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fxjjp3L(boolean z10, HashMap map, int i10, Function1 function1, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        TransactionHistoryViewModel transactionHistoryViewModel;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i11 = rfq3aa8.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i11 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objDUI84 = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = rfq3aa8.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKwEszJ2B0a = p467p7.AAnYcst.eszJ2B0a.eszJ2B0a();
            LNd998w lNd998w = new LNd998w(map, i10, null);
            rfq3aa8.L$0 = this;
            rfq3aa8.L$1 = function1;
            rfq3aa8.I$0 = i10;
            rfq3aa8.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwEszJ2B0a, lNd998w, rfq3aa8);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
            transactionHistoryViewModel = this;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = rfq3aa8.I$0;
            function1 = (Function1) rfq3aa8.L$1;
            transactionHistoryViewModel = (TransactionHistoryViewModel) rfq3aa8.L$0;
            ResultKt.throwOnFailure(objDUI84);
        }
        List list = (List) objDUI84;
        transactionHistoryViewModel.paymentHistorySearchTriggered = true;
        List list2 = list;
        if (list2 == null || list2.isEmpty() || list.size() < i10) {
            transactionHistoryViewModel.lAA5v0F(function1);
        } else {
            List listAXYSYCVY = p507qi.MY3jR.eszJ2B0a.aXYSYCVY(list);
            Intrinsics.checkNotNull(listAXYSYCVY, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems>");
            transactionHistoryViewModel.jcL6PiUV((ArrayList) listAXYSYCVY, function1);
        }
        return Unit.INSTANCE;
    }

    public final void gUh8W(Function1 updateComposeUI) {
        xaBTL6e(updateComposeUI);
    }

    /* JADX INFO: renamed from: hOufK, reason: from getter */
    public final String getSsoToken() {
        return this.ssoToken;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0043  */
    public final void jcL6PiUV(List txns, final Function1 updateComposeUI) {
        List<PaymentHistoryTransactionItems> listTake;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (txns != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : txns) {
                if (!Intrinsics.areEqual(((PaymentHistoryTransactionItems) obj).isHiddenTxn(), Boolean.TRUE)) {
                    arrayList.add(obj);
                }
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList, new JQAVH());
            if (listSortedWith != null) {
                listTake = CollectionsKt.take(listSortedWith, this.listingSize);
            } else {
                listTake = null;
            }
        } else {
            listTake = null;
        }
        if (listTake != null) {
            for (PaymentHistoryTransactionItems paymentHistoryTransactionItems : listTake) {
                if (!this.paymentHistoryTransactionItems.contains(paymentHistoryTransactionItems) && !Intrinsics.areEqual(paymentHistoryTransactionItems.isHiddenTxn(), Boolean.TRUE)) {
                    Db8eU7XV.eszJ2B0a.eszJ2B0a(paymentHistoryTransactionItems, true);
                    this.paymentHistoryTransactionItems.add(paymentHistoryTransactionItems);
                    RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                    rNKsLmd.hOK23P5(paymentHistoryTransactionItems, CuakH3s9.eszJ2B0a(this), new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.AAnYcst
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TransactionHistoryViewModel.ahxwvx7();
                        }
                    });
                    rNKsLmd.ajI4U(paymentHistoryTransactionItems, CuakH3s9.eszJ2B0a(this), new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TransactionHistoryViewModel.mnnFu(this.njNibPNp, booleanRef, updateComposeUI);
                        }
                    });
                }
            }
        }
        booleanRef.element = true;
    }

    public final void kYt7w(Function1 updateComposeUI) {
        updateComposeUI.invoke(new p744yh.AAnYcst(false, null, null, p507qi.MY3jR.eszJ2B0a.eLbhX59K(this.paymentHistoryTransactionItems), 6, null));
        eeGvX4e("passbook_section_loaded", CollectionsKt.arrayListOf(String.valueOf(this.paymentHistoryTransactionItems.size())));
    }

    public final void lAA5v0F(Function1 updateComposeUI) {
        this.paymentHistorySearchTriggered = true;
        if (this.hasNetworkConnection) {
            dQccS3(this, false, false, false, 7, null);
            lLajV96G(updateComposeUI);
        } else {
            eeGvX4e("passbook_section_loading_failed", CollectionsKt.arrayListOf(SFMiYa.WEEX_GPS_STATUS_CODE_NO_INTERNET));
            updateComposeUI.invoke(new p744yh.AAnYcst(false, new p744yh.MY3jR(null, false, Gh.MY3jR.RFQ3AA8.eszJ2B0a, null, null, false, 0, 0, 250, null), null, null, 12, null));
        }
    }

    public final ZKBAd lJEvO() {
        return this._uthSearchFilterMetaDataResponse;
    }

    public final void lLajV96G(Function1 updateComposeUI) {
        IDClkQ0 iDClkQ0;
        IDClkQ0 iDClkQ1 = this.job;
        if (iDClkQ1 != null && iDClkQ1.isActive() && (iDClkQ0 = this.job) != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.job = Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new XbU7b(updateComposeUI, null), 3, null);
    }

    public final void lRish(boolean networkChk, HashMap finalParam, int numEntries, Function1 updateComposeUI) {
        Intrinsics.checkNotNullParameter(finalParam, "finalParam");
        Intrinsics.checkNotNullParameter(updateComposeUI, "updateComposeUI");
        this.paymentHistoryTransactionItems.clear();
        this.count = 0;
        this.filterParams = finalParam;
        this.listingSize = numEntries;
        this.hasNetworkConnection = networkChk;
        if (!networkChk) {
            eeGvX4e("passbook_section_loading_failed", CollectionsKt.arrayListOf(SFMiYa.WEEX_GPS_STATUS_CODE_NO_INTERNET));
            updateComposeUI.invoke(new p744yh.AAnYcst(false, new p744yh.MY3jR(null, false, Gh.MY3jR.RFQ3AA8.eszJ2B0a, null, null, false, 0, 0, 250, null), null, null, 12, null));
        } else if (rJZoEBN()) {
            Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), null, new W7Cnq5(updateComposeUI, null), 2, null);
        } else {
            lAA5v0F(updateComposeUI);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    public final Object nTsRtF9(net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI lx1jI, Function1 function1, Continuation continuation) {
        if (lx1jI instanceof net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI.AAnYcst) {
            Object objZY0gbzI = zY0gbzI((net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI.AAnYcst) lx1jI, function1, continuation);
            return objZY0gbzI == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZY0gbzI : Unit.INSTANCE;
        }
        if (!(lx1jI instanceof net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI.MY3jR)) {
            throw new NoWhenBranchMatchedException();
        }
        net.one97.paytm.passbook.uthlisting.data.repo.LNd998w lNd998wEszJ2B0a = ((net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI.MY3jR) lx1jI).eszJ2B0a();
        if (lNd998wEszJ2B0a instanceof net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.MY3jR) {
            int i10 = AAnYcst.eszJ2B0a[((net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.MY3jR) lNd998wEszJ2B0a).eszJ2B0a().ordinal()];
            if (i10 == 1) {
                function1.invoke(new p744yh.AAnYcst(false, new p744yh.MY3jR(null, false, null, null, null, false, 0, 0, 252, null), null, null, 12, null));
                eeGvX4e("passbook_section_loading_failed", CollectionsKt.arrayListOf("api_error"));
            } else if (i10 == 2) {
                lAA5v0F(function1);
            }
        } else {
            if (!(lNd998wEszJ2B0a instanceof net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.AAnYcst)) {
                throw new NoWhenBranchMatchedException();
            }
            Integer numEszJ2B0a = ((net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.AAnYcst) lNd998wEszJ2B0a).eszJ2B0a();
            if (numEszJ2B0a == null || numEszJ2B0a.intValue() != 401) {
                lAA5v0F(function1);
            }
        }
        return Unit.INSTANCE;
    }

    public final void o8XBpFs(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ssoToken = str;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        IDClkQ0 iDClkQ0 = this.job;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.paymentHistoryTransactionItems.clear();
        super.onCleared();
    }

    public final PaymentHistoryTransactionItems rGuJugJ(p744yh.RFQ3AA8 transaction) {
        Object next;
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Iterator it2 = this.paymentHistoryTransactionItems.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            if (Intrinsics.areEqual(transaction.yxejkub(), ((PaymentHistoryTransactionItems) next).getTxnId())) {
                return (PaymentHistoryTransactionItems) next;
            }
        }
        next = null;
        return (PaymentHistoryTransactionItems) next;
    }

    public final void rOicYIrx(boolean isSearch, boolean isFilter, boolean isFilterDeeplinkTriggered) {
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new GU39Hcg(isSearch, isFilter, isFilterDeeplinkTriggered, null), 3, null);
    }

    public final void uGNMI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.customerID = str;
    }

    /* JADX INFO: renamed from: vtWRdB6, reason: from getter */
    public final String getCustomerID() {
        return this.customerID;
    }

    public final void xaBTL6e(Function1 updateComposeUI) {
        if (this.fetchDeltaApiUseCase == null) {
            return;
        }
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new N1vNRFSd(updateComposeUI, null), 3, null);
    }

    public final Object zY0gbzI(net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI.AAnYcst aAnYcst, Function1 function1, Continuation continuation) {
        if (aAnYcst.osx7Pl0E() && aAnYcst.ivfTYNl().isEmpty()) {
            lAA5v0F(function1);
            return Unit.INSTANCE;
        }
        boolean z10 = this.hasNetworkConnection;
        HashMap map = this.filterParams;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterParams");
            map = null;
        }
        Object objFxjjp3L = fxjjp3L(z10, map, this.listingSize, function1, continuation);
        return objFxjjp3L == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFxjjp3L : Unit.INSTANCE;
    }
}
