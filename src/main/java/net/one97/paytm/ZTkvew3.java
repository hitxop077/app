package net.one97.paytm;

import android.view.View;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.ArrayList;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.CJRCatalogSavedState;
import net.one97.paytm.common.entity.shopping.CJRCatalog;
import net.one97.paytm.common.entity.shopping.CJRCatalogItem;
import net.one97.paytm.flyout.fragment.LeftFlyoutFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ZTkvew3 implements Animation.AnimationListener {
    public DrawerLayout dNE3s;
    public View fdmP9GD;
    public CJRActionBarBaseActivity gmzPK;
    public ArrayList i2VlO;
    public CJRCatalogItem njNibPNp;
    public int pz7TsV;
    public final int vo5p9AUA = R.id.flyout_frame;
    public int vskcqLTQ;
    public ArrayList xINpNt2d;
    public CJRCatalog zYD7SXW6;
    public LeftFlyoutFragment zigsCJW;

    public ZTkvew3(CJRActionBarBaseActivity cJRActionBarBaseActivity, CJRCatalog cJRCatalog, DrawerLayout drawerLayout) {
        this.gmzPK = cJRActionBarBaseActivity;
        this.zYD7SXW6 = cJRCatalog;
        this.dNE3s = drawerLayout;
        oZ7qYn();
        zDWsfFRp();
    }

    public final void aXYSYCVY() {
        CJRCatalogSavedState selectedCatalog = ((CJRJarvisApplication) this.gmzPK.getApplication()).getSelectedCatalog();
        this.xINpNt2d = this.zYD7SXW6.getCatalogList();
        if (selectedCatalog != null && selectedCatalog.getSelectedItem() != null && selectedCatalog.getSelectedItem().getParentName() != null) {
            this.i2VlO = new ArrayList(selectedCatalog.getSelectedItem().getParentName());
            this.njNibPNp = selectedCatalog.getSelectedItem();
        }
        try {
            eLbhX59K();
        } catch (Exception unused) {
        }
    }

    public void dUI84() {
        LeftFlyoutFragment leftFlyoutFragment = this.zigsCJW;
        if (leftFlyoutFragment != null) {
            if (p497q7.SFMiYa.needToRefreshLeftNavigation || leftFlyoutFragment.nixfT0() != p497q7.LNd998w.iQPti(this.gmzPK)) {
                p497q7.SFMiYa.needToRefreshLeftNavigation = false;
                this.zigsCJW = new LeftFlyoutFragment();
                androidx.fragment.app.UvR31Td uvR31TdRtsRj = this.gmzPK.getSupportFragmentManager().rtsRj();
                uvR31TdRtsRj.n84TFkA9(R.id.flyout_frame, this.zigsCJW, p497q7.SFMiYa.TAG_FRAGMENT_FLYOUT);
                uvR31TdRtsRj.qLLw0g();
                this.gmzPK.getSupportFragmentManager().qCP0O();
            }
        }
    }

    public void eLbhX59K() {
        if (this.zigsCJW == null) {
            this.zigsCJW = new LeftFlyoutFragment();
            androidx.fragment.app.UvR31Td uvR31TdRtsRj = this.gmzPK.getSupportFragmentManager().rtsRj();
            uvR31TdRtsRj.eLbhX59K(R.id.flyout_frame, this.zigsCJW, p497q7.SFMiYa.TAG_FRAGMENT_FLYOUT);
            uvR31TdRtsRj.qLLw0g();
            this.gmzPK.getSupportFragmentManager().qCP0O();
        }
    }

    public String eszJ2B0a() {
        String string = new StringBuilder().toString();
        CJRCatalogItem cJRCatalogItem = this.njNibPNp;
        if (cJRCatalogItem != null) {
            cJRCatalogItem.getCategoryId();
        }
        return string;
    }

    public final void oZ7qYn() {
        ArrayList<CJRCatalogItem> catalogList;
        ArrayList<CJRCatalogItem> subItems;
        ArrayList<CJRCatalogItem> subItems2;
        new CJRCatalogItem().setName(p497q7.SFMiYa.PAYTM_HOME);
        CJRCatalog cJRCatalog = this.zYD7SXW6;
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

    public void osx7Pl0E() {
        if (this.zigsCJW != null) {
            net.one97.paytm.utils.PGzD6265.eLbhX59K(this.gmzPK);
        }
    }

    public final void zDWsfFRp() {
        int iF4bPf = p497q7.LNd998w.f4bPf(this.gmzPK);
        this.vskcqLTQ = iF4bPf;
        this.pz7TsV = iF4bPf / 2;
        View viewInflate = View.inflate(this.gmzPK, R.layout.catalog_cell_layout, null);
        this.fdmP9GD = viewInflate;
        ((RelativeLayout) viewInflate.findViewById(R.id.rly_selectbank_container)).getLayoutParams().height = (int) (((double) this.vskcqLTQ) * 2.8d);
        if (this.zYD7SXW6 != null) {
            aXYSYCVY();
        }
    }

    public void ivfTYNl() {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
