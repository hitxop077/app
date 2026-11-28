package com.paytmbank.walletnew;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import kotlin.Function;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class q8 extends AndroidViewModel {
    public final WeakReference njNibPNp;
    public androidx.lifecycle.AfGFIA vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public MY3jR(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.njNibPNp = new WeakReference(application.getApplicationContext());
        this.vo5p9AUA = new androidx.lifecycle.AfGFIA();
    }

    public static final Unit wsnPLH(q8 q8Var, ZKBAd zKBAd) {
        q8Var.vo5p9AUA.setValue(zKBAd);
        return Unit.INSTANCE;
    }

    public final androidx.lifecycle.ZKBAd hdY4U1I() {
        return this.vo5p9AUA;
    }

    public final void mdZSo(int i10, String emailId) {
        Intrinsics.checkNotNullParameter(emailId, "emailId");
        Triple tripleQ621agW = q621agW(i10);
        Context context = (Context) this.njNibPNp.get();
        W1OfcMSS.aXYSYCVY.ivfTYNl((String) tripleQ621agW.getFirst(), (String) tripleQ621agW.getSecond(), (String) tripleQ621agW.getThird(), com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a(), emailId, context != null ? HPlog.aXYSYCVY(context) : null).observeForever(new MY3jR(new Function1() { // from class: com.paytmbank.walletnew.VG8Ug
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q8.wsnPLH(this.njNibPNp, (ZKBAd) obj);
            }
        }));
    }

    public final String pRC4y(int i10) {
        int i11 = Calendar.getInstance().get(1);
        if (Calendar.getInstance().get(2) < 3) {
            return "01/04/" + ((i11 - 1) - i10) + " - 31/03/" + (i11 - i10);
        }
        return "01/04/" + (i11 - i10) + " - 31/03/" + ((i11 + 1) - i10);
    }

    public final Triple q621agW(int i10) {
        String str;
        String strValueOf;
        String str2;
        int i11 = Calendar.getInstance().get(1);
        if (Calendar.getInstance().get(2) < 3) {
            strValueOf = String.valueOf((i11 - 1) - i10);
            str2 = strValueOf + "-04-01 00:00:00";
            str = (i11 - i10) + "-03-31 23:59:59";
        } else {
            String strValueOf2 = String.valueOf(i11 - i10);
            str = ((i11 + 1) - i10) + "-03-31 23:59:59";
            strValueOf = strValueOf2;
            str2 = strValueOf2 + "-04-01 00:00:00";
        }
        return new Triple(str2, str, strValueOf);
    }
}
