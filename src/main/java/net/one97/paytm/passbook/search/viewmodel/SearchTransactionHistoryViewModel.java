package net.one97.paytm.passbook.search.viewmodel;

import Jg.UthFilterValue;
import Jg.UthSearchFilterMetaDataModel;
import Mg.JmXmcSi;
import Mg.PaymentHistoryTransactionItems;
import Mg.U080F;
import Mj.UpiSinglePspBankAccount;
import android.app.Application;
import androidx.compose.ui.text.Kuh1mAB7;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.ZKBAd;
import com.google.gson.JsonObject;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.beans.searchFilterV2.UthFilter;
import net.one97.paytm.passbook.caching.db.PassbookCacheDB;
import net.one97.paytm.passbook.caching.db.uthListing.ROakya;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.passbook.utility.Db8eU7XV;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.NUIvmoc;
import net.one97.paytm.passbook.utility.RNKsLmd;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p386mh.HideUnHideResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B_\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015JQ\u0010\u001f\u001a\u00020\u001e2\"\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016j\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017`\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010%\u001a\u00020\u001e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010$\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u00020\u001e2\b\u0010+\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b,\u0010-Jk\u00103\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020.2R\u00102\u001aN\u0012\u0004\u0012\u00020\u0017\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u000100j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u0001`10\u0016j&\u0012\u0004\u0012\u00020\u0017\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u000100j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u0001`1`\u0018H\u0002¢\u0006\u0004\b3\u00104J<\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u0001052\"\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016j\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017`\u0018H\u0082@¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u001cH\u0002¢\u0006\u0004\b9\u0010:JD\u0010=\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020\u001c2\"\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016j\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017`\u00182\u0006\u0010<\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b=\u0010>J;\u0010F\u001a\u00020\u001e2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001e0C2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001e0CH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\u001e2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bJ\u0010KJ\u0015\u0010N\u001a\u00020\u001e2\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\u001e¢\u0006\u0004\bP\u0010QJ\r\u0010R\u001a\u00020\u0017¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020\u001c¢\u0006\u0004\bT\u0010:Ja\u0010W\u001a\u00020\u001e2\"\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016j\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017`\u00182\b\b\u0002\u0010U\u001a\u00020\u001c2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u00172\u0006\u0010;\u001a\u00020\u001c2\b\b\u0002\u0010V\u001a\u00020\u001c¢\u0006\u0004\bW\u0010XJ\u001d\u0010Z\u001a\u00020\u001e2\u000e\u0010Y\u001a\n\u0012\u0004\u0012\u00020?\u0018\u000105¢\u0006\u0004\bZ\u0010[J\r\u0010\\\u001a\u00020\u001e¢\u0006\u0004\b\\\u0010QJ)\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170_2\u0006\u0010]\u001a\u00020\u001c2\u0006\u0010^\u001a\u00020\u001c¢\u0006\u0004\b`\u0010aJ+\u0010e\u001a\u00020\u001e2\b\b\u0002\u0010b\u001a\u00020\u001c2\b\b\u0002\u0010c\u001a\u00020\u001c2\b\b\u0002\u0010d\u001a\u00020\u001c¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020\u001e2\b\u0010g\u001a\u0004\u0018\u00010'¢\u0006\u0004\bh\u0010iJ\r\u0010j\u001a\u00020\u001e¢\u0006\u0004\bj\u0010QJG\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170l2\"\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016j\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017`\u00182\b\u0010k\u001a\u0004\u0018\u00010'¢\u0006\u0004\bm\u0010nJ<\u0010o\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020\u001c2\"\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016j\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017`\u0018H\u0086@¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020\u001eH\u0014¢\u0006\u0004\bq\u0010QJM\u0010r\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020\u001c2\"\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016j\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017`\u00182\b\b\u0002\u0010U\u001a\u00020\u001c2\b\b\u0002\u0010<\u001a\u00020\u001c¢\u0006\u0004\br\u0010sJ1\u0010t\u001a\u00020\u001e2\u0006\u0010@\u001a\u00020A2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001e0C2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001e0C¢\u0006\u0004\bt\u0010uJ\u001d\u0010x\u001a\u00020\u001e2\u0006\u0010v\u001a\u00020\u00172\u0006\u0010w\u001a\u00020\u001c¢\u0006\u0004\bx\u0010yJ\u0015\u0010{\u001a\u00020\u001e2\u0006\u0010z\u001a\u00020\u0017¢\u0006\u0004\b{\u0010-J\u0015\u0010}\u001a\n\u0012\u0004\u0012\u00020|\u0018\u000105¢\u0006\u0004\b}\u0010~J!\u0010\u0081\u0001\u001a\u00020\u001e2\u0006\u0010\u007f\u001a\u00020\u00172\u0007\u0010\u0080\u0001\u001a\u00020\u0017¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0090\u0001R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0090\u0001R(\u0010\u0098\u0001\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0005\b\u0095\u0001\u0010:\"\u0006\b\u0096\u0001\u0010\u0097\u0001R(\u0010\u009c\u0001\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0099\u0001\u0010\u0094\u0001\u001a\u0005\b\u009a\u0001\u0010:\"\u0006\b\u009b\u0001\u0010\u0097\u0001R&\u0010\u001a\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0005\b\u009f\u0001\u0010S\"\u0005\b \u0001\u0010-R\u001c\u0010¤\u0001\u001a\u0005\u0018\u00010¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R&\u0010\u001b\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¥\u0001\u0010\u009e\u0001\u001a\u0005\b¦\u0001\u0010S\"\u0005\b§\u0001\u0010-R5\u0010®\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170l8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R\u0081\u0001\u0010²\u0001\u001aZ\u0012\u0004\u0012\u00020\u0017\u0012P\u0012N\u0012\u0004\u0012\u00020\u0017\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u000100j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u0001`10\u0016j&\u0012\u0004\u0012\u00020\u0017\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u000100j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u0001`1`\u00180l8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010©\u0001\u001a\u0006\b°\u0001\u0010«\u0001\"\u0006\b±\u0001\u0010\u00ad\u0001R\u001e\u0010¶\u0001\u001a\t\u0012\u0004\u0012\u00020L0³\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R#\u0010¼\u0001\u001a\t\u0012\u0004\u0012\u00020L0·\u00018\u0006¢\u0006\u0010\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001R)\u0010À\u0001\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b½\u0001\u0010\u009e\u0001\u001a\u0005\b¾\u0001\u0010S\"\u0005\b¿\u0001\u0010-R0\u0010Æ\u0001\u001a\u000b\u0012\u0005\u0012\u00030Á\u0001\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0005\bÄ\u0001\u0010~\"\u0005\bÅ\u0001\u0010[R!\u0010É\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R \u0010Ì\u0001\u001a\t\u0012\u0005\u0012\u00030Ê\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010È\u0001R,\u0010Ô\u0001\u001a\u0005\u0018\u00010Í\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R'\u0010Ø\u0001\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÕ\u0001\u0010\u009e\u0001\u001a\u0005\bÖ\u0001\u0010S\"\u0005\b×\u0001\u0010-R/\u0010Ü\u0001\u001a\u00020\u00172\u0006\u0010M\u001a\u00020\u00178\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0006\bÙ\u0001\u0010\u009e\u0001\u001a\u0005\bÚ\u0001\u0010S\"\u0005\bÛ\u0001\u0010-R)\u0010à\u0001\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÝ\u0001\u0010\u009e\u0001\u001a\u0005\bÞ\u0001\u0010S\"\u0005\bß\u0001\u0010-R(\u0010ä\u0001\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bá\u0001\u0010\u0094\u0001\u001a\u0005\bâ\u0001\u0010:\"\u0006\bã\u0001\u0010\u0097\u0001R\u001f\u0010æ\u0001\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010È\u0001R'\u0010é\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030Á\u00010ç\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010È\u0001R \u0010ì\u0001\u001a\t\u0012\u0005\u0012\u00030ê\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010È\u0001R0\u0010ñ\u0001\u001a\u000b\u0012\u0005\u0012\u00030í\u0001\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bî\u0001\u0010Ã\u0001\u001a\u0005\bï\u0001\u0010~\"\u0005\bð\u0001\u0010[R)\u0010õ\u0001\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bò\u0001\u0010\u009e\u0001\u001a\u0005\bó\u0001\u0010S\"\u0005\bô\u0001\u0010-R\u001c\u0010ù\u0001\u001a\u0005\u0018\u00010ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R!\u0010ü\u0001\u001a\n\u0012\u0005\u0012\u00030ú\u00010³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0001\u0010µ\u0001R \u0010\u0081\u0002\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bý\u0001\u0010þ\u0001\u001a\u0006\bÿ\u0001\u0010\u0080\u0002R\u001f\u0010\u0084\u0002\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0082\u0002\u0010þ\u0001\u001a\u0005\b\u0083\u0002\u0010:R(\u0010\u0089\u0002\u001a\u00020H8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0085\u0002\u0010\u0086\u0002\u001a\u0006\b\u0087\u0002\u0010\u0080\u0002\"\u0005\b\u0088\u0002\u0010KR(\u0010\u008d\u0002\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008a\u0002\u0010\u0094\u0001\u001a\u0005\b\u008b\u0002\u0010:\"\u0006\b\u008c\u0002\u0010\u0097\u0001R0\u0010\u0095\u0002\u001a\t\u0012\u0004\u0012\u00020?0\u008e\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008f\u0002\u0010\u0090\u0002\u001a\u0006\b\u0091\u0002\u0010\u0092\u0002\"\u0006\b\u0093\u0002\u0010\u0094\u0002R0\u0010\u0099\u0002\u001a\t\u0012\u0004\u0012\u00020A0\u008e\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0002\u0010\u0090\u0002\u001a\u0006\b\u0097\u0002\u0010\u0092\u0002\"\u0006\b\u0098\u0002\u0010\u0094\u0002R'\u0010\u009d\u0002\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u009a\u0002\u0010\u009e\u0001\u001a\u0005\b\u009b\u0002\u0010S\"\u0005\b\u009c\u0002\u0010-R&\u0010\u009f\u0002\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020A0\u008e\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0002\u0010È\u0001R&\u0010z\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b \u0002\u0010\u009e\u0001\u001a\u0005\b¡\u0002\u0010S\"\u0005\b¢\u0002\u0010-R'\u0010¤\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00170l8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0002\u0010©\u0001R*\u0010§\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00170_8\u0006¢\u0006\u0010\n\u0006\b¥\u0002\u0010©\u0001\u001a\u0006\b¦\u0002\u0010«\u0001R\u001d\u0010\u00ad\u0002\u001a\u00030¨\u00028\u0006¢\u0006\u0010\n\u0006\b©\u0002\u0010ª\u0002\u001a\u0006\b«\u0002\u0010¬\u0002R\u001d\u0010±\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010'0®\u00028F¢\u0006\b\u001a\u0006\b¯\u0002\u0010°\u0002R\u001c\u0010³\u0002\u001a\n\u0012\u0005\u0012\u00030Ê\u00010®\u00028F¢\u0006\b\u001a\u0006\b²\u0002\u0010°\u0002R\u001b\u0010µ\u0002\u001a\t\u0012\u0004\u0012\u00020\"0®\u00028F¢\u0006\b\u001a\u0006\b´\u0002\u0010°\u0002R\u001c\u0010·\u0002\u001a\n\u0012\u0005\u0012\u00030ê\u00010®\u00028F¢\u0006\b\u001a\u0006\b¶\u0002\u0010°\u0002R\u001c\u0010¹\u0002\u001a\n\u0012\u0005\u0012\u00030ú\u00010·\u00018F¢\u0006\b\u001a\u0006\b¸\u0002\u0010»\u0001R\"\u0010»\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020A0\u008e\u00020®\u00028F¢\u0006\b\u001a\u0006\bº\u0002\u0010°\u0002¨\u0006¼\u0002"}, d2 = {"Lnet/one97/paytm/passbook/search/viewmodel/SearchTransactionHistoryViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lnet/one97/paytm/passbook/uthlisting/data/repo/MY3jR;", "repository", "Lnet/one97/paytm/passbook/uthlisting/domain/usercase/JQAVH;", "fetchUTHMetadataUseCase", "Lnet/one97/paytm/passbook/v2/home/domain/usecase/JQAVH;", "passbookAccountUseCase", "Lnet/one97/paytm/passbook/v2/util/RFQ3AA8;", "contextUseCase", "Lnet/one97/paytm/passbook/uthlisting/domain/usercase/Lx1jI;", "paymentHistoryUseCaseCollection", "Lnet/one97/paytm/passbook/v2/home/domain/usecase/RFQ3AA8;", "audioDownloadUseCase", "Lkotlinx/coroutines/UjGBKKw;", "dispatcherIo", "dispatcherMain", "dispatcherDefault", "Landroid/app/Application;", "application", "<init>", "(Lnet/one97/paytm/passbook/uthlisting/data/repo/MY3jR;Lnet/one97/paytm/passbook/uthlisting/domain/usercase/JQAVH;Lnet/one97/paytm/passbook/v2/home/domain/usecase/JQAVH;Lnet/one97/paytm/passbook/v2/util/RFQ3AA8;Lnet/one97/paytm/passbook/uthlisting/domain/usercase/Lx1jI;Lnet/one97/paytm/passbook/v2/home/domain/usecase/RFQ3AA8;Lkotlinx/coroutines/UjGBKKw;Lkotlinx/coroutines/UjGBKKw;Lkotlinx/coroutines/UjGBKKw;Landroid/app/Application;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "finalParam", SDKConstants.KEY_SSO_TOKEN, "customerID", "", "isSeeMoreClick", "", "hOufK", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Z)V", "Landroidx/lifecycle/AfGFIA;", "LGh/RFQ3AA8;", "mutableLiveData", "state", "mam7B", "(Landroidx/lifecycle/AfGFIA;LGh/RFQ3AA8;)V", "LJg/Bv3FS;", "data", "xtQACAHT", "(LJg/Bv3FS;)LJg/Bv3FS;", "key", "smw6jwGK", "(Ljava/lang/String;)V", "Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;", "uthFilter", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "filterValueMap", "lRish", "(Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;Ljava/util/HashMap;)V", "", "Lnet/one97/paytm/passbook/caching/db/uthListing/ROakya;", "rJf1uA1G", "(Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m9CVKvQy", "()Z", "hasNetworkConnection", "isFromFilter", "rGuJugJ", "(ZLjava/util/HashMap;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LMg/GU39Hcg;", TooltipItemAddressModel.TYPE_ITEM, "LMg/U080F;", "uthBaseModel", "Lkotlin/Function0;", "dragToHide", "closeBttmSheet", "uahdTd", "(LMg/GU39Hcg;LMg/U080F;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "index", "b1ka9", "(I)V", "Landroidx/compose/ui/text/input/CWlPQz9u;", "value", "vX83xAS8", "(Landroidx/compose/ui/text/input/CWlPQz9u;)V", "vtWRdB6", "()V", "lfkSI", "()Ljava/lang/String;", "cSLNcU", "autoSuggestShowFlag", "onSeeMoreClicked", "aaT6EaG", "(Ljava/util/HashMap;ZLjava/lang/String;Ljava/lang/String;ZZ)V", "txns", "gSaZIdj", "(Ljava/util/List;)V", "sjlceay", "filterApplied", "passbookFilter", "", "mpAwBV", "(ZZ)Ljava/util/Map;", "isSearch", "isFilter", "isFilterDeeplinkTriggered", "o8XBpFs", "(ZZZ)V", "it", "l7N8t", "(LJg/Bv3FS;)V", "pOWyalWZ", "metaData", "", "mVdmkF", "(Ljava/util/HashMap;LJg/Bv3FS;)Ljava/util/Map;", "dQccS3", "(ZLjava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCleared", "m8rcW6", "(ZLjava/util/HashMap;ZZ)V", "mHsPVeZ1", "(LMg/U080F;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "sourceTxnID", "hideTxn", "iu8f9oI", "(Ljava/lang/String;Z)V", "screenName", "aJzbOa5L", "Lvi/RFQ3AA8;", "eGN7m5", "()Ljava/util/List;", "url", "appendFileFinderString", "rOicYIrx", "(Ljava/lang/String;Ljava/lang/String;)V", "njNibPNp", "Lnet/one97/paytm/passbook/uthlisting/data/repo/MY3jR;", "vo5p9AUA", "Lnet/one97/paytm/passbook/uthlisting/domain/usercase/JQAVH;", "gmzPK", "Lnet/one97/paytm/passbook/v2/home/domain/usecase/JQAVH;", "zYD7SXW6", "Lnet/one97/paytm/passbook/v2/util/RFQ3AA8;", "xINpNt2d", "Lnet/one97/paytm/passbook/uthlisting/domain/usercase/Lx1jI;", "fdmP9GD", "Lnet/one97/paytm/passbook/v2/home/domain/usecase/RFQ3AA8;", "vskcqLTQ", "Lkotlinx/coroutines/UjGBKKw;", "pz7TsV", "dNE3s", "i2VlO", "Z", "hLnhOuCL", "mVyDwN", "(Z)V", "isFetchNetworkTransaction", "zigsCJW", "kD6QDVn", "sisiEl", "isShowMoreVisible", "ca3iT", "Ljava/lang/String;", "jG8vLKI", "ziEMq", "Lnet/one97/paytm/passbook/caching/db/uthListing/AAnYcst;", "bBHqyf", "Lnet/one97/paytm/passbook/caching/db/uthListing/AAnYcst;", "uthCacheRules", "xnFvJEz", "nTsRtF9", "sgsBv", "cOkM2", "Ljava/util/Map;", "gUh8W", "()Ljava/util/Map;", "p9kPGd", "(Ljava/util/Map;)V", "deeplinkQueryParams", "sRtu3PUY", "rJZoEBN", "setDeeplinkFilterMap", "deeplinkFilterMap", "Lkotlinx/coroutines/flow/ItX6BnZf;", "ytgMq", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_searchTextState", "Lkotlinx/coroutines/flow/CWlPQz9u;", "lw3QOa", "Lkotlinx/coroutines/flow/CWlPQz9u;", "nuVNgEgU", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "searchTextState", "qLTwSRg", "xh7Miikf", "ahGz5t", "searchedTag", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "kEFka3", "Ljava/util/List;", "lJEvO", "setContacts", "contacts", "nhkrxQ", "Landroidx/lifecycle/AfGFIA;", "_uthSearchFilterMetaDataResponse", "Lvi/LNd998w;", "gzG2nSGx", "_passbookAccountErrorResponse", "LMj/AXWzg4r;", "aunfN", "LMj/AXWzg4r;", "kwniG", "()LMj/AXWzg4r;", "qIyFhFZs", "(LMj/AXWzg4r;)V", "mBankAccountDetails", "lxTJQA", "j7Fl83", "setPulseCategory", "pulseCategory", "c7YX1WU9", "uGNMI", "vvJ24K", "mSourceScreen", "unpHX", "ygu2r", "setPassbookOpenSource", "passbookOpenSource", "jac3rpKK", "eeGvX4e", "bxY7oY", "mIsUpiCCPassbook", "egwiL", "_responseLiveDataSearch", "", "hPPIn", "_responseContactDataSearchAutoComplete", "LGh/AAnYcst;", "tEbMphw", "_responseLiveDataHideUnHide", "Lvi/MY3jR;", "vzUOf", "getCategoriesResponse", "ewis9", "categoriesResponse", "tsE7SX", "yFlnvGrD", "vOPeUOp", "tagSearchQuery", "Lkotlinx/coroutines/IDClkQ0;", "rNBr2J6", "Lkotlinx/coroutines/IDClkQ0;", "job", "Lvi/AAnYcst;", "gWHlGdCk", "_downloadComplete", "mmRtg", "Lkotlin/Lazy;", "mnnFu", "()I", "pageSizeCache", "iAc5tE", "nMgzJAb", "transformUpiIdsEnabled", "jjhZYMmG", "I", "ahxwvx7", "eeLOeo0r", "offset", "xDFeab8G", "ytuWpJ", "cC1u7", "paymentHistorySearchTriggered", "Ljava/util/concurrent/CopyOnWriteArrayList;", "kTQyJgB", "Ljava/util/concurrent/CopyOnWriteArrayList;", "mtvoSHYx", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "setPaymentHistoryTransactionItems", "(Ljava/util/concurrent/CopyOnWriteArrayList;)V", "paymentHistoryTransactionItems", "qfNLGfG", "e6rmnLZn", "setTempUthList", "tempUthList", "iKLSkMU1", "getTransactionHeaderDate", "jHZuq", "transactionHeaderDate", "pl7gz", "_uthList", "dUMDR3", "getScreenName", "mK94T", "utI2b6", "_tagToTxdIDMap", "qIFPdAS", "roOlr", "tagToTxdIDMap", "Llb/MY3jR;", "rIHX3", "Llb/MY3jR;", "jcL6PiUV", "()Llb/MY3jR;", "mutex", "Landroidx/lifecycle/ZKBAd;", "rjEcYLh", "()Landroidx/lifecycle/ZKBAd;", "uthSearchFilterMetaDataResponse", "mbqfW", "passbookAccountErrorResponse", "rFPiQv6", "responseLiveDataSearch", "ywA25jds", "responseLiveDataHideUnHide", "kYt7w", "downloadComplete", "wbdsoq", "uthList", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchTransactionHistoryViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public UpiSinglePspBankAccount mBankAccountDetails;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public net.one97.paytm.passbook.caching.db.uthListing.AAnYcst uthCacheRules;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public String mSourceScreen;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public Map deeplinkQueryParams;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String ssoToken;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final UjGBKKw dispatcherDefault;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public String screenName;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public AfGFIA _responseLiveDataSearch;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.v2.home.domain.usecase.RFQ3AA8 audioDownloadUseCase;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public ItX6BnZf _downloadComplete;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.v2.home.domain.usecase.JQAVH passbookAccountUseCase;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public AfGFIA _passbookAccountErrorResponse;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public AfGFIA _responseContactDataSearchAutoComplete;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public volatile boolean isFetchNetworkTransaction;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public final Lazy transformUpiIdsEnabled;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public String transactionHeaderDate;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public boolean mIsUpiCCPassbook;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public volatile int offset;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public List contacts;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public CopyOnWriteArrayList paymentHistoryTransactionItems;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final CWlPQz9u searchTextState;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public String pulseCategory;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public final Lazy pageSizeCache;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public AfGFIA _uthSearchFilterMetaDataResponse;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.uthlisting.data.repo.MY3jR repository;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public AfGFIA _uthList;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final UjGBKKw dispatcherMain;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public final Map tagToTxdIDMap;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public String searchedTag;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public CopyOnWriteArrayList tempUthList;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public final p349lb.MY3jR mutex;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public IDClkQ0 job;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public Map deeplinkFilterMap;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public AfGFIA _responseLiveDataHideUnHide;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public String tagSearchQuery;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public String passbookOpenSource;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public Map _tagToTxdIDMap;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.uthlisting.domain.usercase.JQAVH fetchUTHMetadataUseCase;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final UjGBKKw dispatcherIo;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public List categoriesResponse;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public volatile boolean paymentHistorySearchTriggered;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.uthlisting.domain.usercase.Lx1jI paymentHistoryUseCaseCollection;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String customerID;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final ItX6BnZf _searchTextState;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.v2.util.RFQ3AA8 contextUseCase;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public volatile boolean isShowMoreVisible;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SearchTransactionHistoryViewModel.this.dQccS3(false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $closeBttmSheet;
        final /* synthetic */ Function0<Unit> $dragToHide;
        final /* synthetic */ PaymentHistoryTransactionItems $item;
        final /* synthetic */ U080F $uthBaseModel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SearchTransactionHistoryViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(PaymentHistoryTransactionItems paymentHistoryTransactionItems, SearchTransactionHistoryViewModel searchTransactionHistoryViewModel, Function0<Unit> function0, Function0<Unit> function1, U080F u080f, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$item = paymentHistoryTransactionItems;
            this.this$0 = searchTransactionHistoryViewModel;
            this.$closeBttmSheet = function0;
            this.$dragToHide = function1;
            this.$uthBaseModel = u080f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$2$lambda$1(PaymentHistoryTransactionItems paymentHistoryTransactionItems, PaymentHistoryTransactionItems paymentHistoryTransactionItems2) {
            return Intrinsics.areEqual(paymentHistoryTransactionItems2, paymentHistoryTransactionItems);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Bv3FS bv3FS = new Bv3FS(this.$item, this.this$0, this.$closeBttmSheet, this.$dragToHide, this.$uthBaseModel, continuation);
            bv3FS.L$0 = obj;
            return bv3FS;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String status;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                    Long txnDate = this.$item.getTxnDate();
                    String txnId = this.$item.getTxnId();
                    String streamSource = this.$item.getStreamSource();
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("txnId", txnId);
                    jsonObject.addProperty("txnDate", txnDate);
                    jsonObject.addProperty(TxnTagBottomSheetV3.STREAM_SOURCE, streamSource);
                    jsonObject.addProperty("action", "UNHIDE");
                    net.one97.paytm.passbook.hideunhidetxn.domain.usecase.MY3jR mY3jRZPJpxWz = this.this$0.paymentHistoryUseCaseCollection.zPJpxWz();
                    String strUTIfLNK0 = NUIvmoc.uTIfLNK0(this.this$0.getApplication());
                    String str = "";
                    if (strUTIfLNK0 == null) {
                        strUTIfLNK0 = "";
                    }
                    String strQ1ORKN = NUIvmoc.q1ORKN(this.this$0.getApplication());
                    if (strQ1ORKN != null) {
                        str = strQ1ORKN;
                    }
                    this.L$0 = qLaNltKD;
                    this.label = 1;
                    obj = mY3jRZPJpxWz.eszJ2B0a(jsonObject, str, strUTIfLNK0, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                p597th.AAnYcst aAnYcst = (p597th.AAnYcst) obj;
                if (aAnYcst.eLbhX59K() == p597th.XbU7b.SUCCESS) {
                    HideUnHideResponse hideUnHideResponse = (HideUnHideResponse) aAnYcst.eszJ2B0a();
                    if (hideUnHideResponse != null && (status = hideUnHideResponse.getStatus()) != null) {
                        SearchTransactionHistoryViewModel searchTransactionHistoryViewModel = this.this$0;
                        U080F u080f = this.$uthBaseModel;
                        final PaymentHistoryTransactionItems paymentHistoryTransactionItems = this.$item;
                        Function0<Unit> function0 = this.$closeBttmSheet;
                        Function0<Unit> function1 = this.$dragToHide;
                        if (StringsKt.equals(status, "success", true)) {
                            int iIndexOf = searchTransactionHistoryViewModel.getTempUthList().indexOf(u080f);
                            searchTransactionHistoryViewModel.getTempUthList().remove(u080f);
                            CollectionsKt.removeAll((List) searchTransactionHistoryViewModel.getPaymentHistoryTransactionItems(), new Function1() { // from class: net.one97.paytm.passbook.search.viewmodel.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Boolean.valueOf(SearchTransactionHistoryViewModel.Bv3FS.invokeSuspend$lambda$2$lambda$1(paymentHistoryTransactionItems, (PaymentHistoryTransactionItems) obj2));
                                }
                            });
                            searchTransactionHistoryViewModel.b1ka9(iIndexOf);
                            searchTransactionHistoryViewModel.iu8f9oI(paymentHistoryTransactionItems.getSourceTxnId(), false);
                            searchTransactionHistoryViewModel._responseLiveDataHideUnHide.postValue(new Gh.AAnYcst.C0061AAnYcst(hideUnHideResponse, function0, function1));
                        } else {
                            searchTransactionHistoryViewModel._responseLiveDataHideUnHide.postValue(new Gh.AAnYcst.MY3jR(Gh.MY3jR.AAnYcst.eszJ2B0a, hideUnHideResponse, function0, function1));
                        }
                    }
                } else if (aAnYcst.eLbhX59K() == p597th.XbU7b.ERROR) {
                    p597th.MY3jR mY3jRAXYSYCVY = aAnYcst.aXYSYCVY();
                    if (mY3jRAXYSYCVY == null || mY3jRAXYSYCVY.aXYSYCVY() == null) {
                        this.this$0._responseLiveDataHideUnHide.postValue(new Gh.AAnYcst.MY3jR(Gh.MY3jR.C0062MY3jR.eszJ2B0a, null, this.$closeBttmSheet, this.$dragToHide));
                    } else {
                        this.this$0._responseLiveDataHideUnHide.postValue(new Gh.AAnYcst.MY3jR(Gh.MY3jR.C0062MY3jR.eszJ2B0a, aAnYcst, this.$closeBttmSheet, this.$dragToHide));
                    }
                } else {
                    this.this$0._responseLiveDataHideUnHide.postValue(new Gh.AAnYcst.MY3jR(Gh.MY3jR.C0062MY3jR.eszJ2B0a, aAnYcst, this.$closeBttmSheet, this.$dragToHide));
                }
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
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
        public static final Unit invokeSuspend$lambda$0(boolean z10, SearchTransactionHistoryViewModel searchTransactionHistoryViewModel, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel) {
            if (z10 || net.one97.paytm.passbook.metadata.RFQ3AA8.eszJ2B0a.rtsRj()) {
                searchTransactionHistoryViewModel._uthSearchFilterMetaDataResponse.postValue(uthSearchFilterMetaDataModel);
            } else {
                searchTransactionHistoryViewModel._uthSearchFilterMetaDataResponse.postValue(searchTransactionHistoryViewModel.xtQACAHT(uthSearchFilterMetaDataModel));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchTransactionHistoryViewModel.this.new GU39Hcg(this.$isSearch, this.$isFilter, this.$isFilterDeeplinkTriggered, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.metadata.RFQ3AA8 rfq3aa8 = net.one97.paytm.passbook.metadata.RFQ3AA8.eszJ2B0a;
                final boolean z10 = this.$isFilterDeeplinkTriggered;
                final SearchTransactionHistoryViewModel searchTransactionHistoryViewModel = SearchTransactionHistoryViewModel.this;
                Function1 function1 = new Function1() { // from class: net.one97.paytm.passbook.search.viewmodel.XbU7b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SearchTransactionHistoryViewModel.GU39Hcg.invokeSuspend$lambda$0(z10, searchTransactionHistoryViewModel, (UthSearchFilterMetaDataModel) obj2);
                    }
                };
                Function0 function0 = new Function0() { // from class: net.one97.paytm.passbook.search.viewmodel.W7Cnq5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
                net.one97.paytm.passbook.uthlisting.domain.usercase.JQAVH jqavh = SearchTransactionHistoryViewModel.this.fetchUTHMetadataUseCase;
                boolean z11 = this.$isSearch;
                boolean z12 = this.$isFilter;
                String ssoToken = SearchTransactionHistoryViewModel.this.getSsoToken();
                String customerID = SearchTransactionHistoryViewModel.this.getCustomerID();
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
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ String $screenName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(String str, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$screenName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchTransactionHistoryViewModel.this.new HicDZW(this.$screenName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.v2.home.domain.usecase.JQAVH jqavh = SearchTransactionHistoryViewModel.this.passbookAccountUseCase;
                String str = this.$screenName;
                this.label = 1;
                obj = jqavh.eszJ2B0a(str, "", this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            p658vi.N1vNRFSd n1vNRFSd = (p658vi.N1vNRFSd) obj;
            if (n1vNRFSd instanceof vi.N1vNRFSd.AAnYcst) {
                SearchTransactionHistoryViewModel.this.ewis9(((vi.N1vNRFSd.AAnYcst) n1vNRFSd).aXYSYCVY());
                SearchTransactionHistoryViewModel.zqwV0(SearchTransactionHistoryViewModel.this, false, false, true, 3, null);
            } else {
                if (!(n1vNRFSd instanceof vi.N1vNRFSd.MY3jR)) {
                    throw new NoWhenBranchMatchedException();
                }
                SearchTransactionHistoryViewModel.this._passbookAccountErrorResponse.setValue(((vi.N1vNRFSd.MY3jR) n1vNRFSd).eszJ2B0a());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((UthFilter) obj).getDisplayOrder(), ((UthFilter) obj2).getDisplayOrder());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SearchTransactionHistoryViewModel.this.rGuJugJ(false, null, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        int label;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchTransactionHistoryViewModel.this.new Lx1jI(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SearchTransactionHistoryViewModel searchTransactionHistoryViewModel = SearchTransactionHistoryViewModel.this;
            searchTransactionHistoryViewModel.uthCacheRules = net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.aXYSYCVY.eszJ2B0a(PassbookCacheDB.INSTANCE.eLbhX59K(searchTransactionHistoryViewModel.getApplication()));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $appendFileFinderString;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, String str2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$appendFileFinderString = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchTransactionHistoryViewModel.this.new MY3jR(this.$url, this.$appendFileFinderString, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p597th.MY3jR mY3jRAXYSYCVY;
            NetworkCustomError networkCustomErrorAXYSYCVY;
            p597th.MY3jR mY3jRAXYSYCVY2;
            String filePath;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.v2.home.domain.usecase.RFQ3AA8 rfq3aa8 = SearchTransactionHistoryViewModel.this.audioDownloadUseCase;
                String str = this.$url;
                String str2 = this.$appendFileFinderString;
                this.label = 1;
                obj = rfq3aa8.eszJ2B0a(str, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            p597th.AAnYcst aAnYcst = (p597th.AAnYcst) obj;
            String message = null;
            if (aAnYcst == null || aAnYcst.eLbhX59K() != p597th.XbU7b.SUCCESS) {
                Integer numBoxInt = (aAnYcst == null || (mY3jRAXYSYCVY2 = aAnYcst.aXYSYCVY()) == null) ? null : Boxing.boxInt(mY3jRAXYSYCVY2.eLbhX59K());
                if (aAnYcst != null && (mY3jRAXYSYCVY = aAnYcst.aXYSYCVY()) != null && (networkCustomErrorAXYSYCVY = mY3jRAXYSYCVY.aXYSYCVY()) != null) {
                    message = networkCustomErrorAXYSYCVY.getMessage();
                }
                Ac.HicDZW.aXYSYCVY(6, "Audio File fail", numBoxInt + "---" + message);
            } else {
                p537ri.MY3jR mY3jR = (p537ri.MY3jR) aAnYcst.eszJ2B0a();
                if (mY3jR == null || (filePath = mY3jR.getFilePath()) == null) {
                    p537ri.MY3jR mY3jR2 = (p537ri.MY3jR) aAnYcst.eszJ2B0a();
                    Ac.HicDZW.aXYSYCVY(6, "Audio File fail", mY3jR2 != null ? mY3jR2.getError() : null);
                } else {
                    SearchTransactionHistoryViewModel.this._downloadComplete.setValue(new p658vi.AAnYcst.C2298AAnYcst(filePath));
                }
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
        final /* synthetic */ HashMap<String, String> $finalParam;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(HashMap<String, String> map, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$finalParam = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchTransactionHistoryViewModel.this.new N1vNRFSd(this.$finalParam, continuation);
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
            SearchTransactionHistoryViewModel searchTransactionHistoryViewModel = SearchTransactionHistoryViewModel.this;
            HashMap<String, String> map = this.$finalParam;
            this.label = 1;
            Object objRJf1uA1G = searchTransactionHistoryViewModel.rJf1uA1G(map, this);
            return objRJf1uA1G == coroutine_suspended ? coroutine_suspended : objRJf1uA1G;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<ROakya>> continuation) {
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
            return SearchTransactionHistoryViewModel.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = SearchTransactionHistoryViewModel.this.uthCacheRules;
                if (aAnYcst == null) {
                    return null;
                }
                int iMnnFu = SearchTransactionHistoryViewModel.this.mnnFu();
                int iMnnFu2 = SearchTransactionHistoryViewModel.this.mnnFu() * SearchTransactionHistoryViewModel.this.getOffset();
                this.label = 1;
                obj = aAnYcst.oZ7qYn(iMnnFu, iMnnFu2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (List) obj;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<ROakya>> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((PaymentHistoryTransactionItems) obj2).getTxnDate(), ((PaymentHistoryTransactionItems) obj).getTxnDate());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $hideTxn;
        final /* synthetic */ String $sourceTxnID;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(String str, boolean z10, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$sourceTxnID = str;
            this.$hideTxn = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchTransactionHistoryViewModel.this.new VVpVRy(this.$sourceTxnID, this.$hideTxn, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = SearchTransactionHistoryViewModel.this.uthCacheRules;
                if (aAnYcst != null) {
                    String str = this.$sourceTxnID;
                    boolean z10 = this.$hideTxn;
                    this.label = 1;
                    if (aAnYcst.rrOpSI(str, z10, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ HashMap<String, String> $finalParam;
        final /* synthetic */ boolean $hasNetworkConnection;
        final /* synthetic */ boolean $isFromFilter;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        boolean Z$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(boolean z10, HashMap<String, String> map, boolean z11, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$hasNetworkConnection = z10;
            this.$finalParam = map;
            this.$isFromFilter = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchTransactionHistoryViewModel.this.new W7Cnq5(this.$hasNetworkConnection, this.$finalParam, this.$isFromFilter, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            p349lb.MY3jR mutex;
            SearchTransactionHistoryViewModel searchTransactionHistoryViewModel;
            HashMap<String, String> map;
            boolean z10;
            boolean z11;
            p349lb.MY3jR mY3jR;
            Throwable th2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    mutex = SearchTransactionHistoryViewModel.this.getMutex();
                    searchTransactionHistoryViewModel = SearchTransactionHistoryViewModel.this;
                    boolean z12 = this.$hasNetworkConnection;
                    map = this.$finalParam;
                    boolean z13 = this.$isFromFilter;
                    this.L$0 = mutex;
                    this.L$1 = searchTransactionHistoryViewModel;
                    this.L$2 = map;
                    this.Z$0 = z12;
                    this.Z$1 = z13;
                    this.label = 1;
                    if (mutex.osx7Pl0E(null, this) != coroutine_suspended) {
                        z10 = z12;
                        z11 = z13;
                    }
                    return coroutine_suspended;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mY3jR = (p349lb.MY3jR) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Unit unit = Unit.INSTANCE;
                        mY3jR.dUI84(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th2 = th3;
                        mY3jR.dUI84(null);
                        throw th2;
                    }
                }
                z11 = this.Z$1;
                z10 = this.Z$0;
                map = (HashMap) this.L$2;
                searchTransactionHistoryViewModel = (SearchTransactionHistoryViewModel) this.L$1;
                p349lb.MY3jR mY3jR2 = (p349lb.MY3jR) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mY3jR2;
                this.L$0 = mutex;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                if (searchTransactionHistoryViewModel.rGuJugJ(z10, map, z11, this) != coroutine_suspended) {
                    mY3jR = mutex;
                    Unit unit2 = Unit.INSTANCE;
                    mY3jR.dUI84(null);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Throwable th4) {
                mY3jR = mutex;
                th2 = th4;
                mY3jR.dUI84(null);
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ String $customerID;
        final /* synthetic */ HashMap<String, String> $finalParam;
        final /* synthetic */ String $ssoToken;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(String str, HashMap<String, String> map, String str2, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$ssoToken = str;
            this.$finalParam = map;
            this.$customerID = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = SearchTransactionHistoryViewModel.this.new XbU7b(this.$ssoToken, this.$finalParam, this.$customerID, continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            QLaNltKD qLaNltKD;
            SearchTransactionHistoryViewModel searchTransactionHistoryViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                qLaNltKD = (QLaNltKD) this.L$0;
                JsonObject jsonObjectC1pvtY = p477pi.HicDZW.eszJ2B0a.c1pvtY();
                if (SearchTransactionHistoryViewModel.this.getPaymentHistoryTransactionItems().isEmpty() || jsonObjectC1pvtY != null) {
                    String str = this.$ssoToken;
                    if (str != null) {
                        SearchTransactionHistoryViewModel searchTransactionHistoryViewModel2 = SearchTransactionHistoryViewModel.this;
                        HashMap<String, String> map = this.$finalParam;
                        String str2 = this.$customerID;
                        p477pi.XbU7b xbU7b = p477pi.XbU7b.eszJ2B0a;
                        UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) searchTransactionHistoryViewModel2.rjEcYLh().getValue();
                        String strIvfTYNl = xbU7b.ivfTYNl(uthSearchFilterMetaDataModel != null ? uthSearchFilterMetaDataModel.getRoutingInfo() : null, searchTransactionHistoryViewModel2.getMSourceScreen(), searchTransactionHistoryViewModel2.getMIsUpiCCPassbook());
                        net.one97.paytm.passbook.uthlisting.data.repo.MY3jR mY3jR = searchTransactionHistoryViewModel2.repository;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String passbookOpenSource = searchTransactionHistoryViewModel2.getPassbookOpenSource();
                        this.L$0 = qLaNltKD;
                        this.L$1 = searchTransactionHistoryViewModel2;
                        this.label = 1;
                        Object objEszJ2B0a = p325ki.MY3jR.C1496MY3jR.eszJ2B0a(mY3jR, jsonObjectC1pvtY, null, map, str, str2, strIvfTYNl, passbookOpenSource, this, 2, null);
                        if (objEszJ2B0a == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        searchTransactionHistoryViewModel = searchTransactionHistoryViewModel2;
                        obj = objEszJ2B0a;
                    } else {
                        SearchTransactionHistoryViewModel searchTransactionHistoryViewModel3 = SearchTransactionHistoryViewModel.this;
                        searchTransactionHistoryViewModel3.mam7B(searchTransactionHistoryViewModel3._responseLiveDataSearch, new Gh.RFQ3AA8.MY3jR(Gh.MY3jR.N1vNRFSd.eszJ2B0a));
                    }
                } else if (YcaGN.rjljd6i(qLaNltKD)) {
                    SearchTransactionHistoryViewModel searchTransactionHistoryViewModel4 = SearchTransactionHistoryViewModel.this;
                    searchTransactionHistoryViewModel4.mam7B(searchTransactionHistoryViewModel4._responseLiveDataSearch, new Gh.RFQ3AA8.LNd998w(null));
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            searchTransactionHistoryViewModel = (SearchTransactionHistoryViewModel) this.L$1;
            qLaNltKD = (QLaNltKD) this.L$0;
            ResultKt.throwOnFailure(obj);
            p597th.AAnYcst aAnYcst = (p597th.AAnYcst) obj;
            if (YcaGN.rjljd6i(qLaNltKD)) {
                searchTransactionHistoryViewModel.mam7B(searchTransactionHistoryViewModel._responseLiveDataSearch, new Gh.RFQ3AA8.LNd998w(aAnYcst));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchTransactionHistoryViewModel(net.one97.paytm.passbook.uthlisting.data.repo.MY3jR repository, net.one97.paytm.passbook.uthlisting.domain.usercase.JQAVH fetchUTHMetadataUseCase, net.one97.paytm.passbook.v2.home.domain.usecase.JQAVH passbookAccountUseCase, net.one97.paytm.passbook.v2.util.RFQ3AA8 contextUseCase, net.one97.paytm.passbook.uthlisting.domain.usercase.Lx1jI paymentHistoryUseCaseCollection, net.one97.paytm.passbook.v2.home.domain.usecase.RFQ3AA8 audioDownloadUseCase, UjGBKKw dispatcherIo, UjGBKKw dispatcherMain, UjGBKKw dispatcherDefault, Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(fetchUTHMetadataUseCase, "fetchUTHMetadataUseCase");
        Intrinsics.checkNotNullParameter(passbookAccountUseCase, "passbookAccountUseCase");
        Intrinsics.checkNotNullParameter(contextUseCase, "contextUseCase");
        Intrinsics.checkNotNullParameter(paymentHistoryUseCaseCollection, "paymentHistoryUseCaseCollection");
        Intrinsics.checkNotNullParameter(audioDownloadUseCase, "audioDownloadUseCase");
        Intrinsics.checkNotNullParameter(dispatcherIo, "dispatcherIo");
        Intrinsics.checkNotNullParameter(dispatcherMain, "dispatcherMain");
        Intrinsics.checkNotNullParameter(dispatcherDefault, "dispatcherDefault");
        Intrinsics.checkNotNullParameter(application, "application");
        this.repository = repository;
        this.fetchUTHMetadataUseCase = fetchUTHMetadataUseCase;
        this.passbookAccountUseCase = passbookAccountUseCase;
        this.contextUseCase = contextUseCase;
        this.paymentHistoryUseCaseCollection = paymentHistoryUseCaseCollection;
        this.audioDownloadUseCase = audioDownloadUseCase;
        this.dispatcherIo = dispatcherIo;
        this.dispatcherMain = dispatcherMain;
        this.dispatcherDefault = dispatcherDefault;
        this.ssoToken = "";
        this.customerID = "";
        this.deeplinkQueryParams = new LinkedHashMap();
        this.deeplinkFilterMap = new LinkedHashMap();
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(new androidx.compose.ui.text.input.CWlPQz9u("", 0L, (Kuh1mAB7) null, 6, (DefaultConstructorMarker) null));
        this._searchTextState = itX6BnZfEszJ2B0a;
        this.searchTextState = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        this.contacts = CollectionsKt.emptyList();
        this._uthSearchFilterMetaDataResponse = new AfGFIA();
        this._passbookAccountErrorResponse = new AfGFIA();
        this.pulseCategory = "uth_passbook";
        this.mSourceScreen = CJRConstants.PASS_UTH_SOURCE_SCREEN_PASSBOOK_LANDING;
        this._responseLiveDataSearch = new AfGFIA();
        this._responseContactDataSearchAutoComplete = new AfGFIA();
        this._responseLiveDataHideUnHide = new AfGFIA();
        this._downloadComplete = FsJiNjAN.eszJ2B0a(vi.AAnYcst.MY3jR.eszJ2B0a);
        this.pageSizeCache = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.search.viewmodel.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(SearchTransactionHistoryViewModel.c8t6q());
            }
        });
        this.transformUpiIdsEnabled = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.search.viewmodel.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(SearchTransactionHistoryViewModel.aVvcBYIN());
            }
        });
        this.paymentHistoryTransactionItems = new CopyOnWriteArrayList();
        this.tempUthList = new CopyOnWriteArrayList();
        this.transactionHeaderDate = "";
        this._uthList = new AfGFIA();
        this.screenName = "";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this._tagToTxdIDMap = linkedHashMap;
        this.tagToTxdIDMap = linkedHashMap;
        this.mutex = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    }

    public static final boolean aVvcBYIN() {
        return GTMLoader.eszJ2B0a.dSqtT();
    }

    public static final Unit bJqVw(Ref.BooleanRef booleanRef, SearchTransactionHistoryViewModel searchTransactionHistoryViewModel) {
        if (booleanRef.element) {
            searchTransactionHistoryViewModel.sjlceay();
        }
        return Unit.INSTANCE;
    }

    public static final int c8t6q() {
        return GTMLoader.eszJ2B0a.baBvqf();
    }

    public static /* synthetic */ void cS1hSU(SearchTransactionHistoryViewModel searchTransactionHistoryViewModel, HashMap map, boolean z10, String str, String str2, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 32) != 0) {
            z12 = false;
        }
        searchTransactionHistoryViewModel.aaT6EaG(map, z10, str, str2, z11, z12);
    }

    public static final Unit gQqCm(Ref.BooleanRef booleanRef, SearchTransactionHistoryViewModel searchTransactionHistoryViewModel) {
        if (booleanRef.element) {
            searchTransactionHistoryViewModel.sjlceay();
        }
        return Unit.INSTANCE;
    }

    public static final CharSequence um2Aw(UthFilterValue it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return p477pi.Lx1jI.eszJ2B0a.eszJ2B0a(it2);
    }

    public static /* synthetic */ void zqwV0(SearchTransactionHistoryViewModel searchTransactionHistoryViewModel, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        searchTransactionHistoryViewModel.o8XBpFs(z10, z11, z12);
    }

    public final void aJzbOa5L(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.categoriesResponse = null;
        if (this.contextUseCase.isNetworkAvailable()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new HicDZW(screenName, null), 3, null);
        }
    }

    public final void aaT6EaG(HashMap finalParam, boolean autoSuggestShowFlag, String ssoToken, String customerID, boolean hasNetworkConnection, boolean onSeeMoreClicked) {
        Intrinsics.checkNotNullParameter(finalParam, "finalParam");
        this.paymentHistorySearchTriggered = true;
        if (!hasNetworkConnection) {
            mam7B(this._responseLiveDataSearch, new Gh.RFQ3AA8.MY3jR(Gh.MY3jR.RFQ3AA8.eszJ2B0a));
        } else {
            this.isFetchNetworkTransaction = true;
            hOufK(finalParam, ssoToken, customerID, onSeeMoreClicked);
        }
    }

    public final void ahGz5t(String str) {
        this.searchedTag = str;
    }

    /* JADX INFO: renamed from: ahxwvx7, reason: from getter */
    public final int getOffset() {
        return this.offset;
    }

    public final void b1ka9(int index) {
        int size = this.tempUthList.size();
        int i10 = index - 1;
        if (i10 < 0 || i10 >= size || ((U080F) this.tempUthList.get(i10)).zDWsfFRp() != 0) {
            return;
        }
        U080F u080f = (U080F) this.tempUthList.get(i10);
        if (index < 0 || index >= this.tempUthList.size() || ((U080F) this.tempUthList.get(index)).zDWsfFRp() == 0 || ((U080F) this.tempUthList.get(index)).zDWsfFRp() == 21) {
            this.tempUthList.remove(u080f);
        }
    }

    public final void bxY7oY(boolean z10) {
        this.mIsUpiCCPassbook = z10;
    }

    public final void cC1u7(boolean z10) {
        this.paymentHistorySearchTriggered = z10;
    }

    public final boolean cSLNcU() {
        return p477pi.HicDZW.eszJ2B0a.eImdmIyv();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object dQccS3(boolean z10, HashMap map, Continuation continuation) {
        AAnYcst aAnYcst;
        boolean z11;
        HashMap map2;
        SearchTransactionHistoryViewModel searchTransactionHistoryViewModel;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object objDUI84 = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            if (!this.isFetchNetworkTransaction && m9CVKvQy() && GTMLoader.eszJ2B0a.xtQACAHT()) {
                UjGBKKw ujGBKKw = this.dispatcherIo;
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(null);
                aAnYcst.L$0 = this;
                aAnYcst.L$1 = map;
                aAnYcst.Z$0 = z10;
                aAnYcst.label = 1;
                objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, rfq3aa8, aAnYcst);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z11 = z10;
                map2 = map;
                searchTransactionHistoryViewModel = this;
            } else {
                cS1hSU(this, map, false, this.ssoToken, this.customerID, z10, false, 32, null);
            }
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean z12 = aAnYcst.Z$0;
        HashMap map3 = (HashMap) aAnYcst.L$1;
        SearchTransactionHistoryViewModel searchTransactionHistoryViewModel2 = (SearchTransactionHistoryViewModel) aAnYcst.L$0;
        ResultKt.throwOnFailure(objDUI84);
        searchTransactionHistoryViewModel = searchTransactionHistoryViewModel2;
        z11 = z12;
        map2 = map3;
        List list = (List) objDUI84;
        searchTransactionHistoryViewModel.paymentHistorySearchTriggered = true;
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            searchTransactionHistoryViewModel.offset++;
            List listAXYSYCVY = p507qi.MY3jR.eszJ2B0a.aXYSYCVY(list);
            Intrinsics.checkNotNull(listAXYSYCVY, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems>");
            searchTransactionHistoryViewModel._responseLiveDataSearch.setValue(new Gh.RFQ3AA8.C0063RFQ3AA8((ArrayList) listAXYSYCVY));
        } else if (!searchTransactionHistoryViewModel.paymentHistoryTransactionItems.isEmpty()) {
            PaymentHistoryTransactionItems paymentHistoryTransactionItems = (PaymentHistoryTransactionItems) CollectionsKt.lastOrNull((List) searchTransactionHistoryViewModel.paymentHistoryTransactionItems);
            if (paymentHistoryTransactionItems != null) {
                p477pi.HicDZW hicDZW = p477pi.HicDZW.eszJ2B0a;
                hicDZW.c1pvtY();
                hicDZW.sVizei(RNKsLmd.eszJ2B0a.k1RnCK1W(paymentHistoryTransactionItems), null);
                searchTransactionHistoryViewModel._responseLiveDataSearch.setValue(new Gh.RFQ3AA8.N1vNRFSd(true));
            }
        } else if (searchTransactionHistoryViewModel.cSLNcU()) {
            searchTransactionHistoryViewModel._responseLiveDataSearch.setValue(new Gh.RFQ3AA8.XbU7b(true));
        } else {
            cS1hSU(searchTransactionHistoryViewModel, map2, false, searchTransactionHistoryViewModel.ssoToken, searchTransactionHistoryViewModel.customerID, z11, false, 32, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: e6rmnLZn, reason: from getter */
    public final CopyOnWriteArrayList getTempUthList() {
        return this.tempUthList;
    }

    public final List eGN7m5() {
        p658vi.MY3jR mY3jR;
        List listELbhX59K;
        List list = this.categoriesResponse;
        if (list == null || (mY3jR = (p658vi.MY3jR) CollectionsKt.getOrNull(list, 0)) == null || (listELbhX59K = mY3jR.eLbhX59K()) == null) {
            return null;
        }
        return CollectionsKt.toList(listELbhX59K);
    }

    /* JADX INFO: renamed from: eeGvX4e, reason: from getter */
    public final boolean getMIsUpiCCPassbook() {
        return this.mIsUpiCCPassbook;
    }

    public final void eeLOeo0r(int i10) {
        this.offset = i10;
    }

    public final void ewis9(List list) {
        this.categoriesResponse = list;
    }

    public final void gSaZIdj(List txns) {
        List list = txns;
        if (list == null || list.isEmpty()) {
            if (p477pi.HicDZW.eszJ2B0a.c1pvtY() != null) {
                this.paymentHistorySearchTriggered = true;
                this._responseLiveDataSearch.postValue(Gh.RFQ3AA8.AAnYcst.eszJ2B0a);
                return;
            } else {
                if (this.tempUthList.isEmpty()) {
                    this._responseLiveDataSearch.postValue(new Gh.RFQ3AA8.MY3jR(Gh.MY3jR.LNd998w.eszJ2B0a));
                    return;
                }
                return;
            }
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        int size = this.tempUthList.size();
        if (txns != null) {
            CollectionsKt.sortedWith(txns, new SFMiYa());
        }
        if (txns != null) {
            Iterator it2 = txns.iterator();
            while (it2.hasNext()) {
                PaymentHistoryTransactionItems paymentHistoryTransactionItems = (PaymentHistoryTransactionItems) it2.next();
                if (!this.tempUthList.contains(new U080F(1, paymentHistoryTransactionItems)) && (Intrinsics.areEqual(this.screenName, "HiddenTxnHistory") || !Intrinsics.areEqual(paymentHistoryTransactionItems.isHiddenTxn(), Boolean.TRUE))) {
                    net.one97.paytm.passbook.utility.JQAVH jqavh = net.one97.paytm.passbook.utility.JQAVH.rtsRj;
                    Long txnDate = paymentHistoryTransactionItems.getTxnDate();
                    String string = StringsKt.trim((CharSequence) NUIvmoc.kOOHmYh(jqavh.cD2sVQK(txnDate != null ? txnDate.longValue() : 0L, "MMMM yyyy"))).toString();
                    if (!Intrinsics.areEqual(this.transactionHeaderDate, string)) {
                        Long txnDate2 = paymentHistoryTransactionItems.getTxnDate();
                        Mg.W7Cnq5 w7Cnq5 = new Mg.W7Cnq5(string, txnDate2 != null ? txnDate2.longValue() : 0L, null, null, 12, null);
                        if (!this.tempUthList.contains(new U080F(0, w7Cnq5))) {
                            this.tempUthList.add(new U080F(0, w7Cnq5));
                        }
                        if (string != null) {
                            this.transactionHeaderDate = string;
                        }
                    }
                    Db8eU7XV.eszJ2B0a.eszJ2B0a(paymentHistoryTransactionItems, true);
                    this._tagToTxdIDMap.putIfAbsent(paymentHistoryTransactionItems.getSourceTxnId(), paymentHistoryTransactionItems.getTxnTag());
                    paymentHistoryTransactionItems.setTxnTag(null);
                    this.tempUthList.add(new U080F(1, paymentHistoryTransactionItems));
                    RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                    rNKsLmd.hOK23P5(paymentHistoryTransactionItems, CuakH3s9.eszJ2B0a(this), new Function0() { // from class: net.one97.paytm.passbook.search.viewmodel.MY3jR
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SearchTransactionHistoryViewModel.bJqVw(booleanRef, this);
                        }
                    });
                    rNKsLmd.ajI4U(paymentHistoryTransactionItems, CuakH3s9.eszJ2B0a(this), new Function0() { // from class: net.one97.paytm.passbook.search.viewmodel.AAnYcst
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SearchTransactionHistoryViewModel.gQqCm(booleanRef, this);
                        }
                    });
                }
            }
        }
        if (txns != null) {
            this.paymentHistoryTransactionItems.addAll(txns);
        }
        booleanRef.element = true;
        if (size < this.tempUthList.size()) {
            this.tempUthList = net.one97.paytm.passbook.utility.Bv3FS.rtsRj.vZVj6pRS(this.tempUthList);
            sjlceay();
        } else if (p477pi.HicDZW.eszJ2B0a.c1pvtY() != null) {
            this._responseLiveDataSearch.postValue(Gh.RFQ3AA8.AAnYcst.eszJ2B0a);
        } else {
            this._responseLiveDataSearch.postValue(new Gh.RFQ3AA8.MY3jR(Gh.MY3jR.LNd998w.eszJ2B0a));
        }
    }

    /* JADX INFO: renamed from: gUh8W, reason: from getter */
    public final Map getDeeplinkQueryParams() {
        return this.deeplinkQueryParams;
    }

    /* JADX INFO: renamed from: hLnhOuCL, reason: from getter */
    public final boolean getIsFetchNetworkTransaction() {
        return this.isFetchNetworkTransaction;
    }

    public final void hOufK(HashMap finalParam, String ssoToken, String customerID, boolean isSeeMoreClick) {
        IDClkQ0 iDClkQ0;
        IDClkQ0 iDClkQ1 = this.job;
        if (iDClkQ1 != null && iDClkQ1.isActive() && (iDClkQ0 = this.job) != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.job = kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new XbU7b(ssoToken, finalParam, customerID, null), 3, null);
    }

    public final void iu8f9oI(String sourceTxnID, boolean hideTxn) {
        Intrinsics.checkNotNullParameter(sourceTxnID, "sourceTxnID");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, new VVpVRy(sourceTxnID, hideTxn, null), 2, null);
    }

    /* JADX INFO: renamed from: j7Fl83, reason: from getter */
    public final String getPulseCategory() {
        return this.pulseCategory;
    }

    /* JADX INFO: renamed from: jG8vLKI, reason: from getter */
    public final String getSsoToken() {
        return this.ssoToken;
    }

    public final void jHZuq(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.transactionHeaderDate = str;
    }

    /* JADX INFO: renamed from: jcL6PiUV, reason: from getter */
    public final p349lb.MY3jR getMutex() {
        return this.mutex;
    }

    /* JADX INFO: renamed from: kD6QDVn, reason: from getter */
    public final boolean getIsShowMoreVisible() {
        return this.isShowMoreVisible;
    }

    public final CWlPQz9u kYt7w() {
        return this._downloadComplete;
    }

    /* JADX INFO: renamed from: kwniG, reason: from getter */
    public final UpiSinglePspBankAccount getMBankAccountDetails() {
        return this.mBankAccountDetails;
    }

    public final void l7N8t(UthSearchFilterMetaDataModel it2) {
        List<UthFilter> filters;
        if (it2 == null || (filters = it2.getFilters()) == null) {
            return;
        }
        for (UthFilter uthFilter : filters) {
            HashMap map = (HashMap) this.deeplinkFilterMap.get(uthFilter.getRequestParam());
            if (map != null) {
                String strJoinToString$default = null;
                if (this.deeplinkFilterMap.containsKey(uthFilter.getRequestParam()) == Intrinsics.areEqual(uthFilter.getRequestParam(), "accountFilter")) {
                    lRish(uthFilter, map);
                    List<UthFilterValue> values = uthFilter.getValues();
                    if (values != null) {
                        for (UthFilterValue uthFilterValue : values) {
                            String strEszJ2B0a = p477pi.Lx1jI.eszJ2B0a.eszJ2B0a(uthFilterValue);
                            if (strEszJ2B0a.length() > 0 && map.containsKey(strEszJ2B0a)) {
                                uthFilterValue.setSelected(true);
                                uthFilter.setSelected(true);
                                p477pi.GU39Hcg.zDWsfFRp(p477pi.GU39Hcg.eszJ2B0a, uthFilterValue, false, 2, null);
                                map.remove(strEszJ2B0a);
                            }
                        }
                    }
                    List<UthFilterValue> values2 = uthFilter.getValues();
                    if (values2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : values2) {
                            if (((UthFilterValue) obj).getSelected()) {
                                arrayList.add(obj);
                            }
                        }
                        strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, new Function1() { // from class: net.one97.paytm.passbook.search.viewmodel.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return SearchTransactionHistoryViewModel.um2Aw((UthFilterValue) obj2);
                            }
                        }, 30, null);
                    }
                    if (strJoinToString$default == null) {
                        strJoinToString$default = "";
                    }
                    if (strJoinToString$default.length() == 0) {
                        smw6jwGK(uthFilter.getRequestParam());
                    } else {
                        Map map2 = this.deeplinkQueryParams;
                        String requestParam = uthFilter.getRequestParam();
                        map2.put(requestParam != null ? requestParam : "", strJoinToString$default);
                    }
                } else {
                    lRish(uthFilter, map);
                    List<UthFilterValue> values3 = uthFilter.getValues();
                    if (values3 != null) {
                        for (UthFilterValue uthFilterValue2 : values3) {
                            if (map.containsKey(uthFilterValue2.getRequestParamValue())) {
                                uthFilterValue2.setSelected(true);
                                uthFilter.setSelected(true);
                            }
                        }
                    }
                    Collection collectionValues = map.values();
                    if (String.valueOf(collectionValues != null ? CollectionsKt.joinToString$default(collectionValues, null, null, null, 0, null, null, 63, null) : null).length() == 0) {
                        smw6jwGK(uthFilter.getRequestParam());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: lJEvO, reason: from getter */
    public final List getContacts() {
        return this.contacts;
    }

    public final void lRish(UthFilter uthFilter, HashMap filterValueMap) {
        Map mutableMap = MapsKt.toMutableMap(filterValueMap);
        ArrayList arrayList = new ArrayList();
        List<UthFilterValue> values = uthFilter.getValues();
        if (values != null) {
            for (UthFilterValue uthFilterValue : values) {
                if (Intrinsics.areEqual(uthFilter.getRequestParam(), "accountFilter")) {
                    String strEszJ2B0a = p477pi.Lx1jI.eszJ2B0a.eszJ2B0a(uthFilterValue);
                    if (strEszJ2B0a.length() <= 0) {
                        strEszJ2B0a = null;
                    }
                    if (strEszJ2B0a != null) {
                        arrayList.add(strEszJ2B0a);
                    }
                } else {
                    arrayList.add(uthFilterValue.getRequestParamValue());
                }
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        for (String str : mutableMap.keySet()) {
            if (!set.contains(str)) {
                filterValueMap.remove(str);
            }
        }
    }

    public final String lfkSI() {
        return ((androidx.compose.ui.text.input.CWlPQz9u) this._searchTextState.getValue()).oZ7qYn();
    }

    public final void m8rcW6(boolean hasNetworkConnection, HashMap finalParam, boolean autoSuggestShowFlag, boolean isFromFilter) {
        Intrinsics.checkNotNullParameter(finalParam, "finalParam");
        if (m9CVKvQy() && GTMLoader.eszJ2B0a.xtQACAHT()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), this.dispatcherMain, null, new W7Cnq5(hasNetworkConnection, finalParam, isFromFilter, null), 2, null);
        } else {
            cS1hSU(this, finalParam, autoSuggestShowFlag, this.ssoToken, this.customerID, hasNetworkConnection, false, 32, null);
        }
    }

    public final boolean m9CVKvQy() {
        return Intrinsics.areEqual(this.mSourceScreen, CJRConstants.PASS_UTH_SOURCE_SCREEN_UPI_PASSBOOK) ? GTMLoader.eszJ2B0a.p9kPGd() : RNKsLmd.eszJ2B0a.sMxPLer(getApplication());
    }

    public final void mHsPVeZ1(U080F item, Function0 dragToHide, Function0 closeBttmSheet) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(dragToHide, "dragToHide");
        Intrinsics.checkNotNullParameter(closeBttmSheet, "closeBttmSheet");
        JmXmcSi jmXmcSiELbhX59K = item.eLbhX59K();
        if (jmXmcSiELbhX59K instanceof PaymentHistoryTransactionItems) {
            uahdTd((PaymentHistoryTransactionItems) jmXmcSiELbhX59K, item, dragToHide, closeBttmSheet);
        }
    }

    public final void mK94T(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenName = str;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    public final Map mVdmkF(HashMap finalParam, UthSearchFilterMetaDataModel metaData) {
        List listSplit$default;
        List listSplit$default2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Intrinsics.checkNotNullParameter(finalParam, "finalParam");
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
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                mutableMap.put("status", CollectionsKt.joinToString$default(arrayList2, ",", null, null, 0, null, null, 62, null));
                return mutableMap;
            }
            mutableMap.remove("status");
        }
        return mutableMap;
    }

    public final void mVyDwN(boolean z10) {
        this.isFetchNetworkTransaction = z10;
    }

    public final void mam7B(AfGFIA mutableLiveData, Gh.RFQ3AA8 state) {
        mutableLiveData.postValue(state);
    }

    public final ZKBAd mbqfW() {
        return this._passbookAccountErrorResponse;
    }

    public final int mnnFu() {
        return ((Number) this.pageSizeCache.getValue()).intValue();
    }

    public final Map mpAwBV(boolean filterApplied, boolean passbookFilter) {
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.mBankAccountDetails;
        if (upiSinglePspBankAccount != null) {
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("filterIdentifier", p477pi.Lx1jI.eszJ2B0a.oZ7qYn(CollectionsKt.listOf(p477pi.GU39Hcg.eszJ2B0a.rjljd6i(upiSinglePspBankAccount, this.mIsUpiCCPassbook)))), TuplesKt.to("passbookFilter", String.valueOf(passbookFilter)), TuplesKt.to("filterApplied", String.valueOf(filterApplied)));
            if (mapMapOf != null) {
                return mapMapOf;
            }
        }
        return MapsKt.emptyMap();
    }

    /* JADX INFO: renamed from: mtvoSHYx, reason: from getter */
    public final CopyOnWriteArrayList getPaymentHistoryTransactionItems() {
        return this.paymentHistoryTransactionItems;
    }

    public final boolean nMgzJAb() {
        return ((Boolean) this.transformUpiIdsEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: nTsRtF9, reason: from getter */
    public final String getCustomerID() {
        return this.customerID;
    }

    /* JADX INFO: renamed from: nuVNgEgU, reason: from getter */
    public final CWlPQz9u getSearchTextState() {
        return this.searchTextState;
    }

    public final void o8XBpFs(boolean isSearch, boolean isFilter, boolean isFilterDeeplinkTriggered) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new GU39Hcg(isSearch, isFilter, isFilterDeeplinkTriggered, null), 3, null);
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        this.paymentHistoryTransactionItems.clear();
        super.onCleared();
    }

    public final void p9kPGd(Map map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.deeplinkQueryParams = map;
    }

    public final void pOWyalWZ() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, new Lx1jI(null), 2, null);
    }

    public final void qIyFhFZs(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        this.mBankAccountDetails = upiSinglePspBankAccount;
    }

    public final ZKBAd rFPiQv6() {
        return this._responseLiveDataSearch;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object rGuJugJ(boolean z10, HashMap map, boolean z11, Continuation continuation) {
        LNd998w lNd998w;
        HashMap map2;
        boolean z12;
        SearchTransactionHistoryViewModel searchTransactionHistoryViewModel;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object objDUI84 = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            if (this.isFetchNetworkTransaction) {
                cS1hSU(this, map, false, this.ssoToken, this.customerID, z10, false, 32, null);
            } else {
                UjGBKKw ujGBKKw = this.dispatcherIo;
                N1vNRFSd n1vNRFSd = new N1vNRFSd(map, null);
                lNd998w.L$0 = this;
                lNd998w.L$1 = map;
                lNd998w.Z$0 = z10;
                lNd998w.label = 1;
                objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, n1vNRFSd, lNd998w);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                map2 = map;
                z12 = z10;
                searchTransactionHistoryViewModel = this;
            }
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean z13 = lNd998w.Z$0;
        HashMap map3 = (HashMap) lNd998w.L$1;
        SearchTransactionHistoryViewModel searchTransactionHistoryViewModel2 = (SearchTransactionHistoryViewModel) lNd998w.L$0;
        ResultKt.throwOnFailure(objDUI84);
        z12 = z13;
        searchTransactionHistoryViewModel = searchTransactionHistoryViewModel2;
        map2 = map3;
        List list = (List) objDUI84;
        searchTransactionHistoryViewModel.paymentHistorySearchTriggered = true;
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            searchTransactionHistoryViewModel.offset++;
            List listAXYSYCVY = p507qi.MY3jR.eszJ2B0a.aXYSYCVY(list);
            Intrinsics.checkNotNull(listAXYSYCVY, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems>");
            searchTransactionHistoryViewModel._responseLiveDataSearch.setValue(new Gh.RFQ3AA8.C0063RFQ3AA8((ArrayList) listAXYSYCVY));
        } else if (!searchTransactionHistoryViewModel.paymentHistoryTransactionItems.isEmpty()) {
            PaymentHistoryTransactionItems paymentHistoryTransactionItems = (PaymentHistoryTransactionItems) CollectionsKt.lastOrNull((List) searchTransactionHistoryViewModel.paymentHistoryTransactionItems);
            if (paymentHistoryTransactionItems != null) {
                p477pi.HicDZW.eszJ2B0a.sVizei(RNKsLmd.eszJ2B0a.k1RnCK1W(paymentHistoryTransactionItems), null);
                searchTransactionHistoryViewModel._responseLiveDataSearch.setValue(new Gh.RFQ3AA8.N1vNRFSd(true));
            }
        } else if (searchTransactionHistoryViewModel.cSLNcU()) {
            searchTransactionHistoryViewModel._responseLiveDataSearch.setValue(new Gh.RFQ3AA8.MY3jR(Gh.MY3jR.LNd998w.eszJ2B0a));
        } else {
            cS1hSU(searchTransactionHistoryViewModel, map2, false, searchTransactionHistoryViewModel.ssoToken, searchTransactionHistoryViewModel.customerID, z12, false, 32, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: rJZoEBN, reason: from getter */
    public final Map getDeeplinkFilterMap() {
        return this.deeplinkFilterMap;
    }

    public final Object rJf1uA1G(HashMap map, Continuation continuation) {
        Long longOrNull;
        Objects.toString(map);
        Set setKeySet = map.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Set set = setKeySet;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                if (!p477pi.RFQ3AA8.eszJ2B0a.eszJ2B0a().contains((String) it2.next())) {
                    return null;
                }
            }
        }
        Map mapMVdmkF = mVdmkF(map, (UthSearchFilterMetaDataModel) rjEcYLh().getValue());
        Objects.toString(mapMVdmkF);
        String str = (String) map.get("paymentSystem");
        long jLongValue = 0;
        if (str != null && StringsKt.contains$default((CharSequence) str, (CharSequence) "upi_credit_card", false, 2, (Object) null) && (longOrNull = StringsKt.toLongOrNull(GTMLoader.eszJ2B0a.m7KrVcu())) != null) {
            jLongValue = longOrNull.longValue();
        }
        net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = this.uthCacheRules;
        if (aAnYcst != null) {
            return aAnYcst.wtGiK9b(mapMVdmkF, mnnFu(), mnnFu() * this.offset, 1000 * jLongValue, 1, nMgzJAb(), continuation);
        }
        return null;
    }

    public final void rOicYIrx(String url, String appendFileFinderString) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(appendFileFinderString, "appendFileFinderString");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, new MY3jR(url, appendFileFinderString, null), 2, null);
    }

    public final ZKBAd rjEcYLh() {
        return this._uthSearchFilterMetaDataResponse;
    }

    /* JADX INFO: renamed from: roOlr, reason: from getter */
    public final Map getTagToTxdIDMap() {
        return this.tagToTxdIDMap;
    }

    public final void sgsBv(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.customerID = str;
    }

    public final void sisiEl(boolean z10) {
        this.isShowMoreVisible = z10;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d A[Catch: Exception -> 0x0069, TryCatch #0 {Exception -> 0x0069, blocks: (B:2:0x0000, B:3:0x000c, B:5:0x0012, B:7:0x001a, B:8:0x001d, B:10:0x0028, B:13:0x0032, B:22:0x005d, B:16:0x0041, B:18:0x0045, B:20:0x004f, B:24:0x0062), top: B:28:0x0000 }] */
    public final void sjlceay() {
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = this.tempUthList;
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (Object obj : copyOnWriteArrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JmXmcSi jmXmcSiELbhX59K = ((U080F) obj).eLbhX59K();
                if (jmXmcSiELbhX59K instanceof Mg.W7Cnq5) {
                    int size = this.tempUthList.size();
                    if (i11 < 0 || i11 >= size || ((U080F) this.tempUthList.get(i11)).zDWsfFRp() != 0) {
                        arrayList.add(obj);
                    }
                } else if (!(jmXmcSiELbhX59K instanceof PaymentHistoryTransactionItems) || Intrinsics.areEqual(this.screenName, "HiddenTxnHistory") || !Intrinsics.areEqual(((PaymentHistoryTransactionItems) jmXmcSiELbhX59K).isHiddenTxn(), Boolean.TRUE)) {
                    arrayList.add(obj);
                }
                i10 = i11;
            }
            this.tempUthList = new CopyOnWriteArrayList(arrayList);
        } catch (Exception unused) {
        }
        this._uthList.postValue(this.tempUthList);
    }

    public final void smw6jwGK(String key) {
        TypeIntrinsics.asMutableMap(this.deeplinkFilterMap).remove(key);
        TypeIntrinsics.asMutableMap(this.deeplinkQueryParams).remove(key);
    }

    /* JADX INFO: renamed from: uGNMI, reason: from getter */
    public final String getMSourceScreen() {
        return this.mSourceScreen;
    }

    public final void uahdTd(PaymentHistoryTransactionItems item, U080F uthBaseModel, Function0 dragToHide, Function0 closeBttmSheet) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, new Bv3FS(item, this, closeBttmSheet, dragToHide, uthBaseModel, null), 2, null);
    }

    public final void vOPeUOp(String str) {
        this.tagSearchQuery = str;
    }

    public final void vX83xAS8(androidx.compose.ui.text.input.CWlPQz9u value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._searchTextState.setValue(value);
    }

    public final void vtWRdB6() {
        vX83xAS8(new androidx.compose.ui.text.input.CWlPQz9u("", 0L, (Kuh1mAB7) null, 6, (DefaultConstructorMarker) null));
    }

    public final ZKBAd wbdsoq() {
        return this._uthList;
    }

    /* JADX INFO: renamed from: xh7Miikf, reason: from getter */
    public final String getSearchedTag() {
        return this.searchedTag;
    }

    public final UthSearchFilterMetaDataModel xtQACAHT(UthSearchFilterMetaDataModel data) {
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
                CollectionsKt.sortWith(arrayList, new JQAVH());
            }
            data.setFilters(arrayList);
        }
        return data;
    }

    /* JADX INFO: renamed from: yFlnvGrD, reason: from getter */
    public final String getTagSearchQuery() {
        return this.tagSearchQuery;
    }

    /* JADX INFO: renamed from: ygu2r, reason: from getter */
    public final String getPassbookOpenSource() {
        return this.passbookOpenSource;
    }

    /* JADX INFO: renamed from: ytuWpJ, reason: from getter */
    public final boolean getPaymentHistorySearchTriggered() {
        return this.paymentHistorySearchTriggered;
    }

    public final ZKBAd ywA25jds() {
        return this._responseLiveDataHideUnHide;
    }

    public final void ziEMq(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ssoToken = str;
    }

    public final void vvJ24K(String str) {
        Intrinsics.checkNotNullParameter(str, fsCaRAQgJwKsm.PNORMpJvxF);
        this.mSourceScreen = str;
        this.pulseCategory = Intrinsics.areEqual(str, CJRConstants.PASS_UTH_SOURCE_SCREEN_UPI_PASSBOOK) ? p497q7.SFMiYa.URL_TYPE_UPI_PASSBOOK : "uth_passbook";
    }
}
