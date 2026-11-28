package bcbyb2;

import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RxOSikXE {
    public Long aXYSYCVY;
    public long eLbhX59K;
    public com.google.android.gms.internal.measurement.Y1YjOjK6 eszJ2B0a;
    public final /* synthetic */ ZM7caB zDWsfFRp;

    public final com.google.android.gms.internal.measurement.Y1YjOjK6 eszJ2B0a(String str, com.google.android.gms.internal.measurement.Y1YjOjK6 y1YjOjK6) {
        Object obj;
        String strHOK23P5 = y1YjOjK6.hOK23P5();
        List listYiLiUsMh = y1YjOjK6.yiLiUsMh();
        this.zDWsfFRp.uTIfLNK0();
        Long l10 = (Long) A7mylo.pXVfQS(y1YjOjK6, "_eid");
        boolean z10 = l10 != null;
        if (z10 && strHOK23P5.equals("_ep")) {
            f5zilcb.VVpVRy.uTIfLNK0(l10);
            this.zDWsfFRp.uTIfLNK0();
            strHOK23P5 = (String) A7mylo.pXVfQS(y1YjOjK6, "_en");
            if (TextUtils.isEmpty(strHOK23P5)) {
                this.zDWsfFRp.dUI84().z3luKc().aXYSYCVY("Extra parameter without an event name. eventId", l10);
                return null;
            }
            if (this.eszJ2B0a == null || this.aXYSYCVY == null || l10.longValue() != this.aXYSYCVY.longValue()) {
                Pair pairFk0tr = this.zDWsfFRp.yxejkub().fk0tr(str, l10);
                if (pairFk0tr == null || (obj = pairFk0tr.first) == null) {
                    this.zDWsfFRp.dUI84().z3luKc().eLbhX59K("Extra parameter without existing main event. eventName, eventId", strHOK23P5, l10);
                    return null;
                }
                this.eszJ2B0a = (com.google.android.gms.internal.measurement.Y1YjOjK6) obj;
                this.eLbhX59K = ((Long) pairFk0tr.second).longValue();
                this.zDWsfFRp.uTIfLNK0();
                this.aXYSYCVY = (Long) A7mylo.pXVfQS(this.eszJ2B0a, "_eid");
            }
            long j10 = this.eLbhX59K - 1;
            this.eLbhX59K = j10;
            if (j10 <= 0) {
                Bv3FS bv3FSYxejkub = this.zDWsfFRp.yxejkub();
                bv3FSYxejkub.q1ORKN();
                bv3FSYxejkub.dUI84().ceTXybVl().aXYSYCVY("Clearing complex main event info. appId", str);
                try {
                    bv3FSYxejkub.mK94T().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                } catch (SQLiteException e10) {
                    bv3FSYxejkub.dUI84().gA0EO().aXYSYCVY("Error clearing complex main event", e10);
                }
            } else {
                this.zDWsfFRp.yxejkub().qCP0O(str, l10, this.eLbhX59K, this.eszJ2B0a);
            }
            ArrayList arrayList = new ArrayList();
            for (com.google.android.gms.internal.measurement.Ln4GY ln4GY : this.eszJ2B0a.yiLiUsMh()) {
                this.zDWsfFRp.uTIfLNK0();
                if (A7mylo.jdF33N(y1YjOjK6, ln4GY.gOqrBax()) == null) {
                    arrayList.add(ln4GY);
                }
            }
            if (arrayList.isEmpty()) {
                this.zDWsfFRp.dUI84().z3luKc().aXYSYCVY("No unique parameters in main event. eventName", strHOK23P5);
            } else {
                arrayList.addAll(listYiLiUsMh);
                listYiLiUsMh = arrayList;
            }
        } else if (z10) {
            this.aXYSYCVY = l10;
            this.eszJ2B0a = y1YjOjK6;
            this.zDWsfFRp.uTIfLNK0();
            long jLongValue = ((Long) A7mylo.egsKh(y1YjOjK6, "_epc", 0L)).longValue();
            this.eLbhX59K = jLongValue;
            if (jLongValue <= 0) {
                this.zDWsfFRp.dUI84().z3luKc().aXYSYCVY("Complex event with zero extra param count. eventName", strHOK23P5);
            } else {
                this.zDWsfFRp.yxejkub().qCP0O(str, (Long) f5zilcb.VVpVRy.uTIfLNK0(l10), this.eLbhX59K, y1YjOjK6);
            }
        }
        return (com.google.android.gms.internal.measurement.Y1YjOjK6) ((com.google.android.gms.internal.measurement.XxnYoM8) ((com.google.android.gms.internal.measurement.Y1YjOjK6.MY3jR) y1YjOjK6.bsO5Vo()).eTQUrp(strHOK23P5).fk0tr().mK94T(listYiLiUsMh).uYRSwDm());
    }

    public RxOSikXE(ZM7caB zM7caB) {
        this.zDWsfFRp = zM7caB;
    }
}
