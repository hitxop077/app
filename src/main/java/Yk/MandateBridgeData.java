package Yk;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: renamed from: Yk.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\bd\b\u0087\b\u0018\u00002\u00020\u0001BÛ\u0005\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001a\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001a\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010-\u0012\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010\u001a\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010\u001a\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107\u0012\u0010\b\u0002\u00109\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\u001a\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010=\u0012\u0018\b\u0002\u0010?\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010=\u0012\u0018\b\u0002\u0010@\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010=\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bH\u0010IJä\u0005\u0010J\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001a2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001a2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010-2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010\u001a2\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010\u001a2\n\b\u0002\u00106\u001a\u0004\u0018\u00010%2\n\b\u0002\u00108\u001a\u0004\u0018\u0001072\u0010\b\u0002\u00109\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\u001a2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010=2\u0018\b\u0002\u0010?\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010=2\u0018\b\u0002\u0010@\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010=2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\bJ\u0010KJ\u0010\u0010L\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bL\u0010MJ\u0010\u0010N\u001a\u00020-HÖ\u0001¢\u0006\u0004\bN\u0010OJ\u001a\u0010Q\u001a\u00020%2\b\u0010P\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bQ\u0010RR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bJ\u0010S\u001a\u0004\bT\u0010MR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bU\u0010S\u001a\u0004\bV\u0010MR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bW\u0010S\u001a\u0004\bX\u0010MR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bY\u0010S\u001a\u0004\bZ\u0010MR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b[\u0010S\u001a\u0004\b\\\u0010MR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b]\u0010S\u001a\u0004\bW\u0010MR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bf\u0010S\u001a\u0004\bg\u0010MR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bh\u0010S\u001a\u0004\bi\u0010MR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bj\u0010S\u001a\u0004\bk\u0010MR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bl\u0010S\u001a\u0004\bm\u0010MR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bn\u0010S\u001a\u0004\bo\u0010MR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bp\u0010S\u001a\u0004\bq\u0010MR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\br\u0010S\u001a\u0004\bs\u0010MR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bq\u0010S\u001a\u0004\bt\u0010MR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bo\u0010S\u001a\u0004\bl\u0010MR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bu\u0010S\u001a\u0004\bv\u0010MR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b`\u0010S\u001a\u0004\bn\u0010MR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bd\u0010S\u001a\u0004\bp\u0010MR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bw\u0010S\u001a\u0004\bx\u0010MR\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\br\u0010{R\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b|\u0010z\u001a\u0004\bu\u0010{R\"\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bi\u0010z\u001a\u0004\b^\u0010{R\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bk\u0010S\u001a\u0004\b}\u0010MR\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b~\u0010S\u001a\u0004\b\u007f\u0010MR\u001d\u0010#\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\bx\u0010S\u001a\u0005\b\u0080\u0001\u0010MR\u001e\u0010$\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010S\u001a\u0005\b\u0082\u0001\u0010MR\u001f\u0010&\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bg\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001d\u0010'\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\bZ\u0010S\u001a\u0005\b\u0086\u0001\u0010MR\u001e\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010S\u001a\u0005\b\u0087\u0001\u0010MR\u001d\u0010)\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u0084\u0001\u0010S\u001a\u0004\b~\u0010MR\u001d\u0010*\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\bX\u0010S\u001a\u0005\b\u0081\u0001\u0010MR\u001e\u0010,\u001a\u0004\u0018\u00010+8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\\\u0010\u0088\u0001\u001a\u0005\bj\u0010\u0089\u0001R\u001f\u0010.\u001a\u0004\u0018\u00010-8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u007f\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R \u0010/\u001a\u0004\u0018\u00010-8\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008a\u0001\u001a\u0006\b\u008e\u0001\u0010\u008c\u0001R$\u00101\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010z\u001a\u0005\b\u008f\u0001\u0010{R\u001f\u00103\u001a\u0004\u0018\u0001028\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bV\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R#\u00105\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\r\n\u0004\bt\u0010z\u001a\u0005\b\u0093\u0001\u0010{R\u001e\u00106\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bs\u0010\u0083\u0001\u001a\u0005\bb\u0010\u0085\u0001R\u001f\u00108\u001a\u0004\u0018\u0001078\u0006X\u0087\u0004¢\u0006\u000f\n\u0006\b\u0091\u0001\u0010\u0094\u0001\u001a\u0005\b[\u0010\u0095\u0001R#\u00109\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u0093\u0001\u0010z\u001a\u0004\b]\u0010{R \u0010;\u001a\u0004\u0018\u00010:8\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u008f\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001d\u0010<\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u0087\u0001\u0010S\u001a\u0004\bY\u0010MR,\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010=8\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u0099\u0001\u001a\u0006\b\u008d\u0001\u0010\u009a\u0001R-\u0010?\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010=8\u0006X\u0087\u0004¢\u0006\u000f\n\u0006\b\u0086\u0001\u0010\u0099\u0001\u001a\u0005\b|\u0010\u009a\u0001R,\u0010@\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010=8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bv\u0010\u0099\u0001\u001a\u0005\by\u0010\u009a\u0001R\u001d\u0010A\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u0082\u0001\u0010S\u001a\u0004\bw\u0010MR\u001e\u0010B\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010S\u001a\u0005\b\u009b\u0001\u0010MR\u001d\u0010C\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\bT\u0010S\u001a\u0005\b\u009c\u0001\u0010MR\u001d\u0010D\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\bm\u0010S\u001a\u0005\b\u009d\u0001\u0010MR\u001d\u0010E\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b}\u0010S\u001a\u0005\b\u009e\u0001\u0010MR\u001d\u0010F\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u009f\u0001\u0010S\u001a\u0004\bf\u0010MR\u001d\u0010G\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0005\b \u0001\u0010S\u001a\u0004\bh\u0010M¨\u0006¡\u0001"}, d2 = {"LYk/RFQ3AA8;", "", "", "txnStatus", "status", "respCode", "rc", "respMessage", "amount", "LYk/Bv3FS;", "payeeDetails", "LYk/VVpVRy;", "payerDetails", "psp", "powerByLogo", "poweredByLogo", "type", "mandateType", "mandateSubType", "subTitle", "subHeader", SFAsyncDataSourceManager.DESTINATION_HEADER, "txnHeader", "headerLogo", "iconImageUrl", "profileLogo", "", "LYk/JQAVH;", "mandateInfo", "LYk/Lx1jI;", "messageList", "LYk/N1vNRFSd;", "ctaList", "umn", "rrn", "refRrn", "txnId", "", "referralFlag", "txnDate", "timestamp", "profileBgColor", "profileTextColor", "LYk/HicDZW;", "fallbackData", "", "showTimerAfterSec", "totalTimerDurationSec", "LYk/VI3TfJlk;", "timerPhases", "LYk/U080F;", "timeLineHeaders", "LYk/SFMiYa;", "timeline", "displayNewScreen", "LYk/MY3jR;", "bottomSheet", "bottomSheetList", "LYk/Gyx10a;", "txnMetaInfo", "blntIdentifier", "", "shareReceipt", "paymentSummaryCard", "paymentBreakupCard", "payerLogoUrl", "requestId", SDKConstants.SEQUENCE_NUMBER, "orderId", "mid", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventLabelPaymentType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LYk/Bv3FS;LYk/VVpVRy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LYk/HicDZW;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;LYk/U080F;Ljava/util/List;Ljava/lang/Boolean;LYk/MY3jR;Ljava/util/List;LYk/Gyx10a;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "eszJ2B0a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LYk/Bv3FS;LYk/VVpVRy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LYk/HicDZW;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;LYk/U080F;Ljava/util/List;Ljava/lang/Boolean;LYk/MY3jR;Ljava/util/List;LYk/Gyx10a;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LYk/RFQ3AA8;", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "jNLC3lHE", "aXYSYCVY", "myMyVU", "eLbhX59K", "z3luKc", "zDWsfFRp", "jdF33N", "ivfTYNl", "egsKh", "osx7Pl0E", "dUI84", "LYk/Bv3FS;", "rtsRj", "()LYk/Bv3FS;", "oZ7qYn", "LYk/VVpVRy;", "oyaOvpOs", "()LYk/VVpVRy;", "rjljd6i", "wtGiK9b", "zPJpxWz", "c1pvtY", "qLLw0g", "eImdmIyv", "q1ORKN", "kOOHmYh", "uTIfLNK0", "rJCQt16", "uYRSwDm", "mTWLV", "yxejkub", "ydGaB1bU", "sgXstV", "jAM6dcNA", "yiLiUsMh", "n84TFkA9", "eTQUrp", "bsO5Vo", "Ljava/util/List;", "()Ljava/util/List;", "sMxPLer", "wZvYQ", "mK94T", "ceTXybVl", "gA0EO", "nyeBEo", "gOqrBax", "Ljava/lang/Boolean;", "fk0tr", "()Ljava/lang/Boolean;", "hOK23P5", "m7KrVcu", "LYk/HicDZW;", "()LYk/HicDZW;", "Ljava/lang/Integer;", "f4bPf", "()Ljava/lang/Integer;", "d3penA", "rrOpSI", "sVizei", "LYk/U080F;", "aNB31q", "()LYk/U080F;", "fIz14cTt", "LYk/MY3jR;", "()LYk/MY3jR;", "LYk/Gyx10a;", "bzHsCEa", "()LYk/Gyx10a;", "Ljava/util/Map;", "()Ljava/util/Map;", "getRequestId", "getSeqNo", "getOrderId", "getMid", "akPTh9t", "oqgjooY", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MandateBridgeData {

    /* JADX INFO: renamed from: aNB31q, reason: from kotlin metadata and from toString */
    @SerializedName("bottomSheet")
    private final MandateBottomSheetDto bottomSheet;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("status")
    private final String status;

    /* JADX INFO: renamed from: akPTh9t, reason: from kotlin metadata and from toString */
    @SerializedName(TxnTagBottomSheetV3.EVENT_CATEGORY)
    private final String eventCategory;

    /* JADX INFO: renamed from: bsO5Vo, reason: from kotlin metadata and from toString */
    @SerializedName("mandateInfo")
    private final List<JQAVH> mandateInfo;

    /* JADX INFO: renamed from: bzHsCEa, reason: from kotlin metadata and from toString */
    @SerializedName("requestId")
    private final String requestId;

    /* JADX INFO: renamed from: c1pvtY, reason: from kotlin metadata and from toString */
    @SerializedName("ctaList")
    private final List<MandateCtaDto> ctaList;

    /* JADX INFO: renamed from: ceTXybVl, reason: from kotlin metadata and from toString */
    @SerializedName("showTimerAfterSec")
    private final Integer showTimerAfterSec;

    /* JADX INFO: renamed from: d3penA, reason: from kotlin metadata and from toString */
    @SerializedName("totalTimerDurationSec")
    private final Integer totalTimerDurationSec;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
    @SerializedName("payeeDetails")
    private final MandatePayeeDetails payeeDetails;

    /* JADX INFO: renamed from: eImdmIyv, reason: from kotlin metadata and from toString */
    @SerializedName("umn")
    private final String umn;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("respCode")
    private final String respCode;

    /* JADX INFO: renamed from: eTQUrp, reason: from kotlin metadata and from toString */
    @SerializedName("refRrn")
    private final String refRrn;

    /* JADX INFO: renamed from: egsKh, reason: from kotlin metadata and from toString */
    @SerializedName("fallbackData")
    private final MandateFallbackDataDto fallbackData;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("txnStatus")
    private final String txnStatus;

    /* JADX INFO: renamed from: f4bPf, reason: from kotlin metadata and from toString */
    @SerializedName("timerPhases")
    private final List<MandateTimerPhaseDto> timerPhases;

    /* JADX INFO: renamed from: fIz14cTt, reason: from kotlin metadata and from toString */
    @SerializedName("bottomSheetList")
    private final List<MandateBottomSheetDto> bottomSheetList;

    /* JADX INFO: renamed from: fk0tr, reason: from kotlin metadata and from toString */
    @SerializedName("profileBgColor")
    private final String profileBgColor;

    /* JADX INFO: renamed from: gA0EO, reason: from kotlin metadata and from toString */
    @SerializedName("timestamp")
    private final String timestamp;

    /* JADX INFO: renamed from: gOqrBax, reason: from kotlin metadata and from toString */
    @SerializedName("payerLogoUrl")
    private final String payerLogoUrl;

    /* JADX INFO: renamed from: hOK23P5, reason: from kotlin metadata and from toString */
    @SerializedName("paymentSummaryCard")
    private final Map<String, Object> paymentSummaryCard;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    @SerializedName("respMessage")
    private final String respMessage;

    /* JADX INFO: renamed from: jAM6dcNA, reason: from kotlin metadata and from toString */
    @SerializedName("txnHeader")
    private final String txnHeader;

    /* JADX INFO: renamed from: jNLC3lHE, reason: from kotlin metadata and from toString */
    @SerializedName(SDKConstants.SEQUENCE_NUMBER)
    private final String seqNo;

    /* JADX INFO: renamed from: jdF33N, reason: from kotlin metadata and from toString */
    @SerializedName("txnDate")
    private final String txnDate;

    /* JADX INFO: renamed from: kOOHmYh, reason: from kotlin metadata and from toString */
    @SerializedName("orderId")
    private final String orderId;

    /* JADX INFO: renamed from: m7KrVcu, reason: from kotlin metadata and from toString */
    @SerializedName("blntIdentifier")
    private final String blntIdentifier;

    /* JADX INFO: renamed from: mK94T, reason: from kotlin metadata and from toString */
    @SerializedName("rrn")
    private final String rrn;

    /* JADX INFO: renamed from: mTWLV, reason: from kotlin metadata and from toString */
    @SerializedName("subHeader")
    private final String subHeader;

    /* JADX INFO: renamed from: myMyVU, reason: from kotlin metadata and from toString */
    @SerializedName("timeLineHeaders")
    private final MandateTimelineHeaderDto timeLineHeaders;

    /* JADX INFO: renamed from: n84TFkA9, reason: from kotlin metadata and from toString */
    @SerializedName("profileLogo")
    private final String profileLogo;

    /* JADX INFO: renamed from: nyeBEo, reason: from kotlin metadata and from toString */
    @SerializedName("txnId")
    private final String txnId;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata and from toString */
    @SerializedName("payerDetails")
    private final MandatePayerDetails payerDetails;

    /* JADX INFO: renamed from: oqgjooY, reason: from kotlin metadata and from toString */
    @SerializedName("eventLabelPaymentType")
    private final String eventLabelPaymentType;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    @SerializedName("amount")
    private final String amount;

    /* JADX INFO: renamed from: oyaOvpOs, reason: from kotlin metadata and from toString */
    @SerializedName("iconImageURL")
    private final String iconImageUrl;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata and from toString */
    @SerializedName("type")
    private final String type;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata and from toString */
    @SerializedName("poweredByLogo")
    private final String poweredByLogo;

    /* JADX INFO: renamed from: rJCQt16, reason: from kotlin metadata and from toString */
    @SerializedName(SFAsyncDataSourceManager.DESTINATION_HEADER)
    private final String header;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata and from toString */
    @SerializedName("psp")
    private final String psp;

    /* JADX INFO: renamed from: rrOpSI, reason: from kotlin metadata and from toString */
    @SerializedName("shareReceipt")
    private final Map<String, String> shareReceipt;

    /* JADX INFO: renamed from: rtsRj, reason: from kotlin metadata and from toString */
    @SerializedName("headerLogo")
    private final String headerLogo;

    /* JADX INFO: renamed from: sMxPLer, reason: from kotlin metadata and from toString */
    @SerializedName("messageList")
    private final List<MandateMessageDto> messageList;

    /* JADX INFO: renamed from: sVizei, reason: from kotlin metadata and from toString */
    @SerializedName("txnMetaInfo")
    private final MandateTxnMetaInfoDto txnMetaInfo;

    /* JADX INFO: renamed from: sgXstV, reason: from kotlin metadata and from toString */
    @SerializedName("timeline")
    private final List<MandateTimelineDto> timeline;

    /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata and from toString */
    @SerializedName("mandateType")
    private final String mandateType;

    /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata and from toString */
    @SerializedName("mandateSubType")
    private final String mandateSubType;

    /* JADX INFO: renamed from: wZvYQ, reason: from kotlin metadata and from toString */
    @SerializedName("mid")
    private final String mid;

    /* JADX INFO: renamed from: wtGiK9b, reason: from kotlin metadata and from toString */
    @SerializedName("referralFlag")
    private final Boolean referralFlag;

    /* JADX INFO: renamed from: ydGaB1bU, reason: from kotlin metadata and from toString */
    @SerializedName("displayNewScreen")
    private final Boolean displayNewScreen;

    /* JADX INFO: renamed from: yiLiUsMh, reason: from kotlin metadata and from toString */
    @SerializedName("paymentBreakupCard")
    private final Map<String, Object> paymentBreakupCard;

    /* JADX INFO: renamed from: yxejkub, reason: from kotlin metadata and from toString */
    @SerializedName("subTitle")
    private final String subTitle;

    /* JADX INFO: renamed from: z3luKc, reason: from kotlin metadata and from toString */
    @SerializedName("profileTextColor")
    private final String profileTextColor;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("rc")
    private final String rc;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata and from toString */
    @SerializedName("powerByLogo")
    private final String powerByLogo;

    public MandateBridgeData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 4194303, null);
    }

    /* JADX INFO: renamed from: aNB31q, reason: from getter */
    public final MandateTimelineHeaderDto getTimeLineHeaders() {
        return this.timeLineHeaders;
    }

    /* JADX INFO: renamed from: bsO5Vo, reason: from getter */
    public final Map getPaymentBreakupCard() {
        return this.paymentBreakupCard;
    }

    /* JADX INFO: renamed from: bzHsCEa, reason: from getter */
    public final MandateTxnMetaInfoDto getTxnMetaInfo() {
        return this.txnMetaInfo;
    }

    /* JADX INFO: renamed from: c1pvtY, reason: from getter */
    public final String getPowerByLogo() {
        return this.powerByLogo;
    }

    /* JADX INFO: renamed from: ceTXybVl, reason: from getter */
    public final String getRrn() {
        return this.rrn;
    }

    /* JADX INFO: renamed from: d3penA, reason: from getter */
    public final Map getShareReceipt() {
        return this.shareReceipt;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final List getCtaList() {
        return this.ctaList;
    }

    /* JADX INFO: renamed from: eImdmIyv, reason: from getter */
    public final String getPoweredByLogo() {
        return this.poweredByLogo;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: eTQUrp, reason: from getter */
    public final String getProfileLogo() {
        return this.profileLogo;
    }

    /* JADX INFO: renamed from: egsKh, reason: from getter */
    public final String getRespMessage() {
        return this.respMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandateBridgeData)) {
            return false;
        }
        MandateBridgeData mandateBridgeData = (MandateBridgeData) other;
        return Intrinsics.areEqual(this.txnStatus, mandateBridgeData.txnStatus) && Intrinsics.areEqual(this.status, mandateBridgeData.status) && Intrinsics.areEqual(this.respCode, mandateBridgeData.respCode) && Intrinsics.areEqual(this.rc, mandateBridgeData.rc) && Intrinsics.areEqual(this.respMessage, mandateBridgeData.respMessage) && Intrinsics.areEqual(this.amount, mandateBridgeData.amount) && Intrinsics.areEqual(this.payeeDetails, mandateBridgeData.payeeDetails) && Intrinsics.areEqual(this.payerDetails, mandateBridgeData.payerDetails) && Intrinsics.areEqual(this.psp, mandateBridgeData.psp) && Intrinsics.areEqual(this.powerByLogo, mandateBridgeData.powerByLogo) && Intrinsics.areEqual(this.poweredByLogo, mandateBridgeData.poweredByLogo) && Intrinsics.areEqual(this.type, mandateBridgeData.type) && Intrinsics.areEqual(this.mandateType, mandateBridgeData.mandateType) && Intrinsics.areEqual(this.mandateSubType, mandateBridgeData.mandateSubType) && Intrinsics.areEqual(this.subTitle, mandateBridgeData.subTitle) && Intrinsics.areEqual(this.subHeader, mandateBridgeData.subHeader) && Intrinsics.areEqual(this.header, mandateBridgeData.header) && Intrinsics.areEqual(this.txnHeader, mandateBridgeData.txnHeader) && Intrinsics.areEqual(this.headerLogo, mandateBridgeData.headerLogo) && Intrinsics.areEqual(this.iconImageUrl, mandateBridgeData.iconImageUrl) && Intrinsics.areEqual(this.profileLogo, mandateBridgeData.profileLogo) && Intrinsics.areEqual(this.mandateInfo, mandateBridgeData.mandateInfo) && Intrinsics.areEqual(this.messageList, mandateBridgeData.messageList) && Intrinsics.areEqual(this.ctaList, mandateBridgeData.ctaList) && Intrinsics.areEqual(this.umn, mandateBridgeData.umn) && Intrinsics.areEqual(this.rrn, mandateBridgeData.rrn) && Intrinsics.areEqual(this.refRrn, mandateBridgeData.refRrn) && Intrinsics.areEqual(this.txnId, mandateBridgeData.txnId) && Intrinsics.areEqual(this.referralFlag, mandateBridgeData.referralFlag) && Intrinsics.areEqual(this.txnDate, mandateBridgeData.txnDate) && Intrinsics.areEqual(this.timestamp, mandateBridgeData.timestamp) && Intrinsics.areEqual(this.profileBgColor, mandateBridgeData.profileBgColor) && Intrinsics.areEqual(this.profileTextColor, mandateBridgeData.profileTextColor) && Intrinsics.areEqual(this.fallbackData, mandateBridgeData.fallbackData) && Intrinsics.areEqual(this.showTimerAfterSec, mandateBridgeData.showTimerAfterSec) && Intrinsics.areEqual(this.totalTimerDurationSec, mandateBridgeData.totalTimerDurationSec) && Intrinsics.areEqual(this.timerPhases, mandateBridgeData.timerPhases) && Intrinsics.areEqual(this.timeLineHeaders, mandateBridgeData.timeLineHeaders) && Intrinsics.areEqual(this.timeline, mandateBridgeData.timeline) && Intrinsics.areEqual(this.displayNewScreen, mandateBridgeData.displayNewScreen) && Intrinsics.areEqual(this.bottomSheet, mandateBridgeData.bottomSheet) && Intrinsics.areEqual(this.bottomSheetList, mandateBridgeData.bottomSheetList) && Intrinsics.areEqual(this.txnMetaInfo, mandateBridgeData.txnMetaInfo) && Intrinsics.areEqual(this.blntIdentifier, mandateBridgeData.blntIdentifier) && Intrinsics.areEqual(this.shareReceipt, mandateBridgeData.shareReceipt) && Intrinsics.areEqual(this.paymentSummaryCard, mandateBridgeData.paymentSummaryCard) && Intrinsics.areEqual(this.paymentBreakupCard, mandateBridgeData.paymentBreakupCard) && Intrinsics.areEqual(this.payerLogoUrl, mandateBridgeData.payerLogoUrl) && Intrinsics.areEqual(this.requestId, mandateBridgeData.requestId) && Intrinsics.areEqual(this.seqNo, mandateBridgeData.seqNo) && Intrinsics.areEqual(this.orderId, mandateBridgeData.orderId) && Intrinsics.areEqual(this.mid, mandateBridgeData.mid) && Intrinsics.areEqual(this.eventCategory, mandateBridgeData.eventCategory) && Intrinsics.areEqual(this.eventLabelPaymentType, mandateBridgeData.eventLabelPaymentType);
    }

    public final MandateBridgeData eszJ2B0a(String txnStatus, String status, String respCode, String rc2, String respMessage, String amount, MandatePayeeDetails payeeDetails, MandatePayerDetails payerDetails, String psp, String powerByLogo, String poweredByLogo, String type, String mandateType, String mandateSubType, String subTitle, String subHeader, String header, String txnHeader, String headerLogo, String iconImageUrl, String profileLogo, List mandateInfo, List messageList, List ctaList, String umn, String rrn, String refRrn, String txnId, Boolean referralFlag, String txnDate, String timestamp, String profileBgColor, String profileTextColor, MandateFallbackDataDto fallbackData, Integer showTimerAfterSec, Integer totalTimerDurationSec, List timerPhases, MandateTimelineHeaderDto timeLineHeaders, List timeline, Boolean displayNewScreen, MandateBottomSheetDto bottomSheet, List bottomSheetList, MandateTxnMetaInfoDto txnMetaInfo, String blntIdentifier, Map shareReceipt, Map paymentSummaryCard, Map paymentBreakupCard, String payerLogoUrl, String requestId, String seqNo, String orderId, String mid, String eventCategory, String eventLabelPaymentType) {
        return new MandateBridgeData(txnStatus, status, respCode, rc2, respMessage, amount, payeeDetails, payerDetails, psp, powerByLogo, poweredByLogo, type, mandateType, mandateSubType, subTitle, subHeader, header, txnHeader, headerLogo, iconImageUrl, profileLogo, mandateInfo, messageList, ctaList, umn, rrn, refRrn, txnId, referralFlag, txnDate, timestamp, profileBgColor, profileTextColor, fallbackData, showTimerAfterSec, totalTimerDurationSec, timerPhases, timeLineHeaders, timeline, displayNewScreen, bottomSheet, bottomSheetList, txnMetaInfo, blntIdentifier, shareReceipt, paymentSummaryCard, paymentBreakupCard, payerLogoUrl, requestId, seqNo, orderId, mid, eventCategory, eventLabelPaymentType);
    }

    /* JADX INFO: renamed from: f4bPf, reason: from getter */
    public final Integer getShowTimerAfterSec() {
        return this.showTimerAfterSec;
    }

    /* JADX INFO: renamed from: fIz14cTt, reason: from getter */
    public final List getTimeline() {
        return this.timeline;
    }

    /* JADX INFO: renamed from: fk0tr, reason: from getter */
    public final Boolean getReferralFlag() {
        return this.referralFlag;
    }

    /* JADX INFO: renamed from: gA0EO, reason: from getter */
    public final String getRefRrn() {
        return this.refRrn;
    }

    /* JADX INFO: renamed from: gOqrBax, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: hOK23P5, reason: from getter */
    public final String getTxnDate() {
        return this.txnDate;
    }

    public int hashCode() {
        String str = this.txnStatus;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.status;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.respCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rc;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.respMessage;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.amount;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        MandatePayeeDetails mandatePayeeDetails = this.payeeDetails;
        int iHashCode7 = (iHashCode6 + (mandatePayeeDetails == null ? 0 : mandatePayeeDetails.hashCode())) * 31;
        MandatePayerDetails mandatePayerDetails = this.payerDetails;
        int iHashCode8 = (iHashCode7 + (mandatePayerDetails == null ? 0 : mandatePayerDetails.hashCode())) * 31;
        String str7 = this.psp;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.powerByLogo;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.poweredByLogo;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.type;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.mandateType;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.mandateSubType;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.subTitle;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.subHeader;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.header;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.txnHeader;
        int iHashCode18 = (iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.headerLogo;
        int iHashCode19 = (iHashCode18 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.iconImageUrl;
        int iHashCode20 = (iHashCode19 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.profileLogo;
        int iHashCode21 = (iHashCode20 + (str19 == null ? 0 : str19.hashCode())) * 31;
        List<JQAVH> list = this.mandateInfo;
        int iHashCode22 = (iHashCode21 + (list == null ? 0 : list.hashCode())) * 31;
        List<MandateMessageDto> list2 = this.messageList;
        int iHashCode23 = (iHashCode22 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<MandateCtaDto> list3 = this.ctaList;
        int iHashCode24 = (iHashCode23 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str20 = this.umn;
        int iHashCode25 = (iHashCode24 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.rrn;
        int iHashCode26 = (iHashCode25 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.refRrn;
        int iHashCode27 = (iHashCode26 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.txnId;
        int iHashCode28 = (iHashCode27 + (str23 == null ? 0 : str23.hashCode())) * 31;
        Boolean bool = this.referralFlag;
        int iHashCode29 = (iHashCode28 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str24 = this.txnDate;
        int iHashCode30 = (iHashCode29 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.timestamp;
        int iHashCode31 = (iHashCode30 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.profileBgColor;
        int iHashCode32 = (iHashCode31 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.profileTextColor;
        int iHashCode33 = (iHashCode32 + (str27 == null ? 0 : str27.hashCode())) * 31;
        MandateFallbackDataDto mandateFallbackDataDto = this.fallbackData;
        int iHashCode34 = (iHashCode33 + (mandateFallbackDataDto == null ? 0 : mandateFallbackDataDto.hashCode())) * 31;
        Integer num = this.showTimerAfterSec;
        int iHashCode35 = (iHashCode34 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.totalTimerDurationSec;
        int iHashCode36 = (iHashCode35 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<MandateTimerPhaseDto> list4 = this.timerPhases;
        int iHashCode37 = (iHashCode36 + (list4 == null ? 0 : list4.hashCode())) * 31;
        MandateTimelineHeaderDto mandateTimelineHeaderDto = this.timeLineHeaders;
        int iHashCode38 = (iHashCode37 + (mandateTimelineHeaderDto == null ? 0 : mandateTimelineHeaderDto.hashCode())) * 31;
        List<MandateTimelineDto> list5 = this.timeline;
        int iHashCode39 = (iHashCode38 + (list5 == null ? 0 : list5.hashCode())) * 31;
        Boolean bool2 = this.displayNewScreen;
        int iHashCode40 = (iHashCode39 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        MandateBottomSheetDto mandateBottomSheetDto = this.bottomSheet;
        int iHashCode41 = (iHashCode40 + (mandateBottomSheetDto == null ? 0 : mandateBottomSheetDto.hashCode())) * 31;
        List<MandateBottomSheetDto> list6 = this.bottomSheetList;
        int iHashCode42 = (iHashCode41 + (list6 == null ? 0 : list6.hashCode())) * 31;
        MandateTxnMetaInfoDto mandateTxnMetaInfoDto = this.txnMetaInfo;
        int iHashCode43 = (iHashCode42 + (mandateTxnMetaInfoDto == null ? 0 : mandateTxnMetaInfoDto.hashCode())) * 31;
        String str28 = this.blntIdentifier;
        int iHashCode44 = (iHashCode43 + (str28 == null ? 0 : str28.hashCode())) * 31;
        Map<String, String> map = this.shareReceipt;
        int iHashCode45 = (iHashCode44 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.paymentSummaryCard;
        int iHashCode46 = (iHashCode45 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.paymentBreakupCard;
        int iHashCode47 = (iHashCode46 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str29 = this.payerLogoUrl;
        int iHashCode48 = (iHashCode47 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.requestId;
        int iHashCode49 = (iHashCode48 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.seqNo;
        int iHashCode50 = (iHashCode49 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.orderId;
        int iHashCode51 = (iHashCode50 + (str32 == null ? 0 : str32.hashCode())) * 31;
        String str33 = this.mid;
        int iHashCode52 = (iHashCode51 + (str33 == null ? 0 : str33.hashCode())) * 31;
        String str34 = this.eventCategory;
        int iHashCode53 = (iHashCode52 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.eventLabelPaymentType;
        return iHashCode53 + (str35 != null ? str35.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final MandateBottomSheetDto getBottomSheet() {
        return this.bottomSheet;
    }

    /* JADX INFO: renamed from: jAM6dcNA, reason: from getter */
    public final List getMessageList() {
        return this.messageList;
    }

    /* JADX INFO: renamed from: jNLC3lHE, reason: from getter */
    public final String getTxnStatus() {
        return this.txnStatus;
    }

    /* JADX INFO: renamed from: jdF33N, reason: from getter */
    public final String getRc() {
        return this.rc;
    }

    /* JADX INFO: renamed from: kOOHmYh, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: m7KrVcu, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: mK94T, reason: from getter */
    public final String getProfileBgColor() {
        return this.profileBgColor;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final String getMandateSubType() {
        return this.mandateSubType;
    }

    /* JADX INFO: renamed from: myMyVU, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: n84TFkA9, reason: from getter */
    public final String getPayerLogoUrl() {
        return this.payerLogoUrl;
    }

    /* JADX INFO: renamed from: nyeBEo, reason: from getter */
    public final String getProfileTextColor() {
        return this.profileTextColor;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final Boolean getDisplayNewScreen() {
        return this.displayNewScreen;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final List getBottomSheetList() {
        return this.bottomSheetList;
    }

    /* JADX INFO: renamed from: oyaOvpOs, reason: from getter */
    public final MandatePayerDetails getPayerDetails() {
        return this.payerDetails;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final MandateFallbackDataDto getFallbackData() {
        return this.fallbackData;
    }

    /* JADX INFO: renamed from: rJCQt16, reason: from getter */
    public final String getMandateType() {
        return this.mandateType;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getEventCategory() {
        return this.eventCategory;
    }

    /* JADX INFO: renamed from: rrOpSI, reason: from getter */
    public final Integer getTotalTimerDurationSec() {
        return this.totalTimerDurationSec;
    }

    /* JADX INFO: renamed from: rtsRj, reason: from getter */
    public final MandatePayeeDetails getPayeeDetails() {
        return this.payeeDetails;
    }

    /* JADX INFO: renamed from: sMxPLer, reason: from getter */
    public final Map getPaymentSummaryCard() {
        return this.paymentSummaryCard;
    }

    /* JADX INFO: renamed from: sVizei, reason: from getter */
    public final List getTimerPhases() {
        return this.timerPhases;
    }

    /* JADX INFO: renamed from: sgXstV, reason: from getter */
    public final String getSubHeader() {
        return this.subHeader;
    }

    public String toString() {
        return "MandateBridgeData(txnStatus=" + this.txnStatus + ", status=" + this.status + ", respCode=" + this.respCode + ", rc=" + this.rc + ", respMessage=" + this.respMessage + ", amount=" + this.amount + ", payeeDetails=" + this.payeeDetails + ", payerDetails=" + this.payerDetails + ", psp=" + this.psp + ", powerByLogo=" + this.powerByLogo + ", poweredByLogo=" + this.poweredByLogo + ", type=" + this.type + ", mandateType=" + this.mandateType + ", mandateSubType=" + this.mandateSubType + ", subTitle=" + this.subTitle + ", subHeader=" + this.subHeader + ", header=" + this.header + ", txnHeader=" + this.txnHeader + ", headerLogo=" + this.headerLogo + ", iconImageUrl=" + this.iconImageUrl + ", profileLogo=" + this.profileLogo + ", mandateInfo=" + this.mandateInfo + ", messageList=" + this.messageList + ", ctaList=" + this.ctaList + ", umn=" + this.umn + ", rrn=" + this.rrn + ", refRrn=" + this.refRrn + ", txnId=" + this.txnId + ", referralFlag=" + this.referralFlag + ", txnDate=" + this.txnDate + ", timestamp=" + this.timestamp + ", profileBgColor=" + this.profileBgColor + ", profileTextColor=" + this.profileTextColor + ", fallbackData=" + this.fallbackData + ", showTimerAfterSec=" + this.showTimerAfterSec + ", totalTimerDurationSec=" + this.totalTimerDurationSec + ", timerPhases=" + this.timerPhases + ", timeLineHeaders=" + this.timeLineHeaders + ", timeline=" + this.timeline + ", displayNewScreen=" + this.displayNewScreen + ", bottomSheet=" + this.bottomSheet + ", bottomSheetList=" + this.bottomSheetList + ", txnMetaInfo=" + this.txnMetaInfo + ", blntIdentifier=" + this.blntIdentifier + ", shareReceipt=" + this.shareReceipt + ", paymentSummaryCard=" + this.paymentSummaryCard + ", paymentBreakupCard=" + this.paymentBreakupCard + ", payerLogoUrl=" + this.payerLogoUrl + ", requestId=" + this.requestId + ", seqNo=" + this.seqNo + ", orderId=" + this.orderId + ", mid=" + this.mid + ", eventCategory=" + this.eventCategory + ", eventLabelPaymentType=" + this.eventLabelPaymentType + ")";
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final String getHeaderLogo() {
        return this.headerLogo;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final String getIconImageUrl() {
        return this.iconImageUrl;
    }

    /* JADX INFO: renamed from: wZvYQ, reason: from getter */
    public final String getUmn() {
        return this.umn;
    }

    /* JADX INFO: renamed from: wtGiK9b, reason: from getter */
    public final String getPsp() {
        return this.psp;
    }

    /* JADX INFO: renamed from: ydGaB1bU, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: yiLiUsMh, reason: from getter */
    public final String getTxnHeader() {
        return this.txnHeader;
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final List getMandateInfo() {
        return this.mandateInfo;
    }

    /* JADX INFO: renamed from: z3luKc, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getBlntIdentifier() {
        return this.blntIdentifier;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getEventLabelPaymentType() {
        return this.eventLabelPaymentType;
    }

    public MandateBridgeData(String str, String str2, String str3, String str4, String str5, String str6, MandatePayeeDetails mandatePayeeDetails, MandatePayerDetails mandatePayerDetails, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, List list, List list2, List list3, String str20, String str21, String str22, String str23, Boolean bool, String str24, String str25, String str26, String str27, MandateFallbackDataDto mandateFallbackDataDto, Integer num, Integer num2, List list4, MandateTimelineHeaderDto mandateTimelineHeaderDto, List list5, Boolean bool2, MandateBottomSheetDto mandateBottomSheetDto, List list6, MandateTxnMetaInfoDto mandateTxnMetaInfoDto, String str28, Map map, Map map2, Map map3, String str29, String str30, String str31, String str32, String str33, String str34, String str35) {
        this.txnStatus = str;
        this.status = str2;
        this.respCode = str3;
        this.rc = str4;
        this.respMessage = str5;
        this.amount = str6;
        this.payeeDetails = mandatePayeeDetails;
        this.payerDetails = mandatePayerDetails;
        this.psp = str7;
        this.powerByLogo = str8;
        this.poweredByLogo = str9;
        this.type = str10;
        this.mandateType = str11;
        this.mandateSubType = str12;
        this.subTitle = str13;
        this.subHeader = str14;
        this.header = str15;
        this.txnHeader = str16;
        this.headerLogo = str17;
        this.iconImageUrl = str18;
        this.profileLogo = str19;
        this.mandateInfo = list;
        this.messageList = list2;
        this.ctaList = list3;
        this.umn = str20;
        this.rrn = str21;
        this.refRrn = str22;
        this.txnId = str23;
        this.referralFlag = bool;
        this.txnDate = str24;
        this.timestamp = str25;
        this.profileBgColor = str26;
        this.profileTextColor = str27;
        this.fallbackData = mandateFallbackDataDto;
        this.showTimerAfterSec = num;
        this.totalTimerDurationSec = num2;
        this.timerPhases = list4;
        this.timeLineHeaders = mandateTimelineHeaderDto;
        this.timeline = list5;
        this.displayNewScreen = bool2;
        this.bottomSheet = mandateBottomSheetDto;
        this.bottomSheetList = list6;
        this.txnMetaInfo = mandateTxnMetaInfoDto;
        this.blntIdentifier = str28;
        this.shareReceipt = map;
        this.paymentSummaryCard = map2;
        this.paymentBreakupCard = map3;
        this.payerLogoUrl = str29;
        this.requestId = str30;
        this.seqNo = str31;
        this.orderId = str32;
        this.mid = str33;
        this.eventCategory = str34;
        this.eventLabelPaymentType = str35;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MandateBridgeData(String str, String str2, String str3, String str4, String str5, String str6, MandatePayeeDetails mandatePayeeDetails, MandatePayerDetails mandatePayerDetails, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, List list, List list2, List list3, String str20, String str21, String str22, String str23, Boolean bool, String str24, String str25, String str26, String str27, MandateFallbackDataDto mandateFallbackDataDto, Integer num, Integer num2, List list4, MandateTimelineHeaderDto mandateTimelineHeaderDto, List list5, Boolean bool2, MandateBottomSheetDto mandateBottomSheetDto, List list6, MandateTxnMetaInfoDto mandateTxnMetaInfoDto, String str28, Map map, Map map2, Map map3, String str29, String str30, String str31, String str32, String str33, String str34, String str35, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        String str36 = (i10 & 1) != 0 ? null : str;
        this(str36, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : mandatePayeeDetails, (i10 & 128) != 0 ? null : mandatePayerDetails, (i10 & 256) != 0 ? null : str7, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str8, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str9, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str10, (i10 & 4096) != 0 ? null : str11, (i10 & 8192) != 0 ? null : str12, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str13, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str14, (i10 & 65536) != 0 ? null : str15, (i10 & 131072) != 0 ? null : str16, (i10 & 262144) != 0 ? null : str17, (i10 & 524288) != 0 ? null : str18, (i10 & 1048576) != 0 ? null : str19, (i10 & 2097152) != 0 ? null : list, (i10 & 4194304) != 0 ? null : list2, (i10 & 8388608) != 0 ? null : list3, (i10 & 16777216) != 0 ? null : str20, (i10 & 33554432) != 0 ? null : str21, (i10 & 67108864) != 0 ? null : str22, (i10 & 134217728) != 0 ? null : str23, (i10 & 268435456) != 0 ? null : bool, (i10 & 536870912) != 0 ? null : str24, (i10 & 1073741824) != 0 ? null : str25, (i10 & Integer.MIN_VALUE) != 0 ? null : str26, (i11 & 1) != 0 ? null : str27, (i11 & 2) != 0 ? null : mandateFallbackDataDto, (i11 & 4) != 0 ? null : num, (i11 & 8) != 0 ? null : num2, (i11 & 16) != 0 ? null : list4, (i11 & 32) != 0 ? null : mandateTimelineHeaderDto, (i11 & 64) != 0 ? null : list5, (i11 & 128) != 0 ? null : bool2, (i11 & 256) != 0 ? null : mandateBottomSheetDto, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : list6, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : mandateTxnMetaInfoDto, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str28, (i11 & 4096) != 0 ? null : map, (i11 & 8192) != 0 ? null : map2, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : map3, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str29, (i11 & 65536) != 0 ? null : str30, (i11 & 131072) != 0 ? null : str31, (i11 & 262144) != 0 ? null : str32, (i11 & 524288) != 0 ? null : str33, (i11 & 1048576) != 0 ? null : str34, (i11 & 2097152) != 0 ? null : str35);
    }
}
