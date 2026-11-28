package p236hl;

import Sk.LNd998w;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.shimmer.ShimmerFrameLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme;
import p205gl.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: hl.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C1399MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PostPaymentCTATheme.values().length];
            try {
                iArr[PostPaymentCTATheme.CIRCULAR_RECT_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PostPaymentCTATheme.PRIMARY_YELLOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PostPaymentCTATheme.PRIMARY_RED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PostPaymentCTATheme.ACCENT_WHITE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PostPaymentCTATheme.CIRCULAR_RECT_HALLOW.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PostPaymentCTATheme.RECT_HALLOW.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PostPaymentCTATheme.LINK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PostPaymentCTATheme.RECT_DEFAULT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PostPaymentCTATheme.PRIMARY_CIRCULAR_RECT_GREEN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static /* synthetic */ void ivfTYNl(MY3jR mY3jR, TextView textView, PostPaymentCTATheme postPaymentCTATheme, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        mY3jR.zDWsfFRp(textView, postPaymentCTATheme, z10);
    }

    public static /* synthetic */ void mTWLV(MY3jR mY3jR, Context context, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        mY3jR.uYRSwDm(context, str, i10);
    }

    public static /* synthetic */ void oZ7qYn(MY3jR mY3jR, View view, Integer num, Integer num2, Integer num3, Integer num4, int i10, Object obj) {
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
        mY3jR.dUI84(view, num, num2, num3, num4);
    }

    public static /* synthetic */ void yxejkub(MY3jR mY3jR, Context context, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        mY3jR.uTIfLNK0(context, i10, i11);
    }

    public final void aXYSYCVY(ShimmerFrameLayout shimmerFrameLayout) {
        Intrinsics.checkNotNullParameter(shimmerFrameLayout, "<this>");
        eszJ2B0a(shimmerFrameLayout);
        shimmerFrameLayout.zDWsfFRp();
    }

    public final void dUI84(View view, Integer num, Integer num2, Integer num3, Integer num4) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.setMargins(num != null ? num.intValue() : marginLayoutParams.leftMargin, num2 != null ? num2.intValue() : marginLayoutParams.topMargin, num3 != null ? num3.intValue() : marginLayoutParams.rightMargin, num4 != null ? num4.intValue() : marginLayoutParams.bottomMargin);
        view.setLayoutParams(marginLayoutParams);
    }

    public final void eszJ2B0a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public final void osx7Pl0E(View view, int i10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i10;
            view.setLayoutParams(layoutParams);
        }
    }

    public final void q1ORKN(ShimmerFrameLayout shimmerFrameLayout) {
        Intrinsics.checkNotNullParameter(shimmerFrameLayout, "<this>");
        qLLw0g(shimmerFrameLayout);
        shimmerFrameLayout.eLbhX59K();
    }

    public final void qLLw0g(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public final String rJCQt16(String str) {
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

    public final void rjljd6i(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        if (string == null || string.length() == 0) {
            eszJ2B0a(textView);
            return;
        }
        if (str != null) {
            AAnYcst.osx7Pl0E(textView, str);
        }
        qLLw0g(textView);
    }

    public final void uTIfLNK0(Context context, int i10, int i11) {
        if (context == null) {
            return;
        }
        Toast.makeText(context, context.getString(i10), i11).show();
    }

    public final void uYRSwDm(Context context, String msg, int i10) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (context == null) {
            return;
        }
        Toast.makeText(context, msg, i10).show();
    }

    public final void zDWsfFRp(TextView textView, PostPaymentCTATheme ctaType, boolean z10) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(ctaType, "ctaType");
        switch (C1399MY3jR.eszJ2B0a[ctaType.ordinal()]) {
            case 1:
            case 2:
            case 3:
                textView.setBackground(z10 ? epklhjf.MY3jR.aXYSYCVY(textView.getContext(), LNd998w.bg_pps_primary_white_btn_no_stroke) : epklhjf.MY3jR.aXYSYCVY(textView.getContext(), LNd998w.bg_pps_primary_white_btn));
                O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                Context context = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setTextColor(o5z56vt6.baBvqf(context));
                return;
            case 4:
                textView.setBackground(epklhjf.MY3jR.aXYSYCVY(textView.getContext(), LNd998w.bg_pps_theme_success_btn));
                O5Z56VT6 o5z56vt7 = O5Z56VT6.eszJ2B0a;
                Context context2 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView.setTextColor(o5z56vt7.baBvqf(context2));
                return;
            case 5:
                textView.setBackground(epklhjf.MY3jR.aXYSYCVY(textView.getContext(), LNd998w.bg_pps_secondary_btn));
                O5Z56VT6 o5z56vt8 = O5Z56VT6.eszJ2B0a;
                Context context3 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                textView.setTextColor(o5z56vt8.htsFy(context3));
                return;
            case 6:
                textView.setBackground(epklhjf.MY3jR.aXYSYCVY(textView.getContext(), LNd998w.pps_share_card_bg_strip_top));
                O5Z56VT6 o5z56vt9 = O5Z56VT6.eszJ2B0a;
                Context context4 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                textView.setTextColor(o5z56vt9.htsFy(context4));
                return;
            case 7:
                textView.setBackground(null);
                O5Z56VT6 o5z56vt10 = O5Z56VT6.eszJ2B0a;
                Context context5 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                textView.setTextColor(o5z56vt10.htsFy(context5));
                return;
            case 8:
                textView.setBackground(epklhjf.MY3jR.aXYSYCVY(textView.getContext(), LNd998w.bg_pps_primary_btn));
                O5Z56VT6 o5z56vt11 = O5Z56VT6.eszJ2B0a;
                Context context6 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                textView.setTextColor(o5z56vt11.oFBLnx7(context6));
                return;
            case 9:
                textView.setBackground(epklhjf.MY3jR.aXYSYCVY(textView.getContext(), LNd998w.bg_pps_whatsapp_share_btn));
                O5Z56VT6 o5z56vt12 = O5Z56VT6.eszJ2B0a;
                Context context7 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                textView.setTextColor(o5z56vt12.gOqrBax(context7));
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void zPJpxWz(TextView textView, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        CharSequence charSequenceTrim = charSequence != null ? StringsKt.trim(charSequence) : null;
        if (charSequenceTrim == null || charSequenceTrim.length() == 0) {
            eszJ2B0a(textView);
        } else {
            textView.setText(charSequence);
            qLLw0g(textView);
        }
    }

    public final void eLbhX59K(Throwable th2) {
    }
}
