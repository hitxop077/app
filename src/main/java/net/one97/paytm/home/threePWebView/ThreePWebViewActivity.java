package net.one97.paytm.home.threePWebView;

import Id.CodeInfo;
import Id.DealData;
import Id.DealResponse;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.KpPYc30;
import com.google.android.exoplayer2.WRf.SMGb;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.List;
import java.util.Objects;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.databinding.ActivityThreepwebViewBinding;
import net.one97.paytm.home.threePWebView.viewmodel.ThreePWebViewModel;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0016\b\u0007\u0018\u0000 Ñ\u00012\u00020\u0001:\u0004Ò\u0001Ó\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0019\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0019\u0010\u001d\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0019\u0010 \u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u001eJ\u0019\u0010!\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\u001eJ\u000f\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\u0003J'\u0010(\u001a\u00020\t2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\tH\u0003¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010\u0003J\u0017\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\tH\u0002¢\u0006\u0004\b2\u0010\u0003J\u000f\u00103\u001a\u00020\tH\u0002¢\u0006\u0004\b3\u0010\u0003J\u0019\u00105\u001a\u00020\t2\b\u00104\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b5\u0010\u0018J\u000f\u00106\u001a\u00020\tH\u0002¢\u0006\u0004\b6\u0010\u0003J\u001f\u00109\u001a\u00020\t2\u0006\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0004H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020%2\u0006\u0010;\u001a\u00020#H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\tH\u0002¢\u0006\u0004\b>\u0010\u0003J'\u0010B\u001a\u00020\t2\u0006\u0010?\u001a\u00020%2\u0006\u0010@\u001a\u00020%2\u0006\u0010A\u001a\u00020\u0004H\u0002¢\u0006\u0004\bB\u0010CJ\u001f\u0010D\u001a\u00020\t2\u0006\u0010?\u001a\u00020%2\u0006\u0010@\u001a\u00020%H\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\t2\u0006\u0010F\u001a\u00020%H\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\tH\u0002¢\u0006\u0004\bI\u0010\u0003J\u000f\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\tH\u0002¢\u0006\u0004\bM\u0010\u0003J\u0017\u0010O\u001a\u00020\t2\u0006\u0010N\u001a\u00020%H\u0002¢\u0006\u0004\bO\u0010HJ\u000f\u0010P\u001a\u00020\tH\u0002¢\u0006\u0004\bP\u0010\u0003J\u0019\u0010R\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020%2\u0006\u0010T\u001a\u00020%H\u0002¢\u0006\u0004\bU\u0010VJ\u0019\u0010X\u001a\u0004\u0018\u00010\u00152\u0006\u0010W\u001a\u00020\u0015H\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010\\\u001a\u00020\u00152\u0006\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u0015H\u0002¢\u0006\u0004\b^\u0010_J\u0019\u0010b\u001a\u00020\t2\b\u0010a\u001a\u0004\u0018\u00010`H\u0014¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\tH\u0016¢\u0006\u0004\bd\u0010\u0003J\u000f\u0010e\u001a\u00020\tH\u0014¢\u0006\u0004\be\u0010\u0003R\u0014\u0010h\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010j\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\bi\u0010gR\u0014\u0010l\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\bk\u0010gR\u0014\u0010n\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\bm\u0010gR\u0014\u0010p\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\bo\u0010gR\u0014\u0010r\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\bq\u0010gR\u0014\u0010t\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\bs\u0010gR\u0014\u0010v\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\bu\u0010gR\u0014\u0010x\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\bw\u0010gR\u0014\u0010z\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\by\u0010gR\u0014\u0010|\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\b{\u0010gR\u0014\u0010~\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\b}\u0010gR\u0017\u0010\u0080\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010gR\u001a\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R \u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u00020#0\u0085\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001a\u0010\u008c\u0001\u001a\u00030\u0089\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0019\u0010\u008f\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0019\u0010\u0091\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008e\u0001R\u0019\u0010\u0093\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u008e\u0001R\u001a\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010gR\u0019\u0010\u0098\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0019\u0010\u009a\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0097\u0001R\u0019\u0010\u009c\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u008e\u0001R\u0019\u0010\u009e\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u008e\u0001R\u0019\u0010 \u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u008e\u0001R\u0019\u0010¢\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010\u0097\u0001R\u0018\u0010¦\u0001\u001a\u00030£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0019\u0010¨\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010\u008e\u0001R\u001a\u0010¬\u0001\u001a\u00030©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u0019\u0010®\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010\u0097\u0001R\u001c\u0010²\u0001\u001a\u0005\u0018\u00010¯\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001b\u0010µ\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0019\u0010·\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010\u008e\u0001R\u0019\u0010¹\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010\u008e\u0001R\u0019\u0010»\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010\u008e\u0001R\u0019\u0010½\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010\u008e\u0001R\u0018\u0010Á\u0001\u001a\u00030¾\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u0018\u0010Ã\u0001\u001a\u00030¾\u00018\u0002X\u0082D¢\u0006\b\n\u0006\bÂ\u0001\u0010À\u0001R\u0018\u0010Å\u0001\u001a\u00030¾\u00018\u0002X\u0082D¢\u0006\b\n\u0006\bÄ\u0001\u0010À\u0001R\u0018\u0010Ç\u0001\u001a\u00030©\u00018\u0002X\u0082D¢\u0006\b\n\u0006\bÆ\u0001\u0010«\u0001R\u0017\u0010É\u0001\u001a\u00020%8\u0002X\u0082D¢\u0006\b\n\u0006\bÈ\u0001\u0010\u0097\u0001R\u001a\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\"\u0010Ð\u0001\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001¨\u0006Ô\u0001"}, d2 = {"Lnet/one97/paytm/home/threePWebView/ThreePWebViewActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "dxmdhl6", "()Z", "wPmIc", "Lkotlin/Function0;", "", "block", "nZA6mbkU", "(Lkotlin/jvm/functions/Function0;)V", "oBgel", "xdu68", "hTBFqFPh", "qg4zObi", "jm5yZfKh", "aIDER", "awwDYus", "rVUZ0kT", "", "code", "jpIDt", "(Ljava/lang/String;)V", "mOqPmzTu", "showShimmer", "hideShimmer", "isFirstTime", "yuVF0a", "(Z)V", "catQJwg", "r3XKhbvb", "k1LND7E1", "aDAs2Wj", "Landroid/view/View;", SFConstants.VIEW, "", "startHeight", "endHeight", "lCjgB6Qn", "(Landroid/view/View;II)V", "bHQIPFRl", "z8FYmQ", "eLTtT", "zLvhw", "LId/RFQ3AA8;", "dealResponse", "k5jtefQd", "(LId/RFQ3AA8;)V", "ekiPo", "hbAvDA5", "html", "oXeC8", "cVesuPTl", "hasHowToRedeem", "hasTerms", "aYNvW", "(ZZ)V", SFAsyncDataSourceManager.DESTINATION_HEADER, "jbJcSKo", "(Landroid/view/View;)I", "xUx1Ru", "dy", "scrollY", "fromJs", "rnrPz2FW", "(IIZ)V", "eKMa02P", "(II)V", "flingDy", "o5jRF", "(I)V", "rezJjFJo", "Landroid/view/VelocityTracker;", "ncaY0ovd", "()Landroid/view/VelocityTracker;", "kizXFy", "offset", "pWVfDNv", "a3NdtE", "Landroid/webkit/WebView;", "lF33E", "(Landroid/webkit/WebView;)V", "dp", "qH1ZRC", "(I)I", "url", "ngYtJ1cC", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "loUCr", "(Landroid/content/Context;)Ljava/lang/String;", "oXxpXY", "(Ljava/lang/String;)Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onDestroy", "njNibPNp", "Ljava/lang/String;", "WEBVIEW_PAGE_OPEN", "vo5p9AUA", "WEBVIEW_PAGE_ERROR", "gmzPK", "BACK_BUTTON_CLICKED", "zYD7SXW6", "FORWARD_BUTTON_CLICKED", "xINpNt2d", "REFRESH_BUTTON_CLICKED", "fdmP9GD", "CLOSE_BUTTON_CLICKED", "vskcqLTQ", "COUPON_BOTTOMSHEET_CODE_IMP", "pz7TsV", "COPY_BOTTOMSHEET_CODE_CLICKED", "dNE3s", "OPEN_BOTTOMSHEET_CLICKED", "i2VlO", "CLOSE_BOTTOMSHEET_CLICKED", "zigsCJW", "WEBVIEW_PAGE_RESOLUTION_ERROR", "ca3iT", "NOT_INSTALLED_URL", "bBHqyf", RkpDetection.RKP_TAG, "Lnet/one97/paytm/databinding/ActivityThreepwebViewBinding;", "xnFvJEz", "Lnet/one97/paytm/databinding/ActivityThreepwebViewBinding;", "binding", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "cOkM2", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheetBehavior", "Lnet/one97/paytm/home/threePWebView/viewmodel/ThreePWebViewModel;", "sRtu3PUY", "Lnet/one97/paytm/home/threePWebView/viewmodel/ThreePWebViewModel;", "viewModel", "ytgMq", "Z", "isFirstLoad", "lw3QOa", "hasPageError", "qLTwSRg", "shouldClearHistoryOnLoad", "kEFka3", "pendingFallbackUrl", "nhkrxQ", "I", "expandedHeightHowToRedeem", "gzG2nSGx", "expandedHeightTermCondition", "aunfN", "isRedeemShown", "lxTJQA", "isTermConditionShown", "c7YX1WU9", "isCopyEnabled", "unpHX", "headerExpandedHeight", "Lnet/one97/paytm/home/threePWebView/RFQ3AA8;", "jac3rpKK", "Lnet/one97/paytm/home/threePWebView/RFQ3AA8;", "headerScrollState", "egwiL", "isFingerDown", "", "hPPIn", "F", "lastTouchY", "tEbMphw", "lastDragDy", "Landroid/animation/ValueAnimator;", "vzUOf", "Landroid/animation/ValueAnimator;", "headerSnapAnimator", "tsE7SX", "Landroid/view/VelocityTracker;", "headerVelocityTracker", "rNBr2J6", "jsOwnsScroll", "gWHlGdCk", "pendingAccordionHowTo", "mmRtg", "pendingAccordionTerms", "iAc5tE", "accordionApplied", "", "jjhZYMmG", "J", "ANIMATION_DURATION", "xDFeab8G", "EXPANDED_COLLAPSE_DURATION", "kTQyJgB", "HEADER_SNAP_DURATION", "qfNLGfG", "HEADER_SNAP_MIN_VELOCITY_PX", "iKLSkMU1", "HEADER_SNAP_DIRECTION_SLOP_PX", "pl7gz", "LId/RFQ3AA8;", "dUMDR3", "Lkotlin/Lazy;", "ut8kMkOs", "()Ljava/lang/String;", "flowName", "utI2b6", "MY3jR", "HeaderScrollBridge", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThreePWebViewActivity extends PaytmActivity {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public boolean isRedeemShown;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public BottomSheetBehavior bottomSheetBehavior;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public boolean isFingerDown;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public boolean pendingAccordionHowTo;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public int expandedHeightTermCondition;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public float lastTouchY;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public boolean accordionApplied;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public String pendingFallbackUrl;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public boolean hasPageError;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public boolean isTermConditionShown;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public boolean pendingAccordionTerms;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public int expandedHeightHowToRedeem;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public DealResponse dealResponse;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public boolean shouldClearHistoryOnLoad;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public boolean jsOwnsScroll;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public ThreePWebViewModel viewModel;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public int lastDragDy;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public VelocityTracker headerVelocityTracker;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public int headerExpandedHeight;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public ValueAnimator headerSnapAnimator;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ActivityThreepwebViewBinding binding;
    public static final int qIFPdAS = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String WEBVIEW_PAGE_OPEN = "webview_page_open";

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String WEBVIEW_PAGE_ERROR = "webview_page_error";

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final String BACK_BUTTON_CLICKED = "back_button_clicked";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final String FORWARD_BUTTON_CLICKED = "forward_button_clicked";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final String REFRESH_BUTTON_CLICKED = "refresh_button_clicked";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final String CLOSE_BUTTON_CLICKED = Ac.RFQ3AA8.GTM_KEY_PDP_EXCHANGE_CLOSE_BUTTON;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final String COUPON_BOTTOMSHEET_CODE_IMP = "coupon_bottomsheet_code_imp";

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final String COPY_BOTTOMSHEET_CODE_CLICKED = "copy_bottomsheet_code_clicked";

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final String OPEN_BOTTOMSHEET_CLICKED = "open_bottomsheet_clicked";

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final String CLOSE_BOTTOMSHEET_CLICKED = "close_bottomsheet_clicked";

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final String WEBVIEW_PAGE_RESOLUTION_ERROR = "webview_page_resolution_error";

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final String NOT_INSTALLED_URL = "https://m.paytm.me/notinstalled?";

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String TAG = "ThreePWebViewActivity";

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public boolean isFirstLoad = true;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public boolean isCopyEnabled = true;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final net.one97.paytm.home.threePWebView.RFQ3AA8 headerScrollState = new net.one97.paytm.home.threePWebView.RFQ3AA8();

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public final long ANIMATION_DURATION = 300;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public final long EXPANDED_COLLAPSE_DURATION = 200;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public final long HEADER_SNAP_DURATION = 180;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public final float HEADER_SNAP_MIN_VELOCITY_PX = 800.0f;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public final int HEADER_SNAP_DIRECTION_SLOP_PX = 8;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public final Lazy flowName = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.home.threePWebView.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ThreePWebViewActivity.yfybksym(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AnimatorListenerAdapter {
        public AAnYcst() {
        }

        public static final Unit aXYSYCVY(ThreePWebViewActivity threePWebViewActivity) {
            threePWebViewActivity.bHQIPFRl();
            return Unit.INSTANCE;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            final ThreePWebViewActivity threePWebViewActivity = ThreePWebViewActivity.this;
            threePWebViewActivity.nZA6mbkU(new Function0() { // from class: net.one97.paytm.home.threePWebView.QChIE25g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ThreePWebViewActivity.AAnYcst.aXYSYCVY(threePWebViewActivity);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0007¨\u0006\t"}, d2 = {"Lnet/one97/paytm/home/threePWebView/ThreePWebViewActivity$HeaderScrollBridge;", "", "<init>", "(Lnet/one97/paytm/home/threePWebView/ThreePWebViewActivity;)V", "onScroll", "", "scrollY", "", "dy", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class HeaderScrollBridge {
        public HeaderScrollBridge() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onScroll$lambda$1(final ThreePWebViewActivity threePWebViewActivity, final int i10, final int i11) {
            threePWebViewActivity.nZA6mbkU(new Function0() { // from class: net.one97.paytm.home.threePWebView.I1KGSb0S
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ThreePWebViewActivity.HeaderScrollBridge.onScroll$lambda$1$lambda$0(threePWebViewActivity, i10, i11);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onScroll$lambda$1$lambda$0(ThreePWebViewActivity threePWebViewActivity, int i10, int i11) {
            threePWebViewActivity.rnrPz2FW(i10, i11, true);
            return Unit.INSTANCE;
        }

        @JavascriptInterface
        public final void onScroll(final int scrollY, final int dy) {
            Handler handler = new Handler(Looper.getMainLooper());
            final ThreePWebViewActivity threePWebViewActivity = ThreePWebViewActivity.this;
            handler.post(new Runnable() { // from class: net.one97.paytm.home.threePWebView.UjGBKKw
                @Override // java.lang.Runnable
                public final void run() {
                    ThreePWebViewActivity.HeaderScrollBridge.onScroll$lambda$1(threePWebViewActivity, dy, scrollY);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends BottomSheetBehavior.W7Cnq5 {
        public LNd998w() {
        }

        public static final void dUI84(final ThreePWebViewActivity threePWebViewActivity) {
            threePWebViewActivity.nZA6mbkU(new Function0() { // from class: net.one97.paytm.home.threePWebView.YcaGN
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ThreePWebViewActivity.LNd998w.oZ7qYn(threePWebViewActivity);
                }
            });
        }

        public static final void ivfTYNl(final ThreePWebViewActivity threePWebViewActivity) {
            threePWebViewActivity.nZA6mbkU(new Function0() { // from class: net.one97.paytm.home.threePWebView.QLaNltKD
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ThreePWebViewActivity.LNd998w.osx7Pl0E(threePWebViewActivity);
                }
            });
        }

        public static final Unit oZ7qYn(ThreePWebViewActivity threePWebViewActivity) {
            ActivityThreepwebViewBinding activityThreepwebViewBinding = threePWebViewActivity.binding;
            if (activityThreepwebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding = null;
            }
            activityThreepwebViewBinding.overlayView.setVisibility(8);
            return Unit.INSTANCE;
        }

        public static final Unit osx7Pl0E(ThreePWebViewActivity threePWebViewActivity) {
            ActivityThreepwebViewBinding activityThreepwebViewBinding = threePWebViewActivity.binding;
            if (activityThreepwebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding = null;
            }
            activityThreepwebViewBinding.sheetScrollView.rJCQt16(33);
            return Unit.INSTANCE;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (ThreePWebViewActivity.this.dxmdhl6()) {
                ActivityThreepwebViewBinding activityThreepwebViewBinding = ThreePWebViewActivity.this.binding;
                ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
                if (activityThreepwebViewBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityThreepwebViewBinding = null;
                }
                activityThreepwebViewBinding.overlayView.setVisibility(0);
                ActivityThreepwebViewBinding activityThreepwebViewBinding3 = ThreePWebViewActivity.this.binding;
                if (activityThreepwebViewBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityThreepwebViewBinding2 = activityThreepwebViewBinding3;
                }
                activityThreepwebViewBinding2.overlayView.setAlpha(f10);
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (ThreePWebViewActivity.this.dxmdhl6()) {
                ActivityThreepwebViewBinding activityThreepwebViewBinding = null;
                if (i10 == 3) {
                    ThreePWebViewActivity.this.qg4zObi();
                    ActivityThreepwebViewBinding activityThreepwebViewBinding2 = ThreePWebViewActivity.this.binding;
                    if (activityThreepwebViewBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding2 = null;
                    }
                    activityThreepwebViewBinding2.overlayView.setVisibility(0);
                    ActivityThreepwebViewBinding activityThreepwebViewBinding3 = ThreePWebViewActivity.this.binding;
                    if (activityThreepwebViewBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityThreepwebViewBinding = activityThreepwebViewBinding3;
                    }
                    activityThreepwebViewBinding.overlayView.animate().alpha(1.0f).setDuration(ThreePWebViewActivity.this.EXPANDED_COLLAPSE_DURATION).start();
                    return;
                }
                if (i10 != 4) {
                    return;
                }
                ThreePWebViewActivity.this.jm5yZfKh();
                ActivityThreepwebViewBinding activityThreepwebViewBinding4 = ThreePWebViewActivity.this.binding;
                if (activityThreepwebViewBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityThreepwebViewBinding4 = null;
                }
                NestedScrollView nestedScrollView = activityThreepwebViewBinding4.sheetScrollView;
                final ThreePWebViewActivity threePWebViewActivity = ThreePWebViewActivity.this;
                nestedScrollView.post(new Runnable() { // from class: net.one97.paytm.home.threePWebView.UvR31Td
                    @Override // java.lang.Runnable
                    public final void run() {
                        ThreePWebViewActivity.LNd998w.ivfTYNl(threePWebViewActivity);
                    }
                });
                ActivityThreepwebViewBinding activityThreepwebViewBinding5 = ThreePWebViewActivity.this.binding;
                if (activityThreepwebViewBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityThreepwebViewBinding = activityThreepwebViewBinding5;
                }
                ViewPropertyAnimator duration = activityThreepwebViewBinding.overlayView.animate().alpha(0.0f).setDuration(ThreePWebViewActivity.this.EXPANDED_COLLAPSE_DURATION);
                final ThreePWebViewActivity threePWebViewActivity2 = ThreePWebViewActivity.this;
                duration.withEndAction(new Runnable() { // from class: net.one97.paytm.home.threePWebView.O0DWnU
                    @Override // java.lang.Runnable
                    public final void run() {
                        ThreePWebViewActivity.LNd998w.dUI84(threePWebViewActivity2);
                    }
                }).start();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends WebViewClient {
        public N1vNRFSd() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (ThreePWebViewActivity.this.dxmdhl6()) {
                String unused = ThreePWebViewActivity.this.TAG;
                ActivityThreepwebViewBinding activityThreepwebViewBinding = ThreePWebViewActivity.this.binding;
                ThreePWebViewModel threePWebViewModel = null;
                if (activityThreepwebViewBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityThreepwebViewBinding = null;
                }
                activityThreepwebViewBinding.urlPlaceholder.setText(str == null ? "" : str);
                String str2 = ThreePWebViewActivity.this.pendingFallbackUrl;
                if (str2 != null) {
                    ThreePWebViewActivity threePWebViewActivity = ThreePWebViewActivity.this;
                    if (threePWebViewActivity.shouldClearHistoryOnLoad && str != null && StringsKt.startsWith$default(str, str2, false, 2, (Object) null)) {
                        threePWebViewActivity.shouldClearHistoryOnLoad = false;
                        threePWebViewActivity.pendingFallbackUrl = null;
                        if (webView != null) {
                            webView.clearHistory();
                        }
                        String unused2 = threePWebViewActivity.TAG;
                    }
                }
                if (str != null && str.length() != 0 && StringsKt.startsWith$default(str, ThreePWebViewActivity.this.NOT_INSTALLED_URL, false, 2, (Object) null)) {
                    String unused3 = ThreePWebViewActivity.this.TAG;
                    ThreePWebViewModel threePWebViewModel2 = ThreePWebViewActivity.this.viewModel;
                    if (threePWebViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        threePWebViewModel2 = null;
                    }
                    threePWebViewModel2.hk3cm(ThreePWebViewActivity.this.WEBVIEW_PAGE_RESOLUTION_ERROR, ThreePWebViewActivity.this.dealResponse, ThreePWebViewActivity.this.ut8kMkOs());
                }
                ThreePWebViewActivity.this.zLvhw();
                ThreePWebViewActivity.this.lF33E(webView);
                if (!ThreePWebViewActivity.this.isFirstLoad || ThreePWebViewActivity.this.hasPageError) {
                    return;
                }
                ThreePWebViewActivity.this.isFirstLoad = false;
                ThreePWebViewModel threePWebViewModel3 = ThreePWebViewActivity.this.viewModel;
                if (threePWebViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    threePWebViewModel = threePWebViewModel3;
                }
                threePWebViewModel.hk3cm(ThreePWebViewActivity.this.WEBVIEW_PAGE_OPEN, ThreePWebViewActivity.this.dealResponse, ThreePWebViewActivity.this.ut8kMkOs());
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            if (ThreePWebViewActivity.this.dxmdhl6()) {
                String unused = ThreePWebViewActivity.this.TAG;
                ThreePWebViewActivity.this.hasPageError = false;
                ThreePWebViewActivity.this.jsOwnsScroll = false;
                ActivityThreepwebViewBinding activityThreepwebViewBinding = ThreePWebViewActivity.this.binding;
                if (activityThreepwebViewBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityThreepwebViewBinding = null;
                }
                TextView textView = activityThreepwebViewBinding.urlPlaceholder;
                if (str == null) {
                    str = "";
                }
                textView.setText(str);
                ThreePWebViewActivity.this.zLvhw();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
            if (ThreePWebViewActivity.this.dxmdhl6()) {
                ThreePWebViewActivity.this.hasPageError = true;
                String unused = ThreePWebViewActivity.this.TAG;
                ThreePWebViewModel threePWebViewModel = ThreePWebViewActivity.this.viewModel;
                if (threePWebViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    threePWebViewModel = null;
                }
                threePWebViewModel.hk3cm(ThreePWebViewActivity.this.WEBVIEW_PAGE_ERROR, ThreePWebViewActivity.this.dealResponse, ThreePWebViewActivity.this.ut8kMkOs());
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (ThreePWebViewActivity.this.dxmdhl6()) {
                ThreePWebViewActivity.this.hasPageError = true;
                String unused = ThreePWebViewActivity.this.TAG;
                if (webResourceResponse != null) {
                    webResourceResponse.getStatusCode();
                }
                ThreePWebViewModel threePWebViewModel = null;
                Objects.toString(webResourceRequest != null ? webResourceRequest.getUrl() : null);
                ThreePWebViewModel threePWebViewModel2 = ThreePWebViewActivity.this.viewModel;
                if (threePWebViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    threePWebViewModel = threePWebViewModel2;
                }
                threePWebViewModel.hk3cm(ThreePWebViewActivity.this.WEBVIEW_PAGE_ERROR, ThreePWebViewActivity.this.dealResponse, ThreePWebViewActivity.this.ut8kMkOs());
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            Uri url;
            String string;
            String str;
            if (webResourceRequest != null && (url = webResourceRequest.getUrl()) != null && (string = url.toString()) != null) {
                if (!ThreePWebViewActivity.this.dxmdhl6()) {
                    return true;
                }
                String unused = ThreePWebViewActivity.this.TAG;
                if (!StringsKt.startsWith$default(string, "http://", false, 2, (Object) null) && !StringsKt.startsWith$default(string, "https://", false, 2, (Object) null)) {
                    try {
                        if (StringsKt.startsWith$default(string, "paytmmp://", false, 2, (Object) null)) {
                            if (StringsKt.contains$default((CharSequence) string, (CharSequence) "?", false, 2, (Object) null)) {
                                str = string + "&utmSrc=3PREDEEM";
                            } else {
                                str = string + "?utmSrc=3PREDEEM";
                            }
                            String str2 = str;
                            String unused2 = ThreePWebViewActivity.this.TAG;
                            net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, ThreePWebViewActivity.this, str2, null, null, 8, null);
                        } else {
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(string));
                            if (intent.resolveActivity(ThreePWebViewActivity.this.getPackageManager()) != null) {
                                String unused3 = ThreePWebViewActivity.this.TAG;
                                ThreePWebViewActivity.this.startActivity(intent);
                            } else {
                                String strNgYtJ1cC = ThreePWebViewActivity.this.ngYtJ1cC(string);
                                if (strNgYtJ1cC != null) {
                                    String unused4 = ThreePWebViewActivity.this.TAG;
                                    ThreePWebViewActivity.this.shouldClearHistoryOnLoad = true;
                                    ThreePWebViewActivity.this.pendingFallbackUrl = strNgYtJ1cC;
                                    if (webView != null) {
                                        webView.loadUrl(strNgYtJ1cC);
                                    }
                                } else {
                                    String unused5 = ThreePWebViewActivity.this.TAG;
                                    if (webView != null && webView.canGoBack()) {
                                        webView.goBack();
                                    }
                                }
                            }
                        }
                    } catch (Exception e10) {
                        String unused6 = ThreePWebViewActivity.this.TAG;
                        e10.getMessage();
                        e10.getLocalizedMessage();
                    }
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public RFQ3AA8(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends WebChromeClient {
        public final /* synthetic */ String aXYSYCVY;

        public XbU7b(String str) {
            this.aXYSYCVY = str;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i10) {
            super.onProgressChanged(webView, i10);
            if (ThreePWebViewActivity.this.dxmdhl6()) {
                String unused = ThreePWebViewActivity.this.TAG;
                ActivityThreepwebViewBinding activityThreepwebViewBinding = ThreePWebViewActivity.this.binding;
                if (activityThreepwebViewBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityThreepwebViewBinding = null;
                }
                TextView textView = activityThreepwebViewBinding.urlPlaceholder;
                String url = webView != null ? webView.getUrl() : null;
                if (url == null) {
                    url = "";
                }
                textView.setText(url);
                ThreePWebViewActivity.this.zLvhw();
            }
        }
    }

    private final void awwDYus() {
        ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        activityThreepwebViewBinding.sheetScrollView.post(new Runnable() { // from class: net.one97.paytm.home.threePWebView.H8UuVVi
            @Override // java.lang.Runnable
            public final void run() {
                ThreePWebViewActivity.sxFvHXY(this.njNibPNp);
            }
        });
    }

    public static final void b2Rm3GCi(final ThreePWebViewActivity threePWebViewActivity) {
        threePWebViewActivity.nZA6mbkU(new Function0() { // from class: net.one97.paytm.home.threePWebView.LksRT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ThreePWebViewActivity.bbm3Ae8Q(this.njNibPNp);
            }
        });
    }

    public static final Unit bbm3Ae8Q(ThreePWebViewActivity threePWebViewActivity) {
        ActivityThreepwebViewBinding activityThreepwebViewBinding = threePWebViewActivity.binding;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        int height = activityThreepwebViewBinding.headerBar.getHeight();
        if (height > 0) {
            threePWebViewActivity.headerExpandedHeight = height;
            threePWebViewActivity.headerScrollState.ivfTYNl(height);
            threePWebViewActivity.a3NdtE();
        }
        return Unit.INSTANCE;
    }

    public static final void cHqesYC(ThreePWebViewActivity threePWebViewActivity, View view) {
        threePWebViewActivity.hTBFqFPh();
    }

    public static final void dtqdTx(ThreePWebViewActivity threePWebViewActivity, View view) {
        threePWebViewActivity.hbAvDA5();
    }

    public static final Unit eYV4OT(ThreePWebViewActivity threePWebViewActivity) {
        ActivityThreepwebViewBinding activityThreepwebViewBinding = threePWebViewActivity.binding;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        activityThreepwebViewBinding.sheetScrollView.rJCQt16(33);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void eeNMl(ThreePWebViewActivity threePWebViewActivity, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        threePWebViewActivity.yuVF0a(z10);
    }

    public static final void egPsQi(ThreePWebViewActivity threePWebViewActivity, View view) {
        if (threePWebViewActivity.isTermConditionShown) {
            mEx3H(threePWebViewActivity, false, 1, null);
        } else {
            hKDYFgjB(threePWebViewActivity, false, 1, null);
            fNlKEW8(threePWebViewActivity, false, 1, null);
        }
    }

    public static /* synthetic */ void fNlKEW8(ThreePWebViewActivity threePWebViewActivity, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        threePWebViewActivity.catQJwg(z10);
    }

    public static final void fl0uGCpi(ThreePWebViewActivity threePWebViewActivity, ViewGroup.LayoutParams layoutParams, View view, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (threePWebViewActivity.dxmdhl6()) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            view.setLayoutParams(layoutParams);
            threePWebViewActivity.bHQIPFRl();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x008a  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    public static final boolean gPR8wSDL(ThreePWebViewActivity threePWebViewActivity, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        float yVelocity;
        BottomSheetBehavior bottomSheetBehavior;
        float f10;
        if (!threePWebViewActivity.wPmIc()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i10 = 1;
        if (actionMasked != 0) {
            BottomSheetBehavior bottomSheetBehavior2 = null;
            if (actionMasked == 1) {
                velocityTracker = threePWebViewActivity.headerVelocityTracker;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (velocityTracker != null) {
                    velocityTracker.computeCurrentVelocity(1000);
                }
                if (velocityTracker != null) {
                    yVelocity = velocityTracker.getYVelocity();
                } else {
                    yVelocity = 0.0f;
                }
                threePWebViewActivity.isFingerDown = false;
                threePWebViewActivity.kizXFy();
                if (threePWebViewActivity.wPmIc()) {
                    bottomSheetBehavior = threePWebViewActivity.bottomSheetBehavior;
                    if (bottomSheetBehavior == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
                    } else {
                        bottomSheetBehavior2 = bottomSheetBehavior;
                    }
                    if (bottomSheetBehavior2.getState() != 3) {
                        f10 = threePWebViewActivity.HEADER_SNAP_MIN_VELOCITY_PX;
                        if (yVelocity >= (-f10)) {
                            if (yVelocity > f10) {
                                i10 = -1;
                            } else {
                                i10 = threePWebViewActivity.lastDragDy;
                            }
                        }
                        threePWebViewActivity.o5jRF(i10);
                    }
                }
            } else if (actionMasked == 2) {
                threePWebViewActivity.ncaY0ovd().addMovement(motionEvent);
                if (threePWebViewActivity.wPmIc()) {
                    BottomSheetBehavior bottomSheetBehavior3 = threePWebViewActivity.bottomSheetBehavior;
                    if (bottomSheetBehavior3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
                    } else {
                        bottomSheetBehavior2 = bottomSheetBehavior3;
                    }
                    if (bottomSheetBehavior2.getState() != 3) {
                        int y10 = (int) (threePWebViewActivity.lastTouchY - motionEvent.getY());
                        threePWebViewActivity.lastTouchY = motionEvent.getY();
                        if (y10 != 0) {
                            threePWebViewActivity.lastDragDy = y10;
                            threePWebViewActivity.rnrPz2FW(y10, 1, false);
                        }
                    }
                }
            } else if (actionMasked == 3) {
                velocityTracker = threePWebViewActivity.headerVelocityTracker;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (velocityTracker != null) {
                    velocityTracker.computeCurrentVelocity(1000);
                }
                if (velocityTracker != null) {
                    yVelocity = velocityTracker.getYVelocity();
                } else {
                    yVelocity = 0.0f;
                }
                threePWebViewActivity.isFingerDown = false;
                threePWebViewActivity.kizXFy();
                if (threePWebViewActivity.wPmIc()) {
                    bottomSheetBehavior = threePWebViewActivity.bottomSheetBehavior;
                    if (bottomSheetBehavior == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
                    } else {
                        bottomSheetBehavior2 = bottomSheetBehavior;
                    }
                    if (bottomSheetBehavior2.getState() != 3) {
                        f10 = threePWebViewActivity.HEADER_SNAP_MIN_VELOCITY_PX;
                        if (yVelocity >= (-f10)) {
                            if (yVelocity > f10) {
                                i10 = -1;
                            } else {
                                i10 = threePWebViewActivity.lastDragDy;
                            }
                        }
                        threePWebViewActivity.o5jRF(i10);
                    }
                }
            }
        } else {
            threePWebViewActivity.isFingerDown = true;
            threePWebViewActivity.lastTouchY = motionEvent.getY();
            threePWebViewActivity.lastDragDy = 0;
            threePWebViewActivity.rezJjFJo();
            threePWebViewActivity.ncaY0ovd().addMovement(motionEvent);
        }
        return false;
    }

    public static final Unit h8vFiYqL(ThreePWebViewActivity threePWebViewActivity) {
        threePWebViewActivity.z8FYmQ();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void hKDYFgjB(ThreePWebViewActivity threePWebViewActivity, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        threePWebViewActivity.r3XKhbvb(z10);
    }

    private final void hideShimmer() {
        ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
        ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        activityThreepwebViewBinding.footerShimmer.mTWLV();
        ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
        if (activityThreepwebViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityThreepwebViewBinding2 = activityThreepwebViewBinding3;
        }
        activityThreepwebViewBinding2.footerShimmer.setVisibility(8);
    }

    public static final void iQdQxA(ThreePWebViewActivity threePWebViewActivity, View view) {
        String str = threePWebViewActivity.TAG;
        ActivityThreepwebViewBinding activityThreepwebViewBinding = threePWebViewActivity.binding;
        ThreePWebViewModel threePWebViewModel = null;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        activityThreepwebViewBinding.webView.reload();
        ThreePWebViewModel threePWebViewModel2 = threePWebViewActivity.viewModel;
        if (threePWebViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            threePWebViewModel = threePWebViewModel2;
        }
        threePWebViewModel.hk3cm(threePWebViewActivity.REFRESH_BUTTON_CLICKED, threePWebViewActivity.dealResponse, threePWebViewActivity.ut8kMkOs());
    }

    public static final void idA9qq(ThreePWebViewActivity threePWebViewActivity) {
        if (!threePWebViewActivity.dxmdhl6() || threePWebViewActivity.accordionApplied) {
            return;
        }
        ActivityThreepwebViewBinding activityThreepwebViewBinding = threePWebViewActivity.binding;
        ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        if (activityThreepwebViewBinding.howToRedeemTvll.getHeight() > 0) {
            ActivityThreepwebViewBinding activityThreepwebViewBinding3 = threePWebViewActivity.binding;
            if (activityThreepwebViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding3 = null;
            }
            threePWebViewActivity.expandedHeightHowToRedeem = activityThreepwebViewBinding3.howToRedeemTvll.getHeight();
        }
        ActivityThreepwebViewBinding activityThreepwebViewBinding4 = threePWebViewActivity.binding;
        if (activityThreepwebViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding4 = null;
        }
        if (activityThreepwebViewBinding4.termsAndConditionsLL.getHeight() > 0) {
            ActivityThreepwebViewBinding activityThreepwebViewBinding5 = threePWebViewActivity.binding;
            if (activityThreepwebViewBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityThreepwebViewBinding2 = activityThreepwebViewBinding5;
            }
            threePWebViewActivity.expandedHeightTermCondition = activityThreepwebViewBinding2.termsAndConditionsLL.getHeight();
        }
        threePWebViewActivity.aYNvW(threePWebViewActivity.pendingAccordionHowTo, threePWebViewActivity.pendingAccordionTerms);
        threePWebViewActivity.accordionApplied = true;
        threePWebViewActivity.bHQIPFRl();
    }

    public static final void ii763sXT(ThreePWebViewActivity threePWebViewActivity, View view) {
        String str = threePWebViewActivity.TAG;
        threePWebViewActivity.finish();
        ThreePWebViewModel threePWebViewModel = threePWebViewActivity.viewModel;
        if (threePWebViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            threePWebViewModel = null;
        }
        threePWebViewModel.hk3cm(threePWebViewActivity.CLOSE_BUTTON_CLICKED, threePWebViewActivity.dealResponse, threePWebViewActivity.ut8kMkOs());
    }

    public static final void kNsovV(ThreePWebViewActivity threePWebViewActivity, View view, int i10, int i11, int i12, int i13) {
        if (!threePWebViewActivity.wPmIc() || threePWebViewActivity.jsOwnsScroll || threePWebViewActivity.isFingerDown) {
            return;
        }
        ValueAnimator valueAnimator = threePWebViewActivity.headerSnapAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            BottomSheetBehavior bottomSheetBehavior = threePWebViewActivity.bottomSheetBehavior;
            if (bottomSheetBehavior == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
                bottomSheetBehavior = null;
            }
            if (bottomSheetBehavior.getState() == 3) {
                return;
            }
            threePWebViewActivity.eKMa02P(i11 - i13, i11);
        }
    }

    public static final void l67YuttP(ThreePWebViewActivity threePWebViewActivity, View view) {
        threePWebViewActivity.hbAvDA5();
    }

    public static final void l9JoL(ThreePWebViewActivity threePWebViewActivity, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (threePWebViewActivity.dxmdhl6()) {
            net.one97.paytm.home.threePWebView.RFQ3AA8 rfq3aa8 = threePWebViewActivity.headerScrollState;
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            threePWebViewActivity.pWVfDNv(rfq3aa8.osx7Pl0E(((Integer) animatedValue).intValue()));
        }
    }

    public static /* synthetic */ void mEx3H(ThreePWebViewActivity threePWebViewActivity, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        threePWebViewActivity.k1LND7E1(z10);
    }

    public static final void nixfT0(final ThreePWebViewActivity threePWebViewActivity, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        threePWebViewActivity.nZA6mbkU(new Function0() { // from class: net.one97.paytm.home.threePWebView.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ThreePWebViewActivity.zqnm7T(this.njNibPNp);
            }
        });
    }

    private final void oBgel() {
        ThreePWebViewModel threePWebViewModel = this.viewModel;
        ThreePWebViewModel threePWebViewModel2 = null;
        if (threePWebViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            threePWebViewModel = null;
        }
        threePWebViewModel.getUiState().observe(this, new RFQ3AA8(new Function1() { // from class: net.one97.paytm.home.threePWebView.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThreePWebViewActivity.zECWbFJ(this.njNibPNp, (net.one97.paytm.home.threePWebView.viewmodel.AAnYcst) obj);
            }
        }));
        ThreePWebViewModel threePWebViewModel3 = this.viewModel;
        if (threePWebViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            threePWebViewModel3 = null;
        }
        threePWebViewModel3.getVoucherCode().observe(this, new RFQ3AA8(new Function1() { // from class: net.one97.paytm.home.threePWebView.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThreePWebViewActivity.tGEOvI2(this.njNibPNp, (String) obj);
            }
        }));
        ThreePWebViewModel threePWebViewModel4 = this.viewModel;
        if (threePWebViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            threePWebViewModel4 = null;
        }
        threePWebViewModel4.getBottomSheetHeight().observe(this, new RFQ3AA8(new Function1() { // from class: net.one97.paytm.home.threePWebView.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThreePWebViewActivity.zQo6G(this.njNibPNp, (Integer) obj);
            }
        }));
        ThreePWebViewModel threePWebViewModel5 = this.viewModel;
        if (threePWebViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            threePWebViewModel2 = threePWebViewModel5;
        }
        threePWebViewModel2.getWebViewBottomMargin().observe(this, new RFQ3AA8(new Function1() { // from class: net.one97.paytm.home.threePWebView.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThreePWebViewActivity.yhZm6(this.njNibPNp, (Integer) obj);
            }
        }));
    }

    public static final void oTNo2(final ThreePWebViewActivity threePWebViewActivity, final boolean z10, final boolean z11) {
        threePWebViewActivity.nZA6mbkU(new Function0() { // from class: net.one97.paytm.home.threePWebView.IMpOqqn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ThreePWebViewActivity.verQq(this.njNibPNp, z10, z11);
            }
        });
    }

    private final int qH1ZRC(int dp2) {
        return (int) TypedValue.applyDimension(1, dp2, getResources().getDisplayMetrics());
    }

    public static final void sxFvHXY(final ThreePWebViewActivity threePWebViewActivity) {
        threePWebViewActivity.nZA6mbkU(new Function0() { // from class: net.one97.paytm.home.threePWebView.AliKj1I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ThreePWebViewActivity.eYV4OT(this.njNibPNp);
            }
        });
    }

    public static final Unit tGEOvI2(ThreePWebViewActivity threePWebViewActivity, String str) {
        if (!threePWebViewActivity.dxmdhl6()) {
            return Unit.INSTANCE;
        }
        ActivityThreepwebViewBinding activityThreepwebViewBinding = threePWebViewActivity.binding;
        ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        if (activityThreepwebViewBinding.footerShimmer.getVisibility() == 0) {
            return Unit.INSTANCE;
        }
        ActivityThreepwebViewBinding activityThreepwebViewBinding3 = threePWebViewActivity.binding;
        if (activityThreepwebViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityThreepwebViewBinding2 = activityThreepwebViewBinding3;
        }
        if (activityThreepwebViewBinding2.bottomSheetContent.getVisibility() != 0) {
            return Unit.INSTANCE;
        }
        threePWebViewActivity.jpIDt(str);
        return Unit.INSTANCE;
    }

    public static final void ujRx4Hw0(ThreePWebViewActivity threePWebViewActivity, View view) {
        if (threePWebViewActivity.isRedeemShown) {
            fNlKEW8(threePWebViewActivity, false, 1, null);
        } else {
            eeNMl(threePWebViewActivity, false, 1, null);
            mEx3H(threePWebViewActivity, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String ut8kMkOs() {
        return (String) this.flowName.getValue();
    }

    public static final Unit verQq(ThreePWebViewActivity threePWebViewActivity, boolean z10, boolean z11) {
        threePWebViewActivity.pendingAccordionHowTo = z10;
        threePWebViewActivity.pendingAccordionTerms = z11;
        threePWebViewActivity.accordionApplied = false;
        if (threePWebViewActivity.wPmIc()) {
            BottomSheetBehavior bottomSheetBehavior = threePWebViewActivity.bottomSheetBehavior;
            if (bottomSheetBehavior == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
                bottomSheetBehavior = null;
            }
            if (bottomSheetBehavior.getState() == 3) {
                threePWebViewActivity.cVesuPTl();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void wfoNLtWI(ThreePWebViewActivity threePWebViewActivity, View view) {
        String str = threePWebViewActivity.TAG;
        ActivityThreepwebViewBinding activityThreepwebViewBinding = threePWebViewActivity.binding;
        ThreePWebViewModel threePWebViewModel = null;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        activityThreepwebViewBinding.webView.goForward();
        ThreePWebViewModel threePWebViewModel2 = threePWebViewActivity.viewModel;
        if (threePWebViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            threePWebViewModel = threePWebViewModel2;
        }
        threePWebViewModel.hk3cm(threePWebViewActivity.FORWARD_BUTTON_CLICKED, threePWebViewActivity.dealResponse, threePWebViewActivity.ut8kMkOs());
    }

    public static final void y2LsG(ThreePWebViewActivity threePWebViewActivity, View view) {
        threePWebViewActivity.hTBFqFPh();
    }

    public static final String yfybksym(ThreePWebViewActivity threePWebViewActivity) {
        return threePWebViewActivity.getIntent().getStringExtra("flow");
    }

    public static final Unit yhZm6(ThreePWebViewActivity threePWebViewActivity, Integer num) {
        if (!threePWebViewActivity.dxmdhl6()) {
            return Unit.INSTANCE;
        }
        ActivityThreepwebViewBinding activityThreepwebViewBinding = threePWebViewActivity.binding;
        ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        if (activityThreepwebViewBinding.bottomSheetContent.getVisibility() != 0) {
            return Unit.INSTANCE;
        }
        ActivityThreepwebViewBinding activityThreepwebViewBinding3 = threePWebViewActivity.binding;
        if (activityThreepwebViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding3 = null;
        }
        ViewGroup.LayoutParams layoutParams = activityThreepwebViewBinding3.webView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNull(num);
        marginLayoutParams.bottomMargin = threePWebViewActivity.qH1ZRC(num.intValue());
        ActivityThreepwebViewBinding activityThreepwebViewBinding4 = threePWebViewActivity.binding;
        if (activityThreepwebViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityThreepwebViewBinding2 = activityThreepwebViewBinding4;
        }
        activityThreepwebViewBinding2.webView.setLayoutParams(marginLayoutParams);
        return Unit.INSTANCE;
    }

    public static final void ymaVJO(final ThreePWebViewActivity threePWebViewActivity) {
        threePWebViewActivity.nZA6mbkU(new Function0() { // from class: net.one97.paytm.home.threePWebView.RkdvoZ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ThreePWebViewActivity.h8vFiYqL(this.njNibPNp);
            }
        });
    }

    public static final Unit zECWbFJ(ThreePWebViewActivity threePWebViewActivity, net.one97.paytm.home.threePWebView.viewmodel.AAnYcst aAnYcst) {
        if (!threePWebViewActivity.dxmdhl6()) {
            return Unit.INSTANCE;
        }
        if (aAnYcst instanceof net.one97.paytm.home.threePWebView.viewmodel.AAnYcst.C1633AAnYcst) {
            threePWebViewActivity.showShimmer();
        } else if (aAnYcst instanceof net.one97.paytm.home.threePWebView.viewmodel.AAnYcst.RFQ3AA8) {
            threePWebViewActivity.hideShimmer();
            threePWebViewActivity.k5jtefQd(((net.one97.paytm.home.threePWebView.viewmodel.AAnYcst.RFQ3AA8) aAnYcst).eszJ2B0a());
            ActivityThreepwebViewBinding activityThreepwebViewBinding = threePWebViewActivity.binding;
            BottomSheetBehavior bottomSheetBehavior = null;
            if (activityThreepwebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding = null;
            }
            if (activityThreepwebViewBinding.bottomSheetContent.getVisibility() != 0) {
                return Unit.INSTANCE;
            }
            ThreePWebViewModel threePWebViewModel = threePWebViewActivity.viewModel;
            if (threePWebViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                threePWebViewModel = null;
            }
            threePWebViewActivity.jpIDt((String) threePWebViewModel.getVoucherCode().getValue());
            threePWebViewActivity.mOqPmzTu();
            ThreePWebViewModel threePWebViewModel2 = threePWebViewActivity.viewModel;
            if (threePWebViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                threePWebViewModel2 = null;
            }
            Integer num = (Integer) threePWebViewModel2.getBottomSheetHeight().getValue();
            if (num != null) {
                int iIntValue = num.intValue();
                if (threePWebViewActivity.wPmIc()) {
                    BottomSheetBehavior bottomSheetBehavior2 = threePWebViewActivity.bottomSheetBehavior;
                    if (bottomSheetBehavior2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
                    } else {
                        bottomSheetBehavior = bottomSheetBehavior2;
                    }
                    bottomSheetBehavior.setPeekHeight(threePWebViewActivity.qH1ZRC(iIntValue));
                }
            }
        } else {
            if (!(aAnYcst instanceof net.one97.paytm.home.threePWebView.viewmodel.AAnYcst.MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            threePWebViewActivity.hideShimmer();
            threePWebViewActivity.ekiPo();
        }
        return Unit.INSTANCE;
    }

    public static final void zHXKq7(ThreePWebViewActivity threePWebViewActivity, View view) {
        String str = threePWebViewActivity.TAG;
        ActivityThreepwebViewBinding activityThreepwebViewBinding = threePWebViewActivity.binding;
        ThreePWebViewModel threePWebViewModel = null;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        activityThreepwebViewBinding.webView.goBack();
        ThreePWebViewModel threePWebViewModel2 = threePWebViewActivity.viewModel;
        if (threePWebViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            threePWebViewModel = threePWebViewModel2;
        }
        threePWebViewModel.hk3cm(threePWebViewActivity.BACK_BUTTON_CLICKED, threePWebViewActivity.dealResponse, threePWebViewActivity.ut8kMkOs());
    }

    public static final Unit zQo6G(ThreePWebViewActivity threePWebViewActivity, Integer num) {
        if (!threePWebViewActivity.wPmIc()) {
            return Unit.INSTANCE;
        }
        ActivityThreepwebViewBinding activityThreepwebViewBinding = threePWebViewActivity.binding;
        BottomSheetBehavior bottomSheetBehavior = null;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        if (activityThreepwebViewBinding.footerShimmer.getVisibility() == 0) {
            return Unit.INSTANCE;
        }
        ActivityThreepwebViewBinding activityThreepwebViewBinding2 = threePWebViewActivity.binding;
        if (activityThreepwebViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding2 = null;
        }
        if (activityThreepwebViewBinding2.bottomSheetContent.getVisibility() != 0) {
            return Unit.INSTANCE;
        }
        BottomSheetBehavior bottomSheetBehavior2 = threePWebViewActivity.bottomSheetBehavior;
        if (bottomSheetBehavior2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
        } else {
            bottomSheetBehavior = bottomSheetBehavior2;
        }
        Intrinsics.checkNotNull(num);
        bottomSheetBehavior.setPeekHeight(threePWebViewActivity.qH1ZRC(num.intValue()));
        return Unit.INSTANCE;
    }

    public static final Unit zqnm7T(ThreePWebViewActivity threePWebViewActivity) {
        threePWebViewActivity.a3NdtE();
        return Unit.INSTANCE;
    }

    public final void a3NdtE() {
        if (dxmdhl6()) {
            ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
            if (activityThreepwebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding = null;
            }
            LinearLayout chromeColumn = activityThreepwebViewBinding.chromeColumn;
            Intrinsics.checkNotNullExpressionValue(chromeColumn, "chromeColumn");
            Object parent = chromeColumn.getParent();
            View view = parent instanceof View ? (View) parent : null;
            if (view == null) {
                return;
            }
            int height = view.getHeight();
            int iEszJ2B0a = this.headerScrollState.eszJ2B0a();
            if (height <= 0 || iEszJ2B0a <= 0) {
                return;
            }
            int i10 = height + iEszJ2B0a;
            ViewGroup.LayoutParams layoutParams = chromeColumn.getLayoutParams();
            if (layoutParams.height != i10) {
                layoutParams.height = i10;
                chromeColumn.setLayoutParams(layoutParams);
            }
        }
    }

    public final void aDAs2Wj() {
        ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
        ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        activityThreepwebViewBinding.backButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.home.threePWebView.GMtmhHQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThreePWebViewActivity.zHXKq7(this.njNibPNp, view);
            }
        });
        ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
        if (activityThreepwebViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding3 = null;
        }
        activityThreepwebViewBinding3.forwardButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.home.threePWebView.ZKBAd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThreePWebViewActivity.wfoNLtWI(this.njNibPNp, view);
            }
        });
        ActivityThreepwebViewBinding activityThreepwebViewBinding4 = this.binding;
        if (activityThreepwebViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding4 = null;
        }
        activityThreepwebViewBinding4.refreshButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.home.threePWebView.EY5bX
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThreePWebViewActivity.iQdQxA(this.njNibPNp, view);
            }
        });
        ActivityThreepwebViewBinding activityThreepwebViewBinding5 = this.binding;
        if (activityThreepwebViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding5 = null;
        }
        activityThreepwebViewBinding5.closeButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.home.threePWebView.Qq2TyU2J
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThreePWebViewActivity.ii763sXT(this.njNibPNp, view);
            }
        });
        ActivityThreepwebViewBinding activityThreepwebViewBinding6 = this.binding;
        if (activityThreepwebViewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding6 = null;
        }
        activityThreepwebViewBinding6.howToRedeemHeaderCl.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.home.threePWebView.AfGFIA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThreePWebViewActivity.ujRx4Hw0(this.njNibPNp, view);
            }
        });
        ActivityThreepwebViewBinding activityThreepwebViewBinding7 = this.binding;
        if (activityThreepwebViewBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityThreepwebViewBinding2 = activityThreepwebViewBinding7;
        }
        activityThreepwebViewBinding2.termsAndConditionsCl.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.home.threePWebView.RNKsLmd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThreePWebViewActivity.egPsQi(this.njNibPNp, view);
            }
        });
    }

    public final boolean aIDER() {
        if (!this.isCopyEnabled) {
            return false;
        }
        ThreePWebViewModel threePWebViewModel = this.viewModel;
        if (threePWebViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            threePWebViewModel = null;
        }
        CharSequence charSequence = (CharSequence) threePWebViewModel.getVoucherCode().getValue();
        return (charSequence == null || charSequence.length() == 0) ? false : true;
    }

    public final void aYNvW(boolean hasHowToRedeem, boolean hasTerms) {
        ActivityThreepwebViewBinding activityThreepwebViewBinding = null;
        if (!hasHowToRedeem) {
            if (hasTerms) {
                this.isRedeemShown = false;
                this.isTermConditionShown = true;
                ActivityThreepwebViewBinding activityThreepwebViewBinding2 = this.binding;
                if (activityThreepwebViewBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityThreepwebViewBinding = activityThreepwebViewBinding2;
                }
                activityThreepwebViewBinding.termsAndConditionsCloseIv.setRotation(0.0f);
                return;
            }
            return;
        }
        this.isRedeemShown = true;
        ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
        if (activityThreepwebViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityThreepwebViewBinding = activityThreepwebViewBinding3;
        }
        activityThreepwebViewBinding.howToRedeemCloseIv.setRotation(0.0f);
        if (!hasTerms) {
            this.isTermConditionShown = false;
        } else {
            this.isTermConditionShown = true;
            k1LND7E1(true);
        }
    }

    public final void bHQIPFRl() {
        if (dxmdhl6()) {
            ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
            ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
            if (activityThreepwebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding = null;
            }
            if (activityThreepwebViewBinding.sheetBody.isLaidOut()) {
                z8FYmQ();
                return;
            }
            ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
            if (activityThreepwebViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityThreepwebViewBinding2 = activityThreepwebViewBinding3;
            }
            activityThreepwebViewBinding2.sheetBody.post(new Runnable() { // from class: net.one97.paytm.home.threePWebView.Bv3FS
                @Override // java.lang.Runnable
                public final void run() {
                    ThreePWebViewActivity.ymaVJO(this.njNibPNp);
                }
            });
        }
    }

    public final void cVesuPTl() {
        if (!dxmdhl6() || this.accordionApplied) {
            return;
        }
        ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        activityThreepwebViewBinding.sheetBody.post(new Runnable() { // from class: net.one97.paytm.home.threePWebView.XR9Xco
            @Override // java.lang.Runnable
            public final void run() {
                ThreePWebViewActivity.idA9qq(this.njNibPNp);
            }
        });
    }

    public final void catQJwg(boolean isFirstTime) {
        if (this.isRedeemShown || isFirstTime) {
            this.isRedeemShown = false;
            ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
            ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
            if (activityThreepwebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding = null;
            }
            LinearLayout howToRedeemTvll = activityThreepwebViewBinding.howToRedeemTvll;
            Intrinsics.checkNotNullExpressionValue(howToRedeemTvll, "howToRedeemTvll");
            int i10 = this.expandedHeightHowToRedeem;
            ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
            if (activityThreepwebViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding3 = null;
            }
            ConstraintLayout howToRedeemHeaderCl = activityThreepwebViewBinding3.howToRedeemHeaderCl;
            Intrinsics.checkNotNullExpressionValue(howToRedeemHeaderCl, "howToRedeemHeaderCl");
            lCjgB6Qn(howToRedeemTvll, i10, jbJcSKo(howToRedeemHeaderCl));
            ActivityThreepwebViewBinding activityThreepwebViewBinding4 = this.binding;
            if (activityThreepwebViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityThreepwebViewBinding2 = activityThreepwebViewBinding4;
            }
            activityThreepwebViewBinding2.howToRedeemCloseIv.setRotation(180.0f);
        }
    }

    public final boolean dxmdhl6() {
        return net.one97.paytm.home.threePWebView.N1vNRFSd.eszJ2B0a.eszJ2B0a(isFinishing(), isDestroyed(), this.binding != null);
    }

    public final void eKMa02P(int dy, int scrollY) {
        if (scrollY <= 0 && dy <= 0) {
            o5jRF(-1);
        } else {
            if (Math.abs(dy) < this.HEADER_SNAP_DIRECTION_SLOP_PX) {
                return;
            }
            o5jRF(dy);
        }
    }

    public final void eLTtT() {
        String stringExtra = getIntent().getStringExtra("url");
        if (stringExtra == null || stringExtra.length() == 0 || !oXxpXY(stringExtra)) {
            getIntent().getStringExtra("url");
            Toast.makeText(this, getString(R.string.unable_to_open_link), 0).show();
            finish();
            return;
        }
        ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
        ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        activityThreepwebViewBinding.webView.getSettings().setJavaScriptEnabled(true);
        ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
        if (activityThreepwebViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding3 = null;
        }
        activityThreepwebViewBinding3.webView.getSettings().setDomStorageEnabled(true);
        ActivityThreepwebViewBinding activityThreepwebViewBinding4 = this.binding;
        if (activityThreepwebViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding4 = null;
        }
        activityThreepwebViewBinding4.webView.setClipToPadding(false);
        ActivityThreepwebViewBinding activityThreepwebViewBinding5 = this.binding;
        if (activityThreepwebViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding5 = null;
        }
        activityThreepwebViewBinding5.webView.addJavascriptInterface(new HeaderScrollBridge(), "PaytmHeaderScroll");
        ActivityThreepwebViewBinding activityThreepwebViewBinding6 = this.binding;
        if (activityThreepwebViewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding6 = null;
        }
        activityThreepwebViewBinding6.webView.getSettings().setUserAgentString(loUCr(this));
        int iQH1ZRC = qH1ZRC(80);
        ActivityThreepwebViewBinding activityThreepwebViewBinding7 = this.binding;
        if (activityThreepwebViewBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding7 = null;
        }
        activityThreepwebViewBinding7.webView.setPadding(0, 0, 0, iQH1ZRC);
        xUx1Ru();
        ActivityThreepwebViewBinding activityThreepwebViewBinding8 = this.binding;
        if (activityThreepwebViewBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding8 = null;
        }
        activityThreepwebViewBinding8.webView.setWebViewClient(new N1vNRFSd());
        ActivityThreepwebViewBinding activityThreepwebViewBinding9 = this.binding;
        if (activityThreepwebViewBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding9 = null;
        }
        activityThreepwebViewBinding9.webView.setWebChromeClient(new XbU7b(stringExtra));
        ActivityThreepwebViewBinding activityThreepwebViewBinding10 = this.binding;
        if (activityThreepwebViewBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding10 = null;
        }
        activityThreepwebViewBinding10.webView.loadUrl(stringExtra);
        ActivityThreepwebViewBinding activityThreepwebViewBinding11 = this.binding;
        if (activityThreepwebViewBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityThreepwebViewBinding2 = activityThreepwebViewBinding11;
        }
        activityThreepwebViewBinding2.urlPlaceholder.setText(stringExtra);
    }

    public final void ekiPo() {
        if (dxmdhl6()) {
            ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
            ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
            if (activityThreepwebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding = null;
            }
            activityThreepwebViewBinding.bottomSheetContent.setVisibility(8);
            ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
            if (activityThreepwebViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding3 = null;
            }
            activityThreepwebViewBinding3.footerShimmer.mTWLV();
            ActivityThreepwebViewBinding activityThreepwebViewBinding4 = this.binding;
            if (activityThreepwebViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding4 = null;
            }
            activityThreepwebViewBinding4.footerShimmer.setVisibility(8);
            ActivityThreepwebViewBinding activityThreepwebViewBinding5 = this.binding;
            if (activityThreepwebViewBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding5 = null;
            }
            ViewGroup.LayoutParams layoutParams = activityThreepwebViewBinding5.webView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams == null) {
                return;
            }
            marginLayoutParams.bottomMargin = 0;
            ActivityThreepwebViewBinding activityThreepwebViewBinding6 = this.binding;
            if (activityThreepwebViewBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityThreepwebViewBinding2 = activityThreepwebViewBinding6;
            }
            activityThreepwebViewBinding2.webView.setLayoutParams(marginLayoutParams);
        }
    }

    public final void hTBFqFPh() {
        if (wPmIc()) {
            BottomSheetBehavior bottomSheetBehavior = this.bottomSheetBehavior;
            BottomSheetBehavior bottomSheetBehavior2 = null;
            if (bottomSheetBehavior == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
                bottomSheetBehavior = null;
            }
            if (bottomSheetBehavior.getState() == 4) {
                BottomSheetBehavior bottomSheetBehavior3 = this.bottomSheetBehavior;
                if (bottomSheetBehavior3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
                } else {
                    bottomSheetBehavior2 = bottomSheetBehavior3;
                }
                bottomSheetBehavior2.setState(3);
                return;
            }
            BottomSheetBehavior bottomSheetBehavior4 = this.bottomSheetBehavior;
            if (bottomSheetBehavior4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
            } else {
                bottomSheetBehavior2 = bottomSheetBehavior4;
            }
            bottomSheetBehavior2.setState(4);
        }
    }

    public final void hbAvDA5() {
        if (this.isCopyEnabled) {
            ThreePWebViewModel threePWebViewModel = this.viewModel;
            ThreePWebViewModel threePWebViewModel2 = null;
            if (threePWebViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                threePWebViewModel = null;
            }
            String str = (String) threePWebViewModel.getVoucherCode().getValue();
            if (str != null) {
                ClipData clipDataNewPlainText = ClipData.newPlainText("Voucher Code", str);
                Object systemService = getSystemService("clipboard");
                ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                if (clipboardManager != null) {
                    clipboardManager.setPrimaryClip(clipDataNewPlainText);
                    Toast.makeText(this, getString(R.string.voucher_code_copied), 0).show();
                    ThreePWebViewModel threePWebViewModel3 = this.viewModel;
                    if (threePWebViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        threePWebViewModel2 = threePWebViewModel3;
                    }
                    threePWebViewModel2.hk3cm(this.COPY_BOTTOMSHEET_CODE_CLICKED, this.dealResponse, ut8kMkOs());
                }
            }
        }
    }

    public final int jbJcSKo(View header) {
        int height = header.getHeight();
        return height > 0 ? height : p497q7.LNd998w.osx7Pl0E(52);
    }

    public final void jm5yZfKh() {
        ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
        ThreePWebViewModel threePWebViewModel = null;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        activityThreepwebViewBinding.arrowButton.setRotation(0.0f);
        awwDYus();
        ThreePWebViewModel threePWebViewModel2 = this.viewModel;
        if (threePWebViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            threePWebViewModel = threePWebViewModel2;
        }
        threePWebViewModel.hk3cm(this.CLOSE_BOTTOMSHEET_CLICKED, this.dealResponse, ut8kMkOs());
    }

    public final void jpIDt(String code) {
        ActivityThreepwebViewBinding activityThreepwebViewBinding = null;
        if (code == null || code.length() == 0) {
            ActivityThreepwebViewBinding activityThreepwebViewBinding2 = this.binding;
            if (activityThreepwebViewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding2 = null;
            }
            activityThreepwebViewBinding2.couponCodell.setVisibility(8);
            ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
            if (activityThreepwebViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityThreepwebViewBinding = activityThreepwebViewBinding3;
            }
            activityThreepwebViewBinding.couponCodell.setClickable(false);
            return;
        }
        ActivityThreepwebViewBinding activityThreepwebViewBinding4 = this.binding;
        if (activityThreepwebViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding4 = null;
        }
        activityThreepwebViewBinding4.voucherCode.setText(getString(R.string.coupon_code, code));
        ActivityThreepwebViewBinding activityThreepwebViewBinding5 = this.binding;
        if (activityThreepwebViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityThreepwebViewBinding = activityThreepwebViewBinding5;
        }
        activityThreepwebViewBinding.couponCodell.setVisibility(0);
        mOqPmzTu();
    }

    public final void k1LND7E1(boolean isFirstTime) {
        if (this.isTermConditionShown || isFirstTime) {
            this.isTermConditionShown = false;
            ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
            ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
            if (activityThreepwebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding = null;
            }
            LinearLayout termsAndConditionsLL = activityThreepwebViewBinding.termsAndConditionsLL;
            Intrinsics.checkNotNullExpressionValue(termsAndConditionsLL, "termsAndConditionsLL");
            int i10 = this.expandedHeightTermCondition;
            ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
            if (activityThreepwebViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding3 = null;
            }
            ConstraintLayout termsAndConditionsCl = activityThreepwebViewBinding3.termsAndConditionsCl;
            Intrinsics.checkNotNullExpressionValue(termsAndConditionsCl, "termsAndConditionsCl");
            lCjgB6Qn(termsAndConditionsLL, i10, jbJcSKo(termsAndConditionsCl));
            ActivityThreepwebViewBinding activityThreepwebViewBinding4 = this.binding;
            if (activityThreepwebViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityThreepwebViewBinding2 = activityThreepwebViewBinding4;
            }
            activityThreepwebViewBinding2.termsAndConditionsCloseIv.setRotation(180.0f);
        }
    }

    public final void k5jtefQd(DealResponse dealResponse) {
        String code;
        this.dealResponse = dealResponse;
        DealData res = dealResponse.getRes();
        if (res != null) {
            net.one97.paytm.home.threePWebView.LNd998w lNd998w = net.one97.paytm.home.threePWebView.LNd998w.eszJ2B0a;
            if (lNd998w.eszJ2B0a(res)) {
                ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
                ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
                if (activityThreepwebViewBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityThreepwebViewBinding = null;
                }
                int i10 = 0;
                activityThreepwebViewBinding.bottomSheetContent.setVisibility(0);
                ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
                if (activityThreepwebViewBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityThreepwebViewBinding3 = null;
                }
                activityThreepwebViewBinding3.arrowButton.setVisibility(0);
                String icon = res.getIcon();
                if (icon == null || icon.length() == 0) {
                    ActivityThreepwebViewBinding activityThreepwebViewBinding4 = this.binding;
                    if (activityThreepwebViewBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding4 = null;
                    }
                    activityThreepwebViewBinding4.brandLogo.setVisibility(8);
                } else {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this), res.getIcon(), null, 2, null);
                    ActivityThreepwebViewBinding activityThreepwebViewBinding5 = this.binding;
                    if (activityThreepwebViewBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding5 = null;
                    }
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i, activityThreepwebViewBinding5.brandLogo, null, 2, null);
                    ActivityThreepwebViewBinding activityThreepwebViewBinding6 = this.binding;
                    if (activityThreepwebViewBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding6 = null;
                    }
                    activityThreepwebViewBinding6.brandLogo.setVisibility(0);
                }
                String savingText = res.getSavingText();
                if (savingText == null || savingText.length() == 0) {
                    ActivityThreepwebViewBinding activityThreepwebViewBinding7 = this.binding;
                    if (activityThreepwebViewBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding7 = null;
                    }
                    activityThreepwebViewBinding7.productName.setVisibility(8);
                } else {
                    ActivityThreepwebViewBinding activityThreepwebViewBinding8 = this.binding;
                    if (activityThreepwebViewBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding8 = null;
                    }
                    activityThreepwebViewBinding8.productName.setText(res.getSavingText());
                    ActivityThreepwebViewBinding activityThreepwebViewBinding9 = this.binding;
                    if (activityThreepwebViewBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding9 = null;
                    }
                    activityThreepwebViewBinding9.productName.setVisibility(0);
                }
                final boolean zAXYSYCVY = lNd998w.aXYSYCVY(res);
                final boolean zZDWsfFRp = lNd998w.zDWsfFRp(res);
                if (zAXYSYCVY) {
                    String how_to_redeem_heading = res.getHow_to_redeem_heading();
                    if (how_to_redeem_heading != null && how_to_redeem_heading.length() != 0) {
                        ActivityThreepwebViewBinding activityThreepwebViewBinding10 = this.binding;
                        if (activityThreepwebViewBinding10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityThreepwebViewBinding10 = null;
                        }
                        activityThreepwebViewBinding10.howToRedeemHeadingTv.setText(res.getHow_to_redeem_heading());
                    }
                    oXeC8(lNd998w.osx7Pl0E(res));
                    ActivityThreepwebViewBinding activityThreepwebViewBinding11 = this.binding;
                    if (activityThreepwebViewBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding11 = null;
                    }
                    activityThreepwebViewBinding11.howToRedeemTvll.setVisibility(0);
                    ActivityThreepwebViewBinding activityThreepwebViewBinding12 = this.binding;
                    if (activityThreepwebViewBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding12 = null;
                    }
                    activityThreepwebViewBinding12.howToRedeemStepsContainer.setVisibility(0);
                } else {
                    ActivityThreepwebViewBinding activityThreepwebViewBinding13 = this.binding;
                    if (activityThreepwebViewBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding13 = null;
                    }
                    activityThreepwebViewBinding13.howToRedeemHeadingTv.setVisibility(8);
                    ActivityThreepwebViewBinding activityThreepwebViewBinding14 = this.binding;
                    if (activityThreepwebViewBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding14 = null;
                    }
                    activityThreepwebViewBinding14.howToRedeemStepsContainer.setVisibility(8);
                    ActivityThreepwebViewBinding activityThreepwebViewBinding15 = this.binding;
                    if (activityThreepwebViewBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding15 = null;
                    }
                    activityThreepwebViewBinding15.howToRedeemTvll.setVisibility(8);
                }
                if (zZDWsfFRp) {
                    String term_condition_heading = res.getTerm_condition_heading();
                    if (term_condition_heading != null && term_condition_heading.length() != 0) {
                        ActivityThreepwebViewBinding activityThreepwebViewBinding16 = this.binding;
                        if (activityThreepwebViewBinding16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityThreepwebViewBinding16 = null;
                        }
                        activityThreepwebViewBinding16.termsAndConditionsHeadingTv.setText(res.getTerm_condition_heading());
                    }
                    ActivityThreepwebViewBinding activityThreepwebViewBinding17 = this.binding;
                    if (activityThreepwebViewBinding17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding17 = null;
                    }
                    TextView textView = activityThreepwebViewBinding17.termsAndConditionsTv;
                    String term_condition = res.getTerm_condition();
                    if (term_condition == null) {
                        term_condition = "";
                    }
                    textView.setText(Html.fromHtml(term_condition, 63));
                    ActivityThreepwebViewBinding activityThreepwebViewBinding18 = this.binding;
                    if (activityThreepwebViewBinding18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding18 = null;
                    }
                    activityThreepwebViewBinding18.termsAndConditionsLL.setVisibility(0);
                    ActivityThreepwebViewBinding activityThreepwebViewBinding19 = this.binding;
                    if (activityThreepwebViewBinding19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding19 = null;
                    }
                    activityThreepwebViewBinding19.termsAndConditionsTv.setVisibility(0);
                } else {
                    ActivityThreepwebViewBinding activityThreepwebViewBinding20 = this.binding;
                    if (activityThreepwebViewBinding20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding20 = null;
                    }
                    activityThreepwebViewBinding20.termsAndConditionsHeadingTv.setVisibility(8);
                    ActivityThreepwebViewBinding activityThreepwebViewBinding21 = this.binding;
                    if (activityThreepwebViewBinding21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding21 = null;
                    }
                    activityThreepwebViewBinding21.termsAndConditionsTv.setVisibility(8);
                    ActivityThreepwebViewBinding activityThreepwebViewBinding22 = this.binding;
                    if (activityThreepwebViewBinding22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding22 = null;
                    }
                    activityThreepwebViewBinding22.termsAndConditionsLL.setVisibility(8);
                }
                ActivityThreepwebViewBinding activityThreepwebViewBinding23 = this.binding;
                if (activityThreepwebViewBinding23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityThreepwebViewBinding23 = null;
                }
                activityThreepwebViewBinding23.sheetScrollView.setVisibility((zAXYSYCVY || zZDWsfFRp) ? 0 : 8);
                ActivityThreepwebViewBinding activityThreepwebViewBinding24 = this.binding;
                if (activityThreepwebViewBinding24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityThreepwebViewBinding24 = null;
                }
                ViewGroup.LayoutParams layoutParams = activityThreepwebViewBinding24.termsAndConditionsLL.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = zAXYSYCVY ? getResources().getDimensionPixelSize(R.dimen.dimen_16dp) : 0;
                    ActivityThreepwebViewBinding activityThreepwebViewBinding25 = this.binding;
                    if (activityThreepwebViewBinding25 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding25 = null;
                    }
                    activityThreepwebViewBinding25.termsAndConditionsLL.setLayoutParams(marginLayoutParams);
                }
                if (zAXYSYCVY || zZDWsfFRp) {
                    ActivityThreepwebViewBinding activityThreepwebViewBinding26 = this.binding;
                    if (activityThreepwebViewBinding26 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding26 = null;
                    }
                    activityThreepwebViewBinding26.howToRedeemTvll.post(new Runnable() { // from class: net.one97.paytm.home.threePWebView.VVpVRy
                        @Override // java.lang.Runnable
                        public final void run() {
                            ThreePWebViewActivity.oTNo2(this.njNibPNp, zAXYSYCVY, zZDWsfFRp);
                        }
                    });
                }
                CodeInfo codeInfo = res.getCodeInfo();
                if (codeInfo != null && (code = codeInfo.getCode()) != null && code.length() > 0) {
                    ThreePWebViewModel threePWebViewModel = this.viewModel;
                    if (threePWebViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        threePWebViewModel = null;
                    }
                    threePWebViewModel.hk3cm(this.COUPON_BOTTOMSHEET_CODE_IMP, dealResponse, ut8kMkOs());
                }
                String copyType = res.getCopyType();
                if (copyType == null || !StringsKt.equals(copyType, "4", true)) {
                    this.isCopyEnabled = true;
                    ActivityThreepwebViewBinding activityThreepwebViewBinding27 = this.binding;
                    if (activityThreepwebViewBinding27 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding27 = null;
                    }
                    activityThreepwebViewBinding27.couponCodell.setClickable(true);
                    ActivityThreepwebViewBinding activityThreepwebViewBinding28 = this.binding;
                    if (activityThreepwebViewBinding28 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding28 = null;
                    }
                    activityThreepwebViewBinding28.copyButton.setVisibility(0);
                } else {
                    this.isCopyEnabled = false;
                    ActivityThreepwebViewBinding activityThreepwebViewBinding29 = this.binding;
                    if (activityThreepwebViewBinding29 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding29 = null;
                    }
                    activityThreepwebViewBinding29.couponCodell.setClickable(false);
                    ActivityThreepwebViewBinding activityThreepwebViewBinding30 = this.binding;
                    if (activityThreepwebViewBinding30 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThreepwebViewBinding30 = null;
                    }
                    activityThreepwebViewBinding30.copyButton.setVisibility(8);
                }
                mOqPmzTu();
                ActivityThreepwebViewBinding activityThreepwebViewBinding31 = this.binding;
                if (activityThreepwebViewBinding31 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityThreepwebViewBinding31 = null;
                }
                ImageView imageView = activityThreepwebViewBinding31.arrowButton;
                if (!zAXYSYCVY && !zZDWsfFRp && !aIDER()) {
                    i10 = 8;
                }
                imageView.setVisibility(i10);
                ActivityThreepwebViewBinding activityThreepwebViewBinding32 = this.binding;
                if (activityThreepwebViewBinding32 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityThreepwebViewBinding32 = null;
                }
                activityThreepwebViewBinding32.couponCodell.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.home.threePWebView.SFMiYa
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ThreePWebViewActivity.l67YuttP(this.njNibPNp, view);
                    }
                });
                ActivityThreepwebViewBinding activityThreepwebViewBinding33 = this.binding;
                if (activityThreepwebViewBinding33 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityThreepwebViewBinding2 = activityThreepwebViewBinding33;
                }
                activityThreepwebViewBinding2.copyCodeCta.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.home.threePWebView.U080F
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ThreePWebViewActivity.dtqdTx(this.njNibPNp, view);
                    }
                });
                return;
            }
        }
        ekiPo();
    }

    public final void kizXFy() {
        VelocityTracker velocityTracker = this.headerVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.headerVelocityTracker = null;
    }

    public final void lCjgB6Qn(final View view, int startHeight, int endHeight) {
        final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(startHeight, endHeight);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.home.threePWebView.JmXmcSi
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ThreePWebViewActivity.fl0uGCpi(this.eszJ2B0a, layoutParams, view, valueAnimator);
            }
        });
        valueAnimatorOfInt.addListener(new AAnYcst());
        valueAnimatorOfInt.setDuration(this.ANIMATION_DURATION);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.start();
    }

    public final void lF33E(WebView view) {
        if (dxmdhl6() && view != null) {
            view.evaluateJavascript("\n            (function(){\n              if (window.__paytm3pScrollHooked) return;\n              window.__paytm3pScrollHooked = true;\n              var lastY = window.pageYOffset || document.documentElement.scrollTop || 0;\n              document.addEventListener('scroll', function(e) {\n                var el = e.target;\n                var y;\n                if (!el || el === document || el === document.documentElement || el === document.body) {\n                  y = window.pageYOffset || document.documentElement.scrollTop || 0;\n                } else {\n                  y = el.scrollTop || 0;\n                }\n                var dy = y - lastY;\n                lastY = y;\n                if (dy !== 0) {\n                  try { PaytmHeaderScroll.onScroll(y, dy); } catch (ex) {}\n                }\n              }, true);\n            })();\n        ", null);
        }
    }

    public final String loUCr(Context context) {
        String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        Intrinsics.checkNotNull(defaultUserAgent);
        return StringsKt.trim((CharSequence) StringsKt.replace$default(new Regex("Version/\\d+\\.\\d+").replace(StringsKt.replace$default(defaultUserAgent, "; wv", "", false, 4, (Object) null), ""), "Mobile Safari/", "Safari/", false, 4, (Object) null)).toString();
    }

    public final void mOqPmzTu() {
        ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        activityThreepwebViewBinding.copyCodeCta.setVisibility(aIDER() ? 0 : 8);
        bHQIPFRl();
    }

    public final void nZA6mbkU(Function0 block) {
        if (dxmdhl6()) {
            block.invoke();
        }
    }

    public final VelocityTracker ncaY0ovd() {
        VelocityTracker velocityTracker = this.headerVelocityTracker;
        if (velocityTracker != null) {
            return velocityTracker;
        }
        VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
        this.headerVelocityTracker = velocityTrackerObtain;
        Intrinsics.checkNotNullExpressionValue(velocityTrackerObtain, "also(...)");
        return velocityTrackerObtain;
    }

    public final String ngYtJ1cC(String url) {
        try {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) url, "S.browser_fallback_url=", 0, false, 6, (Object) null);
            if (iIndexOf$default == -1) {
                return null;
            }
            int i10 = iIndexOf$default + 23;
            int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) url, ';', i10, false, 4, (Object) null);
            if (iIndexOf$default2 == -1) {
                iIndexOf$default2 = url.length();
            }
            String strSubstring = url.substring(i10, iIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strDecode = Uri.decode(strSubstring);
            Intrinsics.checkNotNull(strDecode);
            if (StringsKt.startsWith$default(strDecode, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(strDecode, "https://", false, 2, (Object) null)) {
                return strDecode;
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return null;
    }

    public final void o5jRF(int flingDy) {
        int iDUI84 = this.headerScrollState.dUI84(flingDy);
        if (iDUI84 == this.headerScrollState.aXYSYCVY()) {
            return;
        }
        rezJjFJo();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.headerScrollState.aXYSYCVY(), iDUI84);
        valueAnimatorOfInt.setDuration(this.HEADER_SNAP_DURATION);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.home.threePWebView.ItX6BnZf
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ThreePWebViewActivity.l9JoL(this.eszJ2B0a, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
        this.headerSnapAnimator = valueAnimatorOfInt;
    }

    public final void oXeC8(String html) {
        TextView textView;
        ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        LinearLayout howToRedeemStepsContainer = activityThreepwebViewBinding.howToRedeemStepsContainer;
        Intrinsics.checkNotNullExpressionValue(howToRedeemStepsContainer, "howToRedeemStepsContainer");
        howToRedeemStepsContainer.removeAllViews();
        List listEszJ2B0a = MY3jR.eszJ2B0a.eszJ2B0a(html);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        int i10 = 0;
        for (Object obj : listEszJ2B0a) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            View viewInflate = layoutInflaterFrom.inflate(R.layout.item_three_p_how_to_redeem_step, (ViewGroup) howToRedeemStepsContainer, false);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.stepLabel);
            if (textView2 != null && (textView = (TextView) viewInflate.findViewById(R.id.stepBody)) != null) {
                textView2.setText(getString(R.string.three_p_step_label, Integer.valueOf(i11)));
                textView.setText(Html.fromHtml(str, 63));
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                howToRedeemStepsContainer.addView(viewInflate);
            }
            i10 = i11;
        }
    }

    public final boolean oXxpXY(String url) {
        return StringsKt.startsWith$default(url, "https://", false, 2, (Object) null) || StringsKt.startsWith$default(url, "http://", false, 2, (Object) null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (dxmdhl6()) {
            ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
            ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
            if (activityThreepwebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding = null;
            }
            if (activityThreepwebViewBinding.webView.canGoBack()) {
                ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
                if (activityThreepwebViewBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityThreepwebViewBinding2 = activityThreepwebViewBinding3;
                }
                activityThreepwebViewBinding2.webView.goBack();
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.binding = (ActivityThreepwebViewBinding) androidx.databinding.W7Cnq5.zPJpxWz(this, R.layout.activity_threepweb_view);
        this.viewModel = (ThreePWebViewModel) new KpPYc30(this).eszJ2B0a(ThreePWebViewModel.class);
        xdu68();
        oBgel();
        rVUZ0kT();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        rezJjFJo();
        kizXFy();
        ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
        if (activityThreepwebViewBinding != null) {
            ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
            if (activityThreepwebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding = null;
            }
            activityThreepwebViewBinding.webView.stopLoading();
            ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
            if (activityThreepwebViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding3 = null;
            }
            activityThreepwebViewBinding3.webView.removeJavascriptInterface("PaytmHeaderScroll");
            ActivityThreepwebViewBinding activityThreepwebViewBinding4 = this.binding;
            if (activityThreepwebViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding4 = null;
            }
            activityThreepwebViewBinding4.webView.setWebChromeClient(new WebChromeClient());
            ActivityThreepwebViewBinding activityThreepwebViewBinding5 = this.binding;
            if (activityThreepwebViewBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding5 = null;
            }
            activityThreepwebViewBinding5.webView.setWebViewClient(new WebViewClient());
            ActivityThreepwebViewBinding activityThreepwebViewBinding6 = this.binding;
            if (activityThreepwebViewBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityThreepwebViewBinding2 = activityThreepwebViewBinding6;
            }
            activityThreepwebViewBinding2.webView.destroy();
        }
        super.onDestroy();
    }

    public final void pWVfDNv(int offset) {
        if (dxmdhl6()) {
            ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
            if (activityThreepwebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding = null;
            }
            activityThreepwebViewBinding.chromeColumn.setTranslationY(-offset);
        }
    }

    public final void qg4zObi() {
        ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
        ThreePWebViewModel threePWebViewModel = null;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        activityThreepwebViewBinding.arrowButton.setRotation(180.0f);
        rezJjFJo();
        pWVfDNv(this.headerScrollState.zDWsfFRp());
        cVesuPTl();
        bHQIPFRl();
        ThreePWebViewModel threePWebViewModel2 = this.viewModel;
        if (threePWebViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            threePWebViewModel = threePWebViewModel2;
        }
        threePWebViewModel.hk3cm(this.OPEN_BOTTOMSHEET_CLICKED, this.dealResponse, ut8kMkOs());
    }

    public final void r3XKhbvb(boolean isFirstTime) {
        if (!this.isTermConditionShown || isFirstTime) {
            this.isTermConditionShown = true;
            ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
            ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
            if (activityThreepwebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding = null;
            }
            LinearLayout termsAndConditionsLL = activityThreepwebViewBinding.termsAndConditionsLL;
            Intrinsics.checkNotNullExpressionValue(termsAndConditionsLL, "termsAndConditionsLL");
            ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
            if (activityThreepwebViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding3 = null;
            }
            ConstraintLayout termsAndConditionsCl = activityThreepwebViewBinding3.termsAndConditionsCl;
            Intrinsics.checkNotNullExpressionValue(termsAndConditionsCl, "termsAndConditionsCl");
            lCjgB6Qn(termsAndConditionsLL, jbJcSKo(termsAndConditionsCl), this.expandedHeightTermCondition);
            ActivityThreepwebViewBinding activityThreepwebViewBinding4 = this.binding;
            if (activityThreepwebViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityThreepwebViewBinding2 = activityThreepwebViewBinding4;
            }
            activityThreepwebViewBinding2.termsAndConditionsCloseIv.setRotation(0.0f);
        }
    }

    public final void rVUZ0kT() {
        showShimmer();
        ThreePWebViewModel threePWebViewModel = this.viewModel;
        if (threePWebViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            threePWebViewModel = null;
        }
        threePWebViewModel.n40GqHTQ(getIntent().getStringExtra("id"), p497q7.VVpVRy.zDWsfFRp(this), ut8kMkOs());
        aDAs2Wj();
        eLTtT();
    }

    public final void rezJjFJo() {
        ValueAnimator valueAnimator = this.headerSnapAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.headerSnapAnimator = null;
    }

    public final void rnrPz2FW(int dy, int scrollY, boolean fromJs) {
        if (wPmIc()) {
            BottomSheetBehavior bottomSheetBehavior = this.bottomSheetBehavior;
            if (bottomSheetBehavior == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
                bottomSheetBehavior = null;
            }
            if (bottomSheetBehavior.getState() == 3) {
                return;
            }
            if (!fromJs) {
                pWVfDNv(this.headerScrollState.eLbhX59K(dy, scrollY));
                return;
            }
            this.jsOwnsScroll = true;
            if (this.isFingerDown) {
                return;
            }
            ValueAnimator valueAnimator = this.headerSnapAnimator;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                eKMa02P(dy, scrollY);
            }
        }
    }

    public final void showShimmer() {
        ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
        ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        activityThreepwebViewBinding.footerShimmer.setVisibility(0);
        ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
        if (activityThreepwebViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding3 = null;
        }
        activityThreepwebViewBinding3.footerShimmer.yxejkub();
        ActivityThreepwebViewBinding activityThreepwebViewBinding4 = this.binding;
        if (activityThreepwebViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding4 = null;
        }
        activityThreepwebViewBinding4.brandLogo.setVisibility(4);
        ActivityThreepwebViewBinding activityThreepwebViewBinding5 = this.binding;
        if (activityThreepwebViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding5 = null;
        }
        activityThreepwebViewBinding5.productName.setVisibility(4);
        ActivityThreepwebViewBinding activityThreepwebViewBinding6 = this.binding;
        if (activityThreepwebViewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding6 = null;
        }
        activityThreepwebViewBinding6.couponCodell.setVisibility(4);
        ActivityThreepwebViewBinding activityThreepwebViewBinding7 = this.binding;
        if (activityThreepwebViewBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityThreepwebViewBinding2 = activityThreepwebViewBinding7;
        }
        activityThreepwebViewBinding2.arrowButton.setVisibility(4);
    }

    public final boolean wPmIc() {
        return dxmdhl6() && this.bottomSheetBehavior != null;
    }

    public final void xUx1Ru() {
        ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
        ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        activityThreepwebViewBinding.headerBar.post(new Runnable() { // from class: net.one97.paytm.home.threePWebView.VI3TfJlk
            @Override // java.lang.Runnable
            public final void run() {
                ThreePWebViewActivity.b2Rm3GCi(this.njNibPNp);
            }
        });
        ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
        if (activityThreepwebViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding3 = null;
        }
        activityThreepwebViewBinding3.chromeColumn.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: net.one97.paytm.home.threePWebView.NUIvmoc
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                ThreePWebViewActivity.nixfT0(this.njNibPNp, view, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        });
        ActivityThreepwebViewBinding activityThreepwebViewBinding4 = this.binding;
        if (activityThreepwebViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding4 = null;
        }
        activityThreepwebViewBinding4.webView.setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.paytm.home.threePWebView.O5Z56VT6
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ThreePWebViewActivity.gPR8wSDL(this.njNibPNp, view, motionEvent);
            }
        });
        ActivityThreepwebViewBinding activityThreepwebViewBinding5 = this.binding;
        if (activityThreepwebViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityThreepwebViewBinding2 = activityThreepwebViewBinding5;
        }
        activityThreepwebViewBinding2.webView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: net.one97.paytm.home.threePWebView.AXWzg4r
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i10, int i11, int i12, int i13) {
                ThreePWebViewActivity.kNsovV(this.eszJ2B0a, view, i10, i11, i12, i13);
            }
        });
    }

    public final void xdu68() {
        ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
        BottomSheetBehavior bottomSheetBehavior = null;
        if (activityThreepwebViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding = null;
        }
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(activityThreepwebViewBinding.bottomSheetContent);
        this.bottomSheetBehavior = bottomSheetBehaviorFrom;
        if (bottomSheetBehaviorFrom == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
            bottomSheetBehaviorFrom = null;
        }
        bottomSheetBehaviorFrom.setFitToContents(true);
        BottomSheetBehavior bottomSheetBehavior2 = this.bottomSheetBehavior;
        if (bottomSheetBehavior2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
            bottomSheetBehavior2 = null;
        }
        bottomSheetBehavior2.setMaxHeight(getResources().getDimensionPixelSize(R.dimen.dimen_600dp));
        BottomSheetBehavior bottomSheetBehavior3 = this.bottomSheetBehavior;
        if (bottomSheetBehavior3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
            bottomSheetBehavior3 = null;
        }
        bottomSheetBehavior3.setPeekHeight(qH1ZRC(80));
        BottomSheetBehavior bottomSheetBehavior4 = this.bottomSheetBehavior;
        if (bottomSheetBehavior4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
            bottomSheetBehavior4 = null;
        }
        bottomSheetBehavior4.setState(4);
        ActivityThreepwebViewBinding activityThreepwebViewBinding2 = this.binding;
        if (activityThreepwebViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding2 = null;
        }
        activityThreepwebViewBinding2.arrowButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.home.threePWebView.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThreePWebViewActivity.cHqesYC(this.njNibPNp, view);
            }
        });
        ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
        if (activityThreepwebViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding3 = null;
        }
        activityThreepwebViewBinding3.footerHeader.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.home.threePWebView.Gyx10a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThreePWebViewActivity.y2LsG(this.njNibPNp, view);
            }
        });
        ActivityThreepwebViewBinding activityThreepwebViewBinding4 = this.binding;
        if (activityThreepwebViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThreepwebViewBinding4 = null;
        }
        activityThreepwebViewBinding4.overlayView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.home.threePWebView.PGzD6265
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThreePWebViewActivity.bPMWP(this.njNibPNp, view);
            }
        });
        BottomSheetBehavior bottomSheetBehavior5 = this.bottomSheetBehavior;
        if (bottomSheetBehavior5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
        } else {
            bottomSheetBehavior = bottomSheetBehavior5;
        }
        bottomSheetBehavior.addBottomSheetCallback(new LNd998w());
    }

    public final void yuVF0a(boolean isFirstTime) {
        if (!this.isRedeemShown || isFirstTime) {
            this.isRedeemShown = true;
            ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
            ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
            if (activityThreepwebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding = null;
            }
            LinearLayout howToRedeemTvll = activityThreepwebViewBinding.howToRedeemTvll;
            Intrinsics.checkNotNullExpressionValue(howToRedeemTvll, "howToRedeemTvll");
            ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
            if (activityThreepwebViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding3 = null;
            }
            ConstraintLayout howToRedeemHeaderCl = activityThreepwebViewBinding3.howToRedeemHeaderCl;
            Intrinsics.checkNotNullExpressionValue(howToRedeemHeaderCl, "howToRedeemHeaderCl");
            lCjgB6Qn(howToRedeemTvll, jbJcSKo(howToRedeemHeaderCl), this.expandedHeightHowToRedeem);
            ActivityThreepwebViewBinding activityThreepwebViewBinding4 = this.binding;
            if (activityThreepwebViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityThreepwebViewBinding2 = activityThreepwebViewBinding4;
            }
            activityThreepwebViewBinding2.howToRedeemCloseIv.setRotation(0.0f);
        }
    }

    public final void z8FYmQ() {
        int measuredHeight;
        if (dxmdhl6()) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dimen_600dp);
            ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
            ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
            if (activityThreepwebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding = null;
            }
            int measuredHeight2 = activityThreepwebViewBinding.footerHeader.getMeasuredHeight();
            ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
            if (activityThreepwebViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding3 = null;
            }
            ViewGroup.LayoutParams layoutParams = activityThreepwebViewBinding3.copyCodeCta.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            ActivityThreepwebViewBinding activityThreepwebViewBinding4 = this.binding;
            if (activityThreepwebViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding4 = null;
            }
            if (activityThreepwebViewBinding4.copyCodeCta.getVisibility() == 8) {
                measuredHeight = 0;
            } else {
                ActivityThreepwebViewBinding activityThreepwebViewBinding5 = this.binding;
                if (activityThreepwebViewBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityThreepwebViewBinding5 = null;
                }
                measuredHeight = activityThreepwebViewBinding5.copyCodeCta.getMeasuredHeight() + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0) + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
            }
            ActivityThreepwebViewBinding activityThreepwebViewBinding6 = this.binding;
            if (activityThreepwebViewBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding6 = null;
            }
            int paddingTop = activityThreepwebViewBinding6.sheetScrollView.getPaddingTop();
            ActivityThreepwebViewBinding activityThreepwebViewBinding7 = this.binding;
            if (activityThreepwebViewBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding7 = null;
            }
            int paddingBottom = paddingTop + activityThreepwebViewBinding7.sheetScrollView.getPaddingBottom();
            ActivityThreepwebViewBinding activityThreepwebViewBinding8 = this.binding;
            if (activityThreepwebViewBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding8 = null;
            }
            int measuredHeight3 = activityThreepwebViewBinding8.sheetBody.getMeasuredHeight() + paddingBottom;
            int iCoerceAtLeast = RangesKt.coerceAtLeast((dimensionPixelSize - measuredHeight2) - measuredHeight, 0);
            ActivityThreepwebViewBinding activityThreepwebViewBinding9 = this.binding;
            if (activityThreepwebViewBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding9 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = activityThreepwebViewBinding9.sheetScrollView.getLayoutParams();
            if (measuredHeight3 <= iCoerceAtLeast) {
                iCoerceAtLeast = -2;
            }
            if (layoutParams2.height != iCoerceAtLeast) {
                layoutParams2.height = iCoerceAtLeast;
                ActivityThreepwebViewBinding activityThreepwebViewBinding10 = this.binding;
                if (activityThreepwebViewBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityThreepwebViewBinding10 = null;
                }
                activityThreepwebViewBinding10.sheetScrollView.setLayoutParams(layoutParams2);
            }
            ActivityThreepwebViewBinding activityThreepwebViewBinding11 = this.binding;
            if (activityThreepwebViewBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityThreepwebViewBinding2 = activityThreepwebViewBinding11;
            }
            activityThreepwebViewBinding2.bottomSheetContent.requestLayout();
        }
    }

    public final void zLvhw() {
        if (dxmdhl6()) {
            ActivityThreepwebViewBinding activityThreepwebViewBinding = this.binding;
            ActivityThreepwebViewBinding activityThreepwebViewBinding2 = null;
            if (activityThreepwebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding = null;
            }
            ImageView imageView = activityThreepwebViewBinding.backButton;
            ActivityThreepwebViewBinding activityThreepwebViewBinding3 = this.binding;
            if (activityThreepwebViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding3 = null;
            }
            imageView.setEnabled(activityThreepwebViewBinding3.webView.canGoBack());
            ActivityThreepwebViewBinding activityThreepwebViewBinding4 = this.binding;
            if (activityThreepwebViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityThreepwebViewBinding4 = null;
            }
            if (activityThreepwebViewBinding4.webView.canGoForward()) {
                ActivityThreepwebViewBinding activityThreepwebViewBinding5 = this.binding;
                if (activityThreepwebViewBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityThreepwebViewBinding2 = activityThreepwebViewBinding5;
                }
                activityThreepwebViewBinding2.forwardButton.setVisibility(0);
                return;
            }
            ActivityThreepwebViewBinding activityThreepwebViewBinding6 = this.binding;
            if (activityThreepwebViewBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityThreepwebViewBinding2 = activityThreepwebViewBinding6;
            }
            activityThreepwebViewBinding2.forwardButton.setVisibility(8);
        }
    }

    public static final void bPMWP(ThreePWebViewActivity threePWebViewActivity, View view) {
        BottomSheetBehavior bottomSheetBehavior = threePWebViewActivity.bottomSheetBehavior;
        BottomSheetBehavior bottomSheetBehavior2 = null;
        String str = SMGb.kijElxELgceZl;
        if (bottomSheetBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            bottomSheetBehavior = null;
        }
        if (bottomSheetBehavior.getState() == 3) {
            BottomSheetBehavior bottomSheetBehavior3 = threePWebViewActivity.bottomSheetBehavior;
            if (bottomSheetBehavior3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
            } else {
                bottomSheetBehavior2 = bottomSheetBehavior3;
            }
            bottomSheetBehavior2.setState(4);
        }
    }
}
