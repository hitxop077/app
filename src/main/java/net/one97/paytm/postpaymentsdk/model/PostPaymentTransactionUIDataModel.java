package net.one97.paytm.postpaymentsdk.model;

import Jk.lHPv.dmEsJK;
import Jq.nWf.npHpAFFKC;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.postpaymentsdk.model.p002enum.PPSTransactionType;
import net.one97.paytm.postpaymentsdk.model.p002enum.PPSTxnChannel;
import net.one97.paytm.postpaymentsdk.model.p002enum.PaymentInstrumentTypes;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSourceVertical;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000«\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0003\b \u0001\b\u0087\b\u0018\u00002\u00020\u0001B\u00ad\u0006\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0017\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u001a\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\u001c\b\u0002\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001e\u0012\u001c\b\u0002\u0010!\u001a\u0016\u0012\u0004\u0012\u00020 \u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020 \u0018\u0001`\u001e\u0012\u001c\b\u0002\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u001e\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010(\u001a\u00020\u0012\u0012,\b\u0002\u0010+\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010)j\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\b\b\u0002\u0010.\u001a\u00020\u0012\u0012\b\b\u0002\u00100\u001a\u00020/\u0012\b\b\u0002\u00101\u001a\u00020\u0012\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u00109\u001a\u00020\u0012\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010<\u001a\u00020\u0012\u0012\b\b\u0002\u0010=\u001a\u00020\u0012\u0012\b\b\u0002\u0010>\u001a\u00020\u0012\u0012\b\b\u0002\u0010@\u001a\u00020?\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u0004\u0012(\b\u0002\u0010D\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010)j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`*\u0012\u0018\b\u0002\u0010G\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010F\u0018\u00010E\u0012\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010M\u001a\u00020\u0012\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010N\u0012\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010P\u0012\u0018\b\u0002\u0010R\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010F\u0018\u00010E¢\u0006\u0004\bS\u0010TJ\u001d\u0010Y\u001a\u00020X2\u0006\u0010V\u001a\u00020U2\u0006\u0010W\u001a\u00020\t¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u00020\t¢\u0006\u0004\b[\u0010\\J\u0010\u0010]\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b]\u0010^J\u0012\u0010_\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b_\u0010`J\u0012\u0010a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\ba\u0010`J\u0010\u0010b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bb\u0010`J\u0012\u0010c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bc\u0010`J\u0012\u0010d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bd\u0010eJ\u0012\u0010f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bf\u0010`J\u0012\u0010g\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bg\u0010`J\u0012\u0010h\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bh\u0010eJ\u0010\u0010i\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bi\u0010`J\u0012\u0010j\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bj\u0010`J\u0012\u0010k\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bk\u0010`J\u0010\u0010l\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bl\u0010`J\u0010\u0010m\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\bm\u0010nJ\u0010\u0010o\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\bo\u0010pJ\u0012\u0010q\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bq\u0010`J\u0010\u0010r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\br\u0010`J\u0012\u0010s\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bs\u0010`J\u0012\u0010t\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bt\u0010`J\u0010\u0010u\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\bu\u0010nJ\u0012\u0010v\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bv\u0010`J$\u0010w\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001eHÆ\u0003¢\u0006\u0004\bw\u0010xJ$\u0010y\u001a\u0016\u0012\u0004\u0012\u00020 \u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020 \u0018\u0001`\u001eHÆ\u0003¢\u0006\u0004\by\u0010xJ$\u0010z\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u001eHÆ\u0003¢\u0006\u0004\bz\u0010xJ\u0012\u0010{\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b{\u0010|J\u0012\u0010}\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b}\u0010`J\u0012\u0010~\u001a\u0004\u0018\u00010%HÆ\u0003¢\u0006\u0004\b~\u0010\u007fJ\u0014\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b\u0080\u0001\u0010`J\u0012\u0010\u0081\u0001\u001a\u00020\u0012HÆ\u0003¢\u0006\u0005\b\u0081\u0001\u0010nJ7\u0010\u0082\u0001\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010)j\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`*HÆ\u0003¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0015\u0010\u0084\u0001\u001a\u0004\u0018\u00010,HÆ\u0003¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0012\u0010\u0086\u0001\u001a\u00020\u0012HÆ\u0003¢\u0006\u0005\b\u0086\u0001\u0010nJ\u0013\u0010\u0087\u0001\u001a\u00020/HÆ\u0003¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0012\u0010\u0089\u0001\u001a\u00020\u0012HÆ\u0003¢\u0006\u0005\b\u0089\u0001\u0010nJ\u0015\u0010\u008a\u0001\u001a\u0004\u0018\u000102HÆ\u0003¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0015\u0010\u008c\u0001\u001a\u0004\u0018\u000104HÆ\u0003¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0015\u0010\u008e\u0001\u001a\u0004\u0018\u000106HÆ\u0003¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0014\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b\u0090\u0001\u0010`J\u0012\u0010\u0091\u0001\u001a\u00020\u0012HÆ\u0003¢\u0006\u0005\b\u0091\u0001\u0010nJ\u0014\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b\u0092\u0001\u0010`J\u0014\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b\u0093\u0001\u0010`J\u0012\u0010\u0094\u0001\u001a\u00020\u0012HÆ\u0003¢\u0006\u0005\b\u0094\u0001\u0010nJ\u0012\u0010\u0095\u0001\u001a\u00020\u0012HÆ\u0003¢\u0006\u0005\b\u0095\u0001\u0010nJ\u0012\u0010\u0096\u0001\u001a\u00020\u0012HÆ\u0003¢\u0006\u0005\b\u0096\u0001\u0010nJ\u0013\u0010\u0097\u0001\u001a\u00020?HÆ\u0003¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0014\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b\u0099\u0001\u0010`J\u0014\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b\u009a\u0001\u0010`J\u0014\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b\u009b\u0001\u0010`J3\u0010\u009c\u0001\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010)j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`*HÆ\u0003¢\u0006\u0006\b\u009c\u0001\u0010\u0083\u0001J#\u0010\u009d\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010F\u0018\u00010EHÆ\u0003¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0014\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b\u009f\u0001\u0010`J\u0014\u0010 \u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b \u0001\u0010`J\u0014\u0010¡\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0005\b¡\u0001\u0010eJ\u0014\u0010¢\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b¢\u0001\u0010`J\u0014\u0010£\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0005\b£\u0001\u0010`J\u0012\u0010¤\u0001\u001a\u00020\u0012HÆ\u0003¢\u0006\u0005\b¤\u0001\u0010nJ\u0015\u0010¥\u0001\u001a\u0004\u0018\u00010NHÆ\u0003¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0015\u0010§\u0001\u001a\u0004\u0018\u00010PHÆ\u0003¢\u0006\u0006\b§\u0001\u0010¨\u0001J#\u0010©\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010F\u0018\u00010EHÆ\u0003¢\u0006\u0006\b©\u0001\u0010\u009e\u0001JÅ\u0006\u0010ª\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00122\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u001c\b\u0002\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001e2\u001c\b\u0002\u0010!\u001a\u0016\u0012\u0004\u0012\u00020 \u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020 \u0018\u0001`\u001e2\u001c\b\u0002\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u001e2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010(\u001a\u00020\u00122,\b\u0002\u0010+\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010)j\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`*2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010.\u001a\u00020\u00122\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020\u00122\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00105\u001a\u0004\u0018\u0001042\n\b\u0002\u00107\u001a\u0004\u0018\u0001062\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u00109\u001a\u00020\u00122\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010<\u001a\u00020\u00122\b\b\u0002\u0010=\u001a\u00020\u00122\b\b\u0002\u0010>\u001a\u00020\u00122\b\b\u0002\u0010@\u001a\u00020?2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u00042(\b\u0002\u0010D\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010)j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`*2\u0018\b\u0002\u0010G\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010F\u0018\u00010E2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010M\u001a\u00020\u00122\n\b\u0002\u0010O\u001a\u0004\u0018\u00010N2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010P2\u0018\b\u0002\u0010R\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010F\u0018\u00010EHÆ\u0001¢\u0006\u0006\bª\u0001\u0010«\u0001J\u0012\u0010¬\u0001\u001a\u00020\u0004HÖ\u0001¢\u0006\u0005\b¬\u0001\u0010`J\u0012\u0010\u00ad\u0001\u001a\u00020\tHÖ\u0001¢\u0006\u0005\b\u00ad\u0001\u0010\\J\u001e\u0010¯\u0001\u001a\u00020\u00122\t\u0010®\u0001\u001a\u0004\u0018\u00010FHÖ\u0003¢\u0006\u0006\b¯\u0001\u0010°\u0001R\u0019\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0003\u0010±\u0001\u001a\u0005\b²\u0001\u0010^R\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b\u0005\u0010³\u0001\u001a\u0005\b´\u0001\u0010`R\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b\u0006\u0010³\u0001\u001a\u0005\bµ\u0001\u0010`R\u0019\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0007\u0010³\u0001\u001a\u0005\b¶\u0001\u0010`R\u001b\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b\b\u0010³\u0001\u001a\u0005\b·\u0001\u0010`R\u001b\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\u000e\n\u0005\b\n\u0010¸\u0001\u001a\u0005\b¹\u0001\u0010eR\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b\u000b\u0010³\u0001\u001a\u0005\bº\u0001\u0010`R\u001b\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b\f\u0010³\u0001\u001a\u0005\b»\u0001\u0010`R\u001b\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\u000e\n\u0005\b\r\u0010¸\u0001\u001a\u0005\b¼\u0001\u0010eR\u0019\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u000e\u0010³\u0001\u001a\u0005\b½\u0001\u0010`R\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b\u000f\u0010³\u0001\u001a\u0005\b¾\u0001\u0010`R\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b\u0010\u0010³\u0001\u001a\u0005\b¿\u0001\u0010`R\u0019\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0011\u0010³\u0001\u001a\u0005\bÀ\u0001\u0010`R\u0018\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\r\n\u0005\b\u0013\u0010Á\u0001\u001a\u0004\b\u0013\u0010nR\u0019\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\u000e\n\u0005\b\u0015\u0010Â\u0001\u001a\u0005\bÃ\u0001\u0010pR\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b\u0016\u0010³\u0001\u001a\u0005\bÄ\u0001\u0010`R\u0019\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0017\u0010³\u0001\u001a\u0005\bÅ\u0001\u0010`R\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b\u0018\u0010³\u0001\u001a\u0005\bÆ\u0001\u0010`R\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b\u0019\u0010³\u0001\u001a\u0005\bÇ\u0001\u0010`R\u0019\u0010\u001a\u001a\u00020\u00128\u0006¢\u0006\u000e\n\u0005\b\u001a\u0010Á\u0001\u001a\u0005\bÈ\u0001\u0010nR\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b\u001b\u0010³\u0001\u001a\u0005\bÉ\u0001\u0010`R-\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001e8\u0006¢\u0006\u000e\n\u0005\b\u001f\u0010Ê\u0001\u001a\u0005\bË\u0001\u0010xR-\u0010!\u001a\u0016\u0012\u0004\u0012\u00020 \u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020 \u0018\u0001`\u001e8\u0006¢\u0006\u000e\n\u0005\b!\u0010Ê\u0001\u001a\u0005\bÌ\u0001\u0010xR-\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u001e8\u0006¢\u0006\u000e\n\u0005\b\"\u0010Ê\u0001\u001a\u0005\bÍ\u0001\u0010xR\u001b\u0010#\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\u000e\n\u0005\b#\u0010Î\u0001\u001a\u0005\bÏ\u0001\u0010|R\u001b\u0010$\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b$\u0010³\u0001\u001a\u0005\bÐ\u0001\u0010`R\u001b\u0010&\u001a\u0004\u0018\u00010%8\u0006¢\u0006\u000e\n\u0005\b&\u0010Ñ\u0001\u001a\u0005\bÒ\u0001\u0010\u007fR\u001b\u0010'\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b'\u0010³\u0001\u001a\u0005\bÓ\u0001\u0010`R\u0019\u0010(\u001a\u00020\u00128\u0006¢\u0006\u000e\n\u0005\b(\u0010Á\u0001\u001a\u0005\bÔ\u0001\u0010nR>\u0010+\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010)j\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`*8\u0006¢\u0006\u000f\n\u0005\b+\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010\u0083\u0001R\u001c\u0010-\u001a\u0004\u0018\u00010,8\u0006¢\u0006\u000f\n\u0005\b-\u0010×\u0001\u001a\u0006\bØ\u0001\u0010\u0085\u0001R\u0019\u0010.\u001a\u00020\u00128\u0006¢\u0006\u000e\n\u0005\b.\u0010Á\u0001\u001a\u0005\bÙ\u0001\u0010nR\u001a\u00100\u001a\u00020/8\u0006¢\u0006\u000f\n\u0005\b0\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010\u0088\u0001R\u0019\u00101\u001a\u00020\u00128\u0006¢\u0006\u000e\n\u0005\b1\u0010Á\u0001\u001a\u0005\bÜ\u0001\u0010nR\u001c\u00103\u001a\u0004\u0018\u0001028\u0006¢\u0006\u000f\n\u0005\b3\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010\u008b\u0001R\u001c\u00105\u001a\u0004\u0018\u0001048\u0006¢\u0006\u000f\n\u0005\b5\u0010ß\u0001\u001a\u0006\bà\u0001\u0010\u008d\u0001R\u001c\u00107\u001a\u0004\u0018\u0001068\u0006¢\u0006\u000f\n\u0005\b7\u0010á\u0001\u001a\u0006\bâ\u0001\u0010\u008f\u0001R\u001b\u00108\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b8\u0010³\u0001\u001a\u0005\bã\u0001\u0010`R\u0018\u00109\u001a\u00020\u00128\u0006¢\u0006\r\n\u0005\b9\u0010Á\u0001\u001a\u0004\b9\u0010nR\u001b\u0010:\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b:\u0010³\u0001\u001a\u0005\bä\u0001\u0010`R\u001b\u0010;\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\b;\u0010³\u0001\u001a\u0005\bå\u0001\u0010`R\u0018\u0010<\u001a\u00020\u00128\u0006¢\u0006\r\n\u0005\b<\u0010Á\u0001\u001a\u0004\b<\u0010nR\u0018\u0010=\u001a\u00020\u00128\u0006¢\u0006\r\n\u0005\b=\u0010Á\u0001\u001a\u0004\b=\u0010nR\u0018\u0010>\u001a\u00020\u00128\u0006¢\u0006\r\n\u0005\b>\u0010Á\u0001\u001a\u0004\b>\u0010nR\u001a\u0010@\u001a\u00020?8\u0006¢\u0006\u000f\n\u0005\b@\u0010æ\u0001\u001a\u0006\bç\u0001\u0010\u0098\u0001R\u001b\u0010A\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\bA\u0010³\u0001\u001a\u0005\bè\u0001\u0010`R\u001b\u0010B\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\bB\u0010³\u0001\u001a\u0005\bé\u0001\u0010`R\u001b\u0010C\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\bC\u0010³\u0001\u001a\u0005\bê\u0001\u0010`R:\u0010D\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010)j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`*8\u0006¢\u0006\u000f\n\u0005\bD\u0010Õ\u0001\u001a\u0006\bë\u0001\u0010\u0083\u0001R*\u0010G\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010F\u0018\u00010E8\u0006¢\u0006\u000f\n\u0005\bG\u0010ì\u0001\u001a\u0006\bí\u0001\u0010\u009e\u0001R\u001b\u0010H\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\bH\u0010³\u0001\u001a\u0005\bî\u0001\u0010`R\u001b\u0010I\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\bI\u0010³\u0001\u001a\u0005\bï\u0001\u0010`R\u001b\u0010J\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\u000e\n\u0005\bJ\u0010¸\u0001\u001a\u0005\bð\u0001\u0010eR\u001b\u0010K\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\bK\u0010³\u0001\u001a\u0005\bñ\u0001\u0010`R\u001b\u0010L\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u000e\n\u0005\bL\u0010³\u0001\u001a\u0005\bò\u0001\u0010`R\u0018\u0010M\u001a\u00020\u00128\u0006¢\u0006\r\n\u0005\bM\u0010Á\u0001\u001a\u0004\bM\u0010nR\u001c\u0010O\u001a\u0004\u0018\u00010N8\u0006¢\u0006\u000f\n\u0005\bO\u0010ó\u0001\u001a\u0006\bô\u0001\u0010¦\u0001R\u001c\u0010Q\u001a\u0004\u0018\u00010P8\u0006¢\u0006\u000f\n\u0005\bQ\u0010õ\u0001\u001a\u0006\bö\u0001\u0010¨\u0001R*\u0010R\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010F\u0018\u00010E8\u0006¢\u0006\u000f\n\u0005\bR\u0010ì\u0001\u001a\u0006\b÷\u0001\u0010\u009e\u0001¨\u0006ø\u0001"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "Landroid/os/Parcelable;", "Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSourceVertical;", "source", "", "txnId", "orderId", "receiversName", "receiversImage", "", "paymentCounter", "receiverInstrumentDesc", "receiverInstrumentLogoUrl", "receiverInstrumentLogoRes", "amountInInr", "amountInForeignCurrency", PayUtility.CURRENCY, "timeStamp", "", "isTerminalState", "Lnet/one97/paytm/postpaymentsdk/model/enum/TransactionStatus;", "txnStatus", "commentMessage", "pcColorCode", "txnHeader", "txnMessage", "referOnPaytm", "sfUrl", "Ljava/util/ArrayList;", "Lnet/one97/paytm/postpaymentsdk/model/TxnMeta;", "Lkotlin/collections/ArrayList;", "txnMeta", "Lnet/one97/paytm/postpaymentsdk/model/CTA;", "ctaList", "bottomLogos", "showReferral", "merchantCategory", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentAnalyticsDataModel;", "analyticsDataModel", "completeOrderId", "enableDualCardProcessing", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "extraInfo", "Lnet/one97/paytm/postpaymentsdk/model/StoreFrontEventsMeta;", "sfEventsMeta", "showFullSuccessAnimation", "", "fullSuccessAnimationMiddlePercent", "startFullSuccessAnimationFromMiddle", "Lnet/one97/paytm/postpaymentsdk/model/InternationalTxnDetails;", "intTxnDetails", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentMandateInfoDataModel;", "mandateInfo", "Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentInstrumentTypes;", "ppsPaymnetInstrumentType", "pspName", "isUPILiteExpEnabled", "receiverTitlePrefix", "poweredByLogoUrl", "isUPILiteRiveExpEnabled", "isTransactionTypeGV", "isUPIRiveExpEnabled", "Lnet/one97/paytm/postpaymentsdk/model/enum/PPSTxnChannel;", "txnChannel", "blntIdentifier", "backCohortValue", "backDeeplink", "shareReceipt", "", "", "paymentSummaryCard", "refRrn", "timestamp", "verifiedMerchantLogo", "payerLogoUrl", "errorCode", "isPostPaidUser", "Lnet/one97/paytm/postpaymentsdk/model/MandateProcessingConfig;", "mandateProcessingConfig", "Lnet/one97/paytm/postpaymentsdk/model/enum/PPSTransactionType;", TxnTagBottomSheetV3.TRANSACTION_TYPE, "paymentBreakupCard", "<init>", "(Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSourceVertical;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLnet/one97/paytm/postpaymentsdk/model/enum/TransactionStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/String;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentAnalyticsDataModel;Ljava/lang/String;ZLjava/util/HashMap;Lnet/one97/paytm/postpaymentsdk/model/StoreFrontEventsMeta;ZFZLnet/one97/paytm/postpaymentsdk/model/InternationalTxnDetails;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentMandateInfoDataModel;Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentInstrumentTypes;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZZZLnet/one97/paytm/postpaymentsdk/model/enum/PPSTxnChannel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLnet/one97/paytm/postpaymentsdk/model/MandateProcessingConfig;Lnet/one97/paytm/postpaymentsdk/model/enum/PPSTransactionType;Ljava/util/Map;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSourceVertical;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()Ljava/lang/Integer;", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "()Z", "component15", "()Lnet/one97/paytm/postpaymentsdk/model/enum/TransactionStatus;", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "()Ljava/util/ArrayList;", "component23", "component24", "component25", "()Ljava/lang/Boolean;", "component26", "component27", "()Lnet/one97/paytm/postpaymentsdk/model/PostPaymentAnalyticsDataModel;", "component28", "component29", "component30", "()Ljava/util/HashMap;", "component31", "()Lnet/one97/paytm/postpaymentsdk/model/StoreFrontEventsMeta;", "component32", "component33", "()F", "component34", "component35", "()Lnet/one97/paytm/postpaymentsdk/model/InternationalTxnDetails;", "component36", "()Lnet/one97/paytm/postpaymentsdk/model/PostPaymentMandateInfoDataModel;", "component37", "()Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentInstrumentTypes;", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "()Lnet/one97/paytm/postpaymentsdk/model/enum/PPSTxnChannel;", "component46", "component47", "component48", "component49", "component50", "()Ljava/util/Map;", "component51", "component52", "component53", "component54", "component55", "component56", "component57", "()Lnet/one97/paytm/postpaymentsdk/model/MandateProcessingConfig;", "component58", "()Lnet/one97/paytm/postpaymentsdk/model/enum/PPSTransactionType;", "component59", "copy", "(Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSourceVertical;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLnet/one97/paytm/postpaymentsdk/model/enum/TransactionStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/String;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentAnalyticsDataModel;Ljava/lang/String;ZLjava/util/HashMap;Lnet/one97/paytm/postpaymentsdk/model/StoreFrontEventsMeta;ZFZLnet/one97/paytm/postpaymentsdk/model/InternationalTxnDetails;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentMandateInfoDataModel;Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentInstrumentTypes;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZZZLnet/one97/paytm/postpaymentsdk/model/enum/PPSTxnChannel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLnet/one97/paytm/postpaymentsdk/model/MandateProcessingConfig;Lnet/one97/paytm/postpaymentsdk/model/enum/PPSTransactionType;Ljava/util/Map;)Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "toString", "hashCode", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentSourceVertical;", "getSource", "Ljava/lang/String;", "getTxnId", "getOrderId", "getReceiversName", "getReceiversImage", "Ljava/lang/Integer;", "getPaymentCounter", "getReceiverInstrumentDesc", "getReceiverInstrumentLogoUrl", "getReceiverInstrumentLogoRes", "getAmountInInr", "getAmountInForeignCurrency", "getCurrency", "getTimeStamp", "Z", "Lnet/one97/paytm/postpaymentsdk/model/enum/TransactionStatus;", "getTxnStatus", "getCommentMessage", "getPcColorCode", "getTxnHeader", "getTxnMessage", "getReferOnPaytm", "getSfUrl", "Ljava/util/ArrayList;", "getTxnMeta", "getCtaList", "getBottomLogos", "Ljava/lang/Boolean;", "getShowReferral", "getMerchantCategory", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentAnalyticsDataModel;", "getAnalyticsDataModel", "getCompleteOrderId", "getEnableDualCardProcessing", "Ljava/util/HashMap;", "getExtraInfo", "Lnet/one97/paytm/postpaymentsdk/model/StoreFrontEventsMeta;", "getSfEventsMeta", "getShowFullSuccessAnimation", "F", "getFullSuccessAnimationMiddlePercent", "getStartFullSuccessAnimationFromMiddle", "Lnet/one97/paytm/postpaymentsdk/model/InternationalTxnDetails;", "getIntTxnDetails", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentMandateInfoDataModel;", "getMandateInfo", "Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentInstrumentTypes;", "getPpsPaymnetInstrumentType", "getPspName", "getReceiverTitlePrefix", "getPoweredByLogoUrl", "Lnet/one97/paytm/postpaymentsdk/model/enum/PPSTxnChannel;", "getTxnChannel", "getBlntIdentifier", "getBackCohortValue", "getBackDeeplink", "getShareReceipt", "Ljava/util/Map;", "getPaymentSummaryCard", "getRefRrn", "getTimestamp", "getVerifiedMerchantLogo", "getPayerLogoUrl", "getErrorCode", "Lnet/one97/paytm/postpaymentsdk/model/MandateProcessingConfig;", "getMandateProcessingConfig", "Lnet/one97/paytm/postpaymentsdk/model/enum/PPSTransactionType;", "getTransactionType", "getPaymentBreakupCard", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PostPaymentTransactionUIDataModel implements Parcelable {
    private final String amountInForeignCurrency;
    private final String amountInInr;
    private final PostPaymentAnalyticsDataModel analyticsDataModel;
    private final String backCohortValue;
    private final String backDeeplink;
    private final String blntIdentifier;
    private final ArrayList<String> bottomLogos;
    private final String commentMessage;
    private final String completeOrderId;
    private final ArrayList<CTA> ctaList;
    private final String currency;
    private final boolean enableDualCardProcessing;
    private final String errorCode;
    private final HashMap<String, String> extraInfo;
    private final float fullSuccessAnimationMiddlePercent;
    private final InternationalTxnDetails intTxnDetails;
    private final boolean isPostPaidUser;
    private final boolean isTerminalState;
    private final boolean isTransactionTypeGV;
    private final boolean isUPILiteExpEnabled;
    private final boolean isUPILiteRiveExpEnabled;
    private final boolean isUPIRiveExpEnabled;
    private final PostPaymentMandateInfoDataModel mandateInfo;
    private final MandateProcessingConfig mandateProcessingConfig;
    private final String merchantCategory;
    private final String orderId;
    private final String payerLogoUrl;
    private final Map<String, Object> paymentBreakupCard;
    private final Integer paymentCounter;
    private final Map<String, Object> paymentSummaryCard;
    private final String pcColorCode;
    private final String poweredByLogoUrl;
    private final PaymentInstrumentTypes ppsPaymnetInstrumentType;
    private final String pspName;
    private final String receiverInstrumentDesc;
    private final Integer receiverInstrumentLogoRes;
    private final String receiverInstrumentLogoUrl;
    private final String receiverTitlePrefix;
    private final String receiversImage;
    private final String receiversName;
    private final String refRrn;
    private final boolean referOnPaytm;
    private final StoreFrontEventsMeta sfEventsMeta;
    private final String sfUrl;
    private final HashMap<String, String> shareReceipt;
    private final boolean showFullSuccessAnimation;
    private final Boolean showReferral;
    private final PostPaymentSourceVertical source;
    private final boolean startFullSuccessAnimationFromMiddle;
    private final String timeStamp;
    private final String timestamp;
    private final PPSTransactionType transactionType;
    private final PPSTxnChannel txnChannel;
    private final String txnHeader;
    private final String txnId;
    private final String txnMessage;
    private final ArrayList<TxnMeta> txnMeta;
    private final TransactionStatus txnStatus;
    private final Integer verifiedMerchantLogo;
    public static final Parcelable.Creator<PostPaymentTransactionUIDataModel> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PostPaymentTransactionUIDataModel> {
        /* JADX WARN: Failed to calculate best type for var: r1v34 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v34 ??, new type: android.os.Parcelable$Creator<net.one97.paytm.postpaymentsdk.model.InternationalTxnDetails>
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r1v34 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v34 ??, new type: android.os.Parcelable$Creator<net.one97.paytm.postpaymentsdk.model.InternationalTxnDetails>
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r1v35 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v35 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r1v35 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v35 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r1v38 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v38 ??, new type: android.os.Parcelable$Creator<net.one97.paytm.postpaymentsdk.model.PostPaymentMandateInfoDataModel>
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r1v39 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v39 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r1v42 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v42 ??, new type: android.os.Parcelable$Creator<net.one97.paytm.postpaymentsdk.model.enum.PaymentInstrumentTypes>
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r1v43 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v43 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r1v76 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v76 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r1v77 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v77 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r1v78 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v78 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /*  JADX ERROR: Types fix failed
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v36 ??, new type: java.lang.Object
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
            */
        @Override // android.os.Parcelable.Creator
        public final net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel createFromParcel(android.os.Parcel r67) {
            /*
                Method dump skipped, instruction units count: 894
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel.Creator.createFromParcel(android.os.Parcel):net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel");
        }

        @Override // android.os.Parcelable.Creator
        public final PostPaymentTransactionUIDataModel[] newArray(int i10) {
            return new PostPaymentTransactionUIDataModel[i10];
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, TransactionStatus transactionStatus, String pcColorCode, boolean z10) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, false, transactionStatus, null, pcColorCode, null, null, z10, null, null, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -614400, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(transactionStatus, npHpAFFKC.PUQDcDcYhkzwwuP);
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PostPaymentSourceVertical getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAmountInInr() {
        return this.amountInInr;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAmountInForeignCurrency() {
        return this.amountInForeignCurrency;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTimeStamp() {
        return this.timeStamp;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsTerminalState() {
        return this.isTerminalState;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final TransactionStatus getTxnStatus() {
        return this.txnStatus;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getCommentMessage() {
        return this.commentMessage;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getPcColorCode() {
        return this.pcColorCode;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getTxnHeader() {
        return this.txnHeader;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getTxnMessage() {
        return this.txnMessage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getReferOnPaytm() {
        return this.referOnPaytm;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getSfUrl() {
        return this.sfUrl;
    }

    public final ArrayList<TxnMeta> component22() {
        return this.txnMeta;
    }

    public final ArrayList<CTA> component23() {
        return this.ctaList;
    }

    public final ArrayList<String> component24() {
        return this.bottomLogos;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Boolean getShowReferral() {
        return this.showReferral;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getMerchantCategory() {
        return this.merchantCategory;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final PostPaymentAnalyticsDataModel getAnalyticsDataModel() {
        return this.analyticsDataModel;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getCompleteOrderId() {
        return this.completeOrderId;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final boolean getEnableDualCardProcessing() {
        return this.enableDualCardProcessing;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    public final HashMap<String, String> component30() {
        return this.extraInfo;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final StoreFrontEventsMeta getSfEventsMeta() {
        return this.sfEventsMeta;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final boolean getShowFullSuccessAnimation() {
        return this.showFullSuccessAnimation;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final float getFullSuccessAnimationMiddlePercent() {
        return this.fullSuccessAnimationMiddlePercent;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final boolean getStartFullSuccessAnimationFromMiddle() {
        return this.startFullSuccessAnimationFromMiddle;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final InternationalTxnDetails getIntTxnDetails() {
        return this.intTxnDetails;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final PostPaymentMandateInfoDataModel getMandateInfo() {
        return this.mandateInfo;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final PaymentInstrumentTypes getPpsPaymnetInstrumentType() {
        return this.ppsPaymnetInstrumentType;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getPspName() {
        return this.pspName;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final boolean getIsUPILiteExpEnabled() {
        return this.isUPILiteExpEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReceiversName() {
        return this.receiversName;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getReceiverTitlePrefix() {
        return this.receiverTitlePrefix;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final String getPoweredByLogoUrl() {
        return this.poweredByLogoUrl;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final boolean getIsUPILiteRiveExpEnabled() {
        return this.isUPILiteRiveExpEnabled;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final boolean getIsTransactionTypeGV() {
        return this.isTransactionTypeGV;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final boolean getIsUPIRiveExpEnabled() {
        return this.isUPIRiveExpEnabled;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final PPSTxnChannel getTxnChannel() {
        return this.txnChannel;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final String getBlntIdentifier() {
        return this.blntIdentifier;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final String getBackCohortValue() {
        return this.backCohortValue;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final String getBackDeeplink() {
        return this.backDeeplink;
    }

    public final HashMap<String, String> component49() {
        return this.shareReceipt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReceiversImage() {
        return this.receiversImage;
    }

    public final Map<String, Object> component50() {
        return this.paymentSummaryCard;
    }

    /* JADX INFO: renamed from: component51, reason: from getter */
    public final String getRefRrn() {
        return this.refRrn;
    }

    /* JADX INFO: renamed from: component52, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component53, reason: from getter */
    public final Integer getVerifiedMerchantLogo() {
        return this.verifiedMerchantLogo;
    }

    /* JADX INFO: renamed from: component54, reason: from getter */
    public final String getPayerLogoUrl() {
        return this.payerLogoUrl;
    }

    /* JADX INFO: renamed from: component55, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component56, reason: from getter */
    public final boolean getIsPostPaidUser() {
        return this.isPostPaidUser;
    }

    /* JADX INFO: renamed from: component57, reason: from getter */
    public final MandateProcessingConfig getMandateProcessingConfig() {
        return this.mandateProcessingConfig;
    }

    /* JADX INFO: renamed from: component58, reason: from getter */
    public final PPSTransactionType getTransactionType() {
        return this.transactionType;
    }

    public final Map<String, Object> component59() {
        return this.paymentBreakupCard;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getPaymentCounter() {
        return this.paymentCounter;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReceiverInstrumentDesc() {
        return this.receiverInstrumentDesc;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getReceiverInstrumentLogoUrl() {
        return this.receiverInstrumentLogoUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getReceiverInstrumentLogoRes() {
        return this.receiverInstrumentLogoRes;
    }

    public final PostPaymentTransactionUIDataModel copy(PostPaymentSourceVertical source, String txnId, String orderId, String receiversName, String receiversImage, Integer paymentCounter, String receiverInstrumentDesc, String receiverInstrumentLogoUrl, Integer receiverInstrumentLogoRes, String amountInInr, String amountInForeignCurrency, String currency, String timeStamp, boolean isTerminalState, TransactionStatus txnStatus, String commentMessage, String pcColorCode, String txnHeader, String txnMessage, boolean referOnPaytm, String sfUrl, ArrayList<TxnMeta> txnMeta, ArrayList<CTA> ctaList, ArrayList<String> bottomLogos, Boolean showReferral, String merchantCategory, PostPaymentAnalyticsDataModel analyticsDataModel, String completeOrderId, boolean enableDualCardProcessing, HashMap<String, String> extraInfo, StoreFrontEventsMeta sfEventsMeta, boolean showFullSuccessAnimation, float fullSuccessAnimationMiddlePercent, boolean startFullSuccessAnimationFromMiddle, InternationalTxnDetails intTxnDetails, PostPaymentMandateInfoDataModel mandateInfo, PaymentInstrumentTypes ppsPaymnetInstrumentType, String pspName, boolean isUPILiteExpEnabled, String receiverTitlePrefix, String poweredByLogoUrl, boolean isUPILiteRiveExpEnabled, boolean isTransactionTypeGV, boolean isUPIRiveExpEnabled, PPSTxnChannel txnChannel, String blntIdentifier, String backCohortValue, String backDeeplink, HashMap<String, String> shareReceipt, Map<String, ? extends Object> paymentSummaryCard, String refRrn, String timestamp, Integer verifiedMerchantLogo, String payerLogoUrl, String errorCode, boolean isPostPaidUser, MandateProcessingConfig mandateProcessingConfig, PPSTransactionType transactionType, Map<String, ? extends Object> paymentBreakupCard) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
        return new PostPaymentTransactionUIDataModel(source, txnId, orderId, receiversName, receiversImage, paymentCounter, receiverInstrumentDesc, receiverInstrumentLogoUrl, receiverInstrumentLogoRes, amountInInr, amountInForeignCurrency, currency, timeStamp, isTerminalState, txnStatus, commentMessage, pcColorCode, txnHeader, txnMessage, referOnPaytm, sfUrl, txnMeta, ctaList, bottomLogos, showReferral, merchantCategory, analyticsDataModel, completeOrderId, enableDualCardProcessing, extraInfo, sfEventsMeta, showFullSuccessAnimation, fullSuccessAnimationMiddlePercent, startFullSuccessAnimationFromMiddle, intTxnDetails, mandateInfo, ppsPaymnetInstrumentType, pspName, isUPILiteExpEnabled, receiverTitlePrefix, poweredByLogoUrl, isUPILiteRiveExpEnabled, isTransactionTypeGV, isUPIRiveExpEnabled, txnChannel, blntIdentifier, backCohortValue, backDeeplink, shareReceipt, paymentSummaryCard, refRrn, timestamp, verifiedMerchantLogo, payerLogoUrl, errorCode, isPostPaidUser, mandateProcessingConfig, transactionType, paymentBreakupCard);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostPaymentTransactionUIDataModel)) {
            return false;
        }
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = (PostPaymentTransactionUIDataModel) other;
        return this.source == postPaymentTransactionUIDataModel.source && Intrinsics.areEqual(this.txnId, postPaymentTransactionUIDataModel.txnId) && Intrinsics.areEqual(this.orderId, postPaymentTransactionUIDataModel.orderId) && Intrinsics.areEqual(this.receiversName, postPaymentTransactionUIDataModel.receiversName) && Intrinsics.areEqual(this.receiversImage, postPaymentTransactionUIDataModel.receiversImage) && Intrinsics.areEqual(this.paymentCounter, postPaymentTransactionUIDataModel.paymentCounter) && Intrinsics.areEqual(this.receiverInstrumentDesc, postPaymentTransactionUIDataModel.receiverInstrumentDesc) && Intrinsics.areEqual(this.receiverInstrumentLogoUrl, postPaymentTransactionUIDataModel.receiverInstrumentLogoUrl) && Intrinsics.areEqual(this.receiverInstrumentLogoRes, postPaymentTransactionUIDataModel.receiverInstrumentLogoRes) && Intrinsics.areEqual(this.amountInInr, postPaymentTransactionUIDataModel.amountInInr) && Intrinsics.areEqual(this.amountInForeignCurrency, postPaymentTransactionUIDataModel.amountInForeignCurrency) && Intrinsics.areEqual(this.currency, postPaymentTransactionUIDataModel.currency) && Intrinsics.areEqual(this.timeStamp, postPaymentTransactionUIDataModel.timeStamp) && this.isTerminalState == postPaymentTransactionUIDataModel.isTerminalState && this.txnStatus == postPaymentTransactionUIDataModel.txnStatus && Intrinsics.areEqual(this.commentMessage, postPaymentTransactionUIDataModel.commentMessage) && Intrinsics.areEqual(this.pcColorCode, postPaymentTransactionUIDataModel.pcColorCode) && Intrinsics.areEqual(this.txnHeader, postPaymentTransactionUIDataModel.txnHeader) && Intrinsics.areEqual(this.txnMessage, postPaymentTransactionUIDataModel.txnMessage) && this.referOnPaytm == postPaymentTransactionUIDataModel.referOnPaytm && Intrinsics.areEqual(this.sfUrl, postPaymentTransactionUIDataModel.sfUrl) && Intrinsics.areEqual(this.txnMeta, postPaymentTransactionUIDataModel.txnMeta) && Intrinsics.areEqual(this.ctaList, postPaymentTransactionUIDataModel.ctaList) && Intrinsics.areEqual(this.bottomLogos, postPaymentTransactionUIDataModel.bottomLogos) && Intrinsics.areEqual(this.showReferral, postPaymentTransactionUIDataModel.showReferral) && Intrinsics.areEqual(this.merchantCategory, postPaymentTransactionUIDataModel.merchantCategory) && Intrinsics.areEqual(this.analyticsDataModel, postPaymentTransactionUIDataModel.analyticsDataModel) && Intrinsics.areEqual(this.completeOrderId, postPaymentTransactionUIDataModel.completeOrderId) && this.enableDualCardProcessing == postPaymentTransactionUIDataModel.enableDualCardProcessing && Intrinsics.areEqual(this.extraInfo, postPaymentTransactionUIDataModel.extraInfo) && Intrinsics.areEqual(this.sfEventsMeta, postPaymentTransactionUIDataModel.sfEventsMeta) && this.showFullSuccessAnimation == postPaymentTransactionUIDataModel.showFullSuccessAnimation && Float.compare(this.fullSuccessAnimationMiddlePercent, postPaymentTransactionUIDataModel.fullSuccessAnimationMiddlePercent) == 0 && this.startFullSuccessAnimationFromMiddle == postPaymentTransactionUIDataModel.startFullSuccessAnimationFromMiddle && Intrinsics.areEqual(this.intTxnDetails, postPaymentTransactionUIDataModel.intTxnDetails) && Intrinsics.areEqual(this.mandateInfo, postPaymentTransactionUIDataModel.mandateInfo) && this.ppsPaymnetInstrumentType == postPaymentTransactionUIDataModel.ppsPaymnetInstrumentType && Intrinsics.areEqual(this.pspName, postPaymentTransactionUIDataModel.pspName) && this.isUPILiteExpEnabled == postPaymentTransactionUIDataModel.isUPILiteExpEnabled && Intrinsics.areEqual(this.receiverTitlePrefix, postPaymentTransactionUIDataModel.receiverTitlePrefix) && Intrinsics.areEqual(this.poweredByLogoUrl, postPaymentTransactionUIDataModel.poweredByLogoUrl) && this.isUPILiteRiveExpEnabled == postPaymentTransactionUIDataModel.isUPILiteRiveExpEnabled && this.isTransactionTypeGV == postPaymentTransactionUIDataModel.isTransactionTypeGV && this.isUPIRiveExpEnabled == postPaymentTransactionUIDataModel.isUPIRiveExpEnabled && this.txnChannel == postPaymentTransactionUIDataModel.txnChannel && Intrinsics.areEqual(this.blntIdentifier, postPaymentTransactionUIDataModel.blntIdentifier) && Intrinsics.areEqual(this.backCohortValue, postPaymentTransactionUIDataModel.backCohortValue) && Intrinsics.areEqual(this.backDeeplink, postPaymentTransactionUIDataModel.backDeeplink) && Intrinsics.areEqual(this.shareReceipt, postPaymentTransactionUIDataModel.shareReceipt) && Intrinsics.areEqual(this.paymentSummaryCard, postPaymentTransactionUIDataModel.paymentSummaryCard) && Intrinsics.areEqual(this.refRrn, postPaymentTransactionUIDataModel.refRrn) && Intrinsics.areEqual(this.timestamp, postPaymentTransactionUIDataModel.timestamp) && Intrinsics.areEqual(this.verifiedMerchantLogo, postPaymentTransactionUIDataModel.verifiedMerchantLogo) && Intrinsics.areEqual(this.payerLogoUrl, postPaymentTransactionUIDataModel.payerLogoUrl) && Intrinsics.areEqual(this.errorCode, postPaymentTransactionUIDataModel.errorCode) && this.isPostPaidUser == postPaymentTransactionUIDataModel.isPostPaidUser && Intrinsics.areEqual(this.mandateProcessingConfig, postPaymentTransactionUIDataModel.mandateProcessingConfig) && this.transactionType == postPaymentTransactionUIDataModel.transactionType && Intrinsics.areEqual(this.paymentBreakupCard, postPaymentTransactionUIDataModel.paymentBreakupCard);
    }

    public final String getAmountInForeignCurrency() {
        return this.amountInForeignCurrency;
    }

    public final String getAmountInInr() {
        return this.amountInInr;
    }

    public final PostPaymentAnalyticsDataModel getAnalyticsDataModel() {
        return this.analyticsDataModel;
    }

    public final String getBackCohortValue() {
        return this.backCohortValue;
    }

    public final String getBackDeeplink() {
        return this.backDeeplink;
    }

    public final String getBlntIdentifier() {
        return this.blntIdentifier;
    }

    public final ArrayList<String> getBottomLogos() {
        return this.bottomLogos;
    }

    public final String getCommentMessage() {
        return this.commentMessage;
    }

    public final String getCompleteOrderId() {
        return this.completeOrderId;
    }

    public final ArrayList<CTA> getCtaList() {
        return this.ctaList;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final boolean getEnableDualCardProcessing() {
        return this.enableDualCardProcessing;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final HashMap<String, String> getExtraInfo() {
        return this.extraInfo;
    }

    public final float getFullSuccessAnimationMiddlePercent() {
        return this.fullSuccessAnimationMiddlePercent;
    }

    public final InternationalTxnDetails getIntTxnDetails() {
        return this.intTxnDetails;
    }

    public final PostPaymentMandateInfoDataModel getMandateInfo() {
        return this.mandateInfo;
    }

    public final MandateProcessingConfig getMandateProcessingConfig() {
        return this.mandateProcessingConfig;
    }

    public final String getMerchantCategory() {
        return this.merchantCategory;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getPayerLogoUrl() {
        return this.payerLogoUrl;
    }

    public final Map<String, Object> getPaymentBreakupCard() {
        return this.paymentBreakupCard;
    }

    public final Integer getPaymentCounter() {
        return this.paymentCounter;
    }

    public final Map<String, Object> getPaymentSummaryCard() {
        return this.paymentSummaryCard;
    }

    public final String getPcColorCode() {
        return this.pcColorCode;
    }

    public final String getPoweredByLogoUrl() {
        return this.poweredByLogoUrl;
    }

    public final PaymentInstrumentTypes getPpsPaymnetInstrumentType() {
        return this.ppsPaymnetInstrumentType;
    }

    public final String getPspName() {
        return this.pspName;
    }

    public final String getReceiverInstrumentDesc() {
        return this.receiverInstrumentDesc;
    }

    public final Integer getReceiverInstrumentLogoRes() {
        return this.receiverInstrumentLogoRes;
    }

    public final String getReceiverInstrumentLogoUrl() {
        return this.receiverInstrumentLogoUrl;
    }

    public final String getReceiverTitlePrefix() {
        return this.receiverTitlePrefix;
    }

    public final String getReceiversImage() {
        return this.receiversImage;
    }

    public final String getReceiversName() {
        return this.receiversName;
    }

    public final String getRefRrn() {
        return this.refRrn;
    }

    public final boolean getReferOnPaytm() {
        return this.referOnPaytm;
    }

    public final StoreFrontEventsMeta getSfEventsMeta() {
        return this.sfEventsMeta;
    }

    public final String getSfUrl() {
        return this.sfUrl;
    }

    public final HashMap<String, String> getShareReceipt() {
        return this.shareReceipt;
    }

    public final boolean getShowFullSuccessAnimation() {
        return this.showFullSuccessAnimation;
    }

    public final Boolean getShowReferral() {
        return this.showReferral;
    }

    public final PostPaymentSourceVertical getSource() {
        return this.source;
    }

    public final boolean getStartFullSuccessAnimationFromMiddle() {
        return this.startFullSuccessAnimationFromMiddle;
    }

    public final String getTimeStamp() {
        return this.timeStamp;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final PPSTransactionType getTransactionType() {
        return this.transactionType;
    }

    public final PPSTxnChannel getTxnChannel() {
        return this.txnChannel;
    }

    public final String getTxnHeader() {
        return this.txnHeader;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final String getTxnMessage() {
        return this.txnMessage;
    }

    public final ArrayList<TxnMeta> getTxnMeta() {
        return this.txnMeta;
    }

    public final TransactionStatus getTxnStatus() {
        return this.txnStatus;
    }

    public final Integer getVerifiedMerchantLogo() {
        return this.verifiedMerchantLogo;
    }

    public int hashCode() {
        int iHashCode = this.source.hashCode() * 31;
        String str = this.txnId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.orderId;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.receiversName.hashCode()) * 31;
        String str3 = this.receiversImage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.paymentCounter;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.receiverInstrumentDesc;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.receiverInstrumentLogoUrl;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.receiverInstrumentLogoRes;
        int iHashCode8 = (((iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.amountInInr.hashCode()) * 31;
        String str6 = this.amountInForeignCurrency;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.currency;
        int iHashCode10 = (((((((iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.timeStamp.hashCode()) * 31) + Boolean.hashCode(this.isTerminalState)) * 31) + this.txnStatus.hashCode()) * 31;
        String str8 = this.commentMessage;
        int iHashCode11 = (((iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.pcColorCode.hashCode()) * 31;
        String str9 = this.txnHeader;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.txnMessage;
        int iHashCode13 = (((iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31) + Boolean.hashCode(this.referOnPaytm)) * 31;
        String str11 = this.sfUrl;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        ArrayList<TxnMeta> arrayList = this.txnMeta;
        int iHashCode15 = (iHashCode14 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<CTA> arrayList2 = this.ctaList;
        int iHashCode16 = (iHashCode15 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        ArrayList<String> arrayList3 = this.bottomLogos;
        int iHashCode17 = (iHashCode16 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
        Boolean bool = this.showReferral;
        int iHashCode18 = (iHashCode17 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str12 = this.merchantCategory;
        int iHashCode19 = (iHashCode18 + (str12 == null ? 0 : str12.hashCode())) * 31;
        PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel = this.analyticsDataModel;
        int iHashCode20 = (iHashCode19 + (postPaymentAnalyticsDataModel == null ? 0 : postPaymentAnalyticsDataModel.hashCode())) * 31;
        String str13 = this.completeOrderId;
        int iHashCode21 = (((iHashCode20 + (str13 == null ? 0 : str13.hashCode())) * 31) + Boolean.hashCode(this.enableDualCardProcessing)) * 31;
        HashMap<String, String> map = this.extraInfo;
        int iHashCode22 = (iHashCode21 + (map == null ? 0 : map.hashCode())) * 31;
        StoreFrontEventsMeta storeFrontEventsMeta = this.sfEventsMeta;
        int iHashCode23 = (((((((iHashCode22 + (storeFrontEventsMeta == null ? 0 : storeFrontEventsMeta.hashCode())) * 31) + Boolean.hashCode(this.showFullSuccessAnimation)) * 31) + Float.hashCode(this.fullSuccessAnimationMiddlePercent)) * 31) + Boolean.hashCode(this.startFullSuccessAnimationFromMiddle)) * 31;
        InternationalTxnDetails internationalTxnDetails = this.intTxnDetails;
        int iHashCode24 = (iHashCode23 + (internationalTxnDetails == null ? 0 : internationalTxnDetails.hashCode())) * 31;
        PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel = this.mandateInfo;
        int iHashCode25 = (iHashCode24 + (postPaymentMandateInfoDataModel == null ? 0 : postPaymentMandateInfoDataModel.hashCode())) * 31;
        PaymentInstrumentTypes paymentInstrumentTypes = this.ppsPaymnetInstrumentType;
        int iHashCode26 = (iHashCode25 + (paymentInstrumentTypes == null ? 0 : paymentInstrumentTypes.hashCode())) * 31;
        String str14 = this.pspName;
        int iHashCode27 = (((iHashCode26 + (str14 == null ? 0 : str14.hashCode())) * 31) + Boolean.hashCode(this.isUPILiteExpEnabled)) * 31;
        String str15 = this.receiverTitlePrefix;
        int iHashCode28 = (iHashCode27 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.poweredByLogoUrl;
        int iHashCode29 = (((((((((iHashCode28 + (str16 == null ? 0 : str16.hashCode())) * 31) + Boolean.hashCode(this.isUPILiteRiveExpEnabled)) * 31) + Boolean.hashCode(this.isTransactionTypeGV)) * 31) + Boolean.hashCode(this.isUPIRiveExpEnabled)) * 31) + this.txnChannel.hashCode()) * 31;
        String str17 = this.blntIdentifier;
        int iHashCode30 = (iHashCode29 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.backCohortValue;
        int iHashCode31 = (iHashCode30 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.backDeeplink;
        int iHashCode32 = (iHashCode31 + (str19 == null ? 0 : str19.hashCode())) * 31;
        HashMap<String, String> map2 = this.shareReceipt;
        int iHashCode33 = (iHashCode32 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.paymentSummaryCard;
        int iHashCode34 = (iHashCode33 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str20 = this.refRrn;
        int iHashCode35 = (iHashCode34 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.timestamp;
        int iHashCode36 = (iHashCode35 + (str21 == null ? 0 : str21.hashCode())) * 31;
        Integer num3 = this.verifiedMerchantLogo;
        int iHashCode37 = (iHashCode36 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str22 = this.payerLogoUrl;
        int iHashCode38 = (iHashCode37 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.errorCode;
        int iHashCode39 = (((iHashCode38 + (str23 == null ? 0 : str23.hashCode())) * 31) + Boolean.hashCode(this.isPostPaidUser)) * 31;
        MandateProcessingConfig mandateProcessingConfig = this.mandateProcessingConfig;
        int iHashCode40 = (iHashCode39 + (mandateProcessingConfig == null ? 0 : mandateProcessingConfig.hashCode())) * 31;
        PPSTransactionType pPSTransactionType = this.transactionType;
        int iHashCode41 = (iHashCode40 + (pPSTransactionType == null ? 0 : pPSTransactionType.hashCode())) * 31;
        Map<String, Object> map4 = this.paymentBreakupCard;
        return iHashCode41 + (map4 != null ? map4.hashCode() : 0);
    }

    public final boolean isPostPaidUser() {
        return this.isPostPaidUser;
    }

    public final boolean isTerminalState() {
        return this.isTerminalState;
    }

    public final boolean isTransactionTypeGV() {
        return this.isTransactionTypeGV;
    }

    public final boolean isUPILiteExpEnabled() {
        return this.isUPILiteExpEnabled;
    }

    public final boolean isUPILiteRiveExpEnabled() {
        return this.isUPILiteRiveExpEnabled;
    }

    public final boolean isUPIRiveExpEnabled() {
        return this.isUPIRiveExpEnabled;
    }

    public String toString() {
        return "PostPaymentTransactionUIDataModel(source=" + this.source + ", txnId=" + this.txnId + ", orderId=" + this.orderId + ", receiversName=" + this.receiversName + ", receiversImage=" + this.receiversImage + ", paymentCounter=" + this.paymentCounter + ", receiverInstrumentDesc=" + this.receiverInstrumentDesc + ", receiverInstrumentLogoUrl=" + this.receiverInstrumentLogoUrl + ", receiverInstrumentLogoRes=" + this.receiverInstrumentLogoRes + ", amountInInr=" + this.amountInInr + ", amountInForeignCurrency=" + this.amountInForeignCurrency + ", currency=" + this.currency + ", timeStamp=" + this.timeStamp + ", isTerminalState=" + this.isTerminalState + ", txnStatus=" + this.txnStatus + ", commentMessage=" + this.commentMessage + ", pcColorCode=" + this.pcColorCode + ", txnHeader=" + this.txnHeader + ", txnMessage=" + this.txnMessage + ", referOnPaytm=" + this.referOnPaytm + ", sfUrl=" + this.sfUrl + ", txnMeta=" + this.txnMeta + ", ctaList=" + this.ctaList + ", bottomLogos=" + this.bottomLogos + ", showReferral=" + this.showReferral + ", merchantCategory=" + this.merchantCategory + ", analyticsDataModel=" + this.analyticsDataModel + ", completeOrderId=" + this.completeOrderId + ", enableDualCardProcessing=" + this.enableDualCardProcessing + ", extraInfo=" + this.extraInfo + ", sfEventsMeta=" + this.sfEventsMeta + ", showFullSuccessAnimation=" + this.showFullSuccessAnimation + ", fullSuccessAnimationMiddlePercent=" + this.fullSuccessAnimationMiddlePercent + ", startFullSuccessAnimationFromMiddle=" + this.startFullSuccessAnimationFromMiddle + ", intTxnDetails=" + this.intTxnDetails + ", mandateInfo=" + this.mandateInfo + ", ppsPaymnetInstrumentType=" + this.ppsPaymnetInstrumentType + ", pspName=" + this.pspName + ", isUPILiteExpEnabled=" + this.isUPILiteExpEnabled + ", receiverTitlePrefix=" + this.receiverTitlePrefix + ", poweredByLogoUrl=" + this.poweredByLogoUrl + ", isUPILiteRiveExpEnabled=" + this.isUPILiteRiveExpEnabled + ", isTransactionTypeGV=" + this.isTransactionTypeGV + ", isUPIRiveExpEnabled=" + this.isUPIRiveExpEnabled + ", txnChannel=" + this.txnChannel + ", blntIdentifier=" + this.blntIdentifier + ", backCohortValue=" + this.backCohortValue + ", backDeeplink=" + this.backDeeplink + ", shareReceipt=" + this.shareReceipt + ", paymentSummaryCard=" + this.paymentSummaryCard + ", refRrn=" + this.refRrn + ", timestamp=" + this.timestamp + ", verifiedMerchantLogo=" + this.verifiedMerchantLogo + ", payerLogoUrl=" + this.payerLogoUrl + ", errorCode=" + this.errorCode + ", isPostPaidUser=" + this.isPostPaidUser + ", mandateProcessingConfig=" + this.mandateProcessingConfig + ", transactionType=" + this.transactionType + ", paymentBreakupCard=" + this.paymentBreakupCard + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.source.writeToParcel(dest, flags);
        dest.writeString(this.txnId);
        dest.writeString(this.orderId);
        dest.writeString(this.receiversName);
        dest.writeString(this.receiversImage);
        Integer num = this.paymentCounter;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.receiverInstrumentDesc);
        dest.writeString(this.receiverInstrumentLogoUrl);
        Integer num2 = this.receiverInstrumentLogoRes;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.amountInInr);
        dest.writeString(this.amountInForeignCurrency);
        dest.writeString(this.currency);
        dest.writeString(this.timeStamp);
        dest.writeInt(this.isTerminalState ? 1 : 0);
        this.txnStatus.writeToParcel(dest, flags);
        dest.writeString(this.commentMessage);
        dest.writeString(this.pcColorCode);
        dest.writeString(this.txnHeader);
        dest.writeString(this.txnMessage);
        dest.writeInt(this.referOnPaytm ? 1 : 0);
        dest.writeString(this.sfUrl);
        ArrayList<TxnMeta> arrayList = this.txnMeta;
        if (arrayList == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList.size());
            Iterator<TxnMeta> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        ArrayList<CTA> arrayList2 = this.ctaList;
        if (arrayList2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList2.size());
            Iterator<CTA> it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
        }
        dest.writeStringList(this.bottomLogos);
        Boolean bool = this.showReferral;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.merchantCategory);
        PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel = this.analyticsDataModel;
        if (postPaymentAnalyticsDataModel == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            postPaymentAnalyticsDataModel.writeToParcel(dest, flags);
        }
        dest.writeString(this.completeOrderId);
        dest.writeInt(this.enableDualCardProcessing ? 1 : 0);
        HashMap<String, String> map = this.extraInfo;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeString(entry.getValue());
            }
        }
        StoreFrontEventsMeta storeFrontEventsMeta = this.sfEventsMeta;
        if (storeFrontEventsMeta == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            storeFrontEventsMeta.writeToParcel(dest, flags);
        }
        dest.writeInt(this.showFullSuccessAnimation ? 1 : 0);
        dest.writeFloat(this.fullSuccessAnimationMiddlePercent);
        dest.writeInt(this.startFullSuccessAnimationFromMiddle ? 1 : 0);
        InternationalTxnDetails internationalTxnDetails = this.intTxnDetails;
        if (internationalTxnDetails == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            internationalTxnDetails.writeToParcel(dest, flags);
        }
        PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel = this.mandateInfo;
        if (postPaymentMandateInfoDataModel == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            postPaymentMandateInfoDataModel.writeToParcel(dest, flags);
        }
        PaymentInstrumentTypes paymentInstrumentTypes = this.ppsPaymnetInstrumentType;
        if (paymentInstrumentTypes == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            paymentInstrumentTypes.writeToParcel(dest, flags);
        }
        dest.writeString(this.pspName);
        dest.writeInt(this.isUPILiteExpEnabled ? 1 : 0);
        dest.writeString(this.receiverTitlePrefix);
        dest.writeString(this.poweredByLogoUrl);
        dest.writeInt(this.isUPILiteRiveExpEnabled ? 1 : 0);
        dest.writeInt(this.isTransactionTypeGV ? 1 : 0);
        dest.writeInt(this.isUPIRiveExpEnabled ? 1 : 0);
        this.txnChannel.writeToParcel(dest, flags);
        dest.writeString(this.blntIdentifier);
        dest.writeString(this.backCohortValue);
        dest.writeString(this.backDeeplink);
        HashMap<String, String> map2 = this.shareReceipt;
        if (map2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map2.size());
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                dest.writeString(entry2.getKey());
                dest.writeString(entry2.getValue());
            }
        }
        Map<String, Object> map3 = this.paymentSummaryCard;
        if (map3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map3.size());
            for (Map.Entry<String, Object> entry3 : map3.entrySet()) {
                dest.writeString(entry3.getKey());
                dest.writeValue(entry3.getValue());
            }
        }
        dest.writeString(this.refRrn);
        dest.writeString(this.timestamp);
        Integer num3 = this.verifiedMerchantLogo;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        dest.writeString(this.payerLogoUrl);
        dest.writeString(this.errorCode);
        dest.writeInt(this.isPostPaidUser ? 1 : 0);
        MandateProcessingConfig mandateProcessingConfig = this.mandateProcessingConfig;
        if (mandateProcessingConfig == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            mandateProcessingConfig.writeToParcel(dest, flags);
        }
        PPSTransactionType pPSTransactionType = this.transactionType;
        if (pPSTransactionType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            pPSTransactionType.writeToParcel(dest, flags);
        }
        Map<String, Object> map4 = this.paymentBreakupCard;
        if (map4 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(map4.size());
        for (Map.Entry<String, Object> entry4 : map4.entrySet()) {
            dest.writeString(entry4.getKey());
            dest.writeValue(entry4.getValue());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, null, null, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -1048576, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, null, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -2097152, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -4194304, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -8388608, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, SFMiYa.QR_KEY_BLACK, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -33554432, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -67108864, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -134217728, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -268435456, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -536870912, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -1073741824, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, Integer.MIN_VALUE, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, 134217726, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, 134217724, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, 134217720, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, 134217712, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, 134217696, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, 134217664, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, 134217600, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, 134217472, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, 134217216, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, z16, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, 134216704, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String str8, boolean z10, TransactionStatus txnStatus, String str9, String pcColorCode, String str10, String str11, boolean z11, String str12, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str13, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str14, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str15, boolean z15, String str16, String str17, boolean z16, boolean z17) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, str8, z10, txnStatus, str9, pcColorCode, str10, str11, z11, str12, arrayList, arrayList2, arrayList3, bool, str13, postPaymentAnalyticsDataModel, str14, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str15, z15, str16, str17, z16, z17, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, 134215680, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(str8, dmEsJK.tgyDMuQgQJsO);
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, z16, z17, z18, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, 134213632, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18, PPSTxnChannel txnChannel) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, z16, z17, z18, txnChannel, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, 134209536, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18, PPSTxnChannel txnChannel, String str17) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, z16, z17, z18, txnChannel, str17, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, 134201344, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18, PPSTxnChannel txnChannel, String str17, String str18) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, z16, z17, z18, txnChannel, str17, str18, null, null, null, null, null, null, null, null, false, null, null, null, 0, 134184960, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18, PPSTxnChannel txnChannel, String str17, String str18, String str19) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, z16, z17, z18, txnChannel, str17, str18, str19, null, null, null, null, null, null, null, false, null, null, null, 0, 134152192, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18, PPSTxnChannel txnChannel, String str17, String str18, String str19, HashMap<String, String> map2) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, z16, z17, z18, txnChannel, str17, str18, str19, map2, null, null, null, null, null, null, false, null, null, null, 0, 134086656, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18, PPSTxnChannel txnChannel, String str17, String str18, String str19, HashMap<String, String> map2, Map<String, ? extends Object> map3) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, z16, z17, z18, txnChannel, str17, str18, str19, map2, map3, null, null, null, null, null, false, null, null, null, 0, 133955584, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18, PPSTxnChannel txnChannel, String str17, String str18, String str19, HashMap<String, String> map2, Map<String, ? extends Object> map3, String str20) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, z16, z17, z18, txnChannel, str17, str18, str19, map2, map3, str20, null, null, null, null, false, null, null, null, 0, 133693440, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18, PPSTxnChannel txnChannel, String str17, String str18, String str19, HashMap<String, String> map2, Map<String, ? extends Object> map3, String str20, String str21) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, z16, z17, z18, txnChannel, str17, str18, str19, map2, map3, str20, str21, null, null, null, false, null, null, null, 0, 133169152, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18, PPSTxnChannel txnChannel, String str17, String str18, String str19, HashMap<String, String> map2, Map<String, ? extends Object> map3, String str20, String str21, Integer num3) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, z16, z17, z18, txnChannel, str17, str18, str19, map2, map3, str20, str21, num3, null, null, false, null, null, null, 0, 132120576, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18, PPSTxnChannel txnChannel, String str17, String str18, String str19, HashMap<String, String> map2, Map<String, ? extends Object> map3, String str20, String str21, Integer num3, String str22) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, z16, z17, z18, txnChannel, str17, str18, str19, map2, map3, str20, str21, num3, str22, null, false, null, null, null, 0, 130023424, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18, PPSTxnChannel txnChannel, String str17, String str18, String str19, HashMap<String, String> map2, Map<String, ? extends Object> map3, String str20, String str21, Integer num3, String str22, String str23) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, z16, z17, z18, txnChannel, str17, str18, str19, map2, map3, str20, str21, num3, str22, str23, false, null, null, null, 0, 125829120, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18, PPSTxnChannel txnChannel, String str17, String str18, String str19, HashMap<String, String> map2, Map<String, ? extends Object> map3, String str20, String str21, Integer num3, String str22, String str23, boolean z19) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, z16, z17, z18, txnChannel, str17, str18, str19, map2, map3, str20, str21, num3, str22, str23, z19, null, null, null, 0, 117440512, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18, PPSTxnChannel txnChannel, String str17, String str18, String str19, HashMap<String, String> map2, Map<String, ? extends Object> map3, String str20, String str21, Integer num3, String str22, String str23, boolean z19, MandateProcessingConfig mandateProcessingConfig) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, z16, z17, z18, txnChannel, str17, str18, str19, map2, map3, str20, str21, num3, str22, str23, z19, mandateProcessingConfig, null, null, 0, 100663296, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18, PPSTxnChannel txnChannel, String str17, String str18, String str19, HashMap<String, String> map2, Map<String, ? extends Object> map3, String str20, String str21, Integer num3, String str22, String str23, boolean z19, MandateProcessingConfig mandateProcessingConfig, PPSTransactionType pPSTransactionType) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, str10, z11, str11, arrayList, arrayList2, arrayList3, bool, str12, postPaymentAnalyticsDataModel, str13, z12, map, storeFrontEventsMeta, z13, f10, z14, internationalTxnDetails, postPaymentMandateInfoDataModel, paymentInstrumentTypes, str14, z15, str15, str16, z16, z17, z18, txnChannel, str17, str18, str19, map2, map3, str20, str21, num3, str22, str23, z19, mandateProcessingConfig, pPSTransactionType, null, 0, 67108864, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, boolean z11) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, str9, null, z11, null, null, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -786432, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, boolean z11) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, str8, pcColorCode, null, null, z11, null, null, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -655360, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String pcColorCode, boolean z11) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, str7, timeStamp, z10, txnStatus, null, pcColorCode, null, null, z11, null, null, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -622592, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String timeStamp, TransactionStatus txnStatus, String pcColorCode, boolean z10) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, str6, null, timeStamp, false, txnStatus, null, pcColorCode, null, null, z10, null, null, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -612352, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String timeStamp, TransactionStatus txnStatus, String pcColorCode, boolean z10) {
        this(source, str, str2, receiversName, str3, num, str4, str5, num2, amountInInr, null, null, timeStamp, false, txnStatus, null, pcColorCode, null, null, z10, null, null, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -611328, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, String amountInInr, String timeStamp, TransactionStatus txnStatus, String pcColorCode, boolean z10) {
        this(source, str, str2, receiversName, str3, num, str4, str5, null, amountInInr, null, null, timeStamp, false, txnStatus, null, pcColorCode, null, null, z10, null, null, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -611072, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String amountInInr, String timeStamp, TransactionStatus txnStatus, String pcColorCode, boolean z10) {
        this(source, str, str2, receiversName, str3, num, str4, null, null, amountInInr, null, null, timeStamp, false, txnStatus, null, pcColorCode, null, null, z10, null, null, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -610944, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String amountInInr, String timeStamp, TransactionStatus txnStatus, String pcColorCode, boolean z10) {
        this(source, str, str2, receiversName, str3, num, null, null, null, amountInInr, null, null, timeStamp, false, txnStatus, null, pcColorCode, null, null, z10, null, null, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -610880, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, String amountInInr, String timeStamp, TransactionStatus txnStatus, String pcColorCode, boolean z10) {
        this(source, str, str2, receiversName, str3, null, null, null, null, amountInInr, null, null, timeStamp, false, txnStatus, null, pcColorCode, null, null, z10, null, null, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -610848, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String amountInInr, String timeStamp, TransactionStatus txnStatus, String pcColorCode, boolean z10) {
        this(source, str, str2, receiversName, null, null, null, null, null, amountInInr, null, null, timeStamp, false, txnStatus, null, pcColorCode, null, null, z10, null, null, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -610832, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String receiversName, String amountInInr, String timeStamp, TransactionStatus txnStatus, String pcColorCode, boolean z10) {
        this(source, str, null, receiversName, null, null, null, null, null, amountInInr, null, null, timeStamp, false, txnStatus, null, pcColorCode, null, null, z10, null, null, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -610828, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String receiversName, String amountInInr, String timeStamp, TransactionStatus txnStatus, String pcColorCode, boolean z10) {
        this(source, null, null, receiversName, null, null, null, null, null, amountInInr, null, null, timeStamp, false, txnStatus, null, pcColorCode, null, null, z10, null, null, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, -610826, 134217727, null);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
    }

    public PostPaymentTransactionUIDataModel(PostPaymentSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, TransactionStatus txnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, ArrayList<TxnMeta> arrayList, ArrayList<CTA> arrayList2, ArrayList<String> arrayList3, Boolean bool, String str12, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str14, boolean z15, String str15, String str16, boolean z16, boolean z17, boolean z18, PPSTxnChannel txnChannel, String str17, String str18, String str19, HashMap<String, String> map2, Map<String, ? extends Object> map3, String str20, String str21, Integer num3, String str22, String str23, boolean z19, MandateProcessingConfig mandateProcessingConfig, PPSTransactionType pPSTransactionType, Map<String, ? extends Object> map4) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
        this.source = source;
        this.txnId = str;
        this.orderId = str2;
        this.receiversName = receiversName;
        this.receiversImage = str3;
        this.paymentCounter = num;
        this.receiverInstrumentDesc = str4;
        this.receiverInstrumentLogoUrl = str5;
        this.receiverInstrumentLogoRes = num2;
        this.amountInInr = amountInInr;
        this.amountInForeignCurrency = str6;
        this.currency = str7;
        this.timeStamp = timeStamp;
        this.isTerminalState = z10;
        this.txnStatus = txnStatus;
        this.commentMessage = str8;
        this.pcColorCode = pcColorCode;
        this.txnHeader = str9;
        this.txnMessage = str10;
        this.referOnPaytm = z11;
        this.sfUrl = str11;
        this.txnMeta = arrayList;
        this.ctaList = arrayList2;
        this.bottomLogos = arrayList3;
        this.showReferral = bool;
        this.merchantCategory = str12;
        this.analyticsDataModel = postPaymentAnalyticsDataModel;
        this.completeOrderId = str13;
        this.enableDualCardProcessing = z12;
        this.extraInfo = map;
        this.sfEventsMeta = storeFrontEventsMeta;
        this.showFullSuccessAnimation = z13;
        this.fullSuccessAnimationMiddlePercent = f10;
        this.startFullSuccessAnimationFromMiddle = z14;
        this.intTxnDetails = internationalTxnDetails;
        this.mandateInfo = postPaymentMandateInfoDataModel;
        this.ppsPaymnetInstrumentType = paymentInstrumentTypes;
        this.pspName = str14;
        this.isUPILiteExpEnabled = z15;
        this.receiverTitlePrefix = str15;
        this.poweredByLogoUrl = str16;
        this.isUPILiteRiveExpEnabled = z16;
        this.isTransactionTypeGV = z17;
        this.isUPIRiveExpEnabled = z18;
        this.txnChannel = txnChannel;
        this.blntIdentifier = str17;
        this.backCohortValue = str18;
        this.backDeeplink = str19;
        this.shareReceipt = map2;
        this.paymentSummaryCard = map3;
        this.refRrn = str20;
        this.timestamp = str21;
        this.verifiedMerchantLogo = num3;
        this.payerLogoUrl = str22;
        this.errorCode = str23;
        this.isPostPaidUser = z19;
        this.mandateProcessingConfig = mandateProcessingConfig;
        this.transactionType = pPSTransactionType;
        this.paymentBreakupCard = map4;
    }

    public /* synthetic */ PostPaymentTransactionUIDataModel(PostPaymentSourceVertical postPaymentSourceVertical, String str, String str2, String str3, String str4, Integer num, String str5, String str6, Integer num2, String str7, String str8, String str9, String str10, boolean z10, TransactionStatus transactionStatus, String str11, String str12, String str13, String str14, boolean z11, String str15, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Boolean bool, String str16, PostPaymentAnalyticsDataModel postPaymentAnalyticsDataModel, String str17, boolean z12, HashMap map, StoreFrontEventsMeta storeFrontEventsMeta, boolean z13, float f10, boolean z14, InternationalTxnDetails internationalTxnDetails, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, PaymentInstrumentTypes paymentInstrumentTypes, String str18, boolean z15, String str19, String str20, boolean z16, boolean z17, boolean z18, PPSTxnChannel pPSTxnChannel, String str21, String str22, String str23, HashMap map2, Map map3, String str24, String str25, Integer num3, String str26, String str27, boolean z19, MandateProcessingConfig mandateProcessingConfig, PPSTransactionType pPSTransactionType, Map map4, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(postPaymentSourceVertical, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : num, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : num2, str7, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str8, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str9, str10, (i10 & 8192) != 0 ? false : z10, transactionStatus, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str11, str12, (i10 & 131072) != 0 ? null : str13, (i10 & 262144) != 0 ? null : str14, z11, (i10 & 1048576) != 0 ? null : str15, (i10 & 2097152) != 0 ? null : arrayList, (i10 & 4194304) != 0 ? null : arrayList2, (i10 & 8388608) != 0 ? null : arrayList3, (i10 & 16777216) != 0 ? Boolean.FALSE : bool, (i10 & 33554432) != 0 ? null : str16, (i10 & 67108864) != 0 ? null : postPaymentAnalyticsDataModel, (i10 & 134217728) != 0 ? null : str17, (i10 & 268435456) != 0 ? false : z12, (i10 & 536870912) != 0 ? null : map, (i10 & 1073741824) != 0 ? null : storeFrontEventsMeta, (i10 & Integer.MIN_VALUE) != 0 ? false : z13, (i11 & 1) != 0 ? 0.22f : f10, (i11 & 2) != 0 ? false : z14, (i11 & 4) != 0 ? null : internationalTxnDetails, (i11 & 8) != 0 ? null : postPaymentMandateInfoDataModel, (i11 & 16) != 0 ? null : paymentInstrumentTypes, (i11 & 32) != 0 ? null : str18, (i11 & 64) != 0 ? false : z15, (i11 & 128) != 0 ? null : str19, (i11 & 256) != 0 ? null : str20, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z16, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z17, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z18, (i11 & 4096) != 0 ? PPSTxnChannel.UNKNOWN : pPSTxnChannel, (i11 & 8192) != 0 ? null : str21, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str22, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str23, (65536 & i11) != 0 ? null : map2, (i11 & 131072) != 0 ? null : map3, (i11 & 262144) != 0 ? null : str24, (524288 & i11) != 0 ? null : str25, (i11 & 1048576) != 0 ? null : num3, (i11 & 2097152) != 0 ? null : str26, (i11 & 4194304) != 0 ? null : str27, (i11 & 8388608) != 0 ? false : z19, (i11 & 16777216) != 0 ? null : mandateProcessingConfig, (i11 & 33554432) != 0 ? null : pPSTransactionType, (i11 & 67108864) != 0 ? null : map4);
    }
}
