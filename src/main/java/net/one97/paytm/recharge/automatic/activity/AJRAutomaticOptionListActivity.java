package net.one97.paytm.recharge.automatic.activity;

import Ac.U080F;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.W7Cnq5;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.HicDZW;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p360lm.GU39Hcg;
import p497q7.SFMiYa;
import p777zl.AAnYcst;
import p777zl.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u001d\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0005J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00101\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u0010.R\u0014\u00103\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u0010.R\u0014\u00105\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b4\u0010.R\u0014\u00107\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b6\u0010.¨\u00068"}, d2 = {"Lnet/one97/paytm/recharge/automatic/activity/AJRAutomaticOptionListActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "Landroid/content/DialogInterface$OnCancelListener;", "Landroid/widget/AdapterView$OnItemClickListener;", "<init>", "()V", "", "z4RQA", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Landroid/widget/AdapterView;", "parent", "Landroid/view/View;", SFConstants.VIEW, "", "position", "", "id", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "kbvYIwF", "", "actionName", "nimiGA", "(Ljava/lang/String;)V", "", "Lzl/AAnYcst;", "njNibPNp", "Ljava/util/List;", "optionList", "vo5p9AUA", "I", "RECHARGE_BILL_PAYMENT", "gmzPK", "AUTO_ADD_MONEY", "zYD7SXW6", "GOLD_SIP", "xINpNt2d", "ACTIVE_SUBSCRIPTION", "fdmP9GD", "SUBSCRIPTION_VIA_PAYTM", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AJRAutomaticOptionListActivity extends PaytmActivity implements DialogInterface.OnCancelListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final List optionList = new ArrayList();

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final int RECHARGE_BILL_PAYMENT = 1;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int AUTO_ADD_MONEY = 2;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final int GOLD_SIP = 4;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final int ACTIVE_SUBSCRIPTION = 8;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final int SUBSCRIPTION_VIA_PAYTM = 16;

    private final void z4RQA() {
        if (getIntent() != null && getIntent().hasExtra("extra_home_data") && ZQB7k.rJCQt16(this)) {
            ZQB7k.sMxPLer(this, "", "", "", "");
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(CJRRechargeUtilities.INSTANCE.getRestringValue(newBase));
    }

    public final void kbvYIwF() {
        CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
        cJRHomePageItem.setUrlType(SFMiYa.URL_TYPE_DIGITAL_GOLD_SIP);
        cJRHomePageItem.setUrl(GTMLoader.eszJ2B0a.rtsRj());
        CJRRechargeUtilities.INSTANCE.launchDeeplink(this, "paytmmp://gold-sip", cJRHomePageItem);
    }

    public final void nimiGA(String actionName) {
        try {
            GU39Hcg.fk0tr(new GU39Hcg(this), MY3jR.eszJ2B0a.eLbhX59K(), actionName, null, null, null, null, null, 124, null);
        } catch (Throwable unused) {
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        onBackPressed();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(net.one97.paytm.recharge.SFMiYa.activity_automatic_option_list);
        z4RQA();
        setSupportActionBar((Toolbar) findViewById(VVpVRy.tool_bar));
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.wtGiK9b(Bv3FS.back_arrow);
        }
        ActionBar supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.sMxPLer(true);
        }
        setTitle(Gyx10a.empty);
        int iIvfTYNl = GTMLoader.eszJ2B0a.ivfTYNl();
        String[] stringArray = getResources().getStringArray(HicDZW.automatic_option_list_titles);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String[] stringArray2 = getResources().getStringArray(HicDZW.automatic_option_list_descriptions);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
        Integer[] numArr = {Integer.valueOf(Bv3FS.ic_paytm_automatic_logo), Integer.valueOf(Bv3FS.add_money_icon_new), Integer.valueOf(Bv3FS.gold_icon), Integer.valueOf(Bv3FS.ic_auth_merchants), Integer.valueOf(Bv3FS.ic_auth_merchants)};
        int i10 = 1;
        int i11 = 0;
        while (i10 < iIvfTYNl) {
            List list = this.optionList;
            String str = stringArray[i11];
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            String str2 = stringArray2[i11];
            Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
            list.add(new AAnYcst(i10, str, str2, numArr[i11].intValue()));
            i10 <<= 1;
            i11++;
        }
        int size = this.optionList.size();
        if (size == 0) {
            U080F.makeText(this, Gyx10a.text_someting_went_wrong, 0).show();
            finish();
        } else if (size != 1) {
            RecyclerView recyclerView = (RecyclerView) findViewById(VVpVRy.options);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(new p719xl.MY3jR(this, this.optionList, this));
            recyclerView.addItemDecoration(new net.one97.paytm.common.widgets.GU39Hcg(W7Cnq5.aXYSYCVY().eLbhX59K(this, Bv3FS.grid_divider)));
        } else {
            onItemClick(null, null, 0, 0L);
            finish();
        }
        Ql.AAnYcst.eszJ2B0a.zPJpxWz(this, MY3jR.eszJ2B0a.zDWsfFRp());
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView parent, View view, int position, long id2) {
        int iELbhX59K = ((AAnYcst) this.optionList.get(position)).eLbhX59K();
        if (iELbhX59K == this.RECHARGE_BILL_PAYMENT) {
            nimiGA(MY3jR.eszJ2B0a.osx7Pl0E());
            if (ZQB7k.rJCQt16(this)) {
                ZQB7k.sMxPLer(this, "", "", "", "");
                return;
            }
            return;
        }
        if (iELbhX59K == this.AUTO_ADD_MONEY) {
            nimiGA(MY3jR.eszJ2B0a.aXYSYCVY());
            CJRRechargeUtilities.INSTANCE.launchDeeplink(this, "paytmmp://cash_wallet?featuretype=add_money&tab=automatic_add_money", new CJRHomePageItem());
            return;
        }
        if (iELbhX59K == this.GOLD_SIP) {
            nimiGA(MY3jR.eszJ2B0a.ivfTYNl());
            kbvYIwF();
            return;
        }
        if (iELbhX59K == this.ACTIVE_SUBSCRIPTION) {
            nimiGA(MY3jR.eszJ2B0a.eszJ2B0a());
            startActivity(new Intent(this, (Class<?>) Ql.MY3jR.eszJ2B0a.eszJ2B0a()));
        } else if (iELbhX59K == this.SUBSCRIPTION_VIA_PAYTM) {
            nimiGA(MY3jR.eszJ2B0a.dUI84());
            CJRRechargeUtilities.INSTANCE.launchDeeplink(this, "paytmmp://ottsubscription-recharge?url=" + GTMLoader.eszJ2B0a.zlPyDfl() + "&pageRedirectUrl=subscription-list", new CJRHomePageItem());
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }
}
