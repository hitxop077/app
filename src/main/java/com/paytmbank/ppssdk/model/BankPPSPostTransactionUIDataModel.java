package com.paytmbank.ppssdk.model;

import M8.QeEV5ji;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSPaymentInstrumentType;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSSourceVertical;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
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
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b`\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÁ\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u001a\u001a\u00020\u0013\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\u001a\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020 \u0018\u00010\u001fj\n\u0012\u0004\u0012\u00020 \u0018\u0001`!\u0012\u001a\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001fj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`!\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010(\u001a\u00020\u0013\u0012*\u0010)\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010*j\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u0001`+\u0012\b\u0010,\u001a\u0004\u0018\u00010-\u0012\b\b\u0002\u0010.\u001a\u00020\u0013\u0012\b\b\u0002\u0010/\u001a\u000200\u0012\b\b\u0002\u00101\u001a\u00020\u0013\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000103\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000105\u0012\b\u00106\u001a\u0004\u0018\u000107¢\u0006\u0004\b8\u00109J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010q\u001a\u00020\u0005HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010s\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010BJ\u000b\u0010t\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010v\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010BJ\t\u0010w\u001a\u00020\u0005HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010z\u001a\u00020\u0005HÆ\u0003J\t\u0010{\u001a\u00020\u0013HÆ\u0003J\t\u0010|\u001a\u00020\u0015HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010~\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\n\u0010\u0081\u0001\u001a\u00020\u0013HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u001e\u0010\u0084\u0001\u001a\u0016\u0012\u0004\u0012\u00020 \u0018\u00010\u001fj\n\u0012\u0004\u0012\u00020 \u0018\u0001`!HÆ\u0003J\u001e\u0010\u0085\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001fj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`!HÆ\u0003J\u0011\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010ZJ\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010&HÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\n\u0010\u008a\u0001\u001a\u00020\u0013HÆ\u0003J.\u0010\u008b\u0001\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010*j\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u0001`+HÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010-HÆ\u0003J\n\u0010\u008d\u0001\u001a\u00020\u0013HÆ\u0003J\n\u0010\u008e\u0001\u001a\u000200HÆ\u0003J\n\u0010\u008f\u0001\u001a\u00020\u0013HÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u000103HÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u000105HÆ\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u000107HÆ\u0003Jú\u0003\u0010\u0093\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00132\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u001c\b\u0002\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020 \u0018\u00010\u001fj\n\u0012\u0004\u0012\u00020 \u0018\u0001`!2\u001c\b\u0002\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001fj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`!2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010(\u001a\u00020\u00132,\b\u0002\u0010)\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010*j\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u0001`+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\b\b\u0002\u0010.\u001a\u00020\u00132\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u00020\u00132\n\b\u0002\u00102\u001a\u0004\u0018\u0001032\n\b\u0002\u00104\u001a\u0004\u0018\u0001052\n\b\u0002\u00106\u001a\u0004\u0018\u000107HÆ\u0001¢\u0006\u0003\u0010\u0094\u0001J\u0007\u0010\u0095\u0001\u001a\u00020\nJ\u0016\u0010\u0096\u0001\u001a\u00020\u00132\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001HÖ\u0003J\n\u0010\u0099\u0001\u001a\u00020\nHÖ\u0001J\n\u0010\u009a\u0001\u001a\u00020\u0005HÖ\u0001J\u001b\u0010\u009b\u0001\u001a\u00030\u009c\u00012\b\u0010\u009d\u0001\u001a\u00030\u009e\u00012\u0007\u0010\u009f\u0001\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b>\u0010=R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010=R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b@\u0010=R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010C\u001a\u0004\bA\u0010BR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bD\u0010=R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bE\u0010=R\u0015\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010C\u001a\u0004\bF\u0010BR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bG\u0010=R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bH\u0010=R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bI\u0010=R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010=R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010KR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bN\u0010=R\u0011\u0010\u0017\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bO\u0010=R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bP\u0010=R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010=R\u0011\u0010\u001a\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\bR\u0010KR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bS\u0010=R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR%\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020 \u0018\u00010\u001fj\n\u0012\u0004\u0012\u00020 \u0018\u0001`!¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR%\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001fj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`!¢\u0006\b\n\u0000\u001a\u0004\bX\u0010WR\u0015\u0010#\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010[\u001a\u0004\bY\u0010ZR\u0013\u0010$\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010=R\u0013\u0010%\u001a\u0004\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u0013\u0010'\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b_\u0010=R\u0011\u0010(\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b(\u0010KR5\u0010)\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010*j\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u0001`+¢\u0006\b\n\u0000\u001a\u0004\b`\u0010aR\u0013\u0010,\u001a\u0004\u0018\u00010-¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u0011\u0010.\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\bd\u0010KR\u0011\u0010/\u001a\u000200¢\u0006\b\n\u0000\u001a\u0004\be\u0010fR\u0011\u00101\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\bg\u0010KR\u0013\u00102\u001a\u0004\u0018\u000103¢\u0006\b\n\u0000\u001a\u0004\bh\u0010iR\u0013\u00104\u001a\u0004\u0018\u000105¢\u0006\b\n\u0000\u001a\u0004\bj\u0010kR\u0013\u00106\u001a\u0004\u0018\u000107¢\u0006\b\n\u0000\u001a\u0004\bl\u0010m¨\u0006 \u0001"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "Landroid/os/Parcelable;", "source", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSSourceVertical;", "txnId", "", "orderId", "receiversName", "receiversImage", "paymentCounter", "", "receiverInstrumentDesc", "receiverInstrumentLogoUrl", "receiverInstrumentLogoRes", "amountInInr", "amountInForeignCurrency", PayUtility.CURRENCY, "timeStamp", "isTerminalState", "", "bankPPSTxnStatus", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;", "commentMessage", "pcColorCode", "txnHeader", "txnMessage", "referOnPaytm", "sfUrl", "bankPPSTxnMeta", "Lcom/paytmbank/ppssdk/model/BankPPSTxnMeta;", "bankPPSCTAList", "Ljava/util/ArrayList;", "Lcom/paytmbank/ppssdk/model/BankPPSCTA;", "Lkotlin/collections/ArrayList;", "bottomLogos", "showReferral", "merchantCategory", "analyticsDataModel", "Lcom/paytmbank/ppssdk/model/BankPPSPostTxnAnalyticsDataModel;", "completeOrderId", "isFdProcessing", "extraInfo", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "bankPPSSFEventsMeta", "Lcom/paytmbank/ppssdk/model/BankPPSSFEventsMeta;", "showFullSuccessAnimation", "fullSuccessAnimationMiddlePercent", "", "startFullSuccessAnimationFromMiddle", "intTxnDetails", "Lcom/paytmbank/ppssdk/model/BankPPSInternationalTxnDetails;", "mandateInfo", "Lcom/paytmbank/ppssdk/model/BankMTPPSMandateInfoDataModel;", "ppsPaymnetInstrumentType", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSPaymentInstrumentType;", "<init>", "(Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSSourceVertical;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/paytmbank/ppssdk/model/BankPPSTxnMeta;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/String;Lcom/paytmbank/ppssdk/model/BankPPSPostTxnAnalyticsDataModel;Ljava/lang/String;ZLjava/util/HashMap;Lcom/paytmbank/ppssdk/model/BankPPSSFEventsMeta;ZFZLcom/paytmbank/ppssdk/model/BankPPSInternationalTxnDetails;Lcom/paytmbank/ppssdk/model/BankMTPPSMandateInfoDataModel;Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSPaymentInstrumentType;)V", "getSource", "()Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSSourceVertical;", "getTxnId", "()Ljava/lang/String;", "getOrderId", "getReceiversName", "getReceiversImage", "getPaymentCounter", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReceiverInstrumentDesc", "getReceiverInstrumentLogoUrl", "getReceiverInstrumentLogoRes", "getAmountInInr", "getAmountInForeignCurrency", "getCurrency", "getTimeStamp", "()Z", "getBankPPSTxnStatus", "()Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;", "getCommentMessage", "getPcColorCode", "getTxnHeader", "getTxnMessage", "getReferOnPaytm", "getSfUrl", "getBankPPSTxnMeta", "()Lcom/paytmbank/ppssdk/model/BankPPSTxnMeta;", "getBankPPSCTAList", "()Ljava/util/ArrayList;", "getBottomLogos", "getShowReferral", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMerchantCategory", "getAnalyticsDataModel", "()Lcom/paytmbank/ppssdk/model/BankPPSPostTxnAnalyticsDataModel;", "getCompleteOrderId", "getExtraInfo", "()Ljava/util/HashMap;", "getBankPPSSFEventsMeta", "()Lcom/paytmbank/ppssdk/model/BankPPSSFEventsMeta;", "getShowFullSuccessAnimation", "getFullSuccessAnimationMiddlePercent", "()F", "getStartFullSuccessAnimationFromMiddle", "getIntTxnDetails", "()Lcom/paytmbank/ppssdk/model/BankPPSInternationalTxnDetails;", "getMandateInfo", "()Lcom/paytmbank/ppssdk/model/BankMTPPSMandateInfoDataModel;", "getPpsPaymnetInstrumentType", "()Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSPaymentInstrumentType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "copy", "(Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSSourceVertical;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/paytmbank/ppssdk/model/BankPPSTxnMeta;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/String;Lcom/paytmbank/ppssdk/model/BankPPSPostTxnAnalyticsDataModel;Ljava/lang/String;ZLjava/util/HashMap;Lcom/paytmbank/ppssdk/model/BankPPSSFEventsMeta;ZFZLcom/paytmbank/ppssdk/model/BankPPSInternationalTxnDetails;Lcom/paytmbank/ppssdk/model/BankMTPPSMandateInfoDataModel;Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSPaymentInstrumentType;)Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "describeContents", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankPPSPostTransactionUIDataModel implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BankPPSPostTransactionUIDataModel> CREATOR = new QeEV5ji();
    private final String amountInForeignCurrency;
    private final String amountInInr;
    private final BankPPSPostTxnAnalyticsDataModel analyticsDataModel;
    private final ArrayList<BankPPSCTA> bankPPSCTAList;
    private final BankPPSSFEventsMeta bankPPSSFEventsMeta;
    private final BankPPSTxnMeta bankPPSTxnMeta;
    private final BankPPSTxnStatus bankPPSTxnStatus;
    private final ArrayList<String> bottomLogos;
    private final String commentMessage;
    private final String completeOrderId;
    private final String currency;
    private final HashMap<String, String> extraInfo;
    private final float fullSuccessAnimationMiddlePercent;
    private final BankPPSInternationalTxnDetails intTxnDetails;
    private final boolean isFdProcessing;
    private final boolean isTerminalState;
    private final BankMTPPSMandateInfoDataModel mandateInfo;
    private final String merchantCategory;
    private final String orderId;
    private final Integer paymentCounter;
    private final String pcColorCode;
    private final BankPPSPaymentInstrumentType ppsPaymnetInstrumentType;
    private final String receiverInstrumentDesc;
    private final Integer receiverInstrumentLogoRes;
    private final String receiverInstrumentLogoUrl;
    private final String receiversImage;
    private final String receiversName;
    private final boolean referOnPaytm;
    private final String sfUrl;
    private final boolean showFullSuccessAnimation;
    private final Boolean showReferral;
    private final BankPPSSourceVertical source;
    private final boolean startFullSuccessAnimationFromMiddle;
    private final String timeStamp;
    private final String txnHeader;
    private final String txnId;
    private final String txnMessage;

    public BankPPSPostTransactionUIDataModel(BankPPSSourceVertical source, String str, String str2, String receiversName, String str3, Integer num, String str4, String str5, Integer num2, String amountInInr, String str6, String str7, String timeStamp, boolean z10, BankPPSTxnStatus bankPPSTxnStatus, String str8, String pcColorCode, String str9, String str10, boolean z11, String str11, BankPPSTxnMeta bankPPSTxnMeta, ArrayList<BankPPSCTA> arrayList, ArrayList<String> arrayList2, Boolean bool, String str12, BankPPSPostTxnAnalyticsDataModel bankPPSPostTxnAnalyticsDataModel, String str13, boolean z12, HashMap<String, String> map, BankPPSSFEventsMeta bankPPSSFEventsMeta, boolean z13, float f10, boolean z14, BankPPSInternationalTxnDetails bankPPSInternationalTxnDetails, BankMTPPSMandateInfoDataModel bankMTPPSMandateInfoDataModel, BankPPSPaymentInstrumentType bankPPSPaymentInstrumentType) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(bankPPSTxnStatus, "bankPPSTxnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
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
        this.bankPPSTxnStatus = bankPPSTxnStatus;
        this.commentMessage = str8;
        this.pcColorCode = pcColorCode;
        this.txnHeader = str9;
        this.txnMessage = str10;
        this.referOnPaytm = z11;
        this.sfUrl = str11;
        this.bankPPSTxnMeta = bankPPSTxnMeta;
        this.bankPPSCTAList = arrayList;
        this.bottomLogos = arrayList2;
        this.showReferral = bool;
        this.merchantCategory = str12;
        this.analyticsDataModel = bankPPSPostTxnAnalyticsDataModel;
        this.completeOrderId = str13;
        this.isFdProcessing = z12;
        this.extraInfo = map;
        this.bankPPSSFEventsMeta = bankPPSSFEventsMeta;
        this.showFullSuccessAnimation = z13;
        this.fullSuccessAnimationMiddlePercent = f10;
        this.startFullSuccessAnimationFromMiddle = z14;
        this.intTxnDetails = bankPPSInternationalTxnDetails;
        this.mandateInfo = bankMTPPSMandateInfoDataModel;
        this.ppsPaymnetInstrumentType = bankPPSPaymentInstrumentType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BankPPSPostTransactionUIDataModel copy$default(BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel, BankPPSSourceVertical bankPPSSourceVertical, String str, String str2, String str3, String str4, Integer num, String str5, String str6, Integer num2, String str7, String str8, String str9, String str10, boolean z10, BankPPSTxnStatus bankPPSTxnStatus, String str11, String str12, String str13, String str14, boolean z11, String str15, BankPPSTxnMeta bankPPSTxnMeta, ArrayList arrayList, ArrayList arrayList2, Boolean bool, String str16, BankPPSPostTxnAnalyticsDataModel bankPPSPostTxnAnalyticsDataModel, String str17, boolean z12, HashMap map, BankPPSSFEventsMeta bankPPSSFEventsMeta, boolean z13, float f10, boolean z14, BankPPSInternationalTxnDetails bankPPSInternationalTxnDetails, BankMTPPSMandateInfoDataModel bankMTPPSMandateInfoDataModel, BankPPSPaymentInstrumentType bankPPSPaymentInstrumentType, int i10, int i11, Object obj) {
        BankPPSPaymentInstrumentType bankPPSPaymentInstrumentType2;
        BankMTPPSMandateInfoDataModel bankMTPPSMandateInfoDataModel2;
        BankPPSSourceVertical bankPPSSourceVertical2 = (i10 & 1) != 0 ? bankPPSPostTransactionUIDataModel.source : bankPPSSourceVertical;
        String str18 = (i10 & 2) != 0 ? bankPPSPostTransactionUIDataModel.txnId : str;
        String str19 = (i10 & 4) != 0 ? bankPPSPostTransactionUIDataModel.orderId : str2;
        String str20 = (i10 & 8) != 0 ? bankPPSPostTransactionUIDataModel.receiversName : str3;
        String str21 = (i10 & 16) != 0 ? bankPPSPostTransactionUIDataModel.receiversImage : str4;
        Integer num3 = (i10 & 32) != 0 ? bankPPSPostTransactionUIDataModel.paymentCounter : num;
        String str22 = (i10 & 64) != 0 ? bankPPSPostTransactionUIDataModel.receiverInstrumentDesc : str5;
        String str23 = (i10 & 128) != 0 ? bankPPSPostTransactionUIDataModel.receiverInstrumentLogoUrl : str6;
        Integer num4 = (i10 & 256) != 0 ? bankPPSPostTransactionUIDataModel.receiverInstrumentLogoRes : num2;
        String str24 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? bankPPSPostTransactionUIDataModel.amountInInr : str7;
        String str25 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? bankPPSPostTransactionUIDataModel.amountInForeignCurrency : str8;
        String str26 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? bankPPSPostTransactionUIDataModel.currency : str9;
        String str27 = (i10 & 4096) != 0 ? bankPPSPostTransactionUIDataModel.timeStamp : str10;
        boolean z15 = (i10 & 8192) != 0 ? bankPPSPostTransactionUIDataModel.isTerminalState : z10;
        BankPPSSourceVertical bankPPSSourceVertical3 = bankPPSSourceVertical2;
        BankPPSTxnStatus bankPPSTxnStatus2 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? bankPPSPostTransactionUIDataModel.bankPPSTxnStatus : bankPPSTxnStatus;
        String str28 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? bankPPSPostTransactionUIDataModel.commentMessage : str11;
        String str29 = (i10 & 65536) != 0 ? bankPPSPostTransactionUIDataModel.pcColorCode : str12;
        String str30 = (i10 & 131072) != 0 ? bankPPSPostTransactionUIDataModel.txnHeader : str13;
        String str31 = (i10 & 262144) != 0 ? bankPPSPostTransactionUIDataModel.txnMessage : str14;
        boolean z16 = (i10 & 524288) != 0 ? bankPPSPostTransactionUIDataModel.referOnPaytm : z11;
        String str32 = (i10 & 1048576) != 0 ? bankPPSPostTransactionUIDataModel.sfUrl : str15;
        BankPPSTxnMeta bankPPSTxnMeta2 = (i10 & 2097152) != 0 ? bankPPSPostTransactionUIDataModel.bankPPSTxnMeta : bankPPSTxnMeta;
        ArrayList arrayList3 = (i10 & 4194304) != 0 ? bankPPSPostTransactionUIDataModel.bankPPSCTAList : arrayList;
        ArrayList arrayList4 = (i10 & 8388608) != 0 ? bankPPSPostTransactionUIDataModel.bottomLogos : arrayList2;
        Boolean bool2 = (i10 & 16777216) != 0 ? bankPPSPostTransactionUIDataModel.showReferral : bool;
        String str33 = (i10 & 33554432) != 0 ? bankPPSPostTransactionUIDataModel.merchantCategory : str16;
        BankPPSPostTxnAnalyticsDataModel bankPPSPostTxnAnalyticsDataModel2 = (i10 & 67108864) != 0 ? bankPPSPostTransactionUIDataModel.analyticsDataModel : bankPPSPostTxnAnalyticsDataModel;
        String str34 = (i10 & 134217728) != 0 ? bankPPSPostTransactionUIDataModel.completeOrderId : str17;
        boolean z17 = (i10 & 268435456) != 0 ? bankPPSPostTransactionUIDataModel.isFdProcessing : z12;
        HashMap map2 = (i10 & 536870912) != 0 ? bankPPSPostTransactionUIDataModel.extraInfo : map;
        BankPPSSFEventsMeta bankPPSSFEventsMeta2 = (i10 & 1073741824) != 0 ? bankPPSPostTransactionUIDataModel.bankPPSSFEventsMeta : bankPPSSFEventsMeta;
        boolean z18 = (i10 & Integer.MIN_VALUE) != 0 ? bankPPSPostTransactionUIDataModel.showFullSuccessAnimation : z13;
        float f11 = (i11 & 1) != 0 ? bankPPSPostTransactionUIDataModel.fullSuccessAnimationMiddlePercent : f10;
        boolean z19 = (i11 & 2) != 0 ? bankPPSPostTransactionUIDataModel.startFullSuccessAnimationFromMiddle : z14;
        BankPPSInternationalTxnDetails bankPPSInternationalTxnDetails2 = (i11 & 4) != 0 ? bankPPSPostTransactionUIDataModel.intTxnDetails : bankPPSInternationalTxnDetails;
        BankMTPPSMandateInfoDataModel bankMTPPSMandateInfoDataModel3 = (i11 & 8) != 0 ? bankPPSPostTransactionUIDataModel.mandateInfo : bankMTPPSMandateInfoDataModel;
        if ((i11 & 16) != 0) {
            bankMTPPSMandateInfoDataModel2 = bankMTPPSMandateInfoDataModel3;
            bankPPSPaymentInstrumentType2 = bankPPSPostTransactionUIDataModel.ppsPaymnetInstrumentType;
        } else {
            bankPPSPaymentInstrumentType2 = bankPPSPaymentInstrumentType;
            bankMTPPSMandateInfoDataModel2 = bankMTPPSMandateInfoDataModel3;
        }
        return bankPPSPostTransactionUIDataModel.copy(bankPPSSourceVertical3, str18, str19, str20, str21, num3, str22, str23, num4, str24, str25, str26, str27, z15, bankPPSTxnStatus2, str28, str29, str30, str31, z16, str32, bankPPSTxnMeta2, arrayList3, arrayList4, bool2, str33, bankPPSPostTxnAnalyticsDataModel2, str34, z17, map2, bankPPSSFEventsMeta2, z18, f11, z19, bankPPSInternationalTxnDetails2, bankMTPPSMandateInfoDataModel2, bankPPSPaymentInstrumentType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BankPPSSourceVertical getSource() {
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
    public final BankPPSTxnStatus getBankPPSTxnStatus() {
        return this.bankPPSTxnStatus;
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

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final BankPPSTxnMeta getBankPPSTxnMeta() {
        return this.bankPPSTxnMeta;
    }

    public final ArrayList<BankPPSCTA> component23() {
        return this.bankPPSCTAList;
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
    public final BankPPSPostTxnAnalyticsDataModel getAnalyticsDataModel() {
        return this.analyticsDataModel;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getCompleteOrderId() {
        return this.completeOrderId;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final boolean getIsFdProcessing() {
        return this.isFdProcessing;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    public final HashMap<String, String> component30() {
        return this.extraInfo;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final BankPPSSFEventsMeta getBankPPSSFEventsMeta() {
        return this.bankPPSSFEventsMeta;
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
    public final BankPPSInternationalTxnDetails getIntTxnDetails() {
        return this.intTxnDetails;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final BankMTPPSMandateInfoDataModel getMandateInfo() {
        return this.mandateInfo;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final BankPPSPaymentInstrumentType getPpsPaymnetInstrumentType() {
        return this.ppsPaymnetInstrumentType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReceiversName() {
        return this.receiversName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReceiversImage() {
        return this.receiversImage;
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

    public final BankPPSPostTransactionUIDataModel copy(BankPPSSourceVertical source, String txnId, String orderId, String receiversName, String receiversImage, Integer paymentCounter, String receiverInstrumentDesc, String receiverInstrumentLogoUrl, Integer receiverInstrumentLogoRes, String amountInInr, String amountInForeignCurrency, String currency, String timeStamp, boolean isTerminalState, BankPPSTxnStatus bankPPSTxnStatus, String commentMessage, String pcColorCode, String txnHeader, String txnMessage, boolean referOnPaytm, String sfUrl, BankPPSTxnMeta bankPPSTxnMeta, ArrayList<BankPPSCTA> bankPPSCTAList, ArrayList<String> bottomLogos, Boolean showReferral, String merchantCategory, BankPPSPostTxnAnalyticsDataModel analyticsDataModel, String completeOrderId, boolean isFdProcessing, HashMap<String, String> extraInfo, BankPPSSFEventsMeta bankPPSSFEventsMeta, boolean showFullSuccessAnimation, float fullSuccessAnimationMiddlePercent, boolean startFullSuccessAnimationFromMiddle, BankPPSInternationalTxnDetails intTxnDetails, BankMTPPSMandateInfoDataModel mandateInfo, BankPPSPaymentInstrumentType ppsPaymnetInstrumentType) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(receiversName, "receiversName");
        Intrinsics.checkNotNullParameter(amountInInr, "amountInInr");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(bankPPSTxnStatus, "bankPPSTxnStatus");
        Intrinsics.checkNotNullParameter(pcColorCode, "pcColorCode");
        return new BankPPSPostTransactionUIDataModel(source, txnId, orderId, receiversName, receiversImage, paymentCounter, receiverInstrumentDesc, receiverInstrumentLogoUrl, receiverInstrumentLogoRes, amountInInr, amountInForeignCurrency, currency, timeStamp, isTerminalState, bankPPSTxnStatus, commentMessage, pcColorCode, txnHeader, txnMessage, referOnPaytm, sfUrl, bankPPSTxnMeta, bankPPSCTAList, bottomLogos, showReferral, merchantCategory, analyticsDataModel, completeOrderId, isFdProcessing, extraInfo, bankPPSSFEventsMeta, showFullSuccessAnimation, fullSuccessAnimationMiddlePercent, startFullSuccessAnimationFromMiddle, intTxnDetails, mandateInfo, ppsPaymnetInstrumentType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankPPSPostTransactionUIDataModel)) {
            return false;
        }
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = (BankPPSPostTransactionUIDataModel) other;
        return this.source == bankPPSPostTransactionUIDataModel.source && Intrinsics.areEqual(this.txnId, bankPPSPostTransactionUIDataModel.txnId) && Intrinsics.areEqual(this.orderId, bankPPSPostTransactionUIDataModel.orderId) && Intrinsics.areEqual(this.receiversName, bankPPSPostTransactionUIDataModel.receiversName) && Intrinsics.areEqual(this.receiversImage, bankPPSPostTransactionUIDataModel.receiversImage) && Intrinsics.areEqual(this.paymentCounter, bankPPSPostTransactionUIDataModel.paymentCounter) && Intrinsics.areEqual(this.receiverInstrumentDesc, bankPPSPostTransactionUIDataModel.receiverInstrumentDesc) && Intrinsics.areEqual(this.receiverInstrumentLogoUrl, bankPPSPostTransactionUIDataModel.receiverInstrumentLogoUrl) && Intrinsics.areEqual(this.receiverInstrumentLogoRes, bankPPSPostTransactionUIDataModel.receiverInstrumentLogoRes) && Intrinsics.areEqual(this.amountInInr, bankPPSPostTransactionUIDataModel.amountInInr) && Intrinsics.areEqual(this.amountInForeignCurrency, bankPPSPostTransactionUIDataModel.amountInForeignCurrency) && Intrinsics.areEqual(this.currency, bankPPSPostTransactionUIDataModel.currency) && Intrinsics.areEqual(this.timeStamp, bankPPSPostTransactionUIDataModel.timeStamp) && this.isTerminalState == bankPPSPostTransactionUIDataModel.isTerminalState && this.bankPPSTxnStatus == bankPPSPostTransactionUIDataModel.bankPPSTxnStatus && Intrinsics.areEqual(this.commentMessage, bankPPSPostTransactionUIDataModel.commentMessage) && Intrinsics.areEqual(this.pcColorCode, bankPPSPostTransactionUIDataModel.pcColorCode) && Intrinsics.areEqual(this.txnHeader, bankPPSPostTransactionUIDataModel.txnHeader) && Intrinsics.areEqual(this.txnMessage, bankPPSPostTransactionUIDataModel.txnMessage) && this.referOnPaytm == bankPPSPostTransactionUIDataModel.referOnPaytm && Intrinsics.areEqual(this.sfUrl, bankPPSPostTransactionUIDataModel.sfUrl) && Intrinsics.areEqual(this.bankPPSTxnMeta, bankPPSPostTransactionUIDataModel.bankPPSTxnMeta) && Intrinsics.areEqual(this.bankPPSCTAList, bankPPSPostTransactionUIDataModel.bankPPSCTAList) && Intrinsics.areEqual(this.bottomLogos, bankPPSPostTransactionUIDataModel.bottomLogos) && Intrinsics.areEqual(this.showReferral, bankPPSPostTransactionUIDataModel.showReferral) && Intrinsics.areEqual(this.merchantCategory, bankPPSPostTransactionUIDataModel.merchantCategory) && Intrinsics.areEqual(this.analyticsDataModel, bankPPSPostTransactionUIDataModel.analyticsDataModel) && Intrinsics.areEqual(this.completeOrderId, bankPPSPostTransactionUIDataModel.completeOrderId) && this.isFdProcessing == bankPPSPostTransactionUIDataModel.isFdProcessing && Intrinsics.areEqual(this.extraInfo, bankPPSPostTransactionUIDataModel.extraInfo) && Intrinsics.areEqual(this.bankPPSSFEventsMeta, bankPPSPostTransactionUIDataModel.bankPPSSFEventsMeta) && this.showFullSuccessAnimation == bankPPSPostTransactionUIDataModel.showFullSuccessAnimation && Float.compare(this.fullSuccessAnimationMiddlePercent, bankPPSPostTransactionUIDataModel.fullSuccessAnimationMiddlePercent) == 0 && this.startFullSuccessAnimationFromMiddle == bankPPSPostTransactionUIDataModel.startFullSuccessAnimationFromMiddle && Intrinsics.areEqual(this.intTxnDetails, bankPPSPostTransactionUIDataModel.intTxnDetails) && Intrinsics.areEqual(this.mandateInfo, bankPPSPostTransactionUIDataModel.mandateInfo) && this.ppsPaymnetInstrumentType == bankPPSPostTransactionUIDataModel.ppsPaymnetInstrumentType;
    }

    public final String getAmountInForeignCurrency() {
        return this.amountInForeignCurrency;
    }

    public final String getAmountInInr() {
        return this.amountInInr;
    }

    public final BankPPSPostTxnAnalyticsDataModel getAnalyticsDataModel() {
        return this.analyticsDataModel;
    }

    public final ArrayList<BankPPSCTA> getBankPPSCTAList() {
        return this.bankPPSCTAList;
    }

    public final BankPPSSFEventsMeta getBankPPSSFEventsMeta() {
        return this.bankPPSSFEventsMeta;
    }

    public final BankPPSTxnMeta getBankPPSTxnMeta() {
        return this.bankPPSTxnMeta;
    }

    public final BankPPSTxnStatus getBankPPSTxnStatus() {
        return this.bankPPSTxnStatus;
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

    public final String getCurrency() {
        return this.currency;
    }

    public final HashMap<String, String> getExtraInfo() {
        return this.extraInfo;
    }

    public final float getFullSuccessAnimationMiddlePercent() {
        return this.fullSuccessAnimationMiddlePercent;
    }

    public final BankPPSInternationalTxnDetails getIntTxnDetails() {
        return this.intTxnDetails;
    }

    public final BankMTPPSMandateInfoDataModel getMandateInfo() {
        return this.mandateInfo;
    }

    public final String getMerchantCategory() {
        return this.merchantCategory;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final Integer getPaymentCounter() {
        return this.paymentCounter;
    }

    public final String getPcColorCode() {
        return this.pcColorCode;
    }

    public final BankPPSPaymentInstrumentType getPpsPaymnetInstrumentType() {
        return this.ppsPaymnetInstrumentType;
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

    public final String getReceiversImage() {
        return this.receiversImage;
    }

    public final String getReceiversName() {
        return this.receiversName;
    }

    public final boolean getReferOnPaytm() {
        return this.referOnPaytm;
    }

    public final String getSfUrl() {
        return this.sfUrl;
    }

    public final boolean getShowFullSuccessAnimation() {
        return this.showFullSuccessAnimation;
    }

    public final Boolean getShowReferral() {
        return this.showReferral;
    }

    public final BankPPSSourceVertical getSource() {
        return this.source;
    }

    public final boolean getStartFullSuccessAnimationFromMiddle() {
        return this.startFullSuccessAnimationFromMiddle;
    }

    public final String getTimeStamp() {
        return this.timeStamp;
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

    public int hashCode() {
        int iHashCode = this.source.hashCode() * 31;
        String str = this.txnId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.orderId;
        int iHashCode3 = (this.receiversName.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.receiversImage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.paymentCounter;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.receiverInstrumentDesc;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.receiverInstrumentLogoUrl;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.receiverInstrumentLogoRes;
        int iHashCode8 = (this.amountInInr.hashCode() + ((iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31)) * 31;
        String str6 = this.amountInForeignCurrency;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.currency;
        int iHashCode10 = (this.bankPPSTxnStatus.hashCode() + ((Boolean.hashCode(this.isTerminalState) + ((this.timeStamp.hashCode() + ((iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31)) * 31)) * 31)) * 31;
        String str8 = this.commentMessage;
        int iHashCode11 = (this.pcColorCode.hashCode() + ((iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31)) * 31;
        String str9 = this.txnHeader;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.txnMessage;
        int iHashCode13 = (Boolean.hashCode(this.referOnPaytm) + ((iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31)) * 31;
        String str11 = this.sfUrl;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        BankPPSTxnMeta bankPPSTxnMeta = this.bankPPSTxnMeta;
        int iHashCode15 = (iHashCode14 + (bankPPSTxnMeta == null ? 0 : bankPPSTxnMeta.hashCode())) * 31;
        ArrayList<BankPPSCTA> arrayList = this.bankPPSCTAList;
        int iHashCode16 = (iHashCode15 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.bottomLogos;
        int iHashCode17 = (iHashCode16 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        Boolean bool = this.showReferral;
        int iHashCode18 = (iHashCode17 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str12 = this.merchantCategory;
        int iHashCode19 = (iHashCode18 + (str12 == null ? 0 : str12.hashCode())) * 31;
        BankPPSPostTxnAnalyticsDataModel bankPPSPostTxnAnalyticsDataModel = this.analyticsDataModel;
        int iHashCode20 = (iHashCode19 + (bankPPSPostTxnAnalyticsDataModel == null ? 0 : bankPPSPostTxnAnalyticsDataModel.hashCode())) * 31;
        String str13 = this.completeOrderId;
        int iHashCode21 = (Boolean.hashCode(this.isFdProcessing) + ((iHashCode20 + (str13 == null ? 0 : str13.hashCode())) * 31)) * 31;
        HashMap<String, String> map = this.extraInfo;
        int iHashCode22 = (iHashCode21 + (map == null ? 0 : map.hashCode())) * 31;
        BankPPSSFEventsMeta bankPPSSFEventsMeta = this.bankPPSSFEventsMeta;
        int iHashCode23 = (Boolean.hashCode(this.startFullSuccessAnimationFromMiddle) + ((Float.hashCode(this.fullSuccessAnimationMiddlePercent) + ((Boolean.hashCode(this.showFullSuccessAnimation) + ((iHashCode22 + (bankPPSSFEventsMeta == null ? 0 : bankPPSSFEventsMeta.hashCode())) * 31)) * 31)) * 31)) * 31;
        BankPPSInternationalTxnDetails bankPPSInternationalTxnDetails = this.intTxnDetails;
        int iHashCode24 = (iHashCode23 + (bankPPSInternationalTxnDetails == null ? 0 : bankPPSInternationalTxnDetails.hashCode())) * 31;
        BankMTPPSMandateInfoDataModel bankMTPPSMandateInfoDataModel = this.mandateInfo;
        int iHashCode25 = (iHashCode24 + (bankMTPPSMandateInfoDataModel == null ? 0 : bankMTPPSMandateInfoDataModel.hashCode())) * 31;
        BankPPSPaymentInstrumentType bankPPSPaymentInstrumentType = this.ppsPaymnetInstrumentType;
        return iHashCode25 + (bankPPSPaymentInstrumentType != null ? bankPPSPaymentInstrumentType.hashCode() : 0);
    }

    public final boolean isFdProcessing() {
        return this.isFdProcessing;
    }

    public final boolean isTerminalState() {
        return this.isTerminalState;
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
        this.bankPPSTxnStatus.writeToParcel(dest, flags);
        dest.writeString(this.commentMessage);
        dest.writeString(this.pcColorCode);
        dest.writeString(this.txnHeader);
        dest.writeString(this.txnMessage);
        dest.writeInt(this.referOnPaytm ? 1 : 0);
        dest.writeString(this.sfUrl);
        BankPPSTxnMeta bankPPSTxnMeta = this.bankPPSTxnMeta;
        if (bankPPSTxnMeta == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankPPSTxnMeta.writeToParcel(dest, flags);
        }
        ArrayList<BankPPSCTA> arrayList = this.bankPPSCTAList;
        if (arrayList == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList.size());
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                BankPPSCTA bankPPSCTA = arrayList.get(i10);
                i10++;
                bankPPSCTA.writeToParcel(dest, flags);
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
        BankPPSPostTxnAnalyticsDataModel bankPPSPostTxnAnalyticsDataModel = this.analyticsDataModel;
        if (bankPPSPostTxnAnalyticsDataModel == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankPPSPostTxnAnalyticsDataModel.writeToParcel(dest, flags);
        }
        dest.writeString(this.completeOrderId);
        dest.writeInt(this.isFdProcessing ? 1 : 0);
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
        BankPPSSFEventsMeta bankPPSSFEventsMeta = this.bankPPSSFEventsMeta;
        if (bankPPSSFEventsMeta == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankPPSSFEventsMeta.writeToParcel(dest, flags);
        }
        dest.writeInt(this.showFullSuccessAnimation ? 1 : 0);
        dest.writeFloat(this.fullSuccessAnimationMiddlePercent);
        dest.writeInt(this.startFullSuccessAnimationFromMiddle ? 1 : 0);
        BankPPSInternationalTxnDetails bankPPSInternationalTxnDetails = this.intTxnDetails;
        if (bankPPSInternationalTxnDetails == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankPPSInternationalTxnDetails.writeToParcel(dest, flags);
        }
        BankMTPPSMandateInfoDataModel bankMTPPSMandateInfoDataModel = this.mandateInfo;
        if (bankMTPPSMandateInfoDataModel == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankMTPPSMandateInfoDataModel.writeToParcel(dest, flags);
        }
        BankPPSPaymentInstrumentType bankPPSPaymentInstrumentType = this.ppsPaymnetInstrumentType;
        if (bankPPSPaymentInstrumentType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bankPPSPaymentInstrumentType.writeToParcel(dest, flags);
        }
    }

    public String toString() {
        return "BankPPSPostTransactionUIDataModel(source=" + this.source + ", txnId=" + this.txnId + ", orderId=" + this.orderId + ", receiversName=" + this.receiversName + ", receiversImage=" + this.receiversImage + ", paymentCounter=" + this.paymentCounter + ", receiverInstrumentDesc=" + this.receiverInstrumentDesc + ", receiverInstrumentLogoUrl=" + this.receiverInstrumentLogoUrl + ", receiverInstrumentLogoRes=" + this.receiverInstrumentLogoRes + ", amountInInr=" + this.amountInInr + ", amountInForeignCurrency=" + this.amountInForeignCurrency + ", currency=" + this.currency + ", timeStamp=" + this.timeStamp + ", isTerminalState=" + this.isTerminalState + ", bankPPSTxnStatus=" + this.bankPPSTxnStatus + ", commentMessage=" + this.commentMessage + ", pcColorCode=" + this.pcColorCode + ", txnHeader=" + this.txnHeader + lLImZ.wyXuB + this.txnMessage + ", referOnPaytm=" + this.referOnPaytm + ", sfUrl=" + this.sfUrl + ", bankPPSTxnMeta=" + this.bankPPSTxnMeta + ", bankPPSCTAList=" + this.bankPPSCTAList + ", bottomLogos=" + this.bottomLogos + ", showReferral=" + this.showReferral + ", merchantCategory=" + this.merchantCategory + ", analyticsDataModel=" + this.analyticsDataModel + ", completeOrderId=" + this.completeOrderId + ", isFdProcessing=" + this.isFdProcessing + ", extraInfo=" + this.extraInfo + ", bankPPSSFEventsMeta=" + this.bankPPSSFEventsMeta + ", showFullSuccessAnimation=" + this.showFullSuccessAnimation + ", fullSuccessAnimationMiddlePercent=" + this.fullSuccessAnimationMiddlePercent + ", startFullSuccessAnimationFromMiddle=" + this.startFullSuccessAnimationFromMiddle + ", intTxnDetails=" + this.intTxnDetails + ", mandateInfo=" + this.mandateInfo + ", ppsPaymnetInstrumentType=" + this.ppsPaymnetInstrumentType + ")";
    }

    public /* synthetic */ BankPPSPostTransactionUIDataModel(BankPPSSourceVertical bankPPSSourceVertical, String str, String str2, String str3, String str4, Integer num, String str5, String str6, Integer num2, String str7, String str8, String str9, String str10, boolean z10, BankPPSTxnStatus bankPPSTxnStatus, String str11, String str12, String str13, String str14, boolean z11, String str15, BankPPSTxnMeta bankPPSTxnMeta, ArrayList arrayList, ArrayList arrayList2, Boolean bool, String str16, BankPPSPostTxnAnalyticsDataModel bankPPSPostTxnAnalyticsDataModel, String str17, boolean z12, HashMap map, BankPPSSFEventsMeta bankPPSSFEventsMeta, boolean z13, float f10, boolean z14, BankPPSInternationalTxnDetails bankPPSInternationalTxnDetails, BankMTPPSMandateInfoDataModel bankMTPPSMandateInfoDataModel, BankPPSPaymentInstrumentType bankPPSPaymentInstrumentType, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bankPPSSourceVertical, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, str3, str4, num, str5, str6, num2, str7, str8, str9, str10, (i10 & 8192) != 0 ? false : z10, bankPPSTxnStatus, str11, str12, str13, str14, z11, str15, bankPPSTxnMeta, arrayList, arrayList2, (16777216 & i10) != 0 ? Boolean.FALSE : bool, (33554432 & i10) != 0 ? null : str16, (67108864 & i10) != 0 ? null : bankPPSPostTxnAnalyticsDataModel, (134217728 & i10) != 0 ? null : str17, (268435456 & i10) != 0 ? false : z12, map, bankPPSSFEventsMeta, (i10 & Integer.MIN_VALUE) != 0 ? false : z13, (i11 & 1) != 0 ? 0.22f : f10, (i11 & 2) != 0 ? false : z14, (i11 & 4) != 0 ? null : bankPPSInternationalTxnDetails, (i11 & 8) != 0 ? null : bankMTPPSMandateInfoDataModel, bankPPSPaymentInstrumentType);
    }
}
