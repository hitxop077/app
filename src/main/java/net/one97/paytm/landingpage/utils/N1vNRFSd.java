package net.one97.paytm.landingpage.utils;

import java.util.ArrayList;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.CJRCatalogSavedState;
import net.one97.paytm.common.entity.shopping.CJRCatalog;
import net.one97.paytm.common.entity.shopping.CJRCatalogItem;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.landingpage.activity.HomeBaseActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class N1vNRFSd {
    public static CJRCatalogItem zDWsfFRp;
    public CJRCatalog aXYSYCVY;
    public int eLbhX59K = 500;
    public HomeBaseActivity eszJ2B0a;

    public N1vNRFSd(HomeBaseActivity homeBaseActivity, CJRCatalog cJRCatalog) {
        this.eszJ2B0a = homeBaseActivity;
        this.aXYSYCVY = cJRCatalog;
        osx7Pl0E();
        eLbhX59K();
    }

    public final void aXYSYCVY() {
        CJRCatalogSavedState selectedCatalog = CJRJarvisApplication.getAppContext().getSelectedCatalog();
        if (selectedCatalog == null || selectedCatalog.getSelectedItem() == null || selectedCatalog.getSelectedItem().getParentName() == null) {
            return;
        }
        zDWsfFRp = selectedCatalog.getSelectedItem();
    }

    public final void dUI84() {
        CJRCatalogSavedState cJRCatalogSavedState = new CJRCatalogSavedState();
        cJRCatalogSavedState.setSelectedItem(zDWsfFRp);
        CJRJarvisApplication.getAppContext().setSelectedCatalog(cJRCatalogSavedState);
    }

    public final void eLbhX59K() {
        if (this.aXYSYCVY != null) {
            aXYSYCVY();
        }
    }

    public void eszJ2B0a() {
        this.eszJ2B0a.getSupportFragmentManager().kuaYnerb(null, 1);
    }

    public void ivfTYNl() {
        this.eLbhX59K = 500;
    }

    public void oZ7qYn(CJRCatalog cJRCatalog) {
        this.aXYSYCVY = cJRCatalog;
        osx7Pl0E();
    }

    public final void osx7Pl0E() {
        ArrayList<CJRCatalogItem> catalogList;
        ArrayList<CJRCatalogItem> subItems;
        ArrayList<CJRCatalogItem> subItems2;
        new CJRCatalogItem().setName(p497q7.SFMiYa.PAYTM_HOME);
        CJRCatalog cJRCatalog = this.aXYSYCVY;
        if (cJRCatalog == null || (catalogList = cJRCatalog.getCatalogList()) == null) {
            return;
        }
        CJRCatalogItem cJRCatalogItem = null;
        CJRCatalogItem cJRCatalogItem2 = null;
        CJRCatalogItem cJRCatalogItem3 = null;
        CJRCatalogItem cJRCatalogItem4 = null;
        for (CJRCatalogItem cJRCatalogItem5 : catalogList) {
            ArrayList<CJRCatalogItem> subItems3 = cJRCatalogItem5.getSubItems();
            if (subItems3 != null) {
                for (CJRCatalogItem cJRCatalogItem6 : subItems3) {
                    if (cJRCatalogItem6.getURLType() != null && cJRCatalogItem6.getURLType().equalsIgnoreCase("mobile-postpaid")) {
                        cJRCatalogItem = cJRCatalogItem5;
                        cJRCatalogItem2 = cJRCatalogItem6;
                    }
                    if (cJRCatalogItem6.getURLType() != null && cJRCatalogItem6.getURLType().equalsIgnoreCase(p497q7.SFMiYa.URL_TYPE_DATACARD_POSTPAID_2)) {
                        cJRCatalogItem3 = cJRCatalogItem5;
                        cJRCatalogItem4 = cJRCatalogItem6;
                    }
                }
            }
        }
        if (cJRCatalogItem != null && cJRCatalogItem2 != null && (subItems2 = cJRCatalogItem.getSubItems()) != null) {
            subItems2.remove(cJRCatalogItem2);
        }
        if (cJRCatalogItem3 == null || cJRCatalogItem4 == null || (subItems = cJRCatalogItem3.getSubItems()) == null) {
            return;
        }
        subItems.remove(cJRCatalogItem4);
    }

    public void zDWsfFRp() {
        if (this.eLbhX59K == 501) {
            HomeBaseActivity homeBaseActivity = this.eszJ2B0a;
            if (!(homeBaseActivity instanceof AJRMainActivity)) {
                homeBaseActivity.finish();
            }
            eszJ2B0a();
            dUI84();
            this.eszJ2B0a.xINpNt2d(zDWsfFRp.getURLType(), zDWsfFRp, null, 0, null, true, p497q7.SFMiYa.LAYOUT_HOME_PAGE_CATALOG);
        }
    }
}
