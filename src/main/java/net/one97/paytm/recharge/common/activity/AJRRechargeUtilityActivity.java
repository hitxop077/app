package net.one97.paytm.recharge.common.activity;

import Ac.HicDZW;
import Ml.JQAVH;
import Qa.Bv3FS;
import Qa.JmXmcSi;
import Qa.NUIvmoc;
import Qa.O5Z56VT6;
import Qa.VI3TfJlk;
import Qa.VVpVRy;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.Cache;
import com.google.android.material.tabs.TabLayout;
import com.google.android.youtube.player.YouTubePlayer;
import com.google.gson.Gson;
import com.paytm.network.CJRVolley;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.GzipUtils;
import java.io.Reader;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.common.entity.CJRItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageDetailV2;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageLayoutV2;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.locale.storage.LocaleDBContract;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.CWlPQz9u;
import net.one97.paytm.recharge.common.utils.EY5bX;
import net.one97.paytm.recharge.common.utils.ItX6BnZf;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.common.widget.CustomViewPager;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.metro.utils.CJRMetroUtils;
import p497q7.BgOcqi;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AJRRechargeUtilityActivity extends CJRRechargeToolbarActivity implements Ml.AAnYcst {
    public Cl.MY3jR c7YX1WU9;
    public Fragment egwiL;
    public String hPPIn;
    public C6.AAnYcst iAc5tE;
    public TabLayout jac3rpKK;
    public View jjhZYMmG;
    public RelativeLayout kEFka3;
    public boolean lw3QOa;
    public CustomViewPager lxTJQA;
    public LottieAnimationView qLTwSRg;
    public View unpHX;
    public CJRItem xnFvJEz;
    public YouTubePlayer ytgMq;
    public boolean cOkM2 = false;
    public boolean sRtu3PUY = false;
    public List nhkrxQ = new ArrayList();
    public boolean gzG2nSGx = false;
    public int aunfN = -1;
    public String tEbMphw = "";
    public boolean vzUOf = false;
    public boolean tsE7SX = false;
    public long rNBr2J6 = 4000;
    public boolean gWHlGdCk = false;
    public final String mmRtg = "android:support:fragments";
    public Boolean xDFeab8G = Boolean.TRUE;
    public Boolean kTQyJgB = Boolean.FALSE;
    public String qfNLGfG = "parent";
    public final int iKLSkMU1 = 105;
    public TabLayout.RFQ3AA8 pl7gz = new N1vNRFSd();
    public GU39Hcg dUMDR3 = new GU39Hcg(this);

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements JQAVH {
        public AAnYcst() {
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            if (AJRRechargeUtilityActivity.this.kTQyJgB.booleanValue()) {
                AJRRechargeUtilityActivity.this.kTQyJgB = Boolean.FALSE;
            } else {
                if (AJRRechargeUtilityActivity.this.tsE7SX) {
                    return;
                }
                AJRRechargeUtilityActivity.this.tsE7SX = true;
                AJRRechargeUtilityActivity.this.nhkrxQ();
                AJRRechargeUtilityActivity.this.unpHX.setVisibility(8);
                AJRRechargeUtilityActivity.this.jjhZYMmG.setVisibility(0);
                AJRRechargeUtilityActivity aJRRechargeUtilityActivity = AJRRechargeUtilityActivity.this;
                aJRRechargeUtilityActivity.hOK23P5(Boolean.FALSE, aJRRechargeUtilityActivity.xnFvJEz);
                AJRRechargeUtilityActivity.this.uvpAZ(10);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            if (!AJRRechargeUtilityActivity.this.kTQyJgB.booleanValue()) {
                AJRRechargeUtilityActivity.this.sisiEl(str, iJRPaytmDataModel, obj);
            } else {
                AJRRechargeUtilityActivity.this.kTQyJgB = Boolean.FALSE;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg implements Runnable {
        public WeakReference njNibPNp;

        public GU39Hcg(AJRRechargeUtilityActivity aJRRechargeUtilityActivity) {
            this.njNibPNp = new WeakReference(aJRRechargeUtilityActivity);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.njNibPNp.get() == null || ((AJRRechargeUtilityActivity) this.njNibPNp.get()).tsE7SX) {
                return;
            }
            ((AJRRechargeUtilityActivity) this.njNibPNp.get()).tsE7SX = true;
            ((AJRRechargeUtilityActivity) this.njNibPNp.get()).pShAnnp();
            ((AJRRechargeUtilityActivity) this.njNibPNp.get()).uvpAZ(10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements Runnable {
        public LNd998w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AJRRechargeUtilityActivity.this.unpHX.setVisibility(0);
            AJRRechargeUtilityActivity.this.jjhZYMmG.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 extends ArrayList {
        public W7Cnq5() {
            add("Unable to get StackTrace");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends ArrayList {
        public XbU7b() {
            for (StackTraceElement stackTraceElement : new Exception().getStackTrace()) {
                add(stackTraceElement.toString());
            }
        }
    }

    public static IJRPaytmDataModel b1ifR025(String str, Context context, IJRPaytmDataModel iJRPaytmDataModel) {
        IJRPaytmDataModel iJRPaytmDataModel2 = null;
        try {
            Cache.Entry entry = CJRVolley.getRequestQueue(context).getCache().get(str);
            if (entry != null) {
                Gson gson = new Gson();
                String str2 = entry.responseHeaders.get("Content-Encoding");
                if (entry.data != null) {
                    if (str2 == null || !str2.equals("gzip")) {
                        return (IJRPaytmDataModel) gson.fromJson(new String(entry.data, "UTF-8"), (Class) iJRPaytmDataModel.getClass());
                    }
                    Reader readerConvertReader = GzipUtils.convertReader(entry.data);
                    IJRPaytmDataModel iJRPaytmDataModel3 = (IJRPaytmDataModel) gson.fromJson(readerConvertReader, (Class) iJRPaytmDataModel.getClass());
                    try {
                        readerConvertReader.close();
                        return iJRPaytmDataModel3;
                    } catch (Exception e10) {
                        e = e10;
                        iJRPaytmDataModel2 = iJRPaytmDataModel3;
                        e.getMessage();
                        return iJRPaytmDataModel2;
                    }
                }
            }
            return null;
        } catch (Exception e11) {
            e = e11;
        }
    }

    public static /* synthetic */ void jac3rpKK(AJRRechargeUtilityActivity aJRRechargeUtilityActivity) {
        AL02fFI.sgXstV(8, aJRRechargeUtilityActivity.kEFka3);
        AL02fFI.sVizei(aJRRechargeUtilityActivity.qLTwSRg);
    }

    public static /* synthetic */ void rNBr2J6(AJRRechargeUtilityActivity aJRRechargeUtilityActivity) {
        if (aJRRechargeUtilityActivity.gWHlGdCk) {
            aJRRechargeUtilityActivity.finish();
        }
    }

    public static /* synthetic */ void tsE7SX(AJRRechargeUtilityActivity aJRRechargeUtilityActivity, String str, VVpVRy vVpVRy) {
        aJRRechargeUtilityActivity.getClass();
        if (vVpVRy.isDisposed()) {
            return;
        }
        vVpVRy.onNext((CJRHomePageV2) b1ifR025(str, aJRRechargeUtilityActivity, new CJRHomePageV2()));
    }

    public static /* synthetic */ void unpHX(final AJRRechargeUtilityActivity aJRRechargeUtilityActivity, Boolean bool) {
        aJRRechargeUtilityActivity.getClass();
        if (bool.booleanValue() && aJRRechargeUtilityActivity.gWHlGdCk) {
            aJRRechargeUtilityActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.recharge.common.activity.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    AJRRechargeUtilityActivity.vzUOf(this.njNibPNp);
                }
            });
        }
    }

    public static /* synthetic */ void vzUOf(AJRRechargeUtilityActivity aJRRechargeUtilityActivity) {
        aJRRechargeUtilityActivity.gWHlGdCk = false;
        aJRRechargeUtilityActivity.uvpAZ(0);
        aJRRechargeUtilityActivity.xcLzV();
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, Ml.N1vNRFSd
    public Fragment ahxwvx7(int i10) {
        super.ahxwvx7(i10);
        Cl.MY3jR mY3jR = this.c7YX1WU9;
        if (mY3jR != null) {
            return mY3jR.ivfTYNl(i10);
        }
        return null;
    }

    public final void cVesuPTl(List list) {
        AL02fFI.m7KrVcu(this);
        if (this.sRtu3PUY) {
            sKXAQ1t();
            this.gzG2nSGx = false;
            this.unpHX.setVisibility(8);
            this.jjhZYMmG.setVisibility(0);
            setTitle("");
            hOK23P5(Boolean.FALSE, this.xnFvJEz);
            return;
        }
        if (list != null && list.size() > 0) {
            this.nhkrxQ.clear();
            for (int i10 = 0; i10 < list.size(); i10++) {
                CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) list.get(i10);
                if ("1".equalsIgnoreCase(cJRHomePageItem.getShareable())) {
                    String url = cJRHomePageItem.getURL();
                    if (URLUtil.isValidUrl(url)) {
                        String lastPathSegment = Uri.parse(url).getLastPathSegment();
                        if (!TextUtils.isEmpty(lastPathSegment)) {
                            cJRHomePageItem.setCategoryId(lastPathSegment);
                            if (url.contains("buyInsuranceEnabled")) {
                                url = (String) ItX6BnZf.eszJ2B0a.zDWsfFRp().get(lastPathSegment);
                            }
                            EY5bX.dUI84(lastPathSegment, url, cJRHomePageItem.getURLType());
                        }
                        if (!TextUtils.isEmpty(cJRHomePageItem.getSubtitle())) {
                            String[] strArrSplit = cJRHomePageItem.getSubtitle().split(",");
                            if (strArrSplit.length > 1) {
                                cJRHomePageItem.setName(cJRHomePageItem.getNewTitle());
                                for (int i11 = 1; i11 < strArrSplit.length; i11++) {
                                    for (int i12 = i10 + 1; i12 < list.size(); i12++) {
                                        String lastPathSegment2 = Uri.parse(((CJRHomePageItem) list.get(i12)).getURL()).getLastPathSegment();
                                        if (!TextUtils.isEmpty(lastPathSegment2)) {
                                            ((CJRHomePageItem) list.get(i12)).setCategoryId(lastPathSegment2);
                                        }
                                        if (strArrSplit[i11].equalsIgnoreCase(lastPathSegment2)) {
                                            if (this.xnFvJEz != null && !TextUtils.isEmpty(this.tEbMphw) && this.tEbMphw.equals(lastPathSegment2)) {
                                                String newTitle = cJRHomePageItem.getNewTitle();
                                                CJRHomePageItem cJRHomePageItemD2pAT = d2pAT((CJRHomePageItem) list.get(i12));
                                                cJRHomePageItemD2pAT.setName(newTitle);
                                                cJRHomePageItemD2pAT.setUrl(this.xnFvJEz.getURL());
                                                this.gzG2nSGx = true;
                                                this.aunfN = this.nhkrxQ.size();
                                                cJRHomePageItem = cJRHomePageItemD2pAT;
                                            }
                                            list.remove(i12);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        if (!ZQB7k.uTIfLNK0(cJRHomePageItem.getCategoryId(), this)) {
                            if ("156705".equalsIgnoreCase(cJRHomePageItem.getCategoryId())) {
                                CJRItem cJRItem = this.xnFvJEz;
                                if (cJRItem instanceof CJRHomePageItem) {
                                    cJRHomePageItem.setDeepLinking(((CJRHomePageItem) cJRItem).isDeepLinking());
                                }
                                vuQglJb(cJRHomePageItem);
                            } else if (!"156705".equalsIgnoreCase(cJRHomePageItem.getCategoryId())) {
                                CJRItem cJRItem2 = this.xnFvJEz;
                                if (cJRItem2 instanceof CJRHomePageItem) {
                                    cJRHomePageItem.setDeepLinking(((CJRHomePageItem) cJRItem2).isDeepLinking());
                                    cJRHomePageItem.setAppLink(((CJRHomePageItem) this.xnFvJEz).isAppLink());
                                }
                                vuQglJb(cJRHomePageItem);
                            }
                        }
                    }
                }
            }
        }
        Toolbar toolbar = this.bBHqyf;
        if (toolbar != null) {
            toolbar.setVisibility(0);
        }
        if (this.nhkrxQ.size() < 3) {
            this.gzG2nSGx = false;
        }
        if (this.gzG2nSGx) {
            setTitle(getResources().getString(Gyx10a.recharge_tabs_toolbar_title));
            pnM8H();
        } else {
            this.unpHX.setVisibility(8);
            this.jjhZYMmG.setVisibility(0);
            setTitle("");
            hOK23P5(Boolean.FALSE, this.xnFvJEz);
        }
    }

    public final CJRHomePageItem d2pAT(CJRHomePageItem cJRHomePageItem) {
        CJRHomePageItem cJRHomePageItem2 = new CJRHomePageItem();
        cJRHomePageItem2.setCategoryId(cJRHomePageItem.getCategoryId());
        cJRHomePageItem2.setVertical(cJRHomePageItem.getVertical());
        cJRHomePageItem2.setVerticalId(cJRHomePageItem.getVerticalId());
        cJRHomePageItem2.setRelatedCategories(cJRHomePageItem.getRelatedCategories());
        cJRHomePageItem2.setUrl(cJRHomePageItem.getURL());
        cJRHomePageItem2.setUrlType(cJRHomePageItem.getURLType());
        cJRHomePageItem2.setDeepLinking(cJRHomePageItem.isDeepLinking());
        cJRHomePageItem2.setDeeplink(cJRHomePageItem.getDeeplink());
        cJRHomePageItem2.setName(cJRHomePageItem.getName());
        cJRHomePageItem2.setTitle(cJRHomePageItem.getTitle());
        cJRHomePageItem2.setAccount(cJRHomePageItem.getAccount());
        cJRHomePageItem2.setAppLink(cJRHomePageItem.isAppLink());
        cJRHomePageItem2.setDeeplinkType(cJRHomePageItem.getDeeplinkType());
        cJRHomePageItem2.setSubtitle(cJRHomePageItem.getSubtitle());
        cJRHomePageItem2.setEventCategory(cJRHomePageItem.getEventCategory());
        cJRHomePageItem2.setmEventId(cJRHomePageItem.getmEventId());
        cJRHomePageItem2.setImageUrl(cJRHomePageItem.getImageUrl());
        cJRHomePageItem2.setL1(cJRHomePageItem.getL1());
        cJRHomePageItem2.setL2(cJRHomePageItem.getL2());
        cJRHomePageItem2.setParentId(cJRHomePageItem.getParentId());
        return cJRHomePageItem2;
    }

    public final void dJso1(String str, String str2, String str3) {
        if (URLUtil.isValidUrl(str3)) {
            HashMap map = new HashMap();
            map.put("sso_token", p497q7.VVpVRy.zDWsfFRp(this));
            Nl.RFQ3AA8 rfq3aa8 = new Nl.RFQ3AA8(str, str3, new AAnYcst(), new CJRHomePageV2(), (Map) null, map, (String) null, str2, p481pm.AAnYcst.eszJ2B0a.oyaOvpOs(p451om.MY3jR.GET_CATEGORY_MENU, p451om.N1vNRFSd.UNDEFINED));
            rfq3aa8.oZ7qYn(true);
            Nl.LNd998w.zDWsfFRp(this).eszJ2B0a(rfq3aa8);
            if (this.kTQyJgB.booleanValue()) {
                return;
            }
            this.tsE7SX = false;
            this.kEFka3.post(new Runnable() { // from class: net.one97.paytm.recharge.common.activity.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.jbJcSKo();
                }
            });
            TabLayout tabLayout = this.jac3rpKK;
            if (tabLayout != null) {
                tabLayout.postDelayed(this.dUMDR3, this.rNBr2J6);
            }
        }
    }

    public final void fl0uGCpi(CJRHomePageV2 cJRHomePageV2) {
        CJRRechargeUtilities.INSTANCE.setRechargeHomePageTabs(cJRHomePageV2);
        cVesuPTl(kZTVc(cJRHomePageV2));
    }

    public final void gYrer6(CJRItem cJRItem) {
        try {
            p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
            p451om.MY3jR mY3jR = p451om.MY3jR.UNDEFINED;
            p451om.N1vNRFSd n1vNRFSd = p451om.N1vNRFSd.INVALID_ARG;
            p451om.AAnYcst aAnYcstOyaOvpOs = aAnYcst.oyaOvpOs(mY3jR, n1vNRFSd);
            aAnYcstOyaOvpOs.jAM6dcNA("rechargeItemCategoryId && item.getCategoryId() is NULL");
            if (aAnYcstOyaOvpOs.rjljd6i() == null) {
                aAnYcstOyaOvpOs.n84TFkA9(new p451om.LNd998w());
            }
            aAnYcstOyaOvpOs.rjljd6i().q1ORKN(n1vNRFSd.name());
            Gson gson = new Gson();
            String json = gson.toJson(cJRItem);
            String json2 = (getIntent() == null || getIntent().getExtras() == null) ? SFMiYa.ORDER_SUMMARY_STATUS_NULL : gson.toJson(getIntent().getExtras());
            aAnYcstOyaOvpOs.rjljd6i().yxejkub("\"CJRItem = " + json + "; Intent Bundle: " + json2 + "\"");
            aAnYcstOyaOvpOs.rjljd6i().rtsRj(jLPNJQ());
            ZQB7k.eszJ2B0a.eTQUrp(aAnYcstOyaOvpOs);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // Ml.AAnYcst
    public Fragment hOK23P5(Boolean bool, CJRItem cJRItem) {
        if (cJRItem == null) {
            finish();
            return null;
        }
        String str = this.tEbMphw;
        if (str == null || str.isEmpty()) {
            if (cJRItem.getCategoryId() == null || cJRItem.getCategoryId().isEmpty()) {
                finish();
                gYrer6(cJRItem);
                p481pm.AAnYcst.eszJ2B0a.dUI84("AJRRechargeUtilityActivity - rechargeItemCategoryId && item.getCategoryId() is EMPTY");
                return null;
            }
            this.tEbMphw = cJRItem.getCategoryId();
            p481pm.AAnYcst.eszJ2B0a.dUI84("AJRRechargeUtilityActivity - rechargeItemCategoryId extracted from item: " + this.tEbMphw);
        }
        if (CJRMetroUtils.eszJ2B0a.sMxPLer(this.tEbMphw)) {
            if (jMJwZ()) {
                finish();
            }
            return null;
        }
        try {
            gYrer6(cJRItem);
            HicDZW.eLbhX59K("Recharge Item Data: " + new Gson().toJson(cJRItem));
            HicDZW.zDWsfFRp(new IllegalAccessError(lkIInf.UZnmubJqBieM));
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
        }
        return null;
    }

    public final List jLPNJQ() {
        try {
            return new XbU7b();
        } catch (Exception e10) {
            e10.printStackTrace();
            return new W7Cnq5();
        }
    }

    public final boolean jMJwZ() {
        CJRMetroUtils.eszJ2B0a.jdF33N(this, this.tEbMphw);
        return true;
    }

    public void jbJcSKo() {
        AL02fFI.fIz14cTt(this.qLTwSRg);
        AL02fFI.sgXstV(0, this.kEFka3);
    }

    public List kZTVc(IJRPaytmDataModel iJRPaytmDataModel) {
        CJRHomePageV2 cJRHomePageV2 = (CJRHomePageV2) iJRPaytmDataModel;
        ArrayList<CJRHomePageLayoutV2> homePageLayoutList = null;
        ArrayList<CJRHomePageDetailV2> arrayList = (cJRHomePageV2 == null || cJRHomePageV2.getmPage() == null || cJRHomePageV2.getmPage().size() <= 0) ? null : cJRHomePageV2.getmPage();
        CJRHomePageDetailV2 cJRHomePageDetailV2 = arrayList != null ? arrayList.get(0) : null;
        if (cJRHomePageDetailV2 != null && cJRHomePageDetailV2.getHomePageLayoutList() != null && cJRHomePageDetailV2.getHomePageLayoutList().size() > 0) {
            homePageLayoutList = cJRHomePageDetailV2.getHomePageLayoutList();
        }
        return new ArrayList(homePageLayoutList.get(0).getHomePageItemList());
    }

    public void lCjgB6Qn(String str) {
        if (TextUtils.isEmpty(str)) {
            fdmP9GD(false);
            this.ca3iT.zDWsfFRp(8);
        } else {
            if (vo5p9AUA()) {
                return;
            }
            fdmP9GD(true);
            this.ca3iT.eLbhX59K(str);
        }
    }

    public final void nQhc4EwB(Intent intent) {
        if (intent != null) {
            Bundle extras = intent.getExtras();
            this.gzG2nSGx = false;
            this.tsE7SX = false;
            if (extras != null) {
                this.sRtu3PUY = extras.getBoolean(SFMiYa.INTENT_EXTRA_ADD_NEW_BILL_MODE, false);
                if (extras.containsKey("extra_home_data")) {
                    Serializable serializable = extras.getSerializable("extra_home_data");
                    if (serializable instanceof CJRHomePageItem) {
                        this.hPPIn = ((CJRHomePageItem) serializable).getOrigin();
                    }
                    if (serializable instanceof CJRItem) {
                        CJRItem cJRItem = (CJRItem) serializable;
                        this.xnFvJEz = cJRItem;
                        if (!TextUtils.isEmpty(cJRItem.getCategoryId()) || this.xnFvJEz.getURL() == null) {
                            this.tEbMphw = this.xnFvJEz.getCategoryId();
                        } else {
                            this.tEbMphw = Uri.parse(this.xnFvJEz.getURL()).getLastPathSegment();
                        }
                    }
                }
            }
        }
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeToolbarActivity
    public void nhkrxQ() {
        super.nhkrxQ();
        if (this.sRtu3PUY) {
            setTitle("");
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (i11 == 283) {
            finish();
            return;
        }
        if (i11 == 105) {
            CJRMetroUtils.eszJ2B0a.jdF33N(this, this.tEbMphw);
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        YouTubePlayer youTubePlayer;
        if (this.lw3QOa && (youTubePlayer = this.ytgMq) != null) {
            try {
                youTubePlayer.setFullscreen(false);
            } catch (IllegalStateException unused) {
            }
        } else if ("rechOrdSum".equalsIgnoreCase(this.hPPIn) || "rechAdClp".equals(this.hPPIn)) {
            AL02fFI.fk0tr(null, true, this);
        } else {
            super.onBackPressed();
        }
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Lx1jI.uYRSwDm(this);
        setRequestedOrientation(1);
        getSupportFragmentManager().pRC4y(new Bl.MY3jR(this));
        if (bundle != null && bundle.containsKey("android:support:fragments")) {
            bundle.remove("android:support:fragments");
        }
        super.onCreate(bundle);
        setContentView(net.one97.paytm.recharge.SFMiYa.recharge_vertical_base_lyt);
        this.iAc5tE = CWlPQz9u.eLbhX59K(getApplicationContext());
        this.kEFka3 = (RelativeLayout) findViewById(net.one97.paytm.recharge.VVpVRy.progress_view);
        this.qLTwSRg = (LottieAnimationView) findViewById(net.one97.paytm.recharge.VVpVRy.loading_threedots);
        this.unpHX = findViewById(net.one97.paytm.recharge.VVpVRy.all_categories_container);
        this.jjhZYMmG = findViewById(net.one97.paytm.recharge.VVpVRy.vertical_container);
        v5dmPkk();
        nQhc4EwB(getIntent());
        ItX6BnZf.eszJ2B0a.eLbhX59K().clear();
        v8p4FNN();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            YouTubePlayer youTubePlayer = this.ytgMq;
            if (youTubePlayer != null) {
                youTubePlayer.release();
            }
        } catch (Exception unused) {
        }
        hideKeyboard();
        sKXAQ1t();
        TabLayout tabLayout = this.jac3rpKK;
        if (tabLayout != null) {
            tabLayout.setupWithViewPager(null);
            this.jac3rpKK = null;
        }
        CustomViewPager customViewPager = this.lxTJQA;
        if (customViewPager != null) {
            customViewPager.removeAllViews();
            this.lxTJQA.clearOnPageChangeListeners();
            this.lxTJQA = null;
        }
        p481pm.AAnYcst.eszJ2B0a.n84TFkA9().eszJ2B0a();
        ItX6BnZf.eszJ2B0a.eLbhX59K().clear();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        nQhc4EwB(intent);
        CJRItem cJRItem = this.xnFvJEz;
        if ((cJRItem != null && ((CJRHomePageItem) cJRItem).isDeepLinking()) || this.sRtu3PUY) {
            v8p4FNN();
            return;
        }
        if ("rechOrdSum".equals(this.hPPIn) || "rechAdClp".equals(this.hPPIn)) {
            finish();
            startActivity(intent);
            return;
        }
        CJRItem cJRItem2 = this.xnFvJEz;
        if (cJRItem2 == null || !SFMiYa.METRO_CATEGORY_ID.equalsIgnoreCase(cJRItem2.getCategoryId())) {
            return;
        }
        v8p4FNN();
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        CJRRechargeUtilities.INSTANCE.debugLog("main recharge activity on restoreInstanceState savedInstanceState present start");
        try {
            super.onRestoreInstanceState(bundle);
        } catch (Exception e10) {
            CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
        }
    }

    public final void pShAnnp() {
        nhkrxQ();
        this.unpHX.setVisibility(8);
        this.jjhZYMmG.setVisibility(0);
        hOK23P5(Boolean.FALSE, this.xnFvJEz);
    }

    public final void pnM8H() {
        CustomViewPager customViewPager;
        TabLayout tabLayout = this.jac3rpKK;
        if (tabLayout != null && tabLayout.getTabCount() > 0 && (customViewPager = this.lxTJQA) != null && customViewPager.getAdapter() != null) {
            sKXAQ1t();
        }
        this.jac3rpKK = (TabLayout) findViewById(net.one97.paytm.recharge.VVpVRy.recharges_home_tab);
        findViewById(net.one97.paytm.recharge.VVpVRy.vertical_container).setVisibility(8);
        this.c7YX1WU9 = new Cl.MY3jR(this, getSupportFragmentManager(), this.nhkrxQ, this, this.jac3rpKK);
        for (int i10 = 0; i10 < this.nhkrxQ.size(); i10++) {
            TabLayout tabLayout2 = this.jac3rpKK;
            tabLayout2.rjljd6i(tabLayout2.fk0tr().jAM6dcNA(this.c7YX1WU9.getPageTitle(i10)));
        }
        CustomViewPager customViewPager2 = (CustomViewPager) findViewById(net.one97.paytm.recharge.VVpVRy.all_categories_view_pager);
        this.lxTJQA = customViewPager2;
        customViewPager2.setSaveFromParentEnabled(false);
        this.jac3rpKK.setupWithViewPager(this.lxTJQA);
        this.lxTJQA.setAdapter(this.c7YX1WU9);
        this.lxTJQA.setSaveFromParentEnabled(false);
        this.lxTJQA.setOnPageChangeListener(new RFQ3AA8());
        if (this.aunfN != -1) {
            TextView textView = (TextView) ((LinearLayout) ((ViewGroup) this.jac3rpKK.getChildAt(0)).getChildAt(this.aunfN)).getChildAt(1);
            textView.setTypeface(textView.getTypeface(), 1);
            this.lxTJQA.setCurrentItem(this.aunfN, true);
            this.unpHX.post(new LNd998w());
        }
        this.jac3rpKK.dUI84(this.pl7gz);
        this.lxTJQA.setVisibility(0);
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, Ml.JQAVH
    public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
        super.pz7TsV(str, i10, iJRPaytmDataModel, networkCustomError, obj);
        nhkrxQ();
        uvpAZ(10);
    }

    public final void qOG2riO(final String str) {
        Bv3FS.eLbhX59K(new Qa.SFMiYa() { // from class: net.one97.paytm.recharge.common.activity.LNd998w
            @Override // Qa.SFMiYa
            public final void eszJ2B0a(VVpVRy vVpVRy) {
                AJRRechargeUtilityActivity.tsE7SX(this.eszJ2B0a, str, vVpVRy);
            }
        }).q1ORKN(Pa.AAnYcst.zDWsfFRp()).oyaOvpOs(p014ab.MY3jR.zDWsfFRp()).eszJ2B0a(new MY3jR());
    }

    public final void sKXAQ1t() {
        CustomViewPager customViewPager = this.lxTJQA;
        if (customViewPager != null) {
            customViewPager.setAdapter(null);
        }
        TabLayout tabLayout = this.jac3rpKK;
        if (tabLayout != null) {
            tabLayout.ceTXybVl();
            this.jac3rpKK.d3penA(this.pl7gz);
        }
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeToolbarActivity, net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, android.app.Activity
    public void setTitle(CharSequence charSequence) {
        if (this.gzG2nSGx) {
            super.setTitle(getResources().getString(Gyx10a.recharge_tabs_toolbar_title));
        } else {
            super.setTitle(charSequence);
        }
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, Ml.JQAVH
    public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
        nhkrxQ();
        uvpAZ(0);
        if ((iJRPaytmDataModel instanceof CJRHomePageV2) && !this.tsE7SX) {
            this.tsE7SX = true;
            fl0uGCpi((CJRHomePageV2) iJRPaytmDataModel);
        }
        super.sisiEl(str, iJRPaytmDataModel, obj);
    }

    public void uvpAZ(int i10) {
        RelativeLayout relativeLayout = this.kEFka3;
        if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.recharge.common.activity.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                AJRRechargeUtilityActivity.jac3rpKK(this.njNibPNp);
            }
        }, i10);
    }

    public final void v5dmPkk() {
        String categoryId;
        if (getIntent() == null || getIntent().getExtras() == null) {
            return;
        }
        CJRItem cJRItem = (CJRItem) getIntent().getExtras().getSerializable("extra_home_data");
        this.xnFvJEz = cJRItem;
        if (cJRItem != null) {
            categoryId = cJRItem.getCategoryId();
            if (TextUtils.isEmpty(categoryId)) {
                String uRLType = this.xnFvJEz.getURLType();
                if (!TextUtils.isEmpty(uRLType)) {
                    uRLType.getClass();
                    switch (uRLType) {
                        case "mobile_prepaid":
                        case "mobile-prepaid":
                            categoryId = "17";
                            break;
                        case "mobile_postpaid":
                        case "mobile-postpaid":
                            categoryId = "21";
                            break;
                    }
                }
            }
        } else {
            categoryId = "";
        }
        CJRItem cJRItem2 = this.xnFvJEz;
        if (cJRItem2 instanceof CJRHomePageItem) {
            ((CJRHomePageItem) cJRItem2).setCategoryId(categoryId);
            if (getIntent() == null || getIntent().getExtras() == null) {
                return;
            }
            getIntent().putExtra("extra_home_data", this.xnFvJEz);
        }
    }

    public final void v8p4FNN() {
        if (GTMLoader.eszJ2B0a.rD35B()) {
            xcLzV();
            return;
        }
        jbJcSKo();
        this.gWHlGdCk = true;
        CJRRechargeUtilities.INSTANCE.getGtmContainerInitializationObservable().mTWLV(new Ta.LNd998w() { // from class: net.one97.paytm.recharge.common.activity.MY3jR
            @Override // Ta.LNd998w
            public final void accept(Object obj) {
                AJRRechargeUtilityActivity.unpHX(this.njNibPNp, (Boolean) obj);
            }
        });
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.recharge.common.activity.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                AJRRechargeUtilityActivity.rNBr2J6(this.njNibPNp);
            }
        }, 10000L);
    }

    public final void vuQglJb(CJRHomePageItem cJRHomePageItem) {
        CJRHomePageItem cJRHomePageItemD2pAT = d2pAT(cJRHomePageItem);
        this.nhkrxQ.add(cJRHomePageItemD2pAT);
        if (this.xnFvJEz == null || TextUtils.isEmpty(this.tEbMphw) || !this.tEbMphw.equals(cJRHomePageItemD2pAT.getCategoryId())) {
            return;
        }
        this.gzG2nSGx = true;
        this.aunfN = this.nhkrxQ.size() - 1;
        cJRHomePageItemD2pAT.setUrl(this.xnFvJEz.getURL());
    }

    public final void wF4dOnYr() {
        String strX1WJE9FH = x1WJE9FH();
        if (!TextUtils.isEmpty(strX1WJE9FH) && Lx1jI.eGN7m5(this)) {
            dJso1("fetch_category_menu", strX1WJE9FH, p497q7.Bv3FS.osx7Pl0E(strX1WJE9FH, this));
        } else {
            if (this.kTQyJgB.booleanValue()) {
                return;
            }
            pShAnnp();
        }
    }

    public final String x1WJE9FH() {
        int iOsx7Pl0E = BgOcqi.osx7Pl0E(this, BgOcqi.aXYSYCVY());
        String strE13FQ6 = GTMLoader.eszJ2B0a.e13FQ6();
        if (TextUtils.isEmpty(strE13FQ6) || !URLUtil.isValidUrl(strE13FQ6)) {
            return null;
        }
        try {
            Uri uri = Uri.parse(strE13FQ6);
            if (uri != null) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                builderBuildUpon.appendQueryParameter(LocaleDBContract.TABLE_LOCALE_DB_REFRESH.LANG_ID, String.valueOf(iOsx7Pl0E));
                return builderBuildUpon.build().toString();
            }
        } catch (Exception unused) {
        }
        return strE13FQ6;
    }

    public final void xcLzV() {
        CJRItem cJRItem = this.xnFvJEz;
        if (cJRItem == null) {
            finish();
            return;
        }
        if (ZQB7k.uTIfLNK0(cJRItem.getCategoryId(), this) || this.vzUOf || !GTMLoader.eszJ2B0a.bJd1xA()) {
            nhkrxQ();
            this.unpHX.setVisibility(8);
            this.jjhZYMmG.setVisibility(0);
            hOK23P5(Boolean.FALSE, this.xnFvJEz);
            return;
        }
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        if (cJRRechargeUtilities.getRechargeHomePageTabs() != null && !AL02fFI.jdF33N(this)) {
            sisiEl("fetch_category_menu", cJRRechargeUtilities.getRechargeHomePageTabs(), p481pm.AAnYcst.eszJ2B0a.oyaOvpOs(p451om.MY3jR.GET_CATEGORY_MENU, p451om.N1vNRFSd.UNDEFINED));
            return;
        }
        nhkrxQ();
        String strX1WJE9FH = x1WJE9FH();
        if (!TextUtils.isEmpty(strX1WJE9FH)) {
            qOG2riO(strX1WJE9FH);
            return;
        }
        this.unpHX.setVisibility(8);
        this.jjhZYMmG.setVisibility(0);
        hOK23P5(Boolean.FALSE, this.xnFvJEz);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements VI3TfJlk {
        public MY3jR() {
        }

        public static /* synthetic */ void eszJ2B0a(MY3jR mY3jR, O5Z56VT6 o5z56vt6) {
            mY3jR.getClass();
            if (o5z56vt6.isDisposed()) {
                return;
            }
            AJRRechargeUtilityActivity.this.wF4dOnYr();
        }

        @Override // Qa.VI3TfJlk
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void onNext(CJRHomePageV2 cJRHomePageV2) {
            if (cJRHomePageV2 == null) {
                AJRRechargeUtilityActivity.this.wF4dOnYr();
                return;
            }
            AJRRechargeUtilityActivity.this.fl0uGCpi(cJRHomePageV2);
            AJRRechargeUtilityActivity.this.kTQyJgB = Boolean.TRUE;
            NUIvmoc.aXYSYCVY(new JmXmcSi() { // from class: net.one97.paytm.recharge.common.activity.W7Cnq5
                @Override // Qa.JmXmcSi
                public final void eszJ2B0a(O5Z56VT6 o5z56vt6) {
                    AJRRechargeUtilityActivity.MY3jR.eszJ2B0a(this.eszJ2B0a, o5z56vt6);
                }
            }).oZ7qYn(p014ab.MY3jR.zDWsfFRp()).ivfTYNl();
        }

        @Override // Qa.VI3TfJlk
        public void onError(Throwable th2) {
            AJRRechargeUtilityActivity.this.wF4dOnYr();
        }

        @Override // Qa.VI3TfJlk
        public void onComplete() {
        }

        @Override // Qa.VI3TfJlk
        public void onSubscribe(Ra.RFQ3AA8 rfq3aa8) {
        }
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity
    public void gmzPK() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements TabLayout.RFQ3AA8 {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AJRRechargeUtilityActivity.this.hideKeyboard();
            }
        }

        public N1vNRFSd() {
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabSelected(TabLayout.W7Cnq5 w7Cnq5) {
            new Handler().postDelayed(new MY3jR(), 200L);
            AJRRechargeUtilityActivity.this.aunfN = w7Cnq5.dUI84();
            AJRRechargeUtilityActivity.this.lxTJQA.setCurrentItem(w7Cnq5.dUI84(), false);
            TextView textView = (TextView) ((LinearLayout) ((ViewGroup) AJRRechargeUtilityActivity.this.jac3rpKK.getChildAt(0)).getChildAt(w7Cnq5.dUI84())).getChildAt(1);
            textView.setTypeface(textView.getTypeface(), 1);
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabUnselected(TabLayout.W7Cnq5 w7Cnq5) {
            ((TextView) ((LinearLayout) ((ViewGroup) AJRRechargeUtilityActivity.this.jac3rpKK.getChildAt(0)).getChildAt(w7Cnq5.dUI84())).getChildAt(1)).setTypeface(null, 0);
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabReselected(TabLayout.W7Cnq5 w7Cnq5) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements ViewPager.HicDZW {
        public RFQ3AA8() {
        }

        public static /* synthetic */ Unit eszJ2B0a(RFQ3AA8 rfq3aa8, int i10) {
            rfq3aa8.getClass();
            Ql.AAnYcst aAnYcst = Ql.AAnYcst.eszJ2B0a;
            AJRRechargeUtilityActivity aJRRechargeUtilityActivity = AJRRechargeUtilityActivity.this;
            aAnYcst.ivfTYNl(aJRRechargeUtilityActivity, Ac.RFQ3AA8.POSTPAID_PREPAID_VERTICLE_NAME, "category_selected", aJRRechargeUtilityActivity.jac3rpKK.wtGiK9b(i10).rjljd6i().toString(), "", "", Ac.RFQ3AA8.POSTPAID_PREPAID_VERTICLE_NAME);
            return null;
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrollStateChanged(int i10) {
            if (i10 == 0) {
                AJRRechargeUtilityActivity.this.hideKeyboard();
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageSelected(final int i10) {
            p451om.AAnYcst aAnYcstN84TFkA9 = p481pm.AAnYcst.eszJ2B0a.n84TFkA9();
            aAnYcstN84TFkA9.eszJ2B0a();
            aAnYcstN84TFkA9.mK94T(p451om.XbU7b.UTILITIES);
            aAnYcstN84TFkA9.mTWLV(((CJRHomePageItem) AJRRechargeUtilityActivity.this.nhkrxQ.get(i10)).getCategoryId());
            aAnYcstN84TFkA9.sMxPLer(AJRRechargeUtilityActivity.this.jac3rpKK.wtGiK9b(i10).rjljd6i().toString());
            try {
                if (AJRRechargeUtilityActivity.this.xDFeab8G.booleanValue()) {
                    AJRRechargeUtilityActivity.this.xDFeab8G = Boolean.FALSE;
                } else {
                    p481pm.MY3jR.eszJ2B0a(new Function0() { // from class: net.one97.paytm.recharge.common.activity.GU39Hcg
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AJRRechargeUtilityActivity.RFQ3AA8.eszJ2B0a(this.njNibPNp, i10);
                        }
                    });
                }
                AJRRechargeUtilityActivity aJRRechargeUtilityActivity = AJRRechargeUtilityActivity.this;
                aJRRechargeUtilityActivity.egwiL = aJRRechargeUtilityActivity.c7YX1WU9.ivfTYNl(i10);
                if (AJRRechargeUtilityActivity.this.egwiL != null && AJRRechargeUtilityActivity.this.egwiL.isAdded() && AJRRechargeUtilityActivity.this.egwiL.getView() != null) {
                    AJRRechargeUtilityActivity.this.egwiL.getView().setVisibility(8);
                    AJRRechargeUtilityActivity.this.egwiL.getView().setVisibility(0);
                }
            } catch (Exception unused) {
            }
            AJRRechargeUtilityActivity.this.lCjgB6Qn(null);
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrolled(int i10, float f10, int i11) {
        }
    }
}
