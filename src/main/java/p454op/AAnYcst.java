package p454op;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.N1vNRFSd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scannpay.R;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class MY3jR implements N1vNRFSd {
        public final /* synthetic */ Function0 njNibPNp;
        public final /* synthetic */ VI3TfJlk vo5p9AUA;

        public MY3jR(Function0 function0, VI3TfJlk vI3TfJlk) {
            this.njNibPNp = function0;
            this.vo5p9AUA = vI3TfJlk;
        }

        @Override // androidx.lifecycle.N1vNRFSd
        public void onDestroy(RkdvoZ owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            this.njNibPNp.invoke();
            this.vo5p9AUA.zDWsfFRp(this);
        }
    }

    public static final boolean aXYSYCVY(String str, CharSequence substring) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(substring, "substring");
        Matcher matcher = Pattern.compile(substring.toString()).matcher(str);
        return matcher.find() && !matcher.find();
    }

    public static final boolean dUI84(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static final Context eLbhX59K() {
        Context context = Ec.MY3jR.eszJ2B0a().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public static final String eszJ2B0a(long j10) {
        double dCurrentTimeMillis = (System.currentTimeMillis() - j10) / ((double) 1000);
        if (dCurrentTimeMillis >= 0.0d && dCurrentTimeMillis < 2.0d) {
            return "0-2";
        }
        if (dCurrentTimeMillis >= 2.0d && dCurrentTimeMillis < 4.0d) {
            return "2-4";
        }
        if (dCurrentTimeMillis >= 4.0d && dCurrentTimeMillis < 6.0d) {
            return "4-6";
        }
        if (dCurrentTimeMillis < 6.0d || dCurrentTimeMillis >= 8.0d) {
            return (dCurrentTimeMillis < 8.0d || dCurrentTimeMillis >= 10.0d) ? "10+" : "8-10";
        }
        return "6-8";
    }

    public static final void ivfTYNl(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void jAM6dcNA(Context context, EditText editText) {
        if (editText == null || !editText.requestFocus()) {
            return;
        }
        Object systemService = context != null ? context.getSystemService("input_method") : null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editText, 1);
        }
    }

    public static final void mTWLV(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z10 ? 0 : 8);
    }

    public static final String n84TFkA9(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            if (((CharSequence) entry.getKey()).length() > 0) {
                sb2.append("&");
                sb2.append((String) entry.getKey());
                sb2.append(SFMiYa.EQUAL_TO);
                sb2.append((String) entry.getValue());
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final void oZ7qYn(ImageView imageView, String str, int i10) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).e13FQ6(true).asrpyB(false), str, null, 2, null).aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), imageView, null, 2, null);
    }

    public static final void osx7Pl0E(String str, Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        block.invoke(str);
    }

    public static final int oyaOvpOs(int i10) {
        return (int) TypedValue.applyDimension(1, i10, eLbhX59K().getResources().getDisplayMetrics());
    }

    public static final LayoutInflater q1ORKN(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(layoutInflater.getContext(), R.style.Theme_Paytm_ScanPayUI_Dark));
        Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
        return layoutInflaterCloneInContext;
    }

    public static final void qLLw0g(VI3TfJlk vI3TfJlk, Function0 block) {
        Intrinsics.checkNotNullParameter(vI3TfJlk, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            Result.Companion companion = Result.INSTANCE;
            vI3TfJlk.eszJ2B0a(new MY3jR(block, vI3TfJlk));
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public static /* synthetic */ void rJCQt16(View view, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        mTWLV(view, z10);
    }

    public static /* synthetic */ void rjljd6i(ImageView imageView, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = R.drawable.scan_pay_default_profile;
        }
        oZ7qYn(imageView, str, i10);
    }

    public static final boolean rtsRj(String str) {
        String lowerCase;
        String lowerCase2;
        String lowerCase3;
        String string;
        String string2;
        String string3;
        String string4;
        String lowerCase4 = null;
        if (str == null || (string4 = StringsKt.trim((CharSequence) str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string4.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (Intrinsics.areEqual(lowerCase, SDKConstants.FALSE)) {
            return false;
        }
        if (str == null || (string3 = StringsKt.trim((CharSequence) str).toString()) == null) {
            lowerCase2 = null;
        } else {
            lowerCase2 = string3.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        }
        if (Intrinsics.areEqual(lowerCase2, "0")) {
            return false;
        }
        if (str == null || (string2 = StringsKt.trim((CharSequence) str).toString()) == null) {
            lowerCase3 = null;
        } else {
            lowerCase3 = string2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        }
        if (Intrinsics.areEqual(lowerCase3, "true")) {
            return true;
        }
        if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
            lowerCase4 = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        }
        Intrinsics.areEqual(lowerCase4, "1");
        return true;
    }

    public static final int uTIfLNK0(double d10) {
        return ((int) Math.rint(d10 / 10.0d)) * 10;
    }

    public static final void uYRSwDm(Activity activity, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        callback.invoke(activity);
    }

    public static final void yxejkub(TextView textView, String str) {
        if (str == null || str.length() == 0) {
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (textView != null) {
                textView.setText(str);
            }
        }
    }

    public static final Ec.AAnYcst zDWsfFRp() {
        Ec.AAnYcst aAnYcstEszJ2B0a = Ec.MY3jR.eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(aAnYcstEszJ2B0a, "getScanNpayCommunicator(...)");
        return aAnYcstEszJ2B0a;
    }

    public static final void zPJpxWz(androidx.fragment.app.VVpVRy vVpVRy, Function0 block) {
        Intrinsics.checkNotNullParameter(vVpVRy, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        VI3TfJlk lifecycle = vVpVRy.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        qLLw0g(lifecycle, block);
    }
}
