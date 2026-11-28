package net.one97.paytm.referral.activity;

import Mp.GU39Hcg;
import Mp.HicDZW;
import Mp.LNd998w;
import Mp.W7Cnq5;
import Yc.XbU7b;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.sprint.sdk.SprintConfig;
import fc6oya3h.RFQ3AA8;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.referral.activity.ReferralDashboardLandingActivity;
import net.one97.paytm.referral.model.RkdvoZ;
import net.one97.paytm.referral.model.XR9Xco;
import net.one97.paytm.referral.utility.Lx1jI;
import net.one97.paytm.referral.viewmodel.ReferralDashboardViewModel;
import net.one97.paytm.utils.XaeRKn;
import net.one97.paytm.v2.utils.StatusBarBaseActivity;
import net.one97.paytm.vipcashback.helper.N1vNRFSd;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;
import p571sm.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J7\u0010\u000f\u001a\u00020\u00052\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0005¢\u0006\u0004\b%\u0010\u0004J%\u0010*\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\n¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0005¢\u0006\u0004\b,\u0010\u0004J\u001d\u0010/\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\n¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\n¢\u0006\u0004\b3\u00102J\r\u00104\u001a\u00020\n¢\u0006\u0004\b4\u00102J\r\u00105\u001a\u00020\n¢\u0006\u0004\b5\u00102J\r\u00106\u001a\u00020\n¢\u0006\u0004\b6\u00102J\r\u00107\u001a\u00020\n¢\u0006\u0004\b7\u00102J\u0017\u0010:\u001a\u00020\u00052\u0006\u00109\u001a\u000208H\u0014¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u001eH\u0014¢\u0006\u0004\b=\u0010!J\u0017\u0010>\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b>\u0010!J\r\u0010?\u001a\u00020\u0005¢\u0006\u0004\b?\u0010\u0004J^\u0010E\u001a\u00020\u00052\b\u0010@\u001a\u0004\u0018\u0001082\b\u0010A\u001a\u0004\u0018\u00010\n2\b\u0010B\u001a\u0004\u0018\u00010\n2\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b2\b\u0010C\u001a\u0004\u0018\u00010\n2\b\u0010D\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\bE\u0010FR\"\u0010N\u001a\u00020G8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010T\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010\u001dR2\u0010\\\u001a\u0012\u0012\u0004\u0012\u00020U0\tj\b\u0012\u0004\u0012\u00020U`\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0016\u0010_\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010c\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010g\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010k\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010o\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010s\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR,\u0010w\u001a\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010v¨\u0006x"}, d2 = {"Lnet/one97/paytm/referral/activity/ReferralDashboardLandingActivity;", "Lnet/one97/paytm/v2/utils/StatusBarBaseActivity;", "Lnet/one97/paytm/referral/utility/AAnYcst;", "<init>", "()V", "", "tsE7SX", "wF4dOnYr", "c7YX1WU9", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "labels", "action", "category", "rVVCuD", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "j22Ow9vN", "fuOP47Cb", "text", "Landroid/text/Spanned;", "rNBr2J6", "(Ljava/lang/String;)Landroid/text/Spanned;", "eventLabels", "vzUOf", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "", "colorCode", "pLwVUFgf", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "vuQglJb", "position", "", "isWhatsAppAction", "eventLabel5", "e6J7pX", "(IZLjava/lang/String;)V", "qLTwSRg", "count", "referralStatus", "jLPNJQ", "(Ljava/lang/String;Ljava/lang/String;)V", "rIHX3", "()Ljava/lang/String;", "jjhZYMmG", "gWHlGdCk", "qfNLGfG", "utI2b6", "iKLSkMU1", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "outState", "onSaveInstanceState", "onRestoreInstanceState", "fUgw8K", "context", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "screenName", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "mnnFu", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/referral/viewmodel/ReferralDashboardViewModel;", "zYD7SXW6", "Lnet/one97/paytm/referral/viewmodel/ReferralDashboardViewModel;", "dUMDR3", "()Lnet/one97/paytm/referral/viewmodel/ReferralDashboardViewModel;", "pJRO5", "(Lnet/one97/paytm/referral/viewmodel/ReferralDashboardViewModel;)V", "referralDashboardViewModel", "xINpNt2d", "I", "getSelectedTabPosition", "()I", "t6vEnjR", "selectedTabPosition", "Lnet/one97/paytm/referral/model/W7Cnq5;", "fdmP9GD", "Ljava/util/ArrayList;", "xDFeab8G", "()Ljava/util/ArrayList;", "setContactList", "(Ljava/util/ArrayList;)V", "contactList", "vskcqLTQ", "Ljava/lang/String;", "TAB_POS", "Lcom/google/android/material/tabs/TabLayout;", "pz7TsV", "Lcom/google/android/material/tabs/TabLayout;", "rhTabLayout", "Landroidx/viewpager2/widget/ViewPager2;", "dNE3s", "Landroidx/viewpager2/widget/ViewPager2;", "rhViewPager", "Landroidx/constraintlayout/widget/ConstraintLayout;", "i2VlO", "Landroidx/constraintlayout/widget/ConstraintLayout;", "noReferralContainer", "Landroidx/cardview/widget/CardView;", "zigsCJW", "Landroidx/cardview/widget/CardView;", "noReferralReferNowCard", "Landroidx/appcompat/widget/AppCompatTextView;", "ca3iT", "Landroidx/appcompat/widget/AppCompatTextView;", "activeBarText", "Lkotlin/Function3;", "bBHqyf", "Lkotlin/jvm/functions/Function3;", "clickEventMainContact", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReferralDashboardLandingActivity extends StatusBarBaseActivity implements net.one97.paytm.referral.utility.AAnYcst {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public AppCompatTextView activeBarText;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ViewPager2 rhViewPager;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ConstraintLayout noReferralContainer;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TabLayout rhTabLayout;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int selectedTabPosition;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ReferralDashboardViewModel referralDashboardViewModel;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public CardView noReferralReferNowCard;
    public final /* synthetic */ net.one97.paytm.referral.utility.MY3jR gmzPK = new net.one97.paytm.referral.utility.MY3jR(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()));

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ArrayList contactList = new ArrayList();

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String TAB_POS = "tab_pos";

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Function3 clickEventMainContact = new Function3() { // from class: rm.MY3jR
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ReferralDashboardLandingActivity.nhkrxQ(this.njNibPNp, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (String) obj3);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements TabLayout.LNd998w {
        public MY3jR() {
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabReselected(TabLayout.W7Cnq5 tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabSelected(TabLayout.W7Cnq5 tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            ReferralDashboardLandingActivity.this.t6vEnjR(tab.dUI84());
            ReferralDashboardLandingActivity.this.qLTwSRg();
            ReferralDashboardLandingActivity.this.fUgw8K();
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabUnselected(TabLayout.W7Cnq5 tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
        }
    }

    public static final void b1ifR025(ReferralDashboardLandingActivity referralDashboardLandingActivity, View view) {
        N1vNRFSd.eLbhX59K().checkDeepLinking(referralDashboardLandingActivity, Tp.N1vNRFSd.eszJ2B0a.ceTXybVl());
    }

    public static final void jac3rpKK(ConstraintLayout constraintLayout, View view) {
        constraintLayout.setVisibility(8);
    }

    public static /* synthetic */ void lMYBjm1Z(ReferralDashboardLandingActivity referralDashboardLandingActivity, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        referralDashboardLandingActivity.pLwVUFgf(i10);
    }

    public static final Unit nhkrxQ(ReferralDashboardLandingActivity referralDashboardLandingActivity, int i10, int i11, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (i11 == 10002) {
            referralDashboardLandingActivity.e6J7pX(i10, false, "NO_REFERRALS");
        } else if (i11 == 10003) {
            referralDashboardLandingActivity.e6J7pX(i10, true, "NO_REFERRALS");
        }
        return Unit.INSTANCE;
    }

    public static final void qOG2riO(ReferralDashboardLandingActivity referralDashboardLandingActivity, View view) {
        referralDashboardLandingActivity.finish();
    }

    public static final void rpQQ1bZ(ReferralDashboardLandingActivity referralDashboardLandingActivity, TabLayout.W7Cnq5 tab, int i10) {
        String str;
        String display_name;
        String display_name2;
        ArrayList<XR9Xco> referral_status_types;
        Intrinsics.checkNotNullParameter(tab, "tab");
        RkdvoZ rkdvoZEwis9 = referralDashboardLandingActivity.dUMDR3().ewis9();
        XR9Xco xR9Xco = (rkdvoZEwis9 == null || (referral_status_types = rkdvoZEwis9.getReferral_status_types()) == null) ? null : referral_status_types.get(i10);
        String str2 = "";
        if (Intrinsics.areEqual(xR9Xco != null ? xR9Xco.getApiResultCount() : null, "0")) {
            str = "";
        } else {
            str = " (" + (xR9Xco != null ? xR9Xco.getApiResultCount() : null) + ")";
        }
        if (i10 == referralDashboardLandingActivity.selectedTabPosition) {
            if (xR9Xco != null && (display_name2 = xR9Xco.getDisplay_name()) != null) {
                str2 = display_name2;
            }
            tab.jAM6dcNA(referralDashboardLandingActivity.rNBr2J6(str2 + str));
            return;
        }
        if (xR9Xco != null && (display_name = xR9Xco.getDisplay_name()) != null) {
            str2 = display_name;
        }
        tab.jAM6dcNA(str2 + str);
    }

    public static final void tEbMphw(Ref.IntRef intRef, TextView textView, ImageView imageView, ImageView imageView2, TextView textView2, ReferralDashboardLandingActivity referralDashboardLandingActivity, ImageView imageView3, ImageView imageView4, TextView textView3, TextView textView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, TextView textView5, TextView textView6, ImageView imageView8, ImageView imageView9, TextView textView7, ConstraintLayout constraintLayout, View view) {
        int i10 = intRef.element;
        if (i10 == 1) {
            textView.setText("2/5");
            imageView.setVisibility(4);
            imageView2.setVisibility(0);
            textView2.setText(Html.fromHtml(referralDashboardLandingActivity.getString(HicDZW.referral_dashboard_coach_marks_text2), 63));
            imageView3.setVisibility(4);
            imageView4.setVisibility(0);
            textView3.setVisibility(4);
            textView2.setVisibility(0);
            intRef.element = 2;
            return;
        }
        if (i10 == 2) {
            textView.setText("3/5");
            imageView4.setVisibility(4);
            textView2.setVisibility(4);
            textView4.setText(Html.fromHtml(referralDashboardLandingActivity.getString(HicDZW.referral_dashboard_coach_marks_text3), 63));
            imageView5.setVisibility(0);
            textView4.setVisibility(0);
            imageView2.setVisibility(4);
            imageView6.setVisibility(0);
            imageView7.setVisibility(0);
            textView5.setText(referralDashboardLandingActivity.getString(HicDZW.dashboard_coach_marks_done));
            intRef.element = 3;
            return;
        }
        if (i10 == 3) {
            textView.setText("4/5");
            imageView5.setVisibility(4);
            textView4.setVisibility(4);
            textView6.setText(Html.fromHtml(referralDashboardLandingActivity.getString(HicDZW.referral_dashboard_coach_marks_text4), 63));
            imageView8.setVisibility(0);
            textView6.setVisibility(0);
            imageView6.setVisibility(4);
            imageView9.setVisibility(0);
            imageView7.setVisibility(0);
            textView5.setText(referralDashboardLandingActivity.getString(HicDZW.dashboard_coach_marks_done));
            intRef.element = 4;
            return;
        }
        if (i10 != 4) {
            if (i10 != 5) {
                return;
            }
            constraintLayout.setVisibility(8);
            return;
        }
        textView.setText("5/5");
        textView6.setVisibility(4);
        imageView9.setVisibility(4);
        imageView8.setVisibility(4);
        imageView7.setVisibility(8);
        textView5.setText(referralDashboardLandingActivity.getString(HicDZW.dashboard_coach_marks_finish));
        intRef.element = 5;
        textView7.setText(Html.fromHtml(referralDashboardLandingActivity.getString(HicDZW.referral_dashboard_coach_marks_text5), 63));
        textView7.setVisibility(0);
    }

    public static final void v5dmPkk(ReferralDashboardLandingActivity referralDashboardLandingActivity, View view) {
        Lx1jI.eszJ2B0a.uYRSwDm(referralDashboardLandingActivity.getIntent().getStringExtra("share_message"), referralDashboardLandingActivity);
    }

    @Override // net.one97.paytm.v2.utils.StatusBarBaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        ContextWrapper baseContext = N1vNRFSd.eLbhX59K().getBaseContext(newBase);
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        super.attachBaseContext(baseContext);
    }

    public final void c7YX1WU9() {
        View viewFindViewById = findViewById(W7Cnq5.layout_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        final ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(W7Cnq5.cardView_referral_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        CardView cardView = (CardView) viewFindViewById2;
        View viewFindViewById3 = findViewById(W7Cnq5.page_count_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        final TextView textView = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(W7Cnq5.page1_image_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        final ImageView imageView = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(W7Cnq5.page2_image_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        final ImageView imageView2 = (ImageView) viewFindViewById5;
        View viewFindViewById6 = findViewById(W7Cnq5.page3_image_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        final ImageView imageView3 = (ImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(W7Cnq5.page4_image_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        final ImageView imageView4 = (ImageView) viewFindViewById7;
        View viewFindViewById8 = findViewById(W7Cnq5.arrow_page1_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        final ImageView imageView5 = (ImageView) viewFindViewById8;
        View viewFindViewById9 = findViewById(W7Cnq5.arrow_page2_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        final ImageView imageView6 = (ImageView) viewFindViewById9;
        View viewFindViewById10 = findViewById(W7Cnq5.arrow_page3_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        final ImageView imageView7 = (ImageView) viewFindViewById10;
        View viewFindViewById11 = findViewById(W7Cnq5.arrow_page4_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        final ImageView imageView8 = (ImageView) viewFindViewById11;
        View viewFindViewById12 = findViewById(W7Cnq5.text1_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        final TextView textView2 = (TextView) viewFindViewById12;
        View viewFindViewById13 = findViewById(W7Cnq5.text2_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        final TextView textView3 = (TextView) viewFindViewById13;
        View viewFindViewById14 = findViewById(W7Cnq5.text3_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        final TextView textView4 = (TextView) viewFindViewById14;
        View viewFindViewById15 = findViewById(W7Cnq5.text4_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        final TextView textView5 = (TextView) viewFindViewById15;
        final TextView textView6 = (TextView) findViewById(W7Cnq5.text5_coach_marks);
        View viewFindViewById16 = findViewById(W7Cnq5.textView_referral_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        final TextView textView7 = (TextView) viewFindViewById16;
        View viewFindViewById17 = findViewById(W7Cnq5.button_arrow_coach_marks);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        final ImageView imageView9 = (ImageView) viewFindViewById17;
        View viewFindViewById18 = findViewById(W7Cnq5.skipButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        p587t7.MY3jR mY3jR = p587t7.MY3jR.eszJ2B0a;
        mY3jR.eLbhX59K("cm1.png", imageView, null);
        mY3jR.eLbhX59K("cm2.png", imageView2, null);
        mY3jR.eLbhX59K("cm3.png", imageView3, null);
        mY3jR.eLbhX59K("cm4.png", imageView4, null);
        mY3jR.eLbhX59K("cmarrow.png", imageView5, null);
        mY3jR.eLbhX59K("cmarrow.png", imageView6, null);
        mY3jR.eLbhX59K("cmarrow.png", imageView7, null);
        mY3jR.eLbhX59K("cmarrow.png", imageView8, null);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        constraintLayout.setVisibility(0);
        textView.setText("1/5");
        textView2.setText("Find all your “Referrals” here");
        textView2.setText(Html.fromHtml(getString(HicDZW.referral_dashboard_coach_marks_text1), 63));
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: rm.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReferralDashboardLandingActivity.unpHX(view);
            }
        });
        ((AppCompatTextView) viewFindViewById18).setOnClickListener(new View.OnClickListener() { // from class: rm.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReferralDashboardLandingActivity.jac3rpKK(constraintLayout, view);
            }
        });
        cardView.setOnClickListener(new View.OnClickListener() { // from class: rm.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReferralDashboardLandingActivity.tEbMphw(intRef, textView, imageView, imageView2, textView3, this, imageView5, imageView6, textView2, textView4, imageView7, imageView3, imageView9, textView7, textView5, imageView8, imageView4, textView6, constraintLayout, view);
            }
        });
    }

    public final ReferralDashboardViewModel dUMDR3() {
        ReferralDashboardViewModel referralDashboardViewModel = this.referralDashboardViewModel;
        if (referralDashboardViewModel != null) {
            return referralDashboardViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("referralDashboardViewModel");
        return null;
    }

    public final void e6J7pX(int position, boolean isWhatsAppAction, String eventLabel5) {
        Intrinsics.checkNotNullParameter(eventLabel5, "eventLabel5");
        ReferralDashboardViewModel referralDashboardViewModelDUMDR3 = dUMDR3();
        String strJAM6dcNA = ((net.one97.paytm.referral.model.W7Cnq5) this.contactList.get(position)).jAM6dcNA();
        Intrinsics.checkNotNullExpressionValue(strJAM6dcNA, "getNumber(...)");
        String strF65E22u = referralDashboardViewModelDUMDR3.f65E22u(strJAM6dcNA);
        if (isWhatsAppAction) {
            Lx1jI.eszJ2B0a.oZ7qYn(getIntent().getStringExtra("share_message"), null, strF65E22u, this, false);
        } else {
            Lx1jI.eszJ2B0a.bsO5Vo(getIntent().getStringExtra("share_message"), null, strF65E22u, this);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("NO_REFERRALS");
        rVVCuD(arrayList, "dashboard_share", "dashboard share");
    }

    public final void fUgw8K() {
        String status;
        ArrayList<XR9Xco> referral_status_types;
        XR9Xco xR9Xco;
        ArrayList<XR9Xco> referral_status_types2;
        XR9Xco xR9Xco2;
        ArrayList<XR9Xco> referral_status_types3;
        XR9Xco xR9Xco3;
        ArrayList<XR9Xco> referral_status_types4;
        XR9Xco xR9Xco4;
        RkdvoZ rkdvoZEwis9 = dUMDR3().ewis9();
        AppCompatTextView appCompatTextView = null;
        if (Intrinsics.areEqual((rkdvoZEwis9 == null || (referral_status_types4 = rkdvoZEwis9.getReferral_status_types()) == null || (xR9Xco4 = referral_status_types4.get(this.selectedTabPosition)) == null) ? null : xR9Xco4.getApiResultCount(), "0")) {
            return;
        }
        RkdvoZ rkdvoZEwis10 = dUMDR3().ewis9();
        if (rkdvoZEwis10 == null || (referral_status_types3 = rkdvoZEwis10.getReferral_status_types()) == null || (xR9Xco3 = referral_status_types3.get(this.selectedTabPosition)) == null || (status = xR9Xco3.getStatus()) == null) {
            status = "";
        }
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstOsx7Pl0E = mY3jR.osx7Pl0E(applicationContext, CJRCommonNetworkCall.VerticalId.CASHBACK);
        int iJAM6dcNA = C6.AAnYcst.jAM6dcNA(aAnYcstOsx7Pl0E, "coach_marks_count", 0, false, 4, null);
        if (Intrinsics.areEqual(status, "ACTIVE") && iJAM6dcNA < 1) {
            RkdvoZ rkdvoZEwis11 = dUMDR3().ewis9();
            if (!Intrinsics.areEqual((rkdvoZEwis11 == null || (referral_status_types2 = rkdvoZEwis11.getReferral_status_types()) == null || (xR9Xco2 = referral_status_types2.get(this.selectedTabPosition)) == null) ? null : xR9Xco2.getApiResultCount(), "0")) {
                c7YX1WU9();
                aAnYcstOsx7Pl0E.eTQUrp("coach_marks_count", iJAM6dcNA + 1, false);
                return;
            }
        }
        if (Intrinsics.areEqual(status, "FAILURE")) {
            RkdvoZ rkdvoZEwis12 = dUMDR3().ewis9();
            if (!Intrinsics.areEqual((rkdvoZEwis12 == null || (referral_status_types = rkdvoZEwis12.getReferral_status_types()) == null || (xR9Xco = referral_status_types.get(this.selectedTabPosition)) == null) ? null : xR9Xco.getApiResultCount(), "0")) {
                String string = getString(HicDZW.referral_dashboard_failure_header);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                int iJAM6dcNA2 = C6.AAnYcst.jAM6dcNA(aAnYcstOsx7Pl0E, "dashboard_failure_msg_count", 0, false, 4, null);
                if (iJAM6dcNA2 >= 3) {
                    return;
                }
                aAnYcstOsx7Pl0E.eTQUrp("dashboard_failure_msg_count", iJAM6dcNA2 + 1, false);
                AppCompatTextView appCompatTextView2 = this.activeBarText;
                if (appCompatTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activeBarText");
                    appCompatTextView2 = null;
                }
                appCompatTextView2.setVisibility(0);
                pLwVUFgf(LNd998w.color_21C179);
                AppCompatTextView appCompatTextView3 = this.activeBarText;
                if (appCompatTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activeBarText");
                    appCompatTextView3 = null;
                }
                appCompatTextView3.setText(string);
                AppCompatTextView appCompatTextView4 = this.activeBarText;
                if (appCompatTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activeBarText");
                } else {
                    appCompatTextView = appCompatTextView4;
                }
                appCompatTextView.announceForAccessibility(string);
                new AAnYcst().start();
                return;
            }
        }
        AppCompatTextView appCompatTextView5 = this.activeBarText;
        if (appCompatTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activeBarText");
            appCompatTextView5 = null;
        }
        appCompatTextView5.setVisibility(8);
        lMYBjm1Z(this, 0, 1, null);
    }

    public final void fuOP47Cb() {
        ArrayList<XR9Xco> referral_status_types;
        ArrayList<XR9Xco> referral_status_types2;
        RkdvoZ rkdvoZEwis9 = dUMDR3().ewis9();
        if (rkdvoZEwis9 != null && (referral_status_types2 = rkdvoZEwis9.getReferral_status_types()) != null) {
            int i10 = 0;
            for (Object obj : referral_status_types2) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                this.selectedTabPosition = 0;
                i10 = i11;
            }
        }
        TabLayout tabLayout = this.rhTabLayout;
        ViewPager2 viewPager2 = null;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rhTabLayout");
            tabLayout = null;
        }
        ViewPager2 viewPager3 = this.rhViewPager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rhViewPager");
            viewPager3 = null;
        }
        new com.google.android.material.tabs.AAnYcst(tabLayout, viewPager3, new com.google.android.material.tabs.AAnYcst.InterfaceC0860AAnYcst() { // from class: rm.N1vNRFSd
            @Override // com.google.android.material.tabs.AAnYcst.InterfaceC0860AAnYcst
            public final void eszJ2B0a(TabLayout.W7Cnq5 w7Cnq5, int i12) {
                ReferralDashboardLandingActivity.rpQQ1bZ(this.eszJ2B0a, w7Cnq5, i12);
            }
        }).eszJ2B0a();
        TabLayout tabLayout2 = this.rhTabLayout;
        if (tabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rhTabLayout");
            tabLayout2 = null;
        }
        tabLayout2.oZ7qYn(new MY3jR());
        TabLayout tabLayout3 = this.rhTabLayout;
        if (tabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rhTabLayout");
            tabLayout3 = null;
        }
        TabLayout.W7Cnq5 w7Cnq5WtGiK9b = tabLayout3.wtGiK9b(this.selectedTabPosition);
        if (w7Cnq5WtGiK9b != null) {
            w7Cnq5WtGiK9b.q1ORKN();
        }
        ViewPager2 viewPager4 = this.rhViewPager;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rhViewPager");
        } else {
            viewPager2 = viewPager4;
        }
        RkdvoZ rkdvoZEwis10 = dUMDR3().ewis9();
        viewPager2.setOffscreenPageLimit((rkdvoZEwis10 == null || (referral_status_types = rkdvoZEwis10.getReferral_status_types()) == null) ? 1 : referral_status_types.size());
    }

    public final String gWHlGdCk() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("campaign_id_key")) == null) ? "" : string;
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NAVIGATION_BAR;
    }

    public final String iKLSkMU1() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("dashboard_contact_list")) == null) ? "" : string;
    }

    public final void j22Ow9vN() {
        ArrayList arrayList = (ArrayList) new Gson().fromJson(getIntent().getStringExtra("referrals_bonus_array"), new TypeToken<ArrayList<net.one97.paytm.referral.model.AAnYcst>>() { // from class: net.one97.paytm.referral.activity.ReferralDashboardLandingActivity$setupViewPagerAdapter$bonusArray$1
        }.getType());
        Bundle bundle = new Bundle();
        bundle.putString("utm_source", rIHX3());
        bundle.putString("group", qfNLGfG());
        bundle.putString("share_message", getIntent().getStringExtra("share_message"));
        bundle.putString(Item.KEY_TAG, utI2b6());
        bundle.putString("campaign_name_key", jjhZYMmG());
        bundle.putString("campaign_id_key", gWHlGdCk());
        bundle.putString("dashboard_contact_list", iKLSkMU1());
        RkdvoZ rkdvoZEwis9 = dUMDR3().ewis9();
        Intrinsics.checkNotNull(rkdvoZEwis9);
        Intrinsics.checkNotNull(arrayList);
        p571sm.XR9Xco xR9Xco = new p571sm.XR9Xco(this, rkdvoZEwis9, arrayList, bundle);
        ViewPager2 viewPager2 = this.rhViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rhViewPager");
            viewPager2 = null;
        }
        viewPager2.setAdapter(xR9Xco);
    }

    public final void jLPNJQ(String count, String referralStatus) {
        ArrayList<XR9Xco> referral_status_types;
        Intrinsics.checkNotNullParameter(count, "count");
        Intrinsics.checkNotNullParameter(referralStatus, "referralStatus");
        RkdvoZ rkdvoZEwis9 = dUMDR3().ewis9();
        if (rkdvoZEwis9 != null && (referral_status_types = rkdvoZEwis9.getReferral_status_types()) != null) {
            for (XR9Xco xR9Xco : referral_status_types) {
                if (Intrinsics.areEqual(referralStatus, xR9Xco.getDisplay_name()) && Intrinsics.areEqual("0", xR9Xco.getApiResultCount())) {
                    xR9Xco.setApiResultCount(count);
                }
            }
        }
        qLTwSRg();
    }

    public final String jjhZYMmG() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("campaign_name_key")) == null) ? "" : string;
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String eventCategory, String eventAction, ArrayList labels, String screenName, String verticalId) {
        this.gmzPK.mnnFu(context, eventCategory, eventAction, labels, screenName, verticalId);
    }

    @Override // net.one97.paytm.v2.utils.StatusBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Boolean boolE13FQ6 = p497q7.LNd998w.e13FQ6();
        Intrinsics.checkNotNullExpressionValue(boolE13FQ6, "isUltraModeEnabled(...)");
        Uc.AAnYcst.rjljd6i(this, boolE13FQ6.booleanValue());
        super.onCreate(savedInstanceState);
        kbvYIwF(LNd998w.color_referral_status_bar);
        setContentView(GU39Hcg.activity_your_referrals_landing);
        tsE7SX();
        wF4dOnYr();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        this.selectedTabPosition = savedInstanceState.getInt(this.TAB_POS);
        TabLayout tabLayout = this.rhTabLayout;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rhTabLayout");
            tabLayout = null;
        }
        TabLayout.W7Cnq5 w7Cnq5WtGiK9b = tabLayout.wtGiK9b(this.selectedTabPosition);
        if (w7Cnq5WtGiK9b != null) {
            w7Cnq5WtGiK9b.q1ORKN();
        }
        super.onRestoreInstanceState(savedInstanceState);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putInt(this.TAB_POS, this.selectedTabPosition);
        super.onSaveInstanceState(outState);
    }

    public final void pJRO5(ReferralDashboardViewModel referralDashboardViewModel) {
        Intrinsics.checkNotNullParameter(referralDashboardViewModel, "<set-?>");
        this.referralDashboardViewModel = referralDashboardViewModel;
    }

    public final void pLwVUFgf(int colorCode) {
        getWindow().setStatusBarColor(colorCode != 0 ? RFQ3AA8.eLbhX59K(this, colorCode) : XbU7b.eszJ2B0a.aXYSYCVY(this, Mp.RFQ3AA8.backgroundPrimaryWeak, ""));
    }

    public final void qLTwSRg() {
        ArrayList<XR9Xco> referral_status_types;
        RkdvoZ rkdvoZEwis9 = dUMDR3().ewis9();
        if (rkdvoZEwis9 == null || (referral_status_types = rkdvoZEwis9.getReferral_status_types()) == null) {
            return;
        }
        int i10 = 0;
        for (Object obj : referral_status_types) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            XR9Xco xR9Xco = (XR9Xco) obj;
            String str = Intrinsics.areEqual(xR9Xco.getApiResultCount(), "0") ? "" : " (" + xR9Xco.getApiResultCount() + ")";
            TabLayout tabLayout = null;
            if (i10 == this.selectedTabPosition) {
                TabLayout tabLayout2 = this.rhTabLayout;
                if (tabLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rhTabLayout");
                } else {
                    tabLayout = tabLayout2;
                }
                TabLayout.W7Cnq5 w7Cnq5WtGiK9b = tabLayout.wtGiK9b(i10);
                Intrinsics.checkNotNull(w7Cnq5WtGiK9b);
                String display_name = xR9Xco.getDisplay_name();
                w7Cnq5WtGiK9b.jAM6dcNA(rNBr2J6((display_name != null ? display_name : "") + str));
            } else {
                TabLayout tabLayout3 = this.rhTabLayout;
                if (tabLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rhTabLayout");
                } else {
                    tabLayout = tabLayout3;
                }
                TabLayout.W7Cnq5 w7Cnq5WtGiK9b2 = tabLayout.wtGiK9b(i10);
                Intrinsics.checkNotNull(w7Cnq5WtGiK9b2);
                String display_name2 = xR9Xco.getDisplay_name();
                w7Cnq5WtGiK9b2.jAM6dcNA((display_name2 != null ? display_name2 : "") + str);
            }
            i10 = i11;
        }
    }

    public final String qfNLGfG() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("group")) == null) ? "" : string;
    }

    public final String rIHX3() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("utm_source")) == null) ? "" : string;
    }

    public final Spanned rNBr2J6(String text) {
        Spanned spannedFromHtml = Html.fromHtml("<b>" + text + "</b>", 63);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        return spannedFromHtml;
    }

    public final void rVVCuD(ArrayList labels, String action, String category) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(jjhZYMmG());
        arrayList.add(gWHlGdCk());
        arrayList.add(rIHX3());
        arrayList.add(utI2b6());
        arrayList.addAll(labels);
        mnnFu(this, category, action, arrayList, "/referral_dashboard", "referral");
    }

    public final void t6vEnjR(int i10) {
        this.selectedTabPosition = i10;
    }

    public final void tsE7SX() {
        Serializable serializableExtra;
        pJRO5((ReferralDashboardViewModel) net.one97.paytm.referral.utility.RFQ3AA8.eLbhX59K(this, ReferralDashboardViewModel.class));
        Intent intent = getIntent();
        if (intent == null || (serializableExtra = intent.getSerializableExtra("referrals_info_data")) == null) {
            return;
        }
        dUMDR3().vZVj6pRS((RkdvoZ) serializableExtra);
    }

    public final String utI2b6() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString(Item.KEY_TAG)) == null) ? "" : string;
    }

    public final void vuQglJb() {
        ((TextView) findViewById(W7Cnq5.supportTextView)).setVisibility(0);
    }

    public final void vzUOf(String category, String action, ArrayList eventLabels) {
        Context applicationContext = getApplicationContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(jjhZYMmG());
        arrayList.add(gWHlGdCk());
        arrayList.add(rIHX3());
        arrayList.add(utI2b6());
        arrayList.addAll(eventLabels);
        mnnFu(applicationContext, category, action, arrayList, "/referral_dashboard", "referral");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0088  */
    /* JADX WARN: Code duplicated, block: B:19:0x008c  */
    /* JADX WARN: Code duplicated, block: B:22:0x009b  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:36:0x0109  */
    /* JADX WARN: Code duplicated, block: B:37:0x010d  */
    public final void wF4dOnYr() {
        TabLayout tabLayout;
        ViewPager2 viewPager2;
        ConstraintLayout constraintLayout;
        CardView cardView;
        CardView cardView2;
        CardView cardView3;
        this.rhTabLayout = (TabLayout) findViewById(W7Cnq5.rhTabLayout);
        this.rhViewPager = (ViewPager2) findViewById(W7Cnq5.rhViewPager);
        this.noReferralContainer = (ConstraintLayout) findViewById(W7Cnq5.noReferralContainer);
        this.noReferralReferNowCard = (CardView) findViewById(W7Cnq5.noReferralReferNowCard);
        this.activeBarText = (AppCompatTextView) findViewById(W7Cnq5.activeBarText);
        CardView cardView4 = null;
        lMYBjm1Z(this, 0, 1, null);
        this.contactList = dUMDR3().hob1ko(iKLSkMU1());
        if (dUMDR3().ewis9() == null) {
            tabLayout = this.rhTabLayout;
            if (tabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rhTabLayout");
                tabLayout = null;
            }
            tabLayout.setVisibility(8);
            viewPager2 = this.rhViewPager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rhViewPager");
                viewPager2 = null;
            }
            viewPager2.setVisibility(8);
            constraintLayout = this.noReferralContainer;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noReferralContainer");
                constraintLayout = null;
            }
            constraintLayout.setVisibility(0);
            cardView = this.noReferralReferNowCard;
            if (cardView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noReferralReferNowCard");
                cardView = null;
            }
            cardView.setVisibility(0);
            cardView2 = this.noReferralReferNowCard;
            if (cardView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noReferralReferNowCard");
                cardView2 = null;
            }
            cardView2.setOnClickListener(new View.OnClickListener() { // from class: rm.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReferralDashboardLandingActivity.v5dmPkk(this.njNibPNp, view);
                }
            });
            vzUOf("No referral screen", "screen_loaded", new ArrayList());
            if (!this.contactList.isEmpty()) {
                ViewGroup.LayoutParams layoutParams = ((AppCompatTextView) findViewById(W7Cnq5.noReferralCenterText)).getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ((ConstraintLayout.LayoutParams) layoutParams).egsKh = 0.2f;
                ((AppCompatTextView) findViewById(W7Cnq5.noReferralDescriptionText)).setVisibility(8);
                cardView3 = this.noReferralReferNowCard;
                if (cardView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noReferralReferNowCard");
                } else {
                    cardView4 = cardView3;
                }
                cardView4.setVisibility(8);
                ((AppCompatTextView) findViewById(W7Cnq5.irdeReferNowText)).setVisibility(8);
                ConstraintLayout constraintLayout2 = (ConstraintLayout) findViewById(W7Cnq5.landingDashboardReferRoot);
                constraintLayout2.setVisibility(0);
                RecyclerView recyclerView = (RecyclerView) constraintLayout2.findViewById(W7Cnq5.rvDReferRowList);
                recyclerView.setLayoutManager(new GridLayoutManager(this, 4));
                recyclerView.setAdapter(new Jg4Z0Io9(this.contactList, this.clickEventMainContact, dUMDR3()));
            }
        } else {
            RkdvoZ rkdvoZEwis9 = dUMDR3().ewis9();
            if (Intrinsics.areEqual(rkdvoZEwis9 != null ? rkdvoZEwis9.getActive_referrals_status() : null, "NO_REFERRALS")) {
                tabLayout = this.rhTabLayout;
                if (tabLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rhTabLayout");
                    tabLayout = null;
                }
                tabLayout.setVisibility(8);
                viewPager2 = this.rhViewPager;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rhViewPager");
                    viewPager2 = null;
                }
                viewPager2.setVisibility(8);
                constraintLayout = this.noReferralContainer;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noReferralContainer");
                    constraintLayout = null;
                }
                constraintLayout.setVisibility(0);
                cardView = this.noReferralReferNowCard;
                if (cardView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noReferralReferNowCard");
                    cardView = null;
                }
                cardView.setVisibility(0);
                cardView2 = this.noReferralReferNowCard;
                if (cardView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noReferralReferNowCard");
                    cardView2 = null;
                }
                cardView2.setOnClickListener(new View.OnClickListener() { // from class: rm.AAnYcst
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ReferralDashboardLandingActivity.v5dmPkk(this.njNibPNp, view);
                    }
                });
                vzUOf("No referral screen", "screen_loaded", new ArrayList());
                if (!this.contactList.isEmpty()) {
                    ViewGroup.LayoutParams layoutParams2 = ((AppCompatTextView) findViewById(W7Cnq5.noReferralCenterText)).getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ((ConstraintLayout.LayoutParams) layoutParams2).egsKh = 0.2f;
                    ((AppCompatTextView) findViewById(W7Cnq5.noReferralDescriptionText)).setVisibility(8);
                    cardView3 = this.noReferralReferNowCard;
                    if (cardView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("noReferralReferNowCard");
                    } else {
                        cardView4 = cardView3;
                    }
                    cardView4.setVisibility(8);
                    ((AppCompatTextView) findViewById(W7Cnq5.irdeReferNowText)).setVisibility(8);
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) findViewById(W7Cnq5.landingDashboardReferRoot);
                    constraintLayout3.setVisibility(0);
                    RecyclerView recyclerView2 = (RecyclerView) constraintLayout3.findViewById(W7Cnq5.rvDReferRowList);
                    recyclerView2.setLayoutManager(new GridLayoutManager(this, 4));
                    recyclerView2.setAdapter(new Jg4Z0Io9(this.contactList, this.clickEventMainContact, dUMDR3()));
                }
            } else {
                RkdvoZ rkdvoZEwis10 = dUMDR3().ewis9();
                if (Intrinsics.areEqual(rkdvoZEwis10 != null ? rkdvoZEwis10.getActive_referrals_status() : null, "")) {
                    tabLayout = this.rhTabLayout;
                    if (tabLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rhTabLayout");
                        tabLayout = null;
                    }
                    tabLayout.setVisibility(8);
                    viewPager2 = this.rhViewPager;
                    if (viewPager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rhViewPager");
                        viewPager2 = null;
                    }
                    viewPager2.setVisibility(8);
                    constraintLayout = this.noReferralContainer;
                    if (constraintLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("noReferralContainer");
                        constraintLayout = null;
                    }
                    constraintLayout.setVisibility(0);
                    cardView = this.noReferralReferNowCard;
                    if (cardView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("noReferralReferNowCard");
                        cardView = null;
                    }
                    cardView.setVisibility(0);
                    cardView2 = this.noReferralReferNowCard;
                    if (cardView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("noReferralReferNowCard");
                        cardView2 = null;
                    }
                    cardView2.setOnClickListener(new View.OnClickListener() { // from class: rm.AAnYcst
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ReferralDashboardLandingActivity.v5dmPkk(this.njNibPNp, view);
                        }
                    });
                    vzUOf("No referral screen", "screen_loaded", new ArrayList());
                    if (!this.contactList.isEmpty()) {
                        ViewGroup.LayoutParams layoutParams3 = ((AppCompatTextView) findViewById(W7Cnq5.noReferralCenterText)).getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        ((ConstraintLayout.LayoutParams) layoutParams3).egsKh = 0.2f;
                        ((AppCompatTextView) findViewById(W7Cnq5.noReferralDescriptionText)).setVisibility(8);
                        cardView3 = this.noReferralReferNowCard;
                        if (cardView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("noReferralReferNowCard");
                        } else {
                            cardView4 = cardView3;
                        }
                        cardView4.setVisibility(8);
                        ((AppCompatTextView) findViewById(W7Cnq5.irdeReferNowText)).setVisibility(8);
                        ConstraintLayout constraintLayout4 = (ConstraintLayout) findViewById(W7Cnq5.landingDashboardReferRoot);
                        constraintLayout4.setVisibility(0);
                        RecyclerView recyclerView3 = (RecyclerView) constraintLayout4.findViewById(W7Cnq5.rvDReferRowList);
                        recyclerView3.setLayoutManager(new GridLayoutManager(this, 4));
                        recyclerView3.setAdapter(new Jg4Z0Io9(this.contactList, this.clickEventMainContact, dUMDR3()));
                    }
                } else {
                    j22Ow9vN();
                    fuOP47Cb();
                }
            }
        }
        ((AppCompatImageButton) findViewById(W7Cnq5.rhBack)).setOnClickListener(new View.OnClickListener() { // from class: rm.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReferralDashboardLandingActivity.qOG2riO(this.njNibPNp, view);
            }
        });
        TextView textView = (TextView) findViewById(W7Cnq5.supportTextView);
        textView.getPaint().setUnderlineText(true);
        textView.setOnClickListener(new View.OnClickListener() { // from class: rm.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReferralDashboardLandingActivity.b1ifR025(this.njNibPNp, view);
            }
        });
    }

    /* JADX INFO: renamed from: xDFeab8G, reason: from getter */
    public final ArrayList getContactList() {
        return this.contactList;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends CountDownTimer {
        public AAnYcst() {
            super(SprintConfig.DEFAULT_CACHE_TIMEOUT, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            AppCompatTextView appCompatTextView = ReferralDashboardLandingActivity.this.activeBarText;
            if (appCompatTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activeBarText");
                appCompatTextView = null;
            }
            appCompatTextView.setVisibility(8);
            ReferralDashboardLandingActivity.lMYBjm1Z(ReferralDashboardLandingActivity.this, 0, 1, null);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
        }
    }

    public static final void unpHX(View view) {
    }
}
