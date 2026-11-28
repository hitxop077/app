package net.one97.paytm.recharge.metro.activity;

import Ac.RFQ3AA8;
import Ql.AAnYcst;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.metro.utils.CJRMetroUtils;
import net.one97.storefront.utils.SFConstants;
import p025am.MY3jR;
import p360lm.GU39Hcg;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\tJ\u0019\u0010\u0012\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\tJ\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aR\"\u0010!\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u0016R$\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00100\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b1\u0010+R\u0014\u00104\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b3\u0010+¨\u00065"}, d2 = {"Lnet/one97/paytm/recharge/metro/activity/AJRActiveMetroTicketListActivity;", "Lnet/one97/paytm/recharge/metro/activity/CJRBaseMetroActivity;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", SFConstants.VIEW, "onClick", "(Landroid/view/View;)V", "onBackPressed", "rNBr2J6", "args", "vzUOf", "tEbMphw", "", "hasNoOfflineTickets", "tsE7SX", "(Z)V", "", "", "unpHX", "()Ljava/util/List;", "jac3rpKK", "sRtu3PUY", "Z", "getShowSingleTicket", "()Z", "setShowSingleTicket", "showSingleTicket", "Ljava/io/Serializable;", "ytgMq", "Ljava/io/Serializable;", "getActiveMetroTickets", "()Ljava/io/Serializable;", "setActiveMetroTickets", "(Ljava/io/Serializable;)V", SFMiYa.EXTRA_ACTIVE_METRO_TICKETS, "lw3QOa", "Ljava/lang/String;", "getMCategoryVerticalName", "()Ljava/lang/String;", "setMCategoryVerticalName", "(Ljava/lang/String;)V", "mCategoryVerticalName", "qLTwSRg", "eventCategoryOfflineTickets", "kEFka3", "screenNameOfflineTickets", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AJRActiveMetroTicketListActivity extends CJRBaseMetroActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public boolean showSingleTicket;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public Serializable activeMetroTickets;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public String mCategoryVerticalName = "";

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final String eventCategoryOfflineTickets = "metro_no_connectivity_use";

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final String screenNameOfflineTickets = "metro_no_connectivity_home";

    public final List jac3rpKK() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List listELbhX59K = CJRMetroUtils.eszJ2B0a.eLbhX59K();
        if (listELbhX59K != null) {
            Iterator it2 = listELbhX59K.iterator();
            while (it2.hasNext()) {
                String type = ((CJRActiveMetroTicketModel) it2.next()).getType();
                if (type != null) {
                    linkedHashSet.add(type);
                }
            }
        }
        return CollectionsKt.toList(linkedHashSet);
    }

    @Override // net.one97.paytm.recharge.metro.activity.CJRBaseMetroActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (CJRMetroUtils.eszJ2B0a.eTQUrp()) {
            setResult(1004);
        }
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i10 = VVpVRy.see_offline_ticket;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            AAnYcst.eszJ2B0a.ivfTYNl(this, this.eventCategoryOfflineTickets, "metro_no_connectivity_see_offline_click", "", "", this.screenNameOfflineTickets, "utility");
            rNBr2J6();
            return;
        }
        int i11 = VVpVRy.retry_button;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            AAnYcst.eszJ2B0a.ivfTYNl(this, this.eventCategoryOfflineTickets, "metro_no_connectivity_try_again_click", "", "", this.screenNameOfflineTickets, "utility");
            if (Lx1jI.eGN7m5(this)) {
                CJRMetroUtils.Companion.gA0EO(CJRMetroUtils.eszJ2B0a, this, null, 2, null);
            } else {
                Lx1jI.vX83xAS8(this, getResources().getString(Gyx10a.title_connection_problem), getResources().getString(Gyx10a.msg_connection_problem));
            }
        }
    }

    public final void rNBr2J6() {
        Bundle bundle = new Bundle();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            bundle.putAll(extras);
        }
        Serializable serializable = this.activeMetroTickets;
        if (!(serializable instanceof List)) {
            if (serializable == null || getIntent().getBooleanExtra("metro_offline", false)) {
                tsE7SX(true);
                return;
            } else {
                tEbMphw(bundle);
                return;
            }
        }
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.collections.List<net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (List) serializable) {
            if (((CJRActiveMetroTicketModel) obj).getQrCodes() != null) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 1) {
            bundle.putSerializable(SFMiYa.EXTRA_ACTIVE_METRO_TICKETS, arrayList);
            vzUOf(bundle);
            return;
        }
        if (arrayList.isEmpty()) {
            tsE7SX(true);
            return;
        }
        Object obj2 = arrayList.get(0);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.io.Serializable");
        bundle.putSerializable(SFMiYa.EXTRA_ACTIVE_METRO_TICKETS, (Serializable) obj2);
        if (getIntent().getBooleanExtra("metro_offline", false)) {
            String strEszJ2B0a = CJRMetroUtils.AAnYcst.Companion.eszJ2B0a(((CJRActiveMetroTicketModel) arrayList.get(0)).getProductType());
            if (strEszJ2B0a == null) {
                strEszJ2B0a = getIntent().getStringExtra("operator");
            }
            bundle.putString("operator", strEszJ2B0a);
        }
        tEbMphw(bundle);
    }

    public final void tEbMphw(Bundle args) {
        if (MY3jR.INSTANCE.validateIsAlreadyClicked(this)) {
            return;
        }
        try {
            AAnYcst.eszJ2B0a.ivfTYNl(this, RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_CATEGORY_MUMBAI_METRO_QR, RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_ACTION_VIEW_TICKET_CLICKED, "", "", RFQ3AA8.GTM_KEY_MUMBAI_METRO_SCREEN_ALL_ACTIVE_TICKETS, "utility");
        } catch (Throwable unused) {
        }
        Yl.Lx1jI lx1jI = new Yl.Lx1jI();
        lx1jI.setCancelable(true);
        lx1jI.setArguments(args);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        lx1jI.show(supportFragmentManager, Yl.MY3jR.class.getName());
    }

    public final void tsE7SX(boolean hasNoOfflineTickets) {
        String str;
        String str2;
        String str3;
        Bundle bundle = new Bundle();
        bundle.putInt(SFMiYa.KEY_TYPE, Yl.SFMiYa.vskcqLTQ);
        bundle.putBoolean("hasNoOfflineTickets", hasNoOfflineTickets);
        List listELbhX59K = CJRMetroUtils.eszJ2B0a.eLbhX59K();
        if (listELbhX59K == null || !(!listELbhX59K.isEmpty())) {
            str = "active_tickets_exist = 0";
            str2 = "";
            str3 = str2;
        } else {
            str = "active_tickets_exist = 1";
            String str4 = "operator_name = " + CollectionsKt.joinToString$default(unpHX(), null, null, null, 0, null, null, 63, null);
            str2 = str4;
            str3 = "ticket_type = " + CollectionsKt.joinToString$default(jac3rpKK(), null, null, null, 0, null, null, 63, null);
        }
        new GU39Hcg(this).gA0EO(this.eventCategoryOfflineTickets, "metro_no_connectivity_load", this.screenNameOfflineTickets, str, "", str2, str3);
        getSupportFragmentManager().rtsRj().oyaOvpOs(VVpVRy.container_fragment, Fragment.instantiate(this, Yl.SFMiYa.class.getName(), bundle)).zPJpxWz();
    }

    public final List unpHX() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List listELbhX59K = CJRMetroUtils.eszJ2B0a.eLbhX59K();
        if (listELbhX59K != null) {
            Iterator it2 = listELbhX59K.iterator();
            while (it2.hasNext()) {
                String metro = ((CJRActiveMetroTicketModel) it2.next()).getMetro();
                if (metro != null) {
                    linkedHashSet.add(metro);
                }
            }
        }
        return CollectionsKt.toList(linkedHashSet);
    }

    public final void vzUOf(Bundle args) {
        try {
            try {
                AAnYcst.eszJ2B0a.ivfTYNl(this, RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_CATEGORY_MUMBAI_METRO_QR, "view_all_clicked", "", "", RFQ3AA8.GTM_KEY_MUMBAI_METRO_SCREEN_ACTIVE_TICKETS, "utility");
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
        }
        getSupportFragmentManager().rtsRj().oyaOvpOs(VVpVRy.container_fragment, Fragment.instantiate(this, Yl.MY3jR.class.getName(), args)).zPJpxWz();
    }

    @Override // net.one97.paytm.recharge.metro.activity.CJRBaseMetroActivity, net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getLayoutInflater().inflate(net.one97.paytm.recharge.SFMiYa.activity_ticket_options, (ViewGroup) nhkrxQ(), true);
        this.showSingleTicket = getIntent().getBooleanExtra(qYkcJkCHDCbfS.LqTdTfyQhgn, false);
        this.activeMetroTickets = getIntent().getSerializableExtra(SFMiYa.EXTRA_ACTIVE_METRO_TICKETS);
        String stringExtra = getIntent().getStringExtra("vertical_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mCategoryVerticalName = stringExtra;
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.f4bPf("");
        }
        if (getIntent().getBooleanExtra("metro_offline", false)) {
            tsE7SX(false);
        } else {
            rNBr2J6();
        }
    }
}
