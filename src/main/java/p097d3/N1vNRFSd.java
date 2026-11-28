package p097d3;

import R2.W7Cnq5;
import Y2.Gyx10a;
import Y2.Lx1jI;
import android.content.Context;
import com.paytm.android.chat.AAnYcst;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd implements LNd998w {
    public final R2.N1vNRFSd aXYSYCVY;
    public final AAnYcst eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Lx1jI.values().length];
            try {
                iArr[Lx1jI.MT_VALIDATION_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lx1jI.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lx1jI.INCORRECT_IDENTIFIER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public N1vNRFSd(Context context, R2.N1vNRFSd analyticsManager, AAnYcst communicator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = context;
        this.aXYSYCVY = analyticsManager;
        this.eLbhX59K = communicator;
    }

    public final void aXYSYCVY(String str, Lx1jI lx1jI, String str2, String str3, boolean z10, String str4, String str5, String[] strArr) {
        int i10 = MY3jR.eszJ2B0a[lx1jI.ordinal()];
        if (i10 == 1 || i10 == 2) {
            R2.N1vNRFSd.uTIfLNK0(this.aXYSYCVY, str, W7Cnq5.PAY_CTA_CLICK_MT_FAIL, new String[]{str5 == null ? "" : str5, str4 == null ? "N/A" : str4, lx1jI == Lx1jI.MT_VALIDATION_FAILED ? "MtValidation" : "MtNetwork", String.valueOf(z10), str3, str2}, strArr, null, 16, null);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            R2.N1vNRFSd.uTIfLNK0(this.aXYSYCVY, str, W7Cnq5.IN_CORRECT_IDENTIFIERS, new String[]{str2, str3}, strArr, null, 16, null);
        }
    }

    public final void eLbhX59K(String str, String str2, String str3, String str4, String[] strArr) {
        R2.N1vNRFSd.uTIfLNK0(this.aXYSYCVY, str, W7Cnq5.PRE_LOAD_MT, new String[]{str2, str3, str4}, strArr, null, 16, null);
    }

    @Override // p097d3.LNd998w
    public void eszJ2B0a(Gyx10a state, String eventCategory, String customType, String from, boolean z10, String str, String str2, String[] eventValue) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        if (state instanceof Gyx10a.AAnYcst) {
            Gyx10a.AAnYcst aAnYcst = (Gyx10a.AAnYcst) state;
            if (aAnYcst.eLbhX59K()) {
                return;
            }
            String strQLLw0g = aAnYcst.qLLw0g();
            eLbhX59K(eventCategory, customType, from, (strQLLw0g == null || StringsKt.isBlank(strQLLw0g)) ? "SuccessBVNAbsent" : "SuccessBVNPresent", eventValue);
            return;
        }
        if (state instanceof Gyx10a.RFQ3AA8) {
            if (((Gyx10a.RFQ3AA8) state).eszJ2B0a()) {
                return;
            }
            eLbhX59K(eventCategory, customType, from, "Loading", eventValue);
            return;
        }
        if (state instanceof Gyx10a.MY3jR) {
            Gyx10a.MY3jR mY3jR = (Gyx10a.MY3jR) state;
            if (mY3jR.eLbhX59K()) {
                aXYSYCVY(eventCategory, mY3jR.aXYSYCVY(), customType, from, z10, str, str2, eventValue);
                return;
            }
            String strEszJ2B0a = mY3jR.eszJ2B0a();
            if (strEszJ2B0a == null) {
                strEszJ2B0a = "";
            }
            eLbhX59K(eventCategory, customType, from, strEszJ2B0a, eventValue);
            return;
        }
        if (!(state instanceof Gyx10a.LNd998w)) {
            throw new NoWhenBranchMatchedException();
        }
        AAnYcst.MY3jR.eszJ2B0a(this.eLbhX59K, this.eszJ2B0a, "PreLoadMT", eventCategory, ((Gyx10a.LNd998w) state).eszJ2B0a(), vCeOCsg.qtyZ + customType + ", from: " + from + ", isChatOffline: " + z10 + ", payButtonClickSource: " + str, null, null, null, null, null, 992, null);
    }
}
