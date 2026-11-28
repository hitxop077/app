package net.one97.paytm.pluginupi.common.utils;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ROakya;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ExtensionsKt {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $block;
        final /* synthetic */ long $durationInMills;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(long j10, Function0<Unit> function0, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$durationInMills = j10;
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$durationInMills, this.$block, continuation);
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
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final int aXYSYCVY(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getResources().getDimensionPixelSize(i10);
    }

    public static final void bsO5Vo(TextView textView, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (charSequence == null || charSequence.length() == 0) {
            ZKBAd.eszJ2B0a(textView);
        } else {
            textView.setText(charSequence);
            ZKBAd.osx7Pl0E(textView);
        }
    }

    public static final void c1pvtY(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z10) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    public static final int ceTXybVl(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Color.parseColor(str);
    }

    public static final String d3penA(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return "₹" + str;
    }

    public static final View dUI84(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        View viewFindViewById = activity.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    public static final void eImdmIyv(View view, int i10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i10;
            view.setLayoutParams(layoutParams);
        }
    }

    public static final RadioButton eLbhX59K(RadioGroup radioGroup, int i10) {
        Intrinsics.checkNotNullParameter(radioGroup, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int childCount = radioGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = radioGroup.getChildAt(i11);
            if (childAt instanceof RadioButton) {
                linkedHashMap.put(Integer.valueOf(i11), childAt);
            }
        }
        return (RadioButton) linkedHashMap.get(Integer.valueOf(i10));
    }

    public static final void eTQUrp(Context context, int i10, int i11) {
        if (context == null) {
            return;
        }
        Toast.makeText(context, context.getString(i10), i11).show();
    }

    public static final byte[] egsKh(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        Bitmap bitmapAXYSYCVY = kvnq9ju.AAnYcst.aXYSYCVY(drawable, 0, 0, null, 7, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapAXYSYCVY.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static final String eszJ2B0a(String str, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (!z10) {
            return d3penA(str);
        }
        return str + " coins";
    }

    public static final Spanned f4bPf(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        return spannedFromHtml;
    }

    public static /* synthetic */ void fk0tr(Context context, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        nyeBEo(context, str, i10);
    }

    public static /* synthetic */ void gA0EO(Context context, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        eTQUrp(context, i10, i11);
    }

    public static final int ivfTYNl(Fragment fragment, int i10) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        return fc6oya3h.RFQ3AA8.eLbhX59K(fragment.requireContext(), i10);
    }

    public static final void jAM6dcNA(TextView textView, int i10) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, i10, 0);
    }

    public static final void jdF33N(Fragment fragment, String str, int i10) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        if (str == null || str.length() == 0 || (activity = fragment.getActivity()) == null) {
            return;
        }
        nyeBEo(activity, str, i10);
    }

    public static final void mK94T(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str == null || StringsKt.isBlank(str)) {
            ZKBAd.eszJ2B0a(textView);
            return;
        }
        textView.setText(str);
        textView.setContentDescription(str);
        ZKBAd.osx7Pl0E(textView);
    }

    public static final void mTWLV(View view, String str, String str2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (str != null) {
            if (str2 == null) {
                str2 = "";
            }
            str2 = String.format(str, Arrays.copyOf(new Object[]{str2}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        } else if (str2 == null) {
            str2 = "";
        }
        view.setContentDescription(str2);
    }

    public static /* synthetic */ void n84TFkA9(View view, Integer num, Integer num2, Integer num3, Integer num4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            num2 = null;
        }
        if ((i10 & 4) != 0) {
            num3 = null;
        }
        if ((i10 & 8) != 0) {
            num4 = null;
        }
        oyaOvpOs(view, num, num2, num3, num4);
    }

    public static final void nyeBEo(Context context, String msg, int i10) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Toast.makeText(context, msg, i10).show();
    }

    public static final String oZ7qYn(JsonObject jsonObject, String key) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        JsonElement jsonElement = jsonObject.get(key);
        if (jsonElement != null) {
            return jsonElement.getAsString();
        }
        return null;
    }

    public static final boolean osx7Pl0E(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getVisibility() == 0;
    }

    public static final void oyaOvpOs(View view, Integer num, Integer num2, Integer num3, Integer num4) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.setMargins(num != null ? num.intValue() : marginLayoutParams.leftMargin, num2 != null ? num2.intValue() : marginLayoutParams.topMargin, num3 != null ? num3.intValue() : marginLayoutParams.rightMargin, num4 != null ? num4.intValue() : marginLayoutParams.rightMargin);
        view.setLayoutParams(marginLayoutParams);
    }

    public static final String q1ORKN(CharSequence charSequence) {
        return (charSequence == null || charSequence.length() == 0) ? "" : charSequence.toString();
    }

    public static final boolean qLLw0g(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getVisibility() == 0;
    }

    public static /* synthetic */ void rJCQt16(View view, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = SDKConstants.Amount_KEY;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        mTWLV(view, str, str2);
    }

    public static final void rjljd6i(Activity activity, Fragment fragment, boolean z10, boolean z11, int i10) {
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E == null || activity == null) {
            return;
        }
        Intent intent = activity.getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        Intrinsics.checkNotNull(extras);
        rfq3aa8Osx7Pl0E.gA0EO(activity, null, fragment, extras, null, z10, z11, i10);
    }

    public static final void rtsRj(TextView textView, int i10) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setCompoundDrawablesWithIntrinsicBounds(i10, 0, 0, 0);
    }

    public static final void sMxPLer(View view, int i10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), i10);
    }

    public static final void uTIfLNK0(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        SpannableString spannableString = new SpannableString(textView.getText());
        Iterator it2 = ArrayIteratorKt.iterator(spannableString.getSpans(0, spannableString.length(), URLSpan.class));
        while (it2.hasNext()) {
            URLSpan uRLSpan = (URLSpan) it2.next();
            final String url = uRLSpan.getURL();
            spannableString.setSpan(new URLSpan(url) { // from class: net.one97.paytm.pluginupi.common.utils.ExtensionsKt$removeLinksUnderline$1
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds2) {
                    Intrinsics.checkNotNullParameter(ds2, "ds");
                    super.updateDrawState(ds2);
                    ds2.setUnderlineText(false);
                }
            }, spannableString.getSpanStart(uRLSpan), spannableString.getSpanEnd(uRLSpan), 0);
        }
        textView.setText(spannableString);
    }

    public static final Uri uYRSwDm(Uri uri) {
        if (uri == null) {
            return null;
        }
        try {
            return Uri.parse(ZTkvew3.d3penA(uri.toString()));
        } catch (Exception unused) {
            return uri;
        }
    }

    public static final void wtGiK9b(Fragment fragment, int i10, int i11) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            eTQUrp(activity, i10, i11);
        }
    }

    public static final IDClkQ0 yxejkub(View view, long j10, Function0 block) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        androidx.lifecycle.RkdvoZ rkdvoZEszJ2B0a = ROakya.eszJ2B0a(view);
        if (rkdvoZEszJ2B0a != null) {
            return kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.H8UuVVi.eszJ2B0a(rkdvoZEszJ2B0a.getLifecycle()), Q5YIo.eLbhX59K(), null, new MY3jR(j10, block, null), 2, null);
        }
        return null;
    }

    public static /* synthetic */ void z3luKc(Fragment fragment, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        jdF33N(fragment, str, i10);
    }

    public static final int zDWsfFRp(RadioGroup radioGroup) {
        Intrinsics.checkNotNullParameter(radioGroup, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int childCount = radioGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = radioGroup.getChildAt(i10);
            if (childAt instanceof RadioButton) {
                linkedHashMap.put(Integer.valueOf(i10), childAt);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((RadioButton) entry.getValue()).isChecked()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Pair pair = (Pair) CollectionsKt.firstOrNull(MapsKt.toList(linkedHashMap2));
        if (pair != null) {
            return ((Number) pair.getFirst()).intValue();
        }
        return -1;
    }

    public static final String zPJpxWz(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }
}
