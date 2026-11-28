package androidx.core.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.Editable;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst {
        public static DecimalFormatSymbols eszJ2B0a(Locale locale) {
            return DecimalFormatSymbols.getInstance(locale);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public static void eszJ2B0a(TextView textView, int i10, float f10) {
            textView.setLineHeight(i10, f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR {
        public static int aXYSYCVY(TextView textView) {
            return textView.getHyphenationFrequency();
        }

        public static void eLbhX59K(TextView textView, int i10) {
            textView.setBreakStrategy(i10);
        }

        public static int eszJ2B0a(TextView textView) {
            return textView.getBreakStrategy();
        }

        public static void ivfTYNl(TextView textView, PorterDuff.Mode mode) {
            textView.setCompoundDrawableTintMode(mode);
        }

        public static void osx7Pl0E(TextView textView, int i10) {
            textView.setHyphenationFrequency(i10);
        }

        public static void zDWsfFRp(TextView textView, ColorStateList colorStateList) {
            textView.setCompoundDrawableTintList(colorStateList);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class N1vNRFSd implements ActionMode.Callback {
        public boolean fdmP9GD = false;
        public Class gmzPK;
        public final ActionMode.Callback njNibPNp;
        public final TextView vo5p9AUA;
        public boolean xINpNt2d;
        public Method zYD7SXW6;

        public N1vNRFSd(ActionMode.Callback callback, TextView textView) {
            this.njNibPNp = callback;
            this.vo5p9AUA = textView;
        }

        public final Intent aXYSYCVY(ResolveInfo resolveInfo, TextView textView) {
            Intent intentPutExtra = eszJ2B0a().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !ivfTYNl(textView));
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            return intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
        }

        public final void dUI84(Menu menu) {
            Context context = this.vo5p9AUA.getContext();
            PackageManager packageManager = context.getPackageManager();
            boolean z10 = this.fdmP9GD;
            Class cls = Integer.TYPE;
            if (!z10) {
                this.fdmP9GD = true;
                try {
                    Class<?> cls2 = Class.forName("com.android.internal.view.menu.MenuBuilder");
                    this.gmzPK = cls2;
                    this.zYD7SXW6 = cls2.getDeclaredMethod("removeItemAt", cls);
                    this.xINpNt2d = true;
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    this.gmzPK = null;
                    this.zYD7SXW6 = null;
                    this.xINpNt2d = false;
                }
            }
            try {
                Method declaredMethod = (this.xINpNt2d && this.gmzPK.isInstance(menu)) ? this.zYD7SXW6 : menu.getClass().getDeclaredMethod("removeItemAt", cls);
                for (int size = menu.size() - 1; size >= 0; size--) {
                    MenuItem item = menu.getItem(size);
                    if (item.getIntent() != null && "android.intent.action.PROCESS_TEXT".equals(item.getIntent().getAction())) {
                        declaredMethod.invoke(menu, Integer.valueOf(size));
                    }
                }
                List listELbhX59K = eLbhX59K(context, packageManager);
                for (int i10 = 0; i10 < listELbhX59K.size(); i10++) {
                    ResolveInfo resolveInfo = (ResolveInfo) listELbhX59K.get(i10);
                    menu.add(0, 0, i10 + 100, resolveInfo.loadLabel(packageManager)).setIntent(aXYSYCVY(resolveInfo, this.vo5p9AUA)).setShowAsAction(1);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        public final List eLbhX59K(Context context, PackageManager packageManager) {
            ArrayList arrayList = new ArrayList();
            if (context instanceof Activity) {
                for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(eszJ2B0a(), 0)) {
                    if (osx7Pl0E(resolveInfo, context)) {
                        arrayList.add(resolveInfo);
                    }
                }
            }
            return arrayList;
        }

        public final Intent eszJ2B0a() {
            return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        }

        public final boolean ivfTYNl(TextView textView) {
            return (textView instanceof Editable) && textView.onCheckIsTextEditor() && textView.isEnabled();
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.njNibPNp.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.njNibPNp.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.njNibPNp.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            dUI84(menu);
            return this.njNibPNp.onPrepareActionMode(actionMode, menu);
        }

        public final boolean osx7Pl0E(ResolveInfo resolveInfo, Context context) {
            if (context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                return true;
            }
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (!activityInfo.exported) {
                return false;
            }
            String str = activityInfo.permission;
            return str == null || context.checkSelfPermission(str) == 0;
        }

        public ActionMode.Callback zDWsfFRp() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 {
        public static PrecomputedText.Params aXYSYCVY(TextView textView) {
            return textView.getTextMetricsParams();
        }

        public static void eLbhX59K(TextView textView, int i10) {
            textView.setFirstBaselineToTopHeight(i10);
        }

        public static String[] eszJ2B0a(DecimalFormatSymbols decimalFormatSymbols) {
            return decimalFormatSymbols.getDigitStrings();
        }
    }

    public static int aXYSYCVY(TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    public static wavr5b6k.VVpVRy.MY3jR dUI84(TextView textView) {
        if (Build.VERSION.SDK_INT >= 28) {
            return new wavr5b6k.VVpVRy.MY3jR(RFQ3AA8.aXYSYCVY(textView));
        }
        wavr5b6k.VVpVRy.MY3jR.C2313MY3jR c2313MY3jR = new wavr5b6k.VVpVRy.MY3jR.C2313MY3jR(new TextPaint(textView.getPaint()));
        c2313MY3jR.aXYSYCVY(MY3jR.eszJ2B0a(textView));
        c2313MY3jR.eLbhX59K(MY3jR.aXYSYCVY(textView));
        c2313MY3jR.zDWsfFRp(osx7Pl0E(textView));
        return c2313MY3jR.eszJ2B0a();
    }

    public static int eLbhX59K(TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    public static Drawable[] eszJ2B0a(TextView textView) {
        return textView.getCompoundDrawablesRelative();
    }

    public static int ivfTYNl(TextDirectionHeuristic textDirectionHeuristic) {
        TextDirectionHeuristic textDirectionHeuristic2;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        if (textDirectionHeuristic == textDirectionHeuristic3 || textDirectionHeuristic == (textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == textDirectionHeuristic2) {
            return 6;
        }
        return textDirectionHeuristic == textDirectionHeuristic3 ? 7 : 1;
    }

    public static ActionMode.Callback jAM6dcNA(ActionMode.Callback callback) {
        return (!(callback instanceof N1vNRFSd) || Build.VERSION.SDK_INT < 26) ? callback : ((N1vNRFSd) callback).zDWsfFRp();
    }

    public static void mTWLV(TextView textView, int i10) {
        textView.setTextAppearance(i10);
    }

    public static void oZ7qYn(TextView textView, ColorStateList colorStateList) {
        wodoxfe.HicDZW.dUI84(textView);
        MY3jR.zDWsfFRp(textView, colorStateList);
    }

    public static TextDirectionHeuristic osx7Pl0E(TextView textView) {
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            return TextDirectionHeuristics.LTR;
        }
        if (Build.VERSION.SDK_INT >= 28 && (textView.getInputType() & 15) == 3) {
            byte directionality = Character.getDirectionality(RFQ3AA8.eszJ2B0a(AAnYcst.eszJ2B0a(textView.getTextLocale()))[0].codePointAt(0));
            return (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        boolean z10 = textView.getLayoutDirection() == 1;
        switch (textView.getTextDirection()) {
            case 2:
                return TextDirectionHeuristics.ANYRTL_LTR;
            case 3:
                return TextDirectionHeuristics.LTR;
            case 4:
                return TextDirectionHeuristics.RTL;
            case 5:
                return TextDirectionHeuristics.LOCALE;
            case 6:
                return TextDirectionHeuristics.FIRSTSTRONG_LTR;
            case 7:
                return TextDirectionHeuristics.FIRSTSTRONG_RTL;
            default:
                return z10 ? TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
    }

    public static void q1ORKN(TextView textView, int i10) {
        wodoxfe.HicDZW.zDWsfFRp(i10);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i11 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i10 > Math.abs(i11)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i10 - i11);
        }
    }

    public static void qLLw0g(TextView textView, int i10) {
        wodoxfe.HicDZW.zDWsfFRp(i10);
        if (Build.VERSION.SDK_INT >= 28) {
            RFQ3AA8.eLbhX59K(textView, i10);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i11 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i10 > Math.abs(i11)) {
            textView.setPadding(textView.getPaddingLeft(), i10 + i11, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void rJCQt16(TextView textView, wavr5b6k.VVpVRy.MY3jR mY3jR) {
        textView.setTextDirection(ivfTYNl(mY3jR.zDWsfFRp()));
        textView.getPaint().set(mY3jR.ivfTYNl());
        MY3jR.eLbhX59K(textView, mY3jR.aXYSYCVY());
        MY3jR.osx7Pl0E(textView, mY3jR.eLbhX59K());
    }

    public static void rjljd6i(TextView textView, PorterDuff.Mode mode) {
        wodoxfe.HicDZW.dUI84(textView);
        MY3jR.ivfTYNl(textView, mode);
    }

    public static ActionMode.Callback rtsRj(TextView textView, ActionMode.Callback callback) {
        int i10 = Build.VERSION.SDK_INT;
        return (i10 < 26 || i10 > 27 || (callback instanceof N1vNRFSd) || callback == null) ? callback : new N1vNRFSd(callback, textView);
    }

    public static void uTIfLNK0(TextView textView, int i10) {
        wodoxfe.HicDZW.zDWsfFRp(i10);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i10 != fontMetricsInt) {
            textView.setLineSpacing(i10 - fontMetricsInt, 1.0f);
        }
    }

    public static void uYRSwDm(TextView textView, int i10, float f10) {
        if (Build.VERSION.SDK_INT >= 34) {
            LNd998w.eszJ2B0a(textView, i10, f10);
        } else {
            uTIfLNK0(textView, Math.round(TypedValue.applyDimension(i10, f10, textView.getResources().getDisplayMetrics())));
        }
    }

    public static void yxejkub(TextView textView, wavr5b6k.VVpVRy vVpVRy) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        dUI84(textView);
        throw null;
    }

    public static int zDWsfFRp(TextView textView) {
        return textView.getMaxLines();
    }

    public static void zPJpxWz(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }
}
