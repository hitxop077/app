package net.one97.paytm.recharge.ordersummary.activity;

import Ml.GU39Hcg;
import Ml.JQAVH;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.FtRxP0tp;
import androidx.lifecycle.RkdvoZ;
import com.pairip.VMRunner;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;
import net.one97.paytm.common.entity.recharge.v2.CJRProductAttributes;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.common.entity.shopping.CJRFullFillmentObject;
import net.one97.paytm.common.entity.shopping.CJROrderList;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.common.utils.CJRRecentsLazyLoader;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.common.utils.HicDZW;
import net.one97.paytm.recharge.common.utils.QChIE25g;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.model.CJRContributionData;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJRInstantRefundWidget;
import net.one97.paytm.recharge.widgets.utils.CJREmptyBroadcastReceiver;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONObject;
import p237hm.AL02fFI;
import p237hm.I1KGSb0S;
import p237hm.VI3TfJlk;
import p298jm.Bv3FS;
import p298jm.Gyx10a;
import p298jm.Lx1jI;
import p298jm.VVpVRy;
import p360lm.RFQ3AA8;
import p360lm.W7Cnq5;
import p451om.AAnYcst;
import p451om.LNd998w;
import p497q7.ItX6BnZf;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002á\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001f\u0010\u001cJ\r\u0010 \u001a\u00020\u0012¢\u0006\u0004\b \u0010\bJ\r\u0010!\u001a\u00020\u0012¢\u0006\u0004\b!\u0010\bJ\u000f\u0010\"\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\"\u0010\bJ\u000f\u0010#\u001a\u00020\u0012H\u0014¢\u0006\u0004\b#\u0010\bJ\u0017\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0012¢\u0006\u0004\b'\u0010\bJ\u0017\u0010)\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u0019H\u0014¢\u0006\u0004\b)\u0010\u001cJ\u0017\u0010+\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u0002H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u00101\u001a\u00020\u00122\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b3\u0010\u0014J\r\u00104\u001a\u00020\u000b¢\u0006\u0004\b4\u0010\u000fJ\u0015\u00107\u001a\u00020\u00122\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\u00122\u0006\u00106\u001a\u000205¢\u0006\u0004\b9\u00108J\r\u0010:\u001a\u00020\u0012¢\u0006\u0004\b:\u0010\bJ7\u0010?\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010;\u001a\u00020\u000b2\u0016\b\u0002\u0010>\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020=\u0018\u00010<¢\u0006\u0004\b?\u0010@J'\u0010D\u001a\u00020\u00122\u0006\u0010A\u001a\u00020-2\u0006\u0010B\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u0019H\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0012H\u0004¢\u0006\u0004\bF\u0010\bJ/\u0010L\u001a\u00020\u00122\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u000bH\u0016¢\u0006\u0004\bL\u0010MJ\u0015\u0010O\u001a\u00020\u00122\u0006\u0010N\u001a\u00020-¢\u0006\u0004\bO\u0010PJ)\u0010T\u001a\u00020\u00122\u0006\u0010Q\u001a\u0002052\u0006\u0010R\u001a\u0002052\b\u0010S\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\bT\u0010UJ)\u0010V\u001a\u00020\u000b2\u0006\u0010Q\u001a\u0002052\u0006\u0010R\u001a\u0002052\b\u0010S\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u0012H\u0004¢\u0006\u0004\bX\u0010\bJ-\u0010\\\u001a\u00020\u00122\b\u0010Y\u001a\u0004\u0018\u00010-2\b\u0010\u0011\u001a\u0004\u0018\u00010Z2\b\u00100\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u0012H\u0014¢\u0006\u0004\b^\u0010\bJ=\u0010b\u001a\u00020\u00122\u0006\u0010Y\u001a\u00020-2\u0006\u0010_\u001a\u0002052\b\u0010\u0011\u001a\u0004\u0018\u00010Z2\b\u0010a\u001a\u0004\u0018\u00010`2\b\u00100\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\u0012H\u0016¢\u0006\u0004\bd\u0010\bJ\u000f\u0010e\u001a\u00020\u0012H\u0016¢\u0006\u0004\be\u0010\bJ#\u0010i\u001a\u00020\u00122\b\u0010g\u001a\u0004\u0018\u00010f2\b\u0010h\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bi\u0010jJ\u001f\u0010n\u001a\u00020=2\u0006\u0010k\u001a\u00020\u000b2\u0006\u0010m\u001a\u00020lH\u0016¢\u0006\u0004\bn\u0010oJ#\u0010r\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010-2\b\u0010q\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\br\u0010sJ-\u0010w\u001a\u00020\u00122\b\u0010t\u001a\u0004\u0018\u00010-2\b\u0010u\u001a\u0004\u0018\u00010-2\b\u0010v\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bw\u0010xJ\u000f\u0010z\u001a\u00020yH\u0016¢\u0006\u0004\bz\u0010{J\u001e\u0010\u007f\u001a\u0006\u0012\u0002\b\u00030~2\b\u0010}\u001a\u0004\u0018\u00010|H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u000f\u0010$\u001a\u00020\u0012H\u0016¢\u0006\u0004\b$\u0010\bJ\u0011\u0010\u0081\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0081\u0001\u0010\bJ\u0019\u0010\u0082\u0001\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0082\u0001\u0010&J\u0012\u0010\u0083\u0001\u001a\u00020-H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0012\u0010\u0085\u0001\u001a\u00020-H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0084\u0001J\u0012\u0010\u0086\u0001\u001a\u00020-H\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0084\u0001J\u0011\u0010\u0087\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0087\u0001\u0010\bJ\u0011\u0010\u0088\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0088\u0001\u0010\bJ\u0011\u0010\u0089\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0089\u0001\u0010\bJ\u0011\u0010\u008a\u0001\u001a\u00020\u0012H\u0014¢\u0006\u0005\b\u008a\u0001\u0010\bJ\u0011\u0010\u008b\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u008b\u0001\u0010\bR\u0019\u0010\u008e\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0019\u0010\u0090\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008d\u0001R\u001a\u0010*\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R,\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R+\u0010¡\u0001\u001a\u0004\u0018\u00010|8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R'\u0010¥\u0001\u001a\u00020\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\b¢\u0001\u0010\u008d\u0001\u001a\u0005\b£\u0001\u0010\u000f\"\u0005\b¤\u0001\u0010&R(\u0010«\u0001\u001a\u00020y8\u0004@\u0004X\u0084.¢\u0006\u0017\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0005\b¨\u0001\u0010{\"\u0006\b©\u0001\u0010ª\u0001R)\u0010.\u001a\u0004\u0018\u00010-8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010\u0084\u0001\"\u0005\b¯\u0001\u0010PR'\u0010³\u0001\u001a\u00020\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\b°\u0001\u0010\u008d\u0001\u001a\u0005\b±\u0001\u0010\u000f\"\u0005\b²\u0001\u0010&R(\u0010¹\u0001\u001a\u0002058\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0005\b¸\u0001\u00108R&\u0010T\u001a\u00020\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\bº\u0001\u0010\u008d\u0001\u001a\u0005\b»\u0001\u0010\u000f\"\u0005\b¼\u0001\u0010&R,\u0010Ä\u0001\u001a\u0005\u0018\u00010½\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¾\u0001\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001R)\u0010Ë\u0001\u001a\u00030Å\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b1\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R,\u0010Ó\u0001\u001a\u0005\u0018\u00010Ì\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001R'\u0010×\u0001\u001a\u00020\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\bÔ\u0001\u0010\u008d\u0001\u001a\u0005\bÕ\u0001\u0010\u000f\"\u0005\bÖ\u0001\u0010&R\u0019\u0010Ù\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010\u008d\u0001R\u001b\u0010Ü\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u0019\u0010Þ\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010\u008d\u0001R\u0019\u0010à\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010\u008d\u0001¨\u0006â\u0001"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/activity/AJRechargeOrderSummaryActivity;", "Lnet/one97/paytm/recharge/ordersummary/activity/CJRBaseOrderSummaryActivity;", "Ljm/Lx1jI;", "Ljm/Gyx10a;", "Ljm/VVpVRy;", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRInstantRefundWidget$LNd998w;", "LMl/JQAVH;", "<init>", "()V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "xcLzV", "(Landroid/content/Intent;)Z", "v8p4FNN", "()Z", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "response", "", "d2pAT", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)V", "isFromBackPress", "isActivityRecreate", "aYNvW", "(ZZ)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onNewIntent", "(Landroid/content/Intent;)V", "uvpAZ", "j22Ow9vN", "idA9qq", "onStart", "onResume", "show", "qTUhfZ", "(Z)V", "sKXAQ1t", "outState", "onSaveInstanceState", "onSummaryListener", "zigsCJW", "(Ljm/Lx1jI;)V", "", "orderId", "Lom/AAnYcst;", "hawkEyeModel", "tEbMphw", "(Ljava/lang/String;Lom/AAnYcst;)V", "vtWRdB6", "dJso1", "", "visibility", "jbJcSKo", "(I)V", "pnM8H", "jLPNJQ", "shouldShowStoreFront", "", "Landroid/view/View;", "sharedElementMap", "kZTVc", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;ZLjava/util/Map;)V", "fName", "addToBackStack", "args", "asrpyB", "(Ljava/lang/String;ZLandroid/os/Bundle;)V", "fl0uGCpi", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedList", "repeat", "repeatAmount", "redirectToChat", "qfNLGfG", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;ZZZ)V", "deeplink", "b1ifR025", "(Ljava/lang/String;)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "data", "onActivityResult", "(IILandroid/content/Intent;)V", "qOG2riO", "(IILandroid/content/Intent;)Z", "pShAnnp", Item.KEY_TAG, "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "sisiEl", "(Ljava/lang/String;Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/lang/Object;)V", "onStop", "status", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "pz7TsV", "(Ljava/lang/String;ILcom/paytm/network/model/IJRPaytmDataModel;Lcom/paytm/network/model/NetworkCustomError;Ljava/lang/Object;)V", "x7Pg0Y", "gYrer6", "Landroid/content/Context;", "context", "message", "showProgressDialog", "(Landroid/content/Context;Ljava/lang/String;)V", "enable", "Landroid/view/View$OnClickListener;", "clickListener", "t6NhO2", "(ZLandroid/view/View$OnClickListener;)Landroid/view/View;", "sharedMessage", "sharedView", "jwHWK", "(Ljava/lang/String;Landroid/view/View;)V", "subject", "shareText", SFMiYa.KEY_CONTACT_IMAGEURL, "sgXstV", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "baBvqf", "()Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "rechargeCart", "Ljava/lang/Class;", "jjhZYMmG", "(Lnet/one97/paytm/common/entity/CJRRechargeCart;)Ljava/lang/Class;", "dismiss", "aB0u11", "vuQglJb", "()Ljava/lang/String;", "wF4dOnYr", "fUgw8K", "onBackPressed", "finish", "eexffCIX", "onDestroy", "onLowMemory", "lw3QOa", "Z", "isOrderHistory", "qLTwSRg", "enableProgressBar", "kEFka3", "Ljm/Lx1jI;", "Lnet/one97/paytm/recharge/common/utils/HicDZW;", "nhkrxQ", "Lnet/one97/paytm/recharge/common/utils/HicDZW;", "getMShareActionHandler", "()Lnet/one97/paytm/recharge/common/utils/HicDZW;", "setMShareActionHandler", "(Lnet/one97/paytm/recharge/common/utils/HicDZW;)V", "mShareActionHandler", "gzG2nSGx", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "getMRechargeCart", "()Lnet/one97/paytm/common/entity/CJRRechargeCart;", "setMRechargeCart", "(Lnet/one97/paytm/common/entity/CJRRechargeCart;)V", "mRechargeCart", "aunfN", "getMIsActivityRecreated", "setMIsActivityRecreated", "mIsActivityRecreated", "lxTJQA", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "v5dmPkk", "lCjgB6Qn", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;)V", "viewModel", "c7YX1WU9", "Ljava/lang/String;", "getOrderId", "setOrderId", "unpHX", "getShowItemDetailsOnly", "setShowItemDetailsOnly", "showItemDetailsOnly", "jac3rpKK", "I", "getMAuthErrorCount", "()I", "setMAuthErrorCount", "mAuthErrorCount", "egwiL", "getOnActivityResult", "setOnActivityResult", "Lq7/ItX6BnZf;", "hPPIn", "Lq7/ItX6BnZf;", "getAuthErrorBottomSheet", "()Lq7/ItX6BnZf;", "setAuthErrorBottomSheet", "(Lq7/ItX6BnZf;)V", "authErrorBottomSheet", "Lnet/one97/paytm/recharge/ordersummary/activity/AJRechargeOrderSummaryActivity$MY3jR;", "Lnet/one97/paytm/recharge/ordersummary/activity/AJRechargeOrderSummaryActivity$MY3jR;", "getOnTempActivityResult", "()Lnet/one97/paytm/recharge/ordersummary/activity/AJRechargeOrderSummaryActivity$MY3jR;", "setOnTempActivityResult", "(Lnet/one97/paytm/recharge/ordersummary/activity/AJRechargeOrderSummaryActivity$MY3jR;)V", "onTempActivityResult", "Llm/RFQ3AA8;", "vzUOf", "Llm/RFQ3AA8;", "e6J7pX", "()Llm/RFQ3AA8;", "setMRepeatRetryOrderHandler", "(Llm/RFQ3AA8;)V", "mRepeatRetryOrderHandler", "tsE7SX", "getBlockInitialMyOrderAPICallOnPreSuccess", "setBlockInitialMyOrderAPICallOnPreSuccess", "blockInitialMyOrderAPICallOnPreSuccess", "rNBr2J6", "isRetryActionPerformed", "gWHlGdCk", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "osResToBeProcessed", "mmRtg", "osRequestToBeProcessed", "iAc5tE", "isOnStop", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class AJRechargeOrderSummaryActivity extends CJRBaseOrderSummaryActivity implements VVpVRy, JQAVH, Gyx10a, CJRInstantRefundWidget.LNd998w, Lx1jI {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public boolean mIsActivityRecreated;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public String orderId;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public boolean onActivityResult;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public CJROrderSummary osResToBeProcessed;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public CJRRechargeCart mRechargeCart;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public ItX6BnZf authErrorBottomSheet;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public boolean isOnStop;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public int mAuthErrorCount;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public Lx1jI onSummaryListener;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public boolean isOrderHistory;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public boolean osRequestToBeProcessed;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public HicDZW mShareActionHandler;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public boolean enableProgressBar;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public boolean isRetryActionPerformed;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public MY3jR onTempActivityResult = new MY3jR(-1, -1, null);

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public boolean blockInitialMyOrderAPICallOnPreSuccess;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public boolean showItemDetailsOnly;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public RFQ3AA8 mRepeatRetryOrderHandler;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final Intent eLbhX59K;
        public final int eszJ2B0a;

        public MY3jR(int i10, int i11, Intent intent) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = intent;
        }

        public final int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final int eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
        }

        public final Intent eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31;
            Intent intent = this.eLbhX59K;
            return iHashCode + (intent == null ? 0 : intent.hashCode());
        }

        public String toString() {
            return "TempActivityResult(resultCode=" + this.eszJ2B0a + ", requestCode=" + this.aXYSYCVY + ", data=" + this.eLbhX59K + ")";
        }
    }

    public static final void cVesuPTl(AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity, View view) {
        aJRechargeOrderSummaryActivity.finish();
    }

    public static /* synthetic */ void jMJwZ(AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity, CJROrderSummary cJROrderSummary, boolean z10, Map map, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflateSuccess");
        }
        if ((i10 & 4) != 0) {
            map = null;
        }
        aJRechargeOrderSummaryActivity.kZTVc(cJROrderSummary, z10, map);
    }

    public static final void nQhc4EwB(AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity, View view) {
        aJRechargeOrderSummaryActivity.onBackPressed();
    }

    public static /* synthetic */ void pWVfDNv(AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unregisterActionBroadcastReceivers");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        aJRechargeOrderSummaryActivity.aYNvW(z10, z11);
    }

    private final boolean v8p4FNN() {
        String stringExtra = getIntent().getStringExtra("From");
        if (TextUtils.isEmpty(stringExtra)) {
            return false;
        }
        return StringsKt.equals(stringExtra, SFMiYa.PAYTM_AUTOMATIC, true) | StringsKt.equals(stringExtra, "Payment", true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void x1WJE9FH(Ref.ObjectRef objectRef, AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity, View view) {
        ((Yl.SFMiYa) objectRef.element).catQJwg();
        if (TextUtils.isEmpty(aJRechargeOrderSummaryActivity.orderId)) {
            aJRechargeOrderSummaryActivity.idA9qq();
            return;
        }
        aJRechargeOrderSummaryActivity.isRetryActionPerformed = true;
        AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
        LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.zPJpxWz("OS_LAUNCH_NETWORK_RETRY");
        }
        LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.q1ORKN("UNDEFINED");
        }
        String str = aJRechargeOrderSummaryActivity.orderId;
        Intrinsics.checkNotNull(str);
        aJRechargeOrderSummaryActivity.tEbMphw(str, aAnYcstRtsRj);
    }

    @Override // p298jm.Gyx10a
    public void aB0u11(boolean show) {
        findViewById(net.one97.paytm.recharge.VVpVRy.bottom_navigation).setVisibility(show ? 0 : 8);
    }

    public final void aYNvW(boolean isFromBackPress, boolean isActivityRecreate) {
        if (isFromBackPress) {
            p481pm.AAnYcst.eszJ2B0a.dUI84("onReceivedBroadcast : Activity onBackPressed");
        }
        if (isActivityRecreate) {
            p481pm.AAnYcst.eszJ2B0a.dUI84("onReceivedBroadcast : Activity onReCreated");
        }
        aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(this);
        Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY, "getInstance(...)");
        Set<Map.Entry> setEntrySet = v5dmPkk().getRegisteredBroadcastReceivers().entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            p481pm.AAnYcst.eszJ2B0a.dUI84("onReceivedBroadcast : Activity : unregister Broadcast-Receiver for actionType -> " + entry.getKey());
            mY3jRAXYSYCVY.osx7Pl0E((BroadcastReceiver) entry.getValue());
        }
        Iterator it2 = v5dmPkk().getRegisteredActionReadyBroadcastReceivers().iterator();
        while (it2.hasNext()) {
            mY3jRAXYSYCVY.osx7Pl0E((CJREmptyBroadcastReceiver) it2.next());
        }
        p481pm.AAnYcst.eszJ2B0a.dUI84("onReceivedBroadcast : Activity : cleared receivers list from view-model");
        v5dmPkk().getRegisteredBroadcastReceivers().clear();
        v5dmPkk().getRegisteredActionReadyBroadcastReceivers().clear();
    }

    @Override // p298jm.Gyx10a
    public void asrpyB(String fName, boolean addToBackStack, Bundle args) {
        Intrinsics.checkNotNullParameter(fName, "fName");
        Intrinsics.checkNotNullParameter(args, "args");
        CJROrderedCart cJROrderedCartZnIff = v5dmPkk().znIff();
        CJRRechargeUtilities.INSTANCE.debugLog(AJRechargeOrderSummaryActivity.class.getName() + " : inflateFragment : Status " + (cJROrderedCartZnIff != null ? cJROrderedCartZnIff.getItemStatus() : null));
        args.putString("From", getIntent().getStringExtra("From"));
        if (getIntent().hasExtra(SFMiYa.INTENT_EXTRA_CHAT_ACTION)) {
            args.putString(SFMiYa.INTENT_EXTRA_CHAT_ACTION, getIntent().getStringExtra(SFMiYa.INTENT_EXTRA_CHAT_ACTION));
            getIntent().removeExtra(SFMiYa.INTENT_EXTRA_CHAT_ACTION);
        }
        UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        if (addToBackStack) {
            uvR31TdRtsRj.eLbhX59K(net.one97.paytm.recharge.VVpVRy.container, Fragment.instantiate(this, fName, args), fName);
            uvR31TdRtsRj.oZ7qYn(fName);
        } else {
            for (Fragment fragment : getSupportFragmentManager().oG3PNj()) {
                UvR31Td uvR31TdRtsRj2 = getSupportFragmentManager().rtsRj();
                Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj2, "beginTransaction(...)");
                uvR31TdRtsRj2.rtsRj(fragment);
                uvR31TdRtsRj2.qLLw0g();
            }
            uvR31TdRtsRj.eLbhX59K(net.one97.paytm.recharge.VVpVRy.container, Fragment.instantiate(this, fName, args), fName);
        }
        uvR31TdRtsRj.qLLw0g();
    }

    public final void b1ifR025(String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        RFQ3AA8 rfq3aa8 = this.mRepeatRetryOrderHandler;
        if (rfq3aa8 != null) {
            rfq3aa8.zPJpxWz(deeplink);
        }
    }

    @Override // p298jm.Gyx10a
    public CJROrderSummaryViewModel baBvqf() {
        return v5dmPkk();
    }

    public final void d2pAT(CJROrderSummary response) {
        Fragment fragmentYRhi0ouT;
        if (v5dmPkk().wtGiK9b() && (fragmentYRhi0ouT = getSupportFragmentManager().yRhi0ouT(net.one97.paytm.recharge.VVpVRy.container)) != null && !(fragmentYRhi0ouT instanceof Yl.SFMiYa)) {
            CJRRechargeUtilities.INSTANCE.debugLog("AJRechargeOrderSummaryActivity inflatePreSuccess already inflated");
            return;
        }
        CJRRechargeUtilities.INSTANCE.debugLog("AJRechargeOrderSummaryActivity inflatePreSuccess new inflate");
        Bundle bundle = new Bundle();
        bundle.putString("From", getIntent().getStringExtra("From"));
        if (response != null) {
            bundle.putSerializable(SFMiYa.EXTRA_ORDERED_ITEM, response);
        } else {
            Serializable serializableExtra = getIntent().getSerializableExtra(SFMiYa.INTENT_CART);
            CJRRechargeCart cJRRechargeCart = serializableExtra instanceof CJRRechargeCart ? (CJRRechargeCart) serializableExtra : null;
            this.mRechargeCart = cJRRechargeCart;
            bundle.putSerializable(SFMiYa.INTENT_CART, cJRRechargeCart);
        }
        for (Fragment fragment : getSupportFragmentManager().oG3PNj()) {
            UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            uvR31TdRtsRj.rtsRj(fragment);
            uvR31TdRtsRj.qLLw0g();
        }
        getSupportFragmentManager().rtsRj().aXYSYCVY(net.one97.paytm.recharge.VVpVRy.container, Fragment.instantiate(this, fUgw8K(), bundle)).qLLw0g();
    }

    /* JADX INFO: renamed from: dJso1, reason: from getter */
    public final boolean getShowItemDetailsOnly() {
        return this.showItemDetailsOnly;
    }

    @Override // net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity, net.one97.paytm.DuA2vx
    public void dismiss() {
        View viewFindViewById = findViewById(net.one97.paytm.recharge.VVpVRy.lyt_progress_cst);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ExtensionsKt.eszJ2B0a(viewFindViewById);
    }

    /* JADX INFO: renamed from: e6J7pX, reason: from getter */
    public final RFQ3AA8 getMRepeatRetryOrderHandler() {
        return this.mRepeatRetryOrderHandler;
    }

    @Override // net.one97.paytm.recharge.ordersummary.widget.CJRInstantRefundWidget.LNd998w
    public void eexffCIX() {
        Fragment fragmentYRhi0ouT = getSupportFragmentManager().yRhi0ouT(net.one97.paytm.recharge.VVpVRy.container);
        if (fragmentYRhi0ouT == null || !(fragmentYRhi0ouT instanceof VI3TfJlk)) {
            return;
        }
        ((VI3TfJlk) fragmentYRhi0ouT).eexffCIX();
    }

    public String fUgw8K() {
        String name = I1KGSb0S.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // android.app.Activity
    public void finish() {
        String itemStatus;
        String string;
        if (StringsKt.equals("chatHistoryOpenOrderSummary", getIntent().getAction(), true)) {
            Intent intent = new Intent("os_action_order_state_changed");
            CJROrderedCart cJROrderedCartZnIff = v5dmPkk().znIff();
            String str = "";
            if (cJROrderedCartZnIff == null || (itemStatus = cJROrderedCartZnIff.getItemStatus()) == null) {
                itemStatus = "";
            }
            intent.putExtra(SFMiYa.EXTRA_INTENT_ORDER_STATUS, itemStatus);
            CJROrderSummary cJROrderSummaryP5ixf7A = v5dmPkk().getOrderSummary();
            if (cJROrderSummaryP5ixf7A != null && (string = Integer.valueOf(cJROrderSummaryP5ixf7A.getOrderStatus()).toString()) != null) {
                str = string;
            }
            intent.putExtra("orderPaymentStatus", str);
            Unit unit = Unit.INSTANCE;
            setResult(10004, intent);
        }
        super.finish();
    }

    public final void fl0uGCpi() {
        String string = getString(net.one97.paytm.recharge.Gyx10a.message_error_data_display);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(net.one97.paytm.recharge.Gyx10a.error_title_auth_failure);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (this.authErrorBottomSheet == null) {
            this.authErrorBottomSheet = new ItX6BnZf();
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(string2)) {
                bundle.putString("error_title", string2);
            }
            if (!TextUtils.isEmpty(string)) {
                bundle.putString("error_desc", string);
                ItX6BnZf itX6BnZf = this.authErrorBottomSheet;
                Intrinsics.checkNotNull(itX6BnZf);
                itX6BnZf.setArguments(bundle);
                ItX6BnZf itX6BnZf2 = this.authErrorBottomSheet;
                Intrinsics.checkNotNull(itX6BnZf2);
                itX6BnZf2.setCancelable(false);
                ItX6BnZf itX6BnZf3 = this.authErrorBottomSheet;
                Intrinsics.checkNotNull(itX6BnZf3);
                itX6BnZf3.wPmIc(new View.OnClickListener() { // from class: cm.AAnYcst
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AJRechargeOrderSummaryActivity.cVesuPTl(this.njNibPNp, view);
                    }
                });
            }
        }
        try {
            if (isFinishing()) {
                return;
            }
            ItX6BnZf itX6BnZf4 = this.authErrorBottomSheet;
            Intrinsics.checkNotNull(itX6BnZf4);
            itX6BnZf4.show(getSupportFragmentManager(), "Error sheet");
        } catch (IllegalStateException unused) {
            CJRRechargeUtilities.INSTANCE.debugLog("MyOrder Auth Error dialog not shown, illegal state");
            finish();
        }
    }

    public void gYrer6() {
        super.removeProgressDialog();
        this.enableProgressBar = true;
    }

    public final void idA9qq() {
        dUMDR3(null, true);
    }

    public final void j22Ow9vN() {
        if (TextUtils.isEmpty(this.orderId)) {
            idA9qq();
            return;
        }
        AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
        LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.zPJpxWz("OS_LAUNCH");
        }
        LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.q1ORKN("UNDEFINED");
        }
        String str = this.orderId;
        Intrinsics.checkNotNull(str);
        tEbMphw(str, aAnYcstRtsRj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r2v5, types: [T, Yl.SFMiYa] */
    public final void jLPNJQ() {
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        cJRRechargeUtilities.debugLog("inflateNoInternetLayout");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? IQPti = getSupportFragmentManager().iQPti(Yl.SFMiYa.xINpNt2d);
        objectRef.element = IQPti;
        if (IQPti != 0) {
            cJRRechargeUtilities.debugLog("inflateNoInternetLayout: stopProceedAnimation");
            T t10 = objectRef.element;
            Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type net.one97.paytm.recharge.metro.fragment.FJROfflineDataDisplayFragment");
            ((Yl.SFMiYa) t10).fNlKEW8();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(SFMiYa.KEY_TYPE, Yl.SFMiYa.pz7TsV);
        Fragment fragmentInstantiate = Fragment.instantiate(this, Yl.SFMiYa.class.getName(), bundle);
        Intrinsics.checkNotNull(fragmentInstantiate, "null cannot be cast to non-null type net.one97.paytm.recharge.metro.fragment.FJROfflineDataDisplayFragment");
        ?? r10 = (Yl.SFMiYa) fragmentInstantiate;
        objectRef.element = r10;
        r10.ekiPo(new View.OnClickListener() { // from class: cm.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AJRechargeOrderSummaryActivity.x1WJE9FH(objectRef, this, view);
            }
        });
        cJRRechargeUtilities.debugLog("inflateNoInternetLayout: beginTransaction");
        getSupportFragmentManager().rtsRj().eLbhX59K(net.one97.paytm.recharge.VVpVRy.container, (Fragment) objectRef.element, Yl.SFMiYa.xINpNt2d).oZ7qYn(Yl.SFMiYa.xINpNt2d).qLLw0g();
        cJRRechargeUtilities.debugLog("inflateNoInternetLayout: commitAllowingStateLoss");
    }

    public final void jbJcSKo(int visibility) {
        View viewFindViewById = findViewById(net.one97.paytm.recharge.VVpVRy.textView52);
        if (viewFindViewById == null) {
            viewFindViewById = null;
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(visibility);
        }
    }

    @Override // net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity
    public Class jjhZYMmG(CJRRechargeCart rechargeCart) {
        return AJRechargeOrderSummaryActivity.class;
    }

    @Override // p298jm.VVpVRy
    public void jwHWK(String sharedMessage, View sharedView) {
        HicDZW hicDZW = this.mShareActionHandler;
        if (hicDZW != null) {
            hicDZW.uYRSwDm(this, sharedMessage, sharedView);
        }
    }

    public final void kZTVc(CJROrderSummary response, boolean shouldShowStoreFront, Map sharedElementMap) {
        CJRFullFillmentObject fullFillmentOject;
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        ArrayList<CJROrderedCart> orderedCartList;
        if (v5dmPkk().getIsFromPostPaymentScreen() && !v5dmPkk().getRequestedForRecentsRefresh()) {
            v5dmPkk().ygu2r(true);
            CJRRecentsLazyLoader.Companion mY3jR = CJRRecentsLazyLoader.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            mY3jR.eszJ2B0a(applicationContext);
        }
        if (!v5dmPkk().wtGiK9b()) {
            aB0u11(true);
        }
        if (v5dmPkk().getIsFromPostPaymentScreen() || GTMLoader.eszJ2B0a.k85yoboL()) {
            try {
                CJROrderedCart cJROrderedCartZnIff = v5dmPkk().znIff();
                if (cJROrderedCartZnIff == null) {
                    cJROrderedCartZnIff = (response == null || (orderedCartList = response.getOrderedCartList()) == null) ? null : orderedCartList.get(0);
                }
                Kl.MY3jR mY3jR2 = new Kl.MY3jR((cJROrderedCartZnIff == null || (productDetail = cJROrderedCartZnIff.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null) ? null : attributes.getService());
                JSONObject fullFillment = (cJROrderedCartZnIff == null || (fullFillmentOject = cJROrderedCartZnIff.getFullFillmentOject()) == null) ? null : fullFillmentOject.getFullFillment();
                String strOptString = fullFillment != null ? fullFillment.optString("reminderID", "") : null;
                if (strOptString != null && strOptString.length() != 0) {
                    mY3jR2.aXYSYCVY(EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_REMINDER_REMOVE_ITEM.INSTANCE, null, null, strOptString, null, null, 54, null));
                }
                mY3jR2.aXYSYCVY(EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_WIDGET_REFRESH.INSTANCE, null, null, null, null, null, 62, null));
                mY3jR2.zDWsfFRp();
            } catch (Throwable unused) {
            }
        }
        String strWF4dOnYr = shouldShowStoreFront ? wF4dOnYr() : vuQglJb();
        if (getSupportFragmentManager().iQPti(strWF4dOnYr) != null) {
            CJRRechargeUtilities.INSTANCE.debugLog("AJRechargeOrderSummaryActivity inflateSuccess already inflated");
            return;
        }
        CJRRechargeUtilities.INSTANCE.debugLog("AJRechargeOrderSummaryActivity inflateSuccess new inflate");
        Bundle bundle = new Bundle();
        bundle.putString("From", getIntent().getStringExtra("From"));
        bundle.putSerializable(SFMiYa.EXTRA_ORDERED_ITEM, response);
        bundle.putString(SFMiYa.KEY_STORE_FRONT_URL, GTMLoader.eszJ2B0a.iQPti());
        Fragment fragmentInstantiate = Fragment.instantiate(this, strWF4dOnYr, bundle);
        Intrinsics.checkNotNullExpressionValue(fragmentInstantiate, "instantiate(...)");
        UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        if (v5dmPkk().getIsFromPostPaymentScreen() && !shouldShowStoreFront) {
            v5dmPkk().wtGiK9b();
        }
        if (sharedElementMap != null) {
            for (Map.Entry entry : sharedElementMap.entrySet()) {
                uvR31TdRtsRj.eTQUrp(true);
                try {
                    uvR31TdRtsRj.dUI84((View) entry.getValue(), (String) entry.getKey());
                } catch (Throwable unused2) {
                }
            }
        }
        for (Fragment fragment : getSupportFragmentManager().oG3PNj()) {
            UvR31Td uvR31TdRtsRj2 = getSupportFragmentManager().rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj2, "beginTransaction(...)");
            uvR31TdRtsRj2.rtsRj(fragment);
            uvR31TdRtsRj2.qLLw0g();
        }
        uvR31TdRtsRj.eLbhX59K(net.one97.paytm.recharge.VVpVRy.container, fragmentInstantiate, strWF4dOnYr);
        uvR31TdRtsRj.qLLw0g();
    }

    public final void lCjgB6Qn(CJROrderSummaryViewModel cJROrderSummaryViewModel) {
        Intrinsics.checkNotNullParameter(cJROrderSummaryViewModel, "<set-?>");
        this.viewModel = cJROrderSummaryViewModel;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == HicDZW.osx7Pl0E.aXYSYCVY()) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Fragment fragmentYRhi0ouT = supportFragmentManager != null ? supportFragmentManager.yRhi0ouT(net.one97.paytm.recharge.VVpVRy.container) : null;
            if (fragmentYRhi0ouT instanceof AL02fFI) {
                ((AL02fFI) fragmentYRhi0ouT).cAStK();
            }
            dismiss();
        }
        this.onTempActivityResult = new MY3jR(resultCode, requestCode, data);
        this.onActivityResult = true;
    }

    @Override // net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        RkdvoZ rkdvoZYRhi0ouT = getSupportFragmentManager().yRhi0ouT(net.one97.paytm.recharge.VVpVRy.container);
        if ((rkdvoZYRhi0ouT instanceof GU39Hcg) && ((GU39Hcg) rkdvoZYRhi0ouT).onBackPressed()) {
            return;
        }
        if (StringsKt.equals(SFMiYa.METRO_TICKET_CANCELLED_ORDER_SUMMARY, getMFrom(), true)) {
            pLwVUFgf("Payment");
        }
        if (!this.showItemDetailsOnly) {
            Bv3FS.MY3jR.eszJ2B0a(v5dmPkk(), "back_button_clicked", "pos", null, null, 12, null);
            pWVfDNv(this, true, false, 2, null);
            super.onBackPressed();
        } else {
            HashMap mapQLLw0g = W7Cnq5.eszJ2B0a.qLLw0g();
            TypeIntrinsics.asMutableMap(mapQLLw0g).remove(getIntent().getStringExtra("item_id"));
            finish();
        }
    }

    @Override // net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity, net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        VMRunner.invoke("fQWn5mWXbnI3KaeG", new Object[]{this, savedInstanceState});
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        LNd998w lNd998wRjljd6i;
        pWVfDNv(this, false, false, 3, null);
        super.onDestroy();
        if (!this.showItemDetailsOnly && (lNd998wRjljd6i = p481pm.AAnYcst.eszJ2B0a.n84TFkA9().rjljd6i()) != null) {
            lNd998wRjljd6i.uYRSwDm(null);
        }
        this.osResToBeProcessed = null;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        CJRRechargeUtilities.INSTANCE.debugLog("Activity-OS-Recreate : onLowMemory");
        super.onLowMemory();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        cJRRechargeUtilities.debugLog("AJRechargeOrderSummaryActivity onNewIntent start");
        super.onNewIntent(intent);
        this.showItemDetailsOnly = false;
        if (intent.hasExtra("recharge.component.name")) {
            boolean zXcLzV = xcLzV(intent);
            this.showItemDetailsOnly = zXcLzV;
            if (!zXcLzV) {
                finish();
                return;
            }
            String stringExtra = intent.getStringExtra("recharge.component.name");
            if (stringExtra != null && stringExtra.length() != 0) {
                Bundle bundleExtra = intent.getBundleExtra("recharge.component.args");
                if (bundleExtra == null) {
                    bundleExtra = new Bundle();
                }
                asrpyB(stringExtra, true, bundleExtra);
            }
        }
        if (p497q7.Lx1jI.jU0WYe(getApplicationContext(), GTMLoader.eszJ2B0a.eszJ2B0a())) {
            showWrongSettingsDialog();
        }
        cJRRechargeUtilities.debugLog("AJRechargeOrderSummaryActivity onNewIntent end");
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeLowerBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.onActivityResult) {
            this.onActivityResult = false;
            qOG2riO(this.onTempActivityResult.aXYSYCVY(), this.onTempActivityResult.eLbhX59K(), this.onTempActivityResult.eszJ2B0a());
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (getIntent().getExtras() != null) {
            outState.putBundle(SFMiYa.KEY_EXTRA_PARAMS, getIntent().getExtras());
        }
        outState.putSerializable("Order_summary", getMOrderSummary());
        super.onSaveInstanceState(outState);
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        CJRRechargeUtilities.INSTANCE.debugLog("OS in Foreground State");
        this.isOnStop = false;
        super.onStart();
        if (!this.osRequestToBeProcessed || this.osResToBeProcessed == null) {
            return;
        }
        this.osRequestToBeProcessed = false;
        pShAnnp();
        CJROrderSummary cJROrderSummary = this.osResToBeProcessed;
        Intrinsics.checkNotNull(cJROrderSummary);
        rIHX3(cJROrderSummary);
        this.osResToBeProcessed = null;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        CJRRechargeUtilities.INSTANCE.debugLog("OS in Background State");
        this.isOnStop = true;
        super.onStop();
    }

    public final void pShAnnp() {
        try {
            Fragment fragmentIQPti = getSupportFragmentManager().iQPti(Yl.SFMiYa.xINpNt2d);
            if (fragmentIQPti == null || !fragmentIQPti.isAdded()) {
                return;
            }
            CJRRechargeUtilities.INSTANCE.debugLog("removeNoInternetFragment");
            ((Yl.SFMiYa) fragmentIQPti).fNlKEW8();
            getSupportFragmentManager().fJF5ikJ();
        } catch (Exception e10) {
            CJRRechargeUtilities.INSTANCE.debugLog("Remove NoInternetFragment onStart : " + e10.getMessage());
        }
    }

    public final void pnM8H(int visibility) {
        View viewFindViewById = findViewById(net.one97.paytm.recharge.VVpVRy.home);
        ImageView imageView = viewFindViewById instanceof ImageView ? (ImageView) viewFindViewById : null;
        if (imageView != null) {
            imageView.setVisibility(visibility);
        }
    }

    @Override // net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity, net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, Ml.JQAVH
    public void pz7TsV(String tag, int status, IJRPaytmDataModel response, NetworkCustomError error, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(tag, "fetch_total_contribution")) {
            v5dmPkk().getContributionData().setValue(new p451om.RFQ3AA8(tag, null));
            if (hawkEyeModel instanceof AAnYcst) {
                ZQB7k.eszJ2B0a.eTQUrp((AAnYcst) hawkEyeModel);
                return;
            }
            return;
        }
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        cJRRechargeUtilities.debugLog("handleErrorCode: called Tag: " + tag + " error: " + error);
        if (error instanceof QChIE25g) {
            pShAnnp();
            unpHX();
            return;
        }
        if (error instanceof net.one97.paytm.recharge.common.utils.RFQ3AA8) {
            pShAnnp();
            if (TextUtils.isEmpty(this.orderId)) {
                idA9qq();
                return;
            }
            GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
            String str = this.orderId;
            Intrinsics.checkNotNull(str);
            String strKOOHmYh = gTMLoader.kOOHmYh(str);
            if (strKOOHmYh == null) {
                strKOOHmYh = "";
            }
            String str2 = this.orderId;
            Intrinsics.checkNotNull(str2);
            pJRO5(strKOOHmYh, str2);
            return;
        }
        if (error instanceof net.one97.paytm.recharge.common.utils.UvR31Td) {
            if (isFinishing()) {
                return;
            }
            jLPNJQ();
            return;
        }
        pShAnnp();
        if (!cJRRechargeUtilities.isAuthError(error)) {
            cJRRechargeUtilities.debugLog("super handleErrorCode: called Tag: " + tag + " error: " + error);
            super.pz7TsV(tag, status, response, error, hawkEyeModel);
            return;
        }
        this.mAuthErrorCount++;
        cJRRechargeUtilities.debugLog("CJRRechargeUtilities.handleError: called Tag: " + tag + " error: " + error);
        cJRRechargeUtilities.handleError(tag, this, null, error, true, W7Cnq5.eszJ2B0a.zPJpxWz(), null);
    }

    public boolean qOG2riO(int requestCode, int resultCode, Intent data) {
        W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
        if (requestCode != mY3jR.zPJpxWz()) {
            return false;
        }
        if (resultCode != -1 || this.mAuthErrorCount >= mY3jR.ivfTYNl()) {
            fl0uGCpi();
            return true;
        }
        if (TextUtils.isEmpty(this.orderId)) {
            idA9qq();
            return true;
        }
        AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
        LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.zPJpxWz("OS_LAUNCH_AUTH_RETRY");
        }
        LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.q1ORKN("UNDEFINED");
        }
        String str = this.orderId;
        Intrinsics.checkNotNull(str);
        tEbMphw(str, aAnYcstRtsRj);
        return true;
    }

    @Override // p298jm.Gyx10a
    public void qTUhfZ(boolean show) {
        findViewById(net.one97.paytm.recharge.VVpVRy.progress_bar).setVisibility(show ? 0 : 8);
    }

    @Override // net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity
    public void qfNLGfG(CJROrderedCart orderedList, boolean repeat, boolean repeatAmount, boolean redirectToChat) {
        Intrinsics.checkNotNullParameter(orderedList, "orderedList");
        RFQ3AA8 rfq3aa8 = this.mRepeatRetryOrderHandler;
        if (rfq3aa8 != null) {
            rfq3aa8.zDWsfFRp(orderedList, repeat, repeatAmount, redirectToChat);
        }
    }

    public final void sKXAQ1t() {
        if (!v5dmPkk().getIsFromPostPaymentScreen()) {
            this.isOrderHistory = true;
            qTUhfZ(true);
            pnM8H(0);
        } else {
            if (this.mIsActivityRecreated) {
                return;
            }
            this.blockInitialMyOrderAPICallOnPreSuccess = true;
            d2pAT(null);
        }
    }

    @Override // p298jm.VVpVRy
    public void sgXstV(String subject, String shareText, String imageUrl) {
        HicDZW hicDZW = this.mShareActionHandler;
        if (hicDZW != null) {
            hicDZW.mTWLV(this, subject, shareText, imageUrl);
        }
    }

    @Override // net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity, net.one97.paytm.DuA2vx
    public void show() {
        View viewFindViewById = findViewById(net.one97.paytm.recharge.VVpVRy.lyt_progress_cst);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ExtensionsKt.qLLw0g(viewFindViewById);
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity
    public void showProgressDialog(Context context, String message) {
        if (this.enableProgressBar) {
            super.showProgressDialog(context, message);
        }
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, Ml.JQAVH
    public void sisiEl(String tag, IJRPaytmDataModel response, Object hawkEyeModel) {
        if (Intrinsics.areEqual(tag, "fetch_total_contribution")) {
            if (response instanceof CJRContributionData) {
                v5dmPkk().getContributionData().setValue(new p451om.RFQ3AA8(tag, response));
                return;
            } else {
                v5dmPkk().getContributionData().setValue(new p451om.RFQ3AA8(tag, null));
                return;
            }
        }
        if (!(response instanceof CJROrderSummary)) {
            if (response instanceof CJRFrequentOrderList) {
                CJRRechargeUtilities.INSTANCE.setFrequentOrderList((CJRFrequentOrderList) response);
                return;
            } else {
                super.sisiEl(tag, response, hawkEyeModel);
                return;
            }
        }
        CJRRechargeUtilities.INSTANCE.debugLog("onApiSuccess");
        if (this.isOnStop) {
            this.osResToBeProcessed = (CJROrderSummary) response;
            this.osRequestToBeProcessed = true;
        } else {
            pShAnnp();
            rIHX3((CJROrderSummary) response);
        }
    }

    @Override // p298jm.VVpVRy
    public View t6NhO2(boolean enable, View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        TextView textView = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.share);
        if (textView != null) {
            textView.setVisibility(enable ? 0 : 8);
        }
        if (textView != null) {
            textView.setOnClickListener(clickListener);
        }
        Intrinsics.checkNotNull(textView);
        return textView;
    }

    @Override // net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity
    public void tEbMphw(String orderId, AAnYcst hawkEyeModel) {
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity;
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(hawkEyeModel, "hawkEyeModel");
        if (this.blockInitialMyOrderAPICallOnPreSuccess) {
            return;
        }
        CJRRechargeUtilities.INSTANCE.debugLog("Post: fetchOrderSummaryFromNetwork: " + orderId);
        if (v5dmPkk().wtGiK9b()) {
            aJRechargeOrderSummaryActivity = this;
            v5dmPkk().cn2fu("fetch_order_detail", orderId, "", aJRechargeOrderSummaryActivity, hawkEyeModel);
        } else {
            aJRechargeOrderSummaryActivity = this;
            super.tEbMphw(orderId, hawkEyeModel);
        }
        aJRechargeOrderSummaryActivity.isRetryActionPerformed = false;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a5  */
    public final void uvpAZ(Bundle savedInstanceState) {
        long j10;
        long j11;
        CJROrderSummary cJROrderSummary;
        CJROrderSummary cJROrderSummary2;
        long id2;
        long j12;
        String str;
        CJRProductAttributes cJRProductAttributes;
        CJRProductAttributes cJRProductAttributes2;
        CJRCart cart;
        ArrayList<CJRCartProduct> cartItems;
        String productId;
        String verticalId;
        Map<String, String> configurationList;
        String str2;
        ArrayList<CJRCartProduct> cartItems2;
        Serializable serializableExtra = getIntent().getSerializableExtra(SFMiYa.INTENT_CART);
        CJRRechargeCart cJRRechargeCart = serializableExtra instanceof CJRRechargeCart ? (CJRRechargeCart) serializableExtra : null;
        String str3 = "";
        if (cJRRechargeCart != null) {
            CJRCart cart2 = cJRRechargeCart.getCart();
            CJRCartProduct cJRCartProduct = (cart2 == null || (cartItems2 = cart2.getCartItems()) == null) ? null : (CJRCartProduct) CollectionsKt.first((List) cartItems2);
            if (cJRCartProduct != null && (configurationList = cJRCartProduct.getConfigurationList()) != null && (str2 = configurationList.get(Qq2TyU2J.aXYSYCVY)) != null) {
                str3 = str2;
            }
            j10 = (cJRCartProduct == null || (verticalId = cJRCartProduct.getVerticalId()) == null) ? -1L : Long.parseLong(verticalId);
            j11 = (cJRCartProduct == null || (productId = cJRCartProduct.getProductId()) == null) ? -1L : Long.parseLong(productId);
        } else {
            j10 = -1;
            j11 = -1;
        }
        Serializable serializableExtra2 = getIntent().getSerializableExtra("recharge.os.history.item");
        CJROrderList cJROrderList = serializableExtra2 instanceof CJROrderList ? (CJROrderList) serializableExtra2 : null;
        if (cJROrderList != null) {
            W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
            String strValueOf = String.valueOf(mY3jR.eLbhX59K(cJROrderList));
            long jRtsRj = mY3jR.rtsRj(cJROrderList);
            long jQ1ORKN = mY3jR.q1ORKN(cJROrderList);
            str3 = strValueOf;
            j10 = jRtsRj;
            j11 = jQ1ORKN;
        }
        if (savedInstanceState != null && savedInstanceState.containsKey("Order_summary")) {
            Object obj = savedInstanceState.get("Order_summary");
            if (obj instanceof CJROrderSummary) {
                cJROrderSummary2 = (CJROrderSummary) obj;
            } else {
                cJROrderSummary2 = null;
            }
            cJROrderSummary = cJROrderSummary2;
        } else if (getIntent().hasExtra("Order_summary")) {
            Serializable serializableExtra3 = getIntent().getSerializableExtra("Order_summary");
            if (serializableExtra3 instanceof CJROrderSummary) {
                cJROrderSummary2 = (CJROrderSummary) serializableExtra3;
            } else {
                cJROrderSummary2 = null;
            }
            cJROrderSummary = cJROrderSummary2;
        } else {
            cJROrderSummary = null;
        }
        if (cJROrderSummary != null) {
            CJROrderSummaryProductDetail productDetail = cJROrderSummary.getOrderedCartList().get(0).getProductDetail();
            String strValueOf2 = String.valueOf(productDetail.getCategoryId());
            long verticalId2 = productDetail.getVerticalId();
            id2 = productDetail.getId();
            j12 = verticalId2;
            str = strValueOf2;
        } else {
            id2 = j11;
            j12 = j10;
            str = str3;
        }
        lCjgB6Qn((CJROrderSummaryViewModel) FtRxP0tp.zDWsfFRp(this, new p145em.MY3jR(v8p4FNN(), cJRRechargeCart, Dl.AAnYcst.zDWsfFRp(this), W7Cnq5.eszJ2B0a.zDWsfFRp(this, str, j12, id2))).eszJ2B0a(CJROrderSummaryViewModel.class));
        v5dmPkk().mbqfW(TextUtils.isEmpty(str) ? -1L : Long.parseLong(str));
        net.one97.paytm.recharge.common.utils.ItX6BnZf.eszJ2B0a.zPJpxWz(null);
        if (getIntent().hasExtra("Order_summary")) {
            getIntent().removeExtra("Order_summary");
        }
        if (cJROrderSummary == null || savedInstanceState == null || !savedInstanceState.containsKey("Order_summary")) {
            CJRCartProduct cJRCartProduct2 = (cJRRechargeCart == null || (cart = cJRRechargeCart.getCart()) == null || (cartItems = cart.getCartItems()) == null) ? null : (CJRCartProduct) CollectionsKt.first((List) cartItems);
            String service = (cJRCartProduct2 == null || (cJRProductAttributes2 = cJRCartProduct2.getmProductAttrubutes()) == null) ? null : cJRProductAttributes2.getService();
            String paytype = (cJRCartProduct2 == null || (cJRProductAttributes = cJRCartProduct2.getmProductAttrubutes()) == null) ? null : cJRProductAttributes.getPaytype();
            v5dmPkk().mK94T(v5dmPkk().yiLiUsMh(service, paytype));
            CJROrderSummaryViewModel cJROrderSummaryViewModelV5dmPkk = v5dmPkk();
            String strK85yoboL = v5dmPkk().k85yoboL(cJRCartProduct2 != null ? cJRCartProduct2.getCategoryMap() : null);
            if (strK85yoboL == null) {
                strK85yoboL = v5dmPkk().fJF5ikJ(service, paytype);
            }
            cJROrderSummaryViewModelV5dmPkk.sgCXktTD(strK85yoboL);
        } else {
            lMYBjm1Z(cJROrderSummary);
            v5dmPkk().m8rcW6(cJROrderSummary);
        }
        if (str == null || str.length() == 0 || Long.parseLong(str) <= 0) {
            CJRRechargeUtilities.INSTANCE.debugLog("os-activity : default category-id");
        }
        v5dmPkk().sendOpenScreenEvent(this, v5dmPkk().getScreenName());
        p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
        AAnYcst aAnYcstN84TFkA9 = aAnYcst.n84TFkA9();
        String strIvfTYNl = aAnYcstN84TFkA9.ivfTYNl();
        if (strIvfTYNl != null) {
            str = strIvfTYNl;
        }
        aAnYcstN84TFkA9.mTWLV(str);
        String strZPJpxWz = aAnYcstN84TFkA9.zPJpxWz();
        if (strZPJpxWz == null) {
            strZPJpxWz = String.valueOf(id2);
        }
        aAnYcstN84TFkA9.bsO5Vo(strZPJpxWz);
        aAnYcstN84TFkA9.sMxPLer(v5dmPkk().getScreenName());
        LNd998w lNd998wRjljd6i = aAnYcstN84TFkA9.rjljd6i();
        if (lNd998wRjljd6i == null) {
            lNd998wRjljd6i = new LNd998w(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
        }
        lNd998wRjljd6i.uYRSwDm(this.orderId);
        lNd998wRjljd6i.dUI84().push("POST_PAYMENT:" + v8p4FNN());
        lNd998wRjljd6i.dUI84().push("FROM:" + getIntent().getStringExtra("From"));
        aAnYcstN84TFkA9.n84TFkA9(lNd998wRjljd6i);
        if (GTMLoader.eszJ2B0a.gGesuy64().contains(Long.valueOf(id2))) {
            v5dmPkk().getContributionData().setValue(new p451om.RFQ3AA8("tag.contribution.data.request.loader", null));
            v5dmPkk().oG3PNj("fetch_total_contribution", this, aAnYcst.rtsRj());
        }
    }

    public final CJROrderSummaryViewModel v5dmPkk() {
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
        if (cJROrderSummaryViewModel != null) {
            return cJROrderSummaryViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity, p298jm.Lx1jI
    public void vtWRdB6(CJROrderSummary response) {
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity;
        Intrinsics.checkNotNullParameter(response, "response");
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        cJRRechargeUtilities.debugLog("onOrderSummaryLoaded: callback at activity " + AJRechargeOrderSummaryActivity.class.getName());
        super.vtWRdB6(response);
        v5dmPkk().m8rcW6(response);
        if (this.isOrderHistory || getAfterCancelRecharge()) {
            if (getAfterCancelRecharge()) {
                rVVCuD(false);
            }
            getIntent().putExtra("From", "Order_history");
            if (2 == response.getOrderStatus() && v5dmPkk().getAllSuccess() && !v5dmPkk().wtGiK9b()) {
                aJRechargeOrderSummaryActivity = this;
                jMJwZ(aJRechargeOrderSummaryActivity, getMOrderSummary(), v5dmPkk().cSo0B(), null, 4, null);
            } else {
                aJRechargeOrderSummaryActivity = this;
                d2pAT(response);
            }
        } else {
            aJRechargeOrderSummaryActivity = this;
        }
        cJRRechargeUtilities.debugLog("onOrderSummaryLoaded: passing callback to requesting fragment");
        Lx1jI lx1jI = aJRechargeOrderSummaryActivity.onSummaryListener;
        if (lx1jI != null) {
            lx1jI.vtWRdB6(response);
        }
        aJRechargeOrderSummaryActivity.onSummaryListener = null;
    }

    public String vuQglJb() {
        return v5dmPkk().nyeBEo();
    }

    public String wF4dOnYr() {
        return v5dmPkk().r1Qlf();
    }

    @Override // p298jm.Lx1jI
    public void x7Pg0Y() {
        jMJwZ(this, getMOrderSummary(), v5dmPkk().cSo0B(), null, 4, null);
    }

    public final boolean xcLzV(Intent intent) {
        CJROrderSummaryViewModel cJROrderSummaryViewModel;
        String stringExtra = intent.getStringExtra("recharge.component.name");
        String stringExtra2 = intent.getStringExtra("item_id");
        if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(stringExtra2) || (cJROrderSummaryViewModel = (CJROrderSummaryViewModel) W7Cnq5.eszJ2B0a.qLLw0g().get(stringExtra2)) == null) {
            CJRRechargeUtilities.INSTANCE.debugLog("AJRechargeOrderSummaryActivity cannot start item-details: ViewModel required");
            return false;
        }
        lCjgB6Qn(cJROrderSummaryViewModel);
        return true;
    }

    @Override // p298jm.Lx1jI
    public void zigsCJW(Lx1jI onSummaryListener) {
        Intrinsics.checkNotNullParameter(onSummaryListener, "onSummaryListener");
        this.onSummaryListener = onSummaryListener;
        this.blockInitialMyOrderAPICallOnPreSuccess = false;
        getIntent().removeExtra("Order_summary");
        if (TextUtils.isEmpty(this.orderId)) {
            idA9qq();
            return;
        }
        AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
        LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.zPJpxWz("OS_POOLING");
        }
        LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.q1ORKN("UNDEFINED");
        }
        String str = this.orderId;
        Intrinsics.checkNotNull(str);
        tEbMphw(str, aAnYcstRtsRj);
    }
}
