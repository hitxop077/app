package net.one97.paytm.vipcashback.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.pairip.VMRunner;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.vipcashback.CashBackBaseTNCModal;
import net.one97.paytm.common.entity.vipcashback.CashbackStageItem;
import net.one97.paytm.common.entity.vipcashback.MerchantCampaignGameResponse;
import net.one97.paytm.common.entity.vipcashback.MerchantCashBackMyOfferModel;
import net.one97.paytm.common.entity.vipcashback.MerchantGameItem;
import net.one97.paytm.common.entity.vipcashback.MerchantStage;
import net.one97.paytm.common.entity.vipcashback.MerchantTasksItem;
import net.one97.paytm.common.entity.vipcashback.VoucherTermsResponse;
import net.one97.paytm.common.widgets.CircularImageView;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.utils.XaeRKn;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.viewmodel.MerchantMyOfferViewModel;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 ·\u00012\u00020\u0001:\u0002¸\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ?\u0010\u0014\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010 \u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b$\u0010#J\u0017\u0010'\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0017¢\u0006\u0004\b)\u0010\u0003JA\u0010/\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u000e2\u0006\u0010+\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0006¢\u0006\u0004\b1\u0010\u0003J!\u00104\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u00010\u000e2\b\u00103\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u0006¢\u0006\u0004\b6\u0010\u0003J\u0017\u00108\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u000eH\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u000eH\u0002¢\u0006\u0004\b;\u00109J\u000f\u0010<\u001a\u00020\u0006H\u0002¢\u0006\u0004\b<\u0010\u0003J\u000f\u0010=\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010\u0003J\u000f\u0010>\u001a\u00020\u0006H\u0002¢\u0006\u0004\b>\u0010\u0003J!\u0010@\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010?\u001a\u00020\u0011H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bF\u0010EJ\u001f\u0010G\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\u0011H\u0002¢\u0006\u0004\bG\u0010AJ\u001f\u0010I\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0006H\u0002¢\u0006\u0004\bK\u0010\u0003J\u000f\u0010L\u001a\u00020\u0006H\u0002¢\u0006\u0004\bL\u0010\u0003J1\u0010N\u001a\u00020\u00062\u0006\u0010M\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010\u000e2\u0006\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000eH\u0002¢\u0006\u0004\bN\u0010OJE\u0010W\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020\u000e2\u0006\u0010S\u001a\u00020\u000e2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u000e0T2\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020\u000eH\u0002¢\u0006\u0004\bW\u0010XR\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010[R\u0016\u0010b\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010[R\u0016\u0010f\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010[R\u0016\u0010j\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010l\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010[R\u0016\u0010n\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010[R\u0016\u0010r\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010t\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010[R\u0016\u0010v\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010[R\u0016\u0010x\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010[R\u0016\u0010z\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010[R\u0016\u0010|\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b{\u0010qR\u0016\u0010~\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b}\u0010[R\u0017\u0010\u0080\u0001\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u007f\u0010[R\u0018\u0010\u0082\u0001\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010qR\u0019\u0010\u0085\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0087\u0001\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010[R\u001a\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001a\u0010\u008d\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008a\u0001R\u001a\u0010\u0091\u0001\u001a\u00030\u008e\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001a\u0010\u0095\u0001\u001a\u00030\u0092\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001a\u0010\u0097\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u008a\u0001R\u001a\u0010\u009b\u0001\u001a\u00030\u0098\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001a\u0010\u009f\u0001\u001a\u00030\u009c\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0019\u0010¢\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0019\u0010§\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010¡\u0001R\u0019\u0010©\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010¡\u0001R\u001c\u0010\u00ad\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u0019\u0010°\u0001\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001a\u0010²\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b±\u0001\u0010\u008a\u0001R\u001a\u0010´\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b³\u0001\u0010\u008a\u0001R\u001b\u0010¶\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010\u0084\u0001¨\u0006¹\u0001"}, d2 = {"Lnet/one97/paytm/vipcashback/activity/MerchantCashbackOfferDetailActivity;", "Lnet/one97/paytm/vipcashback/activity/AJRCashBackBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "title", "desc", "", "isGratificationProcessed", "rrn_no", "nQhc4EwB", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "Lnet/one97/paytm/common/entity/vipcashback/MerchantStage;", "merchantStage", "wF4dOnYr", "(Lnet/one97/paytm/common/entity/vipcashback/MerchantStage;)V", "Lnet/one97/paytm/common/entity/vipcashback/MerchantGameItem;", "merchantGameItem", "Lnc/MY3jR;", "campaign", "Landroid/view/View;", SFConstants.VIEW, "rpQQ1bZ", "(Lnet/one97/paytm/common/entity/vipcashback/MerchantGameItem;Lnc/MY3jR;Landroid/view/View;)V", "showActivateProgress", "(Landroid/view/View;)V", "hideActivateProgress", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "url", "screenName", "html", "", "successStatus", "jbJcSKo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "pJRO5", "tnc", "termsTextHtml", "pnM8H", "(Ljava/lang/String;Ljava/lang/String;)V", "pShAnnp", SDKConstants.OFFER_ID, "lMYBjm1Z", "(Ljava/lang/String;)V", "campaignId", "pLwVUFgf", "showProgress", "zPJpxWz", "initViews", "isFromApi", "jLPNJQ", "(Lnet/one97/paytm/common/entity/vipcashback/MerchantGameItem;Z)V", "v8p4FNN", "(Lnet/one97/paytm/common/entity/vipcashback/MerchantGameItem;)V", "kZTVc", "(Lnc/MY3jR;)V", "qOG2riO", "x1WJE9FH", "data", "cVesuPTl", "(Lnet/one97/paytm/common/entity/vipcashback/MerchantGameItem;Landroid/view/View;)V", "dJso1", "v5dmPkk", "choice", "fuOP47Cb", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "Ljava/util/ArrayList;", "eventLabels", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "aYNvW", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/widget/TextView;", "xINpNt2d", "Landroid/widget/TextView;", "tvOfferTitle", "fdmP9GD", "tvOfferDesc", "Lnet/one97/paytm/common/widgets/CircularImageView;", "vskcqLTQ", "Lnet/one97/paytm/common/widgets/CircularImageView;", "ivIcon", "pz7TsV", "tvGameEndTitle", "dNE3s", "tvDate", "Landroidx/recyclerview/widget/RecyclerView;", "i2VlO", "Landroidx/recyclerview/widget/RecyclerView;", "rvProgress", "zigsCJW", "tvDaysLeft", "ca3iT", "tvDaysLeftToExpire", "Landroid/widget/LinearLayout;", "bBHqyf", "Landroid/widget/LinearLayout;", "llOfferSummary", "xnFvJEz", "tvOfferSummary", "cOkM2", "tvRedemptionText", "sRtu3PUY", "tvOfferViewMoreTnc", "ytgMq", "tvOfferImpTnc", "lw3QOa", "tncImpLayout", "qLTwSRg", "tvOfferViewMoreTncCampaign", "kEFka3", "tvOfferImpTncCampaign", "nhkrxQ", "tncImpLayoutCampaign", "gzG2nSGx", "Landroid/view/View;", "merchantView", "aunfN", "tvActivateOffer", "Landroid/widget/RelativeLayout;", "lxTJQA", "Landroid/widget/RelativeLayout;", "rlInitBottom", "c7YX1WU9", "rlActivatedOffer", "Landroidx/appcompat/widget/Toolbar;", "unpHX", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "Lcom/google/android/material/appbar/AppBarLayout;", "jac3rpKK", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "egwiL", "layoutContainer", "Lcom/airbnb/lottie/LottieAnimationView;", "hPPIn", "Lcom/airbnb/lottie/LottieAnimationView;", "mLoader", "Lnet/one97/paytm/vipcashback/adapter/N1vNRFSd;", "tEbMphw", "Lnet/one97/paytm/vipcashback/adapter/N1vNRFSd;", "mAdapter", "vzUOf", "Z", "showCashbackHomeBackScreen", "tsE7SX", "Ljava/lang/String;", "mAction", "rNBr2J6", "isActivatedByUser", "gWHlGdCk", "isComingFromP4BHome", "Lnet/one97/paytm/vipcashback/viewmodel/MerchantMyOfferViewModel;", "mmRtg", "Lnet/one97/paytm/vipcashback/viewmodel/MerchantMyOfferViewModel;", "mMerchantOffersViewModel", "iAc5tE", "I", "stageNumber", "jjhZYMmG", "initialisedOfferLayout", "xDFeab8G", "rlPayments", "kTQyJgB", "offerDetailsBottomSheetView", "qfNLGfG", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MerchantCashbackOfferDetailActivity extends AJRCashBackBaseActivity {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public TextView tvActivateOffer;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public LinearLayout llOfferSummary;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public RelativeLayout rlActivatedOffer;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public TextView tvRedemptionText;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public TextView tvDaysLeftToExpire;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView tvDate;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public RelativeLayout layoutContainer;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView tvOfferDesc;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public boolean isComingFromP4BHome;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public View merchantView;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public LottieAnimationView mLoader;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public RecyclerView rvProgress;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public int stageNumber = -1;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public AppBarLayout appBarLayout;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public RelativeLayout initialisedOfferLayout;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public TextView tvOfferImpTncCampaign;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public View offerDetailsBottomSheetView;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public LinearLayout tncImpLayout;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public RelativeLayout rlInitBottom;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public MerchantMyOfferViewModel mMerchantOffersViewModel;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public LinearLayout tncImpLayoutCampaign;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView tvGameEndTitle;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public TextView tvOfferViewMoreTncCampaign;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public boolean isActivatedByUser;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public TextView tvOfferViewMoreTnc;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public net.one97.paytm.vipcashback.adapter.N1vNRFSd mAdapter;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public String mAction;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public Toolbar toolbar;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public CircularImageView ivIcon;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public boolean showCashbackHomeBackScreen;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public RelativeLayout rlPayments;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView tvOfferTitle;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public TextView tvOfferSummary;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public TextView tvOfferImpTnc;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView tvDaysLeft;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int iKLSkMU1 = 8;
    public static final String pl7gz = "campaign_detail";
    public static final String dUMDR3 = "game_detail";
    public static final int utI2b6 = 11;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public AAnYcst() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel p10, NetworkCustomError p11) {
            Intrinsics.checkNotNullParameter(p10, "p1");
            Intrinsics.checkNotNullParameter(p11, "p2");
            MerchantCashbackOfferDetailActivity.this.zPJpxWz();
            MerchantCashbackOfferDetailActivity.this.gmzPK(p11);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            MerchantCashbackOfferDetailActivity.this.zPJpxWz();
            if (iJRPaytmDataModel instanceof MerchantCampaignGameResponse) {
                MerchantCampaignGameResponse merchantCampaignGameResponse = (MerchantCampaignGameResponse) iJRPaytmDataModel;
                if (merchantCampaignGameResponse.getStatus() != 1 || merchantCampaignGameResponse.getData() == null) {
                    if (merchantCampaignGameResponse.getErrors() == null || merchantCampaignGameResponse.getErrors().size() <= 0) {
                        return;
                    }
                    MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity = MerchantCashbackOfferDetailActivity.this;
                    CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                    p411nc.SFMiYa sFMiYa = merchantCampaignGameResponse.getErrors().get(0);
                    Intrinsics.checkNotNullExpressionValue(sFMiYa, "get(...)");
                    merchantCashbackOfferDetailActivity.gmzPK(companion.cn2fu(sFMiYa));
                    return;
                }
                if (merchantCampaignGameResponse.getData().isIsSupercashGame()) {
                    MerchantCashbackOfferDetailActivity.this.mAction = MerchantCashbackOfferDetailActivity.INSTANCE.aXYSYCVY();
                    MerchantCashbackOfferDetailActivity.this.jLPNJQ(merchantCampaignGameResponse.getData().getSupercashGame(), false);
                } else {
                    MerchantCashbackOfferDetailActivity.this.mAction = MerchantCashbackOfferDetailActivity.INSTANCE.eszJ2B0a();
                    MerchantGameItem merchantGameItem = new MerchantGameItem();
                    merchantGameItem.setCampaign(merchantCampaignGameResponse.getData().getCampaign());
                    MerchantCashbackOfferDetailActivity.this.jLPNJQ(merchantGameItem, false);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements p623uc.MY3jR {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ String zDWsfFRp;

        public LNd998w(int i10, String str, String str2, String str3) {
            this.aXYSYCVY = i10;
            this.eLbhX59K = str;
            this.zDWsfFRp = str2;
            this.ivfTYNl = str3;
        }

        @Override // p623uc.MY3jR
        public void aXYSYCVY() {
            MerchantCashbackOfferDetailActivity.this.fuOP47Cb(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
        }

        @Override // p623uc.MY3jR
        public void eszJ2B0a() {
            MerchantCashbackOfferDetailActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.activity.MerchantCashbackOfferDetailActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return MerchantCashbackOfferDetailActivity.dUMDR3;
        }

        public final int eLbhX59K() {
            return MerchantCashbackOfferDetailActivity.utI2b6;
        }

        public final String eszJ2B0a() {
            return MerchantCashbackOfferDetailActivity.pl7gz;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements PaytmCommonApiListener {
        public final /* synthetic */ p411nc.MY3jR gmzPK;
        public final /* synthetic */ View vo5p9AUA;

        public N1vNRFSd(View view, p411nc.MY3jR mY3jR) {
            this.vo5p9AUA = view;
            this.gmzPK = mY3jR;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            if (MerchantCashbackOfferDetailActivity.this.isFinishing()) {
                return;
            }
            MerchantCashbackOfferDetailActivity.this.hideActivateProgress(this.vo5p9AUA);
            MerchantCashbackOfferDetailActivity.this.gmzPK(networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel response) {
            p411nc.MY3jR campaign;
            Intrinsics.checkNotNullParameter(response, "response");
            if (MerchantCashbackOfferDetailActivity.this.isFinishing()) {
                return;
            }
            MerchantCashbackOfferDetailActivity.this.hideActivateProgress(this.vo5p9AUA);
            if (response instanceof MerchantCashBackMyOfferModel) {
                MerchantCashBackMyOfferModel merchantCashBackMyOfferModel = (MerchantCashBackMyOfferModel) response;
                if (merchantCashBackMyOfferModel.getStatus() == 1 && merchantCashBackMyOfferModel.getData() != null) {
                    MerchantGameItem data = merchantCashBackMyOfferModel.getData();
                    if (data != null && (campaign = data.getCampaign()) != null) {
                        p411nc.MY3jR campaign2 = this.gmzPK;
                        campaign.setNewOffersListPosition((campaign2 == null && (campaign2 = data.getCampaign()) == null) ? 0 : campaign2.getNewOffersListPosition());
                    }
                    MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity = MerchantCashbackOfferDetailActivity.this;
                    Intrinsics.checkNotNull(data);
                    merchantCashbackOfferDetailActivity.cVesuPTl(data, this.vo5p9AUA);
                    return;
                }
                if (merchantCashBackMyOfferModel.getErrors() == null || merchantCashBackMyOfferModel.getErrors().size() <= 0 || MerchantCashbackOfferDetailActivity.this.isFinishing()) {
                    return;
                }
                MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity2 = MerchantCashbackOfferDetailActivity.this;
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                p411nc.SFMiYa sFMiYa = merchantCashBackMyOfferModel.getErrors().get(0);
                Intrinsics.checkNotNullExpressionValue(sFMiYa, "get(...)");
                merchantCashbackOfferDetailActivity2.gmzPK(companion.cn2fu(sFMiYa));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PaytmCommonApiListener {
        public RFQ3AA8() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel p10, NetworkCustomError p11) {
            Intrinsics.checkNotNullParameter(p10, "p1");
            Intrinsics.checkNotNullParameter(p11, "p2");
            MerchantCashbackOfferDetailActivity.this.zPJpxWz();
            MerchantCashbackOfferDetailActivity.this.gmzPK(p11);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            MerchantGameItem data;
            ArrayList<MerchantStage> merchantStages;
            MerchantGameItem data2;
            ArrayList<MerchantStage> merchantStages2;
            MerchantStage merchantStage;
            ArrayList<MerchantTasksItem> tasks;
            ArrayList<MerchantStage> merchantStages3;
            ArrayList<MerchantStage> merchantStages4;
            MerchantCashbackOfferDetailActivity.this.zPJpxWz();
            if (iJRPaytmDataModel instanceof MerchantCashBackMyOfferModel) {
                MerchantCashBackMyOfferModel merchantCashBackMyOfferModel = (MerchantCashBackMyOfferModel) iJRPaytmDataModel;
                if (merchantCashBackMyOfferModel.getStatus() != 1 || merchantCashBackMyOfferModel.getData() == null) {
                    if (merchantCashBackMyOfferModel.getErrors() == null || merchantCashBackMyOfferModel.getErrors().size() <= 0) {
                        return;
                    }
                    MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity = MerchantCashbackOfferDetailActivity.this;
                    CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                    p411nc.SFMiYa sFMiYa = merchantCashBackMyOfferModel.getErrors().get(0);
                    Intrinsics.checkNotNullExpressionValue(sFMiYa, "get(...)");
                    merchantCashbackOfferDetailActivity.gmzPK(companion.cn2fu(sFMiYa));
                    return;
                }
                MerchantCashbackOfferDetailActivity.this.jLPNJQ(merchantCashBackMyOfferModel.getData(), false);
                if (MerchantCashbackOfferDetailActivity.this.stageNumber == -1 || (data = merchantCashBackMyOfferModel.getData()) == null || (merchantStages = data.getMerchantStages()) == null || !(!merchantStages.isEmpty()) || (data2 = merchantCashBackMyOfferModel.getData()) == null || (merchantStages2 = data2.getMerchantStages()) == null || (merchantStage = merchantStages2.get(MerchantCashbackOfferDetailActivity.this.stageNumber)) == null || (tasks = merchantStage.getTasks()) == null || !(!tasks.isEmpty())) {
                    return;
                }
                MerchantGameItem data3 = merchantCashBackMyOfferModel.getData();
                MerchantStage merchantStage2 = null;
                if (((data3 == null || (merchantStages4 = data3.getMerchantStages()) == null) ? null : merchantStages4.get(MerchantCashbackOfferDetailActivity.this.stageNumber)) != null) {
                    MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity2 = MerchantCashbackOfferDetailActivity.this;
                    MerchantGameItem data4 = merchantCashBackMyOfferModel.getData();
                    if (data4 != null && (merchantStages3 = data4.getMerchantStages()) != null) {
                        merchantStage2 = merchantStages3.get(MerchantCashbackOfferDetailActivity.this.stageNumber);
                    }
                    Intrinsics.checkNotNull(merchantStage2);
                    merchantCashbackOfferDetailActivity2.wF4dOnYr(merchantStage2);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $eventAction;
        final /* synthetic */ String $eventCategory;
        final /* synthetic */ ArrayList<String> $eventLabels;
        final /* synthetic */ String $screenName;
        final /* synthetic */ String $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Context context, String str, String str2, ArrayList<String> arrayList, String str3, String str4, Continuation<? super W7Cnq5> continuation) {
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
            return new W7Cnq5(this.$context, this.$eventCategory, this.$eventAction, this.$eventLabels, this.$screenName, this.$verticalId, continuation);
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
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public XbU7b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    private final void aYNvW(Context context, String eventCategory, String eventAction, ArrayList eventLabels, String screenName, String verticalId) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new W7Cnq5(context, eventCategory, eventAction, eventLabels, screenName, verticalId, null), 2, null);
    }

    public static final void b1ifR025(MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity, p411nc.MY3jR mY3jR, View view) throws JSONException {
        View viewFindViewById = merchantCashbackOfferDetailActivity.findViewById(Mp.W7Cnq5.rl_init_bottom);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        merchantCashbackOfferDetailActivity.rpQQ1bZ(null, mY3jR, viewFindViewById);
        ArrayList arrayList = new ArrayList();
        arrayList.add("Activate_offer");
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(merchantCashbackOfferDetailActivity, "Cashback", "Cashback_detail", arrayList, "", "/cashback-offers/merchant/progress", CommonUtility.eszJ2B0a.bzHsCEa());
    }

    public static final void d2pAT(MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity, MerchantGameItem merchantGameItem, View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("payment_details");
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(merchantCashbackOfferDetailActivity, "Cashback", "Cashback_detail", arrayList, "", "/cashback-offers/merchant", CommonUtility.eszJ2B0a.bzHsCEa());
        Intent intent = new Intent(merchantCashbackOfferDetailActivity, (Class<?>) MerchantPaymentDetailsActivity.class);
        intent.putExtra(p497q7.SFMiYa.CASHBACK_OFFER_ID, merchantGameItem.getOfferId());
        intent.putExtra("stageItems", merchantGameItem.getMerchantStages());
        merchantCashbackOfferDetailActivity.startActivity(intent);
    }

    public static final Unit e6J7pX(MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity, VoucherTermsResponse voucherTermsResponse) {
        merchantCashbackOfferDetailActivity.pJRO5();
        if (voucherTermsResponse.getStatus() == 0 && voucherTermsResponse.getTerms() != null) {
            merchantCashbackOfferDetailActivity.pnM8H(voucherTermsResponse.getTerms(), "");
        } else if (voucherTermsResponse.getErrors() != null && voucherTermsResponse.getErrors().size() > 0) {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            p411nc.SFMiYa sFMiYa = voucherTermsResponse.getErrors().get(0);
            Intrinsics.checkNotNullExpressionValue(sFMiYa, "get(...)");
            merchantCashbackOfferDetailActivity.gmzPK(companion.cn2fu(sFMiYa));
        }
        return Unit.INSTANCE;
    }

    public static final Unit fUgw8K(MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity, CashBackBaseTNCModal cashBackBaseTNCModal) {
        merchantCashbackOfferDetailActivity.pJRO5();
        if (cashBackBaseTNCModal.getStatus() == 1 && cashBackBaseTNCModal.getData() != null) {
            merchantCashbackOfferDetailActivity.pnM8H(cashBackBaseTNCModal.getData().getTerms(), "");
        } else if (cashBackBaseTNCModal.getErrors() != null && cashBackBaseTNCModal.getErrors().size() > 0) {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            p411nc.SFMiYa sFMiYa = cashBackBaseTNCModal.getErrors().get(0);
            Intrinsics.checkNotNullExpressionValue(sFMiYa, "get(...)");
            merchantCashbackOfferDetailActivity.gmzPK(companion.cn2fu(sFMiYa));
        }
        return Unit.INSTANCE;
    }

    public static final void fl0uGCpi(BottomSheetDialog bottomSheetDialog, MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity, View view) {
        bottomSheetDialog.dismiss();
        merchantCashbackOfferDetailActivity.offerDetailsBottomSheetView = null;
    }

    public static final void gYrer6(BottomSheetDialog bottomSheetDialog, View view) {
        bottomSheetDialog.dismiss();
    }

    public static final void idA9qq(MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity, View view, MerchantGameItem merchantGameItem) {
        if (merchantCashbackOfferDetailActivity.isFinishing()) {
            return;
        }
        CommonMethods.eszJ2B0a.fJF5ikJ((LottieAnimationView) view.findViewById(Mp.W7Cnq5.activate_loader_sparcle));
        merchantCashbackOfferDetailActivity.mAction = dUMDR3;
        merchantCashbackOfferDetailActivity.jLPNJQ(merchantGameItem, true);
        merchantCashbackOfferDetailActivity.isActivatedByUser = true;
        Intent intent = new Intent();
        intent.putExtra("offer", merchantGameItem);
        merchantCashbackOfferDetailActivity.setResult(utI2b6, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initViews() {
        this.merchantView = findViewById(Mp.W7Cnq5.merchantView);
        this.tvOfferTitle = (TextView) findViewById(Mp.W7Cnq5.tv_offer_title);
        this.tvOfferDesc = (TextView) findViewById(Mp.W7Cnq5.tv_offer_desc);
        this.ivIcon = (CircularImageView) findViewById(Mp.W7Cnq5.iv_icon);
        this.tvGameEndTitle = (TextView) findViewById(Mp.W7Cnq5.tv_game_end_title);
        this.tvDate = (TextView) findViewById(Mp.W7Cnq5.tv_date);
        this.rvProgress = (RecyclerView) findViewById(Mp.W7Cnq5.rv_progress);
        this.tvDaysLeft = (TextView) findViewById(Mp.W7Cnq5.tv_days_left);
        this.tvDaysLeftToExpire = (TextView) findViewById(Mp.W7Cnq5.tv_days_left_to_expire);
        this.tvOfferViewMoreTnc = (TextView) findViewById(Mp.W7Cnq5.offer_view_more);
        this.tvOfferImpTnc = (TextView) findViewById(Mp.W7Cnq5.offer_imp_tnc);
        this.tvOfferViewMoreTncCampaign = (TextView) findViewById(Mp.W7Cnq5.view_more);
        this.tvOfferImpTncCampaign = (TextView) findViewById(Mp.W7Cnq5.offer_tnc);
        this.tvOfferSummary = (TextView) findViewById(Mp.W7Cnq5.tv_offer_summary);
        this.tvRedemptionText = (TextView) findViewById(Mp.W7Cnq5.tv_redemption_text);
        this.llOfferSummary = (LinearLayout) findViewById(Mp.W7Cnq5.ll_offer_summary);
        this.tncImpLayout = (LinearLayout) findViewById(Mp.W7Cnq5.imp_termsLL);
        this.tncImpLayoutCampaign = (LinearLayout) findViewById(Mp.W7Cnq5.imp_terms_ll);
        this.tvActivateOffer = (TextView) findViewById(Mp.W7Cnq5.tv_activate_offer);
        this.rlInitBottom = (RelativeLayout) findViewById(Mp.W7Cnq5.rl_init_bottom);
        this.rlActivatedOffer = (RelativeLayout) findViewById(Mp.W7Cnq5.rl_activated_offer);
        this.appBarLayout = (AppBarLayout) findViewById(Mp.W7Cnq5.app_bar_layout);
        this.toolbar = (Toolbar) findViewById(Mp.W7Cnq5.toolbar);
        this.layoutContainer = (RelativeLayout) findViewById(Mp.W7Cnq5.layout_container);
        this.mLoader = (LottieAnimationView) findViewById(Mp.W7Cnq5.loader);
        Toolbar toolbar = this.toolbar;
        View view = null;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar = null;
        }
        toolbar.setTitleTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, Kc.RFQ3AA8.white));
        Toolbar toolbar2 = this.toolbar;
        if (toolbar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar2 = null;
        }
        toolbar2.setNavigationOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.activity.AXWzg4r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MerchantCashbackOfferDetailActivity.t6vEnjR(this.njNibPNp, view2);
            }
        });
        Toolbar toolbar3 = this.toolbar;
        if (toolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar3 = null;
        }
        Drawable navigationIcon = toolbar3.getNavigationIcon();
        if (navigationIcon != null) {
            navigationIcon.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(this, Mp.LNd998w.white), PorterDuff.Mode.SRC_IN);
        }
        RecyclerView recyclerView = this.rvProgress;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProgress");
            recyclerView = null;
        }
        recyclerView.setNestedScrollingEnabled(false);
        View view2 = this.merchantView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("merchantView");
        } else {
            view = view2;
        }
        view.setBackground(CommonMethods.Companion.dhljW(CommonMethods.eszJ2B0a, this, Mp.LNd998w.cashback_color_ffffffff, 0, 20.0f, 20.0f, 0.0f, 0.0f, -1, -1, 4, null));
        this.initialisedOfferLayout = (RelativeLayout) findViewById(Mp.W7Cnq5.initialisedOfferLayout);
        this.rlPayments = (RelativeLayout) findViewById(Mp.W7Cnq5.rl_payments);
    }

    public static final Unit j22Ow9vN(MerchantGameItem merchantGameItem, MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity, View view, net.one97.paytm.vipcashback.helper.XbU7b xbU7b) {
        if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
            Object objEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
            if (objEszJ2B0a instanceof MerchantCashBackMyOfferModel) {
                MerchantCashBackMyOfferModel merchantCashBackMyOfferModel = (MerchantCashBackMyOfferModel) objEszJ2B0a;
                if (merchantCashBackMyOfferModel.getStatus() == 1 && merchantCashBackMyOfferModel.getData() != null) {
                    merchantCashBackMyOfferModel.getData().getCampaign().setMyOffersListPosition(merchantGameItem.getCampaign().getMyOffersListPosition());
                    merchantCashbackOfferDetailActivity.hideActivateProgress(view);
                    MerchantGameItem data = merchantCashBackMyOfferModel.getData();
                    Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                    merchantCashbackOfferDetailActivity.cVesuPTl(data, view);
                }
            }
        } else if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
            merchantCashbackOfferDetailActivity.hideActivateProgress(view);
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            NetworkCustomError networkCustomErrorEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) xbU7b).eszJ2B0a();
            Intrinsics.checkNotNull(networkCustomErrorEszJ2B0a);
            Intrinsics.checkNotNull(merchantCashbackOfferDetailActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            CommonMethods.Companion.e13FQ6(companion, networkCustomErrorEszJ2B0a, merchantCashbackOfferDetailActivity, Boolean.FALSE, null, 8, null);
        } else if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.AAnYcst) {
            merchantCashbackOfferDetailActivity.showActivateProgress(view);
        } else if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
            CommonMethods.eszJ2B0a.pwNLHN6(merchantCashbackOfferDetailActivity, ((net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) xbU7b).eszJ2B0a(), false);
        }
        return Unit.INSTANCE;
    }

    public static final void jMJwZ(MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity, p411nc.MY3jR mY3jR, View view) {
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        TextView textView = merchantCashbackOfferDetailActivity.tvOfferViewMoreTnc;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOfferViewMoreTnc");
            textView = null;
        }
        companion.jdF33N(textView);
        String tncUrl = mY3jR.getTncUrl();
        String tag = merchantCashbackOfferDetailActivity.getTAG();
        Intrinsics.checkNotNullExpressionValue(tag, "<get-TAG>(...)");
        lCjgB6Qn(merchantCashbackOfferDetailActivity, tncUrl, tag, null, null, 0, 28, null);
    }

    public static /* synthetic */ void lCjgB6Qn(MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity, String str, String str2, String str3, String str4, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str3 = null;
        }
        if ((i11 & 8) != 0) {
            str4 = null;
        }
        if ((i11 & 16) != 0) {
            i10 = 1;
        }
        merchantCashbackOfferDetailActivity.jbJcSKo(str, str2, str3, str4, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void lMYBjm1Z(String offerId) {
        String str = Tp.N1vNRFSd.eszJ2B0a.bJd1xA() + "/" + offerId;
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = companion.aNB31q().setType(CJRCommonNetworkCall.MethodType.GET).setUrl(str).setRequestHeaders(companion.gOqrBax()).setModel(new MerchantCashBackMyOfferModel()).setScreenName(getTAG()).setPaytmCommonApiListener(new RFQ3AA8()).build();
        if (p497q7.Lx1jI.eGN7m5(this)) {
            showProgress();
            cJRCommonNetworkCallBuild.performNetworkRequest();
        } else {
            Intrinsics.checkNotNull(cJRCommonNetworkCallBuild);
            xINpNt2d(cJRCommonNetworkCallBuild);
        }
    }

    public static final void sKXAQ1t(MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity, AppBarLayout appBarLayout, int i10) {
        int iAbs = Math.abs(i10);
        Toolbar toolbar = null;
        TextView textView = null;
        if (iAbs >= appBarLayout.getTotalScrollRange()) {
            Toolbar toolbar2 = merchantCashbackOfferDetailActivity.toolbar;
            if (toolbar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                toolbar2 = null;
            }
            TextView textView2 = merchantCashbackOfferDetailActivity.tvOfferTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOfferTitle");
            } else {
                textView = textView2;
            }
            toolbar2.setTitle(textView.getText());
            return;
        }
        float totalScrollRange = 1.0f - (iAbs / appBarLayout.getTotalScrollRange());
        TextView textView3 = merchantCashbackOfferDetailActivity.tvOfferTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOfferTitle");
            textView3 = null;
        }
        textView3.setAlpha(totalScrollRange);
        TextView textView4 = merchantCashbackOfferDetailActivity.tvOfferDesc;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOfferDesc");
            textView4 = null;
        }
        textView4.setAlpha(totalScrollRange);
        CircularImageView circularImageView = merchantCashbackOfferDetailActivity.ivIcon;
        if (circularImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivIcon");
            circularImageView = null;
        }
        circularImageView.setAlpha(totalScrollRange);
        Toolbar toolbar3 = merchantCashbackOfferDetailActivity.toolbar;
        if (toolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
        } else {
            toolbar = toolbar3;
        }
        toolbar.setTitle("");
    }

    private final void showProgress() {
        LottieAnimationView lottieAnimationView = this.mLoader;
        RelativeLayout relativeLayout = null;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoader");
            lottieAnimationView = null;
        }
        net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView);
        RelativeLayout relativeLayout2 = this.layoutContainer;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutContainer");
        } else {
            relativeLayout = relativeLayout2;
        }
        relativeLayout.setVisibility(8);
    }

    public static final void t6vEnjR(MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity, View view) {
        merchantCashbackOfferDetailActivity.onBackPressed();
    }

    public static final void uvpAZ(MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity, p411nc.MY3jR mY3jR, View view) {
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        TextView textView = merchantCashbackOfferDetailActivity.tvOfferViewMoreTncCampaign;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOfferViewMoreTncCampaign");
            textView = null;
        }
        companion.jdF33N(textView);
        String tncUrl = mY3jR.getTncUrl();
        String tag = merchantCashbackOfferDetailActivity.getTAG();
        Intrinsics.checkNotNullExpressionValue(tag, "<get-TAG>(...)");
        lCjgB6Qn(merchantCashbackOfferDetailActivity, tncUrl, tag, null, null, 0, 28, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(SFConstants.VIEW_MORE);
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(merchantCashbackOfferDetailActivity, "Cashback", "Cashback_detail", arrayList, "", "/cashback-offers/merchant", CommonUtility.eszJ2B0a.bzHsCEa());
    }

    public static final Unit vuQglJb(MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity, NetworkCustomError networkCustomError) {
        merchantCashbackOfferDetailActivity.pJRO5();
        CommonMethods.eszJ2B0a.supclA();
        if (networkCustomError != null) {
            networkCustomError.getMessage();
        }
        Intrinsics.checkNotNull(networkCustomError);
        merchantCashbackOfferDetailActivity.gmzPK(networkCustomError);
        return Unit.INSTANCE;
    }

    public static final void xcLzV(MerchantCashbackOfferDetailActivity merchantCashbackOfferDetailActivity, MerchantGameItem merchantGameItem, View view) throws JSONException {
        RelativeLayout relativeLayout = merchantCashbackOfferDetailActivity.initialisedOfferLayout;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initialisedOfferLayout");
            relativeLayout = null;
        }
        merchantCashbackOfferDetailActivity.rpQQ1bZ(merchantGameItem, null, relativeLayout);
        ArrayList arrayList = new ArrayList();
        arrayList.add("Activate_offer");
        merchantCashbackOfferDetailActivity.aYNvW(merchantCashbackOfferDetailActivity, "Cashback", "Cashback_detail", arrayList, "", CommonUtility.eszJ2B0a.gOqrBax());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zPJpxWz() {
        LottieAnimationView lottieAnimationView = this.mLoader;
        RelativeLayout relativeLayout = null;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoader");
            lottieAnimationView = null;
        }
        net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView);
        RelativeLayout relativeLayout2 = this.layoutContainer;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutContainer");
        } else {
            relativeLayout = relativeLayout2;
        }
        relativeLayout.setVisibility(0);
    }

    public final void cVesuPTl(final MerchantGameItem data, final View view) {
        view.findViewById(Mp.W7Cnq5.tv_activate_offer).setVisibility(8);
        view.findViewById(Mp.W7Cnq5.rl_activated_offer).setVisibility(0);
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        View viewFindViewById = view.findViewById(Mp.W7Cnq5.activate_loader_sparcle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        companion.bYzRfh((LottieAnimationView) viewFindViewById);
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.activity.VI3TfJlk
            @Override // java.lang.Runnable
            public final void run() {
                MerchantCashbackOfferDetailActivity.idA9qq(this.njNibPNp, view, data);
            }
        }, 1460L);
    }

    public final void dJso1() {
        AppBarLayout appBarLayout = this.appBarLayout;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        }
        appBarLayout.zDWsfFRp(new AppBarLayout.N1vNRFSd() { // from class: net.one97.paytm.vipcashback.activity.O5Z56VT6
            @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
            public final void onOffsetChanged(AppBarLayout appBarLayout2, int i10) {
                MerchantCashbackOfferDetailActivity.sKXAQ1t(this.njNibPNp, appBarLayout2, i10);
            }
        });
    }

    public final void fuOP47Cb(int choice, String html, String url, String screenName) {
        MerchantMyOfferViewModel merchantMyOfferViewModel;
        if (!p497q7.Lx1jI.eGN7m5(this)) {
            pJRO5();
            CommonMethods.eszJ2B0a.k85yoboL(this, false, new LNd998w(choice, html, url, screenName));
            return;
        }
        pShAnnp();
        if (choice == 0) {
            pnM8H(html, "");
            return;
        }
        if (choice != 1) {
            if (choice == 2 && (merchantMyOfferViewModel = this.mMerchantOffersViewModel) != null) {
                merchantMyOfferViewModel.i8UtiT(url, screenName);
                return;
            }
            return;
        }
        MerchantMyOfferViewModel merchantMyOfferViewModel2 = this.mMerchantOffersViewModel;
        if (merchantMyOfferViewModel2 != null) {
            merchantMyOfferViewModel2.n40GqHTQ(url, screenName);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NAVIGATION_BAR;
    }

    public final void hideActivateProgress(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        net.one97.paytm.common.widgets.MY3jR.aXYSYCVY((LottieAnimationView) view.findViewById(Mp.W7Cnq5.activate_loader));
        view.findViewById(Mp.W7Cnq5.tv_activate_offer).setVisibility(0);
    }

    public final void jLPNJQ(MerchantGameItem merchantGameItem, boolean isFromApi) {
        if (merchantGameItem == null || merchantGameItem.getCampaign() == null) {
            return;
        }
        p411nc.MY3jR campaign = merchantGameItem.getCampaign();
        Intrinsics.checkNotNullExpressionValue(campaign, "getCampaign(...)");
        kZTVc(campaign);
        if (pl7gz.equals(this.mAction)) {
            p411nc.MY3jR campaign2 = merchantGameItem.getCampaign();
            Intrinsics.checkNotNullExpressionValue(campaign2, "getCampaign(...)");
            qOG2riO(campaign2);
        } else if (Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.osx7Pl0E().equals(merchantGameItem.getGameStatus())) {
            v8p4FNN(merchantGameItem);
        } else {
            x1WJE9FH(merchantGameItem, isFromApi);
        }
    }

    public final void jbJcSKo(String url, String screenName, String title, String html, int successStatus) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.offerDetailsBottomSheetView = getLayoutInflater().inflate(Mp.GU39Hcg.cb_offer_details_bottomsheet_lyt, (ViewGroup) null);
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View view = this.offerDetailsBottomSheetView;
        Intrinsics.checkNotNull(view);
        bottomSheetDialog.setContentView(view);
        View view2 = this.offerDetailsBottomSheetView;
        ImageView imageView = view2 != null ? (ImageView) view2.findViewById(Mp.W7Cnq5.close) : null;
        if (imageView != null) {
            imageView.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(imageView.getContext(), Mp.LNd998w.color_444444));
        }
        View view3 = this.offerDetailsBottomSheetView;
        Intrinsics.checkNotNull(view3);
        TextView textView = (TextView) view3.findViewById(Mp.W7Cnq5.title);
        if (title != null && textView != null) {
            textView.setText(title);
        }
        bottomSheetDialog.show();
        View view4 = this.offerDetailsBottomSheetView;
        if (view4 != null) {
            Intrinsics.checkNotNull(view4);
            ((ImageView) view4.findViewById(Mp.W7Cnq5.close)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.activity.SFMiYa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    MerchantCashbackOfferDetailActivity.fl0uGCpi(bottomSheetDialog, this, view5);
                }
            });
            if (html != null) {
                if ((!(html.length() == 0)) && successStatus == 0) {
                    fuOP47Cb(0, html, "", screenName);
                    return;
                }
            }
            if (successStatus == 1 && url != null) {
                if (!(url.length() == 0)) {
                    fuOP47Cb(1, null, url, screenName);
                    return;
                }
            }
            if (successStatus != 0 || url == null) {
                return;
            }
            if (!(url.length() == 0)) {
                fuOP47Cb(2, null, url, screenName);
            }
        }
    }

    public final void kZTVc(final p411nc.MY3jR campaign) {
        AppBarLayout appBarLayout;
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        String backgroundImageUrl = campaign.getBackgroundImageUrl();
        AppBarLayout appBarLayout2 = this.appBarLayout;
        TextView textView = null;
        if (appBarLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        } else {
            appBarLayout = appBarLayout2;
        }
        Boolean offusTransaction = campaign.getOffusTransaction();
        companion.nZaGFW(this, backgroundImageUrl, appBarLayout, offusTransaction != null ? offusTransaction.booleanValue() : false, Mp.N1vNRFSd.cashback_detail_app_bar_layout_height);
        TextView textView2 = this.tvOfferTitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOfferTitle");
            textView2 = null;
        }
        String offerTextOverride = campaign.getOfferTextOverride();
        if (offerTextOverride == null) {
            offerTextOverride = campaign.getOfferTypeText();
        }
        textView2.setText(offerTextOverride);
        TextView textView3 = this.tvOfferDesc;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOfferDesc");
            textView3 = null;
        }
        textView3.setText(campaign.getShortDescription());
        CircularImageView circularImageView = this.ivIcon;
        if (circularImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivIcon");
            circularImageView = null;
        }
        Boolean offusTransaction2 = campaign.getOffusTransaction();
        companion.o2Yc6s8(this, circularImageView, offusTransaction2 != null ? offusTransaction2.booleanValue() : false, campaign.getNewOffersImageUrl());
        TextView textView4 = this.tvOfferImpTnc;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOfferImpTnc");
            textView4 = null;
        }
        String importantTerms = campaign.getImportantTerms();
        if (importantTerms == null) {
            importantTerms = "";
        }
        textView4.setText(companion.jNLC3lHE(importantTerms));
        TextView textView5 = this.tvOfferViewMoreTnc;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOfferViewMoreTnc");
            textView5 = null;
        }
        textView5.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.activity.H8UuVVi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MerchantCashbackOfferDetailActivity.jMJwZ(this.njNibPNp, campaign, view);
            }
        });
        TextView textView6 = this.tvOfferImpTncCampaign;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOfferImpTncCampaign");
            textView6 = null;
        }
        String importantTerms2 = campaign.getImportantTerms();
        textView6.setText(companion.jNLC3lHE(importantTerms2 != null ? importantTerms2 : ""));
        TextView textView7 = this.tvOfferViewMoreTncCampaign;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOfferViewMoreTncCampaign");
        } else {
            textView = textView7;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.activity.LksRT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MerchantCashbackOfferDetailActivity.uvpAZ(this.njNibPNp, campaign, view);
            }
        });
    }

    public final void nQhc4EwB(AppCompatActivity activity, String title, String desc, boolean isGratificationProcessed, String rrn_no) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(activity);
        View viewInflate = activity.getLayoutInflater().inflate(Mp.GU39Hcg.view_stage_gratification, (ViewGroup) null);
        ((AppCompatImageView) viewInflate.findViewById(Mp.W7Cnq5.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.activity.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MerchantCashbackOfferDetailActivity.gYrer6(bottomSheetDialog, view);
            }
        });
        TextView textView = (TextView) viewInflate.findViewById(Mp.W7Cnq5.title);
        if (isGratificationProcessed) {
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, Mp.LNd998w.color_00c673));
            TextView textView2 = (TextView) viewInflate.findViewById(Mp.W7Cnq5.tv_ref);
            if (TextUtils.isEmpty(rrn_no)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText("Ref. No. " + rrn_no);
            }
        } else {
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, Kc.RFQ3AA8.color_f5a109));
        }
        textView.setText(title);
        TextView textView3 = (TextView) viewInflate.findViewById(Mp.W7Cnq5.tnc_text);
        textView3.setText(CommonMethods.eszJ2B0a.kOOHmYh(desc, textView3));
        bottomSheetDialog.setContentView(viewInflate);
        bottomSheetDialog.show();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.showCashbackHomeBackScreen) {
            v5dmPkk();
            finish();
        } else if (this.isActivatedByUser) {
            finish();
        } else {
            supportFinishAfterTransition();
        }
    }

    @Override // net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        VMRunner.invoke("BuUn50c7sXaSDV7L", new Object[]{this, savedInstanceState});
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != Mp.W7Cnq5.home) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }

    public final void pJRO5() {
        View view = this.offerDetailsBottomSheetView;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.loader);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY((LottieAnimationView) viewFindViewById);
        }
    }

    public final void pLwVUFgf(String campaignId) {
        String str = Tp.N1vNRFSd.eszJ2B0a.bJd1xA() + "/campaign-games/" + campaignId;
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = companion.aNB31q().setType(CJRCommonNetworkCall.MethodType.GET).setUrl(str).setRequestHeaders(companion.gOqrBax()).setModel(new MerchantCampaignGameResponse()).setScreenName(getTAG()).setPaytmCommonApiListener(new AAnYcst()).build();
        if (p497q7.Lx1jI.eGN7m5(this)) {
            showProgress();
            cJRCommonNetworkCallBuild.performNetworkRequest();
        } else {
            Intrinsics.checkNotNull(cJRCommonNetworkCallBuild);
            xINpNt2d(cJRCommonNetworkCallBuild);
        }
    }

    public final void pShAnnp() {
        View view = this.offerDetailsBottomSheetView;
        if (view != null) {
            LottieAnimationView lottieAnimationView = view != null ? (LottieAnimationView) view.findViewById(Mp.W7Cnq5.loader) : null;
            Intrinsics.checkNotNull(lottieAnimationView, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView);
        }
    }

    public final void pnM8H(String tnc, String termsTextHtml) {
        View view = this.offerDetailsBottomSheetView;
        if (view != null) {
            TextView textView = view != null ? (TextView) view.findViewById(Mp.W7Cnq5.tnc_text) : null;
            Intrinsics.checkNotNull(textView, "null cannot be cast to non-null type android.widget.TextView");
            View view2 = this.offerDetailsBottomSheetView;
            TextView textView2 = view2 != null ? (TextView) view2.findViewById(Mp.W7Cnq5.tv_how_to_redeem) : null;
            Intrinsics.checkNotNull(textView2, "null cannot be cast to non-null type android.widget.TextView");
            View view3 = this.offerDetailsBottomSheetView;
            TextView textView3 = view3 != null ? (TextView) view3.findViewById(Mp.W7Cnq5.tv_terms_text) : null;
            Intrinsics.checkNotNull(textView3, "null cannot be cast to non-null type android.widget.TextView");
            View view4 = this.offerDetailsBottomSheetView;
            LottieAnimationView lottieAnimationView = view4 != null ? (LottieAnimationView) view4.findViewById(Mp.W7Cnq5.loader) : null;
            Intrinsics.checkNotNull(lottieAnimationView, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView);
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            textView.setText(companion.kOOHmYh(tnc, textView));
            if (termsTextHtml == null || termsTextHtml.length() <= 0) {
                textView2.setVisibility(8);
                textView3.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView3.setVisibility(0);
                textView3.setText(companion.kOOHmYh(termsTextHtml, textView3));
            }
        }
    }

    public final void qOG2riO(final p411nc.MY3jR campaign) {
        String str = this.isComingFromP4BHome ? "/home_carousal" : "";
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendOpenScreenWithDeviceInfo("/cashback-offers/merchant/activate-newoffer" + str, CommonUtility.eszJ2B0a.bzHsCEa(), this);
        RelativeLayout relativeLayout = this.rlInitBottom;
        TextView textView = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlInitBottom");
            relativeLayout = null;
        }
        relativeLayout.setVisibility(0);
        LinearLayout linearLayout = this.llOfferSummary;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llOfferSummary");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        RelativeLayout relativeLayout2 = this.rlPayments;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlPayments");
            relativeLayout2 = null;
        }
        relativeLayout2.setVisibility(8);
        LinearLayout linearLayout2 = this.tncImpLayoutCampaign;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tncImpLayoutCampaign");
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(0);
        LinearLayout linearLayout3 = this.tncImpLayout;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tncImpLayout");
            linearLayout3 = null;
        }
        linearLayout3.setVisibility(8);
        if (!TextUtils.isEmpty(campaign.getSurpriseText())) {
            ((LinearLayout) findViewById(Mp.W7Cnq5.surpriseLl)).setVisibility(0);
            ((TextView) findViewById(Mp.W7Cnq5.surpriseDetailsTextV)).setText(CommonMethods.eszJ2B0a.jNLC3lHE(campaign.getSurpriseText()));
        }
        TextView textView2 = this.tvDaysLeft;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDaysLeft");
            textView2 = null;
        }
        textView2.setText(getString(Mp.HicDZW.offer_valid_till, CommonMethods.Companion.sgXstV(CommonMethods.eszJ2B0a, campaign.getValidUpto(), null, 2, null)));
        TextView textView3 = this.tvActivateOffer;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvActivateOffer");
            textView3 = null;
        }
        textView3.setVisibility(0);
        TextView textView4 = this.tvActivateOffer;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvActivateOffer");
        } else {
            textView = textView4;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.activity.Jg4Z0Io9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                MerchantCashbackOfferDetailActivity.b1ifR025(this.njNibPNp, campaign, view);
            }
        });
    }

    public final void rpQQ1bZ(final MerchantGameItem merchantGameItem, p411nc.MY3jR campaign, final View view) throws JSONException {
        MerchantMyOfferViewModel merchantMyOfferViewModel;
        ZKBAd zKBAdWsnPLH;
        Intrinsics.checkNotNullParameter(view, "view");
        if (merchantGameItem != null && (merchantMyOfferViewModel = this.mMerchantOffersViewModel) != null && (zKBAdWsnPLH = merchantMyOfferViewModel.wsnPLH(merchantGameItem)) != null) {
            zKBAdWsnPLH.observe(this, new XbU7b(new Function1() { // from class: net.one97.paytm.vipcashback.activity.U080F
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MerchantCashbackOfferDetailActivity.j22Ow9vN(merchantGameItem, this, view, (net.one97.paytm.vipcashback.helper.XbU7b) obj);
                }
            }));
        }
        if (campaign != null) {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            N1vNRFSd n1vNRFSd = new N1vNRFSd(view, campaign);
            int id2 = campaign.getId();
            String tag = getTAG();
            Intrinsics.checkNotNullExpressionValue(tag, "<get-TAG>(...)");
            CJRCommonNetworkCall cJRCommonNetworkCallYdGaB1bU = companion.ydGaB1bU(this, n1vNRFSd, id2, "ACCEPT_OFFER", tag, true);
            if (!p497q7.Lx1jI.eGN7m5(this)) {
                xINpNt2d(cJRCommonNetworkCallYdGaB1bU);
            } else {
                showActivateProgress(view);
                cJRCommonNetworkCallYdGaB1bU.performNetworkRequest();
            }
        }
    }

    public final void showActivateProgress(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.findViewById(Mp.W7Cnq5.tv_activate_offer).setVisibility(8);
        net.one97.paytm.common.widgets.MY3jR.eszJ2B0a((LottieAnimationView) view.findViewById(Mp.W7Cnq5.activate_loader));
    }

    public final void v5dmPkk() {
        Intent intent = new Intent(this, (Class<?>) AJRVIPCashBackActivity.class);
        intent.putExtra("show_home_on_back", true);
        intent.putExtra("screen", "homescreenMerchant");
        startActivity(intent);
    }

    public final void v8p4FNN(final MerchantGameItem merchantGameItem) {
        String importantTerms;
        RelativeLayout relativeLayout = this.rlInitBottom;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlInitBottom");
            relativeLayout = null;
        }
        relativeLayout.setVisibility(8);
        ((LinearLayout) findViewById(Mp.W7Cnq5.gameLL)).setVisibility(8);
        RelativeLayout relativeLayout3 = this.initialisedOfferLayout;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initialisedOfferLayout");
            relativeLayout3 = null;
        }
        relativeLayout3.setVisibility(0);
        RelativeLayout relativeLayout4 = this.initialisedOfferLayout;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initialisedOfferLayout");
            relativeLayout4 = null;
        }
        ((TextView) relativeLayout4.findViewById(Mp.W7Cnq5.titleText)).setText(merchantGameItem.getInitializedOfferText());
        RelativeLayout relativeLayout5 = this.initialisedOfferLayout;
        if (relativeLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initialisedOfferLayout");
            relativeLayout5 = null;
        }
        ((TextView) relativeLayout5.findViewById(Mp.W7Cnq5.tv_days_left)).setText(merchantGameItem.getOfferRemainingTime());
        RelativeLayout relativeLayout6 = this.initialisedOfferLayout;
        if (relativeLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initialisedOfferLayout");
            relativeLayout6 = null;
        }
        TextView textView = (TextView) relativeLayout6.findViewById(Mp.W7Cnq5.offer_imp_tnc);
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        p411nc.MY3jR campaign = merchantGameItem.getCampaign();
        if (campaign == null || (importantTerms = campaign.getImportantTerms()) == null) {
            importantTerms = "";
        }
        textView.setText(companion.jNLC3lHE(importantTerms));
        RelativeLayout relativeLayout7 = this.initialisedOfferLayout;
        if (relativeLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initialisedOfferLayout");
            relativeLayout7 = null;
        }
        relativeLayout7.findViewById(Mp.W7Cnq5.tv_activate_offer).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.activity.XR9Xco
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                MerchantCashbackOfferDetailActivity.xcLzV(this.njNibPNp, merchantGameItem, view);
            }
        });
        if (TextUtils.isEmpty(merchantGameItem.getCampaign().getSurpriseText())) {
            return;
        }
        RelativeLayout relativeLayout8 = this.initialisedOfferLayout;
        if (relativeLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initialisedOfferLayout");
            relativeLayout8 = null;
        }
        int i10 = Mp.W7Cnq5.offerDetailTnc;
        ((TextView) relativeLayout8.findViewById(i10)).setText(companion.jNLC3lHE(merchantGameItem.getCampaign().getSurpriseText()));
        RelativeLayout relativeLayout9 = this.initialisedOfferLayout;
        if (relativeLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initialisedOfferLayout");
            relativeLayout9 = null;
        }
        ((TextView) relativeLayout9.findViewById(i10)).setVisibility(0);
        RelativeLayout relativeLayout10 = this.initialisedOfferLayout;
        if (relativeLayout10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initialisedOfferLayout");
        } else {
            relativeLayout2 = relativeLayout10;
        }
        ((TextView) relativeLayout2.findViewById(Mp.W7Cnq5.offerDetail)).setVisibility(0);
    }

    public final void wF4dOnYr(MerchantStage merchantStage) {
        ArrayList<p411nc.W7Cnq5> cashbackCrossPromoData;
        p411nc.W7Cnq5 w7Cnq5;
        ArrayList<p411nc.W7Cnq5> cashbackCrossPromoData2;
        p411nc.W7Cnq5 w7Cnq6;
        ArrayList<p411nc.W7Cnq5> cashbackCrossPromoData3;
        ArrayList<p411nc.W7Cnq5> cashbackCrossPromoData4;
        ArrayList<p411nc.W7Cnq5> cashbackCrossPromoData5;
        Intrinsics.checkNotNullParameter(merchantStage, "merchantStage");
        ArrayList<MerchantTasksItem> tasks = merchantStage.getTasks();
        serializable = null;
        Serializable serializable = null;
        siteId = null;
        siteId = null;
        String siteId = null;
        MerchantTasksItem merchantTasksItem = tasks != null ? tasks.get(0) : null;
        Zp.RFQ3AA8.W7Cnq5.MY3jR mY3jR = Zp.RFQ3AA8.W7Cnq5.eszJ2B0a;
        if (mY3jR.aXYSYCVY().equals(merchantTasksItem != null ? merchantTasksItem.getRedemptionType() : null)) {
            if (Zp.RFQ3AA8.XbU7b.eszJ2B0a.eszJ2B0a().equals(merchantTasksItem != null ? merchantTasksItem.getRedemptionStatus() : null)) {
                if (((merchantTasksItem == null || (cashbackCrossPromoData5 = merchantTasksItem.getCashbackCrossPromoData()) == null) ? 0 : cashbackCrossPromoData5.size()) > 0) {
                    if (((merchantTasksItem == null || (cashbackCrossPromoData4 = merchantTasksItem.getCashbackCrossPromoData()) == null) ? null : cashbackCrossPromoData4.get(0)) != null) {
                        Intent intent = new Intent(this, (Class<?>) CashbackVoucherDetailsActivity.class);
                        if ("p4b".equals(net.one97.paytm.vipcashback.helper.N1vNRFSd.zDWsfFRp().aXYSYCVY())) {
                            if (merchantTasksItem != null && (cashbackCrossPromoData3 = merchantTasksItem.getCashbackCrossPromoData()) != null) {
                                serializable = (p411nc.W7Cnq5) cashbackCrossPromoData3.get(0);
                            }
                            intent.putExtra("cb_promodata", serializable);
                        } else {
                            intent.putExtra("promocode", (merchantTasksItem == null || (cashbackCrossPromoData2 = merchantTasksItem.getCashbackCrossPromoData()) == null || (w7Cnq6 = cashbackCrossPromoData2.get(0)) == null) ? null : w7Cnq6.getCrossPromoCode());
                            if (merchantTasksItem != null && (cashbackCrossPromoData = merchantTasksItem.getCashbackCrossPromoData()) != null && (w7Cnq5 = cashbackCrossPromoData.get(0)) != null) {
                                siteId = w7Cnq5.getSiteId();
                            }
                            intent.putExtra("siteid", siteId);
                        }
                        startActivity(intent);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (mY3jR.eLbhX59K().equals(merchantTasksItem != null ? merchantTasksItem.getRedemptionType() : null)) {
            if (Zp.RFQ3AA8.XbU7b.eszJ2B0a.eszJ2B0a().equals(merchantTasksItem != null ? merchantTasksItem.getRedemptionStatus() : null)) {
                Intent intent2 = new Intent(this, (Class<?>) CashbackAdditionalOfferActivity.class);
                CashbackStageItem cashbackStageItem = new CashbackStageItem();
                cashbackStageItem.setCashbackDealData(merchantTasksItem != null ? merchantTasksItem.getCashbackDealData() : null);
                intent2.putExtra(p497q7.SFMiYa.CASHBACK_STAGE_ITEM, cashbackStageItem);
                startActivity(intent2);
                return;
            }
        }
        if (!"coins".equals(merchantTasksItem != null ? merchantTasksItem.getRedemptionType() : null)) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            nQhc4EwB(this, merchantStage.getStageGratificationText(), merchantStage.getTasks().get(0).getRedemptionText(), merchantTasksItem != null ? merchantTasksItem.isGratificationProcessed() : false, merchantTasksItem != null ? merchantTasksItem.getRrnNo() : null);
            return;
        }
        Tp.N1vNRFSd n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a;
        String strRD35B = n1vNRFSd.rD35B();
        if (strRD35B == null || strRD35B.length() == 0) {
            return;
        }
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(this, n1vNRFSd.rD35B());
    }

    public final void x1WJE9FH(final MerchantGameItem merchantGameItem, boolean isFromApi) {
        p411nc.MY3jR campaign = merchantGameItem.getCampaign();
        ((LinearLayout) findViewById(Mp.W7Cnq5.gameLL)).setVisibility(0);
        ((LinearLayout) findViewById(Mp.W7Cnq5.surpriseLl)).setVisibility(8);
        RelativeLayout relativeLayout = this.rlInitBottom;
        TextView textView = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlInitBottom");
            relativeLayout = null;
        }
        relativeLayout.setVisibility(8);
        LinearLayout linearLayout = this.llOfferSummary;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llOfferSummary");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        RelativeLayout relativeLayout2 = this.rlPayments;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlPayments");
            relativeLayout2 = null;
        }
        relativeLayout2.setVisibility(0);
        RelativeLayout relativeLayout3 = this.initialisedOfferLayout;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initialisedOfferLayout");
            relativeLayout3 = null;
        }
        relativeLayout3.setVisibility(8);
        LinearLayout linearLayout2 = this.tncImpLayoutCampaign;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tncImpLayoutCampaign");
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(8);
        LinearLayout linearLayout3 = this.tncImpLayout;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tncImpLayout");
            linearLayout3 = null;
        }
        linearLayout3.setVisibility(0);
        TextView textView2 = this.tvOfferSummary;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOfferSummary");
            textView2 = null;
        }
        textView2.setText(merchantGameItem.getTxnCountText());
        RecyclerView recyclerView = this.rvProgress;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProgress");
            recyclerView = null;
        }
        recyclerView.setFocusable(false);
        this.mAdapter = new net.one97.paytm.vipcashback.adapter.N1vNRFSd(this, merchantGameItem);
        RecyclerView recyclerView2 = this.rvProgress;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProgress");
            recyclerView2 = null;
        }
        recyclerView2.setVisibility(0);
        RecyclerView recyclerView3 = this.rvProgress;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProgress");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView4 = this.rvProgress;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProgress");
            recyclerView4 = null;
        }
        net.one97.paytm.vipcashback.adapter.N1vNRFSd n1vNRFSd = this.mAdapter;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            n1vNRFSd = null;
        }
        recyclerView4.setAdapter(n1vNRFSd);
        RelativeLayout relativeLayout4 = this.rlPayments;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlPayments");
            relativeLayout4 = null;
        }
        relativeLayout4.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.activity.JmXmcSi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MerchantCashbackOfferDetailActivity.d2pAT(this.njNibPNp, merchantGameItem, view);
            }
        });
        Zp.RFQ3AA8.GU39Hcg.MY3jR mY3jR = Zp.RFQ3AA8.GU39Hcg.eszJ2B0a;
        if (mY3jR.dUI84().equals(merchantGameItem.getGameStatus())) {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            hicDZWELbhX59K.sendOpenScreenWithDeviceInfo("/cashback-offers/merchant/progress", commonUtility.bzHsCEa(), this);
            if (isFromApi) {
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendOpenScreenWithDeviceInfo("/cashback-offers/activated-new-offer", commonUtility.bzHsCEa(), this);
            }
            TextView textView3 = this.tvOfferSummary;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOfferSummary");
                textView3 = null;
            }
            textView3.setTextSize(2, 16.0f);
            TextView textView4 = this.tvOfferDesc;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOfferDesc");
                textView4 = null;
            }
            textView4.setText(merchantGameItem.getOfferProgressConstruct());
            TextView textView5 = this.tvDaysLeftToExpire;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDaysLeftToExpire");
                textView5 = null;
            }
            textView5.setVisibility(0);
            TextView textView6 = this.tvDaysLeftToExpire;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDaysLeftToExpire");
                textView6 = null;
            }
            textView6.setText(merchantGameItem.getRemainingTime());
            TextView textView7 = this.tvGameEndTitle;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvGameEndTitle");
                textView7 = null;
            }
            textView7.setVisibility(8);
            TextView textView8 = this.tvDate;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDate");
            } else {
                textView = textView8;
            }
            textView.setVisibility(8);
            return;
        }
        if (mY3jR.aXYSYCVY().equals(merchantGameItem.getGameStatus())) {
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendOpenScreenWithDeviceInfo("/cashback-offers/merchant/completed", CommonUtility.eszJ2B0a.bzHsCEa(), this);
            TextView textView9 = this.tvOfferSummary;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOfferSummary");
                textView9 = null;
            }
            textView9.setTextSize(2, 12.0f);
            TextView textView10 = this.tvRedemptionText;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRedemptionText");
                textView10 = null;
            }
            textView10.setVisibility(0);
            TextView textView11 = this.tvRedemptionText;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRedemptionText");
                textView11 = null;
            }
            textView11.setText(merchantGameItem.getGameGratificationMessage());
            TextView textView12 = this.tvGameEndTitle;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvGameEndTitle");
                textView12 = null;
            }
            textView12.setVisibility(0);
            TextView textView13 = this.tvGameEndTitle;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvGameEndTitle");
                textView13 = null;
            }
            textView13.setText(getString(Mp.HicDZW.cash_back_congratulations));
            TextView textView14 = this.tvGameEndTitle;
            if (textView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvGameEndTitle");
                textView14 = null;
            }
            textView14.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, Kc.RFQ3AA8.color_09ac63));
            TextView textView15 = this.tvDate;
            if (textView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDate");
                textView15 = null;
            }
            textView15.setVisibility(0);
            TextView textView16 = this.tvDate;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDate");
            } else {
                textView = textView16;
            }
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            String gameCompletionTime = merchantGameItem.getGameCompletionTime();
            Intrinsics.checkNotNullExpressionValue(gameCompletionTime, "getGameCompletionTime(...)");
            textView.setText(companion.egsKh(gameCompletionTime));
            return;
        }
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendOpenScreenWithDeviceInfo("/cashback-offers/merchant/expired", "cashback", this);
        TextView textView17 = this.tvOfferSummary;
        if (textView17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOfferSummary");
            textView17 = null;
        }
        textView17.setTextSize(2, 12.0f);
        int totalTxnCount = merchantGameItem.getTotalTxnCount() - merchantGameItem.getSuccessTxnCount();
        TextView textView18 = this.tvRedemptionText;
        if (textView18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRedemptionText");
            textView18 = null;
        }
        String gameGratificationMessage = merchantGameItem.getGameGratificationMessage();
        if (gameGratificationMessage == null && (gameGratificationMessage = merchantGameItem.getGameExpiryReasonText()) == null) {
            gameGratificationMessage = getString(Mp.HicDZW.cash_back_offer_expired_txt, Integer.valueOf(totalTxnCount), Integer.valueOf(merchantGameItem.getSuccessTxnCount()), CommonMethods.eszJ2B0a.wZvYQ(merchantGameItem.getTotalTxnCount(), campaign.getOfferKeyword()));
            Intrinsics.checkNotNullExpressionValue(gameGratificationMessage, "getString(...)");
        }
        textView18.setText(gameGratificationMessage);
        TextView textView19 = this.tvRedemptionText;
        if (textView19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRedemptionText");
            textView19 = null;
        }
        textView19.setVisibility(0);
        TextView textView20 = this.tvGameEndTitle;
        if (textView20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvGameEndTitle");
            textView20 = null;
        }
        textView20.setVisibility(0);
        TextView textView21 = this.tvGameEndTitle;
        if (textView21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvGameEndTitle");
            textView21 = null;
        }
        textView21.setText(getString(Mp.HicDZW.cash_back_offer_expired));
        TextView textView22 = this.tvGameEndTitle;
        if (textView22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvGameEndTitle");
            textView22 = null;
        }
        textView22.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, Kc.RFQ3AA8.color_fd5c5c));
        TextView textView23 = this.tvDate;
        if (textView23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDate");
            textView23 = null;
        }
        textView23.setVisibility(0);
        TextView textView24 = this.tvDate;
        if (textView24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDate");
        } else {
            textView = textView24;
        }
        CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
        String gameExpiry = merchantGameItem.getGameExpiry();
        Intrinsics.checkNotNullExpressionValue(gameExpiry, "getGameExpiry(...)");
        textView.setText(companion2.egsKh(gameExpiry));
    }
}
