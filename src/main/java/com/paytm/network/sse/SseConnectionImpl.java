package com.paytm.network.sse;

import android.content.Context;
import com.paytm.network.NetworkModuleProvider;
import com.paytm.network.utils.CJRAppUtility;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytm.network.utils.CommonRequestUtils;
import com.paytm.network.utils.CorrelationIdUtils;
import com.paytm.network.utils.NetworkHeaderUtils;
import com.paytm.network.utils.NetworkModule;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.network.utils.UrlUtil;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.UnknownHostException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\b\u0007*\u0002\u009a\u0001\b\u0000\u0018\u0000 \u009d\u00012\u00020\u0001:\u0006\u009e\u0001\u009f\u0001\u009d\u0001B«\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\r\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\r\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\r\u0012 \b\u0002\u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00040\u0013\u0012\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00150\u0013\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\r\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\r\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J%\u0010-\u001a\u00020$2\u0006\u0010*\u001a\u00020'2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020+H\u0002¢\u0006\u0004\b-\u0010.J!\u00103\u001a\u00020\t2\u0006\u00100\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020$2\u0006\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u00107J)\u0010:\u001a\u00020$2\u0006\u00108\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u00062\b\u00109\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020$H\u0002¢\u0006\u0004\b<\u0010&J!\u0010>\u001a\u00020$2\u0006\u00100\u001a\u00020/2\b\u0010=\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020$H\u0002¢\u0006\u0004\b@\u0010&JE\u0010C\u001a\u00020$2\u0006\u00108\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\u001e2\b\u00109\u001a\u0004\u0018\u00010\u00022\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004H\u0002¢\u0006\u0004\bC\u0010DJ!\u0010F\u001a\u00020$2\u0006\u00100\u001a\u00020/2\b\u0010E\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\bF\u0010?J\u000f\u0010G\u001a\u00020$H\u0002¢\u0006\u0004\bG\u0010&J\u000f\u0010H\u001a\u00020$H\u0002¢\u0006\u0004\bH\u0010&J\u000f\u0010I\u001a\u00020$H\u0002¢\u0006\u0004\bI\u0010&J\u000f\u0010J\u001a\u00020$H\u0002¢\u0006\u0004\bJ\u0010&J\u000f\u0010K\u001a\u00020$H\u0002¢\u0006\u0004\bK\u0010&J&\u0010N\u001a\u00020$2\u0014\b\u0004\u0010M\u001a\u000e\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020$0\u0013H\u0082\b¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020$2\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020$2\u0006\u0010T\u001a\u00020LH\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020$H\u0016¢\u0006\u0004\bW\u0010&J\u000f\u0010X\u001a\u00020$H\u0016¢\u0006\u0004\bX\u0010&J\u0017\u0010[\u001a\u00020\t2\u0006\u00100\u001a\u00020/H\u0001¢\u0006\u0004\bY\u0010ZJ\u0019\u0010^\u001a\u00020\u00022\b\u00102\u001a\u0004\u0018\u000101H\u0001¢\u0006\u0004\b\\\u0010]J\u0017\u0010a\u001a\u00020\u00022\u0006\u0010*\u001a\u00020'H\u0001¢\u0006\u0004\b_\u0010`R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010bR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010dR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010eR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010eR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010fR,\u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010gR \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00150\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010gR\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010fR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010fR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010hR\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010dR\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010iR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010jR\"\u0010n\u001a\u0010\u0012\f\u0012\n m*\u0004\u0018\u00010l0l0k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010pR\u0018\u0010T\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010qR\u0018\u0010s\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010u\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010bR\u0016\u0010v\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010dR\u0016\u0010w\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010eR\u0018\u0010x\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010bR\u001b\u0010}\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u001d\u0010\u007f\u001a\b\u0012\u0002\b\u0003\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001f\u0010\u0081\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0080\u0001R\u0018\u0010\u0082\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010dR\u0018\u0010\u0083\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010iR\u0018\u0010\u0084\u0001\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010bR$\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010cR\u0018\u0010\u0086\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010iR\u0018\u0010\u0087\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010dR\u0018\u0010\u0088\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010iR\u0018\u0010\u0089\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010iR5\u0010\u008c\u0001\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u008a\u0001j\u000f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006`\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010bR\u001f\u0010\u0092\u0001\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008f\u0001\u0010z\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0016\u0010\u0093\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010bR\u001f\u0010\u0096\u0001\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0094\u0001\u0010z\u001a\u0006\b\u0095\u0001\u0010\u0091\u0001R\u0016\u0010\u0097\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010bR\u0016\u0010\u0098\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010bR\u0016\u0010\u0099\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010bR\u0018\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001¨\u0006 \u0001"}, d2 = {"Lcom/paytm/network/sse/SseConnectionImpl;", "Lcom/paytm/network/sse/PaytmSseConnection;", "", "url", "", "verticalHeaders", "", "keepAliveSec", "queryParams", "", "defaultParamsNeeded", "defaultHeadersNeeded", p497q7.SFMiYa.SUBSCRIPTION_ID, "Lkotlin/Function0;", "Lokhttp3/OkHttpClient;", "clientProvider", "xAppRidSupplier", "isDebugSupplier", "urlResolver", "Lkotlin/Function1;", "defaultHeadersResolver", "Lcom/paytm/network/sse/SseConnectionImpl$EventSourceFactory;", "eventSourceFactoryBuilder", "Ljava/util/concurrent/ScheduledExecutorService;", "schedulerFactory", "isOnlineSupplier", "Lcom/paytm/network/sse/SseNetworkMonitor;", "networkMonitor", "backoffStepSec", "maxRetries", "", "ceilingMinutes", "Lcom/paytm/network/sse/SseAnalyticsReporter;", "analyticsReporter", "<init>", "(Ljava/lang/String;Ljava/util/Map;ILjava/util/Map;ZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/paytm/network/sse/SseNetworkMonitor;IIJLcom/paytm/network/sse/SseAnalyticsReporter;)V", "", "startAttempt", "()V", "Lokhttp3/Request;", "buildRequest", "()Lokhttp3/Request;", "request", "", "defaultHeaderKeys", "logRequestComposition", "(Lokhttp3/Request;Ljava/util/Set;)V", "", "cause", "Lokhttp3/Response;", "response", "isNonRetryable", "(Ljava/lang/Throwable;Lokhttp3/Response;)Z", "statusCode", "emitOpen", "(I)V", "flowName", "errorMsg", "emitTerminal", "(Ljava/lang/String;ILjava/lang/String;)V", "emitBreaks", "httpCode", "recordBreak", "(Ljava/lang/Throwable;Ljava/lang/Integer;)V", "finalizeDowntime", "durationMs", p497q7.SFMiYa.EXTRAS, "safeReport", "(Ljava/lang/String;IJLjava/lang/String;Ljava/util/Map;)V", "responseCode", "emitFatal", "onNetworkAvailable", "onNetworkLost", "scheduleForceReconnectCeiling", "cancelCeilingTask", "teardown", "Lcom/paytm/network/sse/PaytmSseConnectionListener;", "block", "dispatch", "(Lkotlin/jvm/functions/Function1;)V", "Ljava/util/concurrent/Executor;", "executor", "setDeliveryExecutor", "(Ljava/util/concurrent/Executor;)V", "listener", "setConnectionListener", "(Lcom/paytm/network/sse/PaytmSseConnectionListener;)V", "openConnection", "closeConnection", "isFatalTlsFailure$networkmodule_release", "(Ljava/lang/Throwable;)Z", "isFatalTlsFailure", "decodeErrorBodyPreview$networkmodule_release", "(Lokhttp3/Response;)Ljava/lang/String;", "decodeErrorBodyPreview", "describeRequest$networkmodule_release", "(Lokhttp3/Request;)Ljava/lang/String;", "describeRequest", "Ljava/lang/String;", "Ljava/util/Map;", "I", "Z", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "Lcom/paytm/network/sse/SseNetworkMonitor;", "J", "Lcom/paytm/network/sse/SseAnalyticsReporter;", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/paytm/network/sse/SseConnectionImpl$State;", "kotlin.jvm.PlatformType", "state", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/Executor;", "Lcom/paytm/network/sse/PaytmSseConnectionListener;", "Lar/MY3jR;", "currentSource", "Lar/MY3jR;", "lastEventId", "retryCount", "waitingForNetwork", "nextAttemptLabel", "scheduler$delegate", "Lkotlin/Lazy;", "getScheduler", "()Ljava/util/concurrent/ScheduledExecutorService;", "scheduler", "Ljava/util/concurrent/ScheduledFuture;", "pendingRetryTask", "Ljava/util/concurrent/ScheduledFuture;", "ceilingTask", "attemptNumber", "attemptStartMs", "lastResolvedUrl", "lastRequestHeaders", "connectionOpenedAtMs", "reconnectCount", "downtimeStartMs", "totalDowntimeMs", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "errorClassCounts", "Ljava/util/LinkedHashMap;", "lastErrorClass", "subscriptionXAppRid$delegate", "getSubscriptionXAppRid", "()Ljava/lang/String;", "subscriptionXAppRid", "connId", "subscriptionKey$delegate", "getSubscriptionKey", "subscriptionKey", "openedBy", "host", "logPrefix", "com/paytm/network/sse/SseConnectionImpl$sourceListener$1", "sourceListener", "Lcom/paytm/network/sse/SseConnectionImpl$sourceListener$1;", "Companion", "EventSourceFactory", "State", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SseConnectionImpl implements PaytmSseConnection {
    public static final int DEFAULT_BACKOFF_STEP_SEC = 2;
    public static final long DEFAULT_CEILING_MIN = 30;
    public static final int DEFAULT_MAX_RETRIES = 3;
    public static final int MIN_READ_TIMEOUT_SEC = 30;
    public static final long RESTORE_SETTLE_DELAY_SEC = 1;
    public static final String TAG = "PaytmSSE";
    private final SseAnalyticsReporter analyticsReporter;
    private volatile int attemptNumber;
    private volatile long attemptStartMs;
    private final int backoffStepSec;
    private final long ceilingMinutes;
    private volatile ScheduledFuture<?> ceilingTask;
    private final Function0<OkHttpClient> clientProvider;
    private final String connId;
    private volatile long connectionOpenedAtMs;
    private volatile p030ar.MY3jR currentSource;
    private final boolean defaultHeadersNeeded;
    private final Function1<String, Map<String, String>> defaultHeadersResolver;
    private final boolean defaultParamsNeeded;
    private volatile long downtimeStartMs;
    private final LinkedHashMap<String, Integer> errorClassCounts;
    private final Function1<OkHttpClient, EventSourceFactory> eventSourceFactoryBuilder;
    private volatile Executor executor;
    private final String host;
    private final Function0<Boolean> isDebugSupplier;
    private final Function0<Boolean> isOnlineSupplier;
    private final int keepAliveSec;
    private volatile String lastErrorClass;
    private volatile String lastEventId;
    private volatile Map<String, String> lastRequestHeaders;
    private volatile String lastResolvedUrl;
    private volatile PaytmSseConnectionListener listener;
    private final String logPrefix;
    private final int maxRetries;
    private final SseNetworkMonitor networkMonitor;
    private volatile String nextAttemptLabel;
    private final String openedBy;
    private volatile ScheduledFuture<?> pendingRetryTask;
    private final Map<String, String> queryParams;
    private volatile int reconnectCount;
    private volatile int retryCount;

    /* JADX INFO: renamed from: scheduler$delegate, reason: from kotlin metadata */
    private final Lazy scheduler;
    private final Function0<ScheduledExecutorService> schedulerFactory;
    private final SseConnectionImpl$sourceListener$1 sourceListener;
    private final AtomicReference<State> state;
    private final String subscriptionId;

    /* JADX INFO: renamed from: subscriptionKey$delegate, reason: from kotlin metadata */
    private final Lazy subscriptionKey;

    /* JADX INFO: renamed from: subscriptionXAppRid$delegate, reason: from kotlin metadata */
    private final Lazy subscriptionXAppRid;
    private volatile long totalDowntimeMs;
    private final String url;
    private final Function0<String> urlResolver;
    private final Map<String, String> verticalHeaders;
    private volatile boolean waitingForNetwork;
    private final Function0<String> xAppRidSupplier;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> SAFE_HEADER_VALUE_KEYS = SetsKt.setOf((Object[]) new String[]{"accept", AddMoneyConstants.CACHE_CONTROL, "connection", "accept-encoding", SDKConstants.content_type, "network-type", "x-app-rid"});
    private static final Regex SENSITIVE_PARAM_REGEX = new Regex("token|auth|sign|otp|mobile|phone|email|vpa|pin|password", RegexOption.IGNORE_CASE);
    private static final Set<String> LOCKED_HEADERS = SetsKt.setOf((Object[]) new String[]{"accept", AddMoneyConstants.CACHE_CONTROL, "connection", "accept-encoding", "x-app-rid"});
    private static final AtomicInteger CONN_COUNTER = new AtomicInteger(0);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fH\u0001¢\u0006\u0002\b\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/paytm/network/sse/SseConnectionImpl$Companion;", "", "<init>", "()V", "DEFAULT_MAX_RETRIES", "", "DEFAULT_BACKOFF_STEP_SEC", "DEFAULT_CEILING_MIN", "", "MIN_READ_TIMEOUT_SEC", "RESTORE_SETTLE_DELAY_SEC", RkpDetection.RKP_TAG, "", "SAFE_HEADER_VALUE_KEYS", "", "SENSITIVE_PARAM_REGEX", "Lkotlin/text/Regex;", "LOCKED_HEADERS", "CONN_COUNTER", "Ljava/util/concurrent/atomic/AtomicInteger;", "extractHost", "url", "extractHost$networkmodule_release", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final String extractHost$networkmodule_release(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            String strSubstringAfter = StringsKt.substringAfter(url, "://", "");
            if (strSubstringAfter.length() == 0) {
                return "?";
            }
            String strSubstringBefore$default = StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringBefore(strSubstringAfter, "/", strSubstringAfter), "?", (String) null, 2, (Object) null), p497q7.SFMiYa.COLON, (String) null, 2, (Object) null);
            return strSubstringBefore$default.length() == 0 ? "?" : strSubstringBefore$default;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/paytm/network/sse/SseConnectionImpl$EventSourceFactory;", "", "Lokhttp3/Request;", "request", "Lar/AAnYcst;", "listener", "Lar/MY3jR;", "newSource", "(Lokhttp3/Request;Lar/AAnYcst;)Lar/MY3jR;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface EventSourceFactory {
        p030ar.MY3jR newSource(Request request, p030ar.AAnYcst listener);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytm/network/sse/SseConnectionImpl$State;", "", "<init>", "(Ljava/lang/String;I)V", "NEW", "OPEN", "CLOSED", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum State {
        NEW,
        OPEN,
        CLOSED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SseConnectionImpl(String url, Map<String, String> verticalHeaders, int i10, Map<String, String> queryParams, boolean z10, boolean z11, String str, Function0<? extends OkHttpClient> clientProvider, Function0<String> xAppRidSupplier, Function0<Boolean> isDebugSupplier, Function0<String> urlResolver, Function1<? super String, ? extends Map<String, String>> defaultHeadersResolver, Function1<? super OkHttpClient, ? extends EventSourceFactory> eventSourceFactoryBuilder, Function0<? extends ScheduledExecutorService> schedulerFactory, Function0<Boolean> isOnlineSupplier, SseNetworkMonitor networkMonitor, int i11, int i12, long j10, SseAnalyticsReporter analyticsReporter) {
        StackTraceElement stackTraceElement;
        String str2;
        String str3;
        String className;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(verticalHeaders, "verticalHeaders");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        Intrinsics.checkNotNullParameter(clientProvider, "clientProvider");
        Intrinsics.checkNotNullParameter(xAppRidSupplier, "xAppRidSupplier");
        Intrinsics.checkNotNullParameter(isDebugSupplier, "isDebugSupplier");
        Intrinsics.checkNotNullParameter(urlResolver, "urlResolver");
        Intrinsics.checkNotNullParameter(defaultHeadersResolver, "defaultHeadersResolver");
        Intrinsics.checkNotNullParameter(eventSourceFactoryBuilder, "eventSourceFactoryBuilder");
        Intrinsics.checkNotNullParameter(schedulerFactory, "schedulerFactory");
        Intrinsics.checkNotNullParameter(isOnlineSupplier, "isOnlineSupplier");
        Intrinsics.checkNotNullParameter(networkMonitor, "networkMonitor");
        Intrinsics.checkNotNullParameter(analyticsReporter, "analyticsReporter");
        this.url = url;
        this.verticalHeaders = verticalHeaders;
        this.keepAliveSec = i10;
        this.queryParams = queryParams;
        this.defaultParamsNeeded = z10;
        this.defaultHeadersNeeded = z11;
        this.subscriptionId = str;
        this.clientProvider = clientProvider;
        this.xAppRidSupplier = xAppRidSupplier;
        this.isDebugSupplier = isDebugSupplier;
        this.urlResolver = urlResolver;
        this.defaultHeadersResolver = defaultHeadersResolver;
        this.eventSourceFactoryBuilder = eventSourceFactoryBuilder;
        this.schedulerFactory = schedulerFactory;
        this.isOnlineSupplier = isOnlineSupplier;
        this.networkMonitor = networkMonitor;
        this.backoffStepSec = i11;
        this.maxRetries = i12;
        this.ceilingMinutes = j10;
        this.analyticsReporter = analyticsReporter;
        this.state = new AtomicReference<>(State.NEW);
        this.scheduler = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0() { // from class: com.paytm.network.sse.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SseConnectionImpl.scheduler_delegate$lambda$11(this.njNibPNp);
            }
        });
        this.lastResolvedUrl = url;
        this.lastRequestHeaders = MapsKt.emptyMap();
        this.errorClassCounts = new LinkedHashMap<>();
        this.subscriptionXAppRid = LazyKt.lazy(new Function0() { // from class: com.paytm.network.sse.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SseConnectionImpl.subscriptionXAppRid_delegate$lambda$12(this.njNibPNp);
            }
        });
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str4 = String.format("%06x", Arrays.copyOf(new Object[]{Integer.valueOf(CONN_COUNTER.incrementAndGet() & 16777215)}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        this.connId = str4;
        this.subscriptionKey = LazyKt.lazy(new Function0() { // from class: com.paytm.network.sse.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SseConnectionImpl.subscriptionKey_delegate$lambda$13(this.njNibPNp);
            }
        });
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"com.paytm.network", "java.", "javax.", "jdk.", "sun.", "kotlin.", "kotlinx.", "android.", "androidx.", "dalvik.", "org.junit", "org.gradle"});
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        int length = stackTrace.length;
        int i13 = 0;
        loop0: while (true) {
            if (i13 >= length) {
                stackTraceElement = null;
                break;
            }
            stackTraceElement = stackTrace[i13];
            String className2 = stackTraceElement.getClassName();
            Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
            if (StringsKt.contains$default((CharSequence) className2, (CharSequence) "Test", false, 2, (Object) null) || ((listListOf instanceof Collection) && listListOf.isEmpty())) {
                break;
            }
            Iterator it2 = listListOf.iterator();
            do {
                if (!it2.hasNext()) {
                    break loop0;
                }
                str3 = (String) it2.next();
                className = stackTraceElement.getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            } while (!StringsKt.startsWith$default(className, str3, false, 2, (Object) null));
            i13++;
        }
        if (stackTraceElement == null) {
            str2 = "?";
        } else {
            String className3 = stackTraceElement.getClassName();
            Intrinsics.checkNotNullExpressionValue(className3, "getClassName(...)");
            str2 = StringsKt.substringAfterLast$default(className3, '.', (String) null, 2, (Object) null) + "." + stackTraceElement.getMethodName() + p497q7.SFMiYa.COLON + stackTraceElement.getLineNumber() + " (thread=" + Thread.currentThread().getName() + ")";
        }
        this.openedBy = str2;
        String strExtractHost$networkmodule_release = INSTANCE.extractHost$networkmodule_release(this.url);
        this.host = strExtractHost$networkmodule_release;
        this.logPrefix = "[" + strExtractHost$networkmodule_release + "/" + this.connId + "]";
        Set<String> setKeySet = this.verticalHeaders.keySet();
        Set<String> setKeySet2 = this.queryParams.keySet();
        Objects.toString(setKeySet);
        Objects.toString(setKeySet2);
        this.sourceListener = new SseConnectionImpl$sourceListener$1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient _init_$lambda$0() {
        return SseClientProvider.INSTANCE.client();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$1() {
        return CorrelationIdUtils.getXAppRid(NetworkModule.getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$10() {
        return CJRAppUtility.isNetworkAvailable(NetworkModule.getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$3(String str, Map map, boolean z10) {
        UrlUtil urlUtil = UrlUtil.INSTANCE;
        Context context = NetworkModule.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strConstructUrl = urlUtil.constructUrl(str, null, context, map, z10, false);
        return strConstructUrl == null ? str : strConstructUrl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap _init_$lambda$5(String resolvedUrl) {
        NetworkModuleProvider provider;
        List<Pair<String, String>> authIntegrityData;
        Intrinsics.checkNotNullParameter(resolvedUrl, "resolvedUrl");
        Context context = NetworkModule.getContext();
        HashMap map = new HashMap();
        NetworkHeaderUtils networkHeaderUtils = NetworkHeaderUtils.INSTANCE;
        Intrinsics.checkNotNull(context);
        networkHeaderUtils.getDefaultHeaders(map, resolvedUrl, context);
        List<String> integrityExcludingDomains = NetworkModule.getIntegrityExcludingDomains();
        if ((integrityExcludingDomains == null || integrityExcludingDomains.isEmpty() || !UrlUtil.INSTANCE.domainExistingList(resolvedUrl, integrityExcludingDomains)) && (provider = NetworkModule.getProvider()) != null && (authIntegrityData = provider.getAuthIntegrityData(context)) != null) {
            Iterator<T> it2 = authIntegrityData.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                map.put(pair.getFirst(), pair.getSecond());
            }
        }
        map.remove("Accept-Encoding");
        map.remove("accept-encoding");
        map.remove(CJRNetworkConstants.ENABLE_BOTF_KEY);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventSourceFactory _init_$lambda$7(final OkHttpClient c10) {
        Intrinsics.checkNotNullParameter(c10, "c");
        return new EventSourceFactory() { // from class: com.paytm.network.sse.JmXmcSi
            @Override // com.paytm.network.sse.SseConnectionImpl.EventSourceFactory
            public final p030ar.MY3jR newSource(Request request, p030ar.AAnYcst aAnYcst) {
                return SseConnectionImpl._init_$lambda$7$lambda$6(c10, request, aAnYcst);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p030ar.MY3jR _init_$lambda$7$lambda$6(OkHttpClient okHttpClient, Request req, p030ar.AAnYcst l10) {
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(l10, "l");
        return p030ar.LNd998w.eLbhX59K(okHttpClient).eszJ2B0a(req, l10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledExecutorService _init_$lambda$9() {
        return Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.paytm.network.sse.NUIvmoc
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return SseConnectionImpl._init_$lambda$9$lambda$8(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread _init_$lambda$9$lambda$8(Runnable runnable) {
        return new Thread(runnable, "paytm-sse-scheduler");
    }

    private final Request buildRequest() {
        String strInvoke = this.urlResolver.invoke();
        Request.Builder builderUrl = new Request.Builder().url(strInvoke);
        Map<String, String> mapInvoke = this.defaultHeadersNeeded ? this.defaultHeadersResolver.invoke(strInvoke) : MapsKt.emptyMap();
        for (Map.Entry<String, String> entry : mapInvoke.entrySet()) {
            builderUrl.header(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, String> entry2 : this.verticalHeaders.entrySet()) {
            builderUrl.header(entry2.getKey(), entry2.getValue());
        }
        builderUrl.header("Accept", "text/event-stream");
        builderUrl.header(CommonRequestUtils.CACHE_CONTROL_HEADER, "no-cache");
        builderUrl.header("Connection", "keep-alive");
        builderUrl.header("Accept-Encoding", "identity");
        builderUrl.header("x-app-rid", getSubscriptionXAppRid());
        String str = this.lastEventId;
        if (str != null) {
            builderUrl.header("Last-Event-ID", str);
        }
        Request requestBuild = builderUrl.build();
        if (this.isDebugSupplier.invoke().booleanValue()) {
            logRequestComposition(requestBuild, mapInvoke.keySet());
        }
        return requestBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelCeilingTask() {
        ScheduledFuture<?> scheduledFuture = this.ceilingTask;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.ceilingTask = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence describeRequest$lambda$53(HttpUrl httpUrl, String k10) {
        Intrinsics.checkNotNullParameter(k10, "k");
        return k10 + p497q7.SFMiYa.EQUAL_TO + (SENSITIVE_PARAM_REGEX.containsMatchIn(k10) ? "<redacted>" : httpUrl.queryParameter(k10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence describeRequest$lambda$54(Request request, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Set<String> set = SAFE_HEADER_VALUE_KEYS;
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return name + p497q7.SFMiYa.EQUAL_TO + (set.contains(lowerCase) ? request.header(name) : "<redacted>");
    }

    private final void dispatch(final Function1<? super PaytmSseConnectionListener, Unit> block) {
        final PaytmSseConnectionListener paytmSseConnectionListener;
        Executor executor = this.executor;
        if (executor == null || (paytmSseConnectionListener = this.listener) == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: com.paytm.network.sse.SseConnectionImpl.dispatch.1
            @Override // java.lang.Runnable
            public final void run() {
                block.invoke(paytmSseConnectionListener);
            }
        });
    }

    private final void emitBreaks() {
        int i10 = 0;
        for (Map.Entry<String, Integer> entry : this.errorClassCounts.entrySet()) {
            String key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            if (i10 >= 3) {
                this.errorClassCounts.size();
                return;
            } else {
                safeReport("SSE-break", 0, 0L, key, MapsKt.mapOf(TuplesKt.to("sseErrorClass", key), TuplesKt.to("sseOccurrences", String.valueOf(iIntValue))));
                i10++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    public final void emitFatal(final Throwable cause, final Integer responseCode) {
        String str;
        final PaytmSseConnectionListener paytmSseConnectionListener;
        final PaytmSseConnectionListener paytmSseConnectionListener2;
        cause.getClass();
        cause.getMessage();
        int iIntValue = responseCode != null ? responseCode.intValue() : 0;
        String simpleName = cause.getClass().getSimpleName();
        String message = cause.getMessage();
        if (message != null) {
            str = ": " + message;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        emitTerminal("SSE-error", iIntValue, simpleName + str);
        Executor executor = this.executor;
        if (executor != null && (paytmSseConnectionListener2 = this.listener) != null) {
            executor.execute(new Runnable() { // from class: com.paytm.network.sse.SseConnectionImpl$emitFatal$$inlined$dispatch$1
                @Override // java.lang.Runnable
                public final void run() {
                    paytmSseConnectionListener2.onError(false, cause, responseCode);
                }
            });
        }
        if (androidx.camera.view.H8UuVVi.eszJ2B0a(this.state, State.OPEN, State.CLOSED)) {
            teardown();
            Executor executor2 = this.executor;
            if (executor2 == null || (paytmSseConnectionListener = this.listener) == null) {
                return;
            }
            executor2.execute(new Runnable() { // from class: com.paytm.network.sse.SseConnectionImpl$emitFatal$$inlined$dispatch$2
                @Override // java.lang.Runnable
                public final void run() {
                    paytmSseConnectionListener.onClosed();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitOpen(int statusCode) {
        safeReport("SSE-open", statusCode, this.attemptStartMs > 0 ? System.currentTimeMillis() - this.attemptStartMs : 0L, null, MapsKt.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitTerminal(String flowName, int statusCode, String errorMsg) {
        String str;
        finalizeDowntime();
        long jCurrentTimeMillis = this.connectionOpenedAtMs > 0 ? System.currentTimeMillis() - this.connectionOpenedAtMs : 0L;
        HashMap map = new HashMap();
        map.put("sseReconnectCount", String.valueOf(this.reconnectCount));
        map.put("sseDowntimeMs", String.valueOf(this.totalDowntimeMs));
        if (Intrinsics.areEqual(flowName, "SSE-error") && (str = this.lastErrorClass) != null) {
            map.put("sseErrorClass", str);
        }
        safeReport(flowName, statusCode, jCurrentTimeMillis, errorMsg, map);
        emitBreaks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finalizeDowntime() {
        if (this.downtimeStartMs > 0) {
            this.totalDowntimeMs = (System.currentTimeMillis() - this.downtimeStartMs) + this.totalDowntimeMs;
            this.downtimeStartMs = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ScheduledExecutorService getScheduler() {
        return (ScheduledExecutorService) this.scheduler.getValue();
    }

    private final String getSubscriptionKey() {
        return (String) this.subscriptionKey.getValue();
    }

    private final String getSubscriptionXAppRid() {
        return (String) this.subscriptionXAppRid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isNonRetryable(Throwable cause, Response response) {
        int iCode;
        if (isFatalTlsFailure$networkmodule_release(cause)) {
            return true;
        }
        return response != null && (iCode = response.code()) != 409 && 400 <= iCode && iCode < 500;
    }

    private final void logRequestComposition(Request request, Set<String> defaultHeaderKeys) {
        Object objM429constructorimpl;
        List arrayList;
        Set<String> setQueryParameterNames;
        Set<String> setQueryParameterNames2 = request.url().queryParameterNames();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(this.queryParams.keySet());
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(this.url);
        if (httpUrl != null && (setQueryParameterNames = httpUrl.queryParameterNames()) != null) {
            linkedHashSet.addAll(setQueryParameterNames);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : setQueryParameterNames2) {
            if (!linkedHashSet.contains((String) obj)) {
                arrayList2.add(obj);
            }
        }
        if (this.defaultParamsNeeded) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(p497q7.Bv3FS.dUI84(NetworkModule.getContext(), false).keySet());
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Set setEmptySet = SetsKt.emptySet();
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = setEmptySet;
            }
            Set set = (Set) objM429constructorimpl;
            arrayList = new ArrayList();
            for (Object obj2 : linkedHashSet) {
                String str = (String) obj2;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (StringsKt.equals((String) it2.next(), str, true)) {
                            arrayList.add(obj2);
                            break;
                        }
                    }
                }
            }
        } else {
            arrayList = CollectionsKt.emptyList();
        }
        Set<String> setKeySet = this.verticalHeaders.keySet();
        List arrayList3 = new ArrayList();
        for (Object obj3 : setKeySet) {
            String str2 = (String) obj3;
            if (!LOCKED_HEADERS.contains(logRequestComposition$lc(str2)) && (!(defaultHeaderKeys instanceof Collection) || !defaultHeaderKeys.isEmpty())) {
                Iterator<T> it3 = defaultHeaderKeys.iterator();
                while (it3.hasNext()) {
                    if (Intrinsics.areEqual(logRequestComposition$lc((String) it3.next()), logRequestComposition$lc(str2))) {
                        arrayList3.add(obj3);
                        break;
                    }
                }
            }
        }
        Set<String> setKeySet2 = this.verticalHeaders.keySet();
        List arrayList4 = new ArrayList();
        for (Object obj4 : setKeySet2) {
            if (LOCKED_HEADERS.contains(logRequestComposition$lc((String) obj4))) {
                arrayList4.add(obj4);
            }
        }
        describeRequest$networkmodule_release(request);
        Objects.toString(CollectionsKt.toList(linkedHashSet));
        arrayList2.toString();
        List list = CollectionsKt.toList(this.verticalHeaders.keySet());
        List list2 = CollectionsKt.toList(defaultHeaderKeys);
        Objects.toString(list);
        Objects.toString(list2);
        if (arrayList.isEmpty()) {
            arrayList = CollectionsKt.listOf("none");
        }
        Objects.toString(arrayList);
        if (arrayList3.isEmpty()) {
            arrayList3 = CollectionsKt.listOf("none");
        }
        if (arrayList4.isEmpty()) {
            arrayList4 = CollectionsKt.listOf("none");
        }
        Objects.toString(arrayList3);
        Objects.toString(arrayList4);
    }

    private static final String logRequestComposition$lc(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onNetworkAvailable() {
        Objects.toString(this.state.get());
        if (this.state.get() == State.OPEN && this.waitingForNetwork) {
            try {
                ScheduledFuture<?> scheduledFuture = this.pendingRetryTask;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.pendingRetryTask = getScheduler().schedule(new Runnable() { // from class: com.paytm.network.sse.LNd998w
                    @Override // java.lang.Runnable
                    public final void run() {
                        SseConnectionImpl.onNetworkAvailable$lambda$49(this.njNibPNp);
                    }
                }, 1L, TimeUnit.SECONDS);
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onNetworkAvailable$lambda$49(SseConnectionImpl sseConnectionImpl) {
        if (sseConnectionImpl.state.get() == State.OPEN && sseConnectionImpl.waitingForNetwork) {
            sseConnectionImpl.waitingForNetwork = false;
            sseConnectionImpl.retryCount = 0;
            sseConnectionImpl.nextAttemptLabel = "network-restore reconnect";
            sseConnectionImpl.startAttempt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onNetworkLost() {
        final PaytmSseConnectionListener paytmSseConnectionListener;
        Objects.toString(this.state.get());
        if (this.state.get() != State.OPEN || this.waitingForNetwork) {
            return;
        }
        ScheduledFuture<?> scheduledFuture = this.pendingRetryTask;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.pendingRetryTask = null;
        cancelCeilingTask();
        p030ar.MY3jR mY3jR = this.currentSource;
        if (mY3jR != null) {
            mY3jR.cancel();
        }
        this.currentSource = null;
        this.waitingForNetwork = true;
        recordBreak(new UnknownHostException("network lost while streaming (parked)"), null);
        Executor executor = this.executor;
        if (executor == null || (paytmSseConnectionListener = this.listener) == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: com.paytm.network.sse.SseConnectionImpl$onNetworkLost$$inlined$dispatch$1
            @Override // java.lang.Runnable
            public final void run() {
                paytmSseConnectionListener.onError(true, new IOException("SSE parked: network lost while streaming"), null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openConnection$lambda$25(SseConnectionImpl sseConnectionImpl) {
        sseConnectionImpl.onNetworkAvailable();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openConnection$lambda$26(SseConnectionImpl sseConnectionImpl) {
        sseConnectionImpl.onNetworkLost();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordBreak(Throwable cause, Integer httpCode) {
        String strClassify = SseAnalyticsReporter.INSTANCE.classify(cause, httpCode);
        LinkedHashMap<String, Integer> linkedHashMap = this.errorClassCounts;
        Integer num = linkedHashMap.get(strClassify);
        linkedHashMap.put(strClassify, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        this.lastErrorClass = strClassify;
        if (this.connectionOpenedAtMs <= 0 || this.downtimeStartMs != 0) {
            return;
        }
        this.reconnectCount++;
        this.downtimeStartMs = System.currentTimeMillis();
    }

    private final void safeReport(String flowName, int statusCode, long durationMs, String errorMsg, Map<String, String> extras) {
        try {
            this.analyticsReporter.report(flowName, statusCode, durationMs, errorMsg, extras, this.lastResolvedUrl, this.lastRequestHeaders);
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleForceReconnectCeiling() {
        cancelCeilingTask();
        this.ceilingTask = getScheduler().schedule(new Runnable() { // from class: com.paytm.network.sse.Gyx10a
            @Override // java.lang.Runnable
            public final void run() {
                SseConnectionImpl.scheduleForceReconnectCeiling$lambda$51(this.njNibPNp);
            }
        }, this.ceilingMinutes, TimeUnit.MINUTES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleForceReconnectCeiling$lambda$51(SseConnectionImpl sseConnectionImpl) {
        if (sseConnectionImpl.state.get() != State.OPEN) {
            return;
        }
        p030ar.MY3jR mY3jR = sseConnectionImpl.currentSource;
        if (mY3jR != null) {
            mY3jR.cancel();
        }
        sseConnectionImpl.currentSource = null;
        sseConnectionImpl.nextAttemptLabel = "force-reconnect (planned, " + sseConnectionImpl.ceilingMinutes + "-min ceiling)";
        sseConnectionImpl.startAttempt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledExecutorService scheduler_delegate$lambda$11(SseConnectionImpl sseConnectionImpl) {
        return sseConnectionImpl.schedulerFactory.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startAttempt() {
        if (this.state.get() != State.OPEN) {
            Objects.toString(this.state.get());
            return;
        }
        p030ar.MY3jR mY3jR = this.currentSource;
        if (mY3jR != null) {
            mY3jR.cancel();
        }
        this.currentSource = null;
        this.attemptNumber++;
        this.attemptStartMs = System.currentTimeMillis();
        long jMax = Math.max(30L, ((long) this.keepAliveSec) * 3);
        if (this.nextAttemptLabel != null) {
            this.nextAttemptLabel = null;
        } else if (this.attemptNumber != 1 && this.retryCount > 0) {
            int i10 = this.retryCount;
            int i11 = this.maxRetries;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("retry #");
            sb2.append(i10);
            sb2.append("/");
            sb2.append(i11);
        }
        OkHttpClient okHttpClientBuild = this.clientProvider.invoke().newBuilder().readTimeout(jMax, TimeUnit.SECONDS).build();
        Request requestBuildRequest = buildRequest();
        this.lastResolvedUrl = requestBuildRequest.url().getUrl();
        this.lastRequestHeaders = MapsKt.toMap(requestBuildRequest.headers());
        this.currentSource = this.eventSourceFactoryBuilder.invoke(okHttpClientBuild).newSource(requestBuildRequest, this.sourceListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscriptionKey_delegate$lambda$13(SseConnectionImpl sseConnectionImpl) {
        return SseSubscribeRegistry.INSTANCE.keyFor(sseConnectionImpl.subscriptionId, sseConnectionImpl.url);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscriptionXAppRid_delegate$lambda$12(SseConnectionImpl sseConnectionImpl) {
        return sseConnectionImpl.xAppRidSupplier.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void teardown() {
        SseSubscribeRegistry.INSTANCE.unregister(getSubscriptionKey(), this.connId);
        p030ar.MY3jR mY3jR = this.currentSource;
        if (mY3jR != null) {
            mY3jR.cancel();
        }
        this.currentSource = null;
        ScheduledFuture<?> scheduledFuture = this.pendingRetryTask;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.pendingRetryTask = null;
        cancelCeilingTask();
        this.waitingForNetwork = false;
        this.networkMonitor.stop();
        try {
            getScheduler().shutdownNow();
        } catch (Throwable unused) {
        }
        SseClientProvider.INSTANCE.evictIdle();
    }

    @Override // com.paytm.network.sse.PaytmSseConnection
    public void closeConnection() {
        final PaytmSseConnectionListener paytmSseConnectionListener;
        AtomicReference<State> atomicReference = this.state;
        State state = State.OPEN;
        State state2 = State.CLOSED;
        boolean zEszJ2B0a = androidx.camera.view.H8UuVVi.eszJ2B0a(atomicReference, state, state2);
        boolean zEszJ2B0a2 = androidx.camera.view.H8UuVVi.eszJ2B0a(this.state, State.NEW, state2);
        if (zEszJ2B0a || zEszJ2B0a2) {
            if (this.connectionOpenedAtMs > 0) {
                emitTerminal("SSE-close", 0, null);
            }
            teardown();
            Executor executor = this.executor;
            if (executor == null || (paytmSseConnectionListener = this.listener) == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: com.paytm.network.sse.SseConnectionImpl$closeConnection$$inlined$dispatch$1
                @Override // java.lang.Runnable
                public final void run() {
                    paytmSseConnectionListener.onClosed();
                }
            });
        }
    }

    public final String decodeErrorBodyPreview$networkmodule_release(Response response) {
        ResponseBody responseBodyBody;
        String str;
        if (response == null || (responseBodyBody = response.body()) == null) {
            return "<no body>";
        }
        if (!this.isDebugSupplier.invoke().booleanValue()) {
            return "<error body omitted (release build)>";
        }
        try {
            byte[] bArrBytes = responseBodyBody.bytes();
            if (bArrBytes.length == 0) {
                return "<empty body>";
            }
            String strHeader$default = Response.header$default(response, "content-encoding", null, 2, null);
            if (strHeader$default == null || !StringsKt.equals(strHeader$default, "gzip", true)) {
                str = new String(bArrBytes, Charsets.UTF_8);
            } else {
                GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArrBytes));
                try {
                    byte[] bytes = ByteStreamsKt.readBytes(gZIPInputStream);
                    CloseableKt.closeFinally(gZIPInputStream, null);
                    str = new String(bytes, Charsets.UTF_8);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(gZIPInputStream, th2);
                        throw th3;
                    }
                }
            }
            if (str.length() == 0) {
                return "<empty body>";
            }
            if (str.length() <= 1024) {
                return str;
            }
            return StringsKt.take(str, RedirectTrail.MAX_SERIALIZED_LEN) + "…(+" + (str.length() - RedirectTrail.MAX_SERIALIZED_LEN) + "B)";
        } catch (Exception e10) {
            return "<body read failed: " + e10.getClass().getSimpleName() + ": " + e10.getMessage() + ">";
        }
    }

    public final String describeRequest$networkmodule_release(final Request request) {
        String str;
        Intrinsics.checkNotNullParameter(request, "request");
        final HttpUrl httpUrlUrl = request.url();
        String strJoinToString$default = CollectionsKt.joinToString$default(httpUrlUrl.queryParameterNames(), "&", null, null, 0, null, new Function1() { // from class: com.paytm.network.sse.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SseConnectionImpl.describeRequest$lambda$53(httpUrlUrl, (String) obj);
            }
        }, 30, null);
        String strJoinToString$default2 = CollectionsKt.joinToString$default(request.headers().names(), ", ", null, null, 0, null, new Function1() { // from class: com.paytm.network.sse.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SseConnectionImpl.describeRequest$lambda$54(request, (String) obj);
            }
        }, 30, null);
        String str2 = httpUrlUrl.scheme() + "://" + httpUrlUrl.host() + httpUrlUrl.encodedPath();
        if (strJoinToString$default.length() == 0) {
            str = "";
        } else {
            str = "?" + strJoinToString$default;
        }
        return request.method() + " " + str2 + str + " | headers[" + request.headers().size() + "]: " + strJoinToString$default2;
    }

    public final boolean isFatalTlsFailure$networkmodule_release(Throwable cause) {
        String message;
        Intrinsics.checkNotNullParameter(cause, "cause");
        if (cause instanceof SSLPeerUnverifiedException) {
            return true;
        }
        for (Throwable cause2 = cause; cause2 != null; cause2 = cause2.getCause()) {
            if (cause2 instanceof CertificateException) {
                return true;
            }
        }
        if (!(cause instanceof SSLHandshakeException)) {
            return false;
        }
        String message2 = cause.getMessage();
        String str = "";
        if (message2 == null) {
            message2 = "";
        }
        Throwable cause3 = cause.getCause();
        if (cause3 != null && (message = cause3.getMessage()) != null) {
            str = message;
        }
        String lowerCase = (message2 + " " + str).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "trust anchor", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "certificate", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "certpath", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "not trusted", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) " pin", false, 2, (Object) null);
    }

    @Override // com.paytm.network.sse.PaytmSseConnection
    public void openConnection() {
        PaytmSseConnection paytmSseConnection;
        if (this.executor == null) {
            throw new IllegalStateException("call setDeliveryExecutor before openConnection");
        }
        if (this.listener == null) {
            throw new IllegalStateException("call setConnectionListener before openConnection");
        }
        if (!androidx.camera.view.H8UuVVi.eszJ2B0a(this.state, State.NEW, State.OPEN)) {
            throw new IllegalStateException("openConnection called twice or after close");
        }
        for (SseSubscribeRegistry.Entry entry : SseSubscribeRegistry.INSTANCE.register(getSubscriptionKey(), new SseSubscribeRegistry.Entry(this.connId, System.currentTimeMillis(), this.url, this.openedBy, new WeakReference(this)))) {
            getSubscriptionKey();
            entry.getConnId();
            entry.getOpenedBy();
            long jCurrentTimeMillis = (System.currentTimeMillis() - entry.getOpenedAtMs()) / ((long) 1000);
            entry.getUrl();
            WeakReference<PaytmSseConnection> connRef = entry.getConnRef();
            if (connRef != null && (paytmSseConnection = connRef.get()) != null) {
                paytmSseConnection.closeConnection();
            }
        }
        this.networkMonitor.start(new Function0() { // from class: com.paytm.network.sse.O5Z56VT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SseConnectionImpl.openConnection$lambda$25(this.njNibPNp);
            }
        }, new Function0() { // from class: com.paytm.network.sse.AXWzg4r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SseConnectionImpl.openConnection$lambda$26(this.njNibPNp);
            }
        });
        startAttempt();
    }

    @Override // com.paytm.network.sse.PaytmSseConnection
    public void setConnectionListener(PaytmSseConnectionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.state.get() != State.NEW) {
            throw new IllegalStateException("setConnectionListener must be called before openConnection");
        }
        if (this.listener != null) {
            throw new IllegalStateException("setConnectionListener called twice");
        }
        this.listener = listener;
        listener.getClass();
    }

    @Override // com.paytm.network.sse.PaytmSseConnection
    public void setDeliveryExecutor(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        if (this.state.get() != State.NEW) {
            throw new IllegalStateException("setDeliveryExecutor must be called before openConnection");
        }
        if (this.executor != null) {
            throw new IllegalStateException("setDeliveryExecutor called twice");
        }
        this.executor = executor;
        executor.getClass();
    }

    public /* synthetic */ SseConnectionImpl(String str, Map map, int i10, Map map2, boolean z10, boolean z11, String str2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function1 function4, Function1 function5, Function0 function6, Function0 function7, SseNetworkMonitor sseNetworkMonitor, int i11, int i12, long j10, SseAnalyticsReporter sseAnalyticsReporter, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        final String str3;
        Function0 function8;
        final Map mapEmptyMap = (i13 & 8) != 0 ? MapsKt.emptyMap() : map2;
        final boolean z12 = (i13 & 16) != 0 ? true : z10;
        boolean z13 = (i13 & 32) != 0 ? true : z11;
        String str4 = (i13 & 64) != 0 ? null : str2;
        Function0 function9 = (i13 & 128) != 0 ? new Function0() { // from class: com.paytm.network.sse.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SseConnectionImpl._init_$lambda$0();
            }
        } : function0;
        Function0 function10 = (i13 & 256) != 0 ? new Function0() { // from class: com.paytm.network.sse.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SseConnectionImpl._init_$lambda$1();
            }
        } : function1;
        Function0 function11 = (i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? new Function0() { // from class: com.paytm.network.sse.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(NetworkModule.isDebug());
            }
        } : function2;
        if ((i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str3 = str;
            function8 = new Function0() { // from class: com.paytm.network.sse.GU39Hcg
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SseConnectionImpl._init_$lambda$3(str3, mapEmptyMap, z12);
                }
            };
        } else {
            str3 = str;
            function8 = function3;
        }
        this(str3, map, i10, mapEmptyMap, z12, z13, str4, function9, function10, function11, function8, (i13 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? new Function1() { // from class: com.paytm.network.sse.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SseConnectionImpl._init_$lambda$5((String) obj);
            }
        } : function4, (i13 & 4096) != 0 ? new Function1() { // from class: com.paytm.network.sse.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SseConnectionImpl._init_$lambda$7((OkHttpClient) obj);
            }
        } : function5, (i13 & 8192) != 0 ? new Function0() { // from class: com.paytm.network.sse.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SseConnectionImpl._init_$lambda$9();
            }
        } : function6, (i13 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? new Function0() { // from class: com.paytm.network.sse.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(SseConnectionImpl._init_$lambda$10());
            }
        } : function7, (32768 & i13) != 0 ? new SseNetworkMonitorImpl(NetworkModule.getContext()) : sseNetworkMonitor, (65536 & i13) != 0 ? 2 : i11, (131072 & i13) != 0 ? 3 : i12, (262144 & i13) != 0 ? 30L : j10, (i13 & 524288) != 0 ? SseAnalyticsReporter.INSTANCE.getDEFAULT() : sseAnalyticsReporter);
    }
}
