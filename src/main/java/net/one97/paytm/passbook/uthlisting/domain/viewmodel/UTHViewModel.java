package net.one97.paytm.passbook.uthlisting.domain.viewmodel;

import Hg.PaymentHistoryResponse;
import Hg.ReconApiModel;
import Jg.UTHMetaInfo;
import Jg.UthFilterValue;
import Jg.UthSearchFilterMetaDataModel;
import Mg.PaymentHistoryTransactionItems;
import android.app.Application;
import android.os.Build;
import androidx.lifecycle.AndroidViewModel;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.model.chat.ChatEnrichedData;
import net.one97.paytm.eventflux.model.chat.ChatEventModel;
import net.one97.paytm.eventflux.model.chat.ChatPaymentEventEnrichData;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.beans.searchFilterV2.UthFilter;
import net.one97.paytm.passbook.beans.uth.IdentifierCount;
import net.one97.paytm.passbook.caching.db.PassbookCacheDB;
import net.one97.paytm.passbook.caching.db.uthListing.ROakya;
import net.one97.paytm.passbook.config.AutoRefreshConfig;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.passbook.uthlisting.spendbar.model.MonthlySpendBar;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONException;
import org.json.JSONObject;
import p386mh.HideUnHideResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000®\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010\u001c\u001a\u00020\u00102\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ0\u0010$\u001a\u00020\u00102\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010#\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0004\b$\u0010%J8\u0010,\u001a\b\u0012\u0004\u0012\u00020+0 2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010&\u001a\u00020\u00132\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\b,\u0010-J@\u0010/\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010&\u001a\u00020\u00132\b\b\u0002\u0010.\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u00132\b\b\u0002\u0010(\u001a\u00020'H\u0082@¢\u0006\u0004\b/\u00100J\"\u00104\u001a\u00020\u00102\b\b\u0002\u00101\u001a\u00020\u00132\u0006\u00103\u001a\u000202H\u0082@¢\u0006\u0004\b4\u00105J\u0018\u00106\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b8\u00109J0\u0010:\u001a\u00020\u00102\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010#\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0004\b:\u0010%J;\u0010@\u001a\u00020\u00102\u0016\u0010>\u001a\u0012\u0012\u0004\u0012\u00020<0;j\b\u0012\u0004\u0012\u00020<`=2\b\b\u0002\u0010?\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b@\u0010AJ!\u0010D\u001a\u00020\u00102\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010BH\u0002¢\u0006\u0004\bD\u0010EJb\u0010L\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0010\b\u0002\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\u000e\b\u0002\u0010G\u001a\b\u0012\u0004\u0012\u00020<0\u00172\b\b\u0002\u0010H\u001a\u00020\u00132\b\b\u0002\u0010I\u001a\u00020\u00132\b\b\u0002\u0010J\u001a\u00020\u00132\u0006\u0010K\u001a\u00020\u0013H\u0082@¢\u0006\u0004\bL\u0010MJT\u0010P\u001a\u00020\u00102\u0016\u0010N\u001a\u0012\u0012\u0004\u0012\u00020<0;j\b\u0012\u0004\u0012\u00020<`=2\u0016\u0010G\u001a\u0012\u0012\u0004\u0012\u00020<0;j\b\u0012\u0004\u0012\u00020<`=2\b\b\u0002\u0010O\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0004\bP\u0010QJ\u001a\u0010R\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0004\bR\u0010SJ'\u0010T\u001a\u00020\u00102\u0016\u0010G\u001a\u0012\u0012\u0004\u0012\u00020<0;j\b\u0012\u0004\u0012\u00020<`=H\u0002¢\u0006\u0004\bT\u0010UJf\u0010Z\u001a\u00020\u00102\u0006\u0010I\u001a\u00020\u00132\u0006\u0010H\u001a\u00020\u00132\u0018\b\u0002\u0010V\u001a\u0012\u0012\u0004\u0012\u00020<0;j\b\u0012\u0004\u0012\u00020<`=2\u0018\b\u0002\u0010W\u001a\u0012\u0012\u0004\u0012\u00020<0;j\b\u0012\u0004\u0012\u00020<`=2\u0006\u0010Y\u001a\u00020X2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0004\bZ\u0010[J#\u0010]\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\\\u001a\u00020\u0013H\u0002¢\u0006\u0004\b]\u0010^J#\u0010`\u001a\u00020\u00102\b\b\u0002\u0010_\u001a\u00020)2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b`\u0010aJ\u0018\u0010c\u001a\u00020\u00102\u0006\u0010b\u001a\u00020)H\u0082@¢\u0006\u0004\bc\u0010dJ\u0018\u0010f\u001a\u00020e2\u0006\u0010_\u001a\u00020XH\u0082@¢\u0006\u0004\bf\u0010gJ\u001e\u0010i\u001a\u00020\u00102\f\u0010h\u001a\b\u0012\u0004\u0012\u00020!0 H\u0082@¢\u0006\u0004\bi\u0010jJ\"\u0010m\u001a\u00020\u00102\u0006\u0010l\u001a\u00020k2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0004\bm\u0010nJ\"\u0010q\u001a\u00020\u00102\u0006\u0010p\u001a\u00020o2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u00020\u0013H\u0002¢\u0006\u0004\bs\u0010\u001fJ\u0017\u0010t\u001a\u00020\u00102\u0006\u0010h\u001a\u00020+H\u0002¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u00020\u0010H\u0002¢\u0006\u0004\bv\u0010\u0012J,\u0010y\u001a\u00020\u00102\b\u0010x\u001a\u0004\u0018\u00010w2\u0006\u0010#\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0004\by\u0010zJ\u0019\u0010|\u001a\u0004\u0018\u00010)2\u0006\u0010{\u001a\u00020'H\u0002¢\u0006\u0004\b|\u0010}J)\u0010\u0080\u0001\u001a\u00020'2\n\b\u0002\u0010\u007f\u001a\u0004\u0018\u00010~2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J0\u0010\u0083\u0001\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\t\b\u0002\u0010\u0082\u0001\u001a\u00020'2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001d\u0010\u0085\u0001\u001a\u0004\u0018\u00010'2\u0006\u0010h\u001a\u00020+H\u0082@¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001b\u0010\u0087\u0001\u001a\u00020\u00102\b\u0010h\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0005\b\u0087\u0001\u0010uJ\u0011\u0010\u0088\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0005\b\u0088\u0001\u0010\u0012J\u0013\u0010\u008a\u0001\u001a\u00030\u0089\u0001H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0012\u0010\u008c\u0001\u001a\u00020)H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0012\u0010\u008e\u0001\u001a\u00020)H\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008d\u0001J\u0011\u0010\u008f\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u008f\u0001\u0010\u001fJ\u001c\u0010\u0091\u0001\u001a\u00020\u00102\b\u0010\u0090\u0001\u001a\u00030\u0089\u0001H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0011\u0010\u0093\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0005\b\u0093\u0001\u0010\u0012J\u0011\u0010\u0094\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0005\b\u0094\u0001\u0010\u0012J\u001b\u0010\u0096\u0001\u001a\u00020\u00132\u0007\u0010\u0095\u0001\u001a\u00020'H\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0011\u0010\u0098\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u0098\u0001\u0010\u001fJ\u0011\u0010\u0099\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u0099\u0001\u0010\u001fJ.\u0010\u009a\u0001\u001a\u00020\u00102\u0006\u0010K\u001a\u00020\u00132\b\b\u0002\u0010I\u001a\u00020\u00132\b\b\u0002\u0010J\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0011\u0010\u009c\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0005\b\u009c\u0001\u0010\u0012J\u0011\u0010\u009d\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0005\b\u009d\u0001\u0010\u0012J\u0011\u0010\u009e\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0005\b\u009e\u0001\u0010\u0012J\u0011\u0010\u009f\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0005\b\u009f\u0001\u0010\u0012J\u0012\u0010 \u0001\u001a\u00020\u0010H\u0082@¢\u0006\u0005\b \u0001\u00109J\u001e\u0010£\u0001\u001a\u00020\u00102\n\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u0001H\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J,\u0010§\u0001\u001a\u00020\u00102\u0007\u0010\u0095\u0001\u001a\u00020'2\u000f\u0010¦\u0001\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010¥\u0001H\u0002¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u001b\u0010©\u0001\u001a\u00020\u00102\u0007\u0010¢\u0001\u001a\u00020\u0018H\u0002¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u001c\u0010\u00ad\u0001\u001a\u00020\u00102\b\u0010¬\u0001\u001a\u00030«\u0001H\u0002¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u0011\u0010¯\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0005\b¯\u0001\u0010\u0012J\u0011\u0010°\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0005\b°\u0001\u0010\u0012J\u0011\u0010±\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0005\b±\u0001\u0010\u0012J\u0011\u0010²\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0005\b²\u0001\u0010\u0012J&\u0010µ\u0001\u001a\u0004\u0018\u00010)2\u0010\u0010´\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010³\u00010\u0017H\u0002¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0011\u0010·\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0005\b·\u0001\u0010\u0012J\u0012\u0010¸\u0001\u001a\u00020\u0010H\u0082@¢\u0006\u0005\b¸\u0001\u00109JC\u0010¼\u0001\u001a\u00020\u00102\u0007\u0010¹\u0001\u001a\u00020<2\b\u0010\u0090\u0001\u001a\u00030\u0089\u00012\r\u0010º\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100B2\r\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100BH\u0002¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u001b\u0010¿\u0001\u001a\u00020\u00102\u0007\u0010¾\u0001\u001a\u00020'H\u0002¢\u0006\u0006\b¿\u0001\u0010À\u0001J\u0012\u0010Á\u0001\u001a\u00020'H\u0002¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u0011\u0010Ã\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\bÃ\u0001\u0010\u001fJ\u0011\u0010Ä\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\bÄ\u0001\u0010\u001fJ.\u0010È\u0001\u001a\u00020\u00102\u0007\u0010Å\u0001\u001a\u00020X2\b\u0010Ç\u0001\u001a\u00030Æ\u00012\u0006\u0010b\u001a\u00020)H\u0082@¢\u0006\u0006\bÈ\u0001\u0010É\u0001J)\u0010Ë\u0001\u001a\u0005\u0018\u00010Ê\u00012\u0007\u0010Å\u0001\u001a\u00020X2\b\u0010Ç\u0001\u001a\u00030Æ\u0001H\u0082@¢\u0006\u0006\bË\u0001\u0010Ì\u0001J=\u0010Ñ\u0001\u001a\u00020\u00102\b\u0010Ç\u0001\u001a\u00030Æ\u00012\b\u0010Î\u0001\u001a\u00030Í\u00012\u0007\u0010Ï\u0001\u001a\u00020\u00132\f\b\u0002\u0010Ð\u0001\u001a\u0005\u0018\u00010Ê\u0001H\u0002¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J.\u0010Ô\u0001\u001a\u00020\u00102\b\u0010Î\u0001\u001a\u00030Í\u00012\u0007\u0010Ï\u0001\u001a\u00020\u00132\u0007\u0010Ó\u0001\u001a\u00020)H\u0002¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J/\u0010Ø\u0001\u001a\u00020\u00102\u0007\u0010Ö\u0001\u001a\u00020)2\u0007\u0010Å\u0001\u001a\u00020X2\t\b\u0002\u0010×\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u0012\u0010Ú\u0001\u001a\u00020)H\u0002¢\u0006\u0006\bÚ\u0001\u0010\u008d\u0001J\u0013\u0010Ü\u0001\u001a\u00030Û\u0001H\u0002¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001J\u0011\u0010Þ\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\bÞ\u0001\u0010\u001fJ3\u0010á\u0001\u001a\u00020\u00102\t\u0010ß\u0001\u001a\u0004\u0018\u00010)2\t\u0010à\u0001\u001a\u0004\u0018\u00010'2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0006\bá\u0001\u0010â\u0001J\u001c\u0010å\u0001\u001a\u00020\u00102\b\u0010ä\u0001\u001a\u00030ã\u0001H\u0002¢\u0006\u0006\bå\u0001\u0010æ\u0001J\u001d\u0010è\u0001\u001a\u00030ç\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0006\bè\u0001\u0010é\u0001J\u0019\u0010ë\u0001\u001a\u00020\u00102\u0007\u0010ê\u0001\u001a\u00020\u0013¢\u0006\u0006\bë\u0001\u0010ì\u0001J\u000f\u0010í\u0001\u001a\u00020\u0010¢\u0006\u0005\bí\u0001\u0010\u0012J#\u0010ï\u0001\u001a\u00020\u00102\b\b\u0002\u0010&\u001a\u00020\u00132\u0007\u0010î\u0001\u001a\u00020\u0013¢\u0006\u0006\bï\u0001\u0010ð\u0001J\u0019\u0010ñ\u0001\u001a\u00020\u00102\u0007\u0010î\u0001\u001a\u00020\u0013¢\u0006\u0006\bñ\u0001\u0010ì\u0001J#\u0010ò\u0001\u001a\u00020\u00102\t\b\u0002\u0010î\u0001\u001a\u00020\u00132\u0006\u0010(\u001a\u00020'¢\u0006\u0006\bò\u0001\u0010ó\u0001J\u000f\u0010ô\u0001\u001a\u00020\u0010¢\u0006\u0005\bô\u0001\u0010\u0012J#\u0010õ\u0001\u001a\u00020\u00132\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0086@¢\u0006\u0006\bõ\u0001\u0010ö\u0001J\u0018\u0010÷\u0001\u001a\u00020\u00132\u0006\u0010_\u001a\u00020X¢\u0006\u0006\b÷\u0001\u0010ø\u0001J%\u0010ú\u0001\u001a\u00020\u00102\t\b\u0002\u0010ù\u0001\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0006\bú\u0001\u0010û\u0001J\u000f\u0010ü\u0001\u001a\u00020\u0010¢\u0006\u0005\bü\u0001\u0010\u0012J*\u0010ÿ\u0001\u001a\u00020\u00102\n\u0010ý\u0001\u001a\u0005\u0018\u00010¡\u00012\f\b\u0002\u0010þ\u0001\u001a\u0005\u0018\u00010«\u0001¢\u0006\u0006\bÿ\u0001\u0010\u0080\u0002J\u000f\u0010\u0081\u0002\u001a\u00020\u0010¢\u0006\u0005\b\u0081\u0002\u0010\u0012Jd\u0010\u0087\u0002\u001a\u00020\u00102\t\u0010\u0082\u0002\u001a\u0004\u0018\u00010)2\t\u0010ß\u0001\u001a\u0004\u0018\u00010)2\t\u0010à\u0001\u001a\u0004\u0018\u00010'2\u0007\u0010\u0083\u0002\u001a\u00020'2\b\u0010\u0085\u0002\u001a\u00030\u0084\u00022\u0007\u0010\u0086\u0002\u001a\u00020\u00132\b\b\u0002\u0010#\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0086@¢\u0006\u0006\b\u0087\u0002\u0010\u0088\u0002J\u0011\u0010\u0089\u0002\u001a\u00020\u0010H\u0014¢\u0006\u0005\b\u0089\u0002\u0010\u0012J\u000f\u0010\u008a\u0002\u001a\u00020\u0010¢\u0006\u0005\b\u008a\u0002\u0010\u0012J\u0019\u0010\u008c\u0002\u001a\u00020\u00102\u0007\u0010\u008b\u0002\u001a\u00020'¢\u0006\u0006\b\u008c\u0002\u0010À\u0001J\u0019\u0010\u008e\u0002\u001a\u00020\u00102\u0007\u0010\u008d\u0002\u001a\u00020\u0013¢\u0006\u0006\b\u008e\u0002\u0010ì\u0001J\u001b\u0010\u0090\u0002\u001a\u00020\u00102\t\u0010\u008f\u0002\u001a\u0004\u0018\u00010\u0015¢\u0006\u0006\b\u0090\u0002\u0010\u0091\u0002J\u0019\u0010\u0092\u0002\u001a\u00020\u00102\u0007\u0010\u008d\u0002\u001a\u00020\u0013¢\u0006\u0006\b\u0092\u0002\u0010ì\u0001J\u0019\u0010\u0094\u0002\u001a\u00020\u00102\u0007\u0010\u0093\u0002\u001a\u00020)¢\u0006\u0006\b\u0094\u0002\u0010\u0095\u0002J\u0019\u0010\u0096\u0002\u001a\u00020\u00102\u0007\u0010\u008d\u0002\u001a\u00020\u0013¢\u0006\u0006\b\u0096\u0002\u0010ì\u0001J\u0019\u0010\u0097\u0002\u001a\u00020\u00102\u0007\u0010\u008d\u0002\u001a\u00020\u0013¢\u0006\u0006\b\u0097\u0002\u0010ì\u0001J\u0019\u0010\u0098\u0002\u001a\u00020\u00102\u0007\u0010\u008d\u0002\u001a\u00020\u0013¢\u0006\u0006\b\u0098\u0002\u0010ì\u0001J\u001b\u0010\u009a\u0002\u001a\u00020\u00102\t\b\u0002\u0010\u0099\u0002\u001a\u00020\u0013¢\u0006\u0006\b\u009a\u0002\u0010ì\u0001J&\u0010\u009d\u0002\u001a\u00020\u00102\t\b\u0002\u0010\u009b\u0002\u001a\u00020\u00132\t\b\u0002\u0010\u009c\u0002\u001a\u00020\u0013¢\u0006\u0006\b\u009d\u0002\u0010ð\u0001J\u001c\u0010 \u0002\u001a\u00020\u00102\n\u0010\u009f\u0002\u001a\u0005\u0018\u00010\u009e\u0002¢\u0006\u0006\b \u0002\u0010¡\u0002J\u001a\u0010¢\u0002\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0006\b¢\u0002\u0010\u0091\u0002J\u000f\u0010£\u0002\u001a\u00020\u0010¢\u0006\u0005\b£\u0002\u0010\u0012J\u001a\u0010¥\u0002\u001a\u00020\u00102\b\u0010¤\u0002\u001a\u00030ç\u0001¢\u0006\u0006\b¥\u0002\u0010¦\u0002J8\u0010§\u0002\u001a\u00020\u00102\b\u0010¹\u0001\u001a\u00030\u0089\u00012\r\u0010º\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100B2\r\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100B¢\u0006\u0006\b§\u0002\u0010¨\u0002J\"\u0010«\u0002\u001a\u00020\u00102\u0007\u0010©\u0002\u001a\u00020)2\u0007\u0010ª\u0002\u001a\u00020\u0013¢\u0006\u0006\b«\u0002\u0010¬\u0002J\u0011\u0010\u00ad\u0002\u001a\u00020\u0010H\u0007¢\u0006\u0005\b\u00ad\u0002\u0010\u0012J\u0019\u0010®\u0002\u001a\u00020\u00102\u0007\u0010\u008d\u0002\u001a\u00020\u0013¢\u0006\u0006\b®\u0002\u0010ì\u0001J\u000f\u0010¯\u0002\u001a\u00020\u0013¢\u0006\u0005\b¯\u0002\u0010\u001fJG\u0010°\u0002\u001a\u00020\u00102\u0007\u0010Å\u0001\u001a\u00020X2\b\u0010Ç\u0001\u001a\u00030Æ\u00012\t\b\u0002\u0010×\u0001\u001a\u00020\u00132\t\b\u0002\u0010Ï\u0001\u001a\u00020\u00132\t\b\u0002\u0010\u0086\u0002\u001a\u00020\u0013H\u0087@¢\u0006\u0006\b°\u0002\u0010±\u0002J\u0012\u0010²\u0002\u001a\u00020\u0010H\u0087@¢\u0006\u0005\b²\u0002\u00109J\u001c\u0010³\u0002\u001a\u00020\u00102\n\u0010¹\u0001\u001a\u0005\u0018\u00010\u0089\u0001¢\u0006\u0006\b³\u0002\u0010\u0092\u0001J\u0019\u0010´\u0002\u001a\u00020\u00102\u0007\u0010Ö\u0001\u001a\u00020)¢\u0006\u0006\b´\u0002\u0010\u0095\u0002J\u0019\u0010¶\u0002\u001a\u00020\u00102\u0007\u0010µ\u0002\u001a\u00020)¢\u0006\u0006\b¶\u0002\u0010\u0095\u0002J\"\u0010¸\u0002\u001a\u00020\u00102\u0007\u0010µ\u0002\u001a\u00020)2\u0007\u0010·\u0002\u001a\u00020)¢\u0006\u0006\b¸\u0002\u0010¹\u0002J \u0010»\u0002\u001a\u00020\u00102\u000e\u0010º\u0002\u001a\t\u0012\u0005\u0012\u00030ã\u00010\u0017¢\u0006\u0006\b»\u0002\u0010¼\u0002J\u0013\u0010½\u0002\u001a\u0005\u0018\u00010ã\u0001¢\u0006\u0006\b½\u0002\u0010¾\u0002J\u000f\u0010¿\u0002\u001a\u00020\u0010¢\u0006\u0005\b¿\u0002\u0010\u0012J\u0012\u0010À\u0002\u001a\u0004\u0018\u00010\u0015¢\u0006\u0006\bÀ\u0002\u0010Á\u0002R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0002\u0010Ã\u0002R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0002\u0010Ä\u0002R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0002\u0010Æ\u0002R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0002\u0010È\u0002R\u0016\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0002\u0010È\u0002R\u0016\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0002\u0010È\u0002R\u0017\u0010Í\u0002\u001a\u00020'8\u0002X\u0082D¢\u0006\b\n\u0006\bË\u0002\u0010Ì\u0002R\u001c\u0010Ñ\u0002\u001a\u0005\u0018\u00010Î\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0002\u0010Ð\u0002R*\u0010Õ\u0002\u001a\u00030ç\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010Ò\u0002\u001a\u0006\bË\u0002\u0010Ó\u0002\"\u0006\bÔ\u0002\u0010¦\u0002R\u0019\u0010ê\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0002\u0010×\u0002R\u0019\u0010Ù\u0002\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0002\u0010×\u0002R\u0019\u0010Û\u0002\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0002\u0010×\u0002R\u0018\u0010Ü\u0002\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bT\u0010Ì\u0002R5\u0010à\u0002\u001a\u001e\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u0013\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0089\u00010¥\u00010Þ\u00020Ý\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0002\u0010ß\u0002R\u001f\u0010á\u0002\u001a\t\u0012\u0004\u0012\u00020w0Ý\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bZ\u0010ß\u0002R\u001f\u0010â\u0002\u001a\t\u0012\u0004\u0012\u00020\u00130Ý\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bm\u0010ß\u0002R(\u0010ä\u0002\u001a\u0012\u0012\r\u0012\u000b ã\u0002*\u0004\u0018\u00010\u00130\u00130Ý\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bR\u0010ß\u0002RN\u0010æ\u0002\u001a8\u00123\u00121\u0012\u0005\u0012\u00030å\u0002 ã\u0002*\u0018\u0012\u0005\u0012\u00030å\u0002\u0018\u00010;j\u000b\u0012\u0005\u0012\u00030å\u0002\u0018\u0001`=0;j\t\u0012\u0005\u0012\u00030å\u0002`=0Ý\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b8\u0010ß\u0002R!\u0010ç\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¡\u00010Ý\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010ß\u0002R \u0010è\u0002\u001a\t\u0012\u0004\u0012\u00020\u00130Ý\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0002\u0010ß\u0002R*\u0010é\u0002\u001a\u0014\u0012\u000f\u0012\r ã\u0002*\u0005\u0018\u00010«\u00010«\u00010Ý\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bi\u0010ß\u0002R)\u0010í\u0002\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010ê\u0002\u001a\u0006\bë\u0002\u0010\u008d\u0001\"\u0006\bì\u0002\u0010\u0095\u0002R;\u0010ò\u0002\u001a$\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)\u0018\u00010î\u0002j\u0011\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)\u0018\u0001`ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0002\u0010ñ\u0002R\u0018\u0010ó\u0002\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bf\u0010×\u0002R\u0018\u0010ô\u0002\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bL\u0010×\u0002R\u0019\u0010ö\u0002\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0002\u0010×\u0002R\u0018\u0010÷\u0002\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bP\u0010×\u0002R\u0019\u0010ù\u0002\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0002\u0010×\u0002R\u0019\u0010û\u0002\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0002\u0010ê\u0002R\u001a\u0010ý\u0002\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b$\u0010ü\u0002R\u001f\u0010ÿ\u0002\u001a\t\u0012\u0004\u0012\u00020<0¥\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b:\u0010þ\u0002R\u001a\u0010\u0080\u0003\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\by\u0010ê\u0002R\u0019\u0010\u008b\u0002\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010Ì\u0002R;\u0010\u0081\u0003\u001a$\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)\u0018\u00010î\u0002j\u0011\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)\u0018\u0001`ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010ñ\u0002R!\u0010\u0082\u0003\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010¥\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0002\u0010þ\u0002R\u001a\u0010\u0084\u0003\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b/\u0010\u0083\u0003R\u001b\u0010\u0086\u0003\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0003\u0010ê\u0002R*\u0010\u008c\u0003\u001a\u00030\u0087\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008a\u0002\u0010\u0088\u0003\u001a\u0006\bÊ\u0002\u0010\u0089\u0003\"\u0006\b\u008a\u0003\u0010\u008b\u0003R\u001b\u0010\u0093\u0002\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010ê\u0002R\u0019\u0010\u008d\u0003\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010×\u0002R\u001f\u0010\u0091\u0003\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u008e\u0003\u0010\u008f\u0003\u001a\u0005\b\u0090\u0003\u0010\u001fR \u0010\u0095\u0003\u001a\u00030\u0092\u00038BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bt\u0010\u008f\u0003\u001a\u0006\b\u0093\u0003\u0010\u0094\u0003R\u001f\u0010\u0097\u0003\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010\u008f\u0003\u001a\u0005\b\u0096\u0003\u0010\u001fR\u0018\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0003\u0010×\u0002R\u001f\u0010\u009a\u0003\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0090\u0003\u0010\u008f\u0003\u001a\u0005\b\u0099\u0003\u0010\u001fR\u001f\u0010\u009d\u0003\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u009b\u0003\u0010\u008f\u0003\u001a\u0005\b\u009c\u0003\u0010\u001fR\u001f\u0010 \u0003\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u009e\u0003\u0010\u008f\u0003\u001a\u0005\b\u009f\u0003\u0010\u001fR(\u0010¢\u0003\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u009f\u0003\u0010×\u0002\u001a\u0005\b\u008e\u0003\u0010\u001f\"\u0006\b¡\u0003\u0010ì\u0001R+\u0010¦\u0003\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b£\u0003\u0010ê\u0002\u001a\u0006\b¤\u0003\u0010\u008d\u0001\"\u0006\b¥\u0003\u0010\u0095\u0002R+\u0010©\u0003\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¯\u0002\u0010ê\u0002\u001a\u0006\b§\u0003\u0010\u008d\u0001\"\u0006\b¨\u0003\u0010\u0095\u0002R\u001a\u0010¬\u0003\u001a\u00030ª\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0003\u0010«\u0003R\u001a\u0010®\u0003\u001a\u00030ª\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0003\u0010«\u0003R\u0018\u0010¯\u0003\u001a\u00030ª\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010«\u0003R\u001c\u0010²\u0003\u001a\u0005\u0018\u00010°\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0003\u0010±\u0003R\u001c\u0010´\u0003\u001a\u0005\u0018\u00010°\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0003\u0010±\u0003R\u001b\u0010µ\u0003\u001a\u0005\u0018\u00010°\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b]\u0010±\u0003R\u001c\u0010·\u0003\u001a\u0005\u0018\u00010°\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0003\u0010±\u0003R\u001c\u0010¹\u0003\u001a\u0005\u0018\u00010°\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0003\u0010±\u0003R\u001c\u0010º\u0003\u001a\u0005\u0018\u00010°\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0002\u0010±\u0003R!\u0010¾\u0003\u001a\u00030»\u00038FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bí\u0001\u0010\u008f\u0003\u001a\u0006\b¼\u0003\u0010½\u0003R\u0019\u0010¿\u0003\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010Ì\u0002R\u0019\u0010À\u0003\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010Ì\u0002R\u0019\u0010Á\u0003\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010Ì\u0002R \u0010Ä\u0003\u001a\t\u0012\u0004\u0012\u00020)0Â\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010Ã\u0003RG\u0010Å\u0003\u001a0\u0012+\u0012)\u0012\u0004\u0012\u00020)\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010;j\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u0001`=\u0018\u00010Þ\u00020Â\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0002\u0010Ã\u0003R!\u0010Ç\u0003\u001a\n\u0012\u0005\u0012\u00030Æ\u00030Ý\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0002\u0010ß\u0002R\u0019\u0010È\u0003\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0002\u0010×\u0002R \u0010Ë\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010)0É\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0002\u0010Ê\u0003R2\u0010Ó\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010)0Ì\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÍ\u0003\u0010Î\u0003\u001a\u0006\bÏ\u0003\u0010Ð\u0003\"\u0006\bÑ\u0003\u0010Ò\u0003R\"\u0010Õ\u0003\u001a\u000b\u0012\u0005\u0012\u00030ã\u0001\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010Ô\u0003R\u0019\u0010Ö\u0003\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010×\u0002R+\u0010Ú\u0003\u001a\u0014\u0012\u0004\u0012\u00020)0×\u0003j\t\u0012\u0004\u0012\u00020)`Ø\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010Ù\u0003R\u0019\u0010Ý\u0003\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0003\u0010Ü\u0003R0\u0010à\u0003\u001a\u001e\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u0013\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0089\u00010¥\u00010Þ\u00020Þ\u00038F¢\u0006\b\u001a\u0006\bÇ\u0002\u0010ß\u0003R\u001b\u0010á\u0003\u001a\t\u0012\u0004\u0012\u00020w0Þ\u00038F¢\u0006\b\u001a\u0006\bÂ\u0002\u0010ß\u0003R\u001b\u0010â\u0003\u001a\t\u0012\u0004\u0012\u00020\u00130Þ\u00038F¢\u0006\b\u001a\u0006\b\u009e\u0003\u0010ß\u0003R\u001b\u0010ã\u0003\u001a\t\u0012\u0004\u0012\u00020\u00130Þ\u00038F¢\u0006\b\u001a\u0006\b\u0098\u0003\u0010ß\u0003R-\u0010ä\u0003\u001a\u001b\u0012\u0016\u0012\u0014\u0012\u0005\u0012\u00030å\u00020;j\t\u0012\u0005\u0012\u00030å\u0002`=0Þ\u00038F¢\u0006\b\u001a\u0006\bÏ\u0002\u0010ß\u0003R\u001e\u0010å\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¡\u00010Þ\u00038F¢\u0006\b\u001a\u0006\bÉ\u0002\u0010ß\u0003R\u001b\u0010æ\u0003\u001a\t\u0012\u0004\u0012\u00020\u00130Þ\u00038F¢\u0006\b\u001a\u0006\bØ\u0002\u0010ß\u0003R\u001c\u0010è\u0003\u001a\n\u0012\u0005\u0012\u00030«\u00010Þ\u00038F¢\u0006\b\u001a\u0006\bç\u0003\u0010ß\u0003R\u001b\u0010ì\u0003\u001a\t\u0012\u0004\u0012\u00020)0é\u00038F¢\u0006\b\u001a\u0006\bê\u0003\u0010ë\u0003RB\u0010í\u0003\u001a0\u0012+\u0012)\u0012\u0004\u0012\u00020)\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010;j\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u0001`=\u0018\u00010Þ\u00020é\u00038F¢\u0006\b\u001a\u0006\bÚ\u0002\u0010ë\u0003R\u001c\u0010ï\u0003\u001a\n\u0012\u0005\u0012\u00030Æ\u00030Þ\u00038F¢\u0006\b\u001a\u0006\bî\u0003\u0010ß\u0003¨\u0006ð\u0003"}, d2 = {"Lnet/one97/paytm/passbook/uthlisting/domain/viewmodel/UTHViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lnet/one97/paytm/passbook/uthlisting/domain/usercase/Lx1jI;", "paymentHistoryUseCaseCollection", "Lpi/MY3jR;", "mapperSeedingItemController", "LBh/MY3jR;", "rolloutManager", "Lkotlinx/coroutines/UjGBKKw;", "dispatcherIo", "dispatcherMain", "dispatcherDefault", "Landroid/app/Application;", "application", "<init>", "(Lnet/one97/paytm/passbook/uthlisting/domain/usercase/Lx1jI;Lpi/MY3jR;LBh/MY3jR;Lkotlinx/coroutines/UjGBKKw;Lkotlinx/coroutines/UjGBKKw;Lkotlinx/coroutines/UjGBKKw;Landroid/app/Application;)V", "", "f65E22u", "()V", "", "isCacheEnabled", "Lcom/google/gson/JsonObject;", "filterSnapshot", "", "Lnet/one97/paytm/passbook/caching/db/uthListing/ROakya;", "w3z30k", "(ZLcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ppsData", "bHQIPFRl", "(Ljava/util/List;Lcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dPwO8aR", "()Z", "Lth/AAnYcst;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "it", "isCacheDataAvailable", "tEbMphw", "(Lth/AAnYcst;ZLcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isPulledToRefresh", "", "refreshDelay", "", "sso", "LHg/JmXmcSi;", "kbvYIwF", "(Lcom/google/gson/JsonObject;ZILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isWithCache", "iAc5tE", "(Lcom/google/gson/JsonObject;ZZZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isClearPrefs", "Lii/MY3jR;", "source", "ovlLw", "(ZLii/MY3jR;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "xcLzV", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lw3QOa", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "vzUOf", "Ljava/util/ArrayList;", "LMg/GU39Hcg;", "Lkotlin/collections/ArrayList;", "dataList", "isPaginationParamUpdateNeeded", "vX83xAS8", "(Ljava/util/ArrayList;ZLcom/google/gson/JsonObject;)V", "Lkotlin/Function0;", "onRemoved", "kZTVc", "(Lkotlin/jvm/functions/Function0;)V", "allUthListingCacheData", "deltaApiData", "isHitDelta", "isFromDeltaResponse", "isFromCachedPagination", "showShimmer", "c7YX1WU9", "(Lcom/google/gson/JsonObject;Ljava/util/List;Ljava/util/List;ZZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cachedData", "isDelayedCase", "jac3rpKK", "(Ljava/util/ArrayList;Ljava/util/ArrayList;ZLcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ytgMq", "(Lcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bBHqyf", "(Ljava/util/ArrayList;)V", "cacheData", "deltaResponseApiData", "", "delayGTM", "cOkM2", "(ZZLjava/util/ArrayList;Ljava/util/ArrayList;JLcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hitApiForceFully", "cYUiV", "(Lcom/google/gson/JsonObject;Z)V", "fromUpdatedDate", "p7HVIC", "(Ljava/lang/String;Lcom/google/gson/JsonObject;)V", SDKConstants.KEY_SSO_TOKEN, "pVONR3", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lgi/RFQ3AA8;", "lxTJQA", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "response", "nhkrxQ", "(Lth/AAnYcst;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnet/one97/paytm/passbook/uthlisting/data/repo/Lx1jI;", "deltaResponse", "sRtu3PUY", "(Lnet/one97/paytm/passbook/uthlisting/data/repo/Lx1jI;Lcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnet/one97/paytm/passbook/uthlisting/data/repo/Lx1jI$AAnYcst;", "successResponse", "jU0WYe", "(Lnet/one97/paytm/passbook/uthlisting/data/repo/Lx1jI$AAnYcst;Lcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "vZVj6pRS", "pl7gz", "(LHg/JmXmcSi;)V", "jeZdGEk", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "tsE7SX", "(Lcom/paytm/network/model/NetworkCustomError;ZLcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filterSelectedPosition", "gYrer6", "(I)Ljava/lang/String;", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "dNE3s", "(Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offset", "hE6Cgm", "(ILcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kTQyJgB", "(LHg/JmXmcSi;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rezJjFJo", "gSaZIdj", "LMg/U080F;", "d1Kf5", "()LMg/U080F;", "c7h0nDNJ", "()Ljava/lang/String;", "wAaBOFLE", "qfNLGfG", "uthBaseModel", "iu8f9oI", "(LMg/U080F;)V", "bJqVw", "uahdTd", "type", "dUMDR3", "(I)Z", "jpIDt", "jm5yZfKh", "gzG2nSGx", "(ZZZ)V", "cb8NZGY", "mHsPVeZ1", "x1WJE9FH", "wF4dOnYr", "i79wcYC", "LJg/Bv3FS;", "data", "qLTwSRg", "(LJg/Bv3FS;)V", "Ljava/util/concurrent/CopyOnWriteArrayList;", "list", "v5dmPkk", "(ILjava/util/concurrent/CopyOnWriteArrayList;)V", "vdTItb1", "(Lnet/one97/paytm/passbook/caching/db/uthListing/ROakya;)V", "LMg/JQAVH;", "state", "fhuc3", "(LMg/JQAVH;)V", "v8p4FNN", "rmtav5sj", "z8FYmQ", "dJso1", "Lnet/one97/paytm/passbook/beans/uth/IdentifierCount;", "identifierCounts", "lOS5q", "(Ljava/util/List;)Ljava/lang/String;", "yTRok27e", "fuOP47Cb", TooltipItemAddressModel.TYPE_ITEM, "dragToHide", "closeBttmSheet", "gWHlGdCk", "(LMg/GU39Hcg;LMg/U080F;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "index", "mMP995", "(I)V", "dqdxF", "()I", "vjNfR5j", "xKNXp", "txnDate", "LMg/W7Cnq5;", "headerItem", "e6J7pX", "(JLMg/W7Cnq5;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnet/one97/paytm/passbook/uthlisting/spendbar/model/MonthlySpendBar;", "cD2sVQK", "(JLMg/W7Cnq5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LMg/H8UuVVi;", "spendSummaryState", "isFromPolling", "monthlySpendBar", "baCZg", "(LMg/W7Cnq5;LMg/H8UuVVi;ZLnet/one97/paytm/passbook/uthlisting/spendbar/model/MonthlySpendBar;)V", "monthName", "i1TWm", "(LMg/H8UuVVi;ZLjava/lang/String;)V", "headerDate", "isFromClick", "zJbzlQN", "(Ljava/lang/String;JZ)V", "nDrscDv", "Lpi/LNd998w;", "fRUMnd", "()Lpi/LNd998w;", "rNBr2J6", "responseCode", "httpCode", "vOPeUOp", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LJg/Lx1jI;", Ac.RFQ3AA8.GTM_KEY_PDP_MORE_SELLER_ACTION_TYPE_FILTER_VALUE, "rpQQ1bZ", "(LJg/Lx1jI;)V", "Lnet/one97/paytm/passbook/uthlisting/ui/view/MY3jR;", "hob1ko", "(Lcom/google/gson/JsonObject;)Lnet/one97/paytm/passbook/uthlisting/ui/view/MY3jR;", "isCCupi", "s7zrvy2V", "(Z)V", "gCEutX", "hasNetworkConnection", "quq9gmL", "(ZZ)V", "adXMZ", "fgJ48", "(ZI)V", "lyNDS", "eexffCIX", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bx8pGa", "(J)Z", "isAutomatic", "sKXAQ1t", "(ZLcom/google/gson/JsonObject;)V", "j22Ow9vN", "metaDataModel", "stripState", "ymaVJO", "(LJg/Bv3FS;LMg/JQAVH;)V", "jLPNJQ", "message", "title", "LGh/MY3jR;", "errorType", "isRetryAble", "jHZuq", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILGh/MY3jR;ZZLcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCleared", "xDFeab8G", "filterPosition", "pWVfDNv", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "jbJcSKo", "params", "gTWZq6s", "(Lcom/google/gson/JsonObject;)V", "zmu1x", "rootHeaderRecentText", "idA9qq", "(Ljava/lang/String;)V", "jHUNSAOY", "mOqPmzTu", "f6F84m", "notify", "iSYsk6K", "isSearch", "isFilter", "vo5p9AUA", "Lnet/one97/paytm/eventflux/model/chat/ChatEventModel;", "chatEventModel", "xnFvJEz", "(Lnet/one97/paytm/eventflux/model/chat/ChatEventModel;)V", "vuQglJb", "aYNvW", "sourceScreen", "dq5uT66", "(Lnet/one97/paytm/passbook/uthlisting/ui/view/MY3jR;)V", "mmRtg", "(LMg/U080F;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "sourceTxnID", "hideTxn", "qg4zObi", "(Ljava/lang/String;Z)V", "gQqCm", "lCjgB6Qn", "x7Pg0Y", "jbLylZb7", "(JLMg/W7Cnq5;ZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n9X1Hwmn", "fUgw8K", "t6vEnjR", "sourceTxnId", "kEFka3", Item.KEY_TAG, "mWpOmnr5", "(Ljava/lang/String;Ljava/lang/String;)V", "accountFilters", "pShAnnp", "(Ljava/util/List;)V", "rq4qoQ", "()LJg/Lx1jI;", "uvpAZ", "iAHTCl", "()Lcom/google/gson/JsonObject;", "njNibPNp", "Lnet/one97/paytm/passbook/uthlisting/domain/usercase/Lx1jI;", "Lpi/MY3jR;", "gmzPK", "LBh/MY3jR;", "zYD7SXW6", "Lkotlinx/coroutines/UjGBKKw;", "xINpNt2d", "fdmP9GD", "vskcqLTQ", "I", "SF_BANNER_POSITION", "Lnet/one97/paytm/passbook/caching/db/uthListing/AAnYcst;", "pz7TsV", "Lnet/one97/paytm/passbook/caching/db/uthListing/AAnYcst;", "uthListingCacheRules", "Lnet/one97/paytm/passbook/uthlisting/ui/view/MY3jR;", "()Lnet/one97/paytm/passbook/uthlisting/ui/view/MY3jR;", "oXeC8", CJRConstants.PASS_UTH_SOURCE_SCREEN, "i2VlO", "Z", "zigsCJW", "isDeltaTerminated", "ca3iT", "reconAPICalledStatus", "deltaAPIRetryCount", "Landroidx/lifecycle/AfGFIA;", "Lkotlin/Pair;", "Landroidx/lifecycle/AfGFIA;", "_uthItemList", "_sessionTimeoutErrorLiveData", "_isShowBottomProgress", "kotlin.jvm.PlatformType", "_isLoadingBoolean", "Lji/MY3jR;", "_uthStatusDiff", "_uthMetaData", "_validChatEventLiveData", "_refreshStripState", "Ljava/lang/String;", "xAtQNfA", "pnM8H", "customerID", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "aunfN", "Ljava/util/HashMap;", "routingURLInfo", "filterEnabledBoolean", "uthSearchEnabledBoolean", "unpHX", "uthSearchLogoEnabledBoolean", "uthFilterLogoEnabledBoolean", "egwiL", "isRightAnimationInSearchBarVisibleBoolean", "hPPIn", "txnHeaderDate", "LHg/JmXmcSi;", "transactionHistoryResponse", "Ljava/util/concurrent/CopyOnWriteArrayList;", "transactionHistoryItems", p524r4.HicDZW.KEY_TXN_CATEGORY, "filterParameters", "transactionListTemp", "Lcom/google/gson/JsonObject;", "queryParamDefault", "jjhZYMmG", "transactionIdTop", "LIg/LNd998w;", "LIg/LNd998w;", "()LIg/LNd998w;", "setUthRefreshEventModel", "(LIg/LNd998w;)V", "uthRefreshEventModel", "isRefreshingBoolean", "iKLSkMU1", "Lkotlin/Lazy;", "qIFPdAS", "isSfEnabled", "Lch/MY3jR;", "ioVdxLDA", "()Lch/MY3jR;", "mapperInfoConfig", "csdTuPIG", "downloadStatementEnabled", "utI2b6", "w8CBmK", "isSpendSummaryEnabledGTM", "rIHX3", "lMYBjm1Z", "isSpendBarEnabledGTM", "rVVCuD", "jG3Kcwxd", "isSpendAnalyticsRevampGTM", "mC2esWGU", "isGenericUTHPassbook", "pLwVUFgf", "getLocale", "fl0uGCpi", "locale", "sTQ00MK", "cVesuPTl", "openSourceOfPassbook", "Llb/MY3jR;", "Llb/MY3jR;", "mutexSearchAPI", "fhDfH", "mutexTxnListUpdate", "mutexDeltaResponse", "Lkotlinx/coroutines/IDClkQ0;", "Lkotlinx/coroutines/IDClkQ0;", "jobFetchUthMetaData", "yTL1Gt", "jobHitPaymentHistory", "jobDeltaApi", "v89owQ", "jobFetchTransactionData", "pJRO5", "jobFetchMoreData", "jobFetchMoreDataWithoutCache", "Lnet/one97/paytm/passbook/config/AutoRefreshConfig;", "gW1Jxr", "()Lnet/one97/paytm/passbook/config/AutoRefreshConfig;", "autoRefreshConfig", "noOfPendingTransactionsBeforeRefresh", "addedTxn", "totalTxn", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_identifierCount", "_vmEvents", "LGh/AAnYcst;", "_responseLiveDataHideUnHide", "listNotifyEnabled", "Lkotlinx/coroutines/flow/AliKj1I;", "Lkotlinx/coroutines/flow/AliKj1I;", "_ppsOfflinePendingTxnCntPulse", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "p6iT88D", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "nimiGA", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "setPpsOfflinePendingTxnCntPulse", "(Lkotlinx/coroutines/flow/Qq2TyU2J;)V", "ppsOfflinePendingTxnCntPulse", "Ljava/util/List;", "quickFilters", "hasTransactionsBeenDisplayed", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "Ljava/util/HashSet;", "chatEventReceived", "qOG2riO", "J", "lastEventTimetamp", "Landroidx/lifecycle/ZKBAd;", "()Landroidx/lifecycle/ZKBAd;", "uthItemList", "sessionTimeoutErrorLiveData", "isShowBottomProgress", "isLoadingBoolean", "uthStatusDiff", "uthMetaData", "validChatEventLiveData", "pdXyh7Bq", "refreshStripState", "Lkotlinx/coroutines/flow/CWlPQz9u;", "jZtQfzH", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "identifierCount", "vmEvent", "ldrPnFf5", "responseLiveDataHideUnHide", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UTHViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public HashMap routingURLInfo;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public int deltaAPIRetryCount;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public boolean uthSearchEnabledBoolean;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _sessionTimeoutErrorLiveData;

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public IDClkQ0 jobDeltaApi;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public volatile boolean reconAPICalledStatus;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public net.one97.paytm.passbook.uthlisting.ui.view.MY3jR uthSourceScreen;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public final Lazy downloadStatementEnabled;

    /* JADX INFO: renamed from: e6J7pX, reason: from kotlin metadata */
    public kotlinx.coroutines.flow.ItX6BnZf _identifierCount;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public boolean isRightAnimationInSearchBarVisibleBoolean;

    /* JADX INFO: renamed from: fUgw8K, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _responseLiveDataHideUnHide;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final kotlinx.coroutines.UjGBKKw dispatcherDefault;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public p349lb.MY3jR mutexTxnListUpdate;

    /* JADX INFO: renamed from: fuOP47Cb, reason: from kotlin metadata */
    public int noOfPendingTransactionsBeforeRefresh;

    /* JADX INFO: renamed from: gCEutX, reason: from kotlin metadata */
    public final Lazy autoRefreshConfig;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public HashMap filterParameters;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Bh.MY3jR rolloutManager;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public String customerID;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public String txnHeaderDate;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean isCCupi;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public JsonObject queryParamDefault;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public final Lazy isSfEnabled;

    /* JADX INFO: renamed from: iSYsk6K, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.AliKj1I _ppsOfflinePendingTxnCntPulse;

    /* JADX INFO: renamed from: j22Ow9vN, reason: from kotlin metadata */
    public int totalTxn;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public boolean isGenericUTHPassbook;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public boolean uthFilterLogoEnabledBoolean;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public String transactionIdTop;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _validChatEventLiveData;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public String rootHeaderRecentText;

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public p349lb.MY3jR mutexSearchAPI;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _uthStatusDiff;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public boolean filterEnabledBoolean;

    /* JADX INFO: renamed from: mMP995, reason: from kotlin metadata */
    public boolean hasTransactionsBeenDisplayed;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public CopyOnWriteArrayList transactionListTemp;

    /* JADX INFO: renamed from: n9X1Hwmn, reason: from kotlin metadata */
    public kotlinx.coroutines.flow.ItX6BnZf _vmEvents;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _refreshStripState;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final net.one97.paytm.passbook.uthlisting.domain.usercase.Lx1jI paymentHistoryUseCaseCollection;

    /* JADX INFO: renamed from: p6iT88D, reason: from kotlin metadata */
    public kotlinx.coroutines.flow.Qq2TyU2J ppsOfflinePendingTxnCntPulse;

    /* JADX INFO: renamed from: pJRO5, reason: from kotlin metadata */
    public IDClkQ0 jobFetchMoreData;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public String locale;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public final Lazy mapperInfoConfig;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public net.one97.paytm.passbook.caching.db.uthListing.AAnYcst uthListingCacheRules;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public final Lazy isSpendSummaryEnabledGTM;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _uthMetaData;

    /* JADX INFO: renamed from: qOG2riO, reason: from kotlin metadata */
    public long lastEventTimetamp;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public boolean isRefreshingBoolean;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public final Lazy isSpendBarEnabledGTM;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public int filterPosition;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public final Lazy isSpendAnalyticsRevampGTM;

    /* JADX INFO: renamed from: rpQQ1bZ, reason: from kotlin metadata */
    public int addedTxn;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _isShowBottomProgress;

    /* JADX INFO: renamed from: t6vEnjR, reason: from kotlin metadata */
    public IDClkQ0 jobFetchMoreDataWithoutCache;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public PaymentHistoryResponse transactionHistoryResponse;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public String txnCategory;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public boolean uthSearchLogoEnabledBoolean;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public boolean isCacheEnabled;

    /* JADX INFO: renamed from: v5dmPkk, reason: from kotlin metadata */
    public HashSet chatEventReceived;

    /* JADX INFO: renamed from: v89owQ, reason: from kotlin metadata */
    public IDClkQ0 jobFetchTransactionData;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final p477pi.MY3jR mapperSeedingItemController;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final int SF_BANNER_POSITION;

    /* JADX INFO: renamed from: vuQglJb, reason: from kotlin metadata */
    public boolean listNotifyEnabled;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public CopyOnWriteArrayList transactionHistoryItems;

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public IDClkQ0 jobFetchUthMetaData;

    /* JADX INFO: renamed from: wF4dOnYr, reason: from kotlin metadata */
    public List quickFilters;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public String openSourceOfPassbook;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public Ig.LNd998w uthRefreshEventModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final kotlinx.coroutines.UjGBKKw dispatcherMain;

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public final p349lb.MY3jR mutexDeltaResponse;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _uthItemList;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public IDClkQ0 jobHitPaymentHistory;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public androidx.lifecycle.AfGFIA _isLoadingBoolean;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final kotlinx.coroutines.UjGBKKw dispatcherIo;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public volatile boolean isDeltaTerminated;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.jHZuq(null, null, null, 0, null, false, false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AL02fFI extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AL02fFI(Continuation<? super AL02fFI> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.e6J7pX(0L, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $filterSnapshot;
        final /* synthetic */ boolean $hasNetworkConnection;
        final /* synthetic */ boolean $isPulledToRefresh;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        final /* synthetic */ UTHViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AXWzg4r(JsonObject jsonObject, UTHViewModel uTHViewModel, boolean z10, boolean z11, Continuation<? super AXWzg4r> continuation) {
            super(2, continuation);
            this.$filterSnapshot = jsonObject;
            this.this$0 = uTHViewModel;
            this.$hasNetworkConnection = z10;
            this.$isPulledToRefresh = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AXWzg4r aXWzg4r = new AXWzg4r(this.$filterSnapshot, this.this$0, this.$hasNetworkConnection, this.$isPulledToRefresh, continuation);
            aXWzg4r.L$0 = obj;
            return aXWzg4r;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x02a7  */
        /* JADX WARN: Code duplicated, block: B:102:0x02af A[Catch: all -> 0x0218, TRY_ENTER, TryCatch #4 {all -> 0x0218, blocks: (B:116:0x02f2, B:118:0x02f8, B:102:0x02af, B:104:0x02b5, B:106:0x02b9, B:109:0x02c0, B:70:0x01e8, B:73:0x01f0, B:75:0x0211, B:81:0x021d, B:84:0x023c), top: B:149:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:115:0x02ef  */
        /* JADX WARN: Code duplicated, block: B:118:0x02f8 A[Catch: all -> 0x0218, TRY_LEAVE, TryCatch #4 {all -> 0x0218, blocks: (B:116:0x02f2, B:118:0x02f8, B:102:0x02af, B:104:0x02b5, B:106:0x02b9, B:109:0x02c0, B:70:0x01e8, B:73:0x01f0, B:75:0x0211, B:81:0x021d, B:84:0x023c), top: B:149:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:123:0x0311  */
        /* JADX WARN: Code duplicated, block: B:130:0x0333  */
        /* JADX WARN: Code duplicated, block: B:138:0x033f  */
        /* JADX WARN: Code duplicated, block: B:57:0x017e A[Catch: all -> 0x024a, TryCatch #7 {all -> 0x024a, blocks: (B:97:0x028b, B:91:0x0267, B:93:0x026f, B:66:0x01c6, B:60:0x019d, B:62:0x01a3, B:88:0x024e, B:55:0x0178, B:57:0x017e), top: B:157:0x0178 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x019b  */
        /* JADX WARN: Code duplicated, block: B:60:0x019d A[Catch: all -> 0x024a, PHI: r0 r3 r4 r5 r7 r8
  0x019d: PHI (r0v15 boolean) = (r0v13 boolean), (r0v16 boolean) binds: [B:58:0x0199, B:41:0x0118] A[DONT_GENERATE, DONT_INLINE]
  0x019d: PHI (r3v7 ??) = (r3v51 ??), (r3v9 ??) binds: [B:58:0x0199, B:41:0x0118] A[DONT_GENERATE, DONT_INLINE]
  0x019d: PHI (r4v4 com.google.gson.JsonObject) = (r4v1 com.google.gson.JsonObject), (r4v7 com.google.gson.JsonObject) binds: [B:58:0x0199, B:41:0x0118] A[DONT_GENERATE, DONT_INLINE]
  0x019d: PHI (r5v4 net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel) = 
  (r5v1 net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel)
  (r5v7 net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel)
 binds: [B:58:0x0199, B:41:0x0118] A[DONT_GENERATE, DONT_INLINE]
  0x019d: PHI (r7v6 boolean) = (r7v2 boolean), (r7v9 boolean) binds: [B:58:0x0199, B:41:0x0118] A[DONT_GENERATE, DONT_INLINE]
  0x019d: PHI (r8v6 kotlinx.coroutines.QLaNltKD) = (r8v3 kotlinx.coroutines.QLaNltKD), (r8v8 kotlinx.coroutines.QLaNltKD) binds: [B:58:0x0199, B:41:0x0118] A[DONT_GENERATE, DONT_INLINE], TryCatch #7 {all -> 0x024a, blocks: (B:97:0x028b, B:91:0x0267, B:93:0x026f, B:66:0x01c6, B:60:0x019d, B:62:0x01a3, B:88:0x024e, B:55:0x0178, B:57:0x017e), top: B:157:0x0178 }] */
        /* JADX WARN: Code duplicated, block: B:62:0x01a3 A[Catch: all -> 0x024a, TryCatch #7 {all -> 0x024a, blocks: (B:97:0x028b, B:91:0x0267, B:93:0x026f, B:66:0x01c6, B:60:0x019d, B:62:0x01a3, B:88:0x024e, B:55:0x0178, B:57:0x017e), top: B:157:0x0178 }] */
        /* JADX WARN: Code duplicated, block: B:64:0x01bf  */
        /* JADX WARN: Code duplicated, block: B:65:0x01c1  */
        /* JADX WARN: Code duplicated, block: B:69:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:72:0x01ee A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:73:0x01f0 A[Catch: all -> 0x0218, TryCatch #4 {all -> 0x0218, blocks: (B:116:0x02f2, B:118:0x02f8, B:102:0x02af, B:104:0x02b5, B:106:0x02b9, B:109:0x02c0, B:70:0x01e8, B:73:0x01f0, B:75:0x0211, B:81:0x021d, B:84:0x023c), top: B:149:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:75:0x0211 A[Catch: all -> 0x0218, TryCatch #4 {all -> 0x0218, blocks: (B:116:0x02f2, B:118:0x02f8, B:102:0x02af, B:104:0x02b5, B:106:0x02b9, B:109:0x02c0, B:70:0x01e8, B:73:0x01f0, B:75:0x0211, B:81:0x021d, B:84:0x023c), top: B:149:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:80:0x021c  */
        /* JADX WARN: Code duplicated, block: B:83:0x023a  */
        /* JADX WARN: Code duplicated, block: B:84:0x023c A[Catch: all -> 0x0218, TRY_LEAVE, TryCatch #4 {all -> 0x0218, blocks: (B:116:0x02f2, B:118:0x02f8, B:102:0x02af, B:104:0x02b5, B:106:0x02b9, B:109:0x02c0, B:70:0x01e8, B:73:0x01f0, B:75:0x0211, B:81:0x021d, B:84:0x023c), top: B:149:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:85:0x0247 A[PHI: r9
  0x0247: PHI (r9v40 ??) = (r9v44 ??), (r9v45 ??), (r9v46 ??), (r9v47 ??) binds: [B:71:0x01ec, B:84:0x023c, B:82:0x0238, B:117:0x02f6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:88:0x024e A[Catch: all -> 0x024a, TRY_ENTER, TryCatch #7 {all -> 0x024a, blocks: (B:97:0x028b, B:91:0x0267, B:93:0x026f, B:66:0x01c6, B:60:0x019d, B:62:0x01a3, B:88:0x024e, B:55:0x0178, B:57:0x017e), top: B:157:0x0178 }] */
        /* JADX WARN: Code duplicated, block: B:90:0x0265  */
        /* JADX WARN: Code duplicated, block: B:91:0x0267 A[Catch: all -> 0x024a, PHI: r0 r3 r4 r5 r7 r8 r9
  0x0267: PHI (r0v25 boolean) = (r0v15 boolean), (r0v27 boolean) binds: [B:89:0x0263, B:31:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x0267: PHI (r3v20 ??) = (r3v49 ??), (r3v22 ??) binds: [B:89:0x0263, B:31:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x0267: PHI (r4v18 com.google.gson.JsonObject) = (r4v4 com.google.gson.JsonObject), (r4v21 com.google.gson.JsonObject) binds: [B:89:0x0263, B:31:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x0267: PHI (r5v16 net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel) = 
  (r5v4 net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel)
  (r5v19 net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel)
 binds: [B:89:0x0263, B:31:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x0267: PHI (r7v19 boolean) = (r7v6 boolean), (r7v22 boolean) binds: [B:89:0x0263, B:31:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x0267: PHI (r8v18 kotlinx.coroutines.QLaNltKD) = (r8v6 kotlinx.coroutines.QLaNltKD), (r8v20 kotlinx.coroutines.QLaNltKD) binds: [B:89:0x0263, B:31:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x0267: PHI (r9v22 java.lang.Object) = (r9v8 java.lang.Object), (r9v29 java.lang.Object) binds: [B:89:0x0263, B:31:0x00b0] A[DONT_GENERATE, DONT_INLINE], TryCatch #7 {all -> 0x024a, blocks: (B:97:0x028b, B:91:0x0267, B:93:0x026f, B:66:0x01c6, B:60:0x019d, B:62:0x01a3, B:88:0x024e, B:55:0x0178, B:57:0x017e), top: B:157:0x0178 }] */
        /* JADX WARN: Code duplicated, block: B:93:0x026f A[Catch: all -> 0x024a, TryCatch #7 {all -> 0x024a, blocks: (B:97:0x028b, B:91:0x0267, B:93:0x026f, B:66:0x01c6, B:60:0x019d, B:62:0x01a3, B:88:0x024e, B:55:0x0178, B:57:0x017e), top: B:157:0x0178 }] */
        /* JADX WARN: Code duplicated, block: B:95:0x0284  */
        /* JADX WARN: Code duplicated, block: B:96:0x0286  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 7, insn: 0x0096: MOVE (r1 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:151), block:B:28:0x0096 */
        /* JADX WARN: Not initialized variable reg: 8, insn: 0x0071: MOVE (r1 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:114), block:B:23:0x0071 */
        /* JADX WARN: Type inference failed for: r13v1 */
        /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r13v3 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v29 */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v31 */
        /* JADX WARN: Type inference failed for: r1v34 */
        /* JADX WARN: Type inference failed for: r1v38 */
        /* JADX WARN: Type inference failed for: r1v39, types: [lb.MY3jR] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v40 */
        /* JADX WARN: Type inference failed for: r1v43 */
        /* JADX WARN: Type inference failed for: r1v44 */
        /* JADX WARN: Type inference failed for: r1v45 */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v6, types: [lb.MY3jR] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r2v18 */
        /* JADX WARN: Type inference failed for: r2v7 */
        /* JADX WARN: Type inference failed for: r2v9 */
        /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v17 */
        /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v22 */
        /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v26 */
        /* JADX WARN: Type inference failed for: r3v29 */
        /* JADX WARN: Type inference failed for: r3v37 */
        /* JADX WARN: Type inference failed for: r3v38 */
        /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v40 */
        /* JADX WARN: Type inference failed for: r3v41 */
        /* JADX WARN: Type inference failed for: r3v42 */
        /* JADX WARN: Type inference failed for: r3v43 */
        /* JADX WARN: Type inference failed for: r3v44 */
        /* JADX WARN: Type inference failed for: r3v45 */
        /* JADX WARN: Type inference failed for: r3v46 */
        /* JADX WARN: Type inference failed for: r3v47 */
        /* JADX WARN: Type inference failed for: r3v48 */
        /* JADX WARN: Type inference failed for: r3v49 */
        /* JADX WARN: Type inference failed for: r3v50 */
        /* JADX WARN: Type inference failed for: r3v51 */
        /* JADX WARN: Type inference failed for: r3v52 */
        /* JADX WARN: Type inference failed for: r3v6 */
        /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v9 */
        /* JADX WARN: Type inference failed for: r9v14 */
        /* JADX WARN: Type inference failed for: r9v18, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v21 */
        /* JADX WARN: Type inference failed for: r9v25 */
        /* JADX WARN: Type inference failed for: r9v32 */
        /* JADX WARN: Type inference failed for: r9v36, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v39 */
        /* JADX WARN: Type inference failed for: r9v40 */
        /* JADX WARN: Type inference failed for: r9v41, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v42 */
        /* JADX WARN: Type inference failed for: r9v43 */
        /* JADX WARN: Type inference failed for: r9v44 */
        /* JADX WARN: Type inference failed for: r9v45 */
        /* JADX WARN: Type inference failed for: r9v46 */
        /* JADX WARN: Type inference failed for: r9v47 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ?? r10;
            Object obj2;
            Object obj3;
            UTHViewModel uTHViewModel;
            JsonObject jsonObject;
            boolean z10;
            kotlinx.coroutines.QLaNltKD qLaNltKD;
            boolean z11;
            ?? r11;
            net.one97.paytm.passbook.uthlisting.domain.usercase.MY3jR mY3jREszJ2B0a;
            ?? r12;
            Object objDNE3s;
            Object objW3z30k;
            JsonObject jsonObject2;
            UTHViewModel uTHViewModel2;
            ?? r13;
            List list;
            ?? r14;
            boolean z12;
            UTHViewModel uTHViewModel3;
            List list2;
            boolean z13;
            ?? r15;
            ?? r16;
            JsonObject jsonObject3;
            UTHViewModel uTHViewModel4;
            Object objW3z30k2;
            JsonObject jsonObject4;
            UTHViewModel uTHViewModel5;
            ?? r17;
            List list3;
            ?? r18;
            boolean z14;
            UTHViewModel uTHViewModel6;
            List list4;
            kotlinx.coroutines.QLaNltKD qLaNltKD2;
            UTHViewModel uTHViewModel7;
            JsonObject jsonObject5;
            ?? r19;
            kotlinx.coroutines.QLaNltKD qLaNltKD3;
            ?? r20;
            Object objZ4RQA;
            ?? r110;
            List list5;
            AXWzg4r aXWzg4r = this;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    try {
                        try {
                            try {
                                switch (aXWzg4r.label) {
                                    case 0:
                                        ResultKt.throwOnFailure(obj);
                                        kotlinx.coroutines.QLaNltKD qLaNltKD4 = (kotlinx.coroutines.QLaNltKD) aXWzg4r.L$0;
                                        if (aXWzg4r.$filterSnapshot != null) {
                                            p477pi.HicDZW.eszJ2B0a.eszJ2B0a();
                                        }
                                        p349lb.MY3jR mY3jR = aXWzg4r.this$0.mutexSearchAPI;
                                        uTHViewModel = aXWzg4r.this$0;
                                        jsonObject = aXWzg4r.$filterSnapshot;
                                        z10 = aXWzg4r.$hasNetworkConnection;
                                        boolean z15 = aXWzg4r.$isPulledToRefresh;
                                        aXWzg4r.L$0 = qLaNltKD4;
                                        aXWzg4r.L$1 = mY3jR;
                                        aXWzg4r.L$2 = uTHViewModel;
                                        aXWzg4r.L$3 = jsonObject;
                                        aXWzg4r.Z$0 = z10;
                                        aXWzg4r.Z$1 = z15;
                                        aXWzg4r.label = 1;
                                        if (mY3jR.osx7Pl0E(null, aXWzg4r) != coroutine_suspended) {
                                            qLaNltKD = qLaNltKD4;
                                            z11 = z15;
                                            r11 = mY3jR;
                                            try {
                                                if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                                    mY3jREszJ2B0a = uTHViewModel.paymentHistoryUseCaseCollection.eszJ2B0a();
                                                    aXWzg4r.L$0 = qLaNltKD;
                                                    aXWzg4r.L$1 = r11;
                                                    aXWzg4r.L$2 = uTHViewModel;
                                                    aXWzg4r.L$3 = jsonObject;
                                                    aXWzg4r.Z$0 = z10;
                                                    aXWzg4r.Z$1 = z11;
                                                    aXWzg4r.label = 2;
                                                    r12 = r11;
                                                    if (mY3jREszJ2B0a.eszJ2B0a(aXWzg4r) == coroutine_suspended) {
                                                        r11 = r11;
                                                    } else if (uTHViewModel.dPwO8aR()) {
                                                        net.one97.paytm.passbook.AAnYcst.aXYSYCVY().deleteUthCacheDataExceptPPSDataFailureCases(false);
                                                        aXWzg4r.L$0 = qLaNltKD;
                                                        aXWzg4r.L$1 = r12;
                                                        aXWzg4r.L$2 = uTHViewModel;
                                                        aXWzg4r.L$3 = jsonObject;
                                                        aXWzg4r.Z$0 = z10;
                                                        aXWzg4r.Z$1 = z11;
                                                        aXWzg4r.label = 3;
                                                        objW3z30k = uTHViewModel.w3z30k(true, jsonObject, aXWzg4r);
                                                        if (objW3z30k == coroutine_suspended) {
                                                            r11 = r12;
                                                        } else {
                                                            UTHViewModel uTHViewModel8 = uTHViewModel;
                                                            jsonObject2 = jsonObject;
                                                            uTHViewModel2 = uTHViewModel8;
                                                            r13 = r12;
                                                            list = (List) objW3z30k;
                                                            aXWzg4r.L$0 = qLaNltKD;
                                                            aXWzg4r.L$1 = r13;
                                                            aXWzg4r.L$2 = uTHViewModel2;
                                                            aXWzg4r.L$3 = jsonObject2;
                                                            aXWzg4r.L$4 = list;
                                                            aXWzg4r.Z$0 = z10;
                                                            aXWzg4r.Z$1 = z11;
                                                            aXWzg4r.label = 4;
                                                            r11 = r13;
                                                            if (uTHViewModel2.bHQIPFRl(list, jsonObject2, aXWzg4r) != coroutine_suspended) {
                                                                r14 = r13;
                                                                z12 = z10;
                                                                uTHViewModel3 = uTHViewModel2;
                                                                list2 = list;
                                                                r20 = r14;
                                                                if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                                                    if (z12) {
                                                                        p263ii.AAnYcst.aXYSYCVY(p263ii.AAnYcst.eszJ2B0a, p263ii.MY3jR.FIRST_LISTING_FETCH, false, uTHViewModel3.getUthSourceScreen().name(), null, 10, null);
                                                                        net.one97.paytm.passbook.AAnYcst.aXYSYCVY().deleteUthCacheData(true);
                                                                        List list6 = list2;
                                                                        z13 = !(list6 != null || list6.isEmpty());
                                                                        aXWzg4r.L$0 = r14;
                                                                        aXWzg4r.L$1 = null;
                                                                        aXWzg4r.L$2 = null;
                                                                        aXWzg4r.L$3 = null;
                                                                        aXWzg4r.L$4 = null;
                                                                        aXWzg4r.label = 5;
                                                                        r11 = 1;
                                                                        r20 = r14;
                                                                        if (UTHViewModel.jjhZYMmG(uTHViewModel3, jsonObject2, z11, true, z13, 0, aXWzg4r, 16, null) == coroutine_suspended) {
                                                                        }
                                                                    } else {
                                                                        UTHViewModel uTHViewModel9 = uTHViewModel3;
                                                                        uTHViewModel9.transactionListTemp.clear();
                                                                        uTHViewModel9.gCEutX();
                                                                        r20 = r14;
                                                                    }
                                                                }
                                                                r10 = r20;
                                                            }
                                                        }
                                                    } else {
                                                        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.TPAP_PASSBOOK;
                                                        aXWzg4r.L$0 = qLaNltKD;
                                                        aXWzg4r.L$1 = r12;
                                                        aXWzg4r.L$2 = uTHViewModel;
                                                        aXWzg4r.L$3 = jsonObject;
                                                        aXWzg4r.Z$0 = z10;
                                                        aXWzg4r.Z$1 = z11;
                                                        aXWzg4r.label = 6;
                                                        objDNE3s = uTHViewModel.dNE3s(verticalId, jsonObject, aXWzg4r);
                                                        r15 = r12;
                                                        if (objDNE3s == coroutine_suspended) {
                                                            r11 = r12;
                                                        } else if (((Number) objDNE3s).intValue() <= 0) {
                                                            aXWzg4r.L$0 = qLaNltKD;
                                                            aXWzg4r.L$1 = r15;
                                                            aXWzg4r.L$2 = uTHViewModel;
                                                            aXWzg4r.L$3 = jsonObject;
                                                            aXWzg4r.Z$0 = z10;
                                                            aXWzg4r.Z$1 = z11;
                                                            aXWzg4r.label = 7;
                                                            objW3z30k2 = uTHViewModel.w3z30k(true, jsonObject, aXWzg4r);
                                                            if (objW3z30k2 == coroutine_suspended) {
                                                                r11 = r15;
                                                            } else {
                                                                UTHViewModel uTHViewModel10 = uTHViewModel;
                                                                jsonObject4 = jsonObject;
                                                                uTHViewModel5 = uTHViewModel10;
                                                                r17 = r15;
                                                                list3 = (List) objW3z30k2;
                                                                aXWzg4r.L$0 = qLaNltKD;
                                                                aXWzg4r.L$1 = r17;
                                                                aXWzg4r.L$2 = uTHViewModel5;
                                                                aXWzg4r.L$3 = jsonObject4;
                                                                aXWzg4r.L$4 = list3;
                                                                aXWzg4r.Z$0 = z10;
                                                                aXWzg4r.Z$1 = z11;
                                                                aXWzg4r.label = 8;
                                                                r11 = r17;
                                                                if (uTHViewModel5.bHQIPFRl(list3, jsonObject4, aXWzg4r) != coroutine_suspended) {
                                                                    r18 = r17;
                                                                    z14 = z10;
                                                                    uTHViewModel6 = uTHViewModel5;
                                                                    list4 = list3;
                                                                    qLaNltKD2 = qLaNltKD;
                                                                    if (z14 || !kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD2)) {
                                                                        uTHViewModel4 = uTHViewModel6;
                                                                        jsonObject3 = jsonObject4;
                                                                        qLaNltKD = qLaNltKD2;
                                                                        r16 = r18;
                                                                        r20 = r16;
                                                                        if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                                                            aXWzg4r.L$0 = r16;
                                                                            aXWzg4r.L$1 = jsonObject3;
                                                                            aXWzg4r.L$2 = uTHViewModel4;
                                                                            aXWzg4r.L$3 = null;
                                                                            aXWzg4r.L$4 = null;
                                                                            aXWzg4r.label = 10;
                                                                            AXWzg4r aXWzg4r2 = aXWzg4r;
                                                                            try {
                                                                                objZ4RQA = UTHViewModel.z4RQA(uTHViewModel4, 0, jsonObject3, aXWzg4r2, 1, null);
                                                                                r11 = aXWzg4r2;
                                                                                if (objZ4RQA != coroutine_suspended) {
                                                                                    r110 = r16;
                                                                                    try {
                                                                                        list5 = (List) objZ4RQA;
                                                                                        aXWzg4r.L$0 = r110;
                                                                                        aXWzg4r.L$1 = null;
                                                                                        aXWzg4r.L$2 = null;
                                                                                        aXWzg4r.label = 11;
                                                                                        r11 = 0;
                                                                                        try {
                                                                                            aXWzg4r = this;
                                                                                            if (UTHViewModel.unpHX(uTHViewModel4, jsonObject3, list5, null, true, false, false, true, this, 52, null) != coroutine_suspended) {
                                                                                                r10 = r110;
                                                                                            }
                                                                                        } catch (Throwable th2) {
                                                                                            th = th2;
                                                                                            r10 = r110;
                                                                                            r10.dUI84(null);
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (Throwable th3) {
                                                                                        th = th3;
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th4) {
                                                                                th = th4;
                                                                                r10 = r16;
                                                                                r10.dUI84(null);
                                                                                throw th;
                                                                            }
                                                                        } else {
                                                                            r10 = r20;
                                                                        }
                                                                    } else {
                                                                        List list7 = list4;
                                                                        boolean z16 = !(list7 == null || list7.isEmpty());
                                                                        aXWzg4r.L$0 = qLaNltKD2;
                                                                        aXWzg4r.L$1 = r18;
                                                                        aXWzg4r.L$2 = uTHViewModel6;
                                                                        aXWzg4r.L$3 = jsonObject4;
                                                                        aXWzg4r.L$4 = null;
                                                                        aXWzg4r.label = 9;
                                                                        r11 = 1;
                                                                        JsonObject jsonObject6 = jsonObject4;
                                                                        boolean z17 = z11;
                                                                        UTHViewModel uTHViewModel11 = uTHViewModel6;
                                                                        if (UTHViewModel.jjhZYMmG(uTHViewModel11, jsonObject6, z17, true, z16, 0, aXWzg4r, 16, null) != coroutine_suspended) {
                                                                            uTHViewModel7 = uTHViewModel11;
                                                                            jsonObject5 = jsonObject6;
                                                                            r19 = r18;
                                                                            qLaNltKD3 = qLaNltKD2;
                                                                            r16 = r19;
                                                                            qLaNltKD = qLaNltKD3;
                                                                            jsonObject3 = jsonObject5;
                                                                            uTHViewModel4 = uTHViewModel7;
                                                                            r20 = r16;
                                                                            if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                                                                aXWzg4r.L$0 = r16;
                                                                                aXWzg4r.L$1 = jsonObject3;
                                                                                aXWzg4r.L$2 = uTHViewModel4;
                                                                                aXWzg4r.L$3 = null;
                                                                                aXWzg4r.L$4 = null;
                                                                                aXWzg4r.label = 10;
                                                                                AXWzg4r aXWzg4r3 = aXWzg4r;
                                                                                objZ4RQA = UTHViewModel.z4RQA(uTHViewModel4, 0, jsonObject3, aXWzg4r3, 1, null);
                                                                                r11 = aXWzg4r3;
                                                                                if (objZ4RQA != coroutine_suspended) {
                                                                                    r110 = r16;
                                                                                    list5 = (List) objZ4RQA;
                                                                                    aXWzg4r.L$0 = r110;
                                                                                    aXWzg4r.L$1 = null;
                                                                                    aXWzg4r.L$2 = null;
                                                                                    aXWzg4r.label = 11;
                                                                                    r11 = 0;
                                                                                    aXWzg4r = this;
                                                                                    if (UTHViewModel.unpHX(uTHViewModel4, jsonObject3, list5, null, true, false, false, true, this, 52, null) != coroutine_suspended) {
                                                                                        r10 = r110;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                r10 = r20;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            r16 = r15;
                                                            jsonObject3 = jsonObject;
                                                            uTHViewModel4 = uTHViewModel;
                                                            r20 = r16;
                                                            if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                                                aXWzg4r.L$0 = r16;
                                                                aXWzg4r.L$1 = jsonObject3;
                                                                aXWzg4r.L$2 = uTHViewModel4;
                                                                aXWzg4r.L$3 = null;
                                                                aXWzg4r.L$4 = null;
                                                                aXWzg4r.label = 10;
                                                                AXWzg4r aXWzg4r4 = aXWzg4r;
                                                                objZ4RQA = UTHViewModel.z4RQA(uTHViewModel4, 0, jsonObject3, aXWzg4r4, 1, null);
                                                                r11 = aXWzg4r4;
                                                                if (objZ4RQA != coroutine_suspended) {
                                                                    r110 = r16;
                                                                    list5 = (List) objZ4RQA;
                                                                    aXWzg4r.L$0 = r110;
                                                                    aXWzg4r.L$1 = null;
                                                                    aXWzg4r.L$2 = null;
                                                                    aXWzg4r.label = 11;
                                                                    r11 = 0;
                                                                    aXWzg4r = this;
                                                                    if (UTHViewModel.unpHX(uTHViewModel4, jsonObject3, list5, null, true, false, false, true, this, 52, null) != coroutine_suspended) {
                                                                        r10 = r110;
                                                                    }
                                                                }
                                                            } else {
                                                                r10 = r20;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                } else {
                                                    r10 = r11;
                                                }
                                                Unit unit = Unit.INSTANCE;
                                                r10.dUI84(null);
                                                return Unit.INSTANCE;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                r10 = r11;
                                                r10.dUI84(null);
                                                throw th;
                                            }
                                        }
                                        return coroutine_suspended;
                                    case 1:
                                        z11 = aXWzg4r.Z$1;
                                        boolean z18 = aXWzg4r.Z$0;
                                        jsonObject = (JsonObject) aXWzg4r.L$3;
                                        uTHViewModel = (UTHViewModel) aXWzg4r.L$2;
                                        p349lb.MY3jR mY3jR2 = (p349lb.MY3jR) aXWzg4r.L$1;
                                        qLaNltKD = (kotlinx.coroutines.QLaNltKD) aXWzg4r.L$0;
                                        ResultKt.throwOnFailure(obj);
                                        z10 = z18;
                                        r11 = mY3jR2;
                                        if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                            mY3jREszJ2B0a = uTHViewModel.paymentHistoryUseCaseCollection.eszJ2B0a();
                                            aXWzg4r.L$0 = qLaNltKD;
                                            aXWzg4r.L$1 = r11;
                                            aXWzg4r.L$2 = uTHViewModel;
                                            aXWzg4r.L$3 = jsonObject;
                                            aXWzg4r.Z$0 = z10;
                                            aXWzg4r.Z$1 = z11;
                                            aXWzg4r.label = 2;
                                            r12 = r11;
                                            if (mY3jREszJ2B0a.eszJ2B0a(aXWzg4r) == coroutine_suspended) {
                                                r11 = r11;
                                            } else if (uTHViewModel.dPwO8aR()) {
                                                net.one97.paytm.passbook.AAnYcst.aXYSYCVY().deleteUthCacheDataExceptPPSDataFailureCases(false);
                                                aXWzg4r.L$0 = qLaNltKD;
                                                aXWzg4r.L$1 = r12;
                                                aXWzg4r.L$2 = uTHViewModel;
                                                aXWzg4r.L$3 = jsonObject;
                                                aXWzg4r.Z$0 = z10;
                                                aXWzg4r.Z$1 = z11;
                                                aXWzg4r.label = 3;
                                                objW3z30k = uTHViewModel.w3z30k(true, jsonObject, aXWzg4r);
                                                if (objW3z30k == coroutine_suspended) {
                                                    r11 = r12;
                                                } else {
                                                    UTHViewModel uTHViewModel12 = uTHViewModel;
                                                    jsonObject2 = jsonObject;
                                                    uTHViewModel2 = uTHViewModel12;
                                                    r13 = r12;
                                                    list = (List) objW3z30k;
                                                    aXWzg4r.L$0 = qLaNltKD;
                                                    aXWzg4r.L$1 = r13;
                                                    aXWzg4r.L$2 = uTHViewModel2;
                                                    aXWzg4r.L$3 = jsonObject2;
                                                    aXWzg4r.L$4 = list;
                                                    aXWzg4r.Z$0 = z10;
                                                    aXWzg4r.Z$1 = z11;
                                                    aXWzg4r.label = 4;
                                                    r11 = r13;
                                                    if (uTHViewModel2.bHQIPFRl(list, jsonObject2, aXWzg4r) != coroutine_suspended) {
                                                        r14 = r13;
                                                        z12 = z10;
                                                        uTHViewModel3 = uTHViewModel2;
                                                        list2 = list;
                                                        r20 = r14;
                                                        if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                                            if (z12) {
                                                                p263ii.AAnYcst.aXYSYCVY(p263ii.AAnYcst.eszJ2B0a, p263ii.MY3jR.FIRST_LISTING_FETCH, false, uTHViewModel3.getUthSourceScreen().name(), null, 10, null);
                                                                net.one97.paytm.passbook.AAnYcst.aXYSYCVY().deleteUthCacheData(true);
                                                                List list8 = list2;
                                                                z13 = !(list8 != null || list8.isEmpty());
                                                                aXWzg4r.L$0 = r14;
                                                                aXWzg4r.L$1 = null;
                                                                aXWzg4r.L$2 = null;
                                                                aXWzg4r.L$3 = null;
                                                                aXWzg4r.L$4 = null;
                                                                aXWzg4r.label = 5;
                                                                r11 = 1;
                                                                r20 = r14;
                                                                if (UTHViewModel.jjhZYMmG(uTHViewModel3, jsonObject2, z11, true, z13, 0, aXWzg4r, 16, null) == coroutine_suspended) {
                                                                }
                                                            } else {
                                                                UTHViewModel uTHViewModel13 = uTHViewModel3;
                                                                uTHViewModel13.transactionListTemp.clear();
                                                                uTHViewModel13.gCEutX();
                                                                r20 = r14;
                                                            }
                                                        }
                                                        r10 = r20;
                                                    }
                                                }
                                            } else {
                                                CJRCommonNetworkCall.VerticalId verticalId2 = CJRCommonNetworkCall.VerticalId.TPAP_PASSBOOK;
                                                aXWzg4r.L$0 = qLaNltKD;
                                                aXWzg4r.L$1 = r12;
                                                aXWzg4r.L$2 = uTHViewModel;
                                                aXWzg4r.L$3 = jsonObject;
                                                aXWzg4r.Z$0 = z10;
                                                aXWzg4r.Z$1 = z11;
                                                aXWzg4r.label = 6;
                                                objDNE3s = uTHViewModel.dNE3s(verticalId2, jsonObject, aXWzg4r);
                                                r15 = r12;
                                                if (objDNE3s == coroutine_suspended) {
                                                    r11 = r12;
                                                } else if (((Number) objDNE3s).intValue() <= 0) {
                                                    aXWzg4r.L$0 = qLaNltKD;
                                                    aXWzg4r.L$1 = r15;
                                                    aXWzg4r.L$2 = uTHViewModel;
                                                    aXWzg4r.L$3 = jsonObject;
                                                    aXWzg4r.Z$0 = z10;
                                                    aXWzg4r.Z$1 = z11;
                                                    aXWzg4r.label = 7;
                                                    objW3z30k2 = uTHViewModel.w3z30k(true, jsonObject, aXWzg4r);
                                                    if (objW3z30k2 == coroutine_suspended) {
                                                        r11 = r15;
                                                    } else {
                                                        UTHViewModel uTHViewModel14 = uTHViewModel;
                                                        jsonObject4 = jsonObject;
                                                        uTHViewModel5 = uTHViewModel14;
                                                        r17 = r15;
                                                        list3 = (List) objW3z30k2;
                                                        aXWzg4r.L$0 = qLaNltKD;
                                                        aXWzg4r.L$1 = r17;
                                                        aXWzg4r.L$2 = uTHViewModel5;
                                                        aXWzg4r.L$3 = jsonObject4;
                                                        aXWzg4r.L$4 = list3;
                                                        aXWzg4r.Z$0 = z10;
                                                        aXWzg4r.Z$1 = z11;
                                                        aXWzg4r.label = 8;
                                                        r11 = r17;
                                                        if (uTHViewModel5.bHQIPFRl(list3, jsonObject4, aXWzg4r) != coroutine_suspended) {
                                                            r18 = r17;
                                                            z14 = z10;
                                                            uTHViewModel6 = uTHViewModel5;
                                                            list4 = list3;
                                                            qLaNltKD2 = qLaNltKD;
                                                            if (z14) {
                                                            }
                                                            uTHViewModel4 = uTHViewModel6;
                                                            jsonObject3 = jsonObject4;
                                                            qLaNltKD = qLaNltKD2;
                                                            r16 = r18;
                                                            r20 = r16;
                                                            if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                                                aXWzg4r.L$0 = r16;
                                                                aXWzg4r.L$1 = jsonObject3;
                                                                aXWzg4r.L$2 = uTHViewModel4;
                                                                aXWzg4r.L$3 = null;
                                                                aXWzg4r.L$4 = null;
                                                                aXWzg4r.label = 10;
                                                                AXWzg4r aXWzg4r5 = aXWzg4r;
                                                                objZ4RQA = UTHViewModel.z4RQA(uTHViewModel4, 0, jsonObject3, aXWzg4r5, 1, null);
                                                                r11 = aXWzg4r5;
                                                                if (objZ4RQA != coroutine_suspended) {
                                                                    r110 = r16;
                                                                    list5 = (List) objZ4RQA;
                                                                    aXWzg4r.L$0 = r110;
                                                                    aXWzg4r.L$1 = null;
                                                                    aXWzg4r.L$2 = null;
                                                                    aXWzg4r.label = 11;
                                                                    r11 = 0;
                                                                    aXWzg4r = this;
                                                                    if (UTHViewModel.unpHX(uTHViewModel4, jsonObject3, list5, null, true, false, false, true, this, 52, null) != coroutine_suspended) {
                                                                        r10 = r110;
                                                                    }
                                                                }
                                                            } else {
                                                                r10 = r20;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                } else {
                                                    r16 = r15;
                                                    jsonObject3 = jsonObject;
                                                    uTHViewModel4 = uTHViewModel;
                                                    r20 = r16;
                                                    if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                                        aXWzg4r.L$0 = r16;
                                                        aXWzg4r.L$1 = jsonObject3;
                                                        aXWzg4r.L$2 = uTHViewModel4;
                                                        aXWzg4r.L$3 = null;
                                                        aXWzg4r.L$4 = null;
                                                        aXWzg4r.label = 10;
                                                        AXWzg4r aXWzg4r6 = aXWzg4r;
                                                        objZ4RQA = UTHViewModel.z4RQA(uTHViewModel4, 0, jsonObject3, aXWzg4r6, 1, null);
                                                        r11 = aXWzg4r6;
                                                        if (objZ4RQA != coroutine_suspended) {
                                                            r110 = r16;
                                                            list5 = (List) objZ4RQA;
                                                            aXWzg4r.L$0 = r110;
                                                            aXWzg4r.L$1 = null;
                                                            aXWzg4r.L$2 = null;
                                                            aXWzg4r.label = 11;
                                                            r11 = 0;
                                                            aXWzg4r = this;
                                                            if (UTHViewModel.unpHX(uTHViewModel4, jsonObject3, list5, null, true, false, false, true, this, 52, null) != coroutine_suspended) {
                                                                r10 = r110;
                                                            }
                                                        }
                                                    } else {
                                                        r10 = r20;
                                                    }
                                                }
                                            }
                                            return coroutine_suspended;
                                        }
                                        r10 = r11;
                                        Unit unit2 = Unit.INSTANCE;
                                        r10.dUI84(null);
                                        return Unit.INSTANCE;
                                    case 2:
                                        z11 = aXWzg4r.Z$1;
                                        boolean z19 = aXWzg4r.Z$0;
                                        jsonObject = (JsonObject) aXWzg4r.L$3;
                                        uTHViewModel = (UTHViewModel) aXWzg4r.L$2;
                                        p349lb.MY3jR mY3jR3 = (p349lb.MY3jR) aXWzg4r.L$1;
                                        qLaNltKD = (kotlinx.coroutines.QLaNltKD) aXWzg4r.L$0;
                                        ResultKt.throwOnFailure(obj);
                                        z10 = z19;
                                        r12 = mY3jR3;
                                        if (uTHViewModel.dPwO8aR()) {
                                            net.one97.paytm.passbook.AAnYcst.aXYSYCVY().deleteUthCacheDataExceptPPSDataFailureCases(false);
                                            aXWzg4r.L$0 = qLaNltKD;
                                            aXWzg4r.L$1 = r12;
                                            aXWzg4r.L$2 = uTHViewModel;
                                            aXWzg4r.L$3 = jsonObject;
                                            aXWzg4r.Z$0 = z10;
                                            aXWzg4r.Z$1 = z11;
                                            aXWzg4r.label = 3;
                                            objW3z30k = uTHViewModel.w3z30k(true, jsonObject, aXWzg4r);
                                            if (objW3z30k == coroutine_suspended) {
                                                r11 = r12;
                                            } else {
                                                UTHViewModel uTHViewModel15 = uTHViewModel;
                                                jsonObject2 = jsonObject;
                                                uTHViewModel2 = uTHViewModel15;
                                                r13 = r12;
                                                list = (List) objW3z30k;
                                                aXWzg4r.L$0 = qLaNltKD;
                                                aXWzg4r.L$1 = r13;
                                                aXWzg4r.L$2 = uTHViewModel2;
                                                aXWzg4r.L$3 = jsonObject2;
                                                aXWzg4r.L$4 = list;
                                                aXWzg4r.Z$0 = z10;
                                                aXWzg4r.Z$1 = z11;
                                                aXWzg4r.label = 4;
                                                r11 = r13;
                                                if (uTHViewModel2.bHQIPFRl(list, jsonObject2, aXWzg4r) != coroutine_suspended) {
                                                    r14 = r13;
                                                    z12 = z10;
                                                    uTHViewModel3 = uTHViewModel2;
                                                    list2 = list;
                                                    r20 = r14;
                                                    if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                                        if (z12) {
                                                            p263ii.AAnYcst.aXYSYCVY(p263ii.AAnYcst.eszJ2B0a, p263ii.MY3jR.FIRST_LISTING_FETCH, false, uTHViewModel3.getUthSourceScreen().name(), null, 10, null);
                                                            net.one97.paytm.passbook.AAnYcst.aXYSYCVY().deleteUthCacheData(true);
                                                            List list9 = list2;
                                                            z13 = !(list9 != null || list9.isEmpty());
                                                            aXWzg4r.L$0 = r14;
                                                            aXWzg4r.L$1 = null;
                                                            aXWzg4r.L$2 = null;
                                                            aXWzg4r.L$3 = null;
                                                            aXWzg4r.L$4 = null;
                                                            aXWzg4r.label = 5;
                                                            r11 = 1;
                                                            r20 = r14;
                                                            if (UTHViewModel.jjhZYMmG(uTHViewModel3, jsonObject2, z11, true, z13, 0, aXWzg4r, 16, null) == coroutine_suspended) {
                                                            }
                                                        } else {
                                                            UTHViewModel uTHViewModel16 = uTHViewModel3;
                                                            uTHViewModel16.transactionListTemp.clear();
                                                            uTHViewModel16.gCEutX();
                                                            r20 = r14;
                                                        }
                                                    }
                                                    r10 = r20;
                                                    Unit unit3 = Unit.INSTANCE;
                                                    r10.dUI84(null);
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                        } else {
                                            CJRCommonNetworkCall.VerticalId verticalId3 = CJRCommonNetworkCall.VerticalId.TPAP_PASSBOOK;
                                            aXWzg4r.L$0 = qLaNltKD;
                                            aXWzg4r.L$1 = r12;
                                            aXWzg4r.L$2 = uTHViewModel;
                                            aXWzg4r.L$3 = jsonObject;
                                            aXWzg4r.Z$0 = z10;
                                            aXWzg4r.Z$1 = z11;
                                            aXWzg4r.label = 6;
                                            objDNE3s = uTHViewModel.dNE3s(verticalId3, jsonObject, aXWzg4r);
                                            r15 = r12;
                                            if (objDNE3s == coroutine_suspended) {
                                                r11 = r12;
                                            } else {
                                                if (((Number) objDNE3s).intValue() <= 0) {
                                                    r16 = r15;
                                                    jsonObject3 = jsonObject;
                                                    uTHViewModel4 = uTHViewModel;
                                                    r20 = r16;
                                                    if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                                        aXWzg4r.L$0 = r16;
                                                        aXWzg4r.L$1 = jsonObject3;
                                                        aXWzg4r.L$2 = uTHViewModel4;
                                                        aXWzg4r.L$3 = null;
                                                        aXWzg4r.L$4 = null;
                                                        aXWzg4r.label = 10;
                                                        AXWzg4r aXWzg4r7 = aXWzg4r;
                                                        objZ4RQA = UTHViewModel.z4RQA(uTHViewModel4, 0, jsonObject3, aXWzg4r7, 1, null);
                                                        r11 = aXWzg4r7;
                                                        if (objZ4RQA != coroutine_suspended) {
                                                            r110 = r16;
                                                            list5 = (List) objZ4RQA;
                                                            aXWzg4r.L$0 = r110;
                                                            aXWzg4r.L$1 = null;
                                                            aXWzg4r.L$2 = null;
                                                            aXWzg4r.label = 11;
                                                            r11 = 0;
                                                            aXWzg4r = this;
                                                            if (UTHViewModel.unpHX(uTHViewModel4, jsonObject3, list5, null, true, false, false, true, this, 52, null) != coroutine_suspended) {
                                                                r10 = r110;
                                                            }
                                                        }
                                                    } else {
                                                        r10 = r20;
                                                    }
                                                    Unit unit4 = Unit.INSTANCE;
                                                    r10.dUI84(null);
                                                    return Unit.INSTANCE;
                                                }
                                                aXWzg4r.L$0 = qLaNltKD;
                                                aXWzg4r.L$1 = r15;
                                                aXWzg4r.L$2 = uTHViewModel;
                                                aXWzg4r.L$3 = jsonObject;
                                                aXWzg4r.Z$0 = z10;
                                                aXWzg4r.Z$1 = z11;
                                                aXWzg4r.label = 7;
                                                objW3z30k2 = uTHViewModel.w3z30k(true, jsonObject, aXWzg4r);
                                                if (objW3z30k2 == coroutine_suspended) {
                                                    r11 = r15;
                                                } else {
                                                    UTHViewModel uTHViewModel17 = uTHViewModel;
                                                    jsonObject4 = jsonObject;
                                                    uTHViewModel5 = uTHViewModel17;
                                                    r17 = r15;
                                                    list3 = (List) objW3z30k2;
                                                    aXWzg4r.L$0 = qLaNltKD;
                                                    aXWzg4r.L$1 = r17;
                                                    aXWzg4r.L$2 = uTHViewModel5;
                                                    aXWzg4r.L$3 = jsonObject4;
                                                    aXWzg4r.L$4 = list3;
                                                    aXWzg4r.Z$0 = z10;
                                                    aXWzg4r.Z$1 = z11;
                                                    aXWzg4r.label = 8;
                                                    r11 = r17;
                                                    if (uTHViewModel5.bHQIPFRl(list3, jsonObject4, aXWzg4r) != coroutine_suspended) {
                                                        r18 = r17;
                                                        z14 = z10;
                                                        uTHViewModel6 = uTHViewModel5;
                                                        list4 = list3;
                                                        qLaNltKD2 = qLaNltKD;
                                                        if (z14) {
                                                            break;
                                                        }
                                                        uTHViewModel4 = uTHViewModel6;
                                                        jsonObject3 = jsonObject4;
                                                        qLaNltKD = qLaNltKD2;
                                                        r16 = r18;
                                                        r20 = r16;
                                                        if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                                            aXWzg4r.L$0 = r16;
                                                            aXWzg4r.L$1 = jsonObject3;
                                                            aXWzg4r.L$2 = uTHViewModel4;
                                                            aXWzg4r.L$3 = null;
                                                            aXWzg4r.L$4 = null;
                                                            aXWzg4r.label = 10;
                                                            AXWzg4r aXWzg4r8 = aXWzg4r;
                                                            objZ4RQA = UTHViewModel.z4RQA(uTHViewModel4, 0, jsonObject3, aXWzg4r8, 1, null);
                                                            r11 = aXWzg4r8;
                                                            if (objZ4RQA != coroutine_suspended) {
                                                                r110 = r16;
                                                                list5 = (List) objZ4RQA;
                                                                aXWzg4r.L$0 = r110;
                                                                aXWzg4r.L$1 = null;
                                                                aXWzg4r.L$2 = null;
                                                                aXWzg4r.label = 11;
                                                                r11 = 0;
                                                                aXWzg4r = this;
                                                                if (UTHViewModel.unpHX(uTHViewModel4, jsonObject3, list5, null, true, false, false, true, this, 52, null) != coroutine_suspended) {
                                                                    r10 = r110;
                                                                }
                                                            }
                                                        } else {
                                                            r10 = r20;
                                                        }
                                                        Unit unit5 = Unit.INSTANCE;
                                                        r10.dUI84(null);
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                            }
                                        }
                                        return coroutine_suspended;
                                    case 3:
                                        z11 = aXWzg4r.Z$1;
                                        boolean z20 = aXWzg4r.Z$0;
                                        JsonObject jsonObject7 = (JsonObject) aXWzg4r.L$3;
                                        UTHViewModel uTHViewModel18 = (UTHViewModel) aXWzg4r.L$2;
                                        p349lb.MY3jR mY3jR4 = (p349lb.MY3jR) aXWzg4r.L$1;
                                        qLaNltKD = (kotlinx.coroutines.QLaNltKD) aXWzg4r.L$0;
                                        ResultKt.throwOnFailure(obj);
                                        z10 = z20;
                                        r13 = mY3jR4;
                                        jsonObject2 = jsonObject7;
                                        uTHViewModel2 = uTHViewModel18;
                                        objW3z30k = obj;
                                        list = (List) objW3z30k;
                                        aXWzg4r.L$0 = qLaNltKD;
                                        aXWzg4r.L$1 = r13;
                                        aXWzg4r.L$2 = uTHViewModel2;
                                        aXWzg4r.L$3 = jsonObject2;
                                        aXWzg4r.L$4 = list;
                                        aXWzg4r.Z$0 = z10;
                                        aXWzg4r.Z$1 = z11;
                                        aXWzg4r.label = 4;
                                        r11 = r13;
                                        if (uTHViewModel2.bHQIPFRl(list, jsonObject2, aXWzg4r) != coroutine_suspended) {
                                            r14 = r13;
                                            z12 = z10;
                                            uTHViewModel3 = uTHViewModel2;
                                            list2 = list;
                                            r20 = r14;
                                            if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                                if (z12) {
                                                    p263ii.AAnYcst.aXYSYCVY(p263ii.AAnYcst.eszJ2B0a, p263ii.MY3jR.FIRST_LISTING_FETCH, false, uTHViewModel3.getUthSourceScreen().name(), null, 10, null);
                                                    net.one97.paytm.passbook.AAnYcst.aXYSYCVY().deleteUthCacheData(true);
                                                    List list10 = list2;
                                                    z13 = !(list10 != null || list10.isEmpty());
                                                    aXWzg4r.L$0 = r14;
                                                    aXWzg4r.L$1 = null;
                                                    aXWzg4r.L$2 = null;
                                                    aXWzg4r.L$3 = null;
                                                    aXWzg4r.L$4 = null;
                                                    aXWzg4r.label = 5;
                                                    r11 = 1;
                                                    r20 = r14;
                                                    if (UTHViewModel.jjhZYMmG(uTHViewModel3, jsonObject2, z11, true, z13, 0, aXWzg4r, 16, null) == coroutine_suspended) {
                                                    }
                                                } else {
                                                    UTHViewModel uTHViewModel19 = uTHViewModel3;
                                                    uTHViewModel19.transactionListTemp.clear();
                                                    uTHViewModel19.gCEutX();
                                                    r20 = r14;
                                                }
                                            }
                                            r10 = r20;
                                            Unit unit6 = Unit.INSTANCE;
                                            r10.dUI84(null);
                                            return Unit.INSTANCE;
                                        }
                                        return coroutine_suspended;
                                    case 4:
                                        z11 = aXWzg4r.Z$1;
                                        z12 = aXWzg4r.Z$0;
                                        list2 = (List) aXWzg4r.L$4;
                                        jsonObject2 = (JsonObject) aXWzg4r.L$3;
                                        uTHViewModel3 = (UTHViewModel) aXWzg4r.L$2;
                                        p349lb.MY3jR mY3jR5 = (p349lb.MY3jR) aXWzg4r.L$1;
                                        kotlinx.coroutines.QLaNltKD qLaNltKD5 = (kotlinx.coroutines.QLaNltKD) aXWzg4r.L$0;
                                        ResultKt.throwOnFailure(obj);
                                        r14 = mY3jR5;
                                        qLaNltKD = qLaNltKD5;
                                        r20 = r14;
                                        if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                            if (z12) {
                                                p263ii.AAnYcst.aXYSYCVY(p263ii.AAnYcst.eszJ2B0a, p263ii.MY3jR.FIRST_LISTING_FETCH, false, uTHViewModel3.getUthSourceScreen().name(), null, 10, null);
                                                net.one97.paytm.passbook.AAnYcst.aXYSYCVY().deleteUthCacheData(true);
                                                List list11 = list2;
                                                z13 = !(list11 != null || list11.isEmpty());
                                                aXWzg4r.L$0 = r14;
                                                aXWzg4r.L$1 = null;
                                                aXWzg4r.L$2 = null;
                                                aXWzg4r.L$3 = null;
                                                aXWzg4r.L$4 = null;
                                                aXWzg4r.label = 5;
                                                r11 = 1;
                                                r20 = r14;
                                                if (UTHViewModel.jjhZYMmG(uTHViewModel3, jsonObject2, z11, true, z13, 0, aXWzg4r, 16, null) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            } else {
                                                UTHViewModel uTHViewModel110 = uTHViewModel3;
                                                uTHViewModel110.transactionListTemp.clear();
                                                uTHViewModel110.gCEutX();
                                                r20 = r14;
                                            }
                                        }
                                        r10 = r20;
                                        Unit unit7 = Unit.INSTANCE;
                                        r10.dUI84(null);
                                        return Unit.INSTANCE;
                                    case 5:
                                        r10 = (p349lb.MY3jR) aXWzg4r.L$0;
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            r10 = r10;
                                            Unit unit8 = Unit.INSTANCE;
                                            r10.dUI84(null);
                                            return Unit.INSTANCE;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            r10.dUI84(null);
                                            throw th;
                                        }
                                    case 6:
                                        z11 = aXWzg4r.Z$1;
                                        boolean z21 = aXWzg4r.Z$0;
                                        jsonObject = (JsonObject) aXWzg4r.L$3;
                                        uTHViewModel = (UTHViewModel) aXWzg4r.L$2;
                                        p349lb.MY3jR mY3jR6 = (p349lb.MY3jR) aXWzg4r.L$1;
                                        qLaNltKD = (kotlinx.coroutines.QLaNltKD) aXWzg4r.L$0;
                                        ResultKt.throwOnFailure(obj);
                                        z10 = z21;
                                        r15 = mY3jR6;
                                        objDNE3s = obj;
                                        if (((Number) objDNE3s).intValue() <= 0) {
                                            r16 = r15;
                                            jsonObject3 = jsonObject;
                                            uTHViewModel4 = uTHViewModel;
                                            r20 = r16;
                                            if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                                aXWzg4r.L$0 = r16;
                                                aXWzg4r.L$1 = jsonObject3;
                                                aXWzg4r.L$2 = uTHViewModel4;
                                                aXWzg4r.L$3 = null;
                                                aXWzg4r.L$4 = null;
                                                aXWzg4r.label = 10;
                                                AXWzg4r aXWzg4r9 = aXWzg4r;
                                                objZ4RQA = UTHViewModel.z4RQA(uTHViewModel4, 0, jsonObject3, aXWzg4r9, 1, null);
                                                r11 = aXWzg4r9;
                                                if (objZ4RQA != coroutine_suspended) {
                                                    r110 = r16;
                                                    list5 = (List) objZ4RQA;
                                                    aXWzg4r.L$0 = r110;
                                                    aXWzg4r.L$1 = null;
                                                    aXWzg4r.L$2 = null;
                                                    aXWzg4r.label = 11;
                                                    r11 = 0;
                                                    aXWzg4r = this;
                                                    if (UTHViewModel.unpHX(uTHViewModel4, jsonObject3, list5, null, true, false, false, true, this, 52, null) != coroutine_suspended) {
                                                        r10 = r110;
                                                    }
                                                }
                                            } else {
                                                r10 = r20;
                                            }
                                            Unit unit9 = Unit.INSTANCE;
                                            r10.dUI84(null);
                                            return Unit.INSTANCE;
                                        }
                                        aXWzg4r.L$0 = qLaNltKD;
                                        aXWzg4r.L$1 = r15;
                                        aXWzg4r.L$2 = uTHViewModel;
                                        aXWzg4r.L$3 = jsonObject;
                                        aXWzg4r.Z$0 = z10;
                                        aXWzg4r.Z$1 = z11;
                                        aXWzg4r.label = 7;
                                        objW3z30k2 = uTHViewModel.w3z30k(true, jsonObject, aXWzg4r);
                                        if (objW3z30k2 == coroutine_suspended) {
                                            r11 = r15;
                                        } else {
                                            UTHViewModel uTHViewModel111 = uTHViewModel;
                                            jsonObject4 = jsonObject;
                                            uTHViewModel5 = uTHViewModel111;
                                            r17 = r15;
                                            list3 = (List) objW3z30k2;
                                            aXWzg4r.L$0 = qLaNltKD;
                                            aXWzg4r.L$1 = r17;
                                            aXWzg4r.L$2 = uTHViewModel5;
                                            aXWzg4r.L$3 = jsonObject4;
                                            aXWzg4r.L$4 = list3;
                                            aXWzg4r.Z$0 = z10;
                                            aXWzg4r.Z$1 = z11;
                                            aXWzg4r.label = 8;
                                            r11 = r17;
                                            if (uTHViewModel5.bHQIPFRl(list3, jsonObject4, aXWzg4r) != coroutine_suspended) {
                                                r18 = r17;
                                                z14 = z10;
                                                uTHViewModel6 = uTHViewModel5;
                                                list4 = list3;
                                                qLaNltKD2 = qLaNltKD;
                                                if (z14) {
                                                    break;
                                                }
                                                uTHViewModel4 = uTHViewModel6;
                                                jsonObject3 = jsonObject4;
                                                qLaNltKD = qLaNltKD2;
                                                r16 = r18;
                                                r20 = r16;
                                                if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                                    aXWzg4r.L$0 = r16;
                                                    aXWzg4r.L$1 = jsonObject3;
                                                    aXWzg4r.L$2 = uTHViewModel4;
                                                    aXWzg4r.L$3 = null;
                                                    aXWzg4r.L$4 = null;
                                                    aXWzg4r.label = 10;
                                                    AXWzg4r aXWzg4r10 = aXWzg4r;
                                                    objZ4RQA = UTHViewModel.z4RQA(uTHViewModel4, 0, jsonObject3, aXWzg4r10, 1, null);
                                                    r11 = aXWzg4r10;
                                                    if (objZ4RQA != coroutine_suspended) {
                                                        r110 = r16;
                                                        list5 = (List) objZ4RQA;
                                                        aXWzg4r.L$0 = r110;
                                                        aXWzg4r.L$1 = null;
                                                        aXWzg4r.L$2 = null;
                                                        aXWzg4r.label = 11;
                                                        r11 = 0;
                                                        aXWzg4r = this;
                                                        if (UTHViewModel.unpHX(uTHViewModel4, jsonObject3, list5, null, true, false, false, true, this, 52, null) != coroutine_suspended) {
                                                            r10 = r110;
                                                        }
                                                    }
                                                } else {
                                                    r10 = r20;
                                                }
                                                Unit unit10 = Unit.INSTANCE;
                                                r10.dUI84(null);
                                                return Unit.INSTANCE;
                                            }
                                        }
                                        return coroutine_suspended;
                                    case 7:
                                        z11 = aXWzg4r.Z$1;
                                        boolean z22 = aXWzg4r.Z$0;
                                        JsonObject jsonObject8 = (JsonObject) aXWzg4r.L$3;
                                        UTHViewModel uTHViewModel20 = (UTHViewModel) aXWzg4r.L$2;
                                        p349lb.MY3jR mY3jR7 = (p349lb.MY3jR) aXWzg4r.L$1;
                                        qLaNltKD = (kotlinx.coroutines.QLaNltKD) aXWzg4r.L$0;
                                        ResultKt.throwOnFailure(obj);
                                        z10 = z22;
                                        r17 = mY3jR7;
                                        jsonObject4 = jsonObject8;
                                        uTHViewModel5 = uTHViewModel20;
                                        objW3z30k2 = obj;
                                        list3 = (List) objW3z30k2;
                                        aXWzg4r.L$0 = qLaNltKD;
                                        aXWzg4r.L$1 = r17;
                                        aXWzg4r.L$2 = uTHViewModel5;
                                        aXWzg4r.L$3 = jsonObject4;
                                        aXWzg4r.L$4 = list3;
                                        aXWzg4r.Z$0 = z10;
                                        aXWzg4r.Z$1 = z11;
                                        aXWzg4r.label = 8;
                                        r11 = r17;
                                        if (uTHViewModel5.bHQIPFRl(list3, jsonObject4, aXWzg4r) != coroutine_suspended) {
                                            r18 = r17;
                                            z14 = z10;
                                            uTHViewModel6 = uTHViewModel5;
                                            list4 = list3;
                                            qLaNltKD2 = qLaNltKD;
                                            if (z14) {
                                                break;
                                            }
                                            uTHViewModel4 = uTHViewModel6;
                                            jsonObject3 = jsonObject4;
                                            qLaNltKD = qLaNltKD2;
                                            r16 = r18;
                                            r20 = r16;
                                            if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                                aXWzg4r.L$0 = r16;
                                                aXWzg4r.L$1 = jsonObject3;
                                                aXWzg4r.L$2 = uTHViewModel4;
                                                aXWzg4r.L$3 = null;
                                                aXWzg4r.L$4 = null;
                                                aXWzg4r.label = 10;
                                                AXWzg4r aXWzg4r11 = aXWzg4r;
                                                objZ4RQA = UTHViewModel.z4RQA(uTHViewModel4, 0, jsonObject3, aXWzg4r11, 1, null);
                                                r11 = aXWzg4r11;
                                                if (objZ4RQA != coroutine_suspended) {
                                                    r110 = r16;
                                                    list5 = (List) objZ4RQA;
                                                    aXWzg4r.L$0 = r110;
                                                    aXWzg4r.L$1 = null;
                                                    aXWzg4r.L$2 = null;
                                                    aXWzg4r.label = 11;
                                                    r11 = 0;
                                                    aXWzg4r = this;
                                                    if (UTHViewModel.unpHX(uTHViewModel4, jsonObject3, list5, null, true, false, false, true, this, 52, null) != coroutine_suspended) {
                                                        r10 = r110;
                                                    }
                                                }
                                            } else {
                                                r10 = r20;
                                            }
                                            Unit unit11 = Unit.INSTANCE;
                                            r10.dUI84(null);
                                            return Unit.INSTANCE;
                                        }
                                        return coroutine_suspended;
                                    case 8:
                                        z11 = aXWzg4r.Z$1;
                                        z14 = aXWzg4r.Z$0;
                                        list4 = (List) aXWzg4r.L$4;
                                        jsonObject4 = (JsonObject) aXWzg4r.L$3;
                                        uTHViewModel6 = (UTHViewModel) aXWzg4r.L$2;
                                        p349lb.MY3jR mY3jR8 = (p349lb.MY3jR) aXWzg4r.L$1;
                                        kotlinx.coroutines.QLaNltKD qLaNltKD6 = (kotlinx.coroutines.QLaNltKD) aXWzg4r.L$0;
                                        ResultKt.throwOnFailure(obj);
                                        qLaNltKD2 = qLaNltKD6;
                                        r18 = mY3jR8;
                                        if (z14) {
                                            break;
                                        }
                                        uTHViewModel4 = uTHViewModel6;
                                        jsonObject3 = jsonObject4;
                                        qLaNltKD = qLaNltKD2;
                                        r16 = r18;
                                        r20 = r16;
                                        if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                            aXWzg4r.L$0 = r16;
                                            aXWzg4r.L$1 = jsonObject3;
                                            aXWzg4r.L$2 = uTHViewModel4;
                                            aXWzg4r.L$3 = null;
                                            aXWzg4r.L$4 = null;
                                            aXWzg4r.label = 10;
                                            AXWzg4r aXWzg4r12 = aXWzg4r;
                                            objZ4RQA = UTHViewModel.z4RQA(uTHViewModel4, 0, jsonObject3, aXWzg4r12, 1, null);
                                            r11 = aXWzg4r12;
                                            if (objZ4RQA != coroutine_suspended) {
                                                r110 = r16;
                                                list5 = (List) objZ4RQA;
                                                aXWzg4r.L$0 = r110;
                                                aXWzg4r.L$1 = null;
                                                aXWzg4r.L$2 = null;
                                                aXWzg4r.label = 11;
                                                r11 = 0;
                                                aXWzg4r = this;
                                                if (UTHViewModel.unpHX(uTHViewModel4, jsonObject3, list5, null, true, false, false, true, this, 52, null) != coroutine_suspended) {
                                                    r10 = r110;
                                                }
                                            }
                                            return coroutine_suspended;
                                        }
                                        r10 = r20;
                                        Unit unit12 = Unit.INSTANCE;
                                        r10.dUI84(null);
                                        return Unit.INSTANCE;
                                    case 9:
                                        jsonObject5 = (JsonObject) aXWzg4r.L$3;
                                        uTHViewModel7 = (UTHViewModel) aXWzg4r.L$2;
                                        p349lb.MY3jR mY3jR9 = (p349lb.MY3jR) aXWzg4r.L$1;
                                        qLaNltKD3 = (kotlinx.coroutines.QLaNltKD) aXWzg4r.L$0;
                                        ResultKt.throwOnFailure(obj);
                                        r19 = mY3jR9;
                                        r16 = r19;
                                        qLaNltKD = qLaNltKD3;
                                        jsonObject3 = jsonObject5;
                                        uTHViewModel4 = uTHViewModel7;
                                        r20 = r16;
                                        if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                            aXWzg4r.L$0 = r16;
                                            aXWzg4r.L$1 = jsonObject3;
                                            aXWzg4r.L$2 = uTHViewModel4;
                                            aXWzg4r.L$3 = null;
                                            aXWzg4r.L$4 = null;
                                            aXWzg4r.label = 10;
                                            AXWzg4r aXWzg4r13 = aXWzg4r;
                                            objZ4RQA = UTHViewModel.z4RQA(uTHViewModel4, 0, jsonObject3, aXWzg4r13, 1, null);
                                            r11 = aXWzg4r13;
                                            if (objZ4RQA != coroutine_suspended) {
                                                r110 = r16;
                                                list5 = (List) objZ4RQA;
                                                aXWzg4r.L$0 = r110;
                                                aXWzg4r.L$1 = null;
                                                aXWzg4r.L$2 = null;
                                                aXWzg4r.label = 11;
                                                r11 = 0;
                                                aXWzg4r = this;
                                                if (UTHViewModel.unpHX(uTHViewModel4, jsonObject3, list5, null, true, false, false, true, this, 52, null) != coroutine_suspended) {
                                                    r10 = r110;
                                                }
                                            }
                                            return coroutine_suspended;
                                        }
                                        r10 = r20;
                                        Unit unit13 = Unit.INSTANCE;
                                        r10.dUI84(null);
                                        return Unit.INSTANCE;
                                    case 10:
                                        uTHViewModel4 = (UTHViewModel) aXWzg4r.L$2;
                                        JsonObject jsonObject9 = (JsonObject) aXWzg4r.L$1;
                                        p349lb.MY3jR mY3jR10 = (p349lb.MY3jR) aXWzg4r.L$0;
                                        ResultKt.throwOnFailure(obj);
                                        r110 = mY3jR10;
                                        jsonObject3 = jsonObject9;
                                        objZ4RQA = obj;
                                        list5 = (List) objZ4RQA;
                                        aXWzg4r.L$0 = r110;
                                        aXWzg4r.L$1 = null;
                                        aXWzg4r.L$2 = null;
                                        aXWzg4r.label = 11;
                                        r11 = 0;
                                        aXWzg4r = this;
                                        if (UTHViewModel.unpHX(uTHViewModel4, jsonObject3, list5, null, true, false, false, true, this, 52, null) != coroutine_suspended) {
                                            r10 = r110;
                                            Unit unit14 = Unit.INSTANCE;
                                            r10.dUI84(null);
                                            return Unit.INSTANCE;
                                        }
                                        return coroutine_suspended;
                                    case 11:
                                        r10 = (p349lb.MY3jR) aXWzg4r.L$0;
                                        ResultKt.throwOnFailure(obj);
                                        r10 = r10;
                                        Unit unit15 = Unit.INSTANCE;
                                        r10.dUI84(null);
                                        return Unit.INSTANCE;
                                    default:
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } catch (Exception unused) {
                            } finally {
                                aXWzg4r.this$0.jobFetchTransactionData = null;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            r10 = 1;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    r10 = obj2;
                }
            } catch (Throwable th10) {
                th = th10;
                r10 = obj3;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AXWzg4r) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AfGFIA extends SuspendLambda implements Function2 {
        final /* synthetic */ long $fromUpdatedDate;
        final /* synthetic */ Long $lastUpdatedTime;
        int label;
        final /* synthetic */ UTHViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AfGFIA(Long l10, UTHViewModel uTHViewModel, long j10, Continuation<? super AfGFIA> continuation) {
            super(2, continuation);
            this.$lastUpdatedTime = l10;
            this.this$0 = uTHViewModel;
            this.$fromUpdatedDate = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AfGFIA(this.$lastUpdatedTime, this.this$0, this.$fromUpdatedDate, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x003c  */
        /* JADX WARN: Code duplicated, block: B:19:0x0041  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer num;
            int iIntValue;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Long l10 = this.$lastUpdatedTime;
                if (l10 != null) {
                    UTHViewModel uTHViewModel = this.this$0;
                    long j10 = this.$fromUpdatedDate;
                    long jLongValue = l10.longValue();
                    net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = uTHViewModel.uthListingCacheRules;
                    if (aAnYcst != null) {
                        this.label = 1;
                        obj = aAnYcst.d3penA(j10, jLongValue, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = 0;
                }
                return Boxing.boxInt(iIntValue);
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            num = (Integer) obj;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            return Boxing.boxInt(iIntValue);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((AfGFIA) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AliKj1I extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AliKj1I(Continuation<? super AliKj1I> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.sRtu3PUY(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class B7egvu extends SuspendLambda implements Function2 {
        int label;

        public B7egvu(Continuation<? super B7egvu> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new B7egvu(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Long doneAnimationDuration = UTHViewModel.this.gW1Jxr().getDoneAnimationDuration();
                long jLongValue = doneAnimationDuration != null ? doneAnimationDuration.longValue() : 0L;
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(jLongValue, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            UTHViewModel.this.fhuc3(Mg.JQAVH.IDLE);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((B7egvu) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class BgOcqi extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $closeBttmSheet;
        final /* synthetic */ Function0<Unit> $dragToHide;
        final /* synthetic */ PaymentHistoryTransactionItems $item;
        final /* synthetic */ Mg.U080F $uthBaseModel;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        final /* synthetic */ UTHViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BgOcqi(PaymentHistoryTransactionItems paymentHistoryTransactionItems, UTHViewModel uTHViewModel, Function0<Unit> function0, Function0<Unit> function1, Mg.U080F u080f, Continuation<? super BgOcqi> continuation) {
            super(2, continuation);
            this.$item = paymentHistoryTransactionItems;
            this.this$0 = uTHViewModel;
            this.$closeBttmSheet = function0;
            this.$dragToHide = function1;
            this.$uthBaseModel = u080f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$3$lambda$2$lambda$1(PaymentHistoryTransactionItems paymentHistoryTransactionItems, PaymentHistoryTransactionItems paymentHistoryTransactionItems2) {
            return Intrinsics.areEqual(paymentHistoryTransactionItems2, paymentHistoryTransactionItems);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            BgOcqi bgOcqi = new BgOcqi(this.$item, this.this$0, this.$closeBttmSheet, this.$dragToHide, this.$uthBaseModel, continuation);
            bgOcqi.L$0 = obj;
            return bgOcqi;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            HideUnHideResponse hideUnHideResponse;
            String status;
            final PaymentHistoryTransactionItems paymentHistoryTransactionItems;
            UTHViewModel uTHViewModel;
            Function0<Unit> function0;
            p349lb.MY3jR mY3jR;
            Mg.U080F u080f;
            Function0<Unit> function1;
            Ref.IntRef intRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                    Long txnDate = this.$item.getTxnDate();
                    String txnId = this.$item.getTxnId();
                    String streamSource = this.$item.getStreamSource();
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("txnId", txnId);
                    jsonObject.addProperty("txnDate", txnDate);
                    jsonObject.addProperty(TxnTagBottomSheetV3.STREAM_SOURCE, streamSource);
                    jsonObject.addProperty("action", "HIDE");
                    net.one97.paytm.passbook.hideunhidetxn.domain.usecase.MY3jR mY3jRZPJpxWz = this.this$0.paymentHistoryUseCaseCollection.zPJpxWz();
                    String strUTIfLNK0 = net.one97.paytm.passbook.utility.NUIvmoc.uTIfLNK0(this.this$0.getApplication());
                    String str = "";
                    if (strUTIfLNK0 == null) {
                        strUTIfLNK0 = "";
                    }
                    String strQ1ORKN = net.one97.paytm.passbook.utility.NUIvmoc.q1ORKN(this.this$0.getApplication());
                    if (strQ1ORKN != null) {
                        str = strQ1ORKN;
                    }
                    this.L$0 = qLaNltKD;
                    this.label = 1;
                    obj = mY3jRZPJpxWz.eszJ2B0a(jsonObject, str, strUTIfLNK0, this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mY3jR = (p349lb.MY3jR) this.L$7;
                    intRef = (Ref.IntRef) this.L$6;
                    u080f = (Mg.U080F) this.L$5;
                    function1 = (Function0) this.L$4;
                    function0 = (Function0) this.L$3;
                    uTHViewModel = (UTHViewModel) this.L$2;
                    paymentHistoryTransactionItems = (PaymentHistoryTransactionItems) this.L$1;
                    hideUnHideResponse = (HideUnHideResponse) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                try {
                    intRef.element = uTHViewModel.transactionListTemp.indexOf(u080f);
                    uTHViewModel.transactionListTemp.remove(u080f);
                    CollectionsKt.removeAll((List) uTHViewModel.transactionHistoryItems, new Function1() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.O5Z56VT6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(UTHViewModel.BgOcqi.invokeSuspend$lambda$3$lambda$2$lambda$1(paymentHistoryTransactionItems, (PaymentHistoryTransactionItems) obj2));
                        }
                    });
                    uTHViewModel.mMP995(intRef.element);
                    Unit unit = Unit.INSTANCE;
                    mY3jR.dUI84(null);
                    uTHViewModel._responseLiveDataHideUnHide.postValue(new Gh.AAnYcst.C0061AAnYcst(hideUnHideResponse, function0, function1));
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    mY3jR.dUI84(null);
                    throw th2;
                }
                p597th.AAnYcst aAnYcst = (p597th.AAnYcst) obj;
                if (aAnYcst.eLbhX59K() == p597th.XbU7b.SUCCESS) {
                    hideUnHideResponse = (HideUnHideResponse) aAnYcst.eszJ2B0a();
                    if (hideUnHideResponse != null && (status = hideUnHideResponse.getStatus()) != null) {
                        paymentHistoryTransactionItems = this.$item;
                        uTHViewModel = this.this$0;
                        function0 = this.$closeBttmSheet;
                        Function0<Unit> function2 = this.$dragToHide;
                        Mg.U080F u080f2 = this.$uthBaseModel;
                        if (StringsKt.equals(status, "success", true)) {
                            uTHViewModel.qg4zObi(paymentHistoryTransactionItems.getSourceTxnId(), true);
                            Ref.IntRef intRef2 = new Ref.IntRef();
                            p349lb.MY3jR mY3jR2 = uTHViewModel.mutexTxnListUpdate;
                            this.L$0 = hideUnHideResponse;
                            this.L$1 = paymentHistoryTransactionItems;
                            this.L$2 = uTHViewModel;
                            this.L$3 = function0;
                            this.L$4 = function2;
                            this.L$5 = u080f2;
                            this.L$6 = intRef2;
                            this.L$7 = mY3jR2;
                            this.label = 2;
                            if (mY3jR2.osx7Pl0E(null, this) != coroutine_suspended) {
                                mY3jR = mY3jR2;
                                u080f = u080f2;
                                function1 = function2;
                                intRef = intRef2;
                                intRef.element = uTHViewModel.transactionListTemp.indexOf(u080f);
                                uTHViewModel.transactionListTemp.remove(u080f);
                                CollectionsKt.removeAll((List) uTHViewModel.transactionHistoryItems, new Function1() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.O5Z56VT6
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return Boolean.valueOf(UTHViewModel.BgOcqi.invokeSuspend$lambda$3$lambda$2$lambda$1(paymentHistoryTransactionItems, (PaymentHistoryTransactionItems) obj2));
                                    }
                                });
                                uTHViewModel.mMP995(intRef.element);
                                Unit unit2 = Unit.INSTANCE;
                                mY3jR.dUI84(null);
                                uTHViewModel._responseLiveDataHideUnHide.postValue(new Gh.AAnYcst.C0061AAnYcst(hideUnHideResponse, function0, function1));
                            }
                            return coroutine_suspended;
                        }
                        uTHViewModel._responseLiveDataHideUnHide.postValue(new Gh.AAnYcst.MY3jR(Gh.MY3jR.AAnYcst.eszJ2B0a, hideUnHideResponse, function0, function2));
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((BgOcqi) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.i79wcYC(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class CWlPQz9u extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public CWlPQz9u(Continuation<? super CWlPQz9u> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.tsE7SX(null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class CuakH3s9 extends SuspendLambda implements Function2 {
        int label;

        public CuakH3s9(Continuation<? super CuakH3s9> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new CuakH3s9(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            UTHViewModel uTHViewModel = UTHViewModel.this;
            uTHViewModel.fhuc3(uTHViewModel.vZVj6pRS() ? Mg.JQAVH.FAILED_WITH_RETRY : Mg.JQAVH.FAILED);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((CuakH3s9) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class D4KLUvX extends SuspendLambda implements Function2 {
        int label;

        public D4KLUvX(Continuation<? super D4KLUvX> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new D4KLUvX(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0037  */
        /* JADX WARN: Code duplicated, block: B:20:0x0048  */
        /* JADX WARN: Code duplicated, block: B:22:0x0051  */
        /* JADX WARN: Code duplicated, block: B:23:0x0056  */
        /* JADX WARN: Code duplicated, block: B:26:0x005a  */
        /* JADX WARN: Code duplicated, block: B:28:0x0060  */
        /* JADX WARN: Code duplicated, block: B:29:0x0065  */
        /* JADX WARN: Code duplicated, block: B:31:0x0068  */
        /* JADX WARN: Code duplicated, block: B:36:0x0077  */
        /* JADX WARN: Code duplicated, block: B:41:0x006b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x0042 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0081, code lost:
        
            if (r9.emit(r1, r8) == r0) goto L38;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r9)
                goto L84
            L13:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1b:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L33
            L1f:
                kotlin.ResultKt.throwOnFailure(r9)
                net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel r9 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.this
                net.one97.paytm.passbook.caching.db.uthListing.AAnYcst r9 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.zqwV0(r9)
                if (r9 == 0) goto L84
                r8.label = r3
                java.lang.Object r9 = r9.egsKh(r8)
                if (r9 != r0) goto L33
                goto L83
            L33:
                java.util.List r9 = (java.util.List) r9
                if (r9 == 0) goto L84
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.Iterator r9 = r9.iterator()
            L42:
                boolean r4 = r9.hasNext()
                if (r4 == 0) goto L6f
                java.lang.Object r4 = r9.next()
                r5 = r4
                net.one97.paytm.passbook.beans.uth.IdentifierCount r5 = (net.one97.paytm.passbook.beans.uth.IdentifierCount) r5
                if (r5 == 0) goto L56
                java.lang.String r6 = r5.getIdentifier()
                goto L57
            L56:
                r6 = 0
            L57:
                r7 = 0
                if (r6 == 0) goto L69
                java.lang.Integer r5 = r5.getCount()
                if (r5 == 0) goto L65
                int r5 = r5.intValue()
                goto L66
            L65:
                r5 = r7
            L66:
                if (r5 <= 0) goto L69
                r7 = r3
            L69:
                if (r7 == 0) goto L42
                r1.add(r4)
                goto L42
            L6f:
                net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel r9 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.this
                java.lang.String r1 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.xaBTL6e(r9, r1)
                if (r1 == 0) goto L84
                kotlinx.coroutines.flow.ItX6BnZf r9 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.ahxwvx7(r9)
                r8.label = r2
                java.lang.Object r9 = r9.emit(r1, r8)
                if (r9 != r0) goto L84
            L83:
                return r0
            L84:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.D4KLUvX.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((D4KLUvX) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Db8eU7XV extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public Db8eU7XV(Continuation<? super Db8eU7XV> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.xcLzV(false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class DrXCNOo9 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $onRemoved;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DrXCNOo9(Function0<Unit> function0, Continuation<? super DrXCNOo9> continuation) {
            super(2, continuation);
            this.$onRemoved = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new DrXCNOo9(this.$onRemoved, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p349lb.MY3jR mY3jR;
            UTHViewModel uTHViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                mY3jR = UTHViewModel.this.mutexTxnListUpdate;
                UTHViewModel uTHViewModel2 = UTHViewModel.this;
                this.L$0 = mY3jR;
                this.L$1 = uTHViewModel2;
                this.label = 1;
                if (mY3jR.osx7Pl0E(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                uTHViewModel = uTHViewModel2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                uTHViewModel = (UTHViewModel) this.L$1;
                mY3jR = (p349lb.MY3jR) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                uTHViewModel.transactionHistoryItems.clear();
                uTHViewModel.txnHeaderDate = "";
                Iterator it2 = uTHViewModel.transactionListTemp.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Mg.U080F u080f = (Mg.U080F) it2.next();
                    if (u080f.zDWsfFRp() == 0 || u080f.zDWsfFRp() == 1) {
                        uTHViewModel.transactionListTemp.remove(u080f);
                    }
                }
                Unit unit = Unit.INSTANCE;
                mY3jR.dUI84(null);
                Function0<Unit> function0 = this.$onRemoved;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                mY3jR.dUI84(null);
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((DrXCNOo9) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ECK8f extends SuspendLambda implements Function2 {
        final /* synthetic */ PaymentHistoryResponse $response;
        int label;
        final /* synthetic */ UTHViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ECK8f(PaymentHistoryResponse paymentHistoryResponse, UTHViewModel uTHViewModel, Continuation<? super ECK8f> continuation) {
            super(2, continuation);
            this.$response = paymentHistoryResponse;
            this.this$0 = uTHViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new ECK8f(this.$response, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0073  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList<PaymentHistoryTransactionItems> txns = this.$response.getTxns();
                if (txns != null) {
                    UTHViewModel uTHViewModel = this.this$0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<PaymentHistoryTransactionItems> it2 = txns.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        PaymentHistoryTransactionItems next = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        PaymentHistoryTransactionItems paymentHistoryTransactionItems = next;
                        arrayList.add(Zg.AAnYcst.eszJ2B0a.eszJ2B0a(paymentHistoryTransactionItems));
                        arrayList2.addAll(Zg.MY3jR.eszJ2B0a.eszJ2B0a(paymentHistoryTransactionItems));
                    }
                    net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = uTHViewModel.uthListingCacheRules;
                    if (aAnYcst != null) {
                        this.label = 1;
                        obj = aAnYcst.sgXstV(arrayList, arrayList2, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        list = null;
                    }
                    if (list != null) {
                        return Boxing.boxInt(list.size());
                    }
                }
                return null;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            list = (List) obj;
            if (list != null) {
                return Boxing.boxInt(list.size());
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((ECK8f) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class EY5bX extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public EY5bX(Continuation<? super EY5bX> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.nhkrxQ(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class FsJiNjAN extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $filterSnapshot;
        final /* synthetic */ boolean $isCacheDataAvailable;
        final /* synthetic */ boolean $isPulledToRefresh;
        final /* synthetic */ boolean $isWithCache;
        final /* synthetic */ int $refreshDelay;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        boolean Z$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FsJiNjAN(JsonObject jsonObject, boolean z10, int i10, boolean z11, boolean z12, Continuation<? super FsJiNjAN> continuation) {
            super(2, continuation);
            this.$filterSnapshot = jsonObject;
            this.$isPulledToRefresh = z10;
            this.$refreshDelay = i10;
            this.$isWithCache = z11;
            this.$isCacheDataAvailable = z12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            FsJiNjAN fsJiNjAN = UTHViewModel.this.new FsJiNjAN(this.$filterSnapshot, this.$isPulledToRefresh, this.$refreshDelay, this.$isWithCache, this.$isCacheDataAvailable, continuation);
            fsJiNjAN.L$0 = obj;
            return fsJiNjAN;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0086 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x0088 A[Catch: all -> 0x001c, Exception -> 0x00c8, TryCatch #2 {Exception -> 0x00c8, all -> 0x001c, blocks: (B:8:0x0017, B:16:0x003c, B:25:0x007e, B:28:0x0088, B:31:0x0097, B:19:0x004c, B:21:0x0058, B:34:0x00a6, B:36:0x00ae), top: B:43:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:30:0x0096  */
        /* JADX WARN: Code duplicated, block: B:31:0x0097 A[Catch: all -> 0x001c, Exception -> 0x00c8, TryCatch #2 {Exception -> 0x00c8, all -> 0x001c, blocks: (B:8:0x0017, B:16:0x003c, B:25:0x007e, B:28:0x0088, B:31:0x0097, B:19:0x004c, B:21:0x0058, B:34:0x00a6, B:36:0x00ae), top: B:43:0x000b }] */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a3, code lost:
        
            if (r4.vzUOf(r2, r0, r3, r14) == r6) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 215
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.FsJiNjAN.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((FsJiNjAN) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class FtRxP0tp extends FunctionReferenceImpl implements Function1 {
        public FtRxP0tp(Object obj) {
            super(1, obj, UTHViewModel.class, "onQuickFilterClicked", "onQuickFilterClicked(Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilterValue;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((UthFilterValue) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(UthFilterValue p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((UTHViewModel) this.receiver).rpQQ1bZ(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GMtmhHQ extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public GMtmhHQ(Continuation<? super GMtmhHQ> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.lw3QOa(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.BooleanRef $isTxnsModified;
        final /* synthetic */ List<ROakya> $ppsData;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ UTHViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(List<ROakya> list, Ref.BooleanRef booleanRef, UTHViewModel uTHViewModel, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$ppsData = list;
            this.$isTxnsModified = booleanRef;
            this.this$0 = uTHViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GU39Hcg(this.$ppsData, this.$isTxnsModified, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x005b  */
        /* JADX WARN: Code duplicated, block: B:22:0x0085  */
        /* JADX WARN: Code duplicated, block: B:26:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:30:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:31:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:33:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:36:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:54:0x0074 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:55:0x00a8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:56:0x00e1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x0055 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:59:0x0055 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0094 -> B:16:0x0055). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00f0 -> B:44:0x0101). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00fe -> B:44:0x0101). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 293
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.GU39Hcg.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $filterSnapshot;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(JsonObject jsonObject, Continuation<? super Gyx10a> continuation) {
            super(2, continuation);
            this.$filterSnapshot = jsonObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Gyx10a gyx10a = UTHViewModel.this.new Gyx10a(this.$filterSnapshot, continuation);
            gyx10a.L$0 = obj;
            return gyx10a;
        }

        /* JADX WARN: Code duplicated, block: B:37:0x0098  */
        /* JADX WARN: Code duplicated, block: B:38:0x009a  */
        /* JADX WARN: Code duplicated, block: B:40:0x009e  */
        /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:46:0x00ac  */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00bd, code lost:
        
            if (net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.jjhZYMmG(r11, r7, r2, r3, r4, 0, r17, 18, null) == r9) goto L49;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 207
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.Gyx10a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Gyx10a) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class H8UuVVi extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public H8UuVVi(Continuation<? super H8UuVVi> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.kbvYIwF(null, false, 0, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        int I$0;
        int label;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new HicDZW(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0099  */
        /* JADX WARN: Code duplicated, block: B:27:0x00a6  */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00be, code lost:
        
            if (r2.emit(r4, r18) == r1) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 215
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.HicDZW.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class I1KGSb0S extends SuspendLambda implements Function2 {
        final /* synthetic */ long $lastUpdatedTimerToCheckFrom;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public I1KGSb0S(long j10, Continuation<? super I1KGSb0S> continuation) {
            super(2, continuation);
            this.$lastUpdatedTimerToCheckFrom = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new I1KGSb0S(this.$lastUpdatedTimerToCheckFrom, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = UTHViewModel.this.uthListingCacheRules;
                if (aAnYcst == null) {
                    return null;
                }
                long j10 = this.$lastUpdatedTimerToCheckFrom;
                this.label = 1;
                obj = aAnYcst.uTIfLNK0(j10, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str = (String) obj;
            if (str != null) {
                return Boxing.boxLong(Long.parseLong(str));
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Long> continuation) {
            return ((I1KGSb0S) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class IJQvNt extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $enabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IJQvNt(boolean z10, Continuation<? super IJQvNt> continuation) {
            super(2, continuation);
            this.$enabled = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new IJQvNt(this.$enabled, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UTHViewModel.this.filterEnabledBoolean = this.$enabled;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((IJQvNt) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class IMpOqqn extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $filterSnapshot;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IMpOqqn(JsonObject jsonObject, CJRCommonNetworkCall.VerticalId verticalId, Continuation<? super IMpOqqn> continuation) {
            super(2, continuation);
            this.$filterSnapshot = jsonObject;
            this.$verticalId = verticalId;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new IMpOqqn(this.$filterSnapshot, this.$verticalId, continuation);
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
            net.one97.paytm.passbook.uthlisting.domain.usercase.LNd998w lNd998wIvfTYNl = UTHViewModel.this.paymentHistoryUseCaseCollection.ivfTYNl();
            JsonObject jsonObject = this.$filterSnapshot;
            UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) UTHViewModel.this._uthMetaData.getValue();
            CJRCommonNetworkCall.VerticalId verticalId = this.$verticalId;
            this.label = 1;
            Object objAXYSYCVY = lNd998wIvfTYNl.aXYSYCVY(jsonObject, uthSearchFilterMetaDataModel, verticalId, this);
            return objAXYSYCVY == coroutine_suspended ? coroutine_suspended : objAXYSYCVY;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((IMpOqqn) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ItX6BnZf extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public ItX6BnZf(Continuation<? super ItX6BnZf> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.ytgMq(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isClearPrefs;
        final /* synthetic */ p263ii.MY3jR $source;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ boolean $isClearPrefs;
            final /* synthetic */ p263ii.MY3jR $source;
            int label;
            final /* synthetic */ UTHViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(p263ii.MY3jR mY3jR, UTHViewModel uTHViewModel, boolean z10, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$source = mY3jR;
                this.this$0 = uTHViewModel;
                this.$isClearPrefs = z10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$source, this.this$0, this.$isClearPrefs, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                p263ii.AAnYcst.aXYSYCVY(p263ii.AAnYcst.eszJ2B0a, this.$source, false, this.this$0.getUthSourceScreen().name(), null, 10, null);
                net.one97.paytm.passbook.AAnYcst.aXYSYCVY().deleteUthCacheDataExceptPPSDataFailureCases(this.$isClearPrefs);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(boolean z10, p263ii.MY3jR mY3jR, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$isClearPrefs = z10;
            this.$source = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            JQAVH jqavh = UTHViewModel.this.new JQAVH(this.$isClearPrefs, this.$source, continuation);
            jqavh.L$0 = obj;
            return jqavh;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0057, code lost:
        
            if (r11.xcLzV(r0, r10) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                r0 = 1
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r10.label
                r3 = 2
                if (r2 == 0) goto L1e
                if (r2 == r0) goto L1a
                if (r2 != r3) goto L12
                kotlin.ResultKt.throwOnFailure(r11)
                goto L5a
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1a:
                kotlin.ResultKt.throwOnFailure(r11)
                goto L4d
            L1e:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.L$0
                r4 = r11
                kotlinx.coroutines.QLaNltKD r4 = (kotlinx.coroutines.QLaNltKD) r4
                net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel r11 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.this
                kotlinx.coroutines.UjGBKKw r5 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.dQccS3(r11)
                net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel$JQAVH$MY3jR r7 = new net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel$JQAVH$MY3jR
                ii.MY3jR r11 = r10.$source
                net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel r2 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.this
                boolean r6 = r10.$isClearPrefs
                r8 = 0
                r7.<init>(r11, r2, r6, r8)
                r8 = 2
                r9 = 0
                r6 = 0
                kotlinx.coroutines.ZTkvew3 r11 = kotlinx.coroutines.HicDZW.aXYSYCVY(r4, r5, r6, r7, r8, r9)
                kotlinx.coroutines.ZTkvew3[] r2 = new kotlinx.coroutines.ZTkvew3[r0]
                r4 = 0
                r2[r4] = r11
                r10.label = r0
                java.lang.Object r11 = kotlinx.coroutines.XbU7b.aXYSYCVY(r2, r10)
                if (r11 != r1) goto L4d
                goto L59
            L4d:
                net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel r11 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.this
                boolean r0 = r10.$isClearPrefs
                r10.label = r3
                java.lang.Object r11 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.smw6jwGK(r11, r0, r10)
                if (r11 != r1) goto L5a
            L59:
                return r1
            L5a:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.JQAVH.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $filterSnapshot;
        final /* synthetic */ boolean $isCacheEnabled;
        int label;
        final /* synthetic */ UTHViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Jg4Z0Io9(boolean z10, UTHViewModel uTHViewModel, JsonObject jsonObject, Continuation<? super Jg4Z0Io9> continuation) {
            super(2, continuation);
            this.$isCacheEnabled = z10;
            this.this$0 = uTHViewModel;
            this.$filterSnapshot = jsonObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Jg4Z0Io9(this.$isCacheEnabled, this.this$0, this.$filterSnapshot, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
        
            if (r5 == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
        
            if (r5 == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L57
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L43
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                net.one97.paytm.passbook.utility.QChIE25g r5 = net.one97.paytm.passbook.utility.QChIE25g.njNibPNp
                boolean r5 = r5.eLbhX59K()
                r1 = 0
                if (r5 == 0) goto L5b
                boolean r5 = r4.$isCacheEnabled
                if (r5 == 0) goto L46
                net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel r5 = r4.this$0
                net.one97.paytm.passbook.uthlisting.domain.usercase.Lx1jI r5 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.gUh8W(r5)
                net.one97.paytm.passbook.uthlisting.domain.usercase.Bv3FS r5 = r5.q1ORKN()
                com.google.gson.JsonObject r1 = r4.$filterSnapshot
                r4.label = r3
                java.lang.Object r5 = r5.eszJ2B0a(r1, r4)
                if (r5 != r0) goto L43
                goto L56
            L43:
                java.util.List r5 = (java.util.List) r5
                return r5
            L46:
                net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel r5 = r4.this$0
                net.one97.paytm.passbook.caching.db.uthListing.AAnYcst r5 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.zqwV0(r5)
                if (r5 == 0) goto L5a
                r4.label = r2
                java.lang.Object r5 = r5.qLLw0g(r4)
                if (r5 != r0) goto L57
            L56:
                return r0
            L57:
                java.util.List r5 = (java.util.List) r5
                return r5
            L5a:
                return r1
            L5b:
                net.one97.paytm.passbook.MY3jR r5 = net.one97.paytm.passbook.AAnYcst.aXYSYCVY()
                r5.deleteAllEntriesOfPPSDataFromUthRecords()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.Jg4Z0Io9.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<ROakya>> continuation) {
            return ((Jg4Z0Io9) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $filterSnapshot;
        final /* synthetic */ boolean $hasNetworkConnection;
        final /* synthetic */ int $refreshDelay;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ UTHViewModel this$0;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel$JmXmcSi$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C1788MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.values().length];
                    try {
                        iArr[net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.UPI_PASSBOOK.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UTHViewModel uTHViewModel, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = uTHViewModel;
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
                int i10 = C1788MY3jR.eszJ2B0a[this.this$0.getUthSourceScreen().ordinal()];
                if (i10 == 1) {
                    p263ii.AAnYcst.aXYSYCVY(p263ii.AAnYcst.eszJ2B0a, p263ii.MY3jR.CACHE_FEATURE_DISABLED, false, this.this$0.getUthSourceScreen().name(), null, 10, null);
                    net.one97.paytm.passbook.AAnYcst.aXYSYCVY().deleteUthCacheDataExceptPPSDataFailureCases(true);
                } else {
                    if (i10 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    p477pi.HicDZW.eszJ2B0a.eszJ2B0a();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JmXmcSi(JsonObject jsonObject, boolean z10, int i10, Continuation<? super JmXmcSi> continuation) {
            super(2, continuation);
            this.$filterSnapshot = jsonObject;
            this.$hasNetworkConnection = z10;
            this.$refreshDelay = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            JmXmcSi jmXmcSi = UTHViewModel.this.new JmXmcSi(this.$filterSnapshot, this.$hasNetworkConnection, this.$refreshDelay, continuation);
            jmXmcSi.L$0 = obj;
            return jmXmcSi;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0088 A[PHI: r2
  0x0088: PHI (r2v10 java.util.List) = (r2v9 java.util.List), (r2v18 java.util.List) binds: [B:23:0x0085, B:13:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:27:0x008c  */
        /* JADX WARN: Code duplicated, block: B:29:0x0096  */
        /* JADX WARN: Code duplicated, block: B:31:0x009c  */
        /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00ae, code lost:
        
            if (net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.jjhZYMmG(r0, r1, false, false, !r3, r5, r6, 2, null) == r10) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00d3, code lost:
        
            if (r0.jHZuq(null, null, null, r4, r5, true, false, r1, r17) == r10) goto L37;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 222
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.JmXmcSi.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JmXmcSi) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class KpPYc30 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $hideTxn;
        final /* synthetic */ String $sourceTxnID;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KpPYc30(String str, boolean z10, Continuation<? super KpPYc30> continuation) {
            super(2, continuation);
            this.$sourceTxnID = str;
            this.$hideTxn = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new KpPYc30(this.$sourceTxnID, this.$hideTxn, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = UTHViewModel.this.uthListingCacheRules;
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((KpPYc30) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Kuh1mAB7 extends SuspendLambda implements Function2 {
        int label;

        public Kuh1mAB7(Continuation<? super Kuh1mAB7> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new Kuh1mAB7(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UTHViewModel uTHViewModel = UTHViewModel.this;
            uTHViewModel.uthListingCacheRules = net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.aXYSYCVY.eszJ2B0a(PassbookCacheDB.INSTANCE.eLbhX59K(uTHViewModel.getApplication()));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Kuh1mAB7) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class LNd998w extends FunctionReferenceImpl implements Function1 {
        public LNd998w(Object obj) {
            super(1, obj, UTHViewModel.class, "onQuickFilterClicked", "onQuickFilterClicked(Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilterValue;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((UthFilterValue) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(UthFilterValue p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((UTHViewModel) this.receiver).rpQQ1bZ(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LksRT6 extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $filterSnapshot;
        final /* synthetic */ JsonObject $params;
        final /* synthetic */ String $sso;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LksRT6(JsonObject jsonObject, String str, JsonObject jsonObject2, Continuation<? super LksRT6> continuation) {
            super(2, continuation);
            this.$params = jsonObject;
            this.$sso = str;
            this.$filterSnapshot = jsonObject2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new LksRT6(this.$params, this.$sso, this.$filterSnapshot, continuation);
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
            net.one97.paytm.passbook.uthlisting.domain.usercase.W7Cnq5 w7Cnq5DUI84 = UTHViewModel.this.paymentHistoryUseCaseCollection.dUI84();
            JsonObject jsonObject = this.$params;
            String str = this.$sso;
            String strZDWsfFRp = p477pi.XbU7b.eszJ2B0a.zDWsfFRp(UTHViewModel.this.routingURLInfo, UTHViewModel.this.hob1ko(this.$filterSnapshot), UTHViewModel.this.isCCupi || p477pi.Lx1jI.eszJ2B0a.zDWsfFRp(this.$filterSnapshot));
            String customerID = UTHViewModel.this.getCustomerID();
            String openSourceOfPassbook = UTHViewModel.this.getOpenSourceOfPassbook();
            this.label = 1;
            Object objEszJ2B0a = w7Cnq5DUI84.eszJ2B0a(jsonObject, str, strZDWsfFRp, customerID, openSourceOfPassbook, this);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super p597th.AAnYcst> continuation) {
            return ((LksRT6) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return UTHViewModel.this.new Lx1jI(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
        
            if (r5.fuOP47Cb(r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L3f
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L34
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel r5 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.this
                net.one97.paytm.passbook.uthlisting.domain.usercase.Lx1jI r5 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.gUh8W(r5)
                net.one97.paytm.passbook.uthlisting.domain.usercase.AAnYcst r5 = r5.eLbhX59K()
                r4.label = r3
                java.lang.Object r5 = r5.eszJ2B0a(r4)
                if (r5 != r0) goto L34
                goto L3e
            L34:
                net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel r5 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.this
                r4.label = r2
                java.lang.Object r5 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.hLnhOuCL(r5, r4)
                if (r5 != r0) goto L3f
            L3e:
                return r0
            L3f:
                net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel r5 = net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.this
                net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.zY0gbzI(r5)
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.Lx1jI.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.values().length];
            try {
                iArr[net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.UPI_PASSBOOK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ ArrayList<PaymentHistoryTransactionItems> $dataList;
        final /* synthetic */ JsonObject $filterSnapshot;
        final /* synthetic */ boolean $isPaginationParamUpdateNeeded;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Comparator {
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.compareValues(((PaymentHistoryTransactionItems) obj2).getTxnDate(), ((PaymentHistoryTransactionItems) obj).getTxnDate());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(ArrayList<PaymentHistoryTransactionItems> arrayList, boolean z10, JsonObject jsonObject, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$dataList = arrayList;
            this.$isPaginationParamUpdateNeeded = z10;
            this.$filterSnapshot = jsonObject;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$9$lambda$4$lambda$2(Ref.BooleanRef booleanRef, UTHViewModel uTHViewModel) {
            if (booleanRef.element) {
                uTHViewModel.gCEutX();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$9$lambda$4$lambda$3(Ref.BooleanRef booleanRef, UTHViewModel uTHViewModel) {
            if (booleanRef.element) {
                uTHViewModel.gCEutX();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new N1vNRFSd(this.$dataList, this.$isPaginationParamUpdateNeeded, this.$filterSnapshot, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:44:0x0127 A[Catch: all -> 0x021b, TryCatch #7 {all -> 0x021b, blocks: (B:42:0x0121, B:44:0x0127, B:47:0x013e, B:55:0x0157, B:57:0x0173, B:62:0x0184, B:68:0x0199, B:70:0x01af, B:73:0x01cf), top: B:167:0x0121 }] */
        /* JADX WARN: Code duplicated, block: B:46:0x013c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x013c -> B:91:0x0270). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0202 -> B:79:0x020e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x021e -> B:169:0x022b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0233 -> B:89:0x023f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r29) {
            /*
                Method dump skipped, instruction units count: 900
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public NUIvmoc(Continuation<? super NUIvmoc> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.pVONR3(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O0DWnU extends SuspendLambda implements Function2 {
        final /* synthetic */ IJRPaytmDataModel $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O0DWnU(IJRPaytmDataModel iJRPaytmDataModel, Continuation<? super O0DWnU> continuation) {
            super(2, continuation);
            this.$response = iJRPaytmDataModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new O0DWnU(this.$response, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UTHViewModel.this.rezJjFJo((PaymentHistoryResponse) this.$response);
            p477pi.HicDZW hicDZW = p477pi.HicDZW.eszJ2B0a;
            JsonElement paginationParams = ((PaymentHistoryResponse) this.$response).getPaginationParams();
            JsonObject jsonObject = paginationParams instanceof JsonObject ? (JsonObject) paginationParams : null;
            JsonElement extendedInfo = ((PaymentHistoryResponse) this.$response).getExtendedInfo();
            hicDZW.sgXstV(jsonObject, extendedInfo instanceof JsonObject ? (JsonObject) extendedInfo : null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((O0DWnU) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends SuspendLambda implements Function2 {
        final /* synthetic */ JSONObject $defaultQueryParams;
        final /* synthetic */ String $ssoToken;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(JSONObject jSONObject, String str, Continuation<? super O5Z56VT6> continuation) {
            super(2, continuation);
            this.$defaultQueryParams = jSONObject;
            this.$ssoToken = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new O5Z56VT6(this.$defaultQueryParams, this.$ssoToken, continuation);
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
            net.one97.paytm.passbook.uthlisting.domain.usercase.GU39Hcg gU39HcgOZ7qYn = UTHViewModel.this.paymentHistoryUseCaseCollection.oZ7qYn();
            JSONObject jSONObject = this.$defaultQueryParams;
            String str = this.$ssoToken;
            String strUTIfLNK0 = net.one97.paytm.passbook.utility.NUIvmoc.uTIfLNK0(UTHViewModel.this.getApplication());
            if (strUTIfLNK0 == null) {
                strUTIfLNK0 = "";
            }
            this.label = 1;
            Object objEszJ2B0a = gU39HcgOZ7qYn.eszJ2B0a(jSONObject, str, strUTIfLNK0, this);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super p597th.AAnYcst> continuation) {
            return ((O5Z56VT6) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class PGzD6265 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public PGzD6265(Continuation<? super PGzD6265> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.cOkM2(false, false, null, null, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class PNhZ1c extends SuspendLambda implements Function2 {
        final /* synthetic */ String $headerDate;
        final /* synthetic */ boolean $isFromClick;
        final /* synthetic */ long $txnDate;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PNhZ1c(String str, long j10, boolean z10, Continuation<? super PNhZ1c> continuation) {
            super(2, continuation);
            this.$headerDate = str;
            this.$txnDate = j10;
            this.$isFromClick = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new PNhZ1c(this.$headerDate, this.$txnDate, this.$isFromClick, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:44:0x0115, code lost:
        
            if (net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.hvhb3(r8, r5, r0, r4, false, false, r25, 24, null) == r10) goto L45;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r26) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 293
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.PNhZ1c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((PNhZ1c) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Q5YIo extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isFromPolling;
        final /* synthetic */ String $monthName;
        final /* synthetic */ Mg.H8UuVVi $spendSummaryState;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ UTHViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Q5YIo(Mg.H8UuVVi h8UuVVi, boolean z10, UTHViewModel uTHViewModel, String str, Continuation<? super Q5YIo> continuation) {
            super(2, continuation);
            this.$spendSummaryState = h8UuVVi;
            this.$isFromPolling = z10;
            this.this$0 = uTHViewModel;
            this.$monthName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Q5YIo q5YIo = new Q5YIo(this.$spendSummaryState, this.$isFromPolling, this.this$0, this.$monthName, continuation);
            q5YIo.L$0 = obj;
            return q5YIo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair;
            Pair pair2;
            Mg.XR9Xco xR9XcoELbhX59K;
            Mg.VVpVRy vVpVRyEszJ2B0a;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Mg.H8UuVVi h8UuVVi = this.$spendSummaryState;
                Mg.H8UuVVi.RFQ3AA8 rfq3aa8 = h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8 ? (Mg.H8UuVVi.RFQ3AA8) h8UuVVi : null;
                String str = "";
                if (rfq3aa8 == null || (xR9XcoELbhX59K = rfq3aa8.eLbhX59K()) == null || (vVpVRyEszJ2B0a = xR9XcoELbhX59K.eszJ2B0a()) == null) {
                    Mg.H8UuVVi h8UuVVi2 = this.$spendSummaryState;
                    Mg.H8UuVVi.MY3jR mY3jR = h8UuVVi2 instanceof Mg.H8UuVVi.MY3jR ? (Mg.H8UuVVi.MY3jR) h8UuVVi2 : null;
                    if (mY3jR != null) {
                        pair = new Pair(mY3jR.zDWsfFRp() ? "money spent" : "", mY3jR.zDWsfFRp() ? "refresh_clickable" : "refresh_non_clickable");
                    } else {
                        pair = new Pair("", "");
                    }
                    pair2 = pair;
                } else {
                    pair2 = new Pair(vVpVRyEszJ2B0a.zDWsfFRp(), "amount");
                }
                String str2 = (String) pair2.component1();
                String str3 = (String) pair2.component2();
                if (this.$isFromPolling) {
                    Mg.H8UuVVi h8UuVVi3 = this.$spendSummaryState;
                    if (h8UuVVi3 instanceof Mg.H8UuVVi.RFQ3AA8) {
                        str = "uth_monthly_spends_in_listing_refresh_success";
                    } else if (h8UuVVi3 instanceof Mg.H8UuVVi.MY3jR) {
                        str = "uth_monthly_spends_in_listing_refresh_failed";
                    }
                } else {
                    str = "uth_monthly_spends_in_listing_visible";
                }
                kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.this$0._vmEvents;
                Pair pair3 = new Pair(str, CollectionsKt.arrayListOf(this.this$0.nDrscDv(), this.$monthName, str2, str3));
                this.label = 1;
                if (itX6BnZf.emit(pair3, this) == coroutine_suspended) {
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
            return ((Q5YIo) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class QChIE25g extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public QChIE25g(Continuation<? super QChIE25g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.jac3rpKK(null, null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class QLaNltKD extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $filterSnapshot;
        final /* synthetic */ boolean $isCacheDataAvailable;
        final /* synthetic */ Integer $listSize;
        final /* synthetic */ IJRPaytmDataModel $response;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ UTHViewModel this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ IJRPaytmDataModel $response;
            int label;
            final /* synthetic */ UTHViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(UTHViewModel uTHViewModel, IJRPaytmDataModel iJRPaytmDataModel, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = uTHViewModel;
                this.$response = iJRPaytmDataModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, this.$response, continuation);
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
                UTHViewModel uTHViewModel = this.this$0;
                PaymentHistoryResponse paymentHistoryResponse = (PaymentHistoryResponse) this.$response;
                this.label = 1;
                Object objKTQyJgB = uTHViewModel.kTQyJgB(paymentHistoryResponse, this);
                return objKTQyJgB == coroutine_suspended ? coroutine_suspended : objKTQyJgB;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ IJRPaytmDataModel $response;
            int label;
            final /* synthetic */ UTHViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UTHViewModel uTHViewModel, IJRPaytmDataModel iJRPaytmDataModel, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = uTHViewModel;
                this.$response = iJRPaytmDataModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$response, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.rezJjFJo((PaymentHistoryResponse) this.$response);
                p477pi.HicDZW hicDZW = p477pi.HicDZW.eszJ2B0a;
                JsonElement paginationParams = ((PaymentHistoryResponse) this.$response).getPaginationParams();
                JsonObject jsonObject = paginationParams instanceof JsonObject ? (JsonObject) paginationParams : null;
                JsonElement extendedInfo = ((PaymentHistoryResponse) this.$response).getExtendedInfo();
                hicDZW.sgXstV(jsonObject, extendedInfo instanceof JsonObject ? (JsonObject) extendedInfo : null);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QLaNltKD(JsonObject jsonObject, UTHViewModel uTHViewModel, Integer num, IJRPaytmDataModel iJRPaytmDataModel, boolean z10, Continuation<? super QLaNltKD> continuation) {
            super(2, continuation);
            this.$filterSnapshot = jsonObject;
            this.this$0 = uTHViewModel;
            this.$listSize = num;
            this.$response = iJRPaytmDataModel;
            this.$isCacheDataAvailable = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            QLaNltKD qLaNltKD = new QLaNltKD(this.$filterSnapshot, this.this$0, this.$listSize, this.$response, this.$isCacheDataAvailable, continuation);
            qLaNltKD.L$0 = obj;
            return qLaNltKD;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:101:0x0108 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:49:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:52:0x010e  */
        /* JADX WARN: Code duplicated, block: B:57:0x0135  */
        /* JADX WARN: Code duplicated, block: B:58:0x013a  */
        /* JADX WARN: Code duplicated, block: B:65:0x0161  */
        /* JADX WARN: Code duplicated, block: B:67:0x0165  */
        /* JADX WARN: Code duplicated, block: B:72:0x018a  */
        /* JADX WARN: Code duplicated, block: B:74:0x0190  */
        /* JADX WARN: Code duplicated, block: B:81:0x01be A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:82:0x01c0  */
        /* JADX WARN: Code duplicated, block: B:94:0x00ed A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:96:0x00da A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:99:0x0123 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x006c, code lost:
        
            if (r4 == r9) goto L90;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x015d, code lost:
        
            if (net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.jjhZYMmG(r2, r5, false, true, r8, 0, r11, 18, null) == r9) goto L90;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x01bb, code lost:
        
            if (net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.jjhZYMmG(r0, r1, false, true, r4, 0, r11, 18, null) == r9) goto L90;
         */
        /* JADX WARN: Code restructure failed: missing block: B:85:0x01df, code lost:
        
            if (r0.vOPeUOp(r4, r2, r1, r11) == r9) goto L90;
         */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x01f7, code lost:
        
            if (net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.tsmgBj0M(r0, false, r2, r11, 1, null) == r9) goto L90;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 530
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.QLaNltKD.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((QLaNltKD) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Qq2TyU2J extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public Qq2TyU2J(Continuation<? super Qq2TyU2J> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.lxTJQA(0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Mg.U080F $uthBaseModel;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Mg.U080F u080f, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$uthBaseModel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new RFQ3AA8(this.$uthBaseModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p349lb.MY3jR mY3jR;
            Mg.U080F u080f;
            UTHViewModel uTHViewModel;
            int i10;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                mY3jR = UTHViewModel.this.mutexTxnListUpdate;
                UTHViewModel uTHViewModel2 = UTHViewModel.this;
                u080f = this.$uthBaseModel;
                this.L$0 = mY3jR;
                this.L$1 = uTHViewModel2;
                this.L$2 = u080f;
                this.I$0 = 0;
                this.label = 1;
                if (mY3jR.osx7Pl0E(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                uTHViewModel = uTHViewModel2;
                i10 = 0;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.I$0;
                u080f = (Mg.U080F) this.L$2;
                uTHViewModel = (UTHViewModel) this.L$1;
                mY3jR = (p349lb.MY3jR) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                try {
                    if (uTHViewModel.transactionListTemp.isEmpty()) {
                        uTHViewModel.transactionListTemp.add(i10, u080f);
                    } else {
                        uTHViewModel.transactionListTemp.set(i10, u080f);
                    }
                    CopyOnWriteArrayList copyOnWriteArrayList = uTHViewModel.transactionListTemp;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            if (CollectionsKt.listOf((Object[]) new Integer[]{Boxing.boxInt(0), Boxing.boxInt(5), Boxing.boxInt(4)}).contains(Boxing.boxInt(((Mg.U080F) it2.next()).zDWsfFRp()))) {
                                uTHViewModel.gCEutX();
                                break;
                            }
                        }
                    }
                } catch (Exception e10) {
                    Ac.HicDZW.zDWsfFRp(e10);
                }
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                mY3jR.dUI84(null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RNKsLmd extends SuspendLambda implements Function2 {
        final /* synthetic */ long $fromUpdatedDate;
        final /* synthetic */ Long $lastUpdatedTime;
        int label;
        final /* synthetic */ UTHViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RNKsLmd(Long l10, UTHViewModel uTHViewModel, long j10, Continuation<? super RNKsLmd> continuation) {
            super(2, continuation);
            this.$lastUpdatedTime = l10;
            this.this$0 = uTHViewModel;
            this.$fromUpdatedDate = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RNKsLmd(this.$lastUpdatedTime, this.this$0, this.$fromUpdatedDate, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x003c  */
        /* JADX WARN: Code duplicated, block: B:19:0x0041  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer num;
            int iIntValue;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Long l10 = this.$lastUpdatedTime;
                if (l10 != null) {
                    UTHViewModel uTHViewModel = this.this$0;
                    long j10 = this.$fromUpdatedDate;
                    long jLongValue = l10.longValue();
                    net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = uTHViewModel.uthListingCacheRules;
                    if (aAnYcst != null) {
                        this.label = 1;
                        obj = aAnYcst.ceTXybVl(j10, jLongValue, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = 0;
                }
                return Boxing.boxInt(iIntValue);
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            num = (Integer) obj;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            return Boxing.boxInt(iIntValue);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((RNKsLmd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RkdvoZ extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isFilter;
        final /* synthetic */ boolean $isSearch;
        final /* synthetic */ String $safeSSOToken;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RkdvoZ(boolean z10, boolean z11, String str, Continuation<? super RkdvoZ> continuation) {
            super(2, continuation);
            this.$isSearch = z10;
            this.$isFilter = z11;
            this.$safeSSOToken = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(UTHViewModel uTHViewModel, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel) {
            uTHViewModel.qLTwSRg(uthSearchFilterMetaDataModel);
            uTHViewModel.ymaVJO(uthSearchFilterMetaDataModel, (Mg.JQAVH) uTHViewModel._refreshStripState.getValue());
            uTHViewModel._uthMetaData.postValue(uthSearchFilterMetaDataModel);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new RkdvoZ(this.$isSearch, this.$isFilter, this.$safeSSOToken, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.metadata.RFQ3AA8 rfq3aa8 = net.one97.paytm.passbook.metadata.RFQ3AA8.eszJ2B0a;
                final UTHViewModel uTHViewModel = UTHViewModel.this;
                Function1 function1 = new Function1() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.U080F
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UTHViewModel.RkdvoZ.invokeSuspend$lambda$0(uTHViewModel, (UthSearchFilterMetaDataModel) obj2);
                    }
                };
                Function0 function0 = new Function0() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                kotlinx.coroutines.UjGBKKw ujGBKKw = UTHViewModel.this.dispatcherIo;
                net.one97.paytm.passbook.uthlisting.domain.usercase.JQAVH jqavhRjljd6i = UTHViewModel.this.paymentHistoryUseCaseCollection.rjljd6i();
                boolean z10 = this.$isSearch;
                boolean z11 = this.$isFilter;
                String str = this.$safeSSOToken;
                String customerID = UTHViewModel.this.getCustomerID();
                this.label = 1;
                if (rfq3aa8.zPJpxWz(function1, function0, ujGBKKw, jqavhRjljd6i, z10, z11, str, customerID, false, true, this) == coroutine_suspended) {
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
            return ((RkdvoZ) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $filterSnapshot;
        final /* synthetic */ String $fromUpdatedDate;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(String str, JsonObject jsonObject, Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
            this.$fromUpdatedDate = str;
            this.$filterSnapshot = jsonObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            SFMiYa sFMiYa = UTHViewModel.this.new SFMiYa(this.$fromUpdatedDate, this.$filterSnapshot, continuation);
            sFMiYa.L$0 = obj;
            return sFMiYa;
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00a3  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v11 */
        /* JADX WARN: Type inference failed for: r0v12 */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v9, types: [kotlinx.coroutines.IDClkQ0] */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r1v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ?? r10;
            kotlinx.coroutines.QLaNltKD qLaNltKD;
            ?? r11;
            ?? r12;
            ?? coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r13 = this.label;
            try {
                if (r13 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.QLaNltKD qLaNltKD2 = (kotlinx.coroutines.QLaNltKD) this.L$0;
                    IDClkQ0 iDClkQ0 = (IDClkQ0) qLaNltKD2.getCoroutineContext().get(IDClkQ0.eTQUrp);
                    net.one97.paytm.passbook.uthlisting.domain.usercase.N1vNRFSd n1vNRFSdOsx7Pl0E = UTHViewModel.this.paymentHistoryUseCaseCollection.osx7Pl0E();
                    String source = UTHViewModel.this.fRUMnd().getSource();
                    String str = this.$fromUpdatedDate;
                    boolean zB1ka9 = GTMLoader.eszJ2B0a.b1ka9();
                    this.L$0 = qLaNltKD2;
                    this.L$1 = iDClkQ0;
                    this.label = 1;
                    Object objEszJ2B0a = n1vNRFSdOsx7Pl0E.eszJ2B0a(source, str, zB1ka9, this);
                    if (objEszJ2B0a != coroutine_suspended) {
                        qLaNltKD = qLaNltKD2;
                        obj = objEszJ2B0a;
                        r13 = iDClkQ0;
                    }
                    return coroutine_suspended;
                }
                try {
                    if (r13 == 1) {
                        IDClkQ0 iDClkQ1 = (IDClkQ0) this.L$1;
                        qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        r13 = iDClkQ1;
                    } else {
                        if (r13 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r10 = (IDClkQ0) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            r12 = r10;
                        } catch (CancellationException e10) {
                            throw e10;
                        } catch (Exception e11) {
                            e = e11;
                            Ac.HicDZW.zDWsfFRp(e);
                            if (UTHViewModel.this.jobDeltaApi == r10) {
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    r11 = r12;
                    if (UTHViewModel.this.jobDeltaApi == r11) {
                        UTHViewModel.this.jobDeltaApi = null;
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    if (UTHViewModel.this.jobDeltaApi == coroutine_suspended) {
                        UTHViewModel.this.jobDeltaApi = null;
                    }
                    throw th;
                }
                net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI lx1jI = (net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI) obj;
                r11 = r13;
                if (kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                    UTHViewModel uTHViewModel = UTHViewModel.this;
                    JsonObject jsonObject = this.$filterSnapshot;
                    this.L$0 = r13;
                    this.L$1 = null;
                    this.label = 2;
                    if (uTHViewModel.sRtu3PUY(lx1jI, jsonObject, this) != coroutine_suspended) {
                        r12 = r13;
                        r11 = r12;
                        if (UTHViewModel.this.jobDeltaApi == r11) {
                            UTHViewModel.this.jobDeltaApi = null;
                        }
                    }
                    return coroutine_suspended;
                }
                if (UTHViewModel.this.jobDeltaApi == r11) {
                    UTHViewModel.this.jobDeltaApi = null;
                }
            } catch (CancellationException e12) {
                throw e12;
            } catch (Exception e13) {
                e = e13;
                r10 = r13;
            } catch (Throwable th3) {
                th = th3;
                coroutine_suspended = r13;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class TPlO3 extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $filterSnapshot;
        final /* synthetic */ List<ROakya> $ppsData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TPlO3(List<ROakya> list, JsonObject jsonObject, Continuation<? super TPlO3> continuation) {
            super(2, continuation);
            this.$ppsData = list;
            this.$filterSnapshot = jsonObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new TPlO3(this.$ppsData, this.$filterSnapshot, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UTHViewModel uTHViewModel = UTHViewModel.this;
                List<ROakya> list = this.$ppsData;
                JsonObject jsonObject = this.$filterSnapshot;
                this.label = 1;
                if (uTHViewModel.bHQIPFRl(list, jsonObject, this) == coroutine_suspended) {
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
            return ((TPlO3) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public U080F(Continuation<? super U080F> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.cD2sVQK(0L, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class UjGBKKw extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        boolean Z$1;
        boolean Z$2;
        boolean Z$3;
        int label;
        /* synthetic */ Object result;

        public UjGBKKw(Continuation<? super UjGBKKw> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.c7YX1WU9(null, null, null, false, false, false, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class UvR31Td extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public UvR31Td(Continuation<? super UvR31Td> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.tEbMphw(null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $filterSnapshot;
        final /* synthetic */ boolean $hasNetworkConnection;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(JsonObject jsonObject, boolean z10, Continuation<? super VI3TfJlk> continuation) {
            super(2, continuation);
            this.$filterSnapshot = jsonObject;
            this.$hasNetworkConnection = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            VI3TfJlk vI3TfJlk = UTHViewModel.this.new VI3TfJlk(this.$filterSnapshot, this.$hasNetworkConnection, continuation);
            vI3TfJlk.L$0 = obj;
            return vI3TfJlk;
        }

        /* JADX WARN: Code duplicated, block: B:101:0x01eb  */
        /* JADX WARN: Code duplicated, block: B:104:0x01fe A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:107:0x0205 A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:110:0x020f A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:114:0x021e A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:123:0x0241  */
        /* JADX WARN: Code duplicated, block: B:126:0x0256  */
        /* JADX WARN: Code duplicated, block: B:127:0x0258 A[Catch: all -> 0x0130, PHI: r0 r1 r2 r14
  0x0258: PHI (r0v36 net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel) = 
  (r0v18 net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel)
  (r0v42 net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel)
 binds: [B:125:0x0254, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0258: PHI (r1v42 com.google.gson.JsonObject) = (r1v18 com.google.gson.JsonObject), (r1v46 com.google.gson.JsonObject) binds: [B:125:0x0254, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0258: PHI (r2v20 java.lang.Object) = (r2v9 java.lang.Object), (r2v24 java.lang.Object) binds: [B:125:0x0254, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0258: PHI (r14v6 lb.MY3jR) = (r14v2 lb.MY3jR), (r14v8 lb.MY3jR) binds: [B:125:0x0254, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:130:0x026f A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:132:0x0278 A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:135:0x028e A[Catch: all -> 0x0130, LOOP:1: B:133:0x0288->B:135:0x028e, LOOP_END, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:136:0x029c  */
        /* JADX WARN: Code duplicated, block: B:138:0x029f A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:141:0x02ad A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:142:0x02b0  */
        /* JADX WARN: Code duplicated, block: B:144:0x02b3 A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:145:0x02b8  */
        /* JADX WARN: Code duplicated, block: B:152:0x02d6 A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:154:0x02e4 A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:155:0x02e7  */
        /* JADX WARN: Code duplicated, block: B:157:0x02ea A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:158:0x0307  */
        /* JADX WARN: Code duplicated, block: B:170:0x0334  */
        /* JADX WARN: Code duplicated, block: B:197:0x02bf A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:199:0x0267 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:206:0x012c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:208:0x0119 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:210:0x01be A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:211:0x01bc A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:212:? A[LOOP:4: B:85:0x01aa->B:212:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:213:0x021c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:214:0x021b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:215:? A[LOOP:5: B:108:0x0209->B:215:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:0x00e9 A[Catch: all -> 0x0331, TRY_LEAVE, TryCatch #1 {all -> 0x0331, blocks: (B:43:0x00e3, B:45:0x00e9), top: B:182:0x00e3 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0101  */
        /* JADX WARN: Code duplicated, block: B:52:0x011f A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x0140 A[Catch: all -> 0x0130, TRY_LEAVE, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:62:0x0147 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:63:0x0149 A[Catch: all -> 0x0130, TRY_ENTER, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:65:0x0157 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:66:0x0159 A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:68:0x0169  */
        /* JADX WARN: Code duplicated, block: B:69:0x016b  */
        /* JADX WARN: Code duplicated, block: B:78:0x018c  */
        /* JADX WARN: Code duplicated, block: B:81:0x019f A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:84:0x01a6 A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:87:0x01b0 A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:127:0x0258, B:128:0x0267, B:130:0x026f, B:132:0x0278, B:133:0x0288, B:135:0x028e, B:138:0x029f, B:139:0x02a3, B:141:0x02ad, B:144:0x02b3, B:146:0x02b9, B:148:0x02bf, B:149:0x02c3, B:150:0x02d0, B:152:0x02d6, B:154:0x02e4, B:157:0x02ea, B:159:0x0308, B:160:0x030c, B:49:0x0106, B:50:0x0119, B:52:0x011f, B:54:0x012c, B:57:0x0134, B:59:0x0140, B:63:0x0149, B:66:0x0159, B:70:0x016c, B:79:0x018e, B:81:0x019f, B:90:0x01be, B:84:0x01a6, B:85:0x01aa, B:87:0x01b0, B:102:0x01ed, B:104:0x01fe, B:114:0x021e, B:116:0x0226, B:107:0x0205, B:108:0x0209, B:110:0x020f, B:124:0x0243), top: B:181:0x0106 }] */
        /* JADX WARN: Code duplicated, block: B:96:0x01e1  */
        /* JADX WARN: Code restructure failed: missing block: B:164:0x032a, code lost:
        
            if (net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.unpHX(r0, r1, r2, null, false, false, true, false, r21, 28, null) == r12) goto L165;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x0185, code lost:
        
            if (net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.jjhZYMmG(r0, r8, false, true, r4, 0, r21, 18, null) == r12) goto L165;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:157:0x02ea, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 866
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.VI3TfJlk.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VI3TfJlk) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        boolean Z$1;
        boolean Z$2;
        int label;
        /* synthetic */ Object result;

        public VVpVRy(Continuation<? super VVpVRy> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.jbLylZb7(0L, null, false, false, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VX4rr extends SuspendLambda implements Function2 {
        final /* synthetic */ PaymentHistoryResponse $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VX4rr(PaymentHistoryResponse paymentHistoryResponse, Continuation<? super VX4rr> continuation) {
            super(2, continuation);
            this.$response = paymentHistoryResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new VX4rr(this.$response, continuation);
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
            UTHViewModel uTHViewModel = UTHViewModel.this;
            PaymentHistoryResponse paymentHistoryResponse = this.$response;
            this.label = 1;
            Object objKTQyJgB = uTHViewModel.kTQyJgB(paymentHistoryResponse, this);
            return objKTQyJgB == coroutine_suspended ? coroutine_suspended : objKTQyJgB;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((VX4rr) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VaiTyLF extends SuspendLambda implements Function2 {
        final /* synthetic */ String $sourceTxnId;
        final /* synthetic */ String $tag;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VaiTyLF(String str, String str2, Continuation<? super VaiTyLF> continuation) {
            super(2, continuation);
            this.$sourceTxnId = str;
            this.$tag = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new VaiTyLF(this.$sourceTxnId, this.$tag, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p349lb.MY3jR mY3jR;
            UTHViewModel uTHViewModel;
            String str;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                mY3jR = UTHViewModel.this.mutexTxnListUpdate;
                uTHViewModel = UTHViewModel.this;
                str = this.$sourceTxnId;
                String str3 = this.$tag;
                this.L$0 = mY3jR;
                this.L$1 = uTHViewModel;
                this.L$2 = str;
                this.L$3 = str3;
                this.label = 1;
                if (mY3jR.osx7Pl0E(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = str3;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) this.L$3;
                str = (String) this.L$2;
                uTHViewModel = (UTHViewModel) this.L$1;
                mY3jR = (p349lb.MY3jR) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                try {
                    Iterator it2 = uTHViewModel.transactionListTemp.iterator();
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            i12 = -1;
                            break;
                        }
                        Mg.U080F u080f = (Mg.U080F) it2.next();
                        if (u080f.zDWsfFRp() == 1) {
                            Mg.JmXmcSi jmXmcSiELbhX59K = u080f.eLbhX59K();
                            PaymentHistoryTransactionItems paymentHistoryTransactionItems = jmXmcSiELbhX59K instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) jmXmcSiELbhX59K : null;
                            if (Intrinsics.areEqual(paymentHistoryTransactionItems != null ? paymentHistoryTransactionItems.getSourceTxnId() : null, str)) {
                                break;
                            }
                        }
                        i12++;
                    }
                    if (i12 >= 0 && i12 < uTHViewModel.transactionListTemp.size()) {
                        Mg.JmXmcSi jmXmcSiELbhX59K2 = ((Mg.U080F) uTHViewModel.transactionListTemp.get(i12)).eLbhX59K();
                        PaymentHistoryTransactionItems paymentHistoryTransactionItems2 = jmXmcSiELbhX59K2 instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) jmXmcSiELbhX59K2 : null;
                        if (paymentHistoryTransactionItems2 != null) {
                            paymentHistoryTransactionItems2.setTxnTag(str2);
                            Iterator it3 = uTHViewModel.transactionHistoryItems.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    i11 = -1;
                                    break;
                                }
                                if (Intrinsics.areEqual(((PaymentHistoryTransactionItems) it3.next()).getSourceTxnId(), str)) {
                                    break;
                                }
                                i11++;
                            }
                            if (i11 != -1) {
                                ((PaymentHistoryTransactionItems) uTHViewModel.transactionHistoryItems.get(i11)).setTxnTag(str2);
                            }
                            uTHViewModel.gCEutX();
                        }
                    }
                } catch (Exception e10) {
                    Ac.HicDZW.zDWsfFRp(e10);
                }
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                mY3jR.dUI84(null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VaiTyLF) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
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
            return UTHViewModel.this.eexffCIX(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XR9Xco extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $filterSnapshot;
        final /* synthetic */ int $offset;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XR9Xco(JsonObject jsonObject, int i10, Continuation<? super XR9Xco> continuation) {
            super(2, continuation);
            this.$filterSnapshot = jsonObject;
            this.$offset = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new XR9Xco(this.$filterSnapshot, this.$offset, continuation);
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
            net.one97.paytm.passbook.uthlisting.domain.usercase.LNd998w lNd998wIvfTYNl = UTHViewModel.this.paymentHistoryUseCaseCollection.ivfTYNl();
            JsonObject jsonObject = this.$filterSnapshot;
            int i11 = this.$offset;
            UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) UTHViewModel.this._uthMetaData.getValue();
            this.label = 1;
            Object objEszJ2B0a = lNd998wIvfTYNl.eszJ2B0a(jsonObject, i11, uthSearchFilterMetaDataModel, this);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<ROakya>> continuation) {
            return ((XR9Xco) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.jU0WYe(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class YcaGN extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public YcaGN(Continuation<? super YcaGN> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.vzUOf(null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ZKBAd extends SuspendLambda implements Function2 {
        final /* synthetic */ String $sourceTxnId;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ZKBAd(String str, Continuation<? super ZKBAd> continuation) {
            super(2, continuation);
            this.$sourceTxnId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            ZKBAd zKBAd = UTHViewModel.this.new ZKBAd(this.$sourceTxnId, continuation);
            zKBAd.L$0 = obj;
            return zKBAd;
        }

        /* JADX WARN: Code duplicated, block: B:61:0x010e A[Catch: all -> 0x002d, Exception -> 0x0030, Merged into TryCatch #1 {all -> 0x002d, Exception -> 0x0030, blocks: (B:7:0x0028, B:58:0x0105, B:61:0x010e, B:63:0x0113, B:65:0x0120, B:67:0x014a, B:68:0x0152, B:71:0x0159, B:74:0x0168, B:73:0x0162, B:21:0x0079, B:22:0x0082, B:24:0x0089, B:26:0x0097, B:29:0x009d, B:31:0x00a3, B:36:0x00ad, B:37:0x00b6, B:39:0x00bc, B:52:0x00de, B:54:0x00e7, B:42:0x00cd, B:34:0x00aa), top: B:79:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:63:0x0113 A[Catch: all -> 0x002d, Exception -> 0x0030, Merged into TryCatch #1 {all -> 0x002d, Exception -> 0x0030, blocks: (B:7:0x0028, B:58:0x0105, B:61:0x010e, B:63:0x0113, B:65:0x0120, B:67:0x014a, B:68:0x0152, B:71:0x0159, B:74:0x0168, B:73:0x0162, B:21:0x0079, B:22:0x0082, B:24:0x0089, B:26:0x0097, B:29:0x009d, B:31:0x00a3, B:36:0x00ad, B:37:0x00b6, B:39:0x00bc, B:52:0x00de, B:54:0x00e7, B:42:0x00cd, B:34:0x00aa), top: B:79:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:65:0x0120 A[Catch: all -> 0x002d, Exception -> 0x0030, Merged into TryCatch #1 {all -> 0x002d, Exception -> 0x0030, blocks: (B:7:0x0028, B:58:0x0105, B:61:0x010e, B:63:0x0113, B:65:0x0120, B:67:0x014a, B:68:0x0152, B:71:0x0159, B:74:0x0168, B:73:0x0162, B:21:0x0079, B:22:0x0082, B:24:0x0089, B:26:0x0097, B:29:0x009d, B:31:0x00a3, B:36:0x00ad, B:37:0x00b6, B:39:0x00bc, B:52:0x00de, B:54:0x00e7, B:42:0x00cd, B:34:0x00aa), top: B:79:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:67:0x014a A[Catch: all -> 0x002d, Exception -> 0x0030, Merged into TryCatch #1 {all -> 0x002d, Exception -> 0x0030, blocks: (B:7:0x0028, B:58:0x0105, B:61:0x010e, B:63:0x0113, B:65:0x0120, B:67:0x014a, B:68:0x0152, B:71:0x0159, B:74:0x0168, B:73:0x0162, B:21:0x0079, B:22:0x0082, B:24:0x0089, B:26:0x0097, B:29:0x009d, B:31:0x00a3, B:36:0x00ad, B:37:0x00b6, B:39:0x00bc, B:52:0x00de, B:54:0x00e7, B:42:0x00cd, B:34:0x00aa), top: B:79:0x000a }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p349lb.MY3jR mY3jR;
            UTHViewModel uTHViewModel;
            String str;
            kotlinx.coroutines.QLaNltKD qLaNltKD;
            UTHViewModel uTHViewModel2;
            int i10;
            int i11;
            int i12;
            int i13;
            ROakya rOakya;
            int i14;
            int i15;
            PaymentHistoryTransactionItems paymentHistoryTransactionItemsEszJ2B0a;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i16 = this.label;
            boolean z10 = false;
            try {
                if (i16 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.QLaNltKD qLaNltKD2 = (kotlinx.coroutines.QLaNltKD) this.L$0;
                    p349lb.MY3jR mY3jR2 = UTHViewModel.this.mutexTxnListUpdate;
                    uTHViewModel = UTHViewModel.this;
                    str = this.$sourceTxnId;
                    this.L$0 = qLaNltKD2;
                    this.L$1 = mY3jR2;
                    this.L$2 = uTHViewModel;
                    this.L$3 = str;
                    this.label = 1;
                    if (mY3jR2.osx7Pl0E(null, this) != coroutine_suspended) {
                        qLaNltKD = qLaNltKD2;
                        mY3jR = mY3jR2;
                    }
                    return coroutine_suspended;
                }
                if (i16 == 1) {
                    String str2 = (String) this.L$3;
                    uTHViewModel = (UTHViewModel) this.L$2;
                    p349lb.MY3jR mY3jR3 = (p349lb.MY3jR) this.L$1;
                    kotlinx.coroutines.QLaNltKD qLaNltKD3 = (kotlinx.coroutines.QLaNltKD) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    mY3jR = mY3jR3;
                    qLaNltKD = qLaNltKD3;
                    str = str2;
                } else {
                    if (i16 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i14 = this.I$3;
                    i15 = this.I$2;
                    i13 = this.I$1;
                    i11 = this.I$0;
                    str = (String) this.L$3;
                    uTHViewModel2 = (UTHViewModel) this.L$2;
                    mY3jR = (p349lb.MY3jR) this.L$1;
                    qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                rOakya = (ROakya) obj;
                i12 = i15;
                i10 = i14;
                if (rOakya != null) {
                    rOakya.jdF33N();
                }
                if (rOakya != null) {
                    paymentHistoryTransactionItemsEszJ2B0a = p507qi.MY3jR.eszJ2B0a.eszJ2B0a(new Gson(), rOakya);
                    if (i13 != 0) {
                        net.one97.paytm.passbook.utility.Db8eU7XV.eszJ2B0a.eszJ2B0a(paymentHistoryTransactionItemsEszJ2B0a, uTHViewModel2.getIsGenericUTHPassbook());
                        net.one97.paytm.passbook.utility.RNKsLmd rNKsLmd = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a;
                        rNKsLmd.hOK23P5(paymentHistoryTransactionItemsEszJ2B0a, qLaNltKD, new Function0() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.Gyx10a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        });
                        rNKsLmd.ajI4U(paymentHistoryTransactionItemsEszJ2B0a, qLaNltKD, new Function0() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.NUIvmoc
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        });
                        uTHViewModel2.transactionListTemp.set(i10, new Mg.U080F(1, paymentHistoryTransactionItemsEszJ2B0a));
                        z10 = true;
                    }
                    if (i12 != 0) {
                        uTHViewModel2.transactionHistoryItems.set(i11, paymentHistoryTransactionItemsEszJ2B0a);
                        z10 = true;
                    }
                    uTHViewModel2.listNotifyEnabled = true;
                    if (i13 != 0 && z10) {
                        p657vh.MY3jR.eszJ2B0a.rjljd6i(str);
                        uTHViewModel2.gCEutX();
                    }
                }
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
                uTHViewModel2 = uTHViewModel;
                Iterator it2 = uTHViewModel2.transactionListTemp.iterator();
                i10 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i10 = -1;
                        break;
                    }
                    Mg.JmXmcSi jmXmcSiELbhX59K = ((Mg.U080F) it2.next()).eLbhX59K();
                    PaymentHistoryTransactionItems paymentHistoryTransactionItems = jmXmcSiELbhX59K instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) jmXmcSiELbhX59K : null;
                    if (Intrinsics.areEqual(paymentHistoryTransactionItems != null ? paymentHistoryTransactionItems.getSourceTxnId() : null, str)) {
                        break;
                    }
                    i10++;
                }
                Iterator it3 = uTHViewModel2.transactionHistoryItems.iterator();
                i11 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        i11 = -1;
                        break;
                    }
                    if (Intrinsics.areEqual(((PaymentHistoryTransactionItems) it3.next()).getSourceTxnId(), str)) {
                        break;
                    }
                    i11++;
                }
                int i17 = i10 != -1 ? 1 : 0;
                i12 = i11 != -1 ? 1 : 0;
                if (i17 != 0 || i12 != 0) {
                    uTHViewModel2.listNotifyEnabled = false;
                    net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = uTHViewModel2.uthListingCacheRules;
                    if (aAnYcst != null) {
                        this.L$0 = qLaNltKD;
                        this.L$1 = mY3jR;
                        this.L$2 = uTHViewModel2;
                        this.L$3 = str;
                        this.I$0 = i11;
                        this.I$1 = i17;
                        this.I$2 = i12;
                        this.I$3 = i10;
                        this.label = 2;
                        Object objRjljd6i = aAnYcst.rjljd6i(str, this);
                        if (objRjljd6i != coroutine_suspended) {
                            i13 = i17;
                            obj = objRjljd6i;
                            i14 = i10;
                            i15 = i12;
                            rOakya = (ROakya) obj;
                            i12 = i15;
                            i10 = i14;
                        }
                        return coroutine_suspended;
                    }
                    i13 = i17;
                    rOakya = null;
                    if (rOakya != null) {
                        rOakya.jdF33N();
                    }
                    if (rOakya != null) {
                        paymentHistoryTransactionItemsEszJ2B0a = p507qi.MY3jR.eszJ2B0a.eszJ2B0a(new Gson(), rOakya);
                        if (i13 != 0) {
                            net.one97.paytm.passbook.utility.Db8eU7XV.eszJ2B0a.eszJ2B0a(paymentHistoryTransactionItemsEszJ2B0a, uTHViewModel2.getIsGenericUTHPassbook());
                            net.one97.paytm.passbook.utility.RNKsLmd rNKsLmd2 = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a;
                            rNKsLmd2.hOK23P5(paymentHistoryTransactionItemsEszJ2B0a, qLaNltKD, new Function0() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.Gyx10a
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            });
                            rNKsLmd2.ajI4U(paymentHistoryTransactionItemsEszJ2B0a, qLaNltKD, new Function0() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.NUIvmoc
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            });
                            uTHViewModel2.transactionListTemp.set(i10, new Mg.U080F(1, paymentHistoryTransactionItemsEszJ2B0a));
                            z10 = true;
                        }
                        if (i12 != 0) {
                            uTHViewModel2.transactionHistoryItems.set(i11, paymentHistoryTransactionItemsEszJ2B0a);
                            z10 = true;
                        }
                        uTHViewModel2.listNotifyEnabled = true;
                        if (i13 != 0) {
                            p657vh.MY3jR.eszJ2B0a.rjljd6i(str);
                            uTHViewModel2.gCEutX();
                        }
                    }
                }
            } catch (Exception e10) {
                uTHViewModel2.listNotifyEnabled = true;
                Ac.HicDZW.zDWsfFRp(e10);
            } finally {
                mY3jR.dUI84(null);
            }
            Unit unit2 = Unit.INSTANCE;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((ZKBAd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ZQB7k extends SuspendLambda implements Function2 {
        int label;

        public ZQB7k(Continuation<? super ZQB7k> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UTHViewModel.this.new ZQB7k(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = UTHViewModel.this.uthListingCacheRules;
                if (aAnYcst == null) {
                    return null;
                }
                this.label = 1;
                obj = aAnYcst.nyeBEo(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (Integer) obj;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((ZQB7k) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ZTkvew3 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public ZTkvew3(Continuation<? super ZTkvew3> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.fuOP47Cb(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ZnYtB8l extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public ZnYtB8l(Continuation<? super ZnYtB8l> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UTHViewModel.this.n9X1Hwmn(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UTHViewModel(net.one97.paytm.passbook.uthlisting.domain.usercase.Lx1jI paymentHistoryUseCaseCollection, p477pi.MY3jR mapperSeedingItemController, Bh.MY3jR rolloutManager, kotlinx.coroutines.UjGBKKw dispatcherIo, kotlinx.coroutines.UjGBKKw dispatcherMain, kotlinx.coroutines.UjGBKKw dispatcherDefault, Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(paymentHistoryUseCaseCollection, "paymentHistoryUseCaseCollection");
        Intrinsics.checkNotNullParameter(mapperSeedingItemController, "mapperSeedingItemController");
        Intrinsics.checkNotNullParameter(rolloutManager, "rolloutManager");
        Intrinsics.checkNotNullParameter(dispatcherIo, "dispatcherIo");
        Intrinsics.checkNotNullParameter(dispatcherMain, "dispatcherMain");
        Intrinsics.checkNotNullParameter(dispatcherDefault, "dispatcherDefault");
        Intrinsics.checkNotNullParameter(application, "application");
        this.paymentHistoryUseCaseCollection = paymentHistoryUseCaseCollection;
        this.mapperSeedingItemController = mapperSeedingItemController;
        this.rolloutManager = rolloutManager;
        this.dispatcherIo = dispatcherIo;
        this.dispatcherMain = dispatcherMain;
        this.dispatcherDefault = dispatcherDefault;
        this.SF_BANNER_POSITION = 1;
        this.uthSourceScreen = net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME;
        this._uthItemList = new androidx.lifecycle.AfGFIA();
        this._sessionTimeoutErrorLiveData = new androidx.lifecycle.AfGFIA();
        this._isShowBottomProgress = new androidx.lifecycle.AfGFIA();
        this._isLoadingBoolean = new androidx.lifecycle.AfGFIA(Boolean.FALSE);
        this._uthStatusDiff = new androidx.lifecycle.AfGFIA(new ArrayList());
        this._uthMetaData = new androidx.lifecycle.AfGFIA();
        this._validChatEventLiveData = new androidx.lifecycle.AfGFIA();
        this._refreshStripState = new androidx.lifecycle.AfGFIA(Mg.JQAVH.IDLE);
        this.customerID = "";
        this.txnHeaderDate = "";
        this.transactionHistoryItems = new CopyOnWriteArrayList();
        this.transactionListTemp = new CopyOnWriteArrayList();
        this.uthRefreshEventModel = new Ig.LNd998w(0, 0, 0, 7, null);
        this.isRefreshingBoolean = true;
        this.isSfEnabled = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(UTHViewModel.rIHX3());
            }
        });
        this.mapperInfoConfig = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UTHViewModel.pJRO5();
            }
        });
        this.downloadStatementEnabled = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(UTHViewModel.x2wCHV());
            }
        });
        this.isSpendSummaryEnabledGTM = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(UTHViewModel.yTL1Gt(this.njNibPNp));
            }
        });
        this.isSpendBarEnabledGTM = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(UTHViewModel.fhDfH(this.njNibPNp));
            }
        });
        this.isSpendAnalyticsRevampGTM = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(UTHViewModel.pLwVUFgf(this.njNibPNp));
            }
        });
        this.isGenericUTHPassbook = true;
        this.mutexSearchAPI = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
        this.mutexTxnListUpdate = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
        this.mutexDeltaResponse = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
        this.autoRefreshConfig = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UTHViewModel.dalcauvV();
            }
        });
        this._identifierCount = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a("");
        this._vmEvents = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(null);
        this._responseLiveDataHideUnHide = new androidx.lifecycle.AfGFIA();
        this.listNotifyEnabled = true;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._ppsOfflinePendingTxnCntPulse = aliKj1IAXYSYCVY;
        this.ppsOfflinePendingTxnCntPulse = kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
        this.chatEventReceived = new HashSet();
    }

    public static /* synthetic */ Object aVvcBYIN(UTHViewModel uTHViewModel, String str, String str2, Integer num, int i10, Gh.MY3jR mY3jR, boolean z10, boolean z11, JsonObject jsonObject, Continuation continuation, int i11, Object obj) {
        return uTHViewModel.jHZuq(str, str2, num, i10, mY3jR, z10, (i11 & 64) != 0 ? true : z11, jsonObject, continuation);
    }

    public static /* synthetic */ void aunfN(UTHViewModel uTHViewModel, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        uTHViewModel.gzG2nSGx(z10, z11, z12);
    }

    public static final boolean b1ifR025(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean cVvgdo(ROakya rOakya, Mg.U080F u080f) {
        if (u080f.zDWsfFRp() != 1) {
            return false;
        }
        Mg.JmXmcSi jmXmcSiELbhX59K = u080f.eLbhX59K();
        Intrinsics.checkNotNull(jmXmcSiELbhX59K, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems");
        return Intrinsics.areEqual(((PaymentHistoryTransactionItems) jmXmcSiELbhX59K).getTxnId(), rOakya.f4bPf());
    }

    public static final boolean d2pAT(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final AutoRefreshConfig dalcauvV() {
        return GTMLoader.eszJ2B0a.oZ7qYn();
    }

    public static /* synthetic */ Object egwiL(UTHViewModel uTHViewModel, ArrayList arrayList, ArrayList arrayList2, boolean z10, JsonObject jsonObject, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return uTHViewModel.jac3rpKK(arrayList, arrayList2, z10, jsonObject, continuation);
    }

    public static final boolean fhDfH(UTHViewModel uTHViewModel) {
        return uTHViewModel.rolloutManager.aXYSYCVY("SpendBar");
    }

    public static /* synthetic */ void gmzPK(UTHViewModel uTHViewModel, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        uTHViewModel.vo5p9AUA(z10, z11);
    }

    public static /* synthetic */ void h8vFiYqL(UTHViewModel uTHViewModel, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel, Mg.JQAVH jqavh, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            jqavh = null;
        }
        uTHViewModel.ymaVJO(uthSearchFilterMetaDataModel, jqavh);
    }

    public static final Unit hPPIn(UTHViewModel uTHViewModel, ArrayList arrayList, JsonObject jsonObject) {
        uTHViewModel.vX83xAS8(arrayList, true, jsonObject);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object hvhb3(UTHViewModel uTHViewModel, long j10, Mg.W7Cnq5 w7Cnq5, boolean z10, boolean z11, boolean z12, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        if ((i10 & 16) != 0) {
            z12 = true;
        }
        return uTHViewModel.jbLylZb7(j10, w7Cnq5, z10, z11, z12, continuation);
    }

    public static /* synthetic */ Object i2VlO(UTHViewModel uTHViewModel, CJRCommonNetworkCall.VerticalId verticalId, JsonObject jsonObject, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            verticalId = null;
        }
        return uTHViewModel.dNE3s(verticalId, jsonObject, continuation);
    }

    public static /* synthetic */ void jMJwZ(UTHViewModel uTHViewModel, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function0 = null;
        }
        uTHViewModel.kZTVc(function0);
    }

    public static /* synthetic */ Object jjhZYMmG(UTHViewModel uTHViewModel, JsonObject jsonObject, boolean z10, boolean z11, boolean z12, int i10, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        if ((i11 & 16) != 0) {
            i10 = 0;
        }
        return uTHViewModel.iAc5tE(jsonObject, z10, z11, z12, i10, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void mMP995(int index) {
        int size = this.transactionListTemp.size();
        int i10 = index - 1;
        if (i10 < 0 || i10 >= size || ((Mg.U080F) this.transactionListTemp.get(i10)).zDWsfFRp() != 0) {
            return;
        }
        Mg.U080F u080f = (Mg.U080F) this.transactionListTemp.get(i10);
        if (index < 0 || index >= this.transactionListTemp.size() || ((Mg.U080F) this.transactionListTemp.get(index)).zDWsfFRp() == 0 || ((Mg.U080F) this.transactionListTemp.get(index)).zDWsfFRp() == 21) {
            this.transactionListTemp.remove(u080f);
        }
    }

    public static /* synthetic */ void nQhc4EwB(UTHViewModel uTHViewModel, boolean z10, JsonObject jsonObject, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        uTHViewModel.sKXAQ1t(z10, jsonObject);
    }

    public static /* synthetic */ void nZssKt(UTHViewModel uTHViewModel, String str, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        uTHViewModel.zJbzlQN(str, j10, z10);
    }

    public static /* synthetic */ void p6iT88D(UTHViewModel uTHViewModel, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        uTHViewModel.iSYsk6K(z10);
    }

    public static final p080ch.MY3jR pJRO5() {
        return GTMLoader.eszJ2B0a.sVizei();
    }

    public static final boolean pLwVUFgf(UTHViewModel uTHViewModel) {
        return uTHViewModel.rolloutManager.aXYSYCVY("SpendAnalyticsRevampV2");
    }

    public static /* synthetic */ void puVo4fuE(UTHViewModel uTHViewModel, String str, JsonObject jsonObject, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "-1";
        }
        uTHViewModel.p7HVIC(str, jsonObject);
    }

    public static final boolean qOG2riO(int i10, Mg.U080F u080f) {
        return u080f.zDWsfFRp() == i10;
    }

    public static final boolean rIHX3() {
        return GTMLoader.eszJ2B0a.ax4dV() == Mg.SFMiYa.BELOW_SEARCH_BAR.getValue();
    }

    public static /* synthetic */ Object tsmgBj0M(UTHViewModel uTHViewModel, boolean z10, p263ii.MY3jR mY3jR, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return uTHViewModel.ovlLw(z10, mY3jR, continuation);
    }

    public static /* synthetic */ Object unpHX(UTHViewModel uTHViewModel, JsonObject jsonObject, List list, List list2, boolean z10, boolean z11, boolean z12, boolean z13, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = null;
        }
        List list3 = list;
        if ((i10 & 4) != 0) {
            list2 = new ArrayList();
        }
        return uTHViewModel.c7YX1WU9(jsonObject, list3, list2, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? false : z11, (i10 & 32) != 0 ? false : z12, z13, continuation);
    }

    public static /* synthetic */ void v89owQ(UTHViewModel uTHViewModel, JsonObject jsonObject, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        uTHViewModel.cYUiV(jsonObject, z10);
    }

    public static final boolean x2wCHV() {
        return GTMLoader.eszJ2B0a.eTQUrp();
    }

    public static final boolean yTL1Gt(UTHViewModel uTHViewModel) {
        return uTHViewModel.rolloutManager.aXYSYCVY("MonthlySpends");
    }

    public static /* synthetic */ Object z4RQA(UTHViewModel uTHViewModel, int i10, JsonObject jsonObject, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return uTHViewModel.hE6Cgm(i10, jsonObject, continuation);
    }

    public final void aYNvW() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, new D4KLUvX(null), 2, null);
    }

    public final void adXMZ(boolean hasNetworkConnection) {
        JsonObject jsonObject = this.queryParamDefault;
        if (Intrinsics.areEqual(this._isShowBottomProgress.getValue(), Boolean.FALSE)) {
            IDClkQ0 iDClkQ0 = this.jobFetchMoreData;
            if (iDClkQ0 != null) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            this.jobFetchMoreData = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new VI3TfJlk(jsonObject, hasNetworkConnection, null), 3, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0036  */
    public final void bBHqyf(ArrayList deltaApiData) {
        boolean z10;
        p477pi.HicDZW hicDZW = p477pi.HicDZW.eszJ2B0a;
        long jYxejkub = hicDZW.yxejkub();
        long jEszJ2B0a = net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.eszJ2B0a();
        hicDZW.d3penA(jEszJ2B0a);
        if (jYxejkub != -1) {
            long minutes = TimeUnit.MILLISECONDS.toMinutes(jEszJ2B0a - jYxejkub);
            GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
            if (minutes > gTMLoader.yRhi0ouT() || !gTMLoader.supclA() || deltaApiData.size() <= 0) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = true;
        }
        Iterator it2 = deltaApiData.iterator();
        while (it2.hasNext()) {
            ((PaymentHistoryTransactionItems) it2.next()).setAnimate(z10);
        }
    }

    public final Object bHQIPFRl(List list, JsonObject jsonObject, Continuation continuation) {
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            List listAXYSYCVY = p507qi.MY3jR.eszJ2B0a.aXYSYCVY(list);
            Intrinsics.checkNotNull(listAXYSYCVY, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems>");
            ArrayList arrayList = (ArrayList) listAXYSYCVY;
            if (this.transactionListTemp.isEmpty()) {
                gSaZIdj();
            }
            this.transactionHistoryItems.addAll(arrayList);
            vX83xAS8(arrayList, false, jsonObject);
        }
        return Unit.INSTANCE;
    }

    public final void bJqVw() {
        try {
            if (jm5yZfKh()) {
                this.transactionListTemp.add(this.SF_BANNER_POSITION, new Mg.U080F(25, new Mg.MY3jR(GTMLoader.eszJ2B0a.asrpyB(), -1, null, null, 0, 28, null)));
            }
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void baCZg(Mg.W7Cnq5 headerItem, Mg.H8UuVVi spendSummaryState, boolean isFromPolling, MonthlySpendBar monthlySpendBar) {
        try {
            Mg.W7Cnq5 w7Cnq5Copy$default = Mg.W7Cnq5.copy$default(headerItem, null, 0L, spendSummaryState, monthlySpendBar, 3, null);
            Iterator it2 = this.transactionListTemp.iterator();
            int i10 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i10 = -1;
                    break;
                }
                Mg.JmXmcSi jmXmcSiELbhX59K = ((Mg.U080F) it2.next()).eLbhX59K();
                Mg.W7Cnq5 w7Cnq5 = jmXmcSiELbhX59K instanceof Mg.W7Cnq5 ? (Mg.W7Cnq5) jmXmcSiELbhX59K : null;
                if (Intrinsics.areEqual(w7Cnq5 != null ? w7Cnq5.getTxnDate() : null, headerItem.getTxnDate())) {
                    break;
                } else {
                    i10++;
                }
            }
            headerItem.getTxnDate();
            this.transactionListTemp.size();
            Mg.JmXmcSi jmXmcSiELbhX59K2 = ((Mg.U080F) this.transactionListTemp.get(i10)).eLbhX59K();
            Mg.W7Cnq5 w7Cnq6 = jmXmcSiELbhX59K2 instanceof Mg.W7Cnq5 ? (Mg.W7Cnq5) jmXmcSiELbhX59K2 : null;
            if (w7Cnq6 != null) {
                w7Cnq6.getTxnDate();
            }
            w7Cnq5Copy$default.getTxnDate();
            if (i10 < this.transactionListTemp.size()) {
                Mg.JmXmcSi jmXmcSiELbhX59K3 = ((Mg.U080F) this.transactionListTemp.get(i10)).eLbhX59K();
                Mg.W7Cnq5 w7Cnq7 = jmXmcSiELbhX59K3 instanceof Mg.W7Cnq5 ? (Mg.W7Cnq5) jmXmcSiELbhX59K3 : null;
                if (Intrinsics.areEqual(w7Cnq7 != null ? w7Cnq7.getTxnDate() : null, w7Cnq5Copy$default.getTxnDate())) {
                    ((Mg.U080F) this.transactionListTemp.get(i10)).ivfTYNl(w7Cnq5Copy$default);
                    gCEutX();
                    i1TWm(spendSummaryState, isFromPolling, w7Cnq5Copy$default.getTxnDate());
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final boolean bx8pGa(long fromUpdatedDate) {
        long jEszJ2B0a = net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.eszJ2B0a() - fromUpdatedDate;
        int iQCP0O = GTMLoader.eszJ2B0a.qCP0O();
        return iQCP0O > 0 && TimeUnit.MILLISECONDS.toMinutes(jEszJ2B0a) >= ((long) iQCP0O);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x010e, code lost:
    
        if (r14.cOkM2(r4, r8, r6, (java.util.ArrayList) r7, r9, r23, r11) == r2) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x015b, code lost:
    
        if (egwiL(r14, r1, (java.util.ArrayList) r7, false, r23, r11, 4, null) == r2) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v4, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v4, types: [T, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c7YX1WU9(com.google.gson.JsonObject r19, java.util.List r20, java.util.List r21, boolean r22, boolean r23, boolean r24, boolean r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.c7YX1WU9(com.google.gson.JsonObject, java.util.List, java.util.List, boolean, boolean, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String c7h0nDNJ() {
        String localisedString = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getLocalisedString(getApplication(), "mapper_seeding_info_type" + ioVdxLDA().getType() + "_title");
        if (localisedString != null) {
            return localisedString;
        }
        String string = getApplication().getString(net.one97.paytm.passbook.Gyx10a.pb_mapper_seeding_info_type1_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object cD2sVQK(long j10, Mg.W7Cnq5 w7Cnq5, Continuation continuation) {
        U080F u080f;
        Object next;
        if (continuation instanceof U080F) {
            u080f = (U080F) continuation;
            int i10 = u080f.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                u080f.label = i10 - Integer.MIN_VALUE;
            } else {
                u080f = new U080F(continuation);
            }
        } else {
            u080f = new U080F(continuation);
        }
        U080F u080f2 = u080f;
        Object objEszJ2B0a = u080f2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = u080f2.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objEszJ2B0a);
                if (!xKNXp() || !lMYBjm1Z()) {
                    return null;
                }
                Iterator it2 = this.transactionListTemp.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (((Mg.U080F) next).zDWsfFRp() != 0);
                Mg.U080F u080f3 = (Mg.U080F) next;
                Mg.JmXmcSi jmXmcSiELbhX59K = u080f3 != null ? u080f3.eLbhX59K() : null;
                Mg.W7Cnq5 w7Cnq6 = jmXmcSiELbhX59K instanceof Mg.W7Cnq5 ? (Mg.W7Cnq5) jmXmcSiELbhX59K : null;
                if (w7Cnq6 == null || w7Cnq6.getTxnTimemillis() != w7Cnq5.getTxnTimemillis()) {
                    w7Cnq5.getTxnDate();
                    return null;
                }
                Pair pairAsrpyB = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a.asrpyB(j10);
                net.one97.paytm.passbook.uthlisting.domain.usercase.XbU7b xbU7bQLLw0g = this.paymentHistoryUseCaseCollection.qLLw0g();
                String string = getApplication().getString(net.one97.paytm.passbook.Gyx10a.pb_spend_bar_others);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                boolean zJG3Kcwxd = jG3Kcwxd();
                u080f2.label = 1;
                objEszJ2B0a = xbU7bQLLw0g.eszJ2B0a(pairAsrpyB, true, true, string, zJG3Kcwxd, u080f2);
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objEszJ2B0a);
            }
            return (MonthlySpendBar) objEszJ2B0a;
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x012f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0149  */
    /* JADX WARN: Code duplicated, block: B:62:0x0150 A[Catch: CancellationException -> 0x0064, TRY_LEAVE, TryCatch #6 {CancellationException -> 0x0064, blocks: (B:23:0x005f, B:28:0x0073, B:60:0x014c, B:62:0x0150, B:84:0x019a), top: B:101:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0164  */
    /* JADX WARN: Code duplicated, block: B:68:0x0169 A[Catch: all -> 0x0173, TryCatch #0 {all -> 0x0173, blocks: (B:66:0x0165, B:68:0x0169, B:70:0x016f, B:73:0x0177, B:76:0x0189), top: B:92:0x0165 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x016f A[Catch: all -> 0x0173, TryCatch #0 {all -> 0x0173, blocks: (B:66:0x0165, B:68:0x0169, B:70:0x016f, B:73:0x0177, B:76:0x0189), top: B:92:0x0165 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0177 A[Catch: all -> 0x0173, TryCatch #0 {all -> 0x0173, blocks: (B:66:0x0165, B:68:0x0169, B:70:0x016f, B:73:0x0177, B:76:0x0189), top: B:92:0x0165 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0189 A[Catch: all -> 0x0173, TRY_LEAVE, TryCatch #0 {all -> 0x0173, blocks: (B:66:0x0165, B:68:0x0169, B:70:0x016f, B:73:0x0177, B:76:0x0189), top: B:92:0x0165 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:84:0x019a A[Catch: CancellationException -> 0x0064, TRY_ENTER, TRY_LEAVE, TryCatch #6 {CancellationException -> 0x0064, blocks: (B:23:0x005f, B:28:0x0073, B:60:0x014c, B:62:0x0150, B:84:0x019a), top: B:101:0x002b }] */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0186, code lost:
    
        if (r8.ytgMq(r6, r2) == r3) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object cOkM2(boolean r19, boolean r20, java.util.ArrayList r21, java.util.ArrayList r22, long r23, com.google.gson.JsonObject r25, kotlin.coroutines.Continuation r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.cOkM2(boolean, boolean, java.util.ArrayList, java.util.ArrayList, long, com.google.gson.JsonObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void cVesuPTl(String str) {
        this.openSourceOfPassbook = str;
    }

    public final void cYUiV(JsonObject filterSnapshot, boolean hitApiForceFully) {
        if (hitApiForceFully || filterSnapshot == null || this.uthSourceScreen == net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.UPI_PASSBOOK) {
            puVo4fuE(this, null, filterSnapshot, 1, null);
            jeZdGEk();
        }
    }

    public final kotlinx.coroutines.flow.CWlPQz9u ca3iT() {
        return this._vmEvents;
    }

    public final void cb8NZGY() {
        Iterator it2 = this.transactionListTemp.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Mg.U080F u080f = (Mg.U080F) it2.next();
            if (u080f.zDWsfFRp() == 2) {
                this.transactionListTemp.remove(u080f);
            }
        }
    }

    public final boolean csdTuPIG() {
        return ((Boolean) this.downloadStatementEnabled.getValue()).booleanValue();
    }

    public final Mg.U080F d1Kf5() {
        String strC7h0nDNJ = c7h0nDNJ();
        String strWAaBOFLE = wAaBOFLE();
        String deepLink = ioVdxLDA().getDeepLink();
        if (deepLink == null) {
            deepLink = "";
        }
        String imageUrl = ioVdxLDA().getImageUrl();
        if (imageUrl == null) {
            imageUrl = "https://tpap-logo.paytm.com/passbook/app/mapper_widget.png";
        }
        return new Mg.U080F(24, new Mg.RFQ3AA8(strC7h0nDNJ, strWAaBOFLE, imageUrl, deepLink));
    }

    public final void dJso1() {
        this.noOfPendingTransactionsBeforeRefresh = 0;
        this.addedTxn = 0;
        this.totalTxn = 0;
        this.uthRefreshEventModel = new Ig.LNd998w(0, 0, 0, 7, null);
    }

    public final Object dNE3s(CJRCommonNetworkCall.VerticalId verticalId, JsonObject jsonObject, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.dispatcherIo, new IMpOqqn(jsonObject, verticalId, null), continuation);
    }

    public final boolean dPwO8aR() {
        return p477pi.HicDZW.eszJ2B0a.oyaOvpOs() == null;
    }

    public final boolean dUMDR3(int type) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.transactionListTemp;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            if (((Mg.U080F) it2.next()).zDWsfFRp() == type) {
                return true;
            }
        }
        return false;
    }

    public final void dq5uT66(net.one97.paytm.passbook.uthlisting.ui.view.MY3jR sourceScreen) {
        Intrinsics.checkNotNullParameter(sourceScreen, "sourceScreen");
        this.mapperSeedingItemController.aXYSYCVY(sourceScreen);
    }

    public final int dqdxF() {
        return (qIFPdAS() ? this.SF_BANNER_POSITION : 0) + 1;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0158 A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:19:0x005c, B:48:0x0154, B:50:0x0158, B:53:0x0160, B:55:0x016f, B:57:0x0173, B:59:0x017b, B:61:0x017f, B:24:0x0080, B:40:0x0122, B:42:0x012c, B:44:0x0132, B:64:0x0188, B:66:0x018e, B:68:0x0194), top: B:84:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:51:0x015d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0160 A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:19:0x005c, B:48:0x0154, B:50:0x0158, B:53:0x0160, B:55:0x016f, B:57:0x0173, B:59:0x017b, B:61:0x017f, B:24:0x0080, B:40:0x0122, B:42:0x012c, B:44:0x0132, B:64:0x0188, B:66:0x018e, B:68:0x0194), top: B:84:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:55:0x016f A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:19:0x005c, B:48:0x0154, B:50:0x0158, B:53:0x0160, B:55:0x016f, B:57:0x0173, B:59:0x017b, B:61:0x017f, B:24:0x0080, B:40:0x0122, B:42:0x012c, B:44:0x0132, B:64:0x0188, B:66:0x018e, B:68:0x0194), top: B:84:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0172  */
    /* JADX WARN: Code duplicated, block: B:59:0x017b A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:19:0x005c, B:48:0x0154, B:50:0x0158, B:53:0x0160, B:55:0x016f, B:57:0x0173, B:59:0x017b, B:61:0x017f, B:24:0x0080, B:40:0x0122, B:42:0x012c, B:44:0x0132, B:64:0x0188, B:66:0x018e, B:68:0x0194), top: B:84:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:60:0x017e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0193  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01bf, code lost:
    
        if (r14.jbLylZb7(r4, r6, r0, true, r9, r8) == r2) goto L73;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e6J7pX(long r20, Mg.W7Cnq5 r22, java.lang.String r23, kotlin.coroutines.Continuation r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.e6J7pX(long, Mg.W7Cnq5, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eexffCIX(List list, Continuation continuation) {
        W7Cnq5 w7Cnq5;
        Ref.BooleanRef booleanRef;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object obj = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            kotlinx.coroutines.UjGBKKw ujGBKKw = this.dispatcherIo;
            GU39Hcg gU39Hcg = new GU39Hcg(list, booleanRef2, this, null);
            w7Cnq5.L$0 = booleanRef2;
            w7Cnq5.label = 1;
            if (kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, gU39Hcg, w7Cnq5) == coroutine_suspended) {
                return coroutine_suspended;
            }
            booleanRef = booleanRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = (Ref.BooleanRef) w7Cnq5.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(booleanRef.element);
    }

    public final void f65E22u() {
        if (GTMLoader.eszJ2B0a.lJEvO()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, new HicDZW(null), 2, null);
        }
    }

    public final void f6F84m(boolean enabled) {
        this.uthFilterLogoEnabledBoolean = enabled;
    }

    public final p477pi.LNd998w fRUMnd() {
        if (MY3jR.eszJ2B0a[this.uthSourceScreen.ordinal()] == 1) {
            return this.isCCupi ? p477pi.LNd998w.UPI_CC_PB : p477pi.LNd998w.UPI_PB;
        }
        return p477pi.LNd998w.PB_HOME;
    }

    public final void fUgw8K(Mg.U080F item) {
        Mg.JmXmcSi jmXmcSiELbhX59K;
        if (xKNXp()) {
            if (item != null) {
                try {
                    jmXmcSiELbhX59K = item.eLbhX59K();
                } catch (Exception e10) {
                    Ac.HicDZW.zDWsfFRp(e10);
                    return;
                }
            } else {
                jmXmcSiELbhX59K = null;
            }
            PaymentHistoryTransactionItems paymentHistoryTransactionItems = jmXmcSiELbhX59K instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) jmXmcSiELbhX59K : null;
            if (paymentHistoryTransactionItems != null) {
                net.one97.paytm.passbook.utility.JQAVH jqavh = net.one97.paytm.passbook.utility.JQAVH.rtsRj;
                Long txnDate = paymentHistoryTransactionItems.getTxnDate();
                String string = StringsKt.trim((CharSequence) net.one97.paytm.passbook.utility.NUIvmoc.kOOHmYh(jqavh.cD2sVQK(txnDate != null ? txnDate.longValue() : 0L, "MMMM yyyy"))).toString();
                Long txnDate2 = paymentHistoryTransactionItems.getTxnDate();
                nZssKt(this, string, txnDate2 != null ? txnDate2.longValue() : 0L, false, 4, null);
            }
        }
    }

    /* JADX INFO: renamed from: fdmP9GD, reason: from getter */
    public final Ig.LNd998w getUthRefreshEventModel() {
        return this.uthRefreshEventModel;
    }

    public final void fgJ48(boolean hasNetworkConnection, int refreshDelay) {
        aunfN(this, true, false, false, 6, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new JmXmcSi(this.queryParamDefault, hasNetworkConnection, refreshDelay, null), 3, null);
    }

    public final void fhuc3(Mg.JQAVH state) {
        Object next;
        try {
            Objects.toString(state);
            if (pdXyh7Bq().getValue() != state) {
                if (pdXyh7Bq().getValue() != Mg.JQAVH.IDLE || state == Mg.JQAVH.REFRESHING) {
                    Iterator it2 = this.transactionListTemp.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (((Mg.U080F) next).zDWsfFRp() != 3);
                    if (((Mg.U080F) next) != null) {
                        this._refreshStripState.postValue(state);
                        ymaVJO((UthSearchFilterMetaDataModel) this._uthMetaData.getValue(), state);
                        if (state == Mg.JQAVH.SUCCESS || state == Mg.JQAVH.FAILED) {
                            v8p4FNN();
                        } else if (state == Mg.JQAVH.IDLE) {
                            this._validChatEventLiveData.postValue(Boolean.FALSE);
                        }
                        Objects.toString(state);
                    }
                }
            }
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void fl0uGCpi(String str) {
        this.locale = str;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009a  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a8, code lost:
    
        if (r9.aXYSYCVY(r0) == r1) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object fuOP47Cb(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.ZTkvew3
            if (r0 == 0) goto L13
            r0 = r9
            net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel$ZTkvew3 r0 = (net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.ZTkvew3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel$ZTkvew3 r0 = new net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel$ZTkvew3
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L4b
            if (r2 == r6) goto L43
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lab
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L39:
            int r2 = r0.I$0
            java.lang.Object r5 = r0.L$0
            net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel r5 = (net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8a
        L43:
            java.lang.Object r2 = r0.L$0
            net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel r2 = (net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L69
        L4b:
            kotlin.ResultKt.throwOnFailure(r9)
            net.one97.paytm.passbook.utility.GTMLoader r9 = net.one97.paytm.passbook.utility.GTMLoader.eszJ2B0a
            boolean r9 = r9.ytuWpJ()
            if (r9 == 0) goto L91
            kotlinx.coroutines.UjGBKKw r9 = r8.dispatcherIo
            net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel$ZQB7k r2 = new net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel$ZQB7k
            r2.<init>(r3)
            r0.L$0 = r8
            r0.label = r6
            java.lang.Object r9 = kotlinx.coroutines.HicDZW.dUI84(r9, r2, r0)
            if (r9 != r1) goto L68
            goto Laa
        L68:
            r2 = r8
        L69:
            java.lang.Integer r9 = (java.lang.Integer) r9
            if (r9 == 0) goto L72
            int r9 = r9.intValue()
            goto L73
        L72:
            r9 = 0
        L73:
            if (r9 <= 0) goto L92
            kotlinx.coroutines.flow.AliKj1I r6 = r2._ppsOfflinePendingTxnCntPulse
            java.lang.String r7 = java.lang.String.valueOf(r9)
            r0.L$0 = r2
            r0.I$0 = r9
            r0.label = r5
            java.lang.Object r5 = r6.emit(r7, r0)
            if (r5 != r1) goto L88
            goto Laa
        L88:
            r5 = r2
            r2 = r9
        L8a:
            vh.MY3jR r9 = p657vh.MY3jR.eszJ2B0a
            r9.ivfTYNl(r2)
            r2 = r5
            goto L92
        L91:
            r2 = r8
        L92:
            net.one97.paytm.passbook.utility.GTMLoader r9 = net.one97.paytm.passbook.utility.GTMLoader.eszJ2B0a
            boolean r9 = r9.mtvoSHYx()
            if (r9 == 0) goto Lae
            net.one97.paytm.passbook.uthlisting.domain.usercase.Lx1jI r9 = r2.paymentHistoryUseCaseCollection
            net.one97.paytm.passbook.uthlisting.domain.usercase.RFQ3AA8 r9 = r9.zDWsfFRp()
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r9 = r9.aXYSYCVY(r0)
            if (r9 != r1) goto Lab
        Laa:
            return r1
        Lab:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        Lae:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.fuOP47Cb(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ae A[Catch: Exception -> 0x00ba, TryCatch #0 {Exception -> 0x00ba, blocks: (B:27:0x0070, B:28:0x007a, B:30:0x0080, B:32:0x0088, B:33:0x008b, B:35:0x0096, B:38:0x00a0, B:40:0x00ae, B:42:0x00b3), top: B:65:0x0070 }] */
    public final void gCEutX() {
        if (this.listNotifyEnabled) {
            CollectionsKt.distinct(this.transactionListTemp);
            CopyOnWriteArrayList copyOnWriteArrayList = this.transactionListTemp;
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            boolean z10 = false;
            for (Object obj : copyOnWriteArrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Mg.U080F u080f = (Mg.U080F) obj;
                Mg.JmXmcSi jmXmcSiELbhX59K = u080f.eLbhX59K();
                PaymentHistoryTransactionItems paymentHistoryTransactionItems = jmXmcSiELbhX59K instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) jmXmcSiELbhX59K : null;
                boolean zAreEqual = paymentHistoryTransactionItems != null ? Intrinsics.areEqual(paymentHistoryTransactionItems.isHiddenTxn(), Boolean.TRUE) : false;
                if (!z10 && (u080f.eLbhX59K() instanceof PaymentHistoryTransactionItems) && !zAreEqual) {
                    Mg.JmXmcSi jmXmcSiELbhX59K2 = u080f.eLbhX59K();
                    Intrinsics.checkNotNull(jmXmcSiELbhX59K2, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems");
                    z10 = true;
                    ((PaymentHistoryTransactionItems) jmXmcSiELbhX59K2).setShowTooltipAnim(true);
                }
                if (!zAreEqual) {
                    arrayList.add(obj);
                }
                i10 = i11;
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList(arrayList);
            this.transactionListTemp = copyOnWriteArrayList2;
            try {
                ArrayList arrayList2 = new ArrayList();
                int i12 = 0;
                for (Object obj2 : copyOnWriteArrayList2) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if (((Mg.U080F) obj2).eLbhX59K() instanceof Mg.W7Cnq5) {
                        int size = this.transactionListTemp.size();
                        if (i13 < 0 || i13 >= size || ((Mg.U080F) this.transactionListTemp.get(i13)).zDWsfFRp() != 0) {
                            arrayList2.add(obj2);
                        }
                    } else {
                        arrayList2.add(obj2);
                    }
                    i12 = i13;
                }
                this.transactionListTemp = new CopyOnWriteArrayList(arrayList2);
            } catch (Exception unused) {
            }
            Pair pair = new Pair(Boolean.valueOf(this.isRefreshingBoolean), new CopyOnWriteArrayList(CollectionsKt.toMutableList((Collection) this.transactionListTemp)));
            try {
                this._uthItemList.setValue(pair);
            } catch (Exception unused2) {
                this._uthItemList.postValue(pair);
            }
            try {
                CopyOnWriteArrayList copyOnWriteArrayList3 = this.transactionListTemp;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : copyOnWriteArrayList3) {
                    Mg.JmXmcSi jmXmcSiELbhX59K3 = ((Mg.U080F) obj3).eLbhX59K();
                    if ((jmXmcSiELbhX59K3 instanceof PaymentHistoryTransactionItems) && ((PaymentHistoryTransactionItems) jmXmcSiELbhX59K3).isAnimate()) {
                        arrayList3.add(obj3);
                    }
                }
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    Mg.JmXmcSi jmXmcSiELbhX59K4 = ((Mg.U080F) it2.next()).eLbhX59K();
                    Intrinsics.checkNotNull(jmXmcSiELbhX59K4, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems");
                    ((PaymentHistoryTransactionItems) jmXmcSiELbhX59K4).setAnimate(false);
                }
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }
    }

    public final void gQqCm() {
        try {
            if (vjNfR5j()) {
                GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
                Mg.U080F u080f = new Mg.U080F(26, new Mg.MY3jR(gTMLoader.jAMNa31d(), -1, null, Integer.valueOf(net.one97.paytm.passbook.Bv3FS.surface1), 0, 20, null));
                int iOwktvLvb = gTMLoader.owktvLvb();
                int i10 = -1;
                int i11 = 0;
                if (iOwktvLvb == 0) {
                    Iterator it2 = this.transactionListTemp.iterator();
                    while (it2.hasNext()) {
                        if (((Mg.U080F) it2.next()).zDWsfFRp() == 1) {
                            i10 = i11;
                            break;
                        }
                        i11++;
                    }
                    if (i10 >= 0) {
                        this.transactionListTemp.add(i10, u080f);
                        return;
                    }
                    return;
                }
                Iterator it3 = this.transactionListTemp.iterator();
                int i12 = 0;
                int i13 = 0;
                while (it3.hasNext()) {
                    if (((Mg.U080F) it3.next()).zDWsfFRp() == 1 && (i12 = i12 + 1) == iOwktvLvb) {
                        i10 = i13;
                        break;
                    }
                    i13++;
                }
                if (i10 < iOwktvLvb || i10 < 0 || i10 >= this.transactionListTemp.size()) {
                    return;
                }
                this.transactionListTemp.add(i10 + 1, u080f);
            }
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void gSaZIdj() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.transactionListTemp;
        UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) this._uthMetaData.getValue();
        String str = this.rootHeaderRecentText;
        List list = this.quickFilters;
        copyOnWriteArrayList.add(new Mg.U080F(3, new Mg.XbU7b(uthSearchFilterMetaDataModel, str, this.uthFilterLogoEnabledBoolean, this.uthSearchLogoEnabledBoolean, this.uthSearchEnabledBoolean, this.filterEnabledBoolean, this.isRightAnimationInSearchBarVisibleBoolean, this.filterPosition, false, Mg.JQAVH.IDLE, this.hasTransactionsBeenDisplayed, qfNLGfG(), list != null ? net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(list) : null, new LNd998w(this), 256, null)));
    }

    public final void gTWZq6s(JsonObject params) {
        this.queryParamDefault = params;
    }

    public final AutoRefreshConfig gW1Jxr() {
        return (AutoRefreshConfig) this.autoRefreshConfig.getValue();
    }

    public final void gWHlGdCk(PaymentHistoryTransactionItems item, Mg.U080F uthBaseModel, Function0 dragToHide, Function0 closeBttmSheet) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, new BgOcqi(item, this, closeBttmSheet, dragToHide, uthBaseModel, null), 2, null);
    }

    public final String gYrer6(int filterSelectedPosition) {
        if (filterSelectedPosition == 1) {
            return CJRConstants.PASS_PH_MONEY_PAID;
        }
        if (filterSelectedPosition == 2) {
            return CJRConstants.PASS_PH_MONEY_RECEIVED;
        }
        if (filterSelectedPosition == 3) {
            return "add_money";
        }
        if (filterSelectedPosition != 4) {
            return null;
        }
        return "cashback";
    }

    public final void gzG2nSGx(boolean showShimmer, boolean isFromDeltaResponse, boolean isFromCachedPagination) {
        if (!showShimmer) {
            if (!isFromDeltaResponse || isFromCachedPagination) {
                this._isShowBottomProgress.postValue(Boolean.TRUE);
                return;
            }
            return;
        }
        v5dmPkk(5, this.transactionListTemp);
        this._isShowBottomProgress.postValue(Boolean.FALSE);
        if (this.transactionListTemp.isEmpty()) {
            gSaZIdj();
        }
        p477pi.Bv3FS.eszJ2B0a.eszJ2B0a(this.transactionListTemp);
        gCEutX();
    }

    public final Object hE6Cgm(int i10, JsonObject jsonObject, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.dispatcherIo, new XR9Xco(jsonObject, i10, null), continuation);
    }

    public final net.one97.paytm.passbook.uthlisting.ui.view.MY3jR hob1ko(JsonObject filterSnapshot) {
        return filterSnapshot != null ? net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.UPI_PASSBOOK : this.uthSourceScreen;
    }

    public final void i1TWm(Mg.H8UuVVi spendSummaryState, boolean isFromPolling, String monthName) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new Q5YIo(spendSummaryState, isFromPolling, this, monthName, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i79wcYC(Continuation continuation) {
        Bv3FS bv3FS;
        net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst;
        UTHViewModel uTHViewModel;
        int i10;
        UTHViewModel uTHViewModel2;
        if (continuation instanceof Bv3FS) {
            bv3FS = (Bv3FS) continuation;
            int i11 = bv3FS.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                bv3FS.label = i11 - Integer.MIN_VALUE;
            } else {
                bv3FS = new Bv3FS(continuation);
            }
        } else {
            bv3FS = new Bv3FS(continuation);
        }
        Object objMyMyVU = bv3FS.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = bv3FS.label;
        try {
            if (i12 == 0) {
                ResultKt.throwOnFailure(objMyMyVU);
                aAnYcst = this.uthListingCacheRules;
                if (aAnYcst == null) {
                    return Unit.INSTANCE;
                }
                bv3FS.L$0 = this;
                bv3FS.L$1 = aAnYcst;
                bv3FS.label = 1;
                objMyMyVU = aAnYcst.myMyVU(bv3FS);
                if (objMyMyVU != coroutine_suspended) {
                    uTHViewModel = this;
                }
                return coroutine_suspended;
            }
            if (i12 == 1) {
                aAnYcst = (net.one97.paytm.passbook.caching.db.uthListing.AAnYcst) bv3FS.L$1;
                uTHViewModel = (UTHViewModel) bv3FS.L$0;
                ResultKt.throwOnFailure(objMyMyVU);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i13 = bv3FS.I$0;
                uTHViewModel2 = (UTHViewModel) bv3FS.L$0;
                ResultKt.throwOnFailure(objMyMyVU);
                i10 = i13;
            }
            p263ii.RFQ3AA8.aXYSYCVY(p263ii.RFQ3AA8.eszJ2B0a, uTHViewModel2.getApplication(), (ROakya) objMyMyVU, i10, 0L, 8, null);
            return Unit.INSTANCE;
            Integer num = (Integer) objMyMyVU;
            int iIntValue = num != null ? num.intValue() : 0;
            bv3FS.L$0 = uTHViewModel;
            bv3FS.L$1 = null;
            bv3FS.I$0 = iIntValue;
            bv3FS.label = 2;
            Object objMK94T = aAnYcst.mK94T(bv3FS);
            if (objMK94T != coroutine_suspended) {
                UTHViewModel uTHViewModel3 = uTHViewModel;
                i10 = iIntValue;
                objMyMyVU = objMK94T;
                uTHViewModel2 = uTHViewModel3;
                p263ii.RFQ3AA8.aXYSYCVY(p263ii.RFQ3AA8.eszJ2B0a, uTHViewModel2.getApplication(), (ROakya) objMyMyVU, i10, 0L, 8, null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    /* JADX INFO: renamed from: iAHTCl, reason: from getter */
    public final JsonObject getQueryParamDefault() {
        return this.queryParamDefault;
    }

    public final Object iAc5tE(JsonObject jsonObject, boolean z10, boolean z11, boolean z12, int i10, Continuation continuation) {
        IDClkQ0 iDClkQ0 = this.jobHitPaymentHistory;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        if (p477pi.HicDZW.eszJ2B0a.eImdmIyv()) {
            this._isShowBottomProgress.postValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
        this.jobHitPaymentHistory = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, new FsJiNjAN(jsonObject, z10, i10, z11, z12, null), 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: iKLSkMU1, reason: from getter */
    public final boolean getIsGenericUTHPassbook() {
        return this.isGenericUTHPassbook;
    }

    public final void iSYsk6K(boolean notify) {
        this.isRefreshingBoolean = true;
        this.txnCategory = null;
        this.filterPosition = 0;
        this.transactionHistoryResponse = null;
        this.transactionHistoryItems.clear();
        this.txnHeaderDate = "";
        this.filterParameters = null;
        this._isLoadingBoolean.setValue(Boolean.TRUE);
        this.transactionListTemp.clear();
        this.deltaAPIRetryCount = 0;
        this._validChatEventLiveData.setValue(Boolean.FALSE);
        this._refreshStripState.setValue(Mg.JQAVH.IDLE);
        this.isDeltaTerminated = false;
        dJso1();
        if (this.quickFilters != null) {
            this.queryParamDefault = null;
        }
        if (notify) {
            this._uthMetaData.setValue(null);
            this.quickFilters = null;
            gCEutX();
        }
    }

    public final void idA9qq(String rootHeaderRecentText) {
        Intrinsics.checkNotNullParameter(rootHeaderRecentText, "rootHeaderRecentText");
        this.rootHeaderRecentText = rootHeaderRecentText;
    }

    public final p080ch.MY3jR ioVdxLDA() {
        return (p080ch.MY3jR) this.mapperInfoConfig.getValue();
    }

    public final void iu8f9oI(Mg.U080F uthBaseModel) {
        try {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new RFQ3AA8(uthBaseModel, null), 3, null);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void j22Ow9vN() {
        if (this.transactionHistoryItems.isEmpty()) {
            return;
        }
        Iterator it2 = this.transactionHistoryItems.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            Integer statusKey = ((PaymentHistoryTransactionItems) it2.next()).getStatusKey();
            int value = p141ei.LNd998w.PENDING.getValue();
            if (statusKey != null && statusKey.intValue() == value) {
                i10++;
            }
        }
        this.noOfPendingTransactionsBeforeRefresh = i10;
        z8FYmQ();
    }

    public final boolean jG3Kcwxd() {
        return ((Boolean) this.isSpendAnalyticsRevampGTM.getValue()).booleanValue();
    }

    public final void jHUNSAOY(boolean enabled) {
        this.uthSearchEnabledBoolean = enabled;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object jHZuq(String str, String str2, Integer num, int i10, Gh.MY3jR mY3jR, boolean z10, boolean z11, JsonObject jsonObject, Continuation continuation) {
        AAnYcst aAnYcst;
        p349lb.MY3jR mY3jR2;
        UTHViewModel uTHViewModel;
        Gh.MY3jR mY3jR3;
        boolean z12;
        boolean z13;
        String str3;
        JsonObject jsonObject2;
        int i11;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i12 = aAnYcst.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i12 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i13 = aAnYcst.label;
        if (i13 == 0) {
            ResultKt.throwOnFailure(obj);
            mY3jR2 = this.mutexTxnListUpdate;
            aAnYcst.L$0 = this;
            aAnYcst.L$1 = str;
            aAnYcst.L$2 = mY3jR;
            aAnYcst.L$3 = jsonObject;
            aAnYcst.L$4 = mY3jR2;
            aAnYcst.I$0 = i10;
            aAnYcst.Z$0 = z10;
            aAnYcst.Z$1 = z11;
            aAnYcst.label = 1;
            if (mY3jR2.osx7Pl0E(null, aAnYcst) == coroutine_suspended) {
                return coroutine_suspended;
            }
            uTHViewModel = this;
            mY3jR3 = mY3jR;
            z12 = z11;
            z13 = z10;
            str3 = str;
            jsonObject2 = jsonObject;
            i11 = i10;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z12 = aAnYcst.Z$1;
            boolean z14 = aAnYcst.Z$0;
            i11 = aAnYcst.I$0;
            mY3jR2 = (p349lb.MY3jR) aAnYcst.L$4;
            JsonObject jsonObject3 = (JsonObject) aAnYcst.L$3;
            Gh.MY3jR mY3jR4 = (Gh.MY3jR) aAnYcst.L$2;
            String str4 = (String) aAnYcst.L$1;
            uTHViewModel = (UTHViewModel) aAnYcst.L$0;
            ResultKt.throwOnFailure(obj);
            jsonObject2 = jsonObject3;
            mY3jR3 = mY3jR4;
            str3 = str4;
            z13 = z14;
        }
        try {
            uTHViewModel.cb8NZGY();
            uTHViewModel.wF4dOnYr();
            p744yh.MY3jR mY3jR5 = new p744yh.MY3jR(str3, z13, mY3jR3, Boxing.boxInt(mY3jR3 instanceof Gh.MY3jR.RFQ3AA8 ? net.one97.paytm.passbook.SFMiYa.no_network : net.one97.paytm.passbook.SFMiYa.placeholder_receive_money), Boxing.boxInt(i11), uTHViewModel.rNBr2J6(), 0, 0, 192, null);
            if (p477pi.HicDZW.eszJ2B0a.zPJpxWz(uTHViewModel.hob1ko(jsonObject2)) != null || z12) {
                uTHViewModel.transactionListTemp.add(new Mg.U080F(5, mY3jR5));
            } else {
                jMJwZ(uTHViewModel, null, 1, null);
                uTHViewModel.x1WJE9FH();
                uTHViewModel.v5dmPkk(5, uTHViewModel.transactionListTemp);
                uTHViewModel.transactionListTemp.add(new Mg.U080F(5, mY3jR5));
            }
            return Unit.INSTANCE;
        } finally {
            mY3jR2.dUI84(null);
        }
    }

    public final void jLPNJQ() {
        Iterator it2 = this.transactionListTemp.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Mg.U080F u080f = (Mg.U080F) it2.next();
            if (u080f.zDWsfFRp() == 24) {
                this.transactionListTemp.remove(u080f);
                break;
            }
        }
        gCEutX();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:0x010a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0130  */
    /* JADX WARN: Code duplicated, block: B:53:0x016c  */
    /* JADX WARN: Code duplicated, block: B:60:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0186, code lost:
    
        if (unpHX(r1, r2, (java.util.List) r15, r4, false, true, false, false, r4, 40, null) == r0) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object jU0WYe(net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI.AAnYcst r13, com.google.gson.JsonObject r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.jU0WYe(net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI$AAnYcst, com.google.gson.JsonObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final kotlinx.coroutines.flow.CWlPQz9u jZtQfzH() {
        return this._identifierCount;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ca, code lost:
    
        if (ytgMq(r12, r0) == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e9, code lost:
    
        if (r9.pVONR3(r10, r0) == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00eb, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object jac3rpKK(final java.util.ArrayList r9, java.util.ArrayList r10, boolean r11, final com.google.gson.JsonObject r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.jac3rpKK(java.util.ArrayList, java.util.ArrayList, boolean, com.google.gson.JsonObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void jbJcSKo(boolean enabled) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, new IJQvNt(enabled, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x012f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0121, code lost:
    
        if (r20.e6J7pX(r11, r23, r0, r5) == r6) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object jbLylZb7(long r20, Mg.W7Cnq5 r22, boolean r23, boolean r24, boolean r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.jbLylZb7(long, Mg.W7Cnq5, boolean, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void jeZdGEk() {
        Integer numValueOf;
        JsonElement jsonElement;
        int i10 = 0;
        this.addedTxn = 0;
        this.totalTxn = this.transactionHistoryItems.size();
        try {
            JsonObject jsonObjectZPJpxWz = p477pi.HicDZW.eszJ2B0a.zPJpxWz(this.uthSourceScreen);
            numValueOf = (jsonObjectZPJpxWz == null || (jsonElement = jsonObjectZPJpxWz.get(CJRConstants.PAGE_NO)) == null) ? null : Integer.valueOf(jsonElement.getAsInt());
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            numValueOf = 0;
        }
        if (numValueOf != null && numValueOf.intValue() == 2 && !this.transactionHistoryItems.isEmpty()) {
            if (this.transactionIdTop != null) {
                Iterator it2 = this.transactionHistoryItems.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext() && !Intrinsics.areEqual(((PaymentHistoryTransactionItems) it2.next()).getSourceTxnId(), this.transactionIdTop)) {
                    i10++;
                }
                this.addedTxn = i10;
            }
            PaymentHistoryTransactionItems paymentHistoryTransactionItems = (PaymentHistoryTransactionItems) CollectionsKt.firstOrNull((List) this.transactionHistoryItems);
            this.transactionIdTop = paymentHistoryTransactionItems != null ? paymentHistoryTransactionItems.getSourceTxnId() : null;
        }
        z8FYmQ();
    }

    public final boolean jm5yZfKh() {
        int i10;
        if (qIFPdAS() && !dUMDR3(25) && this.uthSourceScreen == net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.transactionListTemp;
            if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                Iterator it2 = copyOnWriteArrayList.iterator();
                i10 = 0;
                while (it2.hasNext()) {
                    if (((Mg.U080F) it2.next()).zDWsfFRp() == 1 && (i10 = i10 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            } else {
                i10 = 0;
            }
            if (i10 > 0 && this.SF_BANNER_POSITION < this.transactionListTemp.size()) {
                return true;
            }
        }
        return false;
    }

    public final boolean jpIDt() {
        int i10;
        if (this.mapperSeedingItemController.eLbhX59K()) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.transactionListTemp;
            if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                Iterator it2 = copyOnWriteArrayList.iterator();
                i10 = 0;
                while (it2.hasNext()) {
                    if (((Mg.U080F) it2.next()).zDWsfFRp() == 1 && (i10 = i10 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            } else {
                i10 = 0;
            }
            if (i10 > 0) {
                return true;
            }
        }
        return false;
    }

    public final void kEFka3(String sourceTxnId) {
        Intrinsics.checkNotNullParameter(sourceTxnId, "sourceTxnId");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.dispatcherDefault, null, new ZKBAd(sourceTxnId, null), 2, null);
    }

    public final Object kTQyJgB(PaymentHistoryResponse paymentHistoryResponse, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.dispatcherIo, new ECK8f(paymentHistoryResponse, this, null), continuation);
    }

    public final void kZTVc(Function0 onRemoved) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.dispatcherDefault, null, new DrXCNOo9(onRemoved, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0145  */
    /* JADX WARN: Code duplicated, block: B:60:0x0158  */
    /* JADX WARN: Code duplicated, block: B:64:0x016c  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object kbvYIwF(JsonObject jsonObject, boolean z10, int i10, String str, Continuation continuation) {
        H8UuVVi h8UuVVi;
        UTHViewModel uTHViewModel;
        JsonObject jsonObject2;
        String str2;
        JsonObject jsonObject3;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        UTHViewModel uTHViewModel2;
        p597th.AAnYcst aAnYcst;
        Object objAXYSYCVY;
        p597th.AAnYcst aAnYcst2;
        p597th.AAnYcst aAnYcst3;
        if (continuation instanceof H8UuVVi) {
            h8UuVVi = (H8UuVVi) continuation;
            int i11 = h8UuVVi.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                h8UuVVi.label = i11 - Integer.MIN_VALUE;
            } else {
                h8UuVVi = new H8UuVVi(continuation);
            }
        } else {
            h8UuVVi = new H8UuVVi(continuation);
        }
        Object objDUI84 = h8UuVVi.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = h8UuVVi.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            p477pi.HicDZW hicDZW = p477pi.HicDZW.eszJ2B0a;
            JsonObject jsonObjectZPJpxWz = hicDZW.zPJpxWz(hob1ko(jsonObject));
            if (jsonObjectZPJpxWz == null) {
                jsonObjectZPJpxWz = new JsonObject();
                jsonObjectZPJpxWz.addProperty(CJRConstants.PAGE_NO, Boxing.boxInt(1));
            }
            if (this.uthSourceScreen == net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME) {
                jsonObjectZPJpxWz.addProperty("invalidateVersion", Boxing.boxInt(hicDZW.rJCQt16()));
            }
            HashMap map = this.filterParameters;
            if (map == null) {
                String str3 = this.txnCategory;
                if (str3 != null) {
                    jsonObjectZPJpxWz.addProperty("filterApplied", Boxing.boxBoolean(true));
                    jsonObjectZPJpxWz.addProperty(p524r4.HicDZW.KEY_TXN_CATEGORY, str3);
                }
            } else if (!map.isEmpty()) {
                jsonObjectZPJpxWz.addProperty("filterApplied", Boxing.boxBoolean(true));
                try {
                    p477pi.Lx1jI.eszJ2B0a.ivfTYNl(jsonObjectZPJpxWz, map);
                } catch (JSONException e10) {
                    Ac.HicDZW.zDWsfFRp(e10);
                }
            }
            if (jsonObject != null && (setEntrySet = jsonObject.entrySet()) != null) {
                for (Map.Entry<String, JsonElement> entry : setEntrySet) {
                    Intrinsics.checkNotNull(entry);
                    jsonObjectZPJpxWz.add(entry.getKey(), entry.getValue());
                }
            }
            if (z10) {
                jsonObjectZPJpxWz.addProperty("pulledToRefresh", Boxing.boxBoolean(true));
            }
            h8UuVVi.L$0 = this;
            h8UuVVi.L$1 = jsonObject;
            h8UuVVi.L$2 = str;
            h8UuVVi.L$3 = jsonObjectZPJpxWz;
            h8UuVVi.label = 1;
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(i10, h8UuVVi) != coroutine_suspended) {
                uTHViewModel = this;
                jsonObject2 = jsonObject;
                str2 = str;
                jsonObject3 = jsonObjectZPJpxWz;
            }
            return coroutine_suspended;
        }
        if (i12 == 1) {
            JsonObject jsonObject4 = (JsonObject) h8UuVVi.L$3;
            String str4 = (String) h8UuVVi.L$2;
            JsonObject jsonObject5 = (JsonObject) h8UuVVi.L$1;
            uTHViewModel = (UTHViewModel) h8UuVVi.L$0;
            ResultKt.throwOnFailure(objDUI84);
            jsonObject3 = jsonObject4;
            str2 = str4;
            jsonObject2 = jsonObject5;
        } else {
            if (i12 == 2) {
                uTHViewModel2 = (UTHViewModel) h8UuVVi.L$0;
                ResultKt.throwOnFailure(objDUI84);
                aAnYcst = (p597th.AAnYcst) objDUI84;
                if (uTHViewModel2.uthSourceScreen == net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME) {
                    return aAnYcst;
                }
                net.one97.paytm.passbook.uthlisting.domain.usercase.Bv3FS bv3FSQ1ORKN = uTHViewModel2.paymentHistoryUseCaseCollection.q1ORKN();
                h8UuVVi.L$0 = aAnYcst;
                h8UuVVi.L$1 = uTHViewModel2;
                h8UuVVi.label = 3;
                objAXYSYCVY = net.one97.paytm.passbook.uthlisting.domain.usercase.Bv3FS.aXYSYCVY(bv3FSQ1ORKN, null, h8UuVVi, 1, null);
                if (objAXYSYCVY != coroutine_suspended) {
                    aAnYcst2 = aAnYcst;
                    objDUI84 = objAXYSYCVY;
                    h8UuVVi.L$0 = aAnYcst2;
                    h8UuVVi.L$1 = null;
                    h8UuVVi.label = 4;
                    if (uTHViewModel2.eexffCIX((List) objDUI84, h8UuVVi) != coroutine_suspended) {
                        aAnYcst3 = aAnYcst2;
                    }
                }
                return coroutine_suspended;
            }
            if (i12 == 3) {
                uTHViewModel2 = (UTHViewModel) h8UuVVi.L$1;
                aAnYcst2 = (p597th.AAnYcst) h8UuVVi.L$0;
                ResultKt.throwOnFailure(objDUI84);
                h8UuVVi.L$0 = aAnYcst2;
                h8UuVVi.L$1 = null;
                h8UuVVi.label = 4;
                if (uTHViewModel2.eexffCIX((List) objDUI84, h8UuVVi) != coroutine_suspended) {
                    aAnYcst3 = aAnYcst2;
                }
                return coroutine_suspended;
            }
            if (i12 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aAnYcst3 = (p597th.AAnYcst) h8UuVVi.L$0;
            ResultKt.throwOnFailure(objDUI84);
        }
        return aAnYcst3;
        kotlinx.coroutines.UjGBKKw ujGBKKw = uTHViewModel.dispatcherIo;
        LksRT6 lksRT6 = uTHViewModel.new LksRT6(jsonObject3, str2, jsonObject2, null);
        h8UuVVi.L$0 = uTHViewModel;
        h8UuVVi.L$1 = null;
        h8UuVVi.L$2 = null;
        h8UuVVi.L$3 = null;
        h8UuVVi.label = 2;
        objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, lksRT6, h8UuVVi);
        if (objDUI84 != coroutine_suspended) {
            uTHViewModel2 = uTHViewModel;
            aAnYcst = (p597th.AAnYcst) objDUI84;
            if (uTHViewModel2.uthSourceScreen == net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME) {
                return aAnYcst;
            }
            net.one97.paytm.passbook.uthlisting.domain.usercase.Bv3FS bv3FSQ1ORKN2 = uTHViewModel2.paymentHistoryUseCaseCollection.q1ORKN();
            h8UuVVi.L$0 = aAnYcst;
            h8UuVVi.L$1 = uTHViewModel2;
            h8UuVVi.label = 3;
            objAXYSYCVY = net.one97.paytm.passbook.uthlisting.domain.usercase.Bv3FS.aXYSYCVY(bv3FSQ1ORKN2, null, h8UuVVi, 1, null);
            if (objAXYSYCVY != coroutine_suspended) {
                aAnYcst2 = aAnYcst;
                objDUI84 = objAXYSYCVY;
                h8UuVVi.L$0 = aAnYcst2;
                h8UuVVi.L$1 = null;
                h8UuVVi.label = 4;
                if (uTHViewModel2.eexffCIX((List) objDUI84, h8UuVVi) != coroutine_suspended) {
                    aAnYcst3 = aAnYcst2;
                    return aAnYcst3;
                }
            }
        }
        return coroutine_suspended;
    }

    public final void lCjgB6Qn(boolean enabled) {
        this.isCacheEnabled = enabled;
    }

    public final boolean lMYBjm1Z() {
        return ((Boolean) this.isSpendBarEnabledGTM.getValue()).booleanValue();
    }

    public final String lOS5q(List identifierCounts) {
        String identifier;
        Integer count;
        try {
            Gson gson = new Gson();
            Type type = new TypeToken<Map<String, ? extends Integer>>() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel$convertToJson$type$1
            }.getType();
            List<IdentifierCount> list = identifierCounts;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (IdentifierCount identifierCount : list) {
                if (identifierCount == null || (identifier = identifierCount.getIdentifier()) == null) {
                    identifier = "";
                }
                Pair pair = TuplesKt.to(identifier, Integer.valueOf((identifierCount == null || (count = identifierCount.getCount()) == null) ? 0 : count.intValue()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return gson.toJson(linkedHashMap, type);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    public final androidx.lifecycle.ZKBAd ldrPnFf5() {
        return this._responseLiveDataHideUnHide;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object lw3QOa(Continuation continuation) {
        GMtmhHQ gMtmhHQ;
        if (continuation instanceof GMtmhHQ) {
            gMtmhHQ = (GMtmhHQ) continuation;
            int i10 = gMtmhHQ.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gMtmhHQ.label = i10 - Integer.MIN_VALUE;
            } else {
                gMtmhHQ = new GMtmhHQ(continuation);
            }
        } else {
            gMtmhHQ = new GMtmhHQ(continuation);
        }
        GMtmhHQ gMtmhHQ2 = gMtmhHQ;
        Object obj = gMtmhHQ2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gMtmhHQ2.label;
        boolean z10 = true;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            p477pi.HicDZW hicDZW = p477pi.HicDZW.eszJ2B0a;
            String strJAM6dcNA = hicDZW.jAM6dcNA();
            if (strJAM6dcNA == null || strJAM6dcNA.length() == 0) {
                hicDZW.myMyVU(this.locale);
            } else if (!Intrinsics.areEqual(this.locale, strJAM6dcNA)) {
                p263ii.MY3jR mY3jR = p263ii.MY3jR.LOCALE_CHANGE;
                gMtmhHQ2.label = 1;
                if (tsmgBj0M(this, false, mY3jR, gMtmhHQ2, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            z10 = false;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(z10);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object lxTJQA(long j10, Continuation continuation) {
        Qq2TyU2J qq2TyU2J;
        long j11;
        UTHViewModel uTHViewModel;
        Long l10;
        UTHViewModel uTHViewModel2;
        long j12;
        int iIntValue;
        Object objDUI84;
        int i10;
        Long l11;
        if (continuation instanceof Qq2TyU2J) {
            qq2TyU2J = (Qq2TyU2J) continuation;
            int i11 = qq2TyU2J.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                qq2TyU2J.label = i11 - Integer.MIN_VALUE;
            } else {
                qq2TyU2J = new Qq2TyU2J(continuation);
            }
        } else {
            qq2TyU2J = new Qq2TyU2J(continuation);
        }
        Object objDUI85 = qq2TyU2J.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = qq2TyU2J.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(objDUI85);
            long jEszJ2B0a = net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.eszJ2B0a() - TimeUnit.MINUTES.toMillis(GTMLoader.eszJ2B0a.e13FQ6());
            kotlinx.coroutines.UjGBKKw ujGBKKw = this.dispatcherIo;
            I1KGSb0S i1KGSb0S = new I1KGSb0S(jEszJ2B0a, null);
            qq2TyU2J.L$0 = this;
            qq2TyU2J.J$0 = j10;
            qq2TyU2J.label = 1;
            objDUI85 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, i1KGSb0S, qq2TyU2J);
            if (objDUI85 != coroutine_suspended) {
                j11 = j10;
                uTHViewModel = this;
            }
            return coroutine_suspended;
        }
        if (i12 == 1) {
            long j13 = qq2TyU2J.J$0;
            UTHViewModel uTHViewModel3 = (UTHViewModel) qq2TyU2J.L$0;
            ResultKt.throwOnFailure(objDUI85);
            uTHViewModel = uTHViewModel3;
            j11 = j13;
        } else {
            if (i12 == 2) {
                long j14 = qq2TyU2J.J$0;
                Long l12 = (Long) qq2TyU2J.L$1;
                uTHViewModel2 = (UTHViewModel) qq2TyU2J.L$0;
                ResultKt.throwOnFailure(objDUI85);
                j12 = j14;
                l10 = l12;
                iIntValue = ((Number) objDUI85).intValue();
                kotlinx.coroutines.UjGBKKw ujGBKKw2 = uTHViewModel2.dispatcherIo;
                RNKsLmd rNKsLmd = new RNKsLmd(l10, uTHViewModel2, j12, null);
                qq2TyU2J.L$0 = l10;
                qq2TyU2J.L$1 = null;
                qq2TyU2J.I$0 = iIntValue;
                qq2TyU2J.label = 3;
                objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw2, rNKsLmd, qq2TyU2J);
                if (objDUI84 != coroutine_suspended) {
                    i10 = iIntValue;
                    objDUI85 = objDUI84;
                    l11 = l10;
                }
                return coroutine_suspended;
            }
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = qq2TyU2J.I$0;
            l11 = (Long) qq2TyU2J.L$0;
            ResultKt.throwOnFailure(objDUI85);
        }
        return new p202gi.RFQ3AA8(l11, i10, ((Number) objDUI85).intValue());
        Long l13 = (Long) objDUI85;
        kotlinx.coroutines.UjGBKKw ujGBKKw3 = uTHViewModel.dispatcherIo;
        AfGFIA afGFIA = new AfGFIA(l13, uTHViewModel, j11, null);
        qq2TyU2J.L$0 = uTHViewModel;
        qq2TyU2J.L$1 = l13;
        qq2TyU2J.J$0 = j11;
        qq2TyU2J.label = 2;
        objDUI85 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw3, afGFIA, qq2TyU2J);
        if (objDUI85 != coroutine_suspended) {
            l10 = l13;
            uTHViewModel2 = uTHViewModel;
            j12 = j11;
            iIntValue = ((Number) objDUI85).intValue();
            kotlinx.coroutines.UjGBKKw ujGBKKw4 = uTHViewModel2.dispatcherIo;
            RNKsLmd rNKsLmd2 = new RNKsLmd(l10, uTHViewModel2, j12, null);
            qq2TyU2J.L$0 = l10;
            qq2TyU2J.L$1 = null;
            qq2TyU2J.I$0 = iIntValue;
            qq2TyU2J.label = 3;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw4, rNKsLmd2, qq2TyU2J);
            if (objDUI84 != coroutine_suspended) {
                i10 = iIntValue;
                objDUI85 = objDUI84;
                l11 = l10;
                return new p202gi.RFQ3AA8(l11, i10, ((Number) objDUI85).intValue());
            }
        }
        return coroutine_suspended;
    }

    public final void lyNDS() {
        JsonObject jsonObject = this.queryParamDefault;
        IDClkQ0 iDClkQ0 = this.jobFetchMoreDataWithoutCache;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.jobFetchMoreDataWithoutCache = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new Gyx10a(jsonObject, null), 3, null);
    }

    public final void mC2esWGU(boolean z10) {
        this.isGenericUTHPassbook = z10;
    }

    public final void mHsPVeZ1() {
        cb8NZGY();
        wF4dOnYr();
        x1WJE9FH();
        this.transactionListTemp.add(new Mg.U080F(4, new Mg.N1vNRFSd(true, "")));
    }

    public final void mOqPmzTu(boolean enabled) {
        this.uthSearchLogoEnabledBoolean = enabled;
    }

    public final void mWpOmnr5(String sourceTxnId, String tag) {
        Intrinsics.checkNotNullParameter(sourceTxnId, "sourceTxnId");
        Intrinsics.checkNotNullParameter(tag, "tag");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.dispatcherDefault, null, new VaiTyLF(sourceTxnId, tag, null), 2, null);
    }

    public final void mmRtg(Mg.U080F item, Function0 dragToHide, Function0 closeBttmSheet) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(dragToHide, "dragToHide");
        Intrinsics.checkNotNullParameter(closeBttmSheet, "closeBttmSheet");
        Mg.JmXmcSi jmXmcSiELbhX59K = item.eLbhX59K();
        if (jmXmcSiELbhX59K instanceof PaymentHistoryTransactionItems) {
            gWHlGdCk((PaymentHistoryTransactionItems) jmXmcSiELbhX59K, item, dragToHide, closeBttmSheet);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n9X1Hwmn(Continuation continuation) {
        ZnYtB8l znYtB8l;
        UTHViewModel uTHViewModel;
        Iterator it2;
        if (continuation instanceof ZnYtB8l) {
            znYtB8l = (ZnYtB8l) continuation;
            int i10 = znYtB8l.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                znYtB8l.label = i10 - Integer.MIN_VALUE;
            } else {
                znYtB8l = new ZnYtB8l(continuation);
            }
        } else {
            znYtB8l = new ZnYtB8l(continuation);
        }
        Object obj = znYtB8l.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = znYtB8l.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!xKNXp()) {
                return Unit.INSTANCE;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = this.transactionListTemp;
            ArrayList arrayList = new ArrayList();
            Iterator it3 = copyOnWriteArrayList.iterator();
            while (it3.hasNext()) {
                Mg.JmXmcSi jmXmcSiELbhX59K = ((Mg.U080F) it3.next()).eLbhX59K();
                Mg.W7Cnq5 w7Cnq5 = null;
                Mg.W7Cnq5 w7Cnq6 = jmXmcSiELbhX59K instanceof Mg.W7Cnq5 ? (Mg.W7Cnq5) jmXmcSiELbhX59K : null;
                if (w7Cnq6 != null) {
                    Mg.H8UuVVi spendSummaryState = w7Cnq6.getSpendSummaryState();
                    Mg.H8UuVVi.MY3jR mY3jR = spendSummaryState instanceof Mg.H8UuVVi.MY3jR ? (Mg.H8UuVVi.MY3jR) spendSummaryState : null;
                    if (mY3jR != null && mY3jR.zDWsfFRp()) {
                        w7Cnq5 = w7Cnq6;
                    }
                }
                if (w7Cnq5 != null) {
                    arrayList.add(w7Cnq5);
                }
            }
            uTHViewModel = this;
            it2 = arrayList.iterator();
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = (Iterator) znYtB8l.L$1;
            uTHViewModel = (UTHViewModel) znYtB8l.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ZnYtB8l znYtB8l2 = znYtB8l;
        while (it2.hasNext()) {
            Mg.W7Cnq5 w7Cnq7 = (Mg.W7Cnq5) it2.next();
            long txnTimemillis = w7Cnq7.getTxnTimemillis();
            znYtB8l2.L$0 = uTHViewModel;
            znYtB8l2.L$1 = it2;
            znYtB8l2.label = 1;
            if (hvhb3(uTHViewModel, txnTimemillis, w7Cnq7, false, false, false, znYtB8l2, 16, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public final String nDrscDv() {
        return StringsKt.trim((CharSequence) net.one97.paytm.passbook.utility.NUIvmoc.kOOHmYh(net.one97.paytm.passbook.utility.JQAVH.rtsRj.cD2sVQK(net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.eszJ2B0a(), "MMMM yyyy"))).toString();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object nhkrxQ(p597th.AAnYcst aAnYcst, Continuation continuation) {
        EY5bX eY5bX;
        UTHViewModel uTHViewModel;
        UTHViewModel uTHViewModel2;
        IJRPaytmDataModel iJRPaytmDataModel;
        if (continuation instanceof EY5bX) {
            eY5bX = (EY5bX) continuation;
            int i10 = eY5bX.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eY5bX.label = i10 - Integer.MIN_VALUE;
            } else {
                eY5bX = new EY5bX(continuation);
            }
        } else {
            eY5bX = new EY5bX(continuation);
        }
        EY5bX eY5bX2 = eY5bX;
        Object obj = eY5bX2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = eY5bX2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (aAnYcst.eLbhX59K() == p597th.XbU7b.SUCCESS && (iJRPaytmDataModel = (IJRPaytmDataModel) aAnYcst.eszJ2B0a()) != null && (iJRPaytmDataModel instanceof ReconApiModel)) {
                ReconApiModel reconApiModel = (ReconApiModel) iJRPaytmDataModel;
                if (reconApiModel.getInvalidateStoredData()) {
                    p263ii.MY3jR mY3jR = p263ii.MY3jR.RECON_INVALIDATE;
                    eY5bX2.L$0 = this;
                    eY5bX2.label = 1;
                    uTHViewModel = this;
                    if (tsmgBj0M(uTHViewModel, false, mY3jR, eY5bX2, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    uTHViewModel = this;
                    if (reconApiModel.getTxnCountMatch()) {
                        p477pi.HicDZW hicDZW = p477pi.HicDZW.eszJ2B0a;
                        hicDZW.aNB31q(hicDZW.bsO5Vo());
                    } else {
                        p7HVIC(String.valueOf(p477pi.HicDZW.eszJ2B0a.n84TFkA9()), null);
                    }
                }
            } else {
                uTHViewModel = this;
            }
            uTHViewModel2 = uTHViewModel;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uTHViewModel2 = (UTHViewModel) eY5bX2.L$0;
            ResultKt.throwOnFailure(obj);
        }
        uTHViewModel2.yTRok27e();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: nimiGA, reason: from getter */
    public final kotlinx.coroutines.flow.Qq2TyU2J getPpsOfflinePendingTxnCntPulse() {
        return this.ppsOfflinePendingTxnCntPulse;
    }

    public final androidx.lifecycle.ZKBAd njNibPNp() {
        return this._sessionTimeoutErrorLiveData;
    }

    public final void oXeC8(net.one97.paytm.passbook.uthlisting.ui.view.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.uthSourceScreen = mY3jR;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        IDClkQ0 iDClkQ0 = this.jobHitPaymentHistory;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        super.onCleared();
    }

    public final Object ovlLw(boolean z10, p263ii.MY3jR mY3jR, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.dispatcherMain, new JQAVH(z10, mY3jR, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void p7HVIC(String fromUpdatedDate, JsonObject filterSnapshot) {
        IDClkQ0 iDClkQ0 = this.jobDeltaApi;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        IDClkQ0 iDClkQ0ZDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, kotlinx.coroutines.CWlPQz9u.LAZY, new SFMiYa(fromUpdatedDate, filterSnapshot, null), 1, null);
        this.jobDeltaApi = iDClkQ0ZDWsfFRp;
        iDClkQ0ZDWsfFRp.start();
    }

    public final void pShAnnp(List accountFilters) {
        Intrinsics.checkNotNullParameter(accountFilters, "accountFilters");
        if (accountFilters.size() > 1) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new UthFilterValue(this.paymentHistoryUseCaseCollection.aXYSYCVY().getString(net.one97.paytm.passbook.Gyx10a.pb_all_accounts), null, false, false, null, null, null, null, null, null, null, null, false, true, null, null, 57342, null));
            arrayList.addAll(accountFilters);
            this.quickFilters = arrayList;
            if (this.queryParamDefault == null) {
                h8vFiYqL(this, (UthSearchFilterMetaDataModel) this._uthMetaData.getValue(), null, 2, null);
                return;
            }
            UthFilterValue uthFilterValue = (UthFilterValue) CollectionsKt.firstOrNull((List) arrayList);
            if (uthFilterValue != null) {
                rpQQ1bZ(uthFilterValue);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:44:0x0104  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fd, code lost:
    
        if (r4.nhkrxQ((p597th.AAnYcst) r0, r2) == r3) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object pVONR3(java.lang.String r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.pVONR3(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void pWVfDNv(int filterPosition) {
        this.filterPosition = filterPosition;
        this.txnCategory = gYrer6(filterPosition);
    }

    public final androidx.lifecycle.ZKBAd pdXyh7Bq() {
        return this._refreshStripState;
    }

    public final void pl7gz(PaymentHistoryResponse response) {
        p477pi.HicDZW.eszJ2B0a.mK94T(response);
    }

    public final void pnM8H(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.customerID = str;
    }

    public final androidx.lifecycle.ZKBAd pz7TsV() {
        return this._uthStatusDiff;
    }

    public final boolean qIFPdAS() {
        return ((Boolean) this.isSfEnabled.getValue()).booleanValue();
    }

    public final void qLTwSRg(UthSearchFilterMetaDataModel data) {
        UthFilter uthFilter;
        UthFilterValue uthFilterValue;
        Object next;
        Object next2;
        Object next3;
        if (data != null) {
            List<UthFilter> filters = data.getFilters();
            List<UthFilter> listAsMutableList = TypeIntrinsics.asMutableList(filters);
            if (filters != null) {
                Iterator<T> it2 = filters.iterator();
                do {
                    if (!it2.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it2.next();
                } while (!Intrinsics.areEqual(((UthFilter) next3).getRequestParam(), "date"));
                uthFilter = (UthFilter) next3;
            } else {
                uthFilter = null;
            }
            if (uthFilter != null) {
                UTHMetaInfo metaInfo = data.getMetaInfo();
                uthFilter.setFromDateInEpochMillis(metaInfo != null ? metaInfo.getDateRangeFilterFromDateMillis() : null);
                List<UthFilterValue> values = uthFilter.getValues();
                if (values != null) {
                    Iterator<T> it3 = values.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it3.next();
                    } while (!Intrinsics.areEqual(((UthFilterValue) next2).getRequestParamValue(), "dateRange"));
                    uthFilterValue = (UthFilterValue) next2;
                } else {
                    uthFilterValue = null;
                }
                Integer displayOrder = uthFilter.getDisplayOrder();
                int iIndexOf = filters.indexOf(uthFilter);
                List<UthFilterValue> listAsMutableList2 = TypeIntrinsics.asMutableList(uthFilter.getValues());
                if (listAsMutableList != null) {
                    Iterator<T> it4 = listAsMutableList.iterator();
                    do {
                        if (!it4.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it4.next();
                    } while (!Intrinsics.areEqual(((UthFilter) next).getRequestParam(), "date"));
                    UthFilter uthFilter2 = (UthFilter) next;
                    if (uthFilter2 != null) {
                        uthFilter2.setValues(listAsMutableList2);
                    }
                }
                if (uthFilterValue != null && listAsMutableList != null) {
                    int i10 = iIndexOf + 1;
                    String displayName = uthFilterValue.getDisplayName();
                    boolean zIsActive = uthFilterValue.isActive();
                    boolean multiValueSelect = uthFilterValue.getMultiValueSelect();
                    String requestParamValue = uthFilterValue.getRequestParamValue();
                    UTHMetaInfo metaInfo2 = data.getMetaInfo();
                    listAsMutableList.add(i10, new UthFilter(null, displayName, displayOrder, Boolean.valueOf(zIsActive), Boolean.valueOf(multiValueSelect), requestParamValue, null, uthFilterValue.getValidation(), 0, null, false, false, metaInfo2 != null ? metaInfo2.getDateRangeFilterFromDateMillis() : null, 3841, null));
                }
                data.setFilters(listAsMutableList);
            }
            this.routingURLInfo = data.getRoutingInfo();
        }
    }

    public final boolean qfNLGfG() {
        return csdTuPIG() && this.queryParamDefault == null && this.uthSourceScreen == net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME;
    }

    public final void qg4zObi(String sourceTxnID, boolean hideTxn) {
        Intrinsics.checkNotNullParameter(sourceTxnID, "sourceTxnID");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, new KpPYc30(sourceTxnID, hideTxn, null), 2, null);
    }

    public final void quq9gmL(boolean isPulledToRefresh, boolean hasNetworkConnection) {
        aunfN(this, true, false, false, 6, null);
        JsonObject jsonObject = this.queryParamDefault;
        IDClkQ0 iDClkQ0 = this.jobFetchTransactionData;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.jobFetchTransactionData = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, new AXWzg4r(jsonObject, this, hasNetworkConnection, isPulledToRefresh, null), 2, null);
    }

    public final boolean rNBr2J6() {
        Pair pair = (Pair) zYD7SXW6().getValue();
        CopyOnWriteArrayList copyOnWriteArrayList = pair != null ? (CopyOnWriteArrayList) pair.getSecond() : null;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty() || (copyOnWriteArrayList != null && copyOnWriteArrayList.isEmpty())) {
            return true;
        }
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            if (((Mg.U080F) it2.next()).zDWsfFRp() == 1) {
                return false;
            }
        }
        return true;
    }

    public final androidx.lifecycle.ZKBAd rVVCuD() {
        return this._isShowBottomProgress;
    }

    public final void rezJjFJo(PaymentHistoryResponse response) {
        String strRJCQt16;
        Long longOrNull;
        p477pi.HicDZW hicDZW = p477pi.HicDZW.eszJ2B0a;
        if (hicDZW.zPJpxWz(this.uthSourceScreen) != null || response == null) {
            return;
        }
        pl7gz(response);
        JsonElement paginationParams = response.getPaginationParams();
        if (paginationParams != null && !paginationParams.isJsonNull()) {
            hicDZW.ydGaB1bU(paginationParams instanceof JsonObject ? (JsonObject) paginationParams : null);
        }
        JsonElement paginationParams2 = response.getPaginationParams();
        JsonObject jsonObject = paginationParams2 instanceof JsonObject ? (JsonObject) paginationParams2 : null;
        if (jsonObject == null || (strRJCQt16 = net.one97.paytm.passbook.utility.NUIvmoc.rJCQt16(jsonObject, "fromUpdatedDate")) == null || (longOrNull = StringsKt.toLongOrNull(strRJCQt16)) == null) {
            return;
        }
        hicDZW.aNB31q(longOrNull.longValue());
    }

    public final void rmtav5sj() {
        if (pdXyh7Bq().getValue() == Mg.JQAVH.REFRESHING) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new CuakH3s9(null), 3, null);
        }
    }

    public final void rpQQ1bZ(UthFilterValue filter) {
        JsonObject jsonObjectAXYSYCVY;
        String.valueOf(filter);
        IDClkQ0 iDClkQ0 = this.jobHitPaymentHistory;
        JsonObject jsonObject = null;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        IDClkQ0 iDClkQ1 = this.jobDeltaApi;
        if (iDClkQ1 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
        }
        IDClkQ0 iDClkQ2 = this.jobFetchTransactionData;
        if (iDClkQ2 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ2, null, 1, null);
        }
        IDClkQ0 iDClkQ3 = this.jobFetchMoreData;
        if (iDClkQ3 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ3, null, 1, null);
        }
        IDClkQ0 iDClkQ4 = this.jobFetchMoreDataWithoutCache;
        if (iDClkQ4 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ4, null, 1, null);
        }
        List list = this.quickFilters;
        if (list != null) {
            List<UthFilterValue> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (UthFilterValue uthFilterValue : list2) {
                arrayList.add(UthFilterValue.copy$default(uthFilterValue, null, null, false, false, null, null, null, null, null, null, null, null, false, Intrinsics.areEqual(uthFilterValue.getDisplayName(), filter.getDisplayName()), null, null, 57343, null));
            }
            this.quickFilters = arrayList;
            h8vFiYqL(this, (UthSearchFilterMetaDataModel) this._uthMetaData.getValue(), null, 2, null);
        }
        iSYsk6K(false);
        Map<String, Object> filterIdentifier = filter.getFilterIdentifier();
        if (filterIdentifier == null || (jsonObjectAXYSYCVY = p477pi.GU39Hcg.aXYSYCVY(p477pi.GU39Hcg.eszJ2B0a, CollectionsKt.listOf(filterIdentifier), false, 2, null)) == null) {
            p477pi.HicDZW.eszJ2B0a.ceTXybVl(null, null);
        } else {
            jsonObject = jsonObjectAXYSYCVY;
        }
        gTWZq6s(jsonObject);
        quq9gmL(false, true);
    }

    public final UthFilterValue rq4qoQ() {
        List list = this.quickFilters;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            UthFilterValue uthFilterValue = (UthFilterValue) obj2;
            if (uthFilterValue.getSelected() && uthFilterValue.getFilterIdentifier() != null) {
                obj = obj2;
                break;
            }
        }
        return (UthFilterValue) obj;
    }

    public final void s7zrvy2V(boolean isCCupi) {
        this.isCCupi = isCCupi;
    }

    public final void sKXAQ1t(boolean isAutomatic, JsonObject filterSnapshot) {
        this.deltaAPIRetryCount++;
        if (!isAutomatic) {
            fhuc3(Mg.JQAVH.REFRESHING);
            dJso1();
        }
        cYUiV(filterSnapshot, true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (r7.i79wcYC(r0) == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object sRtu3PUY(net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI r7, com.google.gson.JsonObject r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.sRtu3PUY(net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI, com.google.gson.JsonObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: sTQ00MK, reason: from getter */
    public final String getOpenSourceOfPassbook() {
        return this.openSourceOfPassbook;
    }

    public final void t6vEnjR(String headerDate) {
        Intrinsics.checkNotNullParameter(headerDate, "headerDate");
        if (xKNXp()) {
            long jElpzZmY = p497q7.Lx1jI.elpzZmY(headerDate, "MMMM yyyy");
            if (jElpzZmY > 0) {
                zJbzlQN(headerDate, jElpzZmY, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:106:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:109:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:89:0x0270  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0154, code lost:
    
        if (aVvcBYIN(r17, r1, r2, r3, r7, r5, r10, false, r20, r9, 64, null) == r14) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0158, code lost:
    
        r6 = r17;
        r4 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01d3, code lost:
    
        if (jHZuq(r1, r2, r3, r4, r5, r6, false, r20, r9) == r14) goto L117;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15, types: [com.paytm.network.model.NetworkCustomError, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Object, net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel] */
    /* JADX WARN: Type inference failed for: r3v21, types: [net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object tEbMphw(p597th.AAnYcst r18, boolean r19, com.google.gson.JsonObject r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instruction units count: 812
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.tEbMphw(th.AAnYcst, boolean, com.google.gson.JsonObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object tsE7SX(NetworkCustomError networkCustomError, boolean z10, JsonObject jsonObject, Continuation continuation) {
        CWlPQz9u cWlPQz9u;
        UTHViewModel uTHViewModel;
        if (continuation instanceof CWlPQz9u) {
            cWlPQz9u = (CWlPQz9u) continuation;
            int i10 = cWlPQz9u.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cWlPQz9u.label = i10 - Integer.MIN_VALUE;
            } else {
                cWlPQz9u = new CWlPQz9u(continuation);
            }
        } else {
            cWlPQz9u = new CWlPQz9u(continuation);
        }
        CWlPQz9u cWlPQz9u2 = cWlPQz9u;
        Object obj = cWlPQz9u2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = cWlPQz9u2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (networkCustomError == null || !net.one97.paytm.passbook.utility.UvR31Td.osx7Pl0E(networkCustomError)) {
                String alertMessage = networkCustomError != null ? networkCustomError.getAlertMessage() : null;
                int i12 = net.one97.paytm.passbook.Gyx10a.pb_error_title;
                Gh.MY3jR mY3jR = Gh.MY3jR.C0062MY3jR.eszJ2B0a;
                if ((networkCustomError != null ? networkCustomError.getErrorType() : null) == NetworkCustomError.ErrorType.NoConnectionError) {
                    i12 = net.one97.paytm.passbook.Gyx10a.passbook_no_connection;
                    mY3jR = Gh.MY3jR.RFQ3AA8.eszJ2B0a;
                }
                int i13 = i12;
                Gh.MY3jR mY3jR2 = mY3jR;
                Integer numBoxInt = networkCustomError != null ? Boxing.boxInt(networkCustomError.getStatusCode()) : null;
                cWlPQz9u2.L$0 = this;
                cWlPQz9u2.label = 1;
                if (jHZuq(alertMessage, null, numBoxInt, i13, mY3jR2, false, z10, jsonObject, cWlPQz9u2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                uTHViewModel = this;
            } else {
                this._sessionTimeoutErrorLiveData.setValue(networkCustomError);
            }
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        uTHViewModel = (UTHViewModel) cWlPQz9u2.L$0;
        ResultKt.throwOnFailure(obj);
        uTHViewModel.gCEutX();
        return Unit.INSTANCE;
    }

    public final void uahdTd() {
        int iDqdxF;
        try {
            if (!jpIDt() || dUMDR3(24) || (iDqdxF = dqdxF()) < 0 || iDqdxF >= this.transactionListTemp.size()) {
                return;
            }
            this.transactionListTemp.add(iDqdxF, d1Kf5());
            this.mapperSeedingItemController.eszJ2B0a(net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.eszJ2B0a());
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final androidx.lifecycle.ZKBAd utI2b6() {
        return this._isLoadingBoolean;
    }

    public final void uvpAZ() {
        List list;
        UthFilterValue uthFilterValue;
        if (rq4qoQ() == null || (list = this.quickFilters) == null || (uthFilterValue = (UthFilterValue) CollectionsKt.firstOrNull(list)) == null) {
            return;
        }
        rpQQ1bZ(uthFilterValue);
    }

    public final void v5dmPkk(final int type, CopyOnWriteArrayList list) {
        if (Build.VERSION.SDK_INT >= 26) {
            final Function1 function1 = new Function1() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(UTHViewModel.qOG2riO(type, (Mg.U080F) obj));
                }
            };
            list.removeIf(new Predicate() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.RFQ3AA8
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return UTHViewModel.b1ifR025(function1, obj);
                }
            });
            return;
        }
        Iterator it2 = list.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Mg.U080F u080f = (Mg.U080F) it2.next();
            if (u080f.zDWsfFRp() == type) {
                list.remove(u080f);
            }
        }
    }

    public final void v8p4FNN() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new B7egvu(null), 3, null);
    }

    public final Object vOPeUOp(String str, Integer num, JsonObject jsonObject, Continuation continuation) {
        if (jsonObject == null) {
            mHsPVeZ1();
            return Unit.INSTANCE;
        }
        Object objJHZuq = jHZuq(this.paymentHistoryUseCaseCollection.aXYSYCVY().getString(net.one97.paytm.passbook.Gyx10a.pb_no_record_local_msg), str, num, net.one97.paytm.passbook.Gyx10a.pb_error_title, Gh.MY3jR.C0062MY3jR.eszJ2B0a, false, false, jsonObject, continuation);
        return objJHZuq == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJHZuq : Unit.INSTANCE;
    }

    public final void vX83xAS8(ArrayList dataList, boolean isPaginationParamUpdateNeeded, JsonObject filterSnapshot) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.dispatcherDefault, null, new N1vNRFSd(dataList, isPaginationParamUpdateNeeded, filterSnapshot, null), 2, null);
    }

    public final boolean vZVj6pRS() {
        return this.deltaAPIRetryCount < GTMLoader.eszJ2B0a.zlPyDfl();
    }

    public final void vdTItb1(final ROakya data) {
        if (Build.VERSION.SDK_INT >= 26) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.transactionListTemp;
            final Function1 function1 = new Function1() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.Lx1jI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(UTHViewModel.cVvgdo(data, (Mg.U080F) obj));
                }
            };
            copyOnWriteArrayList.removeIf(new Predicate() { // from class: net.one97.paytm.passbook.uthlisting.domain.viewmodel.Bv3FS
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return UTHViewModel.d2pAT(function1, obj);
                }
            });
            return;
        }
        Iterator it2 = this.transactionListTemp.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Mg.U080F u080f = (Mg.U080F) it2.next();
            if (u080f.zDWsfFRp() == 1) {
                Mg.JmXmcSi jmXmcSiELbhX59K = u080f.eLbhX59K();
                Intrinsics.checkNotNull(jmXmcSiELbhX59K, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.PaymentHistoryTransactionItems");
                if (Intrinsics.areEqual(((PaymentHistoryTransactionItems) jmXmcSiELbhX59K).getTxnId(), data.f4bPf())) {
                    this.transactionListTemp.remove(u080f);
                }
            }
        }
    }

    public final boolean vjNfR5j() {
        int i10;
        int iOwktvLvb = GTMLoader.eszJ2B0a.owktvLvb();
        if (iOwktvLvb < 0 || this.uthSourceScreen != net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME || dUMDR3(26)) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.transactionListTemp;
        if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
            Iterator it2 = copyOnWriteArrayList.iterator();
            i10 = 0;
            while (it2.hasNext()) {
                if (((Mg.U080F) it2.next()).zDWsfFRp() == 1 && (i10 = i10 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        } else {
            i10 = 0;
        }
        if (iOwktvLvb == 0) {
            return i10 >= 1;
        }
        return i10 >= iOwktvLvb;
    }

    public final void vo5p9AUA(boolean isSearch, boolean isFilter) {
        IDClkQ0 iDClkQ0 = this.jobFetchUthMetaData;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        String strQ1ORKN = net.one97.paytm.passbook.utility.NUIvmoc.q1ORKN(getApplication());
        if (strQ1ORKN != null) {
            this.jobFetchUthMetaData = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, new RkdvoZ(isSearch, isFilter, strQ1ORKN, null), 2, null);
        } else {
            this._sessionTimeoutErrorLiveData.postValue(new Hg.LksRT6());
        }
    }

    /* JADX INFO: renamed from: vskcqLTQ, reason: from getter */
    public final net.one97.paytm.passbook.uthlisting.ui.view.MY3jR getUthSourceScreen() {
        return this.uthSourceScreen;
    }

    public final void vuQglJb(JsonObject filterSnapshot) {
        if (p477pi.HicDZW.eszJ2B0a.oyaOvpOs() != null) {
            fhuc3(Mg.JQAVH.REFRESHING);
            this.deltaAPIRetryCount = 0;
            dJso1();
            cYUiV(filterSnapshot, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0262  */
    /* JADX WARN: Code duplicated, block: B:104:0x0272  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f6, code lost:
    
        if (aVvcBYIN(r17, r1, r2, r3, r7, r5, r10, false, r8, r9, 64, null) == r14) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x013c, code lost:
    
        if (jHZuq(r1, r2, r3, r4, r5, r6, false, r8, r9) == r14) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x016d, code lost:
    
        if (jHZuq(r1, r2, r3, r4, r5, r6, false, r8, r9) == r14) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x021e, code lost:
    
        if (jjhZYMmG(r17, r20, false, false, r4, 0, r9, 18, null) == r14) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0250, code lost:
    
        if (jjhZYMmG(r17, r20, false, false, r4, 0, r9, 18, null) == r14) goto L112;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object vzUOf(p597th.AAnYcst r18, boolean r19, com.google.gson.JsonObject r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instruction units count: 692
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.vzUOf(th.AAnYcst, boolean, com.google.gson.JsonObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object w3z30k(boolean z10, JsonObject jsonObject, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.dispatcherIo, new Jg4Z0Io9(z10, this, jsonObject, null), continuation);
    }

    public final boolean w8CBmK() {
        return ((Boolean) this.isSpendSummaryEnabledGTM.getValue()).booleanValue();
    }

    public final String wAaBOFLE() {
        String strJQ1un5PA = p497q7.Lx1jI.jQ1un5PA(getApplication());
        String localisedString = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getLocalisedString(getApplication(), "mapper_seeding_info_type" + ioVdxLDA().getType() + "_subtitle");
        if (localisedString != null) {
            return StringsKt.replace$default(localisedString, "{{mobile_no}}", strJQ1un5PA == null ? "" : strJQ1un5PA, false, 4, (Object) null);
        }
        String string = getApplication().getString(net.one97.paytm.passbook.Gyx10a.pb_mapper_seeding_info_type1_subtitle);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return StringsKt.replace$default(string, "{{mobile_no}}", strJQ1un5PA == null ? "" : strJQ1un5PA, false, 4, (Object) null);
    }

    public final void wF4dOnYr() {
        Iterator it2 = this.transactionListTemp.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Mg.U080F u080f = (Mg.U080F) it2.next();
            if (u080f.zDWsfFRp() == 5) {
                this.transactionListTemp.remove(u080f);
            }
        }
    }

    public final void x1WJE9FH() {
        Iterator it2 = this.transactionListTemp.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Mg.U080F u080f = (Mg.U080F) it2.next();
            if (u080f.zDWsfFRp() == 4) {
                this.transactionListTemp.remove(u080f);
            }
        }
    }

    public final boolean x7Pg0Y() {
        return lMYBjm1Z();
    }

    /* JADX INFO: renamed from: xAtQNfA, reason: from getter */
    public final String getCustomerID() {
        return this.customerID;
    }

    public final void xDFeab8G() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.dispatcherIo, null, new Kuh1mAB7(null), 2, null);
    }

    public final androidx.lifecycle.ZKBAd xINpNt2d() {
        return this._uthMetaData;
    }

    public final boolean xKNXp() {
        return this.isCacheEnabled && w8CBmK() && this.uthSourceScreen == net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME && this.queryParamDefault == null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:36:0x00db  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:46:0x0100  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fa, code lost:
    
        if (jjhZYMmG(r3, r6, false, true, !r1, 0, r9, 18, null) == r2) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object xcLzV(boolean r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel.xcLzV(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void xnFvJEz(ChatEventModel chatEventModel) {
        ChatEnrichedData enrichedData;
        ChatPaymentEventEnrichData paymentEventEnrichData;
        String txnUniqueKey;
        long jEszJ2B0a = net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.eszJ2B0a();
        long j10 = jEszJ2B0a - this.lastEventTimetamp;
        Long autoRefreshInterval = gW1Jxr().getAutoRefreshInterval();
        if (j10 > (autoRefreshInterval != null ? autoRefreshInterval.longValue() : 0L)) {
            this.lastEventTimetamp = jEszJ2B0a;
            Objects.toString(chatEventModel);
            if (chatEventModel == null || (enrichedData = chatEventModel.getEnrichedData()) == null || enrichedData.isCurrentUserSender() || (paymentEventEnrichData = enrichedData.getPaymentEventEnrichData()) == null || (txnUniqueKey = paymentEventEnrichData.getTxnUniqueKey()) == null) {
                return;
            }
            Objects.toString(this.chatEventReceived);
            if (this.chatEventReceived.contains(txnUniqueKey) || pdXyh7Bq().getValue() != Mg.JQAVH.IDLE) {
                return;
            }
            this.chatEventReceived.add(txnUniqueKey);
            this._validChatEventLiveData.postValue(Boolean.TRUE);
        }
    }

    public final void yTRok27e() {
        if (this.uthSourceScreen == net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new Lx1jI(null), 3, null);
        }
    }

    public final void ymaVJO(UthSearchFilterMetaDataModel metaDataModel, Mg.JQAVH stripState) {
        String str = this.rootHeaderRecentText;
        List list = this.quickFilters;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstEszJ2B0a = list != null ? net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(list) : null;
        iu8f9oI(new Mg.U080F(3, new Mg.XbU7b(metaDataModel, str, this.uthFilterLogoEnabledBoolean, this.uthSearchLogoEnabledBoolean, this.uthSearchEnabledBoolean, this.filterEnabledBoolean, this.isRightAnimationInSearchBarVisibleBoolean, this.filterPosition, false, stripState == null ? Mg.JQAVH.IDLE : stripState, this.hasTransactionsBeenDisplayed, qfNLGfG(), aAnYcstEszJ2B0a, new FtRxP0tp(this), 256, null)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ytgMq(JsonObject jsonObject, Continuation continuation) {
        ItX6BnZf itX6BnZf;
        int i10;
        UTHViewModel uTHViewModel;
        if (continuation instanceof ItX6BnZf) {
            itX6BnZf = (ItX6BnZf) continuation;
            int i11 = itX6BnZf.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                itX6BnZf.label = i11 - Integer.MIN_VALUE;
            } else {
                itX6BnZf = new ItX6BnZf(continuation);
            }
        } else {
            itX6BnZf = new ItX6BnZf(continuation);
        }
        Object obj = itX6BnZf.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = itX6BnZf.label;
        try {
            if (i12 == 0) {
                ResultKt.throwOnFailure(obj);
                CopyOnWriteArrayList copyOnWriteArrayList = this.transactionListTemp;
                if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    i10 = 0;
                    while (it2.hasNext()) {
                        if (((Mg.U080F) it2.next()).zDWsfFRp() == 1 && (i10 = i10 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                } else {
                    i10 = 0;
                }
                if (i10 == 0) {
                    p477pi.HicDZW hicDZW = p477pi.HicDZW.eszJ2B0a;
                    if (hicDZW.zPJpxWz(hob1ko(jsonObject)) == null) {
                        this._isShowBottomProgress.postValue(Boxing.boxBoolean(false));
                        if (hicDZW.eImdmIyv()) {
                            itX6BnZf.L$0 = this;
                            itX6BnZf.label = 1;
                            if (vOPeUOp(null, null, jsonObject, itX6BnZf) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            uTHViewModel = this;
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uTHViewModel = (UTHViewModel) itX6BnZf.L$0;
            ResultKt.throwOnFailure(obj);
            uTHViewModel.gCEutX();
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
        return Unit.INSTANCE;
    }

    public final void z8FYmQ() {
        this.uthRefreshEventModel = new Ig.LNd998w(this.noOfPendingTransactionsBeforeRefresh, this.addedTxn, this.totalTxn);
    }

    public final void zJbzlQN(String headerDate, long txnDate, boolean isFromClick) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.dispatcherDefault, null, new PNhZ1c(headerDate, txnDate, isFromClick, null), 2, null);
    }

    public final androidx.lifecycle.ZKBAd zYD7SXW6() {
        return this._uthItemList;
    }

    public final androidx.lifecycle.ZKBAd zigsCJW() {
        return this._validChatEventLiveData;
    }

    public final void zmu1x(boolean enabled) {
        this.isRightAnimationInSearchBarVisibleBoolean = enabled;
    }
}
