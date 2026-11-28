package com.paytmbank.bankmt;

import X7.bmQ.LXsi;
import android.content.Context;
import android.content.Intent;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.ppssdk.model.BankPPPSMetaInfo;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSPostTxnAnalyticsDataModel;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.BankPPSTxnReferenceInfo;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSSourceVertical;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSUITheme;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: renamed from: com.paytmbank.bankmt.EfnyevO, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b5\n\u0002\u0010\u0006\n\u0002\b&\n\u0002\u0010\t\n\u0002\bA\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010\u001f\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001dj\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b`\u001e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\u0019\u0010#J\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\u001f\u0010#J\u000f\u0010$\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b$\u0010\u001cJ\u000f\u0010%\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b%\u0010\u001cJ\u000f\u0010&\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b&\u0010\u001cJ\r\u0010'\u001a\u00020\u000b¢\u0006\u0004\b'\u0010\u001cJ\u000f\u0010(\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b(\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b\u001f\u0010,JO\u0010\u001f\u001a\u0002062\u0006\u0010.\u001a\u00020-2\u0016\u00101\u001a\u0012\u0012\u0004\u0012\u00020\u000b0/j\b\u0012\u0004\u0012\u00020\u000b`02\b\b\u0002\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000f2\u0006\u00105\u001a\u0002042\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u00107J\u001d\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u00108\u001a\u00020!¢\u0006\u0004\b\u001f\u00109J\u0010\u0010:\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b:\u0010\u001cJ\u0010\u0010<\u001a\u00020;HÖ\u0001¢\u0006\u0004\b<\u0010=J\u001a\u0010@\u001a\u00020\u000f2\b\u0010?\u001a\u0004\u0018\u00010>HÖ\u0003¢\u0006\u0004\b@\u0010AR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010B\u001a\u0004\bC\u0010DR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010E\u001a\u0004\bF\u0010GR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010H\u001a\u0004\bI\u0010JR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR*\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010S\u001a\u0004\bT\u0010UR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010V\u001a\u0004\bW\u0010X\"\u0004\b\u001f\u0010YR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\"\u0010f\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010V\u001a\u0004\bd\u0010X\"\u0004\be\u0010YR$\u0010k\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\b_\u0010\u001c\"\u0004\bi\u0010jR$\u0010o\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010h\u001a\u0004\bm\u0010\u001c\"\u0004\bn\u0010jR$\u0010q\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010h\u001a\u0004\b\u001f\u0010\u001c\"\u0004\bp\u0010jR\"\u0010r\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010V\u001a\u0004\br\u0010X\"\u0004\bs\u0010YR\"\u0010{\u001a\u00020t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u0016\u0010}\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010VR\u0018\u0010\u007f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010hR'\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u0080\u0001\u0010h\u001a\u0004\b\u0019\u0010\u001c\"\u0005\b\u0081\u0001\u0010jR(\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010h\u001a\u0005\b\u0084\u0001\u0010\u001c\"\u0005\b\u0085\u0001\u0010jR'\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bd\u0010h\u001a\u0005\b\u0087\u0001\u0010\u001c\"\u0005\b\u0088\u0001\u0010jR'\u0010\u008e\u0001\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bW\u0010\u008a\u0001\u001a\u0005\b\u008b\u0001\u0010=\"\u0006\b\u008c\u0001\u0010\u008d\u0001R(\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010h\u001a\u0005\b\u0090\u0001\u0010\u001c\"\u0005\b\u0091\u0001\u0010jR(\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010h\u001a\u0005\b\u0094\u0001\u0010\u001c\"\u0005\b\u0095\u0001\u0010jR(\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010h\u001a\u0005\b\u0098\u0001\u0010\u001c\"\u0005\b\u0099\u0001\u0010jR,\u0010¢\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R(\u0010¦\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b£\u0001\u0010h\u001a\u0005\b¤\u0001\u0010\u001c\"\u0005\b¥\u0001\u0010jR%\u0010©\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b§\u0001\u0010V\u001a\u0004\b~\u0010X\"\u0005\b¨\u0001\u0010YR&\u0010«\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bª\u0001\u0010V\u001a\u0005\b«\u0001\u0010X\"\u0005\b¬\u0001\u0010YR$\u0010®\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\bv\u0010V\u001a\u0004\bu\u0010X\"\u0005\b\u00ad\u0001\u0010YR'\u0010±\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b¯\u0001\u0010h\u001a\u0004\bK\u0010\u001c\"\u0005\b°\u0001\u0010jR&\u0010´\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b²\u0001\u0010V\u001a\u0005\b\u0080\u0001\u0010X\"\u0005\b³\u0001\u0010YR&\u0010¶\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bµ\u0001\u0010V\u001a\u0005\b¶\u0001\u0010X\"\u0005\b·\u0001\u0010YR&\u0010¹\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¸\u0001\u0010V\u001a\u0005\b¹\u0001\u0010X\"\u0005\bº\u0001\u0010YR'\u0010¼\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u008a\u0001\u0010h\u001a\u0004\bl\u0010\u001c\"\u0005\b»\u0001\u0010jR&\u0010¿\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b½\u0001\u0010V\u001a\u0005\b\u0083\u0001\u0010X\"\u0005\b¾\u0001\u0010YR&\u0010Á\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÀ\u0001\u0010V\u001a\u0005\bÁ\u0001\u0010X\"\u0005\bÂ\u0001\u0010YR%\u0010Å\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\bÃ\u0001\u0010V\u001a\u0004\b|\u0010X\"\u0005\bÄ\u0001\u0010YR&\u0010Ç\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÆ\u0001\u0010V\u001a\u0005\bÇ\u0001\u0010X\"\u0005\bÈ\u0001\u0010YR&\u0010Ê\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÉ\u0001\u0010V\u001a\u0005\bÊ\u0001\u0010X\"\u0005\bË\u0001\u0010YR(\u0010Ï\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÌ\u0001\u0010h\u001a\u0005\bÍ\u0001\u0010\u001c\"\u0005\bÎ\u0001\u0010jR&\u0010Ò\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\bÐ\u0001\u0010V\u001a\u0005\b\u008f\u0001\u0010X\"\u0005\bÑ\u0001\u0010YR'\u0010Õ\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0005\bÓ\u0001\u0010h\u001a\u0004\bg\u0010\u001c\"\u0005\bÔ\u0001\u0010jR'\u0010Ø\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0005\bÖ\u0001\u0010h\u001a\u0004\bc\u0010\u001c\"\u0005\b×\u0001\u0010jR'\u0010Û\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0005\bÙ\u0001\u0010h\u001a\u0004\bO\u0010\u001c\"\u0005\bÚ\u0001\u0010j¨\u0006Ü\u0001"}, d2 = {"Lcom/paytmbank/bankmt/EfnyevO;", "Lcom/paytmbank/bankmt/Mxizm49z;", "Lcom/paytmbank/bankmt/GMtmhHQ;", "pageHeader", "Lcom/paytmbank/bankmt/SiyNFU;", "primaryCard", "Lcom/paytmbank/bankmt/VVpVRy;", "showUpFrontPopUp", "Lcom/paytmbank/bankmt/AAnYcst;", "timeLinesAsSecondaryCard", "", "", "timelineData", "Lcom/paytmbank/bankmt/O5Z56VT6;", "txnDetails", "", "isUPICC", "Lcom/paytmbank/bankmt/Kb9URZ;", "retryInfo", "Lcom/paytmbank/bankmt/PEHS84h;", "storeFront", "<init>", "(Lcom/paytmbank/bankmt/GMtmhHQ;Lcom/paytmbank/bankmt/SiyNFU;Lcom/paytmbank/bankmt/VVpVRy;Lcom/paytmbank/bankmt/AAnYcst;Ljava/util/Map;Lcom/paytmbank/bankmt/O5Z56VT6;ZLcom/paytmbank/bankmt/Kb9URZ;Lcom/paytmbank/bankmt/PEHS84h;)V", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)Ljava/lang/String;", "g", "()Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/content/Context;)Ljava/util/HashMap;", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;", "txnStatus", "(Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;)Ljava/lang/String;", "c", "h", "i", "n", "d", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "(Landroid/content/Intent;)V", "Lcom/paytmbank/bankmt/S104V;", "state", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "bottomListLogos", "sourcePos", "isLottieAnimationEnabled", "", "lottieAnimationProgressPercentage", "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "(Lcom/paytmbank/bankmt/S104V;Ljava/util/ArrayList;Ljava/lang/String;ZFLandroid/content/Context;)Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "status", "(Landroid/content/Context;Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;)Ljava/lang/String;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lcom/paytmbank/bankmt/GMtmhHQ;", "getPageHeader", "()Lcom/paytmbank/bankmt/GMtmhHQ;", "Lcom/paytmbank/bankmt/SiyNFU;", "getPrimaryCard", "()Lcom/paytmbank/bankmt/SiyNFU;", "Lcom/paytmbank/bankmt/VVpVRy;", "getShowUpFrontPopUp", "()Lcom/paytmbank/bankmt/VVpVRy;", "e", "Lcom/paytmbank/bankmt/AAnYcst;", "getTimeLinesAsSecondaryCard", "()Lcom/paytmbank/bankmt/AAnYcst;", "f", "Ljava/util/Map;", "getTimelineData", "()Ljava/util/Map;", "Lcom/paytmbank/bankmt/O5Z56VT6;", "o", "()Lcom/paytmbank/bankmt/O5Z56VT6;", "Z", "v", "()Z", "(Z)V", "Lcom/paytmbank/bankmt/Kb9URZ;", "getRetryInfo", "()Lcom/paytmbank/bankmt/Kb9URZ;", "setRetryInfo", "(Lcom/paytmbank/bankmt/Kb9URZ;)V", "j", "Lcom/paytmbank/bankmt/PEHS84h;", "getStoreFront", "()Lcom/paytmbank/bankmt/PEHS84h;", "k", "u", "setOnlyMidFlow", "isOnlyMidFlow", "l", "Ljava/lang/String;", "setPhoneNumber", "(Ljava/lang/String;)V", "phoneNumber", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "getName", "setName", "name", "setAmount", "amount", "isPcf", "setPcf", "", "p", p497q7.SFMiYa.DEBIT_BANK, "getPcfAmount", "()D", "setPcfAmount", "(D)V", "pcfAmount", "q", "isEmi", "r", "emiMessage", "s", "setComment", "comment", "t", "getPaymentMode", "setPaymentMode", "paymentMode", "getUid", "setUid", AddMoneyConstants.KEY_UID, "I", "getLaunchFrom", "setLaunchFrom", "(I)V", "launchFrom", "w", "getOrderId", "setOrderId", "orderId", "x", "getMid", "setMid", "mid", "y", "getDeductedFromText", "setDeductedFromText", "deductedFromText", "", "z", "Ljava/lang/Long;", "getTxnStartTimestamp", "()Ljava/lang/Long;", "setTxnStartTimestamp", "(Ljava/lang/Long;)V", "txnStartTimestamp", PaymentBankConstants.EXTRA_ALL_SLFD, "getVerifiedName", "setVerifiedName", "verifiedName", "B", "setFromDeeplink", "isFromDeeplink", p497q7.SFMiYa.CREDIT_BANK, "isOfflinePG", "setOfflinePG", "setBackPressOfflinePG", "isBackPressOfflinePG", "E", "setMerchantLogo", "merchantLogo", "F", "setFromMobileNumber", "isFromMobileNumber", "G", "isStaticQrRepeatPaymentEligible", "setStaticQrRepeatPaymentEligible", "H", "isStaticQr", "setStaticQr", "setScanResult", p497q7.SFMiYa.SP_SCAN_RESULT, "J", "setLinkBasedPayment", "isLinkBasedPayment", "K", "isOfflineUpiDeeplink", "setOfflineUpiDeeplink", "L", "setFromAppEvoke", "isFromAppEvoke", "M", "isFromChat", "setFromChat", "N", "isAmountAlreadyPresent", "setAmountAlreadyPresent", "O", "getBankLogoURL", "setBankLogoURL", "bankLogoURL", "P", "setUpiInstant", "isUpiInstant", "Q", "setRefId", "refId", "R", "setQrCodeId", "qrCodeId", "S", "setMerchantVPA", "merchantVPA", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PPSTransactionResponse extends Mxizm49z {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    public String verifiedName;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    public boolean isFromDeeplink;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    public boolean isOfflinePG;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    public boolean isBackPressOfflinePG;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    public String merchantLogo;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    public boolean isFromMobileNumber;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    public boolean isStaticQrRepeatPaymentEligible;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    public boolean isStaticQr;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    public String scanResult;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    public boolean isLinkBasedPayment;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    public boolean isOfflineUpiDeeplink;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    public boolean isFromAppEvoke;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    public boolean isFromChat;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    public boolean isAmountAlreadyPresent;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    public String bankLogoURL;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    @SerializedName("isUpiInstant")
    private boolean isUpiInstant;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @SerializedName("refId")
    private String refId;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    @SerializedName("qrCodeId")
    private String qrCodeId;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata */
    @SerializedName("merchantVPA")
    private String merchantVPA;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(SFAsyncDataSourceManager.DESTINATION_HEADER)
    private final Header pageHeader;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("pCard")
    private final PrimaryCard primaryCard;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("showUpFront")
    private final ErrorPopUp showUpFrontPopUp;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("timeline")
    private final TimeLines timeLinesAsSecondaryCard;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("timeLinesData")
    private final Map<String, TimeLines> timelineData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("txnDetails")
    private final TxnDetails txnDetails;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    public boolean isUPICC;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    public Kb9URZ retryInfo;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("storeFront")
    private final StoreFront storeFront;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public boolean isOnlyMidFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public String phoneNumber;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public String name;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public String amount;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @SerializedName("isPcf")
    private boolean isPcf;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @SerializedName("pcfAmount")
    private double pcfAmount;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public boolean isEmi;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public String emiMessage;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public String comment;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public String paymentMode;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public String uid;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public int launchFrom;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public String orderId;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public String mid;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public String deductedFromText;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public Long txnStartTimestamp;

    /* JADX INFO: renamed from: com.paytmbank.bankmt.EfnyevO$MY3jR */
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

    public PPSTransactionResponse() {
        this(null, null, null, null, null, null, false, null, null, 511, null);
    }

    public final void a(boolean z10) {
        this.isUPICC = z10;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    public final String c() {
        TxnDetails txnDetails = this.txnDetails;
        String mId = txnDetails != null ? txnDetails.getMId() : null;
        if (mId == null || mId.length() == 0) {
            return this.mid;
        }
        TxnDetails txnDetails2 = this.txnDetails;
        if (txnDetails2 != null) {
            return txnDetails2.getMId();
        }
        return null;
    }

    public final String d() {
        String str = this.name;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return this.name;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getMerchantLogo() {
        return this.merchantLogo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PPSTransactionResponse)) {
            return false;
        }
        PPSTransactionResponse pPSTransactionResponse = (PPSTransactionResponse) other;
        return Intrinsics.areEqual(this.pageHeader, pPSTransactionResponse.pageHeader) && Intrinsics.areEqual(this.primaryCard, pPSTransactionResponse.primaryCard) && Intrinsics.areEqual(this.showUpFrontPopUp, pPSTransactionResponse.showUpFrontPopUp) && Intrinsics.areEqual(this.timeLinesAsSecondaryCard, pPSTransactionResponse.timeLinesAsSecondaryCard) && Intrinsics.areEqual(this.timelineData, pPSTransactionResponse.timelineData) && Intrinsics.areEqual(this.txnDetails, pPSTransactionResponse.txnDetails) && this.isUPICC == pPSTransactionResponse.isUPICC && Intrinsics.areEqual(this.retryInfo, pPSTransactionResponse.retryInfo) && Intrinsics.areEqual(this.storeFront, pPSTransactionResponse.storeFront);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getMerchantVPA() {
        return this.merchantVPA;
    }

    public final String g() {
        List messages;
        Message message;
        PrimaryCard primaryCard = this.primaryCard;
        if (primaryCard == null || (messages = primaryCard.getMessages()) == null || (message = (Message) messages.get(0)) == null) {
            return null;
        }
        String value = message.getTitle().getValue();
        Label subTitle = message.getSubTitle();
        String value2 = subTitle != null ? subTitle.getValue() : null;
        if (value2 == null || StringsKt.isBlank(value2)) {
            return value;
        }
        Label subTitle2 = message.getSubTitle();
        return value + " " + (subTitle2 != null ? subTitle2.getValue() : null);
    }

    public final String h() {
        TxnDetails txnDetails = this.txnDetails;
        String orderId = txnDetails != null ? txnDetails.getOrderId() : null;
        if (orderId == null || orderId.length() == 0) {
            return this.orderId;
        }
        TxnDetails txnDetails2 = this.txnDetails;
        if (txnDetails2 != null) {
            return txnDetails2.getOrderId();
        }
        return null;
    }

    public int hashCode() {
        Header header = this.pageHeader;
        int iHashCode = (header == null ? 0 : header.hashCode()) * 31;
        PrimaryCard primaryCard = this.primaryCard;
        int iHashCode2 = (iHashCode + (primaryCard == null ? 0 : primaryCard.hashCode())) * 31;
        ErrorPopUp errorPopUp = this.showUpFrontPopUp;
        int iHashCode3 = (iHashCode2 + (errorPopUp == null ? 0 : errorPopUp.hashCode())) * 31;
        TimeLines timeLines = this.timeLinesAsSecondaryCard;
        int iHashCode4 = (iHashCode3 + (timeLines == null ? 0 : timeLines.hashCode())) * 31;
        Map<String, TimeLines> map = this.timelineData;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        TxnDetails txnDetails = this.txnDetails;
        int iHashCode6 = (((iHashCode5 + (txnDetails == null ? 0 : txnDetails.hashCode())) * 31) + Boolean.hashCode(this.isUPICC)) * 31;
        Kb9URZ kb9URZ = this.retryInfo;
        int iHashCode7 = (iHashCode6 + (kb9URZ == null ? 0 : kb9URZ.hashCode())) * 31;
        StoreFront storeFront = this.storeFront;
        return iHashCode7 + (storeFront != null ? storeFront.hashCode() : 0);
    }

    public final String i() {
        String payMode;
        String str = this.paymentMode;
        if (str != null && str.length() != 0) {
            return this.paymentMode;
        }
        TxnDetails txnDetails = this.txnDetails;
        return (txnDetails == null || (payMode = txnDetails.getPayMode()) == null) ? "" : payMode;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getQrCodeId() {
        return this.qrCodeId;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getScanResult() {
        return this.scanResult;
    }

    public final String n() {
        Object amount;
        TxnDetails txnDetails = this.txnDetails;
        if (txnDetails == null || (amount = txnDetails.getAmount()) == null) {
            amount = this.amount;
        }
        return String.valueOf(amount);
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final TxnDetails getTxnDetails() {
        return this.txnDetails;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getIsBackPressOfflinePG() {
        return this.isBackPressOfflinePG;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsFromAppEvoke() {
        return this.isFromAppEvoke;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getIsFromDeeplink() {
        return this.isFromDeeplink;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getIsFromMobileNumber() {
        return this.isFromMobileNumber;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getIsLinkBasedPayment() {
        return this.isLinkBasedPayment;
    }

    public String toString() {
        return "PPSTransactionResponse(pageHeader=" + this.pageHeader + ", primaryCard=" + this.primaryCard + ", showUpFrontPopUp=" + this.showUpFrontPopUp + ", timeLinesAsSecondaryCard=" + this.timeLinesAsSecondaryCard + ", timelineData=" + this.timelineData + ", txnDetails=" + this.txnDetails + ", isUPICC=" + this.isUPICC + ", retryInfo=" + this.retryInfo + ", storeFront=" + this.storeFront + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsOnlyMidFlow() {
        return this.isOnlyMidFlow;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getIsUPICC() {
        return this.isUPICC;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final boolean getIsUpiInstant() {
        return this.isUpiInstant;
    }

    public /* synthetic */ PPSTransactionResponse(Header header, PrimaryCard primaryCard, ErrorPopUp errorPopUp, TimeLines timeLines, Map map, TxnDetails txnDetails, boolean z10, Kb9URZ kb9URZ, StoreFront storeFront, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : header, (i10 & 2) != 0 ? null : primaryCard, (i10 & 4) != 0 ? null : errorPopUp, (i10 & 8) != 0 ? null : timeLines, (i10 & 16) != 0 ? null : map, (i10 & 32) != 0 ? null : txnDetails, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? null : kb9URZ, (i10 & 256) != 0 ? null : storeFront);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    public final String b(Context context) {
        String pcfSubtext;
        String str;
        if (this.isEmi && (str = this.emiMessage) != null && !StringsKt.isBlank(str)) {
            String str2 = this.emiMessage;
            return str2 == null ? "" : str2;
        }
        if (!this.isPcf || this.pcfAmount <= 0.0d) {
            return "";
        }
        TxnDetails txnDetails = this.txnDetails;
        if (txnDetails != null && (pcfSubtext = txnDetails.getPcfSubtext()) != null) {
            return pcfSubtext;
        }
        String string = context.getString(Kuh1mAB7.bank_mt_wallet_post_txn_convenience_fee_msg, String.valueOf(this.pcfAmount));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public PPSTransactionResponse(Header header, PrimaryCard primaryCard, ErrorPopUp errorPopUp, TimeLines timeLines, Map map, TxnDetails txnDetails, boolean z10, Kb9URZ kb9URZ, StoreFront storeFront) {
        this.pageHeader = header;
        this.primaryCard = primaryCard;
        this.showUpFrontPopUp = errorPopUp;
        this.timeLinesAsSecondaryCard = timeLines;
        this.timelineData = map;
        this.txnDetails = txnDetails;
        this.isUPICC = z10;
        this.retryInfo = kb9URZ;
        this.storeFront = storeFront;
        this.launchFrom = -1;
        this.isStaticQrRepeatPaymentEligible = true;
    }

    public final void a(Intent intent) {
        if (intent != null) {
            this.isOnlyMidFlow = intent.getBooleanExtra("isOnlyMidFlow", false);
            this.phoneNumber = intent.getStringExtra(ScanNPayPaymentsConstants.KEY_PHONE_NO);
            this.name = intent.getStringExtra("name");
            this.amount = intent.getStringExtra("amount");
            this.isPcf = intent.getBooleanExtra("is_pcf", false);
            this.pcfAmount = intent.getDoubleExtra("pcf_amount", 0.0d);
            this.isEmi = intent.getBooleanExtra(ScanNPayPaymentsConstants.IS_EMI_MODE, false);
            this.emiMessage = intent.getStringExtra(ScanNPayPaymentsConstants.EMI_MESSAGE);
            this.comment = intent.getStringExtra("comment");
            this.paymentMode = intent.getStringExtra("pay_mode");
            this.uid = intent.getStringExtra("unique_identifier");
            this.launchFrom = intent.getIntExtra("launchFrom", RFQ3AA8.PAY.b());
            this.orderId = intent.getStringExtra("order_id");
            this.refId = intent.getStringExtra("ref_id");
            this.mid = intent.getStringExtra("mid");
            this.deductedFromText = intent.getStringExtra(ScanNPayPaymentsConstants.KEY_DEDUCTED_FROM_TEXT);
            Serializable serializableExtra = intent.getSerializableExtra(ScanNPayPaymentsConstants.P2M_PAYMENT_STARTED_TIMESTAMP);
            this.txnStartTimestamp = serializableExtra instanceof Long ? (Long) serializableExtra : null;
            this.verifiedName = intent.getStringExtra(ScanNPayPaymentsConstants.P2M_MERCHANT_VERIFIED_NAME);
            this.isFromDeeplink = intent.getBooleanExtra("is_from_deeplink", false);
            this.isOfflinePG = intent.getBooleanExtra(ScanNPayPaymentsConstants.KEY_OFFLINE_PG, false);
            this.isBackPressOfflinePG = intent.getBooleanExtra(ScanNPayPaymentsConstants.KEY_BACKPRESS_OFFLINE_PG, false);
            this.merchantLogo = intent.getStringExtra("merchant_logo");
            this.isFromMobileNumber = intent.getBooleanExtra(LXsi.bbakdbxn, false);
            this.isStaticQrRepeatPaymentEligible = intent.getBooleanExtra("is_static_qr_repeat_payment_eligible", true);
            this.isStaticQr = intent.getBooleanExtra("is_static_qr", false);
            this.scanResult = intent.getStringExtra("scan_result");
            this.isLinkBasedPayment = intent.getBooleanExtra("is_link_based_payment", false);
            this.isOfflineUpiDeeplink = intent.getBooleanExtra("isFromOfflineUPIDeepLink", false);
            this.isFromAppEvoke = intent.getBooleanExtra("is_from_app_evoke", false);
            this.isFromChat = intent.getBooleanExtra("is_from_chat", false);
            this.isAmountAlreadyPresent = intent.getBooleanExtra(ScanNPayPaymentsConstants.IS_AMOUNT_ALREADY_PRESENT, false);
            this.bankLogoURL = intent.getStringExtra(ScanNPayPaymentsConstants.BANK_LOGO_URL);
            this.isUpiInstant = intent.getBooleanExtra("is_upi_instant", false);
            this.qrCodeId = intent.getStringExtra("qr_code_id");
            this.merchantVPA = intent.getStringExtra("MERCHANT_VPA");
        }
    }

    public final String b(BankPPSTxnStatus txnStatus) {
        Label sfUrl;
        String value;
        if (txnStatus == BankPPSTxnStatus.PROCESSING) {
            value = com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR.eszJ2B0a.zPJpxWz(true);
        } else {
            StoreFront storeFront = this.storeFront;
            if (storeFront == null || (sfUrl = storeFront.getSfUrl()) == null || (value = sfUrl.getValue()) == null) {
                return null;
            }
        }
        return p497q7.Lx1jI.aXYSYCVY(NUIvmoc.zPJpxWz(), value);
    }

    public static /* synthetic */ BankPPSPostTransactionUIDataModel a(PPSTransactionResponse pPSTransactionResponse, S104V s104v, ArrayList arrayList, String str, boolean z10, float f10, Context context, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = PostPaymentConstants.PPS_SOURCE_POSITION;
        }
        return pPSTransactionResponse.a(s104v, arrayList, str, z10, f10, context);
    }

    /* JADX WARN: Code duplicated, block: B:295:0x03b3 A[PHI: r16 r33
  0x03b3: PHI (r16v1 boolean) = (r16v0 boolean), (r16v0 boolean), (r10v0 boolean), (r10v0 boolean), (r16v11 boolean) binds: [B:291:0x03a5, B:293:0x03ab, B:229:0x02ea, B:231:0x02f0, B:163:0x0208] A[DONT_GENERATE, DONT_INLINE]
  0x03b3: PHI (r33v1 com.paytmbank.ppssdk.model.BankPPSTxnMeta) = 
  (r33v0 com.paytmbank.ppssdk.model.BankPPSTxnMeta)
  (r33v0 com.paytmbank.ppssdk.model.BankPPSTxnMeta)
  (r33v7 com.paytmbank.ppssdk.model.BankPPSTxnMeta)
  (r33v7 com.paytmbank.ppssdk.model.BankPPSTxnMeta)
  (r33v8 com.paytmbank.ppssdk.model.BankPPSTxnMeta)
 binds: [B:291:0x03a5, B:293:0x03ab, B:229:0x02ea, B:231:0x02f0, B:163:0x0208] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:314:0x03fc  */
    public final BankPPSPostTransactionUIDataModel a(S104V state, ArrayList bottomListLogos, String sourcePos, boolean isLottieAnimationEnabled, float lottieAnimationProgressPercentage, Context context) {
        BankPPSTxnStatus bankPPSTxnStatusEszJ2B0a;
        Object objValueOf;
        ArrayList arrayList;
        BankPPSTxnMeta bankPPSTxnMeta;
        List ctas;
        ArrayList arrayListQLLw0g;
        List instructions;
        Label subTitle;
        Label subTitle2;
        String value;
        Label description;
        String value2;
        Label subTitle3;
        String copyValue;
        Label title;
        String value3;
        BankPPSTxnMeta bankPPSTxnMeta2;
        ArrayList arrayList2;
        Label footer;
        String str;
        Label description2;
        List ctas2;
        Label subTitle4;
        Label orderInfo;
        String value4;
        Label description3;
        String value5;
        Label orderInfo2;
        String copyValue2;
        Label title2;
        String value6;
        List ctas3;
        Label subTitle5;
        ArrayList arrayList3;
        ArrayList arrayList4;
        List ctas4;
        List messages;
        List instructions2;
        Label subTitle6;
        Label subTitle7;
        String value7;
        Label description4;
        String value8;
        Label subTitle8;
        String copyValue3;
        Label title3;
        String value9;
        Label orderInfo3;
        String value10;
        Label subTitle9;
        String value11;
        Label title4;
        String image;
        Label title5;
        String txnCount;
        Label orderInfo4;
        String actionableKey;
        Map<String, TimeLines> map;
        String txnStatus;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(bottomListLogos, "bottomListLogos");
        Intrinsics.checkNotNullParameter(sourcePos, "sourcePos");
        Intrinsics.checkNotNullParameter(context, "context");
        TxnDetails txnDetails = this.txnDetails;
        if (txnDetails == null || (txnStatus = txnDetails.getTxnStatus()) == null || (bankPPSTxnStatusEszJ2B0a = QKCGraM.eszJ2B0a(txnStatus, state)) == null) {
            bankPPSTxnStatusEszJ2B0a = BankPPSTxnStatus.PROCESSING;
        }
        TxnDetails txnDetails2 = this.txnDetails;
        PrimaryCard primaryCard = this.primaryCard;
        TimeLines timeLines = (primaryCard == null || (orderInfo4 = primaryCard.getOrderInfo()) == null || (actionableKey = orderInfo4.getActionableKey()) == null || (map = this.timelineData) == null) ? null : map.get(actionableKey);
        BankPPSSourceVertical bankPPSSourceVertical = BankPPSSourceVertical.P2M;
        Integer intOrNull = (txnDetails2 == null || (txnCount = txnDetails2.getTxnCount()) == null) ? null : StringsKt.toIntOrNull(txnCount);
        String strOZ7qYn = com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR.oZ7qYn(String.valueOf(txnDetails2 != null ? txnDetails2.getAmount() : null));
        String strAXYSYCVY = QKCGraM.aXYSYCVY((primaryCard == null || (title5 = primaryCard.getTitle()) == null) ? null : title5.getValue());
        String value12 = "";
        String str2 = strAXYSYCVY == null ? "" : strAXYSYCVY;
        String str3 = (primaryCard == null || (title4 = primaryCard.getTitle()) == null || (image = title4.getImage()) == null) ? "" : image;
        String str4 = (primaryCard == null || (subTitle9 = primaryCard.getSubTitle()) == null || (value11 = subTitle9.getValue()) == null) ? "" : value11;
        String strA = a(context, bankPPSTxnStatusEszJ2B0a);
        BankPPSTxnStatus bankPPSTxnStatus = BankPPSTxnStatus.SUCCESS;
        boolean z10 = true;
        boolean z11 = bankPPSTxnStatusEszJ2B0a == bankPPSTxnStatus || bankPPSTxnStatusEszJ2B0a == BankPPSTxnStatus.FAILURE || bankPPSTxnStatusEszJ2B0a == BankPPSTxnStatus.PENDING || bankPPSTxnStatusEszJ2B0a == BankPPSTxnStatus.DEEMED;
        String strG = g();
        String str5 = strG == null ? "" : strG;
        String str6 = this.comment;
        if (txnDetails2 == null || (objValueOf = txnDetails2.getRespTimstamp()) == null) {
            objValueOf = String.valueOf(System.currentTimeMillis());
        }
        String string = objValueOf.toString();
        String str7 = (primaryCard == null || (orderInfo3 = primaryCard.getOrderInfo()) == null || (value10 = orderInfo3.getValue()) == null) ? "" : value10;
        int[] iArr = MY3jR.eszJ2B0a;
        int i10 = iArr[bankPPSTxnStatusEszJ2B0a.ordinal()];
        if (i10 == 1) {
            z10 = true;
            Header header = timeLines != null ? timeLines.getHeader() : null;
            String str8 = (header == null || (title = header.getTitle()) == null || (value3 = title.getValue()) == null) ? "" : value3;
            String str9 = (header == null || (subTitle3 = header.getSubTitle()) == null || (copyValue = subTitle3.getCopyValue()) == null) ? "" : copyValue;
            String str10 = (header == null || (description = header.getDescription()) == null || (value2 = description.getValue()) == null) ? "" : value2;
            String str11 = (header == null || (subTitle2 = header.getSubTitle()) == null || (value = subTitle2.getValue()) == null) ? "" : value;
            String copyValue4 = (header == null || (subTitle = header.getSubTitle()) == null) ? null : subTitle.getCopyValue();
            BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo = new BankPPSTxnReferenceInfo(str9, str10, str11, null, null, !(copyValue4 == null || copyValue4.length() == 0), null, 64, null);
            if (timeLines == null || (instructions = timeLines.getInstructions()) == null || (arrayList = NUIvmoc.dUI84(instructions, bankPPSTxnStatusEszJ2B0a)) == null) {
                arrayList = new ArrayList();
            }
            bankPPSTxnMeta = new BankPPSTxnMeta(str8, bankPPSTxnReferenceInfo, new ArrayList(), arrayList, BankPPSUITheme.UNIFIEDSHEET);
            if (primaryCard == null || (ctas = primaryCard.getCtas()) == null) {
                bankPPSTxnMeta2 = bankPPSTxnMeta;
                arrayList2 = null;
            } else {
                arrayListQLLw0g = NUIvmoc.qLLw0g(ctas);
                bankPPSTxnMeta2 = bankPPSTxnMeta;
                arrayList2 = arrayListQLLw0g;
            }
        } else if (i10 == 2) {
            ErrorPopUp errorPopUp = this.showUpFrontPopUp;
            Header header2 = errorPopUp != null ? errorPopUp.getHeader() : null;
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(new BankPPPSMetaInfo((header2 == null || (subTitle5 = header2.getSubTitle()) == null) ? null : subTitle5.getValue(), (header2 == null || (ctas3 = header2.getCtas()) == null) ? null : NUIvmoc.eLbhX59K(ctas3)));
            ErrorPopUp errorPopUp2 = this.showUpFrontPopUp;
            arrayListArrayListOf.addAll(NUIvmoc.yxejkub(errorPopUp2 != null ? errorPopUp2.getCtas() : null));
            String str12 = (header2 == null || (title2 = header2.getTitle()) == null || (value6 = title2.getValue()) == null) ? "" : value6;
            String str13 = (primaryCard == null || (orderInfo2 = primaryCard.getOrderInfo()) == null || (copyValue2 = orderInfo2.getCopyValue()) == null) ? "" : copyValue2;
            String str14 = (header2 == null || (description3 = header2.getDescription()) == null || (value5 = description3.getValue()) == null) ? "" : value5;
            String str15 = (primaryCard == null || (orderInfo = primaryCard.getOrderInfo()) == null || (value4 = orderInfo.getValue()) == null) ? "" : value4;
            String copyValue5 = (header2 == null || (subTitle4 = header2.getSubTitle()) == null) ? null : subTitle4.getCopyValue();
            bankPPSTxnMeta = new BankPPSTxnMeta(str12, new BankPPSTxnReferenceInfo(str13, str14, str15, null, null, !((copyValue5 == null || copyValue5.length() == 0) ? z10 : false), null, 64, null), arrayListArrayListOf, new ArrayList(), BankPPSUITheme.MINIMILISTIC);
            if (primaryCard == null || (ctas2 = primaryCard.getCtas()) == null) {
                bankPPSTxnMeta2 = bankPPSTxnMeta;
                arrayList2 = null;
            } else {
                arrayListQLLw0g = NUIvmoc.qLLw0g(ctas2);
                bankPPSTxnMeta2 = bankPPSTxnMeta;
                arrayList2 = arrayListQLLw0g;
            }
        } else if (i10 == 3 || i10 == 4) {
            TimeLines timeLines2 = this.timeLinesAsSecondaryCard;
            Header header3 = timeLines2 != null ? timeLines2.getHeader() : null;
            String str16 = (header3 == null || (title3 = header3.getTitle()) == null || (value9 = title3.getValue()) == null) ? "" : value9;
            String str17 = (header3 == null || (subTitle8 = header3.getSubTitle()) == null || (copyValue3 = subTitle8.getCopyValue()) == null) ? "" : copyValue3;
            String str18 = (header3 == null || (description4 = header3.getDescription()) == null || (value8 = description4.getValue()) == null) ? "" : value8;
            String str19 = (header3 == null || (subTitle7 = header3.getSubTitle()) == null || (value7 = subTitle7.getValue()) == null) ? "" : value7;
            String copyValue6 = (header3 == null || (subTitle6 = header3.getSubTitle()) == null) ? null : subTitle6.getCopyValue();
            BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo2 = new BankPPSTxnReferenceInfo(str17, str18, str19, null, null, !(copyValue6 == null || copyValue6.length() == 0), null, 64, null);
            TimeLines timeLines3 = this.timeLinesAsSecondaryCard;
            if (timeLines3 == null || (instructions2 = timeLines3.getInstructions()) == null || (arrayList3 = NUIvmoc.dUI84(instructions2, bankPPSTxnStatusEszJ2B0a)) == null) {
                arrayList3 = new ArrayList();
            }
            ArrayList arrayList5 = arrayList3;
            BankPPSUITheme bankPPSUITheme = BankPPSUITheme.UNIFIEDCARD;
            TimeLines timeLines4 = this.timeLinesAsSecondaryCard;
            if (timeLines4 == null || (messages = timeLines4.getMessages()) == null || (arrayList4 = NUIvmoc.uTIfLNK0(messages)) == null) {
                arrayList4 = new ArrayList();
            }
            bankPPSTxnMeta = new BankPPSTxnMeta(str16, bankPPSTxnReferenceInfo2, arrayList4, arrayList5, bankPPSUITheme);
            if (primaryCard == null || (ctas4 = primaryCard.getCtas()) == null) {
                z10 = true;
                bankPPSTxnMeta2 = bankPPSTxnMeta;
                arrayList2 = null;
            } else {
                arrayListQLLw0g = NUIvmoc.qLLw0g(ctas4);
                z10 = true;
                bankPPSTxnMeta2 = bankPPSTxnMeta;
                arrayList2 = arrayListQLLw0g;
            }
        } else {
            z10 = true;
            arrayList2 = null;
            bankPPSTxnMeta2 = null;
        }
        String strB = b(bankPPSTxnStatusEszJ2B0a);
        String str20 = str4;
        HashMap mapA = a(context);
        int i11 = iArr[bankPPSTxnStatusEszJ2B0a.ordinal()];
        if (i11 != 2) {
            if (i11 == 3 || i11 == 4) {
                if (primaryCard == null || (description2 = primaryCard.getDescription()) == null) {
                    str = null;
                } else {
                    value12 = description2.getValue();
                }
            } else if (i11 == 5) {
                value12 = context.getString(Kuh1mAB7.bank_mt_wallet_processing_payment);
            }
            str = value12;
        } else if (primaryCard == null || (footer = primaryCard.getFooter()) == null) {
            str = null;
        } else {
            value12 = footer.getValue();
            str = value12;
        }
        boolean z12 = z10;
        Integer num = intOrNull;
        BankPPSPostTxnAnalyticsDataModel bankPPSPostTxnAnalyticsDataModel = new BankPPSPostTxnAnalyticsDataModel(i(), "PG_P2M", null, "PAY", txnDetails2 != null ? txnDetails2.getRespCode() : null, "offline_payments_1", null, null, null, a(bankPPSTxnStatusEszJ2B0a), null, sourcePos, 1476, null);
        String txnId = txnDetails2 != null ? txnDetails2.getTxnId() : null;
        String mccCode = txnDetails2 != null ? txnDetails2.getMccCode() : null;
        String str21 = str7;
        String strH = h();
        if (bankPPSTxnStatusEszJ2B0a != bankPPSTxnStatus) {
            z12 = false;
        }
        return new BankPPSPostTransactionUIDataModel(bankPPSSourceVertical, txnId, str21, str2, str3, num, str20, null, null, strOZ7qYn, null, null, string, z11, bankPPSTxnStatusEszJ2B0a, str6, strA, str, str5, false, strB, bankPPSTxnMeta2, arrayList2, bottomListLogos, Boolean.TRUE, mccCode, bankPPSPostTxnAnalyticsDataModel, strH, false, mapA, null, isLottieAnimationEnabled, lottieAnimationProgressPercentage, z12, null, null, com.paytmbank.bankmt.moneytransfer.ppsNew.activity.MY3jR.eszJ2B0a.ivfTYNl(i(), this.isUPICC), 268435456, 12, null);
    }

    public final String a(Context context, BankPPSTxnStatus status) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(status, "status");
        int i10 = MY3jR.eszJ2B0a[status.ordinal()];
        if (i10 == 1) {
            return "#" + Integer.toHexString(fc6oya3h.RFQ3AA8.eLbhX59K(context, QLaNltKD.bank_mt_wallet_success_card_bg) & 16777215);
        }
        if (i10 == 2) {
            return "#" + Integer.toHexString(fc6oya3h.RFQ3AA8.eLbhX59K(context, QLaNltKD.bank_mt_wallet_failure_card_bg) & 16777215);
        }
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            return "#" + Integer.toHexString(fc6oya3h.RFQ3AA8.eLbhX59K(context, QLaNltKD.bank_mt_wallet_failure_card_bg) & 16777215);
        }
        return "#" + Integer.toHexString(fc6oya3h.RFQ3AA8.eLbhX59K(context, QLaNltKD.bank_mt_wallet_pending_card_bg) & 16777215);
    }

    public final HashMap a(Context context) {
        String strQ1ORKN;
        String string;
        String txnCount;
        Label txnOverLayMsg;
        HashMap map = new HashMap();
        map.put("convenience_fee_hint", b(context));
        TxnDetails txnDetails = this.txnDetails;
        String strMTWLV = null;
        String txnCount2 = txnDetails != null ? txnDetails.getTxnCount() : null;
        if (txnCount2 != null && txnCount2.length() != 0) {
            PrimaryCard primaryCard = this.primaryCard;
            if (primaryCard == null || (txnOverLayMsg = primaryCard.getTxnOverLayMsg()) == null || (string = txnOverLayMsg.getValue()) == null) {
                int i10 = Kuh1mAB7.bank_mt_p2m_post_txn_count_subtitle;
                String strD = d();
                if (strD == null || (strQ1ORKN = NUIvmoc.q1ORKN(strD)) == null) {
                    strQ1ORKN = "";
                }
                TxnDetails txnDetails2 = this.txnDetails;
                if (txnDetails2 != null && (txnCount = txnDetails2.getTxnCount()) != null) {
                    strMTWLV = NUIvmoc.mTWLV(txnCount);
                }
                string = context.getString(i10, strQ1ORKN, strMTWLV);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            map.put("token_overlay_hint", string);
        }
        return map;
    }

    public final String a(BankPPSTxnStatus txnStatus) {
        int i10 = MY3jR.eszJ2B0a[txnStatus.ordinal()];
        if (i10 == 1) {
            return "DUI_Success_V1";
        }
        if (i10 == 2) {
            return "DUI_Failure_V2";
        }
        if (i10 != 3) {
            return i10 != 4 ? "" : "DUI_Deemed_V1";
        }
        return "DUI_Pending_V1";
    }
}
