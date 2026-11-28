package net.one97.paytm.phoenix.ui;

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
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.webkit.CookieManager;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PxxW8Q1;
import androidx.fragment.app.FragmentManager;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TimerTask;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.data.BottomNavigationBarConfig;
import net.one97.paytm.phoenix.data.PhoenixLoaderUIConfig;
import net.one97.paytm.phoenix.data.PhoenixMenuDialogItems;
import net.one97.paytm.phoenix.data.PhoenixMiniAppDialogItems;
import net.one97.paytm.phoenix.data.PhoenixRetryModel;
import net.one97.paytm.phoenix.data.PhoenixTitleBarPluginEvent;
import net.one97.paytm.phoenix.manager.EventPubSubManager;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import net.one97.paytm.phoenix.provider.PhoenixLaunchAppDataProvider;
import net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProvider;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.utils.XaeRKn;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\b*\u0002¹\u0001\b\u0007\u0018\u0000 ½\u00012\u00020\u0001:\u0004¾\u0001¿\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\u0003J\u0010\u0010\n\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0016\u0010$\u001a\b\u0018\u00010\"R\u00020#H\u0086@¢\u0006\u0004\b$\u0010\u000bJ-\u0010)\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010'\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010(\u001a\u00020\u0019H\u0000¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020%H\u0000¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b.\u0010\u000bJ\u0010\u0010/\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b/\u0010\u000bJ\u0018\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u000200H\u0080@¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u000fH\u0000¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00062\u0006\u00101\u001a\u000207H\u0000¢\u0006\u0004\b8\u00109J\u0019\u0010<\u001a\u00020\u00062\b\u0010;\u001a\u0004\u0018\u00010:H\u0000¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00062\u0006\u0010>\u001a\u00020:H\u0000¢\u0006\u0004\b?\u0010=J\u001a\u0010A\u001a\u00020\u00062\b\u0010@\u001a\u0004\u0018\u00010%H\u0080@¢\u0006\u0004\bA\u0010BJ\u001a\u0010D\u001a\u00020\u00062\b\u0010C\u001a\u0004\u0018\u00010%H\u0080@¢\u0006\u0004\bD\u0010BJ#\u0010G\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010F\u001a\u00020\u000fH\u0000¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u000fH\u0000¢\u0006\u0004\bJ\u00106J\u001a\u0010L\u001a\u00020\u00062\b\u0010K\u001a\u0004\u0018\u00010:H\u0080@¢\u0006\u0004\bL\u0010MJ\u0019\u0010N\u001a\u00020\u00062\b\u0010F\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\bN\u0010OJ\u0019\u0010Q\u001a\u00020\u00062\b\u0010P\u001a\u0004\u0018\u00010:H\u0000¢\u0006\u0004\bQ\u0010=J\u0017\u0010R\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010%¢\u0006\u0004\bR\u0010SJ\u0015\u0010U\u001a\u00020\u00062\u0006\u0010T\u001a\u00020\u000f¢\u0006\u0004\bU\u00106J\u000f\u0010V\u001a\u00020\u0006H\u0000¢\u0006\u0004\bV\u0010\u0003J\u000f\u0010W\u001a\u00020\u0006H\u0000¢\u0006\u0004\bW\u0010\u0003J\u0017\u0010Z\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020XH\u0000¢\u0006\u0004\bZ\u0010[J\u0017\u0010]\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020%H\u0000¢\u0006\u0004\b]\u0010-J\u0017\u0010_\u001a\u00020\u00062\u0006\u0010^\u001a\u00020\u000fH\u0000¢\u0006\u0004\b_\u00106J\u000f\u0010a\u001a\u00020`H\u0014¢\u0006\u0004\ba\u0010bJ\u0017\u0010d\u001a\u00020\u00062\u0006\u0010c\u001a\u00020\u000fH\u0000¢\u0006\u0004\bd\u00106J\u0017\u0010e\u001a\u00020\u00062\u0006\u0010c\u001a\u00020\u000fH\u0000¢\u0006\u0004\be\u00106J\u0017\u0010g\u001a\u00020\u00062\u0006\u0010f\u001a\u00020%H\u0016¢\u0006\u0004\bg\u0010-J0\u0010l\u001a\u00020\u00062\b\u0010h\u001a\u0004\u0018\u00010:2\b\u0010i\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010jH\u0086@¢\u0006\u0004\bl\u0010mJ\u001d\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00060n2\b\u0010i\u001a\u0004\u0018\u00010:¢\u0006\u0004\bo\u0010pJ\u0019\u0010r\u001a\u00020\u00062\b\u0010q\u001a\u0004\u0018\u00010:H\u0000¢\u0006\u0004\br\u0010=J\u0017\u0010t\u001a\u00020\u00062\u0006\u0010s\u001a\u00020:H\u0000¢\u0006\u0004\bt\u0010=J\u0019\u0010u\u001a\u00020\u00062\b\u0010q\u001a\u0004\u0018\u00010:H\u0000¢\u0006\u0004\bu\u0010=J\u000f\u0010v\u001a\u00020\u0006H\u0000¢\u0006\u0004\bv\u0010\u0003J\u0019\u0010y\u001a\u00020\u000f2\b\u0010x\u001a\u0004\u0018\u00010wH\u0000¢\u0006\u0004\by\u0010zJ'\u0010}\u001a\u00020\u00062\f\u0010{\u001a\b\u0018\u00010\"R\u00020#2\b\u0010|\u001a\u0004\u0018\u00010wH\u0000¢\u0006\u0004\b}\u0010~J1\u0010\u0081\u0001\u001a\u00020\u00062\u0006\u0010s\u001a\u00020:2\u0007\u0010\u0080\u0001\u001a\u00020\u007f2\f\u0010{\u001a\b\u0018\u00010\"R\u00020#H\u0000¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J0\u0010\u0087\u0001\u001a\u00020\u00062\u0007\u0010\u0083\u0001\u001a\u00020%2\u0007\u0010\u0084\u0001\u001a\u00020%2\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0015¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001a\u0010\u0089\u0001\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001a\u0010\u008b\u0001\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008a\u0001J\u0011\u0010\u008c\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u008c\u0001\u0010\u0003J\u0011\u0010\u008d\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u008d\u0001\u0010\u0003J\u0013\u0010\u008f\u0001\u001a\u00030\u008e\u0001H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0011\u0010\u0091\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0091\u0001\u0010\u0003J\u0012\u0010\u0092\u0001\u001a\u00020\u0019H\u0082@¢\u0006\u0005\b\u0092\u0001\u0010\u000bJ\u0011\u0010\u0093\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0093\u0001\u0010\u0003R*\u0010\u009b\u0001\u001a\u00030\u0094\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001a\u0010\u009f\u0001\u001a\u00030\u009c\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0017\u0010¢\u0001\u001a\u00020:8\u0002X\u0082D¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001c\u0010¦\u0001\u001a\u0005\u0018\u00010£\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001c\u0010ª\u0001\u001a\u0005\u0018\u00010§\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001c\u0010®\u0001\u001a\u0005\u0018\u00010«\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u001c\u0010²\u0001\u001a\u0005\u0018\u00010¯\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0019\u0010µ\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001c\u0010¸\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0018\u0010¼\u0001\u001a\u00030¹\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001¨\u0006À\u0001"}, d2 = {"Lnet/one97/paytm/phoenix/ui/PhoenixContainerActivity;", "Lnet/one97/paytm/phoenix/ui/StatusBarBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "dJso1", "yfybksym", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rnrPz2FW", "LZi/SFMiYa;", "deeplinkDataSource", "", "rpQQ1bZ", "(LZi/SFMiYa;)Z", "Landroidx/lifecycle/RkdvoZ;", "t6vEnjR", "()Landroidx/lifecycle/RkdvoZ;", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "onResume", "onDestroy", "Landroid/content/res/AssetManager;", "getAssets", "()Landroid/content/res/AssetManager;", "LYi/O5Z56VT6$MY3jR;", "LYi/O5Z56VT6;", "pJRO5", "", "statusBarColor", "statusBarStyle", "resolveContext", "utI2b6", "(Ljava/lang/Integer;Ljava/lang/Integer;Landroid/content/Context;)V", "color", "dUMDR3", "(I)V", "sKXAQ1t", "xcLzV", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", "titleBarEvent", "wF4dOnYr", "(Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showStatusBar", "catQJwg", "(Z)V", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$ShowTitleBar;", "k1LND7E1", "(Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent$ShowTitleBar;)V", "", "text", "qg4zObi", "(Ljava/lang/String;)V", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "jm5yZfKh", "textColor", "rezJjFJo", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "titleBarColor", "jpIDt", "backButtonColor", "overrideCrossToBack", "qfNLGfG", "(Ljava/lang/Integer;Z)V", "showMenuButton", "ekiPo", "setBackButton", "idA9qq", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pShAnnp", "(Ljava/lang/Boolean;)V", "orientation", "z8FYmQ", "bHQIPFRl", "(Ljava/lang/Integer;)V", "isVisible", "ymaVJO", "v5dmPkk", "cVesuPTl", "Lnet/one97/paytm/phoenix/data/BottomNavigationBarConfig;", "config", "e6J7pX", "(Lnet/one97/paytm/phoenix/data/BottomNavigationBarConfig;)V", "progress", "fUgw8K", p497q7.SFMiYa.WEEX_VIEW_VISIBLE_KEY, "vuQglJb", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "isLight", "pWVfDNv", "aYNvW", "requestedOrientation", "setRequestedOrientation", "clientId", "url", "LSi/AAnYcst;", "merchantLogoutHelper", "lMYBjm1Z", "(Ljava/lang/String;Ljava/lang/String;LSi/AAnYcst;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Result;", "rVVCuD", "(Ljava/lang/String;)Ljava/lang/Object;", "errorCode", "pLwVUFgf", "appName1", "fNlKEW8", "mEx3H", "lCjgB6Qn", "Lnet/one97/paytm/phoenix/manager/EventPubSubManager;", "eventPubSubManager", "nQhc4EwB", "(Lnet/one97/paytm/phoenix/manager/EventPubSubManager;)Z", "containerData", "pubSubManager", "fl0uGCpi", "(LYi/O5Z56VT6$MY3jR;Lnet/one97/paytm/phoenix/manager/EventPubSubManager;)V", "Lnet/one97/paytm/phoenix/provider/PhoenixRevokeConsentProvider;", "revokeConsentProvider", "jbJcSKo", "(Ljava/lang/String;Lnet/one97/paytm/phoenix/provider/PhoenixRevokeConsentProvider;LYi/O5Z56VT6$MY3jR;)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "uvpAZ", "(LZi/SFMiYa;)V", "h8vFiYqL", "oXeC8", "initObservers", "Lkotlinx/coroutines/IDClkQ0;", "loUCr", "()Lkotlinx/coroutines/IDClkQ0;", "xDFeab8G", "j22Ow9vN", "pnM8H", "LLi/VI3TfJlk;", "zYD7SXW6", "LLi/VI3TfJlk;", "fuOP47Cb", "()LLi/VI3TfJlk;", "mOqPmzTu", "(LLi/VI3TfJlk;)V", "phoenixContainerActivityBinding", "Lnet/one97/paytm/phoenix/ui/PhoenixContainerActivityViewModel;", "xINpNt2d", "Lnet/one97/paytm/phoenix/ui/PhoenixContainerActivityViewModel;", "phoenixContainerActivityViewModel", "fdmP9GD", "Ljava/lang/String;", "log_tag", "Landroidx/appcompat/widget/Toolbar;", "vskcqLTQ", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "Landroid/widget/TextView;", "pz7TsV", "Landroid/widget/TextView;", "title", "Landroid/widget/ProgressBar;", "dNE3s", "Landroid/widget/ProgressBar;", "progressBar", "Lnet/one97/paytm/phoenix/MenuDialog/N1vNRFSd;", "i2VlO", "Lnet/one97/paytm/phoenix/MenuDialog/N1vNRFSd;", "menuDialogFragment", "zigsCJW", "Z", "softwareBackClicked", "ca3iT", "Lkotlinx/coroutines/IDClkQ0;", "setupUiJob", "net/one97/paytm/phoenix/ui/PhoenixContainerActivity$listener$1", "bBHqyf", "Lnet/one97/paytm/phoenix/ui/PhoenixContainerActivity$listener$1;", "listener", "xnFvJEz", "MY3jR", "AAnYcst", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixContainerActivity extends StatusBarBaseActivity {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 setupUiJob;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ProgressBar progressBar;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public net.one97.paytm.phoenix.MenuDialog.N1vNRFSd menuDialogFragment;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView title;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Toolbar toolbar;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public PhoenixContainerActivityViewModel phoenixContainerActivityViewModel;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Li.VI3TfJlk phoenixContainerActivityBinding;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean softwareBackClicked;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int cOkM2 = 8;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final String log_tag = "PhoenixContainerActivity";

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final PhoenixContainerActivity$listener$1 listener = new BroadcastReceiver() { // from class: net.one97.paytm.phoenix.ui.PhoenixContainerActivity$listener$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            this.eszJ2B0a.finish();
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void aXYSYCVY();

        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends TimerTask {
        public final /* synthetic */ Yi.O5Z56VT6.MY3jR gmzPK;
        public final /* synthetic */ EventPubSubManager vo5p9AUA;

        public Bv3FS(EventPubSubManager eventPubSubManager, Yi.O5Z56VT6.MY3jR mY3jR) {
            this.vo5p9AUA = eventPubSubManager;
            this.gmzPK = mY3jR;
        }

        public static final void aXYSYCVY(EventPubSubManager eventPubSubManager, PhoenixContainerActivity phoenixContainerActivity, Yi.O5Z56VT6.MY3jR mY3jR) {
            String strFk0tr;
            String string;
            if (eventPubSubManager != null && eventPubSubManager.c1pvtY("paytmRevokeConsent") && eventPubSubManager != null) {
                eventPubSubManager.ceTXybVl("paytmRevokeConsent");
            }
            PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = phoenixContainerActivity.phoenixContainerActivityViewModel;
            PhoenixContainerActivityViewModel phoenixContainerActivityViewModel2 = null;
            if (phoenixContainerActivityViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
                phoenixContainerActivityViewModel = null;
            }
            phoenixContainerActivityViewModel.stopLoading();
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PhoenixRevokeConsentProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PhoenixRevokeConsentProvider phoenixRevokeConsentProvider = (PhoenixRevokeConsentProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (phoenixRevokeConsentProvider == null) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("EventPubSubManager", "getConsentDataForMerchant: revokeConsentProvider is null");
                return;
            }
            if (mY3jR == null || (strFk0tr = mY3jR.fk0tr()) == null) {
                strFk0tr = "";
            }
            phoenixRevokeConsentProvider.clearCacheForMiniApp(strFk0tr, phoenixContainerActivity);
            if (TextUtils.isEmpty(mY3jR != null ? mY3jR.wtGiK9b() : null)) {
                string = phoenixContainerActivity.getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_this_app);
                Intrinsics.checkNotNull(string);
            } else {
                string = String.valueOf(mY3jR != null ? mY3jR.wtGiK9b() : null);
            }
            PhoenixContainerActivityViewModel phoenixContainerActivityViewModel3 = phoenixContainerActivity.phoenixContainerActivityViewModel;
            if (phoenixContainerActivityViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
            } else {
                phoenixContainerActivityViewModel2 = phoenixContainerActivityViewModel3;
            }
            phoenixContainerActivityViewModel2.lAA5v0F();
            String string2 = phoenixContainerActivity.getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_logged_out_of_app);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            Toast.makeText(phoenixContainerActivity, str, 1).show();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            final PhoenixContainerActivity phoenixContainerActivity = PhoenixContainerActivity.this;
            final EventPubSubManager eventPubSubManager = this.vo5p9AUA;
            final Yi.O5Z56VT6.MY3jR mY3jR = this.gmzPK;
            phoenixContainerActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.ui.FjjWA4N
                @Override // java.lang.Runnable
                public final void run() {
                    PhoenixContainerActivity.Bv3FS.aXYSYCVY(eventPubSubManager, phoenixContainerActivity, mY3jR);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ Si.O5Z56VT6 $revokeConsentClientIdAndCallback;
        final /* synthetic */ String $webViewUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(Si.O5Z56VT6 o5z56vt6, String str, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$revokeConsentClientIdAndCallback = o5z56vt6;
            this.$webViewUrl = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoenixContainerActivity.this.new GU39Hcg(this.$revokeConsentClientIdAndCallback, this.$webViewUrl, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PhoenixContainerActivity phoenixContainerActivity = PhoenixContainerActivity.this;
                String strEszJ2B0a = this.$revokeConsentClientIdAndCallback.eszJ2B0a();
                String str = this.$webViewUrl;
                Si.AAnYcst aAnYcstAXYSYCVY = this.$revokeConsentClientIdAndCallback.aXYSYCVY();
                this.label = 1;
                if (phoenixContainerActivity.lMYBjm1Z(strEszJ2B0a, str, aAnYcstAXYSYCVY, this) == coroutine_suspended) {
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
    public static final class Gyx10a extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public Gyx10a(Continuation<? super Gyx10a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoenixContainerActivity.this.yfybksym(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoenixContainerActivity.this.xcLzV(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoenixContainerActivity.this.sKXAQ1t(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements PhoenixRevokeConsentProvider.RevokeConsentProviderListener {
        public final /* synthetic */ Si.AAnYcst aXYSYCVY;
        public final /* synthetic */ EventPubSubManager dUI84;
        public final /* synthetic */ PhoenixRevokeConsentProvider eLbhX59K;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ Yi.O5Z56VT6.MY3jR osx7Pl0E;
        public final /* synthetic */ String zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $clientId;
            final /* synthetic */ Yi.O5Z56VT6.MY3jR $containerData;
            final /* synthetic */ String $errorCode;
            final /* synthetic */ boolean $isApiSuccess;
            final /* synthetic */ boolean $isConsentStatus;
            final /* synthetic */ Si.AAnYcst $merchantLogoutHelper;
            final /* synthetic */ EventPubSubManager $pubSubManager;
            final /* synthetic */ PhoenixRevokeConsentProvider $revokeConsentProvider;
            final /* synthetic */ String $url;
            int label;
            final /* synthetic */ PhoenixContainerActivity this$0;

            /* JADX INFO: renamed from: net.one97.paytm.phoenix.ui.PhoenixContainerActivity$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1846MY3jR implements AAnYcst {
                public final /* synthetic */ PhoenixRevokeConsentProvider aXYSYCVY;
                public final /* synthetic */ Yi.O5Z56VT6.MY3jR dUI84;
                public final /* synthetic */ String eLbhX59K;
                public final /* synthetic */ PhoenixContainerActivity eszJ2B0a;
                public final /* synthetic */ String ivfTYNl;
                public final /* synthetic */ EventPubSubManager oZ7qYn;
                public final /* synthetic */ String osx7Pl0E;
                public final /* synthetic */ Si.AAnYcst zDWsfFRp;

                /* JADX INFO: renamed from: net.one97.paytm.phoenix.ui.PhoenixContainerActivity$LNd998w$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1847MY3jR implements PhoenixRevokeConsentProvider.RevokeConsentProviderListener {
                    public final /* synthetic */ Si.AAnYcst aXYSYCVY;
                    public final /* synthetic */ EventPubSubManager dUI84;
                    public final /* synthetic */ String eLbhX59K;
                    public final /* synthetic */ PhoenixContainerActivity eszJ2B0a;
                    public final /* synthetic */ PhoenixRevokeConsentProvider ivfTYNl;
                    public final /* synthetic */ Yi.O5Z56VT6.MY3jR osx7Pl0E;
                    public final /* synthetic */ String zDWsfFRp;

                    public C1847MY3jR(PhoenixContainerActivity phoenixContainerActivity, Si.AAnYcst aAnYcst, String str, String str2, PhoenixRevokeConsentProvider phoenixRevokeConsentProvider, Yi.O5Z56VT6.MY3jR mY3jR, EventPubSubManager eventPubSubManager) {
                        this.eszJ2B0a = phoenixContainerActivity;
                        this.aXYSYCVY = aAnYcst;
                        this.eLbhX59K = str;
                        this.zDWsfFRp = str2;
                        this.ivfTYNl = phoenixRevokeConsentProvider;
                        this.osx7Pl0E = mY3jR;
                        this.dUI84 = eventPubSubManager;
                    }

                    @Override // net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProvider.RevokeConsentProviderListener
                    public void getConsentData(boolean z10, boolean z11, String str) throws JSONException {
                        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                        ycaGN.eszJ2B0a(this.eszJ2B0a.log_tag, "onConsentRevoked: " + z11);
                        if (!z11) {
                            Si.AAnYcst aAnYcst = this.aXYSYCVY;
                            if (aAnYcst != null) {
                                PhoenixContainerActivity phoenixContainerActivity = this.eszJ2B0a;
                                aAnYcst.aXYSYCVY();
                                phoenixContainerActivity.mEx3H(str);
                                return;
                            } else {
                                PhoenixContainerActivity phoenixContainerActivity2 = this.eszJ2B0a;
                                if (phoenixContainerActivity2.nQhc4EwB(this.dUI84)) {
                                    phoenixContainerActivity2.lCjgB6Qn();
                                    phoenixContainerActivity2.mEx3H(str);
                                    return;
                                }
                                return;
                            }
                        }
                        Si.AAnYcst aAnYcst2 = this.aXYSYCVY;
                        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = null;
                        if (aAnYcst2 != null) {
                            aAnYcst2.eLbhX59K();
                            PhoenixContainerActivityViewModel phoenixContainerActivityViewModel2 = this.eszJ2B0a.phoenixContainerActivityViewModel;
                            if (phoenixContainerActivityViewModel2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
                            } else {
                                phoenixContainerActivityViewModel = phoenixContainerActivityViewModel2;
                            }
                            phoenixContainerActivityViewModel.fxjjp3L(true);
                            this.eszJ2B0a.rVVCuD(this.eLbhX59K);
                            this.eszJ2B0a.jbJcSKo(this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E);
                            return;
                        }
                        Yi.O5Z56VT6.MY3jR mY3jR = this.osx7Pl0E;
                        if (mY3jR != null) {
                            mY3jR.uYRSwDm(true);
                        }
                        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel3 = this.eszJ2B0a.phoenixContainerActivityViewModel;
                        if (phoenixContainerActivityViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
                            phoenixContainerActivityViewModel3 = null;
                        }
                        phoenixContainerActivityViewModel3.fxjjp3L(true);
                        if (this.eszJ2B0a.nQhc4EwB(this.dUI84)) {
                            this.eszJ2B0a.fl0uGCpi(this.osx7Pl0E, this.dUI84);
                            return;
                        }
                        String str2 = this.eszJ2B0a.log_tag;
                        Yi.O5Z56VT6.MY3jR mY3jR2 = this.osx7Pl0E;
                        ycaGN.eszJ2B0a(str2, "Consent revoked successfully: " + (mY3jR2 != null ? mY3jR2.d3penA() : null));
                        this.eszJ2B0a.rVVCuD(this.eLbhX59K);
                        this.eszJ2B0a.jbJcSKo(this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E);
                    }
                }

                public C1846MY3jR(PhoenixContainerActivity phoenixContainerActivity, PhoenixRevokeConsentProvider phoenixRevokeConsentProvider, String str, Si.AAnYcst aAnYcst, String str2, String str3, Yi.O5Z56VT6.MY3jR mY3jR, EventPubSubManager eventPubSubManager) {
                    this.eszJ2B0a = phoenixContainerActivity;
                    this.aXYSYCVY = phoenixRevokeConsentProvider;
                    this.eLbhX59K = str;
                    this.zDWsfFRp = aAnYcst;
                    this.ivfTYNl = str2;
                    this.osx7Pl0E = str3;
                    this.dUI84 = mY3jR;
                    this.oZ7qYn = eventPubSubManager;
                }

                @Override // net.one97.paytm.phoenix.ui.PhoenixContainerActivity.AAnYcst
                public void aXYSYCVY() {
                    net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.eszJ2B0a.log_tag, "onConsentRevoked:");
                    PhoenixRevokeConsentProvider phoenixRevokeConsentProvider = this.aXYSYCVY;
                    String str = this.eLbhX59K;
                    PhoenixContainerActivity phoenixContainerActivity = this.eszJ2B0a;
                    phoenixRevokeConsentProvider.updateConsentStatus(str, phoenixContainerActivity, false, new C1847MY3jR(phoenixContainerActivity, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, phoenixRevokeConsentProvider, this.dUI84, this.oZ7qYn));
                }

                @Override // net.one97.paytm.phoenix.ui.PhoenixContainerActivity.AAnYcst
                public void eszJ2B0a() {
                    Si.AAnYcst aAnYcst = this.zDWsfFRp;
                    if (aAnYcst != null) {
                        aAnYcst.eszJ2B0a();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PhoenixContainerActivity phoenixContainerActivity, boolean z10, boolean z11, Si.AAnYcst aAnYcst, String str, PhoenixRevokeConsentProvider phoenixRevokeConsentProvider, String str2, String str3, Yi.O5Z56VT6.MY3jR mY3jR, EventPubSubManager eventPubSubManager, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = phoenixContainerActivity;
                this.$isConsentStatus = z10;
                this.$isApiSuccess = z11;
                this.$merchantLogoutHelper = aAnYcst;
                this.$errorCode = str;
                this.$revokeConsentProvider = phoenixRevokeConsentProvider;
                this.$clientId = str2;
                this.$url = str3;
                this.$containerData = mY3jR;
                this.$pubSubManager = eventPubSubManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$isConsentStatus, this.$isApiSuccess, this.$merchantLogoutHelper, this.$errorCode, this.$revokeConsentProvider, this.$clientId, this.$url, this.$containerData, this.$pubSubManager, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String string;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    PhoenixContainerActivity phoenixContainerActivity = this.this$0;
                    this.label = 1;
                    obj = phoenixContainerActivity.pJRO5(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Yi.O5Z56VT6.MY3jR mY3jR = (Yi.O5Z56VT6.MY3jR) obj;
                if (mY3jR == null || (string = mY3jR.wtGiK9b()) == null) {
                    string = this.this$0.getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_this_app);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                String str = string;
                net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                ycaGN.eszJ2B0a(this.this$0.log_tag, "getConsentDataForMerchant: " + this.$isConsentStatus + " " + this.$isApiSuccess);
                if (!this.$isApiSuccess) {
                    Si.AAnYcst aAnYcst = this.$merchantLogoutHelper;
                    if (aAnYcst != null) {
                        aAnYcst.aXYSYCVY();
                    }
                    this.this$0.pLwVUFgf(this.$errorCode);
                } else if (!this.$isConsentStatus) {
                    ycaGN.eszJ2B0a(this.this$0.log_tag, "isConsentFlow: " + this.$isConsentStatus);
                    Si.AAnYcst aAnYcst2 = this.$merchantLogoutHelper;
                    if (aAnYcst2 != null) {
                        aAnYcst2.zDWsfFRp();
                    }
                    this.this$0.fNlKEW8(str);
                    PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.this$0.phoenixContainerActivityViewModel;
                    if (phoenixContainerActivityViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
                        phoenixContainerActivityViewModel = null;
                    }
                    phoenixContainerActivityViewModel.fxjjp3L(true);
                } else if (!this.this$0.isFinishing() && !this.this$0.getSupportFragmentManager().tV9jQB5()) {
                    net.one97.paytm.phoenix.RevokeConsent.AAnYcst aAnYcstEszJ2B0a = net.one97.paytm.phoenix.RevokeConsent.AAnYcst.INSTANCE.eszJ2B0a(new C1846MY3jR(this.this$0, this.$revokeConsentProvider, this.$clientId, this.$merchantLogoutHelper, this.$url, str, this.$containerData, this.$pubSubManager));
                    aAnYcstEszJ2B0a.setCancelable(false);
                    aAnYcstEszJ2B0a.show(this.this$0.getSupportFragmentManager(), aAnYcstEszJ2B0a.getTag());
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public LNd998w(Si.AAnYcst aAnYcst, PhoenixRevokeConsentProvider phoenixRevokeConsentProvider, String str, String str2, Yi.O5Z56VT6.MY3jR mY3jR, EventPubSubManager eventPubSubManager) {
            this.aXYSYCVY = aAnYcst;
            this.eLbhX59K = phoenixRevokeConsentProvider;
            this.zDWsfFRp = str;
            this.ivfTYNl = str2;
            this.osx7Pl0E = mY3jR;
            this.dUI84 = eventPubSubManager;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProvider.RevokeConsentProviderListener
        public void getConsentData(boolean z10, boolean z11, String str) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(PhoenixContainerActivity.this), null, null, new MY3jR(PhoenixContainerActivity.this, z10, z11, this.aXYSYCVY, str, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, null), 3, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public Lx1jI(Function1 function) {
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

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.ui.PhoenixContainerActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: net.one97.paytm.phoenix.ui.PhoenixContainerActivity$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1848MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $appUniqueId;
            final /* synthetic */ String $deeplink;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1848MY3jR(String str, String str2, Continuation<? super C1848MY3jR> continuation) {
                super(2, continuation);
                this.$appUniqueId = str;
                this.$deeplink = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1848MY3jR(this.$appUniqueId, this.$deeplink, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PhoenixLaunchAppDataProvider phoenixLaunchAppDataProvider = (PhoenixLaunchAppDataProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixLaunchAppDataProvider.class.getName());
                if (phoenixLaunchAppDataProvider != null) {
                    phoenixLaunchAppDataProvider.getAppData(this.$appUniqueId, this.$deeplink);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1848MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Context context, String str, String str2, Bundle bundle, PhoenixLaunchAnalytics phoenixLaunchAnalytics, String appUniqueId, List list, List list2, boolean z10) {
            String string;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
            net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            ycaGN.eszJ2B0a("PhoenixContainerActivity", "startMe: Initializing PhoenixContainerActivity appId=" + appUniqueId + " url=" + str + " deeplink=" + str2);
            String str3 = null;
            if (str == null || StringsKt.isBlank(str)) {
                ycaGN.eszJ2B0a("PhoenixContainerActivity", "startMe: URL is blank, fetching app data from provider for appId=" + appUniqueId);
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new C1848MY3jR(appUniqueId, str2, null), 3, null);
            }
            if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
                if (!StringsKt.startsWith$default(string, "http://", false, 2, (Object) null) && !StringsKt.startsWith$default(string, "https://", false, 2, (Object) null)) {
                    string = net.one97.paytm.phoenix.util.UvR31Td.dUI84(string);
                }
                str3 = string;
            }
            ycaGN.eszJ2B0a("PhoenixContainerActivity", "startMe: Creating intent for PhoenixContainerActivity");
            Intent intent = new Intent(context, (Class<?>) PhoenixContainerActivity.class);
            boolean z11 = context instanceof Activity;
            if (!z11) {
                intent.addFlags(268435456);
                ycaGN.eszJ2B0a("PhoenixManager", "Intent flag added: FLAG_ACTIVITY_NEW_TASK");
            } else if (PhoenixCommonUtils.eszJ2B0a.zlPyDfl("FORWARD_CONTEXT_FOR_NEW_TASK", bundle)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    intent.removeFlags(268435456);
                    ycaGN.eszJ2B0a("PhoenixManager", "Intent flag removed forcefully: FLAG_ACTIVITY_NEW_TASK,flag value" + intent.getFlags());
                } else {
                    Si.MY3jR.eszJ2B0a(intent, 268435456);
                    ycaGN.eszJ2B0a("PhoenixManager", "Intent flag removed forcefully in android 7: FLAG_ACTIVITY_NEW_TASK ,flag value" + intent.getFlags());
                }
            }
            if (phoenixLaunchAnalytics != null) {
                intent.putExtra("phoenixLaunchAnalytics", phoenixLaunchAnalytics);
            }
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            if (phoenixCommonUtils.zlPyDfl("ACTIVITY_FORWARD_RESULT", bundle)) {
                if (z11 && phoenixCommonUtils.zlPyDfl("FORWARD_CONTEXT_FOR_NEW_TASK", bundle)) {
                    intent.setFlags(33554432);
                    ycaGN.eszJ2B0a("PhoenixManager", "Intent flag set, not just added: KEY_ACTIVITY_FORWARD_RESULT");
                } else {
                    intent.addFlags(33554432);
                    ycaGN.eszJ2B0a("PhoenixManager", "Intent flag added: FLAG_ACTIVITY_FORWARD_RESULT");
                }
            }
            ycaGN.eszJ2B0a("PhoenixManager", "context is Activity = " + z11 + ", intent.flags = " + intent.getFlags());
            String strEszJ2B0a = Ri.AAnYcst.eszJ2B0a.eszJ2B0a(appUniqueId, list, list2);
            intent.putExtras(bundle);
            intent.putExtra("ContainerTempPluginProviderKey", strEszJ2B0a);
            intent.putExtra("url_asset_path", str3);
            intent.putExtra("appUniqueId", appUniqueId);
            intent.putExtra(KYCConstants.EXTRA_DEEPLINK_DATA, str2);
            intent.putExtra("isTransparentActivity", z10);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoenixContainerActivity.this.j22Ow9vN(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PhoenixContainerActivity this$0;

            /* JADX INFO: renamed from: net.one97.paytm.phoenix.ui.PhoenixContainerActivity$NUIvmoc$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1849MY3jR extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ PhoenixContainerActivity this$0;

                /* JADX INFO: renamed from: net.one97.paytm.phoenix.ui.PhoenixContainerActivity$NUIvmoc$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1850MY3jR implements kotlinx.coroutines.flow.JQAVH {
                    public final /* synthetic */ PhoenixContainerActivity njNibPNp;

                    public C1850MY3jR(PhoenixContainerActivity phoenixContainerActivity) {
                        this.njNibPNp = phoenixContainerActivity;
                    }

                    @Override // kotlinx.coroutines.flow.JQAVH
                    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(PhoenixTitleBarPluginEvent phoenixTitleBarPluginEvent, Continuation continuation) {
                        Object objWF4dOnYr = this.njNibPNp.wF4dOnYr(phoenixTitleBarPluginEvent, continuation);
                        return objWF4dOnYr == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWF4dOnYr : Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1849MY3jR(PhoenixContainerActivity phoenixContainerActivity, Continuation<? super C1849MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = phoenixContainerActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1849MY3jR(this.this$0, continuation);
                }

                /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
                
                    if (r5.collect(r3, r4) == r0) goto L20;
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
                        goto L50
                    L12:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r0)
                        throw r5
                    L1a:
                        kotlin.ResultKt.throwOnFailure(r5)
                        goto L38
                    L1e:
                        kotlin.ResultKt.throwOnFailure(r5)
                        net.one97.paytm.phoenix.ui.PhoenixContainerActivity r5 = r4.this$0
                        net.one97.paytm.phoenix.ui.PhoenixContainerActivityViewModel r5 = net.one97.paytm.phoenix.ui.PhoenixContainerActivity.rNBr2J6(r5)
                        if (r5 != 0) goto L2f
                        java.lang.String r5 = "phoenixContainerActivityViewModel"
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                        r5 = 0
                    L2f:
                        r4.label = r3
                        java.lang.Object r5 = r5.vZ7b2(r4)
                        if (r5 != r0) goto L38
                        goto L4f
                    L38:
                        net.one97.paytm.phoenix.domainLayer.XbU7b r5 = (net.one97.paytm.phoenix.domainLayer.XbU7b) r5
                        if (r5 == 0) goto L50
                        net.one97.paytm.phoenix.ui.PhoenixContainerActivity r1 = r4.this$0
                        kotlinx.coroutines.flow.HicDZW r5 = r5.aXYSYCVY()
                        net.one97.paytm.phoenix.ui.PhoenixContainerActivity$NUIvmoc$MY3jR$MY3jR$MY3jR r3 = new net.one97.paytm.phoenix.ui.PhoenixContainerActivity$NUIvmoc$MY3jR$MY3jR$MY3jR
                        r3.<init>(r1)
                        r4.label = r2
                        java.lang.Object r5 = r5.collect(r3, r4)
                        if (r5 != r0) goto L50
                    L4f:
                        return r0
                    L50:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.ui.PhoenixContainerActivity.NUIvmoc.MY3jR.C1849MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1849MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PhoenixContainerActivity phoenixContainerActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = phoenixContainerActivity;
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
                    C1849MY3jR c1849MY3jR = new C1849MY3jR(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.HicDZW.dUI84(mNBndCn2fu, c1849MY3jR, this) == coroutine_suspended) {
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

        public NUIvmoc(Continuation<? super NUIvmoc> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoenixContainerActivity.this.new NUIvmoc(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0065  */
        /* JADX WARN: Code duplicated, block: B:31:0x0070  */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x007f, code lost:
        
            if (androidx.lifecycle.YcaGN.aXYSYCVY(r9, r1, r4, r8) == r0) goto L33;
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
                r2 = 0
                r3 = 5
                r4 = 4
                r5 = 3
                r6 = 2
                r7 = 1
                if (r1 == 0) goto L35
                if (r1 == r7) goto L31
                if (r1 == r6) goto L2d
                if (r1 == r5) goto L29
                if (r1 == r4) goto L25
                if (r1 != r3) goto L1d
                kotlin.ResultKt.throwOnFailure(r9)
                goto L82
            L1d:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L25:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L70
            L29:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L65
            L2d:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L5a
            L31:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L4f
            L35:
                kotlin.ResultKt.throwOnFailure(r9)
                net.one97.paytm.phoenix.ui.PhoenixContainerActivity r9 = net.one97.paytm.phoenix.ui.PhoenixContainerActivity.this
                net.one97.paytm.phoenix.ui.PhoenixContainerActivityViewModel r9 = net.one97.paytm.phoenix.ui.PhoenixContainerActivity.rNBr2J6(r9)
                if (r9 != 0) goto L46
                java.lang.String r9 = "phoenixContainerActivityViewModel"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r9)
                r9 = r2
            L46:
                r8.label = r7
                java.lang.Object r9 = r9.hdY4U1I(r8)
                if (r9 != r0) goto L4f
                goto L81
            L4f:
                net.one97.paytm.phoenix.ui.PhoenixContainerActivity r9 = net.one97.paytm.phoenix.ui.PhoenixContainerActivity.this
                r8.label = r6
                java.lang.Object r9 = r9.rnrPz2FW(r8)
                if (r9 != r0) goto L5a
                goto L81
            L5a:
                net.one97.paytm.phoenix.ui.PhoenixContainerActivity r9 = net.one97.paytm.phoenix.ui.PhoenixContainerActivity.this
                r8.label = r5
                java.lang.Object r9 = r9.xcLzV(r8)
                if (r9 != r0) goto L65
                goto L81
            L65:
                net.one97.paytm.phoenix.ui.PhoenixContainerActivity r9 = net.one97.paytm.phoenix.ui.PhoenixContainerActivity.this
                r8.label = r4
                java.lang.Object r9 = r9.yfybksym(r8)
                if (r9 != r0) goto L70
                goto L81
            L70:
                net.one97.paytm.phoenix.ui.PhoenixContainerActivity r9 = net.one97.paytm.phoenix.ui.PhoenixContainerActivity.this
                androidx.lifecycle.VI3TfJlk$AAnYcst r1 = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED
                net.one97.paytm.phoenix.ui.PhoenixContainerActivity$NUIvmoc$MY3jR r4 = new net.one97.paytm.phoenix.ui.PhoenixContainerActivity$NUIvmoc$MY3jR
                r4.<init>(r9, r2)
                r8.label = r3
                java.lang.Object r9 = androidx.lifecycle.YcaGN.aXYSYCVY(r9, r1, r4, r8)
                if (r9 != r0) goto L82
            L81:
                return r0
            L82:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.ui.PhoenixContainerActivity.NUIvmoc.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((NUIvmoc) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public O5Z56VT6(Continuation<? super O5Z56VT6> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoenixContainerActivity.this.rnrPz2FW(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoenixContainerActivity.this.lMYBjm1Z(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        int label;

        public SFMiYa(Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoenixContainerActivity.this.new SFMiYa(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PhoenixContainerActivity phoenixContainerActivity = PhoenixContainerActivity.this;
                this.label = 1;
                obj = phoenixContainerActivity.pJRO5(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Yi.O5Z56VT6.MY3jR mY3jR = (Yi.O5Z56VT6.MY3jR) obj;
            if (mY3jR == null || !mY3jR.zgyCN88q()) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(PhoenixContainerActivity.this.log_tag, "setScreenMode: Screen security not required");
            } else {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(PhoenixContainerActivity.this.log_tag, "setScreenMode: Setting FLAG_SECURE for secure screen mode");
                PhoenixContainerActivity.this.getWindow().setFlags(8192, 8192);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public U080F(Continuation<? super U080F> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoenixContainerActivity.this.jpIDt(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public VI3TfJlk(Continuation<? super VI3TfJlk> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoenixContainerActivity.this.rezJjFJo(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public VVpVRy(Continuation<? super VVpVRy> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoenixContainerActivity.this.idA9qq(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoenixContainerActivity.this.new W7Cnq5(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:42:0x00de  */
        /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PhoenixMiniAppDialogItems phoenixMiniAppDialogItemsAjI4U;
            PhoenixContainerActivity phoenixContainerActivity;
            String strJdF33N;
            EventPubSubManager eventPubSubManager;
            net.one97.paytm.phoenix.MenuDialog.N1vNRFSd n1vNRFSd;
            net.one97.paytm.phoenix.MenuDialog.N1vNRFSd n1vNRFSd2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PhoenixContainerActivity phoenixContainerActivity2 = PhoenixContainerActivity.this;
                this.label = 1;
                obj = phoenixContainerActivity2.pJRO5(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                phoenixContainerActivity = (PhoenixContainerActivity) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            eventPubSubManager = (EventPubSubManager) obj;
            if (eventPubSubManager != null && (n1vNRFSd2 = phoenixContainerActivity.menuDialogFragment) != null) {
                n1vNRFSd2.kizXFy(eventPubSubManager);
            }
            n1vNRFSd = phoenixContainerActivity.menuDialogFragment;
            if (n1vNRFSd != null) {
                FragmentManager supportFragmentManager = phoenixContainerActivity.getSupportFragmentManager();
                net.one97.paytm.phoenix.MenuDialog.N1vNRFSd n1vNRFSd3 = phoenixContainerActivity.menuDialogFragment;
                n1vNRFSd.show(supportFragmentManager, n1vNRFSd3 != null ? n1vNRFSd3.getTag() : null);
            }
            return Unit.INSTANCE;
            Yi.O5Z56VT6.MY3jR mY3jR = (Yi.O5Z56VT6.MY3jR) obj;
            ArrayList arrayList = new ArrayList();
            String string = PhoenixContainerActivity.this.getResources().getString(net.one97.paytm.phoenix.XR9Xco.invite_friends);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            PhoenixMenuDialogItems phoenixMenuDialogItems = new PhoenixMenuDialogItems(1, "", string);
            String string2 = PhoenixContainerActivity.this.getResources().getString(net.one97.paytm.phoenix.XR9Xco.add_to_homescreen);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            PhoenixMenuDialogItems phoenixMenuDialogItems2 = new PhoenixMenuDialogItems(2, "", string2);
            String string3 = PhoenixContainerActivity.this.getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_logout);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            PhoenixMenuDialogItems phoenixMenuDialogItems3 = new PhoenixMenuDialogItems(3, "", string3);
            arrayList.add(phoenixMenuDialogItems);
            if (Build.VERSION.SDK_INT >= 25) {
                arrayList.add(phoenixMenuDialogItems2);
            }
            if (mY3jR != null && (strJdF33N = mY3jR.jdF33N()) != null && StringsKt.equals(strJdF33N, "EXTERNAL_TRANSACTIONAL", true)) {
                arrayList.add(phoenixMenuDialogItems3);
            }
            PhoenixContainerActivity phoenixContainerActivity3 = PhoenixContainerActivity.this;
            if (mY3jR != null && (phoenixMiniAppDialogItemsAjI4U = mY3jR.ajI4U()) != null) {
                if (!arrayList.isEmpty()) {
                    phoenixContainerActivity3.menuDialogFragment = net.one97.paytm.phoenix.MenuDialog.N1vNRFSd.INSTANCE.eszJ2B0a(phoenixMiniAppDialogItemsAjI4U, arrayList);
                    PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = phoenixContainerActivity3.phoenixContainerActivityViewModel;
                    if (phoenixContainerActivityViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
                        phoenixContainerActivityViewModel = null;
                    }
                    this.L$0 = phoenixContainerActivity3;
                    this.label = 2;
                    obj = phoenixContainerActivityViewModel.pYrsb(this);
                    if (obj != coroutine_suspended) {
                        phoenixContainerActivity = phoenixContainerActivity3;
                        eventPubSubManager = (EventPubSubManager) obj;
                        if (eventPubSubManager != null) {
                            n1vNRFSd2.kizXFy(eventPubSubManager);
                        }
                        n1vNRFSd = phoenixContainerActivity.menuDialogFragment;
                        if (n1vNRFSd != null) {
                            FragmentManager supportFragmentManager2 = phoenixContainerActivity.getSupportFragmentManager();
                            net.one97.paytm.phoenix.MenuDialog.N1vNRFSd n1vNRFSd4 = phoenixContainerActivity.menuDialogFragment;
                            n1vNRFSd.show(supportFragmentManager2, n1vNRFSd4 != null ? n1vNRFSd4.getTag() : null);
                        }
                    }
                    return coroutine_suspended;
                }
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(phoenixContainerActivity3.log_tag, "menu dialog items list size is 0");
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoenixContainerActivity.this.wF4dOnYr(null, this);
        }
    }

    public static final void a3NdtE(PhoenixContainerActivity phoenixContainerActivity, View view) {
        phoenixContainerActivity.cVesuPTl();
    }

    public static final Unit b1ifR025(PhoenixContainerActivity phoenixContainerActivity, Si.O5Z56VT6 o5z56vt6, String str) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(phoenixContainerActivity), null, null, phoenixContainerActivity.new GU39Hcg(o5z56vt6, str, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit d2pAT(PhoenixContainerActivity phoenixContainerActivity, Integer num) {
        Intrinsics.checkNotNull(num);
        phoenixContainerActivity.fUgw8K(num.intValue());
        return Unit.INSTANCE;
    }

    public static final void gYrer6(PhoenixContainerActivity phoenixContainerActivity, View view) {
        phoenixContainerActivity.onBackPressed();
    }

    public static final void hbAvDA5(PhoenixContainerActivity phoenixContainerActivity, View view) {
        phoenixContainerActivity.softwareBackClicked = true;
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = phoenixContainerActivity.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
            phoenixContainerActivityViewModel = null;
        }
        phoenixContainerActivityViewModel.finishActivity(true);
    }

    public static /* synthetic */ void iKLSkMU1(PhoenixContainerActivity phoenixContainerActivity, Integer num, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        phoenixContainerActivity.qfNLGfG(num, z10);
    }

    private final void initObservers() {
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel2 = null;
        if (phoenixContainerActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
            phoenixContainerActivityViewModel = null;
        }
        phoenixContainerActivityViewModel.getBackPress().observe(t6vEnjR(), new Lx1jI(new Function1() { // from class: net.one97.paytm.phoenix.ui.Q5YIo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixContainerActivity.jLPNJQ(this.njNibPNp, (PhoenixRetryModel) obj);
            }
        }));
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel3 = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
            phoenixContainerActivityViewModel3 = null;
        }
        phoenixContainerActivityViewModel3.getFinishActivity().observe(t6vEnjR(), new Lx1jI(new Function1() { // from class: net.one97.paytm.phoenix.ui.FtRxP0tp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixContainerActivity.x1WJE9FH(this.njNibPNp, (Boolean) obj);
            }
        }));
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel4 = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
            phoenixContainerActivityViewModel4 = null;
        }
        phoenixContainerActivityViewModel4.getProgressBarProgress().observe(t6vEnjR(), new Lx1jI(new Function1() { // from class: net.one97.paytm.phoenix.ui.PNhZ1c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixContainerActivity.d2pAT(this.njNibPNp, (Integer) obj);
            }
        }));
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel5 = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
            phoenixContainerActivityViewModel5 = null;
        }
        phoenixContainerActivityViewModel5.getProgressBarVisibility().observe(t6vEnjR(), new Lx1jI(new Function1() { // from class: net.one97.paytm.phoenix.ui.VaiTyLF
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixContainerActivity.kZTVc(this.njNibPNp, (Boolean) obj);
            }
        }));
        this.setupUiJob = loUCr();
        androidx.activity.AfGFIA.aXYSYCVY(getOnBackPressedDispatcher(), t6vEnjR(), false, new Function1() { // from class: net.one97.paytm.phoenix.ui.ROakya
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixContainerActivity.jMJwZ(this.njNibPNp, (androidx.activity.ZKBAd) obj);
            }
        }, 2, null);
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel6 = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
        } else {
            phoenixContainerActivityViewModel2 = phoenixContainerActivityViewModel6;
        }
        phoenixContainerActivityViewModel2.getGetConsentDataForMerchant().observe(t6vEnjR(), new Lx1jI(new Function1() { // from class: net.one97.paytm.phoenix.ui.CPitRVD
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixContainerActivity.qOG2riO(this.njNibPNp, (Si.O5Z56VT6) obj);
            }
        }));
    }

    public static final Unit jLPNJQ(PhoenixContainerActivity phoenixContainerActivity, PhoenixRetryModel phoenixRetryModel) {
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(phoenixContainerActivity.log_tag, "backPress observer: activity} " + phoenixRetryModel);
        if (phoenixRetryModel != null) {
            super.onBackPressed();
        } else {
            ycaGN.eszJ2B0a(phoenixContainerActivity.log_tag, "backPress: " + phoenixRetryModel);
        }
        return Unit.INSTANCE;
    }

    public static final Unit jMJwZ(PhoenixContainerActivity phoenixContainerActivity, androidx.activity.ZKBAd addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        addCallback.setEnabled(false);
        phoenixContainerActivity.getOnBackPressedDispatcher().q1ORKN();
        return Unit.INSTANCE;
    }

    public static final Unit kZTVc(PhoenixContainerActivity phoenixContainerActivity, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        phoenixContainerActivity.vuQglJb(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static final void ngYtJ1cC(Yi.O5Z56VT6.MY3jR mY3jR, PhoenixContainerActivity phoenixContainerActivity, View view) {
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItemsAjI4U = mY3jR != null ? mY3jR.ajI4U() : null;
        if ((phoenixMiniAppDialogItemsAjI4U != null ? phoenixMiniAppDialogItemsAjI4U.getShortlable() : null) == null) {
            if ((phoenixMiniAppDialogItemsAjI4U != null ? phoenixMiniAppDialogItemsAjI4U.getLongLable() : null) == null) {
                if ((phoenixMiniAppDialogItemsAjI4U != null ? phoenixMiniAppDialogItemsAjI4U.getDeeplink() : null) == null) {
                    return;
                }
            }
        }
        phoenixContainerActivity.v5dmPkk();
    }

    private final void pnM8H() {
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
            phoenixContainerActivityViewModel = null;
        }
        phoenixContainerActivityViewModel.lLajV96G();
    }

    public static final void qH1ZRC(PhoenixContainerActivity phoenixContainerActivity, View view) {
        phoenixContainerActivity.cVesuPTl();
    }

    public static final Unit qOG2riO(final PhoenixContainerActivity phoenixContainerActivity, final Si.O5Z56VT6 o5z56vt6) {
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = phoenixContainerActivity.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
            phoenixContainerActivityViewModel = null;
        }
        phoenixContainerActivityViewModel.xaBTL6e(new Function1() { // from class: net.one97.paytm.phoenix.ui.IJQvNt
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixContainerActivity.b1ifR025(this.njNibPNp, o5z56vt6, (String) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void rIHX3(PhoenixContainerActivity phoenixContainerActivity, Integer num, Integer num2, Context context, int i10, Object obj) {
        Context context2 = context;
        if ((i10 & 4) != 0) {
            context2 = phoenixContainerActivity;
        }
        phoenixContainerActivity.utI2b6(num, num2, context2);
    }

    public static final androidx.core.view.HTDmd ut8kMkOs(Yi.O5Z56VT6.MY3jR mY3jR, PhoenixContainerActivity phoenixContainerActivity, View view, androidx.core.view.HTDmd insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        boolean z10 = false;
        int iELbhX59K = insets.jAM6dcNA(androidx.core.view.HTDmd.VI3TfJlk.eLbhX59K()) ? androidx.core.view.HTDmd.VI3TfJlk.eLbhX59K() : 0;
        int iOZ7qYn = androidx.core.view.HTDmd.VI3TfJlk.oZ7qYn();
        int iOsx7Pl0E = androidx.core.view.HTDmd.VI3TfJlk.osx7Pl0E();
        boolean z11 = mY3jR != null && mY3jR.pv6OM();
        boolean z12 = mY3jR != null && mY3jR.pGHyP();
        if (mY3jR != null && mY3jR.rCZ0V()) {
            z10 = true;
        }
        if (z11 || z12) {
            iELbhX59K |= iOZ7qYn;
        } else {
            if (net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.rjljd6i()) {
                phoenixContainerActivity.njNibPNp();
            } else {
                phoenixContainerActivity.getWindow().setFlags(67108864, 67108864);
            }
            if (!z10) {
                iELbhX59K |= iOsx7Pl0E;
            }
        }
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = insets.osx7Pl0E(iELbhX59K);
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdOsx7Pl0E, "getInsets(...)");
        phoenixContainerActivity.nimiGA(n1vNRFSdOsx7Pl0E.aXYSYCVY);
        phoenixContainerActivity.fuOP47Cb().gmzPK.setPadding(n1vNRFSdOsx7Pl0E.eszJ2B0a, n1vNRFSdOsx7Pl0E.aXYSYCVY, n1vNRFSdOsx7Pl0E.eLbhX59K, n1vNRFSdOsx7Pl0E.zDWsfFRp);
        return insets;
    }

    public static final Unit x1WJE9FH(PhoenixContainerActivity phoenixContainerActivity, Boolean bool) {
        if (bool.booleanValue()) {
            phoenixContainerActivity.finish();
        } else {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(phoenixContainerActivity.log_tag, "finish activity is false: " + bool);
        }
        return Unit.INSTANCE;
    }

    private final void xDFeab8G() {
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        if (phoenixCommonUtils.cn2fu()) {
            phoenixCommonUtils.nZaGFW(false);
            aedbszp.MY3jR.aXYSYCVY(this).zDWsfFRp(new Intent("PHOENIX_EXIT_SESSION_INTENT"));
        }
        aedbszp.MY3jR.aXYSYCVY(this).eLbhX59K(this.listener, new IntentFilter("PHOENIX_EXIT_SESSION_INTENT"));
    }

    public final void aYNvW(boolean isLight) {
        new PxxW8Q1(getWindow(), getWindow().getDecorView()).zDWsfFRp(isLight);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(newBase);
        ssvz6b3.MY3jR.eszJ2B0a(this);
        ssvz6b3.MY3jR.aXYSYCVY(this);
    }

    public final void bHQIPFRl(Integer color) {
        if (color != null) {
            fuOP47Cb().zYD7SXW6.vskcqLTQ.setBackgroundColor(color.intValue());
        }
    }

    public final void cVesuPTl() {
        finish();
    }

    public final void catQJwg(boolean showStatusBar) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.log_tag, "showStatusBar: " + showStatusBar);
        if (showStatusBar) {
            return;
        }
        getWindow().setFlags(RedirectTrail.MAX_SERIALIZED_LEN, RedirectTrail.MAX_SERIALIZED_LEN);
    }

    public final void dJso1() {
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.log_tag, "initViewModel: Initializing PhoenixContainerActivityViewModel");
        this.phoenixContainerActivityViewModel = (PhoenixContainerActivityViewModel) new androidx.lifecycle.KpPYc30(this).eszJ2B0a(PhoenixContainerActivityViewModel.class);
        ycaGN.eszJ2B0a(this.log_tag, "initViewModel: ViewModel initialized successfully");
    }

    public final void dUMDR3(int color) {
        if (net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.rjljd6i()) {
            kbvYIwF(color);
            return;
        }
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(color);
        }
    }

    public final void e6J7pX(BottomNavigationBarConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.log_tag, "handleBottomNavigationBarConfig: config=" + config);
        getWindow().setNavigationBarColor(config.getBottomBarColor());
        aYNvW(config.getLightBottomBar());
        pWVfDNv(config.getLightBottomBar());
    }

    public final void ekiPo(boolean showMenuButton) {
        fuOP47Cb().zYD7SXW6.zYD7SXW6.setVisibility(showMenuButton ? 0 : 8);
    }

    public final void fNlKEW8(String appName1) {
        Intrinsics.checkNotNullParameter(appName1, "appName1");
        String string = getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_not_loggedin);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(string, Arrays.copyOf(new Object[]{appName1}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Toast.makeText(this, str, 1).show();
    }

    public final void fUgw8K(int progress) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.log_tag, "handleProgressBarProgress: progress=" + progress);
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setProgress(progress);
        }
    }

    public final void fl0uGCpi(Yi.O5Z56VT6.MY3jR containerData, EventPubSubManager pubSubManager) throws JSONException {
        net.one97.paytm.phoenix.RevokeConsent.MY3jR.eszJ2B0a.eLbhX59K(p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY, new Bv3FS(pubSubManager, containerData));
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
            phoenixContainerActivityViewModel = null;
        }
        phoenixContainerActivityViewModel.startLoading(new PhoenixLoaderUIConfig(0, false, false, null, 0.0f, null, 0.0f, null, 254, null));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", "true");
        PhoenixManager.sendDataOnSubscribeEvent("paytmRevokeConsent", jSONObject, this);
    }

    public final Li.VI3TfJlk fuOP47Cb() {
        Li.VI3TfJlk vI3TfJlk = this.phoenixContainerActivityBinding;
        if (vI3TfJlk != null) {
            return vI3TfJlk;
        }
        Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityBinding");
        return null;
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

    public final void h8vFiYqL(Zi.SFMiYa deeplinkDataSource) {
        Bundle extras;
        Bundle bundle;
        boolean zRpQQ1bZ = rpQQ1bZ(deeplinkDataSource);
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.log_tag, "setUpTheme: supportForDarkMode=" + zRpQQ1bZ);
        Bundle extras2 = getIntent().getExtras();
        int iM7KrVcu = ((extras2 == null || !extras2.getBoolean("isTransparentActivity")) && ((extras = getIntent().getExtras()) == null || (bundle = extras.getBundle("Phoenix SDK Params")) == null || !bundle.getBoolean("isTransparentActivity"))) ? PhoenixCommonUtils.eszJ2B0a.m7KrVcu(zRpQQ1bZ) : PhoenixCommonUtils.eszJ2B0a.hOK23P5(zRpQQ1bZ);
        setTheme(iM7KrVcu);
        ycaGN.eszJ2B0a(this.log_tag, "setUpTheme: Theme applied successfully. Theme: " + PhoenixCommonUtils.eszJ2B0a.rrOpSI(iM7KrVcu));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object idA9qq(String str, Continuation continuation) {
        VVpVRy vVpVRy;
        PhoenixContainerActivity phoenixContainerActivity;
        if (continuation instanceof VVpVRy) {
            vVpVRy = (VVpVRy) continuation;
            int i10 = vVpVRy.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vVpVRy.label = i10 - Integer.MIN_VALUE;
            } else {
                vVpVRy = new VVpVRy(continuation);
            }
        } else {
            vVpVRy = new VVpVRy(continuation);
        }
        Object objPJRO5 = vVpVRy.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = vVpVRy.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objPJRO5);
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.log_tag, "setBackButtonEnabled " + str);
            vVpVRy.L$0 = this;
            vVpVRy.L$1 = str;
            vVpVRy.label = 1;
            objPJRO5 = pJRO5(vVpVRy);
            if (objPJRO5 == coroutine_suspended) {
                return coroutine_suspended;
            }
            phoenixContainerActivity = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) vVpVRy.L$1;
            phoenixContainerActivity = (PhoenixContainerActivity) vVpVRy.L$0;
            ResultKt.throwOnFailure(objPJRO5);
        }
        Yi.O5Z56VT6.MY3jR mY3jR = (Yi.O5Z56VT6.MY3jR) objPJRO5;
        if (str != null) {
            switch (str.hashCode()) {
                case -1298848381:
                    if (str.equals("enable")) {
                        ActionBar supportActionBar = phoenixContainerActivity.getSupportActionBar();
                        if (supportActionBar != null) {
                            supportActionBar.gA0EO(true);
                        }
                        if (mY3jR != null) {
                            mY3jR.jQ1un5PA(true);
                        }
                    }
                    break;
                case 3202370:
                    if (str.equals("hide")) {
                        ActionBar supportActionBar2 = phoenixContainerActivity.getSupportActionBar();
                        if (supportActionBar2 != null) {
                            supportActionBar2.sMxPLer(false);
                        }
                        ActionBar supportActionBar3 = phoenixContainerActivity.getSupportActionBar();
                        if (supportActionBar3 != null) {
                            supportActionBar3.gA0EO(false);
                        }
                        if (mY3jR != null) {
                            mY3jR.jQ1un5PA(true);
                        }
                    }
                    break;
                case 3529469:
                    if (str.equals("show")) {
                        ActionBar supportActionBar4 = phoenixContainerActivity.getSupportActionBar();
                        if (supportActionBar4 != null) {
                            supportActionBar4.sMxPLer(true);
                        }
                        ActionBar supportActionBar5 = phoenixContainerActivity.getSupportActionBar();
                        if (supportActionBar5 != null) {
                            supportActionBar5.gA0EO(true);
                        }
                        ActionBar supportActionBar6 = phoenixContainerActivity.getSupportActionBar();
                        if (supportActionBar6 != null) {
                            supportActionBar6.wtGiK9b(net.one97.paytm.phoenix.O5Z56VT6.arrow_with_tail_left);
                        }
                        if (mY3jR != null) {
                            mY3jR.jQ1un5PA(true);
                        }
                    }
                    break;
                case 1671308008:
                    if (str.equals("disable")) {
                        ActionBar supportActionBar7 = phoenixContainerActivity.getSupportActionBar();
                        if (supportActionBar7 != null) {
                            supportActionBar7.gA0EO(false);
                        }
                        if (mY3jR != null) {
                            mY3jR.jQ1un5PA(false);
                        }
                    }
                    break;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j22Ow9vN(Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        PhoenixContainerActivity phoenixContainerActivity;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object objPJRO5 = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objPJRO5);
            n1vNRFSd.L$0 = this;
            n1vNRFSd.label = 1;
            objPJRO5 = pJRO5(n1vNRFSd);
            if (objPJRO5 == coroutine_suspended) {
                return coroutine_suspended;
            }
            phoenixContainerActivity = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            phoenixContainerActivity = (PhoenixContainerActivity) n1vNRFSd.L$0;
            ResultKt.throwOnFailure(objPJRO5);
        }
        Yi.O5Z56VT6.MY3jR mY3jR = (Yi.O5Z56VT6.MY3jR) objPJRO5;
        return new nozcevf.LNd998w(phoenixContainerActivity, PhoenixCommonUtils.eszJ2B0a.m7KrVcu(mY3jR != null ? mY3jR.oG3PNj() : false));
    }

    public final void jbJcSKo(String appName1, PhoenixRevokeConsentProvider revokeConsentProvider, Yi.O5Z56VT6.MY3jR containerData) {
        String strFk0tr;
        Intrinsics.checkNotNullParameter(appName1, "appName1");
        Intrinsics.checkNotNullParameter(revokeConsentProvider, "revokeConsentProvider");
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = null;
        try {
            PhoenixContainerActivityViewModel phoenixContainerActivityViewModel2 = this.phoenixContainerActivityViewModel;
            if (phoenixContainerActivityViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
                phoenixContainerActivityViewModel2 = null;
            }
            phoenixContainerActivityViewModel2.vtWRdB6();
        } catch (Exception e10) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("RevokeConsentFlow", "cannot clear cache: " + e10.getMessage());
        }
        if (containerData == null || (strFk0tr = containerData.fk0tr()) == null) {
            strFk0tr = "";
        }
        revokeConsentProvider.clearCacheForMiniApp(strFk0tr, this);
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel3 = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
        } else {
            phoenixContainerActivityViewModel = phoenixContainerActivityViewModel3;
        }
        phoenixContainerActivityViewModel.lAA5v0F();
        String string = getResources().getString(net.one97.paytm.phoenix.XR9Xco.jr_mini_apps_logged_out_of_app);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(string, Arrays.copyOf(new Object[]{appName1}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Toast.makeText(this, str, 1).show();
    }

    public final void jm5yZfKh(String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Li.JmXmcSi jmXmcSi = fuOP47Cb().xINpNt2d;
        jmXmcSi.vskcqLTQ.setVisibility(8);
        jmXmcSi.xINpNt2d.setVisibility(0);
        AppCompatImageView verticalIvToolbarLogo = fuOP47Cb().xINpNt2d.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(verticalIvToolbarLogo, "verticalIvToolbarLogo");
        Resources resources = getResources();
        int dimensionPixelSize = resources != null ? resources.getDimensionPixelSize(net.one97.paytm.phoenix.NUIvmoc.dimen_48dp) : 0;
        Resources resources2 = getResources();
        int dimensionPixelSize2 = resources2 != null ? resources2.getDimensionPixelSize(net.one97.paytm.phoenix.NUIvmoc.dimen_48dp) : 0;
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
            phoenixContainerActivityViewModel = null;
        }
        phoenixContainerActivityViewModel.m8rcW6(dimensionPixelSize, dimensionPixelSize2, verticalIvToolbarLogo, imageUrl);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object jpIDt(Integer num, Continuation continuation) {
        U080F u080f;
        PhoenixContainerActivity phoenixContainerActivity;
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
        Object objPJRO5 = u080f.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = u080f.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objPJRO5);
            u080f.L$0 = this;
            u080f.L$1 = num;
            u080f.label = 1;
            objPJRO5 = pJRO5(u080f);
            if (objPJRO5 == coroutine_suspended) {
                return coroutine_suspended;
            }
            phoenixContainerActivity = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num = (Integer) u080f.L$1;
            phoenixContainerActivity = (PhoenixContainerActivity) u080f.L$0;
            ResultKt.throwOnFailure(objPJRO5);
        }
        Yi.O5Z56VT6.MY3jR mY3jR = (Yi.O5Z56VT6.MY3jR) objPJRO5;
        if (num != null) {
            try {
                int iIntValue = num.intValue();
                Toolbar toolbar = phoenixContainerActivity.toolbar;
                if (toolbar != null) {
                    toolbar.setBackgroundColor(iIntValue);
                }
                if (mY3jR != null && mY3jR.gA0EO()) {
                    phoenixContainerActivity.fuOP47Cb().zYD7SXW6.vskcqLTQ.setBackgroundColor(iIntValue);
                }
            } catch (Exception e10) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY(phoenixContainerActivity.log_tag, String.valueOf(e10.getMessage()));
            }
        }
        return Unit.INSTANCE;
    }

    public final void k1LND7E1(PhoenixTitleBarPluginEvent.ShowTitleBar titleBarEvent) {
        Intrinsics.checkNotNullParameter(titleBarEvent, "titleBarEvent");
        Toolbar toolbar = this.toolbar;
        if (toolbar != null) {
            toolbar.setVisibility(titleBarEvent.getShowTitleBar() ? 0 : 8);
        }
    }

    public final void lCjgB6Qn() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", SDKConstants.FALSE);
        PhoenixManager.sendErrorOnSubscribeEvent("paytmRevokeConsent", jSONObject, this, true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object lMYBjm1Z(String str, String str2, Si.AAnYcst aAnYcst, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        PhoenixContainerActivity phoenixContainerActivity;
        String str3;
        String str4;
        PhoenixRevokeConsentProvider phoenixRevokeConsentProvider;
        Si.AAnYcst aAnYcst2;
        String str5;
        Si.AAnYcst aAnYcst3;
        PhoenixRevokeConsentProvider phoenixRevokeConsentProvider2;
        PhoenixContainerActivity phoenixContainerActivity2;
        Yi.O5Z56VT6.MY3jR mY3jR;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object obj = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PhoenixRevokeConsentProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PhoenixRevokeConsentProvider phoenixRevokeConsentProvider3 = (PhoenixRevokeConsentProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (phoenixRevokeConsentProvider3 == null) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.log_tag, "getConsentDataForMerchant: revokeConsentProvider is null");
                return Unit.INSTANCE;
            }
            rfq3aa8.L$0 = this;
            rfq3aa8.L$1 = str;
            rfq3aa8.L$2 = str2;
            rfq3aa8.L$3 = aAnYcst;
            rfq3aa8.L$4 = phoenixRevokeConsentProvider3;
            rfq3aa8.label = 1;
            Object objPJRO5 = pJRO5(rfq3aa8);
            if (objPJRO5 != coroutine_suspended) {
                phoenixContainerActivity = this;
                str3 = str;
                str4 = str2;
                phoenixRevokeConsentProvider = phoenixRevokeConsentProvider3;
                obj = objPJRO5;
                aAnYcst2 = aAnYcst;
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            PhoenixRevokeConsentProvider phoenixRevokeConsentProvider4 = (PhoenixRevokeConsentProvider) rfq3aa8.L$4;
            aAnYcst2 = (Si.AAnYcst) rfq3aa8.L$3;
            str4 = (String) rfq3aa8.L$2;
            String str6 = (String) rfq3aa8.L$1;
            phoenixContainerActivity = (PhoenixContainerActivity) rfq3aa8.L$0;
            ResultKt.throwOnFailure(obj);
            phoenixRevokeConsentProvider = phoenixRevokeConsentProvider4;
            str3 = str6;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Yi.O5Z56VT6.MY3jR mY3jR2 = (Yi.O5Z56VT6.MY3jR) rfq3aa8.L$5;
            PhoenixRevokeConsentProvider phoenixRevokeConsentProvider5 = (PhoenixRevokeConsentProvider) rfq3aa8.L$4;
            Si.AAnYcst aAnYcst4 = (Si.AAnYcst) rfq3aa8.L$3;
            String str7 = (String) rfq3aa8.L$2;
            String str8 = (String) rfq3aa8.L$1;
            PhoenixContainerActivity phoenixContainerActivity3 = (PhoenixContainerActivity) rfq3aa8.L$0;
            ResultKt.throwOnFailure(obj);
            phoenixRevokeConsentProvider2 = phoenixRevokeConsentProvider5;
            aAnYcst3 = aAnYcst4;
            str4 = str7;
            str5 = str8;
            mY3jR = mY3jR2;
            phoenixContainerActivity2 = phoenixContainerActivity3;
        }
        phoenixRevokeConsentProvider2.checkConsentStatus(str5, phoenixContainerActivity2, phoenixContainerActivity2.new LNd998w(aAnYcst3, phoenixRevokeConsentProvider2, str5, str4, mY3jR, (EventPubSubManager) obj));
        return Unit.INSTANCE;
        Yi.O5Z56VT6.MY3jR mY3jR3 = (Yi.O5Z56VT6.MY3jR) obj;
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = phoenixContainerActivity.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
            phoenixContainerActivityViewModel = null;
        }
        rfq3aa8.L$0 = phoenixContainerActivity;
        rfq3aa8.L$1 = str3;
        rfq3aa8.L$2 = str4;
        rfq3aa8.L$3 = aAnYcst2;
        rfq3aa8.L$4 = phoenixRevokeConsentProvider;
        rfq3aa8.L$5 = mY3jR3;
        rfq3aa8.label = 2;
        Object objPYrsb = phoenixContainerActivityViewModel.pYrsb(rfq3aa8);
        if (objPYrsb != coroutine_suspended) {
            Si.AAnYcst aAnYcst5 = aAnYcst2;
            str5 = str3;
            aAnYcst3 = aAnYcst5;
            phoenixRevokeConsentProvider2 = phoenixRevokeConsentProvider;
            phoenixContainerActivity2 = phoenixContainerActivity;
            mY3jR = mY3jR3;
            obj = objPYrsb;
            phoenixRevokeConsentProvider2.checkConsentStatus(str5, phoenixContainerActivity2, phoenixContainerActivity2.new LNd998w(aAnYcst3, phoenixRevokeConsentProvider2, str5, str4, mY3jR, (EventPubSubManager) obj));
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    public final kotlinx.coroutines.IDClkQ0 loUCr() {
        return kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new NUIvmoc(null), 3, null);
    }

    public final void mEx3H(String errorCode) {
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

    public final void mOqPmzTu(Li.VI3TfJlk vI3TfJlk) {
        Intrinsics.checkNotNullParameter(vI3TfJlk, "<set-?>");
        this.phoenixContainerActivityBinding = vI3TfJlk;
    }

    public final boolean nQhc4EwB(EventPubSubManager eventPubSubManager) {
        return eventPubSubManager != null && eventPubSubManager.c1pvtY("paytmRevokeConsent");
    }

    public final void oXeC8() {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.log_tag, "setScreenMode: Checking screen security settings");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new SFMiYa(null), 3, null);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.log_tag, "onActivityResult: activity-level dispatch requestCode=" + requestCode + " resultCode=" + resultCode);
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
            phoenixContainerActivityViewModel = null;
        }
        phoenixContainerActivityViewModel.wsnPLH(requestCode, resultCode, data);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String string;
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.log_tag, "onCreate: PhoenixContainerActivity lifecycle started");
        Bundle extras = getIntent().getExtras();
        if (extras == null || (string = extras.getString(KYCConstants.EXTRA_DEEPLINK_DATA)) == null) {
            string = "";
        }
        Zi.SFMiYa sFMiYa = new Zi.SFMiYa(string);
        h8vFiYqL(sFMiYa);
        androidx.activity.NUIvmoc.eLbhX59K(this, null, null, 3, null);
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            setRequestedOrientation(1);
        }
        ycaGN.eszJ2B0a(this.log_tag, "onCreate: Inflating activity binding");
        mOqPmzTu(Li.VI3TfJlk.eLbhX59K(getLayoutInflater()));
        ConstraintLayout root = fuOP47Cb().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        rIHX3(this, null, null, null, 4, null);
        ycaGN.eszJ2B0a(this.log_tag, "onCreate: View set, initializing components");
        dJso1();
        uvpAZ(sFMiYa);
        initObservers();
        xDFeab8G();
        oXeC8();
        ycaGN.eszJ2B0a(this.log_tag, "onCreate: PhoenixContainerActivity initialization completed");
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.log_tag, "onDestroy: PhoenixContainerActivity lifecycle ending");
        super.onDestroy();
        aedbszp.MY3jR.aXYSYCVY(this).osx7Pl0E(this.listener);
        ycaGN.eszJ2B0a(this.log_tag, "onDestroy: Broadcast receiver unregistered, cleanup completed");
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.log_tag, "onResume: Installing SplitCompat");
        ssvz6b3.MY3jR.eszJ2B0a(this);
        ssvz6b3.MY3jR.aXYSYCVY(this);
    }

    public final Object pJRO5(Continuation continuation) {
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
            phoenixContainerActivityViewModel = null;
        }
        return phoenixContainerActivityViewModel.i8UtiT(continuation);
    }

    public final void pLwVUFgf(String errorCode) {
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

    public final void pShAnnp(Boolean overrideCrossToBack) {
        AppCompatImageView merchantIvCrossButton = fuOP47Cb().zYD7SXW6.gmzPK;
        Intrinsics.checkNotNullExpressionValue(merchantIvCrossButton, "merchantIvCrossButton");
        if (!Intrinsics.areEqual(overrideCrossToBack, Boolean.TRUE)) {
            merchantIvCrossButton.setImageResource(net.one97.paytm.phoenix.O5Z56VT6.ic_group_new);
            return;
        }
        merchantIvCrossButton.setImageResource(0);
        merchantIvCrossButton.setImageResource(net.one97.paytm.phoenix.O5Z56VT6.ic_back_titlebar);
        merchantIvCrossButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.KpPYc30
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhoenixContainerActivity.gYrer6(this.njNibPNp, view);
            }
        });
    }

    public final void pWVfDNv(boolean isLight) {
        new PxxW8Q1(getWindow(), getWindow().getDecorView()).ivfTYNl(isLight);
    }

    public final void qfNLGfG(Integer backButtonColor, boolean overrideCrossToBack) {
        Drawable navigationIcon;
        if (backButtonColor != null) {
            try {
                int iIntValue = backButtonColor.intValue();
                if (overrideCrossToBack) {
                    fuOP47Cb().zYD7SXW6.gmzPK.setColorFilter(iIntValue, PorterDuff.Mode.SRC_IN);
                }
                Toolbar toolbar = this.toolbar;
                if (toolbar == null || (navigationIcon = toolbar.getNavigationIcon()) == null) {
                    return;
                }
                navigationIcon.setColorFilter(iIntValue, PorterDuff.Mode.SRC_ATOP);
            } catch (Exception e10) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY(this.log_tag, String.valueOf(e10.getMessage()));
            }
        }
    }

    public final void qg4zObi(String text) {
        fuOP47Cb().xINpNt2d.xINpNt2d.setVisibility(8);
        TextView textView = this.title;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.title;
        if (textView2 != null) {
            textView2.setText(text);
        }
        Toolbar toolbar = this.toolbar;
        if (toolbar != null) {
            toolbar.invalidate();
        }
    }

    public final Object rVVCuD(String url) {
        List<String> listSplit;
        try {
            Result.Companion companion = Result.INSTANCE;
            String str = "https://" + new URL(url).getHost();
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            String cookie = cookieManager.getCookie(str);
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.log_tag, "cookieString: " + cookie);
            if (!TextUtils.isEmpty(cookie)) {
                String[] strArr = (cookie == null || (listSplit = new Regex(";").split(cookie, 0)) == null) ? null : (String[]) listSplit.toArray(new String[0]);
                if (strArr != null) {
                    int length = strArr.length;
                    for (int i10 = 0; i10 < length; i10++) {
                        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.log_tag, "cookie parts: " + strArr[i10]);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rezJjFJo(Integer num, Continuation continuation) {
        VI3TfJlk vI3TfJlk;
        PhoenixContainerActivity phoenixContainerActivity;
        if (continuation instanceof VI3TfJlk) {
            vI3TfJlk = (VI3TfJlk) continuation;
            int i10 = vI3TfJlk.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vI3TfJlk.label = i10 - Integer.MIN_VALUE;
            } else {
                vI3TfJlk = new VI3TfJlk(continuation);
            }
        } else {
            vI3TfJlk = new VI3TfJlk(continuation);
        }
        Object objPJRO5 = vI3TfJlk.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = vI3TfJlk.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objPJRO5);
            vI3TfJlk.L$0 = this;
            vI3TfJlk.L$1 = num;
            vI3TfJlk.label = 1;
            objPJRO5 = pJRO5(vI3TfJlk);
            if (objPJRO5 == coroutine_suspended) {
                return coroutine_suspended;
            }
            phoenixContainerActivity = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num = (Integer) vI3TfJlk.L$1;
            phoenixContainerActivity = (PhoenixContainerActivity) vI3TfJlk.L$0;
            ResultKt.throwOnFailure(objPJRO5);
        }
        Yi.O5Z56VT6.MY3jR mY3jR = (Yi.O5Z56VT6.MY3jR) objPJRO5;
        if (num != null) {
            try {
                int iIntValue = num.intValue();
                TextView textView = phoenixContainerActivity.title;
                if (textView != null) {
                    textView.setTextColor(iIntValue);
                }
                if (mY3jR != null && mY3jR.gA0EO()) {
                    Li.AXWzg4r aXWzg4r = phoenixContainerActivity.fuOP47Cb().zYD7SXW6;
                    AppCompatImageView appCompatImageView = aXWzg4r.gmzPK;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    appCompatImageView.setColorFilter(iIntValue, mode);
                    aXWzg4r.zYD7SXW6.setColorFilter(iIntValue, mode);
                }
            } catch (Throwable th2) {
                Si.MY3jR.mK94T(phoenixContainerActivity, String.valueOf(th2.getMessage()));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rnrPz2FW(Continuation continuation) {
        O5Z56VT6 o5z56vt6;
        final PhoenixContainerActivity phoenixContainerActivity;
        if (continuation instanceof O5Z56VT6) {
            o5z56vt6 = (O5Z56VT6) continuation;
            int i10 = o5z56vt6.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                o5z56vt6.label = i10 - Integer.MIN_VALUE;
            } else {
                o5z56vt6 = new O5Z56VT6(continuation);
            }
        } else {
            o5z56vt6 = new O5Z56VT6(continuation);
        }
        Object objPJRO5 = o5z56vt6.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = o5z56vt6.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objPJRO5);
            o5z56vt6.L$0 = this;
            o5z56vt6.label = 1;
            objPJRO5 = pJRO5(o5z56vt6);
            if (objPJRO5 == coroutine_suspended) {
                return coroutine_suspended;
            }
            phoenixContainerActivity = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            phoenixContainerActivity = (PhoenixContainerActivity) o5z56vt6.L$0;
            ResultKt.throwOnFailure(objPJRO5);
        }
        final Yi.O5Z56VT6.MY3jR mY3jR = (Yi.O5Z56VT6.MY3jR) objPJRO5;
        if (mY3jR == null) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(phoenixContainerActivity.log_tag, "setupWindowInsets: Container data not available yet, applying safe defaults");
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(phoenixContainerActivity.log_tag, "setupWindowInsets: Setting up window insets listener");
        androidx.core.view.B7egvu.oG3PNj(phoenixContainerActivity.fuOP47Cb().gmzPK, new androidx.core.view.RNKsLmd() { // from class: net.one97.paytm.phoenix.ui.D4KLUvX
            @Override // androidx.core.view.RNKsLmd
            public final androidx.core.view.HTDmd onApplyWindowInsets(View view, androidx.core.view.HTDmd hTDmd) {
                return PhoenixContainerActivity.ut8kMkOs(mY3jR, phoenixContainerActivity, view, hTDmd);
            }
        });
        return Unit.INSTANCE;
    }

    public final boolean rpQQ1bZ(Zi.SFMiYa deeplinkDataSource) {
        Bundle bundle;
        Bundle bundle2;
        Intrinsics.checkNotNullParameter(deeplinkDataSource, "deeplinkDataSource");
        if (!Xi.AAnYcst.eszJ2B0a.aXYSYCVY()) {
            return false;
        }
        Intent intent = getIntent();
        boolValueOf = null;
        Boolean boolValueOf = null;
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null && extras.containsKey(OAuthDataProviderImpl.IS_DARK_MODE)) {
            return Intrinsics.areEqual(extras != null ? Boolean.valueOf(extras.getBoolean(OAuthDataProviderImpl.IS_DARK_MODE)) : null, Boolean.TRUE);
        }
        if (extras != null && (bundle = extras.getBundle("sParams")) != null && bundle.containsKey(OAuthDataProviderImpl.IS_DARK_MODE)) {
            if (extras != null && (bundle2 = extras.getBundle("sParams")) != null) {
                boolValueOf = Boolean.valueOf(bundle2.getBoolean(OAuthDataProviderImpl.IS_DARK_MODE));
            }
            return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        }
        JSONObject jSONObjectC1pvtY = deeplinkDataSource.c1pvtY();
        if (Si.MY3jR.uTIfLNK0(jSONObjectC1pvtY)) {
            String strOZ7qYn = jSONObjectC1pvtY != null ? Si.MY3jR.oZ7qYn(jSONObjectC1pvtY, OAuthDataProviderImpl.IS_DARK_MODE) : null;
            if (strOZ7qYn != null) {
                return Boolean.parseBoolean(strOZ7qYn);
            }
        }
        Intent intent2 = getIntent();
        if (intent2 != null) {
            intent2.getIntExtra(SprintAnalyticsParams.ERROR_TYPE, 0);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sKXAQ1t(Continuation continuation) {
        JQAVH jqavh;
        PhoenixContainerActivity phoenixContainerActivity;
        if (continuation instanceof JQAVH) {
            jqavh = (JQAVH) continuation;
            int i10 = jqavh.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jqavh.label = i10 - Integer.MIN_VALUE;
            } else {
                jqavh = new JQAVH(continuation);
            }
        } else {
            jqavh = new JQAVH(continuation);
        }
        Object objPJRO5 = jqavh.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = jqavh.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objPJRO5);
            jqavh.L$0 = this;
            jqavh.label = 1;
            objPJRO5 = pJRO5(jqavh);
            if (objPJRO5 == coroutine_suspended) {
                return coroutine_suspended;
            }
            phoenixContainerActivity = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            phoenixContainerActivity = (PhoenixContainerActivity) jqavh.L$0;
            ResultKt.throwOnFailure(objPJRO5);
        }
        Yi.O5Z56VT6.MY3jR mY3jR = (Yi.O5Z56VT6.MY3jR) objPJRO5;
        phoenixContainerActivity.toolbar = (mY3jR == null || !mY3jR.gA0EO()) ? phoenixContainerActivity.fuOP47Cb().xINpNt2d.vo5p9AUA : phoenixContainerActivity.fuOP47Cb().zYD7SXW6.xINpNt2d;
        phoenixContainerActivity.title = (mY3jR == null || !mY3jR.gA0EO()) ? phoenixContainerActivity.fuOP47Cb().xINpNt2d.vskcqLTQ : phoenixContainerActivity.fuOP47Cb().zYD7SXW6.pz7TsV;
        phoenixContainerActivity.progressBar = (mY3jR == null || !mY3jR.gA0EO()) ? phoenixContainerActivity.fuOP47Cb().xINpNt2d.gmzPK : phoenixContainerActivity.fuOP47Cb().zYD7SXW6.fdmP9GD;
        return Unit.INSTANCE;
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int requestedOrientation) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 == 26 || i10 == 27) {
            return;
        }
        super.setRequestedOrientation(requestedOrientation);
    }

    public final void utI2b6(Integer statusBarColor, Integer statusBarStyle, Context resolveContext) {
        Intrinsics.checkNotNullParameter(resolveContext, "resolveContext");
        try {
            Window window = getWindow();
            if (window != null) {
                window.addFlags(Integer.MIN_VALUE);
            }
            boolean z10 = true;
            if (statusBarColor != null) {
                dUMDR3(statusBarColor.intValue());
                if (statusBarStyle == null || statusBarStyle.intValue() != 0) {
                    z10 = false;
                }
                pWVfDNv(z10);
                return;
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.clearFlags(67108864);
            }
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            dUMDR3(Color.parseColor(phoenixCommonUtils.oyaOvpOs(resolveContext, net.one97.paytm.phoenix.VI3TfJlk.surface1, "#FFFFFF")));
            if (phoenixCommonUtils.fk0tr(resolveContext, net.one97.paytm.phoenix.VI3TfJlk.statusBarStyle, 0) != 0) {
                z10 = false;
            }
            pWVfDNv(z10);
        } catch (IllegalArgumentException e10) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("log_tag", String.valueOf(e10.getMessage()));
        }
    }

    public final void uvpAZ(Zi.SFMiYa deeplinkDataSource) {
        Parcelable parcelable;
        Bundle bundle;
        Bundle bundle2 = new Bundle(getIntent().getExtras());
        bundle2.putBoolean(OAuthDataProviderImpl.IS_DARK_MODE, rpQQ1bZ(deeplinkDataSource));
        String string = bundle2.getString(KYCConstants.EXTRA_DEEPLINK_DATA);
        String str = "";
        if (string == null) {
            string = "";
        }
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        JSONObject jSONObjectMTWLV = new Zi.SFMiYa(string).mTWLV();
        if (jSONObjectMTWLV == null) {
            jSONObjectMTWLV = new JSONObject();
        }
        phoenixCommonUtils.ivfTYNl(jSONObjectMTWLV, bundle2);
        String string2 = bundle2.getString("url_asset_path");
        boolean z10 = true;
        if (!bundle2.getBoolean("isTransparentActivity") && ((bundle = bundle2.getBundle("Phoenix SDK Params")) == null || !bundle.getBoolean("isTransparentActivity"))) {
            z10 = false;
        }
        String string3 = bundle2.getString("appUniqueId");
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = null;
        if (string3 == null) {
            Bundle bundle3 = bundle2.getBundle("Phoenix SDK Params");
            String string4 = bundle3 != null ? bundle3.getString("appUniqueId") : null;
            if (string4 != null) {
                str = string4;
            }
        } else {
            str = string3;
        }
        net.one97.paytm.phoenix.containerBuilder.AAnYcst c1825AAnYcst = (string2 == null || string2.length() == 0) ? new net.one97.paytm.phoenix.containerBuilder.AAnYcst.C1825AAnYcst(string, str) : new net.one97.paytm.phoenix.containerBuilder.AAnYcst.MY3jR(str, string2);
        ContainerType containerType = z10 ? ContainerType.FRAGMENT_FULL_SCREEN_TRANSPARENT : ContainerType.FRAGMENT_FULL_SCREEN;
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.log_tag, "initPhoenixFragment aid: " + str + " url: " + string2 + " deeplink: " + string + " isTransparent: " + z10 + " launchType: " + c1825AAnYcst + " containerType: " + containerType);
        net.one97.paytm.phoenix.containerBuilder.LNd998w lNd998w = new net.one97.paytm.phoenix.containerBuilder.LNd998w(c1825AAnYcst, containerType);
        try {
            parcelable = Build.VERSION.SDK_INT >= 33 ? (Parcelable) bundle2.getParcelable("phoenixLaunchAnalytics", PhoenixLaunchAnalytics.class) : bundle2.getParcelable("phoenixLaunchAnalytics");
        } catch (Throwable th2) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PARCELABLE_ERROR", String.valueOf(th2.getMessage()));
            parcelable = null;
        }
        lNd998w.rtsRj((PhoenixLaunchAnalytics) parcelable);
        lNd998w.mK94T(z10);
        lNd998w.mTWLV(bundle2);
        getSupportFragmentManager().rtsRj().oyaOvpOs(fuOP47Cb().vo5p9AUA.getId(), net.one97.paytm.phoenix.containerBuilder.RFQ3AA8.eszJ2B0a.eszJ2B0a(lNd998w)).zPJpxWz();
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel2 = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoenixContainerActivityViewModel");
        } else {
            phoenixContainerActivityViewModel = phoenixContainerActivityViewModel2;
        }
        phoenixContainerActivityViewModel.getRetriggerPhoenixFragmentInLightTheme().observe(t6vEnjR(), new Lx1jI(new Function1() { // from class: net.one97.paytm.phoenix.ui.BcXKTU
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixContainerActivity.v8p4FNN(this.njNibPNp, (Unit) obj);
            }
        }));
    }

    public final void v5dmPkk() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new W7Cnq5(null), 3, null);
    }

    public final void vuQglJb(boolean visible) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.log_tag, "handleProgressBarVisibility: visible=" + visible);
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setVisibility(visible ? 0 : 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
    
        if (jpIDt(r8, r0) == r1) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00cf, code lost:
    
        if (idA9qq(r8, r0) == r1) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010d, code lost:
    
        if (rezJjFJo(r8, r0) == r1) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object wF4dOnYr(net.one97.paytm.phoenix.data.PhoenixTitleBarPluginEvent r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instruction units count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.ui.PhoenixContainerActivity.wF4dOnYr(net.one97.paytm.phoenix.data.PhoenixTitleBarPluginEvent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d5 A[Catch: Exception -> 0x00dc, TRY_LEAVE, TryCatch #0 {Exception -> 0x00dc, blocks: (B:44:0x00cd, B:46:0x00d5), top: B:85:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:59:0x0107  */
    /* JADX WARN: Code duplicated, block: B:62:0x010e  */
    /* JADX WARN: Code duplicated, block: B:66:0x011f  */
    /* JADX WARN: Code duplicated, block: B:78:0x014e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0160, code lost:
    
        if (r13.lJEvO(r0) == r1) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object xcLzV(kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.ui.PhoenixContainerActivity.xcLzV(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object yfybksym(Continuation continuation) {
        Gyx10a gyx10a;
        final PhoenixContainerActivity phoenixContainerActivity;
        if (continuation instanceof Gyx10a) {
            gyx10a = (Gyx10a) continuation;
            int i10 = gyx10a.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gyx10a.label = i10 - Integer.MIN_VALUE;
            } else {
                gyx10a = new Gyx10a(continuation);
            }
        } else {
            gyx10a = new Gyx10a(continuation);
        }
        Object objPJRO5 = gyx10a.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gyx10a.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objPJRO5);
            gyx10a.L$0 = this;
            gyx10a.label = 1;
            objPJRO5 = pJRO5(gyx10a);
            if (objPJRO5 == coroutine_suspended) {
                return coroutine_suspended;
            }
            phoenixContainerActivity = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            phoenixContainerActivity = (PhoenixContainerActivity) gyx10a.L$0;
            ResultKt.throwOnFailure(objPJRO5);
        }
        final Yi.O5Z56VT6.MY3jR mY3jR = (Yi.O5Z56VT6.MY3jR) objPJRO5;
        if (mY3jR == null || !mY3jR.gA0EO()) {
            AppCompatImageView verticalIvToolbarCross = phoenixContainerActivity.fuOP47Cb().xINpNt2d.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(verticalIvToolbarCross, "verticalIvToolbarCross");
            if (mY3jR == null || !mY3jR.cNOKsX()) {
                verticalIvToolbarCross.setVisibility(8);
            } else {
                verticalIvToolbarCross.setVisibility(0);
                verticalIvToolbarCross.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.AjKBk
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PhoenixContainerActivity.hbAvDA5(this.njNibPNp, view);
                    }
                });
            }
        } else {
            phoenixContainerActivity.fuOP47Cb().zYD7SXW6.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.Wg91SLQ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PhoenixContainerActivity.qH1ZRC(this.njNibPNp, view);
                }
            });
            phoenixContainerActivity.fuOP47Cb().zYD7SXW6.pz7TsV.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.ZIAa4n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PhoenixContainerActivity.a3NdtE(this.njNibPNp, view);
                }
            });
            phoenixContainerActivity.fuOP47Cb().zYD7SXW6.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.phoenix.ui.CuakH3s9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PhoenixContainerActivity.ngYtJ1cC(mY3jR, phoenixContainerActivity, view);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public final void ymaVJO(boolean isVisible) {
        fuOP47Cb().zYD7SXW6.vskcqLTQ.setVisibility(isVisible ? 0 : 8);
    }

    public final void z8FYmQ(String orientation) {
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

    public static final Unit v8p4FNN(PhoenixContainerActivity phoenixContainerActivity, Unit unit) {
        Bundle bundle;
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = phoenixContainerActivity.setupUiJob;
        boolean z10 = true;
        Parcelable parcelable = null;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        phoenixContainerActivity.pnM8H();
        Bundle bundle2 = new Bundle(phoenixContainerActivity.getIntent().getExtras());
        bundle2.putBoolean(OAuthDataProviderImpl.IS_DARK_MODE, false);
        String string = bundle2.getString(KYCConstants.EXTRA_DEEPLINK_DATA);
        String str = "";
        if (string == null) {
            string = "";
        }
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        JSONObject jSONObjectMTWLV = new Zi.SFMiYa(string).mTWLV();
        if (jSONObjectMTWLV == null) {
            jSONObjectMTWLV = new JSONObject();
        }
        phoenixCommonUtils.ivfTYNl(jSONObjectMTWLV, bundle2);
        String string2 = bundle2.getString("url_asset_path");
        String str2 = vCeOCsg.tdAKpjqi;
        if (!bundle2.getBoolean(str2) && ((bundle = bundle2.getBundle("Phoenix SDK Params")) == null || !bundle.getBoolean(str2))) {
            z10 = false;
        }
        String string3 = bundle2.getString("appUniqueId");
        if (string3 == null) {
            Bundle bundle3 = bundle2.getBundle("Phoenix SDK Params");
            String string4 = bundle3 != null ? bundle3.getString("appUniqueId") : null;
            if (string4 != null) {
                str = string4;
            }
        } else {
            str = string3;
        }
        net.one97.paytm.phoenix.containerBuilder.AAnYcst c1825AAnYcst = (string2 == null || string2.length() == 0) ? new net.one97.paytm.phoenix.containerBuilder.AAnYcst.C1825AAnYcst(string, str) : new net.one97.paytm.phoenix.containerBuilder.AAnYcst.MY3jR(str, string2);
        ContainerType containerType = z10 ? ContainerType.FRAGMENT_FULL_SCREEN_TRANSPARENT : ContainerType.FRAGMENT_FULL_SCREEN;
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(phoenixContainerActivity.log_tag, "initPhoenixFragment in light theme aid: " + str + " url: " + string2 + " deeplink: " + string + " isTransparent: " + z10 + " launchType: " + c1825AAnYcst + " containerType: " + containerType);
        net.one97.paytm.phoenix.containerBuilder.LNd998w lNd998w = new net.one97.paytm.phoenix.containerBuilder.LNd998w(c1825AAnYcst, containerType);
        try {
            parcelable = Build.VERSION.SDK_INT >= 33 ? (Parcelable) bundle2.getParcelable("phoenixLaunchAnalytics", PhoenixLaunchAnalytics.class) : bundle2.getParcelable("phoenixLaunchAnalytics");
        } catch (Throwable th2) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PARCELABLE_ERROR", String.valueOf(th2.getMessage()));
        }
        lNd998w.rtsRj((PhoenixLaunchAnalytics) parcelable);
        lNd998w.mK94T(z10);
        lNd998w.mTWLV(bundle2);
        phoenixContainerActivity.getSupportFragmentManager().rtsRj().oyaOvpOs(phoenixContainerActivity.fuOP47Cb().vo5p9AUA.getId(), net.one97.paytm.phoenix.containerBuilder.RFQ3AA8.eszJ2B0a.eszJ2B0a(lNd998w)).zPJpxWz();
        phoenixContainerActivity.setupUiJob = phoenixContainerActivity.loUCr();
        return Unit.INSTANCE;
    }

    public final androidx.lifecycle.RkdvoZ t6vEnjR() {
        return this;
    }
}
