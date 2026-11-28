package net.one97.paytm.passbook.utility;

import Jk.lHPv.dmEsJK;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JQAVH extends p497q7.Lx1jI {
    public static final JQAVH rtsRj = new JQAVH();

    public static final Unit fgJ48(View.OnClickListener onClickListener) {
        onClickListener.onClick(null);
        return Unit.INSTANCE;
    }

    public static final Unit gW1Jxr(View.OnClickListener onClickListener) {
        onClickListener.onClick(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void hob1ko(Function0 function0, Ref.ObjectRef objectRef, View view) {
        function0.invoke();
        p106dd.ECK8f eCK8f = (p106dd.ECK8f) objectRef.element;
        if (eCK8f != null) {
            eCK8f.dismissAllowingStateLoss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void iAHTCl(Ref.ObjectRef objectRef, View view) {
        p106dd.ECK8f eCK8f = (p106dd.ECK8f) objectRef.element;
        if (eCK8f != null) {
            eCK8f.dismissAllowingStateLoss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void jZtQfzH(Function0 function0, Ref.ObjectRef objectRef, View view) {
        function0.invoke();
        p106dd.ECK8f eCK8f = (p106dd.ECK8f) objectRef.element;
        if (eCK8f != null) {
            eCK8f.dismissAllowingStateLoss();
        }
    }

    public static final Unit nDrscDv(View.OnClickListener onClickListener) {
        onClickListener.onClick(null);
        return Unit.INSTANCE;
    }

    public final long adXMZ(long j10) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j10);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(BgOcqi.eszJ2B0a.eszJ2B0a());
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        return TimeUnit.MILLISECONDS.toDays(Math.abs(calendar.getTimeInMillis() - calendar2.getTimeInMillis()));
    }

    public final String cD2sVQK(long j10, String outputFormat) {
        Intrinsics.checkNotNullParameter(outputFormat, "outputFormat");
        try {
            Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
            p497q7.BgOcqi.qLLw0g(applicationContext, p497q7.BgOcqi.eLbhX59K(applicationContext));
            String str = new SimpleDateFormat(outputFormat, new Locale(p497q7.BgOcqi.eszJ2B0a())).format(Long.valueOf(j10));
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public final void dqdxF() {
        CWlPQz9u.eszJ2B0a.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()).eTQUrp("tag_add_count", lyNDS() + 1, true);
    }

    public final void ioVdxLDA(Context context) {
        if (context != null) {
            CWlPQz9u.eszJ2B0a.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()).eTQUrp("is_uth_detail_screen_landing_hit_count", p7HVIC(context) + 1, true);
        }
    }

    public final int lyNDS() {
        return CWlPQz9u.eszJ2B0a.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()).rJCQt16("tag_add_count", 1, true);
    }

    public final int p7HVIC(Context context) {
        if (context != null) {
            return CWlPQz9u.eszJ2B0a.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()).rJCQt16("is_uth_detail_screen_landing_hit_count", 0, true);
        }
        return 0;
    }

    public final void pVONR3(Activity activity, Bundle bundle, Exception exc, boolean z10, boolean z11) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        net.one97.paytm.passbook.AAnYcst.aXYSYCVY().showSessionTimeoutAlert(activity, z10 ? activity.getClass().getName() : null, bundle, exc, z10, z11);
    }

    public final String puVo4fuE(String str, String inputFormat, String outputFormat) {
        Intrinsics.checkNotNullParameter(inputFormat, "inputFormat");
        Intrinsics.checkNotNullParameter(outputFormat, "outputFormat");
        try {
            Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
            p497q7.BgOcqi.qLLw0g(applicationContext, p497q7.BgOcqi.eLbhX59K(applicationContext));
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(inputFormat, new Locale(p497q7.BgOcqi.eszJ2B0a()));
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(outputFormat);
            Date date = simpleDateFormat.parse(str);
            String strF65E22u = p497q7.Lx1jI.f65E22u(simpleDateFormat2.format(date), date);
            Intrinsics.checkNotNull(strF65E22u);
            return strF65E22u;
        } catch (Exception unused) {
            return "";
        }
    }

    public final p106dd.ECK8f quq9gmL(FragmentManager supportFragmentMgr, String str, String str2, String str3, String str4, boolean z10, final View.OnClickListener onClickListener, final View.OnClickListener onClickListener2) {
        p106dd.UvR31Td uvR31Td;
        Intrinsics.checkNotNullParameter(supportFragmentMgr, "supportFragmentMgr");
        if (str3 == null || str3.length() == 0 || onClickListener == null) {
            uvR31Td = (str4 == null || str4.length() == 0 || onClickListener2 == null || !(str3 == null || str3.length() == 0)) ? null : new p106dd.UvR31Td(str4, new Function0() { // from class: net.one97.paytm.passbook.utility.XbU7b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return JQAVH.gW1Jxr(onClickListener2);
                }
            }, false, null, 0, 0, null, null, 252, null);
        } else {
            uvR31Td = new p106dd.UvR31Td(str3, new Function0() { // from class: net.one97.paytm.passbook.utility.N1vNRFSd
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return JQAVH.fgJ48(onClickListener);
                }
            }, false, null, 0, 0, null, null, 252, null);
        }
        p106dd.ECK8f eCK8fEszJ2B0a = p106dd.ECK8f.INSTANCE.eszJ2B0a(new p106dd.CWlPQz9u(str == null ? "" : str, str2, true, false, uvR31Td, (str3 == null || str3.length() == 0 || onClickListener == null || str4 == null || str4.length() == 0 || onClickListener2 == null) ? null : new p106dd.UvR31Td(str4, new Function0() { // from class: net.one97.paytm.passbook.utility.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JQAVH.nDrscDv(onClickListener2);
            }
        }, false, null, 0, 0, null, null, 252, null), 0, 0, false, null, 0, 0, 0, 0, 0, null, null, 131016, null));
        eCK8fEszJ2B0a.setCancelable(z10);
        eCK8fEszJ2B0a.show(supportFragmentMgr, "Passbook");
        return eCK8fEszJ2B0a;
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [T, dd.ECK8f] */
    public final p106dd.ECK8f xAtQNfA(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        ?? Quq9gmL = quq9gmL(supportFragmentManager, activity.getString(net.one97.paytm.passbook.Gyx10a.passbook_pass_no_connection), activity.getString(net.one97.paytm.passbook.Gyx10a.passbook_no_internet_msg), activity.getString(net.one97.paytm.passbook.Gyx10a.passbook_ok), null, true, new View.OnClickListener() { // from class: net.one97.paytm.passbook.utility.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.iAHTCl(objectRef, view);
            }
        }, null);
        objectRef.element = Quq9gmL;
        return Quq9gmL;
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [T, dd.ECK8f] */
    public final p106dd.ECK8f csdTuPIG(FragmentActivity activity, final Function0 function0, final Function0 haveMpinFunction) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(function0, dmEsJK.ZnDlhQicNoI);
        Intrinsics.checkNotNullParameter(haveMpinFunction, "haveMpinFunction");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        ?? Quq9gmL = quq9gmL(supportFragmentManager, null, activity.getString(net.one97.paytm.passbook.Gyx10a.passbook_mpin_missing_dlg_txt), activity.getString(net.one97.paytm.passbook.Gyx10a.passbook_set_upi_pin), activity.getString(net.one97.paytm.passbook.Gyx10a.passbook_already_set_upi_pin), true, new View.OnClickListener() { // from class: net.one97.paytm.passbook.utility.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.hob1ko(function0, objectRef, view);
            }
        }, new View.OnClickListener() { // from class: net.one97.paytm.passbook.utility.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.jZtQfzH(haveMpinFunction, objectRef, view);
            }
        });
        objectRef.element = Quq9gmL;
        return Quq9gmL;
    }
}
