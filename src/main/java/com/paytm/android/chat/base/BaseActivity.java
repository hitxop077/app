package com.paytm.android.chat.base;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.core.view.PxxW8Q1;
import com.paytm.android.chat.utils.AppUtilKt;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class BaseActivity extends PaytmActivity {
    public com.paytm.android.chat.managers.syncing.MY3jR njNibPNp;
    public PxxW8Q1 vo5p9AUA;

    private void ldrPnFf5() {
        PxxW8Q1 pxxW8Q1 = new PxxW8Q1(getWindow(), getWindow().getDecorView());
        this.vo5p9AUA = pxxW8Q1;
        pxxW8Q1.ivfTYNl(true);
        getWindow().setStatusBarColor(-1);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        try {
            context = N2.MY3jR.eszJ2B0a().eTQUrp().zPJpxWz(context);
        } catch (Exception unused) {
        }
        super.attachBaseContext(context);
        try {
            AppUtilKt.hOK23P5(context);
        } catch (Exception unused2) {
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        View currentFocus = getCurrentFocus();
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        if (currentFocus != null && (currentFocus instanceof EditText) && motionEvent.getAction() == 1 && !kbvYIwF((EditText) currentFocus).contains(x10, y10)) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(getWindow().getCurrentFocus().getWindowToken(), 0);
        }
        return zDispatchTouchEvent;
    }

    public Rect kbvYIwF(EditText editText) {
        Rect rect = new Rect();
        int[] iArr = new int[2];
        editText.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        rect.left = i10;
        rect.top = iArr[1];
        rect.right = i10 + editText.getWidth();
        rect.bottom = iArr[1] + editText.getHeight();
        return rect;
    }

    public final void nimiGA(Context context) {
        try {
            if (com.paytm.android.chat.MY3jR.zDWsfFRp.eLbhX59K()) {
                return;
            }
            AppUtilKt.hOK23P5(context);
        } catch (Exception unused) {
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ldrPnFf5();
        super.onCreate(bundle);
        if (!com.paytm.android.chat.MY3jR.zDWsfFRp.eLbhX59K()) {
            nimiGA(this);
        }
        AppUtilKt.akPTh9t(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.njNibPNp.jAM6dcNA();
    }

    public void z4RQA(com.paytm.android.chat.managers.syncing.MY3jR mY3jR) {
        this.njNibPNp = mY3jR;
    }
}
