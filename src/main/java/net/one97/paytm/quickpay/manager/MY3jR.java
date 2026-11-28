package net.one97.paytm.quickpay.manager;

import Ac.HicDZW;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.exoplayer2.WRf.SMGb;
import com.google.gson.Gson;
import com.paytm.network.model.IJRPaytmDataModel;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import net.one97.paytm.LV4CzgpJ;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.quick_pay.StandingInstructionList;
import net.one97.paytm.common.entity.recharge.CJRBillDetails;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrder;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;
import net.one97.paytm.common.entity.shopping.CJRHomePageDetailV2;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageLayoutV2;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.common.entity.wallet.RecentScan;
import net.one97.paytm.common.entity.wallet.RecentSendMoney;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.utils.CPitRVD;
import p497q7.SFMiYa;
import p601tl.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class MY3jR implements LV4CzgpJ {
    public static MY3jR vskcqLTQ;
    public boolean fdmP9GD;
    public List gmzPK;
    public ConcurrentHashMap njNibPNp = new ConcurrentHashMap();
    public CJRHomePageV2 vo5p9AUA = new CJRHomePageV2();
    public boolean xINpNt2d;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements Comparator {
        public int aXYSYCVY(StandingInstructionList standingInstructionList) {
            if (standingInstructionList == null) {
                return -1;
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            try {
                if (TextUtils.isEmpty(standingInstructionList.getNextReminderDate())) {
                    return RFQ3AA8.NONE.getValue();
                }
                Date date = simpleDateFormat.parse(standingInstructionList.getNextReminderDate());
                Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
                calendar.setTime(date);
                Calendar calendar2 = Calendar.getInstance(TimeZone.getDefault());
                calendar2.get(1);
                if (standingInstructionList.isMarkedAsPaid()) {
                    return RFQ3AA8.MARKED_AS_PAID.getValue();
                }
                if ("monthly".equalsIgnoreCase(standingInstructionList.getReminderFrequency())) {
                    if (calendar.get(1) >= calendar2.get(1) && calendar.get(2) == calendar2.get(2) + 1 && calendar.get(5) == calendar2.get(5)) {
                        return 0;
                    }
                    if (calendar.get(1) >= calendar2.get(1) && calendar.get(2) == calendar2.get(2)) {
                        return calendar.get(5) - calendar2.get(5);
                    }
                } else if ("weekly".equalsIgnoreCase(standingInstructionList.getReminderFrequency()) && calendar.get(7) == calendar2.get(7)) {
                    return 0;
                }
                return RFQ3AA8.OVER_DUE.getValue();
            } catch (ParseException e10) {
                e10.getMessage();
            }
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(IJRDataModel iJRDataModel, IJRDataModel iJRDataModel2) {
            int iOZ7qYn;
            long jAXYSYCVY;
            long jOZ7qYn;
            long timestamp = 0;
            if (iJRDataModel instanceof RecentScan) {
                jAXYSYCVY = ((RecentScan) iJRDataModel).getTimestamp();
            } else if (iJRDataModel instanceof RecentSendMoney) {
                jAXYSYCVY = ((RecentSendMoney) iJRDataModel).getTimestamp();
            } else if (iJRDataModel instanceof CJRFrequentOrder) {
                try {
                    if (!((CJRFrequentOrder) iJRDataModel).isBillDueToday() || ((CJRFrequentOrder) iJRDataModel).getCjrBillDetails() == null) {
                        iOZ7qYn = MY3jR.oZ7qYn(((CJRFrequentOrder) iJRDataModel).getPaidOn(), false);
                    } else if (((CJRFrequentOrder) iJRDataModel).getCjrBillDetails().getDueDate() != null) {
                        iOZ7qYn = MY3jR.oZ7qYn(((CJRFrequentOrder) iJRDataModel).getCjrBillDetails().getDueDate(), true);
                    } else {
                        iOZ7qYn = ((CJRFrequentOrder) iJRDataModel).getCjrBillDetails().getExpiry() != null ? MY3jR.oZ7qYn(((CJRFrequentOrder) iJRDataModel).getCjrBillDetails().getExpiry(), true) : MY3jR.oZ7qYn(((CJRFrequentOrder) iJRDataModel).getPaidOn(), true);
                    }
                    jAXYSYCVY = iOZ7qYn;
                    if (jAXYSYCVY == 0) {
                        try {
                            MY3jR.osx7Pl0E().uYRSwDm(true);
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception unused2) {
                    jAXYSYCVY = 0;
                }
            } else if (iJRDataModel instanceof StandingInstructionList) {
                jAXYSYCVY = aXYSYCVY((StandingInstructionList) iJRDataModel);
                if (jAXYSYCVY == 0) {
                    MY3jR.osx7Pl0E().uYRSwDm(true);
                }
            } else {
                jAXYSYCVY = 0;
            }
            if (iJRDataModel2 instanceof RecentScan) {
                timestamp = ((RecentScan) iJRDataModel2).getTimestamp();
            } else if (iJRDataModel2 instanceof RecentSendMoney) {
                timestamp = ((RecentSendMoney) iJRDataModel2).getTimestamp();
            } else if (iJRDataModel2 instanceof CJRFrequentOrder) {
                try {
                    if (((CJRFrequentOrder) iJRDataModel2).isBillDueToday() && ((CJRFrequentOrder) iJRDataModel2).getCjrBillDetails() != null) {
                        if (((CJRFrequentOrder) iJRDataModel2).getCjrBillDetails().getDueDate() != null && (iJRDataModel instanceof CJRFrequentOrder) && ((CJRFrequentOrder) iJRDataModel).isBillDueToday()) {
                            return jAXYSYCVY > ((long) MY3jR.oZ7qYn(((CJRFrequentOrder) iJRDataModel2).getCjrBillDetails().getDueDate(), true)) ? 1 : -1;
                        }
                        if (((CJRFrequentOrder) iJRDataModel2).getCjrBillDetails().getExpiry() != null && (iJRDataModel instanceof CJRFrequentOrder) && ((CJRFrequentOrder) iJRDataModel).isBillDueToday() && jAXYSYCVY <= MY3jR.oZ7qYn(((CJRFrequentOrder) iJRDataModel2).getCjrBillDetails().getExpiry(), true)) {
                            return -1;
                        }
                        return 1;
                    }
                    jOZ7qYn = MY3jR.oZ7qYn(((CJRFrequentOrder) iJRDataModel2).getPaidOn(), false);
                    if (jOZ7qYn == 0) {
                        try {
                            MY3jR.osx7Pl0E().uYRSwDm(true);
                        } catch (Exception unused3) {
                        }
                    }
                    timestamp = jOZ7qYn;
                } catch (Exception unused4) {
                }
            } else if (iJRDataModel2 instanceof StandingInstructionList) {
                jOZ7qYn = aXYSYCVY((StandingInstructionList) iJRDataModel2);
                if (jOZ7qYn == 0) {
                    MY3jR.osx7Pl0E().uYRSwDm(true);
                }
                timestamp = jOZ7qYn;
            }
            return jAXYSYCVY < timestamp ? -1 : 1;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.quickpay.manager.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class RunnableC1949MY3jR implements Runnable {
        public final /* synthetic */ IJRPaytmDataModel njNibPNp;

        public RunnableC1949MY3jR(IJRPaytmDataModel iJRPaytmDataModel) {
            this.njNibPNp = iJRPaytmDataModel;
        }

        @Override // java.lang.Runnable
        public void run() {
            CJRFrequentOrderList cJRFrequentOrderList;
            try {
                IJRPaytmDataModel iJRPaytmDataModel = this.njNibPNp;
                if (iJRPaytmDataModel == null || (cJRFrequentOrderList = (CJRFrequentOrderList) iJRPaytmDataModel) == null) {
                    MY3jR.this.uTIfLNK0();
                } else {
                    List<CJRFrequentOrder> orderList = cJRFrequentOrderList.getOrderList();
                    ArrayList arrayList = new ArrayList();
                    if (orderList != null && orderList.size() > 0) {
                        int size = orderList.size();
                        if (size > 20) {
                            size = 20;
                        }
                        for (int i10 = 0; i10 < size; i10++) {
                            List<CJRBillDetails> list = orderList.get(i10).getmBillDetails();
                            ArrayList<CJRFrequentOrder> arrayList2 = new ArrayList();
                            if (list != null && list.size() > 0) {
                                CJRBillDetails cJRBillDetailsRrOpSI = AL02fFI.rrOpSI(list.get(0), CJRJarvisApplication.getAppContext());
                                if (cJRBillDetailsRrOpSI != null) {
                                    try {
                                        orderList.get(i10).setCjrBillDetails(cJRBillDetailsRrOpSI);
                                        orderList.get(i10).setBillDueToday(true);
                                        arrayList2.add(0, orderList.get(i10).clone());
                                    } catch (CloneNotSupportedException e10) {
                                        HicDZW.eLbhX59K(e10.getMessage());
                                    }
                                }
                                if (arrayList2.size() > 0) {
                                    for (CJRFrequentOrder cJRFrequentOrder : arrayList2) {
                                        if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null && p601tl.HicDZW.eszJ2B0a(cJRFrequentOrder.getFrequentOrderProduct().getCategory_id())) {
                                            arrayList.add(0, cJRFrequentOrder);
                                        }
                                    }
                                } else if (orderList.get(i10) != null && orderList.get(i10).getFrequentOrderProduct() != null && p601tl.HicDZW.eszJ2B0a(orderList.get(i10).getFrequentOrderProduct().getCategory_id())) {
                                    arrayList.add(orderList.get(i10));
                                }
                            } else if (orderList.get(i10) != null && orderList.get(i10).getFrequentOrderProduct() != null && p601tl.HicDZW.eszJ2B0a(orderList.get(i10).getFrequentOrderProduct().getCategory_id())) {
                                arrayList.add(orderList.get(i10));
                            }
                        }
                    }
                    MY3jR.this.njNibPNp.put(2, arrayList);
                }
                MY3jR.this.mTWLV();
                MY3jR.eszJ2B0a(MY3jR.this);
            } catch (Exception unused) {
                MY3jR.eszJ2B0a(MY3jR.this);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        DUE(0),
        NONE(1001),
        MARKED_AS_PAID(1002),
        OVER_DUE(1000);

        int status;

        RFQ3AA8(int i10) {
            this.status = i10;
        }

        public int getValue() {
            return this.status;
        }
    }

    public static /* bridge */ /* synthetic */ p570sl.MY3jR eszJ2B0a(MY3jR mY3jR) {
        mY3jR.getClass();
        return null;
    }

    public static int oZ7qYn(String str, boolean z10) {
        int iRtsRj = AL02fFI.rtsRj(str);
        return iRtsRj < 0 ? RFQ3AA8.OVER_DUE.getValue() : iRtsRj;
    }

    public static MY3jR osx7Pl0E() {
        if (vskcqLTQ == null) {
            vskcqLTQ = new MY3jR();
        }
        return vskcqLTQ;
    }

    public List dUI84() {
        return rjljd6i();
    }

    public void eLbhX59K() {
        this.njNibPNp = new ConcurrentHashMap();
        this.vo5p9AUA = new CJRHomePageV2();
        this.gmzPK = new ArrayList();
        this.zYD7SXW6 = false;
    }

    public void jAM6dcNA(StandingInstructionList standingInstructionList) {
        ArrayList arrayList = new ArrayList();
        List list = this.gmzPK;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (IJRDataModel iJRDataModel : this.gmzPK) {
            if (!(iJRDataModel instanceof StandingInstructionList)) {
                arrayList.add(iJRDataModel);
            } else if (!standingInstructionList.getId().equalsIgnoreCase(((StandingInstructionList) iJRDataModel).getId())) {
                arrayList.add(iJRDataModel);
            } else if (!standingInstructionList.getStatus().equalsIgnoreCase(JQAVH.DEACTIVATE.getStatus())) {
                arrayList.add(standingInstructionList);
            }
        }
        this.gmzPK = arrayList;
    }

    public synchronized void mTWLV() {
        ArrayList arrayList;
        try {
            this.gmzPK = new ArrayList();
            for (Map.Entry entry : this.njNibPNp.entrySet()) {
                if (entry != null && entry.getValue() != null && (arrayList = (ArrayList) entry.getValue()) != null) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        this.gmzPK.add((IJRDataModel) it2.next());
                    }
                }
            }
            osx7Pl0E().uYRSwDm(false);
            Collections.sort(this.gmzPK, new AAnYcst());
        } catch (Exception unused) {
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final boolean q1ORKN(CJRHomePageV2 cJRHomePageV2) {
        return (cJRHomePageV2 == null || cJRHomePageV2.getmPage() == null || osx7Pl0E().ivfTYNl().getmPage().size() <= 0 || osx7Pl0E().ivfTYNl().getmPage().get(0).getHomePageLayoutList() == null || osx7Pl0E().ivfTYNl().getmPage().get(0).getHomePageLayoutList().size() <= 0 || osx7Pl0E().ivfTYNl().getmPage().get(0).getHomePageLayoutList().get(0).getHomePageItemList() == null || osx7Pl0E().ivfTYNl().getmPage().get(0).getHomePageLayoutList().get(0).getHomePageItemList().size() <= 0) ? false : true;
    }

    public boolean qLLw0g() {
        return this.xINpNt2d;
    }

    public void rJCQt16(boolean z10) {
        this.xINpNt2d = z10;
    }

    public final List rjljd6i() {
        ArrayList arrayList = new ArrayList();
        List<IJRDataModel> list = this.gmzPK;
        if (list != null) {
            for (IJRDataModel iJRDataModel : list) {
                if (iJRDataModel instanceof CJRFrequentOrder) {
                    CJRFrequentOrder cJRFrequentOrder = (CJRFrequentOrder) iJRDataModel;
                    if (cJRFrequentOrder != null && (cJRFrequentOrder.getBillReminder() == null || cJRFrequentOrder.getBillReminder().booleanValue())) {
                        arrayList.add(iJRDataModel);
                    }
                } else {
                    arrayList.add(iJRDataModel);
                }
            }
        }
        return arrayList;
    }

    public void rtsRj(ArrayList arrayList) {
        this.njNibPNp.put(0, arrayList);
        mTWLV();
    }

    public void uTIfLNK0() {
        CJRFrequentOrderList frequentOrderList = CJRJarvisApplication.getAppContext().getFrequentOrderList();
        if (frequentOrderList != null) {
            List<CJRFrequentOrder> orderList = frequentOrderList.getOrderList();
            ArrayList arrayList = new ArrayList();
            if (orderList != null && orderList.size() > 0) {
                int size = orderList.size();
                if (size > 20) {
                    size = 20;
                }
                for (int i10 = 0; i10 < size; i10++) {
                    List<CJRBillDetails> list = orderList.get(i10).getmBillDetails();
                    if (list != null && list.size() > 0) {
                        ArrayList<CJRFrequentOrder> arrayList2 = new ArrayList();
                        CJRBillDetails cJRBillDetailsRrOpSI = AL02fFI.rrOpSI(list.get(0), CJRJarvisApplication.getAppContext());
                        if (cJRBillDetailsRrOpSI != null) {
                            try {
                                orderList.get(i10).setCjrBillDetails(cJRBillDetailsRrOpSI);
                                orderList.get(i10).setBillDueToday(true);
                                arrayList2.add(0, orderList.get(i10).clone());
                            } catch (CloneNotSupportedException unused) {
                            }
                        }
                        if (arrayList2.size() > 0) {
                            for (CJRFrequentOrder cJRFrequentOrder : arrayList2) {
                                if (cJRFrequentOrder != null && cJRFrequentOrder.getFrequentOrderProduct() != null && p601tl.HicDZW.eszJ2B0a(cJRFrequentOrder.getFrequentOrderProduct().getCategory_id())) {
                                    arrayList.add(0, cJRFrequentOrder);
                                }
                            }
                        } else if (orderList.get(i10) != null && orderList.get(i10).getFrequentOrderProduct() != null && p601tl.HicDZW.eszJ2B0a(orderList.get(i10).getFrequentOrderProduct().getCategory_id())) {
                            arrayList.add(orderList.get(i10));
                        }
                    } else if (orderList.get(i10) != null && orderList.get(i10).getFrequentOrderProduct() != null && p601tl.HicDZW.eszJ2B0a(orderList.get(i10).getFrequentOrderProduct().getCategory_id())) {
                        arrayList.add(orderList.get(i10));
                    }
                }
            }
            this.njNibPNp.put(2, arrayList);
        }
    }

    public void uYRSwDm(boolean z10) {
        this.fdmP9GD = z10;
    }

    public void yxejkub(CJRHomePageV2 cJRHomePageV2) {
        try {
            CPitRVD.aXYSYCVY(CJRJarvisApplication.getAppContext()).wtGiK9b("default_quick_pay", new Gson().toJson(cJRHomePageV2), true);
        } catch (Exception unused) {
        }
        this.vo5p9AUA = cJRHomePageV2;
    }

    public ArrayList zDWsfFRp() {
        ArrayList<CJRHomePageDetailV2> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (q1ORKN(ivfTYNl())) {
            arrayList.addAll(osx7Pl0E().ivfTYNl().getmPage());
            int size = arrayList.size();
            int i10 = 0;
            for (CJRHomePageDetailV2 cJRHomePageDetailV2 : arrayList) {
                ArrayList<CJRHomePageItem> homePageItemList = cJRHomePageDetailV2.getHomePageLayoutList().get(0).getHomePageItemList();
                if (homePageItemList == null) {
                    homePageItemList = new ArrayList<>();
                }
                Iterator<CJRHomePageItem> it2 = homePageItemList.iterator();
                do {
                    if (!it2.hasNext()) {
                        CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
                        cJRHomePageItem.setName(SFMiYa.ORDER_SUMMARY_STATUS_NULL);
                        cJRHomePageItem.setOther(true);
                        homePageItemList.add(cJRHomePageItem);
                        break;
                    }
                } while (!it2.next().isOther());
                CJRHomePageLayoutV2 cJRHomePageLayoutV2 = cJRHomePageDetailV2.getHomePageLayoutList().get(0);
                if (cJRHomePageLayoutV2 != null) {
                    cJRHomePageLayoutV2.setLast(i10 < size + (-1));
                }
                i10++;
                arrayList2.add(cJRHomePageLayoutV2);
            }
        }
        return arrayList2;
    }

    public void zPJpxWz(ArrayList arrayList, Context context) {
        rtsRj(arrayList);
    }

    @Override // net.one97.paytm.LV4CzgpJ
    public void zYD7SXW6(IJRPaytmDataModel iJRPaytmDataModel, String str) {
        new Thread(new RunnableC1949MY3jR(iJRPaytmDataModel)).start();
    }

    public final CJRHomePageV2 ivfTYNl() {
        try {
            CJRHomePageV2 cJRHomePageV2 = this.vo5p9AUA;
            if (cJRHomePageV2 == null || cJRHomePageV2.getmPage() == null) {
                this.vo5p9AUA = (CJRHomePageV2) new Gson().fromJson(CPitRVD.aXYSYCVY(CJRJarvisApplication.getAppContext()).bsO5Vo(SMGb.AOVeaUHiWEzypc, "", true), CJRHomePageV2.class);
            }
        } catch (Exception unused) {
        }
        return this.vo5p9AUA;
    }

    @Override // net.one97.paytm.LV4CzgpJ
    public void cC1u7(String str) {
    }
}
