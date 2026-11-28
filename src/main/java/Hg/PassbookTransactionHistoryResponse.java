package Hg;

import Kg.Timeline;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: renamed from: Hg.AXWzg4r, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u009b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0003\bÓ\u0001\b\u0087\b\u0018\u00002\u00020\u0001B©\u0005\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\u001c\b\u0002\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0015\u0012\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\u001c\b\u0002\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u0015\u0012\u001c\b\u0002\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u0015\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u00109\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u000108\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010<\u001a\u0016\u0012\u0004\u0012\u00020;\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020;\u0018\u0001`\u0015\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010;\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010D\u0012\b\b\u0002\u0010F\u001a\u00020\u0002¢\u0006\u0004\bG\u0010HJ\u0010\u0010I\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bI\u0010JJ\u0012\u0010K\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bK\u0010LJ\u0012\u0010M\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bM\u0010LJ\u0012\u0010N\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bN\u0010LJ\u0012\u0010O\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bO\u0010PJ\u0012\u0010Q\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bQ\u0010LJ\u0012\u0010R\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bR\u0010LJ\u0012\u0010S\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bS\u0010TJ\u0012\u0010U\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bU\u0010LJ\u0012\u0010V\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bV\u0010LJ\u0012\u0010W\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bW\u0010LJ\u0012\u0010X\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bX\u0010LJ\u0012\u0010Y\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bY\u0010LJ\u0012\u0010Z\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bZ\u0010LJ$\u0010[\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0015HÆ\u0003¢\u0006\u0004\b[\u0010\\J\u001e\u0010]\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\b]\u0010^J\u0012\u0010_\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b_\u0010LJ\u0012\u0010`\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b`\u0010LJ$\u0010a\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u0015HÆ\u0003¢\u0006\u0004\ba\u0010\\J$\u0010b\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u0015HÆ\u0003¢\u0006\u0004\bb\u0010\\J\u0012\u0010c\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\bc\u0010dJ\u0012\u0010e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\be\u0010LJ\u0012\u0010f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bf\u0010LJ\u0012\u0010g\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0004\bg\u0010hJ\u0012\u0010i\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bi\u0010jJ\u0012\u0010k\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bk\u0010LJ\u0012\u0010l\u001a\u0004\u0018\u00010&HÆ\u0003¢\u0006\u0004\bl\u0010mJ\u0012\u0010n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bn\u0010LJ\u0012\u0010o\u001a\u0004\u0018\u00010)HÆ\u0003¢\u0006\u0004\bo\u0010pJ\u0012\u0010q\u001a\u0004\u0018\u00010+HÆ\u0003¢\u0006\u0004\bq\u0010rJ\u0012\u0010s\u001a\u0004\u0018\u00010-HÆ\u0003¢\u0006\u0004\bs\u0010tJ\u0012\u0010u\u001a\u0004\u0018\u00010/HÆ\u0003¢\u0006\u0004\bu\u0010vJ\u0012\u0010w\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bw\u0010LJ\u0012\u0010x\u001a\u0004\u0018\u000102HÆ\u0003¢\u0006\u0004\bx\u0010yJ\u0012\u0010z\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bz\u0010LJ\u0012\u0010{\u001a\u0004\u0018\u000105HÆ\u0003¢\u0006\u0004\b{\u0010|J\u0012\u0010}\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b}\u0010LJ\u0018\u0010~\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u000108HÆ\u0003¢\u0006\u0004\b~\u0010\u007fJ\u0014\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0005\b\u0080\u0001\u0010jJ&\u0010\u0081\u0001\u001a\u0016\u0012\u0004\u0012\u00020;\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020;\u0018\u0001`\u0015HÆ\u0003¢\u0006\u0005\b\u0081\u0001\u0010\\J\u0015\u0010\u0082\u0001\u001a\u0004\u0018\u00010;HÆ\u0003¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0014\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b\u0084\u0001\u0010LJ\u0014\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b\u0085\u0001\u0010LJ\u0014\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b\u0086\u0001\u0010LJ\u0014\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b\u0087\u0001\u0010LJ\u0014\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b\u0088\u0001\u0010LJ\u0014\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b\u0089\u0001\u0010LJ\u0015\u0010\u008a\u0001\u001a\u0004\u0018\u00010DHÆ\u0003¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0012\u0010\u008c\u0001\u001a\u00020\u0002HÆ\u0003¢\u0006\u0005\b\u008c\u0001\u0010JJµ\u0005\u0010\u008d\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u001c\b\u0002\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00152\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u001c\b\u0002\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u00152\u001c\b\u0002\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u00152\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u00109\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001082\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010<\u001a\u0016\u0012\u0004\u0012\u00020;\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020;\u0018\u0001`\u00152\n\b\u0002\u0010=\u001a\u0004\u0018\u00010;2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010E\u001a\u0004\u0018\u00010D2\b\b\u0002\u0010F\u001a\u00020\u0002HÆ\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0012\u0010\u008f\u0001\u001a\u00020\u0004HÖ\u0001¢\u0006\u0005\b\u008f\u0001\u0010LJ\u0013\u0010\u0090\u0001\u001a\u00020\"HÖ\u0001¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001e\u0010\u0093\u0001\u001a\u00020\u00022\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001R&\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0003\u0010\u0095\u0001\u001a\u0005\b\u0096\u0001\u0010J\"\u0006\b\u0097\u0001\u0010\u0098\u0001R(\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0005\u0010\u0099\u0001\u001a\u0005\b\u009a\u0001\u0010L\"\u0006\b\u009b\u0001\u0010\u009c\u0001R(\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0006\u0010\u0099\u0001\u001a\u0005\b\u009d\u0001\u0010L\"\u0006\b\u009e\u0001\u0010\u009c\u0001R(\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0007\u0010\u0099\u0001\u001a\u0005\b\u009f\u0001\u0010L\"\u0006\b \u0001\u0010\u009c\u0001R(\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\t\u0010¡\u0001\u001a\u0005\b¢\u0001\u0010P\"\u0006\b£\u0001\u0010¤\u0001R(\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\n\u0010\u0099\u0001\u001a\u0005\b¥\u0001\u0010L\"\u0006\b¦\u0001\u0010\u009c\u0001R(\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u000b\u0010\u0099\u0001\u001a\u0005\b§\u0001\u0010L\"\u0006\b¨\u0001\u0010\u009c\u0001R\u001e\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\r\u0010©\u0001\u001a\u0005\bª\u0001\u0010TR(\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u000e\u0010\u0099\u0001\u001a\u0005\b«\u0001\u0010L\"\u0006\b¬\u0001\u0010\u009c\u0001R(\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u000f\u0010\u0099\u0001\u001a\u0005\b\u00ad\u0001\u0010L\"\u0006\b®\u0001\u0010\u009c\u0001R(\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0010\u0010\u0099\u0001\u001a\u0005\b¯\u0001\u0010L\"\u0006\b°\u0001\u0010\u009c\u0001R(\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0011\u0010\u0099\u0001\u001a\u0005\b±\u0001\u0010L\"\u0006\b²\u0001\u0010\u009c\u0001R(\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0012\u0010\u0099\u0001\u001a\u0005\b³\u0001\u0010L\"\u0006\b´\u0001\u0010\u009c\u0001R(\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0013\u0010\u0099\u0001\u001a\u0005\bµ\u0001\u0010L\"\u0006\b¶\u0001\u0010\u009c\u0001R:\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0016\u0010·\u0001\u001a\u0005\b¸\u0001\u0010\\\"\u0006\b¹\u0001\u0010º\u0001R4\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0018\u0010»\u0001\u001a\u0005\b¼\u0001\u0010^\"\u0006\b½\u0001\u0010¾\u0001R(\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0019\u0010\u0099\u0001\u001a\u0005\b¿\u0001\u0010L\"\u0006\bÀ\u0001\u0010\u009c\u0001R(\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001a\u0010\u0099\u0001\u001a\u0005\bÁ\u0001\u0010L\"\u0006\bÂ\u0001\u0010\u009c\u0001R:\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001c\u0010·\u0001\u001a\u0005\bÃ\u0001\u0010\\\"\u0006\bÄ\u0001\u0010º\u0001R:\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001d\u0010·\u0001\u001a\u0005\bÅ\u0001\u0010\\\"\u0006\bÆ\u0001\u0010º\u0001R(\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001f\u0010Ç\u0001\u001a\u0005\bÈ\u0001\u0010d\"\u0006\bÉ\u0001\u0010Ê\u0001R(\u0010 \u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b \u0010\u0099\u0001\u001a\u0005\bË\u0001\u0010L\"\u0006\bÌ\u0001\u0010\u009c\u0001R(\u0010!\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b!\u0010\u0099\u0001\u001a\u0005\bÍ\u0001\u0010L\"\u0006\bÎ\u0001\u0010\u009c\u0001R(\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b#\u0010Ï\u0001\u001a\u0005\bÐ\u0001\u0010h\"\u0006\bÑ\u0001\u0010Ò\u0001R'\u0010$\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b$\u0010Ó\u0001\u001a\u0004\b$\u0010j\"\u0006\bÔ\u0001\u0010Õ\u0001R(\u0010%\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b%\u0010\u0099\u0001\u001a\u0005\bÖ\u0001\u0010L\"\u0006\b×\u0001\u0010\u009c\u0001R(\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b'\u0010Ø\u0001\u001a\u0005\bÙ\u0001\u0010m\"\u0006\bÚ\u0001\u0010Û\u0001R(\u0010(\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b(\u0010\u0099\u0001\u001a\u0005\bÜ\u0001\u0010L\"\u0006\bÝ\u0001\u0010\u009c\u0001R(\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b*\u0010Þ\u0001\u001a\u0005\bß\u0001\u0010p\"\u0006\bà\u0001\u0010á\u0001R(\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b,\u0010â\u0001\u001a\u0005\bã\u0001\u0010r\"\u0006\bä\u0001\u0010å\u0001R(\u0010.\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b.\u0010æ\u0001\u001a\u0005\bç\u0001\u0010t\"\u0006\bè\u0001\u0010é\u0001R(\u00100\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b0\u0010ê\u0001\u001a\u0005\bë\u0001\u0010v\"\u0006\bì\u0001\u0010í\u0001R(\u00101\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b1\u0010\u0099\u0001\u001a\u0005\bî\u0001\u0010L\"\u0006\bï\u0001\u0010\u009c\u0001R(\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b3\u0010ð\u0001\u001a\u0005\bñ\u0001\u0010y\"\u0006\bò\u0001\u0010ó\u0001R(\u00104\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b4\u0010\u0099\u0001\u001a\u0005\bô\u0001\u0010L\"\u0006\bõ\u0001\u0010\u009c\u0001R(\u00106\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b6\u0010ö\u0001\u001a\u0005\b÷\u0001\u0010|\"\u0006\bø\u0001\u0010ù\u0001R\u001e\u00107\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b7\u0010\u0099\u0001\u001a\u0005\bú\u0001\u0010LR.\u00109\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001088\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b9\u0010û\u0001\u001a\u0005\bü\u0001\u0010\u007f\"\u0006\bý\u0001\u0010þ\u0001R(\u0010:\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b:\u0010Ó\u0001\u001a\u0005\bÿ\u0001\u0010j\"\u0006\b\u0080\u0002\u0010Õ\u0001R:\u0010<\u001a\u0016\u0012\u0004\u0012\u00020;\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020;\u0018\u0001`\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b<\u0010·\u0001\u001a\u0005\b\u0081\u0002\u0010\\\"\u0006\b\u0082\u0002\u0010º\u0001R)\u0010=\u001a\u0004\u0018\u00010;8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\b=\u0010\u0083\u0002\u001a\u0006\b\u0084\u0002\u0010\u0083\u0001\"\u0006\b\u0085\u0002\u0010\u0086\u0002R(\u0010>\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b>\u0010\u0099\u0001\u001a\u0005\b\u0087\u0002\u0010L\"\u0006\b\u0088\u0002\u0010\u009c\u0001R(\u0010?\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b?\u0010\u0099\u0001\u001a\u0005\b\u0089\u0002\u0010L\"\u0006\b\u008a\u0002\u0010\u009c\u0001R(\u0010@\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b@\u0010\u0099\u0001\u001a\u0005\b\u008b\u0002\u0010L\"\u0006\b\u008c\u0002\u0010\u009c\u0001R(\u0010A\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\bA\u0010\u0099\u0001\u001a\u0005\b\u008d\u0002\u0010L\"\u0006\b\u008e\u0002\u0010\u009c\u0001R(\u0010B\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\bB\u0010\u0099\u0001\u001a\u0005\b\u008f\u0002\u0010L\"\u0006\b\u0090\u0002\u0010\u009c\u0001R(\u0010C\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\bC\u0010\u0099\u0001\u001a\u0005\b\u0091\u0002\u0010L\"\u0006\b\u0092\u0002\u0010\u009c\u0001R)\u0010E\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\bE\u0010\u0093\u0002\u001a\u0006\b\u0094\u0002\u0010\u008b\u0001\"\u0006\b\u0095\u0002\u0010\u0096\u0002R\u0018\u0010F\u001a\u00020\u00028\u0006¢\u0006\r\n\u0005\bF\u0010\u0095\u0001\u001a\u0004\bF\u0010J¨\u0006\u0097\u0002"}, d2 = {"LHg/AXWzg4r;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "shareScreen", "", "shareScreenTitle", "shareScreenNarration", "shareScreenText", "LHg/PGzD6265;", "shareScreenMetaMap", "amountLabel", "dateTimeLabel", "", "txnDate", "status", "statusLogoUrl", "amount", "amountInWords", PayUtility.CURRENCY, "closingBalance", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "referenceIds", "", "referenceIdMap", "detailNarration", "txnIndicator", "LHg/JQAVH;", "firstInstrument", "secondInstrument", "", "cstorderItem", "message", "responseCode", "", "httpCode", "isRetryAble", "merchantType", "LHg/H8UuVVi;", "repeatPayment", "notes", "LKg/XbU7b;", "timeline", "LHg/N1vNRFSd;", "ctasMap", "LHg/RFQ3AA8;", "chatRedirectInfo", "LHg/U080F;", "location", "txnType", "LHg/XbU7b;", "currencyConversionDetails", "reportCode", "LHg/GU39Hcg;", "extraInfo", "footerLogoUrl", "", "tags", "tagsUpdationEnable", "LHg/XR9Xco;", "refundDetails", "parentDetails", "uthCategory", "accType", "txnAmountColour", "paymentMode", "paymentModeLogoUrl", "txnDescription", "LHg/ItX6BnZf;", "txnDescInformatoryMsg", "isOfflineTxn", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LHg/PGzD6265;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;LHg/H8UuVVi;Ljava/lang/String;LKg/XbU7b;LHg/N1vNRFSd;LHg/RFQ3AA8;LHg/U080F;Ljava/lang/String;LHg/XbU7b;Ljava/lang/String;LHg/GU39Hcg;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/ArrayList;LHg/XR9Xco;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LHg/ItX6BnZf;Z)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()LHg/PGzD6265;", "component6", "component7", "component8", "()Ljava/lang/Long;", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "()Ljava/util/ArrayList;", "component16", "()Ljava/util/Map;", "component17", "component18", "component19", "component20", "component21", "()Ljava/lang/Object;", "component22", "component23", "component24", "()Ljava/lang/Integer;", "component25", "()Ljava/lang/Boolean;", "component26", "component27", "()LHg/H8UuVVi;", "component28", "component29", "()LKg/XbU7b;", "component30", "()LHg/N1vNRFSd;", "component31", "()LHg/RFQ3AA8;", "component32", "()LHg/U080F;", "component33", "component34", "()LHg/XbU7b;", "component35", "component36", "()LHg/GU39Hcg;", "component37", "component38", "()Ljava/util/List;", "component39", "component40", "component41", "()LHg/XR9Xco;", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "()LHg/ItX6BnZf;", "component49", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LHg/PGzD6265;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;LHg/H8UuVVi;Ljava/lang/String;LKg/XbU7b;LHg/N1vNRFSd;LHg/RFQ3AA8;LHg/U080F;Ljava/lang/String;LHg/XbU7b;Ljava/lang/String;LHg/GU39Hcg;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/ArrayList;LHg/XR9Xco;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LHg/ItX6BnZf;Z)LHg/AXWzg4r;", "toString", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "getShareScreen", "setShareScreen", "(Z)V", "Ljava/lang/String;", "getShareScreenTitle", "setShareScreenTitle", "(Ljava/lang/String;)V", "getShareScreenNarration", "setShareScreenNarration", "getShareScreenText", "setShareScreenText", "LHg/PGzD6265;", "getShareScreenMetaMap", "setShareScreenMetaMap", "(LHg/PGzD6265;)V", "getAmountLabel", "setAmountLabel", "getDateTimeLabel", "setDateTimeLabel", "Ljava/lang/Long;", "getTxnDate", "getStatus", "setStatus", "getStatusLogoUrl", "setStatusLogoUrl", "getAmount", "setAmount", "getAmountInWords", "setAmountInWords", "getCurrency", "setCurrency", "getClosingBalance", "setClosingBalance", "Ljava/util/ArrayList;", "getReferenceIds", "setReferenceIds", "(Ljava/util/ArrayList;)V", "Ljava/util/Map;", "getReferenceIdMap", "setReferenceIdMap", "(Ljava/util/Map;)V", "getDetailNarration", "setDetailNarration", "getTxnIndicator", "setTxnIndicator", "getFirstInstrument", "setFirstInstrument", "getSecondInstrument", "setSecondInstrument", "Ljava/lang/Object;", "getCstorderItem", "setCstorderItem", "(Ljava/lang/Object;)V", "getMessage", "setMessage", "getResponseCode", "setResponseCode", "Ljava/lang/Integer;", "getHttpCode", "setHttpCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Boolean;", "setRetryAble", "(Ljava/lang/Boolean;)V", "getMerchantType", "setMerchantType", "LHg/H8UuVVi;", "getRepeatPayment", "setRepeatPayment", "(LHg/H8UuVVi;)V", "getNotes", "setNotes", "LKg/XbU7b;", "getTimeline", "setTimeline", "(LKg/XbU7b;)V", "LHg/N1vNRFSd;", "getCtasMap", "setCtasMap", "(LHg/N1vNRFSd;)V", "LHg/RFQ3AA8;", "getChatRedirectInfo", "setChatRedirectInfo", "(LHg/RFQ3AA8;)V", "LHg/U080F;", "getLocation", "setLocation", "(LHg/U080F;)V", "getTxnType", "setTxnType", "LHg/XbU7b;", "getCurrencyConversionDetails", "setCurrencyConversionDetails", "(LHg/XbU7b;)V", "getReportCode", "setReportCode", "LHg/GU39Hcg;", "getExtraInfo", "setExtraInfo", "(LHg/GU39Hcg;)V", "getFooterLogoUrl", "Ljava/util/List;", "getTags", "setTags", "(Ljava/util/List;)V", "getTagsUpdationEnable", "setTagsUpdationEnable", "getRefundDetails", "setRefundDetails", "LHg/XR9Xco;", "getParentDetails", "setParentDetails", "(LHg/XR9Xco;)V", "getUthCategory", "setUthCategory", "getAccType", "setAccType", "getTxnAmountColour", "setTxnAmountColour", "getPaymentMode", "setPaymentMode", "getPaymentModeLogoUrl", "setPaymentModeLogoUrl", "getTxnDescription", "setTxnDescription", "LHg/ItX6BnZf;", "getTxnDescInformatoryMsg", "setTxnDescInformatoryMsg", "(LHg/ItX6BnZf;)V", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PassbookTransactionHistoryResponse extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("accType")
    private String accType;

    @SerializedName("amount")
    private String amount;

    @SerializedName("amountInWords")
    private String amountInWords;

    @SerializedName("amountLabel")
    private String amountLabel;

    @SerializedName("chatRedirectInfo")
    private ChatRedirectInfo chatRedirectInfo;

    @SerializedName("closingBalance")
    private String closingBalance;

    @SerializedName("cstorderItem")
    private Object cstorderItem;

    @SerializedName("ctasMap")
    private CtasMap ctasMap;

    @SerializedName(PayUtility.CURRENCY)
    private String currency;

    @SerializedName("internationalCurrencyConversionDetails")
    private CurrencyConversionDetailsDto currencyConversionDetails;

    @SerializedName("dateTimeLabel")
    private String dateTimeLabel;

    @SerializedName("detailNarration")
    private String detailNarration;

    @SerializedName("extraInfo")
    private ExtraInfo extraInfo;

    @SerializedName("firstInstrument")
    private ArrayList<Instrument> firstInstrument;

    @SerializedName("footerLogoUrl")
    private final String footerLogoUrl;

    @SerializedName("httpCode")
    private Integer httpCode;
    private final boolean isOfflineTxn;

    @SerializedName("isRetryAble")
    private Boolean isRetryAble;

    @SerializedName("location")
    private Location location;

    @SerializedName("merchantType")
    private String merchantType;

    @SerializedName("message")
    private String message;

    @SerializedName("notes")
    private String notes;

    @SerializedName("parentDetails")
    private RefundOrOriginalPaymentDetailsDto parentDetails;

    @SerializedName("paymentMode")
    private String paymentMode;

    @SerializedName("paymentModeLogoUrl")
    private String paymentModeLogoUrl;

    @SerializedName("referenceIdMap")
    private Map<String, String> referenceIdMap;

    @SerializedName("referenceIds")
    private ArrayList<String> referenceIds;

    @SerializedName("refundDetails")
    private ArrayList<RefundOrOriginalPaymentDetailsDto> refundDetails;

    @SerializedName("repeatPayment")
    private RepeatPayment repeatPayment;

    @SerializedName("reportCode")
    private String reportCode;

    @SerializedName("responseCode")
    private String responseCode;

    @SerializedName("secondInstrument")
    private ArrayList<Instrument> secondInstrument;

    @SerializedName("shareScreen")
    private boolean shareScreen;

    @SerializedName("shareScreenMetaMap")
    private ShareScreenMetaMap shareScreenMetaMap;

    @SerializedName("shareScreenNarration")
    private String shareScreenNarration;

    @SerializedName("shareScreenText")
    private String shareScreenText;

    @SerializedName("shareScreenTitle")
    private String shareScreenTitle;

    @SerializedName("status")
    private String status;

    @SerializedName("statusLogoUrl")
    private String statusLogoUrl;

    @SerializedName("tags")
    private List<String> tags;

    @SerializedName("tagsUpdationEnable")
    private Boolean tagsUpdationEnable;

    @SerializedName("timeline")
    private Timeline timeline;

    @SerializedName("txnAmountColour")
    private String txnAmountColour;

    @SerializedName("txnDate")
    private final Long txnDate;

    @SerializedName("txnDescInformatoryMsg")
    private TxnDescInformatoryMsg txnDescInformatoryMsg;

    @SerializedName("txnDescription")
    private String txnDescription;

    @SerializedName("txnIndicator")
    private String txnIndicator;

    @SerializedName("txnType")
    private String txnType;

    @SerializedName("uthCategory")
    private String uthCategory;

    public PassbookTransactionHistoryResponse() {
        this(false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, 131071, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShareScreen() {
        return this.shareScreen;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getStatusLogoUrl() {
        return this.statusLogoUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAmountInWords() {
        return this.amountInWords;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getClosingBalance() {
        return this.closingBalance;
    }

    public final ArrayList<String> component15() {
        return this.referenceIds;
    }

    public final Map<String, String> component16() {
        return this.referenceIdMap;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getDetailNarration() {
        return this.detailNarration;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getTxnIndicator() {
        return this.txnIndicator;
    }

    public final ArrayList<Instrument> component19() {
        return this.firstInstrument;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getShareScreenTitle() {
        return this.shareScreenTitle;
    }

    public final ArrayList<Instrument> component20() {
        return this.secondInstrument;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Object getCstorderItem() {
        return this.cstorderItem;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getResponseCode() {
        return this.responseCode;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Integer getHttpCode() {
        return this.httpCode;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Boolean getIsRetryAble() {
        return this.isRetryAble;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getMerchantType() {
        return this.merchantType;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final RepeatPayment getRepeatPayment() {
        return this.repeatPayment;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Timeline getTimeline() {
        return this.timeline;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShareScreenNarration() {
        return this.shareScreenNarration;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final CtasMap getCtasMap() {
        return this.ctasMap;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final ChatRedirectInfo getChatRedirectInfo() {
        return this.chatRedirectInfo;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getTxnType() {
        return this.txnType;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final CurrencyConversionDetailsDto getCurrencyConversionDetails() {
        return this.currencyConversionDetails;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getReportCode() {
        return this.reportCode;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final ExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getFooterLogoUrl() {
        return this.footerLogoUrl;
    }

    public final List<String> component38() {
        return this.tags;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final Boolean getTagsUpdationEnable() {
        return this.tagsUpdationEnable;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShareScreenText() {
        return this.shareScreenText;
    }

    public final ArrayList<RefundOrOriginalPaymentDetailsDto> component40() {
        return this.refundDetails;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final RefundOrOriginalPaymentDetailsDto getParentDetails() {
        return this.parentDetails;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getUthCategory() {
        return this.uthCategory;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final String getAccType() {
        return this.accType;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final String getTxnAmountColour() {
        return this.txnAmountColour;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final String getPaymentModeLogoUrl() {
        return this.paymentModeLogoUrl;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final String getTxnDescription() {
        return this.txnDescription;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final TxnDescInformatoryMsg getTxnDescInformatoryMsg() {
        return this.txnDescInformatoryMsg;
    }

    /* JADX INFO: renamed from: component49, reason: from getter */
    public final boolean getIsOfflineTxn() {
        return this.isOfflineTxn;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ShareScreenMetaMap getShareScreenMetaMap() {
        return this.shareScreenMetaMap;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAmountLabel() {
        return this.amountLabel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDateTimeLabel() {
        return this.dateTimeLabel;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getTxnDate() {
        return this.txnDate;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final PassbookTransactionHistoryResponse copy(boolean shareScreen, String shareScreenTitle, String shareScreenNarration, String shareScreenText, ShareScreenMetaMap shareScreenMetaMap, String amountLabel, String dateTimeLabel, Long txnDate, String status, String statusLogoUrl, String amount, String amountInWords, String currency, String closingBalance, ArrayList<String> referenceIds, Map<String, String> referenceIdMap, String detailNarration, String txnIndicator, ArrayList<Instrument> firstInstrument, ArrayList<Instrument> secondInstrument, Object cstorderItem, String message, String responseCode, Integer httpCode, Boolean isRetryAble, String merchantType, RepeatPayment repeatPayment, String notes, Timeline timeline, CtasMap ctasMap, ChatRedirectInfo chatRedirectInfo, Location location, String txnType, CurrencyConversionDetailsDto currencyConversionDetails, String reportCode, ExtraInfo extraInfo, String footerLogoUrl, List<String> tags, Boolean tagsUpdationEnable, ArrayList<RefundOrOriginalPaymentDetailsDto> refundDetails, RefundOrOriginalPaymentDetailsDto parentDetails, String uthCategory, String accType, String txnAmountColour, String paymentMode, String paymentModeLogoUrl, String txnDescription, TxnDescInformatoryMsg txnDescInformatoryMsg, boolean isOfflineTxn) {
        return new PassbookTransactionHistoryResponse(shareScreen, shareScreenTitle, shareScreenNarration, shareScreenText, shareScreenMetaMap, amountLabel, dateTimeLabel, txnDate, status, statusLogoUrl, amount, amountInWords, currency, closingBalance, referenceIds, referenceIdMap, detailNarration, txnIndicator, firstInstrument, secondInstrument, cstorderItem, message, responseCode, httpCode, isRetryAble, merchantType, repeatPayment, notes, timeline, ctasMap, chatRedirectInfo, location, txnType, currencyConversionDetails, reportCode, extraInfo, footerLogoUrl, tags, tagsUpdationEnable, refundDetails, parentDetails, uthCategory, accType, txnAmountColour, paymentMode, paymentModeLogoUrl, txnDescription, txnDescInformatoryMsg, isOfflineTxn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PassbookTransactionHistoryResponse)) {
            return false;
        }
        PassbookTransactionHistoryResponse passbookTransactionHistoryResponse = (PassbookTransactionHistoryResponse) other;
        return this.shareScreen == passbookTransactionHistoryResponse.shareScreen && Intrinsics.areEqual(this.shareScreenTitle, passbookTransactionHistoryResponse.shareScreenTitle) && Intrinsics.areEqual(this.shareScreenNarration, passbookTransactionHistoryResponse.shareScreenNarration) && Intrinsics.areEqual(this.shareScreenText, passbookTransactionHistoryResponse.shareScreenText) && Intrinsics.areEqual(this.shareScreenMetaMap, passbookTransactionHistoryResponse.shareScreenMetaMap) && Intrinsics.areEqual(this.amountLabel, passbookTransactionHistoryResponse.amountLabel) && Intrinsics.areEqual(this.dateTimeLabel, passbookTransactionHistoryResponse.dateTimeLabel) && Intrinsics.areEqual(this.txnDate, passbookTransactionHistoryResponse.txnDate) && Intrinsics.areEqual(this.status, passbookTransactionHistoryResponse.status) && Intrinsics.areEqual(this.statusLogoUrl, passbookTransactionHistoryResponse.statusLogoUrl) && Intrinsics.areEqual(this.amount, passbookTransactionHistoryResponse.amount) && Intrinsics.areEqual(this.amountInWords, passbookTransactionHistoryResponse.amountInWords) && Intrinsics.areEqual(this.currency, passbookTransactionHistoryResponse.currency) && Intrinsics.areEqual(this.closingBalance, passbookTransactionHistoryResponse.closingBalance) && Intrinsics.areEqual(this.referenceIds, passbookTransactionHistoryResponse.referenceIds) && Intrinsics.areEqual(this.referenceIdMap, passbookTransactionHistoryResponse.referenceIdMap) && Intrinsics.areEqual(this.detailNarration, passbookTransactionHistoryResponse.detailNarration) && Intrinsics.areEqual(this.txnIndicator, passbookTransactionHistoryResponse.txnIndicator) && Intrinsics.areEqual(this.firstInstrument, passbookTransactionHistoryResponse.firstInstrument) && Intrinsics.areEqual(this.secondInstrument, passbookTransactionHistoryResponse.secondInstrument) && Intrinsics.areEqual(this.cstorderItem, passbookTransactionHistoryResponse.cstorderItem) && Intrinsics.areEqual(this.message, passbookTransactionHistoryResponse.message) && Intrinsics.areEqual(this.responseCode, passbookTransactionHistoryResponse.responseCode) && Intrinsics.areEqual(this.httpCode, passbookTransactionHistoryResponse.httpCode) && Intrinsics.areEqual(this.isRetryAble, passbookTransactionHistoryResponse.isRetryAble) && Intrinsics.areEqual(this.merchantType, passbookTransactionHistoryResponse.merchantType) && Intrinsics.areEqual(this.repeatPayment, passbookTransactionHistoryResponse.repeatPayment) && Intrinsics.areEqual(this.notes, passbookTransactionHistoryResponse.notes) && Intrinsics.areEqual(this.timeline, passbookTransactionHistoryResponse.timeline) && Intrinsics.areEqual(this.ctasMap, passbookTransactionHistoryResponse.ctasMap) && Intrinsics.areEqual(this.chatRedirectInfo, passbookTransactionHistoryResponse.chatRedirectInfo) && Intrinsics.areEqual(this.location, passbookTransactionHistoryResponse.location) && Intrinsics.areEqual(this.txnType, passbookTransactionHistoryResponse.txnType) && Intrinsics.areEqual(this.currencyConversionDetails, passbookTransactionHistoryResponse.currencyConversionDetails) && Intrinsics.areEqual(this.reportCode, passbookTransactionHistoryResponse.reportCode) && Intrinsics.areEqual(this.extraInfo, passbookTransactionHistoryResponse.extraInfo) && Intrinsics.areEqual(this.footerLogoUrl, passbookTransactionHistoryResponse.footerLogoUrl) && Intrinsics.areEqual(this.tags, passbookTransactionHistoryResponse.tags) && Intrinsics.areEqual(this.tagsUpdationEnable, passbookTransactionHistoryResponse.tagsUpdationEnable) && Intrinsics.areEqual(this.refundDetails, passbookTransactionHistoryResponse.refundDetails) && Intrinsics.areEqual(this.parentDetails, passbookTransactionHistoryResponse.parentDetails) && Intrinsics.areEqual(this.uthCategory, passbookTransactionHistoryResponse.uthCategory) && Intrinsics.areEqual(this.accType, passbookTransactionHistoryResponse.accType) && Intrinsics.areEqual(this.txnAmountColour, passbookTransactionHistoryResponse.txnAmountColour) && Intrinsics.areEqual(this.paymentMode, passbookTransactionHistoryResponse.paymentMode) && Intrinsics.areEqual(this.paymentModeLogoUrl, passbookTransactionHistoryResponse.paymentModeLogoUrl) && Intrinsics.areEqual(this.txnDescription, passbookTransactionHistoryResponse.txnDescription) && Intrinsics.areEqual(this.txnDescInformatoryMsg, passbookTransactionHistoryResponse.txnDescInformatoryMsg) && this.isOfflineTxn == passbookTransactionHistoryResponse.isOfflineTxn;
    }

    public final String getAccType() {
        return this.accType;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getAmountInWords() {
        return this.amountInWords;
    }

    public final String getAmountLabel() {
        return this.amountLabel;
    }

    public final ChatRedirectInfo getChatRedirectInfo() {
        return this.chatRedirectInfo;
    }

    public final String getClosingBalance() {
        return this.closingBalance;
    }

    public final Object getCstorderItem() {
        return this.cstorderItem;
    }

    public final CtasMap getCtasMap() {
        return this.ctasMap;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final CurrencyConversionDetailsDto getCurrencyConversionDetails() {
        return this.currencyConversionDetails;
    }

    public final String getDateTimeLabel() {
        return this.dateTimeLabel;
    }

    public final String getDetailNarration() {
        return this.detailNarration;
    }

    public final ExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public final ArrayList<Instrument> getFirstInstrument() {
        return this.firstInstrument;
    }

    public final String getFooterLogoUrl() {
        return this.footerLogoUrl;
    }

    public final Integer getHttpCode() {
        return this.httpCode;
    }

    public final Location getLocation() {
        return this.location;
    }

    public final String getMerchantType() {
        return this.merchantType;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final RefundOrOriginalPaymentDetailsDto getParentDetails() {
        return this.parentDetails;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final String getPaymentModeLogoUrl() {
        return this.paymentModeLogoUrl;
    }

    public final Map<String, String> getReferenceIdMap() {
        return this.referenceIdMap;
    }

    public final ArrayList<String> getReferenceIds() {
        return this.referenceIds;
    }

    public final ArrayList<RefundOrOriginalPaymentDetailsDto> getRefundDetails() {
        return this.refundDetails;
    }

    public final RepeatPayment getRepeatPayment() {
        return this.repeatPayment;
    }

    public final String getReportCode() {
        return this.reportCode;
    }

    public final String getResponseCode() {
        return this.responseCode;
    }

    public final ArrayList<Instrument> getSecondInstrument() {
        return this.secondInstrument;
    }

    public final boolean getShareScreen() {
        return this.shareScreen;
    }

    public final ShareScreenMetaMap getShareScreenMetaMap() {
        return this.shareScreenMetaMap;
    }

    public final String getShareScreenNarration() {
        return this.shareScreenNarration;
    }

    public final String getShareScreenText() {
        return this.shareScreenText;
    }

    public final String getShareScreenTitle() {
        return this.shareScreenTitle;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStatusLogoUrl() {
        return this.statusLogoUrl;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final Boolean getTagsUpdationEnable() {
        return this.tagsUpdationEnable;
    }

    public final Timeline getTimeline() {
        return this.timeline;
    }

    public final String getTxnAmountColour() {
        return this.txnAmountColour;
    }

    public final Long getTxnDate() {
        return this.txnDate;
    }

    public final TxnDescInformatoryMsg getTxnDescInformatoryMsg() {
        return this.txnDescInformatoryMsg;
    }

    public final String getTxnDescription() {
        return this.txnDescription;
    }

    public final String getTxnIndicator() {
        return this.txnIndicator;
    }

    public final String getTxnType() {
        return this.txnType;
    }

    public final String getUthCategory() {
        return this.uthCategory;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.shareScreen) * 31;
        String str = this.shareScreenTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.shareScreenNarration;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shareScreenText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ShareScreenMetaMap shareScreenMetaMap = this.shareScreenMetaMap;
        int iHashCode5 = (iHashCode4 + (shareScreenMetaMap == null ? 0 : shareScreenMetaMap.hashCode())) * 31;
        String str4 = this.amountLabel;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dateTimeLabel;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l10 = this.txnDate;
        int iHashCode8 = (iHashCode7 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str6 = this.status;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.statusLogoUrl;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.amount;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.amountInWords;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.currency;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.closingBalance;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        ArrayList<String> arrayList = this.referenceIds;
        int iHashCode15 = (iHashCode14 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Map<String, String> map = this.referenceIdMap;
        int iHashCode16 = (iHashCode15 + (map == null ? 0 : map.hashCode())) * 31;
        String str12 = this.detailNarration;
        int iHashCode17 = (iHashCode16 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.txnIndicator;
        int iHashCode18 = (iHashCode17 + (str13 == null ? 0 : str13.hashCode())) * 31;
        ArrayList<Instrument> arrayList2 = this.firstInstrument;
        int iHashCode19 = (iHashCode18 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        ArrayList<Instrument> arrayList3 = this.secondInstrument;
        int iHashCode20 = (iHashCode19 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
        Object obj = this.cstorderItem;
        int iHashCode21 = (iHashCode20 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str14 = this.message;
        int iHashCode22 = (iHashCode21 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.responseCode;
        int iHashCode23 = (iHashCode22 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Integer num = this.httpCode;
        int iHashCode24 = (iHashCode23 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.isRetryAble;
        int iHashCode25 = (iHashCode24 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str16 = this.merchantType;
        int iHashCode26 = (iHashCode25 + (str16 == null ? 0 : str16.hashCode())) * 31;
        RepeatPayment repeatPayment = this.repeatPayment;
        int iHashCode27 = (iHashCode26 + (repeatPayment == null ? 0 : repeatPayment.hashCode())) * 31;
        String str17 = this.notes;
        int iHashCode28 = (iHashCode27 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Timeline timeline = this.timeline;
        int iHashCode29 = (iHashCode28 + (timeline == null ? 0 : timeline.hashCode())) * 31;
        CtasMap ctasMap = this.ctasMap;
        int iHashCode30 = (iHashCode29 + (ctasMap == null ? 0 : ctasMap.hashCode())) * 31;
        ChatRedirectInfo chatRedirectInfo = this.chatRedirectInfo;
        int iHashCode31 = (iHashCode30 + (chatRedirectInfo == null ? 0 : chatRedirectInfo.hashCode())) * 31;
        Location location = this.location;
        int iHashCode32 = (iHashCode31 + (location == null ? 0 : location.hashCode())) * 31;
        String str18 = this.txnType;
        int iHashCode33 = (iHashCode32 + (str18 == null ? 0 : str18.hashCode())) * 31;
        CurrencyConversionDetailsDto currencyConversionDetailsDto = this.currencyConversionDetails;
        int iHashCode34 = (iHashCode33 + (currencyConversionDetailsDto == null ? 0 : currencyConversionDetailsDto.hashCode())) * 31;
        String str19 = this.reportCode;
        int iHashCode35 = (iHashCode34 + (str19 == null ? 0 : str19.hashCode())) * 31;
        ExtraInfo extraInfo = this.extraInfo;
        int iHashCode36 = (iHashCode35 + (extraInfo == null ? 0 : extraInfo.hashCode())) * 31;
        String str20 = this.footerLogoUrl;
        int iHashCode37 = (iHashCode36 + (str20 == null ? 0 : str20.hashCode())) * 31;
        List<String> list = this.tags;
        int iHashCode38 = (iHashCode37 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool2 = this.tagsUpdationEnable;
        int iHashCode39 = (iHashCode38 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        ArrayList<RefundOrOriginalPaymentDetailsDto> arrayList4 = this.refundDetails;
        int iHashCode40 = (iHashCode39 + (arrayList4 == null ? 0 : arrayList4.hashCode())) * 31;
        RefundOrOriginalPaymentDetailsDto refundOrOriginalPaymentDetailsDto = this.parentDetails;
        int iHashCode41 = (iHashCode40 + (refundOrOriginalPaymentDetailsDto == null ? 0 : refundOrOriginalPaymentDetailsDto.hashCode())) * 31;
        String str21 = this.uthCategory;
        int iHashCode42 = (iHashCode41 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.accType;
        int iHashCode43 = (iHashCode42 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.txnAmountColour;
        int iHashCode44 = (iHashCode43 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.paymentMode;
        int iHashCode45 = (iHashCode44 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.paymentModeLogoUrl;
        int iHashCode46 = (iHashCode45 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.txnDescription;
        int iHashCode47 = (iHashCode46 + (str26 == null ? 0 : str26.hashCode())) * 31;
        TxnDescInformatoryMsg txnDescInformatoryMsg = this.txnDescInformatoryMsg;
        return ((iHashCode47 + (txnDescInformatoryMsg != null ? txnDescInformatoryMsg.hashCode() : 0)) * 31) + Boolean.hashCode(this.isOfflineTxn);
    }

    public final boolean isOfflineTxn() {
        return this.isOfflineTxn;
    }

    public final Boolean isRetryAble() {
        return this.isRetryAble;
    }

    public final void setAccType(String str) {
        this.accType = str;
    }

    public final void setAmount(String str) {
        this.amount = str;
    }

    public final void setAmountInWords(String str) {
        this.amountInWords = str;
    }

    public final void setAmountLabel(String str) {
        this.amountLabel = str;
    }

    public final void setChatRedirectInfo(ChatRedirectInfo chatRedirectInfo) {
        this.chatRedirectInfo = chatRedirectInfo;
    }

    public final void setClosingBalance(String str) {
        this.closingBalance = str;
    }

    public final void setCstorderItem(Object obj) {
        this.cstorderItem = obj;
    }

    public final void setCtasMap(CtasMap ctasMap) {
        this.ctasMap = ctasMap;
    }

    public final void setCurrency(String str) {
        this.currency = str;
    }

    public final void setCurrencyConversionDetails(CurrencyConversionDetailsDto currencyConversionDetailsDto) {
        this.currencyConversionDetails = currencyConversionDetailsDto;
    }

    public final void setDateTimeLabel(String str) {
        this.dateTimeLabel = str;
    }

    public final void setDetailNarration(String str) {
        this.detailNarration = str;
    }

    public final void setExtraInfo(ExtraInfo extraInfo) {
        this.extraInfo = extraInfo;
    }

    public final void setFirstInstrument(ArrayList<Instrument> arrayList) {
        this.firstInstrument = arrayList;
    }

    public final void setHttpCode(Integer num) {
        this.httpCode = num;
    }

    public final void setLocation(Location location) {
        this.location = location;
    }

    public final void setMerchantType(String str) {
        this.merchantType = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setNotes(String str) {
        this.notes = str;
    }

    public final void setParentDetails(RefundOrOriginalPaymentDetailsDto refundOrOriginalPaymentDetailsDto) {
        this.parentDetails = refundOrOriginalPaymentDetailsDto;
    }

    public final void setPaymentMode(String str) {
        this.paymentMode = str;
    }

    public final void setPaymentModeLogoUrl(String str) {
        this.paymentModeLogoUrl = str;
    }

    public final void setReferenceIdMap(Map<String, String> map) {
        this.referenceIdMap = map;
    }

    public final void setReferenceIds(ArrayList<String> arrayList) {
        this.referenceIds = arrayList;
    }

    public final void setRefundDetails(ArrayList<RefundOrOriginalPaymentDetailsDto> arrayList) {
        this.refundDetails = arrayList;
    }

    public final void setRepeatPayment(RepeatPayment repeatPayment) {
        this.repeatPayment = repeatPayment;
    }

    public final void setReportCode(String str) {
        this.reportCode = str;
    }

    public final void setResponseCode(String str) {
        this.responseCode = str;
    }

    public final void setRetryAble(Boolean bool) {
        this.isRetryAble = bool;
    }

    public final void setSecondInstrument(ArrayList<Instrument> arrayList) {
        this.secondInstrument = arrayList;
    }

    public final void setShareScreen(boolean z10) {
        this.shareScreen = z10;
    }

    public final void setShareScreenMetaMap(ShareScreenMetaMap shareScreenMetaMap) {
        this.shareScreenMetaMap = shareScreenMetaMap;
    }

    public final void setShareScreenNarration(String str) {
        this.shareScreenNarration = str;
    }

    public final void setShareScreenText(String str) {
        this.shareScreenText = str;
    }

    public final void setShareScreenTitle(String str) {
        this.shareScreenTitle = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setStatusLogoUrl(String str) {
        this.statusLogoUrl = str;
    }

    public final void setTags(List<String> list) {
        this.tags = list;
    }

    public final void setTagsUpdationEnable(Boolean bool) {
        this.tagsUpdationEnable = bool;
    }

    public final void setTimeline(Timeline timeline) {
        this.timeline = timeline;
    }

    public final void setTxnAmountColour(String str) {
        this.txnAmountColour = str;
    }

    public final void setTxnDescInformatoryMsg(TxnDescInformatoryMsg txnDescInformatoryMsg) {
        this.txnDescInformatoryMsg = txnDescInformatoryMsg;
    }

    public final void setTxnDescription(String str) {
        this.txnDescription = str;
    }

    public final void setTxnIndicator(String str) {
        this.txnIndicator = str;
    }

    public final void setTxnType(String str) {
        this.txnType = str;
    }

    public final void setUthCategory(String str) {
        this.uthCategory = str;
    }

    public String toString() {
        return "PassbookTransactionHistoryResponse(shareScreen=" + this.shareScreen + ", shareScreenTitle=" + this.shareScreenTitle + ", shareScreenNarration=" + this.shareScreenNarration + ", shareScreenText=" + this.shareScreenText + ", shareScreenMetaMap=" + this.shareScreenMetaMap + ", amountLabel=" + this.amountLabel + ", dateTimeLabel=" + this.dateTimeLabel + ", txnDate=" + this.txnDate + ", status=" + this.status + ", statusLogoUrl=" + this.statusLogoUrl + ", amount=" + this.amount + ", amountInWords=" + this.amountInWords + ", currency=" + this.currency + ", closingBalance=" + this.closingBalance + ", referenceIds=" + this.referenceIds + ", referenceIdMap=" + this.referenceIdMap + ", detailNarration=" + this.detailNarration + ", txnIndicator=" + this.txnIndicator + ", firstInstrument=" + this.firstInstrument + ", secondInstrument=" + this.secondInstrument + ", cstorderItem=" + this.cstorderItem + ", message=" + this.message + ", responseCode=" + this.responseCode + ", httpCode=" + this.httpCode + ", isRetryAble=" + this.isRetryAble + ", merchantType=" + this.merchantType + ", repeatPayment=" + this.repeatPayment + ", notes=" + this.notes + ", timeline=" + this.timeline + ", ctasMap=" + this.ctasMap + ", chatRedirectInfo=" + this.chatRedirectInfo + ", location=" + this.location + ", txnType=" + this.txnType + ", currencyConversionDetails=" + this.currencyConversionDetails + ", reportCode=" + this.reportCode + ", extraInfo=" + this.extraInfo + ", footerLogoUrl=" + this.footerLogoUrl + ", tags=" + this.tags + ", tagsUpdationEnable=" + this.tagsUpdationEnable + ", refundDetails=" + this.refundDetails + ", parentDetails=" + this.parentDetails + ", uthCategory=" + this.uthCategory + ", accType=" + this.accType + ", txnAmountColour=" + this.txnAmountColour + ", paymentMode=" + this.paymentMode + ", paymentModeLogoUrl=" + this.paymentModeLogoUrl + ", txnDescription=" + this.txnDescription + ", txnDescInformatoryMsg=" + this.txnDescInformatoryMsg + ", isOfflineTxn=" + this.isOfflineTxn + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PassbookTransactionHistoryResponse(boolean z10, String str, String str2, String str3, ShareScreenMetaMap shareScreenMetaMap, String str4, String str5, Long l10, String str6, String str7, String str8, String str9, String str10, String str11, ArrayList arrayList, Map map, String str12, String str13, ArrayList arrayList2, ArrayList arrayList3, Object obj, String str14, String str15, Integer num, Boolean bool, String str16, RepeatPayment repeatPayment, String str17, Timeline timeline, CtasMap ctasMap, ChatRedirectInfo chatRedirectInfo, Location location, String str18, CurrencyConversionDetailsDto currencyConversionDetailsDto, String str19, ExtraInfo extraInfo, String str20, List list, Boolean bool2, ArrayList arrayList4, RefundOrOriginalPaymentDetailsDto refundOrOriginalPaymentDetailsDto, String str21, String str22, String str23, String str24, String str25, String str26, TxnDescInformatoryMsg txnDescInformatoryMsg, boolean z11, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z12 = (i10 & 1) != 0 ? false : z10;
        this(z12, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : shareScreenMetaMap, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : l10, (i10 & 256) != 0 ? null : str6, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str7, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str8, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str9, (i10 & 4096) != 0 ? null : str10, (i10 & 8192) != 0 ? null : str11, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : arrayList, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : map, (i10 & 65536) != 0 ? null : str12, (i10 & 131072) != 0 ? null : str13, (i10 & 262144) != 0 ? null : arrayList2, (i10 & 524288) != 0 ? null : arrayList3, (i10 & 1048576) != 0 ? null : obj, (i10 & 2097152) != 0 ? null : str14, (i10 & 4194304) != 0 ? null : str15, (i10 & 8388608) != 0 ? null : num, (i10 & 16777216) != 0 ? null : bool, (i10 & 33554432) != 0 ? null : str16, (i10 & 67108864) != 0 ? null : repeatPayment, (i10 & 134217728) != 0 ? null : str17, (i10 & 268435456) != 0 ? null : timeline, (i10 & 536870912) != 0 ? null : ctasMap, (i10 & 1073741824) != 0 ? null : chatRedirectInfo, (i10 & Integer.MIN_VALUE) != 0 ? null : location, (i11 & 1) != 0 ? null : str18, (i11 & 2) != 0 ? null : currencyConversionDetailsDto, (i11 & 4) != 0 ? null : str19, (i11 & 8) != 0 ? null : extraInfo, (i11 & 16) != 0 ? null : str20, (i11 & 32) != 0 ? null : list, (i11 & 64) != 0 ? Boolean.FALSE : bool2, (i11 & 128) != 0 ? null : arrayList4, (i11 & 256) != 0 ? null : refundOrOriginalPaymentDetailsDto, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str21, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str22, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str23, (i11 & 4096) != 0 ? null : str24, (i11 & 8192) != 0 ? null : str25, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str26, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : txnDescInformatoryMsg, (i11 & 65536) != 0 ? false : z11);
    }

    public PassbookTransactionHistoryResponse(boolean z10, String str, String str2, String str3, ShareScreenMetaMap shareScreenMetaMap, String str4, String str5, Long l10, String str6, String str7, String str8, String str9, String str10, String str11, ArrayList<String> arrayList, Map<String, String> map, String str12, String str13, ArrayList<Instrument> arrayList2, ArrayList<Instrument> arrayList3, Object obj, String str14, String str15, Integer num, Boolean bool, String str16, RepeatPayment repeatPayment, String str17, Timeline timeline, CtasMap ctasMap, ChatRedirectInfo chatRedirectInfo, Location location, String str18, CurrencyConversionDetailsDto currencyConversionDetailsDto, String str19, ExtraInfo extraInfo, String str20, List<String> list, Boolean bool2, ArrayList<RefundOrOriginalPaymentDetailsDto> arrayList4, RefundOrOriginalPaymentDetailsDto refundOrOriginalPaymentDetailsDto, String str21, String str22, String str23, String str24, String str25, String str26, TxnDescInformatoryMsg txnDescInformatoryMsg, boolean z11) {
        this.shareScreen = z10;
        this.shareScreenTitle = str;
        this.shareScreenNarration = str2;
        this.shareScreenText = str3;
        this.shareScreenMetaMap = shareScreenMetaMap;
        this.amountLabel = str4;
        this.dateTimeLabel = str5;
        this.txnDate = l10;
        this.status = str6;
        this.statusLogoUrl = str7;
        this.amount = str8;
        this.amountInWords = str9;
        this.currency = str10;
        this.closingBalance = str11;
        this.referenceIds = arrayList;
        this.referenceIdMap = map;
        this.detailNarration = str12;
        this.txnIndicator = str13;
        this.firstInstrument = arrayList2;
        this.secondInstrument = arrayList3;
        this.cstorderItem = obj;
        this.message = str14;
        this.responseCode = str15;
        this.httpCode = num;
        this.isRetryAble = bool;
        this.merchantType = str16;
        this.repeatPayment = repeatPayment;
        this.notes = str17;
        this.timeline = timeline;
        this.ctasMap = ctasMap;
        this.chatRedirectInfo = chatRedirectInfo;
        this.location = location;
        this.txnType = str18;
        this.currencyConversionDetails = currencyConversionDetailsDto;
        this.reportCode = str19;
        this.extraInfo = extraInfo;
        this.footerLogoUrl = str20;
        this.tags = list;
        this.tagsUpdationEnable = bool2;
        this.refundDetails = arrayList4;
        this.parentDetails = refundOrOriginalPaymentDetailsDto;
        this.uthCategory = str21;
        this.accType = str22;
        this.txnAmountColour = str23;
        this.paymentMode = str24;
        this.paymentModeLogoUrl = str25;
        this.txnDescription = str26;
        this.txnDescInformatoryMsg = txnDescInformatoryMsg;
        this.isOfflineTxn = z11;
    }
}
