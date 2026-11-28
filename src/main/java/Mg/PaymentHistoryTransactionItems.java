package Mg;

import Hg.CtasMap;
import Hg.LogoOrder;
import Hg.SecondPartyInfo;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;

/* JADX INFO: renamed from: Mg.GU39Hcg, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0003\b\u009d\u0001\b\u0087\b\u0018\u00002\u00020\u0001Bé\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0010\u0012\u001c\b\u0002\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u001c\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010$\u001a\u00020\u0010\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\b\b\u0002\u0010(\u001a\u00020\u0010\u0012\b\b\u0002\u0010)\u001a\u00020\u0010\u0012\b\b\u0002\u0010*\u001a\u00020\u0010\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010,\u001a\u00020\u0004\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010.\u001a\u00020\u0004\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u00107\u001a\u00020\u0010¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0004H\u0016¢\u0006\u0004\b:\u0010;J\u001a\u0010>\u001a\u00020\u00102\b\u0010=\u001a\u0004\u0018\u00010<H\u0096\u0002¢\u0006\u0004\b>\u0010?J\u0012\u0010@\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0012\u0010B\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bB\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bD\u0010EJ\u0012\u0010F\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bF\u0010CJ\u0012\u0010G\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bG\u0010HJ\u0010\u0010I\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bI\u0010HJ\u0012\u0010J\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bJ\u0010KJ\u0010\u0010L\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bL\u0010HJ\u0012\u0010M\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bM\u0010HJ\u0012\u0010N\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bN\u0010OJ\u0012\u0010P\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\bP\u0010QJ\u0012\u0010R\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bR\u0010KJ\u0012\u0010S\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bS\u0010HJ\u0018\u0010T\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\bT\u0010UJ\u0012\u0010V\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bV\u0010CJ\u0012\u0010W\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bW\u0010OJ$\u0010X\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u001cHÆ\u0003¢\u0006\u0004\bX\u0010YJ\u0012\u0010Z\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bZ\u0010HJ\u0012\u0010[\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b[\u0010OJ\u0012\u0010\\\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\\\u0010HJ\u0012\u0010]\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b]\u0010CJ\u0012\u0010^\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b^\u0010HJ\u0012\u0010_\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b_\u0010HJ\u0010\u0010`\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b`\u0010aJ\u0012\u0010b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bb\u0010HJ\u0012\u0010c\u001a\u0004\u0018\u00010&HÆ\u0003¢\u0006\u0004\bc\u0010dJ\u0010\u0010e\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\be\u0010aJ\u0010\u0010f\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\bf\u0010aJ\u0010\u0010g\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\bg\u0010aJ\u0012\u0010h\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bh\u0010HJ\u0010\u0010i\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bi\u0010;J\u0012\u0010j\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bj\u0010CJ\u0010\u0010k\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bk\u0010;J\u0012\u0010l\u001a\u0004\u0018\u00010/HÆ\u0003¢\u0006\u0004\bl\u0010mJ\u0012\u0010n\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bn\u0010HJ\u0012\u0010o\u001a\u0004\u0018\u000102HÆ\u0003¢\u0006\u0004\bo\u0010pJ\u0012\u0010q\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bq\u0010CJ\u0012\u0010r\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\br\u0010HJ\u0012\u0010s\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bs\u0010HJ\u0010\u0010t\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\bt\u0010aJö\u0003\u0010u\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00102\u001c\b\u0002\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010$\u001a\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010(\u001a\u00020\u00102\b\b\u0002\u0010)\u001a\u00020\u00102\b\b\u0002\u0010*\u001a\u00020\u00102\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010,\u001a\u00020\u00042\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010.\u001a\u00020\u00042\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00105\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\t2\b\b\u0002\u00107\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\bu\u0010vJ\u0010\u0010w\u001a\u00020\tHÖ\u0001¢\u0006\u0004\bw\u0010HR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010x\u001a\u0004\by\u0010A\"\u0004\bz\u0010{R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010|\u001a\u0004\b}\u0010C\"\u0004\b~\u0010\u007fR(\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0007\u0010\u0080\u0001\u001a\u0005\b\u0081\u0001\u0010E\"\u0006\b\u0082\u0001\u0010\u0083\u0001R&\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\b\u0010|\u001a\u0005\b\u0084\u0001\u0010C\"\u0005\b\u0085\u0001\u0010\u007fR(\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\n\u0010\u0086\u0001\u001a\u0005\b\u0087\u0001\u0010H\"\u0006\b\u0088\u0001\u0010\u0089\u0001R&\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u000b\u0010\u0086\u0001\u001a\u0005\b\u008a\u0001\u0010H\"\u0006\b\u008b\u0001\u0010\u0089\u0001R(\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\r\u0010\u008c\u0001\u001a\u0005\b\u008d\u0001\u0010K\"\u0006\b\u008e\u0001\u0010\u008f\u0001R&\u0010\u000e\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u000e\u0010\u0086\u0001\u001a\u0005\b\u0090\u0001\u0010H\"\u0006\b\u0091\u0001\u0010\u0089\u0001R(\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u000f\u0010\u0086\u0001\u001a\u0005\b\u0092\u0001\u0010H\"\u0006\b\u0093\u0001\u0010\u0089\u0001R(\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0011\u0010\u0094\u0001\u001a\u0005\b\u0095\u0001\u0010O\"\u0006\b\u0096\u0001\u0010\u0097\u0001R(\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0013\u0010\u0098\u0001\u001a\u0005\b\u0099\u0001\u0010Q\"\u0006\b\u009a\u0001\u0010\u009b\u0001R(\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0014\u0010\u008c\u0001\u001a\u0005\b\u009c\u0001\u0010K\"\u0006\b\u009d\u0001\u0010\u008f\u0001R(\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0015\u0010\u0086\u0001\u001a\u0005\b\u009e\u0001\u0010H\"\u0006\b\u009f\u0001\u0010\u0089\u0001R.\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0018\u0010 \u0001\u001a\u0005\b¡\u0001\u0010U\"\u0006\b¢\u0001\u0010£\u0001R&\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u0019\u0010|\u001a\u0005\b¤\u0001\u0010C\"\u0005\b¥\u0001\u0010\u007fR\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u001a\u0010\u0094\u0001\u001a\u0004\b\u001a\u0010OR:\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001d\u0010¦\u0001\u001a\u0005\b§\u0001\u0010Y\"\u0006\b¨\u0001\u0010©\u0001R(\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001e\u0010\u0086\u0001\u001a\u0005\bª\u0001\u0010H\"\u0006\b«\u0001\u0010\u0089\u0001R'\u0010\u001f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u001f\u0010\u0094\u0001\u001a\u0004\b\u001f\u0010O\"\u0006\b¬\u0001\u0010\u0097\u0001R\u001e\u0010 \u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b \u0010\u0086\u0001\u001a\u0005\b\u00ad\u0001\u0010HR\u001d\u0010!\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b!\u0010|\u001a\u0005\b®\u0001\u0010CR\u001e\u0010\"\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\"\u0010\u0086\u0001\u001a\u0005\b¯\u0001\u0010HR\u001e\u0010#\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b#\u0010\u0086\u0001\u001a\u0005\b°\u0001\u0010HR&\u0010$\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b$\u0010±\u0001\u001a\u0005\b²\u0001\u0010a\"\u0006\b³\u0001\u0010´\u0001R(\u0010%\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b%\u0010\u0086\u0001\u001a\u0005\bµ\u0001\u0010H\"\u0006\b¶\u0001\u0010\u0089\u0001R(\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b'\u0010·\u0001\u001a\u0005\b¸\u0001\u0010d\"\u0006\b¹\u0001\u0010º\u0001R%\u0010(\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b(\u0010±\u0001\u001a\u0004\b(\u0010a\"\u0006\b»\u0001\u0010´\u0001R%\u0010)\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b)\u0010±\u0001\u001a\u0004\b)\u0010a\"\u0006\b¼\u0001\u0010´\u0001R%\u0010*\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b*\u0010±\u0001\u001a\u0004\b*\u0010a\"\u0006\b½\u0001\u0010´\u0001R(\u0010+\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b+\u0010\u0086\u0001\u001a\u0005\b¾\u0001\u0010H\"\u0006\b¿\u0001\u0010\u0089\u0001R&\u0010,\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b,\u0010À\u0001\u001a\u0005\bÁ\u0001\u0010;\"\u0006\bÂ\u0001\u0010Ã\u0001R&\u0010-\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b-\u0010|\u001a\u0005\bÄ\u0001\u0010C\"\u0005\bÅ\u0001\u0010\u007fR&\u0010.\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b.\u0010À\u0001\u001a\u0005\bÆ\u0001\u0010;\"\u0006\bÇ\u0001\u0010Ã\u0001R(\u00100\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b0\u0010È\u0001\u001a\u0005\bÉ\u0001\u0010m\"\u0006\bÊ\u0001\u0010Ë\u0001R(\u00101\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b1\u0010\u0086\u0001\u001a\u0005\bÌ\u0001\u0010H\"\u0006\bÍ\u0001\u0010\u0089\u0001R(\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b3\u0010Î\u0001\u001a\u0005\bÏ\u0001\u0010p\"\u0006\bÐ\u0001\u0010Ñ\u0001R\u001a\u00104\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\r\n\u0004\b4\u0010|\u001a\u0005\bÒ\u0001\u0010CR(\u00105\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b5\u0010\u0086\u0001\u001a\u0005\bÓ\u0001\u0010H\"\u0006\bÔ\u0001\u0010\u0089\u0001R(\u00106\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b6\u0010\u0086\u0001\u001a\u0005\bÕ\u0001\u0010H\"\u0006\bÖ\u0001\u0010\u0089\u0001R&\u00107\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b7\u0010±\u0001\u001a\u0005\b×\u0001\u0010a\"\u0006\bØ\u0001\u0010´\u0001¨\u0006Ù\u0001"}, d2 = {"LMg/GU39Hcg;", "LMg/JmXmcSi;", "", "amount", "", "txnIndicator", "LHg/IMpOqqn;", "secondPartyInfo", "statusKey", "", "narration", "txnId", "", "txnDate", "sourceTxnId", TxnTagBottomSheetV3.STREAM_SOURCE, "", "maskAmount", "LHg/N1vNRFSd;", "ctasMap", "docUpdatedDate", "txnActionLabel", "", "LMg/LksRT6;", "userInstrumentInfo", p524r4.HicDZW.KEY_TXN_CATEGORY, "isSelfTransfer", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "searchableString", "txnTag", "isHiddenTxn", "repeatPaymentUrl", "txnType", "errorCode", "remarks", "showTooltipAnim", "listingName", "LHg/VI3TfJlk;", "logoOrder", "isListingNameUpdated", "isLogoOrderUpdated", "isAnimate", "transactionInstrument", "dedupeCategory", "localTxnValidity", "txnMode", "LHg/HicDZW;", "firstPartyInfo", "message", "LMg/Jg4Z0Io9;", "uthLocal", "instrumentResId", "verticalID", "metaData", "startDragAnim", "<init>", "(Ljava/lang/Double;Ljava/lang/Integer;LHg/IMpOqqn;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LHg/N1vNRFSd;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LHg/VI3TfJlk;ZZZLjava/lang/String;ILjava/lang/Integer;ILHg/HicDZW;Ljava/lang/String;LMg/Jg4Z0Io9;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Z)V", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "component1", "()Ljava/lang/Double;", "component2", "()Ljava/lang/Integer;", "component3", "()LHg/IMpOqqn;", "component4", "component5", "()Ljava/lang/String;", "component6", "component7", "()Ljava/lang/Long;", "component8", "component9", "component10", "()Ljava/lang/Boolean;", "component11", "()LHg/N1vNRFSd;", "component12", "component13", "component14", "()Ljava/util/List;", "component15", "component16", "component17", "()Ljava/util/ArrayList;", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "()Z", "component25", "component26", "()LHg/VI3TfJlk;", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "()LHg/HicDZW;", "component35", "component36", "()LMg/Jg4Z0Io9;", "component37", "component38", "component39", "component40", "copy", "(Ljava/lang/Double;Ljava/lang/Integer;LHg/IMpOqqn;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LHg/N1vNRFSd;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LHg/VI3TfJlk;ZZZLjava/lang/String;ILjava/lang/Integer;ILHg/HicDZW;Ljava/lang/String;LMg/Jg4Z0Io9;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Z)LMg/GU39Hcg;", "toString", "Ljava/lang/Double;", "getAmount", "setAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Integer;", "getTxnIndicator", "setTxnIndicator", "(Ljava/lang/Integer;)V", "LHg/IMpOqqn;", "getSecondPartyInfo", "setSecondPartyInfo", "(LHg/IMpOqqn;)V", "getStatusKey", "setStatusKey", "Ljava/lang/String;", "getNarration", "setNarration", "(Ljava/lang/String;)V", "getTxnId", "setTxnId", "Ljava/lang/Long;", "getTxnDate", "setTxnDate", "(Ljava/lang/Long;)V", "getSourceTxnId", "setSourceTxnId", "getStreamSource", "setStreamSource", "Ljava/lang/Boolean;", "getMaskAmount", "setMaskAmount", "(Ljava/lang/Boolean;)V", "LHg/N1vNRFSd;", "getCtasMap", "setCtasMap", "(LHg/N1vNRFSd;)V", "getDocUpdatedDate", "setDocUpdatedDate", "getTxnActionLabel", "setTxnActionLabel", "Ljava/util/List;", "getUserInstrumentInfo", "setUserInstrumentInfo", "(Ljava/util/List;)V", "getTxnCategory", "setTxnCategory", "Ljava/util/ArrayList;", "getSearchableString", "setSearchableString", "(Ljava/util/ArrayList;)V", "getTxnTag", "setTxnTag", "setHiddenTxn", "getRepeatPaymentUrl", "getTxnType", "getErrorCode", "getRemarks", "Z", "getShowTooltipAnim", "setShowTooltipAnim", "(Z)V", "getListingName", "setListingName", "LHg/VI3TfJlk;", "getLogoOrder", "setLogoOrder", "(LHg/VI3TfJlk;)V", "setListingNameUpdated", "setLogoOrderUpdated", "setAnimate", "getTransactionInstrument", "setTransactionInstrument", "I", "getDedupeCategory", "setDedupeCategory", "(I)V", "getLocalTxnValidity", "setLocalTxnValidity", "getTxnMode", "setTxnMode", "LHg/HicDZW;", "getFirstPartyInfo", "setFirstPartyInfo", "(LHg/HicDZW;)V", "getMessage", "setMessage", "LMg/Jg4Z0Io9;", "getUthLocal", "setUthLocal", "(LMg/Jg4Z0Io9;)V", "getInstrumentResId", "getVerticalID", "setVerticalID", "getMetaData", "setMetaData", "getStartDragAnim", "setStartDragAnim", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaymentHistoryTransactionItems extends JmXmcSi {
    public static final int $stable = 8;

    @SerializedName("amount")
    private Double amount;

    @SerializedName("ctasMap")
    private CtasMap ctasMap;
    private int dedupeCategory;

    @SerializedName("docUpdatedDate")
    private Long docUpdatedDate;

    @SerializedName("errorCode")
    private final String errorCode;
    private Hg.HicDZW firstPartyInfo;
    private final Integer instrumentResId;
    private boolean isAnimate;

    @SerializedName("isHiddenTxn")
    private Boolean isHiddenTxn;
    private boolean isListingNameUpdated;
    private boolean isLogoOrderUpdated;

    @SerializedName("isSelfTransfer")
    private final Boolean isSelfTransfer;
    private String listingName;
    private Integer localTxnValidity;
    private LogoOrder logoOrder;

    @SerializedName("maskAmount")
    private Boolean maskAmount;
    private String message;
    private String metaData;

    @SerializedName("narration")
    private String narration;

    @SerializedName("remarks")
    private final String remarks;

    @SerializedName("repeatPaymentUrl")
    private final String repeatPaymentUrl;

    @SerializedName("searchAbleStrings")
    private ArrayList<String> searchableString;

    @SerializedName("secondPartyInfo")
    private SecondPartyInfo secondPartyInfo;
    private boolean showTooltipAnim;

    @SerializedName("sourceTxnId")
    private String sourceTxnId;
    private boolean startDragAnim;

    @SerializedName("statusKey")
    private Integer statusKey;

    @SerializedName(TxnTagBottomSheetV3.STREAM_SOURCE)
    private String streamSource;
    private String transactionInstrument;

    @SerializedName("txnActionLabel")
    private String txnActionLabel;

    @SerializedName(p524r4.HicDZW.KEY_TXN_CATEGORY)
    private Integer txnCategory;

    @SerializedName("txnDate")
    private Long txnDate;

    @SerializedName("txnId")
    private String txnId;

    @SerializedName("txnIndicator")
    private Integer txnIndicator;
    private int txnMode;

    @SerializedName("txnTag")
    private String txnTag;

    @SerializedName("txnType")
    private final Integer txnType;

    @SerializedName("userInstrumentInfo")
    private List<LksRT6> userInstrumentInfo;
    private Jg4Z0Io9 uthLocal;
    private String verticalID;

    public /* synthetic */ PaymentHistoryTransactionItems(Double d10, Integer num, SecondPartyInfo iMpOqqn, Integer num2, String str, String str2, Long l10, String str3, String str4, Boolean bool, CtasMap ctasMap, Long l11, String str5, List list, Integer num3, Boolean bool2, ArrayList arrayList, String str6, Boolean bool3, String str7, Integer num4, String str8, String str9, boolean z10, String str10, LogoOrder vI3TfJlk, boolean z11, boolean z12, boolean z13, String str11, int i10, Integer num5, int i11, Hg.HicDZW hicDZW, String str12, Jg4Z0Io9 jg4Z0Io9, Integer num6, String str13, String str14, boolean z14, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : d10, (i12 & 2) != 0 ? null : num, (i12 & 4) != 0 ? null : iMpOqqn, (i12 & 8) != 0 ? null : num2, (i12 & 16) != 0 ? null : str, str2, (i12 & 64) != 0 ? null : l10, str3, (i12 & 256) != 0 ? null : str4, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : bool, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : ctasMap, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0L : l11, (i12 & 4096) != 0 ? null : str5, (i12 & 8192) != 0 ? null : list, (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : num3, (32768 & i12) != 0 ? null : bool2, (65536 & i12) != 0 ? null : arrayList, (131072 & i12) != 0 ? null : str6, (262144 & i12) != 0 ? Boolean.FALSE : bool3, (524288 & i12) != 0 ? null : str7, (1048576 & i12) != 0 ? null : num4, (2097152 & i12) != 0 ? null : str8, (4194304 & i12) != 0 ? null : str9, (8388608 & i12) != 0 ? false : z10, (16777216 & i12) != 0 ? null : str10, (33554432 & i12) != 0 ? null : vI3TfJlk, (67108864 & i12) != 0 ? false : z11, (134217728 & i12) != 0 ? false : z12, (268435456 & i12) != 0 ? false : z13, (536870912 & i12) != 0 ? null : str11, (1073741824 & i12) != 0 ? 0 : i10, (i12 & Integer.MIN_VALUE) != 0 ? null : num5, (i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? null : hicDZW, (i13 & 4) != 0 ? null : str12, (i13 & 8) != 0 ? null : jg4Z0Io9, (i13 & 16) != 0 ? null : num6, (i13 & 32) != 0 ? "TPAP_PASSBOOK" : str13, (i13 & 64) != 0 ? null : str14, (i13 & 128) != 0 ? false : z14);
    }

    @Override // Mg.JmXmcSi
    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getMaskAmount() {
        return this.maskAmount;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CtasMap getCtasMap() {
        return this.ctasMap;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long getDocUpdatedDate() {
        return this.docUpdatedDate;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTxnActionLabel() {
        return this.txnActionLabel;
    }

    public final List<LksRT6> component14() {
        return this.userInstrumentInfo;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getTxnCategory() {
        return this.txnCategory;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getIsSelfTransfer() {
        return this.isSelfTransfer;
    }

    public final ArrayList<String> component17() {
        return this.searchableString;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getTxnTag() {
        return this.txnTag;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getIsHiddenTxn() {
        return this.isHiddenTxn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTxnIndicator() {
        return this.txnIndicator;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getRepeatPaymentUrl() {
        return this.repeatPaymentUrl;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Integer getTxnType() {
        return this.txnType;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getRemarks() {
        return this.remarks;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getShowTooltipAnim() {
        return this.showTooltipAnim;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getListingName() {
        return this.listingName;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final LogoOrder getLogoOrder() {
        return this.logoOrder;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final boolean getIsListingNameUpdated() {
        return this.isListingNameUpdated;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final boolean getIsLogoOrderUpdated() {
        return this.isLogoOrderUpdated;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final boolean getIsAnimate() {
        return this.isAnimate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SecondPartyInfo getSecondPartyInfo() {
        return this.secondPartyInfo;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getTransactionInstrument() {
        return this.transactionInstrument;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final int getDedupeCategory() {
        return this.dedupeCategory;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final Integer getLocalTxnValidity() {
        return this.localTxnValidity;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final int getTxnMode() {
        return this.txnMode;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final Hg.HicDZW getFirstPartyInfo() {
        return this.firstPartyInfo;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final Jg4Z0Io9 getUthLocal() {
        return this.uthLocal;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final Integer getInstrumentResId() {
        return this.instrumentResId;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getVerticalID() {
        return this.verticalID;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final String getMetaData() {
        return this.metaData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getStatusKey() {
        return this.statusKey;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final boolean getStartDragAnim() {
        return this.startDragAnim;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNarration() {
        return this.narration;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getTxnDate() {
        return this.txnDate;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSourceTxnId() {
        return this.sourceTxnId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStreamSource() {
        return this.streamSource;
    }

    public final PaymentHistoryTransactionItems copy(Double amount, Integer txnIndicator, SecondPartyInfo secondPartyInfo, Integer statusKey, String narration, String txnId, Long txnDate, String sourceTxnId, String streamSource, Boolean maskAmount, CtasMap ctasMap, Long docUpdatedDate, String txnActionLabel, List<LksRT6> userInstrumentInfo, Integer txnCategory, Boolean isSelfTransfer, ArrayList<String> searchableString, String txnTag, Boolean isHiddenTxn, String repeatPaymentUrl, Integer txnType, String errorCode, String remarks, boolean showTooltipAnim, String listingName, LogoOrder logoOrder, boolean isListingNameUpdated, boolean isLogoOrderUpdated, boolean isAnimate, String transactionInstrument, int dedupeCategory, Integer localTxnValidity, int txnMode, Hg.HicDZW firstPartyInfo, String message, Jg4Z0Io9 uthLocal, Integer instrumentResId, String verticalID, String metaData, boolean startDragAnim) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(sourceTxnId, "sourceTxnId");
        return new PaymentHistoryTransactionItems(amount, txnIndicator, secondPartyInfo, statusKey, narration, txnId, txnDate, sourceTxnId, streamSource, maskAmount, ctasMap, docUpdatedDate, txnActionLabel, userInstrumentInfo, txnCategory, isSelfTransfer, searchableString, txnTag, isHiddenTxn, repeatPaymentUrl, txnType, errorCode, remarks, showTooltipAnim, listingName, logoOrder, isListingNameUpdated, isLogoOrderUpdated, isAnimate, transactionInstrument, dedupeCategory, localTxnValidity, txnMode, firstPartyInfo, message, uthLocal, instrumentResId, verticalID, metaData, startDragAnim);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof PaymentHistoryTransactionItems) {
            return Intrinsics.areEqual(this.sourceTxnId, ((PaymentHistoryTransactionItems) other).sourceTxnId);
        }
        return false;
    }

    public final Double getAmount() {
        return this.amount;
    }

    public final CtasMap getCtasMap() {
        return this.ctasMap;
    }

    public final int getDedupeCategory() {
        return this.dedupeCategory;
    }

    public final Long getDocUpdatedDate() {
        return this.docUpdatedDate;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final Hg.HicDZW getFirstPartyInfo() {
        return this.firstPartyInfo;
    }

    public final Integer getInstrumentResId() {
        return this.instrumentResId;
    }

    public final String getListingName() {
        return this.listingName;
    }

    public final Integer getLocalTxnValidity() {
        return this.localTxnValidity;
    }

    public final LogoOrder getLogoOrder() {
        return this.logoOrder;
    }

    public final Boolean getMaskAmount() {
        return this.maskAmount;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getMetaData() {
        return this.metaData;
    }

    public final String getNarration() {
        return this.narration;
    }

    public final String getRemarks() {
        return this.remarks;
    }

    public final String getRepeatPaymentUrl() {
        return this.repeatPaymentUrl;
    }

    public final ArrayList<String> getSearchableString() {
        return this.searchableString;
    }

    public final SecondPartyInfo getSecondPartyInfo() {
        return this.secondPartyInfo;
    }

    public final boolean getShowTooltipAnim() {
        return this.showTooltipAnim;
    }

    public final String getSourceTxnId() {
        return this.sourceTxnId;
    }

    public final boolean getStartDragAnim() {
        return this.startDragAnim;
    }

    public final Integer getStatusKey() {
        return this.statusKey;
    }

    public final String getStreamSource() {
        return this.streamSource;
    }

    public final String getTransactionInstrument() {
        return this.transactionInstrument;
    }

    public final String getTxnActionLabel() {
        return this.txnActionLabel;
    }

    public final Integer getTxnCategory() {
        return this.txnCategory;
    }

    public final Long getTxnDate() {
        return this.txnDate;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final Integer getTxnIndicator() {
        return this.txnIndicator;
    }

    public final int getTxnMode() {
        return this.txnMode;
    }

    public final String getTxnTag() {
        return this.txnTag;
    }

    public final Integer getTxnType() {
        return this.txnType;
    }

    public final List<LksRT6> getUserInstrumentInfo() {
        return this.userInstrumentInfo;
    }

    public final Jg4Z0Io9 getUthLocal() {
        return this.uthLocal;
    }

    public final String getVerticalID() {
        return this.verticalID;
    }

    public int hashCode() {
        int iHashCode = this.sourceTxnId.hashCode();
        Long l10 = this.txnDate;
        return iHashCode + (l10 != null ? l10.hashCode() : 0);
    }

    public final boolean isAnimate() {
        return this.isAnimate;
    }

    public final Boolean isHiddenTxn() {
        return this.isHiddenTxn;
    }

    public final boolean isListingNameUpdated() {
        return this.isListingNameUpdated;
    }

    public final boolean isLogoOrderUpdated() {
        return this.isLogoOrderUpdated;
    }

    public final Boolean isSelfTransfer() {
        return this.isSelfTransfer;
    }

    public final void setAmount(Double d10) {
        this.amount = d10;
    }

    public final void setAnimate(boolean z10) {
        this.isAnimate = z10;
    }

    public final void setCtasMap(CtasMap ctasMap) {
        this.ctasMap = ctasMap;
    }

    public final void setDedupeCategory(int i10) {
        this.dedupeCategory = i10;
    }

    public final void setDocUpdatedDate(Long l10) {
        this.docUpdatedDate = l10;
    }

    public final void setFirstPartyInfo(Hg.HicDZW hicDZW) {
        this.firstPartyInfo = hicDZW;
    }

    public final void setHiddenTxn(Boolean bool) {
        this.isHiddenTxn = bool;
    }

    public final void setListingName(String str) {
        this.listingName = str;
    }

    public final void setListingNameUpdated(boolean z10) {
        this.isListingNameUpdated = z10;
    }

    public final void setLocalTxnValidity(Integer num) {
        this.localTxnValidity = num;
    }

    public final void setLogoOrder(LogoOrder vI3TfJlk) {
        this.logoOrder = vI3TfJlk;
    }

    public final void setLogoOrderUpdated(boolean z10) {
        this.isLogoOrderUpdated = z10;
    }

    public final void setMaskAmount(Boolean bool) {
        this.maskAmount = bool;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setMetaData(String str) {
        this.metaData = str;
    }

    public final void setNarration(String str) {
        this.narration = str;
    }

    public final void setSearchableString(ArrayList<String> arrayList) {
        this.searchableString = arrayList;
    }

    public final void setSecondPartyInfo(SecondPartyInfo iMpOqqn) {
        this.secondPartyInfo = iMpOqqn;
    }

    public final void setShowTooltipAnim(boolean z10) {
        this.showTooltipAnim = z10;
    }

    public final void setSourceTxnId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sourceTxnId = str;
    }

    public final void setStartDragAnim(boolean z10) {
        this.startDragAnim = z10;
    }

    public final void setStatusKey(Integer num) {
        this.statusKey = num;
    }

    public final void setStreamSource(String str) {
        this.streamSource = str;
    }

    public final void setTransactionInstrument(String str) {
        this.transactionInstrument = str;
    }

    public final void setTxnActionLabel(String str) {
        this.txnActionLabel = str;
    }

    public final void setTxnCategory(Integer num) {
        this.txnCategory = num;
    }

    public final void setTxnDate(Long l10) {
        this.txnDate = l10;
    }

    public final void setTxnId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.txnId = str;
    }

    public final void setTxnIndicator(Integer num) {
        this.txnIndicator = num;
    }

    public final void setTxnMode(int i10) {
        this.txnMode = i10;
    }

    public final void setTxnTag(String str) {
        this.txnTag = str;
    }

    public final void setUserInstrumentInfo(List<LksRT6> list) {
        this.userInstrumentInfo = list;
    }

    public final void setUthLocal(Jg4Z0Io9 jg4Z0Io9) {
        this.uthLocal = jg4Z0Io9;
    }

    public final void setVerticalID(String str) {
        this.verticalID = str;
    }

    public String toString() {
        return "PaymentHistoryTransactionItems(amount=" + this.amount + ", txnIndicator=" + this.txnIndicator + ", secondPartyInfo=" + this.secondPartyInfo + ", statusKey=" + this.statusKey + ", narration=" + this.narration + ", txnId=" + this.txnId + ", txnDate=" + this.txnDate + ", sourceTxnId=" + this.sourceTxnId + ", streamSource=" + this.streamSource + ", maskAmount=" + this.maskAmount + ", ctasMap=" + this.ctasMap + ", docUpdatedDate=" + this.docUpdatedDate + ", txnActionLabel=" + this.txnActionLabel + ", userInstrumentInfo=" + this.userInstrumentInfo + ", txnCategory=" + this.txnCategory + ", isSelfTransfer=" + this.isSelfTransfer + ", searchableString=" + this.searchableString + ", txnTag=" + this.txnTag + ", isHiddenTxn=" + this.isHiddenTxn + ", repeatPaymentUrl=" + this.repeatPaymentUrl + ", txnType=" + this.txnType + ", errorCode=" + this.errorCode + ", remarks=" + this.remarks + ", showTooltipAnim=" + this.showTooltipAnim + ", listingName=" + this.listingName + ", logoOrder=" + this.logoOrder + ", isListingNameUpdated=" + this.isListingNameUpdated + ", isLogoOrderUpdated=" + this.isLogoOrderUpdated + ", isAnimate=" + this.isAnimate + ", transactionInstrument=" + this.transactionInstrument + ", dedupeCategory=" + this.dedupeCategory + ", localTxnValidity=" + this.localTxnValidity + ", txnMode=" + this.txnMode + ", firstPartyInfo=" + this.firstPartyInfo + ", message=" + this.message + ", uthLocal=" + this.uthLocal + ", instrumentResId=" + this.instrumentResId + ", verticalID=" + this.verticalID + ", metaData=" + this.metaData + ", startDragAnim=" + this.startDragAnim + ")";
    }

    public PaymentHistoryTransactionItems(Double d10, Integer num, SecondPartyInfo iMpOqqn, Integer num2, String str, String txnId, Long l10, String sourceTxnId, String str2, Boolean bool, CtasMap ctasMap, Long l11, String str3, List<LksRT6> list, Integer num3, Boolean bool2, ArrayList<String> arrayList, String str4, Boolean bool3, String str5, Integer num4, String str6, String str7, boolean z10, String str8, LogoOrder vI3TfJlk, boolean z11, boolean z12, boolean z13, String str9, int i10, Integer num5, int i11, Hg.HicDZW hicDZW, String str10, Jg4Z0Io9 jg4Z0Io9, Integer num6, String str11, String str12, boolean z14) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(sourceTxnId, "sourceTxnId");
        this.amount = d10;
        this.txnIndicator = num;
        this.secondPartyInfo = iMpOqqn;
        this.statusKey = num2;
        this.narration = str;
        this.txnId = txnId;
        this.txnDate = l10;
        this.sourceTxnId = sourceTxnId;
        this.streamSource = str2;
        this.maskAmount = bool;
        this.ctasMap = ctasMap;
        this.docUpdatedDate = l11;
        this.txnActionLabel = str3;
        this.userInstrumentInfo = list;
        this.txnCategory = num3;
        this.isSelfTransfer = bool2;
        this.searchableString = arrayList;
        this.txnTag = str4;
        this.isHiddenTxn = bool3;
        this.repeatPaymentUrl = str5;
        this.txnType = num4;
        this.errorCode = str6;
        this.remarks = str7;
        this.showTooltipAnim = z10;
        this.listingName = str8;
        this.logoOrder = vI3TfJlk;
        this.isListingNameUpdated = z11;
        this.isLogoOrderUpdated = z12;
        this.isAnimate = z13;
        this.transactionInstrument = str9;
        this.dedupeCategory = i10;
        this.localTxnValidity = num5;
        this.txnMode = i11;
        this.firstPartyInfo = hicDZW;
        this.message = str10;
        this.uthLocal = jg4Z0Io9;
        this.instrumentResId = num6;
        this.verticalID = str11;
        this.metaData = str12;
        this.startDragAnim = z14;
    }
}
