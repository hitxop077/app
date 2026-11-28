package androidx.activity.compose;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.O5Z56VT6;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.CPitRVD;
import androidx.lifecycle.ROakya;
import kotlin.jvm.functions.Function2;
import sw8h7mi.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst {
    public static final ViewGroup.LayoutParams eszJ2B0a = new ViewGroup.LayoutParams(-2, -2);

    public static /* synthetic */ void aXYSYCVY(ComponentActivity componentActivity, O5Z56VT6 o5z56vt6, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            o5z56vt6 = null;
        }
        eszJ2B0a(componentActivity, o5z56vt6, function2);
    }

    public static final void eLbhX59K(ComponentActivity componentActivity) {
        View decorView = componentActivity.getWindow().getDecorView();
        if (ROakya.eszJ2B0a(decorView) == null) {
            ROakya.aXYSYCVY(decorView, componentActivity);
        }
        if (CPitRVD.eszJ2B0a(decorView) == null) {
            CPitRVD.aXYSYCVY(decorView, componentActivity);
        }
        if (SFMiYa.eszJ2B0a(decorView) == null) {
            SFMiYa.aXYSYCVY(decorView, componentActivity);
        }
    }

    public static final void eszJ2B0a(ComponentActivity componentActivity, O5Z56VT6 o5z56vt6, Function2 function2) {
        View childAt = ((ViewGroup) componentActivity.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        ComposeView composeView = childAt instanceof ComposeView ? (ComposeView) childAt : null;
        if (composeView != null) {
            composeView.setParentCompositionContext(o5z56vt6);
            composeView.setContent(function2);
            return;
        }
        ComposeView composeView2 = new ComposeView(componentActivity, null, 0, 6, null);
        composeView2.setParentCompositionContext(o5z56vt6);
        composeView2.setContent(function2);
        eLbhX59K(componentActivity);
        componentActivity.setContentView(composeView2, eszJ2B0a);
    }
}
