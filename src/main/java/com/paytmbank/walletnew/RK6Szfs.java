package com.paytmbank.walletnew;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity;
import com.paytmbank.walletnew.passbook.transactionDetail.RecentTransactionsActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.InteractiveScrollView;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.ExtendedTxnInfo;
import net.one97.storefront.utils.SFConstants;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J#\u0010\u000f\u001a\u00020\u00052\n\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J-\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\r¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0005H\u0002¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010\u0004R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0018\u00106\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00101R\u0018\u00108\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00101R\u0018\u0010:\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00101R\u0018\u0010<\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00101R\u0018\u0010>\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00101R\u0018\u0010@\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00101R\u0018\u0010B\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00101R\u0018\u0010D\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00101R\u0018\u0010F\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u00101R\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u00101R\u0018\u0010N\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00101R\u0018\u0010P\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010IR\u0018\u0010R\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010IR\u0018\u0010T\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u00101R\u0018\u0010V\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u00101R\u0018\u0010X\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u00101R\u0018\u0010Z\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u00101R\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010h\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010eR\u0018\u0010j\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010IR\u0018\u0010l\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010IR\u0018\u0010n\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010IR\u0018\u0010r\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010x\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010uR\u0018\u0010z\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010uR\u0018\u0010|\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u00101R\u0018\u0010~\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u00101R\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u00101R\u001a\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0086\u0001\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010uR\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008c\u0001R\u001b\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008c\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u008c\u0001R\u001b\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u008c\u0001R\u001b\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u008c\u0001R\u001b\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u008c\u0001R\u001a\u0010\u009b\u0001\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010uR\u001a\u0010\u009d\u0001\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010uR\u001a\u0010\u009f\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009e\u0001\u00101R\u001a\u0010¡\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0001\u00101R\u001a\u0010£\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¢\u0001\u00101R\u001a\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0016\u0010§\u0001\u001a\u00020_8\u0002X\u0082D¢\u0006\u0007\n\u0005\b¦\u0001\u0010aR\u001a\u0010©\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¨\u0001\u00101R\u0018\u0010\u00ad\u0001\u001a\u00030ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001a\u0010±\u0001\u001a\u00030®\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0018\u0010³\u0001\u001a\u00030®\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b²\u0001\u0010°\u0001R\u0018\u0010µ\u0001\u001a\u00030®\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b´\u0001\u0010°\u0001R\u0018\u0010¹\u0001\u001a\u00030¶\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001¨\u0006º\u0001"}, d2 = {"Lcom/paytmbank/walletnew/RK6Szfs;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "<init>", "()V", "", "k1LND7E1", "lF33E", "oXxpXY", "tGEOvI2", "Lnet/one97/paytm/common/entity/ExtendedTxnInfo;", "Lcom/paytmbank/walletnew/walletlibalias/WalletExtendedTxnInfo;", p497q7.SFMiYa.COUNTLY_EVENT_KEY_TRANSACTION, "", "isToShowAmount", "awwDYus", "(Lnet/one97/paytm/common/entity/ExtendedTxnInfo;Z)V", "dxmdhl6", "catQJwg", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "mEx3H", "()Z", "Landroid/graphics/Bitmap;", "kizXFy", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "onPause", "oBgel", "ncaY0ovd", "yhZm6", "zQo6G", "fNlKEW8", "zECWbFJ", "Landroid/widget/TextView;", "njNibPNp", "Landroid/widget/TextView;", "mTxt1Tv", "vo5p9AUA", "mTxt2Tv", "gmzPK", "mTxt3Tv", "zYD7SXW6", "mTxt4Tv", "xINpNt2d", "mTxt5Tv", "fdmP9GD", "mTxt6Tv", "vskcqLTQ", "mTxt7Tv", "pz7TsV", "mTxt8Tv", "dNE3s", "mStatusTv", "i2VlO", "mAmountTv", "zigsCJW", "mDateTimeTv", "Landroid/widget/ImageView;", "ca3iT", "Landroid/widget/ImageView;", "mStatusImv", "bBHqyf", "mTitle1Tv", "xnFvJEz", "imv1txt", "cOkM2", "mImv1", "sRtu3PUY", "mImv2", "ytgMq", "mTitle2Tv", "lw3QOa", "repeatTextView", "qLTwSRg", "mNeedHelpTv", "kEFka3", "mRepeatPaymentTv", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "nhkrxQ", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "mTransactionInstance", "", "gzG2nSGx", "Ljava/lang/String;", "mTabName", "Landroid/widget/LinearLayout;", "aunfN", "Landroid/widget/LinearLayout;", "mTransactionDetailLayout", "lxTJQA", "mPendingTransactionStateLl", "c7YX1WU9", "mInfoTick1Imv", "unpHX", "mInfoTick2Imv", "jac3rpKK", "mInfoTick3Imv", "Lcom/paytmbank/walletnew/passbook/utility/InteractiveScrollView;", "egwiL", "Lcom/paytmbank/walletnew/passbook/utility/InteractiveScrollView;", "mScrollView", "Landroid/widget/RelativeLayout;", "hPPIn", "Landroid/widget/RelativeLayout;", "mNeedHelpRl", "tEbMphw", "mRecentTransactionRl", "vzUOf", "mRepeatPaymentRl", "tsE7SX", "mRecentTransactionTv", "rNBr2J6", "tvClosingBalance", "gWHlGdCk", "deviderClosingBalance", "", "mmRtg", "I", "mSubWalletType", "iAc5tE", "topHeader", "Lcom/airbnb/lottie/LottieAnimationView;", "jjhZYMmG", "Lcom/airbnb/lottie/LottieAnimationView;", "themeAnimation", "xDFeab8G", "Landroid/view/View;", "separatorView", "kTQyJgB", "separatorView2", "qfNLGfG", "view1", "iKLSkMU1", "view2", "pl7gz", "view3", "dUMDR3", "view4", "utI2b6", "bottomView", "qIFPdAS", "relativeLayoutPaytmWalletInfo", "rIHX3", "sentReceivedInfo", "rVVCuD", "tvTtfBackIcon", "jG3Kcwxd", "tvTtfShareIcon", "pLwVUFgf", "rupeeIcon", "x7Pg0Y", "Landroid/content/Context;", "lMYBjm1Z", "colorString", "fhDfH", "mTagTv", "Ljava/util/concurrent/atomic/AtomicBoolean;", "xKNXp", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isSharing", "", "w8CBmK", "J", "lastShareTap", "yTL1Gt", "TAP_DEBOUNCE_MS", "cYUiV", "START_DELAY_MS", "Ljava/lang/Runnable;", "v89owQ", "Ljava/lang/Runnable;", "shareScreenRunnable", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RK6Szfs extends W8ZYB {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public LinearLayout mTransactionDetailLayout;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public TextView mTitle1Tv;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public ImageView mInfoTick1Imv;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public ImageView mImv1;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ImageView mStatusImv;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView mStatusTv;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public View view4;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public InteractiveScrollView mScrollView;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView mTxt6Tv;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public TextView mTagTv;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public TextView deviderClosingBalance;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView mTxt3Tv;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public String mTabName;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public RelativeLayout mNeedHelpRl;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public TextView mAmountTv;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public RelativeLayout topHeader;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public View view2;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public TextView tvTtfShareIcon;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public ImageView mInfoTick3Imv;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public LottieAnimationView themeAnimation;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public TextView mRepeatPaymentTv;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public View separatorView2;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public TextView repeatTextView;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public LinearLayout mPendingTransactionStateLl;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public int mSubWalletType;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public PBCJRTransaction mTransactionInstance;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public TextView mTxt1Tv;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public TextView rupeeIcon;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public View view3;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView mTxt8Tv;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public RelativeLayout relativeLayoutPaytmWalletInfo;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public TextView mNeedHelpTv;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public View view1;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public RelativeLayout sentReceivedInfo;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public TextView tvClosingBalance;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public TextView tvTtfBackIcon;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public ImageView mImv2;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public RelativeLayout mRecentTransactionRl;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public TextView mRecentTransactionTv;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public ImageView mInfoTick2Imv;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public View bottomView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextView mTxt2Tv;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView mTxt7Tv;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public RelativeLayout mRepeatPaymentRl;

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public long lastShareTap;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public Context context;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public View separatorView;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView mTxt5Tv;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public TextView imv1txt;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public TextView mTitle2Tv;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView mTxt4Tv;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView mDateTimeTv;

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public final String colorString = "#000000";

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public final AtomicBoolean isSharing = new AtomicBoolean(false);

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public final long TAP_DEBOUNCE_MS = 2000;

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public final long START_DELAY_MS = 200;

    /* JADX INFO: renamed from: v89owQ, reason: from kotlin metadata */
    public final Runnable shareScreenRunnable = new Runnable() { // from class: com.paytmbank.walletnew.ZCzuqC
        @Override // java.lang.Runnable
        public final void run() {
            RK6Szfs.oTNo2(this.njNibPNp);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            ImageView imageView;
            if (bitmap == null || (imageView = RK6Szfs.this.mImv1) == null) {
                return;
            }
            imageView.setImageBitmap(bitmap);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            ImageView imageView = RK6Szfs.this.mImv1;
            Intrinsics.checkNotNull(imageView);
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), Integer.valueOf(VxC6IxVA.wallet_pass_ic_default_user), null, 2, null), RK6Szfs.this.mImv1, null, 2, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2877a;

        public MY3jR(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RK6Szfs.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f2877a;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j10 = RK6Szfs.this.START_DELAY_MS;
                    this.f2877a = 1;
                    if (kotlinx.coroutines.VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (RK6Szfs.this.isAdded()) {
                    View view = RK6Szfs.this.getView();
                    if ((view != null ? view.getWindowToken() : null) != null) {
                        RK6Szfs.this.dxmdhl6();
                        RK6Szfs.this.isSharing.set(false);
                        return Unit.INSTANCE;
                    }
                }
                Unit unit = Unit.INSTANCE;
                RK6Szfs.this.isSharing.set(false);
                return unit;
            } catch (Throwable th2) {
                RK6Szfs.this.isSharing.set(false);
                throw th2;
            }
        }
    }

    private final void awwDYus(ExtendedTxnInfo transactions, boolean isToShowAmount) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(UpCEL.wallet_pass_transaction_breakups_layout, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        LinearLayout linearLayout = this.mTransactionDetailLayout;
        if (linearLayout != null) {
            linearLayout.addView(viewInflate);
        }
        View viewFindViewById = viewInflate.findViewById(IN53Wicu.transaction_type_name_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        int value = PassbookType.GIFT_VOUCHER.getValue();
        String subWalletType = transactions.getSubWalletType();
        Intrinsics.checkNotNullExpressionValue(subWalletType, "getSubWalletType(...)");
        if (value == Integer.parseInt(subWalletType)) {
            textView.setText(String.format(getString(KOcix7AQ.wallet_passbook_gv_id), transactions.getDisplayName(), transactions.getWalletId()));
        } else {
            textView.setText(transactions.getDisplayName());
        }
        textView.setTextColor(Color.parseColor(this.colorString));
        View viewFindViewById2 = viewInflate.findViewById(IN53Wicu.amount_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        if (!isToShowAmount) {
            textView2.setVisibility(8);
            return;
        }
        textView2.setVisibility(0);
        try {
            textView2.setText(String.format(getString(KOcix7AQ.wallet_passbook_rupee), p497q7.Lx1jI.wtGiK9b(transactions.getAmount())));
        } catch (NumberFormatException unused) {
            textView2.setText(String.format(getString(KOcix7AQ.wallet_passbook_rupee), String.valueOf(transactions.getAmount())));
        }
    }

    public static final void bPMWP(RK6Szfs rK6Szfs, View view) {
        rK6Szfs.lF33E();
    }

    public static final void cHqesYC(RK6Szfs rK6Szfs, View view) {
        rK6Szfs.fNlKEW8();
    }

    private final void catQJwg() {
        String strZDWsfFRp;
        RelativeLayout relativeLayout = this.mRecentTransactionRl;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        RelativeLayout relativeLayout2 = this.mRecentTransactionRl;
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.DRzC8y
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RK6Szfs.nZA6mbkU(this.njNibPNp, view);
                }
            });
        }
        Context context = getContext();
        if (context != null) {
            IY86dI iY86dI = IY86dI.eszJ2B0a;
            PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
            Intrinsics.checkNotNull(pBCJRTransaction);
            strZDWsfFRp = iY86dI.zDWsfFRp(context, pBCJRTransaction);
        } else {
            strZDWsfFRp = null;
        }
        TextView textView = this.mRecentTransactionTv;
        if (textView != null) {
            textView.setText(strZDWsfFRp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dxmdhl6() {
        if (isAdded() && getActivity() != null && (getActivity() instanceof PassbookTransactionDetailsActivity)) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity");
            ((PassbookTransactionDetailsActivity) activity).nimiGA(this.shareScreenRunnable);
        }
    }

    public static final void eYV4OT(RK6Szfs rK6Szfs, View view) {
        FragmentActivity activity;
        if (!rK6Szfs.isAdded() || (activity = rK6Szfs.getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    public static final void k5jtefQd(RK6Szfs rK6Szfs, View view) {
        IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
        Context contextRequireContext = rK6Szfs.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        PBCJRTransaction pBCJRTransaction = rK6Szfs.mTransactionInstance;
        String mTxnAmount = pBCJRTransaction != null ? pBCJRTransaction.getMTxnAmount() : null;
        PBCJRTransaction pBCJRTransaction2 = rK6Szfs.mTransactionInstance;
        String mTxnTo = pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnTo() : null;
        PBCJRTransaction pBCJRTransaction3 = rK6Szfs.mTransactionInstance;
        addMoneyListener.handleDeepLink(contextRequireContext, "paytmmp://bank-moneytransfer?am=" + mTxnAmount + "&pyPh=" + mTxnTo + "&payee=" + (pBCJRTransaction3 != null ? pBCJRTransaction3.getMTxnDesc1() : null), null);
    }

    public static final void nZA6mbkU(RK6Szfs rK6Szfs, View view) {
        Intent intent = new Intent(rK6Szfs.context, (Class<?>) RecentTransactionsActivity.class);
        intent.putExtra("data", rK6Szfs.mTransactionInstance);
        rK6Szfs.startActivity(intent);
        if (rK6Szfs.mSubWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
            F2eIDhA8.zDWsfFRp(rK6Szfs.getContext(), "gift_voucher", "gv_added_recent_link_clicked", null, null, null, "/passbook/gift-voucher", "WALLET");
        }
    }

    public static final void oTNo2(RK6Szfs rK6Szfs) {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.SUBJECT", "");
            intent.putExtra("android.intent.extra.TEXT", "");
            Bitmap bitmapKizXFy = rK6Szfs.kizXFy(rK6Szfs.getView());
            if (bitmapKizXFy != null && rK6Szfs.getContext() != null) {
                Context contextRequireContext = rK6Szfs.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                Uri uriFromBitmapLegacyOrQ = PassbookAppUtils.getUriFromBitmapLegacyOrQ(contextRequireContext, bitmapKizXFy);
                if (uriFromBitmapLegacyOrQ == null) {
                    return;
                }
                intent.putExtra("android.intent.extra.STREAM", uriFromBitmapLegacyOrQ);
                Intent intentCreateChooser = Intent.createChooser(intent, rK6Szfs.getString(KOcix7AQ.wallet_passbook_post_payment_share_title));
                Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "createChooser(...)");
                PackageManager packageManager = rK6Szfs.requireContext().getPackageManager();
                Intrinsics.checkNotNull(packageManager);
                if (intentCreateChooser.resolveActivity(packageManager) != null) {
                    rK6Szfs.startActivity(intentCreateChooser);
                } else {
                    Toast.makeText(rK6Szfs.getActivity(), rK6Szfs.getString(KOcix7AQ.wallet_passbook_no_app_found), 1).show();
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x019e A[EDGE_INSN: B:64:0x019e->B:65:0x019f BREAK  A[LOOP:0: B:41:0x0105->B:63:0x019b]] */
    private final void oXxpXY() {
        String str;
        PBCJRTransaction pBCJRTransaction;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo;
        ExtendedTxnInfo extendedTxnInfo2;
        String subWalletType;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo3;
        ExtendedTxnInfo extendedTxnInfo4;
        if (getContext() == null || this.mTransactionInstance == null) {
            return;
        }
        tGEOvI2();
        String string = getString(KOcix7AQ.wallet_passbook_closing_balance_rs);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
        Intrinsics.checkNotNull(pBCJRTransaction2);
        String mTxnStatus = pBCJRTransaction2.getMTxnStatus();
        if (StringsKt.equals("SUCCESS", mTxnStatus, true)) {
            ImageView imageView = this.mStatusImv;
            Intrinsics.checkNotNull(imageView);
            imageView.setImageResource(VxC6IxVA.wallet_success_themed);
            ImageView imageView2 = this.mStatusImv;
            Intrinsics.checkNotNull(imageView2);
            imageView2.setVisibility(8);
        } else if (StringsKt.equals("PENDING", mTxnStatus, true)) {
            ImageView imageView3 = this.mStatusImv;
            Intrinsics.checkNotNull(imageView3);
            imageView3.setImageResource(VxC6IxVA.wallet_pending_themed);
        } else {
            ImageView imageView4 = this.mStatusImv;
            Intrinsics.checkNotNull(imageView4);
            imageView4.setImageResource(VxC6IxVA.wallet_failed_themed);
        }
        PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
        p497q7.Lx1jI.ovlLw(PassbookTransactionDetailsActivity.INSTANCE.eLbhX59K(pBCJRTransaction3 != null ? pBCJRTransaction3.getMTxnAmount() : null), this.mAmountTv);
        TextView textView = this.mDateTimeTv;
        if (textView != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity");
            textView.setText(((PassbookTransactionDetailsActivity) activity).z4RQA(this.mTransactionInstance));
        }
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        if ((pBCJRTransaction4 != null ? pBCJRTransaction4.getTagInfo() : null) != null) {
            PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
            Intrinsics.checkNotNull(pBCJRTransaction5);
            PBCJRTransaction.MY3jR tagInfo = pBCJRTransaction5.getTagInfo();
            Intrinsics.checkNotNull(tagInfo);
            if (!TextUtils.isEmpty(tagInfo.getTag())) {
                TextView textView2 = this.mTagTv;
                if (textView2 != null) {
                    PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction6);
                    PBCJRTransaction.MY3jR tagInfo2 = pBCJRTransaction6.getTagInfo();
                    Intrinsics.checkNotNull(tagInfo2);
                    textView2.setText(tagInfo2.getTag());
                }
                TextView textView3 = this.mTagTv;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
            }
        }
        boolean zRJCQt16 = NaInibRC.rjljd6i().rJCQt16();
        PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
        Intrinsics.checkNotNull(pBCJRTransaction7);
        if (pBCJRTransaction7.getExtendedTxnInfo() == null) {
            str = null;
            break;
        }
        PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
        Intrinsics.checkNotNull(pBCJRTransaction8);
        ArrayList<ExtendedTxnInfo> extendedTxnInfo5 = pBCJRTransaction8.getExtendedTxnInfo();
        Intrinsics.checkNotNull(extendedTxnInfo5);
        if (extendedTxnInfo5.size() > 0 && zRJCQt16) {
            PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
            Intrinsics.checkNotNull(pBCJRTransaction9);
            ArrayList<ExtendedTxnInfo> extendedTxnInfo6 = pBCJRTransaction9.getExtendedTxnInfo();
            Intrinsics.checkNotNull(extendedTxnInfo6);
            int size = extendedTxnInfo6.size();
            int i10 = 0;
            while (true) {
                if (i10 < size) {
                    PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
                    if (!TextUtils.isEmpty((pBCJRTransaction10 == null || (extendedTxnInfo3 = pBCJRTransaction10.getExtendedTxnInfo()) == null || (extendedTxnInfo4 = extendedTxnInfo3.get(i10)) == null) ? null : extendedTxnInfo4.getClosingBalance()) && (pBCJRTransaction = this.mTransactionInstance) != null && (extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo()) != null && (extendedTxnInfo2 = extendedTxnInfo.get(i10)) != null && (subWalletType = extendedTxnInfo2.getSubWalletType()) != null && this.mSubWalletType == Integer.parseInt(subWalletType)) {
                        PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
                        Intrinsics.checkNotNull(pBCJRTransaction11);
                        ArrayList<ExtendedTxnInfo> extendedTxnInfo7 = pBCJRTransaction11.getExtendedTxnInfo();
                        Intrinsics.checkNotNull(extendedTxnInfo7);
                        ExtendedTxnInfo extendedTxnInfo8 = extendedTxnInfo7.get(i10);
                        Intrinsics.checkNotNull(extendedTxnInfo8);
                        String closingBalance = extendedTxnInfo8.getClosingBalance();
                        Intrinsics.checkNotNullExpressionValue(closingBalance, "getClosingBalance(...)");
                        DecimalFormat decimalFormat = new DecimalFormat(F2eIDhA8.aXYSYCVY(Double.parseDouble(closingBalance)), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
                        PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
                        Intrinsics.checkNotNull(pBCJRTransaction12);
                        ArrayList<ExtendedTxnInfo> extendedTxnInfo9 = pBCJRTransaction12.getExtendedTxnInfo();
                        Intrinsics.checkNotNull(extendedTxnInfo9);
                        ExtendedTxnInfo extendedTxnInfo10 = extendedTxnInfo9.get(i10);
                        Intrinsics.checkNotNull(extendedTxnInfo10);
                        String closingBalance2 = extendedTxnInfo10.getClosingBalance();
                        Intrinsics.checkNotNullExpressionValue(closingBalance2, "getClosingBalance(...)");
                        str = decimalFormat.format(Double.parseDouble(closingBalance2));
                        break;
                    }
                    i10++;
                } else {
                    str = null;
                    break;
                }
            }
        } else {
            str = null;
            break;
        }
        if (!zRJCQt16 || this.mSubWalletType == -1) {
            TextView textView4 = this.tvClosingBalance;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            TextView textView5 = this.deviderClosingBalance;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
        } else {
            TextView textView6 = this.tvClosingBalance;
            if (textView6 != null) {
                textView6.setVisibility(0);
            }
            TextView textView7 = this.deviderClosingBalance;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
            if (TextUtils.isEmpty(str)) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format(string, Arrays.copyOf(new Object[]{"--.--"}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                TextView textView8 = this.tvClosingBalance;
                if (textView8 != null) {
                    textView8.setText(str2);
                }
            } else {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str3 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                TextView textView9 = this.tvClosingBalance;
                if (textView9 != null) {
                    textView9.setText(str3);
                }
            }
        }
        PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
        Intrinsics.checkNotNull(pBCJRTransaction13);
        String mType = pBCJRTransaction13.getMType();
        if (StringsKt.equals("69", mType, true)) {
            PBCJRTransaction pBCJRTransaction14 = this.mTransactionInstance;
            if (StringsKt.equals("CR", pBCJRTransaction14 != null ? pBCJRTransaction14.getMTxnType() : null, true)) {
                oBgel();
            } else {
                zECWbFJ();
            }
        } else if (StringsKt.equals("5", mType, true)) {
            zQo6G();
        } else if (StringsKt.equals("29", mType, true)) {
            yhZm6();
        } else if (StringsKt.equals("11", mType, true)) {
            ncaY0ovd();
        }
        catQJwg();
    }

    public static final void rVUZ0kT(RK6Szfs rK6Szfs) {
        if (rK6Szfs.getActivity() == null || !(rK6Szfs.getActivity() instanceof PassbookTransactionDetailsActivity)) {
            return;
        }
        FragmentActivity activity = rK6Szfs.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity");
        ((PassbookTransactionDetailsActivity) activity).hideLoader();
    }

    private final void tGEOvI2() {
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        String mNarration2 = null;
        if (TextUtils.isEmpty(pBCJRTransaction != null ? pBCJRTransaction.getMNarration2() : null)) {
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            mNarration2 = StringsKt.equals("CR", pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnType() : null, true) ? getString(KOcix7AQ.wallet_passbook_money_received) : getString(KOcix7AQ.wallet_passbook_money_sent);
        } else {
            PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
            if (pBCJRTransaction3 != null) {
                mNarration2 = pBCJRTransaction3.getMNarration2();
            }
        }
        TextView textView = this.mStatusTv;
        if (textView != null) {
            textView.setText(mNarration2);
        }
    }

    public final void fNlKEW8() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM("passbook_p2p_debounce_time", "2000");
        Long lValueOf = stringFromGTM != null ? Long.valueOf(Long.parseLong(stringFromGTM)) : null;
        long j10 = jCurrentTimeMillis - this.lastShareTap;
        Intrinsics.checkNotNull(lValueOf);
        if (j10 < lValueOf.longValue()) {
            return;
        }
        this.lastShareTap = jCurrentTimeMillis;
        if (this.isSharing.compareAndSet(false, true)) {
            androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new MY3jR(null), 3, null);
        }
    }

    public final Bitmap kizXFy(View view) {
        if (view == null) {
            return null;
        }
        TextView textView = this.deviderClosingBalance;
        Integer numValueOf = textView != null ? Integer.valueOf(textView.getVisibility()) : null;
        TextView textView2 = this.deviderClosingBalance;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.tvClosingBalance;
        Integer numValueOf2 = textView3 != null ? Integer.valueOf(textView3.getVisibility()) : null;
        TextView textView4 = this.tvClosingBalance;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        int i10 = IN53Wicu.share_imv;
        int visibility = view.findViewById(i10).getVisibility();
        view.findViewById(i10).setVisibility(8);
        int i11 = IN53Wicu.bottom_btn_ll;
        int visibility2 = view.findViewById(i11).getVisibility();
        view.findViewById(i11).setVisibility(8);
        int i12 = IN53Wicu.back_arrow_imv;
        int visibility3 = view.findViewById(i12).getVisibility();
        view.findViewById(i12).setVisibility(8);
        RelativeLayout relativeLayout = this.mRecentTransactionRl;
        Integer numValueOf3 = relativeLayout != null ? Integer.valueOf(relativeLayout.getVisibility()) : null;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCreateBitmap));
        view.findViewById(i10).setVisibility(visibility);
        view.findViewById(i11).setVisibility(visibility2);
        view.findViewById(i12).setVisibility(visibility3);
        RelativeLayout relativeLayout2 = this.mRecentTransactionRl;
        if (relativeLayout2 != null) {
            Intrinsics.checkNotNull(numValueOf3);
            relativeLayout2.setVisibility(numValueOf3.intValue());
        }
        TextView textView5 = this.deviderClosingBalance;
        if (textView5 != null) {
            Intrinsics.checkNotNull(numValueOf);
            textView5.setVisibility(numValueOf.intValue());
        }
        TextView textView6 = this.tvClosingBalance;
        if (textView6 != null) {
            Intrinsics.checkNotNull(numValueOf2);
            textView6.setVisibility(numValueOf2.intValue());
        }
        if (getActivity() != null && (getActivity() instanceof PassbookTransactionDetailsActivity)) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity");
            ((PassbookTransactionDetailsActivity) activity).hideLoader();
        }
        return bitmapCreateBitmap;
    }

    public final boolean mEx3H() {
        String strANB31q = p497q7.Lx1jI.aNB31q(this.context);
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_IS_P2P_SUPPORTED_VERSION, AddMoneyGTMConstants.AM_ENC_FETCH_USER_DEFAULT_VERSION);
        CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
        Intrinsics.checkNotNull(strANB31q);
        return cJRWalletUtility.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q);
    }

    public final void ncaY0ovd() {
        if (getContext() == null) {
            return;
        }
        TextView textView = this.mRepeatPaymentTv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        if (StringsKt.equals(CJRConstants.STATUS_REFUND_BACK, pBCJRTransaction != null ? pBCJRTransaction.getMTxnStatus() : null, true)) {
            ImageView imageView = this.mStatusImv;
            Intrinsics.checkNotNull(imageView);
            imageView.setImageResource(VxC6IxVA.wallet_failed_themed);
        }
        TextView textView2 = this.mTitle1Tv;
        if (textView2 != null) {
            textView2.setText(KOcix7AQ.wallet_passbook_to_camel);
        }
        TextView textView3 = this.mTxt1Tv;
        if (textView3 != null) {
            textView3.setText(KOcix7AQ.wallet_passbook_refunded_back_to_source);
        }
        TextView textView4 = this.mTxt2Tv;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        TextView textView5 = this.mTxt3Tv;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        TextView textView6 = this.mTxt4Tv;
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView2 = this.mImv1;
        Intrinsics.checkNotNull(imageView2);
        Context context = imageView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context);
        PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, pBCJRTransaction2 != null ? pBCJRTransaction2.getMImageUrl() : null, null, 2, null), this.mImv1, null, 2, null);
        LinearLayout linearLayout = this.mTransactionDetailLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        TextView textView7 = this.mTitle2Tv;
        if (textView7 != null) {
            textView7.setText(KOcix7AQ.wallet_passbook_from_your);
        }
        TextView textView8 = this.mTxt5Tv;
        if (textView8 != null) {
            textView8.setText(getString(KOcix7AQ.wallet_passbook_paytm_wallet));
        }
        TextView textView9 = this.mTxt6Tv;
        if (textView9 != null) {
            textView9.setVisibility(8);
        }
        TextView textView10 = this.mTxt7Tv;
        if (textView10 != null) {
            String string = getString(KOcix7AQ.wallet_passbook_dtl_wallet_txn_id);
            PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
            textView10.setText(String.format(string, pBCJRTransaction3 != null ? pBCJRTransaction3.getMWalletOrderId() : null));
        }
        PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
        Context context2 = getContext();
        TextView textView11 = this.mTxt7Tv;
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        companion.zDWsfFRp(context2, textView11, pBCJRTransaction4 != null ? pBCJRTransaction4.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
        TextView textView12 = this.mTxt8Tv;
        if (textView12 != null) {
            textView12.setVisibility(8);
        }
        ImageView imageView3 = this.mImv2;
        Intrinsics.checkNotNull(imageView3);
        imageView3.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), VxC6IxVA.wallet_pass_ic_wallet));
        Context context3 = getContext();
        Drawable drawableOsx7Pl0E = context3 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context3, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
        ImageView imageView4 = this.mImv2;
        Intrinsics.checkNotNull(imageView4);
        imageView4.setBackground(drawableOsx7Pl0E);
    }

    public final void oBgel() {
        if (getContext() == null || this.mTransactionInstance == null) {
            return;
        }
        TextView textView = this.mRepeatPaymentTv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.mTitle1Tv;
        if (textView2 != null) {
            textView2.setText(KOcix7AQ.wallet_passbook_from1);
        }
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        Intrinsics.checkNotNull(pBCJRTransaction);
        String mTxnDesc1 = pBCJRTransaction.getMTxnDesc1();
        Boolean boolValueOf = mTxnDesc1 != null ? Boolean.valueOf(StringsKt.startsWith$default(mTxnDesc1, "From:", false, 2, (Object) null)) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            String strReplace$default = StringsKt.replace$default(mTxnDesc1, "From:", "", false, 4, (Object) null);
            int length = strReplace$default.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) strReplace$default.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            mTxnDesc1 = strReplace$default.subSequence(i10, length + 1).toString();
        }
        TextView textView3 = this.mTxt1Tv;
        if (textView3 != null) {
            textView3.setText(mTxnDesc1);
        }
        TextView textView4 = this.mTxt2Tv;
        if (textView4 != null) {
            textView4.setText(KOcix7AQ.wallet_passbook_paytm_wallet_linked_to);
        }
        TextView textView5 = this.mTxt3Tv;
        if (textView5 != null) {
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            Intrinsics.checkNotNull(pBCJRTransaction2);
            textView5.setText(pBCJRTransaction2.getMTxnDescription1());
        }
        TextView textView6 = this.mTxt4Tv;
        if (textView6 != null) {
            PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
            Intrinsics.checkNotNull(pBCJRTransaction3);
            textView6.setText(pBCJRTransaction3.getMTxnDescription3());
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView = this.mImv1;
        Intrinsics.checkNotNull(imageView);
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), Integer.valueOf(VxC6IxVA.wallet_pass_ic_default_user), null, 2, null), this.mImv1, null, 2, null);
        LinearLayout linearLayout = this.mTransactionDetailLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        TextView textView7 = this.mTitle2Tv;
        if (textView7 != null) {
            textView7.setText(KOcix7AQ.wallet_passbook_in);
        }
        TextView textView8 = this.mTxt5Tv;
        if (textView8 != null) {
            textView8.setText(KOcix7AQ.wallet_passbook_paytm_wallet);
        }
        TextView textView9 = this.mTxt6Tv;
        if (textView9 != null) {
            String string = getString(KOcix7AQ.wallet_passbook_dtl_wallet_txn_id);
            PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
            textView9.setText(String.format(string, pBCJRTransaction4 != null ? pBCJRTransaction4.getMWalletOrderId() : null));
        }
        PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
        Context context2 = getContext();
        TextView textView10 = this.mTxt6Tv;
        PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
        companion.zDWsfFRp(context2, textView10, pBCJRTransaction5 != null ? pBCJRTransaction5.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
        TextView textView11 = this.mTxt7Tv;
        if (textView11 != null) {
            textView11.setVisibility(8);
        }
        ImageView imageView2 = this.mImv2;
        Intrinsics.checkNotNull(imageView2);
        Context context3 = getContext();
        imageView2.setImageDrawable(context3 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context3, VxC6IxVA.wallet_pass_ic_wallet) : null);
        Context context4 = getContext();
        Drawable drawableOsx7Pl0E = context4 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context4, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
        ImageView imageView3 = this.mImv2;
        Intrinsics.checkNotNull(imageView3);
        imageView3.setBackground(drawableOsx7Pl0E);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.context = context;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(UpCEL.wallet_pass_fragment_transaction_detail_p2p, (ViewGroup) null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        new Handler().postDelayed(new Runnable() { // from class: com.paytmbank.walletnew.H2gL4j0
            @Override // java.lang.Runnable
            public final void run() {
                RK6Szfs.rVUZ0kT(this.njNibPNp);
            }
        }, 1000L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        int i10 = IN53Wicu.back_arrow_imv;
        view.findViewById(i10).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.LVy3KEWg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RK6Szfs.eYV4OT(this.njNibPNp, view2);
            }
        });
        int i11 = IN53Wicu.share_imv;
        view.findViewById(i11).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.NxFTB
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RK6Szfs.cHqesYC(this.njNibPNp, view2);
            }
        });
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("passbook_detail_data") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.beans.PBCJRTransaction");
        this.mTransactionInstance = (PBCJRTransaction) serializable;
        Serializable serializable2 = arguments.getSerializable("EXTENDED_TXN_INFO");
        this.mTabName = serializable2 instanceof String ? (String) serializable2 : null;
        this.mSubWalletType = arguments.getInt("sub_wallet_type", -1);
        this.mStatusTv = (TextView) view.findViewById(IN53Wicu.status_tv);
        this.mAmountTv = (TextView) view.findViewById(IN53Wicu.amount_tv);
        this.mDateTimeTv = (TextView) view.findViewById(IN53Wicu.date_time_tv);
        this.mTagTv = (TextView) view.findViewById(IN53Wicu.tagTv);
        this.mStatusImv = (ImageView) view.findViewById(IN53Wicu.status_icon);
        this.mImv1 = (ImageView) view.findViewById(IN53Wicu.imv1);
        this.mTitle1Tv = (TextView) view.findViewById(IN53Wicu.title1_tv);
        this.mImv2 = (ImageView) view.findViewById(IN53Wicu.imv2);
        this.mTitle2Tv = (TextView) view.findViewById(IN53Wicu.title2_tv);
        this.mNeedHelpTv = (TextView) view.findViewById(IN53Wicu.need_help_tv);
        this.repeatTextView = (TextView) view.findViewById(IN53Wicu.repeat_payment_tv_1);
        this.imv1txt = (TextView) view.findViewById(IN53Wicu.imv1_txt);
        this.mNeedHelpRl = (RelativeLayout) view.findViewById(IN53Wicu.need_help_rl);
        this.mRepeatPaymentTv = (TextView) view.findViewById(IN53Wicu.repeat_payment_tv);
        this.mPendingTransactionStateLl = (LinearLayout) view.findViewById(IN53Wicu.pending_transaction_state_ll);
        this.mInfoTick1Imv = (ImageView) view.findViewById(IN53Wicu.tick_1);
        this.mInfoTick2Imv = (ImageView) view.findViewById(IN53Wicu.tick_2);
        this.mInfoTick3Imv = (ImageView) view.findViewById(IN53Wicu.tick_3);
        this.topHeader = (RelativeLayout) view.findViewById(IN53Wicu.topLayout);
        this.themeAnimation = (LottieAnimationView) view.findViewById(IN53Wicu.theme_animation);
        this.separatorView = view.findViewById(IN53Wicu.seprator_view);
        this.separatorView2 = view.findViewById(IN53Wicu.separator_view_2);
        this.view1 = view.findViewById(IN53Wicu.view1);
        this.view2 = view.findViewById(IN53Wicu.view2);
        this.view3 = view.findViewById(IN53Wicu.view3);
        this.view4 = view.findViewById(IN53Wicu.view4);
        this.relativeLayoutPaytmWalletInfo = (RelativeLayout) view.findViewById(IN53Wicu.rl_paytmwallet_info);
        this.sentReceivedInfo = (RelativeLayout) view.findViewById(IN53Wicu.rl_sent_received_info);
        this.bottomView = view.findViewById(IN53Wicu.bottom_view);
        this.rupeeIcon = (TextView) view.findViewById(IN53Wicu.rupee_sign);
        this.tvTtfBackIcon = (TextView) view.findViewById(i10);
        FragmentActivity activity = getActivity();
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(activity != null ? activity.getAssets() : null, "font/back_android.ttf");
        TextView textView = this.tvTtfBackIcon;
        if (textView != null) {
            textView.setText("B");
        }
        TextView textView2 = this.tvTtfBackIcon;
        if (textView2 != null) {
            textView2.setTypeface(typefaceCreateFromAsset);
        }
        this.tvTtfShareIcon = (TextView) view.findViewById(i11);
        FragmentActivity activity2 = getActivity();
        Typeface typefaceCreateFromAsset2 = Typeface.createFromAsset(activity2 != null ? activity2.getAssets() : null, "font/share_android.ttf");
        TextView textView3 = this.tvTtfShareIcon;
        if (textView3 != null) {
            textView3.setText("S");
        }
        TextView textView4 = this.tvTtfShareIcon;
        if (textView4 != null) {
            textView4.setTypeface(typefaceCreateFromAsset2);
        }
        InteractiveScrollView interactiveScrollView = (InteractiveScrollView) view.findViewById(IN53Wicu.scroll_view);
        this.mScrollView = interactiveScrollView;
        if (interactiveScrollView != null) {
            interactiveScrollView.setOnBottomReachedListener(new InteractiveScrollView.MY3jR() { // from class: com.paytmbank.walletnew.QbTcGg0d
                @Override // com.paytmbank.walletnew.passbook.utility.InteractiveScrollView.MY3jR
                public final void a() {
                    RK6Szfs.wPmIc();
                }
            });
        }
        this.mTxt1Tv = (TextView) view.findViewById(IN53Wicu.txt1);
        this.mTxt2Tv = (TextView) view.findViewById(IN53Wicu.txt2);
        this.mTxt3Tv = (TextView) view.findViewById(IN53Wicu.txt3);
        this.mTxt4Tv = (TextView) view.findViewById(IN53Wicu.txt4);
        this.mTxt5Tv = (TextView) view.findViewById(IN53Wicu.txt5);
        this.mTxt6Tv = (TextView) view.findViewById(IN53Wicu.txt6);
        this.mTxt7Tv = (TextView) view.findViewById(IN53Wicu.txt7);
        this.mTxt8Tv = (TextView) view.findViewById(IN53Wicu.txt8);
        this.mRecentTransactionTv = (TextView) view.findViewById(IN53Wicu.recent_transaction_tv);
        this.mRecentTransactionRl = (RelativeLayout) view.findViewById(IN53Wicu.recent_transaction_rl);
        this.mRepeatPaymentRl = (RelativeLayout) view.findViewById(IN53Wicu.repeat_payment_rl);
        this.mTransactionDetailLayout = (LinearLayout) view.findViewById(IN53Wicu.transaction_details_layout);
        this.tvClosingBalance = (TextView) view.findViewById(IN53Wicu.tvClosingBalance);
        this.deviderClosingBalance = (TextView) view.findViewById(IN53Wicu.deviderClosingBalance);
        try {
            oXxpXY();
        } catch (Exception unused) {
        }
        RelativeLayout relativeLayout = this.mNeedHelpRl;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.DuVCDEy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RK6Szfs.bPMWP(this.njNibPNp, view2);
                }
            });
        }
        k1LND7E1();
    }

    public final void yhZm6() {
        if (getContext() == null || this.mTransactionInstance == null) {
            return;
        }
        TextView textView = this.mRepeatPaymentTv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        Intrinsics.checkNotNull(pBCJRTransaction);
        String mTxnStatus = pBCJRTransaction.getMTxnStatus();
        if (!StringsKt.equals("SUCCESS", mTxnStatus, true)) {
            if (StringsKt.equals("PENDING", mTxnStatus, true)) {
                LinearLayout linearLayout = this.mPendingTransactionStateLl;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                ImageView imageView = this.mInfoTick2Imv;
                Intrinsics.checkNotNull(imageView);
                Context context = imageView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context);
                int i10 = VxC6IxVA.wallet_pending_themed;
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, Integer.valueOf(i10), null, 2, null), this.mInfoTick2Imv, null, 2, null);
                ImageView imageView2 = this.mInfoTick3Imv;
                Intrinsics.checkNotNull(imageView2);
                Context context2 = imageView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context2), Integer.valueOf(i10), null, 2, null), this.mInfoTick3Imv, null, 2, null);
            } else {
                LinearLayout linearLayout2 = this.mPendingTransactionStateLl;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
            }
        }
        TextView textView2 = this.mTitle1Tv;
        if (textView2 != null) {
            textView2.setText(KOcix7AQ.wallet_passbook_to_camel);
        }
        TextView textView3 = this.mTxt1Tv;
        if (textView3 != null) {
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            textView3.setText(pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnDesc4() : null);
        }
        TextView textView4 = this.mTxt2Tv;
        if (textView4 != null) {
            String string = getString(KOcix7AQ.wallet_passbook_ac_no);
            PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
            textView4.setText(string + " - " + (pBCJRTransaction3 != null ? pBCJRTransaction3.getMTxnDesc3() : null));
        }
        TextView textView5 = this.mTxt3Tv;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        TextView textView6 = this.mTxt4Tv;
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView3 = this.mImv1;
        Intrinsics.checkNotNull(imageView3);
        Context context3 = imageView3.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a2 = mY3jR2.eszJ2B0a(context3);
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        Intrinsics.checkNotNull(pBCJRTransaction4);
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a2, pBCJRTransaction4.getMImageUrl(), null, 2, null), this.mImv1, null, 2, null);
        TextView textView7 = this.mTitle2Tv;
        if (textView7 != null) {
            textView7.setText(KOcix7AQ.wallet_passbook_from_your);
        }
        TextView textView8 = this.mTxt5Tv;
        if (textView8 != null) {
            textView8.setText(getString(KOcix7AQ.wallet_passbook_paytm_wallet));
        }
        TextView textView9 = this.mTxt6Tv;
        if (textView9 != null) {
            PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
            Intrinsics.checkNotNull(pBCJRTransaction5);
            textView9.setText(pBCJRTransaction5.getMTxnDesc1());
        }
        TextView textView10 = this.mTxt7Tv;
        if (textView10 != null) {
            String string2 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_txn_id);
            PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
            textView10.setText(String.format(string2, pBCJRTransaction6 != null ? pBCJRTransaction6.getMWalletOrderId() : null));
        }
        PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
        Context context4 = getContext();
        TextView textView11 = this.mTxt7Tv;
        PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
        companion.zDWsfFRp(context4, textView11, pBCJRTransaction7 != null ? pBCJRTransaction7.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
        TextView textView12 = this.mTxt8Tv;
        if (textView12 != null) {
            textView12.setVisibility(8);
        }
        ImageView imageView4 = this.mImv2;
        Intrinsics.checkNotNull(imageView4);
        Context context5 = getContext();
        imageView4.setImageDrawable(context5 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context5, VxC6IxVA.wallet_pass_ic_wallet) : null);
        Context context6 = getContext();
        Drawable drawableOsx7Pl0E = context6 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context6, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
        ImageView imageView5 = this.mImv2;
        Intrinsics.checkNotNull(imageView5);
        imageView5.setBackground(drawableOsx7Pl0E);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:108:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:114:0x0202  */
    /* JADX WARN: Code duplicated, block: B:115:0x0207  */
    /* JADX WARN: Code duplicated, block: B:119:0x022b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:93:0x018b  */
    /* JADX WARN: Code duplicated, block: B:95:0x018f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0196  */
    public final void zECWbFJ() {
        ArrayList<ExtendedTxnInfo> extendedTxnInfo;
        TextView textView;
        TextView textView2;
        PBCJRTransaction pBCJRTransaction;
        TextView textView3;
        PBCJRTransaction pBCJRTransaction2;
        String mWalletOrderId;
        int size;
        int i10;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo2;
        boolean z10;
        String lowerCase;
        if (getContext() == null) {
            return;
        }
        TextView textView4 = this.mRepeatPaymentTv;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        TextView textView5 = this.mTitle1Tv;
        if (textView5 != null) {
            textView5.setText(KOcix7AQ.wallet_passbook_pass_to);
        }
        PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
        String mTxnDesc1 = pBCJRTransaction3 != null ? pBCJRTransaction3.getMTxnDesc1() : null;
        if (!TextUtils.isEmpty(mTxnDesc1)) {
            if (mTxnDesc1 != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                lowerCase = mTxnDesc1.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            Intrinsics.checkNotNull(lowerCase);
            if (StringsKt.startsWith$default(lowerCase, "to:", false, 2, (Object) null)) {
                if (mTxnDesc1 != null) {
                    mTxnDesc1 = mTxnDesc1.substring(4);
                    Intrinsics.checkNotNullExpressionValue(mTxnDesc1, "substring(...)");
                } else {
                    mTxnDesc1 = null;
                }
            }
        }
        TextView textView6 = this.mTxt1Tv;
        if (textView6 != null) {
            textView6.setText(mTxnDesc1);
        }
        TextView textView7 = this.mTxt2Tv;
        if (textView7 != null) {
            textView7.setVisibility(8);
        }
        TextView textView8 = this.mTxt3Tv;
        if (textView8 != null) {
            PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
            textView8.setText(pBCJRTransaction4 != null ? pBCJRTransaction4.getMTxnDescription1() : null);
        }
        PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
        if (p497q7.IJQvNt.aXYSYCVY(pBCJRTransaction5 != null ? pBCJRTransaction5.getMTxnDescription3() : null)) {
            TextView textView9 = this.mTxt4Tv;
            if (textView9 != null) {
                textView9.setVisibility(8);
            }
        } else {
            TextView textView10 = this.mTxt4Tv;
            if (textView10 != null) {
                PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
                textView10.setText(pBCJRTransaction6 != null ? pBCJRTransaction6.getMTxnDescription3() : null);
            }
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView = this.mImv1;
        Intrinsics.checkNotNull(imageView);
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), Integer.valueOf(VxC6IxVA.wallet_pass_ic_default_user), null, 2, null), this.mImv1, null, 2, null);
        TextView textView11 = this.mTitle2Tv;
        if (textView11 != null) {
            textView11.setText(KOcix7AQ.wallet_passbook_from_your);
        }
        PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
        if (pBCJRTransaction7 != null) {
            Intrinsics.checkNotNull(pBCJRTransaction7);
            if (pBCJRTransaction7.getExtendedTxnInfo() != null) {
                PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction8);
                extendedTxnInfo = pBCJRTransaction8.getExtendedTxnInfo();
                Intrinsics.checkNotNull(extendedTxnInfo);
                if (extendedTxnInfo.size() >= 1) {
                    textView = this.mTxt5Tv;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    textView2 = this.mTxt6Tv;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                    ImageView imageView2 = this.mImv2;
                    Intrinsics.checkNotNull(imageView2);
                    imageView2.setVisibility(8);
                    pBCJRTransaction = this.mTransactionInstance;
                    if (pBCJRTransaction != null) {
                        Intrinsics.checkNotNull(pBCJRTransaction);
                        if (pBCJRTransaction.getExtendedTxnInfo() != null) {
                            PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
                            Intrinsics.checkNotNull(pBCJRTransaction9);
                            ArrayList<ExtendedTxnInfo> extendedTxnInfo3 = pBCJRTransaction9.getExtendedTxnInfo();
                            Intrinsics.checkNotNull(extendedTxnInfo3);
                            size = extendedTxnInfo3.size();
                            for (i10 = 0; i10 < size; i10++) {
                                PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
                                Intrinsics.checkNotNull(pBCJRTransaction10);
                                ArrayList<ExtendedTxnInfo> extendedTxnInfo4 = pBCJRTransaction10.getExtendedTxnInfo();
                                Intrinsics.checkNotNull(extendedTxnInfo4);
                                Intrinsics.checkNotNull(extendedTxnInfo4);
                                ExtendedTxnInfo extendedTxnInfo5 = extendedTxnInfo4.get(i10);
                                Intrinsics.checkNotNull(extendedTxnInfo5);
                                ExtendedTxnInfo extendedTxnInfo6 = extendedTxnInfo5;
                                PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
                                Intrinsics.checkNotNull(pBCJRTransaction11);
                                extendedTxnInfo2 = pBCJRTransaction11.getExtendedTxnInfo();
                                Intrinsics.checkNotNull(extendedTxnInfo2);
                                if (extendedTxnInfo2.size() > 1) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                awwDYus(extendedTxnInfo6, z10);
                            }
                        }
                    }
                    textView3 = this.mTxt7Tv;
                    if (textView3 != null) {
                        String string = getString(KOcix7AQ.wallet_passbook_transaction_id_success);
                        pBCJRTransaction2 = this.mTransactionInstance;
                        if (pBCJRTransaction2 != null) {
                            mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
                        } else {
                            mWalletOrderId = null;
                        }
                        textView3.setText(string + " " + mWalletOrderId);
                    }
                    PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
                    Context context2 = getContext();
                    TextView textView12 = this.mTxt7Tv;
                    PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
                    companion.zDWsfFRp(context2, textView12, pBCJRTransaction12 != null ? pBCJRTransaction12.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
                    return;
                }
            }
        } else {
            PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
            Intrinsics.checkNotNull(pBCJRTransaction13);
            extendedTxnInfo = pBCJRTransaction13.getExtendedTxnInfo();
            Intrinsics.checkNotNull(extendedTxnInfo);
            if (extendedTxnInfo.size() >= 1) {
                textView = this.mTxt5Tv;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                textView2 = this.mTxt6Tv;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                ImageView imageView3 = this.mImv2;
                Intrinsics.checkNotNull(imageView3);
                imageView3.setVisibility(8);
                pBCJRTransaction = this.mTransactionInstance;
                if (pBCJRTransaction != null) {
                    Intrinsics.checkNotNull(pBCJRTransaction);
                    if (pBCJRTransaction.getExtendedTxnInfo() != null) {
                        PBCJRTransaction pBCJRTransaction14 = this.mTransactionInstance;
                        Intrinsics.checkNotNull(pBCJRTransaction14);
                        ArrayList<ExtendedTxnInfo> extendedTxnInfo7 = pBCJRTransaction14.getExtendedTxnInfo();
                        Intrinsics.checkNotNull(extendedTxnInfo7);
                        size = extendedTxnInfo7.size();
                        while (i10 < size) {
                            PBCJRTransaction pBCJRTransaction15 = this.mTransactionInstance;
                            Intrinsics.checkNotNull(pBCJRTransaction15);
                            ArrayList<ExtendedTxnInfo> extendedTxnInfo8 = pBCJRTransaction15.getExtendedTxnInfo();
                            Intrinsics.checkNotNull(extendedTxnInfo8);
                            Intrinsics.checkNotNull(extendedTxnInfo8);
                            ExtendedTxnInfo extendedTxnInfo9 = extendedTxnInfo8.get(i10);
                            Intrinsics.checkNotNull(extendedTxnInfo9);
                            ExtendedTxnInfo extendedTxnInfo10 = extendedTxnInfo9;
                            PBCJRTransaction pBCJRTransaction16 = this.mTransactionInstance;
                            Intrinsics.checkNotNull(pBCJRTransaction16);
                            extendedTxnInfo2 = pBCJRTransaction16.getExtendedTxnInfo();
                            Intrinsics.checkNotNull(extendedTxnInfo2);
                            if (extendedTxnInfo2.size() > 1) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            awwDYus(extendedTxnInfo10, z10);
                        }
                    }
                }
                textView3 = this.mTxt7Tv;
                if (textView3 != null) {
                    String string2 = getString(KOcix7AQ.wallet_passbook_transaction_id_success);
                    pBCJRTransaction2 = this.mTransactionInstance;
                    if (pBCJRTransaction2 != null) {
                        mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
                    } else {
                        mWalletOrderId = null;
                    }
                    textView3.setText(string2 + " " + mWalletOrderId);
                }
                PassbookTransactionDetailsActivity.Companion companion2 = PassbookTransactionDetailsActivity.INSTANCE;
                Context context3 = getContext();
                TextView textView13 = this.mTxt7Tv;
                PBCJRTransaction pBCJRTransaction17 = this.mTransactionInstance;
                companion2.zDWsfFRp(context3, textView13, pBCJRTransaction17 != null ? pBCJRTransaction17.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
                return;
            }
        }
        ImageView imageView4 = this.mImv2;
        Intrinsics.checkNotNull(imageView4);
        imageView4.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), VxC6IxVA.wallet_pass_ic_wallet));
        Context context4 = getContext();
        Drawable drawableOsx7Pl0E = context4 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context4, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
        ImageView imageView5 = this.mImv2;
        Intrinsics.checkNotNull(imageView5);
        imageView5.setBackground(drawableOsx7Pl0E);
        TextView textView14 = this.mTxt5Tv;
        if (textView14 != null) {
            textView14.setText(KOcix7AQ.wallet_passbook_your_paytm_wallet);
        }
        if (this.mSubWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
            TextView textView15 = this.mTxt6Tv;
            if (textView15 != null) {
                String string3 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                PBCJRTransaction pBCJRTransaction18 = this.mTransactionInstance;
                textView15.setText(String.format(string3, pBCJRTransaction18 != null ? pBCJRTransaction18.getMWalletOrderId() : null));
            }
        } else {
            TextView textView16 = this.mTxt6Tv;
            if (textView16 != null) {
                String string4 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_txn_id);
                PBCJRTransaction pBCJRTransaction19 = this.mTransactionInstance;
                textView16.setText(String.format(string4, pBCJRTransaction19 != null ? pBCJRTransaction19.getMWalletOrderId() : null));
            }
        }
        PassbookTransactionDetailsActivity.Companion companion3 = PassbookTransactionDetailsActivity.INSTANCE;
        Context context5 = getContext();
        TextView textView17 = this.mTxt6Tv;
        PBCJRTransaction pBCJRTransaction20 = this.mTransactionInstance;
        companion3.zDWsfFRp(context5, textView17, pBCJRTransaction20 != null ? pBCJRTransaction20.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
        TextView textView18 = this.mTxt7Tv;
        if (textView18 != null) {
            textView18.setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b1  */
    public final void zQo6G() {
        PBCJRTransaction pBCJRTransaction;
        Drawable drawableOsx7Pl0E;
        Context context;
        Boolean boolValueOf;
        fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), GOEop.wallet_color_ffc756);
        fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), GOEop.wallet_color_5697ff);
        fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), GOEop.wallet_color_7ae3b4);
        fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), GOEop.wallet_color_ffa67a);
        if (getContext() == null || (pBCJRTransaction = this.mTransactionInstance) == null) {
            return;
        }
        Intrinsics.checkNotNull(pBCJRTransaction);
        pBCJRTransaction.getMTxnStatus();
        PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
        if (!StringsKt.equals("DR", pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnType() : null, true)) {
            TextView textView = this.mTitle1Tv;
            if (textView != null) {
                textView.setText(KOcix7AQ.wallet_passbook_from1);
            }
            PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
            String mTxnDesc1 = pBCJRTransaction3 != null ? pBCJRTransaction3.getMTxnDesc1() : null;
            if (mTxnDesc1 != null && StringsKt.startsWith(mTxnDesc1, "From:", true)) {
                mTxnDesc1 = StringsKt.trim((CharSequence) new Regex("(?i)From:").replaceFirst(mTxnDesc1, "")).toString();
            }
            TextView textView2 = this.mTxt1Tv;
            if (textView2 != null) {
                textView2.setText(mTxnDesc1);
            }
            TextView textView3 = this.mTxt2Tv;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = this.mTxt3Tv;
            if (textView4 != null) {
                PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
                textView4.setText(pBCJRTransaction4 != null ? pBCJRTransaction4.getMTxnDescription1() : null);
            }
            TextView textView5 = this.mTxt4Tv;
            if (textView5 != null) {
                PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
                textView5.setText(pBCJRTransaction5 != null ? pBCJRTransaction5.getMTxnDescription3() : null);
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            ImageView imageView = this.mImv1;
            Intrinsics.checkNotNull(imageView);
            Context context2 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context2), Integer.valueOf(VxC6IxVA.wallet_pass_ic_default_user), null, 2, null), this.mImv1, null, 2, null);
            TextView textView6 = this.mTitle2Tv;
            if (textView6 != null) {
                textView6.setText(KOcix7AQ.wallet_passbook_In_small);
                textView6.setAllCaps(false);
            }
            TextView textView7 = this.mTxt5Tv;
            if (textView7 != null) {
                textView7.setText(KOcix7AQ.wallet_passbook_your_paytm_bank_wallet);
            }
            TextView textView8 = this.mTxt6Tv;
            if (textView8 != null) {
                String string = getString(KOcix7AQ.wallet_passbook_dtl_wallet_transaction_id);
                PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
                textView8.setText(String.format(string, pBCJRTransaction6 != null ? pBCJRTransaction6.getMWalletOrderId() : null));
            }
            PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
            Context context3 = getContext();
            TextView textView9 = this.mTxt6Tv;
            PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
            companion.zDWsfFRp(context3, textView9, pBCJRTransaction7 != null ? pBCJRTransaction7.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
            TextView textView10 = this.mTxt7Tv;
            if (textView10 != null) {
                textView10.setVisibility(8);
            }
            LinearLayout linearLayout = this.mTransactionDetailLayout;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            ImageView imageView2 = this.mImv2;
            Intrinsics.checkNotNull(imageView2);
            Context context4 = getContext();
            imageView2.setImageDrawable(context4 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context4, VxC6IxVA.wallet_pass_ic_wallet) : null);
            Context context5 = getContext();
            drawableOsx7Pl0E = context5 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context5, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
            ImageView imageView3 = this.mImv2;
            Intrinsics.checkNotNull(imageView3);
            imageView3.setBackground(drawableOsx7Pl0E);
            return;
        }
        if (mEx3H()) {
            TextView textView11 = this.mRepeatPaymentTv;
            if (textView11 != null) {
                textView11.setVisibility(0);
            }
            RelativeLayout relativeLayout = this.mRepeatPaymentRl;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            TextView textView12 = this.repeatTextView;
            if (textView12 != null) {
                textView12.setVisibility(0);
            }
            RelativeLayout relativeLayout2 = this.mRepeatPaymentRl;
            if (relativeLayout2 != null) {
                relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.ImBrzRl2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RK6Szfs.k5jtefQd(this.njNibPNp, view);
                    }
                });
            }
        }
        TextView textView13 = this.mTitle1Tv;
        if (textView13 != null) {
            textView13.setText(KOcix7AQ.wallet_passbook_pass_to);
        }
        PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
        String mTxnDesc2 = pBCJRTransaction8 != null ? pBCJRTransaction8.getMTxnDesc1() : null;
        if (!TextUtils.isEmpty(mTxnDesc2)) {
            if (mTxnDesc2 != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = mTxnDesc2.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase != null) {
                    boolValueOf = Boolean.valueOf(StringsKt.startsWith$default(lowerCase, "to:", false, 2, (Object) null));
                } else {
                    boolValueOf = null;
                }
            } else {
                boolValueOf = null;
            }
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                if (mTxnDesc2 != null) {
                    mTxnDesc2 = mTxnDesc2.substring(4);
                    Intrinsics.checkNotNullExpressionValue(mTxnDesc2, "substring(...)");
                } else {
                    mTxnDesc2 = null;
                }
            }
        }
        TextView textView14 = this.mTxt1Tv;
        if (textView14 != null) {
            textView14.setText(mTxnDesc2);
        }
        TextView textView15 = this.mTxt3Tv;
        if (textView15 != null) {
            PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
            textView15.setText(pBCJRTransaction9 != null ? pBCJRTransaction9.getMTxnDescription1() : null);
        }
        TextView textView16 = this.mTxt4Tv;
        if (textView16 != null) {
            PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
            textView16.setText(pBCJRTransaction10 != null ? pBCJRTransaction10.getMTxnDescription3() : null);
        }
        PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
        String mImageUrl = pBCJRTransaction11 != null ? pBCJRTransaction11.getMImageUrl() : null;
        if (mImageUrl == null || mImageUrl.length() == 0) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
            ImageView imageView4 = this.mImv1;
            Intrinsics.checkNotNull(imageView4);
            Context context6 = imageView4.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context6), Integer.valueOf(VxC6IxVA.wallet_pass_ic_default_user), null, 2, null), this.mImv1, null, 2, null);
        } else {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR3 = com.paytm.utility.imagelib.VVpVRy.dhljW;
            ImageView imageView5 = this.mImv1;
            if (imageView5 == null || (context = imageView5.getContext()) == null) {
                return;
            } else {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR3.eszJ2B0a(context).aXYSYCVY(), mImageUrl, null, 2, null).gbFHS2(null, new AAnYcst());
            }
        }
        TextView textView17 = this.mTitle2Tv;
        if (textView17 != null) {
            textView17.setText(KOcix7AQ.wallet_passbook_from);
        }
        TextView textView18 = this.mTxt5Tv;
        if (textView18 != null) {
            textView18.setText(KOcix7AQ.wallet_passbook_your_paytm_bank_wallet);
        }
        TextView textView19 = this.mTxt6Tv;
        if (textView19 != null) {
            String string2 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_transaction_id);
            PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
            textView19.setText(String.format(string2, pBCJRTransaction12 != null ? pBCJRTransaction12.getMWalletOrderId() : null));
        }
        PassbookTransactionDetailsActivity.Companion companion2 = PassbookTransactionDetailsActivity.INSTANCE;
        Context context7 = getContext();
        TextView textView20 = this.mTxt6Tv;
        PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
        companion2.zDWsfFRp(context7, textView20, pBCJRTransaction13 != null ? pBCJRTransaction13.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
        TextView textView21 = this.mTxt7Tv;
        if (textView21 != null) {
            textView21.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.mTransactionDetailLayout;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        ImageView imageView6 = this.mImv2;
        Intrinsics.checkNotNull(imageView6);
        Context context8 = getContext();
        imageView6.setImageDrawable(context8 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context8, VxC6IxVA.wallet_pass_ic_wallet) : null);
        Context context9 = getContext();
        drawableOsx7Pl0E = context9 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context9, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
        ImageView imageView7 = this.mImv2;
        Intrinsics.checkNotNull(imageView7);
        imageView7.setBackground(drawableOsx7Pl0E);
    }

    private final void lF33E() {
        if (getActivity() != null && (getActivity() instanceof PassbookTransactionDetailsActivity) && isAdded()) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, HKdYpEQOaC.cJxfjKCETbI);
            ((PassbookTransactionDetailsActivity) activity).xINpNt2d();
        }
    }

    private final void k1LND7E1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wPmIc() {
    }
}
