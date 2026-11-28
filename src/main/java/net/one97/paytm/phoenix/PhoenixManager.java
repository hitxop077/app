package net.one97.paytm.phoenix;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.Toast;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.plugin.A1EmNsWL;
import net.one97.paytm.phoenix.plugin.ANdw3bYe;
import net.one97.paytm.phoenix.plugin.AWBQ0Hz;
import net.one97.paytm.phoenix.plugin.BfwhFBL;
import net.one97.paytm.phoenix.plugin.C0PPI;
import net.one97.paytm.phoenix.plugin.C5n1dZn;
import net.one97.paytm.phoenix.plugin.CadWAic;
import net.one97.paytm.phoenix.plugin.DVb0tc;
import net.one97.paytm.phoenix.plugin.EmRtIy;
import net.one97.paytm.phoenix.plugin.EqoNERY;
import net.one97.paytm.phoenix.plugin.F2eIDhA8;
import net.one97.paytm.phoenix.plugin.FjpcyPCD;
import net.one97.paytm.phoenix.plugin.GOAYge;
import net.one97.paytm.phoenix.plugin.H2DWl;
import net.one97.paytm.phoenix.plugin.I8loLBkM;
import net.one97.paytm.phoenix.plugin.IY86dI;
import net.one97.paytm.phoenix.plugin.Ic4QO;
import net.one97.paytm.phoenix.plugin.IeqQhX;
import net.one97.paytm.phoenix.plugin.JWMyM;
import net.one97.paytm.phoenix.plugin.Jgaqro;
import net.one97.paytm.phoenix.plugin.JnxaAci;
import net.one97.paytm.phoenix.plugin.Kb9URZ;
import net.one97.paytm.phoenix.plugin.KeEzd6Yp;
import net.one97.paytm.phoenix.plugin.Kzoay5;
import net.one97.paytm.phoenix.plugin.Ln4GY;
import net.one97.paytm.phoenix.plugin.LoLNhIF;
import net.one97.paytm.phoenix.plugin.MF0hzK;
import net.one97.paytm.phoenix.plugin.MNBnd;
import net.one97.paytm.phoenix.plugin.Ncz6mJ;
import net.one97.paytm.phoenix.plugin.NkLCk;
import net.one97.paytm.phoenix.plugin.O4dWSEah;
import net.one97.paytm.phoenix.plugin.OkJT6HP;
import net.one97.paytm.phoenix.plugin.PEHS84h;
import net.one97.paytm.phoenix.plugin.PUGL0nwi;
import net.one97.paytm.phoenix.plugin.PhoenixAnalyticsPlugin;
import net.one97.paytm.phoenix.plugin.PhoenixComsContactPlugin;
import net.one97.paytm.phoenix.plugin.QeEV5ji;
import net.one97.paytm.phoenix.plugin.RVm1H;
import net.one97.paytm.phoenix.plugin.Rdh1Vb;
import net.one97.paytm.phoenix.plugin.S104V;
import net.one97.paytm.phoenix.plugin.SvaBAkIt;
import net.one97.paytm.phoenix.plugin.T7aDR;
import net.one97.paytm.phoenix.plugin.TL9Sj;
import net.one97.paytm.phoenix.plugin.TYys0Y;
import net.one97.paytm.phoenix.plugin.Uax1Qkb;
import net.one97.paytm.phoenix.plugin.WEiZIW;
import net.one97.paytm.phoenix.plugin.WNxFDvX;
import net.one97.paytm.phoenix.plugin.Wl27nX2;
import net.one97.paytm.phoenix.plugin.XHtY1tQ;
import net.one97.paytm.phoenix.plugin.XVd5q;
import net.one97.paytm.phoenix.plugin.XaeRKn;
import net.one97.paytm.phoenix.plugin.XlD7V;
import net.one97.paytm.phoenix.plugin.Y1YjOjK6;
import net.one97.paytm.phoenix.plugin.ZwLPSrZ;
import net.one97.paytm.phoenix.provider.CustomJsInterfaceProvider;
import net.one97.paytm.phoenix.provider.EventPubSubProvider;
import net.one97.paytm.phoenix.provider.FetchValuesForKeysProvider;
import net.one97.paytm.phoenix.provider.NetworkRequestProvider;
import net.one97.paytm.phoenix.provider.PaymentProvider;
import net.one97.paytm.phoenix.provider.PaytmH5LocationProvider;
import net.one97.paytm.phoenix.provider.PaytmH5RestringProvider;
import net.one97.paytm.phoenix.provider.PaytmPhoenixWhitelistAppDataProvider;
import net.one97.paytm.phoenix.provider.PhoenixActivityResultProvider;
import net.one97.paytm.phoenix.provider.PhoenixAddCustomViewProvider;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import net.one97.paytm.phoenix.provider.PhoenixAuthProvider;
import net.one97.paytm.phoenix.provider.PhoenixAuthTokenProvider;
import net.one97.paytm.phoenix.provider.PhoenixAuthenticateBiometricOnDeviceProvider;
import net.one97.paytm.phoenix.provider.PhoenixBridgeInterceptorProvider;
import net.one97.paytm.phoenix.provider.PhoenixCJRSecuredSharedPrefProvider;
import net.one97.paytm.phoenix.provider.PhoenixChooseEmiProvider;
import net.one97.paytm.phoenix.provider.PhoenixComsContactProvider;
import net.one97.paytm.phoenix.provider.PhoenixDeepLinkHandlerProvider;
import net.one97.paytm.phoenix.provider.PhoenixDeferredCheckoutProvider;
import net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider;
import net.one97.paytm.phoenix.provider.PhoenixFirebaseTracingProvider;
import net.one97.paytm.phoenix.provider.PhoenixGenerateShortLinkProvider;
import net.one97.paytm.phoenix.provider.PhoenixGetLangInterceptRequestProvider;
import net.one97.paytm.phoenix.provider.PhoenixGtmDataProvider;
import net.one97.paytm.phoenix.provider.PhoenixHawkeyeLoggerProvider;
import net.one97.paytm.phoenix.provider.PhoenixHttpProvider;
import net.one97.paytm.phoenix.provider.PhoenixLaunchAppDataProvider;
import net.one97.paytm.phoenix.provider.PhoenixNavigationClassProvider;
import net.one97.paytm.phoenix.provider.PhoenixPermissionProvider;
import net.one97.paytm.phoenix.provider.PhoenixReadOTPProvider;
import net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProvider;
import net.one97.paytm.phoenix.provider.PhoenixSelectAddressProvider;
import net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProvider;
import net.one97.paytm.phoenix.provider.PhoenixTtsProvider;
import net.one97.paytm.phoenix.provider.TextScannerProvider;
import net.one97.paytm.phoenix.provider.TitleBarImageProvider;
import net.one97.paytm.phoenix.provider.download.PhoenixFileDownloadProvider;
import net.one97.paytm.phoenix.util.O0DWnU;
import net.one97.paytm.phoenix.util.PGzD6265;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.PhoenixConfigUtils;
import net.one97.paytm.phoenix.util.TPlO3;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.paytm.phoenix.util.ZQB7k;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0092\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u001d\u0010\u0012\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\fJ\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J{\u0010\"\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u001d\u001a\u00020\u00042\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b\"\u0010#J\u0087\u0001\u0010\"\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u001d\u001a\u00020\u00042\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0004\b\"\u0010&J\u0083\u0001\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001d\u001a\u00020\u00042\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b(\u0010)J)\u0010*\u001a\u00020\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u0010H\u0007¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u0010H\u0007¢\u0006\u0004\b-\u0010\u0015J\u0017\u0010.\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0010H\u0007¢\u0006\u0004\b.\u0010\u0015J)\u0010/\u001a\u00020\n2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u0010H\u0007¢\u0006\u0004\b/\u0010+J\u0017\u00100\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0010H\u0007¢\u0006\u0004\b0\u0010\u0015JQ\u00106\u001a\u00020\n2\b\u00102\u001a\u0004\u0018\u0001012,\b\u0002\u00105\u001a&\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u000103j\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u0001`42\b\b\u0002\u0010\u0017\u001a\u00020\u0010H\u0007¢\u0006\u0004\b6\u00107JS\u00106\u001a\u00020\n2\b\u00102\u001a\u0004\u0018\u0001012,\b\u0002\u00105\u001a&\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u000103j\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u0001`42\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0004\b6\u00108J\u0019\u0010:\u001a\u00020\n2\b\u00109\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b:\u0010\u0015J\u000f\u0010<\u001a\u00020;H\u0007¢\u0006\u0004\b<\u0010=J\u0011\u0010?\u001a\u0004\u0018\u00010>H\u0007¢\u0006\u0004\b?\u0010@J)\u0010D\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010C\u001a\u00020>H\u0007¢\u0006\u0004\bD\u0010EJ)\u0010F\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010C\u001a\u00020>H\u0007¢\u0006\u0004\bF\u0010EJ1\u0010I\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010G\u001a\u00020A2\u0006\u0010C\u001a\u00020>2\b\b\u0002\u0010H\u001a\u00020\u0004H\u0007¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010C\u001a\u00020>H\u0007¢\u0006\u0004\bK\u0010LJW\u0010Q\u001a\u00020\n2\u0006\u0010M\u001a\u00020;2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\b\b\u0002\u0010N\u001a\u00020\u00042\b\b\u0002\u0010O\u001a\u00020\u00042\b\b\u0002\u0010P\u001a\u00020\u0010¢\u0006\u0004\bQ\u0010RJ\u0015\u0010S\u001a\u00020\n2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\bS\u0010TJ\u0015\u0010U\u001a\u00020\n2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\bU\u0010TJ\u0019\u0010X\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0000¢\u0006\u0004\bV\u0010WJ\u0015\u0010Z\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\u0004¢\u0006\u0004\bZ\u0010[J\r\u0010\\\u001a\u00020\u0004¢\u0006\u0004\b\\\u0010\u0006J#\u0010^\u001a\u00020\n2\u0014\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0004\u0018\u00010]¢\u0006\u0004\b^\u0010_J\r\u0010`\u001a\u00020\u0004¢\u0006\u0004\b`\u0010\u0006J%\u0010d\u001a\u00020\n2\u0016\u0010c\u001a\u0012\u0012\u0004\u0012\u00020\u00100aj\b\u0012\u0004\u0012\u00020\u0010`b¢\u0006\u0004\bd\u0010eJw\u0010h\u001a\u00020\n2\u0006\u0010C\u001a\u00020>2\n\b\u0002\u0010f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010g\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u0016\u001a\u00020\u00102\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\bh\u0010iR\u0014\u0010j\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010M\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010lR\u0016\u0010m\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\"\u0010O\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bO\u0010n\u001a\u0004\bo\u0010\u0006\"\u0004\bp\u0010[R\"\u0010q\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bq\u0010k\u001a\u0004\br\u0010s\"\u0004\bt\u0010\u0015R\"\u0010u\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bu\u0010n\u001a\u0004\bv\u0010\u0006\"\u0004\bw\u0010[R\"\u0010\\\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\\\u0010n\u001a\u0004\bx\u0010\u0006\"\u0004\by\u0010[R\"\u0010z\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010k\u001a\u0004\b{\u0010s\"\u0004\b|\u0010\u0015R*\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0005\b\u0081\u0001\u0010\fR-\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0082\u0001\u0010~\u001a\u0006\b\u0083\u0001\u0010\u0080\u0001\"\u0005\b\u0084\u0001\u0010\fR,\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R+\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0093\u0001"}, d2 = {"Lnet/one97/paytm/phoenix/PhoenixManager;", "", "<init>", "()V", "", "isInitialized", "()Z", "", "LFi/XbU7b;", "listOfAdditionalPlugins", "", "registerPlugins", "(Ljava/util/List;)V", "listOfAdditionalProviders", "addProviders", "", "", "listOfSubscribeBridgesOne", "addSubscribeBridges", "bridgeName", "removeSubScribeBridges", "(Ljava/lang/String;)V", "appUniqueId", "urlOrAssetPath", "Lnet/one97/paytm/phoenix/PhoenixManager$MY3jR;", "callback", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, KYCConstants.EXTRA_DEEPLINK_DATA, "isTransparent", "listOfTempPlugins", "listOfTempProviders", "Landroid/app/Activity;", "activity", "loadPage", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/phoenix/PhoenixManager$MY3jR;Landroid/os/Bundle;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Landroid/app/Activity;)V", "Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics;", "phoenixLaunchAnalytics", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/phoenix/PhoenixManager$MY3jR;Landroid/os/Bundle;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Landroid/app/Activity;Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics;)V", "doesAppExist", "onDoesAppExistCallback", "(ZLjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lnet/one97/paytm/phoenix/PhoenixManager$MY3jR;Landroid/app/Activity;Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics;)V", "addTempProviders", "(Ljava/util/List;Ljava/lang/String;)V", "uniqueId", "removeTempProviders", "removeTempPlugins", "addTempPlugins", "removeTempPluginsProviders", "", "type", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", Item.CTA_URL_TYPE_MAP, "loadError", "(Ljava/lang/Integer;Ljava/util/HashMap;Ljava/lang/String;)V", "(Ljava/lang/Integer;Ljava/util/HashMap;Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics;)V", HawkEyeUtils.FILE_NAME, "deleteSharedPreferenceForFileName", "Landroid/app/Application;", "getContext", "()Landroid/app/Application;", "Landroid/content/Context;", "getContextWithTracking", "()Landroid/content/Context;", "Lorg/json/JSONObject;", "dataObject", "context", "sendDataOnSubscribeEvent", "(Ljava/lang/String;Lorg/json/JSONObject;Landroid/content/Context;)V", "sendDataOnSubscribeEventViaIntent", "errorObject", "isCustomError", "sendErrorOnSubscribeEvent", "(Ljava/lang/String;Lorg/json/JSONObject;Landroid/content/Context;Z)V", "unRegisterAlwaysActiveReceiver", "(Ljava/lang/String;Landroid/content/Context;)V", "application", "isDebug", "isBuildTypeLaunchTime", "appBuildType", "init", "(Landroid/app/Application;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;)V", "clearCache", "(Landroid/app/Activity;)V", "clearCacheWebViewSpecific", "createStartupParamBundleWithoutDeeplink$phoenix_release", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "createStartupParamBundleWithoutDeeplink", "environment", "setUatEnvironment", "(Z)V", "isUatEnvironment", "", "setPhoenixFeatureConfigurationMap", "(Ljava/util/Map;)V", "getMiniAppStagingSwitchStatus", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "bridgeNames", "addAlwaysActiveSubscriberBridges", "(Ljava/util/ArrayList;)V", "url", "deeplink", "launchPhoenixContainerActivity", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Lnet/one97/paytm/phoenix/analytics/PhoenixLaunchAnalytics;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Z)V", RkpDetection.RKP_TAG, "Ljava/lang/String;", "Landroid/app/Application;", "isInit", "Z", "isBuildTypeLaunchTime$phoenix_release", "setBuildTypeLaunchTime$phoenix_release", "buildType", "getBuildType$phoenix_release", "()Ljava/lang/String;", "setBuildType$phoenix_release", "isFromDeepLinkStatus", "isFromDeepLinkStatus$phoenix_release", "setFromDeepLinkStatus$phoenix_release", "isUatEnvironment$phoenix_release", "setUatEnvironment$phoenix_release", "lastOpenedAppUniqueId", "getLastOpenedAppUniqueId", "setLastOpenedAppUniqueId", "listOfSubscribeBridges", "Ljava/util/List;", "getListOfSubscribeBridges", "()Ljava/util/List;", "setListOfSubscribeBridges", "alwaysActiveSubscribedBridgesList", "getAlwaysActiveSubscribedBridgesList", "setAlwaysActiveSubscribedBridgesList", "Lnet/one97/paytm/phoenix/core/web/NUIvmoc$MY3jR;", "phoenixOnShowFileChooser", "Lnet/one97/paytm/phoenix/core/web/NUIvmoc$MY3jR;", "getPhoenixOnShowFileChooser", "()Lnet/one97/paytm/phoenix/core/web/NUIvmoc$MY3jR;", "setPhoenixOnShowFileChooser", "(Lnet/one97/paytm/phoenix/core/web/NUIvmoc$MY3jR;)V", "sParamsBundle", "Landroid/os/Bundle;", "getSParamsBundle", "()Landroid/os/Bundle;", "setSParamsBundle", "(Landroid/os/Bundle;)V", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixManager {
    private static final String TAG = "PhoenixManager";
    private static Application application;
    private static boolean isBuildTypeLaunchTime;
    private static boolean isFromDeepLinkStatus;
    private static boolean isInit;
    private static boolean isUatEnvironment;
    private static net.one97.paytm.phoenix.core.web.NUIvmoc.MY3jR phoenixOnShowFileChooser;
    private static Bundle sParamsBundle;
    public static final PhoenixManager INSTANCE = new PhoenixManager();
    private static String buildType = "debug";
    private static String lastOpenedAppUniqueId = "";
    private static List<String> listOfSubscribeBridges = CollectionsKt.mutableListOf("titleClick", "start", "resume", "pause", "stop", "paytmRevokeConsent", "paytmAddView", "paytmReadOTPMessage", "paytmFetchComsContact");
    private static List<String> alwaysActiveSubscribedBridgesList = CollectionsKt.mutableListOf("paytmDeferredCheckout", "showPaymentModes", "paytmChooseEMIPlan", "showPhoenixPopup", "paytmSubscribeEvent");
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public interface MY3jR {
        void eszJ2B0a(boolean z10);
    }

    private PhoenixManager() {
    }

    private final void addProviders(List<? extends Object> listOfAdditionalProviders) {
        if (listOfAdditionalProviders != null) {
            for (Object obj : listOfAdditionalProviders) {
                if (obj instanceof FetchValuesForKeysProvider) {
                    Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name = FetchValuesForKeysProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    jqavhAXYSYCVY.aXYSYCVY(name, obj);
                } else if (obj instanceof PaytmPhoenixWhitelistAppDataProvider) {
                    Fi.JQAVH jqavhAXYSYCVY2 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name2 = PaytmPhoenixWhitelistAppDataProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    jqavhAXYSYCVY2.aXYSYCVY(name2, obj);
                } else if (obj instanceof PaymentProvider) {
                    Fi.JQAVH jqavhAXYSYCVY3 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name3 = PaymentProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                    jqavhAXYSYCVY3.aXYSYCVY(name3, obj);
                } else if (obj instanceof PhoenixActivityResultProvider) {
                    Fi.JQAVH jqavhAXYSYCVY4 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name4 = PhoenixActivityResultProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                    jqavhAXYSYCVY4.aXYSYCVY(name4, obj);
                } else if (obj instanceof TitleBarImageProvider) {
                    Fi.JQAVH jqavhAXYSYCVY5 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name5 = TitleBarImageProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
                    jqavhAXYSYCVY5.aXYSYCVY(name5, obj);
                } else if (obj instanceof PaytmH5LocationProvider) {
                    Fi.JQAVH jqavhAXYSYCVY6 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name6 = PaytmH5LocationProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name6, "getName(...)");
                    jqavhAXYSYCVY6.aXYSYCVY(name6, obj);
                } else if (obj instanceof PhoenixAppUtilityProvider) {
                    Fi.JQAVH jqavhAXYSYCVY7 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name7 = PhoenixAppUtilityProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name7, "getName(...)");
                    jqavhAXYSYCVY7.aXYSYCVY(name7, obj);
                } else if (obj instanceof PhoenixAnalyticsEventProvider) {
                    Fi.JQAVH jqavhAXYSYCVY8 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name8 = PhoenixAnalyticsEventProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name8, "getName(...)");
                    jqavhAXYSYCVY8.aXYSYCVY(name8, obj);
                } else if (obj instanceof PhoenixHttpProvider) {
                    Fi.JQAVH jqavhAXYSYCVY9 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name9 = PhoenixHttpProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name9, "getName(...)");
                    jqavhAXYSYCVY9.aXYSYCVY(name9, obj);
                } else if (obj instanceof PhoenixAuthProvider) {
                    Fi.JQAVH jqavhAXYSYCVY10 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name10 = PhoenixAuthProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name10, "getName(...)");
                    jqavhAXYSYCVY10.aXYSYCVY(name10, obj);
                } else if (obj instanceof PhoenixAuthTokenProvider) {
                    Fi.JQAVH jqavhAXYSYCVY11 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name11 = PhoenixAuthTokenProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name11, "getName(...)");
                    jqavhAXYSYCVY11.aXYSYCVY(name11, obj);
                } else if (obj instanceof PhoenixBridgeInterceptorProvider) {
                    Fi.JQAVH jqavhAXYSYCVY12 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name12 = PhoenixBridgeInterceptorProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name12, "getName(...)");
                    jqavhAXYSYCVY12.aXYSYCVY(name12, obj);
                } else if (obj instanceof PhoenixDeepLinkHandlerProvider) {
                    Fi.JQAVH jqavhAXYSYCVY13 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name13 = PhoenixDeepLinkHandlerProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name13, "getName(...)");
                    jqavhAXYSYCVY13.aXYSYCVY(name13, obj);
                } else if (obj instanceof PhoenixNavigationClassProvider) {
                    Fi.JQAVH jqavhAXYSYCVY14 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name14 = PhoenixNavigationClassProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name14, "getName(...)");
                    jqavhAXYSYCVY14.aXYSYCVY(name14, obj);
                } else if (obj instanceof PhoenixGenerateShortLinkProvider) {
                    Fi.JQAVH jqavhAXYSYCVY15 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name15 = PhoenixGenerateShortLinkProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name15, "getName(...)");
                    jqavhAXYSYCVY15.aXYSYCVY(name15, obj);
                } else if (obj instanceof PaytmH5RestringProvider) {
                    Fi.JQAVH jqavhAXYSYCVY16 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name16 = PaytmH5RestringProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name16, "getName(...)");
                    jqavhAXYSYCVY16.aXYSYCVY(name16, obj);
                } else if (obj instanceof PhoenixRevokeConsentProvider) {
                    Fi.JQAVH jqavhAXYSYCVY17 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name17 = PhoenixRevokeConsentProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name17, "getName(...)");
                    jqavhAXYSYCVY17.aXYSYCVY(name17, obj);
                } else if (obj instanceof PhoenixDomainControlPermissionProvider) {
                    Fi.JQAVH jqavhAXYSYCVY18 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name18 = PhoenixDomainControlPermissionProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name18, "getName(...)");
                    jqavhAXYSYCVY18.aXYSYCVY(name18, obj);
                } else if (obj instanceof PhoenixHawkeyeLoggerProvider) {
                    Fi.JQAVH jqavhAXYSYCVY19 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name19 = PhoenixHawkeyeLoggerProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name19, "getName(...)");
                    jqavhAXYSYCVY19.aXYSYCVY(name19, obj);
                } else if (obj instanceof PhoenixSelectAddressProvider) {
                    Fi.JQAVH jqavhAXYSYCVY20 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name20 = PhoenixSelectAddressProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name20, "getName(...)");
                    jqavhAXYSYCVY20.aXYSYCVY(name20, obj);
                } else if (obj instanceof PhoenixFirebaseTracingProvider) {
                    Fi.JQAVH jqavhAXYSYCVY21 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name21 = PhoenixFirebaseTracingProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name21, "getName(...)");
                    jqavhAXYSYCVY21.aXYSYCVY(name21, obj);
                } else if (obj instanceof PhoenixDeferredCheckoutProvider) {
                    Fi.JQAVH jqavhAXYSYCVY22 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name22 = PhoenixDeferredCheckoutProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name22, "getName(...)");
                    jqavhAXYSYCVY22.aXYSYCVY(name22, obj);
                } else if (obj instanceof PhoenixShowPaymentModesProvider) {
                    Fi.JQAVH jqavhAXYSYCVY23 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name23 = PhoenixShowPaymentModesProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name23, "getName(...)");
                    jqavhAXYSYCVY23.aXYSYCVY(name23, obj);
                } else if (obj instanceof PhoenixChooseEmiProvider) {
                    Fi.JQAVH jqavhAXYSYCVY24 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name24 = PhoenixChooseEmiProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name24, "getName(...)");
                    jqavhAXYSYCVY24.aXYSYCVY(name24, obj);
                } else if (obj instanceof PhoenixGtmDataProvider) {
                    Fi.JQAVH jqavhAXYSYCVY25 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name25 = PhoenixGtmDataProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name25, "getName(...)");
                    jqavhAXYSYCVY25.aXYSYCVY(name25, obj);
                } else if (obj instanceof PhoenixCJRSecuredSharedPrefProvider) {
                    Fi.JQAVH jqavhAXYSYCVY26 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name26 = PhoenixCJRSecuredSharedPrefProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name26, "getName(...)");
                    jqavhAXYSYCVY26.aXYSYCVY(name26, obj);
                } else if (obj instanceof NetworkRequestProvider) {
                    Fi.JQAVH jqavhAXYSYCVY27 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name27 = NetworkRequestProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name27, "getName(...)");
                    jqavhAXYSYCVY27.aXYSYCVY(name27, obj);
                } else if (obj instanceof PhoenixAddCustomViewProvider) {
                    Fi.JQAVH jqavhAXYSYCVY28 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name28 = PhoenixAddCustomViewProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name28, "getName(...)");
                    jqavhAXYSYCVY28.aXYSYCVY(name28, obj);
                } else if (obj instanceof EventPubSubProvider) {
                    Fi.JQAVH jqavhAXYSYCVY29 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name29 = EventPubSubProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name29, "getName(...)");
                    jqavhAXYSYCVY29.aXYSYCVY(name29, obj);
                } else if (obj instanceof PhoenixAuthenticateBiometricOnDeviceProvider) {
                    Fi.JQAVH jqavhAXYSYCVY30 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name30 = PhoenixAuthenticateBiometricOnDeviceProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name30, "getName(...)");
                    jqavhAXYSYCVY30.aXYSYCVY(name30, obj);
                } else if (obj instanceof PhoenixPermissionProvider) {
                    Fi.JQAVH jqavhAXYSYCVY31 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name31 = PhoenixPermissionProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name31, "getName(...)");
                    jqavhAXYSYCVY31.aXYSYCVY(name31, obj);
                } else if (obj instanceof PhoenixComsContactProvider) {
                    Fi.JQAVH jqavhAXYSYCVY32 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name32 = PhoenixComsContactProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name32, "getName(...)");
                    jqavhAXYSYCVY32.aXYSYCVY(name32, obj);
                } else if (obj instanceof PhoenixReadOTPProvider) {
                    Fi.JQAVH jqavhAXYSYCVY33 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name33 = PhoenixReadOTPProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name33, "getName(...)");
                    jqavhAXYSYCVY33.aXYSYCVY(name33, obj);
                } else if (obj instanceof PhoenixGetLangInterceptRequestProvider) {
                    Fi.JQAVH jqavhAXYSYCVY34 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name34 = PhoenixGetLangInterceptRequestProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name34, "getName(...)");
                    jqavhAXYSYCVY34.aXYSYCVY(name34, obj);
                } else if (obj instanceof CustomJsInterfaceProvider) {
                    Fi.JQAVH jqavhAXYSYCVY35 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name35 = CustomJsInterfaceProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name35, "getName(...)");
                    jqavhAXYSYCVY35.aXYSYCVY(name35, obj);
                } else if (obj instanceof PhoenixLaunchAppDataProvider) {
                    Fi.JQAVH jqavhAXYSYCVY36 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name36 = PhoenixLaunchAppDataProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name36, "getName(...)");
                    jqavhAXYSYCVY36.aXYSYCVY(name36, obj);
                } else if (obj instanceof PhoenixTtsProvider) {
                    Fi.JQAVH jqavhAXYSYCVY37 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name37 = PhoenixTtsProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name37, "getName(...)");
                    jqavhAXYSYCVY37.aXYSYCVY(name37, obj);
                } else if (obj instanceof TextScannerProvider) {
                    Fi.JQAVH jqavhAXYSYCVY38 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name38 = TextScannerProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name38, "getName(...)");
                    jqavhAXYSYCVY38.aXYSYCVY(name38, obj);
                } else {
                    Fi.JQAVH jqavhAXYSYCVY39 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name39 = obj.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name39, "getName(...)");
                    jqavhAXYSYCVY39.aXYSYCVY(name39, obj);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addProviders$default(PhoenixManager phoenixManager, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = null;
        }
        phoenixManager.addProviders(list);
    }

    @JvmStatic
    public static final void addSubscribeBridges(List<String> listOfSubscribeBridgesOne) {
        Intrinsics.checkNotNullParameter(listOfSubscribeBridgesOne, "listOfSubscribeBridgesOne");
        for (String str : listOfSubscribeBridgesOne) {
            if (!listOfSubscribeBridges.contains(str)) {
                listOfSubscribeBridges.add(str);
            }
        }
    }

    @JvmStatic
    public static final void addTempPlugins(List<? extends Fi.XbU7b> listOfAdditionalPlugins, String appUniqueId) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        if (listOfAdditionalPlugins != null) {
            if (listOfAdditionalPlugins.isEmpty()) {
                listOfAdditionalPlugins = null;
            }
            if (listOfAdditionalPlugins != null) {
                Ri.AAnYcst aAnYcst = Ri.AAnYcst.eszJ2B0a;
                aAnYcst.aXYSYCVY(listOfAdditionalPlugins, appUniqueId);
                aAnYcst.rjljd6i(listOfAdditionalPlugins);
            }
        }
    }

    public static /* synthetic */ void addTempPlugins$default(List list, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = null;
        }
        addTempPlugins(list, str);
    }

    @JvmStatic
    public static final void addTempProviders(List<? extends Object> listOfAdditionalProviders, String appUniqueId) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        if (listOfAdditionalProviders != null) {
            if (listOfAdditionalProviders.isEmpty()) {
                listOfAdditionalProviders = null;
            }
            if (listOfAdditionalProviders != null) {
                Ri.AAnYcst aAnYcst = Ri.AAnYcst.eszJ2B0a;
                aAnYcst.eLbhX59K(listOfAdditionalProviders, appUniqueId);
                aAnYcst.zPJpxWz(listOfAdditionalProviders);
            }
        }
    }

    public static /* synthetic */ void addTempProviders$default(List list, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = null;
        }
        addTempProviders(list, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearCache$lambda$11(Activity activity) {
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        WebView webView = new WebView(activity);
        activity.deleteDatabase("webviewCache.db");
        activity.deleteDatabase("webview.db");
        webView.clearCache(true);
        webView.clearHistory();
        webView.clearFormData();
        WebStorage.getInstance().deleteAllData();
        YcaGN.eszJ2B0a.aXYSYCVY(TAG, "clear cache completed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearCacheWebViewSpecific$lambda$13(Activity activity) {
        new WebView(activity).clearCache(true);
    }

    private final void deleteSharedPreferenceForFileName(String fileName) {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(TAG, "file name" + fileName);
        if (fileName != null) {
            ycaGN.eszJ2B0a(TAG, "file name" + fileName);
            ZQB7k.eszJ2B0a.zDWsfFRp(fileName).edit().clear().apply();
        }
    }

    @JvmStatic
    public static final Application getContext() {
        Application application2 = application;
        if (application2 != null) {
            return application2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("application");
        return null;
    }

    @JvmStatic
    public static final Context getContextWithTracking() {
        Application applicationContext;
        Application application2 = application;
        if (application2 != null) {
            if (application2 != null) {
                return application2;
            }
            Intrinsics.throwUninitializedPropertyAccessException("application");
            return null;
        }
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAppUtilityProvider.class.getName());
        if (phoenixAppUtilityProvider != null && (applicationContext = phoenixAppUtilityProvider.getApplicationContext()) != null) {
            application = applicationContext;
            return applicationContext;
        }
        HashMap map = new HashMap();
        map.put("flowName", "phoenix_application_context_not_isInitialized");
        O0DWnU.eszJ2B0a.aXYSYCVY(map);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void init$default(PhoenixManager phoenixManager, Application application2, List list, List list2, boolean z10, boolean z11, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = null;
        }
        if ((i10 & 4) != 0) {
            list2 = null;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        if ((i10 & 32) != 0) {
            str = "debug";
        }
        phoenixManager.init(application2, list, list2, z10, z11, str);
    }

    @JvmStatic
    public static final boolean isInitialized() {
        return isInit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void launchPhoenixContainerActivity$default(PhoenixManager phoenixManager, Context context, String str, String str2, Bundle bundle, PhoenixLaunchAnalytics phoenixLaunchAnalytics, String str3, List list, List list2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 16) != 0) {
            phoenixLaunchAnalytics = null;
        }
        if ((i10 & 64) != 0) {
            list = null;
        }
        if ((i10 & 128) != 0) {
            list2 = null;
        }
        if ((i10 & 256) != 0) {
            z10 = false;
        }
        phoenixManager.launchPhoenixContainerActivity(context, str, str2, bundle, phoenixLaunchAnalytics, str3, list, list2, z10);
    }

    @JvmStatic
    public static final void loadError(Integer type, HashMap<String, String> map, String urlOrAssetPath) throws JSONException {
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        loadError(type, map, (PhoenixLaunchAnalytics) null);
    }

    public static /* synthetic */ void loadError$default(Integer num, HashMap map, String str, int i10, Object obj) throws JSONException {
        if ((i10 & 2) != 0) {
            map = null;
        }
        if ((i10 & 4) != 0) {
            str = "";
        }
        loadError(num, (HashMap<String, String>) map, str);
    }

    @JvmStatic
    public static final void loadPage(String appUniqueId, String urlOrAssetPath, MY3jR callback, Bundle bundle, String deeplinkData, boolean isTransparent, List<? extends Fi.XbU7b> listOfTempPlugins, List<? extends Object> listOfTempProviders, Activity activity) throws JSONException {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        loadPage(appUniqueId, urlOrAssetPath, callback, bundle, deeplinkData, isTransparent, listOfTempPlugins, listOfTempProviders, activity, null);
    }

    public static /* synthetic */ void loadPage$default(String str, String str2, MY3jR mY3jR, Bundle bundle, String str3, boolean z10, List list, List list2, Activity activity, int i10, Object obj) throws JSONException {
        if ((i10 & 8) != 0) {
            bundle = null;
        }
        if ((i10 & 16) != 0) {
            str3 = null;
        }
        if ((i10 & 32) != 0) {
            z10 = false;
        }
        if ((i10 & 64) != 0) {
            list = null;
        }
        if ((i10 & 128) != 0) {
            list2 = null;
        }
        if ((i10 & 256) != 0) {
            activity = null;
        }
        loadPage(str, str2, mY3jR, bundle, str3, z10, list, list2, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x0144  */
    public final void onDoesAppExistCallback(boolean doesAppExist, String appUniqueId, String urlOrAssetPath, Bundle bundle, String deeplinkData, boolean isTransparent, List<? extends Fi.XbU7b> listOfTempPlugins, List<? extends Object> listOfTempProviders, MY3jR callback, Activity activity, PhoenixLaunchAnalytics phoenixLaunchAnalytics) throws JSONException {
        Bundle bundle2;
        String str;
        String str2;
        String str3;
        String str4;
        HashMap map;
        String str5;
        boolean z10;
        Context contextWithTracking = activity;
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(TAG, "onDoesAppExistCallback url deeplinkData:" + doesAppExist + " " + urlOrAssetPath + " " + deeplinkData);
        String str6 = buildType;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("build type: ");
        sb2.append(str6);
        ycaGN.eszJ2B0a(TAG, sb2.toString());
        String str7 = "Phoenix SDK Params";
        if (bundle == null || (bundle2 = bundle.getBundle("Phoenix SDK Params")) == null) {
            bundle2 = new Bundle();
        }
        isFromDeepLinkStatus = bundle2.getBoolean("isFromDeeplink");
        bundle2.getBoolean("isThisPushWindow", false);
        HashMap map2 = new HashMap();
        map2.put("aId", appUniqueId);
        map2.put("deeplink", bundle2.getString("deeplink"));
        map2.put("category", bundle2.getString("category"));
        if (!doesAppExist) {
            loadError((Integer) 2, (HashMap<String, String>) map2, phoenixLaunchAnalytics);
            if (callback != null) {
                callback.eszJ2B0a(false);
                return;
            }
            return;
        }
        Application application2 = null;
        if (!Xi.AAnYcst.eszJ2B0a.zPJpxWz() && !isUatEnvironment() && StringsKt.startsWith$default(urlOrAssetPath, "http://", false, 2, (Object) null)) {
            Application application3 = application;
            if (application3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("application");
            } else {
                application2 = application3;
            }
            Toast.makeText(application2, "'http' calls not allowed. Use 'https' only or Please contact Paytm administrator team.", 1).show();
            if (callback != null) {
                callback.eszJ2B0a(false);
            }
        } else {
            if (p022aj.N1vNRFSd.eszJ2B0a.zPJpxWz(urlOrAssetPath)) {
                net.one97.paytm.phoenix.core.RFQ3AA8 rfq3aa8 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a;
                Fi.JQAVH jqavhAXYSYCVY = rfq3aa8.aXYSYCVY();
                String name = PhoenixAppUtilityProvider.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (getMiniAppStagingSwitchStatus()) {
                    ycaGN.aXYSYCVY(TAG, "Inside if getMiniAppStagingSwitchStatus, Doing all validations");
                    String string = bundle2.getString("appType", "");
                    if (string == null) {
                        string = "";
                    }
                    if (StringsKt.equals(string, "EXTERNAL_TRANSACTIONAL", true) || StringsKt.equals(string, "EXTERNAL_NON_TRANSACTIONAL", true)) {
                        Fi.JQAVH jqavhAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                        String name2 = PhoenixDomainControlPermissionProvider.class.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        PhoenixDomainControlPermissionProvider phoenixDomainControlPermissionProvider = (PhoenixDomainControlPermissionProvider) jqavhAXYSYCVY2.eszJ2B0a(name2);
                        String strSMxPLer = PhoenixCommonUtils.eszJ2B0a.sMxPLer(urlOrAssetPath);
                        ycaGN.eszJ2B0a(TAG, "domain check: " + strSMxPLer);
                        if (phoenixDomainControlPermissionProvider != null) {
                            str3 = "the Domain ";
                            str4 = "https://";
                            map = map2;
                            str5 = " is not whitelisted";
                            if (((Boolean) PhoenixDomainControlPermissionProvider.DefaultImpls.doesAppHasPermissionToOpenThisDomain$default(phoenixDomainControlPermissionProvider, strSMxPLer, null, urlOrAssetPath, 2, null).getFirst()).booleanValue()) {
                                ycaGN.eszJ2B0a(TAG, "domain blacklisted: " + strSMxPLer);
                                loadError((Integer) 3, (HashMap<String, String>) map, phoenixLaunchAnalytics);
                                if (contextWithTracking != null) {
                                    Si.MY3jR.mK94T(contextWithTracking, str3 + strSMxPLer + str5);
                                }
                                if (callback != null) {
                                    callback.eszJ2B0a(false);
                                    return;
                                }
                            } else {
                                z10 = false;
                            }
                        } else {
                            str3 = "the Domain ";
                            str4 = "https://";
                            map = map2;
                            z10 = false;
                            str5 = " is not whitelisted";
                        }
                    } else {
                        str3 = "the Domain ";
                        str4 = "https://";
                        map = map2;
                        z10 = false;
                        str5 = " is not whitelisted";
                    }
                    ycaGN.eszJ2B0a(TAG, "Not Staging build. Applying domain whitelisting: ");
                    boolean z11 = 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01eb: INVOKE (r3v15 'z11' boolean) = (r23v0 ?? I:??[OBJECT, ARRAY]), ("isFromDeeplink") VIRTUAL call: android.os.BaseBundle.getBoolean(java.lang.String):boolean A[DECLARE_VAR, MD:(java.lang.String):boolean (c)] (LINE:492) in method: net.one97.paytm.phoenix.PhoenixManager.onDoesAppExistCallback(boolean, java.lang.String, java.lang.String, android.os.Bundle, java.lang.String, boolean, java.util.List<? extends Fi.XbU7b>, java.util.List<? extends java.lang.Object>, net.one97.paytm.phoenix.PhoenixManager$MY3jR, android.app.Activity, net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics):void, file: classes2.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r23v0 ??
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 903
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.PhoenixManager.onDoesAppExistCallback(boolean, java.lang.String, java.lang.String, android.os.Bundle, java.lang.String, boolean, java.util.List, java.util.List, net.one97.paytm.phoenix.PhoenixManager$MY3jR, android.app.Activity, net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics):void");
                }

                private final void registerPlugins(List<? extends Fi.XbU7b> listOfAdditionalPlugins) {
                    net.one97.paytm.phoenix.core.RFQ3AA8 rfq3aa8 = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a;
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new Jgaqro());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new EqoNERY());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new Uax1Qkb());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new EmRtIy());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new IeqQhX());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new C5n1dZn());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new IY86dI());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new TL9Sj());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new FjpcyPCD());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new AWBQ0Hz());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new MF0hzK());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new XlD7V());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new QeEV5ji());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new TYys0Y());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new Ncz6mJ());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new O4dWSEah());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new PhoenixAnalyticsPlugin());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new I8loLBkM());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new C0PPI());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new PUGL0nwi());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new A1EmNsWL());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new NkLCk());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new RVm1H());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new net.one97.paytm.phoenix.plugin.XR9Xco());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new Wl27nX2());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new JWMyM());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new WEiZIW());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new T7aDR());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new DVb0tc());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new JnxaAci());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new ZwLPSrZ());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new S104V());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new ANdw3bYe());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new Kzoay5());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new Ic4QO());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new Kb9URZ());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new XHtY1tQ());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new Y1YjOjK6());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new MNBnd());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new XVd5q());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new GOAYge());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new SvaBAkIt());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new CadWAic());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new KeEzd6Yp());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new PhoenixComsContactPlugin());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new H2DWl());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new net.one97.paytm.phoenix.plugin.VVpVRy());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new Rdh1Vb());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new Ln4GY());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new net.one97.paytm.phoenix.plugin.XbU7b());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new F2eIDhA8());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new LoLNhIF());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new XaeRKn());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new OkJT6HP());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new PEHS84h());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new BfwhFBL());
                    rfq3aa8.eszJ2B0a().osx7Pl0E(new WNxFDvX());
                    if (listOfAdditionalPlugins != null) {
                        Iterator<T> it2 = listOfAdditionalPlugins.iterator();
                        while (it2.hasNext()) {
                            net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.eszJ2B0a().osx7Pl0E((Fi.XbU7b) it2.next());
                        }
                    }
                    Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name = PhoenixFileDownloadProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    jqavhAXYSYCVY.aXYSYCVY(name, new PhoenixFileDownloadProvider());
                }

                @JvmStatic
                public static final void removeSubScribeBridges(String bridgeName) {
                    Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
                    if (listOfSubscribeBridges.contains(bridgeName)) {
                        listOfSubscribeBridges.remove(bridgeName);
                    }
                }

                @JvmStatic
                public static final void removeTempPlugins(String appUniqueId) {
                    Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
                    Ri.AAnYcst aAnYcst = Ri.AAnYcst.eszJ2B0a;
                    aAnYcst.qLLw0g(appUniqueId);
                    aAnYcst.zDWsfFRp(appUniqueId);
                }

                @JvmStatic
                public static final void removeTempPluginsProviders(String appUniqueId) {
                    Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
                    Ri.AAnYcst.eszJ2B0a.ivfTYNl(appUniqueId);
                }

                @JvmStatic
                public static final void removeTempProviders(String uniqueId) {
                    Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
                    Ri.AAnYcst aAnYcst = Ri.AAnYcst.eszJ2B0a;
                    aAnYcst.uTIfLNK0(uniqueId);
                    aAnYcst.osx7Pl0E(uniqueId);
                }

                @JvmStatic
                public static final void sendDataOnSubscribeEvent(String bridgeName, JSONObject dataObject, Context context) throws JSONException {
                    Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intent intent = new Intent();
                    intent.setAction(bridgeName);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("data", dataObject);
                    Bundle bundle = new Bundle();
                    PhoenixCommonUtils.eszJ2B0a.ivfTYNl(jSONObject, bundle);
                    intent.putExtras(bundle);
                    aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(intent);
                }

                @JvmStatic
                public static final void sendDataOnSubscribeEventViaIntent(String bridgeName, JSONObject dataObject, Context context) throws JSONException {
                    Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intent intent = new Intent();
                    intent.setAction(bridgeName);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("data", dataObject);
                    intent.putExtra("response_data", jSONObject.toString());
                    aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(intent);
                }

                @JvmStatic
                public static final void sendErrorOnSubscribeEvent(String bridgeName, JSONObject errorObject, Context context, boolean isCustomError) throws JSONException {
                    Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
                    Intrinsics.checkNotNullParameter(errorObject, "errorObject");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intent intent = new Intent();
                    intent.setAction(bridgeName);
                    JSONObject jSONObject = new JSONObject();
                    if (isCustomError) {
                        jSONObject.put("data", errorObject);
                    } else {
                        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, errorObject);
                    }
                    Bundle bundle = new Bundle();
                    PhoenixCommonUtils.eszJ2B0a.ivfTYNl(jSONObject, bundle);
                    intent.putExtras(bundle);
                    aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(intent);
                }

                public static /* synthetic */ void sendErrorOnSubscribeEvent$default(String str, JSONObject jSONObject, Context context, boolean z10, int i10, Object obj) throws JSONException {
                    if ((i10 & 8) != 0) {
                        z10 = false;
                    }
                    sendErrorOnSubscribeEvent(str, jSONObject, context, z10);
                }

                @JvmStatic
                public static final void unRegisterAlwaysActiveReceiver(String bridgeName, Context context) {
                    Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intent intent = new Intent();
                    intent.setAction(bridgeName);
                    intent.putExtra("msgType", "unsubscribe");
                    aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(intent);
                }

                public final void addAlwaysActiveSubscriberBridges(ArrayList<String> bridgeNames) {
                    Intrinsics.checkNotNullParameter(bridgeNames, "bridgeNames");
                    alwaysActiveSubscribedBridgesList.addAll(CollectionsKt.minus((Iterable) bridgeNames, (Iterable) alwaysActiveSubscribedBridgesList));
                }

                public final void clearCache(final Activity activity) {
                    Set<String> setKeySet;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    try {
                        activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.HicDZW
                            @Override // java.lang.Runnable
                            public final void run() {
                                PhoenixManager.clearCache$lambda$11(activity);
                            }
                        });
                        ZQB7k.MY3jR mY3jR = ZQB7k.eszJ2B0a;
                        Map<String, ?> all = mY3jR.zDWsfFRp(mY3jR.eLbhX59K()).getAll();
                        if (all == null || (setKeySet = all.keySet()) == null) {
                            return;
                        }
                        for (String str : setKeySet) {
                            YcaGN.eszJ2B0a.eszJ2B0a(TAG, "delete shared pref file name" + str);
                            INSTANCE.deleteSharedPreferenceForFileName(str);
                        }
                    } catch (Exception e10) {
                        YcaGN.eszJ2B0a.aXYSYCVY(TAG, "clear cache exception" + e10);
                    }
                }

                public final void clearCacheWebViewSpecific(final Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    try {
                        activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.JQAVH
                            @Override // java.lang.Runnable
                            public final void run() {
                                PhoenixManager.clearCacheWebViewSpecific$lambda$13(activity);
                            }
                        });
                    } catch (Exception e10) {
                        YcaGN.eszJ2B0a.eszJ2B0a(TAG, "exception" + e10);
                    }
                }

                public final Bundle createStartupParamBundleWithoutDeeplink$phoenix_release(Bundle bundle) {
                    Bundle bundle2 = new Bundle();
                    for (String str : PhoenixCommonUtils.eszJ2B0a.yxejkub().keySet()) {
                        if (bundle != null && bundle.containsKey(str)) {
                            Object obj = bundle != null ? bundle.get(str) : null;
                            if (obj instanceof String) {
                                bundle2.putString(str, (String) obj);
                            } else if (obj instanceof Boolean) {
                                bundle2.putBoolean(str, ((Boolean) obj).booleanValue());
                            } else if (obj instanceof Integer) {
                                bundle2.putInt(str, ((Number) obj).intValue());
                            } else if (obj instanceof Float) {
                                bundle2.putFloat(str, ((Number) obj).floatValue());
                            } else if (obj instanceof Long) {
                                bundle2.putLong(str, ((Number) obj).longValue());
                            } else if (obj instanceof Double) {
                                bundle2.putDouble(str, ((Number) obj).doubleValue());
                            } else if (obj instanceof Byte) {
                                bundle2.putByte(str, ((Number) obj).byteValue());
                            } else if (obj instanceof Character) {
                                bundle2.putChar(str, ((Character) obj).charValue());
                            } else if (obj instanceof Short) {
                                bundle2.putShort(str, ((Number) obj).shortValue());
                            } else if (obj == null) {
                                YcaGN.eszJ2B0a.aXYSYCVY(TAG, "This " + str + " has empty " + obj);
                            }
                        }
                    }
                    return bundle2;
                }

                public final List<String> getAlwaysActiveSubscribedBridgesList() {
                    return alwaysActiveSubscribedBridgesList;
                }

                public final String getBuildType$phoenix_release() {
                    return buildType;
                }

                public final String getLastOpenedAppUniqueId() {
                    return lastOpenedAppUniqueId;
                }

                public final List<String> getListOfSubscribeBridges() {
                    return listOfSubscribeBridges;
                }

                public final boolean getMiniAppStagingSwitchStatus() {
                    Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name = PhoenixAppUtilityProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) jqavhAXYSYCVY.eszJ2B0a(name);
                    if (phoenixAppUtilityProvider == null || phoenixAppUtilityProvider.isStagingApp()) {
                        return PGzD6265.eszJ2B0a.eszJ2B0a(TPlO3.BACKEND_CONFIG_STATUS);
                    }
                    return true;
                }

                public final net.one97.paytm.phoenix.core.web.NUIvmoc.MY3jR getPhoenixOnShowFileChooser() {
                    return null;
                }

                public final Bundle getSParamsBundle() {
                    return sParamsBundle;
                }

                public final synchronized void init(Application application2, List<? extends Fi.XbU7b> listOfAdditionalPlugins, List<? extends Object> listOfAdditionalProviders, boolean isDebug, boolean isBuildTypeLaunchTime2, String appBuildType) {
                    Intrinsics.checkNotNullParameter(application2, "application");
                    Intrinsics.checkNotNullParameter(appBuildType, "appBuildType");
                    if (isInit) {
                        return;
                    }
                    Xi.AAnYcst.eszJ2B0a.q1ORKN(isDebug);
                    application = application2;
                    isBuildTypeLaunchTime = isBuildTypeLaunchTime2;
                    buildType = appBuildType;
                    YcaGN.eszJ2B0a.osx7Pl0E(isDebug);
                    addProviders(listOfAdditionalProviders);
                    registerPlugins(listOfAdditionalPlugins);
                    isInit = true;
                }

                public final boolean isBuildTypeLaunchTime$phoenix_release() {
                    return isBuildTypeLaunchTime;
                }

                public final boolean isFromDeepLinkStatus$phoenix_release() {
                    return isFromDeepLinkStatus;
                }

                public final boolean isUatEnvironment() {
                    return isUatEnvironment;
                }

                public final boolean isUatEnvironment$phoenix_release() {
                    return isUatEnvironment;
                }

                public final void launchPhoenixContainerActivity(Context context, String url, String deeplink, Bundle bundle, PhoenixLaunchAnalytics phoenixLaunchAnalytics, String appUniqueId, List<? extends Fi.XbU7b> listOfTempPlugins, List<? extends Object> listOfTempProviders, boolean isTransparent) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                    Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
                    YcaGN ycaGN = YcaGN.eszJ2B0a;
                    ycaGN.eszJ2B0a(TAG, "launchPhoenixContainerActivity: Starting container activity launch");
                    ycaGN.eszJ2B0a(TAG, "launchPhoenixContainerActivity: appUniqueId=" + appUniqueId + " url=" + url + " deeplink=" + deeplink);
                    ycaGN.eszJ2B0a(TAG, "launchPhoenixContainerActivity: tempPlugins count=" + (listOfTempPlugins != null ? listOfTempPlugins.size() : 0) + " tempProviders count=" + (listOfTempProviders != null ? listOfTempProviders.size() : 0));
                    String simpleName = Reflection.getOrCreateKotlinClass(context.getClass()).getSimpleName();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("launchPhoenixContainerActivity: context type=");
                    sb2.append(simpleName);
                    ycaGN.eszJ2B0a(TAG, sb2.toString());
                    PhoenixCommonUtils.eszJ2B0a.yRhi0ouT(context, url, deeplink, bundle, phoenixLaunchAnalytics, appUniqueId, listOfTempPlugins, listOfTempProviders, isTransparent);
                    ycaGN.eszJ2B0a(TAG, "launchPhoenixContainerActivity: Container activity launch delegated to PhoenixCommonUtils");
                }

                public final void setAlwaysActiveSubscribedBridgesList(List<String> list) {
                    Intrinsics.checkNotNullParameter(list, "<set-?>");
                    alwaysActiveSubscribedBridgesList = list;
                }

                public final void setBuildType$phoenix_release(String str) {
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    buildType = str;
                }

                public final void setBuildTypeLaunchTime$phoenix_release(boolean z10) {
                    isBuildTypeLaunchTime = z10;
                }

                public final void setFromDeepLinkStatus$phoenix_release(boolean z10) {
                    isFromDeepLinkStatus = z10;
                }

                public final void setLastOpenedAppUniqueId(String str) {
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    lastOpenedAppUniqueId = str;
                }

                public final void setListOfSubscribeBridges(List<String> list) {
                    Intrinsics.checkNotNullParameter(list, "<set-?>");
                    listOfSubscribeBridges = list;
                }

                public final void setPhoenixFeatureConfigurationMap(Map<String, Boolean> map) {
                    PhoenixConfigUtils.eszJ2B0a.mTWLV(map);
                }

                public final void setSParamsBundle(Bundle bundle) {
                    sParamsBundle = bundle;
                }

                public final void setUatEnvironment(boolean environment) {
                    isUatEnvironment = environment;
                }

                public final void setUatEnvironment$phoenix_release(boolean z10) {
                    isUatEnvironment = z10;
                }

                @JvmStatic
                public static final void loadError(Integer type, HashMap<String, String> map, PhoenixLaunchAnalytics phoenixLaunchAnalytics) throws JSONException {
                    Application application2;
                    Application application3;
                    YcaGN ycaGN = YcaGN.eszJ2B0a;
                    ycaGN.eszJ2B0a(TAG, "loadError:" + type + " map:" + map);
                    Bundle bundle = new Bundle();
                    PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
                    phoenixCommonUtils.dUI84(bundle);
                    bundle.putBoolean("paytmShowTitleBar", false);
                    bundle.putBoolean("isErrorCase", true);
                    bundle.putString(lkIInf.BebXZap, map != null ? map.get("deeplink") : null);
                    bundle.putString("aId", map != null ? map.get("aId") : null);
                    bundle.putString("category", map != null ? map.get("category") : null);
                    bundle.putString("urlOrAssetPath", map != null ? map.get("urlOrAssetPath") : null);
                    bundle.putString("apiErrorCode", map != null ? map.get("apiErrorCode") : null);
                    bundle.putString("apiErrorMessage", map != null ? map.get("apiErrorMessage") : null);
                    ycaGN.eszJ2B0a(TAG, "bundle:" + bundle + "}");
                    if (application != null) {
                        if (map != null && map.containsKey("isTransparentActivity") && StringsKt.equals$default(map.get("isTransparentActivity"), "Y", false, 2, null)) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putBoolean("isTransparentActivity", true);
                            bundle.putBundle("Phoenix SDK Params", bundle2);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("message", "Couldn't present popup");
                            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, Fi.AAnYcst.FORBIDDEN.ordinal());
                            Application application4 = application;
                            if (application4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("application");
                                application3 = null;
                            } else {
                                application3 = application4;
                            }
                            sendErrorOnSubscribeEvent$default("showPhoenixPopup", jSONObject, application3, false, 8, null);
                            Application application5 = application;
                            if (application5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("application");
                                application5 = null;
                            }
                            unRegisterAlwaysActiveReceiver("showPhoenixPopup", application5);
                        }
                        Application application6 = application;
                        if (application6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("application");
                            application2 = null;
                        } else {
                            application2 = application6;
                        }
                        PhoenixCommonUtils.ajI4U(phoenixCommonUtils, application2, null, bundle, type, phoenixLaunchAnalytics, 2, null);
                    }
                }

                @JvmStatic
                public static final void loadPage(String appUniqueId, String urlOrAssetPath, MY3jR callback, Bundle bundle, String deeplinkData, boolean isTransparent, List<? extends Fi.XbU7b> listOfTempPlugins, List<? extends Object> listOfTempProviders, Activity activity, PhoenixLaunchAnalytics phoenixLaunchAnalytics) throws JSONException {
                    Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
                    Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
                    PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
                    phoenixCommonUtils.oZ7qYn("PhoenixManager.loadPage", 9002);
                    YcaGN.eszJ2B0a.eszJ2B0a(TAG, "loadPage:" + appUniqueId);
                    if (bundle == null || bundle.getBundle("Phoenix SDK Params") == null) {
                        new Bundle();
                    }
                    Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                    String name = PhoenixFirebaseTracingProvider.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    PhoenixFirebaseTracingProvider phoenixFirebaseTracingProvider = (PhoenixFirebaseTracingProvider) jqavhAXYSYCVY.eszJ2B0a(name);
                    if (phoenixFirebaseTracingProvider != null) {
                        phoenixFirebaseTracingProvider.startPhoenixActivityToWebPageStartTrace(appUniqueId);
                    }
                    INSTANCE.onDoesAppExistCallback(true, appUniqueId, urlOrAssetPath, bundle, deeplinkData, isTransparent, listOfTempPlugins, listOfTempProviders, callback, activity, phoenixLaunchAnalytics);
                    phoenixCommonUtils.rJCQt16("PhoenixManager.loadPage", 9002);
                }

                public static /* synthetic */ void loadPage$default(String str, String str2, MY3jR mY3jR, Bundle bundle, String str3, boolean z10, List list, List list2, Activity activity, PhoenixLaunchAnalytics phoenixLaunchAnalytics, int i10, Object obj) throws JSONException {
                    if ((i10 & 8) != 0) {
                        bundle = null;
                    }
                    if ((i10 & 16) != 0) {
                        str3 = null;
                    }
                    if ((i10 & 32) != 0) {
                        z10 = false;
                    }
                    if ((i10 & 64) != 0) {
                        list = null;
                    }
                    if ((i10 & 128) != 0) {
                        list2 = null;
                    }
                    if ((i10 & 256) != 0) {
                        activity = null;
                    }
                    if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        phoenixLaunchAnalytics = null;
                    }
                    loadPage(str, str2, mY3jR, bundle, str3, z10, list, list2, activity, phoenixLaunchAnalytics);
                }

                public static /* synthetic */ void loadError$default(Integer num, HashMap map, PhoenixLaunchAnalytics phoenixLaunchAnalytics, int i10, Object obj) throws JSONException {
                    if ((i10 & 2) != 0) {
                        map = null;
                    }
                    if ((i10 & 4) != 0) {
                        phoenixLaunchAnalytics = null;
                    }
                    loadError(num, (HashMap<String, String>) map, phoenixLaunchAnalytics);
                }

                public final void setPhoenixOnShowFileChooser(net.one97.paytm.phoenix.core.web.NUIvmoc.MY3jR mY3jR) {
                }
            }
