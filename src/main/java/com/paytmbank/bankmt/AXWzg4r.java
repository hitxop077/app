package com.paytmbank.bankmt;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AXWzg4r {
    public static final AXWzg4r eszJ2B0a = new AXWzg4r();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ViewTreeObserver.OnWindowFocusChangeListener {
        public final /* synthetic */ Activity aXYSYCVY;
        public final /* synthetic */ View eszJ2B0a;

        public MY3jR(View view, Activity activity) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = activity;
        }

        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public void onWindowFocusChanged(boolean z10) {
            if (z10) {
                AXWzg4r.zPJpxWz(this.eszJ2B0a, this.aXYSYCVY);
                this.eszJ2B0a.getViewTreeObserver().removeOnWindowFocusChangeListener(this);
            }
        }
    }

    public static /* synthetic */ void osx7Pl0E(AXWzg4r aXWzg4r, View view, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        aXWzg4r.ivfTYNl(view, z10);
    }

    public static final void zPJpxWz(View view, Activity activity) {
        Window window;
        if (view.isFocused()) {
            try {
                Object systemService = view.getContext().getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).showSoftInput(view, 1);
                if (activity == null || (window = activity.getWindow()) == null) {
                    return;
                }
                window.setSoftInputMode(20);
            } catch (Exception unused) {
            }
        }
    }

    public final String aXYSYCVY(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        List<String> listSplit = new Regex(" ").split(str, 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            String str2 = (String) obj2;
            sb2.append(Character.toUpperCase(str2.charAt(0)));
            String strSubstring = str2.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            sb2.append(lowerCase);
            sb2.append(" ");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) string).toString();
    }

    public final void dUI84(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public final void eLbhX59K(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public final View eszJ2B0a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        View viewFindViewById = activity.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    public final void ivfTYNl(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z10 ? 0 : 8);
    }

    public final void oZ7qYn(View view, Activity activity) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.requestFocus();
        if (view.hasWindowFocus()) {
            zPJpxWz(view, activity);
        } else {
            view.getViewTreeObserver().addOnWindowFocusChangeListener(new MY3jR(view, activity));
        }
    }

    public final boolean rjljd6i(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Rect rect = new Rect();
        eszJ2B0a(activity).getWindowVisibleDisplayFrame(rect);
        int height = eszJ2B0a(activity).getRootView().getHeight() - rect.height();
        float f10 = activity.getResources().getDisplayMetrics().density;
        return height > IMpOqqn.eszJ2B0a(50.0f);
    }
}
