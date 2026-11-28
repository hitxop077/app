package net.one97.paytm.passbook;

import Lg.UpiBannerItem;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.ZKBAd;
import androidx.paging.CWlPQz9u;
import androidx.paging.Kuh1mAB7;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.NetworkResponse;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.chat.content.ChatChannelQuery;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.chat.split.ChatLaunchMode;
import net.one97.paytm.common.entity.chat.split.SplitLaunchDetail;
import net.one97.paytm.deeplink.ChatDeepLinkHandler;
import net.one97.paytm.moneytransfer.base.helper.MTSDKInteractor;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.caching.db.uthListing.ROakya;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.QChIE25g;
import net.one97.paytm.passbook.utility.RNKsLmd;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.transaction.common.models.payment.MTCredsAllowed;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.Qq2TyU2J;
import net.one97.paytm.utils.UvR31Td;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.SFCallbackListener;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFInterface;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetLayoutType;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.callback.ActivityListener;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.LifeCycleModelListener;
import p230hf.PostpaidEligibilityBaseResponse;
import p230hf.PostpaidTransactionEligibilityResponse;
import p497q7.BgOcqi;
import p497q7.ZQB7k;
import p537ri.BioAuthCredAllowed;
import p537ri.BioAuthInvite;
import p537ri.Instrument;
import p537ri.Meta;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ò\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 ó\u00012\u00020\u0001:\u0002ô\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000e\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJK\u0010\u001a\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u001e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u001f\u0010 J]\u0010)\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010!2\u0010\u0010%\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010$2\b\u0010&\u001a\u0004\u0018\u00010!2\b\u0010'\u001a\u0004\u0018\u00010!2\b\u0010(\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b)\u0010*J\u001b\u0010,\u001a\u0004\u0018\u00010!2\b\u0010+\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b,\u0010-J#\u0010,\u001a\u00020!2\b\u0010+\u001a\u0004\u0018\u00010!2\b\u0010.\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b,\u0010/J!\u00100\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u00010!2\u0006\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00103\u001a\u0002022\b\u0010+\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b3\u00104J!\u00103\u001a\u0002022\b\u0010+\u001a\u0004\u0018\u00010!2\u0006\u0010.\u001a\u000202H\u0016¢\u0006\u0004\b3\u00105J#\u00106\u001a\u0004\u0018\u00010!2\u0006\u0010\b\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b6\u00107J#\u0010;\u001a\u00020\r2\b\u00108\u001a\u0004\u0018\u00010!2\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b;\u0010<J)\u0010@\u001a\u00020\u00042\b\u0010:\u001a\u0004\u0018\u0001092\u000e\u0010?\u001a\n\u0018\u00010=j\u0004\u0018\u0001`>H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\rH\u0016¢\u0006\u0004\bB\u0010\u0003J#\u0010E\u001a\u00020\r2\b\u0010:\u001a\u0004\u0018\u00010C2\b\u0010D\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\bE\u0010FJM\u0010L\u001a\u00020\r2\b\u0010:\u001a\u0004\u0018\u0001092\b\u0010G\u001a\u0004\u0018\u00010!2\b\u0010I\u001a\u0004\u0018\u00010H2\u000e\u0010?\u001a\n\u0018\u00010=j\u0004\u0018\u0001`>2\u0006\u0010J\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\u0004H\u0016¢\u0006\u0004\bL\u0010MJW\u0010L\u001a\u00020\r2\b\u0010:\u001a\u0004\u0018\u0001092\b\u0010O\u001a\u0004\u0018\u00010N2\b\u0010G\u001a\u0004\u0018\u00010!2\b\u0010I\u001a\u0004\u0018\u00010H2\u000e\u0010?\u001a\n\u0018\u00010=j\u0004\u0018\u0001`>2\u0006\u0010J\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\u0004H\u0016¢\u0006\u0004\bL\u0010PJA\u0010W\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010(\u001a\u0004\u0018\u00010Q2\b\u0010S\u001a\u0004\u0018\u00010R2\b\u0010T\u001a\u0004\u0018\u00010!2\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bW\u0010XJ7\u0010]\u001a\u00020\r2\b\u0010Z\u001a\u0004\u0018\u00010Y2\b\u0010[\u001a\u0004\u0018\u00010!2\b\u0010\\\u001a\u0004\u0018\u00010!2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b]\u0010^J'\u0010`\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0018\u00010_2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b`\u0010aJS\u0010i\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010b\u001a\u0004\u0018\u00010!2\u0010\u0010d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010c2\b\u0010f\u001a\u0004\u0018\u00010e2\b\u0010h\u001a\u0004\u0018\u00010g2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\bi\u0010jJ1\u0010q\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010p\u0018\u00010o2\u0006\u0010k\u001a\u00020!2\u0006\u0010l\u001a\u0002022\u0006\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bq\u0010rJ#\u0010t\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010h\u001a\u0004\u0018\u00010sH\u0016¢\u0006\u0004\bt\u0010uJ-\u0010x\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010w\u001a\u0004\u0018\u00010v2\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bx\u0010yJ\u0010\u0010z\u001a\u00020\u0004H\u0096@¢\u0006\u0004\bz\u0010{J\u0012\u0010|\u001a\u0004\u0018\u00010!H\u0096@¢\u0006\u0004\b|\u0010{J\u0017\u0010~\u001a\u00020\r2\u0006\u0010}\u001a\u00020\u0004H\u0016¢\u0006\u0004\b~\u0010\u007fJ;\u0010\u0085\u0001\u001a\u00020\r2\u0006\u0010:\u001a\u00020e2\b\u0010\u0081\u0001\u001a\u00030\u0080\u00012\u0015\u0010\u0084\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0083\u0001\u0012\u0004\u0012\u00020\r0\u0082\u0001H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0014\u0010\u0087\u0001\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0012\u0010\u0089\u0001\u001a\u00020QH\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0011\u0010\u008b\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\b\u008b\u0001\u0010\u0006J\u0011\u0010\u008c\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b\u008c\u0001\u0010\u0003J\u0011\u0010\u008d\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b\u008d\u0001\u0010\u0003J\u0019\u0010\u008e\u0001\u001a\u00020\r2\u0006\u0010}\u001a\u00020\u0004H\u0016¢\u0006\u0005\b\u008e\u0001\u0010\u007fJ\u0015\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u0001H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J&\u0010\u0092\u0001\u001a\u00020\r2\b\u00108\u001a\u0004\u0018\u00010!2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001Jh\u0010\u009c\u0001\u001a\u00020\r2\u0007\u0010\u0094\u0001\u001a\u00020!2\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010!2\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010!2\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010!2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010!2\t\u0010\u0099\u0001\u001a\u0004\u0018\u00010!2\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010!2\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0011\u0010\u009e\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\b\u009e\u0001\u0010\u0006J!\u0010 \u0001\u001a\u00020\r2\r\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020!0\nH\u0016¢\u0006\u0006\b \u0001\u0010¡\u0001J7\u0010§\u0001\u001a\u00020\r2\t\u0010¢\u0001\u001a\u0004\u0018\u00010!2\b\u0010¤\u0001\u001a\u00030£\u00012\u000e\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u00020\r0¥\u0001H\u0017¢\u0006\u0006\b§\u0001\u0010¨\u0001J%\u0010«\u0001\u001a\u00030£\u00012\u0007\u0010©\u0001\u001a\u0002022\u0007\u0010ª\u0001\u001a\u00020eH\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0012\u0010\u00ad\u0001\u001a\u00020!H\u0016¢\u0006\u0006\b\u00ad\u0001\u0010\u0088\u0001J$\u0010°\u0001\u001a\u00020\r2\u0007\u0010®\u0001\u001a\u00020!2\u0007\u0010¯\u0001\u001a\u00020!H\u0016¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0013\u0010³\u0001\u001a\u00030²\u0001H\u0016¢\u0006\u0006\b³\u0001\u0010´\u0001J7\u0010¹\u0001\u001a\u00020\u00042\u0007\u0010µ\u0001\u001a\u00020!2\u0007\u0010¶\u0001\u001a\u00020!2\u0007\u0010·\u0001\u001a\u00020!2\u0007\u0010¸\u0001\u001a\u00020QH\u0096@¢\u0006\u0006\b¹\u0001\u0010º\u0001JO\u0010¾\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030½\u00010¼\u00010o2\t\u0010µ\u0001\u001a\u0004\u0018\u00010!2\u0007\u0010¶\u0001\u001a\u00020!2\u0007\u0010»\u0001\u001a\u00020\u00042\u0007\u0010·\u0001\u001a\u00020!2\u0007\u0010¸\u0001\u001a\u00020QH\u0016¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u0013\u0010Á\u0001\u001a\u00030À\u0001H\u0016¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J0\u0010Æ\u0001\u001a\u00020\r2\u0007\u0010Ã\u0001\u001a\u00020!2\u0007\u0010¸\u0001\u001a\u00020Q2\n\u0010Å\u0001\u001a\u0005\u0018\u00010Ä\u0001H\u0016¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\u0011\u0010È\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\bÈ\u0001\u0010\u0006J\u0012\u0010É\u0001\u001a\u00020mH\u0016¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u0013\u0010Ì\u0001\u001a\u00030Ë\u0001H\u0016¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\u001d\u0010Î\u0001\u001a\u0004\u0018\u00010!2\b\u0010&\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0005\bÎ\u0001\u0010-J-\u0010Ò\u0001\u001a\u00020\r2\u0007\u0010Ï\u0001\u001a\u00020!2\u0007\u0010Ð\u0001\u001a\u00020!2\u0007\u0010Ñ\u0001\u001a\u00020!H\u0016¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u001f\u0010Ö\u0001\u001a\u0005\u0018\u00010Õ\u00012\u0007\u0010Ô\u0001\u001a\u00020!H\u0096@¢\u0006\u0006\bÖ\u0001\u0010×\u0001R\u0018\u0010Ù\u0001\u001a\u00030Ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u0018\u0010Ü\u0001\u001a\u00030Û\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R!\u0010á\u0001\u001a\u00030À\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÞ\u0001\u0010ß\u0001\u001a\u0006\bà\u0001\u0010Â\u0001R\u0018\u0010â\u0001\u001a\u00030Ä\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R \u0010ç\u0001\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bä\u0001\u0010ß\u0001\u001a\u0006\bå\u0001\u0010æ\u0001R \u0010ê\u0001\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bè\u0001\u0010ß\u0001\u001a\u0006\bé\u0001\u0010æ\u0001R!\u0010ï\u0001\u001a\u00030ë\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bì\u0001\u0010ß\u0001\u001a\u0006\bí\u0001\u0010î\u0001R\u0017\u0010ñ\u0001\u001a\u00020!8VX\u0096\u0004¢\u0006\b\u001a\u0006\bð\u0001\u0010\u0088\u0001R\u0016\u0010ò\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bò\u0001\u0010\u0006¨\u0006ø\u0001²\u0006\u000e\u0010ö\u0001\u001a\u00030õ\u00018\nX\u008a\u0084\u0002²\u0006\u000f\u0010÷\u0001\u001a\u0004\u0018\u00010!8\nX\u008a\u0084\u0002"}, d2 = {"Lnet/one97/paytm/passbook/PassbookImplProvider;", "Lnet/one97/paytm/passbook/MY3jR;", "<init>", "()V", "", "isAppManagerInitialised", "()Z", "Landroid/content/Context;", "context", "Landroidx/lifecycle/AfGFIA;", "", "LLg/AAnYcst;", "responseLiveData", "", "setDefaultUpiBanner", "(Landroid/content/Context;Landroidx/lifecycle/AfGFIA;)V", "Lnet/one97/storefront/modal/sfcommon/View;", "rvWidgets", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/fragment/app/FragmentManager;", "supportFragmentManager", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "gaListener", "Landroid/view/ViewGroup;", "container", "showBanners", "(Landroid/content/Context;Ljava/util/List;Landroidx/recyclerview/widget/RecyclerView;Landroidx/fragment/app/FragmentManager;Lnet/one97/storefront/common/StoreFrontGAHandler;Landroid/view/ViewGroup;)V", "getApplicationContext", "()Landroid/content/Context;", "Landroid/content/ContextWrapper;", "getWrapedContextWithRestring", "(Landroid/content/Context;)Landroid/content/ContextWrapper;", "", "category", "action", "Ljava/util/ArrayList;", "labels", "value", "screenName", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "sendNewCustomPulseEventsWithMultipleLabel", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "key", "getStringFromGTM", "(Ljava/lang/String;)Ljava/lang/String;", "defaultValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getBooleanFromGTM", "(Ljava/lang/String;Z)Z", "", "getIntFromGTM", "(Ljava/lang/String;)I", "(Ljava/lang/String;I)I", "getLocalisedString", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "deeplink", "Landroid/app/Activity;", "activity", "fireDeeplink", "(Ljava/lang/String;Landroid/app/Activity;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", AddMoneyConstants.THIRD_PARTY_ERROR, "checkErrorCodeFromCommonUtility", "(Landroid/app/Activity;Ljava/lang/Exception;)Z", "deleteAllEntriesOfPPSDataFromUthRecords", "Landroidx/appcompat/app/AppCompatActivity;", "cstOrderItem", "openCSTOrderIssueUsingCstPojo", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;)V", "targetClassName", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "finishCurrent", "startForResult", "showSessionTimeoutAlert", "(Landroid/app/Activity;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Exception;ZZ)V", "Landroidx/fragment/app/Fragment;", "fragment", "(Landroid/app/Activity;Landroidx/fragment/app/Fragment;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Exception;ZZ)V", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "mpcChatChannel", "refId", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "sourceTracker", "fireChatDeeplink", "(Landroid/content/Context;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;)V", "", "amount", "splitName", "splitDesc", "fireChatForSplitDeeplink", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "Landroidx/lifecycle/ZKBAd;", "getUpiPassbookCTAsBanner", "(Landroid/content/Context;)Landroidx/lifecycle/ZKBAd;", "url", "Ljava/lang/ref/WeakReference;", "weakRV", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "Lrh/RFQ3AA8$AAnYcst;", "listener", "setPassbookAdBanner", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/ref/WeakReference;Landroidx/fragment/app/FragmentActivity;Lrh/RFQ3AA8$AAnYcst;Landroid/view/ViewGroup;)V", p497q7.SFMiYa.INTENT_QUERY, "limit", "", "fromTimestamp", "Lkotlinx/coroutines/flow/HicDZW;", "Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult;", "fetchRecentsTxnContacts", "(Ljava/lang/String;IJ)Lkotlinx/coroutines/flow/HicDZW;", "Lnet/one97/paytm/passbook/utility/RNKsLmd$MY3jR;", "getUserName", "(Landroid/content/Context;Lnet/one97/paytm/passbook/utility/RNKsLmd$MY3jR;)V", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "receiver", "openChatProfile", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;)V", "isUpiLiteBinded", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upiLiteBalance", "isClearPrefs", "deleteUthCacheData", "(Z)V", "Lri/GU39Hcg;", "instrument", "Lkotlin/Function1;", "Lui/MY3jR;", "onComplete", "showCheckBalanceBioAuthActivation", "(Landroidx/fragment/app/FragmentActivity;Lri/GU39Hcg;Lkotlin/jvm/functions/Function1;)V", "getUserStage", "()Ljava/lang/String;", "passbookVerticalId", "()Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "isUserWhitelistedForBackgroundSync", "initPassbookSyncManager", "cancelPassbookSyncWorker", "deleteUthCacheDataExceptPPSDataFailureCases", "Lkotlinx/coroutines/IDClkQ0;", "subscribeToPPSEvent", "()Lkotlinx/coroutines/IDClkQ0;", "triggerDeeplink", "(Ljava/lang/String;Landroid/content/Context;)V", "flowName", "customMessage", "customMessage1", "customMessage2", "customMessage3", "customMessage4", "additionalMessage", "errorMessage", "fireUthHawkeyeEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "isAllDataFetchedInBackground", "txnIdList", "publishDeletedOfflineTxn", "(Ljava/util/List;)V", "txnUId", "Lzh/RFQ3AA8;", "uiState", "Lkotlin/Function0;", "onScrollToBottom", "PassbookRecentEntriesComposable", "(Ljava/lang/String;Lzh/RFQ3AA8;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "numEntries", "viewModelStoreOwner", "getRecentStateGenerator", "(ILandroidx/fragment/app/FragmentActivity;)Lzh/RFQ3AA8;", "getBuildType", "sourceTxnId", "screen", "offlinePendingStatusCheck", "(Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/passbook/uthledger/data/repository/MY3jR;", "getUTHPagingRepository", "()Lnet/one97/paytm/passbook/uthledger/data/repository/MY3jR;", "identifier", "customType", "source", "vertical", "isTxnExistInCache", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enablePlaceholders", "Landroidx/paging/CWlPQz9u;", "Lei/N1vNRFSd;", "getTransactionsAsPagingData", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;)Lkotlinx/coroutines/flow/HicDZW;", "Lnet/one97/paytm/passbook/uthlisting/data/repo/GU39Hcg;", "getUthDeltaRepository", "()Lnet/one97/paytm/passbook/uthlisting/data/repo/GU39Hcg;", "openSource", "Lkotlinx/coroutines/QLaNltKD;", "scope", "syncLatestTransactions", "(Ljava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lkotlinx/coroutines/QLaNltKD;)V", "isDarkModeEnabled", "currentTimeMillis", "()J", "Lnet/one97/paytm/passbook/passbookupiinteractor/MY3jR;", "passbookUpiInteraction", "()Lnet/one97/paytm/passbook/passbookupiinteractor/MY3jR;", "maskSensitiveInfo", "requestId", "data1", "data2", "logAdditionalNetworkLog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", p524r4.HicDZW.KEY_ACC_REF_ID, "Lri/Bv3FS;", "getPostpaidBalance", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isLiteSyncInProgress", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicLong;", "liteSyncLastHitTime", "Ljava/util/concurrent/atomic/AtomicLong;", "deltaRepository$delegate", "Lkotlin/Lazy;", "getDeltaRepository", "deltaRepository", "fallbackScope", "Lkotlinx/coroutines/QLaNltKD;", "liteSyncCooldownInterval$delegate", "getLiteSyncCooldownInterval", "()I", "liteSyncCooldownInterval", "pageSizeForChat$delegate", "getPageSizeForChat", "pageSizeForChat", "Lnet/one97/paytm/passbook/passbookupiinteractor/AAnYcst;", "pbUpiInteractionImpl$delegate", "getPbUpiInteractionImpl", "()Lnet/one97/paytm/passbook/passbookupiinteractor/AAnYcst;", "pbUpiInteractionImpl", "getApplicationId", "applicationId", "isUpiLiteSupported", "Companion", "MY3jR", "Lyh/AAnYcst;", "state", "txnUID", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PassbookImplProvider implements MY3jR {
    public static final String TAG = "PassbookImplProvider";

    /* JADX INFO: renamed from: deltaRepository$delegate, reason: from kotlin metadata */
    private final Lazy deltaRepository;
    private final QLaNltKD fallbackScope;
    private final AtomicBoolean isLiteSyncInProgress;

    /* JADX INFO: renamed from: liteSyncCooldownInterval$delegate, reason: from kotlin metadata */
    private final Lazy liteSyncCooldownInterval;
    private final AtomicLong liteSyncLastHitTime;

    /* JADX INFO: renamed from: pageSizeForChat$delegate, reason: from kotlin metadata */
    private final Lazy pageSizeForChat;

    /* JADX INFO: renamed from: pbUpiInteractionImpl$delegate, reason: from kotlin metadata */
    private final Lazy pbUpiInteractionImpl;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ QwG7ExJ $txnUID$delegate;
        final /* synthetic */ p773zh.RFQ3AA8 $uiState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(p773zh.RFQ3AA8 rfq3aa8, QwG7ExJ qwG7ExJ, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$uiState = rfq3aa8;
            this.$txnUID$delegate = qwG7ExJ;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$uiState, this.$txnUID$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String strPassbookRecentEntriesComposable$lambda$10 = PassbookImplProvider.PassbookRecentEntriesComposable$lambda$10(this.$txnUID$delegate);
            if (strPassbookRecentEntriesComposable$lambda$10 != null && strPassbookRecentEntriesComposable$lambda$10.length() != 0) {
                this.$uiState.dUI84();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class Bv3FS extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PassbookImplProvider.this.upiLiteBalance(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class GU39Hcg implements Function1 {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa njNibPNp;

        public GU39Hcg(kotlinx.coroutines.SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        public final void eszJ2B0a(boolean z10) {
            this.njNibPNp.resumeWith(Result.m429constructorimpl(Boolean.valueOf(z10)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class HicDZW implements SFCallbackListener {
        public final /* synthetic */ WeakReference aXYSYCVY;
        public final /* synthetic */ rh.RFQ3AA8.AAnYcst eLbhX59K;
        public final /* synthetic */ FragmentActivity eszJ2B0a;
        public final /* synthetic */ ViewGroup ivfTYNl;
        public final /* synthetic */ PassbookImplProvider zDWsfFRp;

        public HicDZW(FragmentActivity fragmentActivity, WeakReference weakReference, rh.RFQ3AA8.AAnYcst aAnYcst, PassbookImplProvider passbookImplProvider, ViewGroup viewGroup) {
            this.eszJ2B0a = fragmentActivity;
            this.aXYSYCVY = weakReference;
            this.eLbhX59K = aAnYcst;
            this.zDWsfFRp = passbookImplProvider;
            this.ivfTYNl = viewGroup;
        }

        @Override // net.one97.storefront.network.SFCallbackListener
        public void onFailure(int i10, IJRPaytmDataModel dataModel, NetworkCustomError networkCustomError) {
            WeakReference weakReference;
            RecyclerView recyclerView;
            Intrinsics.checkNotNullParameter(dataModel, "dataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            try {
                FragmentActivity fragmentActivity = this.eszJ2B0a;
                if ((fragmentActivity != null && fragmentActivity.isFinishing()) || (weakReference = this.aXYSYCVY) == null || (recyclerView = (RecyclerView) weakReference.get()) == null) {
                    return;
                }
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(recyclerView);
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }

        @Override // net.one97.storefront.network.SFCallbackListener
        public void onSuccess(SanitizedResponseModel sanitizedResponseModel) {
            WeakReference weakReference;
            RecyclerView recyclerView;
            try {
                FragmentActivity fragmentActivity = this.eszJ2B0a;
                if ((fragmentActivity != null && fragmentActivity.isFinishing()) || sanitizedResponseModel == null || (weakReference = this.aXYSYCVY) == null || (recyclerView = (RecyclerView) weakReference.get()) == null) {
                    return;
                }
                rh.RFQ3AA8.AAnYcst aAnYcst = this.eLbhX59K;
                PassbookImplProvider passbookImplProvider = this.zDWsfFRp;
                FragmentActivity fragmentActivity2 = this.eszJ2B0a;
                ViewGroup viewGroup = this.ivfTYNl;
                if (aAnYcst != null) {
                    aAnYcst.eszJ2B0a();
                }
                passbookImplProvider.showBanners(fragmentActivity2, sanitizedResponseModel.getRvWidgets(), recyclerView, fragmentActivity2 != null ? fragmentActivity2.getSupportFragmentManager() : null, sanitizedResponseModel.getGaListener(), viewGroup);
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class JQAVH extends RecyclerView.GU39Hcg {
        public final /* synthetic */ StoreFrontGAHandler gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ FragmentManager vo5p9AUA;
        public final /* synthetic */ List zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements ActivityListener {
            public final /* synthetic */ Context njNibPNp;

            public MY3jR(Context context) {
                this.njNibPNp = context;
            }

            @Override // net.one97.storefront.widgets.callback.ActivityListener
            public Activity getHostActivity() {
                return (Activity) this.njNibPNp;
            }
        }

        public JQAVH(Context context, FragmentManager fragmentManager, StoreFrontGAHandler storeFrontGAHandler, List list) {
            this.njNibPNp = context;
            this.vo5p9AUA = fragmentManager;
            this.gmzPK = storeFrontGAHandler;
            this.zYD7SXW6 = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static final RkdvoZ qLLw0g(Context context) {
            return (RkdvoZ) context;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return this.zYD7SXW6.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemViewType(int i10) {
            return WidgetLayoutType.INSTANCE.getLayoutTypeIndexfromName((View) this.zYD7SXW6.get(i10));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(SFBaseViewHolder holder, int i10) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bind((View) this.zYD7SXW6.get(i10), null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public SFBaseViewHolder onCreateViewHolder(ViewGroup parent, int i10) {
            CustomAction customActionBuild;
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (this.njNibPNp instanceof PaytmActivity) {
                CustomAction.Builder builderHostActivityListener = new CustomAction.Builder().hostActivityListener(new MY3jR(this.njNibPNp));
                final Context context = this.njNibPNp;
                customActionBuild = builderHostActivityListener.hostLifeCycleOwnerListener(new LifeCycleModelListener() { // from class: net.one97.paytm.passbook.HicDZW
                    @Override // net.one97.storefront.widgets.callback.LifeCycleModelListener
                    public final RkdvoZ getLifeCycleOwner() {
                        return PassbookImplProvider.JQAVH.qLLw0g(context);
                    }
                }).build();
            } else {
                customActionBuild = null;
            }
            SFBaseViewHolder viewHolder = ViewHolderFactory.getViewHolder(parent, ViewHolderFactory.parseViewType(WidgetLayoutType.INSTANCE.getLayoutTypeNameNameFromIndex(i10)), this.vo5p9AUA, this.gmzPK, customActionBuild);
            Intrinsics.checkNotNullExpressionValue(viewHolder, "getViewHolder(...)");
            return viewHolder;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class LNd998w implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId dNE3s;
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ Ref.IntRef gmzPK;
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ String pz7TsV;
        public final /* synthetic */ Gson vo5p9AUA;
        public final /* synthetic */ Ref.LongRef vskcqLTQ;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ CJRCommonNetworkCall.VerticalId dNE3s;
            public final /* synthetic */ String fdmP9GD;
            public final /* synthetic */ Ref.IntRef gmzPK;
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ String pz7TsV;
            public final /* synthetic */ Gson vo5p9AUA;
            public final /* synthetic */ Ref.LongRef vskcqLTQ;
            public final /* synthetic */ String xINpNt2d;
            public final /* synthetic */ String zYD7SXW6;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.PassbookImplProvider$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1719MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1719MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, Gson gson, Ref.IntRef intRef, String str, String str2, String str3, Ref.LongRef longRef, String str4, CJRCommonNetworkCall.VerticalId verticalId) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = gson;
                this.gmzPK = intRef;
                this.zYD7SXW6 = str;
                this.xINpNt2d = str2;
                this.fdmP9GD = str3;
                this.vskcqLTQ = longRef;
                this.pz7TsV = str4;
                this.dNE3s = verticalId;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0017  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1719MY3jR c1719MY3jR;
                if (continuation instanceof C1719MY3jR) {
                    c1719MY3jR = (C1719MY3jR) continuation;
                    int i10 = c1719MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1719MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1719MY3jR = new C1719MY3jR(continuation);
                    }
                } else {
                    c1719MY3jR = new C1719MY3jR(continuation);
                }
                Object obj2 = c1719MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1719MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    CWlPQz9u cWlPQz9uZDWsfFRp = Kuh1mAB7.zDWsfFRp((CWlPQz9u) obj, new N1vNRFSd(this.vo5p9AUA, null));
                    Ref.IntRef intRef = this.gmzPK;
                    int i12 = intRef.element + 1;
                    intRef.element = i12;
                    p171fi.AAnYcst.eszJ2B0a.qLLw0g(this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, i12, System.currentTimeMillis() - this.vskcqLTQ.element, this.pz7TsV, this.dNE3s);
                    c1719MY3jR.label = 1;
                    if (jqavh.emit(cWlPQz9uZDWsfFRp, c1719MY3jR) == coroutine_suspended) {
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

        public LNd998w(kotlinx.coroutines.flow.HicDZW hicDZW, Gson gson, Ref.IntRef intRef, String str, String str2, String str3, Ref.LongRef longRef, String str4, CJRCommonNetworkCall.VerticalId verticalId) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = gson;
            this.gmzPK = intRef;
            this.zYD7SXW6 = str;
            this.xINpNt2d = str2;
            this.fdmP9GD = str3;
            this.vskcqLTQ = longRef;
            this.pz7TsV = str4;
            this.dNE3s = verticalId;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, this.dNE3s), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ String $openSource;
        final /* synthetic */ String $requestId;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $vertical;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(String str, String str2, CJRCommonNetworkCall.VerticalId verticalId, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$openSource = str;
            this.$requestId = str2;
            this.$vertical = verticalId;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PassbookImplProvider.this.new Lx1jI(this.$openSource, this.$requestId, this.$vertical, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0043 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:17:0x003d, B:19:0x0043, B:22:0x005c, B:24:0x0060, B:26:0x006a, B:28:0x0079, B:29:0x0083, B:30:0x008c, B:32:0x0090, B:35:0x00b2, B:36:0x00b7, B:37:0x00b8, B:38:0x00bd, B:14:0x0036), top: B:45:0x0036 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x005c A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:17:0x003d, B:19:0x0043, B:22:0x005c, B:24:0x0060, B:26:0x006a, B:28:0x0079, B:29:0x0083, B:30:0x008c, B:32:0x0090, B:35:0x00b2, B:36:0x00b7, B:37:0x00b8, B:38:0x00bd, B:14:0x0036), top: B:45:0x0036 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0060 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:17:0x003d, B:19:0x0043, B:22:0x005c, B:24:0x0060, B:26:0x006a, B:28:0x0079, B:29:0x0083, B:30:0x008c, B:32:0x0090, B:35:0x00b2, B:36:0x00b7, B:37:0x00b8, B:38:0x00bd, B:14:0x0036), top: B:45:0x0036 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x006a A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:17:0x003d, B:19:0x0043, B:22:0x005c, B:24:0x0060, B:26:0x006a, B:28:0x0079, B:29:0x0083, B:30:0x008c, B:32:0x0090, B:35:0x00b2, B:36:0x00b7, B:37:0x00b8, B:38:0x00bd, B:14:0x0036), top: B:45:0x0036 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x0079 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:17:0x003d, B:19:0x0043, B:22:0x005c, B:24:0x0060, B:26:0x006a, B:28:0x0079, B:29:0x0083, B:30:0x008c, B:32:0x0090, B:35:0x00b2, B:36:0x00b7, B:37:0x00b8, B:38:0x00bd, B:14:0x0036), top: B:45:0x0036 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x008c A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:17:0x003d, B:19:0x0043, B:22:0x005c, B:24:0x0060, B:26:0x006a, B:28:0x0079, B:29:0x0083, B:30:0x008c, B:32:0x0090, B:35:0x00b2, B:36:0x00b7, B:37:0x00b8, B:38:0x00bd, B:14:0x0036), top: B:45:0x0036 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x0090 A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #1 {all -> 0x0059, blocks: (B:17:0x003d, B:19:0x0043, B:22:0x005c, B:24:0x0060, B:26:0x006a, B:28:0x0079, B:29:0x0083, B:30:0x008c, B:32:0x0090, B:35:0x00b2, B:36:0x00b7, B:37:0x00b8, B:38:0x00bd, B:14:0x0036), top: B:45:0x0036 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x00b2 A[Catch: all -> 0x0059, TRY_ENTER, TryCatch #1 {all -> 0x0059, blocks: (B:17:0x003d, B:19:0x0043, B:22:0x005c, B:24:0x0060, B:26:0x006a, B:28:0x0079, B:29:0x0083, B:30:0x008c, B:32:0x0090, B:35:0x00b2, B:36:0x00b7, B:37:0x00b8, B:38:0x00bd, B:14:0x0036), top: B:45:0x0036 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00b8 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:17:0x003d, B:19:0x0043, B:22:0x005c, B:24:0x0060, B:26:0x006a, B:28:0x0079, B:29:0x0083, B:30:0x008c, B:32:0x0090, B:35:0x00b2, B:36:0x00b7, B:37:0x00b8, B:38:0x00bd, B:14:0x0036), top: B:45:0x0036 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Lx1jI lx1jI;
            Throwable th2;
            net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI lx1jI2;
            net.one97.paytm.passbook.uthlisting.data.repo.LNd998w lNd998wEszJ2B0a;
            String strAXYSYCVY;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    ResultKt.throwOnFailure(obj);
                    lx1jI = this;
                    lx1jI2 = (net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI) obj;
                    if (lx1jI2 instanceof net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI.AAnYcst) {
                        p171fi.AAnYcst.eszJ2B0a.uYRSwDm(lx1jI.$requestId, ((net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI.AAnYcst) lx1jI2).ivfTYNl().size(), lx1jI.$openSource, lx1jI.$vertical);
                    } else {
                        if (lx1jI2 instanceof net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI.MY3jR) {
                            throw new NoWhenBranchMatchedException();
                        }
                        lNd998wEszJ2B0a = ((net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI.MY3jR) lx1jI2).eszJ2B0a();
                        if (lNd998wEszJ2B0a instanceof net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.AAnYcst) {
                            p171fi.AAnYcst aAnYcst = p171fi.AAnYcst.eszJ2B0a;
                            String str = lx1jI.$requestId;
                            strAXYSYCVY = ((net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.AAnYcst) lNd998wEszJ2B0a).aXYSYCVY();
                            if (strAXYSYCVY == null) {
                                strAXYSYCVY = String.valueOf(((net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.AAnYcst) lNd998wEszJ2B0a).eszJ2B0a());
                            }
                            aAnYcst.q1ORKN(str, SDKConstants.API_ERROR, strAXYSYCVY, lx1jI.$openSource, lx1jI.$vertical);
                        } else {
                            if (lNd998wEszJ2B0a instanceof net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.MY3jR) {
                                throw new NoWhenBranchMatchedException();
                            }
                            p171fi.AAnYcst.eszJ2B0a.q1ORKN(lx1jI.$requestId, ((net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.MY3jR) lNd998wEszJ2B0a).eszJ2B0a().name(), null, lx1jI.$openSource, lx1jI.$vertical);
                        }
                    }
                    PassbookImplProvider.this.isLiteSyncInProgress.set(false);
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th2 = th3;
                    lx1jI = this;
                    PassbookImplProvider.this.isLiteSyncInProgress.set(false);
                    throw th2;
                }
            }
            ResultKt.throwOnFailure(obj);
            try {
                net.one97.paytm.passbook.uthlisting.data.repo.GU39Hcg deltaRepository = PassbookImplProvider.this.getDeltaRepository();
                String str2 = this.$openSource;
                String strQ621agW = GTMLoader.eszJ2B0a.q621agW();
                this.label = 1;
                lx1jI = this;
                try {
                    obj = net.one97.paytm.passbook.uthlisting.data.repo.GU39Hcg.MY3jR.eszJ2B0a(deltaRepository, str2, null, false, strQ621agW, lx1jI, 6, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lx1jI2 = (net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI) obj;
                    if (lx1jI2 instanceof net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI.AAnYcst) {
                        p171fi.AAnYcst.eszJ2B0a.uYRSwDm(lx1jI.$requestId, ((net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI.AAnYcst) lx1jI2).ivfTYNl().size(), lx1jI.$openSource, lx1jI.$vertical);
                    } else {
                        if (lx1jI2 instanceof net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI.MY3jR) {
                            throw new NoWhenBranchMatchedException();
                        }
                        lNd998wEszJ2B0a = ((net.one97.paytm.passbook.uthlisting.data.repo.Lx1jI.MY3jR) lx1jI2).eszJ2B0a();
                        if (lNd998wEszJ2B0a instanceof net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.AAnYcst) {
                            p171fi.AAnYcst aAnYcst2 = p171fi.AAnYcst.eszJ2B0a;
                            String str3 = lx1jI.$requestId;
                            strAXYSYCVY = ((net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.AAnYcst) lNd998wEszJ2B0a).aXYSYCVY();
                            if (strAXYSYCVY == null) {
                                strAXYSYCVY = String.valueOf(((net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.AAnYcst) lNd998wEszJ2B0a).eszJ2B0a());
                            }
                            aAnYcst2.q1ORKN(str3, SDKConstants.API_ERROR, strAXYSYCVY, lx1jI.$openSource, lx1jI.$vertical);
                        } else {
                            if (lNd998wEszJ2B0a instanceof net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.MY3jR) {
                                throw new NoWhenBranchMatchedException();
                            }
                            p171fi.AAnYcst.eszJ2B0a.q1ORKN(lx1jI.$requestId, ((net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.MY3jR) lNd998wEszJ2B0a).eszJ2B0a().name(), null, lx1jI.$openSource, lx1jI.$vertical);
                        }
                    }
                    PassbookImplProvider.this.isLiteSyncInProgress.set(false);
                    return Unit.INSTANCE;
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    PassbookImplProvider.this.isLiteSyncInProgress.set(false);
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                lx1jI = this;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.PassbookImplProvider$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY() {
            eszJ2B0a();
            MY3jR mY3jRAXYSYCVY = net.one97.paytm.passbook.AAnYcst.aXYSYCVY();
            mY3jRAXYSYCVY.subscribeToPPSEvent();
            mY3jRAXYSYCVY.initPassbookSyncManager();
        }

        public final void eszJ2B0a() {
            if (net.one97.paytm.passbook.AAnYcst.osx7Pl0E()) {
                return;
            }
            net.one97.paytm.passbook.AAnYcst.zDWsfFRp(new PassbookImplProvider(null));
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Gson $gson;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Gson gson, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$gson = gson;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.$gson, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return p507qi.MY3jR.eszJ2B0a.zDWsfFRp((ROakya) this.L$0, this.$gson);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ROakya rOakya, Continuation<? super p141ei.N1vNRFSd> continuation) {
            return ((N1vNRFSd) create(rOakya, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class RFQ3AA8 implements Df.RFQ3AA8 {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa eszJ2B0a;

        public RFQ3AA8(kotlinx.coroutines.SFMiYa sFMiYa) {
            this.eszJ2B0a = sFMiYa;
        }

        @Override // Df.RFQ3AA8
        public void onError(NetworkResponse networkResponse, boolean z10) {
            this.eszJ2B0a.resumeWith(Result.m429constructorimpl(null));
        }

        @Override // Df.RFQ3AA8
        public void onSuccess(String rawResponse, PostpaidTransactionEligibilityResponse postpaidTransactionEligibilityResponse) {
            PostpaidEligibilityBaseResponse baseResponse;
            Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
            if (postpaidTransactionEligibilityResponse != null && (baseResponse = postpaidTransactionEligibilityResponse.getBaseResponse()) != null) {
                kotlinx.coroutines.SFMiYa sFMiYa = this.eszJ2B0a;
                if (Intrinsics.areEqual(baseResponse.getAccountStatus(), "ACTIVE") && baseResponse.getAvailableLimit() != null && baseResponse.getOutstandingBalance() != null) {
                    Double availableLimit = baseResponse.getAvailableLimit();
                    String string = availableLimit != null ? availableLimit.toString() : null;
                    Double outstandingBalance = baseResponse.getOutstandingBalance();
                    sFMiYa.resumeWith(Result.m429constructorimpl(new p537ri.Bv3FS(string, outstandingBalance != null ? outstandingBalance.toString() : null)));
                    return;
                }
            }
            this.eszJ2B0a.resumeWith(Result.m429constructorimpl(null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class W7Cnq5 implements IVerticalCallbackListener {
        public final /* synthetic */ RNKsLmd.MY3jR eszJ2B0a;

        public W7Cnq5(RNKsLmd.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Pair data) {
            Intrinsics.checkNotNullParameter(data, "data");
            RNKsLmd.MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.onSuccess((String) data.getSecond());
            }
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        public void onError(SFVerticalErrorModel errorModel) {
            Intrinsics.checkNotNullParameter(errorModel, "errorModel");
            RNKsLmd.MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.onError(errorModel.getErrorMsg());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class XbU7b implements SFCallbackListener {
        public final /* synthetic */ PassbookImplProvider aXYSYCVY;
        public final /* synthetic */ Context eLbhX59K;
        public final /* synthetic */ AfGFIA eszJ2B0a;

        public XbU7b(AfGFIA afGFIA, PassbookImplProvider passbookImplProvider, Context context) {
            this.eszJ2B0a = afGFIA;
            this.aXYSYCVY = passbookImplProvider;
            this.eLbhX59K = context;
        }

        @Override // net.one97.storefront.network.SFCallbackListener
        public void onFailure(int i10, IJRPaytmDataModel dataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(dataModel, "dataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            this.aXYSYCVY.setDefaultUpiBanner(this.eLbhX59K, this.eszJ2B0a);
        }

        @Override // net.one97.storefront.network.SFCallbackListener
        public void onSuccess(SanitizedResponseModel sanitizedResponseModel) {
            Object next;
            List<Item> list;
            try {
                if (sanitizedResponseModel == null) {
                    this.aXYSYCVY.setDefaultUpiBanner(this.eLbhX59K, this.eszJ2B0a);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<T> it2 = sanitizedResponseModel.getRvWidgets().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual("user_upi_options", ((View) next).getProperties().getCustomType()));
                View view = (View) next;
                if (view != null && (list = view.mItems) != null) {
                    for (Item item : list) {
                        arrayList.add(new UpiBannerItem(item.getmName(), item.getUrl(), item.getmImageUrl(), null));
                    }
                }
                this.eszJ2B0a.setValue(arrayList);
            } catch (Exception e10) {
                this.aXYSYCVY.setDefaultUpiBanner(this.eLbhX59K, this.eszJ2B0a);
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }
    }

    public /* synthetic */ PassbookImplProvider(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PassbookRecentEntriesComposable$lambda$10(QwG7ExJ qwG7ExJ) {
        return (String) qwG7ExJ.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PassbookRecentEntriesComposable$lambda$13$lambda$12(PassbookImplProvider passbookImplProvider, p773zh.RFQ3AA8 rfq3aa8, p773zh.MY3jR action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof zh.MY3jR.AAnYcst) {
            passbookImplProvider.triggerDeeplink(passbookImplProvider.getStringFromGTM("passbook_receive_money_deeplink", "paytmmp://cash_wallet?featuretype=passbook&tab=passbook_search_filter&txnCategory=money_received"), ((zh.MY3jR.AAnYcst) action).eszJ2B0a());
            p773zh.RFQ3AA8.zPJpxWz(rfq3aa8, "passbook_view_all_clicked", null, 2, null);
        } else if (action instanceof p773zh.MY3jR.C2401MY3jR) {
            p773zh.MY3jR.C2401MY3jR c2401MY3jR = (p773zh.MY3jR.C2401MY3jR) action;
            rfq3aa8.eLbhX59K(c2401MY3jR.eszJ2B0a(), c2401MY3jR.aXYSYCVY());
        } else {
            if (!Intrinsics.areEqual(action, zh.MY3jR.RFQ3AA8.eszJ2B0a)) {
                throw new NoWhenBranchMatchedException();
            }
            rfq3aa8.dUI84();
        }
        return Unit.INSTANCE;
    }

    private static final p744yh.AAnYcst PassbookRecentEntriesComposable$lambda$9(QwG7ExJ qwG7ExJ) {
        return (p744yh.AAnYcst) qwG7ExJ.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final net.one97.paytm.passbook.uthlisting.data.repo.GU39Hcg getDeltaRepository() {
        return (net.one97.paytm.passbook.uthlisting.data.repo.GU39Hcg) this.deltaRepository.getValue();
    }

    private final int getLiteSyncCooldownInterval() {
        return ((Number) this.liteSyncCooldownInterval.getValue()).intValue();
    }

    private final int getPageSizeForChat() {
        return ((Number) this.pageSizeForChat.getValue()).intValue();
    }

    private final net.one97.paytm.passbook.passbookupiinteractor.AAnYcst getPbUpiInteractionImpl() {
        return (net.one97.paytm.passbook.passbookupiinteractor.AAnYcst) this.pbUpiInteractionImpl.getValue();
    }

    @JvmStatic
    public static final void init() {
        INSTANCE.eszJ2B0a();
    }

    @JvmStatic
    public static final void initPassbookAfterHomeSettle() {
        INSTANCE.aXYSYCVY();
    }

    private final boolean isAppManagerInitialised() {
        if (CJRJarvisApplication.INSTANCE.aXYSYCVY().getAppManager() != null) {
            return true;
        }
        Ac.HicDZW.zDWsfFRp(new Exception("PassbookImplProvider::AppManager is not initialised"));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int liteSyncCooldownInterval_delegate$lambda$1(PassbookImplProvider passbookImplProvider) {
        return passbookImplProvider.getIntFromGTM("passbook_updatesCooldownInterval", 30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int pageSizeForChat_delegate$lambda$2() {
        return GTMLoader.eszJ2B0a.sMxPLer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final net.one97.paytm.passbook.passbookupiinteractor.AAnYcst pbUpiInteractionImpl_delegate$lambda$3() {
        return new net.one97.paytm.passbook.passbookupiinteractor.AAnYcst();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDefaultUpiBanner(Context context, AfGFIA responseLiveData) {
        if (context != null) {
            responseLiveData.setValue(RNKsLmd.eszJ2B0a.qCP0O(context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showBanners(Context context, List<? extends View> rvWidgets, RecyclerView recyclerView, FragmentManager supportFragmentManager, StoreFrontGAHandler gaListener, ViewGroup container) {
        net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(recyclerView, false, 1, null);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(new JQAVH(context, supportFragmentManager, gaListener, rvWidgets));
        if (rvWidgets.isEmpty() || container == null) {
            return;
        }
        p236hl.MY3jR.oZ7qYn(p236hl.MY3jR.eszJ2B0a, container, null, Integer.valueOf(p497q7.Lx1jI.bsO5Vo(2) * (-1)), null, null, 13, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCheckBalanceBioAuthActivation$lambda$8(Function1 function1, Mf.RFQ3AA8 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof Mf.RFQ3AA8.AAnYcst) {
            Mf.RFQ3AA8.AAnYcst aAnYcst = (Mf.RFQ3AA8.AAnYcst) result;
            function1.invoke(new p628ui.MY3jR((String) aAnYcst.eszJ2B0a().get(p524r4.HicDZW.KEY_ACC_REF_ID), (String) aAnYcst.eszJ2B0a().get("requestId"), (String) aAnYcst.eszJ2B0a().get("mpin")));
        } else {
            if (!(result instanceof Mf.RFQ3AA8.LNd998w) && !(result instanceof Mf.RFQ3AA8.C0123RFQ3AA8) && !(result instanceof Mf.RFQ3AA8.MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            function1.invoke(p628ui.MY3jR.zDWsfFRp.eszJ2B0a());
        }
        return Unit.INSTANCE;
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void PassbookRecentEntriesComposable(String str, final p773zh.RFQ3AA8 uiState, Function0<Unit> onScrollToBottom, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(onScrollToBottom, "onScrollToBottom");
        sFMiYa.rJCQt16(1080788367);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1080788367, i10, -1, "net.one97.paytm.passbook.PassbookImplProvider.PassbookRecentEntriesComposable (PassbookImplProvider.kt:768)");
        }
        QwG7ExJ qwG7ExJAXYSYCVY = SvaBAkIt.aXYSYCVY(uiState.zDWsfFRp(), null, sFMiYa, 0, 1);
        QwG7ExJ qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(str, sFMiYa, i10 & 14);
        String strPassbookRecentEntriesComposable$lambda$10 = PassbookRecentEntriesComposable$lambda$10(qwG7ExJJAM6dcNA);
        sFMiYa.rJCQt16(-864395082);
        int i11 = (i10 & 112) ^ 48;
        boolean zMTWLV = sFMiYa.mTWLV(qwG7ExJJAM6dcNA) | ((i11 > 32 && sFMiYa.aNB31q(uiState)) || (i10 & 48) == 32);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new AAnYcst(uiState, qwG7ExJJAM6dcNA, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.runtime.CWlPQz9u.dUI84(strPassbookRecentEntriesComposable$lambda$10, (Function2) objSgXstV, sFMiYa, 0);
        p744yh.AAnYcst aAnYcstPassbookRecentEntriesComposable$lambda$9 = PassbookRecentEntriesComposable$lambda$9(qwG7ExJAXYSYCVY);
        sFMiYa.rJCQt16(-864387164);
        boolean zANB31q = sFMiYa.aNB31q(this) | ((i11 > 32 && sFMiYa.aNB31q(uiState)) || (i10 & 48) == 32);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.GU39Hcg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PassbookImplProvider.PassbookRecentEntriesComposable$lambda$13$lambda$12(this.njNibPNp, uiState, (p773zh.MY3jR) obj);
                }
            };
            sFMiYa.z3luKc(objSgXstV2);
        }
        sFMiYa.uYRSwDm();
        net.one97.paytm.passbook.receivemoney.ui.SFMiYa.oZ7qYn(aAnYcstPassbookRecentEntriesComposable$lambda$9, onScrollToBottom, (Function1) objSgXstV2, sFMiYa, (i10 >> 3) & 112);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void cancelPassbookSyncWorker() {
        net.one97.paytm.passbook.JQAVH.eszJ2B0a.eszJ2B0a(CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    public boolean checkErrorCodeFromCommonUtility(Activity activity, Exception error) {
        return UvR31Td.ivfTYNl(activity, error);
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public long currentTimeMillis() {
        return ZQB7k.eszJ2B0a.ivfTYNl();
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void deleteAllEntriesOfPPSDataFromUthRecords() {
        RNKsLmd.eszJ2B0a.z3luKc();
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void deleteUthCacheData(boolean isClearPrefs) {
        if (isClearPrefs) {
            p477pi.HicDZW.eszJ2B0a.aXYSYCVY();
            net.one97.paytm.passbook.AAnYcst.eszJ2B0a();
        }
        RNKsLmd.eszJ2B0a.egsKh();
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void deleteUthCacheDataExceptPPSDataFailureCases(boolean isClearPrefs) {
        if (isClearPrefs) {
            p477pi.HicDZW.eszJ2B0a.aXYSYCVY();
        }
        RNKsLmd.eszJ2B0a.ceTXybVl();
    }

    public kotlinx.coroutines.flow.HicDZW fetchRecentsTxnContacts(String query, int limit, long fromTimestamp) {
        Intrinsics.checkNotNullParameter(query, "query");
        try {
            String[] strArr = (String[]) StringsKt.split$default((CharSequence) getStringFromGTM("pbChatCustomTypes", ChannelCustomType.Types.P2P.USER), new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
            return ChatDeepLinkHandler.uTIfLNK0(getApplicationContext()).zDWsfFRp(CJRCommonNetworkCall.VerticalId.TPAP_PASSBOOK, new ChatChannelQuery.Builder().setSearchQuery(query).setCustomTypes(ChannelCustomType.INSTANCE.custom((String[]) Arrays.copyOf(strArr, strArr.length))).setLimit(limit).setFromTimestamp(fromTimestamp).build());
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    public void fireChatDeeplink(Context context, CJRCommonNetworkCall.VerticalId verticalId, MPCChatChannel mpcChatChannel, String refId, MPCChatSourceTracker sourceTracker) {
        if (context == null || verticalId == null || mpcChatChannel == null || sourceTracker == null) {
            return;
        }
        ChatDeepLinkHandler.d3penA(ChatDeepLinkHandler.eszJ2B0a, context, verticalId, mpcChatChannel, refId, sourceTracker, false, false, false, 224, null);
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void fireChatForSplitDeeplink(Double amount, String splitName, String splitDesc, Context context) {
        if (amount == null || splitName == null || context == null) {
            return;
        }
        ChatDeepLinkHandler.eszJ2B0a.fIz14cTt(context, new SplitLaunchDetail(amount.doubleValue(), splitName, splitDesc, ChatLaunchMode.NONE, CJRCommonNetworkCall.VerticalId.TPAP_PASSBOOK));
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void fireDeeplink(String deeplink, Activity activity) {
        net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.zPJpxWz(activity, deeplink, null, null);
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void fireUthHawkeyeEvent(String flowName, String customMessage, String customMessage1, String customMessage2, String customMessage3, String customMessage4, String additionalMessage, String errorMessage) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1(passbookVerticalId().name());
        n1vNRFSd.tV9jQB5(flowName);
        n1vNRFSd.pIeOLUO0(customMessage);
        n1vNRFSd.cNOKsX(customMessage1);
        n1vNRFSd.u4hrVG5i(customMessage2);
        n1vNRFSd.zgyCN88q(customMessage3);
        n1vNRFSd.ax4dV(customMessage4);
        n1vNRFSd.pfHToxF(errorMessage);
        n1vNRFSd.ksKCnVS("None");
        if (additionalMessage != null && additionalMessage.length() != 0) {
            n1vNRFSd.qTUhfZ(additionalMessage);
        }
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, getApplicationContext());
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public Context getApplicationContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public String getApplicationId() {
        return "net.one97.paytm";
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public boolean getBooleanFromGTM(String key, boolean defaultValue) {
        return isAppManagerInitialised() ? net.one97.paytm.gtm.GTMLoader.pGHyP().mK94T(key, defaultValue) : defaultValue;
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public String getBuildType() {
        return "release";
    }

    public int getIntFromGTM(String key) {
        if (isAppManagerInitialised()) {
            return net.one97.paytm.gtm.GTMLoader.pGHyP().k1RnCK1W(key);
        }
        return -1;
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public String getLocalisedString(Context context, String key) {
        p563se.N1vNRFSd n1vNRFSdZDWsfFRp;
        Intrinsics.checkNotNullParameter(context, "context");
        ContextThemeWrapper contextThemeWrapperOsx7Pl0E = p563se.W7Cnq5.osx7Pl0E(context);
        p563se.HicDZW hicDZW = contextThemeWrapperOsx7Pl0E instanceof p563se.HicDZW ? (p563se.HicDZW) contextThemeWrapperOsx7Pl0E : null;
        Resources resources = hicDZW != null ? hicDZW.getResources() : null;
        p563se.U080F u080f = resources instanceof p563se.U080F ? (p563se.U080F) resources : null;
        if (key == null || u080f == null || (n1vNRFSdZDWsfFRp = u080f.zDWsfFRp()) == null) {
            return null;
        }
        return n1vNRFSdZDWsfFRp.ivfTYNl(BgOcqi.eLbhX59K(context), key, 0);
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public Object getPostpaidBalance(String str, Continuation<? super p537ri.Bv3FS> continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        MTSDKInteractor.eszJ2B0a.sMxPLer(getApplicationContext(), new p230hf.AAnYcst("UTH", "loc"), new RFQ3AA8(vI3TfJlk), passbookVerticalId());
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public p773zh.RFQ3AA8 getRecentStateGenerator(int numEntries, FragmentActivity viewModelStoreOwner) {
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        return new p773zh.RFQ3AA8(numEntries, viewModelStoreOwner);
    }

    public String getStringFromGTM(String key) {
        if (isAppManagerInitialised()) {
            return net.one97.paytm.gtm.GTMLoader.pGHyP().mO2eijT(key);
        }
        return null;
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public kotlinx.coroutines.flow.HicDZW getTransactionsAsPagingData(String identifier, String customType, boolean enablePlaceholders, String source, CJRCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        p171fi.AAnYcst.eszJ2B0a.zPJpxWz(string, identifier, customType, enablePlaceholders, source, vertical);
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        return new LNd998w(getUTHPagingRepository().aXYSYCVY(identifier, customType, enablePlaceholders, getPageSizeForChat(), source, vertical, string), new Gson(), intRef, string, identifier, customType, longRef, source, vertical);
    }

    public net.one97.paytm.passbook.uthledger.data.repository.MY3jR getUTHPagingRepository() {
        return new net.one97.paytm.passbook.uthledger.data.repository.RFQ3AA8();
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public ZKBAd getUpiPassbookCTAsBanner(Context context) {
        AfGFIA afGFIA = new AfGFIA();
        String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(context, getStringFromGTM("pbUpiPassbookCtaBannerUrl", "https://storefront.paytm.com/v2/h/upi-passbook-android"));
        if (CJRJarvisApplication.INSTANCE.osx7Pl0E()) {
            strAXYSYCVY = strAXYSYCVY + "&theme=dark";
        }
        SFInterface.INSTANCE.getStoreFrontReponse(strAXYSYCVY, new HashMap<>(), CJRCommonNetworkCall.VerticalId.TPAP_PASSBOOK, new XbU7b(afGFIA, this, context));
        return afGFIA;
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void getUserName(Context context, RNKsLmd.MY3jR listener) {
        if (context != null) {
            Qq2TyU2J.eszJ2B0a.dUI84(context, new W7Cnq5(listener));
        }
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public String getUserStage() {
        net.one97.paytm.pluginupi.common.utils.QLaNltKD.MY3jR mY3jR = net.one97.paytm.pluginupi.common.utils.QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).bsO5Vo(SFConstants.USER_STAGE, null, false);
    }

    public net.one97.paytm.passbook.uthlisting.data.repo.GU39Hcg getUthDeltaRepository() {
        return new net.one97.paytm.passbook.uthlisting.data.repo.HicDZW();
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public ContextWrapper getWrapedContextWithRestring(Context context) {
        ContextThemeWrapper contextThemeWrapperOsx7Pl0E = p563se.W7Cnq5.osx7Pl0E(context);
        Intrinsics.checkNotNullExpressionValue(contextThemeWrapperOsx7Pl0E, "wrapContext(...)");
        return contextThemeWrapperOsx7Pl0E;
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void initPassbookSyncManager() {
        net.one97.paytm.passbook.JQAVH.eszJ2B0a.ivfTYNl(CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public boolean isAllDataFetchedInBackground() {
        return p477pi.HicDZW.eszJ2B0a.eImdmIyv();
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public boolean isDarkModeEnabled() {
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        return boolAkPTh9t.booleanValue();
    }

    public Object isTxnExistInCache(String str, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, Continuation<? super Boolean> continuation) {
        return getUTHPagingRepository().eszJ2B0a(str, str2, str3, verticalId, continuation);
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public Object isUpiLiteBinded(Continuation<? super Boolean> continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        UpiPluginUPILiteInteractor.eszJ2B0a.hdY4U1I(C6.AAnYcst.aXYSYCVY.osx7Pl0E(getApplicationContext(), CJRCommonNetworkCall.VerticalId.TPAP_UPI).bsO5Vo("liteEligibleAccRefId", "", false), new GU39Hcg(vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public boolean isUpiLiteSupported() {
        return UpiPluginUPILiteInteractor.eszJ2B0a.wsnPLH();
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public boolean isUserWhitelistedForBackgroundSync() {
        return new Bh.MY3jR(new Ch.MY3jR()).aXYSYCVY("SyncManagerV2");
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void logAdditionalNetworkLog(String requestId, String data1, String data2) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(data1, "data1");
        Intrinsics.checkNotNullParameter(data2, "data2");
        net.one97.paytm.network.AAnYcst.eszJ2B0a.aXYSYCVY(requestId, MapsKt.mapOf(TuplesKt.to(net.one97.paytm.network.XbU7b.KEY1, data1), TuplesKt.to(net.one97.paytm.network.XbU7b.KEY2, data2)));
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public String maskSensitiveInfo(String value) {
        String strAXYSYCVY;
        if (value == null) {
            return null;
        }
        Vf.MY3jR mY3jRIvfTYNl = Vf.AAnYcst.eszJ2B0a.ivfTYNl(value);
        return (mY3jRIvfTYNl == null || (strAXYSYCVY = mY3jRIvfTYNl.aXYSYCVY()) == null) ? value : strAXYSYCVY;
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void offlinePendingStatusCheck(String sourceTxnId, String screen) {
        Intrinsics.checkNotNullParameter(sourceTxnId, "sourceTxnId");
        Intrinsics.checkNotNullParameter(screen, "screen");
        p657vh.MY3jR.eszJ2B0a.zDWsfFRp(sourceTxnId);
        MTSDKInteractor.eszJ2B0a.wtGiK9b(getApplicationContext(), null, passbookVerticalId(), screen, sourceTxnId);
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void openCSTOrderIssueUsingCstPojo(AppCompatActivity activity, String cstOrderItem) {
        Bundle bundle = new Bundle();
        bundle.putString("cstorderItem", cstOrderItem);
        net.one97.paytm.deeplink.AAnYcst.q1ORKN(activity, bundle, null);
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void openChatProfile(Context context, ChatPayeeUser receiver, MPCChatSourceTracker sourceTracker) {
        if (context == null || receiver == null || sourceTracker == null) {
            return;
        }
        ChatDeepLinkHandler.eszJ2B0a.rrOpSI(context, receiver, CJRCommonNetworkCall.VerticalId.TPAP_PASSBOOK, Boolean.valueOf(getBooleanFromGTM("passbook_canPayChatProfile", true)), sourceTracker);
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public net.one97.paytm.passbook.passbookupiinteractor.MY3jR passbookUpiInteraction() {
        return getPbUpiInteractionImpl();
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public CJRCommonNetworkCall.VerticalId passbookVerticalId() {
        return CJRCommonNetworkCall.VerticalId.TPAP_PASSBOOK;
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void publishDeletedOfflineTxn(List<String> txnIdList) {
        Intrinsics.checkNotNullParameter(txnIdList, "txnIdList");
        Objects.toString(txnIdList);
        ChatDeepLinkHandler.eszJ2B0a.pXVfQS(getApplicationContext(), txnIdList);
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void sendNewCustomPulseEventsWithMultipleLabel(Context context, String category, String action, ArrayList<String> labels, String value, String screenName, String verticalId) {
        Objects.toString(labels);
        net.one97.paytm.gtm.LNd998w.iH2Sq1o7(context, category, action, labels, value, screenName, verticalId);
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void setPassbookAdBanner(Context context, String url, WeakReference<RecyclerView> weakRV, FragmentActivity fragmentActivity, rh.RFQ3AA8.AAnYcst listener, ViewGroup container) {
        String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(fragmentActivity, url);
        if (isDarkModeEnabled()) {
            strAXYSYCVY = strAXYSYCVY + "&theme=dark";
        }
        SFInterface sFInterface = SFInterface.INSTANCE;
        Intrinsics.checkNotNull(strAXYSYCVY);
        sFInterface.getStoreFrontReponse(strAXYSYCVY, new HashMap<>(), CJRCommonNetworkCall.VerticalId.TPAP_PASSBOOK, new HicDZW(fragmentActivity, weakRV, listener, this, container));
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void showCheckBalanceBioAuthActivation(FragmentActivity activity, Instrument instrument, final Function1<? super p628ui.MY3jR, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        try {
            if (!net.one97.paytm.pluginupi.common.utils.MY3jR.eszJ2B0a.zPJpxWz(activity)) {
                onComplete.invoke(p628ui.MY3jR.zDWsfFRp.eszJ2B0a());
                return;
            }
            Meta meta = instrument.getMeta();
            BioAuthInvite bioAuthInvite = meta != null ? meta.getBioAuthInvite() : null;
            String vpa = bioAuthInvite != null ? bioAuthInvite.getVpa() : null;
            String str = vpa == null ? "" : vpa;
            String strSubstringAfterLast = StringsKt.substringAfterLast(str, '@', "");
            List<BioAuthCredAllowed> credsAllowed = bioAuthInvite != null ? bioAuthInvite.getCredsAllowed() : null;
            if (credsAllowed == null) {
                credsAllowed = CollectionsKt.emptyList();
            }
            List<BioAuthCredAllowed> list = credsAllowed;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (BioAuthCredAllowed bioAuthCredAllowed : list) {
                arrayList.add(new MTCredsAllowed(bioAuthCredAllowed.getCredsAllowedDLength(), bioAuthCredAllowed.getCredsAllowedDType(), bioAuthCredAllowed.getCredsAllowedSubType(), bioAuthCredAllowed.getCredsAllowedType(), bioAuthCredAllowed.getDLength()));
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            String title = instrument.getTitle();
            if (title == null) {
                title = "";
            }
            String logoUrl = instrument.getLogoUrl();
            if (logoUrl == null) {
                logoUrl = "";
            }
            String subtitle = instrument.getSubtitle();
            String accRefID = bioAuthInvite != null ? bioAuthInvite.getAccRefID() : null;
            String str2 = accRefID == null ? "" : accRefID;
            String bioAuthRef = bioAuthInvite != null ? bioAuthInvite.getBioAuthRef() : null;
            net.one97.paytm.moneytransfer.sprint.bioauth.Bv3FS.eszJ2B0a.oZ7qYn(activity, p168ff.MY3jR.CHECK_BALANCE, new net.one97.paytm.moneytransfer.sprint.bioauth.VVpVRy(title, logoUrl, "", subtitle, str2, str, strSubstringAfterLast, "uth_check_balance", bioAuthRef == null ? "" : bioAuthRef, bioAuthInvite != null ? bioAuthInvite.getBankRefUrl() : null, net.one97.paytm.moneytransfer.sprint.bioauth.SFMiYa.eszJ2B0a(arrayList2), "0", null, null, 12288, null), new Function1() { // from class: net.one97.paytm.passbook.W7Cnq5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PassbookImplProvider.showCheckBalanceBioAuthActivation$lambda$8(onComplete, (Mf.RFQ3AA8) obj);
                }
            });
        } catch (Exception e10) {
            e10.getMessage();
            onComplete.invoke(p628ui.MY3jR.zDWsfFRp.eszJ2B0a());
        }
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void showSessionTimeoutAlert(Activity activity, String targetClassName, Bundle bundle, Exception error, boolean finishCurrent, boolean startForResult) {
        UvR31Td.wtGiK9b(activity, targetClassName, bundle, error, finishCurrent, startForResult);
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public IDClkQ0 subscribeToPPSEvent() {
        return QChIE25g.njNibPNp.ivfTYNl();
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void syncLatestTransactions(String openSource, CJRCommonNetworkCall.VerticalId vertical, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(openSource, "openSource");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!this.isLiteSyncInProgress.compareAndSet(false, true)) {
            p171fi.AAnYcst.eszJ2B0a.q1ORKN(string, "already_in_progress", null, openSource, vertical);
            return;
        }
        if (System.currentTimeMillis() - this.liteSyncLastHitTime.get() <= ((long) getLiteSyncCooldownInterval()) * 1000) {
            p171fi.AAnYcst.eszJ2B0a.q1ORKN(string, "cooldown_interval_not_over", null, openSource, vertical);
            return;
        }
        this.liteSyncLastHitTime.set(System.currentTimeMillis());
        p171fi.AAnYcst.eszJ2B0a.uTIfLNK0(string, openSource, vertical);
        if (scope == null) {
            scope = this.fallbackScope;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), null, new Lx1jI(openSource, string, vertical, null), 2, null);
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public void triggerDeeplink(String deeplink, Context context) {
        net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.zPJpxWz(context, deeplink, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // net.one97.paytm.passbook.MY3jR
    public Object upiLiteBalance(Continuation<? super String> continuation) {
        Bv3FS bv3FS;
        if (continuation instanceof Bv3FS) {
            bv3FS = (Bv3FS) continuation;
            int i10 = bv3FS.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bv3FS.label = i10 - Integer.MIN_VALUE;
            } else {
                bv3FS = new Bv3FS(continuation);
            }
        } else {
            bv3FS = new Bv3FS(continuation);
        }
        Object objE0iijGfH = bv3FS.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = bv3FS.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objE0iijGfH);
                C6.AAnYcst aAnYcstOsx7Pl0E = C6.AAnYcst.aXYSYCVY.osx7Pl0E(getApplicationContext(), CJRCommonNetworkCall.VerticalId.TPAP_UPI);
                UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                String strBsO5Vo = aAnYcstOsx7Pl0E.bsO5Vo("liteEligibleAccRefId", "", false);
                String strName = passbookVerticalId().name();
                bv3FS.label = 1;
                objE0iijGfH = upiPluginUPILiteInteractor.e0iijGfH(strBsO5Vo, strName, bv3FS);
                if (objE0iijGfH == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objE0iijGfH);
            }
            String str = (String) objE0iijGfH;
            if (str != null) {
                Boxing.boxDouble(Double.parseDouble(str));
            }
            return str;
        } catch (Exception unused) {
            return null;
        }
    }

    private PassbookImplProvider() {
        this.isLiteSyncInProgress = new AtomicBoolean(false);
        this.liteSyncLastHitTime = new AtomicLong(0L);
        this.deltaRepository = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.njNibPNp.getUthDeltaRepository();
            }
        });
        this.fallbackScope = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null));
        this.liteSyncCooldownInterval = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PassbookImplProvider.liteSyncCooldownInterval_delegate$lambda$1(this.njNibPNp));
            }
        });
        this.pageSizeForChat = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PassbookImplProvider.pageSizeForChat_delegate$lambda$2());
            }
        });
        this.pbUpiInteractionImpl = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PassbookImplProvider.pbUpiInteractionImpl_delegate$lambda$3();
            }
        });
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public int getIntFromGTM(String key, int defaultValue) {
        return isAppManagerInitialised() ? net.one97.paytm.gtm.GTMLoader.pGHyP().pIeOLUO0(key, defaultValue) : defaultValue;
    }

    @Override // net.one97.paytm.passbook.MY3jR
    public String getStringFromGTM(String key, String defaultValue) {
        if (!isAppManagerInitialised()) {
            return defaultValue == null ? "" : defaultValue;
        }
        String strKHUok5hr = net.one97.paytm.gtm.GTMLoader.pGHyP().kHUok5hr(key, defaultValue);
        Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
        return strKHUok5hr;
    }

    public void showSessionTimeoutAlert(Activity activity, Fragment fragment, String targetClassName, Bundle bundle, Exception error, boolean finishCurrent, boolean startForResult) {
        UvR31Td.eImdmIyv(activity, fragment, targetClassName, bundle, error, finishCurrent, startForResult);
    }
}
