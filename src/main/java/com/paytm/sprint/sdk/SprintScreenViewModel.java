package com.paytm.sprint.sdk;

import Z1.RXa.UMYqOM;
import com.paytm.sprint.sdk.analytics.AnalyticsEngine;
import com.paytm.sprint.sdk.analytics.MockAnalyticsDelegate;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsDelegate;
import com.paytm.sprint.sdk.cache.CacheDataResponse;
import com.paytm.sprint.sdk.cache.CacheRequest;
import com.paytm.sprint.sdk.cache.CacheType;
import com.paytm.sprint.sdk.color.SprintColorDelegate;
import com.paytm.sprint.sdk.color.SprintColorDelegateKt;
import com.paytm.sprint.sdk.debug.ActionLogBuffer;
import com.paytm.sprint.sdk.debug.ActionLogEntry;
import com.paytm.sprint.sdk.debug.AnalyticsTraceBuffer;
import com.paytm.sprint.sdk.debug.BindingTraceBuffer;
import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import com.paytm.sprint.sdk.debug.DebugBundleBuilder;
import com.paytm.sprint.sdk.debug.DebugEventBuffer;
import com.paytm.sprint.sdk.debug.DebugTab;
import com.paytm.sprint.sdk.debug.JqlDiagnostics;
import com.paytm.sprint.sdk.debug.PaginationTraceBuffer;
import com.paytm.sprint.sdk.debug.RenderTraceBuffer;
import com.paytm.sprint.sdk.debug.ResourceTraceBuffer;
import com.paytm.sprint.sdk.debug.SprintDebugState;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.delegates.PlatformReactiveJsonStream;
import com.paytm.sprint.sdk.monitoring.NoOpMonitor;
import com.paytm.sprint.sdk.monitoring.RenderCycle;
import com.paytm.sprint.sdk.monitoring.SprintScreenMonitor;
import com.paytm.sprint.sdk.network.NetworkException;
import com.paytm.sprint.sdk.network.ResponseInterceptorChain;
import com.paytm.sprint.sdk.network.SprintDocumentType;
import com.paytm.sprint.sdk.network.SprintResponseContext;
import com.paytm.sprint.sdk.network.SprintResponseInterceptor;
import com.paytm.sprint.sdk.network.SprintResponseSource;
import com.paytm.sprint.sdk.platform.SprintPlatform_androidKt;
import com.paytm.sprint.sdk.platform.TimeUtils_androidKt;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionParser;
import com.paytm.sprint.sdk.sdui.actions.DataConfig;
import com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider;
import com.paytm.sprint.sdk.sdui.dependencies.CacheService;
import com.paytm.sprint.sdk.sdui.dependencies.ComponentCacheService;
import com.paytm.sprint.sdk.sdui.dependencies.HttpClient;
import com.paytm.sprint.sdk.sdui.dependencies.LayoutParser;
import com.paytm.sprint.sdk.sdui.dependencies.SprintScreenDependencies;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.DataProviderPrefetcher;
import com.paytm.sprint.sdk.sdui.engine.DataProviderReactiveStreamController;
import com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine;
import com.paytm.sprint.sdk.sdui.engine.DataProviderResolver;
import com.paytm.sprint.sdk.sdui.engine.DataProviderSourceConfig;
import com.paytm.sprint.sdk.sdui.engine.JsonElementContentEquality;
import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import com.paytm.sprint.sdk.sdui.engine.ResolvedDataProviderConfig;
import com.paytm.sprint.sdk.sdui.state.DataSource;
import com.paytm.sprint.sdk.sdui.theme.SDUIThemeData;
import com.paytm.sprint.sdk.sdui.theme.ThemeParser;
import com.paytm.sprint.sdk.template.BundleDiscovery;
import com.paytm.sprint.sdk.template.LoadState;
import com.paytm.sprint.sdk.template.TemplateBundleRegistry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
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
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.LV4CzgpJ;
import kotlinx.coroutines.PxxW8Q1;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Ö\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ë\u00022\u00020\u00012\u00020\u00022\u00020\u0003:\u0004ì\u0002ë\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000bH\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010&J\u000f\u0010+\u001a\u00020\u000eH\u0002¢\u0006\u0004\b+\u0010\u0012J'\u0010.\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000bH\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u000eH\u0002¢\u0006\u0004\b0\u0010\u0012J\u0017\u00103\u001a\u00020\u000e2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u0018\u00105\u001a\u00020\u000e2\u0006\u00102\u001a\u000201H\u0082@¢\u0006\u0004\b5\u00106J\u0018\u00107\u001a\u00020\u000e2\u0006\u00102\u001a\u000201H\u0082@¢\u0006\u0004\b7\u00106J\u0018\u00108\u001a\u00020\u000e2\u0006\u00102\u001a\u000201H\u0082@¢\u0006\u0004\b8\u00106J0\u0010<\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010;0:2\u0006\u00102\u001a\u0002012\u0006\u00109\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b<\u0010=J \u0010?\u001a\u00020\u000e2\u0006\u00102\u001a\u0002012\u0006\u0010>\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b?\u0010=J0\u0010E\u001a\u00020D2\u0006\u00102\u001a\u0002012\u0006\u0010>\u001a\u00020\u00132\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020BH\u0082@¢\u0006\u0004\bE\u0010FJT\u0010M\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010;0:2\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020B2\"\u0010L\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0J0I\u0012\u0006\u0012\u0004\u0018\u00010\f0HH\u0082@¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020\u00132\u0006\u0010O\u001a\u00020\u000bH\u0002¢\u0006\u0004\bP\u0010QJ8\u0010U\u001a\u00020T2\u0006\u00102\u001a\u0002012\u0006\u0010>\u001a\u00020\u00132\u0006\u0010S\u001a\u00020R2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020BH\u0082@¢\u0006\u0004\bU\u0010VJR\u0010Y\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010X0:2\u0006\u00102\u001a\u0002012\u0006\u0010W\u001a\u00020\u00132\u0006\u0010S\u001a\u00020R2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\b\b\u0002\u00109\u001a\u00020\u0013H\u0082@¢\u0006\u0004\bY\u0010ZJ \u0010[\u001a\u00020\u000e2\u0006\u00102\u001a\u0002012\u0006\u0010>\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b[\u0010=J\u001f\u0010\\\u001a\u00020\u000b2\u0006\u00102\u001a\u0002012\u0006\u00109\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\\\u0010]J\u001f\u0010_\u001a\u00020\u000e2\u0006\u0010^\u001a\u00020D2\u0006\u0010>\u001a\u00020\u0013H\u0002¢\u0006\u0004\b_\u0010`J(\u0010a\u001a\u00020\u000e2\u0006\u0010^\u001a\u00020T2\u0006\u00102\u001a\u0002012\u0006\u0010>\u001a\u00020\u0013H\u0082@¢\u0006\u0004\ba\u0010bJ\u001f\u0010c\u001a\u00020\u000e2\u0006\u0010^\u001a\u00020T2\u0006\u0010>\u001a\u00020\u0013H\u0002¢\u0006\u0004\bc\u0010dJ#\u0010h\u001a\u00020\u000e2\n\u0010g\u001a\u00060ej\u0002`f2\u0006\u0010>\u001a\u00020\u0013H\u0002¢\u0006\u0004\bh\u0010iJ,\u0010j\u001a\u00020\u000e2\u0006\u00102\u001a\u0002012\u0006\u0010>\u001a\u00020\u00132\n\u0010g\u001a\u00060ej\u0002`fH\u0082@¢\u0006\u0004\bj\u0010kJ$\u0010m\u001a\u00020\u000e2\b\u0010l\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0082@¢\u0006\u0004\bm\u0010nJ\u0010\u0010o\u001a\u00020\u000eH\u0082@¢\u0006\u0004\bo\u0010pJ\u0017\u0010s\u001a\u00020\u000e2\u0006\u0010r\u001a\u00020qH\u0002¢\u0006\u0004\bs\u0010tJ \u0010w\u001a\u00020\u000e2\u0006\u0010r\u001a\u00020q2\u0006\u0010v\u001a\u00020uH\u0082@¢\u0006\u0004\bw\u0010xJ\u0017\u0010z\u001a\u00020\u000e2\u0006\u0010y\u001a\u00020qH\u0002¢\u0006\u0004\bz\u0010tJ#\u0010|\u001a\u00020\u000e2\b\u0010{\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b|\u0010\u001eJ\u000f\u0010}\u001a\u00020\u000eH\u0002¢\u0006\u0004\b}\u0010\u0012J\u0010\u0010\u007f\u001a\u00020~H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u000b2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001a\u0010\u0085\u0001\u001a\u00020\u000e2\u0007\u0010\u0084\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u0085\u0001\u0010&J\"\u0010\u0086\u0001\u001a\u00020\u00132\u0006\u00102\u001a\u0002012\u0006\u0010>\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001c\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u000b2\u0006\u0010>\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001c\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u000b2\u0006\u0010>\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u0089\u0001J0\u0010\u008d\u0001\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u00132\t\b\u0002\u0010\u008b\u0001\u001a\u00020\u00132\t\b\u0002\u0010\u008c\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001a\u0010\u008f\u0001\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001b\u0010\u0092\u0001\u001a\u00020\u00132\u0007\u0010\u0091\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0090\u0001J/\u0010\u0094\u0001\u001a\u00020\u000b2\b\u0010^\u001a\u0004\u0018\u00010T2\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010X2\u0006\u0010>\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0011\u0010\u0096\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\b\u0096\u0001\u0010\u0012J\u001b\u0010\u0098\u0001\u001a\u00020X2\u0007\u0010g\u001a\u00030\u0097\u0001H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001a\u0010\u009c\u0001\u001a\u00020\u000e2\b\u0010\u009b\u0001\u001a\u00030\u009a\u0001¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J&\u0010\u009f\u0001\u001a\u00020\u000e2\u0015\u0010\u009e\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0005\b\u009f\u0001\u0010\u0010J\u001a\u0010 \u0001\u001a\u00020\u000e2\b\u0010\u009b\u0001\u001a\u00030\u009a\u0001¢\u0006\u0006\b \u0001\u0010\u009d\u0001J!\u0010¢\u0001\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000b2\u0007\u0010¡\u0001\u001a\u00020\u0018¢\u0006\u0006\b¢\u0001\u0010£\u0001J/\u0010¢\u0001\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000b2\u0015\u0010¤\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0006\b¢\u0001\u0010¥\u0001J!\u0010¦\u0001\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000b2\u0007\u0010¡\u0001\u001a\u00020\u0018¢\u0006\u0006\b¦\u0001\u0010£\u0001J/\u0010¦\u0001\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000b2\u0015\u0010¤\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0006\b¦\u0001\u0010¥\u0001J \u0010§\u0001\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u0017\u0010©\u0001\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000b¢\u0006\u0005\b©\u0001\u0010&J\u000f\u0010ª\u0001\u001a\u00020\u000e¢\u0006\u0005\bª\u0001\u0010\u0012J\u0018\u0010¬\u0001\u001a\u00020\u000e2\u0007\u0010«\u0001\u001a\u00020\u000b¢\u0006\u0005\b¬\u0001\u0010&J\u0018\u0010®\u0001\u001a\u00020\u00132\u0007\u0010\u00ad\u0001\u001a\u00020\u000b¢\u0006\u0005\b®\u0001\u0010QJJ\u0010²\u0001\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000b2\u001c\u0010°\u0001\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n0¯\u00012\u0007\u0010«\u0001\u001a\u00020\u000b2\t\b\u0002\u0010±\u0001\u001a\u00020\u0013¢\u0006\u0006\b²\u0001\u0010³\u0001J!\u0010´\u0001\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000b2\u0007\u0010«\u0001\u001a\u00020\u000b¢\u0006\u0006\b´\u0001\u0010¨\u0001JE\u0010¼\u0001\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u000b2\b\u0010¶\u0001\u001a\u00030µ\u00012\b\u0010¸\u0001\u001a\u00030·\u00012\n\u0010º\u0001\u001a\u0005\u0018\u00010¹\u00012\t\u0010»\u0001\u001a\u0004\u0018\u00010uH\u0016¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u0019\u0010¾\u0001\u001a\u00020\u000e2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0005\b¾\u0001\u00104J\"\u0010Á\u0001\u001a\u00020\u00132\u0007\u0010¿\u0001\u001a\u0002012\u0007\u0010À\u0001\u001a\u000201¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u0018\u0010Ã\u0001\u001a\u00020\u00132\u0006\u00102\u001a\u000201¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u0010\u0010Å\u0001\u001a\u00020\u0013¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u0011\u0010Ç\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0005\bÇ\u0001\u0010\u0012J\u001a\u0010Ê\u0001\u001a\u00020\u000e2\b\u0010É\u0001\u001a\u00030È\u0001¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u000f\u0010Ì\u0001\u001a\u00020\u000e¢\u0006\u0005\bÌ\u0001\u0010\u0012J\u0018\u0010Í\u0001\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u0013¢\u0006\u0006\bÍ\u0001\u0010\u0089\u0001J\u001a\u0010Ð\u0001\u001a\u00020\u000e2\b\u0010Ï\u0001\u001a\u00030Î\u0001¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J\u001a\u0010Ó\u0001\u001a\u00020\u000e2\t\u0010Ò\u0001\u001a\u0004\u0018\u00010\u000b¢\u0006\u0005\bÓ\u0001\u0010&J\u0011\u0010Ô\u0001\u001a\u00020\u000eH\u0014¢\u0006\u0005\bÔ\u0001\u0010\u0012J\u0011\u0010Ö\u0001\u001a\u00020\u000eH\u0000¢\u0006\u0005\bÕ\u0001\u0010\u0012R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010×\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010Ø\u0001R\u001d\u0010Ú\u0001\u001a\u00030Ù\u00018\u0006¢\u0006\u0010\n\u0006\bÚ\u0001\u0010Û\u0001\u001a\u0006\bÜ\u0001\u0010Ý\u0001R\u001d\u0010ß\u0001\u001a\u00030Þ\u00018\u0006¢\u0006\u0010\n\u0006\bß\u0001\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001R\u001d\u0010ä\u0001\u001a\u00030ã\u00018\u0006¢\u0006\u0010\n\u0006\bä\u0001\u0010å\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001R\u001d\u0010é\u0001\u001a\u00030è\u00018\u0006¢\u0006\u0010\n\u0006\bé\u0001\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001R\u001d\u0010î\u0001\u001a\u00030í\u00018\u0006¢\u0006\u0010\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001R\u001d\u0010ó\u0001\u001a\u00030ò\u00018\u0006¢\u0006\u0010\n\u0006\bó\u0001\u0010ô\u0001\u001a\u0006\bõ\u0001\u0010ö\u0001R\u001d\u0010ø\u0001\u001a\u00030÷\u00018\u0006¢\u0006\u0010\n\u0006\bø\u0001\u0010ù\u0001\u001a\u0006\bú\u0001\u0010û\u0001R\u001d\u0010ý\u0001\u001a\u00030ü\u00018\u0006¢\u0006\u0010\n\u0006\bý\u0001\u0010þ\u0001\u001a\u0006\bÿ\u0001\u0010\u0080\u0002R.\u0010\u0082\u0002\u001a\u0017\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0081\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R<\u0010\u0085\u0002\u001a%\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0084\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0002\u0010\u0086\u0002R\u001f\u0010\u0089\u0002\u001a\n\u0012\u0005\u0012\u00030\u0088\u00020\u0087\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u008a\u0002R'\u0010\u008c\u0002\u001a\n\u0012\u0005\u0012\u00030\u0088\u00020\u008b\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008c\u0002\u0010\u008d\u0002\u001a\u0006\b\u008e\u0002\u0010\u008f\u0002R\u001f\u0010\u0092\u0002\u001a\n\u0012\u0005\u0012\u00030\u0091\u00020\u0090\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0093\u0002R$\u0010\u0095\u0002\u001a\n\u0012\u0005\u0012\u00030\u0091\u00020\u0094\u00028\u0006¢\u0006\u0010\n\u0006\b\u0095\u0002\u0010\u0096\u0002\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002R \u0010\u0099\u0002\u001a\u00030\u009a\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0099\u0002\u0010\u009a\u0002\u001a\u0006\b\u009b\u0002\u0010\u009c\u0002R \u0010\u009d\u0002\u001a\u00030·\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009d\u0002\u0010\u009e\u0002\u001a\u0006\b\u009f\u0002\u0010 \u0002R\u0018\u0010¢\u0002\u001a\u00030¡\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0002\u0010£\u0002R\u0019\u0010¤\u0002\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0002\u0010¥\u0002R$\u0010§\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00180¦\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0002\u0010¨\u0002R%\u0010ª\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0005\u0012\u00030©\u00020¦\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0002\u0010¨\u0002R%\u0010«\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0005\u0012\u00030©\u00020¦\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0002\u0010¨\u0002R$\u0010¬\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020u0¦\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0002\u0010¨\u0002R!\u0010²\u0002\u001a\u00030\u00ad\u00028VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b®\u0002\u0010¯\u0002\u001a\u0006\b°\u0002\u0010±\u0002R-\u0010³\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0H8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b³\u0002\u0010´\u0002\u001a\u0006\bµ\u0002\u0010¶\u0002R\u001b\u0010·\u0002\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0002\u0010¸\u0002R\u001c\u0010¹\u0002\u001a\u0005\u0018\u00010©\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0002\u0010º\u0002R\u0019\u0010»\u0002\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0002\u0010¼\u0002R\u001b\u0010½\u0002\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0002\u0010¾\u0002R\u001b\u0010¿\u0002\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0002\u0010¾\u0002R\u001b\u0010À\u0002\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0002\u0010¾\u0002R\u001b\u0010Á\u0002\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0002\u0010¾\u0002R\u001b\u0010Â\u0002\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0002\u0010¾\u0002R \u0010Ä\u0002\u001a\u00030Ã\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÄ\u0002\u0010Å\u0002\u001a\u0006\bÆ\u0002\u0010Ç\u0002R\u0019\u0010È\u0002\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0002\u0010É\u0002R'\u0010Ê\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010¨\u0002R\u001c\u0010Ë\u0002\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0002\u0010\u009a\u0002R\u0018\u0010Í\u0002\u001a\u00030Ì\u00028\u0002X\u0082D¢\u0006\b\n\u0006\bÍ\u0002\u0010Î\u0002R&\u0010Ï\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0012\u0005\u0012\u00030Ì\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0002\u0010¨\u0002R\u001b\u0010Ð\u0002\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0002\u0010¾\u0002R\u001b\u0010Ñ\u0002\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0002\u0010¾\u0002R\u0019\u0010Ò\u0002\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0002\u0010¼\u0002R8\u0010Õ\u0002\u001a\t\u0012\u0004\u0012\u00020\u000b0Ó\u00022\u000e\u0010Ô\u0002\u001a\t\u0012\u0004\u0012\u00020\u000b0Ó\u00028\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bÕ\u0002\u0010Ö\u0002\u001a\u0006\b×\u0002\u0010Ø\u0002R\u001c\u0010Ú\u0002\u001a\u0005\u0018\u00010Ù\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0002\u0010Û\u0002R\u0018\u0010¶\u0001\u001a\u00030Ü\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bÝ\u0002\u0010Þ\u0002R\u0016\u0010A\u001a\u00020@8BX\u0082\u0004¢\u0006\b\u001a\u0006\bß\u0002\u0010à\u0002R\u0018\u0010ä\u0002\u001a\u00030á\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bâ\u0002\u0010ã\u0002R\u0016\u0010S\u001a\u00020R8BX\u0082\u0004¢\u0006\b\u001a\u0006\bå\u0002\u0010æ\u0002R\u0018\u0010ê\u0002\u001a\u00030ç\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bè\u0002\u0010é\u0002¨\u0006í\u0002"}, d2 = {"Lcom/paytm/sprint/sdk/SprintScreenViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lcom/paytm/sprint/sdk/SprintScreenController;", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderReactiveStreamController;", "Lcom/paytm/sprint/sdk/sdui/dependencies/SprintScreenDependencies;", "dependencies", "Lcom/paytm/sprint/sdk/monitoring/SprintScreenMonitor;", "monitor", "<init>", "(Lcom/paytm/sprint/sdk/sdui/dependencies/SprintScreenDependencies;Lcom/paytm/sprint/sdk/monitoring/SprintScreenMonitor;)V", "", "", "", "allState", "", "syncStateToBindsValue", "(Ljava/util/Map;)V", "reapplyStateToBindsAfterDataReplace", "()V", "", "bumpDataProviderDocumentEpoch", "rebuildBindsFromCanonicalAndHost", "(Z)V", "jsonString", "Lkotlinx/serialization/json/JsonObject;", "parseJsonObjectOrEmpty", "(Ljava/lang/String;)Lkotlinx/serialization/json/JsonObject;", "Lcom/paytm/sprint/sdk/network/SprintResponseSource;", "source", "applyCanonicalDataJsonString", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/network/SprintResponseSource;)V", "raw", "Lcom/paytm/sprint/sdk/network/SprintDocumentType;", "type", "applyResponseInterceptors", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/network/SprintDocumentType;Lcom/paytm/sprint/sdk/network/SprintResponseSource;)Ljava/lang/String;", "namespace", "requireValidHostNamespace", "(Ljava/lang/String;)V", "normalizedStoreAt", "hostNamespaceFlowBindKey", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "cancelHostNamespaceFlowBindsForNamespace", "cancelAllHostNamespaceFlowBinds", "sourceKey", "method", "reactiveDataProviderJobKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "cancelAllReactiveDataProviderStreams", "Lcom/paytm/sprint/sdk/SprintModel;", "model", "seedSafeAreaTopFromModelExtras", "(Lcom/paytm/sprint/sdk/SprintModel;)V", "executeLoadFlow", "(Lcom/paytm/sprint/sdk/SprintModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeRetryFlow", "executeDataReloadFlow", OAuthDataProviderImpl.IS_DARK_MODE, "Lkotlin/Pair;", "Lcom/paytm/sprint/sdk/cache/CacheType;", "fetchDataJsonForReload", "(Lcom/paytm/sprint/sdk/SprintModel;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasDataUrl", "executeNetworkCycle", "Lcom/paytm/sprint/sdk/sdui/dependencies/CacheService;", "cacheService", "", "timeoutMs", "Lcom/paytm/sprint/sdk/CacheCycleResult;", "fetchCacheCycle", "(Lcom/paytm/sprint/sdk/SprintModel;ZLcom/paytm/sprint/sdk/sdui/dependencies/CacheService;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/paytm/sprint/sdk/ResponseResult;", "Lcom/paytm/sprint/sdk/cache/CacheDataResponse;", "fetcher", "fetchCacheComponent", "(Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ScanNPayPaymentsConstants.BODY, "jsonBodyIsValid", "(Ljava/lang/String;)Z", "Lcom/paytm/sprint/sdk/sdui/dependencies/HttpClient;", "httpClient", "Lcom/paytm/sprint/sdk/NetworkCycleResult;", "fetchNetworkCycle", "(Lcom/paytm/sprint/sdk/SprintModel;ZLcom/paytm/sprint/sdk/sdui/dependencies/HttpClient;Lcom/paytm/sprint/sdk/sdui/dependencies/CacheService;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isLayout", "Lcom/paytm/sprint/sdk/NetworkErrorType;", "fetchNetworkComponent", "(Lcom/paytm/sprint/sdk/SprintModel;ZLcom/paytm/sprint/sdk/sdui/dependencies/HttpClient;Lcom/paytm/sprint/sdk/sdui/dependencies/CacheService;JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "warmCacheFromNetwork", "backgroundRefreshKey", "(Lcom/paytm/sprint/sdk/SprintModel;Z)Ljava/lang/String;", "result", "applyCacheResult", "(Lcom/paytm/sprint/sdk/CacheCycleResult;Z)V", "applyNetworkPartialSuccess", "(Lcom/paytm/sprint/sdk/NetworkCycleResult;Lcom/paytm/sprint/sdk/SprintModel;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyNetworkFailure", "(Lcom/paytm/sprint/sdk/NetworkCycleResult;Z)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "handleNetworkException", "(Ljava/lang/Exception;Z)V", "handleCacheException", "(Lcom/paytm/sprint/sdk/SprintModel;ZLjava/lang/Exception;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "layoutJson", "parseAndSetComponent", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/network/SprintResponseSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureBundlesForCurrentTree", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", p497q7.SFMiYa.FILTER_TYPE_TREE, "launchPrefetch", "(Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;)V", "Lkotlinx/serialization/json/JsonElement;", "data", "ensureBundlesForTree", "(Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Lkotlinx/serialization/json/JsonElement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "component", "logRenderCycle", "dataJson", "parseAndSetTheme", "refreshChrome", "Lcom/paytm/sprint/sdk/SprintScreenChrome;", "resolveChrome", "()Lcom/paytm/sprint/sdk/SprintScreenChrome;", "candidate", "bestEffortResolveColorString", "(Ljava/lang/String;)Ljava/lang/String;", "renderSource", "setRenderSourceState", "isLocalOnly", "(Lcom/paytm/sprint/sdk/SprintModel;Z)Z", "currentLayoutJson", "(Z)Ljava/lang/String;", "currentDataJson", "localOnly", "inline", "shouldRenderFromCache", "(ZZZ)Z", "hasValidCache", "(Z)Z", "cacheSucceeded", "shouldShowError", "errorType", "generateErrorMessage", "(Lcom/paytm/sprint/sdk/NetworkCycleResult;Lcom/paytm/sprint/sdk/NetworkErrorType;Z)Ljava/lang/String;", "resetState", "", "getErrorType", "(Ljava/lang/Throwable;)Lcom/paytm/sprint/sdk/NetworkErrorType;", "Lcom/paytm/sprint/sdk/sdui/actions/DefaultStateProvider;", "provider", "syncExternalStateNow", "(Lcom/paytm/sprint/sdk/sdui/actions/DefaultStateProvider;)V", "values", "seedStateNow", "observeExternalState", "json", "setHostNamespaceData", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;)V", Item.CTA_URL_TYPE_MAP, "(Ljava/lang/String;Ljava/util/Map;)V", "mergeHostNamespaceData", "setHostNamespaceJson", "(Ljava/lang/String;Ljava/lang/String;)V", "removeHostNamespaceData", "clearHostNamespaceData", "storeAt", "requestDataProviderRevalidation", "actionJson", "dispatchAction", "Lkotlinx/coroutines/flow/HicDZW;", "flow", "distinctUntilChanged", "bindHostNamespaceToDataProviderRevalidation", "(Ljava/lang/String;Lkotlinx/coroutines/flow/HicDZW;Ljava/lang/String;Z)V", "unbindHostNamespaceFlowForDataProviderRevalidation", "Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;", "config", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "bindValue", "Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;", "stream", "snapshotMerged", "registerSingleSourceReactiveStream", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/ResolvedDataProviderConfig;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lcom/paytm/sprint/sdk/delegates/PlatformReactiveJsonStream;Lkotlinx/serialization/json/JsonElement;)V", "loadScreen", "previousModel", "newModel", "reloadDataOnlyIfPossible", "(Lcom/paytm/sprint/sdk/SprintModel;Lcom/paytm/sprint/sdk/SprintModel;)Z", "tryReloadDataOnly", "(Lcom/paytm/sprint/sdk/SprintModel;)Z", "triggerNetworkRefresh", "()Z", "retry", "Lcom/paytm/sprint/sdk/debug/DebugTab;", "tab", "selectDebugTab", "(Lcom/paytm/sprint/sdk/debug/DebugTab;)V", "toggleDebugPanel", "buildDebugBundle", "Lcom/paytm/sprint/sdk/debug/ActionLogEntry;", "entry", "recordActionDispatch", "(Lcom/paytm/sprint/sdk/debug/ActionLogEntry;)V", "hex", "reportResolvedChromeBackground", "onCleared", "onClearedForTest$sprint_sdk_release", "onClearedForTest", "Lcom/paytm/sprint/sdk/sdui/dependencies/SprintScreenDependencies;", "Lcom/paytm/sprint/sdk/monitoring/SprintScreenMonitor;", "Lcom/paytm/sprint/sdk/debug/DebugEventBuffer;", "debugEventBuffer", "Lcom/paytm/sprint/sdk/debug/DebugEventBuffer;", "getDebugEventBuffer", "()Lcom/paytm/sprint/sdk/debug/DebugEventBuffer;", "Lcom/paytm/sprint/sdk/debug/ActionLogBuffer;", "actionDispatchBuffer", "Lcom/paytm/sprint/sdk/debug/ActionLogBuffer;", "getActionDispatchBuffer", "()Lcom/paytm/sprint/sdk/debug/ActionLogBuffer;", "Lcom/paytm/sprint/sdk/debug/BindingTraceBuffer;", "bindingTraceBuffer", "Lcom/paytm/sprint/sdk/debug/BindingTraceBuffer;", "getBindingTraceBuffer", "()Lcom/paytm/sprint/sdk/debug/BindingTraceBuffer;", "Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer;", "resourceTraceBuffer", "Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer;", "getResourceTraceBuffer", "()Lcom/paytm/sprint/sdk/debug/ResourceTraceBuffer;", "Lcom/paytm/sprint/sdk/debug/DataTraceBuffer;", "dataTraceBuffer", "Lcom/paytm/sprint/sdk/debug/DataTraceBuffer;", "getDataTraceBuffer", "()Lcom/paytm/sprint/sdk/debug/DataTraceBuffer;", "Lcom/paytm/sprint/sdk/debug/PaginationTraceBuffer;", "paginationTraceBuffer", "Lcom/paytm/sprint/sdk/debug/PaginationTraceBuffer;", "getPaginationTraceBuffer", "()Lcom/paytm/sprint/sdk/debug/PaginationTraceBuffer;", "Lcom/paytm/sprint/sdk/debug/AnalyticsTraceBuffer;", "analyticsTraceBuffer", "Lcom/paytm/sprint/sdk/debug/AnalyticsTraceBuffer;", "getAnalyticsTraceBuffer", "()Lcom/paytm/sprint/sdk/debug/AnalyticsTraceBuffer;", "Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer;", "renderTraceBuffer", "Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer;", "getRenderTraceBuffer", "()Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer;", "Lkotlin/Function2;", "jqlErrorSink", "Lkotlin/jvm/functions/Function2;", "Lkotlin/Function4;", "droppedActionSink", "Lkotlin/jvm/functions/Function4;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lcom/paytm/sprint/sdk/SprintScreenUiState;", "_uiState", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lkotlinx/coroutines/flow/CWlPQz9u;", "uiState", "Lkotlinx/coroutines/flow/CWlPQz9u;", "getUiState", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "Lkotlinx/coroutines/flow/AliKj1I;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "_hostActionRequests", "Lkotlinx/coroutines/flow/AliKj1I;", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "hostActionRequests", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "getHostActionRequests", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "stateProvider", "Lcom/paytm/sprint/sdk/sdui/actions/DefaultStateProvider;", "getStateProvider", "()Lcom/paytm/sprint/sdk/sdui/actions/DefaultStateProvider;", "bindsValue", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "getBindsValue", "()Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "LDb/AAnYcst;", "bindJson", "LDb/AAnYcst;", "canonicalDataRoot", "Lkotlinx/serialization/json/JsonObject;", "", "hostDataByNamespace", "Ljava/util/Map;", "Lkotlinx/coroutines/IDClkQ0;", "hostNamespaceFlowBindJobs", "reactiveDataProviderJobs", "lastAppliedReactiveMergeByKey", "Lcom/paytm/sprint/sdk/analytics/AnalyticsEngine;", "analyticsEngine$delegate", "Lkotlin/Lazy;", "getAnalyticsEngine", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsEngine;", "analyticsEngine", "jqlResolver", "Lkotlin/jvm/functions/Function1;", "getJqlResolver", "()Lkotlin/jvm/functions/Function1;", "currentModel", "Lcom/paytm/sprint/sdk/SprintModel;", "loadJob", "Lkotlinx/coroutines/IDClkQ0;", "pendingDeferredNetwork", "Z", "cacheLayoutJson", "Ljava/lang/String;", "cacheDataJson", "networkLayoutJson", "networkDataJson", "lastParsedHash", "Lcom/paytm/sprint/sdk/SprintScreenStateHolder;", "stateHolder", "Lcom/paytm/sprint/sdk/SprintScreenStateHolder;", "getStateHolder", "()Lcom/paytm/sprint/sdk/SprintScreenStateHolder;", "lastSyncedVersion", "J", "seededExternalState", "observedExternalProvider", "", "maxBundleResolutionPasses", "I", "currentBundleVersions", "layoutChromeBackground", "dataThemeBackgroundExplicit", "initialStateApplied", "", "value", "appliedInitialStateKeys", "Ljava/util/Set;", "getAppliedInitialStateKeys", "()Ljava/util/Set;", "Lcom/paytm/sprint/sdk/SprintScreenViewModel$PaintedChromeBackground;", "paintedChromeBackground", "Lcom/paytm/sprint/sdk/SprintScreenViewModel$PaintedChromeBackground;", "Lcom/paytm/sprint/sdk/SprintConfig;", "getConfig", "()Lcom/paytm/sprint/sdk/SprintConfig;", "getCacheService", "()Lcom/paytm/sprint/sdk/sdui/dependencies/CacheService;", "Lcom/paytm/sprint/sdk/sdui/dependencies/ComponentCacheService;", "getComponentCache", "()Lcom/paytm/sprint/sdk/sdui/dependencies/ComponentCacheService;", "componentCache", "getHttpClient", "()Lcom/paytm/sprint/sdk/sdui/dependencies/HttpClient;", "Lcom/paytm/sprint/sdk/sdui/dependencies/LayoutParser;", "getLayoutParser", "()Lcom/paytm/sprint/sdk/sdui/dependencies/LayoutParser;", "layoutParser", "Companion", "PaintedChromeBackground", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintScreenViewModel extends androidx.lifecycle.Q5YIo implements SprintScreenController, DataProviderReactiveStreamController {
    private final kotlinx.coroutines.flow.AliKj1I _hostActionRequests;
    private final kotlinx.coroutines.flow.ItX6BnZf _uiState;
    private final ActionLogBuffer actionDispatchBuffer;

    /* JADX INFO: renamed from: analyticsEngine$delegate, reason: from kotlin metadata */
    private final Lazy analyticsEngine;
    private final AnalyticsTraceBuffer analyticsTraceBuffer;
    private Set<String> appliedInitialStateKeys;
    private final Db.AAnYcst bindJson;
    private final BindingTraceBuffer bindingTraceBuffer;
    private final BindsValue bindsValue;
    private String cacheDataJson;
    private String cacheLayoutJson;
    private JsonObject canonicalDataRoot;
    private Map<String, Integer> currentBundleVersions;
    private SprintModel currentModel;
    private String dataThemeBackgroundExplicit;
    private final DataTraceBuffer dataTraceBuffer;
    private final DebugEventBuffer debugEventBuffer;
    private final SprintScreenDependencies dependencies;
    private Function4<? super String, ? super String, ? super String, ? super String, Unit> droppedActionSink;
    private final kotlinx.coroutines.flow.Qq2TyU2J hostActionRequests;
    private final Map<String, JsonObject> hostDataByNamespace;
    private final Map<String, kotlinx.coroutines.IDClkQ0> hostNamespaceFlowBindJobs;
    private boolean initialStateApplied;
    private Function2<? super String, ? super String, Unit> jqlErrorSink;
    private final Function1<String, String> jqlResolver;
    private final Map<String, JsonElement> lastAppliedReactiveMergeByKey;
    private String lastParsedHash;
    private long lastSyncedVersion;
    private String layoutChromeBackground;
    private kotlinx.coroutines.IDClkQ0 loadJob;
    private final int maxBundleResolutionPasses;
    private final SprintScreenMonitor monitor;
    private String networkDataJson;
    private String networkLayoutJson;
    private DefaultStateProvider observedExternalProvider;
    private final PaginationTraceBuffer paginationTraceBuffer;
    private PaintedChromeBackground paintedChromeBackground;
    private boolean pendingDeferredNetwork;
    private final Map<String, kotlinx.coroutines.IDClkQ0> reactiveDataProviderJobs;
    private final RenderTraceBuffer renderTraceBuffer;
    private final ResourceTraceBuffer resourceTraceBuffer;
    private Map<String, ? extends Object> seededExternalState;
    private final SprintScreenStateHolder stateHolder;
    private final DefaultStateProvider stateProvider;
    private final kotlinx.coroutines.flow.CWlPQz9u uiState;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex hostNamespaceRegex = new Regex("^[a-zA-Z_][a-zA-Z0-9_]*$");

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$1", f = "SprintScreenViewModel.kt", i = {}, l = {368}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SprintScreenViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ComponentCacheService componentCache = SprintScreenViewModel.this.getComponentCache();
                int componentCacheSize = SprintScreenViewModel.this.getConfig().getComponentCacheSize();
                this.label = 1;
                if (componentCache.initialize(componentCacheSize, this) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$2", f = "SprintScreenViewModel.kt", i = {}, l = {371}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SprintScreenViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.CWlPQz9u stateVersion = SprintScreenViewModel.this.getStateProvider().getStateVersion();
                final SprintScreenViewModel sprintScreenViewModel = SprintScreenViewModel.this;
                kotlinx.coroutines.flow.JQAVH jqavh = new kotlinx.coroutines.flow.JQAVH() { // from class: com.paytm.sprint.sdk.SprintScreenViewModel.2.1
                    @Override // kotlinx.coroutines.flow.JQAVH
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).longValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(long j10, Continuation<? super Unit> continuation) {
                        if (j10 != sprintScreenViewModel.lastSyncedVersion) {
                            sprintScreenViewModel.lastSyncedVersion = j10;
                            SprintScreenViewModel sprintScreenViewModel2 = sprintScreenViewModel;
                            sprintScreenViewModel2.syncStateToBindsValue(sprintScreenViewModel2.getStateProvider().getAll());
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (stateVersion.collect(jqavh, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/paytm/sprint/sdk/SprintScreenViewModel$Companion;", "", "<init>", "()V", "hostNamespaceRegex", "Lkotlin/text/Regex;", "toJsonElement", "Lkotlinx/serialization/json/JsonElement;", "value", "countComponents", "", "component", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int countComponents(LayoutComponent component) {
            int iCountComponents;
            int iCountComponents2;
            int iCountComponents3;
            if (component == null) {
                return 0;
            }
            int iCountComponents4 = 1;
            if (component instanceof LayoutComponent.Column) {
                Iterator<T> it2 = ((LayoutComponent.Column) component).getChildren().iterator();
                while (it2.hasNext()) {
                    iCountComponents4 += SprintScreenViewModel.INSTANCE.countComponents((LayoutComponent) it2.next());
                }
                return iCountComponents4;
            }
            if (component instanceof LayoutComponent.Row) {
                Iterator<T> it3 = ((LayoutComponent.Row) component).getChildren().iterator();
                while (it3.hasNext()) {
                    iCountComponents4 += SprintScreenViewModel.INSTANCE.countComponents((LayoutComponent) it3.next());
                }
                return iCountComponents4;
            }
            if (component instanceof LayoutComponent.Box) {
                Iterator<T> it4 = ((LayoutComponent.Box) component).getChildren().iterator();
                while (it4.hasNext()) {
                    iCountComponents4 += SprintScreenViewModel.INSTANCE.countComponents((LayoutComponent) it4.next());
                }
                return iCountComponents4;
            }
            if (component instanceof LayoutComponent.Card) {
                Iterator<T> it5 = ((LayoutComponent.Card) component).getChildren().iterator();
                while (it5.hasNext()) {
                    iCountComponents4 += SprintScreenViewModel.INSTANCE.countComponents((LayoutComponent) it5.next());
                }
                return iCountComponents4;
            }
            if (component instanceof LayoutComponent.LazyList) {
                LayoutComponent.LazyList lazyList = (LayoutComponent.LazyList) component;
                int iCountComponents5 = countComponents(lazyList.getItemTemplate()) + 1;
                Iterator<T> it6 = lazyList.getItemTemplates().values().iterator();
                while (it6.hasNext()) {
                    iCountComponents5 += SprintScreenViewModel.INSTANCE.countComponents((LayoutComponent) it6.next());
                }
                iCountComponents2 = iCountComponents5 + countComponents(lazyList.getEmptyView());
                iCountComponents3 = countComponents(lazyList.getLoadingView());
            } else {
                if (!(component instanceof LayoutComponent.LazyGrid)) {
                    if (component instanceof LayoutComponent.Dialog) {
                        iCountComponents = countComponents(((LayoutComponent.Dialog) component).getContent());
                    } else {
                        if (!(component instanceof LayoutComponent.BottomSheet)) {
                            if (component instanceof LayoutComponent.Tabs) {
                                Iterator<T> it7 = ((LayoutComponent.Tabs) component).getContent().iterator();
                                while (it7.hasNext()) {
                                    iCountComponents4 += SprintScreenViewModel.INSTANCE.countComponents((LayoutComponent) it7.next());
                                }
                            }
                            return iCountComponents4;
                        }
                        iCountComponents = countComponents(((LayoutComponent.BottomSheet) component).getContent());
                    }
                    return iCountComponents + 1;
                }
                LayoutComponent.LazyGrid lazyGrid = (LayoutComponent.LazyGrid) component;
                int iCountComponents6 = countComponents(lazyGrid.getItemTemplate()) + 1;
                Iterator<T> it8 = lazyGrid.getItemTemplates().values().iterator();
                while (it8.hasNext()) {
                    iCountComponents6 += SprintScreenViewModel.INSTANCE.countComponents((LayoutComponent) it8.next());
                }
                iCountComponents2 = iCountComponents6 + countComponents(lazyGrid.getEmptyView());
                iCountComponents3 = countComponents(lazyGrid.getLoadingView());
            }
            return iCountComponents2 + iCountComponents3;
        }

        public final JsonElement toJsonElement(Object value) {
            if (value instanceof String) {
                return Db.JQAVH.eLbhX59K((String) value);
            }
            if (value instanceof Number) {
                return Db.JQAVH.aXYSYCVY((Number) value);
            }
            if (value instanceof Boolean) {
                return Db.JQAVH.eszJ2B0a((Boolean) value);
            }
            if (!(value instanceof Map)) {
                if (!(value instanceof List)) {
                    return value == null ? JsonNull.INSTANCE : Db.JQAVH.eLbhX59K(value.toString());
                }
                Iterable iterable = (Iterable) value;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    arrayList.add(SprintScreenViewModel.INSTANCE.toJsonElement(it2.next()));
                }
                return new JsonArray(arrayList);
            }
            Map map = (Map) value;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(String.valueOf(entry.getKey()), entry.getValue());
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                linkedHashMap2.put(entry2.getKey(), SprintScreenViewModel.INSTANCE.toJsonElement(entry2.getValue()));
            }
            return new JsonObject(linkedHashMap2);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/paytm/sprint/sdk/SprintScreenViewModel$PaintedChromeBackground;", "", "candidate", "", OAuthDataProviderImpl.IS_DARK_MODE, "", "hex", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getCandidate", "()Ljava/lang/String;", "()Z", "getHex", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PaintedChromeBackground {
        private final String candidate;
        private final String hex;
        private final boolean isDarkMode;

        public PaintedChromeBackground(String candidate, boolean z10, String str) {
            Intrinsics.checkNotNullParameter(candidate, "candidate");
            this.candidate = candidate;
            this.isDarkMode = z10;
            this.hex = str;
        }

        public static /* synthetic */ PaintedChromeBackground copy$default(PaintedChromeBackground paintedChromeBackground, String str, boolean z10, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = paintedChromeBackground.candidate;
            }
            if ((i10 & 2) != 0) {
                z10 = paintedChromeBackground.isDarkMode;
            }
            if ((i10 & 4) != 0) {
                str2 = paintedChromeBackground.hex;
            }
            return paintedChromeBackground.copy(str, z10, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCandidate() {
            return this.candidate;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsDarkMode() {
            return this.isDarkMode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHex() {
            return this.hex;
        }

        public final PaintedChromeBackground copy(String candidate, boolean isDarkMode, String hex) {
            Intrinsics.checkNotNullParameter(candidate, "candidate");
            return new PaintedChromeBackground(candidate, isDarkMode, hex);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaintedChromeBackground)) {
                return false;
            }
            PaintedChromeBackground paintedChromeBackground = (PaintedChromeBackground) other;
            return Intrinsics.areEqual(this.candidate, paintedChromeBackground.candidate) && this.isDarkMode == paintedChromeBackground.isDarkMode && Intrinsics.areEqual(this.hex, paintedChromeBackground.hex);
        }

        public final String getCandidate() {
            return this.candidate;
        }

        public final String getHex() {
            return this.hex;
        }

        public int hashCode() {
            int iHashCode = ((this.candidate.hashCode() * 31) + Boolean.hashCode(this.isDarkMode)) * 31;
            String str = this.hex;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final boolean isDarkMode() {
            return this.isDarkMode;
        }

        public String toString() {
            return "PaintedChromeBackground(candidate=" + this.candidate + UMYqOM.GIYqw + this.isDarkMode + ", hex=" + this.hex + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RenderCycle.values().length];
            try {
                iArr[RenderCycle.CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RenderCycle.NETWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RenderCycle.COMPLETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$applyNetworkPartialSuccess$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel", f = "SprintScreenViewModel.kt", i = {0, 0, 0, 0, 0}, l = {1578, 1582}, m = "applyNetworkPartialSuccess", n = {"this", "result", "model", "hasDataUrl", OAuthDataProviderImpl.IS_DARK_MODE}, s = {"L$0", "L$1", "L$2", "Z$0", "I$0"})
    public static final class C24501 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C24501(Continuation<? super C24501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SprintScreenViewModel.this.applyNetworkPartialSuccess(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$bindHostNamespaceToDataProviderRevalidation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$bindHostNamespaceToDataProviderRevalidation$1", f = "SprintScreenViewModel.kt", i = {}, l = {663}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24511 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $namespace;
        final /* synthetic */ String $normalizedStoreAt;
        final /* synthetic */ kotlinx.coroutines.flow.HicDZW $source;
        int label;
        final /* synthetic */ SprintScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24511(kotlinx.coroutines.flow.HicDZW hicDZW, SprintScreenViewModel sprintScreenViewModel, String str, String str2, Continuation<? super C24511> continuation) {
            super(2, continuation);
            this.$source = hicDZW;
            this.this$0 = sprintScreenViewModel;
            this.$namespace = str;
            this.$normalizedStoreAt = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C24511(this.$source, this.this$0, this.$namespace, this.$normalizedStoreAt, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZW = this.$source;
                final SprintScreenViewModel sprintScreenViewModel = this.this$0;
                final String str = this.$namespace;
                final String str2 = this.$normalizedStoreAt;
                kotlinx.coroutines.flow.JQAVH jqavh = new kotlinx.coroutines.flow.JQAVH() { // from class: com.paytm.sprint.sdk.SprintScreenViewModel.bindHostNamespaceToDataProviderRevalidation.1.1
                    @Override // kotlinx.coroutines.flow.JQAVH
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Map<String, ? extends Object>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Map<String, ? extends Object> map, Continuation<? super Unit> continuation) {
                        sprintScreenViewModel.setHostNamespaceData(str, map);
                        sprintScreenViewModel.requestDataProviderRevalidation(str2);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (hicDZW.collect(jqavh, this) == coroutine_suspended) {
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
            return ((C24511) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$ensureBundlesForTree$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel", f = "SprintScreenViewModel.kt", i = {0, 0, 0, 0, 0}, l = {1828}, m = "ensureBundlesForTree", n = {"this", "data", "allNeeded", "newly", "pass"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
    public static final class C24521 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C24521(Continuation<? super C24521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SprintScreenViewModel.this.ensureBundlesForTree(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$ensureBundlesForTree$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "Lcom/paytm/sprint/sdk/template/LoadState;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$ensureBundlesForTree$2", f = "SprintScreenViewModel.kt", i = {}, l = {1831}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24532 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super List<? extends LoadState>>, Object> {
        final /* synthetic */ Ref.ObjectRef<Set<String>> $newly;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SprintScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24532(Ref.ObjectRef<Set<String>> objectRef, SprintScreenViewModel sprintScreenViewModel, Continuation<? super C24532> continuation) {
            super(2, continuation);
            this.$newly = objectRef;
            this.this$0 = sprintScreenViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C24532 c24532 = new C24532(this.$newly, this.this$0, continuation);
            c24532.L$0 = obj;
            return c24532;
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
            kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
            Set<String> set = this.$newly.element;
            SprintScreenViewModel sprintScreenViewModel = this.this$0;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
            Iterator<T> it2 = set.iterator();
            while (it2.hasNext()) {
                arrayList.add(kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new SprintScreenViewModel$ensureBundlesForTree$2$1$1((String) it2.next(), sprintScreenViewModel, null), 3, null));
            }
            this.label = 1;
            Object objEszJ2B0a = kotlinx.coroutines.XbU7b.eszJ2B0a(arrayList, this);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<? extends LoadState>> continuation) {
            return ((C24532) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$executeDataReloadFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel", f = "SprintScreenViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2}, l = {1122, 1139, 1142}, m = "executeDataReloadFlow", n = {"this", "model", "startTime", OAuthDataProviderImpl.IS_DARK_MODE, "this", "model", "json", "dataCacheType", OAuthDataProviderImpl.IS_DARK_MODE, "this", "dataCacheType"}, s = {"L$0", "L$1", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1"})
    public static final class C24541 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C24541(Continuation<? super C24541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SprintScreenViewModel.this.executeDataReloadFlow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$executeLoadFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel", f = "SprintScreenViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {992, 1018, 1074, 1091}, m = "executeLoadFlow", n = {"this", "model", "isInlineData", "hasDataUrl", "localOnly", "this", "model", "isInlineData", "hasDataUrl", "localOnly", "this", "model", "hasDataUrl", "localOnly"}, s = {"L$0", "L$1", "I$0", "I$1", "Z$0", "L$0", "L$1", "I$0", "I$1", "Z$0", "L$0", "L$1", "I$0", "Z$0"})
    public static final class C24551 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C24551(Continuation<? super C24551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SprintScreenViewModel.this.executeLoadFlow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$executeLoadFlow$26, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$executeLoadFlow$26", f = "SprintScreenViewModel.kt", i = {}, l = {1056}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass26 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $hasDataUrl;
        final /* synthetic */ SprintModel $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass26(SprintModel sprintModel, boolean z10, Continuation<? super AnonymousClass26> continuation) {
            super(1, continuation);
            this.$model = sprintModel;
            this.$hasDataUrl = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SprintScreenViewModel.this.new AnonymousClass26(this.$model, this.$hasDataUrl, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SprintScreenViewModel sprintScreenViewModel = SprintScreenViewModel.this;
                SprintModel sprintModel = this.$model;
                boolean z10 = this.$hasDataUrl;
                this.label = 1;
                if (sprintScreenViewModel.warmCacheFromNetwork(sprintModel, z10, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass26) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$executeNetworkCycle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel", f = "SprintScreenViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 6, 6}, l = {1202, 1204, 1235, 1236, 1240, 1241, 1242}, m = "executeNetworkCycle", n = {"this", "model", "preservedScroll", "hasDataUrl", "this", "model", "preservedScroll", "preservedFocus", "hasDataUrl", "this", "preservedScroll", "preservedFocus", "result", "hasDataUrl", "this", "preservedScroll", "preservedFocus", "result", "hasDataUrl", "this", "preservedScroll", "preservedFocus", "hasDataUrl", "this", "preservedFocus", "hasDataUrl", "this", "hasDataUrl"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "Z$0", "L$0", "Z$0"})
    public static final class C24561 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C24561(Continuation<? super C24561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SprintScreenViewModel.this.executeNetworkCycle(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$fetchCacheComponent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel", f = "SprintScreenViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {1312, 1314}, m = "fetchCacheComponent", n = {"this", "url", "startTime", "this", "url", "startTime"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0"})
    public static final class C24571 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C24571(Continuation<? super C24571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SprintScreenViewModel.this.fetchCacheComponent(null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$fetchCacheComponent$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/paytm/sprint/sdk/cache/CacheType;", "response", "Lcom/paytm/sprint/sdk/cache/CacheDataResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$fetchCacheComponent$2", f = "SprintScreenViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24582 extends SuspendLambda implements Function2<CacheDataResponse, Continuation<? super Pair<? extends String, ? extends CacheType>>, Object> {
        final /* synthetic */ long $duration;
        final /* synthetic */ String $url;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24582(String str, long j10, Continuation<? super C24582> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$duration = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C24582 c24582 = SprintScreenViewModel.this.new C24582(this.$url, this.$duration, continuation);
            c24582.L$0 = obj;
            return c24582;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CacheDataResponse cacheDataResponse, Continuation<? super Pair<String, ? extends CacheType>> continuation) {
            return ((C24582) create(cacheDataResponse, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CacheDataResponse cacheDataResponse = (CacheDataResponse) this.L$0;
            SprintScreenViewModel.this.monitor.logCacheFetch(this.$url, cacheDataResponse.getJsonBody().length() > 0, this.$duration, cacheDataResponse.getCacheType());
            if (cacheDataResponse.getJsonBody().length() == 0) {
                return TuplesKt.to(null, null);
            }
            if (SprintScreenViewModel.this.jsonBodyIsValid(cacheDataResponse.getJsonBody())) {
                return TuplesKt.to(cacheDataResponse.getJsonBody(), cacheDataResponse.getCacheType());
            }
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            String str = this.$url;
            SprintLogger.Level level = SprintLogger.Level.DEBUG;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "SprintVM", "fetchCacheComponent: invalid JSON in cache — url=" + str);
            }
            return TuplesKt.to(null, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CacheDataResponse cacheDataResponse, Continuation<? super Pair<? extends String, ? extends CacheType>> continuation) {
            return invoke2(cacheDataResponse, (Continuation<? super Pair<String, ? extends CacheType>>) continuation);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$fetchCacheComponent$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/paytm/sprint/sdk/cache/CacheType;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$fetchCacheComponent$3", f = "SprintScreenViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<Throwable, Continuation<? super Pair<? extends String, ? extends CacheType>>, Object> {
        final /* synthetic */ long $duration;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, long j10, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$duration = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SprintScreenViewModel.this.new AnonymousClass3(this.$url, this.$duration, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Throwable th2, Continuation<? super Pair<? extends String, ? extends CacheType>> continuation) {
            return invoke2(th2, (Continuation<? super Pair<String, ? extends CacheType>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SprintScreenViewModel.this.monitor.logCacheFetch(this.$url, false, this.$duration, null);
            return TuplesKt.to(null, null);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Throwable th2, Continuation<? super Pair<String, ? extends CacheType>> continuation) {
            return ((AnonymousClass3) create(th2, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$fetchCacheCycle$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lcom/paytm/sprint/sdk/CacheCycleResult;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lcom/paytm/sprint/sdk/CacheCycleResult;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$fetchCacheCycle$2", f = "SprintScreenViewModel.kt", i = {0, 0, 1, 1}, l = {1286, 1287}, m = "invokeSuspend", n = {"dataDeferred", "startTime", "layoutResult", "startTime"}, s = {"L$0", "J$0", "L$0", "J$0"})
    public static final class C24592 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super CacheCycleResult>, Object> {
        final /* synthetic */ CacheService $cacheService;
        final /* synthetic */ boolean $hasDataUrl;
        final /* synthetic */ SprintModel $model;
        final /* synthetic */ long $timeoutMs;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24592(boolean z10, SprintModel sprintModel, long j10, CacheService cacheService, Continuation<? super C24592> continuation) {
            super(2, continuation);
            this.$hasDataUrl = z10;
            this.$model = sprintModel;
            this.$timeoutMs = j10;
            this.$cacheService = cacheService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C24592 c24592 = SprintScreenViewModel.this.new C24592(this.$hasDataUrl, this.$model, this.$timeoutMs, this.$cacheService, continuation);
            c24592.L$0 = obj;
            return c24592;
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:33:0x00da  */
        /* JADX WARN: Code duplicated, block: B:36:0x00e0 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:37:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:38:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:40:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:41:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:44:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:45:0x0104  */
        /* JADX WARN: Code duplicated, block: B:48:0x010e  */
        /* JADX WARN: Code duplicated, block: B:53:0x011d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objRjljd6i;
            kotlinx.coroutines.ZTkvew3 zTkvew3;
            long j10;
            Pair pair;
            Pair pair2;
            Object objRjljd6i2;
            Pair pair3;
            long j11;
            boolean z10;
            boolean z11;
            String str;
            boolean z12;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                long jCurrentTimeMillis = TimeUtils_androidKt.currentTimeMillis();
                SprintColorDelegate colorDelegate = SprintScreenViewModel.this.getConfig().getColorDelegate();
                boolean zIsDarkMode = colorDelegate != null ? colorDelegate.isDarkMode() : false;
                kotlinx.coroutines.ZTkvew3 zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new SprintScreenViewModel$fetchCacheCycle$2$layoutDeferred$1(SprintScreenViewModel.this, this.$model, this.$timeoutMs, this.$cacheService, zIsDarkMode, null), 3, null);
                kotlinx.coroutines.ZTkvew3 zTkvew3AXYSYCVY2 = this.$hasDataUrl ? kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new SprintScreenViewModel$fetchCacheCycle$2$dataDeferred$1(this.$model, SprintScreenViewModel.this, this.$timeoutMs, this.$cacheService, zIsDarkMode, null), 3, null) : null;
                this.L$0 = zTkvew3AXYSYCVY2;
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                objRjljd6i = zTkvew3AXYSYCVY.rjljd6i(this);
                if (objRjljd6i != coroutine_suspended) {
                    zTkvew3 = zTkvew3AXYSYCVY2;
                    j10 = jCurrentTimeMillis;
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                j10 = this.J$0;
                kotlinx.coroutines.ZTkvew3 zTkvew4 = (kotlinx.coroutines.ZTkvew3) this.L$0;
                ResultKt.throwOnFailure(obj);
                zTkvew3 = zTkvew4;
                objRjljd6i = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j11 = this.J$0;
                Pair pair4 = (Pair) this.L$0;
                ResultKt.throwOnFailure(obj);
                pair3 = pair4;
                objRjljd6i2 = obj;
            }
            pair2 = (Pair) objRjljd6i2;
            pair = pair3;
            j10 = j11;
            long jCurrentTimeMillis2 = TimeUtils_androidKt.currentTimeMillis() - j10;
            if (pair.getFirst() == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (this.$hasDataUrl) {
                if (pair2 != null) {
                    str2 = (String) pair2.getFirst();
                } else {
                    str2 = null;
                }
                if (str2 == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            String str3 = (String) pair.getFirst();
            if (pair2 != null) {
                str = (String) pair2.getFirst();
            } else {
                str = null;
            }
            CacheType cacheType = (CacheType) pair.getSecond();
            CacheType cacheType2 = pair2 != null ? (CacheType) pair2.getSecond() : null;
            if (!z10 || z11) {
                z12 = false;
            } else {
                z12 = true;
            }
            return new CacheCycleResult(str3, str, cacheType, cacheType2, z10, z11, z12, jCurrentTimeMillis2);
            pair = (Pair) objRjljd6i;
            if (zTkvew3 != null) {
                this.L$0 = pair;
                this.J$0 = j10;
                this.label = 2;
                objRjljd6i2 = zTkvew3.rjljd6i(this);
                if (objRjljd6i2 != coroutine_suspended) {
                    long j12 = j10;
                    pair3 = pair;
                    j11 = j12;
                    pair2 = (Pair) objRjljd6i2;
                    pair = pair3;
                    j10 = j11;
                }
                return coroutine_suspended;
            }
            pair2 = null;
            long jCurrentTimeMillis3 = TimeUtils_androidKt.currentTimeMillis() - j10;
            if (pair.getFirst() == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (this.$hasDataUrl) {
                z11 = false;
            } else {
                if (pair2 != null) {
                    str2 = (String) pair2.getFirst();
                } else {
                    str2 = null;
                }
                if (str2 == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            String str4 = (String) pair.getFirst();
            if (pair2 != null) {
                str = (String) pair2.getFirst();
            } else {
                str = null;
            }
            CacheType cacheType3 = (CacheType) pair.getSecond();
            CacheType cacheType4 = pair2 != null ? (CacheType) pair2.getSecond() : null;
            if (z10) {
                z12 = false;
            } else {
                z12 = false;
            }
            return new CacheCycleResult(str4, str, cacheType3, cacheType4, z10, z11, z12, jCurrentTimeMillis3);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super CacheCycleResult> continuation) {
            return ((C24592) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$fetchDataJsonForReload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel", f = "SprintScreenViewModel.kt", i = {0, 0, 0, 1, 1}, l = {1174, 1182}, m = "fetchDataJsonForReload", n = {"this", "model", OAuthDataProviderImpl.IS_DARK_MODE, "this", "netStart"}, s = {"L$0", "L$1", "Z$0", "L$0", "J$0"})
    public static final class C24601 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C24601(Continuation<? super C24601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SprintScreenViewModel.this.fetchDataJsonForReload(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$fetchDataJsonForReload$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/paytm/sprint/sdk/ResponseResult;", "Lcom/paytm/sprint/sdk/cache/CacheDataResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$fetchDataJsonForReload$2", f = "SprintScreenViewModel.kt", i = {}, l = {1175}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24612 extends SuspendLambda implements Function1<Continuation<? super ResponseResult<? extends CacheDataResponse>>, Object> {
        final /* synthetic */ boolean $isDarkMode;
        final /* synthetic */ SprintModel $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24612(SprintModel sprintModel, boolean z10, Continuation<? super C24612> continuation) {
            super(1, continuation);
            this.$model = sprintModel;
            this.$isDarkMode = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SprintScreenViewModel.this.new C24612(this.$model, this.$isDarkMode, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super ResponseResult<? extends CacheDataResponse>> continuation) {
            return invoke2((Continuation<? super ResponseResult<CacheDataResponse>>) continuation);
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
            CacheService cacheService = SprintScreenViewModel.this.getCacheService();
            CacheRequest cacheRequestFromDataConfigWithTheme = CacheRequest.INSTANCE.fromDataConfigWithTheme(this.$model.getData(), this.$isDarkMode);
            this.label = 1;
            Object objFetch = cacheService.fetch(cacheRequestFromDataConfigWithTheme, this);
            return objFetch == coroutine_suspended ? coroutine_suspended : objFetch;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super ResponseResult<CacheDataResponse>> continuation) {
            return ((C24612) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$fetchNetworkComponent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel", f = "SprintScreenViewModel.kt", i = {0, 0, 0, 0, 0}, l = {1404}, m = "fetchNetworkComponent", n = {"this", "url", "label", "errorType", "startTime"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0"})
    public static final class C24621 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C24621(Continuation<? super C24621> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SprintScreenViewModel.this.fetchNetworkComponent(null, false, null, null, 0L, false, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$fetchNetworkCycle$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lcom/paytm/sprint/sdk/NetworkCycleResult;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lcom/paytm/sprint/sdk/NetworkCycleResult;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$fetchNetworkCycle$2", f = "SprintScreenViewModel.kt", i = {0, 0, 1, 1, 1}, l = {1367, 1368}, m = "invokeSuspend", n = {"dataDeferred", "startTime", "layoutJson", "layoutError", "startTime"}, s = {"L$0", "J$0", "L$0", "L$1", "J$0"})
    public static final class C24632 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super NetworkCycleResult>, Object> {
        final /* synthetic */ CacheService $cacheService;
        final /* synthetic */ boolean $hasDataUrl;
        final /* synthetic */ HttpClient $httpClient;
        final /* synthetic */ SprintModel $model;
        final /* synthetic */ long $timeoutMs;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ SprintScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24632(boolean z10, SprintScreenViewModel sprintScreenViewModel, SprintModel sprintModel, HttpClient httpClient, CacheService cacheService, long j10, Continuation<? super C24632> continuation) {
            super(2, continuation);
            this.$hasDataUrl = z10;
            this.this$0 = sprintScreenViewModel;
            this.$model = sprintModel;
            this.$httpClient = httpClient;
            this.$cacheService = cacheService;
            this.$timeoutMs = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C24632 c24632 = new C24632(this.$hasDataUrl, this.this$0, this.$model, this.$httpClient, this.$cacheService, this.$timeoutMs, continuation);
            c24632.L$0 = obj;
            return c24632;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:34:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:42:0x0107  */
        /* JADX WARN: Code duplicated, block: B:47:0x0117  */
        /* JADX WARN: Code duplicated, block: B:51:0x011e  */
        /* JADX WARN: Code duplicated, block: B:54:0x0122  */
        /* JADX WARN: Code duplicated, block: B:59:0x012c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objRjljd6i;
            kotlinx.coroutines.ZTkvew3 zTkvew3;
            long j10;
            String str;
            NetworkErrorType networkErrorType;
            Object objRjljd6i2;
            NetworkErrorType networkErrorType2;
            long j11;
            Pair pair;
            String str2;
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            NetworkErrorType networkErrorType3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                long jCurrentTimeMillis = TimeUtils_androidKt.currentTimeMillis();
                kotlinx.coroutines.ZTkvew3 zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new SprintScreenViewModel$fetchNetworkCycle$2$layoutDeferred$1(this.this$0, this.$model, this.$httpClient, this.$cacheService, this.$timeoutMs, null), 3, null);
                kotlinx.coroutines.ZTkvew3 zTkvew3AXYSYCVY2 = this.$hasDataUrl ? kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new SprintScreenViewModel$fetchNetworkCycle$2$dataDeferred$1(this.this$0, this.$model, this.$httpClient, this.$cacheService, this.$timeoutMs, null), 3, null) : null;
                this.L$0 = zTkvew3AXYSYCVY2;
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                objRjljd6i = zTkvew3AXYSYCVY.rjljd6i(this);
                if (objRjljd6i != coroutine_suspended) {
                    zTkvew3 = zTkvew3AXYSYCVY2;
                    j10 = jCurrentTimeMillis;
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                j10 = this.J$0;
                kotlinx.coroutines.ZTkvew3 zTkvew4 = (kotlinx.coroutines.ZTkvew3) this.L$0;
                ResultKt.throwOnFailure(obj);
                zTkvew3 = zTkvew4;
                objRjljd6i = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j11 = this.J$0;
                NetworkErrorType networkErrorType4 = (NetworkErrorType) this.L$1;
                String str3 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                str = str3;
                networkErrorType2 = networkErrorType4;
                objRjljd6i2 = obj;
            }
            pair = (Pair) objRjljd6i2;
            if (pair == null) {
                networkErrorType = networkErrorType2;
                j10 = j11;
                pair = TuplesKt.to(null, null);
                long j12 = j10;
                networkErrorType2 = networkErrorType;
                j11 = j12;
            }
            str2 = str;
            String str4 = (String) pair.component1();
            NetworkErrorType networkErrorType5 = (NetworkErrorType) pair.component2();
            long jCurrentTimeMillis2 = TimeUtils_androidKt.currentTimeMillis() - j11;
            if (str2 != null || str2.length() <= 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (this.$hasDataUrl || (str4 != null && str4.length() > 0)) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z14 = z11;
            boolean z15 = !z10;
            z12 = this.$hasDataUrl;
            if (z12 || z14) {
                z13 = false;
            } else {
                z13 = true;
            }
            boolean z16 = !z10 && z14;
            if (z10) {
                networkErrorType2 = null;
            }
            if (z12 || z14 != 0) {
                networkErrorType3 = null;
            } else {
                networkErrorType3 = networkErrorType5;
            }
            return new NetworkCycleResult(str2, str4, z15, z13, z16, jCurrentTimeMillis2, networkErrorType2, networkErrorType3);
            Pair pair2 = (Pair) objRjljd6i;
            str = (String) pair2.component1();
            networkErrorType = (NetworkErrorType) pair2.component2();
            if (zTkvew3 != null) {
                this.L$0 = str;
                this.L$1 = networkErrorType;
                this.J$0 = j10;
                this.label = 2;
                objRjljd6i2 = zTkvew3.rjljd6i(this);
                if (objRjljd6i2 != coroutine_suspended) {
                    long j13 = j10;
                    networkErrorType2 = networkErrorType;
                    j11 = j13;
                    pair = (Pair) objRjljd6i2;
                    if (pair == null) {
                        networkErrorType = networkErrorType2;
                        j10 = j11;
                        pair = TuplesKt.to(null, null);
                        long j14 = j10;
                        networkErrorType2 = networkErrorType;
                        j11 = j14;
                    }
                }
                return coroutine_suspended;
            }
            pair = TuplesKt.to(null, null);
            long j15 = j10;
            networkErrorType2 = networkErrorType;
            j11 = j15;
            str2 = str;
            String str5 = (String) pair.component1();
            NetworkErrorType networkErrorType6 = (NetworkErrorType) pair.component2();
            long jCurrentTimeMillis3 = TimeUtils_androidKt.currentTimeMillis() - j11;
            if (str2 != null) {
                z10 = false;
            } else {
                z10 = false;
            }
            if (this.$hasDataUrl) {
                z11 = true;
            } else {
                z11 = true;
            }
            boolean z17 = z11;
            boolean z18 = !z10;
            z12 = this.$hasDataUrl;
            if (z12) {
                z13 = false;
            } else {
                z13 = false;
            }
            if (z10) {
            }
            if (z10) {
                networkErrorType2 = null;
            }
            if (z12) {
                networkErrorType3 = null;
            } else {
                networkErrorType3 = null;
            }
            return new NetworkCycleResult(str2, str5, z18, z13, z16, jCurrentTimeMillis3, networkErrorType2, networkErrorType3);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super NetworkCycleResult> continuation) {
            return ((C24632) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$launchPrefetch$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$launchPrefetch$3", f = "SprintScreenViewModel.kt", i = {0}, l = {1789}, m = "invokeSuspend", n = {"start"}, s = {"J$0"})
    public static final class C24643 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<DataProviderPrefetcher.Task> $tasks;
        long J$0;
        int label;
        final /* synthetic */ SprintScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24643(List<DataProviderPrefetcher.Task> list, SprintScreenViewModel sprintScreenViewModel, Continuation<? super C24643> continuation) {
            super(2, continuation);
            this.$tasks = list;
            this.this$0 = sprintScreenViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C24643(this.$tasks, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long j10;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long jCurrentTimeMillis = TimeUtils_androidKt.currentTimeMillis();
                DataProviderPrefetcher dataProviderPrefetcher = DataProviderPrefetcher.INSTANCE;
                List<DataProviderPrefetcher.Task> list = this.$tasks;
                BindsValue bindsValue = this.this$0.getBindsValue();
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                obj = dataProviderPrefetcher.runTasks(list, bindsValue, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j10 = jCurrentTimeMillis;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.J$0;
                ResultKt.throwOnFailure(obj);
            }
            DataProviderPrefetcher.PrefetchStats prefetchStats = (DataProviderPrefetcher.PrefetchStats) obj;
            long jCurrentTimeMillis2 = TimeUtils_androidKt.currentTimeMillis() - j10;
            this.this$0.monitor.onPrefetchComplete(prefetchStats.getRequested(), prefetchStats.getSeeded(), prefetchStats.getFailed(), jCurrentTimeMillis2);
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.DEBUG;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "SprintVM", "prefetch complete requested=" + prefetchStats.getRequested() + " seeded=" + prefetchStats.getSeeded() + " failed=" + prefetchStats.getFailed() + " durationMs=" + jCurrentTimeMillis2);
            }
            if (((SprintScreenUiState) this.this$0._uiState.getValue()).isDebugMode()) {
                DataTraceBuffer dataTraceBuffer = this.this$0.getDataTraceBuffer();
                int requested = prefetchStats.getRequested();
                int seeded = prefetchStats.getSeeded();
                int failed = prefetchStats.getFailed();
                List<DataProviderPrefetcher.TaskOutcome> taskOutcomes = prefetchStats.getTaskOutcomes();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(taskOutcomes, 10));
                for (DataProviderPrefetcher.TaskOutcome taskOutcome : taskOutcomes) {
                    arrayList.add(new DataTraceBuffer.PrefetchTaskOutcome(taskOutcome.getStoreAt(), taskOutcome.getResult(), taskOutcome.getErrorMessage(), taskOutcome.getSkipReresolve()));
                }
                dataTraceBuffer.tracePrefetch(requested, seeded, failed, jCurrentTimeMillis2, arrayList, TimeUtils_androidKt.currentTimeMillis());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24643) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$loadScreen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$loadScreen$2", f = "SprintScreenViewModel.kt", i = {}, l = {812}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24652 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ SprintModel $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24652(SprintModel sprintModel, Continuation<? super C24652> continuation) {
            super(2, continuation);
            this.$model = sprintModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SprintScreenViewModel.this.new C24652(this.$model, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SprintScreenViewModel sprintScreenViewModel = SprintScreenViewModel.this;
                SprintModel sprintModel = this.$model;
                this.label = 1;
                if (sprintScreenViewModel.executeLoadFlow(sprintModel, this) == coroutine_suspended) {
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
            return ((C24652) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$observeExternalState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$observeExternalState$1", f = "SprintScreenViewModel.kt", i = {}, l = {437}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24661 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ DefaultStateProvider $provider;
        int label;
        final /* synthetic */ SprintScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24661(DefaultStateProvider defaultStateProvider, SprintScreenViewModel sprintScreenViewModel, Continuation<? super C24661> continuation) {
            super(2, continuation);
            this.$provider = defaultStateProvider;
            this.this$0 = sprintScreenViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C24661(this.$provider, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.CWlPQz9u stateVersion = this.$provider.getStateVersion();
                final SprintScreenViewModel sprintScreenViewModel = this.this$0;
                final DefaultStateProvider defaultStateProvider = this.$provider;
                kotlinx.coroutines.flow.JQAVH jqavh = new kotlinx.coroutines.flow.JQAVH() { // from class: com.paytm.sprint.sdk.SprintScreenViewModel.observeExternalState.1.1
                    @Override // kotlinx.coroutines.flow.JQAVH
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).longValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(long j10, Continuation<? super Unit> continuation) {
                        sprintScreenViewModel.syncStateToBindsValue(defaultStateProvider.getAll());
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (stateVersion.collect(jqavh, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24661) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$parseAndSetComponent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel", f = "SprintScreenViewModel.kt", i = {1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {1682, 1686, 1689, 1703, 1705}, m = "parseAndSetComponent", n = {"this", "effectiveLayoutJson", "hash", "this", "hash", "cached", "this", "hash", "parsed", "this", "hash", "parsed"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public static final class C24671 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C24671(Continuation<? super C24671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SprintScreenViewModel.this.parseAndSetComponent(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$registerSingleSourceReactiveStream$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$registerSingleSourceReactiveStream$3", f = "SprintScreenViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24683 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ BindsValue $bindValue;
        final /* synthetic */ ResolvedDataProviderConfig $config;
        final /* synthetic */ String $key;
        final /* synthetic */ String $normalizedStoreAt;
        final /* synthetic */ BindsValue $rootBind;
        final /* synthetic */ DataProviderSourceConfig $source;
        final /* synthetic */ PlatformReactiveJsonStream $stream;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SprintScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24683(PlatformReactiveJsonStream platformReactiveJsonStream, SprintScreenViewModel sprintScreenViewModel, String str, BindsValue bindsValue, String str2, ResolvedDataProviderConfig resolvedDataProviderConfig, BindsValue bindsValue2, DataProviderSourceConfig dataProviderSourceConfig, Continuation<? super C24683> continuation) {
            super(2, continuation);
            this.$stream = platformReactiveJsonStream;
            this.this$0 = sprintScreenViewModel;
            this.$key = str;
            this.$rootBind = bindsValue;
            this.$normalizedStoreAt = str2;
            this.$config = resolvedDataProviderConfig;
            this.$bindValue = bindsValue2;
            this.$source = dataProviderSourceConfig;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(SprintScreenViewModel sprintScreenViewModel, String str, BindsValue bindsValue, String str2, ResolvedDataProviderConfig resolvedDataProviderConfig, BindsValue bindsValue2, DataProviderSourceConfig dataProviderSourceConfig, JsonElement jsonElement) {
            JsonElement jsonElement2 = (JsonElement) sprintScreenViewModel.lastAppliedReactiveMergeByKey.get(str);
            if (jsonElement2 != null && JsonElementContentEquality.INSTANCE.equals(jsonElement, jsonElement2)) {
                SprintLogger sprintLogger = SprintLogger.INSTANCE;
                SprintLogger.Level level = SprintLogger.Level.DEBUG;
                if (sprintLogger.isEnabled(level)) {
                    sprintLogger.log(level, "SprintReactive", "emission-deduped storeAt=" + str2 + " key=" + dataProviderSourceConfig.getKey() + p497q7.SFMiYa.COLON + dataProviderSourceConfig.getMethod());
                }
                return Unit.INSTANCE;
            }
            SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
            SprintLogger.Level level2 = SprintLogger.Level.DEBUG;
            if (sprintLogger2.isEnabled(level2)) {
                sprintLogger2.log(level2, "SprintReactive", "emission-applied storeAt=" + str2 + " key=" + dataProviderSourceConfig.getKey() + p497q7.SFMiYa.COLON + dataProviderSourceConfig.getMethod());
            }
            bindsValue.getDataProviderCache().invalidateForStoreAt(str2);
            DataProviderResolutionEngine.INSTANCE.applyReactiveSingleSourceEmission(resolvedDataProviderConfig, bindsValue2, bindsValue, jsonElement);
            bindsValue.mergeAtPath(str2, jsonElement);
            sprintScreenViewModel.lastAppliedReactiveMergeByKey.put(str, jsonElement);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C24683 c24683 = new C24683(this.$stream, this.this$0, this.$key, this.$rootBind, this.$normalizedStoreAt, this.$config, this.$bindValue, this.$source, continuation);
            c24683.L$0 = obj;
            return c24683;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
            PlatformReactiveJsonStream platformReactiveJsonStream = this.$stream;
            final SprintScreenViewModel sprintScreenViewModel = this.this$0;
            final String str = this.$key;
            final BindsValue bindsValue = this.$rootBind;
            final String str2 = this.$normalizedStoreAt;
            final ResolvedDataProviderConfig resolvedDataProviderConfig = this.$config;
            final BindsValue bindsValue2 = this.$bindValue;
            final DataProviderSourceConfig dataProviderSourceConfig = this.$source;
            platformReactiveJsonStream.startCollect(qLaNltKD, new Function1() { // from class: com.paytm.sprint.sdk.CadWAic
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SprintScreenViewModel.C24683.invokeSuspend$lambda$2(sprintScreenViewModel, str, bindsValue, str2, resolvedDataProviderConfig, bindsValue2, dataProviderSourceConfig, (JsonElement) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24683) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$reloadDataOnlyIfPossible$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$reloadDataOnlyIfPossible$1", f = "SprintScreenViewModel.kt", i = {}, l = {844}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24691 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ SprintModel $newModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24691(SprintModel sprintModel, Continuation<? super C24691> continuation) {
            super(2, continuation);
            this.$newModel = sprintModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SprintScreenViewModel.this.new C24691(this.$newModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SprintScreenViewModel sprintScreenViewModel = SprintScreenViewModel.this;
                SprintModel sprintModel = this.$newModel;
                this.label = 1;
                if (sprintScreenViewModel.executeDataReloadFlow(sprintModel, this) == coroutine_suspended) {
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
            return ((C24691) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$retry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$retry$1", f = "SprintScreenViewModel.kt", i = {}, l = {882}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24701 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ SprintModel $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24701(SprintModel sprintModel, Continuation<? super C24701> continuation) {
            super(2, continuation);
            this.$model = sprintModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SprintScreenViewModel.this.new C24701(this.$model, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SprintScreenViewModel sprintScreenViewModel = SprintScreenViewModel.this;
                SprintModel sprintModel = this.$model;
                this.label = 1;
                if (sprintScreenViewModel.executeRetryFlow(sprintModel, this) == coroutine_suspended) {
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
            return ((C24701) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$triggerNetworkRefresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel$triggerNetworkRefresh$1", f = "SprintScreenViewModel.kt", i = {}, l = {871}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24711 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $hasDataUrl;
        final /* synthetic */ SprintModel $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24711(SprintModel sprintModel, boolean z10, Continuation<? super C24711> continuation) {
            super(2, continuation);
            this.$model = sprintModel;
            this.$hasDataUrl = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SprintScreenViewModel.this.new C24711(this.$model, this.$hasDataUrl, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SprintScreenViewModel sprintScreenViewModel = SprintScreenViewModel.this;
                SprintModel sprintModel = this.$model;
                boolean z10 = this.$hasDataUrl;
                this.label = 1;
                if (sprintScreenViewModel.executeNetworkCycle(sprintModel, z10, this) == coroutine_suspended) {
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
            return ((C24711) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenViewModel$warmCacheFromNetwork$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenViewModel", f = "SprintScreenViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2}, l = {1493, 1508, 1512}, m = "warmCacheFromNetwork", n = {"this", "model", "hasDataUrl", "this", "model", "result", "hasDataUrl", OAuthDataProviderImpl.IS_DARK_MODE, "this", "result"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1"})
    public static final class C24721 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C24721(Continuation<? super C24721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SprintScreenViewModel.this.warmCacheFromNetwork(null, false, this);
        }
    }

    public /* synthetic */ SprintScreenViewModel(SprintScreenDependencies sprintScreenDependencies, SprintScreenMonitor sprintScreenMonitor, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(sprintScreenDependencies, (i10 & 2) != 0 ? NoOpMonitor.INSTANCE : sprintScreenMonitor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnalyticsEngine analyticsEngine_delegate$lambda$2(final SprintScreenViewModel sprintScreenViewModel) {
        SprintAnalyticsDelegate mockAnalyticsDelegate;
        SprintConfig config = SprintSDK.INSTANCE.getConfig();
        if (config == null || (mockAnalyticsDelegate = config.getAnalyticsDelegate()) == null) {
            mockAnalyticsDelegate = new MockAnalyticsDelegate();
        }
        return new AnalyticsEngine(mockAnalyticsDelegate, sprintScreenViewModel.getStateProvider(), androidx.lifecycle.CuakH3s9.eszJ2B0a(sprintScreenViewModel), new Function0() { // from class: com.paytm.sprint.sdk.F2eIDhA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(SprintScreenViewModel.analyticsEngine_delegate$lambda$2$lambda$1(this.njNibPNp));
            }
        }, new SprintScreenViewModel$analyticsEngine$2$1(sprintScreenViewModel.analyticsTraceBuffer));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean analyticsEngine_delegate$lambda$2$lambda$1(SprintScreenViewModel sprintScreenViewModel) {
        return ((SprintScreenUiState) sprintScreenViewModel._uiState.getValue()).isDebugMode();
    }

    private final void applyCacheResult(CacheCycleResult result, boolean hasDataUrl) {
        Object value;
        this.cacheLayoutJson = result.getLayoutJson();
        this.cacheDataJson = result.getDataJson();
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this._uiState;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, SprintScreenUiState.copy$default((SprintScreenUiState) value, false, null, null, null, null, null, null, result.getLayoutType(), result.getDataType(), result.getLayoutFailed(), result.getDataFailed(), false, false, false, false, false, false, null, 260223, null)));
    }

    private final void applyCanonicalDataJsonString(String jsonString, SprintResponseSource source) {
        this.canonicalDataRoot = parseJsonObjectOrEmpty(applyResponseInterceptors(jsonString, SprintDocumentType.DATA, source));
        rebuildBindsFromCanonicalAndHost$default(this, false, 1, null);
    }

    public static /* synthetic */ void applyCanonicalDataJsonString$default(SprintScreenViewModel sprintScreenViewModel, String str, SprintResponseSource sprintResponseSource, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            sprintResponseSource = SprintResponseSource.NETWORK;
        }
        sprintScreenViewModel.applyCanonicalDataJsonString(str, sprintResponseSource);
    }

    private final void applyNetworkFailure(NetworkCycleResult result, boolean hasDataUrl) {
        Object value;
        Object value2;
        Object value3;
        SprintLogger sprintLogger = SprintLogger.INSTANCE;
        SprintLogger.Level level = SprintLogger.Level.DEBUG;
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "SprintVM", "applyNetworkFailure: layoutFailed=" + result.getLayoutFailed() + ", dataFailed=" + result.getDataFailed() + ", layoutError=" + result.getLayoutErrorType() + ", dataError=" + result.getDataErrorType());
        }
        this.networkLayoutJson = null;
        this.networkDataJson = null;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this._uiState;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, SprintScreenUiState.copy$default((SprintScreenUiState) value, false, null, null, null, null, null, null, null, null, false, false, result.getLayoutFailed(), result.getDataFailed(), false, false, false, false, null, 255999, null)));
        if (shouldShowError(hasValidCache(hasDataUrl))) {
            kotlinx.coroutines.flow.ItX6BnZf itX6BnZf2 = this._uiState;
            do {
                value3 = itX6BnZf2.getValue();
            } while (!itX6BnZf2.compareAndSet(value3, SprintScreenUiState.copy$default((SprintScreenUiState) value3, false, generateErrorMessage(result, null, hasDataUrl), null, null, null, null, null, null, null, false, false, false, false, false, false, false, false, null, 262140, null)));
        } else {
            kotlinx.coroutines.flow.ItX6BnZf itX6BnZf3 = this._uiState;
            do {
                value2 = itX6BnZf3.getValue();
            } while (!itX6BnZf3.compareAndSet(value2, SprintScreenUiState.copy$default((SprintScreenUiState) value2, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, false, null, 262142, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01a0, code lost:
    
        if (r5.updateCache(r10, r11, r3) == r4) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01da, code lost:
    
        if (r1.updateCache(r2, r5, r3) == r4) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01dc, code lost:
    
        return r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v9 */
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
    public final java.lang.Object applyNetworkPartialSuccess(com.paytm.sprint.sdk.NetworkCycleResult r32, com.paytm.sprint.sdk.SprintModel r33, boolean r34, kotlin.coroutines.Continuation<? super kotlin.Unit> r35) {
        /*
            Method dump skipped, instruction units count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.SprintScreenViewModel.applyNetworkPartialSuccess(com.paytm.sprint.sdk.NetworkCycleResult, com.paytm.sprint.sdk.SprintModel, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final String applyResponseInterceptors(String raw, SprintDocumentType type, SprintResponseSource source) {
        SprintModel sprintModel;
        ResponseInterceptorChain responseInterceptorChain = getConfig().getResponseInterceptorChain();
        List<SprintResponseInterceptor> responseInterceptors = this.dependencies.getResponseInterceptors();
        if (((responseInterceptorChain == null || responseInterceptorChain.isEmpty()) && responseInterceptors.isEmpty()) || (sprintModel = this.currentModel) == null) {
            return raw;
        }
        try {
            JsonElement jsonElementOZ7qYn = Db.AAnYcst.zDWsfFRp.oZ7qYn(raw);
            SprintResponseContext sprintResponseContext = new SprintResponseContext(type, source, sprintModel.getLayout().getLayoutUrl(), sprintModel.getData().getDataUrl(), sprintModel.getTitle(), sprintModel.getExtras());
            JsonElement jsonElementApply = responseInterceptorChain != null ? responseInterceptorChain.apply(jsonElementOZ7qYn, sprintResponseContext) : jsonElementOZ7qYn;
            for (SprintResponseInterceptor sprintResponseInterceptor : responseInterceptors) {
                if (sprintResponseInterceptor.appliesTo(sprintResponseContext)) {
                    try {
                        jsonElementApply = sprintResponseInterceptor.intercept(jsonElementApply, sprintResponseContext);
                    } catch (Exception unused) {
                    }
                }
            }
            return jsonElementApply == jsonElementOZ7qYn ? raw : Db.AAnYcst.zDWsfFRp.aXYSYCVY(JsonElement.INSTANCE.serializer(), jsonElementApply);
        } catch (Exception unused2) {
            return raw;
        }
    }

    private final String backgroundRefreshKey(SprintModel model, boolean isDarkMode) {
        String layoutUrl = model.getLayout().getLayoutUrl();
        String layoutCacheTag = model.getLayout().getLayoutCacheTag();
        if (layoutCacheTag == null) {
            layoutCacheTag = "";
        }
        String dataUrl = model.getData().getDataUrl();
        String dataCacheTag = model.getData().getDataCacheTag();
        return CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{layoutUrl, layoutCacheTag, dataUrl, dataCacheTag != null ? dataCacheTag : "", String.valueOf(isDarkMode)}), "|", null, null, 0, null, null, 62, null);
    }

    private final String bestEffortResolveColorString(String candidate) {
        String string;
        String str;
        if (candidate == null || StringsKt.isBlank(candidate)) {
            return null;
        }
        BindsValue bindsValue = new BindsValue(null, null, null, null, null, null, 63, null);
        try {
            String string2 = this.canonicalDataRoot.toString();
            if (string2.length() > 0 && !Intrinsics.areEqual(string2, "{}")) {
                BindsValue.setJsonData$default(bindsValue, string2, false, false, 6, (Object) null);
            }
        } catch (Exception unused) {
        }
        List listSplit$default = StringsKt.split$default((CharSequence) candidate, new String[]{"||"}, false, 0, 6, (Object) null);
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            String string3 = StringsKt.trim((CharSequence) it2.next()).toString();
            if (string3.length() != 0) {
                try {
                    string3 = bindsValue.resolveString(string3);
                } catch (Exception unused2) {
                }
                if (StringsKt.isBlank(string3)) {
                    continue;
                } else {
                    if (StringsKt.startsWith$default(string3, SprintColorDelegateKt.COLOR_TOKEN_PREFIX, false, 2, (Object) null)) {
                        try {
                            SprintColorDelegate colorDelegate = getConfig().getColorDelegate();
                            Object objResolveColorToken = colorDelegate != null ? colorDelegate.resolveColorToken(StringsKt.removePrefix(string3, (CharSequence) SprintColorDelegateKt.COLOR_TOKEN_PREFIX)) : null;
                            str = objResolveColorToken instanceof String ? (String) objResolveColorToken : null;
                        } catch (Exception unused3) {
                        }
                        if (str == null || StringsKt.isBlank(str) || !StringsKt.startsWith$default(str, "#", false, 2, (Object) null)) {
                            return null;
                        }
                        return str;
                    }
                    if (StringsKt.startsWith$default(string3, "#", false, 2, (Object) null)) {
                        return string3;
                    }
                }
            }
        }
        String str2 = (String) CollectionsKt.firstOrNull(listSplit$default);
        if (str2 == null || (string = StringsKt.trim((CharSequence) str2).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    public static /* synthetic */ void bindHostNamespaceToDataProviderRevalidation$default(SprintScreenViewModel sprintScreenViewModel, String str, kotlinx.coroutines.flow.HicDZW hicDZW, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        sprintScreenViewModel.bindHostNamespaceToDataProviderRevalidation(str, hicDZW, str2, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindJson$lambda$0(Db.N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        Json.dUI84(true);
        return Unit.INSTANCE;
    }

    private final void cancelAllHostNamespaceFlowBinds() {
        Iterator<T> it2 = this.hostNamespaceFlowBindJobs.values().iterator();
        while (it2.hasNext()) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a((kotlinx.coroutines.IDClkQ0) it2.next(), null, 1, null);
        }
        this.hostNamespaceFlowBindJobs.clear();
    }

    private final void cancelAllReactiveDataProviderStreams() {
        Iterator<T> it2 = this.reactiveDataProviderJobs.values().iterator();
        while (it2.hasNext()) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a((kotlinx.coroutines.IDClkQ0) it2.next(), null, 1, null);
        }
        this.reactiveDataProviderJobs.clear();
        this.lastAppliedReactiveMergeByKey.clear();
    }

    private final void cancelHostNamespaceFlowBindsForNamespace(String namespace) {
        String str = namespace + "|";
        Set<String> setKeySet = this.hostNamespaceFlowBindJobs.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (StringsKt.startsWith$default((String) obj, str, false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            kotlinx.coroutines.IDClkQ0 iDClkQ0Remove = this.hostNamespaceFlowBindJobs.remove((String) it2.next());
            if (iDClkQ0Remove != null) {
                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0Remove, null, 1, null);
            }
        }
    }

    private final String currentDataJson(boolean hasDataUrl) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[((SprintScreenUiState) this._uiState.getValue()).getRenderCycle().ordinal()];
        if (i10 == 1) {
            return this.cacheDataJson;
        }
        if (i10 != 2 && i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String str = this.networkDataJson;
        return str == null ? this.cacheDataJson : str;
    }

    private final String currentLayoutJson(boolean hasDataUrl) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[((SprintScreenUiState) this._uiState.getValue()).getRenderCycle().ordinal()];
        if (i10 == 1) {
            return this.cacheLayoutJson;
        }
        if (i10 != 2 && i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String str = this.networkLayoutJson;
        return str == null ? this.cacheLayoutJson : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object ensureBundlesForCurrentTree(Continuation<? super Unit> continuation) {
        LayoutComponent component = ((SprintScreenUiState) this._uiState.getValue()).getComponent();
        if (component == null) {
            return Unit.INSTANCE;
        }
        Object objEnsureBundlesForTree = ensureBundlesForTree(component, this.canonicalDataRoot, continuation);
        return objEnsureBundlesForTree == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEnsureBundlesForTree : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x00fd, please report this as an issue */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v10, types: [T, java.util.Set] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008a -> B:22:0x008d). Please report as a decompilation issue!!! */
    public final Object ensureBundlesForTree(LayoutComponent layoutComponent, JsonElement jsonElement, Continuation<? super Unit> continuation) {
        C24521 c24521;
        int i10;
        JsonElement jsonElement2;
        Ref.ObjectRef objectRef;
        LinkedHashSet linkedHashSet;
        SprintScreenViewModel sprintScreenViewModel;
        SprintLogger sprintLogger;
        SprintLogger.Level level;
        if (continuation instanceof C24521) {
            c24521 = (C24521) continuation;
            int i11 = c24521.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24521.label = i11 - Integer.MIN_VALUE;
            } else {
                c24521 = new C24521(continuation);
            }
        } else {
            c24521 = new C24521(continuation);
        }
        Object obj = c24521.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = c24521.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = BundleDiscovery.INSTANCE.collectRefBundles(layoutComponent, jsonElement);
            i10 = 0;
            jsonElement2 = jsonElement;
            objectRef = objectRef2;
            linkedHashSet = linkedHashSet2;
            sprintScreenViewModel = this;
            if (!((Collection) objectRef.element).isEmpty() || i10 >= sprintScreenViewModel.maxBundleResolutionPasses) {
                if (i10 >= sprintScreenViewModel.maxBundleResolutionPasses && !((Collection) objectRef.element).isEmpty()) {
                    sprintLogger = SprintLogger.INSTANCE;
                    level = SprintLogger.Level.WARN;
                    if (sprintLogger.isEnabled(level)) {
                        sprintLogger.log(level, "SprintVM", "WARN: bundle resolution exceeded " + sprintScreenViewModel.maxBundleResolutionPasses + " passes. Unresolved (will render fallback): " + objectRef.element);
                    }
                }
                return Unit.INSTANCE;
            }
            CollectionsKt.addAll(linkedHashSet, (Iterable) objectRef.element);
            C24532 c24532 = new C24532(objectRef, sprintScreenViewModel, null);
            c24521.L$0 = sprintScreenViewModel;
            c24521.L$1 = jsonElement2;
            c24521.L$2 = linkedHashSet;
            c24521.L$3 = objectRef;
            c24521.I$0 = i10;
            c24521.label = 1;
            if (kotlinx.coroutines.YcaGN.dUI84(c24532, c24521) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = c24521.I$0;
            objectRef = (Ref.ObjectRef) c24521.L$3;
            linkedHashSet = (LinkedHashSet) c24521.L$2;
            JsonElement jsonElement3 = (JsonElement) c24521.L$1;
            sprintScreenViewModel = (SprintScreenViewModel) c24521.L$0;
            ResultKt.throwOnFailure(obj);
            jsonElement2 = jsonElement3;
        }
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        Iterator it2 = ((Set) objectRef.element).iterator();
        while (it2.hasNext()) {
            LoadState loadStatePeek = TemplateBundleRegistry.INSTANCE.peek((String) it2.next());
            if (loadStatePeek instanceof LoadState.Cached) {
                Iterator<Map.Entry<String, LayoutComponent>> it3 = ((LoadState.Cached) loadStatePeek).getNodes().entrySet().iterator();
                while (it3.hasNext()) {
                    CollectionsKt.addAll(linkedHashSet3, BundleDiscovery.INSTANCE.collectRefBundles(it3.next().getValue(), jsonElement2));
                }
            }
        }
        objectRef.element = SetsKt.minus((Set) linkedHashSet3, (Iterable) linkedHashSet);
        i10++;
        if (((Collection) objectRef.element).isEmpty()) {
        }
        if (i10 >= sprintScreenViewModel.maxBundleResolutionPasses) {
            sprintLogger = SprintLogger.INSTANCE;
            level = SprintLogger.Level.WARN;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "SprintVM", "WARN: bundle resolution exceeded " + sprintScreenViewModel.maxBundleResolutionPasses + " passes. Unresolved (will render fallback): " + objectRef.element);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:64:0x015d  */
    /* JADX WARN: Code duplicated, block: B:65:0x015f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0176  */
    /* JADX WARN: Code duplicated, block: B:73:0x0183 A[Catch: Exception -> 0x0043, TryCatch #2 {Exception -> 0x0043, blocks: (B:14:0x003e, B:70:0x0178, B:71:0x017a, B:73:0x0183, B:75:0x018c, B:77:0x01ba, B:79:0x01c8), top: B:94:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:74:0x018a  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c8 A[Catch: Exception -> 0x0043, TRY_LEAVE, TryCatch #2 {Exception -> 0x0043, blocks: (B:14:0x003e, B:70:0x0178, B:71:0x017a, B:73:0x0183, B:75:0x018c, B:77:0x01ba, B:79:0x01c8), top: B:94:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x0202  */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x01e0, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0066: MOVE (r3 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]) (LINE:103), block:B:24:0x0066 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    public final Object executeDataReloadFlow(SprintModel sprintModel, Continuation<? super Unit> continuation) {
        C24541 c24541;
        SprintScreenViewModel sprintScreenViewModel;
        SprintScreenViewModel sprintScreenViewModel2;
        SprintLogger sprintLogger;
        SprintLogger.Level level;
        SprintPlatformUI platformUI;
        long jCurrentTimeMillis;
        Object objFetchDataJsonForReload;
        SprintScreenViewModel sprintScreenViewModel3;
        ?? r10;
        String str;
        CacheType cacheType;
        SprintModel sprintModel2;
        int i10;
        String str2;
        SprintScreenViewModel sprintScreenViewModel4;
        ?? r11;
        CacheService cacheService;
        boolean z10;
        CacheRequest cacheRequestFromDataConfigWithTheme;
        CacheType cacheType2;
        SprintScreenViewModel sprintScreenViewModel5;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf;
        Object value;
        SprintScreenUiState sprintScreenUiState;
        CacheType cacheDataType;
        LayoutComponent component;
        SprintModel sprintModel3 = sprintModel;
        if (continuation instanceof C24541) {
            c24541 = (C24541) continuation;
            int i11 = c24541.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24541.label = i11 - Integer.MIN_VALUE;
            } else {
                c24541 = new C24541(continuation);
            }
        } else {
            c24541 = new C24541(continuation);
        }
        Object obj = c24541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = c24541.label;
        try {
            if (i12 == 0) {
                ResultKt.throwOnFailure(obj);
                if (sprintModel3.getData().getDataUrl().length() <= 0) {
                    return Unit.INSTANCE;
                }
                jCurrentTimeMillis = TimeUtils_androidKt.currentTimeMillis();
                this.monitor.onCacheCycleStart();
                try {
                    SprintColorDelegate colorDelegate = getConfig().getColorDelegate();
                    boolean zIsDarkMode = colorDelegate != null ? colorDelegate.isDarkMode() : false;
                    c24541.L$0 = this;
                    c24541.L$1 = sprintModel3;
                    c24541.J$0 = jCurrentTimeMillis;
                    c24541.I$0 = zIsDarkMode ? 1 : 0;
                    c24541.label = 1;
                    objFetchDataJsonForReload = fetchDataJsonForReload(sprintModel3, zIsDarkMode, c24541);
                    if (objFetchDataJsonForReload != coroutine_suspended) {
                        sprintScreenViewModel3 = this;
                        r10 = zIsDarkMode;
                    }
                    return coroutine_suspended;
                } catch (Exception e10) {
                    e = e10;
                    sprintScreenViewModel2 = this;
                    sprintLogger = SprintLogger.INSTANCE;
                    level = SprintLogger.Level.DEBUG;
                    if (sprintLogger.isEnabled(level)) {
                        sprintLogger.log(level, "SprintVM", "executeDataReloadFlow exception: " + e.getMessage());
                    }
                    platformUI = sprintScreenViewModel2.getConfig().getPlatformUI();
                    if (platformUI != null) {
                        platformUI.showToast("Could not reload data", false);
                    }
                }
            } else {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        cacheType2 = (CacheType) c24541.L$1;
                        sprintScreenViewModel2 = (SprintScreenViewModel) c24541.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            sprintScreenViewModel2 = sprintScreenViewModel2;
                            itX6BnZf = sprintScreenViewModel2._uiState;
                            do {
                                value = itX6BnZf.getValue();
                                sprintScreenUiState = (SprintScreenUiState) value;
                                if (cacheType2 == null) {
                                    cacheDataType = sprintScreenUiState.getCacheDataType();
                                } else {
                                    cacheDataType = cacheType2;
                                }
                            } while (!itX6BnZf.compareAndSet(value, SprintScreenUiState.copy$default(sprintScreenUiState, false, null, null, null, RenderCycle.COMPLETE, null, null, null, cacheDataType, false, false, false, false, false, false, false, false, null, 256749, null)));
                            component = ((SprintScreenUiState) sprintScreenViewModel2._uiState.getValue()).getComponent();
                            if (component != null) {
                                sprintScreenViewModel2.monitor.logRenderCycle(RenderCycle.NETWORK, INSTANCE.countComponents(component));
                            }
                        } catch (Exception e11) {
                            e = e11;
                            sprintLogger = SprintLogger.INSTANCE;
                            level = SprintLogger.Level.DEBUG;
                            if (sprintLogger.isEnabled(level)) {
                                sprintLogger.log(level, "SprintVM", "executeDataReloadFlow exception: " + e.getMessage());
                            }
                            platformUI = sprintScreenViewModel2.getConfig().getPlatformUI();
                            if (platformUI != null) {
                                platformUI.showToast("Could not reload data", false);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    i10 = c24541.I$0;
                    cacheType = (CacheType) c24541.L$3;
                    str2 = (String) c24541.L$2;
                    sprintModel2 = (SprintModel) c24541.L$1;
                    SprintScreenViewModel sprintScreenViewModel6 = (SprintScreenViewModel) c24541.L$0;
                    ResultKt.throwOnFailure(obj);
                    sprintScreenViewModel5 = sprintScreenViewModel6;
                    r11 = i10;
                    str = str2;
                    sprintModel3 = sprintModel2;
                    sprintScreenViewModel4 = sprintScreenViewModel5;
                    applyCanonicalDataJsonString$default(sprintScreenViewModel4, str, null, 2, null);
                    parseAndSetTheme$default(sprintScreenViewModel4, str, null, 2, null);
                    cacheService = sprintScreenViewModel4.getCacheService();
                    CacheRequest.Companion companion = CacheRequest.INSTANCE;
                    DataConfig data = sprintModel3.getData();
                    if (r11 != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    cacheRequestFromDataConfigWithTheme = companion.fromDataConfigWithTheme(data, z10);
                    c24541.L$0 = sprintScreenViewModel4;
                    c24541.L$1 = cacheType;
                    c24541.L$2 = null;
                    c24541.L$3 = null;
                    c24541.label = 3;
                    if (cacheService.updateCache(cacheRequestFromDataConfigWithTheme, str, c24541) != coroutine_suspended) {
                        cacheType2 = cacheType;
                        sprintScreenViewModel2 = sprintScreenViewModel4;
                        itX6BnZf = sprintScreenViewModel2._uiState;
                        do {
                            value = itX6BnZf.getValue();
                            sprintScreenUiState = (SprintScreenUiState) value;
                            if (cacheType2 == null) {
                                cacheDataType = sprintScreenUiState.getCacheDataType();
                            } else {
                                cacheDataType = cacheType2;
                            }
                        } while (!itX6BnZf.compareAndSet(value, SprintScreenUiState.copy$default(sprintScreenUiState, false, null, null, null, RenderCycle.COMPLETE, null, null, null, cacheDataType, false, false, false, false, false, false, false, false, null, 256749, null)));
                        component = ((SprintScreenUiState) sprintScreenViewModel2._uiState.getValue()).getComponent();
                        if (component != null) {
                            sprintScreenViewModel2.monitor.logRenderCycle(RenderCycle.NETWORK, INSTANCE.countComponents(component));
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                }
                int i13 = c24541.I$0;
                jCurrentTimeMillis = c24541.J$0;
                SprintModel sprintModel4 = (SprintModel) c24541.L$1;
                SprintScreenViewModel sprintScreenViewModel7 = (SprintScreenViewModel) c24541.L$0;
                ResultKt.throwOnFailure(obj);
                r10 = i13;
                sprintModel3 = sprintModel4;
                objFetchDataJsonForReload = obj;
                sprintScreenViewModel3 = sprintScreenViewModel7;
            }
            Pair pair = (Pair) objFetchDataJsonForReload;
            str = (String) pair.component1();
            cacheType = (CacheType) pair.component2();
            sprintScreenViewModel3.monitor.onCacheCycleComplete(str != null, TimeUtils_androidKt.currentTimeMillis() - jCurrentTimeMillis);
            if (str == null) {
                SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
                SprintLogger.Level level2 = SprintLogger.Level.DEBUG;
                if (sprintLogger2.isEnabled(level2)) {
                    sprintLogger2.log(level2, "SprintVM", "executeDataReloadFlow: failed to fetch data for " + sprintModel3.getData().getDataUrl());
                }
                SprintPlatformUI platformUI2 = sprintScreenViewModel3.getConfig().getPlatformUI();
                if (platformUI2 != null) {
                    platformUI2.showToast("Could not reload data", false);
                }
                return Unit.INSTANCE;
            }
            sprintScreenViewModel3.setRenderSourceState("reload");
            sprintScreenViewModel3.cacheDataJson = str;
            sprintScreenViewModel3.networkDataJson = str;
            JsonObject jsonObjectOrEmpty = sprintScreenViewModel3.parseJsonObjectOrEmpty(str);
            LayoutComponent component2 = ((SprintScreenUiState) sprintScreenViewModel3._uiState.getValue()).getComponent();
            r11 = r10;
            sprintScreenViewModel4 = sprintScreenViewModel3;
            if (component2 != null) {
                c24541.L$0 = sprintScreenViewModel3;
                c24541.L$1 = sprintModel3;
                c24541.L$2 = str;
                c24541.L$3 = cacheType;
                c24541.I$0 = r10 == true ? 1 : 0;
                c24541.label = 2;
                if (sprintScreenViewModel3.ensureBundlesForTree(component2, jsonObjectOrEmpty, c24541) != coroutine_suspended) {
                    sprintModel2 = sprintModel3;
                    i10 = r10 == true ? 1 : 0;
                    str2 = str;
                    sprintScreenViewModel5 = sprintScreenViewModel3;
                    r11 = i10;
                    str = str2;
                    sprintModel3 = sprintModel2;
                    sprintScreenViewModel4 = sprintScreenViewModel5;
                    applyCanonicalDataJsonString$default(sprintScreenViewModel4, str, null, 2, null);
                    parseAndSetTheme$default(sprintScreenViewModel4, str, null, 2, null);
                    cacheService = sprintScreenViewModel4.getCacheService();
                    CacheRequest.Companion companion2 = CacheRequest.INSTANCE;
                    DataConfig data2 = sprintModel3.getData();
                    if (r11 != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    cacheRequestFromDataConfigWithTheme = companion2.fromDataConfigWithTheme(data2, z10);
                    c24541.L$0 = sprintScreenViewModel4;
                    c24541.L$1 = cacheType;
                    c24541.L$2 = null;
                    c24541.L$3 = null;
                    c24541.label = 3;
                    if (cacheService.updateCache(cacheRequestFromDataConfigWithTheme, str, c24541) != coroutine_suspended) {
                        cacheType2 = cacheType;
                        sprintScreenViewModel2 = sprintScreenViewModel4;
                        itX6BnZf = sprintScreenViewModel2._uiState;
                        do {
                            value = itX6BnZf.getValue();
                            sprintScreenUiState = (SprintScreenUiState) value;
                            if (cacheType2 == null) {
                                cacheDataType = sprintScreenUiState.getCacheDataType();
                            } else {
                                cacheDataType = cacheType2;
                            }
                        } while (!itX6BnZf.compareAndSet(value, SprintScreenUiState.copy$default(sprintScreenUiState, false, null, null, null, RenderCycle.COMPLETE, null, null, null, cacheDataType, false, false, false, false, false, false, false, false, null, 256749, null)));
                        component = ((SprintScreenUiState) sprintScreenViewModel2._uiState.getValue()).getComponent();
                        if (component != null) {
                            sprintScreenViewModel2.monitor.logRenderCycle(RenderCycle.NETWORK, INSTANCE.countComponents(component));
                        }
                        return Unit.INSTANCE;
                    }
                }
            } else {
                applyCanonicalDataJsonString$default(sprintScreenViewModel4, str, null, 2, null);
                parseAndSetTheme$default(sprintScreenViewModel4, str, null, 2, null);
                cacheService = sprintScreenViewModel4.getCacheService();
                CacheRequest.Companion companion3 = CacheRequest.INSTANCE;
                DataConfig data3 = sprintModel3.getData();
                if (r11 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                cacheRequestFromDataConfigWithTheme = companion3.fromDataConfigWithTheme(data3, z10);
                c24541.L$0 = sprintScreenViewModel4;
                c24541.L$1 = cacheType;
                c24541.L$2 = null;
                c24541.L$3 = null;
                c24541.label = 3;
                if (cacheService.updateCache(cacheRequestFromDataConfigWithTheme, str, c24541) != coroutine_suspended) {
                    cacheType2 = cacheType;
                    sprintScreenViewModel2 = sprintScreenViewModel4;
                    itX6BnZf = sprintScreenViewModel2._uiState;
                    do {
                        value = itX6BnZf.getValue();
                        sprintScreenUiState = (SprintScreenUiState) value;
                        if (cacheType2 == null) {
                            cacheDataType = sprintScreenUiState.getCacheDataType();
                        } else {
                            cacheDataType = cacheType2;
                        }
                    } while (!itX6BnZf.compareAndSet(value, SprintScreenUiState.copy$default(sprintScreenUiState, false, null, null, null, RenderCycle.COMPLETE, null, null, null, cacheDataType, false, false, false, false, false, false, false, false, null, 256749, null)));
                    component = ((SprintScreenUiState) sprintScreenViewModel2._uiState.getValue()).getComponent();
                    if (component != null) {
                        sprintScreenViewModel2.monitor.logRenderCycle(RenderCycle.NETWORK, INSTANCE.countComponents(component));
                    }
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        } catch (Exception e12) {
            e = e12;
            sprintScreenViewModel2 = sprintScreenViewModel;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeLoadFlow$lambda$28(SprintScreenViewModel sprintScreenViewModel, SprintLogger.Level level, String tag, String message, long j10) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        sprintScreenViewModel.debugEventBuffer.add(tag, message, j10, level.name());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit executeLoadFlow$lambda$29(SprintScreenViewModel sprintScreenViewModel, String reason, String key, String str, String rawJson) {
        String str2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rawJson, "rawJson");
        long jCurrentTimeMillis = TimeUtils_androidKt.currentTimeMillis();
        if (Intrinsics.areEqual(reason, "unknown_type")) {
            str2 = "Unknown action type '" + key + "'";
        } else if (Intrinsics.areEqual(reason, "unknown_event_key")) {
            str2 = "Unknown event key '" + key + "'";
        } else {
            str2 = "Error parsing action type '" + key + "': " + (str == null ? "parse error" : str);
        }
        sprintScreenViewModel.actionDispatchBuffer.add(new ActionLogEntry(jCurrentTimeMillis, 0L, null, null, key, null, null, null, null, null, null, null, true, str2, rawJson, 0, 36846, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit executeLoadFlow$lambda$30(SprintScreenViewModel sprintScreenViewModel, String placeholder, String lookupKind) {
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(lookupKind, "lookupKind");
        sprintScreenViewModel.bindingTraceBuffer.addUnresolved(placeholder, lookupKind, TimeUtils_androidKt.currentTimeMillis());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit executeLoadFlow$lambda$31(SprintScreenViewModel sprintScreenViewModel, String condition, String resolved, boolean z10) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        sprintScreenViewModel.bindingTraceBuffer.addCondition(condition, resolved, z10, TimeUtils_androidKt.currentTimeMillis());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit executeLoadFlow$lambda$32(SprintScreenViewModel sprintScreenViewModel, String path, String message) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(message, "message");
        sprintScreenViewModel.bindingTraceBuffer.addJqlError(path, message, TimeUtils_androidKt.currentTimeMillis());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x02f1 A[Catch: Exception -> 0x0092, TRY_LEAVE, TryCatch #6 {Exception -> 0x0092, blocks: (B:29:0x0088, B:34:0x00a7, B:38:0x00c4, B:56:0x014e, B:58:0x015f, B:59:0x0188, B:61:0x018e, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c8, B:70:0x01ce, B:72:0x01d8, B:73:0x01f4, B:75:0x01fa, B:77:0x0220, B:91:0x0244, B:93:0x024a, B:94:0x025e, B:96:0x026c, B:97:0x026e, B:99:0x02c7, B:101:0x02f1, B:123:0x0390, B:81:0x022a, B:83:0x0230, B:86:0x0237, B:88:0x023d), top: B:153:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:104:0x030b  */
    /* JADX WARN: Code duplicated, block: B:107:0x032a  */
    /* JADX WARN: Code duplicated, block: B:108:0x032b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0356  */
    /* JADX WARN: Code duplicated, block: B:112:0x0357  */
    /* JADX WARN: Code duplicated, block: B:115:0x036e  */
    /* JADX WARN: Code duplicated, block: B:116:0x036f A[Catch: Exception -> 0x038c, PHI: r1 r3 r4 r10
  0x036f: PHI (r1v39 ??) = (r1v47 ??), (r1v40 ??) binds: [B:114:0x036c, B:20:0x0053] A[DONT_GENERATE, DONT_INLINE]
  0x036f: PHI (r3v25 ??) = (r3v40 ??), (r3v27 ??) binds: [B:114:0x036c, B:20:0x0053] A[DONT_GENERATE, DONT_INLINE]
  0x036f: PHI (r4v24 java.util.Map<java.lang.String, java.lang.Boolean>) = (r4v21 java.util.Map<java.lang.String, java.lang.Boolean>), (r4v26 java.util.Map<java.lang.String, java.lang.Boolean>) binds: [B:114:0x036c, B:20:0x0053] A[DONT_GENERATE, DONT_INLINE]
  0x036f: PHI (r10v10 com.paytm.sprint.sdk.SprintScreenViewModel$executeNetworkCycle$1) = 
  (r10v8 com.paytm.sprint.sdk.SprintScreenViewModel$executeNetworkCycle$1)
  (r10v11 com.paytm.sprint.sdk.SprintScreenViewModel$executeNetworkCycle$1)
 binds: [B:114:0x036c, B:20:0x0053] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x038c, blocks: (B:119:0x0384, B:125:0x039f, B:126:0x03a1, B:116:0x036f, B:113:0x0358, B:109:0x032d, B:105:0x030f), top: B:143:0x030f }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0390 A[Catch: Exception -> 0x0092, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x0092, blocks: (B:29:0x0088, B:34:0x00a7, B:38:0x00c4, B:56:0x014e, B:58:0x015f, B:59:0x0188, B:61:0x018e, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c8, B:70:0x01ce, B:72:0x01d8, B:73:0x01f4, B:75:0x01fa, B:77:0x0220, B:91:0x0244, B:93:0x024a, B:94:0x025e, B:96:0x026c, B:97:0x026e, B:99:0x02c7, B:101:0x02f1, B:123:0x0390, B:81:0x022a, B:83:0x0230, B:86:0x0237, B:88:0x023d), top: B:153:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0147  */
    /* JADX WARN: Code duplicated, block: B:58:0x015f A[Catch: Exception -> 0x0092, TryCatch #6 {Exception -> 0x0092, blocks: (B:29:0x0088, B:34:0x00a7, B:38:0x00c4, B:56:0x014e, B:58:0x015f, B:59:0x0188, B:61:0x018e, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c8, B:70:0x01ce, B:72:0x01d8, B:73:0x01f4, B:75:0x01fa, B:77:0x0220, B:91:0x0244, B:93:0x024a, B:94:0x025e, B:96:0x026c, B:97:0x026e, B:99:0x02c7, B:101:0x02f1, B:123:0x0390, B:81:0x022a, B:83:0x0230, B:86:0x0237, B:88:0x023d), top: B:153:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:61:0x018e A[Catch: Exception -> 0x0092, TryCatch #6 {Exception -> 0x0092, blocks: (B:29:0x0088, B:34:0x00a7, B:38:0x00c4, B:56:0x014e, B:58:0x015f, B:59:0x0188, B:61:0x018e, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c8, B:70:0x01ce, B:72:0x01d8, B:73:0x01f4, B:75:0x01fa, B:77:0x0220, B:91:0x0244, B:93:0x024a, B:94:0x025e, B:96:0x026c, B:97:0x026e, B:99:0x02c7, B:101:0x02f1, B:123:0x0390, B:81:0x022a, B:83:0x0230, B:86:0x0237, B:88:0x023d), top: B:153:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01b8 A[Catch: Exception -> 0x0092, TryCatch #6 {Exception -> 0x0092, blocks: (B:29:0x0088, B:34:0x00a7, B:38:0x00c4, B:56:0x014e, B:58:0x015f, B:59:0x0188, B:61:0x018e, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c8, B:70:0x01ce, B:72:0x01d8, B:73:0x01f4, B:75:0x01fa, B:77:0x0220, B:91:0x0244, B:93:0x024a, B:94:0x025e, B:96:0x026c, B:97:0x026e, B:99:0x02c7, B:101:0x02f1, B:123:0x0390, B:81:0x022a, B:83:0x0230, B:86:0x0237, B:88:0x023d), top: B:153:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01be A[Catch: Exception -> 0x0092, TryCatch #6 {Exception -> 0x0092, blocks: (B:29:0x0088, B:34:0x00a7, B:38:0x00c4, B:56:0x014e, B:58:0x015f, B:59:0x0188, B:61:0x018e, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c8, B:70:0x01ce, B:72:0x01d8, B:73:0x01f4, B:75:0x01fa, B:77:0x0220, B:91:0x0244, B:93:0x024a, B:94:0x025e, B:96:0x026c, B:97:0x026e, B:99:0x02c7, B:101:0x02f1, B:123:0x0390, B:81:0x022a, B:83:0x0230, B:86:0x0237, B:88:0x023d), top: B:153:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ce A[Catch: Exception -> 0x0092, TryCatch #6 {Exception -> 0x0092, blocks: (B:29:0x0088, B:34:0x00a7, B:38:0x00c4, B:56:0x014e, B:58:0x015f, B:59:0x0188, B:61:0x018e, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c8, B:70:0x01ce, B:72:0x01d8, B:73:0x01f4, B:75:0x01fa, B:77:0x0220, B:91:0x0244, B:93:0x024a, B:94:0x025e, B:96:0x026c, B:97:0x026e, B:99:0x02c7, B:101:0x02f1, B:123:0x0390, B:81:0x022a, B:83:0x0230, B:86:0x0237, B:88:0x023d), top: B:153:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fa A[Catch: Exception -> 0x0092, TryCatch #6 {Exception -> 0x0092, blocks: (B:29:0x0088, B:34:0x00a7, B:38:0x00c4, B:56:0x014e, B:58:0x015f, B:59:0x0188, B:61:0x018e, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c8, B:70:0x01ce, B:72:0x01d8, B:73:0x01f4, B:75:0x01fa, B:77:0x0220, B:91:0x0244, B:93:0x024a, B:94:0x025e, B:96:0x026c, B:97:0x026e, B:99:0x02c7, B:101:0x02f1, B:123:0x0390, B:81:0x022a, B:83:0x0230, B:86:0x0237, B:88:0x023d), top: B:153:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0220 A[Catch: Exception -> 0x0092, TryCatch #6 {Exception -> 0x0092, blocks: (B:29:0x0088, B:34:0x00a7, B:38:0x00c4, B:56:0x014e, B:58:0x015f, B:59:0x0188, B:61:0x018e, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c8, B:70:0x01ce, B:72:0x01d8, B:73:0x01f4, B:75:0x01fa, B:77:0x0220, B:91:0x0244, B:93:0x024a, B:94:0x025e, B:96:0x026c, B:97:0x026e, B:99:0x02c7, B:101:0x02f1, B:123:0x0390, B:81:0x022a, B:83:0x0230, B:86:0x0237, B:88:0x023d), top: B:153:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0226  */
    /* JADX WARN: Code duplicated, block: B:80:0x0228  */
    /* JADX WARN: Code duplicated, block: B:81:0x022a A[Catch: Exception -> 0x0092, TryCatch #6 {Exception -> 0x0092, blocks: (B:29:0x0088, B:34:0x00a7, B:38:0x00c4, B:56:0x014e, B:58:0x015f, B:59:0x0188, B:61:0x018e, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c8, B:70:0x01ce, B:72:0x01d8, B:73:0x01f4, B:75:0x01fa, B:77:0x0220, B:91:0x0244, B:93:0x024a, B:94:0x025e, B:96:0x026c, B:97:0x026e, B:99:0x02c7, B:101:0x02f1, B:123:0x0390, B:81:0x022a, B:83:0x0230, B:86:0x0237, B:88:0x023d), top: B:153:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0230 A[Catch: Exception -> 0x0092, TryCatch #6 {Exception -> 0x0092, blocks: (B:29:0x0088, B:34:0x00a7, B:38:0x00c4, B:56:0x014e, B:58:0x015f, B:59:0x0188, B:61:0x018e, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c8, B:70:0x01ce, B:72:0x01d8, B:73:0x01f4, B:75:0x01fa, B:77:0x0220, B:91:0x0244, B:93:0x024a, B:94:0x025e, B:96:0x026c, B:97:0x026e, B:99:0x02c7, B:101:0x02f1, B:123:0x0390, B:81:0x022a, B:83:0x0230, B:86:0x0237, B:88:0x023d), top: B:153:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0237 A[Catch: Exception -> 0x0092, TryCatch #6 {Exception -> 0x0092, blocks: (B:29:0x0088, B:34:0x00a7, B:38:0x00c4, B:56:0x014e, B:58:0x015f, B:59:0x0188, B:61:0x018e, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c8, B:70:0x01ce, B:72:0x01d8, B:73:0x01f4, B:75:0x01fa, B:77:0x0220, B:91:0x0244, B:93:0x024a, B:94:0x025e, B:96:0x026c, B:97:0x026e, B:99:0x02c7, B:101:0x02f1, B:123:0x0390, B:81:0x022a, B:83:0x0230, B:86:0x0237, B:88:0x023d), top: B:153:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:93:0x024a A[Catch: Exception -> 0x0092, TryCatch #6 {Exception -> 0x0092, blocks: (B:29:0x0088, B:34:0x00a7, B:38:0x00c4, B:56:0x014e, B:58:0x015f, B:59:0x0188, B:61:0x018e, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c8, B:70:0x01ce, B:72:0x01d8, B:73:0x01f4, B:75:0x01fa, B:77:0x0220, B:91:0x0244, B:93:0x024a, B:94:0x025e, B:96:0x026c, B:97:0x026e, B:99:0x02c7, B:101:0x02f1, B:123:0x0390, B:81:0x022a, B:83:0x0230, B:86:0x0237, B:88:0x023d), top: B:153:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:96:0x026c A[Catch: Exception -> 0x0092, TryCatch #6 {Exception -> 0x0092, blocks: (B:29:0x0088, B:34:0x00a7, B:38:0x00c4, B:56:0x014e, B:58:0x015f, B:59:0x0188, B:61:0x018e, B:62:0x01b2, B:64:0x01b8, B:66:0x01be, B:68:0x01c8, B:70:0x01ce, B:72:0x01d8, B:73:0x01f4, B:75:0x01fa, B:77:0x0220, B:91:0x0244, B:93:0x024a, B:94:0x025e, B:96:0x026c, B:97:0x026e, B:99:0x02c7, B:101:0x02f1, B:123:0x0390, B:81:0x022a, B:83:0x0230, B:86:0x0237, B:88:0x023d), top: B:153:0x002a }] */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0381, code lost:
    
        if (r0.restoreFocusStates(r4, r10) == r2) goto L118;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x015f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x018e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x01fa, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x024a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0073: MOVE (r8 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:116), block:B:27:0x0073 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v34, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v35, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v17, types: [com.paytm.sprint.sdk.SprintScreenViewModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19, types: [com.paytm.sprint.sdk.SprintScreenViewModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22, types: [com.paytm.sprint.sdk.SprintScreenViewModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25, types: [com.paytm.sprint.sdk.SprintScreenViewModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v26, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30, types: [com.paytm.sprint.sdk.SprintScreenViewModel] */
    /* JADX WARN: Type inference failed for: r3v31, types: [com.paytm.sprint.sdk.SprintScreenViewModel] */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.paytm.sprint.sdk.SprintScreenViewModel] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object executeNetworkCycle(com.paytm.sprint.sdk.SprintModel r43, boolean r44, kotlin.coroutines.Continuation<? super kotlin.Unit> r45) {
        /*
            Method dump skipped, instruction units count: 1020
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.SprintScreenViewModel.executeNetworkCycle(com.paytm.sprint.sdk.SprintModel, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object executeRetryFlow(SprintModel sprintModel, Continuation<? super Unit> continuation) {
        Object value;
        boolean z10 = sprintModel.getData().getDataUrl().length() > 0 || sprintModel.getResolvedDataType() == SprintDataType.INLINE;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this._uiState;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, SprintScreenUiState.copy$default((SprintScreenUiState) value, false, null, null, null, null, null, null, null, null, true, z10, false, false, true, false, false, false, null, 252415, null)));
        Object objExecuteNetworkCycle = executeNetworkCycle(sprintModel, z10, continuation);
        return objExecuteNetworkCycle == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteNetworkCycle : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object fetchCacheComponent(String str, long j10, Function1<? super Continuation<? super ResponseResult<CacheDataResponse>>, ? extends Object> function1, Continuation<? super Pair<String, ? extends CacheType>> continuation) {
        C24571 c24571;
        long jCurrentTimeMillis;
        String str2;
        SprintScreenViewModel sprintScreenViewModel;
        String str3;
        SprintScreenViewModel sprintScreenViewModel2;
        long j11;
        String str4;
        if (continuation instanceof C24571) {
            c24571 = (C24571) continuation;
            int i10 = c24571.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24571.label = i10 - Integer.MIN_VALUE;
            } else {
                c24571 = new C24571(continuation);
            }
        } else {
            c24571 = new C24571(continuation);
        }
        Object objELbhX59K = c24571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24571.label;
        if (i11 != 0) {
            if (i11 == 1) {
                jCurrentTimeMillis = c24571.J$0;
                str2 = (String) c24571.L$1;
                SprintScreenViewModel sprintScreenViewModel3 = (SprintScreenViewModel) c24571.L$0;
                try {
                    ResultKt.throwOnFailure(objELbhX59K);
                    sprintScreenViewModel2 = sprintScreenViewModel3;
                    str4 = str2;
                    try {
                        long jCurrentTimeMillis2 = TimeUtils_androidKt.currentTimeMillis() - jCurrentTimeMillis;
                        C24582 c24582 = sprintScreenViewModel2.new C24582(str4, jCurrentTimeMillis2, null);
                        AnonymousClass3 anonymousClass3 = sprintScreenViewModel2.new AnonymousClass3(str4, jCurrentTimeMillis2, null);
                        c24571.L$0 = sprintScreenViewModel2;
                        c24571.L$1 = str4;
                        c24571.J$0 = jCurrentTimeMillis;
                        c24571.label = 2;
                        objELbhX59K = ((ResponseResult) objELbhX59K).fold(c24582, anonymousClass3, c24571);
                        if (objELbhX59K != coroutine_suspended) {
                            j11 = jCurrentTimeMillis;
                            sprintScreenViewModel = sprintScreenViewModel2;
                        }
                        return coroutine_suspended;
                    } catch (Exception unused) {
                        j11 = jCurrentTimeMillis;
                        sprintScreenViewModel = sprintScreenViewModel2;
                        str3 = str4;
                        sprintScreenViewModel.monitor.logCacheFetch(str3, false, TimeUtils_androidKt.currentTimeMillis() - j11, null);
                        return TuplesKt.to(null, null);
                    }
                } catch (Exception unused2) {
                    str3 = str2;
                    sprintScreenViewModel = sprintScreenViewModel3;
                    j11 = jCurrentTimeMillis;
                    sprintScreenViewModel.monitor.logCacheFetch(str3, false, TimeUtils_androidKt.currentTimeMillis() - j11, null);
                    return TuplesKt.to(null, null);
                }
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = c24571.J$0;
            String str5 = (String) c24571.L$1;
            sprintScreenViewModel = (SprintScreenViewModel) c24571.L$0;
            try {
                ResultKt.throwOnFailure(objELbhX59K);
                str4 = str5;
            } catch (Exception unused3) {
                str3 = str5;
            }
            try {
                return (Pair) objELbhX59K;
            } catch (Exception unused4) {
                str3 = str4;
                sprintScreenViewModel.monitor.logCacheFetch(str3, false, TimeUtils_androidKt.currentTimeMillis() - j11, null);
                return TuplesKt.to(null, null);
            }
        }
        ResultKt.throwOnFailure(objELbhX59K);
        jCurrentTimeMillis = TimeUtils_androidKt.currentTimeMillis();
        try {
            SprintScreenViewModel$fetchCacheComponent$result$1 sprintScreenViewModel$fetchCacheComponent$result$1 = new SprintScreenViewModel$fetchCacheComponent$result$1(function1, null);
            c24571.L$0 = this;
            str2 = str;
            try {
                c24571.L$1 = str2;
                c24571.J$0 = jCurrentTimeMillis;
                c24571.label = 1;
                objELbhX59K = PxxW8Q1.eLbhX59K(j10, sprintScreenViewModel$fetchCacheComponent$result$1, c24571);
                if (objELbhX59K != coroutine_suspended) {
                    sprintScreenViewModel2 = this;
                    str4 = str2;
                    long jCurrentTimeMillis3 = TimeUtils_androidKt.currentTimeMillis() - jCurrentTimeMillis;
                    C24582 c24583 = sprintScreenViewModel2.new C24582(str4, jCurrentTimeMillis3, null);
                    AnonymousClass3 anonymousClass4 = sprintScreenViewModel2.new AnonymousClass3(str4, jCurrentTimeMillis3, null);
                    c24571.L$0 = sprintScreenViewModel2;
                    c24571.L$1 = str4;
                    c24571.J$0 = jCurrentTimeMillis;
                    c24571.label = 2;
                    objELbhX59K = ((ResponseResult) objELbhX59K).fold(c24583, anonymousClass4, c24571);
                    if (objELbhX59K != coroutine_suspended) {
                        j11 = jCurrentTimeMillis;
                        sprintScreenViewModel = sprintScreenViewModel2;
                        return (Pair) objELbhX59K;
                    }
                }
                return coroutine_suspended;
            } catch (Exception unused5) {
                sprintScreenViewModel = this;
                str3 = str2;
                j11 = jCurrentTimeMillis;
                sprintScreenViewModel.monitor.logCacheFetch(str3, false, TimeUtils_androidKt.currentTimeMillis() - j11, null);
                return TuplesKt.to(null, null);
            }
        } catch (Exception unused6) {
            str2 = str;
        }
        sprintScreenViewModel.monitor.logCacheFetch(str3, false, TimeUtils_androidKt.currentTimeMillis() - j11, null);
        return TuplesKt.to(null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchCacheCycle(SprintModel sprintModel, boolean z10, CacheService cacheService, long j10, Continuation<? super CacheCycleResult> continuation) {
        return kotlinx.coroutines.YcaGN.dUI84(new C24592(z10, sprintModel, j10, cacheService, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x00de  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object fetchDataJsonForReload(SprintModel sprintModel, boolean z10, Continuation<? super Pair<String, ? extends CacheType>> continuation) {
        C24601 c24601;
        SprintScreenViewModel sprintScreenViewModel;
        SprintModel sprintModel2;
        boolean z11;
        SprintScreenViewModel sprintScreenViewModel2;
        long j10;
        String str;
        if (continuation instanceof C24601) {
            c24601 = (C24601) continuation;
            int i10 = c24601.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24601.label = i10 - Integer.MIN_VALUE;
            } else {
                c24601 = new C24601(continuation);
            }
        } else {
            c24601 = new C24601(continuation);
        }
        C24601 c24602 = c24601;
        Object objFetchCacheComponent = c24602.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24602.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objFetchCacheComponent);
            String dataUrl = sprintModel.getData().getDataUrl();
            long cacheTimeout = getConfig().getCacheTimeout();
            C24612 c24612 = new C24612(sprintModel, z10, null);
            c24602.L$0 = this;
            c24602.L$1 = sprintModel;
            c24602.Z$0 = z10;
            c24602.label = 1;
            objFetchCacheComponent = fetchCacheComponent(dataUrl, cacheTimeout, c24612, c24602);
            if (objFetchCacheComponent != coroutine_suspended) {
                sprintScreenViewModel = this;
                sprintModel2 = sprintModel;
                z11 = z10;
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            boolean z12 = c24602.Z$0;
            SprintModel sprintModel3 = (SprintModel) c24602.L$1;
            SprintScreenViewModel sprintScreenViewModel3 = (SprintScreenViewModel) c24602.L$0;
            ResultKt.throwOnFailure(objFetchCacheComponent);
            sprintModel2 = sprintModel3;
            sprintScreenViewModel = sprintScreenViewModel3;
            z11 = z12;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = c24602.J$0;
            sprintScreenViewModel2 = (SprintScreenViewModel) c24602.L$0;
            ResultKt.throwOnFailure(objFetchCacheComponent);
        }
        str = (String) ((Pair) objFetchCacheComponent).component1();
        sprintScreenViewModel2.monitor.onNetworkCycleComplete(str != null, TimeUtils_androidKt.currentTimeMillis() - j10);
        if (str != null) {
            return TuplesKt.to(str, CacheType.NETWORK_CACHE);
        }
        return TuplesKt.to(null, null);
        Pair pair = (Pair) objFetchCacheComponent;
        String str2 = (String) pair.component1();
        CacheType cacheType = (CacheType) pair.component2();
        if (str2 != null) {
            return TuplesKt.to(str2, cacheType);
        }
        if (sprintModel2.getResolvedDataType() == SprintDataType.NETWORK) {
            sprintScreenViewModel.monitor.onNetworkCycleStart();
            long jCurrentTimeMillis = TimeUtils_androidKt.currentTimeMillis();
            HttpClient httpClient = sprintScreenViewModel.getHttpClient();
            CacheService cacheService = sprintScreenViewModel.getCacheService();
            long networkTimeout = sprintScreenViewModel.getConfig().getNetworkTimeout();
            c24602.L$0 = sprintScreenViewModel;
            c24602.L$1 = null;
            c24602.J$0 = jCurrentTimeMillis;
            c24602.label = 2;
            Object objFetchNetworkComponent = sprintScreenViewModel.fetchNetworkComponent(sprintModel2, false, httpClient, cacheService, networkTimeout, z11, c24602);
            if (objFetchNetworkComponent != coroutine_suspended) {
                sprintScreenViewModel2 = sprintScreenViewModel;
                objFetchCacheComponent = objFetchNetworkComponent;
                j10 = jCurrentTimeMillis;
                str = (String) ((Pair) objFetchCacheComponent).component1();
                sprintScreenViewModel2.monitor.onNetworkCycleComplete(str != null, TimeUtils_androidKt.currentTimeMillis() - j10);
                if (str != null) {
                    return TuplesKt.to(str, CacheType.NETWORK_CACHE);
                }
            }
            return coroutine_suspended;
        }
        return TuplesKt.to(null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:50:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x012d  */
    /* JADX WARN: Code duplicated, block: B:52:0x012f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0168  */
    /* JADX WARN: Code duplicated, block: B:59:0x016a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0194  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object fetchNetworkComponent(SprintModel sprintModel, boolean z10, HttpClient httpClient, CacheService cacheService, long j10, boolean z11, Continuation<? super Pair<String, ? extends NetworkErrorType>> continuation) {
        C24621 c24621;
        String str;
        long j11;
        Object obj;
        String str2;
        SprintScreenViewModel sprintScreenViewModel;
        Ref.ObjectRef objectRef;
        boolean z12;
        String str3;
        long j12;
        NetworkErrorType errorType;
        String str4;
        long jCurrentTimeMillis;
        SprintLogger sprintLogger;
        SprintLogger.Level level;
        boolean z13;
        boolean z14;
        if (continuation instanceof C24621) {
            c24621 = (C24621) continuation;
            int i10 = c24621.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24621.label = i10 - Integer.MIN_VALUE;
            } else {
                c24621 = new C24621(continuation);
            }
        } else {
            c24621 = new C24621(continuation);
        }
        C24621 c24622 = c24621;
        Object objELbhX59K = c24622.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24622.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j12 = c24622.J$0;
            objectRef = (Ref.ObjectRef) c24622.L$3;
            str3 = (String) c24622.L$2;
            str2 = (String) c24622.L$1;
            sprintScreenViewModel = (SprintScreenViewModel) c24622.L$0;
            try {
                ResultKt.throwOnFailure(objELbhX59K);
                j11 = j12;
                z12 = true;
                try {
                    str4 = (String) objELbhX59K;
                    jCurrentTimeMillis = TimeUtils_androidKt.currentTimeMillis() - j11;
                    sprintLogger = SprintLogger.INSTANCE;
                    level = SprintLogger.Level.DEBUG;
                    if (sprintLogger.isEnabled(level)) {
                        if (str4 != null) {
                            z14 = z12;
                        } else {
                            z14 = false;
                        }
                        sprintLogger.log(level, "SprintVM", "  fetchNetworkComponent(" + str3 + "): done in " + jCurrentTimeMillis + "ms, success=" + z14 + ", errorType=" + objectRef.element);
                    }
                    SprintScreenMonitor sprintScreenMonitor = sprintScreenViewModel.monitor;
                    if (str4 != null) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    sprintScreenMonitor.logNetworkFetch(str2, z13, jCurrentTimeMillis);
                    return TuplesKt.to(str4, objectRef.element);
                } catch (LV4CzgpJ unused) {
                    obj = null;
                    sprintScreenViewModel.monitor.logNetworkFetch(str2, false, TimeUtils_androidKt.currentTimeMillis() - j11);
                    return TuplesKt.to(obj, NetworkErrorType.TIMEOUT);
                } catch (Exception e10) {
                    e = e10;
                    j12 = j11;
                    sprintScreenViewModel.monitor.logNetworkFetch(str2, false, TimeUtils_androidKt.currentTimeMillis() - j12);
                    errorType = (NetworkErrorType) objectRef.element;
                    if (errorType == null) {
                        errorType = sprintScreenViewModel.getErrorType(e);
                    }
                    return TuplesKt.to(null, errorType);
                }
            } catch (LV4CzgpJ unused2) {
                j11 = j12;
                obj = null;
                sprintScreenViewModel.monitor.logNetworkFetch(str2, false, TimeUtils_androidKt.currentTimeMillis() - j11);
                return TuplesKt.to(obj, NetworkErrorType.TIMEOUT);
            } catch (Exception e11) {
                e = e11;
                sprintScreenViewModel.monitor.logNetworkFetch(str2, false, TimeUtils_androidKt.currentTimeMillis() - j12);
                errorType = (NetworkErrorType) objectRef.element;
                if (errorType == null) {
                    errorType = sprintScreenViewModel.getErrorType(e);
                }
                return TuplesKt.to(null, errorType);
            }
        }
        ResultKt.throwOnFailure(objELbhX59K);
        String layoutUrl = z10 ? sprintModel.getLayout().getLayoutUrl() : sprintModel.getData().getDataUrl();
        SprintDataType resolvedLayoutType = z10 ? sprintModel.getResolvedLayoutType() : sprintModel.getResolvedDataType();
        Map<String, Object> metaCommands = z10 ? sprintModel.getLayout().getMetaCommands() : sprintModel.getData().getMetaCommands();
        String str5 = z10 ? "layout" : "data";
        long jCurrentTimeMillis2 = TimeUtils_androidKt.currentTimeMillis();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
        SprintLogger.Level level2 = SprintLogger.Level.DEBUG;
        if (sprintLogger2.isEnabled(level2)) {
            sprintLogger2.log(level2, "SprintVM", "fetchNetworkComponent(" + str5 + "): url=" + layoutUrl + ", resolvedType=" + resolvedLayoutType + ", timeout=" + j10 + "ms");
        }
        try {
            j11 = jCurrentTimeMillis2;
            str = layoutUrl;
            try {
                SprintScreenViewModel$fetchNetworkComponent$json$1 sprintScreenViewModel$fetchNetworkComponent$json$1 = new SprintScreenViewModel$fetchNetworkComponent$json$1(resolvedLayoutType, httpClient, str, metaCommands, z10, sprintModel, z11, cacheService, str5, objectRef2, this, null);
                c24622.L$0 = this;
                c24622.L$1 = str;
                c24622.L$2 = str5;
                c24622.L$3 = objectRef2;
                c24622.J$0 = j11;
                z12 = true;
                c24622.label = 1;
                objELbhX59K = PxxW8Q1.eLbhX59K(j10, sprintScreenViewModel$fetchNetworkComponent$json$1, c24622);
                if (objELbhX59K == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str5;
                objectRef = objectRef2;
                sprintScreenViewModel = this;
                str2 = str;
                str4 = (String) objELbhX59K;
                jCurrentTimeMillis = TimeUtils_androidKt.currentTimeMillis() - j11;
                sprintLogger = SprintLogger.INSTANCE;
                level = SprintLogger.Level.DEBUG;
                if (sprintLogger.isEnabled(level)) {
                    if (str4 != null) {
                        z14 = z12;
                    } else {
                        z14 = false;
                    }
                    sprintLogger.log(level, "SprintVM", "  fetchNetworkComponent(" + str3 + "): done in " + jCurrentTimeMillis + "ms, success=" + z14 + ", errorType=" + objectRef.element);
                }
                SprintScreenMonitor sprintScreenMonitor2 = sprintScreenViewModel.monitor;
                if (str4 != null) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                sprintScreenMonitor2.logNetworkFetch(str2, z13, jCurrentTimeMillis);
                return TuplesKt.to(str4, objectRef.element);
            } catch (LV4CzgpJ unused3) {
                str2 = str;
                sprintScreenViewModel = this;
                obj = null;
                sprintScreenViewModel.monitor.logNetworkFetch(str2, false, TimeUtils_androidKt.currentTimeMillis() - j11);
                return TuplesKt.to(obj, NetworkErrorType.TIMEOUT);
            } catch (Exception e12) {
                e = e12;
                str2 = str;
                objectRef = objectRef2;
                sprintScreenViewModel = this;
                j12 = j11;
                sprintScreenViewModel.monitor.logNetworkFetch(str2, false, TimeUtils_androidKt.currentTimeMillis() - j12);
                errorType = (NetworkErrorType) objectRef.element;
                if (errorType == null) {
                    errorType = sprintScreenViewModel.getErrorType(e);
                }
                return TuplesKt.to(null, errorType);
            }
        } catch (LV4CzgpJ unused4) {
            j11 = jCurrentTimeMillis2;
            obj = null;
            str2 = layoutUrl;
            sprintScreenViewModel = this;
            sprintScreenViewModel.monitor.logNetworkFetch(str2, false, TimeUtils_androidKt.currentTimeMillis() - j11);
            return TuplesKt.to(obj, NetworkErrorType.TIMEOUT);
        } catch (Exception e13) {
            e = e13;
            str = layoutUrl;
            j11 = jCurrentTimeMillis2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchNetworkCycle(SprintModel sprintModel, boolean z10, HttpClient httpClient, CacheService cacheService, long j10, Continuation<? super NetworkCycleResult> continuation) {
        return kotlinx.coroutines.YcaGN.dUI84(new C24632(z10, this, sprintModel, httpClient, cacheService, j10, null), continuation);
    }

    private final String generateErrorMessage(NetworkCycleResult result, NetworkErrorType errorType, boolean hasDataUrl) {
        boolean layoutFailed;
        if (result != null) {
            NetworkErrorType layoutErrorType = result.getLayoutErrorType();
            NetworkErrorType networkErrorType = NetworkErrorType.NO_CONNECTION;
            if (layoutErrorType == networkErrorType || result.getDataErrorType() == networkErrorType) {
                return "No internet detected";
            }
        } else if (errorType == NetworkErrorType.NO_CONNECTION) {
            return "No internet detected";
        }
        boolean dataFailed = false;
        if (result != null) {
            layoutFailed = result.getLayoutFailed();
        } else {
            layoutFailed = errorType != null;
        }
        if (result != null) {
            dataFailed = result.getDataFailed();
        } else if (errorType != null && hasDataUrl) {
            dataFailed = true;
        }
        if (layoutFailed && dataFailed) {
            return "Something went wrong (layout and data missing)";
        }
        if (layoutFailed) {
            return "Something went wrong (layout missing)";
        }
        return dataFailed ? "Something went wrong (data missing)" : "Something went wrong";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CacheService getCacheService() {
        return this.dependencies.getCacheService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComponentCacheService getComponentCache() {
        return this.dependencies.getComponentCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SprintConfig getConfig() {
        return this.dependencies.getConfig();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NetworkErrorType getErrorType(Throwable e10) {
        if (e10 instanceof LV4CzgpJ) {
            return NetworkErrorType.TIMEOUT;
        }
        if ((e10 instanceof NetworkException) && ((NetworkException) e10).getCode() == -3) {
            return NetworkErrorType.NO_CONNECTION;
        }
        if (e10.getCause() instanceof NetworkException) {
            Throwable cause = e10.getCause();
            Intrinsics.checkNotNull(cause, "null cannot be cast to non-null type com.paytm.sprint.sdk.network.NetworkException");
            if (((NetworkException) cause).getCode() == -3) {
                return NetworkErrorType.NO_CONNECTION;
            }
        }
        return NetworkErrorType.OTHER;
    }

    private final HttpClient getHttpClient() {
        return this.dependencies.getHttpClient();
    }

    private final LayoutParser getLayoutParser() {
        return this.dependencies.getLayoutParser();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleCacheException(SprintModel sprintModel, boolean z10, Exception exc, Continuation<? super Unit> continuation) {
        Object value;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this._uiState;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, SprintScreenUiState.copy$default((SprintScreenUiState) value, false, null, null, null, null, null, null, null, null, true, z10, false, false, false, false, false, false, null, 260607, null)));
        Object objExecuteNetworkCycle = executeNetworkCycle(sprintModel, z10, continuation);
        return objExecuteNetworkCycle == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteNetworkCycle : Unit.INSTANCE;
    }

    private final void handleNetworkException(Exception e10, boolean hasDataUrl) {
        NetworkErrorType networkErrorType;
        Object value;
        SprintLogger sprintLogger = SprintLogger.INSTANCE;
        SprintLogger.Level level = SprintLogger.Level.DEBUG;
        if (sprintLogger.isEnabled(level)) {
            sprintLogger.log(level, "SprintVM", "handleNetworkException: " + Reflection.getOrCreateKotlinClass(e10.getClass()).getSimpleName() + ": " + e10.getMessage());
        }
        NetworkErrorType errorType = getErrorType(e10);
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this._uiState;
        while (true) {
            Object value2 = itX6BnZf.getValue();
            kotlinx.coroutines.flow.ItX6BnZf itX6BnZf2 = itX6BnZf;
            networkErrorType = errorType;
            if (itX6BnZf2.compareAndSet(value2, SprintScreenUiState.copy$default((SprintScreenUiState) value2, false, null, null, null, null, null, null, null, null, false, false, true, hasDataUrl, false, false, false, false, null, 255999, null))) {
                break;
            }
            itX6BnZf = itX6BnZf2;
            errorType = networkErrorType;
        }
        if (!shouldShowError(hasValidCache(hasDataUrl))) {
            kotlinx.coroutines.flow.ItX6BnZf itX6BnZf3 = this._uiState;
            do {
                value = itX6BnZf3.getValue();
            } while (!itX6BnZf3.compareAndSet(value, SprintScreenUiState.copy$default((SprintScreenUiState) value, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, false, null, 262142, null)));
        } else {
            kotlinx.coroutines.flow.ItX6BnZf itX6BnZf4 = this._uiState;
            while (true) {
                Object value3 = itX6BnZf4.getValue();
                NetworkErrorType networkErrorType2 = networkErrorType;
                if (itX6BnZf4.compareAndSet(value3, SprintScreenUiState.copy$default((SprintScreenUiState) value3, false, generateErrorMessage(null, networkErrorType2, hasDataUrl), null, null, null, null, null, null, null, false, false, false, false, false, false, false, false, null, 262140, null))) {
                    return;
                } else {
                    networkErrorType = networkErrorType2;
                }
            }
        }
    }

    private final boolean hasValidCache(boolean hasDataUrl) {
        String str;
        SprintScreenUiState sprintScreenUiState = (SprintScreenUiState) this._uiState.getValue();
        String str2 = this.cacheLayoutJson;
        return (str2 != null && str2.length() != 0 && !sprintScreenUiState.getCacheLayoutFailed()) && (!hasDataUrl || ((str = this.cacheDataJson) != null && str.length() != 0 && !sprintScreenUiState.getCacheDataFailed()));
    }

    private final String hostNamespaceFlowBindKey(String namespace, String normalizedStoreAt) {
        return namespace + "|" + normalizedStoreAt;
    }

    private final boolean isLocalOnly(SprintModel model, boolean hasDataUrl) {
        SprintDataType resolvedLayoutType = model.getResolvedLayoutType();
        SprintDataType sprintDataType = SprintDataType.LOCAL_JSON;
        return (resolvedLayoutType == sprintDataType) && (!hasDataUrl || model.getResolvedDataType() == sprintDataType || model.getResolvedDataType() == SprintDataType.INLINE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String jqlResolver$lambda$5(SprintScreenViewModel sprintScreenViewModel, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String str = (String) sprintScreenViewModel.getBindsValue().getValue(path);
        if (str == null) {
            String strRemovePrefix = StringsKt.removePrefix(path, (CharSequence) "$.");
            Object value = sprintScreenViewModel.getStateProvider().getValue(strRemovePrefix);
            str = null;
            if (value != null) {
                if (!(value instanceof Map)) {
                    return value.toString();
                }
                List listSplit$default = StringsKt.split$default((CharSequence) strRemovePrefix, new String[]{"."}, false, 0, 6, (Object) null);
                if (listSplit$default.size() >= 2) {
                    String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.dropLast(listSplit$default, 1), ".", null, null, 0, null, null, 62, null);
                    String str2 = (String) CollectionsKt.last(listSplit$default);
                    Object value2 = sprintScreenViewModel.getStateProvider().getValue(strJoinToString$default);
                    if (value2 instanceof Map) {
                        Object obj = ((Map) value2).get(str2);
                        if (obj != null) {
                            return obj.toString();
                        }
                        return null;
                    }
                }
                return value.toString();
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean jsonBodyIsValid(String body) {
        try {
            Db.AAnYcst.zDWsfFRp.oZ7qYn(body);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private final void launchPrefetch(LayoutComponent tree) {
        try {
            List<DataProviderPrefetcher.Task> listCollectTasks = DataProviderPrefetcher.INSTANCE.collectTasks(tree, getBindsValue());
            if (listCollectTasks.isEmpty()) {
                return;
            }
            List<DataProviderPrefetcher.Task> list = listCollectTasks;
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                getBindsValue().registerPrefetchInFlight(((DataProviderPrefetcher.Task) it2.next()).getConfig().getStoreAt());
            }
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.DEBUG;
            if (sprintLogger.isEnabled(level)) {
                int size = listCollectTasks.size();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it3 = list.iterator();
                while (it3.hasNext()) {
                    arrayList.add(((DataProviderPrefetcher.Task) it3.next()).getConfig().getStoreAt());
                }
                sprintLogger.log(level, "SprintVM", "prefetch launched " + size + " block(s): " + arrayList);
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new C24643(listCollectTasks, this, null), 3, null);
        } catch (Exception e10) {
            SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
            SprintLogger.Level level2 = SprintLogger.Level.DEBUG;
            if (sprintLogger2.isEnabled(level2)) {
                sprintLogger2.log(level2, "SprintVM", "prefetch collect failed (non-fatal): " + e10.getMessage());
            }
        }
    }

    private final void logRenderCycle(LayoutComponent component) {
        RenderCycle renderCycle = ((SprintScreenUiState) this._uiState.getValue()).getRenderCycle();
        if (renderCycle == RenderCycle.CACHE || renderCycle == RenderCycle.NETWORK) {
            this.monitor.logRenderCycle(renderCycle, INSTANCE.countComponents(component));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x02f7 A[LOOP:0: B:100:0x02b8->B:104:0x02f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:107:0x02fd A[Catch: Exception -> 0x02fa, TRY_ENTER, TryCatch #1 {Exception -> 0x02fa, blocks: (B:89:0x0273, B:91:0x027d, B:107:0x02fd, B:108:0x0309), top: B:126:0x0273 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x034c  */
    /* JADX WARN: Code duplicated, block: B:126:0x0273 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x02f2 A[EDGE_INSN: B:129:0x02f2->B:102:0x02f2 BREAK  A[LOOP:0: B:100:0x02b8->B:104:0x02f7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0212  */
    /* JADX WARN: Code duplicated, block: B:83:0x022b  */
    /* JADX WARN: Code duplicated, block: B:91:0x027d A[Catch: Exception -> 0x02fa, TRY_LEAVE, TryCatch #1 {Exception -> 0x02fa, blocks: (B:89:0x0273, B:91:0x027d, B:107:0x02fd, B:108:0x0309), top: B:126:0x0273 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0296  */
    /* JADX WARN: Code duplicated, block: B:98:0x02b0  */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01f2, code lost:
    
        if (ensureBundlesForCurrentTree(r3) == r4) goto L97;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:113:0x034c, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object parseAndSetComponent(java.lang.String r35, com.paytm.sprint.sdk.network.SprintResponseSource r36, kotlin.coroutines.Continuation<? super kotlin.Unit> r37) {
        /*
            Method dump skipped, instruction units count: 980
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.SprintScreenViewModel.parseAndSetComponent(java.lang.String, com.paytm.sprint.sdk.network.SprintResponseSource, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object parseAndSetComponent$default(SprintScreenViewModel sprintScreenViewModel, String str, SprintResponseSource sprintResponseSource, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            sprintResponseSource = SprintResponseSource.NETWORK;
        }
        return sprintScreenViewModel.parseAndSetComponent(str, sprintResponseSource, continuation);
    }

    private final void parseAndSetTheme(String dataJson, SprintResponseSource source) {
        SDUIThemeData sDUIThemeData;
        SDUIThemeData theme;
        Object value;
        String colorValue$sprint_sdk_release = null;
        if (dataJson != null) {
            try {
                if (dataJson.length() == 0) {
                    theme = new SDUIThemeData(null, null, null, null, 15, null);
                } else {
                    JsonElement jsonElementOZ7qYn = Db.AAnYcst.zDWsfFRp.oZ7qYn(applyResponseInterceptors(dataJson, SprintDocumentType.DATA, source));
                    com.paytm.sprint.sdk.sdui.engine.LayoutParser layoutParser = com.paytm.sprint.sdk.sdui.engine.LayoutParser.INSTANCE;
                    Object obj = Db.JQAVH.yxejkub(jsonElementOZ7qYn).get("theme");
                    JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
                    JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get("colors") : null;
                    JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                    colorValue$sprint_sdk_release = layoutParser.parseColorValue$sprint_sdk_release(jsonObject2 != null ? (JsonElement) jsonObject2.get("background") : null);
                    theme = ThemeParser.INSTANCE.parseTheme(Db.JQAVH.yxejkub(jsonElementOZ7qYn));
                }
            } catch (Exception unused) {
                sDUIThemeData = new SDUIThemeData(null, null, null, null, 15, null);
            }
        } else {
            theme = new SDUIThemeData(null, null, null, null, 15, null);
        }
        sDUIThemeData = theme;
        this.dataThemeBackgroundExplicit = colorValue$sprint_sdk_release;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this._uiState;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, SprintScreenUiState.copy$default((SprintScreenUiState) value, false, null, null, null, null, sDUIThemeData, null, null, null, false, false, false, false, false, false, false, false, null, 262111, null)));
        refreshChrome();
    }

    public static /* synthetic */ void parseAndSetTheme$default(SprintScreenViewModel sprintScreenViewModel, String str, SprintResponseSource sprintResponseSource, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            sprintResponseSource = SprintResponseSource.NETWORK;
        }
        sprintScreenViewModel.parseAndSetTheme(str, sprintResponseSource);
    }

    private final JsonObject parseJsonObjectOrEmpty(String jsonString) {
        try {
            JsonElement jsonElementOZ7qYn = this.bindJson.oZ7qYn(jsonString);
            return jsonElementOZ7qYn instanceof JsonObject ? (JsonObject) jsonElementOZ7qYn : new JsonObject(MapsKt.emptyMap());
        } catch (Exception unused) {
            return new JsonObject(MapsKt.emptyMap());
        }
    }

    private final String reactiveDataProviderJobKey(String normalizedStoreAt, String sourceKey, String method) {
        return normalizedStoreAt + "|" + sourceKey + "|" + method;
    }

    private final void reapplyStateToBindsAfterDataReplace() {
        syncStateToBindsValue(getStateProvider().getAll());
        DefaultStateProvider defaultStateProvider = this.observedExternalProvider;
        if (defaultStateProvider != null) {
            syncStateToBindsValue(defaultStateProvider.getAll());
        }
        syncStateToBindsValue(this.seededExternalState);
    }

    private final void rebuildBindsFromCanonicalAndHost(boolean bumpDataProviderDocumentEpoch) {
        Map mutableMap = MapsKt.toMutableMap(this.canonicalDataRoot);
        for (Map.Entry<String, JsonObject> entry : this.hostDataByNamespace.entrySet()) {
            mutableMap.put(entry.getKey(), entry.getValue());
        }
        getBindsValue().setJsonData((JsonElement) new JsonObject(mutableMap), true, bumpDataProviderDocumentEpoch);
        reapplyStateToBindsAfterDataReplace();
    }

    public static /* synthetic */ void rebuildBindsFromCanonicalAndHost$default(SprintScreenViewModel sprintScreenViewModel, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        sprintScreenViewModel.rebuildBindsFromCanonicalAndHost(z10);
    }

    private final void refreshChrome() {
        SprintScreenChrome sprintScreenChromeResolveChrome = resolveChrome();
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this._uiState;
        while (true) {
            Object value = itX6BnZf.getValue();
            kotlinx.coroutines.flow.ItX6BnZf itX6BnZf2 = itX6BnZf;
            if (itX6BnZf2.compareAndSet(value, SprintScreenUiState.copy$default((SprintScreenUiState) value, false, null, null, null, null, null, sprintScreenChromeResolveChrome, null, null, false, false, false, false, false, false, false, false, null, 262079, null))) {
                break;
            } else {
                itX6BnZf = itX6BnZf2;
            }
        }
        if (((SprintScreenUiState) this._uiState.getValue()).isDebugMode()) {
            String str = getConfig().getColorDelegate() != null ? ResourceTraceBuffer.ChromeEntry.DARK_MODE_FROM_COLOR_DELEGATE : ResourceTraceBuffer.ChromeEntry.DARK_MODE_DEFAULT;
            ResourceTraceBuffer resourceTraceBuffer = this.resourceTraceBuffer;
            String pageBackground = sprintScreenChromeResolveChrome.getPageBackground();
            String pageBackgroundSource = sprintScreenChromeResolveChrome.getPageBackgroundSource();
            if (pageBackgroundSource == null) {
                pageBackgroundSource = "none";
            }
            resourceTraceBuffer.setChrome(new ResourceTraceBuffer.ChromeEntry(pageBackground, pageBackgroundSource, sprintScreenChromeResolveChrome.isDarkMode(), str));
        }
    }

    private final void requireValidHostNamespace(String namespace) {
        if (hostNamespaceRegex.matches(namespace)) {
            return;
        }
        throw new IllegalArgumentException(("Invalid host namespace '" + namespace + "': use [a-zA-Z_][a-zA-Z0-9_]* (distinct from server JSON top-level keys).").toString());
    }

    private final void resetState() {
        this.pendingDeferredNetwork = false;
        cancelAllHostNamespaceFlowBinds();
        cancelAllReactiveDataProviderStreams();
        this.cacheLayoutJson = null;
        this.cacheDataJson = null;
        this.networkLayoutJson = null;
        this.networkDataJson = null;
        this.lastParsedHash = null;
        this.canonicalDataRoot = new JsonObject(MapsKt.emptyMap());
        this.hostDataByNamespace.clear();
        this.initialStateApplied = false;
        this.appliedInitialStateKeys = SetsKt.emptySet();
        SprintLogger.INSTANCE.unregisterDebugSink(this);
        this.debugEventBuffer.clear();
        this.resourceTraceBuffer.clear();
        this.dataTraceBuffer.clear();
        this.paginationTraceBuffer.clear();
        this.analyticsTraceBuffer.clear();
        this.renderTraceBuffer.clear();
        this._uiState.setValue(new SprintScreenUiState(false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, this.dependencies.isDebugMode(), false, null, 229375, null));
    }

    private final SprintScreenChrome resolveChrome() {
        Pair pair;
        String str = this.layoutChromeBackground;
        PaintedChromeBackground paintedChromeBackground = null;
        if (str == null || StringsKt.isBlank(str)) {
            String str2 = this.dataThemeBackgroundExplicit;
            if (str2 == null || StringsKt.isBlank(str2)) {
                String defaultPageBackground = getConfig().getDefaultPageBackground();
                pair = (defaultPageBackground == null || StringsKt.isBlank(defaultPageBackground)) ? TuplesKt.to(null, null) : TuplesKt.to(getConfig().getDefaultPageBackground(), "config_default");
            } else {
                pair = TuplesKt.to(this.dataThemeBackgroundExplicit, "data_theme");
            }
        } else {
            pair = TuplesKt.to(this.layoutChromeBackground, "layout_chrome");
        }
        String str3 = (String) pair.component1();
        String str4 = (String) pair.component2();
        SprintColorDelegate colorDelegate = getConfig().getColorDelegate();
        boolean zIsDarkMode = colorDelegate != null ? colorDelegate.isDarkMode() : false;
        PaintedChromeBackground paintedChromeBackground2 = this.paintedChromeBackground;
        if (paintedChromeBackground2 != null && Intrinsics.areEqual(paintedChromeBackground2.getCandidate(), str3) && paintedChromeBackground2.isDarkMode() == zIsDarkMode) {
            paintedChromeBackground = paintedChromeBackground2;
        }
        return new SprintScreenChrome(paintedChromeBackground != null ? paintedChromeBackground.getHex() : bestEffortResolveColorString(str3), zIsDarkMode, str3, str4);
    }

    private final void seedSafeAreaTopFromModelExtras(SprintModel model) {
        Integer intOrNull;
        String str = model.getExtras().get(SprintSafeAreaDelegateKt.SAFE_AREA_TOP_EXTRA);
        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
            return;
        }
        getStateProvider().setValue(SprintSafeAreaDelegateKt.SAFE_AREA_TOP_EXTRA, intOrNull);
        getStateProvider().setValueFromSource(DataSource.SPRINT_UI_STATE, SprintSafeAreaDelegateKt.SAFE_AREA_TOP_EXTRA, intOrNull);
    }

    private final void setRenderSourceState(String renderSource) {
        getStateProvider().setValueFromSource(DataSource.SPRINT_UI_STATE, "renderSource", renderSource);
    }

    private final boolean shouldRenderFromCache(boolean hasDataUrl, boolean localOnly, boolean inline) {
        String str;
        SprintScreenUiState sprintScreenUiState = (SprintScreenUiState) this._uiState.getValue();
        String str2 = this.cacheLayoutJson;
        if (str2 == null || str2.length() == 0 || sprintScreenUiState.getCacheLayoutType() == null) {
            return false;
        }
        if (hasDataUrl && ((str = this.cacheDataJson) == null || str.length() == 0)) {
            return false;
        }
        return !((!localOnly && !inline) || sprintScreenUiState.getCacheLayoutFailed() || (hasDataUrl && sprintScreenUiState.getCacheDataFailed())) || !hasDataUrl || sprintScreenUiState.getCacheDataType() == null || sprintScreenUiState.getCacheLayoutType() == sprintScreenUiState.getCacheDataType();
    }

    public static /* synthetic */ boolean shouldRenderFromCache$default(SprintScreenViewModel sprintScreenViewModel, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        return sprintScreenViewModel.shouldRenderFromCache(z10, z11, z12);
    }

    private final boolean shouldShowError(boolean cacheSucceeded) {
        return !cacheSucceeded && ((SprintScreenUiState) this._uiState.getValue()).getComponent() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncStateToBindsValue(Map<String, ? extends Object> allState) {
        Pair pair;
        if (allState.isEmpty()) {
            return;
        }
        try {
            JsonElement jsonRoot = getBindsValue().getJsonRoot();
            JsonObject jsonObject = jsonRoot instanceof JsonObject ? (JsonObject) jsonRoot : null;
            if (jsonObject == null) {
                jsonObject = new JsonObject(MapsKt.emptyMap());
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, ? extends Object> entry : allState.entrySet()) {
                try {
                    pair = TuplesKt.to(entry.getKey(), INSTANCE.toJsonElement(entry.getValue()));
                } catch (Exception unused) {
                    pair = null;
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            BindsValue.setJsonData$default(getBindsValue(), (JsonElement) new JsonObject(MapsKt.plus(jsonObject, arrayList)), false, false, 4, (Object) null);
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:51:0x0103  */
    /* JADX WARN: Code duplicated, block: B:57:0x011d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0136  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v27 */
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
    public final Object warmCacheFromNetwork(SprintModel sprintModel, boolean z10, Continuation<? super Unit> continuation) {
        C24721 c24721;
        SprintScreenViewModel sprintScreenViewModel;
        Object obj;
        boolean z11;
        NetworkCycleResult networkCycleResult;
        SprintModel sprintModel2;
        int i10;
        boolean z12;
        ?? r10;
        NetworkCycleResult networkCycleResult2;
        CacheService cacheService;
        CacheRequest cacheRequestFromDataConfigWithTheme;
        String dataJson;
        SprintScreenViewModel sprintScreenViewModel2;
        if (continuation instanceof C24721) {
            c24721 = (C24721) continuation;
            int i11 = c24721.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24721.label = i11 - Integer.MIN_VALUE;
            } else {
                c24721 = new C24721(continuation);
            }
        } else {
            c24721 = new C24721(continuation);
        }
        C24721 c24722 = c24721;
        Object obj2 = c24722.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = c24722.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj2);
            HttpClient httpClient = getHttpClient();
            CacheService cacheService2 = getCacheService();
            long networkTimeout = getConfig().getNetworkTimeout();
            c24722.L$0 = this;
            c24722.L$1 = sprintModel;
            c24722.Z$0 = z10;
            c24722.label = 1;
            Object objFetchNetworkCycle = fetchNetworkCycle(sprintModel, z10, httpClient, cacheService2, networkTimeout, c24722);
            if (objFetchNetworkCycle != coroutine_suspended) {
                sprintScreenViewModel = this;
                obj = objFetchNetworkCycle;
                z11 = z10;
            }
            return coroutine_suspended;
        }
        if (i12 == 1) {
            boolean z13 = c24722.Z$0;
            SprintModel sprintModel3 = (SprintModel) c24722.L$1;
            SprintScreenViewModel sprintScreenViewModel3 = (SprintScreenViewModel) c24722.L$0;
            ResultKt.throwOnFailure(obj2);
            z11 = z13;
            sprintModel = sprintModel3;
            obj = obj2;
            sprintScreenViewModel = sprintScreenViewModel3;
        } else {
            if (i12 == 2) {
                i10 = c24722.I$0;
                z12 = c24722.Z$0;
                networkCycleResult = (NetworkCycleResult) c24722.L$2;
                sprintModel2 = (SprintModel) c24722.L$1;
                sprintScreenViewModel = (SprintScreenViewModel) c24722.L$0;
                ResultKt.throwOnFailure(obj2);
                z11 = z12;
                r10 = i10;
                networkCycleResult2 = networkCycleResult;
                if (z11 && networkCycleResult2.getDataJson() != null && sprintModel2.getResolvedDataType() != SprintDataType.INLINE) {
                    cacheService = sprintScreenViewModel.getCacheService();
                    cacheRequestFromDataConfigWithTheme = CacheRequest.INSTANCE.fromDataConfigWithTheme(sprintModel2.getData(), r10 != 0);
                    dataJson = networkCycleResult2.getDataJson();
                    c24722.L$0 = sprintScreenViewModel;
                    c24722.L$1 = networkCycleResult2;
                    c24722.L$2 = null;
                    c24722.label = 3;
                    if (cacheService.updateCache(cacheRequestFromDataConfigWithTheme, dataJson, c24722) != coroutine_suspended) {
                        sprintScreenViewModel2 = sprintScreenViewModel;
                    }
                    return coroutine_suspended;
                }
                sprintScreenViewModel.monitor.onNetworkCycleComplete(true, networkCycleResult2.getDurationMs());
                return Unit.INSTANCE;
            }
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            networkCycleResult2 = (NetworkCycleResult) c24722.L$1;
            sprintScreenViewModel2 = (SprintScreenViewModel) c24722.L$0;
            ResultKt.throwOnFailure(obj2);
        }
        sprintScreenViewModel = sprintScreenViewModel2;
        sprintScreenViewModel.monitor.onNetworkCycleComplete(true, networkCycleResult2.getDurationMs());
        return Unit.INSTANCE;
        networkCycleResult = (NetworkCycleResult) obj;
        if (z11 ? (networkCycleResult.getLayoutFailed() || networkCycleResult.getDataFailed()) && (!networkCycleResult.getLayoutFailed() || networkCycleResult.getDataFailed()) : networkCycleResult.getLayoutFailed()) {
            sprintScreenViewModel.monitor.onNetworkCycleComplete(false, networkCycleResult.getDurationMs());
            return Unit.INSTANCE;
        }
        SprintColorDelegate colorDelegate = sprintScreenViewModel.getConfig().getColorDelegate();
        boolean zIsDarkMode = colorDelegate != null ? colorDelegate.isDarkMode() : false;
        if (networkCycleResult.getLayoutJson() == null) {
            sprintModel2 = sprintModel;
            r10 = zIsDarkMode;
            networkCycleResult2 = networkCycleResult;
            if (z11) {
                cacheService = sprintScreenViewModel.getCacheService();
                cacheRequestFromDataConfigWithTheme = CacheRequest.INSTANCE.fromDataConfigWithTheme(sprintModel2.getData(), r10 != 0);
                dataJson = networkCycleResult2.getDataJson();
                c24722.L$0 = sprintScreenViewModel;
                c24722.L$1 = networkCycleResult2;
                c24722.L$2 = null;
                c24722.label = 3;
                if (cacheService.updateCache(cacheRequestFromDataConfigWithTheme, dataJson, c24722) != coroutine_suspended) {
                    sprintScreenViewModel2 = sprintScreenViewModel;
                    sprintScreenViewModel = sprintScreenViewModel2;
                }
            }
            sprintScreenViewModel.monitor.onNetworkCycleComplete(true, networkCycleResult2.getDurationMs());
            return Unit.INSTANCE;
        }
        CacheService cacheService3 = sprintScreenViewModel.getCacheService();
        CacheRequest cacheRequestFromLayoutConfigWithTheme = CacheRequest.INSTANCE.fromLayoutConfigWithTheme(sprintModel.getLayout(), zIsDarkMode);
        String layoutJson = networkCycleResult.getLayoutJson();
        c24722.L$0 = sprintScreenViewModel;
        c24722.L$1 = sprintModel;
        c24722.L$2 = networkCycleResult;
        c24722.Z$0 = z11;
        c24722.I$0 = zIsDarkMode ? 1 : 0;
        c24722.label = 2;
        if (cacheService3.updateCache(cacheRequestFromLayoutConfigWithTheme, layoutJson, c24722) != coroutine_suspended) {
            sprintModel2 = sprintModel;
            i10 = zIsDarkMode ? 1 : 0;
            z12 = z11;
            z11 = z12;
            r10 = i10;
            networkCycleResult2 = networkCycleResult;
            if (z11) {
                cacheService = sprintScreenViewModel.getCacheService();
                cacheRequestFromDataConfigWithTheme = CacheRequest.INSTANCE.fromDataConfigWithTheme(sprintModel2.getData(), r10 != 0);
                dataJson = networkCycleResult2.getDataJson();
                c24722.L$0 = sprintScreenViewModel;
                c24722.L$1 = networkCycleResult2;
                c24722.L$2 = null;
                c24722.label = 3;
                if (cacheService.updateCache(cacheRequestFromDataConfigWithTheme, dataJson, c24722) != coroutine_suspended) {
                    sprintScreenViewModel2 = sprintScreenViewModel;
                    sprintScreenViewModel = sprintScreenViewModel2;
                }
            }
            sprintScreenViewModel.monitor.onNetworkCycleComplete(true, networkCycleResult2.getDurationMs());
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    public final void bindHostNamespaceToDataProviderRevalidation(String namespace, kotlinx.coroutines.flow.HicDZW flow, String storeAt, boolean distinctUntilChanged) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        requireValidHostNamespace(namespace);
        String strNormalizeAbsoluteStoreAt = DataProviderResolver.INSTANCE.normalizeAbsoluteStoreAt(storeAt);
        String strHostNamespaceFlowBindKey = hostNamespaceFlowBindKey(namespace, strNormalizeAbsoluteStoreAt);
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.hostNamespaceFlowBindJobs.get(strHostNamespaceFlowBindKey);
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.hostNamespaceFlowBindJobs.put(strHostNamespaceFlowBindKey, kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new C24511(distinctUntilChanged ? kotlinx.coroutines.flow.Lx1jI.rJCQt16(flow) : flow, this, namespace, strNormalizeAbsoluteStoreAt, null), 3, null));
    }

    public final String buildDebugBundle(boolean isDarkMode) {
        SprintModel sprintModel = this.currentModel;
        return sprintModel == null ? "{}" : DebugBundleBuilder.INSTANCE.build(sprintModel, (SprintScreenUiState) this._uiState.getValue(), this.debugEventBuffer, isDarkMode);
    }

    public final void clearHostNamespaceData() {
        cancelAllHostNamespaceFlowBinds();
        if (this.hostDataByNamespace.isEmpty()) {
            return;
        }
        this.hostDataByNamespace.clear();
        rebuildBindsFromCanonicalAndHost(false);
    }

    public final boolean dispatchAction(String actionJson) {
        Action action;
        Intrinsics.checkNotNullParameter(actionJson, "actionJson");
        try {
            action = ActionParser.INSTANCE.parseAction(Db.AAnYcst.zDWsfFRp.oZ7qYn(actionJson));
        } catch (Exception unused) {
            action = null;
        }
        if (action == null) {
            return false;
        }
        return this._hostActionRequests.eLbhX59K(action);
    }

    public final ActionLogBuffer getActionDispatchBuffer() {
        return this.actionDispatchBuffer;
    }

    @Override // com.paytm.sprint.sdk.SprintScreenController
    public AnalyticsEngine getAnalyticsEngine() {
        return (AnalyticsEngine) this.analyticsEngine.getValue();
    }

    public final AnalyticsTraceBuffer getAnalyticsTraceBuffer() {
        return this.analyticsTraceBuffer;
    }

    public final Set<String> getAppliedInitialStateKeys() {
        return this.appliedInitialStateKeys;
    }

    public final BindingTraceBuffer getBindingTraceBuffer() {
        return this.bindingTraceBuffer;
    }

    @Override // com.paytm.sprint.sdk.SprintScreenController
    public BindsValue getBindsValue() {
        return this.bindsValue;
    }

    public final DataTraceBuffer getDataTraceBuffer() {
        return this.dataTraceBuffer;
    }

    public final DebugEventBuffer getDebugEventBuffer() {
        return this.debugEventBuffer;
    }

    public final kotlinx.coroutines.flow.Qq2TyU2J getHostActionRequests() {
        return this.hostActionRequests;
    }

    @Override // com.paytm.sprint.sdk.SprintScreenController
    public Function1<String, String> getJqlResolver() {
        return this.jqlResolver;
    }

    public final PaginationTraceBuffer getPaginationTraceBuffer() {
        return this.paginationTraceBuffer;
    }

    public final RenderTraceBuffer getRenderTraceBuffer() {
        return this.renderTraceBuffer;
    }

    public final ResourceTraceBuffer getResourceTraceBuffer() {
        return this.resourceTraceBuffer;
    }

    @Override // com.paytm.sprint.sdk.SprintScreenController
    public SprintScreenStateHolder getStateHolder() {
        return this.stateHolder;
    }

    @Override // com.paytm.sprint.sdk.SprintScreenController
    public DefaultStateProvider getStateProvider() {
        return this.stateProvider;
    }

    @Override // com.paytm.sprint.sdk.SprintScreenController
    public kotlinx.coroutines.flow.CWlPQz9u getUiState() {
        return this.uiState;
    }

    @Override // com.paytm.sprint.sdk.SprintScreenController
    public void loadScreen(SprintModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.loadJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.currentModel = model;
        SprintColorDelegate colorDelegate = getConfig().getColorDelegate();
        boolean zIsDarkMode = colorDelegate != null ? colorDelegate.isDarkMode() : false;
        DefaultStateProvider stateProvider = getStateProvider();
        DataSource dataSource = DataSource.SPRINT_UI_STATE;
        stateProvider.setValueFromSource(dataSource, OAuthDataProviderImpl.IS_DARK_MODE, Boolean.valueOf(zIsDarkMode));
        getStateProvider().setValueFromSource(dataSource, "isDebugBuild", Boolean.valueOf(getConfig().isDebugBuild()));
        getStateProvider().setValueFromSource(dataSource, PayUtility.PLATFORM, SprintPlatform_androidKt.getSprintPlatform());
        SprintSafeAreaDelegate safeAreaDelegate = getConfig().getSafeAreaDelegate();
        if (safeAreaDelegate != null) {
            getStateProvider().setValueFromSource(dataSource, SprintSafeAreaDelegateKt.SAFE_AREA_TOP_EXTRA, Integer.valueOf(safeAreaDelegate.safeAreaTop()));
            getStateProvider().setValueFromSource(dataSource, "safeAreaBottom", Integer.valueOf(safeAreaDelegate.safeAreaBottom()));
        }
        seedSafeAreaTopFromModelExtras(model);
        this.loadJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new C24652(model, null), 3, null);
    }

    public final void mergeHostNamespaceData(String namespace, JsonObject json) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(json, "json");
        requireValidHostNamespace(namespace);
        JsonObject jsonObject = this.hostDataByNamespace.get(namespace);
        Map<String, JsonObject> map = this.hostDataByNamespace;
        if (jsonObject != null) {
            json = new JsonObject(MapsKt.plus(jsonObject, json));
        }
        map.put(namespace, json);
        rebuildBindsFromCanonicalAndHost(false);
    }

    public final void observeExternalState(DefaultStateProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (this.observedExternalProvider == provider) {
            return;
        }
        this.observedExternalProvider = provider;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new C24661(provider, this, null), 3, null);
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        SprintLogger.INSTANCE.unregisterDebugSink(this);
        ActionParser actionParser = ActionParser.INSTANCE;
        if (actionParser.getDroppedActionSink() == this.droppedActionSink) {
            actionParser.setDroppedActionSink(null);
        }
        this.droppedActionSink = null;
        getBindsValue().setDebugBindingTraceSink(null);
        getBindsValue().setDebugConditionTraceSink(null);
        JqlDiagnostics jqlDiagnostics = JqlDiagnostics.INSTANCE;
        if (jqlDiagnostics.getSink() == this.jqlErrorSink) {
            jqlDiagnostics.setSink(null);
        }
        this.jqlErrorSink = null;
        this.bindingTraceBuffer.clear();
        this.resourceTraceBuffer.clear();
        this.dataTraceBuffer.clear();
        this.paginationTraceBuffer.clear();
        this.analyticsTraceBuffer.clear();
        this.renderTraceBuffer.clear();
        super.onCleared();
    }

    public final void onClearedForTest$sprint_sdk_release() {
        onCleared();
    }

    public final void recordActionDispatch(ActionLogEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.actionDispatchBuffer.add(entry);
    }

    @Override // com.paytm.sprint.sdk.sdui.engine.DataProviderReactiveStreamController
    public void registerSingleSourceReactiveStream(String normalizedStoreAt, ResolvedDataProviderConfig config, BindsValue bindValue, PlatformReactiveJsonStream stream, JsonElement snapshotMerged) {
        Intrinsics.checkNotNullParameter(normalizedStoreAt, "normalizedStoreAt");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        if (stream == null) {
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.DEBUG;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "SprintReactive", "register-skipped (stream=null) storeAt=" + normalizedStoreAt);
                return;
            }
            return;
        }
        DataProviderSourceConfig dataProviderSourceConfig = (DataProviderSourceConfig) CollectionsKt.singleOrNull((List) config.getSources());
        if (dataProviderSourceConfig == null) {
            SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
            SprintLogger.Level level2 = SprintLogger.Level.DEBUG;
            if (sprintLogger2.isEnabled(level2)) {
                sprintLogger2.log(level2, "SprintReactive", "register-skipped (multi-source=" + config.getSources().size() + ") storeAt=" + normalizedStoreAt);
                return;
            }
            return;
        }
        String strReactiveDataProviderJobKey = reactiveDataProviderJobKey(normalizedStoreAt, dataProviderSourceConfig.getKey(), dataProviderSourceConfig.getMethod());
        boolean z10 = this.reactiveDataProviderJobs.get(strReactiveDataProviderJobKey) != null;
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.reactiveDataProviderJobs.get(strReactiveDataProviderJobKey);
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        if (snapshotMerged != null) {
            this.lastAppliedReactiveMergeByKey.put(strReactiveDataProviderJobKey, snapshotMerged);
        } else {
            this.lastAppliedReactiveMergeByKey.remove(strReactiveDataProviderJobKey);
        }
        SprintLogger sprintLogger3 = SprintLogger.INSTANCE;
        SprintLogger.Level level3 = SprintLogger.Level.DEBUG;
        if (sprintLogger3.isEnabled(level3)) {
            sprintLogger3.log(level3, "SprintReactive", "registered storeAt=" + normalizedStoreAt + " key=" + dataProviderSourceConfig.getKey() + p497q7.SFMiYa.COLON + dataProviderSourceConfig.getMethod() + " replacedExisting=" + z10 + " hasSnapshot=" + (snapshotMerged != null));
        }
        this.reactiveDataProviderJobs.put(strReactiveDataProviderJobKey, kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new C24683(stream, this, strReactiveDataProviderJobKey, bindValue.getRootScope(), normalizedStoreAt, config, bindValue, dataProviderSourceConfig, null), 3, null));
    }

    public final boolean reloadDataOnlyIfPossible(SprintModel previousModel, SprintModel newModel) {
        Intrinsics.checkNotNullParameter(previousModel, "previousModel");
        Intrinsics.checkNotNullParameter(newModel, "newModel");
        if (StringsKt.isBlank(newModel.getData().getDataUrl()) || !Intrinsics.areEqual(previousModel.getLayout(), newModel.getLayout()) || ((SprintScreenUiState) this._uiState.getValue()).getComponent() == null || ((SprintScreenUiState) this._uiState.getValue()).isLoading() || ((SprintScreenUiState) this._uiState.getValue()).getErrorMessage() != null) {
            return false;
        }
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.loadJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.currentModel = newModel;
        this.loadJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new C24691(newModel, null), 3, null);
        return true;
    }

    public final void removeHostNamespaceData(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        cancelHostNamespaceFlowBindsForNamespace(namespace);
        if (this.hostDataByNamespace.remove(namespace) != null) {
            rebuildBindsFromCanonicalAndHost(false);
        }
    }

    public final void reportResolvedChromeBackground(String hex) {
        Object value;
        SprintScreenUiState sprintScreenUiStateCopy$default;
        ResourceTraceBuffer.ChromeEntry chromeEntry;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this._uiState;
        do {
            value = itX6BnZf.getValue();
            sprintScreenUiStateCopy$default = (SprintScreenUiState) value;
            SprintScreenChrome chrome = sprintScreenUiStateCopy$default.getChrome();
            if (chrome != null) {
                String pageBackgroundCandidate = chrome.getPageBackgroundCandidate();
                if (pageBackgroundCandidate != null && !StringsKt.isBlank(pageBackgroundCandidate)) {
                    this.paintedChromeBackground = new PaintedChromeBackground(chrome.getPageBackgroundCandidate(), chrome.isDarkMode(), hex);
                }
                String pageBackgroundCandidate2 = chrome.getPageBackgroundCandidate();
                if (pageBackgroundCandidate2 != null && !StringsKt.isBlank(pageBackgroundCandidate2) && !Intrinsics.areEqual(chrome.getPageBackground(), hex)) {
                    sprintScreenUiStateCopy$default = SprintScreenUiState.copy$default(sprintScreenUiStateCopy$default, false, null, null, null, null, null, SprintScreenChrome.copy$default(chrome, hex, false, null, null, 14, null), null, null, false, false, false, false, false, false, false, false, null, 262079, null);
                }
            }
        } while (!itX6BnZf.compareAndSet(value, sprintScreenUiStateCopy$default));
        SprintScreenChrome chrome2 = ((SprintScreenUiState) this._uiState.getValue()).getChrome();
        if (((SprintScreenUiState) this._uiState.getValue()).isDebugMode()) {
            String pageBackgroundCandidate3 = chrome2 != null ? chrome2.getPageBackgroundCandidate() : null;
            if (pageBackgroundCandidate3 == null || StringsKt.isBlank(pageBackgroundCandidate3) || (chromeEntry = this.resourceTraceBuffer.get_chrome()) == null) {
                return;
            }
            this.resourceTraceBuffer.setChrome(ResourceTraceBuffer.ChromeEntry.copy$default(chromeEntry, hex, null, false, null, 14, null));
        }
    }

    public final void requestDataProviderRevalidation(String storeAt) {
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        getBindsValue().requestDataProviderRevalidation(storeAt);
    }

    @Override // com.paytm.sprint.sdk.SprintScreenController
    public void retry() {
        SprintModel sprintModel = this.currentModel;
        if (sprintModel == null) {
            return;
        }
        resetState();
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.loadJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.loadJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new C24701(sprintModel, null), 3, null);
    }

    public final void seedStateNow(Map<String, ? extends Object> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        if (values.isEmpty()) {
            return;
        }
        this.seededExternalState = MapsKt.plus(this.seededExternalState, values);
        syncStateToBindsValue(values);
    }

    public final void selectDebugTab(DebugTab tab) {
        DebugTab tab2 = tab;
        Intrinsics.checkNotNullParameter(tab2, "tab");
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this._uiState;
        while (true) {
            Object value = itX6BnZf.getValue();
            SprintScreenUiState sprintScreenUiState = (SprintScreenUiState) value;
            if (itX6BnZf.compareAndSet(value, SprintScreenUiState.copy$default(sprintScreenUiState, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, false, SprintDebugState.copy$default(sprintScreenUiState.getDebugState(), tab2, false, null, null, 0, 0, 0, 126, null), 131071, null))) {
                return;
            } else {
                tab2 = tab;
            }
        }
    }

    public final void setHostNamespaceData(String namespace, JsonObject json) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(json, "json");
        requireValidHostNamespace(namespace);
        this.hostDataByNamespace.put(namespace, json);
        rebuildBindsFromCanonicalAndHost(false);
    }

    public final void setHostNamespaceJson(String namespace, String jsonString) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        setHostNamespaceData(namespace, parseJsonObjectOrEmpty(jsonString));
    }

    public final void syncExternalStateNow(DefaultStateProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        seedStateNow(provider.getAll());
    }

    public final void toggleDebugPanel() {
        Object value;
        SprintScreenUiState sprintScreenUiState;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this._uiState;
        do {
            value = itX6BnZf.getValue();
            sprintScreenUiState = (SprintScreenUiState) value;
        } while (!itX6BnZf.compareAndSet(value, SprintScreenUiState.copy$default(sprintScreenUiState, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, false, SprintDebugState.copy$default(sprintScreenUiState.getDebugState(), null, !sprintScreenUiState.getDebugState().isExpanded(), null, null, 0, 0, 0, 125, null), 131071, null)));
    }

    public final boolean triggerNetworkRefresh() {
        SprintModel sprintModel;
        if (!this.pendingDeferredNetwork || (sprintModel = this.currentModel) == null) {
            return false;
        }
        this.pendingDeferredNetwork = false;
        boolean z10 = sprintModel.getData().getDataUrl().length() > 0 || sprintModel.getResolvedDataType() == SprintDataType.INLINE;
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.loadJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.loadJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new C24711(sprintModel, z10, null), 3, null);
        return true;
    }

    public final boolean tryReloadDataOnly(SprintModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        SprintModel sprintModel = this.currentModel;
        if (sprintModel == null || !Intrinsics.areEqual(sprintModel.getLayout(), model.getLayout()) || Intrinsics.areEqual(sprintModel.getData(), model.getData())) {
            return false;
        }
        return reloadDataOnlyIfPossible(sprintModel, model);
    }

    public final void unbindHostNamespaceFlowForDataProviderRevalidation(String namespace, String storeAt) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        kotlinx.coroutines.IDClkQ0 iDClkQ0Remove = this.hostNamespaceFlowBindJobs.remove(hostNamespaceFlowBindKey(namespace, DataProviderResolver.INSTANCE.normalizeAbsoluteStoreAt(storeAt)));
        if (iDClkQ0Remove != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0Remove, null, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:106:0x0397 A[Catch: Exception -> 0x0393, TryCatch #6 {Exception -> 0x0393, blocks: (B:103:0x0369, B:106:0x0397, B:108:0x039d, B:109:0x03c1, B:111:0x03c7, B:112:0x03eb, B:114:0x03f1, B:116:0x03f7, B:118:0x0401, B:120:0x0407, B:122:0x0411, B:129:0x0437, B:131:0x0441, B:138:0x049d), top: B:240:0x0369 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x039d A[Catch: Exception -> 0x0393, TryCatch #6 {Exception -> 0x0393, blocks: (B:103:0x0369, B:106:0x0397, B:108:0x039d, B:109:0x03c1, B:111:0x03c7, B:112:0x03eb, B:114:0x03f1, B:116:0x03f7, B:118:0x0401, B:120:0x0407, B:122:0x0411, B:129:0x0437, B:131:0x0441, B:138:0x049d), top: B:240:0x0369 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x03c7 A[Catch: Exception -> 0x0393, TryCatch #6 {Exception -> 0x0393, blocks: (B:103:0x0369, B:106:0x0397, B:108:0x039d, B:109:0x03c1, B:111:0x03c7, B:112:0x03eb, B:114:0x03f1, B:116:0x03f7, B:118:0x0401, B:120:0x0407, B:122:0x0411, B:129:0x0437, B:131:0x0441, B:138:0x049d), top: B:240:0x0369 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x03f1 A[Catch: Exception -> 0x0393, TryCatch #6 {Exception -> 0x0393, blocks: (B:103:0x0369, B:106:0x0397, B:108:0x039d, B:109:0x03c1, B:111:0x03c7, B:112:0x03eb, B:114:0x03f1, B:116:0x03f7, B:118:0x0401, B:120:0x0407, B:122:0x0411, B:129:0x0437, B:131:0x0441, B:138:0x049d), top: B:240:0x0369 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x03f7 A[Catch: Exception -> 0x0393, TryCatch #6 {Exception -> 0x0393, blocks: (B:103:0x0369, B:106:0x0397, B:108:0x039d, B:109:0x03c1, B:111:0x03c7, B:112:0x03eb, B:114:0x03f1, B:116:0x03f7, B:118:0x0401, B:120:0x0407, B:122:0x0411, B:129:0x0437, B:131:0x0441, B:138:0x049d), top: B:240:0x0369 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0400  */
    /* JADX WARN: Code duplicated, block: B:120:0x0407 A[Catch: Exception -> 0x0393, TryCatch #6 {Exception -> 0x0393, blocks: (B:103:0x0369, B:106:0x0397, B:108:0x039d, B:109:0x03c1, B:111:0x03c7, B:112:0x03eb, B:114:0x03f1, B:116:0x03f7, B:118:0x0401, B:120:0x0407, B:122:0x0411, B:129:0x0437, B:131:0x0441, B:138:0x049d), top: B:240:0x0369 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0410  */
    /* JADX WARN: Code duplicated, block: B:124:0x042f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0431  */
    /* JADX WARN: Code duplicated, block: B:127:0x0434  */
    /* JADX WARN: Code duplicated, block: B:128:0x0436  */
    /* JADX WARN: Code duplicated, block: B:131:0x0441 A[Catch: Exception -> 0x0393, TRY_LEAVE, TryCatch #6 {Exception -> 0x0393, blocks: (B:103:0x0369, B:106:0x0397, B:108:0x039d, B:109:0x03c1, B:111:0x03c7, B:112:0x03eb, B:114:0x03f1, B:116:0x03f7, B:118:0x0401, B:120:0x0407, B:122:0x0411, B:129:0x0437, B:131:0x0441, B:138:0x049d), top: B:240:0x0369 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x049d A[Catch: Exception -> 0x0393, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x0393, blocks: (B:103:0x0369, B:106:0x0397, B:108:0x039d, B:109:0x03c1, B:111:0x03c7, B:112:0x03eb, B:114:0x03f1, B:116:0x03f7, B:118:0x0401, B:120:0x0407, B:122:0x0411, B:129:0x0437, B:131:0x0441, B:138:0x049d), top: B:240:0x0369 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x04a7 A[Catch: Exception -> 0x04eb, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x04eb, blocks: (B:133:0x0457, B:134:0x0459, B:136:0x0494, B:140:0x04a7), top: B:232:0x0457 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:145:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:148:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:149:0x04d8 A[DONT_INVERT, PHI: r1 r2 r3 r4 r5 r10
  0x04d8: PHI (r1v10 ??) = (r1v6 ??), (r1v19 ??) binds: [B:25:0x006e, B:147:0x04d4] A[DONT_GENERATE, DONT_INLINE]
  0x04d8: PHI (r2v11 ??) = (r2v21 ??), (r2v22 ??) binds: [B:25:0x006e, B:147:0x04d4] A[DONT_GENERATE, DONT_INLINE]
  0x04d8: PHI (r3v11 ??) = (r3v42 ??), (r3v43 ??) binds: [B:25:0x006e, B:147:0x04d4] A[DONT_GENERATE, DONT_INLINE]
  0x04d8: PHI (r4v4 ??) = (r4v24 ??), (r4v25 ??) binds: [B:25:0x006e, B:147:0x04d4] A[DONT_GENERATE, DONT_INLINE]
  0x04d8: PHI (r5v13 ??) = (r5v28 ??), (r5v29 ??) binds: [B:25:0x006e, B:147:0x04d4] A[DONT_GENERATE, DONT_INLINE]
  0x04d8: PHI (r10v6 char) = (r10v3 char), (r10v22 char) binds: [B:25:0x006e, B:147:0x04d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:150:0x04da  */
    /* JADX WARN: Code duplicated, block: B:151:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:157:0x04ee A[Catch: Exception -> 0x04e7, TryCatch #4 {Exception -> 0x04e7, blocks: (B:152:0x04dd, B:167:0x0538, B:169:0x053e, B:170:0x0540, B:176:0x05b9, B:173:0x057c, B:174:0x057e, B:178:0x05bc, B:180:0x05c4, B:182:0x05ce, B:184:0x05d4, B:189:0x05e3, B:190:0x05eb, B:192:0x0626, B:194:0x0629, B:146:0x04bd, B:142:0x04b5, B:157:0x04ee, B:158:0x04f1), top: B:237:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:161:0x052e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x0530  */
    /* JADX WARN: Code duplicated, block: B:163:0x0532  */
    /* JADX WARN: Code duplicated, block: B:165:0x0535  */
    /* JADX WARN: Code duplicated, block: B:166:0x0537  */
    /* JADX WARN: Code duplicated, block: B:169:0x053e A[Catch: Exception -> 0x04e7, TryCatch #4 {Exception -> 0x04e7, blocks: (B:152:0x04dd, B:167:0x0538, B:169:0x053e, B:170:0x0540, B:176:0x05b9, B:173:0x057c, B:174:0x057e, B:178:0x05bc, B:180:0x05c4, B:182:0x05ce, B:184:0x05d4, B:189:0x05e3, B:190:0x05eb, B:192:0x0626, B:194:0x0629, B:146:0x04bd, B:142:0x04b5, B:157:0x04ee, B:158:0x04f1), top: B:237:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:173:0x057c A[Catch: Exception -> 0x04e7, TryCatch #4 {Exception -> 0x04e7, blocks: (B:152:0x04dd, B:167:0x0538, B:169:0x053e, B:170:0x0540, B:176:0x05b9, B:173:0x057c, B:174:0x057e, B:178:0x05bc, B:180:0x05c4, B:182:0x05ce, B:184:0x05d4, B:189:0x05e3, B:190:0x05eb, B:192:0x0626, B:194:0x0629, B:146:0x04bd, B:142:0x04b5, B:157:0x04ee, B:158:0x04f1), top: B:237:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:178:0x05bc A[Catch: Exception -> 0x04e7, TryCatch #4 {Exception -> 0x04e7, blocks: (B:152:0x04dd, B:167:0x0538, B:169:0x053e, B:170:0x0540, B:176:0x05b9, B:173:0x057c, B:174:0x057e, B:178:0x05bc, B:180:0x05c4, B:182:0x05ce, B:184:0x05d4, B:189:0x05e3, B:190:0x05eb, B:192:0x0626, B:194:0x0629, B:146:0x04bd, B:142:0x04b5, B:157:0x04ee, B:158:0x04f1), top: B:237:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:180:0x05c4 A[Catch: Exception -> 0x04e7, TryCatch #4 {Exception -> 0x04e7, blocks: (B:152:0x04dd, B:167:0x0538, B:169:0x053e, B:170:0x0540, B:176:0x05b9, B:173:0x057c, B:174:0x057e, B:178:0x05bc, B:180:0x05c4, B:182:0x05ce, B:184:0x05d4, B:189:0x05e3, B:190:0x05eb, B:192:0x0626, B:194:0x0629, B:146:0x04bd, B:142:0x04b5, B:157:0x04ee, B:158:0x04f1), top: B:237:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:182:0x05ce A[Catch: Exception -> 0x04e7, TryCatch #4 {Exception -> 0x04e7, blocks: (B:152:0x04dd, B:167:0x0538, B:169:0x053e, B:170:0x0540, B:176:0x05b9, B:173:0x057c, B:174:0x057e, B:178:0x05bc, B:180:0x05c4, B:182:0x05ce, B:184:0x05d4, B:189:0x05e3, B:190:0x05eb, B:192:0x0626, B:194:0x0629, B:146:0x04bd, B:142:0x04b5, B:157:0x04ee, B:158:0x04f1), top: B:237:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:183:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:186:0x05de  */
    /* JADX WARN: Code duplicated, block: B:188:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:194:0x0629 A[Catch: Exception -> 0x04e7, TRY_LEAVE, TryCatch #4 {Exception -> 0x04e7, blocks: (B:152:0x04dd, B:167:0x0538, B:169:0x053e, B:170:0x0540, B:176:0x05b9, B:173:0x057c, B:174:0x057e, B:178:0x05bc, B:180:0x05c4, B:182:0x05ce, B:184:0x05d4, B:189:0x05e3, B:190:0x05eb, B:192:0x0626, B:194:0x0629, B:146:0x04bd, B:142:0x04b5, B:157:0x04ee, B:158:0x04f1), top: B:237:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:196:0x0631  */
    /* JADX WARN: Code duplicated, block: B:201:0x0639  */
    /* JADX WARN: Code duplicated, block: B:203:0x063c  */
    /* JADX WARN: Code duplicated, block: B:204:0x063e  */
    /* JADX WARN: Code duplicated, block: B:213:0x0660  */
    /* JADX WARN: Code duplicated, block: B:216:0x066d  */
    /* JADX WARN: Code duplicated, block: B:217:0x0670  */
    /* JADX WARN: Code duplicated, block: B:221:0x069f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:222:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:224:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:232:0x0457 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x0369 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:91:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:92:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:95:0x02c7 A[Catch: Exception -> 0x0357, TryCatch #2 {Exception -> 0x0357, blocks: (B:89:0x02a2, B:93:0x02a9, B:95:0x02c7, B:96:0x02c9, B:98:0x0322, B:101:0x035a), top: B:234:0x02a2 }] */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x064e, code lost:
    
        if (r1.executeNetworkCycle(r5, r9, r7) == r8) goto L227;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x06b1, code lost:
    
        if (r1.handleCacheException(r5, r14, r0, r7) == r8) goto L227;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:108:0x039d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:111:0x03c7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:131:0x0441, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v68, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v73 */
    /* JADX WARN: Type inference failed for: r0v74, types: [com.paytm.sprint.sdk.debug.SprintLogger] */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.paytm.sprint.sdk.SprintScreenViewModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [com.paytm.sprint.sdk.SprintScreenViewModel] */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.paytm.sprint.sdk.SprintScreenViewModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.paytm.sprint.sdk.SprintScreenViewModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.paytm.sprint.sdk.SprintScreenViewModel] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.paytm.sprint.sdk.SprintModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v13, types: [int] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v15, types: [int] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [com.paytm.sprint.sdk.SprintModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.paytm.sprint.sdk.SprintModel] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r6v12, types: [com.paytm.sprint.sdk.network.SprintResponseSource] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v36, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v38, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v56, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v9 */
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
    public final java.lang.Object executeLoadFlow(com.paytm.sprint.sdk.SprintModel r52, kotlin.coroutines.Continuation<? super kotlin.Unit> r53) {
        /*
            Method dump skipped, instruction units count: 1719
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.SprintScreenViewModel.executeLoadFlow(com.paytm.sprint.sdk.SprintModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public SprintScreenViewModel(SprintScreenDependencies dependencies, SprintScreenMonitor monitor) {
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.dependencies = dependencies;
        this.monitor = monitor;
        this.debugEventBuffer = new DebugEventBuffer(0, 1, null);
        this.actionDispatchBuffer = new ActionLogBuffer(0, 1, null);
        this.bindingTraceBuffer = new BindingTraceBuffer(0, 1, null);
        this.resourceTraceBuffer = new ResourceTraceBuffer(0, 1, null);
        this.dataTraceBuffer = new DataTraceBuffer();
        this.paginationTraceBuffer = new PaginationTraceBuffer();
        this.analyticsTraceBuffer = new AnalyticsTraceBuffer(0, 1, null);
        this.renderTraceBuffer = new RenderTraceBuffer(0, 0, 3, null);
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(new SprintScreenUiState(false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, dependencies.isDebugMode(), false, null, 229375, null));
        this._uiState = itX6BnZfEszJ2B0a;
        this.uiState = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(0, 32, null, 5, null);
        this._hostActionRequests = aliKj1IAXYSYCVY;
        this.hostActionRequests = kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
        this.stateProvider = new DefaultStateProvider();
        this.bindsValue = new BindsValue(null, null, null, null, null, null, 63, null);
        this.bindJson = Db.Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: com.paytm.sprint.sdk.HUx1xD
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SprintScreenViewModel.bindJson$lambda$0((Db.N1vNRFSd) obj);
            }
        }, 1, null);
        this.canonicalDataRoot = new JsonObject(MapsKt.emptyMap());
        this.hostDataByNamespace = new LinkedHashMap();
        this.hostNamespaceFlowBindJobs = new LinkedHashMap();
        this.reactiveDataProviderJobs = new LinkedHashMap();
        this.lastAppliedReactiveMergeByKey = new LinkedHashMap();
        this.analyticsEngine = LazyKt.lazy(new Function0() { // from class: com.paytm.sprint.sdk.HTDmd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SprintScreenViewModel.analyticsEngine_delegate$lambda$2(this.njNibPNp);
            }
        });
        this.jqlResolver = new Function1() { // from class: com.paytm.sprint.sdk.GJpNs6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SprintScreenViewModel.jqlResolver$lambda$5(this.njNibPNp, (String) obj);
            }
        };
        this.stateHolder = new SprintScreenStateHolder();
        this.lastSyncedVersion = -1L;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new AnonymousClass1(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new AnonymousClass2(null), 3, null);
        this.seededExternalState = MapsKt.emptyMap();
        this.maxBundleResolutionPasses = 5;
        this.currentBundleVersions = MapsKt.emptyMap();
        this.appliedInitialStateKeys = SetsKt.emptySet();
    }

    public final void setHostNamespaceData(String namespace, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(map, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        Iterator<T> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            linkedHashMap.put(((String) entry.getKey()).toString(), entry.getValue());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), INSTANCE.toJsonElement(entry2.getValue()));
        }
        setHostNamespaceData(namespace, new JsonObject(linkedHashMap2));
    }

    public final void mergeHostNamespaceData(String namespace, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(map, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        Iterator<T> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            linkedHashMap.put(((String) entry.getKey()).toString(), entry.getValue());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), INSTANCE.toJsonElement(entry2.getValue()));
        }
        mergeHostNamespaceData(namespace, new JsonObject(linkedHashMap2));
    }
}
