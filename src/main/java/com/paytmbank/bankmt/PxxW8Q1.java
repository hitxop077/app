package com.paytmbank.bankmt;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.wallet.MachineIntelligentRecent;
import net.one97.paytm.common.entity.wallet.RecentSendMoney;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class PxxW8Q1 {
    public static PxxW8Q1 aXYSYCVY;
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        SCANNER,
        NATIVE_CONTACT,
        ENTERED,
        CONTACT_LIST,
        RECENT,
        NONE;


        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f1377h = EnumEntriesKt.enumEntries(a());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized PxxW8Q1 eszJ2B0a() {
            try {
                if (PxxW8Q1.aXYSYCVY == null) {
                    PxxW8Q1.aXYSYCVY = new PxxW8Q1(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return PxxW8Q1.aXYSYCVY;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ PxxW8Q1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void dUI84(IJRDataModel iJRDataModel, Context context) throws Throwable {
        ArrayList arrayListZDWsfFRp;
        try {
            ArrayList arrayListELbhX59K = eLbhX59K(context);
            if (arrayListELbhX59K == null) {
                arrayListZDWsfFRp = new ArrayList(10);
                oZ7qYn(iJRDataModel, context);
            } else {
                arrayListZDWsfFRp = zDWsfFRp(iJRDataModel, arrayListELbhX59K, context);
                if (arrayListZDWsfFRp.size() == 10) {
                    arrayListZDWsfFRp.remove(9);
                }
            }
            arrayListZDWsfFRp.add(0, iJRDataModel);
            HicDZW.eszJ2B0a.eszJ2B0a(context, arrayListZDWsfFRp, p497q7.SFMiYa.RECENTS_DATA_P2P);
        } catch (NumberFormatException unused) {
        }
    }

    public final ArrayList eLbhX59K(Context context) throws Throwable {
        Object objAXYSYCVY = UvR31Td.eszJ2B0a.aXYSYCVY(context, p497q7.SFMiYa.RECENTS_DATA_P2P);
        if (objAXYSYCVY instanceof ArrayList) {
            return (ArrayList) objAXYSYCVY;
        }
        return null;
    }

    public final double eszJ2B0a(double d10, double d11, int i10) {
        return ((((double) i10) * d10) + d11) / ((double) (i10 + 1));
    }

    public final void ivfTYNl(Context context, String str, String str2, String str3, long j10, String str4, String str5, AAnYcst paymentRoute) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentRoute, "paymentRoute");
        RecentSendMoney recentSendMoney = new RecentSendMoney();
        recentSendMoney.setPhoneNumber(str2);
        recentSendMoney.setName(str);
        recentSendMoney.setImageurl(str3);
        recentSendMoney.setTimestamp(j10);
        recentSendMoney.setAmount(str4);
        recentSendMoney.setModeOfPayment(str5);
        recentSendMoney.setRoute(paymentRoute.name());
        dUI84(recentSendMoney, context);
    }

    public final void oZ7qYn(IJRDataModel iJRDataModel, Context context) {
        if (iJRDataModel instanceof RecentSendMoney) {
            String strH50zL1N = p497q7.Lx1jI.h50zL1N(context);
            String strSxIF4R1 = p497q7.Lx1jI.sxIF4R1(context);
            double dCurrentTimeMillis = System.currentTimeMillis();
            int i10 = Calendar.getInstance().get(7);
            if (!TextUtils.isEmpty(strH50zL1N)) {
                RecentSendMoney recentSendMoney = (RecentSendMoney) iJRDataModel;
                MachineIntelligentRecent.Location location = recentSendMoney.getMachineIntelligent().getLocation();
                Intrinsics.checkNotNull(strH50zL1N);
                location.setLatitudeweight(Double.parseDouble(strH50zL1N));
                recentSendMoney.getMachineIntelligent().getLocation().setLatitudeCount(1);
            }
            if (!TextUtils.isEmpty(strSxIF4R1)) {
                RecentSendMoney recentSendMoney2 = (RecentSendMoney) iJRDataModel;
                MachineIntelligentRecent.Location location2 = recentSendMoney2.getMachineIntelligent().getLocation();
                Intrinsics.checkNotNull(strSxIF4R1);
                location2.setLongitudeweight(Double.parseDouble(strSxIF4R1));
                recentSendMoney2.getMachineIntelligent().getLocation().setLongitudeCount(1);
            }
            RecentSendMoney recentSendMoney3 = (RecentSendMoney) iJRDataModel;
            recentSendMoney3.getMachineIntelligent().getTimeOfDay().setTimeOfDayweight(dCurrentTimeMillis);
            recentSendMoney3.getMachineIntelligent().getTimeOfDay().setTimeOfDayCount(1);
            recentSendMoney3.getMachineIntelligent().getWeekday().updateweekdaycount(recentSendMoney3.getMachineIntelligent().getWeekday(), i10);
        }
    }

    public final ArrayList zDWsfFRp(IJRDataModel iJRDataModel, ArrayList arrayList, Context context) {
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            IJRDataModel iJRDataModel2 = (IJRDataModel) it2.next();
            if ((iJRDataModel2 instanceof RecentSendMoney) && (iJRDataModel instanceof RecentSendMoney)) {
                RecentSendMoney recentSendMoney = (RecentSendMoney) iJRDataModel2;
                if (TextUtils.isEmpty(recentSendMoney.getPhoneNumber())) {
                    continue;
                } else {
                    RecentSendMoney recentSendMoney2 = (RecentSendMoney) iJRDataModel;
                    if (StringsKt.equals(recentSendMoney.getPhoneNumber(), recentSendMoney2.getPhoneNumber(), true)) {
                        String strH50zL1N = p497q7.Lx1jI.h50zL1N(context);
                        String strSxIF4R1 = p497q7.Lx1jI.sxIF4R1(context);
                        int i10 = Calendar.getInstance().get(7);
                        double dCurrentTimeMillis = System.currentTimeMillis();
                        if (!TextUtils.isEmpty(strH50zL1N)) {
                            double latitudeweight = recentSendMoney.getMachineIntelligent().getLocation().getLatitudeweight();
                            Intrinsics.checkNotNull(strH50zL1N);
                            recentSendMoney.getMachineIntelligent().getLocation().setLatitudeweight(eszJ2B0a(latitudeweight, Double.parseDouble(strH50zL1N), recentSendMoney.getMachineIntelligent().getLocation().getLatitudeCount()));
                            recentSendMoney.getMachineIntelligent().getLocation().setLatitudeCount(recentSendMoney.getMachineIntelligent().getLocation().getLatitudeCount() + 1);
                        }
                        if (!TextUtils.isEmpty(strSxIF4R1)) {
                            double longitudeweight = recentSendMoney.getMachineIntelligent().getLocation().getLongitudeweight();
                            Intrinsics.checkNotNull(strSxIF4R1);
                            recentSendMoney.getMachineIntelligent().getLocation().setLongitudeweight(eszJ2B0a(longitudeweight, Double.parseDouble(strSxIF4R1), recentSendMoney.getMachineIntelligent().getLocation().getLongitudeCount()));
                            recentSendMoney.getMachineIntelligent().getLocation().setLongitudeCount(recentSendMoney.getMachineIntelligent().getLocation().getLongitudeCount() + 1);
                        }
                        recentSendMoney.getMachineIntelligent().getTimeOfDay().setTimeOfDayweight(eszJ2B0a(recentSendMoney.getMachineIntelligent().getTimeOfDay().getTimeOfDayweight(), dCurrentTimeMillis, recentSendMoney.getMachineIntelligent().getTimeOfDay().getTimeOfDayCount()));
                        recentSendMoney.getMachineIntelligent().getTimeOfDay().setTimeOfDayCount(recentSendMoney.getMachineIntelligent().getTimeOfDay().getTimeOfDayCount() + 1);
                        recentSendMoney.getMachineIntelligent().getWeekday().updateweekdaycount(recentSendMoney.getMachineIntelligent().getWeekday(), i10);
                        recentSendMoney2.setMachineIntelligent(recentSendMoney.getMachineIntelligent());
                        arrayList.remove(iJRDataModel2);
                        return arrayList;
                    }
                }
            }
        }
        oZ7qYn(iJRDataModel, context);
        return arrayList;
    }

    public PxxW8Q1() {
    }
}
