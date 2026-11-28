package Io;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: renamed from: Io.HicDZW, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bC\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\bF\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BÙ\u0003\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010(\u001a\u00020\u0002\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010/\u001a\u0016\u0012\u0004\u0012\u00020-\u0018\u00010,j\n\u0012\u0004\u0012\u00020-\u0018\u0001`.\u0012\b\u00100\u001a\u0004\u0018\u00010\u0002\u0012\b\u00101\u001a\u0004\u0018\u00010\u0002\u0012\b\u00102\u001a\u0004\u0018\u00010\u0002\u0012\b\u00103\u001a\u0004\u0018\u00010\u0002\u0012\b\u00104\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u00105\u001a\u00020\f\u0012\b\b\u0002\u00106\u001a\u00020\f¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\f¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0002H\u0007¢\u0006\u0004\b;\u0010<J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010<J\u0010\u0010>\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b>\u0010<J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u0010<J\u0012\u0010@\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b@\u0010<J\u0012\u0010A\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bA\u0010<J\u0012\u0010B\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bB\u0010<J\u0012\u0010C\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bC\u0010<J\u0012\u0010D\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bD\u0010<J\u0012\u0010E\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bE\u0010<J\u0012\u0010F\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bF\u0010GJ\u0012\u0010H\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bH\u0010<J\u0012\u0010I\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bI\u0010<J\u0012\u0010J\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bJ\u0010<J\u0018\u0010K\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\bK\u0010LJ\u0012\u0010M\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bM\u0010<J\u0012\u0010N\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bN\u0010<J\u0012\u0010O\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bO\u0010<J\u0012\u0010P\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bP\u0010<J\u0010\u0010Q\u001a\u00020\u0017HÆ\u0003¢\u0006\u0004\bQ\u0010RJ\u0010\u0010S\u001a\u00020\u0019HÆ\u0003¢\u0006\u0004\bS\u0010TJ\u0012\u0010U\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bU\u0010<J\u0012\u0010V\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bV\u0010<J\u0012\u0010W\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bW\u0010<J\u0012\u0010X\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bX\u0010<J\u0010\u0010Y\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bY\u0010<J\u0012\u0010Z\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bZ\u0010<J\u0012\u0010[\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b[\u0010<J\u0012\u0010\\\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\\\u0010<J\u0012\u0010]\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b]\u0010<J\u0012\u0010^\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b^\u0010<J\u0012\u0010_\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b_\u0010<J\u0012\u0010`\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b`\u0010<J\u0012\u0010a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\ba\u0010<J\u0010\u0010b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bb\u0010<J\u0012\u0010c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bc\u0010<J\u0012\u0010d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bd\u0010<J\u0012\u0010e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\be\u0010<J$\u0010f\u001a\u0016\u0012\u0004\u0012\u00020-\u0018\u00010,j\n\u0012\u0004\u0012\u00020-\u0018\u0001`.HÆ\u0003¢\u0006\u0004\bf\u0010gJ\u0012\u0010h\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bh\u0010<J\u0012\u0010i\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bi\u0010<J\u0012\u0010j\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bj\u0010<J\u0012\u0010k\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bk\u0010<J\u0012\u0010l\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bl\u0010<J\u0010\u0010m\u001a\u00020\fHÆ\u0003¢\u0006\u0004\bm\u0010:J\u0010\u0010n\u001a\u00020\fHÆ\u0003¢\u0006\u0004\bn\u0010:J¶\u0004\u0010o\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u00022\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010(\u001a\u00020\u00022\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010/\u001a\u0016\u0012\u0004\u0012\u00020-\u0018\u00010,j\n\u0012\u0004\u0012\u00020-\u0018\u0001`.2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u00105\u001a\u00020\f2\b\b\u0002\u00106\u001a\u00020\fHÆ\u0001¢\u0006\u0004\bo\u0010pJ\u0010\u0010q\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bq\u0010<J\u0010\u0010s\u001a\u00020rHÖ\u0001¢\u0006\u0004\bs\u0010tJ\u001a\u0010w\u001a\u00020\f2\b\u0010v\u001a\u0004\u0018\u00010uHÖ\u0003¢\u0006\u0004\bw\u0010xR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010y\u001a\u0004\bz\u0010<\"\u0004\b{\u0010|R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010y\u001a\u0004\b}\u0010<R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010y\u001a\u0004\b~\u0010<R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010y\u001a\u0004\b\u007f\u0010<R\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0007\u0010y\u001a\u0005\b\u0080\u0001\u0010<R\u001d\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\b\u0010y\u001a\u0005\b\u0081\u0001\u0010<R\u001d\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\t\u0010y\u001a\u0005\b\u0082\u0001\u0010<R&\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\n\u0010y\u001a\u0005\b\u0083\u0001\u0010<\"\u0005\b\u0084\u0001\u0010|R&\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u000b\u0010y\u001a\u0005\b\u0085\u0001\u0010<\"\u0005\b\u0086\u0001\u0010|R\u001e\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\r\u0010\u0087\u0001\u001a\u0005\b\u0088\u0001\u0010GR\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u000e\u0010y\u001a\u0005\b\u0089\u0001\u0010<R\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u000f\u0010y\u001a\u0005\b\u008a\u0001\u0010<R\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0010\u0010y\u001a\u0005\b\u008b\u0001\u0010<R$\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0012\u0010\u008c\u0001\u001a\u0005\b\u008d\u0001\u0010LR\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0013\u0010y\u001a\u0005\b\u008e\u0001\u0010<R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0014\u0010y\u001a\u0005\b\u008f\u0001\u0010<R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0015\u0010y\u001a\u0005\b\u0090\u0001\u0010<R\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0016\u0010y\u001a\u0005\b\u0091\u0001\u0010<R\u001c\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0018\u0010\u0092\u0001\u001a\u0005\b\u0093\u0001\u0010RR\u001c\u0010\u001a\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001a\u0010\u0094\u0001\u001a\u0005\b\u0095\u0001\u0010TR\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001b\u0010y\u001a\u0005\b\u0096\u0001\u0010<R\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001c\u0010y\u001a\u0005\b\u0097\u0001\u0010<R\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001d\u0010y\u001a\u0005\b\u0098\u0001\u0010<R\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001e\u0010y\u001a\u0005\b\u0099\u0001\u0010<R\u001b\u0010\u001f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001f\u0010y\u001a\u0005\b\u009a\u0001\u0010<R\u001d\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b \u0010y\u001a\u0005\b\u009b\u0001\u0010<R\u001d\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b!\u0010y\u001a\u0005\b\u009c\u0001\u0010<R&\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\"\u0010y\u001a\u0005\b\u009d\u0001\u0010<\"\u0005\b\u009e\u0001\u0010|R&\u0010#\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b#\u0010y\u001a\u0005\b\u009f\u0001\u0010<\"\u0005\b \u0001\u0010|R\u001d\u0010$\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b$\u0010y\u001a\u0005\b¡\u0001\u0010<R&\u0010%\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b%\u0010y\u001a\u0005\b¢\u0001\u0010<\"\u0005\b£\u0001\u0010|R\u001d\u0010&\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b&\u0010y\u001a\u0005\b¤\u0001\u0010<R\u001d\u0010'\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b'\u0010y\u001a\u0005\b¥\u0001\u0010<R\u001b\u0010(\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b(\u0010y\u001a\u0005\b¦\u0001\u0010<R\u001d\u0010)\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b)\u0010y\u001a\u0005\b§\u0001\u0010<R\u001c\u0010*\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010y\u001a\u0004\b*\u0010<R\u001d\u0010+\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b+\u0010y\u001a\u0005\b¨\u0001\u0010<R:\u0010/\u001a\u0016\u0012\u0004\u0012\u00020-\u0018\u00010,j\n\u0012\u0004\u0012\u00020-\u0018\u0001`.8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b/\u0010©\u0001\u001a\u0005\bª\u0001\u0010g\"\u0006\b«\u0001\u0010¬\u0001R&\u00100\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b0\u0010y\u001a\u0005\b\u00ad\u0001\u0010<\"\u0005\b®\u0001\u0010|R&\u00101\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b1\u0010y\u001a\u0005\b¯\u0001\u0010<\"\u0005\b°\u0001\u0010|R&\u00102\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b2\u0010y\u001a\u0005\b±\u0001\u0010<\"\u0005\b²\u0001\u0010|R%\u00103\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\b3\u0010y\u001a\u0004\b3\u0010<\"\u0005\b³\u0001\u0010|R&\u00104\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b4\u0010y\u001a\u0005\b´\u0001\u0010<\"\u0005\bµ\u0001\u0010|R%\u00105\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b5\u0010¶\u0001\u001a\u0004\b5\u0010:\"\u0006\b·\u0001\u0010¸\u0001R%\u00106\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b6\u0010¶\u0001\u001a\u0004\b6\u0010:\"\u0006\b¹\u0001\u0010¸\u0001R\u0013\u0010»\u0001\u001a\u00020\u00028F¢\u0006\u0007\u001a\u0005\bº\u0001\u0010<R\u0015\u0010¿\u0001\u001a\u00030¼\u00018F¢\u0006\b\u001a\u0006\b½\u0001\u0010¾\u0001¨\u0006À\u0001"}, d2 = {"LIo/HicDZW;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", p524r4.HicDZW.KEY_ACC_REF_ID, "umn", "mandateName", "note", "amount", "maxDebitAmount", "createdDate", "validityStartDate", "validityEndDate", "", "updatedApprovalRequest", "mandateApprovalExpireOn", "modifyAllowed", "revokeAllowed", "", "operationsAllowed", "refUrl", "refCategory", "recurrence", "amountRule", "LIo/Bv3FS;", "payer", "LIo/Lx1jI;", "payee", "category", "rrn", "state", "stateMessage", "txnId", "qrData", "narration", "pauseStartDate", "pauseEndDate", "narrationDirection", "recurrenceType", "recurrenceRule", "lastAmount", "type", "purpose", "isIpoTxn", "impInfo", "Ljava/util/ArrayList;", "LIo/VVpVRy;", "Lkotlin/collections/ArrayList;", "timeLineList", "mandateExecutionDate", "mandateExecutionNo", "firstDebitAmount", "isAmountLimit", SFConstants.UPI_LITE_BALANCE, "isShowBalanceLoader", "isQRScanRequest", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LIo/Bv3FS;LIo/Lx1jI;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "checkIsIpoTxn", "()Z", "getTransactionalAmount", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "()Ljava/lang/Boolean;", "component11", "component12", "component13", "component14", "()Ljava/util/List;", "component15", "component16", "component17", "component18", "component19", "()LIo/Bv3FS;", "component20", "()LIo/Lx1jI;", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "()Ljava/util/ArrayList;", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LIo/Bv3FS;LIo/Lx1jI;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)LIo/HicDZW;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccRefId", "setAccRefId", "(Ljava/lang/String;)V", "getUmn", "getMandateName", "getNote", "getAmount", "getMaxDebitAmount", "getCreatedDate", "getValidityStartDate", "setValidityStartDate", "getValidityEndDate", "setValidityEndDate", "Ljava/lang/Boolean;", "getUpdatedApprovalRequest", "getMandateApprovalExpireOn", "getModifyAllowed", "getRevokeAllowed", "Ljava/util/List;", "getOperationsAllowed", "getRefUrl", "getRefCategory", "getRecurrence", "getAmountRule", "LIo/Bv3FS;", "getPayer", "LIo/Lx1jI;", "getPayee", "getCategory", "getRrn", "getState", "getStateMessage", "getTxnId", "getQrData", "getNarration", "getPauseStartDate", "setPauseStartDate", "getPauseEndDate", "setPauseEndDate", "getNarrationDirection", "getRecurrenceType", "setRecurrenceType", "getRecurrenceRule", "getLastAmount", "getType", "getPurpose", "getImpInfo", "Ljava/util/ArrayList;", "getTimeLineList", "setTimeLineList", "(Ljava/util/ArrayList;)V", "getMandateExecutionDate", "setMandateExecutionDate", "getMandateExecutionNo", "setMandateExecutionNo", "getFirstDebitAmount", "setFirstDebitAmount", "setAmountLimit", "getBalance", "setBalance", "Z", "setShowBalanceLoader", "(Z)V", "setQRScanRequest", "getBankFilterType", "bankFilterType", "LHj/XbU7b;", "getMandateTransactionType", "()LHj/XbU7b;", "mandateTransactionType", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MandateItem extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName(p524r4.HicDZW.KEY_ACC_REF_ID)
    private String accRefId;

    @SerializedName("amount")
    private final String amount;

    @SerializedName("amountRule")
    private final String amountRule;

    @SerializedName(SFConstants.UPI_LITE_BALANCE)
    private String balance;

    @SerializedName("category")
    private final String category;

    @SerializedName("createdDate")
    private final String createdDate;

    @SerializedName("firstDebitAmount")
    private String firstDebitAmount;

    @SerializedName("impInfo")
    private final String impInfo;

    @SerializedName("isAmountLimit")
    private String isAmountLimit;

    @SerializedName("isIpoTxn")
    private final String isIpoTxn;

    @SerializedName("isQRScanRequest")
    private boolean isQRScanRequest;

    @SerializedName("isShowBalanceLoader")
    private boolean isShowBalanceLoader;

    @SerializedName("lastAmount")
    private final String lastAmount;

    @SerializedName("mandateApprovalExpireOn")
    private final String mandateApprovalExpireOn;

    @SerializedName("mandateExecutionDate")
    private String mandateExecutionDate;

    @SerializedName("mandateExecutionNo")
    private String mandateExecutionNo;

    @SerializedName("mandateName")
    private final String mandateName;

    @SerializedName("maxDebitAmount")
    private final String maxDebitAmount;

    @SerializedName("modifyAllowed")
    private final String modifyAllowed;

    @SerializedName("narration")
    private final String narration;

    @SerializedName("narrationDirection")
    private final String narrationDirection;

    @SerializedName("note")
    private final String note;

    @SerializedName("operationsAllowed")
    private final List<String> operationsAllowed;

    @SerializedName("pauseEndDate")
    private String pauseEndDate;

    @SerializedName("pauseStartDate")
    private String pauseStartDate;

    @SerializedName("payee")
    private final MandatePayee payee;

    @SerializedName("payer")
    private final MandatePayer payer;

    @SerializedName("purpose")
    private final String purpose;

    @SerializedName("qrData")
    private final String qrData;

    @SerializedName("recurrence")
    private final String recurrence;

    @SerializedName("recurrenceRule")
    private final String recurrenceRule;

    @SerializedName("recurrenceType")
    private String recurrenceType;

    @SerializedName("refCategory")
    private final String refCategory;

    @SerializedName("refUrl")
    private final String refUrl;

    @SerializedName("revokeAllowed")
    private final String revokeAllowed;

    @SerializedName("rrn")
    private final String rrn;

    @SerializedName("state")
    private final String state;

    @SerializedName("stateMessage")
    private final String stateMessage;

    @SerializedName("timeLineList")
    private ArrayList<MandateTimeLineItem> timeLineList;

    @SerializedName("txnId")
    private final String txnId;

    @SerializedName("type")
    private final String type;

    @SerializedName("umn")
    private final String umn;

    @SerializedName("updatedApprovalRequest")
    private final Boolean updatedApprovalRequest;

    @SerializedName("validityEndDate")
    private String validityEndDate;

    @SerializedName("validityStartDate")
    private String validityStartDate;

    public /* synthetic */ MandateItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, String str10, String str11, String str12, List list, String str13, String str14, String str15, String str16, MandatePayer mandatePayer, MandatePayee mandatePayee, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, ArrayList arrayList, String str34, String str35, String str36, String str37, String str38, boolean z10, boolean z11, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, bool, str10, str11, str12, list, str13, str14, str15, str16, mandatePayer, mandatePayee, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, (i11 & 32) != 0 ? null : arrayList, str34, str35, str36, str37, str38, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z10, (i11 & 4096) != 0 ? false : z11);
    }

    public final boolean checkIsIpoTxn() {
        String str = this.isIpoTxn;
        return (str == null || StringsKt.isBlank(str) || !StringsKt.equals(this.isIpoTxn, "Y", true)) ? false : true;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getUpdatedApprovalRequest() {
        return this.updatedApprovalRequest;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMandateApprovalExpireOn() {
        return this.mandateApprovalExpireOn;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getModifyAllowed() {
        return this.modifyAllowed;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getRevokeAllowed() {
        return this.revokeAllowed;
    }

    public final List<String> component14() {
        return this.operationsAllowed;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getRefUrl() {
        return this.refUrl;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getRefCategory() {
        return this.refCategory;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getRecurrence() {
        return this.recurrence;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getAmountRule() {
        return this.amountRule;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final MandatePayer getPayer() {
        return this.payer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUmn() {
        return this.umn;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final MandatePayee getPayee() {
        return this.payee;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getRrn() {
        return this.rrn;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getStateMessage() {
        return this.stateMessage;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getQrData() {
        return this.qrData;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getNarration() {
        return this.narration;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getPauseStartDate() {
        return this.pauseStartDate;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getPauseEndDate() {
        return this.pauseEndDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMandateName() {
        return this.mandateName;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getNarrationDirection() {
        return this.narrationDirection;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getRecurrenceType() {
        return this.recurrenceType;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getRecurrenceRule() {
        return this.recurrenceRule;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getLastAmount() {
        return this.lastAmount;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getPurpose() {
        return this.purpose;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getIsIpoTxn() {
        return this.isIpoTxn;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getImpInfo() {
        return this.impInfo;
    }

    public final ArrayList<MandateTimeLineItem> component38() {
        return this.timeLineList;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final String getMandateExecutionDate() {
        return this.mandateExecutionDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getMandateExecutionNo() {
        return this.mandateExecutionNo;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final String getFirstDebitAmount() {
        return this.firstDebitAmount;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getIsAmountLimit() {
        return this.isAmountLimit;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final String getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final boolean getIsShowBalanceLoader() {
        return this.isShowBalanceLoader;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final boolean getIsQRScanRequest() {
        return this.isQRScanRequest;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMaxDebitAmount() {
        return this.maxDebitAmount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCreatedDate() {
        return this.createdDate;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getValidityStartDate() {
        return this.validityStartDate;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getValidityEndDate() {
        return this.validityEndDate;
    }

    public final MandateItem copy(String accRefId, String umn, String mandateName, String note, String amount, String maxDebitAmount, String createdDate, String validityStartDate, String validityEndDate, Boolean updatedApprovalRequest, String mandateApprovalExpireOn, String modifyAllowed, String revokeAllowed, List<String> operationsAllowed, String refUrl, String refCategory, String recurrence, String amountRule, MandatePayer payer, MandatePayee payee, String category, String rrn, String state, String stateMessage, String txnId, String qrData, String narration, String pauseStartDate, String pauseEndDate, String narrationDirection, String recurrenceType, String recurrenceRule, String lastAmount, String type, String purpose, String isIpoTxn, String impInfo, ArrayList<MandateTimeLineItem> timeLineList, String mandateExecutionDate, String mandateExecutionNo, String firstDebitAmount, String isAmountLimit, String balance, boolean isShowBalanceLoader, boolean isQRScanRequest) {
        Intrinsics.checkNotNullParameter(umn, "umn");
        Intrinsics.checkNotNullParameter(payer, "payer");
        Intrinsics.checkNotNullParameter(payee, "payee");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(type, "type");
        return new MandateItem(accRefId, umn, mandateName, note, amount, maxDebitAmount, createdDate, validityStartDate, validityEndDate, updatedApprovalRequest, mandateApprovalExpireOn, modifyAllowed, revokeAllowed, operationsAllowed, refUrl, refCategory, recurrence, amountRule, payer, payee, category, rrn, state, stateMessage, txnId, qrData, narration, pauseStartDate, pauseEndDate, narrationDirection, recurrenceType, recurrenceRule, lastAmount, type, purpose, isIpoTxn, impInfo, timeLineList, mandateExecutionDate, mandateExecutionNo, firstDebitAmount, isAmountLimit, balance, isShowBalanceLoader, isQRScanRequest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandateItem)) {
            return false;
        }
        MandateItem mandateItem = (MandateItem) other;
        return Intrinsics.areEqual(this.accRefId, mandateItem.accRefId) && Intrinsics.areEqual(this.umn, mandateItem.umn) && Intrinsics.areEqual(this.mandateName, mandateItem.mandateName) && Intrinsics.areEqual(this.note, mandateItem.note) && Intrinsics.areEqual(this.amount, mandateItem.amount) && Intrinsics.areEqual(this.maxDebitAmount, mandateItem.maxDebitAmount) && Intrinsics.areEqual(this.createdDate, mandateItem.createdDate) && Intrinsics.areEqual(this.validityStartDate, mandateItem.validityStartDate) && Intrinsics.areEqual(this.validityEndDate, mandateItem.validityEndDate) && Intrinsics.areEqual(this.updatedApprovalRequest, mandateItem.updatedApprovalRequest) && Intrinsics.areEqual(this.mandateApprovalExpireOn, mandateItem.mandateApprovalExpireOn) && Intrinsics.areEqual(this.modifyAllowed, mandateItem.modifyAllowed) && Intrinsics.areEqual(this.revokeAllowed, mandateItem.revokeAllowed) && Intrinsics.areEqual(this.operationsAllowed, mandateItem.operationsAllowed) && Intrinsics.areEqual(this.refUrl, mandateItem.refUrl) && Intrinsics.areEqual(this.refCategory, mandateItem.refCategory) && Intrinsics.areEqual(this.recurrence, mandateItem.recurrence) && Intrinsics.areEqual(this.amountRule, mandateItem.amountRule) && Intrinsics.areEqual(this.payer, mandateItem.payer) && Intrinsics.areEqual(this.payee, mandateItem.payee) && Intrinsics.areEqual(this.category, mandateItem.category) && Intrinsics.areEqual(this.rrn, mandateItem.rrn) && Intrinsics.areEqual(this.state, mandateItem.state) && Intrinsics.areEqual(this.stateMessage, mandateItem.stateMessage) && Intrinsics.areEqual(this.txnId, mandateItem.txnId) && Intrinsics.areEqual(this.qrData, mandateItem.qrData) && Intrinsics.areEqual(this.narration, mandateItem.narration) && Intrinsics.areEqual(this.pauseStartDate, mandateItem.pauseStartDate) && Intrinsics.areEqual(this.pauseEndDate, mandateItem.pauseEndDate) && Intrinsics.areEqual(this.narrationDirection, mandateItem.narrationDirection) && Intrinsics.areEqual(this.recurrenceType, mandateItem.recurrenceType) && Intrinsics.areEqual(this.recurrenceRule, mandateItem.recurrenceRule) && Intrinsics.areEqual(this.lastAmount, mandateItem.lastAmount) && Intrinsics.areEqual(this.type, mandateItem.type) && Intrinsics.areEqual(this.purpose, mandateItem.purpose) && Intrinsics.areEqual(this.isIpoTxn, mandateItem.isIpoTxn) && Intrinsics.areEqual(this.impInfo, mandateItem.impInfo) && Intrinsics.areEqual(this.timeLineList, mandateItem.timeLineList) && Intrinsics.areEqual(this.mandateExecutionDate, mandateItem.mandateExecutionDate) && Intrinsics.areEqual(this.mandateExecutionNo, mandateItem.mandateExecutionNo) && Intrinsics.areEqual(this.firstDebitAmount, mandateItem.firstDebitAmount) && Intrinsics.areEqual(this.isAmountLimit, mandateItem.isAmountLimit) && Intrinsics.areEqual(this.balance, mandateItem.balance) && this.isShowBalanceLoader == mandateItem.isShowBalanceLoader && this.isQRScanRequest == mandateItem.isQRScanRequest;
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getAmountRule() {
        return this.amountRule;
    }

    public final String getBalance() {
        return this.balance;
    }

    public final String getBankFilterType() {
        return getMandateTransactionType().getBankFilterType();
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getCreatedDate() {
        return this.createdDate;
    }

    public final String getFirstDebitAmount() {
        return this.firstDebitAmount;
    }

    public final String getImpInfo() {
        return this.impInfo;
    }

    public final String getLastAmount() {
        return this.lastAmount;
    }

    public final String getMandateApprovalExpireOn() {
        return this.mandateApprovalExpireOn;
    }

    public final String getMandateExecutionDate() {
        return this.mandateExecutionDate;
    }

    public final String getMandateExecutionNo() {
        return this.mandateExecutionNo;
    }

    public final String getMandateName() {
        return this.mandateName;
    }

    public final Hj.XbU7b getMandateTransactionType() {
        return Oo.MY3jR.eszJ2B0a.rjljd6i(this.recurrence, this.payee.getMcc(), this.purpose);
    }

    public final String getMaxDebitAmount() {
        return this.maxDebitAmount;
    }

    public final String getModifyAllowed() {
        return this.modifyAllowed;
    }

    public final String getNarration() {
        return this.narration;
    }

    public final String getNarrationDirection() {
        return this.narrationDirection;
    }

    public final String getNote() {
        return this.note;
    }

    public final List<String> getOperationsAllowed() {
        return this.operationsAllowed;
    }

    public final String getPauseEndDate() {
        return this.pauseEndDate;
    }

    public final String getPauseStartDate() {
        return this.pauseStartDate;
    }

    public final MandatePayee getPayee() {
        return this.payee;
    }

    public final MandatePayer getPayer() {
        return this.payer;
    }

    public final String getPurpose() {
        return this.purpose;
    }

    public final String getQrData() {
        return this.qrData;
    }

    public final String getRecurrence() {
        return this.recurrence;
    }

    public final String getRecurrenceRule() {
        return this.recurrenceRule;
    }

    public final String getRecurrenceType() {
        return this.recurrenceType;
    }

    public final String getRefCategory() {
        return this.refCategory;
    }

    public final String getRefUrl() {
        return this.refUrl;
    }

    public final String getRevokeAllowed() {
        return this.revokeAllowed;
    }

    public final String getRrn() {
        return this.rrn;
    }

    public final String getState() {
        return this.state;
    }

    public final String getStateMessage() {
        return this.stateMessage;
    }

    public final ArrayList<MandateTimeLineItem> getTimeLineList() {
        return this.timeLineList;
    }

    public final String getTransactionalAmount() {
        String str = this.maxDebitAmount;
        if (str != null && !StringsKt.isBlank(str)) {
            UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
            String str2 = this.maxDebitAmount;
            if (upiUtilsKT.zlPyDfl(str2 != null ? StringsKt.trim((CharSequence) str2).toString() : null) > 0.0d) {
                return String.valueOf(upiUtilsKT.zlPyDfl(this.maxDebitAmount));
            }
        }
        return String.valueOf(UpiUtilsKT.eszJ2B0a.zlPyDfl(this.amount));
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUmn() {
        return this.umn;
    }

    public final Boolean getUpdatedApprovalRequest() {
        return this.updatedApprovalRequest;
    }

    public final String getValidityEndDate() {
        return this.validityEndDate;
    }

    public final String getValidityStartDate() {
        return this.validityStartDate;
    }

    public int hashCode() {
        String str = this.accRefId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.umn.hashCode()) * 31;
        String str2 = this.mandateName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.note;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.amount;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.maxDebitAmount;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.createdDate;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.validityStartDate;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.validityEndDate;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool = this.updatedApprovalRequest;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str9 = this.mandateApprovalExpireOn;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.modifyAllowed;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.revokeAllowed;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        List<String> list = this.operationsAllowed;
        int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
        String str12 = this.refUrl;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.refCategory;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.recurrence;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.amountRule;
        int iHashCode17 = (((((iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31) + this.payer.hashCode()) * 31) + this.payee.hashCode()) * 31;
        String str16 = this.category;
        int iHashCode18 = (iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.rrn;
        int iHashCode19 = (iHashCode18 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.state;
        int iHashCode20 = (iHashCode19 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.stateMessage;
        int iHashCode21 = (((iHashCode20 + (str19 == null ? 0 : str19.hashCode())) * 31) + this.txnId.hashCode()) * 31;
        String str20 = this.qrData;
        int iHashCode22 = (iHashCode21 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.narration;
        int iHashCode23 = (iHashCode22 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.pauseStartDate;
        int iHashCode24 = (iHashCode23 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.pauseEndDate;
        int iHashCode25 = (iHashCode24 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.narrationDirection;
        int iHashCode26 = (iHashCode25 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.recurrenceType;
        int iHashCode27 = (iHashCode26 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.recurrenceRule;
        int iHashCode28 = (iHashCode27 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.lastAmount;
        int iHashCode29 = (((iHashCode28 + (str27 == null ? 0 : str27.hashCode())) * 31) + this.type.hashCode()) * 31;
        String str28 = this.purpose;
        int iHashCode30 = (iHashCode29 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.isIpoTxn;
        int iHashCode31 = (iHashCode30 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.impInfo;
        int iHashCode32 = (iHashCode31 + (str30 == null ? 0 : str30.hashCode())) * 31;
        ArrayList<MandateTimeLineItem> arrayList = this.timeLineList;
        int iHashCode33 = (iHashCode32 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str31 = this.mandateExecutionDate;
        int iHashCode34 = (iHashCode33 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.mandateExecutionNo;
        int iHashCode35 = (iHashCode34 + (str32 == null ? 0 : str32.hashCode())) * 31;
        String str33 = this.firstDebitAmount;
        int iHashCode36 = (iHashCode35 + (str33 == null ? 0 : str33.hashCode())) * 31;
        String str34 = this.isAmountLimit;
        int iHashCode37 = (iHashCode36 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.balance;
        return ((((iHashCode37 + (str35 != null ? str35.hashCode() : 0)) * 31) + Boolean.hashCode(this.isShowBalanceLoader)) * 31) + Boolean.hashCode(this.isQRScanRequest);
    }

    public final String isAmountLimit() {
        return this.isAmountLimit;
    }

    public final String isIpoTxn() {
        return this.isIpoTxn;
    }

    public final boolean isQRScanRequest() {
        return this.isQRScanRequest;
    }

    public final boolean isShowBalanceLoader() {
        return this.isShowBalanceLoader;
    }

    public final void setAccRefId(String str) {
        this.accRefId = str;
    }

    public final void setAmountLimit(String str) {
        this.isAmountLimit = str;
    }

    public final void setBalance(String str) {
        this.balance = str;
    }

    public final void setFirstDebitAmount(String str) {
        this.firstDebitAmount = str;
    }

    public final void setMandateExecutionDate(String str) {
        this.mandateExecutionDate = str;
    }

    public final void setMandateExecutionNo(String str) {
        this.mandateExecutionNo = str;
    }

    public final void setPauseEndDate(String str) {
        this.pauseEndDate = str;
    }

    public final void setPauseStartDate(String str) {
        this.pauseStartDate = str;
    }

    public final void setQRScanRequest(boolean z10) {
        this.isQRScanRequest = z10;
    }

    public final void setRecurrenceType(String str) {
        this.recurrenceType = str;
    }

    public final void setShowBalanceLoader(boolean z10) {
        this.isShowBalanceLoader = z10;
    }

    public final void setTimeLineList(ArrayList<MandateTimeLineItem> arrayList) {
        this.timeLineList = arrayList;
    }

    public final void setValidityEndDate(String str) {
        this.validityEndDate = str;
    }

    public final void setValidityStartDate(String str) {
        this.validityStartDate = str;
    }

    public String toString() {
        return "MandateItem(accRefId=" + this.accRefId + ", umn=" + this.umn + ", mandateName=" + this.mandateName + ", note=" + this.note + ", amount=" + this.amount + ", maxDebitAmount=" + this.maxDebitAmount + ", createdDate=" + this.createdDate + ", validityStartDate=" + this.validityStartDate + ", validityEndDate=" + this.validityEndDate + ", updatedApprovalRequest=" + this.updatedApprovalRequest + ", mandateApprovalExpireOn=" + this.mandateApprovalExpireOn + ", modifyAllowed=" + this.modifyAllowed + ", revokeAllowed=" + this.revokeAllowed + ", operationsAllowed=" + this.operationsAllowed + ", refUrl=" + this.refUrl + ", refCategory=" + this.refCategory + ", recurrence=" + this.recurrence + ", amountRule=" + this.amountRule + ", payer=" + this.payer + ", payee=" + this.payee + ", category=" + this.category + ", rrn=" + this.rrn + ", state=" + this.state + ", stateMessage=" + this.stateMessage + ", txnId=" + this.txnId + ", qrData=" + this.qrData + ", narration=" + this.narration + ", pauseStartDate=" + this.pauseStartDate + ", pauseEndDate=" + this.pauseEndDate + ", narrationDirection=" + this.narrationDirection + ", recurrenceType=" + this.recurrenceType + ", recurrenceRule=" + this.recurrenceRule + ", lastAmount=" + this.lastAmount + ", type=" + this.type + ", purpose=" + this.purpose + ", isIpoTxn=" + this.isIpoTxn + ", impInfo=" + this.impInfo + ", timeLineList=" + this.timeLineList + ", mandateExecutionDate=" + this.mandateExecutionDate + ", mandateExecutionNo=" + this.mandateExecutionNo + ", firstDebitAmount=" + this.firstDebitAmount + ", isAmountLimit=" + this.isAmountLimit + ", balance=" + this.balance + ", isShowBalanceLoader=" + this.isShowBalanceLoader + ", isQRScanRequest=" + this.isQRScanRequest + ")";
    }

    public MandateItem(String str, String umn, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, String str9, String str10, String str11, List<String> list, String str12, String str13, String str14, String str15, MandatePayer payer, MandatePayee payee, String str16, String str17, String str18, String str19, String txnId, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String type, String str28, String str29, String str30, ArrayList<MandateTimeLineItem> arrayList, String str31, String str32, String str33, String str34, String str35, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(umn, "umn");
        Intrinsics.checkNotNullParameter(payer, "payer");
        Intrinsics.checkNotNullParameter(payee, "payee");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.accRefId = str;
        this.umn = umn;
        this.mandateName = str2;
        this.note = str3;
        this.amount = str4;
        this.maxDebitAmount = str5;
        this.createdDate = str6;
        this.validityStartDate = str7;
        this.validityEndDate = str8;
        this.updatedApprovalRequest = bool;
        this.mandateApprovalExpireOn = str9;
        this.modifyAllowed = str10;
        this.revokeAllowed = str11;
        this.operationsAllowed = list;
        this.refUrl = str12;
        this.refCategory = str13;
        this.recurrence = str14;
        this.amountRule = str15;
        this.payer = payer;
        this.payee = payee;
        this.category = str16;
        this.rrn = str17;
        this.state = str18;
        this.stateMessage = str19;
        this.txnId = txnId;
        this.qrData = str20;
        this.narration = str21;
        this.pauseStartDate = str22;
        this.pauseEndDate = str23;
        this.narrationDirection = str24;
        this.recurrenceType = str25;
        this.recurrenceRule = str26;
        this.lastAmount = str27;
        this.type = type;
        this.purpose = str28;
        this.isIpoTxn = str29;
        this.impInfo = str30;
        this.timeLineList = arrayList;
        this.mandateExecutionDate = str31;
        this.mandateExecutionNo = str32;
        this.firstDebitAmount = str33;
        this.isAmountLimit = str34;
        this.balance = str35;
        this.isShowBalanceLoader = z10;
        this.isQRScanRequest = z11;
    }
}
