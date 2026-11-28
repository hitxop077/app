package com.paytmbank.walletnew.passbook.spendanalytics.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.NUIvmoc;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.Response;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.WaSyW2F;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.passbook.spendanalytics.activities.SpendsByCategoryActivity;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, d2 = {"Lcom/paytmbank/walletnew/passbook/spendanalytics/activities/SpendsByCategoryActivity;", "Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpendsByCategoryActivity extends BaseActivity {
    public static final void z4RQA(SpendsByCategoryActivity spendsByCategoryActivity, View view) {
        spendsByCategoryActivity.finish();
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(UpCEL.wallet_activity_spends_by_category);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        Response response = (Response) getIntent().getSerializableExtra("spends_by_category_item");
        String stringExtra = getIntent().getStringExtra("view_pager_selected_month");
        View viewFindViewById = findViewById(IN53Wicu.travelRecyclerView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        if (response != null) {
            if (stringExtra == null) {
                stringExtra = "";
            }
            recyclerView.setAdapter(new WaSyW2F(this, response, stringExtra));
        }
        View viewFindViewById2 = findViewById(IN53Wicu.backArrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ((ImageButton) viewFindViewById2).setOnClickListener(new View.OnClickListener() { // from class: f9.AXWzg4r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpendsByCategoryActivity.z4RQA(this.njNibPNp, view);
            }
        });
        View viewFindViewById3 = findViewById(IN53Wicu.categoryName);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        Intrinsics.checkNotNull(response);
        ((TextView) viewFindViewById3).setText(response.getDistribution().getKey());
        View viewFindViewById4 = findViewById(IN53Wicu.amount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        String string = getString(KOcix7AQ.wallet_passbook_rs_symbol);
        String strOsx7Pl0E = NUIvmoc.osx7Pl0E(response.getDistribution().getSum());
        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "getFormattedAmount(...)");
        ((TextView) viewFindViewById4).setText("You Spent " + string + StringsKt.replace$default(strOsx7Pl0E, ".00", "", false, 4, (Object) null));
        VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(this), response.getDistribution().getLogo(), null, 2, null).oZ7qYn(), (ImageView) findViewById(IN53Wicu.categoryIcon), null, 2, null);
        View viewFindViewById5 = findViewById(IN53Wicu.noOfPayments);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        if (Intrinsics.areEqual(response.getDistribution().getCnt(), "1")) {
            textView.setText(response.getDistribution().getCnt() + " PAYMENT");
            return;
        }
        textView.setText(response.getDistribution().getCnt() + " PAYMENTS");
    }
}
