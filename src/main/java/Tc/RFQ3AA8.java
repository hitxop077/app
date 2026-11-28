package Tc;

import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class RFQ3AA8 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void aXYSYCVY(MY3jR mY3jR, String str, String str2, String str3, ArrayList arrayList, String str4, String str5, ArrayList arrayList2, String str6, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "";
            }
            if ((i10 & 2) != 0) {
                str2 = "";
            }
            if ((i10 & 4) != 0) {
                str3 = null;
            }
            if ((i10 & 8) != 0) {
                arrayList = null;
            }
            if ((i10 & 16) != 0) {
                str4 = null;
            }
            if ((i10 & 32) != 0) {
                str5 = null;
            }
            if ((i10 & 64) != 0) {
                arrayList2 = null;
            }
            if ((i10 & 128) != 0) {
                str6 = "";
            }
            mY3jR.eszJ2B0a(str, str2, str3, arrayList, str4, str5, arrayList2, str6);
        }

        public final void eszJ2B0a(String eventCategory, String eventAction, String str, ArrayList arrayList, String str2, String str3, ArrayList arrayList2, String searchTerm) {
            Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
            Intrinsics.checkNotNullParameter(eventAction, "eventAction");
            Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
            AAnYcst aAnYcstEszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
            if (aAnYcstEszJ2B0a != null) {
                aAnYcstEszJ2B0a.eLbhX59K(null, eventCategory, eventAction, str, arrayList, str2, str3, arrayList2, searchTerm);
            }
        }

        public MY3jR() {
        }
    }
}
