package com.paytm.android.ebd.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Animation;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.textfield.TextInputLayout;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.storefront.common.ViewUtils;
import p523r3.PaytmLogoConfiguration;
import p523r3.ScreenLogoConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class HicDZW {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AnimatorListenerAdapter {
        public final /* synthetic */ View eszJ2B0a;

        public AAnYcst(View view) {
            this.eszJ2B0a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.eszJ2B0a.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function3 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            return new LNd998w(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ ViewGroup njNibPNp;
        public final /* synthetic */ kotlinx.coroutines.flow.ItX6BnZf vo5p9AUA;

        public MY3jR(ViewGroup viewGroup, kotlinx.coroutines.flow.ItX6BnZf itX6BnZf) {
            this.njNibPNp = viewGroup;
            this.vo5p9AUA = itX6BnZf;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Object value;
            this.njNibPNp.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            boolean z10 = this.njNibPNp.getHeight() < (this.njNibPNp.getChildAt(0).getHeight() + this.njNibPNp.getPaddingTop()) + this.njNibPNp.getPaddingBottom();
            kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.vo5p9AUA;
            do {
                value = itX6BnZf.getValue();
                ((Boolean) value).getClass();
            } while (!itX6BnZf.compareAndSet(value, Boolean.valueOf(z10)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends View.AccessibilityDelegate {
        public final /* synthetic */ String eszJ2B0a;

        public N1vNRFSd(String str) {
            this.eszJ2B0a = str;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.setText(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function3 {
        final /* synthetic */ Function2<Object, Object, Object> $transform;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Function2<Object, Object, Object> function2, Continuation<? super RFQ3AA8> continuation) {
            super(3, continuation);
            this.$transform = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$transform.invoke(this.L$0, this.L$1);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Continuation<Object> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$transform, continuation);
            rfq3aa8.L$0 = obj;
            rfq3aa8.L$1 = obj2;
            return rfq3aa8.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements B7.RFQ3AA8 {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ com.paytm.android.pd.databinding.Gyx10a eszJ2B0a;

        public W7Cnq5(com.paytm.android.pd.databinding.Gyx10a gyx10a, Context context) {
            this.eszJ2B0a = gyx10a;
            this.aXYSYCVY = context;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            if (drawable != null) {
                this.eszJ2B0a.vo5p9AUA.setImageDrawable(drawable);
            } else {
                this.eszJ2B0a.vo5p9AUA.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this.aXYSYCVY, p760z3.Lx1jI.ic_powered_by_upi_logo_new));
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            this.eszJ2B0a.vo5p9AUA.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this.aXYSYCVY, p760z3.Lx1jI.ic_powered_by_upi_logo_new));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $block;
        final /* synthetic */ long $durationInMills;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(long j10, Function0<Unit> function0, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$durationInMills = j10;
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$durationInMills, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = this.$durationInMills;
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$block.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void aNB31q(com.paytm.android.pd.databinding.Gyx10a gyx10a, String screenName, boolean z10, Context context) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(context, "context");
        if (gyx10a == null) {
            return;
        }
        try {
            PaytmLogoConfiguration paytmLogoConfigurationSgXstV = p760z3.AAnYcst.zDWsfFRp.eszJ2B0a().eLbhX59K().aXYSYCVY().sgXstV();
            ScreenLogoConfig ebd = paytmLogoConfigurationSgXstV != null ? paytmLogoConfigurationSgXstV.getEbd() : null;
            if (ebd == null) {
                gyx10a.gmzPK.setVisibility(0);
                gyx10a.vo5p9AUA.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, p760z3.Lx1jI.ic_powered_by_upi_logo_new));
                return;
            }
            if (!ebd.getEnabled()) {
                gyx10a.gmzPK.setVisibility(8);
                return;
            }
            gyx10a.gmzPK.setVisibility(0);
            Integer containerMaxHeight = ebd.getContainerMaxHeight();
            if (containerMaxHeight != null) {
                gyx10a.vo5p9AUA.setMaxHeight((int) ((containerMaxHeight.intValue() * context.getResources().getDisplayMetrics().density) + 0.5f));
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context2 = gyx10a.vo5p9AUA.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context2).bJd1xA("PAYTM_DISCOVERY", screenName), z10 ? ebd.getDarkThemeUrl() : ebd.getLightThemeUrl(), null, 2, null).gbFHS2(null, new W7Cnq5(gyx10a, context));
            if (ebd.getStripEnabled()) {
                try {
                    gyx10a.gmzPK.setBackgroundColor(Yc.XbU7b.eszJ2B0a.eszJ2B0a(context, p760z3.GU39Hcg.surface1, fc6oya3h.RFQ3AA8.eLbhX59K(context, p760z3.HicDZW.color_upi_logo_background)));
                    int i10 = (int) ((10 * context.getResources().getDisplayMetrics().density) + 0.5f);
                    gyx10a.gmzPK.setPadding(0, i10, 0, i10);
                } catch (Exception e10) {
                    e10.toString();
                }
            }
        } catch (Exception unused) {
            gyx10a.gmzPK.setVisibility(8);
        }
    }

    public static final MPCChatSourceTracker bsO5Vo(String str, CJRCommonNetworkCall.VerticalId verticalId, Map map) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(map, "map");
        return new MPCChatSourceTracker(str, verticalId, map, null, 8, null);
    }

    public static final void bzHsCEa(View view) {
        Animation animation;
        if (view != null && (animation = view.getAnimation()) != null) {
            animation.cancel();
        }
        if (view != null) {
            view.clearAnimation();
        }
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public static final String c1pvtY(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile("[A-Z]{4}[0][A-Z0-9]{6}").matcher(input);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        while (matcher.find()) {
            String strGroup = matcher.group();
            Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
            arrayList.add(StringsKt.trim((CharSequence) StringsKt.replace$default(strGroup, "\\s", "", false, 4, (Object) null)).toString());
        }
        Matcher matcher2 = Pattern.compile("[a-zA-Z]{4}[0][a-zA-Z0-9]{6}").matcher(input);
        while (matcher2.find()) {
            String strGroup2 = matcher2.group();
            Intrinsics.checkNotNullExpressionValue(strGroup2, "group(...)");
            arrayList.add(StringsKt.trim((CharSequence) StringsKt.replace$default(strGroup2, "\\s", "", false, 4, (Object) null)).toString());
        }
        if (arrayList.size() <= 0) {
            return "";
        }
        Object obj = arrayList.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (String) obj;
    }

    public static final String ceTXybVl(CharSequence charSequence) {
        return (charSequence == null || charSequence.length() == 0) ? "" : charSequence.toString();
    }

    public static final void d3penA(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int width = view.getWidth() / 2;
        int height = view.getHeight() / 2;
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, width, height, 0.0f, (float) Math.hypot(width, height));
        view.setVisibility(0);
        animatorCreateCircularReveal.start();
    }

    public static /* synthetic */ SpannableStringBuilder dUI84(String str, int i10, Context context, Integer num, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            num = null;
        }
        return osx7Pl0E(str, i10, context, num);
    }

    public static final String eImdmIyv(Activity activity) {
        ClipData.Item itemAt;
        CharSequence charSequenceCoerceToText;
        CharSequence charSequence = "";
        if (activity == null || activity.isFinishing()) {
            return "";
        }
        Object systemService = activity.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
        if (primaryClip != null && (itemAt = primaryClip.getItemAt(0)) != null && (charSequenceCoerceToText = itemAt.coerceToText(activity)) != null) {
            charSequence = charSequenceCoerceToText;
        }
        return charSequence.toString();
    }

    public static final boolean eTQUrp(Fragment fragment) {
        View view;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Context context = fragment.getContext();
        Object systemService = context != null ? context.getSystemService("input_method") : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || (view = activity.getCurrentFocus()) == null) {
            view = new View(fragment.getContext());
        }
        return inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static final void egsKh(androidx.lifecycle.AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<this>");
        afGFIA.setValue(afGFIA.getValue());
    }

    public static final IDClkQ0 f4bPf(View view, long j10, Function0 block) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        androidx.lifecycle.RkdvoZ rkdvoZEszJ2B0a = androidx.lifecycle.ROakya.eszJ2B0a(view);
        if (rkdvoZEszJ2B0a != null) {
            return kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.H8UuVVi.eszJ2B0a(rkdvoZEszJ2B0a.getLifecycle()), kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new XbU7b(j10, block, null), 2, null);
        }
        return null;
    }

    public static final boolean fIz14cTt(final View view, final boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.post(new Runnable() { // from class: com.paytm.android.ebd.utils.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                HicDZW.sVizei(view, z10);
            }
        });
    }

    public static final void fk0tr(TextView textView, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (charSequence == null) {
            charSequence = "";
        }
        textView.setText(charSequence);
    }

    public static final boolean gA0EO(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        return textView.getPaint().measureText(str) >= ((float) textView.getMeasuredWidth());
    }

    public static final void gOqrBax(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation(p760z3.U080F.payments_loader);
            lottieAnimationView.setRepeatCount(-1);
            lottieAnimationView.playAnimation();
        }
    }

    public static final void hOK23P5(Activity activity, View view) {
        try {
            Result.Companion companion = Result.INSTANCE;
            Object systemService = activity != null ? activity.getSystemService("input_method") : null;
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            Result.m429constructorimpl(inputMethodManager != null ? Boolean.valueOf(inputMethodManager.showSoftInput(view, 1)) : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public static final void jAM6dcNA(TextInputLayout textInputLayout, boolean z10, String str) {
        Intrinsics.checkNotNullParameter(textInputLayout, "<this>");
        textInputLayout.setErrorEnabled(z10);
        if (!z10 || str == null) {
            str = null;
        }
        textInputLayout.setError(str);
    }

    public static final void jNLC3lHE(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setVisibility(8);
        }
    }

    public static final boolean jdF33N(long j10) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
        return Intrinsics.areEqual(simpleDateFormat.format(Long.valueOf(j10)), simpleDateFormat.format(Long.valueOf(System.currentTimeMillis())));
    }

    public static final void kOOHmYh(TextInputLayout textInputLayout, boolean z10, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(textInputLayout, "<this>");
        textInputLayout.setHelperTextEnabled(z10);
        if (!z10 || charSequence == null) {
            charSequence = null;
        }
        textInputLayout.setHelperText(charSequence);
    }

    public static final void m7KrVcu(View target, boolean z10) {
        Intrinsics.checkNotNullParameter(target, "target");
        target.setVisibility(z10 ? 0 : 8);
    }

    public static final void mK94T(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        p760z3.AAnYcst.zDWsfFRp.eszJ2B0a().eLbhX59K().oyaOvpOs().showSessionTimeoutAlert(activity, null, null, new NetworkCustomError(), true, true);
    }

    public static final void mTWLV(LottieAnimationView view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (z10) {
            gOqrBax(view);
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
            jNLC3lHE(view);
        }
    }

    public static final void myMyVU(View view, int i10, final Function1 onSafeClick) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onSafeClick, "onSafeClick");
        view.setOnClickListener(new Bv3FS(i10, new Function1() { // from class: com.paytm.android.ebd.utils.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.ydGaB1bU(onSafeClick, (View) obj);
            }
        }));
    }

    public static final String n84TFkA9(String ifsc) {
        String strIvfTYNl;
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        if (TextUtils.isEmpty(ifsc) || ifsc.length() <= 4 || (strIvfTYNl = p760z3.AAnYcst.zDWsfFRp.eszJ2B0a().eLbhX59K().aXYSYCVY().ivfTYNl()) == null) {
            return null;
        }
        if (ifsc.length() > 3) {
            ifsc = ifsc.substring(0, 4);
            Intrinsics.checkNotNullExpressionValue(ifsc, "substring(...)");
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = ifsc.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        try {
            String string = Uri.parse(strIvfTYNl).buildUpon().appendPath(upperCase + ".png").build().toString();
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final boolean nyeBEo(long j10) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy", Locale.ENGLISH);
        return Intrinsics.areEqual(simpleDateFormat.format(Long.valueOf(System.currentTimeMillis())), simpleDateFormat.format(Long.valueOf(j10)));
    }

    public static final int oZ7qYn(int i10, int i11, String currentTextInField) {
        Intrinsics.checkNotNullParameter(currentTextInField, "currentTextInField");
        String strSubstring = currentTextInField.substring(0, i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int length = new Regex(" ").replace(strSubstring, "").length();
        String strSubstring2 = currentTextInField.substring(i10, i11 + i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return length + new Regex(" ").replace(strSubstring2, "").length();
    }

    public static final SpannableStringBuilder osx7Pl0E(String label, int i10, Context context, Integer num) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(context, "context");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(label);
        try {
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10);
            if (num != null) {
                int iIntValue = num.intValue();
                if (drawableOsx7Pl0E != null) {
                    drawableOsx7Pl0E.setTint(iIntValue);
                }
            }
            if (drawableOsx7Pl0E != null) {
                drawableOsx7Pl0E.setBounds(ViewUtils.convertDpToPixel(4.0f, context), 0, ViewUtils.convertDpToPixel(17.0f, context), ViewUtils.convertDpToPixel(13.0f, context));
            }
            if (drawableOsx7Pl0E != null) {
                spannableStringBuilder.append(" ", new ImageSpan(drawableOsx7Pl0E, 2), 0);
            }
        } catch (Exception unused) {
        }
        return spannableStringBuilder;
    }

    public static final String oyaOvpOs(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile("\\b[0-9]{11,18}\\b").matcher(input);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        while (matcher.find()) {
            String strGroup = matcher.group();
            Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
            arrayList.add(StringsKt.trim((CharSequence) StringsKt.replace$default(strGroup, "\\s", "", false, 4, (Object) null)).toString());
        }
        Matcher matcher2 = Pattern.compile("\\b[0-9]{8,9}\\b").matcher(input);
        while (matcher2.find()) {
            String strGroup2 = matcher2.group();
            Intrinsics.checkNotNullExpressionValue(strGroup2, "group(...)");
            arrayList.add(StringsKt.trim((CharSequence) StringsKt.replace$default(strGroup2, "\\s", "", false, 4, (Object) null)).toString());
        }
        Matcher matcher3 = Pattern.compile("\\b\\d{3,}\\s+\\d{3,}\\s{0,}\\d{0,}\\b").matcher(input);
        while (matcher3.find()) {
            String strGroup3 = matcher3.group();
            Intrinsics.checkNotNullExpressionValue(strGroup3, "group(...)");
            arrayList.add(StringsKt.trim((CharSequence) StringsKt.replace$default(strGroup3, "\\s", "", false, 4, (Object) null)).toString());
        }
        Matcher matcher4 = Pattern.compile("\\b[0-9]{10}\\b").matcher(input);
        while (matcher4.find()) {
            String strGroup4 = matcher4.group();
            Intrinsics.checkNotNullExpressionValue(strGroup4, "group(...)");
            arrayList.add(StringsKt.trim((CharSequence) StringsKt.replace$default(strGroup4, "\\s", "", false, 4, (Object) null)).toString());
        }
        Matcher matcher5 = Pattern.compile("\\b[A-Z0-9a-z]{11,18}\\b").matcher(input);
        while (matcher5.find()) {
            String strGroup5 = matcher5.group();
            Intrinsics.checkNotNullExpressionValue(strGroup5, "group(...)");
            arrayList.add(StringsKt.trim((CharSequence) StringsKt.replace$default(strGroup5, "\\s", "", false, 4, (Object) null)).toString());
        }
        if (arrayList.size() <= 0) {
            return "";
        }
        Object obj = arrayList.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (String) obj;
    }

    public static final void q1ORKN(View view, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = iIntValue;
        view.setLayoutParams(layoutParams);
    }

    public static /* synthetic */ void qLLw0g(View view, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 350;
        }
        zPJpxWz(view, j10);
    }

    public static final int rJCQt16(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getResources().getDimensionPixelSize(i10);
    }

    public static final kotlinx.coroutines.flow.CWlPQz9u rjljd6i(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(Boolean.FALSE);
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(new MY3jR(viewGroup, itX6BnZfEszJ2B0a));
        return itX6BnZfEszJ2B0a;
    }

    public static final void rrOpSI(final View view, final Activity activity) {
        if (view == null || !view.isEnabled()) {
            return;
        }
        view.requestFocus();
        view.postDelayed(new Runnable() { // from class: com.paytm.android.ebd.utils.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                HicDZW.hOK23P5(activity, view);
            }
        }, 300L);
    }

    public static final View.AccessibilityDelegate rtsRj(String str) {
        return new N1vNRFSd(str);
    }

    public static final int sMxPLer(int i10, int i11, String formattedString) {
        Intrinsics.checkNotNullParameter(formattedString, "formattedString");
        int i12 = i10 + i11;
        String strSubstring = formattedString.substring(0, i12);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int iAbs = Math.abs((StringsKt.split$default((CharSequence) strSubstring, new String[]{" "}, false, 0, 6, (Object) null).size() - 1) - i11);
        return iAbs != 0 ? sMxPLer(i10, i11 + iAbs, formattedString) : i12;
    }

    public static final void sVizei(View view, boolean z10) {
        try {
            Result.Companion companion = Result.INSTANCE;
            if (!z10) {
                view.setVisibility(8);
            } else if (view.getVisibility() != 0) {
                d3penA(view);
            }
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public static /* synthetic */ void sgXstV(View view, int i10, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 2000;
        }
        myMyVU(view, i10, function1);
    }

    public static final boolean uTIfLNK0(final View view, final boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.post(new Runnable() { // from class: com.paytm.android.ebd.utils.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                HicDZW.uYRSwDm(view, z10);
            }
        });
    }

    public static final void uYRSwDm(View view, boolean z10) {
        try {
            Result.Companion companion = Result.INSTANCE;
            if (z10) {
                view.setVisibility(0);
            } else {
                qLLw0g(view, 0L, 1, null);
            }
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public static final com.paytm.android.ebd.utils.RFQ3AA8 wZvYQ(long j10) {
        boolean zJdF33N = jdF33N(j10);
        boolean zJdF33N2 = jdF33N(TimeUnit.DAYS.toMillis(1L) + j10);
        if (zJdF33N) {
            String str = new SimpleDateFormat("h:mm a", Locale.ENGLISH).format(Long.valueOf(j10));
            Intrinsics.checkNotNull(str);
            return new com.paytm.android.ebd.utils.RFQ3AA8(zJdF33N, zJdF33N2, str);
        }
        if (zJdF33N2) {
            return new com.paytm.android.ebd.utils.RFQ3AA8(zJdF33N, zJdF33N2, "Yesterday");
        }
        String str2 = (nyeBEo(j10) ? new SimpleDateFormat("dd MMM", Locale.ENGLISH) : new SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH)).format(Long.valueOf(j10));
        Intrinsics.checkNotNull(str2);
        return new com.paytm.android.ebd.utils.RFQ3AA8(zJdF33N, zJdF33N2, str2);
    }

    public static final void wtGiK9b(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z10 ? 4 : 0);
    }

    public static final Unit ydGaB1bU(Function1 function1, View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        function1.invoke(v10);
        return Unit.INSTANCE;
    }

    public static final String yiLiUsMh(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return CollectionsKt.joinToString$default(StringsKt.chunked(StringsKt.replace$default(str, " ", "", false, 4, (Object) null), 4), " ", null, null, 0, null, null, 62, null);
    }

    public static final kotlinx.coroutines.flow.CWlPQz9u yxejkub(kotlinx.coroutines.flow.CWlPQz9u flow1, kotlinx.coroutines.flow.CWlPQz9u flow2, kotlinx.coroutines.QLaNltKD scope, kotlinx.coroutines.flow.UvR31Td sharingStarted, Function2 transform) {
        Intrinsics.checkNotNullParameter(flow1, "flow1");
        Intrinsics.checkNotNullParameter(flow2, "flow2");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(sharingStarted, "sharingStarted");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return kotlinx.coroutines.flow.Lx1jI.akPTh9t(kotlinx.coroutines.flow.Lx1jI.dUI84(kotlinx.coroutines.flow.Lx1jI.q1ORKN(flow1, flow2, new RFQ3AA8(transform, null)), new LNd998w(null)), scope, sharingStarted, transform.invoke(flow1.getValue(), flow2.getValue()));
    }

    public static final void z3luKc(ImageView imageView, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (!z10 || str == null || str.length() == 0) {
            imageView.setVisibility(8);
            imageView.setImageDrawable(null);
            return;
        }
        imageView.setVisibility(0);
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).asrpyB(false).e13FQ6(true), str, null, 2, null), imageView, null, 2, null);
    }

    public static final void zPJpxWz(final View view, long j10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getMeasuredHeight(), 0);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.paytm.android.ebd.utils.W7Cnq5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                HicDZW.q1ORKN(view, valueAnimator);
            }
        });
        valueAnimatorOfInt.setDuration(j10);
        valueAnimatorOfInt.addListener(new AAnYcst(view));
        valueAnimatorOfInt.start();
    }
}
