package net.one97.paytm.upi.transaction.common.models.payment;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.model.transaction.BottomSheetData;
import net.one97.paytm.pluginupi.common.model.transaction.CampaignInfo;
import net.one97.paytm.pluginupi.common.model.transaction.CurrencyConversionData;
import net.one97.paytm.pluginupi.common.model.transaction.CurrencyConversionInfo;
import net.one97.paytm.pluginupi.common.model.transaction.DestinationPayment;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.pluginupi.common.model.transaction.InstrumentInfoDTO;
import net.one97.paytm.pluginupi.common.model.transaction.InstrumentSheetLabel;
import net.one97.paytm.pluginupi.common.model.transaction.MerchantInfo;
import net.one97.paytm.pluginupi.common.model.transaction.MetaDetails;
import net.one97.paytm.pluginupi.common.model.transaction.OfferDetail;
import net.one97.paytm.pluginupi.common.model.transaction.OrderInfo;
import net.one97.paytm.pluginupi.common.model.transaction.PaymentCombinationAPIResponse;
import net.one97.paytm.pluginupi.common.model.transaction.PromoOfferInfo;
import net.one97.paytm.pluginupi.common.model.transaction.ReceiverInfo;
import net.one97.paytm.pluginupi.common.model.transaction.SenderInfo;
import net.one97.paytm.pluginupi.common.model.transaction.SourcePayment;
import net.one97.paytm.pluginupi.common.model.transaction.SuggestedTagApiModel;
import net.one97.paytm.pluginupi.common.model.transaction.TransactionMatrixNode;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.UvR31Td;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.transaction.common.combinationV2.SenderData;
import net.one97.paytm.upi.transaction.common.models.GU39Hcg;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p524r4.HicDZW;
import p604to.N1vNRFSd;
import p604to.RFQ3AA8;
import p684wf.MY3jR;
import p751yo.LNd998w;
import p751yo.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 ì\u00012\u00020\u0001:\u0002í\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bB\u0013\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\n\u0010\u000eJE\u0010\u0015\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000fj\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0013\u0018\u0001`\u00142\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001b\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J3\u0010&\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0006\u0012\u0004\u0018\u00010%0$2\b\u0010\"\u001a\u0004\u0018\u00010\u00102\b\u0010#\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020)¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020)H\u0016¢\u0006\u0004\b.\u0010-J\u001d\u00101\u001a\u00020)2\u0006\u0010\r\u001a\u00020\f2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u001d\u00107\u001a\u00020\u00002\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J5\u0010:\u001a\u00020\u00002\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010$2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b:\u0010;J5\u0010@\u001a\u0004\u0018\u00010\u00102\b\u0010<\u001a\u0004\u0018\u00010\u00102\b\u0010=\u001a\u0004\u0018\u00010\u00102\u0006\u0010>\u001a\u0002052\u0006\u0010?\u001a\u000205H\u0000¢\u0006\u0004\b@\u0010AJ\u0019\u0010C\u001a\u0004\u0018\u00010B2\b\u0010#\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u0004\u0018\u00010B¢\u0006\u0004\bE\u0010FJ\u0015\u0010G\u001a\u00020)2\u0006\u00106\u001a\u000205¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u000205¢\u0006\u0004\bI\u0010JJ\u001f\u0010M\u001a\u00020)2\u0006\u0010K\u001a\u00020\u00002\b\b\u0002\u0010L\u001a\u000205¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bQ\u0010PJ\r\u0010R\u001a\u000205¢\u0006\u0004\bR\u0010JJ\u0015\u0010T\u001a\u00020)2\u0006\u0010S\u001a\u000205¢\u0006\u0004\bT\u0010HJ\u0015\u0010U\u001a\u00020)2\u0006\u00106\u001a\u000205¢\u0006\u0004\bU\u0010HJ\u001f\u0010W\u001a\u00020)2\u0006\u0010V\u001a\u00020\f2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\bW\u00102J\u000f\u0010X\u001a\u00020/H\u0016¢\u0006\u0004\bX\u0010YR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qRb\u0010}\u001aB\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020t0sj\b\u0012\u0004\u0012\u00020t`u\u0018\u00010rj \u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020t0sj\b\u0012\u0004\u0012\u00020t`u\u0018\u0001`v8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|Rd\u0010\u0081\u0001\u001aB\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00100sj\b\u0012\u0004\u0012\u00020\u0010`u\u0018\u00010rj \u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00100sj\b\u0012\u0004\u0012\u00020\u0010`u\u0018\u0001`v8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b~\u0010x\u001a\u0004\b\u007f\u0010z\"\u0005\b\u0080\u0001\u0010|RN\u0010\u0085\u0001\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010rj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u0001`v8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010x\u001a\u0005\b\u0083\u0001\u0010z\"\u0005\b\u0084\u0001\u0010|R7\u0010\u008c\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R*\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R)\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0005\b\u0095\u0001\u0010P\"\u0005\b\u0096\u0001\u0010+R,\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R&\u0010L\u001a\u0002058\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b \u0001\u0010¡\u0001\u001a\u0005\b¢\u0001\u0010J\"\u0005\b£\u0001\u0010HR\u001b\u0010¦\u0001\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R,\u0010®\u0001\u001a\u0005\u0018\u00010§\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R,\u0010¶\u0001\u001a\u0005\u0018\u00010¯\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R,\u0010¾\u0001\u001a\u0005\u0018\u00010·\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001RP\u0010Â\u0001\u001a,\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0007\u0012\u0005\u0018\u00010·\u0001\u0018\u00010rj\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0007\u0012\u0005\u0018\u00010·\u0001\u0018\u0001`v8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¿\u0001\u0010x\u001a\u0005\bÀ\u0001\u0010z\"\u0005\bÁ\u0001\u0010|R,\u0010Ê\u0001\u001a\u0005\u0018\u00010Ã\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001R,\u0010Ò\u0001\u001a\u0005\u0018\u00010Ë\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001\"\u0006\bÐ\u0001\u0010Ñ\u0001R,\u0010Ú\u0001\u001a\u0005\u0018\u00010Ó\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R'\u0010Þ\u0001\u001a\u0002058\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÛ\u0001\u0010¡\u0001\u001a\u0005\bÜ\u0001\u0010J\"\u0005\bÝ\u0001\u0010HR3\u0010ç\u0001\u001a\f\u0012\u0005\u0012\u00030à\u0001\u0018\u00010ß\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bá\u0001\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001\"\u0006\bå\u0001\u0010æ\u0001R \u0010ë\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00100è\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001¨\u0006î\u0001"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;", "Landroid/os/Parcelable;", "Lnet/one97/paytm/upi/transaction/common/models/payment/InstrumentData;", "instrumentData", "Lnet/one97/paytm/upi/transaction/common/models/payment/ReceiverData;", "receiverData", "Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentData;", "paymentData", "Lnet/one97/paytm/upi/transaction/common/combinationV2/SenderData;", "senderData", "<init>", "(Lnet/one97/paytm/upi/transaction/common/models/payment/InstrumentData;Lnet/one97/paytm/upi/transaction/common/models/payment/ReceiverData;Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentData;Lnet/one97/paytm/upi/transaction/common/combinationV2/SenderData;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "Ljava/util/LinkedHashMap;", "", "Lnet/one97/paytm/pluginupi/common/model/transaction/VI3TfJlk;", "offerInfo", "Lnet/one97/paytm/pluginupi/common/model/transaction/PromoOfferInfo;", "Lkotlin/collections/LinkedHashMap;", "eImdmIyv", "(Ljava/util/LinkedHashMap;)Ljava/util/LinkedHashMap;", "Lnet/one97/paytm/pluginupi/common/model/transaction/ExtraDataPlugin;", SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY, "nameSubHeaderFromAPI", "verifiedNameFromAPI", "oyaOvpOs", "(Lnet/one97/paytm/pluginupi/common/model/transaction/ExtraDataPlugin;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lnet/one97/paytm/pluginupi/common/model/transaction/N1vNRFSd;", "currencyConversionInfo", "Lnet/one97/paytm/pluginupi/common/model/transaction/CurrencyConversionData;", "oZ7qYn", "(Lnet/one97/paytm/pluginupi/common/model/transaction/N1vNRFSd;)Lnet/one97/paytm/pluginupi/common/model/transaction/CurrencyConversionData;", "destinationIdentifier", "sourceIdentifier", "Lkotlin/Pair;", "Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentInstrumentItem;", "qLLw0g", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/Pair;", HicDZW.KEY_ACC_REF_ID, "", "akPTh9t", "(Ljava/lang/String;)V", "eLbhX59K", "()V", "z3luKc", "", "flags", "yRhi0ouT", "(Landroid/os/Parcel;I)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;", "paymentCombResponse", "", "isCollectRequest", "zDWsfFRp", "(Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;Z)Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;", "newSelectedCombination", "f4bPf", "(Lkotlin/Pair;Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;Z)Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;", "nameSubHeader", "receiverVpa", "isVpaEntered", "isPayeeMaskingEnabled", "myMyVU", "(Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/String;", "Lto/RFQ3AA8;", "jAM6dcNA", "(Ljava/lang/String;)Lto/RFQ3AA8;", "rjljd6i", "()Lto/RFQ3AA8;", "e13FQ6", "(Z)V", "d3penA", "()Z", "paymentBaseClass", "isFromCache", "aNB31q", "(Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;Z)V", "rtsRj", "()Ljava/lang/String;", "n84TFkA9", "ceTXybVl", "flag", "dhljW", "ajI4U", "dest", "writeToParcel", "describeContents", "()I", "njNibPNp", "Lnet/one97/paytm/upi/transaction/common/models/payment/InstrumentData;", "mTWLV", "()Lnet/one97/paytm/upi/transaction/common/models/payment/InstrumentData;", "yiLiUsMh", "(Lnet/one97/paytm/upi/transaction/common/models/payment/InstrumentData;)V", "vo5p9AUA", "Lnet/one97/paytm/upi/transaction/common/models/payment/ReceiverData;", "mK94T", "()Lnet/one97/paytm/upi/transaction/common/models/payment/ReceiverData;", "oqgjooY", "(Lnet/one97/paytm/upi/transaction/common/models/payment/ReceiverData;)V", "gmzPK", "Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentData;", "bsO5Vo", "()Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentData;", "bzHsCEa", "(Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentData;)V", "zYD7SXW6", "Lnet/one97/paytm/upi/transaction/common/combinationV2/SenderData;", "nyeBEo", "()Lnet/one97/paytm/upi/transaction/common/combinationV2/SenderData;", "setSenderData", "(Lnet/one97/paytm/upi/transaction/common/combinationV2/SenderData;)V", "Ljava/util/HashMap;", "Ljava/util/ArrayList;", "Lto/LNd998w;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/HashMap;", "xINpNt2d", "Ljava/util/HashMap;", "fk0tr", "()Ljava/util/HashMap;", "oFBLnx7", "(Ljava/util/HashMap;)V", "transactionMatrix", "fdmP9GD", "dUI84", "ydGaB1bU", "combinationMatrix", "vskcqLTQ", "uYRSwDm", "m7KrVcu", "extendedInfo", "pz7TsV", "Lkotlin/Pair;", "eTQUrp", "()Lkotlin/Pair;", "htsFy", "(Lkotlin/Pair;)V", "selectedCombination", "dNE3s", "Lnet/one97/paytm/pluginupi/common/model/transaction/ExtraDataPlugin;", "yxejkub", "()Lnet/one97/paytm/pluginupi/common/model/transaction/ExtraDataPlugin;", "rrOpSI", "(Lnet/one97/paytm/pluginupi/common/model/transaction/ExtraDataPlugin;)V", "i2VlO", "Ljava/lang/String;", "osx7Pl0E", "setCategory", "category", "Lto/N1vNRFSd;", "zigsCJW", "Lto/N1vNRFSd;", "getValidateVPADetails", "()Lto/N1vNRFSd;", "supclA", "(Lto/N1vNRFSd;)V", "validateVPADetails", "ca3iT", "Z", "egsKh", "hOK23P5", "bBHqyf", "Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;", "paymentCombinationApiResponse", "Lnet/one97/paytm/upi/transaction/common/models/payment/MTSenderDisplayInfo;", "xnFvJEz", "Lnet/one97/paytm/upi/transaction/common/models/payment/MTSenderDisplayInfo;", "wtGiK9b", "()Lnet/one97/paytm/upi/transaction/common/models/payment/MTSenderDisplayInfo;", "pXVfQS", "(Lnet/one97/paytm/upi/transaction/common/models/payment/MTSenderDisplayInfo;)V", "sourceTopHeaderInfo", "Lnet/one97/paytm/pluginupi/common/model/transaction/InstrumentSheetLabel;", "cOkM2", "Lnet/one97/paytm/pluginupi/common/model/transaction/InstrumentSheetLabel;", "rJCQt16", "()Lnet/one97/paytm/pluginupi/common/model/transaction/InstrumentSheetLabel;", "gOqrBax", "(Lnet/one97/paytm/pluginupi/common/model/transaction/InstrumentSheetLabel;)V", "instrumentSheetLabel", "Lnet/one97/paytm/pluginupi/common/model/transaction/BottomSheetData;", "sRtu3PUY", "Lnet/one97/paytm/pluginupi/common/model/transaction/BottomSheetData;", "c1pvtY", "()Lnet/one97/paytm/pluginupi/common/model/transaction/BottomSheetData;", "kOOHmYh", "(Lnet/one97/paytm/pluginupi/common/model/transaction/BottomSheetData;)V", "preSelectionBottomSheetData", "ytgMq", "sMxPLer", "jNLC3lHE", "postSelectionBottomSheetData", "Lyo/LNd998w;", "lw3QOa", "Lyo/LNd998w;", "gA0EO", "()Lyo/LNd998w;", "zlPyDfl", "(Lyo/LNd998w;)V", "tracker", "Lnet/one97/paytm/upi/transaction/common/models/GU39Hcg;", "qLTwSRg", "Lnet/one97/paytm/upi/transaction/common/models/GU39Hcg;", "uTIfLNK0", "()Lnet/one97/paytm/upi/transaction/common/models/GU39Hcg;", "sVizei", "(Lnet/one97/paytm/upi/transaction/common/models/GU39Hcg;)V", "enterAmountFlow", "Lnet/one97/paytm/pluginupi/common/model/transaction/CampaignInfo;", "kEFka3", "Lnet/one97/paytm/pluginupi/common/model/transaction/CampaignInfo;", "ivfTYNl", "()Lnet/one97/paytm/pluginupi/common/model/transaction/CampaignInfo;", "sgXstV", "(Lnet/one97/paytm/pluginupi/common/model/transaction/CampaignInfo;)V", "campaignInfo", "nhkrxQ", "q1ORKN", "fIz14cTt", "disableStepTwo", "", "Lnet/one97/paytm/upi/transaction/common/models/payment/SuggestedTagModel;", "gzG2nSGx", "Ljava/util/List;", "jdF33N", "()Ljava/util/List;", "baBvqf", "(Ljava/util/List;)V", "suggestedTags", "Ljava/util/concurrent/atomic/AtomicReference;", "aunfN", "Ljava/util/concurrent/atomic/AtomicReference;", "preferredBioAuthAccRefId", "lxTJQA", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PaymentBaseClass implements Parcelable {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final AtomicReference preferredBioAuthAccRefId;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public PaymentCombinationAPIResponse paymentCombinationApiResponse;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public InstrumentSheetLabel instrumentSheetLabel;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean isFromCache;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ExtraDataPlugin extraData;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public HashMap combinationMatrix;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public PaymentData paymentData;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public List suggestedTags;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String category;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public CampaignInfo campaignInfo;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public LNd998w tracker;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public boolean disableStepTwo;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public InstrumentData instrumentData;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Pair selectedCombination;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public GU39Hcg enterAmountFlow;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public BottomSheetData preSelectionBottomSheetData;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ReceiverData receiverData;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public HashMap extendedInfo;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public HashMap transactionMatrix;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public MTSenderDisplayInfo sourceTopHeaderInfo;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public HashMap postSelectionBottomSheetData;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public SenderData senderData;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public N1vNRFSd validateVPADetails;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<PaymentBaseClass> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PaymentBaseClass[] newArray(int i10) {
            return new PaymentBaseClass[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PaymentBaseClass createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return PaymentBaseClass.INSTANCE.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public void aXYSYCVY(PaymentBaseClass paymentBaseClass, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(paymentBaseClass, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            paymentBaseClass.yRhi0ouT(parcel, i10);
        }

        public PaymentBaseClass eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PaymentBaseClass(parcel);
        }

        public Companion() {
        }
    }

    public PaymentBaseClass() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit zPJpxWz(Ref.ObjectRef objectRef, PaymentBaseClass paymentBaseClass, List list) {
        ArrayList arrayList;
        Object next;
        Intrinsics.checkNotNullParameter(list, "<destruct>");
        Object obj = list.get(0);
        Object obj2 = list.get(1);
        HashMap map = paymentBaseClass.transactionMatrix;
        T limits = 0;
        limits = 0;
        limits = 0;
        if (map != null && (arrayList = (ArrayList) map.get(obj)) != null) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                String destinationPaymentIdentifier = ((p604to.LNd998w) next).getDestinationPaymentIdentifier();
                if (destinationPaymentIdentifier != null && destinationPaymentIdentifier.equals(obj2)) {
                    break;
                }
            }
            p604to.LNd998w lNd998w = (p604to.LNd998w) next;
            if (lNd998w != null) {
                limits = lNd998w.getLimits();
            }
        }
        objectRef.element = limits;
        return Unit.INSTANCE;
    }

    public final void aNB31q(PaymentBaseClass paymentBaseClass, boolean isFromCache) {
        Map sourceInstruments;
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        PaymentData paymentData = paymentBaseClass.paymentData;
        if (paymentData != null) {
            paymentData.rrOpSI(null);
        }
        this.paymentData = paymentData;
        this.transactionMatrix = paymentBaseClass.transactionMatrix;
        this.combinationMatrix = paymentBaseClass.combinationMatrix;
        this.receiverData = paymentBaseClass.receiverData;
        this.senderData = paymentBaseClass.senderData;
        InstrumentData instrumentData = paymentBaseClass.instrumentData;
        this.instrumentData = instrumentData;
        this.extendedInfo = paymentBaseClass.extendedInfo;
        this.isFromCache = isFromCache;
        this.extraData = paymentBaseClass.extraData;
        this.category = paymentBaseClass.category;
        this.validateVPADetails = paymentBaseClass.validateVPADetails;
        this.paymentCombinationApiResponse = paymentBaseClass.paymentCombinationApiResponse;
        this.selectedCombination = paymentBaseClass.selectedCombination;
        if (isFromCache && instrumentData != null && (sourceInstruments = instrumentData.getSourceInstruments()) != null) {
            for (Map.Entry entry : sourceInstruments.entrySet()) {
                ((PaymentInstrumentItem) entry.getValue()).setBalanceData(null);
                ((PaymentInstrumentItem) entry.getValue()).setCollapsedSubHeading(null);
                ((PaymentInstrumentItem) entry.getValue()).setExpandedSubHeading(null);
            }
        }
        if (isFromCache) {
            return;
        }
        this.instrumentSheetLabel = paymentBaseClass.instrumentSheetLabel;
        this.postSelectionBottomSheetData = paymentBaseClass.postSelectionBottomSheetData;
        this.preSelectionBottomSheetData = paymentBaseClass.preSelectionBottomSheetData;
        this.sourceTopHeaderInfo = paymentBaseClass.sourceTopHeaderInfo;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    public final void ajI4U(boolean isCollectRequest) {
        PaymentInstrumentItem paymentInstrumentItem;
        String senderVPA;
        PaymentInstrumentItem selectedSenderInstrument;
        Object next;
        String paymentMode;
        String destinationPaymentIdentifier;
        Pair pair;
        Map sourceInstruments;
        InstrumentData instrumentData = this.instrumentData;
        if (instrumentData != null) {
            String paymentMode2 = null;
            if (instrumentData == null || (sourceInstruments = instrumentData.getSourceInstruments()) == null) {
                paymentInstrumentItem = null;
            } else {
                Pair pair2 = this.selectedCombination;
                paymentInstrumentItem = (PaymentInstrumentItem) sourceInstruments.get(pair2 != null ? (String) pair2.getFirst() : null);
            }
            instrumentData.z3luKc(paymentInstrumentItem);
            if (isCollectRequest) {
                senderVPA = instrumentData.getSenderVPA();
            } else {
                PaymentInstrumentItem selectedSenderInstrument2 = instrumentData.getSelectedSenderInstrument();
                senderVPA = selectedSenderInstrument2 != null ? selectedSenderInstrument2.getVpaId() : null;
            }
            instrumentData.ceTXybVl(senderVPA);
            PaymentInstrumentItem selectedSenderInstrument3 = instrumentData.getSelectedSenderInstrument();
            if (selectedSenderInstrument3 != null) {
                HashMap map = this.transactionMatrix;
                if (map == null) {
                    selectedSenderInstrument = instrumentData.getSelectedSenderInstrument();
                    if (selectedSenderInstrument != null) {
                        paymentMode2 = selectedSenderInstrument.getPaymentMode();
                    }
                } else {
                    Pair pair3 = this.selectedCombination;
                    ArrayList arrayList = (ArrayList) map.get(pair3 != null ? (String) pair3.getFirst() : null);
                    if (arrayList != null) {
                        Iterator it2 = arrayList.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            } else {
                                next = it2.next();
                                destinationPaymentIdentifier = ((p604to.LNd998w) next).getDestinationPaymentIdentifier();
                                pair = this.selectedCombination;
                            }
                        } while (!Intrinsics.areEqual(destinationPaymentIdentifier, pair != null ? (String) pair.getSecond() : null));
                        p604to.LNd998w lNd998w = (p604to.LNd998w) next;
                        if (lNd998w == null || (paymentMode = lNd998w.getPaymentMode()) == null) {
                            selectedSenderInstrument = instrumentData.getSelectedSenderInstrument();
                            if (selectedSenderInstrument != null) {
                                paymentMode2 = selectedSenderInstrument.getPaymentMode();
                            }
                        } else {
                            if (StringsKt.isBlank(paymentMode)) {
                                paymentMode = null;
                            }
                            if (paymentMode != null) {
                                paymentMode2 = paymentMode;
                            } else {
                                selectedSenderInstrument = instrumentData.getSelectedSenderInstrument();
                                if (selectedSenderInstrument != null) {
                                    paymentMode2 = selectedSenderInstrument.getPaymentMode();
                                }
                            }
                        }
                    } else {
                        selectedSenderInstrument = instrumentData.getSelectedSenderInstrument();
                        if (selectedSenderInstrument != null) {
                            paymentMode2 = selectedSenderInstrument.getPaymentMode();
                        }
                    }
                }
                selectedSenderInstrument3.setPaymentMode(paymentMode2);
            }
        }
    }

    public final void akPTh9t(String accRefId) {
        AtomicReference atomicReference = this.preferredBioAuthAccRefId;
        if (accRefId == null || StringsKt.isBlank(accRefId)) {
            accRefId = null;
        }
        atomicReference.set(accRefId);
    }

    public final void baBvqf(List list) {
        this.suggestedTags = list;
    }

    /* JADX INFO: renamed from: bsO5Vo, reason: from getter */
    public final PaymentData getPaymentData() {
        return this.paymentData;
    }

    public final void bzHsCEa(PaymentData paymentData) {
        this.paymentData = paymentData;
    }

    /* JADX INFO: renamed from: c1pvtY, reason: from getter */
    public final BottomSheetData getPreSelectionBottomSheetData() {
        return this.preSelectionBottomSheetData;
    }

    public final boolean ceTXybVl() {
        ReceiverData receiverData = this.receiverData;
        if (receiverData != null) {
            return Intrinsics.areEqual(receiverData.getIsSelfTransfer(), Boolean.TRUE);
        }
        return false;
    }

    public final boolean d3penA() {
        HashMap map;
        HashMap map2 = this.combinationMatrix;
        if (map2 == null || map2.isEmpty() || (map = this.transactionMatrix) == null || map.isEmpty()) {
            return false;
        }
        InstrumentData instrumentData = this.instrumentData;
        Map destinationInstruments = instrumentData != null ? instrumentData.getDestinationInstruments() : null;
        if (destinationInstruments == null || destinationInstruments.isEmpty()) {
            return false;
        }
        InstrumentData instrumentData2 = this.instrumentData;
        Map sourceInstruments = instrumentData2 != null ? instrumentData2.getSourceInstruments() : null;
        return (sourceInstruments == null || sourceInstruments.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final HashMap getCombinationMatrix() {
        return this.combinationMatrix;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void dhljW(boolean flag) {
        if (this.receiverData == null) {
            this.receiverData = new ReceiverData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108863, null);
        }
        ReceiverData receiverData = this.receiverData;
        if (receiverData != null) {
            receiverData.egsKh(Boolean.valueOf(flag));
        }
    }

    /* JADX WARN: Code duplicated, block: B:94:0x0121  */
    /* JADX WARN: Code duplicated, block: B:96:0x0127  */
    /* JADX WARN: Code duplicated, block: B:97:0x012c  */
    public final void e13FQ6(boolean isCollectRequest) {
        HashMap<String, String> extendedInfo;
        Object next;
        String destinationPaymentIdentifier;
        Pair pair;
        String nameSubHeader;
        String nameSubHeader2;
        PaymentInstrumentItem selectedReceiverInstrument;
        PaymentInstrumentItem selectedReceiverInstrument2;
        String nameSubHeader3;
        PaymentInstrumentItem selectedReceiverInstrument3;
        PaymentInstrumentItem selectedReceiverInstrument4;
        PaymentInstrumentItem selectedReceiverInstrument5;
        PaymentInstrumentItem selectedReceiverInstrument6;
        PaymentInstrumentItem paymentInstrumentItem;
        PaymentInstrumentItem paymentInstrumentItem2;
        String receiverVPA;
        String senderVPA;
        PaymentInstrumentItem selectedSenderInstrument;
        String paymentMode;
        Object next2;
        String destinationPaymentIdentifier2;
        Pair pair2;
        Map destinationInstruments;
        Map sourceInstruments;
        InstrumentData instrumentData = this.instrumentData;
        HashMap<String, String> extendedInfo2 = null;
        extendedInfo2 = null;
        extendedInfo2 = null;
        extendedInfo2 = null;
        Object obj = null;
        if (instrumentData != null) {
            if (instrumentData == null || (sourceInstruments = instrumentData.getSourceInstruments()) == null) {
                paymentInstrumentItem = null;
            } else {
                Pair pair3 = this.selectedCombination;
                paymentInstrumentItem = (PaymentInstrumentItem) sourceInstruments.get(pair3 != null ? (String) pair3.getFirst() : null);
            }
            instrumentData.z3luKc(paymentInstrumentItem);
            InstrumentData instrumentData2 = this.instrumentData;
            if (instrumentData2 == null || (destinationInstruments = instrumentData2.getDestinationInstruments()) == null) {
                paymentInstrumentItem2 = null;
            } else {
                Pair pair4 = this.selectedCombination;
                paymentInstrumentItem2 = (PaymentInstrumentItem) destinationInstruments.get(pair4 != null ? (String) pair4.getSecond() : null);
            }
            instrumentData.fk0tr(paymentInstrumentItem2);
            PaymentInstrumentItem selectedReceiverInstrument7 = instrumentData.getSelectedReceiverInstrument();
            instrumentData.c1pvtY(selectedReceiverInstrument7 != null ? selectedReceiverInstrument7.getAccountNumber() : null);
            PaymentInstrumentItem selectedReceiverInstrument8 = instrumentData.getSelectedReceiverInstrument();
            String accRefId = selectedReceiverInstrument8 != null ? selectedReceiverInstrument8.getAccRefId() : null;
            if (accRefId != null && accRefId.length() != 0) {
                PaymentInstrumentItem selectedReceiverInstrument9 = instrumentData.getSelectedReceiverInstrument();
                instrumentData.eImdmIyv(selectedReceiverInstrument9 != null ? selectedReceiverInstrument9.getAccRefId() : null);
            }
            PaymentInstrumentItem selectedReceiverInstrument10 = instrumentData.getSelectedReceiverInstrument();
            instrumentData.mK94T(selectedReceiverInstrument10 != null ? selectedReceiverInstrument10.getBankName() : null);
            PaymentInstrumentItem selectedReceiverInstrument11 = instrumentData.getSelectedReceiverInstrument();
            instrumentData.nyeBEo(selectedReceiverInstrument11 != null ? selectedReceiverInstrument11.getIfsc() : null);
            PaymentInstrumentItem selectedReceiverInstrument12 = instrumentData.getSelectedReceiverInstrument();
            if (selectedReceiverInstrument12 == null || (receiverVPA = selectedReceiverInstrument12.getVpaId()) == null) {
                InstrumentData instrumentData3 = this.instrumentData;
                receiverVPA = instrumentData3 != null ? instrumentData3.getReceiverVPA() : null;
            }
            instrumentData.gA0EO(receiverVPA);
            if (isCollectRequest) {
                senderVPA = instrumentData.getSenderVPA();
            } else {
                PaymentInstrumentItem selectedSenderInstrument2 = instrumentData.getSelectedSenderInstrument();
                senderVPA = selectedSenderInstrument2 != null ? selectedSenderInstrument2.getVpaId() : null;
            }
            instrumentData.ceTXybVl(senderVPA);
            PaymentInstrumentItem selectedSenderInstrument3 = instrumentData.getSelectedSenderInstrument();
            if (selectedSenderInstrument3 != null) {
                HashMap map = this.transactionMatrix;
                if (map == null) {
                    selectedSenderInstrument = instrumentData.getSelectedSenderInstrument();
                    if (selectedSenderInstrument != null) {
                        paymentMode = selectedSenderInstrument.getPaymentMode();
                    } else {
                        paymentMode = null;
                    }
                } else {
                    Pair pair5 = this.selectedCombination;
                    ArrayList arrayList = (ArrayList) map.get(pair5 != null ? (String) pair5.getFirst() : null);
                    if (arrayList != null) {
                        Iterator it2 = arrayList.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next2 = null;
                                break;
                            } else {
                                next2 = it2.next();
                                destinationPaymentIdentifier2 = ((p604to.LNd998w) next2).getDestinationPaymentIdentifier();
                                pair2 = this.selectedCombination;
                            }
                        } while (!Intrinsics.areEqual(destinationPaymentIdentifier2, pair2 != null ? (String) pair2.getSecond() : null));
                        p604to.LNd998w lNd998w = (p604to.LNd998w) next2;
                        if (lNd998w == null || (paymentMode = lNd998w.getPaymentMode()) == null) {
                            selectedSenderInstrument = instrumentData.getSelectedSenderInstrument();
                            if (selectedSenderInstrument != null) {
                                paymentMode = selectedSenderInstrument.getPaymentMode();
                            } else {
                                paymentMode = null;
                            }
                        } else {
                            if (StringsKt.isBlank(paymentMode)) {
                                paymentMode = null;
                            }
                            if (paymentMode == null) {
                                selectedSenderInstrument = instrumentData.getSelectedSenderInstrument();
                                if (selectedSenderInstrument != null) {
                                    paymentMode = selectedSenderInstrument.getPaymentMode();
                                } else {
                                    paymentMode = null;
                                }
                            }
                        }
                    } else {
                        selectedSenderInstrument = instrumentData.getSelectedSenderInstrument();
                        if (selectedSenderInstrument != null) {
                            paymentMode = selectedSenderInstrument.getPaymentMode();
                        } else {
                            paymentMode = null;
                        }
                    }
                }
                selectedSenderInstrument3.setPaymentMode(paymentMode);
            }
        }
        ReceiverData receiverData = this.receiverData;
        if (receiverData != null) {
            InstrumentData instrumentData4 = this.instrumentData;
            receiverData.rtsRj(instrumentData4 != null ? instrumentData4.getReceiverBankName() : null);
            InstrumentData instrumentData5 = this.instrumentData;
            receiverData.aNB31q((instrumentData5 == null || (selectedReceiverInstrument6 = instrumentData5.getSelectedReceiverInstrument()) == null) ? null : selectedReceiverInstrument6.getVerifiedName());
            InstrumentData instrumentData6 = this.instrumentData;
            receiverData.fIz14cTt((instrumentData6 == null || (selectedReceiverInstrument5 = instrumentData6.getSelectedReceiverInstrument()) == null) ? null : selectedReceiverInstrument5.getVerifiedNameMessage());
            InstrumentData instrumentData7 = this.instrumentData;
            if (instrumentData7 == null || (selectedReceiverInstrument4 = instrumentData7.getSelectedReceiverInstrument()) == null || (nameSubHeader = selectedReceiverInstrument4.getNameSubHeader()) == null) {
                nameSubHeader = receiverData.getNameSubHeader();
            }
            if (Lx1jI.nuVNgEgU(nameSubHeader)) {
                ExtraDataPlugin extraDataPlugin = this.extraData;
                if (extraDataPlugin != null ? Intrinsics.areEqual(extraDataPlugin.isMobileNumberMasked(), Boolean.TRUE) : false) {
                    UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
                    InstrumentData instrumentData8 = this.instrumentData;
                    if (instrumentData8 == null || (selectedReceiverInstrument3 = instrumentData8.getSelectedReceiverInstrument()) == null || (nameSubHeader3 = selectedReceiverInstrument3.getNameSubHeader()) == null) {
                        nameSubHeader3 = receiverData.getNameSubHeader();
                    }
                    nameSubHeader2 = upiUtilsKT.u4hrVG5i(nameSubHeader3);
                } else {
                    InstrumentData instrumentData9 = this.instrumentData;
                    if (instrumentData9 == null || (selectedReceiverInstrument2 = instrumentData9.getSelectedReceiverInstrument()) == null || (nameSubHeader2 = selectedReceiverInstrument2.getNameSubHeader()) == null) {
                        nameSubHeader2 = receiverData.getNameSubHeader();
                    }
                }
            } else {
                InstrumentData instrumentData10 = this.instrumentData;
                if (instrumentData10 == null || (selectedReceiverInstrument = instrumentData10.getSelectedReceiverInstrument()) == null || (nameSubHeader2 = selectedReceiverInstrument.getNameSubHeader()) == null) {
                    nameSubHeader2 = receiverData.getNameSubHeader();
                }
            }
            receiverData.jdF33N(nameSubHeader2);
        }
        HashMap<String, String> map2 = this.extendedInfo;
        if (map2 == null) {
            HashMap map3 = this.transactionMatrix;
            if (map3 != null) {
                Pair pair6 = this.selectedCombination;
                ArrayList arrayList2 = (ArrayList) map3.get(pair6 != null ? (String) pair6.getFirst() : null);
                if (arrayList2 != null) {
                    Iterator it3 = arrayList2.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it3.next();
                            destinationPaymentIdentifier = ((p604to.LNd998w) next).getDestinationPaymentIdentifier();
                            pair = this.selectedCombination;
                        }
                    } while (!Intrinsics.areEqual(destinationPaymentIdentifier, pair != null ? (String) pair.getSecond() : null));
                    p604to.LNd998w lNd998w2 = (p604to.LNd998w) next;
                    if (lNd998w2 != null) {
                        extendedInfo2 = lNd998w2.getExtendedInfo();
                    }
                }
            }
        } else if (map2 != null) {
            HashMap map4 = this.transactionMatrix;
            if (map4 != null) {
                Pair pair7 = this.selectedCombination;
                ArrayList arrayList3 = (ArrayList) map4.get(pair7 != null ? (String) pair7.getFirst() : null);
                if (arrayList3 != null) {
                    for (Object obj2 : arrayList3) {
                        String destinationPaymentIdentifier3 = ((p604to.LNd998w) obj2).getDestinationPaymentIdentifier();
                        Pair pair8 = this.selectedCombination;
                        if (Intrinsics.areEqual(destinationPaymentIdentifier3, pair8 != null ? (String) pair8.getSecond() : null)) {
                            obj = obj2;
                            break;
                        }
                    }
                    p604to.LNd998w lNd998w3 = (p604to.LNd998w) obj;
                    if (lNd998w3 != null && (extendedInfo = lNd998w3.getExtendedInfo()) != null) {
                        for (Map.Entry<String, String> entry : extendedInfo.entrySet()) {
                            map2.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
            }
            extendedInfo2 = map2;
        }
        this.extendedInfo = extendedInfo2;
    }

    public final LinkedHashMap eImdmIyv(LinkedHashMap offerInfo) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (offerInfo != null) {
            for (Map.Entry entry : offerInfo.entrySet()) {
                Object key = entry.getKey();
                String id2 = ((OfferDetail) entry.getValue()).getId();
                if (id2 == null) {
                    id2 = "";
                }
                String displayText = ((OfferDetail) entry.getValue()).getDisplayText();
                String str = displayText != null ? displayText : "";
                String type = ((OfferDetail) entry.getValue()).getType();
                String percentage = ((OfferDetail) entry.getValue()).getPercentage();
                Double doubleOrNull = null;
                Double doubleOrNull2 = percentage != null ? StringsKt.toDoubleOrNull(percentage) : null;
                String maxLimit = ((OfferDetail) entry.getValue()).getMaxLimit();
                Double doubleOrNull3 = maxLimit != null ? StringsKt.toDoubleOrNull(maxLimit) : null;
                String dynamicText = ((OfferDetail) entry.getValue()).getDynamicText();
                String mov = ((OfferDetail) entry.getValue()).getMov();
                if (mov != null) {
                    doubleOrNull = StringsKt.toDoubleOrNull(mov);
                }
                linkedHashMap.put(key, new PromoOfferInfo(id2, str, type, doubleOrNull2, doubleOrNull3, dynamicText, doubleOrNull, ((OfferDetail) entry.getValue()).getTnc()));
            }
        }
        return linkedHashMap;
    }

    public final void eLbhX59K() {
        this.preferredBioAuthAccRefId.set(null);
    }

    /* JADX INFO: renamed from: eTQUrp, reason: from getter */
    public final Pair getSelectedCombination() {
        return this.selectedCombination;
    }

    /* JADX INFO: renamed from: egsKh, reason: from getter */
    public final boolean getIsFromCache() {
        return this.isFromCache;
    }

    /* JADX WARN: Code duplicated, block: B:192:0x0374  */
    /* JADX WARN: Code duplicated, block: B:193:0x0376  */
    /* JADX WARN: Code duplicated, block: B:195:0x037a  */
    /* JADX WARN: Code duplicated, block: B:196:0x037f  */
    /* JADX WARN: Code duplicated, block: B:202:0x038b  */
    /* JADX WARN: Code duplicated, block: B:205:0x038f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0392  */
    /* JADX WARN: Code duplicated, block: B:212:0x039f  */
    /* JADX WARN: Code duplicated, block: B:214:0x03a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:215:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:216:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:218:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:220:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:524:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:525:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:527:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:528:0x08d8  */
    /* JADX WARN: Code duplicated, block: B:534:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:537:0x08e8  */
    /* JADX WARN: Code duplicated, block: B:539:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:544:0x08f8  */
    public PaymentBaseClass f4bPf(Pair newSelectedCombination, PaymentCombinationAPIResponse paymentCombResponse, boolean isCollectRequest) {
        PaymentData paymentData;
        DestinationPayment destinationPayment;
        MetaDetails destinationMetaDetails;
        ExtraDataPlugin extraDataPlugin;
        String name;
        boolean z10;
        ReceiverInfo receiverInfo;
        String phoneNumber;
        String receiverType;
        DestinationPayment destinationPayment2;
        MetaDetails destinationMetaDetails2;
        N1vNRFSd n1vNRFSd;
        N1vNRFSd n1vNRFSd2;
        String vpaId;
        DestinationPayment destinationPayment3;
        String type;
        Map mutableMap;
        Map mutableMap2;
        HashMap<String, String> extendedInfo;
        List<DestinationPayment> destinationPaymentOptionsList;
        Map mutableMap3;
        Map mutableMap4;
        ReceiverData receiverData;
        CurrencyConversionData currencyConversionDataOZ7qYn;
        PaymentData paymentData2;
        String mcc;
        DestinationPayment destinationPayment4;
        MetaDetails destinationMetaDetails3;
        ExtraDataPlugin extraDataPlugin2;
        String name2;
        boolean z11;
        N1vNRFSd n1vNRFSd3;
        String bankName;
        String strEszJ2B0a;
        N1vNRFSd n1vNRFSd4;
        String strAXYSYCVY;
        N1vNRFSd n1vNRFSd5;
        String strAXYSYCVY2;
        String phoneNumber2;
        String type2;
        DestinationPayment destinationPayment5;
        MetaDetails destinationMetaDetails4;
        String bankName2;
        Intrinsics.checkNotNullParameter(paymentCombResponse, "paymentCombResponse");
        if (newSelectedCombination == null) {
            this.selectedCombination = UpiUtilsKT.eszJ2B0a.ydGaB1bU(paymentCombResponse, null, null, null, false, (String) this.preferredBioAuthAccRefId.getAndSet(null));
        } else {
            this.selectedCombination = newSelectedCombination;
        }
        List<SourcePayment> sourcePaymentOptionsList = paymentCombResponse.getSourcePaymentOptionsList();
        if (sourcePaymentOptionsList == null || sourcePaymentOptionsList.isEmpty() || (destinationPaymentOptionsList = paymentCombResponse.getDestinationPaymentOptionsList()) == null || destinationPaymentOptionsList.isEmpty()) {
            if (this.receiverData == null) {
                this.receiverData = new ReceiverData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108863, null);
            }
            this.instrumentData = new InstrumentData(null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, 32767, null);
            this.paymentData = new PaymentData(null, null, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217727, null);
            this.senderData = new SenderData(null, null, null, null, null, null, 63, null);
            InstrumentData instrumentData = this.instrumentData;
            if (instrumentData != null) {
                ReceiverInfo receiverInfo2 = paymentCombResponse.getReceiverInfo();
                if (receiverInfo2 == null || (vpaId = receiverInfo2.getVpa()) == null) {
                    List<DestinationPayment> destinationPaymentOptionsList2 = paymentCombResponse.getDestinationPaymentOptionsList();
                    vpaId = (destinationPaymentOptionsList2 == null || (destinationPayment3 = (DestinationPayment) CollectionsKt.getOrNull(destinationPaymentOptionsList2, 0)) == null) ? null : destinationPayment3.getVpaId();
                }
                instrumentData.gA0EO(vpaId);
                ReceiverInfo receiverInfo3 = paymentCombResponse.getReceiverInfo();
                instrumentData.nyeBEo(receiverInfo3 != null ? receiverInfo3.getAccountIfsc() : null);
                ReceiverInfo receiverInfo4 = paymentCombResponse.getReceiverInfo();
                instrumentData.c1pvtY(receiverInfo4 != null ? receiverInfo4.getAccountNumber() : null);
                ReceiverInfo receiverInfo5 = paymentCombResponse.getReceiverInfo();
                instrumentData.eTQUrp(receiverInfo5 != null ? receiverInfo5.getCustId() : null);
                ExtraDataPlugin extraData = paymentCombResponse.getExtraData();
                instrumentData.mK94T(extraData != null ? extraData.getBankName() : null);
                instrumentData.bsO5Vo(paymentCombResponse.getErrCodeInfo());
                ReceiverInfo receiverInfo6 = paymentCombResponse.getReceiverInfo();
                instrumentData.wtGiK9b(receiverInfo6 != null ? receiverInfo6.getMerchantId() : null);
                BottomSheetData preSelectionBottomSheet = paymentCombResponse.getPreSelectionBottomSheet();
                if (preSelectionBottomSheet != null && (type = preSelectionBottomSheet.getType()) != null && type.equals(UvR31Td.PAYMENT_TYPE_UPI_ONBOARDING.getType())) {
                    List<SourcePayment> sourcePaymentOptionsList2 = paymentCombResponse.getSourcePaymentOptionsList();
                    if (sourcePaymentOptionsList2 != null) {
                        ArrayList<SourcePayment> arrayList = new ArrayList();
                        for (Object obj : sourcePaymentOptionsList2) {
                            String sourcePaymentIdentifier = ((SourcePayment) obj).getSourcePaymentIdentifier();
                            if (!(sourcePaymentIdentifier == null || StringsKt.isBlank(sourcePaymentIdentifier))) {
                                arrayList.add(obj);
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
                        for (SourcePayment sourcePayment : arrayList) {
                            String sourcePaymentIdentifier2 = sourcePayment.getSourcePaymentIdentifier();
                            Intrinsics.checkNotNull(sourcePaymentIdentifier2);
                            Pair pair = new Pair(sourcePaymentIdentifier2, PaymentInstrumentItem.INSTANCE.oZ7qYn(sourcePayment));
                            linkedHashMap.put(pair.getFirst(), pair.getSecond());
                        }
                        mutableMap = MapsKt.toMutableMap(linkedHashMap);
                    } else {
                        mutableMap = null;
                    }
                    instrumentData.d3penA(mutableMap);
                    List<DestinationPayment> destinationPaymentOptionsList3 = paymentCombResponse.getDestinationPaymentOptionsList();
                    if (destinationPaymentOptionsList3 != null) {
                        ArrayList<DestinationPayment> arrayList2 = new ArrayList();
                        for (Object obj2 : destinationPaymentOptionsList3) {
                            String destinationPaymentIdentifier = ((DestinationPayment) obj2).getDestinationPaymentIdentifier();
                            if (!(destinationPaymentIdentifier == null || StringsKt.isBlank(destinationPaymentIdentifier))) {
                                arrayList2.add(obj2);
                            }
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
                        for (DestinationPayment destinationPayment6 : arrayList2) {
                            String destinationPaymentIdentifier2 = destinationPayment6.getDestinationPaymentIdentifier();
                            Intrinsics.checkNotNull(destinationPaymentIdentifier2);
                            Pair pair2 = new Pair(destinationPaymentIdentifier2, PaymentInstrumentItem.INSTANCE.osx7Pl0E(destinationPayment6));
                            linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
                        }
                        mutableMap2 = MapsKt.toMutableMap(linkedHashMap2);
                    } else {
                        mutableMap2 = null;
                    }
                    instrumentData.n84TFkA9(mutableMap2);
                }
            }
            InstrumentData instrumentData2 = this.instrumentData;
            if (instrumentData2 != null) {
                instrumentData2.getReceiverVPA();
            }
            ReceiverData receiverData2 = this.receiverData;
            if (receiverData2 != null) {
                if (paymentCombResponse.getCurrencyConversionInfo() == null) {
                    extraDataPlugin = this.extraData;
                    if (extraDataPlugin != null) {
                        name = extraDataPlugin.getDisplayName();
                    } else {
                        name = null;
                    }
                    if (name != null || StringsKt.isBlank(name)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        name = null;
                    }
                    if (name == null) {
                        name = receiverData2.getName();
                        if (name != null || StringsKt.isBlank(name)) {
                            name = null;
                        }
                        if (name == null && ((receiverInfo = paymentCombResponse.getReceiverInfo()) == null || (name = receiverInfo.getName()) == null || StringsKt.isBlank(name))) {
                            name = null;
                        }
                    }
                } else {
                    ReceiverInfo receiverInfo7 = paymentCombResponse.getReceiverInfo();
                    String name3 = receiverInfo7 != null ? receiverInfo7.getName() : null;
                    if (name3 == null || StringsKt.isBlank(name3)) {
                        extraDataPlugin = this.extraData;
                        if (extraDataPlugin != null) {
                            name = extraDataPlugin.getDisplayName();
                        } else {
                            name = null;
                        }
                        if (name != null) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (z10) {
                            name = null;
                        }
                        if (name == null) {
                            name = receiverData2.getName();
                            if (name != null) {
                                name = null;
                            } else {
                                name = null;
                            }
                            if (name == null) {
                                name = null;
                            }
                        }
                    } else {
                        ReceiverInfo receiverInfo8 = paymentCombResponse.getReceiverInfo();
                        if (receiverInfo8 != null) {
                            name = receiverInfo8.getName();
                        } else {
                            name = null;
                        }
                    }
                }
                receiverData2.wtGiK9b(name);
                ReceiverInfo receiverInfo9 = paymentCombResponse.getReceiverInfo();
                String picture = receiverInfo9 != null ? receiverInfo9.getPicture() : null;
                if (picture == null || StringsKt.isBlank(picture)) {
                    picture = null;
                }
                if (picture == null) {
                    picture = receiverData2.getImageURL();
                }
                receiverData2.eImdmIyv(picture);
                receiverData2.myMyVU(ZTkvew3.egsKh(receiverData2.getName()));
                List<DestinationPayment> destinationPaymentOptionsList4 = paymentCombResponse.getDestinationPaymentOptionsList();
                DestinationPayment destinationPayment7 = destinationPaymentOptionsList4 != null ? (DestinationPayment) CollectionsKt.getOrNull(destinationPaymentOptionsList4, 0) : null;
                if (destinationPayment7 != null) {
                    InstrumentData instrumentData3 = this.instrumentData;
                    if (instrumentData3 != null) {
                        instrumentData3.fk0tr(PaymentInstrumentItem.INSTANCE.osx7Pl0E(destinationPayment7));
                        Unit unit = Unit.INSTANCE;
                    }
                    String verifiedName = destinationPayment7.getVerifiedName();
                    if (verifiedName == null) {
                        N1vNRFSd n1vNRFSd6 = this.validateVPADetails;
                        verifiedName = n1vNRFSd6 != null ? n1vNRFSd6.eszJ2B0a() : null;
                    }
                    receiverData2.aNB31q(verifiedName);
                    ExtraDataPlugin extraDataPlugin3 = this.extraData;
                    String nameSubHeader = destinationPayment7.getNameSubHeader();
                    if (nameSubHeader == null) {
                        InstrumentData instrumentData4 = this.instrumentData;
                        nameSubHeader = ((instrumentData4 == null || !instrumentData4.oyaOvpOs()) && (n1vNRFSd2 = this.validateVPADetails) != null) ? n1vNRFSd2.aXYSYCVY() : null;
                    }
                    receiverData2.jdF33N(oyaOvpOs(extraDataPlugin3, nameSubHeader, destinationPayment7.getVerifiedName()));
                    String nameSubHeader2 = destinationPayment7.getNameSubHeader();
                    if (nameSubHeader2 == null) {
                        InstrumentData instrumentData5 = this.instrumentData;
                        nameSubHeader2 = ((instrumentData5 == null || !instrumentData5.oyaOvpOs()) && (n1vNRFSd = this.validateVPADetails) != null) ? n1vNRFSd.aXYSYCVY() : null;
                    }
                    receiverData2.ceTXybVl(nameSubHeader2);
                    Unit unit2 = Unit.INSTANCE;
                }
                ReceiverInfo receiverInfo10 = paymentCombResponse.getReceiverInfo();
                if (receiverInfo10 == null || (phoneNumber = receiverInfo10.getPhoneNumber()) == null) {
                    phoneNumber = receiverData2.getPhoneNumber();
                }
                receiverData2.gA0EO(phoneNumber);
                ExtraDataPlugin extraDataPlugin4 = this.extraData;
                receiverData2.n84TFkA9(extraDataPlugin4 != null ? extraDataPlugin4.getContactBookName() : null);
                ExtraDataPlugin extraDataPlugin5 = this.extraData;
                receiverData2.nyeBEo(extraDataPlugin5 != null ? extraDataPlugin5.isMobileNumberMasked() : null);
                ExtraDataPlugin extraDataPlugin6 = this.extraData;
                receiverData2.rtsRj(extraDataPlugin6 != null ? extraDataPlugin6.getBankName() : null);
                ReceiverInfo receiverInfo11 = paymentCombResponse.getReceiverInfo();
                if (receiverInfo11 == null || (receiverType = receiverInfo11.getType()) == null) {
                    List<DestinationPayment> destinationPaymentOptionsList5 = paymentCombResponse.getDestinationPaymentOptionsList();
                    receiverType = (destinationPaymentOptionsList5 == null || (destinationPayment2 = (DestinationPayment) CollectionsKt.getOrNull(destinationPaymentOptionsList5, 0)) == null || (destinationMetaDetails2 = destinationPayment2.getDestinationMetaDetails()) == null) ? null : destinationMetaDetails2.getReceiverType();
                    if (receiverType == null) {
                        receiverType = receiverData2.getType();
                    }
                }
                receiverData2.d3penA(receiverType);
                SenderInfo senderInfo = paymentCombResponse.getSenderInfo();
                receiverData2.egsKh(senderInfo != null ? senderInfo.isSelfTransfer() : null);
                ReceiverInfo receiverInfo12 = paymentCombResponse.getReceiverInfo();
                receiverData2.z3luKc(receiverInfo12 != null ? receiverInfo12.getReceiverMaxLimit() : null);
                ReceiverInfo receiverInfo13 = paymentCombResponse.getReceiverInfo();
                receiverData2.fk0tr(receiverInfo13 != null ? receiverInfo13.getReceiverLimitBreachMsg() : null);
                ReceiverInfo receiverInfo14 = paymentCombResponse.getReceiverInfo();
                receiverData2.f4bPf(receiverInfo14 != null ? receiverInfo14.isUnverifiedPopup() : null);
                ReceiverInfo receiverInfo15 = paymentCombResponse.getReceiverInfo();
                receiverData2.oyaOvpOs(receiverInfo15 != null ? receiverInfo15.getChannelId() : null);
                ReceiverInfo receiverInfo16 = paymentCombResponse.getReceiverInfo();
                receiverData2.sVizei(receiverInfo16 != null ? receiverInfo16.getVerifiedTag() : null);
            }
            SenderData senderData = this.senderData;
            if (senderData != null) {
                SenderInfo senderInfo2 = paymentCombResponse.getSenderInfo();
                senderData.osx7Pl0E(senderInfo2 != null ? senderInfo2.getKyc() : null);
                SenderInfo senderInfo3 = paymentCombResponse.getSenderInfo();
                senderData.zDWsfFRp(senderInfo3 != null ? senderInfo3.getEmail() : null);
            }
            PaymentData paymentData3 = this.paymentData;
            if (paymentData3 != null) {
                List<DestinationPayment> destinationPaymentOptionsList6 = paymentCombResponse.getDestinationPaymentOptionsList();
                paymentData3.f4bPf((destinationPaymentOptionsList6 == null || (destinationPayment = (DestinationPayment) CollectionsKt.getOrNull(destinationPaymentOptionsList6, 0)) == null || (destinationMetaDetails = destinationPayment.getDestinationMetaDetails()) == null) ? null : destinationMetaDetails.getMcc());
                Unit unit3 = Unit.INSTANCE;
            }
            ExtraDataPlugin extraData2 = paymentCombResponse.getExtraData();
            if (extraData2 != null && extraData2.getAmount() != null && (paymentData = this.paymentData) != null) {
                UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
                ExtraDataPlugin extraData3 = paymentCombResponse.getExtraData();
                paymentData.eTQUrp(Double.valueOf(upiUtilsKT.zlPyDfl(extraData3 != null ? extraData3.getAmount() : null)));
                paymentData.nyeBEo(ExtensionsKt.q1ORKN(String.valueOf(paymentData.getAmount())));
                ExtraDataPlugin extraData4 = paymentCombResponse.getExtraData();
                paymentData.myMyVU(extraData4 != null ? extraData4.getComment() : null);
            }
            PaymentData paymentData4 = this.paymentData;
            if (paymentData4 != null) {
                OrderInfo orderInfo = paymentCombResponse.getOrderInfo();
                paymentData4.sgXstV(orderInfo != null ? orderInfo.getOrderId() : null);
                Unit unit4 = Unit.INSTANCE;
            }
        } else {
            Pair pair3 = this.selectedCombination;
            String str = pair3 != null ? (String) pair3.getSecond() : null;
            Pair pair4 = this.selectedCombination;
            String str2 = pair4 != null ? (String) pair4.getFirst() : null;
            if (this.instrumentData == null) {
                this.instrumentData = new InstrumentData(null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, 32767, null);
            }
            InstrumentData instrumentData6 = this.instrumentData;
            Intrinsics.checkNotNull(instrumentData6);
            List<SourcePayment> sourcePaymentOptionsList3 = paymentCombResponse.getSourcePaymentOptionsList();
            if (sourcePaymentOptionsList3 != null) {
                ArrayList<SourcePayment> arrayList3 = new ArrayList();
                for (Object obj3 : sourcePaymentOptionsList3) {
                    String sourcePaymentIdentifier3 = ((SourcePayment) obj3).getSourcePaymentIdentifier();
                    if (!(sourcePaymentIdentifier3 == null || StringsKt.isBlank(sourcePaymentIdentifier3))) {
                        arrayList3.add(obj3);
                    }
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList3, 10)), 16));
                for (SourcePayment sourcePayment2 : arrayList3) {
                    String sourcePaymentIdentifier4 = sourcePayment2.getSourcePaymentIdentifier();
                    Intrinsics.checkNotNull(sourcePaymentIdentifier4);
                    Pair pair5 = new Pair(sourcePaymentIdentifier4, PaymentInstrumentItem.INSTANCE.oZ7qYn(sourcePayment2));
                    linkedHashMap3.put(pair5.getFirst(), pair5.getSecond());
                }
                mutableMap3 = MapsKt.toMutableMap(linkedHashMap3);
            } else {
                mutableMap3 = null;
            }
            instrumentData6.d3penA(mutableMap3);
            InstrumentData instrumentData7 = this.instrumentData;
            Intrinsics.checkNotNull(instrumentData7);
            List<DestinationPayment> destinationPaymentOptionsList7 = paymentCombResponse.getDestinationPaymentOptionsList();
            if (destinationPaymentOptionsList7 != null) {
                ArrayList<DestinationPayment> arrayList4 = new ArrayList();
                for (Object obj4 : destinationPaymentOptionsList7) {
                    String destinationPaymentIdentifier3 = ((DestinationPayment) obj4).getDestinationPaymentIdentifier();
                    if (!(destinationPaymentIdentifier3 == null || StringsKt.isBlank(destinationPaymentIdentifier3))) {
                        arrayList4.add(obj4);
                    }
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList4, 10)), 16));
                for (DestinationPayment destinationPayment8 : arrayList4) {
                    String destinationPaymentIdentifier4 = destinationPayment8.getDestinationPaymentIdentifier();
                    Intrinsics.checkNotNull(destinationPaymentIdentifier4);
                    Pair pair6 = new Pair(destinationPaymentIdentifier4, PaymentInstrumentItem.INSTANCE.osx7Pl0E(destinationPayment8));
                    linkedHashMap4.put(pair6.getFirst(), pair6.getSecond());
                }
                mutableMap4 = MapsKt.toMutableMap(linkedHashMap4);
            } else {
                mutableMap4 = null;
            }
            instrumentData7.n84TFkA9(mutableMap4);
            InstrumentData instrumentData8 = this.instrumentData;
            Intrinsics.checkNotNull(instrumentData8);
            instrumentData8.bsO5Vo(paymentCombResponse.getErrCodeInfo());
            Pair pairQLLw0g = qLLw0g(str, str2);
            PaymentInstrumentItem paymentInstrumentItem = (PaymentInstrumentItem) pairQLLw0g.component1();
            PaymentInstrumentItem paymentInstrumentItem2 = (PaymentInstrumentItem) pairQLLw0g.component2();
            if (this.receiverData == null) {
                this.receiverData = new ReceiverData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108863, null);
            }
            if (this.senderData == null) {
                this.senderData = new SenderData(null, null, null, null, null, null, 63, null);
            }
            if (this.paymentData == null) {
                this.paymentData = new PaymentData(null, null, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217727, null);
            }
            InstrumentData instrumentData9 = this.instrumentData;
            if (instrumentData9 != null) {
                instrumentData9.ceTXybVl(isCollectRequest ? instrumentData9.getSenderVPA() : paymentInstrumentItem2 != null ? paymentInstrumentItem2.getVpaId() : null);
                instrumentData9.gA0EO(paymentInstrumentItem != null ? paymentInstrumentItem.getVpaId() : null);
                instrumentData9.nyeBEo(paymentInstrumentItem != null ? paymentInstrumentItem.getIfsc() : null);
                instrumentData9.c1pvtY(paymentInstrumentItem != null ? paymentInstrumentItem.getAccountNumber() : null);
                if (paymentInstrumentItem == null || (bankName2 = paymentInstrumentItem.getBankName()) == null) {
                    ExtraDataPlugin extraDataPlugin7 = this.extraData;
                    bankName2 = extraDataPlugin7 != null ? extraDataPlugin7.getBankName() : null;
                }
                instrumentData9.mK94T(bankName2);
                instrumentData9.z3luKc(paymentInstrumentItem2);
                instrumentData9.fk0tr(paymentInstrumentItem);
                ReceiverInfo receiverInfo17 = paymentCombResponse.getReceiverInfo();
                instrumentData9.eTQUrp(receiverInfo17 != null ? receiverInfo17.getCustId() : null);
                SenderInfo senderInfo4 = paymentCombResponse.getSenderInfo();
                instrumentData9.egsKh(senderInfo4 != null ? senderInfo4.getCustId() : null);
                ReceiverInfo receiverInfo18 = paymentCombResponse.getReceiverInfo();
                instrumentData9.wtGiK9b(receiverInfo18 != null ? receiverInfo18.getMerchantId() : null);
                String accRefId = paymentInstrumentItem != null ? paymentInstrumentItem.getAccRefId() : null;
                if (accRefId != null && accRefId.length() != 0) {
                    instrumentData9.eImdmIyv(paymentInstrumentItem != null ? paymentInstrumentItem.getAccRefId() : null);
                }
            }
            InstrumentData instrumentData10 = this.instrumentData;
            if (instrumentData10 != null) {
                instrumentData10.getSenderVPA();
            }
            InstrumentData instrumentData11 = this.instrumentData;
            if (instrumentData11 != null) {
                instrumentData11.getReceiverVPA();
            }
            ReceiverData receiverData3 = this.receiverData;
            if (receiverData3 != null) {
                InstrumentData instrumentData12 = this.instrumentData;
                if (instrumentData12 != null) {
                    instrumentData12.oyaOvpOs();
                }
                InstrumentData instrumentData13 = this.instrumentData;
                if (instrumentData13 == null || !instrumentData13.oyaOvpOs()) {
                    if (paymentCombResponse.getCurrencyConversionInfo() == null) {
                        extraDataPlugin2 = this.extraData;
                        if (extraDataPlugin2 != null) {
                            name2 = extraDataPlugin2.getDisplayName();
                        } else {
                            name2 = null;
                        }
                        if (name2 != null || StringsKt.isBlank(name2)) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            name2 = null;
                        }
                        if (name2 == null) {
                            name2 = receiverData3.getName();
                            if (name2 != null || StringsKt.isBlank(name2)) {
                                name2 = null;
                            }
                            if (name2 == null) {
                                if (paymentInstrumentItem != null) {
                                    name2 = paymentInstrumentItem.getVerifiedName();
                                } else {
                                    name2 = null;
                                }
                                if (name2 == null) {
                                    n1vNRFSd3 = this.validateVPADetails;
                                    if (n1vNRFSd3 != null) {
                                        name2 = n1vNRFSd3.eszJ2B0a();
                                    } else {
                                        name2 = null;
                                    }
                                }
                            }
                        }
                    } else {
                        String verifiedName2 = paymentInstrumentItem != null ? paymentInstrumentItem.getVerifiedName() : null;
                        if (verifiedName2 == null || StringsKt.isBlank(verifiedName2)) {
                            extraDataPlugin2 = this.extraData;
                            if (extraDataPlugin2 != null) {
                                name2 = extraDataPlugin2.getDisplayName();
                            } else {
                                name2 = null;
                            }
                            if (name2 != null) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            if (z11) {
                                name2 = null;
                            }
                            if (name2 == null) {
                                name2 = receiverData3.getName();
                                if (name2 != null) {
                                    name2 = null;
                                } else {
                                    name2 = null;
                                }
                                if (name2 == null) {
                                    if (paymentInstrumentItem != null) {
                                        name2 = paymentInstrumentItem.getVerifiedName();
                                    } else {
                                        name2 = null;
                                    }
                                    if (name2 == null) {
                                        n1vNRFSd3 = this.validateVPADetails;
                                        if (n1vNRFSd3 != null) {
                                            name2 = n1vNRFSd3.eszJ2B0a();
                                        } else {
                                            name2 = null;
                                        }
                                    }
                                }
                            }
                        } else if (paymentInstrumentItem != null) {
                            name2 = paymentInstrumentItem.getVerifiedName();
                        } else {
                            name2 = null;
                        }
                    }
                    receiverData3.wtGiK9b(name2);
                } else {
                    ExtraDataPlugin extraDataPlugin8 = this.extraData;
                    String displayName = extraDataPlugin8 != null ? extraDataPlugin8.getDisplayName() : null;
                    if (displayName == null || StringsKt.isBlank(displayName)) {
                        displayName = null;
                    }
                    if (displayName == null) {
                        ReceiverInfo receiverInfo19 = paymentCombResponse.getReceiverInfo();
                        if (receiverInfo19 == null || (displayName = receiverInfo19.getName()) == null || StringsKt.isBlank(displayName)) {
                            displayName = null;
                        }
                        if (displayName == null) {
                            displayName = paymentInstrumentItem != null ? paymentInstrumentItem.getVerifiedName() : null;
                            if (displayName == null) {
                                N1vNRFSd n1vNRFSd7 = this.validateVPADetails;
                                displayName = n1vNRFSd7 != null ? n1vNRFSd7.eszJ2B0a() : null;
                                if (displayName == null && ((displayName = receiverData3.getName()) == null || StringsKt.isBlank(displayName))) {
                                    displayName = null;
                                }
                            }
                        }
                    }
                    receiverData3.wtGiK9b(displayName);
                }
                receiverData3.getName();
                if (paymentInstrumentItem == null || (bankName = paymentInstrumentItem.getBankName()) == null) {
                    ExtraDataPlugin extraDataPlugin9 = this.extraData;
                    bankName = extraDataPlugin9 != null ? extraDataPlugin9.getBankName() : null;
                }
                receiverData3.rtsRj(bankName);
                ReceiverInfo receiverInfo20 = paymentCombResponse.getReceiverInfo();
                String picture2 = receiverInfo20 != null ? receiverInfo20.getPicture() : null;
                if (picture2 == null || StringsKt.isBlank(picture2)) {
                    picture2 = null;
                }
                if (picture2 == null) {
                    picture2 = receiverData3.getImageURL();
                }
                receiverData3.eImdmIyv(picture2);
                if (paymentInstrumentItem == null || (strEszJ2B0a = paymentInstrumentItem.getVerifiedName()) == null) {
                    N1vNRFSd n1vNRFSd8 = this.validateVPADetails;
                    strEszJ2B0a = n1vNRFSd8 != null ? n1vNRFSd8.eszJ2B0a() : null;
                }
                receiverData3.aNB31q(strEszJ2B0a);
                ExtraDataPlugin extraDataPlugin10 = this.extraData;
                if (paymentInstrumentItem == null || (strAXYSYCVY = paymentInstrumentItem.getNameSubHeader()) == null) {
                    InstrumentData instrumentData14 = this.instrumentData;
                    strAXYSYCVY = ((instrumentData14 == null || !instrumentData14.oyaOvpOs()) && (n1vNRFSd4 = this.validateVPADetails) != null) ? n1vNRFSd4.aXYSYCVY() : null;
                }
                receiverData3.jdF33N(oyaOvpOs(extraDataPlugin10, strAXYSYCVY, paymentInstrumentItem != null ? paymentInstrumentItem.getVerifiedName() : null));
                if (paymentInstrumentItem == null || (strAXYSYCVY2 = paymentInstrumentItem.getNameSubHeader()) == null) {
                    InstrumentData instrumentData15 = this.instrumentData;
                    strAXYSYCVY2 = ((instrumentData15 == null || !instrumentData15.oyaOvpOs()) && (n1vNRFSd5 = this.validateVPADetails) != null) ? n1vNRFSd5.aXYSYCVY() : null;
                }
                receiverData3.ceTXybVl(strAXYSYCVY2);
                receiverData3.fIz14cTt(paymentInstrumentItem != null ? paymentInstrumentItem.getVerifiedNameMessage() : null);
                receiverData3.myMyVU(ZTkvew3.egsKh(receiverData3.getName()));
                ReceiverInfo receiverInfo21 = paymentCombResponse.getReceiverInfo();
                if (receiverInfo21 == null || (phoneNumber2 = receiverInfo21.getPhoneNumber()) == null) {
                    phoneNumber2 = receiverData3.getPhoneNumber();
                }
                receiverData3.gA0EO(phoneNumber2);
                ExtraDataPlugin extraDataPlugin11 = this.extraData;
                receiverData3.n84TFkA9(extraDataPlugin11 != null ? extraDataPlugin11.getContactBookName() : null);
                ExtraDataPlugin extraDataPlugin12 = this.extraData;
                receiverData3.nyeBEo(extraDataPlugin12 != null ? extraDataPlugin12.isMobileNumberMasked() : null);
                List<DestinationPayment> destinationPaymentOptionsList8 = paymentCombResponse.getDestinationPaymentOptionsList();
                if (destinationPaymentOptionsList8 == null || (destinationPayment5 = (DestinationPayment) CollectionsKt.getOrNull(destinationPaymentOptionsList8, 0)) == null || (destinationMetaDetails4 = destinationPayment5.getDestinationMetaDetails()) == null || (type2 = destinationMetaDetails4.getReceiverType()) == null) {
                    type2 = receiverData3.getType();
                }
                receiverData3.d3penA(type2);
                SenderInfo senderInfo5 = paymentCombResponse.getSenderInfo();
                receiverData3.egsKh(senderInfo5 != null ? senderInfo5.isSelfTransfer() : null);
                ReceiverInfo receiverInfo22 = paymentCombResponse.getReceiverInfo();
                receiverData3.sgXstV(receiverInfo22 != null ? receiverInfo22.getUserType() : null);
                ReceiverInfo receiverInfo23 = paymentCombResponse.getReceiverInfo();
                receiverData3.z3luKc(receiverInfo23 != null ? receiverInfo23.getReceiverMaxLimit() : null);
                ReceiverInfo receiverInfo24 = paymentCombResponse.getReceiverInfo();
                receiverData3.fk0tr(receiverInfo24 != null ? receiverInfo24.getReceiverLimitBreachMsg() : null);
                ReceiverInfo receiverInfo25 = paymentCombResponse.getReceiverInfo();
                receiverData3.f4bPf(receiverInfo25 != null ? receiverInfo25.isUnverifiedPopup() : null);
                ReceiverInfo receiverInfo26 = paymentCombResponse.getReceiverInfo();
                receiverData3.oyaOvpOs(receiverInfo26 != null ? receiverInfo26.getChannelId() : null);
                ReceiverInfo receiverInfo27 = paymentCombResponse.getReceiverInfo();
                receiverData3.sVizei(receiverInfo27 != null ? receiverInfo27.getVerifiedTag() : null);
            }
            ReceiverData receiverData4 = this.receiverData;
            String name4 = receiverData4 != null ? receiverData4.getName() : null;
            if ((name4 == null || StringsKt.isBlank(name4)) && (receiverData = this.receiverData) != null) {
                String nameSubHeader3 = receiverData != null ? receiverData.getNameSubHeader() : null;
                InstrumentData instrumentData16 = this.instrumentData;
                String receiverVPA = instrumentData16 != null ? instrumentData16.getReceiverVPA() : null;
                ExtraDataPlugin extraDataPlugin13 = this.extraData;
                receiverData.wtGiK9b(myMyVU(nameSubHeader3, receiverVPA, extraDataPlugin13 != null ? Intrinsics.areEqual(extraDataPlugin13.isVpaEntered(), Boolean.TRUE) : false, Intrinsics.areEqual(MY3jR.eszJ2B0a.aXYSYCVY("eas_payee_masking_enabled", Boolean.FALSE), Boolean.TRUE)));
                Unit unit5 = Unit.INSTANCE;
            }
            SenderData senderData2 = this.senderData;
            if (senderData2 != null) {
                SenderInfo senderInfo6 = paymentCombResponse.getSenderInfo();
                senderData2.dUI84(senderInfo6 != null ? senderInfo6.getName() : null);
                SenderInfo senderInfo7 = paymentCombResponse.getSenderInfo();
                senderData2.ivfTYNl(senderInfo7 != null ? senderInfo7.getPicture() : null);
                SenderInfo senderInfo8 = paymentCombResponse.getSenderInfo();
                senderData2.oZ7qYn(senderInfo8 != null ? senderInfo8.getPhoneNumber() : null);
                SenderInfo senderInfo9 = paymentCombResponse.getSenderInfo();
                senderData2.osx7Pl0E(senderInfo9 != null ? senderInfo9.getKyc() : null);
                SenderInfo senderInfo10 = paymentCombResponse.getSenderInfo();
                senderData2.zDWsfFRp(senderInfo10 != null ? senderInfo10.getEmail() : null);
            }
            PaymentData paymentData5 = this.paymentData;
            if (paymentData5 != null) {
                List<DestinationPayment> destinationPaymentOptionsList9 = paymentCombResponse.getDestinationPaymentOptionsList();
                if (destinationPaymentOptionsList9 == null || (destinationPayment4 = (DestinationPayment) CollectionsKt.getOrNull(destinationPaymentOptionsList9, 0)) == null || (destinationMetaDetails3 = destinationPayment4.getDestinationMetaDetails()) == null || (mcc = destinationMetaDetails3.getMcc()) == null) {
                    PaymentData paymentData6 = this.paymentData;
                    mcc = paymentData6 != null ? paymentData6.getMcc() : null;
                }
                paymentData5.f4bPf(mcc);
                Unit unit6 = Unit.INSTANCE;
            }
            ExtraDataPlugin extraData5 = paymentCombResponse.getExtraData();
            if (extraData5 != null && extraData5.getAmount() != null && (paymentData2 = this.paymentData) != null) {
                UpiUtilsKT upiUtilsKT2 = UpiUtilsKT.eszJ2B0a;
                ExtraDataPlugin extraData6 = paymentCombResponse.getExtraData();
                paymentData2.eTQUrp(Double.valueOf(upiUtilsKT2.zlPyDfl(extraData6 != null ? extraData6.getAmount() : null)));
                paymentData2.nyeBEo(ExtensionsKt.q1ORKN(String.valueOf(paymentData2.getAmount())));
                ExtraDataPlugin extraData7 = paymentCombResponse.getExtraData();
                paymentData2.myMyVU(extraData7 != null ? extraData7.getComment() : null);
            }
            PaymentData paymentData7 = this.paymentData;
            if (paymentData7 != null) {
                CurrencyConversionInfo currencyConversionInfo = paymentCombResponse.getCurrencyConversionInfo();
                if (currencyConversionInfo != null) {
                    paymentData7.z3luKc(currencyConversionInfo.getMerchantPayableAmount());
                    paymentData7.nyeBEo(currencyConversionInfo.getAmountPayableInINR());
                    currencyConversionDataOZ7qYn = oZ7qYn(currencyConversionInfo);
                } else {
                    currencyConversionDataOZ7qYn = null;
                }
                paymentData7.gA0EO(currencyConversionDataOZ7qYn);
                OrderInfo orderInfo2 = paymentCombResponse.getOrderInfo();
                paymentData7.sgXstV(orderInfo2 != null ? orderInfo2.getOrderId() : null);
            }
            PaymentData paymentData8 = this.paymentData;
            if (paymentData8 != null) {
                paymentData8.sVizei(eImdmIyv(paymentCombResponse.getOfferInfo()));
                Unit unit7 = Unit.INSTANCE;
            }
            e13FQ6(isCollectRequest);
        }
        if (isCollectRequest && (this instanceof CollectPaymentModelClass) && (extendedInfo = paymentCombResponse.getExtendedInfo()) != null && extendedInfo.containsKey("merchantVerified")) {
            CollectPaymentModelClass collectPaymentModelClass = (CollectPaymentModelClass) this;
            HashMap<String, String> extendedInfo2 = paymentCombResponse.getExtendedInfo();
            collectPaymentModelClass.pfHToxF(Boolean.valueOf(Boolean.parseBoolean(extendedInfo2 != null ? extendedInfo2.get("merchantVerified") : null)));
        }
        InstrumentData instrumentData17 = this.instrumentData;
        if (instrumentData17 != null) {
            instrumentData17.getReceiverVPA();
        }
        return this;
    }

    public final void fIz14cTt(boolean z10) {
        this.disableStepTwo = z10;
    }

    /* JADX INFO: renamed from: fk0tr, reason: from getter */
    public final HashMap getTransactionMatrix() {
        return this.transactionMatrix;
    }

    /* JADX INFO: renamed from: gA0EO, reason: from getter */
    public final LNd998w getTracker() {
        return this.tracker;
    }

    public final void gOqrBax(InstrumentSheetLabel instrumentSheetLabel) {
        this.instrumentSheetLabel = instrumentSheetLabel;
    }

    public final void hOK23P5(boolean z10) {
        this.isFromCache = z10;
    }

    public final void htsFy(Pair pair) {
        this.selectedCombination = pair;
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final CampaignInfo getCampaignInfo() {
        return this.campaignInfo;
    }

    public final RFQ3AA8 jAM6dcNA(String sourceIdentifier) {
        HashMap map;
        ArrayList arrayList;
        p604to.LNd998w lNd998w;
        if (sourceIdentifier == null || (map = this.transactionMatrix) == null || (arrayList = (ArrayList) map.get(sourceIdentifier)) == null || (lNd998w = (p604to.LNd998w) arrayList.get(0)) == null) {
            return null;
        }
        return lNd998w.getLimits();
    }

    public final void jNLC3lHE(HashMap map) {
        this.postSelectionBottomSheetData = map;
    }

    /* JADX INFO: renamed from: jdF33N, reason: from getter */
    public final List getSuggestedTags() {
        return this.suggestedTags;
    }

    public final void kOOHmYh(BottomSheetData bottomSheetData) {
        this.preSelectionBottomSheetData = bottomSheetData;
    }

    public final void m7KrVcu(HashMap map) {
        this.extendedInfo = map;
    }

    /* JADX INFO: renamed from: mK94T, reason: from getter */
    public final ReceiverData getReceiverData() {
        return this.receiverData;
    }

    /* JADX INFO: renamed from: mTWLV, reason: from getter */
    public final InstrumentData getInstrumentData() {
        return this.instrumentData;
    }

    public final String myMyVU(String nameSubHeader, String receiverVpa, boolean isVpaEntered, boolean isPayeeMaskingEnabled) {
        String strOZ7qYn;
        return (nameSubHeader == null || StringsKt.isBlank(nameSubHeader) || receiverVpa == null || StringsKt.isBlank(receiverVpa) || !StringsKt.equals(nameSubHeader, receiverVpa, true) || isVpaEntered || !isPayeeMaskingEnabled || (strOZ7qYn = MY3jR.eszJ2B0a.oZ7qYn(nameSubHeader)) == null) ? nameSubHeader : strOZ7qYn;
    }

    public final String n84TFkA9() {
        InstrumentData instrumentData;
        InstrumentData instrumentData2 = this.instrumentData;
        if (instrumentData2 == null || !instrumentData2.oyaOvpOs() || (instrumentData = this.instrumentData) == null) {
            return null;
        }
        return instrumentData.getReceiverMid();
    }

    /* JADX INFO: renamed from: nyeBEo, reason: from getter */
    public final SenderData getSenderData() {
        return this.senderData;
    }

    public final void oFBLnx7(HashMap map) {
        this.transactionMatrix = map;
    }

    public final CurrencyConversionData oZ7qYn(CurrencyConversionInfo currencyConversionInfo) {
        return new CurrencyConversionData(currencyConversionInfo.getAmountPayableInINR(), currencyConversionInfo.getMerchantPayableAmount(), currencyConversionInfo.getMerchantCurrency(), Double.parseDouble(currencyConversionInfo.getFX()), Double.parseDouble(currencyConversionInfo.getMkup()));
    }

    public final void oqgjooY(ReceiverData receiverData) {
        this.receiverData = receiverData;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    public final String oyaOvpOs(ExtraDataPlugin extraData, String nameSubHeaderFromAPI, String verifiedNameFromAPI) {
        boolean z10 = false;
        if (Lx1jI.nuVNgEgU(nameSubHeaderFromAPI)) {
            if (extraData != null ? Intrinsics.areEqual(extraData.isMobileNumberMasked(), Boolean.TRUE) : false) {
                return UpiUtilsKT.eszJ2B0a.u4hrVG5i(nameSubHeaderFromAPI);
            }
        } else {
            if (nameSubHeaderFromAPI != null) {
                String str = !StringsKt.isBlank(nameSubHeaderFromAPI) ? nameSubHeaderFromAPI : null;
                if (str != null) {
                    return str;
                }
            }
            if (extraData == null) {
                return null;
            }
            String displayName = extraData.getDisplayName();
            if (displayName != null && displayName.equals(verifiedNameFromAPI)) {
                return null;
            }
            String mobileNo = extraData.getMobileNo();
            if (!(mobileNo == null || StringsKt.isBlank(mobileNo))) {
                return Intrinsics.areEqual(extraData.isMobileNumberMasked(), Boolean.TRUE) ? UpiUtilsKT.eszJ2B0a.u4hrVG5i(extraData.getMobileNo()) : extraData.getMobileNo();
            }
            String vpa = extraData.getVpa();
            if (!(vpa == null || StringsKt.isBlank(vpa))) {
                InstrumentData instrumentData = this.instrumentData;
                if (instrumentData != null && instrumentData.oyaOvpOs()) {
                    z10 = true;
                }
                if (!z10) {
                    return extraData.getVpa();
                }
            }
        }
        return nameSubHeaderFromAPI;
    }

    public final void pXVfQS(MTSenderDisplayInfo mTSenderDisplayInfo) {
        this.sourceTopHeaderInfo = mTSenderDisplayInfo;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final boolean getDisableStepTwo() {
        return this.disableStepTwo;
    }

    public final Pair qLLw0g(String destinationIdentifier, String sourceIdentifier) {
        Map sourceInstruments;
        Map destinationInstruments;
        Set setKeySet;
        Map destinationInstruments2;
        Collection collectionValues;
        PaymentInstrumentItem paymentInstrumentItem;
        Map sourceInstruments2;
        Map destinationInstruments3;
        ArrayList arrayList;
        Map sourceInstruments3;
        ArrayList arrayList2;
        Map destinationInstruments4;
        Map sourceInstruments4;
        Map destinationInstruments5;
        Object obj = null;
        if (destinationIdentifier != null && !StringsKt.isBlank(destinationIdentifier) && sourceIdentifier != null && !StringsKt.isBlank(sourceIdentifier)) {
            InstrumentData instrumentData = this.instrumentData;
            PaymentInstrumentItem paymentInstrumentItem2 = (instrumentData == null || (destinationInstruments5 = instrumentData.getDestinationInstruments()) == null) ? null : (PaymentInstrumentItem) destinationInstruments5.get(destinationIdentifier);
            Intrinsics.checkNotNull(paymentInstrumentItem2);
            InstrumentData instrumentData2 = this.instrumentData;
            if (instrumentData2 != null && (sourceInstruments4 = instrumentData2.getSourceInstruments()) != null) {
                obj = (PaymentInstrumentItem) sourceInstruments4.get(sourceIdentifier);
            }
            Intrinsics.checkNotNull(obj);
            return new Pair(paymentInstrumentItem2, obj);
        }
        if (destinationIdentifier != null && !StringsKt.isBlank(destinationIdentifier)) {
            InstrumentData instrumentData3 = this.instrumentData;
            PaymentInstrumentItem paymentInstrumentItem3 = (instrumentData3 == null || (destinationInstruments4 = instrumentData3.getDestinationInstruments()) == null) ? null : (PaymentInstrumentItem) destinationInstruments4.get(destinationIdentifier);
            Intrinsics.checkNotNull(paymentInstrumentItem3);
            InstrumentData instrumentData4 = this.instrumentData;
            if (instrumentData4 != null && (sourceInstruments3 = instrumentData4.getSourceInstruments()) != null) {
                HashMap map = this.combinationMatrix;
                if (map != null && (arrayList2 = (ArrayList) map.get(destinationIdentifier)) != null) {
                    obj = (String) CollectionsKt.first((List) arrayList2);
                }
                obj = (PaymentInstrumentItem) sourceInstruments3.get(obj);
            }
            return new Pair(paymentInstrumentItem3, obj);
        }
        if (sourceIdentifier != null && !StringsKt.isBlank(sourceIdentifier)) {
            InstrumentData instrumentData5 = this.instrumentData;
            if (instrumentData5 == null || (destinationInstruments3 = instrumentData5.getDestinationInstruments()) == null) {
                paymentInstrumentItem = null;
            } else {
                HashMap map2 = this.combinationMatrix;
                paymentInstrumentItem = (PaymentInstrumentItem) destinationInstruments3.get((map2 == null || (arrayList = (ArrayList) map2.get(sourceIdentifier)) == null) ? null : (String) CollectionsKt.first((List) arrayList));
            }
            InstrumentData instrumentData6 = this.instrumentData;
            if (instrumentData6 != null && (sourceInstruments2 = instrumentData6.getSourceInstruments()) != null) {
                obj = (PaymentInstrumentItem) sourceInstruments2.get(sourceIdentifier);
            }
            Intrinsics.checkNotNull(obj);
            return new Pair(paymentInstrumentItem, obj);
        }
        InstrumentData instrumentData7 = this.instrumentData;
        PaymentInstrumentItem paymentInstrumentItem4 = (instrumentData7 == null || (destinationInstruments2 = instrumentData7.getDestinationInstruments()) == null || (collectionValues = destinationInstruments2.values()) == null) ? null : (PaymentInstrumentItem) CollectionsKt.first(collectionValues);
        InstrumentData instrumentData8 = this.instrumentData;
        if (instrumentData8 != null && (sourceInstruments = instrumentData8.getSourceInstruments()) != null) {
            HashMap map3 = this.combinationMatrix;
            if (map3 != null) {
                InstrumentData instrumentData9 = this.instrumentData;
                ArrayList arrayList3 = (ArrayList) map3.get((instrumentData9 == null || (destinationInstruments = instrumentData9.getDestinationInstruments()) == null || (setKeySet = destinationInstruments.keySet()) == null) ? null : (String) CollectionsKt.first(setKeySet));
                if (arrayList3 != null) {
                    obj = (String) CollectionsKt.first((List) arrayList3);
                }
            }
            obj = (PaymentInstrumentItem) sourceInstruments.get(obj);
        }
        return new Pair(paymentInstrumentItem4, obj);
    }

    /* JADX INFO: renamed from: rJCQt16, reason: from getter */
    public final InstrumentSheetLabel getInstrumentSheetLabel() {
        return this.instrumentSheetLabel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RFQ3AA8 rjljd6i() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        Pair pair = this.selectedCombination;
        String str = pair != null ? (String) pair.getFirst() : null;
        Pair pair2 = this.selectedCombination;
        upiUtilsKT.aB0u11(new Object[]{str, pair2 != null ? (String) pair2.getSecond() : null}, new Function1() { // from class: yo.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PaymentBaseClass.zPJpxWz(objectRef, this, (List) obj);
            }
        });
        return (RFQ3AA8) objectRef.element;
    }

    public final void rrOpSI(ExtraDataPlugin extraDataPlugin) {
        this.extraData = extraDataPlugin;
    }

    public final String rtsRj() {
        InstrumentData instrumentData;
        InstrumentData instrumentData2 = this.instrumentData;
        if (instrumentData2 == null || !instrumentData2.oyaOvpOs() || (instrumentData = this.instrumentData) == null) {
            return null;
        }
        return instrumentData.getReceiverVPA();
    }

    /* JADX INFO: renamed from: sMxPLer, reason: from getter */
    public final HashMap getPostSelectionBottomSheetData() {
        return this.postSelectionBottomSheetData;
    }

    public final void sVizei(GU39Hcg gU39Hcg) {
        this.enterAmountFlow = gU39Hcg;
    }

    public final void sgXstV(CampaignInfo campaignInfo) {
        this.campaignInfo = campaignInfo;
    }

    public final void supclA(N1vNRFSd n1vNRFSd) {
        this.validateVPADetails = n1vNRFSd;
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final GU39Hcg getEnterAmountFlow() {
        return this.enterAmountFlow;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final HashMap getExtendedInfo() {
        return this.extendedInfo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        INSTANCE.aXYSYCVY(this, dest, flags);
    }

    /* JADX INFO: renamed from: wtGiK9b, reason: from getter */
    public final MTSenderDisplayInfo getSourceTopHeaderInfo() {
        return this.sourceTopHeaderInfo;
    }

    public final void yRhi0ouT(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(this.instrumentData, flags);
        parcel.writeParcelable(this.receiverData, flags);
        parcel.writeParcelable(this.senderData, flags);
        parcel.writeSerializable(this.paymentCombinationApiResponse);
        parcel.writeParcelable(this.paymentData, flags);
        parcel.writeSerializable(this.transactionMatrix);
        parcel.writeSerializable(this.combinationMatrix);
        parcel.writeSerializable(this.extendedInfo);
        parcel.writeSerializable(this.selectedCombination);
        parcel.writeString(this.category);
        parcel.writeParcelable(this.extraData, flags);
        parcel.writeParcelable(this.sourceTopHeaderInfo, flags);
        parcel.writeSerializable(this.tracker);
        parcel.writeSerializable(this.enterAmountFlow);
        parcel.writeParcelable(this.campaignInfo, flags);
        parcel.writeParcelable(this.instrumentSheetLabel, flags);
        parcel.writeParcelable(this.preSelectionBottomSheetData, flags);
        parcel.writeSerializable(this.postSelectionBottomSheetData);
        parcel.writeByte((byte) (this.disableStepTwo ? 1 : 0));
        parcel.writeByte((byte) (this.isFromCache ? 1 : 0));
        parcel.writeTypedList(this.suggestedTags);
    }

    public final void ydGaB1bU(HashMap map) {
        this.combinationMatrix = map;
    }

    public final void yiLiUsMh(InstrumentData instrumentData) {
        this.instrumentData = instrumentData;
    }

    /* JADX INFO: renamed from: yxejkub, reason: from getter */
    public final ExtraDataPlugin getExtraData() {
        return this.extraData;
    }

    public void z3luKc() {
        if (this.instrumentData == null) {
            this.instrumentData = new InstrumentData(null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, 32767, null);
        }
        if (this.receiverData == null) {
            this.receiverData = new ReceiverData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108863, null);
        }
        if (this.paymentData == null) {
            this.paymentData = new PaymentData(null, null, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217727, null);
        }
        if (this.senderData == null) {
            this.senderData = new SenderData(null, null, null, null, null, null, 63, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x01fd  */
    public final PaymentBaseClass zDWsfFRp(PaymentCombinationAPIResponse paymentCombResponse, boolean isCollectRequest) {
        HashMap map;
        MTSenderDisplayInfo mTSenderDisplayInfo;
        List<SourcePayment> sourcePaymentOptionsList;
        List listEmptyList;
        List listEmptyList2;
        Intrinsics.checkNotNullParameter(paymentCombResponse, "paymentCombResponse");
        CollectionsKt.listOf((Object[]) new String[]{UvR31Td.PAYMENT_TYPE_BANK.getType(), UvR31Td.PAYMENT_TYPE_UPI.getType()});
        HashMap<String, ArrayList<String>> combinationMatrix = paymentCombResponse.getCombinationMatrix();
        if (combinationMatrix != null) {
            List<SourcePayment> sourcePaymentOptionsList2 = paymentCombResponse.getSourcePaymentOptionsList();
            if (sourcePaymentOptionsList2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : sourcePaymentOptionsList2) {
                    if (CollectionsKt.contains(CollectionsKt.listOf((Object[]) new String[]{UvR31Td.PAYMENT_TYPE_NEW_INSTRUMENT_ADDITION.getType(), UvR31Td.PAYMENT_TYPE_UPI_ONBOARDING.getType(), UvR31Td.PAYMENT_TYPE_RE_REGISTRATION.getType(), UvR31Td.PAYMENT_TYPE_BANK_ACCOUNT_OPENING.getType()}), ((SourcePayment) obj).getPaymentType())) {
                        arrayList.add(obj);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String sourcePaymentIdentifier = ((SourcePayment) it2.next()).getSourcePaymentIdentifier();
                    Intrinsics.checkNotNull(sourcePaymentIdentifier);
                    List<DestinationPayment> destinationPaymentOptionsList = paymentCombResponse.getDestinationPaymentOptionsList();
                    if (destinationPaymentOptionsList != null) {
                        List<DestinationPayment> list = destinationPaymentOptionsList;
                        listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it3 = list.iterator();
                        while (it3.hasNext()) {
                            String destinationPaymentIdentifier = ((DestinationPayment) it3.next()).getDestinationPaymentIdentifier();
                            Intrinsics.checkNotNull(destinationPaymentIdentifier);
                            listEmptyList2.add(destinationPaymentIdentifier);
                        }
                    } else {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    combinationMatrix.put(sourcePaymentIdentifier, new ArrayList<>(listEmptyList2));
                }
            }
        } else {
            combinationMatrix = null;
        }
        this.combinationMatrix = combinationMatrix;
        HashMap<String, ArrayList<TransactionMatrixNode>> transactionMatrix = paymentCombResponse.getTransactionMatrix();
        if (transactionMatrix != null && (sourcePaymentOptionsList = paymentCombResponse.getSourcePaymentOptionsList()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : sourcePaymentOptionsList) {
                if (CollectionsKt.contains(CollectionsKt.listOf((Object[]) new String[]{UvR31Td.PAYMENT_TYPE_NEW_INSTRUMENT_ADDITION.getType(), UvR31Td.PAYMENT_TYPE_UPI_ONBOARDING.getType(), UvR31Td.PAYMENT_TYPE_RE_REGISTRATION.getType(), UvR31Td.PAYMENT_TYPE_BANK_ACCOUNT_OPENING.getType()}), ((SourcePayment) obj2).getPaymentType())) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                String sourcePaymentIdentifier2 = ((SourcePayment) it4.next()).getSourcePaymentIdentifier();
                Intrinsics.checkNotNull(sourcePaymentIdentifier2);
                List<DestinationPayment> destinationPaymentOptionsList2 = paymentCombResponse.getDestinationPaymentOptionsList();
                if (destinationPaymentOptionsList2 != null) {
                    List<DestinationPayment> list2 = destinationPaymentOptionsList2;
                    listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it5 = list2.iterator();
                    while (it5.hasNext()) {
                        listEmptyList.add(new TransactionMatrixNode(((DestinationPayment) it5.next()).getDestinationPaymentIdentifier(), null, null, null, null, 30, null));
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                transactionMatrix.put(sourcePaymentIdentifier2, new ArrayList<>(listEmptyList));
            }
        }
        HashMap<String, ArrayList<TransactionMatrixNode>> transactionMatrix2 = paymentCombResponse.getTransactionMatrix();
        if (transactionMatrix2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(transactionMatrix2.size()));
            Iterator<T> it6 = transactionMatrix2.entrySet().iterator();
            while (it6.hasNext()) {
                Map.Entry entry = (Map.Entry) it6.next();
                Object key = entry.getKey();
                Iterable<TransactionMatrixNode> iterable = (Iterable) entry.getValue();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                for (TransactionMatrixNode transactionMatrixNode : iterable) {
                    arrayList3.add(new p604to.LNd998w(transactionMatrixNode.getDestinationPaymentIdentifier(), transactionMatrixNode.getCombinationName(), new RFQ3AA8(transactionMatrixNode.getLimits()), transactionMatrixNode.getExtendedInfo(), transactionMatrixNode.getPaymentMode()));
                }
                linkedHashMap.put(key, new ArrayList(arrayList3));
            }
            Map mutableMap = MapsKt.toMutableMap(linkedHashMap);
            if (mutableMap != null) {
                map = new HashMap(mutableMap);
            } else {
                map = null;
            }
        } else {
            map = null;
        }
        this.transactionMatrix = map;
        MerchantInfo merchantInfo = paymentCombResponse.getMerchantInfo();
        String merchantId = merchantInfo != null ? merchantInfo.getMerchantId() : null;
        this.category = (merchantId == null || StringsKt.isBlank(merchantId)) ? "p2p" : ScanNPayPaymentsConstants.PAYMENT_MODE_P2M;
        InstrumentInfoDTO sourceTopHeader = paymentCombResponse.getSourceTopHeader();
        if (sourceTopHeader != null) {
            String message = sourceTopHeader.getMessage();
            String str = message == null ? "" : message;
            String cta = sourceTopHeader.getCta();
            String str2 = cta == null ? "" : cta;
            String ctaText = sourceTopHeader.getCtaText();
            String str3 = ctaText == null ? "" : ctaText;
            String heading = sourceTopHeader.getHeading();
            String str4 = heading == null ? "" : heading;
            String type = sourceTopHeader.getType();
            mTSenderDisplayInfo = new MTSenderDisplayInfo(str2, str3, "", str, str4, type == null ? "" : type, "", sourceTopHeader.getBgColor(), null, null, null, null, 3840, null);
        } else {
            mTSenderDisplayInfo = null;
        }
        this.sourceTopHeaderInfo = mTSenderDisplayInfo;
        BottomSheetData preSelectionBottomSheet = paymentCombResponse.getPreSelectionBottomSheet();
        if (preSelectionBottomSheet == null) {
            preSelectionBottomSheet = null;
        }
        this.preSelectionBottomSheetData = preSelectionBottomSheet;
        this.instrumentSheetLabel = paymentCombResponse.getInstrumentSheetLabel();
        this.preSelectionBottomSheetData = paymentCombResponse.getPreSelectionBottomSheet();
        this.postSelectionBottomSheetData = paymentCombResponse.getPostSelectionBottomSheet();
        this.campaignInfo = paymentCombResponse.getCampaignInfo();
        ExtraDataPlugin extraData = paymentCombResponse.getExtraData();
        if (extraData == null) {
            extraData = this.extraData;
        }
        this.extraData = extraData;
        this.extendedInfo = paymentCombResponse.getExtendedInfo();
        List<SuggestedTagApiModel> suggestedTags = paymentCombResponse.getSuggestedTags();
        this.suggestedTags = suggestedTags != null ? XbU7b.eszJ2B0a(suggestedTags) : null;
        this.isFromCache = paymentCombResponse.isFromCache();
        f4bPf(null, paymentCombResponse, isCollectRequest);
        return this;
    }

    public final void zlPyDfl(LNd998w lNd998w) {
        this.tracker = lNd998w;
    }

    public PaymentBaseClass(InstrumentData instrumentData, ReceiverData receiverData, PaymentData paymentData, SenderData senderData) {
        this.instrumentData = instrumentData;
        this.receiverData = receiverData;
        this.paymentData = paymentData;
        this.senderData = senderData;
        this.preferredBioAuthAccRefId = new AtomicReference(null);
    }

    public /* synthetic */ PaymentBaseClass(InstrumentData instrumentData, ReceiverData receiverData, PaymentData paymentData, SenderData senderData, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : instrumentData, (i10 & 2) != 0 ? null : receiverData, (i10 & 4) != 0 ? null : paymentData, (i10 & 8) != 0 ? null : senderData);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008f A[Catch: Exception -> 0x0097, TryCatch #0 {Exception -> 0x0097, blocks: (B:38:0x0089, B:41:0x0094, B:40:0x008f), top: B:112:0x0089 }] */
    public PaymentBaseClass(Parcel parcel) {
        HashMap map;
        Serializable serializable;
        Serializable serializable2;
        Serializable serializable3;
        this(0 == true ? 1 : 0, null, null, null, 15, null);
        this.instrumentData = parcel != null ? (InstrumentData) parcel.readParcelable(InstrumentData.class.getClassLoader()) : null;
        this.receiverData = parcel != null ? (ReceiverData) parcel.readParcelable(ReceiverData.class.getClassLoader()) : null;
        this.senderData = parcel != null ? (SenderData) parcel.readParcelable(SenderData.class.getClassLoader()) : null;
        Serializable serializable4 = parcel != null ? parcel.readSerializable() : null;
        this.paymentCombinationApiResponse = serializable4 instanceof PaymentCombinationAPIResponse ? (PaymentCombinationAPIResponse) serializable4 : null;
        this.paymentData = parcel != null ? (PaymentData) parcel.readParcelable(PaymentData.class.getClassLoader()) : null;
        this.transactionMatrix = (HashMap) ((parcel == null || (serializable3 = parcel.readSerializable()) == null) ? new HashMap() : serializable3);
        this.combinationMatrix = (HashMap) ((parcel == null || (serializable2 = parcel.readSerializable()) == null) ? new HashMap() : serializable2);
        if (parcel != null) {
            try {
                Serializable serializable5 = parcel.readSerializable();
                serializable5 = serializable5 == null ? new HashMap() : serializable5;
                map = (HashMap) serializable5;
            } catch (Exception unused) {
                map = new HashMap();
            }
        } else {
            map = (HashMap) serializable5;
        }
        this.extendedInfo = map;
        this.selectedCombination = (Pair) (parcel != null ? parcel.readSerializable() : null);
        this.category = parcel != null ? parcel.readString() : null;
        this.extraData = parcel != null ? (ExtraDataPlugin) parcel.readParcelable(ExtraDataPlugin.class.getClassLoader()) : null;
        this.sourceTopHeaderInfo = parcel != null ? (MTSenderDisplayInfo) parcel.readParcelable(MTSenderDisplayInfo.class.getClassLoader()) : null;
        Serializable serializable6 = parcel != null ? parcel.readSerializable() : null;
        this.tracker = serializable6 instanceof LNd998w ? (LNd998w) serializable6 : null;
        Serializable serializable7 = parcel != null ? parcel.readSerializable() : null;
        this.enterAmountFlow = serializable7 instanceof GU39Hcg ? (GU39Hcg) serializable7 : null;
        this.campaignInfo = parcel != null ? (CampaignInfo) parcel.readParcelable(CampaignInfo.class.getClassLoader()) : null;
        this.instrumentSheetLabel = parcel != null ? (InstrumentSheetLabel) parcel.readParcelable(InstrumentSheetLabel.class.getClassLoader()) : null;
        this.preSelectionBottomSheetData = parcel != null ? (BottomSheetData) parcel.readParcelable(BottomSheetData.class.getClassLoader()) : null;
        this.postSelectionBottomSheetData = (HashMap) ((parcel == null || (serializable = parcel.readSerializable()) == null) ? new HashMap() : serializable);
        this.disableStepTwo = (parcel != null ? parcel.readByte() : (byte) 0) > 0;
        this.isFromCache = (parcel != null ? parcel.readByte() : (byte) 0) > 0;
        this.suggestedTags = parcel != null ? parcel.createTypedArrayList(SuggestedTagModel.INSTANCE) : null;
    }
}
