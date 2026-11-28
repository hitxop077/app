package net.one97.paytm.vipcashback.activity;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.FtRxP0tp;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.ZKBAd;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.sprint.sdk.SprintConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.vipcashback.CashbackVoucherDetailsResponse;
import net.one97.paytm.common.entity.vipcashback.MyVoucherDetailsResData;
import net.one97.paytm.common.entity.vipcashback.VocherCodeModel;
import net.one97.paytm.common.entity.vipcashback.VoucherTermsResponse;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.utils.XaeRKn;
import net.one97.paytm.vipcashback.fragment.Db8eU7XV;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.utils.RNKsLmd;
import net.one97.paytm.vipcashback.viewmodel.MyVoucherDetailsViewModel;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\b\u0007\u0018\u0000 ¦\u00012\u00020\u00012\u00020\u0002:\u0002§\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u001f\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u0014H\u0002¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\u001eJ\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J'\u0010*\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u0014H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u0014H\u0002¢\u0006\u0004\b-\u0010\u001bJ\u0017\u0010.\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u0014H\u0002¢\u0006\u0004\b.\u0010\u001bJE\u00106\u001a\u00020\u00072\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u00142\u0006\u00102\u001a\u00020\u00142\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u0014H\u0002¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u00020\u00072\b\u00109\u001a\u0004\u0018\u000108H\u0014¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020<H\u0014¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u0007¢\u0006\u0004\b?\u0010\u0004J\u000f\u0010@\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u00020\u00072\b\u00109\u001a\u0004\u0018\u000108H\u0014¢\u0006\u0004\bB\u0010;J\u0019\u0010E\u001a\u00020\u00072\b\u0010D\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010G\u001a\u00020\"¢\u0006\u0004\bI\u0010JJ%\u0010K\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u0014¢\u0006\u0004\bK\u0010+J\u000f\u0010L\u001a\u00020\u0007H\u0016¢\u0006\u0004\bL\u0010\u0004R\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010S\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010\u000b\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010Y\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010]\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u001a\u0010`\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b^\u0010X\u001a\u0004\b_\u0010\u001eR\u001a\u0010c\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\ba\u0010X\u001a\u0004\bb\u0010\u001eR\u001a\u0010f\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\bd\u0010X\u001a\u0004\be\u0010\u001eR\"\u0010n\u001a\u00020g8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u0016\u0010r\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010t\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010qR\u0016\u0010x\u001a\u00020u8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010|\u001a\u00020y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bz\u0010{R\u0017\u0010\u0080\u0001\u001a\u00020}8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001a\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u008a\u0001\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010qR\u0018\u0010\u008c\u0001\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010qR\u0018\u0010\u008e\u0001\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010qR\u0018\u0010\u0090\u0001\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010qR\u0018\u0010\u0092\u0001\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010qR\u0018\u0010\u0094\u0001\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010qR\u0018\u0010\u0096\u0001\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010qR\u0018\u0010\u0098\u0001\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010qR\u0018\u0010\u009a\u0001\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010qR\u0018\u0010\u009c\u0001\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0010\u0010\u009b\u0001R\u0019\u0010\u009e\u0001\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009b\u0001R\u0019\u0010 \u0001\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u009b\u0001R\u0018\u0010¡\u0001\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b*\u0010\u009b\u0001R\u0018\u0010£\u0001\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b¢\u0001\u0010qR\u0018\u0010¥\u0001\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b¤\u0001\u0010q¨\u0006¨\u0001"}, d2 = {"Lnet/one97/paytm/vipcashback/activity/CashbackVoucherDetailsActivity;", "Lnet/one97/paytm/vipcashback/activity/AJRCashBackBaseActivity;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Lnet/one97/paytm/common/entity/vipcashback/CashbackVoucherDetailsResponse;", "cashbackVoucherDetailsResponse", "", "qOG2riO", "(Lnet/one97/paytm/common/entity/vipcashback/CashbackVoucherDetailsResponse;)V", "Lnc/W7Cnq5;", "resModel", "b1ifR025", "(Lnc/W7Cnq5;)V", "Lcom/paytm/network/model/IJRPaytmDataModel;", "data", "tEbMphw", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "jjhZYMmG", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "rIHX3", "()Ljava/util/ArrayList;", "j22Ow9vN", "url", "e6J7pX", "(Ljava/lang/String;)V", "jLPNJQ", "rVVCuD", "()Ljava/lang/String;", "t6vEnjR", "dUMDR3", "lMYBjm1Z", "", "backgroundColor", "Landroid/graphics/drawable/GradientDrawable;", "pLwVUFgf", "(I)Landroid/graphics/drawable/GradientDrawable;", "dealId", "clientId", "clientReferenceId", "rNBr2J6", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "reason", "wF4dOnYr", "vuQglJb", "Landroid/content/Context;", "context", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "eventLabels", "screenName", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "x1WJE9FH", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "fUgw8K", "pJRO5", "()Lnet/one97/paytm/common/entity/vipcashback/CashbackVoucherDetailsResponse;", "onPostCreate", "Landroid/view/View;", SFConstants.VIEW, "onClick", "(Landroid/view/View;)V", "dottedDashColor", "Landroid/graphics/drawable/Drawable;", "xDFeab8G", "(I)Landroid/graphics/drawable/Drawable;", "qfNLGfG", "onBackPressed", "Lnet/one97/paytm/vipcashback/viewmodel/MyVoucherDetailsViewModel;", "xINpNt2d", "Lnet/one97/paytm/vipcashback/viewmodel/MyVoucherDetailsViewModel;", "mVoucherDetailsViewModel", "fdmP9GD", "Lnc/W7Cnq5;", "voucherData", "Lnet/one97/paytm/common/entity/vipcashback/MyVoucherDetailsResData;", "vskcqLTQ", "Lnet/one97/paytm/common/entity/vipcashback/MyVoucherDetailsResData;", "pz7TsV", "Ljava/lang/String;", "mDeepLink", "", "dNE3s", "Z", "isExpiredCondition", "i2VlO", "getSTATUS_EXPIRED", "STATUS_EXPIRED", "zigsCJW", "getSTATUS_USED", "STATUS_USED", "ca3iT", "getSTATUS_INACTIVE", "STATUS_INACTIVE", "Landroid/os/CountDownTimer;", "bBHqyf", "Landroid/os/CountDownTimer;", "utI2b6", "()Landroid/os/CountDownTimer;", "v5dmPkk", "(Landroid/os/CountDownTimer;)V", "countDownTimer", "Landroid/widget/TextView;", "xnFvJEz", "Landroid/widget/TextView;", "voucherCopyCode", "cOkM2", "pinCopyCode", "Landroid/widget/Button;", "sRtu3PUY", "Landroid/widget/Button;", "payButton", "Landroidx/core/widget/NestedScrollView;", "ytgMq", "Landroidx/core/widget/NestedScrollView;", "scrollView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "lw3QOa", "Landroidx/constraintlayout/widget/ConstraintLayout;", "bottomLayout", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "qLTwSRg", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "tncShimmerLayout", "Lcom/airbnb/lottie/LottieAnimationView;", "kEFka3", "Lcom/airbnb/lottie/LottieAnimationView;", "loader", "nhkrxQ", "winningTextView", "gzG2nSGx", "cashbackText", "aunfN", "validity", "lxTJQA", "voucherCodeText", "c7YX1WU9", "voucherCodeLabel", "unpHX", "pinCodeLabel", "jac3rpKK", "pinCodeText", "egwiL", "tvHowToRedeemText", "hPPIn", "tvHowToRedeem", "Landroid/view/View;", "seperator5", "vzUOf", "seperator3", "tsE7SX", "seperator4", "seperator2", "gWHlGdCk", "tvTncLabel", "mmRtg", "tvTncText", "iAc5tE", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CashbackVoucherDetailsActivity extends AJRCashBackBaseActivity implements View.OnClickListener {
    public static final int jjhZYMmG = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public TextView validity;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public CountDownTimer countDownTimer;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public TextView voucherCodeLabel;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public TextView pinCopyCode;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean isExpiredCondition;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public TextView tvHowToRedeemText;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public p411nc.W7Cnq5 voucherData;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public TextView tvTncLabel;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public TextView cashbackText;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public TextView tvHowToRedeem;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public TextView pinCodeText;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public LottieAnimationView loader;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public ConstraintLayout bottomLayout;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public TextView voucherCodeText;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public TextView tvTncText;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public TextView winningTextView;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String mDeepLink;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public ShimmerFrameLayout tncShimmerLayout;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public View seperator2;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public Button payButton;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public View seperator5;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public View seperator4;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public TextView pinCodeLabel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public MyVoucherDetailsResData resModel;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public View seperator3;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public MyVoucherDetailsViewModel mVoucherDetailsViewModel;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public TextView voucherCopyCode;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public NestedScrollView scrollView;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final String STATUS_EXPIRED = "EXPIRED";

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final String STATUS_USED = "USED";

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final String STATUS_INACTIVE = "INACTIVE";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends CountDownTimer {
        public AAnYcst() {
            super(SprintConfig.DEFAULT_CACHE_TIMEOUT, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            TextView textView = CashbackVoucherDetailsActivity.this.voucherCodeText;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView = null;
            }
            textView.setText(CashbackVoucherDetailsActivity.this.getString(Mp.HicDZW.your_voucher_code_will_be_generated_soon));
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            TextView textView = CashbackVoucherDetailsActivity.this.voucherCodeText;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView = null;
            }
            textView.setText(CashbackVoucherDetailsActivity.this.getString(Mp.HicDZW.your_voucher_code_will_generated, Long.valueOf(j10 / ((long) 1000))));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $eventAction;
        final /* synthetic */ String $eventCategory;
        final /* synthetic */ ArrayList<String> $eventLabels;
        final /* synthetic */ String $screenName;
        final /* synthetic */ String $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Context context, String str, String str2, ArrayList<String> arrayList, String str3, String str4, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$eventCategory = str;
            this.$eventAction = str2;
            this.$eventLabels = arrayList;
            this.$screenName = str3;
            this.$verticalId = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$context, this.$eventCategory, this.$eventAction, this.$eventLabels, this.$screenName, this.$verticalId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(this.$context, this.$eventCategory, this.$eventAction, this.$eventLabels, null, this.$screenName, this.$verticalId);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ClickableSpan {
        public RFQ3AA8() {
        }

        public static final void eLbhX59K(CashbackVoucherDetailsActivity cashbackVoucherDetailsActivity) {
            NestedScrollView nestedScrollView = cashbackVoucherDetailsActivity.scrollView;
            TextView textView = null;
            if (nestedScrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                nestedScrollView = null;
            }
            TextView textView2 = cashbackVoucherDetailsActivity.tvHowToRedeemText;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvHowToRedeemText");
            } else {
                textView = textView2;
            }
            nestedScrollView.scrollTo(0, textView.getBottom());
        }

        public static final void zDWsfFRp(CashbackVoucherDetailsActivity cashbackVoucherDetailsActivity) {
            NestedScrollView nestedScrollView = cashbackVoucherDetailsActivity.scrollView;
            TextView textView = null;
            if (nestedScrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                nestedScrollView = null;
            }
            TextView textView2 = cashbackVoucherDetailsActivity.tvTncLabel;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncLabel");
            } else {
                textView = textView2;
            }
            nestedScrollView.scrollTo(0, textView.getBottom());
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View textView) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            CommonMethods.eszJ2B0a.jdF33N(textView);
            TextView textView2 = CashbackVoucherDetailsActivity.this.tvHowToRedeemText;
            NestedScrollView nestedScrollView = null;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvHowToRedeemText");
                textView2 = null;
            }
            CharSequence text = textView2.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() > 0) {
                NestedScrollView nestedScrollView2 = CashbackVoucherDetailsActivity.this.scrollView;
                if (nestedScrollView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                } else {
                    nestedScrollView = nestedScrollView2;
                }
                final CashbackVoucherDetailsActivity cashbackVoucherDetailsActivity = CashbackVoucherDetailsActivity.this;
                nestedScrollView.post(new Runnable() { // from class: net.one97.paytm.vipcashback.activity.JQAVH
                    @Override // java.lang.Runnable
                    public final void run() {
                        CashbackVoucherDetailsActivity.RFQ3AA8.eLbhX59K(cashbackVoucherDetailsActivity);
                    }
                });
                return;
            }
            NestedScrollView nestedScrollView3 = CashbackVoucherDetailsActivity.this.scrollView;
            if (nestedScrollView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            } else {
                nestedScrollView = nestedScrollView3;
            }
            final CashbackVoucherDetailsActivity cashbackVoucherDetailsActivity2 = CashbackVoucherDetailsActivity.this;
            nestedScrollView.post(new Runnable() { // from class: net.one97.paytm.vipcashback.activity.Lx1jI
                @Override // java.lang.Runnable
                public final void run() {
                    CashbackVoucherDetailsActivity.RFQ3AA8.zDWsfFRp(cashbackVoucherDetailsActivity2);
                }
            });
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            ds2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(CashbackVoucherDetailsActivity.this.getApplicationContext(), Mp.LNd998w.color_00b9f5));
        }
    }

    public static final void fuOP47Cb(final CashbackVoucherDetailsActivity cashbackVoucherDetailsActivity, net.one97.paytm.vipcashback.helper.XbU7b xbU7b) {
        LottieAnimationView lottieAnimationView = cashbackVoucherDetailsActivity.loader;
        ConstraintLayout constraintLayout = null;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
            lottieAnimationView = null;
        }
        net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView);
        if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
            NestedScrollView nestedScrollView = cashbackVoucherDetailsActivity.scrollView;
            if (nestedScrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                nestedScrollView = null;
            }
            nestedScrollView.setVisibility(8);
            ConstraintLayout constraintLayout2 = cashbackVoucherDetailsActivity.bottomLayout;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
            } else {
                constraintLayout = constraintLayout2;
            }
            constraintLayout.setVisibility(8);
            CommonMethods.eszJ2B0a.h50zL1N(cashbackVoucherDetailsActivity, new Function0() { // from class: net.one97.paytm.vipcashback.activity.N1vNRFSd
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CashbackVoucherDetailsActivity.rpQQ1bZ(this.njNibPNp);
                }
            });
            return;
        }
        if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
            cashbackVoucherDetailsActivity.tEbMphw((IJRPaytmDataModel) ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) xbU7b).eszJ2B0a());
            return;
        }
        if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
            NestedScrollView nestedScrollView2 = cashbackVoucherDetailsActivity.scrollView;
            if (nestedScrollView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                nestedScrollView2 = null;
            }
            nestedScrollView2.setVisibility(8);
            ConstraintLayout constraintLayout3 = cashbackVoucherDetailsActivity.bottomLayout;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
            } else {
                constraintLayout = constraintLayout3;
            }
            constraintLayout.setVisibility(8);
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            NetworkCustomError networkCustomErrorEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) xbU7b).eszJ2B0a();
            if (networkCustomErrorEszJ2B0a == null) {
                networkCustomErrorEszJ2B0a = new NetworkCustomError();
            }
            CommonMethods.Companion.e13FQ6(companion, networkCustomErrorEszJ2B0a, cashbackVoucherDetailsActivity, Boolean.FALSE, null, 8, null);
        }
    }

    public static final void gWHlGdCk(CashbackVoucherDetailsActivity cashbackVoucherDetailsActivity, String str, String str2, String str3) {
        Intrinsics.checkNotNull(cashbackVoucherDetailsActivity, "null cannot be cast to non-null type android.app.Activity");
        if (cashbackVoucherDetailsActivity.isFinishing()) {
            return;
        }
        cashbackVoucherDetailsActivity.qfNLGfG(str, str2, str3);
    }

    private final void jLPNJQ() {
        String string = getString(Mp.HicDZW.cashback_term_and_condition);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(Mp.HicDZW.cashback_agree_term_and_condition);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2 + " " + string);
        spannableString.setSpan(new RFQ3AA8(), spannableString.length() - string.length(), spannableString.length(), 33);
        TextView textView = (TextView) findViewById(Mp.W7Cnq5.tv_agree_term_condition);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private final GradientDrawable pLwVUFgf(int backgroundColor) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, backgroundColor));
        gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 10.0f, 10.0f, 10.0f, 10.0f, 0.0f, 0.0f});
        return gradientDrawable;
    }

    public static final Unit rpQQ1bZ(CashbackVoucherDetailsActivity cashbackVoucherDetailsActivity) {
        cashbackVoucherDetailsActivity.onBackPressed();
        return Unit.INSTANCE;
    }

    private final String t6vEnjR() {
        String stringExtra;
        Intent intent = getIntent();
        return (intent == null || (stringExtra = intent.getStringExtra("siteid")) == null) ? "" : stringExtra;
    }

    public static final Unit tsE7SX(CashbackVoucherDetailsActivity cashbackVoucherDetailsActivity) {
        cashbackVoucherDetailsActivity.onBackPressed();
        return Unit.INSTANCE;
    }

    public static final void vzUOf(final CashbackVoucherDetailsActivity cashbackVoucherDetailsActivity, net.one97.paytm.vipcashback.helper.XbU7b xbU7b) {
        ShimmerFrameLayout shimmerFrameLayout = cashbackVoucherDetailsActivity.tncShimmerLayout;
        TextView textView = null;
        if (shimmerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tncShimmerLayout");
            shimmerFrameLayout = null;
        }
        shimmerFrameLayout.mTWLV();
        ShimmerFrameLayout shimmerFrameLayout2 = cashbackVoucherDetailsActivity.tncShimmerLayout;
        if (shimmerFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tncShimmerLayout");
            shimmerFrameLayout2 = null;
        }
        shimmerFrameLayout2.setVisibility(8);
        if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
            TextView textView2 = cashbackVoucherDetailsActivity.tvTncLabel;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncLabel");
                textView2 = null;
            }
            textView2.setVisibility(8);
            TextView textView3 = cashbackVoucherDetailsActivity.tvTncText;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
            } else {
                textView = textView3;
            }
            textView.setVisibility(8);
            CommonMethods.eszJ2B0a.h50zL1N(cashbackVoucherDetailsActivity, new Function0() { // from class: net.one97.paytm.vipcashback.activity.W7Cnq5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CashbackVoucherDetailsActivity.tsE7SX(this.njNibPNp);
                }
            });
            return;
        }
        if (!(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8)) {
            if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
                TextView textView4 = cashbackVoucherDetailsActivity.tvTncLabel;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTncLabel");
                    textView4 = null;
                }
                textView4.setVisibility(8);
                TextView textView5 = cashbackVoucherDetailsActivity.tvTncText;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
                } else {
                    textView = textView5;
                }
                textView.setVisibility(8);
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                NetworkCustomError networkCustomErrorEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) xbU7b).eszJ2B0a();
                if (networkCustomErrorEszJ2B0a == null) {
                    networkCustomErrorEszJ2B0a = new NetworkCustomError();
                }
                CommonMethods.Companion.e13FQ6(companion, networkCustomErrorEszJ2B0a, cashbackVoucherDetailsActivity, Boolean.FALSE, null, 8, null);
                return;
            }
            return;
        }
        Object objEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
        Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.common.entity.vipcashback.VoucherTermsResponse");
        VoucherTermsResponse voucherTermsResponse = (VoucherTermsResponse) objEszJ2B0a;
        String terms = voucherTermsResponse.getTerms();
        if (terms != null && terms.length() > 0) {
            TextView textView6 = cashbackVoucherDetailsActivity.tvTncText;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
            } else {
                textView = textView6;
            }
            textView.setText(StringsKt.trim(CommonMethods.eszJ2B0a.jNLC3lHE(voucherTermsResponse.getTerms())));
            return;
        }
        TextView textView7 = cashbackVoucherDetailsActivity.tvTncLabel;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTncLabel");
            textView7 = null;
        }
        textView7.setVisibility(8);
        TextView textView8 = cashbackVoucherDetailsActivity.tvTncText;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
        } else {
            textView = textView8;
        }
        textView.setVisibility(8);
    }

    private final void x1WJE9FH(Context context, String eventCategory, String eventAction, ArrayList eventLabels, String screenName, String verticalId) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new LNd998w(context, eventCategory, eventAction, eventLabels, screenName, verticalId, null), 2, null);
    }

    public final void b1ifR025(p411nc.W7Cnq5 resModel) {
        String ctaDeeplink;
        String termsConditions;
        String termsConditions2;
        String crossPromoCode;
        String validUpto;
        TextView textView = this.winningTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("winningTextView");
            textView = null;
        }
        textView.setText(getString(Mp.HicDZW.cb_you_won));
        try {
            String str = resModel.getFrontendRedemptionType() + " " + getString(Mp.HicDZW.worth_test, resModel.getValue());
            TextView textView2 = this.cashbackText;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackText");
                textView2 = null;
            }
            textView2.setText(str);
        } catch (Exception unused) {
            TextView textView3 = this.cashbackText;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackText");
                textView3 = null;
            }
            textView3.setText(resModel.getCrossPromoText());
        }
        if (resModel != null && (validUpto = resModel.getValidUpto()) != null) {
            if (validUpto.length() == 0) {
                jjhZYMmG();
            } else {
                TextView textView4 = this.validity;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("validity");
                    textView4 = null;
                }
                if (textView4 != null) {
                    textView4.setText(getString(Mp.HicDZW.cashback_voucher_valid_till, CommonMethods.eszJ2B0a.ceTXybVl(validUpto, "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")));
                }
            }
        }
        if (resModel == null || (crossPromoCode = resModel.getCrossPromoCode()) == null) {
            TextView textView5 = this.voucherCodeText;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView5 = null;
            }
            textView5.setVisibility(8);
            TextView textView6 = this.voucherCodeLabel;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeLabel");
                textView6 = null;
            }
            textView6.setVisibility(8);
            TextView textView7 = this.voucherCopyCode;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCopyCode");
                textView7 = null;
            }
            textView7.setVisibility(8);
        } else if (crossPromoCode.length() == 0) {
            TextView textView8 = this.voucherCodeText;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView8 = null;
            }
            textView8.setVisibility(8);
            TextView textView9 = this.voucherCodeLabel;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeLabel");
                textView9 = null;
            }
            textView9.setVisibility(8);
            TextView textView10 = this.voucherCopyCode;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCopyCode");
                textView10 = null;
            }
            textView10.setVisibility(8);
        } else {
            TextView textView11 = this.voucherCodeText;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView11 = null;
            }
            textView11.setVisibility(0);
            TextView textView12 = this.voucherCodeLabel;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeLabel");
                textView12 = null;
            }
            textView12.setVisibility(0);
            TextView textView13 = this.voucherCopyCode;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCopyCode");
                textView13 = null;
            }
            textView13.setVisibility(0);
            TextView textView14 = this.voucherCodeText;
            if (textView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView14 = null;
            }
            if (textView14 != null) {
                textView14.setText(crossPromoCode);
            }
            TextView textView15 = this.voucherCodeText;
            if (textView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView15 = null;
            }
            textView15.setBackground(xDFeab8G(Mp.LNd998w.color_07448e));
            TextView textView16 = this.voucherCopyCode;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCopyCode");
                textView16 = null;
            }
            textView16.setBackground(pLwVUFgf(Mp.LNd998w.color_00b9f5));
        }
        TextView textView17 = this.pinCodeLabel;
        if (textView17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinCodeLabel");
            textView17 = null;
        }
        textView17.setVisibility(8);
        TextView textView18 = this.pinCodeText;
        if (textView18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinCodeText");
            textView18 = null;
        }
        textView18.setVisibility(8);
        TextView textView19 = this.pinCopyCode;
        if (textView19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinCopyCode");
            textView19 = null;
        }
        textView19.setVisibility(8);
        TextView textView20 = this.tvHowToRedeemText;
        if (textView20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHowToRedeemText");
            textView20 = null;
        }
        textView20.setVisibility(8);
        TextView textView21 = this.tvHowToRedeem;
        if (textView21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHowToRedeem");
            textView21 = null;
        }
        textView21.setVisibility(8);
        if (resModel == null || (termsConditions2 = resModel.getTermsConditions()) == null) {
            TextView textView22 = this.tvTncLabel;
            if (textView22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncLabel");
                textView22 = null;
            }
            textView22.setVisibility(8);
            TextView textView23 = this.tvTncText;
            if (textView23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
                textView23 = null;
            }
            textView23.setVisibility(8);
        } else if (termsConditions2.length() == 0) {
            TextView textView24 = this.tvTncLabel;
            if (textView24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncLabel");
                textView24 = null;
            }
            textView24.setVisibility(8);
            TextView textView25 = this.tvTncText;
            if (textView25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
                textView25 = null;
            }
            textView25.setVisibility(8);
        } else {
            TextView textView26 = this.tvTncLabel;
            if (textView26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncLabel");
                textView26 = null;
            }
            textView26.setVisibility(0);
            TextView textView27 = this.tvTncText;
            if (textView27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
                textView27 = null;
            }
            textView27.setVisibility(0);
            TextView textView28 = this.tvTncText;
            if (textView28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
                textView28 = null;
            }
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            TextView textView29 = this.tvTncText;
            if (textView29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
                textView29 = null;
            }
            textView28.setText(StringsKt.trim(companion.kOOHmYh(termsConditions2, textView29)));
        }
        if (resModel != null && ((termsConditions = resModel.getTermsConditions()) == null || termsConditions.length() == 0)) {
            View view = this.seperator3;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seperator3");
                view = null;
            }
            view.setVisibility(8);
            View view2 = this.seperator4;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seperator4");
                view2 = null;
            }
            view2.setVisibility(8);
        }
        String ctaDeeplink2 = resModel.getCtaDeeplink();
        if (ctaDeeplink2 != null) {
            this.mDeepLink = ctaDeeplink2;
        }
        String cta = resModel.getCta();
        if (cta == null || cta.length() == 0 || (ctaDeeplink = resModel.getCtaDeeplink()) == null || ctaDeeplink.length() == 0) {
            ConstraintLayout constraintLayout = this.bottomLayout;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
                constraintLayout = null;
            }
            constraintLayout.setVisibility(8);
        } else {
            Button button = this.payButton;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payButton");
                button = null;
            }
            button.setVisibility(0);
            ConstraintLayout constraintLayout2 = this.bottomLayout;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
                constraintLayout2 = null;
            }
            constraintLayout2.setVisibility(0);
            Button button2 = this.payButton;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payButton");
                button2 = null;
            }
            button2.setText(resModel.getCta());
            Button button3 = this.payButton;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payButton");
                button3 = null;
            }
            button3.setOnClickListener(this);
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this), resModel.getCrossPromocodeIcon(), null, 2, null).aB0u11(Integer.valueOf(Mp.XbU7b.cashback_icon_holder)), (ImageView) findViewById(Mp.W7Cnq5.cardOfferImage), null, 2, null);
    }

    public final String dUMDR3() {
        String stringExtra;
        Intent intent = getIntent();
        return (intent == null || (stringExtra = intent.getStringExtra("client")) == null) ? "" : stringExtra;
    }

    public final void e6J7pX(String url) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)).addFlags(268435456));
        } catch (Exception unused) {
            getAi.protectt.app.security.attestation.RkpDetection.RKP_TAG java.lang.String();
        }
    }

    public final void fUgw8K() {
        p411nc.W7Cnq5 w7Cnq5;
        Intent intent = getIntent();
        if (intent != null) {
            if (intent.hasExtra("cb_promodata")) {
                Serializable serializableExtra = intent.getSerializableExtra("cb_promodata");
                Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.cashback.posttxn.CashbackCrossPromoData");
                w7Cnq5 = (p411nc.W7Cnq5) serializableExtra;
            } else {
                w7Cnq5 = null;
            }
            this.voucherData = w7Cnq5;
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NAVIGATION_BAR;
    }

    public final void j22Ow9vN() {
        String str = this.mDeepLink;
        if (str != null) {
            if (StringsKt.startsWith(str, "https://", true) || StringsKt.startsWith(str, "http://", true)) {
                e6J7pX(str);
            } else {
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(this, str);
            }
            if (pJRO5() == null) {
                TextView textView = this.voucherCodeText;
                TextView textView2 = null;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                    textView = null;
                }
                if (textView.getVisibility() == 0) {
                    CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                    TextView textView3 = this.voucherCodeText;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                    } else {
                        textView2 = textView3;
                    }
                    companion.eImdmIyv(this, new Regex("\\s").replace(textView2.getText().toString(), ""), true);
                } else {
                    TextView textView4 = this.pinCodeText;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pinCodeText");
                        textView4 = null;
                    }
                    if (textView4.getVisibility() == 0) {
                        CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
                        TextView textView5 = this.pinCodeText;
                        if (textView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pinCodeText");
                        } else {
                            textView2 = textView5;
                        }
                        companion2.eImdmIyv(this, new Regex("\\s").replace(textView2.getText().toString(), ""), true);
                    }
                }
            }
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            if (commonUtility.akPTh9t()) {
                x1WJE9FH(this, "my_vouchers", "redeem_now_clicked", rIHX3(), "/merchant-vouchers/voucher-code", commonUtility.bzHsCEa());
            } else {
                x1WJE9FH(this, "my_vouchers", "redeem_now_clicked", rIHX3(), "/cashback-offers/voucher-code", "cashback");
            }
        }
    }

    public final void jjhZYMmG() {
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        int iApplyDimension = (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics());
        TextView textView = this.voucherCodeLabel;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voucherCodeLabel");
            textView = null;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.setMargins(iApplyDimension * 2, iApplyDimension, 0, 0);
        TextView textView3 = this.voucherCodeLabel;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voucherCodeLabel");
        } else {
            textView2 = textView3;
        }
        textView2.setLayoutParams(layoutParams2);
    }

    public final String lMYBjm1Z() {
        String stringExtra;
        Intent intent = getIntent();
        return (intent == null || (stringExtra = intent.getStringExtra("redemptionType")) == null) ? "" : stringExtra;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        String string;
        if (pJRO5() != null) {
            TextView textView = (TextView) findViewById(Mp.W7Cnq5.voucherCodeText);
            if (textView.getVisibility() == 0) {
                CharSequence text = textView.getText();
                if (text == null || (string = text.toString()) == null) {
                    string = "";
                }
                String string2 = getString(Mp.HicDZW.your_voucher_code_will_be_generated_soon);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = getString(Mp.HicDZW.your_voucher_code_will_generated_msg);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                if (!TextUtils.isEmpty(string) && !string2.equals(string) && !StringsKt.contains$default((CharSequence) string, (CharSequence) string3, false, 2, (Object) null)) {
                    Db8eU7XV.MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                    CashbackVoucherDetailsResponse cashbackVoucherDetailsResponseF4bPf = mY3jR.f4bPf();
                    if (cashbackVoucherDetailsResponseF4bPf != null) {
                        MyVoucherDetailsResData response = cashbackVoucherDetailsResponseF4bPf.getResponse();
                        if (response != null) {
                            response.setCode(string);
                        }
                        MyVoucherDetailsResData response2 = cashbackVoucherDetailsResponseF4bPf.getResponse();
                        if (response2 != null) {
                            response2.setPromocode(string);
                        }
                        mY3jR.hOK23P5(cashbackVoucherDetailsResponseF4bPf);
                    }
                    Intent intent = new Intent();
                    intent.putExtra("dealCode", string);
                    setResult(-1, intent);
                    finish();
                }
            }
        }
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != null) {
            int id2 = view.getId();
            if (id2 == Mp.W7Cnq5.back_arrow) {
                onBackPressed();
                return;
            }
            if (id2 == Mp.W7Cnq5.payButton) {
                CommonMethods.eszJ2B0a.jdF33N(view);
                j22Ow9vN();
                return;
            }
            TextView textView = null;
            if (id2 == Mp.W7Cnq5.pinCopyCode) {
                if (this.isExpiredCondition) {
                    return;
                }
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                companion.jdF33N(view);
                TextView textView2 = this.pinCopyCode;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pinCopyCode");
                    textView2 = null;
                }
                int i10 = Mp.LNd998w.color_refereeMessage;
                textView2.setBackground(pLwVUFgf(i10));
                TextView textView3 = this.pinCopyCode;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pinCopyCode");
                    textView3 = null;
                }
                textView3.setText(getString(Mp.HicDZW.cashback_pin_copied));
                TextView textView4 = this.pinCodeText;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pinCodeText");
                    textView4 = null;
                }
                textView4.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this, Mp.LNd998w.cashback_E5E5E5));
                TextView textView5 = this.pinCodeText;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pinCodeText");
                    textView5 = null;
                }
                textView5.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, i10));
                TextView textView6 = this.pinCodeText;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pinCodeText");
                    textView6 = null;
                }
                textView6.setBackground(xDFeab8G(i10));
                TextView textView7 = this.pinCodeText;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pinCodeText");
                } else {
                    textView = textView7;
                }
                companion.eImdmIyv(this, new Regex("\\s").replace(textView.getText().toString(), ""), true);
                return;
            }
            if (id2 != Mp.W7Cnq5.voucherCopyCode || this.isExpiredCondition) {
                return;
            }
            CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
            companion2.jdF33N(view);
            TextView textView8 = this.voucherCopyCode;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCopyCode");
                textView8 = null;
            }
            int i11 = Mp.LNd998w.color_refereeMessage;
            textView8.setBackground(pLwVUFgf(i11));
            TextView textView9 = this.voucherCopyCode;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCopyCode");
                textView9 = null;
            }
            textView9.setText(getString(Mp.HicDZW.cashback_code_copied));
            TextView textView10 = this.voucherCodeText;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView10 = null;
            }
            textView10.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this, Mp.LNd998w.cashback_E5E5E5));
            TextView textView11 = this.voucherCodeText;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView11 = null;
            }
            textView11.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, i11));
            TextView textView12 = this.voucherCodeText;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView12 = null;
            }
            textView12.setBackground(xDFeab8G(i11));
            TextView textView13 = this.voucherCodeText;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
            } else {
                textView = textView13;
            }
            companion2.eImdmIyv(this, new Regex("\\s").replace(textView.getText().toString(), ""), true);
            companion2.sgCXktTD(this, "voucher_code_copy_clicked", rIHX3());
        }
    }

    @Override // net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        nimiGA(Kc.RFQ3AA8.color_002d90);
        setContentView(Mp.GU39Hcg.layout_voucher_detail);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.uTIfLNK0();
        }
        fUgw8K();
        int i10 = Mp.W7Cnq5.back_arrow;
        ((ImageView) findViewById(i10)).setOnClickListener(this);
        RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
        View viewFindViewById = findViewById(i10);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        Button button = null;
        RNKsLmd.eLbhX59K(rNKsLmd, viewFindViewById, 0, 2, null);
        this.voucherCopyCode = (TextView) findViewById(Mp.W7Cnq5.voucherCopyCode);
        this.pinCopyCode = (TextView) findViewById(Mp.W7Cnq5.pinCopyCode);
        this.payButton = (Button) findViewById(Mp.W7Cnq5.payButton);
        this.scrollView = (NestedScrollView) findViewById(Mp.W7Cnq5.scrollView);
        this.bottomLayout = (ConstraintLayout) findViewById(Mp.W7Cnq5.bottomLayout);
        this.tncShimmerLayout = (ShimmerFrameLayout) findViewById(Mp.W7Cnq5.shimmer_layout);
        this.loader = (LottieAnimationView) findViewById(Mp.W7Cnq5.loader);
        this.winningTextView = (TextView) findViewById(Mp.W7Cnq5.winningTextView);
        this.cashbackText = (TextView) findViewById(Mp.W7Cnq5.cashbackText);
        this.validity = (TextView) findViewById(Mp.W7Cnq5.validity);
        this.voucherCodeText = (TextView) findViewById(Mp.W7Cnq5.voucherCodeText);
        this.voucherCodeLabel = (TextView) findViewById(Mp.W7Cnq5.voucherCodeLabel);
        this.pinCodeLabel = (TextView) findViewById(Mp.W7Cnq5.pinCodeLabel);
        this.pinCodeText = (TextView) findViewById(Mp.W7Cnq5.pinCodeText);
        this.tvHowToRedeemText = (TextView) findViewById(Mp.W7Cnq5.tv_how_to_redeem_text);
        this.tvHowToRedeem = (TextView) findViewById(Mp.W7Cnq5.tv_how_to_redeem);
        this.seperator5 = findViewById(Mp.W7Cnq5.seperator5);
        this.tvTncLabel = (TextView) findViewById(Mp.W7Cnq5.tv_tnc_label);
        this.tvTncText = (TextView) findViewById(Mp.W7Cnq5.tv_tnc_text);
        this.seperator3 = findViewById(Mp.W7Cnq5.seperator3);
        this.seperator4 = findViewById(Mp.W7Cnq5.seperator4);
        this.seperator2 = findViewById(Mp.W7Cnq5.seperator2);
        TextView textView = this.voucherCopyCode;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voucherCopyCode");
            textView = null;
        }
        textView.setOnClickListener(this);
        TextView textView2 = this.pinCopyCode;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinCopyCode");
            textView2 = null;
        }
        textView2.setOnClickListener(this);
        Button button2 = this.payButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payButton");
        } else {
            button = button2;
        }
        button.setOnClickListener(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle savedInstanceState) {
        ZKBAd zKBAdWsnPLH;
        super.onPostCreate(savedInstanceState);
        NestedScrollView nestedScrollView = this.scrollView;
        LottieAnimationView lottieAnimationView = null;
        if (nestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            nestedScrollView = null;
        }
        nestedScrollView.setVisibility(8);
        ConstraintLayout constraintLayout = this.bottomLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(8);
        ShimmerFrameLayout shimmerFrameLayout = this.tncShimmerLayout;
        if (shimmerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tncShimmerLayout");
            shimmerFrameLayout = null;
        }
        shimmerFrameLayout.setVisibility(8);
        CashbackVoucherDetailsResponse cashbackVoucherDetailsResponsePJRO5 = pJRO5();
        if (cashbackVoucherDetailsResponsePJRO5 != null) {
            qOG2riO(cashbackVoucherDetailsResponsePJRO5);
            return;
        }
        p411nc.W7Cnq5 w7Cnq5 = this.voucherData;
        if (w7Cnq5 != null) {
            b1ifR025(w7Cnq5);
        } else {
            LottieAnimationView lottieAnimationView2 = this.loader;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loader");
            } else {
                lottieAnimationView = lottieAnimationView2;
            }
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView);
            Application application = getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            MyVoucherDetailsViewModel myVoucherDetailsViewModel = (MyVoucherDetailsViewModel) FtRxP0tp.zDWsfFRp(this, new p210gq.MY3jR(application, rVVCuD(), t6vEnjR(), dUMDR3(), lMYBjm1Z())).eszJ2B0a(MyVoucherDetailsViewModel.class);
            this.mVoucherDetailsViewModel = myVoucherDetailsViewModel;
            if (myVoucherDetailsViewModel != null && (zKBAdWsnPLH = myVoucherDetailsViewModel.wsnPLH()) != null) {
                zKBAdWsnPLH.observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.activity.LNd998w
                    @Override // androidx.lifecycle.RNKsLmd
                    public final void onChanged(Object obj) {
                        CashbackVoucherDetailsActivity.fuOP47Cb(this.njNibPNp, (net.one97.paytm.vipcashback.helper.XbU7b) obj);
                    }
                });
            }
        }
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendOpenScreenWithDeviceInfo("/merchant-vouchers/code", CommonUtility.eszJ2B0a.bzHsCEa(), this);
    }

    public final CashbackVoucherDetailsResponse pJRO5() {
        Intent intent = getIntent();
        if (intent == null || !intent.hasExtra("cb_scratch_card_data")) {
            return null;
        }
        Serializable serializableExtra = intent.getSerializableExtra("cb_scratch_card_data");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.common.entity.vipcashback.CashbackVoucherDetailsResponse");
        return (CashbackVoucherDetailsResponse) serializableExtra;
    }

    public final void qOG2riO(CashbackVoucherDetailsResponse cashbackVoucherDetailsResponse) {
        tEbMphw(cashbackVoucherDetailsResponse);
    }

    public final void qfNLGfG(final String dealId, final String clientId, final String clientReferenceId) {
        Intrinsics.checkNotNullParameter(dealId, "dealId");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientReferenceId, "clientReferenceId");
        MyVoucherDetailsViewModel myVoucherDetailsViewModel = this.mVoucherDetailsViewModel;
        if (myVoucherDetailsViewModel == null || myVoucherDetailsViewModel.getCounter() >= 2) {
            return;
        }
        myVoucherDetailsViewModel.q621agW(dealId, clientId, clientReferenceId).observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.activity.GU39Hcg
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                CashbackVoucherDetailsActivity.iKLSkMU1(this.njNibPNp, dealId, clientId, clientReferenceId, (net.one97.paytm.vipcashback.helper.XbU7b) obj);
            }
        });
    }

    public final ArrayList rIHX3() {
        String savingsText;
        String title;
        ArrayList arrayList = new ArrayList();
        MyVoucherDetailsResData myVoucherDetailsResData = this.resModel;
        if (myVoucherDetailsResData != null && (title = myVoucherDetailsResData.getTitle()) != null) {
            arrayList.add(title);
        }
        arrayList.add(this.isExpiredCondition ? "expired" : "active");
        MyVoucherDetailsResData myVoucherDetailsResData2 = this.resModel;
        if (myVoucherDetailsResData2 != null && (savingsText = myVoucherDetailsResData2.getSavingsText()) != null) {
            arrayList.add(savingsText);
        }
        return arrayList;
    }

    public final void rNBr2J6(final String dealId, final String clientId, final String clientReferenceId) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.activity.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                CashbackVoucherDetailsActivity.gWHlGdCk(this.njNibPNp, dealId, clientId, clientReferenceId);
            }
        }, SprintConfig.DEFAULT_CACHE_TIMEOUT);
    }

    /* JADX WARN: Code duplicated, block: B:225:0x033f  */
    /* JADX WARN: Code duplicated, block: B:227:0x0343  */
    /* JADX WARN: Code duplicated, block: B:230:0x034e  */
    /* JADX WARN: Code duplicated, block: B:404:0x058f  */
    /* JADX WARN: Code duplicated, block: B:406:0x0593  */
    /* JADX WARN: Code duplicated, block: B:478:0x06d4  */
    public final void tEbMphw(IJRPaytmDataModel data) {
        TextView textView;
        TextView textView2;
        String termsUrl;
        Unit unit;
        ZKBAd zKBAdMdZSo;
        ConstraintLayout constraintLayout;
        boolean z10;
        String dealId;
        String clientId;
        String clientReferenceId;
        boolean z11;
        Button button;
        TextView textView3;
        String redemptionType;
        String validUpto;
        String str;
        String validity;
        String redemptionTermsText;
        String promocode;
        String secret;
        String secret2;
        String earnedForText;
        String bgImage;
        String deeplink;
        NestedScrollView nestedScrollView = this.scrollView;
        if (nestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            nestedScrollView = null;
        }
        nestedScrollView.setVisibility(0);
        Unit unit2 = Unit.INSTANCE;
        ConstraintLayout constraintLayout2 = this.bottomLayout;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
            constraintLayout2 = null;
        }
        constraintLayout2.setVisibility(0);
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.common.entity.vipcashback.CashbackVoucherDetailsResponse");
        MyVoucherDetailsResData response = ((CashbackVoucherDetailsResponse) data).getResponse();
        this.resModel = response;
        if (response != null && (deeplink = response.getDeeplink()) != null) {
            this.mDeepLink = deeplink;
        }
        MyVoucherDetailsResData myVoucherDetailsResData = this.resModel;
        if (myVoucherDetailsResData != null && (bgImage = myVoucherDetailsResData.getBgImage()) != null && bgImage.length() != 0) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this), bgImage, null, 2, null), (ImageView) findViewById(Mp.W7Cnq5.cardImage), null, 2, null);
        }
        MyVoucherDetailsResData myVoucherDetailsResData2 = this.resModel;
        if (myVoucherDetailsResData2 != null && (earnedForText = myVoucherDetailsResData2.getEarnedForText()) != null) {
            TextView textView4 = this.cashbackText;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackText");
                textView4 = null;
            }
            textView4.setText(getString(Mp.HicDZW.voucher_won_label, StringsKt.decapitalize(earnedForText)));
        }
        MyVoucherDetailsResData myVoucherDetailsResData3 = this.resModel;
        if (myVoucherDetailsResData3 == null || (secret = myVoucherDetailsResData3.getSecret()) == null) {
            TextView textView5 = this.pinCodeLabel;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCodeLabel");
                textView5 = null;
            }
            textView5.setVisibility(8);
            TextView textView6 = this.pinCodeText;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCodeText");
                textView6 = null;
            }
            textView6.setVisibility(8);
            TextView textView7 = this.pinCopyCode;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCopyCode");
                textView7 = null;
            }
            textView7.setVisibility(8);
        } else if (secret.length() == 0) {
            TextView textView8 = this.pinCodeLabel;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCodeLabel");
                textView8 = null;
            }
            textView8.setVisibility(8);
            TextView textView9 = this.pinCodeText;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCodeText");
                textView9 = null;
            }
            textView9.setVisibility(8);
            TextView textView10 = this.pinCopyCode;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCopyCode");
                textView10 = null;
            }
            textView10.setVisibility(8);
        } else {
            TextView textView11 = this.pinCodeLabel;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCodeLabel");
                textView11 = null;
            }
            textView11.setVisibility(0);
            TextView textView12 = this.pinCodeText;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCodeText");
                textView12 = null;
            }
            textView12.setVisibility(0);
            TextView textView13 = this.pinCopyCode;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCopyCode");
                textView13 = null;
            }
            textView13.setVisibility(0);
            TextView textView14 = this.pinCodeText;
            if (textView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCodeText");
                textView14 = null;
            }
            textView14.setBackground(xDFeab8G(Mp.LNd998w.color_07448e));
            TextView textView15 = this.pinCopyCode;
            if (textView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCopyCode");
                textView15 = null;
            }
            textView15.setBackground(pLwVUFgf(Mp.LNd998w.color_00b9f5));
            TextView textView16 = this.pinCodeText;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCodeText");
                textView16 = null;
            }
            MyVoucherDetailsResData myVoucherDetailsResData4 = this.resModel;
            textView16.setText((myVoucherDetailsResData4 == null || (secret2 = myVoucherDetailsResData4.getSecret()) == null) ? null : new Regex(p497q7.SFMiYa.ELLIPSIZE).replace(secret2, "$0 "));
        }
        MyVoucherDetailsResData myVoucherDetailsResData5 = this.resModel;
        if (myVoucherDetailsResData5 == null || (promocode = myVoucherDetailsResData5.getPromocode()) == null) {
            TextView textView17 = this.voucherCodeText;
            if (textView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView17 = null;
            }
            textView17.setVisibility(8);
            TextView textView18 = this.voucherCodeLabel;
            if (textView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeLabel");
                textView18 = null;
            }
            textView18.setVisibility(8);
            TextView textView19 = this.voucherCopyCode;
            if (textView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCopyCode");
                textView19 = null;
            }
            textView19.setVisibility(8);
        } else if (promocode.length() == 0) {
            TextView textView20 = this.voucherCodeText;
            if (textView20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView20 = null;
            }
            textView20.setVisibility(8);
            TextView textView21 = this.voucherCodeLabel;
            if (textView21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeLabel");
                textView21 = null;
            }
            textView21.setVisibility(8);
            TextView textView22 = this.voucherCopyCode;
            if (textView22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCopyCode");
                textView22 = null;
            }
            textView22.setVisibility(8);
        } else {
            TextView textView23 = this.voucherCodeText;
            if (textView23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView23 = null;
            }
            textView23.setVisibility(0);
            TextView textView24 = this.voucherCodeLabel;
            if (textView24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeLabel");
                textView24 = null;
            }
            textView24.setVisibility(0);
            TextView textView25 = this.voucherCopyCode;
            if (textView25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCopyCode");
                textView25 = null;
            }
            textView25.setVisibility(0);
            TextView textView26 = this.voucherCodeText;
            if (textView26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView26 = null;
            }
            if (textView26 != null) {
                textView26.setText(promocode);
            }
            TextView textView27 = this.voucherCodeText;
            if (textView27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView27 = null;
            }
            textView27.setBackground(xDFeab8G(Mp.LNd998w.color_07448e));
            TextView textView28 = this.voucherCopyCode;
            if (textView28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCopyCode");
                textView28 = null;
            }
            textView28.setBackground(pLwVUFgf(Mp.LNd998w.color_00b9f5));
        }
        MyVoucherDetailsResData myVoucherDetailsResData6 = this.resModel;
        if (myVoucherDetailsResData6 == null || (redemptionTermsText = myVoucherDetailsResData6.getRedemptionTermsText()) == null) {
            View view = this.seperator5;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seperator5");
                view = null;
            }
            view.setVisibility(8);
            TextView textView29 = this.tvHowToRedeemText;
            if (textView29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvHowToRedeemText");
                textView29 = null;
            }
            textView29.setVisibility(8);
            TextView textView30 = this.tvHowToRedeem;
            if (textView30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvHowToRedeem");
                textView30 = null;
            }
            textView30.setVisibility(8);
        } else if (redemptionTermsText.length() == 0) {
            View view2 = this.seperator5;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seperator5");
                view2 = null;
            }
            view2.setVisibility(8);
            TextView textView31 = this.tvHowToRedeemText;
            if (textView31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvHowToRedeemText");
                textView31 = null;
            }
            textView31.setVisibility(8);
            TextView textView32 = this.tvHowToRedeem;
            if (textView32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvHowToRedeem");
                textView32 = null;
            }
            textView32.setVisibility(8);
        } else {
            TextView textView33 = this.tvHowToRedeemText;
            if (textView33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvHowToRedeemText");
                textView33 = null;
            }
            textView33.setVisibility(0);
            TextView textView34 = this.tvHowToRedeem;
            if (textView34 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvHowToRedeem");
                textView34 = null;
            }
            textView34.setVisibility(0);
            TextView textView35 = this.tvHowToRedeemText;
            if (textView35 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvHowToRedeemText");
                textView35 = null;
            }
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            TextView textView36 = this.tvHowToRedeemText;
            if (textView36 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvHowToRedeemText");
                textView36 = null;
            }
            textView35.setText(StringsKt.trim(companion.kOOHmYh(redemptionTermsText, textView36)));
        }
        MyVoucherDetailsResData myVoucherDetailsResData7 = this.resModel;
        String termsText = myVoucherDetailsResData7 != null ? myVoucherDetailsResData7.getTermsText() : null;
        if (termsText == null || termsText.length() == 0) {
            MyVoucherDetailsResData myVoucherDetailsResData8 = this.resModel;
            String termsUrl2 = myVoucherDetailsResData8 != null ? myVoucherDetailsResData8.getTermsUrl() : null;
            if (termsUrl2 == null || termsUrl2.length() == 0) {
                TextView textView37 = this.tvTncLabel;
                if (textView37 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTncLabel");
                    textView37 = null;
                }
                textView37.setVisibility(8);
                TextView textView38 = this.tvTncText;
                if (textView38 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
                    textView38 = null;
                }
                textView38.setVisibility(8);
            } else {
                MyVoucherDetailsResData myVoucherDetailsResData9 = this.resModel;
                if (myVoucherDetailsResData9 == null || (termsUrl = myVoucherDetailsResData9.getTermsUrl()) == null) {
                    textView = this.tvTncLabel;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvTncLabel");
                        textView = null;
                    }
                    textView.setVisibility(8);
                    textView2 = this.tvTncText;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
                        textView2 = null;
                    }
                    textView2.setVisibility(8);
                } else {
                    TextView textView39 = this.tvTncLabel;
                    if (textView39 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvTncLabel");
                        textView39 = null;
                    }
                    textView39.setVisibility(0);
                    TextView textView40 = this.tvTncText;
                    if (textView40 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
                        textView40 = null;
                    }
                    textView40.setVisibility(0);
                    ShimmerFrameLayout shimmerFrameLayout = this.tncShimmerLayout;
                    if (shimmerFrameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tncShimmerLayout");
                        shimmerFrameLayout = null;
                    }
                    shimmerFrameLayout.setVisibility(0);
                    ShimmerFrameLayout shimmerFrameLayout2 = this.tncShimmerLayout;
                    if (shimmerFrameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tncShimmerLayout");
                        shimmerFrameLayout2 = null;
                    }
                    if (shimmerFrameLayout2 != null) {
                        shimmerFrameLayout2.yxejkub();
                    }
                    MyVoucherDetailsViewModel myVoucherDetailsViewModel = this.mVoucherDetailsViewModel;
                    if (myVoucherDetailsViewModel == null || (zKBAdMdZSo = myVoucherDetailsViewModel.mdZSo(termsUrl)) == null) {
                        unit = null;
                    } else {
                        zKBAdMdZSo.observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.activity.XbU7b
                            @Override // androidx.lifecycle.RNKsLmd
                            public final void onChanged(Object obj) {
                                CashbackVoucherDetailsActivity.vzUOf(this.njNibPNp, (net.one97.paytm.vipcashback.helper.XbU7b) obj);
                            }
                        });
                        unit = Unit.INSTANCE;
                    }
                    if (unit == null) {
                        textView = this.tvTncLabel;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvTncLabel");
                            textView = null;
                        }
                        textView.setVisibility(8);
                        textView2 = this.tvTncText;
                        if (textView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
                            textView2 = null;
                        }
                        textView2.setVisibility(8);
                    }
                }
            }
        } else {
            TextView textView41 = this.tvTncLabel;
            if (textView41 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncLabel");
                textView41 = null;
            }
            textView41.setVisibility(0);
            TextView textView42 = this.tvTncText;
            if (textView42 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
                textView42 = null;
            }
            textView42.setVisibility(0);
            TextView textView43 = this.tvTncText;
            if (textView43 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
                textView43 = null;
            }
            CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
            MyVoucherDetailsResData myVoucherDetailsResData10 = this.resModel;
            String termsText2 = myVoucherDetailsResData10 != null ? myVoucherDetailsResData10.getTermsText() : null;
            TextView textView44 = this.tvTncText;
            if (textView44 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
                textView44 = null;
            }
            textView43.setText(StringsKt.trim(companion2.kOOHmYh(termsText2, textView44)));
        }
        MyVoucherDetailsResData myVoucherDetailsResData11 = this.resModel;
        if (myVoucherDetailsResData11 != null) {
            String termsText3 = myVoucherDetailsResData11 != null ? myVoucherDetailsResData11.getTermsText() : null;
            if (termsText3 == null || termsText3.length() == 0) {
                MyVoucherDetailsResData myVoucherDetailsResData12 = this.resModel;
                String redemptionTermsText2 = myVoucherDetailsResData12 != null ? myVoucherDetailsResData12.getRedemptionTermsText() : null;
                if (redemptionTermsText2 == null || redemptionTermsText2.length() == 0) {
                    View view3 = this.seperator3;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seperator3");
                        view3 = null;
                    }
                    view3.setVisibility(8);
                    View view4 = this.seperator4;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seperator4");
                        view4 = null;
                    }
                    view4.setVisibility(8);
                }
            }
        }
        MyVoucherDetailsResData myVoucherDetailsResData13 = this.resModel;
        if (myVoucherDetailsResData13 != null && (redemptionType = myVoucherDetailsResData13.getRedemptionType()) != null) {
            if (Intrinsics.areEqual("VOUCHER", redemptionType)) {
                MyVoucherDetailsResData myVoucherDetailsResData14 = this.resModel;
                String title = myVoucherDetailsResData14 != null ? myVoucherDetailsResData14.getTitle() : null;
                if (title == null || title.length() == 0) {
                    String string = getString(Mp.HicDZW.cb_voucher);
                    MyVoucherDetailsResData myVoucherDetailsResData15 = this.resModel;
                    str = string + " " + (myVoucherDetailsResData15 != null ? myVoucherDetailsResData15.getSavingsText() : null);
                } else {
                    MyVoucherDetailsResData myVoucherDetailsResData16 = this.resModel;
                    String title2 = myVoucherDetailsResData16 != null ? myVoucherDetailsResData16.getTitle() : null;
                    String string2 = getString(Mp.HicDZW.cb_voucher);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String lowerCase = string2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    MyVoucherDetailsResData myVoucherDetailsResData17 = this.resModel;
                    str = title2 + " " + lowerCase + " " + (myVoucherDetailsResData17 != null ? myVoucherDetailsResData17.getSavingsText() : null);
                }
                TextView textView45 = this.winningTextView;
                if (textView45 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("winningTextView");
                    textView45 = null;
                }
                if (textView45 != null) {
                    net.one97.paytm.referral.utility.RFQ3AA8.osx7Pl0E(textView45, str);
                }
                MyVoucherDetailsResData myVoucherDetailsResData18 = this.resModel;
                if (myVoucherDetailsResData18 == null || (validity = myVoucherDetailsResData18.getValidity()) == null) {
                    TextView textView46 = this.validity;
                    if (textView46 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("validity");
                        textView46 = null;
                    }
                    if (textView46 != null) {
                        textView46.setVisibility(8);
                    }
                    View view5 = this.seperator2;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seperator2");
                        view5 = null;
                    }
                    view5.setVisibility(8);
                } else if (validity.length() == 0) {
                    TextView textView47 = this.validity;
                    if (textView47 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("validity");
                        textView47 = null;
                    }
                    if (textView47 != null) {
                        textView47.setVisibility(8);
                    }
                    View view6 = this.seperator2;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seperator2");
                        view6 = null;
                    }
                    view6.setVisibility(8);
                } else {
                    TextView textView48 = this.validity;
                    if (textView48 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("validity");
                        textView48 = null;
                    }
                    if (textView48 != null) {
                        textView48.setText(validity);
                    }
                }
            } else {
                TextView textView49 = this.winningTextView;
                if (textView49 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("winningTextView");
                    textView49 = null;
                }
                if (textView49 != null) {
                    MyVoucherDetailsResData myVoucherDetailsResData19 = this.resModel;
                    net.one97.paytm.referral.utility.RFQ3AA8.osx7Pl0E(textView49, myVoucherDetailsResData19 != null ? myVoucherDetailsResData19.getDescriptionText() : null);
                }
                MyVoucherDetailsResData myVoucherDetailsResData20 = this.resModel;
                if (myVoucherDetailsResData20 == null || (validUpto = myVoucherDetailsResData20.getValidUpto()) == null) {
                    jjhZYMmG();
                    TextView textView50 = this.validity;
                    if (textView50 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("validity");
                        textView50 = null;
                    }
                    if (textView50 != null) {
                        textView50.setVisibility(8);
                    }
                    View view7 = this.seperator2;
                    if (view7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seperator2");
                        view7 = null;
                    }
                    view7.setVisibility(8);
                } else if (validUpto.length() == 0) {
                    jjhZYMmG();
                    TextView textView51 = this.validity;
                    if (textView51 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("validity");
                        textView51 = null;
                    }
                    if (textView51 != null) {
                        textView51.setVisibility(8);
                    }
                    View view8 = this.seperator2;
                    if (view8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seperator2");
                        view8 = null;
                    }
                    view8.setVisibility(8);
                } else {
                    TextView textView52 = this.validity;
                    if (textView52 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("validity");
                        textView52 = null;
                    }
                    if (textView52 != null) {
                        textView52.setText(getString(Mp.HicDZW.cashback_voucher_valid_till, CommonMethods.eszJ2B0a.f4bPf(validUpto, "yyyy-MM-dd'T'HH:mm:ss.SSSZ", "dd MMM yyyy")));
                    }
                }
            }
        }
        MyVoucherDetailsResData myVoucherDetailsResData21 = this.resModel;
        String cta = myVoucherDetailsResData21 != null ? myVoucherDetailsResData21.getCta() : null;
        if (cta == null || cta.length() == 0) {
            constraintLayout = this.bottomLayout;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
                constraintLayout = null;
            }
            constraintLayout.setVisibility(8);
        } else {
            MyVoucherDetailsResData myVoucherDetailsResData22 = this.resModel;
            String deeplink2 = myVoucherDetailsResData22 != null ? myVoucherDetailsResData22.getDeeplink() : null;
            if (deeplink2 == null || deeplink2.length() == 0) {
                constraintLayout = this.bottomLayout;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
                    constraintLayout = null;
                }
                constraintLayout.setVisibility(8);
            } else {
                MyVoucherDetailsResData myVoucherDetailsResData23 = this.resModel;
                String promocode2 = myVoucherDetailsResData23 != null ? myVoucherDetailsResData23.getPromocode() : null;
                if (promocode2 == null || StringsKt.isBlank(promocode2)) {
                    constraintLayout = this.bottomLayout;
                    if (constraintLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
                        constraintLayout = null;
                    }
                    constraintLayout.setVisibility(8);
                } else {
                    Button button2 = this.payButton;
                    if (button2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("payButton");
                        button2 = null;
                    }
                    button2.setVisibility(0);
                    ConstraintLayout constraintLayout3 = this.bottomLayout;
                    if (constraintLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
                        constraintLayout3 = null;
                    }
                    constraintLayout3.setVisibility(0);
                    Button button3 = this.payButton;
                    if (button3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("payButton");
                        button3 = null;
                    }
                    MyVoucherDetailsResData myVoucherDetailsResData24 = this.resModel;
                    button3.setText(myVoucherDetailsResData24 != null ? myVoucherDetailsResData24.getCta() : null);
                    Button button4 = this.payButton;
                    if (button4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("payButton");
                        button4 = null;
                    }
                    button4.setOnClickListener(this);
                }
            }
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this);
        MyVoucherDetailsResData myVoucherDetailsResData25 = this.resModel;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, myVoucherDetailsResData25 != null ? myVoucherDetailsResData25.getIcon() : null, null, 2, null).aB0u11(Integer.valueOf(Mp.XbU7b.cashback_icon_holder)), (ImageView) findViewById(Mp.W7Cnq5.cardOfferImage), null, 2, null);
        MyVoucherDetailsResData myVoucherDetailsResData26 = this.resModel;
        String promocode3 = myVoucherDetailsResData26 != null ? myVoucherDetailsResData26.getPromocode() : null;
        if ((promocode3 == null || StringsKt.isBlank(promocode3)) && pJRO5() != null) {
            TextView textView53 = this.voucherCodeText;
            if (textView53 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView53 = null;
            }
            z10 = false;
            textView53.setVisibility(0);
            TextView textView54 = this.voucherCodeLabel;
            if (textView54 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeLabel");
                textView54 = null;
            }
            textView54.setVisibility(0);
            TextView textView55 = this.voucherCodeText;
            if (textView55 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView55 = null;
            }
            textView55.setText(getString(Mp.HicDZW.your_voucher_code_will_be_generated_soon));
            TextView textView56 = this.voucherCodeText;
            if (textView56 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView56 = null;
            }
            int i10 = Mp.LNd998w.cashback_voucher_grey_color;
            textView56.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, i10));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(4.0f);
            gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, i10));
            TextView textView57 = this.voucherCodeText;
            if (textView57 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView57 = null;
            }
            textView57.setBackground(gradientDrawable);
            TextView textView58 = this.voucherCodeText;
            if (textView58 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView58 = null;
            }
            textView58.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, Mp.LNd998w.color_E0F5FD));
            v5dmPkk(new AAnYcst().start());
            MyVoucherDetailsResData myVoucherDetailsResData27 = this.resModel;
            if (myVoucherDetailsResData27 != null && (dealId = myVoucherDetailsResData27.getDealId()) != null) {
                Application application = getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                String str2 = "";
                this.mVoucherDetailsViewModel = (MyVoucherDetailsViewModel) FtRxP0tp.zDWsfFRp(this, new p210gq.MY3jR(application, "", "", "", "")).eszJ2B0a(MyVoucherDetailsViewModel.class);
                MyVoucherDetailsResData myVoucherDetailsResData28 = this.resModel;
                if (myVoucherDetailsResData28 == null || (clientId = myVoucherDetailsResData28.getClientId()) == null) {
                    clientId = "";
                }
                MyVoucherDetailsResData myVoucherDetailsResData29 = this.resModel;
                if (myVoucherDetailsResData29 != null && (clientReferenceId = myVoucherDetailsResData29.getClientReferenceId()) != null) {
                    str2 = clientReferenceId;
                }
                qfNLGfG(dealId, clientId, str2);
            }
        } else {
            z10 = false;
        }
        MyVoucherDetailsResData myVoucherDetailsResData30 = this.resModel;
        if (StringsKt.equals(myVoucherDetailsResData30 != null ? myVoucherDetailsResData30.getStatus() : null, this.STATUS_EXPIRED, true)) {
            z11 = true;
        } else {
            MyVoucherDetailsResData myVoucherDetailsResData31 = this.resModel;
            if (StringsKt.equals(myVoucherDetailsResData31 != null ? myVoucherDetailsResData31.getStatus() : null, this.STATUS_USED, true)) {
                z11 = true;
            } else {
                MyVoucherDetailsResData myVoucherDetailsResData32 = this.resModel;
                if (StringsKt.equals(myVoucherDetailsResData32 != null ? myVoucherDetailsResData32.getStatus() : null, this.STATUS_INACTIVE, true)) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
            }
        }
        this.isExpiredCondition = z11;
        if (z11) {
            TextView textView59 = this.voucherCodeText;
            if (textView59 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView59 = null;
            }
            int i11 = Mp.LNd998w.color_4c8ba6c1;
            textView59.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, i11));
            Button button5 = this.payButton;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payButton");
                button5 = null;
            }
            Drawable background = button5.getBackground();
            Drawable drawableMutate = background != null ? background.mutate() : null;
            Intrinsics.checkNotNull(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            GradientDrawable gradientDrawable2 = (GradientDrawable) drawableMutate;
            gradientDrawable2.setStroke(3, fc6oya3h.RFQ3AA8.eLbhX59K(this, Kc.RFQ3AA8.light_grey));
            gradientDrawable2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, i11));
            Button button6 = this.payButton;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payButton");
                button = null;
            } else {
                button = button6;
            }
            button.setOnClickListener(null);
            Button button7 = this.payButton;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payButton");
                button7 = null;
            }
            button7.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, Mp.LNd998w.cashback_color_ffffff));
            TextView textView60 = this.voucherCopyCode;
            if (textView60 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCopyCode");
                textView60 = null;
            }
            int i12 = Mp.LNd998w.color_refereeMessage;
            textView60.setBackground(pLwVUFgf(i12));
            TextView textView61 = this.voucherCopyCode;
            if (textView61 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCopyCode");
                textView61 = null;
            }
            int i13 = Mp.HicDZW.cashback_code;
            textView61.setText(getString(i13));
            TextView textView62 = this.voucherCodeText;
            if (textView62 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView62 = null;
            }
            int i14 = Mp.LNd998w.cashback_E5E5E5;
            textView62.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this, i14));
            TextView textView63 = this.voucherCodeText;
            if (textView63 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView63 = null;
            }
            textView63.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, i12));
            TextView textView64 = this.voucherCodeText;
            if (textView64 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView64 = null;
            }
            textView64.setBackground(xDFeab8G(i12));
            TextView textView65 = this.pinCopyCode;
            if (textView65 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCopyCode");
                textView65 = null;
            }
            textView65.setBackground(pLwVUFgf(i12));
            TextView textView66 = this.pinCopyCode;
            if (textView66 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCopyCode");
                textView66 = null;
            }
            textView66.setText(getString(i13));
            TextView textView67 = this.pinCodeText;
            if (textView67 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCodeText");
                textView67 = null;
            }
            textView67.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this, i14));
            TextView textView68 = this.pinCodeText;
            if (textView68 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCodeText");
                textView68 = null;
            }
            textView68.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, i12));
            TextView textView69 = this.pinCodeText;
            if (textView69 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCodeText");
                textView3 = null;
            } else {
                textView3 = textView69;
            }
            textView3.setBackground(xDFeab8G(i12));
        }
        CommonMethods.eszJ2B0a.sgCXktTD(this, "voucher_card_clicked", rIHX3());
        jLPNJQ();
    }

    public final CountDownTimer utI2b6() {
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            return countDownTimer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
        return null;
    }

    public final void v5dmPkk(CountDownTimer countDownTimer) {
        Intrinsics.checkNotNullParameter(countDownTimer, "<set-?>");
        this.countDownTimer = countDownTimer;
    }

    public final void vuQglJb(String reason) {
        x1WJE9FH(this, "my_vouchers", "code_generated", CollectionsKt.arrayListOf(reason), "/cashback-offers/vouchers-code", "cashback_voucher");
    }

    public final void wF4dOnYr(String reason) {
        x1WJE9FH(this, "my_vouchers", "code_not_generated", CollectionsKt.arrayListOf(reason), "/cashback-offers/vouchers-code", "cashback_voucher");
    }

    public final Drawable xDFeab8G(int dottedDashColor) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
        Paint paint = shapeDrawable.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
        paint.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, dottedDashColor));
        paint.setStrokeWidth(5.0f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setPathEffect(new DashPathEffect(new float[]{10.0f, 20.0f}, 0.0f));
        return shapeDrawable;
    }

    public static final void iKLSkMU1(CashbackVoucherDetailsActivity cashbackVoucherDetailsActivity, String str, String str2, String str3, net.one97.paytm.vipcashback.helper.XbU7b xbU7b) {
        if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
            cashbackVoucherDetailsActivity.wF4dOnYr("NO_NETWORK");
            return;
        }
        if (!(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8)) {
            if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
                cashbackVoucherDetailsActivity.wF4dOnYr("ERROR");
                cashbackVoucherDetailsActivity.qfNLGfG(str, str2, str3);
                return;
            }
            return;
        }
        Object objEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
        Intrinsics.checkNotNull(objEszJ2B0a, lkIInf.EaLeIzFJQkUwOPb);
        ArrayList<MyVoucherDetailsResData> res = ((VocherCodeModel) objEszJ2B0a).getRes();
        if (res == null) {
            cashbackVoucherDetailsActivity.rNBr2J6(str, str2, str3);
            cashbackVoucherDetailsActivity.wF4dOnYr("SUCCESS");
            return;
        }
        if (res.size() <= 0 || TextUtils.isEmpty(res.get(0).getCode())) {
            cashbackVoucherDetailsActivity.rNBr2J6(str, str2, str3);
            cashbackVoucherDetailsActivity.wF4dOnYr("SUCCESS");
            return;
        }
        cashbackVoucherDetailsActivity.utI2b6().cancel();
        TextView textView = cashbackVoucherDetailsActivity.voucherCodeText;
        Button button = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
            textView = null;
        }
        textView.setVisibility(0);
        TextView textView2 = cashbackVoucherDetailsActivity.voucherCodeLabel;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voucherCodeLabel");
            textView2 = null;
        }
        textView2.setVisibility(0);
        TextView textView3 = cashbackVoucherDetailsActivity.voucherCopyCode;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voucherCopyCode");
            textView3 = null;
        }
        textView3.setVisibility(0);
        TextView textView4 = cashbackVoucherDetailsActivity.voucherCodeText;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
            textView4 = null;
        }
        if (textView4 != null) {
            textView4.setText(res.get(0).getCode());
        }
        cashbackVoucherDetailsActivity.vuQglJb("SUCCESS");
        TextView textView5 = cashbackVoucherDetailsActivity.voucherCodeText;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
            textView5 = null;
        }
        textView5.setBackground(cashbackVoucherDetailsActivity.xDFeab8G(Mp.LNd998w.color_07448e));
        TextView textView6 = cashbackVoucherDetailsActivity.voucherCopyCode;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voucherCopyCode");
            textView6 = null;
        }
        textView6.setBackground(cashbackVoucherDetailsActivity.pLwVUFgf(Mp.LNd998w.color_00b9f5));
        MyVoucherDetailsResData myVoucherDetailsResData = cashbackVoucherDetailsActivity.resModel;
        String cta = myVoucherDetailsResData != null ? myVoucherDetailsResData.getCta() : null;
        if (cta == null || cta.length() == 0) {
            return;
        }
        MyVoucherDetailsResData myVoucherDetailsResData2 = cashbackVoucherDetailsActivity.resModel;
        String deeplink = myVoucherDetailsResData2 != null ? myVoucherDetailsResData2.getDeeplink() : null;
        if (deeplink == null || deeplink.length() == 0) {
            return;
        }
        Button button2 = cashbackVoucherDetailsActivity.payButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payButton");
            button2 = null;
        }
        if (button2 != null) {
            button2.setVisibility(0);
        }
        ConstraintLayout constraintLayout = cashbackVoucherDetailsActivity.bottomLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(0);
        Button button3 = cashbackVoucherDetailsActivity.payButton;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payButton");
            button3 = null;
        }
        if (button3 != null) {
            MyVoucherDetailsResData myVoucherDetailsResData3 = cashbackVoucherDetailsActivity.resModel;
            button3.setText(myVoucherDetailsResData3 != null ? myVoucherDetailsResData3.getCta() : null);
        }
        Button button4 = cashbackVoucherDetailsActivity.payButton;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payButton");
        } else {
            button = button4;
        }
        button.setOnClickListener(cashbackVoucherDetailsActivity);
    }

    private final String rVVCuD() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra(tqdchUKWAvwgVj.zbsJlKkSutt)) != null) {
            return stringExtra;
        }
        return "";
    }
}
