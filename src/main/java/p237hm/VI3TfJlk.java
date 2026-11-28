package p237hm;

import Il.N1vNRFSd;
import Ml.GU39Hcg;
import Ml.JQAVH;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.Slide;
import com.google.gson.Gson;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJRAction;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJRRefund;
import net.one97.paytm.common.entity.shopping.CJRTransactionDetails;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.common.widget.CJROperatorContactDetailsWidget;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.model.imps.CJRImpsRefundConsultViewV8;
import net.one97.paytm.recharge.model.imps.CJRRefundConsultViewV8;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJRFailedPendingOrderDetailsView;
import net.one97.paytm.recharge.ordersummary.widget.CJRInstantRefundWidget;
import net.one97.paytm.recharge.ordersummary.widget.CJROrderActionsListView;
import net.one97.paytm.recharge.ordersummary.widget.CJROtherRechargeItemsWidget;
import net.one97.paytm.recharge.widgets.utils.CJREmptyBroadcastReceiver;
import net.one97.storefront.utils.SFConstants;
import p267im.XbU7b;
import p298jm.AXWzg4r;
import p298jm.Bv3FS;
import p298jm.O5Z56VT6;
import p329km.W7Cnq5;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0007*\u0002ß\u0001\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\tJ\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\tJ\u0019\u0010\u001d\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020#2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b)\u0010\u001eJ\u0017\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u001bH\u0016¢\u0006\u0004\b+\u0010\u001eJ\u0017\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020\nH\u0014¢\u0006\u0004\b-\u0010\u000eJ\u000f\u0010.\u001a\u00020\fH\u0016¢\u0006\u0004\b.\u0010\tJ\u000f\u0010/\u001a\u00020\fH\u0014¢\u0006\u0004\b/\u0010\tJ\r\u00100\u001a\u00020\f¢\u0006\u0004\b0\u0010\tJ\u0015\u00103\u001a\u00020\f2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\r\u00106\u001a\u000205¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u000205H\u0014¢\u0006\u0004\b8\u00107J\u0017\u0010:\u001a\u0002052\u0006\u00109\u001a\u000205H\u0014¢\u0006\u0004\b:\u0010;J\u001f\u0010?\u001a\u00020>2\u0006\u0010<\u001a\u00020!2\u0006\u0010=\u001a\u000205H\u0014¢\u0006\u0004\b?\u0010@J\u001f\u0010B\u001a\u00020\f2\u0006\u0010A\u001a\u00020>2\u0006\u00109\u001a\u000205H\u0014¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\f2\u0006\u0010D\u001a\u000201H\u0016¢\u0006\u0004\bE\u00104J\u0019\u0010H\u001a\u00020\f2\b\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bH\u0010IJE\u0010S\u001a\u00020\f2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020!2\u0006\u0010D\u001a\u0002012\b\u0010N\u001a\u0004\u0018\u00010M2\b\u0010P\u001a\u0004\u0018\u00010O2\b\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bS\u0010TJE\u0010V\u001a\u00020\f2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020!2\u0006\u0010D\u001a\u0002012\b\u0010U\u001a\u0004\u0018\u00010M2\b\u0010P\u001a\u0004\u0018\u00010O2\b\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bV\u0010TJ\u0011\u0010X\u001a\u0004\u0018\u00010WH\u0016¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\fH\u0014¢\u0006\u0004\bZ\u0010\tJ\u0017\u0010]\u001a\u00020\f2\u0006\u0010\\\u001a\u00020[H\u0016¢\u0006\u0004\b]\u0010^J\r\u0010_\u001a\u00020\f¢\u0006\u0004\b_\u0010\tJ3\u0010g\u001a\u00020\f2\b\u0010a\u001a\u0004\u0018\u00010`2\u0006\u0010c\u001a\u00020b2\b\u0010e\u001a\u0004\u0018\u00010d2\b\b\u0002\u0010f\u001a\u00020\u0013¢\u0006\u0004\bg\u0010hJ!\u0010i\u001a\u00020\f2\u0006\u0010c\u001a\u00020b2\b\u0010e\u001a\u0004\u0018\u00010dH\u0016¢\u0006\u0004\bi\u0010jJ\u0019\u0010m\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010kH\u0016¢\u0006\u0004\bm\u0010nJ+\u0010o\u001a\u00020\f2\b\u0010a\u001a\u0004\u0018\u00010`2\u0006\u0010c\u001a\u00020b2\b\u0010e\u001a\u0004\u0018\u00010dH\u0016¢\u0006\u0004\bo\u0010pJ!\u0010q\u001a\u00020\f2\u0006\u0010c\u001a\u00020b2\b\u0010e\u001a\u0004\u0018\u00010dH\u0016¢\u0006\u0004\bq\u0010jJ=\u0010u\u001a\u00020\f2\b\u0010s\u001a\u0004\u0018\u00010r2\b\u0010t\u001a\u0004\u0018\u0001052\b\u0010a\u001a\u0004\u0018\u00010`2\u0006\u0010c\u001a\u00020b2\b\u0010e\u001a\u0004\u0018\u00010d¢\u0006\u0004\bu\u0010vJ\u001f\u0010y\u001a\u00020\f2\u0006\u0010x\u001a\u00020w2\b\u0010t\u001a\u0004\u0018\u000105¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u00020\fH\u0016¢\u0006\u0004\b{\u0010\tJ\u000f\u0010|\u001a\u00020\nH\u0016¢\u0006\u0004\b|\u0010}J\u000f\u0010~\u001a\u00020\fH\u0016¢\u0006\u0004\b~\u0010\tJ\u000f\u0010\u007f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u007f\u0010\tJ\u001d\u0010\u0081\u0001\u001a\u00020\f2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J&\u0010\u0085\u0001\u001a\u00020\f2\u0007\u0010\u0083\u0001\u001a\u00020\u00132\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J(\u0010\u0089\u0001\u001a\u00020\f2\b\u0010K\u001a\u0004\u0018\u00010J2\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001b\u0010\u008c\u0001\u001a\u00020\f2\u0007\u0010\u008b\u0001\u001a\u00020#H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001R'\u0010\u0092\u0001\u001a\u00020\n8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0005\b\u0090\u0001\u0010}\"\u0005\b\u0091\u0001\u0010\u000eR%\u0010\u000b\u001a\u00020\n8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0006\b\u0093\u0001\u0010\u008f\u0001\u001a\u0004\b\u000b\u0010}\"\u0005\b\u0094\u0001\u0010\u000eR'\u0010\\\u001a\u00020[8\u0004@\u0004X\u0084.¢\u0006\u0017\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0005\b\u0099\u0001\u0010^R;\u0010¢\u0001\u001a\u0014\u0012\u0004\u0012\u0002050\u009a\u0001j\t\u0012\u0004\u0012\u000205`\u009b\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R+\u0010©\u0001\u001a\u0004\u0018\u00010M8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R.\u0010±\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030¬\u00010«\u00010ª\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001R,\u0010¹\u0001\u001a\u0005\u0018\u00010²\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001R*\u0010¿\u0001\u001a\u0004\u0018\u00010W8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bº\u0001\u0010»\u0001\u001a\u0005\b¼\u0001\u0010Y\"\u0006\b½\u0001\u0010¾\u0001R,\u0010Ç\u0001\u001a\u0005\u0018\u00010À\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R,\u0010Ï\u0001\u001a\u0005\u0018\u00010È\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R\u0017\u0010Ò\u0001\u001a\u0002058\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u0019\u0010Ô\u0001\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ñ\u0001R\u0019\u0010Ö\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010\u008f\u0001R,\u0010Þ\u0001\u001a\u0005\u0018\u00010×\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bØ\u0001\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001\"\u0006\bÜ\u0001\u0010Ý\u0001R\u0018\u0010â\u0001\u001a\u00030ß\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u0019\u0010ä\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010\u008f\u0001¨\u0006å\u0001"}, d2 = {"Lhm/VI3TfJlk;", "Lhm/I1KGSb0S;", "Ljm/RFQ3AA8;", "LMl/GU39Hcg;", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRInstantRefundWidget$LNd998w;", "Ljm/VI3TfJlk;", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "Lnm/MY3jR;", "<init>", "()V", "", "isEnterTransitionEnded", "", "rTaR0", "(Z)V", "isFromBackPress", "isActivityRecreate", "vxViW", "(ZZ)V", "", "operatorContactMessage", "yhHcx", "(Ljava/lang/String;)V", "uwVTjyq", "actionLabel", "gQPRgpV", "odQfI1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "outState", "onSaveInstanceState", "startPaymentProcessing", "qCGxj", "onScrollChanged", "bdisc7a", "ag50RLn1", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "orderedSummary", "fHcjTPEy", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)V", "", "k3ZBqHt3", "()I", "getItemCount", "position", "getItemViewType", "(I)I", "parent", "viewType", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "kbvYIwF", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "holder", "aYNvW", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;I)V", "orderSummary", "vtWRdB6", "Ljm/Lx1jI;", "onSummaryListener", "gYrer6", "(Ljm/Lx1jI;)V", "Landroid/content/Context;", "context", "rootLayout", "Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "actionResponse", "Ljm/Gyx10a;", "rechargeOrderSummaryInteractionListener", "Landroid/view/View$OnClickListener;", "clickListener", "verQq", "(Landroid/content/Context;Landroid/view/ViewGroup;Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;Ljm/Gyx10a;Landroid/view/View$OnClickListener;)V", "response", "bPMWP", "Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;", "getOrderActionClickListener", "()Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;", "s6YWl", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedItem", "mpAwBV", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "gqSXcI", "Landroid/content/DialogInterface;", "dialog", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;", "action", "Landroid/content/DialogInterface$OnDismissListener;", "dismissListener", "from", "mCGnzV2j", "(Landroid/content/DialogInterface;Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;Landroid/content/DialogInterface$OnDismissListener;Ljava/lang/String;)V", "pYrsb", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;Landroid/content/DialogInterface$OnDismissListener;)V", "Landroid/content/DialogInterface$OnClickListener;", "dialogInterface", "rJf1uA1G", "(Landroid/content/DialogInterface$OnClickListener;)V", "mHsPVeZ1", "(Landroid/content/DialogInterface;Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;Landroid/content/DialogInterface$OnDismissListener;)V", "mr1fTNK", "Lcom/paytm/network/model/IJRPaytmDataModel;", "dataModel", "callBackId", "fXhhr6w", "(Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/lang/Integer;Landroid/content/DialogInterface;Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;Landroid/content/DialogInterface$OnDismissListener;)V", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "oc8Tbfa", "(Lcom/paytm/network/model/NetworkCustomError;Ljava/lang/Integer;)V", "onDestroyView", "onBackPressed", "()Z", "eexffCIX", "xnFvJEz", "launchNewScreen", "rezJjFJo", "(Ljava/lang/Boolean;)V", "actionType", "message", "v5dmPkk", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "cn2fu", "(Landroid/content/Context;Landroid/content/Intent;)V", "v", "onClick", "(Landroid/view/View;)V", "jac3rpKK", "Z", "oUtADv", "setShowOnlyItemDetails", "showOnlyItemDetails", "egwiL", "setEnterTransitionEnded", "hPPIn", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "pI1P8L2", "()Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "uQYm2Wum", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "tEbMphw", "Ljava/util/ArrayList;", "getStatusList", "()Ljava/util/ArrayList;", "setStatusList", "(Ljava/util/ArrayList;)V", "statusList", "vzUOf", "Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "qxaeMne0", "()Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "setTapActionRes", "(Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;)V", "tapActionRes", "Lio/reactivex/rxjava3/subjects/RFQ3AA8;", "", "", "tsE7SX", "Lio/reactivex/rxjava3/subjects/RFQ3AA8;", "ot8ywK", "()Lio/reactivex/rxjava3/subjects/RFQ3AA8;", "titleTextObservable", "Lkm/W7Cnq5;", "rNBr2J6", "Lkm/W7Cnq5;", "getMPresenter", "()Lkm/W7Cnq5;", "setMPresenter", "(Lkm/W7Cnq5;)V", "mPresenter", "gWHlGdCk", "Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;", "getOrderActionsView", "setOrderActionsView", "(Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;)V", "orderActionsView", "Lnet/one97/paytm/recharge/widgets/utils/CJREmptyBroadcastReceiver;", "mmRtg", "Lnet/one97/paytm/recharge/widgets/utils/CJREmptyBroadcastReceiver;", "getHandleActionReadyBroadcastReceiver", "()Lnet/one97/paytm/recharge/widgets/utils/CJREmptyBroadcastReceiver;", "setHandleActionReadyBroadcastReceiver", "(Lnet/one97/paytm/recharge/widgets/utils/CJREmptyBroadcastReceiver;)V", "handleActionReadyBroadcastReceiver", "Lnet/one97/paytm/recharge/ordersummary/widget/AAnYcst;", "iAc5tE", "Lnet/one97/paytm/recharge/ordersummary/widget/AAnYcst;", "getMFloatingBarWidgetHandler", "()Lnet/one97/paytm/recharge/ordersummary/widget/AAnYcst;", "setMFloatingBarWidgetHandler", "(Lnet/one97/paytm/recharge/ordersummary/widget/AAnYcst;)V", "mFloatingBarWidgetHandler", "jjhZYMmG", "I", "HIDE_THRESHOLD", "xDFeab8G", "scrolledDistance", "kTQyJgB", "controlsVisible", "Landroid/widget/ScrollView;", "qfNLGfG", "Landroid/widget/ScrollView;", "getScrollView", "()Landroid/widget/ScrollView;", "setScrollView", "(Landroid/widget/ScrollView;)V", "scrollView", "hm/VI3TfJlk$MY3jR", "iKLSkMU1", "Lhm/VI3TfJlk$MY3jR;", "adapter", "pl7gz", "isCancelPopupActionPulseSent", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class VI3TfJlk extends I1KGSb0S implements p298jm.RFQ3AA8, GU39Hcg, CJRInstantRefundWidget.LNd998w, p298jm.VI3TfJlk, ViewTreeObserver.OnScrollChangedListener, p422nm.MY3jR {

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public boolean isEnterTransitionEnded;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public CJROrderActionsListView orderActionsView;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public CJROrderedCart orderedItem;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public net.one97.paytm.recharge.ordersummary.widget.AAnYcst mFloatingBarWidgetHandler;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public final MY3jR adapter;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public boolean showOnlyItemDetails;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public final int HIDE_THRESHOLD;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public boolean controlsVisible;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public CJREmptyBroadcastReceiver handleActionReadyBroadcastReceiver;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public boolean isCancelPopupActionPulseSent;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public ScrollView scrollView;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public W7Cnq5 mPresenter;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public ArrayList statusList = new ArrayList(3);

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public final p269io.reactivex.rxjava3.subjects.RFQ3AA8 titleTextObservable;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public CJROSActionResponseV2 tapActionRes;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public int scrolledDistance;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements JQAVH {
        public final /* synthetic */ VI3TfJlk gmzPK;
        public final /* synthetic */ DialogInterface njNibPNp;
        public final /* synthetic */ DialogInterface.OnDismissListener vo5p9AUA;
        public final /* synthetic */ CJROrderSummaryAction zYD7SXW6;

        public LNd998w(DialogInterface dialogInterface, DialogInterface.OnDismissListener onDismissListener, VI3TfJlk vI3TfJlk, CJROrderSummaryAction cJROrderSummaryAction) {
            this.njNibPNp = dialogInterface;
            this.vo5p9AUA = onDismissListener;
            this.gmzPK = vI3TfJlk;
            this.zYD7SXW6 = cJROrderSummaryAction;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            NetworkCustomError networkCustomError2;
            Object obj2;
            DialogInterface.OnDismissListener onDismissListener;
            DialogInterface.OnDismissListener onDismissListener2;
            Intrinsics.checkNotNullParameter(tag, "tag");
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            if (cJRRechargeUtilities.isAuthError(networkCustomError)) {
                try {
                    Context context = this.gmzPK.getContext();
                    Activity activity = context instanceof Activity ? (Activity) context : null;
                    Intrinsics.checkNotNull(networkCustomError);
                    networkCustomError2 = networkCustomError;
                    obj2 = obj;
                    try {
                        CJRRechargeUtilities.handleError$default(cJRRechargeUtilities, tag, activity, null, networkCustomError2, false, p360lm.W7Cnq5.eszJ2B0a.aXYSYCVY(), obj2, 20, null);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    networkCustomError2 = networkCustomError;
                    obj2 = obj;
                }
                DialogInterface dialogInterface = this.njNibPNp;
                if (dialogInterface != null && (onDismissListener2 = this.vo5p9AUA) != null) {
                    onDismissListener2.onDismiss(dialogInterface);
                }
                this.gmzPK.removeProgressDialog();
            } else {
                networkCustomError2 = networkCustomError;
                obj2 = obj;
                if (Intrinsics.areEqual(CJROSActionItemV2.INSTANCE.getACTION_TYPE_CANCEL_ORDER_ITEM(), this.zYD7SXW6.getmType())) {
                    this.gmzPK.eexffCIX();
                } else {
                    DialogInterface dialogInterface2 = this.njNibPNp;
                    if (dialogInterface2 != null && (onDismissListener = this.vo5p9AUA) != null) {
                        onDismissListener.onDismiss(dialogInterface2);
                    }
                    this.gmzPK.removeProgressDialog();
                }
            }
            if (!(obj2 instanceof p451om.AAnYcst) || CJRRechargeUtilities.INSTANCE.isAuthError(networkCustomError2)) {
                return;
            }
            p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj2;
            String strDUI84 = aAnYcst.dUI84();
            if (strDUI84 == null || StringsKt.isBlank(strDUI84)) {
                aAnYcst.jAM6dcNA("Cancel order api error " + this.zYD7SXW6.getmType());
            }
            ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            DialogInterface.OnDismissListener onDismissListener;
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (iJRPaytmDataModel instanceof CJROSActionResponseV2) {
                this.gmzPK.eexffCIX();
            }
            DialogInterface dialogInterface = this.njNibPNp;
            if (dialogInterface == null || (onDismissListener = this.vo5p9AUA) == null) {
                return;
            }
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.GU39Hcg {
        public MY3jR() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return VI3TfJlk.this.getItemCount();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemViewType(int i10) {
            return VI3TfJlk.this.getItemViewType(i10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            VI3TfJlk.this.aYNvW(holder, i10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return VI3TfJlk.this.kbvYIwF(parent, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Ta.LNd998w {
        public final /* synthetic */ TextView njNibPNp;
        public final /* synthetic */ VI3TfJlk vo5p9AUA;

        public RFQ3AA8(TextView textView, VI3TfJlk vI3TfJlk) {
            this.njNibPNp = textView;
            this.vo5p9AUA = vI3TfJlk;
        }

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(Object[] objArr) {
            TextView textView = this.njNibPNp;
            if (textView != null) {
                Object obj = objArr[0];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                textView.setText((String) obj);
            }
            TextView textView2 = this.njNibPNp;
            if (textView2 != null) {
                Context contextRequireContext = this.vo5p9AUA.requireContext();
                Object obj2 = objArr[1];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                textView2.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(contextRequireContext, ((Integer) obj2).intValue()));
            }
        }
    }

    public VI3TfJlk() {
        p269io.reactivex.rxjava3.subjects.RFQ3AA8 rfq3aa8SMxPLer = p269io.reactivex.rxjava3.subjects.RFQ3AA8.sMxPLer();
        Intrinsics.checkNotNullExpressionValue(rfq3aa8SMxPLer, "create(...)");
        this.titleTextObservable = rfq3aa8SMxPLer;
        this.HIDE_THRESHOLD = Lx1jI.bsO5Vo(100);
        this.controlsVisible = true;
        this.adapter = new MY3jR();
    }

    public static final void aDOYv(VI3TfJlk vI3TfJlk, p298jm.Lx1jI lx1jI) {
        p298jm.Lx1jI lx1jI2 = lx1jI;
        if (lx1jI == null) {
            lx1jI2 = vI3TfJlk;
        }
        vI3TfJlk.zigsCJW(lx1jI2);
    }

    public static final void aI4k8(VI3TfJlk vI3TfJlk, DialogInterface.OnDismissListener onDismissListener, CJROrderSummaryAction cJROrderSummaryAction, DialogInterface dialogInterface, int i10) {
        String string;
        String string2;
        String str = "";
        if (i10 != -2) {
            Context context = vI3TfJlk.getContext();
            if (context != null && (string = context.getString(Gyx10a.v8_os_cancel_insurence_pst_btn_txt)) != null) {
                str = string;
            }
            vI3TfJlk.gQPRgpV(str);
            vI3TfJlk.mCGnzV2j(dialogInterface, cJROrderSummaryAction, onDismissListener, "from payment pending cancel");
            return;
        }
        Context context2 = vI3TfJlk.getContext();
        if (context2 != null && (string2 = context2.getString(Gyx10a.v8_os_cancel_insurence_ngtv_btn_txt)) != null) {
            str = string2;
        }
        vI3TfJlk.gQPRgpV(str);
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public static final Unit gVPJ4(VI3TfJlk vI3TfJlk) {
        Bv3FS.MY3jR.eszJ2B0a(vI3TfJlk.zHXKq7(), p360lm.GU39Hcg.xINpNt2d.eszJ2B0a(), null, null, null, 14, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void h0P4LE(VI3TfJlk vI3TfJlk, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unregisterActionReadyBroadcastReceiver");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        vI3TfJlk.vxViW(z10, z11);
    }

    public static final void hjl7J(VI3TfJlk vI3TfJlk, DialogInterface dialogInterface) {
        vI3TfJlk.odQfI1();
    }

    public static final void m4NIP(VI3TfJlk vI3TfJlk, DialogInterface dialogInterface) {
        vI3TfJlk.odQfI1();
    }

    public static final void pkC1aPfm(VI3TfJlk vI3TfJlk, DialogInterface.OnDismissListener onDismissListener, CJROrderSummaryAction cJROrderSummaryAction, String str, DialogInterface dialogInterface, int i10) {
        String string;
        String string2;
        String str2 = "";
        if (i10 != -2) {
            try {
                Ql.AAnYcst.eszJ2B0a.rjljd6i(vI3TfJlk.getContext(), AL02fFI.rJCQt16(str), "popup_cancel_clicked", null);
            } catch (Throwable unused) {
            }
            Context context = vI3TfJlk.getContext();
            if (context != null && (string = context.getString(Gyx10a.v8_os_cancel_insurence_pst_btn_txt)) != null) {
                str2 = string;
            }
            vI3TfJlk.gQPRgpV(str2);
            vI3TfJlk.mHsPVeZ1(dialogInterface, cJROrderSummaryAction, onDismissListener);
            return;
        }
        try {
            Ql.AAnYcst.eszJ2B0a.rjljd6i(vI3TfJlk.getContext(), AL02fFI.rJCQt16(str), "popup_wait_for_confirmation_clicked", null);
        } catch (Throwable unused2) {
        }
        Context context2 = vI3TfJlk.getContext();
        if (context2 != null && (string2 = context2.getString(Gyx10a.v8_os_cancel_insurence_ngtv_btn_txt)) != null) {
            str2 = string2;
        }
        vI3TfJlk.gQPRgpV(str2);
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public static final void xpUQKT(VI3TfJlk vI3TfJlk, DialogInterface.OnDismissListener onDismissListener, CJROrderSummaryAction cJROrderSummaryAction, DialogInterface dialogInterface, int i10) {
        String string;
        String string2;
        String str = "";
        if (i10 != -2) {
            Context context = vI3TfJlk.getContext();
            if (context != null && (string = context.getString(Gyx10a.v8_os_cancel_insurence_pst_btn_txt)) != null) {
                str = string;
            }
            vI3TfJlk.gQPRgpV(str);
            vI3TfJlk.mCGnzV2j(dialogInterface, cJROrderSummaryAction, onDismissListener, "from operator pending cancel");
            return;
        }
        Context context2 = vI3TfJlk.getContext();
        if (context2 != null && (string2 = context2.getString(Gyx10a.v8_os_cancel_insurence_ngtv_btn_txt)) != null) {
            str = string2;
        }
        vI3TfJlk.gQPRgpV(str);
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public static final void ybuvckV(VI3TfJlk vI3TfJlk, DialogInterface dialogInterface) {
        vI3TfJlk.odQfI1();
    }

    public void aYNvW(RecyclerView.GMtmhHQ holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof XbU7b) {
            ((XbU7b) holder).onBind(getItemViewType(position));
        } else if (holder instanceof p267im.RFQ3AA8) {
            ((p267im.RFQ3AA8) holder).onBind(getItemViewType(position));
        }
    }

    public final void ag50RLn1() {
        CJROrderSummary orderSummary = zHXKq7().getOrderSummary();
        Intrinsics.checkNotNull(orderSummary);
        ArrayList<CJRAction> orderAction = orderSummary.getOrderAction();
        ArrayList<CJROrderSummaryAction> action = pI1P8L2().getAction();
        if (pI1P8L2().getTapAction() == null) {
            if ((orderAction == null || !(!orderAction.isEmpty())) && (action == null || !(!action.isEmpty()))) {
                return;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (orderAction != null) {
                ArrayList<CJRAction> arrayList = new ArrayList();
                for (Object obj : orderAction) {
                    if (StringsKt.equals(((CJRAction) obj).getType(), CJROSActionItemV2.INSTANCE.getACTION_TYPE_CANCEL_ORDER_ITEM(), true)) {
                        arrayList.add(obj);
                    }
                }
                for (CJRAction cJRAction : arrayList) {
                    try {
                        CJROSActionItemV2 cJROSActionItemV2 = (CJROSActionItemV2) new Gson().fromJson(new Gson().toJson(cJRAction), CJROSActionItemV2.class);
                        cJROSActionItemV2.setVisibility(1);
                        cJROSActionItemV2.setButtonType(4);
                        linkedHashSet.add(cJROSActionItemV2);
                    } catch (Exception unused) {
                        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                        String name = cJRAction.getName();
                        if (name == null) {
                            name = cJRAction.getLabel();
                        }
                        cJRRechargeUtilities.debugLog("Unable to add order-action " + name);
                    }
                }
            }
            if (this.tapActionRes == null && !linkedHashSet.isEmpty()) {
                this.tapActionRes = new CJROSActionResponseV2();
            }
            CJROSActionResponseV2 cJROSActionResponseV2 = this.tapActionRes;
            if (cJROSActionResponseV2 != null) {
                Intrinsics.checkNotNull(cJROSActionResponseV2);
                if (cJROSActionResponseV2.getItemLevelActions() == null) {
                    CJROSActionResponseV2 cJROSActionResponseV3 = this.tapActionRes;
                    Intrinsics.checkNotNull(cJROSActionResponseV3);
                    cJROSActionResponseV3.setItemLevelActions(new CJROSActionResponseV2());
                }
                CJROSActionResponseV2 cJROSActionResponseV4 = this.tapActionRes;
                Intrinsics.checkNotNull(cJROSActionResponseV4);
                CJROSActionResponseV2 itemLevelActions = cJROSActionResponseV4.getItemLevelActions();
                Intrinsics.checkNotNull(itemLevelActions);
                List<CJROSActionItemV2> actions = itemLevelActions.getActions();
                if (actions != null) {
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet(actions);
                    linkedHashSet2.addAll(linkedHashSet);
                    ArrayList arrayList2 = (ArrayList) actions;
                    arrayList2.clear();
                    arrayList2.addAll(linkedHashSet2);
                } else {
                    CJROSActionResponseV2 cJROSActionResponseV5 = this.tapActionRes;
                    Intrinsics.checkNotNull(cJROSActionResponseV5);
                    CJROSActionResponseV2 itemLevelActions2 = cJROSActionResponseV5.getItemLevelActions();
                    Intrinsics.checkNotNull(itemLevelActions2);
                    itemLevelActions2.setActions(new ArrayList(linkedHashSet));
                }
                zHXKq7().getRechargeItemTapActionResMap().put(Long.valueOf(pI1P8L2().getId()), this.tapActionRes);
            }
        }
    }

    @Override // p237hm.I1KGSb0S
    public void bPMWP(Context context, ViewGroup rootLayout, CJROrderSummary orderSummary, CJROSActionResponseV2 response, p298jm.Gyx10a rechargeOrderSummaryInteractionListener, View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        CJRRechargeUtilities.INSTANCE.debugLog(VI3TfJlk.class.getName() + " : getFailedOrderSummaryLayout");
        super.bPMWP(context, rootLayout, orderSummary, response, rechargeOrderSummaryInteractionListener, clickListener);
        removeProgressDialog();
    }

    public void bdisc7a() {
        CJROSActionResponseV2 itemLevelActions;
        List<CJROSActionItemV2> actions;
        ag50RLn1();
        View view = getView();
        ArrayList arrayList = null;
        TextView textView = view != null ? (TextView) view.findViewById(VVpVRy.txt_status_header) : null;
        View view2 = getView();
        RecyclerView recyclerView = view2 != null ? (RecyclerView) view2.findViewById(VVpVRy.status_list) : null;
        this.titleTextObservable.mTWLV(new RFQ3AA8(textView, this));
        fHcjTPEy(pLwVUFgf());
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        if (recyclerView != null) {
            recyclerView.setAdapter(this.adapter);
        }
        Context context = getContext();
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity = context instanceof AJRechargeOrderSummaryActivity ? (AJRechargeOrderSummaryActivity) context : null;
        if (aJRechargeOrderSummaryActivity != null) {
            aJRechargeOrderSummaryActivity.pnM8H(0);
        }
        if (getContext() instanceof p298jm.VVpVRy) {
            CJROSActionResponseV2 cJROSActionResponseV2 = this.tapActionRes;
            if (cJROSActionResponseV2 != null && (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) != null && (actions = itemLevelActions.getActions()) != null) {
                arrayList = new ArrayList();
                for (Object obj : actions) {
                    CJROSActionItemV2 cJROSActionItemV2 = (CJROSActionItemV2) obj;
                    if (StringsKt.equals(CJROSActionItemV2.INSTANCE.getACTION_TYPE_SHARE(), cJROSActionItemV2.getmType(), true) && (cJROSActionItemV2.getToolbarVisibility() == 1 || cJROSActionItemV2.getToolbarVisibility() == 3)) {
                        arrayList.add(obj);
                    }
                }
            }
            if (arrayList != null && arrayList.size() == 1 && (getContext() instanceof p298jm.VVpVRy)) {
                Object context2 = getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRSharableScreen");
                ((p298jm.VVpVRy) context2).t6NhO2(true, this).setTag(new Pair(((CJROSActionItemV2) arrayList.get(0)).getmType(), arrayList.get(0)));
            }
        }
        this.isEnterTransitionEnded = true;
        rTaR0(true);
    }

    @Override // p422nm.MY3jR
    public void cn2fu(Context context, Intent intent) {
        Bundle arguments;
        if (context == null) {
            return;
        }
        String action = intent != null ? intent.getAction() : null;
        p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
        aAnYcst.dUI84("onReceivedBroadcast : Fragment:  received for intentAction -> " + action);
        if (Intrinsics.areEqual(action, "os_action_listener_ready")) {
            String stringExtra = intent.getStringExtra("os_action_type");
            aAnYcst.dUI84("onReceivedBroadcast : Fragment:  received for intentActionType -> " + stringExtra);
            CJROSActionItemV2.Companion companion = CJROSActionItemV2.INSTANCE;
            if (Intrinsics.areEqual(stringExtra, companion.getACTION_TYPE_CANCEL()) && (arguments = getArguments()) != null && arguments.containsKey(SFMiYa.INTENT_EXTRA_CHAT_ACTION)) {
                String string = requireArguments().getString(SFMiYa.INTENT_EXTRA_CHAT_ACTION);
                requireArguments().remove(SFMiYa.INTENT_EXTRA_CHAT_ACTION);
                if (StringsKt.equals("pos_cancel", string, true)) {
                    aAnYcst.dUI84("onReceivedBroadcast : Fragment: sent Broadcast for eventAction -> " + string);
                    aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(new Intent(companion.getACTION_TYPE_CANCEL()));
                }
            }
        }
    }

    @Override // net.one97.paytm.recharge.ordersummary.widget.CJRInstantRefundWidget.LNd998w
    public void eexffCIX() {
        CJRRechargeUtilities.INSTANCE.debugLog("onRefreshAfterImpsCancel : request fresh instant");
        gqSXcI();
        zigsCJW(this);
    }

    public final void fHcjTPEy(CJROrderSummary orderedSummary) {
        Intrinsics.checkNotNullParameter(orderedSummary, "orderedSummary");
        this.statusList.clear();
        if (orderedSummary.getOrderStatus() == 4 || orderedSummary.getOrderStatus() == 8) {
            this.statusList.add(1);
            return;
        }
        if (orderedSummary.getOrderStatus() != 2) {
            this.statusList.add(2);
            this.statusList.add(8);
            return;
        }
        this.statusList.add(0);
        if (Intrinsics.areEqual(pI1P8L2().getItemStatus(), "7")) {
            this.statusList.add(10);
            return;
        }
        if (zHXKq7().bYzRfh(pI1P8L2())) {
            this.statusList.add(5);
            int iK3ZBqHt3 = k3ZBqHt3();
            if (iK3ZBqHt3 != -1) {
                this.statusList.add(Integer.valueOf(iK3ZBqHt3));
                return;
            }
            return;
        }
        if (!zHXKq7().bsO5Vo(pI1P8L2())) {
            this.statusList.add(4);
            return;
        }
        if (Intrinsics.areEqual("34", pI1P8L2().getItemStatus())) {
            this.statusList.add(9);
        } else {
            this.statusList.add(3);
        }
        int iK3ZBqHt4 = k3ZBqHt3();
        if (iK3ZBqHt4 != -1) {
            this.statusList.add(Integer.valueOf(iK3ZBqHt4));
        }
    }

    public final void fXhhr6w(IJRPaytmDataModel dataModel, Integer callBackId, DialogInterface dialog, CJROrderSummaryAction action, DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (callBackId == null || callBackId.intValue() != 0 || dataModel == null) {
            return;
        }
        CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8 = dataModel instanceof CJRImpsRefundConsultViewV8 ? (CJRImpsRefundConsultViewV8) dataModel : null;
        boolean z10 = false;
        if (cJRImpsRefundConsultViewV8 != null) {
            try {
                List<CJRRefundConsultViewV8> otherRefundConsultView = cJRImpsRefundConsultViewV8.getOtherRefundConsultView();
                if (otherRefundConsultView != null) {
                    int i10 = 0;
                    for (Object obj : otherRefundConsultView) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        CJRRefundConsultViewV8 cJRRefundConsultViewV8 = (CJRRefundConsultViewV8) obj;
                        if (StringsKt.equals(SFMiYa.TO_INSTANT_SOURCE, cJRRefundConsultViewV8.getDestination(), true)) {
                            if (StringsKt.equals("true", cJRRefundConsultViewV8.getEnableStatus(), true)) {
                                z10 = true;
                            } else if (StringsKt.equals(SFMiYa.IMPS_ACCOUNT_NOT_EXIST, cJRRefundConsultViewV8.getDisableReason(), true)) {
                                try {
                                    cJRImpsRefundConsultViewV8.setStatus(1);
                                    z10 = true;
                                } catch (Exception unused) {
                                    z10 = true;
                                }
                            } else {
                                continue;
                            }
                        }
                        i10 = i11;
                    }
                }
            } catch (Exception unused2) {
            }
        }
        try {
            if (!z10) {
                mCGnzV2j(dialog, action, dismissListener, "from instant refund api");
                return;
            }
            if (cJRImpsRefundConsultViewV8 != null) {
                cJRImpsRefundConsultViewV8.setRefundAmount(Double.valueOf(pI1P8L2().getSubTotal()));
            }
            if (cJRImpsRefundConsultViewV8 != null) {
                cJRImpsRefundConsultViewV8.setCancelUrl(action.getUrlParams().getUrl());
            }
            if (cJRImpsRefundConsultViewV8 != null) {
                cJRImpsRefundConsultViewV8.setOrderId(pLwVUFgf().getId());
            }
            if (cJRImpsRefundConsultViewV8 != null) {
                cJRImpsRefundConsultViewV8.setOrderSummary(pLwVUFgf());
            }
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            p206gm.JQAVH.Companion mY3jR = p206gm.JQAVH.INSTANCE;
            CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq7 = zHXKq7();
            p206gm.JQAVH jqavhELbhX59K = mY3jR.eLbhX59K(cJRImpsRefundConsultViewV8, cJROrderSummaryViewModelZHXKq7 != null ? Boolean.valueOf(cJROrderSummaryViewModelZHXKq7.wtGiK9b()) : null);
            if (jqavhELbhX59K != null) {
                jqavhELbhX59K.oBgel(this);
            }
            jqavhELbhX59K.show(childFragmentManager, p206gm.JQAVH.class.getSimpleName());
        } catch (Exception unused3) {
            AL02fFI.ceTXybVl(getContext(), null, null);
        }
    }

    public final void gQPRgpV(String actionLabel) {
        try {
            Bv3FS.MY3jR.eszJ2B0a(zHXKq7(), "cancel_bill_payment_popup", actionLabel, null, null, 12, null);
        } catch (Throwable unused) {
        }
        this.isCancelPopupActionPulseSent = true;
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    public void gYrer6(final p298jm.Lx1jI onSummaryListener) {
        long jY2LsG = y2LsG();
        CJRRechargeUtilities.INSTANCE.debugLog("Post: Order Pending Screen : exponentialBackOff:" + jY2LsG);
        View view = getView();
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: hm.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    VI3TfJlk.aDOYv(this.njNibPNp, onSummaryListener);
                }
            }, jY2LsG);
        }
    }

    public int getItemCount() {
        return this.statusList.size();
    }

    public int getItemViewType(int position) {
        Object obj = this.statusList.get(position);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((Number) obj).intValue();
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    /* JADX INFO: renamed from: getOrderActionClickListener, reason: from getter */
    public CJROrderActionsListView getOrderActionsView() {
        return this.orderActionsView;
    }

    public final void gqSXcI() {
        l9JoL(true);
        hTBFqFPh(5.0d);
        zLvhw(Calendar.getInstance());
        getStartTime().setTimeInMillis(getStartTime().getTimeInMillis() - ((long) (getWaitTime() * getRetryCount())));
    }

    public final int k3ZBqHt3() {
        if (zHXKq7().iH2Sq1o7(pI1P8L2())) {
            CJRRechargeUtilities.INSTANCE.debugLog("Merchant : IMPS Enabled");
            return 7;
        }
        if (!zHXKq7().nZaGFW(pLwVUFgf(), pI1P8L2())) {
            CJRRechargeUtilities.INSTANCE.debugLog("getRefundStatus : in has no refund description");
            gYrer6(this);
            return -1;
        }
        ArrayList<CJRTransactionDetails> transactionDetails = pI1P8L2().getRefund().getTransactionDetails();
        if (transactionDetails != null && !transactionDetails.isEmpty()) {
            return 6;
        }
        CJRRechargeUtilities.INSTANCE.debugLog("getRefundStatus : has refund description : no trxn detail");
        gYrer6(this);
        return 6;
    }

    public RecyclerView.GMtmhHQ kbvYIwF(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 6) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(net.one97.paytm.recharge.SFMiYa.content_os_refund_status_list, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new p267im.RFQ3AA8(viewInflate, zHXKq7(), pI1P8L2(), this.tapActionRes, this.showOnlyItemDetails, this.titleTextObservable, this);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(net.one97.paytm.recharge.SFMiYa.content_os_status_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new XbU7b(viewInflate2, zHXKq7(), pI1P8L2(), this.tapActionRes, this.showOnlyItemDetails, this.titleTextObservable, this);
    }

    public final void mCGnzV2j(DialogInterface dialog, CJROrderSummaryAction action, DialogInterface.OnDismissListener dismissListener, String from) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(from, "from");
        try {
            aVvcBYIN();
            CJRRechargeUtilities.INSTANCE.debugLog("Cancel Order");
            p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
            p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.q1ORKN("UNDEFINED");
            }
            p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.zPJpxWz("OS_CTA_CANCEL");
            }
            p451om.LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i3 != null) {
                lNd998wRjljd6i3.yxejkub(from);
            }
            lm.LNd998w.MY3jR mY3jR = p360lm.LNd998w.xnFvJEz;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            mY3jR.zDWsfFRp(contextRequireContext, zHXKq7().getIsFromPostPaymentScreen(), zHXKq7().getScreenName()).zPJpxWz("tap_action", action, aAnYcstRtsRj, new LNd998w(dialog, dismissListener, this, action));
        } catch (Exception unused) {
            CJRRechargeUtilities.INSTANCE.debugLog("Failed to Cancel Order: Exception");
            if (dialog != null && dismissListener != null) {
                dismissListener.onDismiss(dialog);
            }
            removeProgressDialog();
        }
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    public void mHsPVeZ1(DialogInterface dialog, CJROrderSummaryAction action, DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(action, "action");
        aVvcBYIN();
        if (this.mPresenter == null) {
            AAnYcst aAnYcst = new AAnYcst(dismissListener, dialog, action);
            N1vNRFSd.MY3jR mY3jR = N1vNRFSd.zDWsfFRp;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            this.mPresenter = new W7Cnq5(aAnYcst, mY3jR.eszJ2B0a(contextRequireContext), pLwVUFgf());
        }
        W7Cnq5 w7Cnq5 = this.mPresenter;
        if (w7Cnq5 != null) {
            O5Z56VT6.MY3jR.eszJ2B0a(w7Cnq5, 0, null, 2, null);
        }
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    public void mpAwBV(CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        s6YWl();
        super.mpAwBV(orderedItem);
    }

    public void mr1fTNK(final CJROrderSummaryAction action, final DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(action, "action");
        CJROrderSummaryProductDetail productDetail = pI1P8L2().getProductDetail();
        String string = null;
        final String strValueOf = String.valueOf(productDetail != null ? Long.valueOf(productDetail.getCategoryId()) : null);
        p206gm.XbU7b.Companion mY3jR = p206gm.XbU7b.INSTANCE;
        CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq7 = zHXKq7();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String strAkPTh9t = cJROrderSummaryViewModelZHXKq7.akPTh9t(contextRequireContext, pI1P8L2());
        Context context = getContext();
        String string2 = context != null ? context.getString(Gyx10a.v8_os_cancel_insurence_pst_btn_txt) : null;
        Intrinsics.checkNotNull(string2);
        Context context2 = getContext();
        String string3 = context2 != null ? context2.getString(Gyx10a.v8_os_cancel_insurence_ngtv_btn_txt) : null;
        Intrinsics.checkNotNull(string3);
        CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq8 = zHXKq7();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        String str = (String) cJROrderSummaryViewModelZHXKq8.dhljW(contextRequireContext2).get(0);
        Context context3 = getContext();
        if (context3 != null) {
            int i10 = Gyx10a.v8_os_cancel_unsurence_sub_msg;
            CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq9 = zHXKq7();
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            string = context3.getString(i10, cJROrderSummaryViewModelZHXKq9.owktvLvb(contextRequireContext3, pI1P8L2()));
        }
        Intrinsics.checkNotNull(string);
        p206gm.XbU7b xbU7bELbhX59K = mY3jR.eLbhX59K(strAkPTh9t, string2, string3, str, string, String.valueOf(pI1P8L2().getSubTotal()));
        xbU7bELbhX59K.ncaY0ovd(new DialogInterface.OnClickListener() { // from class: hm.SFMiYa
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                VI3TfJlk.pkC1aPfm(this.njNibPNp, dismissListener, action, strValueOf, dialogInterface, i11);
            }
        });
        xbU7bELbhX59K.yhZm6(new DialogInterface.OnDismissListener() { // from class: hm.U080F
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                VI3TfJlk.ybuvckV(this.njNibPNp, dialogInterface);
            }
        });
        xbU7bELbhX59K.show(getChildFragmentManager(), p206gm.XbU7b.class.getSimpleName());
        this.isCancelPopupActionPulseSent = false;
    }

    /* JADX INFO: renamed from: oUtADv, reason: from getter */
    public final boolean getShowOnlyItemDetails() {
        return this.showOnlyItemDetails;
    }

    public final void oc8Tbfa(NetworkCustomError error, Integer callBackId) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (callBackId != null && callBackId.intValue() == 0) {
            String alertMessage = !TextUtils.isEmpty(error.getAlertMessage()) ? error.getAlertMessage() : null;
            String alertTitle = TextUtils.isEmpty(error.getAlertTitle()) ? error.getAlertTitle() : null;
            if (!TextUtils.isEmpty(error.getMessage())) {
                CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                if (cJRRechargeUtilities.isAuthError(error) && getContext() != null) {
                    try {
                        Context context = getContext();
                        CJRRechargeUtilities.handleError$default(cJRRechargeUtilities, null, context instanceof Activity ? (Activity) context : null, null, error, false, p360lm.W7Cnq5.eszJ2B0a.aXYSYCVY(), null, 20, null);
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
            }
            AL02fFI.ceTXybVl(getContext(), alertMessage, alertTitle);
        }
    }

    public final void odQfI1() {
        if (this.isCancelPopupActionPulseSent) {
            return;
        }
        try {
            Bv3FS.MY3jR.eszJ2B0a(zHXKq7(), "cancel_bill_payment_popup_crossed", null, null, null, 14, null);
        } catch (Throwable unused) {
        }
    }

    @Override // p237hm.I1KGSb0S, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws Exception {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        super.onActivityCreated(savedInstanceState);
        CJROrderSummary orderSummary = zHXKq7().getOrderSummary();
        Intrinsics.checkNotNull(orderSummary);
        zQo6G(orderSummary);
        Bundle arguments = getArguments();
        this.showOnlyItemDetails = arguments != null ? arguments.getBoolean("recharge.show.item.details") : false;
        Bundle arguments2 = getArguments();
        Serializable serializable = arguments2 != null ? arguments2.getSerializable(SFMiYa.EXTRA_INTENT_RECHARGE_ITEM) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.common.entity.shopping.CJROrderedCart");
        uQYm2Wum((CJROrderedCart) serializable);
        this.tapActionRes = (CJROSActionResponseV2) zHXKq7().getRechargeItemTapActionResMap().get(Long.valueOf(pI1P8L2().getId()));
        dxmdhl6(pLwVUFgf(), pI1P8L2());
        CJROSActionResponseV2 cJROSActionResponseV2 = this.tapActionRes;
        CJROSActionResponseV2 itemLevelActions = cJROSActionResponseV2 != null ? cJROSActionResponseV2.getItemLevelActions() : null;
        yhHcx(itemLevelActions != null ? itemLevelActions.getOperatorContactMessage() : null);
        View view = getView();
        FrameLayout frameLayout = view != null ? (FrameLayout) view.findViewById(VVpVRy.floating_nav_bar) : null;
        if (getActivity() != null && frameLayout != null) {
            View view2 = getView();
            this.scrollView = view2 != null ? (ScrollView) view2.findViewById(VVpVRy.scroll_main) : null;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            this.mFloatingBarWidgetHandler = new net.one97.paytm.recharge.ordersummary.widget.AAnYcst(fragmentActivityRequireActivity, frameLayout, null, zHXKq7().getMOrderSummaryDataRepo(), zHXKq7(), pI1P8L2(), 4, null);
        }
        if (savedInstanceState != null) {
            this.isEnterTransitionEnded = savedInstanceState.getBoolean("isEnterTransitionEnded");
            if (this.tapActionRes == null && savedInstanceState.containsKey("tapActionRes")) {
                Serializable serializable2 = savedInstanceState.getSerializable("tapActionRes");
                CJROSActionResponseV2 cJROSActionResponseV3 = serializable2 instanceof CJROSActionResponseV2 ? (CJROSActionResponseV2) serializable2 : null;
                this.tapActionRes = cJROSActionResponseV3;
                if (cJROSActionResponseV3 != null) {
                    zHXKq7().getRechargeItemTapActionResMap().put(Long.valueOf(pI1P8L2().getId()), this.tapActionRes);
                }
            }
        }
        removeProgressDialog();
        Context context = getContext();
        if (context != null) {
            o5jRF(new FrameLayout(context));
        }
        bdisc7a();
        ScrollView scrollView = this.scrollView;
        if (scrollView != null && (viewTreeObserver2 = scrollView.getViewTreeObserver()) != null) {
            viewTreeObserver2.removeOnScrollChangedListener(this);
        }
        ScrollView scrollView2 = this.scrollView;
        if (scrollView2 == null || (viewTreeObserver = scrollView2.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnScrollChangedListener(this);
    }

    @Override // Ml.GU39Hcg
    public boolean onBackPressed() {
        h0P4LE(this, true, false, 2, null);
        return false;
    }

    @Override // p237hm.I1KGSb0S, android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        if (v10.getId() != VVpVRy.share) {
            super.onClick(v10);
            return;
        }
        CJROrderActionsListView cJROrderActionsListView = this.orderActionsView;
        if (cJROrderActionsListView != null) {
            cJROrderActionsListView.onClick(v10);
        }
    }

    @Override // p237hm.AAnYcst, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            h0P4LE(this, false, true, 1, null);
        }
        Bundle arguments = getArguments();
        this.showOnlyItemDetails = arguments != null ? arguments.getBoolean("recharge.show.item.details") : false;
    }

    @Override // p237hm.I1KGSb0S, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.content_base_os_failed_pending_v8, container, false);
    }

    @Override // p237hm.AAnYcst, androidx.fragment.app.Fragment
    public void onDestroyView() {
        h0P4LE(this, false, false, 3, null);
        super.onDestroyView();
    }

    @Override // p237hm.I1KGSb0S, p237hm.AAnYcst, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putSerializable("tapActionRes", this.tapActionRes);
        outState.putBoolean("isEnterTransitionEnded", this.isEnterTransitionEnded);
        super.onSaveInstanceState(outState);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public void onScrollChanged() {
        ScrollView scrollView = this.scrollView;
        this.scrolledDistance = Math.max(0, scrollView != null ? scrollView.getScrollY() : 0);
    }

    @Override // p237hm.I1KGSb0S, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(VVpVRy.floating_nav_bar);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: ot8ywK, reason: from getter */
    public final p269io.reactivex.rxjava3.subjects.RFQ3AA8 getTitleTextObservable() {
        return this.titleTextObservable;
    }

    public final CJROrderedCart pI1P8L2() {
        CJROrderedCart cJROrderedCart = this.orderedItem;
        if (cJROrderedCart != null) {
            return cJROrderedCart;
        }
        Intrinsics.throwUninitializedPropertyAccessException("orderedItem");
        return null;
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    public void pYrsb(final CJROrderSummaryAction action, final DialogInterface.OnDismissListener dismissListener) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(action, "action");
        String string3 = null;
        try {
            Ql.AAnYcst.eszJ2B0a.rjljd6i(getContext(), AL02fFI.rJCQt16(String.valueOf(zHXKq7().getMOrderCategoryId())), SDKConstants.AI_CANCEL_TRANSACTION_CLICKED, null);
            uwVTjyq();
        } catch (Throwable unused) {
        }
        if (2 == pLwVUFgf().getOrderStatus()) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq7 = zHXKq7();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (cJROrderSummaryViewModelZHXKq7.yRhi0ouT(contextRequireContext, pI1P8L2())) {
                mr1fTNK(action, dismissListener);
                return;
            }
        }
        if (Intrinsics.areEqual(CJROSActionItemV2.INSTANCE.getACTION_TYPE_CANCEL_ORDER_ITEM(), action.getmType())) {
            p206gm.XbU7b.Companion mY3jR = p206gm.XbU7b.INSTANCE;
            CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq8 = zHXKq7();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            String strAkPTh9t = cJROrderSummaryViewModelZHXKq8.akPTh9t(contextRequireContext2, pI1P8L2());
            Context context = getContext();
            String string4 = context != null ? context.getString(Gyx10a.v8_os_cancel_insurence_pst_btn_txt) : null;
            Intrinsics.checkNotNull(string4);
            Context context2 = getContext();
            String string5 = context2 != null ? context2.getString(Gyx10a.v8_os_cancel_insurence_ngtv_btn_txt) : null;
            Intrinsics.checkNotNull(string5);
            Context context3 = getContext();
            if (context3 != null) {
                int i10 = Gyx10a.v8_os_cancel_confirmation_msg_to_original_source_if_completed;
                CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq9 = zHXKq7();
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                string2 = context3.getString(i10, cJROrderSummaryViewModelZHXKq9.owktvLvb(contextRequireContext3, pI1P8L2()));
            } else {
                string2 = null;
            }
            Intrinsics.checkNotNull(string2);
            Context context4 = getContext();
            if (context4 != null) {
                int i11 = Gyx10a.v8_os_cancel_unsurence_sub_msg;
                CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq10 = zHXKq7();
                Context contextRequireContext4 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                string3 = context4.getString(i11, cJROrderSummaryViewModelZHXKq10.owktvLvb(contextRequireContext4, pI1P8L2()));
            }
            String str = string3;
            Intrinsics.checkNotNull(str);
            p206gm.XbU7b xbU7bELbhX59K = mY3jR.eLbhX59K(strAkPTh9t, string4, string5, string2, str, "");
            xbU7bELbhX59K.ncaY0ovd(new DialogInterface.OnClickListener() { // from class: hm.JQAVH
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i12) {
                    VI3TfJlk.aI4k8(this.njNibPNp, dismissListener, action, dialogInterface, i12);
                }
            });
            xbU7bELbhX59K.yhZm6(new DialogInterface.OnDismissListener() { // from class: hm.Lx1jI
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    VI3TfJlk.m4NIP(this.njNibPNp, dialogInterface);
                }
            });
            xbU7bELbhX59K.show(getChildFragmentManager(), p206gm.XbU7b.class.getSimpleName());
            this.isCancelPopupActionPulseSent = false;
            return;
        }
        p206gm.XbU7b.Companion mY3jR2 = p206gm.XbU7b.INSTANCE;
        CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq11 = zHXKq7();
        Context contextRequireContext5 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
        String strAkPTh9t2 = cJROrderSummaryViewModelZHXKq11.akPTh9t(contextRequireContext5, pI1P8L2());
        Context context5 = getContext();
        String string6 = context5 != null ? context5.getString(Gyx10a.v8_os_cancel_insurence_pst_btn_txt) : null;
        Intrinsics.checkNotNull(string6);
        Context context6 = getContext();
        String string7 = context6 != null ? context6.getString(Gyx10a.v8_os_cancel_insurence_ngtv_btn_txt) : null;
        Intrinsics.checkNotNull(string7);
        Context context7 = getContext();
        if (context7 != null) {
            int i12 = Gyx10a.v8_os_cancel_confirmation_msg_to_original_source;
            CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq12 = zHXKq7();
            Context contextRequireContext6 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
            string = context7.getString(i12, cJROrderSummaryViewModelZHXKq12.owktvLvb(contextRequireContext6, pI1P8L2()));
        } else {
            string = null;
        }
        Intrinsics.checkNotNull(string);
        Context context8 = getContext();
        if (context8 != null) {
            int i13 = Gyx10a.v8_os_cancel_unsurence_sub_msg;
            CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq13 = zHXKq7();
            Context contextRequireContext7 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext7, "requireContext(...)");
            string3 = context8.getString(i13, cJROrderSummaryViewModelZHXKq13.owktvLvb(contextRequireContext7, pI1P8L2()));
        }
        String str2 = string3;
        Intrinsics.checkNotNull(str2);
        p206gm.XbU7b xbU7bELbhX59K2 = mY3jR2.eLbhX59K(strAkPTh9t2, string6, string7, string, str2, String.valueOf(pI1P8L2().getSubTotal()));
        xbU7bELbhX59K2.ncaY0ovd(new DialogInterface.OnClickListener() { // from class: hm.Bv3FS
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                VI3TfJlk.xpUQKT(this.njNibPNp, dismissListener, action, dialogInterface, i14);
            }
        });
        xbU7bELbhX59K2.yhZm6(new DialogInterface.OnDismissListener() { // from class: hm.VVpVRy
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                VI3TfJlk.hjl7J(this.njNibPNp, dialogInterface);
            }
        });
        xbU7bELbhX59K2.show(getChildFragmentManager(), p206gm.XbU7b.class.getSimpleName());
        this.isCancelPopupActionPulseSent = false;
    }

    /* JADX INFO: renamed from: qxaeMne0, reason: from getter */
    public final CJROSActionResponseV2 getTapActionRes() {
        return this.tapActionRes;
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    public void rJf1uA1G(DialogInterface.OnClickListener dialogInterface) {
        if (!isAdded() || getContext() == null) {
            return;
        }
        p206gm.Lx1jI.Companion mY3jR = p206gm.Lx1jI.INSTANCE;
        String string = requireContext().getString(Gyx10a.v8_os_action_money_deducted);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = requireContext().getString(Gyx10a.okay_got_it);
        CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq7 = zHXKq7();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        p206gm.Lx1jI lx1jIEszJ2B0a = mY3jR.eszJ2B0a(string, string2, null, cJROrderSummaryViewModelZHXKq7.jAMNa31d(contextRequireContext));
        lx1jIEszJ2B0a.zECWbFJ(dialogInterface);
        lx1jIEszJ2B0a.show(getChildFragmentManager(), p206gm.Lx1jI.class.getSimpleName());
    }

    public final void rTaR0(boolean isEnterTransitionEnded) {
        View view = getView();
        LinearLayout linearLayout = view != null ? (LinearLayout) view.findViewById(VVpVRy.status_main) : null;
        LinearLayout linearLayout2 = linearLayout != null ? linearLayout : null;
        View view2 = getView();
        LinearLayout linearLayout3 = view2 != null ? (LinearLayout) view2.findViewById(VVpVRy.status_recharge_item) : null;
        LinearLayout linearLayout4 = linearLayout3 != null ? linearLayout3 : null;
        if (linearLayout4 != null) {
            Slide slide = new Slide();
            if (!isEnterTransitionEnded) {
                androidx.transition.RFQ3AA8.aXYSYCVY(linearLayout4, slide);
            }
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            CJRFailedPendingOrderDetailsView cJRFailedPendingOrderDetailsView = new CJRFailedPendingOrderDetailsView(contextRequireContext, pI1P8L2(), zHXKq7(), false, this.showOnlyItemDetails, this);
            slide.ivfTYNl(cJRFailedPendingOrderDetailsView);
            linearLayout4.addView(cJRFailedPendingOrderDetailsView);
            if (!this.showOnlyItemDetails && pLwVUFgf().getOrderStatus() == 2) {
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq7 = zHXKq7();
                CJROtherRechargeItemsWidget.Companion lNd998w = CJROtherRechargeItemsWidget.INSTANCE;
                int i10 = 16;
                DefaultConstructorMarker defaultConstructorMarker = null;
                int i11 = 1;
                List list = null;
                CJROtherRechargeItemsWidget cJROtherRechargeItemsWidget = new CJROtherRechargeItemsWidget(contextRequireContext2, cJROrderSummaryViewModelZHXKq7, lNd998w.eszJ2B0a(), i11, list, this, i10, defaultConstructorMarker);
                slide.ivfTYNl(cJROtherRechargeItemsWidget);
                linearLayout4.addView(cJROtherRechargeItemsWidget);
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                CJROtherRechargeItemsWidget cJROtherRechargeItemsWidget2 = new CJROtherRechargeItemsWidget(contextRequireContext3, zHXKq7(), lNd998w.zDWsfFRp(), i11, list, this, i10, defaultConstructorMarker);
                slide.ivfTYNl(cJROtherRechargeItemsWidget2);
                linearLayout4.addView(cJROtherRechargeItemsWidget2);
                Context contextRequireContext4 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                CJROtherRechargeItemsWidget cJROtherRechargeItemsWidget3 = new CJROtherRechargeItemsWidget(contextRequireContext4, zHXKq7(), lNd998w.aXYSYCVY(), i11, list, this, i10, defaultConstructorMarker);
                slide.ivfTYNl(cJROtherRechargeItemsWidget3);
                linearLayout4.addView(cJROtherRechargeItemsWidget3);
                Context contextRequireContext5 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
                CJROtherRechargeItemsWidget cJROtherRechargeItemsWidget4 = new CJROtherRechargeItemsWidget(contextRequireContext5, zHXKq7(), lNd998w.ivfTYNl(), i11, list, this, i10, defaultConstructorMarker);
                slide.ivfTYNl(cJROtherRechargeItemsWidget4);
                linearLayout4.addView(cJROtherRechargeItemsWidget4);
            }
            CJROrderActionsListView.Companion companion = CJROrderActionsListView.INSTANCE;
            Context contextRequireContext6 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
            CJROrderActionsListView cJROrderActionsListViewZDWsfFRp = CJROrderActionsListView.Companion.zDWsfFRp(companion, contextRequireContext6, 1, pI1P8L2(), zHXKq7(), this, false, 32, null);
            this.orderActionsView = cJROrderActionsListViewZDWsfFRp;
            if (cJROrderActionsListViewZDWsfFRp != null) {
                Intrinsics.checkNotNull(cJROrderActionsListViewZDWsfFRp);
                slide.ivfTYNl(cJROrderActionsListViewZDWsfFRp);
                Intrinsics.checkNotNull(linearLayout2);
                linearLayout2.addView(this.orderActionsView);
            }
            if (this.handleActionReadyBroadcastReceiver != null) {
                h0P4LE(this, false, false, 3, null);
            }
            p481pm.AAnYcst.eszJ2B0a.dUI84("onReceivedBroadcast : Fragment: registered READY_LISTENER");
            this.handleActionReadyBroadcastReceiver = new CJREmptyBroadcastReceiver(this);
            ArrayList registeredActionReadyBroadcastReceivers = zHXKq7().getRegisteredActionReadyBroadcastReceivers();
            CJREmptyBroadcastReceiver cJREmptyBroadcastReceiver = this.handleActionReadyBroadcastReceiver;
            Intrinsics.checkNotNull(cJREmptyBroadcastReceiver);
            registeredActionReadyBroadcastReceivers.add(cJREmptyBroadcastReceiver);
            aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(requireContext());
            CJREmptyBroadcastReceiver cJREmptyBroadcastReceiver2 = this.handleActionReadyBroadcastReceiver;
            Intrinsics.checkNotNull(cJREmptyBroadcastReceiver2);
            mY3jRAXYSYCVY.eLbhX59K(cJREmptyBroadcastReceiver2, new IntentFilter("os_action_listener_ready"));
        }
    }

    @Override // p298jm.VI3TfJlk
    public void rezJjFJo(Boolean launchNewScreen) {
        Intrinsics.checkNotNull(launchNewScreen);
        if (launchNewScreen.booleanValue()) {
            return;
        }
        removeProgressDialog();
    }

    public void s6YWl() {
        if (this.showOnlyItemDetails) {
            p206gm.O5Z56VT6 mNeedHelpDialog = getMNeedHelpDialog();
            if (mNeedHelpDialog != null) {
                mNeedHelpDialog.zECWbFJ(false);
                return;
            }
            return;
        }
        p206gm.O5Z56VT6 mNeedHelpDialog2 = getMNeedHelpDialog();
        if (mNeedHelpDialog2 != null) {
            mNeedHelpDialog2.zECWbFJ(pLwVUFgf().getOrderStatus() == 2);
        }
    }

    public final void uQYm2Wum(CJROrderedCart cJROrderedCart) {
        Intrinsics.checkNotNullParameter(cJROrderedCart, "<set-?>");
        this.orderedItem = cJROrderedCart;
    }

    public final void uwVTjyq() {
        CJROrderSummaryProductDetail productDetail;
        try {
            CJROrderedCart cJROrderedCartZnIff = zHXKq7().znIff();
            String str = null;
            CJRAttributes attributes = (cJROrderedCartZnIff == null || (productDetail = cJROrderedCartZnIff.getProductDetail()) == null) ? null : productDetail.getAttributes();
            CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq7 = zHXKq7();
            if (StringsKt.equals(attributes != null ? attributes.getService() : null, SFMiYa.URL_TYPE_METRO, true)) {
                str = "operator_name = " + (attributes != null ? attributes.getOperatorName() : null);
            }
            Bv3FS.MY3jR.eszJ2B0a(cJROrderSummaryViewModelZHXKq7, "cancel_bill_payment_clicked", str, null, null, 12, null);
        } catch (Throwable unused) {
        }
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    public void v5dmPkk(String actionType, String message) {
        Window window;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (getContext() instanceof p298jm.VVpVRy) {
            if (Intrinsics.areEqual(actionType, CJROSActionItemV2.INSTANCE.getACTION_TYPE_SHARE())) {
                Object context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRSharableScreen");
                p298jm.VVpVRy vVpVRy = (p298jm.VVpVRy) context;
                if (message == null && (message = pI1P8L2().getName()) == null) {
                    message = "";
                }
                vVpVRy.jwHWK(message, getView());
                return;
            }
            FragmentActivity activity = getActivity();
            View decorView = (activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView();
            Object context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRSharableScreen");
            p298jm.VVpVRy vVpVRy2 = (p298jm.VVpVRy) context2;
            if (message == null && (message = pI1P8L2().getName()) == null) {
                message = "";
            }
            vVpVRy2.jwHWK(message, decorView);
        }
    }

    @Override // p237hm.I1KGSb0S
    public void verQq(Context context, ViewGroup rootLayout, CJROrderSummary orderSummary, CJROSActionResponseV2 actionResponse, p298jm.Gyx10a rechargeOrderSummaryInteractionListener, View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        CJRRechargeUtilities.INSTANCE.debugLog("Did Nothing when Pending screen refreshed self");
        fHcjTPEy(pLwVUFgf());
        this.adapter.notifyItemRangeChanged(0, this.statusList.size());
        removeProgressDialog();
    }

    @Override // p237hm.I1KGSb0S, p298jm.Lx1jI
    public void vtWRdB6(CJROrderSummary orderSummary) {
        Object next;
        String string;
        ArrayList<CJRTransactionDetails> transactionDetails;
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        if (getActivity() == null || getContext() == null || !isAdded()) {
            return;
        }
        ArrayList<CJROrderedCart> orderedCartList = orderSummary.getOrderedCartList();
        Intrinsics.checkNotNullExpressionValue(orderedCartList, "getOrderedCartList(...)");
        Iterator<T> it2 = orderedCartList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((CJROrderedCart) next).getId() != pI1P8L2().getId());
        CJROrderedCart cJROrderedCart = (CJROrderedCart) next;
        if (cJROrderedCart == null) {
            CJRRechargeUtilities.INSTANCE.debugLog("onOrderSummaryLoaded : open new status screen");
            if (!this.showOnlyItemDetails) {
                super.vtWRdB6(orderSummary);
                return;
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
                return;
            }
            return;
        }
        uQYm2Wum(cJROrderedCart);
        ArrayList arrayList = new ArrayList(this.statusList);
        fHcjTPEy(orderSummary);
        boolean z10 = false;
        int i10 = 0;
        for (Object obj : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (i10 <= 1 && i10 < this.statusList.size()) {
                z10 = !Intrinsics.areEqual(arrayList.get(i10), this.statusList.get(i10));
            }
            i10 = i11;
        }
        if (!z10) {
            if (arrayList.size() != this.statusList.size()) {
                CJRRechargeUtilities.INSTANCE.debugLog("onOrderSummaryLoaded : has refund description");
                this.adapter.notifyItemRangeChanged(0, this.statusList.size());
                return;
            }
            CJRRefund refund = cJROrderedCart.getRefund();
            if (refund != null && (transactionDetails = refund.getTransactionDetails()) != null && (!transactionDetails.isEmpty())) {
                CJRRechargeUtilities.INSTANCE.debugLog("onOrderSummaryLoaded : has refund description & trxn detail");
                this.adapter.notifyItemChanged(this.statusList.size() - 1);
                return;
            }
            if (Intrinsics.areEqual(cJROrderedCart.getItemStatus(), "7") || zHXKq7().bYzRfh(cJROrderedCart) || zHXKq7().bsO5Vo(cJROrderedCart)) {
                return;
            }
            if (zHXKq7().getIsFromPostPaymentScreen() || this.showOnlyItemDetails) {
                if (this.showOnlyItemDetails) {
                    gYrer6(this);
                    return;
                } else {
                    if (getRetryCount() <= 3.0d) {
                        CJRRechargeUtilities.INSTANCE.debugLog("Post : onOrderSummaryLoaded : pool for pending order");
                        super.vtWRdB6(orderSummary);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        CJRRechargeUtilities.INSTANCE.debugLog("onOrderSummaryLoaded : open new status screen");
        if (this.showOnlyItemDetails) {
            if (Intrinsics.areEqual(cJROrderedCart.getItemStatus(), "7")) {
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    activity2.onBackPressed();
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            zHXKq7().getRechargeItemTapActionResMap().remove(Long.valueOf(cJROrderedCart.getId()));
            bundle.putString("recharge.component.name", VI3TfJlk.class.getName());
            gmzPK(zHXKq7(), cJROrderedCart, bundle);
            return;
        }
        if (getContext() != null) {
            p481pm.AAnYcst.eszJ2B0a.dUI84("POS-Fragment:  sent broadcast BROADCAST_ACTION_ORDER_STATE_CHANGED");
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                Intent intent = new Intent("os_action_order_state_changed");
                Bundle arguments = getArguments();
                if (arguments == null || (string = arguments.getString("From")) == null) {
                    string = "";
                }
                intent.putExtra("From", string);
                String id2 = orderSummary.getId();
                intent.putExtra("order_id", id2 != null ? id2 : "");
                Unit unit = Unit.INSTANCE;
                activity3.setResult(10003, intent);
            }
        }
        super.vtWRdB6(orderSummary);
    }

    public final void vxViW(boolean isFromBackPress, boolean isActivityRecreate) {
        if (getContext() == null) {
            return;
        }
        if (isFromBackPress) {
            p481pm.AAnYcst.eszJ2B0a.dUI84("onReceivedBroadcast : Fragment:  onBackPressed");
        }
        if (isActivityRecreate) {
            p481pm.AAnYcst.eszJ2B0a.dUI84("onReceivedBroadcast : Fragment:  onReCreated");
        }
        if (this.handleActionReadyBroadcastReceiver != null) {
            p481pm.AAnYcst.eszJ2B0a.dUI84("onReceivedBroadcast : Fragment: unregistered READY_LISTENER");
            aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(requireContext());
            CJREmptyBroadcastReceiver cJREmptyBroadcastReceiver = this.handleActionReadyBroadcastReceiver;
            Intrinsics.checkNotNull(cJREmptyBroadcastReceiver);
            mY3jRAXYSYCVY.osx7Pl0E(cJREmptyBroadcastReceiver);
            this.handleActionReadyBroadcastReceiver = null;
        }
    }

    @Override // p298jm.VI3TfJlk
    public void xnFvJEz() {
        aVvcBYIN();
    }

    public final void yhHcx(String operatorContactMessage) {
        View view = getView();
        CJROperatorContactDetailsWidget cJROperatorContactDetailsWidget = view != null ? (CJROperatorContactDetailsWidget) view.findViewById(VVpVRy.operator_helpline_details) : null;
        if (net.one97.paytm.recharge.common.utils.JQAVH.aXYSYCVY(operatorContactMessage)) {
            if (cJROperatorContactDetailsWidget != null) {
                cJROperatorContactDetailsWidget.setOperatorContactDetailsMessage(operatorContactMessage);
            }
            if (cJROperatorContactDetailsWidget != null) {
                cJROperatorContactDetailsWidget.setLinkClickListener(new Function0() { // from class: hm.HicDZW
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.gVPJ4(this.njNibPNp);
                    }
                });
            }
            if (cJROperatorContactDetailsWidget != null) {
                ExtensionsKt.qLLw0g(cJROperatorContactDetailsWidget);
            }
        }
    }

    @Override // p237hm.I1KGSb0S
    public void qCGxj(boolean startPaymentProcessing) {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements AXWzg4r {
        public final /* synthetic */ DialogInterface gmzPK;
        public final /* synthetic */ DialogInterface.OnDismissListener vo5p9AUA;
        public final /* synthetic */ CJROrderSummaryAction zYD7SXW6;

        public AAnYcst(DialogInterface.OnDismissListener onDismissListener, DialogInterface dialogInterface, CJROrderSummaryAction cJROrderSummaryAction) {
            this.vo5p9AUA = onDismissListener;
            this.gmzPK = dialogInterface;
            this.zYD7SXW6 = cJROrderSummaryAction;
        }

        @Override // p298jm.AXWzg4r
        public void aXYSYCVY(IJRPaytmDataModel iJRPaytmDataModel, Integer num) {
            VI3TfJlk.this.removeProgressDialog();
            DialogInterface.OnDismissListener onDismissListener = this.vo5p9AUA;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(null);
            }
            VI3TfJlk.this.fXhhr6w(iJRPaytmDataModel, num, this.gmzPK, this.zYD7SXW6, this.vo5p9AUA);
        }

        @Override // p298jm.AXWzg4r
        public void eszJ2B0a(NetworkCustomError error, Integer num) {
            Intrinsics.checkNotNullParameter(error, "error");
            VI3TfJlk.this.removeProgressDialog();
            DialogInterface.OnDismissListener onDismissListener = this.vo5p9AUA;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(null);
            }
            VI3TfJlk.this.oc8Tbfa(error, num);
        }

        @Override // p298jm.AXWzg4r
        public void onActivityResult(int i10, int i11, Intent intent) {
        }
    }
}
