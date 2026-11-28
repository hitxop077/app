package com.paytmbank.walletnew;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.passbook.spendanalytics.activities.SpendAnalyticsMainActivity;
import com.paytmbank.walletnew.passbook.spendanalytics.activities.SpendAnalyticsTransactionDetailActivity;
import com.paytmbank.walletnew.passbook.spendanalytics.piechart.CircularGraphView;
import com.paytmbank.walletnew.utilitycommon.ShimmerFrameLayout;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;
import java.text.DateFormatSymbols;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.models.QrScanSessionLogger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VaWqGHV {
    public Context eszJ2B0a;

    public VaWqGHV(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    public static final void ivfTYNl(VaWqGHV vaWqGHV, ArrayList arrayList, int i10, String str, View view) {
        Object obj = arrayList.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        vaWqGHV.zDWsfFRp((Response) obj, str);
    }

    public static final void qLLw0g(VaWqGHV vaWqGHV, ArrayList arrayList, int i10, String str, View view) {
        Object obj = arrayList.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        vaWqGHV.zDWsfFRp((Response) obj, str);
    }

    public static final void uYRSwDm(VaWqGHV vaWqGHV, ArrayList arrayList, int i10, String str, View view) {
        Object obj = arrayList.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        vaWqGHV.zDWsfFRp((Response) obj, str);
    }

    public final ArrayList aXYSYCVY() {
        ArrayList arrayList = new ArrayList();
        int i10 = Calendar.getInstance().get(2);
        int i11 = Calendar.getInstance().get(1);
        for (int i12 = 0; i12 != 6 && (i10 != 4 || !String.valueOf(i11).contentEquals("2019")); i12++) {
            String strEszJ2B0a = eszJ2B0a(i10);
            if (strEszJ2B0a != null) {
                arrayList.add(strEszJ2B0a + "," + i11);
            }
            i10--;
            if (i10 == -1) {
                i11 = Calendar.getInstance().get(1) - 1;
                i10 = 11;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size > 0; size--) {
            arrayList2.add(arrayList.get(size - 1));
        }
        return arrayList2;
    }

    public final void dUI84(ArrayList arrayList) {
        arrayList.add(new Response(new SpendAnalyticsDistribution(null, "0", null, "0", "7"), null, 2, null));
        arrayList.add(new Response(new SpendAnalyticsDistribution(null, "0", null, "0", "5"), null, 2, null));
        arrayList.add(new Response(new SpendAnalyticsDistribution(null, "0", null, "0", "2"), null, 2, null));
        arrayList.add(new Response(new SpendAnalyticsDistribution(null, "0", null, "0", "45"), null, 2, null));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ce  */
    public final ArrayList eLbhX59K(ArrayList moneySpentReceivedList, WalletRoboTextView tvAmount) {
        int i10;
        SpendAnalyticsDistribution distribution;
        String sum;
        SpendAnalyticsDistribution distribution2;
        String sum2;
        Intrinsics.checkNotNullParameter(moneySpentReceivedList, "moneySpentReceivedList");
        Intrinsics.checkNotNullParameter(tvAmount, "tvAmount");
        ArrayList arrayList = new ArrayList();
        int size = moneySpentReceivedList.size();
        float f10 = 0.0f;
        int i11 = 0;
        float f11 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            Response response = (Response) moneySpentReceivedList.get(i12);
            f11 += (response == null || (distribution2 = response.getDistribution()) == null || (sum2 = distribution2.getSum()) == null) ? 0.0f : Float.parseFloat(sum2);
        }
        String strOsx7Pl0E = NUIvmoc.osx7Pl0E(String.valueOf(f11));
        tvAmount.setText("₹" + (strOsx7Pl0E != null ? StringsKt.replace$default(strOsx7Pl0E, ".00", "", false, 4, (Object) null) : null));
        DecimalFormat decimalFormat = new DecimalFormat("###.##");
        try {
            int size2 = moneySpentReceivedList.size() - 1;
            i10 = 0;
            while (i11 < size2) {
                try {
                    Response response2 = (Response) moneySpentReceivedList.get(i11);
                    Float fValueOf = (response2 == null || (distribution = response2.getDistribution()) == null || (sum = distribution.getSum()) == null) ? null : Float.valueOf((Float.parseFloat(sum) / f11) * 100);
                    if (String.valueOf(fValueOf).contentEquals("NaN")) {
                        arrayList.add("0");
                        i10 = 1;
                    } else {
                        String str = decimalFormat.format(fValueOf);
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        f10 += Float.parseFloat(str);
                        arrayList.add(decimalFormat.format(fValueOf).toString());
                    }
                    i11++;
                } catch (NumberFormatException unused) {
                    i11 = i10;
                    i10 = i11;
                    if (i10 != 0) {
                        arrayList.add("0");
                    } else {
                        arrayList.add(decimalFormat.format(Float.valueOf(100.0f - f10)).toString());
                    }
                    return arrayList;
                }
            }
        } catch (NumberFormatException unused2) {
        }
        if (i10 != 0) {
            arrayList.add("0");
        } else {
            arrayList.add(decimalFormat.format(Float.valueOf(100.0f - f10)).toString());
        }
        return arrayList;
    }

    public final String eszJ2B0a(int i10) {
        String[] months = new DateFormatSymbols().getMonths();
        return (String) CollectionsKt.arrayListOf(Arrays.copyOf(months, months.length)).get(i10);
    }

    public final void oZ7qYn(ArrayList moneySpentList, Context context) {
        String cnt;
        String sum;
        Intrinsics.checkNotNullParameter(moneySpentList, "moneySpentList");
        Intrinsics.checkNotNullParameter(context, "context");
        int size = moneySpentList.size();
        Response response = null;
        int i10 = -1;
        for (int i11 = 0; i11 < size; i11++) {
            if (String.valueOf(((Response) moneySpentList.get(i11)).getDistribution().getKey()).contentEquals(QrScanSessionLogger.ACTION_OTHERS)) {
                response = (Response) moneySpentList.get(i11);
                i10 = i11;
            }
        }
        if (i10 != -1) {
            moneySpentList.remove(i10);
            if (response != null) {
                moneySpentList.add(response);
            }
        }
        if (moneySpentList.size() > 5) {
            int size2 = moneySpentList.size();
            int i12 = 0;
            float f10 = 0.0f;
            for (int i13 = 5; i13 < size2; i13++) {
                Object obj = moneySpentList.get(i13);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                Response response2 = (Response) obj;
                SpendAnalyticsDistribution distribution = response2.getDistribution();
                f10 += (distribution == null || (sum = distribution.getSum()) == null) ? 0.0f : Float.parseFloat(sum);
                SpendAnalyticsDistribution distribution2 = response2.getDistribution();
                i12 += (distribution2 == null || (cnt = distribution2.getCnt()) == null) ? 0 : Integer.parseInt(cnt);
            }
            moneySpentList.add(5, new Response(new SpendAnalyticsDistribution(null, String.valueOf(i12), null, String.valueOf(f10), context.getString(KOcix7AQ.wallet_passbook_sa_other_categories)), null, 2, null));
            List listSubList = moneySpentList.subList(6, moneySpentList.size());
            if (listSubList != null) {
                listSubList.clear();
            }
        }
    }

    public final void osx7Pl0E(SpendAnalyticsMainActivity spendAnalyticsMainActivity, final ArrayList favStoresList, final String selectedMonth) {
        SpendAnalyticsDistribution distribution;
        SpendAnalyticsDistribution distribution2;
        SpendAnalyticsDistribution distribution3;
        SpendAnalyticsDistribution distribution4;
        SpendAnalyticsDistribution distribution5;
        SpendAnalyticsDistribution distribution6;
        SpendAnalyticsDistribution distribution7;
        SpendAnalyticsDistribution distribution8;
        SpendAnalyticsDistribution distribution9;
        Intrinsics.checkNotNullParameter(spendAnalyticsMainActivity, "spendAnalyticsMainActivity");
        Intrinsics.checkNotNullParameter(favStoresList, "favStoresList");
        Intrinsics.checkNotNullParameter(selectedMonth, "selectedMonth");
        if (favStoresList.size() == 0) {
            spendAnalyticsMainActivity.getTvFavStores().setVisibility(8);
            spendAnalyticsMainActivity.getLayoutFavStores().setVisibility(8);
        } else {
            spendAnalyticsMainActivity.getTvFavStores().setVisibility(0);
            spendAnalyticsMainActivity.getLayoutFavStores().setVisibility(0);
        }
        spendAnalyticsMainActivity.getFavStoreCv1().setVisibility(4);
        spendAnalyticsMainActivity.getFavStoreCv2().setVisibility(4);
        spendAnalyticsMainActivity.getFavStoreCv3().setVisibility(4);
        int size = favStoresList.size();
        for (final int i10 = 0; i10 < size; i10++) {
            spendAnalyticsMainActivity.getLayoutFavStores().setVisibility(0);
            String mdn = null;
            if (i10 == 0) {
                spendAnalyticsMainActivity.getFavStoreCv1().setVisibility(0);
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.eszJ2B0a);
                Response response = (Response) favStoresList.get(i10);
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, (response == null || (distribution3 = response.getDistribution()) == null) ? null : distribution3.getLogo(), null, 2, null).oZ7qYn(), spendAnalyticsMainActivity.getFavStoreivStoreIcon1(), null, 2, null);
                WalletRoboTextView favStoretvSpentAmount1 = spendAnalyticsMainActivity.getFavStoretvSpentAmount1();
                Response response2 = (Response) favStoresList.get(i10);
                String strOsx7Pl0E = NUIvmoc.osx7Pl0E((response2 == null || (distribution2 = response2.getDistribution()) == null) ? null : distribution2.getSum());
                Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "getFormattedAmount(...)");
                favStoretvSpentAmount1.setText("₹" + StringsKt.replace$default(strOsx7Pl0E, ".00", "", false, 4, (Object) null));
                WalletRoboTextView favStoretvStoreName1 = spendAnalyticsMainActivity.getFavStoretvStoreName1();
                Response response3 = (Response) favStoresList.get(i10);
                if (response3 != null && (distribution = response3.getDistribution()) != null) {
                    mdn = distribution.getMdn();
                }
                favStoretvStoreName1.setText(mdn);
                spendAnalyticsMainActivity.getFavStoreCv1().setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.IRrwwG
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VaWqGHV.ivfTYNl(this.njNibPNp, favStoresList, i10, selectedMonth, view);
                    }
                });
            } else if (i10 == 1) {
                spendAnalyticsMainActivity.getFavStoreCv2().setVisibility(0);
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a2 = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(spendAnalyticsMainActivity);
                Response response4 = (Response) favStoresList.get(i10);
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a2, (response4 == null || (distribution6 = response4.getDistribution()) == null) ? null : distribution6.getLogo(), null, 2, null), spendAnalyticsMainActivity.getFavStoreivStoreIcon2(), null, 2, null);
                WalletRoboTextView favStoretvSpentAmount2 = spendAnalyticsMainActivity.getFavStoretvSpentAmount2();
                Response response5 = (Response) favStoresList.get(i10);
                String strOsx7Pl0E2 = NUIvmoc.osx7Pl0E((response5 == null || (distribution5 = response5.getDistribution()) == null) ? null : distribution5.getSum());
                Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E2, "getFormattedAmount(...)");
                favStoretvSpentAmount2.setText("₹" + StringsKt.replace$default(strOsx7Pl0E2, ".00", "", false, 4, (Object) null));
                WalletRoboTextView favStoretvStoreName2 = spendAnalyticsMainActivity.getFavStoretvStoreName2();
                Response response6 = (Response) favStoresList.get(i10);
                if (response6 != null && (distribution4 = response6.getDistribution()) != null) {
                    mdn = distribution4.getMdn();
                }
                favStoretvStoreName2.setText(mdn);
                spendAnalyticsMainActivity.getFavStoreCv2().setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.IWz0xF
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VaWqGHV.qLLw0g(this.njNibPNp, favStoresList, i10, selectedMonth, view);
                    }
                });
            } else if (i10 == 2) {
                spendAnalyticsMainActivity.getFavStoreCv3().setVisibility(0);
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a3 = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(spendAnalyticsMainActivity);
                Response response7 = (Response) favStoresList.get(i10);
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a3, (response7 == null || (distribution9 = response7.getDistribution()) == null) ? null : distribution9.getLogo(), null, 2, null), spendAnalyticsMainActivity.getFavStoreivStoreIcon3(), null, 2, null);
                WalletRoboTextView favStoretvSpentAmount3 = spendAnalyticsMainActivity.getFavStoretvSpentAmount3();
                Response response8 = (Response) favStoresList.get(i10);
                String strOsx7Pl0E3 = NUIvmoc.osx7Pl0E((response8 == null || (distribution8 = response8.getDistribution()) == null) ? null : distribution8.getSum());
                Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E3, "getFormattedAmount(...)");
                favStoretvSpentAmount3.setText("₹" + StringsKt.replace$default(strOsx7Pl0E3, ".00", "", false, 4, (Object) null));
                WalletRoboTextView favStoretvStoreName3 = spendAnalyticsMainActivity.getFavStoretvStoreName3();
                Response response9 = (Response) favStoresList.get(i10);
                if (response9 != null && (distribution7 = response9.getDistribution()) != null) {
                    mdn = distribution7.getMdn();
                }
                favStoretvStoreName3.setText(mdn);
                spendAnalyticsMainActivity.getFavStoreCv3().setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.KpeuU
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VaWqGHV.uYRSwDm(this.njNibPNp, favStoresList, i10, selectedMonth, view);
                    }
                });
            }
        }
    }

    public final void q1ORKN(ArrayList arrayList) {
        arrayList.add(new Response(new SpendAnalyticsDistribution(null, "0", null, "0", "Travel"), null, 2, null));
        arrayList.add(new Response(new SpendAnalyticsDistribution(null, "0", null, "0", "Food & Beverage"), null, 2, null));
        arrayList.add(new Response(new SpendAnalyticsDistribution(null, "0", null, "0", "Shopping"), null, 2, null));
        arrayList.add(new Response(new SpendAnalyticsDistribution(null, "0", null, "0", "Entertainment"), null, 2, null));
        arrayList.add(new Response(new SpendAnalyticsDistribution(null, "0", null, "0", "Recharges & Bill Payment"), null, 2, null));
        arrayList.add(new Response(new SpendAnalyticsDistribution(null, "0", null, "0", QrScanSessionLogger.ACTION_OTHERS), null, 2, null));
        Context context = this.eszJ2B0a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.spendanalytics.activities.SpendAnalyticsMainActivity");
        ((SpendAnalyticsMainActivity) context).getTvSpendsByCategory().setVisibility(8);
    }

    public final void rjljd6i(ArrayList moneySpentReceivedList, CircularGraphView moneySpentReceivedChart, RecyclerView rvMoneySpentReceived, SpendAnalyticsMainActivity activity, String chartType, WalletRoboTextView tvAmount) {
        SpendAnalyticsDistribution distribution;
        SpendAnalyticsDistribution distribution2;
        String sum;
        SpendAnalyticsDistribution distribution3;
        SpendAnalyticsDistribution distribution4;
        SpendAnalyticsDistribution distribution5;
        String sum2;
        SpendAnalyticsDistribution distribution6;
        Intrinsics.checkNotNullParameter(moneySpentReceivedList, "moneySpentReceivedList");
        Intrinsics.checkNotNullParameter(moneySpentReceivedChart, "moneySpentReceivedChart");
        Intrinsics.checkNotNullParameter(rvMoneySpentReceived, "rvMoneySpentReceived");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(chartType, "chartType");
        Intrinsics.checkNotNullParameter(tvAmount, "tvAmount");
        ArrayList<XbU7b> arrayList = new ArrayList<>();
        Intrinsics.areEqual(chartType, "money_received_chart");
        int size = moneySpentReceivedList.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            String key = null;
            if (Intrinsics.areEqual(chartType, "money_spent_chart")) {
                C1os3 c1os3 = C1os3.eszJ2B0a;
                Response response = (Response) moneySpentReceivedList.get(i10);
                Integer numELbhX59K = c1os3.eLbhX59K((response == null || (distribution6 = response.getDistribution()) == null) ? null : distribution6.getKey());
                Response response2 = (Response) moneySpentReceivedList.get(i10);
                Float fValueOf = (response2 == null || (distribution5 = response2.getDistribution()) == null || (sum2 = distribution5.getSum()) == null) ? null : Float.valueOf(Float.parseFloat(sum2));
                Response response3 = (Response) moneySpentReceivedList.get(i10);
                if (response3 != null && (distribution4 = response3.getDistribution()) != null) {
                    key = distribution4.getKey();
                }
                arrayList.add(new XbU7b(numELbhX59K, fValueOf, key, 0.0f, 0.0f, 24, null));
            } else if (Intrinsics.areEqual(chartType, "money_received_chart")) {
                C1os3 c1os4 = C1os3.eszJ2B0a;
                Response response4 = (Response) moneySpentReceivedList.get(i10);
                Integer numZDWsfFRp = c1os4.zDWsfFRp((response4 == null || (distribution3 = response4.getDistribution()) == null) ? null : distribution3.getKey());
                Response response5 = (Response) moneySpentReceivedList.get(i10);
                Float fValueOf2 = (response5 == null || (distribution2 = response5.getDistribution()) == null || (sum = distribution2.getSum()) == null) ? null : Float.valueOf(Float.parseFloat(sum));
                Response response6 = (Response) moneySpentReceivedList.get(i10);
                if (response6 != null && (distribution = response6.getDistribution()) != null) {
                    key = distribution.getKey();
                }
                arrayList.add(new XbU7b(numZDWsfFRp, fValueOf2, key, 0.0f, 0.0f, 24, null));
            }
        }
        if (arrayList.size() == 0) {
            arrayList.add(new XbU7b(Integer.valueOf(Color.parseColor("#dde5ed")), Float.valueOf(1.0f), null, 0.0f, 0.0f, 24, null));
            if (Intrinsics.areEqual(chartType, "money_received_chart")) {
                dUI84(moneySpentReceivedList);
            } else if (Intrinsics.areEqual(chartType, "money_spent_chart")) {
                q1ORKN(moneySpentReceivedList);
            }
            z10 = true;
        }
        moneySpentReceivedChart.setData(arrayList);
        QwG7ExJ qwG7ExJ = new QwG7ExJ(moneySpentReceivedList, eLbhX59K(moneySpentReceivedList, tvAmount), activity, chartType, z10, this.eszJ2B0a);
        rvMoneySpentReceived.setAdapter(qwG7ExJ);
        qwG7ExJ.notifyDataSetChanged();
    }

    public final ArrayList uTIfLNK0(ArrayList spendsByCategoryList) {
        Intrinsics.checkNotNullParameter(spendsByCategoryList, "spendsByCategoryList");
        int size = spendsByCategoryList.size();
        Response response = null;
        int i10 = -1;
        for (int i11 = 0; i11 < size; i11++) {
            if (String.valueOf(((Response) spendsByCategoryList.get(i11)).getDistribution().getKey()).contentEquals(QrScanSessionLogger.ACTION_OTHERS)) {
                response = (Response) spendsByCategoryList.get(i11);
                i10 = i11;
            }
        }
        if (i10 != -1) {
            spendsByCategoryList.remove(i10);
            if (response != null) {
                spendsByCategoryList.add(response);
            }
        }
        return spendsByCategoryList;
    }

    public final void zDWsfFRp(Response response, String str) {
        S973Qs5 s973Qs5 = new S973Qs5(response.getDistribution().getCnt(), response.getDistribution().getKey(), response.getDistribution().getLogo(), response.getDistribution().getMdn(), response.getDistribution().getSum(), str);
        Intent intent = new Intent(this.eszJ2B0a, (Class<?>) SpendAnalyticsTransactionDetailActivity.class);
        intent.putExtra("request_store_history", s973Qs5);
        this.eszJ2B0a.startActivity(intent);
    }

    public final void zPJpxWz(boolean z10, ArrayList viewList, ShimmerFrameLayout shimmerFrameLayout) {
        Intrinsics.checkNotNullParameter(viewList, "viewList");
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.q1ORKN();
        }
        if (z10) {
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.setVisibility(0);
            }
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.qLLw0g();
            }
            int size = viewList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) viewList.get(i10)).setVisibility(4);
            }
            return;
        }
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.setVisibility(4);
        }
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.q1ORKN();
        }
        int size2 = viewList.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((View) viewList.get(i11)).setVisibility(0);
        }
    }
}
