package Mj;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: renamed from: Mj.AXWzg4r, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b(\n\u0002\u0010\b\n\u0002\bI\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u009d\u0001B\u0083\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u000f\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010 \u001a\u00020\b\u0012\b\b\u0002\u0010!\u001a\u00020\b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b&\u0010'J\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020(¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u00100J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u00100J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u00100J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u00100J\u0012\u00105\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u00100J\u0012\u00108\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b8\u00109J$\u0010:\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000fHÆ\u0003¢\u0006\u0004\b:\u0010;J\u0012\u0010<\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u00100J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u00100J\u0012\u0010>\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b>\u00100J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u00100J\u0012\u0010@\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b@\u00100J\u0012\u0010A\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bA\u00106J\u0012\u0010B\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bB\u00100J\u0012\u0010C\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bC\u00100J\u0012\u0010D\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\bD\u0010EJ\u0012\u0010F\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bF\u00100J$\u0010G\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u000fHÆ\u0003¢\u0006\u0004\bG\u0010;J\u0012\u0010H\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bH\u00100J\u0012\u0010I\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bI\u00100J\u0012\u0010J\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bJ\u00100J\u0010\u0010K\u001a\u00020\bHÆ\u0003¢\u0006\u0004\bK\u0010LJ\u0010\u0010M\u001a\u00020\bHÆ\u0003¢\u0006\u0004\bM\u0010LJ\u0012\u0010N\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bN\u00100J\u0012\u0010O\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bO\u00106J\u0012\u0010P\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\bP\u00106J\u0012\u0010Q\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bQ\u00100J\u008c\u0003\u0010R\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u000f2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010 \u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020\b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\bR\u0010SJ\u0010\u0010T\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bT\u00100J\u0010\u0010V\u001a\u00020UHÖ\u0001¢\u0006\u0004\bV\u0010WJ\u001a\u0010Y\u001a\u00020\b2\b\u0010X\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\bY\u0010ZR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010[\u001a\u0004\b\\\u00100\"\u0004\b]\u0010^R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010[\u001a\u0004\b_\u00100\"\u0004\b`\u0010^R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010[\u001a\u0004\ba\u00100\"\u0004\bb\u0010^R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010[\u001a\u0004\bc\u00100\"\u0004\bd\u0010^R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010[\u001a\u0004\be\u00100\"\u0004\bf\u0010^R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010g\u001a\u0004\b\t\u00106\"\u0004\bh\u0010iR$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010[\u001a\u0004\bj\u00100\"\u0004\bk\u0010^R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010l\u001a\u0004\bm\u00109\"\u0004\bn\u0010oR6\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010p\u001a\u0004\bq\u0010;\"\u0004\br\u0010sR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010[\u001a\u0004\bt\u00100\"\u0004\bu\u0010^R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010[\u001a\u0004\bv\u00100\"\u0004\bw\u0010^R$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010[\u001a\u0004\bx\u00100\"\u0004\by\u0010^R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010[\u001a\u0004\bz\u00100\"\u0004\b{\u0010^R$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010[\u001a\u0004\b|\u00100\"\u0004\b}\u0010^R$\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010g\u001a\u0004\b\u0016\u00106\"\u0004\b~\u0010iR%\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\b\u0017\u0010[\u001a\u0004\b\u007f\u00100\"\u0005\b\u0080\u0001\u0010^R&\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u0018\u0010[\u001a\u0005\b\u0081\u0001\u00100\"\u0005\b\u0082\u0001\u0010^R(\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001a\u0010\u0083\u0001\u001a\u0005\b\u0084\u0001\u0010E\"\u0006\b\u0085\u0001\u0010\u0086\u0001R&\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001b\u0010[\u001a\u0005\b\u0087\u0001\u00100\"\u0005\b\u0088\u0001\u0010^R8\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001c\u0010p\u001a\u0005\b\u0089\u0001\u0010;\"\u0005\b\u008a\u0001\u0010sR&\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001d\u0010[\u001a\u0005\b\u008b\u0001\u00100\"\u0005\b\u008c\u0001\u0010^R&\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001e\u0010[\u001a\u0005\b\u008d\u0001\u00100\"\u0005\b\u008e\u0001\u0010^R&\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001f\u0010[\u001a\u0005\b\u008f\u0001\u00100\"\u0005\b\u0090\u0001\u0010^R%\u0010 \u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b \u0010\u0091\u0001\u001a\u0004\b \u0010L\"\u0006\b\u0092\u0001\u0010\u0093\u0001R%\u0010!\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b!\u0010\u0091\u0001\u001a\u0004\b!\u0010L\"\u0006\b\u0094\u0001\u0010\u0093\u0001R&\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\"\u0010[\u001a\u0005\b\u0095\u0001\u00100\"\u0005\b\u0096\u0001\u0010^R&\u0010#\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b#\u0010g\u001a\u0005\b\u0097\u0001\u00106\"\u0005\b\u0098\u0001\u0010iR%\u0010$\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\b$\u0010g\u001a\u0004\b$\u00106\"\u0005\b\u0099\u0001\u0010iR&\u0010%\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b%\u0010[\u001a\u0005\b\u009a\u0001\u00100\"\u0005\b\u009b\u0001\u0010^R\u0017\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b+\u0010\u009c\u0001¨\u0006\u009e\u0001"}, d2 = {"LMj/AXWzg4r;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "bank", "ifsc", "maskedAccountNumber", "displayAccountNumber", CJRConstants.PASS_ACCT_TYPE, "", "isPrimary", "derivedAccRefId", "LMj/RFQ3AA8;", "pspLinkedAccount", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "pspToLink", "name", "txnAllowed", "accPvdIfsc", "pgBankCode", "branchAddress", PayUtility.IS_UPI_CREDIT_LINE, "warningMessage", "logoUrl", "LMj/AAnYcst;", "upiBankMetaData", "aeba", "supportedRegMobFormats", "cardType", "creditAccountReferenceNumber", "bin", "isProgress", "isSelected", "qrData", "setMpinViaDebit", "isPostpaidUser", "displayBankName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;LMj/RFQ3AA8;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;LMj/AAnYcst;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "LMj/AXWzg4r$MY3jR;", "getPaymentMode", "()LMj/AXWzg4r$MY3jR;", "paymentMode", "", "setPaymentMode", "(LMj/AXWzg4r$MY3jR;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/lang/Boolean;", "component7", "component8", "()LMj/RFQ3AA8;", "component9", "()Ljava/util/ArrayList;", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "()LMj/AAnYcst;", "component19", "component20", "component21", "component22", "component23", "component24", "()Z", "component25", "component26", "component27", "component28", "component29", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;LMj/RFQ3AA8;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;LMj/AAnYcst;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)LMj/AXWzg4r;", "toString", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBank", "setBank", "(Ljava/lang/String;)V", "getIfsc", "setIfsc", "getMaskedAccountNumber", "setMaskedAccountNumber", "getDisplayAccountNumber", "setDisplayAccountNumber", "getAccountType", "setAccountType", "Ljava/lang/Boolean;", "setPrimary", "(Ljava/lang/Boolean;)V", "getDerivedAccRefId", "setDerivedAccRefId", "LMj/RFQ3AA8;", "getPspLinkedAccount", "setPspLinkedAccount", "(LMj/RFQ3AA8;)V", "Ljava/util/ArrayList;", "getPspToLink", "setPspToLink", "(Ljava/util/ArrayList;)V", "getName", "setName", "getTxnAllowed", "setTxnAllowed", "getAccPvdIfsc", "setAccPvdIfsc", "getPgBankCode", "setPgBankCode", "getBranchAddress", "setBranchAddress", "setUpiCreditLine", "getWarningMessage", "setWarningMessage", "getLogoUrl", "setLogoUrl", "LMj/AAnYcst;", "getUpiBankMetaData", "setUpiBankMetaData", "(LMj/AAnYcst;)V", "getAeba", "setAeba", "getSupportedRegMobFormats", "setSupportedRegMobFormats", "getCardType", "setCardType", "getCreditAccountReferenceNumber", "setCreditAccountReferenceNumber", "getBin", "setBin", "Z", "setProgress", "(Z)V", "setSelected", "getQrData", "setQrData", "getSetMpinViaDebit", "setSetMpinViaDebit", "setPostpaidUser", "getDisplayBankName", "setDisplayBankName", "LMj/AXWzg4r$MY3jR;", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiSinglePspBankAccount extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName("accPvdIfsc")
    private String accPvdIfsc;

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private String accountType;

    @SerializedName("aeba")
    private String aeba;

    @SerializedName("bank")
    private String bank;

    @SerializedName("bin")
    private String bin;

    @SerializedName("branchAddress")
    private String branchAddress;

    @SerializedName("cardType")
    private String cardType;

    @SerializedName("creditAccountReferenceNumber")
    private String creditAccountReferenceNumber;

    @SerializedName("derivedAccRefId")
    private String derivedAccRefId;

    @SerializedName("displayAccountNumber")
    private String displayAccountNumber;

    @SerializedName("displayBankName")
    private String displayBankName;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName("isPostpaidUser")
    private Boolean isPostpaidUser;

    @SerializedName("isPrimary")
    private Boolean isPrimary;

    @SerializedName("progress")
    private boolean isProgress;

    @SerializedName("isSelected")
    private boolean isSelected;

    @SerializedName(PayUtility.IS_UPI_CREDIT_LINE)
    private Boolean isUpiCreditLine;

    @SerializedName("logo-url")
    private String logoUrl;

    @SerializedName("maskedAccountNumber")
    private String maskedAccountNumber;

    @SerializedName("name")
    private String name;
    private MY3jR paymentMode;

    @SerializedName("pgBankCode")
    private String pgBankCode;

    @SerializedName("pspLinkedAccount")
    private UpiBankPspDetail pspLinkedAccount;

    @SerializedName("pspToLink")
    private ArrayList<Object> pspToLink;

    @SerializedName("qrData")
    private String qrData;

    @SerializedName("setMpinViaDebit")
    private Boolean setMpinViaDebit;

    @SerializedName("supported_reg_mob_formats")
    private ArrayList<String> supportedRegMobFormats;

    @SerializedName("txnAllowed")
    private String txnAllowed;

    @SerializedName("bankMetaData")
    private UpiBankMetaData upiBankMetaData;

    @SerializedName("warningMessage")
    private String warningMessage;

    /* JADX INFO: renamed from: Mj.AXWzg4r$MY3jR */
    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        UPI,
        UPI_LITE,
        UPI_CC;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public UpiSinglePspBankAccount() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, 536870911, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiSinglePspBankAccount copy$default(UpiSinglePspBankAccount upiSinglePspBankAccount, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, UpiBankPspDetail upiBankPspDetail, ArrayList arrayList, String str7, String str8, String str9, String str10, String str11, Boolean bool2, String str12, String str13, UpiBankMetaData upiBankMetaData, String str14, ArrayList arrayList2, String str15, String str16, String str17, boolean z10, boolean z11, String str18, Boolean bool3, Boolean bool4, String str19, int i10, Object obj) {
        String str20;
        Boolean bool5;
        String str21 = (i10 & 1) != 0 ? upiSinglePspBankAccount.bank : str;
        String str22 = (i10 & 2) != 0 ? upiSinglePspBankAccount.ifsc : str2;
        String str23 = (i10 & 4) != 0 ? upiSinglePspBankAccount.maskedAccountNumber : str3;
        String str24 = (i10 & 8) != 0 ? upiSinglePspBankAccount.displayAccountNumber : str4;
        String str25 = (i10 & 16) != 0 ? upiSinglePspBankAccount.accountType : str5;
        Boolean bool6 = (i10 & 32) != 0 ? upiSinglePspBankAccount.isPrimary : bool;
        String str26 = (i10 & 64) != 0 ? upiSinglePspBankAccount.derivedAccRefId : str6;
        UpiBankPspDetail upiBankPspDetail2 = (i10 & 128) != 0 ? upiSinglePspBankAccount.pspLinkedAccount : upiBankPspDetail;
        ArrayList arrayList3 = (i10 & 256) != 0 ? upiSinglePspBankAccount.pspToLink : arrayList;
        String str27 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? upiSinglePspBankAccount.name : str7;
        String str28 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? upiSinglePspBankAccount.txnAllowed : str8;
        String str29 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? upiSinglePspBankAccount.accPvdIfsc : str9;
        String str30 = (i10 & 4096) != 0 ? upiSinglePspBankAccount.pgBankCode : str10;
        String str31 = (i10 & 8192) != 0 ? upiSinglePspBankAccount.branchAddress : str11;
        String str32 = str21;
        Boolean bool7 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? upiSinglePspBankAccount.isUpiCreditLine : bool2;
        String str33 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? upiSinglePspBankAccount.warningMessage : str12;
        String str34 = (i10 & 65536) != 0 ? upiSinglePspBankAccount.logoUrl : str13;
        UpiBankMetaData upiBankMetaData2 = (i10 & 131072) != 0 ? upiSinglePspBankAccount.upiBankMetaData : upiBankMetaData;
        String str35 = (i10 & 262144) != 0 ? upiSinglePspBankAccount.aeba : str14;
        ArrayList arrayList4 = (i10 & 524288) != 0 ? upiSinglePspBankAccount.supportedRegMobFormats : arrayList2;
        String str36 = (i10 & 1048576) != 0 ? upiSinglePspBankAccount.cardType : str15;
        String str37 = (i10 & 2097152) != 0 ? upiSinglePspBankAccount.creditAccountReferenceNumber : str16;
        String str38 = (i10 & 4194304) != 0 ? upiSinglePspBankAccount.bin : str17;
        boolean z12 = (i10 & 8388608) != 0 ? upiSinglePspBankAccount.isProgress : z10;
        boolean z13 = (i10 & 16777216) != 0 ? upiSinglePspBankAccount.isSelected : z11;
        String str39 = (i10 & 33554432) != 0 ? upiSinglePspBankAccount.qrData : str18;
        Boolean bool8 = (i10 & 67108864) != 0 ? upiSinglePspBankAccount.setMpinViaDebit : bool3;
        Boolean bool9 = (i10 & 134217728) != 0 ? upiSinglePspBankAccount.isPostpaidUser : bool4;
        if ((i10 & 268435456) != 0) {
            bool5 = bool9;
            str20 = upiSinglePspBankAccount.displayBankName;
        } else {
            str20 = str19;
            bool5 = bool9;
        }
        return upiSinglePspBankAccount.copy(str32, str22, str23, str24, str25, bool6, str26, upiBankPspDetail2, arrayList3, str27, str28, str29, str30, str31, bool7, str33, str34, upiBankMetaData2, str35, arrayList4, str36, str37, str38, z12, z13, str39, bool8, bool5, str20);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBank() {
        return this.bank;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTxnAllowed() {
        return this.txnAllowed;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAccPvdIfsc() {
        return this.accPvdIfsc;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPgBankCode() {
        return this.pgBankCode;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getBranchAddress() {
        return this.branchAddress;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getIsUpiCreditLine() {
        return this.isUpiCreditLine;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getWarningMessage() {
        return this.warningMessage;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final UpiBankMetaData getUpiBankMetaData() {
        return this.upiBankMetaData;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getAeba() {
        return this.aeba;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIfsc() {
        return this.ifsc;
    }

    public final ArrayList<String> component20() {
        return this.supportedRegMobFormats;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getCreditAccountReferenceNumber() {
        return this.creditAccountReferenceNumber;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getBin() {
        return this.bin;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getIsProgress() {
        return this.isProgress;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getQrData() {
        return this.qrData;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Boolean getSetMpinViaDebit() {
        return this.setMpinViaDebit;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Boolean getIsPostpaidUser() {
        return this.isPostpaidUser;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getDisplayBankName() {
        return this.displayBankName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayAccountNumber() {
        return this.displayAccountNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsPrimary() {
        return this.isPrimary;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDerivedAccRefId() {
        return this.derivedAccRefId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final UpiBankPspDetail getPspLinkedAccount() {
        return this.pspLinkedAccount;
    }

    public final ArrayList<Object> component9() {
        return this.pspToLink;
    }

    public final UpiSinglePspBankAccount copy(String bank, String ifsc, String maskedAccountNumber, String displayAccountNumber, String accountType, Boolean isPrimary, String derivedAccRefId, UpiBankPspDetail pspLinkedAccount, ArrayList<Object> pspToLink, String name, String txnAllowed, String accPvdIfsc, String pgBankCode, String branchAddress, Boolean isUpiCreditLine, String warningMessage, String logoUrl, UpiBankMetaData upiBankMetaData, String aeba, ArrayList<String> supportedRegMobFormats, String cardType, String creditAccountReferenceNumber, String bin, boolean isProgress, boolean isSelected, String qrData, Boolean setMpinViaDebit, Boolean isPostpaidUser, String displayBankName) {
        return new UpiSinglePspBankAccount(bank, ifsc, maskedAccountNumber, displayAccountNumber, accountType, isPrimary, derivedAccRefId, pspLinkedAccount, pspToLink, name, txnAllowed, accPvdIfsc, pgBankCode, branchAddress, isUpiCreditLine, warningMessage, logoUrl, upiBankMetaData, aeba, supportedRegMobFormats, cardType, creditAccountReferenceNumber, bin, isProgress, isSelected, qrData, setMpinViaDebit, isPostpaidUser, displayBankName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiSinglePspBankAccount)) {
            return false;
        }
        UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) other;
        return Intrinsics.areEqual(this.bank, upiSinglePspBankAccount.bank) && Intrinsics.areEqual(this.ifsc, upiSinglePspBankAccount.ifsc) && Intrinsics.areEqual(this.maskedAccountNumber, upiSinglePspBankAccount.maskedAccountNumber) && Intrinsics.areEqual(this.displayAccountNumber, upiSinglePspBankAccount.displayAccountNumber) && Intrinsics.areEqual(this.accountType, upiSinglePspBankAccount.accountType) && Intrinsics.areEqual(this.isPrimary, upiSinglePspBankAccount.isPrimary) && Intrinsics.areEqual(this.derivedAccRefId, upiSinglePspBankAccount.derivedAccRefId) && Intrinsics.areEqual(this.pspLinkedAccount, upiSinglePspBankAccount.pspLinkedAccount) && Intrinsics.areEqual(this.pspToLink, upiSinglePspBankAccount.pspToLink) && Intrinsics.areEqual(this.name, upiSinglePspBankAccount.name) && Intrinsics.areEqual(this.txnAllowed, upiSinglePspBankAccount.txnAllowed) && Intrinsics.areEqual(this.accPvdIfsc, upiSinglePspBankAccount.accPvdIfsc) && Intrinsics.areEqual(this.pgBankCode, upiSinglePspBankAccount.pgBankCode) && Intrinsics.areEqual(this.branchAddress, upiSinglePspBankAccount.branchAddress) && Intrinsics.areEqual(this.isUpiCreditLine, upiSinglePspBankAccount.isUpiCreditLine) && Intrinsics.areEqual(this.warningMessage, upiSinglePspBankAccount.warningMessage) && Intrinsics.areEqual(this.logoUrl, upiSinglePspBankAccount.logoUrl) && Intrinsics.areEqual(this.upiBankMetaData, upiSinglePspBankAccount.upiBankMetaData) && Intrinsics.areEqual(this.aeba, upiSinglePspBankAccount.aeba) && Intrinsics.areEqual(this.supportedRegMobFormats, upiSinglePspBankAccount.supportedRegMobFormats) && Intrinsics.areEqual(this.cardType, upiSinglePspBankAccount.cardType) && Intrinsics.areEqual(this.creditAccountReferenceNumber, upiSinglePspBankAccount.creditAccountReferenceNumber) && Intrinsics.areEqual(this.bin, upiSinglePspBankAccount.bin) && this.isProgress == upiSinglePspBankAccount.isProgress && this.isSelected == upiSinglePspBankAccount.isSelected && Intrinsics.areEqual(this.qrData, upiSinglePspBankAccount.qrData) && Intrinsics.areEqual(this.setMpinViaDebit, upiSinglePspBankAccount.setMpinViaDebit) && Intrinsics.areEqual(this.isPostpaidUser, upiSinglePspBankAccount.isPostpaidUser) && Intrinsics.areEqual(this.displayBankName, upiSinglePspBankAccount.displayBankName);
    }

    public final String getAccPvdIfsc() {
        return this.accPvdIfsc;
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getAeba() {
        return this.aeba;
    }

    public final String getBank() {
        return this.bank;
    }

    public final String getBin() {
        return this.bin;
    }

    public final String getBranchAddress() {
        return this.branchAddress;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final String getCreditAccountReferenceNumber() {
        return this.creditAccountReferenceNumber;
    }

    public final String getDerivedAccRefId() {
        return this.derivedAccRefId;
    }

    public final String getDisplayAccountNumber() {
        return this.displayAccountNumber;
    }

    public final String getDisplayBankName() {
        return this.displayBankName;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public final String getName() {
        return this.name;
    }

    public final MY3jR getPaymentMode() {
        return this.paymentMode;
    }

    public final String getPgBankCode() {
        return this.pgBankCode;
    }

    public final UpiBankPspDetail getPspLinkedAccount() {
        return this.pspLinkedAccount;
    }

    public final ArrayList<Object> getPspToLink() {
        return this.pspToLink;
    }

    public final String getQrData() {
        return this.qrData;
    }

    public final Boolean getSetMpinViaDebit() {
        return this.setMpinViaDebit;
    }

    public final ArrayList<String> getSupportedRegMobFormats() {
        return this.supportedRegMobFormats;
    }

    public final String getTxnAllowed() {
        return this.txnAllowed;
    }

    public final UpiBankMetaData getUpiBankMetaData() {
        return this.upiBankMetaData;
    }

    public final String getWarningMessage() {
        return this.warningMessage;
    }

    public int hashCode() {
        String str = this.bank;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ifsc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.maskedAccountNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.displayAccountNumber;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.accountType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.isPrimary;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.derivedAccRefId;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        UpiBankPspDetail upiBankPspDetail = this.pspLinkedAccount;
        int iHashCode8 = (iHashCode7 + (upiBankPspDetail == null ? 0 : upiBankPspDetail.hashCode())) * 31;
        ArrayList<Object> arrayList = this.pspToLink;
        int iHashCode9 = (iHashCode8 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str7 = this.name;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.txnAllowed;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.accPvdIfsc;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.pgBankCode;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.branchAddress;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool2 = this.isUpiCreditLine;
        int iHashCode15 = (iHashCode14 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str12 = this.warningMessage;
        int iHashCode16 = (iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.logoUrl;
        int iHashCode17 = (iHashCode16 + (str13 == null ? 0 : str13.hashCode())) * 31;
        UpiBankMetaData upiBankMetaData = this.upiBankMetaData;
        int iHashCode18 = (iHashCode17 + (upiBankMetaData == null ? 0 : upiBankMetaData.hashCode())) * 31;
        String str14 = this.aeba;
        int iHashCode19 = (iHashCode18 + (str14 == null ? 0 : str14.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.supportedRegMobFormats;
        int iHashCode20 = (iHashCode19 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        String str15 = this.cardType;
        int iHashCode21 = (iHashCode20 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.creditAccountReferenceNumber;
        int iHashCode22 = (iHashCode21 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.bin;
        int iHashCode23 = (((((iHashCode22 + (str17 == null ? 0 : str17.hashCode())) * 31) + Boolean.hashCode(this.isProgress)) * 31) + Boolean.hashCode(this.isSelected)) * 31;
        String str18 = this.qrData;
        int iHashCode24 = (iHashCode23 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Boolean bool3 = this.setMpinViaDebit;
        int iHashCode25 = (iHashCode24 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isPostpaidUser;
        int iHashCode26 = (iHashCode25 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str19 = this.displayBankName;
        return iHashCode26 + (str19 != null ? str19.hashCode() : 0);
    }

    public final Boolean isPostpaidUser() {
        return this.isPostpaidUser;
    }

    public final Boolean isPrimary() {
        return this.isPrimary;
    }

    public final boolean isProgress() {
        return this.isProgress;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final Boolean isUpiCreditLine() {
        return this.isUpiCreditLine;
    }

    public final void setAccPvdIfsc(String str) {
        this.accPvdIfsc = str;
    }

    public final void setAccountType(String str) {
        this.accountType = str;
    }

    public final void setAeba(String str) {
        this.aeba = str;
    }

    public final void setBank(String str) {
        this.bank = str;
    }

    public final void setBin(String str) {
        this.bin = str;
    }

    public final void setBranchAddress(String str) {
        this.branchAddress = str;
    }

    public final void setCardType(String str) {
        this.cardType = str;
    }

    public final void setCreditAccountReferenceNumber(String str) {
        this.creditAccountReferenceNumber = str;
    }

    public final void setDerivedAccRefId(String str) {
        this.derivedAccRefId = str;
    }

    public final void setDisplayAccountNumber(String str) {
        this.displayAccountNumber = str;
    }

    public final void setDisplayBankName(String str) {
        this.displayBankName = str;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public final void setMaskedAccountNumber(String str) {
        this.maskedAccountNumber = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPaymentMode(MY3jR paymentMode) {
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        this.paymentMode = paymentMode;
    }

    public final void setPgBankCode(String str) {
        this.pgBankCode = str;
    }

    public final void setPostpaidUser(Boolean bool) {
        this.isPostpaidUser = bool;
    }

    public final void setPrimary(Boolean bool) {
        this.isPrimary = bool;
    }

    public final void setProgress(boolean z10) {
        this.isProgress = z10;
    }

    public final void setPspLinkedAccount(UpiBankPspDetail upiBankPspDetail) {
        this.pspLinkedAccount = upiBankPspDetail;
    }

    public final void setPspToLink(ArrayList<Object> arrayList) {
        this.pspToLink = arrayList;
    }

    public final void setQrData(String str) {
        this.qrData = str;
    }

    public final void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public final void setSetMpinViaDebit(Boolean bool) {
        this.setMpinViaDebit = bool;
    }

    public final void setSupportedRegMobFormats(ArrayList<String> arrayList) {
        this.supportedRegMobFormats = arrayList;
    }

    public final void setTxnAllowed(String str) {
        this.txnAllowed = str;
    }

    public final void setUpiBankMetaData(UpiBankMetaData upiBankMetaData) {
        this.upiBankMetaData = upiBankMetaData;
    }

    public final void setUpiCreditLine(Boolean bool) {
        this.isUpiCreditLine = bool;
    }

    public final void setWarningMessage(String str) {
        this.warningMessage = str;
    }

    public String toString() {
        return "UpiSinglePspBankAccount(bank=" + this.bank + ", ifsc=" + this.ifsc + ", maskedAccountNumber=" + this.maskedAccountNumber + ", displayAccountNumber=" + this.displayAccountNumber + ", accountType=" + this.accountType + ", isPrimary=" + this.isPrimary + ", derivedAccRefId=" + this.derivedAccRefId + ", pspLinkedAccount=" + this.pspLinkedAccount + ", pspToLink=" + this.pspToLink + ", name=" + this.name + ", txnAllowed=" + this.txnAllowed + ", accPvdIfsc=" + this.accPvdIfsc + ", pgBankCode=" + this.pgBankCode + ", branchAddress=" + this.branchAddress + ", isUpiCreditLine=" + this.isUpiCreditLine + ", warningMessage=" + this.warningMessage + ", logoUrl=" + this.logoUrl + ", upiBankMetaData=" + this.upiBankMetaData + ", aeba=" + this.aeba + ", supportedRegMobFormats=" + this.supportedRegMobFormats + ", cardType=" + this.cardType + ", creditAccountReferenceNumber=" + this.creditAccountReferenceNumber + ", bin=" + this.bin + ", isProgress=" + this.isProgress + ", isSelected=" + this.isSelected + ", qrData=" + this.qrData + ", setMpinViaDebit=" + this.setMpinViaDebit + ", isPostpaidUser=" + this.isPostpaidUser + ", displayBankName=" + this.displayBankName + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r56v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r57v1, types: [java.lang.Boolean] */
    public /* synthetic */ UpiSinglePspBankAccount(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, UpiBankPspDetail upiBankPspDetail, ArrayList arrayList, String str7, String str8, String str9, String str10, String str11, Boolean bool2, String str12, String str13, UpiBankMetaData upiBankMetaData, String str14, ArrayList arrayList2, String str15, String str16, String str17, boolean z10, boolean z11, String str18, Boolean bool3, Boolean bool4, String str19, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        String str20;
        UpiBankMetaData upiBankMetaData2;
        String str21 = (i10 & 1) != 0 ? null : str;
        String str22 = (i10 & 2) != 0 ? null : str2;
        String str23 = (i10 & 4) != 0 ? null : str3;
        String str24 = (i10 & 8) != 0 ? null : str4;
        String str25 = (i10 & 16) != 0 ? null : str5;
        Boolean bool5 = (i10 & 32) != 0 ? null : bool;
        String str26 = (i10 & 64) != 0 ? null : str6;
        UpiBankPspDetail upiBankPspDetail2 = (i10 & 128) != 0 ? null : upiBankPspDetail;
        ArrayList arrayList3 = (i10 & 256) != 0 ? new ArrayList() : arrayList;
        String str27 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str7;
        String str28 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str8;
        String str29 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str9;
        String str30 = (i10 & 4096) != 0 ? null : str10;
        String str31 = (i10 & 8192) != 0 ? null : str11;
        Boolean bool6 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : bool2;
        String str32 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str12;
        String str33 = (i10 & 65536) != 0 ? null : str13;
        if ((i10 & 131072) != 0) {
            str20 = null;
            upiBankMetaData2 = new UpiBankMetaData(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        } else {
            str20 = null;
            upiBankMetaData2 = upiBankMetaData;
        }
        this(str21, str22, str23, str24, str25, bool5, str26, upiBankPspDetail2, arrayList3, str27, str28, str29, str30, str31, bool6, str32, str33, upiBankMetaData2, (i10 & 262144) != 0 ? str20 : str14, (i10 & 524288) != 0 ? new ArrayList() : arrayList2, (i10 & 1048576) != 0 ? str20 : str15, (i10 & 2097152) != 0 ? str20 : str16, (i10 & 4194304) != 0 ? str20 : str17, (i10 & 8388608) != 0 ? false : z10, (i10 & 16777216) == 0 ? z11 : false, (i10 & 33554432) != 0 ? str20 : str18, (i10 & 67108864) != 0 ? str20 : bool3, (i10 & 134217728) != 0 ? str20 : bool4, (i10 & 268435456) != 0 ? str20 : str19);
    }

    public UpiSinglePspBankAccount(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, UpiBankPspDetail upiBankPspDetail, ArrayList<Object> arrayList, String str7, String str8, String str9, String str10, String str11, Boolean bool2, String str12, String str13, UpiBankMetaData upiBankMetaData, String str14, ArrayList<String> arrayList2, String str15, String str16, String str17, boolean z10, boolean z11, String str18, Boolean bool3, Boolean bool4, String str19) {
        this.bank = str;
        this.ifsc = str2;
        this.maskedAccountNumber = str3;
        this.displayAccountNumber = str4;
        this.accountType = str5;
        this.isPrimary = bool;
        this.derivedAccRefId = str6;
        this.pspLinkedAccount = upiBankPspDetail;
        this.pspToLink = arrayList;
        this.name = str7;
        this.txnAllowed = str8;
        this.accPvdIfsc = str9;
        this.pgBankCode = str10;
        this.branchAddress = str11;
        this.isUpiCreditLine = bool2;
        this.warningMessage = str12;
        this.logoUrl = str13;
        this.upiBankMetaData = upiBankMetaData;
        this.aeba = str14;
        this.supportedRegMobFormats = arrayList2;
        this.cardType = str15;
        this.creditAccountReferenceNumber = str16;
        this.bin = str17;
        this.isProgress = z10;
        this.isSelected = z11;
        this.qrData = str18;
        this.setMpinViaDebit = bool3;
        this.isPostpaidUser = bool4;
        this.displayBankName = str19;
        this.paymentMode = MY3jR.UPI;
    }
}
