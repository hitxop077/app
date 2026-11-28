package p072c8;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.paytmbank.contactDiscovery.contact.communicator.ContactCommManager;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class PxxW8Q1 {
    public static final ContactInterface aXYSYCVY() {
        return ContactCommManager.getContactDiscoveryCommunicator();
    }

    public static final void dUI84(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z10 ? 0 : 8);
    }

    public static final String eLbhX59K(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        List<String> listSplit = new Regex(" ").split(str, 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            String str2 = (String) obj2;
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

    public static final int eszJ2B0a(int i10) {
        Context contextQLLw0g = qLLw0g();
        Resources resources = contextQLLw0g != null ? contextQLLw0g.getResources() : null;
        return (int) TypedValue.applyDimension(1, i10, resources != null ? resources.getDisplayMetrics() : null);
    }

    public static final void ivfTYNl(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        try {
            cursor.close();
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ void oZ7qYn(View view, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        q1ORKN(view, z10);
    }

    public static final void osx7Pl0E(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void q1ORKN(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z10 ? 0 : 8);
    }

    public static final Context qLLw0g() {
        ContactInterface contactDiscoveryCommunicator = ContactCommManager.getContactDiscoveryCommunicator();
        if (contactDiscoveryCommunicator != null) {
            return contactDiscoveryCommunicator.getContext();
        }
        return null;
    }

    public static final void rjljd6i(TextView textView, String str) {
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

    public static final void uTIfLNK0(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            if (view != null) {
                oZ7qYn(view, false, 1, null);
            }
        }
    }

    public static final void zDWsfFRp(Context context, EditText editText) {
        if (editText == null || !editText.requestFocus()) {
            return;
        }
        Object systemService = context != null ? context.getSystemService("input_method") : null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editText, 1);
        }
    }

    public static final void zPJpxWz(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            if (view != null) {
                osx7Pl0E(view);
            }
        }
    }
}
