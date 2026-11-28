package net.one97.paytm.vipcashback.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.CashBackBaseMyOfferModal;
import net.one97.paytm.common.entity.vipcashback.CashbackVoucher;
import net.one97.paytm.common.entity.vipcashback.GoldCoinShareConfigStore;
import net.one97.paytm.common.entity.vipcashback.MerchantCashBackMyOfferModel;
import net.one97.paytm.common.entity.vipcashback.ScratchCard;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.common.entity.vipcashback.ScratchCardImagesList;
import net.one97.paytm.common.widgets.CircularImageView;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.v2.features.offerdetail.ui.CashBackOfferDetailActivity;
import net.one97.paytm.v2.features.offerdetail.ui.CashbackCompaignGameDetail;
import net.one97.paytm.vipcashback.activity.AJRVIPCashBackActivity;
import net.one97.paytm.vipcashback.activity.CashbackVoucherDetailsActivity;
import net.one97.paytm.vipcashback.view.CircularImageViewCashback;
import org.json.JSONException;
import org.json.JSONObject;
import p184g0.JD.AKXHYEfN;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class CommonMethods {
    public static final String aXYSYCVY;
    public static ScratchCardImagesList eLbhX59K;
    public static final Companion eszJ2B0a = new Companion(null);
    public static ScratchCardImagesList zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements View.OnClickListener {
            public final /* synthetic */ Function0 gmzPK;
            public long njNibPNp;
            public final /* synthetic */ long vo5p9AUA;

            public AAnYcst(long j10, Function0 function0) {
                this.vo5p9AUA = j10;
                this.gmzPK = function0;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v10) {
                Intrinsics.checkNotNullParameter(v10, "v");
                if (SystemClock.elapsedRealtime() - this.njNibPNp < this.vo5p9AUA) {
                    return;
                }
                this.gmzPK.invoke();
                this.njNibPNp = SystemClock.elapsedRealtime();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends SuspendLambda implements Function2 {
            final /* synthetic */ String $actionName;
            final /* synthetic */ String $category;
            final /* synthetic */ Context $context;
            final /* synthetic */ ArrayList<String> $labels;
            final /* synthetic */ String $screenName;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(Context context, String str, String str2, ArrayList<String> arrayList, String str3, Continuation<? super LNd998w> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$category = str;
                this.$actionName = str2;
                this.$labels = arrayList;
                this.$screenName = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new LNd998w(this.$context, this.$category, this.$actionName, this.$labels, this.$screenName, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
                if (hicDZWELbhX59K != null) {
                    hicDZWELbhX59K.sendNewCustomGTMEventsWithMultipleLabel(this.$context, this.$category, this.$actionName, this.$labels, null, this.$screenName, "cashback");
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Drawable {
            public final float aXYSYCVY;
            public final float[] dUI84;
            public final float eLbhX59K;
            public final Drawable eszJ2B0a;
            public final float ivfTYNl;
            public final Path osx7Pl0E;
            public final float zDWsfFRp;

            public MY3jR(Drawable wrapped, float f10, float f11, float f12, float f13) {
                Intrinsics.checkNotNullParameter(wrapped, "wrapped");
                this.eszJ2B0a = wrapped;
                this.aXYSYCVY = f10;
                this.eLbhX59K = f11;
                this.zDWsfFRp = f12;
                this.ivfTYNl = f13;
                this.osx7Pl0E = new Path();
                this.dUI84 = new float[]{f10, f10, f11, f11, f12, f12, f13, f13};
            }

            @Override // android.graphics.drawable.Drawable
            public void draw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                canvas.save();
                canvas.clipPath(this.osx7Pl0E);
                this.eszJ2B0a.draw(canvas);
                canvas.restore();
            }

            @Override // android.graphics.drawable.Drawable
            public int getOpacity() {
                return this.eszJ2B0a.getOpacity();
            }

            @Override // android.graphics.drawable.Drawable
            public void setAlpha(int i10) {
                this.eszJ2B0a.setAlpha(i10);
            }

            @Override // android.graphics.drawable.Drawable
            public void setBounds(int i10, int i11, int i12, int i13) {
                super.setBounds(i10, i11, i12, i13);
                this.eszJ2B0a.setBounds(i10, i11, i12, i13);
                this.osx7Pl0E.reset();
                this.osx7Pl0E.addRoundRect(i10, i11, i12, i13, this.dUI84, Path.Direction.CW);
            }

            @Override // android.graphics.drawable.Drawable
            public void setColorFilter(ColorFilter colorFilter) {
                this.eszJ2B0a.setColorFilter(colorFilter);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd implements B7.RFQ3AA8 {
            public final /* synthetic */ Context aXYSYCVY;
            public final /* synthetic */ boolean eLbhX59K;
            public final /* synthetic */ View eszJ2B0a;

            public N1vNRFSd(View view, Context context, boolean z10) {
                this.eszJ2B0a = view;
                this.aXYSYCVY = context;
                this.eLbhX59K = z10;
            }

            public static final void eLbhX59K(View view, Context context, Bitmap bitmap, boolean z10) {
                Drawable background = view.getBackground();
                Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
                LayerDrawable layerDrawable = (LayerDrawable) background;
                layerDrawable.setDrawableByLayerId(Mp.W7Cnq5.image, new BitmapDrawable(context.getResources(), bitmap));
                if (z10) {
                    layerDrawable.setDrawableByLayerId(Mp.W7Cnq5.overlay, fc6oya3h.RFQ3AA8.osx7Pl0E(context, Kc.RFQ3AA8.color_66000000));
                } else {
                    layerDrawable.setDrawableByLayerId(Mp.W7Cnq5.overlay, fc6oya3h.RFQ3AA8.osx7Pl0E(context, Kc.RFQ3AA8.transparent_bg));
                }
                view.setBackground(layerDrawable);
                if (view.getWidth() <= 0 || view.getHeight() <= 0) {
                    view.invalidate();
                } else {
                    view.invalidate(0, 0, view.getWidth(), view.getHeight());
                }
                view.setTag(null);
            }

            @Override // B7.RFQ3AA8
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final Bitmap bitmap, B7.LNd998w lNd998w) {
                try {
                    final View view = this.eszJ2B0a;
                    final Context context = this.aXYSYCVY;
                    final boolean z10 = this.eLbhX59K;
                    view.post(new Runnable() { // from class: net.one97.paytm.vipcashback.utils.JmXmcSi
                        @Override // java.lang.Runnable
                        public final void run() {
                            CommonMethods.Companion.N1vNRFSd.eLbhX59K(view, context, bitmap, z10);
                        }
                    });
                } catch (OutOfMemoryError e10) {
                    H8UuVVi.eszJ2B0a(CommonMethods.eszJ2B0a.supclA(), "setBackGroundImage: OutOfMemoryError loading bitmap", e10);
                }
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
                this.eszJ2B0a.setTag(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends ClickableSpan {
            public final /* synthetic */ URLSpan njNibPNp;
            public final /* synthetic */ Context vo5p9AUA;

            public RFQ3AA8(URLSpan uRLSpan, Context context) {
                this.njNibPNp = uRLSpan;
                this.vo5p9AUA = context;
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                String url;
                Intrinsics.checkNotNullParameter(view, "view");
                URLSpan uRLSpan = this.njNibPNp;
                if (uRLSpan == null || (url = uRLSpan.getURL()) == null) {
                    return;
                }
                Context context = this.vo5p9AUA;
                if (StringsKt.startsWith$default(url, "paytmmp://", false, 2, (Object) null)) {
                    net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(context, url);
                    return;
                }
                try {
                    CommonMethods.eszJ2B0a.pIeOLUO0(context, url);
                } catch (Exception e10) {
                    H8UuVVi.eszJ2B0a(CommonMethods.eszJ2B0a.supclA(), "openUrl: failed to launch ACTION_VIEW intent", e10);
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void ajI4U(NetworkCustomError networkCustomError, Boolean bool, FragmentActivity fragmentActivity) {
            Intent intent;
            String uniqueReference = networkCustomError.getUniqueReference();
            String str = (uniqueReference == null || !StringsKt.contains$default((CharSequence) uniqueReference, (CharSequence) "PROMO_SUPERCASH_5000", false, 2, (Object) null)) ? "homescreen" : "homescreenMerchant";
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                intent = new Intent(fragmentActivity, Class.forName(net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getLandingActivityClassName(fragmentActivity)));
                intent.putExtra(net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().get_EXTRA_INTENT_IS_FROM_MESSAGE_TO_HOME_key(), true);
            } else {
                Intent intent2 = new Intent(fragmentActivity, (Class<?>) AJRVIPCashBackActivity.class);
                intent2.putExtra("screen", str);
                intent2.putExtra("show_home_on_back", true);
                intent = intent2;
            }
            if (fragmentActivity != null) {
                fragmentActivity.startActivity(intent);
            }
            if (fragmentActivity == null || fragmentActivity.getClass().getName().equals(net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getLandingActivityClassName(fragmentActivity))) {
                return;
            }
            fragmentActivity.finish();
        }

        public static /* synthetic */ void bsO5Vo(Companion companion, View view, long j10, Function0 function0, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = 2000;
            }
            companion.n84TFkA9(view, j10, function0);
        }

        public static /* synthetic */ GradientDrawable dhljW(Companion companion, Context context, int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                i10 = -1;
            }
            if ((i14 & 4) != 0) {
                i11 = -1;
            }
            return companion.htsFy(context, i10, i11, f10, f11, f12, f13, i12, i13);
        }

        public static /* synthetic */ void e13FQ6(Companion companion, NetworkCustomError networkCustomError, FragmentActivity fragmentActivity, Boolean bool, Function0 function0, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                bool = Boolean.FALSE;
            }
            if ((i10 & 8) != 0) {
                function0 = null;
            }
            companion.qCP0O(networkCustomError, fragmentActivity, bool, function0);
        }

        public static final void g6RGH0(BottomSheetDialog bottomSheetDialog, View view) {
            bottomSheetDialog.dismiss();
        }

        public static final void gA0EO(View view) {
            view.setEnabled(true);
        }

        public static /* synthetic */ void gGesuy64(Companion companion, View view, Integer num, Drawable drawable, Integer num2, float f10, float f11, float f12, float f13, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = null;
            }
            if ((i10 & 2) != 0) {
                drawable = null;
            }
            if ((i10 & 4) != 0) {
                num2 = null;
            }
            if ((i10 & 8) != 0) {
                f10 = 0.0f;
            }
            if ((i10 & 16) != 0) {
                f11 = 0.0f;
            }
            if ((i10 & 32) != 0) {
                f12 = 0.0f;
            }
            if ((i10 & 64) != 0) {
                f13 = 0.0f;
            }
            companion.oG3PNj(view, num, drawable, num2, f10, f11, f12, f13);
        }

        public static final void hFmLjv(Function0 function0, DialogInterface dialogInterface, int i10) {
            function0.invoke();
        }

        public static final void ixFdeR(p623uc.MY3jR mY3jR, DialogInterface dialogInterface, int i10) {
            if (mY3jR != null) {
                mY3jR.eszJ2B0a();
            }
            dialogInterface.dismiss();
        }

        public static final void jQ1un5PA(Context context, DialogInterface dialogInterface, int i10) {
            if (context instanceof Activity) {
                ((Activity) context).finish();
            }
        }

        public static /* synthetic */ void mK94T(Companion companion, Context context, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z10 = true;
            }
            companion.eImdmIyv(context, str, z10);
        }

        public static /* synthetic */ SpannableStringBuilder mTWLV(Companion companion, String str, int i10, Context context, boolean z10, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                z10 = false;
            }
            return companion.yxejkub(str, i10, context, z10);
        }

        public static final void nCkWf(ViewGroup viewGroup, View view, CJRCommonNetworkCall cJRCommonNetworkCall, View view2) {
            viewGroup.removeView(view);
            if (cJRCommonNetworkCall != null) {
                cJRCommonNetworkCall.performNetworkRequest();
            }
        }

        public static final CharSequence oyaOvpOs(String word) {
            Intrinsics.checkNotNullParameter(word, "word");
            if (word.length() <= 0) {
                return word;
            }
            Locale locale = Locale.ROOT;
            String lowerCase = word.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase.length() <= 0) {
                return lowerCase;
            }
            StringBuilder sb2 = new StringBuilder();
            String strValueOf = String.valueOf(lowerCase.charAt(0));
            Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            sb2.append((Object) upperCase);
            String strSubstring = lowerCase.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb2.append(strSubstring);
            return sb2.toString();
        }

        public static final void pjLCAo(p623uc.MY3jR mY3jR, DialogInterface dialogInterface, int i10) {
            if (mY3jR != null) {
                mY3jR.aXYSYCVY();
            }
            dialogInterface.dismiss();
        }

        public static final void rxiMtKDl(Context context, CJRCommonNetworkCall cJRCommonNetworkCall, boolean z10, DialogInterface dialogInterface, int i10) {
            if (p497q7.Lx1jI.eGN7m5(context)) {
                cJRCommonNetworkCall.performNetworkRequest();
            } else {
                CommonMethods.eszJ2B0a.elpzZmY(context, cJRCommonNetworkCall, z10);
            }
        }

        public static /* synthetic */ String sgXstV(Companion companion, String str, String str2, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = p497q7.SFMiYa.MOVIE_CAST_DETAILS_DATE_OUTPUT_FORMAT;
            }
            return companion.myMyVU(str, str2);
        }

        public static final void tV9jQB5(Context context, CJRCommonNetworkCall cJRCommonNetworkCall, boolean z10, DialogInterface dialogInterface, int i10) {
            if (p497q7.Lx1jI.eGN7m5(context)) {
                cJRCommonNetworkCall.performNetworkRequest();
            } else {
                CommonMethods.eszJ2B0a.pwNLHN6(context, cJRCommonNetworkCall, z10);
            }
        }

        public static /* synthetic */ AlertDialog xAepMXB(Companion companion, Context context, CJRCommonNetworkCall cJRCommonNetworkCall, boolean z10, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z10 = true;
            }
            return companion.pwNLHN6(context, cJRCommonNetworkCall, z10);
        }

        public static final void yRhi0ouT(Function0 function0, FragmentActivity fragmentActivity) {
            if (function0 != null) {
                function0.invoke();
            } else if (fragmentActivity != null) {
                fragmentActivity.finish();
            }
        }

        public final void aB0u11(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String packageName = context.getPackageName();
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName)));
            } catch (ActivityNotFoundException unused) {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName)));
            }
        }

        public final CJRCommonNetworkCallBuilder aNB31q() {
            CJRCommonNetworkCallBuilder screenName = new CJRCommonNetworkCallBuilder().setContext(net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getApplicationContext()).setVerticalId(CJRCommonNetworkCall.VerticalId.CASHBACK).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setScreenName("cashback");
            Intrinsics.checkNotNull(screenName);
            return screenName;
        }

        public final String akPTh9t(String str, ScratchCardImagesList scratchCardImagesList) {
            Intrinsics.checkNotNullParameter(scratchCardImagesList, "scratchCardImagesList");
            try {
                ArrayList<String> scratchCardList = scratchCardImagesList.getScratchCardList();
                Intrinsics.checkNotNullExpressionValue(scratchCardList, "getScratchCardList(...)");
                Long lValueOf = str != null ? Long.valueOf(Long.parseLong(str)) : null;
                if (lValueOf != null && lValueOf.longValue() < 0) {
                    lValueOf = Long.valueOf(-lValueOf.longValue());
                }
                int size = scratchCardList.size();
                Long lValueOf2 = lValueOf != null ? Long.valueOf(lValueOf.longValue() % ((long) size)) : null;
                if (lValueOf2 != null && lValueOf2.longValue() == 0) {
                    String str2 = scratchCardList.get(0);
                    Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                    return str2;
                }
                if (lValueOf2 != null && lValueOf2.longValue() == 1) {
                    String str3 = scratchCardList.get(1);
                    Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                    return str3;
                }
                if (lValueOf2 != null && lValueOf2.longValue() == 2) {
                    String str4 = scratchCardList.get(2);
                    Intrinsics.checkNotNullExpressionValue(str4, "get(...)");
                    return str4;
                }
                if (lValueOf2 != null && lValueOf2.longValue() == 3) {
                    String str5 = scratchCardList.get(3);
                    Intrinsics.checkNotNullExpressionValue(str5, "get(...)");
                    return str5;
                }
                Long lValueOf3 = lValueOf != null ? Long.valueOf(lValueOf.longValue() % ((long) size)) : null;
                String str6 = scratchCardList.get(lValueOf3 != null ? (int) lValueOf3.longValue() : 0);
                Intrinsics.checkNotNull(str6);
                return str6;
            } catch (Exception e10) {
                H8UuVVi.eszJ2B0a(supclA(), "getScratchCardUrl: failed to resolve image URL", e10);
                return scratchCardImagesList.isPPSFlow() ? "https://webappsstatic.paytm.com/growth/assets/cb/sc_pps/image21.webp" : "https://webappsstatic.paytm.com/growth/assets/cb/sc/Blue.webp";
            }
        }

        public final void asrpyB(Context context, SpannableStringBuilder spannableStringBuilder, URLSpan uRLSpan) {
            spannableStringBuilder.setSpan(new RFQ3AA8(uRLSpan, context), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
            spannableStringBuilder.removeSpan(uRLSpan);
        }

        public final boolean ax4dV(ScratchCard card) {
            String redemptionType;
            String redemptionType2;
            String redemptionType3;
            String redemptionType4;
            String redemptionType5;
            String redemptionType6;
            String redemptionType7;
            String redemptionType8;
            String redemptionType9;
            String redemptionType10;
            String redemptionType11;
            String redemptionType12;
            String redemptionType13;
            String redemptionType14;
            Intrinsics.checkNotNullParameter(card, "card");
            String redemptionType15 = card.getRedemptionType();
            if (redemptionType15 != null) {
                Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
                if (!redemptionType15.equals(mY3jR.zDWsfFRp()) && (redemptionType = card.getRedemptionType()) != null && !redemptionType.equals(mY3jR.ivfTYNl()) && (redemptionType2 = card.getRedemptionType()) != null && !redemptionType2.equals(mY3jR.eszJ2B0a()) && (redemptionType3 = card.getRedemptionType()) != null && !redemptionType3.equals(mY3jR.osx7Pl0E()) && (redemptionType4 = card.getRedemptionType()) != null && !redemptionType4.equals("COINS") && (redemptionType5 = card.getRedemptionType()) != null && !redemptionType5.equals("UPI") && (redemptionType6 = card.getRedemptionType()) != null && !redemptionType6.equals("PPBL") && (redemptionType7 = card.getRedemptionType()) != null && !redemptionType7.equals("GV_CASHBACK") && (redemptionType8 = card.getRedemptionType()) != null && !redemptionType8.equals("PG_CASHBACK") && (redemptionType9 = card.getRedemptionType()) != null && !redemptionType9.equals("COLLECTIBLE") && (redemptionType10 = card.getRedemptionType()) != null && !redemptionType10.equals(mY3jR.aXYSYCVY()) && (redemptionType11 = card.getRedemptionType()) != null && !redemptionType11.equals(mY3jR.eLbhX59K()) && (redemptionType12 = card.getRedemptionType()) != null && !redemptionType12.equals("SUPERCASH_GAME") && (redemptionType13 = card.getRedemptionType()) != null && !redemptionType13.equals("MGV") && (redemptionType14 = card.getRedemptionType()) != null && !redemptionType14.equals("GOLDCOINS")) {
                    return false;
                }
            }
            String displayType = card.getDisplayType();
            return displayType != null && StringsKt.equals(displayType, Zp.RFQ3AA8.LNd998w.eszJ2B0a.eszJ2B0a(), true);
        }

        public final boolean bJd1xA(ScratchCardData card) {
            String str;
            String str2;
            Integer intOrNull;
            Intrinsics.checkNotNullParameter(card, "card");
            return (!Tp.N1vNRFSd.eszJ2B0a.fIz14cTt() || (str = card.originalRedeemptionType) == null || Intrinsics.areEqual("GOLDCOINS", str) || !pGHyP(str) || (str2 = card.mCashBackAmount) == null || (intOrNull = StringsKt.toIntOrNull(str2)) == null || intOrNull.intValue() < GoldCoinShareConfigStore.INSTANCE.resolve().shareThresholdFor(str)) ? false : true;
        }

        public final void bYzRfh(LottieAnimationView view) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.setVisibility(0);
            view.setAnimation("activate_offer_sparcle_big.json");
            view.loop(true);
            view.playAnimation();
        }

        public final HashMap baBvqf() {
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put("sso_token", net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getSSOToken());
            HashMap appCommonHeaders = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getAppCommonHeaders();
            if (appCommonHeaders != null && appCommonHeaders.size() > 0) {
                map.putAll(appCommonHeaders);
            }
            return map;
        }

        public final HashMap bzHsCEa() {
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put("Accept", "application/json");
            map.put("sso_token", net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getSSOToken());
            map.put("mktplace-apikey", "7S4h-4jl4-115D");
            map.put("x-client-id", "APP_CLIENT");
            map.put("api_role", "detailed");
            map.put("x-client-id", "SUPERCASH");
            map.put("x-user-id", net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getUserId(net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getApplicationContext()));
            HashMap appCommonHeaders = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getAppCommonHeaders();
            if (appCommonHeaders != null && appCommonHeaders.size() > 0) {
                map.putAll(appCommonHeaders);
            }
            return map;
        }

        public final String c1pvtY(String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            if (string.length() == 0) {
                return string;
            }
            String strSubstring = string.substring(0, 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String upperCase = strSubstring.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            String strSubstring2 = string.substring(1, string.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return upperCase + strSubstring2;
        }

        public final void cNOKsX(Activity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) AJRVIPCashBackActivity.class);
            intent.putExtra("show_home_on_back", true);
            intent.putExtra("screen", "homescreen");
            context.startActivity(intent);
        }

        public final void cSo0B(Context context, CircularImageViewCashback ivIcon, boolean z10, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(ivIcon, "ivIcon");
            ViewGroup.LayoutParams layoutParams = ivIcon.getLayoutParams();
            if (z10) {
                Resources resources = context.getResources();
                int i10 = Kc.LNd998w.dimen_96dp;
                layoutParams.width = resources.getDimensionPixelSize(i10);
                layoutParams.height = context.getResources().getDimensionPixelSize(i10);
            } else {
                Resources resources2 = context.getResources();
                int i11 = Kc.LNd998w.dimen_72dp;
                layoutParams.width = resources2.getDimensionPixelSize(i11);
                layoutParams.height = context.getResources().getDimensionPixelSize(i11);
            }
            ivIcon.setLayoutParams(layoutParams);
            if (TextUtils.isEmpty(str)) {
                ivIcon.setImageResource(Mp.XbU7b.cashback_icon_holder);
            } else {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), str, null, 2, null).aB0u11(Integer.valueOf(Mp.XbU7b.cashback_icon_holder)), ivIcon, null, 2, null);
            }
        }

        public final String ceTXybVl(String inputDate, String inputFormat) {
            Intrinsics.checkNotNullParameter(inputDate, "inputDate");
            Intrinsics.checkNotNullParameter(inputFormat, "inputFormat");
            try {
                Locale locale = new Locale(p497q7.BgOcqi.eszJ2B0a());
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(inputFormat, locale);
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd", locale);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                Date date = simpleDateFormat.parse(inputDate);
                String str = simpleDateFormat2.format(date);
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return gbFHS2(Integer.parseInt(str)) + " " + new SimpleDateFormat("MMM yyyy", locale).format(date);
            } catch (ParseException e10) {
                H8UuVVi.eszJ2B0a(supclA(), "formatDate(2-arg): ParseException", e10);
                return "";
            } catch (Exception e11) {
                H8UuVVi.eszJ2B0a(supclA(), "formatDate(2-arg): unexpected error", e11);
                return "";
            }
        }

        public final NetworkCustomError cn2fu(p411nc.SFMiYa errorStatus) {
            Intrinsics.checkNotNullParameter(errorStatus, "errorStatus");
            NetworkCustomError networkCustomError = new NetworkCustomError();
            if (errorStatus.getMessage() != null) {
                networkCustomError.setAlertMessage(errorStatus.getMessage());
                networkCustomError.setmAlertTitle(errorStatus.getTitle());
                networkCustomError.setUniqueReference(errorStatus.getCode());
            }
            return networkCustomError;
        }

        public final String d3penA(String inputDate, String inputFormat, String outputFormat) {
            Intrinsics.checkNotNullParameter(inputDate, "inputDate");
            Intrinsics.checkNotNullParameter(inputFormat, "inputFormat");
            Intrinsics.checkNotNullParameter(outputFormat, "outputFormat");
            try {
                Locale locale = new Locale(p497q7.BgOcqi.eszJ2B0a());
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(inputFormat, locale);
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(outputFormat, locale);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                String str = simpleDateFormat2.format(simpleDateFormat.parse(inputDate));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            } catch (ParseException e10) {
                H8UuVVi.eszJ2B0a(supclA(), "formatDate: ParseException", e10);
                return "";
            } catch (Exception e11) {
                H8UuVVi.eszJ2B0a(supclA(), "formatDate: unexpected error", e11);
                return "";
            }
        }

        public final void e0iijGfH(String className, Context context) {
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent();
            intent.setClassName(context, className);
            intent.addFlags(603979776);
            context.startActivity(intent);
        }

        public final void eImdmIyv(Context context, String code, boolean z10) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(code, "code");
            Object systemService = context.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            try {
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("voucher_code", code));
                if (z10) {
                    Toast.makeText(context, "Code copied!", 0).show();
                }
            } catch (Exception e10) {
                H8UuVVi.eszJ2B0a(supclA(), "copyVoucherCode: failed to copy to clipboard", e10);
            }
        }

        public final String eTQUrp(String fromFormat, String toFormat, String time) {
            Intrinsics.checkNotNullParameter(fromFormat, "fromFormat");
            Intrinsics.checkNotNullParameter(toFormat, "toFormat");
            Intrinsics.checkNotNullParameter(time, "time");
            try {
                return new SimpleDateFormat(toFormat).format(new SimpleDateFormat(fromFormat, Locale.ENGLISH).parse(time));
            } catch (Exception e10) {
                H8UuVVi.eszJ2B0a(supclA(), "dateFormatter: failed to format date", e10);
                return "";
            }
        }

        public final String egsKh(String date) throws ParseException {
            Intrinsics.checkNotNullParameter(date, "date");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            String str = new SimpleDateFormat(p497q7.SFMiYa.LIFAFA_SENT_SCREEN_DATE_WITH_TIME).format(simpleDateFormat.parse(date));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final AlertDialog elpzZmY(final Context context, final CJRCommonNetworkCall cJRCommonNetworkCall, final boolean z10) {
            Intrinsics.checkNotNullParameter(context, "context");
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setCancelable(z10);
            builder.setTitle(context.getResources().getString(Kc.JQAVH.no_connection));
            builder.setMessage(context.getResources().getString(Kc.JQAVH.no_internet));
            if (cJRCommonNetworkCall != null) {
                builder.setPositiveButton(context.getResources().getString(Kc.JQAVH.network_retry_yes), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.vipcashback.utils.NUIvmoc
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        CommonMethods.Companion.rxiMtKDl(context, cJRCommonNetworkCall, z10, dialogInterface, i10);
                    }
                });
                builder.setNegativeButton(context.getResources().getString(W5.N1vNRFSd.f474ok), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.vipcashback.utils.O5Z56VT6
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        CommonMethods.Companion.jQ1un5PA(context, dialogInterface, i10);
                    }
                });
            }
            if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
                return null;
            }
            return builder.show();
        }

        public final String f4bPf(String date, String inputFormat, String str) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(inputFormat, "inputFormat");
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(inputFormat);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                Date date2 = simpleDateFormat.parse(date);
                if (str == null) {
                    str = "dd MMM yyyy";
                }
                String str2 = new SimpleDateFormat(str).format(date2);
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return str2;
            } catch (Exception e10) {
                H8UuVVi.eszJ2B0a(supclA(), "convertFormatFromExpiryDate: parse failed", e10);
                return "";
            }
        }

        public final void fDw2PHn(LottieAnimationView view) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.setVisibility(0);
            view.setAnimation("activate_btn_sparcle_small.json");
            view.loop(true);
            view.playAnimation();
        }

        public final HashMap fIz14cTt() {
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put("sso_token", net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getSSOToken());
            HashMap appCommonHeaders = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getAppCommonHeaders();
            if (appCommonHeaders != null && appCommonHeaders.size() > 0) {
                map.putAll(map);
            }
            return map;
        }

        public final void fJF5ikJ(LottieAnimationView lottieAnimationView) {
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
                lottieAnimationView.setVisibility(8);
            }
        }

        public final String fk0tr(long j10, String outputFormat) {
            Intrinsics.checkNotNullParameter(outputFormat, "outputFormat");
            String str = new SimpleDateFormat(outputFormat, Locale.getDefault()).format(Long.valueOf(j10));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final HashMap gOqrBax() {
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put("Accept", "application/json");
            map.put("sso_token", net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getSSOToken());
            map.put("mktplace-apikey", "7S4h-4jl4-115D");
            map.put("x-client-id", "APP_CLIENT");
            map.put("api_role", "detailed");
            HashMap appCommonHeaders = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getAppCommonHeaders();
            if (appCommonHeaders != null && appCommonHeaders.size() > 0) {
                map.putAll(appCommonHeaders);
            }
            return map;
        }

        public final String gbFHS2(int i10) {
            int i11 = i10 % 10;
            int i12 = i10 % 100;
            if (i11 == 1 && i12 != 11) {
                return i10 + "st";
            }
            if (i11 == 2 && i12 != 12) {
                return i10 + "nd";
            }
            if (i11 != 3 || i12 == 13) {
                return i10 + "th";
            }
            return i10 + "rd";
        }

        public final AlertDialog h50zL1N(Context context, final Function0 listner) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(listner, "listner");
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setCancelable(false);
            builder.setTitle(context.getResources().getString(Kc.JQAVH.no_connection));
            builder.setMessage(context.getResources().getString(Kc.JQAVH.no_internet));
            builder.setPositiveButton(context.getResources().getString(W5.N1vNRFSd.f474ok), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.vipcashback.utils.AXWzg4r
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    CommonMethods.Companion.hFmLjv(listner, dialogInterface, i10);
                }
            });
            if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
                return null;
            }
            return builder.show();
        }

        public final String hOK23P5(String clientId, String clientReferenceId, String dealId) {
            Intrinsics.checkNotNullParameter(clientId, "clientId");
            Intrinsics.checkNotNullParameter(clientReferenceId, "clientReferenceId");
            Intrinsics.checkNotNullParameter(dealId, "dealId");
            return Tp.N1vNRFSd.eszJ2B0a.gA0EO() + "?id=" + clientId + ku.XbU7b.ANY_NON_NULL_MARKER + clientReferenceId + "&type=DEAL&productId=" + dealId + "&utm_source=ScratchCard";
        }

        public final GradientDrawable htsFy(Context context, int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13) {
            Intrinsics.checkNotNullParameter(context, "context");
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            if (i11 != -1) {
                gradientDrawable.setColor(i11);
            } else if (i10 != -1) {
                gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10));
            }
            if (i12 != -1 && i13 != -1) {
                gradientDrawable.setStroke(i12, fc6oya3h.RFQ3AA8.eLbhX59K(context, i13));
            }
            gradientDrawable.setCornerRadii(new float[]{f10, f10, f11, f11, f12, f12, f13, f13});
            return gradientDrawable;
        }

        public final void iQPti(ViewGroup rootViewGroup) {
            Intrinsics.checkNotNullParameter(rootViewGroup, "rootViewGroup");
            ConstraintLayout constraintLayout = (ConstraintLayout) rootViewGroup.findViewById(Mp.W7Cnq5.layoutNoNetwork);
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
        }

        public final int jAM6dcNA(BitmapFactory.Options options, int i10, int i11) {
            int i12;
            Intrinsics.checkNotNullParameter(options, "options");
            Pair pair = TuplesKt.to(Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth));
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            if (iIntValue > i11 || iIntValue2 > i10) {
                int i13 = iIntValue / 2;
                int i14 = iIntValue2 / 2;
                i12 = 1;
                while (i12 > 0 && i13 / i12 >= i11 && i14 / i12 >= i10) {
                    i12 *= 2;
                }
            } else {
                i12 = 1;
            }
            if (i12 == 0) {
                return 1;
            }
            return i12;
        }

        public final CharSequence jNLC3lHE(String str) {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            Spanned spannedFromHtml = Html.fromHtml(str, 0);
            Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
            return spannedFromHtml;
        }

        public final void jdF33N(final View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.setEnabled(false);
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.utils.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    CommonMethods.Companion.gA0EO(view);
                }
            }, 400L);
        }

        public final void jwHWK(TextView textView, int i10, int i11, int i12, int i13) {
            Intrinsics.checkNotNullParameter(textView, "<this>");
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(textView.getContext(), i10);
            if (drawableOsx7Pl0E != null) {
                drawableOsx7Pl0E.setBounds(0, 0, i12, i11);
            }
            textView.setCompoundDrawablePadding(i13);
            textView.setCompoundDrawables(drawableOsx7Pl0E, null, null, null);
        }

        public final String k1RnCK1W(String str) {
            if (str == null || str.length() == 0) {
                return "";
            }
            String str2 = new DecimalFormat("#,##,###.##").format(str != null ? Double.valueOf(Double.parseDouble(str)) : null);
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }

        public final AlertDialog k85yoboL(Context context, boolean z10, final p623uc.MY3jR mY3jR) {
            Intrinsics.checkNotNullParameter(context, "context");
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setCancelable(z10);
            builder.setTitle(context.getResources().getString(Kc.JQAVH.no_connection));
            builder.setMessage(context.getResources().getString(Kc.JQAVH.no_internet));
            builder.setPositiveButton(context.getResources().getString(Kc.JQAVH.network_retry_yes), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.vipcashback.utils.HicDZW
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    CommonMethods.Companion.pjLCAo(mY3jR, dialogInterface, i10);
                }
            });
            builder.setNegativeButton(context.getResources().getString(W5.N1vNRFSd.f474ok), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.vipcashback.utils.JQAVH
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    CommonMethods.Companion.ixFdeR(mY3jR, dialogInterface, i10);
                }
            });
            if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
                return null;
            }
            return builder.show();
        }

        public final CharSequence kOOHmYh(String str, TextView textView) {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            if (textView != null) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            Spanned spannedFromHtml = Html.fromHtml(str, 0);
            Intrinsics.checkNotNull(spannedFromHtml);
            return spannedFromHtml;
        }

        public final HashMap m7KrVcu() {
            try {
                Object objFromJson = new GsonBuilder().create().fromJson(Tp.N1vNRFSd.eszJ2B0a.z3luKc(), new TypeToken<HashMap<String, net.one97.paytm.v2.features.cashbacklanding.model.LNd998w>>() { // from class: net.one97.paytm.vipcashback.utils.CommonMethods$Companion$getCustomCollectibleHashMap$1
                }.getType());
                Intrinsics.checkNotNull(objFromJson);
                return (HashMap) objFromJson;
            } catch (Exception e10) {
                H8UuVVi.eszJ2B0a(supclA(), "getCustomCollectibleHashMap: JSON parse failed", e10);
                return new HashMap();
            }
        }

        public final void n84TFkA9(View view, long j10, Function0 action) {
            Intrinsics.checkNotNullParameter(view, "<this>");
            Intrinsics.checkNotNullParameter(action, "action");
            view.setOnClickListener(new AAnYcst(j10, action));
        }

        public final void nZaGFW(Context context, String str, View view, boolean z10, int i10) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(view, "view");
            rE2D9ww(context, str, view, z10, i10, false);
        }

        public final Bitmap nyeBEo(Resources res, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(res, "res");
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeResource(res, i10, options);
            options.inSampleSize = CommonMethods.eszJ2B0a.jAM6dcNA(options, i11, i12);
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(res, i10, options);
            Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "run(...)");
            return bitmapDecodeResource;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x005a  */
        /* JADX WARN: Code duplicated, block: B:24:0x0020 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public final ScratchCardImagesList oFBLnx7() {
            ScratchCardImagesList scratchCardImagesList;
            ScratchCardImagesList scratchCardImagesList2;
            if (CommonMethods.zDWsfFRp == null) {
                try {
                    Object objFromJson = new GsonBuilder().create().fromJson(Tp.N1vNRFSd.eszJ2B0a.u4hrVG5i(), new TypeToken<ScratchCardImagesList>() { // from class: net.one97.paytm.vipcashback.utils.CommonMethods$Companion$getScratchCardListV4Images$1
                    }.getType());
                    Intrinsics.checkNotNull(objFromJson);
                    scratchCardImagesList = (ScratchCardImagesList) objFromJson;
                } catch (Exception e10) {
                    H8UuVVi.eszJ2B0a(supclA(), "getScratchCardListV4Images: JSON parse failed", e10);
                    scratchCardImagesList = new ScratchCardImagesList();
                }
                CommonMethods.zDWsfFRp = scratchCardImagesList;
                scratchCardImagesList2 = CommonMethods.zDWsfFRp;
                if (scratchCardImagesList2 != null) {
                    scratchCardImagesList2.setIsPPSFlow(true);
                    return scratchCardImagesList2;
                }
            } else {
                ScratchCardImagesList scratchCardImagesList3 = CommonMethods.zDWsfFRp;
                if ((scratchCardImagesList3 != null ? scratchCardImagesList3.getScratchCardList() : null) == null) {
                    Object objFromJson2 = new GsonBuilder().create().fromJson(Tp.N1vNRFSd.eszJ2B0a.u4hrVG5i(), new TypeToken<ScratchCardImagesList>() { // from class: net.one97.paytm.vipcashback.utils.CommonMethods$Companion$getScratchCardListV4Images$1
                    }.getType());
                    Intrinsics.checkNotNull(objFromJson2);
                    scratchCardImagesList = (ScratchCardImagesList) objFromJson2;
                    CommonMethods.zDWsfFRp = scratchCardImagesList;
                    scratchCardImagesList2 = CommonMethods.zDWsfFRp;
                    if (scratchCardImagesList2 != null) {
                        scratchCardImagesList2.setIsPPSFlow(true);
                        return scratchCardImagesList2;
                    }
                } else {
                    ScratchCardImagesList scratchCardImagesList4 = CommonMethods.zDWsfFRp;
                    if (scratchCardImagesList4 != null) {
                        scratchCardImagesList4.setIsPPSFlow(true);
                        return scratchCardImagesList4;
                    }
                }
            }
            return new ScratchCardImagesList();
        }

        public final void oG3PNj(View view, Integer num, Drawable drawable, Integer num2, float f10, float f11, float f12, float f13) {
            Drawable mY3jR;
            Drawable mY3jR2;
            Intrinsics.checkNotNullParameter(view, "<this>");
            view.setVisibility(0);
            float[] fArr = {f10, f10, f11, f11, f13, f13, f12, f12};
            if (drawable != null) {
                mY3jR2 = new MY3jR(drawable, f10, f11, f13, f12);
            } else {
                if (num2 != null) {
                    Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(view.getContext(), num2.intValue());
                    if (drawableOsx7Pl0E != null) {
                        mY3jR = new MY3jR(drawableOsx7Pl0E, f10, f11, f13, f12);
                    } else {
                        mY3jR2 = null;
                    }
                } else {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setColor(num != null ? fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), num.intValue()) : 0);
                    gradientDrawable.setCornerRadii(fArr);
                    mY3jR = gradientDrawable;
                }
                mY3jR2 = mY3jR;
            }
            view.setBackground(mY3jR2);
        }

        public final boolean oZuW0(ScratchCardData card) {
            String str;
            Integer intOrNull;
            Intrinsics.checkNotNullParameter(card, "card");
            return Tp.N1vNRFSd.eszJ2B0a.fIz14cTt() && pGHyP(card.originalRedeemptionType) && Intrinsics.areEqual("GOLDCOINS", card.originalRedeemptionType) && (str = card.mCashBackAmount) != null && (intOrNull = StringsKt.toIntOrNull(str)) != null && intOrNull.intValue() >= GoldCoinShareConfigStore.INSTANCE.resolve().shareThresholdFor("GOLDCOINS");
        }

        public final GradientDrawable oqgjooY(Context context, int i10, float f10, float f11) {
            Intrinsics.checkNotNullParameter(context, "context");
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            try {
                gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10));
            } catch (Exception unused) {
                gradientDrawable.setColor(i10);
            }
            gradientDrawable.setCornerRadii(new float[]{f10, f10, f10, f10, f11, f11, f11, f11});
            return gradientDrawable;
        }

        public final boolean pGHyP(String str) {
            return (str == null || str.length() == 0 || !rCZ0V(str) || "COINS".equals(str)) ? false : true;
        }

        public final void pIeOLUO0(Context context, String str) {
            ActivityInfo activityInfo;
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.addFlags(268435456);
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0);
            String str2 = (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) ? null : activityInfo.packageName;
            if (str2 == null || StringsKt.isBlank(str2)) {
                return;
            }
            intent.setPackage(resolveInfoResolveActivity.activityInfo.packageName);
            context.startActivity(intent);
        }

        public final GradientDrawable pXVfQS(int i10, float f10, float f11, int i11, int i12) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(i10);
            if (i11 != -1 && i12 != -1) {
                gradientDrawable.setStroke(i11, i12);
            }
            gradientDrawable.setCornerRadii(new float[]{f10, f10, f10, f10, f11, f11, f11, f11});
            return gradientDrawable;
        }

        public final void pfHToxF(TextView textView, CharSequence charSequence) {
            String string;
            Intrinsics.checkNotNullParameter(textView, "<this>");
            if (TextUtils.isEmpty(charSequence)) {
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            if (charSequence == null || (string = charSequence.toString()) == null) {
                string = "";
            }
            textView.setText(string);
        }

        public final void pv6OM(Context context, String category, String screenName, String actionName, ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(actionName, "actionName");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new LNd998w(context, category, actionName, arrayList, screenName, null), 3, null);
        }

        public final AlertDialog pwNLHN6(final Context context, final CJRCommonNetworkCall cJRCommonNetworkCall, final boolean z10) {
            Intrinsics.checkNotNullParameter(context, "context");
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setCancelable(z10);
            builder.setTitle(context.getResources().getString(Kc.JQAVH.no_connection));
            builder.setMessage(context.getResources().getString(Kc.JQAVH.no_internet));
            if (cJRCommonNetworkCall != null) {
                builder.setPositiveButton(context.getResources().getString(Kc.JQAVH.network_retry_yes), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.vipcashback.utils.VI3TfJlk
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        CommonMethods.Companion.tV9jQB5(context, cJRCommonNetworkCall, z10, dialogInterface, i10);
                    }
                });
            } else {
                builder.setPositiveButton(context.getResources().getString(W5.N1vNRFSd.f474ok), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.vipcashback.utils.Gyx10a
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        CommonMethods.Companion.sxIF4R1(dialogInterface, i10);
                    }
                });
            }
            if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
                return null;
            }
            return builder.show();
        }

        public final void qCP0O(final NetworkCustomError error, final FragmentActivity fragmentActivity, final Boolean bool, final Function0 function0) {
            String str;
            String uniqueReference;
            String uniqueReference2;
            String uniqueReference3;
            String uniqueReference4;
            Resources resources;
            Resources resources2;
            byte[] bArr;
            Intrinsics.checkNotNullParameter(error, "error");
            NetworkResponse networkResponse = error.networkResponse;
            if (networkResponse == null || (bArr = networkResponse.data) == null) {
                str = "";
            } else {
                Charset charsetDefaultCharset = Charset.defaultCharset();
                Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
                str = new String(bArr, charsetDefaultCharset);
            }
            if (error.getErrorType() == NetworkCustomError.ErrorType.NoConnectionError && fragmentActivity != null) {
                xAepMXB(this, fragmentActivity, null, false, 4, null);
                return;
            }
            if (error.getStatusCode() == 401 || error.getStatusCode() == 410 || error.getStatusCode() == 403) {
                String name = AJRVIPCashBackActivity.class.getName();
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    name = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getLandingActivityClassName(fragmentActivity);
                }
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().handleError(fragmentActivity, error, name, null, false);
                return;
            }
            String string = null;
            if (net.one97.paytm.vipcashback.helper.N1vNRFSd.zDWsfFRp().aXYSYCVY().equals("p4b") && error.getStatusCode() == 400 && StringsKt.contains$default((CharSequence) str, (CharSequence) "INVALID_TOKEN", false, 2, (Object) null)) {
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().handleError(fragmentActivity, error, AJRVIPCashBackActivity.class.getName(), null, false);
                return;
            }
            String uniqueReference5 = error.getUniqueReference();
            if ((uniqueReference5 != null && StringsKt.contains$default((CharSequence) uniqueReference5, (CharSequence) "PROMO_SUPERCASH_4045", false, 2, (Object) null)) || (((uniqueReference = error.getUniqueReference()) != null && StringsKt.contains$default((CharSequence) uniqueReference, (CharSequence) "PROMO_SUPERCASH_4046", false, 2, (Object) null)) || (((uniqueReference2 = error.getUniqueReference()) != null && StringsKt.contains$default((CharSequence) uniqueReference2, (CharSequence) "PROMO_SUPERCASH_4002", false, 2, (Object) null)) || (((uniqueReference3 = error.getUniqueReference()) != null && StringsKt.contains$default((CharSequence) uniqueReference3, (CharSequence) "PROMO_SUPERCASH_4001", false, 2, (Object) null)) || ((uniqueReference4 = error.getUniqueReference()) != null && StringsKt.contains$default((CharSequence) uniqueReference4, (CharSequence) "PROMO_SUPERCASH_5000", false, 2, (Object) null)))))) {
                p497q7.AXWzg4r.rtsRj(fragmentActivity, error.getAlertTitle(), error.getAlertMessage(), new q7.AXWzg4r.U080F() { // from class: net.one97.paytm.vipcashback.utils.SFMiYa
                    @Override // q7.AXWzg4r.U080F
                    public final void onDialogDismissed() {
                        CommonMethods.Companion.ajI4U(error, bool, fragmentActivity);
                    }
                });
                return;
            }
            if (error.getErrorType() == NetworkCustomError.ErrorType.ParsingError) {
                p497q7.Lx1jI.dalcauvV(fragmentActivity, error.getUrl(), error.getUniqueReference());
                return;
            }
            if (error.getAlertMessage() != null && error.getAlertTitle() != null) {
                p497q7.AXWzg4r.rtsRj(fragmentActivity, error.getAlertTitle(), error.getAlertMessage(), new q7.AXWzg4r.U080F() { // from class: net.one97.paytm.vipcashback.utils.U080F
                    @Override // q7.AXWzg4r.U080F
                    public final void onDialogDismissed() {
                        CommonMethods.Companion.yRhi0ouT(function0, fragmentActivity);
                    }
                });
                return;
            }
            String string2 = (fragmentActivity == null || (resources2 = fragmentActivity.getResources()) == null) ? null : resources2.getString(W5.N1vNRFSd.network_error_message);
            if (fragmentActivity != null && (resources = fragmentActivity.getResources()) != null) {
                string = resources.getString(W5.N1vNRFSd.network_error_heading);
            }
            p497q7.Lx1jI.iu8f9oI(fragmentActivity, string, string2);
        }

        public final void r5PETn(Context context, TextView text, String html) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(html, "html");
            Spanned spannedFromHtml = Html.fromHtml(html, 0);
            Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
            Iterator it2 = ArrayIteratorKt.iterator((URLSpan[]) spannableStringBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class));
            while (it2.hasNext()) {
                asrpyB(context, spannableStringBuilder, (URLSpan) it2.next());
            }
            text.setText(spannableStringBuilder);
            text.setMovementMethod(LinkMovementMethod.getInstance());
        }

        public final boolean rCZ0V(String gratificationType) {
            Intrinsics.checkNotNullParameter(gratificationType, "gratificationType");
            Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
            return mY3jR.eszJ2B0a().equals(gratificationType) || mY3jR.osx7Pl0E().equals(gratificationType) || "COINS".equals(gratificationType) || "UPI".equals(gratificationType) || "PPBL".equals(gratificationType) || "GV_CASHBACK".equals(gratificationType) || "PG_CASHBACK".equals(gratificationType) || "GOLDCOINS".equals(gratificationType);
        }

        public final boolean rD35B(ScratchCardData card) {
            Intrinsics.checkNotNullParameter(card, "card");
            return oZuW0(card) || bJd1xA(card);
        }

        public final void rE2D9ww(Context context, String str, View view, boolean z10, int i10, boolean z11) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(view, "view");
            view.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(context, Mp.XbU7b.cashback_default_background));
            view.invalidate();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int width = view.getWidth();
            if ((context instanceof Activity) && width < 1) {
                width = !z11 ? p497q7.Lx1jI.qTUhfZ((Activity) context) : ((Activity) context).getResources().getDimensionPixelSize(Kc.LNd998w.dimen_320dp);
            }
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            if (dimensionPixelSize <= 0 || width <= 0) {
                return;
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), str, null, 2, null).aXYSYCVY().pv6OM(dimensionPixelSize, width).gbFHS2(null, new N1vNRFSd(view, context, z10));
        }

        public final String rJCQt16(String url, String key, String value) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            if (StringsKt.contains$default((CharSequence) url, (CharSequence) "?", false, 2, (Object) null)) {
                return url + "&" + key + p497q7.SFMiYa.EQUAL_TO + value;
            }
            return url + "?" + key + p497q7.SFMiYa.EQUAL_TO + value;
        }

        public final String rrOpSI(String data, String dateFormat) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
            try {
                return String.valueOf(TimeUnit.DAYS.convert(new Date(Long.parseLong(data)).getTime() - new Date().getTime(), TimeUnit.MILLISECONDS));
            } catch (Exception e10) {
                H8UuVVi.eszJ2B0a(supclA(), "getDaysDifference: failed to calculate date difference", e10);
                return "";
            }
        }

        public final String rtsRj(String str) {
            List listSplit$default;
            String strJoinToString$default;
            return (str == null || (listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null)) == null || (strJoinToString$default = CollectionsKt.joinToString$default(listSplit$default, " ", null, null, 0, null, new Function1() { // from class: net.one97.paytm.vipcashback.utils.VVpVRy
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CommonMethods.Companion.oyaOvpOs((String) obj);
                }
            }, 30, null)) == null) ? "" : strJoinToString$default;
        }

        public final String sMxPLer(long j10, String outputFormat) {
            Intrinsics.checkNotNullParameter(outputFormat, "outputFormat");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(outputFormat, Locale.ENGLISH);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            String str = simpleDateFormat.format(Long.valueOf(j10));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final int sVizei(String str) {
            if (str != null) {
                try {
                    if (str.length() != 0) {
                        return Color.parseColor(str);
                    }
                } catch (Exception e10) {
                    H8UuVVi.eszJ2B0a(supclA(), "getColorFromHexString: invalid color '" + str + "'", e10);
                    return p497q7.SFMiYa.QR_KEY_BLACK;
                }
            }
            return Color.parseColor("#27AE5F");
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:26:0x0058 A[PHI: r1
  0x0058: PHI (r1v7 java.lang.String) = 
  (r1v5 java.lang.String)
  (r1v5 java.lang.String)
  (r1v5 java.lang.String)
  (r1v5 java.lang.String)
  (r1v5 java.lang.String)
  (r1v6 java.lang.String)
  (r1v5 java.lang.String)
  (r1v5 java.lang.String)
 binds: [B:37:0x007b, B:34:0x0072, B:31:0x0069, B:28:0x0060, B:24:0x0054, B:25:0x0056, B:18:0x0044, B:15:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:38:0x007d  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final void sgCXktTD(Context context, String action, ArrayList labels) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(labels, "labels");
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            String str2 = commonUtility.akPTh9t() ? "merchant_cashback" : "cashback_voucher";
            String str3 = commonUtility.akPTh9t() ? "/merchant-vouchers/vouchers-listing" : "/cashback-offers/vouchers-listing";
            String str4 = "my_vouchers";
            switch (action.hashCode()) {
                case -1872335472:
                    if (!action.equals("view_details_clicked")) {
                        str = str3;
                        str4 = "";
                    } else {
                        str = str3;
                    }
                    break;
                case -1342436768:
                    if (!action.equals("filter_clicked")) {
                        str = str3;
                        str4 = "";
                    } else {
                        str = str3;
                    }
                    break;
                case -83714143:
                    if (!action.equals("view_expired_vouchers_clicked")) {
                        str = str3;
                        str4 = "";
                    } else {
                        str = str3;
                    }
                    break;
                case -5158935:
                    if (!action.equals("voucher_card_clicked")) {
                        str = str3;
                        str4 = "";
                    } else {
                        str = str3;
                    }
                    break;
                case 58997147:
                    if (!action.equals("redeem_now_clicked")) {
                        str = str3;
                        str4 = "";
                    } else {
                        if (commonUtility.akPTh9t()) {
                            str3 = "/merchant-vouchers/voucher-code";
                        }
                        str = str3;
                    }
                    break;
                case 541626142:
                    if (!action.equals("voucher_code_copy_clicked")) {
                        str = str3;
                        str4 = "";
                    } else {
                        str = str3;
                    }
                    break;
                case 1823730513:
                    if (!action.equals("apply_filter_clicked")) {
                        str = str3;
                        str4 = "";
                    } else {
                        str = str3;
                    }
                    break;
                default:
                    str = str3;
                    str4 = "";
                    break;
            }
            if (Intrinsics.areEqual(str4, "")) {
                return;
            }
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(context, "my_vouchers", action, labels, "", str, str2);
        }

        public final String supclA() {
            return CommonMethods.aXYSYCVY;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x009c  */
        public final void u4hrVG5i(String activityName, Activity context, Object obj, Function2 listner) {
            Intent intent;
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(listner, "listner");
            if (obj instanceof net.one97.paytm.v2.features.cashbacklanding.model.MY3jR) {
                net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jR = (net.one97.paytm.v2.features.cashbacklanding.model.MY3jR) obj;
                if (mY3jR.getNewOfferData() != null) {
                    intent = new Intent(context, (Class<?>) CashbackCompaignGameDetail.class);
                    intent.putExtra("campaign", mY3jR.getNewOfferData());
                } else if (mY3jR.getActiveOfferData() != null) {
                    intent = new Intent(context, (Class<?>) CashbackCompaignGameDetail.class);
                    intent.putExtra("supercashGame", mY3jR.getActiveOfferData());
                } else {
                    intent = null;
                }
            } else if (obj instanceof CashbackVoucher) {
                intent = new Intent(context, (Class<?>) CashbackVoucherDetailsActivity.class);
                CashbackVoucher cashbackVoucher = (CashbackVoucher) obj;
                intent.putExtra("promocode", cashbackVoucher.getPromocode());
                intent.putExtra("siteid", cashbackVoucher.getSiteId());
                intent.putExtra("voucherid", cashbackVoucher.getTitle());
                intent.putExtra("redemptionType", cashbackVoucher.getRedemptionType());
                intent.putExtra("client", cashbackVoucher.getClient());
            } else if (obj instanceof p411nc.MY3jR) {
                intent = new Intent(context, (Class<?>) CashBackOfferDetailActivity.class);
                intent.putExtra("campaign", (Serializable) obj);
            } else if (obj instanceof p411nc.Jg4Z0Io9) {
                intent = new Intent(context, (Class<?>) CashbackCompaignGameDetail.class);
                intent.putExtra("supercashGame", (Serializable) obj);
            } else {
                intent = null;
            }
            if (activityName.length() > 0 && intent != null) {
                intent.putExtra("activityName", activityName);
            }
            listner.invoke(intent, Boolean.FALSE);
        }

        public final String wZvYQ(int i10, String str) {
            String strReplace$default = null;
            if (i10 > 1) {
                if (str != null) {
                    strReplace$default = StringsKt.replace$default(str, SDKConstants.Amount_KEY, "s", false, 4, (Object) null);
                }
            } else if (str != null) {
                strReplace$default = StringsKt.replace$default(str, SDKConstants.Amount_KEY, "", false, 4, (Object) null);
            }
            return strReplace$default == null ? "" : strReplace$default;
        }

        public final Bitmap wtGiK9b(String file, Context context) {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(context, "context");
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(file, options);
            int iMTWLV = p497q7.Lx1jI.mTWLV(36.0f, context);
            options.inSampleSize = jAM6dcNA(options, iMTWLV, iMTWLV);
            options.inJustDecodeBounds = false;
            return BitmapFactory.decodeFile(file, options);
        }

        public final void wzitIAJ8(AppCompatActivity activity, String str, String str2) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(activity);
            View viewInflate = activity.getLayoutInflater().inflate(Mp.GU39Hcg.cb_offer_details_bottomsheet_lyt, (ViewGroup) null);
            ImageView imageView = viewInflate != null ? (ImageView) viewInflate.findViewById(Mp.W7Cnq5.close) : null;
            if (imageView != null) {
                imageView.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(imageView.getContext(), Mp.LNd998w.color_444444));
            }
            ((TextView) viewInflate.findViewById(Mp.W7Cnq5.title)).setText(str);
            TextView textView = (TextView) viewInflate.findViewById(Mp.W7Cnq5.tnc_text);
            textView.setText(CommonMethods.eszJ2B0a.kOOHmYh(str2, textView));
            ((ImageView) viewInflate.findViewById(Mp.W7Cnq5.close)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.utils.Bv3FS
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CommonMethods.Companion.g6RGH0(bottomSheetDialog, view);
                }
            });
            bottomSheetDialog.setContentView(viewInflate);
            bottomSheetDialog.show();
        }

        public final CJRCommonNetworkCall ydGaB1bU(Context context, PaytmCommonApiListener apiListener, int i10, String action, String screenName, boolean z10) throws JSONException {
            String str;
            IJRPaytmDataModel merchantCashBackMyOfferModel;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(apiListener, "apiListener");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action", action);
            if (z10) {
                String strO2Yc6s8 = Tp.N1vNRFSd.eszJ2B0a.o2Yc6s8();
                str = (strO2Yc6s8 != null ? strO2Yc6s8 : "") + "/" + i10;
                merchantCashBackMyOfferModel = new MerchantCashBackMyOfferModel();
            } else {
                String strXtDvlagA = Tp.N1vNRFSd.eszJ2B0a.xtDvlagA();
                str = strXtDvlagA != null ? strXtDvlagA : "";
                CashBackBaseMyOfferModal cashBackBaseMyOfferModal = new CashBackBaseMyOfferModal();
                jSONObject.put("campaign_id", i10);
                jSONObject.put("campaignId", String.valueOf(i10));
                merchantCashBackMyOfferModel = cashBackBaseMyOfferModal;
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = aNB31q().setType(CJRCommonNetworkCall.MethodType.POST).setUrl(str).setRequestBody(jSONObject.toString()).setRequestHeaders(gOqrBax()).setModel(merchantCashBackMyOfferModel).setScreenName(screenName).setPaytmCommonApiListener(apiListener).build();
            Intrinsics.checkNotNull(cJRCommonNetworkCallBuild);
            return cJRCommonNetworkCallBuild;
        }

        public final void yeAakhkZ(Context context, final ViewGroup rootViewGroup, final CJRCommonNetworkCall cJRCommonNetworkCall) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(rootViewGroup, "rootViewGroup");
            int i10 = Mp.W7Cnq5.layoutNoNetwork;
            if (rootViewGroup.findViewById(i10) == null) {
                final View viewInflate = LayoutInflater.from(context).inflate(Mp.GU39Hcg.layout_cashback_no_network, (ViewGroup) null);
                rootViewGroup.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
                TextView textView = (TextView) viewInflate.findViewById(Mp.W7Cnq5.lblRetry);
                if (textView != null) {
                    textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.utils.Lx1jI
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            CommonMethods.Companion.nCkWf(rootViewGroup, viewInflate, cJRCommonNetworkCall, view);
                        }
                    });
                }
            } else {
                ((ConstraintLayout) rootViewGroup.findViewById(i10)).setVisibility(0);
            }
            View viewFindViewById = rootViewGroup.findViewById(Mp.W7Cnq5.swipeRefresh);
            if (viewFindViewById != null) {
                viewFindViewById.bringToFront();
            }
        }

        public final GradientDrawable yiLiUsMh(String color1, String color2, GradientDrawable.Orientation orientation, int i10, float f10, int i11) {
            Intrinsics.checkNotNullParameter(color1, "color1");
            Intrinsics.checkNotNullParameter(color2, "color2");
            Intrinsics.checkNotNullParameter(orientation, "orientation");
            try {
                GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{Color.parseColor(color1), Color.parseColor(color2)});
                gradientDrawable.setGradientType(i10);
                gradientDrawable.setCornerRadius(f10);
                gradientDrawable.setShape(i11);
                return gradientDrawable;
            } catch (Exception e10) {
                H8UuVVi.eszJ2B0a(supclA(), "getGradientDrawable: color parse failed", e10);
                return null;
            }
        }

        public final SpannableStringBuilder yxejkub(String text, int i10, Context context, boolean z10) {
            StringBuilder sb2;
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(context, "context");
            if (z10) {
                sb2 = new StringBuilder();
                sb2.append(" ");
                sb2.append(text);
            } else {
                sb2 = new StringBuilder();
                sb2.append(text);
                sb2.append(" ");
            }
            String string = sb2.toString();
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10);
            Intrinsics.checkNotNull(drawableOsx7Pl0E);
            drawableOsx7Pl0E.setBounds(0, 0, 35, 35);
            ImageSpan imageSpan = new ImageSpan(drawableOsx7Pl0E, 1);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
            if (z10) {
                spannableStringBuilder.setSpan(imageSpan, 0, 1, 33);
                return spannableStringBuilder;
            }
            spannableStringBuilder.setSpan(imageSpan, string.length() - 1, string.length(), 33);
            return spannableStringBuilder;
        }

        public final String z3luKc(long j10, String outputFormat) {
            Intrinsics.checkNotNullParameter(outputFormat, "outputFormat");
            String str = new SimpleDateFormat(outputFormat, Locale.ENGLISH).format(Long.valueOf(j10));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final boolean zgyCN88q(ScratchCardData scratchCardData) {
            Intrinsics.checkNotNullParameter(scratchCardData, "scratchCardData");
            String str = scratchCardData.originalRedeemptionType;
            Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
            return Intrinsics.areEqual(str, mY3jR.zDWsfFRp()) || Intrinsics.areEqual(str, mY3jR.ivfTYNl()) || Intrinsics.areEqual(str, mY3jR.eszJ2B0a()) || Intrinsics.areEqual(str, mY3jR.osx7Pl0E()) || Intrinsics.areEqual(str, "COINS") || Intrinsics.areEqual(str, "UPI") || Intrinsics.areEqual(str, "PPBL") || Intrinsics.areEqual(str, "GV_CASHBACK") || Intrinsics.areEqual(str, "PG_CASHBACK") || Intrinsics.areEqual(str, "COLLECTIBLE") || Intrinsics.areEqual(str, "MGV") || Intrinsics.areEqual(str, "GOLDCOINS") || Intrinsics.areEqual(str, "SUPERCASH_GAME");
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0056 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:22:0x001c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public final ScratchCardImagesList zlPyDfl() {
            ScratchCardImagesList scratchCardImagesList;
            ScratchCardImagesList scratchCardImagesList2;
            if (CommonMethods.eLbhX59K == null) {
                try {
                    Object objFromJson = new GsonBuilder().create().fromJson(Tp.N1vNRFSd.eszJ2B0a.cNOKsX(), new TypeToken<ScratchCardImagesList>() { // from class: net.one97.paytm.vipcashback.utils.CommonMethods$Companion$getScratchCardListImages$1
                    }.getType());
                    Intrinsics.checkNotNull(objFromJson);
                    scratchCardImagesList = (ScratchCardImagesList) objFromJson;
                } catch (Exception e10) {
                    H8UuVVi.eszJ2B0a(supclA(), "getScratchCardListImages: JSON parse failed", e10);
                    scratchCardImagesList = new ScratchCardImagesList();
                }
                CommonMethods.eLbhX59K = scratchCardImagesList;
                scratchCardImagesList2 = CommonMethods.eLbhX59K;
                if (scratchCardImagesList2 != null) {
                    return scratchCardImagesList2;
                }
            } else {
                ScratchCardImagesList scratchCardImagesList3 = CommonMethods.eLbhX59K;
                if ((scratchCardImagesList3 != null ? scratchCardImagesList3.getScratchCardList() : null) == null) {
                    Object objFromJson2 = new GsonBuilder().create().fromJson(Tp.N1vNRFSd.eszJ2B0a.cNOKsX(), new TypeToken<ScratchCardImagesList>() { // from class: net.one97.paytm.vipcashback.utils.CommonMethods$Companion$getScratchCardListImages$1
                    }.getType());
                    Intrinsics.checkNotNull(objFromJson2);
                    scratchCardImagesList = (ScratchCardImagesList) objFromJson2;
                    CommonMethods.eLbhX59K = scratchCardImagesList;
                    scratchCardImagesList2 = CommonMethods.eLbhX59K;
                    if (scratchCardImagesList2 != null) {
                        return scratchCardImagesList2;
                    }
                } else {
                    ScratchCardImagesList scratchCardImagesList4 = CommonMethods.eLbhX59K;
                    if (scratchCardImagesList4 != null) {
                        return scratchCardImagesList4;
                    }
                }
            }
            return new ScratchCardImagesList();
        }

        public Companion() {
        }

        public final void o2Yc6s8(Context context, CircularImageView ivIcon, boolean z10, String str) {
            Intrinsics.checkNotNullParameter(context, AKXHYEfN.XfSzbmZAd);
            Intrinsics.checkNotNullParameter(ivIcon, "ivIcon");
            ViewGroup.LayoutParams layoutParams = ivIcon.getLayoutParams();
            if (z10) {
                Resources resources = context.getResources();
                int i10 = Kc.LNd998w.dimen_72dp;
                layoutParams.width = resources.getDimensionPixelSize(i10);
                layoutParams.height = context.getResources().getDimensionPixelSize(i10);
            } else {
                Resources resources2 = context.getResources();
                int i11 = Kc.LNd998w.dimen_96dp;
                layoutParams.width = resources2.getDimensionPixelSize(i11);
                layoutParams.height = context.getResources().getDimensionPixelSize(i11);
            }
            ivIcon.setLayoutParams(layoutParams);
            if (TextUtils.isEmpty(str)) {
                ivIcon.setImageResource(Mp.XbU7b.cashback_icon_holder);
            } else {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), str, null, 2, null).aB0u11(Integer.valueOf(Mp.XbU7b.cashback_icon_holder)), ivIcon, null, 2, null);
            }
        }

        public final String myMyVU(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                String str3 = new SimpleDateFormat(str2).format(simpleDateFormat.parse(str));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                return str3;
            } catch (Exception e10) {
                H8UuVVi.eszJ2B0a(supclA(), HKdYpEQOaC.szAx, e10);
                if (str == null) {
                    return "";
                }
                return str;
            }
        }

        public static final void sxIF4R1(DialogInterface dialogInterface, int i10) {
        }
    }

    static {
        String name = CommonMethods.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        aXYSYCVY = name;
    }
}
