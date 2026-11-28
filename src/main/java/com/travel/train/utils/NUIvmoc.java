package com.travel.train.utils;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NUIvmoc {
    public static final NUIvmoc eszJ2B0a = new NUIvmoc();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements TextWatcher {
        public final /* synthetic */ Function1 gmzPK;
        public final /* synthetic */ Function1 njNibPNp;
        public final /* synthetic */ Function1 vo5p9AUA;

        public MY3jR(Function1 function1, Function1 function2, Function1 function3) {
            this.njNibPNp = function1;
            this.vo5p9AUA = function2;
            this.gmzPK = function3;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Function1 function1;
            if (editable == null || (function1 = this.gmzPK) == null) {
                return;
            }
            function1.invoke(editable.toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Function1 function1;
            if (charSequence == null || (function1 = this.njNibPNp) == null) {
                return;
            }
            function1.invoke(charSequence.toString());
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Function1 function1;
            if (charSequence == null || (function1 = this.vo5p9AUA) == null) {
                return;
            }
            function1.invoke(charSequence.toString());
        }
    }

    public static final void dUI84(Function0 function0, View view) {
        function0.invoke();
    }

    public static /* synthetic */ void mTWLV(NUIvmoc nUIvmoc, EditText editText, Function1 function1, Function1 function2, Function1 function3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = null;
        }
        if ((i10 & 2) != 0) {
            function2 = null;
        }
        if ((i10 & 4) != 0) {
            function3 = null;
        }
        nUIvmoc.yxejkub(editText, function1, function2, function3);
    }

    public static /* synthetic */ int rjljd6i(NUIvmoc nUIvmoc, Integer num, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return nUIvmoc.oZ7qYn(num, i10);
    }

    public static final void uTIfLNK0(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (TextUtils.isEmpty(str)) {
            eszJ2B0a.ivfTYNl(textView);
        } else {
            textView.setText(str);
        }
    }

    public final void aXYSYCVY(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        editText.clearFocus();
        CJRTrainUtils.bsO5Vo(editText.getContext(), editText);
    }

    public final void eLbhX59K(View view) {
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void ivfTYNl(View view) {
        if (view != null) {
            view.setVisibility(4);
        }
    }

    public final int oZ7qYn(Integer num, int i10) {
        return num != null ? num.intValue() : i10;
    }

    public final void osx7Pl0E(View view, final Function0 clickHandler) {
        Intrinsics.checkNotNullParameter(clickHandler, "clickHandler");
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.travel.train.utils.Gyx10a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    NUIvmoc.dUI84(clickHandler, view2);
                }
            });
        }
    }

    public final void q1ORKN(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (TextUtils.isEmpty(str)) {
            eLbhX59K(textView);
        } else {
            textView.setText(str);
        }
    }

    public final void qLLw0g(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        editText.requestFocus();
        Context context = editText.getContext();
        Object systemService = context != null ? context.getSystemService("input_method") : null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editText, 1);
        }
        if (TextUtils.isEmpty(editText.getText())) {
            return;
        }
        editText.setSelection(editText.getText().length());
    }

    public final void uYRSwDm(View view) {
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final void yxejkub(EditText editText, Function1 function1, Function1 function2, Function1 function3) {
        if (editText != null) {
            editText.addTextChangedListener(new MY3jR(function1, function2, function3));
        }
    }

    public final boolean zDWsfFRp(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return userId.length() >= 3 && userId.length() <= 35 && new Regex("[a-zA-Z0-9_]*").matches(userId);
    }

    public final boolean zPJpxWz(Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
