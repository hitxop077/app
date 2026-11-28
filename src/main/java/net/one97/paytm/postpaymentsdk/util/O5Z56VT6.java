package net.one97.paytm.postpaymentsdk.util;

import Zk.CTAColorCodeConfig;
import Zk.CashbackStripConfig;
import Zk.FeedbackBottomSheetConfig;
import Zk.FeedbackConfig;
import Zk.PPSOverFlowMenuConfig;
import Zk.PpsActionMenuCTAConfig;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.StyleSpan;
import android.text.style.SuperscriptSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.EY5bX;
import androidx.compose.ui.text.ZTkvew3;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ZIAa4n;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.YcaGN;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.utility.CustomTypefaceSpan;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DateFormatSymbols;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.cllibsdk.model.PoweredByBottomLogos;
import net.one97.paytm.cllibsdk.util.CllibSdkUtils;
import net.one97.paytm.design.element.PaytmRiveAnimationView;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener;
import net.one97.paytm.postpaymentsdk.helper.PostPaymentAppCommunicator;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.MetaInfo;
import net.one97.paytm.postpaymentsdk.model.PaymentBreakupCard;
import net.one97.paytm.postpaymentsdk.model.PaymentSummaryCard;
import net.one97.paytm.postpaymentsdk.model.PostPaymentAnalyticsDataModel;
import net.one97.paytm.postpaymentsdk.model.PostPaymentMandateInfoDataModel;
import net.one97.paytm.postpaymentsdk.model.PostPaymentMandateItemList;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.TitleDetail;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;
import net.one97.paytm.postpaymentsdk.model.p002enum.PPSTransactionType;
import net.one97.paytm.postpaymentsdk.model.p002enum.PPSTxnChannel;
import net.one97.paytm.postpaymentsdk.model.p002enum.PaymentBreakupTone;
import net.one97.paytm.postpaymentsdk.model.p002enum.PaymentBreakupToneTypeAdapter;
import net.one97.paytm.postpaymentsdk.model.p002enum.PaymentInstrumentTypes;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentBottomLogoType;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentPrefetchSource;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSDKUITheme;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSourceVertical;
import net.one97.paytm.postpaymentsdk.model.p002enum.TimeLineNodeStatus;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.share.model.ShareMediaFlowModel;
import net.one97.paytm.postpaymentsdk.share.model.ShareReceipt;
import net.one97.paytm.postpaymentsdk.share.model.ShareToWhatsAppModel;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.postpaymentsdk.view.fragments.Db8eU7XV;
import net.one97.paytm.postpaymentsdk.view.fragments.PNhZ1c;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentAnalyticsViewModel;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.client.menusheet.model.SFActionModel;
import net.one97.storefront.client.menusheet.model.SFMenuModel;
import net.one97.storefront.utils.SFCacheUtils;
import p024al.CashbackStripAnimConfig;
import p024al.RedirectToHomePageConfig;
import p346l8.IjfY.LwAUqfUpxBRxY;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class O5Z56VT6 {
    public static final O5Z56VT6 eszJ2B0a = new O5Z56VT6();
    public static final String[] aXYSYCVY = {"dd MMM, hh:mm a", "dd MMM, h:mm a", "dd MMM yyyy , hh:mm aa", "dd MMM yyyy , h:mm aa", SDKConstants.PAYMENT_SUCCESS_TIME_FORMAT_WITH_YEAR, "dd MMM yyyy, h:mm a"};
    public static final Regex eLbhX59K = new Regex("₹\\s?[\\d,]+");
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ PostPaymentAnalyticsViewModel $analyticsViewModel;
        final /* synthetic */ Context $context;
        final /* synthetic */ LottieAnimationView $lottieAnimView;
        final /* synthetic */ PostPaymentTransactionUIDataModel $uiDataModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ PostPaymentAnalyticsViewModel $analyticsViewModel;
            final /* synthetic */ Context $context;
            final /* synthetic */ String $eventName;
            final /* synthetic */ String $fileName;
            final /* synthetic */ String $fileText;
            final /* synthetic */ LottieAnimationView $lottieAnimView;
            final /* synthetic */ PostPaymentTransactionUIDataModel $uiDataModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(LottieAnimationView lottieAnimationView, String str, String str2, PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel, Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, String str3, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$lottieAnimView = lottieAnimationView;
                this.$fileText = str;
                this.$eventName = str2;
                this.$analyticsViewModel = postPaymentAnalyticsViewModel;
                this.$context = context;
                this.$uiDataModel = postPaymentTransactionUIDataModel;
                this.$fileName = str3;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$0(Context context, String str, Throwable th2) throws wndzh.MY3jR {
                O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                Intrinsics.checkNotNull(th2);
                o5z56vt6.mO2eijT(context, th2, str);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$lottieAnimView, this.$fileText, this.$eventName, this.$analyticsViewModel, this.$context, this.$uiDataModel, this.$fileName, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws wndzh.MY3jR {
                PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                try {
                    this.$lottieAnimView.setAnimationFromJson(this.$fileText, null);
                    this.$lottieAnimView.setRepeatCount(-1);
                    LottieAnimationView lottieAnimationView = this.$lottieAnimView;
                    final Context context = this.$context;
                    final String str = this.$fileName;
                    lottieAnimationView.setFailureListener(new YcaGN() { // from class: net.one97.paytm.postpaymentsdk.util.AXWzg4r
                        @Override // com.airbnb.lottie.YcaGN
                        public final void onResult(Object obj2) throws wndzh.MY3jR {
                            O5Z56VT6.Bv3FS.MY3jR.invokeSuspend$lambda$0(context, str, (Throwable) obj2);
                        }
                    });
                    this.$lottieAnimView.playAnimation();
                    if (this.$eventName.length() != 0 && (postPaymentAnalyticsViewModel = this.$analyticsViewModel) != null) {
                        postPaymentAnalyticsViewModel.jG8vLKI(this.$context, this.$uiDataModel, this.$eventName);
                    }
                } catch (Exception e10) {
                    O5Z56VT6.eszJ2B0a.mO2eijT(this.$context, e10, this.$fileName);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(Context context, LottieAnimationView lottieAnimationView, PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$lottieAnimView = lottieAnimationView;
            this.$analyticsViewModel = postPaymentAnalyticsViewModel;
            this.$uiDataModel = postPaymentTransactionUIDataModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Bv3FS bv3FS = new Bv3FS(this.$context, this.$lottieAnimView, this.$analyticsViewModel, this.$uiDataModel, continuation);
            bv3FS.L$0 = obj;
            return bv3FS;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            p266il.MY3jR mY3jR = p266il.MY3jR.eszJ2B0a;
            String str = (String) mY3jR.n84TFkA9(this.$context).getFirst();
            String str2 = (String) mY3jR.n84TFkA9(this.$context).getSecond();
            if (mY3jR.qLLw0g(this.$context, str)) {
                String strUYRSwDm = mY3jR.uYRSwDm(this.$context, str);
                if (!TextUtils.isEmpty(strUYRSwDm)) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.eLbhX59K(), null, new MY3jR(this.$lottieAnimView, strUYRSwDm, str2, this.$analyticsViewModel, this.$context, this.$uiDataModel, str, null), 2, null);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class GU39Hcg implements B7.RFQ3AA8 {
        public final /* synthetic */ Function0 aXYSYCVY;
        public final /* synthetic */ int eLbhX59K;
        public final /* synthetic */ ImageView eszJ2B0a;

        public GU39Hcg(ImageView imageView, Function0 function0, int i10) {
            this.eszJ2B0a = imageView;
            this.aXYSYCVY = function0;
            this.eLbhX59K = i10;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            ImageView imageView = this.eszJ2B0a;
            if (imageView != null) {
                imageView.setImageDrawable(drawable);
            }
            ImageView imageView2 = this.eszJ2B0a;
            if (imageView2 != null) {
                p236hl.MY3jR.eszJ2B0a.qLLw0g(imageView2);
            }
            Function0 function0 = this.aXYSYCVY;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            ImageView imageView = this.eszJ2B0a;
            if (imageView != null) {
                imageView.setVisibility(this.eLbhX59K);
            }
            Function0 function0 = this.aXYSYCVY;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class HicDZW implements B7.RFQ3AA8 {
        public final /* synthetic */ TextView aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ ImageView eszJ2B0a;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ B7.RFQ3AA8 osx7Pl0E;
        public final /* synthetic */ String zDWsfFRp;

        public HicDZW(ImageView imageView, TextView textView, String str, String str2, String str3, B7.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = imageView;
            this.aXYSYCVY = textView;
            this.eLbhX59K = str;
            this.zDWsfFRp = str2;
            this.ivfTYNl = str3;
            this.osx7Pl0E = rfq3aa8;
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            O5Z56VT6.eszJ2B0a.lJEvO(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
            B7.RFQ3AA8 rfq3aa8 = this.osx7Pl0E;
            if (rfq3aa8 != null) {
                rfq3aa8.onError(exc);
            }
        }

        @Override // B7.RFQ3AA8
        public void onSuccess(Object obj, B7.LNd998w lNd998w) {
            if (obj != null) {
                ImageView imageView = this.eszJ2B0a;
                B7.RFQ3AA8 rfq3aa8 = this.osx7Pl0E;
                if (obj instanceof Drawable) {
                    imageView.setImageDrawable((Drawable) obj);
                    if (rfq3aa8 != null) {
                        rfq3aa8.onSuccess(obj, lNd998w);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class JQAVH implements B7.RFQ3AA8 {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ ImageView eszJ2B0a;

        public JQAVH(ImageView imageView, int i10) {
            this.eszJ2B0a = imageView;
            this.aXYSYCVY = i10;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            this.eszJ2B0a.setImageDrawable(drawable);
            p236hl.MY3jR.eszJ2B0a.qLLw0g(this.eszJ2B0a);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            this.eszJ2B0a.setImageResource(this.aXYSYCVY);
            p236hl.MY3jR.eszJ2B0a.qLLw0g(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public /* synthetic */ class LNd998w {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;
        public static final /* synthetic */ int[] ivfTYNl;
        public static final /* synthetic */ int[] zDWsfFRp;

        static {
            int[] iArr = new int[TimeLineNodeStatus.values().length];
            try {
                iArr[TimeLineNodeStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeLineNodeStatus.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeLineNodeStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimeLineNodeStatus.FUTURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[TransactionStatus.values().length];
            try {
                iArr2[TransactionStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TransactionStatus.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[TransactionStatus.DEEMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[TransactionStatus.PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[TransactionStatus.PROCESSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            aXYSYCVY = iArr2;
            int[] iArr3 = new int[PostPaymentCTATheme.values().length];
            try {
                iArr3[PostPaymentCTATheme.RECT_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[PostPaymentCTATheme.LINK.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[PostPaymentCTATheme.PRIMARY_YELLOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[PostPaymentCTATheme.PRIMARY_RED.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            eLbhX59K = iArr3;
            int[] iArr4 = new int[PostPaymentBottomLogoType.values().length];
            try {
                iArr4[PostPaymentBottomLogoType.UPI_AUTOPAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[PostPaymentBottomLogoType.UPI.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[PostPaymentBottomLogoType.UPI_RUPAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            zDWsfFRp = iArr4;
            int[] iArr5 = new int[PPSTxnChannel.values().length];
            try {
                iArr5[PPSTxnChannel.P2P.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr5[PPSTxnChannel.P2M.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr5[PPSTxnChannel.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            ivfTYNl = iArr5;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ String $fileName;
        final /* synthetic */ Context $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(Context context, String str, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$it = context;
            this.$fileName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Lx1jI(this.$it, this.$fileName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p266il.MY3jR.eszJ2B0a.zPJpxWz(this.$it, this.$fileName);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public MY3jR(String integerPart, String str) {
            Intrinsics.checkNotNullParameter(integerPart, "integerPart");
            this.eszJ2B0a = integerPart;
            this.aXYSYCVY = str;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "PrimaryCardRevampAmountParts(integerPart=" + this.eszJ2B0a + ", fractionPart=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class N1vNRFSd implements Function0 {
        public static final N1vNRFSd njNibPNp = new N1vNRFSd();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class RFQ3AA8 {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public RFQ3AA8(String firstLine, String paidSuccessfullyLine) {
            Intrinsics.checkNotNullParameter(firstLine, "firstLine");
            Intrinsics.checkNotNullParameter(paidSuccessfullyLine, "paidSuccessfullyLine");
            this.eszJ2B0a = firstLine;
            this.aXYSYCVY = paidSuccessfullyLine;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "ShareReceiptAmountInWordsLines(firstLine=" + this.eszJ2B0a + ", paidSuccessfullyLine=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class SFMiYa implements B7.RFQ3AA8 {
        public final /* synthetic */ ImageView eszJ2B0a;

        public SFMiYa(ImageView imageView) {
            this.eszJ2B0a = imageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            ImageView imageView = this.eszJ2B0a;
            if (imageView != null) {
                imageView.setImageDrawable(drawable);
            }
            ImageView imageView2 = this.eszJ2B0a;
            if (imageView2 != null) {
                p236hl.MY3jR.eszJ2B0a.qLLw0g(imageView2);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            ImageView imageView = this.eszJ2B0a;
            if (imageView != null) {
                p236hl.MY3jR.eszJ2B0a.eszJ2B0a(imageView);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ PostPaymentAnalyticsViewModel $analyticsViewModel;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $fileURL;
        final /* synthetic */ PostPaymentTransactionUIDataModel $uiDataModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(String str, Context context, PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$fileURL = str;
            this.$context = context;
            this.$analyticsViewModel = postPaymentAnalyticsViewModel;
            this.$uiDataModel = postPaymentTransactionUIDataModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel, Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, Exception exc) throws wndzh.MY3jR {
            if (postPaymentAnalyticsViewModel != null) {
                postPaymentAnalyticsViewModel.j7Fl83(context, postPaymentTransactionUIDataModel, "playSound(context) :: exceptioin occur message :: " + exc.getMessage());
            }
            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Primary Card View:: playSound(path) :: exception occur message :: " + exc.getMessage(), null, null, null, 48, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new VVpVRy(this.$fileURL, this.$context, this.$analyticsViewModel, this.$uiDataModel, continuation);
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
                final PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.$analyticsViewModel;
                final Context context = this.$context;
                final PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.$uiDataModel;
                w7Cnq5.eLbhX59K(applicationContext2, strUTIfLNK0, new Function1() { // from class: net.one97.paytm.postpaymentsdk.util.JmXmcSi
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return O5Z56VT6.VVpVRy.invokeSuspend$lambda$0(postPaymentAnalyticsViewModel, context, postPaymentTransactionUIDataModel, (Exception) obj2);
                    }
                });
                z10 = true;
            } else {
                PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel2 = this.$analyticsViewModel;
                if (postPaymentAnalyticsViewModel2 != null) {
                    postPaymentAnalyticsViewModel2.xtQACAHT(this.$context, this.$uiDataModel, "Sound file not exist");
                }
                net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, this.$context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Primary Card View:: playSound(context, fileUrl) :: file not exist", null, null, null, 48, null);
                z10 = false;
            }
            return Boxing.boxBoolean(z10);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class W7Cnq5 implements B7.RFQ3AA8 {
        public final /* synthetic */ ImageView eszJ2B0a;

        public W7Cnq5(ImageView imageView) {
            this.eszJ2B0a = imageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            ImageView imageView = this.eszJ2B0a;
            if (imageView != null) {
                imageView.setImageDrawable(drawable);
            }
            ImageView imageView2 = this.eszJ2B0a;
            if (imageView2 != null) {
                p236hl.MY3jR.eszJ2B0a.qLLw0g(imageView2);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            ImageView imageView = this.eszJ2B0a;
            if (imageView != null) {
                p236hl.MY3jR.eszJ2B0a.eszJ2B0a(imageView);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return O5Z56VT6.this.wzitIAJ8(null, null, null, this);
        }
    }

    public static final void ahxwvx7(Activity activity, int i10, View view, int i11) {
        Window window = activity.getWindow();
        if (window == null) {
            return;
        }
        window.setSoftInputMode(16);
        eszJ2B0a.rtsRj(window, i10, view, i11);
    }

    public static final String ceTXybVl(String str) {
        Double dValueOf;
        DecimalFormat decimalFormat = new DecimalFormat("0.00", DecimalFormatSymbols.getInstance(Locale.ENGLISH));
        if (str != null) {
            try {
                dValueOf = Double.valueOf(Double.parseDouble(str));
            } catch (Exception e10) {
                net.one97.paytm.postpaymentsdk.util.MY3jR.eLbhX59K(null, e10, "PostPaymentUtils.convertToTwoPlaces", "decimal_format", net.one97.paytm.postpaymentsdk.util.MY3jR.EnumC1902MY3jR.LOW);
                return str;
            }
        } else {
            dValueOf = null;
        }
        return decimalFormat.format(dValueOf);
    }

    public static /* synthetic */ RFQ3AA8 eImdmIyv(O5Z56VT6 o5z56vt6, Context context, String str, int i10, String str2, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str2 = null;
        }
        return o5z56vt6.c1pvtY(context, str, i10, str2);
    }

    public static final void gA0EO(View view, ValueAnimator it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Object animatedValue = it2.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        if (((Float) animatedValue).floatValue() == 0.0f) {
            view.setVisibility(8);
        }
    }

    public static /* synthetic */ void jdF33N(O5Z56VT6 o5z56vt6, View view, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 300;
        }
        o5z56vt6.wtGiK9b(view, j10);
    }

    public static /* synthetic */ void kOOHmYh(O5Z56VT6 o5z56vt6, String str, Context context, String str2, TextView textView, boolean z10, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = o5z56vt6.isPrimaryRevampFeatureApplicable(context);
        }
        o5z56vt6.jNLC3lHE(str, context, str2, textView, z10);
    }

    public static final void mbqfW(TextView textView, Drawable drawable) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(textView.getLineHeight(), 1);
        drawable.setBounds(0, 0, iCoerceAtLeast, iCoerceAtLeast);
        textView.setCompoundDrawables(null, null, drawable, null);
    }

    public static final void mpAwBV(int i10, Activity activity, int i11) {
        if (i10 < 36) {
            p497q7.Lx1jI.uahdTd(activity, i11);
        } else {
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.postpaymentsdk.util.StatusBarBaseActivity");
            ((StatusBarBaseActivity) activity).nimiGA(i11);
        }
    }

    public static final String myMyVU(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return StringsKt.trim((CharSequence) it2).toString();
    }

    public static final CharSequence oZuW0(MetaInfo it2) {
        String label;
        Intrinsics.checkNotNullParameter(it2, "it");
        CTA cta = it2.getCta();
        return (cta == null || (label = cta.getLabel()) == null) ? "" : label;
    }

    public static /* synthetic */ void ouycaSm(O5Z56VT6 o5z56vt6, Activity activity, int i10, View view, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            view = null;
        }
        o5z56vt6.zqwV0(activity, i10, view);
    }

    public static final CharSequence pwNLHN6(MetaInfo it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String label = it2.getLabel();
        return label != null ? label : "";
    }

    public static final CharSequence rxiMtKDl(CTA it2) {
        TitleDetail titleDetail;
        Intrinsics.checkNotNullParameter(it2, "it");
        String label = it2.getLabel();
        if (label != null) {
            return label;
        }
        ArrayList titleDetails = it2.getTitleDetails();
        String title = (titleDetails == null || (titleDetail = (TitleDetail) CollectionsKt.firstOrNull((List) titleDetails)) == null) ? null : titleDetail.getTitle();
        return title != null ? title : "";
    }

    public static final boolean sgXstV(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.length() > 0;
    }

    public static final void uYRSwDm(Drawable drawable, TextView textView, PostPaymentEventSharedViewModel postPaymentEventSharedViewModel) {
        if (drawable != null) {
            int lineCount = textView.getLineCount();
            if (lineCount == 0) {
                lineCount = 1;
            }
            int height = (textView.getHeight() / lineCount) - (lineCount > 1 ? 5 : 0);
            O5Z56VT6 o5z56vt6 = eszJ2B0a;
            CharSequence text = textView.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            SpannableString spannableStringNuVNgEgU = o5z56vt6.nuVNgEgU(text, drawable, height);
            if (postPaymentEventSharedViewModel != null) {
                postPaymentEventSharedViewModel.saveBankInstrumentDesSpannable$PaytmPps_release(spannableStringNuVNgEgU);
            }
            String bankInstrumentDesString = postPaymentEventSharedViewModel != null ? postPaymentEventSharedViewModel.getBankInstrumentDesString() : null;
            if ((bankInstrumentDesString == null || StringsKt.isBlank(bankInstrumentDesString)) && postPaymentEventSharedViewModel != null) {
                postPaymentEventSharedViewModel.saveBankInstrumentDesString$PaytmPps_release(StringsKt.trim((CharSequence) textView.getText().toString()).toString());
            }
            textView.setText(spannableStringNuVNgEgU);
        }
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [T, java.util.List] */
    public static final String ydGaB1bU(Ref.ObjectRef objectRef, Ref.IntRef intRef, List list) {
        if (((List) objectRef.element).isEmpty()) {
            return null;
        }
        String str = (String) ((List) objectRef.element).get(intRef.element);
        int i10 = intRef.element + 1;
        intRef.element = i10;
        if (i10 >= ((List) objectRef.element).size()) {
            objectRef.element = CollectionsKt.shuffled(list);
            intRef.element = 0;
        }
        return str;
    }

    public static /* synthetic */ void yiLiUsMh(O5Z56VT6 o5z56vt6, String str, Context context, String str2, TextView textView, boolean z10, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        o5z56vt6.hOK23P5(str, context, str2, textView, z10);
    }

    public static /* synthetic */ void z3luKc(O5Z56VT6 o5z56vt6, View view, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 300;
        }
        o5z56vt6.fk0tr(view, j10);
    }

    public final String aB0u11(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        if (postPaymentTransactionUIDataModel == null || !postPaymentTransactionUIDataModel.isUPILiteRiveExpEnabled()) {
            return (postPaymentTransactionUIDataModel == null || !postPaymentTransactionUIDataModel.isUPILiteExpEnabled()) ? "old_ui" : "new_ui";
        }
        return "new_ui_v2";
    }

    public final void aJzbOa5L(Activity activity, int i10) {
        ygu2r(activity, i10, Build.VERSION.SDK_INT);
    }

    public final void aNB31q(TextView amountTv) {
        Intrinsics.checkNotNullParameter(amountTv, "amountTv");
        TextView textViewRrOpSI = rrOpSI(amountTv);
        if (textViewRrOpSI == null) {
            return;
        }
        ViewParent parent = amountTv.getParent();
        ConstraintLayout constraintLayout = parent instanceof ConstraintLayout ? (ConstraintLayout) parent : null;
        if (constraintLayout == null) {
            ViewParent parent2 = textViewRrOpSI.getParent();
            ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup != null) {
                viewGroup.removeView(textViewRrOpSI);
                return;
            }
            return;
        }
        constraintLayout.removeView(textViewRrOpSI);
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa8.mTWLV(constraintLayout);
        rfq3aa8.uYRSwDm(amountTv.getId(), 6);
        rfq3aa8.uYRSwDm(amountTv.getId(), 7);
        rfq3aa8.rtsRj(amountTv.getId(), 6, 0, 6);
        rfq3aa8.rtsRj(amountTv.getId(), 7, 0, 7);
        rfq3aa8.rjljd6i(constraintLayout);
    }

    public final int aaT6EaG(AAnYcst typography) {
        Intrinsics.checkNotNullParameter(typography, "typography");
        float fELbhX59K = typography.eLbhX59K();
        if (fELbhX59K == 60.0f) {
            return Sk.RFQ3AA8.pps_primary_card_revamp_amount_value_60sp;
        }
        if (fELbhX59K == 55.0f) {
            return Sk.RFQ3AA8.pps_primary_card_revamp_amount_value_55sp;
        }
        return fELbhX59K == 45.0f ? Sk.RFQ3AA8.pps_primary_card_revamp_amount_value_45sp : Sk.RFQ3AA8.pps_primary_card_revamp_amount_value_text_size;
    }

    public final CashbackStripConfig ajI4U(String tiered) {
        Intrinsics.checkNotNullParameter(tiered, "tiered");
        if (StringsKt.equals(tiered, "PRO_TIER", true)) {
            return Wk.MY3jR.eszJ2B0a.f4bPf();
        }
        if (StringsKt.equals(tiered, "PROMAX_TIER", true)) {
            return Wk.MY3jR.eszJ2B0a.myMyVU();
        }
        if (StringsKt.equals(tiered, "CLASSIC_TIER", true)) {
            return Wk.MY3jR.eszJ2B0a.d3penA();
        }
        return null;
    }

    public final SpannableString akPTh9t(String prefix, String str) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (str == null) {
            return null;
        }
        if (str.length() < 5) {
            return new SpannableString(prefix + " " + str);
        }
        String strSubstring = str.substring(0, str.length() - 5);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(str.length() - 5);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String str2 = prefix + " " + strSubstring + " " + strSubstring2;
        SpannableString spannableString = new SpannableString(str2);
        spannableString.setSpan(new StyleSpan(1), str2.length() - 5, str2.length(), 18);
        return spannableString;
    }

    public final String asrpyB(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentMandateInfoDataModel mandateInfo;
        PostPaymentMandateInfoDataModel mandateInfo2;
        PostPaymentAnalyticsDataModel analyticsDataModel;
        if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) == TransactionStatus.FAILURE) {
            if (postPaymentTransactionUIDataModel == null || (analyticsDataModel = postPaymentTransactionUIDataModel.getAnalyticsDataModel()) == null) {
                return null;
            }
            return analyticsDataModel.getLabelErrorCode();
        }
        String mandateSubType = (postPaymentTransactionUIDataModel == null || (mandateInfo2 = postPaymentTransactionUIDataModel.getMandateInfo()) == null) ? null : mandateInfo2.getMandateSubType();
        if (mandateSubType == null || StringsKt.isBlank(mandateSubType) || postPaymentTransactionUIDataModel == null || (mandateInfo = postPaymentTransactionUIDataModel.getMandateInfo()) == null) {
            return null;
        }
        return mandateInfo.getMandateSubType();
    }

    public final int ax4dV(PostPaymentCTATheme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        CTAColorCodeConfig cTAColorCodeConfig = (CTAColorCodeConfig) new Gson().fromJson("{\"PRIMARY_YELLOW\":\"#FF9D00\",\"PRIMARY_RED\":\"#FD5154\"}", CTAColorCodeConfig.class);
        if (PostPaymentCTATheme.PRIMARY_RED == theme) {
            return Color.parseColor(cTAColorCodeConfig.getPrimaryRed());
        }
        return PostPaymentCTATheme.PRIMARY_YELLOW == theme ? Color.parseColor(cTAColorCodeConfig.getPrimaryYellow()) : p205gl.O5Z56VT6.rJCQt16();
    }

    public final String bJd1xA(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        ArrayList<TxnMeta> txnMeta;
        TxnMeta txnMeta2;
        ArrayList metaInfo;
        if (postPaymentTransactionUIDataModel == null || (txnMeta = postPaymentTransactionUIDataModel.getTxnMeta()) == null || (txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta)) == null || (metaInfo = txnMeta2.getMetaInfo()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : metaInfo) {
            if (((MetaInfo) obj).getCta() != null) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, new Function1() { // from class: net.one97.paytm.postpaymentsdk.util.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return O5Z56VT6.oZuW0((MetaInfo) obj2);
            }
        }, 31, null);
    }

    public final String bYzRfh(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentAnalyticsDataModel analyticsDataModel;
        String labelSourcePosition;
        if (postPaymentTransactionUIDataModel == null || (analyticsDataModel = postPaymentTransactionUIDataModel.getAnalyticsDataModel()) == null || (labelSourcePosition = analyticsDataModel.getLabelSourcePosition()) == null) {
            return PostPaymentConstants.PPS_SOURCE_POSITION;
        }
        String upperCase = labelSourcePosition.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase == null ? PostPaymentConstants.PPS_SOURCE_POSITION : upperCase;
    }

    public final String baBvqf(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, int i10) {
        ArrayList<TxnMeta> txnMeta;
        ArrayList<TxnMeta> txnMeta2;
        TxnMeta txnMeta3;
        Intrinsics.checkNotNullParameter(context, "context");
        if (dSqtT(context)) {
            if (((postPaymentTransactionUIDataModel == null || (txnMeta2 = postPaymentTransactionUIDataModel.getTxnMeta()) == null || (txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta2)) == null) ? null : txnMeta3.getUiTheme()) == PostPaymentSDKUITheme.MINIMILISTIC) {
                if (((postPaymentTransactionUIDataModel == null || (txnMeta = postPaymentTransactionUIDataModel.getTxnMeta()) == null) ? 0 : txnMeta.size()) >= 2) {
                    if (i10 == 0) {
                        return p205gl.Gyx10a.eszJ2B0a.f4bPf();
                    }
                    if (i10 != 1) {
                        return null;
                    }
                    return p205gl.Gyx10a.eszJ2B0a.myMyVU();
                }
            }
        }
        return null;
    }

    public final com.google.android.material.bottomsheet.RFQ3AA8 bbHLTg0(SFMenuModel sfMenuModel, PostPaymentTransactionUIDataModel ppsModel, String str, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(sfMenuModel, "sfMenuModel");
        Intrinsics.checkNotNullParameter(ppsModel, "ppsModel");
        if (fragmentManager == null) {
            return null;
        }
        Fragment fragmentIQPti = fragmentManager.iQPti(str);
        if (fragmentIQPti != null && fragmentIQPti.isAdded()) {
            return null;
        }
        PNhZ1c pNhZ1cEszJ2B0a = PNhZ1c.INSTANCE.eszJ2B0a(sfMenuModel, ppsModel);
        if (pNhZ1cEszJ2B0a != null) {
            fragmentManager.rtsRj().ivfTYNl(pNhZ1cEszJ2B0a, str).qLLw0g();
        }
        return pNhZ1cEszJ2B0a;
    }

    public final androidx.compose.ui.text.LNd998w bsO5Vo(String text, ZTkvew3 regularStyle, ZTkvew3 amountStyle) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(regularStyle, "regularStyle");
        Intrinsics.checkNotNullParameter(amountStyle, "amountStyle");
        EY5bX eY5bX = new EY5bX(regularStyle.zPJpxWz(), regularStyle.uYRSwDm(), regularStyle.rJCQt16(), regularStyle.yxejkub(), (androidx.compose.ui.text.font.PGzD6265) null, regularStyle.q1ORKN(), (String) null, regularStyle.rtsRj(), (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65360, (DefaultConstructorMarker) null);
        EY5bX eY5bX2 = new EY5bX(0L, amountStyle.uYRSwDm(), amountStyle.rJCQt16(), amountStyle.yxejkub(), (androidx.compose.ui.text.font.PGzD6265) null, amountStyle.q1ORKN(), (String) null, amountStyle.rtsRj(), (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65361, (DefaultConstructorMarker) null);
        androidx.compose.ui.text.LNd998w.MY3jR mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
        int iMTWLV = mY3jR.mTWLV(eY5bX);
        try {
            mY3jR.zPJpxWz(text);
            Unit unit = Unit.INSTANCE;
            mY3jR.uTIfLNK0(iMTWLV);
            for (MatchResult matchResult : Regex.findAll$default(eLbhX59K, text, 0, 2, null)) {
                mY3jR.zDWsfFRp(eY5bX2, matchResult.getRange().getFirst(), matchResult.getRange().getLast() + 1);
            }
            return mY3jR.rJCQt16();
        } catch (Throwable th2) {
            mY3jR.uTIfLNK0(iMTWLV);
            throw th2;
        }
    }

    public final SpannableString buildNotificationSubtitle(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) throws wndzh.MY3jR {
        Context context2;
        ArrayList itemList;
        Object next;
        String value;
        String str;
        int iIndexOf$default;
        Intrinsics.checkNotNullParameter(context, "context");
        String string = null;
        if (postPaymentTransactionUIDataModel != null) {
            try {
                PostPaymentMandateInfoDataModel mandateInfo = postPaymentTransactionUIDataModel.getMandateInfo();
                if (mandateInfo != null && (itemList = mandateInfo.getItemList()) != null) {
                    Iterator it2 = itemList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String title = ((PostPaymentMandateItemList) next).getTitle();
                        if (title != null && StringsKt.equals(title, "Subscription:", true)) {
                            break;
                        }
                    }
                    PostPaymentMandateItemList postPaymentMandateItemList = (PostPaymentMandateItemList) next;
                    if (postPaymentMandateItemList != null && (value = postPaymentMandateItemList.getValue()) != null) {
                        string = StringsKt.trim((CharSequence) value).toString();
                    }
                }
            } catch (Exception e10) {
                context2 = context;
                net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context2, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Mandate Merchant Name Parsing for Title Subscription: is null Exception = " + e10.getMessage(), null, null, null, 48, null);
            }
        }
        context2 = context;
        if (string == null) {
            string = "";
        }
        String string2 = context2.getString(Sk.GU39Hcg.alert_days_before);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context2.getString(Sk.GU39Hcg.push_notification_subtitle, string2, string);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        SpannableString spannableString = new SpannableString(string3);
        Typeface typefaceOZ7qYn = z6zhp7pd.GU39Hcg.oZ7qYn(context2, Kc.XbU7b.inter_semi_bold);
        Typeface typefaceOZ7qYn2 = z6zhp7pd.GU39Hcg.oZ7qYn(context2, Kc.XbU7b.inter_regular);
        if (typefaceOZ7qYn2 != null) {
            spannableString.setSpan(new CustomTypefaceSpan(typefaceOZ7qYn2), 0, string3.length(), 33);
        }
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) string3, string2, 0, true, 2, (Object) null);
        if (iIndexOf$default2 >= 0) {
            spannableString.setSpan(new CustomTypefaceSpan(typefaceOZ7qYn), iIndexOf$default2, string2.length() + iIndexOf$default2, 33);
        }
        if (!StringsKt.isBlank(string) && (iIndexOf$default = StringsKt.indexOf$default((CharSequence) string3, (str = string), 0, false, 6, (Object) null)) >= 0) {
            spannableString.setSpan(new CustomTypefaceSpan(typefaceOZ7qYn), iIndexOf$default, str.length() + iIndexOf$default, 33);
        }
        return spannableString;
    }

    public final void bzHsCEa(String rawAmount, Context context, TextView textView) {
        Intrinsics.checkNotNullParameter(rawAmount, "rawAmount");
        Intrinsics.checkNotNullParameter(context, "context");
        if (textView == null) {
            return;
        }
        textView.setTypeface(null, 0);
        textView.setText(sMxPLer(context, ytuWpJ(rawAmount, context), 0), TextView.BufferType.SPANNABLE);
    }

    public final RFQ3AA8 c1pvtY(Context context, String str, int i10, String str2) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        String string2 = context.getString(Sk.GU39Hcg.pps_share_receipt_paid_successfully);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = StringsKt.trim((CharSequence) new Regex("[\\r\\n]+").replace(string2, " ")).toString();
        if (str2 == null) {
            String string4 = StringsKt.trim((CharSequence) new Regex("[\\r\\n]+").replace(net.one97.paytm.postpaymentsdk.share.util.MY3jR.eszJ2B0a.aXYSYCVY(str), " ")).toString();
            if (i10 == Sk.GU39Hcg.pps_share_receipt_rupee_paid_successfully) {
                String string5 = context.getString(Sk.GU39Hcg.pps_share_receipt_in_words_rupee_word);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                string = StringsKt.trim((CharSequence) string5).toString();
                if (string4.length() != 0) {
                    string = string4 + " " + string;
                }
            } else if (i10 == Sk.GU39Hcg.pps_share_receipt_rupees_paid_successfully) {
                String string6 = context.getString(Sk.GU39Hcg.pps_share_receipt_in_words_rupees_word);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                string = StringsKt.trim((CharSequence) string6).toString();
                if (string4.length() != 0) {
                    string = string4 + " " + string;
                }
            } else {
                str2 = string4;
            }
            str2 = string;
        }
        return new RFQ3AA8(str2, string3);
    }

    public final String cNOKsX(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentAnalyticsDataModel analyticsDataModel;
        String eventCategory;
        return (postPaymentTransactionUIDataModel == null || (analyticsDataModel = postPaymentTransactionUIDataModel.getAnalyticsDataModel()) == null || (eventCategory = analyticsDataModel.getEventCategory()) == null) ? p205gl.Gyx10a.eszJ2B0a.m7KrVcu() : eventCategory;
    }

    public final Typeface cS1hSU(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return z6zhp7pd.GU39Hcg.oZ7qYn(context, Kc.XbU7b.inter_bold);
    }

    public final String cSo0B(long j10, Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (0 <= j10 && j10 <= i10) {
            double d10 = j10;
            String str = new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.ENGLISH)).format(d10 / 1000.0d);
            int i11 = (int) (d10 / ((double) 1000));
            double d11 = i11;
            if (d11 < 1.0d) {
                String string = context.getResources().getString(Sk.GU39Hcg.pps_success_rocket_text_one_sec, "1");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            Intrinsics.checkNotNull(str);
            if (Double.parseDouble(str) == d11 && Double.parseDouble(str) == 1.0d) {
                String string2 = context.getResources().getString(Sk.GU39Hcg.pps_success_rocket_text_one_sec, String.valueOf(i11));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
            if (Double.parseDouble(str) == d11) {
                String string3 = context.getString(Sk.GU39Hcg.pps_success_rocket_text, String.valueOf(i11));
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            }
            if (Double.parseDouble(str) <= d11 + 1.0d) {
                String string4 = context.getResources().getString(Sk.GU39Hcg.pps_success_rocket_text, String.valueOf(i11 + 1));
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return string4;
            }
        }
        return "";
    }

    public final String cn2fu(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        ArrayList<TxnMeta> txnMeta;
        ArrayList<TxnMeta> txnMeta2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (dSqtT(context)) {
            int size = 0;
            if (((postPaymentTransactionUIDataModel == null || (txnMeta2 = postPaymentTransactionUIDataModel.getTxnMeta()) == null) ? 0 : txnMeta2.size()) >= 2) {
                return p205gl.Gyx10a.eszJ2B0a.sgXstV();
            }
            if (postPaymentTransactionUIDataModel != null && (txnMeta = postPaymentTransactionUIDataModel.getTxnMeta()) != null) {
                size = txnMeta.size();
            }
            if (size == 1) {
                return p205gl.Gyx10a.eszJ2B0a.d3penA();
            }
        }
        return null;
    }

    public final int d3penA(String integerPart) {
        Intrinsics.checkNotNullParameter(integerPart, "integerPart");
        int i10 = 0;
        for (int i11 = 0; i11 < integerPart.length(); i11++) {
            if (Character.isDigit(integerPart.charAt(i11))) {
                i10++;
            }
        }
        return i10;
    }

    public final int dQccS3(AAnYcst typography) {
        Intrinsics.checkNotNullParameter(typography, "typography");
        return Sk.RFQ3AA8.pps_primary_card_revamp_amount_fraction_text_size;
    }

    public final boolean dSqtT(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        return ppsListener != null && ppsListener.isFeatureApplicableForRollout(context, "post_payment_show_multi_lang_bottomsheet");
    }

    public final SFMenuModel dhljW(Context context) {
        String string;
        String strFJF5ikJ;
        IPostPaymentListener ppsListener;
        Intrinsics.checkNotNullParameter(context, "context");
        PPSOverFlowMenuConfig pPSOverFlowMenuConfigGA0EO = Wk.MY3jR.eszJ2B0a.gA0EO();
        if (!pPSOverFlowMenuConfigGA0EO.isEnable()) {
            return null;
        }
        List<PpsActionMenuCTAConfig> options = pPSOverFlowMenuConfigGA0EO.getOptions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(options, 10));
        Iterator<T> it2 = options.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            PpsActionMenuCTAConfig ppsActionMenuCTAConfig = (PpsActionMenuCTAConfig) it2.next();
            String icon = ppsActionMenuCTAConfig.getIcon();
            String str = icon != null ? icon : "";
            if (PostPaymentAppCommunicator.INSTANCE == null || (ppsListener = PostPaymentAppCommunicator.getPpsListener()) == null || (strFJF5ikJ = ppsListener.getLocalisedString(context, ppsActionMenuCTAConfig.getStringKey())) == null) {
                strFJF5ikJ = eszJ2B0a.fJF5ikJ(context, ppsActionMenuCTAConfig.getStringKey());
            }
            arrayList.add(new SFActionModel(str, strFJF5ikJ, ppsActionMenuCTAConfig.getType()));
        }
        ArrayList arrayList2 = (ArrayList) CollectionsKt.toCollection(arrayList, new ArrayList());
        Resources resources = context.getResources();
        if (resources == null || (string = resources.getString(Sk.GU39Hcg.pps_close_cta_title)) == null) {
            string = "";
        }
        SFActionModel sFActionModel = new SFActionModel("", string, PostPaymentConstants.ACTION_MENU_CLOSE_CTA_TAG);
        if (arrayList2.isEmpty()) {
            return null;
        }
        return new SFMenuModel(arrayList2, sFActionModel, null, rCZ0V(p205gl.O5Z56VT6.cn2fu()), 4, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x01ce  */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 int, still in use, count: 2, list:
  (r0v2 int) from 0x0012: SWITCH (r0v2 int)
 case 1315674401: goto B:75:0x015d
 case 1315674402: goto B:71:0x014a
 case 1315674403: goto B:67:0x0137
 case 1315674404: goto B:63:0x0124
 case 1315674405: goto B:59:0x0111
 case 1315674406: goto B:55:0x00fe
 case 1315674407: goto B:51:0x00eb
 case 1315674408: goto B:47:0x00d8
 case 1315674409: goto B:43:0x00c5
 default: goto B:5:0x0015 A[RegionRef:SW:4] (LINE:19)
  (r0v2 int) from 0x0015: SWITCH (r0v2 int)
 case 1807055638: goto B:39:0x00b2
 case 1807055639: goto B:35:0x009f
 case 1807055640: goto B:31:0x008c
 case 1807055641: goto B:27:0x0079
 case 1807055642: goto B:23:0x0066
 case 1807055643: goto B:19:0x0053
 case 1807055644: goto B:15:0x0040
 case 1807055645: goto B:11:0x002d
 case 1807055646: goto B:7:0x001a
 default: goto B:101:0x01ce A[RegionRef:SW:5] (LINE:22)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String e0iijGfH(Context context, String stringKey) throws wndzh.MY3jR {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stringKey, "stringKey");
        switch (stringKey) {
            case "jr_pps_report_issue":
                string = context.getString(Sk.GU39Hcg.jr_pps_report_issue);
                break;
            case "jr_pps_view_payment_details":
                string = context.getString(Sk.GU39Hcg.jr_pps_view_payment_details);
                break;
            case "jr_pps_processing_subtext_10":
                string = context.getString(Sk.GU39Hcg.jr_pps_processing_subtext_10);
                break;
            case "jr_pps_set_reminder":
                string = context.getString(Sk.GU39Hcg.jr_pps_set_reminder);
                break;
            case "jr_pps_download_receipt":
                string = context.getString(Sk.GU39Hcg.jr_pps_download_receipt);
                break;
            case "jr_pps_lite_processing_subtext_10":
                string = context.getString(Sk.GU39Hcg.jr_pps_lite_processing_subtext_10);
                break;
            default:
                switch (stringKey) {
                    case 1315674401:
                        if (!stringKey.equals("jr_pps_lite_processing_subtext_1")) {
                            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                            string = "";
                        } else {
                            string = context.getString(Sk.GU39Hcg.jr_pps_lite_processing_subtext_1);
                        }
                        break;
                    case 1315674402:
                        if (!stringKey.equals("jr_pps_lite_processing_subtext_2")) {
                            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                            string = "";
                        } else {
                            string = context.getString(Sk.GU39Hcg.jr_pps_lite_processing_subtext_2);
                        }
                        break;
                    case 1315674403:
                        if (!stringKey.equals("jr_pps_lite_processing_subtext_3")) {
                            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                            string = "";
                        } else {
                            string = context.getString(Sk.GU39Hcg.jr_pps_lite_processing_subtext_3);
                        }
                        break;
                    case 1315674404:
                        if (!stringKey.equals("jr_pps_lite_processing_subtext_4")) {
                            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                            string = "";
                        } else {
                            string = context.getString(Sk.GU39Hcg.jr_pps_lite_processing_subtext_4);
                        }
                        break;
                    case 1315674405:
                        if (!stringKey.equals("jr_pps_lite_processing_subtext_5")) {
                            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                            string = "";
                        } else {
                            string = context.getString(Sk.GU39Hcg.jr_pps_lite_processing_subtext_5);
                        }
                        break;
                    case 1315674406:
                        if (!stringKey.equals("jr_pps_lite_processing_subtext_6")) {
                            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                            string = "";
                        } else {
                            string = context.getString(Sk.GU39Hcg.jr_pps_lite_processing_subtext_6);
                        }
                        break;
                    case 1315674407:
                        if (!stringKey.equals("jr_pps_lite_processing_subtext_7")) {
                            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                            string = "";
                        } else {
                            string = context.getString(Sk.GU39Hcg.jr_pps_lite_processing_subtext_7);
                        }
                        break;
                    case 1315674408:
                        if (!stringKey.equals("jr_pps_lite_processing_subtext_8")) {
                            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                            string = "";
                        } else {
                            string = context.getString(Sk.GU39Hcg.jr_pps_lite_processing_subtext_8);
                        }
                        break;
                    case 1315674409:
                        if (!stringKey.equals("jr_pps_lite_processing_subtext_9")) {
                            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                            string = "";
                        } else {
                            string = context.getString(Sk.GU39Hcg.jr_pps_lite_processing_subtext_9);
                        }
                        break;
                    default:
                        switch (stringKey) {
                            case 1807055638:
                                if (!stringKey.equals("jr_pps_processing_subtext_1")) {
                                    net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                                    string = "";
                                } else {
                                    string = context.getString(Sk.GU39Hcg.jr_pps_processing_subtext_1);
                                }
                                break;
                            case 1807055639:
                                if (!stringKey.equals("jr_pps_processing_subtext_2")) {
                                    net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                                    string = "";
                                } else {
                                    string = context.getString(Sk.GU39Hcg.jr_pps_processing_subtext_2);
                                }
                                break;
                            case 1807055640:
                                if (!stringKey.equals("jr_pps_processing_subtext_3")) {
                                    net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                                    string = "";
                                } else {
                                    string = context.getString(Sk.GU39Hcg.jr_pps_processing_subtext_3);
                                }
                                break;
                            case 1807055641:
                                if (!stringKey.equals("jr_pps_processing_subtext_4")) {
                                    net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                                    string = "";
                                } else {
                                    string = context.getString(Sk.GU39Hcg.jr_pps_processing_subtext_4);
                                }
                                break;
                            case 1807055642:
                                if (!stringKey.equals("jr_pps_processing_subtext_5")) {
                                    net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                                    string = "";
                                } else {
                                    string = context.getString(Sk.GU39Hcg.jr_pps_processing_subtext_5);
                                }
                                break;
                            case 1807055643:
                                if (!stringKey.equals("jr_pps_processing_subtext_6")) {
                                    net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                                    string = "";
                                } else {
                                    string = context.getString(Sk.GU39Hcg.jr_pps_processing_subtext_6);
                                }
                                break;
                            case 1807055644:
                                if (!stringKey.equals("jr_pps_processing_subtext_7")) {
                                    net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                                    string = "";
                                } else {
                                    string = context.getString(Sk.GU39Hcg.jr_pps_processing_subtext_7);
                                }
                                break;
                            case 1807055645:
                                if (!stringKey.equals("jr_pps_processing_subtext_8")) {
                                    net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                                    string = "";
                                } else {
                                    string = context.getString(Sk.GU39Hcg.jr_pps_processing_subtext_8);
                                }
                                break;
                            case 1807055646:
                                if (!stringKey.equals("jr_pps_processing_subtext_9")) {
                                    net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                                    string = "";
                                } else {
                                    string = context.getString(Sk.GU39Hcg.jr_pps_processing_subtext_9);
                                }
                                break;
                            default:
                                net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Localized string Not found", null, null, null, 48, null);
                                string = "";
                                break;
                        }
                        break;
                }
        }
        return String.valueOf(string);
    }

    public final nc.O5Z56VT6.MY3jR e13FQ6(String txnId, String str, String str2, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(txnId)) {
            nc.O5Z56VT6.MY3jR mY3jR = new nc.O5Z56VT6.MY3jR();
            mY3jR.zDWsfFRp(str);
            mY3jR.ivfTYNl(txnId);
            mY3jR.eLbhX59K(str2);
            return mY3jR;
        }
        if (TextUtils.isEmpty(txnId)) {
            return null;
        }
        nc.O5Z56VT6.MY3jR mY3jR2 = new nc.O5Z56VT6.MY3jR();
        if (verticalId == CJRCommonNetworkCall.VerticalId.WALLET) {
            mY3jR2.rjljd6i(txnId);
        } else {
            mY3jR2.dUI84(txnId);
        }
        mY3jR2.oZ7qYn("0");
        mY3jR2.osx7Pl0E(String.valueOf(p514qp.MY3jR.PAY_USING_UPI.getId()));
        return mY3jR2;
    }

    public final AAnYcst eGN7m5(MY3jR parts) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        return kYt7w(d3penA(parts.aXYSYCVY()));
    }

    public final boolean eS7gMnr(String str, String str2) {
        if (str == null || !StringsKt.equals(str, "LITE", true)) {
            return false;
        }
        return (str2 != null && StringsKt.equals(str2, PostPaymentConstants.MANDATE_SUBTYPE_CREATE, true)) || (str2 != null && StringsKt.equals(str2, PostPaymentConstants.MANDATE_SUBTYPE_LITE_CREATE, true));
    }

    public final CharSequence eTQUrp(Context context, String paidSuccessfullyLine) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paidSuccessfullyLine, "paidSuccessfullyLine");
        if (paidSuccessfullyLine.length() == 0) {
            return paidSuccessfullyLine;
        }
        String string = context.getString(Sk.GU39Hcg.pps_share_receipt_paid_successfully);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = StringsKt.trim((CharSequence) new Regex("[\\r\\n]+").replace(string, " ")).toString();
        SpannableString spannableString = new SpannableString(paidSuccessfullyLine);
        int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, Sk.AAnYcst.green_success);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) paidSuccessfullyLine, string2, 0, false, 6, (Object) null);
        if (iIndexOf$default >= 0) {
            spannableString.setSpan(new ForegroundColorSpan(iELbhX59K), iIndexOf$default, string2.length() + iIndexOf$default, 33);
        }
        return spannableString;
    }

    public final Bitmap eeGvX4e(ScrollView scrollView) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(scrollView.getChildAt(0).getWidth(), scrollView.getChildAt(0).getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(p205gl.O5Z56VT6.qCP0O());
        scrollView.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final void egsKh(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        androidx.lifecycle.PNhZ1c viewModelStore;
        if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) == TransactionStatus.SUCCESS) {
            if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) == TransactionStatus.PROCESSING) {
                return;
            }
        }
        net.one97.paytm.postpaymentsdk.viewmodel.RFQ3AA8 rfq3aa8 = net.one97.paytm.postpaymentsdk.viewmodel.RFQ3AA8.njNibPNp;
        if (rfq3aa8 == null || (viewModelStore = rfq3aa8.getViewModelStore()) == null) {
            return;
        }
        viewModelStore.eszJ2B0a();
    }

    public final String elpzZmY(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        ArrayList<CTA> ctaList;
        TitleDetail titleDetail;
        if (postPaymentTransactionUIDataModel == null || (ctaList = postPaymentTransactionUIDataModel.getCtaList()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : ctaList) {
            CTA cta = (CTA) obj;
            String label = cta.getLabel();
            if (label == null || label.length() == 0) {
                ArrayList titleDetails = cta.getTitleDetails();
                String title = (titleDetails == null || (titleDetail = (TitleDetail) CollectionsKt.firstOrNull((List) titleDetails)) == null) ? null : titleDetail.getTitle();
                if (title == null || title.length() == 0) {
                }
            }
            arrayList.add(obj);
        }
        return CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, new Function1() { // from class: net.one97.paytm.postpaymentsdk.util.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return O5Z56VT6.rxiMtKDl((CTA) obj2);
            }
        }, 31, null);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.List] */
    public final Function0 f4bPf(List source) {
        Intrinsics.checkNotNullParameter(source, "source");
        final List list = SequencesKt.toList(SequencesKt.filter(SequencesKt.map(CollectionsKt.asSequence(source), new Function1() { // from class: net.one97.paytm.postpaymentsdk.util.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return O5Z56VT6.myMyVU((String) obj);
            }
        }), new Function1() { // from class: net.one97.paytm.postpaymentsdk.util.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(O5Z56VT6.sgXstV((String) obj));
            }
        }));
        if (list.isEmpty()) {
            return N1vNRFSd.njNibPNp;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CollectionsKt.shuffled(list);
        final Ref.IntRef intRef = new Ref.IntRef();
        return new Function0() { // from class: net.one97.paytm.postpaymentsdk.util.NUIvmoc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return O5Z56VT6.ydGaB1bU(objectRef, intRef, list);
            }
        };
    }

    public final int fDw2PHn(TimeLineNodeStatus timeLineNodeStatus) {
        int i10 = timeLineNodeStatus == null ? -1 : LNd998w.eszJ2B0a[timeLineNodeStatus.ordinal()];
        if (i10 == 1) {
            return Sk.LNd998w.ic_upi_checkmark_circle_blue;
        }
        if (i10 == 2) {
            return Sk.LNd998w.ic_pps_timeline_status_failed;
        }
        if (i10 != 3) {
            return i10 != 4 ? Sk.LNd998w.ic_pps_timeline_pending : Sk.LNd998w.ic_pps_timeline_future;
        }
        return Sk.LNd998w.ic_pps_timeline_pending;
    }

    public final float fIz14cTt(float f10) {
        return f10 * Resources.getSystem().getDisplayMetrics().density;
    }

    public final String fJF5ikJ(Context context, String stringKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stringKey, "stringKey");
        String strFDw2PHn = p497q7.Lx1jI.fDw2PHn(context);
        Intrinsics.checkNotNullExpressionValue(strFDw2PHn, "getPackageName(...)");
        int identifier = context.getResources().getIdentifier(stringKey, "string", strFDw2PHn);
        if (identifier == 0) {
            return e0iijGfH(context, stringKey);
        }
        String string = context.getString(identifier);
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final void fk0tr(View view, long j10) {
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "scaleX", 0.0f).setDuration(j10);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "scaleY", 0.0f).setDuration(j10);
        Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(duration, duration2);
        animatorSet.start();
    }

    public final PaymentBreakupCard fxjjp3L(Map map) {
        Object objM429constructorimpl;
        if (map == null || map.isEmpty()) {
            return null;
        }
        try {
            Gson gson = new Gson();
            JsonObject jsonObject = new JsonObject();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    jsonObject.add(str, null);
                } else if (value instanceof String) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(JsonParser.parseString((String) value));
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (Result.m435isFailureimpl(objM429constructorimpl)) {
                        objM429constructorimpl = null;
                    }
                    JsonElement jsonElement = (JsonElement) objM429constructorimpl;
                    if (jsonElement == null || !(jsonElement.isJsonObject() || jsonElement.isJsonArray())) {
                        jsonObject.addProperty(str, (String) value);
                    } else {
                        jsonObject.add(str, jsonElement);
                    }
                } else {
                    jsonObject.add(str, gson.toJsonTree(value));
                }
            }
            return (PaymentBreakupCard) new Gson().newBuilder().registerTypeAdapter(PaymentBreakupTone.class, new PaymentBreakupToneTypeAdapter()).create().fromJson((JsonElement) jsonObject, PaymentBreakupCard.class);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final String g6RGH0(Context context, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Wk.MY3jR mY3jR = Wk.MY3jR.eszJ2B0a;
        if (!mY3jR.e13FQ6()) {
            return "";
        }
        String strQCP0O = mY3jR.qCP0O();
        if (z11) {
            String string = context.getString(Sk.GU39Hcg.pps_share_link_text_gv, strQCP0O, mY3jR.oFBLnx7());
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (mY3jR.pfHToxF(context)) {
            String string2 = context.getString(Sk.GU39Hcg.pps_share_segment_one_v2, mY3jR.supclA());
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (mY3jR.o2Yc6s8(context)) {
            String string3 = context.getString(Sk.GU39Hcg.pps_share_segment_two_v2, mY3jR.cn2fu());
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        if (z10) {
            String string4 = context.getString(Sk.GU39Hcg.pps_share_link_text, strQCP0O, mY3jR.zlPyDfl());
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        String string5 = context.getString(Sk.GU39Hcg.pps_share_segment_default_v2, mY3jR.gbFHS2());
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return string5;
    }

    public final String gGesuy64(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentAnalyticsDataModel analyticsDataModel;
        if (postPaymentTransactionUIDataModel == null || (analyticsDataModel = postPaymentTransactionUIDataModel.getAnalyticsDataModel()) == null) {
            return null;
        }
        return analyticsDataModel.getLabel5AsPassed();
    }

    public final void gOqrBax(String amount, Context context, TextView textView) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(context, "context");
        if (textView == null) {
            return;
        }
        textView.setTypeface(null, 0);
        String string = context.getString(Sk.GU39Hcg.rupees_with_amount, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int length = StringsKt.startsWith$default(amount, string, false, 2, (Object) null) ? string.length() : 0;
        if (length == 0) {
            hOK23P5(amount, context, null, textView, true);
        } else {
            textView.setText(sMxPLer(context, amount, length), TextView.BufferType.SPANNABLE);
        }
    }

    public final Integer gUh8W(Context context, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (num != null && num.intValue() > 0) {
            try {
                if (Intrinsics.areEqual(context.getResources().getResourceTypeName(num.intValue()), "drawable")) {
                    return num;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final SpannableString gbFHS2(Context context, int i10, String boldPart) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(boldPart, "boldPart");
        Typeface typefaceOZ7qYn = z6zhp7pd.GU39Hcg.oZ7qYn(context, Kc.XbU7b.inter_bold);
        Typeface typefaceOZ7qYn2 = z6zhp7pd.GU39Hcg.oZ7qYn(context, Kc.XbU7b.inter_regular);
        String string = context.getString(i10, boldPart);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, boldPart, 0, false, 6, (Object) null);
        int length = string.length();
        if (typefaceOZ7qYn2 != null) {
            spannableString.setSpan(new CustomTypefaceSpan(typefaceOZ7qYn2), 0, string.length(), 33);
        }
        if (iIndexOf$default >= 0 && typefaceOZ7qYn != null) {
            spannableString.setSpan(new CustomTypefaceSpan(typefaceOZ7qYn), iIndexOf$default, length, 33);
        }
        return spannableString;
    }

    public final String getDateFromMiliSeconds(Long l10, String str) {
        try {
            Calendar calendar = Calendar.getInstance();
            Intrinsics.checkNotNull(l10);
            calendar.setTimeInMillis(l10.longValue());
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
            DateFormatSymbols dateFormatSymbols = new DateFormatSymbols();
            dateFormatSymbols.setAmPmStrings(new String[]{"AM", "PM"});
            simpleDateFormat.setDateFormatSymbols(dateFormatSymbols);
            return simpleDateFormat.format(calendar.getTime());
        } catch (Exception e10) {
            e10.getMessage();
            return "";
        }
    }

    public final String getPPSScreenName(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isPrimaryRevampFeatureApplicable(context)) {
            return "mt_post_txn_screen_sdk_clean_version";
        }
        return isSuccessScreenRevampFeatureApplicable(context) ? "new_mt_post_txn_screen_sdk" : "mt_post_txn_screen_sdk";
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    public final String getSubscriptionLogoUrl(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        ArrayList itemList;
        Object next;
        PostPaymentMandateItemList postPaymentMandateItemList;
        String defaultLogo;
        String logo;
        if (postPaymentTransactionUIDataModel != null) {
            try {
                PostPaymentMandateInfoDataModel mandateInfo = postPaymentTransactionUIDataModel.getMandateInfo();
                if (mandateInfo == null || (itemList = mandateInfo.getItemList()) == null) {
                    postPaymentMandateItemList = null;
                } else {
                    Iterator it2 = itemList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String title = ((PostPaymentMandateItemList) next).getTitle();
                        if (title != null && StringsKt.equals(title, "Subscription:", true)) {
                            break;
                        }
                    }
                    postPaymentMandateItemList = (PostPaymentMandateItemList) next;
                }
                if (postPaymentMandateItemList == null && (logo = postPaymentMandateItemList.getLogo()) != null && !StringsKt.isBlank(logo)) {
                    return postPaymentMandateItemList.getLogo();
                }
                if (postPaymentMandateItemList != null && (defaultLogo = postPaymentMandateItemList.getDefaultLogo()) != null && !StringsKt.isBlank(defaultLogo)) {
                    return postPaymentMandateItemList.getDefaultLogo();
                }
            } catch (Exception unused) {
            }
        } else {
            postPaymentMandateItemList = null;
            if (postPaymentMandateItemList == null) {
            }
            if (postPaymentMandateItemList != null) {
                return postPaymentMandateItemList.getDefaultLogo();
            }
        }
        return null;
    }

    public final String h50zL1N() {
        return Wk.MY3jR.eszJ2B0a.eTQUrp();
    }

    public final String hFmLjv(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return nyeBEo(context, h50zL1N());
    }

    public final void hOK23P5(String amount, Context context, String str, TextView textView, boolean z10) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(context, "context");
        if (textView != null) {
            textView.setTypeface(null, 0);
        }
        if (str != null && str.length() != 0) {
            String string = context.getResources().getString(Sk.GU39Hcg.rupees_with_amount);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strReplace$default = StringsKt.replace$default(amount, string, "", false, 4, (Object) null);
            SpannableString spannableString = new SpannableString(strReplace$default);
            int iCoerceAtMost = RangesKt.coerceAtMost(str != null ? str.length() : 0, strReplace$default.length());
            if (iCoerceAtMost > 0) {
                spannableString.setSpan(new SuperscriptSpan(), 0, iCoerceAtMost, 33);
                spannableString.setSpan(new AbsoluteSizeSpan(context.getResources().getDimensionPixelSize(Sk.RFQ3AA8.dimen_14sp)), 0, iCoerceAtMost, 33);
            }
            Pair pairRE2D9ww = rE2D9ww(strReplace$default);
            int iIntValue = ((Number) pairRE2D9ww.getSecond()).intValue();
            int iIntValue2 = ((Number) pairRE2D9ww.getFirst()).intValue();
            if (1 <= iIntValue2 && iIntValue2 < iIntValue && iCoerceAtMost <= ((Number) pairRE2D9ww.getFirst()).intValue()) {
                spannableString.setSpan(new StyleSpan(1), iCoerceAtMost, ((Number) pairRE2D9ww.getFirst()).intValue(), 33);
                spannableString.setSpan(new StyleSpan(0), ((Number) pairRE2D9ww.getFirst()).intValue(), ((Number) pairRE2D9ww.getSecond()).intValue(), 33);
            }
            if (textView != null) {
                textView.setText(spannableString, TextView.BufferType.SPANNABLE);
                return;
            }
            return;
        }
        Pair pairRE2D9ww2 = rE2D9ww(amount);
        int iIntValue3 = ((Number) pairRE2D9ww2.getSecond()).intValue();
        int iIntValue4 = ((Number) pairRE2D9ww2.getFirst()).intValue();
        if (1 > iIntValue4 || iIntValue4 >= iIntValue3) {
            if (((Number) pairRE2D9ww2.getFirst()).intValue() < 0) {
                SpannableString spannableString2 = new SpannableString(amount);
                spannableString2.setSpan(z10 ? new CustomTypefaceSpan(z6zhp7pd.GU39Hcg.oZ7qYn(context, Kc.XbU7b.inter_bold)) : new StyleSpan(1), 0, ((Number) pairRE2D9ww2.getSecond()).intValue(), 33);
                if (textView != null) {
                    textView.setText(spannableString2, TextView.BufferType.SPANNABLE);
                    return;
                }
                return;
            }
            return;
        }
        Typeface typefaceOZ7qYn = z6zhp7pd.GU39Hcg.oZ7qYn(context, Kc.XbU7b.inter);
        Typeface typefaceOZ7qYn2 = z6zhp7pd.GU39Hcg.oZ7qYn(context, Kc.XbU7b.inter_bold);
        SpannableString spannableString3 = new SpannableString(amount);
        spannableString3.setSpan(z10 ? new CustomTypefaceSpan(typefaceOZ7qYn2) : new StyleSpan(1), 0, ((Number) pairRE2D9ww2.getFirst()).intValue(), 33);
        spannableString3.setSpan(z10 ? new CustomTypefaceSpan(typefaceOZ7qYn) : new StyleSpan(0), ((Number) pairRE2D9ww2.getFirst()).intValue(), ((Number) pairRE2D9ww2.getSecond()).intValue(), 33);
        if (textView != null) {
            textView.setText(spannableString3, TextView.BufferType.SPANNABLE);
        }
    }

    public final Typeface hOufK(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Typeface typefaceCreate = Typeface.create(context.getString(Sk.GU39Hcg.font_family_sans_serif_light), 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
        return typefaceCreate;
    }

    public final boolean hdY4U1I() {
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        return ppsListener != null && ppsListener.getBooleanFromGTM("pps_sf_prefetch_enabled", true);
    }

    public final void hk3cm(ImageView iv, String str, TextView nameInitialTv, String str2, String str3, String str4, B7.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(nameInitialTv, "nameInitialTv");
        if ((str == null || StringsKt.isBlank(str)) && (str2 == null || StringsKt.isBlank(str2))) {
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            mY3jR.eszJ2B0a(iv);
            mY3jR.eszJ2B0a(nameInitialTv);
        } else {
            if (str == null || StringsKt.isBlank(str)) {
                lJEvO(iv, nameInitialTv, str2, str3, str4);
                return;
            }
            p236hl.MY3jR.eszJ2B0a.eszJ2B0a(nameInitialTv);
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = iv.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context), str, null, 2, null).oZ7qYn().gbFHS2(null, new HicDZW(iv, nameInitialTv, str2, str3, str4, rfq3aa8));
        }
    }

    public final String htsFy(String str) {
        String strIQPti = Wk.MY3jR.eszJ2B0a.iQPti();
        if (str == null || StringsKt.isBlank(str)) {
            return strIQPti;
        }
        uGNMI("deb_to_be_initiated_pps", str);
        return strIQPti + "&" + str;
    }

    public final boolean hykDcAq(PostPaymentTransactionUIDataModel uiDataModel) {
        TxnMeta txnMeta;
        TxnReferenceInfo txnReferenceInfo;
        Intrinsics.checkNotNullParameter(uiDataModel, "uiDataModel");
        String txnId = uiDataModel.getTxnId();
        ArrayList<TxnMeta> txnMeta2 = uiDataModel.getTxnMeta();
        return StringsKt.equals(txnId, (txnMeta2 == null || (txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta2)) == null || (txnReferenceInfo = txnMeta.getTxnReferenceInfo()) == null) ? null : txnReferenceInfo.getReferenceNo(), true);
    }

    public final void i8UtiT(Context context, String url, ImageView imageView, int i10, Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), url, null, 2, null).ivfTYNl(B7.AAnYcst.ALL).gbFHS2(null, new GU39Hcg(imageView, function0, i10));
    }

    public final boolean iH2Sq1o7(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Wk.MY3jR.eszJ2B0a.pv6OM(context);
    }

    public final boolean iQJlO(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) != TransactionStatus.SUCCESS) {
            return false;
        }
        return postPaymentTransactionUIDataModel.getTransactionType() == PPSTransactionType.CC_EMI || fxjjp3L(postPaymentTransactionUIDataModel.getPaymentBreakupCard()) != null;
    }

    public final int iQPti(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(-472806817);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-472806817, i11, -1, "net.one97.paytm.postpaymentsdk.util.PostPaymentUtils.getColor (PostPaymentUtils.kt:2181)");
        }
        int iJG8vLKI = jG8vLKI((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), i10);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return iJG8vLKI;
    }

    public final boolean iqeJCB(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        return j7Fl83(context, postPaymentTransactionUIDataModel) && yRR2N(context);
    }

    public final boolean isPrimaryCardRevampEnabled(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentMandateInfoDataModel mandateInfo;
        PostPaymentMandateInfoDataModel mandateInfo2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (qTUhfZ(postPaymentTransactionUIDataModel)) {
            return false;
        }
        if (!iQJlO(postPaymentTransactionUIDataModel)) {
            if (((postPaymentTransactionUIDataModel == null || (mandateInfo2 = postPaymentTransactionUIDataModel.getMandateInfo()) == null) ? null : mandateInfo2.getMandateSubType()) != null) {
                return false;
            }
            ArrayList itemList = (postPaymentTransactionUIDataModel == null || (mandateInfo = postPaymentTransactionUIDataModel.getMandateInfo()) == null) ? null : mandateInfo.getItemList();
            if (itemList != null && !itemList.isEmpty()) {
                return false;
            }
            String orderId = postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getOrderId() : null;
            if (orderId != null && !StringsKt.isBlank(orderId)) {
                return false;
            }
            if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) != TransactionStatus.SUCCESS || !isPrimaryRevampFeatureApplicable(context)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isPrimaryRevampFeatureApplicable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        return ppsListener != null && ppsListener.isFeatureApplicableForRollout(context, "pps_revamp_v2");
    }

    public final boolean isScratchCardFeatureApplicable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        return ppsListener != null && ppsListener.isFeatureApplicableForRollout(context, "pps_scratch_card");
    }

    public final boolean isScratchCardRevampEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (isSuccessScreenRevampFeatureApplicable(context) || isPrimaryRevampFeatureApplicable(context)) && isScratchCardFeatureApplicable(context);
    }

    public final boolean isSuccessScreenRevampEnabled(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentMandateInfoDataModel mandateInfo;
        PostPaymentMandateInfoDataModel mandateInfo2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (((postPaymentTransactionUIDataModel == null || (mandateInfo2 = postPaymentTransactionUIDataModel.getMandateInfo()) == null) ? null : mandateInfo2.getMandateSubType()) != null || qTUhfZ(postPaymentTransactionUIDataModel)) {
            return false;
        }
        ArrayList itemList = (postPaymentTransactionUIDataModel == null || (mandateInfo = postPaymentTransactionUIDataModel.getMandateInfo()) == null) ? null : mandateInfo.getItemList();
        if (itemList != null && !itemList.isEmpty()) {
            return false;
        }
        if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getIntTxnDetails() : null) != null) {
            return false;
        }
        String orderId = postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getOrderId() : null;
        if ((orderId == null || StringsKt.isBlank(orderId)) && isSuccessScreenRevampFeatureApplicable(context)) {
            return (postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) == TransactionStatus.SUCCESS;
        }
        return false;
    }

    public final boolean isSuccessScreenRevampFeatureApplicable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        return ppsListener != null && ppsListener.isFeatureApplicableForRollout(context, "pps_success_screen_revamp_v1");
    }

    public final RedirectToHomePageConfig ixFdeR() {
        RedirectToHomePageConfig redirectToHomePageConfig = (RedirectToHomePageConfig) new Gson().fromJson("{\"deeplink\":\"paytmmp://homepage_primary\",\"redirection_time\":900}", RedirectToHomePageConfig.class);
        Intrinsics.checkNotNull(redirectToHomePageConfig);
        return redirectToHomePageConfig;
    }

    public final boolean j7Fl83(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (postPaymentTransactionUIDataModel == null || !postPaymentTransactionUIDataModel.isUPILiteRiveExpEnabled() || lfkSI(context, postPaymentTransactionUIDataModel)) ? false : true;
    }

    public final void jAM6dcNA(TextView textView, TextView textView2) {
        ViewParent parent = textView.getParent();
        ConstraintLayout constraintLayout = parent instanceof ConstraintLayout ? (ConstraintLayout) parent : null;
        if (constraintLayout == null) {
            return;
        }
        Context context = textView.getContext();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(Sk.RFQ3AA8.pps_primary_card_revamp_amount_rupee_vertical_padding);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(Sk.RFQ3AA8.pps_primary_card_revamp_amount_rupee_spacing);
        textView.setPadding(0, 0, 0, 0);
        textView.setIncludeFontPadding(false);
        textView2.setIncludeFontPadding(false);
        rJCQt16(constraintLayout, textView2, textView, dimensionPixelSize, dimensionPixelSize2);
    }

    public final boolean jAMNa31d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        return ppsListener != null && ppsListener.isFeatureApplicableForRollout(context, "pps_prefetch_sf_pre_mpin");
    }

    public final int jG8vLKI(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public final void jNLC3lHE(String amount, Context context, String str, TextView textView, boolean z10) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(context, "context");
        if (textView == null) {
            return;
        }
        if (!z10) {
            aNB31q(textView);
            hOK23P5(amount, context, str, textView, true);
            return;
        }
        TextView textViewZnIff = znIff(textView);
        if (textViewZnIff != null) {
            n84TFkA9(amount, context, str, textViewZnIff, textView);
            return;
        }
        if (str == null || str.length() == 0) {
            gOqrBax(amount, context, textView);
            return;
        }
        String string = context.getResources().getString(Sk.GU39Hcg.rupees_with_amount);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strReplace$default = StringsKt.replace$default(amount, string, "", false, 4, (Object) null);
        String strYtuWpJ = ytuWpJ(StringsKt.trimStart((CharSequence) StringsKt.removePrefix(strReplace$default, (CharSequence) str)).toString(), context);
        if (StringsKt.isBlank(strYtuWpJ)) {
            strYtuWpJ = eszJ2B0a.ytuWpJ(strReplace$default, context);
        }
        SpannableString spannableString = new SpannableString(str + strYtuWpJ);
        int iApplyDimension = (int) TypedValue.applyDimension(2, eGN7m5(xh7Miikf(strYtuWpJ)).eszJ2B0a(), context.getResources().getDisplayMetrics());
        Typeface typefaceROicYIrx = rOicYIrx(context);
        if (typefaceROicYIrx != null) {
            spannableString.setSpan(new CustomTypefaceSpan(typefaceROicYIrx), 0, str.length(), 33);
        }
        spannableString.setSpan(new AbsoluteSizeSpan(iApplyDimension, false), 0, str.length(), 33);
        SpannableString spannableStringSMxPLer = sMxPLer(context, strYtuWpJ, 0);
        Iterator it2 = ArrayIteratorKt.iterator(spannableStringSMxPLer.getSpans(0, spannableStringSMxPLer.length(), Object.class));
        while (it2.hasNext()) {
            Object next = it2.next();
            spannableString.setSpan(next, spannableStringSMxPLer.getSpanStart(next) + str.length(), spannableStringSMxPLer.getSpanEnd(next) + str.length(), spannableStringSMxPLer.getSpanFlags(next));
        }
        textView.setTypeface(null, 0);
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    public final String jQ1un5PA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return nyeBEo(context, Wk.MY3jR.eszJ2B0a.kOOHmYh());
    }

    public final void jcL6PiUV(final Activity activity, final int i10, final View view, final int i11) {
        if (activity == null) {
            return;
        }
        try {
            activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.postpaymentsdk.util.Bv3FS
                @Override // java.lang.Runnable
                public final void run() {
                    O5Z56VT6.ahxwvx7(activity, i10, view, i11);
                }
            });
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final String jwHWK(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentAnalyticsDataModel analyticsDataModel;
        if (postPaymentTransactionUIDataModel == null || (analyticsDataModel = postPaymentTransactionUIDataModel.getAnalyticsDataModel()) == null) {
            return null;
        }
        return analyticsDataModel.getLabel6AsPassed();
    }

    public final String k1RnCK1W(PostPaymentCTATheme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        int i10 = LNd998w.eLbhX59K[theme.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? "secondary_cta_clicked" : "tertiary_cta_clicked";
        }
        return "primary_cta_clicked";
    }

    public final boolean k3b39g5(String str) {
        int iIndexOf$default;
        String strYRhi0ouT = yRhi0ouT(str);
        if (strYRhi0ouT != null && (iIndexOf$default = StringsKt.indexOf$default((CharSequence) strYRhi0ouT, '.', 0, false, 6, (Object) null)) >= 0 && iIndexOf$default < strYRhi0ouT.length() - 1) {
            String strSubstring = strYRhi0ouT.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (StringsKt.trimEnd(strSubstring, '0').length() > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001f A[Catch: Exception -> 0x001d, TryCatch #0 {Exception -> 0x001d, blocks: (B:4:0x0004, B:6:0x000c, B:11:0x0018, B:15:0x0025, B:14:0x001f), top: B:19:0x0004 }] */
    public final double k85yoboL(Long l10, Long l11) {
        long jIvfTYNl;
        if (l10 != null) {
            try {
                long jLongValue = l10.longValue();
                if (l11 == null) {
                    jIvfTYNl = ZQB7k.eszJ2B0a.ivfTYNl();
                } else {
                    if (l11.longValue() <= 0) {
                        l11 = null;
                    }
                    if (l11 != null) {
                        jIvfTYNl = l11.longValue();
                    } else {
                        jIvfTYNl = ZQB7k.eszJ2B0a.ivfTYNl();
                    }
                }
                return new BigDecimal(RangesKt.coerceAtLeast(jIvfTYNl - jLongValue, 0L) / 1000.0d).setScale(2, RoundingMode.HALF_UP).doubleValue();
            } catch (Exception e10) {
                e10.getLocalizedMessage();
            }
        }
        return 0.0d;
    }

    public final void kHUok5hr(Context context, ShareToWhatsAppModel dataModel) throws wndzh.MY3jR {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        try {
            p297jl.XbU7b.eszJ2B0a.zPJpxWz(dataModel);
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.setAction("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.STREAM", dataModel.getBitmapUri());
            intent.putExtra("android.intent.extra.TEXT", dataModel.getShareableMsg());
            intent.putExtra("jid", "91" + dataModel.getUserDetails().getPhone() + "@s.whatsapp.net");
            intent.setPackage("com.whatsapp");
            context.startActivity(intent);
        } catch (Exception e10) {
            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "openDirectWhatsAppChatForUser() Exception = " + e10.getMessage(), null, null, null, 48, null);
        }
    }

    public final AAnYcst kYt7w(int i10) {
        float f10;
        float f11;
        if (i10 <= 3) {
            f10 = 65.0f;
        } else if (i10 == 4) {
            f10 = 60.0f;
        } else {
            f10 = i10 == 5 ? 55.0f : 45.0f;
        }
        if (f10 == 65.0f || f10 == 60.0f) {
            f11 = 74.0f;
        } else {
            f11 = f10 == 55.0f ? 64.0f : 54.0f;
        }
        return new AAnYcst(f10, 36.0f, 36.0f, f11, 0.0f, 16, null);
    }

    public final boolean ksKCnVS(Context context) throws wndzh.MY3jR {
        Intrinsics.checkNotNullParameter(context, "context");
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        if (rfq3aa8.osx7Pl0E()) {
            return rfq3aa8.ivfTYNl(context);
        }
        net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "isRiveAnimSupported:returned false", null, null, null, 48, null);
        return false;
    }

    public final CJRCommonNetworkCall.VerticalId kuaYnerb(PostPaymentSourceVertical postPaymentSourceVertical) {
        return postPaymentSourceVertical == PostPaymentSourceVertical.P2P ? CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER : CJRCommonNetworkCall.VerticalId.OFFLINE_PAYMENTS;
    }

    public final Jg4Z0Io9 kwniG(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isPrimaryCardRevampEnabled(context, postPaymentTransactionUIDataModel)) {
            return Jg4Z0Io9.Revamp;
        }
        return isSuccessScreenRevampEnabled(context, postPaymentTransactionUIDataModel) ? Jg4Z0Io9.V2 : Jg4Z0Io9.V1;
    }

    public final Pair lAA5v0F(String rawReference, String defaultPrefix) {
        Intrinsics.checkNotNullParameter(rawReference, "rawReference");
        Intrinsics.checkNotNullParameter(defaultPrefix, "defaultPrefix");
        String string = StringsKt.trim((CharSequence) rawReference).toString();
        if (string.length() == 0) {
            return null;
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, ':', 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            return TuplesKt.to(defaultPrefix, string);
        }
        int i10 = iIndexOf$default + 1;
        String strSubstring = string.substring(0, i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String string2 = StringsKt.trimEnd((CharSequence) strSubstring).toString();
        String strSubstring2 = string.substring(i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String string3 = StringsKt.trim((CharSequence) strSubstring2).toString();
        if (string3.length() == 0) {
            return null;
        }
        return TuplesKt.to(string2, string3);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0070  */
    public final void lJEvO(ImageView iv, TextView nameInitialTv, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(nameInitialTv, "nameInitialTv");
        Resources resources = iv.getResources();
        int i10 = Sk.RFQ3AA8.dimen_64dp;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(MathKt.roundToInt(resources.getDimension(i10)), MathKt.roundToInt(iv.getResources().getDimension(i10)), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        String string = str2 != null ? StringsKt.trim((CharSequence) str2).toString() : null;
        if (string != null && !StringsKt.isBlank(string)) {
            String string2 = str3 != null ? StringsKt.trim((CharSequence) str3).toString() : null;
            if (string2 != null && !StringsKt.isBlank(string2)) {
                canvas.drawColor(Color.parseColor(str2));
                nameInitialTv.setTextColor(Color.parseColor(str3));
            } else if (str != null) {
                Pair pairZDWsfFRp = Yc.W7Cnq5.zDWsfFRp(str);
                canvas.drawColor(((Number) pairZDWsfFRp.getFirst()).intValue());
                nameInitialTv.setTextColor(((Number) pairZDWsfFRp.getSecond()).intValue());
            }
        } else if (str != null) {
            Pair pairZDWsfFRp2 = Yc.W7Cnq5.zDWsfFRp(str);
            canvas.drawColor(((Number) pairZDWsfFRp2.getFirst()).intValue());
            nameInitialTv.setTextColor(((Number) pairZDWsfFRp2.getSecond()).intValue());
        }
        kvnq9ju.LNd998w lNd998wEszJ2B0a = kvnq9ju.N1vNRFSd.eszJ2B0a(iv.getResources(), bitmapCreateBitmap);
        Intrinsics.checkNotNullExpressionValue(lNd998wEszJ2B0a, "create(...)");
        lNd998wEszJ2B0a.ivfTYNl(true);
        iv.setImageDrawable(lNd998wEszJ2B0a);
        p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
        mY3jR.qLLw0g(iv);
        mY3jR.qLLw0g(nameInitialTv);
        nameInitialTv.setText(p497q7.Lx1jI.yeAakhkZ(mY3jR.rJCQt16(str)));
        nameInitialTv.setElevation(iv.getContext().getResources().getDimension(Sk.RFQ3AA8.dimen_8dp));
    }

    public final long lLajV96G(String str) {
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return System.currentTimeMillis();
        }
        Long longOrNull = StringsKt.toLongOrNull(string);
        if (longOrNull != null) {
            return longOrNull.longValue();
        }
        for (String str2 : aXYSYCVY) {
            Long lZY0gbzI = zY0gbzI(string, str2);
            if (lZY0gbzI != null) {
                return lZY0gbzI.longValue();
            }
        }
        return System.currentTimeMillis();
    }

    public final void lRish(Context context, LottieAnimationView lottieAnimView, PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lottieAnimView, "lottieAnimView");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new Bv3FS(context, lottieAnimView, postPaymentAnalyticsViewModel, postPaymentTransactionUIDataModel, null), 3, null);
    }

    public final boolean leZeY(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        String string;
        String currency;
        String string2;
        String amountInForeignCurrency;
        String str = null;
        if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getIntTxnDetails() : null) != null) {
            return true;
        }
        if (postPaymentTransactionUIDataModel == null || (amountInForeignCurrency = postPaymentTransactionUIDataModel.getAmountInForeignCurrency()) == null || (string = StringsKt.trim((CharSequence) amountInForeignCurrency).toString()) == null || string.length() <= 0) {
            string = null;
        }
        if (postPaymentTransactionUIDataModel != null && (currency = postPaymentTransactionUIDataModel.getCurrency()) != null && (string2 = StringsKt.trim((CharSequence) currency).toString()) != null && string2.length() > 0) {
            str = string2;
        }
        return (string == null || str == null) ? false : true;
    }

    public final boolean lfkSI(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        return leZeY(postPaymentTransactionUIDataModel) && !isPrimaryRevampFeatureApplicable(context);
    }

    public final com.google.android.material.bottomsheet.RFQ3AA8 loadBottomSheetFragment(PostPaymentTransactionUIDataModel ppsModel, String str, String str2, FragmentManager fragmentManager, boolean z10) {
        Intrinsics.checkNotNullParameter(ppsModel, "ppsModel");
        if (fragmentManager == null) {
            return null;
        }
        Fragment fragmentIQPti = fragmentManager.iQPti(str);
        if (fragmentIQPti != null && fragmentIQPti.isAdded()) {
            return null;
        }
        ArrayList<TxnMeta> txnMeta = ppsModel.getTxnMeta();
        net.one97.paytm.postpaymentsdk.view.fragments.XbU7b xbU7bEszJ2B0a = txnMeta != null ? net.one97.paytm.postpaymentsdk.view.fragments.XbU7b.INSTANCE.eszJ2B0a(str2, txnMeta, z10, ppsModel) : null;
        if (xbU7bEszJ2B0a != null) {
            fragmentManager.rtsRj().ivfTYNl(xbU7bEszJ2B0a, str).qLLw0g();
        }
        return xbU7bEszJ2B0a;
    }

    public final void loadPostTxnFragment(Context context, int i10, String str, FragmentManager fragmentManager, boolean z10) {
        if (fragmentManager == null) {
            return;
        }
        Fragment fragmentIQPti = fragmentManager.iQPti(str);
        if ((fragmentIQPti == null || !fragmentIQPti.isAdded()) && context != null) {
            UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            if (z10) {
                uvR31TdRtsRj.sMxPLer(Sk.MY3jR.slide_up, Sk.MY3jR.fade_out);
            } else {
                int i11 = Sk.MY3jR.fade_in;
                int i12 = Sk.MY3jR.fade_out;
                uvR31TdRtsRj.c1pvtY(i11, i12, i11, i12);
            }
            uvR31TdRtsRj.eLbhX59K(i10, Db8eU7XV.pJRO5.eszJ2B0a(z10), str).oZ7qYn(str).qLLw0g();
        }
    }

    public final void loadPostTxnFragmentWithArguments(Context context, int i10, String str, FragmentManager fragmentManager, PostPaymentTransactionUIDataModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (fragmentManager == null) {
            return;
        }
        Fragment fragmentIQPti = fragmentManager.iQPti(str);
        if ((fragmentIQPti == null || !fragmentIQPti.isAdded()) && context != null) {
            fragmentManager.rtsRj().n84TFkA9(i10, Db8eU7XV.pJRO5.aXYSYCVY(model), str).oZ7qYn(str).qLLw0g();
        }
    }

    public final void loadSubscriptionLogoIntoView(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, ImageView imageView, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (imageView == null) {
            return;
        }
        String subscriptionLogoUrl = getSubscriptionLogoUrl(postPaymentTransactionUIDataModel);
        if (subscriptionLogoUrl != null && !StringsKt.isBlank(subscriptionLogoUrl)) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), subscriptionLogoUrl, null, 2, null).gbFHS2(null, new JQAVH(imageView, i10));
        } else {
            imageView.setImageResource(i10);
            p236hl.MY3jR.eszJ2B0a.qLLw0g(imageView);
        }
    }

    public final String m7KrVcu(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentAnalyticsDataModel analyticsDataModel;
        PaymentInstrumentTypes ppsPaymnetInstrumentType;
        TransactionStatus txnStatus;
        return "UiDataModel : source = " + (postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getSource() : null) + " txnId = " + (postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnId() : null) + "  orderId =" + (postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getOrderId() : null) + " txnStatus = " + ((postPaymentTransactionUIDataModel == null || (txnStatus = postPaymentTransactionUIDataModel.getTxnStatus()) == null) ? null : txnStatus.name()) + " pspname = " + (postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getPspName() : null) + " ppsPaymnetInstrumentType =" + ((postPaymentTransactionUIDataModel == null || (ppsPaymnetInstrumentType = postPaymentTransactionUIDataModel.getPpsPaymnetInstrumentType()) == null) ? null : ppsPaymnetInstrumentType.name()) + " labelErrorCode =" + ((postPaymentTransactionUIDataModel == null || (analyticsDataModel = postPaymentTransactionUIDataModel.getAnalyticsDataModel()) == null) ? null : analyticsDataModel.getLabelErrorCode()) + " timeStamp=" + (postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTimeStamp() : null) + " ";
    }

    public final float m8rcW6(float f10) {
        return f10 / Resources.getSystem().getDisplayMetrics().density;
    }

    public final SpannableString mK94T(Context context, String amount, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(amount, "amount");
        SpannableString spannableString = new SpannableString(amount);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) amount, '.', 0, false, 6, (Object) null);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(Sk.RFQ3AA8.pps_share_receipt_amount_rupee_text_size);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(Sk.RFQ3AA8.pps_share_receipt_amount_value_text_size);
        if (i10 > 0) {
            spannableString.setSpan(new StyleSpan(0), 0, i10, 33);
            spannableString.setSpan(new AbsoluteSizeSpan(dimensionPixelSize, false), 0, i10, 33);
        }
        if (iIndexOf$default > i10) {
            spannableString.setSpan(new StyleSpan(1), i10, iIndexOf$default, 33);
            spannableString.setSpan(new AbsoluteSizeSpan(dimensionPixelSize2, false), i10, iIndexOf$default, 33);
            spannableString.setSpan(new StyleSpan(0), iIndexOf$default, amount.length(), 33);
            spannableString.setSpan(new AbsoluteSizeSpan(dimensionPixelSize2, false), iIndexOf$default, amount.length(), 33);
            return spannableString;
        }
        if (iIndexOf$default == i10) {
            spannableString.setSpan(new StyleSpan(0), i10, amount.length(), 33);
            spannableString.setSpan(new AbsoluteSizeSpan(dimensionPixelSize2, false), i10, amount.length(), 33);
            return spannableString;
        }
        if (i10 < amount.length()) {
            spannableString.setSpan(new StyleSpan(1), i10, amount.length(), 33);
            spannableString.setSpan(new AbsoluteSizeSpan(dimensionPixelSize2, false), i10, amount.length(), 33);
        }
        return spannableString;
    }

    public final void mO2eijT(Context context, Throwable th2, String str) throws wndzh.MY3jR {
        th2.getMessage();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new Lx1jI(context, str, null), 3, null);
        net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Sticky Primary Card View:: startSuccessAnim() :: exception : " + th2.getMessage(), null, null, null, 48, null);
    }

    public final void mTWLV(TextView textView, int i10) {
        if (textView == null) {
            return;
        }
        textView.setTextColor(i10);
        TextView textViewRrOpSI = rrOpSI(textView);
        if (textViewRrOpSI != null) {
            textViewRrOpSI.setTextColor(i10);
        }
    }

    public final boolean mdZSo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Wk.MY3jR.eszJ2B0a.pwNLHN6(context);
    }

    public final void mnnFu(final TextView textView, final Drawable drawable) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (drawable == null) {
            textView.setCompoundDrawables(null, null, null, null);
        } else {
            textView.post(new Runnable() { // from class: net.one97.paytm.postpaymentsdk.util.HicDZW
                @Override // java.lang.Runnable
                public final void run() {
                    O5Z56VT6.mbqfW(textView, drawable);
                }
            });
        }
    }

    public final boolean mtvoSHYx(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long jEszJ2B0a = net.one97.paytm.postpaymentsdk.util.LNd998w.eszJ2B0a.eszJ2B0a(context);
        if (jEszJ2B0a == 0) {
            return true;
        }
        int iRjljd6i = Wk.MY3jR.eszJ2B0a.rjljd6i();
        return sVizei(System.currentTimeMillis() - jEszJ2B0a) >= ((long) iRjljd6i) || iRjljd6i == 0;
    }

    public final boolean n40GqHTQ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return StringsKt.startsWith$default(str, "paytmmp://", false, 2, (Object) null) || StringsKt.startsWith$default(str, "http", false, 2, (Object) null) || StringsKt.startsWith$default(str, "www", false, 2, (Object) null);
    }

    public final void n84TFkA9(String rawAmount, Context context, String str, TextView currencyTv, TextView amountTv) {
        String strYtuWpJ;
        Intrinsics.checkNotNullParameter(rawAmount, "rawAmount");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currencyTv, "currencyTv");
        Intrinsics.checkNotNullParameter(amountTv, "amountTv");
        if (str == null || str.length() == 0) {
            strYtuWpJ = ytuWpJ(rawAmount, context);
        } else {
            String string = context.getResources().getString(Sk.GU39Hcg.rupees_with_amount);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strReplace$default = StringsKt.replace$default(rawAmount, string, "", false, 4, (Object) null);
            strYtuWpJ = ytuWpJ(StringsKt.trimStart((CharSequence) StringsKt.removePrefix(strReplace$default, (CharSequence) str)).toString(), context);
            if (StringsKt.isBlank(strYtuWpJ)) {
                strYtuWpJ = eszJ2B0a.ytuWpJ(strReplace$default, context);
            }
        }
        AAnYcst aAnYcstEGN7m5 = eGN7m5(xh7Miikf(strYtuWpJ));
        boolean z10 = str == null || str.length() == 0;
        if (z10) {
            str = context.getString(Sk.GU39Hcg.rupees_with_amount, "");
            Intrinsics.checkNotNull(str);
        }
        float fEszJ2B0a = !z10 ? aAnYcstEGN7m5.eszJ2B0a() : aAnYcstEGN7m5.zDWsfFRp();
        currencyTv.setVisibility(0);
        currencyTv.setIncludeFontPadding(false);
        currencyTv.setText(str);
        currencyTv.setTypeface(!z10 ? rOicYIrx(context) : hOufK(context));
        currencyTv.setTextSize(2, fEszJ2B0a);
        currencyTv.setTextColor(amountTv.getCurrentTextColor());
        currencyTv.setTranslationY((aAnYcstEGN7m5.eLbhX59K() - fEszJ2B0a) * 0.242f * context.getResources().getDisplayMetrics().density);
        amountTv.setIncludeFontPadding(false);
        bzHsCEa(strYtuWpJ, context, amountTv);
    }

    public final Drawable nCkWf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, Kc.N1vNRFSd.whatsapp);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(Sk.RFQ3AA8.dimen_16dp);
        if (drawableOsx7Pl0E != null) {
            drawableOsx7Pl0E.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        }
        return drawableOsx7Pl0E;
    }

    public final void nTsRtF9(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, boolean z10, ImageView imageView) {
        ArrayList<String> bottomLogos;
        ArrayList<String> bottomLogos2;
        ArrayList<String> bottomLogos3;
        String poweredByLogoUrl;
        String poweredByLogoUrl2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (postPaymentTransactionUIDataModel != null && (poweredByLogoUrl = postPaymentTransactionUIDataModel.getPoweredByLogoUrl()) != null && (!StringsKt.isBlank(poweredByLogoUrl))) {
            if (postPaymentTransactionUIDataModel == null || (poweredByLogoUrl2 = postPaymentTransactionUIDataModel.getPoweredByLogoUrl()) == null) {
                return;
            }
            eszJ2B0a.vY04b(context, poweredByLogoUrl2, imageView);
            return;
        }
        if (postPaymentTransactionUIDataModel != null && (bottomLogos3 = postPaymentTransactionUIDataModel.getBottomLogos()) != null && bottomLogos3.contains("UPI_AUTOPAY")) {
            rJZoEBN(context, postPaymentTransactionUIDataModel, PostPaymentBottomLogoType.UPI_AUTOPAY, imageView, z10);
            return;
        }
        if (postPaymentTransactionUIDataModel != null && (bottomLogos2 = postPaymentTransactionUIDataModel.getBottomLogos()) != null && bottomLogos2.contains("UPI")) {
            rJZoEBN(context, postPaymentTransactionUIDataModel, PostPaymentBottomLogoType.UPI, imageView, z10);
            return;
        }
        if (postPaymentTransactionUIDataModel != null && (bottomLogos = postPaymentTransactionUIDataModel.getBottomLogos()) != null && bottomLogos.contains("UPI_RUPAY")) {
            rJZoEBN(context, postPaymentTransactionUIDataModel, PostPaymentBottomLogoType.UPI_RUPAY, imageView, z10);
        } else if (imageView != null) {
            p236hl.MY3jR.eszJ2B0a.eszJ2B0a(imageView);
        }
    }

    public final Drawable nZaGFW(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, Sk.LNd998w.ic_whatsapp_white);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(Sk.RFQ3AA8.dimen_16dp);
        if (drawableOsx7Pl0E != null) {
            drawableOsx7Pl0E.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        }
        return drawableOsx7Pl0E;
    }

    public final SpannableString nuVNgEgU(CharSequence text, Drawable drawable, int i10) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        String string = text.toString();
        String string2 = StringsKt.trim((CharSequence) string).toString();
        SpannableString spannableString = new SpannableString(string2 + "  ");
        if ((text instanceof Spanned) && string2.length() > 0) {
            int iCoerceAtLeast = RangesKt.coerceAtLeast(StringsKt.indexOf$default((CharSequence) string, string2, 0, false, 6, (Object) null), 0);
            TextUtils.copySpansFrom((Spanned) text, iCoerceAtLeast, RangesKt.coerceAtMost(string2.length() + iCoerceAtLeast, text.length()), null, spannableString, 0);
        }
        drawable.setBounds(0, 0, i10, i10);
        int lastIndex = StringsKt.getLastIndex(spannableString);
        spannableString.setSpan(new ImageSpan(drawable, 0), lastIndex, lastIndex + 1, 17);
        return spannableString;
    }

    public final String nyeBEo(Context context, String baseUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        return p497q7.Lx1jI.oZ7qYn(context, p497q7.Lx1jI.aXYSYCVY(context, baseUrl)) + "&child_site_id=" + p497q7.LNd998w.uYRSwDm() + "&site_id=" + p497q7.LNd998w.fIz14cTt();
    }

    public final PoweredByBottomLogos o2Yc6s8(PostPaymentBottomLogoType bottomLogoType) {
        Intrinsics.checkNotNullParameter(bottomLogoType, "bottomLogoType");
        int i10 = LNd998w.zDWsfFRp[bottomLogoType.ordinal()];
        if (i10 == 1) {
            return PoweredByBottomLogos.UPI_AUTOPAY;
        }
        if (i10 != 2) {
            return i10 != 3 ? PoweredByBottomLogos.UPI : PoweredByBottomLogos.UPI_RUPAY;
        }
        return PoweredByBottomLogos.UPI;
    }

    public final void o8XBpFs(Context ctx, String str, int i10, PostPaymentTransactionUIDataModel dataModel) {
        String str2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        if (Intrinsics.areEqual(str, "cancel_button_tag")) {
            str2 = "3_dot_menu_SF_close";
        } else {
            str2 = PostPaymentConstants.SF_THREE_DOT_MENU_OPTION_PREFIX + (i10 + 1);
        }
        new AnalyticsEventBuilder("SFPPSMenuFragment: Menu item clicked - " + str2).action(str2).screenName(yeAakhkZ(ctx, dataModel)).verticalId(PostPaymentConstants.INSTANCE.getVerticalName(dataModel.getSource())).category(cNOKsX(dataModel)).label(1, tV9jQB5(dataModel)).label(2, xAepMXB(dataModel)).label(3, sxIF4R1(dataModel)).label(4, xtDvlagA(dataModel)).label(5, asrpyB(dataModel)).label(9, dataModel.getTxnId()).send(ctx);
    }

    public final Bitmap oFBLnx7(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        if (v10.getMeasuredWidth() <= 0 || v10.getMeasuredHeight() <= 0) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            v10.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        }
        if (v10.getMeasuredWidth() > 0 && v10.getMeasuredHeight() > 0) {
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(v10.getMeasuredWidth(), v10.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(p205gl.O5Z56VT6.qCP0O());
                v10.layout(0, 0, v10.getMeasuredWidth(), v10.getMeasuredHeight());
                v10.draw(canvas);
                return bitmapCreateBitmap;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public final String oG3PNj(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentAnalyticsDataModel analyticsDataModel;
        if (postPaymentTransactionUIDataModel == null || (analyticsDataModel = postPaymentTransactionUIDataModel.getAnalyticsDataModel()) == null) {
            return null;
        }
        return analyticsDataModel.getLabel4AsPassed();
    }

    public final void oqgjooY(String rawAmount, Context context, TextView textView) {
        Intrinsics.checkNotNullParameter(rawAmount, "rawAmount");
        Intrinsics.checkNotNullParameter(context, "context");
        if (textView == null) {
            return;
        }
        textView.setTypeface(null, 0);
        textView.setText(mK94T(context, ytuWpJ(rawAmount, context), 0), TextView.BufferType.SPANNABLE);
    }

    public final boolean owktvLvb(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Wk.MY3jR.eszJ2B0a.gGesuy64(context);
    }

    public final Spanned pGHyP(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Spanned spannedFromHtml = Html.fromHtml(text, 63);
        Intrinsics.checkNotNull(spannedFromHtml);
        return spannedFromHtml;
    }

    public final String pIeOLUO0(int i10) {
        if (i10 == 0) {
            return "primary_left_clicked";
        }
        if (i10 != 1) {
            return i10 != 2 ? "" : "primary_right_clicked";
        }
        return "primary_center_clicked";
    }

    public final boolean pRC4y(Context context, PaytmRiveAnimationView paytmRiveAnimationView, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) throws wndzh.MY3jR {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (!rFPiQv6(context, postPaymentTransactionUIDataModel) || !ksKCnVS(context)) {
                return false;
            }
            boolean zOZ7qYn = p266il.MY3jR.eszJ2B0a.oZ7qYn(context, yRR2N(context));
            if (paytmRiveAnimationView != null) {
                paytmRiveAnimationView.isPlaying();
            }
            return zOZ7qYn;
        } catch (Exception e10) {
            e10.getLocalizedMessage();
            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Error while checking UPI Rive success state eligibility: " + e10.getLocalizedMessage(), null, null, null, 48, null);
            return false;
        }
    }

    public final String pXVfQS(TxnMeta txnMeta, boolean z10) {
        String note;
        String string;
        if (!Wk.MY3jR.eszJ2B0a.asrpyB() || z10 || txnMeta == null || (note = txnMeta.getNote()) == null || (string = StringsKt.trim((CharSequence) note).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    public final com.google.android.material.bottomsheet.RFQ3AA8 pYrsb(PostPaymentTransactionUIDataModel ppsModel, String str, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(ppsModel, "ppsModel");
        if (fragmentManager == null) {
            return null;
        }
        Fragment fragmentIQPti = fragmentManager.iQPti(str);
        if (fragmentIQPti != null && fragmentIQPti.isAdded()) {
            return null;
        }
        net.one97.paytm.postpaymentsdk.view.fragments.VVpVRy vVpVRyEszJ2B0a = net.one97.paytm.postpaymentsdk.view.fragments.VVpVRy.INSTANCE.eszJ2B0a(ppsModel);
        if (vVpVRyEszJ2B0a != null) {
            fragmentManager.rtsRj().ivfTYNl(vVpVRyEszJ2B0a, str).qLLw0g();
        }
        return vVpVRyEszJ2B0a;
    }

    public final boolean pe41HzYS(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentMandateInfoDataModel mandateInfo;
        String mandateType;
        PostPaymentMandateInfoDataModel mandateInfo2;
        String mandateSubType;
        PostPaymentMandateInfoDataModel mandateInfo3;
        String mandateSubType2;
        if (postPaymentTransactionUIDataModel == null || (mandateInfo = postPaymentTransactionUIDataModel.getMandateInfo()) == null || (mandateType = mandateInfo.getMandateType()) == null || !StringsKt.equals(mandateType, PostPaymentConstants.MANDATE_TYPE_RM, true)) {
            return false;
        }
        return ((postPaymentTransactionUIDataModel == null || (mandateInfo3 = postPaymentTransactionUIDataModel.getMandateInfo()) == null || (mandateSubType2 = mandateInfo3.getMandateSubType()) == null || !StringsKt.equals(mandateSubType2, PostPaymentConstants.MANDATE_SUBTYPE_CREATE, true)) && (postPaymentTransactionUIDataModel == null || (mandateInfo2 = postPaymentTransactionUIDataModel.getMandateInfo()) == null || (mandateSubType = mandateInfo2.getMandateSubType()) == null || !StringsKt.equals(mandateSubType, PostPaymentConstants.MANDATE_SUBTYPE_LITE_CREATE, true))) ? false : true;
    }

    public final String pfHToxF(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int length = value.length();
        if (length <= 4) {
            return value;
        }
        String strSubstring = value.substring(length - 4, length);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return "XX " + strSubstring;
    }

    public final String pjLCAo(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        if (postPaymentTransactionUIDataModel != null) {
            return postPaymentTransactionUIDataModel.getPspName();
        }
        return null;
    }

    public final GradientDrawable pv6OM(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{o5z56vt6.uTIfLNK0(context), o5z56vt6.yiLiUsMh(context), o5z56vt6.yiLiUsMh(context)});
        gradientDrawable.setGradientType(0);
        return gradientDrawable;
    }

    public final boolean q621agW(Context context, PostPaymentPrefetchSource source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Objects.toString(source);
        if (source == PostPaymentPrefetchSource.NONE || !isSuccessScreenRevampFeatureApplicable(context) || !hdY4U1I()) {
            return false;
        }
        boolean z10 = source == (jAMNa31d(context) ? PostPaymentPrefetchSource.PRE_MPIN : PostPaymentPrefetchSource.POST_MPIN);
        Objects.toString(source);
        return z10;
    }

    public final String qCP0O(Context context, CTA cta) {
        IPostPaymentListener ppsListener;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cta, "cta");
        String deeplink = cta.getDeeplink();
        if (deeplink != null && StringsKt.equals(deeplink, "SHARE_RECEIPT", true) && (ppsListener = PostPaymentAppCommunicator.getPpsListener()) != null && ppsListener.isFeatureApplicableForRollout(context, "post_payment_enable_direct_whatsapp_share")) {
            return PostPaymentConstants.PPS_WP_SHARE;
        }
        String label = cta.getLabel();
        return label == null ? "" : label;
    }

    public final boolean qTUhfZ(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentMandateInfoDataModel mandateInfo;
        String mandateType;
        return (postPaymentTransactionUIDataModel == null || (mandateInfo = postPaymentTransactionUIDataModel.getMandateInfo()) == null || (mandateType = mandateInfo.getMandateType()) == null || !StringsKt.equals(mandateType, "LITE", true)) ? false : true;
    }

    public final boolean r1Qlf(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return true;
        }
        try {
            context.getPackageManager().getApplicationInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public final String r5PETn(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        TxnMeta txnMeta;
        PostPaymentSDKUITheme uiTheme = null;
        if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getSource() : null) == PostPaymentSourceVertical.P2M) {
            PostPaymentAnalyticsDataModel analyticsDataModel = postPaymentTransactionUIDataModel.getAnalyticsDataModel();
            if (analyticsDataModel != null) {
                return analyticsDataModel.getLabel7AsPassed();
            }
            return null;
        }
        TransactionStatus txnStatus = postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null;
        int i10 = txnStatus == null ? -1 : LNd998w.aXYSYCVY[txnStatus.ordinal()];
        if (i10 == 1) {
            return p205gl.Gyx10a.eszJ2B0a.sVizei();
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return p205gl.Gyx10a.eszJ2B0a.z3luKc();
            }
            if (i10 != 4) {
                return i10 != 5 ? p205gl.Gyx10a.eszJ2B0a.m7KrVcu() : p205gl.Gyx10a.eszJ2B0a.fIz14cTt();
            }
            return p205gl.Gyx10a.eszJ2B0a.aNB31q();
        }
        ArrayList<TxnMeta> txnMeta2 = postPaymentTransactionUIDataModel.getTxnMeta();
        if (txnMeta2 != null && (txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta2)) != null) {
            uiTheme = txnMeta.getUiTheme();
        }
        return uiTheme == PostPaymentSDKUITheme.MINIMILISTIC ? p205gl.Gyx10a.eszJ2B0a.ceTXybVl() : p205gl.Gyx10a.eszJ2B0a.egsKh();
    }

    public final String rCZ0V(int i10) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(i10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String rD35B(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        ArrayList<TxnMeta> txnMeta;
        TxnMeta txnMeta2;
        ArrayList metaInfo;
        if (postPaymentTransactionUIDataModel == null || (txnMeta = postPaymentTransactionUIDataModel.getTxnMeta()) == null || (txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta)) == null || (metaInfo = txnMeta2.getMetaInfo()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : metaInfo) {
            String label = ((MetaInfo) obj).getLabel();
            if (!(label == null || label.length() == 0)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, new Function1() { // from class: net.one97.paytm.postpaymentsdk.util.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return O5Z56VT6.pwNLHN6((MetaInfo) obj2);
            }
        }, 31, null);
    }

    public final Pair rE2D9ww(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new Pair(Integer.valueOf(StringsKt.indexOf$default((CharSequence) amount, ".", 0, false, 6, (Object) null)), Integer.valueOf(amount.length()));
    }

    public final boolean rFPiQv6(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (postPaymentTransactionUIDataModel == null || !postPaymentTransactionUIDataModel.isUPIRiveExpEnabled() || lfkSI(context, postPaymentTransactionUIDataModel)) ? false : true;
    }

    public final Typeface rGuJugJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return z6zhp7pd.GU39Hcg.oZ7qYn(context, Kc.XbU7b.inter_regular);
    }

    public final void rJCQt16(ConstraintLayout constraintLayout, TextView textView, TextView textView2, int i10, int i11) {
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa8.mTWLV(constraintLayout);
        rfq3aa8.uYRSwDm(textView2.getId(), 6);
        rfq3aa8.uYRSwDm(textView2.getId(), 7);
        rfq3aa8.uYRSwDm(textView.getId(), 6);
        rfq3aa8.uYRSwDm(textView.getId(), 7);
        rfq3aa8.rtsRj(textView.getId(), 6, 0, 6);
        rfq3aa8.rtsRj(textView.getId(), 7, 0, 7);
        rfq3aa8.kOOHmYh(textView.getId(), 0.5f);
        rfq3aa8.oyaOvpOs(textView2.getId(), 7, textView.getId(), 6, i11);
        rfq3aa8.oyaOvpOs(textView2.getId(), 3, textView.getId(), 3, i10);
        rfq3aa8.rjljd6i(constraintLayout);
    }

    public final void rJZoEBN(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, PostPaymentBottomLogoType postPaymentBottomLogoType, ImageView imageView, boolean z10) {
        if (context != null) {
            CllibSdkUtils.INSTANCE.getCommonPoweredByLogo(context, postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getPspName() : null, eszJ2B0a.o2Yc6s8(postPaymentBottomLogoType), z10, new SFMiYa(imageView));
        }
    }

    public final Typeface rOicYIrx(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return z6zhp7pd.GU39Hcg.oZ7qYn(context, Kc.XbU7b.inter_regular);
    }

    public final TextView rrOpSI(TextView amountTv) {
        Intrinsics.checkNotNullParameter(amountTv, "amountTv");
        ViewParent parent = amountTv.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            return (TextView) viewGroup.findViewWithTag("pps_revamp_processing_currency");
        }
        return null;
    }

    public final void rtsRj(Window window, int i10, View view, int i11) {
        Intrinsics.checkNotNullParameter(window, "window");
        if (i11 >= 21) {
            window.addFlags(Integer.MIN_VALUE);
            window.setNavigationBarColor(i10);
            if (view != null) {
                view.setBackgroundColor(i10);
            }
        }
        if (i11 >= 29) {
            window.setNavigationBarContrastEnforced(false);
        }
        if (i11 >= 35) {
            window.setBackgroundDrawable(new ColorDrawable(i10));
        }
        yxejkub(window, i11);
    }

    public final SpannableString sMxPLer(Context context, String amount, int i10) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(amount, "amount");
        SpannableString spannableString = new SpannableString(amount);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) amount, '.', 0, false, 6, (Object) null);
        if (i10 > 0) {
            strSubstring = amount.substring(i10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = amount;
        }
        AAnYcst aAnYcstEGN7m5 = eGN7m5(xh7Miikf(strSubstring));
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(Sk.RFQ3AA8.pps_share_receipt_amount_rupee_text_size);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(aaT6EaG(aAnYcstEGN7m5));
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(dQccS3(aAnYcstEGN7m5));
        Typeface typefaceHOufK = hOufK(context);
        Typeface typefaceCS1hSU = cS1hSU(context);
        Typeface typefaceRGuJugJ = rGuJugJ(context);
        if (i10 > 0) {
            spannableString.setSpan(new CustomTypefaceSpan(typefaceHOufK), 0, i10, 33);
            spannableString.setSpan(new AbsoluteSizeSpan(dimensionPixelSize, false), 0, i10, 33);
        }
        if (iIndexOf$default > i10 && k3b39g5(amount)) {
            if (typefaceCS1hSU != null) {
                spannableString.setSpan(new CustomTypefaceSpan(typefaceCS1hSU), i10, iIndexOf$default, 33);
            }
            spannableString.setSpan(new AbsoluteSizeSpan(dimensionPixelSize2, false), i10, iIndexOf$default, 33);
            if (typefaceRGuJugJ != null) {
                spannableString.setSpan(new CustomTypefaceSpan(typefaceRGuJugJ), iIndexOf$default, amount.length(), 33);
            }
            spannableString.setSpan(new AbsoluteSizeSpan(dimensionPixelSize3, false), iIndexOf$default, amount.length(), 33);
            return spannableString;
        }
        if (iIndexOf$default > i10) {
            if (typefaceCS1hSU != null) {
                spannableString.setSpan(new CustomTypefaceSpan(typefaceCS1hSU), i10, iIndexOf$default, 33);
            }
            spannableString.setSpan(new AbsoluteSizeSpan(dimensionPixelSize2, false), i10, iIndexOf$default, 33);
            return spannableString;
        }
        if (i10 < amount.length()) {
            if (typefaceCS1hSU != null) {
                spannableString.setSpan(new CustomTypefaceSpan(typefaceCS1hSU), i10, amount.length(), 33);
            }
            spannableString.setSpan(new AbsoluteSizeSpan(dimensionPixelSize2, false), i10, amount.length(), 33);
        }
        return spannableString;
    }

    public final long sVizei(long j10) {
        return (j10 / ((long) 1000)) / ((long) 60);
    }

    public final FeedbackBottomSheetConfig sgCXktTD() {
        FeedbackBottomSheetConfig feedbackBottomSheetConfig = (FeedbackBottomSheetConfig) new Gson().fromJson("{\"bs_start_delay\":3000,\"bs_end_delay\":2000,\"bs_anim_duration\":1000,\"bs_anim_reset_time_minutes\":10080,\"button_anim_target_value\":-150,\"button_anim_start_delay\":100,\"button_anim_duration\":1800,\"bs_feedback_inputs\":[{\"emojiUnicode\":\"👎\",\"isPositive\":false,\"position\":1},{\"emojiUnicode\":\"👍\",\"isPositive\":true,\"position\":2}]}", FeedbackBottomSheetConfig.class);
        Intrinsics.checkNotNull(feedbackBottomSheetConfig);
        return feedbackBottomSheetConfig;
    }

    public final boolean shouldSuppressScreenshotShare(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        ArrayList itemList;
        if (postPaymentTransactionUIDataModel == null) {
            return false;
        }
        PostPaymentMandateInfoDataModel mandateInfo = postPaymentTransactionUIDataModel.getMandateInfo();
        return (mandateInfo != null && (((itemList = mandateInfo.getItemList()) != null && !itemList.isEmpty()) || mandateInfo.getMandateSubType() != null)) || (postPaymentTransactionUIDataModel.getIntTxnDetails() != null) || StringsKt.equals(tV9jQB5(postPaymentTransactionUIDataModel), PostPaymentConstants.PAYMENT_MODE_UPI_LITE_TOPUP, true) || qTUhfZ(postPaymentTransactionUIDataModel);
    }

    public final List supclA() {
        try {
            Object objFromJson = new Gson().fromJson("[\n    {\n        \"emojiUnicode\": \"\\uD83D\\uDC4E\",\n        \"isPositive\": false,\n        \"position\": 1\n    },\n{\n        \"emojiUnicode\": \"\\uD83D\\uDC4D\",\n        \"isPositive\": true,\n        \"position\": 2\n    }\n]", (Class<Object>) FeedbackConfig[].class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return ArraysKt.toList((Object[]) objFromJson);
        } catch (Exception e10) {
            e10.getMessage();
            e10.getLocalizedMessage();
            return CollectionsKt.emptyList();
        }
    }

    public final String sxIF4R1(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        TransactionStatus txnStatus = postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null;
        int i10 = txnStatus == null ? -1 : LNd998w.aXYSYCVY[txnStatus.ordinal()];
        if (i10 == 1) {
            String upperCase = p205gl.LksRT6.eszJ2B0a.yxejkub().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        if (i10 == 2) {
            String upperCase2 = p205gl.LksRT6.eszJ2B0a.q1ORKN().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            return upperCase2;
        }
        if (i10 == 3) {
            String upperCase3 = p205gl.LksRT6.eszJ2B0a.qLLw0g().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
            return upperCase3;
        }
        if (i10 == 4) {
            String upperCase4 = p205gl.LksRT6.eszJ2B0a.uTIfLNK0().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
            return upperCase4;
        }
        if (i10 != 5) {
            return "";
        }
        String upperCase5 = p205gl.LksRT6.eszJ2B0a.uYRSwDm().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase5, "toUpperCase(...)");
        return upperCase5;
    }

    public final void t6NhO2(PaytmActivity paytmActivity, Integer num, String str) {
        try {
            String strHtsFy = htsFy(str);
            IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
            p562sd.HicDZW silentDebFragment = ppsListener != null ? ppsListener.getSilentDebFragment(strHtsFy, Wk.MY3jR.eszJ2B0a.yRhi0ouT()) : null;
            net.one97.paytm.postpaymentsdk.util.RFQ3AA8 rfq3aa8 = net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a;
            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(rfq3aa8, paytmActivity, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "After silentDeb initialization", null, null, null, 48, null);
            if (paytmActivity == null || num == null) {
                return;
            }
            int iIntValue = num.intValue();
            if (paytmActivity.getSupportFragmentManager().yRhi0ouT(num.intValue()) != null) {
                net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(rfq3aa8, paytmActivity, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "fragment container is not nul", null, null, null, 48, null);
            } else if (silentDebFragment == null) {
                net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(rfq3aa8, paytmActivity, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "silentDebFragment is null", null, null, null, 48, null);
            } else {
                net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(rfq3aa8, paytmActivity, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Loading silentDebFragment", null, null, null, 48, null);
                paytmActivity.getSupportFragmentManager().rtsRj().aXYSYCVY(iIntValue, silentDebFragment).qLLw0g();
            }
        } catch (Exception e10) {
            e10.getMessage();
            net.one97.paytm.postpaymentsdk.util.MY3jR.eLbhX59K(null, e10, "PostPaymentUtils.loadSilentDebFragment", "silent_deb", net.one97.paytm.postpaymentsdk.util.MY3jR.EnumC1902MY3jR.HIGH);
        }
    }

    public final boolean tF6en9aP(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        return rFPiQv6(context, postPaymentTransactionUIDataModel) && yRR2N(context);
    }

    public final boolean tLvuDX9(Context context, PaytmRiveAnimationView paytmRiveAnimationView, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) throws wndzh.MY3jR {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (!j7Fl83(context, postPaymentTransactionUIDataModel) || !ksKCnVS(context)) {
                return false;
            }
            boolean zOsx7Pl0E = p266il.MY3jR.eszJ2B0a.osx7Pl0E(context, yRR2N(context));
            if (paytmRiveAnimationView != null) {
                paytmRiveAnimationView.isPlaying();
            }
            return zOsx7Pl0E;
        } catch (Exception e10) {
            e10.getLocalizedMessage();
            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Error while checking Lite Rive success state eligibility: " + e10.getLocalizedMessage(), null, null, null, 48, null);
            return false;
        }
    }

    public final String tV9jQB5(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentAnalyticsDataModel analyticsDataModel;
        String labelPaymentMode;
        if (postPaymentTransactionUIDataModel == null || (analyticsDataModel = postPaymentTransactionUIDataModel.getAnalyticsDataModel()) == null || (labelPaymentMode = analyticsDataModel.getLabelPaymentMode()) == null) {
            return null;
        }
        String upperCase = labelPaymentMode.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final String u4hrVG5i(Context context, CTA cta) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cta, "cta");
        PostPaymentCTATheme theme = cta.getTheme();
        int i10 = theme == null ? -1 : LNd998w.eLbhX59K[theme.ordinal()];
        if (i10 != 3) {
            return i10 != 4 ? qCP0O(context, cta) : "ADD_MONEY_LITE_BUTTON_PRIMARY_RED";
        }
        return "ADD_MONEY_LITE_BUTTON_PRIMARY_YELLOW";
    }

    public final void uGNMI(String eventAction, String labelOne) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(labelOne, "labelOne");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener == null || (applicationContext = ppsListener.getApplicationContext()) == null) {
            return;
        }
        new AnalyticsEventBuilder("Pulse  is called with action:=" + eventAction).action(eventAction).screenName("mt_post_txn_screen_sdk").verticalId(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value).label(1, labelOne).send(applicationContext);
    }

    public final void uTIfLNK0(final Drawable drawable, final TextView textView, final PostPaymentEventSharedViewModel postPaymentEventSharedViewModel) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.postDelayed(new Runnable() { // from class: net.one97.paytm.postpaymentsdk.util.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                O5Z56VT6.uYRSwDm(drawable, textView, postPaymentEventSharedViewModel);
            }
        }, 50L);
    }

    public final boolean ueK9oLv(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (n40GqHTQ(str)) {
            return true;
        }
        if (z10 && CollectionsKt.contains(PostPaymentConstants.INVALID_POST_TXN_CTAS_WHEN_EXISTING_TXN_ID, str)) {
            return false;
        }
        return CollectionsKt.contains(PostPaymentConstants.POST_TXN_CTA_ACTIONS, str);
    }

    public final void updateVerticalSFCacheData(PPSTxnChannel txnChannel) throws wndzh.MY3jR {
        boolean z10;
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
        try {
            Objects.toString(txnChannel);
            int i10 = LNd998w.ivfTYNl[txnChannel.ordinal()];
            boolean z11 = true;
            if (i10 == 1) {
                z10 = true;
            } else if (i10 != 2) {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                z10 = true;
            } else {
                z10 = false;
            }
            if (txnChannel != PPSTxnChannel.P2M) {
                z11 = false;
            }
            SFCacheUtils.INSTANCE.updateVerticalData(CollectionsKt.mutableListOf(new SFVerticalCacheData(PostPaymentConstants.SF_CACHE_KEY_IS_P2M, new SFCacheDataType.BooleanTypeSF(z11), false), new SFVerticalCacheData(PostPaymentConstants.SF_CACHE_KEY_IS_P2P, new SFCacheDataType.BooleanTypeSF(z10), false)), false);
            txnChannel.toString();
        } catch (Exception e10) {
            e10.getLocalizedMessage();
            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, null, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Error updating vertical cache data for " + txnChannel + ": " + e10.getLocalizedMessage(), null, null, null, 48, null);
        }
    }

    public final boolean vBYu1(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (isSuccessScreenRevampEnabled(context, postPaymentTransactionUIDataModel) || isPrimaryCardRevampEnabled(context, postPaymentTransactionUIDataModel)) && isScratchCardFeatureApplicable(context);
    }

    public final void vY04b(Context context, String url, ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), url, null, 2, null).ivfTYNl(B7.AAnYcst.ALL).gbFHS2(null, new W7Cnq5(imageView));
    }

    public final void vZ7b2(String url, ImageView imageView, int i10) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), url, null, 2, null).zPJpxWz(Integer.valueOf(i10)), imageView, null, 2, null);
    }

    public final Object vtWRdB6(Context context, String str, PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new VVpVRy(str, context, postPaymentAnalyticsViewModel, postPaymentTransactionUIDataModel, null), continuation);
    }

    public final void wZvYQ(String rawAmount, Context context, TextView textView, TextView textView2) {
        Intrinsics.checkNotNullParameter(rawAmount, "rawAmount");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!isPrimaryRevampFeatureApplicable(context)) {
            if (textView != null) {
                textView.setTranslationY(0.0f);
            }
            if (textView2 != null) {
                textView2.setText(rawAmount);
                return;
            }
            return;
        }
        if (textView == null || textView2 == null) {
            bzHsCEa(rawAmount, context, textView2);
        } else {
            jAM6dcNA(textView, textView2);
            n84TFkA9(rawAmount, context, null, textView, textView2);
        }
    }

    public final boolean wsnPLH(String str) {
        String strYRhi0ouT = yRhi0ouT(str);
        if (strYRhi0ouT == null) {
            return false;
        }
        try {
            return com.google.android.gms.internal.measurement.JQAVH.eszJ2B0a(new BigDecimal(strYRhi0ouT)).compareTo(BigDecimal.ONE) == 0;
        } catch (NumberFormatException unused) {
        }
    }

    public final void wtGiK9b(final View view, long j10) {
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f).setDuration(j10);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.postpaymentsdk.util.U080F
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                O5Z56VT6.gA0EO(view, valueAnimator);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(duration);
        animatorSet.start();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object wzitIAJ8(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, View view, ShareReceipt shareReceipt, Continuation continuation) {
        XbU7b xbU7b;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2;
        O5Z56VT6 o5z56vt6;
        Object obj;
        ShareReceipt shareReceipt2;
        View view2;
        String receiverMobile;
        HashMap<String, String> extraInfo;
        HashMap<String, String> extraInfo2;
        String receiversName;
        if (continuation instanceof XbU7b) {
            xbU7b = (XbU7b) continuation;
            int i10 = xbU7b.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xbU7b.label = i10 - Integer.MIN_VALUE;
            } else {
                xbU7b = new XbU7b(continuation);
            }
        } else {
            xbU7b = new XbU7b(continuation);
        }
        XbU7b xbU7b2 = xbU7b;
        Object obj2 = xbU7b2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj2);
            net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8 rfq3aa8 = net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8.eszJ2B0a;
            xbU7b2.L$0 = this;
            postPaymentTransactionUIDataModel2 = postPaymentTransactionUIDataModel;
            xbU7b2.L$1 = postPaymentTransactionUIDataModel2;
            xbU7b2.L$2 = view;
            xbU7b2.L$3 = shareReceipt;
            xbU7b2.label = 1;
            Object objYxejkub = net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8.yxejkub(rfq3aa8, view, 8, null, xbU7b2, 4, null);
            if (objYxejkub == coroutine_suspended) {
                return coroutine_suspended;
            }
            o5z56vt6 = this;
            obj = objYxejkub;
            shareReceipt2 = shareReceipt;
            view2 = view;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            shareReceipt2 = (ShareReceipt) xbU7b2.L$3;
            view2 = (View) xbU7b2.L$2;
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel3 = (PostPaymentTransactionUIDataModel) xbU7b2.L$1;
            o5z56vt6 = (O5Z56VT6) xbU7b2.L$0;
            ResultKt.throwOnFailure(obj2);
            obj = obj2;
            postPaymentTransactionUIDataModel2 = postPaymentTransactionUIDataModel3;
        }
        Pair pair = (Pair) obj;
        String str = null;
        String strRJCQt16 = (postPaymentTransactionUIDataModel2 == null || (receiversName = postPaymentTransactionUIDataModel2.getReceiversName()) == null) ? null : p236hl.MY3jR.eszJ2B0a.rJCQt16(receiversName);
        if (shareReceipt2 == null || (receiverMobile = shareReceipt2.getReceiverMobile()) == null) {
            receiverMobile = "";
        }
        String str2 = receiverMobile;
        String receiversImage = postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.getReceiversImage() : null;
        Uri uri = pair != null ? (Uri) pair.getFirst() : null;
        Uri uri2 = pair != null ? (Uri) pair.getSecond() : null;
        Context context = view2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strG6RGH0 = o5z56vt6.g6RGH0(context, postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.getReferOnPaytm() : false, postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.isTransactionTypeGV() : false);
        boolean isSelfTransfer = shareReceipt2 != null ? shareReceipt2.getIsSelfTransfer() : false;
        String str3 = (postPaymentTransactionUIDataModel2 == null || (extraInfo2 = postPaymentTransactionUIDataModel2.getExtraInfo()) == null) ? null : extraInfo2.get("profile_bg_color");
        PostPaymentSourceVertical source = postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.getSource() : null;
        if (postPaymentTransactionUIDataModel2 != null && (extraInfo = postPaymentTransactionUIDataModel2.getExtraInfo()) != null) {
            str = extraInfo.get(PostPaymentConstants.KEY_PROFILE_TEXT_COLOR);
        }
        return new ShareMediaFlowModel(strRJCQt16, str2, uri, uri2, receiversImage, str3, strG6RGH0, "Share Transaction", PostPaymentConstants.SHARE_SUBJECT, isSelfTransfer, false, null, source, str, 3072, null);
    }

    public final String xAepMXB(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentSourceVertical source;
        PostPaymentAnalyticsDataModel analyticsDataModel;
        PostPaymentAnalyticsDataModel analyticsDataModel2;
        PPSTxnChannel txnChannel;
        if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnChannel() : null) != PPSTxnChannel.UNKNOWN) {
            if (postPaymentTransactionUIDataModel == null || (txnChannel = postPaymentTransactionUIDataModel.getTxnChannel()) == null) {
                return null;
            }
            return txnChannel.name();
        }
        if (((postPaymentTransactionUIDataModel == null || (analyticsDataModel2 = postPaymentTransactionUIDataModel.getAnalyticsDataModel()) == null) ? null : analyticsDataModel2.getLabelTxnCategory()) != null) {
            if (postPaymentTransactionUIDataModel == null || (analyticsDataModel = postPaymentTransactionUIDataModel.getAnalyticsDataModel()) == null) {
                return null;
            }
            return analyticsDataModel.getLabelTxnCategory();
        }
        if (postPaymentTransactionUIDataModel == null || (source = postPaymentTransactionUIDataModel.getSource()) == null) {
            return null;
        }
        return source.toString();
    }

    public final PaymentSummaryCard xaBTL6e(Map map) {
        Object objM429constructorimpl;
        if (map == null || map.isEmpty()) {
            return null;
        }
        try {
            Gson gson = new Gson();
            JsonObject jsonObject = new JsonObject();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    jsonObject.add(str, null);
                } else if (value instanceof String) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(JsonParser.parseString((String) value));
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (Result.m435isFailureimpl(objM429constructorimpl)) {
                        objM429constructorimpl = null;
                    }
                    JsonElement jsonElement = (JsonElement) objM429constructorimpl;
                    if (jsonElement == null || !(jsonElement.isJsonObject() || jsonElement.isJsonArray())) {
                        jsonObject.addProperty(str, (String) value);
                    } else {
                        jsonObject.add(str, jsonElement);
                    }
                } else {
                    jsonObject.add(str, gson.toJsonTree(value));
                }
            }
            return (PaymentSummaryCard) gson.fromJson((JsonElement) jsonObject, PaymentSummaryCard.class);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final MY3jR xh7Miikf(String numericPart) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(numericPart, "numericPart");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) numericPart, '.', 0, false, 6, (Object) null);
        if (iIndexOf$default <= 0 || !k3b39g5(numericPart)) {
            if (iIndexOf$default > 0) {
                strSubstring = numericPart.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = numericPart;
            }
            return new MY3jR(strSubstring, null);
        }
        String strSubstring2 = numericPart.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strSubstring3 = numericPart.substring(iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        return new MY3jR(strSubstring2, strSubstring3);
    }

    public final String xtDvlagA(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentAnalyticsDataModel analyticsDataModel;
        if (postPaymentTransactionUIDataModel == null || (analyticsDataModel = postPaymentTransactionUIDataModel.getAnalyticsDataModel()) == null) {
            return null;
        }
        return analyticsDataModel.getLabelTxnType();
    }

    public final boolean xtQACAHT(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (postPaymentTransactionUIDataModel == null || !postPaymentTransactionUIDataModel.isUPILiteExpEnabled() || lfkSI(context, postPaymentTransactionUIDataModel)) ? false : true;
    }

    public final Bitmap yFlnvGrD(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getWidth() > 0 && view.getHeight() > 0) {
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(p205gl.O5Z56VT6.qCP0O());
                view.draw(canvas);
                return bitmapCreateBitmap;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public final boolean yRR2N(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isPrimaryRevampFeatureApplicable(context) && Wk.MY3jR.eszJ2B0a.cNOKsX(context);
    }

    public final String yRhi0ouT(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        String strReplace = new Regex("[₹, ]").replace(str, "");
        int length = strReplace.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) strReplace.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return new Regex("\\s+").replace(strReplace.subSequence(i10, length + 1).toString(), "");
    }

    public final String yeAakhkZ(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isPrimaryRevampFeatureApplicable(context)) {
            return "mt_post_txn_screen_sdk_clean_version";
        }
        return isSuccessScreenRevampEnabled(context, postPaymentTransactionUIDataModel) ? "new_mt_post_txn_screen_sdk" : "mt_post_txn_screen_sdk";
    }

    public final void ygu2r(final Activity activity, final int i10, final int i11) {
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.postpaymentsdk.util.SFMiYa
                @Override // java.lang.Runnable
                public final void run() {
                    O5Z56VT6.mpAwBV(i11, activity, i10);
                }
            });
        }
    }

    public final String ytuWpJ(String str, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        if (string == null) {
            string = "";
        }
        String string2 = context.getString(Sk.GU39Hcg.rupees_with_amount, "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (!StringsKt.startsWith$default(string, string2, false, 2, (Object) null)) {
            return string;
        }
        String strSubstring = string.substring(string2.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return StringsKt.trimStart((CharSequence) strSubstring).toString();
    }

    public final boolean ywA25jds(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        String errorCode;
        Intrinsics.checkNotNullParameter(context, "context");
        Wk.MY3jR mY3jR = Wk.MY3jR.eszJ2B0a;
        boolean zSgCXktTD = mY3jR.sgCXktTD(context);
        List listSplit$default = StringsKt.split$default((CharSequence) mY3jR.bzHsCEa(), new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        String string = (postPaymentTransactionUIDataModel == null || (errorCode = postPaymentTransactionUIDataModel.getErrorCode()) == null) ? null : StringsKt.trim((CharSequence) errorCode).toString();
        return zSgCXktTD && (string != null && arrayList2.contains(string)) && ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getPpsPaymnetInstrumentType() : null) != PaymentInstrumentTypes.PaytmPostpaid) && (postPaymentTransactionUIDataModel != null && !postPaymentTransactionUIDataModel.isPostPaidUser());
    }

    public final void yxejkub(Window window, int i10) {
        Intrinsics.checkNotNullParameter(window, "window");
        View decorView = window.getDecorView();
        if (decorView == null) {
            return;
        }
        boolean zFIz14cTt = p205gl.O5Z56VT6.eszJ2B0a.fIz14cTt();
        if (i10 >= 27) {
            ZIAa4n.aXYSYCVY(window, decorView).zDWsfFRp(zFIz14cTt);
        }
    }

    public final Long zY0gbzI(String str, String str2) {
        try {
            Locale locale = Locale.ENGLISH;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2, locale);
            DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
            dateFormatSymbols.setAmPmStrings(new String[]{"AM", "PM"});
            simpleDateFormat.setDateFormatSymbols(dateFormatSymbols);
            simpleDateFormat.setLenient(false);
            Date date = simpleDateFormat.parse(str);
            if (date == null) {
                return null;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            if (calendar.get(1) <= 1970) {
                calendar.set(1, Calendar.getInstance().get(1));
            }
            return Long.valueOf(calendar.getTimeInMillis());
        } catch (Exception unused) {
            return null;
        }
    }

    public final CashbackStripAnimConfig zgyCN88q() {
        CashbackStripAnimConfig cashbackStripAnimConfig = (CashbackStripAnimConfig) new Gson().fromJson("{\"rocket_start_delay\":2000,\"rocket_translation_y\":110,\"rocket_anim_duration\":2000,\"time_took_ll_duration\":2000,\"cashback_start_delay\":10,\"cashback_translation_y\":110,\"cashback_anim_duration\":2000,\"cashback_top_object_anim_duration\":2000}", CashbackStripAnimConfig.class);
        Intrinsics.checkNotNull(cashbackStripAnimConfig);
        return cashbackStripAnimConfig;
    }

    public final String zlPyDfl(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentAnalyticsDataModel analyticsDataModel;
        String labelBankType;
        if (postPaymentTransactionUIDataModel == null || (analyticsDataModel = postPaymentTransactionUIDataModel.getAnalyticsDataModel()) == null || (labelBankType = analyticsDataModel.getLabelBankType()) == null) {
            return null;
        }
        String upperCase = labelBankType.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final TextView znIff(TextView amountTv) {
        Intrinsics.checkNotNullParameter(amountTv, "amountTv");
        ViewParent parent = amountTv.getParent();
        ConstraintLayout constraintLayout = parent instanceof ConstraintLayout ? (ConstraintLayout) parent : null;
        if (constraintLayout == null) {
            return null;
        }
        Context context = amountTv.getContext();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(Sk.RFQ3AA8.pps_primary_card_revamp_amount_rupee_vertical_padding);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(Sk.RFQ3AA8.pps_primary_card_revamp_amount_rupee_spacing);
        TextView textViewRrOpSI = rrOpSI(amountTv);
        if (textViewRrOpSI == null) {
            textViewRrOpSI = new TextView(context);
            textViewRrOpSI.setTag("pps_revamp_processing_currency");
            textViewRrOpSI.setId(View.generateViewId());
            textViewRrOpSI.setIncludeFontPadding(false);
            textViewRrOpSI.setMaxLines(1);
            textViewRrOpSI.setVisibility(0);
            textViewRrOpSI.setTextColor(amountTv.getCurrentTextColor());
            constraintLayout.addView(textViewRrOpSI, new ConstraintLayout.LayoutParams(-2, -2));
        }
        TextView textView = textViewRrOpSI;
        rJCQt16(constraintLayout, amountTv, textView, dimensionPixelSize, dimensionPixelSize2);
        return textView;
    }

    public final void zqwV0(Activity activity, int i10, View view) {
        jcL6PiUV(activity, i10, view, Build.VERSION.SDK_INT);
    }

    public final void oyaOvpOs(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, Context context, TextView textView, TextView textView2) {
        String string;
        String string2;
        String amountInInr;
        String currency;
        String amountInForeignCurrency;
        Intrinsics.checkNotNullParameter(context, "context");
        if (textView == null) {
            return;
        }
        String string3 = null;
        if (postPaymentTransactionUIDataModel == null || (amountInForeignCurrency = postPaymentTransactionUIDataModel.getAmountInForeignCurrency()) == null || (string = StringsKt.trim((CharSequence) amountInForeignCurrency).toString()) == null || string.length() <= 0) {
            string = null;
        }
        if (postPaymentTransactionUIDataModel == null || (currency = postPaymentTransactionUIDataModel.getCurrency()) == null || (string2 = StringsKt.trim((CharSequence) currency).toString()) == null || string2.length() <= 0) {
            string2 = null;
        }
        if (leZeY(postPaymentTransactionUIDataModel)) {
            textView.setText(string);
            if (string == null) {
                string = LwAUqfUpxBRxY.YlBPh;
            }
            jNLC3lHE(string, context, string2, textView, true);
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        int i10 = Sk.GU39Hcg.rupees_with_unicode_amount;
        if (postPaymentTransactionUIDataModel != null && (amountInInr = postPaymentTransactionUIDataModel.getAmountInInr()) != null) {
            string3 = StringsKt.trim((CharSequence) amountInInr).toString();
        }
        textView.setText(context.getString(i10, string3));
        kOOHmYh(this, textView.getText().toString(), context, string2, textView, false, 16, null);
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public final boolean pCNha(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentMandateInfoDataModel mandateInfo;
        String mandateType;
        PostPaymentMandateInfoDataModel mandateInfo2;
        String mandateSubType;
        PostPaymentMandateInfoDataModel mandateInfo3;
        String mandateSubType2;
        if (postPaymentTransactionUIDataModel == null || (mandateInfo = postPaymentTransactionUIDataModel.getMandateInfo()) == null || (mandateType = mandateInfo.getMandateType()) == null || !StringsKt.equals(mandateType, YiyAhAFssd.xOnVFDeGSTHA, true)) {
            return false;
        }
        return ((postPaymentTransactionUIDataModel == null || (mandateInfo3 = postPaymentTransactionUIDataModel.getMandateInfo()) == null || (mandateSubType2 = mandateInfo3.getMandateSubType()) == null || !StringsKt.equals(mandateSubType2, PostPaymentConstants.MANDATE_SUBTYPE_CREATE, true)) && (postPaymentTransactionUIDataModel == null || (mandateInfo2 = postPaymentTransactionUIDataModel.getMandateInfo()) == null || (mandateSubType = mandateInfo2.getMandateSubType()) == null || !StringsKt.equals(mandateSubType, PostPaymentConstants.MANDATE_SUBTYPE_LITE_CREATE, true))) ? false : true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AAnYcst {
        public final float aXYSYCVY;
        public final float eLbhX59K;
        public final float eszJ2B0a;
        public final float ivfTYNl;
        public final float zDWsfFRp;

        public AAnYcst(float f10, float f11, float f12, float f13, float f14) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
            this.eLbhX59K = f12;
            this.zDWsfFRp = f13;
            this.ivfTYNl = f14;
        }

        public final float aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final float eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Float.compare(this.eszJ2B0a, aAnYcst.eszJ2B0a) == 0 && Float.compare(this.aXYSYCVY, aAnYcst.aXYSYCVY) == 0 && Float.compare(this.eLbhX59K, aAnYcst.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, aAnYcst.zDWsfFRp) == 0 && Float.compare(this.ivfTYNl, aAnYcst.ivfTYNl) == 0;
        }

        public final float eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            return (((((((Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY)) * 31) + Float.hashCode(this.eLbhX59K)) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + Float.hashCode(this.ivfTYNl);
        }

        public String toString() {
            return "PrimaryCardRevampAmountTypography(integerSizeSp=" + this.eszJ2B0a + ", prefixSizeSp=" + this.aXYSYCVY + ", fractionSizeSp=" + this.eLbhX59K + ", sharedLineHeightSp=" + this.zDWsfFRp + ", currencyCodeSizeSp=" + this.ivfTYNl + ")";
        }

        public final float zDWsfFRp() {
            return this.aXYSYCVY;
        }

        public /* synthetic */ AAnYcst(float f10, float f11, float f12, float f13, float f14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10, f11, f12, f13, (i10 & 16) != 0 ? 24.0f : f14);
        }
    }
}
