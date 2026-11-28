package com.paytmbank.contactDiscovery;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p072c8.AjKBk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class HicDZW {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List aXYSYCVY(List items) {
            String strZDWsfFRp;
            Intrinsics.checkNotNullParameter(items, "items");
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                p072c8.XbU7b xbU7b = (p072c8.XbU7b) obj;
                String strIvfTYNl = xbU7b.ivfTYNl();
                if ((strIvfTYNl != null && !StringsKt.isBlank(strIvfTYNl)) || ((strZDWsfFRp = xbU7b.zDWsfFRp()) != null && !StringsKt.isBlank(strZDWsfFRp))) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public final boolean eLbhX59K(CharSequence str) {
            Intrinsics.checkNotNullParameter(str, "str");
            return new Regex("^(?=.*[A-Za-z])[A-Za-z0-9]+$").matches(str);
        }

        public final String eszJ2B0a(String pastedText) {
            Intrinsics.checkNotNullParameter(pastedText, "pastedText");
            AjKBk ajKBk = AjKBk.eszJ2B0a;
            if (ajKBk.zDWsfFRp(pastedText)) {
                return pastedText;
            }
            String strReplace = new Regex("[^0-9]+").replace(pastedText, "");
            if (strReplace.length() <= 10) {
                return strReplace;
            }
            String strDUI84 = ajKBk.dUI84(strReplace);
            if (strDUI84.length() != 12 || !StringsKt.startsWith$default(strDUI84, "91", false, 2, (Object) null)) {
                return strDUI84;
            }
            String strSubstring = strDUI84.substring(2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }

        public final boolean ivfTYNl(String mobile) {
            Intrinsics.checkNotNullParameter(mobile, "mobile");
            if (!TextUtils.isEmpty(mobile)) {
                try {
                    if (Integer.parseInt(String.valueOf(mobile.charAt(0))) > 4 && mobile.length() == 10) {
                        return true;
                    }
                } catch (NumberFormatException unused) {
                }
            }
            return false;
        }

        public final String[] zDWsfFRp() {
            ArrayList arrayList = new ArrayList();
            for (char c10 = 'A'; Intrinsics.compare((int) c10, 90) <= 0; c10 = (char) (c10 + 1)) {
                arrayList.add(String.valueOf(c10));
            }
            arrayList.add("#");
            return (String[]) arrayList.toArray(new String[0]);
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void ivfTYNl(boolean z10, boolean z11);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void a();

        void a(boolean z10);

        void aXYSYCVY(int i10, boolean z10, boolean z11);

        void eLbhX59K(boolean z10, int i10, int i11, boolean z11);

        void eszJ2B0a(O5Z56VT6.HicDZW hicDZW, Context context, int i10, boolean z10);

        void zDWsfFRp(O5Z56VT6.HicDZW hicDZW, Context context, int i10);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public static void eLbhX59K(AAnYcst aAnYcst, O5Z56VT6.HicDZW sycing, Context context, int i10) {
                Intrinsics.checkNotNullParameter(sycing, "sycing");
                Intrinsics.checkNotNullParameter(context, "context");
            }

            public static void zDWsfFRp(AAnYcst aAnYcst, O5Z56VT6.HicDZW sycing, Context context, int i10, boolean z10) {
                Intrinsics.checkNotNullParameter(sycing, "sycing");
                Intrinsics.checkNotNullParameter(context, "context");
            }

            public static void eszJ2B0a(AAnYcst aAnYcst) {
            }

            public static void ivfTYNl(AAnYcst aAnYcst, boolean z10) {
            }

            public static void aXYSYCVY(AAnYcst aAnYcst, int i10, boolean z10, boolean z11) {
            }

            public static void osx7Pl0E(AAnYcst aAnYcst, boolean z10, int i10, int i11, boolean z11) {
            }
        }
    }
}
