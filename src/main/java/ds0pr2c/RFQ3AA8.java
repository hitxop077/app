package ds0pr2c;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public static final List eszJ2B0a(View view) {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroupZPJpxWz = yowbxd6.XbU7b.zPJpxWz(view);
            if (viewGroupZPJpxWz != null) {
                for (View view2 : yowbxd6.XbU7b.aXYSYCVY(viewGroupZPJpxWz)) {
                    if (view != view2) {
                        arrayList.addAll(eszJ2B0a.eLbhX59K(view2));
                    }
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
            return null;
        }
    }

    public static final boolean ivfTYNl(List indicators, List keys) {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(indicators, "indicators");
            Intrinsics.checkNotNullParameter(keys, "keys");
            Iterator it2 = indicators.iterator();
            while (it2.hasNext()) {
                if (eszJ2B0a.zDWsfFRp((String) it2.next(), keys)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
            return false;
        }
    }

    public static final boolean osx7Pl0E(String text, String rule) {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(rule, "rule");
            return new Regex(rule).matches(text);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
            return false;
        }
    }

    public final List eLbhX59K(View view) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof EditText) {
                return arrayList;
            }
            if (view instanceof TextView) {
                String string = ((TextView) view).getText().toString();
                if (string.length() > 0 && string.length() < 100) {
                    String lowerCase = string.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                    arrayList.add(lowerCase);
                    return arrayList;
                }
            } else {
                Iterator it2 = yowbxd6.XbU7b.aXYSYCVY(view).iterator();
                while (it2.hasNext()) {
                    arrayList.addAll(eLbhX59K((View) it2.next()));
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final boolean zDWsfFRp(String str, List list) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) it2.next(), false, 2, (Object) null)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public static final List aXYSYCVY(View view) {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, jGfEYZZVjlBl.EQVzZR);
            ArrayList<String> arrayList = new ArrayList();
            arrayList.add(yowbxd6.XbU7b.rjljd6i(view));
            Object tag = view.getTag();
            if (tag != null) {
                arrayList.add(tag.toString());
            }
            CharSequence contentDescription = view.getContentDescription();
            if (contentDescription != null) {
                arrayList.add(contentDescription.toString());
            }
            try {
                if (view.getId() != -1) {
                    String resourceName = view.getResources().getResourceName(view.getId());
                    Intrinsics.checkNotNullExpressionValue(resourceName, "resourceName");
                    Object[] array = new Regex("/").split(resourceName, 0).toArray(new String[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    String[] strArr = (String[]) array;
                    if (strArr.length == 2) {
                        arrayList.add(strArr[1]);
                    }
                }
            } catch (Resources.NotFoundException unused) {
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str : arrayList) {
                if (str.length() > 0 && str.length() <= 100) {
                    String lowerCase = str.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                    arrayList2.add(lowerCase);
                }
            }
            return arrayList2;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
            return null;
        }
    }
}
