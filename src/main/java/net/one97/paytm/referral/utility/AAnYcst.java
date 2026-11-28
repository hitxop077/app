package net.one97.paytm.referral.utility;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public interface AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ void eszJ2B0a(AAnYcst aAnYcst, Context context, String str, String str2, ArrayList arrayList, String str3, String str4, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendPulseEvent");
            }
            if ((i10 & 2) != 0) {
                str = "";
            }
            if ((i10 & 4) != 0) {
                str2 = "";
            }
            if ((i10 & 8) != 0) {
                arrayList = new ArrayList();
            }
            if ((i10 & 16) != 0) {
                str3 = "";
            }
            if ((i10 & 32) != 0) {
                str4 = "";
            }
            aAnYcst.mnnFu(context, str, str2, arrayList, str3, str4);
        }
    }

    void mnnFu(Context context, String str, String str2, ArrayList arrayList, String str3, String str4);
}
