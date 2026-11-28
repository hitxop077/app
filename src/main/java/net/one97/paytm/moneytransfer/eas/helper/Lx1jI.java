package net.one97.paytm.moneytransfer.eas.helper;

import android.content.Context;
import android.os.CountDownTimer;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.work.QLaNltKD;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Lx1jI {
    public Context aXYSYCVY;
    public p437o7.MY3jR.C2138MY3jR eLbhX59K;
    public MY3jR eszJ2B0a;
    public CountDownTimer zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(long j10);

        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends CountDownTimer {
        public final /* synthetic */ Lx1jI eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(long j10, Lx1jI lx1jI) {
            super(j10, 1000L);
            this.eszJ2B0a = lx1jI;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.eszJ2B0a.ivfTYNl();
            O0DWnU.eszJ2B0a("count down", "finish");
            MY3jR mY3jRZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
            if (mY3jRZDWsfFRp != null) {
                mY3jRZDWsfFRp.eszJ2B0a();
            }
            this.eszJ2B0a.ivfTYNl();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            O0DWnU.eszJ2B0a("CollectScheduler", String.valueOf(j10));
            this.eszJ2B0a.ivfTYNl();
            MY3jR mY3jRZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
            if (mY3jRZDWsfFRp != null) {
                mY3jRZDWsfFRp.aXYSYCVY(j10 / ((long) 1000));
            }
            this.eszJ2B0a.ivfTYNl();
        }
    }

    public static final Unit rjljd6i(Lx1jI lx1jI, int i10, QLaNltKD qLaNltKD) {
        if (qLaNltKD != null) {
            lx1jI.ivfTYNl();
            androidx.work.XbU7b xbU7bAXYSYCVY = qLaNltKD.aXYSYCVY();
            ClosedRange closedRangeRangeTo = RangesKt.rangeTo("", "");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(xbU7bAXYSYCVY);
            sb2.append(closedRangeRangeTo);
            O0DWnU.eszJ2B0a("Expire Time Progress", sb2.toString());
            O0DWnU.eszJ2B0a("Expire Time Status", qLaNltKD.eLbhX59K().name() + ">>>>>>>>>>>>>");
            lx1jI.ivfTYNl();
            if (qLaNltKD.eLbhX59K() == QLaNltKD.RFQ3AA8.SUCCEEDED) {
                lx1jI.zPJpxWz(i10 * 1000);
            }
        }
        return Unit.INSTANCE;
    }

    public final boolean dUI84() {
        return this.eLbhX59K != null;
    }

    public final void eLbhX59K() {
        Context context;
        O0DWnU.eszJ2B0a("CollectScheduler", "Collect clean  Worker cancel jobs");
        if (dUI84() && (context = this.aXYSYCVY) != null) {
            com.paytm.taskpilot.JQAVH.MY3jR mY3jR = com.paytm.taskpilot.JQAVH.eszJ2B0a;
            Intrinsics.checkNotNull(context);
            mY3jR.eszJ2B0a(context).eLbhX59K("CollectScheduler");
        }
        if (osx7Pl0E()) {
            CountDownTimer countDownTimer = this.zDWsfFRp;
            if (countDownTimer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCountDownTimerCollect");
                countDownTimer = null;
            }
            countDownTimer.cancel();
        }
    }

    public final void ivfTYNl() {
        O0DWnU.eszJ2B0a(">>>>>>>>>>>>>>>>>>>>>>", ">>>>>>>>>>>>>");
    }

    public final void oZ7qYn(Context context, final int i10, String str, Class task, int i11, RkdvoZ viewLifecycleOwner, MY3jR collectExpireListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(viewLifecycleOwner, "viewLifecycleOwner");
        Intrinsics.checkNotNullParameter(collectExpireListener, "collectExpireListener");
        this.aXYSYCVY = context;
        this.eszJ2B0a = collectExpireListener;
        O0DWnU.eszJ2B0a("CollectScheduler", "Collect clean  Worker");
        Calendar calendarGA0EO = UpiUtilsKT.eszJ2B0a.gA0EO();
        Calendar calendarOZ7qYn = Je.GU39Hcg.oZ7qYn(str);
        if (calendarOZ7qYn != null) {
            ivfTYNl();
            O0DWnU.eszJ2B0a("CollectScheduler", "Expire Time B.E : " + str);
            O0DWnU.eszJ2B0a("CollectScheduler", "Expire Time Before : " + calendarOZ7qYn.getTime());
            O0DWnU.eszJ2B0a("CollectScheduler", "Current Time Before : " + calendarGA0EO.getTime());
            ivfTYNl();
            if (i11 > 0) {
                calendarOZ7qYn.add(13, i11);
            }
            long timeInMillis = calendarOZ7qYn.getTimeInMillis() - calendarGA0EO.getTimeInMillis();
            long j10 = 1000;
            long j11 = timeInMillis / j10;
            O0DWnU.eszJ2B0a("CollectScheduler", "Current Time : " + calendarGA0EO);
            O0DWnU.eszJ2B0a("CollectScheduler", "Expire Time in millis : " + calendarOZ7qYn.getTimeInMillis());
            O0DWnU.eszJ2B0a("CollectScheduler", "Expire Diff Time in millis : " + timeInMillis);
            ivfTYNl();
            if (dUI84() || j11 <= i10) {
                if (5 > j11 || j11 > i10) {
                    collectExpireListener.eszJ2B0a();
                    return;
                } else {
                    zPJpxWz(timeInMillis);
                    return;
                }
            }
            calendarOZ7qYn.set(13, calendarOZ7qYn.get(13) - i10);
            this.eLbhX59K = new p437o7.MY3jR.C2138MY3jR(task).mTWLV((calendarOZ7qYn.getTimeInMillis() - calendarGA0EO.getTimeInMillis()) / j10, TimeUnit.SECONDS).eszJ2B0a("CollectScheduler").aXYSYCVY();
            com.paytm.taskpilot.JQAVH.MY3jR mY3jR = com.paytm.taskpilot.JQAVH.eszJ2B0a;
            com.paytm.taskpilot.JQAVH jqavhEszJ2B0a = mY3jR.eszJ2B0a(context);
            p376m7.MY3jR mY3jR2 = p376m7.MY3jR.POST_TXN_COLLECT_SCHEDULER;
            p345l7.MY3jR mY3jR3 = p345l7.MY3jR.KEEP;
            p437o7.MY3jR.C2138MY3jR c2138MY3jR = this.eLbhX59K;
            if (c2138MY3jR == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mOneTimeTaskRequestCollect");
                c2138MY3jR = null;
            }
            mY3jR.eszJ2B0a(context).zPJpxWz(jqavhEszJ2B0a.osx7Pl0E(mY3jR2, mY3jR3, c2138MY3jR).eszJ2B0a()).observe(viewLifecycleOwner, new AAnYcst(new Function1() { // from class: net.one97.paytm.moneytransfer.eas.helper.JQAVH
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Lx1jI.rjljd6i(this.njNibPNp, i10, (QLaNltKD) obj);
                }
            }));
        }
    }

    public final boolean osx7Pl0E() {
        return this.zDWsfFRp != null;
    }

    public final MY3jR zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public final synchronized void zPJpxWz(long j10) {
        O0DWnU.eszJ2B0a("CollectScheduler", "Collect clean  Worker Timer");
        if (!osx7Pl0E()) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(j10, this);
            this.zDWsfFRp = rfq3aa8;
            rfq3aa8.start();
        }
    }
}
