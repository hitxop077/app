package Mj;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: renamed from: Mj.SFMiYa, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\b\n\u0002\bE\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0012\u0012\u001c\b\u0002\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0012\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010)J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010)J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010)J\u0012\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010)J\u0012\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b0\u0010.J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010)J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010)J\u001e\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b3\u00104J$\u00105\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0012HÆ\u0003¢\u0006\u0004\b5\u00106J$\u00107\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0012HÆ\u0003¢\u0006\u0004\b7\u00106J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u0010)J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010)J\u0012\u0010:\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b:\u0010)J\u0012\u0010;\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b;\u0010)J\u0012\u0010<\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b<\u0010.J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010)J\u0012\u0010>\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b>\u0010)J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u0010)J\u0012\u0010@\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0012\u0010B\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bB\u0010)J$\u0010C\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0012HÆ\u0003¢\u0006\u0004\bC\u00106J\u0012\u0010D\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bD\u0010)J\u0012\u0010E\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bE\u0010)J\u0012\u0010F\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bF\u0010)J\u0012\u0010G\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\bG\u0010.J\u0012\u0010H\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bH\u0010)J¢\u0003\u0010I\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u00122\u001c\b\u0002\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00122\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\bI\u0010JJ\u0010\u0010K\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bK\u0010)J\u0010\u0010M\u001a\u00020LHÖ\u0001¢\u0006\u0004\bM\u0010NJ\u001a\u0010P\u001a\u00020\u00072\b\u0010O\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\bP\u0010QR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010R\u001a\u0004\bS\u0010)\"\u0004\bT\u0010UR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010R\u001a\u0004\bV\u0010)\"\u0004\bW\u0010UR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010R\u001a\u0004\bX\u0010)\"\u0004\bY\u0010UR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010R\u001a\u0004\bZ\u0010)\"\u0004\b[\u0010UR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\\\u001a\u0004\b]\u0010.\"\u0004\b^\u0010_R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010R\u001a\u0004\b`\u0010)\"\u0004\ba\u0010UR$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\\\u001a\u0004\b\n\u0010.\"\u0004\bb\u0010_R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010R\u001a\u0004\bc\u0010)\"\u0004\bd\u0010UR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010R\u001a\u0004\be\u0010)\"\u0004\bf\u0010UR0\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010g\u001a\u0004\bh\u00104\"\u0004\bi\u0010jR6\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010k\u001a\u0004\bl\u00106\"\u0004\bm\u0010nR6\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010k\u001a\u0004\bo\u00106\"\u0004\bp\u0010nR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010R\u001a\u0004\bq\u0010)\"\u0004\br\u0010UR$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010R\u001a\u0004\bs\u0010)\"\u0004\bt\u0010UR$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010R\u001a\u0004\bu\u0010)\"\u0004\bv\u0010UR$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010R\u001a\u0004\bw\u0010)\"\u0004\bx\u0010UR$\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\\\u001a\u0004\b\u0019\u0010.\"\u0004\by\u0010_R$\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010R\u001a\u0004\bz\u0010)\"\u0004\b{\u0010UR$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010R\u001a\u0004\b|\u0010)\"\u0004\b}\u0010UR$\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010R\u001a\u0004\b~\u0010)\"\u0004\b\u007f\u0010UR(\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001e\u0010\u0080\u0001\u001a\u0005\b\u0081\u0001\u0010A\"\u0006\b\u0082\u0001\u0010\u0083\u0001R&\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001f\u0010R\u001a\u0005\b\u0084\u0001\u0010)\"\u0005\b\u0085\u0001\u0010UR8\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b \u0010k\u001a\u0005\b\u0086\u0001\u00106\"\u0005\b\u0087\u0001\u0010nR&\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b!\u0010R\u001a\u0005\b\u0088\u0001\u0010)\"\u0005\b\u0089\u0001\u0010UR&\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\"\u0010R\u001a\u0005\b\u008a\u0001\u0010)\"\u0005\b\u008b\u0001\u0010UR&\u0010#\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b#\u0010R\u001a\u0005\b\u008c\u0001\u0010)\"\u0005\b\u008d\u0001\u0010UR%\u0010$\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\b$\u0010\\\u001a\u0004\b$\u0010.\"\u0005\b\u008e\u0001\u0010_R&\u0010%\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b%\u0010R\u001a\u0005\b\u008f\u0001\u0010)\"\u0005\b\u0090\u0001\u0010U¨\u0006\u0091\u0001"}, d2 = {"LMj/SFMiYa;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "bank", "ifsc", "maskedAccountNumber", "displayAccountNumber", "", "setMpinViaDebit", CJRConstants.PASS_ACCT_TYPE, "isPrimary", "prefferedVpa", "prefferedAccRefId", "", "LMj/RFQ3AA8;", "pspWiseLinkedDetails", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "pspToLink", "tempAccRefId", "name", "txnAllowed", "accPvdIfsc", "pgBankCode", PayUtility.IS_UPI_CREDIT_LINE, "branchAddress", "warningMessage", "logoUrl", "LMj/AAnYcst;", "upiBankMetaData", "aeba", "supportedRegMobFormats", "cardType", "creditAccountReferenceNumber", "bin", "isPostpaidUser", "displayBankName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LMj/AAnYcst;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Boolean;", "component6", "component7", "component8", "component9", "component10", "()Ljava/util/Map;", "component11", "()Ljava/util/ArrayList;", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "()LMj/AAnYcst;", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LMj/AAnYcst;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)LMj/SFMiYa;", "toString", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBank", "setBank", "(Ljava/lang/String;)V", "getIfsc", "setIfsc", "getMaskedAccountNumber", "setMaskedAccountNumber", "getDisplayAccountNumber", "setDisplayAccountNumber", "Ljava/lang/Boolean;", "getSetMpinViaDebit", "setSetMpinViaDebit", "(Ljava/lang/Boolean;)V", "getAccountType", "setAccountType", "setPrimary", "getPrefferedVpa", "setPrefferedVpa", "getPrefferedAccRefId", "setPrefferedAccRefId", "Ljava/util/Map;", "getPspWiseLinkedDetails", "setPspWiseLinkedDetails", "(Ljava/util/Map;)V", "Ljava/util/ArrayList;", "getPspToLink", "setPspToLink", "(Ljava/util/ArrayList;)V", "getTempAccRefId", "setTempAccRefId", "getName", "setName", "getTxnAllowed", "setTxnAllowed", "getAccPvdIfsc", "setAccPvdIfsc", "getPgBankCode", "setPgBankCode", "setUpiCreditLine", "getBranchAddress", "setBranchAddress", "getWarningMessage", "setWarningMessage", "getLogoUrl", "setLogoUrl", "LMj/AAnYcst;", "getUpiBankMetaData", "setUpiBankMetaData", "(LMj/AAnYcst;)V", "getAeba", "setAeba", "getSupportedRegMobFormats", "setSupportedRegMobFormats", "getCardType", "setCardType", "getCreditAccountReferenceNumber", "setCreditAccountReferenceNumber", "getBin", "setBin", "setPostpaidUser", "getDisplayBankName", "setDisplayBankName", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiMultiPspBankAccount extends net.one97.paytm.pluginupi.common.model.SFMiYa {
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

    @SerializedName(PayUtility.IS_UPI_CREDIT_LINE)
    private Boolean isUpiCreditLine;

    @SerializedName("logo-url")
    private String logoUrl;

    @SerializedName("maskedAccountNumber")
    private String maskedAccountNumber;

    @SerializedName("name")
    private String name;

    @SerializedName("pgBankCode")
    private String pgBankCode;

    @SerializedName("prefferedAccRefId")
    private String prefferedAccRefId;

    @SerializedName("prefferedVpa")
    private String prefferedVpa;

    @SerializedName("pspToLink")
    private ArrayList<Object> pspToLink;

    @SerializedName("pspWiseLinkedDetails")
    private Map<String, UpiBankPspDetail> pspWiseLinkedDetails;

    @SerializedName("setMpinViaDebit")
    private Boolean setMpinViaDebit;

    @SerializedName("supported_reg_mob_formats")
    private ArrayList<String> supportedRegMobFormats;

    @SerializedName("tempAccRefIds")
    private ArrayList<String> tempAccRefId;

    @SerializedName("txnAllowed")
    private String txnAllowed;

    @SerializedName("bankMetaData")
    private UpiBankMetaData upiBankMetaData;

    @SerializedName("warningMessage")
    private String warningMessage;

    public UpiMultiPspBankAccount() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 268435455, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiMultiPspBankAccount copy$default(UpiMultiPspBankAccount upiMultiPspBankAccount, String str, String str2, String str3, String str4, Boolean bool, String str5, Boolean bool2, String str6, String str7, Map map, ArrayList arrayList, ArrayList arrayList2, String str8, String str9, String str10, String str11, Boolean bool3, String str12, String str13, String str14, UpiBankMetaData upiBankMetaData, String str15, ArrayList arrayList3, String str16, String str17, String str18, Boolean bool4, String str19, int i10, Object obj) {
        String str20;
        Boolean bool5;
        String str21 = (i10 & 1) != 0 ? upiMultiPspBankAccount.bank : str;
        String str22 = (i10 & 2) != 0 ? upiMultiPspBankAccount.ifsc : str2;
        String str23 = (i10 & 4) != 0 ? upiMultiPspBankAccount.maskedAccountNumber : str3;
        String str24 = (i10 & 8) != 0 ? upiMultiPspBankAccount.displayAccountNumber : str4;
        Boolean bool6 = (i10 & 16) != 0 ? upiMultiPspBankAccount.setMpinViaDebit : bool;
        String str25 = (i10 & 32) != 0 ? upiMultiPspBankAccount.accountType : str5;
        Boolean bool7 = (i10 & 64) != 0 ? upiMultiPspBankAccount.isPrimary : bool2;
        String str26 = (i10 & 128) != 0 ? upiMultiPspBankAccount.prefferedVpa : str6;
        String str27 = (i10 & 256) != 0 ? upiMultiPspBankAccount.prefferedAccRefId : str7;
        Map map2 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? upiMultiPspBankAccount.pspWiseLinkedDetails : map;
        ArrayList arrayList4 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? upiMultiPspBankAccount.pspToLink : arrayList;
        ArrayList arrayList5 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? upiMultiPspBankAccount.tempAccRefId : arrayList2;
        String str28 = (i10 & 4096) != 0 ? upiMultiPspBankAccount.name : str8;
        String str29 = (i10 & 8192) != 0 ? upiMultiPspBankAccount.txnAllowed : str9;
        String str30 = str21;
        String str31 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? upiMultiPspBankAccount.accPvdIfsc : str10;
        String str32 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? upiMultiPspBankAccount.pgBankCode : str11;
        Boolean bool8 = (i10 & 65536) != 0 ? upiMultiPspBankAccount.isUpiCreditLine : bool3;
        String str33 = (i10 & 131072) != 0 ? upiMultiPspBankAccount.branchAddress : str12;
        String str34 = (i10 & 262144) != 0 ? upiMultiPspBankAccount.warningMessage : str13;
        String str35 = (i10 & 524288) != 0 ? upiMultiPspBankAccount.logoUrl : str14;
        UpiBankMetaData upiBankMetaData2 = (i10 & 1048576) != 0 ? upiMultiPspBankAccount.upiBankMetaData : upiBankMetaData;
        String str36 = (i10 & 2097152) != 0 ? upiMultiPspBankAccount.aeba : str15;
        ArrayList arrayList6 = (i10 & 4194304) != 0 ? upiMultiPspBankAccount.supportedRegMobFormats : arrayList3;
        String str37 = (i10 & 8388608) != 0 ? upiMultiPspBankAccount.cardType : str16;
        String str38 = (i10 & 16777216) != 0 ? upiMultiPspBankAccount.creditAccountReferenceNumber : str17;
        String str39 = (i10 & 33554432) != 0 ? upiMultiPspBankAccount.bin : str18;
        Boolean bool9 = (i10 & 67108864) != 0 ? upiMultiPspBankAccount.isPostpaidUser : bool4;
        if ((i10 & 134217728) != 0) {
            bool5 = bool9;
            str20 = upiMultiPspBankAccount.displayBankName;
        } else {
            str20 = str19;
            bool5 = bool9;
        }
        return upiMultiPspBankAccount.copy(str30, str22, str23, str24, bool6, str25, bool7, str26, str27, map2, arrayList4, arrayList5, str28, str29, str31, str32, bool8, str33, str34, str35, upiBankMetaData2, str36, arrayList6, str37, str38, str39, bool5, str20);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBank() {
        return this.bank;
    }

    public final Map<String, UpiBankPspDetail> component10() {
        return this.pspWiseLinkedDetails;
    }

    public final ArrayList<Object> component11() {
        return this.pspToLink;
    }

    public final ArrayList<String> component12() {
        return this.tempAccRefId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getTxnAllowed() {
        return this.txnAllowed;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getAccPvdIfsc() {
        return this.accPvdIfsc;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getPgBankCode() {
        return this.pgBankCode;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Boolean getIsUpiCreditLine() {
        return this.isUpiCreditLine;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getBranchAddress() {
        return this.branchAddress;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getWarningMessage() {
        return this.warningMessage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIfsc() {
        return this.ifsc;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final UpiBankMetaData getUpiBankMetaData() {
        return this.upiBankMetaData;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getAeba() {
        return this.aeba;
    }

    public final ArrayList<String> component23() {
        return this.supportedRegMobFormats;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getCreditAccountReferenceNumber() {
        return this.creditAccountReferenceNumber;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getBin() {
        return this.bin;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Boolean getIsPostpaidUser() {
        return this.isPostpaidUser;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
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
    public final Boolean getSetMpinViaDebit() {
        return this.setMpinViaDebit;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsPrimary() {
        return this.isPrimary;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPrefferedVpa() {
        return this.prefferedVpa;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPrefferedAccRefId() {
        return this.prefferedAccRefId;
    }

    public final UpiMultiPspBankAccount copy(String bank, String ifsc, String maskedAccountNumber, String displayAccountNumber, Boolean setMpinViaDebit, String accountType, Boolean isPrimary, String prefferedVpa, String prefferedAccRefId, Map<String, UpiBankPspDetail> pspWiseLinkedDetails, ArrayList<Object> pspToLink, ArrayList<String> tempAccRefId, String name, String txnAllowed, String accPvdIfsc, String pgBankCode, Boolean isUpiCreditLine, String branchAddress, String warningMessage, String logoUrl, UpiBankMetaData upiBankMetaData, String aeba, ArrayList<String> supportedRegMobFormats, String cardType, String creditAccountReferenceNumber, String bin, Boolean isPostpaidUser, String displayBankName) {
        return new UpiMultiPspBankAccount(bank, ifsc, maskedAccountNumber, displayAccountNumber, setMpinViaDebit, accountType, isPrimary, prefferedVpa, prefferedAccRefId, pspWiseLinkedDetails, pspToLink, tempAccRefId, name, txnAllowed, accPvdIfsc, pgBankCode, isUpiCreditLine, branchAddress, warningMessage, logoUrl, upiBankMetaData, aeba, supportedRegMobFormats, cardType, creditAccountReferenceNumber, bin, isPostpaidUser, displayBankName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiMultiPspBankAccount)) {
            return false;
        }
        UpiMultiPspBankAccount upiMultiPspBankAccount = (UpiMultiPspBankAccount) other;
        return Intrinsics.areEqual(this.bank, upiMultiPspBankAccount.bank) && Intrinsics.areEqual(this.ifsc, upiMultiPspBankAccount.ifsc) && Intrinsics.areEqual(this.maskedAccountNumber, upiMultiPspBankAccount.maskedAccountNumber) && Intrinsics.areEqual(this.displayAccountNumber, upiMultiPspBankAccount.displayAccountNumber) && Intrinsics.areEqual(this.setMpinViaDebit, upiMultiPspBankAccount.setMpinViaDebit) && Intrinsics.areEqual(this.accountType, upiMultiPspBankAccount.accountType) && Intrinsics.areEqual(this.isPrimary, upiMultiPspBankAccount.isPrimary) && Intrinsics.areEqual(this.prefferedVpa, upiMultiPspBankAccount.prefferedVpa) && Intrinsics.areEqual(this.prefferedAccRefId, upiMultiPspBankAccount.prefferedAccRefId) && Intrinsics.areEqual(this.pspWiseLinkedDetails, upiMultiPspBankAccount.pspWiseLinkedDetails) && Intrinsics.areEqual(this.pspToLink, upiMultiPspBankAccount.pspToLink) && Intrinsics.areEqual(this.tempAccRefId, upiMultiPspBankAccount.tempAccRefId) && Intrinsics.areEqual(this.name, upiMultiPspBankAccount.name) && Intrinsics.areEqual(this.txnAllowed, upiMultiPspBankAccount.txnAllowed) && Intrinsics.areEqual(this.accPvdIfsc, upiMultiPspBankAccount.accPvdIfsc) && Intrinsics.areEqual(this.pgBankCode, upiMultiPspBankAccount.pgBankCode) && Intrinsics.areEqual(this.isUpiCreditLine, upiMultiPspBankAccount.isUpiCreditLine) && Intrinsics.areEqual(this.branchAddress, upiMultiPspBankAccount.branchAddress) && Intrinsics.areEqual(this.warningMessage, upiMultiPspBankAccount.warningMessage) && Intrinsics.areEqual(this.logoUrl, upiMultiPspBankAccount.logoUrl) && Intrinsics.areEqual(this.upiBankMetaData, upiMultiPspBankAccount.upiBankMetaData) && Intrinsics.areEqual(this.aeba, upiMultiPspBankAccount.aeba) && Intrinsics.areEqual(this.supportedRegMobFormats, upiMultiPspBankAccount.supportedRegMobFormats) && Intrinsics.areEqual(this.cardType, upiMultiPspBankAccount.cardType) && Intrinsics.areEqual(this.creditAccountReferenceNumber, upiMultiPspBankAccount.creditAccountReferenceNumber) && Intrinsics.areEqual(this.bin, upiMultiPspBankAccount.bin) && Intrinsics.areEqual(this.isPostpaidUser, upiMultiPspBankAccount.isPostpaidUser) && Intrinsics.areEqual(this.displayBankName, upiMultiPspBankAccount.displayBankName);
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

    public final String getPgBankCode() {
        return this.pgBankCode;
    }

    public final String getPrefferedAccRefId() {
        return this.prefferedAccRefId;
    }

    public final String getPrefferedVpa() {
        return this.prefferedVpa;
    }

    public final ArrayList<Object> getPspToLink() {
        return this.pspToLink;
    }

    public final Map<String, UpiBankPspDetail> getPspWiseLinkedDetails() {
        return this.pspWiseLinkedDetails;
    }

    public final Boolean getSetMpinViaDebit() {
        return this.setMpinViaDebit;
    }

    public final ArrayList<String> getSupportedRegMobFormats() {
        return this.supportedRegMobFormats;
    }

    public final ArrayList<String> getTempAccRefId() {
        return this.tempAccRefId;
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
        Boolean bool = this.setMpinViaDebit;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.accountType;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool2 = this.isPrimary;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str6 = this.prefferedVpa;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.prefferedAccRefId;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, UpiBankPspDetail> map = this.pspWiseLinkedDetails;
        int iHashCode10 = (iHashCode9 + (map == null ? 0 : map.hashCode())) * 31;
        ArrayList<Object> arrayList = this.pspToLink;
        int iHashCode11 = (iHashCode10 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.tempAccRefId;
        int iHashCode12 = (iHashCode11 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        String str8 = this.name;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.txnAllowed;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.accPvdIfsc;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.pgBankCode;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool3 = this.isUpiCreditLine;
        int iHashCode17 = (iHashCode16 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str12 = this.branchAddress;
        int iHashCode18 = (iHashCode17 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.warningMessage;
        int iHashCode19 = (iHashCode18 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.logoUrl;
        int iHashCode20 = (iHashCode19 + (str14 == null ? 0 : str14.hashCode())) * 31;
        UpiBankMetaData upiBankMetaData = this.upiBankMetaData;
        int iHashCode21 = (iHashCode20 + (upiBankMetaData == null ? 0 : upiBankMetaData.hashCode())) * 31;
        String str15 = this.aeba;
        int iHashCode22 = (iHashCode21 + (str15 == null ? 0 : str15.hashCode())) * 31;
        ArrayList<String> arrayList3 = this.supportedRegMobFormats;
        int iHashCode23 = (iHashCode22 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
        String str16 = this.cardType;
        int iHashCode24 = (iHashCode23 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.creditAccountReferenceNumber;
        int iHashCode25 = (iHashCode24 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.bin;
        int iHashCode26 = (iHashCode25 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Boolean bool4 = this.isPostpaidUser;
        int iHashCode27 = (iHashCode26 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str19 = this.displayBankName;
        return iHashCode27 + (str19 != null ? str19.hashCode() : 0);
    }

    public final Boolean isPostpaidUser() {
        return this.isPostpaidUser;
    }

    public final Boolean isPrimary() {
        return this.isPrimary;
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

    public final void setPgBankCode(String str) {
        this.pgBankCode = str;
    }

    public final void setPostpaidUser(Boolean bool) {
        this.isPostpaidUser = bool;
    }

    public final void setPrefferedAccRefId(String str) {
        this.prefferedAccRefId = str;
    }

    public final void setPrefferedVpa(String str) {
        this.prefferedVpa = str;
    }

    public final void setPrimary(Boolean bool) {
        this.isPrimary = bool;
    }

    public final void setPspToLink(ArrayList<Object> arrayList) {
        this.pspToLink = arrayList;
    }

    public final void setPspWiseLinkedDetails(Map<String, UpiBankPspDetail> map) {
        this.pspWiseLinkedDetails = map;
    }

    public final void setSetMpinViaDebit(Boolean bool) {
        this.setMpinViaDebit = bool;
    }

    public final void setSupportedRegMobFormats(ArrayList<String> arrayList) {
        this.supportedRegMobFormats = arrayList;
    }

    public final void setTempAccRefId(ArrayList<String> arrayList) {
        this.tempAccRefId = arrayList;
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
        return "UpiMultiPspBankAccount(bank=" + this.bank + ", ifsc=" + this.ifsc + ", maskedAccountNumber=" + this.maskedAccountNumber + ", displayAccountNumber=" + this.displayAccountNumber + ", setMpinViaDebit=" + this.setMpinViaDebit + ", accountType=" + this.accountType + ", isPrimary=" + this.isPrimary + ", prefferedVpa=" + this.prefferedVpa + ", prefferedAccRefId=" + this.prefferedAccRefId + ", pspWiseLinkedDetails=" + this.pspWiseLinkedDetails + ", pspToLink=" + this.pspToLink + ", tempAccRefId=" + this.tempAccRefId + ", name=" + this.name + ", txnAllowed=" + this.txnAllowed + ", accPvdIfsc=" + this.accPvdIfsc + ", pgBankCode=" + this.pgBankCode + ", isUpiCreditLine=" + this.isUpiCreditLine + ", branchAddress=" + this.branchAddress + ", warningMessage=" + this.warningMessage + ", logoUrl=" + this.logoUrl + ", upiBankMetaData=" + this.upiBankMetaData + ", aeba=" + this.aeba + ", supportedRegMobFormats=" + this.supportedRegMobFormats + ", cardType=" + this.cardType + ", creditAccountReferenceNumber=" + this.creditAccountReferenceNumber + ", bin=" + this.bin + ", isPostpaidUser=" + this.isPostpaidUser + ", displayBankName=" + this.displayBankName + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r55v1, types: [java.lang.Boolean] */
    public /* synthetic */ UpiMultiPspBankAccount(String str, String str2, String str3, String str4, Boolean bool, String str5, Boolean bool2, String str6, String str7, Map map, ArrayList arrayList, ArrayList arrayList2, String str8, String str9, String str10, String str11, Boolean bool3, String str12, String str13, String str14, UpiBankMetaData upiBankMetaData, String str15, ArrayList arrayList3, String str16, String str17, String str18, Boolean bool4, String str19, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        String str20;
        UpiBankMetaData upiBankMetaData2;
        String str21 = (i10 & 1) != 0 ? null : str;
        String str22 = (i10 & 2) != 0 ? null : str2;
        String str23 = (i10 & 4) != 0 ? null : str3;
        String str24 = (i10 & 8) != 0 ? null : str4;
        Boolean bool5 = (i10 & 16) != 0 ? null : bool;
        String str25 = (i10 & 32) != 0 ? null : str5;
        Boolean bool6 = (i10 & 64) != 0 ? null : bool2;
        String str26 = (i10 & 128) != 0 ? null : str6;
        String str27 = (i10 & 256) != 0 ? null : str7;
        Map map2 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? new HashMap() : map;
        ArrayList arrayList4 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? new ArrayList() : arrayList;
        ArrayList arrayList5 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? new ArrayList() : arrayList2;
        String str28 = (i10 & 4096) != 0 ? null : str8;
        String str29 = (i10 & 8192) != 0 ? null : str9;
        String str30 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str10;
        String str31 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str11;
        Boolean bool7 = (i10 & 65536) != 0 ? null : bool3;
        String str32 = (i10 & 131072) != 0 ? null : str12;
        String str33 = (i10 & 262144) != 0 ? null : str13;
        String str34 = (i10 & 524288) != 0 ? null : str14;
        if ((i10 & 1048576) != 0) {
            str20 = null;
            upiBankMetaData2 = new UpiBankMetaData(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        } else {
            str20 = null;
            upiBankMetaData2 = upiBankMetaData;
        }
        this(str21, str22, str23, str24, bool5, str25, bool6, str26, str27, map2, arrayList4, arrayList5, str28, str29, str30, str31, bool7, str32, str33, str34, upiBankMetaData2, (i10 & 2097152) != 0 ? str20 : str15, (i10 & 4194304) != 0 ? new ArrayList() : arrayList3, (i10 & 8388608) != 0 ? str20 : str16, (i10 & 16777216) != 0 ? str20 : str17, (i10 & 33554432) != 0 ? str20 : str18, (i10 & 67108864) != 0 ? str20 : bool4, (i10 & 134217728) != 0 ? str20 : str19);
    }

    public UpiMultiPspBankAccount(String str, String str2, String str3, String str4, Boolean bool, String str5, Boolean bool2, String str6, String str7, Map<String, UpiBankPspDetail> map, ArrayList<Object> arrayList, ArrayList<String> arrayList2, String str8, String str9, String str10, String str11, Boolean bool3, String str12, String str13, String str14, UpiBankMetaData upiBankMetaData, String str15, ArrayList<String> arrayList3, String str16, String str17, String str18, Boolean bool4, String str19) {
        this.bank = str;
        this.ifsc = str2;
        this.maskedAccountNumber = str3;
        this.displayAccountNumber = str4;
        this.setMpinViaDebit = bool;
        this.accountType = str5;
        this.isPrimary = bool2;
        this.prefferedVpa = str6;
        this.prefferedAccRefId = str7;
        this.pspWiseLinkedDetails = map;
        this.pspToLink = arrayList;
        this.tempAccRefId = arrayList2;
        this.name = str8;
        this.txnAllowed = str9;
        this.accPvdIfsc = str10;
        this.pgBankCode = str11;
        this.isUpiCreditLine = bool3;
        this.branchAddress = str12;
        this.warningMessage = str13;
        this.logoUrl = str14;
        this.upiBankMetaData = upiBankMetaData;
        this.aeba = str15;
        this.supportedRegMobFormats = arrayList3;
        this.cardType = str16;
        this.creditAccountReferenceNumber = str17;
        this.bin = str18;
        this.isPostpaidUser = bool4;
        this.displayBankName = str19;
    }
}
