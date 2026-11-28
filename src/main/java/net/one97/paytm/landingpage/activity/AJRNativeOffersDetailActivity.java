package net.one97.paytm.landingpage.activity;

import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.Arrays;
import java.util.List;
import net.one97.paytm.AJREmbedWebView;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.flightticket.CJRTnCModel;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRLandingPageMetaData;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.Q5YIo;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class AJRNativeOffersDetailActivity extends PaytmActivity implements View.OnClickListener, PaytmCommonApiListener, AppBarLayout.N1vNRFSd {
    public TextView bBHqyf;
    public final int cOkM2 = 5;
    public LinearLayout ca3iT;
    public Button dNE3s;
    public Toolbar fdmP9GD;
    public AppBarLayout gmzPK;
    public Button i2VlO;
    public TextView lw3QOa;
    public RelativeLayout njNibPNp;
    public LinearLayout pz7TsV;
    public CJRTnCModel sRtu3PUY;
    public TextView vo5p9AUA;
    public CJRLandingPageMetaData vskcqLTQ;
    public CollapsingToolbarLayout xINpNt2d;
    public RelativeLayout xnFvJEz;
    public ProgressBar ytgMq;
    public int zYD7SXW6;
    public Button zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements DialogInterface.OnClickListener {
        public final /* synthetic */ boolean njNibPNp;

        public AAnYcst(boolean z10) {
            this.njNibPNp = z10;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (this.njNibPNp) {
                p497q7.VX4rr.rjljd6i(AJRNativeOffersDetailActivity.this);
                AJRNativeOffersDetailActivity.this.finish();
                return;
            }
            try {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.parse("package:com.android.providers.downloads"));
                AJRNativeOffersDetailActivity.this.startActivity(intent);
            } catch (ActivityNotFoundException e10) {
                e10.getMessage();
                AJRNativeOffersDetailActivity.this.startActivity(new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS"));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJRNativeOffersDetailActivity.this.fdmP9GD((String) view.getTag());
        }
    }

    private void gmzPK() {
        this.vskcqLTQ = (CJRLandingPageMetaData) getIntent().getSerializableExtra("lpmetaData");
    }

    private void initViews() {
        findViewById(R.id.lyt_copy_code).setOnClickListener(this);
        findViewById(R.id.txt_copy_toolbar).setOnClickListener(this);
        findViewById(R.id.img_offers_detail_back).setOnClickListener(this);
        findViewById(R.id.img_back_offers_toolbar).setOnClickListener(this);
        this.vo5p9AUA = (TextView) findViewById(R.id.bannerDes);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.bannerProgressBar1);
        ImageView imageView = (ImageView) findViewById(R.id.banner_image);
        this.pz7TsV = (LinearLayout) findViewById(R.id.lyt_btn_offers);
        Button button = (Button) findViewById(R.id.btn_offers_book_0);
        this.dNE3s = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(R.id.btn_offers_book_1);
        this.i2VlO = button2;
        button2.setOnClickListener(this);
        Button button3 = (Button) findViewById(R.id.btn_offers_book_2);
        this.zigsCJW = button3;
        button3.setOnClickListener(this);
        this.ca3iT = (LinearLayout) findViewById(R.id.lyt_lucky_winners_subheading);
        this.bBHqyf = (TextView) findViewById(R.id.doc_heading);
        CJRLandingPageMetaData cJRLandingPageMetaData = this.vskcqLTQ;
        if (cJRLandingPageMetaData != null && !TextUtils.isEmpty(cJRLandingPageMetaData.getImageUrl())) {
            com.paytm.utility.imagelib.VVpVRy.zPJpxWz(getApplicationContext()).pIeOLUO0(this.vskcqLTQ.getImageUrl()).r5PETn(progressBar).oFBLnx7(imageView);
        }
        this.ytgMq = (ProgressBar) findViewById(R.id.bannerProgressBar);
        this.lw3QOa = (TextView) findViewById(R.id.offer_details_heading);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.relative_read_more);
        this.xnFvJEz = relativeLayout;
        relativeLayout.setOnClickListener(this);
        vo5p9AUA();
    }

    private boolean isDownloadManagerEnabled() {
        int applicationEnabledSetting = getPackageManager().getApplicationEnabledSetting("com.android.providers.downloads");
        if (applicationEnabledSetting != 2 && applicationEnabledSetting != 3 && applicationEnabledSetting != 4) {
            return true;
        }
        nhkrxQ(false);
        return false;
    }

    private boolean isExternalStorageWritable() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    private void nhkrxQ(boolean z10) {
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            if (z10) {
                builder.setMessage(getResources().getString(R.string.write_to_sdcard_permission_alert_msg));
            } else {
                builder.setMessage(getResources().getString(R.string.enable_download_manager_permission_alert_msg));
            }
            builder.setPositiveButton(getResources().getString(R.string.action_settings), new AAnYcst(z10));
            builder.setNegativeButton(getResources().getString(R.string.cancel), new RFQ3AA8());
            builder.show();
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    private void vo5p9AUA() {
        this.ytgMq.setVisibility(0);
        String strDSqtT = GTMLoader.pGHyP().dSqtT();
        if (this.vskcqLTQ != null && !TextUtils.isEmpty(strDSqtT) && this.vskcqLTQ.getPromocode() != null && !TextUtils.isEmpty(this.vskcqLTQ.getPromocode().getText())) {
            p601tl.LNd998w.aXYSYCVY(this, String.format(strDSqtT, this.vskcqLTQ.getPromocode().getText()), this, null, null, CJRCommonNetworkCall.MethodType.GET, null, new CJRTnCModel(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
            return;
        }
        this.ytgMq.setVisibility(8);
        this.lw3QOa.setVisibility(8);
        this.xnFvJEz.setVisibility(8);
    }

    public final void c7YX1WU9(String str, Toolbar toolbar) {
        Window window = getWindow();
        window.clearFlags(Integer.MIN_VALUE);
        window.addFlags(67108864);
        window.setStatusBarColor(Color.parseColor(str));
    }

    public final void fdmP9GD(String str) {
        if (TextUtils.isEmpty(str) || !str.trim().startsWith("paytmmp://")) {
            if (TextUtils.isEmpty(str) || !URLUtil.isValidUrl(str.trim())) {
                return;
            }
            xnFvJEz(str);
            return;
        }
        CJRHomePageItem cJRHomePageItemEszJ2B0a = Q5YIo.eszJ2B0a(this, str.trim());
        if (cJRHomePageItemEszJ2B0a != null) {
            net.one97.paytm.utils.H8UuVVi.rJCQt16(this, cJRHomePageItemEszJ2B0a.getURLType(), cJRHomePageItemEszJ2B0a, null, 0, null, false, null, null);
        }
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        ProgressBar progressBar = this.ytgMq;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    public final void i2VlO() {
        this.fdmP9GD = (Toolbar) findViewById(R.id.toolbar);
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) findViewById(R.id.collapsing_toolbar);
        this.xINpNt2d = collapsingToolbarLayout;
        collapsingToolbarLayout.setTitle(" ");
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.appbar);
        this.gmzPK = appBarLayout;
        appBarLayout.setExpanded(true);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.lyt_promocode_sticky);
        this.njNibPNp = relativeLayout;
        relativeLayout.setVisibility(8);
        this.gmzPK.zDWsfFRp(this);
    }

    public final void jac3rpKK(CJRTnCModel cJRTnCModel, boolean z10) {
        if (cJRTnCModel == null || TextUtils.isEmpty(cJRTnCModel.getTerms().trim())) {
            return;
        }
        String[] strArrSplit = cJRTnCModel.getTerms().split("<br>");
        if (strArrSplit == null || strArrSplit.length <= 0) {
            this.lw3QOa.setVisibility(8);
            return;
        }
        List listAsList = Arrays.asList(strArrSplit);
        if (z10) {
            unpHX(listAsList, true);
        } else {
            unpHX(listAsList, false);
        }
    }

    public final void kbvYIwF(Uri uri, String str) {
        if (isDownloadManagerEnabled() && isExternalStorageWritable()) {
            DownloadManager downloadManager = (DownloadManager) getSystemService(Item.CTA_URL_TYPE_DOWNLOAD);
            DownloadManager.Request request = new DownloadManager.Request(uri);
            request.setTitle(str);
            request.setDescription("Downloading...");
            request.setDestinationInExternalFilesDir(this, Environment.DIRECTORY_DOWNLOADS, str + ".pdf");
            request.setNotificationVisibility(1);
            downloadManager.enqueue(request);
        }
    }

    public final void ldrPnFf5(String str) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(str, str));
    }

    public final void nimiGA() {
        Toast.makeText(this, "PromoCode Copied!", 0).show();
        ldrPnFf5(this.vskcqLTQ.getPromocode().getText());
        findViewById(R.id.lyt_copy_code).setVisibility(8);
        findViewById(R.id.lyt_copied_code).setVisibility(0);
        ((TextView) findViewById(R.id.txt_copy_toolbar)).setText(getString(R.string.copied_caps));
        ((TextView) findViewById(R.id.txt_copy_toolbar)).setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, R.color.color_21c17a));
    }

    public final void njNibPNp() {
        findViewById(R.id.promo_oofer_lyout).setVisibility(8);
        findViewById(R.id.txt_copy_toolbar).setVisibility(8);
        ((TextView) findViewById(R.id.txt_offer_detail_promo_toolbar)).setText(this.vskcqLTQ.getTitle());
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof CJRTnCModel) {
            this.sRtu3PUY = (CJRTnCModel) iJRPaytmDataModel;
            ProgressBar progressBar = this.ytgMq;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            jac3rpKK(this.sRtu3PUY, false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_offers_book_0 /* 2131363002 */:
            case R.id.btn_offers_book_1 /* 2131363003 */:
            case R.id.btn_offers_book_2 /* 2131363004 */:
                fdmP9GD((String) view.getTag());
                break;
            case R.id.doc_heading /* 2131364161 */:
                kbvYIwF(Uri.parse((String) view.getTag()), this.vskcqLTQ.getDoc().getHeading());
                break;
            case R.id.img_back_offers_toolbar /* 2131365583 */:
            case R.id.img_offers_detail_back /* 2131365640 */:
                finish();
                break;
            case R.id.lyt_copy_code /* 2131367150 */:
            case R.id.txt_copy_toolbar /* 2131372658 */:
                nimiGA();
                break;
            case R.id.relative_read_more /* 2131369136 */:
                jac3rpKK(this.sRtu3PUY, true);
                break;
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        setContentView(R.layout.native_offer_activity);
        gmzPK();
        i2VlO();
        initViews();
        qLTwSRg();
    }

    @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
    public void onOffsetChanged(AppBarLayout appBarLayout, int i10) {
        this.zYD7SXW6 = i10;
        tEbMphw(false);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    public final void qLTwSRg() {
        sRtu3PUY(this.vskcqLTQ.getTitle(), this.vskcqLTQ.getSubtitle());
        CJRLandingPageMetaData cJRLandingPageMetaData = this.vskcqLTQ;
        if (cJRLandingPageMetaData == null || cJRLandingPageMetaData.getPromocode() == null || TextUtils.isEmpty(this.vskcqLTQ.getPromocode().getVisibility()) || !this.vskcqLTQ.getPromocode().getVisibility().equalsIgnoreCase("1")) {
            njNibPNp();
        } else {
            ytgMq(this.vskcqLTQ.getPromocode().getText());
        }
        CJRLandingPageMetaData cJRLandingPageMetaData2 = this.vskcqLTQ;
        if (cJRLandingPageMetaData2 != null && cJRLandingPageMetaData2.getButtons() != null) {
            this.pz7TsV.setVisibility(0);
            if (this.vskcqLTQ.getButtons().getBtnOne() != null && this.vskcqLTQ.getButtons().getBtnOne().getVisibility() != null && this.vskcqLTQ.getButtons().getBtnOne().getVisibility().trim().equalsIgnoreCase("1") && this.vskcqLTQ.getButtons().getBtnTwo() != null && this.vskcqLTQ.getButtons().getBtnTwo().getVisibility() != null && this.vskcqLTQ.getButtons().getBtnTwo().getVisibility().trim().equalsIgnoreCase("1")) {
                this.i2VlO.setVisibility(0);
                this.i2VlO.setText(this.vskcqLTQ.getButtons().getBtnOne().getText());
                if (!TextUtils.isEmpty(this.vskcqLTQ.getButtons().getBtnOne().getUrl())) {
                    this.i2VlO.setTag(this.vskcqLTQ.getButtons().getBtnOne().getUrl());
                }
                this.zigsCJW.setVisibility(0);
                this.zigsCJW.setText(this.vskcqLTQ.getButtons().getBtnTwo().getText());
                if (!TextUtils.isEmpty(this.vskcqLTQ.getButtons().getBtnTwo().getUrl())) {
                    this.zigsCJW.setTag(this.vskcqLTQ.getButtons().getBtnTwo().getUrl());
                }
            } else if (this.vskcqLTQ.getButtons().getBtnOne() != null && this.vskcqLTQ.getButtons().getBtnOne().getVisibility() != null && this.vskcqLTQ.getButtons().getBtnOne().getVisibility().trim().equalsIgnoreCase("1")) {
                this.dNE3s.setVisibility(0);
                this.dNE3s.setText(this.vskcqLTQ.getButtons().getBtnOne().getText());
                if (!TextUtils.isEmpty(this.vskcqLTQ.getButtons().getBtnOne().getUrl())) {
                    this.dNE3s.setTag(this.vskcqLTQ.getButtons().getBtnOne().getUrl());
                }
            } else if (this.vskcqLTQ.getButtons().getBtnTwo() != null && this.vskcqLTQ.getButtons().getBtnTwo().getVisibility() != null && this.vskcqLTQ.getButtons().getBtnTwo().getVisibility().trim().equalsIgnoreCase("1")) {
                this.dNE3s.setVisibility(0);
                this.dNE3s.setText(this.vskcqLTQ.getButtons().getBtnTwo().getText());
                if (!TextUtils.isEmpty(this.vskcqLTQ.getButtons().getBtnTwo().getUrl())) {
                    this.dNE3s.setTag(this.vskcqLTQ.getButtons().getBtnTwo().getUrl());
                }
            }
        }
        CJRLandingPageMetaData cJRLandingPageMetaData3 = this.vskcqLTQ;
        if (cJRLandingPageMetaData3 == null || cJRLandingPageMetaData3.getDoc() == null) {
            return;
        }
        this.bBHqyf.setText(this.vskcqLTQ.getDoc().getHeading());
        if (!TextUtils.isEmpty(this.vskcqLTQ.getDoc().getUrl())) {
            this.bBHqyf.setTextColor(getResources().getColor(R.color.color_00b9f5));
            this.bBHqyf.setOnClickListener(this);
            this.bBHqyf.setTag(this.vskcqLTQ.getDoc().getUrl());
        }
        CJRLandingPageMetaData.Subheadings subheadings = this.vskcqLTQ.getDoc().getSubheadings();
        if (subheadings != null) {
            if (subheadings.getSubHeading1() != null && subheadings.getSubHeading1().getVisibility().equalsIgnoreCase("1")) {
                this.ca3iT.addView(xINpNt2d(subheadings.getSubHeading1().getText(), subheadings.getSubHeading1().getUrl()));
            }
            if (subheadings.getSubHeading2() != null && subheadings.getSubHeading2().getVisibility().equalsIgnoreCase("1")) {
                this.ca3iT.addView(xINpNt2d(subheadings.getSubHeading2().getText(), subheadings.getSubHeading2().getUrl()));
            }
            if (subheadings.getSubHeading3() != null && subheadings.getSubHeading3().getVisibility().equalsIgnoreCase("1")) {
                this.ca3iT.addView(xINpNt2d(subheadings.getSubHeading3().getText(), subheadings.getSubHeading3().getUrl()));
            }
            if (subheadings.getSubHeading4() != null && subheadings.getSubHeading4().getVisibility().equalsIgnoreCase("1")) {
                this.ca3iT.addView(xINpNt2d(subheadings.getSubHeading4().getText(), subheadings.getSubHeading4().getUrl()));
            }
            if (subheadings.getSubHeading5() == null || !subheadings.getSubHeading5().getVisibility().equalsIgnoreCase("1")) {
                return;
            }
            this.ca3iT.addView(xINpNt2d(subheadings.getSubHeading5().getText(), subheadings.getSubHeading5().getUrl()));
        }
    }

    public final void sRtu3PUY(String str, String str2) {
        ((TextView) findViewById(R.id.txt_offer_detail_title)).setText(str);
        ((TextView) findViewById(R.id.txt_offer_detail_desc)).setText(str2);
    }

    public final void tEbMphw(boolean z10) {
        int totalScrollRange = this.gmzPK.getTotalScrollRange();
        if (totalScrollRange == 0 || Math.abs(this.zYD7SXW6) != totalScrollRange) {
            this.xINpNt2d.setStatusBarScrimColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, android.R.color.transparent));
            this.njNibPNp.setVisibility(8);
            c7YX1WU9("#00000000", this.fdmP9GD);
        } else {
            this.xINpNt2d.setStatusBarScrimColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, R.color.app_theme_color));
            this.njNibPNp.setVisibility(0);
            c7YX1WU9("#FF012B72", this.fdmP9GD);
        }
    }

    public void unpHX(List list, boolean z10) {
        int size;
        StringBuilder sb2 = new StringBuilder();
        if (!z10 && 5 < list.size()) {
            this.xnFvJEz.setVisibility(0);
            size = 5;
        } else {
            size = list.size();
            this.xnFvJEz.setVisibility(8);
        }
        for (int i10 = 0; i10 < size; i10++) {
            String strReplace = (String) list.get(i10);
            if (!TextUtils.isEmpty(strReplace) && !TextUtils.isEmpty(strReplace.trim())) {
                if (strReplace.contains("<br>")) {
                    strReplace = strReplace.replace("<br>", "");
                }
                sb2.append(strReplace);
                sb2.append("\n\n");
            }
        }
        this.vo5p9AUA.setText(sb2.toString());
    }

    public final View xINpNt2d(String str, String str2) {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.winner_list_item, (ViewGroup) null, false);
        ((TextView) viewInflate.findViewById(R.id.txt_subheading)).setText(str);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.heading_lyout);
        linearLayout.setTag(str2);
        linearLayout.setOnClickListener(new MY3jR());
        return viewInflate;
    }

    public final void xnFvJEz(String str) {
        Intent intent = new Intent(this, (Class<?>) AJREmbedWebView.class);
        intent.putExtra("url", str);
        intent.putExtra("text", "");
        startActivity(intent);
    }

    public final void ytgMq(String str) {
        ((TextView) findViewById(R.id.txt_offer_detail_promo_toolbar)).setText(str);
        ((TextView) findViewById(R.id.txt_offer_detail_promo_copy)).setText(str);
        ((TextView) findViewById(R.id.txt_offer_detail_promo_copied)).setText(str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements DialogInterface.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
        }
    }
}
