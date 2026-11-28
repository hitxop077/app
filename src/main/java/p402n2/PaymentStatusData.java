package p402n2;

import com.google.gson.annotations.SerializedName;
import com.paytm.android.chat.bean.MY3jR;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: n2.GU39Hcg, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bD\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b9\b\u0087\b\u0018\u0000 «\u00012\u00020\u0001:\u0002¬\u0001B»\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,\u0012\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b;\u0010<J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010:J\u0012\u0010>\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b>\u0010:J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u0010:J\u0012\u0010@\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b@\u0010:J\u0012\u0010A\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bA\u0010:J\u0012\u0010B\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bB\u0010:J\u0012\u0010C\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bC\u0010:J\u0012\u0010D\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bD\u0010:J\u0012\u0010E\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bE\u0010:J\u0012\u0010F\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bF\u0010:J\u0012\u0010G\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bG\u0010:J\u0012\u0010H\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\bH\u0010IJ\u0012\u0010J\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bJ\u0010:J\u0012\u0010K\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bK\u0010:J\u0012\u0010L\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bL\u0010:J\u0012\u0010M\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bM\u0010:J\u0012\u0010N\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bN\u0010:J\u0012\u0010O\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bO\u0010:J\u0012\u0010P\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bP\u0010:J\u0012\u0010Q\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\bQ\u0010RJ\u0012\u0010S\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bS\u0010:J\u0012\u0010T\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bT\u0010:J\u0012\u0010U\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bU\u0010:J\u0012\u0010V\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bV\u0010:J\u0012\u0010W\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bW\u0010:J\u0012\u0010X\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bX\u0010:J\u0012\u0010Y\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0004\bY\u0010ZJ\u0012\u0010[\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b[\u0010:J\u0012\u0010\\\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\\\u0010:J\u0012\u0010]\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b]\u0010:J\u0012\u0010^\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b^\u0010:J\u0012\u0010_\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b_\u0010:J\u0012\u0010`\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b`\u0010:J\u0012\u0010a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\ba\u0010:J\u0012\u0010b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bb\u0010:J\u0018\u0010c\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,HÆ\u0003¢\u0006\u0004\bc\u0010dJ\u0018\u0010e\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,HÆ\u0003¢\u0006\u0004\be\u0010dJ\u0012\u0010f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bf\u0010:J\u0012\u0010g\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bg\u0010:J\u0012\u0010h\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bh\u0010:J\u0012\u0010i\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bi\u0010:J\u0012\u0010j\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bj\u0010:J\u0012\u0010k\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bk\u0010:J\u0012\u0010l\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bl\u0010:JÄ\u0004\u0010m\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,2\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\bm\u0010nJ\u0010\u0010o\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bo\u0010:J\u0010\u0010p\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bp\u0010qJ\u001a\u0010u\u001a\u00020t2\b\u0010s\u001a\u0004\u0018\u00010rHÖ\u0003¢\u0006\u0004\bu\u0010vR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010w\u001a\u0004\bx\u0010:R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010y\u001a\u0004\bz\u0010<R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010w\u001a\u0004\b{\u0010:R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010w\u001a\u0004\b|\u0010:R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010w\u001a\u0004\b}\u0010:R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010w\u001a\u0004\b~\u0010:R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010w\u001a\u0004\b\u007f\u0010:R\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u000b\u0010w\u001a\u0005\b\u0080\u0001\u0010:R\u001d\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\f\u0010w\u001a\u0005\b\u0081\u0001\u0010:R\u001d\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\r\u0010w\u001a\u0005\b\u0082\u0001\u0010:R\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u000e\u0010w\u001a\u0005\b\u0083\u0001\u0010:R\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u000f\u0010w\u001a\u0005\b\u0084\u0001\u0010:R\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0010\u0010w\u001a\u0005\b\u0085\u0001\u0010:R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0012\u0010\u0086\u0001\u001a\u0005\b\u0087\u0001\u0010IR\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0013\u0010w\u001a\u0005\b\u0088\u0001\u0010:R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0014\u0010w\u001a\u0005\b\u0089\u0001\u0010:R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0015\u0010w\u001a\u0005\b\u008a\u0001\u0010:R\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0016\u0010w\u001a\u0005\b\u008b\u0001\u0010:R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0017\u0010w\u001a\u0005\b\u008c\u0001\u0010:R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0018\u0010w\u001a\u0005\b\u008d\u0001\u0010:R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0019\u0010w\u001a\u0005\b\u008e\u0001\u0010:R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001b\u0010\u008f\u0001\u001a\u0005\b\u0090\u0001\u0010RR\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001c\u0010w\u001a\u0005\b\u0091\u0001\u0010:R\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001d\u0010w\u001a\u0005\b\u0092\u0001\u0010:R\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001e\u0010w\u001a\u0005\b\u0093\u0001\u0010:R\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001f\u0010w\u001a\u0005\b\u0094\u0001\u0010:R\u001d\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b \u0010w\u001a\u0005\b\u0095\u0001\u0010:R\u001d\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b!\u0010w\u001a\u0005\b\u0096\u0001\u0010:R\u001e\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b#\u0010\u0097\u0001\u001a\u0005\b\u0098\u0001\u0010ZR\u001d\u0010$\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b$\u0010w\u001a\u0005\b\u0099\u0001\u0010:R\u001d\u0010%\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b%\u0010w\u001a\u0005\b\u009a\u0001\u0010:R\u001d\u0010&\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b&\u0010w\u001a\u0005\b\u009b\u0001\u0010:R\u001d\u0010'\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b'\u0010w\u001a\u0005\b\u009c\u0001\u0010:R\u001d\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b(\u0010w\u001a\u0005\b\u009d\u0001\u0010:R\u001d\u0010)\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b)\u0010w\u001a\u0005\b\u009e\u0001\u0010:R\u001d\u0010*\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b*\u0010w\u001a\u0005\b\u009f\u0001\u0010:R\u001d\u0010+\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b+\u0010w\u001a\u0005\b \u0001\u0010:R$\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b.\u0010¡\u0001\u001a\u0005\b¢\u0001\u0010dR$\u0010/\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b/\u0010¡\u0001\u001a\u0005\b£\u0001\u0010dR\u001d\u00100\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b0\u0010w\u001a\u0005\b¤\u0001\u0010:R\u001d\u00101\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b1\u0010w\u001a\u0005\b¥\u0001\u0010:R\u001d\u00102\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b2\u0010w\u001a\u0005\b¦\u0001\u0010:R\u001d\u00103\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b3\u0010w\u001a\u0005\b§\u0001\u0010:R\u001d\u00104\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b4\u0010w\u001a\u0005\b¨\u0001\u0010:R\u001d\u00105\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b5\u0010w\u001a\u0005\b©\u0001\u0010:R\u001d\u00106\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b6\u0010w\u001a\u0005\bª\u0001\u0010:¨\u0006\u00ad\u0001"}, d2 = {"Ln2/GU39Hcg;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "txnId", "", "status", "amount", "displayAmount", "mRc", "message", "importantNote", "payeeName", SDKConstants.PAYEE_VPA, SDKConstants.PAYER_VPA, "channel", "deeplinkUrl", "errorMsg", "", "date", "paymentMode", "orderId", "payeeBankAccountNo", "payerBankAccountNo", "themeId", "flowType", "referenceNumber", "LEg/MY3jR;", "themeData", "sender_quick_reply", "receiver_quick_reply", "receiver_preview_text", "sender_preview_text", "sender_desc", "receiver_desc", "Ln2/JQAVH;", "reply", "localised_quick_replies", "inst", "senderAdminText", "receiverAdminText", "senderNote", "recieverNote", "cardTappableStatus", "cardVisibleStatus", "", "Lcom/paytm/android/chat/bean/MY3jR;", "senderCTAArray", "receiverCTAArray", "rrn", "mps", "receiverDeepLink", AddMoneyConstants.THIRD_PARTY_ERROR, "bcReceiverDeepLink", "bcSenderDeepLink", "bcDeepLink", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LEg/MY3jR;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ln2/JQAVH;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "()Ljava/lang/Long;", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "()LEg/MY3jR;", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "()Ln2/JQAVH;", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "()Ljava/util/List;", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LEg/MY3jR;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ln2/JQAVH;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ln2/GU39Hcg;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTxnId", "Ljava/lang/Integer;", "getStatus", "getAmount", "getDisplayAmount", "getMRc", "getMessage", "getImportantNote", "getPayeeName", "getPayeeVpa", "getPayerVpa", "getChannel", "getDeeplinkUrl", "getErrorMsg", "Ljava/lang/Long;", "getDate", "getPaymentMode", "getOrderId", "getPayeeBankAccountNo", "getPayerBankAccountNo", "getThemeId", "getFlowType", "getReferenceNumber", "LEg/MY3jR;", "getThemeData", "getSender_quick_reply", "getReceiver_quick_reply", "getReceiver_preview_text", "getSender_preview_text", "getSender_desc", "getReceiver_desc", "Ln2/JQAVH;", "getReply", "getLocalised_quick_replies", "getInst", "getSenderAdminText", "getReceiverAdminText", "getSenderNote", "getRecieverNote", "getCardTappableStatus", "getCardVisibleStatus", "Ljava/util/List;", "getSenderCTAArray", "getReceiverCTAArray", "getRrn", "getMps", "getReceiverDeepLink", "getError", "getBcReceiverDeepLink", "getBcSenderDeepLink", "getBcDeepLink", "Companion", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaymentStatusData implements IJRDataModel {
    public static final int PAYMENT_CARD_RECEIVER_TAPPABLE = 2;
    public static final int PAYMENT_CARD_SENDER_RECEIVER_TAPPABLE = 3;
    public static final int PAYMENT_CARD_SENDER_TAPPABLE = 1;
    public static final int PAYMENT_CARD_VISIBLE_RECEIVER = 2;
    public static final int PAYMENT_CARD_VISIBLE_SENDER = 1;
    public static final int PAYMENT_CARD_VISIBLE_SENDER_RECEIVER = 3;
    public static final int PAY_STATUS_FAILED = 1;
    public static final int PAY_STATUS_PENDING = 2;
    public static final int PAY_STATUS_SUCCESS = 0;
    public static final int PAY_STATUS_UNKNOWN = -1;

    @SerializedName("amount")
    private final String amount;

    @SerializedName("bc_dl")
    private final String bcDeepLink;

    @SerializedName("bc_r_dl")
    private final String bcReceiverDeepLink;

    @SerializedName("bc_s_dl")
    private final String bcSenderDeepLink;

    @SerializedName("ict")
    private final String cardTappableStatus;

    @SerializedName("icv")
    private final String cardVisibleStatus;

    @SerializedName("channel")
    private final String channel;

    @SerializedName("date")
    private final Long date;

    @SerializedName("deeplinkUrl")
    private final String deeplinkUrl;

    @SerializedName("displayAmount")
    private final String displayAmount;

    @SerializedName("err")
    private final String error;

    @SerializedName("errorMsg")
    private final String errorMsg;

    @SerializedName("flowType")
    private final String flowType;

    @SerializedName("importantNote")
    private final String importantNote;

    @SerializedName("inst")
    private final String inst;

    @SerializedName("localised_quick_replies")
    private final String localised_quick_replies;

    @SerializedName("mRc")
    private final String mRc;

    @SerializedName("message")
    private final String message;

    @SerializedName("mps")
    private final String mps;

    @SerializedName("orderId")
    private final String orderId;

    @SerializedName("payeeBankAccountNo")
    private final String payeeBankAccountNo;

    @SerializedName("payeeName")
    private final String payeeName;

    @SerializedName(SDKConstants.PAYEE_VPA)
    private final String payeeVpa;

    @SerializedName("payerBankAccountNo")
    private final String payerBankAccountNo;

    @SerializedName(SDKConstants.PAYER_VPA)
    private final String payerVpa;

    @SerializedName("paymentMode")
    private final String paymentMode;

    @SerializedName("r_a_t")
    private final String receiverAdminText;

    @SerializedName("r_c")
    private final List<MY3jR> receiverCTAArray;

    @SerializedName("r_deeplink")
    private final String receiverDeepLink;

    @SerializedName("receiver_desc")
    private final String receiver_desc;

    @SerializedName("receiver_preview_text")
    private final String receiver_preview_text;

    @SerializedName("receiver_quick_reply")
    private final String receiver_quick_reply;

    @SerializedName("rtsn")
    private final String recieverNote;

    @SerializedName("referenceNumber")
    private final String referenceNumber;

    @SerializedName("reply")
    private final JQAVH reply;

    @SerializedName("rrn")
    private final String rrn;

    @SerializedName("s_a_t")
    private final String senderAdminText;

    @SerializedName("s_c")
    private final List<MY3jR> senderCTAArray;

    @SerializedName("stsn")
    private final String senderNote;

    @SerializedName("sender_desc")
    private final String sender_desc;

    @SerializedName("sender_preview_text")
    private final String sender_preview_text;

    @SerializedName("sender_quick_reply")
    private final String sender_quick_reply;

    @SerializedName("status")
    private final Integer status;

    @SerializedName("themeData")
    private final Eg.MY3jR themeData;

    @SerializedName("themeId")
    private final String themeId;

    @SerializedName("txnId")
    private final String txnId;
    public static final int $stable = 8;

    public PaymentStatusData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 16383, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPayerVpa() {
        return this.payerVpa;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDeeplinkUrl() {
        return this.deeplinkUrl;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Long getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getPayeeBankAccountNo() {
        return this.payeeBankAccountNo;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getPayerBankAccountNo() {
        return this.payerBankAccountNo;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getThemeId() {
        return this.themeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getFlowType() {
        return this.flowType;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getReferenceNumber() {
        return this.referenceNumber;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Eg.MY3jR getThemeData() {
        return this.themeData;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getSender_quick_reply() {
        return this.sender_quick_reply;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getReceiver_quick_reply() {
        return this.receiver_quick_reply;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getReceiver_preview_text() {
        return this.receiver_preview_text;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getSender_preview_text() {
        return this.sender_preview_text;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getSender_desc() {
        return this.sender_desc;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getReceiver_desc() {
        return this.receiver_desc;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final JQAVH getReply() {
        return this.reply;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getLocalised_quick_replies() {
        return this.localised_quick_replies;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getInst() {
        return this.inst;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getSenderAdminText() {
        return this.senderAdminText;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getReceiverAdminText() {
        return this.receiverAdminText;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getSenderNote() {
        return this.senderNote;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getRecieverNote() {
        return this.recieverNote;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getCardTappableStatus() {
        return this.cardTappableStatus;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getCardVisibleStatus() {
        return this.cardVisibleStatus;
    }

    public final List<MY3jR> component38() {
        return this.senderCTAArray;
    }

    public final List<MY3jR> component39() {
        return this.receiverCTAArray;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayAmount() {
        return this.displayAmount;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getRrn() {
        return this.rrn;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final String getMps() {
        return this.mps;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getReceiverDeepLink() {
        return this.receiverDeepLink;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final String getBcReceiverDeepLink() {
        return this.bcReceiverDeepLink;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final String getBcSenderDeepLink() {
        return this.bcSenderDeepLink;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final String getBcDeepLink() {
        return this.bcDeepLink;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMRc() {
        return this.mRc;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getImportantNote() {
        return this.importantNote;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPayeeName() {
        return this.payeeName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    public final PaymentStatusData copy(String txnId, Integer status, String amount, String displayAmount, String mRc, String message, String importantNote, String payeeName, String payeeVpa, String payerVpa, String channel, String deeplinkUrl, String errorMsg, Long date, String paymentMode, String orderId, String payeeBankAccountNo, String payerBankAccountNo, String themeId, String flowType, String referenceNumber, Eg.MY3jR themeData, String sender_quick_reply, String receiver_quick_reply, String receiver_preview_text, String sender_preview_text, String sender_desc, String receiver_desc, JQAVH reply, String localised_quick_replies, String inst, String senderAdminText, String receiverAdminText, String senderNote, String recieverNote, String cardTappableStatus, String cardVisibleStatus, List<MY3jR> senderCTAArray, List<MY3jR> receiverCTAArray, String rrn, String mps, String receiverDeepLink, String error, String bcReceiverDeepLink, String bcSenderDeepLink, String bcDeepLink) {
        return new PaymentStatusData(txnId, status, amount, displayAmount, mRc, message, importantNote, payeeName, payeeVpa, payerVpa, channel, deeplinkUrl, errorMsg, date, paymentMode, orderId, payeeBankAccountNo, payerBankAccountNo, themeId, flowType, referenceNumber, themeData, sender_quick_reply, receiver_quick_reply, receiver_preview_text, sender_preview_text, sender_desc, receiver_desc, reply, localised_quick_replies, inst, senderAdminText, receiverAdminText, senderNote, recieverNote, cardTappableStatus, cardVisibleStatus, senderCTAArray, receiverCTAArray, rrn, mps, receiverDeepLink, error, bcReceiverDeepLink, bcSenderDeepLink, bcDeepLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentStatusData)) {
            return false;
        }
        PaymentStatusData paymentStatusData = (PaymentStatusData) other;
        return Intrinsics.areEqual(this.txnId, paymentStatusData.txnId) && Intrinsics.areEqual(this.status, paymentStatusData.status) && Intrinsics.areEqual(this.amount, paymentStatusData.amount) && Intrinsics.areEqual(this.displayAmount, paymentStatusData.displayAmount) && Intrinsics.areEqual(this.mRc, paymentStatusData.mRc) && Intrinsics.areEqual(this.message, paymentStatusData.message) && Intrinsics.areEqual(this.importantNote, paymentStatusData.importantNote) && Intrinsics.areEqual(this.payeeName, paymentStatusData.payeeName) && Intrinsics.areEqual(this.payeeVpa, paymentStatusData.payeeVpa) && Intrinsics.areEqual(this.payerVpa, paymentStatusData.payerVpa) && Intrinsics.areEqual(this.channel, paymentStatusData.channel) && Intrinsics.areEqual(this.deeplinkUrl, paymentStatusData.deeplinkUrl) && Intrinsics.areEqual(this.errorMsg, paymentStatusData.errorMsg) && Intrinsics.areEqual(this.date, paymentStatusData.date) && Intrinsics.areEqual(this.paymentMode, paymentStatusData.paymentMode) && Intrinsics.areEqual(this.orderId, paymentStatusData.orderId) && Intrinsics.areEqual(this.payeeBankAccountNo, paymentStatusData.payeeBankAccountNo) && Intrinsics.areEqual(this.payerBankAccountNo, paymentStatusData.payerBankAccountNo) && Intrinsics.areEqual(this.themeId, paymentStatusData.themeId) && Intrinsics.areEqual(this.flowType, paymentStatusData.flowType) && Intrinsics.areEqual(this.referenceNumber, paymentStatusData.referenceNumber) && Intrinsics.areEqual(this.themeData, paymentStatusData.themeData) && Intrinsics.areEqual(this.sender_quick_reply, paymentStatusData.sender_quick_reply) && Intrinsics.areEqual(this.receiver_quick_reply, paymentStatusData.receiver_quick_reply) && Intrinsics.areEqual(this.receiver_preview_text, paymentStatusData.receiver_preview_text) && Intrinsics.areEqual(this.sender_preview_text, paymentStatusData.sender_preview_text) && Intrinsics.areEqual(this.sender_desc, paymentStatusData.sender_desc) && Intrinsics.areEqual(this.receiver_desc, paymentStatusData.receiver_desc) && Intrinsics.areEqual(this.reply, paymentStatusData.reply) && Intrinsics.areEqual(this.localised_quick_replies, paymentStatusData.localised_quick_replies) && Intrinsics.areEqual(this.inst, paymentStatusData.inst) && Intrinsics.areEqual(this.senderAdminText, paymentStatusData.senderAdminText) && Intrinsics.areEqual(this.receiverAdminText, paymentStatusData.receiverAdminText) && Intrinsics.areEqual(this.senderNote, paymentStatusData.senderNote) && Intrinsics.areEqual(this.recieverNote, paymentStatusData.recieverNote) && Intrinsics.areEqual(this.cardTappableStatus, paymentStatusData.cardTappableStatus) && Intrinsics.areEqual(this.cardVisibleStatus, paymentStatusData.cardVisibleStatus) && Intrinsics.areEqual(this.senderCTAArray, paymentStatusData.senderCTAArray) && Intrinsics.areEqual(this.receiverCTAArray, paymentStatusData.receiverCTAArray) && Intrinsics.areEqual(this.rrn, paymentStatusData.rrn) && Intrinsics.areEqual(this.mps, paymentStatusData.mps) && Intrinsics.areEqual(this.receiverDeepLink, paymentStatusData.receiverDeepLink) && Intrinsics.areEqual(this.error, paymentStatusData.error) && Intrinsics.areEqual(this.bcReceiverDeepLink, paymentStatusData.bcReceiverDeepLink) && Intrinsics.areEqual(this.bcSenderDeepLink, paymentStatusData.bcSenderDeepLink) && Intrinsics.areEqual(this.bcDeepLink, paymentStatusData.bcDeepLink);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getBcDeepLink() {
        return this.bcDeepLink;
    }

    public final String getBcReceiverDeepLink() {
        return this.bcReceiverDeepLink;
    }

    public final String getBcSenderDeepLink() {
        return this.bcSenderDeepLink;
    }

    public final String getCardTappableStatus() {
        return this.cardTappableStatus;
    }

    public final String getCardVisibleStatus() {
        return this.cardVisibleStatus;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final Long getDate() {
        return this.date;
    }

    public final String getDeeplinkUrl() {
        return this.deeplinkUrl;
    }

    public final String getDisplayAmount() {
        return this.displayAmount;
    }

    public final String getError() {
        return this.error;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getFlowType() {
        return this.flowType;
    }

    public final String getImportantNote() {
        return this.importantNote;
    }

    public final String getInst() {
        return this.inst;
    }

    public final String getLocalised_quick_replies() {
        return this.localised_quick_replies;
    }

    public final String getMRc() {
        return this.mRc;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getMps() {
        return this.mps;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getPayeeBankAccountNo() {
        return this.payeeBankAccountNo;
    }

    public final String getPayeeName() {
        return this.payeeName;
    }

    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    public final String getPayerBankAccountNo() {
        return this.payerBankAccountNo;
    }

    public final String getPayerVpa() {
        return this.payerVpa;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final String getReceiverAdminText() {
        return this.receiverAdminText;
    }

    public final List<MY3jR> getReceiverCTAArray() {
        return this.receiverCTAArray;
    }

    public final String getReceiverDeepLink() {
        return this.receiverDeepLink;
    }

    public final String getReceiver_desc() {
        return this.receiver_desc;
    }

    public final String getReceiver_preview_text() {
        return this.receiver_preview_text;
    }

    public final String getReceiver_quick_reply() {
        return this.receiver_quick_reply;
    }

    public final String getRecieverNote() {
        return this.recieverNote;
    }

    public final String getReferenceNumber() {
        return this.referenceNumber;
    }

    public final JQAVH getReply() {
        return this.reply;
    }

    public final String getRrn() {
        return this.rrn;
    }

    public final String getSenderAdminText() {
        return this.senderAdminText;
    }

    public final List<MY3jR> getSenderCTAArray() {
        return this.senderCTAArray;
    }

    public final String getSenderNote() {
        return this.senderNote;
    }

    public final String getSender_desc() {
        return this.sender_desc;
    }

    public final String getSender_preview_text() {
        return this.sender_preview_text;
    }

    public final String getSender_quick_reply() {
        return this.sender_quick_reply;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final Eg.MY3jR getThemeData() {
        return this.themeData;
    }

    public final String getThemeId() {
        return this.themeId;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public int hashCode() {
        String str = this.txnId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.status;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.amount;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.displayAmount;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mRc;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.message;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.importantNote;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.payeeName;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.payeeVpa;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.payerVpa;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.channel;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.deeplinkUrl;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.errorMsg;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Long l10 = this.date;
        int iHashCode14 = (iHashCode13 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str13 = this.paymentMode;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.orderId;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.payeeBankAccountNo;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.payerBankAccountNo;
        int iHashCode18 = (iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.themeId;
        int iHashCode19 = (iHashCode18 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.flowType;
        int iHashCode20 = (iHashCode19 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.referenceNumber;
        int iHashCode21 = (iHashCode20 + (str19 == null ? 0 : str19.hashCode())) * 31;
        Eg.MY3jR mY3jR = this.themeData;
        int iHashCode22 = (iHashCode21 + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        String str20 = this.sender_quick_reply;
        int iHashCode23 = (iHashCode22 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.receiver_quick_reply;
        int iHashCode24 = (iHashCode23 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.receiver_preview_text;
        int iHashCode25 = (iHashCode24 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.sender_preview_text;
        int iHashCode26 = (iHashCode25 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.sender_desc;
        int iHashCode27 = (iHashCode26 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.receiver_desc;
        int iHashCode28 = (iHashCode27 + (str25 == null ? 0 : str25.hashCode())) * 31;
        JQAVH jqavh = this.reply;
        int iHashCode29 = (iHashCode28 + (jqavh == null ? 0 : jqavh.hashCode())) * 31;
        String str26 = this.localised_quick_replies;
        int iHashCode30 = (iHashCode29 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.inst;
        int iHashCode31 = (iHashCode30 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.senderAdminText;
        int iHashCode32 = (iHashCode31 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.receiverAdminText;
        int iHashCode33 = (iHashCode32 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.senderNote;
        int iHashCode34 = (iHashCode33 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.recieverNote;
        int iHashCode35 = (iHashCode34 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.cardTappableStatus;
        int iHashCode36 = (iHashCode35 + (str32 == null ? 0 : str32.hashCode())) * 31;
        String str33 = this.cardVisibleStatus;
        int iHashCode37 = (iHashCode36 + (str33 == null ? 0 : str33.hashCode())) * 31;
        List<MY3jR> list = this.senderCTAArray;
        int iHashCode38 = (iHashCode37 + (list == null ? 0 : list.hashCode())) * 31;
        List<MY3jR> list2 = this.receiverCTAArray;
        int iHashCode39 = (iHashCode38 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str34 = this.rrn;
        int iHashCode40 = (iHashCode39 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.mps;
        int iHashCode41 = (iHashCode40 + (str35 == null ? 0 : str35.hashCode())) * 31;
        String str36 = this.receiverDeepLink;
        int iHashCode42 = (iHashCode41 + (str36 == null ? 0 : str36.hashCode())) * 31;
        String str37 = this.error;
        int iHashCode43 = (iHashCode42 + (str37 == null ? 0 : str37.hashCode())) * 31;
        String str38 = this.bcReceiverDeepLink;
        int iHashCode44 = (iHashCode43 + (str38 == null ? 0 : str38.hashCode())) * 31;
        String str39 = this.bcSenderDeepLink;
        int iHashCode45 = (iHashCode44 + (str39 == null ? 0 : str39.hashCode())) * 31;
        String str40 = this.bcDeepLink;
        return iHashCode45 + (str40 != null ? str40.hashCode() : 0);
    }

    public String toString() {
        return "PaymentStatusData(txnId=" + this.txnId + ", status=" + this.status + ", amount=" + this.amount + ", displayAmount=" + this.displayAmount + ", mRc=" + this.mRc + ", message=" + this.message + ", importantNote=" + this.importantNote + ", payeeName=" + this.payeeName + ", payeeVpa=" + this.payeeVpa + ", payerVpa=" + this.payerVpa + ", channel=" + this.channel + ", deeplinkUrl=" + this.deeplinkUrl + ", errorMsg=" + this.errorMsg + ", date=" + this.date + ", paymentMode=" + this.paymentMode + ", orderId=" + this.orderId + ", payeeBankAccountNo=" + this.payeeBankAccountNo + ", payerBankAccountNo=" + this.payerBankAccountNo + ", themeId=" + this.themeId + ", flowType=" + this.flowType + ", referenceNumber=" + this.referenceNumber + ", themeData=" + this.themeData + ", sender_quick_reply=" + this.sender_quick_reply + ", receiver_quick_reply=" + this.receiver_quick_reply + ", receiver_preview_text=" + this.receiver_preview_text + ", sender_preview_text=" + this.sender_preview_text + ", sender_desc=" + this.sender_desc + ", receiver_desc=" + this.receiver_desc + ", reply=" + this.reply + ", localised_quick_replies=" + this.localised_quick_replies + ", inst=" + this.inst + ", senderAdminText=" + this.senderAdminText + ", receiverAdminText=" + this.receiverAdminText + ", senderNote=" + this.senderNote + ", recieverNote=" + this.recieverNote + ", cardTappableStatus=" + this.cardTappableStatus + ", cardVisibleStatus=" + this.cardVisibleStatus + ", senderCTAArray=" + this.senderCTAArray + ", receiverCTAArray=" + this.receiverCTAArray + ", rrn=" + this.rrn + ", mps=" + this.mps + ", receiverDeepLink=" + this.receiverDeepLink + ", error=" + this.error + ", bcReceiverDeepLink=" + this.bcReceiverDeepLink + ", bcSenderDeepLink=" + this.bcSenderDeepLink + ", bcDeepLink=" + this.bcDeepLink + ")";
    }

    public PaymentStatusData(String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Long l10, String str13, String str14, String str15, String str16, String str17, String str18, String str19, Eg.MY3jR mY3jR, String str20, String str21, String str22, String str23, String str24, String str25, JQAVH jqavh, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, List<MY3jR> list, List<MY3jR> list2, String str34, String str35, String str36, String str37, String str38, String str39, String str40) {
        this.txnId = str;
        this.status = num;
        this.amount = str2;
        this.displayAmount = str3;
        this.mRc = str4;
        this.message = str5;
        this.importantNote = str6;
        this.payeeName = str7;
        this.payeeVpa = str8;
        this.payerVpa = str9;
        this.channel = str10;
        this.deeplinkUrl = str11;
        this.errorMsg = str12;
        this.date = l10;
        this.paymentMode = str13;
        this.orderId = str14;
        this.payeeBankAccountNo = str15;
        this.payerBankAccountNo = str16;
        this.themeId = str17;
        this.flowType = str18;
        this.referenceNumber = str19;
        this.themeData = mY3jR;
        this.sender_quick_reply = str20;
        this.receiver_quick_reply = str21;
        this.receiver_preview_text = str22;
        this.sender_preview_text = str23;
        this.sender_desc = str24;
        this.receiver_desc = str25;
        this.reply = jqavh;
        this.localised_quick_replies = str26;
        this.inst = str27;
        this.senderAdminText = str28;
        this.receiverAdminText = str29;
        this.senderNote = str30;
        this.recieverNote = str31;
        this.cardTappableStatus = str32;
        this.cardVisibleStatus = str33;
        this.senderCTAArray = list;
        this.receiverCTAArray = list2;
        this.rrn = str34;
        this.mps = str35;
        this.receiverDeepLink = str36;
        this.error = str37;
        this.bcReceiverDeepLink = str38;
        this.bcSenderDeepLink = str39;
        this.bcDeepLink = str40;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PaymentStatusData(String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Long l10, String str13, String str14, String str15, String str16, String str17, String str18, String str19, Eg.MY3jR mY3jR, String str20, String str21, String str22, String str23, String str24, String str25, JQAVH jqavh, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, List list, List list2, String str34, String str35, String str36, String str37, String str38, String str39, String str40, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        String str41 = (i10 & 1) != 0 ? null : str;
        this(str41, (i10 & 2) != 0 ? 0 : num, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str11, (i10 & 4096) != 0 ? null : str12, (i10 & 8192) != 0 ? 0L : l10, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str13, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str14, (i10 & 65536) != 0 ? null : str15, (i10 & 131072) != 0 ? null : str16, (i10 & 262144) != 0 ? null : str17, (i10 & 524288) != 0 ? null : str18, (i10 & 1048576) != 0 ? null : str19, (i10 & 2097152) != 0 ? null : mY3jR, (i10 & 4194304) != 0 ? null : str20, (i10 & 8388608) != 0 ? null : str21, (i10 & 16777216) != 0 ? null : str22, (i10 & 33554432) != 0 ? null : str23, (i10 & 67108864) != 0 ? null : str24, (i10 & 134217728) != 0 ? null : str25, (i10 & 268435456) != 0 ? null : jqavh, (i10 & 536870912) != 0 ? null : str26, (i10 & 1073741824) != 0 ? null : str27, (i10 & Integer.MIN_VALUE) != 0 ? null : str28, (i11 & 1) != 0 ? null : str29, (i11 & 2) != 0 ? null : str30, (i11 & 4) != 0 ? null : str31, (i11 & 8) != 0 ? null : str32, (i11 & 16) != 0 ? null : str33, (i11 & 32) != 0 ? null : list, (i11 & 64) != 0 ? null : list2, (i11 & 128) != 0 ? null : str34, (i11 & 256) != 0 ? null : str35, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str36, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str37, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str38, (i11 & 4096) != 0 ? null : str39, (i11 & 8192) != 0 ? null : str40);
    }
}
