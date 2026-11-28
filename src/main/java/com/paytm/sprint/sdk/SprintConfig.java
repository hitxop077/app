package com.paytm.sprint.sdk;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsDelegate;
import com.paytm.sprint.sdk.analytics.SprintCustomPayloadBuilder;
import com.paytm.sprint.sdk.analytics.SprintGenericPayloadBuilder;
import com.paytm.sprint.sdk.analytics.SprintPayloadSchemaDelegate;
import com.paytm.sprint.sdk.asset.SprintAssetResolver;
import com.paytm.sprint.sdk.cache.PlatformJsonLoaderCacheDelegate;
import com.paytm.sprint.sdk.cache.SprintCacheDataDelegate;
import com.paytm.sprint.sdk.color.SprintColorDelegate;
import com.paytm.sprint.sdk.debug.ResourceTraceBuffer;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.delegates.SprintCustomActionables;
import com.paytm.sprint.sdk.delegates.SprintDataProvider;
import com.paytm.sprint.sdk.font.SprintFontDelegate;
import com.paytm.sprint.sdk.font.SprintFontFamilyDelegate;
import com.paytm.sprint.sdk.gtm.SprintGTMDelegate;
import com.paytm.sprint.sdk.image.DefaultSprintImageDelegate_androidKt;
import com.paytm.sprint.sdk.image.SprintImageDelegate;
import com.paytm.sprint.sdk.localization.SprintLocalizationDelegate;
import com.paytm.sprint.sdk.navigation.SprintNavigationDelegate;
import com.paytm.sprint.sdk.network.FailingNetworkDelegate;
import com.paytm.sprint.sdk.network.InterceptorChain;
import com.paytm.sprint.sdk.network.ResponseInterceptorChain;
import com.paytm.sprint.sdk.network.SprintDomainRequestInterceptor;
import com.paytm.sprint.sdk.network.SprintNetworkDelegate;
import com.paytm.sprint.sdk.network.SprintRequestInterceptor;
import com.paytm.sprint.sdk.network.SprintResponseInterceptor;
import com.paytm.sprint.sdk.template.BundleConfig;
import com.paytm.sprint.sdk.template.BundleSource;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\bd\b\u0087\b\u0018\u0000 \u009d\u00012\u00020\u0001:\u0004\u009c\u0001\u009d\u0001Bã\u0002\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0015\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(\u0012\b\b\u0002\u0010)\u001a\u00020\u0007\u0012\b\b\u0002\u0010*\u001a\u00020\u0007\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,\u0012\u0006\u0010-\u001a\u00020\u0007\u0012\u0006\u0010.\u001a\u00020/\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00101\u001a\u00020/\u0012\u0006\u00102\u001a\u000203\u0012\b\u00104\u001a\u0004\u0018\u000105\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000107\u0012\u0014\b\u0002\u00108\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020:09\u0012\b\b\u0002\u0010;\u001a\u00020\u0007¢\u0006\u0004\b<\u0010=Jà\u0002\u0010t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\b\b\u0002\u0010)\u001a\u00020\u00072\b\b\u0002\u0010*\u001a\u00020\u00072\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010-\u001a\u00020\u00072\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020/2\b\b\u0002\u00102\u001a\u0002032\n\b\u0002\u00104\u001a\u0004\u0018\u0001052\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\u0014\b\u0002\u00108\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020:09H\u0007JÔ\u0002\u0010t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\b\b\u0002\u0010)\u001a\u00020\u00072\b\b\u0002\u0010*\u001a\u00020\u00072\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010-\u001a\u00020\u00072\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020/2\b\b\u0002\u00102\u001a\u0002032\n\b\u0002\u00104\u001a\u0004\u0018\u0001052\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\u0014\b\u0002\u00108\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020:09H\u0007J\u0006\u0010u\u001a\u00020\u0007J\u0006\u0010v\u001a\u00020\u0007J\u0006\u0010w\u001a\u00020\u0007J\u0006\u0010x\u001a\u00020\u0007J\b\u0010y\u001a\u00020(H\u0016J\t\u0010z\u001a\u00020\u0003HÆ\u0003J\t\u0010{\u001a\u00020\u0005HÆ\u0003J\t\u0010|\u001a\u00020\u0007HÆ\u0003J\t\u0010}\u001a\u00020\tHÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\rHÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0010\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015HÆ\u0003J\u0010\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180\u0015HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010 HÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\"HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010$HÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010&HÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010(HÆ\u0003J\n\u0010\u008d\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u008e\u0001\u001a\u00020\u0007HÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010,HÆ\u0003J\n\u0010\u0090\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0091\u0001\u001a\u00020/HÆ\u0003J\n\u0010\u0092\u0001\u001a\u00020/HÆ\u0003J\n\u0010\u0093\u0001\u001a\u00020/HÆ\u0003J\n\u0010\u0094\u0001\u001a\u000203HÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u000105HÆ\u0003J\f\u0010\u0096\u0001\u001a\u0004\u0018\u000107HÆ\u0003J\u0016\u0010\u0097\u0001\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020:09HÆ\u0003J\n\u0010\u0098\u0001\u001a\u00020\u0007HÆ\u0003J÷\u0002\u0010t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\b\b\u0002\u0010)\u001a\u00020\u00072\b\b\u0002\u0010*\u001a\u00020\u00072\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010-\u001a\u00020\u00072\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020/2\b\b\u0002\u00102\u001a\u0002032\n\b\u0002\u00104\u001a\u0004\u0018\u0001052\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\u0014\b\u0002\u00108\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020:092\b\b\u0002\u0010;\u001a\u00020\u0007HÆ\u0001J\u0015\u0010\u0099\u0001\u001a\u00020\u00072\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u009b\u0001\u001a\u000203HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0015¢\u0006\b\n\u0000\u001a\u0004\bR\u0010QR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\bU\u0010VR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bY\u0010ZR\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\\R\u0013\u0010#\u001a\u0004\u0018\u00010$¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u0013\u0010%\u001a\u0004\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\b_\u0010`R\u0013\u0010'\u001a\u0004\u0018\u00010(¢\u0006\b\n\u0000\u001a\u0004\ba\u0010bR\u0011\u0010)\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010CR\u0011\u0010*\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bc\u0010CR\u0013\u0010+\u001a\u0004\u0018\u00010,¢\u0006\b\n\u0000\u001a\u0004\bd\u0010eR\u0011\u0010-\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bf\u0010CR\u0011\u0010.\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\bg\u0010hR\u0011\u00100\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\bi\u0010hR\u0011\u00101\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\bj\u0010hR\u0011\u00102\u001a\u000203¢\u0006\b\n\u0000\u001a\u0004\bk\u0010lR\u0013\u00104\u001a\u0004\u0018\u000105¢\u0006\b\n\u0000\u001a\u0004\bm\u0010nR\u0013\u00106\u001a\u0004\u0018\u000107¢\u0006\b\n\u0000\u001a\u0004\bo\u0010pR\u001d\u00108\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020:09¢\u0006\b\n\u0000\u001a\u0004\bq\u0010rR\u0011\u0010;\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bs\u0010C¨\u0006\u009e\u0001"}, d2 = {"Lcom/paytm/sprint/sdk/SprintConfig;", "", "networkDelegate", "Lcom/paytm/sprint/sdk/network/SprintNetworkDelegate;", "imageDelegate", "Lcom/paytm/sprint/sdk/image/SprintImageDelegate;", "imageDelegateUserProvided", "", "cacheDataDelegate", "Lcom/paytm/sprint/sdk/cache/SprintCacheDataDelegate;", "analyticsDelegate", "Lcom/paytm/sprint/sdk/analytics/SprintAnalyticsDelegate;", "customPayloadBuilder", "Lcom/paytm/sprint/sdk/analytics/SprintCustomPayloadBuilder;", "payloadSchemaDelegate", "Lcom/paytm/sprint/sdk/analytics/SprintPayloadSchemaDelegate;", "navigationDelegate", "Lcom/paytm/sprint/sdk/navigation/SprintNavigationDelegate;", "gtmDelegate", "Lcom/paytm/sprint/sdk/gtm/SprintGTMDelegate;", "customActionables", "", "Lcom/paytm/sprint/sdk/delegates/SprintCustomActionables;", "dataProviders", "Lcom/paytm/sprint/sdk/delegates/SprintDataProvider;", "platformUI", "Lcom/paytm/sprint/sdk/SprintPlatformUI;", ResourceTraceBuffer.ChromeEntry.DARK_MODE_FROM_COLOR_DELEGATE, "Lcom/paytm/sprint/sdk/color/SprintColorDelegate;", "assetResolver", "Lcom/paytm/sprint/sdk/asset/SprintAssetResolver;", "safeAreaDelegate", "Lcom/paytm/sprint/sdk/SprintSafeAreaDelegate;", "fontDelegate", "Lcom/paytm/sprint/sdk/font/SprintFontDelegate;", "fontFamilyDelegate", "Lcom/paytm/sprint/sdk/font/SprintFontFamilyDelegate;", "localizationDelegate", "Lcom/paytm/sprint/sdk/localization/SprintLocalizationDelegate;", "defaultPageBackground", "", "isDebugBuild", "pressFeedbackEnabledByDefault", "presentationHooks", "Lcom/paytm/sprint/sdk/SprintPresentationHooks;", "enableLogging", "defaultTimeout", "", "cacheTimeout", "networkTimeout", "componentCacheSize", "", "interceptorChain", "Lcom/paytm/sprint/sdk/network/InterceptorChain;", "responseInterceptorChain", "Lcom/paytm/sprint/sdk/network/ResponseInterceptorChain;", "bundles", "", "Lcom/paytm/sprint/sdk/template/BundleConfig;", "strictBundles", "<init>", "(Lcom/paytm/sprint/sdk/network/SprintNetworkDelegate;Lcom/paytm/sprint/sdk/image/SprintImageDelegate;ZLcom/paytm/sprint/sdk/cache/SprintCacheDataDelegate;Lcom/paytm/sprint/sdk/analytics/SprintAnalyticsDelegate;Lcom/paytm/sprint/sdk/analytics/SprintCustomPayloadBuilder;Lcom/paytm/sprint/sdk/analytics/SprintPayloadSchemaDelegate;Lcom/paytm/sprint/sdk/navigation/SprintNavigationDelegate;Lcom/paytm/sprint/sdk/gtm/SprintGTMDelegate;Ljava/util/List;Ljava/util/List;Lcom/paytm/sprint/sdk/SprintPlatformUI;Lcom/paytm/sprint/sdk/color/SprintColorDelegate;Lcom/paytm/sprint/sdk/asset/SprintAssetResolver;Lcom/paytm/sprint/sdk/SprintSafeAreaDelegate;Lcom/paytm/sprint/sdk/font/SprintFontDelegate;Lcom/paytm/sprint/sdk/font/SprintFontFamilyDelegate;Lcom/paytm/sprint/sdk/localization/SprintLocalizationDelegate;Ljava/lang/String;ZZLcom/paytm/sprint/sdk/SprintPresentationHooks;ZJJJILcom/paytm/sprint/sdk/network/InterceptorChain;Lcom/paytm/sprint/sdk/network/ResponseInterceptorChain;Ljava/util/Map;Z)V", "getNetworkDelegate", "()Lcom/paytm/sprint/sdk/network/SprintNetworkDelegate;", "getImageDelegate", "()Lcom/paytm/sprint/sdk/image/SprintImageDelegate;", "getImageDelegateUserProvided", "()Z", "getCacheDataDelegate", "()Lcom/paytm/sprint/sdk/cache/SprintCacheDataDelegate;", "getAnalyticsDelegate", "()Lcom/paytm/sprint/sdk/analytics/SprintAnalyticsDelegate;", "getCustomPayloadBuilder", "()Lcom/paytm/sprint/sdk/analytics/SprintCustomPayloadBuilder;", "getPayloadSchemaDelegate", "()Lcom/paytm/sprint/sdk/analytics/SprintPayloadSchemaDelegate;", "getNavigationDelegate", "()Lcom/paytm/sprint/sdk/navigation/SprintNavigationDelegate;", "getGtmDelegate", "()Lcom/paytm/sprint/sdk/gtm/SprintGTMDelegate;", "getCustomActionables", "()Ljava/util/List;", "getDataProviders", "getPlatformUI", "()Lcom/paytm/sprint/sdk/SprintPlatformUI;", "getColorDelegate", "()Lcom/paytm/sprint/sdk/color/SprintColorDelegate;", "getAssetResolver", "()Lcom/paytm/sprint/sdk/asset/SprintAssetResolver;", "getSafeAreaDelegate", "()Lcom/paytm/sprint/sdk/SprintSafeAreaDelegate;", "getFontDelegate", "()Lcom/paytm/sprint/sdk/font/SprintFontDelegate;", "getFontFamilyDelegate", "()Lcom/paytm/sprint/sdk/font/SprintFontFamilyDelegate;", "getLocalizationDelegate", "()Lcom/paytm/sprint/sdk/localization/SprintLocalizationDelegate;", "getDefaultPageBackground", "()Ljava/lang/String;", "getPressFeedbackEnabledByDefault", "getPresentationHooks", "()Lcom/paytm/sprint/sdk/SprintPresentationHooks;", "getEnableLogging", "getDefaultTimeout", "()J", "getCacheTimeout", "getNetworkTimeout", "getComponentCacheSize", "()I", "getInterceptorChain", "()Lcom/paytm/sprint/sdk/network/InterceptorChain;", "getResponseInterceptorChain", "()Lcom/paytm/sprint/sdk/network/ResponseInterceptorChain;", "getBundles", "()Ljava/util/Map;", "getStrictBundles", "copy", "hasCustomNetworkDelegate", "hasCustomImageDelegate", "hasCustomCacheDataDelegate", "hasInterceptors", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "Builder", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SprintConfig {
    public static final long DEFAULT_CACHE_TIMEOUT = 5000;
    public static final int DEFAULT_COMPONENT_CACHE_SIZE = 100;
    public static final long DEFAULT_NETWORK_TIMEOUT = 30000;
    public static final long DEFAULT_TIMEOUT = 30000;
    private final SprintAnalyticsDelegate analyticsDelegate;
    private final SprintAssetResolver assetResolver;
    private final Map<String, BundleConfig> bundles;
    private final SprintCacheDataDelegate cacheDataDelegate;
    private final long cacheTimeout;
    private final SprintColorDelegate colorDelegate;
    private final int componentCacheSize;
    private final List<SprintCustomActionables> customActionables;
    private final SprintCustomPayloadBuilder customPayloadBuilder;
    private final List<SprintDataProvider> dataProviders;
    private final String defaultPageBackground;
    private final long defaultTimeout;
    private final boolean enableLogging;
    private final SprintFontDelegate fontDelegate;
    private final SprintFontFamilyDelegate fontFamilyDelegate;
    private final SprintGTMDelegate gtmDelegate;
    private final SprintImageDelegate imageDelegate;
    private final boolean imageDelegateUserProvided;
    private final InterceptorChain interceptorChain;
    private final boolean isDebugBuild;
    private final SprintLocalizationDelegate localizationDelegate;
    private final SprintNavigationDelegate navigationDelegate;
    private final SprintNetworkDelegate networkDelegate;
    private final long networkTimeout;
    private final SprintPayloadSchemaDelegate payloadSchemaDelegate;
    private final SprintPlatformUI platformUI;
    private final SprintPresentationHooks presentationHooks;
    private final boolean pressFeedbackEnabledByDefault;
    private final ResponseInterceptorChain responseInterceptorChain;
    private final SprintSafeAreaDelegate safeAreaDelegate;
    private final boolean strictBundles;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u0005J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u0011J\u000e\u0010B\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u0015J\u000e\u0010D\u001a\u00020\u00002\u0006\u0010E\u001a\u00020\u0018J\u000e\u0010F\u001a\u00020\u00002\u0006\u0010G\u001a\u00020\u001fJ\u0016\u0010H\u001a\u00020\u00002\u0006\u0010I\u001a\u00020\u001b2\u0006\u0010J\u001a\u00020KJ\u0016\u0010H\u001a\u00020\u00002\u0006\u0010I\u001a\u00020\u001b2\u0006\u0010L\u001a\u00020\u001cJ\u000e\u0010 \u001a\u00020\u00002\u0006\u0010@\u001a\u00020!J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010@\u001a\u00020'J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010@\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010M\u001a\u00020%J\u000e\u0010(\u001a\u00020\u00002\u0006\u0010@\u001a\u00020)J\u000e\u0010*\u001a\u00020\u00002\u0006\u0010@\u001a\u00020+J\u000e\u0010/\u001a\u00020\u00002\u0006\u0010N\u001a\u00020\u0007J\u000e\u00100\u001a\u00020\u00002\u0006\u0010N\u001a\u00020\u0007J\u000e\u00101\u001a\u00020\u00002\u0006\u0010N\u001a\u00020\u0007J\u000e\u0010.\u001a\u00020\u00002\u0006\u0010O\u001a\u00020\u001bJ\u000e\u0010,\u001a\u00020\u00002\u0006\u0010@\u001a\u00020-J\u0010\u00102\u001a\u00020\u00002\b\u0010P\u001a\u0004\u0018\u000103J\u000f\u0010Q\u001a\u0004\u0018\u000103H\u0000¢\u0006\u0002\bRJ\u000e\u00104\u001a\u00020\u00002\u0006\u0010S\u001a\u00020\u0007J\u000e\u00105\u001a\u00020\u00002\u0006\u0010T\u001a\u000206J\u000e\u00107\u001a\u00020\u00002\u0006\u0010T\u001a\u000206J\u000e\u00108\u001a\u00020\u00002\u0006\u0010T\u001a\u000206J\u000e\u00109\u001a\u00020\u00002\u0006\u0010U\u001a\u00020:J\u000e\u0010V\u001a\u00020\u00002\u0006\u0010W\u001a\u00020XJ\u000e\u0010Y\u001a\u00020\u00002\u0006\u0010W\u001a\u00020ZJ\u000e\u0010;\u001a\u00020\u00002\u0006\u0010[\u001a\u00020<J\u000e\u0010\\\u001a\u00020\u00002\u0006\u0010W\u001a\u00020]J\u0006\u0010^\u001a\u00020_R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aj\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c`\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"Lcom/paytm/sprint/sdk/SprintConfig$Builder;", "", "<init>", "()V", "networkDelegate", "Lcom/paytm/sprint/sdk/network/SprintNetworkDelegate;", "imageDelegateUserProvided", "", "imageDelegate", "Lcom/paytm/sprint/sdk/image/SprintImageDelegate;", "cacheDataDelegate", "Lcom/paytm/sprint/sdk/cache/SprintCacheDataDelegate;", "analyticsDelegate", "Lcom/paytm/sprint/sdk/analytics/SprintAnalyticsDelegate;", "customPayloadBuilder", "Lcom/paytm/sprint/sdk/analytics/SprintCustomPayloadBuilder;", "payloadSchemaDelegate", "Lcom/paytm/sprint/sdk/analytics/SprintPayloadSchemaDelegate;", "navigationDelegate", "Lcom/paytm/sprint/sdk/navigation/SprintNavigationDelegate;", "gtmDelegate", "Lcom/paytm/sprint/sdk/gtm/SprintGTMDelegate;", "customActionablesList", "", "Lcom/paytm/sprint/sdk/delegates/SprintCustomActionables;", "bundlesMap", "Ljava/util/LinkedHashMap;", "", "Lcom/paytm/sprint/sdk/template/BundleConfig;", "Lkotlin/collections/LinkedHashMap;", "dataProvidersList", "Lcom/paytm/sprint/sdk/delegates/SprintDataProvider;", "platformUI", "Lcom/paytm/sprint/sdk/SprintPlatformUI;", ResourceTraceBuffer.ChromeEntry.DARK_MODE_FROM_COLOR_DELEGATE, "Lcom/paytm/sprint/sdk/color/SprintColorDelegate;", "assetResolver", "Lcom/paytm/sprint/sdk/asset/SprintAssetResolver;", "safeAreaDelegate", "Lcom/paytm/sprint/sdk/SprintSafeAreaDelegate;", "fontDelegate", "Lcom/paytm/sprint/sdk/font/SprintFontDelegate;", "fontFamilyDelegate", "Lcom/paytm/sprint/sdk/font/SprintFontFamilyDelegate;", "localizationDelegate", "Lcom/paytm/sprint/sdk/localization/SprintLocalizationDelegate;", "defaultPageBackground", "isDebugBuild", "strictBundles", "pressFeedbackEnabledByDefault", "presentationHooks", "Lcom/paytm/sprint/sdk/SprintPresentationHooks;", "enableLogging", "defaultTimeout", "", "cacheTimeout", "networkTimeout", "componentCacheSize", "", "interceptorChain", "Lcom/paytm/sprint/sdk/network/InterceptorChain;", "customInterceptorChain", "responseInterceptorChain", "Lcom/paytm/sprint/sdk/network/ResponseInterceptorChain;", "delegate", "builder", "useGenericPayloadBuilder", "schemaDelegate", "addCustomActionable", "actionable", "addDataProvider", "provider", "addBundle", "name", "source", "Lcom/paytm/sprint/sdk/template/BundleSource;", "config", "resolver", "value", "colorValue", "hooks", "currentPresentationHooks", "currentPresentationHooks$sprint_sdk_release", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "timeoutMs", "size", "addDomainInterceptor", "interceptor", "Lcom/paytm/sprint/sdk/network/SprintDomainRequestInterceptor;", "addInterceptor", "Lcom/paytm/sprint/sdk/network/SprintRequestInterceptor;", "chain", "addResponseInterceptor", "Lcom/paytm/sprint/sdk/network/SprintResponseInterceptor;", "build", "Lcom/paytm/sprint/sdk/SprintConfig;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private SprintAnalyticsDelegate analyticsDelegate;
        private SprintAssetResolver assetResolver;
        private SprintColorDelegate colorDelegate;
        private InterceptorChain customInterceptorChain;
        private SprintCustomPayloadBuilder customPayloadBuilder;
        private String defaultPageBackground;
        private boolean enableLogging;
        private SprintFontDelegate fontDelegate;
        private SprintFontFamilyDelegate fontFamilyDelegate;
        private SprintGTMDelegate gtmDelegate;
        private boolean imageDelegateUserProvided;
        private boolean isDebugBuild;
        private SprintLocalizationDelegate localizationDelegate;
        private SprintNavigationDelegate navigationDelegate;
        private SprintNetworkDelegate networkDelegate;
        private SprintPayloadSchemaDelegate payloadSchemaDelegate;
        private SprintPlatformUI platformUI;
        private SprintPresentationHooks presentationHooks;
        private SprintSafeAreaDelegate safeAreaDelegate;
        private boolean strictBundles;
        private SprintImageDelegate imageDelegate = DefaultSprintImageDelegate_androidKt.defaultSprintImageDelegate();
        private SprintCacheDataDelegate cacheDataDelegate = PlatformJsonLoaderCacheDelegate.INSTANCE;
        private final List<SprintCustomActionables> customActionablesList = new ArrayList();
        private final LinkedHashMap<String, BundleConfig> bundlesMap = new LinkedHashMap<>();
        private final List<SprintDataProvider> dataProvidersList = new ArrayList();
        private boolean pressFeedbackEnabledByDefault = true;
        private long defaultTimeout = 30000;
        private long cacheTimeout = SprintConfig.DEFAULT_CACHE_TIMEOUT;
        private long networkTimeout = 30000;
        private int componentCacheSize = 100;
        private final InterceptorChain interceptorChain = new InterceptorChain();
        private final ResponseInterceptorChain responseInterceptorChain = new ResponseInterceptorChain();

        public final Builder addBundle(String name, BundleSource source) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(source, "source");
            this.bundlesMap.put(name, BundleConfig.INSTANCE.m417default(source));
            return this;
        }

        public final Builder addCustomActionable(SprintCustomActionables actionable) {
            Intrinsics.checkNotNullParameter(actionable, "actionable");
            this.customActionablesList.add(actionable);
            return this;
        }

        public final Builder addDataProvider(SprintDataProvider provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.dataProvidersList.add(provider);
            return this;
        }

        public final Builder addDomainInterceptor(SprintDomainRequestInterceptor interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.interceptorChain.addDomainInterceptor(interceptor);
            return this;
        }

        public final Builder addInterceptor(SprintRequestInterceptor interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.interceptorChain.addInterceptor(interceptor);
            return this;
        }

        public final Builder addResponseInterceptor(SprintResponseInterceptor interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.responseInterceptorChain.add(interceptor);
            return this;
        }

        public final Builder analyticsDelegate(SprintAnalyticsDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.analyticsDelegate = delegate;
            return this;
        }

        public final Builder assetResolver(SprintAssetResolver resolver) {
            Intrinsics.checkNotNullParameter(resolver, "resolver");
            this.assetResolver = resolver;
            return this;
        }

        public final SprintConfig build() {
            InterceptorChain interceptorChain;
            SprintCustomPayloadBuilder sprintGenericPayloadBuilder;
            InterceptorChain interceptorChain2 = this.customInterceptorChain;
            if (interceptorChain2 != null) {
                interceptorChain = interceptorChain2;
            } else if (this.interceptorChain.isEmpty()) {
                interceptorChain = null;
            } else {
                interceptorChain2 = this.interceptorChain;
                interceptorChain = interceptorChain2;
            }
            ResponseInterceptorChain responseInterceptorChain = this.responseInterceptorChain.isEmpty() ? null : this.responseInterceptorChain;
            SprintPayloadSchemaDelegate sprintPayloadSchemaDelegate = this.payloadSchemaDelegate;
            SprintCustomPayloadBuilder sprintCustomPayloadBuilder = this.customPayloadBuilder;
            if (sprintCustomPayloadBuilder == null) {
                sprintGenericPayloadBuilder = sprintPayloadSchemaDelegate != null ? new SprintGenericPayloadBuilder(sprintPayloadSchemaDelegate) : null;
            } else {
                sprintGenericPayloadBuilder = sprintCustomPayloadBuilder;
            }
            if (this.customPayloadBuilder == null && sprintPayloadSchemaDelegate != null && this.enableLogging) {
                System.out.getClass();
            }
            SprintNetworkDelegate failingNetworkDelegate = this.networkDelegate;
            if (failingNetworkDelegate == null) {
                failingNetworkDelegate = new FailingNetworkDelegate("No network delegate configured. Ktor is no longer bundled with the SDK. Please provide a custom SprintNetworkDelegate via SprintConfig.builder().networkDelegate(yourDelegate).build()");
            }
            return new SprintConfig(failingNetworkDelegate, this.imageDelegate, this.imageDelegateUserProvided, this.cacheDataDelegate, this.analyticsDelegate, sprintGenericPayloadBuilder, sprintPayloadSchemaDelegate, this.navigationDelegate, this.gtmDelegate, CollectionsKt.toList(this.customActionablesList), CollectionsKt.toList(this.dataProvidersList), this.platformUI, this.colorDelegate, this.assetResolver, this.safeAreaDelegate, this.fontDelegate, this.fontFamilyDelegate, this.localizationDelegate, this.defaultPageBackground, this.isDebugBuild, this.pressFeedbackEnabledByDefault, this.presentationHooks, this.enableLogging, this.defaultTimeout, this.cacheTimeout, this.networkTimeout, this.componentCacheSize, interceptorChain, responseInterceptorChain, MapsKt.toMap(this.bundlesMap), this.strictBundles);
        }

        public final Builder cacheDataDelegate(SprintCacheDataDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.cacheDataDelegate = delegate;
            return this;
        }

        public final Builder cacheTimeout(long timeoutMs) {
            if (timeoutMs <= 0) {
                throw new IllegalArgumentException("Cache timeout must be positive");
            }
            this.cacheTimeout = timeoutMs;
            return this;
        }

        public final Builder colorDelegate(SprintColorDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.colorDelegate = delegate;
            return this;
        }

        public final Builder componentCacheSize(int size) {
            if (size <= 0) {
                throw new IllegalArgumentException("Component cache size must be positive");
            }
            this.componentCacheSize = size;
            return this;
        }

        /* JADX INFO: renamed from: currentPresentationHooks$sprint_sdk_release, reason: from getter */
        public final SprintPresentationHooks getPresentationHooks() {
            return this.presentationHooks;
        }

        public final Builder customPayloadBuilder(SprintCustomPayloadBuilder builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            this.customPayloadBuilder = builder;
            return this;
        }

        public final Builder defaultPageBackground(String colorValue) {
            Intrinsics.checkNotNullParameter(colorValue, "colorValue");
            this.defaultPageBackground = colorValue;
            return this;
        }

        public final Builder defaultTimeout(long timeoutMs) {
            if (timeoutMs <= 0) {
                throw new IllegalArgumentException("Timeout must be positive");
            }
            this.defaultTimeout = timeoutMs;
            return this;
        }

        public final Builder enableLogging(boolean enabled) {
            this.enableLogging = enabled;
            return this;
        }

        public final Builder fontDelegate(SprintFontDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.fontDelegate = delegate;
            return this;
        }

        public final Builder fontFamilyDelegate(SprintFontFamilyDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.fontFamilyDelegate = delegate;
            return this;
        }

        public final Builder gtmDelegate(SprintGTMDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.gtmDelegate = delegate;
            return this;
        }

        public final Builder imageDelegate(SprintImageDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.imageDelegate = delegate;
            this.imageDelegateUserProvided = true;
            return this;
        }

        public final Builder interceptorChain(InterceptorChain chain) {
            Intrinsics.checkNotNullParameter(chain, "chain");
            this.customInterceptorChain = chain;
            return this;
        }

        public final Builder isDebugBuild(boolean value) {
            this.isDebugBuild = value;
            return this;
        }

        public final Builder localizationDelegate(SprintLocalizationDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.localizationDelegate = delegate;
            return this;
        }

        public final Builder navigationDelegate(SprintNavigationDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.navigationDelegate = delegate;
            return this;
        }

        public final Builder networkDelegate(SprintNetworkDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.networkDelegate = delegate;
            return this;
        }

        public final Builder networkTimeout(long timeoutMs) {
            if (timeoutMs <= 0) {
                throw new IllegalArgumentException("Network timeout must be positive");
            }
            this.networkTimeout = timeoutMs;
            return this;
        }

        public final Builder payloadSchemaDelegate(SprintPayloadSchemaDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.payloadSchemaDelegate = delegate;
            return this;
        }

        public final Builder platformUI(SprintPlatformUI delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.platformUI = delegate;
            return this;
        }

        public final Builder presentationHooks(SprintPresentationHooks hooks) {
            this.presentationHooks = hooks;
            return this;
        }

        public final Builder pressFeedbackEnabledByDefault(boolean value) {
            this.pressFeedbackEnabledByDefault = value;
            return this;
        }

        public final Builder safeAreaDelegate(SprintSafeAreaDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.safeAreaDelegate = delegate;
            return this;
        }

        public final Builder strictBundles(boolean value) {
            this.strictBundles = value;
            return this;
        }

        public final Builder useGenericPayloadBuilder(SprintPayloadSchemaDelegate schemaDelegate) {
            Intrinsics.checkNotNullParameter(schemaDelegate, "schemaDelegate");
            this.payloadSchemaDelegate = schemaDelegate;
            this.customPayloadBuilder = new SprintGenericPayloadBuilder(schemaDelegate);
            return this;
        }

        public final Builder addBundle(String name, BundleConfig config) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(config, "config");
            this.bundlesMap.put(name, config);
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/paytm/sprint/sdk/SprintConfig$Companion;", "", "<init>", "()V", "DEFAULT_TIMEOUT", "", "DEFAULT_CACHE_TIMEOUT", "DEFAULT_NETWORK_TIMEOUT", "DEFAULT_COMPONENT_CACHE_SIZE", "", "builder", "Lcom/paytm/sprint/sdk/SprintConfig$Builder;", "default", "Lcom/paytm/sprint/sdk/SprintConfig;", "withNetworkDelegate", "delegate", "Lcom/paytm/sprint/sdk/network/SprintNetworkDelegate;", "withImageDelegate", "Lcom/paytm/sprint/sdk/image/SprintImageDelegate;", "withCacheDataDelegate", "Lcom/paytm/sprint/sdk/cache/SprintCacheDataDelegate;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Builder builder() {
            return new Builder();
        }

        /* JADX INFO: renamed from: default, reason: not valid java name */
        public final SprintConfig m349default() {
            return new Builder().build();
        }

        public final SprintConfig withCacheDataDelegate(SprintCacheDataDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            return new Builder().cacheDataDelegate(delegate).build();
        }

        public final SprintConfig withImageDelegate(SprintImageDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            return new Builder().imageDelegate(delegate).build();
        }

        public final SprintConfig withNetworkDelegate(SprintNetworkDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            return new Builder().networkDelegate(delegate).build();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SprintConfig(SprintNetworkDelegate networkDelegate, SprintImageDelegate imageDelegate, boolean z10, SprintCacheDataDelegate cacheDataDelegate, SprintAnalyticsDelegate sprintAnalyticsDelegate, SprintCustomPayloadBuilder sprintCustomPayloadBuilder, SprintPayloadSchemaDelegate sprintPayloadSchemaDelegate, SprintNavigationDelegate sprintNavigationDelegate, SprintGTMDelegate sprintGTMDelegate, List<? extends SprintCustomActionables> customActionables, List<? extends SprintDataProvider> dataProviders, SprintPlatformUI sprintPlatformUI, SprintColorDelegate sprintColorDelegate, SprintAssetResolver sprintAssetResolver, SprintSafeAreaDelegate sprintSafeAreaDelegate, SprintFontDelegate sprintFontDelegate, SprintFontFamilyDelegate sprintFontFamilyDelegate, SprintLocalizationDelegate sprintLocalizationDelegate, String str, boolean z11, boolean z12, SprintPresentationHooks sprintPresentationHooks, boolean z13, long j10, long j11, long j12, int i10, InterceptorChain interceptorChain, ResponseInterceptorChain responseInterceptorChain, Map<String, BundleConfig> bundles, boolean z14) {
        Intrinsics.checkNotNullParameter(networkDelegate, "networkDelegate");
        Intrinsics.checkNotNullParameter(imageDelegate, "imageDelegate");
        Intrinsics.checkNotNullParameter(cacheDataDelegate, "cacheDataDelegate");
        Intrinsics.checkNotNullParameter(customActionables, "customActionables");
        Intrinsics.checkNotNullParameter(dataProviders, "dataProviders");
        Intrinsics.checkNotNullParameter(bundles, "bundles");
        this.networkDelegate = networkDelegate;
        this.imageDelegate = imageDelegate;
        this.imageDelegateUserProvided = z10;
        this.cacheDataDelegate = cacheDataDelegate;
        this.analyticsDelegate = sprintAnalyticsDelegate;
        this.customPayloadBuilder = sprintCustomPayloadBuilder;
        this.payloadSchemaDelegate = sprintPayloadSchemaDelegate;
        this.navigationDelegate = sprintNavigationDelegate;
        this.gtmDelegate = sprintGTMDelegate;
        this.customActionables = customActionables;
        this.dataProviders = dataProviders;
        this.platformUI = sprintPlatformUI;
        this.colorDelegate = sprintColorDelegate;
        this.assetResolver = sprintAssetResolver;
        this.safeAreaDelegate = sprintSafeAreaDelegate;
        this.fontDelegate = sprintFontDelegate;
        this.fontFamilyDelegate = sprintFontFamilyDelegate;
        this.localizationDelegate = sprintLocalizationDelegate;
        this.defaultPageBackground = str;
        this.isDebugBuild = z11;
        this.pressFeedbackEnabledByDefault = z12;
        this.presentationHooks = sprintPresentationHooks;
        this.enableLogging = z13;
        this.defaultTimeout = j10;
        this.cacheTimeout = j11;
        this.networkTimeout = j12;
        this.componentCacheSize = i10;
        this.interceptorChain = interceptorChain;
        this.responseInterceptorChain = responseInterceptorChain;
        this.bundles = bundles;
        this.strictBundles = z14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SprintConfig copy$default(SprintConfig sprintConfig, SprintNetworkDelegate sprintNetworkDelegate, SprintImageDelegate sprintImageDelegate, boolean z10, SprintCacheDataDelegate sprintCacheDataDelegate, SprintAnalyticsDelegate sprintAnalyticsDelegate, SprintCustomPayloadBuilder sprintCustomPayloadBuilder, SprintPayloadSchemaDelegate sprintPayloadSchemaDelegate, SprintNavigationDelegate sprintNavigationDelegate, SprintGTMDelegate sprintGTMDelegate, List list, List list2, SprintPlatformUI sprintPlatformUI, SprintColorDelegate sprintColorDelegate, SprintAssetResolver sprintAssetResolver, SprintSafeAreaDelegate sprintSafeAreaDelegate, SprintFontDelegate sprintFontDelegate, SprintFontFamilyDelegate sprintFontFamilyDelegate, SprintLocalizationDelegate sprintLocalizationDelegate, String str, boolean z11, boolean z12, SprintPresentationHooks sprintPresentationHooks, boolean z13, long j10, long j11, long j12, int i10, InterceptorChain interceptorChain, ResponseInterceptorChain responseInterceptorChain, Map map, boolean z14, int i11, Object obj) {
        boolean z15;
        Map map2;
        SprintNetworkDelegate sprintNetworkDelegate2 = (i11 & 1) != 0 ? sprintConfig.networkDelegate : sprintNetworkDelegate;
        SprintImageDelegate sprintImageDelegate2 = (i11 & 2) != 0 ? sprintConfig.imageDelegate : sprintImageDelegate;
        boolean z16 = (i11 & 4) != 0 ? sprintConfig.imageDelegateUserProvided : z10;
        SprintCacheDataDelegate sprintCacheDataDelegate2 = (i11 & 8) != 0 ? sprintConfig.cacheDataDelegate : sprintCacheDataDelegate;
        SprintAnalyticsDelegate sprintAnalyticsDelegate2 = (i11 & 16) != 0 ? sprintConfig.analyticsDelegate : sprintAnalyticsDelegate;
        SprintCustomPayloadBuilder sprintCustomPayloadBuilder2 = (i11 & 32) != 0 ? sprintConfig.customPayloadBuilder : sprintCustomPayloadBuilder;
        SprintPayloadSchemaDelegate sprintPayloadSchemaDelegate2 = (i11 & 64) != 0 ? sprintConfig.payloadSchemaDelegate : sprintPayloadSchemaDelegate;
        SprintNavigationDelegate sprintNavigationDelegate2 = (i11 & 128) != 0 ? sprintConfig.navigationDelegate : sprintNavigationDelegate;
        SprintGTMDelegate sprintGTMDelegate2 = (i11 & 256) != 0 ? sprintConfig.gtmDelegate : sprintGTMDelegate;
        List list3 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? sprintConfig.customActionables : list;
        List list4 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? sprintConfig.dataProviders : list2;
        SprintPlatformUI sprintPlatformUI2 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? sprintConfig.platformUI : sprintPlatformUI;
        SprintColorDelegate sprintColorDelegate2 = (i11 & 4096) != 0 ? sprintConfig.colorDelegate : sprintColorDelegate;
        SprintAssetResolver sprintAssetResolver2 = (i11 & 8192) != 0 ? sprintConfig.assetResolver : sprintAssetResolver;
        SprintNetworkDelegate sprintNetworkDelegate3 = sprintNetworkDelegate2;
        SprintSafeAreaDelegate sprintSafeAreaDelegate2 = (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? sprintConfig.safeAreaDelegate : sprintSafeAreaDelegate;
        SprintFontDelegate sprintFontDelegate2 = (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? sprintConfig.fontDelegate : sprintFontDelegate;
        SprintFontFamilyDelegate sprintFontFamilyDelegate2 = (i11 & 65536) != 0 ? sprintConfig.fontFamilyDelegate : sprintFontFamilyDelegate;
        SprintLocalizationDelegate sprintLocalizationDelegate2 = (i11 & 131072) != 0 ? sprintConfig.localizationDelegate : sprintLocalizationDelegate;
        String str2 = (i11 & 262144) != 0 ? sprintConfig.defaultPageBackground : str;
        boolean z17 = (i11 & 524288) != 0 ? sprintConfig.isDebugBuild : z11;
        boolean z18 = (i11 & 1048576) != 0 ? sprintConfig.pressFeedbackEnabledByDefault : z12;
        SprintPresentationHooks sprintPresentationHooks2 = (i11 & 2097152) != 0 ? sprintConfig.presentationHooks : sprintPresentationHooks;
        boolean z19 = (i11 & 4194304) != 0 ? sprintConfig.enableLogging : z13;
        SprintSafeAreaDelegate sprintSafeAreaDelegate3 = sprintSafeAreaDelegate2;
        long j13 = (i11 & 8388608) != 0 ? sprintConfig.defaultTimeout : j10;
        long j14 = (i11 & 16777216) != 0 ? sprintConfig.cacheTimeout : j11;
        long j15 = (i11 & 33554432) != 0 ? sprintConfig.networkTimeout : j12;
        int i12 = (i11 & 67108864) != 0 ? sprintConfig.componentCacheSize : i10;
        InterceptorChain interceptorChain2 = (i11 & 134217728) != 0 ? sprintConfig.interceptorChain : interceptorChain;
        int i13 = i12;
        ResponseInterceptorChain responseInterceptorChain2 = (i11 & 268435456) != 0 ? sprintConfig.responseInterceptorChain : responseInterceptorChain;
        Map map3 = (i11 & 536870912) != 0 ? sprintConfig.bundles : map;
        if ((i11 & 1073741824) != 0) {
            map2 = map3;
            z15 = sprintConfig.strictBundles;
        } else {
            z15 = z14;
            map2 = map3;
        }
        return sprintConfig.copy(sprintNetworkDelegate3, sprintImageDelegate2, z16, sprintCacheDataDelegate2, sprintAnalyticsDelegate2, sprintCustomPayloadBuilder2, sprintPayloadSchemaDelegate2, sprintNavigationDelegate2, sprintGTMDelegate2, list3, list4, sprintPlatformUI2, sprintColorDelegate2, sprintAssetResolver2, sprintSafeAreaDelegate3, sprintFontDelegate2, sprintFontFamilyDelegate2, sprintLocalizationDelegate2, str2, z17, z18, sprintPresentationHooks2, z19, j13, j14, j15, i13, interceptorChain2, responseInterceptorChain2, map2, z15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SprintNetworkDelegate getNetworkDelegate() {
        return this.networkDelegate;
    }

    public final List<SprintCustomActionables> component10() {
        return this.customActionables;
    }

    public final List<SprintDataProvider> component11() {
        return this.dataProviders;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final SprintPlatformUI getPlatformUI() {
        return this.platformUI;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final SprintColorDelegate getColorDelegate() {
        return this.colorDelegate;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final SprintAssetResolver getAssetResolver() {
        return this.assetResolver;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final SprintSafeAreaDelegate getSafeAreaDelegate() {
        return this.safeAreaDelegate;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final SprintFontDelegate getFontDelegate() {
        return this.fontDelegate;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final SprintFontFamilyDelegate getFontFamilyDelegate() {
        return this.fontFamilyDelegate;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final SprintLocalizationDelegate getLocalizationDelegate() {
        return this.localizationDelegate;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getDefaultPageBackground() {
        return this.defaultPageBackground;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SprintImageDelegate getImageDelegate() {
        return this.imageDelegate;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getIsDebugBuild() {
        return this.isDebugBuild;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getPressFeedbackEnabledByDefault() {
        return this.pressFeedbackEnabledByDefault;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final SprintPresentationHooks getPresentationHooks() {
        return this.presentationHooks;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getEnableLogging() {
        return this.enableLogging;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final long getDefaultTimeout() {
        return this.defaultTimeout;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final long getCacheTimeout() {
        return this.cacheTimeout;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final long getNetworkTimeout() {
        return this.networkTimeout;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final int getComponentCacheSize() {
        return this.componentCacheSize;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final InterceptorChain getInterceptorChain() {
        return this.interceptorChain;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final ResponseInterceptorChain getResponseInterceptorChain() {
        return this.responseInterceptorChain;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getImageDelegateUserProvided() {
        return this.imageDelegateUserProvided;
    }

    public final Map<String, BundleConfig> component30() {
        return this.bundles;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final boolean getStrictBundles() {
        return this.strictBundles;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SprintCacheDataDelegate getCacheDataDelegate() {
        return this.cacheDataDelegate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SprintAnalyticsDelegate getAnalyticsDelegate() {
        return this.analyticsDelegate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SprintCustomPayloadBuilder getCustomPayloadBuilder() {
        return this.customPayloadBuilder;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SprintPayloadSchemaDelegate getPayloadSchemaDelegate() {
        return this.payloadSchemaDelegate;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final SprintNavigationDelegate getNavigationDelegate() {
        return this.navigationDelegate;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final SprintGTMDelegate getGtmDelegate() {
        return this.gtmDelegate;
    }

    public final SprintConfig copy(SprintNetworkDelegate networkDelegate, SprintImageDelegate imageDelegate, boolean imageDelegateUserProvided, SprintCacheDataDelegate cacheDataDelegate, SprintAnalyticsDelegate analyticsDelegate, SprintCustomPayloadBuilder customPayloadBuilder, SprintPayloadSchemaDelegate payloadSchemaDelegate, SprintNavigationDelegate navigationDelegate, SprintGTMDelegate gtmDelegate, List<? extends SprintCustomActionables> customActionables, List<? extends SprintDataProvider> dataProviders, SprintPlatformUI platformUI, SprintColorDelegate colorDelegate, SprintAssetResolver assetResolver, SprintSafeAreaDelegate safeAreaDelegate, SprintFontDelegate fontDelegate, SprintFontFamilyDelegate fontFamilyDelegate, SprintLocalizationDelegate localizationDelegate, String defaultPageBackground, boolean isDebugBuild, boolean pressFeedbackEnabledByDefault, SprintPresentationHooks presentationHooks, boolean enableLogging, long defaultTimeout, long cacheTimeout, long networkTimeout, int componentCacheSize, InterceptorChain interceptorChain, ResponseInterceptorChain responseInterceptorChain, Map<String, BundleConfig> bundles, boolean strictBundles) {
        Intrinsics.checkNotNullParameter(networkDelegate, "networkDelegate");
        Intrinsics.checkNotNullParameter(imageDelegate, "imageDelegate");
        Intrinsics.checkNotNullParameter(cacheDataDelegate, "cacheDataDelegate");
        Intrinsics.checkNotNullParameter(customActionables, "customActionables");
        Intrinsics.checkNotNullParameter(dataProviders, "dataProviders");
        Intrinsics.checkNotNullParameter(bundles, "bundles");
        return new SprintConfig(networkDelegate, imageDelegate, imageDelegateUserProvided, cacheDataDelegate, analyticsDelegate, customPayloadBuilder, payloadSchemaDelegate, navigationDelegate, gtmDelegate, customActionables, dataProviders, platformUI, colorDelegate, assetResolver, safeAreaDelegate, fontDelegate, fontFamilyDelegate, localizationDelegate, defaultPageBackground, isDebugBuild, pressFeedbackEnabledByDefault, presentationHooks, enableLogging, defaultTimeout, cacheTimeout, networkTimeout, componentCacheSize, interceptorChain, responseInterceptorChain, bundles, strictBundles);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SprintConfig)) {
            return false;
        }
        SprintConfig sprintConfig = (SprintConfig) other;
        return Intrinsics.areEqual(this.networkDelegate, sprintConfig.networkDelegate) && Intrinsics.areEqual(this.imageDelegate, sprintConfig.imageDelegate) && this.imageDelegateUserProvided == sprintConfig.imageDelegateUserProvided && Intrinsics.areEqual(this.cacheDataDelegate, sprintConfig.cacheDataDelegate) && Intrinsics.areEqual(this.analyticsDelegate, sprintConfig.analyticsDelegate) && Intrinsics.areEqual(this.customPayloadBuilder, sprintConfig.customPayloadBuilder) && Intrinsics.areEqual(this.payloadSchemaDelegate, sprintConfig.payloadSchemaDelegate) && Intrinsics.areEqual(this.navigationDelegate, sprintConfig.navigationDelegate) && Intrinsics.areEqual(this.gtmDelegate, sprintConfig.gtmDelegate) && Intrinsics.areEqual(this.customActionables, sprintConfig.customActionables) && Intrinsics.areEqual(this.dataProviders, sprintConfig.dataProviders) && Intrinsics.areEqual(this.platformUI, sprintConfig.platformUI) && Intrinsics.areEqual(this.colorDelegate, sprintConfig.colorDelegate) && Intrinsics.areEqual(this.assetResolver, sprintConfig.assetResolver) && Intrinsics.areEqual(this.safeAreaDelegate, sprintConfig.safeAreaDelegate) && Intrinsics.areEqual(this.fontDelegate, sprintConfig.fontDelegate) && Intrinsics.areEqual(this.fontFamilyDelegate, sprintConfig.fontFamilyDelegate) && Intrinsics.areEqual(this.localizationDelegate, sprintConfig.localizationDelegate) && Intrinsics.areEqual(this.defaultPageBackground, sprintConfig.defaultPageBackground) && this.isDebugBuild == sprintConfig.isDebugBuild && this.pressFeedbackEnabledByDefault == sprintConfig.pressFeedbackEnabledByDefault && Intrinsics.areEqual(this.presentationHooks, sprintConfig.presentationHooks) && this.enableLogging == sprintConfig.enableLogging && this.defaultTimeout == sprintConfig.defaultTimeout && this.cacheTimeout == sprintConfig.cacheTimeout && this.networkTimeout == sprintConfig.networkTimeout && this.componentCacheSize == sprintConfig.componentCacheSize && Intrinsics.areEqual(this.interceptorChain, sprintConfig.interceptorChain) && Intrinsics.areEqual(this.responseInterceptorChain, sprintConfig.responseInterceptorChain) && Intrinsics.areEqual(this.bundles, sprintConfig.bundles) && this.strictBundles == sprintConfig.strictBundles;
    }

    public final SprintAnalyticsDelegate getAnalyticsDelegate() {
        return this.analyticsDelegate;
    }

    public final SprintAssetResolver getAssetResolver() {
        return this.assetResolver;
    }

    public final Map<String, BundleConfig> getBundles() {
        return this.bundles;
    }

    public final SprintCacheDataDelegate getCacheDataDelegate() {
        return this.cacheDataDelegate;
    }

    public final long getCacheTimeout() {
        return this.cacheTimeout;
    }

    public final SprintColorDelegate getColorDelegate() {
        return this.colorDelegate;
    }

    public final int getComponentCacheSize() {
        return this.componentCacheSize;
    }

    public final List<SprintCustomActionables> getCustomActionables() {
        return this.customActionables;
    }

    public final SprintCustomPayloadBuilder getCustomPayloadBuilder() {
        return this.customPayloadBuilder;
    }

    public final List<SprintDataProvider> getDataProviders() {
        return this.dataProviders;
    }

    public final String getDefaultPageBackground() {
        return this.defaultPageBackground;
    }

    public final long getDefaultTimeout() {
        return this.defaultTimeout;
    }

    public final boolean getEnableLogging() {
        return this.enableLogging;
    }

    public final SprintFontDelegate getFontDelegate() {
        return this.fontDelegate;
    }

    public final SprintFontFamilyDelegate getFontFamilyDelegate() {
        return this.fontFamilyDelegate;
    }

    public final SprintGTMDelegate getGtmDelegate() {
        return this.gtmDelegate;
    }

    public final SprintImageDelegate getImageDelegate() {
        return this.imageDelegate;
    }

    public final boolean getImageDelegateUserProvided() {
        return this.imageDelegateUserProvided;
    }

    public final InterceptorChain getInterceptorChain() {
        return this.interceptorChain;
    }

    public final SprintLocalizationDelegate getLocalizationDelegate() {
        return this.localizationDelegate;
    }

    public final SprintNavigationDelegate getNavigationDelegate() {
        return this.navigationDelegate;
    }

    public final SprintNetworkDelegate getNetworkDelegate() {
        return this.networkDelegate;
    }

    public final long getNetworkTimeout() {
        return this.networkTimeout;
    }

    public final SprintPayloadSchemaDelegate getPayloadSchemaDelegate() {
        return this.payloadSchemaDelegate;
    }

    public final SprintPlatformUI getPlatformUI() {
        return this.platformUI;
    }

    public final SprintPresentationHooks getPresentationHooks() {
        return this.presentationHooks;
    }

    public final boolean getPressFeedbackEnabledByDefault() {
        return this.pressFeedbackEnabledByDefault;
    }

    public final ResponseInterceptorChain getResponseInterceptorChain() {
        return this.responseInterceptorChain;
    }

    public final SprintSafeAreaDelegate getSafeAreaDelegate() {
        return this.safeAreaDelegate;
    }

    public final boolean getStrictBundles() {
        return this.strictBundles;
    }

    public final boolean hasCustomCacheDataDelegate() {
        return !(this.cacheDataDelegate instanceof PlatformJsonLoaderCacheDelegate);
    }

    public final boolean hasCustomImageDelegate() {
        return this.imageDelegateUserProvided;
    }

    public final boolean hasCustomNetworkDelegate() {
        return !(this.networkDelegate instanceof FailingNetworkDelegate);
    }

    public final boolean hasInterceptors() {
        InterceptorChain interceptorChain = this.interceptorChain;
        return (interceptorChain == null || interceptorChain.isEmpty()) ? false : true;
    }

    public int hashCode() {
        int iHashCode = ((((((this.networkDelegate.hashCode() * 31) + this.imageDelegate.hashCode()) * 31) + Boolean.hashCode(this.imageDelegateUserProvided)) * 31) + this.cacheDataDelegate.hashCode()) * 31;
        SprintAnalyticsDelegate sprintAnalyticsDelegate = this.analyticsDelegate;
        int iHashCode2 = (iHashCode + (sprintAnalyticsDelegate == null ? 0 : sprintAnalyticsDelegate.hashCode())) * 31;
        SprintCustomPayloadBuilder sprintCustomPayloadBuilder = this.customPayloadBuilder;
        int iHashCode3 = (iHashCode2 + (sprintCustomPayloadBuilder == null ? 0 : sprintCustomPayloadBuilder.hashCode())) * 31;
        SprintPayloadSchemaDelegate sprintPayloadSchemaDelegate = this.payloadSchemaDelegate;
        int iHashCode4 = (iHashCode3 + (sprintPayloadSchemaDelegate == null ? 0 : sprintPayloadSchemaDelegate.hashCode())) * 31;
        SprintNavigationDelegate sprintNavigationDelegate = this.navigationDelegate;
        int iHashCode5 = (iHashCode4 + (sprintNavigationDelegate == null ? 0 : sprintNavigationDelegate.hashCode())) * 31;
        SprintGTMDelegate sprintGTMDelegate = this.gtmDelegate;
        int iHashCode6 = (((((iHashCode5 + (sprintGTMDelegate == null ? 0 : sprintGTMDelegate.hashCode())) * 31) + this.customActionables.hashCode()) * 31) + this.dataProviders.hashCode()) * 31;
        SprintPlatformUI sprintPlatformUI = this.platformUI;
        int iHashCode7 = (iHashCode6 + (sprintPlatformUI == null ? 0 : sprintPlatformUI.hashCode())) * 31;
        SprintColorDelegate sprintColorDelegate = this.colorDelegate;
        int iHashCode8 = (iHashCode7 + (sprintColorDelegate == null ? 0 : sprintColorDelegate.hashCode())) * 31;
        SprintAssetResolver sprintAssetResolver = this.assetResolver;
        int iHashCode9 = (iHashCode8 + (sprintAssetResolver == null ? 0 : sprintAssetResolver.hashCode())) * 31;
        SprintSafeAreaDelegate sprintSafeAreaDelegate = this.safeAreaDelegate;
        int iHashCode10 = (iHashCode9 + (sprintSafeAreaDelegate == null ? 0 : sprintSafeAreaDelegate.hashCode())) * 31;
        SprintFontDelegate sprintFontDelegate = this.fontDelegate;
        int iHashCode11 = (iHashCode10 + (sprintFontDelegate == null ? 0 : sprintFontDelegate.hashCode())) * 31;
        SprintFontFamilyDelegate sprintFontFamilyDelegate = this.fontFamilyDelegate;
        int iHashCode12 = (iHashCode11 + (sprintFontFamilyDelegate == null ? 0 : sprintFontFamilyDelegate.hashCode())) * 31;
        SprintLocalizationDelegate sprintLocalizationDelegate = this.localizationDelegate;
        int iHashCode13 = (iHashCode12 + (sprintLocalizationDelegate == null ? 0 : sprintLocalizationDelegate.hashCode())) * 31;
        String str = this.defaultPageBackground;
        int iHashCode14 = (((((iHashCode13 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isDebugBuild)) * 31) + Boolean.hashCode(this.pressFeedbackEnabledByDefault)) * 31;
        SprintPresentationHooks sprintPresentationHooks = this.presentationHooks;
        int iHashCode15 = (((((((((((iHashCode14 + (sprintPresentationHooks == null ? 0 : sprintPresentationHooks.hashCode())) * 31) + Boolean.hashCode(this.enableLogging)) * 31) + Long.hashCode(this.defaultTimeout)) * 31) + Long.hashCode(this.cacheTimeout)) * 31) + Long.hashCode(this.networkTimeout)) * 31) + Integer.hashCode(this.componentCacheSize)) * 31;
        InterceptorChain interceptorChain = this.interceptorChain;
        int iHashCode16 = (iHashCode15 + (interceptorChain == null ? 0 : interceptorChain.hashCode())) * 31;
        ResponseInterceptorChain responseInterceptorChain = this.responseInterceptorChain;
        return ((((iHashCode16 + (responseInterceptorChain != null ? responseInterceptorChain.hashCode() : 0)) * 31) + this.bundles.hashCode()) * 31) + Boolean.hashCode(this.strictBundles);
    }

    public final boolean isDebugBuild() {
        return this.isDebugBuild;
    }

    public String toString() {
        String str = hasCustomNetworkDelegate() ? "custom" : "default";
        String str2 = hasCustomImageDelegate() ? "custom" : "default";
        String str3 = hasCustomCacheDataDelegate() ? "custom" : "PlatformJsonLoaderCacheDelegate";
        SprintAnalyticsDelegate sprintAnalyticsDelegate = this.analyticsDelegate;
        String str4 = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        String str5 = sprintAnalyticsDelegate != null ? "custom" : p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        String str6 = this.customPayloadBuilder != null ? "custom" : p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        String str7 = this.payloadSchemaDelegate != null ? "custom" : p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        String str8 = this.navigationDelegate != null ? "custom" : p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        String str9 = this.gtmDelegate == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : "custom";
        int size = this.customActionables.size();
        String str10 = this.platformUI != null ? CJRConstants.KEY_ACTION_SET : p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        if (this.presentationHooks != null) {
            str4 = CJRConstants.KEY_ACTION_SET;
        }
        return "SprintConfig(networkDelegate=" + str + ", imageDelegate=" + str2 + ", cacheDataDelegate=" + str3 + ", analyticsDelegate=" + str5 + ", customPayloadBuilder=" + str6 + ", payloadSchemaDelegate=" + str7 + ", navigationDelegate=" + str8 + ", gtmDelegate=" + str9 + ", customActionables=" + size + ", platformUI=" + str10 + ", presentationHooks=" + str4 + ", enableLogging=" + this.enableLogging + ", defaultTimeout=" + this.defaultTimeout + ", cacheTimeout=" + this.cacheTimeout + ", networkTimeout=" + this.networkTimeout + ", componentCacheSize=" + this.componentCacheSize + ")";
    }

    public static /* synthetic */ SprintConfig copy$default(SprintConfig sprintConfig, SprintNetworkDelegate sprintNetworkDelegate, SprintImageDelegate sprintImageDelegate, boolean z10, SprintCacheDataDelegate sprintCacheDataDelegate, SprintAnalyticsDelegate sprintAnalyticsDelegate, SprintCustomPayloadBuilder sprintCustomPayloadBuilder, SprintPayloadSchemaDelegate sprintPayloadSchemaDelegate, SprintNavigationDelegate sprintNavigationDelegate, SprintGTMDelegate sprintGTMDelegate, List list, List list2, SprintPlatformUI sprintPlatformUI, SprintColorDelegate sprintColorDelegate, SprintSafeAreaDelegate sprintSafeAreaDelegate, SprintFontDelegate sprintFontDelegate, SprintFontFamilyDelegate sprintFontFamilyDelegate, SprintLocalizationDelegate sprintLocalizationDelegate, String str, boolean z11, boolean z12, SprintPresentationHooks sprintPresentationHooks, boolean z13, long j10, long j11, long j12, int i10, InterceptorChain interceptorChain, ResponseInterceptorChain responseInterceptorChain, Map map, int i11, Object obj) {
        Map map2;
        ResponseInterceptorChain responseInterceptorChain2;
        SprintNetworkDelegate sprintNetworkDelegate2 = (i11 & 1) != 0 ? sprintConfig.networkDelegate : sprintNetworkDelegate;
        SprintImageDelegate sprintImageDelegate2 = (i11 & 2) != 0 ? sprintConfig.imageDelegate : sprintImageDelegate;
        boolean z14 = (i11 & 4) != 0 ? sprintConfig.imageDelegateUserProvided : z10;
        SprintCacheDataDelegate sprintCacheDataDelegate2 = (i11 & 8) != 0 ? sprintConfig.cacheDataDelegate : sprintCacheDataDelegate;
        SprintAnalyticsDelegate sprintAnalyticsDelegate2 = (i11 & 16) != 0 ? sprintConfig.analyticsDelegate : sprintAnalyticsDelegate;
        SprintCustomPayloadBuilder sprintCustomPayloadBuilder2 = (i11 & 32) != 0 ? sprintConfig.customPayloadBuilder : sprintCustomPayloadBuilder;
        SprintPayloadSchemaDelegate sprintPayloadSchemaDelegate2 = (i11 & 64) != 0 ? sprintConfig.payloadSchemaDelegate : sprintPayloadSchemaDelegate;
        SprintNavigationDelegate sprintNavigationDelegate2 = (i11 & 128) != 0 ? sprintConfig.navigationDelegate : sprintNavigationDelegate;
        SprintGTMDelegate sprintGTMDelegate2 = (i11 & 256) != 0 ? sprintConfig.gtmDelegate : sprintGTMDelegate;
        List list3 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? sprintConfig.customActionables : list;
        List list4 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? sprintConfig.dataProviders : list2;
        SprintPlatformUI sprintPlatformUI2 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? sprintConfig.platformUI : sprintPlatformUI;
        SprintColorDelegate sprintColorDelegate2 = (i11 & 4096) != 0 ? sprintConfig.colorDelegate : sprintColorDelegate;
        SprintSafeAreaDelegate sprintSafeAreaDelegate2 = (i11 & 8192) != 0 ? sprintConfig.safeAreaDelegate : sprintSafeAreaDelegate;
        SprintNetworkDelegate sprintNetworkDelegate3 = sprintNetworkDelegate2;
        SprintFontDelegate sprintFontDelegate2 = (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? sprintConfig.fontDelegate : sprintFontDelegate;
        SprintFontFamilyDelegate sprintFontFamilyDelegate2 = (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? sprintConfig.fontFamilyDelegate : sprintFontFamilyDelegate;
        SprintLocalizationDelegate sprintLocalizationDelegate2 = (i11 & 65536) != 0 ? sprintConfig.localizationDelegate : sprintLocalizationDelegate;
        String str2 = (i11 & 131072) != 0 ? sprintConfig.defaultPageBackground : str;
        boolean z15 = (i11 & 262144) != 0 ? sprintConfig.isDebugBuild : z11;
        boolean z16 = (i11 & 524288) != 0 ? sprintConfig.pressFeedbackEnabledByDefault : z12;
        SprintPresentationHooks sprintPresentationHooks2 = (i11 & 1048576) != 0 ? sprintConfig.presentationHooks : sprintPresentationHooks;
        boolean z17 = (i11 & 2097152) != 0 ? sprintConfig.enableLogging : z13;
        SprintFontDelegate sprintFontDelegate3 = sprintFontDelegate2;
        long j13 = (i11 & 4194304) != 0 ? sprintConfig.defaultTimeout : j10;
        long j14 = (i11 & 8388608) != 0 ? sprintConfig.cacheTimeout : j11;
        long j15 = (i11 & 16777216) != 0 ? sprintConfig.networkTimeout : j12;
        int i12 = (i11 & 33554432) != 0 ? sprintConfig.componentCacheSize : i10;
        InterceptorChain interceptorChain2 = (i11 & 67108864) != 0 ? sprintConfig.interceptorChain : interceptorChain;
        int i13 = i12;
        ResponseInterceptorChain responseInterceptorChain3 = (i11 & 134217728) != 0 ? sprintConfig.responseInterceptorChain : responseInterceptorChain;
        if ((i11 & 268435456) != 0) {
            responseInterceptorChain2 = responseInterceptorChain3;
            map2 = sprintConfig.bundles;
        } else {
            map2 = map;
            responseInterceptorChain2 = responseInterceptorChain3;
        }
        return sprintConfig.copy(sprintNetworkDelegate3, sprintImageDelegate2, z14, sprintCacheDataDelegate2, sprintAnalyticsDelegate2, sprintCustomPayloadBuilder2, sprintPayloadSchemaDelegate2, sprintNavigationDelegate2, sprintGTMDelegate2, list3, list4, sprintPlatformUI2, sprintColorDelegate2, sprintSafeAreaDelegate2, sprintFontDelegate3, sprintFontFamilyDelegate2, sprintLocalizationDelegate2, str2, z15, z16, sprintPresentationHooks2, z17, j13, j14, j15, i13, interceptorChain2, responseInterceptorChain2, map2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
    public final /* synthetic */ SprintConfig copy(SprintNetworkDelegate networkDelegate, SprintImageDelegate imageDelegate, boolean imageDelegateUserProvided, SprintCacheDataDelegate cacheDataDelegate, SprintAnalyticsDelegate analyticsDelegate, SprintCustomPayloadBuilder customPayloadBuilder, SprintPayloadSchemaDelegate payloadSchemaDelegate, SprintNavigationDelegate navigationDelegate, SprintGTMDelegate gtmDelegate, List customActionables, List dataProviders, SprintPlatformUI platformUI, SprintColorDelegate colorDelegate, SprintSafeAreaDelegate safeAreaDelegate, SprintFontDelegate fontDelegate, SprintFontFamilyDelegate fontFamilyDelegate, SprintLocalizationDelegate localizationDelegate, String defaultPageBackground, boolean isDebugBuild, boolean pressFeedbackEnabledByDefault, SprintPresentationHooks presentationHooks, boolean enableLogging, long defaultTimeout, long cacheTimeout, long networkTimeout, int componentCacheSize, InterceptorChain interceptorChain, ResponseInterceptorChain responseInterceptorChain, Map bundles) {
        Intrinsics.checkNotNullParameter(networkDelegate, "networkDelegate");
        Intrinsics.checkNotNullParameter(imageDelegate, "imageDelegate");
        Intrinsics.checkNotNullParameter(cacheDataDelegate, "cacheDataDelegate");
        Intrinsics.checkNotNullParameter(customActionables, "customActionables");
        Intrinsics.checkNotNullParameter(dataProviders, "dataProviders");
        Intrinsics.checkNotNullParameter(bundles, "bundles");
        return copy$default(this, networkDelegate, imageDelegate, imageDelegateUserProvided, cacheDataDelegate, analyticsDelegate, customPayloadBuilder, payloadSchemaDelegate, navigationDelegate, gtmDelegate, customActionables, dataProviders, platformUI, colorDelegate, null, safeAreaDelegate, fontDelegate, fontFamilyDelegate, localizationDelegate, defaultPageBackground, isDebugBuild, pressFeedbackEnabledByDefault, presentationHooks, enableLogging, defaultTimeout, cacheTimeout, networkTimeout, componentCacheSize, interceptorChain, responseInterceptorChain, bundles, false, 1073750016, null);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
    public final /* synthetic */ SprintConfig copy(SprintNetworkDelegate networkDelegate, SprintImageDelegate imageDelegate, boolean imageDelegateUserProvided, SprintCacheDataDelegate cacheDataDelegate, SprintAnalyticsDelegate analyticsDelegate, SprintCustomPayloadBuilder customPayloadBuilder, SprintPayloadSchemaDelegate payloadSchemaDelegate, SprintNavigationDelegate navigationDelegate, SprintGTMDelegate gtmDelegate, List customActionables, List dataProviders, SprintPlatformUI platformUI, SprintColorDelegate colorDelegate, SprintSafeAreaDelegate safeAreaDelegate, SprintFontDelegate fontDelegate, SprintLocalizationDelegate localizationDelegate, String defaultPageBackground, boolean isDebugBuild, boolean pressFeedbackEnabledByDefault, SprintPresentationHooks presentationHooks, boolean enableLogging, long defaultTimeout, long cacheTimeout, long networkTimeout, int componentCacheSize, InterceptorChain interceptorChain, ResponseInterceptorChain responseInterceptorChain, Map bundles) {
        Intrinsics.checkNotNullParameter(networkDelegate, "networkDelegate");
        Intrinsics.checkNotNullParameter(imageDelegate, "imageDelegate");
        Intrinsics.checkNotNullParameter(cacheDataDelegate, "cacheDataDelegate");
        Intrinsics.checkNotNullParameter(customActionables, "customActionables");
        Intrinsics.checkNotNullParameter(dataProviders, "dataProviders");
        Intrinsics.checkNotNullParameter(bundles, "bundles");
        return copy$default(this, networkDelegate, imageDelegate, imageDelegateUserProvided, cacheDataDelegate, analyticsDelegate, customPayloadBuilder, payloadSchemaDelegate, navigationDelegate, gtmDelegate, customActionables, dataProviders, platformUI, colorDelegate, null, safeAreaDelegate, fontDelegate, null, localizationDelegate, defaultPageBackground, isDebugBuild, pressFeedbackEnabledByDefault, presentationHooks, enableLogging, defaultTimeout, cacheTimeout, networkTimeout, componentCacheSize, interceptorChain, responseInterceptorChain, bundles, false, 1073815552, null);
    }

    public static /* synthetic */ SprintConfig copy$default(SprintConfig sprintConfig, SprintNetworkDelegate sprintNetworkDelegate, SprintImageDelegate sprintImageDelegate, boolean z10, SprintCacheDataDelegate sprintCacheDataDelegate, SprintAnalyticsDelegate sprintAnalyticsDelegate, SprintCustomPayloadBuilder sprintCustomPayloadBuilder, SprintPayloadSchemaDelegate sprintPayloadSchemaDelegate, SprintNavigationDelegate sprintNavigationDelegate, SprintGTMDelegate sprintGTMDelegate, List list, List list2, SprintPlatformUI sprintPlatformUI, SprintColorDelegate sprintColorDelegate, SprintSafeAreaDelegate sprintSafeAreaDelegate, SprintFontDelegate sprintFontDelegate, SprintLocalizationDelegate sprintLocalizationDelegate, String str, boolean z11, boolean z12, SprintPresentationHooks sprintPresentationHooks, boolean z13, long j10, long j11, long j12, int i10, InterceptorChain interceptorChain, ResponseInterceptorChain responseInterceptorChain, Map map, int i11, Object obj) {
        Map map2;
        ResponseInterceptorChain responseInterceptorChain2;
        SprintNetworkDelegate sprintNetworkDelegate2 = (i11 & 1) != 0 ? sprintConfig.networkDelegate : sprintNetworkDelegate;
        SprintImageDelegate sprintImageDelegate2 = (i11 & 2) != 0 ? sprintConfig.imageDelegate : sprintImageDelegate;
        boolean z14 = (i11 & 4) != 0 ? sprintConfig.imageDelegateUserProvided : z10;
        SprintCacheDataDelegate sprintCacheDataDelegate2 = (i11 & 8) != 0 ? sprintConfig.cacheDataDelegate : sprintCacheDataDelegate;
        SprintAnalyticsDelegate sprintAnalyticsDelegate2 = (i11 & 16) != 0 ? sprintConfig.analyticsDelegate : sprintAnalyticsDelegate;
        SprintCustomPayloadBuilder sprintCustomPayloadBuilder2 = (i11 & 32) != 0 ? sprintConfig.customPayloadBuilder : sprintCustomPayloadBuilder;
        SprintPayloadSchemaDelegate sprintPayloadSchemaDelegate2 = (i11 & 64) != 0 ? sprintConfig.payloadSchemaDelegate : sprintPayloadSchemaDelegate;
        SprintNavigationDelegate sprintNavigationDelegate2 = (i11 & 128) != 0 ? sprintConfig.navigationDelegate : sprintNavigationDelegate;
        SprintGTMDelegate sprintGTMDelegate2 = (i11 & 256) != 0 ? sprintConfig.gtmDelegate : sprintGTMDelegate;
        List list3 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? sprintConfig.customActionables : list;
        List list4 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? sprintConfig.dataProviders : list2;
        SprintPlatformUI sprintPlatformUI2 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? sprintConfig.platformUI : sprintPlatformUI;
        SprintColorDelegate sprintColorDelegate2 = (i11 & 4096) != 0 ? sprintConfig.colorDelegate : sprintColorDelegate;
        SprintSafeAreaDelegate sprintSafeAreaDelegate2 = (i11 & 8192) != 0 ? sprintConfig.safeAreaDelegate : sprintSafeAreaDelegate;
        SprintNetworkDelegate sprintNetworkDelegate3 = sprintNetworkDelegate2;
        SprintFontDelegate sprintFontDelegate2 = (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? sprintConfig.fontDelegate : sprintFontDelegate;
        SprintLocalizationDelegate sprintLocalizationDelegate2 = (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? sprintConfig.localizationDelegate : sprintLocalizationDelegate;
        String str2 = (i11 & 65536) != 0 ? sprintConfig.defaultPageBackground : str;
        boolean z15 = (i11 & 131072) != 0 ? sprintConfig.isDebugBuild : z11;
        boolean z16 = (i11 & 262144) != 0 ? sprintConfig.pressFeedbackEnabledByDefault : z12;
        SprintPresentationHooks sprintPresentationHooks2 = (i11 & 524288) != 0 ? sprintConfig.presentationHooks : sprintPresentationHooks;
        boolean z17 = (i11 & 1048576) != 0 ? sprintConfig.enableLogging : z13;
        SprintFontDelegate sprintFontDelegate3 = sprintFontDelegate2;
        long j13 = (i11 & 2097152) != 0 ? sprintConfig.defaultTimeout : j10;
        long j14 = (i11 & 4194304) != 0 ? sprintConfig.cacheTimeout : j11;
        long j15 = (i11 & 8388608) != 0 ? sprintConfig.networkTimeout : j12;
        int i12 = (i11 & 16777216) != 0 ? sprintConfig.componentCacheSize : i10;
        InterceptorChain interceptorChain2 = (i11 & 33554432) != 0 ? sprintConfig.interceptorChain : interceptorChain;
        int i13 = i12;
        ResponseInterceptorChain responseInterceptorChain3 = (i11 & 67108864) != 0 ? sprintConfig.responseInterceptorChain : responseInterceptorChain;
        if ((i11 & 134217728) != 0) {
            responseInterceptorChain2 = responseInterceptorChain3;
            map2 = sprintConfig.bundles;
        } else {
            map2 = map;
            responseInterceptorChain2 = responseInterceptorChain3;
        }
        return sprintConfig.copy(sprintNetworkDelegate3, sprintImageDelegate2, z14, sprintCacheDataDelegate2, sprintAnalyticsDelegate2, sprintCustomPayloadBuilder2, sprintPayloadSchemaDelegate2, sprintNavigationDelegate2, sprintGTMDelegate2, list3, list4, sprintPlatformUI2, sprintColorDelegate2, sprintSafeAreaDelegate2, sprintFontDelegate3, sprintLocalizationDelegate2, str2, z15, z16, sprintPresentationHooks2, z17, j13, j14, j15, i13, interceptorChain2, responseInterceptorChain2, map2);
    }

    public /* synthetic */ SprintConfig(SprintNetworkDelegate sprintNetworkDelegate, SprintImageDelegate sprintImageDelegate, boolean z10, SprintCacheDataDelegate sprintCacheDataDelegate, SprintAnalyticsDelegate sprintAnalyticsDelegate, SprintCustomPayloadBuilder sprintCustomPayloadBuilder, SprintPayloadSchemaDelegate sprintPayloadSchemaDelegate, SprintNavigationDelegate sprintNavigationDelegate, SprintGTMDelegate sprintGTMDelegate, List list, List list2, SprintPlatformUI sprintPlatformUI, SprintColorDelegate sprintColorDelegate, SprintAssetResolver sprintAssetResolver, SprintSafeAreaDelegate sprintSafeAreaDelegate, SprintFontDelegate sprintFontDelegate, SprintFontFamilyDelegate sprintFontFamilyDelegate, SprintLocalizationDelegate sprintLocalizationDelegate, String str, boolean z11, boolean z12, SprintPresentationHooks sprintPresentationHooks, boolean z13, long j10, long j11, long j12, int i10, InterceptorChain interceptorChain, ResponseInterceptorChain responseInterceptorChain, Map map, boolean z14, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(sprintNetworkDelegate, sprintImageDelegate, z10, sprintCacheDataDelegate, (i11 & 16) != 0 ? null : sprintAnalyticsDelegate, (i11 & 32) != 0 ? null : sprintCustomPayloadBuilder, (i11 & 64) != 0 ? null : sprintPayloadSchemaDelegate, (i11 & 128) != 0 ? null : sprintNavigationDelegate, (i11 & 256) != 0 ? null : sprintGTMDelegate, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? CollectionsKt.emptyList() : list, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? CollectionsKt.emptyList() : list2, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : sprintPlatformUI, (i11 & 4096) != 0 ? null : sprintColorDelegate, (i11 & 8192) != 0 ? null : sprintAssetResolver, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : sprintSafeAreaDelegate, (32768 & i11) != 0 ? null : sprintFontDelegate, (65536 & i11) != 0 ? null : sprintFontFamilyDelegate, (131072 & i11) != 0 ? null : sprintLocalizationDelegate, (262144 & i11) != 0 ? null : str, (524288 & i11) != 0 ? false : z11, (1048576 & i11) != 0 ? true : z12, (2097152 & i11) != 0 ? null : sprintPresentationHooks, z13, j10, j11, j12, i10, interceptorChain, (268435456 & i11) != 0 ? null : responseInterceptorChain, (536870912 & i11) != 0 ? MapsKt.emptyMap() : map, (i11 & 1073741824) != 0 ? false : z14);
    }
}
