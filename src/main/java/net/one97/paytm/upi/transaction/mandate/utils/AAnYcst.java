package net.one97.paytm.upi.transaction.mandate.utils;

import android.app.DatePickerDialog;
import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upi.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst extends DatePickerDialog {
    public /* synthetic */ AAnYcst(Context context, DatePickerDialog.OnDateSetListener onDateSetListener, int i10, int i11, int i12, boolean z10, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, onDateSetListener, i10, i11, i12, (i13 & 32) != 0 ? true : z10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(Context context, DatePickerDialog.OnDateSetListener datePickerListener, int i10, int i11, int i12, boolean z10) {
        super(context, NUIvmoc.datePicker, datePickerListener, i10, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(datePickerListener, "datePickerListener");
        setButton(-1, "OK", this);
        if (z10) {
            return;
        }
        setCancelable(false);
        setButton(-2, "", this);
    }
}
