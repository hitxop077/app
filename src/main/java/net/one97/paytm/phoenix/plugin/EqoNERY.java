package net.one97.paytm.phoenix.plugin;

import android.R;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class EqoNERY extends net.one97.paytm.phoenix.core.AAnYcst {
    public EqoNERY() {
        super("getTitleAndStatusBarHeight", "getTitleAndStatusbarHeight");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.ivfTYNl("PhoenixStatusBarHeightPlugin", "handleEvent");
        yxejkub(event);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, null, true, 2, null);
        return true;
    }

    public final Integer mTWLV(H5Event h5Event) {
        Resources resources;
        Resources resources2;
        FragmentActivity containerActivity = getContainerActivity();
        Integer numValueOf = (containerActivity == null || (resources2 = containerActivity.getResources()) == null) ? null : Integer.valueOf(resources2.getIdentifier("status_bar_height", "dimen", "android"));
        if (numValueOf == null || numValueOf.intValue() <= 0) {
            return 0;
        }
        FragmentActivity containerActivity2 = getContainerActivity();
        if (containerActivity2 == null || (resources = containerActivity2.getResources()) == null) {
            return null;
        }
        return Integer.valueOf(resources.getDimensionPixelSize(numValueOf.intValue()));
    }

    public final void yxejkub(H5Event h5Event) throws JSONException {
        int iComplexToDimensionPixelSize;
        Resources resources;
        DisplayMetrics displayMetrics;
        Resources.Theme theme;
        Resources resources2;
        View decorView;
        if (getContainerActivity() == null) {
            sendError(h5Event, Fi.AAnYcst.NOT_FOUND, "Couldn't find activity");
            return;
        }
        Boolean boolSgXstV = PhoenixCommonUtils.eszJ2B0a.sgXstV(getContainerActivity());
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.ivfTYNl("PhoenixStatusBarHeightPlugin", "isInMultiWindowMode: " + boolSgXstV);
        Rect rect = new Rect();
        FragmentActivity containerActivity = getContainerActivity();
        Integer numValueOf = null;
        Window window = containerActivity != null ? containerActivity.getWindow() : null;
        if (window != null && (decorView = window.getDecorView()) != null) {
            decorView.getWindowVisibleDisplayFrame(rect);
        }
        int i10 = rect.top;
        Integer numValueOf2 = Integer.valueOf(i10);
        if (Intrinsics.areEqual(boolSgXstV, Boolean.TRUE) || i10 == 0) {
            numValueOf2 = mTWLV(h5Event);
        }
        TypedValue typedValue = new TypedValue();
        FragmentActivity containerActivity2 = getContainerActivity();
        if (containerActivity2 == null || (theme = containerActivity2.getTheme()) == null || !theme.resolveAttribute(R.attr.actionBarSize, typedValue, true)) {
            iComplexToDimensionPixelSize = 0;
        } else {
            int i11 = typedValue.data;
            FragmentActivity containerActivity3 = getContainerActivity();
            iComplexToDimensionPixelSize = TypedValue.complexToDimensionPixelSize(i11, (containerActivity3 == null || (resources2 = containerActivity3.getResources()) == null) ? null : resources2.getDisplayMetrics());
        }
        FragmentActivity containerActivity4 = getContainerActivity();
        if (containerActivity4 != null && (resources = containerActivity4.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            numValueOf = Integer.valueOf(MathKt.roundToInt(displayMetrics.density));
        }
        if (numValueOf != null) {
            addDataInResult("density", numValueOf);
            addDataInResult("titleBarHeight", Integer.valueOf(iComplexToDimensionPixelSize / numValueOf.intValue()));
            if (numValueOf2 != null) {
                addDataInResult("statusBarHeight", Integer.valueOf(numValueOf2.intValue() / numValueOf.intValue()));
            }
        }
    }
}
