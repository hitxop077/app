package com.paytmbank.walletnew.passbook.spendanalytics.activities;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.C0PPI;
import com.paytmbank.walletnew.C2546n8;
import com.paytmbank.walletnew.GJMKnq;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.LiQxZ8;
import com.paytmbank.walletnew.QwG7ExJ;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.Response;
import com.paytmbank.walletnew.SUkpKn2;
import com.paytmbank.walletnew.SpendAnalyticsResponse;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.VaWqGHV;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.passbook.customview.CustomToolTip;
import com.paytmbank.walletnew.passbook.spendanalytics.activities.SpendAnalyticsMainActivity;
import com.paytmbank.walletnew.passbook.spendanalytics.piechart.CircularGraphView;
import com.paytmbank.walletnew.utilitycommon.ShimmerFrameLayout;
import com.paytmbank.walletnew.utilitycommon.XbU7b;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J'\u0010\u0010\u001a\u00020\u00052\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0013\u001a\u00020\u00052\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u001f\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u001f\u0010\u001e\u001a\u00020\u00052\u000e\u0010\u001d\u001a\n\u0018\u00010\u001bj\u0004\u0018\u0001`\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u0019\u0010#\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u001f\u0010&\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b&\u0010\u0019J\u000f\u0010'\u001a\u00020\u0005H\u0014¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0014¢\u0006\u0004\b(\u0010\u0004J)\u0010-\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u00142\b\u0010,\u001a\u0004\u0018\u00010+H\u0014¢\u0006\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R*\u00105\u001a\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R&\u00107\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00106R&\u00108\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00106R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010;R\u0016\u0010@\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010;R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010IR\u0016\u0010K\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010IR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010NR\u0016\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010RR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010X\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010YR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u0016\u0010b\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010RR\u0016\u0010c\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010YR\u0016\u0010d\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010YR\u0016\u0010e\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010CR\u0016\u0010f\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010YR\u0016\u0010g\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010YR\u0016\u0010h\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010YR\u0016\u0010j\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\"\u0010l\u001a\u00020W8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bl\u0010Y\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010q\u001a\u00020W8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bq\u0010Y\u001a\u0004\br\u0010n\"\u0004\bs\u0010pR\"\u0010u\u001a\u00020t8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\"\u0010{\u001a\u00020t8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b{\u0010v\u001a\u0004\b|\u0010x\"\u0004\b}\u0010zR#\u0010~\u001a\u00020t8\u0006@\u0006X\u0086.¢\u0006\u0013\n\u0004\b~\u0010v\u001a\u0004\b\u007f\u0010x\"\u0005\b\u0080\u0001\u0010zR*\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R&\u0010\u0088\u0001\u001a\u00020W8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010Y\u001a\u0005\b\u0089\u0001\u0010n\"\u0005\b\u008a\u0001\u0010pR&\u0010\u008b\u0001\u001a\u00020W8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010Y\u001a\u0005\b\u008c\u0001\u0010n\"\u0005\b\u008d\u0001\u0010pR&\u0010\u008e\u0001\u001a\u00020W8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u008e\u0001\u0010Y\u001a\u0005\b\u008f\u0001\u0010n\"\u0005\b\u0090\u0001\u0010pR&\u0010\u0091\u0001\u001a\u00020W8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010Y\u001a\u0005\b\u0092\u0001\u0010n\"\u0005\b\u0093\u0001\u0010pR*\u0010\u0094\u0001\u001a\u00030\u0081\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0083\u0001\u001a\u0006\b\u0095\u0001\u0010\u0085\u0001\"\u0006\b\u0096\u0001\u0010\u0087\u0001R&\u0010\u0097\u0001\u001a\u00020W8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010Y\u001a\u0005\b\u0098\u0001\u0010n\"\u0005\b\u0099\u0001\u0010pR*\u0010\u009a\u0001\u001a\u00030\u0081\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u0083\u0001\u001a\u0006\b\u009b\u0001\u0010\u0085\u0001\"\u0006\b\u009c\u0001\u0010\u0087\u0001R&\u0010\u009d\u0001\u001a\u00020W8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010Y\u001a\u0005\b\u009e\u0001\u0010n\"\u0005\b\u009f\u0001\u0010pR\u001a\u0010¡\u0001\u001a\u00030 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001a\u0010£\u0001\u001a\u00030 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¢\u0001R\u001a\u0010¤\u0001\u001a\u00030 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¢\u0001¨\u0006¥\u0001"}, d2 = {"Lcom/paytmbank/walletnew/passbook/spendanalytics/activities/SpendAnalyticsMainActivity;", "Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "Lcom/paytmbank/walletnew/QwG7ExJ$MY3jR;", "<init>", "()V", "", "initViews", "cancelPreviousRequest", "handleArrowVisibility", "fetchMoneyReceived", "fetchFavStores", "fetchSpendsByCategory", "Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/LQxb1W8;", "Lkotlin/collections/ArrayList;", "spendsByCategoryList", "updateSpendsByCategory", "(Ljava/util/ArrayList;)V", "favStoresList", "updateFavStores", "", "position", "", "chartType", "showChartPopup", "(ILjava/lang/String;)V", "hitSpendAnalyticsAPI", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", "it", "saErrorHandling", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "handleVisibilityOfAlert", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onChartItemClicked", "onStop", "onResume", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/paytmbank/walletnew/n8;", "spendAnalyticsViewModel", "Lcom/paytmbank/walletnew/n8;", "Lcom/paytmbank/walletnew/VaWqGHV;", "spendAnalyticsMainActivityPresenter", "Lcom/paytmbank/walletnew/VaWqGHV;", "displayMonthsList", "Ljava/util/ArrayList;", "moneySpentList", "moneyReceivedList", "Landroid/widget/ImageView;", "saIvBack", "Landroid/widget/ImageView;", "Landroidx/viewpager/widget/ViewPager;", "viewPagerSpendAnalytics", "Landroidx/viewpager/widget/ViewPager;", "ivLeftArrow", "ivRightArrow", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clSaAlert", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/paytmbank/walletnew/passbook/customview/CustomToolTip;", "customToolTipLayout", "Lcom/paytmbank/walletnew/passbook/customview/CustomToolTip;", "Landroidx/recyclerview/widget/RecyclerView;", "rvMoneySpent", "Landroidx/recyclerview/widget/RecyclerView;", "rvMoneyReceived", "rvSpendsByCategory", "Lcom/paytmbank/walletnew/passbook/spendanalytics/piechart/CircularGraphView;", "moneySpentChart", "Lcom/paytmbank/walletnew/passbook/spendanalytics/piechart/CircularGraphView;", "moneyReceivedChart", "Lcom/paytmbank/walletnew/utilitycommon/ShimmerFrameLayout;", "shimmerMoneySpent", "Lcom/paytmbank/walletnew/utilitycommon/ShimmerFrameLayout;", "shimmerMoneyReceived", "Landroidx/core/widget/NestedScrollView;", "nsvContent", "Landroidx/core/widget/NestedScrollView;", "Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;", "tvMoneyReceived", "Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;", "tvAmtReceived", "Landroid/view/View;", "layoutFavStores", "Landroid/view/View;", "getLayoutFavStores", "()Landroid/view/View;", "setLayoutFavStores", "(Landroid/view/View;)V", "shimmerFavStores", "tvMoneySpent", "tvAmtSpent", "clRootMoneySpent", "saTvSubheading", "errorTitle", "errorMessage", "Landroid/widget/TextView;", "tvRetry", "Landroid/widget/TextView;", "tvSpendsByCategory", "getTvSpendsByCategory", "()Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;", "setTvSpendsByCategory", "(Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;)V", "tvFavStores", "getTvFavStores", "setTvFavStores", "Landroidx/cardview/widget/CardView;", "favStoreCv1", "Landroidx/cardview/widget/CardView;", "getFavStoreCv1", "()Landroidx/cardview/widget/CardView;", "setFavStoreCv1", "(Landroidx/cardview/widget/CardView;)V", "favStoreCv2", "getFavStoreCv2", "setFavStoreCv2", "favStoreCv3", "getFavStoreCv3", "setFavStoreCv3", "Landroidx/appcompat/widget/AppCompatImageView;", "favStoreivStoreIcon1", "Landroidx/appcompat/widget/AppCompatImageView;", "getFavStoreivStoreIcon1", "()Landroidx/appcompat/widget/AppCompatImageView;", "setFavStoreivStoreIcon1", "(Landroidx/appcompat/widget/AppCompatImageView;)V", "favStoretvSpentAmount1", "getFavStoretvSpentAmount1", "setFavStoretvSpentAmount1", "favStoretvStoreName1", "getFavStoretvStoreName1", "setFavStoretvStoreName1", "favStoretvSpentAmount2", "getFavStoretvSpentAmount2", "setFavStoretvSpentAmount2", "favStoretvStoreName2", "getFavStoretvStoreName2", "setFavStoretvStoreName2", "favStoreivStoreIcon2", "getFavStoreivStoreIcon2", "setFavStoreivStoreIcon2", "favStoretvSpentAmount3", "getFavStoretvSpentAmount3", "setFavStoretvSpentAmount3", "favStoreivStoreIcon3", "getFavStoreivStoreIcon3", "setFavStoreivStoreIcon3", "favStoretvStoreName3", "getFavStoretvStoreName3", "setFavStoretvStoreName3", "", "isSessionTimedOutHandled", "Z", "isOnStoppedCalled", "isOnActivityResultCalled", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpendAnalyticsMainActivity extends BaseActivity implements QwG7ExJ.MY3jR {
    private ConstraintLayout clRootMoneySpent;
    private ConstraintLayout clSaAlert;
    private CustomToolTip customToolTipLayout;
    private ArrayList<String> displayMonthsList;
    private WalletRoboTextView errorMessage;
    private WalletRoboTextView errorTitle;
    public CardView favStoreCv1;
    public CardView favStoreCv2;
    public CardView favStoreCv3;
    public AppCompatImageView favStoreivStoreIcon1;
    public AppCompatImageView favStoreivStoreIcon2;
    public AppCompatImageView favStoreivStoreIcon3;
    public WalletRoboTextView favStoretvSpentAmount1;
    public WalletRoboTextView favStoretvSpentAmount2;
    public WalletRoboTextView favStoretvSpentAmount3;
    public WalletRoboTextView favStoretvStoreName1;
    public WalletRoboTextView favStoretvStoreName2;
    public WalletRoboTextView favStoretvStoreName3;
    private boolean isOnActivityResultCalled;
    private boolean isOnStoppedCalled;
    private boolean isSessionTimedOutHandled;
    private ImageView ivLeftArrow;
    private ImageView ivRightArrow;
    public View layoutFavStores;
    private CircularGraphView moneyReceivedChart;
    private ArrayList<Response> moneyReceivedList;
    private CircularGraphView moneySpentChart;
    private ArrayList<Response> moneySpentList;
    private NestedScrollView nsvContent;
    private RecyclerView rvMoneyReceived;
    private RecyclerView rvMoneySpent;
    private RecyclerView rvSpendsByCategory;
    private ImageView saIvBack;
    private WalletRoboTextView saTvSubheading;
    private ShimmerFrameLayout shimmerFavStores;
    private ShimmerFrameLayout shimmerMoneyReceived;
    private ShimmerFrameLayout shimmerMoneySpent;
    private VaWqGHV spendAnalyticsMainActivityPresenter;
    private C2546n8 spendAnalyticsViewModel;
    private WalletRoboTextView tvAmtReceived;
    private WalletRoboTextView tvAmtSpent;
    public WalletRoboTextView tvFavStores;
    private WalletRoboTextView tvMoneyReceived;
    private WalletRoboTextView tvMoneySpent;
    private TextView tvRetry;
    public WalletRoboTextView tvSpendsByCategory;
    private ViewPager viewPagerSpendAnalytics;

    private final void cancelPreviousRequest() {
        C2546n8 c2546n8 = this.spendAnalyticsViewModel;
        if (c2546n8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsViewModel");
            c2546n8 = null;
        }
        c2546n8.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    private final void fetchFavStores() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CollectionsKt.arrayListOf(getLayoutFavStores());
        VaWqGHV vaWqGHV = this.spendAnalyticsMainActivityPresenter;
        ViewPager viewPager = null;
        if (vaWqGHV == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsMainActivityPresenter");
            vaWqGHV = null;
        }
        ArrayList arrayList = (ArrayList) objectRef.element;
        ShimmerFrameLayout shimmerFrameLayout = this.shimmerFavStores;
        if (shimmerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shimmerFavStores");
            shimmerFrameLayout = null;
        }
        vaWqGHV.zPJpxWz(true, arrayList, shimmerFrameLayout);
        updateFavStores(new ArrayList<>());
        final ArrayList<String> arrayList2 = this.displayMonthsList;
        if (arrayList2 != null) {
            String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
            if ((bankSSOToken != null ? XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null) == null) {
                return;
            }
            C2546n8 c2546n8 = this.spendAnalyticsViewModel;
            if (c2546n8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsViewModel");
                c2546n8 = null;
            }
            ViewPager viewPager2 = this.viewPagerSpendAnalytics;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
            } else {
                viewPager = viewPager2;
            }
            String str = arrayList2.get(viewPager.getCurrentItem());
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            Pair pairQ621agW = c2546n8.q621agW(this, "fav_stores_request", str);
            ((AfGFIA) pairQ621agW.getFirst()).observe(this, new RNKsLmd() { // from class: f9.MY3jR
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    SpendAnalyticsMainActivity.fetchFavStores$lambda$14$lambda$12(arrayList2, this, objectRef, (SpendAnalyticsResponse) obj);
                }
            });
            ((AfGFIA) pairQ621agW.getSecond()).observe(this, new RNKsLmd() { // from class: f9.HicDZW
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    this.njNibPNp.saErrorHandling((PBNetworkCustomError) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void fetchFavStores$lambda$14$lambda$12(ArrayList arrayList, SpendAnalyticsMainActivity spendAnalyticsMainActivity, Ref.ObjectRef objectRef, SpendAnalyticsResponse spendAnalyticsResponse) {
        String selectedMonth;
        ArrayList spendAnalyticsResponse2;
        List listSubList;
        ShimmerFrameLayout shimmerFrameLayout = null;
        if (!StringsKt.equals("SUCCESS", spendAnalyticsResponse != null ? spendAnalyticsResponse.getStatusCode() : null, true)) {
            Toast.makeText(spendAnalyticsMainActivity, spendAnalyticsMainActivity.getString(KOcix7AQ.wallet_passbook_some_went_wrong), 0).show();
            return;
        }
        if (spendAnalyticsResponse == null || (selectedMonth = spendAnalyticsResponse.getSelectedMonth()) == null) {
            return;
        }
        ViewPager viewPager = spendAnalyticsMainActivity.viewPagerSpendAnalytics;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
            viewPager = null;
        }
        if (selectedMonth.equals(arrayList.get(viewPager.getCurrentItem()))) {
            ArrayList spendAnalyticsResponse3 = spendAnalyticsResponse.getSpendAnalyticsResponse();
            if (spendAnalyticsResponse3 != null) {
                int size = spendAnalyticsResponse3.size();
                if (size > 2 && (spendAnalyticsResponse2 = spendAnalyticsResponse.getSpendAnalyticsResponse()) != null && (listSubList = spendAnalyticsResponse2.subList(3, size)) != null) {
                    listSubList.clear();
                }
                spendAnalyticsMainActivity.updateFavStores(spendAnalyticsResponse.getSpendAnalyticsResponse());
            }
            VaWqGHV vaWqGHV = spendAnalyticsMainActivity.spendAnalyticsMainActivityPresenter;
            if (vaWqGHV == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsMainActivityPresenter");
                vaWqGHV = null;
            }
            ArrayList arrayList2 = (ArrayList) objectRef.element;
            ShimmerFrameLayout shimmerFrameLayout2 = spendAnalyticsMainActivity.shimmerFavStores;
            if (shimmerFrameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shimmerFavStores");
            } else {
                shimmerFrameLayout = shimmerFrameLayout2;
            }
            vaWqGHV.zPJpxWz(false, arrayList2, shimmerFrameLayout);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.util.ArrayList] */
    private final void fetchMoneyReceived() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CircularGraphView circularGraphView = this.moneyReceivedChart;
        ViewPager viewPager = null;
        if (circularGraphView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moneyReceivedChart");
            circularGraphView = null;
        }
        WalletRoboTextView walletRoboTextView = this.tvMoneyReceived;
        if (walletRoboTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMoneyReceived");
            walletRoboTextView = null;
        }
        WalletRoboTextView walletRoboTextView2 = this.tvAmtReceived;
        if (walletRoboTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAmtReceived");
            walletRoboTextView2 = null;
        }
        RecyclerView recyclerView = this.rvMoneyReceived;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMoneyReceived");
            recyclerView = null;
        }
        objectRef.element = CollectionsKt.arrayListOf(circularGraphView, walletRoboTextView, walletRoboTextView2, recyclerView);
        VaWqGHV vaWqGHV = this.spendAnalyticsMainActivityPresenter;
        if (vaWqGHV == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsMainActivityPresenter");
            vaWqGHV = null;
        }
        ArrayList arrayList = (ArrayList) objectRef.element;
        ShimmerFrameLayout shimmerFrameLayout = this.shimmerMoneyReceived;
        if (shimmerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shimmerMoneyReceived");
            shimmerFrameLayout = null;
        }
        vaWqGHV.zPJpxWz(true, arrayList, shimmerFrameLayout);
        final ArrayList<String> arrayList2 = this.displayMonthsList;
        if (arrayList2 != null) {
            String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
            if ((bankSSOToken != null ? XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null) == null) {
                return;
            }
            C2546n8 c2546n8 = this.spendAnalyticsViewModel;
            if (c2546n8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsViewModel");
                c2546n8 = null;
            }
            ViewPager viewPager2 = this.viewPagerSpendAnalytics;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
            } else {
                viewPager = viewPager2;
            }
            String str = arrayList2.get(viewPager.getCurrentItem());
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            Pair pairQ621agW = c2546n8.q621agW(this, "money_received_request", str);
            ((AfGFIA) pairQ621agW.getFirst()).observe(this, new RNKsLmd() { // from class: f9.Gyx10a
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    SpendAnalyticsMainActivity.fetchMoneyReceived$lambda$10$lambda$8(arrayList2, this, objectRef, (SpendAnalyticsResponse) obj);
                }
            });
            ((AfGFIA) pairQ621agW.getSecond()).observe(this, new RNKsLmd() { // from class: f9.AAnYcst
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    this.njNibPNp.saErrorHandling((PBNetworkCustomError) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void fetchMoneyReceived$lambda$10$lambda$8(ArrayList arrayList, SpendAnalyticsMainActivity spendAnalyticsMainActivity, Ref.ObjectRef objectRef, SpendAnalyticsResponse spendAnalyticsResponse) {
        Boolean boolValueOf;
        SpendAnalyticsMainActivity spendAnalyticsMainActivity2;
        VaWqGHV vaWqGHV;
        CircularGraphView circularGraphView;
        RecyclerView recyclerView;
        WalletRoboTextView walletRoboTextView;
        String selectedMonth;
        ShimmerFrameLayout shimmerFrameLayout = null;
        if (!StringsKt.equals("SUCCESS", spendAnalyticsResponse != null ? spendAnalyticsResponse.getStatusCode() : null, true)) {
            Toast.makeText(spendAnalyticsMainActivity, spendAnalyticsMainActivity.getString(KOcix7AQ.wallet_passbook_some_went_wrong), 0).show();
            return;
        }
        if (spendAnalyticsResponse == null || (selectedMonth = spendAnalyticsResponse.getSelectedMonth()) == null) {
            boolValueOf = null;
        } else {
            ViewPager viewPager = spendAnalyticsMainActivity.viewPagerSpendAnalytics;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
                viewPager = null;
            }
            boolValueOf = Boolean.valueOf(selectedMonth.equals(arrayList.get(viewPager.getCurrentItem())));
        }
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            ArrayList spendAnalyticsResponse2 = spendAnalyticsResponse != null ? spendAnalyticsResponse.getSpendAnalyticsResponse() : null;
            if (spendAnalyticsResponse2 != null) {
                ArrayList<Response> arrayList2 = new ArrayList<>();
                spendAnalyticsMainActivity.moneyReceivedList = arrayList2;
                arrayList2.addAll(spendAnalyticsResponse2);
                VaWqGHV vaWqGHV2 = spendAnalyticsMainActivity.spendAnalyticsMainActivityPresenter;
                if (vaWqGHV2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsMainActivityPresenter");
                    vaWqGHV = null;
                } else {
                    vaWqGHV = vaWqGHV2;
                }
                CircularGraphView circularGraphView2 = spendAnalyticsMainActivity.moneyReceivedChart;
                if (circularGraphView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("moneyReceivedChart");
                    circularGraphView = null;
                } else {
                    circularGraphView = circularGraphView2;
                }
                RecyclerView recyclerView2 = spendAnalyticsMainActivity.rvMoneyReceived;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvMoneyReceived");
                    recyclerView = null;
                } else {
                    recyclerView = recyclerView2;
                }
                WalletRoboTextView walletRoboTextView2 = spendAnalyticsMainActivity.tvAmtReceived;
                if (walletRoboTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvAmtReceived");
                    walletRoboTextView = null;
                } else {
                    walletRoboTextView = walletRoboTextView2;
                }
                spendAnalyticsMainActivity2 = spendAnalyticsMainActivity;
                vaWqGHV.rjljd6i(spendAnalyticsResponse2, circularGraphView, recyclerView, spendAnalyticsMainActivity2, "money_received_chart", walletRoboTextView);
            } else {
                spendAnalyticsMainActivity2 = spendAnalyticsMainActivity;
            }
            VaWqGHV vaWqGHV3 = spendAnalyticsMainActivity2.spendAnalyticsMainActivityPresenter;
            if (vaWqGHV3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsMainActivityPresenter");
                vaWqGHV3 = null;
            }
            ArrayList arrayList3 = (ArrayList) objectRef.element;
            ShimmerFrameLayout shimmerFrameLayout2 = spendAnalyticsMainActivity2.shimmerMoneyReceived;
            if (shimmerFrameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shimmerMoneyReceived");
            } else {
                shimmerFrameLayout = shimmerFrameLayout2;
            }
            vaWqGHV3.zPJpxWz(false, arrayList3, shimmerFrameLayout);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.util.ArrayList] */
    private final void fetchSpendsByCategory() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CircularGraphView circularGraphView = this.moneySpentChart;
        ViewPager viewPager = null;
        if (circularGraphView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moneySpentChart");
            circularGraphView = null;
        }
        WalletRoboTextView walletRoboTextView = this.tvMoneySpent;
        if (walletRoboTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMoneySpent");
            walletRoboTextView = null;
        }
        WalletRoboTextView walletRoboTextView2 = this.tvAmtSpent;
        if (walletRoboTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAmtSpent");
            walletRoboTextView2 = null;
        }
        RecyclerView recyclerView = this.rvMoneySpent;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMoneySpent");
            recyclerView = null;
        }
        objectRef.element = CollectionsKt.arrayListOf(circularGraphView, walletRoboTextView, walletRoboTextView2, recyclerView);
        getTvSpendsByCategory().setVisibility(8);
        RecyclerView recyclerView2 = this.rvSpendsByCategory;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSpendsByCategory");
            recyclerView2 = null;
        }
        recyclerView2.setVisibility(8);
        VaWqGHV vaWqGHV = this.spendAnalyticsMainActivityPresenter;
        if (vaWqGHV == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsMainActivityPresenter");
            vaWqGHV = null;
        }
        ArrayList arrayList = (ArrayList) objectRef.element;
        ShimmerFrameLayout shimmerFrameLayout = this.shimmerMoneySpent;
        if (shimmerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shimmerMoneySpent");
            shimmerFrameLayout = null;
        }
        vaWqGHV.zPJpxWz(true, arrayList, shimmerFrameLayout);
        updateSpendsByCategory(new ArrayList<>());
        final ArrayList<String> arrayList2 = this.displayMonthsList;
        if (arrayList2 != null) {
            String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
            if ((bankSSOToken != null ? XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null) == null) {
                return;
            }
            C2546n8 c2546n8 = this.spendAnalyticsViewModel;
            if (c2546n8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsViewModel");
                c2546n8 = null;
            }
            ViewPager viewPager2 = this.viewPagerSpendAnalytics;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
            } else {
                viewPager = viewPager2;
            }
            String str = arrayList2.get(viewPager.getCurrentItem());
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            Pair pairQ621agW = c2546n8.q621agW(this, "spends_by_category_request", str);
            ((AfGFIA) pairQ621agW.getFirst()).observe(this, new RNKsLmd() { // from class: f9.RFQ3AA8
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    SpendAnalyticsMainActivity.fetchSpendsByCategory$lambda$18$lambda$16(arrayList2, this, objectRef, (SpendAnalyticsResponse) obj);
                }
            });
            ((AfGFIA) pairQ621agW.getSecond()).observe(this, new RNKsLmd() { // from class: f9.LNd998w
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    this.njNibPNp.saErrorHandling((PBNetworkCustomError) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void fetchSpendsByCategory$lambda$18$lambda$16(ArrayList arrayList, SpendAnalyticsMainActivity spendAnalyticsMainActivity, Ref.ObjectRef objectRef, SpendAnalyticsResponse spendAnalyticsResponse) {
        Boolean boolValueOf;
        VaWqGHV vaWqGHV;
        ArrayList<Response> arrayList2;
        CircularGraphView circularGraphView;
        RecyclerView recyclerView;
        WalletRoboTextView walletRoboTextView;
        String selectedMonth;
        ShimmerFrameLayout shimmerFrameLayout = null;
        if (!StringsKt.equals("SUCCESS", spendAnalyticsResponse != null ? spendAnalyticsResponse.getStatusCode() : null, true)) {
            Toast.makeText(spendAnalyticsMainActivity, spendAnalyticsMainActivity.getString(KOcix7AQ.wallet_passbook_some_went_wrong), 0).show();
            return;
        }
        if (spendAnalyticsResponse == null || (selectedMonth = spendAnalyticsResponse.getSelectedMonth()) == null) {
            boolValueOf = null;
        } else {
            ViewPager viewPager = spendAnalyticsMainActivity.viewPagerSpendAnalytics;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
                viewPager = null;
            }
            boolValueOf = Boolean.valueOf(selectedMonth.equals(arrayList.get(viewPager.getCurrentItem())));
        }
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            ArrayList spendAnalyticsResponse2 = spendAnalyticsResponse != null ? spendAnalyticsResponse.getSpendAnalyticsResponse() : null;
            ArrayList<Response> arrayList3 = new ArrayList<>();
            spendAnalyticsMainActivity.moneySpentList = arrayList3;
            Intrinsics.checkNotNull(spendAnalyticsResponse2);
            arrayList3.addAll(spendAnalyticsResponse2);
            VaWqGHV vaWqGHV2 = spendAnalyticsMainActivity.spendAnalyticsMainActivityPresenter;
            if (vaWqGHV2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsMainActivityPresenter");
                vaWqGHV2 = null;
            }
            ArrayList<Response> arrayList4 = spendAnalyticsMainActivity.moneySpentList;
            if (arrayList4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moneySpentList");
                arrayList4 = null;
            }
            vaWqGHV2.oZ7qYn(arrayList4, spendAnalyticsMainActivity);
            spendAnalyticsMainActivity.updateSpendsByCategory(spendAnalyticsResponse2);
            spendAnalyticsMainActivity.getTvSpendsByCategory().setVisibility(0);
            RecyclerView recyclerView2 = spendAnalyticsMainActivity.rvSpendsByCategory;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvSpendsByCategory");
                recyclerView2 = null;
            }
            recyclerView2.setVisibility(0);
            VaWqGHV vaWqGHV3 = spendAnalyticsMainActivity.spendAnalyticsMainActivityPresenter;
            if (vaWqGHV3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsMainActivityPresenter");
                vaWqGHV = null;
            } else {
                vaWqGHV = vaWqGHV3;
            }
            ArrayList<Response> arrayList5 = spendAnalyticsMainActivity.moneySpentList;
            if (arrayList5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moneySpentList");
                arrayList2 = null;
            } else {
                arrayList2 = arrayList5;
            }
            CircularGraphView circularGraphView2 = spendAnalyticsMainActivity.moneySpentChart;
            if (circularGraphView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moneySpentChart");
                circularGraphView = null;
            } else {
                circularGraphView = circularGraphView2;
            }
            RecyclerView recyclerView3 = spendAnalyticsMainActivity.rvMoneySpent;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvMoneySpent");
                recyclerView = null;
            } else {
                recyclerView = recyclerView3;
            }
            WalletRoboTextView walletRoboTextView2 = spendAnalyticsMainActivity.tvAmtSpent;
            if (walletRoboTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAmtSpent");
                walletRoboTextView = null;
            } else {
                walletRoboTextView = walletRoboTextView2;
            }
            vaWqGHV.rjljd6i(arrayList2, circularGraphView, recyclerView, spendAnalyticsMainActivity, "money_spent_chart", walletRoboTextView);
            VaWqGHV vaWqGHV4 = spendAnalyticsMainActivity.spendAnalyticsMainActivityPresenter;
            if (vaWqGHV4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsMainActivityPresenter");
                vaWqGHV4 = null;
            }
            ArrayList arrayList6 = (ArrayList) objectRef.element;
            ShimmerFrameLayout shimmerFrameLayout2 = spendAnalyticsMainActivity.shimmerMoneySpent;
            if (shimmerFrameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shimmerMoneySpent");
            } else {
                shimmerFrameLayout = shimmerFrameLayout2;
            }
            vaWqGHV4.zPJpxWz(false, arrayList6, shimmerFrameLayout);
        }
    }

    private final void handleArrowVisibility() {
        ViewPager viewPager = this.viewPagerSpendAnalytics;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
            viewPager = null;
        }
        viewPager.addOnPageChangeListener(new MY3jR());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleVisibilityOfAlert() {
        ConstraintLayout constraintLayout = this.clSaAlert;
        TextView textView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clSaAlert");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(0);
        WalletRoboTextView walletRoboTextView = this.errorTitle;
        if (walletRoboTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorTitle");
            walletRoboTextView = null;
        }
        walletRoboTextView.setText(getString(KOcix7AQ.wallet_passbook_no_connection));
        WalletRoboTextView walletRoboTextView2 = this.errorMessage;
        if (walletRoboTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorMessage");
            walletRoboTextView2 = null;
        }
        walletRoboTextView2.setText(getString(KOcix7AQ.wallet_passbook_no_internet));
        TextView textView2 = this.tvRetry;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRetry");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: f9.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpendAnalyticsMainActivity.handleVisibilityOfAlert$lambda$24(this.njNibPNp, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleVisibilityOfAlert$lambda$24(SpendAnalyticsMainActivity spendAnalyticsMainActivity, View view) {
        ConstraintLayout constraintLayout = spendAnalyticsMainActivity.clSaAlert;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clSaAlert");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(8);
        spendAnalyticsMainActivity.hitSpendAnalyticsAPI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hitSpendAnalyticsAPI() {
        cancelPreviousRequest();
        fetchMoneyReceived();
        fetchFavStores();
        fetchSpendsByCategory();
    }

    private final void initViews() {
        this.saIvBack = (ImageView) findViewById(IN53Wicu.saIvBack);
        this.viewPagerSpendAnalytics = (ViewPager) findViewById(IN53Wicu.viewPagerSpendAnalytics);
        this.ivLeftArrow = (ImageView) findViewById(IN53Wicu.ivLeftArrow);
        this.ivRightArrow = (ImageView) findViewById(IN53Wicu.ivRightArrow);
        this.clSaAlert = (ConstraintLayout) findViewById(IN53Wicu.clSaAlert);
        this.customToolTipLayout = (CustomToolTip) findViewById(IN53Wicu.customToolTipLayout);
        this.rvMoneySpent = (RecyclerView) findViewById(IN53Wicu.rvMoneySpent);
        this.rvMoneyReceived = (RecyclerView) findViewById(IN53Wicu.rvMoneyReceived);
        this.rvSpendsByCategory = (RecyclerView) findViewById(IN53Wicu.rvSpendsByCategory);
        this.moneySpentChart = (CircularGraphView) findViewById(IN53Wicu.moneySpentChart);
        this.moneyReceivedChart = (CircularGraphView) findViewById(IN53Wicu.moneyReceivedChart);
        this.shimmerMoneySpent = (ShimmerFrameLayout) findViewById(IN53Wicu.shimmerMoneySpent);
        this.shimmerMoneyReceived = (ShimmerFrameLayout) findViewById(IN53Wicu.shimmerMoneyReceived);
        this.nsvContent = (NestedScrollView) findViewById(IN53Wicu.nsvContent);
        this.tvMoneyReceived = (WalletRoboTextView) findViewById(IN53Wicu.tvMoneyReceived);
        this.tvAmtReceived = (WalletRoboTextView) findViewById(IN53Wicu.tvAmtReceived);
        setLayoutFavStores(findViewById(IN53Wicu.layoutFavStores));
        this.shimmerFavStores = (ShimmerFrameLayout) findViewById(IN53Wicu.shimmerFavStores);
        this.tvMoneySpent = (WalletRoboTextView) findViewById(IN53Wicu.tvMoneySpent);
        this.tvAmtSpent = (WalletRoboTextView) findViewById(IN53Wicu.tvAmtSpent);
        this.clRootMoneySpent = (ConstraintLayout) findViewById(IN53Wicu.clRootMoneySpent);
        this.saTvSubheading = (WalletRoboTextView) findViewById(IN53Wicu.saTvSubheading);
        this.errorTitle = (WalletRoboTextView) findViewById(IN53Wicu.errorTitle);
        this.errorMessage = (WalletRoboTextView) findViewById(IN53Wicu.errorMessage);
        this.tvRetry = (TextView) findViewById(IN53Wicu.tvRetry);
        setTvSpendsByCategory((WalletRoboTextView) findViewById(IN53Wicu.tvSpendsByCategory));
        setTvFavStores((WalletRoboTextView) findViewById(IN53Wicu.tvFavStores));
        setFavStoreCv1((CardView) findViewById(IN53Wicu.favStoreCv1));
        setFavStoreCv2((CardView) findViewById(IN53Wicu.favStoreCv2));
        setFavStoreCv3((CardView) findViewById(IN53Wicu.favStoreCv3));
        setFavStoreivStoreIcon1((AppCompatImageView) findViewById(IN53Wicu.favStoreivStoreIcon1));
        setFavStoretvSpentAmount1((WalletRoboTextView) findViewById(IN53Wicu.favStoretvSpentAmount1));
        setFavStoretvStoreName1((WalletRoboTextView) findViewById(IN53Wicu.favStoretvStoreName1));
        setFavStoretvSpentAmount2((WalletRoboTextView) findViewById(IN53Wicu.favStoretvSpentAmount2));
        setFavStoretvStoreName2((WalletRoboTextView) findViewById(IN53Wicu.favStoretvStoreName2));
        setFavStoreivStoreIcon2((AppCompatImageView) findViewById(IN53Wicu.favStoreivStoreIcon2));
        setFavStoretvSpentAmount3((WalletRoboTextView) findViewById(IN53Wicu.favStoretvSpentAmount3));
        setFavStoreivStoreIcon3((AppCompatImageView) findViewById(IN53Wicu.favStoreivStoreIcon3));
        setFavStoretvStoreName3((WalletRoboTextView) findViewById(IN53Wicu.favStoretvStoreName3));
        this.spendAnalyticsMainActivityPresenter = new VaWqGHV(this);
        this.spendAnalyticsViewModel = (C2546n8) new KpPYc30(this).eszJ2B0a(C2546n8.class);
        ImageView imageView = this.saIvBack;
        NestedScrollView nestedScrollView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saIvBack");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: f9.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.onBackPressed();
            }
        });
        VaWqGHV vaWqGHV = this.spendAnalyticsMainActivityPresenter;
        if (vaWqGHV == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsMainActivityPresenter");
            vaWqGHV = null;
        }
        this.displayMonthsList = vaWqGHV.aXYSYCVY();
        ViewPager viewPager = this.viewPagerSpendAnalytics;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
            viewPager = null;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        viewPager.setAdapter(new GJMKnq(supportFragmentManager, this.displayMonthsList));
        ViewPager viewPager2 = this.viewPagerSpendAnalytics;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
            viewPager2 = null;
        }
        ArrayList<String> arrayList = this.displayMonthsList;
        viewPager2.setCurrentItem(arrayList != null ? arrayList.size() - 1 : -1);
        handleArrowVisibility();
        ImageView imageView2 = this.ivLeftArrow;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLeftArrow");
            imageView2 = null;
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: f9.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpendAnalyticsMainActivity.initViews$lambda$1(this.njNibPNp, view);
            }
        });
        ImageView imageView3 = this.ivRightArrow;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRightArrow");
            imageView3 = null;
        }
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: f9.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpendAnalyticsMainActivity.initViews$lambda$2(this.njNibPNp, view);
            }
        });
        ViewPager viewPager3 = this.viewPagerSpendAnalytics;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
            viewPager3 = null;
        }
        viewPager3.addOnPageChangeListener(new AAnYcst());
        ViewPager viewPager4 = this.viewPagerSpendAnalytics;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
            viewPager4 = null;
        }
        viewPager4.setPageTransformer(false, new C0PPI());
        RecyclerView recyclerView = this.rvMoneySpent;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMoneySpent");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView2 = this.rvMoneySpent;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMoneySpent");
            recyclerView2 = null;
        }
        recyclerView2.setNestedScrollingEnabled(false);
        RecyclerView recyclerView3 = this.rvMoneyReceived;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMoneyReceived");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView4 = this.rvMoneyReceived;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMoneyReceived");
            recyclerView4 = null;
        }
        recyclerView4.setNestedScrollingEnabled(false);
        RecyclerView recyclerView5 = this.rvSpendsByCategory;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSpendsByCategory");
            recyclerView5 = null;
        }
        recyclerView5.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView6 = this.rvSpendsByCategory;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSpendsByCategory");
            recyclerView6 = null;
        }
        recyclerView6.setNestedScrollingEnabled(false);
        hitSpendAnalyticsAPI();
        C2546n8 c2546n8 = this.spendAnalyticsViewModel;
        if (c2546n8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsViewModel");
            c2546n8 = null;
        }
        c2546n8.n40GqHTQ().observe(this, new RNKsLmd() { // from class: f9.VVpVRy
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.handleVisibilityOfAlert();
            }
        });
        CircularGraphView circularGraphView = this.moneySpentChart;
        if (circularGraphView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moneySpentChart");
            circularGraphView = null;
        }
        circularGraphView.setOnItemClickListener(new CircularGraphView.MY3jR() { // from class: f9.SFMiYa
            @Override // com.paytmbank.walletnew.passbook.spendanalytics.piechart.CircularGraphView.MY3jR
            public final void a(int i10) {
                this.eszJ2B0a.showChartPopup(i10, "money_spent_chart");
            }
        });
        CircularGraphView circularGraphView2 = this.moneyReceivedChart;
        if (circularGraphView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moneyReceivedChart");
            circularGraphView2 = null;
        }
        circularGraphView2.setOnItemClickListener(new CircularGraphView.MY3jR() { // from class: f9.U080F
            @Override // com.paytmbank.walletnew.passbook.spendanalytics.piechart.CircularGraphView.MY3jR
            public final void a(int i10) {
                this.eszJ2B0a.showChartPopup(i10, "money_received_chart");
            }
        });
        ArrayList<com.paytmbank.walletnew.XbU7b> arrayList2 = new ArrayList<>();
        arrayList2.add(new com.paytmbank.walletnew.XbU7b(Integer.valueOf(Color.parseColor("#dde5ed")), Float.valueOf(1.0f), null, 0.0f, 0.0f, 24, null));
        ShimmerFrameLayout shimmerFrameLayout = this.shimmerMoneySpent;
        if (shimmerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shimmerMoneySpent");
            shimmerFrameLayout = null;
        }
        int i10 = IN53Wicu.vChartShimmer;
        ((CircularGraphView) shimmerFrameLayout.findViewById(i10)).setData(arrayList2);
        ShimmerFrameLayout shimmerFrameLayout2 = this.shimmerMoneyReceived;
        if (shimmerFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shimmerMoneyReceived");
            shimmerFrameLayout2 = null;
        }
        ((CircularGraphView) shimmerFrameLayout2.findViewById(i10)).setData(arrayList2);
        NestedScrollView nestedScrollView2 = this.nsvContent;
        if (nestedScrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nsvContent");
        } else {
            nestedScrollView = nestedScrollView2;
        }
        nestedScrollView.setOnScrollChangeListener(new NestedScrollView.N1vNRFSd() { // from class: f9.VI3TfJlk
            @Override // androidx.core.widget.NestedScrollView.N1vNRFSd
            public final void eszJ2B0a(NestedScrollView nestedScrollView3, int i11, int i12, int i13, int i14) {
                SpendAnalyticsMainActivity.initViews$lambda$6(this.eszJ2B0a, nestedScrollView3, i11, i12, i13, i14);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$1(SpendAnalyticsMainActivity spendAnalyticsMainActivity, View view) {
        ViewPager viewPager = spendAnalyticsMainActivity.viewPagerSpendAnalytics;
        ViewPager viewPager2 = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
            viewPager = null;
        }
        ViewPager viewPager3 = spendAnalyticsMainActivity.viewPagerSpendAnalytics;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
        } else {
            viewPager2 = viewPager3;
        }
        viewPager.setCurrentItem(viewPager2.getCurrentItem() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$2(SpendAnalyticsMainActivity spendAnalyticsMainActivity, View view) {
        ViewPager viewPager = spendAnalyticsMainActivity.viewPagerSpendAnalytics;
        ViewPager viewPager2 = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
            viewPager = null;
        }
        ViewPager viewPager3 = spendAnalyticsMainActivity.viewPagerSpendAnalytics;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
        } else {
            viewPager2 = viewPager3;
        }
        viewPager.setCurrentItem(viewPager2.getCurrentItem() + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$6(SpendAnalyticsMainActivity spendAnalyticsMainActivity, NestedScrollView v10, int i10, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(v10, "v");
        CustomToolTip customToolTip = spendAnalyticsMainActivity.customToolTipLayout;
        CircularGraphView circularGraphView = null;
        if (customToolTip == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customToolTipLayout");
            customToolTip = null;
        }
        customToolTip.setVisibility(8);
        CircularGraphView circularGraphView2 = spendAnalyticsMainActivity.moneySpentChart;
        if (circularGraphView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moneySpentChart");
            circularGraphView2 = null;
        }
        circularGraphView2.rjljd6i();
        CircularGraphView circularGraphView3 = spendAnalyticsMainActivity.moneyReceivedChart;
        if (circularGraphView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moneyReceivedChart");
        } else {
            circularGraphView = circularGraphView3;
        }
        circularGraphView.rjljd6i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saErrorHandling(PBNetworkCustomError it2) {
        if (!Lx1jI.eGN7m5(this)) {
            handleVisibilityOfAlert();
            return;
        }
        if (it2 == null) {
            new PBNetworkCustomError();
        }
        if ((it2 == null || it2.getStatusCode() != -1) && (((it2 != null && it2.getStatusCode() == 410) || ((it2 != null && it2.getStatusCode() == 401) || (it2 != null && it2.getStatusCode() == 403))) && !this.isSessionTimedOutHandled)) {
            this.isSessionTimedOutHandled = true;
            LiQxZ8.eszJ2B0a.aXYSYCVY(this, SpendAnalyticsMainActivity.class.getName(), null, it2, true, false);
            return;
        }
        if (it2 == null || it2.getStatusCode() != -1) {
            if (it2 == null || it2.getStatusCode() != 410) {
                if (it2 == null || it2.getStatusCode() != 401) {
                    if (it2 == null || it2.getStatusCode() != 403) {
                        LiQxZ8.eszJ2B0a.eLbhX59K(this, it2, SpendAnalyticsMainActivity.class.getName());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showChartPopup$lambda$21(String str, SpendAnalyticsMainActivity spendAnalyticsMainActivity, View view, MotionEvent motionEvent) {
        if (view != null) {
            view.setVisibility(8);
        }
        CircularGraphView circularGraphView = null;
        if (str.contentEquals("money_spent_chart")) {
            CircularGraphView circularGraphView2 = spendAnalyticsMainActivity.moneySpentChart;
            if (circularGraphView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moneySpentChart");
            } else {
                circularGraphView = circularGraphView2;
            }
            circularGraphView.rjljd6i();
            return false;
        }
        if (!str.contentEquals("money_received_chart")) {
            return false;
        }
        CircularGraphView circularGraphView3 = spendAnalyticsMainActivity.moneyReceivedChart;
        if (circularGraphView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moneyReceivedChart");
        } else {
            circularGraphView = circularGraphView3;
        }
        circularGraphView.rjljd6i();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showChartPopup$lambda$22(String str, SpendAnalyticsMainActivity spendAnalyticsMainActivity, View view) {
        if (str.contentEquals("money_received_chart")) {
            CustomToolTip customToolTip = spendAnalyticsMainActivity.customToolTipLayout;
            CircularGraphView circularGraphView = null;
            if (customToolTip == null) {
                Intrinsics.throwUninitializedPropertyAccessException("customToolTipLayout");
                customToolTip = null;
            }
            customToolTip.setVisibility(8);
            CircularGraphView circularGraphView2 = spendAnalyticsMainActivity.moneyReceivedChart;
            if (circularGraphView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moneyReceivedChart");
            } else {
                circularGraphView = circularGraphView2;
            }
            circularGraphView.rjljd6i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showChartPopup$lambda$23(SpendAnalyticsMainActivity spendAnalyticsMainActivity, View view) {
        CustomToolTip customToolTip = spendAnalyticsMainActivity.customToolTipLayout;
        CircularGraphView circularGraphView = null;
        if (customToolTip == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customToolTipLayout");
            customToolTip = null;
        }
        customToolTip.setVisibility(8);
        CircularGraphView circularGraphView2 = spendAnalyticsMainActivity.moneyReceivedChart;
        if (circularGraphView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moneyReceivedChart");
        } else {
            circularGraphView = circularGraphView2;
        }
        circularGraphView.rjljd6i();
    }

    private final void updateFavStores(ArrayList<Response> favStoresList) {
        ArrayList<String> arrayList = this.displayMonthsList;
        if (arrayList != null) {
            VaWqGHV vaWqGHV = this.spendAnalyticsMainActivityPresenter;
            ViewPager viewPager = null;
            if (vaWqGHV == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsMainActivityPresenter");
                vaWqGHV = null;
            }
            ViewPager viewPager2 = this.viewPagerSpendAnalytics;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
            } else {
                viewPager = viewPager2;
            }
            String str = arrayList.get(viewPager.getCurrentItem());
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            vaWqGHV.osx7Pl0E(this, favStoresList, str);
        }
    }

    private final void updateSpendsByCategory(ArrayList<Response> spendsByCategoryList) {
        ArrayList<String> arrayList = this.displayMonthsList;
        if (arrayList != null) {
            VaWqGHV vaWqGHV = this.spendAnalyticsMainActivityPresenter;
            RecyclerView recyclerView = null;
            if (vaWqGHV == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsMainActivityPresenter");
                vaWqGHV = null;
            }
            ArrayList arrayListUTIfLNK0 = vaWqGHV.uTIfLNK0(spendsByCategoryList);
            ViewPager viewPager = this.viewPagerSpendAnalytics;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPagerSpendAnalytics");
                viewPager = null;
            }
            String str = arrayList.get(viewPager.getCurrentItem());
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            SUkpKn2 sUkpKn2 = new SUkpKn2(this, arrayListUTIfLNK0, str);
            RecyclerView recyclerView2 = this.rvSpendsByCategory;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvSpendsByCategory");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.setAdapter(sUkpKn2);
            sUkpKn2.notifyDataSetChanged();
        }
    }

    public final CardView getFavStoreCv1() {
        CardView cardView = this.favStoreCv1;
        if (cardView != null) {
            return cardView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("favStoreCv1");
        return null;
    }

    public final CardView getFavStoreCv2() {
        CardView cardView = this.favStoreCv2;
        if (cardView != null) {
            return cardView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("favStoreCv2");
        return null;
    }

    public final CardView getFavStoreCv3() {
        CardView cardView = this.favStoreCv3;
        if (cardView != null) {
            return cardView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("favStoreCv3");
        return null;
    }

    public final AppCompatImageView getFavStoreivStoreIcon1() {
        AppCompatImageView appCompatImageView = this.favStoreivStoreIcon1;
        if (appCompatImageView != null) {
            return appCompatImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("favStoreivStoreIcon1");
        return null;
    }

    public final AppCompatImageView getFavStoreivStoreIcon2() {
        AppCompatImageView appCompatImageView = this.favStoreivStoreIcon2;
        if (appCompatImageView != null) {
            return appCompatImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("favStoreivStoreIcon2");
        return null;
    }

    public final AppCompatImageView getFavStoreivStoreIcon3() {
        AppCompatImageView appCompatImageView = this.favStoreivStoreIcon3;
        if (appCompatImageView != null) {
            return appCompatImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("favStoreivStoreIcon3");
        return null;
    }

    public final WalletRoboTextView getFavStoretvSpentAmount1() {
        WalletRoboTextView walletRoboTextView = this.favStoretvSpentAmount1;
        if (walletRoboTextView != null) {
            return walletRoboTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("favStoretvSpentAmount1");
        return null;
    }

    public final WalletRoboTextView getFavStoretvSpentAmount2() {
        WalletRoboTextView walletRoboTextView = this.favStoretvSpentAmount2;
        if (walletRoboTextView != null) {
            return walletRoboTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("favStoretvSpentAmount2");
        return null;
    }

    public final WalletRoboTextView getFavStoretvSpentAmount3() {
        WalletRoboTextView walletRoboTextView = this.favStoretvSpentAmount3;
        if (walletRoboTextView != null) {
            return walletRoboTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("favStoretvSpentAmount3");
        return null;
    }

    public final WalletRoboTextView getFavStoretvStoreName1() {
        WalletRoboTextView walletRoboTextView = this.favStoretvStoreName1;
        if (walletRoboTextView != null) {
            return walletRoboTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("favStoretvStoreName1");
        return null;
    }

    public final WalletRoboTextView getFavStoretvStoreName2() {
        WalletRoboTextView walletRoboTextView = this.favStoretvStoreName2;
        if (walletRoboTextView != null) {
            return walletRoboTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("favStoretvStoreName2");
        return null;
    }

    public final WalletRoboTextView getFavStoretvStoreName3() {
        WalletRoboTextView walletRoboTextView = this.favStoretvStoreName3;
        if (walletRoboTextView != null) {
            return walletRoboTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("favStoretvStoreName3");
        return null;
    }

    public final View getLayoutFavStores() {
        View view = this.layoutFavStores;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layoutFavStores");
        return null;
    }

    public final WalletRoboTextView getTvFavStores() {
        WalletRoboTextView walletRoboTextView = this.tvFavStores;
        if (walletRoboTextView != null) {
            return walletRoboTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvFavStores");
        return null;
    }

    public final WalletRoboTextView getTvSpendsByCategory() {
        WalletRoboTextView walletRoboTextView = this.tvSpendsByCategory;
        if (walletRoboTextView != null) {
            return walletRoboTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvSpendsByCategory");
        return null;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1234 && resultCode == -1) {
            hitSpendAnalyticsAPI();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        BaseActivity.Companion mY3jR = BaseActivity.INSTANCE;
        if (mY3jR.eszJ2B0a() == 1 || mY3jR.eszJ2B0a() == 0) {
            showLogoutDialog();
        } else {
            super.onBackPressed();
        }
        C2546n8 c2546n8 = this.spendAnalyticsViewModel;
        if (c2546n8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spendAnalyticsViewModel");
            c2546n8 = null;
        }
        c2546n8.a();
    }

    @Override // com.paytmbank.walletnew.QwG7ExJ.MY3jR
    public void onChartItemClicked(int position, String chartType) {
        Intrinsics.checkNotNullParameter(chartType, "chartType");
        CircularGraphView circularGraphView = null;
        if (chartType.contentEquals("money_spent_chart")) {
            CircularGraphView circularGraphView2 = this.moneySpentChart;
            if (circularGraphView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moneySpentChart");
            } else {
                circularGraphView = circularGraphView2;
            }
            circularGraphView.zPJpxWz(position);
            return;
        }
        if (chartType.contentEquals("money_received_chart")) {
            CircularGraphView circularGraphView3 = this.moneyReceivedChart;
            if (circularGraphView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moneyReceivedChart");
            } else {
                circularGraphView = circularGraphView3;
            }
            circularGraphView.zPJpxWz(position);
        }
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(UpCEL.wallet_pass_activity_spend_analytics_main);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, GOEop.gray), true);
        initViews();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.isOnStoppedCalled && this.isSessionTimedOutHandled) {
            this.isSessionTimedOutHandled = false;
            hitSpendAnalyticsAPI();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.isOnStoppedCalled = true;
    }

    public final void setFavStoreCv1(CardView cardView) {
        Intrinsics.checkNotNullParameter(cardView, "<set-?>");
        this.favStoreCv1 = cardView;
    }

    public final void setFavStoreCv2(CardView cardView) {
        Intrinsics.checkNotNullParameter(cardView, "<set-?>");
        this.favStoreCv2 = cardView;
    }

    public final void setFavStoreCv3(CardView cardView) {
        Intrinsics.checkNotNullParameter(cardView, "<set-?>");
        this.favStoreCv3 = cardView;
    }

    public final void setFavStoreivStoreIcon1(AppCompatImageView appCompatImageView) {
        Intrinsics.checkNotNullParameter(appCompatImageView, "<set-?>");
        this.favStoreivStoreIcon1 = appCompatImageView;
    }

    public final void setFavStoreivStoreIcon2(AppCompatImageView appCompatImageView) {
        Intrinsics.checkNotNullParameter(appCompatImageView, "<set-?>");
        this.favStoreivStoreIcon2 = appCompatImageView;
    }

    public final void setFavStoreivStoreIcon3(AppCompatImageView appCompatImageView) {
        Intrinsics.checkNotNullParameter(appCompatImageView, "<set-?>");
        this.favStoreivStoreIcon3 = appCompatImageView;
    }

    public final void setFavStoretvSpentAmount1(WalletRoboTextView walletRoboTextView) {
        Intrinsics.checkNotNullParameter(walletRoboTextView, "<set-?>");
        this.favStoretvSpentAmount1 = walletRoboTextView;
    }

    public final void setFavStoretvSpentAmount2(WalletRoboTextView walletRoboTextView) {
        Intrinsics.checkNotNullParameter(walletRoboTextView, "<set-?>");
        this.favStoretvSpentAmount2 = walletRoboTextView;
    }

    public final void setFavStoretvSpentAmount3(WalletRoboTextView walletRoboTextView) {
        Intrinsics.checkNotNullParameter(walletRoboTextView, "<set-?>");
        this.favStoretvSpentAmount3 = walletRoboTextView;
    }

    public final void setFavStoretvStoreName1(WalletRoboTextView walletRoboTextView) {
        Intrinsics.checkNotNullParameter(walletRoboTextView, "<set-?>");
        this.favStoretvStoreName1 = walletRoboTextView;
    }

    public final void setFavStoretvStoreName2(WalletRoboTextView walletRoboTextView) {
        Intrinsics.checkNotNullParameter(walletRoboTextView, "<set-?>");
        this.favStoretvStoreName2 = walletRoboTextView;
    }

    public final void setFavStoretvStoreName3(WalletRoboTextView walletRoboTextView) {
        Intrinsics.checkNotNullParameter(walletRoboTextView, "<set-?>");
        this.favStoretvStoreName3 = walletRoboTextView;
    }

    public final void setLayoutFavStores(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.layoutFavStores = view;
    }

    public final void setTvFavStores(WalletRoboTextView walletRoboTextView) {
        Intrinsics.checkNotNullParameter(walletRoboTextView, "<set-?>");
        this.tvFavStores = walletRoboTextView;
    }

    public final void setTvSpendsByCategory(WalletRoboTextView walletRoboTextView) {
        Intrinsics.checkNotNullParameter(walletRoboTextView, "<set-?>");
        this.tvSpendsByCategory = walletRoboTextView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:40:0x0085  */
    /* JADX WARN: Code duplicated, block: B:42:0x0089  */
    /* JADX WARN: Code duplicated, block: B:45:0x0094  */
    /* JADX WARN: Code duplicated, block: B:46:0x0099  */
    /* JADX WARN: Code duplicated, block: B:49:0x009e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:84:0x0104  */
    /* JADX WARN: Code duplicated, block: B:87:0x0109  */
    /* JADX WARN: Code duplicated, block: B:90:0x0114  */
    /* JADX WARN: Code duplicated, block: B:93:0x0124  */
    /* JADX WARN: Code duplicated, block: B:96:0x0136  */
    /* JADX WARN: Code duplicated, block: B:97:0x013c  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
    
        if (r12 >= r8.size()) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void showChartPopup(int r12, java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.walletnew.passbook.spendanalytics.activities.SpendAnalyticsMainActivity.showChartPopup(int, java.lang.String):void");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements ViewPager.HicDZW {
        public AAnYcst() {
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageSelected(int i10) {
            ConstraintLayout constraintLayout = SpendAnalyticsMainActivity.this.clSaAlert;
            CustomToolTip customToolTip = null;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clSaAlert");
                constraintLayout = null;
            }
            constraintLayout.setVisibility(8);
            CustomToolTip customToolTip2 = SpendAnalyticsMainActivity.this.customToolTipLayout;
            if (customToolTip2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("customToolTipLayout");
            } else {
                customToolTip = customToolTip2;
            }
            customToolTip.setVisibility(8);
            SpendAnalyticsMainActivity.this.hitSpendAnalyticsAPI();
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrolled(int i10, float f10, int i11) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ViewPager.HicDZW {
        public MY3jR() {
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrolled(int i10, float f10, int i11) {
            ImageView imageView = SpendAnalyticsMainActivity.this.ivLeftArrow;
            ImageView imageView2 = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivLeftArrow");
                imageView = null;
            }
            imageView.setVisibility(0);
            ImageView imageView3 = SpendAnalyticsMainActivity.this.ivRightArrow;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivRightArrow");
                imageView3 = null;
            }
            imageView3.setVisibility(0);
            if (i10 == 0) {
                ImageView imageView4 = SpendAnalyticsMainActivity.this.ivLeftArrow;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivLeftArrow");
                } else {
                    imageView2 = imageView4;
                }
                imageView2.setVisibility(4);
                return;
            }
            ArrayList arrayList = SpendAnalyticsMainActivity.this.displayMonthsList;
            if (i10 == (arrayList != null ? arrayList.size() - 1 : -1)) {
                ImageView imageView5 = SpendAnalyticsMainActivity.this.ivRightArrow;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivRightArrow");
                } else {
                    imageView2 = imageView5;
                }
                imageView2.setVisibility(4);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageSelected(int i10) {
        }
    }
}
