package Mf;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public static volatile String eLbhX59K;
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final ConcurrentHashMap aXYSYCVY = new ConcurrentHashMap();
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Fragment aXYSYCVY;
        public final Function1 eszJ2B0a;

        public MY3jR(Function1 onResult, Fragment fragment) {
            Intrinsics.checkNotNullParameter(onResult, "onResult");
            this.eszJ2B0a = onResult;
            this.aXYSYCVY = fragment;
        }

        public final Function1 aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final Fragment eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            Fragment fragment = this.aXYSYCVY;
            return iHashCode + (fragment == null ? 0 : fragment.hashCode());
        }

        public String toString() {
            return "PendingResult(onResult=" + this.eszJ2B0a + ", fragmentHost=" + this.aXYSYCVY + ")";
        }
    }

    public static /* synthetic */ void zDWsfFRp(LNd998w lNd998w, String str, Function1 function1, Fragment fragment, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            fragment = null;
        }
        lNd998w.eLbhX59K(str, function1, fragment);
    }

    public final String aXYSYCVY() {
        return eLbhX59K;
    }

    public final void eLbhX59K(String requestKey, Function1 onResult, Fragment fragment) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        aXYSYCVY.put(requestKey, new MY3jR(onResult, fragment));
        eLbhX59K = requestKey;
    }

    public final void eszJ2B0a(String requestKey, RFQ3AA8 result) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(result, "result");
        MY3jR mY3jR = (MY3jR) aXYSYCVY.remove(requestKey);
        if (mY3jR == null) {
            return;
        }
        if (Intrinsics.areEqual(eLbhX59K, requestKey)) {
            eLbhX59K = null;
        }
        Fragment fragmentEszJ2B0a = mY3jR.eszJ2B0a();
        if (fragmentEszJ2B0a != null) {
            fragmentEszJ2B0a.getParentFragmentManager().n40GqHTQ(requestKey, eszJ2B0a.ivfTYNl(result));
        }
        mY3jR.aXYSYCVY().invoke(result);
    }

    public final Bundle ivfTYNl(RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 instanceof RFQ3AA8.AAnYcst) {
            Bundle bundle = new Bundle();
            bundle.putString("sprint_sheet_result_type", "activation_success");
            for (Map.Entry entry : ((RFQ3AA8.AAnYcst) rfq3aa8).eszJ2B0a().entrySet()) {
                String str = (String) entry.getKey();
                bundle.putString("sprint_sheet_data_" + str, (String) entry.getValue());
            }
            return bundle;
        }
        if (rfq3aa8 instanceof RFQ3AA8.LNd998w) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("sprint_sheet_result_type", "continue_with_upi_pin");
            return bundle2;
        }
        if (rfq3aa8 instanceof RFQ3AA8.C0123RFQ3AA8) {
            Bundle bundle3 = new Bundle();
            bundle3.putString("sprint_sheet_result_type", "continue_with_payment");
            return bundle3;
        }
        if (!(rfq3aa8 instanceof RFQ3AA8.MY3jR)) {
            throw new NoWhenBranchMatchedException();
        }
        Bundle bundle4 = new Bundle();
        bundle4.putString("sprint_sheet_result_type", "cancelled");
        return bundle4;
    }
}
