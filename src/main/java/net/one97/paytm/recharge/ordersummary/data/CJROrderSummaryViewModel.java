package net.one97.paytm.recharge.ordersummary.data;

import Jk.lHPv.dmEsJK;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJRFullFillmentObject;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryPayment;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderSummarySubscription;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJRRefund;
import net.one97.paytm.common.entity.shopping.CJRTransactionDetails;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.ItX6BnZf;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.model.CJRContributionData;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.model.CJRPersonalInsurance;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionCheckModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONObject;
import p298jm.Bv3FS;
import p298jm.HicDZW;
import p298jm.JQAVH;
import p298jm.LNd998w;
import p360lm.W7Cnq5;
import p451om.N1vNRFSd;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ð\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B)\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0017¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u00172\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\u00172\u0006\u0010*\u001a\u00020'¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u0004\u0018\u00010#¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0006¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0006¢\u0006\u0004\b1\u00100J\r\u00102\u001a\u00020\u0006¢\u0006\u0004\b2\u00100J\r\u00103\u001a\u00020\u0006¢\u0006\u0004\b3\u00100J\r\u00104\u001a\u00020\u0006¢\u0006\u0004\b4\u00100J\u0013\u00106\u001a\b\u0012\u0004\u0012\u00020\u000f05¢\u0006\u0004\b6\u00107J\u0013\u00108\u001a\b\u0012\u0004\u0012\u00020\u000f05¢\u0006\u0004\b8\u00107J\u0013\u00109\u001a\b\u0012\u0004\u0012\u00020\u000f05¢\u0006\u0004\b9\u00107J\u0013\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000f05¢\u0006\u0004\b:\u00107J\u0013\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000f05¢\u0006\u0004\b;\u00107J\u0013\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000f05¢\u0006\u0004\b<\u00107J\u000f\u0010=\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b=\u0010>J\u0013\u0010@\u001a\b\u0012\u0004\u0012\u00020?05¢\u0006\u0004\b@\u00107J\u0015\u0010A\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\bA\u0010BJ'\u0010H\u001a\u00020\u00172\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020C2\b\u0010G\u001a\u0004\u0018\u00010F¢\u0006\u0004\bH\u0010IJ'\u0010O\u001a\u00020\u00062\u0006\u0010K\u001a\u00020J2\u0006\u0010M\u001a\u00020L2\b\b\u0002\u0010N\u001a\u00020\u0006¢\u0006\u0004\bO\u0010PJ\r\u0010Q\u001a\u00020'¢\u0006\u0004\bQ\u0010)J\u001f\u0010U\u001a\u0004\u0018\u00010C2\u0006\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020\u000f¢\u0006\u0004\bU\u0010VJ/\u0010Z\u001a\u00020C2\u0006\u0010T\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020\u00062\u0006\u0010X\u001a\u00020\u00062\b\b\u0002\u0010Y\u001a\u00020\u0006¢\u0006\u0004\bZ\u0010[J\u0015\u0010]\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020\u000f¢\u0006\u0004\b]\u0010\u0012J\u001f\u0010`\u001a\u0014\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020_0^¢\u0006\u0004\b`\u0010aJ\u0018\u0010c\u001a\u00020\u00172\u0006\u0010b\u001a\u00020\u0000H\u0096\u0001¢\u0006\u0004\bc\u0010dJ\u0018\u0010e\u001a\u00020\u00172\u0006\u0010$\u001a\u00020#H\u0096\u0001¢\u0006\u0004\be\u0010&J\u0018\u0010f\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0004\bf\u0010gJ \u0010j\u001a\n\u0018\u00010hj\u0004\u0018\u0001`i2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0004\bj\u0010kJ\u0018\u0010l\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0004\bl\u0010gJ\u0018\u0010m\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0004\bm\u0010gJ\u0018\u0010n\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0004\bn\u0010gJ\u0018\u0010o\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0004\bo\u0010gJ\u0018\u0010p\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0004\bp\u0010gJ\u0018\u0010r\u001a\u00020\u00062\u0006\u0010q\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\br\u0010\u0012J \u0010t\u001a\u00020\u00062\u0006\u0010S\u001a\u00020R2\u0006\u0010s\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\bt\u0010uJ \u0010v\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\u0006\u0010s\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\bv\u0010VJ \u0010w\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\u0006\u0010s\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\bw\u0010VJ\u0010\u0010x\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\bx\u00100J\u0018\u0010y\u001a\u00020C2\u0006\u0010s\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\by\u0010zJ\"\u0010~\u001a\u00020}2\u0006\u0010S\u001a\u00020R2\b\u0010|\u001a\u0004\u0018\u00010{H\u0096\u0001¢\u0006\u0004\b~\u0010\u007fJ$\u0010\u0080\u0001\u001a\u00020}2\u0006\u0010S\u001a\u00020R2\b\u0010|\u001a\u0004\u0018\u00010{H\u0096\u0001¢\u0006\u0005\b\u0080\u0001\u0010\u007fJ1\u0010\u0083\u0001\u001a\u00020C2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010C2\u0007\u0010\u0082\u0001\u001a\u00020C2\b\u0010S\u001a\u0004\u0018\u00010RH\u0096\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0013\u0010\u0085\u0001\u001a\u00020CH\u0096\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0013\u0010\u0087\u0001\u001a\u00020CH\u0096\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0086\u0001J\u001b\u0010\u0089\u0001\u001a\u00020\u00062\u0007\u0010\u0088\u0001\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0005\b\u0089\u0001\u0010\u0012J\u001b\u0010\u008a\u0001\u001a\u00020\u00062\u0007\u0010\u0088\u0001\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0005\b\u008a\u0001\u0010\u0012J\u001a\u0010\u008b\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b\u008b\u0001\u0010gJ\u001a\u0010\u008c\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b\u008c\u0001\u0010gJ\u001d\u0010\u008d\u0001\u001a\u00020C2\b\u0010|\u001a\u0004\u0018\u00010{H\u0096\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J&\u0010\u0090\u0001\u001a\u00020\u00062\t\u0010\u0014\u001a\u0005\u0018\u00010\u008f\u00012\u0006\u0010s\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001a\u0010\u0092\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b\u0092\u0001\u0010gJ\u0013\u0010\u0093\u0001\u001a\u00020CH\u0096\u0001¢\u0006\u0006\b\u0093\u0001\u0010\u0086\u0001J\u0013\u0010\u0094\u0001\u001a\u00020CH\u0096\u0001¢\u0006\u0006\b\u0094\u0001\u0010\u0086\u0001J\u001a\u0010\u0095\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b\u0095\u0001\u0010gJ\u001d\u0010\u0096\u0001\u001a\u00020C2\b\u0010|\u001a\u0004\u0018\u00010{H\u0096\u0001¢\u0006\u0006\b\u0096\u0001\u0010\u008e\u0001J\u001a\u0010\u0097\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b\u0097\u0001\u0010gJ\u001a\u0010\u0098\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b\u0098\u0001\u0010gJ\u001b\u0010\u0099\u0001\u001a\u00020}2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J!\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020C052\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J!\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020C052\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0006\b\u009d\u0001\u0010\u009c\u0001J\"\u0010\u009e\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\u0006\u0010s\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0005\b\u009e\u0001\u0010VJ\"\u0010\u009f\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\u0006\u0010s\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0005\b\u009f\u0001\u0010VJ!\u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020C052\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0006\b \u0001\u0010\u009c\u0001J\u001a\u0010¡\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b¡\u0001\u0010gJ\u001a\u0010¢\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b¢\u0001\u0010gJ\u001a\u0010£\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b£\u0001\u0010gJ\u001a\u0010¤\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b¤\u0001\u0010gJ\u001a\u0010¥\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b¥\u0001\u0010gJ\u001a\u0010¦\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b¦\u0001\u0010gJ\u001a\u0010§\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b§\u0001\u0010gJ\u001a\u0010¨\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b¨\u0001\u0010gJ\u001a\u0010©\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b©\u0001\u0010gJ\u001a\u0010ª\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\bª\u0001\u0010gJ\u001a\u0010«\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b«\u0001\u0010gJ\u001a\u0010¬\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b¬\u0001\u0010gJ\u001a\u0010\u00ad\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b\u00ad\u0001\u0010gJ\u001a\u0010®\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b®\u0001\u0010gJ\u001a\u0010¯\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b¯\u0001\u0010gJ\u001b\u0010°\u0001\u001a\u00020}2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0006\b°\u0001\u0010\u009a\u0001J\u001a\u0010±\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b±\u0001\u0010gJ\u001a\u0010²\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b²\u0001\u0010gJ\"\u0010³\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\u0006\u0010s\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0005\b³\u0001\u0010VJ\u001a\u0010´\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b´\u0001\u0010gJ\u001a\u0010µ\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\bµ\u0001\u0010gJ\u001a\u0010¶\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b¶\u0001\u0010gJ\u001a\u0010·\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b·\u0001\u0010gJ\u001a\u0010¸\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\b¸\u0001\u0010gJ$\u0010º\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\u0007\u0010¹\u0001\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0006\bº\u0001\u0010»\u0001J/\u0010½\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\u0007\u0010\u0088\u0001\u001a\u00020\u000f2\t\u0010¼\u0001\u001a\u0004\u0018\u00010{H\u0096\u0001¢\u0006\u0006\b½\u0001\u0010¾\u0001J/\u0010¿\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\u0007\u0010\u0088\u0001\u001a\u00020\u000f2\t\u0010¼\u0001\u001a\u0004\u0018\u00010{H\u0096\u0001¢\u0006\u0006\b¿\u0001\u0010¾\u0001J#\u0010À\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\u0007\u0010\u0088\u0001\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0005\bÀ\u0001\u0010VJ%\u0010Ã\u0001\u001a\u00020}2\u0006\u0010S\u001a\u00020R2\b\u0010Â\u0001\u001a\u00030Á\u0001H\u0096\u0001¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J%\u0010Å\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\b\u0010Â\u0001\u001a\u00030Á\u0001H\u0096\u0001¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J%\u0010Ç\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\b\u0010Â\u0001\u001a\u00030Á\u0001H\u0096\u0001¢\u0006\u0006\bÇ\u0001\u0010Æ\u0001J/\u0010Ê\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\b\u0010Â\u0001\u001a\u00030Á\u00012\b\u0010É\u0001\u001a\u00030È\u0001H\u0096\u0001¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J'\u0010Ì\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\n\u0010É\u0001\u001a\u0005\u0018\u00010È\u0001H\u0096\u0001¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J#\u0010Î\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\u0007\u0010\u0088\u0001\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0005\bÎ\u0001\u0010VJ#\u0010Ï\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\u0007\u0010\u0088\u0001\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0005\bÏ\u0001\u0010VJ#\u0010Ð\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\u0007\u0010\u0088\u0001\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0005\bÐ\u0001\u0010VJ#\u0010Ñ\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\u0007\u0010\u0088\u0001\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0005\bÑ\u0001\u0010VJ\u001a\u0010Ò\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\bÒ\u0001\u0010gJ*\u0010Ô\u0001\u001a\u0011\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020_\u0018\u00010Ó\u00012\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J*\u0010Ö\u0001\u001a\u0011\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020_\u0018\u00010Ó\u00012\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0006\bÖ\u0001\u0010Õ\u0001J\u001b\u0010×\u0001\u001a\u00020}2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0006\b×\u0001\u0010\u009a\u0001J$\u0010Ø\u0001\u001a\u00020}2\u0006\u0010S\u001a\u00020R2\u0007\u0010\u0088\u0001\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J6\u0010Ü\u0001\u001a\u00020}2\u0006\u0010S\u001a\u00020R2\u0007\u0010Ú\u0001\u001a\u00020\u00062\u0007\u0010\u0088\u0001\u001a\u00020\u000f2\u0007\u0010Û\u0001\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001J-\u0010Þ\u0001\u001a\u00020L2\u0006\u0010S\u001a\u00020R2\u0007\u0010\u0088\u0001\u001a\u00020\u000f2\u0007\u0010Û\u0001\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J\u001a\u0010à\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\bà\u0001\u0010gJ\u001a\u0010á\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\bá\u0001\u0010gJ\u001a\u0010â\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0005\bâ\u0001\u0010gJ#\u0010ã\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\u0007\u0010\u0088\u0001\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0005\bã\u0001\u0010VJ0\u0010æ\u0001\u001a\u0004\u0018\u00010C2\u0006\u0010S\u001a\u00020R2\b\u0010å\u0001\u001a\u00030ä\u00012\u0007\u0010\u0088\u0001\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0006\bæ\u0001\u0010ç\u0001JK\u0010ê\u0001\u001a2\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020C0Ó\u0001\u0018\u00010è\u0001j\u0018\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020C0Ó\u0001\u0018\u0001`é\u00012\u0006\u0010S\u001a\u00020RH\u0096\u0001¢\u0006\u0006\bê\u0001\u0010ë\u0001J1\u0010ì\u0001\u001a\u000f\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020C0Ó\u00012\u0006\u0010S\u001a\u00020R2\u0007\u0010\u0088\u0001\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0006\bì\u0001\u0010í\u0001J+\u0010ð\u0001\u001a\u00020C2\u0006\u0010S\u001a\u00020R2\u000e\u0010ï\u0001\u001a\t\u0012\u0005\u0012\u00030î\u000105H\u0096\u0001¢\u0006\u0006\bð\u0001\u0010ñ\u0001J6\u0010ô\u0001\u001a\u0004\u0018\u00010C2\u001f\u0010ó\u0001\u001a\u001a\u0012\u0005\u0012\u00030ò\u0001\u0018\u00010è\u0001j\f\u0012\u0005\u0012\u00030ò\u0001\u0018\u0001`é\u0001H\u0096\u0001¢\u0006\u0006\bô\u0001\u0010õ\u0001J\u0013\u0010ö\u0001\u001a\u00020CH\u0096\u0001¢\u0006\u0006\bö\u0001\u0010\u0086\u0001J\u001c\u0010ø\u0001\u001a\u00020\u00172\u0007\u0010÷\u0001\u001a\u00020CH\u0096\u0001¢\u0006\u0006\bø\u0001\u0010ù\u0001J\u001c\u0010û\u0001\u001a\u00020\u00172\u0007\u0010ú\u0001\u001a\u00020CH\u0096\u0001¢\u0006\u0006\bû\u0001\u0010ù\u0001J)\u0010þ\u0001\u001a\u00020C2\t\u0010ü\u0001\u001a\u0004\u0018\u00010C2\t\u0010ý\u0001\u001a\u0004\u0018\u00010CH\u0096\u0001¢\u0006\u0006\bþ\u0001\u0010ÿ\u0001J)\u0010\u0080\u0002\u001a\u00020C2\t\u0010ü\u0001\u001a\u0004\u0018\u00010C2\t\u0010ý\u0001\u001a\u0004\u0018\u00010CH\u0096\u0001¢\u0006\u0006\b\u0080\u0002\u0010ÿ\u0001J&\u0010\u0081\u0002\u001a\u00020\u00172\b\u0010S\u001a\u0004\u0018\u00010R2\u0007\u0010÷\u0001\u001a\u00020CH\u0096\u0001¢\u0006\u0006\b\u0081\u0002\u0010\u0082\u0002J>\u0010\u0086\u0002\u001a\u00020\u00172\b\u0010K\u001a\u0004\u0018\u00010C2\t\u0010\u0083\u0002\u001a\u0004\u0018\u00010C2\t\u0010\u0084\u0002\u001a\u0004\u0018\u00010C2\t\u0010\u0085\u0002\u001a\u0004\u0018\u00010CH\u0096\u0001¢\u0006\u0006\b\u0086\u0002\u0010\u0087\u0002JH\u0010\u008b\u0002\u001a\u00020\u00172\b\u0010K\u001a\u0004\u0018\u00010C2)\u0010\u008a\u0002\u001a$\u0012\u0004\u0012\u00020C\u0012\u0006\u0012\u0004\u0018\u00010F0\u0088\u0002j\u0011\u0012\u0004\u0012\u00020C\u0012\u0006\u0012\u0004\u0018\u00010F`\u0089\u0002H\u0096\u0001¢\u0006\u0006\b\u008b\u0002\u0010\u008c\u0002J\u001c\u0010\u008d\u0002\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010#H\u0096\u0001¢\u0006\u0005\b\u008d\u0002\u0010&J\u001a\u0010\u008e\u0002\u001a\u00020\u00172\u0006\u0010b\u001a\u00020\u0000H\u0096\u0001¢\u0006\u0005\b\u008e\u0002\u0010dJ\u0012\u0010\u008f\u0002\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0005\b\u008f\u0002\u00100J\u0012\u0010\u0090\u0002\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0005\b\u0090\u0002\u00100J\u0013\u0010\u0091\u0002\u001a\u00020CH\u0096\u0001¢\u0006\u0006\b\u0091\u0002\u0010\u0086\u0001J\u0013\u0010\u0092\u0002\u001a\u00020CH\u0096\u0001¢\u0006\u0006\b\u0092\u0002\u0010\u0086\u0001J\u0013\u0010\u0093\u0002\u001a\u00020CH\u0096\u0001¢\u0006\u0006\b\u0093\u0002\u0010\u0086\u0001J\u0013\u0010\u0094\u0002\u001a\u00020CH\u0096\u0001¢\u0006\u0006\b\u0094\u0002\u0010\u0086\u0001J\u0013\u0010\u0095\u0002\u001a\u00020CH\u0096\u0001¢\u0006\u0006\b\u0095\u0002\u0010\u0086\u0001J\u0014\u0010\u0097\u0002\u001a\u00030\u0096\u0002H\u0096\u0001¢\u0006\u0006\b\u0097\u0002\u0010\u0098\u0002J\u0014\u0010\u0099\u0002\u001a\u00030\u0096\u0002H\u0096\u0001¢\u0006\u0006\b\u0099\u0002\u0010\u0098\u0002J\u0014\u0010\u009a\u0002\u001a\u00030\u0096\u0002H\u0096\u0001¢\u0006\u0006\b\u009a\u0002\u0010\u0098\u0002J\u001c\u0010\u009c\u0002\u001a\u00020L2\u0007\u0010\u009b\u0002\u001a\u00020\u0006H\u0097\u0001¢\u0006\u0006\b\u009c\u0002\u0010\u009d\u0002J\u0012\u0010\u009e\u0002\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0005\b\u009e\u0002\u00100J\u0016\u0010 \u0002\u001a\u0005\u0018\u00010\u009f\u0002H\u0096\u0001¢\u0006\u0006\b \u0002\u0010¡\u0002JA\u0010¦\u0002\u001a\u00020\u00172\u0006\u0010D\u001a\u00020C2\u0007\u0010¢\u0002\u001a\u00020C2\u0007\u0010£\u0002\u001a\u00020C2\b\u0010¥\u0002\u001a\u00030¤\u00022\b\u0010G\u001a\u0004\u0018\u00010FH\u0096\u0001¢\u0006\u0006\b¦\u0002\u0010§\u0002J8\u0010©\u0002\u001a\u00020\u00172\u0006\u0010D\u001a\u00020C2\b\u0010¥\u0002\u001a\u00030¤\u00022\u0007\u0010¨\u0002\u001a\u00020C2\b\u0010G\u001a\u0004\u0018\u00010FH\u0096\u0001¢\u0006\u0006\b©\u0002\u0010ª\u0002J[\u0010¯\u0002\u001a\u00020\u00172\u0006\u0010D\u001a\u00020C2\b\u0010¥\u0002\u001a\u00030¤\u00022\u0006\u0010E\u001a\u00020C2\u0007\u0010«\u0002\u001a\u00020C2\u0007\u0010¬\u0002\u001a\u00020C2\u0007\u0010\u00ad\u0002\u001a\u00020C2\u0007\u0010®\u0002\u001a\u00020\u000f2\b\u0010G\u001a\u0004\u0018\u00010FH\u0096\u0001¢\u0006\u0006\b¯\u0002\u0010°\u0002J/\u0010±\u0002\u001a\u00020\u00172\u0006\u0010D\u001a\u00020C2\b\u0010¥\u0002\u001a\u00030¤\u00022\b\u0010G\u001a\u0004\u0018\u00010FH\u0096\u0001¢\u0006\u0006\b±\u0002\u0010²\u0002J7\u0010³\u0002\u001a\u00020\u00172\u0006\u0010D\u001a\u00020C2\u0006\u0010*\u001a\u00020C2\b\u0010¥\u0002\u001a\u00030¤\u00022\b\u0010G\u001a\u0004\u0018\u00010FH\u0096\u0001¢\u0006\u0006\b³\u0002\u0010´\u0002R\u001a\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000f\n\u0006\bµ\u0002\u0010¶\u0002\u001a\u0005\b·\u0002\u00100R\u001d\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\u0010\n\u0006\b¸\u0002\u0010¹\u0002\u001a\u0006\bº\u0002\u0010»\u0002R\u001b\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\u0010\n\u0006\b¼\u0002\u0010½\u0002\u001a\u0006\b¾\u0002\u0010¿\u0002R\u001b\u0010\f\u001a\u00020\u00048\u0006¢\u0006\u0010\n\u0006\bÀ\u0002\u0010Á\u0002\u001a\u0006\bÂ\u0002\u0010Ã\u0002R\u0019\u0010Æ\u0002\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0002\u0010Å\u0002R\u001a\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0002\u0010È\u0002R\u001b\u0010Ë\u0002\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0002\u0010Ê\u0002R,\u0010Ò\u0002\u001a\u0012\u0012\r\u0012\u000b Í\u0002*\u0004\u0018\u00010#0#0Ì\u00028\u0006¢\u0006\u0010\n\u0006\bÎ\u0002\u0010Ï\u0002\u001a\u0006\bÐ\u0002\u0010Ñ\u0002R\u0019\u0010Õ\u0002\u001a\u00020_8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0002\u0010Ô\u0002R\u0019\u0010×\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0002\u0010¶\u0002R\u0019\u0010Ù\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0002\u0010¶\u0002R\u0019\u0010Û\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0002\u0010¶\u0002R(\u0010à\u0002\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÜ\u0002\u0010¶\u0002\u001a\u0005\bÝ\u0002\u00100\"\u0006\bÞ\u0002\u0010ß\u0002R+\u0010ã\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u000f0è\u0001j\t\u0012\u0004\u0012\u00020\u000f`é\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0002\u0010â\u0002R+\u0010å\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u000f0è\u0001j\t\u0012\u0004\u0012\u00020\u000f`é\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0002\u0010â\u0002R+\u0010ç\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u000f0è\u0001j\t\u0012\u0004\u0012\u00020\u000f`é\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0002\u0010â\u0002R+\u0010é\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u000f0è\u0001j\t\u0012\u0004\u0012\u00020\u000f`é\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0002\u0010â\u0002R+\u0010ë\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u000f0è\u0001j\t\u0012\u0004\u0012\u00020\u000f`é\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0002\u0010â\u0002R+\u0010í\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u000f0è\u0001j\t\u0012\u0004\u0012\u00020\u000f`é\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0002\u0010â\u0002R/\u0010ï\u0002\u001a\u0018\u0012\u0004\u0012\u00020?\u0018\u00010è\u0001j\u000b\u0012\u0004\u0012\u00020?\u0018\u0001`é\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0002\u0010â\u0002R>\u0010ô\u0002\u001a$\u0012\u0004\u0012\u00020'\u0012\u0006\u0012\u0004\u0018\u00010{0\u0088\u0002j\u0011\u0012\u0004\u0012\u00020'\u0012\u0006\u0012\u0004\u0018\u00010{`\u0089\u00028\u0006¢\u0006\u0010\n\u0006\bð\u0002\u0010ñ\u0002\u001a\u0006\bò\u0002\u0010ó\u0002R+\u0010û\u0002\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bõ\u0002\u0010ö\u0002\u001a\u0006\b÷\u0002\u0010ø\u0002\"\u0006\bù\u0002\u0010ú\u0002R(\u0010ÿ\u0002\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bü\u0002\u0010¶\u0002\u001a\u0005\bý\u0002\u00100\"\u0006\bþ\u0002\u0010ß\u0002R0\u0010\u0087\u0003\u001a\t\u0012\u0004\u0012\u00020C0\u0080\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0081\u0003\u0010\u0082\u0003\u001a\u0006\b\u0083\u0003\u0010\u0084\u0003\"\u0006\b\u0085\u0003\u0010\u0086\u0003R(\u0010\u008b\u0003\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0088\u0003\u0010¶\u0002\u001a\u0005\b\u0089\u0003\u00100\"\u0006\b\u008a\u0003\u0010ß\u0002R8\u0010å\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ä\u00010\u008c\u00030\u0080\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008d\u0003\u0010\u0082\u0003\u001a\u0006\b\u008e\u0003\u0010\u0084\u0003\"\u0006\b\u008f\u0003\u0010\u0086\u0003RI\u0010\u0095\u0003\u001a\"\u0012\u0004\u0012\u00020C\u0012\u0005\u0012\u00030\u0090\u00030\u0088\u0002j\u0010\u0012\u0004\u0012\u00020C\u0012\u0005\u0012\u00030\u0090\u0003`\u0089\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0091\u0003\u0010ñ\u0002\u001a\u0006\b\u0092\u0003\u0010ó\u0002\"\u0006\b\u0093\u0003\u0010\u0094\u0003R=\u0010\u009b\u0003\u001a\u0016\u0012\u0005\u0012\u00030\u0090\u00030è\u0001j\n\u0012\u0005\u0012\u00030\u0090\u0003`é\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0003\u0010â\u0002\u001a\u0006\b\u0097\u0003\u0010\u0098\u0003\"\u0006\b\u0099\u0003\u0010\u009a\u0003¨\u0006\u009c\u0003"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "Landroidx/lifecycle/Q5YIo;", "Ljm/LNd998w;", "Ljm/Bv3FS;", "Ljm/HicDZW;", "Ljm/JQAVH;", "", "isFromPostPaymentScreen", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "rechargeCart", "Lfm/AAnYcst;", "mOrderSummaryDataRepo", "layoutRespository", "<init>", "(ZLnet/one97/paytm/common/entity/CJRRechargeCart;Lfm/AAnYcst;Ljm/HicDZW;)V", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", TooltipItemAddressModel.TYPE_ITEM, "jcL6PiUV", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)Z", "Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionCheckModel;", "response", "LMl/LNd998w;", "listener", "", "aaT6EaG", "(Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionCheckModel;LMl/LNd998w;)V", "Lom/MY3jR;", "actionType", "Lom/N1vNRFSd;", "errorType", "Lom/AAnYcst;", "hOufK", "(Lom/MY3jR;Lom/N1vNRFSd;)Lom/AAnYcst;", "ahxwvx7", "()V", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "orderSummary", "m8rcW6", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)V", "", "pRC4y", "()J", "categoryId", "mbqfW", "(J)V", "p5ixf7A", "()Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "kYt7w", "()Z", "rJZoEBN", "gUh8W", "kwniG", "eGN7m5", "", "pYrsb", "()Ljava/util/List;", "bbHLTg0", "rGuJugJ", "kHUok5hr", "mO2eijT", "t6NhO2", "znIff", "()Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryPayment;", "zY0gbzI", "q621agW", "(LMl/LNd998w;)V", "", Item.KEY_TAG, "url", "", "hawkEyeModel", "fxjjp3L", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "Lnet/one97/paytm/recharge/model/CJROSActionItemV2;", "action", "", "screenVisibility", "showCategoryAction", "lJEvO", "(Lnet/one97/paytm/recharge/model/CJROSActionItemV2;IZ)Z", "ueK9oLv", "Landroid/content/Context;", "context", "orderedCart", "eeGvX4e", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)Ljava/lang/String;", "repeat", "repeatAmount", "redirectToChat", "vY04b", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;ZZZ)Ljava/lang/String;", "cartItem", "cS1hSU", "Lkotlin/Triple;", "", "lRish", "()Lkotlin/Triple;", "viewModel", "ceTXybVl", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;)V", "uYRSwDm", "zgyCN88q", "(Landroid/content/Context;)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "hOK23P5", "(Landroid/content/Context;)Ljava/lang/StringBuilder;", "oZ7qYn", "hFmLjv", "osx7Pl0E", "ixFdeR", "iQJlO", "cjrOrderedCart", "bsO5Vo", "orderedItem", "yRhi0ouT", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)Z", "jwHWK", "rE2D9ww", "wZvYQ", "yxejkub", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)Ljava/lang/String;", "Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "actionResponse", "Landroid/text/SpannableString;", "d3penA", "(Landroid/content/Context;Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;)Landroid/text/SpannableString;", "oyaOvpOs", "responsePaymentBank", "responsePaymentMethod", "qLLw0g", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;", "hykDcAq", "()Ljava/lang/String;", "fIz14cTt", "rechargeItem", "bYzRfh", "iH2Sq1o7", "iQPti", "aB0u11", "ax4dV", "(Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;)Ljava/lang/String;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "nZaGFW", "(Lcom/paytm/network/model/IJRPaytmDataModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)Z", "yeAakhkZ", "nCkWf", "mTWLV", "rjljd6i", "rJCQt16", "gA0EO", "pIeOLUO0", "pe41HzYS", "(Landroid/content/Context;)Landroid/text/SpannableString;", "jAMNa31d", "(Landroid/content/Context;)Ljava/util/List;", "supclA", "owktvLvb", "akPTh9t", "dhljW", "egsKh", "jNLC3lHE", "tF6en9aP", "eTQUrp", "o2Yc6s8", "htsFy", "gGesuy64", "jQ1un5PA", "yRR2N", "iqeJCB", "tV9jQB5", "sMxPLer", "eImdmIyv", "pwNLHN6", "pGHyP", "f4bPf", "elpzZmY", "c1pvtY", "m7KrVcu", "ydGaB1bU", "leZeY", "e13FQ6", "ksKCnVS", "wzitIAJ8", "refundInitiated", "fk0tr", "(Landroid/content/Context;Z)Ljava/lang/String;", "tapActionRes", "rrOpSI", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;)Ljava/lang/String;", "bJd1xA", "aNB31q", "Lnet/one97/paytm/common/entity/shopping/CJRTransactionDetails;", "transactionDetail", "gbFHS2", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/shopping/CJRTransactionDetails;)Landroid/text/SpannableString;", "rxiMtKDl", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/shopping/CJRTransactionDetails;)Ljava/lang/String;", "r5PETn", "Lnet/one97/paytm/common/entity/shopping/CJRRefund;", "refundDetail", "tLvuDX9", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/shopping/CJRTransactionDetails;Lnet/one97/paytm/common/entity/shopping/CJRRefund;)Ljava/lang/String;", "pjLCAo", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/shopping/CJRRefund;)Ljava/lang/String;", "n84TFkA9", "pv6OM", "xAepMXB", "zPJpxWz", "oqgjooY", "Lkotlin/Pair;", "z3luKc", "(Landroid/content/Context;)Lkotlin/Pair;", "pfHToxF", "h50zL1N", "asrpyB", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)Landroid/text/SpannableString;", "isFromStorefront", "showItemDetailsOnly", "sgXstV", "(Landroid/content/Context;ZLnet/one97/paytm/common/entity/shopping/CJROrderedCart;Z)Landroid/text/SpannableString;", "gOqrBax", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Z)I", "zlPyDfl", "oZuW0", "sxIF4R1", "qTUhfZ", "Lnet/one97/paytm/recharge/model/CJRContributionData;", "contributionData", "dUI84", "(Landroid/content/Context;Lnet/one97/paytm/recharge/model/CJRContributionData;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)Ljava/lang/String;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "uTIfLNK0", "(Landroid/content/Context;)Ljava/util/ArrayList;", "kOOHmYh", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)Lkotlin/Pair;", "Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketModel;", "tickets", "dSqtT", "(Landroid/content/Context;Ljava/util/List;)Ljava/lang/String;", "Lnet/one97/paytm/common/entity/shopping/CJRCategoryMap;", "categoryMap", "k85yoboL", "(Ljava/util/ArrayList;)Ljava/lang/String;", "getScreenName", "screenName", "mK94T", "(Ljava/lang/String;)V", "categoryName", "sgCXktTD", "service", SFMiYa.PAYTYPE_KEY_INSURANCE, "yiLiUsMh", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "fJF5ikJ", "sendOpenScreenEvent", "(Landroid/content/Context;Ljava/lang/String;)V", "label", "label2", "label3", "qCP0O", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "labelMap", "sVizei", "(Ljava/lang/String;Ljava/util/HashMap;)V", "myMyVU", "q1ORKN", "wtGiK9b", "cSo0B", "r1Qlf", "k3b39g5", "nyeBEo", "e0iijGfH", "rD35B", "Landroid/os/Bundle;", "eS7gMnr", "()Landroid/os/Bundle;", "fDw2PHn", "cNOKsX", "isFromStorefont", "baBvqf", "(Z)I", "pXVfQS", "Llm/W7Cnq5$MY3jR$MY3jR;", "jdF33N", "()Llm/W7Cnq5$MY3jR$MY3jR;", "orderId", "extraQueryParams", "LMl/JQAVH;", "onSuccess", "cn2fu", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LMl/JQAVH;Ljava/lang/Object;)V", SFMiYa.FAV_RECHARGE_NUMBER, "wsnPLH", "(Ljava/lang/String;LMl/JQAVH;Ljava/lang/String;Ljava/lang/Object;)V", "productMasterNumber", "productMasterId", "rechargeMasterPrice", "masterProduct", "rCZ0V", "(Ljava/lang/String;LMl/JQAVH;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Ljava/lang/Object;)V", "oG3PNj", "(Ljava/lang/String;LMl/JQAVH;Ljava/lang/Object;)V", "jAM6dcNA", "(Ljava/lang/String;Ljava/lang/String;LMl/JQAVH;Ljava/lang/Object;)V", "gmzPK", "Z", "uGNMI", "zYD7SXW6", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "lAA5v0F", "()Lnet/one97/paytm/common/entity/CJRRechargeCart;", "xINpNt2d", "Lfm/AAnYcst;", "vZ7b2", "()Lfm/AAnYcst;", "fdmP9GD", "Ljm/HicDZW;", "i8UtiT", "()Ljm/HicDZW;", "vskcqLTQ", "J", "mOrderCategoryId", "pz7TsV", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "dNE3s", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "mMainRechargeItem", "Lio/reactivex/rxjava3/subjects/AAnYcst;", "kotlin.jvm.PlatformType", "i2VlO", "Lio/reactivex/rxjava3/subjects/AAnYcst;", "hk3cm", "()Lio/reactivex/rxjava3/subjects/AAnYcst;", "orderSummaryResObservable", "zigsCJW", SFMiYa.DEBIT_BANK, "retryCount", "ca3iT", "allFailed", "bBHqyf", "allSuccess", "xnFvJEz", "allPending", "cOkM2", "zqwV0", "mpAwBV", "(Z)V", "isStoreFrontEventNotify", "sRtu3PUY", "Ljava/util/ArrayList;", "mOrderedDeals", "ytgMq", "mOrderedInsurances", "lw3QOa", "mOrderedRechargeItems", "qLTwSRg", "mSubscriptionItems", "kEFka3", "mIgnoreItems", "nhkrxQ", "mOrderedOthers", "gzG2nSGx", "mPaymentDetails", "aunfN", "Ljava/util/HashMap;", "lLajV96G", "()Ljava/util/HashMap;", "rechargeItemTapActionResMap", "lxTJQA", "Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionCheckModel;", "mdZSo", "()Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionCheckModel;", "mnnFu", "(Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionCheckModel;)V", "automaticSubscriptionStatusResponse", "c7YX1WU9", "dQccS3", "ygu2r", "requestedForRecentsRefresh", "Landroidx/lifecycle/AfGFIA;", "unpHX", "Landroidx/lifecycle/AfGFIA;", "xaBTL6e", "()Landroidx/lifecycle/AfGFIA;", "setPersonalInsuranceTnC", "(Landroidx/lifecycle/AfGFIA;)V", "personalInsuranceTnC", "jac3rpKK", "o8XBpFs", "aJzbOa5L", "isInsuranceTnCCallinProgress", "Lom/RFQ3AA8;", "egwiL", "n40GqHTQ", "setContributionData", "Lnet/one97/paytm/recharge/widgets/utils/CJREmptyBroadcastReceiver;", "hPPIn", "rOicYIrx", "setRegisteredBroadcastReceivers", "(Ljava/util/HashMap;)V", "registeredBroadcastReceivers", "tEbMphw", "vtWRdB6", "()Ljava/util/ArrayList;", "setRegisteredActionReadyBroadcastReceivers", "(Ljava/util/ArrayList;)V", "registeredActionReadyBroadcastReceivers", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJROrderSummaryViewModel extends Q5YIo implements LNd998w, Bv3FS, HicDZW, JQAVH {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final HashMap rechargeItemTapActionResMap;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public boolean allSuccess;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public boolean requestedForRecentsRefresh;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean isStoreFrontEventNotify;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean allFailed;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public CJROrderedCart mMainRechargeItem;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public AfGFIA contributionData;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final HicDZW layoutRespository;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final boolean isFromPostPaymentScreen;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public ArrayList mPaymentDetails;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public HashMap registeredBroadcastReceivers;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final p269io.reactivex.rxjava3.subjects.AAnYcst orderSummaryResObservable;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public boolean isInsuranceTnCCallinProgress;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public ArrayList mIgnoreItems;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public ArrayList mOrderedRechargeItems;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public CJRAutomaticSubscriptionCheckModel automaticSubscriptionStatusResponse;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public ArrayList mOrderedOthers;
    public final /* synthetic */ LNd998w njNibPNp;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public CJROrderSummary orderSummary;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public ArrayList mSubscriptionItems;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public ArrayList mOrderedDeals;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public ArrayList registeredActionReadyBroadcastReceivers;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public AfGFIA personalInsuranceTnC;
    public final /* synthetic */ Bv3FS vo5p9AUA;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public long mOrderCategoryId;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final p175fm.AAnYcst mOrderSummaryDataRepo;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public boolean allPending;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public ArrayList mOrderedInsurances;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final CJRRechargeCart rechargeCart;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public double retryCount;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ml.JQAVH {
        public AAnYcst() {
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            CJRRechargeUtilities.INSTANCE.debugLog("getpersonalinsurance call fail");
            CJROrderSummaryViewModel.this.aJzbOa5L(false);
            if (obj instanceof p451om.AAnYcst) {
                p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                String strDUI84 = aAnYcst.dUI84();
                if (strDUI84 == null || StringsKt.isBlank(strDUI84)) {
                    aAnYcst.jAM6dcNA("Error while fetching insurance policy");
                }
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (iJRPaytmDataModel instanceof CJRPersonalInsurance) {
                CJRPersonalInsurance cJRPersonalInsurance = (CJRPersonalInsurance) iJRPaytmDataModel;
                if (cJRPersonalInsurance.getTermsAndConditions() != null) {
                    CJRRechargeUtilities.INSTANCE.debugLog("getpersonalinsurance call success");
                    CJROrderSummaryViewModel.this.aJzbOa5L(false);
                    CJROrderSummaryViewModel.this.getPersonalInsuranceTnC().setValue(cJRPersonalInsurance.getTermsAndConditions());
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ml.JQAVH {
        public final /* synthetic */ Ml.LNd998w njNibPNp;
        public final /* synthetic */ CJROrderSummaryViewModel vo5p9AUA;

        public MY3jR(Ml.LNd998w lNd998w, CJROrderSummaryViewModel cJROrderSummaryViewModel) {
            this.njNibPNp = lNd998w;
            this.vo5p9AUA = cJROrderSummaryViewModel;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Ml.LNd998w.MY3jR.eszJ2B0a(this.njNibPNp, null, 1, null);
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            CJROrderSummaryViewModel cJROrderSummaryViewModel = this.vo5p9AUA;
            Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionCheckModel");
            cJROrderSummaryViewModel.aaT6EaG((CJRAutomaticSubscriptionCheckModel) iJRPaytmDataModel, this.njNibPNp);
        }
    }

    public CJROrderSummaryViewModel(boolean z10, CJRRechargeCart cJRRechargeCart, p175fm.AAnYcst mOrderSummaryDataRepo, HicDZW layoutRespository) {
        Intrinsics.checkNotNullParameter(mOrderSummaryDataRepo, "mOrderSummaryDataRepo");
        Intrinsics.checkNotNullParameter(layoutRespository, "layoutRespository");
        this.njNibPNp = (LNd998w) layoutRespository;
        this.vo5p9AUA = (Bv3FS) layoutRespository;
        this.isFromPostPaymentScreen = z10;
        this.rechargeCart = cJRRechargeCart;
        this.mOrderSummaryDataRepo = mOrderSummaryDataRepo;
        this.layoutRespository = layoutRespository;
        this.mOrderCategoryId = -1L;
        p269io.reactivex.rxjava3.subjects.AAnYcst aAnYcstSMxPLer = p269io.reactivex.rxjava3.subjects.AAnYcst.sMxPLer();
        Intrinsics.checkNotNullExpressionValue(aAnYcstSMxPLer, "create(...)");
        this.orderSummaryResObservable = aAnYcstSMxPLer;
        this.retryCount = 1.0d;
        this.allFailed = true;
        this.allSuccess = true;
        this.allPending = true;
        this.mOrderedDeals = new ArrayList(3);
        this.mOrderedInsurances = new ArrayList(1);
        this.mOrderedRechargeItems = new ArrayList(1);
        this.mSubscriptionItems = new ArrayList(1);
        this.mIgnoreItems = new ArrayList();
        this.mOrderedOthers = new ArrayList(0);
        this.rechargeItemTapActionResMap = new HashMap();
        this.personalInsuranceTnC = new AfGFIA();
        this.contributionData = new AfGFIA();
        this.registeredBroadcastReceivers = new HashMap();
        this.registeredActionReadyBroadcastReceivers = new ArrayList();
        CJRRechargeUtilities.INSTANCE.debugLog(CJROrderSummaryViewModel.class.getSimpleName() + " viewModel is instantiated");
        layoutRespository.q1ORKN(this);
    }

    public static /* synthetic */ boolean nTsRtF9(CJROrderSummaryViewModel cJROrderSummaryViewModel, CJROSActionItemV2 cJROSActionItemV2, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return cJROrderSummaryViewModel.lJEvO(cJROSActionItemV2, i10, z10);
    }

    @Override // p298jm.LNd998w
    public String aB0u11(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.aB0u11(context);
    }

    public final void aJzbOa5L(boolean z10) {
        this.isInsuranceTnCCallinProgress = z10;
    }

    public final void aaT6EaG(CJRAutomaticSubscriptionCheckModel response, Ml.LNd998w listener) {
        this.automaticSubscriptionStatusResponse = response;
        Integer status = response.getStatus();
        if (status != null && status.intValue() == 0) {
            listener.eLbhX59K();
        } else {
            Ml.LNd998w.MY3jR.eszJ2B0a(listener, null, 1, null);
        }
    }

    public final void ahxwvx7() {
        this.allFailed = true;
        this.allSuccess = true;
        this.allPending = true;
        this.mOrderedDeals.clear();
        this.mSubscriptionItems.clear();
        this.mOrderedInsurances.clear();
        this.mIgnoreItems.clear();
        this.mOrderedRechargeItems.clear();
        ArrayList arrayList = this.mPaymentDetails;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.mPaymentDetails = null;
        this.mOrderedOthers.clear();
        this.mMainRechargeItem = null;
    }

    @Override // p298jm.LNd998w
    public String akPTh9t(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return this.njNibPNp.akPTh9t(context, orderedItem);
    }

    @Override // p298jm.LNd998w
    public SpannableString asrpyB(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.asrpyB(context, rechargeItem);
    }

    @Override // p298jm.LNd998w
    public String ax4dV(CJROSActionResponseV2 actionResponse) {
        return this.njNibPNp.ax4dV(actionResponse);
    }

    @Override // p298jm.LNd998w
    public String bJd1xA(Context context, CJROrderedCart rechargeItem, CJROSActionResponseV2 tapActionRes) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.bJd1xA(context, rechargeItem, tapActionRes);
    }

    @Override // p298jm.LNd998w
    public boolean bYzRfh(CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.bYzRfh(rechargeItem);
    }

    @Override // p298jm.HicDZW
    public int baBvqf(boolean isFromStorefont) {
        return this.layoutRespository.baBvqf(isFromStorefont);
    }

    public final List bbHLTg0() {
        return this.mOrderedInsurances;
    }

    @Override // p298jm.LNd998w
    public boolean bsO5Vo(CJROrderedCart cjrOrderedCart) {
        Intrinsics.checkNotNullParameter(cjrOrderedCart, "cjrOrderedCart");
        return this.njNibPNp.bsO5Vo(cjrOrderedCart);
    }

    @Override // p298jm.LNd998w
    public String c1pvtY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.c1pvtY(context);
    }

    @Override // p298jm.HicDZW
    public Bundle cNOKsX() {
        return this.layoutRespository.cNOKsX();
    }

    public final boolean cS1hSU(CJROrderedCart cartItem) {
        Intrinsics.checkNotNullParameter(cartItem, "cartItem");
        Object metaDataResponse = cartItem.getMetaDataResponse();
        Object obj = null;
        Map map = metaDataResponse instanceof Map ? (Map) metaDataResponse : null;
        if (map != null) {
            try {
                obj = map.get(W7Cnq5.eszJ2B0a.dUI84());
            } catch (Exception e10) {
                p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                aAnYcst.dUI84("hasSubscriptionItem: got error while finding subscription-item: " + message);
            }
        }
        return obj != null;
    }

    @Override // p298jm.HicDZW
    public boolean cSo0B() {
        return this.layoutRespository.cSo0B();
    }

    @Override // p298jm.LNd998w
    public void ceTXybVl(CJROrderSummaryViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.njNibPNp.ceTXybVl(viewModel);
    }

    @Override // p298jm.JQAVH
    public void cn2fu(String tag, String orderId, String extraQueryParams, Ml.JQAVH onSuccess, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(extraQueryParams, "extraQueryParams");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.mOrderSummaryDataRepo.cn2fu(tag, orderId, extraQueryParams, onSuccess, hawkEyeModel);
    }

    @Override // p298jm.LNd998w
    public SpannableString d3penA(Context context, CJROSActionResponseV2 actionResponse) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.d3penA(context, actionResponse);
    }

    /* JADX INFO: renamed from: dQccS3, reason: from getter */
    public final boolean getRequestedForRecentsRefresh() {
        return this.requestedForRecentsRefresh;
    }

    @Override // p298jm.LNd998w
    public String dSqtT(Context context, List tickets) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tickets, "tickets");
        return this.njNibPNp.dSqtT(context, tickets);
    }

    @Override // p298jm.LNd998w
    public String dUI84(Context context, CJRContributionData contributionData, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contributionData, "contributionData");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.dUI84(context, contributionData, rechargeItem);
    }

    @Override // p298jm.LNd998w
    public List dhljW(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.dhljW(context);
    }

    @Override // p298jm.HicDZW
    public String e0iijGfH() {
        return this.layoutRespository.e0iijGfH();
    }

    @Override // p298jm.LNd998w
    public String e13FQ6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.e13FQ6(context);
    }

    public final boolean eGN7m5() {
        ArrayList<CJROrderedCart> arrayList = this.mOrderedRechargeItems;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (CJROrderedCart cJROrderedCart : arrayList) {
            if (!Intrinsics.areEqual(cJROrderedCart.getItemStatus(), "7") && !bYzRfh(cJROrderedCart) && !bsO5Vo(cJROrderedCart)) {
                return true;
            }
        }
        return false;
    }

    @Override // p298jm.LNd998w
    public String eImdmIyv(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.eImdmIyv(context);
    }

    @Override // p298jm.HicDZW
    public Bundle eS7gMnr() {
        return this.layoutRespository.eS7gMnr();
    }

    @Override // p298jm.LNd998w
    public String eTQUrp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.eTQUrp(context);
    }

    public final String eeGvX4e(Context context, CJROrderedCart orderedCart) {
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        CJROrderSummaryProductDetail productDetail = orderedCart.getProductDetail();
        Long lValueOf = productDetail != null ? Long.valueOf(productDetail.getCategoryId()) : null;
        CJROrderSummaryProductDetail productDetail2 = orderedCart.getProductDetail();
        if (GTMLoader.eszJ2B0a.elpzZmY(context, lValueOf != null ? lValueOf.toString() : null, (productDetail2 == null || (attributes = productDetail2.getAttributes()) == null) ? null : attributes.getPaytype())) {
            return String.valueOf(lValueOf);
        }
        return null;
    }

    @Override // p298jm.LNd998w
    public String egsKh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.egsKh(context);
    }

    @Override // p298jm.LNd998w
    public String elpzZmY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.elpzZmY(context);
    }

    @Override // p298jm.LNd998w
    public SpannableString f4bPf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.f4bPf(context);
    }

    @Override // p298jm.HicDZW
    public Bundle fDw2PHn() {
        return this.layoutRespository.fDw2PHn();
    }

    @Override // p298jm.LNd998w
    public String fIz14cTt() {
        return this.njNibPNp.fIz14cTt();
    }

    @Override // p298jm.Bv3FS
    public String fJF5ikJ(String service, String paytype) {
        return this.vo5p9AUA.fJF5ikJ(service, paytype);
    }

    @Override // p298jm.LNd998w
    public String fk0tr(Context context, boolean refundInitiated) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.fk0tr(context, refundInitiated);
    }

    public final void fxjjp3L(String tag, String url, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(url, "url");
        CJRRechargeUtilities.INSTANCE.debugLog("getpersonalinsurance call");
        CJROrderedCart cJROrderedCartZnIff = znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        this.isInsuranceTnCCallinProgress = true;
        p175fm.AAnYcst aAnYcst = this.mOrderSummaryDataRepo;
        AAnYcst aAnYcst2 = new AAnYcst();
        String rechargeNumber = cJROrderedCartZnIff.getRechargeNumber();
        Intrinsics.checkNotNullExpressionValue(rechargeNumber, "getRechargeNumber(...)");
        String strValueOf = String.valueOf(cJROrderedCartZnIff.getProductId());
        CJROrderSummary cJROrderSummary = this.orderSummary;
        aAnYcst.rCZ0V(tag, aAnYcst2, url, rechargeNumber, strValueOf, String.valueOf(cJROrderSummary != null ? Double.valueOf(cJROrderSummary.getSubTotal()) : null), cJROrderedCartZnIff, hawkEyeModel);
    }

    @Override // p298jm.LNd998w
    public String gA0EO(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.gA0EO(context);
    }

    @Override // p298jm.LNd998w
    public String gGesuy64(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.gGesuy64(context);
    }

    @Override // p298jm.LNd998w
    public int gOqrBax(Context context, CJROrderedCart rechargeItem, boolean showItemDetailsOnly) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.gOqrBax(context, rechargeItem, showItemDetailsOnly);
    }

    /* JADX INFO: renamed from: gUh8W, reason: from getter */
    public final boolean getAllPending() {
        return this.allPending;
    }

    @Override // p298jm.LNd998w
    public SpannableString gbFHS2(Context context, CJRTransactionDetails transactionDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transactionDetail, "transactionDetail");
        return this.njNibPNp.gbFHS2(context, transactionDetail);
    }

    @Override // p298jm.Bv3FS
    public String getScreenName() {
        return this.vo5p9AUA.getScreenName();
    }

    @Override // p298jm.LNd998w
    public SpannableString h50zL1N(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.h50zL1N(context);
    }

    @Override // p298jm.LNd998w
    public String hFmLjv(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.hFmLjv(context);
    }

    @Override // p298jm.LNd998w
    public StringBuilder hOK23P5(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.hOK23P5(context);
    }

    public final p451om.AAnYcst hOufK(p451om.MY3jR actionType, N1vNRFSd errorType) {
        CJROrderSummaryProductDetail productDetail;
        p451om.AAnYcst aAnYcstOyaOvpOs = p481pm.AAnYcst.eszJ2B0a.oyaOvpOs(actionType, errorType);
        CJROrderedCart cJROrderedCartZnIff = znIff();
        if (cJROrderedCartZnIff != null && (productDetail = cJROrderedCartZnIff.getProductDetail()) != null) {
            aAnYcstOyaOvpOs.mTWLV(String.valueOf(productDetail.getCategoryId()));
            aAnYcstOyaOvpOs.bsO5Vo(String.valueOf(productDetail.getId()));
        }
        aAnYcstOyaOvpOs.sMxPLer(getScreenName());
        p451om.LNd998w lNd998wRjljd6i = aAnYcstOyaOvpOs.rjljd6i();
        if (lNd998wRjljd6i == null) {
            lNd998wRjljd6i = new p451om.LNd998w(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
        }
        aAnYcstOyaOvpOs.n84TFkA9(lNd998wRjljd6i);
        p451om.LNd998w lNd998wRjljd6i2 = aAnYcstOyaOvpOs.rjljd6i();
        if (lNd998wRjljd6i2 == null) {
            return aAnYcstOyaOvpOs;
        }
        CJROrderSummary cJROrderSummary = this.orderSummary;
        lNd998wRjljd6i2.uYRSwDm(cJROrderSummary != null ? cJROrderSummary.getId() : null);
        return aAnYcstOyaOvpOs;
    }

    /* JADX INFO: renamed from: hk3cm, reason: from getter */
    public final p269io.reactivex.rxjava3.subjects.AAnYcst getOrderSummaryResObservable() {
        return this.orderSummaryResObservable;
    }

    @Override // p298jm.LNd998w
    public String htsFy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.htsFy(context);
    }

    @Override // p298jm.LNd998w
    public String hykDcAq() {
        return this.njNibPNp.hykDcAq();
    }

    /* JADX INFO: renamed from: i8UtiT, reason: from getter */
    public final HicDZW getLayoutRespository() {
        return this.layoutRespository;
    }

    @Override // p298jm.LNd998w
    public boolean iH2Sq1o7(CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.iH2Sq1o7(rechargeItem);
    }

    @Override // p298jm.LNd998w
    public String iQJlO(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.iQJlO(context);
    }

    @Override // p298jm.LNd998w
    public String iQPti(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.iQPti(context);
    }

    @Override // p298jm.LNd998w
    public String iqeJCB(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.iqeJCB(context);
    }

    @Override // p298jm.LNd998w
    public String ixFdeR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.ixFdeR(context);
    }

    @Override // p298jm.JQAVH
    public void jAM6dcNA(String tag, String categoryId, Ml.JQAVH onSuccess, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.mOrderSummaryDataRepo.jAM6dcNA(tag, categoryId, onSuccess, hawkEyeModel);
    }

    @Override // p298jm.LNd998w
    public List jAMNa31d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.jAMNa31d(context);
    }

    @Override // p298jm.LNd998w
    public String jNLC3lHE(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.jNLC3lHE(context);
    }

    @Override // p298jm.LNd998w
    public String jQ1un5PA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.jQ1un5PA(context);
    }

    public final boolean jcL6PiUV(CJROrderedCart item) {
        if (!cS1hSU(item)) {
            return false;
        }
        HashSet hashSetPv6OM = GTMLoader.eszJ2B0a.pv6OM();
        CJROrderSummaryProductDetail productDetail = item.getProductDetail();
        return hashSetPv6OM.contains(Long.valueOf(productDetail != null ? productDetail.getCategoryId() : -1L));
    }

    @Override // p298jm.HicDZW
    public W7Cnq5.MY3jR.EnumC1550MY3jR jdF33N() {
        return this.layoutRespository.jdF33N();
    }

    @Override // p298jm.LNd998w
    public String jwHWK(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return this.njNibPNp.jwHWK(context, orderedItem);
    }

    @Override // p298jm.HicDZW
    public String k3b39g5() {
        return this.layoutRespository.k3b39g5();
    }

    @Override // p298jm.LNd998w
    public String k85yoboL(ArrayList categoryMap) {
        return this.njNibPNp.k85yoboL(categoryMap);
    }

    public final List kHUok5hr() {
        return this.mOrderedRechargeItems;
    }

    @Override // p298jm.LNd998w
    public Pair kOOHmYh(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.kOOHmYh(context, rechargeItem);
    }

    /* JADX INFO: renamed from: kYt7w, reason: from getter */
    public final boolean getAllSuccess() {
        return this.allSuccess;
    }

    @Override // p298jm.LNd998w
    public String ksKCnVS(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.ksKCnVS(context);
    }

    public final boolean kwniG() {
        ArrayList arrayList = this.mOrderedRechargeItems;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(((CJROrderedCart) it2.next()).getItemStatus(), "7")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: lAA5v0F, reason: from getter */
    public final CJRRechargeCart getRechargeCart() {
        return this.rechargeCart;
    }

    public final boolean lJEvO(CJROSActionItemV2 action, int screenVisibility, boolean showCategoryAction) {
        Intrinsics.checkNotNullParameter(action, "action");
        boolean z10 = action.getVisibility() == screenVisibility || action.getVisibility() == 3;
        boolean z11 = kHUok5hr().size() != 1 ? z10 && (action.getVisibilityMultiItem() == 1 || action.getVisibilityMultiItem() == 2) : !(!z10 || action.getVisibilityMultiItem() == 1);
        if (showCategoryAction) {
            return z11 && (action.getVisibilityCategoryAction() == 1 || action.getVisibilityCategoryAction() == 2);
        }
        return z11 && action.getVisibilityCategoryAction() != 1;
    }

    /* JADX INFO: renamed from: lLajV96G, reason: from getter */
    public final HashMap getRechargeItemTapActionResMap() {
        return this.rechargeItemTapActionResMap;
    }

    public final Triple lRish() {
        double dDoubleValue;
        double dDoubleValue2;
        CJRFullFillmentObject fullFillmentOject;
        String fulfillmentResponse;
        double dDoubleValue3;
        String aggregateItemPrice;
        Double doubleOrNull;
        CJRFullFillmentObject fullFillmentOject2;
        CJRFullFillmentObject fullFillmentOject3;
        double d10 = 0.0d;
        String fulfillmentResponse2 = null;
        try {
            try {
                CJROrderedCart cJROrderedCartZnIff = znIff();
                if (cJROrderedCartZnIff == null || (fullFillmentOject3 = cJROrderedCartZnIff.getFullFillmentOject()) == null || (fulfillmentResponse = fullFillmentOject3.getFulfillmentResponse()) == null) {
                    fulfillmentResponse = "";
                }
                JSONObject jSONObject = new JSONObject(fulfillmentResponse);
                Double dIvfTYNl = net.one97.paytm.recharge.common.utils.JQAVH.ivfTYNl(jSONObject, "display_cancellation_charges", null);
                Double dIvfTYNl2 = net.one97.paytm.recharge.common.utils.JQAVH.ivfTYNl(jSONObject, "display_refundAmount", null);
                if (dIvfTYNl == null || dIvfTYNl2 == null) {
                    CJROrderedCart cJROrderedCartZnIff2 = znIff();
                    dDoubleValue3 = (cJROrderedCartZnIff2 == null || (aggregateItemPrice = cJROrderedCartZnIff2.getAggregateItemPrice()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(aggregateItemPrice)) == null) ? 0.0d : doubleOrNull.doubleValue();
                    Double dIvfTYNl3 = net.one97.paytm.recharge.common.utils.JQAVH.ivfTYNl(jSONObject, "cancellation_charges", Double.valueOf(0.0d));
                    dDoubleValue2 = dIvfTYNl3 != null ? dIvfTYNl3.doubleValue() : 0.0d;
                    dDoubleValue = dDoubleValue3 - dDoubleValue2;
                } else {
                    dDoubleValue2 = dIvfTYNl.doubleValue();
                    dDoubleValue = dIvfTYNl2.doubleValue();
                    dDoubleValue3 = dDoubleValue2 + dDoubleValue;
                }
                if ((jSONObject.opt("display_cancellation_charges") instanceof String) || (jSONObject.opt("display_refundAmount") instanceof String) || (jSONObject.opt("cancellation_charges") instanceof String)) {
                    try {
                        p451om.AAnYcst aAnYcstHOufK = hOufK(p451om.MY3jR.OS_LAUNCH, N1vNRFSd.PARSING);
                        aAnYcstHOufK.jAM6dcNA("Could not parse cancellation charge because it is received as string instead of double");
                        p451om.LNd998w lNd998wRjljd6i = aAnYcstHOufK.rjljd6i();
                        if (lNd998wRjljd6i != null) {
                            p451om.LNd998w lNd998wRjljd6i2 = aAnYcstHOufK.rjljd6i();
                            String strOZ7qYn = lNd998wRjljd6i2 != null ? lNd998wRjljd6i2.oZ7qYn() : null;
                            CJROrderedCart cJROrderedCartZnIff3 = znIff();
                            if (cJROrderedCartZnIff3 != null && (fullFillmentOject2 = cJROrderedCartZnIff3.getFullFillmentOject()) != null) {
                                fulfillmentResponse2 = fullFillmentOject2.getFulfillmentResponse();
                            }
                            lNd998wRjljd6i.yxejkub(strOZ7qYn + "Fulfillment Response - " + fulfillmentResponse2);
                        }
                        ZQB7k.eszJ2B0a.eTQUrp(aAnYcstHOufK);
                    } catch (Throwable unused) {
                    }
                }
                d10 = dDoubleValue3;
            } catch (Exception unused2) {
                p451om.AAnYcst aAnYcstHOufK2 = hOufK(p451om.MY3jR.OS_LAUNCH, N1vNRFSd.PARSING);
                aAnYcstHOufK2.jAM6dcNA("Error while parsing cancellation charges from fulfillment response");
                p451om.LNd998w lNd998wRjljd6i3 = aAnYcstHOufK2.rjljd6i();
                if (lNd998wRjljd6i3 != null) {
                    p451om.LNd998w lNd998wRjljd6i4 = aAnYcstHOufK2.rjljd6i();
                    String strOZ7qYn2 = lNd998wRjljd6i4 != null ? lNd998wRjljd6i4.oZ7qYn() : null;
                    CJROrderedCart cJROrderedCartZnIff4 = znIff();
                    if (cJROrderedCartZnIff4 != null && (fullFillmentOject = cJROrderedCartZnIff4.getFullFillmentOject()) != null) {
                        fulfillmentResponse2 = fullFillmentOject.getFulfillmentResponse();
                    }
                    lNd998wRjljd6i3.yxejkub(strOZ7qYn2 + "Fulfillment Response - " + fulfillmentResponse2);
                }
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcstHOufK2);
                dDoubleValue = 0.0d;
                dDoubleValue2 = 0.0d;
                return new Triple(Double.valueOf(d10), Double.valueOf(dDoubleValue2), Double.valueOf(dDoubleValue));
            }
        } catch (Throwable unused3) {
            dDoubleValue = 0.0d;
            dDoubleValue2 = 0.0d;
        }
        return new Triple(Double.valueOf(d10), Double.valueOf(dDoubleValue2), Double.valueOf(dDoubleValue));
    }

    @Override // p298jm.LNd998w
    public String leZeY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.leZeY(context);
    }

    @Override // p298jm.LNd998w
    public String m7KrVcu(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return this.njNibPNp.m7KrVcu(context, orderedItem);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00da  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:56:0x010d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0113  */
    /* JADX WARN: Code duplicated, block: B:59:0x0120  */
    /* JADX WARN: Code duplicated, block: B:60:0x0125  */
    /* JADX WARN: Code duplicated, block: B:63:0x012a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0133  */
    /* JADX WARN: Code duplicated, block: B:69:0x0144  */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0159  */
    public final void m8rcW6(CJROrderSummary orderSummary) {
        CJROrderSummaryProductDetail productDetail;
        CJROrderSummaryProductDetail productDetail2;
        CJRAttributes attributes;
        CJROrderSummaryProductDetail productDetail3;
        CJRAttributes attributes2;
        CJROrderedCart cJROrderedCart;
        CJROrderSummaryProductDetail productDetail4;
        long categoryId;
        Long lValueOf;
        CJROrderSummaryProductDetail productDetail5;
        CJROrderSummaryProductDetail productDetail6;
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        ahxwvx7();
        ArrayList<CJROrderedCart> orderedCartList = orderSummary.getOrderedCartList();
        if (orderedCartList != null) {
            GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
            HashMap mapPXVfQS = gTMLoader.pXVfQS();
            HashMap mapBaBvqf = gTMLoader.baBvqf();
            HashMap mapF4bPf = gTMLoader.f4bPf();
            Context applicationContext = CJRRechargeUtilities.INSTANCE.getApplicationContext();
            Iterator<T> it2 = orderedCartList.iterator();
            int i10 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                CJROrderedCart cJROrderedCart2 = (CJROrderedCart) next;
                CJROrderSummaryProductDetail productDetail7 = cJROrderedCart2.getProductDetail();
                long verticalId = productDetail7 != null ? productDetail7.getVerticalId() : 0L;
                if (verticalId != 0 && mapPXVfQS != null && mapPXVfQS.containsKey(String.valueOf(verticalId)) && AL02fFI.nyeBEo((String) mapPXVfQS.get(String.valueOf(verticalId)), applicationContext)) {
                    this.mOrderedDeals.add(cJROrderedCart2);
                } else if (verticalId != 0 && mapBaBvqf != null && mapBaBvqf.containsKey(String.valueOf(verticalId)) && AL02fFI.nyeBEo((String) mapBaBvqf.get(String.valueOf(verticalId)), applicationContext)) {
                    this.mOrderedInsurances.add(cJROrderedCart2);
                } else if (verticalId != 0) {
                    Intrinsics.checkNotNull(cJROrderedCart2);
                    if (jcL6PiUV(cJROrderedCart2)) {
                        this.mSubscriptionItems.add(cJROrderedCart2);
                    } else if (verticalId == 0 && mapF4bPf != null && mapF4bPf.containsKey(String.valueOf(verticalId)) && AL02fFI.nyeBEo((String) mapF4bPf.get(String.valueOf(verticalId)), applicationContext)) {
                        this.mIgnoreItems.add(cJROrderedCart2);
                    } else {
                        if (this.mOrderedRechargeItems.size() > 0) {
                            cJROrderedCart = (CJROrderedCart) this.mOrderedRechargeItems.get(0);
                        } else {
                            cJROrderedCart = null;
                        }
                        if (i10 == 0) {
                            this.mOrderedRechargeItems.add(cJROrderedCart2);
                            productDetail4 = cJROrderedCart2.getProductDetail();
                            if (productDetail4 != null) {
                                categoryId = productDetail4.getCategoryId();
                            } else {
                                categoryId = -1;
                            }
                            if (categoryId != -1) {
                                this.mOrderCategoryId = categoryId;
                            }
                            if (orderSummary.getOrderStatus() == 2 || !Intrinsics.areEqual("7", cJROrderedCart2.getItemStatus())) {
                                Intrinsics.checkNotNull(cJROrderedCart2);
                                if (!bsO5Vo(cJROrderedCart2) || bYzRfh(cJROrderedCart2)) {
                                    this.allSuccess = false;
                                    this.allPending = false;
                                } else {
                                    this.allSuccess = false;
                                    this.allFailed = false;
                                }
                            } else {
                                this.allFailed = false;
                                this.allPending = false;
                            }
                        } else {
                            if (cJROrderedCart != null || (productDetail6 = cJROrderedCart.getProductDetail()) == null) {
                                lValueOf = null;
                            } else {
                                lValueOf = Long.valueOf(productDetail6.getCategoryId());
                            }
                            productDetail5 = cJROrderedCart2.getProductDetail();
                            if (Intrinsics.areEqual(lValueOf, productDetail5 != null ? Long.valueOf(productDetail5.getCategoryId()) : null)) {
                                this.mOrderedRechargeItems.add(cJROrderedCart2);
                                productDetail4 = cJROrderedCart2.getProductDetail();
                                if (productDetail4 != null) {
                                    categoryId = productDetail4.getCategoryId();
                                } else {
                                    categoryId = -1;
                                }
                                if (categoryId != -1) {
                                    this.mOrderCategoryId = categoryId;
                                }
                                if (orderSummary.getOrderStatus() == 2) {
                                    Intrinsics.checkNotNull(cJROrderedCart2);
                                    if (bsO5Vo(cJROrderedCart2)) {
                                        this.allSuccess = false;
                                        this.allPending = false;
                                    } else {
                                        this.allSuccess = false;
                                        this.allPending = false;
                                    }
                                } else {
                                    Intrinsics.checkNotNull(cJROrderedCart2);
                                    if (bsO5Vo(cJROrderedCart2)) {
                                        this.allSuccess = false;
                                        this.allPending = false;
                                    } else {
                                        this.allSuccess = false;
                                        this.allPending = false;
                                    }
                                }
                            } else {
                                this.mOrderedOthers.add(cJROrderedCart2);
                            }
                        }
                    }
                } else if (verticalId == 0) {
                    if (this.mOrderedRechargeItems.size() > 0) {
                        cJROrderedCart = (CJROrderedCart) this.mOrderedRechargeItems.get(0);
                    } else {
                        cJROrderedCart = null;
                    }
                    if (i10 == 0) {
                        this.mOrderedRechargeItems.add(cJROrderedCart2);
                        productDetail4 = cJROrderedCart2.getProductDetail();
                        if (productDetail4 != null) {
                            categoryId = productDetail4.getCategoryId();
                        } else {
                            categoryId = -1;
                        }
                        if (categoryId != -1) {
                            this.mOrderCategoryId = categoryId;
                        }
                        if (orderSummary.getOrderStatus() == 2) {
                            Intrinsics.checkNotNull(cJROrderedCart2);
                            if (bsO5Vo(cJROrderedCart2)) {
                                this.allSuccess = false;
                                this.allPending = false;
                            } else {
                                this.allSuccess = false;
                                this.allPending = false;
                            }
                        } else {
                            Intrinsics.checkNotNull(cJROrderedCart2);
                            if (bsO5Vo(cJROrderedCart2)) {
                                this.allSuccess = false;
                                this.allPending = false;
                            } else {
                                this.allSuccess = false;
                                this.allPending = false;
                            }
                        }
                    } else {
                        if (cJROrderedCart != null) {
                            lValueOf = null;
                        } else {
                            lValueOf = null;
                        }
                        productDetail5 = cJROrderedCart2.getProductDetail();
                        if (Intrinsics.areEqual(lValueOf, productDetail5 != null ? Long.valueOf(productDetail5.getCategoryId()) : null)) {
                            this.mOrderedRechargeItems.add(cJROrderedCart2);
                            productDetail4 = cJROrderedCart2.getProductDetail();
                            if (productDetail4 != null) {
                                categoryId = productDetail4.getCategoryId();
                            } else {
                                categoryId = -1;
                            }
                            if (categoryId != -1) {
                                this.mOrderCategoryId = categoryId;
                            }
                            if (orderSummary.getOrderStatus() == 2) {
                                Intrinsics.checkNotNull(cJROrderedCart2);
                                if (bsO5Vo(cJROrderedCart2)) {
                                    this.allSuccess = false;
                                    this.allPending = false;
                                } else {
                                    this.allSuccess = false;
                                    this.allPending = false;
                                }
                            } else {
                                Intrinsics.checkNotNull(cJROrderedCart2);
                                if (bsO5Vo(cJROrderedCart2)) {
                                    this.allSuccess = false;
                                    this.allPending = false;
                                } else {
                                    this.allSuccess = false;
                                    this.allPending = false;
                                }
                            }
                        } else {
                            this.mOrderedOthers.add(cJROrderedCart2);
                        }
                    }
                } else {
                    if (this.mOrderedRechargeItems.size() > 0) {
                        cJROrderedCart = (CJROrderedCart) this.mOrderedRechargeItems.get(0);
                    } else {
                        cJROrderedCart = null;
                    }
                    if (i10 == 0) {
                        this.mOrderedRechargeItems.add(cJROrderedCart2);
                        productDetail4 = cJROrderedCart2.getProductDetail();
                        if (productDetail4 != null) {
                            categoryId = productDetail4.getCategoryId();
                        } else {
                            categoryId = -1;
                        }
                        if (categoryId != -1) {
                            this.mOrderCategoryId = categoryId;
                        }
                        if (orderSummary.getOrderStatus() == 2) {
                            Intrinsics.checkNotNull(cJROrderedCart2);
                            if (bsO5Vo(cJROrderedCart2)) {
                                this.allSuccess = false;
                                this.allPending = false;
                            } else {
                                this.allSuccess = false;
                                this.allPending = false;
                            }
                        } else {
                            Intrinsics.checkNotNull(cJROrderedCart2);
                            if (bsO5Vo(cJROrderedCart2)) {
                                this.allSuccess = false;
                                this.allPending = false;
                            } else {
                                this.allSuccess = false;
                                this.allPending = false;
                            }
                        }
                    } else {
                        if (cJROrderedCart != null) {
                            lValueOf = null;
                        } else {
                            lValueOf = null;
                        }
                        productDetail5 = cJROrderedCart2.getProductDetail();
                        if (Intrinsics.areEqual(lValueOf, productDetail5 != null ? Long.valueOf(productDetail5.getCategoryId()) : null)) {
                            this.mOrderedRechargeItems.add(cJROrderedCart2);
                            productDetail4 = cJROrderedCart2.getProductDetail();
                            if (productDetail4 != null) {
                                categoryId = productDetail4.getCategoryId();
                            } else {
                                categoryId = -1;
                            }
                            if (categoryId != -1) {
                                this.mOrderCategoryId = categoryId;
                            }
                            if (orderSummary.getOrderStatus() == 2) {
                                Intrinsics.checkNotNull(cJROrderedCart2);
                                if (bsO5Vo(cJROrderedCart2)) {
                                    this.allSuccess = false;
                                    this.allPending = false;
                                } else {
                                    this.allSuccess = false;
                                    this.allPending = false;
                                }
                            } else {
                                Intrinsics.checkNotNull(cJROrderedCart2);
                                if (bsO5Vo(cJROrderedCart2)) {
                                    this.allSuccess = false;
                                    this.allPending = false;
                                } else {
                                    this.allSuccess = false;
                                    this.allPending = false;
                                }
                            }
                        } else {
                            this.mOrderedOthers.add(cJROrderedCart2);
                        }
                    }
                }
                i10 = i11;
            }
            CJROrderedCart cJROrderedCartZnIff = znIff();
            String service = (cJROrderedCartZnIff == null || (productDetail3 = cJROrderedCartZnIff.getProductDetail()) == null || (attributes2 = productDetail3.getAttributes()) == null) ? null : attributes2.getService();
            String paytype = (cJROrderedCartZnIff == null || (productDetail2 = cJROrderedCartZnIff.getProductDetail()) == null || (attributes = productDetail2.getAttributes()) == null) ? null : attributes.getPaytype();
            mK94T(yiLiUsMh(service, paytype));
            String strK85yoboL = k85yoboL((cJROrderedCartZnIff == null || (productDetail = cJROrderedCartZnIff.getProductDetail()) == null) ? null : productDetail.getCategoryMap());
            if (strK85yoboL == null) {
                strK85yoboL = fJF5ikJ(service, paytype);
            }
            sgCXktTD(strK85yoboL);
            p451om.AAnYcst aAnYcstN84TFkA9 = p481pm.AAnYcst.eszJ2B0a.n84TFkA9();
            if ((cJROrderedCartZnIff != null ? cJROrderedCartZnIff.getProductDetail() : null) != null) {
                aAnYcstN84TFkA9.mTWLV(String.valueOf(cJROrderedCartZnIff.getProductDetail().getCategoryId()));
                aAnYcstN84TFkA9.bsO5Vo(String.valueOf(cJROrderedCartZnIff.getProductDetail().getId()));
            }
            aAnYcstN84TFkA9.sMxPLer(getScreenName());
            p451om.LNd998w lNd998wRjljd6i = aAnYcstN84TFkA9.rjljd6i();
            if (lNd998wRjljd6i == null) {
                lNd998wRjljd6i = new p451om.LNd998w(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
            }
            lNd998wRjljd6i.uYRSwDm(orderSummary.getId());
            aAnYcstN84TFkA9.n84TFkA9(lNd998wRjljd6i);
        }
        this.orderSummary = orderSummary;
        this.orderSummaryResObservable.onNext(orderSummary);
        CJRRechargeUtilities.INSTANCE.debugLog("ViewModel : initialize");
    }

    @Override // p298jm.Bv3FS
    public void mK94T(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.vo5p9AUA.mK94T(screenName);
    }

    public final List mO2eijT() {
        return this.mOrderedOthers;
    }

    @Override // p298jm.LNd998w
    public String mTWLV() {
        return this.njNibPNp.mTWLV();
    }

    public final void mbqfW(long categoryId) {
        if (categoryId != -1) {
            this.mOrderCategoryId = categoryId;
        }
    }

    /* JADX INFO: renamed from: mdZSo, reason: from getter */
    public final CJRAutomaticSubscriptionCheckModel getAutomaticSubscriptionStatusResponse() {
        return this.automaticSubscriptionStatusResponse;
    }

    public final void mnnFu(CJRAutomaticSubscriptionCheckModel cJRAutomaticSubscriptionCheckModel) {
        this.automaticSubscriptionStatusResponse = cJRAutomaticSubscriptionCheckModel;
    }

    public final void mpAwBV(boolean z10) {
        this.isStoreFrontEventNotify = z10;
    }

    @Override // p298jm.Bv3FS
    public void myMyVU(CJROrderSummary orderSummary) {
        this.vo5p9AUA.myMyVU(orderSummary);
    }

    /* JADX INFO: renamed from: n40GqHTQ, reason: from getter */
    public final AfGFIA getContributionData() {
        return this.contributionData;
    }

    @Override // p298jm.LNd998w
    public String n84TFkA9(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.n84TFkA9(context, rechargeItem);
    }

    @Override // p298jm.LNd998w
    public String nCkWf() {
        return this.njNibPNp.nCkWf();
    }

    @Override // p298jm.LNd998w
    public boolean nZaGFW(IJRPaytmDataModel response, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return this.njNibPNp.nZaGFW(response, orderedItem);
    }

    @Override // p298jm.HicDZW
    public String nyeBEo() {
        return this.layoutRespository.nyeBEo();
    }

    @Override // p298jm.LNd998w
    public String o2Yc6s8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.o2Yc6s8(context);
    }

    /* JADX INFO: renamed from: o8XBpFs, reason: from getter */
    public final boolean getIsInsuranceTnCCallinProgress() {
        return this.isInsuranceTnCCallinProgress;
    }

    @Override // p298jm.JQAVH
    public void oG3PNj(String tag, Ml.JQAVH onSuccess, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.mOrderSummaryDataRepo.oG3PNj(tag, onSuccess, hawkEyeModel);
    }

    @Override // p298jm.LNd998w
    public String oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.oZ7qYn(context);
    }

    @Override // p298jm.LNd998w
    public String oZuW0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.oZuW0(context);
    }

    @Override // p298jm.LNd998w
    public String oqgjooY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.oqgjooY(context);
    }

    @Override // p298jm.LNd998w
    public String osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.osx7Pl0E(context);
    }

    @Override // p298jm.LNd998w
    public String owktvLvb(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return this.njNibPNp.owktvLvb(context, orderedItem);
    }

    @Override // p298jm.LNd998w
    public SpannableString oyaOvpOs(Context context, CJROSActionResponseV2 actionResponse) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.oyaOvpOs(context, actionResponse);
    }

    /* JADX INFO: renamed from: p5ixf7A, reason: from getter */
    public final CJROrderSummary getOrderSummary() {
        return this.orderSummary;
    }

    @Override // p298jm.LNd998w
    public String pGHyP(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.pGHyP(context);
    }

    @Override // p298jm.LNd998w
    public String pIeOLUO0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.pIeOLUO0(context);
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final long getMOrderCategoryId() {
        return this.mOrderCategoryId;
    }

    @Override // p298jm.HicDZW
    public boolean pXVfQS() {
        return this.layoutRespository.pXVfQS();
    }

    public final List pYrsb() {
        return this.mOrderedDeals;
    }

    @Override // p298jm.LNd998w
    public SpannableString pe41HzYS(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.pe41HzYS(context);
    }

    @Override // p298jm.LNd998w
    public Pair pfHToxF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.pfHToxF(context);
    }

    @Override // p298jm.LNd998w
    public String pjLCAo(Context context, CJRRefund refundDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.pjLCAo(context, refundDetail);
    }

    @Override // p298jm.LNd998w
    public String pv6OM(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.pv6OM(context, rechargeItem);
    }

    @Override // p298jm.LNd998w
    public String pwNLHN6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.pwNLHN6(context);
    }

    @Override // p298jm.HicDZW
    public void q1ORKN(CJROrderSummaryViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.layoutRespository.q1ORKN(viewModel);
    }

    public final void q621agW(Ml.LNd998w listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CJROrderedCart cJROrderedCartZnIff = znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        if (TextUtils.isEmpty(cJROrderedCartZnIff.getRechargeNumber())) {
            return;
        }
        CJROrderSummarySubscription subscription = cJROrderedCartZnIff.getSubscription();
        if (subscription == null || !subscription.getIsApplicable()) {
            listener.aXYSYCVY(false);
            return;
        }
        listener.aXYSYCVY(true);
        CJRAutomaticSubscriptionCheckModel cJRAutomaticSubscriptionCheckModel = this.automaticSubscriptionStatusResponse;
        if (cJRAutomaticSubscriptionCheckModel != null) {
            Intrinsics.checkNotNull(cJRAutomaticSubscriptionCheckModel);
            aaT6EaG(cJRAutomaticSubscriptionCheckModel, listener);
        } else {
            MY3jR mY3jR = new MY3jR(listener, this);
            String rechargeNumber = cJROrderedCartZnIff.getRechargeNumber();
            Intrinsics.checkNotNullExpressionValue(rechargeNumber, "getRechargeNumber(...)");
            wsnPLH("check_subscription", mY3jR, rechargeNumber, p481pm.AAnYcst.eszJ2B0a.rtsRj());
        }
    }

    @Override // p298jm.Bv3FS
    public void qCP0O(String action, String label, String label2, String label3) {
        this.vo5p9AUA.qCP0O(action, label, label2, label3);
    }

    @Override // p298jm.LNd998w
    public String qLLw0g(String responsePaymentBank, String responsePaymentMethod, Context context) {
        Intrinsics.checkNotNullParameter(responsePaymentMethod, "responsePaymentMethod");
        return this.njNibPNp.qLLw0g(responsePaymentBank, responsePaymentMethod, context);
    }

    @Override // p298jm.LNd998w
    public String qTUhfZ(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.qTUhfZ(context, rechargeItem);
    }

    @Override // p298jm.HicDZW
    public String r1Qlf() {
        return this.layoutRespository.r1Qlf();
    }

    @Override // p298jm.LNd998w
    public String r5PETn(Context context, CJRTransactionDetails transactionDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transactionDetail, "transactionDetail");
        return this.njNibPNp.r5PETn(context, transactionDetail);
    }

    @Override // p298jm.JQAVH
    public void rCZ0V(String tag, Ml.JQAVH onSuccess, String url, String productMasterNumber, String productMasterId, String rechargeMasterPrice, CJROrderedCart masterProduct, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(productMasterNumber, "productMasterNumber");
        Intrinsics.checkNotNullParameter(productMasterId, "productMasterId");
        Intrinsics.checkNotNullParameter(rechargeMasterPrice, "rechargeMasterPrice");
        Intrinsics.checkNotNullParameter(masterProduct, "masterProduct");
        this.mOrderSummaryDataRepo.rCZ0V(tag, onSuccess, url, productMasterNumber, productMasterId, rechargeMasterPrice, masterProduct, hawkEyeModel);
    }

    @Override // p298jm.HicDZW
    public String rD35B() {
        return this.layoutRespository.rD35B();
    }

    @Override // p298jm.LNd998w
    public String rE2D9ww(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return this.njNibPNp.rE2D9ww(context, orderedItem);
    }

    public final List rGuJugJ() {
        return this.mSubscriptionItems;
    }

    @Override // p298jm.LNd998w
    public String rJCQt16(CJROSActionResponseV2 actionResponse) {
        return this.njNibPNp.rJCQt16(actionResponse);
    }

    /* JADX INFO: renamed from: rJZoEBN, reason: from getter */
    public final boolean getAllFailed() {
        return this.allFailed;
    }

    /* JADX INFO: renamed from: rOicYIrx, reason: from getter */
    public final HashMap getRegisteredBroadcastReceivers() {
        return this.registeredBroadcastReceivers;
    }

    @Override // p298jm.LNd998w
    public String rjljd6i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.rjljd6i(context);
    }

    @Override // p298jm.LNd998w
    public String rrOpSI(Context context, CJROrderedCart rechargeItem, CJROSActionResponseV2 tapActionRes) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.rrOpSI(context, rechargeItem, tapActionRes);
    }

    @Override // p298jm.LNd998w
    public String rxiMtKDl(Context context, CJRTransactionDetails transactionDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transactionDetail, "transactionDetail");
        return this.njNibPNp.rxiMtKDl(context, transactionDetail);
    }

    @Override // p298jm.LNd998w
    public String sMxPLer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.sMxPLer(context);
    }

    @Override // p298jm.Bv3FS
    public void sVizei(String action, HashMap labelMap) {
        Intrinsics.checkNotNullParameter(labelMap, "labelMap");
        this.vo5p9AUA.sVizei(action, labelMap);
    }

    @Override // p298jm.Bv3FS
    public void sendOpenScreenEvent(Context context, String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.vo5p9AUA.sendOpenScreenEvent(context, screenName);
    }

    @Override // p298jm.Bv3FS
    public void sgCXktTD(String categoryName) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        this.vo5p9AUA.sgCXktTD(categoryName);
    }

    @Override // p298jm.LNd998w
    public SpannableString sgXstV(Context context, boolean isFromStorefront, CJROrderedCart rechargeItem, boolean showItemDetailsOnly) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.sgXstV(context, isFromStorefront, rechargeItem, showItemDetailsOnly);
    }

    @Override // p298jm.LNd998w
    public List supclA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.supclA(context);
    }

    @Override // p298jm.LNd998w
    public String sxIF4R1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.sxIF4R1(context);
    }

    public final List t6NhO2() {
        return this.mIgnoreItems;
    }

    @Override // p298jm.LNd998w
    public String tF6en9aP(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.tF6en9aP(context);
    }

    @Override // p298jm.LNd998w
    public String tLvuDX9(Context context, CJRTransactionDetails transactionDetail, CJRRefund refundDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transactionDetail, "transactionDetail");
        Intrinsics.checkNotNullParameter(refundDetail, "refundDetail");
        return this.njNibPNp.tLvuDX9(context, transactionDetail, refundDetail);
    }

    @Override // p298jm.LNd998w
    public String tV9jQB5(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.tV9jQB5(context);
    }

    /* JADX INFO: renamed from: uGNMI, reason: from getter */
    public final boolean getIsFromPostPaymentScreen() {
        return this.isFromPostPaymentScreen;
    }

    @Override // p298jm.LNd998w
    public ArrayList uTIfLNK0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.uTIfLNK0(context);
    }

    @Override // p298jm.LNd998w
    public void uYRSwDm(CJROrderSummary orderSummary) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        this.njNibPNp.uYRSwDm(orderSummary);
    }

    public final long ueK9oLv() {
        double d10 = this.retryCount;
        this.retryCount = 1.0d + d10;
        return ((long) Math.pow(2.0d, d10)) * ((long) 1000);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0054  */
    /* JADX WARN: Code duplicated, block: B:8:0x0046  */
    public final String vY04b(CJROrderedCart orderedCart, boolean repeat, boolean repeatAmount, boolean redirectToChat) {
        Rl.AAnYcst aAnYcstOyaOvpOs;
        Rl.AAnYcst aAnYcstOyaOvpOs2;
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        StringBuilder sb2 = new StringBuilder();
        CJROrderSummaryProductDetail productDetail = orderedCart.getProductDetail();
        if (productDetail != null) {
            String strValueOf = String.valueOf(AL02fFI.oyaOvpOs(productDetail.getCategoryId()));
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            String dataUrlForCategoryId = cJRRechargeUtilities.getCategoryIdUrl().get(strValueOf);
            String urlTypeForCategoryId = cJRRechargeUtilities.getCategoryIdUrlType().get(strValueOf);
            if (TextUtils.isEmpty(dataUrlForCategoryId)) {
                aAnYcstOyaOvpOs = GTMLoader.eszJ2B0a.oyaOvpOs();
                if (aAnYcstOyaOvpOs != null) {
                    dataUrlForCategoryId = (String) ItX6BnZf.eszJ2B0a.zDWsfFRp().get(strValueOf);
                } else {
                    dataUrlForCategoryId = (String) ItX6BnZf.eszJ2B0a.zDWsfFRp().get(strValueOf);
                }
            } else {
                Intrinsics.checkNotNull(dataUrlForCategoryId);
                if (StringsKt.contains$default((CharSequence) dataUrlForCategoryId, (CharSequence) "buyInsuranceEnabled", false, 2, (Object) null)) {
                    aAnYcstOyaOvpOs = GTMLoader.eszJ2B0a.oyaOvpOs();
                    if (aAnYcstOyaOvpOs != null || (dataUrlForCategoryId = aAnYcstOyaOvpOs.getDataUrlForCategoryId(strValueOf)) == null) {
                        dataUrlForCategoryId = (String) ItX6BnZf.eszJ2B0a.zDWsfFRp().get(strValueOf);
                    }
                }
            }
            if (TextUtils.isEmpty(urlTypeForCategoryId) && ((aAnYcstOyaOvpOs2 = GTMLoader.eszJ2B0a.oyaOvpOs()) == null || (urlTypeForCategoryId = aAnYcstOyaOvpOs2.getUrlTypeForCategoryId(strValueOf)) == null)) {
                urlTypeForCategoryId = (String) ItX6BnZf.eszJ2B0a.ivfTYNl().get(strValueOf);
            }
            String service = orderedCart.getProductDetail().getAttributes() != null ? orderedCart.getProductDetail().getAttributes().getService() : null;
            if (!TextUtils.isEmpty(dataUrlForCategoryId) && !TextUtils.isEmpty(urlTypeForCategoryId) && productDetail.getId() >= 0) {
                HashMap map = new HashMap();
                map.putAll(orderedCart.getRechargeConfiguration());
                map.put("product_id", String.valueOf(productDetail.getId()));
                sb2.append("paytmmp://" + urlTypeForCategoryId + SFMiYa.DEEPLINK_APPEND_URL + dataUrlForCategoryId);
                if (!TextUtils.isEmpty(service)) {
                    sb2.append("$title=" + service);
                }
                if (repeat) {
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        String str2 = (String) entry.getValue();
                        if (!StringsKt.equals("price", str, true) || repeatAmount) {
                            sb2.append("&" + str + SFMiYa.EQUAL_TO + str2);
                        }
                    }
                    if (redirectToChat) {
                        sb2.append("&redirectToChat=" + redirectToChat);
                    }
                }
            }
        }
        return new String(sb2);
    }

    /* JADX INFO: renamed from: vZ7b2, reason: from getter */
    public final p175fm.AAnYcst getMOrderSummaryDataRepo() {
        return this.mOrderSummaryDataRepo;
    }

    /* JADX INFO: renamed from: vtWRdB6, reason: from getter */
    public final ArrayList getRegisteredActionReadyBroadcastReceivers() {
        return this.registeredActionReadyBroadcastReceivers;
    }

    @Override // p298jm.LNd998w
    public boolean wZvYQ() {
        return this.njNibPNp.wZvYQ();
    }

    public void wsnPLH(String tag, Ml.JQAVH onSuccess, String rechargeNumber, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(rechargeNumber, "rechargeNumber");
        this.mOrderSummaryDataRepo.ivfTYNl(tag, onSuccess, rechargeNumber, hawkEyeModel);
    }

    @Override // p298jm.HicDZW
    public boolean wtGiK9b() {
        return this.layoutRespository.wtGiK9b();
    }

    @Override // p298jm.LNd998w
    public String wzitIAJ8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.wzitIAJ8(context);
    }

    @Override // p298jm.LNd998w
    public String xAepMXB(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.xAepMXB(context, rechargeItem);
    }

    /* JADX INFO: renamed from: xaBTL6e, reason: from getter */
    public final AfGFIA getPersonalInsuranceTnC() {
        return this.personalInsuranceTnC;
    }

    @Override // p298jm.LNd998w
    public String yRR2N(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.yRR2N(context);
    }

    @Override // p298jm.LNd998w
    public boolean yRhi0ouT(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return this.njNibPNp.yRhi0ouT(context, orderedItem);
    }

    @Override // p298jm.LNd998w
    public String ydGaB1bU(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.ydGaB1bU(context);
    }

    @Override // p298jm.LNd998w
    public String yeAakhkZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.yeAakhkZ(context);
    }

    public final void ygu2r(boolean z10) {
        this.requestedForRecentsRefresh = z10;
    }

    @Override // p298jm.Bv3FS
    public String yiLiUsMh(String service, String paytype) {
        return this.vo5p9AUA.yiLiUsMh(service, paytype);
    }

    @Override // p298jm.LNd998w
    public String yxejkub(CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return this.njNibPNp.yxejkub(orderedItem);
    }

    @Override // p298jm.LNd998w
    public Pair z3luKc(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.z3luKc(context);
    }

    @Override // p298jm.LNd998w
    public String zPJpxWz(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.zPJpxWz(context, rechargeItem);
    }

    public final List zY0gbzI() {
        ArrayList<CJROrderSummaryPayment> paymentInfo;
        ArrayList<CJROrderSummaryPayment> paymentInfo2;
        if (this.mPaymentDetails == null) {
            CJROrderSummary cJROrderSummary = this.orderSummary;
            ArrayList arrayList = new ArrayList((cJROrderSummary == null || (paymentInfo2 = cJROrderSummary.getPaymentInfo()) == null) ? 0 : paymentInfo2.size());
            this.mPaymentDetails = arrayList;
            Intrinsics.checkNotNull(arrayList, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.common.entity.shopping.CJROrderSummaryPayment>");
            CJROrderSummary cJROrderSummary2 = this.orderSummary;
            if (cJROrderSummary2 != null && (paymentInfo = cJROrderSummary2.getPaymentInfo()) != null) {
                for (CJROrderSummaryPayment cJROrderSummaryPayment : paymentInfo) {
                    if (!TextUtils.isEmpty(cJROrderSummaryPayment.getPaymentMethod())) {
                        arrayList.add(cJROrderSummaryPayment);
                    }
                }
            }
        }
        ArrayList arrayList2 = this.mPaymentDetails;
        Intrinsics.checkNotNull(arrayList2);
        return arrayList2;
    }

    @Override // p298jm.LNd998w
    public String zgyCN88q(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.zgyCN88q(context);
    }

    @Override // p298jm.LNd998w
    public String zlPyDfl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.njNibPNp.zlPyDfl(context);
    }

    public final CJROrderedCart znIff() {
        CJROrderedCart cJROrderedCart = this.mMainRechargeItem;
        if (cJROrderedCart != null) {
            return cJROrderedCart;
        }
        CJROrderedCart cJROrderedCart2 = null;
        Object obj = null;
        Object obj2 = null;
        Object obj3 = null;
        if (this.mOrderedRechargeItems.size() != 0) {
            if (this.mOrderedRechargeItems.size() == 1 || getAllSuccess()) {
                cJROrderedCart2 = (CJROrderedCart) this.mOrderedRechargeItems.get(0);
            } else if (eGN7m5()) {
                for (Object obj4 : this.mOrderedRechargeItems) {
                    CJROrderedCart cJROrderedCart3 = (CJROrderedCart) obj4;
                    if (!Intrinsics.areEqual(cJROrderedCart3.getItemStatus(), "7") && !bYzRfh(cJROrderedCart3) && !bsO5Vo(cJROrderedCart3)) {
                        obj = obj4;
                        break;
                    }
                }
                cJROrderedCart2 = (CJROrderedCart) obj;
            } else if (kwniG()) {
                for (Object obj5 : this.mOrderedRechargeItems) {
                    if (Intrinsics.areEqual(((CJROrderedCart) obj5).getItemStatus(), "7")) {
                        obj2 = obj5;
                        break;
                    }
                }
                cJROrderedCart2 = (CJROrderedCart) obj2;
            } else {
                for (Object obj6 : this.mOrderedRechargeItems) {
                    CJROrderedCart cJROrderedCart4 = (CJROrderedCart) obj6;
                    if (!Intrinsics.areEqual(cJROrderedCart4.getItemStatus(), "7") && !bYzRfh(cJROrderedCart4)) {
                        obj3 = obj6;
                        break;
                    }
                }
                cJROrderedCart2 = (CJROrderedCart) obj3;
                if (cJROrderedCart2 == null) {
                    Object obj7 = this.mOrderedRechargeItems.get(0);
                    Intrinsics.checkNotNullExpressionValue(obj7, "get(...)");
                    cJROrderedCart2 = (CJROrderedCart) obj7;
                }
            }
        }
        this.mMainRechargeItem = cJROrderedCart2;
        return cJROrderedCart2;
    }

    /* JADX INFO: renamed from: zqwV0, reason: from getter */
    public final boolean getIsStoreFrontEventNotify() {
        return this.isStoreFrontEventNotify;
    }

    @Override // p298jm.LNd998w
    public String aNB31q(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, dmEsJK.rQNRyBSIUO);
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return this.njNibPNp.aNB31q(context, rechargeItem);
    }
}
