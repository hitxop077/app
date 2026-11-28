package p237hm;

import Jl.MY3jR;
import Jq.nWf.npHpAFFKC;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.VVpVRy;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.DuA2vx;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryActionURLParams;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJROrderedCartInfoObj;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.common.utils.JQAVH;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJROrderActionsListView;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.blueprints.SFWidget;
import p206gm.GU39Hcg;
import p206gm.Lx1jI;
import p206gm.O5Z56VT6;
import p298jm.RFQ3AA8;
import p298jm.XbU7b;
import p360lm.LNd998w;
import p360lm.W7Cnq5;
import p451om.N1vNRFSd;
import p497q7.SFMiYa;
import p562sd.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0006\b&\u0018\u0000 ×\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002Ø\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J#\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u0007J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0013H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u0013H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b%\u0010\u001cJ\u000f\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010\u0007J\u000f\u0010'\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010\u0007J!\u0010+\u001a\u00020\n2\u0006\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u0015H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b4\u0010\u0007J\u0017\u00107\u001a\u00020\n2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\nH\u0016¢\u0006\u0004\b9\u0010\u0007J\u001f\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u00020:2\u0006\u0010*\u001a\u00020\u0015H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u001a2\b\u0010?\u001a\u0004\u0018\u00010>¢\u0006\u0004\b@\u0010AJ\u0019\u0010D\u001a\u00020\n2\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bD\u0010EJ\u0011\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bG\u0010HJ!\u0010M\u001a\u00020\n2\u0006\u0010J\u001a\u00020I2\b\u0010L\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bM\u0010NJ9\u0010U\u001a\u00020T2\u0006\u0010J\u001a\u00020I2\u0006\u0010O\u001a\u00020\u00152\u0006\u0010Q\u001a\u00020P2\u0006\u0010S\u001a\u00020R2\b\u0010L\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bU\u0010VJ!\u0010W\u001a\u00020\n2\u0006\u00101\u001a\u0002002\b\u0010L\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bW\u0010XJ\u0019\u0010[\u001a\u00020\n2\b\u0010Z\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\b[\u0010\\J+\u0010_\u001a\u00020\n2\b\u0010^\u001a\u0004\u0018\u00010]2\u0006\u00101\u001a\u0002002\b\u0010L\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\b_\u0010`J!\u0010c\u001a\u00020\n2\u0006\u0010a\u001a\u00020\u001a2\b\u0010b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bc\u0010dJ-\u0010h\u001a\u00020\n2\b\u0010e\u001a\u0004\u0018\u00010\u001a2\b\u0010f\u001a\u0004\u0018\u00010\u001a2\b\u0010g\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bh\u0010iJ\u001f\u0010j\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u00152\u0006\u00101\u001a\u00020\u001aH\u0016¢\u0006\u0004\bj\u0010kJ\u0017\u0010m\u001a\u00020\n2\u0006\u0010l\u001a\u00020\u001aH\u0016¢\u0006\u0004\bm\u0010nJ3\u0010r\u001a\u00020\n2\"\u0010q\u001a\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(0oj\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(`pH\u0016¢\u0006\u0004\br\u0010sJ!\u0010v\u001a\u00020\n2\u0006\u0010t\u001a\u00020\u001a2\b\u0010u\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bv\u0010dJ'\u0010x\u001a\u00020\n2\u0006\u0010J\u001a\u00020I2\u0006\u0010-\u001a\u00020\u00152\u0006\u0010w\u001a\u00020\rH\u0016¢\u0006\u0004\bx\u0010yJ4\u0010\u007f\u001a\u00020~2\u0006\u0010z\u001a\u00020\u001a2\f\u0010|\u001a\b\u0012\u0004\u0012\u00020\u001a0{2\f\u0010}\u001a\b\u0012\u0004\u0012\u00020\u001a0{H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J*\u0010\u0081\u0001\u001a\u00020\n2\u0006\u0010J\u001a\u00020I2\u0006\u0010*\u001a\u00020\u00152\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0019\u0010\u0083\u0001\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0005\b\u0083\u0001\u00103J\u0011\u0010\u0084\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0084\u0001\u0010\u0007J\u0011\u0010\u0085\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0085\u0001\u0010\u0007J\u0011\u0010\u0086\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0086\u0001\u0010\u0007J\u001b\u0010\u0087\u0001\u001a\u00020\n2\b\u0010b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0005\b\u0087\u0001\u0010nJ\"\u0010\u0088\u0001\u001a\u00020\n2\u0006\u0010J\u001a\u00020I2\u0006\u0010-\u001a\u00020\u0015H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001b\u0010\u008a\u0001\u001a\u00020\n2\b\u0010l\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0005\b\u008a\u0001\u0010nJ+\u0010\u008e\u0001\u001a\u00020\n2\u0007\u0010\u008b\u0001\u001a\u00020\u001a2\u000e\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u008c\u0001H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001b\u0010\u0090\u0001\u001a\u00020\n2\b\u0010l\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0005\b\u0090\u0001\u0010nR,\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R,\u0010 \u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R'\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\bx\u0010¡\u0001\u001a\u0005\b¢\u0001\u0010!\"\u0005\b£\u0001\u0010$R,\u0010«\u0001\u001a\u0005\u0018\u00010¤\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R\u001b\u0010®\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u001c\u0010²\u0001\u001a\u0005\u0018\u00010¯\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R,\u0010º\u0001\u001a\u0005\u0018\u00010³\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R,\u0010Â\u0001\u001a\u0005\u0018\u00010»\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R,\u0010Ê\u0001\u001a\u0005\u0018\u00010Ã\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001R)\u0010Ì\u0001\u001a\u00020~8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001\"\u0006\bÎ\u0001\u0010Ï\u0001R\u001b\u0010Ò\u0001\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R;\u0010Ö\u0001\u001a$\u0012\u0004\u0012\u00020\u001a\u0012\u0005\u0012\u00030Ó\u0001\u0018\u00010oj\u0011\u0012\u0004\u0012\u00020\u001a\u0012\u0005\u0012\u00030Ó\u0001\u0018\u0001`p8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001¨\u0006Ù\u0001"}, d2 = {"Lhm/AAnYcst;", "Lsd/HicDZW;", "Ljm/XbU7b;", "Llm/LNd998w$LNd998w;", "Ljm/RFQ3AA8;", "Llm/RFQ3AA8$MY3jR;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "mOrderSummary", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "mainItem", "dxmdhl6", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "onDestroyView", "", "wPmIc", "()Ljava/lang/String;", "Landroidx/fragment/app/FragmentManager;", "getSupportFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "pLwVUFgf", "()Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "orderedSummary", "zQo6G", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)V", "fNlKEW8", "aVvcBYIN", "removeProgressDialog", "Landroid/view/View;", "v", "orderedCart", "oBgel", "(Landroid/view/View;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "orderedItem", "mpAwBV", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;", "action", "z4RQA", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;)V", "xDFeab8G", "Ljava/io/File;", "file", "hykDcAq", "(Ljava/io/File;)V", "nhkrxQ", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", SFMiYa.CST_WIDGET, "hk3cm", "(Lnet/one97/storefront/widgets/blueprints/SFWidget;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "Lnet/one97/paytm/common/entity/recharge/CJRAttributes;", "productAtts", "catQJwg", "(Lnet/one97/paytm/common/entity/recharge/CJRAttributes;)Ljava/lang/String;", "Ljm/Lx1jI;", "onSummaryListener", "gYrer6", "(Ljm/Lx1jI;)V", "Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;", "getOrderActionClickListener", "()Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "Landroid/content/DialogInterface$OnDismissListener;", "dismissListener", "rNBr2J6", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Landroid/content/DialogInterface$OnDismissListener;)V", "insuranceItem", "", "viewType", "Landroid/view/View$OnClickListener;", "tapActionHandler", "Landroidx/fragment/app/VVpVRy;", "jQ1un5PA", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;ILandroid/view/View$OnClickListener;Landroid/content/DialogInterface$OnDismissListener;)Landroidx/fragment/app/VVpVRy;", "pYrsb", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;Landroid/content/DialogInterface$OnDismissListener;)V", "Landroid/content/DialogInterface$OnClickListener;", "dialogInterface", "rJf1uA1G", "(Landroid/content/DialogInterface$OnClickListener;)V", "Landroid/content/DialogInterface;", "dialog", "mHsPVeZ1", "(Landroid/content/DialogInterface;Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;Landroid/content/DialogInterface$OnDismissListener;)V", "actionType", "message", "v5dmPkk", "(Ljava/lang/String;Ljava/lang/String;)V", "subject", "shareText", SFMiYa.KEY_CONTACT_IMAGEURL, "sgXstV", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "yRhi0ouT", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Ljava/lang/String;)V", "deeplink", "wsnPLH", "(Ljava/lang/String;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "sharedElementsMap", "fDw2PHn", "(Ljava/util/HashMap;)V", "tncTitle", "tncText", "puVo4fuE", "itemArgs", "gmzPK", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Landroid/os/Bundle;)V", "type", "Lio/reactivex/rxjava3/subjects/LNd998w;", "enableActionObservable", "disableActionObservable", "", "p9kPGd", "(Ljava/lang/String;Lio/reactivex/rxjava3/subjects/LNd998w;Lio/reactivex/rxjava3/subjects/LNd998w;)Z", "setupAutoPay", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;)V", "setBillConsent", "o8XBpFs", "i2VlO", "f65E22u", "dqdxF", "pwNLHN6", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "gWHlGdCk", "url", "", "paramsList", "vZVj6pRS", "(Ljava/lang/String;Ljava/util/Set;)V", "pGHyP", "Lnet/one97/paytm/recharge/ordersummary/activity/AJRechargeOrderSummaryActivity;", "njNibPNp", "Lnet/one97/paytm/recharge/ordersummary/activity/AJRechargeOrderSummaryActivity;", "k1LND7E1", "()Lnet/one97/paytm/recharge/ordersummary/activity/AJRechargeOrderSummaryActivity;", "setMBaseOrderSummaryActivity", "(Lnet/one97/paytm/recharge/ordersummary/activity/AJRechargeOrderSummaryActivity;)V", "mBaseOrderSummaryActivity", "Lgm/O5Z56VT6;", "vo5p9AUA", "Lgm/O5Z56VT6;", "mEx3H", "()Lgm/O5Z56VT6;", "setMNeedHelpDialog", "(Lgm/O5Z56VT6;)V", "mNeedHelpDialog", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "lF33E", "tGEOvI2", "Lhm/AAnYcst$MY3jR$MY3jR;", "zYD7SXW6", "Lhm/AAnYcst$MY3jR$MY3jR;", "getMOrderStatus", "()Lhm/AAnYcst$MY3jR$MY3jR;", "setMOrderStatus", "(Lhm/AAnYcst$MY3jR$MY3jR;)V", "mOrderStatus", "xINpNt2d", "Ljava/lang/String;", "invoiceUrl", "Llm/LNd998w;", "fdmP9GD", "Llm/LNd998w;", "invoiceHandler", "Lgm/LNd998w;", "vskcqLTQ", "Lgm/LNd998w;", "getPaymentDetailsBS", "()Lgm/LNd998w;", "setPaymentDetailsBS", "(Lgm/LNd998w;)V", "paymentDetailsBS", "Lgm/AAnYcst;", "pz7TsV", "Lgm/AAnYcst;", "getInsuranceDetailsBS", "()Lgm/AAnYcst;", "setInsuranceDetailsBS", "(Lgm/AAnYcst;)V", "insuranceDetailsBS", "LJl/MY3jR;", "dNE3s", "LJl/MY3jR;", "getInsuranceDialog", "()LJl/MY3jR;", "setInsuranceDialog", "(LJl/MY3jR;)V", "insuranceDialog", "Z", "isShowingProgressDialog", "()Z", "setShowingProgressDialog", "(Z)V", "zigsCJW", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", "appRatingWidget", "", "ca3iT", "Ljava/util/HashMap;", "appRatingWidgetConfig", "bBHqyf", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AAnYcst extends HicDZW implements XbU7b, LNd998w.InterfaceC1549LNd998w, RFQ3AA8, lm.RFQ3AA8.MY3jR {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String xnFvJEz = AAnYcst.class.getSimpleName();

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public HashMap appRatingWidgetConfig;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public MY3jR insuranceDialog;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public LNd998w invoiceHandler;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public CJROrderSummary mOrderSummary;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean isShowingProgressDialog;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AJRechargeOrderSummaryActivity mBaseOrderSummaryActivity;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public p206gm.AAnYcst insuranceDetailsBS;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public O5Z56VT6 mNeedHelpDialog;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public p206gm.LNd998w paymentDetailsBS;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String invoiceUrl;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Companion.EnumC1400MY3jR mOrderStatus;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public SFWidget appRatingWidget;

    /* JADX INFO: renamed from: hm.AAnYcst$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: hm.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public enum EnumC1400MY3jR {
            SUCCESS("SUCCESS"),
            PENDING("PENDING"),
            FAILED("FAILED"),
            PROCESSING("PROCESSING"),
            CANCELLED("CANCELLED");

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            EnumC1400MY3jR(String str) {
            }

            public static EnumEntries<EnumC1400MY3jR> getEntries() {
                return $ENTRIES;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0037, code lost:
        
            if (r0.equals(p497q7.SFMiYa.ITEM_STATUS_235) == false) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0040, code lost:
        
            if (r0.equals("34") == false) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0049, code lost:
        
            if (r0.equals("18") == false) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x004e, code lost:
        
            return p237hm.AAnYcst.Companion.EnumC1400MY3jR.CANCELLED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0061, code lost:
        
            if (r0.equals("6") == false) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00a3, code lost:
        
            return p237hm.AAnYcst.Companion.EnumC1400MY3jR.FAILED;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final p237hm.AAnYcst.Companion.EnumC1400MY3jR eszJ2B0a(net.one97.paytm.common.entity.shopping.CJROrderSummary r4, net.one97.paytm.common.entity.shopping.CJROrderedCart r5) {
            /*
                r3 = this;
                java.lang.String r0 = "orderSummary"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                int r0 = r4.getOrderStatus()
                r1 = 2
                if (r1 != r0) goto La4
                java.lang.String r4 = ""
                if (r5 == 0) goto L16
                java.lang.String r0 = r5.getItemStatus()
                if (r0 != 0) goto L17
            L16:
                r0 = r4
            L17:
                int r1 = r0.hashCode()
                r2 = 54
                if (r1 == r2) goto L5b
                r2 = 55
                if (r1 == r2) goto L4f
                r2 = 1575(0x627, float:2.207E-42)
                if (r1 == r2) goto L43
                r2 = 1633(0x661, float:2.288E-42)
                if (r1 == r2) goto L3a
                r2 = 49684(0xc214, float:6.9622E-41)
                if (r1 == r2) goto L31
                goto L63
            L31:
                java.lang.String r1 = "235"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L4c
                goto L63
            L3a:
                java.lang.String r1 = "34"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto La1
                goto L63
            L43:
                java.lang.String r1 = "18"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L4c
                goto L63
            L4c:
                hm.AAnYcst$MY3jR$MY3jR r4 = p237hm.AAnYcst.Companion.EnumC1400MY3jR.CANCELLED
                return r4
            L4f:
                java.lang.String r1 = "7"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L58
                goto L63
            L58:
                hm.AAnYcst$MY3jR$MY3jR r4 = p237hm.AAnYcst.Companion.EnumC1400MY3jR.SUCCESS
                return r4
            L5b:
                java.lang.String r1 = "6"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto La1
            L63:
                org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L8a
                if (r5 == 0) goto L75
                net.one97.paytm.common.entity.shopping.CJRFullFillmentObject r5 = r5.getFullFillmentOject()     // Catch: java.lang.Exception -> L8a
                if (r5 == 0) goto L75
                java.lang.String r5 = r5.getFulfillmentResponse()     // Catch: java.lang.Exception -> L8a
                if (r5 != 0) goto L74
                goto L75
            L74:
                r4 = r5
            L75:
                r0.<init>(r4)     // Catch: java.lang.Exception -> L8a
                java.lang.String r4 = "in_code"
                java.lang.String r5 = "0"
                java.lang.String r4 = r0.optString(r4, r5)     // Catch: java.lang.Exception -> L8a
                java.lang.String r5 = "optString(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)     // Catch: java.lang.Exception -> L8a
                int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.Exception -> L8a
                goto L8b
            L8a:
                r4 = 0
            L8b:
                r5 = 10
                if (r4 == r5) goto L9e
                r5 = 17
                if (r4 == r5) goto L9e
                r5 = 2000(0x7d0, float:2.803E-42)
                if (r4 == r5) goto L9e
                r5 = 3000(0xbb8, float:4.204E-42)
                if (r4 == r5) goto L9e
                hm.AAnYcst$MY3jR$MY3jR r4 = p237hm.AAnYcst.Companion.EnumC1400MY3jR.PENDING
                goto La0
            L9e:
                hm.AAnYcst$MY3jR$MY3jR r4 = p237hm.AAnYcst.Companion.EnumC1400MY3jR.CANCELLED
            La0:
                return r4
            La1:
                hm.AAnYcst$MY3jR$MY3jR r4 = p237hm.AAnYcst.Companion.EnumC1400MY3jR.FAILED
                return r4
            La4:
                r5 = 4
                int r0 = r4.getOrderStatus()
                if (r5 == r0) goto Lb7
                r5 = 8
                int r4 = r4.getOrderStatus()
                if (r5 != r4) goto Lb4
                goto Lb7
            Lb4:
                hm.AAnYcst$MY3jR$MY3jR r4 = p237hm.AAnYcst.Companion.EnumC1400MY3jR.PENDING
                return r4
            Lb7:
                hm.AAnYcst$MY3jR$MY3jR r4 = p237hm.AAnYcst.Companion.EnumC1400MY3jR.FAILED
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: p237hm.AAnYcst.Companion.eszJ2B0a(net.one97.paytm.common.entity.shopping.CJROrderSummary, net.one97.paytm.common.entity.shopping.CJROrderedCart):hm.AAnYcst$MY3jR$MY3jR");
        }

        public Companion() {
        }
    }

    public static /* synthetic */ void oXxpXY(AAnYcst aAnYcst, CJROrderSummary cJROrderSummary, CJROrderedCart cJROrderedCart, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initializeOrderSummaryRelatedComponents");
        }
        if ((i10 & 2) != 0) {
            cJROrderedCart = null;
        }
        aAnYcst.dxmdhl6(cJROrderSummary, cJROrderedCart);
    }

    public static final void zECWbFJ(View view) {
        view.setEnabled(true);
    }

    @Override // p298jm.RFQ3AA8
    public void aVvcBYIN() {
        this.isShowingProgressDialog = true;
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity = this.mBaseOrderSummaryActivity;
        if (aJRechargeOrderSummaryActivity != null) {
            aJRechargeOrderSummaryActivity.showProgressDialog(getContext(), getString(Gyx10a.please_wait_re));
        }
    }

    public final String catQJwg(CJRAttributes productAtts) {
        StringBuilder sb2 = new StringBuilder();
        if (JQAVH.aXYSYCVY(productAtts != null ? productAtts.getServiceDisplayLabel() : null)) {
            Intrinsics.checkNotNull(productAtts);
            String serviceDisplayLabel = productAtts.getServiceDisplayLabel();
            Intrinsics.checkNotNullExpressionValue(serviceDisplayLabel, "getServiceDisplayLabel(...)");
            sb2.append(StringsKt.trim((CharSequence) serviceDisplayLabel).toString());
        }
        if (JQAVH.aXYSYCVY(productAtts != null ? productAtts.getPayTypeDisplayLabel() : null)) {
            if (!StringsKt.isBlank(sb2)) {
                sb2.append(" ");
            }
            Intrinsics.checkNotNull(productAtts);
            String payTypeDisplayLabel = productAtts.getPayTypeDisplayLabel();
            Intrinsics.checkNotNullExpressionValue(payTypeDisplayLabel, "getPayTypeDisplayLabel(...)");
            sb2.append(StringsKt.trim((CharSequence) payTypeDisplayLabel).toString());
        }
        if (StringsKt.isBlank(sb2)) {
            sb2.append(SFMiYa.URL_TYPE_RECHARGES);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // p298jm.RFQ3AA8
    public void dqdxF(String message) {
        if (JQAVH.aXYSYCVY(message)) {
            Lx1jI lx1jIAXYSYCVY = Lx1jI.INSTANCE.aXYSYCVY(message, true);
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (supportFragmentManager != null) {
                lx1jIAXYSYCVY.show(supportFragmentManager, GU39Hcg.class.getSimpleName());
            }
        }
    }

    public final void dxmdhl6(CJROrderSummary mOrderSummary, CJROrderedCart mainItem) {
        String string;
        CJRAttributes attributes;
        String serviceLabel;
        CJROrderSummaryAction cJROrderSummaryAction;
        CJROrderSummaryActionURLParams urlParams;
        Intrinsics.checkNotNullParameter(mOrderSummary, "mOrderSummary");
        this.mOrderSummary = mOrderSummary;
        if (mainItem == null) {
            CJROrderedCart cJROrderedCart = mOrderSummary.getOrderedCartList().get(0);
            Intrinsics.checkNotNull(cJROrderedCart);
            mainItem = cJROrderedCart;
        }
        this.mOrderStatus = INSTANCE.eszJ2B0a(mOrderSummary, mainItem);
        ArrayList<CJROrderSummaryAction> action = mainItem.getAction();
        this.invoiceUrl = (action == null || (cJROrderSummaryAction = action.get(0)) == null || (urlParams = cJROrderSummaryAction.getUrlParams()) == null) ? null : urlParams.getUrl();
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        int orderStatus = mOrderSummary.getOrderStatus();
        String itemStatus = mainItem.getItemStatus();
        String str = "";
        if (itemStatus == null || (string = itemStatus.toString()) == null) {
            string = "";
        }
        CJROrderSummaryProductDetail productDetail = mainItem.getProductDetail();
        if (productDetail != null && (attributes = productDetail.getAttributes()) != null && (serviceLabel = attributes.getServiceLabel()) != null) {
            str = serviceLabel;
        }
        cJRRechargeUtilities.debugLog("Order Summary Status: " + orderStatus + "/" + string + "/" + str);
        try {
            this.mNeedHelpDialog = O5Z56VT6.INSTANCE.eszJ2B0a(pLwVUFgf());
        } catch (Throwable unused) {
        }
    }

    @Override // p298jm.RFQ3AA8
    public void fDw2PHn(HashMap sharedElementsMap) {
        Intrinsics.checkNotNullParameter(sharedElementsMap, "sharedElementsMap");
        CJRRechargeUtilities.INSTANCE.debugLog("showOrderDetails : called");
        if (getActivity() instanceof AJRechargeOrderSummaryActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity");
            ((AJRechargeOrderSummaryActivity) activity).kZTVc(this.mOrderSummary, false, sharedElementsMap);
        }
    }

    public String fNlKEW8() {
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderedCart cJROrderedCart;
        ArrayList<CJROrderSummaryAction> action;
        CJROrderSummaryAction cJROrderSummaryAction;
        CJROrderSummaryActionURLParams urlParams;
        CJROrderSummary cJROrderSummary = this.mOrderSummary;
        if (cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null || (cJROrderedCart = orderedCartList.get(0)) == null || (action = cJROrderedCart.getAction()) == null || (cJROrderSummaryAction = action.get(0)) == null || (urlParams = cJROrderSummaryAction.getUrlParams()) == null) {
            return null;
        }
        return urlParams.getUrl();
    }

    @Override // p298jm.RFQ3AA8
    public void gWHlGdCk(String deeplink) {
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (deeplink == null) {
            deeplink = "";
        }
        cJRRechargeUtilities.launchDeeplink(contextRequireContext, deeplink, new CJRHomePageItem());
    }

    @Override // p298jm.RFQ3AA8
    public void gYrer6(p298jm.Lx1jI onSummaryListener) {
        throw new NotImplementedError("An operation is not implemented: not implemented");
    }

    @Override // p298jm.RFQ3AA8
    /* JADX INFO: renamed from: getOrderActionClickListener */
    public CJROrderActionsListView getOrderActionsView() {
        return null;
    }

    @Override // p298jm.RFQ3AA8
    public FragmentManager getSupportFragmentManager() {
        if (isAdded()) {
            return getChildFragmentManager();
        }
        return null;
    }

    @Override // p298jm.RFQ3AA8
    public void gmzPK(CJROrderSummaryViewModel viewModel, CJROrderedCart orderedItem, Bundle itemArgs) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        Intrinsics.checkNotNullParameter(itemArgs, "itemArgs");
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity = this.mBaseOrderSummaryActivity;
        if (aJRechargeOrderSummaryActivity != null) {
            Intrinsics.checkNotNull(aJRechargeOrderSummaryActivity);
            if (aJRechargeOrderSummaryActivity.isDestroyed()) {
                return;
            }
            String string = itemArgs.getString("recharge.component.name");
            itemArgs.putSerializable("recharge.show.item.details", Boolean.TRUE);
            itemArgs.putSerializable(SFMiYa.EXTRA_INTENT_RECHARGE_ITEM, orderedItem);
            W7Cnq5.eszJ2B0a.qLLw0g().put(String.valueOf(orderedItem.getId()), viewModel);
            Intent intent = new Intent(this.mBaseOrderSummaryActivity, (Class<?>) AJRechargeOrderSummaryActivity.class);
            AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity2 = this.mBaseOrderSummaryActivity;
            Intrinsics.checkNotNull(aJRechargeOrderSummaryActivity2);
            if (aJRechargeOrderSummaryActivity2.getShowItemDetailsOnly()) {
                intent.setFlags(603979776);
            }
            intent.putExtra("recharge.component.name", string);
            intent.putExtra("recharge.component.args", itemArgs);
            intent.putExtra("item_id", String.valueOf(orderedItem.getId()));
            CJROrderSummary orderSummary = viewModel.getOrderSummary();
            Intrinsics.checkNotNull(orderSummary);
            intent.putExtra("order_id", orderSummary.getId());
            AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity3 = this.mBaseOrderSummaryActivity;
            Intrinsics.checkNotNull(aJRechargeOrderSummaryActivity3);
            intent.putExtra("From", aJRechargeOrderSummaryActivity3.getIntent().getStringExtra("From"));
            startActivityForResult(intent, SFMiYa.REQUEST_CODE_INITIATE_VERIFICATION);
        }
    }

    @Override // p298jm.MY3jR
    public void hk3cm(SFWidget widget, CJROrderedCart orderedCart) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        this.appRatingWidget = widget;
        this.appRatingWidgetConfig = new HashMap();
        CJROrderSummaryProductDetail productDetail = orderedCart.getProductDetail();
        String strCatQJwg = catQJwg(productDetail != null ? productDetail.getAttributes() : null);
        HashMap map = this.appRatingWidgetConfig;
        Intrinsics.checkNotNull(map);
        map.put("vertical", strCatQJwg);
        HashMap map2 = this.appRatingWidgetConfig;
        Intrinsics.checkNotNull(map2);
        CJROrderSummaryProductDetail productDetail2 = orderedCart.getProductDetail();
        map2.put(SFConstants.INTENT_PARAM_VERTICAL_KEY, "recharges-" + (productDetail2 != null ? Long.valueOf(productDetail2.getCategoryId()) : null));
        widget.showWidget(this.appRatingWidgetConfig);
    }

    @Override // p360lm.LNd998w.InterfaceC1549LNd998w
    public void hykDcAq(File file) {
        LNd998w lNd998w;
        Intrinsics.checkNotNullParameter(file, "file");
        removeProgressDialog();
        if (getContext() == null || (lNd998w = this.invoiceHandler) == null) {
            return;
        }
        lNd998w.oyaOvpOs(file);
    }

    @Override // p298jm.RFQ3AA8
    public VVpVRy jQ1un5PA(CJROrderSummaryViewModel viewModel, CJROrderedCart insuranceItem, int viewType, View.OnClickListener tapActionHandler, DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(insuranceItem, "insuranceItem");
        Intrinsics.checkNotNullParameter(tapActionHandler, "tapActionHandler");
        if (this.insuranceDetailsBS == null) {
            p206gm.AAnYcst aAnYcst = new p206gm.AAnYcst();
            this.insuranceDetailsBS = aAnYcst;
            Intrinsics.checkNotNull(aAnYcst);
            aAnYcst.tGEOvI2(dismissListener);
            p206gm.AAnYcst aAnYcst2 = this.insuranceDetailsBS;
            Intrinsics.checkNotNull(aAnYcst2);
            aAnYcst2.zQo6G(this);
            p206gm.AAnYcst aAnYcst3 = this.insuranceDetailsBS;
            Intrinsics.checkNotNull(aAnYcst3);
            aAnYcst3.yhZm6(tapActionHandler);
        }
        Bundle bundle = new Bundle();
        bundle.putInt(SFMiYa.EXTRA_LAYOUT_TYPE, viewType);
        bundle.putSerializable(SFMiYa.EXTRA_INTENT_RECHARGE_ITEM, insuranceItem);
        p206gm.AAnYcst aAnYcst4 = this.insuranceDetailsBS;
        Intrinsics.checkNotNull(aAnYcst4);
        aAnYcst4.setArguments(bundle);
        W7Cnq5.eszJ2B0a.qLLw0g().put(String.valueOf(insuranceItem.getId()), viewModel);
        if (getSupportFragmentManager() != null) {
            p206gm.AAnYcst aAnYcst5 = this.insuranceDetailsBS;
            Intrinsics.checkNotNull(aAnYcst5);
            if (aAnYcst5.getFragmentManager() == null) {
                p206gm.AAnYcst aAnYcst6 = this.insuranceDetailsBS;
                Intrinsics.checkNotNull(aAnYcst6);
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                Intrinsics.checkNotNull(supportFragmentManager);
                aAnYcst6.show(supportFragmentManager, p206gm.AAnYcst.INSTANCE.eszJ2B0a());
            }
        }
        p206gm.AAnYcst aAnYcst7 = this.insuranceDetailsBS;
        Intrinsics.checkNotNull(aAnYcst7);
        return aAnYcst7;
    }

    /* JADX INFO: renamed from: k1LND7E1, reason: from getter */
    public final AJRechargeOrderSummaryActivity getMBaseOrderSummaryActivity() {
        return this.mBaseOrderSummaryActivity;
    }

    /* JADX INFO: renamed from: lF33E, reason: from getter */
    public final CJROrderSummary getMOrderSummary() {
        return this.mOrderSummary;
    }

    /* JADX INFO: renamed from: mEx3H, reason: from getter */
    public final O5Z56VT6 getMNeedHelpDialog() {
        return this.mNeedHelpDialog;
    }

    @Override // p298jm.RFQ3AA8
    public void mHsPVeZ1(DialogInterface dialog, CJROrderSummaryAction action, DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // p298jm.RFQ3AA8
    public void mpAwBV(CJROrderedCart orderedItem) {
        Resources resources;
        Resources resources2;
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        if (getContext() == null) {
            return;
        }
        if (p497q7.Lx1jI.eGN7m5(getContext())) {
            O5Z56VT6 o5z56vt6 = this.mNeedHelpDialog;
            if (o5z56vt6 != null) {
                o5z56vt6.ncaY0ovd(orderedItem);
            }
            O5Z56VT6 o5z56vt7 = this.mNeedHelpDialog;
            if (o5z56vt7 != null) {
                Context context = getContext();
                FragmentManager childFragmentManager = getChildFragmentManager();
                String simpleName = O5Z56VT6.class.getSimpleName();
                fc6oya3h.XbU7b activity = getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.IJRCSTProgressBarHandler");
                o5z56vt7.kizXFy(context, childFragmentManager, simpleName, (DuA2vx) activity, true);
                return;
            }
            return;
        }
        ZQB7k zQB7k = ZQB7k.eszJ2B0a;
        Context context2 = getContext();
        N1vNRFSd n1vNRFSd = N1vNRFSd.NO_CONNECTION;
        p451om.MY3jR mY3jR = p451om.MY3jR.OS_HELP;
        Context context3 = getContext();
        String string = null;
        String string2 = (context3 == null || (resources2 = context3.getResources()) == null) ? null : resources2.getString(Gyx10a.no_connection);
        Context context4 = getContext();
        if (context4 != null && (resources = context4.getResources()) != null) {
            string = resources.getString(Gyx10a.no_internet);
        }
        zQB7k.z3luKc(context2, n1vNRFSd, mY3jR, string2, string);
    }

    @Override // p360lm.LNd998w.InterfaceC1549LNd998w
    public void nhkrxQ() {
        removeProgressDialog();
        p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
        p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.zPJpxWz("OS_DOWNLOAD");
        }
        p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.q1ORKN("UNDEFINED");
        }
        aAnYcstRtsRj.jAM6dcNA("Error while invoice downloading");
        ZQB7k.eszJ2B0a.eTQUrp(aAnYcstRtsRj);
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Context context = getContext();
            Toast.makeText(activity, context != null ? context.getString(Gyx10a.v8_os_invoice_download_failed) : null, 0).show();
        }
    }

    @Override // lm.RFQ3AA8.MY3jR
    public void o8XBpFs() {
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity = this.mBaseOrderSummaryActivity;
        if (aJRechargeOrderSummaryActivity != null) {
            aJRechargeOrderSummaryActivity.dUMDR3(null, true);
        }
    }

    public void oBgel(final View v10, CJROrderedCart orderedCart) {
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity;
        Intrinsics.checkNotNullParameter(v10, "v");
        v10.setEnabled(false);
        v10.postDelayed(new Runnable() { // from class: hm.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                AAnYcst.zECWbFJ(v10);
            }
        }, 200L);
        int id2 = v10.getId();
        if (id2 == Bv3FS.ic_book_again || id2 == Bv3FS.ic_recharge_another_recharge) {
            if (orderedCart == null || (aJRechargeOrderSummaryActivity = this.mBaseOrderSummaryActivity) == null) {
                return;
            }
            CJRBaseOrderSummaryActivity.iKLSkMU1(aJRechargeOrderSummaryActivity, orderedCart, true, false, false, 12, null);
            return;
        }
        if (id2 != Bv3FS.ic_recharge_download_invoice) {
            if (id2 == net.one97.paytm.recharge.VVpVRy.txt_help || id2 == Bv3FS.ic_help || id2 == net.one97.paytm.recharge.VVpVRy.need_help) {
                CJROrderedCart cJROrderedCart = pLwVUFgf().getOrderedCartList().get(0);
                Intrinsics.checkNotNullExpressionValue(cJROrderedCart, "get(...)");
                mpAwBV(cJROrderedCart);
                return;
            }
            return;
        }
        ArrayList<CJROrderSummaryAction> action = orderedCart != null ? orderedCart.getAction() : null;
        ArrayList<CJROrderSummaryAction> arrayList = action != null ? action : null;
        if (arrayList == null || !(!arrayList.isEmpty())) {
            return;
        }
        for (CJROrderSummaryAction cJROrderSummaryAction : arrayList) {
            if (StringsKt.equals(SFMiYa.ORDER_SUMMARY_TYPE_INVOICE, cJROrderSummaryAction.getActionName(), true)) {
                z4RQA(cJROrderSummaryAction);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof AJRechargeOrderSummaryActivity) {
            this.mBaseOrderSummaryActivity = (AJRechargeOrderSummaryActivity) context;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Bundle bundle;
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        cJRRechargeUtilities.debugLog("FJRBaseOrderStatusFragment onCreate " + (savedInstanceState == null ? "" : "recreated") + " start");
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null && (bundle = savedInstanceState.getBundle(SFMiYa.KEY_EXTRA_PARAMS)) != null) {
            setArguments(bundle);
        }
        if (getArguments() == null) {
            cJRRechargeUtilities.debugLog("Unable to show order-status screen as arguments is null : due activity re-create");
            AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity = this.mBaseOrderSummaryActivity;
            if (aJRechargeOrderSummaryActivity != null) {
                aJRechargeOrderSummaryActivity.dUMDR3(null, true);
                return;
            }
            return;
        }
        Bundle arguments = getArguments();
        Intrinsics.checkNotNull(arguments);
        if (!arguments.containsKey("From")) {
            cJRRechargeUtilities.debugLog("Unable to show order-status screen as mFrom is null");
            AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity2 = this.mBaseOrderSummaryActivity;
            if (aJRechargeOrderSummaryActivity2 != null) {
                aJRechargeOrderSummaryActivity2.dUMDR3(null, true);
                return;
            }
            return;
        }
        Bundle arguments2 = getArguments();
        Intrinsics.checkNotNull(arguments2);
        if (arguments2.containsKey(SFMiYa.EXTRA_ORDERED_ITEM)) {
            Bundle arguments3 = getArguments();
            Serializable serializable = arguments3 != null ? arguments3.getSerializable(SFMiYa.EXTRA_ORDERED_ITEM) : null;
            CJROrderSummary cJROrderSummary = serializable instanceof CJROrderSummary ? (CJROrderSummary) serializable : null;
            if (cJROrderSummary != null) {
                oXxpXY(this, cJROrderSummary, null, 2, null);
            } else {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }
        cJRRechargeUtilities.debugLog("FJRBaseOrderStatusFragment onCreate end");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.appRatingWidget = null;
        HashMap map = this.appRatingWidgetConfig;
        if (map != null) {
            map.clear();
        }
        this.appRatingWidgetConfig = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (getArguments() != null) {
            outState.putBundle(SFMiYa.KEY_EXTRA_PARAMS, getArguments());
        }
        super.onSaveInstanceState(outState);
    }

    @Override // p298jm.RFQ3AA8
    public boolean p9kPGd(String type, p269io.reactivex.rxjava3.subjects.LNd998w enableActionObservable, p269io.reactivex.rxjava3.subjects.LNd998w disableActionObservable) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(enableActionObservable, "enableActionObservable");
        Intrinsics.checkNotNullParameter(disableActionObservable, "disableActionObservable");
        return true;
    }

    @Override // p298jm.W7Cnq5
    public CJROrderSummary pLwVUFgf() {
        CJROrderSummary cJROrderSummary = this.mOrderSummary;
        Intrinsics.checkNotNull(cJROrderSummary);
        return cJROrderSummary;
    }

    @Override // p298jm.RFQ3AA8
    public void pYrsb(CJROrderSummaryAction action, DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // p298jm.RFQ3AA8
    public void puVo4fuE(String tncTitle, String tncText) {
        MY3jR mY3jR;
        Intrinsics.checkNotNullParameter(tncTitle, "tncTitle");
        if (!isAdded() || isRemoving()) {
            return;
        }
        if (this.insuranceDialog == null) {
            this.insuranceDialog = new MY3jR();
        }
        Bundle bundle = new Bundle();
        bundle.putString(SFMiYa.TNC_TITLE, tncTitle);
        bundle.putString(SFMiYa.TNC_TEXT, tncText);
        MY3jR mY3jR2 = this.insuranceDialog;
        Intrinsics.checkNotNull(mY3jR2);
        mY3jR2.setArguments(bundle);
        MY3jR mY3jR3 = this.insuranceDialog;
        Intrinsics.checkNotNull(mY3jR3);
        if (mY3jR3.isAdded() || getSupportFragmentManager() == null) {
            return;
        }
        MY3jR mY3jR4 = this.insuranceDialog;
        Intrinsics.checkNotNull(mY3jR4);
        if (mY3jR4.getFragmentManager() != null || (mY3jR = this.insuranceDialog) == null) {
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNull(supportFragmentManager);
        mY3jR.show(supportFragmentManager, xnFvJEz);
    }

    @Override // p298jm.RFQ3AA8
    public void pwNLHN6(CJROrderSummaryViewModel viewModel, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        try {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            ClipData clipDataNewPlainText = ClipData.newPlainText("copyClipLabel", (CharSequence) viewModel.kOOHmYh(context, orderedItem).getFirst());
            Context context2 = getContext();
            Object systemService = context2 != null ? context2.getSystemService("clipboard") : null;
            ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(clipDataNewPlainText);
            }
            Context context3 = getContext();
            Context context4 = getContext();
            Intrinsics.checkNotNull(context4);
            Toast.makeText(context3, context4.getString(Gyx10a.v8_os_action_copy_voucher_code), 0).show();
        } catch (Exception unused) {
        }
    }

    @Override // p298jm.RFQ3AA8
    public void rNBr2J6(CJROrderSummaryViewModel viewModel, DialogInterface.OnDismissListener dismissListener) {
        CJROrderedCart cJROrderedCart;
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        CJROrderedCart cJROrderedCart2;
        CJROrderSummaryProductDetail productDetail2;
        CJRAttributes attributes2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (this.paymentDetailsBS == null) {
            p206gm.LNd998w lNd998w = new p206gm.LNd998w();
            this.paymentDetailsBS = lNd998w;
            Intrinsics.checkNotNull(lNd998w);
            lNd998w.oBgel(viewModel);
            p206gm.LNd998w lNd998w2 = this.paymentDetailsBS;
            Intrinsics.checkNotNull(lNd998w2);
            lNd998w2.oXxpXY(dismissListener);
        }
        ArrayList<CJROrderedCart> orderedCartList = pLwVUFgf().getOrderedCartList();
        String operatorName = null;
        if (StringsKt.equals((orderedCartList == null || (cJROrderedCart2 = orderedCartList.get(0)) == null || (productDetail2 = cJROrderedCart2.getProductDetail()) == null || (attributes2 = productDetail2.getAttributes()) == null) ? null : attributes2.getService(), SFMiYa.URL_TYPE_METRO, true)) {
            ArrayList<CJROrderedCart> orderedCartList2 = pLwVUFgf().getOrderedCartList();
            if (orderedCartList2 != null && (cJROrderedCart = orderedCartList2.get(0)) != null && (productDetail = cJROrderedCart.getProductDetail()) != null && (attributes = productDetail.getAttributes()) != null) {
                operatorName = attributes.getOperatorName();
            }
            operatorName = "operator_name = " + operatorName;
        }
        jm.Bv3FS.MY3jR.eszJ2B0a(viewModel, "payment_details_clicked", operatorName, null, null, 12, null);
        if (getSupportFragmentManager() != null) {
            p206gm.LNd998w lNd998w3 = this.paymentDetailsBS;
            Intrinsics.checkNotNull(lNd998w3);
            if (lNd998w3.getFragmentManager() == null) {
                p206gm.LNd998w lNd998w4 = this.paymentDetailsBS;
                Intrinsics.checkNotNull(lNd998w4);
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                Intrinsics.checkNotNull(supportFragmentManager);
                lNd998w4.show(supportFragmentManager, p206gm.LNd998w.INSTANCE.eszJ2B0a());
            }
        }
    }

    @Override // p298jm.RFQ3AA8
    public void removeProgressDialog() {
        this.isShowingProgressDialog = false;
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity = this.mBaseOrderSummaryActivity;
        if (aJRechargeOrderSummaryActivity != null) {
            aJRechargeOrderSummaryActivity.gYrer6();
        }
    }

    @Override // p298jm.RFQ3AA8
    public void setBillConsent(CJROrderSummaryAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // p298jm.RFQ3AA8
    public void setupAutoPay(CJROrderSummaryViewModel viewModel, CJROrderedCart orderedCart, CJROrderSummaryAction action) {
        Context context;
        String string;
        String operatorDisplayLabel;
        String imageUrl;
        CJRAttributes attributes;
        String vertical;
        String brandName;
        String service;
        CJRAttributes attributes2;
        String str = "";
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        Intrinsics.checkNotNullParameter(action, "action");
        if (getContext() == null || !isAdded()) {
            return;
        }
        CJROrderSummaryProductDetail productDetail = orderedCart.getProductDetail();
        try {
            HashMap map = new HashMap();
            if (productDetail == null || (vertical = productDetail.getVertical()) == null) {
                vertical = "";
            }
            map.put(Ac.RFQ3AA8.GA_KEY_AUTOMATIC_PAYMENT_VERTICAL, vertical);
            if (productDetail == null || (brandName = productDetail.getBrandName()) == null) {
                brandName = "";
            }
            map.put(Ac.RFQ3AA8.GA_KEY_AUTOMATIC_PAYMENT_OPERATOR, brandName);
            map.put(Ac.RFQ3AA8.GA_KEY_AUTOMATIC_PAYMENT_AMOUNT, Double.valueOf(orderedCart.getTotalPrice()));
            map.put("user_id", p497q7.Lx1jI.mdZSo(getContext()));
            if (productDetail == null || (attributes2 = productDetail.getAttributes()) == null || (service = attributes2.getService()) == null) {
                service = "";
            }
            map.put(Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_SERVICE_TYPE, service);
            Object obj = map.get(Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_SERVICE_TYPE);
            if (obj == null) {
                obj = "";
            }
            map.put("service_type", obj);
            Ql.AAnYcst aAnYcst = Ql.AAnYcst.eszJ2B0a;
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            aAnYcst.zDWsfFRp(Ac.RFQ3AA8.GTM_EVENT_AUTOMATIC_PAYMENT_SUMMARY_SCREEN_AUTOMATIC_CLICKED, map, context2);
        } catch (Throwable unused) {
        }
        if (!ZQB7k.rJCQt16(getContext()) || (context = getContext()) == null) {
            return;
        }
        String rechargeNumber = orderedCart.getRechargeNumber();
        Intrinsics.checkNotNullExpressionValue(rechargeNumber, "getRechargeNumber(...)");
        CJROrderSummaryProductDetail productDetail2 = orderedCart.getProductDetail();
        if (productDetail2 == null || (string = Long.valueOf(productDetail2.getId()).toString()) == null) {
            string = "";
        }
        CJROrderSummaryProductDetail productDetail3 = orderedCart.getProductDetail();
        if (productDetail3 == null || (attributes = productDetail3.getAttributes()) == null || (operatorDisplayLabel = attributes.getOperatorDisplayLabel()) == null) {
            operatorDisplayLabel = "";
        }
        CJROrderSummaryProductDetail productDetail4 = orderedCart.getProductDetail();
        if (productDetail4 != null && (imageUrl = productDetail4.getImageUrl()) != null) {
            str = imageUrl;
        }
        ZQB7k.sMxPLer(context, rechargeNumber, string, operatorDisplayLabel, str);
    }

    @Override // p298jm.RFQ3AA8
    public void sgXstV(String subject, String shareText, String imageUrl) {
        if (getContext() instanceof p298jm.VVpVRy) {
            if (getContext() instanceof DuA2vx) {
                Object context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.IJRCSTProgressBarHandler");
                ((DuA2vx) context).show();
            }
            Object context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRSharableScreen");
            p298jm.VVpVRy vVpVRy = (p298jm.VVpVRy) context2;
            if (subject == null) {
                subject = "";
            }
            if (shareText == null) {
                shareText = "";
            }
            vVpVRy.sgXstV(subject, shareText, imageUrl);
        }
    }

    public final void tGEOvI2(CJROrderSummary cJROrderSummary) {
        this.mOrderSummary = cJROrderSummary;
    }

    @Override // p298jm.RFQ3AA8
    public void v5dmPkk(String actionType, String message) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
    }

    @Override // p298jm.RFQ3AA8
    public void vZVj6pRS(String url, Set paramsList) {
        String convFee;
        CJROrderedCartInfoObj infoObject;
        String aggregateItemPrice;
        Double doubleOrNull;
        CJROrderSummaryProductDetail productDetail;
        ArrayList<CJROrderedCart> orderedCartList;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(paramsList, "paramsList");
        try {
            CJROrderSummary cJROrderSummary = this.mOrderSummary;
            CJROrderedCart cJROrderedCart = (cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null) ? null : orderedCartList.get(0);
            CJRAttributes attributes = (cJROrderedCart == null || (productDetail = cJROrderedCart.getProductDetail()) == null) ? null : productDetail.getAttributes();
            Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
            Iterator it2 = paramsList.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (Intrinsics.areEqual(str, "amount")) {
                    double dDoubleValue = (cJROrderedCart == null || (aggregateItemPrice = cJROrderedCart.getAggregateItemPrice()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(aggregateItemPrice)) == null) ? 0.0d : doubleOrNull.doubleValue();
                    if (cJROrderedCart == null || (infoObject = cJROrderedCart.getInfoObject()) == null || (convFee = infoObject.getPgCf()) == null) {
                        convFee = cJROrderedCart != null ? cJROrderedCart.getConvFee() : null;
                        if (convFee == null) {
                            convFee = "0";
                        }
                    }
                    Double doubleOrNull2 = StringsKt.toDoubleOrNull(convFee);
                    builderBuildUpon.appendQueryParameter(str, String.valueOf(dDoubleValue + (doubleOrNull2 != null ? doubleOrNull2.doubleValue() : 0.0d)));
                } else if (Intrinsics.areEqual(str, "note")) {
                    builderBuildUpon.appendQueryParameter(str, (attributes != null ? attributes.getServiceDisplayLabel() : null) + " " + (attributes != null ? attributes.getPayTypeDisplayLabel() : null));
                }
            }
            url = builderBuildUpon.build().toString();
        } catch (Throwable unused) {
        }
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        cJRRechargeUtilities.launchDeeplink(contextRequireContext, url, new CJRHomePageItem());
    }

    public String wPmIc() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("From") : null;
        return TextUtils.isEmpty(string) ? "" : string;
    }

    @Override // p298jm.RFQ3AA8
    public void wsnPLH(String deeplink) {
        p360lm.RFQ3AA8 mRepeatRetryOrderHandler;
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity = this.mBaseOrderSummaryActivity;
        if (aJRechargeOrderSummaryActivity != null && (mRepeatRetryOrderHandler = aJRechargeOrderSummaryActivity.getMRepeatRetryOrderHandler()) != null) {
            mRepeatRetryOrderHandler.qLLw0g(this);
        }
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity2 = this.mBaseOrderSummaryActivity;
        if (aJRechargeOrderSummaryActivity2 != null) {
            aJRechargeOrderSummaryActivity2.b1ifR025(deeplink);
        }
    }

    @Override // p360lm.LNd998w.InterfaceC1549LNd998w
    public void xDFeab8G() {
        removeProgressDialog();
    }

    @Override // p298jm.RFQ3AA8
    public void yRhi0ouT(CJROrderedCart orderedItem, String action) {
        CJRAttributes attributes;
        p360lm.RFQ3AA8 mRepeatRetryOrderHandler;
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        Intrinsics.checkNotNullParameter(action, "action");
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity = this.mBaseOrderSummaryActivity;
        if (aJRechargeOrderSummaryActivity != null && (mRepeatRetryOrderHandler = aJRechargeOrderSummaryActivity.getMRepeatRetryOrderHandler()) != null) {
            mRepeatRetryOrderHandler.qLLw0g(this);
        }
        CJROSActionItemV2.Companion companion = CJROSActionItemV2.INSTANCE;
        boolean zAreEqual = Intrinsics.areEqual(action, companion.getACTION_TYPE_REDIRECT_TO_CATEGORY());
        boolean z10 = !zAreEqual;
        CJROrderSummaryProductDetail productDetail = orderedItem.getProductDetail();
        boolean z11 = (zAreEqual || StringsKt.equals("prepaid", (productDetail == null || (attributes = productDetail.getAttributes()) == null) ? null : attributes.getPaytype(), true) || Intrinsics.areEqual(action, companion.getACTION_TYPE_REPEAT_WITHOUT_AMOUNT())) ? false : true;
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity2 = this.mBaseOrderSummaryActivity;
        if (aJRechargeOrderSummaryActivity2 != null) {
            aJRechargeOrderSummaryActivity2.qfNLGfG(orderedItem, z10, z11, Intrinsics.areEqual(action, companion.getACTION_TYPE_REDIRECT_TO_CHAT()));
        }
    }

    @Override // p298jm.RFQ3AA8
    public void z4RQA(CJROrderSummaryAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        aVvcBYIN();
        if (this.invoiceHandler == null) {
            LNd998w.MY3jR mY3jR = LNd998w.xnFvJEz;
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            String strWPmIc = wPmIc();
            if (strWPmIc == null) {
                strWPmIc = "";
            }
            this.invoiceHandler = mY3jR.aXYSYCVY(context, this, this, strWPmIc);
        }
        LNd998w lNd998w = this.invoiceHandler;
        Intrinsics.checkNotNull(lNd998w);
        lNd998w.rjljd6i("tab_action_download", action, p481pm.AAnYcst.eszJ2B0a.rtsRj());
    }

    public void zQo6G(CJROrderSummary orderedSummary) {
        Intrinsics.checkNotNullParameter(orderedSummary, "orderedSummary");
        this.mOrderSummary = orderedSummary;
    }

    @Override // p298jm.RFQ3AA8
    public void pGHyP(String deeplink) {
        try {
            deeplink = ((Object) deeplink) + npHpAFFKC.pGRgYlAtug + pLwVUFgf().getOrderedCartList().get(0).getProductDetail().getId();
            Map<String, String> rechargeConfiguration = pLwVUFgf().getOrderedCartList().get(0).getRechargeConfiguration();
            Intrinsics.checkNotNullExpressionValue(rechargeConfiguration, "getRechargeConfiguration(...)");
            for (Map.Entry<String, String> entry : rechargeConfiguration.entrySet()) {
                String key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                if (StringsKt.contains$default((CharSequence) key, (CharSequence) "recharge_number", false, 2, (Object) null)) {
                    deeplink = ((Object) deeplink) + "&" + ((Object) entry.getKey()) + SFMiYa.EQUAL_TO + ((Object) entry.getValue());
                }
            }
        } catch (Throwable unused) {
        }
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (deeplink == null) {
            deeplink = "";
        }
        cJRRechargeUtilities.launchDeeplink(contextRequireContext, deeplink, new CJRHomePageItem());
    }

    @Override // p298jm.RFQ3AA8
    public void f65E22u() {
    }

    @Override // lm.RFQ3AA8.MY3jR
    public void i2VlO() {
    }

    @Override // p298jm.RFQ3AA8
    public void rJf1uA1G(DialogInterface.OnClickListener dialogInterface) {
    }
}
