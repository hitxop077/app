package com.paytm.android.pd.tomobile;

import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class W7Cnq5 {
    public static final Regex eszJ2B0a = new Regex("^[a-zA-Z0-9._-]+@[a-zA-Z][a-zA-Z0-9]+$");

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR implements View.OnClickListener {
        public final /* synthetic */ Function0 gmzPK;
        public long njNibPNp;
        public final /* synthetic */ long vo5p9AUA;

        public MY3jR(long j10, Function0 function0) {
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

    public static final void aXYSYCVY(View view, long j10, Function0 action) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        view.setOnClickListener(new MY3jR(j10, action));
    }

    public static /* synthetic */ void bsO5Vo(View view, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        n84TFkA9(view, z10);
    }

    public static final boolean c1pvtY(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        return Character.isLetter(str.charAt(0));
    }

    public static final long dUI84(int i10, SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(-1999188601);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1999188601, i11, -1, "com.paytm.android.pd.tomobile.getColorResourceFromId (ToMobileExtensions.kt:275)");
        }
        long jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(ivfTYNl(i10, sFMiYa, i11 & 14), sFMiYa, 0);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jEszJ2B0a;
    }

    public static final String eImdmIyv(String str) {
        if (str == null || StringsKt.trim((CharSequence) str).toString().length() == 0) {
            return null;
        }
        return str;
    }

    public static /* synthetic */ void eLbhX59K(View view, long j10, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 600;
        }
        aXYSYCVY(view, j10, function0);
    }

    public static final int eTQUrp(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public static final void eszJ2B0a(TextView textView) {
        int iIndexOf$default;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        CharSequence text = textView.getText();
        if (text != null && (iIndexOf$default = StringsKt.indexOf$default(text, '*', 0, false, 6, (Object) null)) >= 0) {
            int iLastIndexOf$default = StringsKt.lastIndexOf$default(text, '*', 0, false, 6, (Object) null) + 1;
            SpannableString spannableString = new SpannableString(text);
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            spannableString.setSpan(new ForegroundColorSpan(mK94T(context, Kc.AAnYcst.textNeutralMedium)), iIndexOf$default, iLastIndexOf$default, 33);
            spannableString.setSpan(new RFQ3AA8(), iIndexOf$default, iLastIndexOf$default, 33);
            textView.setText(spannableString);
        }
    }

    public static final int ivfTYNl(int i10, SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(-1202421106);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1202421106, i11, -1, "com.paytm.android.pd.tomobile.getColor (ToMobileExtensions.kt:270)");
        }
        int iETQUrp = eTQUrp((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), i10);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return iETQUrp;
    }

    public static final void jAM6dcNA(TextView textView, String str) {
        if (str == null || StringsKt.isBlank(str)) {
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

    public static final int mK94T(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.data;
    }

    public static /* synthetic */ void mTWLV(ImageView imageView, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = Kc.N1vNRFSd.profile_filled;
        }
        yxejkub(imageView, str, i10);
    }

    public static final void n84TFkA9(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z10 ? 0 : 8);
    }

    public static final String nyeBEo(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        List<String> listSplit = new Regex(" ").split(str, 0);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listSplit) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        for (String str2 : arrayList) {
            sb2.append(Character.toUpperCase(str2.charAt(0)));
            String strSubstring = str2.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            sb2.append(lowerCase);
            sb2.append(" ");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) string).toString();
    }

    public static final String oZ7qYn(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0) {
            return "No_keyword";
        }
        if (TextUtils.isDigitsOnly(str)) {
            return "Numeric";
        }
        return new Regex("[a-zA-Z]+").matches(str) ? "Alphabet" : "Alphanumeric";
    }

    public static final CpUzy osx7Pl0E(int i10, SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(-1312168507);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1312168507, i11, -1, "com.paytm.android.pd.tomobile.getColorFilterFromId (ToMobileExtensions.kt:280)");
        }
        CpUzy cpUzyAXYSYCVY = CpUzy.MY3jR.aXYSYCVY(CpUzy.aXYSYCVY, yse280u.AAnYcst.eszJ2B0a(ivfTYNl(i10, sFMiYa, i11 & 14), sFMiYa, 0), 0, 2, null);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return cpUzyAXYSYCVY;
    }

    public static final void oyaOvpOs(ImageView imageView, String str) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (str == null || str.length() == 0) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setVisibility(0);
        VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).asrpyB(false).e13FQ6(true), str, null, 2, null), imageView, null, 2, null);
    }

    public static final boolean q1ORKN(String str, Context context) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            String strZDWsfFRp = hicDZW.zDWsfFRp(context, string);
            if (strZDWsfFRp.length() > 0 && hicDZW.uYRSwDm(strZDWsfFRp)) {
                return true;
            }
        }
        return false;
    }

    public static final void qLLw0g(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final boolean rJCQt16(String str) {
        String string;
        return str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null && string.length() > 0 && string.length() <= 249 && eszJ2B0a.matches(string);
    }

    public static final void rjljd6i(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void rtsRj(TextView textView, String str) {
        if (textView != null) {
            textView.setText(str);
        }
        if (str == null || StringsKt.isBlank(str)) {
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else if (textView != null) {
            textView.setVisibility(0);
        }
    }

    public static final void sMxPLer(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z10 ? 0 : 4);
    }

    public static final boolean uTIfLNK0(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return zDWsfFRp(str).length() == 10;
    }

    public static final boolean uYRSwDm(String str) {
        String string;
        return (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null || string.length() == 0 || string.length() > 249 || StringsKt.contains$default((CharSequence) string, (CharSequence) " ", false, 2, (Object) null) || !StringsKt.contains$default((CharSequence) string, (CharSequence) "@", false, 2, (Object) null)) ? false : true;
    }

    public static final void yxejkub(ImageView imageView, String str, int i10) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).asrpyB(false).e13FQ6(true), str, null, 2, null).aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), imageView, null, 2, null);
    }

    public static final String zDWsfFRp(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strReplace = new Regex("\\D").replace(new Regex("^\\+91").replaceFirst(str, ""), "");
        if (strReplace.length() <= 10) {
            return strReplace;
        }
        String strSubstring = strReplace.substring(strReplace.length() - 10);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String zPJpxWz(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strYeAakhkZ = Lx1jI.yeAakhkZ(str);
        Intrinsics.checkNotNullExpressionValue(strYeAakhkZ, "getNameInitials(...)");
        return strYeAakhkZ;
    }
}
