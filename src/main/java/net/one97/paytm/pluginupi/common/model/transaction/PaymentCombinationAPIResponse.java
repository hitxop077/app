package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.JmXmcSi, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\b\n\u0002\bb\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0085\u0005\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u00120\b\u0002\u0010\u0010\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\rj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u0001`\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001e\u0012\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u0015\u0012\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u0015\u0012H\b\u0002\u0010*\u001aB\u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0(j\b\u0012\u0004\u0012\u00020\u000e`)\u0018\u00010\rj \u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0(j\b\u0012\u0004\u0012\u00020\u000e`)\u0018\u0001`\u000f\u0012H\b\u0002\u0010,\u001aB\u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020+0(j\b\u0012\u0004\u0012\u00020+`)\u0018\u00010\rj \u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020+0(j\b\u0012\u0004\u0012\u00020+`)\u0018\u0001`\u000f\u00120\b\u0002\u0010-\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u0001`\u000f\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012(\b\u0002\u00103\u001a\"\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u000201\u0018\u000100j\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u000201\u0018\u0001`2\u00120\b\u0002\u00105\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u00010\rj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u0001`\u000f\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106\u0012\b\b\u0002\u00108\u001a\u00020\u001e\u0012\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u0015¢\u0006\u0004\b;\u0010<J\u0012\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b=\u0010>J\u0012\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b?\u0010@J\u0012\u0010A\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\bA\u0010BJ\u0012\u0010C\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bC\u0010DJ\u0012\u0010E\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\bE\u0010FJ8\u0010G\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\rj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u0001`\u000fHÆ\u0003¢\u0006\u0004\bG\u0010HJ\u0012\u0010I\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\bI\u0010JJ\u0012\u0010K\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\bK\u0010LJ\u0018\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\bM\u0010NJ\u0012\u0010O\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\bO\u0010PJ\u0012\u0010Q\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bQ\u0010RJ\u0012\u0010S\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bS\u0010RJ\u0012\u0010T\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bT\u0010RJ\u0012\u0010U\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bU\u0010RJ\u0012\u0010V\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\bV\u0010WJ\u0012\u0010X\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bX\u0010RJ\u0012\u0010Y\u001a\u0004\u0018\u00010!HÆ\u0003¢\u0006\u0004\bY\u0010ZJ\u0012\u0010[\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\b[\u0010WJ\u0018\u0010\\\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b\\\u0010NJ\u0018\u0010]\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b]\u0010NJP\u0010^\u001aB\u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0(j\b\u0012\u0004\u0012\u00020\u000e`)\u0018\u00010\rj \u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0(j\b\u0012\u0004\u0012\u00020\u000e`)\u0018\u0001`\u000fHÆ\u0003¢\u0006\u0004\b^\u0010HJP\u0010_\u001aB\u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020+0(j\b\u0012\u0004\u0012\u00020+`)\u0018\u00010\rj \u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020+0(j\b\u0012\u0004\u0012\u00020+`)\u0018\u0001`\u000fHÆ\u0003¢\u0006\u0004\b_\u0010HJ8\u0010`\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u0001`\u000fHÆ\u0003¢\u0006\u0004\b`\u0010HJ\u0012\u0010a\u001a\u0004\u0018\u00010.HÆ\u0003¢\u0006\u0004\ba\u0010bJ0\u0010c\u001a\"\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u000201\u0018\u000100j\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u000201\u0018\u0001`2HÆ\u0003¢\u0006\u0004\bc\u0010dJ8\u0010e\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u00010\rj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u0001`\u000fHÆ\u0003¢\u0006\u0004\be\u0010HJ\u0012\u0010f\u001a\u0004\u0018\u000106HÆ\u0003¢\u0006\u0004\bf\u0010gJ\u0010\u0010h\u001a\u00020\u001eHÆ\u0003¢\u0006\u0004\bh\u0010iJ\u0018\u0010j\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\bj\u0010NJ\u008e\u0005\u0010k\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b20\b\u0002\u0010\u0010\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\rj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u0001`\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001e2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u00152\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00152H\b\u0002\u0010*\u001aB\u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0(j\b\u0012\u0004\u0012\u00020\u000e`)\u0018\u00010\rj \u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0(j\b\u0012\u0004\u0012\u00020\u000e`)\u0018\u0001`\u000f2H\b\u0002\u0010,\u001aB\u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020+0(j\b\u0012\u0004\u0012\u00020+`)\u0018\u00010\rj \u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020+0(j\b\u0012\u0004\u0012\u00020+`)\u0018\u0001`\u000f20\b\u0002\u0010-\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u0001`\u000f2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2(\b\u0002\u00103\u001a\"\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u000201\u0018\u000100j\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u000201\u0018\u0001`220\b\u0002\u00105\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u00010\rj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u0001`\u000f2\n\b\u0002\u00107\u001a\u0004\u0018\u0001062\b\b\u0002\u00108\u001a\u00020\u001e2\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u0015HÆ\u0001¢\u0006\u0004\bk\u0010lJ\u0010\u0010m\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\bm\u0010RJ\u0010\u0010o\u001a\u00020nHÖ\u0001¢\u0006\u0004\bo\u0010pJ\u001a\u0010r\u001a\u00020\u001e2\b\u0010q\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\br\u0010sR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010t\u001a\u0004\bu\u0010>\"\u0004\bv\u0010wR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010x\u001a\u0004\by\u0010@\"\u0004\bz\u0010{R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010|\u001a\u0004\b}\u0010B\"\u0004\b~\u0010\u007fR(\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\n\u0010\u0080\u0001\u001a\u0005\b\u0081\u0001\u0010D\"\u0006\b\u0082\u0001\u0010\u0083\u0001R(\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\f\u0010\u0084\u0001\u001a\u0005\b\u0085\u0001\u0010F\"\u0006\b\u0086\u0001\u0010\u0087\u0001RN\u0010\u0010\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\rj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u0001`\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0010\u0010\u0088\u0001\u001a\u0005\b\u0089\u0001\u0010H\"\u0006\b\u008a\u0001\u0010\u008b\u0001R(\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0012\u0010\u008c\u0001\u001a\u0005\b\u008d\u0001\u0010J\"\u0006\b\u008e\u0001\u0010\u008f\u0001R(\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0014\u0010\u0090\u0001\u001a\u0005\b\u0091\u0001\u0010L\"\u0006\b\u0092\u0001\u0010\u0093\u0001R.\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0017\u0010\u0094\u0001\u001a\u0005\b\u0095\u0001\u0010N\"\u0006\b\u0096\u0001\u0010\u0097\u0001R(\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0019\u0010\u0098\u0001\u001a\u0005\b\u0099\u0001\u0010P\"\u0006\b\u009a\u0001\u0010\u009b\u0001R(\u0010\u001a\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001a\u0010\u009c\u0001\u001a\u0005\b\u009d\u0001\u0010R\"\u0006\b\u009e\u0001\u0010\u009f\u0001R(\u0010\u001b\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001b\u0010\u009c\u0001\u001a\u0005\b \u0001\u0010R\"\u0006\b¡\u0001\u0010\u009f\u0001R(\u0010\u001c\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001c\u0010\u009c\u0001\u001a\u0005\b¢\u0001\u0010R\"\u0006\b£\u0001\u0010\u009f\u0001R(\u0010\u001d\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001d\u0010\u009c\u0001\u001a\u0005\b¤\u0001\u0010R\"\u0006\b¥\u0001\u0010\u009f\u0001R'\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u001f\u0010¦\u0001\u001a\u0004\b\u001f\u0010W\"\u0006\b§\u0001\u0010¨\u0001R(\u0010 \u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b \u0010\u009c\u0001\u001a\u0005\b©\u0001\u0010R\"\u0006\bª\u0001\u0010\u009f\u0001R(\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\"\u0010«\u0001\u001a\u0005\b¬\u0001\u0010Z\"\u0006\b\u00ad\u0001\u0010®\u0001R'\u0010#\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b#\u0010¦\u0001\u001a\u0004\b#\u0010W\"\u0006\b¯\u0001\u0010¨\u0001R.\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b%\u0010\u0094\u0001\u001a\u0005\b°\u0001\u0010N\"\u0006\b±\u0001\u0010\u0097\u0001R.\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b'\u0010\u0094\u0001\u001a\u0005\b²\u0001\u0010N\"\u0006\b³\u0001\u0010\u0097\u0001Rf\u0010*\u001aB\u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0(j\b\u0012\u0004\u0012\u00020\u000e`)\u0018\u00010\rj \u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0(j\b\u0012\u0004\u0012\u00020\u000e`)\u0018\u0001`\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b*\u0010\u0088\u0001\u001a\u0005\b´\u0001\u0010H\"\u0006\bµ\u0001\u0010\u008b\u0001Rf\u0010,\u001aB\u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020+0(j\b\u0012\u0004\u0012\u00020+`)\u0018\u00010\rj \u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020+0(j\b\u0012\u0004\u0012\u00020+`)\u0018\u0001`\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b,\u0010\u0088\u0001\u001a\u0005\b¶\u0001\u0010H\"\u0006\b·\u0001\u0010\u008b\u0001RN\u0010-\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u0001`\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b-\u0010\u0088\u0001\u001a\u0005\b¸\u0001\u0010H\"\u0006\b¹\u0001\u0010\u008b\u0001R(\u0010/\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b/\u0010º\u0001\u001a\u0005\b»\u0001\u0010b\"\u0006\b¼\u0001\u0010½\u0001RF\u00103\u001a\"\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u000201\u0018\u000100j\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u000201\u0018\u0001`28\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b3\u0010¾\u0001\u001a\u0005\b¿\u0001\u0010d\"\u0006\bÀ\u0001\u0010Á\u0001RN\u00105\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u00010\rj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u0001`\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b5\u0010\u0088\u0001\u001a\u0005\bÂ\u0001\u0010H\"\u0006\bÃ\u0001\u0010\u008b\u0001R(\u00107\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b7\u0010Ä\u0001\u001a\u0005\bÅ\u0001\u0010g\"\u0006\bÆ\u0001\u0010Ç\u0001R%\u00108\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b8\u0010È\u0001\u001a\u0004\b8\u0010i\"\u0006\bÉ\u0001\u0010Ê\u0001R.\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b:\u0010\u0094\u0001\u001a\u0005\bË\u0001\u0010N\"\u0006\bÌ\u0001\u0010\u0097\u0001R)\u0010Î\u0001\u001a\u00020\u001e2\u0007\u0010Í\u0001\u001a\u00020\u001e8F@BX\u0086\u000e¢\u0006\u000f\u001a\u0005\bÎ\u0001\u0010i\"\u0006\bÏ\u0001\u0010Ê\u0001¨\u0006Ð\u0001"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "Lnet/one97/paytm/pluginupi/common/model/transaction/LksRT6;", Constants.EXTRA_SENDER_INFO, "Lnet/one97/paytm/pluginupi/common/model/transaction/SFMiYa;", "merchantInfo", "Lnet/one97/paytm/pluginupi/common/model/transaction/H8UuVVi;", "receiverInfo", "Lnet/one97/paytm/pluginupi/common/model/transaction/InstrumentSheetLabel;", "instrumentSheetLabel", "Lnet/one97/paytm/pluginupi/common/model/transaction/BottomSheetData;", "preSelectionBottomSheet", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "postSelectionBottomSheet", "Lnet/one97/paytm/pluginupi/common/model/transaction/CampaignInfo;", "campaignInfo", "Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;", "sourceTopHeader", "", "", "paymentOptionList", "Lnet/one97/paytm/pluginupi/common/model/transaction/HicDZW;", "globalError", "category", "status", "retryPollingTime", "respCode", "", "isIntermediateScreenEnabled", "respMessage", "Lnet/one97/paytm/pluginupi/common/model/transaction/ExtraDataPlugin;", p497q7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY, "isFailSafe", "Lnet/one97/paytm/pluginupi/common/model/transaction/IMpOqqn;", "sourcePaymentOptionsList", "Lnet/one97/paytm/pluginupi/common/model/transaction/XbU7b;", "destinationPaymentOptionsList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "combinationMatrix", "Lnet/one97/paytm/pluginupi/common/model/transaction/ItX6BnZf;", "transactionMatrix", "extendedInfo", "Lnet/one97/paytm/pluginupi/common/model/transaction/N1vNRFSd;", "currencyConversionInfo", "Ljava/util/LinkedHashMap;", "Lnet/one97/paytm/pluginupi/common/model/transaction/VI3TfJlk;", "Lkotlin/collections/LinkedHashMap;", "offerInfo", "Lnet/one97/paytm/pluginupi/common/model/transaction/ErrorCodeInfo;", "errCodeInfo", "Lnet/one97/paytm/pluginupi/common/model/transaction/NUIvmoc;", "orderInfo", "isFromCache", "Lnet/one97/paytm/pluginupi/common/model/transaction/SuggestedTagApiModel;", "suggestedTags", "<init>", "(Lnet/one97/paytm/pluginupi/common/model/transaction/LksRT6;Lnet/one97/paytm/pluginupi/common/model/transaction/SFMiYa;Lnet/one97/paytm/pluginupi/common/model/transaction/H8UuVVi;Lnet/one97/paytm/pluginupi/common/model/transaction/InstrumentSheetLabel;Lnet/one97/paytm/pluginupi/common/model/transaction/BottomSheetData;Ljava/util/HashMap;Lnet/one97/paytm/pluginupi/common/model/transaction/CampaignInfo;Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;Ljava/util/List;Lnet/one97/paytm/pluginupi/common/model/transaction/HicDZW;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/ExtraDataPlugin;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashMap;Lnet/one97/paytm/pluginupi/common/model/transaction/N1vNRFSd;Ljava/util/LinkedHashMap;Ljava/util/HashMap;Lnet/one97/paytm/pluginupi/common/model/transaction/NUIvmoc;ZLjava/util/List;)V", "component1", "()Lnet/one97/paytm/pluginupi/common/model/transaction/LksRT6;", "component2", "()Lnet/one97/paytm/pluginupi/common/model/transaction/SFMiYa;", "component3", "()Lnet/one97/paytm/pluginupi/common/model/transaction/H8UuVVi;", "component4", "()Lnet/one97/paytm/pluginupi/common/model/transaction/InstrumentSheetLabel;", "component5", "()Lnet/one97/paytm/pluginupi/common/model/transaction/BottomSheetData;", "component6", "()Ljava/util/HashMap;", "component7", "()Lnet/one97/paytm/pluginupi/common/model/transaction/CampaignInfo;", "component8", "()Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;", "component9", "()Ljava/util/List;", "component10", "()Lnet/one97/paytm/pluginupi/common/model/transaction/HicDZW;", "component11", "()Ljava/lang/String;", "component12", "component13", "component14", "component15", "()Ljava/lang/Boolean;", "component16", "component17", "()Lnet/one97/paytm/pluginupi/common/model/transaction/ExtraDataPlugin;", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "()Lnet/one97/paytm/pluginupi/common/model/transaction/N1vNRFSd;", "component25", "()Ljava/util/LinkedHashMap;", "component26", "component27", "()Lnet/one97/paytm/pluginupi/common/model/transaction/NUIvmoc;", "component28", "()Z", "component29", "copy", "(Lnet/one97/paytm/pluginupi/common/model/transaction/LksRT6;Lnet/one97/paytm/pluginupi/common/model/transaction/SFMiYa;Lnet/one97/paytm/pluginupi/common/model/transaction/H8UuVVi;Lnet/one97/paytm/pluginupi/common/model/transaction/InstrumentSheetLabel;Lnet/one97/paytm/pluginupi/common/model/transaction/BottomSheetData;Ljava/util/HashMap;Lnet/one97/paytm/pluginupi/common/model/transaction/CampaignInfo;Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;Ljava/util/List;Lnet/one97/paytm/pluginupi/common/model/transaction/HicDZW;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/ExtraDataPlugin;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashMap;Lnet/one97/paytm/pluginupi/common/model/transaction/N1vNRFSd;Ljava/util/LinkedHashMap;Ljava/util/HashMap;Lnet/one97/paytm/pluginupi/common/model/transaction/NUIvmoc;ZLjava/util/List;)Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;", "toString", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lnet/one97/paytm/pluginupi/common/model/transaction/LksRT6;", "getSenderInfo", "setSenderInfo", "(Lnet/one97/paytm/pluginupi/common/model/transaction/LksRT6;)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/SFMiYa;", "getMerchantInfo", "setMerchantInfo", "(Lnet/one97/paytm/pluginupi/common/model/transaction/SFMiYa;)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/H8UuVVi;", "getReceiverInfo", "setReceiverInfo", "(Lnet/one97/paytm/pluginupi/common/model/transaction/H8UuVVi;)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/InstrumentSheetLabel;", "getInstrumentSheetLabel", "setInstrumentSheetLabel", "(Lnet/one97/paytm/pluginupi/common/model/transaction/InstrumentSheetLabel;)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/BottomSheetData;", "getPreSelectionBottomSheet", "setPreSelectionBottomSheet", "(Lnet/one97/paytm/pluginupi/common/model/transaction/BottomSheetData;)V", "Ljava/util/HashMap;", "getPostSelectionBottomSheet", "setPostSelectionBottomSheet", "(Ljava/util/HashMap;)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/CampaignInfo;", "getCampaignInfo", "setCampaignInfo", "(Lnet/one97/paytm/pluginupi/common/model/transaction/CampaignInfo;)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;", "getSourceTopHeader", "setSourceTopHeader", "(Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;)V", "Ljava/util/List;", "getPaymentOptionList", "setPaymentOptionList", "(Ljava/util/List;)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/HicDZW;", "getGlobalError", "setGlobalError", "(Lnet/one97/paytm/pluginupi/common/model/transaction/HicDZW;)V", "Ljava/lang/String;", "getCategory", "setCategory", "(Ljava/lang/String;)V", "getStatus", "setStatus", "getRetryPollingTime", "setRetryPollingTime", "getRespCode", "setRespCode", "Ljava/lang/Boolean;", "setIntermediateScreenEnabled", "(Ljava/lang/Boolean;)V", "getRespMessage", "setRespMessage", "Lnet/one97/paytm/pluginupi/common/model/transaction/ExtraDataPlugin;", "getExtraData", "setExtraData", "(Lnet/one97/paytm/pluginupi/common/model/transaction/ExtraDataPlugin;)V", "setFailSafe", "getSourcePaymentOptionsList", "setSourcePaymentOptionsList", "getDestinationPaymentOptionsList", "setDestinationPaymentOptionsList", "getCombinationMatrix", "setCombinationMatrix", "getTransactionMatrix", "setTransactionMatrix", "getExtendedInfo", "setExtendedInfo", "Lnet/one97/paytm/pluginupi/common/model/transaction/N1vNRFSd;", "getCurrencyConversionInfo", "setCurrencyConversionInfo", "(Lnet/one97/paytm/pluginupi/common/model/transaction/N1vNRFSd;)V", "Ljava/util/LinkedHashMap;", "getOfferInfo", "setOfferInfo", "(Ljava/util/LinkedHashMap;)V", "getErrCodeInfo", "setErrCodeInfo", "Lnet/one97/paytm/pluginupi/common/model/transaction/NUIvmoc;", "getOrderInfo", "setOrderInfo", "(Lnet/one97/paytm/pluginupi/common/model/transaction/NUIvmoc;)V", "Z", "setFromCache", "(Z)V", "getSuggestedTags", "setSuggestedTags", "value", "isValidResponse", "setValidResponse", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaymentCombinationAPIResponse extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable {
    public static final int $stable = 8;

    @SerializedName("campaign")
    private CampaignInfo campaignInfo;

    @SerializedName("category")
    private String category;

    @SerializedName("combinationsMatrix")
    @Expose(deserialize = false, serialize = false)
    private HashMap<String, ArrayList<String>> combinationMatrix;

    @SerializedName("currencyConversionInfo")
    private CurrencyConversionInfo currencyConversionInfo;

    @SerializedName("destinationPaymentInstrumentList")
    private List<DestinationPayment> destinationPaymentOptionsList;

    @SerializedName("errCodeInfo")
    private HashMap<String, ErrorCodeInfo> errCodeInfo;

    @SerializedName("extendedInfo")
    private HashMap<String, String> extendedInfo;

    @SerializedName(p497q7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY)
    private ExtraDataPlugin extraData;

    @SerializedName("globalError")
    private GlobalError globalError;

    @SerializedName("instrumentSheetLabel")
    private InstrumentSheetLabel instrumentSheetLabel;

    @SerializedName("isFailSafe")
    private Boolean isFailSafe;
    private boolean isFromCache;

    @SerializedName("isIntermediateScreenEnabled")
    private Boolean isIntermediateScreenEnabled;

    @SerializedName("merchantInfo")
    private MerchantInfo merchantInfo;

    @SerializedName("offerInfo")
    private LinkedHashMap<String, OfferDetail> offerInfo;

    @SerializedName("orderInfo")
    private OrderInfo orderInfo;

    @SerializedName("paymentOptionList")
    private List<Object> paymentOptionList;

    @SerializedName("postSelectionBottomSheet")
    private HashMap<String, BottomSheetData> postSelectionBottomSheet;

    @SerializedName("preSelectionBottomSheet")
    private BottomSheetData preSelectionBottomSheet;

    @SerializedName("receiverInfo")
    private ReceiverInfo receiverInfo;

    @SerializedName("respCode")
    private String respCode;

    @SerializedName("respMessage")
    private String respMessage;

    @SerializedName("retryPollingTime")
    private String retryPollingTime;

    @SerializedName(Constants.EXTRA_SENDER_INFO)
    private SenderInfo senderInfo;

    @SerializedName("sourcePaymentInstrumentList")
    private List<SourcePayment> sourcePaymentOptionsList;

    @SerializedName("sourceTopHeader")
    private InstrumentInfoDTO sourceTopHeader;

    @SerializedName("status")
    private String status;

    @SerializedName("suggestedTags")
    private List<SuggestedTagApiModel> suggestedTags;

    @SerializedName("transactionMatrix")
    private HashMap<String, ArrayList<TransactionMatrixNode>> transactionMatrix;

    public PaymentCombinationAPIResponse() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 536870911, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentCombinationAPIResponse copy$default(PaymentCombinationAPIResponse paymentCombinationAPIResponse, SenderInfo senderInfo, MerchantInfo merchantInfo, ReceiverInfo receiverInfo, InstrumentSheetLabel instrumentSheetLabel, BottomSheetData bottomSheetData, HashMap map, CampaignInfo campaignInfo, InstrumentInfoDTO instrumentInfoDTO, List list, GlobalError globalError, String str, String str2, String str3, String str4, Boolean bool, String str5, ExtraDataPlugin extraDataPlugin, Boolean bool2, List list2, List list3, HashMap map2, HashMap map3, HashMap map4, CurrencyConversionInfo currencyConversionInfo, LinkedHashMap linkedHashMap, HashMap map5, OrderInfo orderInfo, boolean z10, List list4, int i10, Object obj) {
        List list5;
        boolean z11;
        SenderInfo senderInfo2 = (i10 & 1) != 0 ? paymentCombinationAPIResponse.senderInfo : senderInfo;
        MerchantInfo merchantInfo2 = (i10 & 2) != 0 ? paymentCombinationAPIResponse.merchantInfo : merchantInfo;
        ReceiverInfo receiverInfo2 = (i10 & 4) != 0 ? paymentCombinationAPIResponse.receiverInfo : receiverInfo;
        InstrumentSheetLabel instrumentSheetLabel2 = (i10 & 8) != 0 ? paymentCombinationAPIResponse.instrumentSheetLabel : instrumentSheetLabel;
        BottomSheetData bottomSheetData2 = (i10 & 16) != 0 ? paymentCombinationAPIResponse.preSelectionBottomSheet : bottomSheetData;
        HashMap map6 = (i10 & 32) != 0 ? paymentCombinationAPIResponse.postSelectionBottomSheet : map;
        CampaignInfo campaignInfo2 = (i10 & 64) != 0 ? paymentCombinationAPIResponse.campaignInfo : campaignInfo;
        InstrumentInfoDTO instrumentInfoDTO2 = (i10 & 128) != 0 ? paymentCombinationAPIResponse.sourceTopHeader : instrumentInfoDTO;
        List list6 = (i10 & 256) != 0 ? paymentCombinationAPIResponse.paymentOptionList : list;
        GlobalError globalError2 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? paymentCombinationAPIResponse.globalError : globalError;
        String str6 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? paymentCombinationAPIResponse.category : str;
        String str7 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? paymentCombinationAPIResponse.status : str2;
        String str8 = (i10 & 4096) != 0 ? paymentCombinationAPIResponse.retryPollingTime : str3;
        String str9 = (i10 & 8192) != 0 ? paymentCombinationAPIResponse.respCode : str4;
        SenderInfo senderInfo3 = senderInfo2;
        Boolean bool3 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? paymentCombinationAPIResponse.isIntermediateScreenEnabled : bool;
        String str10 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? paymentCombinationAPIResponse.respMessage : str5;
        ExtraDataPlugin extraDataPlugin2 = (i10 & 65536) != 0 ? paymentCombinationAPIResponse.extraData : extraDataPlugin;
        Boolean bool4 = (i10 & 131072) != 0 ? paymentCombinationAPIResponse.isFailSafe : bool2;
        List list7 = (i10 & 262144) != 0 ? paymentCombinationAPIResponse.sourcePaymentOptionsList : list2;
        List list8 = (i10 & 524288) != 0 ? paymentCombinationAPIResponse.destinationPaymentOptionsList : list3;
        HashMap map7 = (i10 & 1048576) != 0 ? paymentCombinationAPIResponse.combinationMatrix : map2;
        HashMap map8 = (i10 & 2097152) != 0 ? paymentCombinationAPIResponse.transactionMatrix : map3;
        HashMap map9 = (i10 & 4194304) != 0 ? paymentCombinationAPIResponse.extendedInfo : map4;
        CurrencyConversionInfo currencyConversionInfo2 = (i10 & 8388608) != 0 ? paymentCombinationAPIResponse.currencyConversionInfo : currencyConversionInfo;
        LinkedHashMap linkedHashMap2 = (i10 & 16777216) != 0 ? paymentCombinationAPIResponse.offerInfo : linkedHashMap;
        HashMap map10 = (i10 & 33554432) != 0 ? paymentCombinationAPIResponse.errCodeInfo : map5;
        OrderInfo orderInfo2 = (i10 & 67108864) != 0 ? paymentCombinationAPIResponse.orderInfo : orderInfo;
        boolean z12 = (i10 & 134217728) != 0 ? paymentCombinationAPIResponse.isFromCache : z10;
        if ((i10 & 268435456) != 0) {
            z11 = z12;
            list5 = paymentCombinationAPIResponse.suggestedTags;
        } else {
            list5 = list4;
            z11 = z12;
        }
        return paymentCombinationAPIResponse.copy(senderInfo3, merchantInfo2, receiverInfo2, instrumentSheetLabel2, bottomSheetData2, map6, campaignInfo2, instrumentInfoDTO2, list6, globalError2, str6, str7, str8, str9, bool3, str10, extraDataPlugin2, bool4, list7, list8, map7, map8, map9, currencyConversionInfo2, linkedHashMap2, map10, orderInfo2, z11, list5);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SenderInfo getSenderInfo() {
        return this.senderInfo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final GlobalError getGlobalError() {
        return this.globalError;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getRetryPollingTime() {
        return this.retryPollingTime;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getIsIntermediateScreenEnabled() {
        return this.isIntermediateScreenEnabled;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getRespMessage() {
        return this.respMessage;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final ExtraDataPlugin getExtraData() {
        return this.extraData;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getIsFailSafe() {
        return this.isFailSafe;
    }

    public final List<SourcePayment> component19() {
        return this.sourcePaymentOptionsList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MerchantInfo getMerchantInfo() {
        return this.merchantInfo;
    }

    public final List<DestinationPayment> component20() {
        return this.destinationPaymentOptionsList;
    }

    public final HashMap<String, ArrayList<String>> component21() {
        return this.combinationMatrix;
    }

    public final HashMap<String, ArrayList<TransactionMatrixNode>> component22() {
        return this.transactionMatrix;
    }

    public final HashMap<String, String> component23() {
        return this.extendedInfo;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final CurrencyConversionInfo getCurrencyConversionInfo() {
        return this.currencyConversionInfo;
    }

    public final LinkedHashMap<String, OfferDetail> component25() {
        return this.offerInfo;
    }

    public final HashMap<String, ErrorCodeInfo> component26() {
        return this.errCodeInfo;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final OrderInfo getOrderInfo() {
        return this.orderInfo;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final boolean getIsFromCache() {
        return this.isFromCache;
    }

    public final List<SuggestedTagApiModel> component29() {
        return this.suggestedTags;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ReceiverInfo getReceiverInfo() {
        return this.receiverInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final InstrumentSheetLabel getInstrumentSheetLabel() {
        return this.instrumentSheetLabel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BottomSheetData getPreSelectionBottomSheet() {
        return this.preSelectionBottomSheet;
    }

    public final HashMap<String, BottomSheetData> component6() {
        return this.postSelectionBottomSheet;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CampaignInfo getCampaignInfo() {
        return this.campaignInfo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final InstrumentInfoDTO getSourceTopHeader() {
        return this.sourceTopHeader;
    }

    public final List<Object> component9() {
        return this.paymentOptionList;
    }

    public final PaymentCombinationAPIResponse copy(SenderInfo senderInfo, MerchantInfo merchantInfo, ReceiverInfo receiverInfo, InstrumentSheetLabel instrumentSheetLabel, BottomSheetData preSelectionBottomSheet, HashMap<String, BottomSheetData> postSelectionBottomSheet, CampaignInfo campaignInfo, InstrumentInfoDTO sourceTopHeader, List<Object> paymentOptionList, GlobalError globalError, String category, String status, String retryPollingTime, String respCode, Boolean isIntermediateScreenEnabled, String respMessage, ExtraDataPlugin extraData, Boolean isFailSafe, List<SourcePayment> sourcePaymentOptionsList, List<DestinationPayment> destinationPaymentOptionsList, HashMap<String, ArrayList<String>> combinationMatrix, HashMap<String, ArrayList<TransactionMatrixNode>> transactionMatrix, HashMap<String, String> extendedInfo, CurrencyConversionInfo currencyConversionInfo, LinkedHashMap<String, OfferDetail> offerInfo, HashMap<String, ErrorCodeInfo> errCodeInfo, OrderInfo orderInfo, boolean isFromCache, List<SuggestedTagApiModel> suggestedTags) {
        return new PaymentCombinationAPIResponse(senderInfo, merchantInfo, receiverInfo, instrumentSheetLabel, preSelectionBottomSheet, postSelectionBottomSheet, campaignInfo, sourceTopHeader, paymentOptionList, globalError, category, status, retryPollingTime, respCode, isIntermediateScreenEnabled, respMessage, extraData, isFailSafe, sourcePaymentOptionsList, destinationPaymentOptionsList, combinationMatrix, transactionMatrix, extendedInfo, currencyConversionInfo, offerInfo, errCodeInfo, orderInfo, isFromCache, suggestedTags);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentCombinationAPIResponse)) {
            return false;
        }
        PaymentCombinationAPIResponse paymentCombinationAPIResponse = (PaymentCombinationAPIResponse) other;
        return Intrinsics.areEqual(this.senderInfo, paymentCombinationAPIResponse.senderInfo) && Intrinsics.areEqual(this.merchantInfo, paymentCombinationAPIResponse.merchantInfo) && Intrinsics.areEqual(this.receiverInfo, paymentCombinationAPIResponse.receiverInfo) && Intrinsics.areEqual(this.instrumentSheetLabel, paymentCombinationAPIResponse.instrumentSheetLabel) && Intrinsics.areEqual(this.preSelectionBottomSheet, paymentCombinationAPIResponse.preSelectionBottomSheet) && Intrinsics.areEqual(this.postSelectionBottomSheet, paymentCombinationAPIResponse.postSelectionBottomSheet) && Intrinsics.areEqual(this.campaignInfo, paymentCombinationAPIResponse.campaignInfo) && Intrinsics.areEqual(this.sourceTopHeader, paymentCombinationAPIResponse.sourceTopHeader) && Intrinsics.areEqual(this.paymentOptionList, paymentCombinationAPIResponse.paymentOptionList) && Intrinsics.areEqual(this.globalError, paymentCombinationAPIResponse.globalError) && Intrinsics.areEqual(this.category, paymentCombinationAPIResponse.category) && Intrinsics.areEqual(this.status, paymentCombinationAPIResponse.status) && Intrinsics.areEqual(this.retryPollingTime, paymentCombinationAPIResponse.retryPollingTime) && Intrinsics.areEqual(this.respCode, paymentCombinationAPIResponse.respCode) && Intrinsics.areEqual(this.isIntermediateScreenEnabled, paymentCombinationAPIResponse.isIntermediateScreenEnabled) && Intrinsics.areEqual(this.respMessage, paymentCombinationAPIResponse.respMessage) && Intrinsics.areEqual(this.extraData, paymentCombinationAPIResponse.extraData) && Intrinsics.areEqual(this.isFailSafe, paymentCombinationAPIResponse.isFailSafe) && Intrinsics.areEqual(this.sourcePaymentOptionsList, paymentCombinationAPIResponse.sourcePaymentOptionsList) && Intrinsics.areEqual(this.destinationPaymentOptionsList, paymentCombinationAPIResponse.destinationPaymentOptionsList) && Intrinsics.areEqual(this.combinationMatrix, paymentCombinationAPIResponse.combinationMatrix) && Intrinsics.areEqual(this.transactionMatrix, paymentCombinationAPIResponse.transactionMatrix) && Intrinsics.areEqual(this.extendedInfo, paymentCombinationAPIResponse.extendedInfo) && Intrinsics.areEqual(this.currencyConversionInfo, paymentCombinationAPIResponse.currencyConversionInfo) && Intrinsics.areEqual(this.offerInfo, paymentCombinationAPIResponse.offerInfo) && Intrinsics.areEqual(this.errCodeInfo, paymentCombinationAPIResponse.errCodeInfo) && Intrinsics.areEqual(this.orderInfo, paymentCombinationAPIResponse.orderInfo) && this.isFromCache == paymentCombinationAPIResponse.isFromCache && Intrinsics.areEqual(this.suggestedTags, paymentCombinationAPIResponse.suggestedTags);
    }

    public final CampaignInfo getCampaignInfo() {
        return this.campaignInfo;
    }

    public final String getCategory() {
        return this.category;
    }

    public final HashMap<String, ArrayList<String>> getCombinationMatrix() {
        return this.combinationMatrix;
    }

    public final CurrencyConversionInfo getCurrencyConversionInfo() {
        return this.currencyConversionInfo;
    }

    public final List<DestinationPayment> getDestinationPaymentOptionsList() {
        return this.destinationPaymentOptionsList;
    }

    public final HashMap<String, ErrorCodeInfo> getErrCodeInfo() {
        return this.errCodeInfo;
    }

    public final HashMap<String, String> getExtendedInfo() {
        return this.extendedInfo;
    }

    public final ExtraDataPlugin getExtraData() {
        return this.extraData;
    }

    public final GlobalError getGlobalError() {
        return this.globalError;
    }

    public final InstrumentSheetLabel getInstrumentSheetLabel() {
        return this.instrumentSheetLabel;
    }

    public final MerchantInfo getMerchantInfo() {
        return this.merchantInfo;
    }

    public final LinkedHashMap<String, OfferDetail> getOfferInfo() {
        return this.offerInfo;
    }

    public final OrderInfo getOrderInfo() {
        return this.orderInfo;
    }

    public final List<Object> getPaymentOptionList() {
        return this.paymentOptionList;
    }

    public final HashMap<String, BottomSheetData> getPostSelectionBottomSheet() {
        return this.postSelectionBottomSheet;
    }

    public final BottomSheetData getPreSelectionBottomSheet() {
        return this.preSelectionBottomSheet;
    }

    public final ReceiverInfo getReceiverInfo() {
        return this.receiverInfo;
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final String getRespMessage() {
        return this.respMessage;
    }

    public final String getRetryPollingTime() {
        return this.retryPollingTime;
    }

    public final SenderInfo getSenderInfo() {
        return this.senderInfo;
    }

    public final List<SourcePayment> getSourcePaymentOptionsList() {
        return this.sourcePaymentOptionsList;
    }

    public final InstrumentInfoDTO getSourceTopHeader() {
        return this.sourceTopHeader;
    }

    public final String getStatus() {
        return this.status;
    }

    public final List<SuggestedTagApiModel> getSuggestedTags() {
        return this.suggestedTags;
    }

    public final HashMap<String, ArrayList<TransactionMatrixNode>> getTransactionMatrix() {
        return this.transactionMatrix;
    }

    public int hashCode() {
        SenderInfo senderInfo = this.senderInfo;
        int iHashCode = (senderInfo == null ? 0 : senderInfo.hashCode()) * 31;
        MerchantInfo merchantInfo = this.merchantInfo;
        int iHashCode2 = (iHashCode + (merchantInfo == null ? 0 : merchantInfo.hashCode())) * 31;
        ReceiverInfo receiverInfo = this.receiverInfo;
        int iHashCode3 = (iHashCode2 + (receiverInfo == null ? 0 : receiverInfo.hashCode())) * 31;
        InstrumentSheetLabel instrumentSheetLabel = this.instrumentSheetLabel;
        int iHashCode4 = (iHashCode3 + (instrumentSheetLabel == null ? 0 : instrumentSheetLabel.hashCode())) * 31;
        BottomSheetData bottomSheetData = this.preSelectionBottomSheet;
        int iHashCode5 = (iHashCode4 + (bottomSheetData == null ? 0 : bottomSheetData.hashCode())) * 31;
        HashMap<String, BottomSheetData> map = this.postSelectionBottomSheet;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        CampaignInfo campaignInfo = this.campaignInfo;
        int iHashCode7 = (iHashCode6 + (campaignInfo == null ? 0 : campaignInfo.hashCode())) * 31;
        InstrumentInfoDTO instrumentInfoDTO = this.sourceTopHeader;
        int iHashCode8 = (iHashCode7 + (instrumentInfoDTO == null ? 0 : instrumentInfoDTO.hashCode())) * 31;
        List<Object> list = this.paymentOptionList;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        GlobalError globalError = this.globalError;
        int iHashCode10 = (iHashCode9 + (globalError == null ? 0 : globalError.hashCode())) * 31;
        String str = this.category;
        int iHashCode11 = (iHashCode10 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.status;
        int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.retryPollingTime;
        int iHashCode13 = (iHashCode12 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.respCode;
        int iHashCode14 = (iHashCode13 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isIntermediateScreenEnabled;
        int iHashCode15 = (iHashCode14 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.respMessage;
        int iHashCode16 = (iHashCode15 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ExtraDataPlugin extraDataPlugin = this.extraData;
        int iHashCode17 = (iHashCode16 + (extraDataPlugin == null ? 0 : extraDataPlugin.hashCode())) * 31;
        Boolean bool2 = this.isFailSafe;
        int iHashCode18 = (iHashCode17 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<SourcePayment> list2 = this.sourcePaymentOptionsList;
        int iHashCode19 = (iHashCode18 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<DestinationPayment> list3 = this.destinationPaymentOptionsList;
        int iHashCode20 = (iHashCode19 + (list3 == null ? 0 : list3.hashCode())) * 31;
        HashMap<String, ArrayList<String>> map2 = this.combinationMatrix;
        int iHashCode21 = (iHashCode20 + (map2 == null ? 0 : map2.hashCode())) * 31;
        HashMap<String, ArrayList<TransactionMatrixNode>> map3 = this.transactionMatrix;
        int iHashCode22 = (iHashCode21 + (map3 == null ? 0 : map3.hashCode())) * 31;
        HashMap<String, String> map4 = this.extendedInfo;
        int iHashCode23 = (iHashCode22 + (map4 == null ? 0 : map4.hashCode())) * 31;
        CurrencyConversionInfo currencyConversionInfo = this.currencyConversionInfo;
        int iHashCode24 = (iHashCode23 + (currencyConversionInfo == null ? 0 : currencyConversionInfo.hashCode())) * 31;
        LinkedHashMap<String, OfferDetail> linkedHashMap = this.offerInfo;
        int iHashCode25 = (iHashCode24 + (linkedHashMap == null ? 0 : linkedHashMap.hashCode())) * 31;
        HashMap<String, ErrorCodeInfo> map5 = this.errCodeInfo;
        int iHashCode26 = (iHashCode25 + (map5 == null ? 0 : map5.hashCode())) * 31;
        OrderInfo orderInfo = this.orderInfo;
        int iHashCode27 = (((iHashCode26 + (orderInfo == null ? 0 : orderInfo.hashCode())) * 31) + Boolean.hashCode(this.isFromCache)) * 31;
        List<SuggestedTagApiModel> list4 = this.suggestedTags;
        return iHashCode27 + (list4 != null ? list4.hashCode() : 0);
    }

    public final Boolean isFailSafe() {
        return this.isFailSafe;
    }

    public final boolean isFromCache() {
        return this.isFromCache;
    }

    public final Boolean isIntermediateScreenEnabled() {
        return this.isIntermediateScreenEnabled;
    }

    public final boolean isValidResponse() {
        List<SourcePayment> list;
        HashMap<String, ArrayList<TransactionMatrixNode>> map;
        List<DestinationPayment> list2 = this.destinationPaymentOptionsList;
        if (list2 == null || list2.isEmpty() || (list = this.sourcePaymentOptionsList) == null || list.isEmpty()) {
            return false;
        }
        HashMap<String, ArrayList<String>> map2 = this.combinationMatrix;
        if (map2 != null && !map2.isEmpty() && (map = this.transactionMatrix) != null && !map.isEmpty()) {
            return true;
        }
        List<SourcePayment> list3 = this.sourcePaymentOptionsList;
        if (list3 == null) {
            return false;
        }
        List<SourcePayment> list4 = list3;
        if ((list4 instanceof Collection) && list4.isEmpty()) {
            return false;
        }
        Iterator<T> it2 = list4.iterator();
        while (it2.hasNext()) {
            if (CollectionsKt.contains(CollectionsKt.listOf((Object[]) new String[]{net.one97.paytm.pluginupi.common.utils.UvR31Td.PAYMENT_TYPE_NEW_INSTRUMENT_ADDITION.getType(), net.one97.paytm.pluginupi.common.utils.UvR31Td.PAYMENT_TYPE_UPI_ONBOARDING.getType(), net.one97.paytm.pluginupi.common.utils.UvR31Td.PAYMENT_TYPE_RE_REGISTRATION.getType(), net.one97.paytm.pluginupi.common.utils.UvR31Td.PAYMENT_TYPE_BANK_ACCOUNT_OPENING.getType()}), ((SourcePayment) it2.next()).getPaymentType())) {
                return Intrinsics.areEqual(this.status, "SUCCESS");
            }
        }
        return false;
    }

    public final void setCampaignInfo(CampaignInfo campaignInfo) {
        this.campaignInfo = campaignInfo;
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setCombinationMatrix(HashMap<String, ArrayList<String>> map) {
        this.combinationMatrix = map;
    }

    public final void setCurrencyConversionInfo(CurrencyConversionInfo currencyConversionInfo) {
        this.currencyConversionInfo = currencyConversionInfo;
    }

    public final void setDestinationPaymentOptionsList(List<DestinationPayment> list) {
        this.destinationPaymentOptionsList = list;
    }

    public final void setErrCodeInfo(HashMap<String, ErrorCodeInfo> map) {
        this.errCodeInfo = map;
    }

    public final void setExtendedInfo(HashMap<String, String> map) {
        this.extendedInfo = map;
    }

    public final void setExtraData(ExtraDataPlugin extraDataPlugin) {
        this.extraData = extraDataPlugin;
    }

    public final void setFailSafe(Boolean bool) {
        this.isFailSafe = bool;
    }

    public final void setFromCache(boolean z10) {
        this.isFromCache = z10;
    }

    public final void setGlobalError(GlobalError globalError) {
        this.globalError = globalError;
    }

    public final void setInstrumentSheetLabel(InstrumentSheetLabel instrumentSheetLabel) {
        this.instrumentSheetLabel = instrumentSheetLabel;
    }

    public final void setIntermediateScreenEnabled(Boolean bool) {
        this.isIntermediateScreenEnabled = bool;
    }

    public final void setMerchantInfo(MerchantInfo merchantInfo) {
        this.merchantInfo = merchantInfo;
    }

    public final void setOfferInfo(LinkedHashMap<String, OfferDetail> linkedHashMap) {
        this.offerInfo = linkedHashMap;
    }

    public final void setOrderInfo(OrderInfo orderInfo) {
        this.orderInfo = orderInfo;
    }

    public final void setPaymentOptionList(List<Object> list) {
        this.paymentOptionList = list;
    }

    public final void setPostSelectionBottomSheet(HashMap<String, BottomSheetData> map) {
        this.postSelectionBottomSheet = map;
    }

    public final void setPreSelectionBottomSheet(BottomSheetData bottomSheetData) {
        this.preSelectionBottomSheet = bottomSheetData;
    }

    public final void setReceiverInfo(ReceiverInfo receiverInfo) {
        this.receiverInfo = receiverInfo;
    }

    public final void setRespCode(String str) {
        this.respCode = str;
    }

    public final void setRespMessage(String str) {
        this.respMessage = str;
    }

    public final void setRetryPollingTime(String str) {
        this.retryPollingTime = str;
    }

    public final void setSenderInfo(SenderInfo senderInfo) {
        this.senderInfo = senderInfo;
    }

    public final void setSourcePaymentOptionsList(List<SourcePayment> list) {
        this.sourcePaymentOptionsList = list;
    }

    public final void setSourceTopHeader(InstrumentInfoDTO instrumentInfoDTO) {
        this.sourceTopHeader = instrumentInfoDTO;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setSuggestedTags(List<SuggestedTagApiModel> list) {
        this.suggestedTags = list;
    }

    public final void setTransactionMatrix(HashMap<String, ArrayList<TransactionMatrixNode>> map) {
        this.transactionMatrix = map;
    }

    public String toString() {
        return "PaymentCombinationAPIResponse(senderInfo=" + this.senderInfo + ", merchantInfo=" + this.merchantInfo + ", receiverInfo=" + this.receiverInfo + ", instrumentSheetLabel=" + this.instrumentSheetLabel + ", preSelectionBottomSheet=" + this.preSelectionBottomSheet + ", postSelectionBottomSheet=" + this.postSelectionBottomSheet + ", campaignInfo=" + this.campaignInfo + ", sourceTopHeader=" + this.sourceTopHeader + ", paymentOptionList=" + this.paymentOptionList + ", globalError=" + this.globalError + ", category=" + this.category + ", status=" + this.status + ", retryPollingTime=" + this.retryPollingTime + ", respCode=" + this.respCode + ", isIntermediateScreenEnabled=" + this.isIntermediateScreenEnabled + ", respMessage=" + this.respMessage + ", extraData=" + this.extraData + ", isFailSafe=" + this.isFailSafe + ", sourcePaymentOptionsList=" + this.sourcePaymentOptionsList + ", destinationPaymentOptionsList=" + this.destinationPaymentOptionsList + ", combinationMatrix=" + this.combinationMatrix + ", transactionMatrix=" + this.transactionMatrix + ", extendedInfo=" + this.extendedInfo + ", currencyConversionInfo=" + this.currencyConversionInfo + ", offerInfo=" + this.offerInfo + ", errCodeInfo=" + this.errCodeInfo + ", orderInfo=" + this.orderInfo + ", isFromCache=" + this.isFromCache + ", suggestedTags=" + this.suggestedTags + ")";
    }

    public /* synthetic */ PaymentCombinationAPIResponse(SenderInfo senderInfo, MerchantInfo merchantInfo, ReceiverInfo receiverInfo, InstrumentSheetLabel instrumentSheetLabel, BottomSheetData bottomSheetData, HashMap map, CampaignInfo campaignInfo, InstrumentInfoDTO instrumentInfoDTO, List list, GlobalError globalError, String str, String str2, String str3, String str4, Boolean bool, String str5, ExtraDataPlugin extraDataPlugin, Boolean bool2, List list2, List list3, HashMap map2, HashMap map3, HashMap map4, CurrencyConversionInfo currencyConversionInfo, LinkedHashMap linkedHashMap, HashMap map5, OrderInfo orderInfo, boolean z10, List list4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : senderInfo, (i10 & 2) != 0 ? null : merchantInfo, (i10 & 4) != 0 ? null : receiverInfo, (i10 & 8) != 0 ? null : instrumentSheetLabel, (i10 & 16) != 0 ? null : bottomSheetData, (i10 & 32) != 0 ? null : map, (i10 & 64) != 0 ? null : campaignInfo, (i10 & 128) != 0 ? null : instrumentInfoDTO, (i10 & 256) != 0 ? null : list, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : globalError, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str2, (i10 & 4096) != 0 ? null : str3, (i10 & 8192) != 0 ? null : str4, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : bool, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str5, (i10 & 65536) != 0 ? null : extraDataPlugin, (i10 & 131072) != 0 ? Boolean.FALSE : bool2, (i10 & 262144) != 0 ? null : list2, (i10 & 524288) != 0 ? null : list3, (i10 & 1048576) != 0 ? null : map2, (i10 & 2097152) != 0 ? null : map3, (i10 & 4194304) != 0 ? null : map4, (i10 & 8388608) != 0 ? null : currencyConversionInfo, (i10 & 16777216) != 0 ? null : linkedHashMap, (i10 & 33554432) != 0 ? null : map5, (i10 & 67108864) != 0 ? null : orderInfo, (i10 & 134217728) != 0 ? false : z10, (i10 & 268435456) != 0 ? null : list4);
    }

    public PaymentCombinationAPIResponse(SenderInfo senderInfo, MerchantInfo merchantInfo, ReceiverInfo receiverInfo, InstrumentSheetLabel instrumentSheetLabel, BottomSheetData bottomSheetData, HashMap<String, BottomSheetData> map, CampaignInfo campaignInfo, InstrumentInfoDTO instrumentInfoDTO, List<Object> list, GlobalError globalError, String str, String str2, String str3, String str4, Boolean bool, String str5, ExtraDataPlugin extraDataPlugin, Boolean bool2, List<SourcePayment> list2, List<DestinationPayment> list3, HashMap<String, ArrayList<String>> map2, HashMap<String, ArrayList<TransactionMatrixNode>> map3, HashMap<String, String> map4, CurrencyConversionInfo currencyConversionInfo, LinkedHashMap<String, OfferDetail> linkedHashMap, HashMap<String, ErrorCodeInfo> map5, OrderInfo orderInfo, boolean z10, List<SuggestedTagApiModel> list4) {
        this.senderInfo = senderInfo;
        this.merchantInfo = merchantInfo;
        this.receiverInfo = receiverInfo;
        this.instrumentSheetLabel = instrumentSheetLabel;
        this.preSelectionBottomSheet = bottomSheetData;
        this.postSelectionBottomSheet = map;
        this.campaignInfo = campaignInfo;
        this.sourceTopHeader = instrumentInfoDTO;
        this.paymentOptionList = list;
        this.globalError = globalError;
        this.category = str;
        this.status = str2;
        this.retryPollingTime = str3;
        this.respCode = str4;
        this.isIntermediateScreenEnabled = bool;
        this.respMessage = str5;
        this.extraData = extraDataPlugin;
        this.isFailSafe = bool2;
        this.sourcePaymentOptionsList = list2;
        this.destinationPaymentOptionsList = list3;
        this.combinationMatrix = map2;
        this.transactionMatrix = map3;
        this.extendedInfo = map4;
        this.currencyConversionInfo = currencyConversionInfo;
        this.offerInfo = linkedHashMap;
        this.errCodeInfo = map5;
        this.orderInfo = orderInfo;
        this.isFromCache = z10;
        this.suggestedTags = list4;
    }

    private final void setValidResponse(boolean z10) {
    }
}
