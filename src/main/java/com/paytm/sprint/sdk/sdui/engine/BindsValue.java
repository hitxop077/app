package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.debug.BindingTraceBuffer;
import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.delegates.SprintCustomActionables;
import com.paytm.sprint.sdk.delegates.SprintDataProvider;
import com.paytm.sprint.sdk.localization.SprintLocalizationDelegate;
import com.paytm.sprint.sdk.localization.SprintLocalizationDelegateKt;
import com.paytm.sprint.sdk.sdui.actions.ExpressionEvaluator;
import com.paytm.sprint.sdk.sdui.actions.SprintEventSink;
import com.paytm.sprint.sdk.sdui.jql.JQLUtils;
import com.paytm.sprint.sdk.sdui.state.DataSource;
import com.paytm.sprint.sdk.template.BundleInstance;
import com.paytm.sprint.sdk.template.BundleNodeContract;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010#\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0007\u0018\u0000 Ü\u00022\u00020\u0001:\u0002Ü\u0002BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ!\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020 0\u001f0\u001eH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00150\u001f0\u001eH\u0002¢\u0006\u0004\b#\u0010\"J1\u0010(\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00152\b\u0010'\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b(\u0010)J!\u0010,\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010\u00032\u0006\u0010+\u001a\u00020\u0003H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00152\u0006\u00100\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020\u00182\u0006\u00103\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0006H\u0002¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u0004\u0018\u00010\u00062\u0006\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b9\u00102J\u0019\u0010:\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u0004\u0018\u00010\u00012\u0006\u0010<\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010;J\u001f\u0010A\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u00062\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0006H\u0002¢\u0006\u0004\bD\u00108J\u0017\u0010E\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\bE\u00108J\u0017\u0010F\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\bF\u00108J!\u0010G\u001a\u0004\u0018\u00010\u00012\u0006\u00103\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u0006H\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010I\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\bI\u0010JJ!\u0010K\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\bK\u0010LJ%\u0010N\u001a\u0010\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020\u0006\u0018\u00010M2\u0006\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\bN\u0010OJ+\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00030Q2\u0006\u0010P\u001a\u00020\u00062\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00030QH\u0002¢\u0006\u0004\bS\u0010TJ\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00030Q2\u0006\u0010U\u001a\u00020\u0003H\u0002¢\u0006\u0004\bV\u0010WJ!\u0010Y\u001a\u0004\u0018\u00010\u00032\u0006\u00103\u001a\u00020\u00032\u0006\u0010X\u001a\u00020\u0006H\u0002¢\u0006\u0004\bY\u0010ZJ\u001f\u0010\\\u001a\u00020\u00152\u0006\u0010<\u001a\u00020\u00062\u0006\u0010[\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\\\u0010]J\u001f\u0010^\u001a\u00020\u00182\u0006\u00103\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0006H\u0002¢\u0006\u0004\b^\u00105J\u000f\u0010_\u001a\u00020\u0018H\u0002¢\u0006\u0004\b_\u0010\u001cJ\u001d\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00060Q2\u0006\u0010X\u001a\u00020\u0006H\u0002¢\u0006\u0004\b`\u0010aJ/\u0010c\u001a\u0004\u0018\u00010\u00032\u0006\u00103\u001a\u00020\u00032\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00060Q2\u0006\u0010\u0014\u001a\u00020\u0003H\u0002¢\u0006\u0004\bc\u0010dJ\u000f\u0010f\u001a\u0004\u0018\u00010e¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\bh\u0010iJ%\u0010m\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001f2\u0006\u0010j\u001a\u00020\u0000H\u0000¢\u0006\u0004\bk\u0010lJ\u000f\u0010o\u001a\u00020\u0018H\u0000¢\u0006\u0004\bn\u0010\u001cJ\u001b\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00000\rH\u0000¢\u0006\u0004\bp\u0010qJ\u0017\u0010v\u001a\u00020\u00152\u0006\u0010s\u001a\u00020\u0000H\u0000¢\u0006\u0004\bt\u0010uJ\u0011\u0010x\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\bw\u0010iJ\u001b\u0010y\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001f¢\u0006\u0004\by\u0010qJ%\u0010}\u001a\u00020\u00182\u0014\u0010z\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001fH\u0000¢\u0006\u0004\b{\u0010|J\u001c\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020 0~2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0005\b\u007f\u0010\u0080\u0001J \u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180\u0082\u00012\u0007\u0010\u0081\u0001\u001a\u00020\u0006¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\"\u0010\u0085\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0082\u00012\u0007\u0010\u0081\u0001\u001a\u00020\u0006¢\u0006\u0006\b\u0085\u0001\u0010\u0084\u0001J\"\u0010\u0087\u0001\u001a\u00020\u00182\u0007\u0010\u0081\u0001\u001a\u00020\u00062\u0007\u0010\u0086\u0001\u001a\u00020\u0015¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0018\u0010\u0089\u0001\u001a\u00020\u00182\u0007\u0010\u0081\u0001\u001a\u00020\u0006¢\u0006\u0005\b\u0089\u0001\u0010\u001aJ\u000f\u0010\u008a\u0001\u001a\u00020\u0018¢\u0006\u0005\b\u008a\u0001\u0010\u001cJ\u0017\u0010\u008b\u0001\u001a\u00020\u00152\u0006\u0010>\u001a\u00020\u0006¢\u0006\u0005\b\u008b\u0001\u00102J\u0018\u0010\u008c\u0001\u001a\u00020\u00182\u0007\u0010\u0081\u0001\u001a\u00020\u0006¢\u0006\u0005\b\u008c\u0001\u0010\u001aJ\"\u0010\u008e\u0001\u001a\u00020\u00182\u0007\u0010\u0081\u0001\u001a\u00020\u00062\u0007\u0010\u008d\u0001\u001a\u00020\u0015¢\u0006\u0006\b\u008e\u0001\u0010\u0088\u0001J\u0010\u0010\u008f\u0001\u001a\u00020?¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001JQ\u0010\u0096\u0001\u001a\u00020\u00182?\u0010\u0095\u0001\u001a:\u0012\u0015\u0012\u00130\u0006¢\u0006\u000e\b\u0092\u0001\u0012\t\b\u0093\u0001\u0012\u0004\b\b(6\u0012\u0016\u0012\u00140\u0006¢\u0006\u000f\b\u0092\u0001\u0012\n\b\u0093\u0001\u0012\u0005\b\b(\u0094\u0001\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0091\u0001¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001Jj\u0010\u009c\u0001\u001a\u00020\u00182X\u0010\u0095\u0001\u001aS\u0012\u0016\u0012\u00140\u0006¢\u0006\u000f\b\u0092\u0001\u0012\n\b\u0093\u0001\u0012\u0005\b\b(\u0099\u0001\u0012\u0016\u0012\u00140\u0006¢\u0006\u000f\b\u0092\u0001\u0012\n\b\u0093\u0001\u0012\u0005\b\b(\u009a\u0001\u0012\u0016\u0012\u00140\u0015¢\u0006\u000f\b\u0092\u0001\u0012\n\b\u0093\u0001\u0012\u0005\b\b(\u009b\u0001\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0098\u0001¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J#\u0010 \u0001\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u00062\u0007\u0010\u0094\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J+\u0010¡\u0001\u001a\u00020\u00182\u0007\u0010\u0099\u0001\u001a\u00020\u00062\u0007\u0010\u009a\u0001\u001a\u00020\u00062\u0007\u0010\u009b\u0001\u001a\u00020\u0015¢\u0006\u0006\b¡\u0001\u0010¢\u0001J3\u0010¦\u0001\u001a\u00020\u00182\u0014\u0010¤\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030£\u00010\u001f2\u000b\b\u0002\u0010¥\u0001\u001a\u0004\u0018\u00010\u0006¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001b\u0010¨\u0001\u001a\u0005\u0018\u00010£\u00012\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0012\u0010ª\u0001\u001a\u0004\u0018\u00010\u0006¢\u0006\u0006\bª\u0001\u0010«\u0001J%\u0010\u00ad\u0001\u001a\u00020\u00182\u0014\u0010¤\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030¬\u00010\u001f¢\u0006\u0005\b\u00ad\u0001\u0010|J \u0010\u00ad\u0001\u001a\u00020\u00182\u000e\u0010¤\u0001\u001a\t\u0012\u0005\u0012\u00030¬\u00010Q¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001c\u0010°\u0001\u001a\u0005\u0018\u00010¬\u00012\u0007\u0010¯\u0001\u001a\u00020\u0006¢\u0006\u0006\b°\u0001\u0010±\u0001J-\u0010³\u0001\u001a\u00020\u00182\u0007\u0010²\u0001\u001a\u00020\u00062\b\b\u0002\u0010%\u001a\u00020\u00152\b\b\u0002\u0010&\u001a\u00020\u0015¢\u0006\u0006\b³\u0001\u0010´\u0001J-\u0010³\u0001\u001a\u00020\u00182\u0007\u0010µ\u0001\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00152\b\b\u0002\u0010&\u001a\u00020\u0015¢\u0006\u0006\b³\u0001\u0010¶\u0001J\u0010\u0010·\u0001\u001a\u00020 ¢\u0006\u0006\b·\u0001\u0010¸\u0001J!\u0010¹\u0001\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001¢\u0006\u0005\b¹\u0001\u0010LJ%\u0010º\u0001\u001a\u00020\u00182\u0014\u0010z\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001f¢\u0006\u0005\bº\u0001\u0010|J,\u0010½\u0001\u001a\u00020\u00182\b\u0010¼\u0001\u001a\u00030»\u00012\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b½\u0001\u0010¾\u0001J0\u0010¿\u0001\u001a\u00020\u00182\b\u0010¼\u0001\u001a\u00030»\u00012\u0014\u0010z\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001f¢\u0006\u0006\b¿\u0001\u0010À\u0001J \u0010Â\u0001\u001a\u0004\u0018\u00018\u0000\"\u0005\b\u0000\u0010Á\u00012\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0005\bÂ\u0001\u0010;J\u0017\u0010Ã\u0001\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u0006¢\u0006\u0005\bÃ\u0001\u00108J\u0017\u0010Ä\u0001\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0005\bÄ\u0001\u00102J\u0017\u0010Æ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060Å\u0001¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\u0019\u0010È\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0005\bÈ\u0001\u0010;J\u001b\u0010Ê\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0006H\u0000¢\u0006\u0005\bÉ\u0001\u0010;J\u000f\u0010Ë\u0001\u001a\u00020\u0018¢\u0006\u0005\bË\u0001\u0010\u001cJ\u0012\u0010Ì\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\u0012\u0010Î\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bÎ\u0001\u0010Í\u0001J\u0014\u0010Ð\u0001\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0006\bÏ\u0001\u0010Í\u0001J\u001d\u0010Ô\u0001\u001a\u0004\u0018\u00010\u00032\u0007\u0010Ñ\u0001\u001a\u00020?H\u0000¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u000f\u0010Õ\u0001\u001a\u00020\u0000¢\u0006\u0005\bÕ\u0001\u0010iJ\u0012\u0010Ö\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\bÖ\u0001\u0010Í\u0001J\u0012\u0010×\u0001\u001a\u0004\u0018\u00010\u0003¢\u0006\u0006\b×\u0001\u0010Í\u0001J\u001b\u0010Ø\u0001\u001a\u0004\u0018\u00010\u00032\u0007\u0010\u0093\u0001\u001a\u00020\u0006¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J#\u0010Û\u0001\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00062\t\b\u0002\u0010Ú\u0001\u001a\u00020\u0006¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J#\u0010Ý\u0001\u001a\u00020?2\u0006\u0010<\u001a\u00020\u00062\t\b\u0002\u0010Ú\u0001\u001a\u00020?¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J#\u0010ß\u0001\u001a\u00020\u00152\u0006\u0010<\u001a\u00020\u00062\t\b\u0002\u0010Ú\u0001\u001a\u00020\u0015¢\u0006\u0006\bß\u0001\u0010à\u0001J$\u0010á\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000Q\"\u0005\b\u0000\u0010Á\u00012\u0006\u0010<\u001a\u00020\u0006¢\u0006\u0005\bá\u0001\u0010aJ*\u0010ä\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030Q2\u0006\u0010<\u001a\u00020\u00062\n\u0010ã\u0001\u001a\u0005\u0018\u00010â\u0001¢\u0006\u0006\bä\u0001\u0010å\u0001J\u001d\u0010ä\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030Q2\u0006\u0010<\u001a\u00020\u0006¢\u0006\u0005\bä\u0001\u0010aJ#\u0010ç\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010æ\u0001\u001a\u00020\u00032\u0006\u0010X\u001a\u00020\u0006¢\u0006\u0006\bç\u0001\u0010è\u0001J1\u0010ë\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010æ\u0001\u001a\u00020\u00032\t\u0010é\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010ê\u0001\u001a\u0004\u0018\u00010\u0006¢\u0006\u0006\bë\u0001\u0010ì\u0001J]\u0010ñ\u0001\u001a\b\u0012\u0004\u0012\u00020?0Q2\r\u0010í\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030Q2\u0014\u0010ï\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030î\u00010\u001f2\t\u0010é\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010ê\u0001\u001a\u0004\u0018\u00010\u00062\n\u0010ð\u0001\u001a\u0005\u0018\u00010î\u0001¢\u0006\u0006\bñ\u0001\u0010ò\u0001J\u0019\u0010ô\u0001\u001a\u00020\u00002\u0007\u0010ó\u0001\u001a\u00020\u0003¢\u0006\u0006\bô\u0001\u0010õ\u0001J\u0019\u0010ö\u0001\u001a\u00020\u00002\u0007\u0010ó\u0001\u001a\u00020\u0003¢\u0006\u0006\bö\u0001\u0010õ\u0001J\"\u0010ö\u0001\u001a\u00020\u00002\u0007\u0010ó\u0001\u001a\u00020\u00032\u0007\u0010\u0093\u0001\u001a\u00020\u0006¢\u0006\u0006\bö\u0001\u0010÷\u0001J\u0019\u0010ù\u0001\u001a\u00020\u00002\u0007\u0010ø\u0001\u001a\u00020?¢\u0006\u0006\bù\u0001\u0010ú\u0001J%\u0010ü\u0001\u001a\u00020\u00002\u0007\u0010û\u0001\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0006\bü\u0001\u0010÷\u0001J\u001c\u0010ÿ\u0001\u001a\u00020\u00002\n\u0010þ\u0001\u001a\u0005\u0018\u00010ý\u0001¢\u0006\u0006\bÿ\u0001\u0010\u0080\u0002J+\u0010\u0084\u0002\u001a\u00020\u00182\u0007\u0010\u0081\u0002\u001a\u00020?2\u0007\u0010\u0082\u0002\u001a\u00020?2\u0007\u0010\u0083\u0002\u001a\u00020\u0000¢\u0006\u0006\b\u0084\u0002\u0010\u0085\u0002J \u0010\u0086\u0002\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00062\u0006\u0010[\u001a\u00020\u0003¢\u0006\u0006\b\u0086\u0002\u0010\u0087\u0002J)\u0010\u0089\u0002\u001a\u00020\u00182\u0007\u0010\u0088\u0002\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00062\u0006\u0010[\u001a\u00020\u0003¢\u0006\u0006\b\u0089\u0002\u0010\u008a\u0002J'\u0010\u008c\u0002\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00062\r\u0010\u008b\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030Q¢\u0006\u0006\b\u008c\u0002\u0010\u008d\u0002J\u001a\u0010\u008e\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010>\u001a\u00020\u0006¢\u0006\u0006\b\u008e\u0002\u0010Ù\u0001R\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0002\u0010\u008f\u0002R\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0004\u0010\u0090\u0002R\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0090\u0002R\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0091\u0002R\u0017\u0010\b\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010\u0090\u0002R\u0015\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0091\u0002R\u0017\u0010\u0092\u0002\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u008f\u0002R\u0018\u0010\u0094\u0002\u001a\u00030\u0093\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0095\u0002R%\u0010\u0096\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0097\u0002R*\u0010\u0098\u0002\u001a\u0004\u0018\u00010e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0098\u0002\u0010\u0099\u0002\u001a\u0005\b\u009a\u0002\u0010g\"\u0006\b\u009b\u0002\u0010\u009c\u0002R,\u0010\u009e\u0002\u001a\u0005\u0018\u00010\u009d\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009e\u0002\u0010\u009f\u0002\u001a\u0006\b \u0002\u0010¡\u0002\"\u0006\b¢\u0002\u0010£\u0002R3\u0010¤\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0002\u0010\u0097\u0002R%\u0010¥\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0000\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0002\u0010\u0097\u0002R)\u0010¦\u0002\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¦\u0002\u0010§\u0002\u001a\u0006\b¨\u0002\u0010©\u0002\"\u0006\bª\u0002\u0010«\u0002R\u001d\u0010¬\u0002\u001a\b\u0012\u0004\u0012\u00020 0\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0002\u0010\u00ad\u0002R\"\u0010®\u0002\u001a\b\u0012\u0004\u0012\u00020 0~8\u0006¢\u0006\u0010\n\u0006\b®\u0002\u0010¯\u0002\u001a\u0006\b°\u0002\u0010±\u0002R+\u0010²\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001e\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0002\u0010\u0097\u0002R\u001d\u0010³\u0002\u001a\b\u0012\u0004\u0012\u00020 0\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0002\u0010\u00ad\u0002R\u001d\u0010´\u0002\u001a\b\u0012\u0004\u0012\u00020 0\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0002\u0010\u00ad\u0002R \u0010¶\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010µ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0002\u0010·\u0002R,\u0010¸\u0002\u001a\u0017\u0012\u0004\u0012\u00020\u0006\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00180\u0082\u0001\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0002\u0010\u0097\u0002R\u001e\u0010¹\u0002\u001a\t\u0012\u0004\u0012\u00020\u00060µ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0002\u0010·\u0002R\u001b\u0010º\u0002\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0002\u0010\u0090\u0002R\u001d\u0010»\u0002\u001a\b\u0012\u0004\u0012\u00020 0\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0002\u0010\u00ad\u0002R+\u0010¼\u0002\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020 0\u001f\u0018\u00010\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0002\u0010\u00ad\u0002R+\u0010½\u0002\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00150\u001f\u0018\u00010\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0002\u0010\u00ad\u0002R\u0019\u0010¾\u0002\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0002\u0010¿\u0002R%\u0010À\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0002\u0010\u0097\u0002R\u001d\u0010Â\u0002\u001a\u00030Á\u00028\u0006¢\u0006\u0010\n\u0006\bÂ\u0002\u0010Ã\u0002\u001a\u0006\bÄ\u0002\u0010Å\u0002R&\u0010Æ\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030£\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0002\u0010\u0097\u0002R\u001b\u0010Ç\u0002\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0002\u0010\u0091\u0002R)\u0010È\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030Q0\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0002\u0010\u0097\u0002RQ\u0010É\u0002\u001a:\u0012\u0015\u0012\u00130\u0006¢\u0006\u000e\b\u0092\u0001\u0012\t\b\u0093\u0001\u0012\u0004\b\b(6\u0012\u0016\u0012\u00140\u0006¢\u0006\u000f\b\u0092\u0001\u0012\n\b\u0093\u0001\u0012\u0005\b\b(\u0094\u0001\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0002\u0010Ê\u0002Rj\u0010Ë\u0002\u001aS\u0012\u0016\u0012\u00140\u0006¢\u0006\u000f\b\u0092\u0001\u0012\n\b\u0093\u0001\u0012\u0005\b\b(\u0099\u0001\u0012\u0016\u0012\u00140\u0006¢\u0006\u000f\b\u0092\u0001\u0012\n\b\u0093\u0001\u0012\u0005\b\b(\u009a\u0001\u0012\u0016\u0012\u00140\u0015¢\u0006\u000f\b\u0092\u0001\u0012\n\b\u0093\u0001\u0012\u0005\b\b(\u009b\u0001\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0002\u0010Ì\u0002R&\u0010Í\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030¬\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0002\u0010\u0097\u0002R$\u0010Ï\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÎ\u0002\u0010qR\u001a\u0010Ñ\u0002\u001a\b\u0012\u0004\u0012\u00020 0~8F¢\u0006\b\u001a\u0006\bÐ\u0002\u0010±\u0002R\u001a\u0010Ó\u0002\u001a\b\u0012\u0004\u0012\u00020 0~8F¢\u0006\b\u001a\u0006\bÒ\u0002\u0010±\u0002R\u001a\u0010Õ\u0002\u001a\b\u0012\u0004\u0012\u00020 0~8F¢\u0006\b\u001a\u0006\bÔ\u0002\u0010±\u0002R&\u0010×\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020 0\u001f0~8F¢\u0006\b\u001a\u0006\bÖ\u0002\u0010±\u0002R&\u0010Ù\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00150\u001f0~8F¢\u0006\b\u001a\u0006\bØ\u0002\u0010±\u0002R\u0017\u0010Û\u0002\u001a\u00020\u00158@X\u0080\u0004¢\u0006\b\u001a\u0006\bÚ\u0002\u0010©\u0002¨\u0006Ý\u0002"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "", "parentBindsValue", "Lkotlinx/serialization/json/JsonElement;", "itemContext", "carouselContext", "", "itemListLiveJql", "collapsingContext", "collapsingContextName", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lkotlinx/serialization/json/JsonElement;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;)V", "instanceKey", "", "instanceLocals", "(Ljava/lang/String;)Ljava/util/Map;", "scope", "key", "lookupInstanceKey", "(Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Ljava/lang/String;)Ljava/lang/Object;", "value", "", "writeInstanceLocal", "(Ljava/lang/String;Ljava/lang/Object;)Z", "", "bumpKeyObservation", "(Ljava/lang/String;)V", "notifyChanged", "()V", "notifyJsonGraphChanged", "Lkotlinx/coroutines/flow/ItX6BnZf;", "", "", "dataProviderRevalidateRevisionsMutable", "()Lkotlinx/coroutines/flow/ItX6BnZf;", "dataProviderLoadingMutable", "mergedRoot", "clearStaleKeys", "bumpDataProviderDocumentEpoch", "previousRoot", "applySetJsonDataMergedRoot", "(Lkotlinx/serialization/json/JsonElement;ZZLkotlinx/serialization/json/JsonElement;)V", "oldRoot", "newRoot", "mergePreservedResolvedSubtree", "(Lkotlinx/serialization/json/JsonElement;Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonElement;", "applyPrimaryDocumentReplaced", "(ZZ)V", "prefix", "prefixHasArrayIndexSegment", "(Ljava/lang/String;)Z", "element", "parseJsonElement", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;)V", "placeholder", "normalizeToValuesKey", "(Ljava/lang/String;)Ljava/lang/String;", "containsValueKey", "lookupValue", "(Ljava/lang/String;)Ljava/lang/Object;", "path", "resolveJQL", "template", "", "depth", "resolveStringInternal", "(Ljava/lang/String;I)Ljava/lang/String;", "raw", "resolveLocalizedValue", "resolvePlaceholder", "resolvePlaceholderUntraced", "resolveFromJson", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;)Ljava/lang/Object;", "formatValue", "(Ljava/lang/Object;)Ljava/lang/String;", "putLocal", "(Ljava/lang/String;Ljava/lang/Object;)V", "Lkotlin/Pair;", "parseSprintParentItem", "(Ljava/lang/String;)Lkotlin/Pair;", "snapshotKey", "", "newArray", "stabilizeListItems", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "el", "listItemsFromBindingValue", "(Lkotlinx/serialization/json/JsonElement;)Ljava/util/List;", "dotPath", "jsonElementAtDotPath", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "data", "writeAtPath", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;)Z", "parseJsonElementNoLeafShortcut", "mergePathJsonContentGeneration", "parsePathSegments", "(Ljava/lang/String;)Ljava/util/List;", "segments", "deepSetElement", "(Lkotlinx/serialization/json/JsonElement;Ljava/util/List;Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonElement;", "Lcom/paytm/sprint/sdk/sdui/actions/SprintEventSink;", "resolveEventSink", "()Lcom/paytm/sprint/sdk/sdui/actions/SprintEventSink;", "nearestInstanceScope", "()Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "stop", "eventValuesBelow$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)Ljava/util/Map;", "eventValuesBelow", "notifyObservers$sprint_sdk_release", "notifyObservers", "instanceScopeCache$sprint_sdk_release", "()Ljava/util/Map;", "instanceScopeCache", StateTabSnapshotBuilder.GROUP_OTHER, "parentScopeIs$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)Z", "parentScopeIs", "parentScope$sprint_sdk_release", "parentScope", "instanceLocalSnapshot", "values", "setPropsIfChanged$sprint_sdk_release", "(Ljava/util/Map;)V", "setPropsIfChanged", "Lkotlinx/coroutines/flow/CWlPQz9u;", "observationForKey", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/CWlPQz9u;", "storeAt", "Lkotlinx/coroutines/H8UuVVi;", "registerPrefetchInFlight", "(Ljava/lang/String;)Lkotlinx/coroutines/H8UuVVi;", "prefetchInFlight", "skipReresolve", "completePrefetchInFlight", "(Ljava/lang/String;Z)V", "clearPrefetchInFlight", "clearAllPrefetchInFlight", "templateReferencesSection", "requestDataProviderRevalidation", DataTraceBuffer.STATUS_LOADING, "setDataProviderLoading", "jsonContentGeneration", "()I", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "lookupKind", "sink", "setDebugBindingTraceSink", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Function3;", "condition", "resolved", "result", "setDebugConditionTraceSink", "(Lkotlin/jvm/functions/Function3;)V", "emitUnresolvedTrace$sprint_sdk_release", "(Ljava/lang/String;Ljava/lang/String;)V", "emitUnresolvedTrace", "emitConditionTrace", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/paytm/sprint/sdk/delegates/SprintDataProvider;", "providers", "scopeId", "setLocalDataProviders", "(Ljava/util/Map;Ljava/lang/String;)V", "getLocalDataProvider", "(Ljava/lang/String;)Lcom/paytm/sprint/sdk/delegates/SprintDataProvider;", "getLocalDataProviderScopeId", "()Ljava/lang/String;", "Lcom/paytm/sprint/sdk/delegates/SprintCustomActionables;", "setLocalCustomActionables", "(Ljava/util/List;)V", "delegateKey", "getLocalCustomActionable", "(Ljava/lang/String;)Lcom/paytm/sprint/sdk/delegates/SprintCustomActionables;", "jsonString", "setJsonData", "(Ljava/lang/String;ZZ)V", "jsonElement", "(Lkotlinx/serialization/json/JsonElement;ZZ)V", "getJsonDocumentEpoch", "()J", "setValue", "setValues", "Lcom/paytm/sprint/sdk/sdui/state/DataSource;", "source", "setValueFromSource", "(Lcom/paytm/sprint/sdk/sdui/state/DataSource;Ljava/lang/String;Ljava/lang/Object;)V", "setValuesFromSource", "(Lcom/paytm/sprint/sdk/sdui/state/DataSource;Ljava/util/Map;)V", "T", "getValue", "resolveString", "containsKey", "", CJRConstants.KEY_KEYS, "()Ljava/util/Set;", "getValueForObservation", "getLocalBinding$sprint_sdk_release", "getLocalBinding", "clear", "getJsonRoot", "()Lkotlinx/serialization/json/JsonElement;", "getItemContext", "effectiveItemContextForItemPaths$sprint_sdk_release", "effectiveItemContextForItemPaths", "hops", "ancestorItemContext$sprint_sdk_release", "(I)Lkotlinx/serialization/json/JsonElement;", "ancestorItemContext", "getRootBindsValue", "getCarouselContext", "getCollapsingContext", "getCollapsingContextFor", "(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "defaultValue", "resolveJQLString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "resolveJQLInt", "(Ljava/lang/String;I)I", "resolveJQLBoolean", "(Ljava/lang/String;Z)Z", "resolveJQLList", "Lkotlinx/serialization/json/JsonArray;", "inlineData", "getListItems", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonArray;)Ljava/util/List;", "row", "readListRowTemplateTypeKey", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;)Ljava/lang/String;", "itemTypeKey", "itemTypeExpr", "resolveListRowTemplateKey", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "rows", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "itemTemplates", "itemTemplate", "keptListRowIndices", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;)Ljava/util/List;", "meta", "withCarouselContext", "(Lkotlinx/serialization/json/JsonElement;)Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "withCollapsingContext", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "listItemCount", "withLazyListScrollIndicatorContext", "(I)Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "itemData", "withItemContext", "Lcom/paytm/sprint/sdk/sdui/engine/ParentContextValues;", "parentContext", "withDeclaredParentContext", "(Lcom/paytm/sprint/sdk/sdui/engine/ParentContextValues;)Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "index", "count", "parent", "applyListRowIndices", "(IILcom/paytm/sprint/sdk/sdui/engine/BindsValue;)V", "mergeAtPath", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;)V", "namespace", "publishSectionContext", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;)V", "newItems", "appendToArrayAtPath", "(Ljava/lang/String;Ljava/util/List;)V", "resolveToJsonElement", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "Lkotlinx/serialization/json/JsonElement;", "Ljava/lang/String;", "rootScope", "LDb/AAnYcst;", "json", "LDb/AAnYcst;", "_values", "Ljava/util/Map;", "eventSink", "Lcom/paytm/sprint/sdk/sdui/actions/SprintEventSink;", "getEventSink", "setEventSink", "(Lcom/paytm/sprint/sdk/sdui/actions/SprintEventSink;)V", "Lcom/paytm/sprint/sdk/template/BundleInstance;", "bundleInstance", "Lcom/paytm/sprint/sdk/template/BundleInstance;", "getBundleInstance", "()Lcom/paytm/sprint/sdk/template/BundleInstance;", "setBundleInstance", "(Lcom/paytm/sprint/sdk/template/BundleInstance;)V", "_instanceLocals", "_instanceScopes", "isCallerView", "Z", "isCallerView$sprint_sdk_release", "()Z", "setCallerView$sprint_sdk_release", "(Z)V", "_observation", "Lkotlinx/coroutines/flow/ItX6BnZf;", "observation", "Lkotlinx/coroutines/flow/CWlPQz9u;", "getObservation", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "_keyObservationRevisions", "_jsonGraphRevision", "_sectionEpoch", "", "_sectionNamespaces", "Ljava/util/Set;", "_prefetchInFlight", "_jsonParsedKeys", "_jsonRoot", "_documentReplaceEpoch", "_dataProviderRevalidateRevisions", "_dataProviderLoading", "_jsonContentGeneration", "I", "_ownJqlCache", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderCache;", "dataProviderCache", "Lcom/paytm/sprint/sdk/sdui/engine/DataProviderCache;", "getDataProviderCache", "()Lcom/paytm/sprint/sdk/sdui/engine/DataProviderCache;", "localDataProvidersByKey", "localDataProviderScopeId", "_listSnapshots", "_debugBindingTraceSink", "Lkotlin/jvm/functions/Function2;", "_debugConditionTraceSink", "Lkotlin/jvm/functions/Function3;", "localCustomActionablesByKey", "get_jqlCache", "_jqlCache", "getJsonGraphRevision", "jsonGraphRevision", "getSectionEpoch", "sectionEpoch", "getDocumentReplaceEpochFlow", "documentReplaceEpochFlow", "getDataProviderRevalidationRevisionsFlow", "dataProviderRevalidationRevisionsFlow", "getDataProviderLoadingFlow", "dataProviderLoadingFlow", "isConditionTraceEnabled$sprint_sdk_release", "isConditionTraceEnabled", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BindsValue {
    private static final String EVENT_PREFIX = "event.";
    public static final String LOCAL_PREFIX = "local.";
    private static final int MAX_I18N_RESOLVE_DEPTH = 3;
    public static final String PROPS_PREFIX = "props.";
    private final kotlinx.coroutines.flow.ItX6BnZf _dataProviderLoading;
    private final kotlinx.coroutines.flow.ItX6BnZf _dataProviderRevalidateRevisions;
    private Function2<? super String, ? super String, Unit> _debugBindingTraceSink;
    private Function3<? super String, ? super String, ? super Boolean, Unit> _debugConditionTraceSink;
    private final kotlinx.coroutines.flow.ItX6BnZf _documentReplaceEpoch;
    private final Map<String, Map<String, Object>> _instanceLocals;
    private final Map<String, BindsValue> _instanceScopes;
    private int _jsonContentGeneration;
    private final kotlinx.coroutines.flow.ItX6BnZf _jsonGraphRevision;
    private final Set<String> _jsonParsedKeys;
    private JsonElement _jsonRoot;
    private final Map<String, kotlinx.coroutines.flow.ItX6BnZf> _keyObservationRevisions;
    private final Map<String, List<JsonElement>> _listSnapshots;
    private final kotlinx.coroutines.flow.ItX6BnZf _observation;
    private final Map<String, Object> _ownJqlCache;
    private final Map<String, kotlinx.coroutines.H8UuVVi> _prefetchInFlight;
    private final kotlinx.coroutines.flow.ItX6BnZf _sectionEpoch;
    private final Set<String> _sectionNamespaces;
    private final Map<String, Object> _values;
    private BundleInstance bundleInstance;
    private final JsonElement carouselContext;
    private final JsonElement collapsingContext;
    private final String collapsingContextName;
    private final DataProviderCache dataProviderCache;
    private SprintEventSink eventSink;
    private boolean isCallerView;
    private final JsonElement itemContext;
    private final String itemListLiveJql;
    private final Db.AAnYcst json;
    private Map<String, ? extends SprintCustomActionables> localCustomActionablesByKey;
    private String localDataProviderScopeId;
    private Map<String, ? extends SprintDataProvider> localDataProvidersByKey;
    private final kotlinx.coroutines.flow.CWlPQz9u observation;
    private final BindsValue parentBindsValue;
    private final BindsValue rootScope;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex UNRESOLVED_BINDING_PLACEHOLDER = new Regex("\\{[^}]+\\}");

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u000eJ\"\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/BindsValue$Companion;", "", "<init>", "()V", "PROPS_PREFIX", "", "LOCAL_PREFIX", "EVENT_PREFIX", "MAX_I18N_RESOLVE_DEPTH", "", "UNRESOLVED_BINDING_PLACEHOLDER", "Lkotlin/text/Regex;", "sanitizeResolvedDiscriminator", "resolved", "sanitizeResolvedDiscriminator$sprint_sdk_release", "liveJqlForListRow", "itemsPathTemplate", "rowIndex", "inlineData", "Lkotlinx/serialization/json/JsonArray;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String liveJqlForListRow(String itemsPathTemplate, int rowIndex, JsonArray inlineData) {
            Intrinsics.checkNotNullParameter(itemsPathTemplate, "itemsPathTemplate");
            if (inlineData != null) {
                return null;
            }
            return liveJqlForListRow(itemsPathTemplate, rowIndex);
        }

        public final String sanitizeResolvedDiscriminator$sprint_sdk_release(String resolved) {
            Intrinsics.checkNotNullParameter(resolved, "resolved");
            String string = StringsKt.trim((CharSequence) resolved).toString();
            if (string.length() == 0 || Intrinsics.areEqual(string, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL) || BindsValue.UNRESOLVED_BINDING_PLACEHOLDER.containsMatchIn(string)) {
                return null;
            }
            return string;
        }

        private Companion() {
        }

        public final String liveJqlForListRow(String itemsPathTemplate, int rowIndex) {
            Intrinsics.checkNotNullParameter(itemsPathTemplate, "itemsPathTemplate");
            String string = StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(itemsPathTemplate, (CharSequence) "{"), (CharSequence) "}")).toString();
            if (!StringsKt.startsWith$default(string, "$", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string, '[', false, 2, (Object) null)) {
                return null;
            }
            return string + "[" + rowIndex + "]";
        }
    }

    public BindsValue() {
        this(null, null, null, null, null, null, 63, null);
    }

    private final void applyPrimaryDocumentReplaced(boolean clearStaleKeys, boolean bumpDataProviderDocumentEpoch) {
        if (clearStaleKeys && bumpDataProviderDocumentEpoch) {
            BindsValue rootScope = getRootScope();
            kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = rootScope._documentReplaceEpoch;
            itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
            rootScope.dataProviderCache.clear();
            rootScope.clearAllPrefetchInFlight();
        }
    }

    private final void applySetJsonDataMergedRoot(JsonElement mergedRoot, boolean clearStaleKeys, boolean bumpDataProviderDocumentEpoch, JsonElement previousRoot) {
        this._jsonRoot = mergedRoot;
        if (clearStaleKeys) {
            Iterator<T> it2 = this._jsonParsedKeys.iterator();
            while (it2.hasNext()) {
                this._values.remove((String) it2.next());
            }
            this._jsonParsedKeys.clear();
            this._listSnapshots.clear();
        }
        parseJsonElement(mergedRoot, "");
        get_jqlCache().clear();
        applyPrimaryDocumentReplaced(clearStaleKeys, bumpDataProviderDocumentEpoch);
        this._jsonContentGeneration++;
        if (clearStaleKeys || BindsValueKt.jsonGraphShouldBumpForStateMerge$default(previousRoot, mergedRoot, null, 4, null)) {
            notifyJsonGraphChanged();
        }
        notifyChanged();
    }

    private final void bumpKeyObservation(String key) {
        Map<String, kotlinx.coroutines.flow.ItX6BnZf> map = getRootScope()._keyObservationRevisions;
        if (map == null) {
            return;
        }
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a = map.get(key);
        if (itX6BnZfEszJ2B0a == null) {
            itX6BnZfEszJ2B0a = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(0L);
            map.put(key, itX6BnZfEszJ2B0a);
        }
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = itX6BnZfEszJ2B0a;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    private final boolean containsValueKey(String key) {
        if (this._values.containsKey(key)) {
            return true;
        }
        BindsValue bindsValue = this.parentBindsValue;
        return bindsValue != null && bindsValue.containsValueKey(key);
    }

    private final kotlinx.coroutines.flow.ItX6BnZf dataProviderLoadingMutable() {
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this._dataProviderLoading;
        if (itX6BnZf != null) {
            return itX6BnZf;
        }
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf2 = getRootScope()._dataProviderLoading;
        Intrinsics.checkNotNull(itX6BnZf2);
        return itX6BnZf2;
    }

    private final kotlinx.coroutines.flow.ItX6BnZf dataProviderRevalidateRevisionsMutable() {
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this._dataProviderRevalidateRevisions;
        if (itX6BnZf != null) {
            return itX6BnZf;
        }
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf2 = getRootScope()._dataProviderRevalidateRevisions;
        Intrinsics.checkNotNull(itX6BnZf2);
        return itX6BnZf2;
    }

    private final JsonElement deepSetElement(JsonElement element, List<String> segments, JsonElement value) {
        JsonElement jsonElementDeepSetElement;
        String str = (String) CollectionsKt.first((List) segments);
        if (segments.size() == 1) {
            if (!StringsKt.startsWith$default(str, "[", false, 2, (Object) null)) {
                JsonObject jsonObject = element instanceof JsonObject ? (JsonObject) element : null;
                if (jsonObject == null) {
                    jsonObject = new JsonObject(MapsKt.emptyMap());
                }
                return new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to(str, value)));
            }
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.removeSurrounding(str, (CharSequence) "[", (CharSequence) "]"));
            if (intOrNull != null) {
                int iIntValue = intOrNull.intValue();
                JsonArray jsonArray = element instanceof JsonArray ? (JsonArray) element : null;
                if (jsonArray != null && iIntValue >= 0 && iIntValue < jsonArray.size()) {
                    List mutableList = CollectionsKt.toMutableList((Collection) jsonArray);
                    mutableList.set(iIntValue, value);
                    return new JsonArray(mutableList);
                }
            }
            return null;
        }
        List<String> listDrop = CollectionsKt.drop(segments, 1);
        if (!StringsKt.startsWith$default(str, "[", false, 2, (Object) null)) {
            JsonObject jsonObject2 = element instanceof JsonObject ? (JsonObject) element : null;
            if (jsonObject2 == null) {
                jsonObject2 = new JsonObject(MapsKt.emptyMap());
            }
            JsonElement jsonObject3 = (JsonElement) jsonObject2.get(str);
            if (jsonObject3 == null) {
                jsonObject3 = new JsonObject(MapsKt.emptyMap());
            }
            JsonElement jsonElementDeepSetElement2 = deepSetElement(jsonObject3, listDrop, value);
            if (jsonElementDeepSetElement2 == null) {
                return null;
            }
            return new JsonObject(MapsKt.plus(jsonObject2, TuplesKt.to(str, jsonElementDeepSetElement2)));
        }
        Integer intOrNull2 = StringsKt.toIntOrNull(StringsKt.removeSurrounding(str, (CharSequence) "[", (CharSequence) "]"));
        if (intOrNull2 != null) {
            int iIntValue2 = intOrNull2.intValue();
            JsonArray jsonArray2 = element instanceof JsonArray ? (JsonArray) element : null;
            if (jsonArray2 == null || iIntValue2 < 0 || iIntValue2 >= jsonArray2.size() || (jsonElementDeepSetElement = deepSetElement(jsonArray2.get(iIntValue2), listDrop, value)) == null) {
                return null;
            }
            List mutableList2 = CollectionsKt.toMutableList((Collection) jsonArray2);
            mutableList2.set(iIntValue2, jsonElementDeepSetElement);
            return new JsonArray(mutableList2);
        }
        return null;
    }

    private final String formatValue(Object value) {
        if (value == null) {
            return "";
        }
        if (value instanceof String) {
            return (String) value;
        }
        if (value instanceof Number) {
            return ((Number) value).toString();
        }
        if (value instanceof Boolean) {
            return String.valueOf(((Boolean) value).booleanValue());
        }
        if (value instanceof List) {
            return CollectionsKt.joinToString$default(CollectionsKt.filterNotNull((Iterable) value), ", ", null, null, 0, null, null, 62, null);
        }
        if (value instanceof JsonPrimitive) {
            return ((JsonPrimitive) value).dUI84();
        }
        if (!(value instanceof JsonArray)) {
            return value instanceof JsonObject ? ((JsonObject) value).toString() : value.toString();
        }
        Iterable<JsonElement> iterable = (Iterable) value;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (JsonElement jsonElement : iterable) {
            arrayList.add(jsonElement instanceof JsonPrimitive ? ((JsonPrimitive) jsonElement).dUI84() : jsonElement.toString());
        }
        return CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null);
    }

    private final Map<String, Object> get_jqlCache() {
        Map<String, Object> map;
        BindsValue bindsValue = this.parentBindsValue;
        return (bindsValue == null || (map = bindsValue.get_jqlCache()) == null) ? this._ownJqlCache : map;
    }

    private final Map<String, Object> instanceLocals(String instanceKey) {
        Map<String, Map<String, Object>> map = getRootScope()._instanceLocals;
        Intrinsics.checkNotNull(map);
        Map<String, Object> linkedHashMap = map.get(instanceKey);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            map.put(instanceKey, linkedHashMap);
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(Db.N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        Json.dUI84(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    private final JsonElement jsonElementAtDotPath(JsonElement element, String dotPath) {
        Integer intOrNull;
        if (dotPath.length() == 0) {
            return element;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) dotPath, new String[]{"."}, false, 0, 6, (Object) null);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        for (String str : arrayList) {
            if (element instanceof JsonObject) {
                element = (JsonElement) ((JsonObject) element).get(str);
            } else if (!(element instanceof JsonArray) || (intOrNull = StringsKt.toIntOrNull(str)) == null || intOrNull.intValue() < 0) {
                element = null;
            } else {
                JsonArray jsonArray = (JsonArray) element;
                if (intOrNull.intValue() < jsonArray.size()) {
                    element = jsonArray.get(intOrNull.intValue());
                } else {
                    element = null;
                }
            }
            if (element == null) {
                return null;
            }
        }
        return element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<JsonElement> listItemsFromBindingValue(JsonElement el2) {
        if (el2 instanceof JsonArray) {
            return CollectionsKt.toList((Iterable) el2);
        }
        if (!(el2 instanceof JsonPrimitive)) {
            return CollectionsKt.emptyList();
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) el2;
        if (!jsonPrimitive.qLLw0g()) {
            return CollectionsKt.emptyList();
        }
        String string = StringsKt.trim((CharSequence) jsonPrimitive.dUI84()).toString();
        if (!StringsKt.startsWith$default(string, "$", false, 2, (Object) null)) {
            return CollectionsKt.emptyList();
        }
        JsonElement jsonRoot = getRootScope().getJsonRoot();
        if (jsonRoot == null) {
            return CollectionsKt.emptyList();
        }
        Object objResolve = JQLUtils.INSTANCE.resolve(jsonRoot, string, null);
        if (objResolve instanceof JsonArray) {
            return CollectionsKt.toList((Iterable) objResolve);
        }
        if (!(objResolve instanceof List)) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) objResolve) {
            if (obj instanceof JsonElement) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final Object lookupInstanceKey(BindsValue scope, String key) {
        BundleInstance bundleInstance = scope.bundleInstance;
        if (bundleInstance == null) {
            return null;
        }
        if (StringsKt.startsWith$default(key, PROPS_PREFIX, false, 2, (Object) null)) {
            return scope._values.get(key);
        }
        Map<String, Object> mapInstanceLocals = instanceLocals(bundleInstance.getInstanceKey());
        return mapInstanceLocals.containsKey(key) ? mapInstanceLocals.get(key) : bundleInstance.localDefault(key);
    }

    private final Object lookupValue(String key) {
        if (this._values.containsKey(key)) {
            return this._values.get(key);
        }
        BindsValue bindsValue = this.parentBindsValue;
        if (bindsValue != null) {
            return bindsValue.lookupValue(key);
        }
        return null;
    }

    private final void mergePathJsonContentGeneration() {
        this._jsonContentGeneration++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final JsonElement mergePreservedResolvedSubtree(JsonElement oldRoot, JsonElement newRoot) {
        if (!(oldRoot instanceof JsonObject) || !(newRoot instanceof JsonObject)) {
            return newRoot;
        }
        Object obj = ((JsonObject) oldRoot).get("resolved");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject == null) {
            return newRoot;
        }
        Object obj2 = ((JsonObject) newRoot).get("resolved");
        JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
        if (jsonObject2 != null) {
            jsonObject = new JsonObject(MapsKt.plus(jsonObject, jsonObject2));
        }
        return new JsonObject(MapsKt.plus((Map) newRoot, TuplesKt.to("resolved", jsonObject)));
    }

    private final String normalizeToValuesKey(String placeholder) {
        String string = StringsKt.trim((CharSequence) StringsKt.removePrefix(StringsKt.removePrefix(placeholder, (CharSequence) "$."), (CharSequence) "$")).toString();
        if (string.length() == 0 || StringsKt.contains$default((CharSequence) string, '*', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string, '?', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string, '@', false, 2, (Object) null)) {
            return null;
        }
        if (StringsKt.contains$default((CharSequence) string, '[', false, 2, (Object) null) && !new Regex("\\[\\d+]").containsMatchIn(string)) {
            return null;
        }
        String strReplace = new Regex("\\[(\\d+)]").replace(string, ".$1");
        if (StringsKt.contains$default((CharSequence) strReplace, '[', false, 2, (Object) null)) {
            return null;
        }
        return strReplace;
    }

    private final void notifyChanged() {
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this._observation;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    private final void notifyJsonGraphChanged() {
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = getRootScope()._jsonGraphRevision;
        itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void parseJsonElement(JsonElement element, String prefix) {
        Object objValueOf;
        if (element instanceof JsonObject) {
            Iterator<T> it2 = ((JsonObject) element).entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                if (prefix.length() != 0) {
                    str = prefix + "." + str;
                }
                parseJsonElement(jsonElement, str);
            }
            return;
        }
        if (element instanceof JsonArray) {
            if (prefix.length() > 0) {
                this._values.put(prefix, element);
                this._jsonParsedKeys.add(prefix);
            }
            int i10 = 0;
            for (Object obj : (Iterable) element) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                parseJsonElement((JsonElement) obj, prefix.length() == 0 ? String.valueOf(i10) : prefix + "." + i10);
                i10 = i11;
            }
            return;
        }
        if (!(element instanceof JsonPrimitive)) {
            if (!Intrinsics.areEqual(element, JsonNull.INSTANCE) || prefix.length() <= 0) {
                return;
            }
            this._values.put(prefix, null);
            this._jsonParsedKeys.add(prefix);
            return;
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) element;
        if (jsonPrimitive.qLLw0g()) {
            objValueOf = jsonPrimitive.dUI84();
        } else if (Db.JQAVH.osx7Pl0E(jsonPrimitive) != null) {
            objValueOf = Boolean.valueOf(Db.JQAVH.ivfTYNl(jsonPrimitive));
        } else if (Db.JQAVH.uTIfLNK0(jsonPrimitive) != null) {
            objValueOf = Integer.valueOf(Db.JQAVH.q1ORKN(jsonPrimitive));
        } else if (Db.JQAVH.qLLw0g(jsonPrimitive) != null) {
            objValueOf = Float.valueOf(Db.JQAVH.zPJpxWz(jsonPrimitive));
        } else {
            objValueOf = Db.JQAVH.rjljd6i(jsonPrimitive) != null ? Double.valueOf(Db.JQAVH.oZ7qYn(jsonPrimitive)) : jsonPrimitive.dUI84();
        }
        this._values.put(prefix, objValueOf);
        this._jsonParsedKeys.add(prefix);
        if (prefix.length() <= 0 || prefixHasArrayIndexSegment(prefix)) {
            return;
        }
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(prefix, '.', (String) null, 2, (Object) null);
        this._values.put(strSubstringAfterLast$default, objValueOf);
        this._jsonParsedKeys.add(strSubstringAfterLast$default);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void parseJsonElementNoLeafShortcut(JsonElement element, String prefix) {
        Object objValueOf;
        if (element instanceof JsonObject) {
            Iterator<T> it2 = ((JsonObject) element).entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                if (prefix.length() != 0) {
                    str = prefix + "." + str;
                }
                parseJsonElementNoLeafShortcut(jsonElement, str);
            }
            return;
        }
        if (!(element instanceof JsonArray)) {
            if (!(element instanceof JsonPrimitive)) {
                if (!Intrinsics.areEqual(element, JsonNull.INSTANCE) || prefix.length() <= 0) {
                    return;
                }
                this._values.put(prefix, null);
                this._jsonParsedKeys.add(prefix);
                return;
            }
            JsonPrimitive jsonPrimitive = (JsonPrimitive) element;
            if (jsonPrimitive.qLLw0g()) {
                objValueOf = jsonPrimitive.dUI84();
            } else if (Db.JQAVH.osx7Pl0E(jsonPrimitive) != null) {
                objValueOf = Boolean.valueOf(Db.JQAVH.ivfTYNl(jsonPrimitive));
            } else if (Db.JQAVH.uTIfLNK0(jsonPrimitive) != null) {
                objValueOf = Integer.valueOf(Db.JQAVH.q1ORKN(jsonPrimitive));
            } else if (Db.JQAVH.qLLw0g(jsonPrimitive) != null) {
                objValueOf = Float.valueOf(Db.JQAVH.zPJpxWz(jsonPrimitive));
            } else {
                objValueOf = Db.JQAVH.rjljd6i(jsonPrimitive) != null ? Double.valueOf(Db.JQAVH.oZ7qYn(jsonPrimitive)) : jsonPrimitive.dUI84();
            }
            this._values.put(prefix, objValueOf);
            this._jsonParsedKeys.add(prefix);
            return;
        }
        if (prefix.length() > 0) {
            this._values.put(prefix, element);
            this._jsonParsedKeys.add(prefix);
        }
        int i10 = 0;
        for (Object obj : (Iterable) element) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            parseJsonElementNoLeafShortcut((JsonElement) obj, prefix.length() == 0 ? String.valueOf(i10) : prefix + "." + i10);
            i10 = i11;
        }
    }

    private final List<String> parsePathSegments(String dotPath) {
        int iIndexOf$default;
        ArrayList arrayList = new ArrayList();
        List listSplit$default = StringsKt.split$default((CharSequence) dotPath, new String[]{"."}, false, 0, 6, (Object) null);
        ArrayList<String> arrayList2 = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        for (String str : arrayList2) {
            int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str, '[', 0, false, 6, (Object) null);
            if (iIndexOf$default2 < 0) {
                arrayList.add(str);
            } else {
                if (iIndexOf$default2 > 0) {
                    String strSubstring = str.substring(0, iIndexOf$default2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    arrayList.add(strSubstring);
                }
                String strSubstring2 = str.substring(iIndexOf$default2);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String strSubstring3 = strSubstring2;
                while (strSubstring3.length() > 0 && (iIndexOf$default = StringsKt.indexOf$default((CharSequence) strSubstring3, ']', 0, false, 6, (Object) null)) >= 0) {
                    int i10 = iIndexOf$default + 1;
                    String strSubstring4 = strSubstring3.substring(0, i10);
                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                    arrayList.add(strSubstring4);
                    strSubstring3 = strSubstring3.substring(i10);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                }
            }
        }
        return arrayList;
    }

    private final Pair<Integer, String> parseSprintParentItem(String placeholder) {
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removePrefix(placeholder, (CharSequence) "$"), new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.isEmpty()) {
            return null;
        }
        int i10 = 0;
        if (!Intrinsics.areEqual(listSplit$default.get(0), BindsValueKt.SPRINT_PARENT_ITEM_KEYWORD)) {
            return null;
        }
        int i11 = 0;
        while (i10 < listSplit$default.size() && Intrinsics.areEqual(listSplit$default.get(i10), BindsValueKt.SPRINT_PARENT_ITEM_KEYWORD)) {
            i11++;
            i10++;
        }
        return TuplesKt.to(Integer.valueOf(i11), CollectionsKt.joinToString$default(listSplit$default.subList(i10, listSplit$default.size()), ".", null, null, 0, null, null, 62, null));
    }

    private final boolean prefixHasArrayIndexSegment(String prefix) {
        List<String> listSplit$default = StringsKt.split$default((CharSequence) prefix, new char[]{'.'}, false, 0, 6, (Object) null);
        if ((listSplit$default instanceof Collection) && listSplit$default.isEmpty()) {
            return false;
        }
        for (String str : listSplit$default) {
            if (str.length() > 0) {
                for (int i10 = 0; i10 < str.length(); i10++) {
                    if (Character.isDigit(str.charAt(i10))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    private final void putLocal(String key, Object value) {
        this._values.put(key, value);
        notifyChanged();
        bumpKeyObservation(key);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    private final Object resolveFromJson(JsonElement element, String path) {
        Integer intOrNull;
        if (path.length() == 0) {
            return element;
        }
        for (String str : StringsKt.split$default((CharSequence) path, new String[]{"."}, false, 0, 6, (Object) null)) {
            if (element instanceof JsonObject) {
                element = (JsonElement) ((JsonObject) element).get(str);
            } else if (!(element instanceof JsonArray) || (intOrNull = StringsKt.toIntOrNull(str)) == null || intOrNull.intValue() < 0) {
                element = null;
            } else {
                JsonArray jsonArray = (JsonArray) element;
                if (intOrNull.intValue() < jsonArray.size()) {
                    element = jsonArray.get(intOrNull.intValue());
                } else {
                    element = null;
                }
            }
            if (element == null) {
                break;
            }
        }
        if (!(element instanceof JsonPrimitive)) {
            if ((element instanceof JsonArray) || (element instanceof JsonObject)) {
                return element;
            }
            if (element == null) {
                return null;
            }
            return element.toString();
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) element;
        if (jsonPrimitive.qLLw0g()) {
            return jsonPrimitive.dUI84();
        }
        if (Db.JQAVH.osx7Pl0E(jsonPrimitive) != null) {
            return Boolean.valueOf(Db.JQAVH.ivfTYNl(jsonPrimitive));
        }
        if (Db.JQAVH.uTIfLNK0(jsonPrimitive) != null) {
            return Integer.valueOf(Db.JQAVH.q1ORKN(jsonPrimitive));
        }
        return Db.JQAVH.rjljd6i(jsonPrimitive) != null ? Double.valueOf(Db.JQAVH.oZ7qYn(jsonPrimitive)) : jsonPrimitive.dUI84();
    }

    private final Object resolveJQL(String path) {
        JsonElement jsonRoot = getJsonRoot();
        if (jsonRoot == null) {
            return null;
        }
        return JQLUtils.INSTANCE.resolve(jsonRoot, path, get_jqlCache());
    }

    public static /* synthetic */ boolean resolveJQLBoolean$default(BindsValue bindsValue, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return bindsValue.resolveJQLBoolean(str, z10);
    }

    public static /* synthetic */ int resolveJQLInt$default(BindsValue bindsValue, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return bindsValue.resolveJQLInt(str, i10);
    }

    public static /* synthetic */ String resolveJQLString$default(BindsValue bindsValue, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        return bindsValue.resolveJQLString(str, str2);
    }

    private final String resolveLocalizedValue(String raw) {
        return SprintLocalizationDelegateKt.resolveI18nReference(raw, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindsValue.resolveLocalizedValue$lambda$26((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String resolveLocalizedValue$lambda$26(String key) {
        SprintLocalizationDelegate localizationDelegate;
        Intrinsics.checkNotNullParameter(key, "key");
        SprintConfig config = SprintSDK.INSTANCE.getConfig();
        if (config == null || (localizationDelegate = config.getLocalizationDelegate()) == null) {
            return null;
        }
        return localizationDelegate.resolveLocalizedString(key);
    }

    private final String resolvePlaceholderUntraced(String placeholder) {
        BindsValue bindsValueNearestInstanceScope;
        String str;
        Object objResolve;
        JsonElement collapsingContextFor;
        Object localBinding$sprint_sdk_release;
        if ((StringsKt.startsWith$default(placeholder, PROPS_PREFIX, false, 2, (Object) null) || StringsKt.startsWith$default(placeholder, LOCAL_PREFIX, false, 2, (Object) null)) && (bindsValueNearestInstanceScope = nearestInstanceScope()) != null) {
            return formatValue(lookupInstanceKey(bindsValueNearestInstanceScope, placeholder));
        }
        if (Intrinsics.areEqual(placeholder, TooltipItemAddressModel.TYPE_ITEM) || Intrinsics.areEqual(placeholder, "$item")) {
            JsonElement jsonElementEffectiveItemContextForItemPaths$sprint_sdk_release = effectiveItemContextForItemPaths$sprint_sdk_release();
            return jsonElementEffectiveItemContextForItemPaths$sprint_sdk_release == null ? "" : formatValue(jsonElementEffectiveItemContextForItemPaths$sprint_sdk_release);
        }
        if (StringsKt.startsWith$default(placeholder, "item.", false, 2, (Object) null) || StringsKt.startsWith$default(placeholder, "$item.", false, 2, (Object) null)) {
            if (StringsKt.startsWith$default(placeholder, "$item.", false, 2, (Object) null)) {
                str = "item." + StringsKt.removePrefix(placeholder, (CharSequence) "$item.");
            } else {
                str = placeholder;
            }
            String strTryResolveItemComparisonPlaceholder = ExpressionEvaluator.INSTANCE.tryResolveItemComparisonPlaceholder(str, this);
            if (strTryResolveItemComparisonPlaceholder != null) {
                return strTryResolveItemComparisonPlaceholder;
            }
            String strRemovePrefix = StringsKt.removePrefix(StringsKt.removePrefix(placeholder, (CharSequence) "item."), (CharSequence) "$item.");
            JsonElement jsonElementEffectiveItemContextForItemPaths$sprint_sdk_release2 = effectiveItemContextForItemPaths$sprint_sdk_release();
            return jsonElementEffectiveItemContextForItemPaths$sprint_sdk_release2 == null ? "" : formatValue(resolveFromJson(jsonElementEffectiveItemContextForItemPaths$sprint_sdk_release2, strRemovePrefix));
        }
        Pair<Integer, String> sprintParentItem = parseSprintParentItem(placeholder);
        if (sprintParentItem != null) {
            int iIntValue = sprintParentItem.component1().intValue();
            String strComponent2 = sprintParentItem.component2();
            String strTryResolveSprintParentItemComparisonPlaceholder = ExpressionEvaluator.INSTANCE.tryResolveSprintParentItemComparisonPlaceholder(StringsKt.removePrefix(placeholder, (CharSequence) "$"), this);
            if (strTryResolveSprintParentItemComparisonPlaceholder != null) {
                return strTryResolveSprintParentItemComparisonPlaceholder;
            }
            JsonElement jsonElementAncestorItemContext$sprint_sdk_release = ancestorItemContext$sprint_sdk_release(iIntValue);
            if (jsonElementAncestorItemContext$sprint_sdk_release == null) {
                return "";
            }
            return strComponent2.length() == 0 ? formatValue(jsonElementAncestorItemContext$sprint_sdk_release) : formatValue(resolveFromJson(jsonElementAncestorItemContext$sprint_sdk_release, strComponent2));
        }
        if (StringsKt.startsWith$default(placeholder, "carousel.", false, 2, (Object) null) || StringsKt.startsWith$default(placeholder, "$carousel.", false, 2, (Object) null)) {
            String strRemovePrefix2 = StringsKt.removePrefix(StringsKt.removePrefix(placeholder, (CharSequence) "carousel."), (CharSequence) "$carousel.");
            JsonElement carouselContext = getCarouselContext();
            return carouselContext == null ? "" : formatValue(resolveFromJson(carouselContext, strRemovePrefix2));
        }
        if (StringsKt.startsWith$default(placeholder, "collapsing.", false, 2, (Object) null) || StringsKt.startsWith$default(placeholder, "$collapsing.", false, 2, (Object) null)) {
            String strRemovePrefix3 = StringsKt.removePrefix(StringsKt.removePrefix(placeholder, (CharSequence) "collapsing."), (CharSequence) "$collapsing.");
            JsonElement collapsingContext = getCollapsingContext();
            return collapsingContext == null ? "" : formatValue(resolveFromJson(collapsingContext, strRemovePrefix3));
        }
        if (StringsKt.startsWith$default(placeholder, "$", false, 2, (Object) null)) {
            if (StringsKt.contains$default((CharSequence) placeholder, (CharSequence) "{", false, 2, (Object) null)) {
                return "";
            }
            JsonElement jsonRoot = getJsonRoot();
            if (jsonRoot != null) {
                return formatValue(JQLUtils.INSTANCE.resolve(jsonRoot, placeholder, get_jqlCache()));
            }
        }
        String strNormalizeToValuesKey = normalizeToValuesKey(placeholder);
        if (strNormalizeToValuesKey != null && containsValueKey(strNormalizeToValuesKey)) {
            return formatValue(lookupValue(strNormalizeToValuesKey));
        }
        Object obj = this._values.get(placeholder);
        if (obj != null) {
            return formatValue(obj);
        }
        BindsValue bindsValue = this.parentBindsValue;
        if (bindsValue != null && (localBinding$sprint_sdk_release = bindsValue.getLocalBinding$sprint_sdk_release(placeholder)) != null) {
            return formatValue(localBinding$sprint_sdk_release);
        }
        if (StringsKt.contains$default((CharSequence) placeholder, (CharSequence) ".", false, 2, (Object) null) && !StringsKt.startsWith$default(placeholder, "$", false, 2, (Object) null) && !StringsKt.startsWith$default(placeholder, "item.", false, 2, (Object) null) && !StringsKt.startsWith$default(placeholder, BindsValueKt.SPRINT_PARENT_ITEM_KEYWORD, false, 2, (Object) null) && !StringsKt.startsWith$default(placeholder, "carousel.", false, 2, (Object) null) && !StringsKt.startsWith$default(placeholder, "collapsing.", false, 2, (Object) null) && !StringsKt.startsWith$default(placeholder, "sprintuistate.", false, 2, (Object) null) && !StringsKt.startsWith$default(placeholder, "user_pref.", false, 2, (Object) null) && (collapsingContextFor = getCollapsingContextFor(StringsKt.substringBefore$default(placeholder, '.', (String) null, 2, (Object) null))) != null) {
            return formatValue(resolveFromJson(collapsingContextFor, StringsKt.substringAfter$default(placeholder, '.', (String) null, 2, (Object) null)));
        }
        if (StringsKt.contains$default((CharSequence) placeholder, (CharSequence) ".", false, 2, (Object) null) && !StringsKt.startsWith$default(placeholder, "$", false, 2, (Object) null) && !StringsKt.startsWith$default(placeholder, "carousel.", false, 2, (Object) null) && !StringsKt.startsWith$default(placeholder, "collapsing.", false, 2, (Object) null) && !StringsKt.startsWith$default(placeholder, "sprintuistate.", false, 2, (Object) null) && !StringsKt.startsWith$default(placeholder, "user_pref.", false, 2, (Object) null)) {
            String str2 = "$." + placeholder;
            JsonElement jsonRoot2 = getJsonRoot();
            if (jsonRoot2 != null && (objResolve = JQLUtils.INSTANCE.resolve(jsonRoot2, str2, get_jqlCache())) != null) {
                return formatValue(objResolve);
            }
        }
        return "{" + placeholder + "}";
    }

    private final String resolveStringInternal(String template, int depth) {
        if (StringsKt.contains$default((CharSequence) template, (CharSequence) "{{", false, 2, (Object) null)) {
            template = ExpressionEvaluator.INSTANCE.resolveTemplates(template, this, (String) null);
        }
        String strReplace$default = template;
        for (MatchResult matchResult : Regex.findAll$default(new Regex("\\{([^}]+)\\}"), template, 0, 2, null)) {
            strReplace$default = StringsKt.replace$default(strReplace$default, matchResult.getValue(), resolvePlaceholder(matchResult.getGroupValues().get(1)), false, 4, (Object) null);
        }
        if (depth < 3 && StringsKt.startsWith$default(strReplace$default, SprintLocalizationDelegateKt.I18N_PREFIX, false, 2, (Object) null)) {
            String strResolveLocalizedValue = resolveLocalizedValue(strReplace$default);
            if (!Intrinsics.areEqual(strResolveLocalizedValue, strReplace$default)) {
                return resolveStringInternal(strResolveLocalizedValue, depth + 1);
            }
        }
        return strReplace$default;
    }

    public static /* synthetic */ void setJsonData$default(BindsValue bindsValue, String str, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        bindsValue.setJsonData(str, z10, z11);
    }

    public static /* synthetic */ void setLocalDataProviders$default(BindsValue bindsValue, Map map, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        bindsValue.setLocalDataProviders(map, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<JsonElement> stabilizeListItems(String snapshotKey, List<? extends JsonElement> newArray) {
        List<JsonElement> list = this._listSnapshots.get(snapshotKey);
        List list2 = newArray;
        if (list != null) {
            int size = list.size();
            int size2 = newArray.size();
            list2 = newArray;
            if (size == size2) {
                List<? extends JsonElement> list3 = newArray;
                List arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                int i10 = 0;
                for (Object obj : list3) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    JsonElement jsonElement = (JsonElement) obj;
                    JsonElement jsonElement2 = list.get(i10);
                    if (Intrinsics.areEqual(jsonElement2, jsonElement)) {
                        jsonElement = jsonElement2;
                    }
                    arrayList.add(jsonElement);
                    i10 = i11;
                }
                list2 = arrayList;
            }
        }
        this._listSnapshots.put(snapshotKey, (List<JsonElement>) list2);
        return list2;
    }

    public static /* synthetic */ BindsValue withItemContext$default(BindsValue bindsValue, JsonElement jsonElement, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return bindsValue.withItemContext(jsonElement, str);
    }

    private final boolean writeAtPath(final String path, JsonElement data) {
        List<String> pathSegments = parsePathSegments(StringsKt.removePrefix(path, (CharSequence) "$."));
        if (pathSegments.isEmpty()) {
            return false;
        }
        JsonElement jsonElement = this._jsonRoot;
        JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        if (jsonObject == null) {
            jsonObject = new JsonObject(MapsKt.emptyMap());
        }
        JsonElement jsonElementDeepSetElement = deepSetElement(jsonObject, pathSegments, data);
        if (jsonElementDeepSetElement == null) {
            return false;
        }
        this._jsonRoot = jsonElementDeepSetElement;
        String str = "$";
        if (!StringsKt.startsWith$default(path, "$.", false, 2, (Object) null)) {
            path = "$" + path;
        }
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = StringsKt.split$default((CharSequence) StringsKt.removePrefix(path, (CharSequence) "$."), new String[]{"."}, false, 0, 6, (Object) null).iterator();
        while (it2.hasNext()) {
            str = str + "." + ((String) it2.next());
            linkedHashSet.add(str);
        }
        CollectionsKt.removeAll(get_jqlCache().keySet(), new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BindsValue.writeAtPath$lambda$47(linkedHashSet, path, (String) obj));
            }
        });
        final String strRemovePrefix = StringsKt.removePrefix(path, (CharSequence) "$.");
        if (strRemovePrefix.length() <= 0) {
            return true;
        }
        CollectionsKt.removeAll(this._values.keySet(), new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BindsValue.writeAtPath$lambda$48(strRemovePrefix, (String) obj));
            }
        });
        CollectionsKt.removeAll(this._jsonParsedKeys, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BindsValue.writeAtPath$lambda$49(strRemovePrefix, (String) obj));
            }
        });
        parseJsonElementNoLeafShortcut(data, strRemovePrefix);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean writeAtPath$lambda$47(Set set, String str, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (set.contains(key)) {
            return true;
        }
        if (StringsKt.startsWith$default(key, str + ".", false, 2, (Object) null)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("[");
        return StringsKt.startsWith$default(key, sb2.toString(), false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean writeAtPath$lambda$48(String str, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (Intrinsics.areEqual(it2, str)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(".");
        return StringsKt.startsWith$default(it2, sb2.toString(), false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean writeAtPath$lambda$49(String str, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (Intrinsics.areEqual(it2, str)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(".");
        return StringsKt.startsWith$default(it2, sb2.toString(), false, 2, (Object) null);
    }

    private final boolean writeInstanceLocal(String key, Object value) {
        BindsValue bindsValueNearestInstanceScope;
        BundleInstance bundleInstance;
        if (!StringsKt.startsWith$default(key, LOCAL_PREFIX, false, 2, (Object) null) || (bindsValueNearestInstanceScope = nearestInstanceScope()) == null || (bundleInstance = bindsValueNearestInstanceScope.bundleInstance) == null) {
            return false;
        }
        instanceLocals(bundleInstance.getInstanceKey()).put(key, value);
        bindsValueNearestInstanceScope.notifyChanged();
        if (bindsValueNearestInstanceScope != this) {
            notifyChanged();
        }
        BindsValue rootScope = getRootScope();
        if (rootScope != bindsValueNearestInstanceScope && rootScope != this) {
            rootScope.notifyChanged();
        }
        bumpKeyObservation(key);
        return true;
    }

    public final JsonElement ancestorItemContext$sprint_sdk_release(int hops) {
        if (hops < 1) {
            return null;
        }
        BindsValue bindsValue = this;
        while (bindsValue != null && bindsValue.itemContext == null) {
            bindsValue = bindsValue.parentBindsValue;
        }
        if (bindsValue == null) {
            return null;
        }
        for (BindsValue bindsValue2 = bindsValue.parentBindsValue; bindsValue2 != null; bindsValue2 = bindsValue2.parentBindsValue) {
            if (bindsValue2.itemContext != null && (hops = hops - 1) == 0) {
                return bindsValue2.effectiveItemContextForItemPaths$sprint_sdk_release();
            }
        }
        return null;
    }

    public final void appendToArrayAtPath(String path, List<? extends JsonElement> newItems) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        if (newItems.isEmpty()) {
            return;
        }
        mergeAtPath(path, new JsonArray(CollectionsKt.plus((Collection) getListItems(path), (Iterable) newItems)));
    }

    public final void applyListRowIndices(int index, int count, BindsValue parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        setValue("ITEM_INDEX", Integer.valueOf(index));
        setValue("itemIndex", Integer.valueOf(index));
        setValue("ITEM_COUNT", Integer.valueOf(count));
        Object value = parent.getValue("ITEM_INDEX");
        if (value != null) {
            setValue("PARENT_ITEM_INDEX", value);
        }
        Object value2 = parent.getValue("ITEM_COUNT");
        if (value2 != null) {
            setValue("PARENT_ITEM_COUNT", value2);
        }
    }

    public final void clear() {
        this._values.clear();
        this._jsonRoot = null;
        get_jqlCache().clear();
        this._jsonParsedKeys.clear();
        this._listSnapshots.clear();
        notifyJsonGraphChanged();
        notifyChanged();
    }

    public final void clearAllPrefetchInFlight() {
        Map<String, kotlinx.coroutines.H8UuVVi> map = getRootScope()._prefetchInFlight;
        if (map != null) {
            map.clear();
        }
    }

    public final void clearPrefetchInFlight(String storeAt) {
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        Map<String, kotlinx.coroutines.H8UuVVi> map = getRootScope()._prefetchInFlight;
        if (map != null) {
            map.remove(storeAt);
        }
    }

    public final void completePrefetchInFlight(String storeAt, boolean skipReresolve) {
        Map<String, kotlinx.coroutines.H8UuVVi> map;
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        BindsValue rootScope = getRootScope();
        Map<String, kotlinx.coroutines.H8UuVVi> map2 = rootScope._prefetchInFlight;
        kotlinx.coroutines.H8UuVVi h8UuVVi = map2 != null ? map2.get(storeAt) : null;
        if (!skipReresolve && (map = rootScope._prefetchInFlight) != null) {
            map.remove(storeAt);
        }
        if (h8UuVVi != null) {
            h8UuVVi.uYRSwDm(Unit.INSTANCE);
        }
    }

    public final boolean containsKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this._values.containsKey(key)) {
            return true;
        }
        BindsValue bindsValue = this.parentBindsValue;
        if (bindsValue != null && bindsValue.containsKey(key)) {
            return true;
        }
        if (!StringsKt.startsWith$default(key, "$", false, 2, (Object) null)) {
            return false;
        }
        String strNormalizeToValuesKey = normalizeToValuesKey(key);
        if (strNormalizeToValuesKey != null && containsValueKey(strNormalizeToValuesKey)) {
            return true;
        }
        JsonElement jsonRoot = getJsonRoot();
        if (jsonRoot == null) {
            return false;
        }
        return JQLUtils.INSTANCE.exists(jsonRoot, key, get_jqlCache());
    }

    public final JsonElement effectiveItemContextForItemPaths$sprint_sdk_release() {
        getRootScope().getJsonRoot();
        JsonElement jsonElement = this.itemContext;
        String str = this.itemListLiveJql;
        if (jsonElement == null || str == null) {
            if (jsonElement != null) {
                return jsonElement;
            }
            BindsValue bindsValue = this.parentBindsValue;
            if (bindsValue != null) {
                return bindsValue.effectiveItemContextForItemPaths$sprint_sdk_release();
            }
            return null;
        }
        JsonElement jsonRoot = getRootScope().getJsonRoot();
        if (jsonRoot != null) {
            Object objResolve = JQLUtils.INSTANCE.resolve(jsonRoot, str, get_jqlCache());
            JsonElement jsonElement2 = objResolve instanceof JsonElement ? (JsonElement) objResolve : null;
            if (jsonElement2 != null) {
                return jsonElement2;
            }
        }
        return jsonElement;
    }

    public final void emitConditionTrace(String condition, String resolved, boolean result) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        Function3<? super String, ? super String, ? super Boolean, Unit> function3 = getRootScope()._debugConditionTraceSink;
        if (function3 != null) {
            function3.invoke(condition, resolved, Boolean.valueOf(result));
        }
    }

    public final void emitUnresolvedTrace$sprint_sdk_release(String placeholder, String lookupKind) {
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(lookupKind, "lookupKind");
        Function2<? super String, ? super String, Unit> function2 = getRootScope()._debugBindingTraceSink;
        if (function2 != null) {
            function2.invoke(placeholder, lookupKind);
        }
    }

    public final Map<String, Object> eventValuesBelow$sprint_sdk_release(BindsValue stop) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (BindsValue bindsValue = this; bindsValue != null && bindsValue != stop; bindsValue = bindsValue.parentBindsValue) {
            for (Map.Entry<String, Object> entry : bindsValue._values.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (StringsKt.startsWith$default(key, "event.", false, 2, (Object) null) && !linkedHashMap.containsKey(key)) {
                    linkedHashMap.put(key, value);
                }
            }
        }
        return linkedHashMap;
    }

    public final BundleInstance getBundleInstance() {
        return this.bundleInstance;
    }

    public final JsonElement getCarouselContext() {
        JsonElement jsonElement = this.carouselContext;
        if (jsonElement != null) {
            return jsonElement;
        }
        BindsValue bindsValue = this.parentBindsValue;
        if (bindsValue != null) {
            return bindsValue.getCarouselContext();
        }
        return null;
    }

    public final JsonElement getCollapsingContext() {
        return getCollapsingContextFor(BindingTraceBuffer.KIND_COLLAPSING);
    }

    public final JsonElement getCollapsingContextFor(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.collapsingContext != null && Intrinsics.areEqual(this.collapsingContextName, name)) {
            return this.collapsingContext;
        }
        BindsValue bindsValue = this.parentBindsValue;
        if (bindsValue != null) {
            return bindsValue.getCollapsingContextFor(name);
        }
        return null;
    }

    public final DataProviderCache getDataProviderCache() {
        return this.dataProviderCache;
    }

    public final kotlinx.coroutines.flow.CWlPQz9u getDataProviderLoadingFlow() {
        return kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(dataProviderLoadingMutable());
    }

    public final kotlinx.coroutines.flow.CWlPQz9u getDataProviderRevalidationRevisionsFlow() {
        return kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(dataProviderRevalidateRevisionsMutable());
    }

    public final kotlinx.coroutines.flow.CWlPQz9u getDocumentReplaceEpochFlow() {
        return getRootScope()._documentReplaceEpoch;
    }

    public final SprintEventSink getEventSink() {
        return this.eventSink;
    }

    public final JsonElement getItemContext() {
        JsonElement jsonElement = this.itemContext;
        if (jsonElement != null) {
            return jsonElement;
        }
        BindsValue bindsValue = this.parentBindsValue;
        if (bindsValue != null) {
            return bindsValue.getItemContext();
        }
        return null;
    }

    public final long getJsonDocumentEpoch() {
        return ((Number) getRootScope()._documentReplaceEpoch.getValue()).longValue();
    }

    public final kotlinx.coroutines.flow.CWlPQz9u getJsonGraphRevision() {
        return getRootScope()._jsonGraphRevision;
    }

    public final JsonElement getJsonRoot() {
        JsonElement jsonElement = this._jsonRoot;
        if (jsonElement != null) {
            return jsonElement;
        }
        BindsValue bindsValue = this.parentBindsValue;
        if (bindsValue != null) {
            return bindsValue.getJsonRoot();
        }
        return null;
    }

    public final List<JsonElement> getListItems(String path, JsonArray inlineData) {
        Intrinsics.checkNotNullParameter(path, "path");
        return inlineData != null ? CollectionsKt.toList(inlineData) : getListItems(path);
    }

    public final Object getLocalBinding$sprint_sdk_release(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this._values.get(key);
    }

    public final SprintCustomActionables getLocalCustomActionable(String delegateKey) {
        Intrinsics.checkNotNullParameter(delegateKey, "delegateKey");
        return getRootScope().localCustomActionablesByKey.get(delegateKey);
    }

    public final SprintDataProvider getLocalDataProvider(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getRootScope().localDataProvidersByKey.get(key);
    }

    public final String getLocalDataProviderScopeId() {
        return getRootScope().localDataProviderScopeId;
    }

    public final kotlinx.coroutines.flow.CWlPQz9u getObservation() {
        return this.observation;
    }

    /* JADX INFO: renamed from: getRootBindsValue, reason: from getter */
    public final BindsValue getRootScope() {
        return this.rootScope;
    }

    public final kotlinx.coroutines.flow.CWlPQz9u getSectionEpoch() {
        return getRootScope()._sectionEpoch;
    }

    public final Object getValueForObservation(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this._values.get(key);
    }

    public final Map<String, Object> instanceLocalSnapshot() {
        Map<String, JsonElement> local;
        Set<String> setKeySet;
        BindsValue bindsValueNearestInstanceScope = nearestInstanceScope();
        if (bindsValueNearestInstanceScope == null) {
            return MapsKt.emptyMap();
        }
        BundleInstance bundleInstance = bindsValueNearestInstanceScope.bundleInstance;
        if (bundleInstance == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        BundleNodeContract contract = bundleInstance.getContract();
        if (contract != null && (local = contract.getLocal()) != null && (setKeySet = local.keySet()) != null) {
            for (String str : setKeySet) {
                linkedHashMap.put(LOCAL_PREFIX + str, bundleInstance.localDefault(LOCAL_PREFIX + str));
            }
        }
        linkedHashMap.putAll(instanceLocals(bundleInstance.getInstanceKey()));
        return linkedHashMap;
    }

    public final Map<String, BindsValue> instanceScopeCache$sprint_sdk_release() {
        Map<String, BindsValue> map = getRootScope()._instanceScopes;
        Intrinsics.checkNotNull(map);
        return map;
    }

    /* JADX INFO: renamed from: isCallerView$sprint_sdk_release, reason: from getter */
    public final boolean getIsCallerView() {
        return this.isCallerView;
    }

    public final boolean isConditionTraceEnabled$sprint_sdk_release() {
        return getRootScope()._debugConditionTraceSink != null;
    }

    public final int jsonContentGeneration() {
        BindsValue bindsValue = this.parentBindsValue;
        return bindsValue != null ? bindsValue.jsonContentGeneration() : this._jsonContentGeneration;
    }

    public final List<Integer> keptListRowIndices(List<? extends JsonElement> rows, Map<String, ? extends LayoutComponent> itemTemplates, String itemTypeKey, String itemTypeExpr, LayoutComponent itemTemplate) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(itemTemplates, "itemTemplates");
        if (itemTemplates.isEmpty()) {
            return itemTemplate != null ? CollectionsKt.toList(CollectionsKt.getIndices(rows)) : CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(rows.size());
        int size = rows.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strResolveListRowTemplateKey = resolveListRowTemplateKey(rows.get(i10), itemTypeKey, itemTypeExpr);
            if (strResolveListRowTemplateKey != null && itemTemplates.containsKey(strResolveListRowTemplateKey)) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        return arrayList;
    }

    public final Set<String> keys() {
        return this._values.keySet();
    }

    public final void mergeAtPath(String path, JsonElement data) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(data, "data");
        if (writeAtPath(path, data)) {
            notifyJsonGraphChanged();
            getRootScope().mergePathJsonContentGeneration();
        }
    }

    public final BindsValue nearestInstanceScope() {
        for (BindsValue bindsValue = this; bindsValue != null; bindsValue = bindsValue.parentBindsValue) {
            if (bindsValue.bundleInstance != null) {
                return bindsValue;
            }
        }
        return null;
    }

    public final void notifyObservers$sprint_sdk_release() {
        notifyChanged();
    }

    public final kotlinx.coroutines.flow.CWlPQz9u observationForKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, kotlinx.coroutines.flow.ItX6BnZf> map = getRootScope()._keyObservationRevisions;
        if (map == null) {
            return this.observation;
        }
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a = map.get(key);
        if (itX6BnZfEszJ2B0a == null) {
            itX6BnZfEszJ2B0a = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(0L);
            map.put(key, itX6BnZfEszJ2B0a);
        }
        return kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
    }

    /* JADX INFO: renamed from: parentScope$sprint_sdk_release, reason: from getter */
    public final BindsValue getParentBindsValue() {
        return this.parentBindsValue;
    }

    public final boolean parentScopeIs$sprint_sdk_release(BindsValue other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.parentBindsValue == other;
    }

    public final kotlinx.coroutines.H8UuVVi prefetchInFlight(String storeAt) {
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        Map<String, kotlinx.coroutines.H8UuVVi> map = getRootScope()._prefetchInFlight;
        if (map != null) {
            return map.get(storeAt);
        }
        return null;
    }

    public final void publishSectionContext(String namespace, String path, JsonElement data) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(data, "data");
        if (!StringsKt.isBlank(namespace) && writeAtPath(path, data)) {
            BindsValue rootScope = getRootScope();
            Set<String> set = rootScope._sectionNamespaces;
            if (set != null) {
                set.add(namespace);
            }
            kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = rootScope._sectionEpoch;
            itX6BnZf.setValue(Long.valueOf(((Number) itX6BnZf.getValue()).longValue() + 1));
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    public final String readListRowTemplateTypeKey(JsonElement row, String dotPath) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(row, "row");
        Intrinsics.checkNotNullParameter(dotPath, "dotPath");
        if ((row instanceof JsonObject) && !StringsKt.isBlank(dotPath)) {
            List listSplit$default = StringsKt.split$default((CharSequence) dotPath, new String[]{"."}, false, 0, 6, (Object) null);
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            for (String str : arrayList) {
                if (row instanceof JsonObject) {
                    row = (JsonElement) ((JsonObject) row).get(str);
                } else if (!(row instanceof JsonArray) || (intOrNull = StringsKt.toIntOrNull(str)) == null || intOrNull.intValue() < 0) {
                    row = null;
                } else {
                    JsonArray jsonArray = (JsonArray) row;
                    if (intOrNull.intValue() < jsonArray.size()) {
                        row = jsonArray.get(intOrNull.intValue());
                    } else {
                        row = null;
                    }
                }
                if (row == null) {
                    return null;
                }
            }
            if (!(row instanceof JsonPrimitive)) {
                return null;
            }
            String strDUI84 = ((JsonPrimitive) row).dUI84();
            if (strDUI84.length() > 0) {
                return strDUI84;
            }
        }
        return null;
    }

    public final kotlinx.coroutines.H8UuVVi registerPrefetchInFlight(String storeAt) {
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        Map<String, kotlinx.coroutines.H8UuVVi> map = getRootScope()._prefetchInFlight;
        if (map == null) {
            kotlinx.coroutines.H8UuVVi h8UuVViAXYSYCVY = kotlinx.coroutines.RkdvoZ.aXYSYCVY(null, 1, null);
            h8UuVViAXYSYCVY.uYRSwDm(Unit.INSTANCE);
            return h8UuVViAXYSYCVY;
        }
        kotlinx.coroutines.H8UuVVi h8UuVViAXYSYCVY2 = map.get(storeAt);
        if (h8UuVViAXYSYCVY2 == null) {
            h8UuVViAXYSYCVY2 = kotlinx.coroutines.RkdvoZ.aXYSYCVY(null, 1, null);
            map.put(storeAt, h8UuVViAXYSYCVY2);
        }
        return h8UuVViAXYSYCVY2;
    }

    public final void requestDataProviderRevalidation(String storeAt) {
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        String strNormalizeAbsoluteStoreAt = DataProviderResolver.INSTANCE.normalizeAbsoluteStoreAt(storeAt);
        BindsValue rootScope = getRootScope();
        rootScope.dataProviderCache.invalidateForStoreAt(strNormalizeAbsoluteStoreAt);
        rootScope.clearPrefetchInFlight(strNormalizeAbsoluteStoreAt);
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfDataProviderRevalidateRevisionsMutable = rootScope.dataProviderRevalidateRevisionsMutable();
        Map mutableMap = MapsKt.toMutableMap((Map) itX6BnZfDataProviderRevalidateRevisionsMutable.getValue());
        Long l10 = (Long) mutableMap.get(strNormalizeAbsoluteStoreAt);
        mutableMap.put(strNormalizeAbsoluteStoreAt, Long.valueOf((l10 != null ? l10.longValue() : 0L) + 1));
        itX6BnZfDataProviderRevalidateRevisionsMutable.setValue(mutableMap);
    }

    public final SprintEventSink resolveEventSink() {
        SprintEventSink sprintEventSink = this.eventSink;
        if (sprintEventSink != null) {
            return sprintEventSink;
        }
        BindsValue bindsValue = this.parentBindsValue;
        if (bindsValue != null) {
            return bindsValue.resolveEventSink();
        }
        return null;
    }

    public final boolean resolveJQLBoolean(String path, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(path, "path");
        JsonElement jsonRoot = getJsonRoot();
        return jsonRoot == null ? defaultValue : JQLUtils.INSTANCE.resolveBoolean(jsonRoot, path, get_jqlCache(), defaultValue);
    }

    public final int resolveJQLInt(String path, int defaultValue) {
        Intrinsics.checkNotNullParameter(path, "path");
        JsonElement jsonRoot = getJsonRoot();
        return jsonRoot == null ? defaultValue : JQLUtils.INSTANCE.resolveInt(jsonRoot, path, get_jqlCache(), defaultValue);
    }

    public final <T> List<T> resolveJQLList(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        JsonElement jsonRoot = getJsonRoot();
        return jsonRoot == null ? CollectionsKt.emptyList() : JQLUtils.INSTANCE.resolveList(jsonRoot, path, get_jqlCache());
    }

    public final String resolveJQLString(String path, String defaultValue) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        JsonElement jsonRoot = getJsonRoot();
        return jsonRoot == null ? defaultValue : JQLUtils.INSTANCE.resolveString(jsonRoot, path, get_jqlCache(), defaultValue);
    }

    public final String resolveListRowTemplateKey(JsonElement row, String itemTypeKey, String itemTypeExpr) {
        Intrinsics.checkNotNullParameter(row, "row");
        if (itemTypeExpr != null && !StringsKt.isBlank(itemTypeExpr)) {
            try {
                return INSTANCE.sanitizeResolvedDiscriminator$sprint_sdk_release(withItemContext$default(this, row, null, 2, null).resolveString(itemTypeExpr));
            } catch (Exception unused) {
                return null;
            }
        }
        if (itemTypeKey == null || StringsKt.isBlank(itemTypeKey)) {
            return readListRowTemplateTypeKey(row, "viewType");
        }
        try {
            String strSanitizeResolvedDiscriminator$sprint_sdk_release = INSTANCE.sanitizeResolvedDiscriminator$sprint_sdk_release(resolveString(itemTypeKey));
            if (strSanitizeResolvedDiscriminator$sprint_sdk_release == null) {
                return null;
            }
            return readListRowTemplateTypeKey(row, strSanitizeResolvedDiscriminator$sprint_sdk_release);
        } catch (Exception unused2) {
            return null;
        }
    }

    public final String resolveString(String template) {
        Intrinsics.checkNotNullParameter(template, "template");
        return resolveStringInternal(template, 0);
    }

    public final JsonElement resolveToJsonElement(String template) {
        JsonElement jsonRoot;
        Intrinsics.checkNotNullParameter(template, "template");
        String strRemoveSuffix = StringsKt.removeSuffix(StringsKt.removePrefix(template, (CharSequence) "{"), (CharSequence) "}");
        if (Intrinsics.areEqual(strRemoveSuffix, TooltipItemAddressModel.TYPE_ITEM) || Intrinsics.areEqual(strRemoveSuffix, "$item")) {
            return effectiveItemContextForItemPaths$sprint_sdk_release();
        }
        if (!StringsKt.startsWith$default(strRemoveSuffix, "item.", false, 2, (Object) null) && !StringsKt.startsWith$default(strRemoveSuffix, "$item.", false, 2, (Object) null)) {
            if (!StringsKt.startsWith$default(strRemoveSuffix, "$", false, 2, (Object) null) || (jsonRoot = getJsonRoot()) == null) {
                return null;
            }
            Object objResolve = JQLUtils.INSTANCE.resolve(jsonRoot, strRemoveSuffix, get_jqlCache());
            if (objResolve instanceof JsonElement) {
                return (JsonElement) objResolve;
            }
            if (objResolve instanceof String) {
                return Db.JQAVH.eLbhX59K((String) objResolve);
            }
            if (objResolve instanceof Number) {
                return Db.JQAVH.aXYSYCVY((Number) objResolve);
            }
            if (objResolve instanceof Boolean) {
                return Db.JQAVH.eszJ2B0a((Boolean) objResolve);
            }
            if (objResolve == null) {
                return null;
            }
            return Db.JQAVH.eLbhX59K(objResolve.toString());
        }
        String strRemovePrefix = StringsKt.removePrefix(StringsKt.removePrefix(strRemoveSuffix, (CharSequence) "item."), (CharSequence) "$item.");
        JsonElement jsonElementEffectiveItemContextForItemPaths$sprint_sdk_release = effectiveItemContextForItemPaths$sprint_sdk_release();
        if (jsonElementEffectiveItemContextForItemPaths$sprint_sdk_release == null) {
            return null;
        }
        Object objResolveFromJson = resolveFromJson(jsonElementEffectiveItemContextForItemPaths$sprint_sdk_release, strRemovePrefix);
        if (objResolveFromJson instanceof JsonElement) {
            return (JsonElement) objResolveFromJson;
        }
        if (objResolveFromJson instanceof String) {
            return Db.JQAVH.eLbhX59K((String) objResolveFromJson);
        }
        if (objResolveFromJson instanceof Number) {
            return Db.JQAVH.aXYSYCVY((Number) objResolveFromJson);
        }
        if (objResolveFromJson instanceof Boolean) {
            return Db.JQAVH.eszJ2B0a((Boolean) objResolveFromJson);
        }
        if (objResolveFromJson == null) {
            return null;
        }
        return Db.JQAVH.eLbhX59K(objResolveFromJson.toString());
    }

    public final void setBundleInstance(BundleInstance bundleInstance) {
        this.bundleInstance = bundleInstance;
    }

    public final void setCallerView$sprint_sdk_release(boolean z10) {
        this.isCallerView = z10;
    }

    public final void setDataProviderLoading(String storeAt, boolean loading) {
        Intrinsics.checkNotNullParameter(storeAt, "storeAt");
        String strNormalizeAbsoluteStoreAt = DataProviderResolver.INSTANCE.normalizeAbsoluteStoreAt(storeAt);
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfDataProviderLoadingMutable = getRootScope().dataProviderLoadingMutable();
        Map mutableMap = MapsKt.toMutableMap((Map) itX6BnZfDataProviderLoadingMutable.getValue());
        mutableMap.put(strNormalizeAbsoluteStoreAt, Boolean.valueOf(loading));
        itX6BnZfDataProviderLoadingMutable.setValue(mutableMap);
    }

    public final void setDebugBindingTraceSink(Function2<? super String, ? super String, Unit> sink) {
        getRootScope()._debugBindingTraceSink = sink;
    }

    public final void setDebugConditionTraceSink(Function3<? super String, ? super String, ? super Boolean, Unit> sink) {
        getRootScope()._debugConditionTraceSink = sink;
    }

    public final void setEventSink(SprintEventSink sprintEventSink) {
        this.eventSink = sprintEventSink;
    }

    public final void setJsonData(String jsonString, boolean clearStaleKeys, boolean bumpDataProviderDocumentEpoch) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        try {
            JsonElement jsonElementOZ7qYn = this.json.oZ7qYn(jsonString);
            JsonElement jsonElement = this._jsonRoot;
            if (clearStaleKeys) {
                jsonElementOZ7qYn = mergePreservedResolvedSubtree(jsonElement, jsonElementOZ7qYn);
            }
            applySetJsonDataMergedRoot(jsonElementOZ7qYn, clearStaleKeys, bumpDataProviderDocumentEpoch, jsonElement);
        } catch (Exception unused) {
        }
    }

    public final void setLocalCustomActionables(Map<String, ? extends SprintCustomActionables> providers) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        getRootScope().localCustomActionablesByKey = providers;
    }

    public final void setLocalDataProviders(Map<String, ? extends SprintDataProvider> providers, String scopeId) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        BindsValue rootScope = getRootScope();
        rootScope.localDataProvidersByKey = providers;
        rootScope.localDataProviderScopeId = scopeId;
    }

    public final void setPropsIfChanged$sprint_sdk_release(Map<String, ? extends Object> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        Set<String> setKeySet = this._values.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str = (String) obj;
            if (StringsKt.startsWith$default(str, PROPS_PREFIX, false, 2, (Object) null) && !values.containsKey(str)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            if (values.isEmpty()) {
                return;
            }
            for (Map.Entry<String, ? extends Object> entry : values.entrySet()) {
                String key = entry.getKey();
                if (!Intrinsics.areEqual(this._values.get(key), entry.getValue()) || !this._values.containsKey(key)) {
                }
            }
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            this._values.remove((String) it2.next());
        }
        for (Map.Entry<String, ? extends Object> entry2 : values.entrySet()) {
            this._values.put(entry2.getKey(), entry2.getValue());
        }
        get_jqlCache().clear();
        notifyChanged();
    }

    public final void setValue(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (writeInstanceLocal(key, value)) {
            get_jqlCache().clear();
        } else {
            putLocal(key, value);
            get_jqlCache().clear();
        }
    }

    public final void setValueFromSource(DataSource source, String key, Object value) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(key, "key");
        setValue(source.getPrefix() + "." + key, value);
    }

    public final void setValues(Map<String, ? extends Object> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        for (Map.Entry<String, ? extends Object> entry : values.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!writeInstanceLocal(key, value)) {
                putLocal(key, value);
            }
        }
        get_jqlCache().clear();
    }

    public final void setValuesFromSource(DataSource source, Map<String, ? extends Object> values) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(values, "values");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(values.size()));
        Iterator<T> it2 = values.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            linkedHashMap.put(source.getPrefix() + "." + entry.getKey(), entry.getValue());
        }
        setValues(linkedHashMap);
    }

    public final boolean templateReferencesSection(String template) {
        Intrinsics.checkNotNullParameter(template, "template");
        if (StringsKt.contains$default((CharSequence) template, (CharSequence) "section.", false, 2, (Object) null)) {
            return true;
        }
        Set<String> set = getRootScope()._sectionNamespaces;
        if (set == null) {
            return false;
        }
        Set<String> set2 = set;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return false;
        }
        for (String str : set2) {
            if (!Intrinsics.areEqual(str, "section")) {
                if (StringsKt.contains$default((CharSequence) template, (CharSequence) (str + "."), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final BindsValue withCarouselContext(JsonElement meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        return new BindsValue(this, null, meta, null, null, null, 48, null);
    }

    public final BindsValue withCollapsingContext(JsonElement meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        return withCollapsingContext(meta, BindingTraceBuffer.KIND_COLLAPSING);
    }

    public final BindsValue withDeclaredParentContext(ParentContextValues parentContext) {
        JsonElement jsonRoot;
        if (parentContext != null && effectiveItemContextForItemPaths$sprint_sdk_release() == null) {
            String string = StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(parentContext.getItem(), (CharSequence) "{"), (CharSequence) "}")).toString();
            if (string.length() != 0 && (jsonRoot = getJsonRoot()) != null) {
                Object objResolve = JQLUtils.INSTANCE.resolve(jsonRoot, string, get_jqlCache());
                JsonElement jsonElement = objResolve instanceof JsonElement ? (JsonElement) objResolve : null;
                if (jsonElement != null) {
                    BindsValue bindsValue = new BindsValue(this, jsonElement, null, StringsKt.startsWith$default(string, "$", false, 2, (Object) null) ? string : null, null, null, 48, null);
                    bindsValue.setValue("ITEM_INDEX", Integer.valueOf(parentContext.getIndex()));
                    bindsValue.setValue("ITEM_COUNT", Integer.valueOf(parentContext.getCount()));
                    return bindsValue;
                }
            }
        }
        return this;
    }

    public final BindsValue withItemContext(JsonElement itemData, String itemListLiveJql) {
        Object objValueOf;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        BindsValue bindsValue = new BindsValue(this, itemData, null, itemListLiveJql, null, null, 48, null);
        if (itemData instanceof JsonObject) {
            Iterator<T> it2 = ((JsonObject) itemData).entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                if (jsonElement instanceof JsonPrimitive) {
                    JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
                    if (jsonPrimitive.qLLw0g()) {
                        objValueOf = jsonPrimitive.dUI84();
                    } else if (Db.JQAVH.osx7Pl0E(jsonPrimitive) != null) {
                        objValueOf = Boolean.valueOf(Db.JQAVH.ivfTYNl(jsonPrimitive));
                    } else if (Db.JQAVH.uTIfLNK0(jsonPrimitive) != null) {
                        objValueOf = Integer.valueOf(Db.JQAVH.q1ORKN(jsonPrimitive));
                    } else {
                        objValueOf = Db.JQAVH.rjljd6i(jsonPrimitive) != null ? Double.valueOf(Db.JQAVH.oZ7qYn(jsonPrimitive)) : jsonPrimitive.dUI84();
                    }
                    bindsValue.putLocal("item." + str, objValueOf);
                } else if ((jsonElement instanceof JsonArray) || (jsonElement instanceof JsonObject)) {
                    bindsValue.putLocal("item." + str, jsonElement);
                } else {
                    bindsValue.putLocal("item." + str, jsonElement.toString());
                }
            }
        }
        return bindsValue;
    }

    public final BindsValue withLazyListScrollIndicatorContext(int listItemCount) {
        BindsValue bindsValue = new BindsValue(this, null, null, null, null, null, 48, null);
        bindsValue.setValue("LIST_ITEM_COUNT", Integer.valueOf(listItemCount));
        return bindsValue;
    }

    public BindsValue(BindsValue bindsValue, JsonElement jsonElement, JsonElement jsonElement2, String str, JsonElement jsonElement3, String collapsingContextName) {
        DataProviderCache dataProviderCache;
        BindsValue rootScope;
        Intrinsics.checkNotNullParameter(collapsingContextName, "collapsingContextName");
        this.parentBindsValue = bindsValue;
        this.itemContext = jsonElement;
        this.carouselContext = jsonElement2;
        this.itemListLiveJql = str;
        this.collapsingContext = jsonElement3;
        this.collapsingContextName = collapsingContextName;
        this.rootScope = (bindsValue == null || (rootScope = bindsValue.getRootScope()) == null) ? this : rootScope;
        this.json = Db.Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindsValue.json$lambda$0((Db.N1vNRFSd) obj);
            }
        }, 1, null);
        this._values = new LinkedHashMap();
        this._instanceLocals = bindsValue == null ? new LinkedHashMap() : null;
        this._instanceScopes = bindsValue == null ? new LinkedHashMap() : null;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(0L);
        this._observation = itX6BnZfEszJ2B0a;
        this.observation = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        this._keyObservationRevisions = bindsValue == null ? new LinkedHashMap() : null;
        this._jsonGraphRevision = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(0L);
        this._sectionEpoch = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(0L);
        this._sectionNamespaces = bindsValue == null ? new LinkedHashSet() : null;
        this._prefetchInFlight = bindsValue == null ? new LinkedHashMap() : null;
        this._jsonParsedKeys = new LinkedHashSet();
        this._documentReplaceEpoch = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(0L);
        this._dataProviderRevalidateRevisions = bindsValue == null ? kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(MapsKt.emptyMap()) : null;
        this._dataProviderLoading = bindsValue == null ? kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(MapsKt.emptyMap()) : null;
        this._ownJqlCache = new LinkedHashMap();
        this.dataProviderCache = (bindsValue == null || (dataProviderCache = bindsValue.dataProviderCache) == null) ? new DataProviderCache() : dataProviderCache;
        this.localDataProvidersByKey = MapsKt.emptyMap();
        this._listSnapshots = new LinkedHashMap();
        this.localCustomActionablesByKey = MapsKt.emptyMap();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0076  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e3  */
    private final String resolvePlaceholder(String placeholder) {
        String str;
        if (StringsKt.startsWith$default(placeholder, "event.", false, 2, (Object) null) || StringsKt.startsWith$default(placeholder, "$event.", false, 2, (Object) null)) {
            Object value = getValue(StringsKt.removePrefix(placeholder, (CharSequence) "$"));
            if (value != null) {
                return formatValue(value);
            }
            if (getValue(SprintEventPayload.KEY_NAME) != null) {
                return "";
            }
            return "{" + placeholder + "}";
        }
        if (StringsKt.startsWith$default(placeholder, "{", false, 2, (Object) null) && StringsKt.startsWith$default(StringsKt.removePrefix(StringsKt.trimStart(placeholder, '{'), (CharSequence) "$"), "event.", false, 2, (Object) null)) {
            return "{" + placeholder + "}";
        }
        String strResolvePlaceholderUntraced = resolvePlaceholderUntraced(placeholder);
        Function2<? super String, ? super String, Unit> function2 = getRootScope()._debugBindingTraceSink;
        if (function2 != null) {
            if (strResolvePlaceholderUntraced.length() == 0) {
                if (!StringsKt.startsWith$default(placeholder, "item.", false, 2, (Object) null) || StringsKt.startsWith$default(placeholder, aOrlEQzSQza.pDspEkMRyegcMx, false, 2, (Object) null) || Intrinsics.areEqual(placeholder, TooltipItemAddressModel.TYPE_ITEM)) {
                    str = BindingTraceBuffer.KIND_ITEM_CTX;
                } else if (StringsKt.startsWith$default(placeholder, BindsValueKt.SPRINT_PARENT_ITEM_KEYWORD, false, 2, (Object) null) || StringsKt.startsWith$default(placeholder, "$sprintParentItem", false, 2, (Object) null)) {
                    str = BindingTraceBuffer.KIND_PARENT_ITEM;
                } else if (StringsKt.startsWith$default(placeholder, "carousel.", false, 2, (Object) null) || StringsKt.startsWith$default(placeholder, "$carousel.", false, 2, (Object) null)) {
                    str = "carousel";
                } else if (StringsKt.startsWith$default(placeholder, "collapsing.", false, 2, (Object) null) || StringsKt.startsWith$default(placeholder, "$collapsing.", false, 2, (Object) null)) {
                    str = BindingTraceBuffer.KIND_COLLAPSING;
                } else if (StringsKt.startsWith$default(placeholder, "$", false, 2, (Object) null)) {
                    str = BindingTraceBuffer.KIND_JQL;
                } else {
                    str = StringsKt.contains$default((CharSequence) placeholder, (CharSequence) ".", false, 2, (Object) null) ? BindingTraceBuffer.KIND_DATA_PATH : BindingTraceBuffer.KIND_STATE_KEY;
                }
                function2.invoke(placeholder, str);
            } else {
                if (Intrinsics.areEqual(strResolvePlaceholderUntraced, "{" + placeholder + "}")) {
                    if (StringsKt.startsWith$default(placeholder, "item.", false, 2, (Object) null)) {
                        str = BindingTraceBuffer.KIND_ITEM_CTX;
                    } else {
                        str = BindingTraceBuffer.KIND_ITEM_CTX;
                    }
                    function2.invoke(placeholder, str);
                }
            }
        }
        return strResolvePlaceholderUntraced;
    }

    public static /* synthetic */ void setJsonData$default(BindsValue bindsValue, JsonElement jsonElement, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        bindsValue.setJsonData(jsonElement, z10, z11);
    }

    public final <T> T getValue(String key) {
        BindsValue bindsValueNearestInstanceScope;
        T t10;
        T t11;
        Intrinsics.checkNotNullParameter(key, "key");
        if ((StringsKt.startsWith$default(key, PROPS_PREFIX, false, 2, (Object) null) || StringsKt.startsWith$default(key, LOCAL_PREFIX, false, 2, (Object) null)) && (bindsValueNearestInstanceScope = nearestInstanceScope()) != null) {
            T t12 = (T) lookupInstanceKey(bindsValueNearestInstanceScope, key);
            if (t12 == null) {
                return null;
            }
            return t12;
        }
        if (this._values.containsKey(key)) {
            T t13 = (T) this._values.get(key);
            if (t13 == null) {
                return null;
            }
            return t13;
        }
        BindsValue bindsValue = this.parentBindsValue;
        if (bindsValue != null && (t11 = (T) bindsValue.getValue(key)) != null) {
            return t11;
        }
        String strNormalizeToValuesKey = normalizeToValuesKey(key);
        if (strNormalizeToValuesKey == null || Intrinsics.areEqual(strNormalizeToValuesKey, key) || !containsValueKey(strNormalizeToValuesKey)) {
            if (!StringsKt.startsWith$default(key, lqJkkIVotwJU.mBv, false, 2, (Object) null) || (t10 = (T) resolveJQL(key)) == null) {
                return null;
            }
            return t10;
        }
        T t14 = (T) lookupValue(strNormalizeToValuesKey);
        if (t14 == null) {
            return null;
        }
        return t14;
    }

    public final BindsValue withCollapsingContext(JsonElement meta, String name) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        Intrinsics.checkNotNullParameter(name, "name");
        return new BindsValue(this, null, null, null, meta, name);
    }

    public final List<JsonElement> getListItems(String path) {
        List<? extends JsonElement> listEmptyList;
        JsonElement jsonElementJsonElementAtDotPath;
        Intrinsics.checkNotNullParameter(path, "path");
        String string = StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(path, (CharSequence) "{"), (CharSequence) "}")).toString();
        if (StringsKt.startsWith$default(string, "item.", false, 2, (Object) null)) {
            String string2 = StringsKt.trim((CharSequence) StringsKt.removePrefix(string, (CharSequence) "item.")).toString();
            JsonElement jsonElementEffectiveItemContextForItemPaths$sprint_sdk_release = effectiveItemContextForItemPaths$sprint_sdk_release();
            if (jsonElementEffectiveItemContextForItemPaths$sprint_sdk_release != null && (jsonElementJsonElementAtDotPath = jsonElementAtDotPath(jsonElementEffectiveItemContextForItemPaths$sprint_sdk_release, string2)) != null) {
                return stabilizeListItems(string, listItemsFromBindingValue(jsonElementJsonElementAtDotPath));
            }
            return CollectionsKt.emptyList();
        }
        String strNormalizeToValuesKey = normalizeToValuesKey(string);
        String str = strNormalizeToValuesKey == null ? string : strNormalizeToValuesKey;
        if (strNormalizeToValuesKey != null) {
            Object objLookupValue = lookupValue(strNormalizeToValuesKey);
            if (objLookupValue instanceof JsonArray) {
                return stabilizeListItems(str, CollectionsKt.toList((Iterable) objLookupValue));
            }
            if (objLookupValue instanceof List) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : (Iterable) objLookupValue) {
                    if (obj instanceof JsonElement) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    return stabilizeListItems(str, arrayList);
                }
            }
        }
        JsonElement jsonRoot = getJsonRoot();
        if (jsonRoot == null) {
            return CollectionsKt.emptyList();
        }
        Object objResolve = JQLUtils.INSTANCE.resolve(jsonRoot, string, get_jqlCache());
        if (objResolve instanceof JsonArray) {
            listEmptyList = CollectionsKt.toList((Iterable) objResolve);
        } else if (objResolve instanceof List) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : (Iterable) objResolve) {
                if (obj2 instanceof JsonElement) {
                    arrayList2.add(obj2);
                }
            }
            listEmptyList = arrayList2;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return stabilizeListItems(str, listEmptyList);
    }

    public final void setLocalCustomActionables(List<? extends SprintCustomActionables> providers) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        List<? extends SprintCustomActionables> list = providers;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((SprintCustomActionables) obj).getDelegateKey(), obj);
        }
        setLocalCustomActionables(linkedHashMap);
    }

    public final void setJsonData(JsonElement jsonElement, boolean clearStaleKeys, boolean bumpDataProviderDocumentEpoch) {
        Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
        JsonElement jsonElement2 = this._jsonRoot;
        if (clearStaleKeys) {
            jsonElement = mergePreservedResolvedSubtree(jsonElement2, jsonElement);
        }
        applySetJsonDataMergedRoot(jsonElement, clearStaleKeys, bumpDataProviderDocumentEpoch, jsonElement2);
    }

    public /* synthetic */ BindsValue(BindsValue bindsValue, JsonElement jsonElement, JsonElement jsonElement2, String str, JsonElement jsonElement3, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bindsValue, (i10 & 2) != 0 ? null : jsonElement, (i10 & 4) != 0 ? null : jsonElement2, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : jsonElement3, (i10 & 32) != 0 ? BindingTraceBuffer.KIND_COLLAPSING : str2);
    }
}
