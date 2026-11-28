package net.one97.paytm.coins.activity;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.IMpOqqn;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.coins.viewmodel.PaytmCoinsViewModel;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.utils.XaeRKn;
import net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity;
import net.one97.paytm.vipcashback.utils.RNKsLmd;
import net.one97.storefront.utils.SFConstants;
import p497q7.AXWzg4r;
import p653vc.BalanceModel;
import p653vc.CheckBalanceApiModel;
import p653vc.ResultModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u009a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\bJ#\u0010\u000e\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\bJ\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010\bJ\u000f\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\bJ\u000f\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\bJ\u000f\u0010#\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010\bJ\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010\bJ\u000f\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\b,\u0010\bJ\u000f\u0010-\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010\bJ\u000f\u0010.\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010\bJ\u000f\u0010/\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u0010\bJ7\u00105\u001a\u0012\u0012\u0004\u0012\u00020400j\b\u0012\u0004\u0012\u000204`22\u0016\u00103\u001a\u0012\u0012\u0004\u0012\u00020100j\b\u0012\u0004\u0012\u000201`2H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\t2\u0006\u00107\u001a\u00020\u0010H\u0002¢\u0006\u0004\b8\u00109J/\u0010>\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u00172\u0006\u0010;\u001a\u00020\u00172\u0006\u0010<\u001a\u00020\u00172\u0006\u0010=\u001a\u00020\u0010H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\u00102\u0006\u0010@\u001a\u00020\u0010H\u0002¢\u0006\u0004\bA\u0010BJ\u0019\u0010E\u001a\u00020\t2\b\u0010D\u001a\u0004\u0018\u00010CH\u0014¢\u0006\u0004\bE\u0010FJ!\u0010G\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\bG\u0010\u001eJ\u001f\u0010J\u001a\u00020\t2\u0006\u0010H\u001a\u00020\u00172\u0006\u0010I\u001a\u000201H\u0016¢\u0006\u0004\bJ\u0010KJ\u001d\u0010O\u001a\u00020\t2\u0006\u0010L\u001a\u00020\u00052\u0006\u0010N\u001a\u00020M¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\tH\u0016¢\u0006\u0004\bQ\u0010\bJ\u000f\u0010R\u001a\u00020\u0011H\u0016¢\u0006\u0004\bR\u0010\u0016J\r\u0010S\u001a\u00020\t¢\u0006\u0004\bS\u0010\bJ\u0015\u0010U\u001a\u00020\t2\u0006\u0010T\u001a\u00020\u0010¢\u0006\u0004\bU\u00109J\u0017\u0010X\u001a\u00020\t2\u0006\u0010W\u001a\u00020VH\u0014¢\u0006\u0004\bX\u0010YJ)\u0010^\u001a\u00020\t2\u0006\u0010Z\u001a\u00020\u00172\u0006\u0010[\u001a\u00020\u00172\b\u0010]\u001a\u0004\u0018\u00010\\H\u0014¢\u0006\u0004\b^\u0010_J)\u0010e\u001a\u00020\t2\u0006\u0010a\u001a\u00020`2\u0006\u0010b\u001a\u00020\u00172\b\u0010d\u001a\u0004\u0018\u00010cH\u0016¢\u0006\u0004\be\u0010fJ\u000f\u0010h\u001a\u00020gH\u0014¢\u0006\u0004\bh\u0010iR\u0016\u0010m\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010p\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010w\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010{\u001a\u00020x8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010\u007f\u001a\u00020|8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b}\u0010~R\u0018\u0010\u0081\u0001\u001a\u00020x8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010zR\u001a\u0010\u0085\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001a\u0010\u0087\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0084\u0001R\u001e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020`0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001e\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020`0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008a\u0001R\u001b\u0010\u0090\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001a\u0010\u0094\u0001\u001a\u00030\u0091\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001a\u0010\u0096\u0001\u001a\u00030\u0091\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0093\u0001R\u001a\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001a\u0010\u009e\u0001\u001a\u00030\u009b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001a\u0010 \u0001\u001a\u00030\u009b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u009d\u0001R\u001a\u0010¢\u0001\u001a\u00030\u009b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¡\u0001\u0010\u009d\u0001R\u001a\u0010¦\u0001\u001a\u00030£\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001a\u0010¨\u0001\u001a\u00030£\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b§\u0001\u0010¥\u0001R\u001a\u0010ª\u0001\u001a\u00030£\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b©\u0001\u0010¥\u0001R\u001a\u0010¬\u0001\u001a\u00030\u009b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b«\u0001\u0010\u009d\u0001R\u001a\u0010°\u0001\u001a\u00030\u00ad\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001a\u0010´\u0001\u001a\u00030±\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001a\u0010¶\u0001\u001a\u00030\u009b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bµ\u0001\u0010\u009d\u0001R\u0018\u00107\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u0019\u0010»\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u001c\u0010¿\u0001\u001a\u0005\u0018\u00010¼\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u001e\u0010Ã\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100À\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001¨\u0006Ä\u0001"}, d2 = {"Lnet/one97/paytm/coins/activity/PaytmCoinLandingActivity;", "Lnet/one97/paytm/vipcashback/activity/AJRCashBackBaseActivity;", "Lcom/google/android/material/appbar/AppBarLayout$N1vNRFSd;", "Lwc/MY3jR;", "Lnet/one97/paytm/coins/adapter/LNd998w$LNd998w;", "Lnet/one97/paytm/coins/adapter/LNd998w$RFQ3AA8;", "Lwcq04/MY3jR$N1vNRFSd;", "<init>", "()V", "", "initUI", "jLPNJQ", "Lkotlin/Triple;", "points", "qOG2riO", "(Lkotlin/Triple;)V", "", "", "isNext", "wF4dOnYr", "(Ljava/lang/String;Z)V", "pJRO5", "()Z", "", "verticalOffset", "pShAnnp", "(I)V", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "jbJcSKo", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "lMYBjm1Z", "xcLzV", "pLwVUFgf", "v8p4FNN", "v5dmPkk", "Lvc/RFQ3AA8;", "rIHX3", "()Lvc/RFQ3AA8;", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "jMJwZ", "(Lcom/paytm/network/model/NetworkCustomError;)V", "iKLSkMU1", "utI2b6", "dUMDR3", "dJso1", "t6vEnjR", "Ljava/util/ArrayList;", "Lvc/N1vNRFSd;", "Lkotlin/collections/ArrayList;", "transactionList", "Lvc/Lx1jI;", "gYrer6", "(Ljava/util/ArrayList;)Ljava/util/ArrayList;", "userType", "kZTVc", "(Ljava/lang/String;)V", "backgroundColor", "textColor", "backArrowColor", "loyaltyTierLogo", "lCjgB6Qn", "(IIILjava/lang/String;)V", "tier", "rVVCuD", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onOffsetChanged", "position", "transaction", "n84TFkA9", "(ILvc/N1vNRFSd;)V", "listener", "Landroidx/recyclerview/widget/RecyclerView;", "rvEntries", "d2pAT", "(Lnet/one97/paytm/coins/adapter/LNd998w$RFQ3AA8;Landroidx/recyclerview/widget/RecyclerView;)V", "onLoadMore", "bzHsCEa", "pnM8H", "price", "nQhc4EwB", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/View;", SFConstants.VIEW, "resid", "Landroid/view/ViewGroup;", "parent", "pfHToxF", "(Landroid/view/View;ILandroid/view/ViewGroup;)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "Lnet/one97/paytm/coins/viewmodel/PaytmCoinsViewModel;", "xINpNt2d", "Lnet/one97/paytm/coins/viewmodel/PaytmCoinsViewModel;", "viewModel", "fdmP9GD", "Z", "isSessionTimeOutShown", "Lnet/one97/paytm/coins/adapter/LNd998w;", "vskcqLTQ", "Lnet/one97/paytm/coins/adapter/LNd998w;", "adapter", "pz7TsV", "Landroidx/recyclerview/widget/RecyclerView;", "rvPassbookEntries", "Landroid/widget/TextView;", "dNE3s", "Landroid/widget/TextView;", "tvPaytmBalanceAvailableCoins", "Landroidx/core/widget/NestedScrollView;", "i2VlO", "Landroidx/core/widget/NestedScrollView;", "nestedScrollTryAgain", "zigsCJW", "tvTitle", "Lcom/airbnb/lottie/LottieAnimationView;", "ca3iT", "Lcom/airbnb/lottie/LottieAnimationView;", "loaderCenter", "bBHqyf", "loaderBottom", "Ljava/util/Stack;", "xnFvJEz", "Ljava/util/Stack;", "customViewObj", "cOkM2", "headerViewObj", "sRtu3PUY", "Lvc/RFQ3AA8;", "coinsData", "Landroidx/constraintlayout/widget/ConstraintLayout;", "ytgMq", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mainContainer", "lw3QOa", "clLoyaltyInfo", "Landroid/widget/LinearLayout;", "qLTwSRg", "Landroid/widget/LinearLayout;", "llCashbackPointsDetails", "Landroidx/appcompat/widget/AppCompatTextView;", "kEFka3", "Landroidx/appcompat/widget/AppCompatTextView;", "tvTotalCashbackPoints", "nhkrxQ", "tvTotalCashbackPointsAmount", "gzG2nSGx", "tvHistory", "Landroidx/appcompat/widget/AppCompatImageView;", "aunfN", "Landroidx/appcompat/widget/AppCompatImageView;", "ivCoinsLogo", "lxTJQA", "ivLoyaltyTierLogo", "c7YX1WU9", "ivLoyaltyCoinIcon", "unpHX", "tvLoyaltyTierPoints", "Landroid/widget/ImageView;", "jac3rpKK", "Landroid/widget/ImageView;", "icBackArrow", "Landroidx/appcompat/widget/Toolbar;", "egwiL", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "hPPIn", "tvPendingPoints", "tEbMphw", "Ljava/lang/String;", "vzUOf", "I", "tierColor", "Lvc/XbU7b;", "tsE7SX", "Lvc/XbU7b;", "loyaltyTierImageData", "", "rNBr2J6", "[Ljava/lang/String;", "loyaltyTierList", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmCoinLandingActivity extends AJRCashBackBaseActivity implements AppBarLayout.N1vNRFSd, p682wc.MY3jR, net.one97.paytm.coins.adapter.LNd998w.InterfaceC1603LNd998w, net.one97.paytm.coins.adapter.LNd998w.RFQ3AA8, wcq04.MY3jR.N1vNRFSd {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public AppCompatImageView ivCoinsLogo;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public LottieAnimationView loaderBottom;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public AppCompatImageView ivLoyaltyCoinIcon;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public LottieAnimationView loaderCenter;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView tvPaytmBalanceAvailableCoins;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public Toolbar toolbar;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isSessionTimeOutShown;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public AppCompatTextView tvHistory;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public AppCompatTextView tvPendingPoints;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public NestedScrollView nestedScrollTryAgain;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public ImageView icBackArrow;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public AppCompatTextView tvTotalCashbackPoints;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public ConstraintLayout clLoyaltyInfo;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public AppCompatImageView ivLoyaltyTierLogo;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public AppCompatTextView tvTotalCashbackPointsAmount;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public RecyclerView rvPassbookEntries;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public LinearLayout llCashbackPointsDetails;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public p653vc.RFQ3AA8 coinsData;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public p653vc.XbU7b loyaltyTierImageData;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public AppCompatTextView tvLoyaltyTierPoints;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public net.one97.paytm.coins.adapter.LNd998w adapter;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public int tierColor;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public PaytmCoinsViewModel viewModel;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public ConstraintLayout mainContainer;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView tvTitle;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Stack customViewObj = new Stack();

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Stack headerViewObj = new Stack();

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public String userType = "";

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public final String[] loyaltyTierList = {"1", "2", "3"};

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaytmCoinLandingActivity.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(PaytmCoinLandingActivity.this, "paytm_coins", "coins_passbook_detail_clicked", new ArrayList(), "", "/paytm_coins_passbook", "cashback");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ LayoutInflater $mInflater;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(LayoutInflater layoutInflater, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$mInflater = layoutInflater;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaytmCoinLandingActivity.this.new LNd998w(this.$mInflater, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            for (int i10 = 0; i10 < 2; i10++) {
                Stack stack = PaytmCoinLandingActivity.this.headerViewObj;
                LayoutInflater layoutInflater = this.$mInflater;
                int i11 = Mp.GU39Hcg.coins_new_search_header_item;
                RecyclerView recyclerView = PaytmCoinLandingActivity.this.rvPassbookEntries;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvPassbookEntries");
                    recyclerView = null;
                }
                stack.push(layoutInflater.inflate(i11, (ViewGroup) recyclerView, false));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ ArrayList<p653vc.N1vNRFSd> $list;
        final /* synthetic */ Ref.ObjectRef<ArrayList<p653vc.Lx1jI>> $sanitizedList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Ref.ObjectRef<ArrayList<p653vc.Lx1jI>> objectRef, ArrayList<p653vc.N1vNRFSd> arrayList, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$sanitizedList = objectRef;
            this.$list = arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final void invokeSuspend$lambda$0(PaytmCoinLandingActivity paytmCoinLandingActivity, ArrayList arrayList, Ref.ObjectRef objectRef) {
            net.one97.paytm.coins.adapter.LNd998w lNd998w = paytmCoinLandingActivity.adapter;
            if (lNd998w != null) {
                lNd998w.rtsRj(arrayList, (ArrayList) objectRef.element);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaytmCoinLandingActivity.this.new MY3jR(this.$sanitizedList, this.$list, continuation);
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.ArrayList] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (PaytmCoinLandingActivity.this.coinsData == null) {
                PaytmCoinLandingActivity paytmCoinLandingActivity = PaytmCoinLandingActivity.this;
                paytmCoinLandingActivity.coinsData = paytmCoinLandingActivity.rIHX3();
            }
            this.$sanitizedList.element = PaytmCoinLandingActivity.this.gYrer6(this.$list);
            final PaytmCoinLandingActivity paytmCoinLandingActivity2 = PaytmCoinLandingActivity.this;
            final ArrayList<p653vc.N1vNRFSd> arrayList = this.$list;
            final Ref.ObjectRef<ArrayList<p653vc.Lx1jI>> objectRef = this.$sanitizedList;
            paytmCoinLandingActivity2.runOnUiThread(new Runnable() { // from class: net.one97.paytm.coins.activity.Lx1jI
                @Override // java.lang.Runnable
                public final void run() {
                    PaytmCoinLandingActivity.MY3jR.invokeSuspend$lambda$0(paytmCoinLandingActivity2, arrayList, objectRef);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ LayoutInflater $mInflater;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(LayoutInflater layoutInflater, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$mInflater = layoutInflater;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaytmCoinLandingActivity.this.new RFQ3AA8(this.$mInflater, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                for (int i10 = 0; i10 < 8; i10++) {
                    PaytmCoinLandingActivity.this.customViewObj.push(this.$mInflater.inflate(Mp.GU39Hcg.coins_subwallet_txn_item_layout, (ViewGroup) null));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException(jGfEYZZVjlBl.pGdVExcCkQ);
        }
    }

    public static final void b1ifR025(PaytmCoinLandingActivity paytmCoinLandingActivity, String str, Triple triple, View view) {
        Object third = triple.getThird();
        Intrinsics.checkNotNull(third, "null cannot be cast to non-null type kotlin.Boolean");
        paytmCoinLandingActivity.wF4dOnYr(str, ((Boolean) third).booleanValue());
    }

    public static final void e6J7pX(PaytmCoinLandingActivity paytmCoinLandingActivity, boolean z10) {
        paytmCoinLandingActivity.pnM8H();
    }

    public static final void fUgw8K(PaytmCoinLandingActivity paytmCoinLandingActivity, NetworkCustomError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.getStatusCode() != 410 && error.getStatusCode() != 401 && error.getStatusCode() != 403) {
            if (error.mErrorType == NetworkCustomError.ErrorType.TimeOutError) {
                paytmCoinLandingActivity.jMJwZ(error);
            }
        } else {
            if (paytmCoinLandingActivity.isSessionTimeOutShown) {
                return;
            }
            paytmCoinLandingActivity.isSessionTimeOutShown = true;
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().showSessionTimeOutAlert(paytmCoinLandingActivity, null, null, new NetworkCustomError(), false, true);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.ArrayList] */
    public static final void fuOP47Cb(PaytmCoinLandingActivity paytmCoinLandingActivity, ArrayList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        paytmCoinLandingActivity.lMYBjm1Z();
        paytmCoinLandingActivity.pLwVUFgf();
        p682wc.RFQ3AA8 rfq3aa8 = p682wc.RFQ3AA8.eszJ2B0a;
        if (!rfq3aa8.ivfTYNl()) {
            rfq3aa8.dUI84(true);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, paytmCoinLandingActivity.new MY3jR(objectRef, list, null), 3, null);
    }

    private final void initUI() {
        this.rvPassbookEntries = (RecyclerView) findViewById(Mp.W7Cnq5.rvPassbookEntries);
        this.tvPaytmBalanceAvailableCoins = (TextView) findViewById(Mp.W7Cnq5.tv_paytm_balance_available_coins);
        this.nestedScrollTryAgain = (NestedScrollView) findViewById(Mp.W7Cnq5.nested_sroll_try_again);
        this.tvTitle = (TextView) findViewById(Mp.W7Cnq5.tv_title);
        this.loaderCenter = (LottieAnimationView) findViewById(Mp.W7Cnq5.loaderCenter);
        this.loaderBottom = (LottieAnimationView) findViewById(Mp.W7Cnq5.loaderBottom);
        this.mainContainer = (ConstraintLayout) findViewById(Mp.W7Cnq5.landingMainContainer);
        this.clLoyaltyInfo = (ConstraintLayout) findViewById(Mp.W7Cnq5.clLoyaltyInfo);
        this.llCashbackPointsDetails = (LinearLayout) findViewById(Mp.W7Cnq5.llCashbackPointsDetails);
        this.tvTotalCashbackPoints = (AppCompatTextView) findViewById(Mp.W7Cnq5.tvTotalCashbackPoints);
        this.tvTotalCashbackPointsAmount = (AppCompatTextView) findViewById(Mp.W7Cnq5.tvTotalCashbackPointsAmount);
        this.tvHistory = (AppCompatTextView) findViewById(Mp.W7Cnq5.tvHistory);
        this.ivCoinsLogo = (AppCompatImageView) findViewById(Mp.W7Cnq5.ivCoinsLogo);
        this.tvLoyaltyTierPoints = (AppCompatTextView) findViewById(Mp.W7Cnq5.tvLoyaltyTierPoints);
        this.ivLoyaltyTierLogo = (AppCompatImageView) findViewById(Mp.W7Cnq5.ivLoyaltyTierLogo);
        this.ivLoyaltyCoinIcon = (AppCompatImageView) findViewById(Mp.W7Cnq5.ivLoyaltyCoinIcon);
        ImageView imageView = (ImageView) findViewById(Mp.W7Cnq5.ic_back_arrow);
        this.icBackArrow = imageView;
        RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("icBackArrow");
            imageView = null;
        }
        RNKsLmd.eLbhX59K(rNKsLmd, imageView, 0, 2, null);
        this.toolbar = (Toolbar) findViewById(Mp.W7Cnq5.toolbar);
        this.tvPendingPoints = (AppCompatTextView) findViewById(Mp.W7Cnq5.tvPendingPoints);
    }

    public static final void j22Ow9vN(PaytmCoinLandingActivity paytmCoinLandingActivity, boolean z10) {
        paytmCoinLandingActivity.lMYBjm1Z();
        paytmCoinLandingActivity.pLwVUFgf();
        if (z10) {
            PaytmCoinsViewModel paytmCoinsViewModel = paytmCoinLandingActivity.viewModel;
            if (paytmCoinsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paytmCoinsViewModel = null;
            }
            if (paytmCoinsViewModel.rOicYIrx() == 0) {
                paytmCoinLandingActivity.dJso1();
            }
        }
    }

    public static final void rpQQ1bZ(PaytmCoinLandingActivity paytmCoinLandingActivity, CheckBalanceApiModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BalanceModel response = data.getResponse();
        if ((response != null ? response.getResult() : null) == null) {
            paytmCoinLandingActivity.pnM8H();
            return;
        }
        BalanceModel response2 = data.getResponse();
        Intrinsics.checkNotNull(response2);
        ResultModel result = response2.getResult();
        Intrinsics.checkNotNull(result);
        if (!"S".equals(result.getResultStatus())) {
            paytmCoinLandingActivity.pnM8H();
            return;
        }
        BalanceModel response3 = data.getResponse();
        Intrinsics.checkNotNull(response3);
        String activeBalance = response3.getActiveBalance();
        if (activeBalance != null) {
            paytmCoinLandingActivity.nQhc4EwB(activeBalance);
        } else {
            paytmCoinLandingActivity.pnM8H();
        }
    }

    public static final void sKXAQ1t(PaytmCoinLandingActivity paytmCoinLandingActivity, View view) {
        PaytmCoinsViewModel paytmCoinsViewModel = paytmCoinLandingActivity.viewModel;
        PaytmCoinsViewModel paytmCoinsViewModel2 = null;
        if (paytmCoinsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel = null;
        }
        if (paytmCoinsViewModel.rOicYIrx() == 0) {
            paytmCoinLandingActivity.utI2b6();
            RecyclerView recyclerView = paytmCoinLandingActivity.rvPassbookEntries;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvPassbookEntries");
                recyclerView = null;
            }
            recyclerView.setVisibility(0);
            NestedScrollView nestedScrollView = paytmCoinLandingActivity.nestedScrollTryAgain;
            if (nestedScrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nestedScrollTryAgain");
                nestedScrollView = null;
            }
            nestedScrollView.setVisibility(4);
        }
        PaytmCoinsViewModel paytmCoinsViewModel3 = paytmCoinLandingActivity.viewModel;
        if (paytmCoinsViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel3 = null;
        }
        if (Double.parseDouble(paytmCoinsViewModel3.getInitialPaytmCoinCount()) == 0.0d) {
            paytmCoinLandingActivity.iKLSkMU1();
        }
        PaytmCoinsViewModel paytmCoinsViewModel4 = paytmCoinLandingActivity.viewModel;
        if (paytmCoinsViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel4 = null;
        }
        if (paytmCoinsViewModel4.getLoyaltyPendingList().size() == 0) {
            PaytmCoinsViewModel paytmCoinsViewModel5 = paytmCoinLandingActivity.viewModel;
            if (paytmCoinsViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paytmCoinsViewModel5 = null;
            }
            paytmCoinsViewModel5.kwniG(null);
            PaytmCoinsViewModel paytmCoinsViewModel6 = paytmCoinLandingActivity.viewModel;
            if (paytmCoinsViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paytmCoinsViewModel2 = paytmCoinsViewModel6;
            }
            paytmCoinsViewModel2.bbHLTg0();
        }
    }

    public static final void vuQglJb(PaytmCoinLandingActivity paytmCoinLandingActivity, Object points) {
        Intrinsics.checkNotNullParameter(points, "points");
        paytmCoinLandingActivity.qOG2riO((Triple) points);
    }

    public static final void x1WJE9FH(PaytmCoinLandingActivity paytmCoinLandingActivity, View view) {
        paytmCoinLandingActivity.onBackPressed();
    }

    @Override // net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        ContextWrapper baseContext = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getBaseContext(newBase);
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        super.attachBaseContext(baseContext);
        ssvz6b3.MY3jR.aXYSYCVY(this);
    }

    @Override // net.one97.paytm.coins.adapter.LNd998w.RFQ3AA8
    public boolean bzHsCEa() {
        PaytmCoinsViewModel paytmCoinsViewModel = this.viewModel;
        if (paytmCoinsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel = null;
        }
        return paytmCoinsViewModel.lJEvO();
    }

    public final void d2pAT(net.one97.paytm.coins.adapter.LNd998w.RFQ3AA8 listener, RecyclerView rvEntries) {
        PaytmCoinLandingActivity paytmCoinLandingActivity;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(rvEntries, "rvEntries");
        this.coinsData = rIHX3();
        net.one97.paytm.coins.adapter.LNd998w lNd998w = this.adapter;
        if (lNd998w == null) {
            paytmCoinLandingActivity = this;
            lNd998w = new net.one97.paytm.coins.adapter.LNd998w(listener, paytmCoinLandingActivity, this.headerViewObj, this.customViewObj, this, ArraysKt.contains(this.loyaltyTierList, this.userType) ? this.userType : "");
        } else {
            paytmCoinLandingActivity = this;
        }
        paytmCoinLandingActivity.adapter = lNd998w;
        Intrinsics.checkNotNull(lNd998w);
        rvEntries.addItemDecoration(new p711xc.MY3jR(lNd998w));
        RecyclerView recyclerView = paytmCoinLandingActivity.rvPassbookEntries;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPassbookEntries");
            recyclerView = null;
        }
        recyclerView.setAdapter(paytmCoinLandingActivity.adapter);
    }

    public final void dJso1() {
        RecyclerView recyclerView = this.rvPassbookEntries;
        NestedScrollView nestedScrollView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPassbookEntries");
            recyclerView = null;
        }
        recyclerView.setVisibility(4);
        NestedScrollView nestedScrollView2 = this.nestedScrollTryAgain;
        if (nestedScrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollTryAgain");
        } else {
            nestedScrollView = nestedScrollView2;
        }
        nestedScrollView.setVisibility(0);
        ((LinearLayout) findViewById(Mp.W7Cnq5.rl_try_again)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.coins.activity.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmCoinLandingActivity.sKXAQ1t(this.njNibPNp, view);
            }
        });
    }

    public final void dUMDR3() {
        PaytmCoinsViewModel paytmCoinsViewModel = this.viewModel;
        if (paytmCoinsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel = null;
        }
        paytmCoinsViewModel.bbHLTg0();
    }

    /* JADX WARN: Code duplicated, block: B:103:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:57:0x0105  */
    /* JADX WARN: Code duplicated, block: B:63:0x0118  */
    /* JADX WARN: Code duplicated, block: B:69:0x0128  */
    /* JADX WARN: Code duplicated, block: B:75:0x0138  */
    /* JADX WARN: Code duplicated, block: B:81:0x014a  */
    /* JADX WARN: Code duplicated, block: B:87:0x015c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ArrayList gYrer6(ArrayList transactionList) {
        p653vc.RFQ3AA8 rfq3aa8;
        Drawable drawableEszJ2B0a;
        Drawable drawable;
        String str;
        boolean z10;
        String offerIconImage;
        String transactionType;
        String strDUI84;
        p653vc.RFQ3AA8 rfq3aa9;
        p653vc.RFQ3AA8 rfq3aa10;
        p653vc.RFQ3AA8 rfq3aa11;
        p653vc.RFQ3AA8 rfq3aa12;
        p653vc.RFQ3AA8 rfq3aa13;
        p653vc.RFQ3AA8 rfq3aa14;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = transactionList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            p653vc.N1vNRFSd n1vNRFSd = (p653vc.N1vNRFSd) next;
            String txnDate = n1vNRFSd.getTxnDate();
            p653vc.LNd998w extendInfo = n1vNRFSd.getExtendInfo();
            String offerIconImage2 = extendInfo != null ? extendInfo.getOfferIconImage() : null;
            if (offerIconImage2 == null || offerIconImage2.length() == 0) {
                rfq3aa8 = this.coinsData;
                if (rfq3aa8 != null) {
                    drawableEszJ2B0a = rfq3aa8.eszJ2B0a();
                } else {
                    drawableEszJ2B0a = null;
                }
                drawable = drawableEszJ2B0a;
                str = null;
                z10 = false;
                offerIconImage = null;
            } else {
                p653vc.LNd998w extendInfo2 = n1vNRFSd.getExtendInfo();
                if (URLUtil.isValidUrl(extendInfo2 != null ? extendInfo2.getOfferIconImage() : null)) {
                    p653vc.LNd998w extendInfo3 = n1vNRFSd.getExtendInfo();
                    Intrinsics.checkNotNull(extendInfo3);
                    drawable = null;
                    z10 = true;
                    offerIconImage = extendInfo3.getOfferIconImage();
                    str = null;
                } else {
                    rfq3aa8 = this.coinsData;
                    if (rfq3aa8 != null) {
                        drawableEszJ2B0a = rfq3aa8.eszJ2B0a();
                    } else {
                        drawableEszJ2B0a = null;
                    }
                    drawable = drawableEszJ2B0a;
                    str = null;
                    z10 = false;
                    offerIconImage = null;
                }
            }
            String str2 = "CREDIT".equals(n1vNRFSd.getAccountingType()) ? "+ " : p497q7.SFMiYa.DEBIT_UPI.equals(n1vNRFSd.getAccountingType()) ? "- " : "";
            String accountingAmount = n1vNRFSd.getAccountingAmount();
            String str3 = str2 + ((this.userType.length() <= 0 || !ArraysKt.contains(this.loyaltyTierList, this.userType)) ? getString(Mp.HicDZW.coins_closing_balance_pts, n1vNRFSd.getFormattedAmountText()) : getString(Mp.HicDZW.coins_closing_balance_points, n1vNRFSd.getFormattedAmountText()));
            if (n1vNRFSd.getExtendInfo() == null) {
                transactionType = n1vNRFSd.getTransactionType();
                if (transactionType != null) {
                    switch (transactionType.hashCode()) {
                        case -1881484424:
                            strDUI84 = (transactionType.equals("REFUND") && (rfq3aa9 = this.coinsData) != null) ? rfq3aa9.dUI84() : str;
                            break;
                        case -1880997073:
                            strDUI84 = (transactionType.equals("REWARD") && (rfq3aa10 = this.coinsData) != null) ? rfq3aa10.ivfTYNl() : str;
                            break;
                        case 78984:
                            strDUI84 = (transactionType.equals("PAY") && (rfq3aa11 = this.coinsData) != null) ? rfq3aa11.osx7Pl0E() : str;
                            break;
                        case 64920780:
                            strDUI84 = (transactionType.equals(p497q7.SFMiYa.DEBIT_UPI) && (rfq3aa12 = this.coinsData) != null) ? rfq3aa12.eLbhX59K() : str;
                            break;
                        case 1996005113:
                            strDUI84 = (transactionType.equals("CREDIT") && (rfq3aa13 = this.coinsData) != null) ? rfq3aa13.aXYSYCVY() : str;
                            break;
                        case 2059137331:
                            strDUI84 = (transactionType.equals("EXPIRY") && (rfq3aa14 = this.coinsData) != null) ? rfq3aa14.zDWsfFRp() : str;
                            break;
                        default:
                            strDUI84 = str;
                            break;
                    }
                } else {
                    strDUI84 = str;
                }
            } else {
                p653vc.LNd998w extendInfo4 = n1vNRFSd.getExtendInfo();
                String offerName = extendInfo4 != null ? extendInfo4.getOfferName() : str;
                if (offerName == null || offerName.length() == 0) {
                    transactionType = n1vNRFSd.getTransactionType();
                    if (transactionType != null) {
                        switch (transactionType.hashCode()) {
                            case -1881484424:
                                if (transactionType.equals("REFUND")) {
                                }
                                break;
                            case -1880997073:
                                if (transactionType.equals("REWARD")) {
                                }
                                break;
                            case 78984:
                                if (transactionType.equals("PAY")) {
                                }
                                break;
                            case 64920780:
                                if (transactionType.equals(p497q7.SFMiYa.DEBIT_UPI)) {
                                }
                                break;
                            case 1996005113:
                                if (transactionType.equals("CREDIT")) {
                                }
                                break;
                            case 2059137331:
                                if (transactionType.equals("EXPIRY")) {
                                }
                                break;
                            default:
                                strDUI84 = str;
                                break;
                        }
                    } else {
                        strDUI84 = str;
                    }
                } else {
                    p653vc.LNd998w extendInfo5 = n1vNRFSd.getExtendInfo();
                    strDUI84 = extendInfo5 != null ? extendInfo5.getOfferName() : str;
                }
            }
            arrayList.add(new p653vc.Lx1jI(txnDate, z10, offerIconImage, drawable, str3, accountingAmount, strDUI84, n1vNRFSd.getActiveBalance() != null ? getString(Mp.HicDZW.coins_closing_balance_pts, n1vNRFSd.getFormattedActiveBalanceText()) : str, n1vNRFSd.getFormattedTxnTime()));
        }
        return arrayList;
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NAVIGATION_BAR;
    }

    public final void iKLSkMU1() {
        PaytmCoinsViewModel paytmCoinsViewModel = this.viewModel;
        if (paytmCoinsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel = null;
        }
        paytmCoinsViewModel.t6NhO2();
    }

    public final void jLPNJQ() {
        ImageView imageView = this.icBackArrow;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("icBackArrow");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.coins.activity.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmCoinLandingActivity.x1WJE9FH(this.njNibPNp, view);
            }
        });
        C6.AAnYcst aAnYcstOsx7Pl0E = C6.AAnYcst.aXYSYCVY.osx7Pl0E(this, CJRCommonNetworkCall.VerticalId.CASHBACK);
        if (aAnYcstOsx7Pl0E.qLLw0g(p497q7.SFMiYa.SP_IS_LOYALTY_USER, false, true)) {
            String strBsO5Vo = aAnYcstOsx7Pl0E.bsO5Vo(p497q7.SFMiYa.SP_LOYALTY_USER_TIER, "", true);
            this.userType = strBsO5Vo != null ? strBsO5Vo : "";
        }
        kZTVc(this.userType);
        TextView textView2 = this.tvTitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
        } else {
            textView = textView2;
        }
        textView.setVisibility(8);
        pnM8H();
    }

    public final void jMJwZ(NetworkCustomError error) {
        AXWzg4r.rtsRj(this, error.getAlertTitle(), error.getAlertMessage(), new AXWzg4r.U080F() { // from class: net.one97.paytm.coins.activity.W7Cnq5
            @Override // q7.AXWzg4r.U080F
            public final void onDialogDismissed() {
                PaytmCoinLandingActivity.uvpAZ();
            }
        });
    }

    public final void jbJcSKo(AppBarLayout appBarLayout, int verticalOffset) {
        if (pJRO5()) {
            PaytmCoinsViewModel paytmCoinsViewModel = this.viewModel;
            ConstraintLayout constraintLayout = null;
            if (paytmCoinsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paytmCoinsViewModel = null;
            }
            if (paytmCoinsViewModel.getPointsPendingText().length() == 0) {
                return;
            }
            if (Math.abs(verticalOffset) >= (appBarLayout != null ? appBarLayout.getTotalScrollRange() : 0)) {
                ConstraintLayout constraintLayout2 = this.mainContainer;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mainContainer");
                } else {
                    constraintLayout = constraintLayout2;
                }
                constraintLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, this.tierColor));
                return;
            }
            if (verticalOffset != 0) {
                ConstraintLayout constraintLayout3 = this.mainContainer;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mainContainer");
                } else {
                    constraintLayout = constraintLayout3;
                }
                constraintLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, Mp.LNd998w.cashback_color_21C179));
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void kZTVc(String userType) {
        switch (userType.hashCode()) {
            case 49:
                if (userType.equals("1")) {
                    lCjgB6Qn(Mp.LNd998w.color_80DBFA, Mp.LNd998w.color_000000, Mp.LNd998w.color_101010, rVVCuD("1"));
                    return;
                }
                break;
            case 50:
                if (userType.equals("2")) {
                    lCjgB6Qn(Mp.LNd998w.color_003EAA, Mp.LNd998w.color_FDC530, Mp.LNd998w.color_FFFFFF, rVVCuD("2"));
                    return;
                }
                break;
            case 51:
                if (userType.equals("3")) {
                    lCjgB6Qn(Mp.LNd998w.color_070B26, Mp.LNd998w.color_FDC530, Mp.LNd998w.color_FFFFFF, rVVCuD("3"));
                    return;
                }
                break;
        }
        this.tierColor = fc6oya3h.RFQ3AA8.eLbhX59K(this, Mp.LNd998w.transparent);
        LinearLayout linearLayout = this.llCashbackPointsDetails;
        ConstraintLayout constraintLayout = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llCashbackPointsDetails");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        ConstraintLayout constraintLayout2 = this.clLoyaltyInfo;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clLoyaltyInfo");
        } else {
            constraintLayout = constraintLayout2;
        }
        constraintLayout.setVisibility(8);
    }

    public final void lCjgB6Qn(int backgroundColor, int textColor, int backArrowColor, String loyaltyTierLogo) {
        this.tierColor = backgroundColor;
        LinearLayout linearLayout = this.llCashbackPointsDetails;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llCashbackPointsDetails");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        ConstraintLayout constraintLayout = this.clLoyaltyInfo;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clLoyaltyInfo");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(0);
        AppCompatTextView appCompatTextView = this.tvHistory;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHistory");
            appCompatTextView = null;
        }
        appCompatTextView.setVisibility(0);
        getWindow().setStatusBarColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, backgroundColor));
        ConstraintLayout constraintLayout2 = this.mainContainer;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainContainer");
            constraintLayout2 = null;
        }
        constraintLayout2.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, backgroundColor));
        Toolbar toolbar = this.toolbar;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar = null;
        }
        toolbar.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, backgroundColor));
        ConstraintLayout constraintLayout3 = this.clLoyaltyInfo;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clLoyaltyInfo");
            constraintLayout3 = null;
        }
        constraintLayout3.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, backgroundColor));
        AppCompatTextView appCompatTextView2 = this.tvTotalCashbackPoints;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTotalCashbackPoints");
            appCompatTextView2 = null;
        }
        appCompatTextView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, backArrowColor));
        ImageView imageView = this.icBackArrow;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("icBackArrow");
            imageView = null;
        }
        imageView.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(this, backArrowColor));
        AppCompatTextView appCompatTextView3 = this.tvTotalCashbackPointsAmount;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTotalCashbackPointsAmount");
            appCompatTextView3 = null;
        }
        appCompatTextView3.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, textColor));
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(this), "https://assetscdn1.paytm.com/images/catalog/product/T/TI/TICPIHU-TRAVELSPIHU129268590E273A/1277507205.png", null, 2, null);
        AppCompatImageView appCompatImageView = this.ivCoinsLogo;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCoinsLogo");
            appCompatImageView = null;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i, appCompatImageView, null, 2, null);
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i2 = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(this), loyaltyTierLogo, null, 2, null);
        AppCompatImageView appCompatImageView2 = this.ivLoyaltyTierLogo;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLoyaltyTierLogo");
            appCompatImageView2 = null;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i2, appCompatImageView2, null, 2, null);
        AppCompatImageView appCompatImageView3 = this.ivLoyaltyTierLogo;
        if (appCompatImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLoyaltyTierLogo");
            appCompatImageView3 = null;
        }
        appCompatImageView3.setVisibility(0);
        AppCompatTextView appCompatTextView4 = this.tvTotalCashbackPoints;
        if (appCompatTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTotalCashbackPoints");
            appCompatTextView4 = null;
        }
        appCompatTextView4.setText(getString(Mp.HicDZW.total_cashback_points));
        AppCompatTextView appCompatTextView5 = this.tvLoyaltyTierPoints;
        if (appCompatTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLoyaltyTierPoints");
            appCompatTextView5 = null;
        }
        appCompatTextView5.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, textColor));
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i3 = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(this), rVVCuD("4"), null, 2, null);
        AppCompatImageView appCompatImageView4 = this.ivLoyaltyCoinIcon;
        if (appCompatImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLoyaltyCoinIcon");
            appCompatImageView4 = null;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i3, appCompatImageView4, null, 2, null);
    }

    public final void lMYBjm1Z() {
        LottieAnimationView lottieAnimationView = this.loaderCenter;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loaderCenter");
            lottieAnimationView = null;
        }
        showLoader(lottieAnimationView, Boolean.FALSE);
    }

    @Override // net.one97.paytm.coins.adapter.LNd998w.InterfaceC1603LNd998w
    public void n84TFkA9(int position, p653vc.N1vNRFSd transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        p592tc.JQAVH jqavh = new p592tc.JQAVH();
        Bundle bundle = new Bundle();
        bundle.putSerializable("loyalty_model_key", transaction);
        jqavh.setArguments(bundle);
        jqavh.show(getSupportFragmentManager(), "Transaction Details Bottomsheet");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new AAnYcst(null), 2, null);
    }

    public final void nQhc4EwB(String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        TextView textView = null;
        if (this.userType.length() == 0 || !ArraysKt.contains(this.loyaltyTierList, this.userType)) {
            TextView textView2 = this.tvPaytmBalanceAvailableCoins;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPaytmBalanceAvailableCoins");
            } else {
                textView = textView2;
            }
            textView.setText(getString(Mp.HicDZW.available_points, p682wc.LNd998w.eszJ2B0a(Double.parseDouble(price))));
            return;
        }
        AppCompatTextView appCompatTextView = this.tvTotalCashbackPointsAmount;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTotalCashbackPointsAmount");
            appCompatTextView = null;
        }
        appCompatTextView.setText(p682wc.LNd998w.eszJ2B0a(Double.parseDouble(price)));
        AppCompatTextView appCompatTextView2 = this.tvLoyaltyTierPoints;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLoyaltyTierPoints");
        } else {
            textView = appCompatTextView2;
        }
        textView.setText(p682wc.LNd998w.eszJ2B0a(Double.parseDouble(price)));
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 3) {
            if (requestCode == 1000 && p497q7.Lx1jI.eGN7m5(this)) {
                iKLSkMU1();
                return;
            }
            return;
        }
        if (resultCode != -1) {
            if (resultCode != 0) {
                return;
            }
            finish();
            return;
        }
        iKLSkMU1();
        utI2b6();
        RecyclerView recyclerView = this.rvPassbookEntries;
        NestedScrollView nestedScrollView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPassbookEntries");
            recyclerView = null;
        }
        recyclerView.setVisibility(0);
        NestedScrollView nestedScrollView2 = this.nestedScrollTryAgain;
        if (nestedScrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollTryAgain");
        } else {
            nestedScrollView = nestedScrollView2;
        }
        nestedScrollView.setVisibility(4);
        this.isSessionTimeOutShown = false;
    }

    @Override // net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        new wcq04.MY3jR(this).eszJ2B0a(Mp.GU39Hcg.activity_coin_passbook_landing, null, this);
        this.viewModel = (PaytmCoinsViewModel) net.one97.paytm.referral.utility.RFQ3AA8.eLbhX59K(this, PaytmCoinsViewModel.class);
    }

    @Override // net.one97.paytm.coins.adapter.LNd998w.RFQ3AA8
    public void onLoadMore() {
        PaytmCoinsViewModel paytmCoinsViewModel = this.viewModel;
        PaytmCoinsViewModel paytmCoinsViewModel2 = null;
        if (paytmCoinsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel = null;
        }
        if (paytmCoinsViewModel.lJEvO()) {
            v8p4FNN();
            PaytmCoinsViewModel paytmCoinsViewModel3 = this.viewModel;
            if (paytmCoinsViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paytmCoinsViewModel2 = paytmCoinsViewModel3;
            }
            paytmCoinsViewModel2.znIff();
        }
    }

    @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
    public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
        pShAnnp(verticalOffset);
        jbJcSKo(appBarLayout, verticalOffset);
    }

    public final boolean pJRO5() {
        return this.userType.length() > 0 && ArraysKt.contains(this.loyaltyTierList, this.userType);
    }

    public final void pLwVUFgf() {
        LottieAnimationView lottieAnimationView = this.loaderBottom;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loaderBottom");
            lottieAnimationView = null;
        }
        showLoader(lottieAnimationView, Boolean.FALSE);
    }

    public final void pShAnnp(int verticalOffset) {
        int i10 = (verticalOffset == 0 || verticalOffset >= -180) ? 8 : 0;
        View view = null;
        if (!pJRO5()) {
            TextView textView = this.tvTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            } else {
                view = textView;
            }
            view.setVisibility(i10);
            return;
        }
        AppCompatTextView appCompatTextView = this.tvLoyaltyTierPoints;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLoyaltyTierPoints");
            appCompatTextView = null;
        }
        appCompatTextView.setVisibility(i10);
        AppCompatImageView appCompatImageView = this.ivLoyaltyCoinIcon;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLoyaltyCoinIcon");
        } else {
            view = appCompatImageView;
        }
        view.setVisibility(i10);
    }

    @Override // wcq04.MY3jR.N1vNRFSd
    public void pfHToxF(View view, int resid, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (isDestroyed() || isFinishing()) {
            return;
        }
        setContentView(view);
        kbvYIwF(Mp.LNd998w.color_191e33);
        t6vEnjR();
    }

    public final void pnM8H() {
        TextView textView = null;
        if (this.userType.length() == 0 || !ArraysKt.contains(this.loyaltyTierList, this.userType)) {
            TextView textView2 = this.tvPaytmBalanceAvailableCoins;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPaytmBalanceAvailableCoins");
            } else {
                textView = textView2;
            }
            textView.setText(getString(Mp.HicDZW.available_points, "--"));
            return;
        }
        AppCompatTextView appCompatTextView = this.tvTotalCashbackPointsAmount;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTotalCashbackPointsAmount");
            appCompatTextView = null;
        }
        appCompatTextView.setText("--");
        AppCompatTextView appCompatTextView2 = this.tvLoyaltyTierPoints;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLoyaltyTierPoints");
        } else {
            textView = appCompatTextView2;
        }
        textView.setText("--");
    }

    public final void qOG2riO(final Triple points) {
        PaytmCoinsViewModel paytmCoinsViewModel = this.viewModel;
        ConstraintLayout constraintLayout = null;
        if (paytmCoinsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel = null;
        }
        final String pointsPendingText = paytmCoinsViewModel.getPointsPendingText();
        TextView textView = (TextView) findViewById(Mp.W7Cnq5.tv_redeem_coins_label);
        if (this.userType.length() != 0 && ArraysKt.contains(this.loyaltyTierList, this.userType)) {
            textView = this.tvPendingPoints;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPendingPoints");
                textView = null;
            }
            textView.setText(getString(Mp.HicDZW.points_to_be_credited_soon, pointsPendingText));
            ConstraintLayout constraintLayout2 = this.mainContainer;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainContainer");
            } else {
                constraintLayout = constraintLayout2;
            }
            constraintLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, Mp.LNd998w.cashback_color_21C179));
        } else if (textView != null) {
            textView.setText(getString(Mp.HicDZW.points_to_credited, pointsPendingText));
        }
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.coins.activity.HicDZW
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaytmCoinLandingActivity.b1ifR025(this.njNibPNp, pointsPendingText, points, view);
                }
            });
        }
    }

    public final p653vc.RFQ3AA8 rIHX3() {
        p653vc.RFQ3AA8 rfq3aa8 = this.coinsData;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        p653vc.RFQ3AA8 rfq3aa9 = new p653vc.RFQ3AA8();
        rfq3aa9.rjljd6i(getString(Mp.HicDZW.coins_closing_balance_pts));
        rfq3aa9.zPJpxWz(getString(Mp.HicDZW.coins_credit_account_type));
        rfq3aa9.qLLw0g(getString(Mp.HicDZW.coins_debit_account_type));
        rfq3aa9.q1ORKN(getString(Mp.HicDZW.coins_points_expired));
        rfq3aa9.uTIfLNK0(getString(Mp.HicDZW.jr_pc_coins_received));
        rfq3aa9.uYRSwDm(getString(Mp.HicDZW.jr_pc_coins_redeemed));
        rfq3aa9.yxejkub(getString(Mp.HicDZW.jr_pc_coins_refunded));
        rfq3aa9.oZ7qYn(fc6oya3h.RFQ3AA8.osx7Pl0E(this, Mp.XbU7b.cashback_ic_points_blue_star));
        return rfq3aa9;
    }

    public final String rVVCuD(String tier) {
        HashMap<String, String> loyaltyTierImage;
        try {
            p653vc.XbU7b xbU7b = (p653vc.XbU7b) new GsonBuilder().create().fromJson(Tp.N1vNRFSd.eszJ2B0a.kOOHmYh(), new TypeToken<p653vc.XbU7b>() { // from class: net.one97.paytm.coins.activity.PaytmCoinLandingActivity$getLoyaltyImageData$1
            }.getType());
            this.loyaltyTierImageData = xbU7b;
            String str = null;
            String baseUrl = xbU7b != null ? xbU7b.getBaseUrl() : null;
            p653vc.XbU7b xbU7b2 = this.loyaltyTierImageData;
            if (xbU7b2 != null && (loyaltyTierImage = xbU7b2.getLoyaltyTierImage()) != null) {
                str = loyaltyTierImage.get(tier);
            }
            return baseUrl + str;
        } catch (Exception unused) {
            return "";
        }
    }

    public void showLoader(LottieAnimationView lottieAnimationView, Boolean bool) {
        p682wc.MY3jR.C2315MY3jR.eszJ2B0a(this, lottieAnimationView, bool);
    }

    public final void t6vEnjR() {
        initUI();
        jLPNJQ();
        ((AppBarLayout) findViewById(Mp.W7Cnq5.appbar)).zDWsfFRp(this);
        RecyclerView recyclerView = this.rvPassbookEntries;
        PaytmCoinsViewModel paytmCoinsViewModel = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPassbookEntries");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        v5dmPkk();
        this.coinsData = rIHX3();
        PaytmCoinsViewModel paytmCoinsViewModel2 = this.viewModel;
        if (paytmCoinsViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel2 = null;
        }
        paytmCoinsViewModel2.getLoyatyPointsList().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.coins.activity.MY3jR
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                PaytmCoinLandingActivity.fuOP47Cb(this.njNibPNp, (ArrayList) obj);
            }
        });
        utI2b6();
        RecyclerView recyclerView2 = this.rvPassbookEntries;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPassbookEntries");
            recyclerView2 = null;
        }
        d2pAT(this, recyclerView2);
        PaytmCoinsViewModel paytmCoinsViewModel3 = this.viewModel;
        if (paytmCoinsViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel3 = null;
        }
        paytmCoinsViewModel3.getBalanceApiModel().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.coins.activity.AAnYcst
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                PaytmCoinLandingActivity.rpQQ1bZ(this.njNibPNp, (CheckBalanceApiModel) obj);
            }
        });
        iKLSkMU1();
        dUMDR3();
        PaytmCoinsViewModel paytmCoinsViewModel4 = this.viewModel;
        if (paytmCoinsViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel4 = null;
        }
        paytmCoinsViewModel4.getPassBookFailureError().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.coins.activity.RFQ3AA8
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                PaytmCoinLandingActivity.j22Ow9vN(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        });
        PaytmCoinsViewModel paytmCoinsViewModel5 = this.viewModel;
        if (paytmCoinsViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel5 = null;
        }
        paytmCoinsViewModel5.getCheckBalanceFailureError().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.coins.activity.LNd998w
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                PaytmCoinLandingActivity.e6J7pX(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        });
        PaytmCoinsViewModel paytmCoinsViewModel6 = this.viewModel;
        if (paytmCoinsViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel6 = null;
        }
        paytmCoinsViewModel6.getNetworkCustomError().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.coins.activity.N1vNRFSd
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                PaytmCoinLandingActivity.fUgw8K(this.njNibPNp, (NetworkCustomError) obj);
            }
        });
        PaytmCoinsViewModel paytmCoinsViewModel7 = this.viewModel;
        if (paytmCoinsViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paytmCoinsViewModel = paytmCoinsViewModel7;
        }
        paytmCoinsViewModel.getCreditPointsSuccess().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.coins.activity.XbU7b
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                PaytmCoinLandingActivity.vuQglJb(this.njNibPNp, obj);
            }
        });
    }

    public final void utI2b6() {
        xcLzV();
        PaytmCoinsViewModel paytmCoinsViewModel = this.viewModel;
        if (paytmCoinsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel = null;
        }
        paytmCoinsViewModel.znIff();
    }

    public final void v5dmPkk() {
        RecyclerView recyclerView = this.rvPassbookEntries;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPassbookEntries");
            recyclerView = null;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(recyclerView.getContext());
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new RFQ3AA8(layoutInflaterFrom, null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new LNd998w(layoutInflaterFrom, null), 3, null);
    }

    public final void v8p4FNN() {
        LottieAnimationView lottieAnimationView = this.loaderBottom;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loaderBottom");
            lottieAnimationView = null;
        }
        showLoader(lottieAnimationView, Boolean.TRUE);
    }

    public final void wF4dOnYr(String points, boolean isNext) {
        Intent intent = new Intent(this, (Class<?>) PaytmCoinPendingListActivity.class);
        PaytmCoinsViewModel paytmCoinsViewModel = this.viewModel;
        PaytmCoinsViewModel paytmCoinsViewModel2 = null;
        if (paytmCoinsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel = null;
        }
        ArrayList loyaltyPendingList = paytmCoinsViewModel.getLoyaltyPendingList();
        if (loyaltyPendingList == null || loyaltyPendingList.size() <= 0) {
            return;
        }
        String json = new Gson().toJson(loyaltyPendingList);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        intent.putExtra("loyalty_model_key_list", json);
        intent.putExtra("pending_points", points);
        PaytmCoinsViewModel paytmCoinsViewModel3 = this.viewModel;
        if (paytmCoinsViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paytmCoinsViewModel3 = null;
        }
        Long beforeTime = paytmCoinsViewModel3.getBeforeTime();
        if (beforeTime != null) {
            intent.putExtra("before_time", beforeTime.longValue());
        }
        PaytmCoinsViewModel paytmCoinsViewModel4 = this.viewModel;
        if (paytmCoinsViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paytmCoinsViewModel2 = paytmCoinsViewModel4;
        }
        String excludedId = paytmCoinsViewModel2.getExcludedId();
        if (excludedId != null) {
            intent.putExtra("excludedId", excludedId);
        }
        intent.putExtra("isNextForPending", isNext);
        startActivity(intent);
    }

    public final void xcLzV() {
        LottieAnimationView lottieAnimationView = this.loaderCenter;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loaderCenter");
            lottieAnimationView = null;
        }
        showLoader(lottieAnimationView, Boolean.TRUE);
    }

    public static final void uvpAZ() {
    }
}
