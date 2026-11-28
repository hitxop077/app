package com.paytmbank.bankmt;

import android.content.Context;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.ppssdk.model.BankPPSCTA;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSPostTxnAnalyticsDataModel;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAAction;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTATheme;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAType;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSSourceVertical;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSUITheme;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: renamed from: com.paytmbank.bankmt.FjjWA4N, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\bT\b\u0086\b\u0018\u00002\u00020\u0001BÅ\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\r\u0012\b\b\u0002\u0010\u0018\u001a\u00020\r\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001c\u001a\u00020\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001e\u001a\u00020\r\u0012\b\b\u0002\u0010\u001f\u001a\u00020\r\u0012\b\b\u0002\u0010 \u001a\u00020\r\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\"\u001a\u00020\r\u0012\b\b\u0002\u0010#\u001a\u00020\r\u0012\b\b\u0002\u0010%\u001a\u00020$\u0012\b\b\u0002\u0010&\u001a\u00020\r\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010(\u001a\u00020\r\u0012\b\b\u0002\u0010)\u001a\u00020\r\u0012\b\b\u0002\u0010*\u001a\u00020\r\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010.\u001a\u00020\r\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u00105\u001a\u00020\r\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u00108\u001a\u00020\r\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010;\u001a\u00020\r\u0012\b\b\u0002\u0010<\u001a\u00020\r¢\u0006\u0004\b=\u0010>J3\u0010F\u001a\u0016\u0012\u0004\u0012\u00020D\u0018\u00010Cj\n\u0012\u0004\u0012\u00020D\u0018\u0001`E2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bF\u0010GJ7\u0010F\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020Hj\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002`I2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bF\u0010JJ\u0019\u0010L\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u00020?H\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010L\u001a\u00020\u00022\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bL\u0010NJ!\u0010L\u001a\u0004\u0018\u00010\u00022\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bL\u0010OJ\u0017\u0010F\u001a\u00020\u00022\u0006\u0010K\u001a\u00020?H\u0002¢\u0006\u0004\bF\u0010MJ\u000f\u0010P\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bR\u0010QJ\u000f\u0010S\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bS\u0010QJ\u000f\u0010T\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bT\u0010QJ\u000f\u0010U\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bU\u0010QJO\u0010F\u001a\u00020]2\u0006\u0010W\u001a\u00020V2\u0016\u0010X\u001a\u0012\u0012\u0004\u0012\u00020\u00020Cj\b\u0012\u0004\u0012\u00020\u0002`E2\b\b\u0002\u0010Y\u001a\u00020\u00022\u0006\u0010Z\u001a\u00020\r2\u0006\u0010\\\u001a\u00020[2\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bF\u0010^J\u0010\u0010_\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b_\u0010QJ\u0010\u0010`\u001a\u00020+HÖ\u0001¢\u0006\u0004\b`\u0010aJ\u001a\u0010d\u001a\u00020\r2\b\u0010c\u001a\u0004\u0018\u00010bHÖ\u0003¢\u0006\u0004\bd\u0010eR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010f\u001a\u0004\bg\u0010Q\"\u0004\bh\u0010iR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010f\u001a\u0004\bj\u0010Q\"\u0004\bk\u0010iR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bl\u0010f\u001a\u0004\bm\u0010Q\"\u0004\bn\u0010iR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010f\u001a\u0004\bF\u0010Q\"\u0004\bL\u0010iR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010f\u001a\u0004\bL\u0010Q\"\u0004\bP\u0010iR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bo\u0010f\u001a\u0004\bp\u0010Q\"\u0004\bq\u0010iR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\br\u0010f\u001a\u0004\bs\u0010Q\"\u0004\bt\u0010iR$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bj\u0010f\u001a\u0004\bu\u0010Q\"\u0004\bv\u0010iR$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010f\u001a\u0004\bw\u0010Q\"\u0004\bp\u0010iR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010f\u001a\u0004\bx\u0010Q\"\u0004\bU\u0010iR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bk\u0010y\u001a\u0004\b\u000e\u0010z\"\u0004\bp\u0010{R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bp\u0010f\u001a\u0004\bo\u0010Q\"\u0004\bj\u0010iR\"\u0010\u0010\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bg\u0010y\u001a\u0004\b|\u0010z\"\u0004\bP\u0010{R+\u0010\u0013\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\b}\u0010~\u001a\u0004\bq\u0010\u007f\"\u0005\bF\u0010\u0080\u0001R#\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\bu\u0010y\u001a\u0005\b\u0081\u0001\u0010z\"\u0004\bR\u0010{R&\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\bq\u0010f\u001a\u0005\b\u0082\u0001\u0010Q\"\u0005\b\u0083\u0001\u0010iR%\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\bh\u0010f\u001a\u0005\b\u0084\u0001\u0010Q\"\u0004\b|\u0010iR\"\u0010\u0017\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010y\u001a\u0004\b\u0017\u0010z\"\u0004\bU\u0010{R#\u0010\u0018\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0005\b\u0083\u0001\u0010y\u001a\u0004\b\u0018\u0010z\"\u0004\bq\u0010{R#\u0010\u0019\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\bv\u0010y\u001a\u0005\b\u0085\u0001\u0010z\"\u0004\bk\u0010{R&\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0005\b\u0086\u0001\u0010f\u001a\u0005\b\u0087\u0001\u0010Q\"\u0004\b}\u0010iR%\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\b|\u0010f\u001a\u0005\b\u0088\u0001\u0010Q\"\u0004\bg\u0010iR#\u0010\u001c\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0005\b\u0089\u0001\u0010y\u001a\u0004\b\u001c\u0010z\"\u0004\bL\u0010{R%\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\bn\u0010f\u001a\u0004\bh\u0010Q\"\u0005\b\u0086\u0001\u0010iR#\u0010\u001e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0005\b\u0081\u0001\u0010y\u001a\u0004\b\u001e\u0010z\"\u0004\bS\u0010{R#\u0010\u001f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0005\b\u0085\u0001\u0010y\u001a\u0004\b\u001f\u0010z\"\u0004\bv\u0010{R#\u0010 \u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0005\b\u008a\u0001\u0010y\u001a\u0004\b \u0010z\"\u0004\bh\u0010{R&\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0005\b\u008b\u0001\u0010f\u001a\u0004\bv\u0010Q\"\u0005\b\u0089\u0001\u0010iR$\u0010\"\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0005\b\u008c\u0001\u0010y\u001a\u0005\b\u0086\u0001\u0010z\"\u0004\bF\u0010{R$\u0010#\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0005\b\u008d\u0001\u0010y\u001a\u0005\b\u008b\u0001\u0010z\"\u0004\bu\u0010{R'\u0010%\u001a\u00020$8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\b\u008e\u0001\u0010\u008d\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0005\bF\u0010\u0091\u0001R#\u0010&\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0005\b\u0092\u0001\u0010y\u001a\u0004\b&\u0010z\"\u0004\bT\u0010{R&\u0010'\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0005\b\u0093\u0001\u0010f\u001a\u0005\b\u0094\u0001\u0010Q\"\u0004\br\u0010iR$\u0010(\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0005\b\u0095\u0001\u0010y\u001a\u0005\b\u0089\u0001\u0010z\"\u0004\bo\u0010{R#\u0010)\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0005\b\u0096\u0001\u0010y\u001a\u0004\b)\u0010z\"\u0004\br\u0010{R#\u0010*\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0005\b\u0097\u0001\u0010y\u001a\u0004\bn\u0010z\"\u0004\bj\u0010{R)\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0005\bF\u0010\u009c\u0001R%\u0010-\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0005\b\u009d\u0001\u0010f\u001a\u0004\bk\u0010Q\"\u0004\bu\u0010iR#\u0010.\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0005\b\u009e\u0001\u0010y\u001a\u0004\b.\u0010z\"\u0004\bl\u0010{R%\u0010/\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0005\b\u009f\u0001\u0010f\u001a\u0004\bl\u0010Q\"\u0004\bT\u0010iR)\u00101\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b\u0083\u0001\u0010¢\u0001\"\u0005\bF\u0010£\u0001R)\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0005\bF\u0010¨\u0001R&\u00104\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0005\b©\u0001\u0010f\u001a\u0005\bª\u0001\u0010Q\"\u0004\bo\u0010iR$\u00105\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0005\b«\u0001\u0010y\u001a\u0005\b\u008a\u0001\u0010z\"\u0004\b}\u0010{R%\u00106\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0005\b¬\u0001\u0010f\u001a\u0004\b}\u0010Q\"\u0004\bS\u0010iR%\u00107\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0005\b\u00ad\u0001\u0010f\u001a\u0004\br\u0010Q\"\u0004\bR\u0010iR$\u00108\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0005\b®\u0001\u0010y\u001a\u0004\b8\u0010z\"\u0005\b¯\u0001\u0010{R&\u00109\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0005\b°\u0001\u0010f\u001a\u0005\b±\u0001\u0010Q\"\u0004\bF\u0010iR&\u0010:\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b²\u0001\u0010f\u001a\u0005\b³\u0001\u0010Q\"\u0004\bl\u0010iR%\u0010;\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b´\u0001\u0010y\u001a\u0005\b\u008c\u0001\u0010z\"\u0005\b\u0083\u0001\u0010{R#\u0010<\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0005\bµ\u0001\u0010y\u001a\u0004\b<\u0010z\"\u0004\bg\u0010{¨\u0006¶\u0001"}, d2 = {"Lcom/paytmbank/bankmt/FjjWA4N;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "", "phoneNumber", "name", "verifiedName", "amount", "comment", "paymentMode", ScanNPayPaymentsConstants.KEY_TAGLINE, "refId", "orderId", "mid", "", "isOfflinePG", "merchantLogo", "isBackPressOfflinePG", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "response", "isFromMobileNumber", "qrScanTime", "suggestedInstrument", "isFromRecent", "isSingleApi", "isLinkBasedPayment", "pageLoadType", "pageLoadTime", "isAmountAlreadyPresent", p497q7.SFMiYa.SP_SCAN_RESULT, "isStaticQrRepeatPaymentEligible", "isUpiInstant", "isStaticQr", AddMoneyConstants.KEY_UID, "isAddNdPayRecentPayMode", "isPcf", "", "pcfAmount", "isEmi", "emiMessage", "isFromAppEvoke", "isFromChat", "isFromDeeplink", "", "launchFrom", "payResponse", "isAutoFlashTxn", "deductedFromText", "Lcom/paytmbank/bankmt/FtzTzIH2;", "txnInfo", "", "txnStartTimestamp", "displayHexCode", "isOnlyMidFlow", "qrCodeId", "merchantVPA", "isMerchantTxnIDPresent", p524r4.HicDZW.KEY_ACC_REF_ID, "bankLogoURL", "isUPICC", "isOfflineUpiDeeplink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLnet/one97/paytm/common/entity/IJRDataModel;ZLjava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZZLjava/lang/String;ZZDZLjava/lang/String;ZZZLjava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;Lcom/paytmbank/bankmt/FtzTzIH2;Ljava/lang/Long;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZZ)V", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;", "status", "Landroid/content/Context;", "context", "Ljava/util/ArrayList;", "Lcom/paytmbank/ppssdk/model/BankPPSCTA;", "Lkotlin/collections/ArrayList;", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;Landroid/content/Context;)Ljava/util/ArrayList;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Landroid/content/Context;)Ljava/util/HashMap;", "txnStatus", "b", "(Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;)Ljava/lang/String;", "(Landroid/content/Context;)Ljava/lang/String;", "(Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;Landroid/content/Context;)Ljava/lang/String;", "d", "()Ljava/lang/String;", "i", "r", "e", "j", "Lcom/paytmbank/bankmt/S104V;", "state", "bottomListLogos", "sourcePos", "isLottieAnimationEnabled", "", "lottieAnimationProgressPercentage", "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "(Lcom/paytmbank/bankmt/S104V;Ljava/util/ArrayList;Ljava/lang/String;ZFLandroid/content/Context;)Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "q", "(Ljava/lang/String;)V", "h", "k", "c", "getVerifiedName", "x", "f", "l", "p", "g", "getTagline", "setTagline", "o", "t", "getOrderId", "getMid", "Z", "()Z", "(Z)V", "v", "n", "Lnet/one97/paytm/common/entity/IJRDataModel;", "()Lnet/one97/paytm/common/entity/IJRDataModel;", "(Lnet/one97/paytm/common/entity/IJRDataModel;)V", "y", "getQrScanTime", "s", "getSuggestedInstrument", "z", "u", "getPageLoadType", "getPageLoadTime", "w", PaymentBankConstants.EXTRA_ALL_SLFD, "B", p497q7.SFMiYa.CREDIT_BANK, p497q7.SFMiYa.DEBIT_BANK, "E", "getPcfAmount", "()D", "(D)V", "F", "G", "getEmiMessage", "H", "I", "J", "K", "Ljava/lang/Integer;", "getLaunchFrom", "()Ljava/lang/Integer;", "(Ljava/lang/Integer;)V", "L", "M", "N", "O", "Lcom/paytmbank/bankmt/FtzTzIH2;", "()Lcom/paytmbank/bankmt/FtzTzIH2;", "(Lcom/paytmbank/bankmt/FtzTzIH2;)V", "P", "Ljava/lang/Long;", "getTxnStartTimestamp", "()Ljava/lang/Long;", "(Ljava/lang/Long;)V", "Q", "getDisplayHexCode", "R", "S", "T", "U", "setMerchantTxnIDPresent", "V", "getAccRefId", "W", "getBankLogoURL", "X", "Y", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class P2PPostPaymentDataModel extends PBNetworkDataModel {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isStaticQr")
    private boolean isStaticQr;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(AddMoneyConstants.KEY_UID)
    private String uid;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isAddNdPayRecentPayMode")
    private boolean isAddNdPayRecentPayMode;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isPcf")
    private boolean isPcf;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("pcfAmount")
    private double pcfAmount;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isEmi")
    private boolean isEmi;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("emiMessage")
    private String emiMessage;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isFromAppEvoke")
    private boolean isFromAppEvoke;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isFromChat")
    private boolean isFromChat;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isFromDeeplink")
    private boolean isFromDeeplink;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("launchFrom")
    private Integer launchFrom;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("payResponse")
    private String payResponse;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isAutoFlashTxn")
    private boolean isAutoFlashTxn;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("deductedFromText")
    private String deductedFromText;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("txnInfo")
    private P2PTxnInfo txnInfo;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("txnStartTimestamp")
    private Long txnStartTimestamp;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("displayHexCode")
    private String displayHexCode;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isOnlyMidFlow")
    private boolean isOnlyMidFlow;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("qrCodeId")
    private String qrCodeId;

    /* JADX INFO: renamed from: T, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("merchantVPA")
    private String merchantVPA;

    /* JADX INFO: renamed from: U, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isMerchantTxnIDPresent")
    private boolean isMerchantTxnIDPresent;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(p524r4.HicDZW.KEY_ACC_REF_ID)
    private String accRefId;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata and from toString */
    public String bankLogoURL;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata and from toString */
    public boolean isUPICC;

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata and from toString */
    public boolean isOfflineUpiDeeplink;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("phoneNumber")
    private String phoneNumber;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("verifiedName")
    private String verifiedName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("amount")
    private String amount;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("comment")
    private String comment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("paymentMode")
    private String paymentMode;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(ScanNPayPaymentsConstants.KEY_TAGLINE)
    private String tagline;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("refId")
    private String refId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("orderId")
    private String orderId;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("mid")
    private String mid;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isOfflinePG")
    private boolean isOfflinePG;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("merchantLogo")
    private String merchantLogo;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isBackPressOfflinePG")
    private boolean isBackPressOfflinePG;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("response")
    private IJRDataModel response;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isFromMobileNumber")
    private boolean isFromMobileNumber;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("qrScanTime")
    private String qrScanTime;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("suggestedInstrument")
    private String suggestedInstrument;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isFromRecent")
    private boolean isFromRecent;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isSingleApi")
    private boolean isSingleApi;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isLinkBasedPayment")
    private boolean isLinkBasedPayment;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("pageLoadType")
    private String pageLoadType;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("pageLoadTime")
    private String pageLoadTime;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isAmountAlreadyPresent")
    private boolean isAmountAlreadyPresent;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(p497q7.SFMiYa.SP_SCAN_RESULT)
    private String scanResult;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isStaticQrRepeatPaymentEligible")
    private boolean isStaticQrRepeatPaymentEligible;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isUpiInstant")
    private boolean isUpiInstant;

    /* JADX INFO: renamed from: com.paytmbank.bankmt.FjjWA4N$MY3jR */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[BankPPSTxnStatus.values().length];
            try {
                iArr[BankPPSTxnStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BankPPSTxnStatus.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BankPPSTxnStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BankPPSTxnStatus.DEEMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BankPPSTxnStatus.PROCESSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    public P2PPostPaymentDataModel() {
        this(null, null, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null, false, false, false, null, null, false, null, false, false, false, null, false, false, 0.0d, false, null, false, false, false, null, null, false, null, null, null, null, false, null, null, false, null, null, false, false, -1, 524287, null);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final boolean getIsOnlyMidFlow() {
        return this.isOnlyMidFlow;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final boolean getIsPcf() {
        return this.isPcf;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final boolean getIsUPICC() {
        return this.isUPICC;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    public final void b(String str) {
        this.amount = str;
    }

    public final void c(boolean z10) {
        this.isAutoFlashTxn = z10;
    }

    public final void d(String str) {
        this.comment = str;
    }

    public final void e(boolean z10) {
        this.isEmi = z10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof P2PPostPaymentDataModel)) {
            return false;
        }
        P2PPostPaymentDataModel p2PPostPaymentDataModel = (P2PPostPaymentDataModel) other;
        return Intrinsics.areEqual(this.phoneNumber, p2PPostPaymentDataModel.phoneNumber) && Intrinsics.areEqual(this.name, p2PPostPaymentDataModel.name) && Intrinsics.areEqual(this.verifiedName, p2PPostPaymentDataModel.verifiedName) && Intrinsics.areEqual(this.amount, p2PPostPaymentDataModel.amount) && Intrinsics.areEqual(this.comment, p2PPostPaymentDataModel.comment) && Intrinsics.areEqual(this.paymentMode, p2PPostPaymentDataModel.paymentMode) && Intrinsics.areEqual(this.tagline, p2PPostPaymentDataModel.tagline) && Intrinsics.areEqual(this.refId, p2PPostPaymentDataModel.refId) && Intrinsics.areEqual(this.orderId, p2PPostPaymentDataModel.orderId) && Intrinsics.areEqual(this.mid, p2PPostPaymentDataModel.mid) && this.isOfflinePG == p2PPostPaymentDataModel.isOfflinePG && Intrinsics.areEqual(this.merchantLogo, p2PPostPaymentDataModel.merchantLogo) && this.isBackPressOfflinePG == p2PPostPaymentDataModel.isBackPressOfflinePG && Intrinsics.areEqual(this.response, p2PPostPaymentDataModel.response) && this.isFromMobileNumber == p2PPostPaymentDataModel.isFromMobileNumber && Intrinsics.areEqual(this.qrScanTime, p2PPostPaymentDataModel.qrScanTime) && Intrinsics.areEqual(this.suggestedInstrument, p2PPostPaymentDataModel.suggestedInstrument) && this.isFromRecent == p2PPostPaymentDataModel.isFromRecent && this.isSingleApi == p2PPostPaymentDataModel.isSingleApi && this.isLinkBasedPayment == p2PPostPaymentDataModel.isLinkBasedPayment && Intrinsics.areEqual(this.pageLoadType, p2PPostPaymentDataModel.pageLoadType) && Intrinsics.areEqual(this.pageLoadTime, p2PPostPaymentDataModel.pageLoadTime) && this.isAmountAlreadyPresent == p2PPostPaymentDataModel.isAmountAlreadyPresent && Intrinsics.areEqual(this.scanResult, p2PPostPaymentDataModel.scanResult) && this.isStaticQrRepeatPaymentEligible == p2PPostPaymentDataModel.isStaticQrRepeatPaymentEligible && this.isUpiInstant == p2PPostPaymentDataModel.isUpiInstant && this.isStaticQr == p2PPostPaymentDataModel.isStaticQr && Intrinsics.areEqual(this.uid, p2PPostPaymentDataModel.uid) && this.isAddNdPayRecentPayMode == p2PPostPaymentDataModel.isAddNdPayRecentPayMode && this.isPcf == p2PPostPaymentDataModel.isPcf && Double.compare(this.pcfAmount, p2PPostPaymentDataModel.pcfAmount) == 0 && this.isEmi == p2PPostPaymentDataModel.isEmi && Intrinsics.areEqual(this.emiMessage, p2PPostPaymentDataModel.emiMessage) && this.isFromAppEvoke == p2PPostPaymentDataModel.isFromAppEvoke && this.isFromChat == p2PPostPaymentDataModel.isFromChat && this.isFromDeeplink == p2PPostPaymentDataModel.isFromDeeplink && Intrinsics.areEqual(this.launchFrom, p2PPostPaymentDataModel.launchFrom) && Intrinsics.areEqual(this.payResponse, p2PPostPaymentDataModel.payResponse) && this.isAutoFlashTxn == p2PPostPaymentDataModel.isAutoFlashTxn && Intrinsics.areEqual(this.deductedFromText, p2PPostPaymentDataModel.deductedFromText) && Intrinsics.areEqual(this.txnInfo, p2PPostPaymentDataModel.txnInfo) && Intrinsics.areEqual(this.txnStartTimestamp, p2PPostPaymentDataModel.txnStartTimestamp) && Intrinsics.areEqual(this.displayHexCode, p2PPostPaymentDataModel.displayHexCode) && this.isOnlyMidFlow == p2PPostPaymentDataModel.isOnlyMidFlow && Intrinsics.areEqual(this.qrCodeId, p2PPostPaymentDataModel.qrCodeId) && Intrinsics.areEqual(this.merchantVPA, p2PPostPaymentDataModel.merchantVPA) && this.isMerchantTxnIDPresent == p2PPostPaymentDataModel.isMerchantTxnIDPresent && Intrinsics.areEqual(this.accRefId, p2PPostPaymentDataModel.accRefId) && Intrinsics.areEqual(this.bankLogoURL, p2PPostPaymentDataModel.bankLogoURL) && this.isUPICC == p2PPostPaymentDataModel.isUPICC && this.isOfflineUpiDeeplink == p2PPostPaymentDataModel.isOfflineUpiDeeplink;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getMerchantLogo() {
        return this.merchantLogo;
    }

    public final void g(String str) {
        this.emiMessage = str;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.phoneNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.verifiedName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.amount;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.comment;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.paymentMode;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.tagline;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.refId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.orderId;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.mid;
        int iHashCode10 = (((iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31) + Boolean.hashCode(this.isOfflinePG)) * 31;
        String str11 = this.merchantLogo;
        int iHashCode11 = (((iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31) + Boolean.hashCode(this.isBackPressOfflinePG)) * 31;
        IJRDataModel iJRDataModel = this.response;
        int iHashCode12 = (((iHashCode11 + (iJRDataModel == null ? 0 : iJRDataModel.hashCode())) * 31) + Boolean.hashCode(this.isFromMobileNumber)) * 31;
        String str12 = this.qrScanTime;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.suggestedInstrument;
        int iHashCode14 = (((((((iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31) + Boolean.hashCode(this.isFromRecent)) * 31) + Boolean.hashCode(this.isSingleApi)) * 31) + Boolean.hashCode(this.isLinkBasedPayment)) * 31;
        String str14 = this.pageLoadType;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.pageLoadTime;
        int iHashCode16 = (((iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31) + Boolean.hashCode(this.isAmountAlreadyPresent)) * 31;
        String str16 = this.scanResult;
        int iHashCode17 = (((((((iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31) + Boolean.hashCode(this.isStaticQrRepeatPaymentEligible)) * 31) + Boolean.hashCode(this.isUpiInstant)) * 31) + Boolean.hashCode(this.isStaticQr)) * 31;
        String str17 = this.uid;
        int iHashCode18 = (((((((((iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31) + Boolean.hashCode(this.isAddNdPayRecentPayMode)) * 31) + Boolean.hashCode(this.isPcf)) * 31) + Double.hashCode(this.pcfAmount)) * 31) + Boolean.hashCode(this.isEmi)) * 31;
        String str18 = this.emiMessage;
        int iHashCode19 = (((((((iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31) + Boolean.hashCode(this.isFromAppEvoke)) * 31) + Boolean.hashCode(this.isFromChat)) * 31) + Boolean.hashCode(this.isFromDeeplink)) * 31;
        Integer num = this.launchFrom;
        int iHashCode20 = (iHashCode19 + (num == null ? 0 : num.hashCode())) * 31;
        String str19 = this.payResponse;
        int iHashCode21 = (((iHashCode20 + (str19 == null ? 0 : str19.hashCode())) * 31) + Boolean.hashCode(this.isAutoFlashTxn)) * 31;
        String str20 = this.deductedFromText;
        int iHashCode22 = (iHashCode21 + (str20 == null ? 0 : str20.hashCode())) * 31;
        P2PTxnInfo p2PTxnInfo = this.txnInfo;
        int iHashCode23 = (iHashCode22 + (p2PTxnInfo == null ? 0 : p2PTxnInfo.hashCode())) * 31;
        Long l10 = this.txnStartTimestamp;
        int iHashCode24 = (iHashCode23 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str21 = this.displayHexCode;
        int iHashCode25 = (((iHashCode24 + (str21 == null ? 0 : str21.hashCode())) * 31) + Boolean.hashCode(this.isOnlyMidFlow)) * 31;
        String str22 = this.qrCodeId;
        int iHashCode26 = (iHashCode25 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.merchantVPA;
        int iHashCode27 = (((iHashCode26 + (str23 == null ? 0 : str23.hashCode())) * 31) + Boolean.hashCode(this.isMerchantTxnIDPresent)) * 31;
        String str24 = this.accRefId;
        int iHashCode28 = (iHashCode27 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.bankLogoURL;
        return ((((iHashCode28 + (str25 != null ? str25.hashCode() : 0)) * 31) + Boolean.hashCode(this.isUPICC)) * 31) + Boolean.hashCode(this.isOfflineUpiDeeplink);
    }

    public final void i(boolean z10) {
        this.isFromMobileNumber = z10;
    }

    public final void j(String str) {
        this.mid = str;
    }

    public final void k(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final void n(String str) {
        this.pageLoadType = str;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    public final void p(String str) {
        this.paymentMode = str;
    }

    public final void q(String str) {
        this.phoneNumber = str;
    }

    public final void r(boolean z10) {
        this.isStaticQrRepeatPaymentEligible = z10;
    }

    public final void s(String str) {
        this.qrScanTime = str;
    }

    public final void t(String str) {
        this.refId = str;
    }

    public String toString() {
        return "P2PPostPaymentDataModel(phoneNumber=" + this.phoneNumber + ", name=" + this.name + ", verifiedName=" + this.verifiedName + ", amount=" + this.amount + ", comment=" + this.comment + ", paymentMode=" + this.paymentMode + ", tagline=" + this.tagline + ", refId=" + this.refId + ", orderId=" + this.orderId + ", mid=" + this.mid + ", isOfflinePG=" + this.isOfflinePG + ", merchantLogo=" + this.merchantLogo + ", isBackPressOfflinePG=" + this.isBackPressOfflinePG + ", response=" + this.response + ", isFromMobileNumber=" + this.isFromMobileNumber + ", qrScanTime=" + this.qrScanTime + ", suggestedInstrument=" + this.suggestedInstrument + ", isFromRecent=" + this.isFromRecent + ", isSingleApi=" + this.isSingleApi + ", isLinkBasedPayment=" + this.isLinkBasedPayment + ", pageLoadType=" + this.pageLoadType + ", pageLoadTime=" + this.pageLoadTime + ", isAmountAlreadyPresent=" + this.isAmountAlreadyPresent + ", scanResult=" + this.scanResult + ", isStaticQrRepeatPaymentEligible=" + this.isStaticQrRepeatPaymentEligible + ", isUpiInstant=" + this.isUpiInstant + ", isStaticQr=" + this.isStaticQr + ", uid=" + this.uid + ", isAddNdPayRecentPayMode=" + this.isAddNdPayRecentPayMode + ", isPcf=" + this.isPcf + ", pcfAmount=" + this.pcfAmount + ", isEmi=" + this.isEmi + ", emiMessage=" + this.emiMessage + ", isFromAppEvoke=" + this.isFromAppEvoke + ", isFromChat=" + this.isFromChat + ", isFromDeeplink=" + this.isFromDeeplink + ", launchFrom=" + this.launchFrom + ", payResponse=" + this.payResponse + ", isAutoFlashTxn=" + this.isAutoFlashTxn + ", deductedFromText=" + this.deductedFromText + ", txnInfo=" + this.txnInfo + ", txnStartTimestamp=" + this.txnStartTimestamp + ", displayHexCode=" + this.displayHexCode + ", isOnlyMidFlow=" + this.isOnlyMidFlow + ", qrCodeId=" + this.qrCodeId + ", merchantVPA=" + this.merchantVPA + ", isMerchantTxnIDPresent=" + this.isMerchantTxnIDPresent + ", accRefId=" + this.accRefId + ", bankLogoURL=" + this.bankLogoURL + ", isUPICC=" + this.isUPICC + ", isOfflineUpiDeeplink=" + this.isOfflineUpiDeeplink + ")";
    }

    public final void u(String str) {
        this.scanResult = str;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getIsBackPressOfflinePG() {
        return this.isBackPressOfflinePG;
    }

    public final void w(String str) {
        this.uid = str;
    }

    public final void x(String str) {
        this.verifiedName = str;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final boolean getIsFromMobileNumber() {
        return this.isFromMobileNumber;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final boolean getIsLinkBasedPayment() {
        return this.isLinkBasedPayment;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ P2PPostPaymentDataModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z10, String str11, boolean z11, IJRDataModel iJRDataModel, boolean z12, String str12, String str13, boolean z13, boolean z14, boolean z15, String str14, String str15, boolean z16, String str16, boolean z17, boolean z18, boolean z19, String str17, boolean z20, boolean z21, double d10, boolean z22, String str18, boolean z23, boolean z24, boolean z25, Integer num, String str19, boolean z26, String str20, P2PTxnInfo p2PTxnInfo, Long l10, String str21, boolean z27, String str22, String str23, boolean z28, String str24, String str25, boolean z29, boolean z30, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        String str26 = (i10 & 1) != 0 ? null : str;
        this(str26, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str11, (i10 & 4096) != 0 ? false : z11, (i10 & 8192) != 0 ? null : iJRDataModel, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z12, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str12, (i10 & 65536) != 0 ? null : str13, (i10 & 131072) != 0 ? false : z13, (i10 & 262144) != 0 ? false : z14, (i10 & 524288) != 0 ? false : z15, (i10 & 1048576) != 0 ? null : str14, (i10 & 2097152) != 0 ? null : str15, (i10 & 4194304) != 0 ? false : z16, (i10 & 8388608) != 0 ? null : str16, (i10 & 16777216) != 0 ? false : z17, (i10 & 33554432) != 0 ? false : z18, (i10 & 67108864) != 0 ? false : z19, (i10 & 134217728) != 0 ? null : str17, (i10 & 268435456) != 0 ? false : z20, (i10 & 536870912) != 0 ? false : z21, (i10 & 1073741824) != 0 ? 0.0d : d10, (i10 & Integer.MIN_VALUE) != 0 ? false : z22, (i11 & 1) != 0 ? null : str18, (i11 & 2) != 0 ? false : z23, (i11 & 4) != 0 ? false : z24, (i11 & 8) != 0 ? false : z25, (i11 & 16) != 0 ? null : num, (i11 & 32) != 0 ? null : str19, (i11 & 64) != 0 ? false : z26, (i11 & 128) != 0 ? null : str20, (i11 & 256) != 0 ? null : p2PTxnInfo, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : l10, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str21, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z27, (i11 & 4096) != 0 ? null : str22, (i11 & 8192) != 0 ? null : str23, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z28, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str24, (i11 & 65536) != 0 ? null : str25, (i11 & 131072) != 0 ? false : z29, (i11 & 262144) != 0 ? false : z30);
    }

    public final void a(IJRDataModel iJRDataModel) {
        this.response = iJRDataModel;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDeductedFromText() {
        return this.deductedFromText;
    }

    public final void d(boolean z10) {
        this.isBackPressOfflinePG = z10;
    }

    public final void e(String str) {
        this.deductedFromText = str;
    }

    public final void f(boolean z10) {
        this.isFromAppEvoke = z10;
    }

    public final void g(boolean z10) {
        this.isFromChat = z10;
    }

    public final void h(String str) {
        this.merchantLogo = str;
    }

    public final void i(String str) {
        this.merchantVPA = str;
    }

    public final void j(boolean z10) {
        this.isFromRecent = z10;
    }

    public final void k(boolean z10) {
        this.isLinkBasedPayment = z10;
    }

    public final void l(String str) {
        this.orderId = str;
    }

    public final void m(String str) {
        this.pageLoadTime = str;
    }

    public final void n(boolean z10) {
        this.isOnlyMidFlow = z10;
    }

    public final void o(boolean z10) {
        this.isPcf = z10;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final IJRDataModel getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getScanResult() {
        return this.scanResult;
    }

    public final void r(String str) {
        this.qrCodeId = str;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final P2PTxnInfo getTxnInfo() {
        return this.txnInfo;
    }

    public final void t(boolean z10) {
        this.isUpiInstant = z10;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsAddNdPayRecentPayMode() {
        return this.isAddNdPayRecentPayMode;
    }

    public final void v(String str) {
        this.suggestedInstrument = str;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final boolean getIsFromAppEvoke() {
        return this.isFromAppEvoke;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final boolean getIsFromDeeplink() {
        return this.isFromDeeplink;
    }

    public P2PPostPaymentDataModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z10, String str11, boolean z11, IJRDataModel iJRDataModel, boolean z12, String str12, String str13, boolean z13, boolean z14, boolean z15, String str14, String str15, boolean z16, String str16, boolean z17, boolean z18, boolean z19, String str17, boolean z20, boolean z21, double d10, boolean z22, String str18, boolean z23, boolean z24, boolean z25, Integer num, String str19, boolean z26, String str20, P2PTxnInfo p2PTxnInfo, Long l10, String str21, boolean z27, String str22, String str23, boolean z28, String str24, String str25, boolean z29, boolean z30) {
        this.phoneNumber = str;
        this.name = str2;
        this.verifiedName = str3;
        this.amount = str4;
        this.comment = str5;
        this.paymentMode = str6;
        this.tagline = str7;
        this.refId = str8;
        this.orderId = str9;
        this.mid = str10;
        this.isOfflinePG = z10;
        this.merchantLogo = str11;
        this.isBackPressOfflinePG = z11;
        this.response = iJRDataModel;
        this.isFromMobileNumber = z12;
        this.qrScanTime = str12;
        this.suggestedInstrument = str13;
        this.isFromRecent = z13;
        this.isSingleApi = z14;
        this.isLinkBasedPayment = z15;
        this.pageLoadType = str14;
        this.pageLoadTime = str15;
        this.isAmountAlreadyPresent = z16;
        this.scanResult = str16;
        this.isStaticQrRepeatPaymentEligible = z17;
        this.isUpiInstant = z18;
        this.isStaticQr = z19;
        this.uid = str17;
        this.isAddNdPayRecentPayMode = z20;
        this.isPcf = z21;
        this.pcfAmount = d10;
        this.isEmi = z22;
        this.emiMessage = str18;
        this.isFromAppEvoke = z23;
        this.isFromChat = z24;
        this.isFromDeeplink = z25;
        this.launchFrom = num;
        this.payResponse = str19;
        this.isAutoFlashTxn = z26;
        this.deductedFromText = str20;
        this.txnInfo = p2PTxnInfo;
        this.txnStartTimestamp = l10;
        this.displayHexCode = str21;
        this.isOnlyMidFlow = z27;
        this.qrCodeId = str22;
        this.merchantVPA = str23;
        this.isMerchantTxnIDPresent = z28;
        this.accRefId = str24;
        this.bankLogoURL = str25;
        this.isUPICC = z29;
        this.isOfflineUpiDeeplink = z30;
    }

    public final void a(boolean z10) {
        this.isAddNdPayRecentPayMode = z10;
    }

    public final void b(boolean z10) {
        this.isAmountAlreadyPresent = z10;
    }

    public final void c(String str) {
        this.bankLogoURL = str;
    }

    public final String d() {
        P2PTxnInfo p2PTxnInfo = this.txnInfo;
        String mId = p2PTxnInfo != null ? p2PTxnInfo.getMId() : null;
        if (mId == null || mId.length() == 0) {
            return this.mid;
        }
        P2PTxnInfo p2PTxnInfo2 = this.txnInfo;
        if (p2PTxnInfo2 != null) {
            return p2PTxnInfo2.getMId();
        }
        return null;
    }

    public final String e() {
        String str = this.name;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return this.name;
    }

    public final void f(String str) {
        this.displayHexCode = str;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getMerchantVPA() {
        return this.merchantVPA;
    }

    public final void h(boolean z10) {
        this.isFromDeeplink = z10;
    }

    public final String i() {
        P2PTxnInfo p2PTxnInfo = this.txnInfo;
        String orderId = p2PTxnInfo != null ? p2PTxnInfo.getOrderId() : null;
        if (orderId == null || orderId.length() == 0) {
            return this.orderId;
        }
        P2PTxnInfo p2PTxnInfo2 = this.txnInfo;
        if (p2PTxnInfo2 != null) {
            return p2PTxnInfo2.getOrderId();
        }
        return null;
    }

    public final String j() {
        String payMode;
        String str = this.paymentMode;
        if (str != null && str.length() != 0) {
            return this.paymentMode;
        }
        P2PTxnInfo p2PTxnInfo = this.txnInfo;
        return (p2PTxnInfo == null || (payMode = p2PTxnInfo.getPayMode()) == null) ? "" : payMode;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getPayResponse() {
        return this.payResponse;
    }

    public final void l(boolean z10) {
        this.isOfflinePG = z10;
    }

    public final void m(boolean z10) {
        this.isOfflineUpiDeeplink = z10;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getQrCodeId() {
        return this.qrCodeId;
    }

    public final void o(String str) {
        this.payResponse = str;
    }

    public final void p(boolean z10) {
        this.isSingleApi = z10;
    }

    public final void q(boolean z10) {
        this.isStaticQr = z10;
    }

    public final String r() {
        P2PTxnInfo p2PTxnInfo = this.txnInfo;
        String txnAmount = p2PTxnInfo != null ? p2PTxnInfo.getTxnAmount() : null;
        if (txnAmount == null || txnAmount.length() == 0) {
            return this.amount;
        }
        P2PTxnInfo p2PTxnInfo2 = this.txnInfo;
        if (p2PTxnInfo2 != null) {
            return p2PTxnInfo2.getTxnAmount();
        }
        return null;
    }

    public final void s(boolean z10) {
        this.isUPICC = z10;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    public final void a(double d10) {
        this.pcfAmount = d10;
    }

    public final String b(BankPPSTxnStatus txnStatus) {
        com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR mY3jR = com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR.eszJ2B0a;
        if (!mY3jR.oyaOvpOs(txnStatus.name())) {
            return null;
        }
        return p497q7.Lx1jI.aXYSYCVY(NUIvmoc.zPJpxWz(), com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR.dUI84(mY3jR, false, 1, null));
    }

    public final void a(Integer num) {
        this.launchFrom = num;
    }

    public final void a(P2PTxnInfo p2PTxnInfo) {
        this.txnInfo = p2PTxnInfo;
    }

    public final void a(Long l10) {
        this.txnStartTimestamp = l10;
    }

    public final String b(Context context) {
        String str;
        if (this.isEmi && (str = this.emiMessage) != null && !StringsKt.isBlank(str)) {
            String str2 = this.emiMessage;
            return str2 == null ? "" : str2;
        }
        if (this.isPcf) {
            double d10 = this.pcfAmount;
            if (d10 > 0.0d) {
                String string = context.getString(Kuh1mAB7.bank_mt_wallet_post_txn_convenience_fee_msg, String.valueOf(d10));
                Intrinsics.checkNotNull(string);
                return string;
            }
        }
        return "";
    }

    public final void a(String str) {
        this.accRefId = str;
    }

    public static /* synthetic */ BankPPSPostTransactionUIDataModel a(P2PPostPaymentDataModel p2PPostPaymentDataModel, S104V s104v, ArrayList arrayList, String str, boolean z10, float f10, Context context, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = PostPaymentConstants.PPS_SOURCE_POSITION;
        }
        return p2PPostPaymentDataModel.a(s104v, arrayList, str, z10, f10, context);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:103:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:104:0x0200  */
    /* JADX WARN: Code duplicated, block: B:107:0x0206  */
    /* JADX WARN: Code duplicated, block: B:110:0x0214  */
    /* JADX WARN: Code duplicated, block: B:111:0x0217  */
    /* JADX WARN: Code duplicated, block: B:89:0x0199  */
    /* JADX WARN: Code duplicated, block: B:95:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c0  */
    public final BankPPSPostTransactionUIDataModel a(S104V state, ArrayList bottomListLogos, String sourcePos, boolean isLottieAnimationEnabled, float lottieAnimationProgressPercentage, Context context) {
        String str;
        BankPPSTxnMeta bankPPSTxnMeta;
        ArrayList arrayListA;
        int i10;
        P2PTxnInfo p2PTxnInfo;
        String respCode;
        P2PTxnInfo p2PTxnInfo2;
        String txnId;
        P2PTxnInfo p2PTxnInfo3;
        boolean z10;
        String str2;
        String string;
        String txnCount;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(bottomListLogos, "bottomListLogos");
        Intrinsics.checkNotNullParameter(sourcePos, "sourcePos");
        Intrinsics.checkNotNullParameter(context, "context");
        IDClkQ0 iDClkQ0 = IDClkQ0.eszJ2B0a;
        BankPPSTxnStatus bankPPSTxnStatusAXYSYCVY = iDClkQ0.aXYSYCVY(this, state);
        BankPPSSourceVertical bankPPSSourceVertical = BankPPSSourceVertical.P2M;
        P2PTxnInfo p2PTxnInfo4 = this.txnInfo;
        Integer intOrNull = (p2PTxnInfo4 == null || (txnCount = p2PTxnInfo4.getTxnCount()) == null) ? null : StringsKt.toIntOrNull(txnCount);
        String strR = r();
        String string2 = "";
        if (strR == null) {
            strR = "";
        }
        String strOZ7qYn = com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR.oZ7qYn(strR);
        String strAXYSYCVY = QKCGraM.aXYSYCVY(this.name);
        String str3 = strAXYSYCVY == null ? "" : strAXYSYCVY;
        String str4 = this.merchantLogo;
        String str5 = str4 == null ? "" : str4;
        String str6 = this.verifiedName;
        String string3 = (str6 == null || str6.length() == 0) ? "" : context.getString(Kuh1mAB7.bank_mt_p2m_verified_name, this.verifiedName);
        String merchantCategory = null;
        String strELbhX59K = iDClkQ0.eLbhX59K(context, bankPPSTxnStatusAXYSYCVY);
        BankPPSTxnStatus bankPPSTxnStatus = BankPPSTxnStatus.SUCCESS;
        boolean z11 = bankPPSTxnStatusAXYSYCVY == bankPPSTxnStatus || bankPPSTxnStatusAXYSYCVY == BankPPSTxnStatus.FAILURE || bankPPSTxnStatusAXYSYCVY == BankPPSTxnStatus.PENDING || bankPPSTxnStatusAXYSYCVY == BankPPSTxnStatus.DEEMED;
        int[] iArr = MY3jR.eszJ2B0a;
        int i11 = iArr[bankPPSTxnStatusAXYSYCVY.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                P2PTxnInfo p2PTxnInfo5 = this.txnInfo;
                if (p2PTxnInfo5 == null || (string = p2PTxnInfo5.getErrorMsg()) == null) {
                    string = context.getString(Kuh1mAB7.bank_mt_payment_pending_desc_msg);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            } else {
                P2PTxnInfo p2PTxnInfo6 = this.txnInfo;
                if (p2PTxnInfo6 == null || (string = p2PTxnInfo6.getErrorMsg()) == null) {
                    string = context.getString(Kuh1mAB7.bank_mt_msg_post_payment_failed_msg);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            }
            str = string;
        } else {
            str = "";
        }
        String str7 = this.comment;
        P2PTxnInfo p2PTxnInfo7 = this.txnInfo;
        String strValueOf = String.valueOf(p2PTxnInfo7 != null ? p2PTxnInfo7.i() : System.currentTimeMillis());
        String strB = b(bankPPSTxnStatusAXYSYCVY, context);
        String str8 = strB == null ? "" : strB;
        int i12 = iArr[bankPPSTxnStatusAXYSYCVY.ordinal()];
        if (i12 == 1) {
            bankPPSTxnMeta = new BankPPSTxnMeta(context.getString(Kuh1mAB7.bank_mt_payment_details), iDClkQ0.yxejkub(this, context), new ArrayList(), IDClkQ0.uTIfLNK0(this, context), BankPPSUITheme.UNIFIEDSHEET);
            arrayListA = a(bankPPSTxnStatusAXYSYCVY, context);
        } else {
            if (i12 != 2) {
                bankPPSTxnMeta = ((i12 != 3 && i12 != 4) || (str2 = this.orderId) == null || str2.length() == 0) ? null : new BankPPSTxnMeta(context.getString(Kuh1mAB7.bank_mt_status_pending), iDClkQ0.yxejkub(this, context), new ArrayList(), new ArrayList(), BankPPSUITheme.UNIFIEDCARD);
                arrayListA = null;
            } else {
                String str9 = this.orderId;
                bankPPSTxnMeta = (str9 == null || str9.length() == 0) ? null : new BankPPSTxnMeta(context.getString(Kuh1mAB7.bank_mt_status_failed), iDClkQ0.yxejkub(this, context), new ArrayList(), new ArrayList(), BankPPSUITheme.UNIFIEDCARD);
                arrayListA = a(bankPPSTxnStatusAXYSYCVY, context);
            }
            String strB2 = b(bankPPSTxnStatusAXYSYCVY);
            String str10 = str5;
            HashMap mapA = a(context);
            i10 = iArr[bankPPSTxnStatusAXYSYCVY.ordinal()];
            if (i10 != 2) {
                string2 = context.getString(Kuh1mAB7.bank_mt_payment_failed_wallet);
            } else if (i10 != 3 || i10 == 4) {
                string2 = context.getString(Kuh1mAB7.bank_mt_wallet_payment_under_process);
            } else if (i10 == 5) {
                string2 = context.getString(Kuh1mAB7.bank_mt_wallet_processing_payment);
            }
            String str11 = string2;
            String strJ = j();
            p2PTxnInfo = this.txnInfo;
            if (p2PTxnInfo != null) {
                respCode = p2PTxnInfo.getRespCode();
            } else {
                respCode = null;
            }
            BankPPSPostTxnAnalyticsDataModel bankPPSPostTxnAnalyticsDataModel = new BankPPSPostTxnAnalyticsDataModel(strJ, "PG_P2M", null, "PAY", respCode, "offline_payments_1", null, null, null, a(bankPPSTxnStatusAXYSYCVY), null, sourcePos, 1476, null);
            p2PTxnInfo2 = this.txnInfo;
            if (p2PTxnInfo2 != null) {
                txnId = p2PTxnInfo2.getTxnId();
            } else {
                txnId = null;
            }
            p2PTxnInfo3 = this.txnInfo;
            if (p2PTxnInfo3 != null) {
                merchantCategory = p2PTxnInfo3.getMerchantCategory();
            }
            String str12 = str8;
            String strI = i();
            if (bankPPSTxnStatusAXYSYCVY == bankPPSTxnStatus) {
                z10 = true;
            } else {
                z10 = false;
            }
            return new BankPPSPostTransactionUIDataModel(bankPPSSourceVertical, txnId, str12, str3, str10, intOrNull, string3, null, null, strOZ7qYn, null, null, strValueOf, z11, bankPPSTxnStatusAXYSYCVY, str7, strELbhX59K, str11, str, false, strB2, bankPPSTxnMeta, arrayListA, bottomListLogos, Boolean.TRUE, merchantCategory, bankPPSPostTxnAnalyticsDataModel, strI, false, mapA, null, isLottieAnimationEnabled, lottieAnimationProgressPercentage, z10, null, null, com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR.eszJ2B0a.ivfTYNl(j(), this.isUPICC), 268435456, 12, null);
        }
        String strB3 = b(bankPPSTxnStatusAXYSYCVY);
        String str13 = str5;
        HashMap mapA2 = a(context);
        i10 = iArr[bankPPSTxnStatusAXYSYCVY.ordinal()];
        if (i10 != 2) {
            string2 = context.getString(Kuh1mAB7.bank_mt_payment_failed_wallet);
        } else if (i10 != 3) {
            string2 = context.getString(Kuh1mAB7.bank_mt_wallet_payment_under_process);
        } else {
            string2 = context.getString(Kuh1mAB7.bank_mt_wallet_payment_under_process);
        }
        String str14 = string2;
        String strJ2 = j();
        p2PTxnInfo = this.txnInfo;
        if (p2PTxnInfo != null) {
            respCode = p2PTxnInfo.getRespCode();
        } else {
            respCode = null;
        }
        BankPPSPostTxnAnalyticsDataModel bankPPSPostTxnAnalyticsDataModel2 = new BankPPSPostTxnAnalyticsDataModel(strJ2, "PG_P2M", null, "PAY", respCode, "offline_payments_1", null, null, null, a(bankPPSTxnStatusAXYSYCVY), null, sourcePos, 1476, null);
        p2PTxnInfo2 = this.txnInfo;
        if (p2PTxnInfo2 != null) {
            txnId = p2PTxnInfo2.getTxnId();
        } else {
            txnId = null;
        }
        p2PTxnInfo3 = this.txnInfo;
        if (p2PTxnInfo3 != null) {
            merchantCategory = p2PTxnInfo3.getMerchantCategory();
        }
        String str15 = str8;
        String strI2 = i();
        if (bankPPSTxnStatusAXYSYCVY == bankPPSTxnStatus) {
            z10 = true;
        } else {
            z10 = false;
        }
        return new BankPPSPostTransactionUIDataModel(bankPPSSourceVertical, txnId, str15, str3, str13, intOrNull, string3, null, null, strOZ7qYn, null, null, strValueOf, z11, bankPPSTxnStatusAXYSYCVY, str7, strELbhX59K, str14, str, false, strB3, bankPPSTxnMeta, arrayListA, bottomListLogos, Boolean.TRUE, merchantCategory, bankPPSPostTxnAnalyticsDataModel2, strI2, false, mapA2, null, isLottieAnimationEnabled, lottieAnimationProgressPercentage, z10, null, null, com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR.eszJ2B0a.ivfTYNl(j(), this.isUPICC), 268435456, 12, null);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    public final String b(BankPPSTxnStatus status, Context context) {
        String pcc;
        if (status == BankPPSTxnStatus.SUCCESS) {
            P2PTxnInfo p2PTxnInfo = this.txnInfo;
            String prn = p2PTxnInfo != null ? p2PTxnInfo.getPrn() : null;
            if (prn == null || StringsKt.isBlank(prn)) {
                P2PTxnInfo p2PTxnInfo2 = this.txnInfo;
                if (p2PTxnInfo2 != null) {
                    pcc = p2PTxnInfo2.getPcc();
                } else {
                    pcc = null;
                }
            } else {
                P2PTxnInfo p2PTxnInfo3 = this.txnInfo;
                if (p2PTxnInfo3 != null) {
                    pcc = p2PTxnInfo3.getPrn();
                } else {
                    pcc = null;
                }
            }
            if (pcc != null && !StringsKt.isBlank(pcc)) {
                String string = context.getString(Kuh1mAB7.bank_mt_payment_confirmation_code);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string + " " + FjpcyPCD.eszJ2B0a.ivfTYNl(pcc, pcc.length() / 2);
            }
            String strI = i();
            if (strI != null && !StringsKt.isBlank(strI)) {
                String strI2 = i();
                if (strI2 != null && strI2.length() != 0) {
                    Integer numValueOf = Integer.valueOf(strI2.length());
                    Intrinsics.checkNotNull(numValueOf);
                    if (numValueOf.intValue() > 4) {
                        strI2 = strI2.substring(strI2.length() - 4, strI2.length());
                        Intrinsics.checkNotNullExpressionValue(strI2, "substring(...)");
                    }
                }
                return context.getString(Kuh1mAB7.bank_mt_payment_order_id_v2, strI2);
            }
            P2PTxnInfo p2PTxnInfo4 = this.txnInfo;
            String walletSystemTxnId = p2PTxnInfo4 != null ? p2PTxnInfo4.getWalletSystemTxnId() : null;
            if (walletSystemTxnId != null && !StringsKt.isBlank(walletSystemTxnId)) {
                P2PTxnInfo p2PTxnInfo5 = this.txnInfo;
                String walletSystemTxnId2 = p2PTxnInfo5 != null ? p2PTxnInfo5.getWalletSystemTxnId() : null;
                String str = this.orderId;
                if (str != null && str.length() != 0) {
                    Integer numValueOf2 = walletSystemTxnId2 != null ? Integer.valueOf(walletSystemTxnId2.length()) : null;
                    Intrinsics.checkNotNull(numValueOf2);
                    if (numValueOf2.intValue() > 4) {
                        walletSystemTxnId2 = walletSystemTxnId2.substring(walletSystemTxnId2.length() - 4, walletSystemTxnId2.length());
                        Intrinsics.checkNotNullExpressionValue(walletSystemTxnId2, "substring(...)");
                    }
                }
                return context.getString(Kuh1mAB7.bank_mt_p2m_wallet_txn_id_xx_v2, walletSystemTxnId2);
            }
        }
        return null;
    }

    public final ArrayList a(BankPPSTxnStatus status, Context context) {
        if (MY3jR.eszJ2B0a[status.ordinal()] == 1) {
            ArrayList arrayList = new ArrayList();
            String string = context.getString(Kuh1mAB7.bank_mt_p2p_post_success_wallet_balance);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            BankPPSCTAType bankPPSCTAType = BankPPSCTAType.DEFAULT;
            BankPPSCTATheme bankPPSCTATheme = BankPPSCTATheme.CIRCULAR_RECT_DEFAULT;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(ScanNPayPaymentsConstants.CHECK_BALANCE_DEEPLINK, Arrays.copyOf(new Object[]{"cash_ledger", AddMoneyDeepLinkConstant.QUERY_PREPAID_WALLET}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            arrayList.add(new BankPPSCTA("0", string, bankPPSCTAType, str, bankPPSCTATheme, ""));
            String string2 = context.getString(Kuh1mAB7.bank_mt_p2p_post_success_wallet_share);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(new BankPPSCTA("1", string2, bankPPSCTAType, "SHARE_RECEIPT", bankPPSCTATheme, ""));
            String string3 = context.getString(Kuh1mAB7.bank_mt_pay_again);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            arrayList.add(new BankPPSCTA("2", string3, bankPPSCTAType, BankPPSCTAAction.REPEAT_PAYMENT_CTA_ACTION, bankPPSCTATheme, ""));
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        String string4 = context.getString(Kuh1mAB7.bank_mt_p2m_post_success_wallet_repeat_payment);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        arrayList2.add(new BankPPSCTA("1", string4, BankPPSCTAType.DEFAULT, BankPPSCTAAction.REPEAT_PAYMENT_CTA_ACTION, BankPPSCTATheme.RECT_DEFAULT, ""));
        return arrayList2;
    }

    public final HashMap a(Context context) {
        String strQ1ORKN;
        String txnCount;
        HashMap map = new HashMap();
        map.put("convenience_fee_hint", b(context));
        P2PTxnInfo p2PTxnInfo = this.txnInfo;
        String strMTWLV = null;
        String txnCount2 = p2PTxnInfo != null ? p2PTxnInfo.getTxnCount() : null;
        if (txnCount2 != null && txnCount2.length() != 0) {
            int i10 = Kuh1mAB7.bank_mt_p2m_post_txn_count_subtitle;
            String strE = e();
            if (strE == null || (strQ1ORKN = NUIvmoc.q1ORKN(strE)) == null) {
                strQ1ORKN = "";
            }
            P2PTxnInfo p2PTxnInfo2 = this.txnInfo;
            if (p2PTxnInfo2 != null && (txnCount = p2PTxnInfo2.getTxnCount()) != null) {
                strMTWLV = NUIvmoc.mTWLV(txnCount);
            }
            String string = context.getString(i10, strQ1ORKN, strMTWLV);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            map.put("token_overlay_hint", string);
        }
        return map;
    }

    public final String a(BankPPSTxnStatus txnStatus) {
        int i10 = MY3jR.eszJ2B0a[txnStatus.ordinal()];
        if (i10 == 1) {
            return "SUI_Success_V1";
        }
        if (i10 == 2) {
            return "SUI_Failure_V1";
        }
        if (i10 != 3) {
            return i10 != 4 ? "" : "SUI_Deemed_V1";
        }
        return "SUI_Pending_V1";
    }
}
