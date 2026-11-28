package net.one97.paytm.nativesdk.instruments.upipush.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import easypay.manager.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.Limits;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b}\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0003\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\b\b\u0002\u0010#\u001a\u00020\u0006\u0012\b\b\u0002\u0010$\u001a\u00020\u0006\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b,\u0010-J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00104J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0014\u0010\u0089\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bHÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\f\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u0011\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00104J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u0096\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003J\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0099\u0001\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0002\u0010fJ\u0011\u0010\u009a\u0001\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0002\u0010kJ\n\u0010\u009b\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010\u009c\u0001\u001a\u00020\u0006HÆ\u0003J\f\u0010\u009d\u0001\u001a\u0004\u0018\u00010&HÆ\u0003J\f\u0010\u009e\u0001\u001a\u0004\u0018\u00010(HÆ\u0003J\u0011\u0010\u009f\u0001\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0002\u0010kJ\f\u0010 \u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¡\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008e\u0003\u0010¢\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010#\u001a\u00020\u00062\b\b\u0002\u0010$\u001a\u00020\u00062\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0003\u0010£\u0001J\u0016\u0010¤\u0001\u001a\u00020\u00062\n\u0010¥\u0001\u001a\u0005\u0018\u00010¦\u0001HÖ\u0003J\n\u0010§\u0001\u001a\u00020 HÖ\u0001J\n\u0010¨\u0001\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010/\"\u0004\b3\u00101R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00107\u001a\u0004\b\u0005\u00104\"\u0004\b5\u00106R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010/\"\u0004\b9\u00101R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010/\"\u0004\b;\u00101R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010/\"\u0004\b=\u00101R(\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR \u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010/\"\u0004\bC\u00101R \u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010/\"\u0004\bE\u00101R \u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010/\"\u0004\bG\u00101R \u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010/\"\u0004\bI\u00101R \u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010/\"\u0004\bK\u00101R \u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR \u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010/\"\u0004\bQ\u00101R \u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010/\"\u0004\bS\u00101R \u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR \u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00107\u001a\u0004\b\u001a\u00104\"\u0004\b\\\u00106R \u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010/\"\u0004\b^\u00101R&\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010?\"\u0004\b`\u0010AR \u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010/\"\u0004\bb\u00101R \u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010/\"\u0004\bd\u00101R\"\u0010\u001f\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010i\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010!\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010n\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001a\u0010#\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u001a\u0010$\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010p\"\u0004\bt\u0010rR \u0010%\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR \u0010'\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\"\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010n\u001a\u0004\b}\u0010k\"\u0004\b~\u0010mR!\u0010*\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\u007f\u0010/\"\u0005\b\u0080\u0001\u00101R\"\u0010+\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010/\"\u0005\b\u0082\u0001\u00101¨\u0006©\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/BaseVpaDetail;", "bank", "", "bankRegional", "isPrimary", "", "ifsc", HicDZW.KEY_ACC_REF_ID, "maskedAccountNumber", CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED, "", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/CredsAllowed;", CJRConstants.PASS_ACCT_TYPE, ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE, "paymentMode", "name", "mpinSet", "bankMetaData", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/BankMetaData;", "pgBankCode", "vpaId", "sourceMeta", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/SourceMeta;", "sourceDetails", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/SourceDetails;", PayUtility.IS_UPI_CREDIT_LINE, "pspName", "bankAccountFeatureList", "paymentInstrumentStatus", "sourcePaymentIdentifier", "priority", "", SDKConstants.KEY_PER_TXN_LIMIT, "", "mccNotAllowed", "tpvNotApplicable", "SourceInfoMessage", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/SourceInfoMessage;", "limits", "Lnet/one97/paytm/nativesdk/common/model/Limits;", "totalBalance", "bankLogoUrl", "bin", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/instruments/upipush/model/BankMetaData;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/instruments/upipush/model/SourceMeta;Lnet/one97/paytm/nativesdk/instruments/upipush/model/SourceDetails;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;ZZLnet/one97/paytm/nativesdk/instruments/upipush/model/SourceInfoMessage;Lnet/one97/paytm/nativesdk/common/model/Limits;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "getBank", "()Ljava/lang/String;", "setBank", "(Ljava/lang/String;)V", "getBankRegional", "setBankRegional", "()Ljava/lang/Boolean;", "setPrimary", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getIfsc", "setIfsc", "getAccRefId", "setAccRefId", "getMaskedAccountNumber", "setMaskedAccountNumber", "getCredsAllowed", "()Ljava/util/List;", "setCredsAllowed", "(Ljava/util/List;)V", "getAccountType", "setAccountType", "getPaymentType", "setPaymentType", "getPaymentMode", "setPaymentMode", "getName", "setName", "getMpinSet", "setMpinSet", "getBankMetaData", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/BankMetaData;", "setBankMetaData", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/BankMetaData;)V", "getPgBankCode", "setPgBankCode", "getVpaId", "setVpaId", "getSourceMeta", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/SourceMeta;", "setSourceMeta", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/SourceMeta;)V", "getSourceDetails", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/SourceDetails;", "setSourceDetails", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/SourceDetails;)V", "setUpiCreditLine", "getPspName", "setPspName", "getBankAccountFeatureList", "setBankAccountFeatureList", "getPaymentInstrumentStatus", "setPaymentInstrumentStatus", "getSourcePaymentIdentifier", "setSourcePaymentIdentifier", "getPriority", "()Ljava/lang/Integer;", "setPriority", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPerTxnLimit", "()Ljava/lang/Double;", "setPerTxnLimit", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getMccNotAllowed", "()Z", "setMccNotAllowed", "(Z)V", "getTpvNotApplicable", "setTpvNotApplicable", "getSourceInfoMessage", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/SourceInfoMessage;", "setSourceInfoMessage", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/SourceInfoMessage;)V", "getLimits", "()Lnet/one97/paytm/nativesdk/common/model/Limits;", "setLimits", "(Lnet/one97/paytm/nativesdk/common/model/Limits;)V", "getTotalBalance", "setTotalBalance", "getBankLogoUrl", "setBankLogoUrl", "getBin", "setBin", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/instruments/upipush/model/BankMetaData;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/instruments/upipush/model/SourceMeta;Lnet/one97/paytm/nativesdk/instruments/upipush/model/SourceDetails;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;ZZLnet/one97/paytm/nativesdk/instruments/upipush/model/SourceInfoMessage;Lnet/one97/paytm/nativesdk/common/model/Limits;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VpaBankAccountDetail extends BaseVpaDetail {
    public static final int $stable = 8;

    @SerializedName("sourceInfoMessage")
    private SourceInfoMessage SourceInfoMessage;

    @SerializedName(HicDZW.KEY_ACC_REF_ID)
    private String accRefId;

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private String accountType;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bank;

    @SerializedName("bankAccountFeatureList")
    private List<String> bankAccountFeatureList;

    @SerializedName("bankLogoUrl")
    private String bankLogoUrl;

    @SerializedName("bankMetaData")
    private BankMetaData bankMetaData;

    @SerializedName("bankRegional")
    private String bankRegional;

    @SerializedName("bin")
    private String bin;

    @SerializedName(CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED)
    private List<CredsAllowed> credsAllowed;

    @SerializedName("ifscCode")
    private String ifsc;

    @SerializedName("isPrimary")
    private Boolean isPrimary;

    @SerializedName(PayUtility.IS_UPI_CREDIT_LINE)
    private Boolean isUpiCreditLine;

    @SerializedName("limits")
    private Limits limits;

    @SerializedName("maskedAccountNumber")
    private String maskedAccountNumber;
    private boolean mccNotAllowed;

    @SerializedName("mpinSet")
    private String mpinSet;

    @SerializedName("name")
    private String name;

    @SerializedName("paymentInstrumentStatus")
    private String paymentInstrumentStatus;

    @SerializedName("paymentMode")
    private String paymentMode;

    @SerializedName(ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE)
    private String paymentType;

    @SerializedName(SDKConstants.KEY_PER_TXN_LIMIT)
    private Double perTxnLimit;

    @SerializedName("pgBankCode")
    private String pgBankCode;

    @SerializedName("priority")
    private Integer priority;

    @SerializedName("pspName")
    private String pspName;

    @SerializedName("sourceDetails")
    private SourceDetails sourceDetails;

    @SerializedName("sourceMeta")
    private SourceMeta sourceMeta;

    @SerializedName("sourcePaymentIdentifier")
    private String sourcePaymentIdentifier;

    @SerializedName("totalBalance")
    private Double totalBalance;
    private boolean tpvNotApplicable;

    @SerializedName("vpaId")
    private String vpaId;

    public VpaBankAccountDetail() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, IntCompanionObject.MAX_VALUE, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VpaBankAccountDetail copy$default(VpaBankAccountDetail vpaBankAccountDetail, String str, String str2, Boolean bool, String str3, String str4, String str5, List list, String str6, String str7, String str8, String str9, String str10, BankMetaData bankMetaData, String str11, String str12, SourceMeta sourceMeta, SourceDetails sourceDetails, Boolean bool2, String str13, List list2, String str14, String str15, Integer num, Double d10, boolean z10, boolean z11, SourceInfoMessage sourceInfoMessage, Limits limits, Double d11, String str16, String str17, int i10, Object obj) {
        String str18;
        String str19;
        String str20 = (i10 & 1) != 0 ? vpaBankAccountDetail.bank : str;
        String str21 = (i10 & 2) != 0 ? vpaBankAccountDetail.bankRegional : str2;
        Boolean bool3 = (i10 & 4) != 0 ? vpaBankAccountDetail.isPrimary : bool;
        String str22 = (i10 & 8) != 0 ? vpaBankAccountDetail.ifsc : str3;
        String str23 = (i10 & 16) != 0 ? vpaBankAccountDetail.accRefId : str4;
        String str24 = (i10 & 32) != 0 ? vpaBankAccountDetail.maskedAccountNumber : str5;
        List list3 = (i10 & 64) != 0 ? vpaBankAccountDetail.credsAllowed : list;
        String str25 = (i10 & 128) != 0 ? vpaBankAccountDetail.accountType : str6;
        String str26 = (i10 & 256) != 0 ? vpaBankAccountDetail.paymentType : str7;
        String str27 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? vpaBankAccountDetail.paymentMode : str8;
        String str28 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? vpaBankAccountDetail.name : str9;
        String str29 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? vpaBankAccountDetail.mpinSet : str10;
        BankMetaData bankMetaData2 = (i10 & 4096) != 0 ? vpaBankAccountDetail.bankMetaData : bankMetaData;
        String str30 = (i10 & 8192) != 0 ? vpaBankAccountDetail.pgBankCode : str11;
        String str31 = str20;
        String str32 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? vpaBankAccountDetail.vpaId : str12;
        SourceMeta sourceMeta2 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? vpaBankAccountDetail.sourceMeta : sourceMeta;
        SourceDetails sourceDetails2 = (i10 & 65536) != 0 ? vpaBankAccountDetail.sourceDetails : sourceDetails;
        Boolean bool4 = (i10 & 131072) != 0 ? vpaBankAccountDetail.isUpiCreditLine : bool2;
        String str33 = (i10 & 262144) != 0 ? vpaBankAccountDetail.pspName : str13;
        List list4 = (i10 & 524288) != 0 ? vpaBankAccountDetail.bankAccountFeatureList : list2;
        String str34 = (i10 & 1048576) != 0 ? vpaBankAccountDetail.paymentInstrumentStatus : str14;
        String str35 = (i10 & 2097152) != 0 ? vpaBankAccountDetail.sourcePaymentIdentifier : str15;
        Integer num2 = (i10 & 4194304) != 0 ? vpaBankAccountDetail.priority : num;
        Double d12 = (i10 & 8388608) != 0 ? vpaBankAccountDetail.perTxnLimit : d10;
        boolean z12 = (i10 & 16777216) != 0 ? vpaBankAccountDetail.mccNotAllowed : z10;
        boolean z13 = (i10 & 33554432) != 0 ? vpaBankAccountDetail.tpvNotApplicable : z11;
        SourceInfoMessage sourceInfoMessage2 = (i10 & 67108864) != 0 ? vpaBankAccountDetail.SourceInfoMessage : sourceInfoMessage;
        Limits limits2 = (i10 & 134217728) != 0 ? vpaBankAccountDetail.limits : limits;
        Double d13 = (i10 & 268435456) != 0 ? vpaBankAccountDetail.totalBalance : d11;
        String str36 = (i10 & 536870912) != 0 ? vpaBankAccountDetail.bankLogoUrl : str16;
        if ((i10 & 1073741824) != 0) {
            str19 = str36;
            str18 = vpaBankAccountDetail.bin;
        } else {
            str18 = str17;
            str19 = str36;
        }
        return vpaBankAccountDetail.copy(str31, str21, bool3, str22, str23, str24, list3, str25, str26, str27, str28, str29, bankMetaData2, str30, str32, sourceMeta2, sourceDetails2, bool4, str33, list4, str34, str35, num2, d12, z12, z13, sourceInfoMessage2, limits2, d13, str19, str18);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBank() {
        return this.bank;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getMpinSet() {
        return this.mpinSet;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final BankMetaData getBankMetaData() {
        return this.bankMetaData;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPgBankCode() {
        return this.pgBankCode;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getVpaId() {
        return this.vpaId;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final SourceMeta getSourceMeta() {
        return this.sourceMeta;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final SourceDetails getSourceDetails() {
        return this.sourceDetails;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getIsUpiCreditLine() {
        return this.isUpiCreditLine;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getPspName() {
        return this.pspName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBankRegional() {
        return this.bankRegional;
    }

    public final List<String> component20() {
        return this.bankAccountFeatureList;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getPaymentInstrumentStatus() {
        return this.paymentInstrumentStatus;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getSourcePaymentIdentifier() {
        return this.sourcePaymentIdentifier;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Integer getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Double getPerTxnLimit() {
        return this.perTxnLimit;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getMccNotAllowed() {
        return this.mccNotAllowed;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final boolean getTpvNotApplicable() {
        return this.tpvNotApplicable;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final SourceInfoMessage getSourceInfoMessage() {
        return this.SourceInfoMessage;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Limits getLimits() {
        return this.limits;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Double getTotalBalance() {
        return this.totalBalance;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsPrimary() {
        return this.isPrimary;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getBin() {
        return this.bin;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIfsc() {
        return this.ifsc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public final List<CredsAllowed> component7() {
        return this.credsAllowed;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPaymentType() {
        return this.paymentType;
    }

    public final VpaBankAccountDetail copy(String bank, String bankRegional, Boolean isPrimary, String ifsc, String accRefId, String maskedAccountNumber, List<CredsAllowed> credsAllowed, String accountType, String paymentType, String paymentMode, String name, String mpinSet, BankMetaData bankMetaData, String pgBankCode, String vpaId, SourceMeta sourceMeta, SourceDetails sourceDetails, Boolean isUpiCreditLine, String pspName, List<String> bankAccountFeatureList, String paymentInstrumentStatus, String sourcePaymentIdentifier, Integer priority, Double perTxnLimit, boolean mccNotAllowed, boolean tpvNotApplicable, SourceInfoMessage SourceInfoMessage, Limits limits, Double totalBalance, String bankLogoUrl, String bin) {
        return new VpaBankAccountDetail(bank, bankRegional, isPrimary, ifsc, accRefId, maskedAccountNumber, credsAllowed, accountType, paymentType, paymentMode, name, mpinSet, bankMetaData, pgBankCode, vpaId, sourceMeta, sourceDetails, isUpiCreditLine, pspName, bankAccountFeatureList, paymentInstrumentStatus, sourcePaymentIdentifier, priority, perTxnLimit, mccNotAllowed, tpvNotApplicable, SourceInfoMessage, limits, totalBalance, bankLogoUrl, bin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VpaBankAccountDetail)) {
            return false;
        }
        VpaBankAccountDetail vpaBankAccountDetail = (VpaBankAccountDetail) other;
        return Intrinsics.areEqual(this.bank, vpaBankAccountDetail.bank) && Intrinsics.areEqual(this.bankRegional, vpaBankAccountDetail.bankRegional) && Intrinsics.areEqual(this.isPrimary, vpaBankAccountDetail.isPrimary) && Intrinsics.areEqual(this.ifsc, vpaBankAccountDetail.ifsc) && Intrinsics.areEqual(this.accRefId, vpaBankAccountDetail.accRefId) && Intrinsics.areEqual(this.maskedAccountNumber, vpaBankAccountDetail.maskedAccountNumber) && Intrinsics.areEqual(this.credsAllowed, vpaBankAccountDetail.credsAllowed) && Intrinsics.areEqual(this.accountType, vpaBankAccountDetail.accountType) && Intrinsics.areEqual(this.paymentType, vpaBankAccountDetail.paymentType) && Intrinsics.areEqual(this.paymentMode, vpaBankAccountDetail.paymentMode) && Intrinsics.areEqual(this.name, vpaBankAccountDetail.name) && Intrinsics.areEqual(this.mpinSet, vpaBankAccountDetail.mpinSet) && Intrinsics.areEqual(this.bankMetaData, vpaBankAccountDetail.bankMetaData) && Intrinsics.areEqual(this.pgBankCode, vpaBankAccountDetail.pgBankCode) && Intrinsics.areEqual(this.vpaId, vpaBankAccountDetail.vpaId) && Intrinsics.areEqual(this.sourceMeta, vpaBankAccountDetail.sourceMeta) && Intrinsics.areEqual(this.sourceDetails, vpaBankAccountDetail.sourceDetails) && Intrinsics.areEqual(this.isUpiCreditLine, vpaBankAccountDetail.isUpiCreditLine) && Intrinsics.areEqual(this.pspName, vpaBankAccountDetail.pspName) && Intrinsics.areEqual(this.bankAccountFeatureList, vpaBankAccountDetail.bankAccountFeatureList) && Intrinsics.areEqual(this.paymentInstrumentStatus, vpaBankAccountDetail.paymentInstrumentStatus) && Intrinsics.areEqual(this.sourcePaymentIdentifier, vpaBankAccountDetail.sourcePaymentIdentifier) && Intrinsics.areEqual(this.priority, vpaBankAccountDetail.priority) && Intrinsics.areEqual((Object) this.perTxnLimit, (Object) vpaBankAccountDetail.perTxnLimit) && this.mccNotAllowed == vpaBankAccountDetail.mccNotAllowed && this.tpvNotApplicable == vpaBankAccountDetail.tpvNotApplicable && Intrinsics.areEqual(this.SourceInfoMessage, vpaBankAccountDetail.SourceInfoMessage) && Intrinsics.areEqual(this.limits, vpaBankAccountDetail.limits) && Intrinsics.areEqual((Object) this.totalBalance, (Object) vpaBankAccountDetail.totalBalance) && Intrinsics.areEqual(this.bankLogoUrl, vpaBankAccountDetail.bankLogoUrl) && Intrinsics.areEqual(this.bin, vpaBankAccountDetail.bin);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getBank() {
        return this.bank;
    }

    public final List<String> getBankAccountFeatureList() {
        return this.bankAccountFeatureList;
    }

    public final String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public final BankMetaData getBankMetaData() {
        return this.bankMetaData;
    }

    public final String getBankRegional() {
        return this.bankRegional;
    }

    public final String getBin() {
        return this.bin;
    }

    public final List<CredsAllowed> getCredsAllowed() {
        return this.credsAllowed;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final Limits getLimits() {
        return this.limits;
    }

    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public final boolean getMccNotAllowed() {
        return this.mccNotAllowed;
    }

    public final String getMpinSet() {
        return this.mpinSet;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPaymentInstrumentStatus() {
        return this.paymentInstrumentStatus;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final String getPaymentType() {
        return this.paymentType;
    }

    public final Double getPerTxnLimit() {
        return this.perTxnLimit;
    }

    public final String getPgBankCode() {
        return this.pgBankCode;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final String getPspName() {
        return this.pspName;
    }

    public final SourceDetails getSourceDetails() {
        return this.sourceDetails;
    }

    public final SourceInfoMessage getSourceInfoMessage() {
        return this.SourceInfoMessage;
    }

    public final SourceMeta getSourceMeta() {
        return this.sourceMeta;
    }

    public final String getSourcePaymentIdentifier() {
        return this.sourcePaymentIdentifier;
    }

    public final Double getTotalBalance() {
        return this.totalBalance;
    }

    public final boolean getTpvNotApplicable() {
        return this.tpvNotApplicable;
    }

    public final String getVpaId() {
        return this.vpaId;
    }

    public int hashCode() {
        String str = this.bank;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bankRegional;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isPrimary;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.ifsc;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accRefId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.maskedAccountNumber;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<CredsAllowed> list = this.credsAllowed;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.accountType;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.paymentType;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.paymentMode;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.name;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.mpinSet;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        BankMetaData bankMetaData = this.bankMetaData;
        int iHashCode13 = (iHashCode12 + (bankMetaData == null ? 0 : bankMetaData.hashCode())) * 31;
        String str11 = this.pgBankCode;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.vpaId;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        SourceMeta sourceMeta = this.sourceMeta;
        int iHashCode16 = (iHashCode15 + (sourceMeta == null ? 0 : sourceMeta.hashCode())) * 31;
        SourceDetails sourceDetails = this.sourceDetails;
        int iHashCode17 = (iHashCode16 + (sourceDetails == null ? 0 : sourceDetails.hashCode())) * 31;
        Boolean bool2 = this.isUpiCreditLine;
        int iHashCode18 = (iHashCode17 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str13 = this.pspName;
        int iHashCode19 = (iHashCode18 + (str13 == null ? 0 : str13.hashCode())) * 31;
        List<String> list2 = this.bankAccountFeatureList;
        int iHashCode20 = (iHashCode19 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str14 = this.paymentInstrumentStatus;
        int iHashCode21 = (iHashCode20 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.sourcePaymentIdentifier;
        int iHashCode22 = (iHashCode21 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Integer num = this.priority;
        int iHashCode23 = (iHashCode22 + (num == null ? 0 : num.hashCode())) * 31;
        Double d10 = this.perTxnLimit;
        int iHashCode24 = (((((iHashCode23 + (d10 == null ? 0 : d10.hashCode())) * 31) + Boolean.hashCode(this.mccNotAllowed)) * 31) + Boolean.hashCode(this.tpvNotApplicable)) * 31;
        SourceInfoMessage sourceInfoMessage = this.SourceInfoMessage;
        int iHashCode25 = (iHashCode24 + (sourceInfoMessage == null ? 0 : sourceInfoMessage.hashCode())) * 31;
        Limits limits = this.limits;
        int iHashCode26 = (iHashCode25 + (limits == null ? 0 : limits.hashCode())) * 31;
        Double d11 = this.totalBalance;
        int iHashCode27 = (iHashCode26 + (d11 == null ? 0 : d11.hashCode())) * 31;
        String str16 = this.bankLogoUrl;
        int iHashCode28 = (iHashCode27 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.bin;
        return iHashCode28 + (str17 != null ? str17.hashCode() : 0);
    }

    public final Boolean isPrimary() {
        return this.isPrimary;
    }

    public final Boolean isUpiCreditLine() {
        return this.isUpiCreditLine;
    }

    public final void setAccRefId(String str) {
        this.accRefId = str;
    }

    public final void setAccountType(String str) {
        this.accountType = str;
    }

    public final void setBank(String str) {
        this.bank = str;
    }

    public final void setBankAccountFeatureList(List<String> list) {
        this.bankAccountFeatureList = list;
    }

    public final void setBankLogoUrl(String str) {
        this.bankLogoUrl = str;
    }

    public final void setBankMetaData(BankMetaData bankMetaData) {
        this.bankMetaData = bankMetaData;
    }

    public final void setBankRegional(String str) {
        this.bankRegional = str;
    }

    public final void setBin(String str) {
        this.bin = str;
    }

    public final void setCredsAllowed(List<CredsAllowed> list) {
        this.credsAllowed = list;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setLimits(Limits limits) {
        this.limits = limits;
    }

    public final void setMaskedAccountNumber(String str) {
        this.maskedAccountNumber = str;
    }

    public final void setMccNotAllowed(boolean z10) {
        this.mccNotAllowed = z10;
    }

    public final void setMpinSet(String str) {
        this.mpinSet = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPaymentInstrumentStatus(String str) {
        this.paymentInstrumentStatus = str;
    }

    public final void setPaymentMode(String str) {
        this.paymentMode = str;
    }

    public final void setPaymentType(String str) {
        this.paymentType = str;
    }

    public final void setPerTxnLimit(Double d10) {
        this.perTxnLimit = d10;
    }

    public final void setPgBankCode(String str) {
        this.pgBankCode = str;
    }

    public final void setPrimary(Boolean bool) {
        this.isPrimary = bool;
    }

    public final void setPriority(Integer num) {
        this.priority = num;
    }

    public final void setPspName(String str) {
        this.pspName = str;
    }

    public final void setSourceDetails(SourceDetails sourceDetails) {
        this.sourceDetails = sourceDetails;
    }

    public final void setSourceInfoMessage(SourceInfoMessage sourceInfoMessage) {
        this.SourceInfoMessage = sourceInfoMessage;
    }

    public final void setSourceMeta(SourceMeta sourceMeta) {
        this.sourceMeta = sourceMeta;
    }

    public final void setSourcePaymentIdentifier(String str) {
        this.sourcePaymentIdentifier = str;
    }

    public final void setTotalBalance(Double d10) {
        this.totalBalance = d10;
    }

    public final void setTpvNotApplicable(boolean z10) {
        this.tpvNotApplicable = z10;
    }

    public final void setUpiCreditLine(Boolean bool) {
        this.isUpiCreditLine = bool;
    }

    public final void setVpaId(String str) {
        this.vpaId = str;
    }

    public String toString() {
        return "VpaBankAccountDetail(bank=" + this.bank + ", bankRegional=" + this.bankRegional + ", isPrimary=" + this.isPrimary + ", ifsc=" + this.ifsc + ", accRefId=" + this.accRefId + ", maskedAccountNumber=" + this.maskedAccountNumber + ", credsAllowed=" + this.credsAllowed + ", accountType=" + this.accountType + ", paymentType=" + this.paymentType + ", paymentMode=" + this.paymentMode + ", name=" + this.name + ", mpinSet=" + this.mpinSet + ", bankMetaData=" + this.bankMetaData + ", pgBankCode=" + this.pgBankCode + ", vpaId=" + this.vpaId + ", sourceMeta=" + this.sourceMeta + ", sourceDetails=" + this.sourceDetails + ", isUpiCreditLine=" + this.isUpiCreditLine + ", pspName=" + this.pspName + ", bankAccountFeatureList=" + this.bankAccountFeatureList + ", paymentInstrumentStatus=" + this.paymentInstrumentStatus + ", sourcePaymentIdentifier=" + this.sourcePaymentIdentifier + ", priority=" + this.priority + ", perTxnLimit=" + this.perTxnLimit + ", mccNotAllowed=" + this.mccNotAllowed + ", tpvNotApplicable=" + this.tpvNotApplicable + ", SourceInfoMessage=" + this.SourceInfoMessage + ", limits=" + this.limits + ", totalBalance=" + this.totalBalance + ", bankLogoUrl=" + this.bankLogoUrl + ", bin=" + this.bin + ")";
    }

    public /* synthetic */ VpaBankAccountDetail(String str, String str2, Boolean bool, String str3, String str4, String str5, List list, String str6, String str7, String str8, String str9, String str10, BankMetaData bankMetaData, String str11, String str12, SourceMeta sourceMeta, SourceDetails sourceDetails, Boolean bool2, String str13, List list2, String str14, String str15, Integer num, Double d10, boolean z10, boolean z11, SourceInfoMessage sourceInfoMessage, Limits limits, Double d11, String str16, String str17, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : bool, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : list, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : str7, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str8, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str9, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str10, (i10 & 4096) != 0 ? null : bankMetaData, (i10 & 8192) != 0 ? null : str11, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str12, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : sourceMeta, (i10 & 65536) != 0 ? null : sourceDetails, (i10 & 131072) != 0 ? null : bool2, (i10 & 262144) != 0 ? null : str13, (i10 & 524288) != 0 ? null : list2, (i10 & 1048576) != 0 ? null : str14, (i10 & 2097152) != 0 ? null : str15, (i10 & 4194304) != 0 ? null : num, (i10 & 8388608) != 0 ? null : d10, (i10 & 16777216) != 0 ? false : z10, (i10 & 33554432) == 0 ? z11 : false, (i10 & 67108864) != 0 ? null : sourceInfoMessage, (i10 & 134217728) != 0 ? null : limits, (i10 & 268435456) != 0 ? null : d11, (i10 & 536870912) != 0 ? null : str16, (i10 & 1073741824) != 0 ? null : str17);
    }

    public VpaBankAccountDetail(String str, String str2, Boolean bool, String str3, String str4, String str5, List<CredsAllowed> list, String str6, String str7, String str8, String str9, String str10, BankMetaData bankMetaData, String str11, String str12, SourceMeta sourceMeta, SourceDetails sourceDetails, Boolean bool2, String str13, List<String> list2, String str14, String str15, Integer num, Double d10, boolean z10, boolean z11, SourceInfoMessage sourceInfoMessage, Limits limits, Double d11, String str16, String str17) {
        this.bank = str;
        this.bankRegional = str2;
        this.isPrimary = bool;
        this.ifsc = str3;
        this.accRefId = str4;
        this.maskedAccountNumber = str5;
        this.credsAllowed = list;
        this.accountType = str6;
        this.paymentType = str7;
        this.paymentMode = str8;
        this.name = str9;
        this.mpinSet = str10;
        this.bankMetaData = bankMetaData;
        this.pgBankCode = str11;
        this.vpaId = str12;
        this.sourceMeta = sourceMeta;
        this.sourceDetails = sourceDetails;
        this.isUpiCreditLine = bool2;
        this.pspName = str13;
        this.bankAccountFeatureList = list2;
        this.paymentInstrumentStatus = str14;
        this.sourcePaymentIdentifier = str15;
        this.priority = num;
        this.perTxnLimit = d10;
        this.mccNotAllowed = z10;
        this.tpvNotApplicable = z11;
        this.SourceInfoMessage = sourceInfoMessage;
        this.limits = limits;
        this.totalBalance = d11;
        this.bankLogoUrl = str16;
        this.bin = str17;
    }
}
