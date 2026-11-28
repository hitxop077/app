package p237hm;

import Sl.HicDZW;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.B7egvu;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.RkdvoZ;
import androidx.transition.Transition;
import com.google.android.material.appbar.AppBarLayout;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryActionURLParams;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.paytm.recharge.AXWzg4r;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.common.widget.CJRRechargeAdWidgetLayout;
import net.one97.paytm.recharge.common.widget.SubtitleCollapsingToolbarLayout;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionCheckModel;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionItemModel;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJRBBPSWidget;
import net.one97.paytm.recharge.ordersummary.widget.CJRBaseRechargePromotionalBannerView;
import net.one97.paytm.recharge.ordersummary.widget.CJRBaseRechargePromotionalBannerViewV2;
import net.one97.paytm.recharge.ordersummary.widget.CJROrderActionsListView;
import net.one97.paytm.recharge.ordersummary.widget.CJRPaymentReminderWidgetV8;
import net.one97.paytm.recharge.ordersummary.widget.CJRPaymentSubscriptionWidget;
import net.one97.paytm.recharge.ordersummary.widget.CJRPromoAppliedWidget;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import p298jm.Bv3FS;
import p298jm.SFMiYa;
import p497q7.Lx1jI;
import ypmo8tp.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¦\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u0016J)\u0010#\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0013H\u0016¢\u0006\u0004\b&\u0010\u0016J!\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010\u0004J\u0019\u0010+\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b+\u0010\u0016J\u0017\u0010,\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u001bH\u0004¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\t¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0005H\u0014¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0014¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u001bH\u0016¢\u0006\u0004\b4\u0010-J\u000f\u00105\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u0010\u0004J\u0019\u00107\u001a\u00020\t2\b\u00106\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b7\u0010-J\u0019\u00108\u001a\u00020\t2\b\u00106\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b8\u0010-J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J)\u0010@\u001a\u00020\t2\u0006\u0010=\u001a\u00020<2\u0006\u0010\u001a\u001a\u00020\u00052\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ3\u0010E\u001a\u00020\t2\"\u0010D\u001a\u001e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u001b0Bj\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u001b`CH\u0016¢\u0006\u0004\bE\u0010FJ3\u0010L\u001a\u00020K2\u0006\u0010G\u001a\u00020<2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020<0H2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020<0HH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\t2\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010T\u001a\u00020\t2\b\u0010S\u001a\u0004\u0018\u00010R¢\u0006\u0004\bT\u0010UJ\u0011\u0010W\u001a\u0004\u0018\u00010VH\u0016¢\u0006\u0004\bW\u0010XJ!\u0010[\u001a\u00020\t2\u0006\u0010Y\u001a\u00020<2\b\u0010Z\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\tH\u0016¢\u0006\u0004\b]\u0010\u0004J\u0019\u0010_\u001a\u00020\t2\b\u0010^\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b_\u0010-J\u000f\u0010`\u001a\u00020\tH\u0016¢\u0006\u0004\b`\u0010\u0004R\u0016\u0010c\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010\f\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010l\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010n\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010kR\u0014\u0010p\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010iR>\u0010D\u001a\u001e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u001b0Bj\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u001b`C8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010FR$\u0010}\u001a\u0004\u0018\u00010v8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R(\u0010\u0085\u0001\u001a\u00020~8\u0004@\u0004X\u0084.¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001b\u0010\u0088\u0001\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001a\u0010\u008c\u0001\u001a\u00030\u0089\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001b\u0010\u009b\u0001\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R \u0010I\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R \u0010J\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009d\u0001R\u001c\u0010¢\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001c\u0010¦\u0001\u001a\u0005\u0018\u00010£\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0016\u0010¨\u0001\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b§\u0001\u0010iR\u0018\u0010ª\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b©\u0001\u0010iR\u0018\u0010¬\u0001\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b«\u0001\u0010bR\u0018\u0010®\u0001\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u00ad\u0001\u0010bR\u001c\u0010²\u0001\u001a\u0005\u0018\u00010¯\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001c\u0010¶\u0001\u001a\u0005\u0018\u00010³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u001c\u0010º\u0001\u001a\u0005\u0018\u00010·\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u001c\u0010¾\u0001\u001a\u0005\u0018\u00010»\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001c\u0010Â\u0001\u001a\u0005\u0018\u00010¿\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u001c\u0010Ä\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010\u008b\u0001R\u001c\u0010È\u0001\u001a\u0005\u0018\u00010Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u001c\u0010Ê\u0001\u001a\u0005\u0018\u00010Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ç\u0001R\u001c\u0010Î\u0001\u001a\u0005\u0018\u00010Ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u001c\u0010Ò\u0001\u001a\u0005\u0018\u00010Ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001¨\u0006Ó\u0001"}, d2 = {"Lhm/AL02fFI;", "LSl/HicDZW;", "Lnet/one97/paytm/recharge/ordersummary/widget/AAnYcst$MY3jR;", "<init>", "()V", "", "totalScrollRange", "newVerticalOffset", "toolbarHeight", "", "ybuvckV", "(III)V", "statusColor", "pkC1aPfm", "(IIII)V", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedCart", "b4SuACK", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "outState", "onSaveInstanceState", SFConstants.VIEW, "nXpFZpm", "(Landroid/view/View;Landroid/os/Bundle;)V", "vX83xAS8", "lJbmTkk", "mJ8rD82V", "(Landroid/view/View;)V", "cAStK", "aDAs2Wj", "()I", "Landroid/text/SpannableString;", "zHXKq7", "()Landroid/text/SpannableString;", "yuVF0a", "onStart", "viewDetailsBtn", "s6YWl", "aIDER", "Landroid/widget/LinearLayout$LayoutParams;", "oUtADv", "()Landroid/widget/LinearLayout$LayoutParams;", "", Item.KEY_TAG, "", "hawkEyeModel", "ot8ywK", "(Ljava/lang/String;ILjava/lang/Object;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "sharedElementsMap", "fDw2PHn", "(Ljava/util/HashMap;)V", "type", "Lio/reactivex/rxjava3/subjects/LNd998w;", "enableActionObservable", "disableActionObservable", "", "p9kPGd", "(Ljava/lang/String;Lio/reactivex/rxjava3/subjects/LNd998w;Lio/reactivex/rxjava3/subjects/LNd998w;)Z", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;", "action", "setBillConsent", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;)V", "Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionCheckModel;", "response", "mr1fTNK", "(Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionCheckModel;)V", "Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;", "getOrderActionClickListener", "()Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;", "actionType", "message", "v5dmPkk", "(Ljava/lang/String;Ljava/lang/String;)V", "onDestroyView", "v", "onClick", "f65E22u", "rNBr2J6", "Z", "isHitRectInitializedWithSize", "Landroid/graphics/Rect;", "gWHlGdCk", "Landroid/graphics/Rect;", "hitRectToolbar", "mmRtg", "I", "iAc5tE", "Ljava/lang/Integer;", "SYSTEM_UI_VISIBILITY_DARK", "jjhZYMmG", "SYSTEM_UI_VISIBILITY_LIGHT", "xDFeab8G", "CARD_TOP_MARGIN_NEGATIVE", "kTQyJgB", "Ljava/util/HashMap;", "vxViW", "()Ljava/util/HashMap;", "setSharedElementsMap", "Landroidx/fragment/app/Fragment;", "qfNLGfG", "Landroidx/fragment/app/Fragment;", "h0P4LE", "()Landroidx/fragment/app/Fragment;", "setStorefrontCategoryFragment", "(Landroidx/fragment/app/Fragment;)V", "storefrontCategoryFragment", "Landroid/animation/ObjectAnimator;", "iKLSkMU1", "Landroid/animation/ObjectAnimator;", "rTaR0", "()Landroid/animation/ObjectAnimator;", "i73tA", "(Landroid/animation/ObjectAnimator;)V", "cardViewScaleUpAnimation", "pl7gz", "Ljava/lang/Boolean;", "isAppBarLayoutCollapsed", "Landroid/widget/LinearLayout;", "dUMDR3", "Landroid/widget/LinearLayout;", "topLinearLayout", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRPaymentReminderWidgetV8;", "utI2b6", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRPaymentReminderWidgetV8;", "paymentAutomaticWidget", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRPaymentSubscriptionWidget;", "qIFPdAS", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRPaymentSubscriptionWidget;", "paymentSubscriptionWidget", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRBaseRechargePromotionalBannerView;", "rIHX3", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRBaseRechargePromotionalBannerView;", "storefrontWidget", "rVVCuD", "Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;", "orderActionsView", "jG3Kcwxd", "Lio/reactivex/rxjava3/subjects/LNd998w;", "pLwVUFgf", "Lnet/one97/paytm/recharge/common/widget/CJRRechargeAdWidgetLayout;", "x7Pg0Y", "Lnet/one97/paytm/recharge/common/widget/CJRRechargeAdWidgetLayout;", "adsWidget", "Lnet/one97/paytm/recharge/ordersummary/widget/AAnYcst;", "lMYBjm1Z", "Lnet/one97/paytm/recharge/ordersummary/widget/AAnYcst;", "mFloatingBarWidgetHandler", "fhDfH", "HIDE_THRESHOLD", "xKNXp", "scrolledDistance", "w8CBmK", "controlsVisible", "yTL1Gt", "isViewReCreated", "Landroidx/core/widget/NestedScrollView;", "cYUiV", "Landroidx/core/widget/NestedScrollView;", "nestedScrollView", "Landroidx/appcompat/widget/Toolbar;", "v89owQ", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "Landroidx/constraintlayout/widget/ConstraintLayout;", "pJRO5", "Landroidx/constraintlayout/widget/ConstraintLayout;", "custom_toolbar", "Lcom/google/android/material/appbar/AppBarLayout;", "t6vEnjR", "Lcom/google/android/material/appbar/AppBarLayout;", "appbar_layout", "Landroid/widget/FrameLayout;", "gCEutX", "Landroid/widget/FrameLayout;", "floating_nav_bar", "fuOP47Cb", "container_parallax_status", "Landroid/widget/TextView;", "rpQQ1bZ", "Landroid/widget/TextView;", "recharge_title", "j22Ow9vN", "recharge_amount", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "e6J7pX", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "treeObserver", "Landroidx/core/widget/NestedScrollView$N1vNRFSd;", "n9X1Hwmn", "Landroidx/core/widget/NestedScrollView$N1vNRFSd;", "scrollListener", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AL02fFI extends HicDZW implements net.one97.paytm.recharge.ordersummary.widget.AAnYcst.MY3jR {

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public NestedScrollView nestedScrollView;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public LinearLayout topLinearLayout;

    /* JADX INFO: renamed from: e6J7pX, reason: from kotlin metadata */
    public ViewTreeObserver.OnGlobalLayoutListener treeObserver;

    /* JADX INFO: renamed from: fuOP47Cb, reason: from kotlin metadata */
    public LinearLayout container_parallax_status;

    /* JADX INFO: renamed from: gCEutX, reason: from kotlin metadata */
    public FrameLayout floating_nav_bar;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public Rect hitRectToolbar;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public ObjectAnimator cardViewScaleUpAnimation;

    /* JADX INFO: renamed from: j22Ow9vN, reason: from kotlin metadata */
    public TextView recharge_amount;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public p269io.reactivex.rxjava3.subjects.LNd998w enableActionObservable;

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public net.one97.paytm.recharge.ordersummary.widget.AAnYcst mFloatingBarWidgetHandler;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public int statusColor;

    /* JADX INFO: renamed from: n9X1Hwmn, reason: from kotlin metadata */
    public NestedScrollView.N1vNRFSd scrollListener;

    /* JADX INFO: renamed from: pJRO5, reason: from kotlin metadata */
    public ConstraintLayout custom_toolbar;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public p269io.reactivex.rxjava3.subjects.LNd998w disableActionObservable;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public Boolean isAppBarLayoutCollapsed;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public CJRPaymentSubscriptionWidget paymentSubscriptionWidget;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public Fragment storefrontCategoryFragment;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public CJRBaseRechargePromotionalBannerView storefrontWidget;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public boolean isHitRectInitializedWithSize;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public CJROrderActionsListView orderActionsView;

    /* JADX INFO: renamed from: rpQQ1bZ, reason: from kotlin metadata */
    public TextView recharge_title;

    /* JADX INFO: renamed from: t6vEnjR, reason: from kotlin metadata */
    public AppBarLayout appbar_layout;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public CJRPaymentReminderWidgetV8 paymentAutomaticWidget;

    /* JADX INFO: renamed from: v89owQ, reason: from kotlin metadata */
    public Toolbar toolbar;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public CJRRechargeAdWidgetLayout adsWidget;

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public int scrolledDistance;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public boolean isViewReCreated;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public Integer SYSTEM_UI_VISIBILITY_DARK = 0;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public Integer SYSTEM_UI_VISIBILITY_LIGHT = 0;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public final int CARD_TOP_MARGIN_NEGATIVE = Lx1jI.bsO5Vo(-42);

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public HashMap sharedElementsMap = new HashMap(2);

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public final int HIDE_THRESHOLD = Lx1jI.bsO5Vo(100);

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public boolean controlsVisible = true;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ItX6BnZf {
        @Override // ypmo8tp.ItX6BnZf
        public void zDWsfFRp(List list, Map map) {
            super.zDWsfFRp(list, map);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements ViewTreeObserver.OnGlobalLayoutListener {
        public LNd998w() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTreeObserver viewTreeObserver;
            NestedScrollView nestedScrollView = AL02fFI.this.nestedScrollView;
            if (nestedScrollView != null && (viewTreeObserver = nestedScrollView.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            AL02fFI.this.hYBrF(new Rect());
            NestedScrollView nestedScrollView2 = AL02fFI.this.nestedScrollView;
            if (nestedScrollView2 != null) {
                nestedScrollView2.getHitRect(AL02fFI.this.getScrollBounds());
            }
            int[] iArr = {0, 0};
            NestedScrollView nestedScrollView3 = AL02fFI.this.nestedScrollView;
            if (nestedScrollView3 != null) {
                nestedScrollView3.getLocationOnScreen(iArr);
            }
            Rect rectZqnm7T = AL02fFI.this.getScrollBounds();
            if (rectZqnm7T != null) {
                rectZqnm7T.left = iArr[0];
            }
            Rect rectZqnm7T2 = AL02fFI.this.getScrollBounds();
            if (rectZqnm7T2 != null) {
                rectZqnm7T2.top = iArr[1];
            }
            AL02fFI.this.hitRectToolbar = new Rect();
            Toolbar toolbar = AL02fFI.this.toolbar;
            if (toolbar != null) {
                toolbar.getHitRect(AL02fFI.this.hitRectToolbar);
            }
            Rect rect = AL02fFI.this.hitRectToolbar;
            Intrinsics.checkNotNull(rect);
            if (rect.bottom != 0) {
                AL02fFI.this.isHitRectInitializedWithSize = true;
            }
            int[] iArr2 = {0, 0};
            Toolbar toolbar2 = AL02fFI.this.toolbar;
            if (toolbar2 != null) {
                toolbar2.getLocationOnScreen(iArr2);
            }
            Intrinsics.checkNotNullExpressionValue(Arrays.toString(iArr2), "toString(...)");
            Rect rect2 = AL02fFI.this.hitRectToolbar;
            if (rect2 != null) {
                rect2.left = iArr2[0];
            }
            Rect rect3 = AL02fFI.this.hitRectToolbar;
            if (rect3 != null) {
                rect3.top = iArr2[1];
            }
            NestedScrollView nestedScrollView4 = AL02fFI.this.nestedScrollView;
            if (nestedScrollView4 != null) {
                AL02fFI.this.yuVF0a(nestedScrollView4);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AnimatorListenerAdapter {
        public final /* synthetic */ View aXYSYCVY;

        public RFQ3AA8(View view) {
            this.aXYSYCVY = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            AL02fFI aL02fFI = AL02fFI.this;
            View view = this.aXYSYCVY;
            if (aL02fFI.getStorefrontCategoryFragment() instanceof SFMiYa) {
                HashMap sharedElementsMap = aL02fFI.getSharedElementsMap();
                RkdvoZ storefrontCategoryFragment = aL02fFI.getStorefrontCategoryFragment();
                Intrinsics.checkNotNull(storefrontCategoryFragment, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRSharedElementProvider");
                sharedElementsMap.putAll(((SFMiYa) storefrontCategoryFragment).getSharedElementMap());
            }
            try {
                HashMap sharedElementsMap2 = aL02fFI.getSharedElementsMap();
                String strCeTXybVl = B7egvu.ceTXybVl(view);
                Intrinsics.checkNotNull(strCeTXybVl);
                sharedElementsMap2.put(strCeTXybVl, view);
            } catch (Exception unused) {
            }
            AL02fFI.this.yCg4C59z();
            AL02fFI aL02fFI2 = AL02fFI.this;
            AL02fFI.super.fDw2PHn(aL02fFI2.getSharedElementsMap());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Ml.LNd998w {
        public XbU7b() {
        }

        @Override // Ml.LNd998w
        public void aXYSYCVY(boolean z10) {
            if (z10) {
                AL02fFI.this.mr1fTNK(null);
            }
        }

        @Override // Ml.LNd998w
        public void eLbhX59K() {
            CJRPaymentReminderWidgetV8 cJRPaymentReminderWidgetV8 = AL02fFI.this.paymentAutomaticWidget;
            if (cJRPaymentReminderWidgetV8 != null) {
                cJRPaymentReminderWidgetV8.setAutomaticResponse(AL02fFI.this.gPR8wSDL().getAutomaticSubscriptionStatusResponse());
            }
        }

        @Override // Ml.LNd998w
        public void eszJ2B0a(CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel) {
            CJRPaymentReminderWidgetV8 cJRPaymentReminderWidgetV8 = AL02fFI.this.paymentAutomaticWidget;
            if (cJRPaymentReminderWidgetV8 != null) {
                cJRPaymentReminderWidgetV8.setAutomaticResponse(null);
            }
        }
    }

    public static final void f5ULtAb(AL02fFI aL02fFI, View view) {
        FragmentActivity activity = aL02fFI.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final void ofGNXQ6U(AL02fFI aL02fFI, AppBarLayout appBarLayout, int i10) {
        CJRRechargeAdWidgetLayout cJRRechargeAdWidgetLayout;
        if (aL02fFI.nestedScrollView == null || aL02fFI.toolbar == null) {
            return;
        }
        int iAbs = Math.abs(i10);
        int totalScrollRange = appBarLayout.getTotalScrollRange();
        Toolbar toolbar = aL02fFI.toolbar;
        Intrinsics.checkNotNull(toolbar);
        aL02fFI.ybuvckV(totalScrollRange, iAbs, toolbar.getHeight());
        int totalScrollRange2 = appBarLayout.getTotalScrollRange();
        Toolbar toolbar2 = aL02fFI.toolbar;
        Intrinsics.checkNotNull(toolbar2);
        aL02fFI.pkC1aPfm(totalScrollRange2, iAbs, toolbar2.getHeight(), aL02fFI.statusColor);
        CJRRechargeAdWidgetLayout cJRRechargeAdWidgetLayout2 = aL02fFI.adsWidget;
        if (cJRRechargeAdWidgetLayout2 == null || !cJRRechargeAdWidgetLayout2.getLocalVisibleRect(aL02fFI.getScrollBounds()) || (cJRRechargeAdWidgetLayout = aL02fFI.adsWidget) == null) {
            return;
        }
        cJRRechargeAdWidgetLayout.yxejkub();
    }

    public static final void rqdlQdup(AL02fFI aL02fFI) {
        AppBarLayout appBarLayout = aL02fFI.appbar_layout;
        if (appBarLayout != null) {
            appBarLayout.setExpanded(true, true);
        }
        NestedScrollView nestedScrollView = aL02fFI.nestedScrollView;
        if (nestedScrollView != null) {
            nestedScrollView.rJCQt16(33);
        }
        NestedScrollView nestedScrollView2 = aL02fFI.nestedScrollView;
        if (nestedScrollView2 != null) {
            nestedScrollView2.scrollTo(0, 10);
        }
        if (aL02fFI.getBannerStatusView() != null) {
            View viewWfoNLtWI = aL02fFI.getBannerStatusView();
            Intrinsics.checkNotNull(viewWfoNLtWI);
            aL02fFI.kNsovV(viewWfoNLtWI);
        }
    }

    public static final void vxfwH(AL02fFI aL02fFI, NestedScrollView v10, int i10, int i11, int i12, int i13) {
        CJRRechargeAdWidgetLayout cJRRechargeAdWidgetLayout;
        Intrinsics.checkNotNullParameter(v10, "v");
        if (aL02fFI.getScrollBounds() != null) {
            if (i11 != 0 && !aL02fFI.getIsShowingStatusBanner()) {
                aL02fFI.vpxfL5(true);
                View viewWfoNLtWI = aL02fFI.getBannerStatusView();
                Intrinsics.checkNotNull(viewWfoNLtWI);
                aL02fFI.ag50RLn1(viewWfoNLtWI);
                NestedScrollView nestedScrollView = aL02fFI.nestedScrollView;
                if (nestedScrollView != null) {
                    nestedScrollView.setTranslationY(0.0f);
                }
            } else if (i11 == 0 && aL02fFI.getIsShowingStatusBanner()) {
                aL02fFI.vpxfL5(false);
                View viewWfoNLtWI2 = aL02fFI.getBannerStatusView();
                Intrinsics.checkNotNull(viewWfoNLtWI2);
                aL02fFI.kNsovV(viewWfoNLtWI2);
            }
            CJRRechargeAdWidgetLayout cJRRechargeAdWidgetLayout2 = aL02fFI.adsWidget;
            if (cJRRechargeAdWidgetLayout2 != null && cJRRechargeAdWidgetLayout2.getLocalVisibleRect(aL02fFI.getScrollBounds()) && (cJRRechargeAdWidgetLayout = aL02fFI.adsWidget) != null) {
                cJRRechargeAdWidgetLayout.yxejkub();
            }
            int iComputeVerticalScrollOffset = v10.computeVerticalScrollOffset();
            aL02fFI.scrolledDistance = iComputeVerticalScrollOffset;
            int i14 = aL02fFI.HIDE_THRESHOLD;
            if (iComputeVerticalScrollOffset > i14 && aL02fFI.controlsVisible) {
                net.one97.paytm.recharge.ordersummary.widget.AAnYcst aAnYcst = aL02fFI.mFloatingBarWidgetHandler;
                if (aAnYcst != null) {
                    aAnYcst.dUI84();
                }
                aL02fFI.controlsVisible = false;
                return;
            }
            if (iComputeVerticalScrollOffset >= i14 || aL02fFI.controlsVisible) {
                return;
            }
            net.one97.paytm.recharge.ordersummary.widget.AAnYcst aAnYcst2 = aL02fFI.mFloatingBarWidgetHandler;
            if (aAnYcst2 != null) {
                aAnYcst2.oZ7qYn();
            }
            aL02fFI.controlsVisible = true;
        }
    }

    @Override // Sl.GU39Hcg
    public int aDAs2Wj() {
        return gPR8wSDL().baBvqf(true);
    }

    public final void b4SuACK(CJROrderedCart orderedCart) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        TextView textView = this.recharge_title;
        if (textView != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelGPR8wSDL = gPR8wSDL();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView.setText(cJROrderSummaryViewModelGPR8wSDL.h50zL1N(contextRequireContext));
        }
        TextView textView2 = this.recharge_amount;
        if (textView2 != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelGPR8wSDL2 = gPR8wSDL();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            textView2.setText(cJROrderSummaryViewModelGPR8wSDL2.asrpyB(contextRequireContext2, orderedCart));
        }
        if (this.treeObserver == null) {
            this.treeObserver = new LNd998w();
        }
        NestedScrollView nestedScrollView = this.nestedScrollView;
        if (nestedScrollView != null && (viewTreeObserver2 = nestedScrollView.getViewTreeObserver()) != null) {
            viewTreeObserver2.removeOnGlobalLayoutListener(this.treeObserver);
        }
        NestedScrollView nestedScrollView2 = this.nestedScrollView;
        if (nestedScrollView2 != null && (viewTreeObserver = nestedScrollView2.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this.treeObserver);
        }
        if (this.scrollListener == null) {
            this.scrollListener = new NestedScrollView.N1vNRFSd() { // from class: hm.ECK8f
                @Override // androidx.core.widget.NestedScrollView.N1vNRFSd
                public final void eszJ2B0a(NestedScrollView nestedScrollView3, int i10, int i11, int i12, int i13) {
                    AL02fFI.vxfwH(this.eszJ2B0a, nestedScrollView3, i10, i11, i12, i13);
                }
            };
        }
        NestedScrollView nestedScrollView3 = this.nestedScrollView;
        if (nestedScrollView3 != null) {
            nestedScrollView3.setOnScrollChangeListener(this.scrollListener);
        }
    }

    public final void cAStK() {
        View view = getView();
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: hm.Kuh1mAB7
                @Override // java.lang.Runnable
                public final void run() {
                    AL02fFI.rqdlQdup(this.njNibPNp);
                }
            }, 100L);
        }
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    public void f65E22u() {
        fDw2PHn(this.sharedElementsMap);
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    public void fDw2PHn(HashMap sharedElementsMap) {
        Intrinsics.checkNotNullParameter(sharedElementsMap, "sharedElementsMap");
        this.sharedElementsMap.clear();
        this.sharedElementsMap.putAll(sharedElementsMap);
        rTaR0().start();
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    /* JADX INFO: renamed from: getOrderActionClickListener, reason: from getter */
    public CJROrderActionsListView getOrderActionsView() {
        return this.orderActionsView;
    }

    /* JADX INFO: renamed from: h0P4LE, reason: from getter */
    public final Fragment getStorefrontCategoryFragment() {
        return this.storefrontCategoryFragment;
    }

    public final void i73tA(ObjectAnimator objectAnimator) {
        Intrinsics.checkNotNullParameter(objectAnimator, "<set-?>");
        this.cardViewScaleUpAnimation = objectAnimator;
    }

    @Override // Sl.HicDZW, Sl.GU39Hcg
    public void lJbmTkk(Bundle savedInstanceState) {
        Window window;
        if (getContext() instanceof AJRechargeOrderSummaryActivity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity");
            ((AJRechargeOrderSummaryActivity) context).jbJcSKo(8);
        }
        FragmentActivity activity = getActivity();
        this.nestedScrollView = activity != null ? (NestedScrollView) activity.findViewById(VVpVRy.nestedScrollView) : null;
        FragmentActivity activity2 = getActivity();
        this.toolbar = activity2 != null ? (Toolbar) activity2.findViewById(VVpVRy.toolbar) : null;
        FragmentActivity activity3 = getActivity();
        this.custom_toolbar = activity3 != null ? (ConstraintLayout) activity3.findViewById(VVpVRy.custom_toolbar) : null;
        FragmentActivity activity4 = getActivity();
        this.appbar_layout = activity4 != null ? (AppBarLayout) activity4.findViewById(VVpVRy.appbar_layout) : null;
        FragmentActivity activity5 = getActivity();
        this.floating_nav_bar = activity5 != null ? (FrameLayout) activity5.findViewById(VVpVRy.floating_nav_bar) : null;
        Toolbar toolbar = this.toolbar;
        ViewGroup.LayoutParams layoutParams = toolbar != null ? toolbar.getLayoutParams() : null;
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type net.one97.paytm.recharge.common.widget.SubtitleCollapsingToolbarLayout.LayoutParams");
        ZQB7k zQB7k = ZQB7k.eszJ2B0a;
        Toolbar toolbar2 = this.toolbar;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ((FrameLayout.LayoutParams) ((SubtitleCollapsingToolbarLayout.LayoutParams) layoutParams)).topMargin = zQB7k.qLLw0g(toolbar2, contextRequireContext);
        ConstraintLayout constraintLayout = this.custom_toolbar;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundColor(0);
        }
        FragmentActivity activity6 = getActivity();
        if (activity6 != null && (window = activity6.getWindow()) != null) {
            window.addFlags(67108864);
        }
        Toolbar toolbar3 = this.toolbar;
        ImageView imageView = toolbar3 != null ? (ImageView) toolbar3.findViewById(VVpVRy.textView45) : null;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        Toolbar toolbar4 = this.toolbar;
        ImageView imageView2 = toolbar4 != null ? (ImageView) toolbar4.findViewById(VVpVRy.home) : null;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: hm.ZTkvew3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AL02fFI.f5ULtAb(this.njNibPNp, view);
                }
            });
        }
        if (Intrinsics.areEqual("7", eLTtT().getItemStatus())) {
            this.statusColor = fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), JQAVH.recharge_order_success);
        } else if (gPR8wSDL().bsO5Vo(eLTtT())) {
            this.statusColor = fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), JQAVH.recharge_order_failed);
        } else {
            this.statusColor = fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), JQAVH.recharge_order_pending);
        }
        AppBarLayout appBarLayout = this.appbar_layout;
        if (appBarLayout != null) {
            appBarLayout.setBackgroundColor(this.statusColor);
        }
        AppBarLayout appBarLayout2 = this.appbar_layout;
        if (appBarLayout2 != null) {
            appBarLayout2.zDWsfFRp(new AppBarLayout.N1vNRFSd() { // from class: hm.ZQB7k
                @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
                public final void onOffsetChanged(AppBarLayout appBarLayout3, int i10) {
                    AL02fFI.ofGNXQ6U(this.njNibPNp, appBarLayout3, i10);
                }
            });
        }
    }

    public final void mJ8rD82V(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(VVpVRy.container_frame_recharge_item);
        setExitSharedElementCallback(new AAnYcst());
        Transition transitionIvfTYNl = k09j3zn.RkdvoZ.eLbhX59K(requireContext()).ivfTYNl(AXWzg4r.storefront_exit_transition);
        if (transitionIvfTYNl != null) {
            transitionIvfTYNl.nZaGFW(375L);
        }
        if (transitionIvfTYNl != null) {
            transitionIvfTYNl.jdF33N(viewFindViewById, true);
        }
        setExitTransition(transitionIvfTYNl);
        i73tA(ObjectAnimator.ofPropertyValuesHolder(viewFindViewById, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 0.95f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 0.96f)));
        rTaR0().setDuration(100L);
        rTaR0().setInterpolator(new DecelerateInterpolator());
        rTaR0().addListener(new RFQ3AA8(viewFindViewById));
    }

    public final void mr1fTNK(CJRAutomaticSubscriptionCheckModel response) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.paymentAutomaticWidget = new CJRPaymentReminderWidgetV8(contextRequireContext, gPR8wSDL(), eLTtT(), this, 1, response);
        if (this.storefrontWidget != null) {
            LinearLayout linearLayout = this.topLinearLayout;
            LinearLayout linearLayout2 = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topLinearLayout");
                linearLayout = null;
            }
            int iIndexOfChild = linearLayout.indexOfChild(this.storefrontWidget);
            if (iIndexOfChild == 0) {
                LinearLayout linearLayout3 = this.topLinearLayout;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topLinearLayout");
                    linearLayout3 = null;
                }
                iIndexOfChild = linearLayout3.indexOfChild(this.orderActionsView);
            }
            LinearLayout linearLayout4 = this.topLinearLayout;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topLinearLayout");
            } else {
                linearLayout2 = linearLayout4;
            }
            linearLayout2.addView(this.paymentAutomaticWidget, iIndexOfChild);
        }
    }

    /* JADX WARN: Code duplicated, block: B:144:0x041b  */
    @Override // Sl.HicDZW, Sl.GU39Hcg
    public void nXpFZpm(View view, Bundle savedInstanceState) {
        CJROSActionItemV2 cJROSActionItemV2;
        ArrayList arrayList;
        String str;
        CJROSActionItemV2 cJROSActionItemV3;
        Object next;
        String string;
        String string2;
        Object next2;
        Object next3;
        FrameLayout frameLayout;
        AL02fFI aL02fFI = this;
        Intrinsics.checkNotNullParameter(view, "view");
        LinearLayout linearLayout = null;
        if (savedInstanceState != null) {
            aL02fFI.isViewReCreated = true;
            CJRRechargeUtilities.INSTANCE.debugLog("storefront-new : screen re-created");
            if (savedInstanceState.containsKey("tapActionRes")) {
                Serializable serializable = savedInstanceState.getSerializable("tapActionRes");
                CJROSActionResponseV2 cJROSActionResponseV2 = serializable instanceof CJROSActionResponseV2 ? (CJROSActionResponseV2) serializable : null;
                if (cJROSActionResponseV2 != null) {
                    aL02fFI.gPR8wSDL().getRechargeItemTapActionResMap().put(Long.valueOf(aL02fFI.eLTtT().getId()), cJROSActionResponseV2);
                }
            }
        } else {
            aL02fFI.isViewReCreated = false;
            CJRRechargeUtilities.INSTANCE.debugLog("storefront-new : screen created");
        }
        if (aL02fFI.getArguments() == null) {
            CJRRechargeUtilities.INSTANCE.debugLog("storefront-new : argument is null");
            return;
        }
        aL02fFI.gPR8wSDL().myMyVU(aL02fFI.gPR8wSDL().getOrderSummary());
        aL02fFI.topLinearLayout = (LinearLayout) view.findViewById(VVpVRy.container_other_items);
        View viewFindViewById = view.findViewById(VVpVRy.container_frame_recharge_item);
        aL02fFI.nestedScrollView = (NestedScrollView) view.findViewById(VVpVRy.nestedScrollView);
        aL02fFI.toolbar = (Toolbar) view.findViewById(VVpVRy.toolbar);
        aL02fFI.custom_toolbar = (ConstraintLayout) view.findViewById(VVpVRy.custom_toolbar);
        aL02fFI.appbar_layout = (AppBarLayout) view.findViewById(VVpVRy.appbar_layout);
        aL02fFI.floating_nav_bar = (FrameLayout) view.findViewById(VVpVRy.floating_nav_bar);
        aL02fFI.container_parallax_status = (LinearLayout) view.findViewById(VVpVRy.container_parallax_status);
        aL02fFI.recharge_title = (TextView) view.findViewById(VVpVRy.recharge_title);
        aL02fFI.recharge_amount = (TextView) view.findViewById(VVpVRy.recharge_amount);
        FragmentActivity activity = aL02fFI.getActivity();
        if (activity != null && (frameLayout = aL02fFI.floating_nav_bar) != null) {
            net.one97.paytm.recharge.ordersummary.widget.AAnYcst aAnYcst = new net.one97.paytm.recharge.ordersummary.widget.AAnYcst(activity, frameLayout, this, aL02fFI.gPR8wSDL().getMOrderSummaryDataRepo(), gPR8wSDL(), eLTtT());
            aL02fFI = this;
            aL02fFI.mFloatingBarWidgetHandler = aAnYcst;
        }
        if (aL02fFI.gPR8wSDL().pXVfQS()) {
            viewFindViewById.setBackground(null);
        }
        aL02fFI.b4SuACK(aL02fFI.eLTtT());
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(aL02fFI);
        }
        Fragment fragmentIQPti = aL02fFI.getChildFragmentManager().iQPti(aL02fFI.gPR8wSDL().k3b39g5());
        if ((fragmentIQPti == null || !Intrinsics.areEqual(fragmentIQPti.getClass().getName(), aL02fFI.gPR8wSDL().k3b39g5())) && aL02fFI.getContext() != null) {
            aL02fFI.storefrontCategoryFragment = Fragment.instantiate(aL02fFI.requireContext(), aL02fFI.gPR8wSDL().k3b39g5());
            for (Fragment fragment : aL02fFI.getChildFragmentManager().oG3PNj()) {
                UvR31Td uvR31TdRtsRj = aL02fFI.getChildFragmentManager().rtsRj();
                Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
                uvR31TdRtsRj.rtsRj(fragment);
                uvR31TdRtsRj.qLLw0g();
            }
            UvR31Td uvR31TdRtsRj2 = aL02fFI.getChildFragmentManager().rtsRj();
            int id2 = viewFindViewById.getId();
            Fragment fragment2 = aL02fFI.storefrontCategoryFragment;
            Intrinsics.checkNotNull(fragment2);
            uvR31TdRtsRj2.eLbhX59K(id2, fragment2, aL02fFI.gPR8wSDL().k3b39g5()).qLLw0g();
        }
        CJROSActionResponseV2 cJROSActionResponseV3 = (CJROSActionResponseV2) aL02fFI.gPR8wSDL().getRechargeItemTapActionResMap().get(Long.valueOf(aL02fFI.eLTtT().getId()));
        List<CJROSActionItemV2> orderLevelWidgets = cJROSActionResponseV3 != null ? cJROSActionResponseV3.getOrderLevelWidgets() : null;
        if (orderLevelWidgets != null) {
            Iterator<T> it2 = orderLevelWidgets.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it2.next();
                CJROSActionItemV2 cJROSActionItemV4 = (CJROSActionItemV2) next3;
                if (Intrinsics.areEqual(cJROSActionItemV4.getmType(), CJROSActionItemV2.INSTANCE.getACTION_TYPE_SUBSCRIPTION()) && CJROrderSummaryViewModel.nTsRtF9(aL02fFI.gPR8wSDL(), cJROSActionItemV4, 1, false, 4, null)) {
                    break;
                }
            }
            cJROSActionItemV2 = (CJROSActionItemV2) next3;
        } else {
            cJROSActionItemV2 = null;
        }
        if (cJROSActionItemV2 != null) {
            Iterator it3 = aL02fFI.gPR8wSDL().t6NhO2().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                CJROrderedCart cJROrderedCart = (CJROrderedCart) next2;
                if (aL02fFI.gPR8wSDL().cS1hSU(cJROrderedCart)) {
                    HashSet hashSetPv6OM = GTMLoader.eszJ2B0a.pv6OM();
                    CJROrderSummaryProductDetail productDetail = cJROrderedCart.getProductDetail();
                    if (hashSetPv6OM.contains(Long.valueOf(productDetail != null ? productDetail.getCategoryId() : -1L))) {
                        break;
                    }
                }
            }
            CJROrderedCart cJROrderedCart2 = (CJROrderedCart) next2;
            if (cJROrderedCart2 != null) {
                Context contextRequireContext = aL02fFI.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                CJRPaymentSubscriptionWidget cJRPaymentSubscriptionWidget = new CJRPaymentSubscriptionWidget(contextRequireContext, aL02fFI.gPR8wSDL(), cJROrderedCart2, this, 1, cJROSActionItemV2);
                aL02fFI = this;
                aL02fFI.paymentSubscriptionWidget = cJRPaymentSubscriptionWidget;
                LinearLayout linearLayout2 = aL02fFI.topLinearLayout;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topLinearLayout");
                    linearLayout2 = null;
                }
                linearLayout2.addView(aL02fFI.paymentSubscriptionWidget);
            }
        }
        LinearLayout linearLayout3 = aL02fFI.topLinearLayout;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topLinearLayout");
            linearLayout3 = null;
        }
        Context contextRequireContext2 = aL02fFI.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        linearLayout3.addView(new CJRPromoAppliedWidget(contextRequireContext2, aL02fFI.eLTtT()));
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        CJROrderSummaryProductDetail productDetail2 = aL02fFI.eLTtT().getProductDetail();
        String strSgCXktTD = gTMLoader.sgCXktTD(productDetail2 != null ? Long.valueOf(productDetail2.getCategoryId()).toString() : null);
        if (gTMLoader.hFmLjv() && !TextUtils.isEmpty(strSgCXktTD) && URLUtil.isValidUrl(strSgCXktTD)) {
            LinearLayout linearLayout4 = aL02fFI.topLinearLayout;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topLinearLayout");
                linearLayout4 = null;
            }
            FragmentActivity fragmentActivityRequireActivity = aL02fFI.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            CJROrderSummaryProductDetail productDetail3 = aL02fFI.eLTtT().getProductDetail();
            String str2 = (productDetail3 == null || (string2 = Long.valueOf(productDetail3.getCategoryId()).toString()) == null) ? "" : string2;
            int i10 = JQAVH.v3_promo_title_bg;
            int i11 = JQAVH.v3_text_2;
            String screenName = aL02fFI.gPR8wSDL().getScreenName();
            CJROrderedCart cJROrderedCartZnIff = aL02fFI.gPR8wSDL().znIff();
            linearLayout4.addView(new CJRBaseRechargePromotionalBannerViewV2(fragmentActivityRequireActivity, strSgCXktTD, false, str2, i10, i11, screenName, (cJROrderedCartZnIff == null || (string = Long.valueOf(cJROrderedCartZnIff.getVerticalId()).toString()) == null) ? "" : string, false, null, false, null, 3840, null));
        }
        CJROrderSummaryProductDetail productDetail4 = aL02fFI.eLTtT().getProductDetail();
        String strAx4dV = gTMLoader.ax4dV(productDetail4 != null ? Long.valueOf(productDetail4.getCategoryId()).toString() : null);
        if (aL02fFI.getContext() != null && !TextUtils.isEmpty(strAx4dV)) {
            Context contextRequireContext3 = aL02fFI.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            FragmentManager childFragmentManager = aL02fFI.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            Intrinsics.checkNotNull(strAx4dV);
            aL02fFI.adsWidget = new CJRRechargeAdWidgetLayout(contextRequireContext3, childFragmentManager, strAx4dV, aL02fFI.gPR8wSDL().getScreenName());
            LinearLayout linearLayout5 = aL02fFI.topLinearLayout;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topLinearLayout");
                linearLayout5 = null;
            }
            linearLayout5.addView(aL02fFI.adsWidget);
        }
        if (orderLevelWidgets != null) {
            arrayList = new ArrayList();
            for (Object obj : orderLevelWidgets) {
                CJROSActionItemV2 cJROSActionItemV5 = (CJROSActionItemV2) obj;
                if (Intrinsics.areEqual(cJROSActionItemV5.getmType(), CJROSActionItemV2.INSTANCE.getACTION_TYPE_STORE_FRONT()) && CJROrderSummaryViewModel.nTsRtF9(aL02fFI.gPR8wSDL(), cJROSActionItemV5, 1, false, 4, null)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || !(!arrayList.isEmpty())) {
            str = "requireContext(...)";
        } else {
            CJROrderSummaryActionURLParams urlParams = ((CJROSActionItemV2) arrayList.get(0)).getUrlParams();
            String url = urlParams != null ? urlParams.getUrl() : null;
            if (TextUtils.isEmpty(url) || !URLUtil.isValidUrl(url)) {
                str = "requireContext(...)";
            } else {
                FragmentActivity fragmentActivityRequireActivity2 = aL02fFI.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                str = "requireContext(...)";
                aL02fFI.storefrontWidget = new CJRBaseRechargePromotionalBannerView(fragmentActivityRequireActivity2, aL02fFI.gPR8wSDL(), aL02fFI.eLTtT(), false, aL02fFI, url, false, 64, null);
                LinearLayout linearLayout6 = aL02fFI.topLinearLayout;
                if (linearLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topLinearLayout");
                    linearLayout6 = null;
                }
                linearLayout6.addView(aL02fFI.storefrontWidget);
            }
        }
        if (orderLevelWidgets != null) {
            Iterator<T> it4 = orderLevelWidgets.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
                CJROSActionItemV2 cJROSActionItemV6 = (CJROSActionItemV2) next;
                if (Intrinsics.areEqual(cJROSActionItemV6.getmType(), CJROSActionItemV2.INSTANCE.getACTION_TYPE_AUTOMATIC()) && CJROrderSummaryViewModel.nTsRtF9(aL02fFI.gPR8wSDL(), cJROSActionItemV6, 1, false, 4, null)) {
                    break;
                }
            }
            cJROSActionItemV3 = (CJROSActionItemV2) next;
        } else {
            cJROSActionItemV3 = null;
        }
        if (cJROSActionItemV3 != null) {
            aL02fFI.gPR8wSDL().q621agW(aL02fFI.new XbU7b());
        }
        Context context = aL02fFI.getContext();
        if (context != null) {
            CJRBBPSWidget cJRBBPSWidget = new CJRBBPSWidget(context, aL02fFI.gPR8wSDL(), cJROSActionResponseV3);
            LinearLayout linearLayout7 = aL02fFI.topLinearLayout;
            if (linearLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topLinearLayout");
                linearLayout7 = null;
            }
            linearLayout7.addView(cJRBBPSWidget);
        }
        CJROrderActionsListView.Companion companion = CJROrderActionsListView.INSTANCE;
        Context contextRequireContext4 = aL02fFI.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, str);
        CJROrderActionsListView cJROrderActionsListViewELbhX59K = companion.eLbhX59K(contextRequireContext4, 1, aL02fFI.eLTtT(), aL02fFI.gPR8wSDL(), aL02fFI, aL02fFI.gPR8wSDL().kHUok5hr().size() > 1);
        aL02fFI.orderActionsView = cJROrderActionsListViewELbhX59K;
        if (cJROrderActionsListViewELbhX59K != null) {
            LinearLayout linearLayout8 = aL02fFI.topLinearLayout;
            if (linearLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topLinearLayout");
                linearLayout8 = null;
            }
            linearLayout8.addView(aL02fFI.orderActionsView);
        }
        LinearLayout linearLayout9 = aL02fFI.topLinearLayout;
        if (linearLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topLinearLayout");
        } else {
            linearLayout = linearLayout9;
        }
        aL02fFI.qxaeMne0(linearLayout.getId());
        mJ8rD82V(view);
    }

    @Override // Sl.HicDZW
    public LinearLayout.LayoutParams oUtADv() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.topMargin = 0;
        layoutParams.bottomMargin = 0;
        return layoutParams;
    }

    @Override // Sl.GU39Hcg, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        removeProgressDialog();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != 203) {
            super.onActivityResult(requestCode, resultCode, data);
        } else if (resultCode == -1) {
            gPR8wSDL().mnnFu(null);
            gPR8wSDL().q621agW(new N1vNRFSd());
        }
    }

    @Override // Sl.HicDZW, Sl.GU39Hcg, android.view.View.OnClickListener
    public void onClick(View v10) {
        CJROrderedCart cJROrderedCart;
        CJROrderSummaryProductDetail productDetail;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = VVpVRy.container_frame_recharge_item;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            f65E22u();
            ArrayList<CJROrderedCart> orderedCartList = pLwVUFgf().getOrderedCartList();
            CJRAttributes attributes = (orderedCartList == null || (cJROrderedCart = orderedCartList.get(0)) == null || (productDetail = cJROrderedCart.getProductDetail()) == null) ? null : productDetail.getAttributes();
            if (StringsKt.equals(attributes != null ? attributes.getService() : null, p497q7.SFMiYa.URL_TYPE_METRO, true)) {
                Bv3FS.MY3jR.eszJ2B0a(gPR8wSDL(), "view_details_clicked", "operator_name = " + (attributes != null ? attributes.getOperatorName() : null), null, null, 12, null);
            }
        }
    }

    @Override // p237hm.AAnYcst, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Window window;
        View decorView;
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        Integer numValueOf = (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : Integer.valueOf(decorView.getSystemUiVisibility());
        this.SYSTEM_UI_VISIBILITY_DARK = numValueOf;
        this.SYSTEM_UI_VISIBILITY_LIGHT = numValueOf;
        Intrinsics.checkNotNull(numValueOf);
        this.SYSTEM_UI_VISIBILITY_LIGHT = Integer.valueOf(numValueOf.intValue() ^ 8192);
    }

    @Override // Sl.HicDZW, Sl.GU39Hcg, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.v8_fragment_recharge_store_front, container, false);
    }

    @Override // Sl.HicDZW, p237hm.AAnYcst, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (getContext() instanceof AJRechargeOrderSummaryActivity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity");
            ((AJRechargeOrderSummaryActivity) context).jbJcSKo(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (!this.isHitRectInitializedWithSize) {
            b4SuACK(eLTtT());
        } else if (Intrinsics.areEqual(this.isAppBarLayoutCollapsed, Boolean.FALSE)) {
            cAStK();
        }
    }

    @Override // Sl.HicDZW
    public void ot8ywK(String tag, int container, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LinearLayout linearLayout = (LinearLayout) requireView().findViewById(VVpVRy.container_other_items);
        if (linearLayout != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            linearLayout.addView(new CJRBaseRechargePromotionalBannerView(fragmentActivityRequireActivity, gPR8wSDL(), eLTtT(), false, this, GTMLoader.eszJ2B0a.jwHWK(), true));
        }
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    public boolean p9kPGd(String type, p269io.reactivex.rxjava3.subjects.LNd998w enableActionObservable, p269io.reactivex.rxjava3.subjects.LNd998w disableActionObservable) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(enableActionObservable, "enableActionObservable");
        Intrinsics.checkNotNullParameter(disableActionObservable, "disableActionObservable");
        this.enableActionObservable = enableActionObservable;
        this.disableActionObservable = disableActionObservable;
        CJROSActionItemV2.Companion companion = CJROSActionItemV2.INSTANCE;
        if (Intrinsics.areEqual(type, companion.getACTION_TYPE_AUTOMATIC())) {
            gPR8wSDL().q621agW(new MY3jR(enableActionObservable));
            return false;
        }
        if (Intrinsics.areEqual(type, companion.getACTION_TYPE_BILL_CONSENT())) {
            return false;
        }
        return super.p9kPGd(type, enableActionObservable, disableActionObservable);
    }

    public final void pkC1aPfm(int totalScrollRange, int newVerticalOffset, int toolbarHeight, int statusColor) {
        Window window;
        View decorView;
        Window window2;
        Window window3;
        View decorView2;
        Toolbar toolbar = this.toolbar;
        ImageView imageView = toolbar != null ? (ImageView) toolbar.findViewById(VVpVRy.textView45) : null;
        Toolbar toolbar2 = this.toolbar;
        ImageView imageView2 = toolbar2 != null ? (ImageView) toolbar2.findViewById(VVpVRy.home) : null;
        ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        int i10 = totalScrollRange - newVerticalOffset;
        float f10 = i10 != 0 ? i10 / totalScrollRange : 0.0f;
        float f11 = 1 - f10;
        if (imageView != null) {
            imageView.setAlpha(f11);
        }
        LinearLayout linearLayout = this.container_parallax_status;
        if (linearLayout != null) {
            linearLayout.setAlpha(f10);
        }
        Object objEvaluate = argbEvaluator.evaluate(f10, -1, Integer.valueOf(statusColor));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objEvaluate).intValue();
        AppBarLayout appBarLayout = this.appbar_layout;
        if (appBarLayout != null) {
            appBarLayout.setBackgroundColor(iIntValue);
        }
        Object objEvaluate2 = argbEvaluator.evaluate(f10, Integer.valueOf(p497q7.SFMiYa.QR_KEY_BLACK), -1);
        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue2 = ((Integer) objEvaluate2).intValue();
        if (imageView2 != null) {
            imageView2.setColorFilter(iIntValue2, PorterDuff.Mode.SRC_IN);
        }
        if (f11 > 0.5f) {
            FragmentActivity activity = getActivity();
            if (activity != null && (window3 = activity.getWindow()) != null && (decorView2 = window3.getDecorView()) != null) {
                Integer num = this.SYSTEM_UI_VISIBILITY_DARK;
                Intrinsics.checkNotNull(num);
                decorView2.setSystemUiVisibility(num.intValue());
            }
        } else {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (window = activity2.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                Integer num2 = this.SYSTEM_UI_VISIBILITY_LIGHT;
                Intrinsics.checkNotNull(num2);
                decorView.setSystemUiVisibility(num2.intValue());
            }
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 == null || (window2 = activity3.getWindow()) == null) {
            return;
        }
        window2.setStatusBarColor(iIntValue);
    }

    public final ObjectAnimator rTaR0() {
        ObjectAnimator objectAnimator = this.cardViewScaleUpAnimation;
        if (objectAnimator != null) {
            return objectAnimator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cardViewScaleUpAnimation");
        return null;
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    public void setBillConsent(CJROrderSummaryAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    public void v5dmPkk(String actionType, String message) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (getContext() instanceof p298jm.VVpVRy) {
            CJROSActionItemV2.Companion companion = CJROSActionItemV2.INSTANCE;
            if (Intrinsics.areEqual(actionType, companion.getACTION_TYPE_SHARE())) {
                Object context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRSharableScreen");
                p298jm.VVpVRy vVpVRy = (p298jm.VVpVRy) context;
                if (message == null && (message = eLTtT().getName()) == null) {
                    message = "";
                }
                vVpVRy.jwHWK(message, getView());
                return;
            }
            if (Intrinsics.areEqual(actionType, companion.getACTION_TYPE_SHARE_VOUCHER_CODE())) {
                Object context2 = getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRSharableScreen");
                p298jm.VVpVRy vVpVRy2 = (p298jm.VVpVRy) context2;
                String name = eLTtT().getName();
                String str = name != null ? name : "";
                View view = getView();
                vVpVRy2.jwHWK(str, view != null ? view.findViewById(VVpVRy.container_frame_recharge_item) : null);
            }
        }
    }

    @Override // net.one97.paytm.recharge.ordersummary.widget.AAnYcst.MY3jR
    public void vX83xAS8() {
        if (this.isViewReCreated) {
            return;
        }
        CJROrderedCart cJROrderedCartELTtT = eLTtT();
        LinearLayout linearLayout = this.topLinearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topLinearLayout");
            linearLayout = null;
        }
        jMuFaJ(cJROrderedCartELTtT, 0, linearLayout, oUtADv(), this.mFloatingBarWidgetHandler);
    }

    /* JADX INFO: renamed from: vxViW, reason: from getter */
    public final HashMap getSharedElementsMap() {
        return this.sharedElementsMap;
    }

    public final void ybuvckV(int totalScrollRange, int newVerticalOffset, int toolbarHeight) {
        View viewWfoNLtWI;
        NestedScrollView nestedScrollView;
        if (newVerticalOffset >= totalScrollRange - toolbarHeight) {
            this.isAppBarLayoutCollapsed = Boolean.TRUE;
            NestedScrollView nestedScrollView2 = this.nestedScrollView;
            int i10 = (totalScrollRange - newVerticalOffset) - toolbarHeight;
            float translationY = (i10 != 0 ? i10 / totalScrollRange : 0.0f) * (nestedScrollView2 != null ? nestedScrollView2.getTranslationY() : 0.0f);
            if (translationY > 0.0f || (nestedScrollView = this.nestedScrollView) == null) {
                return;
            }
            nestedScrollView.setTranslationY(translationY);
            return;
        }
        this.isAppBarLayoutCollapsed = Boolean.FALSE;
        float fBsO5Vo = Lx1jI.bsO5Vo(-82);
        float f10 = this.CARD_TOP_MARGIN_NEGATIVE;
        int i11 = (totalScrollRange - newVerticalOffset) - toolbarHeight;
        float f11 = (i11 != 0 ? i11 / totalScrollRange : 0.0f) * fBsO5Vo;
        if (f11 <= 0.0f) {
            float fMax = Math.max(f11, f10);
            NestedScrollView nestedScrollView3 = this.nestedScrollView;
            if (nestedScrollView3 != null) {
                nestedScrollView3.setTranslationY(fMax);
            }
            if (fMax != f10 || (viewWfoNLtWI = getBannerStatusView()) == null) {
                return;
            }
            viewWfoNLtWI.setVisibility(8);
        }
    }

    @Override // Sl.GU39Hcg
    public void yuVF0a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        cJRRechargeUtilities.debugLog("initBannerStatusView " + AL02fFI.class.getSimpleName());
        super.yuVF0a(view);
        View viewWfoNLtWI = getBannerStatusView();
        Intrinsics.checkNotNull(viewWfoNLtWI);
        Rect rect = this.hitRectToolbar;
        Intrinsics.checkNotNull(rect);
        viewWfoNLtWI.setY(rect.bottom);
        FragmentActivity activity = getActivity();
        View viewFindViewById = activity != null ? activity.findViewById(VVpVRy.toolbarSpace) : null;
        ViewGroup.LayoutParams layoutParams = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
        Integer numValueOf = layoutParams != null ? Integer.valueOf(layoutParams.height) : null;
        Rect rect2 = this.hitRectToolbar;
        cJRRechargeUtilities.debugLog("initBannerStatusView: Toolbar Space Height old vs new - " + numValueOf + " vs " + (rect2 != null ? rect2.bottom : 0));
        if (layoutParams != null) {
            Rect rect3 = this.hitRectToolbar;
            layoutParams.height = rect3 != null ? rect3.bottom : 0;
        }
        if (viewFindViewById != null) {
            viewFindViewById.setLayoutParams(layoutParams);
        }
    }

    @Override // Sl.GU39Hcg
    public SpannableString zHXKq7() {
        CJROrderSummaryViewModel cJROrderSummaryViewModelGPR8wSDL = gPR8wSDL();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return cJROrderSummaryViewModelGPR8wSDL.sgXstV(contextRequireContext, true, eLTtT(), false);
    }

    @Override // p237hm.AAnYcst, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        try {
            outState.putSerializable("tapActionRes", (Serializable) gPR8wSDL().getRechargeItemTapActionResMap().get(Long.valueOf(eLTtT().getId())));
        } catch (Exception e10) {
            p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
            aAnYcst.dUI84(YiyAhAFssd.agEL);
            aAnYcst.oZ7qYn(e10);
        }
        super.onSaveInstanceState(outState);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Ml.LNd998w {
        public N1vNRFSd() {
        }

        @Override // Ml.LNd998w
        public void eszJ2B0a(CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel) {
            p269io.reactivex.rxjava3.subjects.LNd998w lNd998w = AL02fFI.this.disableActionObservable;
            if (lNd998w != null) {
                lNd998w.onNext(CJROSActionItemV2.INSTANCE.getACTION_TYPE_AUTOMATIC());
            }
            CJRPaymentReminderWidgetV8 cJRPaymentReminderWidgetV8 = AL02fFI.this.paymentAutomaticWidget;
            if (cJRPaymentReminderWidgetV8 != null) {
                cJRPaymentReminderWidgetV8.setAutomaticResponse(null);
            }
        }

        @Override // Ml.LNd998w
        public void eLbhX59K() {
        }

        @Override // Ml.LNd998w
        public void aXYSYCVY(boolean z10) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ml.LNd998w {
        public final /* synthetic */ p269io.reactivex.rxjava3.subjects.LNd998w eszJ2B0a;

        public MY3jR(p269io.reactivex.rxjava3.subjects.LNd998w lNd998w) {
            this.eszJ2B0a = lNd998w;
        }

        @Override // Ml.LNd998w
        public void eLbhX59K() {
            this.eszJ2B0a.onNext(CJROSActionItemV2.INSTANCE.getACTION_TYPE_AUTOMATIC());
        }

        @Override // Ml.LNd998w
        public void aXYSYCVY(boolean z10) {
        }

        @Override // Ml.LNd998w
        public void eszJ2B0a(CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel) {
        }
    }

    @Override // Sl.GU39Hcg
    public void aIDER(View viewDetailsBtn) {
    }

    @Override // Sl.GU39Hcg
    public void s6YWl(View viewDetailsBtn) {
    }
}
