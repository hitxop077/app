package com.paytm.network.cronet;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CustomDnsResolver;
import com.paytm.network.NetworkModuleProvider;
import com.paytm.network.listener.CronetResponseListener;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponseData;
import com.paytm.network.utils.CJRCommonNetworkUtils;
import com.paytm.network.utils.CommonUtils;
import com.paytm.network.utils.CronetUtils;
import com.paytm.network.utils.NetworkModule;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.chromium.net.CronetException;
import org.chromium.net.NetworkException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 F2\u00020\u0001:\u0001FBo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012&\b\u0002\u0010\u0010\u001a \u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010!\u001a\u00020\"H\u0000¢\u0006\u0002\b#J&\u0010$\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010\u0012H\u0016J\u001c\u0010*\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J&\u0010+\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u001c\u0010.\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J&\u0010/\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u00100\u001a\u0004\u0018\u000101H\u0016J\u001c\u00102\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u00100\u001a\u0004\u0018\u000101H\u0002J>\u00103\u001a\u00020\"2\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\u00122\b\u00106\u001a\u0004\u0018\u00010\u00122\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010(2\b\u0010:\u001a\u0004\u0018\u000101H\u0002J'\u0010;\u001a\u00020\"2\u0006\u00105\u001a\u00020\u00122\u0006\u0010<\u001a\u00020\u00142\b\u00107\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0002\u0010=J\u001c\u0010>\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010?\u001a\u00020\tH\u0002J9\u0010@\u001a\u00020\"2\u0006\u0010A\u001a\u0002082\b\u0010B\u001a\u0004\u0018\u0001082\b\u0010'\u001a\u0004\u0018\u00010(2\u000e\u00100\u001a\n\u0018\u00010Cj\u0004\u0018\u0001`DH\u0002¢\u0006\u0002\u0010ER\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0010\u001a \u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/paytm/network/cronet/CronetRequestCallbacks;", "Lorg/chromium/net/UrlRequest$Callback;", "listener", "Lcom/paytm/network/listener/CronetResponseListener;", "retryPolicy", "Lcom/paytm/network/cronet/CronetRetryPolicy;", "mtype", "Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "isRetryOnTimeoutForIdempotentRequest", "", "cronetMatrices", "Lcom/paytm/network/cronet/CronetMatrices;", "customDnsController", "Lcom/paytm/network/cronet/CustomDnsRetryController;", "customDnsExecutor", "Ljava/util/concurrent/Executor;", "customDnsResolve", "Lkotlin/Function3;", "", "", "", "Lcom/paytm/network/CustomDnsResolver$ResolveResult;", "<init>", "(Lcom/paytm/network/listener/CronetResponseListener;Lcom/paytm/network/cronet/CronetRetryPolicy;Lcom/paytm/network/CJRCommonNetworkCall$MethodType;ZLcom/paytm/network/cronet/CronetMatrices;Lcom/paytm/network/cronet/CustomDnsRetryController;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function3;)V", "getListener", "()Lcom/paytm/network/listener/CronetResponseListener;", "getCronetMatrices", "()Lcom/paytm/network/cronet/CronetMatrices;", "startTime", "bytesReceived", "Ljava/io/ByteArrayOutputStream;", "receiveChannel", "Ljava/nio/channels/WritableByteChannel;", "setupReceiverChannel", "", "setupReceiverChannel$networkmodule_release", "onRedirectReceived", "request", "Lorg/chromium/net/UrlRequest;", p497q7.SFMiYa.KEY_SEATS_INFO, "Lorg/chromium/net/UrlResponseInfo;", "newLocationUrl", "onResponseStarted", "onReadCompleted", "byteBuffer", "Ljava/nio/ByteBuffer;", "onSucceeded", "onFailed", "exception", "Lorg/chromium/net/CronetException;", "maybeTriggerCustomDnsFallback", "runCustomDnsFallback", "controller", "host", "demotedSticky", "defaultErr", "", "originalInfo", "originalException", "emitCustomDnsExhaustedHawkeye", "latencyMs", "(Ljava/lang/String;JLjava/lang/Integer;)V", "onCanceled", "retryForTimeout", "handleResponse", "requestStatus", "statusCode", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(ILjava/lang/Integer;Lorg/chromium/net/UrlResponseInfo;Ljava/lang/Exception;)V", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CronetRequestCallbacks extends UrlRequest.Callback {
    private static final String TAG = "CronetRequestCallbacks";
    private ByteArrayOutputStream bytesReceived;
    private final CronetMatrices cronetMatrices;
    private final CustomDnsRetryController customDnsController;
    private final Executor customDnsExecutor;
    private final Function3<String, List<String>, Long, CustomDnsResolver.ResolveResult> customDnsResolve;
    private final boolean isRetryOnTimeoutForIdempotentRequest;
    private final CronetResponseListener listener;
    private final CJRCommonNetworkCall.MethodType mtype;
    private WritableByteChannel receiveChannel;
    private final CronetRetryPolicy retryPolicy;
    private long startTime;

    public /* synthetic */ CronetRequestCallbacks(CronetResponseListener cronetResponseListener, CronetRetryPolicy cronetRetryPolicy, CJRCommonNetworkCall.MethodType methodType, boolean z10, CronetMatrices cronetMatrices, CustomDnsRetryController customDnsRetryController, Executor executor, Function3 function3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cronetResponseListener, cronetRetryPolicy, methodType, z10, cronetMatrices, (i10 & 32) != 0 ? null : customDnsRetryController, (i10 & 64) != 0 ? PaytmCronet.INSTANCE.getCustomDnsFallbackExecutor().getValue() : executor, (i10 & 128) != 0 ? new Function3() { // from class: com.paytm.network.cronet.RFQ3AA8
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CronetRequestCallbacks._init_$lambda$0((String) obj, (List) obj2, ((Long) obj3).longValue());
            }
        } : function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CustomDnsResolver.ResolveResult _init_$lambda$0(String host, List resolvers, long j10) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(resolvers, "resolvers");
        return CustomDnsResolver.resolveViaCustomDns$default(host, resolvers, j10, null, 8, null);
    }

    private final void emitCustomDnsExhaustedHawkeye(String host, long latencyMs, Integer defaultErr) {
        NetworkModuleProvider provider = NetworkModule.getProvider();
        if (provider != null) {
            NetworkModuleProvider.DefaultImpls.logHawkEyeEvent$default(provider, host, null, null, "none", "customDns:stack=cronet;sticky=false;attemptIdx=-1;latencyMs=" + latencyMs + ";defaultErr=" + (defaultErr == null ? Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER : defaultErr), null, null, null, null, "exhausted", null, null, 3558, null);
        }
    }

    private final void handleResponse(int requestStatus, Integer statusCode, UrlResponseInfo info, Exception exception) {
        byte[] bArr;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.startTime;
        Map<String, List<String>> allHeaders = info != null ? info.getAllHeaders() : null;
        if (info != null) {
            ByteArrayOutputStream byteArrayOutputStream = this.bytesReceived;
            byte[] byteArray = byteArrayOutputStream != null ? byteArrayOutputStream.toByteArray() : null;
            if (byteArray != null) {
                new String(byteArray, Charsets.UTF_8);
            }
            bArr = byteArray;
        } else {
            bArr = null;
        }
        boolean zIsRequestSent = (NetworkModule.isIsRequestPersistence() && CJRCommonNetworkUtils.isNonIdempotentMethodType(this.mtype) && this.cronetMatrices.getWasRequestSentEverTrue()) ? true : this.cronetMatrices.isRequestSent();
        if (this.cronetMatrices.getRetryNumber() != 0) {
            int retryNumber = this.cronetMatrices.getRetryNumber();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("RETRY_");
            sb2.append(retryNumber);
        }
        CJRCommonNetworkUtils.isNonIdempotentMethodType(this.mtype);
        if (info == null || info.getUrl() == null) {
            this.cronetMatrices.getUrl();
        }
        this.mtype.name();
        this.cronetMatrices.isRequestSent();
        this.cronetMatrices.getWasRequestSentEverTrue();
        StringsKt.trimIndent("\n            {\n              \"url\":\"" + (info != null ? info.getUrl() : null) + "\",\n              \"statusCode\": \"" + (info != null ? Integer.valueOf(info.getHttpStatusCode()) : null) + "\",\n              \"protocol\": \"" + (info != null ? info.getNegotiatedProtocol() : null) + "\",\n              \"time\": \"" + jCurrentTimeMillis + "\",\n              \"headers\": \"" + (info != null ? info.getAllHeaders() : null) + "\",\n              \"wasCached\": \"" + (info != null ? Boolean.valueOf(info.wasCached()) : null) + "\",\n              \"isRequestSent\": \"" + zIsRequestSent + "\"\n            }\n            ");
        CronetUtils cronetUtils = CronetUtils.INSTANCE;
        this.listener.parseResponse(new NetworkResponseData(requestStatus, statusCode, bArr, false, jCurrentTimeMillis, cronetUtils.getNetworkHeaderAsList(allHeaders), cronetUtils.generateHeadersAsKeyValueMap(allHeaders), exception, info != null ? info.getNegotiatedProtocol() : null, false, info != null ? info.wasCached() : false, zIsRequestSent));
        WritableByteChannel writableByteChannel = this.receiveChannel;
        if (writableByteChannel != null) {
            CommonUtils.INSTANCE.closeWithoutEror(writableByteChannel);
        }
        ByteArrayOutputStream byteArrayOutputStream2 = this.bytesReceived;
        if (byteArrayOutputStream2 != null) {
            CommonUtils.INSTANCE.closeWithoutEror(byteArrayOutputStream2);
        }
    }

    private final boolean maybeTriggerCustomDnsFallback(final UrlResponseInfo info, final CronetException exception) {
        final CustomDnsRetryController customDnsRetryController = this.customDnsController;
        if (customDnsRetryController == null || !customDnsRetryController.isCustomDnsEligible() || !NetworkModule.isCustomResolver() || customDnsRetryController.getCustomDnsRetryDone()) {
            return false;
        }
        NetworkException networkException = exception instanceof NetworkException ? (NetworkException) exception : null;
        if (networkException == null || networkException.getErrorCode() != 1) {
            return false;
        }
        final String customDnsHost = customDnsRetryController.getCustomDnsHost();
        if (StringsKt.isBlank(customDnsHost)) {
            return false;
        }
        customDnsRetryController.setCustomDnsRetryDone(true);
        final int errorCode = networkException.getErrorCode();
        final String activeCustomDnsResolver = customDnsRetryController.getActiveCustomDnsWasSticky() ? customDnsRetryController.getActiveCustomDnsResolver() : customDnsRetryController.getDemotedStickyResolver();
        this.cronetMatrices.getUrl();
        NetworkModule.isCustomResolver();
        List<String> fallbackResolvers = NetworkModule.getFallbackResolvers();
        NetworkModule.getCustomResolverTimeoutMs();
        NetworkModule.getCustomResolverInitialDelayMs();
        NetworkModule.getCustomResolverBackoffDelayMs();
        Objects.toString(fallbackResolvers);
        this.customDnsExecutor.execute(new Runnable() { // from class: com.paytm.network.cronet.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.runCustomDnsFallback(customDnsRetryController, customDnsHost, activeCustomDnsResolver, errorCode, info, exception);
            }
        });
        return true;
    }

    private final boolean retryForTimeout() {
        return this.isRetryOnTimeoutForIdempotentRequest && CJRCommonNetworkUtils.isNonIdempotentRequest(this.mtype.value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x0111  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.paytm.network.cronet.CronetRequestCallbacks] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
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
    public final void runCustomDnsFallback(CustomDnsRetryController controller, String host, String demotedSticky, int defaultErr, UrlResponseInfo originalInfo, CronetException originalException) {
        ?? r10;
        final List<String> list;
        final CronetRequestCallbacks cronetRequestCallbacks;
        final String str;
        CustomDnsResolver.ResolveResult resolveResultInvoke;
        if (demotedSticky != null) {
            try {
                CustomDnsResolver.removeStickyResolver(host);
            } catch (Throwable unused) {
                r10 = this;
                r10.handleResponse(1, originalInfo != null ? Integer.valueOf(originalInfo.getHttpStatusCode()) : null, originalInfo, originalException);
            }
        }
        List<String> fallbackResolvers = NetworkModule.getFallbackResolvers();
        Intrinsics.checkNotNullExpressionValue(fallbackResolvers, "getFallbackResolvers(...)");
        if (demotedSticky != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = fallbackResolvers.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (!Intrinsics.areEqual((String) next, demotedSticky)) {
                    arrayList.add(next);
                }
            }
            list = arrayList;
            r10 = it2;
        } else {
            list = fallbackResolvers;
            r10 = fallbackResolvers;
        }
        final long customResolverTimeoutMs = NetworkModule.getCustomResolverTimeoutMs();
        try {
            if (demotedSticky == null) {
                cronetRequestCallbacks = this;
                str = host;
                resolveResultInvoke = CustomDnsResolver.resolveSingleFlight(str, list, customResolverTimeoutMs, new Function0() { // from class: com.paytm.network.cronet.AAnYcst
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CronetRequestCallbacks.runCustomDnsFallback$lambda$3(this.njNibPNp, str, list, customResolverTimeoutMs);
                    }
                });
            } else {
                cronetRequestCallbacks = this;
                str = host;
                resolveResultInvoke = cronetRequestCallbacks.customDnsResolve.invoke(str, list, Long.valueOf(customResolverTimeoutMs));
            }
            String winningResolver = resolveResultInvoke.getWinningResolver();
            if (!resolveResultInvoke.getSucceeded() || winningResolver == null) {
                cronetRequestCallbacks.cronetMatrices.setCustomDnsUsed(true);
                cronetRequestCallbacks.cronetMatrices.setCustomDnsLatencyMs(resolveResultInvoke.getLatencyMs());
                cronetRequestCallbacks.cronetMatrices.getUrl();
                resolveResultInvoke.getLatencyMs();
                Objects.toString(list);
                cronetRequestCallbacks.emitCustomDnsExhaustedHawkeye(str, resolveResultInvoke.getLatencyMs(), Integer.valueOf(defaultErr));
                cronetRequestCallbacks.handleResponse(1, originalInfo != null ? Integer.valueOf(originalInfo.getHttpStatusCode()) : null, originalInfo, originalException);
                return;
            }
            CustomDnsResolver.setStickyResolver(str, winningResolver);
            cronetRequestCallbacks.cronetMatrices.getUrl();
            resolveResultInvoke.getAttemptIndex();
            resolveResultInvoke.getLatencyMs();
            List<InetAddress> addresses = resolveResultInvoke.getAddresses();
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = addresses.iterator();
            while (it3.hasNext()) {
                String hostAddress = ((InetAddress) it3.next()).getHostAddress();
                if (hostAddress != null) {
                    arrayList2.add(hostAddress);
                }
            }
            arrayList2.toString();
            List<InetAddress> addresses2 = resolveResultInvoke.getAddresses();
            ArrayList arrayList3 = new ArrayList();
            Iterator it4 = addresses2.iterator();
            while (it4.hasNext()) {
                String hostAddress2 = ((InetAddress) it4.next()).getHostAddress();
                if (hostAddress2 != null) {
                    arrayList3.add(hostAddress2);
                }
            }
            controller.retryThroughCustomDns(new CustomDnsRetryInfo(winningResolver, arrayList3, resolveResultInvoke.getAttemptIndex(), false, resolveResultInvoke.getLatencyMs()));
        } catch (Throwable unused2) {
            r10.handleResponse(1, originalInfo != null ? Integer.valueOf(originalInfo.getHttpStatusCode()) : null, originalInfo, originalException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CustomDnsResolver.ResolveResult runCustomDnsFallback$lambda$3(CronetRequestCallbacks cronetRequestCallbacks, String str, List list, long j10) {
        return cronetRequestCallbacks.customDnsResolve.invoke(str, list, Long.valueOf(j10));
    }

    public final CronetMatrices getCronetMatrices() {
        return this.cronetMatrices;
    }

    public final CronetResponseListener getListener() {
        return this.listener;
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onCanceled(UrlRequest request, UrlResponseInfo info) {
        super.onCanceled(request, info);
        CronetRetryPolicy cronetRetryPolicy = this.retryPolicy;
        if (cronetRetryPolicy != null) {
            cronetRetryPolicy.cancelTimer();
        }
        CronetRetryPolicy cronetRetryPolicy2 = this.retryPolicy;
        if (cronetRetryPolicy2 == null || !cronetRetryPolicy2.getRequestFailureDueToTimeout()) {
            return;
        }
        NetworkCustomError.ErrorType errorType = NetworkCustomError.ErrorType.TimeOutError;
        CronetRetryPolicy.TimeoutType timeoutReason = this.retryPolicy.getTimeoutReason();
        handleResponse(1, -1, info, new NetworkCustomError(errorType, timeoutReason != null ? timeoutReason.getMsg() : null, CommonUtils.INSTANCE.isIdempotentMethod(this.mtype.name()) || retryForTimeout()));
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onFailed(UrlRequest request, UrlResponseInfo info, CronetException exception) {
        CronetRetryPolicy cronetRetryPolicy = this.retryPolicy;
        if (cronetRetryPolicy != null) {
            cronetRetryPolicy.cancelTimer();
        }
        if (maybeTriggerCustomDnsFallback(info, exception)) {
            return;
        }
        handleResponse(1, info != null ? Integer.valueOf(info.getHttpStatusCode()) : null, info, exception);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onReadCompleted(UrlRequest request, UrlResponseInfo info, ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        try {
            WritableByteChannel writableByteChannel = this.receiveChannel;
            if (writableByteChannel != null) {
                writableByteChannel.write(byteBuffer);
            }
        } catch (IOException unused) {
        }
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        if (request != null) {
            request.read(byteBuffer);
        }
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onRedirectReceived(UrlRequest request, UrlResponseInfo info, String newLocationUrl) {
        String url;
        int httpStatusCode = info != null ? info.getHttpStatusCode() : -1;
        if (info == null || (url = info.getUrl()) == null) {
            url = this.cronetMatrices.getUrl();
        }
        this.cronetMatrices.getRedirectTrail().record(httpStatusCode, url);
        this.cronetMatrices.getRedirectTrail().setLastTarget(newLocationUrl);
        if (request != null) {
            request.followRedirect();
        }
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onResponseStarted(UrlRequest request, UrlResponseInfo info) {
        CronetRetryPolicy cronetRetryPolicy = this.retryPolicy;
        if (cronetRetryPolicy != null) {
            cronetRetryPolicy.startReadTimer();
        }
        if (this.cronetMatrices.getRetryNumber() != 0) {
            int retryNumber = this.cronetMatrices.getRetryNumber();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("RETRY_");
            sb2.append(retryNumber);
        }
        this.cronetMatrices.getWasRequestSentEverTrue();
        this.cronetMatrices.setRequestSent(true);
        if (NetworkModule.isIsRequestPersistence() && CJRCommonNetworkUtils.isNonIdempotentMethodType(this.mtype)) {
            this.cronetMatrices.setWasRequestSentEverTrue(true);
        }
        if (info == null || info.getUrl() == null) {
            this.cronetMatrices.getUrl();
        }
        this.mtype.name();
        this.cronetMatrices.isRequestSent();
        this.cronetMatrices.getWasRequestSentEverTrue();
        CJRCommonNetworkUtils.isNonIdempotentMethodType(this.mtype);
        if (request != null) {
            request.read(ByteBuffer.allocateDirect(10240));
        }
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onSucceeded(UrlRequest request, UrlResponseInfo info) {
        CronetRetryPolicy cronetRetryPolicy = this.retryPolicy;
        if (cronetRetryPolicy != null) {
            cronetRetryPolicy.cancelTimer();
        }
        handleResponse(0, info != null ? Integer.valueOf(info.getHttpStatusCode()) : null, info, null);
    }

    public final void setupReceiverChannel$networkmodule_release() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.bytesReceived = byteArrayOutputStream;
        this.receiveChannel = Channels.newChannel(byteArrayOutputStream);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CronetRequestCallbacks(CronetResponseListener listener, CronetRetryPolicy cronetRetryPolicy, CJRCommonNetworkCall.MethodType mtype, boolean z10, CronetMatrices cronetMatrices, CustomDnsRetryController customDnsRetryController, Executor customDnsExecutor, Function3<? super String, ? super List<String>, ? super Long, CustomDnsResolver.ResolveResult> customDnsResolve) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(mtype, "mtype");
        Intrinsics.checkNotNullParameter(cronetMatrices, "cronetMatrices");
        Intrinsics.checkNotNullParameter(customDnsExecutor, "customDnsExecutor");
        Intrinsics.checkNotNullParameter(customDnsResolve, "customDnsResolve");
        this.listener = listener;
        this.retryPolicy = cronetRetryPolicy;
        this.mtype = mtype;
        this.isRetryOnTimeoutForIdempotentRequest = z10;
        this.cronetMatrices = cronetMatrices;
        this.customDnsController = customDnsRetryController;
        this.customDnsExecutor = customDnsExecutor;
        this.customDnsResolve = customDnsResolve;
        this.startTime = System.currentTimeMillis();
    }
}
