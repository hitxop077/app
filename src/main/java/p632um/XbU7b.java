package p632um;

import Mp.JQAVH;
import Mp.W7Cnq5;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.camera.camera2.internal.compat.GU39Hcg;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RNKsLmd;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.referral.activity.ReferralDashboardLandingActivity;
import net.one97.paytm.referral.customcomponent.AnimatedExpandableListView;
import net.one97.paytm.referral.fragment.ItX6BnZf;
import net.one97.paytm.referral.model.IMpOqqn;
import net.one97.paytm.referral.model.XR9Xco;
import net.one97.paytm.referral.utility.Bv3FS;
import net.one97.paytm.referral.utility.Lx1jI;
import net.one97.paytm.referral.utility.MY3jR;
import net.one97.paytm.referral.viewmodel.ReferralDashboardViewModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.vipcashback.helper.N1vNRFSd;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import p562sd.HicDZW;
import p571sm.AXWzg4r;
import p691wm.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 ©\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002ª\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u001f\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\u0005J7\u0010*\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000b2\u0016\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u000b0'j\b\u0012\u0004\u0012\u00020\u000b`(H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\u0005J\u001f\u0010-\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b-\u0010\u0013J'\u00103\u001a\u00020\b2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u000bH\u0002¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u0012\u0012\u0004\u0012\u0002050'j\b\u0012\u0004\u0012\u000205`(H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\bH\u0002¢\u0006\u0004\b8\u0010\u0005J-\u0010=\u001a\u0004\u0018\u00010<2\u0006\u0010:\u001a\u0002092\b\u0010;\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b=\u0010>J!\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020<2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\b2\u0006\u0010B\u001a\u00020<H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\b2\u0006\u0010E\u001a\u00020\u0006H\u0016¢\u0006\u0004\bF\u0010\nJ^\u0010N\u001a\u00020\b2\b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010I\u001a\u0004\u0018\u00010\u000b2\b\u0010J\u001a\u0004\u0018\u00010\u000b2\u001a\u0010K\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010'j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`(2\b\u0010L\u001a\u0004\u0018\u00010\u000b2\b\u0010M\u001a\u0004\u0018\u00010\u000bH\u0096\u0001¢\u0006\u0004\bN\u0010OR\"\u0010W\u001a\u00020P8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010]\u001a\u00020<8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010DR\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010i\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010m\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010o\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010dR\u0016\u0010s\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010u\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010hR\u0016\u0010w\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010rR\u0016\u0010y\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bx\u0010hR\u0016\u0010{\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bz\u0010dR\u0016\u0010}\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b|\u0010dR\u0016\u0010\u007f\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010dR\u001a\u0010\u0083\u0001\u001a\u00030\u0080\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0085\u0001\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010YR\u001a\u0010\u0089\u0001\u001a\u00030\u0086\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001a\u0010\u008d\u0001\u001a\u00030\u008a\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R)\u0010\u0090\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001f0'j\b\u0012\u0004\u0012\u00020\u001f`(8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0019\u0010\u0093\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0017\u0010\u0096\u0001\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0017\u0010\u0098\u0001\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0095\u0001R\u0017\u0010\u009a\u0001\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0095\u0001R0\u0010\u009e\u0001\u001a\u001b\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R*\u0010¦\u0001\u001a\u00030\u009f\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R)\u0010¨\u0001\u001a\u0012\u0012\u0004\u0012\u0002050'j\b\u0012\u0004\u0012\u000205`(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010\u008f\u0001¨\u0006«\u0001"}, d2 = {"Lum/XbU7b;", "Lsd/HicDZW;", "Landroid/view/View$OnClickListener;", "Lnet/one97/paytm/referral/utility/AAnYcst;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "zQo6G", "(Landroid/os/Bundle;)V", "", "eYV4OT", "()Ljava/lang/String;", "xdu68", "initUI", "count", "status", "tGEOvI2", "(Ljava/lang/String;Ljava/lang/String;)V", "zECWbFJ", "oBgel", "bPMWP", "dtqdTx", "kizXFy", "l67YuttP", "egPsQi", "eLTtT", "wfoNLtWI", "Landroid/view/ViewGroup;", "boxView", "Lnet/one97/paytm/referral/model/AAnYcst;", "bonusDetail", "eKMa02P", "(Landroid/view/ViewGroup;Lnet/one97/paytm/referral/model/AAnYcst;)V", "verQq", "y2LsG", "category", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "eventLabels", "ncaY0ovd", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "ujRx4Hw0", "xUx1Ru", "", "position", "", "isWhatsapp", "label", "iQdQxA", "(IZLjava/lang/String;)V", "Lnet/one97/paytm/referral/model/W7Cnq5;", "sxFvHXY", "()Ljava/util/ArrayList;", "ii763sXT", "Landroid/view/LayoutInflater;", "inflater", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "v", "onClick", "(Landroid/view/View;)V", "outState", "onSaveInstanceState", "Landroid/content/Context;", "context", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "labels", "screenName", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "mnnFu", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/referral/viewmodel/ReferralDashboardViewModel;", "vo5p9AUA", "Lnet/one97/paytm/referral/viewmodel/ReferralDashboardViewModel;", "cHqesYC", "()Lnet/one97/paytm/referral/viewmodel/ReferralDashboardViewModel;", "zHXKq7", "(Lnet/one97/paytm/referral/viewmodel/ReferralDashboardViewModel;)V", "yourReferralViewModel", "gmzPK", "Landroid/view/View;", "getMView", "()Landroid/view/View;", "setMView", "mView", "Lnet/one97/paytm/referral/customcomponent/AnimatedExpandableListView;", "zYD7SXW6", "Lnet/one97/paytm/referral/customcomponent/AnimatedExpandableListView;", "frExpandableList", "Landroidx/constraintlayout/widget/ConstraintLayout;", "xINpNt2d", "Landroidx/constraintlayout/widget/ConstraintLayout;", "ayrlError", "Landroidx/appcompat/widget/AppCompatTextView;", "fdmP9GD", "Landroidx/appcompat/widget/AppCompatTextView;", "irdeCenterText", "Landroid/widget/LinearLayout;", "vskcqLTQ", "Landroid/widget/LinearLayout;", "fyrBonusDataRoot", "pz7TsV", "fyrInternetError", "Landroidx/cardview/widget/CardView;", "dNE3s", "Landroidx/cardview/widget/CardView;", "irdeReferNowCard", "i2VlO", "irdeReferNowText", "zigsCJW", "referralErrorCard", "ca3iT", "referralErrorCardText", "bBHqyf", "fyrShimmer", "xnFvJEz", "fyrWinBox1", "cOkM2", "fyrWinBox2", "Landroidx/appcompat/widget/AppCompatImageView;", "sRtu3PUY", "Landroidx/appcompat/widget/AppCompatImageView;", "irdeImage", "ytgMq", "fyrWhiteBackground", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "lw3QOa", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "referralShimmerRoot", "Lnet/one97/paytm/referral/model/XR9Xco;", "qLTwSRg", "Lnet/one97/paytm/referral/model/XR9Xco;", "referralStatus", "kEFka3", "Ljava/util/ArrayList;", "bonusDetailArray", "nhkrxQ", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "gzG2nSGx", "Ljava/lang/String;", "REFERRAL_STATUS_KEY", "aunfN", "BONUS_DETAIL_KEY", "lxTJQA", "BUNDLE_KEY", "Lkotlin/Function3;", "c7YX1WU9", "Lkotlin/jvm/functions/Function3;", "clickEventMainContact", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "unpHX", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "awwDYus", "()Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "aDAs2Wj", "(Lcom/google/android/material/bottomsheet/BottomSheetDialog;)V", "bottomSheetDialog", "jac3rpKK", "mContactList", "egwiL", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XbU7b extends HicDZW implements View.OnClickListener, net.one97.paytm.referral.utility.AAnYcst {

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int hPPIn = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public ConstraintLayout fyrShimmer;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public ConstraintLayout fyrWinBox2;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public AppCompatTextView referralErrorCardText;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public CardView irdeReferNowCard;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public AppCompatTextView irdeCenterText;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public View mView;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public AppCompatTextView irdeReferNowText;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public ArrayList bonusDetailArray;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public ShimmerFrameLayout referralShimmerRoot;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public Bundle bundle;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public ConstraintLayout fyrInternetError;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public XR9Xco referralStatus;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public AppCompatImageView irdeImage;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public BottomSheetDialog bottomSheetDialog;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ReferralDashboardViewModel yourReferralViewModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public LinearLayout fyrBonusDataRoot;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ConstraintLayout ayrlError;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ConstraintLayout fyrWinBox1;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public View fyrWhiteBackground;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AnimatedExpandableListView frExpandableList;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public CardView referralErrorCard;
    public final /* synthetic */ MY3jR njNibPNp = new MY3jR(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()));

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final String REFERRAL_STATUS_KEY = "referral_status";

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final String BONUS_DETAIL_KEY = "bonus_detail";

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final String BUNDLE_KEY = "bundle_key";

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final Function3 clickEventMainContact = new Function3() { // from class: um.MY3jR
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return XbU7b.yhZm6(this.njNibPNp, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (String) obj3);
        }
    };

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public ArrayList mContactList = new ArrayList();

    /* JADX INFO: renamed from: um.XbU7b$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final XbU7b eszJ2B0a(XR9Xco _referralStatus, ArrayList _bonusDetailArray, Bundle _bundle) {
            Intrinsics.checkNotNullParameter(_referralStatus, "_referralStatus");
            Intrinsics.checkNotNullParameter(_bonusDetailArray, "_bonusDetailArray");
            Intrinsics.checkNotNullParameter(_bundle, "_bundle");
            XbU7b xbU7b = new XbU7b();
            xbU7b.referralStatus = _referralStatus;
            xbU7b.bonusDetailArray = _bonusDetailArray;
            xbU7b.bundle = _bundle;
            return xbU7b;
        }

        public Companion() {
        }
    }

    private final void iQdQxA(int position, boolean isWhatsapp, String label) {
        if (getActivity() instanceof ReferralDashboardLandingActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.referral.activity.ReferralDashboardLandingActivity");
            ((ReferralDashboardLandingActivity) activity).e6J7pX(position, isWhatsapp, "REFERRALS");
        }
    }

    private final void ii763sXT() {
        if (getActivity() instanceof ReferralDashboardLandingActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.referral.activity.ReferralDashboardLandingActivity");
            ((ReferralDashboardLandingActivity) activity).fUgw8K();
        }
    }

    private final void initUI() {
        this.frExpandableList = (AnimatedExpandableListView) getMView().findViewById(W7Cnq5.frExpandableList);
        ConstraintLayout constraintLayout = (ConstraintLayout) getMView().findViewById(W7Cnq5.ayrlError);
        this.ayrlError = constraintLayout;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ayrlError");
            constraintLayout = null;
        }
        this.irdeCenterText = (AppCompatTextView) constraintLayout.findViewById(W7Cnq5.irdeCenterText);
        this.fyrBonusDataRoot = (LinearLayout) getMView().findViewById(W7Cnq5.fyrBonusDataRoot);
        this.fyrInternetError = (ConstraintLayout) getMView().findViewById(W7Cnq5.fyrInternetError);
        ConstraintLayout constraintLayout3 = this.ayrlError;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ayrlError");
            constraintLayout3 = null;
        }
        this.irdeReferNowCard = (CardView) constraintLayout3.findViewById(W7Cnq5.irdeReferNowCard);
        ConstraintLayout constraintLayout4 = this.ayrlError;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ayrlError");
            constraintLayout4 = null;
        }
        this.irdeReferNowText = (AppCompatTextView) constraintLayout4.findViewById(W7Cnq5.irdeReferNowText);
        ConstraintLayout constraintLayout5 = this.fyrInternetError;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fyrInternetError");
            constraintLayout5 = null;
        }
        this.referralErrorCard = (CardView) constraintLayout5.findViewById(W7Cnq5.referralErrorCard);
        ConstraintLayout constraintLayout6 = this.fyrInternetError;
        if (constraintLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fyrInternetError");
            constraintLayout6 = null;
        }
        this.referralErrorCardText = (AppCompatTextView) constraintLayout6.findViewById(W7Cnq5.referralErrorCardText);
        this.fyrShimmer = (ConstraintLayout) getMView().findViewById(W7Cnq5.fyrShimmer);
        this.fyrWinBox1 = (ConstraintLayout) getMView().findViewById(W7Cnq5.fyrWinBox1);
        this.fyrWinBox2 = (ConstraintLayout) getMView().findViewById(W7Cnq5.fyrWinBox2);
        ConstraintLayout constraintLayout7 = this.ayrlError;
        if (constraintLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ayrlError");
        } else {
            constraintLayout2 = constraintLayout7;
        }
        this.irdeImage = (AppCompatImageView) constraintLayout2.findViewById(W7Cnq5.irdeImage);
        this.fyrWhiteBackground = getMView().findViewById(W7Cnq5.fyrWhiteBackground);
        this.referralShimmerRoot = (ShimmerFrameLayout) getMView().findViewById(W7Cnq5.referralShimmerRoot);
    }

    public static final boolean k5jtefQd(XbU7b xbU7b, AXWzg4r aXWzg4r, ExpandableListView expandableListView, View view, int i10, long j10) {
        AnimatedExpandableListView animatedExpandableListView = xbU7b.frExpandableList;
        AnimatedExpandableListView animatedExpandableListView2 = null;
        if (animatedExpandableListView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("frExpandableList");
            animatedExpandableListView = null;
        }
        if (animatedExpandableListView.isGroupExpanded(i10)) {
            AnimatedExpandableListView animatedExpandableListView3 = xbU7b.frExpandableList;
            if (animatedExpandableListView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("frExpandableList");
            } else {
                animatedExpandableListView2 = animatedExpandableListView3;
            }
            animatedExpandableListView2.eszJ2B0a(i10);
            aXWzg4r.f4bPf(i10, false);
        } else {
            AnimatedExpandableListView animatedExpandableListView4 = xbU7b.frExpandableList;
            if (animatedExpandableListView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("frExpandableList");
            } else {
                animatedExpandableListView2 = animatedExpandableListView4;
            }
            animatedExpandableListView2.aXYSYCVY(i10);
            aXWzg4r.f4bPf(i10, true);
        }
        return true;
    }

    public static final void nZA6mbkU(XbU7b xbU7b, net.one97.paytm.referral.model.AAnYcst aAnYcst, View view) {
        N1vNRFSd.eLbhX59K().checkDeepLinking(xbU7b.getContext(), aAnYcst.getDeeplink());
    }

    private final void ncaY0ovd(String category, String action, ArrayList eventLabels) {
        Context applicationContext;
        Context context = getContext();
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Bundle bundle = this.bundle;
        Bundle bundle2 = null;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ScanNPayPaymentsConstants.KEY_BUNDLE);
            bundle = null;
        }
        arrayList.add(bundle.getString("campaign_name_key", ""));
        Bundle bundle3 = this.bundle;
        if (bundle3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ScanNPayPaymentsConstants.KEY_BUNDLE);
            bundle3 = null;
        }
        arrayList.add(bundle3.getString("campaign_id_key", ""));
        Bundle bundle4 = this.bundle;
        if (bundle4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ScanNPayPaymentsConstants.KEY_BUNDLE);
            bundle4 = null;
        }
        arrayList.add(bundle4.getString("utm_source", ""));
        Bundle bundle5 = this.bundle;
        if (bundle5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ScanNPayPaymentsConstants.KEY_BUNDLE);
        } else {
            bundle2 = bundle5;
        }
        arrayList.add(bundle2.getString(Item.KEY_TAG, ""));
        arrayList.addAll(eventLabels);
        mnnFu(applicationContext, category, action, arrayList, "/referral_dashboard", "referral");
    }

    public static final void oTNo2(XbU7b xbU7b, IMpOqqn iMpOqqn) {
        FragmentActivity activity = xbU7b.getActivity();
        if (activity != null) {
            ItX6BnZf itX6BnZf = new ItX6BnZf();
            Intrinsics.checkNotNull(iMpOqqn);
            itX6BnZf.oBgel(iMpOqqn);
            itX6BnZf.show(activity.getSupportFragmentManager(), "t_and_c");
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01e0  */
    public static final void rVUZ0kT(final XbU7b xbU7b, Triple triple) {
        String strValueOf;
        ConstraintLayout constraintLayout = xbU7b.ayrlError;
        XR9Xco xR9Xco = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ayrlError");
            constraintLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).height = -2;
        AppCompatTextView appCompatTextView = xbU7b.irdeCenterText;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("irdeCenterText");
            appCompatTextView = null;
        }
        ViewGroup.LayoutParams layoutParams2 = appCompatTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) layoutParams2).q1ORKN = -1;
        int iIntValue = ((Number) triple.getFirst()).intValue();
        if (iIntValue == -1) {
            XR9Xco xR9Xco2 = xbU7b.referralStatus;
            if (xR9Xco2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
            } else {
                xR9Xco = xR9Xco2;
            }
            String display_name = xR9Xco.getDisplay_name();
            Intrinsics.checkNotNullExpressionValue(display_name, "getDisplay_name(...)");
            xbU7b.tGEOvI2("0", display_name);
            ArrayList<net.one97.paytm.referral.model.SFMiYa> referrals = xbU7b.cHqesYC().getRefereeListData().getData().getReferrals();
            if (referrals == null || referrals.isEmpty()) {
                xbU7b.kizXFy();
            }
        } else if (iIntValue == 0) {
            ArrayList<net.one97.paytm.referral.model.SFMiYa> referrals2 = xbU7b.cHqesYC().getRefereeListData().getData().getReferrals();
            if (referrals2 == null || referrals2.isEmpty()) {
                xbU7b.bPMWP();
            } else {
                AnimatedExpandableListView animatedExpandableListView = xbU7b.frExpandableList;
                if (animatedExpandableListView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("frExpandableList");
                    animatedExpandableListView = null;
                }
                ExpandableListAdapter expandableListAdapter = animatedExpandableListView.getExpandableListAdapter();
                Intrinsics.checkNotNull(expandableListAdapter, "null cannot be cast to non-null type net.one97.paytm.referral.adapter.ReferralDashboardExpandableAdapter");
                AXWzg4r aXWzg4r = (AXWzg4r) expandableListAdapter;
                aXWzg4r.d3penA(xbU7b.sxFvHXY());
                aXWzg4r.notifyDataSetChanged();
            }
            XR9Xco xR9Xco3 = xbU7b.referralStatus;
            if (xR9Xco3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
            } else {
                xR9Xco = xR9Xco3;
            }
            String display_name2 = xR9Xco.getDisplay_name();
            Intrinsics.checkNotNullExpressionValue(display_name2, "getDisplay_name(...)");
            xbU7b.tGEOvI2("0", display_name2);
        } else if (iIntValue == 1) {
            xbU7b.l67YuttP();
            xbU7b.wfoNLtWI();
            AnimatedExpandableListView animatedExpandableListView2 = xbU7b.frExpandableList;
            if (animatedExpandableListView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("frExpandableList");
                animatedExpandableListView2 = null;
            }
            ExpandableListAdapter expandableListAdapter2 = animatedExpandableListView2.getExpandableListAdapter();
            if (expandableListAdapter2 != null) {
                if (!xbU7b.cHqesYC().getHasNext()) {
                    ((AXWzg4r) expandableListAdapter2).d3penA(xbU7b.sxFvHXY());
                }
                ((AXWzg4r) expandableListAdapter2).notifyDataSetChanged();
            } else {
                ArrayList<net.one97.paytm.referral.model.SFMiYa> referrals3 = xbU7b.cHqesYC().getRefereeListData().getData().getReferrals();
                Intrinsics.checkNotNullExpressionValue(referrals3, "getReferrals(...)");
                Function3 function3 = xbU7b.clickEventMainContact;
                ArrayList arrayListSxFvHXY = !xbU7b.cHqesYC().getHasNext() ? xbU7b.sxFvHXY() : new ArrayList();
                ReferralDashboardViewModel referralDashboardViewModelCHqesYC = xbU7b.cHqesYC();
                XR9Xco xR9Xco4 = xbU7b.referralStatus;
                if (xR9Xco4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
                    xR9Xco4 = null;
                }
                final AXWzg4r aXWzg4r2 = new AXWzg4r(referrals3, function3, arrayListSxFvHXY, referralDashboardViewModelCHqesYC, StringsKt.equals("active", xR9Xco4.getStatus(), true));
                AnimatedExpandableListView animatedExpandableListView3 = xbU7b.frExpandableList;
                if (animatedExpandableListView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("frExpandableList");
                    animatedExpandableListView3 = null;
                }
                animatedExpandableListView3.setAdapter(aXWzg4r2);
                AnimatedExpandableListView animatedExpandableListView4 = xbU7b.frExpandableList;
                if (animatedExpandableListView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("frExpandableList");
                    animatedExpandableListView4 = null;
                }
                animatedExpandableListView4.setDivider(null);
                AnimatedExpandableListView animatedExpandableListView5 = xbU7b.frExpandableList;
                if (animatedExpandableListView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("frExpandableList");
                    animatedExpandableListView5 = null;
                }
                animatedExpandableListView5.setGroupIndicator(null);
                ArrayList<net.one97.paytm.referral.model.SFMiYa> referrals4 = xbU7b.cHqesYC().getRefereeListData().getData().getReferrals();
                if (referrals4 != null && !referrals4.isEmpty() && xbU7b.cHqesYC().getRefereeListData().getData().getReferrals().size() > 0 && xbU7b.cHqesYC().getRefereeListData().getData().getReferrals().get(0).getCollectibleListShown().booleanValue()) {
                    AnimatedExpandableListView animatedExpandableListView6 = xbU7b.frExpandableList;
                    if (animatedExpandableListView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("frExpandableList");
                        animatedExpandableListView6 = null;
                    }
                    animatedExpandableListView6.expandGroup(0);
                }
                XR9Xco xR9Xco5 = xbU7b.referralStatus;
                if (xR9Xco5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
                    xR9Xco5 = null;
                }
                if (StringsKt.equals("active", xR9Xco5.getStatus(), true)) {
                    AnimatedExpandableListView animatedExpandableListView7 = xbU7b.frExpandableList;
                    if (animatedExpandableListView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("frExpandableList");
                        animatedExpandableListView7 = null;
                    }
                    animatedExpandableListView7.setOnGroupClickListener(new ExpandableListView.OnGroupClickListener() { // from class: um.LNd998w
                        @Override // android.widget.ExpandableListView.OnGroupClickListener
                        public final boolean onGroupClick(ExpandableListView expandableListView, View view, int i10, long j10) {
                            return XbU7b.k5jtefQd(this.eszJ2B0a, aXWzg4r2, expandableListView, view, i10, j10);
                        }
                    });
                }
                if (xbU7b.cHqesYC().getHasNext()) {
                    strValueOf = xbU7b.cHqesYC().getRefereeListData().getData().getReferrals().size() + ku.XbU7b.ANY_NON_NULL_MARKER;
                } else {
                    strValueOf = String.valueOf(xbU7b.cHqesYC().getRefereeListData().getData().getReferrals().size());
                }
                XR9Xco xR9Xco6 = xbU7b.referralStatus;
                if (xR9Xco6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
                    xR9Xco6 = null;
                }
                String display_name3 = xR9Xco6.getDisplay_name();
                Intrinsics.checkNotNullExpressionValue(display_name3, "getDisplay_name(...)");
                xbU7b.tGEOvI2(strValueOf, display_name3);
                XR9Xco xR9Xco7 = xbU7b.referralStatus;
                if (xR9Xco7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
                    xR9Xco7 = null;
                }
                if (StringsKt.equals("active", xR9Xco7.getStatus(), true)) {
                    xbU7b.ii763sXT();
                } else {
                    XR9Xco xR9Xco8 = xbU7b.referralStatus;
                    if (xR9Xco8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
                    } else {
                        xR9Xco = xR9Xco8;
                    }
                    if (StringsKt.equals("failure", xR9Xco.getStatus(), true)) {
                        xbU7b.ii763sXT();
                    }
                }
            }
        }
        xbU7b.eLTtT();
    }

    private final ArrayList sxFvHXY() {
        if (!(getActivity() instanceof ReferralDashboardLandingActivity)) {
            return new ArrayList();
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.referral.activity.ReferralDashboardLandingActivity");
        return ((ReferralDashboardLandingActivity) activity).getContactList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y2LsG() {
        if (cHqesYC().getIsLoading() || !cHqesYC().getHasNext()) {
            return;
        }
        oBgel();
    }

    /* JADX WARN: Code duplicated, block: B:59:0x01a8  */
    public static final Unit yhZm6(XbU7b xbU7b, int i10, int i11, String value) {
        String referralReward;
        String sanitizedNumber;
        String sanitizedNumber2;
        String sanitizedNumber3;
        Intrinsics.checkNotNullParameter(value, "value");
        XR9Xco xR9Xco = null;
        switch (i11) {
            case GU39Hcg.CAMERA_UNAVAILABLE_DO_NOT_DISTURB /* 10001 */:
                net.one97.paytm.referral.model.SFMiYa sFMiYa = xbU7b.cHqesYC().getRefereeListData().getData().getReferrals().get(i10);
                if (Intrinsics.areEqual("COMPLETED", sFMiYa.getReferralStatus()) && ((referralReward = sFMiYa.getReferralReward()) == null || StringsKt.isBlank(referralReward))) {
                    xbU7b.ujRx4Hw0();
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(sFMiYa.getCta());
                    XR9Xco xR9Xco2 = xbU7b.referralStatus;
                    if (xR9Xco2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
                        xR9Xco2 = null;
                    }
                    if (StringsKt.equals(xR9Xco2.getStatus(), "ACTIVE", true)) {
                        String sanitizedNumber4 = sFMiYa.getSanitizedNumber();
                        Intrinsics.checkNotNullExpressionValue(sanitizedNumber4, "getSanitizedNumber(...)");
                        if (sanitizedNumber4.length() > 0) {
                            String sanitizedNumber5 = sFMiYa.getSanitizedNumber();
                            Intrinsics.checkNotNullExpressionValue(sanitizedNumber5, "getSanitizedNumber(...)");
                            if (StringsKt.startsWith$default(sanitizedNumber5, "+91", false, 2, (Object) null) && sFMiYa.getSanitizedNumber().length() == 13) {
                                Lx1jI lx1jI = Lx1jI.eszJ2B0a;
                                Context contextRequireContext = xbU7b.requireContext();
                                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                                String sanitizedNumber6 = sFMiYa.getSanitizedNumber();
                                Intrinsics.checkNotNullExpressionValue(sanitizedNumber6, "getSanitizedNumber(...)");
                                String refereeP2pChatMessage = sFMiYa.getRefereeP2pChatMessage();
                                Intrinsics.checkNotNullExpressionValue(refereeP2pChatMessage, "getRefereeP2pChatMessage(...)");
                                lx1jI.uTIfLNK0(contextRequireContext, sanitizedNumber6, refereeP2pChatMessage);
                                arrayList.add("unmasked");
                            } else {
                                N1vNRFSd.eLbhX59K().invokeChatForReferral(xbU7b.requireContext(), sFMiYa.getRefereeId(), sFMiYa.getRefereeP2pChatMessage(), sFMiYa.getRefereeName());
                                arrayList.add("masked");
                            }
                        } else {
                            N1vNRFSd.eLbhX59K().invokeChatForReferral(xbU7b.requireContext(), sFMiYa.getRefereeId(), sFMiYa.getRefereeP2pChatMessage(), sFMiYa.getRefereeName());
                            arrayList.add("masked");
                        }
                    } else {
                        N1vNRFSd.eLbhX59K().invokeChatForReferral(xbU7b.requireContext(), sFMiYa.getRefereeId(), sFMiYa.getRefereeP2pChatMessage(), sFMiYa.getRefereeName());
                        arrayList.add("masked");
                    }
                    XR9Xco xR9Xco3 = xbU7b.referralStatus;
                    if (xR9Xco3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
                    } else {
                        xR9Xco = xR9Xco3;
                    }
                    String status = xR9Xco.getStatus();
                    Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String lowerCase = status.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    xbU7b.ncaY0ovd(lowerCase, SFConstants.CTA_CLICKED, arrayList);
                }
                break;
            case GU39Hcg.CAMERA_CHARACTERISTICS_CREATION_ERROR /* 10002 */:
                xbU7b.iQdQxA(i10, false, "REFERRALS");
                break;
            case 10003:
                xbU7b.iQdQxA(i10, true, "REFERRALS");
                break;
            case 10004:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(value);
                ArrayList<net.one97.paytm.referral.model.SFMiYa> referrals = xbU7b.cHqesYC().getRefereeListData().getData().getReferrals();
                Intrinsics.checkNotNullExpressionValue(referrals, "getReferrals(...)");
                net.one97.paytm.referral.model.SFMiYa sFMiYa2 = (net.one97.paytm.referral.model.SFMiYa) CollectionsKt.getOrNull(referrals, i10);
                if (sFMiYa2 != null) {
                    XR9Xco xR9Xco4 = xbU7b.referralStatus;
                    if (xR9Xco4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
                        xR9Xco4 = null;
                    }
                    if (!StringsKt.equals(xR9Xco4.getStatus(), "ACTIVE", true) || (sanitizedNumber = sFMiYa2.getSanitizedNumber()) == null || sanitizedNumber.length() <= 0 || (sanitizedNumber2 = sFMiYa2.getSanitizedNumber()) == null || !StringsKt.startsWith$default(sanitizedNumber2, "+91", false, 2, (Object) null) || (sanitizedNumber3 = sFMiYa2.getSanitizedNumber()) == null || sanitizedNumber3.length() != 13) {
                        arrayList2.add("masked");
                    } else {
                        arrayList2.add("unmasked");
                    }
                }
                XR9Xco xR9Xco5 = xbU7b.referralStatus;
                if (xR9Xco5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
                } else {
                    xR9Xco = xR9Xco5;
                }
                String status2 = xR9Xco.getStatus();
                Intrinsics.checkNotNullExpressionValue(status2, "getStatus(...)");
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String lowerCase2 = status2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                xbU7b.ncaY0ovd(lowerCase2, SFConstants.CTA_CLICKED, arrayList2);
                break;
            case 10005:
                xbU7b.ncaY0ovd("failed", "retry_clicked", new ArrayList());
                Lx1jI lx1jI2 = Lx1jI.eszJ2B0a;
                String strXdu68 = xbU7b.xdu68();
                Context contextRequireContext2 = xbU7b.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                lx1jI2.uYRSwDm(strXdu68, contextRequireContext2);
                break;
            case 10006:
                net.one97.paytm.referral.model.SFMiYa sFMiYa3 = xbU7b.cHqesYC().getRefereeListData().getData().getReferrals().get(i10);
                String rewardDeeplink = sFMiYa3.getRewardDeeplink();
                if (rewardDeeplink != null && rewardDeeplink.length() != 0) {
                    N1vNRFSd.eLbhX59K().checkDeepLinking(xbU7b.getContext(), sFMiYa3.getRewardDeeplink());
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public final void aDAs2Wj(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNullParameter(bottomSheetDialog, "<set-?>");
        this.bottomSheetDialog = bottomSheetDialog;
    }

    public final BottomSheetDialog awwDYus() {
        BottomSheetDialog bottomSheetDialog = this.bottomSheetDialog;
        if (bottomSheetDialog != null) {
            return bottomSheetDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x016e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0172  */
    /* JADX WARN: Code duplicated, block: B:87:0x0185  */
    /* JADX WARN: Code duplicated, block: B:89:0x0189  */
    public final void bPMWP() {
        AppCompatTextView appCompatTextView;
        CardView cardView;
        dtqdTx();
        ConstraintLayout constraintLayout = this.ayrlError;
        XR9Xco xR9Xco = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ayrlError");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(0);
        AppCompatTextView appCompatTextView2 = this.irdeReferNowText;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("irdeReferNowText");
            appCompatTextView2 = null;
        }
        appCompatTextView2.setText(getString(Mp.HicDZW.refer_now));
        AppCompatImageView appCompatImageView = this.irdeImage;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("irdeImage");
            appCompatImageView = null;
        }
        appCompatImageView.setVisibility(8);
        ArrayList arrayListSxFvHXY = sxFvHXY();
        if (arrayListSxFvHXY.size() != 0) {
            CardView cardView2 = this.irdeReferNowCard;
            if (cardView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("irdeReferNowCard");
                cardView2 = null;
            }
            cardView2.setVisibility(8);
            AppCompatTextView appCompatTextView3 = this.irdeReferNowText;
            if (appCompatTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("irdeReferNowText");
                appCompatTextView3 = null;
            }
            appCompatTextView3.setVisibility(8);
            ArrayList<net.one97.paytm.referral.model.SFMiYa> referrals = cHqesYC().getRefereeListData().getData().getReferrals();
            Intrinsics.checkNotNullExpressionValue(referrals, "getReferrals(...)");
            Function3 function3 = this.clickEventMainContact;
            ReferralDashboardViewModel referralDashboardViewModelCHqesYC = cHqesYC();
            XR9Xco xR9Xco2 = this.referralStatus;
            if (xR9Xco2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
                xR9Xco2 = null;
            }
            AXWzg4r aXWzg4r = new AXWzg4r(referrals, function3, arrayListSxFvHXY, referralDashboardViewModelCHqesYC, StringsKt.equals("active", xR9Xco2.getStatus(), true));
            AnimatedExpandableListView animatedExpandableListView = this.frExpandableList;
            if (animatedExpandableListView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("frExpandableList");
                animatedExpandableListView = null;
            }
            animatedExpandableListView.setAdapter(aXWzg4r);
            AnimatedExpandableListView animatedExpandableListView2 = this.frExpandableList;
            if (animatedExpandableListView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("frExpandableList");
                animatedExpandableListView2 = null;
            }
            animatedExpandableListView2.setDivider(null);
            AnimatedExpandableListView animatedExpandableListView3 = this.frExpandableList;
            if (animatedExpandableListView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("frExpandableList");
                animatedExpandableListView3 = null;
            }
            animatedExpandableListView3.setGroupIndicator(null);
            ConstraintLayout constraintLayout2 = this.ayrlError;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ayrlError");
                constraintLayout2 = null;
            }
            ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ConstraintLayout.LayoutParams) layoutParams).q1ORKN = -1;
        }
        XR9Xco xR9Xco3 = this.referralStatus;
        if (xR9Xco3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
            xR9Xco3 = null;
        }
        String status = xR9Xco3.getStatus();
        if (status == null) {
            appCompatTextView = this.irdeCenterText;
            if (appCompatTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("irdeCenterText");
                appCompatTextView = null;
            }
            appCompatTextView.setText(getString(Mp.HicDZW.empty_default_referral_message));
            if (arrayListSxFvHXY.size() == 0) {
                cardView = this.irdeReferNowCard;
                if (cardView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("irdeReferNowCard");
                    cardView = null;
                }
                cardView.setVisibility(0);
            }
        } else {
            int iHashCode = status.hashCode();
            if (iHashCode != -368591510) {
                if (iHashCode != 1383663147) {
                    if (iHashCode == 1925346054 && status.equals("ACTIVE")) {
                        AppCompatTextView appCompatTextView4 = this.irdeCenterText;
                        if (appCompatTextView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("irdeCenterText");
                            appCompatTextView4 = null;
                        }
                        appCompatTextView4.setText(getString(Mp.HicDZW.empty_active_referral_message));
                        if (arrayListSxFvHXY.size() == 0) {
                            CardView cardView3 = this.irdeReferNowCard;
                            if (cardView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("irdeReferNowCard");
                                cardView3 = null;
                            }
                            cardView3.setVisibility(0);
                        }
                    } else {
                        appCompatTextView = this.irdeCenterText;
                        if (appCompatTextView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("irdeCenterText");
                            appCompatTextView = null;
                        }
                        appCompatTextView.setText(getString(Mp.HicDZW.empty_default_referral_message));
                        if (arrayListSxFvHXY.size() == 0) {
                            cardView = this.irdeReferNowCard;
                            if (cardView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("irdeReferNowCard");
                                cardView = null;
                            }
                            cardView.setVisibility(0);
                        }
                    }
                } else if (status.equals("COMPLETED")) {
                    AppCompatTextView appCompatTextView5 = this.irdeCenterText;
                    if (appCompatTextView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("irdeCenterText");
                        appCompatTextView5 = null;
                    }
                    appCompatTextView5.setText(getString(Mp.HicDZW.empty_completed_referral_message));
                    if (arrayListSxFvHXY.size() == 0) {
                        CardView cardView4 = this.irdeReferNowCard;
                        if (cardView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("irdeReferNowCard");
                            cardView4 = null;
                        }
                        cardView4.setVisibility(0);
                    }
                } else {
                    appCompatTextView = this.irdeCenterText;
                    if (appCompatTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("irdeCenterText");
                        appCompatTextView = null;
                    }
                    appCompatTextView.setText(getString(Mp.HicDZW.empty_default_referral_message));
                    if (arrayListSxFvHXY.size() == 0) {
                        cardView = this.irdeReferNowCard;
                        if (cardView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("irdeReferNowCard");
                            cardView = null;
                        }
                        cardView.setVisibility(0);
                    }
                }
            } else if (status.equals("FAILURE")) {
                AppCompatTextView appCompatTextView6 = this.irdeCenterText;
                if (appCompatTextView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("irdeCenterText");
                    appCompatTextView6 = null;
                }
                appCompatTextView6.setText(getString(Mp.HicDZW.failed_referral_message));
                if (arrayListSxFvHXY.size() == 0) {
                    CardView cardView5 = this.irdeReferNowCard;
                    if (cardView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("irdeReferNowCard");
                        cardView5 = null;
                    }
                    cardView5.setVisibility(8);
                }
            } else {
                appCompatTextView = this.irdeCenterText;
                if (appCompatTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("irdeCenterText");
                    appCompatTextView = null;
                }
                appCompatTextView.setText(getString(Mp.HicDZW.empty_default_referral_message));
                if (arrayListSxFvHXY.size() == 0) {
                    cardView = this.irdeReferNowCard;
                    if (cardView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("irdeReferNowCard");
                        cardView = null;
                    }
                    cardView.setVisibility(0);
                }
            }
        }
        XR9Xco xR9Xco4 = this.referralStatus;
        if (xR9Xco4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
        } else {
            xR9Xco = xR9Xco4;
        }
        String status2 = xR9Xco.getStatus();
        Intrinsics.checkNotNullExpressionValue(status2, "getStatus(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = status2.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        ncaY0ovd(lowerCase, "empty_screen_visible", new ArrayList());
    }

    public final ReferralDashboardViewModel cHqesYC() {
        ReferralDashboardViewModel referralDashboardViewModel = this.yourReferralViewModel;
        if (referralDashboardViewModel != null) {
            return referralDashboardViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("yourReferralViewModel");
        return null;
    }

    public final void dtqdTx() {
        LinearLayout linearLayout = this.fyrBonusDataRoot;
        ConstraintLayout constraintLayout = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fyrBonusDataRoot");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        ConstraintLayout constraintLayout2 = this.fyrWinBox1;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fyrWinBox1");
            constraintLayout2 = null;
        }
        constraintLayout2.setVisibility(8);
        ConstraintLayout constraintLayout3 = this.fyrWinBox2;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fyrWinBox2");
        } else {
            constraintLayout = constraintLayout3;
        }
        constraintLayout.setVisibility(8);
    }

    public final void eKMa02P(ViewGroup boxView, final net.one97.paytm.referral.model.AAnYcst bonusDetail) {
        ((AppCompatTextView) boxView.findViewById(W7Cnq5.iyrwbWinAMount)).setText(StringsKt.trim((CharSequence) cHqesYC().gUh8W(bonusDetail, "", "")).toString());
        String redemption_type = bonusDetail.getRedemption_type();
        if (redemption_type != null) {
            int iHashCode = redemption_type.hashCode();
            if (iHashCode != -1281892446) {
                if (iHashCode != 24489626) {
                    if (iHashCode == 94839810 && redemption_type.equals("coins")) {
                        AppCompatTextView appCompatTextView = (AppCompatTextView) boxView.findViewById(W7Cnq5.iyrwbWinTypeText);
                        FragmentActivity activity = getActivity();
                        appCompatTextView.setText(activity != null ? activity.getString(Mp.HicDZW.cashback_points_won) : null);
                    }
                } else if (redemption_type.equals("cashback")) {
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) boxView.findViewById(W7Cnq5.iyrwbWinTypeText);
                    FragmentActivity activity2 = getActivity();
                    appCompatTextView2.setText(activity2 != null ? activity2.getString(Mp.HicDZW.cashback_won) : null);
                }
            } else if (redemption_type.equals("goldcoins")) {
                AppCompatTextView appCompatTextView3 = (AppCompatTextView) boxView.findViewById(W7Cnq5.iyrwbWinTypeText);
                FragmentActivity activity3 = getActivity();
                appCompatTextView3.setText(activity3 != null ? activity3.getString(Mp.HicDZW.referral_dashboard_gold_points_won) : null);
            }
        }
        String deeplink = bonusDetail.getDeeplink();
        if (deeplink == null || deeplink.length() == 0) {
            return;
        }
        boxView.setOnClickListener(new View.OnClickListener() { // from class: um.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XbU7b.nZA6mbkU(this.njNibPNp, bonusDetail, view);
            }
        });
    }

    public final void eLTtT() {
        View view = this.fyrWhiteBackground;
        ShimmerFrameLayout shimmerFrameLayout = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fyrWhiteBackground");
            view = null;
        }
        view.setVisibility(8);
        ShimmerFrameLayout shimmerFrameLayout2 = this.referralShimmerRoot;
        if (shimmerFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referralShimmerRoot");
            shimmerFrameLayout2 = null;
        }
        shimmerFrameLayout2.mTWLV();
        ShimmerFrameLayout shimmerFrameLayout3 = this.referralShimmerRoot;
        if (shimmerFrameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referralShimmerRoot");
        } else {
            shimmerFrameLayout = shimmerFrameLayout3;
        }
        shimmerFrameLayout.setVisibility(8);
    }

    public final String eYV4OT() {
        Bundle bundle = this.bundle;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ScanNPayPaymentsConstants.KEY_BUNDLE);
            bundle = null;
        }
        String string = bundle.getString("group", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void egPsQi() {
        View view = this.fyrWhiteBackground;
        ShimmerFrameLayout shimmerFrameLayout = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fyrWhiteBackground");
            view = null;
        }
        view.setVisibility(0);
        ShimmerFrameLayout shimmerFrameLayout2 = this.referralShimmerRoot;
        if (shimmerFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referralShimmerRoot");
            shimmerFrameLayout2 = null;
        }
        shimmerFrameLayout2.setVisibility(0);
        ShimmerFrameLayout shimmerFrameLayout3 = this.referralShimmerRoot;
        if (shimmerFrameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referralShimmerRoot");
        } else {
            shimmerFrameLayout = shimmerFrameLayout3;
        }
        shimmerFrameLayout.yxejkub();
    }

    public final View getMView() {
        View view = this.mView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mView");
        return null;
    }

    public final void kizXFy() {
        dtqdTx();
        LinearLayout linearLayout = this.fyrBonusDataRoot;
        XR9Xco xR9Xco = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fyrBonusDataRoot");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        AppCompatImageView appCompatImageView = this.irdeImage;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("irdeImage");
            appCompatImageView = null;
        }
        appCompatImageView.setVisibility(0);
        ConstraintLayout constraintLayout = this.ayrlError;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ayrlError");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(0);
        AppCompatTextView appCompatTextView = this.irdeCenterText;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("irdeCenterText");
            appCompatTextView = null;
        }
        appCompatTextView.setText(getString(Mp.HicDZW.referral_dashboard_something_went_wrong));
        AppCompatTextView appCompatTextView2 = this.irdeReferNowText;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("irdeReferNowText");
            appCompatTextView2 = null;
        }
        appCompatTextView2.setText(getString(Mp.HicDZW.referral_dashboard_try_again));
        ConstraintLayout constraintLayout2 = this.ayrlError;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ayrlError");
            constraintLayout2 = null;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).height = -1;
        AppCompatTextView appCompatTextView3 = this.irdeCenterText;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("irdeCenterText");
            appCompatTextView3 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = appCompatTextView3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
        ConstraintLayout constraintLayout3 = this.ayrlError;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ayrlError");
            constraintLayout3 = null;
        }
        layoutParams3.q1ORKN = constraintLayout3.getId();
        XR9Xco xR9Xco2 = this.referralStatus;
        if (xR9Xco2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
        } else {
            xR9Xco = xR9Xco2;
        }
        String status = xR9Xco.getStatus();
        Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = status.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        ncaY0ovd(lowerCase, "error_state_visible", new ArrayList());
    }

    public final void l67YuttP() {
        ConstraintLayout constraintLayout = this.ayrlError;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ayrlError");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(8);
        AppCompatTextView appCompatTextView = this.irdeReferNowText;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("irdeReferNowText");
            appCompatTextView = null;
        }
        appCompatTextView.setText(getString(Mp.HicDZW.refer_now));
        ConstraintLayout constraintLayout3 = this.ayrlError;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ayrlError");
        } else {
            constraintLayout2 = constraintLayout3;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) layoutParams).q1ORKN = -1;
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String eventCategory, String eventAction, ArrayList labels, String screenName, String verticalId) {
        this.njNibPNp.mnnFu(context, eventCategory, eventAction, labels, screenName, verticalId);
    }

    public final void oBgel() {
        XR9Xco xR9Xco = null;
        ConstraintLayout constraintLayout = null;
        if (!p497q7.Lx1jI.eGN7m5(getActivity())) {
            ConstraintLayout constraintLayout2 = this.fyrInternetError;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fyrInternetError");
                constraintLayout2 = null;
            }
            constraintLayout2.setVisibility(0);
            ConstraintLayout constraintLayout3 = this.fyrShimmer;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fyrShimmer");
            } else {
                constraintLayout = constraintLayout3;
            }
            constraintLayout.setVisibility(8);
            return;
        }
        ConstraintLayout constraintLayout4 = this.fyrInternetError;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fyrInternetError");
            constraintLayout4 = null;
        }
        constraintLayout4.setVisibility(8);
        ConstraintLayout constraintLayout5 = this.fyrShimmer;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fyrShimmer");
            constraintLayout5 = null;
        }
        constraintLayout5.setVisibility(0);
        cHqesYC().njNibPNp(true);
        ReferralDashboardViewModel referralDashboardViewModelCHqesYC = cHqesYC();
        String strEYV4OT = eYV4OT();
        XR9Xco xR9Xco2 = this.referralStatus;
        if (xR9Xco2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
        } else {
            xR9Xco = xR9Xco2;
        }
        referralDashboardViewModelCHqesYC.d1Kf5("", strEYV4OT, xR9Xco);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(v10, "v");
        int id2 = v10.getId();
        CardView cardView = this.irdeReferNowCard;
        XR9Xco xR9Xco = null;
        CardView cardView2 = null;
        XR9Xco xR9Xco2 = null;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("irdeReferNowCard");
            cardView = null;
        }
        if (id2 != cardView.getId()) {
            AppCompatTextView appCompatTextView = this.irdeReferNowText;
            if (appCompatTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("irdeReferNowText");
                appCompatTextView = null;
            }
            if (id2 != appCompatTextView.getId()) {
                AppCompatTextView appCompatTextView2 = this.referralErrorCardText;
                if (appCompatTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("referralErrorCardText");
                    appCompatTextView2 = null;
                }
                if (id2 != appCompatTextView2.getId()) {
                    CardView cardView3 = this.referralErrorCard;
                    if (cardView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("referralErrorCard");
                    } else {
                        cardView2 = cardView3;
                    }
                    if (id2 != cardView2.getId()) {
                        return;
                    }
                }
                oBgel();
                return;
            }
        }
        AppCompatImageView appCompatImageView = this.irdeImage;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("irdeImage");
            appCompatImageView = null;
        }
        if (appCompatImageView.getVisibility() == 0) {
            egPsQi();
            oBgel();
            XR9Xco xR9Xco3 = this.referralStatus;
            if (xR9Xco3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
            } else {
                xR9Xco2 = xR9Xco3;
            }
            String status = xR9Xco2.getStatus();
            Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = status.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            ncaY0ovd(lowerCase, "refer_now_clicked", new ArrayList());
            return;
        }
        Context context = getContext();
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            Lx1jI lx1jI = Lx1jI.eszJ2B0a;
            Bundle bundle = this.bundle;
            if (bundle == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ScanNPayPaymentsConstants.KEY_BUNDLE);
                bundle = null;
            }
            lx1jI.uYRSwDm(bundle.getString("share_message", ""), applicationContext);
        }
        ArrayList arrayList = new ArrayList();
        XR9Xco xR9Xco4 = this.referralStatus;
        if (xR9Xco4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
        } else {
            xR9Xco = xR9Xco4;
        }
        String status2 = xR9Xco.getStatus();
        Intrinsics.checkNotNullExpressionValue(status2, "getStatus(...)");
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        String lowerCase2 = status2.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        ncaY0ovd(lowerCase2, "refer_now_clicked", arrayList);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        zHXKq7(new ReferralDashboardViewModel(RFQ3AA8.eszJ2B0a.ivfTYNl()));
        setMView(inflater.inflate(Mp.GU39Hcg.fragment_your_referrals, container, false));
        zQo6G(savedInstanceState);
        return getMView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        String str = this.REFERRAL_STATUS_KEY;
        XR9Xco xR9Xco = this.referralStatus;
        Bundle bundle = null;
        if (xR9Xco == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
            xR9Xco = null;
        }
        outState.putSerializable(str, xR9Xco);
        String str2 = this.BONUS_DETAIL_KEY;
        ArrayList arrayList = this.bonusDetailArray;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bonusDetailArray");
            arrayList = null;
        }
        outState.putSerializable(str2, arrayList);
        String str3 = this.BUNDLE_KEY;
        Bundle bundle2 = this.bundle;
        if (bundle2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ScanNPayPaymentsConstants.KEY_BUNDLE);
        } else {
            bundle = bundle2;
        }
        outState.putBundle(str3, bundle);
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initUI();
        cHqesYC().getRefereeListUpdated().observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: um.AAnYcst
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                XbU7b.rVUZ0kT(this.njNibPNp, (Triple) obj);
            }
        });
        cHqesYC().getTAndCData().observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: um.RFQ3AA8
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                XbU7b.oTNo2(this.njNibPNp, (IMpOqqn) obj);
            }
        });
        egPsQi();
        oBgel();
        verQq();
        CardView cardView = this.irdeReferNowCard;
        AppCompatTextView appCompatTextView = null;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("irdeReferNowCard");
            cardView = null;
        }
        cardView.setOnClickListener(this);
        AppCompatTextView appCompatTextView2 = this.irdeReferNowText;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("irdeReferNowText");
            appCompatTextView2 = null;
        }
        appCompatTextView2.setOnClickListener(this);
        CardView cardView2 = this.referralErrorCard;
        if (cardView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referralErrorCard");
            cardView2 = null;
        }
        cardView2.setOnClickListener(this);
        AppCompatTextView appCompatTextView3 = this.referralErrorCardText;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referralErrorCardText");
        } else {
            appCompatTextView = appCompatTextView3;
        }
        appCompatTextView.setOnClickListener(this);
        zECWbFJ();
    }

    public final void setMView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mView = view;
    }

    public final void tGEOvI2(String count, String status) {
        xUx1Ru(count, status);
    }

    public final void ujRx4Hw0() {
        WebSettings settings;
        ViewGroup.LayoutParams layoutParams;
        Tp.N1vNRFSd n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a;
        String strPGHyP = n1vNRFSd.pGHyP();
        if (strPGHyP != null && Bv3FS.aXYSYCVY(strPGHyP, n1vNRFSd.oyaOvpOs())) {
            int i10 = Resources.getSystem().getDisplayMetrics().heightPixels;
            aDAs2Wj(new BottomSheetDialog(requireContext(), JQAVH.deal_bottom_sheet_theme));
            awwDYus().setContentView(Mp.GU39Hcg.cashback_bottom_sheet_tnc);
            awwDYus().setCancelable(false);
            awwDYus().show();
            ConstraintLayout constraintLayout = (ConstraintLayout) awwDYus().findViewById(W7Cnq5.dmbsRootView);
            if (constraintLayout != null && (layoutParams = constraintLayout.getLayoutParams()) != null) {
                layoutParams.height = (int) (((double) i10) * 0.5d);
            }
            WebView webView = (WebView) awwDYus().findViewById(W7Cnq5.tnc_webview);
            if (webView != null && (settings = webView.getSettings()) != null) {
                settings.setJavaScriptEnabled(true);
                settings.setAllowFileAccess(false);
                settings.setAllowContentAccess(false);
                int i11 = Build.VERSION.SDK_INT;
                settings.setAllowFileAccessFromFileURLs(false);
                settings.setAllowUniversalAccessFromFileURLs(false);
                if (i11 >= 26) {
                    settings.setSafeBrowsingEnabled(true);
                }
            }
            if (webView != null) {
                webView.addJavascriptInterface(new net.one97.paytm.referral.utility.JQAVH(awwDYus()), "PaytmJavaScriptInterface");
            }
            if (webView != null) {
                webView.loadUrl(strPGHyP);
            }
        }
    }

    public final void verQq() {
        AnimatedExpandableListView animatedExpandableListView = this.frExpandableList;
        if (animatedExpandableListView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("frExpandableList");
            animatedExpandableListView = null;
        }
        animatedExpandableListView.setOnScrollListener(new AAnYcst());
    }

    public final void wfoNLtWI() {
        XR9Xco xR9Xco = this.referralStatus;
        LinearLayout linearLayout = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        LinearLayout linearLayout2 = null;
        if (xR9Xco == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
            xR9Xco = null;
        }
        if (!Intrinsics.areEqual("COMPLETED", xR9Xco.getStatus())) {
            LinearLayout linearLayout3 = this.fyrBonusDataRoot;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fyrBonusDataRoot");
            } else {
                linearLayout = linearLayout3;
            }
            linearLayout.setVisibility(8);
            return;
        }
        LinearLayout linearLayout4 = this.fyrBonusDataRoot;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fyrBonusDataRoot");
            linearLayout4 = null;
        }
        linearLayout4.setVisibility(0);
        ArrayList arrayList3 = this.bonusDetailArray;
        if (arrayList3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bonusDetailArray");
            arrayList3 = null;
        }
        int size = arrayList3.size();
        if (size == 0) {
            LinearLayout linearLayout5 = this.fyrBonusDataRoot;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fyrBonusDataRoot");
            } else {
                linearLayout2 = linearLayout5;
            }
            linearLayout2.setVisibility(8);
            return;
        }
        if (size == 1) {
            ConstraintLayout constraintLayout = this.fyrWinBox1;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fyrWinBox1");
                constraintLayout = null;
            }
            constraintLayout.setVisibility(0);
            ConstraintLayout constraintLayout2 = this.fyrWinBox2;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fyrWinBox2");
                constraintLayout2 = null;
            }
            constraintLayout2.setVisibility(8);
            ConstraintLayout constraintLayout3 = this.fyrWinBox1;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fyrWinBox1");
                constraintLayout3 = null;
            }
            ArrayList arrayList4 = this.bonusDetailArray;
            if (arrayList4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bonusDetailArray");
            } else {
                arrayList2 = arrayList4;
            }
            Object obj = arrayList2.get(0);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            eKMa02P(constraintLayout3, (net.one97.paytm.referral.model.AAnYcst) obj);
            return;
        }
        if (size != 2) {
            return;
        }
        ConstraintLayout constraintLayout4 = this.fyrWinBox1;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fyrWinBox1");
            constraintLayout4 = null;
        }
        constraintLayout4.setVisibility(0);
        ConstraintLayout constraintLayout5 = this.fyrWinBox2;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fyrWinBox2");
            constraintLayout5 = null;
        }
        constraintLayout5.setVisibility(0);
        ConstraintLayout constraintLayout6 = this.fyrWinBox1;
        if (constraintLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fyrWinBox1");
            constraintLayout6 = null;
        }
        ArrayList arrayList5 = this.bonusDetailArray;
        if (arrayList5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bonusDetailArray");
            arrayList5 = null;
        }
        Object obj2 = arrayList5.get(0);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        eKMa02P(constraintLayout6, (net.one97.paytm.referral.model.AAnYcst) obj2);
        ConstraintLayout constraintLayout7 = this.fyrWinBox2;
        if (constraintLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fyrWinBox2");
            constraintLayout7 = null;
        }
        ArrayList arrayList6 = this.bonusDetailArray;
        if (arrayList6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bonusDetailArray");
        } else {
            arrayList = arrayList6;
        }
        Object obj3 = arrayList.get(1);
        Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
        eKMa02P(constraintLayout7, (net.one97.paytm.referral.model.AAnYcst) obj3);
    }

    public final void xUx1Ru(String count, String status) {
        if (getActivity() instanceof ReferralDashboardLandingActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.referral.activity.ReferralDashboardLandingActivity");
            ((ReferralDashboardLandingActivity) activity).jLPNJQ(count, status);
        }
    }

    public final String xdu68() {
        Bundle bundle = this.bundle;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ScanNPayPaymentsConstants.KEY_BUNDLE);
            bundle = null;
        }
        String string = bundle.getString("share_message", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void zECWbFJ() {
        XR9Xco xR9Xco = this.referralStatus;
        if (xR9Xco == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referralStatus");
            xR9Xco = null;
        }
        String status = xR9Xco.getStatus();
        Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = status.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        ncaY0ovd(lowerCase, "screen_loaded", new ArrayList());
    }

    public final void zHXKq7(ReferralDashboardViewModel referralDashboardViewModel) {
        Intrinsics.checkNotNullParameter(referralDashboardViewModel, "<set-?>");
        this.yourReferralViewModel = referralDashboardViewModel;
    }

    public final void zQo6G(Bundle savedInstanceState) {
        Objects.toString(savedInstanceState);
        if (savedInstanceState != null) {
            Serializable serializable = savedInstanceState.getSerializable(this.REFERRAL_STATUS_KEY);
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.referral.model.ReferralStatus");
            this.referralStatus = (XR9Xco) serializable;
            Serializable serializable2 = savedInstanceState.getSerializable(this.BONUS_DETAIL_KEY);
            Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.referral.model.BonusDetail>");
            this.bonusDetailArray = (ArrayList) serializable2;
            Bundle bundle = savedInstanceState.getBundle(this.BUNDLE_KEY);
            if (bundle != null) {
                this.bundle = bundle;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements AbsListView.OnScrollListener {
        public AAnYcst() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
            if (XbU7b.this.cHqesYC().getIsLoading() || i11 + i10 < i12) {
                return;
            }
            XbU7b.this.y2LsG();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
        }
    }
}
