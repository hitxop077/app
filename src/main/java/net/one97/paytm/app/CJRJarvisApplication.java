package net.one97.paytm.app;

import Oa.zP.COsHXoE;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.lifecycle.LksRT6;
import com.paytm.network.CJRVolley;
import com.paytm.network.NetworkApiUtils;
import com.paytm.network.api.dispatcher.NetworkDispatcher;
import com.paytm.network.utils.NetworkModule;
import com.paytm.utility.imagelib.PaytmLibraryGlideModule;
import dagger.hilt.android.HiltAndroidApp;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.Jgaqro;
import net.one97.paytm.R;
import net.one97.paytm.S9Hj6Bxi;
import net.one97.paytm.app.init.NetworkInitializer;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.common.entity.CJRCatalogSavedState;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.common.entity.shopping.CJRUrlUtmData;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.deeplink.PaytmDebugDeeplinkHandler;
import net.one97.paytm.eventflux.EventFluxLoggerImpl;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.homepage.helper.Jg4Z0Io9;
import net.one97.paytm.nativesdk.BuildConfig;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.network.NetworkModuleErrorHandler;
import net.one97.paytm.paymentsLimit.PaymentsLimitImpl;
import net.one97.paytm.utils.AjKBk;
import net.one97.paytm.utils.AliKj1I;
import net.one97.paytm.utils.B7jyquGm;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.CpUzy;
import net.one97.paytm.utils.FjjWA4N;
import net.one97.paytm.utils.GAJbYy;
import net.one97.paytm.utils.MkXy0K3;
import net.one97.paytm.utils.UvR31Td;
import net.one97.storefront.utils.SFGTMConstants;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 ý\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002þ\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\n\u0010\bJ\u0010\u0010\f\u001a\u00020\u000bH\u0086 ¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000bH\u0086 ¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\u000f\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\u0010\u0010\bJ\u0010\u0010\u0011\u001a\u00020\u000bH\u0086 ¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u000bH\u0086 ¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\u0013\u0010\bJ\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0005J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\r\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u0018J\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010$\u001a\u00020\u0014H\u0000¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010&\u001a\u00020\u0014H\u0000¢\u0006\u0004\b%\u0010\u0005J\r\u0010'\u001a\u00020\u0014¢\u0006\u0004\b'\u0010\u0005J\r\u0010(\u001a\u00020\u0014¢\u0006\u0004\b(\u0010\u0005J\r\u0010)\u001a\u00020\u0014¢\u0006\u0004\b)\u0010\u0005J\r\u0010*\u001a\u00020\u0014¢\u0006\u0004\b*\u0010\u0005J\r\u0010+\u001a\u00020\u0014¢\u0006\u0004\b+\u0010\u0005J\u0015\u0010-\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u0006¢\u0006\u0004\b-\u0010\u001bJ\u0015\u0010.\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u0006¢\u0006\u0004\b.\u0010\u001bJ\r\u0010/\u001a\u00020\u0014¢\u0006\u0004\b/\u0010\u0005J\r\u00100\u001a\u00020\u0014¢\u0006\u0004\b0\u0010\u0005J\r\u00101\u001a\u00020\u0014¢\u0006\u0004\b1\u0010\u0005J\r\u00102\u001a\u00020\u0014¢\u0006\u0004\b2\u0010\u0005J\r\u00103\u001a\u00020\u0014¢\u0006\u0004\b3\u0010\u0005J\r\u00104\u001a\u00020\u0014¢\u0006\u0004\b4\u0010\u0005J\r\u00105\u001a\u00020\u0014¢\u0006\u0004\b5\u0010\u0005J\r\u00106\u001a\u00020\u0014¢\u0006\u0004\b6\u0010\u0005J\u000f\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u0004\u0018\u000107¢\u0006\u0004\b:\u00109J\r\u0010;\u001a\u00020\u0014¢\u0006\u0004\b;\u0010\u0005J\r\u0010<\u001a\u00020\u0014¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010=\u001a\u0004\u0018\u000107¢\u0006\u0004\b=\u00109J\r\u0010>\u001a\u00020\u0014¢\u0006\u0004\b>\u0010\u0005J\u000f\u0010@\u001a\u0004\u0018\u00010?¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020\u00142\u0006\u0010B\u001a\u00020\u0016¢\u0006\u0004\bC\u0010DJ#\u0010I\u001a\u00020\u00142\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00060E2\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bI\u0010JJ\u000f\u0010L\u001a\u00020\u0014H\u0000¢\u0006\u0004\bK\u0010\u0005J\r\u0010M\u001a\u00020\u0014¢\u0006\u0004\bM\u0010\u0005J\r\u0010N\u001a\u00020\u0014¢\u0006\u0004\bN\u0010\u0005J\u0017\u0010Q\u001a\u00020\u00142\u0006\u0010O\u001a\u00020\u0016H\u0000¢\u0006\u0004\bP\u0010DJ\u000f\u0010S\u001a\u00020\u0014H\u0000¢\u0006\u0004\bR\u0010\u0005J\u000f\u0010U\u001a\u00020\u0014H\u0000¢\u0006\u0004\bT\u0010\u0005J\u000f\u0010W\u001a\u00020\u000bH\u0000¢\u0006\u0004\bV\u0010\rJ\u000f\u0010Y\u001a\u00020\u0014H\u0000¢\u0006\u0004\bX\u0010\u0005J\u000f\u0010[\u001a\u00020\u0014H\u0000¢\u0006\u0004\bZ\u0010\u0005J\u000f\u0010]\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\\\u0010\u0005J\u000f\u0010_\u001a\u00020\u0016H\u0000¢\u0006\u0004\b^\u0010\u0018J\r\u0010`\u001a\u00020\u0014¢\u0006\u0004\b`\u0010\u0005J\u001b\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020b0aH\u0000¢\u0006\u0004\bc\u0010dJ\r\u0010f\u001a\u00020\u0006¢\u0006\u0004\bf\u0010\bJ\u000f\u0010h\u001a\u00020\u0006H\u0000¢\u0006\u0004\bg\u0010\bJ\r\u0010i\u001a\u00020\u0006¢\u0006\u0004\bi\u0010\bJ\r\u0010j\u001a\u00020\u0006¢\u0006\u0004\bj\u0010\bJ\u000f\u0010k\u001a\u00020\u0006H\u0016¢\u0006\u0004\bk\u0010\bR\u001c\u0010m\u001a\n l*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010o\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\bo\u0010nR\u0014\u0010p\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\bp\u0010nR\"\u0010q\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010\u0018\"\u0004\bt\u0010DR\"\u0010u\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010r\u001a\u0004\bv\u0010\u0018\"\u0004\bw\u0010DR\"\u0010x\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010r\u001a\u0004\by\u0010\u0018\"\u0004\bz\u0010DR&\u0010|\u001a\u0004\u0018\u00010{8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R7\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u00012\t\u0010B\u001a\u0005\u0018\u00010\u0082\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R+\u0010\u008a\u0001\u001a\u00030\u0089\u00012\u0007\u0010B\u001a\u00030\u0089\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R,\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R,\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R+\u0010\u009d\u0001\u001a\u00030\u009c\u00012\u0007\u0010B\u001a\u00030\u009c\u00018\u0006@BX\u0086.¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001a\u0010¢\u0001\u001a\u00030¡\u00018\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R(\u0010¤\u0001\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020\u000b8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0005\b¦\u0001\u0010\rR'\u0010§\u0001\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u00168\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b§\u0001\u0010r\u001a\u0005\b§\u0001\u0010\u0018R&\u0010¨\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¨\u0001\u0010r\u001a\u0005\b¨\u0001\u0010\u0018\"\u0005\b©\u0001\u0010DR&\u0010ª\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bª\u0001\u0010r\u001a\u0005\bª\u0001\u0010\u0018\"\u0005\b«\u0001\u0010DR\u0018\u0010¬\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¬\u0001\u0010rR\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010rR*\u0010\u00ad\u0001\u001a\u00030\u0089\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010\u008b\u0001\u001a\u0006\b®\u0001\u0010\u008d\u0001\"\u0006\b¯\u0001\u0010°\u0001R&\u0010±\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b±\u0001\u0010r\u001a\u0005\b±\u0001\u0010\u0018\"\u0005\b²\u0001\u0010DR&\u0010³\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b³\u0001\u0010r\u001a\u0005\b´\u0001\u0010\u0018\"\u0005\bµ\u0001\u0010DR&\u0010¶\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¶\u0001\u0010r\u001a\u0005\b¶\u0001\u0010\u0018\"\u0005\b·\u0001\u0010DR\u0018\u0010¸\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¸\u0001\u0010nR(\u0010¹\u0001\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¹\u0001\u0010n\u001a\u0005\bº\u0001\u0010\b\"\u0005\b»\u0001\u0010\u001bR.\u0010¼\u0001\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u00168\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b¼\u0001\u0010r\u001a\u0005\b¼\u0001\u0010\u0018\"\u0005\b½\u0001\u0010DR&\u0010¾\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¾\u0001\u0010r\u001a\u0005\b¾\u0001\u0010\u0018\"\u0005\b¿\u0001\u0010DR&\u0010À\u0001\u001a\u00020\u00168G@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÀ\u0001\u0010r\u001a\u0005\bÁ\u0001\u0010\u0018\"\u0005\bÂ\u0001\u0010DR&\u0010Ã\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÃ\u0001\u0010r\u001a\u0005\bÄ\u0001\u0010\u0018\"\u0005\bÅ\u0001\u0010DR*\u0010Æ\u0001\u001a\u00030\u0089\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÆ\u0001\u0010\u008b\u0001\u001a\u0006\bÇ\u0001\u0010\u008d\u0001\"\u0006\bÈ\u0001\u0010°\u0001R&\u0010É\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÉ\u0001\u0010r\u001a\u0005\bÉ\u0001\u0010\u0018\"\u0005\bÊ\u0001\u0010DR/\u0010Ì\u0001\u001a\u0005\u0018\u00010Ë\u00012\t\u0010B\u001a\u0005\u0018\u00010Ë\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001R\u0018\u0010Ñ\u0001\u001a\u00030Ð\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R!\u0010Ø\u0001\u001a\u00030Ó\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001R!\u0010Ý\u0001\u001a\u00030Ù\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÚ\u0001\u0010Õ\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001R!\u0010â\u0001\u001a\u00030Þ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bß\u0001\u0010Õ\u0001\u001a\u0006\bà\u0001\u0010á\u0001R!\u0010ç\u0001\u001a\u00030ã\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bä\u0001\u0010Õ\u0001\u001a\u0006\bå\u0001\u0010æ\u0001R!\u0010ì\u0001\u001a\u00030è\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bé\u0001\u0010Õ\u0001\u001a\u0006\bê\u0001\u0010ë\u0001R!\u0010ñ\u0001\u001a\u00030í\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bî\u0001\u0010Õ\u0001\u001a\u0006\bï\u0001\u0010ð\u0001R!\u0010ö\u0001\u001a\u00030ò\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bó\u0001\u0010Õ\u0001\u001a\u0006\bô\u0001\u0010õ\u0001R!\u0010û\u0001\u001a\u00030÷\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bø\u0001\u0010Õ\u0001\u001a\u0006\bù\u0001\u0010ú\u0001R\u0013\u0010ü\u0001\u001a\u00020\u00168F¢\u0006\u0007\u001a\u0005\bü\u0001\u0010\u0018¨\u0006ÿ\u0001"}, d2 = {"Lnet/one97/paytm/app/CJRJarvisApplication;", "Landroidx/multidex/MultiDexApplication;", "Landroidx/lifecycle/LksRT6;", "Lcom/paytm/eventflux/sdk/JQAVH;", "<init>", "()V", "", "appPackageName", "()Ljava/lang/String;", "appName", "channelLicenseKey", "", "clientId", "()I", "channelId", "password", "pchannelLicenseKey", "pclientId", "pchannelId", "ppassword", "", "resetIsFirstLaunch", "", p497q7.SFMiYa.PREFERENCE_IS_FIRST_LAUNCH, "()Z", "reason", "resetLastBGTIme", "(Ljava/lang/String;)V", "isAppManagerInitialized", "shouldUploadEvents", "Landroid/content/Context;", "base", "attachBaseContext", "(Landroid/content/Context;)V", "onCreate", "initializeModules$Jarvis_paytmRelease", "initializeModules", "executeOnMainThread$Jarvis_paytmRelease", "executeOnMainThread", "initForegroundRequiredLibrary", "onAppForground", "onAppStop", "stopAppLaunchAppReadyTrace", "stopAppInitToActivityInitTrace", "flowName", "appLaunchFinished", "putAppLaunchPreRenderTraceAttributeAndStop", "cancelAppLaunchAppReadyTrace", "handleAppLaunchInBackground", "cancelFirebaseTracesBeyondLimit", "updateIsAppLaunching", "updatePaytmNotificationSDKUserConfig", "updatePaytmAnalyticsSDKUserConfig", "updatePaytmErrorSDKUserConfig", "initPaytmErrorSDK", "Landroid/view/View;", "getHomeBaseActivityView", "()Landroid/view/View;", "getHomeBaseActivityViewAtHome", "resetHomeBaseActivityViewAtHome", "resetHomeBaseActivityView", "getMainActivityView", "resetMainActivityView", "Lnet/one97/paytm/notification/W7Cnq5;", "getChannelIdProvider", "()Lnet/one97/paytm/notification/W7Cnq5;", "value", "setAfterHomeSettleExecuted", "(Z)V", "", "updatedKeys", "Lm0/JQAVH;", "mFirebaseRemoteConfig", "handleFbRealtimeKeyActivation", "(Ljava/util/Set;Lm0/JQAVH;)V", "syncAppManagerData$Jarvis_paytmRelease", "syncAppManagerData", "syncAppManagerDataInternal", "forceSyncAppManagerData", "isForceRefresh", "syncAppManager$Jarvis_paytmRelease", "syncAppManager", "setupFirebaseKeys$Jarvis_paytmRelease", "setupFirebaseKeys", "initCrashlytics$Jarvis_paytmRelease", "initCrashlytics", "getCurrentAppVersionNumber$Jarvis_paytmRelease", "getCurrentAppVersionNumber", "sendLaunchEventToFirebase$Jarvis_paytmRelease", "sendLaunchEventToFirebase", "initializePaytmProModeIfEnabled$Jarvis_paytmRelease", "initializePaytmProModeIfEnabled", "initEventFluxSDK$Jarvis_paytmRelease", "initEventFluxSDK", "isUpiFGInitAllowed$Jarvis_paytmRelease", "isUpiFGInitAllowed", "initAppsFlyerSdk", "", "", "getValueFromFirebaseBundle$Jarvis_paytmRelease", "()Ljava/util/Map;", "getValueFromFirebaseBundle", "getClientSecretCode", "getClientId$Jarvis_paytmRelease", "getClientId", "getAuthValue", "getHmacClientSecretCode", "getPublisherName", "kotlin.jvm.PlatformType", RkpDetection.RKP_TAG, "Ljava/lang/String;", "LAUNCH_TAG", "APP_LAUNCH", "popUpMessageShown", "Z", "getPopUpMessageShown", "setPopUpMessageShown", "popUpMessageShownonGrid", "getPopUpMessageShownonGrid", "setPopUpMessageShownonGrid", "popUpMessageShownonOrderDetail", "getPopUpMessageShownonOrderDetail", "setPopUpMessageShownonOrderDetail", "Lnet/one97/paytm/common/entity/shopping/CJRUrlUtmData;", "utmData", "Lnet/one97/paytm/common/entity/shopping/CJRUrlUtmData;", "getUtmData", "()Lnet/one97/paytm/common/entity/shopping/CJRUrlUtmData;", "setUtmData", "(Lnet/one97/paytm/common/entity/shopping/CJRUrlUtmData;)V", "Lnet/one97/paytm/common/entity/recharge/CJRFrequentOrderList;", "frequentOrderList", "Lnet/one97/paytm/common/entity/recharge/CJRFrequentOrderList;", "getFrequentOrderList", "()Lnet/one97/paytm/common/entity/recharge/CJRFrequentOrderList;", "setFrequentOrderList", "(Lnet/one97/paytm/common/entity/recharge/CJRFrequentOrderList;)V", "", "frequentOrderListLastUpdatedTime", "J", "getFrequentOrderListLastUpdatedTime", "()J", "Lnet/one97/paytm/common/entity/CJRCatalogSavedState;", "selectedCatalog", "Lnet/one97/paytm/common/entity/CJRCatalogSavedState;", "getSelectedCatalog", "()Lnet/one97/paytm/common/entity/CJRCatalogSavedState;", "setSelectedCatalog", "(Lnet/one97/paytm/common/entity/CJRCatalogSavedState;)V", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageV2;", "rechargeHomePageTabs", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageV2;", "getRechargeHomePageTabs", "()Lnet/one97/paytm/common/entity/shopping/CJRHomePageV2;", "setRechargeHomePageTabs", "(Lnet/one97/paytm/common/entity/shopping/CJRHomePageV2;)V", "LRb/GU39Hcg;", "appManager", "LRb/GU39Hcg;", "getAppManager", "()LRb/GU39Hcg;", "Lnet/one97/paytm/app/AAnYcst;", "activityLifecycleCallbacks", "Lnet/one97/paytm/app/AAnYcst;", "currentVersionCodeNumber", "I", "getCurrentVersionCodeNumber", "isFirebaseRemoteConfigLoaded", "isAppInBackgroundState", "setAppInBackgroundState", "isAppInForegroundState", "setAppInForegroundState", "isSyncDataCalled", "appSessionTime", "getAppSessionTime", "setAppSessionTime", "(J)V", "isBackgroundLaunch", "setBackgroundLaunch", "currentLaunchStateIsBackground", "getCurrentLaunchStateIsBackground", "setCurrentLaunchStateIsBackground", "isDeepLinkLaunch", "setDeepLinkLaunch", CJRJarvisApplication.LAUNCH_TYPE_ATTRIBUTE, "recordTaskInfo", "getRecordTaskInfo", "setRecordTaskInfo", "isMainActivityCreated", "setMainActivityCreated", "isHeaderReminderEnabled", "setHeaderReminderEnabled", "showCollectPopup", "isShowCollectPopup", "setShowCollectPopup", "hasAfterHomeSettleExecuted", "getHasAfterHomeSettleExecuted", "setHasAfterHomeSettleExecuted", "lastBGTime", "getLastBGTime", "setLastBGTime", "isExitFromDoublePress", "setExitFromDoublePress", "Lnet/one97/paytm/app/MY3jR;", "processLifecycleFlowProvider", "Lnet/one97/paytm/app/MY3jR;", "getProcessLifecycleFlowProvider", "()Lnet/one97/paytm/app/MY3jR;", "Lkotlinx/coroutines/QLaNltKD;", "applicationScope", "Lkotlinx/coroutines/QLaNltKD;", "Lnet/one97/paytm/app/init/Lx1jI;", "launchDetector$delegate", "Lkotlin/Lazy;", "getLaunchDetector", "()Lnet/one97/paytm/app/init/Lx1jI;", "launchDetector", "Lnet/one97/paytm/app/init/Bv3FS;", "launchTraceManager$delegate", "getLaunchTraceManager", "()Lnet/one97/paytm/app/init/Bv3FS;", "launchTraceManager", "Lnet/one97/paytm/app/init/LNd998w;", "homeViewPreInflater$delegate", "getHomeViewPreInflater", "()Lnet/one97/paytm/app/init/LNd998w;", "homeViewPreInflater", "Lnet/one97/paytm/app/init/NetworkInitializer;", "networkInitializer$delegate", "getNetworkInitializer", "()Lnet/one97/paytm/app/init/NetworkInitializer;", "networkInitializer", "Lnet/one97/paytm/app/init/MY3jR;", "analyticsInitializer$delegate", "getAnalyticsInitializer", "()Lnet/one97/paytm/app/init/MY3jR;", "analyticsInitializer", "Lnet/one97/paytm/app/init/VVpVRy;", "notificationInitializer$delegate", "getNotificationInitializer", "()Lnet/one97/paytm/app/init/VVpVRy;", "notificationInitializer", "Lnet/one97/paytm/app/init/N1vNRFSd;", "integrityInitializer$delegate", "getIntegrityInitializer", "()Lnet/one97/paytm/app/init/N1vNRFSd;", "integrityInitializer", "Lnet/one97/paytm/app/init/RFQ3AA8;", "lifecycleManager$delegate", "getLifecycleManager", "()Lnet/one97/paytm/app/init/RFQ3AA8;", "lifecycleManager", "isAppLaunching", "Companion", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@HiltAndroidApp
public class CJRJarvisApplication extends Hilt_CJRJarvisApplication implements LksRT6, com.paytm.eventflux.sdk.JQAVH {
    public static final String KEY_SSL_PINNING_CONFIG_V2;
    private static final String LAUNCH_TYPE_ATTRIBUTE = "launchType";
    private static Context context;
    private static p740yc.JQAVH jarvisHomeCommunicator;
    private static volatile cfjx7a8d.LNd998w trustedTimeClient;
    private static final Object trustedTimeClientLock;
    private Rb.GU39Hcg appManager;
    private int currentVersionCodeNumber;
    private CJRFrequentOrderList frequentOrderList;
    private boolean hasAfterHomeSettleExecuted;
    private boolean isAppInBackgroundState;
    private boolean isAppInForegroundState;
    private boolean isDeepLinkLaunch;
    private boolean isExitFromDoublePress;
    private boolean isFirebaseRemoteConfigLoaded;
    private boolean isFirstLaunch;
    private boolean isHeaderReminderEnabled;
    private boolean isMainActivityCreated;
    private boolean isSyncDataCalled;
    private long lastBGTime;
    private boolean popUpMessageShown;
    private boolean popUpMessageShownonGrid;
    private boolean popUpMessageShownonOrderDetail;
    private MY3jR processLifecycleFlowProvider;
    private CJRHomePageV2 rechargeHomePageTabs;
    private String recordTaskInfo;
    private CJRCatalogSavedState selectedCatalog;
    private CJRUrlUtmData utmData;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final String TAG = CJRJarvisApplication.class.getSimpleName();
    private final String LAUNCH_TAG = "LAUNCH_KEYS";
    private final String APP_LAUNCH = "APP_LAUNCH";
    private long frequentOrderListLastUpdatedTime = -1;
    public net.one97.paytm.app.AAnYcst activityLifecycleCallbacks = new net.one97.paytm.app.AAnYcst(this);
    private long appSessionTime = System.currentTimeMillis();
    private boolean isBackgroundLaunch = true;
    private boolean currentLaunchStateIsBackground = true;
    private String launchType = "default";
    private boolean showCollectPopup = true;
    private final QLaNltKD applicationScope = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(net.one97.paytm.utils.LNd998w.eszJ2B0a.aXYSYCVY()));

    /* JADX INFO: renamed from: launchDetector$delegate, reason: from kotlin metadata */
    private final Lazy launchDetector = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.app.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CJRJarvisApplication.launchDetector_delegate$lambda$0(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: launchTraceManager$delegate, reason: from kotlin metadata */
    private final Lazy launchTraceManager = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.app.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CJRJarvisApplication.launchTraceManager_delegate$lambda$1(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: homeViewPreInflater$delegate, reason: from kotlin metadata */
    private final Lazy homeViewPreInflater = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.app.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CJRJarvisApplication.homeViewPreInflater_delegate$lambda$2(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: networkInitializer$delegate, reason: from kotlin metadata */
    private final Lazy networkInitializer = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.app.JQAVH
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CJRJarvisApplication.networkInitializer_delegate$lambda$3(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: analyticsInitializer$delegate, reason: from kotlin metadata */
    private final Lazy analyticsInitializer = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.app.Lx1jI
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CJRJarvisApplication.analyticsInitializer_delegate$lambda$4(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: notificationInitializer$delegate, reason: from kotlin metadata */
    private final Lazy notificationInitializer = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.app.Bv3FS
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CJRJarvisApplication.notificationInitializer_delegate$lambda$5(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: integrityInitializer$delegate, reason: from kotlin metadata */
    private final Lazy integrityInitializer = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.app.VVpVRy
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CJRJarvisApplication.integrityInitializer_delegate$lambda$6(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: lifecycleManager$delegate, reason: from kotlin metadata */
    private final Lazy lifecycleManager = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.app.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CJRJarvisApplication.lifecycleManager_delegate$lambda$7(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CJRJarvisApplication.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CJRJarvisApplication.this.getIntegrityInitializer().zDWsfFRp();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CJRJarvisApplication.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String strGOqrBax = p497q7.LNd998w.gOqrBax(CJRJarvisApplication.this.getApplicationContext());
            if (TextUtils.isEmpty(strGOqrBax)) {
                strGOqrBax = "NA";
            }
            Ac.HicDZW.osx7Pl0E(strGOqrBax);
            Ac.HicDZW.ivfTYNl(CJRQRScanResultModel.KEY_DEVICE_ID, p497q7.LNd998w.yxejkub(CJRJarvisApplication.this.getApplicationContext()));
            Context applicationContext = CJRJarvisApplication.this.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            String strEszJ2B0a = net.one97.paytm.utils.N1vNRFSd.eszJ2B0a(applicationContext);
            if (strEszJ2B0a == null) {
                strEszJ2B0a = "";
            }
            Ac.HicDZW.ivfTYNl("CLISDK", strEszJ2B0a);
            if (net.one97.paytm.utils.VVpVRy.eszJ2B0a.eszJ2B0a()) {
                Ac.HicDZW.ivfTYNl("IBVersionCode", "100");
                String unused = CJRJarvisApplication.this.TAG;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.app.CJRJarvisApplication$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CJRJarvisApplication aXYSYCVY() {
            Context context = CJRJarvisApplication.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.app.CJRJarvisApplication");
            return (CJRJarvisApplication) context;
        }

        public final void dUI84(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }

        public final p740yc.JQAVH eLbhX59K() {
            p740yc.JQAVH jqavh = CJRJarvisApplication.jarvisHomeCommunicator;
            if (jqavh != null) {
                return jqavh;
            }
            throw new IllegalArgumentException("JarvisHomeCommunicator not yet created");
        }

        public final void eszJ2B0a() {
            CJRJarvisApplication.jarvisHomeCommunicator = new p740yc.JQAVH();
        }

        public final boolean ivfTYNl() {
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            return boolAkPTh9t.booleanValue();
        }

        public final void oZ7qYn(Context mContext) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            CJRJarvisApplication.context = mContext;
        }

        public final boolean osx7Pl0E() {
            Context context = CJRJarvisApplication.context;
            if (context == null) {
                throw new IllegalArgumentException("context must be set");
            }
            Boolean boolAjI4U = p497q7.LNd998w.ajI4U(context);
            Intrinsics.checkNotNullExpressionValue(boolAjI4U, "isUltraModeEnabled(...)");
            return boolAjI4U.booleanValue();
        }

        public final void rjljd6i(cfjx7a8d.LNd998w lNd998w) {
            synchronized (CJRJarvisApplication.trustedTimeClientLock) {
                CJRJarvisApplication.trustedTimeClient = lNd998w;
                Unit unit = Unit.INSTANCE;
            }
        }

        public final cfjx7a8d.LNd998w zDWsfFRp() {
            return CJRJarvisApplication.trustedTimeClient;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ long $defaultFetchIntervalSeconds;
        final /* synthetic */ p369m0.JQAVH $mFirebaseRemoteConfig;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(long j10, p369m0.JQAVH jqavh, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$defaultFetchIntervalSeconds = j10;
            this.$mFirebaseRemoteConfig = jqavh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CJRJarvisApplication.this.new N1vNRFSd(this.$defaultFetchIntervalSeconds, this.$mFirebaseRemoteConfig, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            long jRtsRj = CPitRVD.eszJ2B0a.eszJ2B0a(CJRJarvisApplication.this).rtsRj("firebaseMinimumFetchIntervalInSeconds", this.$defaultFetchIntervalSeconds, false);
            if (jRtsRj != this.$defaultFetchIntervalSeconds) {
                p369m0.VI3TfJlk vI3TfJlkELbhX59K = new m0.VI3TfJlk.AAnYcst().ivfTYNl(jRtsRj).eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(vI3TfJlkELbhX59K, "build(...)");
                this.$mFirebaseRemoteConfig.rtsRj(vI3TfJlkELbhX59K);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OAuthDataProviderImpl.INSTANCE.eszJ2B0a();
            p105dc.MY3jR.eszJ2B0a.eszJ2B0a();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        int label;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CJRJarvisApplication.this.new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (CJRJarvisApplication.INSTANCE.osx7Pl0E()) {
                net.one97.paytm.wallet.newdesign.fastscan.ultra.MY3jR.fdmP9GD.aXYSYCVY(CJRJarvisApplication.this);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CJRJarvisApplication.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CJRJarvisApplication.this.initAppsFlyerSdk();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        try {
            System.loadLibrary(p497q7.SFMiYa.URL_TYPE_MAIN);
        } catch (UnsatisfiedLinkError unused) {
        }
        trustedTimeClientLock = new Object();
        KEY_SSL_PINNING_CONFIG_V2 = "sslPinningConfigV2";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final net.one97.paytm.app.init.MY3jR analyticsInitializer_delegate$lambda$4(CJRJarvisApplication cJRJarvisApplication) {
        return new net.one97.paytm.app.init.MY3jR(cJRJarvisApplication, cJRJarvisApplication.applicationScope);
    }

    @JvmStatic
    public static final void createJarvisHomeCommunicator() {
        INSTANCE.eszJ2B0a();
    }

    @JvmStatic
    public static final CJRJarvisApplication getAppContext() {
        return INSTANCE.aXYSYCVY();
    }

    @JvmStatic
    public static final p740yc.JQAVH getHomeCommunicator() {
        return INSTANCE.eLbhX59K();
    }

    private final net.one97.paytm.app.init.LNd998w getHomeViewPreInflater() {
        return (net.one97.paytm.app.init.LNd998w) this.homeViewPreInflater.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final net.one97.paytm.app.init.N1vNRFSd getIntegrityInitializer() {
        return (net.one97.paytm.app.init.N1vNRFSd) this.integrityInitializer.getValue();
    }

    private final net.one97.paytm.app.init.Lx1jI getLaunchDetector() {
        return (net.one97.paytm.app.init.Lx1jI) this.launchDetector.getValue();
    }

    private final net.one97.paytm.app.init.RFQ3AA8 getLifecycleManager() {
        return (net.one97.paytm.app.init.RFQ3AA8) this.lifecycleManager.getValue();
    }

    private final NetworkInitializer getNetworkInitializer() {
        return (NetworkInitializer) this.networkInitializer.getValue();
    }

    private final net.one97.paytm.app.init.VVpVRy getNotificationInitializer() {
        return (net.one97.paytm.app.init.VVpVRy) this.notificationInitializer.getValue();
    }

    @JvmStatic
    public static final cfjx7a8d.LNd998w getTrustedTimeClient() {
        return INSTANCE.zDWsfFRp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final net.one97.paytm.app.init.LNd998w homeViewPreInflater_delegate$lambda$2(CJRJarvisApplication cJRJarvisApplication) {
        return new net.one97.paytm.app.init.LNd998w(cJRJarvisApplication, cJRJarvisApplication.applicationScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializeModules$lambda$12(CJRJarvisApplication cJRJarvisApplication, p369m0.JQAVH jqavh) {
        p480pl.MY3jR.rJCQt16("App manager invoke called");
        cJRJarvisApplication.isFirebaseRemoteConfigLoaded = true;
        cJRJarvisApplication.syncAppManagerData$Jarvis_paytmRelease();
        aedbszp.MY3jR.aXYSYCVY(cJRJarvisApplication).zDWsfFRp(new Intent(p497q7.SFMiYa.SEND_REMOTE_CONFIG_LOADED_MESSAGE));
        PaytmDebugDeeplinkHandler.eszJ2B0a.eTQUrp(cJRJarvisApplication, jqavh.yxejkub("deeplinkInvokeConfig"), PaytmDebugDeeplinkHandler.MY3jR.REMOTE_CONFIG);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializeModules$lambda$13(CJRJarvisApplication cJRJarvisApplication, p369m0.JQAVH jqavh, Set updatedKeys) {
        Intrinsics.checkNotNullParameter(updatedKeys, "updatedKeys");
        cJRJarvisApplication.handleFbRealtimeKeyActivation(updatedKeys, jqavh);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final net.one97.paytm.app.init.N1vNRFSd integrityInitializer_delegate$lambda$6(CJRJarvisApplication cJRJarvisApplication) {
        return new net.one97.paytm.app.init.N1vNRFSd(cJRJarvisApplication, cJRJarvisApplication.applicationScope);
    }

    @JvmStatic
    public static final boolean isPaytmDarkModeEnabled() {
        return INSTANCE.ivfTYNl();
    }

    @JvmStatic
    public static final boolean isPaytmProModeEnabled() {
        return INSTANCE.osx7Pl0E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final net.one97.paytm.app.init.Lx1jI launchDetector_delegate$lambda$0(CJRJarvisApplication cJRJarvisApplication) {
        return new net.one97.paytm.app.init.Lx1jI(cJRJarvisApplication);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final net.one97.paytm.app.init.Bv3FS launchTraceManager_delegate$lambda$1(CJRJarvisApplication cJRJarvisApplication) {
        return new net.one97.paytm.app.init.Bv3FS(cJRJarvisApplication, cJRJarvisApplication.applicationScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final net.one97.paytm.app.init.RFQ3AA8 lifecycleManager_delegate$lambda$7(CJRJarvisApplication cJRJarvisApplication) {
        return new net.one97.paytm.app.init.RFQ3AA8(cJRJarvisApplication, cJRJarvisApplication.applicationScope);
    }

    @JvmStatic
    public static final void logMsg(String str) {
        INSTANCE.dUI84(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkInitializer networkInitializer_delegate$lambda$3(CJRJarvisApplication cJRJarvisApplication) {
        return new NetworkInitializer(cJRJarvisApplication, cJRJarvisApplication.applicationScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final net.one97.paytm.app.init.VVpVRy notificationInitializer_delegate$lambda$5(CJRJarvisApplication cJRJarvisApplication) {
        return new net.one97.paytm.app.init.VVpVRy(cJRJarvisApplication);
    }

    @JvmStatic
    public static final void setTrustedTimeClient(cfjx7a8d.LNd998w lNd998w) {
        INSTANCE.rjljd6i(lNd998w);
    }

    public final void appLaunchFinished(String flowName) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        getLaunchTraceManager().eLbhX59K(flowName, this.launchType);
    }

    public final native String appName();

    public final native String appPackageName();

    @Override // androidx.multidex.MultiDexApplication, android.content.ContextWrapper
    public void attachBaseContext(Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        super.attachBaseContext(base);
        INSTANCE.oZ7qYn(this);
        FtRxP0tp.zDWsfFRp("androidapp", getClientId$Jarvis_paytmRelease(), getClientSecretCode(), getAuthValue(), getHmacClientSecretCode(), "1", "1", "paytmmp", "paytm", false, "AIzaSyCEw5KNUhpVC9PhNzwI0TKIvOUL8M_RGR8");
        FtRxP0tp.zPJpxWz(this);
        if (StringsKt.equals("release", "qabuild", true)) {
            FtRxP0tp.eszJ2B0a(true);
        }
        Context context2 = context;
        if (context2 == null) {
            throw new IllegalArgumentException("context must be set");
        }
        CPitRVD.eszJ2B0a.eszJ2B0a(context2);
        if (p480pl.MY3jR.oZ7qYn()) {
            FtRxP0tp.qLLw0g(true);
            FtRxP0tp.q1ORKN(true);
        }
        if (!net.one97.paytm.utils.SFMiYa.eszJ2B0a.aXYSYCVY()) {
            ssvz6b3.MY3jR.eszJ2B0a(context2);
        }
        getLaunchDetector().eszJ2B0a();
        if (this.isBackgroundLaunch) {
            return;
        }
        new net.one97.paytm.homepage.utils.LNd998w().zDWsfFRp();
        getHomeViewPreInflater().zPJpxWz();
    }

    public final void cancelAppLaunchAppReadyTrace() {
        getLaunchTraceManager().zDWsfFRp();
    }

    public final void cancelFirebaseTracesBeyondLimit() {
        getLaunchTraceManager().ivfTYNl(this.launchType);
    }

    public final native int channelId();

    public final native String channelLicenseKey();

    public final native int clientId();

    public final void executeOnMainThread$Jarvis_paytmRelease() {
        Ai.MY3jR mY3jR = Ai.MY3jR.APPLICATION_ON_CREATE;
        getAnalyticsInitializer().osx7Pl0E();
        NetworkApiUtils.initCache();
        NetworkDispatcher.initResponseDispatcher();
        PaytmSDK.init("10.86.13", this);
        PaymentsLimitImpl.init();
        p497q7.LNd998w.u4hrVG5i(GTMLoader.pGHyP().d3penA());
        p497q7.LNd998w.nZaGFW(GTMLoader.pGHyP().bbHLTg0());
        getAnalyticsInitializer().ivfTYNl();
        getNotificationInitializer().eLbhX59K();
        initEventFluxSDK$Jarvis_paytmRelease();
        QLaNltKD qLaNltKD = this.applicationScope;
        net.one97.paytm.utils.LNd998w lNd998w = net.one97.paytm.utils.LNd998w.eszJ2B0a;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, lNd998w.eszJ2B0a(), null, new AAnYcst(null), 2, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.applicationScope, lNd998w.aXYSYCVY(), null, new RFQ3AA8(null), 2, null);
        net.one97.paytm.app.init.XbU7b.eszJ2B0a.aXYSYCVY(this, this.isBackgroundLaunch, this.applicationScope);
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.yxejkub(this, CollectionsKt.listOf((Object[]) new EventType[]{EventType.APP_IN_FOREGROUND, EventType.APP_IN_BACKGROUND}));
    }

    public final void forceSyncAppManagerData() {
        p480pl.MY3jR.rJCQt16("App manager forceSyncAppManagerData called");
        syncAppManager$Jarvis_paytmRelease(true);
    }

    public final net.one97.paytm.app.init.MY3jR getAnalyticsInitializer() {
        return (net.one97.paytm.app.init.MY3jR) this.analyticsInitializer.getValue();
    }

    public final Rb.GU39Hcg getAppManager() {
        Rb.GU39Hcg gU39Hcg = this.appManager;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appManager");
        return null;
    }

    public final long getAppSessionTime() {
        return this.appSessionTime;
    }

    public final String getAuthValue() {
        if (!net.one97.paytm.utils.VVpVRy.eszJ2B0a.eszJ2B0a()) {
            return "Basic bWFya2V0LWFwcDo5YTA3MTc2Mi1hNDk5LTRiZDktOTE0YS00MzYxZTdjM2Y0YmM=";
        }
        String strEszJ2B0a = p480pl.MY3jR.eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "getAuthorizationValue(...)");
        return strEszJ2B0a;
    }

    public final net.one97.paytm.notification.W7Cnq5 getChannelIdProvider() {
        return getNotificationInitializer().aXYSYCVY();
    }

    public final String getClientId$Jarvis_paytmRelease() {
        if (!net.one97.paytm.utils.VVpVRy.eszJ2B0a.eszJ2B0a()) {
            return BuildConfig.CLIENT_ID;
        }
        String strZDWsfFRp = p480pl.MY3jR.zDWsfFRp();
        Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "getClientId(...)");
        return strZDWsfFRp;
    }

    public final String getClientSecretCode() {
        return p480pl.MY3jR.mTWLV() ? "VVR" : "9a071762-a499-4bd9-914a-4361e7c3f4bc";
    }

    public final int getCurrentAppVersionNumber$Jarvis_paytmRelease() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
        } catch (Exception e10) {
            e10.getMessage();
            return -1;
        }
    }

    public final boolean getCurrentLaunchStateIsBackground() {
        return this.currentLaunchStateIsBackground;
    }

    public final int getCurrentVersionCodeNumber() {
        return this.currentVersionCodeNumber;
    }

    public final CJRFrequentOrderList getFrequentOrderList() {
        return this.frequentOrderList;
    }

    public final long getFrequentOrderListLastUpdatedTime() {
        return this.frequentOrderListLastUpdatedTime;
    }

    public final boolean getHasAfterHomeSettleExecuted() {
        return this.hasAfterHomeSettleExecuted;
    }

    public final String getHmacClientSecretCode() {
        return p480pl.MY3jR.mTWLV() ? "VVR" : "690mw4l105f61a99844c20ui56ni3s78d";
    }

    public final View getHomeBaseActivityView() {
        return getHomeViewPreInflater().ivfTYNl();
    }

    public final View getHomeBaseActivityViewAtHome() {
        return getHomeViewPreInflater().osx7Pl0E();
    }

    public final long getLastBGTime() {
        return this.lastBGTime;
    }

    public final net.one97.paytm.app.init.Bv3FS getLaunchTraceManager() {
        return (net.one97.paytm.app.init.Bv3FS) this.launchTraceManager.getValue();
    }

    public final View getMainActivityView() {
        return getHomeViewPreInflater().oZ7qYn();
    }

    public final boolean getPopUpMessageShown() {
        return this.popUpMessageShown;
    }

    public final boolean getPopUpMessageShownonGrid() {
        return this.popUpMessageShownonGrid;
    }

    public final boolean getPopUpMessageShownonOrderDetail() {
        return this.popUpMessageShownonOrderDetail;
    }

    public final MY3jR getProcessLifecycleFlowProvider() {
        return this.processLifecycleFlowProvider;
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return "JARVIS";
    }

    public final CJRHomePageV2 getRechargeHomePageTabs() {
        return this.rechargeHomePageTabs;
    }

    public final String getRecordTaskInfo() {
        return this.recordTaskInfo;
    }

    public final CJRCatalogSavedState getSelectedCatalog() {
        return this.selectedCatalog;
    }

    public final CJRUrlUtmData getUtmData() {
        return this.utmData;
    }

    public final Map<String, Object> getValueFromFirebaseBundle$Jarvis_paytmRelease() {
        return net.one97.paytm.utils.VVpVRy.eszJ2B0a.eszJ2B0a() ? MapsKt.toMutableMap(p382md.AAnYcst.eszJ2B0a.eLbhX59K()) : MapsKt.toMutableMap(p382md.LNd998w.eszJ2B0a.eLbhX59K());
    }

    public final void handleAppLaunchInBackground() {
        getLaunchTraceManager().osx7Pl0E();
    }

    public final void handleFbRealtimeKeyActivation(Set<String> updatedKeys, p369m0.JQAVH mFirebaseRemoteConfig) {
        Intrinsics.checkNotNullParameter(updatedKeys, "updatedKeys");
        Intrinsics.checkNotNullParameter(mFirebaseRemoteConfig, "mFirebaseRemoteConfig");
        Objects.toString(updatedKeys);
        if (updatedKeys.contains("deeplinkInvokeConfig")) {
            PaytmDebugDeeplinkHandler.eszJ2B0a.eTQUrp(this, mFirebaseRemoteConfig.yxejkub("deeplinkInvokeConfig"), PaytmDebugDeeplinkHandler.MY3jR.FB_REALTIME);
        }
        String str = KEY_SSL_PINNING_CONFIG_V2;
        if (updatedKeys.contains(str)) {
            NetworkModule.updateSSLPinsRuntime(GTMLoader.pGHyP().mO2eijT(str));
        }
    }

    public final void initAppsFlyerSdk() {
        try {
            AliKj1I aliKj1I = AliKj1I.eszJ2B0a;
            aliKj1I.mK94T(this);
            aliKj1I.oyaOvpOs(this, this.isBackgroundLaunch);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void initCrashlytics$Jarvis_paytmRelease() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.applicationScope, net.one97.paytm.utils.LNd998w.eszJ2B0a.eszJ2B0a(), null, new LNd998w(null), 2, null);
    }

    public final void initEventFluxSDK$Jarvis_paytmRelease() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.qLLw0g(net.one97.paytm.eventflux.MY3jR.eszJ2B0a, new EventFluxLoggerImpl(GTMLoader.pGHyP().j7Fl83() || EventFluxLoggerImpl.aXYSYCVY.eszJ2B0a(GTMLoader.pGHyP().jNLC3lHE())));
    }

    public final void initForegroundRequiredLibrary() {
        getIntegrityInitializer().eLbhX59K();
    }

    public final void initPaytmErrorSDK() {
        getAnalyticsInitializer().osx7Pl0E();
    }

    public final void initializeModules$Jarvis_paytmRelease() {
        String processName;
        Context context2 = context;
        if (context2 == null) {
            throw new IllegalArgumentException("context must be set");
        }
        Ai.MY3jR mY3jR = Ai.MY3jR.APPLICATION_ON_CREATE;
        this.processLifecycleFlowProvider = new MY3jR();
        getLifecycleManager().dUI84(this.processLifecycleFlowProvider);
        this.isFirstLaunch = true;
        Companion companion = INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        companion.oZ7qYn(applicationContext);
        initCrashlytics$Jarvis_paytmRelease();
        this.currentVersionCodeNumber = getCurrentAppVersionNumber$Jarvis_paytmRelease();
        net.one97.paytm.base.JQAVH jqavh = new net.one97.paytm.base.JQAVH();
        Jgaqro.eszJ2B0a.aXYSYCVY(jqavh);
        jqavh.eTQUrp(this.isBackgroundLaunch);
        NetworkModule.init(context2, getHmacClientSecretCode(), "1", "1", new NetworkModuleErrorHandler(), new net.one97.paytm.network.VVpVRy(), false);
        net.one97.paytm.bank.network.MY3jR.eszJ2B0a.eszJ2B0a();
        final p369m0.JQAVH jqavhQ1ORKN = p369m0.JQAVH.q1ORKN();
        Intrinsics.checkNotNullExpressionValue(jqavhQ1ORKN, "getInstance(...)");
        p369m0.VI3TfJlk vI3TfJlkELbhX59K = new m0.VI3TfJlk.AAnYcst().ivfTYNl(3600L).eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(vI3TfJlkELbhX59K, "build(...)");
        jqavhQ1ORKN.rtsRj(vI3TfJlkELbhX59K);
        QLaNltKD qLaNltKD = this.applicationScope;
        net.one97.paytm.utils.LNd998w lNd998w = net.one97.paytm.utils.LNd998w.eszJ2B0a;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, lNd998w.eszJ2B0a(), null, new N1vNRFSd(3600L, jqavhQ1ORKN, null), 2, null);
        this.appManager = new Rb.GU39Hcg(this, jqavhQ1ORKN, getValueFromFirebaseBundle$Jarvis_paytmRelease(), new Function0() { // from class: net.one97.paytm.app.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CJRJarvisApplication.initializeModules$lambda$12(this.njNibPNp, jqavhQ1ORKN);
            }
        }, new Function1() { // from class: net.one97.paytm.app.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CJRJarvisApplication.initializeModules$lambda$13(this.njNibPNp, jqavhQ1ORKN, (Set) obj);
            }
        }, "androidapp");
        p563se.W7Cnq5.aXYSYCVY();
        Ai.MY3jR mY3jR2 = Ai.MY3jR.APPLICATION_ON_CREATE;
        getAppManager().fk0tr();
        GAJbYy.eszJ2B0a.uTIfLNK0(this);
        Kb.AAnYcst.eszJ2B0a();
        Jg4Z0Io9.eszJ2B0a.cn2fu();
        companion.eszJ2B0a();
        CpUzy.eszJ2B0a.ivfTYNl();
        getNetworkInitializer().ivfTYNl();
        net.one97.paytm.bank.appmanager.MY3jR.eszJ2B0a.zDWsfFRp();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.applicationScope, lNd998w.eszJ2B0a(), null, new XbU7b(null), 2, null);
        executeOnMainThread$Jarvis_paytmRelease();
        Bi.LNd998w.eszJ2B0a.eszJ2B0a(companion.aXYSYCVY());
        sendLaunchEventToFirebase$Jarvis_paytmRelease();
        if (net.one97.paytm.utils.SFMiYa.eszJ2B0a.eszJ2B0a() && (processName = Application.getProcessName()) != null && !Intrinsics.areEqual("net.one97.paytm", processName)) {
            WebView.setDataDirectorySuffix(processName);
        }
        p585t5.RFQ3AA8.eszJ2B0a.oyaOvpOs(FjjWA4N.eszJ2B0a);
        p222h7.MY3jR.eszJ2B0a.zDWsfFRp(false, MkXy0K3.eszJ2B0a, new B7jyquGm());
        p648v7.XbU7b.eszJ2B0a.aXYSYCVY(AjKBk.eszJ2B0a);
        PaytmLibraryGlideModule.Companion mY3jR3 = PaytmLibraryGlideModule.INSTANCE;
        mY3jR3.zPJpxWz(GTMLoader.pGHyP().xtQACAHT());
        mY3jR3.rjljd6i(GTMLoader.pGHyP().mK94T(SFGTMConstants.ENABLE_IM_QR, false));
        mY3jR3.qLLw0g(GTMLoader.pGHyP().pIeOLUO0("imQueryParam", 0));
        mY3jR3.oZ7qYn(GTMLoader.pGHyP().mK94T("enImgLog", false));
        getNetworkInitializer().zDWsfFRp();
        initializePaytmProModeIfEnabled$Jarvis_paytmRelease();
    }

    public final void initializePaytmProModeIfEnabled$Jarvis_paytmRelease() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.applicationScope, net.one97.paytm.utils.LNd998w.eszJ2B0a.eszJ2B0a(), null, new W7Cnq5(null), 2, null);
    }

    /* JADX INFO: renamed from: isAppInBackgroundState, reason: from getter */
    public final boolean getIsAppInBackgroundState() {
        return this.isAppInBackgroundState;
    }

    /* JADX INFO: renamed from: isAppInForegroundState, reason: from getter */
    public final boolean getIsAppInForegroundState() {
        return this.isAppInForegroundState;
    }

    public final boolean isAppLaunching() {
        Vb.AAnYcst aAnYcstOsx7Pl0E;
        return this.appManager == null || ((aAnYcstOsx7Pl0E = getAppManager().osx7Pl0E()) != null && aAnYcstOsx7Pl0E.yxejkub());
    }

    public final boolean isAppManagerInitialized() {
        return this.appManager != null;
    }

    /* JADX INFO: renamed from: isBackgroundLaunch, reason: from getter */
    public final boolean getIsBackgroundLaunch() {
        return this.isBackgroundLaunch;
    }

    /* JADX INFO: renamed from: isDeepLinkLaunch, reason: from getter */
    public final boolean getIsDeepLinkLaunch() {
        return this.isDeepLinkLaunch;
    }

    /* JADX INFO: renamed from: isExitFromDoublePress, reason: from getter */
    public final boolean getIsExitFromDoublePress() {
        return this.isExitFromDoublePress;
    }

    /* JADX INFO: renamed from: isFirebaseRemoteConfigLoaded, reason: from getter */
    public final boolean getIsFirebaseRemoteConfigLoaded() {
        return this.isFirebaseRemoteConfigLoaded;
    }

    /* JADX INFO: renamed from: isFirstLaunch, reason: from getter */
    public final boolean getIsFirstLaunch() {
        return this.isFirstLaunch;
    }

    /* JADX INFO: renamed from: isHeaderReminderEnabled, reason: from getter */
    public final boolean getIsHeaderReminderEnabled() {
        return this.isHeaderReminderEnabled;
    }

    /* JADX INFO: renamed from: isMainActivityCreated, reason: from getter */
    public final boolean getIsMainActivityCreated() {
        return this.isMainActivityCreated;
    }

    /* JADX INFO: renamed from: isShowCollectPopup, reason: from getter */
    public final boolean getShowCollectPopup() {
        return this.showCollectPopup;
    }

    public final boolean isUpiFGInitAllowed$Jarvis_paytmRelease() {
        return GTMLoader.pGHyP().mK94T("upi_fg_launch", false);
    }

    public final void onAppForground() {
        getLifecycleManager().oZ7qYn();
    }

    public final void onAppStop() {
        getLifecycleManager().rjljd6i();
    }

    @Override // net.one97.paytm.app.Hilt_CJRJarvisApplication, android.app.Application
    public void onCreate() {
        Ai.MY3jR mY3jR = Ai.MY3jR.APPLICATION_ON_CREATE;
        Bi.LNd998w lNd998w = Bi.LNd998w.eszJ2B0a;
        lNd998w.uYRSwDm(System.currentTimeMillis());
        Context context2 = context;
        if (context2 == null) {
            throw new IllegalArgumentException("context must be set before onCreate");
        }
        CJRVolley.getTimeDiffFromStart();
        CJRVolley.getTimeDiffFromStart();
        this.isFirebaseRemoteConfigLoaded = false;
        p183g.W7Cnq5.oyaOvpOs(this);
        Ac.HicDZW.eszJ2B0a();
        D7.RFQ3AA8 rfq3aa8OZ7qYn = getLaunchTraceManager().oZ7qYn(this.isBackgroundLaunch);
        super.onCreate();
        initializeModules$Jarvis_paytmRelease();
        if (!this.isBackgroundLaunch) {
            Jg4Z0Io9.eszJ2B0a.jdF33N().eszJ2B0a(new net.one97.paytm.homepage.helper.RFQ3AA8(net.one97.paytm.homepage.helper.LNd998w.INITIATE_HOME_NETWORK_TRACE, new Object[0]));
        }
        D7.N1vNRFSd.eszJ2B0a.aXYSYCVY(new Wd.MY3jR());
        setupFirebaseKeys$Jarvis_paytmRelease();
        getLaunchDetector().aXYSYCVY();
        if (this.isDeepLinkLaunch) {
            this.launchType = "deeplink";
        } else if (this.isBackgroundLaunch) {
            this.launchType = "background";
        }
        if (!this.isBackgroundLaunch) {
            getLaunchTraceManager().qLLw0g(rfq3aa8OZ7qYn, this.launchType);
        }
        if (!this.isBackgroundLaunch) {
            Jg4Z0Io9.eszJ2B0a.jdF33N().eszJ2B0a(new net.one97.paytm.homepage.helper.RFQ3AA8(net.one97.paytm.homepage.helper.LNd998w.ADD_ATTRIBUTE_NETWORK_TRACE, LAUNCH_TYPE_ATTRIBUTE, this.launchType));
        }
        CJRVolley.getTimeDiffFromStart();
        if (this.isBackgroundLaunch) {
            lNd998w.qLLw0g(INSTANCE.aXYSYCVY(), "applaunchbg", System.currentTimeMillis() - lNd998w.eLbhX59K(), 0L, false);
        }
        net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.myMyVU(this);
        if (this.isBackgroundLaunch) {
            return;
        }
        net.one97.paytm.dynamicSplash.VVpVRy.eszJ2B0a.hOK23P5(context2, true);
    }

    public final native String password();

    public final native int pchannelId();

    public final native String pchannelLicenseKey();

    public final native int pclientId();

    public final native String ppassword();

    public final void putAppLaunchPreRenderTraceAttributeAndStop(String flowName) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        getLaunchTraceManager().dUI84(flowName);
    }

    public final void resetHomeBaseActivityView() {
        getHomeViewPreInflater().qLLw0g();
    }

    public final void resetHomeBaseActivityViewAtHome() {
        getHomeViewPreInflater().q1ORKN();
    }

    public final void resetIsFirstLaunch() {
        this.isFirstLaunch = false;
    }

    public final void resetLastBGTIme(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        INSTANCE.dUI84("Resetting BG Time due to =" + reason);
        this.lastBGTime = 0L;
    }

    public final void resetMainActivityView() {
        getHomeViewPreInflater().uTIfLNK0();
    }

    public final void sendLaunchEventToFirebase$Jarvis_paytmRelease() {
        String str;
        Context context2 = context;
        if (context2 == null) {
            throw new IllegalArgumentException("context must be set");
        }
        if (this.isBackgroundLaunch) {
            str = this.APP_LAUNCH + "_BG";
        } else {
            str = this.APP_LAUNCH;
        }
        Ac.HicDZW.ivfTYNl(LAUNCH_TYPE_ATTRIBUTE, str);
        Ac.Bv3FS.eszJ2B0a.dUI84(context2, str, null, "release");
    }

    public final void setAfterHomeSettleExecuted(boolean value) {
        this.hasAfterHomeSettleExecuted = value;
    }

    public final void setAppInBackgroundState(boolean z10) {
        this.isAppInBackgroundState = z10;
    }

    public final void setAppInForegroundState(boolean z10) {
        this.isAppInForegroundState = z10;
    }

    public final void setAppSessionTime(long j10) {
        this.appSessionTime = j10;
    }

    public final void setBackgroundLaunch(boolean z10) {
        this.isBackgroundLaunch = z10;
    }

    public final void setCurrentLaunchStateIsBackground(boolean z10) {
        this.currentLaunchStateIsBackground = z10;
    }

    public final void setDeepLinkLaunch(boolean z10) {
        this.isDeepLinkLaunch = z10;
    }

    public final void setExitFromDoublePress(boolean z10) {
        this.isExitFromDoublePress = z10;
    }

    public final void setFrequentOrderList(CJRFrequentOrderList cJRFrequentOrderList) {
        this.frequentOrderList = cJRFrequentOrderList;
        this.frequentOrderListLastUpdatedTime = System.currentTimeMillis();
    }

    public final void setHasAfterHomeSettleExecuted(boolean z10) {
        this.hasAfterHomeSettleExecuted = z10;
    }

    public final void setHeaderReminderEnabled(boolean z10) {
        this.isHeaderReminderEnabled = z10;
    }

    public final void setLastBGTime(long j10) {
        this.lastBGTime = j10;
    }

    public final void setMainActivityCreated(boolean z10) {
        this.isMainActivityCreated = z10;
        if (z10) {
            return;
        }
        resetLastBGTIme("Main Activity Destroyed");
    }

    public final void setPopUpMessageShown(boolean z10) {
        this.popUpMessageShown = z10;
    }

    public final void setPopUpMessageShownonGrid(boolean z10) {
        this.popUpMessageShownonGrid = z10;
    }

    public final void setPopUpMessageShownonOrderDetail(boolean z10) {
        this.popUpMessageShownonOrderDetail = z10;
    }

    public final void setRechargeHomePageTabs(CJRHomePageV2 cJRHomePageV2) {
        this.rechargeHomePageTabs = cJRHomePageV2;
    }

    public final void setRecordTaskInfo(String str) {
        this.recordTaskInfo = str;
    }

    public final void setSelectedCatalog(CJRCatalogSavedState cJRCatalogSavedState) {
        this.selectedCatalog = cJRCatalogSavedState;
    }

    public final void setShowCollectPopup(boolean z10) {
        this.showCollectPopup = z10;
    }

    public final void setUtmData(CJRUrlUtmData cJRUrlUtmData) {
        this.utmData = cJRUrlUtmData;
    }

    public final void setupFirebaseKeys$Jarvis_paytmRelease() {
        if (StringsKt.equals("release", "qabuild", true) || StringsKt.equals("release", "debug", true)) {
            S9Hj6Bxi.aXYSYCVY.eszJ2B0a(this);
            UvR31Td.oyaOvpOs("branch_name", getString(R.string.gitBranch));
            Toast.makeText(this, "Build Type:" + p480pl.MY3jR.dUI84() + " | Branch:" + getString(R.string.gitBranch), 0).show();
        }
        if (p480pl.MY3jR.zPJpxWz()) {
            return;
        }
        UvR31Td.oyaOvpOs("flavour", "release");
    }

    public final boolean shouldUploadEvents() {
        Context context2 = context;
        if (context2 == null) {
            throw new IllegalArgumentException("context must be set");
        }
        if (p497q7.Lx1jI.ywA25jds(context2) && !this.isBackgroundLaunch) {
            return this.hasAfterHomeSettleExecuted;
        }
        return true;
    }

    public final void stopAppInitToActivityInitTrace() {
        getLaunchTraceManager().rjljd6i();
    }

    public final void stopAppLaunchAppReadyTrace() {
        getLaunchTraceManager().zPJpxWz(this.launchType);
    }

    public final void syncAppManagerData$Jarvis_paytmRelease() {
        if (this.appManager == null || this.isSyncDataCalled) {
            p480pl.MY3jR.rJCQt16("App manager syncAppManagerData called  else");
        } else {
            syncAppManager$Jarvis_paytmRelease(false);
            p480pl.MY3jR.rJCQt16("App manager syncAppManagerData called inside if");
        }
    }

    public final void syncAppManagerDataInternal() {
        syncAppManagerData$Jarvis_paytmRelease();
    }

    public final void updateIsAppLaunching() {
        getLaunchTraceManager().q1ORKN();
    }

    public final void updatePaytmAnalyticsSDKUserConfig() {
        getAnalyticsInitializer().dUI84();
    }

    public final void updatePaytmErrorSDKUserConfig() {
        getAnalyticsInitializer().oZ7qYn();
    }

    public final void updatePaytmNotificationSDKUserConfig() {
        getNotificationInitializer().zDWsfFRp();
    }

    public final void syncAppManager$Jarvis_paytmRelease(boolean isForceRefresh) {
        long jR5PETn = GTMLoader.pGHyP().r5PETn(COsHXoE.LvzKqiNqLbUdBnW, BonusExtensionDefaults.MILLIS_PER_HOUR);
        long jR5PETn2 = GTMLoader.pGHyP().r5PETn("app_manager_raw_data_version", 0L);
        long jR5PETn3 = GTMLoader.pGHyP().r5PETn("appmanager_delta", 200L);
        getAppManager().myMyVU(this, isForceRefresh, jR5PETn, jR5PETn2, GTMLoader.pGHyP().r5PETn("appmanager_page_size", 200L), jR5PETn3);
        this.isSyncDataCalled = true;
    }
}
