package net.one97.paytm.upi.transaction.common.models.payment;

import Hj.NUIvmoc;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.ToNumberPolicy;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import easypay.manager.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.pluginupi.common.model.transaction.Conditions;
import net.one97.paytm.pluginupi.common.model.transaction.CredsAllowed;
import net.one97.paytm.pluginupi.common.model.transaction.DestinationPayment;
import net.one97.paytm.pluginupi.common.model.transaction.InstrumentDetailsDTO;
import net.one97.paytm.pluginupi.common.model.transaction.InstrumentInfoDTO;
import net.one97.paytm.pluginupi.common.model.transaction.MetaDetails;
import net.one97.paytm.pluginupi.common.model.transaction.SourceCTA;
import net.one97.paytm.pluginupi.common.model.transaction.SourcePayment;
import net.one97.paytm.pluginupi.common.model.transaction.SubHeaderDTO;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.transaction.common.models.InstrumentConditions;
import net.one97.paytm.upi.transaction.common.models.InstrumentConditionsMeta;
import net.one97.paytm.upi.transaction.common.models.InstrumentMetaDetails;
import net.one97.paytm.upi.transaction.common.models.ItemSourceCTA;
import net.one97.storefront.utils.ViewHolderFactory;
import p497q7.SFMiYa;
import p524r4.HicDZW;
import p604to.MY3jR;
import p751yo.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0003\b£\u0001\b\u0007\u0018\u0000 ð\u00012\u00020\u00012\u00020\u0002:\u0002ñ\u0001BÉ\u0005\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000e\u00120\b\u0002\u0010\u0012\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0010j\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u00104\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u000e\u0012\b\b\u0002\u00105\u001a\u000200\u0012\b\b\u0002\u00107\u001a\u000206\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:\u0012\b\b\u0002\u0010<\u001a\u000206\u0012\b\b\u0002\u0010=\u001a\u000200\u0012\u001c\b\u0002\u0010?\u001a\u0016\u0012\u0004\u0012\u00020>\u0018\u00010\fj\n\u0012\u0004\u0012\u00020>\u0018\u0001`\u000e\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\bF\u0010GB\u0013\b\u0016\u0012\b\u0010I\u001a\u0004\u0018\u00010H¢\u0006\u0004\bF\u0010JJ\u001d\u0010M\u001a\u00020L2\u0006\u0010I\u001a\u00020H2\u0006\u0010K\u001a\u000206¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u0004\u0018\u00010O¢\u0006\u0004\bP\u0010QJ\u0015\u0010S\u001a\u00020L2\u0006\u0010R\u001a\u00020O¢\u0006\u0004\bS\u0010TJ\u001d\u0010V\u001a\u00020L2\u0006\u0010U\u001a\u00020H2\u0006\u0010K\u001a\u000206¢\u0006\u0004\bV\u0010NJ\r\u0010W\u001a\u000206¢\u0006\u0004\bW\u0010XR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010Y\u001a\u0004\b^\u0010[\"\u0004\b_\u0010]R$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010Y\u001a\u0004\b`\u0010[\"\u0004\ba\u0010]R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010Y\u001a\u0004\bb\u0010[\"\u0004\bc\u0010]R$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010Y\u001a\u0004\bd\u0010[\"\u0004\be\u0010]R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010Y\u001a\u0004\bf\u0010[\"\u0004\bg\u0010]R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010Y\u001a\u0004\bh\u0010[\"\u0004\bi\u0010]R$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010Y\u001a\u0004\bj\u0010[\"\u0004\bk\u0010]R6\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pRJ\u0010\u0012\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0010j\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR$\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010Y\u001a\u0004\bv\u0010[\"\u0004\bw\u0010]R$\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010Y\u001a\u0004\bx\u0010[\"\u0004\by\u0010]R$\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010Y\u001a\u0004\bz\u0010[\"\u0004\b{\u0010]R$\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010Y\u001a\u0004\b|\u0010[\"\u0004\b}\u0010]R$\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010Y\u001a\u0004\b~\u0010[\"\u0004\b\u007f\u0010]R&\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0018\u0010Y\u001a\u0005\b\u0080\u0001\u0010[\"\u0005\b\u0081\u0001\u0010]R&\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0019\u0010Y\u001a\u0005\b\u0082\u0001\u0010[\"\u0005\b\u0083\u0001\u0010]R&\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u001a\u0010Y\u001a\u0005\b\u0084\u0001\u0010[\"\u0005\b\u0085\u0001\u0010]R&\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u001b\u0010Y\u001a\u0005\b\u0086\u0001\u0010[\"\u0005\b\u0087\u0001\u0010]R&\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u001c\u0010Y\u001a\u0005\b\u0088\u0001\u0010[\"\u0005\b\u0089\u0001\u0010]R)\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001e\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R&\u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u001f\u0010Y\u001a\u0005\b\u008f\u0001\u0010[\"\u0005\b\u0090\u0001\u0010]R&\u0010 \u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b \u0010Y\u001a\u0005\b\u0091\u0001\u0010[\"\u0005\b\u0092\u0001\u0010]R)\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\"\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R&\u0010#\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b#\u0010Y\u001a\u0005\b\u0098\u0001\u0010[\"\u0005\b\u0099\u0001\u0010]R&\u0010$\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b$\u0010Y\u001a\u0005\b\u009a\u0001\u0010[\"\u0005\b\u009b\u0001\u0010]R&\u0010%\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b%\u0010Y\u001a\u0005\b\u009c\u0001\u0010[\"\u0005\b\u009d\u0001\u0010]R\u0018\u0010&\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010YR$\u0010'\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b'\u0010Y\u001a\u0005\b\u009e\u0001\u0010[\"\u0005\b\u009f\u0001\u0010]R&\u0010(\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b(\u0010Y\u001a\u0005\b \u0001\u0010[\"\u0005\b¡\u0001\u0010]R&\u0010)\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b)\u0010Y\u001a\u0005\b¢\u0001\u0010[\"\u0005\b£\u0001\u0010]R&\u0010*\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b*\u0010Y\u001a\u0005\b¤\u0001\u0010[\"\u0005\b¥\u0001\u0010]R&\u0010+\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b+\u0010Y\u001a\u0005\b¦\u0001\u0010[\"\u0005\b§\u0001\u0010]R&\u0010,\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b,\u0010Y\u001a\u0005\b¨\u0001\u0010[\"\u0005\b©\u0001\u0010]R)\u0010.\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b.\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R&\u0010/\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b/\u0010Y\u001a\u0005\b¯\u0001\u0010[\"\u0005\b°\u0001\u0010]R(\u00101\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b1\u0010±\u0001\u001a\u0005\b1\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R&\u00102\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b2\u0010Y\u001a\u0005\bµ\u0001\u0010[\"\u0005\b¶\u0001\u0010]R&\u00103\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b3\u0010Y\u001a\u0005\b·\u0001\u0010[\"\u0005\b¸\u0001\u0010]R8\u00104\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b4\u0010l\u001a\u0005\b¹\u0001\u0010n\"\u0005\bº\u0001\u0010pR&\u00105\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b5\u0010»\u0001\u001a\u0005\b5\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R&\u00107\u001a\u0002068\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b7\u0010¿\u0001\u001a\u0005\bÀ\u0001\u0010X\"\u0006\bÁ\u0001\u0010Â\u0001R&\u00108\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b8\u0010Y\u001a\u0005\bÃ\u0001\u0010[\"\u0005\bÄ\u0001\u0010]R&\u00109\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b9\u0010Y\u001a\u0005\bÅ\u0001\u0010[\"\u0005\bÆ\u0001\u0010]R)\u0010;\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b;\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001R&\u0010<\u001a\u0002068\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b<\u0010¿\u0001\u001a\u0005\bÌ\u0001\u0010X\"\u0006\bÍ\u0001\u0010Â\u0001R'\u0010=\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b=\u0010»\u0001\u001a\u0006\bÎ\u0001\u0010¼\u0001\"\u0006\bÏ\u0001\u0010¾\u0001R8\u0010?\u001a\u0016\u0012\u0004\u0012\u00020>\u0018\u00010\fj\n\u0012\u0004\u0012\u00020>\u0018\u0001`\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b?\u0010l\u001a\u0005\bÐ\u0001\u0010n\"\u0005\bÑ\u0001\u0010pR)\u0010A\u001a\u0004\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bA\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R&\u0010B\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bB\u0010Y\u001a\u0005\b×\u0001\u0010[\"\u0005\bØ\u0001\u0010]R)\u0010D\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bD\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001\"\u0006\bÜ\u0001\u0010Ý\u0001R$\u0010E\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010Y\u001a\u0004\bP\u0010[\"\u0004\bS\u0010]R(\u0010Þ\u0001\u001a\u0004\u0018\u00010\u00038F@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÞ\u0001\u0010Y\u001a\u0005\bß\u0001\u0010[\"\u0005\bà\u0001\u0010]R)\u0010á\u0001\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bá\u0001\u0010»\u0001\u001a\u0006\bâ\u0001\u0010¼\u0001\"\u0006\bã\u0001\u0010¾\u0001R,\u0010ç\u0001\u001a\u0004\u0018\u00010\u00032\t\u0010ä\u0001\u001a\u0004\u0018\u00010\u00038F@BX\u0086\u000e¢\u0006\u000e\u001a\u0005\bå\u0001\u0010[\"\u0005\bæ\u0001\u0010]R*\u0010è\u0001\u001a\u0002002\u0007\u0010ä\u0001\u001a\u0002008F@BX\u0086\u000e¢\u0006\u0010\u001a\u0006\bè\u0001\u0010¼\u0001\"\u0006\bé\u0001\u0010¾\u0001R,\u0010ì\u0001\u001a\u0004\u0018\u00010\u00032\t\u0010ä\u0001\u001a\u0004\u0018\u00010\u00038F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bê\u0001\u0010[\"\u0005\bë\u0001\u0010]R\u0015\u0010î\u0001\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0007\u001a\u0005\bí\u0001\u0010[R\u0014\u0010ï\u0001\u001a\u0002008F¢\u0006\b\u001a\u0006\bï\u0001\u0010¼\u0001¨\u0006ò\u0001"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentInstrumentItem;", "Landroid/os/Parcelable;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "accountNumber", "ifsc", Constants.EVENTS_BANK_NAME, HicDZW.KEY_ACC_REF_ID, "vpaId", ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE, "combinationName", "mpinSet", "Ljava/util/ArrayList;", "Lnet/one97/paytm/upi/transaction/common/models/payment/MTCredsAllowed;", "Lkotlin/collections/ArrayList;", CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "extendedInfo", ViewHolderFactory.TYPE_TEXT_HEADER, "collapsedSubHeading", "collapsedSubHeadingColorCode", "collapsedSubHeadingType", "expandedSubHeading", "expandedSubHeadingColorCode", "expandedSubHeadingType", "subHeading2", "subHeadingType2", "errorSubHeading", "Lnet/one97/paytm/upi/transaction/common/models/payment/MTSenderDisplayInfo;", "senderDisplayInformation", "deepLink", "paymentMode", "Lnet/one97/paytm/upi/transaction/common/models/payment/BalanceData;", "balanceData", "bankLogoUrl", "apiProvidedPaymentInstrumentStatus", "errorSubHeadingColorCode", "_title", "paymentItemIdentifier", CJRConstants.PASS_ACCT_TYPE, "verifiedName", "nameSubHeader", "verifiedNameMessage", "maskedAccountNumber", "Lnet/one97/paytm/upi/transaction/common/models/InstrumentMetaDetails;", "metaDetails", PayUtility.LRN, "", PayUtility.IS_UPI_CREDIT_LINE, "pspName", "ppsSubtitle", SFMiYa.INTENT_OFFER_LIST, "isBalanceExpanded", "", "originalIndexKey", "offerStatus", "ruleCode", "Landroid/graphics/drawable/Drawable;", "bankImageDrawable", "ccAnimationShown", "ccEventTriggered", "Lnet/one97/paytm/upi/transaction/common/models/InstrumentConditions;", "instrumentConditions", "Lnet/one97/paytm/upi/transaction/common/models/payment/RefreshBankHealthData;", "refreshBankHealthUIData", "style", "Lnet/one97/paytm/upi/transaction/common/models/ItemSourceCTA;", "sourceCta", "metaDataJson", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/upi/transaction/common/models/payment/MTSenderDisplayInfo;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/upi/transaction/common/models/payment/BalanceData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/upi/transaction/common/models/InstrumentMetaDetails;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;ZILjava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;IZLjava/util/ArrayList;Lnet/one97/paytm/upi/transaction/common/models/payment/RefreshBankHealthData;Ljava/lang/String;Lnet/one97/paytm/upi/transaction/common/models/ItemSourceCTA;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "flags", "", "writeToParcels", "(Landroid/os/Parcel;I)V", "Lcom/google/gson/JsonObject;", "getMetaDataJson", "()Lcom/google/gson/JsonObject;", "jsonObject", "setMetaDataJson", "(Lcom/google/gson/JsonObject;)V", "dest", "writeToParcel", "describeContents", "()I", "Ljava/lang/String;", "getAccountNumber", "()Ljava/lang/String;", "setAccountNumber", "(Ljava/lang/String;)V", "getIfsc", "setIfsc", "getBankName", "setBankName", "getAccRefId", "setAccRefId", "getVpaId", "setVpaId", "getPaymentType", "setPaymentType", "getCombinationName", "setCombinationName", "getMpinSet", "setMpinSet", "Ljava/util/ArrayList;", "getCredsAllowed", "()Ljava/util/ArrayList;", "setCredsAllowed", "(Ljava/util/ArrayList;)V", "Ljava/util/HashMap;", "getExtendedInfo", "()Ljava/util/HashMap;", "setExtendedInfo", "(Ljava/util/HashMap;)V", "getHeading", "setHeading", "getCollapsedSubHeading", "setCollapsedSubHeading", "getCollapsedSubHeadingColorCode", "setCollapsedSubHeadingColorCode", "getCollapsedSubHeadingType", "setCollapsedSubHeadingType", "getExpandedSubHeading", "setExpandedSubHeading", "getExpandedSubHeadingColorCode", "setExpandedSubHeadingColorCode", "getExpandedSubHeadingType", "setExpandedSubHeadingType", "getSubHeading2", "setSubHeading2", "getSubHeadingType2", "setSubHeadingType2", "getErrorSubHeading", "setErrorSubHeading", "Lnet/one97/paytm/upi/transaction/common/models/payment/MTSenderDisplayInfo;", "getSenderDisplayInformation", "()Lnet/one97/paytm/upi/transaction/common/models/payment/MTSenderDisplayInfo;", "setSenderDisplayInformation", "(Lnet/one97/paytm/upi/transaction/common/models/payment/MTSenderDisplayInfo;)V", "getDeepLink", "setDeepLink", "getPaymentMode", "setPaymentMode", "Lnet/one97/paytm/upi/transaction/common/models/payment/BalanceData;", "getBalanceData", "()Lnet/one97/paytm/upi/transaction/common/models/payment/BalanceData;", "setBalanceData", "(Lnet/one97/paytm/upi/transaction/common/models/payment/BalanceData;)V", "getBankLogoUrl", "setBankLogoUrl", "getApiProvidedPaymentInstrumentStatus", "setApiProvidedPaymentInstrumentStatus", "getErrorSubHeadingColorCode", "setErrorSubHeadingColorCode", "getPaymentItemIdentifier", "setPaymentItemIdentifier", "getAccountType", "setAccountType", "getVerifiedName", "setVerifiedName", "getNameSubHeader", "setNameSubHeader", "getVerifiedNameMessage", "setVerifiedNameMessage", "getMaskedAccountNumber", "setMaskedAccountNumber", "Lnet/one97/paytm/upi/transaction/common/models/InstrumentMetaDetails;", "getMetaDetails", "()Lnet/one97/paytm/upi/transaction/common/models/InstrumentMetaDetails;", "setMetaDetails", "(Lnet/one97/paytm/upi/transaction/common/models/InstrumentMetaDetails;)V", "getLrn", "setLrn", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setUpiCreditLine", "(Ljava/lang/Boolean;)V", "getPspName", "setPspName", "getPpsSubtitle", "setPpsSubtitle", "getOffers", "setOffers", "Z", "()Z", "setBalanceExpanded", "(Z)V", "I", "getOriginalIndexKey", "setOriginalIndexKey", "(I)V", "getOfferStatus", "setOfferStatus", "getRuleCode", "setRuleCode", "Landroid/graphics/drawable/Drawable;", "getBankImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setBankImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "getCcAnimationShown", "setCcAnimationShown", "getCcEventTriggered", "setCcEventTriggered", "getInstrumentConditions", "setInstrumentConditions", "Lnet/one97/paytm/upi/transaction/common/models/payment/RefreshBankHealthData;", "getRefreshBankHealthUIData", "()Lnet/one97/paytm/upi/transaction/common/models/payment/RefreshBankHealthData;", "setRefreshBankHealthUIData", "(Lnet/one97/paytm/upi/transaction/common/models/payment/RefreshBankHealthData;)V", "getStyle", "setStyle", "Lnet/one97/paytm/upi/transaction/common/models/ItemSourceCTA;", "getSourceCta", "()Lnet/one97/paytm/upi/transaction/common/models/ItemSourceCTA;", "setSourceCta", "(Lnet/one97/paytm/upi/transaction/common/models/ItemSourceCTA;)V", "paymentInstrumentStatus", "getPaymentInstrumentStatus", "setPaymentInstrumentStatus", "loadingBalance", "getLoadingBalance", "setLoadingBalance", "value", "getBioAuthRef", "setBioAuthRef", SDKConstants.PG_BIO_AUTH_REF, "isMPinSet", "setMPinSet", "getTitle", "setTitle", "title", "getBankRefUrl", "bankRefUrl", "isBioAuthDarkPatternEligible", "Companion", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentInstrumentItem implements Parcelable, IJRDataModel {
    private String _title;
    private String accRefId;
    private String accountNumber;
    private String accountType;
    private String apiProvidedPaymentInstrumentStatus;
    private BalanceData balanceData;
    private Drawable bankImageDrawable;
    private String bankLogoUrl;
    private String bankName;
    private int ccAnimationShown;
    private boolean ccEventTriggered;
    private String collapsedSubHeading;
    private String collapsedSubHeadingColorCode;
    private String collapsedSubHeadingType;
    private String combinationName;
    private ArrayList<MTCredsAllowed> credsAllowed;
    private String deepLink;
    private String errorSubHeading;
    private String errorSubHeadingColorCode;
    private String expandedSubHeading;
    private String expandedSubHeadingColorCode;
    private String expandedSubHeadingType;
    private HashMap<String, String> extendedInfo;
    private String heading;
    private String ifsc;
    private ArrayList<InstrumentConditions> instrumentConditions;
    private boolean isBalanceExpanded;
    private Boolean isUpiCreditLine;
    private boolean loadingBalance;
    private String lrn;
    private String maskedAccountNumber;
    private String metaDataJson;
    private InstrumentMetaDetails metaDetails;
    private String mpinSet;
    private String nameSubHeader;
    private String offerStatus;
    private ArrayList<String> offers;
    private int originalIndexKey;
    private String paymentInstrumentStatus;
    private String paymentItemIdentifier;
    private String paymentMode;
    private String paymentType;
    private String ppsSubtitle;
    private String pspName;
    private RefreshBankHealthData refreshBankHealthUIData;
    private String ruleCode;
    private MTSenderDisplayInfo senderDisplayInformation;
    private ItemSourceCTA sourceCta;
    private String style;
    private String subHeading2;
    private String subHeadingType2;
    private String verifiedName;
    private String verifiedNameMessage;
    private String vpaId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<PaymentInstrumentItem> CREATOR = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PaymentInstrumentItem[] newArray(int i10) {
            return new PaymentInstrumentItem[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PaymentInstrumentItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return PaymentInstrumentItem.INSTANCE.eszJ2B0a(parcel);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final InstrumentMetaDetails dUI84(MetaDetails metaDetails) {
            if (metaDetails != null) {
                return new InstrumentMetaDetails(metaDetails.getWalletTwoFAEnabled(), metaDetails.getWalletTwoFAMinAmount(), metaDetails.isPasscodeExist(), metaDetails.getConFee(), metaDetails.getBioAuthRef(), metaDetails.getBioAuthInviteVpa(), metaDetails.getBioAuthInviteAccRefID(), metaDetails.getBankRefUrl(), metaDetails.isPostpaidUser(), metaDetails.getCircleLimit(), metaDetails.getLimitResetOn(), metaDetails.getCoolOffExpiryTime(), metaDetails.getPurposeCode(), metaDetails.getUmn(), null, null, null, null, metaDetails.getBin(), 245760, null);
            }
            return null;
        }

        public final ItemSourceCTA eLbhX59K(SourceCTA sourceCTA) {
            if (sourceCTA != null) {
                return new ItemSourceCTA(sourceCTA.getText(), sourceCTA.getStyle(), sourceCTA.getAction(), sourceCTA.getDeeplink());
            }
            return null;
        }

        public PaymentInstrumentItem eszJ2B0a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PaymentInstrumentItem(parcel);
        }

        public final MTSenderDisplayInfo ivfTYNl(InstrumentInfoDTO instrumentInfoDTO) {
            if (instrumentInfoDTO == null) {
                return null;
            }
            String heading = instrumentInfoDTO.getHeading();
            String str = heading == null ? "" : heading;
            String cta = instrumentInfoDTO.getCta();
            String str2 = cta == null ? "" : cta;
            String ctaText = instrumentInfoDTO.getCtaText();
            String str3 = ctaText == null ? "" : ctaText;
            String message = instrumentInfoDTO.getMessage();
            String str4 = message == null ? "" : message;
            String type = instrumentInfoDTO.getType();
            return new MTSenderDisplayInfo(str2, str3, "", str4, str, type == null ? "" : type, "", null, instrumentInfoDTO.getMsgId(), null, null, instrumentInfoDTO.getLogoUrl(), 1664, null);
        }

        public final PaymentInstrumentItem oZ7qYn(SourcePayment sourcePayment) {
            String str;
            SubHeaderDTO subHeader2;
            SubHeaderDTO subHeader3;
            SubHeaderDTO expandedSubHeader;
            SubHeaderDTO expandedSubHeader2;
            SubHeaderDTO expandedSubHeader3;
            SubHeaderDTO collapsedSubHeader;
            SubHeaderDTO collapsedSubHeader2;
            Intrinsics.checkNotNullParameter(sourcePayment, "sourcePayment");
            BalanceData balanceDataEszJ2B0a = W7Cnq5.eszJ2B0a(sourcePayment);
            String accRefId = sourcePayment.getAccRefId();
            String bankAccountNumber = sourcePayment.getBankAccountNumber();
            String ifscCode = sourcePayment.getIfscCode();
            String vpaId = sourcePayment.getVpaId();
            String paymentType = sourcePayment.getPaymentType();
            String mpinSet = sourcePayment.getMpinSet();
            ArrayList arrayListZDWsfFRp = zDWsfFRp(sourcePayment.getCredsAllowed());
            String paymentInstrumentStatus = sourcePayment.getPaymentInstrumentStatus();
            InstrumentDetailsDTO sourceDetailsDTO = sourcePayment.getSourceDetailsDTO();
            String heading = sourceDetailsDTO != null ? sourceDetailsDTO.getHeading() : null;
            InstrumentDetailsDTO sourceDetailsDTO2 = sourcePayment.getSourceDetailsDTO();
            String text = (sourceDetailsDTO2 == null || (collapsedSubHeader2 = sourceDetailsDTO2.getCollapsedSubHeader()) == null) ? null : collapsedSubHeader2.getText();
            InstrumentDetailsDTO sourceDetailsDTO3 = sourcePayment.getSourceDetailsDTO();
            String colorCode = (sourceDetailsDTO3 == null || (collapsedSubHeader = sourceDetailsDTO3.getCollapsedSubHeader()) == null) ? null : collapsedSubHeader.getColorCode();
            InstrumentDetailsDTO sourceDetailsDTO4 = sourcePayment.getSourceDetailsDTO();
            String text2 = (sourceDetailsDTO4 == null || (expandedSubHeader3 = sourceDetailsDTO4.getExpandedSubHeader()) == null) ? null : expandedSubHeader3.getText();
            InstrumentDetailsDTO sourceDetailsDTO5 = sourcePayment.getSourceDetailsDTO();
            String colorCode2 = (sourceDetailsDTO5 == null || (expandedSubHeader2 = sourceDetailsDTO5.getExpandedSubHeader()) == null) ? null : expandedSubHeader2.getColorCode();
            InstrumentDetailsDTO sourceDetailsDTO6 = sourcePayment.getSourceDetailsDTO();
            String subheaderType = (sourceDetailsDTO6 == null || (expandedSubHeader = sourceDetailsDTO6.getExpandedSubHeader()) == null) ? null : expandedSubHeader.getSubheaderType();
            InstrumentDetailsDTO sourceDetailsDTO7 = sourcePayment.getSourceDetailsDTO();
            String text3 = (sourceDetailsDTO7 == null || (subHeader3 = sourceDetailsDTO7.getSubHeader2()) == null) ? null : subHeader3.getText();
            InstrumentDetailsDTO sourceDetailsDTO8 = sourcePayment.getSourceDetailsDTO();
            String subheaderType2 = (sourceDetailsDTO8 == null || (subHeader2 = sourceDetailsDTO8.getSubHeader2()) == null) ? null : subHeader2.getSubheaderType();
            InstrumentDetailsDTO sourceDetailsDTO9 = sourcePayment.getSourceDetailsDTO();
            if (sourceDetailsDTO9 == null || (heading = sourceDetailsDTO9.getTitle()) == null) {
                InstrumentDetailsDTO sourceDetailsDTO10 = sourcePayment.getSourceDetailsDTO();
                if (sourceDetailsDTO10 != null) {
                    String heading2 = sourceDetailsDTO10.getHeading();
                    str = heading2;
                } else {
                    str = null;
                }
            } else {
                str = heading2;
            }
            MTSenderDisplayInfo mTSenderDisplayInfoIvfTYNl = ivfTYNl(sourcePayment.getSourceInfoMsgDTO());
            String paymentMode = sourcePayment.getPaymentMode();
            String pspName = sourcePayment.getPspName();
            ArrayList arrayListAXYSYCVY = null;
            String bankName = sourcePayment.getBankName();
            String logoUrl = sourcePayment.getLogoUrl();
            String sourcePaymentIdentifier = sourcePayment.getSourcePaymentIdentifier();
            String accountType = sourcePayment.getAccountType();
            String maskedAccountNumber = sourcePayment.getMaskedAccountNumber();
            MetaDetails sourceMetaDetails = sourcePayment.getSourceMetaDetails();
            String lrn = sourceMetaDetails != null ? sourceMetaDetails.getLrn() : null;
            InstrumentMetaDetails instrumentMetaDetailsDUI84 = dUI84(sourcePayment.getSourceMetaDetails());
            MetaDetails sourceMetaDetails2 = sourcePayment.getSourceMetaDetails();
            Boolean boolIsUpiCreditLine = sourceMetaDetails2 != null ? sourceMetaDetails2.isUpiCreditLine() : null;
            ArrayList<String> offers = sourcePayment.getOffers();
            Integer originalIndexKey = sourcePayment.getOriginalIndexKey();
            int iIntValue = originalIndexKey != null ? originalIndexKey.intValue() : -1;
            String ruleCode = sourcePayment.getRuleCode();
            List<Conditions> conditions = sourcePayment.getConditions();
            if (conditions != null) {
                arrayListAXYSYCVY = PaymentInstrumentItem.INSTANCE.aXYSYCVY(conditions);
            }
            return new PaymentInstrumentItem(bankAccountNumber, ifscCode, bankName, accRefId, vpaId, paymentType, null, mpinSet, arrayListZDWsfFRp, null, heading, text, colorCode, null, text2, colorCode2, subheaderType, text3, subheaderType2, null, mTSenderDisplayInfoIvfTYNl, null, paymentMode, balanceDataEszJ2B0a, logoUrl, paymentInstrumentStatus, null, str, sourcePaymentIdentifier, accountType, null, null, null, maskedAccountNumber, instrumentMetaDetailsDUI84, lrn, boolIsUpiCreditLine, pspName, null, offers, false, iIntValue, null, ruleCode, null, 0, false, arrayListAXYSYCVY, null, sourcePayment.getStyle(), eLbhX59K(sourcePayment.getSrcCta()), null, -1004002752, 619841, null);
        }

        public final PaymentInstrumentItem osx7Pl0E(DestinationPayment destinationPayment) {
            SubHeaderDTO subHeader2;
            SubHeaderDTO subHeader3;
            SubHeaderDTO expandedSubHeader;
            SubHeaderDTO expandedSubHeader2;
            SubHeaderDTO expandedSubHeader3;
            SubHeaderDTO collapsedSubHeader;
            SubHeaderDTO collapsedSubHeader2;
            Intrinsics.checkNotNullParameter(destinationPayment, "destinationPayment");
            String accRefId = destinationPayment.getAccRefId();
            String bankAccountNumber = destinationPayment.getBankAccountNumber();
            String ifscCode = destinationPayment.getIfscCode();
            String vpaId = destinationPayment.getVpaId();
            String paymentType = destinationPayment.getPaymentType();
            String paymentInstrumentStatus = destinationPayment.getPaymentInstrumentStatus();
            if (paymentInstrumentStatus == null) {
                paymentInstrumentStatus = "ENABLED";
            }
            String str = paymentInstrumentStatus;
            InstrumentDetailsDTO destinationDetails = destinationPayment.getDestinationDetails();
            String heading = destinationDetails != null ? destinationDetails.getHeading() : null;
            String pspName = destinationPayment.getPspName();
            InstrumentDetailsDTO destinationDetails2 = destinationPayment.getDestinationDetails();
            String text = (destinationDetails2 == null || (collapsedSubHeader2 = destinationDetails2.getCollapsedSubHeader()) == null) ? null : collapsedSubHeader2.getText();
            InstrumentDetailsDTO destinationDetails3 = destinationPayment.getDestinationDetails();
            String colorCode = (destinationDetails3 == null || (collapsedSubHeader = destinationDetails3.getCollapsedSubHeader()) == null) ? null : collapsedSubHeader.getColorCode();
            InstrumentDetailsDTO destinationDetails4 = destinationPayment.getDestinationDetails();
            String text2 = (destinationDetails4 == null || (expandedSubHeader3 = destinationDetails4.getExpandedSubHeader()) == null) ? null : expandedSubHeader3.getText();
            InstrumentDetailsDTO destinationDetails5 = destinationPayment.getDestinationDetails();
            String colorCode2 = (destinationDetails5 == null || (expandedSubHeader2 = destinationDetails5.getExpandedSubHeader()) == null) ? null : expandedSubHeader2.getColorCode();
            InstrumentDetailsDTO destinationDetails6 = destinationPayment.getDestinationDetails();
            String subheaderType = (destinationDetails6 == null || (expandedSubHeader = destinationDetails6.getExpandedSubHeader()) == null) ? null : expandedSubHeader.getSubheaderType();
            InstrumentDetailsDTO destinationDetails7 = destinationPayment.getDestinationDetails();
            String text3 = (destinationDetails7 == null || (subHeader3 = destinationDetails7.getSubHeader2()) == null) ? null : subHeader3.getText();
            InstrumentDetailsDTO destinationDetails8 = destinationPayment.getDestinationDetails();
            String subheaderType2 = (destinationDetails8 == null || (subHeader2 = destinationDetails8.getSubHeader2()) == null) ? null : subHeader2.getSubheaderType();
            InstrumentDetailsDTO destinationDetails9 = destinationPayment.getDestinationDetails();
            return new PaymentInstrumentItem(bankAccountNumber, ifscCode, destinationPayment.getBankName(), accRefId, vpaId, paymentType, null, null, null, null, heading, text, colorCode, null, text2, colorCode2, subheaderType, text3, subheaderType2, null, ivfTYNl(destinationPayment.getDestinationInfoMsg()), null, null, null, destinationPayment.getLogoUrl(), str, null, destinationDetails9 != null ? destinationDetails9.getTitle() : null, destinationPayment.getDestinationPaymentIdentifier(), null, destinationPayment.getVerifiedName(), destinationPayment.getNameSubHeader(), destinationPayment.getVerifiedNameMessage(), null, dUI84(destinationPayment.getDestinationMetaDetails()), null, null, pspName, destinationPayment.getPpsSubtitle(), null, false, 0, null, null, null, 0, false, null, null, null, null, null, 619193280, 1048474, null);
        }

        public void rjljd6i(PaymentInstrumentItem paymentInstrumentItem, Parcel parcel, int i10) {
            Intrinsics.checkNotNullParameter(paymentInstrumentItem, "<this>");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            paymentInstrumentItem.writeToParcels(parcel, i10);
        }

        public final ArrayList zDWsfFRp(ArrayList arrayList) {
            ArrayList arrayList2 = new ArrayList();
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Object next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    CredsAllowed credsAllowed = (CredsAllowed) next;
                    String credsAllowedType = credsAllowed.getCredsAllowedType();
                    arrayList2.add(new MTCredsAllowed(credsAllowed.getCredsAllowedDLength(), credsAllowed.getCredsAllowedDType(), credsAllowed.getCredsAllowedSubType(), credsAllowedType, credsAllowed.getDLength()));
                }
            }
            return arrayList2;
        }

        public Companion() {
        }

        public final ArrayList aXYSYCVY(List list) {
            SubHeaderDTO expandedSubHeader;
            SubHeaderDTO expandedSubHeader2;
            ArrayList arrayList = new ArrayList();
            try {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Conditions conditions = (Conditions) it2.next();
                    String vpaId = conditions.getMeta().getVpaId();
                    String pspName = conditions.getMeta().getPspName();
                    String accRefId = conditions.getMeta().getAccRefId();
                    String paymentInstrumentStatus = conditions.getMeta().getPaymentInstrumentStatus();
                    InstrumentDetailsDTO sourceDetails = conditions.getMeta().getSourceDetails();
                    String subheaderType = null;
                    String text = (sourceDetails == null || (expandedSubHeader2 = sourceDetails.getExpandedSubHeader()) == null) ? null : expandedSubHeader2.getText();
                    InstrumentDetailsDTO sourceDetails2 = conditions.getMeta().getSourceDetails();
                    if (sourceDetails2 != null && (expandedSubHeader = sourceDetails2.getExpandedSubHeader()) != null) {
                        subheaderType = expandedSubHeader.getSubheaderType();
                    }
                    arrayList.add(new InstrumentConditions(conditions.getField(), conditions.getValue(), conditions.getOp(), new InstrumentConditionsMeta(vpaId, pspName, accRefId, paymentInstrumentStatus, text, subheaderType, false, conditions.getMeta().getBioAuthRef(), conditions.getMeta().getUpiBioAuthMax(), 64, null)));
                }
            } catch (Exception e10) {
                QChIE25g.zDWsfFRp().ivfTYNl().sMxPLer(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext(), "Combination response parsing failed for InstrumentCondition " + CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null) + "}", "EAS", fhlIYZ.SktWUXTXg);
                ZKBAd.zDWsfFRp(e10);
            }
            return arrayList;
        }
    }

    public PaymentInstrumentItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null, null, null, 0, false, null, null, null, null, null, -1, 1048575, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getAccountNumber() {
        return this.accountNumber;
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getApiProvidedPaymentInstrumentStatus() {
        return this.apiProvidedPaymentInstrumentStatus;
    }

    public final BalanceData getBalanceData() {
        return this.balanceData;
    }

    public final Drawable getBankImageDrawable() {
        return this.bankImageDrawable;
    }

    public final String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getBankRefUrl() {
        String strEszJ2B0a;
        JsonObject metaDataJson = getMetaDataJson();
        if (metaDataJson != null && (strEszJ2B0a = MY3jR.eszJ2B0a(metaDataJson, NUIvmoc.eszJ2B0a.rJCQt16(), null)) != null) {
            return strEszJ2B0a;
        }
        InstrumentMetaDetails instrumentMetaDetails = this.metaDetails;
        if (instrumentMetaDetails != null) {
            return instrumentMetaDetails.getBankRefUrl();
        }
        return null;
    }

    public final String getBioAuthRef() {
        String strEszJ2B0a;
        JsonObject metaDataJson = getMetaDataJson();
        if (metaDataJson != null && (strEszJ2B0a = MY3jR.eszJ2B0a(metaDataJson, NUIvmoc.eszJ2B0a.uYRSwDm(), null)) != null) {
            return strEszJ2B0a;
        }
        InstrumentMetaDetails instrumentMetaDetails = this.metaDetails;
        if (instrumentMetaDetails != null) {
            return instrumentMetaDetails.getBioAuthRef();
        }
        return null;
    }

    public final int getCcAnimationShown() {
        return this.ccAnimationShown;
    }

    public final boolean getCcEventTriggered() {
        return this.ccEventTriggered;
    }

    public final String getCollapsedSubHeading() {
        return this.collapsedSubHeading;
    }

    public final String getCollapsedSubHeadingColorCode() {
        return this.collapsedSubHeadingColorCode;
    }

    public final String getCollapsedSubHeadingType() {
        return this.collapsedSubHeadingType;
    }

    public final String getCombinationName() {
        return this.combinationName;
    }

    public final ArrayList<MTCredsAllowed> getCredsAllowed() {
        return this.credsAllowed;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getErrorSubHeading() {
        return this.errorSubHeading;
    }

    public final String getErrorSubHeadingColorCode() {
        return this.errorSubHeadingColorCode;
    }

    public final String getExpandedSubHeading() {
        return this.expandedSubHeading;
    }

    public final String getExpandedSubHeadingColorCode() {
        return this.expandedSubHeadingColorCode;
    }

    public final String getExpandedSubHeadingType() {
        return this.expandedSubHeadingType;
    }

    public final HashMap<String, String> getExtendedInfo() {
        return this.extendedInfo;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final ArrayList<InstrumentConditions> getInstrumentConditions() {
        return this.instrumentConditions;
    }

    public final boolean getLoadingBalance() {
        return this.loadingBalance;
    }

    public final String getLrn() {
        return this.lrn;
    }

    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public final String getMetaDataJson() {
        return this.metaDataJson;
    }

    public final InstrumentMetaDetails getMetaDetails() {
        return this.metaDetails;
    }

    public final String getMpinSet() {
        return this.mpinSet;
    }

    public final String getNameSubHeader() {
        return this.nameSubHeader;
    }

    public final String getOfferStatus() {
        return this.offerStatus;
    }

    public final ArrayList<String> getOffers() {
        return this.offers;
    }

    public final int getOriginalIndexKey() {
        return this.originalIndexKey;
    }

    public final String getPaymentInstrumentStatus() {
        return StringsKt.equals(this.apiProvidedPaymentInstrumentStatus, "ENABLED", true) ? this.paymentInstrumentStatus : this.apiProvidedPaymentInstrumentStatus;
    }

    public final String getPaymentItemIdentifier() {
        return this.paymentItemIdentifier;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final String getPaymentType() {
        return this.paymentType;
    }

    public final String getPpsSubtitle() {
        return this.ppsSubtitle;
    }

    public final String getPspName() {
        return this.pspName;
    }

    public final RefreshBankHealthData getRefreshBankHealthUIData() {
        return this.refreshBankHealthUIData;
    }

    public final String getRuleCode() {
        return this.ruleCode;
    }

    public final MTSenderDisplayInfo getSenderDisplayInformation() {
        return this.senderDisplayInformation;
    }

    public final ItemSourceCTA getSourceCta() {
        return this.sourceCta;
    }

    public final String getStyle() {
        return this.style;
    }

    public final String getSubHeading2() {
        return this.subHeading2;
    }

    public final String getSubHeadingType2() {
        return this.subHeadingType2;
    }

    public final String getTitle() {
        String str = this._title;
        return (str == null || StringsKt.isBlank(str)) ? this.heading : this._title;
    }

    public final String getVerifiedName() {
        return this.verifiedName;
    }

    public final String getVerifiedNameMessage() {
        return this.verifiedNameMessage;
    }

    public final String getVpaId() {
        return this.vpaId;
    }

    /* JADX INFO: renamed from: isBalanceExpanded, reason: from getter */
    public final boolean getIsBalanceExpanded() {
        return this.isBalanceExpanded;
    }

    public final boolean isBioAuthDarkPatternEligible() {
        String bioAuthInviteVpa;
        String strEszJ2B0a;
        JsonObject metaDataJson = getMetaDataJson();
        String bioAuthInviteAccRefID = null;
        if (metaDataJson == null || (bioAuthInviteVpa = MY3jR.eszJ2B0a(metaDataJson, NUIvmoc.eszJ2B0a.rtsRj(), null)) == null) {
            InstrumentMetaDetails instrumentMetaDetails = this.metaDetails;
            bioAuthInviteVpa = instrumentMetaDetails != null ? instrumentMetaDetails.getBioAuthInviteVpa() : null;
        }
        JsonObject metaDataJson2 = getMetaDataJson();
        if (metaDataJson2 == null || (strEszJ2B0a = MY3jR.eszJ2B0a(metaDataJson2, NUIvmoc.eszJ2B0a.jAM6dcNA(), null)) == null) {
            InstrumentMetaDetails instrumentMetaDetails2 = this.metaDetails;
            if (instrumentMetaDetails2 != null) {
                bioAuthInviteAccRefID = instrumentMetaDetails2.getBioAuthInviteAccRefID();
            }
        } else {
            bioAuthInviteAccRefID = strEszJ2B0a;
        }
        return (bioAuthInviteVpa == null || StringsKt.isBlank(bioAuthInviteVpa) || bioAuthInviteAccRefID == null || StringsKt.isBlank(bioAuthInviteAccRefID)) ? false : true;
    }

    public final boolean isMPinSet() {
        return Intrinsics.areEqual(this.mpinSet, "Y");
    }

    /* JADX INFO: renamed from: isUpiCreditLine, reason: from getter */
    public final Boolean getIsUpiCreditLine() {
        return this.isUpiCreditLine;
    }

    public final void setAccRefId(String str) {
        this.accRefId = str;
    }

    public final void setAccountNumber(String str) {
        this.accountNumber = str;
    }

    public final void setAccountType(String str) {
        this.accountType = str;
    }

    public final void setApiProvidedPaymentInstrumentStatus(String str) {
        this.apiProvidedPaymentInstrumentStatus = str;
    }

    public final void setBalanceData(BalanceData balanceData) {
        this.balanceData = balanceData;
    }

    public final void setBalanceExpanded(boolean z10) {
        this.isBalanceExpanded = z10;
    }

    public final void setBankImageDrawable(Drawable drawable) {
        this.bankImageDrawable = drawable;
    }

    public final void setBankLogoUrl(String str) {
        this.bankLogoUrl = str;
    }

    public final void setBankName(String str) {
        this.bankName = str;
    }

    public final void setCcAnimationShown(int i10) {
        this.ccAnimationShown = i10;
    }

    public final void setCcEventTriggered(boolean z10) {
        this.ccEventTriggered = z10;
    }

    public final void setCollapsedSubHeading(String str) {
        this.collapsedSubHeading = str;
    }

    public final void setCollapsedSubHeadingColorCode(String str) {
        this.collapsedSubHeadingColorCode = str;
    }

    public final void setCollapsedSubHeadingType(String str) {
        this.collapsedSubHeadingType = str;
    }

    public final void setCombinationName(String str) {
        this.combinationName = str;
    }

    public final void setCredsAllowed(ArrayList<MTCredsAllowed> arrayList) {
        this.credsAllowed = arrayList;
    }

    public final void setDeepLink(String str) {
        this.deepLink = str;
    }

    public final void setErrorSubHeading(String str) {
        this.errorSubHeading = str;
    }

    public final void setErrorSubHeadingColorCode(String str) {
        this.errorSubHeadingColorCode = str;
    }

    public final void setExpandedSubHeading(String str) {
        this.expandedSubHeading = str;
    }

    public final void setExpandedSubHeadingColorCode(String str) {
        this.expandedSubHeadingColorCode = str;
    }

    public final void setExpandedSubHeadingType(String str) {
        this.expandedSubHeadingType = str;
    }

    public final void setExtendedInfo(HashMap<String, String> map) {
        this.extendedInfo = map;
    }

    public final void setHeading(String str) {
        this.heading = str;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setInstrumentConditions(ArrayList<InstrumentConditions> arrayList) {
        this.instrumentConditions = arrayList;
    }

    public final void setLoadingBalance(boolean z10) {
        this.loadingBalance = z10;
    }

    public final void setLrn(String str) {
        this.lrn = str;
    }

    public final void setMaskedAccountNumber(String str) {
        this.maskedAccountNumber = str;
    }

    public final void setMetaDataJson(String str) {
        this.metaDataJson = str;
    }

    public final void setMetaDetails(InstrumentMetaDetails instrumentMetaDetails) {
        this.metaDetails = instrumentMetaDetails;
    }

    public final void setMpinSet(String str) {
        this.mpinSet = str;
    }

    public final void setNameSubHeader(String str) {
        this.nameSubHeader = str;
    }

    public final void setOfferStatus(String str) {
        this.offerStatus = str;
    }

    public final void setOffers(ArrayList<String> arrayList) {
        this.offers = arrayList;
    }

    public final void setOriginalIndexKey(int i10) {
        this.originalIndexKey = i10;
    }

    public final void setPaymentInstrumentStatus(String str) {
        this.paymentInstrumentStatus = str;
    }

    public final void setPaymentItemIdentifier(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paymentItemIdentifier = str;
    }

    public final void setPaymentMode(String str) {
        this.paymentMode = str;
    }

    public final void setPaymentType(String str) {
        this.paymentType = str;
    }

    public final void setPpsSubtitle(String str) {
        this.ppsSubtitle = str;
    }

    public final void setPspName(String str) {
        this.pspName = str;
    }

    public final void setRefreshBankHealthUIData(RefreshBankHealthData refreshBankHealthData) {
        this.refreshBankHealthUIData = refreshBankHealthData;
    }

    public final void setRuleCode(String str) {
        this.ruleCode = str;
    }

    public final void setSenderDisplayInformation(MTSenderDisplayInfo mTSenderDisplayInfo) {
        this.senderDisplayInformation = mTSenderDisplayInfo;
    }

    public final void setSourceCta(ItemSourceCTA itemSourceCTA) {
        this.sourceCta = itemSourceCTA;
    }

    public final void setStyle(String str) {
        this.style = str;
    }

    public final void setSubHeading2(String str) {
        this.subHeading2 = str;
    }

    public final void setSubHeadingType2(String str) {
        this.subHeadingType2 = str;
    }

    public final void setTitle(String str) {
        this._title = str;
    }

    public final void setUpiCreditLine(Boolean bool) {
        this.isUpiCreditLine = bool;
    }

    public final void setVerifiedName(String str) {
        this.verifiedName = str;
    }

    public final void setVerifiedNameMessage(String str) {
        this.verifiedNameMessage = str;
    }

    public final void setVpaId(String str) {
        this.vpaId = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        INSTANCE.rjljd6i(this, dest, flags);
    }

    public final void writeToParcels(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.accountNumber);
        parcel.writeString(this.ifsc);
        parcel.writeString(this.bankName);
        parcel.writeString(this.accRefId);
        parcel.writeString(this.vpaId);
        parcel.writeString(this.paymentType);
        parcel.writeString(this.combinationName);
        parcel.writeString(this.mpinSet);
        parcel.writeSerializable(this.credsAllowed);
        parcel.writeString(this.heading);
        parcel.writeString(this.collapsedSubHeading);
        parcel.writeString(this.collapsedSubHeadingColorCode);
        parcel.writeString(this.expandedSubHeading);
        parcel.writeString(this.expandedSubHeadingColorCode);
        parcel.writeString(this.subHeading2);
        parcel.writeString(this.subHeadingType2);
        parcel.writeParcelable(this.senderDisplayInformation, flags);
        parcel.writeString(this.deepLink);
        parcel.writeString(this.paymentMode);
        parcel.writeParcelable(this.balanceData, flags);
        parcel.writeString(this.bankLogoUrl);
        parcel.writeString(this.apiProvidedPaymentInstrumentStatus);
        parcel.writeString(this._title);
        parcel.writeString(this.paymentItemIdentifier);
        parcel.writeString(this.accountType);
        parcel.writeString(this.verifiedName);
        parcel.writeString(this.nameSubHeader);
        parcel.writeString(this.verifiedNameMessage);
        parcel.writeString(this.maskedAccountNumber);
        parcel.writeString(this.lrn);
        parcel.writeParcelable(this.metaDetails, flags);
        parcel.writeString(getPaymentInstrumentStatus());
        parcel.writeValue(this.isUpiCreditLine);
        parcel.writeString(this.pspName);
        parcel.writeString(this.ppsSubtitle);
        parcel.writeSerializable(this.offers);
        parcel.writeValue(Boolean.valueOf(this.isBalanceExpanded));
        parcel.writeInt(this.originalIndexKey);
        parcel.writeString(this.offerStatus);
        parcel.writeString(this.ruleCode);
        ArrayList<InstrumentConditions> arrayList = this.instrumentConditions;
        parcel.writeParcelableArray(arrayList != null ? (InstrumentConditions[]) arrayList.toArray(new InstrumentConditions[0]) : null, flags);
        parcel.writeString(this.expandedSubHeadingType);
        parcel.writeParcelable(this.refreshBankHealthUIData, flags);
        parcel.writeString(this.style);
        parcel.writeParcelable(this.sourceCta, flags);
        parcel.writeString(this.metaDataJson);
    }

    public PaymentInstrumentItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ArrayList<MTCredsAllowed> arrayList, HashMap<String, String> map, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, MTSenderDisplayInfo mTSenderDisplayInfo, String str19, String str20, BalanceData balanceData, String str21, String str22, String str23, String str24, String paymentItemIdentifier, String str25, String str26, String str27, String str28, String str29, InstrumentMetaDetails instrumentMetaDetails, String str30, Boolean bool, String str31, String str32, ArrayList<String> arrayList2, boolean z10, int i10, String str33, String str34, Drawable drawable, int i11, boolean z11, ArrayList<InstrumentConditions> arrayList3, RefreshBankHealthData refreshBankHealthData, String str35, ItemSourceCTA itemSourceCTA, String str36) {
        Intrinsics.checkNotNullParameter(paymentItemIdentifier, "paymentItemIdentifier");
        this.accountNumber = str;
        this.ifsc = str2;
        this.bankName = str3;
        this.accRefId = str4;
        this.vpaId = str5;
        this.paymentType = str6;
        this.combinationName = str7;
        this.mpinSet = str8;
        this.credsAllowed = arrayList;
        this.extendedInfo = map;
        this.heading = str9;
        this.collapsedSubHeading = str10;
        this.collapsedSubHeadingColorCode = str11;
        this.collapsedSubHeadingType = str12;
        this.expandedSubHeading = str13;
        this.expandedSubHeadingColorCode = str14;
        this.expandedSubHeadingType = str15;
        this.subHeading2 = str16;
        this.subHeadingType2 = str17;
        this.errorSubHeading = str18;
        this.senderDisplayInformation = mTSenderDisplayInfo;
        this.deepLink = str19;
        this.paymentMode = str20;
        this.balanceData = balanceData;
        this.bankLogoUrl = str21;
        this.apiProvidedPaymentInstrumentStatus = str22;
        this.errorSubHeadingColorCode = str23;
        this._title = str24;
        this.paymentItemIdentifier = paymentItemIdentifier;
        this.accountType = str25;
        this.verifiedName = str26;
        this.nameSubHeader = str27;
        this.verifiedNameMessage = str28;
        this.maskedAccountNumber = str29;
        this.metaDetails = instrumentMetaDetails;
        this.lrn = str30;
        this.isUpiCreditLine = bool;
        this.pspName = str31;
        this.ppsSubtitle = str32;
        this.offers = arrayList2;
        this.isBalanceExpanded = z10;
        this.originalIndexKey = i10;
        this.offerStatus = str33;
        this.ruleCode = str34;
        this.bankImageDrawable = drawable;
        this.ccAnimationShown = i11;
        this.ccEventTriggered = z11;
        this.instrumentConditions = arrayList3;
        this.refreshBankHealthUIData = refreshBankHealthData;
        this.style = str35;
        this.sourceCta = itemSourceCTA;
        this.metaDataJson = str36;
        this.paymentInstrumentStatus = "ENABLED";
    }

    public final JsonObject getMetaDataJson() {
        String str;
        String str2 = this.metaDataJson;
        if (str2 != null && str2.length() != 0 && (str = this.metaDataJson) != null) {
            try {
                return (JsonObject) new GsonBuilder().setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE).create().fromJson(str, JsonObject.class);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
        return null;
    }

    public final void setMetaDataJson(JsonObject jsonObject) {
        String json;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        try {
            json = new GsonBuilder().setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE).create().toJson((JsonElement) jsonObject);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            json = null;
        }
        this.metaDataJson = json;
    }

    private final void setBioAuthRef(String str) {
    }

    private final void setMPinSet(boolean z10) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PaymentInstrumentItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ArrayList arrayList, HashMap map, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, MTSenderDisplayInfo mTSenderDisplayInfo, String str19, String str20, BalanceData balanceData, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, InstrumentMetaDetails instrumentMetaDetails, String str31, Boolean bool, String str32, String str33, ArrayList arrayList2, boolean z10, int i10, String str34, String str35, Drawable drawable, int i11, boolean z11, ArrayList arrayList3, RefreshBankHealthData refreshBankHealthData, String str36, ItemSourceCTA itemSourceCTA, String str37, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        String str38 = (i12 & 1) != 0 ? null : str;
        this(str38, (i12 & 2) != 0 ? null : str2, (i12 & 4) != 0 ? null : str3, (i12 & 8) != 0 ? null : str4, (i12 & 16) != 0 ? null : str5, (i12 & 32) != 0 ? null : str6, (i12 & 64) != 0 ? null : str7, (i12 & 128) != 0 ? null : str8, (i12 & 256) != 0 ? null : arrayList, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : map, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str9, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str10, (i12 & 4096) != 0 ? null : str11, (i12 & 8192) != 0 ? null : str12, (i12 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str13, (i12 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str14, (i12 & 65536) != 0 ? null : str15, (i12 & 131072) != 0 ? null : str16, (i12 & 262144) != 0 ? null : str17, (i12 & 524288) != 0 ? null : str18, (i12 & 1048576) != 0 ? null : mTSenderDisplayInfo, (i12 & 2097152) != 0 ? null : str19, (i12 & 4194304) != 0 ? null : str20, (i12 & 8388608) != 0 ? null : balanceData, (i12 & 16777216) != 0 ? null : str21, (i12 & 33554432) != 0 ? "ENABLED" : str22, (i12 & 67108864) != 0 ? null : str23, (i12 & 134217728) != 0 ? null : str24, (i12 & 268435456) != 0 ? "" : str25, (i12 & 536870912) != 0 ? null : str26, (i12 & 1073741824) != 0 ? null : str27, (i12 & Integer.MIN_VALUE) != 0 ? null : str28, (i13 & 1) != 0 ? null : str29, (i13 & 2) != 0 ? null : str30, (i13 & 4) != 0 ? null : instrumentMetaDetails, (i13 & 8) != 0 ? null : str31, (i13 & 16) != 0 ? null : bool, (i13 & 32) != 0 ? null : str32, (i13 & 64) != 0 ? null : str33, (i13 & 128) != 0 ? null : arrayList2, (i13 & 256) != 0 ? false : z10, (i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? -1 : i10, (i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str34, (i13 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str35, (i13 & 4096) != 0 ? null : drawable, (i13 & 8192) != 0 ? 0 : i11, (i13 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) == 0 ? z11 : false, (i13 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : arrayList3, (i13 & 65536) != 0 ? null : refreshBankHealthData, (i13 & 131072) != 0 ? null : str36, (i13 & 262144) != 0 ? null : itemSourceCTA, (i13 & 524288) != 0 ? null : str37);
    }

    public PaymentInstrumentItem(Parcel parcel) {
        ArrayList<InstrumentConditions> arrayList;
        String string;
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null, null, null, 0, false, null, null, null, null, null, -1, 1048575, null);
        this.accountNumber = parcel != null ? parcel.readString() : null;
        this.ifsc = parcel != null ? parcel.readString() : null;
        this.bankName = parcel != null ? parcel.readString() : null;
        this.accRefId = parcel != null ? parcel.readString() : null;
        this.vpaId = parcel != null ? parcel.readString() : null;
        this.paymentType = parcel != null ? parcel.readString() : null;
        this.combinationName = parcel != null ? parcel.readString() : null;
        this.mpinSet = parcel != null ? parcel.readString() : null;
        Serializable serializable = parcel != null ? parcel.readSerializable() : null;
        this.credsAllowed = serializable instanceof ArrayList ? (ArrayList) serializable : null;
        this.heading = parcel != null ? parcel.readString() : null;
        this.collapsedSubHeading = parcel != null ? parcel.readString() : null;
        this.collapsedSubHeadingColorCode = parcel != null ? parcel.readString() : null;
        this.expandedSubHeading = parcel != null ? parcel.readString() : null;
        this.expandedSubHeadingColorCode = parcel != null ? parcel.readString() : null;
        this.subHeading2 = parcel != null ? parcel.readString() : null;
        this.subHeadingType2 = parcel != null ? parcel.readString() : null;
        this.senderDisplayInformation = parcel != null ? (MTSenderDisplayInfo) parcel.readParcelable(MTSenderDisplayInfo.class.getClassLoader()) : null;
        this.deepLink = parcel != null ? parcel.readString() : null;
        this.paymentMode = parcel != null ? parcel.readString() : null;
        this.balanceData = parcel != null ? (BalanceData) parcel.readParcelable(BalanceData.class.getClassLoader()) : null;
        this.bankLogoUrl = parcel != null ? parcel.readString() : null;
        this.apiProvidedPaymentInstrumentStatus = parcel != null ? parcel.readString() : null;
        this._title = parcel != null ? parcel.readString() : null;
        this.paymentItemIdentifier = (parcel == null || (string = parcel.readString()) == null) ? "" : string;
        this.accountType = parcel != null ? parcel.readString() : null;
        this.verifiedName = parcel != null ? parcel.readString() : null;
        this.nameSubHeader = parcel != null ? parcel.readString() : null;
        this.verifiedNameMessage = parcel != null ? parcel.readString() : null;
        this.maskedAccountNumber = parcel != null ? parcel.readString() : null;
        this.lrn = parcel != null ? parcel.readString() : null;
        this.metaDetails = parcel != null ? (InstrumentMetaDetails) parcel.readParcelable(InstrumentMetaDetails.class.getClassLoader()) : null;
        this.paymentInstrumentStatus = parcel != null ? parcel.readString() : null;
        Class cls = Boolean.TYPE;
        Object value = parcel != null ? parcel.readValue(cls.getClassLoader()) : null;
        Boolean bool = value instanceof Boolean ? (Boolean) value : null;
        this.isUpiCreditLine = bool == null ? Boolean.FALSE : bool;
        this.pspName = parcel != null ? parcel.readString() : null;
        this.ppsSubtitle = parcel != null ? parcel.readString() : null;
        Serializable serializable2 = parcel != null ? parcel.readSerializable() : null;
        this.offers = serializable2 instanceof ArrayList ? (ArrayList) serializable2 : null;
        Object value2 = parcel != null ? parcel.readValue(cls.getClassLoader()) : null;
        Boolean bool2 = value2 instanceof Boolean ? (Boolean) value2 : null;
        this.isBalanceExpanded = bool2 != null ? bool2.booleanValue() : false;
        this.originalIndexKey = parcel != null ? parcel.readInt() : -1;
        this.offerStatus = parcel != null ? parcel.readString() : null;
        this.ruleCode = parcel != null ? parcel.readString() : null;
        Parcelable[] parcelableArray = parcel != null ? parcel.readParcelableArray(InstrumentConditions.class.getClassLoader()) : null;
        if (parcelableArray != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Parcelable parcelable : parcelableArray) {
                if (parcelable instanceof InstrumentConditions) {
                    arrayList2.add(parcelable);
                }
            }
            arrayList = new ArrayList<>(arrayList2);
        } else {
            arrayList = null;
        }
        this.instrumentConditions = arrayList;
        this.expandedSubHeadingType = parcel != null ? parcel.readString() : null;
        this.refreshBankHealthUIData = parcel != null ? (RefreshBankHealthData) parcel.readParcelable(RefreshBankHealthData.class.getClassLoader()) : null;
        this.style = parcel != null ? parcel.readString() : null;
        this.sourceCta = parcel != null ? (ItemSourceCTA) parcel.readParcelable(ItemSourceCTA.class.getClassLoader()) : null;
        this.metaDataJson = parcel != null ? parcel.readString() : null;
    }
}
