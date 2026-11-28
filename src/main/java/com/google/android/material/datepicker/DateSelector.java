package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.internal.ZKBAd;
import java.util.Collection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface DateSelector<S> extends Parcelable {
    static void ahxwvx7(final EditText... editTextArr) {
        if (editTextArr.length == 0) {
            return;
        }
        View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.google.android.material.datepicker.XbU7b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                DateSelector.t6NhO2(editTextArr, view, z10);
            }
        };
        for (EditText editText : editTextArr) {
            editText.setOnFocusChangeListener(onFocusChangeListener);
        }
        final EditText editText2 = editTextArr[0];
        editText2.postDelayed(new Runnable() { // from class: com.google.android.material.datepicker.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                ZKBAd.jAM6dcNA(editText2, false);
            }
        }, 100L);
    }

    static /* synthetic */ void t6NhO2(EditText[] editTextArr, View view, boolean z10) {
        for (EditText editText : editTextArr) {
            if (editText.hasFocus()) {
                return;
            }
        }
        ZKBAd.uYRSwDm(view, false);
    }

    String aaT6EaG(Context context);

    int cn2fu(Context context);

    Collection e0iijGfH();

    boolean g6RGH0();

    Collection hOufK();

    View jQ1un5PA(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, VI3TfJlk vI3TfJlk);

    String kHUok5hr(Context context);

    void r1Qlf(long j10);

    Object xtDvlagA();
}
