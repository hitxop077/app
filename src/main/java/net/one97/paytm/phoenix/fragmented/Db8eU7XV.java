package net.one97.paytm.phoenix.fragmented;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.BcXKTU;
import com.paytm.network.CellularNetworkHelper;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.HashSet;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.MNBnd;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.AlertDialogDetails;
import net.one97.paytm.phoenix.data.AlwaysActiveBridgeResponse;
import net.one97.paytm.phoenix.data.BottomNavigationBarConfig;
import net.one97.paytm.phoenix.data.DomainControlErrorData;
import net.one97.paytm.phoenix.data.NetworkBindingFunc;
import net.one97.paytm.phoenix.data.NewPhoenixContainerData;
import net.one97.paytm.phoenix.data.PhoenixLoaderUIConfig;
import net.one97.paytm.phoenix.data.PhoenixRetryModel;
import net.one97.paytm.phoenix.data.PhoenixTitleBarPluginEvent;
import net.one97.paytm.phoenix.data.PhoenixUiConfig;
import net.one97.paytm.phoenix.data.SwitchMobileNetworkRequest;
import net.one97.paytm.phoenix.data.ToastDetails;
import net.one97.paytm.phoenix.data.UrlRedirectionData;
import net.one97.paytm.phoenix.data.WebPdfModel;
import net.one97.paytm.phoenix.manager.EventPubSubManager;
import net.one97.paytm.phoenix.provider.AppData;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import net.one97.paytm.phoenix.ui.C7hy1o;
import net.one97.paytm.phoenix.ui.Ctz0A;
import net.one97.paytm.phoenix.ui.EfnyevO;
import net.one97.paytm.phoenix.ui.PhoenixContainerActivityViewModel;
import net.one97.paytm.phoenix.ui.PhoenixWebView;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.viewmodel.Event;
import net.one97.paytm.phoenix.viewmodel.PhoenixContainerViewModelFactory;
import net.one97.paytm.phoenix.viewmodel.PhoenixViewModel;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0094\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0014\b\u0017\u0018\u0000 Ø\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002Ù\u0002B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0007J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0007J\u000f\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0007J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0007J\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u001f\u0010\u0007J\u000f\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010\u0007J\u0017\u0010#\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u0010H\u0002¢\u0006\u0004\b&\u0010\u0007J\u000f\u0010'\u001a\u00020\u0010H\u0002¢\u0006\u0004\b'\u0010\u0007J\u000f\u0010(\u001a\u00020\u0010H\u0002¢\u0006\u0004\b(\u0010\u0007J\u000f\u0010)\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010\u0007J\u000f\u0010*\u001a\u00020\u0010H\u0002¢\u0006\u0004\b*\u0010\u0007J\u0017\u0010-\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u0010\u0007J\u000f\u00100\u001a\u00020\u0010H\u0002¢\u0006\u0004\b0\u0010\u0007J\u0017\u00103\u001a\u00020\u00102\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00102\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0010H\u0002¢\u0006\u0004\b9\u0010\u0007J\u0017\u0010;\u001a\u00020\u00102\u0006\u0010:\u001a\u00020!H\u0002¢\u0006\u0004\b;\u0010$J\u000f\u0010<\u001a\u00020\u0010H\u0002¢\u0006\u0004\b<\u0010\u0007J\u000f\u0010=\u001a\u00020\u0010H\u0002¢\u0006\u0004\b=\u0010\u0007J\u000f\u0010>\u001a\u00020\u0010H\u0002¢\u0006\u0004\b>\u0010\u0007J\u0017\u0010A\u001a\u00020\u00102\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bA\u0010BJ#\u0010G\u001a\u00020\u00102\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0010H\u0002¢\u0006\u0004\bI\u0010\u0007J\u000f\u0010J\u001a\u00020\u0010H\u0002¢\u0006\u0004\bJ\u0010\u0007J\u000f\u0010K\u001a\u00020\u0012H\u0002¢\u0006\u0004\bK\u0010\u0014J\u000f\u0010L\u001a\u00020\u0010H\u0002¢\u0006\u0004\bL\u0010\u0007J\u000f\u0010M\u001a\u00020\u0012H\u0002¢\u0006\u0004\bM\u0010\u0014J\u000f\u0010N\u001a\u00020\u0012H\u0002¢\u0006\u0004\bN\u0010\u0014J\u000f\u0010O\u001a\u00020\u0010H\u0002¢\u0006\u0004\bO\u0010\u0007J\u000f\u0010P\u001a\u00020\u0010H\u0002¢\u0006\u0004\bP\u0010\u0007J\u0017\u0010S\u001a\u00020\u00102\u0006\u0010R\u001a\u00020QH\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00102\u0006\u0010R\u001a\u00020QH\u0002¢\u0006\u0004\bU\u0010TJ\u0017\u0010V\u001a\u00020\u00102\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bV\u0010BJ\u0013\u0010Y\u001a\u00060WR\u00020XH\u0004¢\u0006\u0004\bY\u0010ZJ\u0017\u0010]\u001a\u00020\u00102\u0006\u0010\\\u001a\u00020[H\u0016¢\u0006\u0004\b]\u0010^J\u0019\u0010`\u001a\u00020\u00102\b\u0010_\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\b`\u0010aJ\u0019\u0010c\u001a\u00020b2\b\u0010_\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bc\u0010dJ+\u0010h\u001a\u00020\r2\u0006\u0010e\u001a\u00020b2\b\u0010g\u001a\u0004\u0018\u00010f2\b\u0010_\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bh\u0010iJ!\u0010k\u001a\u00020\u00102\u0006\u0010j\u001a\u00020\r2\b\u0010_\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u0010H\u0000¢\u0006\u0004\bm\u0010\u0007J\u000f\u0010n\u001a\u00020\u0012H\u0000¢\u0006\u0004\bn\u0010\u0014J\u000f\u0010o\u001a\u00020\u0012H\u0000¢\u0006\u0004\bo\u0010\u0014J\u000f\u0010p\u001a\u00020\u0010H\u0000¢\u0006\u0004\bp\u0010\u0007J\u000f\u0010r\u001a\u00020qH\u0000¢\u0006\u0004\br\u0010sJ\u000f\u0010u\u001a\u00020tH\u0000¢\u0006\u0004\bu\u0010vJ\u001f\u0010y\u001a\u00020\u00102\u0006\u0010w\u001a\u0002052\u0006\u0010x\u001a\u00020\u0012H\u0016¢\u0006\u0004\by\u0010zJ\u0017\u0010|\u001a\u00020\u00102\u0006\u0010{\u001a\u00020\u0012H\u0016¢\u0006\u0004\b|\u0010}J\u0017\u0010~\u001a\u00020\u00102\u0006\u0010{\u001a\u00020\u0012H\u0016¢\u0006\u0004\b~\u0010}J\u0017\u0010\u007f\u001a\u00020\u00102\u0006\u0010{\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u007f\u0010}J\u001c\u0010\u0082\u0001\u001a\u00020\u00102\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0000¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001c\u0010\u0085\u0001\u001a\u00020\u00102\b\u0010\u0081\u0001\u001a\u00030\u0084\u0001H\u0000¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0011\u0010\u0087\u0001\u001a\u00020\u0010H\u0000¢\u0006\u0005\b\u0087\u0001\u0010\u0007J\u001b\u0010\u0088\u0001\u001a\u00020\u00102\b\u0010_\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0005\b\u0088\u0001\u0010aJ\u0011\u0010\u0089\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0005\b\u0089\u0001\u0010\u0007J\u0011\u0010\u008a\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0005\b\u008a\u0001\u0010\u0007J\u0011\u0010\u008b\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0005\b\u008b\u0001\u0010\u0007J\u0011\u0010\u008c\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0005\b\u008c\u0001\u0010\u0007J\u001a\u0010\u008e\u0001\u001a\u00020\u00102\u0007\u0010\u008d\u0001\u001a\u00020EH\u0016¢\u0006\u0005\b\u008e\u0001\u0010aJ\u0011\u0010\u008f\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0005\b\u008f\u0001\u0010\u0007J\u0011\u0010\u0090\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0005\b\u0090\u0001\u0010\u0007J\u0015\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u0001H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0014\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0000H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0014\u0010\u0096\u0001\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J0\u0010\u009c\u0001\u001a\u00020\u00102\n\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0098\u00012\u0007\u0010\u009a\u0001\u001a\u0002052\u0007\u0010\u009b\u0001\u001a\u000205H\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J+\u0010 \u0001\u001a\u00020\u00102\u000e\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00020!0\u009e\u00012\u0007\u0010\u009a\u0001\u001a\u000205H\u0017¢\u0006\u0006\b \u0001\u0010¡\u0001J#\u0010¥\u0001\u001a\n\u0012\u0005\u0012\u00030¤\u00010£\u00012\u0007\u0010¢\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0011\u0010§\u0001\u001a\u00020\u0010H\u0000¢\u0006\u0005\b§\u0001\u0010\u0007J\u001c\u0010ª\u0001\u001a\u00020\u00102\b\u0010©\u0001\u001a\u00030¨\u0001H\u0000¢\u0006\u0006\bª\u0001\u0010«\u0001J\u0018\u0010\u00ad\u0001\u001a\u00020\u00102\u0007\u0010¬\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u00ad\u0001\u0010}J\u0011\u0010®\u0001\u001a\u00020\u0010H\u0000¢\u0006\u0005\b®\u0001\u0010\u0007J\u0011\u0010¯\u0001\u001a\u00020\u0010H\u0000¢\u0006\u0005\b¯\u0001\u0010\u0007J\u0011\u0010°\u0001\u001a\u00020\u0012H\u0000¢\u0006\u0005\b°\u0001\u0010\u0014J\u0011\u0010±\u0001\u001a\u00020\u0012H\u0000¢\u0006\u0005\b±\u0001\u0010\u0014J\u0011\u0010²\u0001\u001a\u00020\u0012H\u0000¢\u0006\u0005\b²\u0001\u0010\u0014J0\u0010µ\u0001\u001a\u00020\u00102\u0007\u0010\u009a\u0001\u001a\u0002052\u0007\u0010³\u0001\u001a\u0002052\n\u0010´\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0000¢\u0006\u0006\bµ\u0001\u0010¶\u0001J0\u0010·\u0001\u001a\u00020\u00102\u0007\u0010\u009a\u0001\u001a\u0002052\u0007\u0010³\u0001\u001a\u0002052\n\u0010´\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016¢\u0006\u0006\b·\u0001\u0010¶\u0001J5\u0010º\u0001\u001a\u00020\u00102\u0007\u0010\u009a\u0001\u001a\u0002052\u000e\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00020!0\u009e\u00012\b\u0010¹\u0001\u001a\u00030¸\u0001H\u0017¢\u0006\u0006\bº\u0001\u0010»\u0001J\u001a\u0010¾\u0001\u001a\u00020\u00102\b\u0010½\u0001\u001a\u00030¼\u0001¢\u0006\u0006\b¾\u0001\u0010¿\u0001J)\u0010Ã\u0001\u001a\u00020\u00122\t\u0010À\u0001\u001a\u0004\u0018\u00010\r2\n\u0010Â\u0001\u001a\u0005\u0018\u00010Á\u0001H\u0016¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u0015\u0010Æ\u0001\u001a\u0005\u0018\u00010Å\u0001H\u0014¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001R*\u0010Ï\u0001\u001a\u00030È\u00018\u0000@\u0000X\u0080.¢\u0006\u0018\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R*\u0010×\u0001\u001a\u00030Ð\u00018\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R,\u0010ß\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001\"\u0006\bÝ\u0001\u0010Þ\u0001R\u001c\u0010ã\u0001\u001a\u0005\u0018\u00010à\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R$\u0010ê\u0001\u001a\n\u0012\u0005\u0012\u00030å\u00010ä\u00018\u0006¢\u0006\u0010\n\u0006\bæ\u0001\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001R#\u0010ð\u0001\u001a\u0005\u0018\u00010ë\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bì\u0001\u0010í\u0001\u001a\u0006\bî\u0001\u0010ï\u0001R!\u0010õ\u0001\u001a\u00030ñ\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bò\u0001\u0010í\u0001\u001a\u0006\bó\u0001\u0010ô\u0001R\u001c\u0010ù\u0001\u001a\u0005\u0018\u00010ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u001c\u0010ý\u0001\u001a\u0005\u0018\u00010ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R\u0019\u0010\u0080\u0002\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R\u0019\u0010\u0082\u0002\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010ÿ\u0001R\u0019\u0010\u0083\u0002\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010ÿ\u0001R\u001a\u0010\u0087\u0002\u001a\u00030\u0084\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0085\u0002\u0010\u0086\u0002R\u0019\u0010\u0089\u0002\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010ÿ\u0001R\u0019\u0010\u008b\u0002\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010ÿ\u0001R\u0019\u0010\u008d\u0002\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0002\u0010ÿ\u0001R\u0019\u0010\u008f\u0002\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0002\u0010ÿ\u0001R\u001b\u0010\u0092\u0002\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0091\u0002R!\u0010\u0097\u0002\u001a\u00030\u0093\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0094\u0002\u0010í\u0001\u001a\u0006\b\u0095\u0002\u0010\u0096\u0002R!\u0010\u009c\u0002\u001a\u00030\u0098\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0099\u0002\u0010í\u0001\u001a\u0006\b\u009a\u0002\u0010\u009b\u0002R!\u0010¡\u0002\u001a\u00030\u009d\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009e\u0002\u0010í\u0001\u001a\u0006\b\u009f\u0002\u0010 \u0002R!\u0010¦\u0002\u001a\u00030¢\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b£\u0002\u0010í\u0001\u001a\u0006\b¤\u0002\u0010¥\u0002R,\u0010¬\u0002\u001a\u0005\u0018\u00010Å\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b§\u0002\u0010¨\u0002\u001a\u0006\b©\u0002\u0010Ç\u0001\"\u0006\bª\u0002\u0010«\u0002R\u0019\u0010®\u0002\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0002\u0010ÿ\u0001R\u001c\u0010±\u0002\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0002\u0010°\u0002R\u0019\u0010³\u0002\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0002\u0010ÿ\u0001R3\u0010º\u0002\u001a\u0005\u0018\u00010\u0084\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\b´\u0002\u0010µ\u0002\u0012\u0005\b¹\u0002\u0010\u0007\u001a\u0006\b¶\u0002\u0010·\u0002\"\u0006\b¸\u0002\u0010\u0086\u0001R\u001b\u0010½\u0001\u001a\u0005\u0018\u00010¼\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b~\u0010»\u0002R\u001c\u0010¿\u0002\u001a\u0005\u0018\u00010¼\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0002\u0010¾\u0002R)\u0010Ã\u0002\u001a\u0014\u0012\u000f\u0012\r À\u0002*\u0005\u0018\u00010¤\u00010¤\u00010£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0002\u0010Â\u0002R)\u0010Å\u0002\u001a\u0014\u0012\u000f\u0012\r À\u0002*\u0005\u0018\u00010¤\u00010¤\u00010£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0002\u0010Â\u0002R*\u0010Í\u0002\u001a\u00030Æ\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÇ\u0002\u0010È\u0002\u001a\u0006\bÉ\u0002\u0010Ê\u0002\"\u0006\bË\u0002\u0010Ì\u0002R*\u0010Ñ\u0002\u001a\u00030Æ\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÎ\u0002\u0010È\u0002\u001a\u0006\bÏ\u0002\u0010Ê\u0002\"\u0006\bÐ\u0002\u0010Ì\u0002R*\u0010Õ\u0002\u001a\u00030Æ\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÒ\u0002\u0010È\u0002\u001a\u0006\bÓ\u0002\u0010Ê\u0002\"\u0006\bÔ\u0002\u0010Ì\u0002R\u001f\u0010×\u0002\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÖ\u0002\u0010í\u0001\u001a\u0005\b×\u0002\u0010\u0014¨\u0006Ú\u0002"}, d2 = {"Lnet/one97/paytm/phoenix/fragmented/Db8eU7XV;", "Lsd/HicDZW;", "Landroidx/lifecycle/RkdvoZ;", "LJi/MY3jR$MY3jR;", "LOi/MY3jR;", "Landroid/view/View$OnTouchListener;", "<init>", "()V", "veWbWp", "()Landroidx/lifecycle/RkdvoZ;", "Landroid/widget/LinearLayout;", "tfU2Um2C", "()Landroid/widget/LinearLayout;", "Landroid/view/View;", "xpah1X", "()Landroid/view/View;", "", "tIhTLZm1", "", "qD9SsQx", "()Z", "viewReference", "s8FtmDOZ", "(Landroid/view/View;)V", "f90vzB", "zMO5wV", "uGqEAGg", "Lnet/one97/paytm/phoenix/provider/AppData;", "appDataState", "o4gzeD", "(Lnet/one97/paytm/phoenix/provider/AppData;)V", "lgDOB", "uVuh9VFA", "", "url", "yxYvjLW", "(Ljava/lang/String;)V", "v0f69u99", "fmcFfo9", "lKnpM7O", "b4iD7lts", "f5ULtAb", "hmKWj3", "Lnet/one97/paytm/phoenix/data/SwitchMobileNetworkRequest;", "switchRequest", "fqMRXWn", "(Lnet/one97/paytm/phoenix/data/SwitchMobileNetworkRequest;)V", "uzOFe9", "v7YrX3", "Lnet/one97/paytm/phoenix/ui/AAnYcst;", "loadingState", "mQ7QZuNA", "(Lnet/one97/paytm/phoenix/ui/AAnYcst;)V", "", "visibility", "emls58", "(I)V", "rXpArQh", "color", "rqdlQdup", "oOerG9Fl", "lZ5kd", "izL1tQ93", "Lnet/one97/paytm/phoenix/error/MY3jR;", "errorData", "q5Y9H", "(Lnet/one97/paytm/phoenix/error/MY3jR;)V", "Lnet/one97/paytm/phoenix/data/UrlRedirectionData;", "urlRedirectionDataobj", "Landroid/os/Bundle;", "errorDataBundle", "wt5kWWR", "(Lnet/one97/paytm/phoenix/data/UrlRedirectionData;Landroid/os/Bundle;)V", "i73tA", "hb3ZhO", "cAStK", "bJbjytx9", "gN3IwJ", "frcMSIWS", "ysuR0", "t9z87atr", "Lnet/one97/paytm/phoenix/data/NewPhoenixContainerData;", "newPhoenixContainerData", "uwfLmJn", "(Lnet/one97/paytm/phoenix/data/NewPhoenixContainerData;)V", "hRM5qm3", "hza9qIC", "LYi/O5Z56VT6$MY3jR;", "LYi/O5Z56VT6;", "pjQhqb", "()LYi/O5Z56VT6$MY3jR;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "onGetLayoutInflater", "(Landroid/os/Bundle;)Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "cSdI7", "n2ENTW", "qIu9rR4o", "ddYrw", "Lnet/one97/paytm/phoenix/ui/PhoenixWebView;", "waq9tYt", "()Lnet/one97/paytm/phoenix/ui/PhoenixWebView;", "LJi/AAnYcst;", "ilErYR", "()LJi/AAnYcst;", "progress", "isFirst", "baCZg", "(IZ)V", "isFirstPage", "mVdmkF", "(Z)V", "egwiL", "rGuJugJ", "LQi/AAnYcst;", "listener", "mbWjAV", "(LQi/AAnYcst;)V", "LQi/RFQ3AA8;", "pZi0n", "(LQi/RFQ3AA8;)V", "mEK9Xv", "onViewStateRestored", "onStart", "onResume", "onPause", "onStop", "outState", "onSaveInstanceState", "onDestroyView", "onDestroy", "Landroidx/fragment/app/FragmentActivity;", "getContainerActivity", "()Landroidx/fragment/app/FragmentActivity;", "jZtQfzH", "()Lnet/one97/paytm/phoenix/fragmented/Db8eU7XV;", "ca3iT", "()Landroid/content/Context;", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, CJRWalletConstants.REQUEST_CODE, "dummy", "w8CBmK", "(Landroid/content/Intent;II)V", "", "permissions", "cYUiV", "([Ljava/lang/String;I)V", "isMultipleSelect", "Lby9d0b1/AAnYcst;", "Lby9d0b1/XbU7b;", "iQPti", "(Z)Lby9d0b1/AAnYcst;", "gwhB7FAW", "Lnet/one97/paytm/phoenix/data/DomainControlErrorData;", "domainControlErrorData", "rtIwDL", "(Lnet/one97/paytm/phoenix/data/DomainControlErrorData;)V", "hasFocus", "te3k8", "yxMZMDE", "j7OSme1y", "eHSR2Y6h", "t5MTdd", "zrwc2M8", SDKConstants.GA_KEY_RESULT_CODE, "data", "loOdI", "(IILandroid/content/Intent;)V", "onActivityResult", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "LQi/MY3jR;", "errorScreenRetryClickListener", "iONTfh", "(LQi/MY3jR;)V", "v", "Landroid/view/MotionEvent;", GAUtil.EVENT, "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "Lnozcevf/LNd998w;", "dNJwzjp3", "()Lnozcevf/LNd998w;", "LLi/VVpVRy;", "njNibPNp", "LLi/VVpVRy;", "aNX6Tlo", "()LLi/VVpVRy;", "oLd0jsRV", "(LLi/VVpVRy;)V", "phoenixActivityBinding", "Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "vo5p9AUA", "Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "zDOLcbc", "()Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "beUusN9Z", "(Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;)V", "phoenixViewModel", "Lnet/one97/paytm/phoenix/ui/PhoenixContainerActivityViewModel;", "gmzPK", "Lnet/one97/paytm/phoenix/ui/PhoenixContainerActivityViewModel;", "rDW7xvU", "()Lnet/one97/paytm/phoenix/ui/PhoenixContainerActivityViewModel;", "setPhoenixContainerActivityViewModel", "(Lnet/one97/paytm/phoenix/ui/PhoenixContainerActivityViewModel;)V", "phoenixContainerActivityViewModel", "Landroid/net/ConnectivityManager$NetworkCallback;", "zYD7SXW6", "Landroid/net/ConnectivityManager$NetworkCallback;", "mobileNetworkCallback", "Landroidx/lifecycle/RNKsLmd;", "Lnet/one97/paytm/phoenix/data/AlwaysActiveBridgeResponse;", "xINpNt2d", "Landroidx/lifecycle/RNKsLmd;", "getActiveBridgeResponseObserver", "()Landroidx/lifecycle/RNKsLmd;", "activeBridgeResponseObserver", "LRi/MY3jR;", "fdmP9GD", "Lkotlin/Lazy;", "zYSqZs0r", "()LRi/MY3jR;", "tempPluginProvider", "LNi/MY3jR;", "vskcqLTQ", "eHqOrL0f", "()LNi/MY3jR;", "activityRequestResult", "Lnet/one97/paytm/phoenix/core/web/XbU7b;", "pz7TsV", "Lnet/one97/paytm/phoenix/core/web/XbU7b;", "fragmentWebViewHelper", "Lnet/one97/paytm/phoenix/ui/C7hy1o;", "dNE3s", "Lnet/one97/paytm/phoenix/ui/C7hy1o;", "loadingView", "i2VlO", "Z", "onDemandWebpageLoadTriggered", "zigsCJW", "appDataObserverAttached", "isLayoutInflated", "Landroid/view/ViewStub;", "bBHqyf", "Landroid/view/ViewStub;", "viewSub", "xnFvJEz", "isDeferredInflationEnabled", "cOkM2", "isDeferredInflationTriggered", "sRtu3PUY", "layoutInflatedViaViewSub", "ytgMq", "isWebViewUnavailableCase", "lw3QOa", "Landroid/view/View;", "mEmptyParentView", "LJi/MY3jR;", "qLTwSRg", "xDJjduz", "()LJi/MY3jR;", "webViewLifecycle", "Lnet/one97/paytm/phoenix/manager/EventPubSubManager;", "kEFka3", "dmQvF", "()Lnet/one97/paytm/phoenix/manager/EventPubSubManager;", "pubSubManager", "LPi/MY3jR;", "nhkrxQ", "qYChtxHu", "()LPi/MY3jR;", "phoenixArchServiceProviderImpl", "LOi/AAnYcst;", "gzG2nSGx", "uIJsixdt", "()LOi/AAnYcst;", "phoenixObservableHandler", "aunfN", "Lnozcevf/LNd998w;", "zYX19F2d", "aRmHkhV", "(Lnozcevf/LNd998w;)V", "mContainerContext", "lxTJQA", "softwareBackClicked", "c7YX1WU9", "LQi/AAnYcst;", "phoenixFragmentedBackListener", "unpHX", "isWebViewUnavailableDialogShowing", "jac3rpKK", "LQi/RFQ3AA8;", "getPhoenixWebPageStateListener$phoenix_release", "()LQi/RFQ3AA8;", "setPhoenixWebPageStateListener$phoenix_release", "getPhoenixWebPageStateListener$phoenix_release$annotations", "phoenixWebPageStateListener", "LQi/MY3jR;", "Lnet/one97/paytm/phoenix/core/web/HicDZW;", "hPPIn", "Lnet/one97/paytm/phoenix/core/web/HicDZW;", "phoenixScriptLoader", "kotlin.jvm.PlatformType", "tEbMphw", "Lby9d0b1/AAnYcst;", "singlePhotoPicker", "vzUOf", "multiplePhotoPicker", "", "tsE7SX", "J", "getT_start_viewStubInflation", "()J", "setT_start_viewStubInflation", "(J)V", "t_start_viewStubInflation", "rNBr2J6", "getT_started_viewStubInflation", "setT_started_viewStubInflation", "t_started_viewStubInflation", "gWHlGdCk", "getT_completed_viewStubInflation", "setT_completed_viewStubInflation", "t_completed_viewStubInflation", "mmRtg", "isDeferredTask", "iAc5tE", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class Db8eU7XV extends p562sd.HicDZW implements androidx.lifecycle.RkdvoZ, Ji.MY3jR.InterfaceC0095MY3jR, Oi.MY3jR, View.OnTouchListener {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public nozcevf.LNd998w mContainerContext;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public ViewStub viewSub;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public Qi.AAnYcst phoenixFragmentedBackListener;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean isDeferredInflationTriggered;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean isLayoutInflated;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public C7hy1o loadingView;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public Qi.MY3jR errorScreenRetryClickListener;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public long t_completed_viewStubInflation;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public PhoenixContainerActivityViewModel phoenixContainerActivityViewModel;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public net.one97.paytm.phoenix.core.web.HicDZW phoenixScriptLoader;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean onDemandWebpageLoadTriggered;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public Qi.RFQ3AA8 phoenixWebPageStateListener;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public View mEmptyParentView;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public boolean softwareBackClicked;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public final Lazy isDeferredTask;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Li.VVpVRy phoenixActivityBinding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public net.one97.paytm.phoenix.core.web.XbU7b fragmentWebViewHelper;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public long t_started_viewStubInflation;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public boolean layoutInflatedViaViewSub;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public final by9d0b1.AAnYcst singlePhotoPicker;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public long t_start_viewStubInflation;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public boolean isWebViewUnavailableDialogShowing;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public PhoenixViewModel phoenixViewModel;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public final by9d0b1.AAnYcst multiplePhotoPicker;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public boolean isDeferredInflationEnabled;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public boolean isWebViewUnavailableCase;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ConnectivityManager.NetworkCallback mobileNetworkCallback;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean appDataObserverAttached;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int jjhZYMmG = 8;
    public static final String xDFeab8G = "PAYTM_PHOENIX_FRAGMENT_TAG";
    public static final String kTQyJgB = "FRAGMENT_LIFECYCLE";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final androidx.lifecycle.RNKsLmd activeBridgeResponseObserver = new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.phoenix.fragmented.VVpVRy
        @Override // androidx.lifecycle.RNKsLmd
        public final void onChanged(Object obj) {
            Db8eU7XV.nXpFZpm(this.njNibPNp, (AlwaysActiveBridgeResponse) obj);
        }
    };

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy tempPluginProvider = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.fragmented.H8UuVVi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Db8eU7XV.yNamUCt(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy activityRequestResult = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.fragmented.AfGFIA
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Db8eU7XV.yCg4C59z(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Lazy webViewLifecycle = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.fragmented.FsJiNjAN
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Db8eU7XV.kJtkA();
        }
    });

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final Lazy pubSubManager = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.fragmented.AL02fFI
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Db8eU7XV.odvXYK9();
        }
    });

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final Lazy phoenixArchServiceProviderImpl = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.fragmented.VX4rr
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Db8eU7XV.m8HD8Uh(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final Lazy phoenixObservableHandler = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.fragmented.ZnYtB8l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Db8eU7XV.eQJA4mG();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[NetworkBindingFunc.values().length];
            try {
                iArr[NetworkBindingFunc.CLEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkBindingFunc.SWITCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements Function2 {
        public final /* synthetic */ PhoenixRetryModel gmzPK;
        public final /* synthetic */ p142ej.MY3jR njNibPNp;
        public final /* synthetic */ Db8eU7XV vo5p9AUA;
        public final /* synthetic */ int zYD7SXW6;

        public Bv3FS(p142ej.MY3jR mY3jR, Db8eU7XV db8eU7XV, PhoenixRetryModel phoenixRetryModel, int i10) {
            this.njNibPNp = mY3jR;
            this.vo5p9AUA = db8eU7XV;
            this.gmzPK = phoenixRetryModel;
            this.zYD7SXW6 = i10;
        }

        public static final Unit dUI84(Db8eU7XV db8eU7XV, PhoenixRetryModel phoenixRetryModel) {
            db8eU7XV.zDOLcbc().handleBackButton$phoenix_release(phoenixRetryModel);
            return Unit.INSTANCE;
        }

        public static final Unit ivfTYNl(final Db8eU7XV db8eU7XV, PhoenixRetryModel phoenixRetryModel, int i10) {
            PhoenixViewModel phoenixViewModelZDOLcbc = db8eU7XV.zDOLcbc();
            Context contextRequireContext = db8eU7XV.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            phoenixViewModelZDOLcbc.composeErrorScreenRetry(phoenixRetryModel, contextRequireContext, i10, new Function0() { // from class: net.one97.paytm.phoenix.fragmented.CuakH3s9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Db8eU7XV.Bv3FS.osx7Pl0E(db8eU7XV);
                }
            });
            return Unit.INSTANCE;
        }

        public static final Unit osx7Pl0E(Db8eU7XV db8eU7XV) {
            Toast.makeText(db8eU7XV.requireActivity(), db8eU7XV.requireActivity().getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_no_internet_connectivity), 1).show();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            zDWsfFRp((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void zDWsfFRp(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1689949424, i10, -1, "net.one97.paytm.phoenix.fragmented.PhoenixFragment.showError.<anonymous> (PhoenixFragment.kt:1342)");
            }
            p142ej.MY3jR mY3jR = this.njNibPNp;
            sFMiYa.rJCQt16(-534885399);
            boolean zANB31q = sFMiYa.aNB31q(this.vo5p9AUA) | sFMiYa.mTWLV(this.gmzPK) | sFMiYa.n84TFkA9(this.zYD7SXW6);
            final Db8eU7XV db8eU7XV = this.vo5p9AUA;
            final PhoenixRetryModel phoenixRetryModel = this.gmzPK;
            final int i11 = this.zYD7SXW6;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.phoenix.fragmented.TPlO3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Db8eU7XV.Bv3FS.ivfTYNl(db8eU7XV, phoenixRetryModel, i11);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            Function0 function0 = (Function0) objSgXstV;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(-534867116);
            boolean zANB31q2 = sFMiYa.aNB31q(this.vo5p9AUA) | sFMiYa.mTWLV(this.gmzPK);
            final Db8eU7XV db8eU7XV2 = this.vo5p9AUA;
            final PhoenixRetryModel phoenixRetryModel2 = this.gmzPK;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.phoenix.fragmented.Q5YIo
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Db8eU7XV.Bv3FS.dUI84(db8eU7XV2, phoenixRetryModel2);
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            Context contextRequireContext = this.vo5p9AUA.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            net.one97.paytm.phoenix_kmp.error.ui.GU39Hcg.osx7Pl0E(mY3jR, function0, (Function0) objSgXstV2, Uc.AAnYcst.osx7Pl0E(contextRequireContext), null, null, this.vo5p9AUA.pjQhqb().fk0tr(), this.vo5p9AUA.pjQhqb().jNLC3lHE(), null, sFMiYa, p142ej.MY3jR.uTIfLNK0, 304);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Db8eU7XV.this.new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FragmentActivity activity = Db8eU7XV.this.getActivity();
            if ((activity == null || !activity.isFinishing()) && !Db8eU7XV.this.getParentFragmentManager().tV9jQB5()) {
                Db8eU7XV.this.zDOLcbc().clearErrorData();
                Db8eU7XV.this.zDOLcbc().errorScreenShowed();
                Db8eU7XV.this.oOerG9Fl();
                Db8eU7XV.this.aNX6Tlo().vo5p9AUA.setContent(MY3jR.eszJ2B0a.aXYSYCVY());
                Db8eU7XV.this.aNX6Tlo().gmzPK.setVisibility(8);
                Db8eU7XV.this.aNX6Tlo().vo5p9AUA.setVisibility(8);
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(Db8eU7XV.INSTANCE.eszJ2B0a(), "error full screen fragment removed");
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

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Db8eU7XV.this.new HicDZW(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = Db8eU7XV.this.getPhoenixContainerActivityViewModel();
                if (phoenixContainerActivityViewModel != null) {
                    this.label = 1;
                    if (phoenixContainerActivityViewModel.lJEvO(this) == coroutine_suspended) {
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
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public JQAVH(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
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
            return Db8eU7XV.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.phoenix.core.web.HicDZW hicDZW = Db8eU7XV.this.phoenixScriptLoader;
                if (hicDZW != null) {
                    this.label = 1;
                    if (hicDZW.osx7Pl0E(this) == coroutine_suspended) {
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
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ net.one97.paytm.phoenix.ui.AAnYcst $it;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function0 {
            public final /* synthetic */ Db8eU7XV njNibPNp;
            public final /* synthetic */ net.one97.paytm.phoenix.ui.AAnYcst vo5p9AUA;

            public MY3jR(Db8eU7XV db8eU7XV, net.one97.paytm.phoenix.ui.AAnYcst aAnYcst) {
                this.njNibPNp = db8eU7XV;
                this.vo5p9AUA = aAnYcst;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("LOADER", "staring: setUpLoadingView | " + this.njNibPNp.pjQhqb().jNLC3lHE());
                Db8eU7XV db8eU7XV = this.njNibPNp;
                Intrinsics.checkNotNull(this.vo5p9AUA);
                db8eU7XV.mQ7QZuNA(this.vo5p9AUA);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(net.one97.paytm.phoenix.ui.AAnYcst aAnYcst, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$it = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Db8eU7XV.this.new Lx1jI(this.$it, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Exception exc;
            Lx1jI lx1jI;
            MY3jR mY3jR;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        androidx.lifecycle.VI3TfJlk lifecycle = Db8eU7XV.this.veWbWp().getLifecycle();
                        Db8eU7XV db8eU7XV = Db8eU7XV.this;
                        net.one97.paytm.phoenix.ui.AAnYcst aAnYcst = this.$it;
                        androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst2 = androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED;
                        MNBnd mNBndCn2fu = kotlinx.coroutines.Q5YIo.eLbhX59K().cn2fu();
                        boolean zN84TFkA9 = mNBndCn2fu.n84TFkA9(get$context());
                        try {
                            if (!zN84TFkA9) {
                                if (lifecycle.aXYSYCVY() == androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED) {
                                    throw new androidx.lifecycle.JmXmcSi();
                                }
                                if (lifecycle.aXYSYCVY().compareTo(aAnYcst2) >= 0) {
                                    net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("LOADER", "staring: setUpLoadingView | " + db8eU7XV.pjQhqb().jNLC3lHE());
                                    Intrinsics.checkNotNull(aAnYcst);
                                    db8eU7XV.mQ7QZuNA(aAnYcst);
                                    Unit unit = Unit.INSTANCE;
                                }
                                return Unit.INSTANCE;
                            }
                            if (BcXKTU.eszJ2B0a(lifecycle, aAnYcst2, zN84TFkA9, mNBndCn2fu, mY3jR, lx1jI) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            exc = e;
                            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("LOADER", "called after destroy: setUpLoadingView" + exc.getMessage() + " | | " + Db8eU7XV.this.pjQhqb().jNLC3lHE());
                        }
                        mY3jR = new MY3jR(db8eU7XV, aAnYcst);
                        this.label = 1;
                        lx1jI = this;
                    } catch (Exception e11) {
                        e = e11;
                        lx1jI = this;
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } catch (Exception e12) {
                exc = e12;
                lx1jI = this;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.fragmented.Db8eU7XV$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return Db8eU7XV.kTQyJgB;
        }

        public final String eszJ2B0a() {
            return Db8eU7XV.xDFeab8G;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function0 {
            public final /* synthetic */ Db8eU7XV njNibPNp;

            public MY3jR(Db8eU7XV db8eU7XV) {
                this.njNibPNp = db8eU7XV;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                Companion companion = Db8eU7XV.INSTANCE;
                ycaGN.eszJ2B0a(companion.eszJ2B0a(), "closeDomainNotWhiteListedBottomSheet started in resumed state");
                FragmentActivity activity = this.njNibPNp.getActivity();
                if ((activity == null || !activity.isFinishing()) && !this.njNibPNp.getParentFragmentManager().tV9jQB5()) {
                    Fragment fragmentIQPti = this.njNibPNp.getParentFragmentManager().iQPti(net.one97.paytm.phoenix.error.W7Cnq5.INSTANCE.eszJ2B0a());
                    if (fragmentIQPti != null) {
                        this.njNibPNp.getParentFragmentManager().rtsRj().rtsRj(fragmentIQPti).zPJpxWz();
                        ycaGN.eszJ2B0a(companion.eszJ2B0a(), " DomainNotWhiteListedBottomSheet removed");
                    } else {
                        ycaGN.eszJ2B0a(companion.eszJ2B0a(), " DomainNotWhiteListedBottomSheet not found");
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Db8eU7XV.this.new N1vNRFSd(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:30:0x00ba A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MY3jR mY3jR;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.lifecycle.VI3TfJlk lifecycle = Db8eU7XV.this.veWbWp().getLifecycle();
                Db8eU7XV db8eU7XV = Db8eU7XV.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED;
                MNBnd mNBndCn2fu = kotlinx.coroutines.Q5YIo.eLbhX59K().cn2fu();
                boolean zN84TFkA9 = mNBndCn2fu.n84TFkA9(get$context());
                if (zN84TFkA9) {
                    mY3jR = new MY3jR(db8eU7XV);
                    this.label = 1;
                    if (BcXKTU.eszJ2B0a(lifecycle, aAnYcst, zN84TFkA9, mNBndCn2fu, mY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (lifecycle.aXYSYCVY() == androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED) {
                        throw new androidx.lifecycle.JmXmcSi();
                    }
                    if (lifecycle.aXYSYCVY().compareTo(aAnYcst) >= 0) {
                        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                        Companion companion = Db8eU7XV.INSTANCE;
                        ycaGN.eszJ2B0a(companion.eszJ2B0a(), "closeDomainNotWhiteListedBottomSheet started in resumed state");
                        FragmentActivity activity = db8eU7XV.getActivity();
                        if ((activity == null || !activity.isFinishing()) && !db8eU7XV.getParentFragmentManager().tV9jQB5()) {
                            Fragment fragmentIQPti = db8eU7XV.getParentFragmentManager().iQPti(net.one97.paytm.phoenix.error.W7Cnq5.INSTANCE.eszJ2B0a());
                            if (fragmentIQPti != null) {
                                db8eU7XV.getParentFragmentManager().rtsRj().rtsRj(fragmentIQPti).zPJpxWz();
                                ycaGN.eszJ2B0a(companion.eszJ2B0a(), " DomainNotWhiteListedBottomSheet removed");
                            } else {
                                ycaGN.eszJ2B0a(companion.eszJ2B0a(), " DomainNotWhiteListedBottomSheet not found");
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    } else {
                        mY3jR = new MY3jR(db8eU7XV);
                        this.label = 1;
                        if (BcXKTU.eszJ2B0a(lifecycle, aAnYcst, zN84TFkA9, mNBndCn2fu, mY3jR, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = Db8eU7XV.this.new RFQ3AA8(continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PhoenixTitleBarPluginEvent phoenixTitleBarPluginEvent = (PhoenixTitleBarPluginEvent) this.L$0;
            PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = Db8eU7XV.this.getPhoenixContainerActivityViewModel();
            if (phoenixContainerActivityViewModel != null) {
                phoenixContainerActivityViewModel.dQccS3(phoenixTitleBarPluginEvent);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PhoenixTitleBarPluginEvent phoenixTitleBarPluginEvent, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(phoenixTitleBarPluginEvent, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Bundle $errorDataBundle;
        final /* synthetic */ UrlRedirectionData $urlRedirectionDataobj;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(UrlRedirectionData urlRedirectionData, Bundle bundle, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$urlRedirectionDataobj = urlRedirectionData;
            this.$errorDataBundle = bundle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Db8eU7XV.this.new W7Cnq5(this.$urlRedirectionDataobj, this.$errorDataBundle, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strSgXstV;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FragmentActivity activity = Db8eU7XV.this.getActivity();
            if ((activity == null || !activity.isFinishing()) && !Db8eU7XV.this.getChildFragmentManager().tV9jQB5()) {
                net.one97.paytm.phoenix.error.W7Cnq5.Companion mY3jR = net.one97.paytm.phoenix.error.W7Cnq5.INSTANCE;
                UrlRedirectionData urlRedirectionData = this.$urlRedirectionDataobj;
                mY3jR.aXYSYCVY(urlRedirectionData != null ? Intrinsics.areEqual(urlRedirectionData.isContainerOpen(), Boxing.boxBoolean(true)) : false, this.$errorDataBundle).show(Db8eU7XV.this.getChildFragmentManager(), mY3jR.eszJ2B0a());
                Context context = Db8eU7XV.this.getContext();
                if (context != null) {
                    UrlRedirectionData urlRedirectionData2 = this.$urlRedirectionDataobj;
                    if (urlRedirectionData2 == null || (strSgXstV = urlRedirectionData2.getTargetDomain()) == null) {
                        strSgXstV = Db8eU7XV.this.pjQhqb().sgXstV();
                    }
                    Si.MY3jR.mK94T(context, "The Domain " + strSgXstV + " is not whitelisted");
                }
            }
            Db8eU7XV.this.zDOLcbc().getPhoenixLaunchAnalytics().jdF33N(new net.one97.paytm.phoenix.analytics.RFQ3AA8("Domain inside the app not whitelisted"));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ConnectivityManager.NetworkCallback {
        public final /* synthetic */ long aXYSYCVY;
        public final /* synthetic */ Db8eU7XV eLbhX59K;
        public final /* synthetic */ ConnectivityManager eszJ2B0a;
        public final /* synthetic */ Function1 zDWsfFRp;

        public XbU7b(ConnectivityManager connectivityManager, long j10, Db8eU7XV db8eU7XV, Function1 function1) {
            this.eszJ2B0a = connectivityManager;
            this.aXYSYCVY = j10;
            this.eLbhX59K = db8eU7XV;
            this.zDWsfFRp = function1;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            try {
                this.eszJ2B0a.bindProcessToNetwork(network);
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.aXYSYCVY;
                net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                ycaGN.eszJ2B0a("NwCellSw", "[legacyBind] Fragment onAvailable network=" + network + " bound process durationMs=" + jElapsedRealtime);
                ycaGN.eszJ2B0a(Db8eU7XV.INSTANCE.eszJ2B0a(), "handleSwitchMobileNetworkRequest: bound to cellular");
                this.eLbhX59K.zDOLcbc().pushSwitchMobileNetworkHawkeye(CellularNetworkHelper.OUTCOME_AVAILABLE, String.valueOf(jElapsedRealtime));
                this.zDWsfFRp.invoke(Boolean.TRUE);
            } catch (Exception e10) {
                net.one97.paytm.phoenix.util.YcaGN ycaGN2 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                ycaGN2.eLbhX59K("NwCellSw", "[legacyBind] Fragment onAvailable bind failed", e10);
                ycaGN2.eLbhX59K(Db8eU7XV.INSTANCE.eszJ2B0a(), "handleSwitchMobileNetworkRequest: onAvailable failed", e10);
                this.zDWsfFRp.invoke(Boolean.FALSE);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.aXYSYCVY;
            net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            ycaGN.dUI84("NwCellSw", "[legacyBind] Fragment onUnavailable durationMs=" + jElapsedRealtime);
            ycaGN.eszJ2B0a(Db8eU7XV.INSTANCE.eszJ2B0a(), "handleSwitchMobileNetworkRequest: cellular unavailable");
            this.eLbhX59K.zDOLcbc().pushSwitchMobileNetworkHawkeye(CellularNetworkHelper.OUTCOME_UNAVAILABLE, String.valueOf(jElapsedRealtime));
            this.zDWsfFRp.invoke(Boolean.FALSE);
        }
    }

    public Db8eU7XV() {
        by9d0b1.AAnYcst aAnYcstRegisterForActivityResult = registerForActivityResult(new bvyou.W7Cnq5(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.phoenix.fragmented.DrXCNOo9
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                Db8eU7XV.fEcEORqe(this.eszJ2B0a, (Uri) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(aAnYcstRegisterForActivityResult, "registerForActivityResult(...)");
        this.singlePhotoPicker = aAnYcstRegisterForActivityResult;
        by9d0b1.AAnYcst aAnYcstRegisterForActivityResult2 = registerForActivityResult(new bvyou.N1vNRFSd(0, 1, null), new by9d0b1.MY3jR() { // from class: net.one97.paytm.phoenix.fragmented.B7egvu
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                Db8eU7XV.ydGOtm8(this.eszJ2B0a, (List) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(aAnYcstRegisterForActivityResult2, "registerForActivityResult(...)");
        this.multiplePhotoPicker = aAnYcstRegisterForActivityResult2;
        this.t_start_viewStubInflation = -1L;
        this.t_started_viewStubInflation = -1L;
        this.t_completed_viewStubInflation = -1L;
        this.isDeferredTask = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.fragmented.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(Db8eU7XV.mfomz4e(this.njNibPNp));
            }
        });
    }

    public static final Unit aDOYv(Db8eU7XV db8eU7XV, Event event) {
        SwitchMobileNetworkRequest switchMobileNetworkRequest = (SwitchMobileNetworkRequest) event.getContentIfNotHandled();
        if (switchMobileNetworkRequest != null) {
            db8eU7XV.fqMRXWn(switchMobileNetworkRequest);
        }
        return Unit.INSTANCE;
    }

    public static final Unit aI4k8(Db8eU7XV db8eU7XV, String str) {
        FragmentActivity activity = db8eU7XV.getActivity();
        if (activity != null) {
            db8eU7XV.eHqOrL0f().oZ7qYn(activity, str);
        }
        return Unit.INSTANCE;
    }

    public static final Unit ag50RLn1(Db8eU7XV db8eU7XV, UrlRedirectionData urlRedirectionData) {
        if (urlRedirectionData != null) {
            db8eU7XV.wt5kWWR(urlRedirectionData, PhoenixViewModel.getBundleForError$default(db8eU7XV.zDOLcbc(), null, 1, null));
        } else {
            db8eU7XV.i73tA();
        }
        return Unit.INSTANCE;
    }

    public static final Unit b4SuACK(Db8eU7XV db8eU7XV, Unit unit) {
        db8eU7XV.waq9tYt().loadUrl(PhoenixCommonUtils.eszJ2B0a.egsKh());
        return Unit.INSTANCE;
    }

    public static final Unit bdisc7a(Db8eU7XV db8eU7XV, PhoenixRetryModel phoenixRetryModel) {
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        String str = xDFeab8G;
        ycaGN.eszJ2B0a(str, "retryClicked in fragment tab lastFetchedAppData : " + db8eU7XV.zDOLcbc().getLastFetchedAppData());
        AppData lastFetchedAppData = db8eU7XV.zDOLcbc().getLastFetchedAppData();
        if (lastFetchedAppData instanceof AppData.AppDataInvalid) {
            db8eU7XV.lKnpM7O();
            PhoenixViewModel phoenixViewModelZDOLcbc = db8eU7XV.zDOLcbc();
            Context contextRequireContext = db8eU7XV.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            phoenixViewModelZDOLcbc.startLoaderOnContainerLaunch(contextRequireContext);
            db8eU7XV.uGqEAGg();
        } else if (lastFetchedAppData instanceof AppData.AppDataValid) {
            if (db8eU7XV.errorScreenRetryClickListener != null || phoenixRetryModel.isErrorCallback()) {
                Qi.MY3jR mY3jR = db8eU7XV.errorScreenRetryClickListener;
                if (mY3jR != null) {
                    Intrinsics.checkNotNull(phoenixRetryModel);
                    mY3jR.eszJ2B0a(phoenixRetryModel);
                }
            } else {
                ycaGN.eszJ2B0a(str, "retryClicked in fragment tab reloadLandingURL : " + db8eU7XV.zDOLcbc().getLastFetchedAppData());
                db8eU7XV.fmcFfo9();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit bglEEIR(Db8eU7XV db8eU7XV, Event event) {
        String str = (String) event.getContentIfNotHandled();
        if (str != null) {
            net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            ycaGN.eszJ2B0a("js bridge response", "js processed in viewModel");
            if (ysf3a8.N1vNRFSd.eszJ2B0a("WEB_MESSAGE_LISTENER") && db8eU7XV.qYChtxHu().zPJpxWz() != null && Xi.AAnYcst.eszJ2B0a.oZ7qYn()) {
                ycaGN.eszJ2B0a("PhoenixListenerBridge", "WebMessageListener is supported while sending bridge response");
                ysf3a8.MY3jR mY3jRZPJpxWz = db8eU7XV.qYChtxHu().zPJpxWz();
                if (mY3jRZPJpxWz != null) {
                    mY3jRZPJpxWz.eszJ2B0a(str);
                }
            } else {
                ycaGN.eszJ2B0a("PhoenixListenerBridge", "WebMessageListener is not supported while sending bridge response");
                net.one97.paytm.phoenix.core.web.HicDZW hicDZW = db8eU7XV.phoenixScriptLoader;
                if (hicDZW != null) {
                    hicDZW.dUI84(str);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final void eQ6LSz5a(Db8eU7XV db8eU7XV, ViewStub viewStub, View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        db8eU7XV.t_completed_viewStubInflation = jCurrentTimeMillis;
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(xDFeab8G, "stubMainContainerLayout: completed time taken : " + (jCurrentTimeMillis - db8eU7XV.t_start_viewStubInflation));
        if (db8eU7XV.isAdded()) {
            FragmentActivity activity = db8eU7XV.getActivity();
            if ((activity == null || !activity.isFinishing()) && db8eU7XV.mContainerContext != null) {
                db8eU7XV.oLd0jsRV(Li.VVpVRy.eszJ2B0a(view));
                db8eU7XV.isLayoutInflated = true;
                Intrinsics.checkNotNull(view);
                db8eU7XV.s8FtmDOZ(view);
            }
        }
    }

    public static final Oi.AAnYcst eQJA4mG() {
        return new Oi.AAnYcst();
    }

    public static final void eg2JS(Db8eU7XV db8eU7XV, boolean z10) {
        db8eU7XV.te3k8(z10);
    }

    public static final void fEcEORqe(Db8eU7XV db8eU7XV, Uri uri) {
        if (uri == null) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhotoPicker", "No media selected");
            db8eU7XV.eHqOrL0f().ivfTYNl(12345, 0, null, db8eU7XV.uIJsixdt(), db8eU7XV.zDOLcbc().getLastUsedPluginActionName(), db8eU7XV.pjQhqb().rD35B(), (64 & 64) != 0 ? null : null);
            return;
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhotoPicker", "Selected URI: " + uri);
        db8eU7XV.eHqOrL0f().uYRSwDm(uri);
        Ni.MY3jR mY3jREHqOrL0f = db8eU7XV.eHqOrL0f();
        Intent intent = new Intent();
        intent.setData(uri);
        Unit unit = Unit.INSTANCE;
        mY3jREHqOrL0f.ivfTYNl(12345, -1, intent, db8eU7XV.uIJsixdt(), db8eU7XV.zDOLcbc().getLastUsedPluginActionName(), db8eU7XV.pjQhqb().rD35B(), (64 & 64) != 0 ? null : null);
    }

    public static final Unit fHcjTPEy(Db8eU7XV db8eU7XV, PhoenixRetryModel phoenixRetryModel) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(xDFeab8G, "backPress in fragment " + phoenixRetryModel);
        Qi.AAnYcst aAnYcst = db8eU7XV.phoenixFragmentedBackListener;
        if (aAnYcst == null) {
            db8eU7XV.eHSR2Y6h();
            PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = db8eU7XV.phoenixContainerActivityViewModel;
            if (phoenixContainerActivityViewModel != null) {
                Intrinsics.checkNotNull(phoenixRetryModel);
                phoenixContainerActivityViewModel.q621agW(phoenixRetryModel);
            }
        } else if (aAnYcst != null) {
            Intrinsics.checkNotNull(phoenixRetryModel);
            aAnYcst.eszJ2B0a(phoenixRetryModel);
        }
        return Unit.INSTANCE;
    }

    public static final Unit fXhhr6w(Db8eU7XV db8eU7XV, WebPdfModel webPdfModel) {
        net.one97.paytm.phoenix.core.web.XbU7b xbU7b = db8eU7XV.fragmentWebViewHelper;
        if (xbU7b != null) {
            Intrinsics.checkNotNull(webPdfModel);
            xbU7b.q1ORKN(webPdfModel);
        }
        return Unit.INSTANCE;
    }

    public static final Unit gQPRgpV(Db8eU7XV db8eU7XV, String str) {
        Intrinsics.checkNotNull(str);
        if (StringsKt.isBlank(str)) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixActivity Url Redirection", "okClicked url is null: " + str);
        } else {
            Ni.MY3jR mY3jREHqOrL0f = db8eU7XV.eHqOrL0f();
            FragmentActivity fragmentActivityRequireActivity = db8eU7XV.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            mY3jREHqOrL0f.oZ7qYn(fragmentActivityRequireActivity, str);
        }
        return Unit.INSTANCE;
    }

    public static final Unit gVPJ4(Db8eU7XV db8eU7XV, net.one97.paytm.phoenix.error.MY3jR mY3jR) {
        Intrinsics.checkNotNull(mY3jR);
        db8eU7XV.hza9qIC(mY3jR);
        return Unit.INSTANCE;
    }

    public static final void gkH7cc5(Db8eU7XV db8eU7XV) {
        db8eU7XV.hb3ZhO();
    }

    public static final Unit gqSXcI(Db8eU7XV db8eU7XV, Boolean bool) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(xDFeab8G, "finish activity live data");
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = db8eU7XV.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel != null) {
            Intrinsics.checkNotNull(bool);
            phoenixContainerActivityViewModel.finishActivity(bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static final Unit h0P4LE(Db8eU7XV db8eU7XV, Event event) {
        Ctz0A ctz0A = (Ctz0A) event.getContentIfNotHandled();
        if (ctz0A != null) {
            db8eU7XV.onActivityResult(ctz0A.aXYSYCVY(), ctz0A.eLbhX59K(), ctz0A.eszJ2B0a());
        }
        return Unit.INSTANCE;
    }

    public static final Unit hYBrF(Db8eU7XV db8eU7XV, String str) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(db8eU7XV), null, null, db8eU7XV.new LNd998w(null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit hjl7J(Db8eU7XV db8eU7XV, H5Event h5Event) {
        Fi.W7Cnq5 w7Cnq5EszJ2B0a = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.eszJ2B0a();
        Intrinsics.checkNotNull(h5Event);
        w7Cnq5EszJ2B0a.aXYSYCVY(h5Event, db8eU7XV.qYChtxHu());
        return Unit.INSTANCE;
    }

    public static final Unit k3ZBqHt3(Db8eU7XV db8eU7XV, NewPhoenixContainerData newPhoenixContainerData) throws JSONException {
        Intrinsics.checkNotNull(newPhoenixContainerData);
        db8eU7XV.uwfLmJn(newPhoenixContainerData);
        return Unit.INSTANCE;
    }

    public static final Ji.MY3jR kJtkA() {
        return new Ji.MY3jR();
    }

    public static final Unit m4NIP(Db8eU7XV db8eU7XV, DomainControlErrorData domainControlErrorData) {
        Intrinsics.checkNotNull(domainControlErrorData);
        db8eU7XV.rtIwDL(domainControlErrorData);
        return Unit.INSTANCE;
    }

    public static final Pi.MY3jR m8HD8Uh(Db8eU7XV db8eU7XV) {
        return new Pi.MY3jR(db8eU7XV.zDOLcbc().getPhoenixContainerMediator$phoenix_release(), db8eU7XV.dmQvF(), db8eU7XV.uIJsixdt(), db8eU7XV, db8eU7XV.eHqOrL0f(), db8eU7XV.zDOLcbc().getPhoenixContainerAnalytics$phoenix_release());
    }

    public static final Unit mCGnzV2j(Db8eU7XV db8eU7XV, Event event) {
        ToastDetails toastDetails = (ToastDetails) event.getContentIfNotHandled();
        if (toastDetails != null) {
            Toast.makeText(db8eU7XV.ca3iT(), toastDetails.getMessage(), toastDetails.getDuration()).show();
        }
        return Unit.INSTANCE;
    }

    public static final Unit mJ8rD82V(Db8eU7XV db8eU7XV, Function1 function1) {
        function1.invoke(db8eU7XV.waq9tYt().getUrl());
        return Unit.INSTANCE;
    }

    public static final boolean mfomz4e(Db8eU7XV db8eU7XV) {
        return db8eU7XV.qIu9rR4o();
    }

    public static final Unit mr1fTNK(Db8eU7XV db8eU7XV, net.one97.paytm.phoenix.analytics.W7Cnq5 w7Cnq5) {
        net.one97.paytm.phoenix.N1vNRFSd phoenixContainerAnalytics$phoenix_release = db8eU7XV.zDOLcbc().getPhoenixContainerAnalytics$phoenix_release();
        Intrinsics.checkNotNull(w7Cnq5);
        phoenixContainerAnalytics$phoenix_release.dUI84(w7Cnq5);
        return Unit.INSTANCE;
    }

    public static final void nXpFZpm(Db8eU7XV db8eU7XV, AlwaysActiveBridgeResponse alwaysActiveBridgeResponse) {
        Intrinsics.checkNotNullParameter(alwaysActiveBridgeResponse, "alwaysActiveBridgeResponse");
        net.one97.paytm.phoenix.core.web.HicDZW hicDZW = db8eU7XV.phoenixScriptLoader;
        if (hicDZW != null) {
            hicDZW.dUI84(db8eU7XV.qYChtxHu().aXYSYCVY().eLbhX59K(alwaysActiveBridgeResponse.getH5Event(), alwaysActiveBridgeResponse.getResult()));
        }
    }

    public static final Unit o1ATe(Db8eU7XV db8eU7XV, net.one97.paytm.phoenix.ui.AAnYcst aAnYcst) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(db8eU7XV.veWbWp()), null, null, db8eU7XV.new Lx1jI(aAnYcst, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit oUtADv(Db8eU7XV db8eU7XV, Boolean bool) {
        if (bool.booleanValue()) {
            db8eU7XV.yxMZMDE();
        } else {
            db8eU7XV.j7OSme1y();
        }
        return Unit.INSTANCE;
    }

    public static final Unit oc8Tbfa(Db8eU7XV db8eU7XV, Event event) {
        FragmentActivity containerActivity;
        AlertDialogDetails alertDialogDetails = (AlertDialogDetails) event.getContentIfNotHandled();
        if (alertDialogDetails != null && (containerActivity = db8eU7XV.getContainerActivity()) != null) {
            net.one97.paytm.phoenix.util.B7egvu.ivfTYNl(containerActivity, alertDialogDetails);
        }
        return Unit.INSTANCE;
    }

    public static final Unit odQfI1(Db8eU7XV db8eU7XV, Boolean bool) {
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = db8eU7XV.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel != null) {
            Intrinsics.checkNotNull(bool);
            phoenixContainerActivityViewModel.fxjjp3L(bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static final EventPubSubManager odvXYK9() {
        return new EventPubSubManager();
    }

    public static final Unit ofGNXQ6U(Db8eU7XV db8eU7XV, AppData appData) {
        Intrinsics.checkNotNull(appData);
        db8eU7XV.o4gzeD(appData);
        return Unit.INSTANCE;
    }

    public static final Unit ot8ywK(Db8eU7XV db8eU7XV, Boolean bool) {
        net.one97.paytm.phoenix.core.web.XbU7b xbU7b = db8eU7XV.fragmentWebViewHelper;
        if (xbU7b != null) {
            Intrinsics.checkNotNull(bool);
            xbU7b.eTQUrp(bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static final Unit pI1P8L2(Db8eU7XV db8eU7XV, Boolean bool) {
        Qi.AAnYcst aAnYcst = db8eU7XV.phoenixFragmentedBackListener;
        if (aAnYcst != null) {
            aAnYcst.aXYSYCVY();
        }
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = db8eU7XV.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel != null) {
            phoenixContainerActivityViewModel.finishActivity(true);
        }
        return Unit.INSTANCE;
    }

    public static final Unit pkC1aPfm(Db8eU7XV db8eU7XV, PhoenixLoaderUIConfig phoenixLoaderUIConfig) {
        PhoenixViewModel phoenixViewModelZDOLcbc = db8eU7XV.zDOLcbc();
        Intrinsics.checkNotNull(phoenixLoaderUIConfig);
        phoenixViewModelZDOLcbc.startLoading(phoenixLoaderUIConfig);
        return Unit.INSTANCE;
    }

    public static final Unit qi41xwp(Db8eU7XV db8eU7XV, String str) {
        net.one97.paytm.phoenix.core.web.HicDZW hicDZW = db8eU7XV.phoenixScriptLoader;
        if (hicDZW != null) {
            hicDZW.rjljd6i(db8eU7XV.qYChtxHu().aXYSYCVY());
        }
        return Unit.INSTANCE;
    }

    public static final Unit qxaeMne0(Db8eU7XV db8eU7XV, String str) {
        net.one97.paytm.phoenix.core.web.XbU7b xbU7b = db8eU7XV.fragmentWebViewHelper;
        if (xbU7b != null) {
            Intrinsics.checkNotNull(str);
            xbU7b.bsO5Vo(str);
        }
        return Unit.INSTANCE;
    }

    public static final Unit rTaR0(Db8eU7XV db8eU7XV, String str) {
        net.one97.paytm.phoenix.domainLayer.RFQ3AA8 phoenixContainerMediator$phoenix_release = db8eU7XV.zDOLcbc().getPhoenixContainerMediator$phoenix_release();
        Intrinsics.checkNotNull(str);
        phoenixContainerMediator$phoenix_release.mTWLV(str);
        return Unit.INSTANCE;
    }

    public static final Unit s6YWl(Db8eU7XV db8eU7XV, Boolean bool) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(xDFeab8G, "reloadLandingURL picked for processing in fragment");
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = db8eU7XV.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel != null) {
            phoenixContainerActivityViewModel.dQccS3(new PhoenixTitleBarPluginEvent.ShowTitleBar(true));
        }
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel2 = db8eU7XV.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel2 != null) {
            phoenixContainerActivityViewModel2.dQccS3(new PhoenixTitleBarPluginEvent.SetToolbarSeparatorVisibility(true));
        }
        db8eU7XV.emls58(0);
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel3 = db8eU7XV.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel3 != null) {
            phoenixContainerActivityViewModel3.dQccS3(new PhoenixTitleBarPluginEvent.SetOrientation("portrait"));
        }
        PhoenixViewModel phoenixViewModelZDOLcbc = db8eU7XV.zDOLcbc();
        Context contextRequireContext = db8eU7XV.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        phoenixViewModelZDOLcbc.startLoaderOnContainerLaunch(contextRequireContext);
        net.one97.paytm.phoenix.core.web.XbU7b xbU7b = db8eU7XV.fragmentWebViewHelper;
        if (xbU7b != null) {
            xbU7b.myMyVU();
        }
        return Unit.INSTANCE;
    }

    public static final Unit uQYm2Wum(Db8eU7XV db8eU7XV, Si.O5Z56VT6 o5z56vt6) {
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = db8eU7XV.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel != null) {
            Intrinsics.checkNotNull(o5z56vt6);
            phoenixContainerActivityViewModel.getConsentDataForMerchant(o5z56vt6);
        }
        return Unit.INSTANCE;
    }

    public static final Unit uwVTjyq(Db8eU7XV db8eU7XV, androidx.activity.ZKBAd addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        if (!db8eU7XV.isAdded() || db8eU7XV.getView() == null) {
            addCallback.setEnabled(false);
            db8eU7XV.requireActivity().getOnBackPressedDispatcher().q1ORKN();
            addCallback.setEnabled(true);
            return Unit.INSTANCE;
        }
        if (db8eU7XV.eHSR2Y6h()) {
            return Unit.INSTANCE;
        }
        addCallback.setEnabled(false);
        db8eU7XV.requireActivity().getOnBackPressedDispatcher().q1ORKN();
        addCallback.setEnabled(true);
        return Unit.INSTANCE;
    }

    public static final void uyFebS(Db8eU7XV db8eU7XV, Ref.ObjectRef objectRef, int i10) {
        if ((i10 & 4) == 0 && db8eU7XV.pjQhqb().hFmLjv()) {
            new Handler().postDelayed((Runnable) objectRef.element, p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.lifecycle.RkdvoZ veWbWp() {
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        return viewLifecycleOwner;
    }

    public static final Unit vpxfL5(Db8eU7XV db8eU7XV, net.one97.paytm.phoenix.error.MY3jR mY3jR) {
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel;
        if (db8eU7XV.phoenixViewModel != null && (phoenixContainerActivityViewModel = db8eU7XV.phoenixContainerActivityViewModel) != null) {
            phoenixContainerActivityViewModel.rGuJugJ(db8eU7XV.zDOLcbc().getPhoenixContainerRepository());
        }
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel2 = db8eU7XV.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel2 != null) {
            phoenixContainerActivityViewModel2.aaT6EaG();
        }
        Intrinsics.checkNotNull(mY3jR);
        db8eU7XV.q5Y9H(mY3jR);
        return Unit.INSTANCE;
    }

    public static final Unit vxViW(Db8eU7XV db8eU7XV, String str) {
        net.one97.paytm.phoenix.domainLayer.RFQ3AA8 phoenixContainerMediator$phoenix_release = db8eU7XV.zDOLcbc().getPhoenixContainerMediator$phoenix_release();
        Intrinsics.checkNotNull(str);
        phoenixContainerMediator$phoenix_release.sgXstV(str);
        return Unit.INSTANCE;
    }

    public static final Unit vxfwH(Db8eU7XV db8eU7XV, Unit unit) {
        net.one97.paytm.phoenix.core.web.XbU7b xbU7b;
        String strSgXstV = db8eU7XV.pjQhqb().sgXstV();
        if (strSgXstV != null && (xbU7b = db8eU7XV.fragmentWebViewHelper) != null) {
            xbU7b.bsO5Vo(strSgXstV);
        }
        return Unit.INSTANCE;
    }

    private final void wt5kWWR(UrlRedirectionData urlRedirectionDataobj, Bundle errorDataBundle) {
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel != null) {
            phoenixContainerActivityViewModel.dQccS3(new PhoenixTitleBarPluginEvent.SetOrientation("portrait"));
        }
        androidx.lifecycle.IMpOqqn.eszJ2B0a(veWbWp()).eLbhX59K(new W7Cnq5(urlRedirectionDataobj, errorDataBundle, null));
    }

    public static final Unit xpUQKT(Db8eU7XV db8eU7XV, H5Event h5Event) {
        Fi.W7Cnq5 w7Cnq5EszJ2B0a = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.eszJ2B0a();
        Intrinsics.checkNotNull(h5Event);
        w7Cnq5EszJ2B0a.aXYSYCVY(h5Event, db8eU7XV.qYChtxHu());
        return Unit.INSTANCE;
    }

    public static final Ni.MY3jR yCg4C59z(Db8eU7XV db8eU7XV) {
        return new Ni.MY3jR(db8eU7XV);
    }

    public static final Ri.MY3jR yNamUCt(Db8eU7XV db8eU7XV) {
        String containerTempPluginProviderKey = db8eU7XV.zDOLcbc().getContainerTempPluginProviderKey();
        if (containerTempPluginProviderKey != null) {
            return new Ri.MY3jR(containerTempPluginProviderKey);
        }
        return null;
    }

    public static final Unit ybuvckV(Db8eU7XV db8eU7XV, Unit unit) {
        db8eU7XV.zDOLcbc().stopLoading();
        return Unit.INSTANCE;
    }

    public static final void ydGOtm8(Db8eU7XV db8eU7XV, List uris) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        if (uris.isEmpty()) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhotoPicker", "No media selected");
            db8eU7XV.eHqOrL0f().ivfTYNl(12345, 0, null, db8eU7XV.uIJsixdt(), db8eU7XV.zDOLcbc().getLastUsedPluginActionName(), db8eU7XV.pjQhqb().rD35B(), null);
            return;
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhotoPicker", "Selected URI: " + uris);
        db8eU7XV.eHqOrL0f().ivfTYNl(12345, -1, new Intent(), db8eU7XV.uIJsixdt(), db8eU7XV.zDOLcbc().getLastUsedPluginActionName(), db8eU7XV.pjQhqb().rD35B(), uris);
    }

    public static final Unit ydWkWRd(Db8eU7XV db8eU7XV, Boolean bool) {
        if (!bool.booleanValue()) {
            return Unit.INSTANCE;
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(xDFeab8G, "Fragmet reloadLandingURL dimiss error stated via view model");
        if (db8eU7XV.pjQhqb().h50zL1N()) {
            db8eU7XV.gwhB7FAW();
        }
        db8eU7XV.i73tA();
        return Unit.INSTANCE;
    }

    public static final Unit yhHcx(Db8eU7XV db8eU7XV, BottomNavigationBarConfig bottomNavigationBarConfig) {
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = db8eU7XV.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel != null) {
            Intrinsics.checkNotNull(bottomNavigationBarConfig);
            phoenixContainerActivityViewModel.dQccS3(new PhoenixTitleBarPluginEvent.SetBottomNavigationBarConfig(bottomNavigationBarConfig));
        }
        return Unit.INSTANCE;
    }

    public final Li.VVpVRy aNX6Tlo() {
        Li.VVpVRy vVpVRy = this.phoenixActivityBinding;
        if (vVpVRy != null) {
            return vVpVRy;
        }
        Intrinsics.throwUninitializedPropertyAccessException("phoenixActivityBinding");
        return null;
    }

    public final void aRmHkhV(nozcevf.LNd998w lNd998w) {
        this.mContainerContext = lNd998w;
    }

    public final void b4iD7lts() {
        String strQCP0O = pjQhqb().qCP0O();
        if (strQCP0O != null) {
            rqdlQdup(strQCP0O);
        }
    }

    public final void bJbjytx9() {
        PhoenixWebView phoenixWebView = aNX6Tlo().pz7TsV;
        if (phoenixWebView != null) {
            phoenixWebView.goBack();
        }
    }

    @Override // Ji.MY3jR.InterfaceC0095MY3jR
    public void baCZg(int progress, boolean isFirst) {
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel != null) {
            phoenixContainerActivityViewModel.nTsRtF9(progress);
        }
    }

    public final void beUusN9Z(PhoenixViewModel phoenixViewModel) {
        Intrinsics.checkNotNullParameter(phoenixViewModel, "<set-?>");
        this.phoenixViewModel = phoenixViewModel;
    }

    public final boolean cAStK() {
        PhoenixWebView phoenixWebView = aNX6Tlo().pz7TsV;
        if (phoenixWebView != null) {
            return phoenixWebView.canGoBack();
        }
        return false;
    }

    public final void cSdI7() {
        if (isAdded() && qD9SsQx()) {
            zDOLcbc().dismissAllContainerErrors();
            zDOLcbc().reloadLandingURL();
        }
    }

    @Override // Oi.MY3jR
    public void cYUiV(String[] permissions, int requestCode) throws Exception {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        try {
            requestPermissions(permissions, requestCode);
        } catch (Exception e10) {
            if (Xi.AAnYcst.eszJ2B0a.zPJpxWz()) {
                throw e10;
            }
        }
    }

    @Override // Oi.MY3jR
    public Context ca3iT() {
        return dNJwzjp3();
    }

    public nozcevf.LNd998w dNJwzjp3() {
        if (this.mContainerContext == null) {
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            Bundle arguments = getArguments();
            int iM7KrVcu = phoenixCommonUtils.m7KrVcu(arguments != null ? arguments.getBoolean(OAuthDataProviderImpl.IS_DARK_MODE) : false);
            this.mContainerContext = new nozcevf.LNd998w(requireContext(), iM7KrVcu);
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(xDFeab8G, "getContextThemeWrapper: Theme applied successfully. Theme: " + phoenixCommonUtils.rrOpSI(iM7KrVcu));
        }
        return this.mContainerContext;
    }

    public final void ddYrw() {
        net.one97.paytm.phoenix.core.web.XbU7b xbU7b;
        if (isAdded() && qD9SsQx() && (xbU7b = this.fragmentWebViewHelper) != null) {
            xbU7b.mK94T();
        }
    }

    public final EventPubSubManager dmQvF() {
        return (EventPubSubManager) this.pubSubManager.getValue();
    }

    public final boolean eHSR2Y6h() {
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        String str = xDFeab8G;
        ycaGN.eszJ2B0a(str, "handleBackPress: BACK event received in PhoenixFragment");
        if (!frcMSIWS()) {
            ycaGN.eszJ2B0a(kTQyJgB, "handleBackPress: WebView not available, returning false");
            return false;
        }
        if (!qD9SsQx()) {
            ycaGN.eszJ2B0a(str, "handleBackPress: Main layout not inflated, returning false");
            return false;
        }
        ycaGN.eszJ2B0a(str, "handleBackPress: Checking phoenix back handling");
        if (zrwc2M8()) {
            ycaGN.eszJ2B0a(str, "handleBackPress: Phoenix back handling consumed the event");
            return true;
        }
        if (Si.MY3jR.qLLw0g(pjQhqb().aNB31q())) {
            if (Intrinsics.areEqual(pjQhqb().z3luKc(), "pop")) {
                PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
                if (phoenixContainerActivityViewModel != null) {
                    phoenixContainerActivityViewModel.finishActivity(true);
                }
                return true;
            }
            if (!pjQhqb().oZuW0()) {
                return true;
            }
        }
        ycaGN.eszJ2B0a(str, "handleBackPress: Delegating to error handling");
        boolean zGN3IwJ = gN3IwJ();
        ycaGN.eszJ2B0a(str, "handleBackPress: Error handling result=" + zGN3IwJ);
        return zGN3IwJ;
    }

    public final Ni.MY3jR eHqOrL0f() {
        return (Ni.MY3jR) this.activityRequestResult.getValue();
    }

    @Override // Ji.MY3jR.InterfaceC0095MY3jR
    public void egwiL(boolean isFirstPage) {
        net.one97.paytm.phoenix.core.web.XbU7b xbU7b;
        Integer numJAM6dcNA;
        mEK9Xv();
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel != null) {
            phoenixContainerActivityViewModel.cS1hSU(false);
        }
        if (isFirstPage || pjQhqb().pwNLHN6() || pjQhqb().h50zL1N() || (xbU7b = this.fragmentWebViewHelper) == null || (numJAM6dcNA = xbU7b.jAM6dcNA()) == null || numJAM6dcNA.intValue() != 8) {
            return;
        }
        zDOLcbc().stopLoading();
        net.one97.paytm.phoenix.core.web.XbU7b xbU7b2 = this.fragmentWebViewHelper;
        if (xbU7b2 != null) {
            xbU7b2.d3penA(true);
        }
    }

    public final void emls58(int visibility) {
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel;
        if (visibility == 0) {
            rXpArQh();
        } else if (visibility == 8 && (phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel) != null) {
            phoenixContainerActivityViewModel.dQccS3(new PhoenixTitleBarPluginEvent.SetStatusBarColor(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0));
        }
    }

    public final void f5ULtAb() {
        if (this.appDataObserverAttached) {
            return;
        }
        zDOLcbc().getAppDataForContainerUI().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.ZQB7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.ofGNXQ6U(this.njNibPNp, (AppData) obj);
            }
        }));
        this.appDataObserverAttached = true;
    }

    public final void f90vzB() {
        PhoenixWebView phoenixWebView = aNX6Tlo().pz7TsV;
        Intrinsics.checkNotNullExpressionValue(phoenixWebView, "phoenixWebView");
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84 = qYChtxHu().dUI84();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.phoenixScriptLoader = new net.one97.paytm.phoenix.core.web.HicDZW(phoenixWebView, mY3jRDUI84, contextRequireContext, null, 8, null);
    }

    public final void fmcFfo9() {
        if (isAdded() && qD9SsQx()) {
            lKnpM7O();
            PhoenixViewModel phoenixViewModelZDOLcbc = zDOLcbc();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            phoenixViewModelZDOLcbc.startLoaderOnContainerLaunch(contextRequireContext);
            net.one97.paytm.phoenix.core.web.XbU7b xbU7b = this.fragmentWebViewHelper;
            if (xbU7b != null) {
                xbU7b.sgXstV();
            }
        }
    }

    public final void fqMRXWn(SwitchMobileNetworkRequest switchRequest) {
        Function1<Boolean, Unit> onResult = switchRequest.getOnResult();
        int cellularNetworkAcquireTimeoutMs = zDOLcbc().getCellularNetworkAcquireTimeoutMs();
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        NetworkBindingFunc func = switchRequest.getFunc();
        int i10 = Build.VERSION.SDK_INT;
        ycaGN.eszJ2B0a("NwCellSw", "[legacyBind] Fragment handleSwitchMobileNetworkRequest func=" + func + " timeoutMs=" + cellularNetworkAcquireTimeoutMs + " sdk=" + i10);
        Context context = getContext();
        if (context == null) {
            context = ca3iT();
        }
        if (context == null) {
            ycaGN.dUI84("NwCellSw", "[legacyBind] Fragment context null");
            onResult.invoke(Boolean.FALSE);
            return;
        }
        Object systemService = context.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null) {
            ycaGN.dUI84("NwCellSw", "[legacyBind] Fragment ConnectivityManager null");
            onResult.invoke(Boolean.FALSE);
            return;
        }
        try {
            int i11 = AAnYcst.eszJ2B0a[switchRequest.getFunc().ordinal()];
            try {
                if (i11 == 1) {
                    connectivityManager.bindProcessToNetwork(null);
                    ConnectivityManager.NetworkCallback networkCallback = this.mobileNetworkCallback;
                    if (networkCallback != null) {
                        connectivityManager.unregisterNetworkCallback(networkCallback);
                    }
                    this.mobileNetworkCallback = null;
                    ycaGN.eszJ2B0a("NwCellSw", "[legacyBind] Fragment CLEAR bindProcessToNetwork(null) done");
                    ycaGN.eszJ2B0a(xDFeab8G, "handleSwitchMobileNetworkRequest: cleared binding");
                    onResult.invoke(Boolean.TRUE);
                    return;
                }
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                ConnectivityManager.NetworkCallback networkCallback2 = this.mobileNetworkCallback;
                if (networkCallback2 != null) {
                    connectivityManager.unregisterNetworkCallback(networkCallback2);
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(0).addCapability(12).addCapability(13).build();
                XbU7b xbU7b = new XbU7b(connectivityManager, jElapsedRealtime, this, onResult);
                this.mobileNetworkCallback = xbU7b;
                if (i10 < 30) {
                    ycaGN.eszJ2B0a("NwCellSw", "[legacyBind] Fragment requestNetwork without CM timeout (API<30)");
                    connectivityManager.requestNetwork(networkRequestBuild, xbU7b);
                    return;
                }
                ycaGN.eszJ2B0a("NwCellSw", "[legacyBind] Fragment requestNetwork timeoutMs=" + cellularNetworkAcquireTimeoutMs);
                connectivityManager.requestNetwork(networkRequestBuild, xbU7b, cellularNetworkAcquireTimeoutMs);
                return;
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
        }
        net.one97.paytm.phoenix.util.YcaGN ycaGN2 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN2.eLbhX59K("NwCellSw", "[legacyBind] Fragment failed func=" + switchRequest.getFunc(), e);
        ycaGN2.eLbhX59K(xDFeab8G, "handleSwitchMobileNetworkRequest failed: func=" + switchRequest.getFunc(), e);
        onResult.invoke(Boolean.FALSE);
    }

    public final boolean frcMSIWS() {
        Object serializable;
        Yi.O5Z56VT6 o5z56vt6;
        Bundle arguments = getArguments();
        if (arguments != null) {
            try {
                if (Build.VERSION.SDK_INT >= 33) {
                    serializable = arguments.getSerializable("containerType", ContainerType.class);
                } else {
                    Object serializable2 = arguments.getSerializable("containerType");
                    if (serializable2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type net.one97.paytm.phoenix.util.ContainerType");
                    }
                    serializable = (ContainerType) serializable2;
                }
            } catch (Throwable th2) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PARCELABLE_ERROR", String.valueOf(th2.getMessage()));
                serializable = null;
            }
            ContainerType containerType = serializable instanceof ContainerType ? (ContainerType) serializable : null;
            if (containerType == null) {
                containerType = ContainerType.FRAGMENT;
            }
            o5z56vt6 = new Yi.O5Z56VT6(arguments, containerType);
        } else {
            o5z56vt6 = null;
        }
        PhoenixLaunchAnalytics phoenixLaunchAnalyticsR5PETn = o5z56vt6 != null ? o5z56vt6.r5PETn() : null;
        if (Build.VERSION.SDK_INT >= 26) {
            return PhoenixCommonUtils.eszJ2B0a.rjljd6i(ca3iT(), phoenixLaunchAnalyticsR5PETn);
        }
        return true;
    }

    public final boolean gN3IwJ() {
        Bundle bundleForError$default = PhoenixViewModel.getBundleForError$default(zDOLcbc(), null, 1, null);
        PhoenixRetryModel errorRetryModel$phoenix_release = zDOLcbc().getErrorRetryModel$phoenix_release();
        if (bundleForError$default.getInt(SprintAnalyticsParams.ERROR_TYPE) == 0) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivity", "phoenixErrorHandling() outside if");
            return t5MTdd();
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivity", "phoenixErrorHandling()");
        if (!Si.MY3jR.qLLw0g(pjQhqb().aNB31q()) && PhoenixViewModel.isLandingPage$phoenix_release$default(zDOLcbc(), null, null, 3, null)) {
            return true;
        }
        Qi.AAnYcst aAnYcst = this.phoenixFragmentedBackListener;
        if (aAnYcst != null) {
            if (aAnYcst != null) {
                aAnYcst.eszJ2B0a(errorRetryModel$phoenix_release);
            }
            return false;
        }
        if (Si.MY3jR.qLLw0g(pjQhqb().aNB31q())) {
            return false;
        }
        fmcFfo9();
        return true;
    }

    @Override // Oi.MY3jR
    public FragmentActivity getContainerActivity() {
        return getActivity();
    }

    public final void gwhB7FAW() {
        androidx.lifecycle.IMpOqqn.eszJ2B0a(veWbWp()).eLbhX59K(new GU39Hcg(null));
    }

    public final void hRM5qm3(NewPhoenixContainerData newPhoenixContainerData) {
        Bundle bundle;
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        String str = xDFeab8G;
        ycaGN.eszJ2B0a(str, "pushNewContainer: Starting new container push");
        String url = newPhoenixContainerData.getUrl();
        boolean z10 = true;
        if (!newPhoenixContainerData.getBundle().getBoolean("isTransparentActivity") && ((bundle = newPhoenixContainerData.getBundle().getBundle("Phoenix SDK Params")) == null || !bundle.getBoolean("isTransparentActivity"))) {
            z10 = false;
        }
        String aid = newPhoenixContainerData.getAid();
        boolean z11 = newPhoenixContainerData.getBundle().getBoolean("isFromDeeplink");
        ycaGN.eszJ2B0a(str, "pushNewContainer: aid=" + aid + " url=" + url + " isTransparent=" + z10 + " isFromDeeplink=" + z11);
        PhoenixLaunchAnalytics phoenixLaunchAnalytics = new PhoenixLaunchAnalytics(aid, z11, null, url, z10 ? ContainerType.FRAGMENT_FULL_SCREEN_TRANSPARENT : ContainerType.FRAGMENT_FULL_SCREEN, false, true, 32, null);
        ycaGN.eszJ2B0a(str, "pushNewContainer: Triggering analytics events");
        phoenixLaunchAnalytics.mTWLV();
        phoenixLaunchAnalytics.yxejkub();
        ycaGN.eszJ2B0a(str, "pushNewContainer: Launching Phoenix container activity");
        PhoenixManager phoenixManager = PhoenixManager.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        PhoenixManager.launchPhoenixContainerActivity$default(phoenixManager, contextRequireContext, url, null, newPhoenixContainerData.getBundle(), phoenixLaunchAnalytics, aid, null, null, false, 448, null);
        ycaGN.eszJ2B0a(str, "pushNewContainer: Container push completed");
    }

    public final void hb3ZhO() {
        FragmentActivity activity;
        Window window;
        View decorView;
        if (!pjQhqb().hFmLjv() || (activity = getActivity()) == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setSystemUiVisibility(3846);
    }

    public final void hmKWj3() {
        androidx.lifecycle.ZKBAd zKBAdVY04b;
        androidx.lifecycle.ZKBAd zKBAdBbHLTg0;
        androidx.lifecycle.ZKBAd zKBAdN40GqHTQ;
        androidx.lifecycle.ZKBAd zKBAdMdZSo;
        androidx.lifecycle.ZKBAd loadUrlDataInWebView;
        androidx.lifecycle.ZKBAd zKBAdUeK9oLv;
        androidx.lifecycle.ZKBAd zKBAdZY0gbzI;
        androidx.lifecycle.ZKBAd zKBAdMO2eijT;
        androidx.lifecycle.ZKBAd zKBAdZnIff;
        androidx.lifecycle.ZKBAd internalBridgeCall;
        zDOLcbc().addObservers$phoenix_release();
        zDOLcbc().getBridgeResponseScript().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.bglEEIR(this.njNibPNp, (Event) obj);
            }
        }));
        zDOLcbc().getLoadStartTimeScripts().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.qi41xwp(this.njNibPNp, (String) obj);
            }
        }));
        zDOLcbc().getLoadAppConfigScript().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.AliKj1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.hYBrF(this.njNibPNp, (String) obj);
            }
        }));
        zDOLcbc().getStartErrorActivity().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.QChIE25g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.vpxfL5(this.njNibPNp, (net.one97.paytm.phoenix.error.MY3jR) obj);
            }
        }));
        zDOLcbc().getDismissAllContainerErrors().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.UvR31Td
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.ydWkWRd(this.njNibPNp, (Boolean) obj);
            }
        }));
        zDOLcbc().getDomainWhitelistErrorBottomSheet().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.O0DWnU
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.ag50RLn1(this.njNibPNp, (UrlRedirectionData) obj);
            }
        }));
        zDOLcbc().getReloadLandingUrl().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.QLaNltKD
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.s6YWl(this.njNibPNp, (Boolean) obj);
            }
        }));
        zDOLcbc().getFinishActivity().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.YcaGN
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.gqSXcI(this.njNibPNp, (Boolean) obj);
            }
        }));
        zDOLcbc().getPopWindowCalled().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.CWlPQz9u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.pI1P8L2(this.njNibPNp, (Boolean) obj);
            }
        }));
        zDOLcbc().getPushNewContainer().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.BgOcqi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.k3ZBqHt3(this.njNibPNp, (NewPhoenixContainerData) obj);
            }
        }));
        zDOLcbc().getSystemUiChangeListener().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.oUtADv(this.njNibPNp, (Boolean) obj);
            }
        }));
        zDOLcbc().getLoadUrlDataInWebView().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.qxaeMne0(this.njNibPNp, (String) obj);
            }
        }));
        zDOLcbc().getMediaPlaybackRequiresUserGesture().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.ot8ywK(this.njNibPNp, (Boolean) obj);
            }
        }));
        zDOLcbc().getRedirectToExternalBrowser().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.aI4k8(this.njNibPNp, (String) obj);
            }
        }));
        zDOLcbc().getShowDomainControlDialog().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.m4NIP(this.njNibPNp, (DomainControlErrorData) obj);
            }
        }));
        zDOLcbc().getAlwaysActiveBridgeResponse().observeForever(this.activeBridgeResponseObserver);
        zDOLcbc().getInternalBridgeCall().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.xpUQKT(this.njNibPNp, (H5Event) obj);
            }
        }));
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel != null && (internalBridgeCall = phoenixContainerActivityViewModel.getInternalBridgeCall()) != null) {
            internalBridgeCall.observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.Bv3FS
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Db8eU7XV.hjl7J(this.njNibPNp, (H5Event) obj);
                }
            }));
        }
        zDOLcbc().getWebPdfJob().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.fXhhr6w(this.njNibPNp, (WebPdfModel) obj);
            }
        }));
        zDOLcbc().getBottomNavigationBarConfig().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.yhHcx(this.njNibPNp, (BottomNavigationBarConfig) obj);
            }
        }));
        zDOLcbc().getProceedToErrorBottomSheet().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.gVPJ4(this.njNibPNp, (net.one97.paytm.phoenix.error.MY3jR) obj);
            }
        }));
        zDOLcbc().getRetryClicked().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.NUIvmoc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.bdisc7a(this.njNibPNp, (PhoenixRetryModel) obj);
            }
        }));
        zDOLcbc().getBackPress().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.O5Z56VT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.fHcjTPEy(this.njNibPNp, (PhoenixRetryModel) obj);
            }
        }));
        zDOLcbc().getToastText().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.AXWzg4r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.mCGnzV2j(this.njNibPNp, (Event) obj);
            }
        }));
        zDOLcbc().getAlertDialog().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.JmXmcSi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.oc8Tbfa(this.njNibPNp, (Event) obj);
            }
        }));
        zDOLcbc().getSwitchMobileNetworkRequest().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.aDOYv(this.njNibPNp, (Event) obj);
            }
        }));
        zDOLcbc().getOkClicked().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.XR9Xco
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.gQPRgpV(this.njNibPNp, (String) obj);
            }
        }));
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(zDOLcbc().getTitleBarEvents(), new RFQ3AA8(null)), androidx.lifecycle.IMpOqqn.eszJ2B0a(veWbWp()));
        if (Si.MY3jR.qLLw0g(pjQhqb().aNB31q())) {
            androidx.activity.AfGFIA.aXYSYCVY(requireActivity().getOnBackPressedDispatcher(), veWbWp(), false, new Function1() { // from class: net.one97.paytm.phoenix.fragmented.LksRT6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Db8eU7XV.uwVTjyq(this.njNibPNp, (androidx.activity.ZKBAd) obj);
                }
            }, 2, null);
        }
        zDOLcbc().getHideLogoutButton().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.RkdvoZ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.odQfI1(this.njNibPNp, (Boolean) obj);
            }
        }));
        zDOLcbc().getGetConsentDataForMerchant().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.IMpOqqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.uQYm2Wum(this.njNibPNp, (Si.O5Z56VT6) obj);
            }
        }));
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel2 = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel2 != null && (zKBAdZnIff = phoenixContainerActivityViewModel2.getSendRevokeConsentEvent()) != null) {
            zKBAdZnIff.observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.PGzD6265
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Db8eU7XV.mr1fTNK(this.njNibPNp, (net.one97.paytm.phoenix.analytics.W7Cnq5) obj);
                }
            }));
        }
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel3 = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel3 != null && (zKBAdMO2eijT = phoenixContainerActivityViewModel3.getStartLoading()) != null) {
            zKBAdMO2eijT.observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.ItX6BnZf
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Db8eU7XV.pkC1aPfm(this.njNibPNp, (PhoenixLoaderUIConfig) obj);
                }
            }));
        }
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel4 = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel4 != null && (zKBAdZY0gbzI = phoenixContainerActivityViewModel4.getStopLoading()) != null) {
            zKBAdZY0gbzI.observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.GMtmhHQ
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Db8eU7XV.ybuvckV(this.njNibPNp, (Unit) obj);
                }
            }));
        }
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel5 = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel5 != null && (zKBAdUeK9oLv = phoenixContainerActivityViewModel5.getLoadJavascript()) != null) {
            zKBAdUeK9oLv.observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.ZKBAd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Db8eU7XV.rTaR0(this.njNibPNp, (String) obj);
                }
            }));
        }
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel6 = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel6 != null && (loadUrlDataInWebView = phoenixContainerActivityViewModel6.getLoadUrlDataInWebView()) != null) {
            loadUrlDataInWebView.observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.EY5bX
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Db8eU7XV.vxViW(this.njNibPNp, (String) obj);
                }
            }));
        }
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel7 = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel7 != null && (zKBAdMdZSo = phoenixContainerActivityViewModel7.getActivityLevelActivityResult()) != null) {
            zKBAdMdZSo.observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.Qq2TyU2J
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Db8eU7XV.h0P4LE(this.njNibPNp, (Event) obj);
                }
            }));
        }
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel8 = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel8 != null && (zKBAdN40GqHTQ = phoenixContainerActivityViewModel8.getInvokeGetWebViewUrl()) != null) {
            zKBAdN40GqHTQ.observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.RNKsLmd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Db8eU7XV.mJ8rD82V(this.njNibPNp, (Function1) obj);
                }
            }));
        }
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel9 = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel9 != null && (zKBAdBbHLTg0 = phoenixContainerActivityViewModel9.getRevokeUserConsent()) != null) {
            zKBAdBbHLTg0.observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.I1KGSb0S
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Db8eU7XV.b4SuACK(this.njNibPNp, (Unit) obj);
                }
            }));
        }
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel10 = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel10 == null || (zKBAdVY04b = phoenixContainerActivityViewModel10.getLoadUrlAfterConsentRevoked()) == null) {
            return;
        }
        zKBAdVY04b.observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.UjGBKKw
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.vxfwH(this.njNibPNp, (Unit) obj);
            }
        }));
    }

    public final void hza9qIC(net.one97.paytm.phoenix.error.MY3jR errorData) {
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isFinishing()) {
            if (pjQhqb().pwNLHN6()) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(xDFeab8G, "Already an error case, not showing the error bottom sheet");
            } else {
                net.one97.paytm.phoenix.error.NUIvmoc.INSTANCE.eszJ2B0a(errorData.eLbhX59K(), errorData.zDWsfFRp(), errorData.aXYSYCVY()).show(getChildFragmentManager(), "PhoenixProceedToErrorBottomSheet");
            }
        }
    }

    public final void i73tA() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(veWbWp()), null, null, new N1vNRFSd(null), 3, null);
    }

    public final void iONTfh(Qi.MY3jR errorScreenRetryClickListener) {
        Intrinsics.checkNotNullParameter(errorScreenRetryClickListener, "errorScreenRetryClickListener");
        this.errorScreenRetryClickListener = errorScreenRetryClickListener;
    }

    @Override // Oi.MY3jR
    public by9d0b1.AAnYcst iQPti(boolean isMultipleSelect) {
        return isMultipleSelect ? this.multiplePhotoPicker : this.singlePhotoPicker;
    }

    public final Ji.AAnYcst ilErYR() {
        return xDJjduz().eszJ2B0a();
    }

    public final void izL1tQ93() {
        aNX6Tlo().vo5p9AUA.setContent(MY3jR.eszJ2B0a.eszJ2B0a());
        aNX6Tlo().vo5p9AUA.setVisibility(8);
        aNX6Tlo().gmzPK.setVisibility(0);
    }

    public final void j7OSme1y() {
        Window window;
        View decorView;
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setOnSystemUiVisibilityChangeListener(null);
    }

    public final void lKnpM7O() {
        zDOLcbc().dismissAllContainerErrors();
        zDOLcbc().setErrorCase(false);
        zDOLcbc().getPhoenixContainerData().g6RGH0(false);
    }

    public final void lZ5kd() {
        oOerG9Fl();
        aNX6Tlo().gmzPK.setVisibility(8);
        aNX6Tlo().vo5p9AUA.setVisibility(0);
    }

    public final void lgDOB() {
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        String str = xDFeab8G;
        ycaGN.eszJ2B0a(str, "doWebViewSetUp: Starting WebView setup");
        PhoenixManager.INSTANCE.setPhoenixOnShowFileChooser(null);
        ycaGN.eszJ2B0a(str, "doWebViewSetUp: Creating PhoenixFragmentContainerWebViewHelper");
        net.one97.paytm.phoenix.core.web.XbU7b xbU7b = new net.one97.paytm.phoenix.core.web.XbU7b(zDOLcbc().getPhoenixLaunchAnalytics(), aNX6Tlo().pz7TsV, zDOLcbc().getPhoenixContainerMediator$phoenix_release(), xDJjduz(), qYChtxHu());
        this.fragmentWebViewHelper = xbU7b;
        ycaGN.eszJ2B0a(str, "doWebViewSetUp: Adding lifecycle observer and initializing WebView");
        veWbWp().getLifecycle().eszJ2B0a(xbU7b);
        xbU7b.oyaOvpOs();
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAppUtilityProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixAppUtilityProvider != null) {
            phoenixAppUtilityProvider.setWebViewDebuggableConfig();
        }
        String strSgXstV = pjQhqb().sgXstV();
        if (strSgXstV != null) {
            ycaGN.eszJ2B0a(str, "doWebViewSetUp: Landing URL=" + strSgXstV + " enableOnDemandLoad=" + pjQhqb().dhljW());
            if (pjQhqb().dhljW()) {
                ycaGN.eszJ2B0a(str, "doWebViewSetUp: Loading page on-demand");
                v0f69u99(strSgXstV);
            } else {
                ycaGN.eszJ2B0a(str, "doWebViewSetUp: Loading page immediately");
                yxYvjLW(strSgXstV);
            }
        } else {
            ycaGN.aXYSYCVY(str, "doWebViewSetUp: Landing URL is null");
        }
        ycaGN.eszJ2B0a(str, "doWebViewSetUp: WebView setup completed");
    }

    public final void loOdI(int requestCode, int resultCode, Intent data) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("CA-158302", "PhoenixFragment handleOnActivityResult requestCode: " + requestCode + " resultCode: " + resultCode + " data: " + data);
        if (getActivity() == null || !eHqOrL0f().aXYSYCVY(requestCode)) {
            return;
        }
        eHqOrL0f().ivfTYNl(requestCode, resultCode, data, uIJsixdt(), zDOLcbc().getLastUsedPluginActionName(), zDOLcbc().getPhoenixContainerData().rD35B(), (64 & 64) != 0 ? null : null);
    }

    public final void mEK9Xv() {
        Qi.RFQ3AA8 rfq3aa8 = this.phoenixWebPageStateListener;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(ilErYR());
        }
    }

    public final void mQ7QZuNA(net.one97.paytm.phoenix.ui.AAnYcst loadingState) {
        C7hy1o c7hy1o;
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("LOADER", "updating: LoadingStates : " + loadingState + " | " + pjQhqb().jNLC3lHE());
        if (loadingState instanceof net.one97.paytm.phoenix.ui.AAnYcst.MY3jR) {
            zDOLcbc().startErrorScreenActivity(((net.one97.paytm.phoenix.ui.AAnYcst.MY3jR) loadingState).eszJ2B0a());
            return;
        }
        if (loadingState instanceof net.one97.paytm.phoenix.ui.AAnYcst.C1840AAnYcst) {
            Context contextCa3iT = ca3iT();
            if (contextCa3iT == null || (c7hy1o = this.loadingView) == null) {
                return;
            }
            LayoutInflater layoutInflater = getLayoutInflater();
            Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
            RelativeLayout ph5LoaderLayout = aNX6Tlo().zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(ph5LoaderLayout, "ph5LoaderLayout");
            c7hy1o.q1ORKN(layoutInflater, contextCa3iT, ph5LoaderLayout, ((net.one97.paytm.phoenix.ui.AAnYcst.C1840AAnYcst) loadingState).eszJ2B0a());
            return;
        }
        if (loadingState instanceof net.one97.paytm.phoenix.ui.AAnYcst.RFQ3AA8) {
            C7hy1o c7hy1o2 = this.loadingView;
            if (c7hy1o2 != null) {
                c7hy1o2.uTIfLNK0();
                return;
            }
            return;
        }
        if (!(loadingState instanceof net.one97.paytm.phoenix.ui.AAnYcst.LNd998w)) {
            throw new NoWhenBranchMatchedException();
        }
        C7hy1o c7hy1o3 = this.loadingView;
        if (c7hy1o3 != null) {
            androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            net.one97.paytm.phoenix.ui.AAnYcst.LNd998w lNd998w = (net.one97.paytm.phoenix.ui.AAnYcst.LNd998w) loadingState;
            c7hy1o3.uYRSwDm(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), lNd998w.eszJ2B0a(), lNd998w.eLbhX59K(), lNd998w.aXYSYCVY());
        }
    }

    @Override // Ji.MY3jR.InterfaceC0095MY3jR
    public void mVdmkF(boolean isFirstPage) {
        mEK9Xv();
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel != null) {
            phoenixContainerActivityViewModel.cS1hSU(pjQhqb().sgCXktTD());
        }
    }

    public final void mbWjAV(Qi.AAnYcst listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.phoenixFragmentedBackListener = listener;
    }

    public final boolean n2ENTW() {
        this.isDeferredInflationTriggered = true;
        if (!frcMSIWS()) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(xDFeab8G, "stubMainContainerLayout: webview not installed, returning");
            this.isWebViewUnavailableCase = true;
            return false;
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(xDFeab8G, "startMainContainerInflation - called");
        if (!isAdded() || !this.isDeferredInflationEnabled || qD9SsQx()) {
            return false;
        }
        tIhTLZm1();
        return true;
    }

    public final void o4gzeD(AppData appDataState) {
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel;
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        String str = xDFeab8G;
        ycaGN.eszJ2B0a(str, "renderWebContainer: Processing app data state=" + Reflection.getOrCreateKotlinClass(appDataState.getClass()).getSimpleName());
        if (appDataState instanceof AppData.AppDataInvalid) {
            AppData.AppDataInvalid appDataInvalid = (AppData.AppDataInvalid) appDataState;
            ycaGN.aXYSYCVY(str, "renderWebContainer: App data invalid, errorCode=" + appDataInvalid.getErrorCode());
            if (this.phoenixViewModel != null && (phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel) != null) {
                phoenixContainerActivityViewModel.rGuJugJ(zDOLcbc().getPhoenixContainerRepository());
            }
            PhoenixContainerActivityViewModel phoenixContainerActivityViewModel2 = this.phoenixContainerActivityViewModel;
            if (phoenixContainerActivityViewModel2 != null) {
                phoenixContainerActivityViewModel2.aaT6EaG();
            }
            q5Y9H(new net.one97.paytm.phoenix.error.MY3jR(appDataInvalid.getErrorCode(), null, null, null, 14, null));
            return;
        }
        if (appDataState instanceof AppData.AppDataPending) {
            ycaGN.eszJ2B0a(str, "renderWebContainer: App data pending, attaching observer");
            f5ULtAb();
            return;
        }
        if (!(appDataState instanceof AppData.AppDataValid)) {
            throw new NoWhenBranchMatchedException();
        }
        nozcevf.LNd998w lNd998wDNJwzjp3 = dNJwzjp3();
        if (lNd998wDNJwzjp3 != null && Uc.AAnYcst.osx7Pl0E(lNd998wDNJwzjp3) && !pjQhqb().oG3PNj()) {
            ycaGN.eszJ2B0a(str, "Dark theme applied but provider API doesn't support. reset to light");
            PhoenixContainerActivityViewModel phoenixContainerActivityViewModel3 = this.phoenixContainerActivityViewModel;
            if (phoenixContainerActivityViewModel3 != null) {
                phoenixContainerActivityViewModel3.lRish();
                return;
            }
            return;
        }
        ycaGN.eszJ2B0a(str, "renderWebContainer: App data valid, setting up WebView");
        b4iD7lts();
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel4 = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel4 != null) {
            ycaGN.eszJ2B0a(str, "renderWebContainer: Setting container data in activity ViewModel");
            uVuh9VFA();
            nozcevf.LNd998w lNd998wDNJwzjp4 = dNJwzjp3();
            if (lNd998wDNJwzjp4 != null) {
                phoenixContainerActivityViewModel4.dQccS3(new PhoenixTitleBarPluginEvent.SetBottomNavigationBarConfig(new BottomNavigationBarConfig(net.one97.paytm.phoenix.VI3TfJlk.surface1, !Uc.AAnYcst.osx7Pl0E(lNd998wDNJwzjp4))));
            }
            phoenixContainerActivityViewModel4.rGuJugJ(zDOLcbc().getPhoenixContainerRepository());
            phoenixContainerActivityViewModel4.hOufK(dmQvF());
            phoenixContainerActivityViewModel4.aaT6EaG();
        }
        lgDOB();
        ycaGN.eszJ2B0a(str, "renderWebContainer: WebContainer setup completed successfully");
    }

    public final void oLd0jsRV(Li.VVpVRy vVpVRy) {
        Intrinsics.checkNotNullParameter(vVpVRy, "<set-?>");
        this.phoenixActivityBinding = vVpVRy;
    }

    public final void oOerG9Fl() {
        Fragment fragmentYRhi0ouT = getChildFragmentManager().yRhi0ouT(net.one97.paytm.phoenix.AXWzg4r.errorFragment);
        if (fragmentYRhi0ouT != null) {
            getChildFragmentManager().rtsRj().rtsRj(fragmentYRhi0ouT).zPJpxWz();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(xDFeab8G, "PhoenixFragment onActivityResult requestCode: " + requestCode + " resultCode: " + resultCode + " data: " + data);
        super.onActivityResult(requestCode, resultCode, data);
        eHqOrL0f().ivfTYNl(requestCode, resultCode, data, uIJsixdt(), zDOLcbc().getLastUsedPluginActionName(), zDOLcbc().getPhoenixContainerData().rD35B(), (64 & 64) != 0 ? null : null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(kTQyJgB, "PhoenixFragment onAttach called");
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(kTQyJgB, "PhoenixFragment onCreate called");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        this.isDeferredInflationEnabled = arguments != null ? arguments.getBoolean("ENABLE_DEFERRED_LAYOUT_INFLATION") : false;
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        String str = kTQyJgB;
        ycaGN.eszJ2B0a(str, "PhoenixFragment onCreateView called");
        if (!this.isDeferredInflationTriggered && this.isDeferredInflationEnabled) {
            ycaGN.eszJ2B0a(str, "onCreateView : main layout inflated with view stub");
            return xpah1X();
        }
        ycaGN.eszJ2B0a(str, "onCreateView : main layout directly inflated without view stub");
        if (!frcMSIWS()) {
            ycaGN.eszJ2B0a(str, "onCreateView : webview not installed, returning view stub");
            this.isWebViewUnavailableCase = true;
            return xpah1X();
        }
        oLd0jsRV(Li.VVpVRy.eLbhX59K(getLayoutInflater()));
        this.isLayoutInflated = true;
        ConstraintLayout constraintLayoutAXYSYCVY = aNX6Tlo().getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutAXYSYCVY, "getRoot(...)");
        return constraintLayoutAXYSYCVY;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        try {
            ConnectivityManager.NetworkCallback networkCallback = this.mobileNetworkCallback;
            if (networkCallback != null) {
                Context context = getContext();
                if (context == null) {
                    context = ca3iT();
                }
                if (context != null) {
                    Object systemService = context.getSystemService("connectivity");
                    ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                    if (connectivityManager != null) {
                        connectivityManager.bindProcessToNetwork(null);
                        connectivityManager.unregisterNetworkCallback(networkCallback);
                    }
                }
                this.mobileNetworkCallback = null;
            }
        } catch (Exception e10) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eLbhX59K(xDFeab8G, "onDestroy: mobile network callback cleanup failed", e10);
        }
        super.onDestroy();
        if (this.phoenixViewModel != null) {
            zDOLcbc().getAlwaysActiveBridgeResponse().removeObserver(this.activeBridgeResponseObserver);
            zDOLcbc().getPhoenixLaunchAnalytics().wtGiK9b();
            zDOLcbc().pushBridgeAnalytics();
            zDOLcbc().setErrorCase(false);
            if (xDJjduz().eszJ2B0a() == Ji.AAnYcst.ON_PAGE_STARTED) {
                xDJjduz().aXYSYCVY();
                mEK9Xv();
                zDOLcbc().getPhoenixLaunchAnalytics().z3luKc(this.softwareBackClicked);
            }
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(kTQyJgB, "PhoenixFragment onDestroy");
        if (qD9SsQx()) {
            xDJjduz().rjljd6i(this);
            xDJjduz().dUI84();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.phoenixViewModel != null) {
            zDOLcbc().stopLoaderTimer();
            ViewParent parent = aNX6Tlo().pz7TsV.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(aNX6Tlo().pz7TsV);
            }
            aNX6Tlo().pz7TsV.destroy();
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(kTQyJgB, "PhoenixFragment onDestroyView");
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle savedInstanceState) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterOnGetLayoutInflater, "onGetLayoutInflater(...)");
        LayoutInflater layoutInflaterCloneInContext = layoutInflaterOnGetLayoutInflater.cloneInContext(dNJwzjp3());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
        return layoutInflaterCloneInContext;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(kTQyJgB, "PhoenixFragment onPause");
        t9z87atr();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(xDFeab8G, "onRequestPermissionsResult: received directly " + requestCode + " " + permissions + " " + grantResults + " ");
        eHqOrL0f().dUI84(requestCode, permissions, grantResults, uIJsixdt());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        String str = kTQyJgB;
        ycaGN.eszJ2B0a(str, "PhoenixFragment onResume called");
        if (this.phoenixViewModel == null) {
            if (!frcMSIWS()) {
                if (this.isWebViewUnavailableDialogShowing) {
                    return;
                }
                ycaGN.eszJ2B0a(str, "onResume, webview un avl. showing dialog");
                ysuR0();
                this.isWebViewUnavailableDialogShowing = true;
                return;
            }
            if (!this.isWebViewUnavailableCase || this.layoutInflatedViaViewSub) {
                return;
            }
            if (!this.isDeferredInflationEnabled || this.isDeferredInflationTriggered) {
                ycaGN.eszJ2B0a(str, "onResume, start main layout inflation");
                tIhTLZm1();
                return;
            }
            return;
        }
        if (SetsKt.setOf((Object[]) new ContainerType[]{ContainerType.FRAGMENT_FULL_SCREEN_TRANSPARENT, ContainerType.FRAGMENT_FULL_SCREEN}).contains(pjQhqb().aNB31q())) {
            PhoenixManager.INSTANCE.setLastOpenedAppUniqueId(zDOLcbc().getPhoenixContainerData().fk0tr());
        }
        if (!frcMSIWS()) {
            if (this.isWebViewUnavailableDialogShowing) {
                return;
            }
            ycaGN.eszJ2B0a(str, "onResume, webview un avl. showing dialog");
            ysuR0();
            this.isWebViewUnavailableDialogShowing = true;
            return;
        }
        if (!this.isWebViewUnavailableCase || this.layoutInflatedViaViewSub) {
            return;
        }
        if (!this.isDeferredInflationEnabled || this.isDeferredInflationTriggered) {
            ycaGN.eszJ2B0a(str, "onResume, start main layout inflation");
            tIhTLZm1();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        String str = kTQyJgB;
        ycaGN.eszJ2B0a(str, "PhoenixFragment onSaveInstanceState");
        outState.putSerializable("RESULT_BRIDGE_LIST", new HashSet(eHqOrL0f().zDWsfFRp().values()));
        ycaGN.eszJ2B0a(str, "onSaveInstanceState request map: " + eHqOrL0f().zDWsfFRp().values());
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(kTQyJgB, "PhoenixFragment onStart called");
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(kTQyJgB, "PhoenixFragment onStop");
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v10, MotionEvent event) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(xDFeab8G, "onTouch " + (event != null ? Integer.valueOf(event.getAction()) : null) + " 8");
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (!frcMSIWS()) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(kTQyJgB, "onViewCreated : webview not installed, returning");
        } else if (this.isDeferredInflationTriggered || !this.isDeferredInflationEnabled) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(kTQyJgB, "onViewCreated : main layout initialization started");
            s8FtmDOZ(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(kTQyJgB, "PhoenixFragment onViewStateRestored called");
    }

    public final void pZi0n(Qi.RFQ3AA8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.phoenixWebPageStateListener = listener;
    }

    public final Yi.O5Z56VT6.MY3jR pjQhqb() {
        return zDOLcbc().getPhoenixContainerData();
    }

    public final void q5Y9H(net.one97.paytm.phoenix.error.MY3jR errorData) {
        int iEszJ2B0a = errorData.eszJ2B0a();
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhxFragErr", "showError observer: " + iEszJ2B0a);
        if (iEszJ2B0a != 0) {
            zDOLcbc().stopLoaderTimer();
            net.one97.paytm.phoenix.core.web.XbU7b xbU7b = this.fragmentWebViewHelper;
            if (xbU7b != null) {
                xbU7b.d3penA(false);
            }
            PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
            if (phoenixContainerActivityViewModel != null) {
                phoenixContainerActivityViewModel.dQccS3(new PhoenixTitleBarPluginEvent.ShowTitleBar(false));
            }
            PhoenixContainerActivityViewModel phoenixContainerActivityViewModel2 = this.phoenixContainerActivityViewModel;
            if (phoenixContainerActivityViewModel2 != null) {
                phoenixContainerActivityViewModel2.dQccS3(new PhoenixTitleBarPluginEvent.SetToolbarSeparatorVisibility(false));
            }
            PhoenixContainerActivityViewModel phoenixContainerActivityViewModel3 = this.phoenixContainerActivityViewModel;
            if (phoenixContainerActivityViewModel3 != null) {
                phoenixContainerActivityViewModel3.dQccS3(new PhoenixTitleBarPluginEvent.SetOrientation("portrait"));
            }
            PhoenixContainerActivityViewModel phoenixContainerActivityViewModel4 = this.phoenixContainerActivityViewModel;
            int i10 = 3;
            Integer num = null;
            byte b10 = 0;
            byte b11 = 0;
            if (phoenixContainerActivityViewModel4 != null) {
                phoenixContainerActivityViewModel4.dQccS3(new PhoenixTitleBarPluginEvent.SetStatusBarColor(num, b11 == true ? 1 : 0, i10, b10 == true ? 1 : 0));
            }
            zDOLcbc().setErrorCase(true);
            zDOLcbc().errorScreenShowed();
            zDOLcbc().publishErrorScreenShownEvent(Integer.valueOf(iEszJ2B0a));
            Bundle bundleForError = zDOLcbc().getBundleForError(errorData);
            Xi.AAnYcst aAnYcst = Xi.AAnYcst.eszJ2B0a;
            ycaGN.eszJ2B0a("PhxFragErr", "PhoenixAppRepository.useComposeErrorScreen: " + aAnYcst.dUI84());
            if (iEszJ2B0a == 3) {
                wt5kWWR(null, bundleForError);
            } else if (aAnYcst.dUI84()) {
                lZ5kd();
                aNX6Tlo().vo5p9AUA.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1689949424, true, new Bv3FS(zDOLcbc().getComposeErrorDisplayContent(iEszJ2B0a), this, zDOLcbc().getErrorRetryModel$phoenix_release(), iEszJ2B0a)));
            } else {
                izL1tQ93();
                getChildFragmentManager().rtsRj().n84TFkA9(net.one97.paytm.phoenix.AXWzg4r.errorFragment, net.one97.paytm.phoenix.error.SFMiYa.INSTANCE.eszJ2B0a(bundleForError), "ErrorScreen").zPJpxWz();
            }
        } else {
            ycaGN.eszJ2B0a("PhxFragErr", "error code: " + iEszJ2B0a);
        }
        zDOLcbc().stopLoading();
    }

    public final boolean qD9SsQx() {
        return isAdded() && this.isLayoutInflated;
    }

    public final boolean qIu9rR4o() {
        net.one97.paytm.phoenix.core.web.XbU7b xbU7b;
        boolean z10 = true;
        this.onDemandWebpageLoadTriggered = true;
        if (!frcMSIWS()) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(xDFeab8G, "stubMainContainerLayout: webview not installed, returning");
            return false;
        }
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        String str = xDFeab8G;
        ycaGN.eszJ2B0a(str, "startWebPageLoad - called");
        if (!qD9SsQx()) {
            return false;
        }
        if (!pjQhqb().dhljW() || ((xbU7b = this.fragmentWebViewHelper) != null && !xbU7b.f4bPf())) {
            z10 = false;
        }
        if (z10) {
            o4gzeD(zDOLcbc().getLaunchAppDataValidated());
        }
        ycaGN.eszJ2B0a(str, "startWebPageLoad - started: " + z10);
        return false;
    }

    public final Pi.MY3jR qYChtxHu() {
        return (Pi.MY3jR) this.phoenixArchServiceProviderImpl.getValue();
    }

    /* JADX INFO: renamed from: rDW7xvU, reason: from getter */
    public final PhoenixContainerActivityViewModel getPhoenixContainerActivityViewModel() {
        return this.phoenixContainerActivityViewModel;
    }

    @Override // Ji.MY3jR.InterfaceC0095MY3jR
    public void rGuJugJ(boolean isFirstPage) {
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel != null) {
            phoenixContainerActivityViewModel.cS1hSU(false);
        }
        mEK9Xv();
    }

    public final void rXpArQh() {
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new HicDZW(null), 3, null);
    }

    public final void rqdlQdup(String color) {
        try {
            BottomNavigationBarConfig bottomNavigationBarConfig = new BottomNavigationBarConfig(Color.parseColor(color), false);
            PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
            if (phoenixContainerActivityViewModel != null) {
                phoenixContainerActivityViewModel.dQccS3(new PhoenixTitleBarPluginEvent.SetBottomNavigationBarConfig(bottomNavigationBarConfig));
            }
        } catch (Exception e10) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY(xDFeab8G, String.valueOf(e10.getMessage()));
        }
    }

    public final void rtIwDL(DomainControlErrorData domainControlErrorData) {
        Intrinsics.checkNotNullParameter(domainControlErrorData, "domainControlErrorData");
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        EfnyevO efnyevOEszJ2B0a = EfnyevO.INSTANCE.eszJ2B0a(pjQhqb().wtGiK9b(), pjQhqb().eTQUrp(), pjQhqb().fk0tr(), pjQhqb().jdF33N(), domainControlErrorData.getUrl(), domainControlErrorData.isPushWindow(), domainControlErrorData.isUrlScheme());
        efnyevOEszJ2B0a.setCancelable(false);
        efnyevOEszJ2B0a.show(getChildFragmentManager(), efnyevOEszJ2B0a.getTag());
    }

    public final void s8FtmDOZ(View viewReference) {
        Object serializable;
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        String str = xDFeab8G;
        ycaGN.eszJ2B0a(str, "renderMainContainer: Starting main container rendering");
        if (!qD9SsQx() && this.phoenixActivityBinding == null) {
            ycaGN.eszJ2B0a(str, "renderMainContainer: Layout not inflated or binding not initialized, returning");
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            ycaGN.eszJ2B0a(str, "renderMainContainer: Initializing PhoenixViewModel");
            try {
                if (Build.VERSION.SDK_INT >= 33) {
                    serializable = arguments.getSerializable("containerType", ContainerType.class);
                } else {
                    Object serializable2 = arguments.getSerializable("containerType");
                    if (serializable2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type net.one97.paytm.phoenix.util.ContainerType");
                    }
                    serializable = (ContainerType) serializable2;
                }
            } catch (Throwable th2) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PARCELABLE_ERROR", String.valueOf(th2.getMessage()));
                serializable = null;
            }
            ContainerType containerType = serializable instanceof ContainerType ? (ContainerType) serializable : null;
            if (containerType == null) {
                containerType = ContainerType.FRAGMENT;
            }
            beUusN9Z((PhoenixViewModel) new androidx.lifecycle.KpPYc30(this, new PhoenixContainerViewModelFactory(arguments, containerType)).eszJ2B0a(PhoenixViewModel.class));
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            this.phoenixContainerActivityViewModel = (PhoenixContainerActivityViewModel) new androidx.lifecycle.KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(PhoenixContainerActivityViewModel.class);
        }
        net.one97.paytm.phoenix.util.YcaGN ycaGN2 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        String str2 = xDFeab8G;
        ycaGN2.eszJ2B0a(str2, "renderMainContainer: Updating analytics with appType=" + pjQhqb().gA0EO() + " darkMode=" + pjQhqb().oG3PNj());
        zDOLcbc().getPhoenixLaunchAnalytics().jNLC3lHE(Boolean.valueOf(pjQhqb().gA0EO()));
        zDOLcbc().getPhoenixLaunchAnalytics().akPTh9t(pjQhqb().oG3PNj());
        zDOLcbc().getPhoenixLaunchAnalytics().gA0EO();
        ycaGN2.eszJ2B0a(str2, "renderMainContainer: Setting up UI components");
        v7YrX3();
        f90vzB();
        hmKWj3();
        uzOFe9();
        ViewTreeObserver viewTreeObserver = aNX6Tlo().getRoot().getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: net.one97.paytm.phoenix.fragmented.LNd998w
                @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                public final void onWindowFocusChanged(boolean z10) {
                    Db8eU7XV.eg2JS(this.eszJ2B0a, z10);
                }
            });
        }
        ycaGN2.eszJ2B0a(str2, "renderMainContainer: Rendering container content");
        zMO5wV();
        zDOLcbc().containerLaunchBundleCleanUp$phoenix_release();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            PhoenixCommonUtils.eszJ2B0a.pGHyP(activity);
        }
        PhoenixManager phoenixManager = PhoenixManager.INSTANCE;
        phoenixManager.setLastOpenedAppUniqueId(zDOLcbc().getPhoenixContainerData().fk0tr());
        ycaGN2.eszJ2B0a(str2, "renderMainContainer: Main container rendering completed for appId=" + phoenixManager.getLastOpenedAppUniqueId());
    }

    public final boolean t5MTdd() {
        if (!cAStK()) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivity", "webViewBackHandling: outside if} ");
            return false;
        }
        bJbjytx9();
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivity", "PhoenixFragment handleBackPress canGoBack: " + cAStK() + " ");
        return true;
    }

    public final void t9z87atr() {
        Fragment fragmentIQPti = getChildFragmentManager().iQPti("PhoenixWebViewUnavailableDialogFragment");
        if (fragmentIQPti != null) {
            getChildFragmentManager().rtsRj().eTQUrp(true).rtsRj(fragmentIQPti).zPJpxWz();
        }
        this.isWebViewUnavailableDialogShowing = false;
    }

    public final void tIhTLZm1() {
        this.layoutInflatedViaViewSub = true;
        this.t_start_viewStubInflation = System.currentTimeMillis();
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            if ((activity == null || !activity.isFinishing()) && this.mContainerContext != null) {
                ViewStub viewStub = this.viewSub;
                if (viewStub == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewSub");
                    viewStub = null;
                }
                viewStub.inflate();
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.t_started_viewStubInflation = jCurrentTimeMillis;
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(xDFeab8G, "stubMainContainerLayout: started time taken: " + (jCurrentTimeMillis - this.t_start_viewStubInflation));
            }
        }
    }

    public final void te3k8(boolean hasFocus) {
        if (hasFocus) {
            hb3ZhO();
        }
    }

    public final LinearLayout tfU2Um2C() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        LinearLayout linearLayout = new LinearLayout(ca3iT());
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setId(1000);
        return linearLayout;
    }

    public final void uGqEAGg() {
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        String str = xDFeab8G;
        ycaGN.eszJ2B0a(str, "renderContainerForRetry: Retry requested, enableWebviewOnDemandLoad=" + pjQhqb().dhljW());
        if (pjQhqb().dhljW() && !this.onDemandWebpageLoadTriggered) {
            ycaGN.eszJ2B0a(str, "renderContainerForRetry: Skipping retry render, waiting for on-demand load");
            return;
        }
        ycaGN.eszJ2B0a(str, "renderContainerForRetry: Getting retry app data");
        AppData retryAppDataValidated = zDOLcbc().getRetryAppDataValidated();
        ycaGN.eszJ2B0a(str, "renderContainerForRetry: Retry app data state=" + Reflection.getOrCreateKotlinClass(retryAppDataValidated.getClass()).getSimpleName());
        o4gzeD(retryAppDataValidated);
    }

    public final Oi.AAnYcst uIJsixdt() {
        return (Oi.AAnYcst) this.phoenixObservableHandler.getValue();
    }

    public final void uVuh9VFA() {
        nozcevf.LNd998w lNd998wDNJwzjp3 = dNJwzjp3();
        if (lNd998wDNJwzjp3 != null) {
            zDOLcbc().setPhoenixUiConfig(PhoenixUiConfig.INSTANCE.addPhoenixUiConfig(lNd998wDNJwzjp3));
        }
    }

    public final void uwfLmJn(NewPhoenixContainerData newPhoenixContainerData) throws JSONException {
        ContainerType containerType = ContainerType.FRAGMENT_FULL_SCREEN;
        if (SetsKt.setOf((Object[]) new ContainerType[]{containerType, containerType}).contains(pjQhqb().aNB31q())) {
            hRM5qm3(newPhoenixContainerData);
            return;
        }
        String aid = newPhoenixContainerData.getAid();
        String url = newPhoenixContainerData.getUrl();
        Bundle bundle = newPhoenixContainerData.getBundle();
        Ri.MY3jR mY3jRZYSqZs0r = zYSqZs0r();
        List listEszJ2B0a = mY3jRZYSqZs0r != null ? mY3jRZYSqZs0r.eszJ2B0a() : null;
        Ri.MY3jR mY3jRZYSqZs0r2 = zYSqZs0r();
        PhoenixManager.loadPage$default(aid, url, null, bundle, null, false, listEszJ2B0a, mY3jRZYSqZs0r2 != null ? mY3jRZYSqZs0r2.aXYSYCVY() : null, getContainerActivity(), 48, null);
    }

    public final void uzOFe9() {
        veWbWp().getLifecycle().eszJ2B0a(zDOLcbc().getPhoenixContainerAnalytics$phoenix_release());
        Ri.MY3jR mY3jRZYSqZs0r = zYSqZs0r();
        if (mY3jRZYSqZs0r != null) {
            veWbWp().getLifecycle().eszJ2B0a(mY3jRZYSqZs0r);
        }
        veWbWp().getLifecycle().eszJ2B0a(dmQvF());
        xDJjduz().osx7Pl0E(zDOLcbc().getPhoenixContainerAnalytics$phoenix_release());
        xDJjduz().osx7Pl0E(this);
    }

    public final void v0f69u99(String url) {
        net.one97.paytm.phoenix.core.web.XbU7b xbU7b = this.fragmentWebViewHelper;
        if (xbU7b != null) {
            xbU7b.ydGaB1bU(url);
        }
        zDOLcbc().getPhoenixLaunchAnalytics().nyeBEo(url);
    }

    public final void v7YrX3() {
        this.loadingView = new C7hy1o();
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("LOADER", "fired: setUpLoadingView | " + pjQhqb().jNLC3lHE());
        zDOLcbc().getLoadingState().observe(veWbWp(), new JQAVH(new Function1() { // from class: net.one97.paytm.phoenix.fragmented.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Db8eU7XV.o1ATe(this.njNibPNp, (net.one97.paytm.phoenix.ui.AAnYcst) obj);
            }
        }));
        PhoenixViewModel phoenixViewModelZDOLcbc = zDOLcbc();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        phoenixViewModelZDOLcbc.startLoaderOnContainerLaunch(contextRequireContext);
        if (this.loadingView != null) {
            xDJjduz().osx7Pl0E(zDOLcbc().getPhoenixLoadingUseCase());
        }
    }

    @Override // Oi.MY3jR
    public void w8CBmK(Intent intent, int requestCode, int dummy) {
        if (intent != null) {
            super.startActivityForResult(intent, requestCode);
        }
    }

    public final PhoenixWebView waq9tYt() {
        PhoenixWebView phoenixWebView = aNX6Tlo().pz7TsV;
        Intrinsics.checkNotNullExpressionValue(phoenixWebView, "phoenixWebView");
        return phoenixWebView;
    }

    public final Ji.MY3jR xDJjduz() {
        return (Ji.MY3jR) this.webViewLifecycle.getValue();
    }

    public final View xpah1X() {
        LinearLayout linearLayoutTfU2Um2C = tfU2Um2C();
        ViewStub viewStub = new ViewStub(ca3iT());
        viewStub.setLayoutResource(net.one97.paytm.phoenix.JmXmcSi.ph5_phoenix_activity);
        viewStub.setId(1001);
        viewStub.setInflatedId(1002);
        viewStub.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayoutTfU2Um2C.addView(viewStub);
        this.viewSub = viewStub;
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: net.one97.paytm.phoenix.fragmented.AAnYcst
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                Db8eU7XV.eQ6LSz5a(this.eszJ2B0a, viewStub2, view);
            }
        });
        this.mEmptyParentView = linearLayoutTfU2Um2C;
        return linearLayoutTfU2Um2C;
    }

    public final void ysuR0() {
        View view = this.mEmptyParentView;
        if (view != null) {
            getChildFragmentManager().rtsRj().eTQUrp(true).eLbhX59K(view.getId(), D4KLUvX.INSTANCE.eszJ2B0a(), "PhoenixWebViewUnavailableDialogFragment").zPJpxWz();
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, net.one97.paytm.phoenix.fragmented.ECK8f] */
    public final void yxMZMDE() {
        Window window;
        View decorView;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new Runnable() { // from class: net.one97.paytm.phoenix.fragmented.ECK8f
            @Override // java.lang.Runnable
            public final void run() {
                Db8eU7XV.gkH7cc5(this.njNibPNp);
            }
        };
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: net.one97.paytm.phoenix.fragmented.ZTkvew3
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i10) {
                Db8eU7XV.uyFebS(this.eszJ2B0a, objectRef, i10);
            }
        });
    }

    public final void yxYvjLW(String url) {
        net.one97.paytm.phoenix.core.web.XbU7b xbU7b = this.fragmentWebViewHelper;
        if (xbU7b != null) {
            xbU7b.bsO5Vo(url);
        }
        zDOLcbc().getPhoenixLaunchAnalytics().nyeBEo(url);
    }

    public final PhoenixViewModel zDOLcbc() {
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        if (phoenixViewModel != null) {
            return phoenixViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
        return null;
    }

    public final void zMO5wV() {
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        String str = xDFeab8G;
        ycaGN.eszJ2B0a(str, "renderContainer: enableWebviewOnDemandLoad=" + pjQhqb().dhljW() + " onDemandTriggered=" + this.onDemandWebpageLoadTriggered);
        if (pjQhqb().dhljW() && !this.onDemandWebpageLoadTriggered) {
            ycaGN.eszJ2B0a(str, "renderContainer: Skipping container render, waiting for on-demand load trigger");
            return;
        }
        ycaGN.eszJ2B0a(str, "renderContainer: Getting validated app data");
        AppData launchAppDataValidated = zDOLcbc().getLaunchAppDataValidated();
        ycaGN.eszJ2B0a(str, "renderContainer: App data state=" + Reflection.getOrCreateKotlinClass(launchAppDataValidated.getClass()).getSimpleName());
        o4gzeD(launchAppDataValidated);
    }

    public final Ri.MY3jR zYSqZs0r() {
        return (Ri.MY3jR) this.tempPluginProvider.getValue();
    }

    /* JADX INFO: renamed from: zYX19F2d, reason: from getter */
    public final nozcevf.LNd998w getMContainerContext() {
        return this.mContainerContext;
    }

    public final boolean zrwc2M8() {
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixContainerActivity", "phoenixBackHanding()");
        if (PhoenixViewModel.getBundleForError$default(zDOLcbc(), null, 1, null).getInt(SprintAnalyticsParams.ERROR_TYPE) != 0 || uIJsixdt().ivfTYNl().countObservers() <= 0) {
            ycaGN.eszJ2B0a("PhoenixContainerActivity", "before return false");
            return false;
        }
        ycaGN.eszJ2B0a("PhoenixContainerActivity", "inside observer()");
        uIJsixdt().ivfTYNl().aXYSYCVY("");
        return true;
    }

    @Override // Oi.MY3jR
    public Db8eU7XV jZtQfzH() {
        return this;
    }
}
