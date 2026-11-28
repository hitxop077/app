package androidx.core.view;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JmXmcSi {
    public static Method aXYSYCVY = null;
    public static boolean eLbhX59K = false;
    public static boolean eszJ2B0a = false;
    public static Field zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public interface MY3jR {
        boolean superDispatchKeyEvent(KeyEvent keyEvent);
    }

    public static boolean aXYSYCVY(Activity activity, KeyEvent keyEvent) {
        activity.onUserInteraction();
        Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && eszJ2B0a(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (B7egvu.oZ7qYn(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    public static boolean eLbhX59K(Dialog dialog, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListenerOsx7Pl0E = osx7Pl0E(dialog);
        if (onKeyListenerOsx7Pl0E != null && onKeyListenerOsx7Pl0E.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window = dialog.getWindow();
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (B7egvu.oZ7qYn(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
    }

    public static boolean eszJ2B0a(ActionBar actionBar, KeyEvent keyEvent) {
        if (!eszJ2B0a) {
            try {
                aXYSYCVY = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            eszJ2B0a = true;
        }
        Method method = aXYSYCVY;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(actionBar, keyEvent);
                if (objInvoke == null) {
                    return false;
                }
                return ((Boolean) objInvoke).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    public static boolean ivfTYNl(MY3jR mY3jR, View view, Window.Callback callback, KeyEvent keyEvent) {
        if (mY3jR == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return mY3jR.superDispatchKeyEvent(keyEvent);
        }
        if (callback instanceof Activity) {
            return aXYSYCVY((Activity) callback, keyEvent);
        }
        if (callback instanceof Dialog) {
            return eLbhX59K((Dialog) callback, keyEvent);
        }
        return (view != null && B7egvu.oZ7qYn(view, keyEvent)) || mY3jR.superDispatchKeyEvent(keyEvent);
    }

    public static DialogInterface.OnKeyListener osx7Pl0E(Dialog dialog) {
        if (!eLbhX59K) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                zDWsfFRp = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            eLbhX59K = true;
        }
        Field field = zDWsfFRp;
        if (field == null) {
            return null;
        }
        try {
            return (DialogInterface.OnKeyListener) field.get(dialog);
        } catch (IllegalAccessException unused2) {
            return null;
        }
    }

    public static boolean zDWsfFRp(View view, KeyEvent keyEvent) {
        return B7egvu.rjljd6i(view, keyEvent);
    }
}
