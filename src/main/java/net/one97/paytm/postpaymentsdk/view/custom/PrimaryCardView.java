package net.one97.paytm.postpaymentsdk.view.custom;

import Tm.Ulw.WLAGPlVMjw;
import Zk.CashbackStripConfig;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RotateDrawable;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.PostPaymentMandateInfoDataModel;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.TitleDetail;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme;
import net.one97.paytm.postpaymentsdk.model.p002enum.RocketAnimationStatus;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentAnalyticsViewModel;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u000b*\u0002§\u0001\b\u0001\u0018\u0000 ¯\u00012\u00020\u0001:\u0002°\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\fJ)\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 JA\u0010&\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010\fJ\u000f\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010\fJ\u0017\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\nH\u0002¢\u0006\u0004\b2\u0010\fJ\u000f\u00103\u001a\u00020\nH\u0002¢\u0006\u0004\b3\u0010\fJ\u000f\u00104\u001a\u00020\nH\u0002¢\u0006\u0004\b4\u0010\fJ\u000f\u00105\u001a\u00020\nH\u0002¢\u0006\u0004\b5\u0010\fJ\u0017\u00106\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020\nH\u0002¢\u0006\u0004\b9\u0010\fJ\u000f\u0010:\u001a\u00020\nH\u0002¢\u0006\u0004\b:\u0010\fJ\u000f\u0010;\u001a\u00020\nH\u0002¢\u0006\u0004\b;\u0010\fJ\u000f\u0010<\u001a\u00020\nH\u0002¢\u0006\u0004\b<\u0010\fJ\u000f\u0010=\u001a\u00020\u0014H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0014H\u0002¢\u0006\u0004\b?\u0010>J\u000f\u0010@\u001a\u00020\nH\u0002¢\u0006\u0004\b@\u0010\fJ\u000f\u0010A\u001a\u00020\nH\u0002¢\u0006\u0004\bA\u0010\fJ\u000f\u0010B\u001a\u00020\nH\u0002¢\u0006\u0004\bB\u0010\fJ\u000f\u0010C\u001a\u00020\nH\u0002¢\u0006\u0004\bC\u0010\fJ\u000f\u0010D\u001a\u00020\nH\u0002¢\u0006\u0004\bD\u0010\fJ\u000f\u0010E\u001a\u00020\nH\u0002¢\u0006\u0004\bE\u0010\fJ\u000f\u0010F\u001a\u00020\nH\u0002¢\u0006\u0004\bF\u0010\fJ\u000f\u0010G\u001a\u00020\nH\u0002¢\u0006\u0004\bG\u0010\fJ\u000f\u0010H\u001a\u00020\nH\u0002¢\u0006\u0004\bH\u0010\fJ\u001f\u0010L\u001a\u00020\n2\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020*H\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\n2\u0006\u0010N\u001a\u00020.H\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\n2\u0006\u0010Q\u001a\u00020*H\u0002¢\u0006\u0004\bR\u0010-J\u000f\u0010S\u001a\u00020\nH\u0002¢\u0006\u0004\bS\u0010\fJ\u0017\u0010V\u001a\u00020\n2\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bV\u0010WJ'\u0010\\\u001a\u00020\n2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0X2\b\b\u0002\u0010[\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\\\u0010]J;\u0010b\u001a\u00020a2\u0006\u0010U\u001a\u00020T2\"\u0010`\u001a\u001e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0^j\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*`_H\u0002¢\u0006\u0004\bb\u0010cJ\u001d\u0010e\u001a\u00020\n2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020d0XH\u0002¢\u0006\u0004\be\u0010fJ\u001d\u0010g\u001a\u00020\n2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020d0XH\u0002¢\u0006\u0004\bg\u0010fJ\u000f\u0010h\u001a\u00020\u0014H\u0002¢\u0006\u0004\bh\u0010>J\u0017\u0010j\u001a\u00020\n2\b\u0010`\u001a\u0004\u0018\u00010i¢\u0006\u0004\bj\u0010kJ\r\u0010l\u001a\u00020\n¢\u0006\u0004\bl\u0010\fJ\r\u0010m\u001a\u00020\n¢\u0006\u0004\bm\u0010\fJ\r\u0010n\u001a\u00020\n¢\u0006\u0004\bn\u0010\fJ\r\u0010o\u001a\u00020\n¢\u0006\u0004\bo\u0010\fJ\r\u0010p\u001a\u00020\n¢\u0006\u0004\bp\u0010\fJ1\u0010q\u001a\u00020\n2\"\u0010`\u001a\u001e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0^j\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*`_¢\u0006\u0004\bq\u0010rJ\u0015\u0010u\u001a\u00020\n2\u0006\u0010t\u001a\u00020s¢\u0006\u0004\bu\u0010vJ\u0015\u0010y\u001a\u00020\n2\u0006\u0010x\u001a\u00020w¢\u0006\u0004\by\u0010zJ\u001f\u0010}\u001a\u00020\n2\b\u0010|\u001a\u0004\u0018\u00010{2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b}\u0010~J'\u0010\u0080\u0001\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u007f\u001a\u0004\u0018\u00010*H\u0086@¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u000f\u0010\u0082\u0001\u001a\u00020\n¢\u0006\u0005\b\u0082\u0001\u0010\fJ\u001d\u0010\u0083\u0001\u001a\u00020\n2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0X¢\u0006\u0005\b\u0083\u0001\u0010fJ\u001d\u0010\u0084\u0001\u001a\u00020\n2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0X¢\u0006\u0005\b\u0084\u0001\u0010fJ\u000f\u0010\u0085\u0001\u001a\u00020\n¢\u0006\u0005\b\u0085\u0001\u0010\fR\u001b\u0010\u0088\u0001\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001a\u0010x\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0019\u0010\u0090\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0019\u0010\u0092\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008f\u0001R\u0019\u0010\u0095\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R-\u0010\u009b\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0097\u00010\u0096\u0001j\n\u0012\u0005\u0012\u00030\u0097\u0001`\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R!\u0010¡\u0001\u001a\u00030\u009c\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001R!\u0010¦\u0001\u001a\u00030¢\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b£\u0001\u0010\u009e\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R!\u0010«\u0001\u001a\u00030§\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¨\u0001\u0010\u009e\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R\u0019\u0010®\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001¨\u0006±\u0001"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/view/custom/PrimaryCardView;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "xAepMXB", "()V", "rE2D9ww", "o2Yc6s8", "pfHToxF", "pGHyP", "hFmLjv", "Landroid/widget/TextView;", "textView", "", "flag", "oFBLnx7", "(Landroid/widget/TextView;Z)V", "tV9jQB5", "rD35B", "pwNLHN6", "r5PETn", "Lnet/one97/paytm/postpaymentsdk/model/CTA;", "cta", "position", "myMyVU", "(Landroid/widget/TextView;Lnet/one97/paytm/postpaymentsdk/model/CTA;I)V", "Landroid/widget/ImageView;", "logoImageView", "Landroid/view/View;", "dividerView", "parentView", "fIz14cTt", "(Landroid/widget/TextView;Lnet/one97/paytm/postpaymentsdk/model/CTA;ILandroid/widget/ImageView;Landroid/view/View;Landroid/view/View;)V", "u4hrVG5i", "aB0u11", "", "sparkFileText", "k85yoboL", "(Ljava/lang/String;)V", "", "serverTimeStamp", "zlPyDfl", "(Ljava/lang/Long;)J", "pjLCAo", "cNOKsX", "pIeOLUO0", "gbFHS2", "jwHWK", "(Landroid/widget/TextView;)V", "gGesuy64", "bYzRfh", "nCkWf", "dhljW", "wZvYQ", "yRhi0ouT", "()Z", "ajI4U", "akPTh9t", "oqgjooY", "kOOHmYh", "h50zL1N", "oG3PNj", "zgyCN88q", "nZaGFW", "pv6OM", "wzitIAJ8", "", "it", HawkEyeUtils.FILE_NAME, "ax4dV", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "tranxProcessTimeInMs", "sxIF4R1", "(J)V", "timeTakenString", "supclA", "hOK23P5", "LZk/AAnYcst;", "config", "setupCashbackShimmer", "(LZk/AAnYcst;)V", "", "LZk/RFQ3AA8;", "list", "index", "iQPti", "(Ljava/util/List;I)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "data", "", "baBvqf", "(LZk/AAnYcst;Ljava/util/HashMap;)Ljava/lang/CharSequence;", "Lnet/one97/paytm/postpaymentsdk/model/TitleDetail;", "bzHsCEa", "(Ljava/util/List;)V", "yiLiUsMh", "e13FQ6", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "setData", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)V", "ixFdeR", "cn2fu", "g6RGH0", "yeAakhkZ", "qCP0O", "jQ1un5PA", "(Ljava/util/HashMap;)V", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "sharedViewModel", "setEventViewModel", "(Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;)V", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "analyticsViewModel", "setAnalyticsViewModel", "(Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "ydGaB1bU", "(Landroid/graphics/drawable/Drawable;Landroid/widget/TextView;)V", "fileURL", "sgCXktTD", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rrOpSI", "asrpyB", "k1RnCK1W", "pXVfQS", "i2VlO", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "eventViewModel", "zigsCJW", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "uiDataModel", "ca3iT", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "bBHqyf", "J", "cashBackAnimationDuration", "xnFvJEz", "cashBackAnimationDelay", "cOkM2", "I", "currentIndex", "Ljava/util/ArrayList;", "Landroid/text/SpannableString;", "Lkotlin/collections/ArrayList;", "sRtu3PUY", "Ljava/util/ArrayList;", "primayLeftCtalabelsList", "LTk/IMpOqqn;", "ytgMq", "Lkotlin/Lazy;", "getBinding", "()LTk/IMpOqqn;", "binding", "Landroid/animation/ObjectAnimator;", "lw3QOa", "getTimerAnimator", "()Landroid/animation/ObjectAnimator;", "timerAnimator", "net/one97/paytm/postpaymentsdk/view/custom/PrimaryCardView$JmXmcSi", "qLTwSRg", "getTimer", "()Lnet/one97/paytm/postpaymentsdk/view/custom/PrimaryCardView$JmXmcSi;", "timer", "kEFka3", "Z", "showPollingTimer", "nhkrxQ", "MY3jR", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PrimaryCardView extends CardView {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public long cashBackAnimationDuration;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public int currentIndex;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public PostPaymentAnalyticsViewModel analyticsViewModel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public PostPaymentEventSharedViewModel eventViewModel;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public boolean showPollingTimer;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final Lazy timerAnimator;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Lazy timer;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public ArrayList primayLeftCtalabelsList;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public long cashBackAnimationDelay;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final Lazy binding;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public PostPaymentTransactionUIDataModel uiDataModel;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int gzG2nSGx = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[TransactionStatus.values().length];
            try {
                iArr[TransactionStatus.PROCESSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransactionStatus.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransactionStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TransactionStatus.DEEMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TransactionStatus.FAILURE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $fileName;
            final /* synthetic */ String $fileText;
            int label;
            final /* synthetic */ PrimaryCardView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PrimaryCardView primaryCardView, String str, String str2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = primaryCardView;
                this.$fileText = str;
                this.$fileName = str2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$0(PrimaryCardView primaryCardView, String str, Throwable th2) throws wndzh.MY3jR {
                Intrinsics.checkNotNull(th2);
                primaryCardView.ax4dV(th2, str);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$fileText, this.$fileName, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws wndzh.MY3jR {
                kotlinx.coroutines.flow.CWlPQz9u showTickAnimation;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.this$0.eventViewModel;
                if (postPaymentEventSharedViewModel == null || (showTickAnimation = postPaymentEventSharedViewModel.getShowTickAnimation()) == null || !((Boolean) showTickAnimation.getValue()).booleanValue()) {
                    this.this$0.getBinding().yTL1Gt.setVisibility(4);
                } else {
                    this.this$0.getBinding().yTL1Gt.setVisibility(0);
                }
                try {
                    this.this$0.getBinding().yTL1Gt.setAnimationFromJson(this.$fileText, null);
                    this.this$0.getBinding().yTL1Gt.setRepeatCount(-1);
                    LottieAnimationView lottieAnimationView = this.this$0.getBinding().yTL1Gt;
                    final PrimaryCardView primaryCardView = this.this$0;
                    final String str = this.$fileName;
                    lottieAnimationView.setFailureListener(new com.airbnb.lottie.YcaGN() { // from class: net.one97.paytm.postpaymentsdk.view.custom.MwFCYRl
                        @Override // com.airbnb.lottie.YcaGN
                        public final void onResult(Object obj2) throws wndzh.MY3jR {
                            PrimaryCardView.AXWzg4r.MY3jR.invokeSuspend$lambda$0(primaryCardView, str, (Throwable) obj2);
                        }
                    });
                    this.this$0.getBinding().yTL1Gt.playAnimation();
                } catch (Exception e10) {
                    this.this$0.ax4dV(e10, this.$fileName);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AXWzg4r(Continuation<? super AXWzg4r> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AXWzg4r aXWzg4r = PrimaryCardView.this.new AXWzg4r(continuation);
            aXWzg4r.L$0 = obj;
            return aXWzg4r;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
            p266il.MY3jR mY3jR = p266il.MY3jR.eszJ2B0a;
            Context context = PrimaryCardView.this.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String str = (String) mY3jR.n84TFkA9(context).getFirst();
            Context context2 = PrimaryCardView.this.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            if (mY3jR.qLLw0g(context2, str)) {
                String strUYRSwDm = mY3jR.uYRSwDm(PrimaryCardView.this.getContext(), str);
                if (!TextUtils.isEmpty(strUYRSwDm)) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new MY3jR(PrimaryCardView.this, strUYRSwDm, str, null), 2, null);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AXWzg4r) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ PrimaryCardView njNibPNp;

            public MY3jR(PrimaryCardView primaryCardView) {
                this.njNibPNp = primaryCardView;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
            }

            public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                if (z10) {
                    p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
                    LottieAnimationView successLv = this.njNibPNp.getBinding().yTL1Gt;
                    Intrinsics.checkNotNullExpressionValue(successLv, "successLv");
                    mY3jR.qLLw0g(successLv);
                }
                return Unit.INSTANCE;
            }
        }

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PrimaryCardView.this.new Bv3FS(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.CWlPQz9u showTickAnimation;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = PrimaryCardView.this.eventViewModel;
                if (postPaymentEventSharedViewModel == null || (showTickAnimation = postPaymentEventSharedViewModel.getShowTickAnimation()) == null) {
                    return Unit.INSTANCE;
                }
                MY3jR mY3jR = new MY3jR(PrimaryCardView.this);
                this.label = 1;
                if (showTickAnimation.collect(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a implements B7.RFQ3AA8 {
        public Gyx10a() {
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) throws wndzh.MY3jR {
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = PrimaryCardView.this.analyticsViewModel;
            if (postPaymentAnalyticsViewModel != null) {
                Context context = PrimaryCardView.this.getContext();
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = PrimaryCardView.this.uiDataModel;
                PostPaymentAnalyticsViewModel.vZ7b2(postPaymentAnalyticsViewModel, context, PostPaymentConstants.HAWK_PPS_SCREEN, "PrimaryCard", "setReceiverImage failed with url = " + (postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getReceiversImage() : null), null, null, null, 112, null);
            }
        }

        @Override // B7.RFQ3AA8
        public void onSuccess(Object obj, B7.LNd998w lNd998w) {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel;
            if (obj != null) {
                PrimaryCardView primaryCardView = PrimaryCardView.this;
                if (!(obj instanceof Drawable) || (postPaymentEventSharedViewModel = primaryCardView.eventViewModel) == null) {
                    return;
                }
                postPaymentEventSharedViewModel.savePayeeDrawable$PaytmPps_release((Drawable) obj);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements B7.RFQ3AA8 {
        public final /* synthetic */ List aXYSYCVY;
        public final /* synthetic */ PrimaryCardView eLbhX59K;
        public final /* synthetic */ int eszJ2B0a;

        public JQAVH(int i10, List list, PrimaryCardView primaryCardView) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = list;
            this.eLbhX59K = primaryCardView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            ((Zk.RFQ3AA8) this.aXYSYCVY.get(this.eszJ2B0a)).setDownloadedResource(drawable);
            if (this.eszJ2B0a < this.aXYSYCVY.size() - 1) {
                this.eLbhX59K.iQPti(this.aXYSYCVY, this.eszJ2B0a + 1);
            } else {
                this.eLbhX59K.k1RnCK1W(this.aXYSYCVY);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            Zk.RFQ3AA8 rfq3aa8;
            int i10 = this.eszJ2B0a;
            List list = this.aXYSYCVY;
            if (list != null && (rfq3aa8 = (Zk.RFQ3AA8) list.get(i10)) != null) {
                rfq3aa8.getImageUrl();
            }
            this.eLbhX59K.asrpyB(this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends CountDownTimer {
        public final /* synthetic */ Context aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JmXmcSi(Context context, long j10) {
            super(j10, 1000L);
            this.aXYSYCVY = context;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = PrimaryCardView.this.eventViewModel;
            if (postPaymentEventSharedViewModel != null) {
                postPaymentEventSharedViewModel.updatePollingTimerStatus(Zk.Bv3FS.RFQ3AA8.eszJ2B0a);
            }
            PrimaryCardView.this.getBinding().v89owQ.setVisibility(8);
            PrimaryCardView.this.getTimerAnimator().cancel();
            PrimaryCardView.this.getBinding().dUMDR3.setIndeterminate(true);
            PrimaryCardView.this.getBinding().dUMDR3.setBackground(null);
            PrimaryCardView.this.showPollingTimer = false;
            PrimaryCardView.this.getBinding().dUMDR3.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.aXYSYCVY, Sk.LNd998w.circle_shape_white_pps));
            PrimaryCardView.this.getBinding().dUMDR3.setForegroundStrokeColor(PrimaryCardView.this.getResources().getColor(Sk.AAnYcst.pps_status_processing_border, null));
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            CircularProgressBarView processPb = PrimaryCardView.this.getBinding().dUMDR3;
            Intrinsics.checkNotNullExpressionValue(processPb, "processPb");
            mY3jR.eszJ2B0a(processPb);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            PrimaryCardView.this.getBinding().v89owQ.setText(String.valueOf(j10 / 1000));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Animator.AnimatorListener {
        public final /* synthetic */ ObjectAnimator aXYSYCVY;

        public LNd998w(ObjectAnimator objectAnimator) {
            this.aXYSYCVY = objectAnimator;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.getDateFromMiliSeconds(Long.valueOf(System.currentTimeMillis()), "yyyy-MM-dd HH:mm:ss:SSS");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            HashMap<String, String> cashBackdata$PaytmPps_release;
            HashMap<String, String> cashBackdata$PaytmPps_release2;
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            o5z56vt6.getDateFromMiliSeconds(Long.valueOf(System.currentTimeMillis()), "yyyy-MM-dd HH:mm:ss:SSS");
            String[] strArr = {"PRO_TIER", "PROMAX_TIER", pJAFbdR.UpjeEDuj};
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = PrimaryCardView.this.eventViewModel;
            Unit unit = null;
            if (ArraysKt.contains(strArr, (postPaymentEventSharedViewModel == null || (cashBackdata$PaytmPps_release2 = postPaymentEventSharedViewModel.getCashBackdata$PaytmPps_release()) == null) ? null : cashBackdata$PaytmPps_release2.get("tiered"))) {
                PrimaryCardView.this.hOK23P5();
            }
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = PrimaryCardView.this.eventViewModel;
            if (postPaymentEventSharedViewModel2 != null && (cashBackdata$PaytmPps_release = postPaymentEventSharedViewModel2.getCashBackdata$PaytmPps_release()) != null) {
                if (PrimaryCardView.this.e13FQ6()) {
                    String str = cashBackdata$PaytmPps_release.get("tiered");
                    if (str != null) {
                        CashbackStripConfig cashbackStripConfigAjI4U = o5z56vt6.ajI4U(str);
                        if (cashbackStripConfigAjI4U != null) {
                            PrimaryCardView.this.getBinding().gCEutX.setText(PrimaryCardView.this.baBvqf(cashbackStripConfigAjI4U, cashBackdata$PaytmPps_release));
                            PrimaryCardView.this.setupCashbackShimmer(cashbackStripConfigAjI4U);
                            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = PrimaryCardView.this.analyticsViewModel;
                            if (postPaymentAnalyticsViewModel != null) {
                                Context context = PrimaryCardView.this.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                postPaymentAnalyticsViewModel.vtWRdB6(context, PrimaryCardView.this.uiDataModel);
                            }
                            PrimaryCardView.this.getBinding().xINpNt2d.setVisibility(0);
                        }
                        unit = Unit.INSTANCE;
                    }
                } else {
                    PrimaryCardView.this.getBinding().xINpNt2d.setVisibility(4);
                    p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
                    View stubView = PrimaryCardView.this.getBinding().w8CBmK;
                    Intrinsics.checkNotNullExpressionValue(stubView, "stubView");
                    mY3jR.qLLw0g(stubView);
                    LinearLayout relBottom = PrimaryCardView.this.getBinding().zYD7SXW6.vo5p9AUA;
                    Intrinsics.checkNotNullExpressionValue(relBottom, "relBottom");
                    mY3jR.qLLw0g(relBottom);
                    unit = Unit.INSTANCE;
                }
                if (unit != null) {
                    return;
                }
            }
            PrimaryCardView.this.getBinding().xINpNt2d.setVisibility(4);
            p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
            View stubView2 = PrimaryCardView.this.getBinding().w8CBmK;
            Intrinsics.checkNotNullExpressionValue(stubView2, "stubView");
            mY3jR2.qLLw0g(stubView2);
            LinearLayout relBottom2 = PrimaryCardView.this.getBinding().zYD7SXW6.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(relBottom2, "relBottom");
            mY3jR2.qLLw0g(relBottom2);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ PrimaryCardView njNibPNp;

            public MY3jR(PrimaryCardView primaryCardView) {
                this.njNibPNp = primaryCardView;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
            }

            public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                if (z10) {
                    this.njNibPNp.nZaGFW();
                }
                return Unit.INSTANCE;
            }
        }

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PrimaryCardView.this.new Lx1jI(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.CWlPQz9u successLvAnimationStatus;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = PrimaryCardView.this.eventViewModel;
                if (postPaymentEventSharedViewModel == null || (successLvAnimationStatus = postPaymentEventSharedViewModel.getSuccessLvAnimationStatus()) == null) {
                    return Unit.INSTANCE;
                }
                MY3jR mY3jR = new MY3jR(PrimaryCardView.this);
                this.label = 1;
                if (successLvAnimationStatus.collect(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.custom.PrimaryCardView$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eszJ2B0a(PostPaymentTransactionUIDataModel data) {
            Intrinsics.checkNotNullParameter(data, "data");
            String receiversName = data.getReceiversName();
            PostPaymentMandateInfoDataModel mandateInfo = data.getMandateInfo();
            String header = mandateInfo != null ? mandateInfo.getHeader() : null;
            if (Wk.MY3jR.eszJ2B0a.aB0u11()) {
                PostPaymentMandateInfoDataModel mandateInfo2 = data.getMandateInfo();
                String mandateType = mandateInfo2 != null ? mandateInfo2.getMandateType() : null;
                if (mandateType != null && !StringsKt.isBlank(mandateType) && !net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.qTUhfZ(data) && !StringsKt.isBlank(receiversName)) {
                    return receiversName;
                }
            }
            return (header == null || StringsKt.isBlank(header)) ? receiversName : header;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc implements B7.RFQ3AA8 {
        public NUIvmoc() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            PrimaryCardView primaryCardView = PrimaryCardView.this;
            PostPaymentShimmerTextView receiverInstrumentDescTv = primaryCardView.getBinding().utI2b6;
            Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv, "receiverInstrumentDescTv");
            primaryCardView.ydGaB1bU(drawable, receiverInstrumentDescTv);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) throws wndzh.MY3jR {
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = PrimaryCardView.this.analyticsViewModel;
            if (postPaymentAnalyticsViewModel != null) {
                Context context = PrimaryCardView.this.getContext();
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = PrimaryCardView.this.uiDataModel;
                PostPaymentAnalyticsViewModel.vZ7b2(postPaymentAnalyticsViewModel, context, PostPaymentConstants.HAWK_PPS_SCREEN, "PrimaryCard", "setReceiverInstrumentIcon failed with url = " + (postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getReceiversImage() : null), null, null, null, 112, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 implements Animator.AnimatorListener {
        public final /* synthetic */ LottieAnimationView eszJ2B0a;

        public O5Z56VT6(LottieAnimationView lottieAnimationView) {
            this.eszJ2B0a = lottieAnimationView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.eszJ2B0a.removeAllAnimatorListeners();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        int label;

        public SFMiYa(Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PrimaryCardView.this.new SFMiYa(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PrimaryCardView primaryCardView = PrimaryCardView.this;
                Context context = primaryCardView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String strRtsRj = p266il.MY3jR.eszJ2B0a.rtsRj();
                this.label = 1;
                obj = primaryCardView.sgCXktTD(context, strRtsRj, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue() && (postPaymentAnalyticsViewModel = PrimaryCardView.this.analyticsViewModel) != null) {
                Context context2 = PrimaryCardView.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                postPaymentAnalyticsViewModel.ywA25jds(context2, PrimaryCardView.this.uiDataModel);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $fileURL;
        int label;
        final /* synthetic */ PrimaryCardView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(String str, Context context, PrimaryCardView primaryCardView, Continuation<? super U080F> continuation) {
            super(2, continuation);
            this.$fileURL = str;
            this.$context = context;
            this.this$0 = primaryCardView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(PrimaryCardView primaryCardView, Context context, Exception exc) throws wndzh.MY3jR {
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = primaryCardView.analyticsViewModel;
            if (postPaymentAnalyticsViewModel != null) {
                postPaymentAnalyticsViewModel.j7Fl83(context, primaryCardView.uiDataModel, "playSound(context) :: exceptioin occur message :: " + exc.getMessage());
            }
            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Primary Card View:: playSound(path) :: exception occur message :: " + exc.getMessage(), null, null, null, 48, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new U080F(this.$fileURL, this.$context, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws wndzh.MY3jR {
            boolean z10;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$fileURL;
            if (str == null) {
                str = "https://pwebassets.paytm.com/ocl-upi/upi/files/payment_success.wav";
            }
            p266il.MY3jR mY3jR = p266il.MY3jR.eszJ2B0a;
            Context applicationContext = this.$context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            if (mY3jR.qLLw0g(applicationContext, str)) {
                net.one97.paytm.postpaymentsdk.util.W7Cnq5 w7Cnq5 = net.one97.paytm.postpaymentsdk.util.W7Cnq5.eszJ2B0a;
                Context applicationContext2 = this.$context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                Context applicationContext3 = this.$context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                String strUTIfLNK0 = mY3jR.uTIfLNK0(applicationContext3, str);
                final PrimaryCardView primaryCardView = this.this$0;
                final Context context = this.$context;
                w7Cnq5.eLbhX59K(applicationContext2, strUTIfLNK0, new Function1() { // from class: net.one97.paytm.postpaymentsdk.view.custom.XDcqeica
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PrimaryCardView.U080F.invokeSuspend$lambda$0(primaryCardView, context, (Exception) obj2);
                    }
                });
                z10 = true;
            } else {
                PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.this$0.analyticsViewModel;
                if (postPaymentAnalyticsViewModel != null) {
                    postPaymentAnalyticsViewModel.xtQACAHT(this.$context, this.this$0.uiDataModel, "Sound file not exist");
                }
                net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, this.$context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Primary Card View:: playSound(context, fileUrl) :: file not exist", null, null, null, 48, null);
                z10 = false;
            }
            return Boxing.boxBoolean(z10);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((U080F) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ PrimaryCardView njNibPNp;

            public MY3jR(PrimaryCardView primaryCardView) {
                this.njNibPNp = primaryCardView;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
            }

            public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                PrimaryCardView primaryCardView = this.njNibPNp;
                TextView orderIdTv = primaryCardView.getBinding().vzUOf;
                Intrinsics.checkNotNullExpressionValue(orderIdTv, "orderIdTv");
                primaryCardView.oFBLnx7(orderIdTv, z10);
                PrimaryCardView primaryCardView2 = this.njNibPNp;
                TextView timestampTv = primaryCardView2.getBinding().pJRO5;
                Intrinsics.checkNotNullExpressionValue(timestampTv, "timestampTv");
                primaryCardView2.oFBLnx7(timestampTv, z10);
                TextView inrOnIntlCurrency = this.njNibPNp.getBinding().qLTwSRg;
                Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency, "inrOnIntlCurrency");
                if (inrOnIntlCurrency.getVisibility() == 0) {
                    PrimaryCardView primaryCardView3 = this.njNibPNp;
                    TextView inrOnIntlCurrency2 = primaryCardView3.getBinding().qLTwSRg;
                    Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency2, "inrOnIntlCurrency");
                    primaryCardView3.oFBLnx7(inrOnIntlCurrency2, z10);
                }
                return Unit.INSTANCE;
            }
        }

        public VI3TfJlk(Continuation<? super VI3TfJlk> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PrimaryCardView.this.new VI3TfJlk(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.Qq2TyU2J bottomSheetStatus;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = PrimaryCardView.this.eventViewModel;
                if (postPaymentEventSharedViewModel == null || (bottomSheetStatus = postPaymentEventSharedViewModel.getBottomSheetStatus()) == null) {
                    return Unit.INSTANCE;
                }
                MY3jR mY3jR = new MY3jR(PrimaryCardView.this);
                this.label = 1;
                if (bottomSheetStatus.collect(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VI3TfJlk) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ String $fileName;
        final /* synthetic */ Context $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(Context context, String str, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$it = context;
            this.$fileName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new VVpVRy(this.$it, this.$fileName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p266il.MY3jR mY3jR = p266il.MY3jR.eszJ2B0a;
            Context context = this.$it;
            Intrinsics.checkNotNull(context);
            mY3jR.zPJpxWz(context, this.$fileName);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Runnable {
        public final /* synthetic */ List vo5p9AUA;

        public W7Cnq5(List list) {
            this.vo5p9AUA = list;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PrimaryCardView.this.yiLiUsMh(this.vo5p9AUA);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrimaryCardView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void aB0u11() {
        Long lValueOf;
        String timeStamp;
        long txnStartTime;
        kotlinx.coroutines.flow.CWlPQz9u showTickAnimation;
        p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
        TextView tvProcessingHeader = getBinding().t6vEnjR;
        Intrinsics.checkNotNullExpressionValue(tvProcessingHeader, "tvProcessingHeader");
        mY3jR.eszJ2B0a(tvProcessingHeader);
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if (postPaymentEventSharedViewModel != null) {
            postPaymentEventSharedViewModel.setLottieViewLocation$PaytmPps_release(getBinding().yTL1Gt);
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = this.eventViewModel;
        if (postPaymentEventSharedViewModel2 == null || (showTickAnimation = postPaymentEventSharedViewModel2.getShowTickAnimation()) == null || !((Boolean) showTickAnimation.getValue()).booleanValue()) {
            getBinding().yTL1Gt.setVisibility(4);
        } else {
            getBinding().yTL1Gt.setVisibility(0);
        }
        CircularProgressBarView processPb = getBinding().dUMDR3;
        Intrinsics.checkNotNullExpressionValue(processPb, "processPb");
        mY3jR.eszJ2B0a(processPb);
        TextView timerTv = getBinding().v89owQ;
        Intrinsics.checkNotNullExpressionValue(timerTv, "timerTv");
        mY3jR.eszJ2B0a(timerTv);
        ImageView statusIv = getBinding().xKNXp;
        Intrinsics.checkNotNullExpressionValue(statusIv, "statusIv");
        mY3jR.eszJ2B0a(statusIv);
        ImageView pollingStatusIv = getBinding().jjhZYMmG;
        Intrinsics.checkNotNullExpressionValue(pollingStatusIv, "pollingStatusIv");
        mY3jR.eszJ2B0a(pollingStatusIv);
        TextView paymentStatusTv = getBinding().iAc5tE;
        Intrinsics.checkNotNullExpressionValue(paymentStatusTv, "paymentStatusTv");
        mY3jR.eszJ2B0a(paymentStatusTv);
        pjLCAo();
        pGHyP();
        oG3PNj();
        dhljW();
        nZaGFW();
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel3 = this.eventViewModel;
        if (postPaymentEventSharedViewModel3 == null) {
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
            if (postPaymentTransactionUIDataModel == null || (timeStamp = postPaymentTransactionUIDataModel.getTimeStamp()) == null) {
                lValueOf = null;
            } else {
                txnStartTime = Long.parseLong(timeStamp);
            }
            long jZlPyDfl = zlPyDfl(lValueOf);
            long j10 = jZlPyDfl / ((long) 1000);
            getBinding().egwiL.setVisibility(4);
            getBinding().xINpNt2d.setVisibility(4);
            LinearLayout relBottom = getBinding().zYD7SXW6.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(relBottom, "relBottom");
            mY3jR.qLLw0g(relBottom);
            Wk.MY3jR mY3jR2 = Wk.MY3jR.eszJ2B0a;
            mY3jR2.sVizei();
            mY3jR2.rrOpSI();
            mY3jR2.egsKh();
            mY3jR2.fk0tr();
            mY3jR2.z3luKc();
            mY3jR2.hOK23P5();
            mY3jR2.ceTXybVl();
            mY3jR2.m7KrVcu();
            sxIF4R1(jZlPyDfl);
            rE2D9ww();
        }
        txnStartTime = postPaymentEventSharedViewModel3.getTxnStartTime();
        lValueOf = Long.valueOf(txnStartTime);
        long jZlPyDfl2 = zlPyDfl(lValueOf);
        long j11 = jZlPyDfl2 / ((long) 1000);
        getBinding().egwiL.setVisibility(4);
        getBinding().xINpNt2d.setVisibility(4);
        LinearLayout relBottom2 = getBinding().zYD7SXW6.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(relBottom2, "relBottom");
        mY3jR.qLLw0g(relBottom2);
        Wk.MY3jR mY3jR3 = Wk.MY3jR.eszJ2B0a;
        mY3jR3.sVizei();
        mY3jR3.rrOpSI();
        mY3jR3.egsKh();
        mY3jR3.fk0tr();
        mY3jR3.z3luKc();
        mY3jR3.hOK23P5();
        mY3jR3.ceTXybVl();
        mY3jR3.m7KrVcu();
        sxIF4R1(jZlPyDfl2);
        rE2D9ww();
    }

    public static final void aNB31q(Drawable drawable, TextView textView, PrimaryCardView primaryCardView) {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel;
        if (drawable != null) {
            int lineCount = textView.getLineCount();
            if (lineCount == 0) {
                lineCount = 1;
            }
            int height = (textView.getHeight() / lineCount) - 5;
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            CharSequence text = textView.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            SpannableString spannableStringNuVNgEgU = o5z56vt6.nuVNgEgU(text, drawable, height);
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = primaryCardView.eventViewModel;
            if (postPaymentEventSharedViewModel2 != null) {
                postPaymentEventSharedViewModel2.saveBankInstrumentDesSpannable$PaytmPps_release(spannableStringNuVNgEgU);
            }
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel3 = primaryCardView.eventViewModel;
            String bankInstrumentDesString = postPaymentEventSharedViewModel3 != null ? postPaymentEventSharedViewModel3.getBankInstrumentDesString() : null;
            if ((bankInstrumentDesString == null || StringsKt.isBlank(bankInstrumentDesString)) && (postPaymentEventSharedViewModel = primaryCardView.eventViewModel) != null) {
                postPaymentEventSharedViewModel.saveBankInstrumentDesString$PaytmPps_release(StringsKt.trim((CharSequence) textView.getText().toString()).toString());
            }
            textView.setText(spannableStringNuVNgEgU);
        }
    }

    public static final void bJd1xA(PrimaryCardView primaryCardView, View view) {
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = primaryCardView.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = primaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            postPaymentAnalyticsViewModel.roOlr(context, primaryCardView.uiDataModel);
        }
        p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
        ConstraintLayout clTxnCountDetails = primaryCardView.getBinding().pz7TsV;
        Intrinsics.checkNotNullExpressionValue(clTxnCountDetails, "clTxnCountDetails");
        mY3jR.eszJ2B0a(clTxnCountDetails);
    }

    public static final void cSo0B(PrimaryCardView primaryCardView, View view) {
        HashMap<String, String> extraInfo;
        HashMap<String, String> extraInfo2;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = primaryCardView.uiDataModel;
        if (postPaymentTransactionUIDataModel == null || (extraInfo = postPaymentTransactionUIDataModel.getExtraInfo()) == null || !extraInfo.containsKey("token_overlay_hint")) {
            return;
        }
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = primaryCardView.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = primaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            postPaymentAnalyticsViewModel.yFlnvGrD(context, primaryCardView.uiDataModel);
        }
        AppCompatTextView appCompatTextView = primaryCardView.getBinding().j22Ow9vN;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = primaryCardView.uiDataModel;
        appCompatTextView.setText((postPaymentTransactionUIDataModel2 == null || (extraInfo2 = postPaymentTransactionUIDataModel2.getExtraInfo()) == null) ? null : extraInfo2.get("token_overlay_hint"));
        p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
        ConstraintLayout clTxnCountDetails = primaryCardView.getBinding().pz7TsV;
        Intrinsics.checkNotNullExpressionValue(clTxnCountDetails, "clTxnCountDetails");
        mY3jR.qLLw0g(clTxnCountDetails);
    }

    public static final JmXmcSi e0iijGfH(PrimaryCardView primaryCardView, Context context) {
        return primaryCardView.new JmXmcSi(context, ((long) Wk.MY3jR.eszJ2B0a.jdF33N()) * 1000);
    }

    public static final void elpzZmY(PrimaryCardView primaryCardView, View view) {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = primaryCardView.eventViewModel;
        if (postPaymentEventSharedViewModel == null || !postPaymentEventSharedViewModel.isValidateCTAClickTwoSecond$PaytmPps_release()) {
            return;
        }
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = primaryCardView.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = primaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            postPaymentAnalyticsViewModel.pYrsb(context, primaryCardView.uiDataModel);
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = primaryCardView.eventViewModel;
        if (postPaymentEventSharedViewModel2 != null) {
            postPaymentEventSharedViewModel2.showBottomSheet$PaytmPps_release(true);
        }
    }

    public static final ObjectAnimator fDw2PHn(PrimaryCardView primaryCardView) {
        int iJdF33N = Wk.MY3jR.eszJ2B0a.jdF33N();
        return ObjectAnimator.ofFloat(primaryCardView.getBinding().dUMDR3, "progress", 0.0f, iJdF33N).setDuration(((long) iJdF33N) * 1000);
    }

    private final void gGesuy64(TextView textView) {
        Drawable drawable = textView.getCompoundDrawables()[2];
        RotateDrawable rotateDrawable = drawable instanceof RotateDrawable ? (RotateDrawable) drawable : null;
        if (rotateDrawable != null) {
            rotateDrawable.setFromDegrees(180.0f);
            rotateDrawable.setToDegrees(0.0f);
            ObjectAnimator.ofInt(rotateDrawable, "level", 0, ModuleDescriptor.MODULE_VERSION).start();
        }
    }

    private final void gbFHS2() {
        String timeStamp;
        p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
        TextView tvProcessingHeader = getBinding().t6vEnjR;
        Intrinsics.checkNotNullExpressionValue(tvProcessingHeader, "tvProcessingHeader");
        mY3jR.eszJ2B0a(tvProcessingHeader);
        ImageView statusIv = getBinding().xKNXp;
        Intrinsics.checkNotNullExpressionValue(statusIv, "statusIv");
        mY3jR.qLLw0g(statusIv);
        ImageView pollingStatusIv = getBinding().jjhZYMmG;
        Intrinsics.checkNotNullExpressionValue(pollingStatusIv, "pollingStatusIv");
        mY3jR.eszJ2B0a(pollingStatusIv);
        CircularProgressBarView processPb = getBinding().dUMDR3;
        Intrinsics.checkNotNullExpressionValue(processPb, "processPb");
        mY3jR.eszJ2B0a(processPb);
        TextView timerTv = getBinding().v89owQ;
        Intrinsics.checkNotNullExpressionValue(timerTv, "timerTv");
        mY3jR.eszJ2B0a(timerTv);
        LottieAnimationView successLv = getBinding().yTL1Gt;
        Intrinsics.checkNotNullExpressionValue(successLv, "successLv");
        mY3jR.eszJ2B0a(successLv);
        LinearLayout relBottom = getBinding().zYD7SXW6.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(relBottom, "relBottom");
        mY3jR.eszJ2B0a(relBottom);
        dhljW();
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        String string = (postPaymentTransactionUIDataModel == null || (timeStamp = postPaymentTransactionUIDataModel.getTimeStamp()) == null) ? null : StringsKt.trim((CharSequence) timeStamp).toString();
        if (string == null || string.length() == 0) {
            TextView timestampTv = getBinding().pJRO5;
            Intrinsics.checkNotNullExpressionValue(timestampTv, "timestampTv");
            mY3jR.eszJ2B0a(timestampTv);
        } else {
            TextView timestampTv2 = getBinding().pJRO5;
            Intrinsics.checkNotNullExpressionValue(timestampTv2, "timestampTv");
            mY3jR.qLLw0g(timestampTv2);
        }
        rE2D9ww();
    }

    private final JmXmcSi getTimer() {
        return (JmXmcSi) this.timer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ObjectAnimator getTimerAnimator() {
        return (ObjectAnimator) this.timerAnimator.getValue();
    }

    private final void h50zL1N() {
        SpannableString bankInstrumentDesSpannable;
        String bankInstrumentDesString;
        String receiverInstrumentDesc;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        String string = null;
        String string2 = (postPaymentTransactionUIDataModel == null || (receiverInstrumentDesc = postPaymentTransactionUIDataModel.getReceiverInstrumentDesc()) == null) ? null : StringsKt.trim((CharSequence) receiverInstrumentDesc).toString();
        if (string2 == null || string2.length() == 0) {
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            PostPaymentShimmerTextView receiverInstrumentDescTv = getBinding().utI2b6;
            Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv, "receiverInstrumentDescTv");
            mY3jR.eszJ2B0a(receiverInstrumentDescTv);
            return;
        }
        p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
        PostPaymentShimmerTextView receiverInstrumentDescTv2 = getBinding().utI2b6;
        Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv2, "receiverInstrumentDescTv");
        mY3jR2.qLLw0g(receiverInstrumentDescTv2);
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if ((postPaymentEventSharedViewModel != null ? postPaymentEventSharedViewModel.getBankInstrumentDesSpannable() : null) != null) {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = this.eventViewModel;
            if (Intrinsics.areEqual((postPaymentEventSharedViewModel2 == null || (bankInstrumentDesString = postPaymentEventSharedViewModel2.getBankInstrumentDesString()) == null) ? null : StringsKt.trim((CharSequence) bankInstrumentDesString).toString(), string2)) {
                PostPaymentShimmerTextView postPaymentShimmerTextView = getBinding().utI2b6;
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel3 = this.eventViewModel;
                postPaymentShimmerTextView.setText(postPaymentEventSharedViewModel3 != null ? postPaymentEventSharedViewModel3.getBankInstrumentDesSpannable() : null);
                PostPaymentShimmerTextView postPaymentShimmerTextView2 = getBinding().utI2b6;
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel4 = this.eventViewModel;
                if (postPaymentEventSharedViewModel4 != null && (bankInstrumentDesSpannable = postPaymentEventSharedViewModel4.getBankInstrumentDesSpannable()) != null) {
                    string = bankInstrumentDesSpannable.toString();
                }
                postPaymentShimmerTextView2.setContentDescription(string);
                return;
            }
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel5 = this.eventViewModel;
        if (postPaymentEventSharedViewModel5 != null) {
            postPaymentEventSharedViewModel5.saveBankInstrumentDesString$PaytmPps_release(string2 == null ? "" : string2);
        }
        p297jl.N1vNRFSd n1vNRFSd = p297jl.N1vNRFSd.eszJ2B0a;
        PostPaymentShimmerTextView receiverInstrumentDescTv3 = getBinding().utI2b6;
        Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv3, "receiverInstrumentDescTv");
        n1vNRFSd.oZ7qYn(receiverInstrumentDescTv3, string2, p297jl.W7Cnq5.PRIMARY_CARD);
        pwNLHN6();
    }

    private final void hFmLjv() {
        getBinding().pLwVUFgf.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.MF0hzK
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrimaryCardView.elpzZmY(this.njNibPNp, view);
            }
        });
        TextView inrOnIntlCurrency = getBinding().qLTwSRg;
        Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency, "inrOnIntlCurrency");
        if (inrOnIntlCurrency.getVisibility() == 0) {
            getBinding().qLTwSRg.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.BfwhFBL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PrimaryCardView.rxiMtKDl(this.njNibPNp, view);
                }
            });
        }
    }

    public static final Tk.IMpOqqn htsFy(Context context, PrimaryCardView primaryCardView) {
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        return Tk.IMpOqqn.eLbhX59K((LayoutInflater) systemService, primaryCardView, true);
    }

    public static final void jNLC3lHE(PrimaryCardView primaryCardView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        primaryCardView.getBinding().iKLSkMU1.setTranslationY(primaryCardView.getBinding().iKLSkMU1.getHeight() * ((Float) animatedValue).floatValue());
    }

    private final void jwHWK(TextView textView) {
        Drawable drawable = textView.getCompoundDrawables()[2];
        RotateDrawable rotateDrawable = drawable instanceof RotateDrawable ? (RotateDrawable) drawable : null;
        if (rotateDrawable != null) {
            rotateDrawable.setFromDegrees(0.0f);
            rotateDrawable.setToDegrees(180.0f);
            ObjectAnimator.ofInt(rotateDrawable, "level", 0, ModuleDescriptor.MODULE_VERSION).start();
        }
    }

    public static final void m7KrVcu(PrimaryCardView primaryCardView, CTA cta, int i10, View view) throws wndzh.MY3jR {
        String strYdGaB1bU = null;
        try {
            if (primaryCardView.getBinding().bBHqyf.getMeasuredHeight() > primaryCardView.getContext().getResources().getDimension(Sk.RFQ3AA8.dimen_36dp)) {
                strYdGaB1bU = p205gl.Gyx10a.eszJ2B0a.ydGaB1bU();
            }
        } catch (Exception e10) {
            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, primaryCardView.getContext(), PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_ADD_LITE_MONEY, "Primary Card View:: addLiteMoneyCTA() ctaFlow measuredHeight :: exception : " + e10.getMessage(), null, null, null, 48, null);
        }
        String str = strYdGaB1bU;
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = primaryCardView.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = primaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            postPaymentAnalyticsViewModel.eeGvX4e(cta, context, primaryCardView.uiDataModel, i10, str);
        }
        if (StringsKt.equals(cta.getDeeplink(), "SHARE_RECEIPT", true)) {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = primaryCardView.eventViewModel;
            if (postPaymentEventSharedViewModel != null) {
                postPaymentEventSharedViewModel.sharedCtaClicked$PaytmPps_release(cta);
                return;
            }
            return;
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = primaryCardView.eventViewModel;
        if (postPaymentEventSharedViewModel2 != null) {
            postPaymentEventSharedViewModel2.ctaClicked$PaytmPps_release(cta);
        }
    }

    private final void myMyVU(TextView textView, final CTA cta, final int position) {
        kotlinx.coroutines.flow.CWlPQz9u isPredefinedTxnIdFlow;
        if (cta != null) {
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            String deeplink = cta.getDeeplink();
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
            boolean z10 = false;
            if (postPaymentEventSharedViewModel != null && (isPredefinedTxnIdFlow = postPaymentEventSharedViewModel.getIsPredefinedTxnIdFlow()) != null && ((Boolean) isPredefinedTxnIdFlow.getValue()).booleanValue()) {
                z10 = true;
            }
            if (!o5z56vt6.ueK9oLv(deeplink, z10)) {
                p236hl.MY3jR.eszJ2B0a.eszJ2B0a(textView);
                return;
            }
            p236hl.MY3jR.eszJ2B0a.qLLw0g(textView);
            textView.setText(cta.getLabel());
            textView.setCompoundDrawables(null, null, null, null);
            textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.OkJT6HP
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PrimaryCardView.sgXstV(this.njNibPNp, cta, position, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nZaGFW() {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if (postPaymentEventSharedViewModel != null) {
            postPaymentEventSharedViewModel.getHasSuccessActionPlayed();
        }
        synchronized (this) {
            try {
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
                if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) == TransactionStatus.SUCCESS) {
                    wzitIAJ8();
                    PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = this.eventViewModel;
                    if (postPaymentEventSharedViewModel2 != null && !postPaymentEventSharedViewModel2.getHasSuccessActionPlayed()) {
                        p266il.MY3jR mY3jR = p266il.MY3jR.eszJ2B0a;
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        if (mY3jR.eszJ2B0a(context)) {
                            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel3 = this.eventViewModel;
                            if (postPaymentEventSharedViewModel3 != null) {
                                postPaymentEventSharedViewModel3.updateSuccessActionPlayed$PaytmPps_release(true);
                            }
                            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel4 = this.eventViewModel;
                            if (postPaymentEventSharedViewModel4 != null) {
                                postPaymentEventSharedViewModel4.updateSuccessAnimationStatus$PaytmPps_release(false);
                            }
                            pv6OM();
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void o2Yc6s8() {
        Tk.IMpOqqn binding = getBinding();
        binding.mmRtg.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.RVm1H
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrimaryCardView.cSo0B(this.njNibPNp, view);
            }
        });
        binding.lxTJQA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.BUkEd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrimaryCardView.bJd1xA(this.njNibPNp, view);
            }
        });
        binding.xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.Vq0zTrP6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrimaryCardView.oZuW0(this.njNibPNp, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void oFBLnx7(TextView textView, boolean flag) {
        if (flag) {
            jwHWK(textView);
        } else {
            gGesuy64(textView);
        }
    }

    public static final void oZuW0(PrimaryCardView primaryCardView, View view) {
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = primaryCardView.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = primaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            postPaymentAnalyticsViewModel.lLajV96G(context, primaryCardView.uiDataModel);
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = primaryCardView.eventViewModel;
        if (postPaymentEventSharedViewModel != null) {
            postPaymentEventSharedViewModel.cashBackDeepLinkRedirection$PaytmPps_release(Wk.MY3jR.eszJ2B0a.qLLw0g());
        }
    }

    private final void pfHToxF() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.aXYSYCVY(), null, null, new VI3TfJlk(null), 3, null);
    }

    private final void pv6OM() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.aXYSYCVY(), null, null, new SFMiYa(null), 3, null);
    }

    private final void pwNLHN6() {
        String receiverInstrumentLogoUrl;
        Integer receiverInstrumentLogoRes;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null) {
            String receiverInstrumentDesc = postPaymentTransactionUIDataModel.getReceiverInstrumentDesc();
            String string = receiverInstrumentDesc != null ? StringsKt.trim((CharSequence) receiverInstrumentDesc).toString() : null;
            if (string == null || string.length() == 0) {
                return;
            }
            if (postPaymentTransactionUIDataModel.getReceiverInstrumentLogoRes() != null && ((receiverInstrumentLogoRes = postPaymentTransactionUIDataModel.getReceiverInstrumentLogoRes()) == null || receiverInstrumentLogoRes.intValue() != 0)) {
                Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), postPaymentTransactionUIDataModel.getReceiverInstrumentLogoRes().intValue());
                PostPaymentShimmerTextView receiverInstrumentDescTv = getBinding().utI2b6;
                Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv, "receiverInstrumentDescTv");
                ydGaB1bU(drawableOsx7Pl0E, receiverInstrumentDescTv);
                return;
            }
            String receiverInstrumentLogoUrl2 = postPaymentTransactionUIDataModel.getReceiverInstrumentLogoUrl();
            String string2 = receiverInstrumentLogoUrl2 != null ? StringsKt.trim((CharSequence) receiverInstrumentLogoUrl2).toString() : null;
            if (string2 == null || string2.length() == 0 || (receiverInstrumentLogoUrl = postPaymentTransactionUIDataModel.getReceiverInstrumentLogoUrl()) == null) {
                return;
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), receiverInstrumentLogoUrl, null, 2, null).gbFHS2(null, new NUIvmoc());
        }
    }

    private final void r5PETn() {
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null) {
            String amountInForeignCurrency = postPaymentTransactionUIDataModel.getAmountInForeignCurrency();
            String string = amountInForeignCurrency != null ? StringsKt.trim((CharSequence) amountInForeignCurrency).toString() : null;
            if (string == null || string.length() == 0) {
                getBinding().vo5p9AUA.setText(getContext().getString(Sk.GU39Hcg.rupees_with_amount, StringsKt.trim((CharSequence) postPaymentTransactionUIDataModel.getAmountInInr()).toString()));
                p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
                TextView inrOnIntlCurrency = getBinding().qLTwSRg;
                Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency, "inrOnIntlCurrency");
                mY3jR.eszJ2B0a(inrOnIntlCurrency);
            } else {
                PostPaymentShimmerTextView postPaymentShimmerTextView = getBinding().vo5p9AUA;
                String currency = postPaymentTransactionUIDataModel.getCurrency();
                String amountInForeignCurrency2 = postPaymentTransactionUIDataModel.getAmountInForeignCurrency();
                postPaymentShimmerTextView.setText(currency + (amountInForeignCurrency2 != null ? StringsKt.trim((CharSequence) amountInForeignCurrency2).toString() : null));
                getBinding().qLTwSRg.setText(getContext().getString(Sk.GU39Hcg.inr_rupees_with_amount, StringsKt.trim((CharSequence) postPaymentTransactionUIDataModel.getAmountInInr()).toString()));
                p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
                TextView inrOnIntlCurrency2 = getBinding().qLTwSRg;
                Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency2, "inrOnIntlCurrency");
                mY3jR2.qLLw0g(inrOnIntlCurrency2);
            }
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            String string2 = getBinding().vo5p9AUA.getText().toString();
            Context context = getBinding().vo5p9AUA.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = this.uiDataModel;
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6.yiLiUsMh(o5z56vt6, string2, context, postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.getCurrency() : null, getBinding().vo5p9AUA, false, 16, null);
        }
    }

    public static /* synthetic */ void rCZ0V(PrimaryCardView primaryCardView, List list, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        primaryCardView.iQPti(list, i10);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void rD35B() {
        HashMap<String, String> extraInfo;
        HashMap<String, String> extraInfo2;
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        String str = null;
        str = null;
        if ((postPaymentEventSharedViewModel != null ? postPaymentEventSharedViewModel.getPayeeDrawable() : null) != null) {
            ImageView imageView = getBinding().qIFPdAS;
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = this.eventViewModel;
            imageView.setImageDrawable(postPaymentEventSharedViewModel2 != null ? postPaymentEventSharedViewModel2.getPayeeDrawable() : null);
            return;
        }
        net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
        ImageView receiverIv = getBinding().qIFPdAS;
        Intrinsics.checkNotNullExpressionValue(receiverIv, "receiverIv");
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        String receiversImage = postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getReceiversImage() : null;
        TextView nameInitialsTv = getBinding().tEbMphw;
        Intrinsics.checkNotNullExpressionValue(nameInitialsTv, "nameInitialsTv");
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = this.uiDataModel;
        String receiversName = postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.getReceiversName() : null;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel3 = this.uiDataModel;
        String str2 = (postPaymentTransactionUIDataModel3 == null || (extraInfo2 = postPaymentTransactionUIDataModel3.getExtraInfo()) == null) ? null : extraInfo2.get("profile_bg_color");
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel4 = this.uiDataModel;
        if (postPaymentTransactionUIDataModel4 != null && (extraInfo = postPaymentTransactionUIDataModel4.getExtraInfo()) != null) {
            str = extraInfo.get(PostPaymentConstants.KEY_PROFILE_TEXT_COLOR);
        }
        o5z56vt6.hk3cm(receiverIv, receiversImage, nameInitialsTv, receiversName, str2, str, new Gyx10a());
    }

    public static final void rxiMtKDl(PrimaryCardView primaryCardView, View view) {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = primaryCardView.eventViewModel;
        if (postPaymentEventSharedViewModel == null || !postPaymentEventSharedViewModel.isValidateCTAClickTwoSecond$PaytmPps_release()) {
            return;
        }
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = primaryCardView.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = primaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            postPaymentAnalyticsViewModel.pYrsb(context, primaryCardView.uiDataModel);
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = primaryCardView.eventViewModel;
        if (postPaymentEventSharedViewModel2 != null) {
            postPaymentEventSharedViewModel2.showBottomSheet$PaytmPps_release(true);
        }
    }

    public static final void sVizei(PrimaryCardView primaryCardView, ArrayList arrayList) {
        primaryCardView.yiLiUsMh(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupCashbackShimmer(CashbackStripConfig config) {
        if (!config.getEnableShimmer()) {
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            ShimmerFrameLayout clShimmer = getBinding().fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(clShimmer, "clShimmer");
            mY3jR.aXYSYCVY(clShimmer);
            return;
        }
        getBinding().fdmP9GD.aXYSYCVY(((com.facebook.shimmer.MY3jR.RFQ3AA8) ((com.facebook.shimmer.MY3jR.RFQ3AA8) ((com.facebook.shimmer.MY3jR.RFQ3AA8) ((com.facebook.shimmer.MY3jR.RFQ3AA8) ((com.facebook.shimmer.MY3jR.RFQ3AA8) new com.facebook.shimmer.MY3jR.RFQ3AA8().eImdmIyv(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), Sk.AAnYcst.dark_translucent_grey)).zPJpxWz(config.getShimmerSpeed())).ivfTYNl(true)).osx7Pl0E(0.0f)).rtsRj(0)).q1ORKN((int) net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.fIz14cTt(80.0f))).eszJ2B0a());
        p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
        ShimmerFrameLayout clShimmer2 = getBinding().fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(clShimmer2, "clShimmer");
        mY3jR2.q1ORKN(clShimmer2);
    }

    public static final void sgXstV(PrimaryCardView primaryCardView, CTA cta, int i10, View view) {
        CTA cta2;
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = primaryCardView.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = primaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            cta2 = cta;
            postPaymentAnalyticsViewModel.eeGvX4e(cta2, context, primaryCardView.uiDataModel, i10, null);
        } else {
            cta2 = cta;
        }
        if (StringsKt.equals(cta2.getDeeplink(), "SHARE_RECEIPT", true)) {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = primaryCardView.eventViewModel;
            if (postPaymentEventSharedViewModel != null) {
                postPaymentEventSharedViewModel.sharedCtaClicked$PaytmPps_release(cta2);
                return;
            }
            return;
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = primaryCardView.eventViewModel;
        if (postPaymentEventSharedViewModel2 != null) {
            postPaymentEventSharedViewModel2.ctaClicked$PaytmPps_release(cta2);
        }
    }

    private final void tV9jQB5() {
        ArrayList<CTA> ctaList;
        Object obj;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null && (ctaList = postPaymentTransactionUIDataModel.getCtaList()) != null) {
            if (ctaList.isEmpty()) {
                Tk.IMpOqqn binding = getBinding();
                p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
                ConstraintLayout llLeftCta = getBinding().jac3rpKK;
                Intrinsics.checkNotNullExpressionValue(llLeftCta, "llLeftCta");
                mY3jR.eszJ2B0a(llLeftCta);
                TextView primaryCenterCtaBtn = binding.kTQyJgB;
                Intrinsics.checkNotNullExpressionValue(primaryCenterCtaBtn, "primaryCenterCtaBtn");
                mY3jR.eszJ2B0a(primaryCenterCtaBtn);
                TextView primaryRightCtaBtn = binding.pl7gz;
                Intrinsics.checkNotNullExpressionValue(primaryRightCtaBtn, "primaryRightCtaBtn");
                mY3jR.eszJ2B0a(primaryRightCtaBtn);
                obj = binding;
            } else {
                int i10 = 0;
                for (Object obj2 : ctaList) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    CTA cta = (CTA) obj2;
                    if (i10 == 0) {
                        TextView primaryLeftCtaBtn = getBinding().iKLSkMU1;
                        Intrinsics.checkNotNullExpressionValue(primaryLeftCtaBtn, "primaryLeftCtaBtn");
                        ImageView imgLeftCta = getBinding().ytgMq;
                        Intrinsics.checkNotNullExpressionValue(imgLeftCta, "imgLeftCta");
                        View imgLeftDivider = getBinding().lw3QOa;
                        Intrinsics.checkNotNullExpressionValue(imgLeftDivider, "imgLeftDivider");
                        ConstraintLayout llLeftCta2 = getBinding().jac3rpKK;
                        Intrinsics.checkNotNullExpressionValue(llLeftCta2, "llLeftCta");
                        fIz14cTt(primaryLeftCtaBtn, cta, i10, imgLeftCta, imgLeftDivider, llLeftCta2);
                    } else if (i10 == 1) {
                        TextView primaryCenterCtaBtn2 = getBinding().kTQyJgB;
                        Intrinsics.checkNotNullExpressionValue(primaryCenterCtaBtn2, "primaryCenterCtaBtn");
                        myMyVU(primaryCenterCtaBtn2, cta, i10);
                    } else if (i10 == 2) {
                        TextView primaryRightCtaBtn2 = getBinding().pl7gz;
                        Intrinsics.checkNotNullExpressionValue(primaryRightCtaBtn2, "primaryRightCtaBtn");
                        myMyVU(primaryRightCtaBtn2, cta, i10);
                    }
                    i10 = i11;
                }
                obj = Unit.INSTANCE;
            }
            if (obj != null) {
                return;
            }
        }
        Tk.IMpOqqn binding2 = getBinding();
        p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
        ConstraintLayout llLeftCta3 = getBinding().jac3rpKK;
        Intrinsics.checkNotNullExpressionValue(llLeftCta3, "llLeftCta");
        mY3jR2.eszJ2B0a(llLeftCta3);
        TextView primaryCenterCtaBtn3 = binding2.kTQyJgB;
        Intrinsics.checkNotNullExpressionValue(primaryCenterCtaBtn3, "primaryCenterCtaBtn");
        mY3jR2.eszJ2B0a(primaryCenterCtaBtn3);
        TextView primaryRightCtaBtn3 = binding2.pl7gz;
        Intrinsics.checkNotNullExpressionValue(primaryRightCtaBtn3, "primaryRightCtaBtn");
        mY3jR2.eszJ2B0a(primaryRightCtaBtn3);
    }

    private final void xAepMXB() {
        Integer paymentCounter;
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null) {
            p297jl.XbU7b.eszJ2B0a.rjljd6i(postPaymentTransactionUIDataModel);
            PostPaymentShimmerTextView receiverNameTv = getBinding().rVVCuD;
            Intrinsics.checkNotNullExpressionValue(receiverNameTv, "receiverNameTv");
            p236hl.AAnYcst.osx7Pl0E(receiverNameTv, INSTANCE.eszJ2B0a(postPaymentTransactionUIDataModel));
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            TextView paymentStatusTv = getBinding().iAc5tE;
            Intrinsics.checkNotNullExpressionValue(paymentStatusTv, "paymentStatusTv");
            mY3jR.rjljd6i(paymentStatusTv, postPaymentTransactionUIDataModel.getTxnHeader());
            HashMap<String, String> extraInfo = postPaymentTransactionUIDataModel.getExtraInfo();
            String str = extraInfo != null ? extraInfo.get("convenience_fee_hint") : null;
            TextView txnConvienceFeeTV = getBinding().e6J7pX;
            Intrinsics.checkNotNullExpressionValue(txnConvienceFeeTV, "txnConvienceFeeTV");
            mY3jR.zPJpxWz(txnConvienceFeeTV, str);
            if (str != null && !StringsKt.isBlank(str) && (postPaymentAnalyticsViewModel = this.analyticsViewModel) != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                postPaymentAnalyticsViewModel.dQccS3(context, this.uiDataModel);
            }
            postPaymentTransactionUIDataModel.getTimeStamp();
            TextView textView = getBinding().pJRO5;
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            textView.setText(o5z56vt6.getDateFromMiliSeconds(Long.valueOf(o5z56vt6.lLajV96G(postPaymentTransactionUIDataModel.getTimeStamp())), "dd MMM, hh:mm a"));
            getBinding().vzUOf.setText(postPaymentTransactionUIDataModel.getOrderId());
            getBinding().dNE3s.setText(postPaymentTransactionUIDataModel.getCommentMessage());
            TextView txnPrimaryMsg = getBinding().fUgw8K;
            Intrinsics.checkNotNullExpressionValue(txnPrimaryMsg, "txnPrimaryMsg");
            mY3jR.zPJpxWz(txnPrimaryMsg, postPaymentTransactionUIDataModel.getTxnMessage());
            postPaymentTransactionUIDataModel.getTimeStamp();
            CircularProgressBarView circularProgressBarView = getBinding().dUMDR3;
            Wk.MY3jR mY3jR2 = Wk.MY3jR.eszJ2B0a;
            circularProgressBarView.setMaximum(mY3jR2.jdF33N());
            if (postPaymentTransactionUIDataModel.getPaymentCounter() == null || ((paymentCounter = postPaymentTransactionUIDataModel.getPaymentCounter()) != null && paymentCounter.intValue() == 0)) {
                TextView paymentCounterTv = getBinding().mmRtg;
                Intrinsics.checkNotNullExpressionValue(paymentCounterTv, "paymentCounterTv");
                mY3jR.eszJ2B0a(paymentCounterTv);
            } else {
                getBinding().mmRtg.setText(postPaymentTransactionUIDataModel.getPaymentCounter().toString());
                TextView paymentCounterTv2 = getBinding().mmRtg;
                Intrinsics.checkNotNullExpressionValue(paymentCounterTv2, "paymentCounterTv");
                mY3jR.qLLw0g(paymentCounterTv2);
            }
            o2Yc6s8();
            rD35B();
            h50zL1N();
            r5PETn();
            pGHyP();
            pjLCAo();
            ConstraintLayout constraintLayout = (ConstraintLayout) findViewWithTag("FETCHED_BALANCE_VIEW");
            if (constraintLayout != null) {
                getBinding().xDFeab8G.removeView(constraintLayout);
            }
            View stubView = getBinding().w8CBmK;
            Intrinsics.checkNotNullExpressionValue(stubView, "stubView");
            mY3jR.qLLw0g(stubView);
            Objects.toString(postPaymentTransactionUIDataModel.getTxnStatus());
            ConstraintLayout constraintLayout2 = getBinding().xDFeab8G;
            p205gl.O5Z56VT6 o5z56vt7 = p205gl.O5Z56VT6.eszJ2B0a;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            constraintLayout2.setBackgroundColor(o5z56vt7.f4bPf(context2, postPaymentTransactionUIDataModel.getTxnStatus()));
            int i10 = AAnYcst.eszJ2B0a[postPaymentTransactionUIDataModel.getTxnStatus().ordinal()];
            if (i10 == 1) {
                u4hrVG5i();
            } else if (i10 == 2) {
                aB0u11();
            } else if (i10 == 3 || i10 == 4) {
                cNOKsX();
            } else {
                if (i10 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                pIeOLUO0();
            }
            kOOHmYh();
            tV9jQB5();
            wZvYQ();
            mY3jR2.sVizei();
            mY3jR2.rrOpSI();
            mY3jR2.egsKh();
            mY3jR2.fk0tr();
            mY3jR2.z3luKc();
            mY3jR2.hOK23P5();
        }
    }

    private final void zgyCN88q() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.aXYSYCVY(), null, null, new Lx1jI(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.aXYSYCVY(), null, null, new Bv3FS(null), 3, null);
    }

    public final boolean ajI4U() {
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null && postPaymentTransactionUIDataModel.getTxnStatus() == TransactionStatus.SUCCESS) {
            String amountInForeignCurrency = postPaymentTransactionUIDataModel.getAmountInForeignCurrency();
            String string = amountInForeignCurrency != null ? StringsKt.trim((CharSequence) amountInForeignCurrency).toString() : null;
            if (string != null && string.length() != 0) {
                return true;
            }
        }
        return false;
    }

    public final void akPTh9t() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        int iKOOHmYh = p205gl.O5Z56VT6.eszJ2B0a.kOOHmYh(context);
        for (TextView textView : CollectionsKt.listOf((Object[]) new TextView[]{getBinding().kTQyJgB, getBinding().pl7gz})) {
            Intrinsics.checkNotNull(textView);
            if (textView.getVisibility() == 0) {
                textView.setBackground(p205gl.O5Z56VT6.eszJ2B0a.sgXstV(context));
                textView.setTextColor(iKOOHmYh);
                textView.setCompoundDrawables(null, null, null, null);
            }
        }
        ConstraintLayout llLeftCta = getBinding().jac3rpKK;
        Intrinsics.checkNotNullExpressionValue(llLeftCta, "llLeftCta");
        if (llLeftCta.getVisibility() == 0) {
            getBinding().jac3rpKK.setBackground(p205gl.O5Z56VT6.eszJ2B0a.sgXstV(context));
            getBinding().iKLSkMU1.setBackground(null);
            getBinding().iKLSkMU1.setTextColor(iKOOHmYh);
        }
    }

    public final void asrpyB(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Zk.RFQ3AA8 rfq3aa8 = (Zk.RFQ3AA8) it2.next();
            if (!(rfq3aa8.getView() instanceof ImageView) || rfq3aa8.isBackgroundImage()) {
                rfq3aa8.getView().setBackground(rfq3aa8.getFallbackDrawable());
            } else {
                ((ImageView) rfq3aa8.getView()).setImageDrawable(rfq3aa8.getFallbackDrawable());
            }
        }
        rrOpSI();
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            postPaymentAnalyticsViewModel.lRish(context, this.uiDataModel);
        }
    }

    public final void ax4dV(Throwable it2, String fileName) throws wndzh.MY3jR {
        it2.getMessage();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new VVpVRy(getContext(), fileName, null), 3, null);
        net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, getContext(), PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Primary Card View:: startSuccessAnim() :: exception : " + it2.getMessage(), null, null, null, 48, null);
    }

    public final void bYzRfh() {
        if (getBinding().yTL1Gt.isAnimating()) {
            getBinding().yTL1Gt.pauseAnimation();
        }
    }

    public final CharSequence baBvqf(CashbackStripConfig config, HashMap data) {
        if (!config.getOverrideCashbackSDKText()) {
            String str = (String) data.get("message");
            return str == null ? "" : str;
        }
        String str2 = (String) data.get("totalLoyaltyPoint");
        Integer numValueOf = str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : null;
        String string = (numValueOf != null && numValueOf.intValue() == 1) ? getContext().getString(Sk.GU39Hcg.pps_cashback_point_message_1) : getContext().getString(Sk.GU39Hcg.pps_cashback_point_message_more, numValueOf);
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final void bzHsCEa(List list) {
        String animation;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(2.0f, 0.0f);
        TitleDetail titleDetail = (TitleDetail) CollectionsKt.getOrNull(list, this.currentIndex);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        if (titleDetail != null && (animation = titleDetail.getAnimation()) != null) {
            valueAnimatorOfFloat.setDuration(Long.parseLong(animation) / ((long) 2));
        }
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.TL9Sj
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PrimaryCardView.jNLC3lHE(this.eszJ2B0a, valueAnimator);
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        valueAnimatorOfFloat.addListener(new XbU7b(titleDetail, this, list));
        valueAnimatorOfFloat.start();
    }

    public final void cNOKsX() {
        gbFHS2();
        getBinding().xKNXp.setImageResource(Sk.LNd998w.ic_status_pending_pps);
        oG3PNj();
        p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
        ConstraintLayout layoutComment = getBinding().unpHX;
        Intrinsics.checkNotNullExpressionValue(layoutComment, "layoutComment");
        mY3jR.eszJ2B0a(layoutComment);
    }

    public final void cn2fu() {
        if (!this.showPollingTimer) {
            g6RGH0();
            return;
        }
        this.showPollingTimer = false;
        getTimerAnimator().cancel();
        getBinding().dUMDR3.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Sk.LNd998w.circle_shape_white_pps));
        CircularProgressBarView circularProgressBarView = getBinding().dUMDR3;
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        Context context = getBinding().dUMDR3.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        circularProgressBarView.setForegroundStrokeColor(xbU7b.eszJ2B0a(context, Kc.AAnYcst.iconNoticeStrong, fc6oya3h.RFQ3AA8.eLbhX59K(getBinding().dUMDR3.getContext(), Sk.AAnYcst.pps_status_processing_border)));
        getTimer().cancel();
        getBinding().dUMDR3.setIndeterminate(true);
        getBinding().dUMDR3.setBackground(null);
        p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
        CircularProgressBarView processPb = getBinding().dUMDR3;
        Intrinsics.checkNotNullExpressionValue(processPb, "processPb");
        mY3jR.eszJ2B0a(processPb);
        TextView timerTv = getBinding().v89owQ;
        Intrinsics.checkNotNullExpressionValue(timerTv, "timerTv");
        mY3jR.eszJ2B0a(timerTv);
    }

    public final void dhljW() {
        wZvYQ();
        getBinding().rVVCuD.zPJpxWz();
        getBinding().utI2b6.zPJpxWz();
        getBinding().vo5p9AUA.zPJpxWz();
    }

    public final boolean e13FQ6() {
        HashMap<String, String> cashBackdata$PaytmPps_release;
        String str;
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if (postPaymentEventSharedViewModel == null || (cashBackdata$PaytmPps_release = postPaymentEventSharedViewModel.getCashBackdata$PaytmPps_release()) == null || (str = cashBackdata$PaytmPps_release.get("tiered")) == null) {
            return false;
        }
        return StringsKt.equals(str, "PRO_TIER", true) || StringsKt.equals(str, "PROMAX_TIER", true) || (Wk.MY3jR.eszJ2B0a.k1RnCK1W() && StringsKt.equals(str, "CLASSIC_TIER", true));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    public final void fIz14cTt(TextView textView, final CTA cta, final int position, ImageView logoImageView, View dividerView, View parentView) {
        boolean z10;
        final ArrayList titleDetails;
        String duration;
        kotlinx.coroutines.flow.CWlPQz9u isPredefinedTxnIdFlow;
        if (cta != null) {
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            String deeplink = cta.getDeeplink();
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
            if (postPaymentEventSharedViewModel != null && (isPredefinedTxnIdFlow = postPaymentEventSharedViewModel.getIsPredefinedTxnIdFlow()) != null) {
                z10 = ((Boolean) isPredefinedTxnIdFlow.getValue()).booleanValue();
            }
            if (!o5z56vt6.ueK9oLv(deeplink, z10)) {
                p236hl.MY3jR.eszJ2B0a.eszJ2B0a(parentView);
                return;
            }
            if (ArraysKt.contains(new PostPaymentCTATheme[]{PostPaymentCTATheme.PRIMARY_RED, PostPaymentCTATheme.PRIMARY_YELLOW}, cta.getTheme())) {
                p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
                mY3jR.eszJ2B0a(logoImageView);
                mY3jR.eszJ2B0a(dividerView);
                textView.setGravity(17);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                ArrayList<TitleDetail> titleDetails2 = cta.getTitleDetails();
                SpannableString spannableString = null;
                Object next = null;
                if (titleDetails2 != null) {
                    for (TitleDetail titleDetail : titleDetails2) {
                        String amount = titleDetail != null ? titleDetail.getAmount() : null;
                        if (amount == null || StringsKt.isBlank(amount)) {
                            spannableStringBuilder.append((CharSequence) (titleDetail != null ? titleDetail.getTitle() : null));
                        } else {
                            spannableStringBuilder.append((CharSequence) ((titleDetail != null ? titleDetail.getTitle() : null) + ": "));
                            Wk.MY3jR mY3jR2 = Wk.MY3jR.eszJ2B0a;
                            mY3jR2.oyaOvpOs(cta.getTheme());
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(mY3jR2.oyaOvpOs(cta.getTheme())), spannableStringBuilder.length(), spannableStringBuilder.length(), 18);
                            spannableStringBuilder.append((CharSequence) titleDetail.getAmount());
                        }
                        this.primayLeftCtalabelsList.add(new SpannableString(spannableStringBuilder));
                        spannableStringBuilder.clearSpans();
                        spannableStringBuilder.clear();
                    }
                }
                ArrayList arrayList = this.primayLeftCtalabelsList;
                textView.setText(arrayList != null ? (SpannableString) CollectionsKt.firstOrNull((List) arrayList) : null);
                ArrayList arrayList2 = this.primayLeftCtalabelsList;
                if (arrayList2 != null) {
                    Iterator it2 = arrayList2.iterator();
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (it2.hasNext()) {
                            int length = ((SpannableString) next).length();
                            do {
                                Object next2 = it2.next();
                                int length2 = ((SpannableString) next2).length();
                                if (length < length2) {
                                    next = next2;
                                    length = length2;
                                }
                            } while (it2.hasNext());
                        }
                    }
                    spannableString = (SpannableString) next;
                }
                if (spannableString != null) {
                    textView.setMinWidth((int) textView.getPaint().measureText(spannableString.toString()));
                }
                ArrayList titleDetails3 = cta.getTitleDetails();
                if (titleDetails3 != null && !titleDetails3.isEmpty() && (titleDetails = cta.getTitleDetails()) != null) {
                    TextView textView2 = getBinding().iKLSkMU1;
                    Runnable runnable = new Runnable() { // from class: net.one97.paytm.postpaymentsdk.view.custom.OQ2mkx
                        @Override // java.lang.Runnable
                        public final void run() {
                            PrimaryCardView.sVizei(this.njNibPNp, titleDetails);
                        }
                    };
                    TitleDetail titleDetail2 = (TitleDetail) CollectionsKt.firstOrNull((List) titleDetails);
                    textView2.postDelayed(runnable, (titleDetail2 == null || (duration = titleDetail2.getDuration()) == null) ? 0L : Long.parseLong(duration));
                }
            } else {
                p236hl.MY3jR mY3jR3 = p236hl.MY3jR.eszJ2B0a;
                mY3jR3.eszJ2B0a(logoImageView);
                mY3jR3.eszJ2B0a(dividerView);
                textView.setMinimumWidth(0);
                textView.setMinWidth(0);
                textView.setGravity(17);
                textView.setText(cta.getLabel());
            }
            p236hl.MY3jR mY3jR4 = p236hl.MY3jR.eszJ2B0a;
            mY3jR4.qLLw0g(parentView);
            mY3jR4.qLLw0g(textView);
            parentView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.N5eB4Pb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws wndzh.MY3jR {
                    PrimaryCardView.m7KrVcu(this.njNibPNp, cta, position, view);
                }
            });
        }
    }

    public final void g6RGH0() {
        getTimer().cancel();
    }

    public final Tk.IMpOqqn getBinding() {
        return (Tk.IMpOqqn) this.binding.getValue();
    }

    public final void hOK23P5() {
        Wk.MY3jR mY3jR = Wk.MY3jR.eszJ2B0a;
        if (mY3jR.sgXstV()) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getBinding().cYUiV, "translationY", net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.fIz14cTt(-5.0f));
            objectAnimatorOfFloat.setDuration(mY3jR.aNB31q());
            objectAnimatorOfFloat.setStartDelay(mY3jR.ydGaB1bU());
            objectAnimatorOfFloat.start();
        }
    }

    public final void iQPti(List list, int index) {
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), ((Zk.RFQ3AA8) list.get(index)).getImageUrl(), null, 2, null).gbFHS2(null, new JQAVH(index, list, this));
    }

    public final void ixFdeR() {
        ArrayList<TxnMeta> txnMeta;
        TxnMeta txnMeta2;
        TxnReferenceInfo txnReferenceInfo;
        if (this.showPollingTimer) {
            return;
        }
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            postPaymentAnalyticsViewModel.zqwV0(context, this.uiDataModel);
        }
        this.showPollingTimer = true;
        p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
        TextView txnPrimaryMsg = getBinding().fUgw8K;
        Intrinsics.checkNotNullExpressionValue(txnPrimaryMsg, "txnPrimaryMsg");
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        mY3jR.zPJpxWz(txnPrimaryMsg, (postPaymentTransactionUIDataModel == null || (txnMeta = postPaymentTransactionUIDataModel.getTxnMeta()) == null || (txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta)) == null || (txnReferenceInfo = txnMeta2.getTxnReferenceInfo()) == null) ? null : txnReferenceInfo.getReferenceDescription());
        CircularProgressBarView processPb = getBinding().dUMDR3;
        Intrinsics.checkNotNullExpressionValue(processPb, "processPb");
        mY3jR.qLLw0g(processPb);
        getBinding().dUMDR3.setIndeterminate(false);
        getBinding().dUMDR3.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Sk.LNd998w.circle_shape_orange_pps));
        getBinding().dUMDR3.setForegroundStrokeColor(p205gl.O5Z56VT6.qCP0O());
        LottieAnimationView successLv = getBinding().yTL1Gt;
        Intrinsics.checkNotNullExpressionValue(successLv, "successLv");
        mY3jR.eszJ2B0a(successLv);
        TextView timerTv = getBinding().v89owQ;
        Intrinsics.checkNotNullExpressionValue(timerTv, "timerTv");
        mY3jR.qLLw0g(timerTv);
        oqgjooY();
        getTimerAnimator().start();
        getTimer().start();
    }

    public final void jQ1un5PA(HashMap data) {
        Intrinsics.checkNotNullParameter(data, "data");
        p297jl.XbU7b.eszJ2B0a.eLbhX59K(data);
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if (postPaymentEventSharedViewModel != null) {
            postPaymentEventSharedViewModel.setCashBackdata$PaytmPps_release(data);
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = this.eventViewModel;
        if ((postPaymentEventSharedViewModel2 != null ? postPaymentEventSharedViewModel2.getHasRibbonAnimationPlayed() : null) == RocketAnimationStatus.RUNNING || !e13FQ6()) {
            return;
        }
        pXVfQS();
    }

    public final void k1RnCK1W(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Zk.RFQ3AA8 rfq3aa8 = (Zk.RFQ3AA8) it2.next();
            if (!(rfq3aa8.getView() instanceof ImageView) || rfq3aa8.isBackgroundImage()) {
                rfq3aa8.getView().setBackground(rfq3aa8.getDownloadedResource());
            } else {
                ((ImageView) rfq3aa8.getView()).setImageDrawable(rfq3aa8.getDownloadedResource());
            }
        }
        rrOpSI();
    }

    public final void k85yoboL(String sparkFileText) {
        LottieAnimationView lottieAnimationView = getBinding().hPPIn;
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setRepeatCount(50);
        lottieAnimationView.setAnimationFromJson(sparkFileText, null);
        lottieAnimationView.addAnimatorListener(new O5Z56VT6(lottieAnimationView));
        lottieAnimationView.playAnimation();
    }

    public final void kOOHmYh() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
        View relLightBlue = getBinding().zYD7SXW6.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(relLightBlue, "relLightBlue");
        View relDarkBlue = getBinding().zYD7SXW6.gmzPK;
        Intrinsics.checkNotNullExpressionValue(relDarkBlue, "relDarkBlue");
        o5z56vt6.eszJ2B0a(relLightBlue, relDarkBlue, context);
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) == TransactionStatus.SUCCESS) {
            getBinding().egwiL.setBackgroundColor(o5z56vt6.mTWLV(context));
        } else {
            getBinding().egwiL.setBackgroundResource(Sk.LNd998w.rectangle_blue_filled_pps);
        }
    }

    public final void nCkWf() {
        wZvYQ();
        getBinding().rVVCuD.yxejkub();
        getBinding().utI2b6.yxejkub();
        getBinding().vo5p9AUA.yxejkub();
    }

    public final void oG3PNj() {
        if (getBinding().vo5p9AUA.getPaint().isStrikeThruText()) {
            getBinding().vo5p9AUA.setPaintFlags(getBinding().vo5p9AUA.getPaintFlags());
        }
    }

    public final void oqgjooY() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        TextView textView = getBinding().v89owQ;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        textView.setTextColor((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) == TransactionStatus.PROCESSING ? p205gl.O5Z56VT6.eszJ2B0a.wZvYQ(context) : p205gl.O5Z56VT6.eszJ2B0a.kOOHmYh(context));
    }

    public final void pGHyP() {
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel;
        ArrayList<TxnMeta> txnMeta;
        TxnMeta txnMeta2;
        TxnReferenceInfo txnReferenceInfo;
        String referenceNo;
        String orderId;
        Tk.IMpOqqn binding = getBinding();
        p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
        TextView timestampTv = binding.pJRO5;
        Intrinsics.checkNotNullExpressionValue(timestampTv, "timestampTv");
        mY3jR.qLLw0g(timestampTv);
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = this.uiDataModel;
        String string = null;
        if ((postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.getTxnStatus() : null) != TransactionStatus.SUCCESS) {
            TextView orderIdTv = binding.vzUOf;
            Intrinsics.checkNotNullExpressionValue(orderIdTv, "orderIdTv");
            mY3jR.eszJ2B0a(orderIdTv);
            TextView timestampTv2 = binding.pJRO5;
            Intrinsics.checkNotNullExpressionValue(timestampTv2, "timestampTv");
            p236hl.MY3jR.oZ7qYn(mY3jR, timestampTv2, null, Integer.valueOf((int) getResources().getDimension(Sk.RFQ3AA8.dimen_8dp)), null, null, 13, null);
            return;
        }
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel3 = this.uiDataModel;
        if ((postPaymentTransactionUIDataModel3 != null ? postPaymentTransactionUIDataModel3.getIntTxnDetails() : null) != null) {
            TextView inrOnIntlCurrency = binding.qLTwSRg;
            Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency, "inrOnIntlCurrency");
            mY3jR.qLLw0g(inrOnIntlCurrency);
            binding.qLTwSRg.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Sk.LNd998w.pps_animated_rotate_arrow), (Drawable) null);
            hFmLjv();
            binding.qLTwSRg.setTypeface(null, 1);
            TextView inrOnIntlCurrency2 = binding.qLTwSRg;
            Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency2, "inrOnIntlCurrency");
            p236hl.MY3jR.oZ7qYn(mY3jR, inrOnIntlCurrency2, null, Integer.valueOf((int) getResources().getDimension(Sk.RFQ3AA8.dimen_24dp)), null, null, 13, null);
            TextView timestampTv3 = binding.pJRO5;
            Intrinsics.checkNotNullExpressionValue(timestampTv3, "timestampTv");
            p236hl.MY3jR.oZ7qYn(mY3jR, timestampTv3, null, Integer.valueOf((int) getResources().getDimension(Sk.RFQ3AA8.dimen_22dp)), null, null, 13, null);
            TextView orderIdTv2 = binding.vzUOf;
            Intrinsics.checkNotNullExpressionValue(orderIdTv2, "orderIdTv");
            mY3jR.eszJ2B0a(orderIdTv2);
            return;
        }
        TextView orderIdTv3 = binding.vzUOf;
        Intrinsics.checkNotNullExpressionValue(orderIdTv3, "orderIdTv");
        mY3jR.qLLw0g(orderIdTv3);
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel4 = this.uiDataModel;
        if (postPaymentTransactionUIDataModel4 != null && (orderId = postPaymentTransactionUIDataModel4.getOrderId()) != null) {
            string = StringsKt.trim((CharSequence) orderId).toString();
        }
        if ((string == null || string.length() == 0) && (postPaymentTransactionUIDataModel = this.uiDataModel) != null && (txnMeta = postPaymentTransactionUIDataModel.getTxnMeta()) != null && (txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta)) != null && (txnReferenceInfo = txnMeta2.getTxnReferenceInfo()) != null && (referenceNo = txnReferenceInfo.getReferenceNo()) != null) {
            binding.vzUOf.setText(getContext().getString(Sk.GU39Hcg.pps_ref_no) + " " + net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.pfHToxF(referenceNo));
        }
        TextView timestampTv4 = binding.pJRO5;
        Intrinsics.checkNotNullExpressionValue(timestampTv4, "timestampTv");
        p236hl.MY3jR.oZ7qYn(mY3jR, timestampTv4, null, Integer.valueOf((int) getResources().getDimension(Sk.RFQ3AA8.dimen_24dp)), null, null, 13, null);
        hFmLjv();
    }

    public final void pIeOLUO0() {
        gbFHS2();
        getBinding().xKNXp.setImageResource(Sk.LNd998w.ic_pps_timeline_status_failed);
        pjLCAo();
    }

    public final void pXVfQS() {
        HashMap<String, String> cashBackdata$PaytmPps_release;
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if (postPaymentEventSharedViewModel == null || (cashBackdata$PaytmPps_release = postPaymentEventSharedViewModel.getCashBackdata$PaytmPps_release()) == null) {
            return;
        }
        if (StringsKt.equals(cashBackdata$PaytmPps_release.get("tiered"), "PRO_TIER", true)) {
            CashbackStripConfig cashbackStripConfigF4bPf = Wk.MY3jR.eszJ2B0a.f4bPf();
            ImageView ivStar = getBinding().nhkrxQ;
            Intrinsics.checkNotNullExpressionValue(ivStar, "ivStar");
            Zk.RFQ3AA8 rfq3aa8 = new Zk.RFQ3AA8(ivStar, cashbackStripConfigF4bPf.getLeftIcon(), fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Sk.LNd998w.ic_cashback_pro), false, null, 24, null);
            ImageView ivArrow = getBinding().kEFka3;
            Intrinsics.checkNotNullExpressionValue(ivArrow, "ivArrow");
            Zk.RFQ3AA8 rfq3aa9 = new Zk.RFQ3AA8(ivArrow, cashbackStripConfigF4bPf.getRightChevronIcon(), fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Sk.LNd998w.baseline_keyboard_arrow_right_16), false, null, 24, null);
            View clShimmerView = getBinding().vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(clShimmerView, "clShimmerView");
            String backgroundImage = cashbackStripConfigF4bPf.getBackgroundImage();
            Context context = getContext();
            int i10 = Sk.LNd998w.cashback_strip_pro;
            Zk.RFQ3AA8 rfq3aa10 = new Zk.RFQ3AA8(clShimmerView, backgroundImage, fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10), true, null, 16, null);
            ConstraintLayout clCashback = getBinding().xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(clCashback, "clCashback");
            Zk.RFQ3AA8 rfq3aa11 = new Zk.RFQ3AA8(clCashback, cashbackStripConfigF4bPf.getBackgroundImage(), fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i10), true, null, 16, null);
            ImageView ivStarBg = getBinding().gzG2nSGx;
            Intrinsics.checkNotNullExpressionValue(ivStarBg, "ivStarBg");
            rCZ0V(this, CollectionsKt.listOf((Object[]) new Zk.RFQ3AA8[]{rfq3aa8, rfq3aa9, rfq3aa10, rfq3aa11, new Zk.RFQ3AA8(ivStarBg, cashbackStripConfigF4bPf.getLeftShadowIcon(), fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Sk.LNd998w.cashback_ray_layer), false, null, 24, null)}), 0, 2, null);
            return;
        }
        if (StringsKt.equals(cashBackdata$PaytmPps_release.get("tiered"), "PROMAX_TIER", true)) {
            CashbackStripConfig cashbackStripConfigMyMyVU = Wk.MY3jR.eszJ2B0a.myMyVU();
            ImageView ivStar2 = getBinding().nhkrxQ;
            Intrinsics.checkNotNullExpressionValue(ivStar2, "ivStar");
            Zk.RFQ3AA8 rfq3aa12 = new Zk.RFQ3AA8(ivStar2, cashbackStripConfigMyMyVU.getLeftIcon(), fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Sk.LNd998w.ic_cashback_pro_max), false, null, 24, null);
            ImageView ivArrow2 = getBinding().kEFka3;
            Intrinsics.checkNotNullExpressionValue(ivArrow2, "ivArrow");
            Zk.RFQ3AA8 rfq3aa13 = new Zk.RFQ3AA8(ivArrow2, cashbackStripConfigMyMyVU.getRightChevronIcon(), fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Sk.LNd998w.baseline_keyboard_arrow_right_16), false, null, 24, null);
            View clShimmerView2 = getBinding().vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(clShimmerView2, "clShimmerView");
            String backgroundImage2 = cashbackStripConfigMyMyVU.getBackgroundImage();
            Context context2 = getContext();
            int i11 = Sk.LNd998w.cashback_strip_promax;
            Zk.RFQ3AA8 rfq3aa14 = new Zk.RFQ3AA8(clShimmerView2, backgroundImage2, fc6oya3h.RFQ3AA8.osx7Pl0E(context2, i11), true, null, 16, null);
            ConstraintLayout clCashback2 = getBinding().xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(clCashback2, "clCashback");
            Zk.RFQ3AA8 rfq3aa15 = new Zk.RFQ3AA8(clCashback2, cashbackStripConfigMyMyVU.getBackgroundImage(), fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i11), true, null, 16, null);
            ImageView ivStarBg2 = getBinding().gzG2nSGx;
            Intrinsics.checkNotNullExpressionValue(ivStarBg2, "ivStarBg");
            rCZ0V(this, CollectionsKt.listOf((Object[]) new Zk.RFQ3AA8[]{rfq3aa12, rfq3aa13, rfq3aa14, rfq3aa15, new Zk.RFQ3AA8(ivStarBg2, cashbackStripConfigMyMyVU.getLeftShadowIcon(), fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Sk.LNd998w.cashback_ray_layer), false, null, 24, null)}), 0, 2, null);
            return;
        }
        Wk.MY3jR mY3jR = Wk.MY3jR.eszJ2B0a;
        if (mY3jR.k1RnCK1W() && StringsKt.equals(cashBackdata$PaytmPps_release.get("tiered"), "CLASSIC_TIER", true)) {
            CashbackStripConfig cashbackStripConfigD3penA = mY3jR.d3penA();
            ImageView ivStar3 = getBinding().nhkrxQ;
            Intrinsics.checkNotNullExpressionValue(ivStar3, "ivStar");
            Zk.RFQ3AA8 rfq3aa16 = new Zk.RFQ3AA8(ivStar3, cashbackStripConfigD3penA.getLeftIcon(), fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Sk.LNd998w.ic_cashback_classic), false, null, 24, null);
            ImageView ivArrow3 = getBinding().kEFka3;
            Intrinsics.checkNotNullExpressionValue(ivArrow3, "ivArrow");
            Zk.RFQ3AA8 rfq3aa17 = new Zk.RFQ3AA8(ivArrow3, cashbackStripConfigD3penA.getRightChevronIcon(), fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Sk.LNd998w.baseline_keyboard_arrow_right_16), false, null, 24, null);
            View clShimmerView3 = getBinding().vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(clShimmerView3, "clShimmerView");
            String backgroundImage3 = cashbackStripConfigD3penA.getBackgroundImage();
            Context context3 = getContext();
            int i12 = Sk.LNd998w.cashback_strip_classic;
            Zk.RFQ3AA8 rfq3aa18 = new Zk.RFQ3AA8(clShimmerView3, backgroundImage3, fc6oya3h.RFQ3AA8.osx7Pl0E(context3, i12), true, null, 16, null);
            ConstraintLayout clCashback3 = getBinding().xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(clCashback3, "clCashback");
            Zk.RFQ3AA8 rfq3aa19 = new Zk.RFQ3AA8(clCashback3, cashbackStripConfigD3penA.getBackgroundImage(), fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i12), true, null, 16, null);
            ImageView ivStarBg3 = getBinding().gzG2nSGx;
            Intrinsics.checkNotNullExpressionValue(ivStarBg3, "ivStarBg");
            rCZ0V(this, CollectionsKt.listOf((Object[]) new Zk.RFQ3AA8[]{rfq3aa16, rfq3aa17, rfq3aa18, rfq3aa19, new Zk.RFQ3AA8(ivStarBg3, cashbackStripConfigD3penA.getLeftShadowIcon(), fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Sk.LNd998w.cashback_ray_layer), false, null, 24, null)}), 0, 2, null);
        }
    }

    public final void pjLCAo() {
        String commentMessage;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        String string = (postPaymentTransactionUIDataModel == null || (commentMessage = postPaymentTransactionUIDataModel.getCommentMessage()) == null) ? null : StringsKt.trim((CharSequence) commentMessage).toString();
        if (string == null || string.length() == 0) {
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            ConstraintLayout layoutComment = getBinding().unpHX;
            Intrinsics.checkNotNullExpressionValue(layoutComment, "layoutComment");
            mY3jR.eszJ2B0a(layoutComment);
            return;
        }
        p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
        ConstraintLayout layoutComment2 = getBinding().unpHX;
        Intrinsics.checkNotNullExpressionValue(layoutComment2, "layoutComment");
        mY3jR2.qLLw0g(layoutComment2);
    }

    public final void qCP0O() {
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) != TransactionStatus.SUCCESS) {
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            ImageView statusIv = getBinding().xKNXp;
            Intrinsics.checkNotNullExpressionValue(statusIv, "statusIv");
            mY3jR.qLLw0g(statusIv);
        }
        p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
        CircularProgressBarView processPb = getBinding().dUMDR3;
        Intrinsics.checkNotNullExpressionValue(processPb, "processPb");
        mY3jR2.eszJ2B0a(processPb);
        ImageView pollingStatusIv = getBinding().jjhZYMmG;
        Intrinsics.checkNotNullExpressionValue(pollingStatusIv, "pollingStatusIv");
        mY3jR2.eszJ2B0a(pollingStatusIv);
    }

    public final void rE2D9ww() {
        Context context;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel == null || !postPaymentTransactionUIDataModel.isUPILiteExpEnabled()) {
            return;
        }
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = this.uiDataModel;
        if ((postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.getTxnStatus() : null) == TransactionStatus.PROCESSING || (context = getContext()) == null) {
            return;
        }
        p266il.MY3jR mY3jR = p266il.MY3jR.eszJ2B0a;
        String strUYRSwDm = mY3jR.uYRSwDm(context, mY3jR.jAM6dcNA());
        if (TextUtils.isEmpty(strUYRSwDm)) {
            return;
        }
        k85yoboL(strUYRSwDm);
    }

    public final void rrOpSI() {
        HashMap<String, String> cashBackdata$PaytmPps_release;
        net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.getDateFromMiliSeconds(Long.valueOf(System.currentTimeMillis()), "yyyy-MM-dd HH:mm:ss:SSS");
        p297jl.XbU7b xbU7b = p297jl.XbU7b.eszJ2B0a;
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        xbU7b.eLbhX59K(postPaymentEventSharedViewModel != null ? postPaymentEventSharedViewModel.getCashBackdata$PaytmPps_release() : null);
        Wk.MY3jR mY3jR = Wk.MY3jR.eszJ2B0a;
        int iZ3luKc = mY3jR.z3luKc();
        if (iZ3luKc == 0) {
            iZ3luKc = 50;
        }
        float f10 = iZ3luKc;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getBinding().xINpNt2d, "translationY", f10, 0.0f);
        objectAnimatorOfFloat.setDuration(mY3jR.ceTXybVl());
        objectAnimatorOfFloat.setStartDelay(mY3jR.fk0tr());
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        objectAnimatorOfFloat.addListener(new LNd998w(objectAnimatorOfFloat));
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = this.eventViewModel;
        if (postPaymentEventSharedViewModel2 != null && (cashBackdata$PaytmPps_release = postPaymentEventSharedViewModel2.getCashBackdata$PaytmPps_release()) != null) {
            cashBackdata$PaytmPps_release.get("message");
        }
        LinearLayout llTimeTakenView = getBinding().egwiL;
        Intrinsics.checkNotNullExpressionValue(llTimeTakenView, "llTimeTakenView");
        if (llTimeTakenView.getVisibility() != 0) {
            objectAnimatorOfFloat.start();
            return;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getBinding().egwiL, "scaleY", 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getBinding().egwiL, "translationY", f10);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).before(objectAnimatorOfFloat);
        animatorSet.setDuration(mY3jR.egsKh());
        animatorSet.start();
        TuplesKt.to(objectAnimatorOfFloat, animatorSet);
        animatorSet.addListener(new RFQ3AA8());
    }

    public final void setAnalyticsViewModel(PostPaymentAnalyticsViewModel analyticsViewModel) {
        Intrinsics.checkNotNullParameter(analyticsViewModel, "analyticsViewModel");
        this.analyticsViewModel = analyticsViewModel;
    }

    public final void setData(PostPaymentTransactionUIDataModel data) {
        if (data == null) {
            p236hl.MY3jR.eszJ2B0a.eszJ2B0a(this);
            return;
        }
        this.uiDataModel = data;
        p236hl.MY3jR.eszJ2B0a.qLLw0g(this);
        xAepMXB();
    }

    public final void setEventViewModel(PostPaymentEventSharedViewModel sharedViewModel) {
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        this.eventViewModel = sharedViewModel;
        zgyCN88q();
        pfHToxF();
    }

    public final Object sgCXktTD(Context context, String str, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new U080F(str, context, this, null), continuation);
    }

    public final void supclA(String timeTakenString) {
        net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.getDateFromMiliSeconds(Long.valueOf(System.currentTimeMillis()), "yyyy-MM-dd HH:mm:ss:SSS");
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if (postPaymentEventSharedViewModel != null) {
            postPaymentEventSharedViewModel.updateRibbonAnimationStatus$PaytmPps_release(RocketAnimationStatus.RUNNING);
        }
        Wk.MY3jR mY3jR = Wk.MY3jR.eszJ2B0a;
        int iHOK23P5 = mY3jR.hOK23P5();
        if (iHOK23P5 == 0) {
            iHOK23P5 = 100;
        }
        float f10 = iHOK23P5;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getBinding().egwiL, "translationY", f10, 0.0f);
        objectAnimatorOfFloat.setDuration(mY3jR.m7KrVcu());
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        objectAnimatorOfFloat.addListener(new HicDZW());
        getBinding().egwiL.setVisibility(0);
        getBinding().rpQQ1bZ.setText(timeTakenString);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getBinding().egwiL, "scaleY", 0.0f);
        objectAnimatorOfFloat2.setDuration(mY3jR.sVizei());
        objectAnimatorOfFloat2.setStartDelay(mY3jR.rrOpSI());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getBinding().egwiL, "translationY", 0.0f, f10);
        objectAnimatorOfFloat3.setDuration(mY3jR.sVizei());
        objectAnimatorOfFloat3.setStartDelay(mY3jR.rrOpSI());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).after(objectAnimatorOfFloat);
        animatorSet.start();
        TuplesKt.to(objectAnimatorOfFloat, animatorSet);
        animatorSet.addListener(new GU39Hcg(this));
    }

    public final void sxIF4R1(long tranxProcessTimeInMs) {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if ((postPaymentEventSharedViewModel != null ? postPaymentEventSharedViewModel.getHasRibbonAnimationPlayed() : null) == RocketAnimationStatus.NOTSTARTED) {
            long j10 = tranxProcessTimeInMs / ((long) 1000);
            int iEImdmIyv = Wk.MY3jR.eszJ2B0a.eImdmIyv();
            if (iEImdmIyv <= 0) {
                iEImdmIyv = 5000;
            }
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            o5z56vt6.cSo0B(tranxProcessTimeInMs, context, iEImdmIyv);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            if (Intrinsics.areEqual(o5z56vt6.cSo0B(tranxProcessTimeInMs, context2, iEImdmIyv), "")) {
                if (e13FQ6()) {
                    pXVfQS();
                    return;
                }
                return;
            }
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.analyticsViewModel;
            if (postPaymentAnalyticsViewModel != null) {
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                postPaymentAnalyticsViewModel.jcL6PiUV(context3, this.uiDataModel);
            }
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            supclA(o5z56vt6.cSo0B(tranxProcessTimeInMs, context4, iEImdmIyv));
        }
    }

    public final void u4hrVG5i() {
        String txnHeader;
        p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
        ImageView statusIv = getBinding().xKNXp;
        Intrinsics.checkNotNullExpressionValue(statusIv, "statusIv");
        mY3jR.eszJ2B0a(statusIv);
        LottieAnimationView successLv = getBinding().yTL1Gt;
        Intrinsics.checkNotNullExpressionValue(successLv, "successLv");
        mY3jR.eszJ2B0a(successLv);
        if (net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.qTUhfZ(this.uiDataModel)) {
            TextView paymentStatusTv = getBinding().iAc5tE;
            Intrinsics.checkNotNullExpressionValue(paymentStatusTv, "paymentStatusTv");
            mY3jR.eszJ2B0a(paymentStatusTv);
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
            if (postPaymentTransactionUIDataModel != null && (txnHeader = postPaymentTransactionUIDataModel.getTxnHeader()) != null) {
                TextView tvProcessingHeader = getBinding().t6vEnjR;
                Intrinsics.checkNotNullExpressionValue(tvProcessingHeader, "tvProcessingHeader");
                p236hl.AAnYcst.osx7Pl0E(tvProcessingHeader, txnHeader);
                TextView tvProcessingHeader2 = getBinding().t6vEnjR;
                Intrinsics.checkNotNullExpressionValue(tvProcessingHeader2, "tvProcessingHeader");
                mY3jR.qLLw0g(tvProcessingHeader2);
            }
        }
        ConstraintLayout layoutComment = getBinding().unpHX;
        Intrinsics.checkNotNullExpressionValue(layoutComment, "layoutComment");
        mY3jR.eszJ2B0a(layoutComment);
        LinearLayout relBottom = getBinding().zYD7SXW6.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(relBottom, "relBottom");
        mY3jR.eszJ2B0a(relBottom);
        LinearLayout llTimeTakenView = getBinding().egwiL;
        Intrinsics.checkNotNullExpressionValue(llTimeTakenView, "llTimeTakenView");
        mY3jR.eszJ2B0a(llTimeTakenView);
        TextView txnPrimaryMsg = getBinding().fUgw8K;
        Intrinsics.checkNotNullExpressionValue(txnPrimaryMsg, "txnPrimaryMsg");
        mY3jR.eszJ2B0a(txnPrimaryMsg);
        TextView timestampTv = getBinding().pJRO5;
        Intrinsics.checkNotNullExpressionValue(timestampTv, "timestampTv");
        mY3jR.eszJ2B0a(timestampTv);
        TextView orderIdTv = getBinding().vzUOf;
        Intrinsics.checkNotNullExpressionValue(orderIdTv, "orderIdTv");
        mY3jR.eszJ2B0a(orderIdTv);
        oG3PNj();
        bYzRfh();
        wZvYQ();
        nCkWf();
    }

    public final void wZvYQ() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
        int iKOOHmYh = o5z56vt6.kOOHmYh(context);
        boolean zAjI4U = ajI4U();
        int iOqgjooY = yRhi0ouT() ? o5z56vt6.oqgjooY(context) : iKOOHmYh;
        List listMutableListOf = CollectionsKt.mutableListOf(getBinding().tEbMphw, getBinding().rVVCuD, getBinding().utI2b6, getBinding().mmRtg, getBinding().zigsCJW, getBinding().vo5p9AUA, getBinding().e6J7pX, getBinding().iAc5tE, getBinding().pJRO5, getBinding().dNE3s, getBinding().fUgw8K, getBinding().t6vEnjR, getBinding().gCEutX, getBinding().j22Ow9vN);
        if (!zAjI4U) {
            listMutableListOf.add(getBinding().qLTwSRg);
        }
        Iterator it2 = listMutableListOf.iterator();
        while (it2.hasNext()) {
            ((TextView) it2.next()).setTextColor(iKOOHmYh);
        }
        p205gl.O5Z56VT6 o5z56vt7 = p205gl.O5Z56VT6.eszJ2B0a;
        int iGOqrBax = o5z56vt7.gOqrBax(context);
        getBinding().rpQQ1bZ.setTextColor(iGOqrBax);
        getBinding().fuOP47Cb.setTextColor(iGOqrBax);
        getBinding().vzUOf.setTextColor(iOqgjooY);
        androidx.core.widget.Lx1jI.oZ7qYn(getBinding().vzUOf, ColorStateList.valueOf(iOqgjooY));
        akPTh9t();
        oqgjooY();
        TextView inrOnIntlCurrency = getBinding().qLTwSRg;
        Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency, "inrOnIntlCurrency");
        if (inrOnIntlCurrency.getVisibility() == 0) {
            int iOqgjooY2 = zAjI4U ? o5z56vt7.oqgjooY(context) : iKOOHmYh;
            getBinding().qLTwSRg.setTextColor(iOqgjooY2);
            androidx.core.widget.Lx1jI.oZ7qYn(getBinding().qLTwSRg, ColorStateList.valueOf(iOqgjooY2));
        }
        androidx.core.widget.W7Cnq5.eLbhX59K(getBinding().sRtu3PUY, ColorStateList.valueOf(iKOOHmYh));
    }

    public final void wzitIAJ8() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new AXWzg4r(null), 3, null);
    }

    public final boolean yRhi0ouT() {
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        return (postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) == TransactionStatus.SUCCESS;
    }

    public final void ydGaB1bU(final Drawable drawable, final TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.postDelayed(new Runnable() { // from class: net.one97.paytm.postpaymentsdk.view.custom.J91M57db
            @Override // java.lang.Runnable
            public final void run() {
                PrimaryCardView.aNB31q(drawable, textView, this);
            }
        }, 50L);
    }

    public final void yeAakhkZ() {
        p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
        ImageView statusIv = getBinding().xKNXp;
        Intrinsics.checkNotNullExpressionValue(statusIv, "statusIv");
        mY3jR.eszJ2B0a(statusIv);
        CircularProgressBarView processPb = getBinding().dUMDR3;
        Intrinsics.checkNotNullExpressionValue(processPb, "processPb");
        mY3jR.qLLw0g(processPb);
        getBinding().dUMDR3.setForegroundStrokeColor(p205gl.O5Z56VT6.cn2fu());
        ImageView pollingStatusIv = getBinding().jjhZYMmG;
        Intrinsics.checkNotNullExpressionValue(pollingStatusIv, "pollingStatusIv");
        mY3jR.qLLw0g(pollingStatusIv);
        getBinding().dUMDR3.setBackground(null);
    }

    public final void yiLiUsMh(List list) {
        TitleDetail titleDetail;
        String animation;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -2.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        if (list != null && (titleDetail = (TitleDetail) CollectionsKt.getOrNull(list, this.currentIndex)) != null && (animation = titleDetail.getAnimation()) != null) {
            valueAnimatorOfFloat.setDuration(Long.parseLong(animation) / ((long) 2));
        }
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.WNxFDvX
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PrimaryCardView.gOqrBax(this.eszJ2B0a, valueAnimator);
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        valueAnimatorOfFloat.addListener(new N1vNRFSd(list));
        valueAnimatorOfFloat.start();
    }

    public final long zlPyDfl(Long serverTimeStamp) {
        if (serverTimeStamp == null) {
            int iEImdmIyv = Wk.MY3jR.eszJ2B0a.eImdmIyv();
            if (iEImdmIyv <= 0) {
                iEImdmIyv = 5000;
            }
            return iEImdmIyv;
        }
        long jLongValue = serverTimeStamp.longValue();
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null) {
            postPaymentTransactionUIDataModel.getTimeStamp();
        }
        System.currentTimeMillis();
        System.currentTimeMillis();
        return System.currentTimeMillis() - jLongValue;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrimaryCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void gOqrBax(PrimaryCardView primaryCardView, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, WLAGPlVMjw.IrGtXjkLPsmjDwF);
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        primaryCardView.getBinding().iKLSkMU1.setTranslationY(primaryCardView.getBinding().iKLSkMU1.getHeight() * ((Float) animatedValue).floatValue());
    }

    public /* synthetic */ PrimaryCardView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryCardView(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cashBackAnimationDuration = 2000L;
        this.cashBackAnimationDelay = 100L;
        this.primayLeftCtalabelsList = new ArrayList();
        this.binding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.PmBelf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PrimaryCardView.htsFy(context, this);
            }
        });
        this.timerAnimator = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.Qx6rZux1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PrimaryCardView.fDw2PHn(this.njNibPNp);
            }
        });
        this.timer = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.C5n1dZn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PrimaryCardView.e0iijGfH(this.njNibPNp, context);
            }
        });
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Animator.AnimatorListener {
        public GU39Hcg(PrimaryCardView primaryCardView) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.getDateFromMiliSeconds(Long.valueOf(System.currentTimeMillis()), "yyyy-MM-dd HH:mm:ss:SSS");
            PrimaryCardView.this.getBinding().egwiL.setVisibility(4);
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = PrimaryCardView.this.eventViewModel;
            if (postPaymentEventSharedViewModel != null) {
                postPaymentEventSharedViewModel.updateRibbonAnimationStatus$PaytmPps_release(RocketAnimationStatus.ENDED);
            }
            if (PrimaryCardView.this.e13FQ6()) {
                PrimaryCardView.this.pXVfQS();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.getDateFromMiliSeconds(Long.valueOf(System.currentTimeMillis()), "yyyy-MM-dd HH:mm:ss:SSS");
            PrimaryCardView.this.getBinding().rpQQ1bZ.setText("");
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            LinearLayout relBottom = PrimaryCardView.this.getBinding().zYD7SXW6.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(relBottom, "relBottom");
            mY3jR.qLLw0g(relBottom);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.getDateFromMiliSeconds(Long.valueOf(System.currentTimeMillis()), "yyyy-MM-dd HH:mm:ss:SSS");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.getDateFromMiliSeconds(Long.valueOf(System.currentTimeMillis()), "yyyy-MM-dd HH:mm:ss:SSS");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Animator.AnimatorListener {
        public final /* synthetic */ List aXYSYCVY;

        public N1vNRFSd(List list) {
            this.aXYSYCVY = list;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PrimaryCardView.this.currentIndex++;
            if (PrimaryCardView.this.currentIndex >= this.aXYSYCVY.size()) {
                PrimaryCardView.this.currentIndex = 0;
            }
            PrimaryCardView.this.getBinding().iKLSkMU1.setText((CharSequence) CollectionsKt.getOrNull(PrimaryCardView.this.primayLeftCtalabelsList, PrimaryCardView.this.currentIndex));
            Objects.toString(PrimaryCardView.this.primayLeftCtalabelsList);
            PrimaryCardView.this.bzHsCEa(this.aXYSYCVY);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.getDateFromMiliSeconds(Long.valueOf(System.currentTimeMillis()), "yyyy-MM-dd HH:mm:ss:SSS");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.getDateFromMiliSeconds(Long.valueOf(System.currentTimeMillis()), "yyyy-MM-dd HH:mm:ss:SSS");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Animator.AnimatorListener {
        public final /* synthetic */ PrimaryCardView aXYSYCVY;
        public final /* synthetic */ List eLbhX59K;
        public final /* synthetic */ TitleDetail eszJ2B0a;

        public XbU7b(TitleDetail titleDetail, PrimaryCardView primaryCardView, List list) {
            this.eszJ2B0a = titleDetail;
            this.aXYSYCVY = primaryCardView;
            this.eLbhX59K = list;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            String duration;
            TitleDetail titleDetail = this.eszJ2B0a;
            if (titleDetail == null || (duration = titleDetail.getDuration()) == null) {
                return;
            }
            long j10 = Long.parseLong(duration);
            TextView primaryLeftCtaBtn = this.aXYSYCVY.getBinding().iKLSkMU1;
            Intrinsics.checkNotNullExpressionValue(primaryLeftCtaBtn, "primaryLeftCtaBtn");
            primaryLeftCtaBtn.postDelayed(this.aXYSYCVY.new W7Cnq5(this.eLbhX59K), j10);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
