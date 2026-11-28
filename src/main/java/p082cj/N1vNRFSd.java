package p082cj;

import android.content.Context;
import android.view.View;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.util.deferredCheckout.TravelPhoenixPGCartReviewViewProvider;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd {
    public MY3jR aXYSYCVY;
    public final Lazy eszJ2B0a = LazyKt.lazy(new Function0() { // from class: cj.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.dUI84();
        }
    });

    public static final List dUI84() {
        return CollectionsKt.mutableListOf(new TravelPhoenixPGCartReviewViewProvider());
    }

    public final MY3jR aXYSYCVY(String str) {
        for (MY3jR mY3jR : eLbhX59K()) {
            if (mY3jR.eszJ2B0a(str)) {
                return mY3jR;
            }
        }
        return null;
    }

    public final List eLbhX59K() {
        return (List) this.eszJ2B0a.getValue();
    }

    public final void ivfTYNl() {
        MY3jR mY3jR = this.aXYSYCVY;
        if (mY3jR != null) {
            mY3jR.onResumeCallBack();
        }
    }

    public final void osx7Pl0E() {
        MY3jR mY3jR = this.aXYSYCVY;
        if (mY3jR != null) {
            mY3jR.onStopCallBack();
        }
    }

    public final View zDWsfFRp(Context context, JSONObject verticalUIModel, RFQ3AA8 rfq3aa8) {
        MY3jR mY3jRAXYSYCVY;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalUIModel, "verticalUIModel");
        String strOptString = verticalUIModel.optString("uiComponentId");
        JSONObject jSONObjectOptJSONObject = verticalUIModel.optJSONObject("uiComponentData");
        if (strOptString == null || strOptString.length() == 0 || jSONObjectOptJSONObject == null || (mY3jRAXYSYCVY = aXYSYCVY(strOptString)) == null) {
            return null;
        }
        this.aXYSYCVY = mY3jRAXYSYCVY;
        if (rfq3aa8 != null) {
            mY3jRAXYSYCVY.aXYSYCVY(rfq3aa8);
        }
        MY3jR mY3jR = this.aXYSYCVY;
        if (mY3jR != null) {
            return mY3jR.eLbhX59K(context, strOptString, jSONObjectOptJSONObject);
        }
        return null;
    }
}
