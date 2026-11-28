package net.one97.paytm.passbook.utility;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.JsonObject;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.S104V;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class NUIvmoc {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class AAnYcst implements View.OnClickListener {
        public final /* synthetic */ Function0 gmzPK;
        public long njNibPNp;
        public final /* synthetic */ long vo5p9AUA;

        public AAnYcst(long j10, Function0 function0) {
            this.vo5p9AUA = j10;
            this.gmzPK = function0;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SystemClock.elapsedRealtime() - this.njNibPNp < this.vo5p9AUA) {
                return;
            }
            this.gmzPK.invoke();
            this.njNibPNp = SystemClock.elapsedRealtime();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class RFQ3AA8 extends androidx.activity.ZKBAd {
        public final /* synthetic */ Activity aXYSYCVY;
        public final /* synthetic */ Function0 eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Function0 function0, Activity activity) {
            super(true);
            this.eszJ2B0a = function0;
            this.aXYSYCVY = activity;
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            if (((Boolean) this.eszJ2B0a.invoke()).booleanValue()) {
                return;
            }
            remove();
            NUIvmoc.sgXstV(this.aXYSYCVY);
        }
    }

    public static /* synthetic */ void aNB31q(TextView textView, String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            num = null;
        }
        if ((i10 & 8) != 0) {
            num2 = null;
        }
        if ((i10 & 16) != 0) {
            num3 = null;
        }
        if ((i10 & 32) != 0) {
            num4 = null;
        }
        ydGaB1bU(textView, str, str2, num, num2, num3, num4);
    }

    public static final Spanned akPTh9t(Spanned spanned) {
        SpannableStringBuilder spannableStringBuilder;
        Intrinsics.checkNotNullParameter(spanned, "<this>");
        if (spanned instanceof SpannableStringBuilder) {
            while (true) {
                spannableStringBuilder = (SpannableStringBuilder) spanned;
                if (spannableStringBuilder.length() <= 0 || !CharsKt.isWhitespace(spannableStringBuilder.charAt(spannableStringBuilder.length() - 1))) {
                    break;
                }
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            while (spannableStringBuilder.length() > 0 && CharsKt.isWhitespace(spannableStringBuilder.charAt(0))) {
                spannableStringBuilder.delete(0, 1);
            }
        }
        return spanned;
    }

    public static /* synthetic */ void bsO5Vo(ImageView imageView, Object obj, boolean z10, int i10, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        if ((i11 & 4) != 0) {
            Lx1jI lx1jI = Lx1jI.eszJ2B0a;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            i10 = lx1jI.eszJ2B0a(22.0f, context);
        }
        oyaOvpOs(imageView, obj, z10, i10);
    }

    public static final void bzHsCEa(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z10 ? 0 : 4);
    }

    public static final void c1pvtY(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z10 ? 0 : 8);
    }

    public static final void ceTXybVl(ImageView imageView, Bitmap resource) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(resource, "resource");
        ImageView imageView2 = dUI84(resource) ? imageView : null;
        if (imageView2 != null) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), resource, null, 2, null).oZ7qYn(), imageView2, null, 2, null) != null) {
                return;
            }
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context2 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context2), resource, null, 2, null).gGesuy64(p497q7.Lx1jI.mTWLV(22.0f, imageView.getContext()), 0, z7.RFQ3AA8.MY3jR.ALL), imageView, null, 2, null);
    }

    public static final String d3penA(double d10) {
        try {
            DecimalFormat decimalFormat = new DecimalFormat();
            if (Double.compare(d10 % ((double) 1), 0) == 0) {
                decimalFormat.applyPattern("############0.##");
            } else {
                decimalFormat.applyPattern("############0.00");
            }
            return decimalFormat.format(d10);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final boolean dUI84(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        return ((int) (((float) bitmap.getWidth()) / ((float) bitmap.getHeight()))) <= 1;
    }

    public static /* synthetic */ void eImdmIyv(View view, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        c1pvtY(view, z10);
    }

    public static /* synthetic */ View eTQUrp(ViewGroup viewGroup, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return mK94T(viewGroup, i10, z10);
    }

    public static final boolean egsKh(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getVisibility() == 0;
    }

    public static final String f4bPf(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, " ", 0, false, 6, (Object) null);
        return iLastIndexOf$default != -1 ? StringsKt.removeRange((CharSequence) str, iLastIndexOf$default, str.length()).toString() : str;
    }

    public static final void fIz14cTt(View view, Integer num, Integer num2, Integer num3, Integer num4) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.setMargins(num != null ? num.intValue() : marginLayoutParams.leftMargin, num2 != null ? num2.intValue() : marginLayoutParams.topMargin, num3 != null ? num3.intValue() : marginLayoutParams.rightMargin, num4 != null ? num4.intValue() : marginLayoutParams.rightMargin);
        view.setLayoutParams(marginLayoutParams);
    }

    public static final Unit fk0tr() {
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void gA0EO(String str, Function1 function1, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function0 = new Function0() { // from class: net.one97.paytm.passbook.utility.VI3TfJlk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NUIvmoc.fk0tr();
                }
            };
        }
        jdF33N(str, function1, function0);
    }

    public static /* synthetic */ void gOqrBax(TextView textView, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        yiLiUsMh(textView, str, z10);
    }

    public static final void hOK23P5(Throwable th2) {
        Ac.HicDZW.zDWsfFRp(th2);
    }

    public static final String ivfTYNl(double d10) {
        try {
            DecimalFormat decimalFormat = new DecimalFormat();
            if (Double.compare(d10 % ((double) 1), 0) == 0) {
                decimalFormat.applyPattern("##,##,##,##,##,##0.##");
            } else {
                decimalFormat.applyPattern("##,##,##,##,##,##0.00");
            }
            return decimalFormat.format(d10);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void jAM6dcNA(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void jNLC3lHE(Context context, String msg) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Toast.makeText(context, msg, 0).show();
    }

    public static final void jdF33N(String str, Function1 action, Function0 error) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(error, "error");
        if (str == null || str.length() == 0) {
            error.invoke();
        } else {
            action.invoke(str);
        }
    }

    public static final String kOOHmYh(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0) {
            return str;
        }
        String str2 = "";
        for (String str3 : (String[]) StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null).toArray(new String[0])) {
            str2 = str2 + wZvYQ(str3) + " ";
        }
        return str2;
    }

    public static final void m7KrVcu(final LottieAnimationView lottieAnimationView, String url) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        final com.airbnb.lottie.ZTkvew3 zTkvew3Fk0tr = com.airbnb.lottie.AXWzg4r.fk0tr(lottieAnimationView.getContext(), url);
        zTkvew3Fk0tr.zDWsfFRp(new com.airbnb.lottie.YcaGN() { // from class: net.one97.paytm.passbook.utility.U080F
            @Override // com.airbnb.lottie.YcaGN
            public final void onResult(Object obj) {
                NUIvmoc.rrOpSI(zTkvew3Fk0tr, lottieAnimationView, (com.airbnb.lottie.HicDZW) obj);
            }
        });
    }

    public static final View mK94T(ViewGroup viewGroup, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i10, viewGroup, z10);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static final List mTWLV(List list) {
        List list2 = list;
        return (list2 == null || list2.isEmpty()) ? new ArrayList() : list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void myMyVU(Activity activity, Function0 callback) {
        androidx.activity.EY5bX onBackPressedDispatcher;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null || (onBackPressedDispatcher = fragmentActivity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.rjljd6i((androidx.lifecycle.RkdvoZ) activity, new RFQ3AA8(callback, activity));
    }

    public static final void n84TFkA9(ImageView imageView, String str, int i10) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), str, null, 2, null).aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)).oZ7qYn(), imageView, null, 2, null);
    }

    public static final void nyeBEo(RecyclerView recyclerView, RecyclerView.GU39Hcg adapter) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        sVizei(recyclerView);
        recyclerView.setAdapter(adapter);
    }

    public static final boolean oZ7qYn(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (TextUtils.isDigitsOnly(str)) {
            return true;
        }
        try {
            Double.parseDouble(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final String osx7Pl0E(double d10) {
        try {
            DecimalFormat decimalFormat = new DecimalFormat();
            decimalFormat.applyPattern("##,##,##,##,##,###.00");
            String str = decimalFormat.format(d10);
            Intrinsics.checkNotNull(str);
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) ".00", false, 2, (Object) null)) {
                return str;
            }
            Intrinsics.checkNotNull(str);
            String strReplace$default = StringsKt.replace$default(str, ".00", "", false, 4, (Object) null);
            return TextUtils.isEmpty(strReplace$default) ? "0" : strReplace$default;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void oyaOvpOs(ImageView imageView, Object obj, boolean z10, int i10) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        eImdmIyv(imageView, false, 1, null);
        if (z10) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), obj, null, 2, null).oZ7qYn(), imageView, null, 2, null);
            return;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context2 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context2), obj, null, 2, null).gGesuy64(i10, 0, z7.RFQ3AA8.MY3jR.ALL), imageView, null, 2, null);
    }

    public static final String q1ORKN(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return p497q7.VVpVRy.zDWsfFRp(context.getApplicationContext());
    }

    public static final int qLLw0g(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getResources().getDimensionPixelSize(i10);
    }

    public static final String rJCQt16(JsonObject jsonObject, String key) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!jsonObject.has(key)) {
            return "";
        }
        String asString = jsonObject.get(key).getAsString();
        Intrinsics.checkNotNull(asString);
        return asString;
    }

    public static final void rjljd6i(View view, long j10, Function0 action) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        view.setOnClickListener(new AAnYcst(j10, action));
    }

    public static final void rrOpSI(com.airbnb.lottie.ZTkvew3 zTkvew3, LottieAnimationView lottieAnimationView, com.airbnb.lottie.HicDZW hicDZW) {
        if (hicDZW != null) {
            try {
                lottieAnimationView.setComposition(hicDZW);
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }
        zTkvew3.eLbhX59K(new com.airbnb.lottie.YcaGN() { // from class: net.one97.paytm.passbook.utility.Gyx10a
            @Override // com.airbnb.lottie.YcaGN
            public final void onResult(Object obj) {
                NUIvmoc.hOK23P5((Throwable) obj);
            }
        });
    }

    public static final void rtsRj(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final void sMxPLer(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (TextUtils.isEmpty(str)) {
            jAM6dcNA(textView);
            return;
        }
        eImdmIyv(textView, false, 1, null);
        gOqrBax(textView, str == null ? "" : str, false, 2, null);
        net.one97.paytm.passbook.utility.AAnYcst aAnYcst = net.one97.paytm.passbook.utility.AAnYcst.eszJ2B0a;
        if (str == null) {
            str = "";
        }
        textView.setContentDescription(aAnYcst.zDWsfFRp(str));
    }

    public static final void sVizei(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
    }

    public static final void sgXstV(Activity activity) {
        androidx.activity.EY5bX onBackPressedDispatcher;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null || (onBackPressedDispatcher = fragmentActivity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.q1ORKN();
    }

    public static final String uTIfLNK0(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return p497q7.Lx1jI.mdZSo(context.getApplicationContext());
    }

    public static final AppCompatTextView uYRSwDm(AppCompatTextView appCompatTextView, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(appCompatTextView, "<this>");
        Context context = appCompatTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        appCompatTextView.setTextAppearance(UvR31Td.rjljd6i(context, net.one97.paytm.passbook.Bv3FS.paytmTextAppearanceBody));
        appCompatTextView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(appCompatTextView.getContext(), net.one97.paytm.passbook.SFMiYa.pass_blue_border_with_corner_radius_6));
        appCompatTextView.setLetterSpacing(0.03f);
        Lx1jI lx1jI = Lx1jI.eszJ2B0a;
        Context context2 = appCompatTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iEszJ2B0a = lx1jI.eszJ2B0a(12.0f, context2);
        Context context3 = appCompatTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iEszJ2B0a2 = lx1jI.eszJ2B0a(8.0f, context3);
        Context context4 = appCompatTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        int iEszJ2B0a3 = lx1jI.eszJ2B0a(12.0f, context4);
        Context context5 = appCompatTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        appCompatTextView.setPadding(iEszJ2B0a, iEszJ2B0a2, iEszJ2B0a3, lx1jI.eszJ2B0a(8.0f, context5));
        Context context6 = appCompatTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        appCompatTextView.setTextColor(UvR31Td.dUI84(context6, net.one97.paytm.passbook.Bv3FS.textPrimaryStrong));
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        fIz14cTt(appCompatTextView, Integer.valueOf(Ph.LNd998w.ivfTYNl(0)), Integer.valueOf(i12), Integer.valueOf(Ph.LNd998w.ivfTYNl(0)), Integer.valueOf(Ph.LNd998w.ivfTYNl(0)));
        RNKsLmd.eszJ2B0a.ixFdeR(appCompatTextView, appCompatTextView.getContext().getString(i10));
        appCompatTextView.setVisibility(i11);
        return appCompatTextView;
    }

    public static final String wZvYQ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        if (length == 0) {
            return str;
        }
        if (length == 1) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = str.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        String strSubstring = str.substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        String upperCase2 = strSubstring.toUpperCase(locale2);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        String strSubstring2 = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        Locale locale3 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
        String lowerCase = strSubstring2.toLowerCase(locale3);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return upperCase2 + lowerCase;
    }

    public static final boolean wtGiK9b(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return p497q7.Lx1jI.eGN7m5(context.getApplicationContext());
    }

    public static final void ydGaB1bU(TextView textView, String strValue, String delimiter, Integer num, Integer num2, Integer num3, Integer num4) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(strValue, "strValue");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        try {
            String[] strArr = (String[]) StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (strArr.length == 0) {
                return;
            }
            int length = strArr[0].length();
            int length2 = strValue.length();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strValue);
            if (!(strArr.length == 0)) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    Context context = textView.getContext();
                    Context context2 = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    spannableStringBuilder.setSpan(new TextAppearanceSpan(context, UvR31Td.rjljd6i(context2, iIntValue)), 0, length, 17);
                }
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    Context context3 = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(UvR31Td.dUI84(context3, iIntValue2)), 0, length, 17);
                }
            }
            if (strArr.length > 1) {
                if (num3 != null) {
                    int iIntValue3 = num3.intValue();
                    Context context4 = textView.getContext();
                    Context context5 = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    spannableStringBuilder.setSpan(new TextAppearanceSpan(context4, UvR31Td.rjljd6i(context5, iIntValue3)), length, length2, 33);
                }
                if (num4 != null) {
                    int iIntValue4 = num4.intValue();
                    Context context6 = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(UvR31Td.dUI84(context6, iIntValue4)), length, length2, 33);
                }
            }
            textView.setText(spannableStringBuilder);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public static final void yiLiUsMh(TextView textView, String htmlTxt, boolean z10) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(htmlTxt, "htmlTxt");
        Spanned spannedEszJ2B0a = wavr5b6k.AAnYcst.eszJ2B0a(htmlTxt, 0);
        Intrinsics.checkNotNullExpressionValue(spannedEszJ2B0a, "fromHtml(...)");
        if (z10) {
            textView.setText(akPTh9t(spannedEszJ2B0a), TextView.BufferType.SPANNABLE);
        } else {
            textView.setText(akPTh9t(spannedEszJ2B0a));
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static /* synthetic */ AppCompatTextView yxejkub(AppCompatTextView appCompatTextView, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = net.one97.paytm.passbook.Gyx10a.passbook_empty;
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = Ph.LNd998w.ivfTYNl(0);
        }
        return uYRSwDm(appCompatTextView, i10, i11, i12);
    }

    public static final boolean z3luKc(Boolean bool) {
        return bool != null;
    }

    public static final TextWatcher zDWsfFRp(EditText editText, long j10, Function1 afterTextChanged, Function1 onTextChanged, Function1 callback) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        Intrinsics.checkNotNullParameter(afterTextChanged, "afterTextChanged");
        Intrinsics.checkNotNullParameter(onTextChanged, "onTextChanged");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        MY3jR mY3jR = new MY3jR(new Ref.ObjectRef(), objectRef, kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K().plus(S104V.aXYSYCVY(null, 1, null))), j10, afterTextChanged, onTextChanged, callback);
        editText.addTextChangedListener(mY3jR);
        return mY3jR;
    }

    public static /* synthetic */ void zPJpxWz(View view, long j10, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 1200;
        }
        rjljd6i(view, j10, function0);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class MY3jR implements TextWatcher {
        public final /* synthetic */ Function1 fdmP9GD;
        public final /* synthetic */ kotlinx.coroutines.QLaNltKD gmzPK;
        public final /* synthetic */ Ref.ObjectRef njNibPNp;
        public final /* synthetic */ Ref.ObjectRef vo5p9AUA;
        public final /* synthetic */ Function1 vskcqLTQ;
        public final /* synthetic */ Function1 xINpNt2d;
        public final /* synthetic */ long zYD7SXW6;

        /* JADX INFO: renamed from: net.one97.paytm.passbook.utility.NUIvmoc$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1793MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function1<String, Unit> $afterTextChanged;
            final /* synthetic */ long $debounce;
            final /* synthetic */ Ref.ObjectRef<String> $lastInput;
            final /* synthetic */ String $newtInput;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C1793MY3jR(long j10, Ref.ObjectRef<String> objectRef, String str, Function1<? super String, Unit> function1, Continuation<? super C1793MY3jR> continuation) {
                super(2, continuation);
                this.$debounce = j10;
                this.$lastInput = objectRef;
                this.$newtInput = str;
                this.$afterTextChanged = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1793MY3jR(this.$debounce, this.$lastInput, this.$newtInput, this.$afterTextChanged, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j10 = this.$debounce;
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
                if (Intrinsics.areEqual(this.$lastInput.element, this.$newtInput)) {
                    this.$afterTextChanged.invoke(this.$newtInput);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1793MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, kotlinx.coroutines.QLaNltKD qLaNltKD, long j10, Function1 function1, Function1 function2, Function1 function3) {
            this.njNibPNp = objectRef;
            this.vo5p9AUA = objectRef2;
            this.gmzPK = qLaNltKD;
            this.zYD7SXW6 = j10;
            this.xINpNt2d = function1;
            this.fdmP9GD = function2;
            this.vskcqLTQ = function3;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlinx.coroutines.IDClkQ0] */
        /* JADX WARN: Type inference failed for: r4v0, types: [T, java.lang.Object, java.lang.String] */
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable != null) {
                ?? string = editable.toString();
                IDClkQ0 iDClkQ0 = (IDClkQ0) this.njNibPNp.element;
                if (iDClkQ0 != null) {
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
                if (Intrinsics.areEqual(this.vo5p9AUA.element, (Object) string)) {
                    return;
                }
                Ref.ObjectRef objectRef = this.vo5p9AUA;
                objectRef.element = string;
                this.njNibPNp.element = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.gmzPK, null, null, new C1793MY3jR(this.zYD7SXW6, objectRef, string, this.xINpNt2d, null), 3, null);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            this.fdmP9GD.invoke(String.valueOf(charSequence));
            this.vskcqLTQ.invoke(Integer.valueOf(Math.abs(i12 - i11)));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
