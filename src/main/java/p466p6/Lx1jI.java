package p466p6;

import com.google.gson.annotations.SerializedName;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.paicommon.HicDZW;
import com.paytm.paicommon.Jg4Z0Io9;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import hby71.NwCF.cGjUweLtXwkulA;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.LNd998w;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\bz\b\u0086\b\u0018\u00002\u00020\u0001BË\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b,\u0010-B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b,\u0010.B-\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b,\u0010/JÔ\u0003\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010!\u001a\u00020 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010$\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010'\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b4\u00105J\u001a\u00107\u001a\u00020 2\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b7\u00108R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u00109\u001a\u0004\b:\u00103\"\u0004\b;\u0010<R$\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bO\u00109\u001a\u0004\bP\u00103\"\u0004\bQ\u0010<R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bR\u00109\u001a\u0004\bS\u00103\"\u0004\bT\u0010<R\"\u0010\u000b\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b[\u00109\u001a\u0004\b[\u00103\"\u0004\b\\\u0010<R$\u0010\r\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b]\u0010D\u001a\u0004\b^\u0010F\"\u0004\b_\u0010HR$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bS\u0010J\u001a\u0004\b`\u0010L\"\u0004\ba\u0010NR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bW\u00109\u001a\u0004\bO\u00103\"\u0004\bb\u0010<R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bP\u00109\u001a\u0004\bc\u00103\"\u0004\bd\u0010<R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\be\u00109\u001a\u0004\bI\u00103\"\u0004\bf\u0010<R$\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b:\u0010J\u001a\u0004\bg\u0010L\"\u0004\bh\u0010NR$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bK\u00109\u001a\u0004\bi\u00103\"\u0004\bj\u0010<R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bk\u00109\u001a\u0004\bl\u00103\"\u0004\bm\u0010<R$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bg\u00109\u001a\u0004\bn\u00103\"\u0004\bo\u0010<R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bp\u00109\u001a\u0004\bR\u00103\"\u0004\bq\u0010<R$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\br\u00109\u001a\u0004\br\u00103\"\u0004\bs\u0010<R$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b^\u00109\u001a\u0004\bp\u00103\"\u0004\bt\u0010<R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bn\u00109\u001a\u0004\bC\u00103\"\u0004\bu\u0010<R$\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bi\u00109\u001a\u0004\bk\u00103\"\u0004\bv\u0010<R$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bl\u00109\u001a\u0004\bU\u00103\"\u0004\bw\u0010<R$\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b?\u00109\u001a\u0004\b]\u00103\"\u0004\bx\u0010<R$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bE\u00109\u001a\u0004\by\u00103\"\u0004\bz\u0010<R$\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\by\u00109\u001a\u0004\b{\u00103\"\u0004\b|\u0010<R$\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b`\u0010D\u001a\u0004\b}\u0010F\"\u0004\b~\u0010HR&\u0010!\u001a\u00020 8\u0000@\u0000X\u0081\u000e¢\u0006\u0016\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0005\b\u007f\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R'\u0010\"\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010D\u001a\u0005\b\u0085\u0001\u0010F\"\u0005\b\u0086\u0001\u0010HR&\u0010#\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0004\bu\u00109\u001a\u0005\b\u0087\u0001\u00103\"\u0005\b\u0088\u0001\u0010<R)\u0010$\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0081\u000e¢\u0006\u0017\n\u0005\bf\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u0084\u0001\u0010\u008c\u0001R&\u0010%\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0004\bb\u0010D\u001a\u0005\b\u008d\u0001\u0010F\"\u0005\b\u008e\u0001\u0010HR&\u0010&\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0004\bq\u0010D\u001a\u0005\b\u008f\u0001\u0010F\"\u0005\b\u0090\u0001\u0010HR)\u0010'\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0081\u000e¢\u0006\u0017\n\u0005\bw\u0010\u0089\u0001\u001a\u0006\b\u0091\u0001\u0010\u008b\u0001\"\u0006\b\u0092\u0001\u0010\u008c\u0001R&\u0010(\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0004\b\\\u00109\u001a\u0005\b\u0093\u0001\u00103\"\u0005\b\u0094\u0001\u0010<R&\u0010)\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0004\bx\u00109\u001a\u0005\b\u0095\u0001\u00103\"\u0005\b\u0096\u0001\u0010<R&\u0010*\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0004\bT\u00109\u001a\u0005\b\u0097\u0001\u00103\"\u0005\b\u0098\u0001\u0010<R%\u0010+\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0013\n\u0004\bY\u00109\u001a\u0004\be\u00103\"\u0005\b\u0099\u0001\u0010<¨\u0006\u009a\u0001"}, d2 = {"Lp6/Lx1jI;", "", "", "eventType", "payload", "", "priority", "", "id", "deviceId", SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, "deviceDateTime", "clientId", "messageVersion", "uploadTime", "appVersion", "releaseVersion", "appLanguage", "lastAppOpenDate", "osType", "osVersion", "model", "brand", "longitude", "latitude", "advertisementId", ContactsConstant.IP, "carrier", "connectionType", "sdkVersion", "uploadID", "standByBucket", "", "is_encrypted", "encryption_version", "launchSource", "access_a11y", "device_class", "gpu_class", "locAllow", "osTheme", "funnel_start", "userStageClassifier", "deviceSpecs", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Integer;)V", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Integer;Z)V", "eszJ2B0a", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lp6/Lx1jI;", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "uYRSwDm", "setEventType", "(Ljava/lang/String;)V", "aXYSYCVY", "Ljava/lang/Object;", "c1pvtY", "()Ljava/lang/Object;", "dhljW", "(Ljava/lang/Object;)V", "eLbhX59K", "Ljava/lang/Integer;", "eImdmIyv", "()Ljava/lang/Integer;", "setPriority", "(Ljava/lang/Integer;)V", "zDWsfFRp", "Ljava/lang/Long;", "yxejkub", "()Ljava/lang/Long;", "m7KrVcu", "(Ljava/lang/Long;)V", "ivfTYNl", "q1ORKN", "sgXstV", "osx7Pl0E", "zPJpxWz", "f4bPf", "dUI84", "J", "qLLw0g", "()J", "myMyVU", "(J)V", "oZ7qYn", "ceTXybVl", "rjljd6i", "oyaOvpOs", "kOOHmYh", "eTQUrp", "oFBLnx7", "fk0tr", "getReleaseVersion$paicommon_paytmRelease", "pXVfQS", "uTIfLNK0", "gA0EO", "rJCQt16", "hOK23P5", "bsO5Vo", "oqgjooY", "mTWLV", "sMxPLer", "htsFy", "n84TFkA9", "wZvYQ", "jAM6dcNA", "z3luKc", "rtsRj", "jNLC3lHE", "yiLiUsMh", "jdF33N", "rrOpSI", "egsKh", "d3penA", "mK94T", "baBvqf", "getUploadID$paicommon_paytmRelease", "zlPyDfl", "getStandByBucket$paicommon_paytmRelease", "setStandByBucket$paicommon_paytmRelease", "nyeBEo", "Z", "()Z", "set_encrypted$paicommon_paytmRelease", "(Z)V", "wtGiK9b", "getEncryption_version$paicommon_paytmRelease", "setEncryption_version$paicommon_paytmRelease", "getLaunchSource$paicommon_paytmRelease", "gOqrBax", "Ljava/lang/Boolean;", "getAccess_a11y$paicommon_paytmRelease", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "getDevice_class$paicommon_paytmRelease", "aNB31q", "getGpu_class$paicommon_paytmRelease", "sVizei", "getLocAllow$paicommon_paytmRelease", "bzHsCEa", "getOsTheme$paicommon_paytmRelease", "akPTh9t", "getFunnel_start$paicommon_paytmRelease", "fIz14cTt", "getUserStageClassifier$paicommon_paytmRelease", "gbFHS2", "ydGaB1bU", "paicommon_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Lx1jI {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    @SerializedName("payload")
    private Object payload;

    /* JADX INFO: renamed from: bsO5Vo, reason: from kotlin metadata */
    @SerializedName(ContactsConstant.IP)
    private String ip;

    /* JADX INFO: renamed from: c1pvtY, reason: from kotlin metadata */
    @SerializedName("connectionType")
    private String connectionType;

    /* JADX INFO: renamed from: ceTXybVl, reason: from kotlin metadata */
    @SerializedName("os_theme")
    private String osTheme;

    /* JADX INFO: renamed from: d3penA, reason: from kotlin metadata */
    @SerializedName("fs")
    private String funnel_start;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    @SerializedName("deviceDateTime")
    private long deviceDateTime;

    /* JADX INFO: renamed from: eImdmIyv, reason: from kotlin metadata */
    @SerializedName("sdkVersion")
    private String sdkVersion;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    @SerializedName("priority")
    private Integer priority;

    /* JADX INFO: renamed from: eTQUrp, reason: from kotlin metadata */
    @SerializedName("standByBucket")
    private Integer standByBucket;

    /* JADX INFO: renamed from: egsKh, reason: from kotlin metadata */
    @SerializedName("locAllow")
    private Boolean locAllow;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    @SerializedName("eventType")
    private String eventType;

    /* JADX INFO: renamed from: f4bPf, reason: from kotlin metadata */
    @SerializedName("user_stage_classifier")
    private String userStageClassifier;

    /* JADX INFO: renamed from: fk0tr, reason: from kotlin metadata */
    @SerializedName("device_class")
    private Integer device_class;

    /* JADX INFO: renamed from: gA0EO, reason: from kotlin metadata */
    @SerializedName("access_a11y")
    private Boolean access_a11y;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    @SerializedName("deviceId")
    private String deviceId;

    /* JADX INFO: renamed from: jAM6dcNA, reason: from kotlin metadata */
    @SerializedName("brand")
    private String brand;

    /* JADX INFO: renamed from: jdF33N, reason: from kotlin metadata */
    @SerializedName("launch_source")
    private String launchSource;

    /* JADX INFO: renamed from: mK94T, reason: from kotlin metadata */
    @SerializedName("uploadID")
    private String uploadID;

    /* JADX INFO: renamed from: mTWLV, reason: from kotlin metadata */
    @SerializedName("osVersion")
    private String osVersion;

    /* JADX INFO: renamed from: myMyVU, reason: from kotlin metadata */
    @SerializedName("devSpecs")
    private String deviceSpecs;

    /* JADX INFO: renamed from: n84TFkA9, reason: from kotlin metadata */
    @SerializedName("advertisementId")
    private String advertisementId;

    /* JADX INFO: renamed from: nyeBEo, reason: from kotlin metadata */
    @SerializedName("is_encrypted")
    private boolean is_encrypted;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    @SerializedName("clientId")
    private String clientId;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    @SerializedName(SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID)
    private String customerId;

    /* JADX INFO: renamed from: oyaOvpOs, reason: from kotlin metadata */
    @SerializedName("latitude")
    private String latitude;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata */
    @SerializedName("releaseVersion")
    private String releaseVersion;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata */
    @SerializedName("appVersion")
    private String appVersion;

    /* JADX INFO: renamed from: rJCQt16, reason: from kotlin metadata */
    @SerializedName("model")
    private String model;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    @SerializedName("messageVersion")
    private Integer messageVersion;

    /* JADX INFO: renamed from: rtsRj, reason: from kotlin metadata */
    @SerializedName("longitude")
    private String longitude;

    /* JADX INFO: renamed from: sMxPLer, reason: from kotlin metadata */
    @SerializedName("carrier")
    private String carrier;

    /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata */
    @SerializedName("appLanguage")
    private String appLanguage;

    /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata */
    @SerializedName("lastAppOpenDate")
    private Long lastAppOpenDate;

    /* JADX INFO: renamed from: wtGiK9b, reason: from kotlin metadata */
    @SerializedName("encryption_version")
    private Integer encryption_version;

    /* JADX INFO: renamed from: yxejkub, reason: from kotlin metadata */
    @SerializedName("osType")
    private String osType;

    /* JADX INFO: renamed from: z3luKc, reason: from kotlin metadata */
    @SerializedName("gpu_class")
    private Integer gpu_class;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    @SerializedName("id")
    private Long id;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    @SerializedName("uploadTime")
    private Long uploadTime;

    public Lx1jI() {
        this(null, null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, -1, 63, null);
    }

    public static /* synthetic */ Lx1jI aXYSYCVY(Lx1jI lx1jI, String str, Object obj, Integer num, Long l10, String str2, String str3, long j10, String str4, Integer num2, Long l11, String str5, String str6, String str7, Long l12, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, Integer num3, boolean z10, Integer num4, String str20, Boolean bool, Integer num5, Integer num6, Boolean bool2, String str21, String str22, String str23, String str24, int i10, int i11, Object obj2) {
        String str25;
        String str26;
        String str27 = (i10 & 1) != 0 ? lx1jI.eventType : str;
        Object obj3 = (i10 & 2) != 0 ? lx1jI.payload : obj;
        Integer num7 = (i10 & 4) != 0 ? lx1jI.priority : num;
        Long l13 = (i10 & 8) != 0 ? lx1jI.id : l10;
        String str28 = (i10 & 16) != 0 ? lx1jI.deviceId : str2;
        String str29 = (i10 & 32) != 0 ? lx1jI.customerId : str3;
        long j11 = (i10 & 64) != 0 ? lx1jI.deviceDateTime : j10;
        String str30 = (i10 & 128) != 0 ? lx1jI.clientId : str4;
        Integer num8 = (i10 & 256) != 0 ? lx1jI.messageVersion : num2;
        Long l14 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? lx1jI.uploadTime : l11;
        String str31 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? lx1jI.appVersion : str5;
        String str32 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? lx1jI.releaseVersion : str6;
        String str33 = (i10 & 4096) != 0 ? lx1jI.appLanguage : str7;
        String str34 = str27;
        Long l15 = (i10 & 8192) != 0 ? lx1jI.lastAppOpenDate : l12;
        String str35 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? lx1jI.osType : str8;
        String str36 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? lx1jI.osVersion : str9;
        String str37 = (i10 & 65536) != 0 ? lx1jI.model : str10;
        String str38 = (i10 & 131072) != 0 ? lx1jI.brand : str11;
        String str39 = (i10 & 262144) != 0 ? lx1jI.longitude : str12;
        String str40 = (i10 & 524288) != 0 ? lx1jI.latitude : str13;
        String str41 = (i10 & 1048576) != 0 ? lx1jI.advertisementId : str14;
        String str42 = (i10 & 2097152) != 0 ? lx1jI.ip : str15;
        String str43 = (i10 & 4194304) != 0 ? lx1jI.carrier : str16;
        String str44 = (i10 & 8388608) != 0 ? lx1jI.connectionType : str17;
        String str45 = (i10 & 16777216) != 0 ? lx1jI.sdkVersion : str18;
        String str46 = (i10 & 33554432) != 0 ? lx1jI.uploadID : str19;
        Integer num9 = (i10 & 67108864) != 0 ? lx1jI.standByBucket : num3;
        boolean z11 = (i10 & 134217728) != 0 ? lx1jI.is_encrypted : z10;
        Integer num10 = (i10 & 268435456) != 0 ? lx1jI.encryption_version : num4;
        String str47 = (i10 & 536870912) != 0 ? lx1jI.launchSource : str20;
        Boolean bool3 = (i10 & 1073741824) != 0 ? lx1jI.access_a11y : bool;
        Integer num11 = (i10 & Integer.MIN_VALUE) != 0 ? lx1jI.device_class : num5;
        Integer num12 = (i11 & 1) != 0 ? lx1jI.gpu_class : num6;
        Boolean bool4 = (i11 & 2) != 0 ? lx1jI.locAllow : bool2;
        String str48 = (i11 & 4) != 0 ? lx1jI.osTheme : str21;
        String str49 = (i11 & 8) != 0 ? lx1jI.funnel_start : str22;
        String str50 = (i11 & 16) != 0 ? lx1jI.userStageClassifier : str23;
        if ((i11 & 32) != 0) {
            str26 = str50;
            str25 = lx1jI.deviceSpecs;
        } else {
            str25 = str24;
            str26 = str50;
        }
        return lx1jI.eszJ2B0a(str34, obj3, num7, l13, str28, str29, j11, str30, num8, l14, str31, str32, str33, l15, str35, str36, str37, str38, str39, str40, str41, str42, str43, str44, str45, str46, num9, z11, num10, str47, bool3, num11, num12, bool4, str48, str49, str26, str25);
    }

    public final void aNB31q(Integer num) {
        this.device_class = num;
    }

    public final void akPTh9t(String str) {
        this.osTheme = str;
    }

    public final void baBvqf(String str) {
        this.sdkVersion = str;
    }

    /* JADX INFO: renamed from: bsO5Vo, reason: from getter */
    public final String getOsType() {
        return this.osType;
    }

    public final void bzHsCEa(Boolean bool) {
        this.locAllow = bool;
    }

    /* JADX INFO: renamed from: c1pvtY, reason: from getter */
    public final Object getPayload() {
        return this.payload;
    }

    public final void ceTXybVl(String str) {
        this.clientId = str;
    }

    public final void d3penA(String str) {
        this.connectionType = str;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getCarrier() {
        return this.carrier;
    }

    public final void dhljW(Object obj) {
        this.payload = obj;
    }

    /* JADX INFO: renamed from: eImdmIyv, reason: from getter */
    public final Integer getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getAdvertisementId() {
        return this.advertisementId;
    }

    /* JADX INFO: renamed from: eTQUrp, reason: from getter */
    public final Long getUploadTime() {
        return this.uploadTime;
    }

    public final void egsKh(String str) {
        this.carrier = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) other;
        return Intrinsics.areEqual(this.eventType, lx1jI.eventType) && Intrinsics.areEqual(this.payload, lx1jI.payload) && Intrinsics.areEqual(this.priority, lx1jI.priority) && Intrinsics.areEqual(this.id, lx1jI.id) && Intrinsics.areEqual(this.deviceId, lx1jI.deviceId) && Intrinsics.areEqual(this.customerId, lx1jI.customerId) && this.deviceDateTime == lx1jI.deviceDateTime && Intrinsics.areEqual(this.clientId, lx1jI.clientId) && Intrinsics.areEqual(this.messageVersion, lx1jI.messageVersion) && Intrinsics.areEqual(this.uploadTime, lx1jI.uploadTime) && Intrinsics.areEqual(this.appVersion, lx1jI.appVersion) && Intrinsics.areEqual(this.releaseVersion, lx1jI.releaseVersion) && Intrinsics.areEqual(this.appLanguage, lx1jI.appLanguage) && Intrinsics.areEqual(this.lastAppOpenDate, lx1jI.lastAppOpenDate) && Intrinsics.areEqual(this.osType, lx1jI.osType) && Intrinsics.areEqual(this.osVersion, lx1jI.osVersion) && Intrinsics.areEqual(this.model, lx1jI.model) && Intrinsics.areEqual(this.brand, lx1jI.brand) && Intrinsics.areEqual(this.longitude, lx1jI.longitude) && Intrinsics.areEqual(this.latitude, lx1jI.latitude) && Intrinsics.areEqual(this.advertisementId, lx1jI.advertisementId) && Intrinsics.areEqual(this.ip, lx1jI.ip) && Intrinsics.areEqual(this.carrier, lx1jI.carrier) && Intrinsics.areEqual(this.connectionType, lx1jI.connectionType) && Intrinsics.areEqual(this.sdkVersion, lx1jI.sdkVersion) && Intrinsics.areEqual(this.uploadID, lx1jI.uploadID) && Intrinsics.areEqual(this.standByBucket, lx1jI.standByBucket) && this.is_encrypted == lx1jI.is_encrypted && Intrinsics.areEqual(this.encryption_version, lx1jI.encryption_version) && Intrinsics.areEqual(this.launchSource, lx1jI.launchSource) && Intrinsics.areEqual(this.access_a11y, lx1jI.access_a11y) && Intrinsics.areEqual(this.device_class, lx1jI.device_class) && Intrinsics.areEqual(this.gpu_class, lx1jI.gpu_class) && Intrinsics.areEqual(this.locAllow, lx1jI.locAllow) && Intrinsics.areEqual(this.osTheme, lx1jI.osTheme) && Intrinsics.areEqual(this.funnel_start, lx1jI.funnel_start) && Intrinsics.areEqual(this.userStageClassifier, lx1jI.userStageClassifier) && Intrinsics.areEqual(this.deviceSpecs, lx1jI.deviceSpecs);
    }

    public final Lx1jI eszJ2B0a(String eventType, Object payload, Integer priority, Long id2, String deviceId, String customerId, long deviceDateTime, String clientId, Integer messageVersion, Long uploadTime, String appVersion, String releaseVersion, String appLanguage, Long lastAppOpenDate, String osType, String osVersion, String model, String brand, String longitude, String latitude, String advertisementId, String ip2, String carrier, String connectionType, String sdkVersion, String uploadID, Integer standByBucket, boolean is_encrypted, Integer encryption_version, String launchSource, Boolean access_a11y, Integer device_class, Integer gpu_class, Boolean locAllow, String osTheme, String funnel_start, String userStageClassifier, String deviceSpecs) {
        return new Lx1jI(eventType, payload, priority, id2, deviceId, customerId, deviceDateTime, clientId, messageVersion, uploadTime, appVersion, releaseVersion, appLanguage, lastAppOpenDate, osType, osVersion, model, brand, longitude, latitude, advertisementId, ip2, carrier, connectionType, sdkVersion, uploadID, standByBucket, is_encrypted, encryption_version, launchSource, access_a11y, device_class, gpu_class, locAllow, osTheme, funnel_start, userStageClassifier, deviceSpecs);
    }

    public final void f4bPf(String str) {
        this.customerId = str;
    }

    public final void fIz14cTt(String str) {
        this.funnel_start = str;
    }

    public final void fk0tr(String str) {
        this.appVersion = str;
    }

    public final void gA0EO(String str) {
        this.appLanguage = str;
    }

    public final void gOqrBax(String str) {
        this.launchSource = str;
    }

    public final void gbFHS2(String str) {
        this.userStageClassifier = str;
    }

    public final void hOK23P5(Long l10) {
        this.lastAppOpenDate = l10;
    }

    public int hashCode() {
        String str = this.eventType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Object obj = this.payload;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Integer num = this.priority;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l10 = this.id;
        int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str2 = this.deviceId;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.customerId;
        int iHashCode6 = (((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + Long.hashCode(this.deviceDateTime)) * 31;
        String str4 = this.clientId;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.messageVersion;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l11 = this.uploadTime;
        int iHashCode9 = (iHashCode8 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str5 = this.appVersion;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.releaseVersion;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.appLanguage;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Long l12 = this.lastAppOpenDate;
        int iHashCode13 = (iHashCode12 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str8 = this.osType;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.osVersion;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.model;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.brand;
        int iHashCode17 = (iHashCode16 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.longitude;
        int iHashCode18 = (iHashCode17 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.latitude;
        int iHashCode19 = (iHashCode18 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.advertisementId;
        int iHashCode20 = (iHashCode19 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.ip;
        int iHashCode21 = (iHashCode20 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.carrier;
        int iHashCode22 = (iHashCode21 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.connectionType;
        int iHashCode23 = (iHashCode22 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.sdkVersion;
        int iHashCode24 = (iHashCode23 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.uploadID;
        int iHashCode25 = (iHashCode24 + (str19 == null ? 0 : str19.hashCode())) * 31;
        Integer num3 = this.standByBucket;
        int iHashCode26 = (((iHashCode25 + (num3 == null ? 0 : num3.hashCode())) * 31) + Boolean.hashCode(this.is_encrypted)) * 31;
        Integer num4 = this.encryption_version;
        int iHashCode27 = (iHashCode26 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str20 = this.launchSource;
        int iHashCode28 = (iHashCode27 + (str20 == null ? 0 : str20.hashCode())) * 31;
        Boolean bool = this.access_a11y;
        int iHashCode29 = (iHashCode28 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num5 = this.device_class;
        int iHashCode30 = (iHashCode29 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.gpu_class;
        int iHashCode31 = (iHashCode30 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Boolean bool2 = this.locAllow;
        int iHashCode32 = (iHashCode31 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str21 = this.osTheme;
        int iHashCode33 = (iHashCode32 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.funnel_start;
        int iHashCode34 = (iHashCode33 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.userStageClassifier;
        int iHashCode35 = (iHashCode34 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.deviceSpecs;
        return iHashCode35 + (str24 != null ? str24.hashCode() : 0);
    }

    public final void htsFy(String str) {
        this.osVersion = str;
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: jAM6dcNA, reason: from getter */
    public final String getLatitude() {
        return this.latitude;
    }

    public final void jNLC3lHE(String str) {
        this.longitude = str;
    }

    public final void jdF33N(String str) {
        this.advertisementId = str;
    }

    public final void kOOHmYh(Integer num) {
        this.messageVersion = num;
    }

    public final void m7KrVcu(Long l10) {
        this.id = l10;
    }

    /* JADX INFO: renamed from: mK94T, reason: from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final String getIp() {
        return this.ip;
    }

    public final void myMyVU(long j10) {
        this.deviceDateTime = j10;
    }

    /* JADX INFO: renamed from: n84TFkA9, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: nyeBEo, reason: from getter */
    public final boolean getIs_encrypted() {
        return this.is_encrypted;
    }

    public final void oFBLnx7(Long l10) {
        this.uploadTime = l10;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    public final void oqgjooY(String str) {
        this.osType = str;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: oyaOvpOs, reason: from getter */
    public final Integer getMessageVersion() {
        return this.messageVersion;
    }

    public final void pXVfQS(String str) {
        this.releaseVersion = str;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final long getDeviceDateTime() {
        return this.deviceDateTime;
    }

    /* JADX INFO: renamed from: rJCQt16, reason: from getter */
    public final Long getLastAppOpenDate() {
        return this.lastAppOpenDate;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getConnectionType() {
        return this.connectionType;
    }

    public final void rrOpSI(String str) {
        this.ip = str;
    }

    /* JADX INFO: renamed from: rtsRj, reason: from getter */
    public final String getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: sMxPLer, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    public final void sVizei(Integer num) {
        this.gpu_class = num;
    }

    public final void sgXstV(String str) {
        this.deviceId = str;
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final String getDeviceSpecs() {
        return this.deviceSpecs;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    public final void wZvYQ(String str) {
        this.model = str;
    }

    public final void wtGiK9b(Boolean bool) {
        this.access_a11y = bool;
    }

    public final void ydGaB1bU(String str) {
        this.deviceSpecs = str;
    }

    public final void yiLiUsMh(String str) {
        this.latitude = str;
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    public final void z3luKc(String str) {
        this.brand = str;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getAppLanguage() {
        return this.appLanguage;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getCustomerId() {
        return this.customerId;
    }

    public final void zlPyDfl(String str) {
        this.uploadID = str;
    }

    public Lx1jI(String str, Object obj, Integer num, Long l10, String str2, String str3, long j10, String str4, Integer num2, Long l11, String str5, String str6, String str7, Long l12, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, Integer num3, boolean z10, Integer num4, String str20, Boolean bool, Integer num5, Integer num6, Boolean bool2, String str21, String str22, String str23, String str24) {
        this.eventType = str;
        this.payload = obj;
        this.priority = num;
        this.id = l10;
        this.deviceId = str2;
        this.customerId = str3;
        this.deviceDateTime = j10;
        this.clientId = str4;
        this.messageVersion = num2;
        this.uploadTime = l11;
        this.appVersion = str5;
        this.releaseVersion = str6;
        this.appLanguage = str7;
        this.lastAppOpenDate = l12;
        this.osType = str8;
        this.osVersion = str9;
        this.model = str10;
        this.brand = str11;
        this.longitude = str12;
        this.latitude = str13;
        this.advertisementId = str14;
        this.ip = str15;
        this.carrier = str16;
        this.connectionType = str17;
        this.sdkVersion = str18;
        this.uploadID = str19;
        this.standByBucket = num3;
        this.is_encrypted = z10;
        this.encryption_version = num4;
        this.launchSource = str20;
        this.access_a11y = bool;
        this.device_class = num5;
        this.gpu_class = num6;
        this.locAllow = bool2;
        this.osTheme = str21;
        this.funnel_start = str22;
        this.userStageClassifier = str23;
        this.deviceSpecs = str24;
    }

    public String toString() {
        return "SignalEvent(eventType=" + this.eventType + ", payload=" + this.payload + ", priority=" + this.priority + ", id=" + this.id + ", deviceId=" + this.deviceId + ", customerId=" + this.customerId + ", deviceDateTime=" + this.deviceDateTime + ", clientId=" + this.clientId + ", messageVersion=" + this.messageVersion + ", uploadTime=" + this.uploadTime + ", appVersion=" + this.appVersion + ", releaseVersion=" + this.releaseVersion + ", appLanguage=" + this.appLanguage + ", lastAppOpenDate=" + this.lastAppOpenDate + ", osType=" + this.osType + cGjUweLtXwkulA.dZtSeN + this.osVersion + ", model=" + this.model + ", brand=" + this.brand + ", longitude=" + this.longitude + ", latitude=" + this.latitude + ", advertisementId=" + this.advertisementId + ", ip=" + this.ip + ", carrier=" + this.carrier + ", connectionType=" + this.connectionType + ", sdkVersion=" + this.sdkVersion + ", uploadID=" + this.uploadID + ", standByBucket=" + this.standByBucket + ", is_encrypted=" + this.is_encrypted + ", encryption_version=" + this.encryption_version + ", launchSource=" + this.launchSource + ", access_a11y=" + this.access_a11y + ", device_class=" + this.device_class + ", gpu_class=" + this.gpu_class + ", locAllow=" + this.locAllow + ", osTheme=" + this.osTheme + ", funnel_start=" + this.funnel_start + ", userStageClassifier=" + this.userStageClassifier + ", deviceSpecs=" + this.deviceSpecs + ")";
    }

    public /* synthetic */ Lx1jI(String str, Object obj, Integer num, Long l10, String str2, String str3, long j10, String str4, Integer num2, Long l11, String str5, String str6, String str7, Long l12, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, Integer num3, boolean z10, Integer num4, String str20, Boolean bool, Integer num5, Integer num6, Boolean bool2, String str21, String str22, String str23, String str24, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? 0 : num, (i10 & 8) != 0 ? null : l10, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? Jg4Z0Io9.eszJ2B0a.eszJ2B0a() : j10, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? 0 : num2, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 0L : l11, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str5, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str6, (i10 & 4096) != 0 ? null : str7, (i10 & 8192) != 0 ? 0L : l12, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str8, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str9, (i10 & 65536) != 0 ? null : str10, (i10 & 131072) != 0 ? null : str11, (i10 & 262144) != 0 ? null : str12, (i10 & 524288) != 0 ? null : str13, (i10 & 1048576) != 0 ? null : str14, (i10 & 2097152) != 0 ? null : str15, (i10 & 4194304) != 0 ? null : str16, (i10 & 8388608) != 0 ? null : str17, (i10 & 16777216) != 0 ? null : str18, (i10 & 33554432) != 0 ? null : str19, (i10 & 67108864) != 0 ? null : num3, (i10 & 134217728) != 0 ? false : z10, (i10 & 268435456) != 0 ? null : num4, (i10 & 536870912) != 0 ? null : str20, (i10 & 1073741824) != 0 ? null : bool, (i10 & Integer.MIN_VALUE) != 0 ? 0 : num5, (i11 & 1) != 0 ? 0 : num6, (i11 & 2) != 0 ? Boolean.FALSE : bool2, (i11 & 4) != 0 ? null : str21, (i11 & 8) != 0 ? null : str22, (i11 & 16) != 0 ? null : str23, (i11 & 32) != 0 ? null : str24);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Lx1jI(String eventType, Object payload, Integer num) {
        this(null, null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, -1, 63, null);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.eventType = eventType;
        this.payload = payload;
        this.priority = num;
        this.standByBucket = Integer.valueOf(LNd998w.sVizei(HicDZW.bsO5Vo.jAM6dcNA()));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Lx1jI(String eventType, Object payload, Integer num, boolean z10) {
        this(null, null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, -1, 63, null);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.eventType = eventType;
        this.payload = payload;
        this.priority = num;
        this.is_encrypted = z10;
        this.standByBucket = Integer.valueOf(LNd998w.sVizei(HicDZW.bsO5Vo.jAM6dcNA()));
    }
}
