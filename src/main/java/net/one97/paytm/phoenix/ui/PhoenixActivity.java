package net.one97.paytm.phoenix.ui;

import android.R;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.CookieManager;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PxxW8Q1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.internal.BX.meAnPBps;
import com.paytm.network.CellularNetworkHelper;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.SprintAndroidPresentationHooksKt;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.TimerTask;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.search.activity.SearchTransactionHistory;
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
import net.one97.paytm.phoenix.data.PhoenixMenuDialogItems;
import net.one97.paytm.phoenix.data.PhoenixMiniAppDialogItems;
import net.one97.paytm.phoenix.data.PhoenixRetryModel;
import net.one97.paytm.phoenix.data.PhoenixTitleBarPluginEvent;
import net.one97.paytm.phoenix.data.PhoenixUiConfig;
import net.one97.paytm.phoenix.data.SwitchMobileNetworkRequest;
import net.one97.paytm.phoenix.data.ToastDetails;
import net.one97.paytm.phoenix.data.UrlRedirectionData;
import net.one97.paytm.phoenix.data.WebPdfModel;
import net.one97.paytm.phoenix.manager.EventPubSubManager;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import net.one97.paytm.phoenix.provider.PhoenixFirebaseTracingProvider;
import net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProvider;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.viewmodel.Event;
import net.one97.paytm.phoenix.viewmodel.PhoenixContainerViewModelFactory;
import net.one97.paytm.phoenix.viewmodel.PhoenixViewModel;
import net.one97.paytm.utils.XaeRKn;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¨\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\b*\u0002Ê\u0002\b\u0017\u0018\u0000 Í\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0006Î\u0002Ï\u0002Ð\u0002B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u000b\u001a\u00060\tR\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0015\u0010\u0006J\u000f\u0010\u0016\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0016\u0010\u0006J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001b\u0010\u0006J\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u0012H\u0000¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020'H\u0000¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020*H\u0000¢\u0006\u0004\b/\u0010-J\u0019\u00102\u001a\u00020\u000f2\b\u00101\u001a\u0004\u0018\u000100H\u0000¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u00020\u000f2\b\u00104\u001a\u0004\u0018\u000100H\u0000¢\u0006\u0004\b5\u00103J#\u00108\u001a\u00020\u000f2\b\u00106\u001a\u0004\u0018\u0001002\b\b\u0002\u00107\u001a\u00020\u0012H\u0000¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u0012H\u0000¢\u0006\u0004\b;\u0010&J\u0019\u0010=\u001a\u00020\u000f2\b\u0010<\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0004\b=\u0010-J\u0019\u0010>\u001a\u00020\u000f2\b\u00107\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b>\u0010?J#\u0010B\u001a\u00020\u000f2\b\u0010@\u001a\u0004\u0018\u0001002\b\u0010A\u001a\u0004\u0018\u000100H\u0000¢\u0006\u0004\bB\u0010CJ\u0019\u0010E\u001a\u00020\u000f2\b\u0010D\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0004\bE\u0010-J\u0017\u0010G\u001a\u00020\u000f2\b\u0010F\u001a\u0004\u0018\u000100¢\u0006\u0004\bG\u00103J\u0015\u0010I\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020\u0012¢\u0006\u0004\bI\u0010&J\u0017\u0010K\u001a\u00020\u000f2\u0006\u0010J\u001a\u000200H\u0000¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u000f2\u0006\u0010F\u001a\u000200H\u0000¢\u0006\u0004\bM\u0010LJ\u000f\u0010N\u001a\u00020\u000fH\u0000¢\u0006\u0004\bN\u0010\u0006J\r\u0010O\u001a\u00020\u000f¢\u0006\u0004\bO\u0010\u0006J\u000f\u0010P\u001a\u00020\u000fH\u0000¢\u0006\u0004\bP\u0010\u0006J\u000f\u0010Q\u001a\u00020\u000fH\u0000¢\u0006\u0004\bQ\u0010\u0006J\u000f\u0010R\u001a\u00020\u000fH\u0000¢\u0006\u0004\bR\u0010\u0006J\u000f\u0010S\u001a\u00020\u000fH\u0000¢\u0006\u0004\bS\u0010\u0006J\u000f\u0010T\u001a\u00020\u000fH\u0000¢\u0006\u0004\bT\u0010\u0006J\u000f\u0010U\u001a\u00020\u000fH\u0000¢\u0006\u0004\bU\u0010\u0006J\u000f\u0010V\u001a\u00020\u000fH\u0000¢\u0006\u0004\bV\u0010\u0006J\u000f\u0010W\u001a\u00020\u000fH\u0000¢\u0006\u0004\bW\u0010\u0006J\u000f\u0010X\u001a\u00020\u000fH\u0000¢\u0006\u0004\bX\u0010\u0006J!\u0010\\\u001a\u00020\u000f2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010[\u001a\u00020\r¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u000fH\u0000¢\u0006\u0004\b^\u0010\u0006J\u0019\u0010a\u001a\u00020\u00122\b\u0010`\u001a\u0004\u0018\u00010_H\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010e\u001a\u00020\u00122\u0006\u0010d\u001a\u00020cH\u0016¢\u0006\u0004\be\u0010fJ\r\u0010h\u001a\u00020g¢\u0006\u0004\bh\u0010iJ\u0017\u0010j\u001a\u00020\u000f2\u0006\u0010F\u001a\u00020*H\u0000¢\u0006\u0004\bj\u0010-J\u0019\u0010k\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\bk\u0010\u0011J\u000f\u0010l\u001a\u00020\u000fH\u0000¢\u0006\u0004\bl\u0010\u0006J\u000f\u0010m\u001a\u00020\u000fH\u0000¢\u0006\u0004\bm\u0010\u0006J\u000f\u0010n\u001a\u00020\u000fH\u0001¢\u0006\u0004\bn\u0010\u0006J\u000f\u0010o\u001a\u00020\u000fH\u0000¢\u0006\u0004\bo\u0010\u0006J\u0017\u0010q\u001a\u00020\u000f2\u0006\u0010p\u001a\u00020*H\u0000¢\u0006\u0004\bq\u0010-J\u000f\u0010s\u001a\u00020rH\u0000¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020\u000fH\u0016¢\u0006\u0004\bu\u0010\u0006J)\u0010z\u001a\u00020\u000f2\u0006\u0010v\u001a\u0002002\u0006\u0010w\u001a\u0002002\b\u0010y\u001a\u0004\u0018\u00010xH\u0014¢\u0006\u0004\bz\u0010{J\u0017\u0010~\u001a\u00020\u000f2\u0006\u0010}\u001a\u00020|H\u0014¢\u0006\u0004\b~\u0010\u007fJ4\u0010\u0084\u0001\u001a\u00020\u000f2\u0006\u0010v\u001a\u0002002\u000e\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020*0\u0080\u00012\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J$\u0010\u0088\u0001\u001a\u00020\u000f2\u0007\u0010\u0086\u0001\u001a\u0002002\u0007\u0010\u0087\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001a\u0010\u008b\u0001\u001a\u00020\u000f2\u0007\u0010\u008a\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u008b\u0001\u0010&J\u001a\u0010\u008c\u0001\u001a\u00020\u000f2\u0007\u0010\u008a\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u008c\u0001\u0010&J\u001a\u0010\u008d\u0001\u001a\u00020\u000f2\u0007\u0010\u008a\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u008d\u0001\u0010&J\u0011\u0010\u008e\u0001\u001a\u00020\u000fH\u0015¢\u0006\u0005\b\u008e\u0001\u0010\u0006J\u0011\u0010\u008f\u0001\u001a\u00020\u000fH\u0015¢\u0006\u0005\b\u008f\u0001\u0010\u0006J\u0011\u0010\u0090\u0001\u001a\u00020\u000fH\u0014¢\u0006\u0005\b\u0090\u0001\u0010\u0006J\u0011\u0010\u0091\u0001\u001a\u00020\u000fH\u0014¢\u0006\u0005\b\u0091\u0001\u0010\u0006J\u0013\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0016¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001a\u0010\u0096\u0001\u001a\u00020\u000f2\u0007\u0010\u0095\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0096\u0001\u0010&J\u0011\u0010\u0097\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0097\u0001\u0010\u0006J\u000f\u0010\u0098\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u0098\u0001\u0010\u0006J\u000f\u0010\u0099\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u0099\u0001\u0010\u0006J\u000f\u0010\u009a\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u009a\u0001\u0010\u0006J.\u0010\u009d\u0001\u001a\u00020\u000f2\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010x2\u0006\u0010v\u001a\u0002002\u0007\u0010\u009c\u0001\u001a\u000200H\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J#\u0010 \u0001\u001a\u00020\u000f2\u0006\u0010v\u001a\u0002002\t\u0010\u009f\u0001\u001a\u0004\u0018\u00010*¢\u0006\u0006\b \u0001\u0010¡\u0001J\u001a\u0010¤\u0001\u001a\u00020\u000f2\b\u0010£\u0001\u001a\u00030¢\u0001¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u001a\u0010¨\u0001\u001a\u00020\u000f2\b\u0010§\u0001\u001a\u00030¦\u0001¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u000f\u0010ª\u0001\u001a\u00020\u000f¢\u0006\u0005\bª\u0001\u0010\u0006J\u000f\u0010«\u0001\u001a\u00020\u000f¢\u0006\u0005\b«\u0001\u0010\u0006J\u0013\u0010\u00ad\u0001\u001a\u00030¬\u0001H\u0016¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u0015\u0010°\u0001\u001a\u0005\u0018\u00010¯\u0001H\u0016¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0012\u0010²\u0001\u001a\u00020|H\u0016¢\u0006\u0006\b²\u0001\u0010³\u0001J\u0019\u0010´\u0001\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0005\b´\u0001\u0010\u0011J\u001a\u0010¶\u0001\u001a\u00020\u000f2\u0007\u0010µ\u0001\u001a\u00020\rH\u0014¢\u0006\u0005\b¶\u0001\u0010\u0011J*\u0010·\u0001\u001a\u00020\u000f2\u000e\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020*0\u0080\u00012\u0006\u0010v\u001a\u000200H\u0017¢\u0006\u0006\b·\u0001\u0010¸\u0001J#\u0010¼\u0001\u001a\n\u0012\u0005\u0012\u00030»\u00010º\u00012\u0007\u0010¹\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u0011\u0010¾\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b¾\u0001\u0010\u0006J\u001c\u0010Á\u0001\u001a\u00020\u000f2\b\u0010À\u0001\u001a\u00030¿\u0001H\u0000¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u0013\u0010Ä\u0001\u001a\u00030Ã\u0001H\u0014¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u001a\u0010Ç\u0001\u001a\u00020\u000f2\u0007\u0010Æ\u0001\u001a\u00020\u0012H\u0000¢\u0006\u0005\bÇ\u0001\u0010&J\u001a\u0010È\u0001\u001a\u00020\u000f2\u0007\u0010Æ\u0001\u001a\u00020\u0012H\u0000¢\u0006\u0005\bÈ\u0001\u0010&J)\u0010Ì\u0001\u001a\u00020\u000f2\t\u0010É\u0001\u001a\u0004\u0018\u00010*2\f\b\u0002\u0010Ë\u0001\u001a\u0005\u0018\u00010Ê\u0001¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\u0017\u0010Ï\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0Î\u0001¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u001c\u0010Ò\u0001\u001a\u00020\u000f2\t\u0010Ñ\u0001\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0005\bÒ\u0001\u0010-J\u001a\u0010Ô\u0001\u001a\u00020\u000f2\u0007\u0010Ó\u0001\u001a\u00020*H\u0000¢\u0006\u0005\bÔ\u0001\u0010-J\u001c\u0010Õ\u0001\u001a\u00020\u000f2\t\u0010Ñ\u0001\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0005\bÕ\u0001\u0010-J\u0011\u0010Ö\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\bÖ\u0001\u0010\u0006J\u001e\u0010Ù\u0001\u001a\u00020\u00122\n\u0010Ø\u0001\u001a\u0005\u0018\u00010×\u0001H\u0000¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u0011\u0010Û\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\bÛ\u0001\u0010\u0006J%\u0010Þ\u0001\u001a\u00020\u000f2\u0007\u0010Ó\u0001\u001a\u00020*2\b\u0010Ý\u0001\u001a\u00030Ü\u0001H\u0000¢\u0006\u0006\bÞ\u0001\u0010ß\u0001R*\u0010ç\u0001\u001a\u00030à\u00018\u0000@\u0000X\u0080.¢\u0006\u0018\n\u0006\bá\u0001\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001\"\u0006\bå\u0001\u0010æ\u0001R\u0017\u0010ê\u0001\u001a\u00020*8\u0002X\u0082D¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u001c\u0010î\u0001\u001a\u0005\u0018\u00010ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\u001a\u0010ò\u0001\u001a\u00030ï\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R$\u0010ù\u0001\u001a\n\u0012\u0005\u0012\u00030ô\u00010ó\u00018\u0006¢\u0006\u0010\n\u0006\bõ\u0001\u0010ö\u0001\u001a\u0006\b÷\u0001\u0010ø\u0001R#\u0010ÿ\u0001\u001a\u0005\u0018\u00010ú\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bû\u0001\u0010ü\u0001\u001a\u0006\bý\u0001\u0010þ\u0001R\u001f\u0010\u0082\u0002\u001a\n\u0012\u0005\u0012\u00030»\u00010º\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R\u001f\u0010\u0084\u0002\u001a\n\u0012\u0005\u0012\u00030»\u00010º\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u0081\u0002R!\u0010\u0088\u0002\u001a\u00030\u0085\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b²\u0001\u0010ü\u0001\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001c\u0010\u008c\u0002\u001a\u0005\u0018\u00010\u0089\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008b\u0002R\u001c\u0010\u0090\u0002\u001a\u0005\u0018\u00010\u008d\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0002\u0010\u008f\u0002R!\u0010\u0095\u0002\u001a\u00030\u0091\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0092\u0002\u0010ü\u0001\u001a\u0006\b\u0093\u0002\u0010\u0094\u0002R\u001c\u0010\u0099\u0002\u001a\u0005\u0018\u00010\u0096\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0002\u0010\u0098\u0002R\u001a\u0010\u009d\u0002\u001a\u00030\u009a\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009b\u0002\u0010\u009c\u0002R*\u0010¥\u0002\u001a\u00030\u009e\u00028\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u009f\u0002\u0010 \u0002\u001a\u0006\b¡\u0002\u0010¢\u0002\"\u0006\b£\u0002\u0010¤\u0002R\u001a\u0010©\u0002\u001a\u00030¦\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b§\u0002\u0010¨\u0002R\u0019\u0010¬\u0002\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0002\u0010«\u0002R!\u0010°\u0002\u001a\u00030×\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u00ad\u0002\u0010ü\u0001\u001a\u0006\b®\u0002\u0010¯\u0002R'\u0010´\u0002\u001a\u00020\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\b±\u0002\u0010«\u0002\u001a\u0005\b²\u0002\u0010\u0014\"\u0005\b³\u0002\u0010&R\u0018\u0010¸\u0002\u001a\u00030µ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0002\u0010·\u0002R#\u0010½\u0002\u001a\u0005\u0018\u00010¹\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bº\u0002\u0010ü\u0001\u001a\u0006\b»\u0002\u0010¼\u0002R!\u0010Â\u0002\u001a\u00030¾\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¿\u0002\u0010ü\u0001\u001a\u0006\bÀ\u0002\u0010Á\u0002R\u001f\u0010Å\u0002\u001a\u00020g8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bÃ\u0002\u0010ü\u0001\u001a\u0005\bÄ\u0002\u0010iR\u001c\u0010É\u0002\u001a\u0005\u0018\u00010Æ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0002\u0010È\u0002R\u0018\u0010Ì\u0002\u001a\u00030Ê\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010Ë\u0002¨\u0006Ñ\u0002"}, d2 = {"Lnet/one97/paytm/phoenix/ui/PhoenixActivity;", "Lnet/one97/paytm/phoenix/ui/StatusBarBaseActivity;", "Landroidx/lifecycle/RkdvoZ;", "LJi/MY3jR$MY3jR;", "LOi/MY3jR;", "<init>", "()V", "a3NdtE", "()Landroidx/lifecycle/RkdvoZ;", "LYi/O5Z56VT6$MY3jR;", "LYi/O5Z56VT6;", "hbAvDA5", "()LYi/O5Z56VT6$MY3jR;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "ekiPo", "()Z", "bdisc7a", "mCGnzV2j", "Lnet/one97/paytm/phoenix/ui/AAnYcst;", "loadingState", "hmKWj3", "(Lnet/one97/paytm/phoenix/ui/AAnYcst;)V", "xUx1Ru", "Lnet/one97/paytm/phoenix/data/SwitchMobileNetworkRequest;", "switchRequest", "lF33E", "(Lnet/one97/paytm/phoenix/data/SwitchMobileNetworkRequest;)V", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "titleBarEvent", "wPmIc", "(Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;)V", "showStatusBar", "odQfI1", "(Z)V", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$ShowTitleBar;", "rTaR0", "(Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$ShowTitleBar;)V", "", "text", "xpUQKT", "(Ljava/lang/String;)V", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "m4NIP", "", "textColor", "hjl7J", "(Ljava/lang/Integer;)V", "titleBarColor", "aI4k8", "backButtonColor", "overrideCrossToBack", "aYNvW", "(Ljava/lang/Integer;Z)V", "showMenuButton", "gQPRgpV", "setBackButton", "ag50RLn1", "l9JoL", "(Ljava/lang/Boolean;)V", "statusBarColor", "statusBarStyle", "oXeC8", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "orientation", "k3ZBqHt3", "color", "fXhhr6w", "isVisible", "yhHcx", "visibility", "qxaeMne0", "(I)V", "mOqPmzTu", "bglEEIR", "cVesuPTl", "nixfT0", "idA9qq", "fHcjTPEy", "oc8Tbfa", "yCg4C59z", "yx4qN1St", "bnJzqfq", "dxmdhl6", "qg4zObi", "Lnet/one97/paytm/phoenix/data/UrlRedirectionData;", "urlRedirectionDataobj", "errorDataBundle", "hKDYFgjB", "(Lnet/one97/paytm/phoenix/data/UrlRedirectionData;Landroid/os/Bundle;)V", "oBgel", "Landroid/view/Menu;", "menu", "onPrepareOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "LPi/MY3jR;", "yfybksym", "()LPi/MY3jR;", "z8FYmQ", "onPostCreate", "ydWkWRd", "tGEOvI2", "zQo6G", "b4SuACK", "url", "zqnm7T", "Lnet/one97/paytm/phoenix/ui/PhoenixWebView;", "mEx3H", "()Lnet/one97/paytm/phoenix/ui/PhoenixWebView;", "onBackPressed", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "progress", "isFirst", "baCZg", "(IZ)V", "isFirstPage", "mVdmkF", "egwiL", "rGuJugJ", "onResume", "onPause", "onStop", "onDestroy", "Landroid/content/res/AssetManager;", "getAssets", "()Landroid/content/res/AssetManager;", "hasFocus", "onWindowFocusChanged", "oXxpXY", "jMuFaJ", "vxViW", "gPR8wSDL", SDKConstants.PUSH_FROM_INTENT, "dummy", "w8CBmK", "(Landroid/content/Intent;II)V", "actionName", "fl0uGCpi", "(ILjava/lang/String;)V", "Lnet/one97/paytm/phoenix/data/DomainControlErrorData;", "domainControlErrorData", "aDOYv", "(Lnet/one97/paytm/phoenix/data/DomainControlErrorData;)V", "Landroid/view/View;", SFConstants.VIEW, "addPodsToolBar", "(Landroid/view/View;)V", "pnM8H", "pkC1aPfm", "Landroidx/fragment/app/FragmentActivity;", "getContainerActivity", "()Landroidx/fragment/app/FragmentActivity;", "Lnet/one97/paytm/phoenix/fragmented/Db8eU7XV;", "jZtQfzH", "()Lnet/one97/paytm/phoenix/fragmented/Db8eU7XV;", "ca3iT", "()Landroid/content/Context;", "onRestoreInstanceState", "outState", "onSaveInstanceState", "cYUiV", "([Ljava/lang/String;I)V", "isMultipleSelect", "Lby9d0b1/AAnYcst;", "Lby9d0b1/XbU7b;", "iQPti", "(Z)Lby9d0b1/AAnYcst;", "rezJjFJo", "Lnet/one97/paytm/phoenix/error/MY3jR;", "errorData", "uwVTjyq", "(Lnet/one97/paytm/phoenix/error/MY3jR;)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "isLight", "pI1P8L2", "gqSXcI", "clientId", "LSi/AAnYcst;", "merchantLogoutHelper", "h8vFiYqL", "(Ljava/lang/String;LSi/AAnYcst;)V", "Lkotlin/Result;", "jpIDt", "()Ljava/lang/Object;", "errorCode", "jm5yZfKh", "appName1", "uQYm2Wum", "h0P4LE", "hYBrF", "Lnet/one97/paytm/phoenix/manager/EventPubSubManager;", "eventPubSubManager", "bbm3Ae8Q", "(Lnet/one97/paytm/phoenix/manager/EventPubSubManager;)Z", "vpxfL5", "Lnet/one97/paytm/phoenix/provider/PhoenixRevokeConsentProvider;", "revokeConsentProvider", "qi41xwp", "(Ljava/lang/String;Lnet/one97/paytm/phoenix/provider/PhoenixRevokeConsentProvider;)V", "LLi/VVpVRy;", "zYD7SXW6", "LLi/VVpVRy;", "ngYtJ1cC", "()LLi/VVpVRy;", "oUtADv", "(LLi/VVpVRy;)V", "phoenixActivityBinding", "xINpNt2d", "Ljava/lang/String;", SprintAndroidPresentationHooksKt.ACTIVITY_TAG_KEY, "Landroid/net/ConnectivityManager$NetworkCallback;", "fdmP9GD", "Landroid/net/ConnectivityManager$NetworkCallback;", "mobileNetworkCallback", "Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "vskcqLTQ", "Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "phoenixViewModel", "Landroidx/lifecycle/RNKsLmd;", "Lnet/one97/paytm/phoenix/data/AlwaysActiveBridgeResponse;", "pz7TsV", "Landroidx/lifecycle/RNKsLmd;", "getActiveBridgeResponseObserver", "()Landroidx/lifecycle/RNKsLmd;", "activeBridgeResponseObserver", "LRi/MY3jR;", "dNE3s", "Lkotlin/Lazy;", "catQJwg", "()LRi/MY3jR;", "tempPluginProvider", "i2VlO", "Lby9d0b1/AAnYcst;", "singlePhotoPicker", "zigsCJW", "multiplePhotoPicker", "LNi/MY3jR;", "ymaVJO", "()LNi/MY3jR;", "activityRequestResult", "Lnet/one97/paytm/phoenix/core/web/N1vNRFSd;", "bBHqyf", "Lnet/one97/paytm/phoenix/core/web/N1vNRFSd;", "webViewHelper", "Lnet/one97/paytm/phoenix/ui/C7hy1o;", "xnFvJEz", "Lnet/one97/paytm/phoenix/ui/C7hy1o;", "loadingView", "LJi/MY3jR;", "cOkM2", "k1LND7E1", "()LJi/MY3jR;", "webViewLifecycle", "Lnet/one97/paytm/phoenix/MenuDialog/HicDZW;", "sRtu3PUY", "Lnet/one97/paytm/phoenix/MenuDialog/HicDZW;", "menuDialogFragment", "Landroidx/appcompat/widget/Toolbar;", "ytgMq", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "Landroid/widget/TextView;", "lw3QOa", "Landroid/widget/TextView;", "fNlKEW8", "()Landroid/widget/TextView;", "ot8ywK", "(Landroid/widget/TextView;)V", "title", "Landroid/widget/ProgressBar;", "qLTwSRg", "Landroid/widget/ProgressBar;", "progressBar", "kEFka3", "Z", "softwareBackClicked", "nhkrxQ", "rnrPz2FW", "()Lnet/one97/paytm/phoenix/manager/EventPubSubManager;", "pubSubManager", "gzG2nSGx", "b2Rm3GCi", "s6YWl", "isDarkModeHandled", "Lnet/one97/paytm/phoenix/ui/PhoenixActivity$RFQ3AA8;", "aunfN", "Lnet/one97/paytm/phoenix/ui/PhoenixActivity$RFQ3AA8;", "lifeCycleObservable", "Lnet/one97/paytm/phoenix/provider/PhoenixFirebaseTracingProvider;", "lxTJQA", "qH1ZRC", "()Lnet/one97/paytm/phoenix/provider/PhoenixFirebaseTracingProvider;", "firebaseTracingProvider", "LOi/AAnYcst;", "c7YX1WU9", "ut8kMkOs", "()LOi/AAnYcst;", "phoenixObservableHandler", "unpHX", "loUCr", "phoenixArchServiceProviderImpl", "Lnet/one97/paytm/phoenix/core/web/HicDZW;", "jac3rpKK", "Lnet/one97/paytm/phoenix/core/web/HicDZW;", "phoenixScriptLoader", "net/one97/paytm/phoenix/ui/PhoenixActivity$listener$1", "Lnet/one97/paytm/phoenix/ui/PhoenixActivity$listener$1;", "listener", "hPPIn", "RFQ3AA8", "MY3jR", "AAnYcst", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PhoenixActivity extends StatusBarBaseActivity implements androidx.lifecycle.RkdvoZ, Ji.MY3jR.InterfaceC0095MY3jR, Oi.MY3jR {

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int tEbMphw = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public net.one97.paytm.phoenix.core.web.N1vNRFSd webViewHelper;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ConnectivityManager.NetworkCallback mobileNetworkCallback;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public boolean isDarkModeHandled;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public net.one97.paytm.phoenix.core.web.HicDZW phoenixScriptLoader;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public boolean softwareBackClicked;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public TextView title;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public ProgressBar progressBar;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public net.one97.paytm.phoenix.MenuDialog.HicDZW menuDialogFragment;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public PhoenixViewModel phoenixViewModel;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public C7hy1o loadingView;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public Toolbar toolbar;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Li.VVpVRy phoenixActivityBinding;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final String activityTag = "PhoenixActivity";

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final androidx.lifecycle.RNKsLmd activeBridgeResponseObserver = new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.phoenix.ui.RFQ3AA8
        @Override // androidx.lifecycle.RNKsLmd
        public final void onChanged(Object obj) {
            PhoenixActivity.gYrer6(this.njNibPNp, (AlwaysActiveBridgeResponse) obj);
        }
    };

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy tempPluginProvider = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.SFMiYa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoenixActivity.ybuvckV(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final by9d0b1.AAnYcst singlePhotoPicker = registerForActivityResult(new bvyou.W7Cnq5(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.phoenix.ui.LksRT6
        @Override // by9d0b1.MY3jR
        public final void eszJ2B0a(Object obj) {
            PhoenixActivity.mr1fTNK(this.eszJ2B0a, (Uri) obj);
        }
    });

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final by9d0b1.AAnYcst multiplePhotoPicker = registerForActivityResult(new bvyou.N1vNRFSd(0, 1, null), new by9d0b1.MY3jR() { // from class: net.one97.paytm.phoenix.ui.RNKsLmd
        @Override // by9d0b1.MY3jR
        public final void eszJ2B0a(Object obj) {
            PhoenixActivity.kNsovV(this.eszJ2B0a, (List) obj);
        }
    });

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy activityRequestResult = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.CWlPQz9u
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoenixActivity.pShAnnp(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Lazy webViewLifecycle = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.BgOcqi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoenixActivity.mJ8rD82V();
        }
    });

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final Lazy pubSubManager = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.FsJiNjAN
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoenixActivity.qCGxj();
        }
    });

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final RFQ3AA8 lifeCycleObservable = new RFQ3AA8();

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final Lazy firebaseTracingProvider = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.Kuh1mAB7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoenixActivity.bHQIPFRl();
        }
    });

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final Lazy phoenixObservableHandler = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.ECK8f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoenixActivity.zLvhw();
        }
    });

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final Lazy phoenixArchServiceProviderImpl = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.ui.ZTkvew3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoenixActivity.hTBFqFPh(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final PhoenixActivity$listener$1 listener = new BroadcastReceiver() { // from class: net.one97.paytm.phoenix.ui.PhoenixActivity$listener$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            this.eszJ2B0a.finish();
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public interface AAnYcst {
        void aXYSYCVY();

        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class Bv3FS implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public Bv3FS(Function1 function) {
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
    /* JADX INFO: loaded from: classes6.dex */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PhoenixActivity this$0;

            /* JADX INFO: renamed from: net.one97.paytm.phoenix.ui.PhoenixActivity$GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1842MY3jR extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ PhoenixActivity this$0;

                /* JADX INFO: renamed from: net.one97.paytm.phoenix.ui.PhoenixActivity$GU39Hcg$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1843MY3jR implements kotlinx.coroutines.flow.JQAVH {
                    public final /* synthetic */ PhoenixActivity njNibPNp;

                    public C1843MY3jR(PhoenixActivity phoenixActivity) {
                        this.njNibPNp = phoenixActivity;
                    }

                    @Override // kotlinx.coroutines.flow.JQAVH
                    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(PhoenixTitleBarPluginEvent phoenixTitleBarPluginEvent, Continuation continuation) {
                        this.njNibPNp.wPmIc(phoenixTitleBarPluginEvent);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1842MY3jR(PhoenixActivity phoenixActivity, Continuation<? super C1842MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = phoenixActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1842MY3jR(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        PhoenixViewModel phoenixViewModel = this.this$0.phoenixViewModel;
                        if (phoenixViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                            phoenixViewModel = null;
                        }
                        kotlinx.coroutines.flow.HicDZW titleBarEvents = phoenixViewModel.getTitleBarEvents();
                        C1843MY3jR c1843MY3jR = new C1843MY3jR(this.this$0);
                        this.label = 1;
                        if (titleBarEvents.collect(c1843MY3jR, this) == coroutine_suspended) {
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
                    return ((C1842MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PhoenixActivity phoenixActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = phoenixActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.MNBnd mNBndCn2fu = kotlinx.coroutines.Q5YIo.eLbhX59K().cn2fu();
                    C1842MY3jR c1842MY3jR = new C1842MY3jR(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.HicDZW.dUI84(mNBndCn2fu, c1842MY3jR, this) == coroutine_suspended) {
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

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoenixActivity.this.new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PhoenixActivity phoenixActivity = PhoenixActivity.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(phoenixActivity, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(phoenixActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
    /* JADX INFO: loaded from: classes6.dex */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        int label;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoenixActivity.this.new HicDZW(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.phoenix.core.web.HicDZW hicDZW = PhoenixActivity.this.phoenixScriptLoader;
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
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class JQAVH implements Function2 {
        public final /* synthetic */ PhoenixRetryModel gmzPK;
        public final /* synthetic */ p142ej.MY3jR njNibPNp;
        public final /* synthetic */ PhoenixActivity vo5p9AUA;
        public final /* synthetic */ int zYD7SXW6;

        public JQAVH(p142ej.MY3jR mY3jR, PhoenixActivity phoenixActivity, PhoenixRetryModel phoenixRetryModel, int i10) {
            this.njNibPNp = mY3jR;
            this.vo5p9AUA = phoenixActivity;
            this.gmzPK = phoenixRetryModel;
            this.zYD7SXW6 = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit dUI84(PhoenixActivity phoenixActivity, PhoenixRetryModel phoenixRetryModel) {
            PhoenixViewModel phoenixViewModel = phoenixActivity.phoenixViewModel;
            if (phoenixViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel = null;
            }
            phoenixViewModel.handleBackButton$phoenix_release(phoenixRetryModel);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit ivfTYNl(final PhoenixActivity phoenixActivity, PhoenixRetryModel phoenixRetryModel, int i10) {
            PhoenixViewModel phoenixViewModel = phoenixActivity.phoenixViewModel;
            if (phoenixViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel = null;
            }
            phoenixViewModel.composeErrorScreenRetry(phoenixRetryModel, phoenixActivity, i10, new Function0() { // from class: net.one97.paytm.phoenix.ui.Db8eU7XV
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PhoenixActivity.JQAVH.osx7Pl0E(phoenixActivity);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit osx7Pl0E(PhoenixActivity phoenixActivity) {
            Toast.makeText(phoenixActivity, phoenixActivity.getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_no_internet_connectivity), 1).show();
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
                androidx.compose.runtime.Gyx10a.rrOpSI(1406608249, i10, -1, "net.one97.paytm.phoenix.ui.PhoenixActivity.initViewModel.<anonymous>.<anonymous> (PhoenixActivity.kt:491)");
            }
            p142ej.MY3jR mY3jR = this.njNibPNp;
            sFMiYa.rJCQt16(1287413202);
            boolean zANB31q = sFMiYa.aNB31q(this.vo5p9AUA) | sFMiYa.mTWLV(this.gmzPK) | sFMiYa.n84TFkA9(this.zYD7SXW6);
            final PhoenixActivity phoenixActivity = this.vo5p9AUA;
            final PhoenixRetryModel phoenixRetryModel = this.gmzPK;
            final int i11 = this.zYD7SXW6;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.phoenix.ui.DrXCNOo9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoenixActivity.JQAVH.ivfTYNl(phoenixActivity, phoenixRetryModel, i11);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            Function0 function0 = (Function0) objSgXstV;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(1287431520);
            boolean zANB31q2 = sFMiYa.aNB31q(this.vo5p9AUA) | sFMiYa.mTWLV(this.gmzPK);
            final PhoenixActivity phoenixActivity2 = this.vo5p9AUA;
            final PhoenixRetryModel phoenixRetryModel2 = this.gmzPK;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.phoenix.ui.B7egvu
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoenixActivity.JQAVH.dUI84(phoenixActivity2, phoenixRetryModel2);
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            net.one97.paytm.phoenix_kmp.error.ui.GU39Hcg.osx7Pl0E(mY3jR, function0, (Function0) objSgXstV2, Uc.AAnYcst.osx7Pl0E(this.vo5p9AUA), null, null, this.vo5p9AUA.hbAvDA5().fk0tr(), this.vo5p9AUA.hbAvDA5().jNLC3lHE(), null, sFMiYa, p142ej.MY3jR.uTIfLNK0, 304);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class LNd998w {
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
    /* JADX INFO: loaded from: classes11.dex */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ Bundle $errorDataBundle;
        final /* synthetic */ UrlRedirectionData $urlRedirectionDataobj;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(UrlRedirectionData urlRedirectionData, Bundle bundle, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$urlRedirectionDataobj = urlRedirectionData;
            this.$errorDataBundle = bundle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoenixActivity.this.new Lx1jI(this.$urlRedirectionDataobj, this.$errorDataBundle, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strSgXstV;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!PhoenixActivity.this.isFinishing() && !PhoenixActivity.this.getSupportFragmentManager().tV9jQB5()) {
                net.one97.paytm.phoenix.error.W7Cnq5.Companion mY3jR = net.one97.paytm.phoenix.error.W7Cnq5.INSTANCE;
                UrlRedirectionData urlRedirectionData = this.$urlRedirectionDataobj;
                mY3jR.aXYSYCVY(urlRedirectionData != null ? Intrinsics.areEqual(urlRedirectionData.isContainerOpen(), Boxing.boxBoolean(true)) : false, this.$errorDataBundle).show(PhoenixActivity.this.getSupportFragmentManager(), mY3jR.eszJ2B0a());
                Context applicationContext = PhoenixActivity.this.getApplicationContext();
                if (applicationContext != null) {
                    UrlRedirectionData urlRedirectionData2 = this.$urlRedirectionDataobj;
                    if (urlRedirectionData2 == null || (strSgXstV = urlRedirectionData2.getTargetDomain()) == null) {
                        strSgXstV = PhoenixActivity.this.hbAvDA5().sgXstV();
                    }
                    Si.MY3jR.mK94T(applicationContext, "The Domain " + strSgXstV + " is not whitelisted");
                }
            }
            PhoenixViewModel phoenixViewModel = PhoenixActivity.this.phoenixViewModel;
            if (phoenixViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel = null;
            }
            phoenixViewModel.getPhoenixLaunchAnalytics().jdF33N(new net.one97.paytm.phoenix.analytics.RFQ3AA8("Domain inside the app not whitelisted"));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.ui.PhoenixActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class Companion {

        /* JADX INFO: renamed from: net.one97.paytm.phoenix.ui.PhoenixActivity$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1844MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Bundle $bundle;
            final /* synthetic */ String $urlOrAssetPath;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1844MY3jR(Bundle bundle, String str, Continuation<? super C1844MY3jR> continuation) {
                super(2, continuation);
                this.$bundle = bundle;
                this.$urlOrAssetPath = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1844MY3jR(this.$bundle, this.$urlOrAssetPath, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String string;
                String string2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Bundle bundle = this.$bundle;
                String string3 = null;
                Bundle bundle2 = bundle != null ? bundle.getBundle("Phoenix SDK Params") : null;
                HashMap map = new HashMap();
                Bundle bundle3 = this.$bundle;
                String str = this.$urlOrAssetPath;
                map.put("flowName", "ma_app_ctx");
                if (bundle2 == null || (string = bundle2.getString("deeplink")) == null) {
                    string = bundle3 != null ? bundle3.getString("deeplink") : null;
                    if (string == null) {
                        string = bundle3 != null ? bundle3.getString(KYCConstants.EXTRA_DEEPLINK_DATA) : null;
                        if (string == null) {
                            string = bundle3 != null ? bundle3.getString("url_asset_path") : null;
                        }
                    }
                }
                map.put("uri", string);
                if (bundle2 != null && (string2 = bundle2.getString("appUniqueId")) != null) {
                    string3 = string2;
                } else if (bundle3 != null) {
                    string3 = bundle3.getString("appUniqueId");
                }
                map.put("mid", string3);
                map.put("customMessage", str);
                net.one97.paytm.phoenix.util.O0DWnU.eszJ2B0a.aXYSYCVY(map);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1844MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(Context context, String urlOrAssetPath, Bundle bundle, Integer num, PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
            Bundle bundle2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
            Intent intent = new Intent(context, (Class<?>) PhoenixActivity.class);
            if (bundle != null && (bundle2 = bundle.getBundle("Phoenix SDK Params")) != null && bundle2.getBoolean("isTransparentActivity")) {
                intent = new Intent(context, (Class<?>) TransparentPhoenixActivity.class);
            }
            boolean z10 = context instanceof Activity;
            if (!z10) {
                intent.addFlags(268435456);
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("Phoenix launch", "Intent flag added: FLAG_ACTIVITY_NEW_TASK");
                eszJ2B0a(urlOrAssetPath, bundle);
            } else if (PhoenixCommonUtils.eszJ2B0a.zlPyDfl("FORWARD_CONTEXT_FOR_NEW_TASK", bundle)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    intent.removeFlags(268435456);
                    net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("Phoenix launch", "Intent flag removed forcefully: FLAG_ACTIVITY_NEW_TASK,flag value" + intent.getFlags());
                } else {
                    Si.MY3jR.eszJ2B0a(intent, 268435456);
                    net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("Phoenix launch", "Intent flag removed forcefully in android 7: FLAG_ACTIVITY_NEW_TASK ,flag value" + intent.getFlags());
                }
            }
            intent.putExtra("url_asset_path", urlOrAssetPath);
            intent.putExtra("url", urlOrAssetPath);
            intent.putExtra(SprintAnalyticsParams.ERROR_TYPE, num);
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            if (phoenixLaunchAnalytics != null) {
                intent.putExtra("phoenixLaunchAnalytics", phoenixLaunchAnalytics);
            }
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            if (phoenixCommonUtils.zlPyDfl("ACTIVITY_FORWARD_RESULT", bundle)) {
                if (z10 && phoenixCommonUtils.zlPyDfl("FORWARD_CONTEXT_FOR_NEW_TASK", bundle)) {
                    intent.setFlags(33554432);
                    net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("Phoenix launch", "Intent flag set, not just added: KEY_ACTIVITY_FORWARD_RESULT");
                } else {
                    intent.addFlags(33554432);
                    net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("Phoenix launch", "Intent flag added: FLAG_ACTIVITY_FORWARD_RESULT");
                }
            }
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("Phoenix launch", "context is Activity = " + z10 + ", intent.flags = " + intent.getFlags());
            context.startActivity(intent);
        }

        public final Object eszJ2B0a(String urlOrAssetPath, Bundle bundle) {
            Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
            try {
                Result.Companion companion = Result.INSTANCE;
                return Result.m429constructorimpl(kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new C1844MY3jR(bundle, urlOrAssetPath, null), 3, null));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class N1vNRFSd implements Function2 {
        public final /* synthetic */ PhoenixRetryModel gmzPK;
        public final /* synthetic */ p142ej.MY3jR njNibPNp;
        public final /* synthetic */ PhoenixActivity vo5p9AUA;
        public final /* synthetic */ int zYD7SXW6;

        public N1vNRFSd(p142ej.MY3jR mY3jR, PhoenixActivity phoenixActivity, PhoenixRetryModel phoenixRetryModel, int i10) {
            this.njNibPNp = mY3jR;
            this.vo5p9AUA = phoenixActivity;
            this.gmzPK = phoenixRetryModel;
            this.zYD7SXW6 = i10;
        }

        public static final Unit dUI84(PhoenixActivity phoenixActivity, PhoenixRetryModel phoenixRetryModel) {
            PhoenixViewModel phoenixViewModel = phoenixActivity.phoenixViewModel;
            if (phoenixViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel = null;
            }
            phoenixViewModel.handleBackButton$phoenix_release(phoenixRetryModel);
            return Unit.INSTANCE;
        }

        public static final Unit ivfTYNl(final PhoenixActivity phoenixActivity, PhoenixRetryModel phoenixRetryModel, int i10) {
            PhoenixViewModel phoenixViewModel = phoenixActivity.phoenixViewModel;
            if (phoenixViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel = null;
            }
            phoenixViewModel.composeErrorScreenRetry(phoenixRetryModel, phoenixActivity, i10, new Function0() { // from class: net.one97.paytm.phoenix.ui.ZnYtB8l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PhoenixActivity.N1vNRFSd.osx7Pl0E(phoenixActivity);
                }
            });
            return Unit.INSTANCE;
        }

        public static final Unit osx7Pl0E(PhoenixActivity phoenixActivity) {
            Toast.makeText(phoenixActivity, phoenixActivity.getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_no_internet_connectivity), 1).show();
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-130058989, i10, -1, "net.one97.paytm.phoenix.ui.PhoenixActivity.errorHandling.<anonymous> (PhoenixActivity.kt:1153)");
            }
            p142ej.MY3jR mY3jR = this.njNibPNp;
            sFMiYa.rJCQt16(-192415796);
            boolean zANB31q = sFMiYa.aNB31q(this.vo5p9AUA) | sFMiYa.mTWLV(this.gmzPK) | sFMiYa.n84TFkA9(this.zYD7SXW6);
            final PhoenixActivity phoenixActivity = this.vo5p9AUA;
            final PhoenixRetryModel phoenixRetryModel = this.gmzPK;
            final int i11 = this.zYD7SXW6;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.phoenix.ui.AL02fFI
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoenixActivity.N1vNRFSd.ivfTYNl(phoenixActivity, phoenixRetryModel, i11);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            Function0 function0 = (Function0) objSgXstV;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(-192397478);
            boolean zANB31q2 = sFMiYa.aNB31q(this.vo5p9AUA) | sFMiYa.mTWLV(this.gmzPK);
            final PhoenixActivity phoenixActivity2 = this.vo5p9AUA;
            final PhoenixRetryModel phoenixRetryModel2 = this.gmzPK;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.phoenix.ui.VX4rr
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoenixActivity.N1vNRFSd.dUI84(phoenixActivity2, phoenixRetryModel2);
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            net.one97.paytm.phoenix_kmp.error.ui.GU39Hcg.osx7Pl0E(mY3jR, function0, (Function0) objSgXstV2, Uc.AAnYcst.osx7Pl0E(this.vo5p9AUA), null, null, this.vo5p9AUA.hbAvDA5().fk0tr(), this.vo5p9AUA.hbAvDA5().jNLC3lHE(), null, sFMiYa, p142ej.MY3jR.uTIfLNK0, 304);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class RFQ3AA8 extends net.one97.paytm.phoenix.util.N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class VVpVRy extends TimerTask {
        public VVpVRy() {
        }

        public static final void aXYSYCVY(PhoenixActivity phoenixActivity) {
            String string;
            if (phoenixActivity.rnrPz2FW().c1pvtY("paytmRevokeConsent")) {
                phoenixActivity.rnrPz2FW().ceTXybVl("paytmRevokeConsent");
            }
            PhoenixViewModel phoenixViewModel = phoenixActivity.phoenixViewModel;
            if (phoenixViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel = null;
            }
            phoenixViewModel.getPhoenixContainerMediator$phoenix_release().egsKh();
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PhoenixRevokeConsentProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PhoenixRevokeConsentProvider phoenixRevokeConsentProvider = (PhoenixRevokeConsentProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (phoenixRevokeConsentProvider == null) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("EventPubSubManager", "getConsentDataForMerchant: revokeConsentProvider is null");
                return;
            }
            phoenixRevokeConsentProvider.clearCacheForMiniApp(phoenixActivity.hbAvDA5().fk0tr(), phoenixActivity);
            if (TextUtils.isEmpty(phoenixActivity.hbAvDA5().wtGiK9b())) {
                string = phoenixActivity.getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_this_app);
                Intrinsics.checkNotNull(string);
            } else {
                string = phoenixActivity.hbAvDA5().wtGiK9b();
            }
            phoenixActivity.gPR8wSDL();
            String string2 = phoenixActivity.getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_logged_out_of_app);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            Toast.makeText(phoenixActivity, str, 1).show();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            final PhoenixActivity phoenixActivity = PhoenixActivity.this;
            phoenixActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.ui.TPlO3
                @Override // java.lang.Runnable
                public final void run() {
                    PhoenixActivity.VVpVRy.aXYSYCVY(phoenixActivity);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class W7Cnq5 extends ConnectivityManager.NetworkCallback {
        public final /* synthetic */ long aXYSYCVY;
        public final /* synthetic */ PhoenixActivity eLbhX59K;
        public final /* synthetic */ ConnectivityManager eszJ2B0a;
        public final /* synthetic */ Function1 zDWsfFRp;

        public W7Cnq5(ConnectivityManager connectivityManager, long j10, PhoenixActivity phoenixActivity, Function1 function1) {
            this.eszJ2B0a = connectivityManager;
            this.aXYSYCVY = j10;
            this.eLbhX59K = phoenixActivity;
            this.zDWsfFRp = function1;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            try {
                this.eszJ2B0a.bindProcessToNetwork(network);
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.aXYSYCVY;
                net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                ycaGN.eszJ2B0a("NwCellSw", "[legacyBind] Activity onAvailable network=" + network + " bound process durationMs=" + jElapsedRealtime);
                ycaGN.eszJ2B0a(this.eLbhX59K.activityTag, "handleSwitchMobileNetworkRequest: bound to cellular");
                PhoenixViewModel phoenixViewModel = this.eLbhX59K.phoenixViewModel;
                if (phoenixViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                    phoenixViewModel = null;
                }
                phoenixViewModel.pushSwitchMobileNetworkHawkeye(CellularNetworkHelper.OUTCOME_AVAILABLE, String.valueOf(jElapsedRealtime));
                this.zDWsfFRp.invoke(Boolean.TRUE);
            } catch (Exception e10) {
                net.one97.paytm.phoenix.util.YcaGN ycaGN2 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                ycaGN2.eLbhX59K("NwCellSw", "[legacyBind] Activity onAvailable bind failed", e10);
                ycaGN2.eLbhX59K(this.eLbhX59K.activityTag, "handleSwitchMobileNetworkRequest: onAvailable failed", e10);
                this.zDWsfFRp.invoke(Boolean.FALSE);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.aXYSYCVY;
            net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            ycaGN.dUI84("NwCellSw", "[legacyBind] Activity onUnavailable durationMs=" + jElapsedRealtime);
            ycaGN.eszJ2B0a(this.eLbhX59K.activityTag, "handleSwitchMobileNetworkRequest: cellular unavailable");
            PhoenixViewModel phoenixViewModel = this.eLbhX59K.phoenixViewModel;
            if (phoenixViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel = null;
            }
            phoenixViewModel.pushSwitchMobileNetworkHawkeye(CellularNetworkHelper.OUTCOME_UNAVAILABLE, String.valueOf(jElapsedRealtime));
            this.zDWsfFRp.invoke(Boolean.FALSE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class XbU7b implements PhoenixRevokeConsentProvider.RevokeConsentProviderListener {
        public final /* synthetic */ Si.AAnYcst aXYSYCVY;
        public final /* synthetic */ PhoenixRevokeConsentProvider eLbhX59K;
        public final /* synthetic */ String zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements AAnYcst {
            public final /* synthetic */ PhoenixRevokeConsentProvider aXYSYCVY;
            public final /* synthetic */ String eLbhX59K;
            public final /* synthetic */ PhoenixActivity eszJ2B0a;
            public final /* synthetic */ String ivfTYNl;
            public final /* synthetic */ Si.AAnYcst zDWsfFRp;

            /* JADX INFO: renamed from: net.one97.paytm.phoenix.ui.PhoenixActivity$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1845MY3jR implements PhoenixRevokeConsentProvider.RevokeConsentProviderListener {
                public final /* synthetic */ Si.AAnYcst aXYSYCVY;
                public final /* synthetic */ String eLbhX59K;
                public final /* synthetic */ PhoenixActivity eszJ2B0a;
                public final /* synthetic */ PhoenixRevokeConsentProvider zDWsfFRp;

                public C1845MY3jR(PhoenixActivity phoenixActivity, Si.AAnYcst aAnYcst, String str, PhoenixRevokeConsentProvider phoenixRevokeConsentProvider) {
                    this.eszJ2B0a = phoenixActivity;
                    this.aXYSYCVY = aAnYcst;
                    this.eLbhX59K = str;
                    this.zDWsfFRp = phoenixRevokeConsentProvider;
                }

                @Override // net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProvider.RevokeConsentProviderListener
                public void getConsentData(boolean z10, boolean z11, String str) throws JSONException {
                    net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                    ycaGN.eszJ2B0a(this.eszJ2B0a.activityTag, "onConsentRevoked: " + z11);
                    if (!z11) {
                        Si.AAnYcst aAnYcst = this.aXYSYCVY;
                        if (aAnYcst != null) {
                            PhoenixActivity phoenixActivity = this.eszJ2B0a;
                            aAnYcst.aXYSYCVY();
                            phoenixActivity.h0P4LE(str);
                            return;
                        } else {
                            PhoenixActivity phoenixActivity2 = this.eszJ2B0a;
                            if (phoenixActivity2.bbm3Ae8Q(phoenixActivity2.rnrPz2FW())) {
                                phoenixActivity2.hYBrF();
                                phoenixActivity2.h0P4LE(str);
                                return;
                            }
                            return;
                        }
                    }
                    Si.AAnYcst aAnYcst2 = this.aXYSYCVY;
                    PhoenixViewModel phoenixViewModel = null;
                    if (aAnYcst2 != null) {
                        aAnYcst2.eLbhX59K();
                        PhoenixViewModel phoenixViewModel2 = this.eszJ2B0a.phoenixViewModel;
                        if (phoenixViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                        } else {
                            phoenixViewModel = phoenixViewModel2;
                        }
                        phoenixViewModel.getPhoenixContainerMediator$phoenix_release().rJCQt16(true);
                        this.eszJ2B0a.jpIDt();
                        this.eszJ2B0a.qi41xwp(this.eLbhX59K, this.zDWsfFRp);
                        return;
                    }
                    PhoenixViewModel phoenixViewModel3 = this.eszJ2B0a.phoenixViewModel;
                    if (phoenixViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                        phoenixViewModel3 = null;
                    }
                    phoenixViewModel3.getPhoenixContainerMediator$phoenix_release().nZaGFW(true);
                    PhoenixViewModel phoenixViewModel4 = this.eszJ2B0a.phoenixViewModel;
                    if (phoenixViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                    } else {
                        phoenixViewModel = phoenixViewModel4;
                    }
                    phoenixViewModel.getPhoenixContainerMediator$phoenix_release().rJCQt16(true);
                    PhoenixActivity phoenixActivity3 = this.eszJ2B0a;
                    if (phoenixActivity3.bbm3Ae8Q(phoenixActivity3.rnrPz2FW())) {
                        this.eszJ2B0a.vpxfL5();
                        return;
                    }
                    ycaGN.eszJ2B0a(this.eszJ2B0a.activityTag, "Consent revoked successfully: " + this.eszJ2B0a.hbAvDA5().d3penA());
                    this.eszJ2B0a.jpIDt();
                    this.eszJ2B0a.qi41xwp(this.eLbhX59K, this.zDWsfFRp);
                }
            }

            public MY3jR(PhoenixActivity phoenixActivity, PhoenixRevokeConsentProvider phoenixRevokeConsentProvider, String str, Si.AAnYcst aAnYcst, String str2) {
                this.eszJ2B0a = phoenixActivity;
                this.aXYSYCVY = phoenixRevokeConsentProvider;
                this.eLbhX59K = str;
                this.zDWsfFRp = aAnYcst;
                this.ivfTYNl = str2;
            }

            @Override // net.one97.paytm.phoenix.ui.PhoenixActivity.AAnYcst
            public void aXYSYCVY() {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.eszJ2B0a.activityTag, "onConsentRevoked:");
                PhoenixRevokeConsentProvider phoenixRevokeConsentProvider = this.aXYSYCVY;
                String str = this.eLbhX59K;
                PhoenixActivity phoenixActivity = this.eszJ2B0a;
                phoenixRevokeConsentProvider.updateConsentStatus(str, phoenixActivity, false, new C1845MY3jR(phoenixActivity, this.zDWsfFRp, this.ivfTYNl, phoenixRevokeConsentProvider));
            }

            @Override // net.one97.paytm.phoenix.ui.PhoenixActivity.AAnYcst
            public void eszJ2B0a() {
                Si.AAnYcst aAnYcst = this.zDWsfFRp;
                if (aAnYcst != null) {
                    aAnYcst.eszJ2B0a();
                }
            }
        }

        public XbU7b(Si.AAnYcst aAnYcst, PhoenixRevokeConsentProvider phoenixRevokeConsentProvider, String str) {
            this.aXYSYCVY = aAnYcst;
            this.eLbhX59K = phoenixRevokeConsentProvider;
            this.zDWsfFRp = str;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProvider.RevokeConsentProviderListener
        public void getConsentData(boolean z10, boolean z11, String str) {
            String string;
            if (TextUtils.isEmpty(PhoenixActivity.this.hbAvDA5().wtGiK9b())) {
                string = PhoenixActivity.this.getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_this_app);
                Intrinsics.checkNotNull(string);
            } else {
                string = PhoenixActivity.this.hbAvDA5().wtGiK9b();
            }
            String str2 = string;
            net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            ycaGN.eszJ2B0a(PhoenixActivity.this.activityTag, "getConsentDataForMerchant: " + z10 + " " + z11);
            if (!z11) {
                Si.AAnYcst aAnYcst = this.aXYSYCVY;
                if (aAnYcst != null) {
                    aAnYcst.aXYSYCVY();
                }
                PhoenixActivity.this.jm5yZfKh(str);
                return;
            }
            if (z10) {
                if (PhoenixActivity.this.isFinishing() || PhoenixActivity.this.getSupportFragmentManager().tV9jQB5()) {
                    return;
                }
                net.one97.paytm.phoenix.RevokeConsent.HicDZW hicDZWEszJ2B0a = net.one97.paytm.phoenix.RevokeConsent.HicDZW.INSTANCE.eszJ2B0a(new MY3jR(PhoenixActivity.this, this.eLbhX59K, this.zDWsfFRp, this.aXYSYCVY, str2));
                hicDZWEszJ2B0a.setCancelable(false);
                hicDZWEszJ2B0a.show(PhoenixActivity.this.getSupportFragmentManager(), hicDZWEszJ2B0a.getTag());
                return;
            }
            ycaGN.eszJ2B0a(PhoenixActivity.this.activityTag, "isConsentFlow: " + z10);
            Si.AAnYcst aAnYcst2 = this.aXYSYCVY;
            if (aAnYcst2 != null) {
                aAnYcst2.zDWsfFRp();
            }
            PhoenixActivity.this.uQYm2Wum(str2);
            PhoenixViewModel phoenixViewModel = PhoenixActivity.this.phoenixViewModel;
            if (phoenixViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel = null;
            }
            phoenixViewModel.getPhoenixContainerMediator$phoenix_release().rJCQt16(true);
        }
    }

    public static final Unit aDAs2Wj(PhoenixActivity phoenixActivity, H5Event h5Event) {
        Fi.W7Cnq5 w7Cnq5EszJ2B0a = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.eszJ2B0a();
        Intrinsics.checkNotNull(h5Event);
        w7Cnq5EszJ2B0a.aXYSYCVY(h5Event, phoenixActivity.loUCr());
        return Unit.INSTANCE;
    }

    public static final void aIDER(PhoenixActivity phoenixActivity, View view) {
        phoenixActivity.softwareBackClicked = true;
        phoenixActivity.lifeCycleObservable.aXYSYCVY("onDestroy");
        phoenixActivity.finish();
    }

    public static final Unit awwDYus(PhoenixActivity phoenixActivity, String str) {
        if (TextUtils.isEmpty(str)) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixActivity Url Redirection", "okClicked url is null: " + str);
        } else {
            phoenixActivity.ymaVJO().oZ7qYn(phoenixActivity, str);
        }
        return Unit.INSTANCE;
    }

    public static final PhoenixFirebaseTracingProvider bHQIPFRl() {
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixFirebaseTracingProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return (PhoenixFirebaseTracingProvider) jqavhAXYSYCVY.eszJ2B0a(name);
    }

    public static final Unit bPMWP(PhoenixActivity phoenixActivity, NewPhoenixContainerData newPhoenixContainerData) throws JSONException {
        String aid = newPhoenixContainerData.getAid();
        String url = newPhoenixContainerData.getUrl();
        Bundle bundle = newPhoenixContainerData.getBundle();
        Ri.MY3jR mY3jRCatQJwg = phoenixActivity.catQJwg();
        List listEszJ2B0a = mY3jRCatQJwg != null ? mY3jRCatQJwg.eszJ2B0a() : null;
        Ri.MY3jR mY3jRCatQJwg2 = phoenixActivity.catQJwg();
        PhoenixManager.loadPage$default(aid, url, null, bundle, null, false, listEszJ2B0a, mY3jRCatQJwg2 != null ? mY3jRCatQJwg2.aXYSYCVY() : null, phoenixActivity, 48, null);
        return Unit.INSTANCE;
    }

    public static final Unit cHqesYC(PhoenixActivity phoenixActivity, PhoenixRetryModel phoenixRetryModel) {
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixActivity", "backPress observer: activity} " + phoenixRetryModel);
        if (phoenixRetryModel != null) {
            phoenixActivity.softwareBackClicked = true;
            super.onBackPressed();
        } else {
            ycaGN.eszJ2B0a("PhoenixActivity", "backPress: " + phoenixRetryModel);
        }
        return Unit.INSTANCE;
    }

    private final Ri.MY3jR catQJwg() {
        return (Ri.MY3jR) this.tempPluginProvider.getValue();
    }

    public static final Unit dtqdTx(PhoenixActivity phoenixActivity, Boolean bool) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixActivity", "reloadLandingUrl activity ");
        phoenixActivity.dxmdhl6();
        String strSgXstV = phoenixActivity.hbAvDA5().sgXstV();
        if (strSgXstV != null && !StringsKt.isBlank(strSgXstV)) {
            PhoenixViewModel phoenixViewModel = phoenixActivity.phoenixViewModel;
            PhoenixViewModel phoenixViewModel2 = null;
            if (phoenixViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel = null;
            }
            phoenixViewModel.startLoaderOnContainerLaunch(phoenixActivity);
            Toolbar toolbar = phoenixActivity.toolbar;
            if (toolbar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                toolbar = null;
            }
            toolbar.setVisibility(0);
            phoenixActivity.ngYtJ1cC().fdmP9GD.vskcqLTQ.setVisibility(0);
            phoenixActivity.qxaeMne0(0);
            phoenixActivity.setRequestedOrientation(1);
            PhoenixViewModel phoenixViewModel3 = phoenixActivity.phoenixViewModel;
            if (phoenixViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel3 = null;
            }
            phoenixViewModel3.setErrorCase(false);
            PhoenixViewModel phoenixViewModel4 = phoenixActivity.phoenixViewModel;
            if (phoenixViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            } else {
                phoenixViewModel2 = phoenixViewModel4;
            }
            phoenixViewModel2.getPhoenixContainerData().g6RGH0(false);
            net.one97.paytm.phoenix.core.web.N1vNRFSd n1vNRFSd = phoenixActivity.webViewHelper;
            if (n1vNRFSd != null) {
                n1vNRFSd.bsO5Vo(strSgXstV);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit eKMa02P(PhoenixActivity phoenixActivity, Event event) {
        ToastDetails toastDetails = (ToastDetails) event.getContentIfNotHandled();
        if (toastDetails != null) {
            Toast.makeText(phoenixActivity, toastDetails.getMessage(), toastDetails.getDuration()).show();
        }
        return Unit.INSTANCE;
    }

    public static final Unit eLTtT(PhoenixActivity phoenixActivity, Si.O5Z56VT6 o5z56vt6) {
        phoenixActivity.h8vFiYqL(o5z56vt6.eszJ2B0a(), o5z56vt6.aXYSYCVY());
        return Unit.INSTANCE;
    }

    public static final Unit eYV4OT(PhoenixActivity phoenixActivity, net.one97.paytm.phoenix.error.MY3jR mY3jR) {
        int iEszJ2B0a = mY3jR.eszJ2B0a();
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixActivity", "startErrorActivity observer: " + iEszJ2B0a);
        if (iEszJ2B0a != 0) {
            PhoenixViewModel phoenixViewModel = phoenixActivity.phoenixViewModel;
            PhoenixViewModel phoenixViewModel2 = null;
            if (phoenixViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel = null;
            }
            if (phoenixViewModel.shouldSkipErrorScreenPhoenixPop()) {
                PhoenixViewModel phoenixViewModel3 = phoenixActivity.phoenixViewModel;
                if (phoenixViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                } else {
                    phoenixViewModel2 = phoenixViewModel3;
                }
                Intrinsics.checkNotNull(mY3jR);
                phoenixViewModel2.sendSkipErrorScreenPhoenixPop(mY3jR);
                phoenixActivity.finish();
                return Unit.INSTANCE;
            }
            PhoenixViewModel phoenixViewModel4 = phoenixActivity.phoenixViewModel;
            if (phoenixViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel4 = null;
            }
            phoenixViewModel4.stopLoaderTimer();
            net.one97.paytm.phoenix.core.web.N1vNRFSd n1vNRFSd = phoenixActivity.webViewHelper;
            if (n1vNRFSd != null) {
                n1vNRFSd.d3penA(false);
            }
            Toolbar toolbar = phoenixActivity.toolbar;
            if (toolbar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                toolbar = null;
            }
            toolbar.setVisibility(8);
            phoenixActivity.ngYtJ1cC().fdmP9GD.vskcqLTQ.setVisibility(8);
            phoenixActivity.qxaeMne0(8);
            phoenixActivity.setRequestedOrientation(1);
            PhoenixViewModel phoenixViewModel5 = phoenixActivity.phoenixViewModel;
            if (phoenixViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel5 = null;
            }
            phoenixViewModel5.setErrorCase(true);
            PhoenixViewModel phoenixViewModel6 = phoenixActivity.phoenixViewModel;
            if (phoenixViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel6 = null;
            }
            phoenixViewModel6.errorScreenShowed();
            PhoenixViewModel phoenixViewModel7 = phoenixActivity.phoenixViewModel;
            if (phoenixViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel7 = null;
            }
            phoenixViewModel7.publishErrorScreenShownEvent(Integer.valueOf(iEszJ2B0a));
            PhoenixViewModel phoenixViewModel8 = phoenixActivity.phoenixViewModel;
            if (phoenixViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel8 = null;
            }
            Bundle bundleForError = phoenixViewModel8.getBundleForError(mY3jR);
            String str = phoenixActivity.activityTag;
            Xi.AAnYcst aAnYcst = Xi.AAnYcst.eszJ2B0a;
            ycaGN.eszJ2B0a(str, "PhoenixAppRepository.useComposeErrorScreen: " + aAnYcst.dUI84());
            if (aAnYcst.dUI84()) {
                ycaGN.eszJ2B0a(phoenixActivity.activityTag, "Compose Error screen");
                phoenixActivity.yx4qN1St();
                PhoenixViewModel phoenixViewModel9 = phoenixActivity.phoenixViewModel;
                if (phoenixViewModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                    phoenixViewModel9 = null;
                }
                PhoenixRetryModel errorRetryModel$phoenix_release = phoenixViewModel9.getErrorRetryModel$phoenix_release();
                PhoenixViewModel phoenixViewModel10 = phoenixActivity.phoenixViewModel;
                if (phoenixViewModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                    phoenixViewModel10 = null;
                }
                phoenixActivity.ngYtJ1cC().vo5p9AUA.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1406608249, true, new JQAVH(phoenixViewModel10.getComposeErrorDisplayContent(iEszJ2B0a), phoenixActivity, errorRetryModel$phoenix_release, iEszJ2B0a)));
            } else {
                ycaGN.eszJ2B0a(phoenixActivity.activityTag, "XML Error screen");
                phoenixActivity.bnJzqfq();
                phoenixActivity.getSupportFragmentManager().rtsRj().n84TFkA9(net.one97.paytm.phoenix.AXWzg4r.errorFragment, net.one97.paytm.phoenix.error.SFMiYa.INSTANCE.eszJ2B0a(bundleForError), "ErrorScreen").zPJpxWz();
            }
            PhoenixViewModel phoenixViewModel11 = phoenixActivity.phoenixViewModel;
            if (phoenixViewModel11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            } else {
                phoenixViewModel2 = phoenixViewModel11;
            }
            phoenixViewModel2.stopLoading();
        } else {
            ycaGN.eszJ2B0a("PhoenixActivity", "error code: " + iEszJ2B0a);
        }
        return Unit.INSTANCE;
    }

    public static final void eeNMl(PhoenixActivity phoenixActivity, View view) {
        phoenixActivity.ydWkWRd();
    }

    public static final Unit egPsQi(PhoenixActivity phoenixActivity, Event event) {
        SwitchMobileNetworkRequest switchMobileNetworkRequest = (SwitchMobileNetworkRequest) event.getContentIfNotHandled();
        if (switchMobileNetworkRequest != null) {
            phoenixActivity.lF33E(switchMobileNetworkRequest);
        }
        return Unit.INSTANCE;
    }

    public static final Unit gVPJ4(PhoenixActivity phoenixActivity, net.one97.paytm.phoenix.ui.AAnYcst aAnYcst) {
        Intrinsics.checkNotNull(aAnYcst);
        phoenixActivity.hmKWj3(aAnYcst);
        return Unit.INSTANCE;
    }

    public static final void gYrer6(PhoenixActivity phoenixActivity, AlwaysActiveBridgeResponse alwaysActiveBridgeResponse) {
        Intrinsics.checkNotNullParameter(alwaysActiveBridgeResponse, "alwaysActiveBridgeResponse");
        net.one97.paytm.phoenix.core.web.HicDZW hicDZW = phoenixActivity.phoenixScriptLoader;
        if (hicDZW != null) {
            hicDZW.dUI84(phoenixActivity.yfybksym().aXYSYCVY().eLbhX59K(alwaysActiveBridgeResponse.getH5Event(), alwaysActiveBridgeResponse.getResult()));
        }
    }

    public static final Pi.MY3jR hTBFqFPh(PhoenixActivity phoenixActivity) {
        PhoenixViewModel phoenixViewModel = phoenixActivity.phoenixViewModel;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        net.one97.paytm.phoenix.domainLayer.RFQ3AA8 phoenixContainerMediator$phoenix_release = phoenixViewModel.getPhoenixContainerMediator$phoenix_release();
        PhoenixViewModel phoenixViewModel2 = null;
        EventPubSubManager eventPubSubManagerRnrPz2FW = phoenixActivity.rnrPz2FW();
        Oi.AAnYcst aAnYcstUt8kMkOs = phoenixActivity.ut8kMkOs();
        Ni.MY3jR mY3jRYmaVJO = phoenixActivity.ymaVJO();
        PhoenixViewModel phoenixViewModel3 = phoenixActivity.phoenixViewModel;
        if (phoenixViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
        } else {
            phoenixViewModel2 = phoenixViewModel3;
        }
        return new Pi.MY3jR(phoenixContainerMediator$phoenix_release, eventPubSubManagerRnrPz2FW, aAnYcstUt8kMkOs, phoenixActivity, mY3jRYmaVJO, phoenixViewModel2.getPhoenixContainerAnalytics$phoenix_release());
    }

    public static final Unit iQdQxA(PhoenixActivity phoenixActivity, net.one97.paytm.phoenix.error.MY3jR mY3jR) {
        Intrinsics.checkNotNull(mY3jR);
        phoenixActivity.uwVTjyq(mY3jR);
        return Unit.INSTANCE;
    }

    public static final Unit ii763sXT(PhoenixActivity phoenixActivity, Integer num) {
        Intrinsics.checkNotNull(num);
        phoenixActivity.mOqPmzTu(num.intValue());
        return Unit.INSTANCE;
    }

    public static final void jbJcSKo(PhoenixActivity phoenixActivity) {
        Toolbar toolbar = phoenixActivity.toolbar;
        Toolbar toolbar2 = null;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar = null;
        }
        ViewParent parent = toolbar.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        Toolbar toolbar3 = phoenixActivity.toolbar;
        if (toolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar3 = null;
        }
        int iIndexOfChild = viewGroup.indexOfChild(toolbar3);
        Toolbar toolbar4 = phoenixActivity.toolbar;
        if (toolbar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar4 = null;
        }
        toolbar4.setVisibility(0);
        Toolbar toolbar5 = phoenixActivity.toolbar;
        if (toolbar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar5 = null;
        }
        if (Intrinsics.areEqual(toolbar5.getTag(), "PODS_TITLE")) {
            try {
                viewGroup.removeViewAt(iIndexOfChild + 1);
                Toolbar toolbar6 = phoenixActivity.toolbar;
                if (toolbar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                } else {
                    toolbar2 = toolbar6;
                }
                toolbar2.setTag("");
            } catch (Exception e10) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.oZ7qYn("PhoenixActivity", "removeViewAt/toolbar.tag failed", e10);
            }
        }
    }

    private final Ji.MY3jR k1LND7E1() {
        return (Ji.MY3jR) this.webViewLifecycle.getValue();
    }

    public static final Unit k5jtefQd(PhoenixActivity phoenixActivity, String str) {
        net.one97.paytm.phoenix.core.web.N1vNRFSd n1vNRFSd = phoenixActivity.webViewHelper;
        if (n1vNRFSd != null) {
            Intrinsics.checkNotNull(str);
            n1vNRFSd.bsO5Vo(str);
        }
        return Unit.INSTANCE;
    }

    public static final Unit kizXFy(PhoenixActivity phoenixActivity, String str) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(phoenixActivity), null, null, phoenixActivity.new HicDZW(null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit l67YuttP(PhoenixActivity phoenixActivity, DomainControlErrorData domainControlErrorData) {
        Intrinsics.checkNotNull(domainControlErrorData);
        phoenixActivity.aDOYv(domainControlErrorData);
        return Unit.INSTANCE;
    }

    public static final void lCjgB6Qn(PhoenixActivity phoenixActivity, View view) {
        Toolbar toolbar = phoenixActivity.toolbar;
        Toolbar toolbar2 = null;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar = null;
        }
        ViewParent parent = toolbar.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        Toolbar toolbar3 = phoenixActivity.toolbar;
        if (toolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar3 = null;
        }
        int iIndexOfChild = viewGroup.indexOfChild(toolbar3);
        Toolbar toolbar4 = phoenixActivity.toolbar;
        if (toolbar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar4 = null;
        }
        toolbar4.setVisibility(8);
        Toolbar toolbar5 = phoenixActivity.toolbar;
        if (toolbar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
        } else {
            toolbar2 = toolbar5;
        }
        toolbar2.setTag("PODS_TITLE");
        int i10 = iIndexOfChild + 1;
        if (viewGroup.getChildCount() > i10) {
            viewGroup.removeViewAt(i10);
        }
        viewGroup.addView(view, i10);
    }

    public static final void lJbmTkk(PhoenixActivity phoenixActivity) {
        phoenixActivity.oXxpXY();
    }

    private final Pi.MY3jR loUCr() {
        return (Pi.MY3jR) this.phoenixArchServiceProviderImpl.getValue();
    }

    public static final Ji.MY3jR mJ8rD82V() {
        return new Ji.MY3jR();
    }

    public static final void mr1fTNK(PhoenixActivity phoenixActivity, Uri uri) {
        PhoenixViewModel phoenixViewModel = null;
        if (uri == null) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhotoPicker", "No media selected");
            Ni.MY3jR mY3jRYmaVJO = phoenixActivity.ymaVJO();
            Oi.AAnYcst aAnYcstUt8kMkOs = phoenixActivity.ut8kMkOs();
            PhoenixViewModel phoenixViewModel2 = phoenixActivity.phoenixViewModel;
            if (phoenixViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            } else {
                phoenixViewModel = phoenixViewModel2;
            }
            mY3jRYmaVJO.ivfTYNl(12345, 0, null, aAnYcstUt8kMkOs, phoenixViewModel.getLastUsedPluginActionName(), phoenixActivity.hbAvDA5().rD35B(), (64 & 64) != 0 ? null : null);
            return;
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhotoPicker", "Selected URI: " + uri);
        phoenixActivity.ymaVJO().uYRSwDm(uri);
        Ni.MY3jR mY3jRYmaVJO2 = phoenixActivity.ymaVJO();
        Intent intent = new Intent();
        intent.setData(uri);
        Unit unit = Unit.INSTANCE;
        Oi.AAnYcst aAnYcstUt8kMkOs2 = phoenixActivity.ut8kMkOs();
        PhoenixViewModel phoenixViewModel3 = phoenixActivity.phoenixViewModel;
        if (phoenixViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
        } else {
            phoenixViewModel = phoenixViewModel3;
        }
        mY3jRYmaVJO2.ivfTYNl(12345, -1, intent, aAnYcstUt8kMkOs2, phoenixViewModel.getLastUsedPluginActionName(), phoenixActivity.hbAvDA5().rD35B(), (64 & 64) != 0 ? null : null);
    }

    public static final void nXpFZpm(PhoenixActivity phoenixActivity, Ref.ObjectRef objectRef, int i10) {
        if ((i10 & 4) == 0 && phoenixActivity.hbAvDA5().hFmLjv()) {
            new Handler().postDelayed((Runnable) objectRef.element, p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY);
        }
    }

    public static final Unit nZA6mbkU(PhoenixActivity phoenixActivity, Event event) {
        AlertDialogDetails alertDialogDetails = (AlertDialogDetails) event.getContentIfNotHandled();
        if (alertDialogDetails != null) {
            net.one97.paytm.phoenix.util.B7egvu.ivfTYNl(phoenixActivity, alertDialogDetails);
        }
        return Unit.INSTANCE;
    }

    public static final Unit ncaY0ovd(PhoenixActivity phoenixActivity, String str) {
        net.one97.paytm.phoenix.core.web.HicDZW hicDZW = phoenixActivity.phoenixScriptLoader;
        if (hicDZW != null) {
            hicDZW.rjljd6i(phoenixActivity.loUCr().aXYSYCVY());
        }
        return Unit.INSTANCE;
    }

    public static final void o5jRF(PhoenixActivity phoenixActivity, View view) {
        phoenixActivity.onBackPressed();
    }

    public static final Unit oTNo2(PhoenixActivity phoenixActivity, Boolean bool) {
        net.one97.paytm.phoenix.core.web.N1vNRFSd n1vNRFSd = phoenixActivity.webViewHelper;
        if (n1vNRFSd != null) {
            Intrinsics.checkNotNull(bool);
            n1vNRFSd.eTQUrp(bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static final Ni.MY3jR pShAnnp(PhoenixActivity phoenixActivity) {
        return new Ni.MY3jR(phoenixActivity);
    }

    public static /* synthetic */ void pWVfDNv(PhoenixActivity phoenixActivity, Integer num, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: changeBackButtonColor");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        phoenixActivity.aYNvW(num, z10);
    }

    public static final EventPubSubManager qCGxj() {
        return new EventPubSubManager();
    }

    public static final void r3XKhbvb(PhoenixActivity phoenixActivity, View view) {
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItemsAjI4U = phoenixActivity.hbAvDA5().ajI4U();
        if ((phoenixMiniAppDialogItemsAjI4U != null ? phoenixMiniAppDialogItemsAjI4U.getShortlable() : null) == null) {
            PhoenixMiniAppDialogItems phoenixMiniAppDialogItemsAjI4U2 = phoenixActivity.hbAvDA5().ajI4U();
            if ((phoenixMiniAppDialogItemsAjI4U2 != null ? phoenixMiniAppDialogItemsAjI4U2.getLongLable() : null) == null) {
                PhoenixMiniAppDialogItems phoenixMiniAppDialogItemsAjI4U3 = phoenixActivity.hbAvDA5().ajI4U();
                if ((phoenixMiniAppDialogItemsAjI4U3 != null ? phoenixMiniAppDialogItemsAjI4U3.getDeeplink() : null) == null) {
                    return;
                }
            }
        }
        phoenixActivity.oBgel();
    }

    public static final Unit rVUZ0kT(PhoenixActivity phoenixActivity, Boolean bool) {
        if (bool.booleanValue()) {
            phoenixActivity.jMuFaJ();
        } else {
            phoenixActivity.vxViW();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EventPubSubManager rnrPz2FW() {
        return (EventPubSubManager) this.pubSubManager.getValue();
    }

    public static final Unit sxFvHXY(PhoenixActivity phoenixActivity, Boolean bool) {
        if (bool.booleanValue()) {
            phoenixActivity.finish();
        } else {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixActivity", "finish activity is false: " + bool);
        }
        return Unit.INSTANCE;
    }

    public static final Unit ujRx4Hw0(PhoenixActivity phoenixActivity, Boolean bool) {
        if (!bool.booleanValue()) {
            if (net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.rjljd6i()) {
                phoenixActivity.njNibPNp();
            } else {
                Window window = phoenixActivity.getWindow();
                if (window != null) {
                    window.setFlags(RedirectTrail.MAX_SERIALIZED_LEN, RedirectTrail.MAX_SERIALIZED_LEN);
                }
            }
        }
        return Unit.INSTANCE;
    }

    private final Oi.AAnYcst ut8kMkOs() {
        return (Oi.AAnYcst) this.phoenixObservableHandler.getValue();
    }

    public static final Unit verQq(PhoenixActivity phoenixActivity, String str) {
        phoenixActivity.ymaVJO().oZ7qYn(phoenixActivity, str);
        return Unit.INSTANCE;
    }

    public static final Unit wfoNLtWI(PhoenixActivity phoenixActivity, BottomNavigationBarConfig bottomNavigationBarConfig) {
        phoenixActivity.getWindow().setNavigationBarColor(bottomNavigationBarConfig.getBottomBarColor());
        phoenixActivity.gqSXcI(bottomNavigationBarConfig.getLightBottomBar());
        phoenixActivity.pI1P8L2(bottomNavigationBarConfig.getLightBottomBar());
        return Unit.INSTANCE;
    }

    public static final Unit xdu68(PhoenixActivity phoenixActivity, UrlRedirectionData urlRedirectionData) {
        PhoenixViewModel phoenixViewModel = phoenixActivity.phoenixViewModel;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        phoenixActivity.hKDYFgjB(urlRedirectionData, PhoenixViewModel.getBundleForError$default(phoenixViewModel, null, 1, null));
        return Unit.INSTANCE;
    }

    public static final Unit y2LsG(PhoenixActivity phoenixActivity, Boolean bool) {
        phoenixActivity.finish();
        return Unit.INSTANCE;
    }

    public static final Ri.MY3jR ybuvckV(PhoenixActivity phoenixActivity) {
        PhoenixViewModel phoenixViewModel = phoenixActivity.phoenixViewModel;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        String containerTempPluginProviderKey = phoenixViewModel.getContainerTempPluginProviderKey();
        if (containerTempPluginProviderKey != null) {
            return new Ri.MY3jR(containerTempPluginProviderKey);
        }
        return null;
    }

    public static final Unit yhZm6(PhoenixActivity phoenixActivity, Event event) {
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("js bridge response", "js received in viewModel");
        String str = (String) event.getContentIfNotHandled();
        if (str != null) {
            ycaGN.eszJ2B0a("js bridge response", "js processed in viewModel");
            if (ysf3a8.N1vNRFSd.eszJ2B0a("WEB_MESSAGE_LISTENER") && phoenixActivity.loUCr().zPJpxWz() != null && Xi.AAnYcst.eszJ2B0a.oZ7qYn()) {
                ycaGN.eszJ2B0a("PhoenixListenerBridge", "WebMessageListener is supported while sending bridge response");
                ysf3a8.MY3jR mY3jRZPJpxWz = phoenixActivity.loUCr().zPJpxWz();
                if (mY3jRZPJpxWz != null) {
                    mY3jRZPJpxWz.eszJ2B0a(str);
                }
            } else {
                ycaGN.eszJ2B0a("PhoenixListenerBridge", "WebMessageListener is not supported while sending bridge response");
                net.one97.paytm.phoenix.core.web.HicDZW hicDZW = phoenixActivity.phoenixScriptLoader;
                if (hicDZW != null) {
                    hicDZW.dUI84(str);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final void yuVF0a(PhoenixActivity phoenixActivity, View view) {
        phoenixActivity.ydWkWRd();
    }

    public static final androidx.core.view.HTDmd zECWbFJ(PhoenixActivity phoenixActivity, View view, androidx.core.view.HTDmd insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Yi.O5Z56VT6.MY3jR mY3jRHbAvDA5 = phoenixActivity.hbAvDA5();
        int iELbhX59K = insets.jAM6dcNA(androidx.core.view.HTDmd.VI3TfJlk.eLbhX59K()) ? androidx.core.view.HTDmd.VI3TfJlk.eLbhX59K() : 0;
        int iOZ7qYn = androidx.core.view.HTDmd.VI3TfJlk.oZ7qYn();
        int iOsx7Pl0E = androidx.core.view.HTDmd.VI3TfJlk.osx7Pl0E();
        if (mY3jRHbAvDA5.pv6OM() || mY3jRHbAvDA5.pGHyP()) {
            iELbhX59K |= iOZ7qYn;
        } else {
            if (net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.rjljd6i()) {
                phoenixActivity.njNibPNp();
            } else {
                phoenixActivity.getWindow().setFlags(67108864, 67108864);
            }
            if (!mY3jRHbAvDA5.rCZ0V()) {
                iELbhX59K |= iOsx7Pl0E;
            }
        }
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = insets.osx7Pl0E(iELbhX59K);
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdOsx7Pl0E, "getInsets(...)");
        phoenixActivity.nimiGA(n1vNRFSdOsx7Pl0E.aXYSYCVY);
        phoenixActivity.ngYtJ1cC().xINpNt2d.setPadding(n1vNRFSdOsx7Pl0E.eszJ2B0a, n1vNRFSdOsx7Pl0E.aXYSYCVY, n1vNRFSdOsx7Pl0E.eLbhX59K, n1vNRFSdOsx7Pl0E.zDWsfFRp);
        return insets;
    }

    public static final Unit zHXKq7(PhoenixActivity phoenixActivity, WebPdfModel webPdfModel) {
        net.one97.paytm.phoenix.core.web.N1vNRFSd n1vNRFSd = phoenixActivity.webViewHelper;
        if (n1vNRFSd != null) {
            Intrinsics.checkNotNull(webPdfModel);
            n1vNRFSd.q1ORKN(webPdfModel);
        }
        return Unit.INSTANCE;
    }

    public static final Oi.AAnYcst zLvhw() {
        return new Oi.AAnYcst();
    }

    public final void aDOYv(DomainControlErrorData domainControlErrorData) {
        Intrinsics.checkNotNullParameter(domainControlErrorData, "domainControlErrorData");
        if (isFinishing()) {
            return;
        }
        EfnyevO efnyevOEszJ2B0a = EfnyevO.INSTANCE.eszJ2B0a(hbAvDA5().wtGiK9b(), hbAvDA5().eTQUrp(), hbAvDA5().fk0tr(), hbAvDA5().jdF33N(), domainControlErrorData.getUrl(), domainControlErrorData.isPushWindow(), domainControlErrorData.isUrlScheme());
        efnyevOEszJ2B0a.setCancelable(false);
        efnyevOEszJ2B0a.show(getSupportFragmentManager(), efnyevOEszJ2B0a.getTag());
    }

    public final void aI4k8(Integer titleBarColor) {
        Yi.O5Z56VT6.MY3jR mY3jRHbAvDA5 = hbAvDA5();
        if (titleBarColor != null) {
            try {
                int iIntValue = titleBarColor.intValue();
                Toolbar toolbar = this.toolbar;
                if (toolbar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                    toolbar = null;
                }
                toolbar.setBackgroundColor(iIntValue);
                if (mY3jRHbAvDA5.gA0EO()) {
                    ngYtJ1cC().fdmP9GD.vskcqLTQ.setBackgroundColor(iIntValue);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Exception e10) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("log_tag", String.valueOf(e10.getMessage()));
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    public final void aYNvW(Integer backButtonColor, boolean overrideCrossToBack) {
        if (backButtonColor != null) {
            try {
                int iIntValue = backButtonColor.intValue();
                if (overrideCrossToBack) {
                    ngYtJ1cC().fdmP9GD.gmzPK.setColorFilter(iIntValue, PorterDuff.Mode.SRC_IN);
                }
                Toolbar toolbar = this.toolbar;
                if (toolbar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                    toolbar = null;
                }
                Drawable navigationIcon = toolbar.getNavigationIcon();
                if (navigationIcon != null) {
                    navigationIcon.setColorFilter(iIntValue, PorterDuff.Mode.SRC_ATOP);
                }
            } catch (IllegalArgumentException e10) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("log_tag", String.valueOf(e10.getMessage()));
            }
        }
    }

    public final void addPodsToolBar(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.ui.UjGBKKw
            @Override // java.lang.Runnable
            public final void run() {
                PhoenixActivity.lCjgB6Qn(this.njNibPNp, view);
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void ag50RLn1(String setBackButton) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivity", "setBackButtonEnabled " + setBackButton);
        if (setBackButton != null) {
            switch (setBackButton.hashCode()) {
                case -1298848381:
                    if (setBackButton.equals("enable")) {
                        ActionBar supportActionBar = getSupportActionBar();
                        if (supportActionBar != null) {
                            supportActionBar.gA0EO(true);
                        }
                        hbAvDA5().jQ1un5PA(true);
                        break;
                    }
                    break;
                case 3202370:
                    if (setBackButton.equals("hide")) {
                        ActionBar supportActionBar2 = getSupportActionBar();
                        if (supportActionBar2 != null) {
                            supportActionBar2.sMxPLer(false);
                        }
                        ActionBar supportActionBar3 = getSupportActionBar();
                        if (supportActionBar3 != null) {
                            supportActionBar3.gA0EO(false);
                        }
                        hbAvDA5().jQ1un5PA(true);
                        break;
                    }
                    break;
                case 3529469:
                    if (setBackButton.equals("show")) {
                        ActionBar supportActionBar4 = getSupportActionBar();
                        if (supportActionBar4 != null) {
                            supportActionBar4.sMxPLer(true);
                        }
                        ActionBar supportActionBar5 = getSupportActionBar();
                        if (supportActionBar5 != null) {
                            supportActionBar5.gA0EO(true);
                        }
                        ActionBar supportActionBar6 = getSupportActionBar();
                        if (supportActionBar6 != null) {
                            supportActionBar6.wtGiK9b(net.one97.paytm.phoenix.O5Z56VT6.arrow_with_tail_left);
                        }
                        hbAvDA5().jQ1un5PA(true);
                    }
                    break;
                case 1671308008:
                    if (setBackButton.equals("disable")) {
                        ActionBar supportActionBar7 = getSupportActionBar();
                        if (supportActionBar7 != null) {
                            supportActionBar7.gA0EO(false);
                        }
                        hbAvDA5().jQ1un5PA(false);
                        break;
                    }
                    break;
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(newBase);
        ssvz6b3.MY3jR.eszJ2B0a(this);
        ssvz6b3.MY3jR.aXYSYCVY(this);
    }

    /* JADX INFO: renamed from: b2Rm3GCi, reason: from getter */
    public final boolean getIsDarkModeHandled() {
        return this.isDarkModeHandled;
    }

    public final void b4SuACK() {
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        PhoenixViewModel phoenixViewModel2 = null;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        PhoenixLaunchAnalytics phoenixLaunchAnalytics = phoenixViewModel.getPhoenixLaunchAnalytics();
        PhoenixWebView phoenixWebView = ngYtJ1cC().pz7TsV;
        PhoenixViewModel phoenixViewModel3 = this.phoenixViewModel;
        if (phoenixViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
        } else {
            phoenixViewModel2 = phoenixViewModel3;
        }
        net.one97.paytm.phoenix.core.web.N1vNRFSd n1vNRFSd = new net.one97.paytm.phoenix.core.web.N1vNRFSd(phoenixLaunchAnalytics, phoenixWebView, phoenixViewModel2.getPhoenixContainerMediator$phoenix_release(), k1LND7E1(), loUCr(), null, 32, null);
        this.webViewHelper = n1vNRFSd;
        a3NdtE().getLifecycle().eszJ2B0a(n1vNRFSd);
        n1vNRFSd.oyaOvpOs();
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAppUtilityProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixAppUtilityProvider != null) {
            phoenixAppUtilityProvider.setWebViewDebuggableConfig();
        }
        String strSgXstV = hbAvDA5().sgXstV();
        if (strSgXstV == null || StringsKt.isBlank(strSgXstV)) {
            return;
        }
        zqnm7T(strSgXstV);
    }

    @Override // Ji.MY3jR.InterfaceC0095MY3jR
    public void baCZg(int progress, boolean isFirst) {
        ProgressBar progressBar = this.progressBar;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBar = null;
        }
        progressBar.setProgress(progress);
    }

    public final boolean bbm3Ae8Q(EventPubSubManager eventPubSubManager) {
        return eventPubSubManager != null && eventPubSubManager.c1pvtY("paytmRevokeConsent");
    }

    public final void bdisc7a() {
        this.loadingView = new C7hy1o();
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        PhoenixViewModel phoenixViewModel2 = null;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        phoenixViewModel.getLoadingState().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.QChIE25g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.gVPJ4(this.njNibPNp, (AAnYcst) obj);
            }
        }));
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("LOADER", "setUpLoadingView showLoading and custom object: " + hbAvDA5().u4hrVG5i());
        PhoenixViewModel phoenixViewModel3 = this.phoenixViewModel;
        if (phoenixViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel3 = null;
        }
        phoenixViewModel3.startLoaderOnContainerLaunch(this);
        if (this.loadingView != null) {
            Ji.MY3jR mY3jRK1LND7E1 = k1LND7E1();
            PhoenixViewModel phoenixViewModel4 = this.phoenixViewModel;
            if (phoenixViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            } else {
                phoenixViewModel2 = phoenixViewModel4;
            }
            mY3jRK1LND7E1.osx7Pl0E(phoenixViewModel2.getPhoenixLoadingUseCase());
        }
    }

    public final void bglEEIR() {
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        phoenixViewModel.setUpTitleBar();
    }

    public final void bnJzqfq() {
        ngYtJ1cC().vo5p9AUA.setContent(MY3jR.eszJ2B0a.eszJ2B0a());
        ngYtJ1cC().vo5p9AUA.setVisibility(8);
        ngYtJ1cC().gmzPK.setVisibility(0);
    }

    public final void cVesuPTl() {
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        if (phoenixCommonUtils.cn2fu()) {
            phoenixCommonUtils.nZaGFW(false);
            aedbszp.MY3jR.aXYSYCVY(this).zDWsfFRp(new Intent("PHOENIX_EXIT_SESSION_INTENT"));
        }
        aedbszp.MY3jR.aXYSYCVY(this).eLbhX59K(this.listener, new IntentFilter("PHOENIX_EXIT_SESSION_INTENT"));
    }

    @Override // Oi.MY3jR
    public void cYUiV(String[] permissions, int requestCode) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        requestPermissions(permissions, requestCode);
    }

    public final void dxmdhl6() {
        yCg4C59z();
        ngYtJ1cC().vo5p9AUA.setContent(MY3jR.eszJ2B0a.aXYSYCVY());
        ngYtJ1cC().gmzPK.setVisibility(8);
        ngYtJ1cC().vo5p9AUA.setVisibility(8);
    }

    @Override // Ji.MY3jR.InterfaceC0095MY3jR
    public void egwiL(boolean isFirstPage) {
        net.one97.paytm.phoenix.core.web.N1vNRFSd n1vNRFSd;
        Integer numJAM6dcNA;
        ProgressBar progressBar = this.progressBar;
        PhoenixViewModel phoenixViewModel = null;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBar = null;
        }
        progressBar.setVisibility(8);
        ngYtJ1cC().fdmP9GD.vskcqLTQ.setVisibility(8);
        if (isFirstPage || hbAvDA5().pwNLHN6() || hbAvDA5().h50zL1N() || (n1vNRFSd = this.webViewHelper) == null || (numJAM6dcNA = n1vNRFSd.jAM6dcNA()) == null || numJAM6dcNA.intValue() != 8) {
            return;
        }
        PhoenixViewModel phoenixViewModel2 = this.phoenixViewModel;
        if (phoenixViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
        } else {
            phoenixViewModel = phoenixViewModel2;
        }
        phoenixViewModel.stopLoading();
        net.one97.paytm.phoenix.core.web.N1vNRFSd n1vNRFSd2 = this.webViewHelper;
        if (n1vNRFSd2 != null) {
            n1vNRFSd2.d3penA(true);
        }
    }

    public final boolean ekiPo() {
        Bundle extras;
        Bundle bundle;
        Bundle extras2;
        Bundle bundle2;
        Bundle extras3;
        Bundle extras4;
        Xi.AAnYcst aAnYcst = Xi.AAnYcst.eszJ2B0a;
        if (!aAnYcst.aXYSYCVY()) {
            return false;
        }
        Intent intent = getIntent();
        if (intent != null && (extras3 = intent.getExtras()) != null && extras3.containsKey(OAuthDataProviderImpl.IS_DARK_MODE)) {
            Intent intent2 = getIntent();
            return (intent2 == null || (extras4 = intent2.getExtras()) == null) ? aAnYcst.eLbhX59K() : extras4.getBoolean(OAuthDataProviderImpl.IS_DARK_MODE);
        }
        Intent intent3 = getIntent();
        if (intent3 != null && (extras = intent3.getExtras()) != null && (bundle = extras.getBundle("sParams")) != null && bundle.containsKey(OAuthDataProviderImpl.IS_DARK_MODE)) {
            Intent intent4 = getIntent();
            return (intent4 == null || (extras2 = intent4.getExtras()) == null || (bundle2 = extras2.getBundle("sParams")) == null) ? aAnYcst.eLbhX59K() : bundle2.getBoolean(OAuthDataProviderImpl.IS_DARK_MODE);
        }
        Intent intent5 = getIntent();
        if (intent5 == null || intent5.getIntExtra(SprintAnalyticsParams.ERROR_TYPE, 0) != 0) {
            return true;
        }
        return aAnYcst.eLbhX59K();
    }

    public final void fHcjTPEy() {
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        PhoenixUiConfig.Companion companion = PhoenixUiConfig.INSTANCE;
        ConstraintLayout root = ngYtJ1cC().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        phoenixViewModel.setPhoenixUiConfig(companion.addPhoenixUiConfig(root));
    }

    public final TextView fNlKEW8() {
        TextView textView = this.title;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("title");
        return null;
    }

    public final void fXhhr6w(Integer color) {
        if (color != null) {
            ngYtJ1cC().fdmP9GD.vskcqLTQ.setBackgroundColor(color.intValue());
        }
    }

    public final void fl0uGCpi(int requestCode, String actionName) {
        ymaVJO().zDWsfFRp().put(Integer.valueOf(requestCode), actionName);
    }

    public final void gPR8wSDL() {
        net.one97.paytm.phoenix.core.web.N1vNRFSd n1vNRFSd;
        String strSgXstV = hbAvDA5().sgXstV();
        if (strSgXstV == null || (n1vNRFSd = this.webViewHelper) == null) {
            return;
        }
        n1vNRFSd.bsO5Vo(strSgXstV);
    }

    public final void gQPRgpV(boolean showMenuButton) {
        if (showMenuButton) {
            ngYtJ1cC().fdmP9GD.zYD7SXW6.setVisibility(0);
        } else {
            ngYtJ1cC().fdmP9GD.zYD7SXW6.setVisibility(8);
        }
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        AssetManager assets = getResources().getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        return assets;
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NONE;
    }

    public final void gqSXcI(boolean isLight) {
        new PxxW8Q1(getWindow(), getWindow().getDecorView()).zDWsfFRp(isLight);
    }

    public final void h0P4LE(String errorCode) {
        if (!StringsKt.equals(errorCode, "ER_4501", true)) {
            Toast.makeText(this, getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_logout_error), 1).show();
            return;
        }
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAppUtilityProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixAppUtilityProvider != null) {
            phoenixAppUtilityProvider.showSessionTimeOutPopup(this);
        }
    }

    public final void h8vFiYqL(String clientId, Si.AAnYcst merchantLogoutHelper) {
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixRevokeConsentProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixRevokeConsentProvider phoenixRevokeConsentProvider = (PhoenixRevokeConsentProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixRevokeConsentProvider == null) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.activityTag, "getConsentDataForMerchant: revokeConsentProvider is null");
        } else {
            phoenixRevokeConsentProvider.checkConsentStatus(clientId, this, new XbU7b(merchantLogoutHelper, phoenixRevokeConsentProvider, clientId));
        }
    }

    public final void hKDYFgjB(UrlRedirectionData urlRedirectionDataobj, Bundle errorDataBundle) {
        Intrinsics.checkNotNullParameter(errorDataBundle, "errorDataBundle");
        setRequestedOrientation(1);
        androidx.lifecycle.IMpOqqn.eszJ2B0a(this).eLbhX59K(new Lx1jI(urlRedirectionDataobj, errorDataBundle, null));
    }

    public final void hYBrF() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", SDKConstants.FALSE);
        PhoenixManager.sendErrorOnSubscribeEvent("paytmRevokeConsent", jSONObject, this, true);
    }

    public final Yi.O5Z56VT6.MY3jR hbAvDA5() {
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        return phoenixViewModel.getPhoenixContainerData();
    }

    public final void hjl7J(Integer textColor) {
        Yi.O5Z56VT6.MY3jR mY3jRHbAvDA5 = hbAvDA5();
        if (textColor != null) {
            try {
                int iIntValue = textColor.intValue();
                fNlKEW8().setTextColor(iIntValue);
                if (mY3jRHbAvDA5.gA0EO()) {
                    Li.AXWzg4r aXWzg4r = ngYtJ1cC().fdmP9GD;
                    AppCompatImageView appCompatImageView = aXWzg4r.gmzPK;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    appCompatImageView.setColorFilter(iIntValue, mode);
                    aXWzg4r.zYD7SXW6.setColorFilter(iIntValue, mode);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                Si.MY3jR.mK94T(this, String.valueOf(th2.getMessage()));
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    public final void hmKWj3(net.one97.paytm.phoenix.ui.AAnYcst loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        if (loadingState instanceof net.one97.paytm.phoenix.ui.AAnYcst.MY3jR) {
            PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
            if (phoenixViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel = null;
            }
            phoenixViewModel.startErrorScreenActivity(((net.one97.paytm.phoenix.ui.AAnYcst.MY3jR) loadingState).eszJ2B0a());
            return;
        }
        if (loadingState instanceof net.one97.paytm.phoenix.ui.AAnYcst.C1840AAnYcst) {
            C7hy1o c7hy1o = this.loadingView;
            if (c7hy1o != null) {
                LayoutInflater layoutInflater = getLayoutInflater();
                Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
                Context contextCa3iT = ca3iT();
                RelativeLayout ph5LoaderLayout = ngYtJ1cC().zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(ph5LoaderLayout, "ph5LoaderLayout");
                c7hy1o.q1ORKN(layoutInflater, contextCa3iT, ph5LoaderLayout, ((net.one97.paytm.phoenix.ui.AAnYcst.C1840AAnYcst) loadingState).eszJ2B0a());
                return;
            }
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
            net.one97.paytm.phoenix.ui.AAnYcst.LNd998w lNd998w = (net.one97.paytm.phoenix.ui.AAnYcst.LNd998w) loadingState;
            c7hy1o3.uYRSwDm(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), lNd998w.eszJ2B0a(), lNd998w.eLbhX59K(), lNd998w.aXYSYCVY());
        }
    }

    @Override // Oi.MY3jR
    public by9d0b1.AAnYcst iQPti(boolean isMultipleSelect) {
        return isMultipleSelect ? this.multiplePhotoPicker : this.singlePhotoPicker;
    }

    public final void idA9qq() {
        fHcjTPEy();
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        ProgressBar progressBar = null;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        phoenixViewModel.getPhoenixContainerMediator$phoenix_release().d3penA(new BottomNavigationBarConfig(Yc.XbU7b.eszJ2B0a.eszJ2B0a(this, net.one97.paytm.phoenix.VI3TfJlk.surface1, Color.parseColor("#FFFFFF")), !Uc.AAnYcst.osx7Pl0E(this)));
        tGEOvI2();
        if (hbAvDA5().sgCXktTD()) {
            ProgressBar progressBar2 = this.progressBar;
            if (progressBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            } else {
                progressBar = progressBar2;
            }
            progressBar.setVisibility(0);
        }
        String strQCP0O = hbAvDA5().qCP0O();
        if (strQCP0O != null) {
            z8FYmQ(strQCP0O);
        }
        PhoenixCommonUtils.eszJ2B0a.pGHyP(this);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, net.one97.paytm.phoenix.ui.QLaNltKD] */
    public final void jMuFaJ() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new Runnable() { // from class: net.one97.paytm.phoenix.ui.QLaNltKD
            @Override // java.lang.Runnable
            public final void run() {
                PhoenixActivity.lJbmTkk(this.njNibPNp);
            }
        };
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: net.one97.paytm.phoenix.ui.YcaGN
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i10) {
                PhoenixActivity.nXpFZpm(this.eszJ2B0a, objectRef, i10);
            }
        });
    }

    @Override // Oi.MY3jR
    public net.one97.paytm.phoenix.fragmented.Db8eU7XV jZtQfzH() {
        return null;
    }

    public final void jm5yZfKh(String errorCode) {
        if (!StringsKt.equals(errorCode, "ER_4501", true)) {
            Toast.makeText(this, getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_logout_error), 1).show();
            return;
        }
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAppUtilityProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixAppUtilityProvider != null) {
            phoenixAppUtilityProvider.showSessionTimeOutPopup(this);
        }
    }

    public final Object jpIDt() {
        List<String> listSplit;
        try {
            Result.Companion companion = Result.INSTANCE;
            String str = "https://" + new URL(mEx3H().getUrl()).getHost();
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            String cookie = cookieManager.getCookie(str);
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.activityTag, "cookieString: " + cookie);
            if (!TextUtils.isEmpty(cookie)) {
                String[] strArr = (cookie == null || (listSplit = new Regex(";").split(cookie, 0)) == null) ? null : (String[]) listSplit.toArray(new String[0]);
                if (strArr != null) {
                    int length = strArr.length;
                    for (int i10 = 0; i10 < length; i10++) {
                        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.activityTag, "cookie parts: " + strArr[i10]);
                        String str2 = ((String[]) new Regex(p497q7.SFMiYa.EQUAL_TO).split(strArr[i10], 0).toArray(new String[0]))[0];
                        int length2 = str2.length() - 1;
                        int i11 = 0;
                        boolean z10 = false;
                        while (i11 <= length2) {
                            boolean z11 = Intrinsics.compare((int) str2.charAt(!z10 ? i11 : length2), 32) <= 0;
                            if (z10) {
                                if (!z11) {
                                    break;
                                }
                                length2--;
                            } else if (z11) {
                                i11++;
                            } else {
                                z10 = true;
                            }
                        }
                        cookieManager.setCookie(str, str2.subSequence(i11, length2 + 1).toString() + "=; Expires=Wed, 31 Dec 2020 23:59:59 GMT");
                    }
                }
            }
            return Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void k3ZBqHt3(String orientation) {
        if (orientation != null) {
            int iHashCode = orientation.hashCode();
            if (iHashCode == 3005871) {
                if (orientation.equals("auto")) {
                    setRequestedOrientation(10);
                }
            } else if (iHashCode == 729267099) {
                if (orientation.equals("portrait")) {
                    setRequestedOrientation(1);
                }
            } else if (iHashCode == 1430647483 && orientation.equals("landscape")) {
                setRequestedOrientation(0);
            }
        }
    }

    public final void l9JoL(Boolean overrideCrossToBack) {
        if (!Intrinsics.areEqual(overrideCrossToBack, Boolean.TRUE)) {
            ngYtJ1cC().fdmP9GD.gmzPK.setImageResource(net.one97.paytm.phoenix.O5Z56VT6.ic_group_new);
            return;
        }
        AppCompatImageView appCompatImageView = ngYtJ1cC().fdmP9GD.gmzPK;
        appCompatImageView.setImageResource(0);
        appCompatImageView.setImageResource(net.one97.paytm.phoenix.O5Z56VT6.ic_back_titlebar);
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.O0DWnU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhoenixActivity.o5jRF(this.njNibPNp, view);
            }
        });
        Intrinsics.checkNotNull(appCompatImageView);
    }

    public final void lF33E(SwitchMobileNetworkRequest switchRequest) {
        Intrinsics.checkNotNullParameter(switchRequest, "switchRequest");
        Function1<Boolean, Unit> onResult = switchRequest.getOnResult();
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        int cellularNetworkAcquireTimeoutMs = phoenixViewModel.getCellularNetworkAcquireTimeoutMs();
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        NetworkBindingFunc func = switchRequest.getFunc();
        int i10 = Build.VERSION.SDK_INT;
        ycaGN.eszJ2B0a("NwCellSw", "[legacyBind] Activity handleSwitchMobileNetworkRequest func=" + func + " timeoutMs=" + cellularNetworkAcquireTimeoutMs + " sdk=" + i10);
        Object systemService = getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null) {
            ycaGN.dUI84("NwCellSw", "[legacyBind] Activity ConnectivityManager null");
            onResult.invoke(Boolean.FALSE);
            return;
        }
        try {
            int i11 = LNd998w.eszJ2B0a[switchRequest.getFunc().ordinal()];
            try {
                if (i11 == 1) {
                    connectivityManager.bindProcessToNetwork(null);
                    ConnectivityManager.NetworkCallback networkCallback = this.mobileNetworkCallback;
                    if (networkCallback != null) {
                        connectivityManager.unregisterNetworkCallback(networkCallback);
                    }
                    this.mobileNetworkCallback = null;
                    ycaGN.eszJ2B0a("NwCellSw", "[legacyBind] Activity CLEAR bindProcessToNetwork(null) done");
                    ycaGN.eszJ2B0a(this.activityTag, "handleSwitchMobileNetworkRequest: cleared binding");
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
                W7Cnq5 w7Cnq5 = new W7Cnq5(connectivityManager, jElapsedRealtime, this, onResult);
                this.mobileNetworkCallback = w7Cnq5;
                if (i10 < 30) {
                    ycaGN.eszJ2B0a("NwCellSw", "[legacyBind] Activity requestNetwork without CM timeout (API<30)");
                    connectivityManager.requestNetwork(networkRequestBuild, w7Cnq5);
                    return;
                }
                ycaGN.eszJ2B0a("NwCellSw", "[legacyBind] Activity requestNetwork timeoutMs=" + cellularNetworkAcquireTimeoutMs);
                connectivityManager.requestNetwork(networkRequestBuild, w7Cnq5, cellularNetworkAcquireTimeoutMs);
                return;
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
        }
        net.one97.paytm.phoenix.util.YcaGN ycaGN2 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN2.eLbhX59K("NwCellSw", "[legacyBind] Activity failed func=" + switchRequest.getFunc(), e);
        ycaGN2.eLbhX59K(this.activityTag, "handleSwitchMobileNetworkRequest failed: func=" + switchRequest.getFunc(), e);
        onResult.invoke(Boolean.FALSE);
    }

    public final void m4NIP(String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Li.JmXmcSi jmXmcSi = ngYtJ1cC().vskcqLTQ;
        jmXmcSi.vskcqLTQ.setVisibility(8);
        jmXmcSi.xINpNt2d.setVisibility(0);
        Resources resources = getResources();
        int dimensionPixelSize = resources != null ? resources.getDimensionPixelSize(net.one97.paytm.phoenix.NUIvmoc.dimen_48dp) : 0;
        Resources resources2 = getResources();
        int dimensionPixelSize2 = resources2 != null ? resources2.getDimensionPixelSize(net.one97.paytm.phoenix.NUIvmoc.dimen_48dp) : 0;
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        AppCompatImageView verticalIvToolbarLogo = ngYtJ1cC().vskcqLTQ.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(verticalIvToolbarLogo, "verticalIvToolbarLogo");
        phoenixViewModel.setTitleBarImageViaProvider(dimensionPixelSize, dimensionPixelSize2, imageUrl, verticalIvToolbarLogo);
    }

    public final void mCGnzV2j() {
        PhoenixWebView phoenixWebView = ngYtJ1cC().pz7TsV;
        Intrinsics.checkNotNullExpressionValue(phoenixWebView, "phoenixWebView");
        this.phoenixScriptLoader = new net.one97.paytm.phoenix.core.web.HicDZW(phoenixWebView, loUCr().dUI84(), this, null, 8, null);
    }

    public final PhoenixWebView mEx3H() {
        PhoenixWebView phoenixWebView = ngYtJ1cC().pz7TsV;
        Intrinsics.checkNotNullExpressionValue(phoenixWebView, "phoenixWebView");
        return phoenixWebView;
    }

    public final void mOqPmzTu(int color) {
        if (net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.rjljd6i()) {
            kbvYIwF(color);
            return;
        }
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(color);
        }
    }

    @Override // Ji.MY3jR.InterfaceC0095MY3jR
    public void mVdmkF(boolean isFirstPage) {
        if (hbAvDA5().sgCXktTD()) {
            ProgressBar progressBar = this.progressBar;
            if (progressBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                progressBar = null;
            }
            progressBar.setVisibility(0);
        }
    }

    public final Li.VVpVRy ngYtJ1cC() {
        Li.VVpVRy vVpVRy = this.phoenixActivityBinding;
        if (vVpVRy != null) {
            return vVpVRy;
        }
        Intrinsics.throwUninitializedPropertyAccessException("phoenixActivityBinding");
        return null;
    }

    public final void nixfT0() {
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        PhoenixViewModel phoenixViewModel2 = null;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        a3NdtE().getLifecycle().eszJ2B0a(phoenixViewModel.getPhoenixContainerAnalytics$phoenix_release());
        Ri.MY3jR mY3jRCatQJwg = catQJwg();
        if (mY3jRCatQJwg != null) {
            a3NdtE().getLifecycle().eszJ2B0a(mY3jRCatQJwg);
        }
        getLifecycle().eszJ2B0a(rnrPz2FW());
        k1LND7E1().osx7Pl0E(this);
        Ji.MY3jR mY3jRK1LND7E1 = k1LND7E1();
        PhoenixViewModel phoenixViewModel3 = this.phoenixViewModel;
        if (phoenixViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel3 = null;
        }
        mY3jRK1LND7E1.osx7Pl0E(phoenixViewModel3.getPhoenixContainerAnalytics$phoenix_release());
        androidx.lifecycle.VI3TfJlk lifecycle = getLifecycle();
        PhoenixViewModel phoenixViewModel4 = this.phoenixViewModel;
        if (phoenixViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
        } else {
            phoenixViewModel2 = phoenixViewModel4;
        }
        lifecycle.eszJ2B0a(phoenixViewModel2.getPhoenixLoadingUseCase());
    }

    public final void oBgel() {
        ArrayList arrayList = new ArrayList();
        String string = getResources().getString(net.one97.paytm.phoenix.XR9Xco.invite_friends);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        PhoenixMenuDialogItems phoenixMenuDialogItems = new PhoenixMenuDialogItems(1, "", string);
        String string2 = getResources().getString(net.one97.paytm.phoenix.XR9Xco.add_to_homescreen);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        PhoenixMenuDialogItems phoenixMenuDialogItems2 = new PhoenixMenuDialogItems(2, "", string2);
        String string3 = getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_logout);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        PhoenixMenuDialogItems phoenixMenuDialogItems3 = new PhoenixMenuDialogItems(3, "", string3);
        arrayList.add(phoenixMenuDialogItems);
        if (Build.VERSION.SDK_INT >= 25) {
            arrayList.add(phoenixMenuDialogItems2);
        }
        if (StringsKt.equals(hbAvDA5().jdF33N(), "EXTERNAL_TRANSACTIONAL", true)) {
            arrayList.add(phoenixMenuDialogItems3);
        }
        if (arrayList.size() <= 0 || hbAvDA5().ajI4U() == null) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.activityTag, "menu dialog items list size is 0");
            return;
        }
        net.one97.paytm.phoenix.MenuDialog.HicDZW.Companion mY3jR = net.one97.paytm.phoenix.MenuDialog.HicDZW.INSTANCE;
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItemsAjI4U = hbAvDA5().ajI4U();
        Intrinsics.checkNotNull(phoenixMiniAppDialogItemsAjI4U);
        net.one97.paytm.phoenix.MenuDialog.HicDZW hicDZWEszJ2B0a = mY3jR.eszJ2B0a(phoenixMiniAppDialogItemsAjI4U, arrayList);
        this.menuDialogFragment = hicDZWEszJ2B0a;
        if (hicDZWEszJ2B0a != null) {
            hicDZWEszJ2B0a.nZA6mbkU(rnrPz2FW());
        }
        net.one97.paytm.phoenix.MenuDialog.HicDZW hicDZW = this.menuDialogFragment;
        if (hicDZW != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            net.one97.paytm.phoenix.MenuDialog.HicDZW hicDZW2 = this.menuDialogFragment;
            hicDZW.show(supportFragmentManager, hicDZW2 != null ? hicDZW2.getTag() : null);
        }
    }

    public final void oUtADv(Li.VVpVRy vVpVRy) {
        Intrinsics.checkNotNullParameter(vVpVRy, "<set-?>");
        this.phoenixActivityBinding = vVpVRy;
    }

    public final void oXeC8(Integer statusBarColor, Integer statusBarStyle) {
        try {
            Window window = getWindow();
            if (window != null) {
                window.addFlags(Integer.MIN_VALUE);
            }
            boolean z10 = true;
            if (statusBarColor == null) {
                Window window2 = getWindow();
                if (window2 != null) {
                    window2.clearFlags(67108864);
                }
                PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
                mOqPmzTu(Color.parseColor(phoenixCommonUtils.oyaOvpOs(this, net.one97.paytm.phoenix.VI3TfJlk.surface1, "#FFFFFF")));
                if (phoenixCommonUtils.fk0tr(this, net.one97.paytm.phoenix.VI3TfJlk.statusBarStyle, 0) != 0) {
                    z10 = false;
                }
                pI1P8L2(z10);
                return;
            }
            if (!hbAvDA5().tV9jQB5() || hbAvDA5().oG3PNj()) {
                mOqPmzTu(statusBarColor.intValue());
            }
            if (statusBarStyle != null) {
                if (statusBarStyle.intValue() != 0) {
                    z10 = false;
                }
                pI1P8L2(z10);
            }
        } catch (IllegalArgumentException e10) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("log_tag", String.valueOf(e10.getMessage()));
        }
    }

    public final void oXxpXY() {
        if (hbAvDA5().hFmLjv()) {
            getWindow().getDecorView().setSystemUiVisibility(3846);
        }
    }

    public final void oc8Tbfa() {
        qg4zObi();
        if (hbAvDA5().zgyCN88q()) {
            getWindow().setFlags(8192, 8192);
        }
    }

    public final void odQfI1(boolean showStatusBar) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.activityTag, "showStatusBar: " + showStatusBar);
        if (showStatusBar) {
            return;
        }
        getWindow().setFlags(RedirectTrail.MAX_SERIALIZED_LEN, RedirectTrail.MAX_SERIALIZED_LEN);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.activityTag, "PhoenixActivity onActivityResult requestCode: " + requestCode + " resultCode: " + resultCode + " data: " + data);
        super.onActivityResult(requestCode, resultCode, data);
        Ni.MY3jR mY3jRYmaVJO = ymaVJO();
        Oi.AAnYcst aAnYcstUt8kMkOs = ut8kMkOs();
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        mY3jRYmaVJO.ivfTYNl(requestCode, resultCode, data, aAnYcstUt8kMkOs, phoenixViewModel.getLastUsedPluginActionName(), hbAvDA5().rD35B(), (64 & 64) != 0 ? null : null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixActivity", "onBackPressed ");
        if (isFinishing()) {
            return;
        }
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        Bundle bundleForError$default = PhoenixViewModel.getBundleForError$default(phoenixViewModel, null, 1, null);
        net.one97.paytm.phoenix.plugin.W7Cnq5 w7Cnq5PXVfQS = hbAvDA5().pXVfQS();
        if (ut8kMkOs().ivfTYNl().countObservers() > 0 && bundleForError$default.getInt(SprintAnalyticsParams.ERROR_TYPE) == 0) {
            ut8kMkOs().ivfTYNl().aXYSYCVY("");
            return;
        }
        if (Intrinsics.areEqual(hbAvDA5().z3luKc(), "pop")) {
            finish();
        }
        if (hbAvDA5().oZuW0()) {
            if ((w7Cnq5PXVfQS != null ? w7Cnq5PXVfQS.eszJ2B0a() : null) != null) {
                H5Event h5Event = new H5Event(null, null, null, w7Cnq5PXVfQS.eszJ2B0a(), w7Cnq5PXVfQS.aXYSYCVY(), 7, null);
                h5Event.setActivity(this);
                yfybksym().aXYSYCVY().ivfTYNl(h5Event, new JSONObject());
            } else if (!mEx3H().canGoBack()) {
                super.onBackPressed();
            } else if (bundleForError$default.getInt(SprintAnalyticsParams.ERROR_TYPE) != 0) {
                super.onBackPressed();
            } else {
                ngYtJ1cC().pz7TsV.goBack();
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        phoenixCommonUtils.oZ7qYn("PhoenixActivity.onCreate", SearchTransactionHistory.SEARCH_REQUEST_CODE);
        boolean zEkiPo = ekiPo();
        if (!this.isDarkModeHandled) {
            setTheme(phoenixCommonUtils.m7KrVcu(zEkiPo));
            this.isDarkModeHandled = true;
        }
        PhoenixViewModel phoenixViewModel = null;
        androidx.activity.NUIvmoc.eLbhX59K(this, null, null, 3, null);
        super.onCreate(savedInstanceState);
        PhoenixFirebaseTracingProvider phoenixFirebaseTracingProviderQH1ZRC = qH1ZRC();
        if (phoenixFirebaseTracingProviderQH1ZRC != null) {
            phoenixFirebaseTracingProviderQH1ZRC.startPhoenixActivityOnCreateTrace();
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.activityTag, "onCreate PhoenixActivity called");
        phoenixCommonUtils.oZ7qYn("PhoenixActivity.setContentView", 9003);
        oUtADv(Li.VVpVRy.eLbhX59K(getLayoutInflater()));
        ConstraintLayout root = ngYtJ1cC().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        phoenixCommonUtils.rJCQt16("PhoenixActivity.setContentView", 9003);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            rezJjFJo();
            return;
        }
        PhoenixViewModel phoenixViewModel2 = (PhoenixViewModel) new androidx.lifecycle.KpPYc30(this, new PhoenixContainerViewModelFactory(extras, ContainerType.FULL_SCREEN)).eszJ2B0a(PhoenixViewModel.class);
        this.phoenixViewModel = phoenixViewModel2;
        if (phoenixViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel2 = null;
        }
        phoenixViewModel2.getPhoenixLaunchAnalytics().jNLC3lHE(Boolean.valueOf(hbAvDA5().gA0EO()));
        PhoenixViewModel phoenixViewModel3 = this.phoenixViewModel;
        if (phoenixViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel3 = null;
        }
        phoenixViewModel3.getPhoenixLaunchAnalytics().akPTh9t(zEkiPo);
        PhoenixViewModel phoenixViewModel4 = this.phoenixViewModel;
        if (phoenixViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel4 = null;
        }
        phoenixViewModel4.getPhoenixLaunchAnalytics().gA0EO();
        bdisc7a();
        mCGnzV2j();
        xUx1Ru();
        idA9qq();
        oc8Tbfa();
        cVesuPTl();
        nixfT0();
        zQo6G();
        b4SuACK();
        PhoenixViewModel phoenixViewModel5 = this.phoenixViewModel;
        if (phoenixViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
        } else {
            phoenixViewModel = phoenixViewModel5;
        }
        phoenixViewModel.containerLaunchBundleCleanUp$phoenix_release();
        PhoenixFirebaseTracingProvider phoenixFirebaseTracingProviderQH1ZRC2 = qH1ZRC();
        if (phoenixFirebaseTracingProviderQH1ZRC2 != null) {
            phoenixFirebaseTracingProviderQH1ZRC2.stopPhoenixActivityOnCreateTrace();
        }
        phoenixCommonUtils.rJCQt16("PhoenixActivity.onCreate", SearchTransactionHistory.SEARCH_REQUEST_CODE);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        try {
            ConnectivityManager.NetworkCallback networkCallback = this.mobileNetworkCallback;
            if (networkCallback != null) {
                Object systemService = getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager != null) {
                    connectivityManager.bindProcessToNetwork(null);
                    connectivityManager.unregisterNetworkCallback(networkCallback);
                }
                this.mobileNetworkCallback = null;
            }
        } catch (Exception e10) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eLbhX59K(this.activityTag, "onDestroy: mobile network callback cleanup failed", e10);
        }
        super.onDestroy();
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        phoenixViewModel.getAlwaysActiveBridgeResponse().removeObserver(this.activeBridgeResponseObserver);
        aedbszp.MY3jR.aXYSYCVY(this).osx7Pl0E(this.listener);
        this.lifeCycleObservable.aXYSYCVY("onDestroy");
        k1LND7E1().rjljd6i(this);
        PhoenixViewModel phoenixViewModel2 = this.phoenixViewModel;
        if (phoenixViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel2 = null;
        }
        phoenixViewModel2.getPhoenixLaunchAnalytics().wtGiK9b();
        PhoenixViewModel phoenixViewModel3 = this.phoenixViewModel;
        if (phoenixViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel3 = null;
        }
        phoenixViewModel3.pushBridgeAnalytics();
        hbAvDA5().wzitIAJ8(false);
        PhoenixViewModel phoenixViewModel4 = this.phoenixViewModel;
        if (phoenixViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel4 = null;
        }
        phoenixViewModel4.stopLoaderTimer();
        if (k1LND7E1().eszJ2B0a() == Ji.AAnYcst.ON_PAGE_STARTED) {
            k1LND7E1().aXYSYCVY();
            PhoenixViewModel phoenixViewModel5 = this.phoenixViewModel;
            if (phoenixViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
                phoenixViewModel5 = null;
            }
            phoenixViewModel5.getPhoenixLaunchAnalytics().z3luKc(this.softwareBackClicked);
        }
        PhoenixViewModel phoenixViewModel6 = this.phoenixViewModel;
        if (phoenixViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel6 = null;
        }
        phoenixViewModel6.pushPhoenixContainerSslErrorUrlSetToHawkeyeInBatch();
        k1LND7E1().dUI84();
        PhoenixCommonUtils.eszJ2B0a.oG3PNj(null);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        this.softwareBackClicked = true;
        onBackPressed();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        if (hbAvDA5().gA0EO()) {
            ngYtJ1cC().fdmP9GD.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.Qq2TyU2J
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PhoenixActivity.yuVF0a(this.njNibPNp, view);
                }
            });
            ngYtJ1cC().fdmP9GD.pz7TsV.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.AfGFIA
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PhoenixActivity.eeNMl(this.njNibPNp, view);
                }
            });
            ngYtJ1cC().fdmP9GD.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.I1KGSb0S
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PhoenixActivity.r3XKhbvb(this.njNibPNp, view);
                }
            });
        } else if (!hbAvDA5().cNOKsX()) {
            ngYtJ1cC().vskcqLTQ.zYD7SXW6.setVisibility(8);
        } else {
            ngYtJ1cC().vskcqLTQ.zYD7SXW6.setVisibility(0);
            ngYtJ1cC().vskcqLTQ.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.EY5bX
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PhoenixActivity.aIDER(this.njNibPNp, view);
                }
            });
        }
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        ymaVJO().dUI84(requestCode, permissions, grantResults, ut8kMkOs());
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        Serializable serializable = savedInstanceState.getSerializable("RESULT_BRIDGE_LIST");
        PhoenixViewModel phoenixViewModel = null;
        HashSet hashSet = serializable instanceof HashSet ? (HashSet) serializable : null;
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.activityTag, "onRestoreInstanceState bridges: " + hashSet);
        if (hashSet == null || !hashSet.contains("paytmLogin")) {
            return;
        }
        PhoenixViewModel phoenixViewModel2 = this.phoenixViewModel;
        if (phoenixViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
        } else {
            phoenixViewModel = phoenixViewModel2;
        }
        phoenixViewModel.getPhoenixLaunchAnalytics().eImdmIyv();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        PhoenixManager.INSTANCE.setLastOpenedAppUniqueId(hbAvDA5().fk0tr());
        ssvz6b3.MY3jR.eszJ2B0a(this);
        ssvz6b3.MY3jR.aXYSYCVY(this);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putSerializable("RESULT_BRIDGE_LIST", new HashSet(ymaVJO().zDWsfFRp().values()));
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.activityTag, "onSaveInstanceState request map: " + ymaVJO().zDWsfFRp().values());
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.lifeCycleObservable.aXYSYCVY("onStop");
    }

    @Override // net.one97.paytm.activity.PaytmActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            oXxpXY();
        }
    }

    public final void ot8ywK(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.title = textView;
    }

    public final void pI1P8L2(boolean isLight) {
        new PxxW8Q1(getWindow(), getWindow().getDecorView()).ivfTYNl(isLight);
    }

    public final void pkC1aPfm() {
        this.softwareBackClicked = true;
        onBackPressed();
    }

    public final void pnM8H() {
        runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.ui.UvR31Td
            @Override // java.lang.Runnable
            public final void run() {
                PhoenixActivity.jbJcSKo(this.njNibPNp);
            }
        });
    }

    public final PhoenixFirebaseTracingProvider qH1ZRC() {
        return (PhoenixFirebaseTracingProvider) this.firebaseTracingProvider.getValue();
    }

    public final void qg4zObi() {
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        PhoenixViewModel phoenixViewModel2 = null;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        Bundle bundleForError$default = PhoenixViewModel.getBundleForError$default(phoenixViewModel, null, 1, null);
        int i10 = bundleForError$default.getInt(SprintAnalyticsParams.ERROR_TYPE, 0);
        if (i10 == 0) {
            net.one97.paytm.phoenix.core.web.N1vNRFSd n1vNRFSd = this.webViewHelper;
            if (n1vNRFSd != null) {
                n1vNRFSd.d3penA(true);
                return;
            }
            return;
        }
        PhoenixViewModel phoenixViewModel3 = this.phoenixViewModel;
        if (phoenixViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel3 = null;
        }
        if (phoenixViewModel3.shouldSkipErrorScreenPhoenixPop()) {
            PhoenixViewModel phoenixViewModel4 = this.phoenixViewModel;
            if (phoenixViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            } else {
                phoenixViewModel2 = phoenixViewModel4;
            }
            phoenixViewModel2.sendSkipErrorScreenPhoenixPop(new net.one97.paytm.phoenix.error.MY3jR(i10, Integer.valueOf(bundleForError$default.getInt("webViewErrorCode")), bundleForError$default.getString("webViewErrorDescription"), null, 8, null));
            finish();
            return;
        }
        PhoenixViewModel phoenixViewModel5 = this.phoenixViewModel;
        if (phoenixViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel5 = null;
        }
        phoenixViewModel5.stopLoaderTimer();
        PhoenixViewModel phoenixViewModel6 = this.phoenixViewModel;
        if (phoenixViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel6 = null;
        }
        phoenixViewModel6.stopLoading();
        net.one97.paytm.phoenix.core.web.N1vNRFSd n1vNRFSd2 = this.webViewHelper;
        if (n1vNRFSd2 != null) {
            n1vNRFSd2.d3penA(true);
        }
        Toolbar toolbar = this.toolbar;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar = null;
        }
        toolbar.setVisibility(8);
        ngYtJ1cC().fdmP9GD.vskcqLTQ.setVisibility(8);
        PhoenixViewModel phoenixViewModel7 = this.phoenixViewModel;
        if (phoenixViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel7 = null;
        }
        phoenixViewModel7.errorScreenShowed();
        PhoenixViewModel phoenixViewModel8 = this.phoenixViewModel;
        if (phoenixViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel8 = null;
        }
        phoenixViewModel8.publishErrorScreenShownEvent(Integer.valueOf(i10));
        setRequestedOrientation(1);
        if (i10 == 3) {
            hKDYFgjB(null, bundleForError$default);
            return;
        }
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        String str = this.activityTag;
        Xi.AAnYcst aAnYcst = Xi.AAnYcst.eszJ2B0a;
        ycaGN.eszJ2B0a(str, "PhoenixAppRepository.useComposeErrorScreen: " + aAnYcst.dUI84());
        if (!aAnYcst.dUI84()) {
            ycaGN.eszJ2B0a(this.activityTag, "XML Error screen");
            bnJzqfq();
            getSupportFragmentManager().rtsRj().n84TFkA9(net.one97.paytm.phoenix.AXWzg4r.errorFragment, net.one97.paytm.phoenix.error.SFMiYa.INSTANCE.eszJ2B0a(bundleForError$default), "ErrorScreen").zPJpxWz();
            return;
        }
        ycaGN.eszJ2B0a(this.activityTag, "Compose Error screen");
        yx4qN1St();
        PhoenixViewModel phoenixViewModel9 = this.phoenixViewModel;
        if (phoenixViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel9 = null;
        }
        PhoenixRetryModel errorRetryModel$phoenix_release = phoenixViewModel9.getErrorRetryModel$phoenix_release();
        PhoenixViewModel phoenixViewModel10 = this.phoenixViewModel;
        if (phoenixViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
        } else {
            phoenixViewModel2 = phoenixViewModel10;
        }
        ngYtJ1cC().vo5p9AUA.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-130058989, true, new N1vNRFSd(phoenixViewModel2.getComposeErrorDisplayContent(i10), this, errorRetryModel$phoenix_release, i10)));
    }

    public final void qi41xwp(String appName1, PhoenixRevokeConsentProvider revokeConsentProvider) {
        Intrinsics.checkNotNullParameter(appName1, "appName1");
        Intrinsics.checkNotNullParameter(revokeConsentProvider, "revokeConsentProvider");
        try {
            mEx3H().loadUrl(PhoenixCommonUtils.eszJ2B0a.egsKh());
        } catch (Exception e10) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("RevokeConsentFlow", "cannot clear cache: " + e10.getMessage());
        }
        revokeConsentProvider.clearCacheForMiniApp(hbAvDA5().fk0tr(), this);
        gPR8wSDL();
        String string = getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_logged_out_of_app);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(string, Arrays.copyOf(new Object[]{appName1}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Toast.makeText(this, str, 1).show();
    }

    public final void qxaeMne0(int visibility) {
        if (visibility == 0) {
            bglEEIR();
            return;
        }
        if (visibility != 8) {
            return;
        }
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        pI1P8L2(phoenixCommonUtils.fk0tr(this, net.one97.paytm.phoenix.VI3TfJlk.statusBarStyle, 0) == 0);
        try {
            Window window = getWindow();
            if (window != null) {
                window.addFlags(Integer.MIN_VALUE);
            }
            mOqPmzTu(Color.parseColor(phoenixCommonUtils.oyaOvpOs(this, net.one97.paytm.phoenix.VI3TfJlk.surface1, "#FFFFFF")));
        } catch (IllegalArgumentException e10) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixActivity", String.valueOf(e10.getMessage()));
        }
    }

    @Override // Ji.MY3jR.InterfaceC0095MY3jR
    public void rGuJugJ(boolean isFirstPage) {
        ProgressBar progressBar = this.progressBar;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBar = null;
        }
        progressBar.setVisibility(8);
    }

    public final void rTaR0(PhoenixTitleBarPluginEvent.ShowTitleBar titleBarEvent) {
        Intrinsics.checkNotNullParameter(titleBarEvent, "titleBarEvent");
        Toolbar toolbar = this.toolbar;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar = null;
        }
        toolbar.setVisibility(titleBarEvent.getShowTitleBar() ? 0 : 8);
    }

    public final void rezJjFJo() {
        this.phoenixViewModel = (PhoenixViewModel) new androidx.lifecycle.KpPYc30(this, new PhoenixContainerViewModelFactory(new Bundle(), ContainerType.FULL_SCREEN)).eszJ2B0a(PhoenixViewModel.class);
        Si.MY3jR.mK94T(this, "Something went wrong with Phoenix!");
        finish();
    }

    public final void s6YWl(boolean z10) {
        this.isDarkModeHandled = z10;
    }

    public final void tGEOvI2() {
        Toolbar toolbar;
        if (hbAvDA5().gA0EO()) {
            toolbar = ngYtJ1cC().fdmP9GD.xINpNt2d;
            Intrinsics.checkNotNull(toolbar);
        } else {
            toolbar = ngYtJ1cC().vskcqLTQ.vo5p9AUA;
            Intrinsics.checkNotNull(toolbar);
        }
        this.toolbar = toolbar;
        PhoenixViewModel phoenixViewModel = null;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar = null;
        }
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.sMxPLer(false);
            }
            ActionBar supportActionBar2 = getSupportActionBar();
            if (supportActionBar2 != null) {
                supportActionBar2.mK94T(false);
            }
        }
        Toolbar toolbar2 = this.toolbar;
        if (toolbar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar2 = null;
        }
        Drawable overflowIcon = toolbar2.getOverflowIcon();
        if (overflowIcon != null) {
            overflowIcon.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(this, R.color.black), PorterDuff.Mode.SRC_ATOP);
        }
        Toolbar toolbar3 = this.toolbar;
        if (toolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar3 = null;
        }
        toolbar3.setOverflowIcon(overflowIcon);
        if (hbAvDA5().gA0EO()) {
            if (hbAvDA5().pv6OM() || hbAvDA5().aB0u11()) {
                ngYtJ1cC().fdmP9GD.vskcqLTQ.setVisibility(0);
            }
            ot8ywK(ngYtJ1cC().fdmP9GD.pz7TsV);
            this.progressBar = ngYtJ1cC().fdmP9GD.fdmP9GD;
        } else {
            this.progressBar = ngYtJ1cC().vskcqLTQ.gmzPK;
            ot8ywK(ngYtJ1cC().vskcqLTQ.vskcqLTQ);
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("Startup Params :", "initToolbar CUSTOMIZE_TITLE_BAR");
        PhoenixViewModel phoenixViewModel2 = this.phoenixViewModel;
        if (phoenixViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
        } else {
            phoenixViewModel = phoenixViewModel2;
        }
        phoenixViewModel.setUpTitleBar();
        androidx.core.view.B7egvu.oG3PNj(ngYtJ1cC().xINpNt2d, new androidx.core.view.RNKsLmd() { // from class: net.one97.paytm.phoenix.ui.ZKBAd
            @Override // androidx.core.view.RNKsLmd
            public final androidx.core.view.HTDmd onApplyWindowInsets(View view, androidx.core.view.HTDmd hTDmd) {
                return PhoenixActivity.zECWbFJ(this.njNibPNp, view, hTDmd);
            }
        });
    }

    public final void uQYm2Wum(String appName1) {
        Intrinsics.checkNotNullParameter(appName1, "appName1");
        String string = getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_not_loggedin);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(string, Arrays.copyOf(new Object[]{appName1}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Toast.makeText(this, str, 1).show();
    }

    public final void uwVTjyq(net.one97.paytm.phoenix.error.MY3jR errorData) {
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        if (hbAvDA5().pwNLHN6()) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.activityTag, "Already an error case, not showing the error bottom sheet");
        } else {
            net.one97.paytm.phoenix.error.NUIvmoc.INSTANCE.eszJ2B0a(errorData.eLbhX59K(), errorData.zDWsfFRp(), errorData.aXYSYCVY()).show(getSupportFragmentManager(), "PhoenixProceedToErrorBottomSheet");
        }
    }

    public final void vpxfL5() throws JSONException {
        net.one97.paytm.phoenix.RevokeConsent.MY3jR.eszJ2B0a.eLbhX59K(p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY, new VVpVRy());
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        phoenixViewModel.getPhoenixContainerMediator$phoenix_release().eLbhX59K(new PhoenixLoaderUIConfig(0, false, false, null, 0.0f, null, 0.0f, null, 254, null));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", "true");
        PhoenixManager.sendDataOnSubscribeEvent("paytmRevokeConsent", jSONObject, this);
    }

    public final void vxViW() {
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(null);
    }

    @Override // Oi.MY3jR
    public void w8CBmK(Intent intent, int requestCode, int dummy) {
        if (intent != null) {
            super.startActivityForResult(intent, requestCode);
        }
    }

    public final void wPmIc(PhoenixTitleBarPluginEvent titleBarEvent) {
        Intrinsics.checkNotNullParameter(titleBarEvent, "titleBarEvent");
        if (titleBarEvent instanceof PhoenixTitleBarPluginEvent.ShowTitleBar) {
            rTaR0((PhoenixTitleBarPluginEvent.ShowTitleBar) titleBarEvent);
            return;
        }
        if (titleBarEvent instanceof PhoenixTitleBarPluginEvent.SetStatusBarColor) {
            PhoenixTitleBarPluginEvent.SetStatusBarColor setStatusBarColor = (PhoenixTitleBarPluginEvent.SetStatusBarColor) titleBarEvent;
            oXeC8(setStatusBarColor.getStatusBarColor(), setStatusBarColor.getStatusBarStyle());
            return;
        }
        if (titleBarEvent instanceof PhoenixTitleBarPluginEvent.SetTitleBarText) {
            xpUQKT(((PhoenixTitleBarPluginEvent.SetTitleBarText) titleBarEvent).getText());
            return;
        }
        if (titleBarEvent instanceof PhoenixTitleBarPluginEvent.SetTitleBarImage) {
            m4NIP(((PhoenixTitleBarPluginEvent.SetTitleBarImage) titleBarEvent).getImage());
            return;
        }
        if (titleBarEvent instanceof PhoenixTitleBarPluginEvent.SetTitleBarColor) {
            aI4k8(((PhoenixTitleBarPluginEvent.SetTitleBarColor) titleBarEvent).getTitleBarColor());
            return;
        }
        if (titleBarEvent instanceof PhoenixTitleBarPluginEvent.SetBackButton) {
            ag50RLn1(((PhoenixTitleBarPluginEvent.SetBackButton) titleBarEvent).getSetBackButton());
            return;
        }
        if (titleBarEvent instanceof PhoenixTitleBarPluginEvent.SetBackButtonColor) {
            PhoenixTitleBarPluginEvent.SetBackButtonColor setBackButtonColor = (PhoenixTitleBarPluginEvent.SetBackButtonColor) titleBarEvent;
            aYNvW(setBackButtonColor.getBackButtonColor(), setBackButtonColor.getOverrideCrossToBack());
            return;
        }
        if (titleBarEvent instanceof PhoenixTitleBarPluginEvent.SetBackButtonTextColor) {
            pWVfDNv(this, Integer.valueOf(((PhoenixTitleBarPluginEvent.SetBackButtonTextColor) titleBarEvent).getBackButtonTextColor()), false, 2, null);
            return;
        }
        if (titleBarEvent instanceof PhoenixTitleBarPluginEvent.SetTitleTextColor) {
            hjl7J(((PhoenixTitleBarPluginEvent.SetTitleTextColor) titleBarEvent).getTitleTextColor());
            return;
        }
        if (titleBarEvent instanceof PhoenixTitleBarPluginEvent.SetToolbarSeparatorColor) {
            fXhhr6w(((PhoenixTitleBarPluginEvent.SetToolbarSeparatorColor) titleBarEvent).getToolbarSeparatorColor());
            return;
        }
        if (titleBarEvent instanceof PhoenixTitleBarPluginEvent.SetToolbarSeparatorVisibility) {
            yhHcx(((PhoenixTitleBarPluginEvent.SetToolbarSeparatorVisibility) titleBarEvent).getToolbarSeparatorVisible());
            return;
        }
        if (titleBarEvent instanceof PhoenixTitleBarPluginEvent.SetBottomNavigationBarConfig) {
            return;
        }
        if (titleBarEvent instanceof PhoenixTitleBarPluginEvent.SetOrientation) {
            k3ZBqHt3(((PhoenixTitleBarPluginEvent.SetOrientation) titleBarEvent).getOrientation());
            return;
        }
        if (titleBarEvent instanceof PhoenixTitleBarPluginEvent.ShowMenuButton) {
            gQPRgpV(((PhoenixTitleBarPluginEvent.ShowMenuButton) titleBarEvent).getShowMenuButton());
        } else if (titleBarEvent instanceof PhoenixTitleBarPluginEvent.OverrideCrossToBack) {
            l9JoL(Boolean.valueOf(((PhoenixTitleBarPluginEvent.OverrideCrossToBack) titleBarEvent).getOverrideCrossToBack()));
        } else {
            if (!(titleBarEvent instanceof PhoenixTitleBarPluginEvent.ShowStatusBar)) {
                throw new NoWhenBranchMatchedException();
            }
            odQfI1(((PhoenixTitleBarPluginEvent.ShowStatusBar) titleBarEvent).getShowStatusBar());
        }
    }

    public final void xUx1Ru() {
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        PhoenixViewModel phoenixViewModel2 = null;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        phoenixViewModel.addObservers$phoenix_release();
        PhoenixViewModel phoenixViewModel3 = this.phoenixViewModel;
        if (phoenixViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel3 = null;
        }
        phoenixViewModel3.getBridgeResponseScript().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.yhZm6(this.njNibPNp, (Event) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel4 = this.phoenixViewModel;
        if (phoenixViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel4 = null;
        }
        phoenixViewModel4.getLoadStartTimeScripts().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.ncaY0ovd(this.njNibPNp, (String) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel5 = this.phoenixViewModel;
        if (phoenixViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel5 = null;
        }
        phoenixViewModel5.getLoadAppConfigScript().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.XR9Xco
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.kizXFy(this.njNibPNp, (String) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel6 = this.phoenixViewModel;
        if (phoenixViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel6 = null;
        }
        phoenixViewModel6.getToastText().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.eKMa02P(this.njNibPNp, (Event) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel7 = this.phoenixViewModel;
        if (phoenixViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel7 = null;
        }
        phoenixViewModel7.getAlertDialog().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.RkdvoZ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.nZA6mbkU(this.njNibPNp, (Event) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel8 = this.phoenixViewModel;
        if (phoenixViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel8 = null;
        }
        phoenixViewModel8.getOkClicked().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.IMpOqqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.awwDYus(this.njNibPNp, (String) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel9 = this.phoenixViewModel;
        if (phoenixViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel9 = null;
        }
        phoenixViewModel9.getFinishActivity().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.PGzD6265
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.sxFvHXY(this.njNibPNp, (Boolean) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel10 = this.phoenixViewModel;
        if (phoenixViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel10 = null;
        }
        phoenixViewModel10.getStartErrorActivity().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.AliKj1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.eYV4OT(this.njNibPNp, (net.one97.paytm.phoenix.error.MY3jR) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel11 = this.phoenixViewModel;
        if (phoenixViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel11 = null;
        }
        phoenixViewModel11.getDomainWhitelistErrorBottomSheet().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.ItX6BnZf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.xdu68(this.njNibPNp, (UrlRedirectionData) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel12 = this.phoenixViewModel;
        if (phoenixViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel12 = null;
        }
        phoenixViewModel12.getBackPress().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.GMtmhHQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.cHqesYC(this.njNibPNp, (PhoenixRetryModel) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel13 = this.phoenixViewModel;
        if (phoenixViewModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel13 = null;
        }
        phoenixViewModel13.getPopWindowCalled().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.y2LsG(this.njNibPNp, (Boolean) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel14 = this.phoenixViewModel;
        if (phoenixViewModel14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel14 = null;
        }
        phoenixViewModel14.getPushNewContainer().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.bPMWP(this.njNibPNp, (NewPhoenixContainerData) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel15 = this.phoenixViewModel;
        if (phoenixViewModel15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel15 = null;
        }
        phoenixViewModel15.getSystemUiChangeListener().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.rVUZ0kT(this.njNibPNp, (Boolean) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel16 = this.phoenixViewModel;
        if (phoenixViewModel16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel16 = null;
        }
        phoenixViewModel16.getLoadUrlDataInWebView().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.k5jtefQd(this.njNibPNp, (String) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel17 = this.phoenixViewModel;
        if (phoenixViewModel17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel17 = null;
        }
        phoenixViewModel17.getMediaPlaybackRequiresUserGesture().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.oTNo2(this.njNibPNp, (Boolean) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel18 = this.phoenixViewModel;
        if (phoenixViewModel18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel18 = null;
        }
        phoenixViewModel18.getRedirectToExternalBrowser().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.verQq(this.njNibPNp, (String) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel19 = this.phoenixViewModel;
        if (phoenixViewModel19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel19 = null;
        }
        phoenixViewModel19.getShowDomainControlDialog().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.l67YuttP(this.njNibPNp, (DomainControlErrorData) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel20 = this.phoenixViewModel;
        if (phoenixViewModel20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel20 = null;
        }
        phoenixViewModel20.getReloadLandingUrl().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.dtqdTx(this.njNibPNp, (Boolean) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel21 = this.phoenixViewModel;
        if (phoenixViewModel21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel21 = null;
        }
        phoenixViewModel21.getAlwaysActiveBridgeResponse().observeForever(this.activeBridgeResponseObserver);
        PhoenixViewModel phoenixViewModel22 = this.phoenixViewModel;
        if (phoenixViewModel22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel22 = null;
        }
        phoenixViewModel22.getInternalBridgeCall().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.aDAs2Wj(this.njNibPNp, (H5Event) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel23 = this.phoenixViewModel;
        if (phoenixViewModel23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel23 = null;
        }
        phoenixViewModel23.getWebPdfJob().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.zHXKq7(this.njNibPNp, (WebPdfModel) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel24 = this.phoenixViewModel;
        if (phoenixViewModel24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel24 = null;
        }
        phoenixViewModel24.getBottomNavigationBarConfig().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.wfoNLtWI(this.njNibPNp, (BottomNavigationBarConfig) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel25 = this.phoenixViewModel;
        if (phoenixViewModel25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel25 = null;
        }
        phoenixViewModel25.getProceedToErrorBottomSheet().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.NUIvmoc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.iQdQxA(this.njNibPNp, (net.one97.paytm.phoenix.error.MY3jR) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel26 = this.phoenixViewModel;
        if (phoenixViewModel26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel26 = null;
        }
        phoenixViewModel26.getChangeStatusBarColor().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.O5Z56VT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.ii763sXT(this.njNibPNp, (Integer) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel27 = this.phoenixViewModel;
        if (phoenixViewModel27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel27 = null;
        }
        phoenixViewModel27.getShowStatusBar().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.AXWzg4r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.ujRx4Hw0(this.njNibPNp, (Boolean) obj);
            }
        }));
        PhoenixViewModel phoenixViewModel28 = this.phoenixViewModel;
        if (phoenixViewModel28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel28 = null;
        }
        phoenixViewModel28.getSwitchMobileNetworkRequest().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.JmXmcSi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.egPsQi(this.njNibPNp, (Event) obj);
            }
        }));
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new GU39Hcg(null), 3, null);
        PhoenixViewModel phoenixViewModel29 = this.phoenixViewModel;
        if (phoenixViewModel29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
        } else {
            phoenixViewModel2 = phoenixViewModel29;
        }
        phoenixViewModel2.getGetConsentDataForMerchant().observe(a3NdtE(), new Bv3FS(new Function1() { // from class: net.one97.paytm.phoenix.ui.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixActivity.eLTtT(this.njNibPNp, (Si.O5Z56VT6) obj);
            }
        }));
    }

    public final void xpUQKT(String text) {
        ngYtJ1cC().vskcqLTQ.xINpNt2d.setVisibility(8);
        fNlKEW8().setVisibility(0);
        fNlKEW8().setText(text);
        Toolbar toolbar = this.toolbar;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar = null;
        }
        toolbar.invalidate();
    }

    public final void yCg4C59z() {
        Fragment fragmentYRhi0ouT = getSupportFragmentManager().yRhi0ouT(net.one97.paytm.phoenix.AXWzg4r.errorFragment);
        if (fragmentYRhi0ouT != null) {
            getSupportFragmentManager().rtsRj().rtsRj(fragmentYRhi0ouT).zPJpxWz();
        }
    }

    public final void ydWkWRd() {
        this.lifeCycleObservable.aXYSYCVY("onDestroy");
        finish();
    }

    public final Pi.MY3jR yfybksym() {
        return loUCr();
    }

    public final void yhHcx(boolean isVisible) {
        ngYtJ1cC().fdmP9GD.vskcqLTQ.setVisibility(isVisible ? 0 : 8);
    }

    public final Ni.MY3jR ymaVJO() {
        return (Ni.MY3jR) this.activityRequestResult.getValue();
    }

    public final void yx4qN1St() {
        yCg4C59z();
        ngYtJ1cC().gmzPK.setVisibility(8);
        ngYtJ1cC().vo5p9AUA.setVisibility(0);
    }

    public final void z8FYmQ(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        try {
            getWindow().setNavigationBarColor(Color.parseColor(color));
        } catch (Exception e10) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixActivity", String.valueOf(e10.getMessage()));
        }
    }

    public final void zQo6G() {
        PhoenixManager.INSTANCE.setPhoenixOnShowFileChooser(null);
    }

    public final void zqnm7T(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        net.one97.paytm.phoenix.core.web.N1vNRFSd n1vNRFSd = this.webViewHelper;
        if (n1vNRFSd != null) {
            n1vNRFSd.bsO5Vo(url);
        }
        PhoenixViewModel phoenixViewModel = this.phoenixViewModel;
        if (phoenixViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            phoenixViewModel = null;
        }
        phoenixViewModel.getPhoenixLaunchAnalytics().nyeBEo(url);
    }

    public static final void kNsovV(PhoenixActivity phoenixActivity, List uris) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        PhoenixViewModel phoenixViewModel = null;
        if (!uris.isEmpty()) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhotoPicker", meAnPBps.vgsgBrVtIQU + uris);
            Ni.MY3jR mY3jRYmaVJO = phoenixActivity.ymaVJO();
            Intent intent = new Intent();
            Oi.AAnYcst aAnYcstUt8kMkOs = phoenixActivity.ut8kMkOs();
            PhoenixViewModel phoenixViewModel2 = phoenixActivity.phoenixViewModel;
            if (phoenixViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
            } else {
                phoenixViewModel = phoenixViewModel2;
            }
            mY3jRYmaVJO.ivfTYNl(12345, -1, intent, aAnYcstUt8kMkOs, phoenixViewModel.getLastUsedPluginActionName(), phoenixActivity.hbAvDA5().rD35B(), uris);
            return;
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhotoPicker", "No media selected");
        Ni.MY3jR mY3jRYmaVJO2 = phoenixActivity.ymaVJO();
        Intent intent2 = new Intent();
        Oi.AAnYcst aAnYcstUt8kMkOs2 = phoenixActivity.ut8kMkOs();
        PhoenixViewModel phoenixViewModel3 = phoenixActivity.phoenixViewModel;
        if (phoenixViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixViewModel");
        } else {
            phoenixViewModel = phoenixViewModel3;
        }
        mY3jRYmaVJO2.ivfTYNl(12345, 0, intent2, aAnYcstUt8kMkOs2, phoenixViewModel.getLastUsedPluginActionName(), phoenixActivity.hbAvDA5().rD35B(), null);
    }

    public final androidx.lifecycle.RkdvoZ a3NdtE() {
        return this;
    }

    @Override // Oi.MY3jR
    public Context ca3iT() {
        return this;
    }

    @Override // Oi.MY3jR
    public FragmentActivity getContainerActivity() {
        return this;
    }
}
