package Yc;

import android.content.Context;
import android.util.TypedValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.design.element.PaytmRiveAnimationView;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 {
    public static boolean aXYSYCVY;
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final int eLbhX59K = 8;

    public final Error aXYSYCVY(String errMessage) {
        Intrinsics.checkNotNullParameter(errMessage, "errMessage");
        return new Error(errMessage + ". Please contact Design Team for further clarifications!");
    }

    public final float eLbhX59K(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }

    public final String eszJ2B0a(int i10) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("#%08X", Arrays.copyOf(new Object[]{Long.valueOf(4294967295L & ((long) i10))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final boolean ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (aXYSYCVY) {
            return true;
        }
        try {
            new PaytmRiveAnimationView(context, null, 2, 0 == true ? 1 : 0);
            aXYSYCVY = true;
        } catch (UnsatisfiedLinkError e10) {
            aXYSYCVY = false;
            e10.getMessage();
        }
        return aXYSYCVY;
    }

    public final boolean osx7Pl0E() {
        String strZDWsfFRp;
        Tc.AAnYcst aAnYcstEszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
        if (aAnYcstEszJ2B0a == null || (strZDWsfFRp = aAnYcstEszJ2B0a.zDWsfFRp("rive_blacklist_gpus", "")) == null) {
            strZDWsfFRp = "";
        }
        if (strZDWsfFRp.length() == 0) {
            return true;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) strZDWsfFRp).toString(), new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(Pattern.compile(".*\\b" + ((String) it2.next()) + "\\b.*", 2));
        }
        String strHtsFy = Lx1jI.htsFy();
        String str = strHtsFy != null ? strHtsFy : "";
        boolean z10 = false;
        if (!arrayList.isEmpty()) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                if (((Pattern) it3.next()).matcher(str).find()) {
                    z10 = true;
                    break;
                }
            }
        }
        return !z10;
    }

    public final int zDWsfFRp(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return typedValue.resourceId;
        }
        return 0;
    }
}
